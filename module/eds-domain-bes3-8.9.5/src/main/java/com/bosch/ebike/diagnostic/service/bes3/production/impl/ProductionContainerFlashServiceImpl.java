package com.bosch.ebike.diagnostic.service.bes3.production.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration.Builder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ComponentResources;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.WithResource;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetResourcesForComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.CollectFilesForTransferArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.EffectiveVersions;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.BlDowngrade;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.BlIncompatibleBlOutdated;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.BlMissing;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.SwDowngrade;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Errors.SwIncompatibleBlOutdated;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ManufacturingLog.Methods.AddLogEntry;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.LogEntry;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasPath;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasVersions;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Composed;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.common.resource.api.LbtpAdapter;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleService;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashFlags;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ManufactureLogEntryFactory;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerFlashService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00fc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 l2\u00020\u00012\u00020\u0002:\u0001lB?\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J.\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001a0\u00182\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cH\u0016J*\u0010\u001f\u001a\u001c\u0012\u0004\u0012\u00020\u0019\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\"0!0 0\u00182\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020*H\u0014JZ\u0010+\u001a\u001c\u0012\u0004\u0012\u00020\u0019\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\"0!0 0\u00182\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0012\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0\u001a2\f\u00100\u001a\b\u0012\u0004\u0012\u0002010 2\u0006\u00102\u001a\u000203H\u0002J\u0018\u00104\u001a\u0004\u0018\u0001052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\"0\u001aH\u0002J$\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020(0\u00182\u0006\u00102\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u001dH\u0002J4\u00109\u001a \u0012\u0004\u0012\u00020\u0019\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001e0\u001c0 0\u00182\f\u0010:\u001a\b\u0012\u0004\u0012\u00020.0 H\u0002J(\u0010;\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0 0\u00182\f\u0010<\u001a\b\u0012\u0004\u0012\u00020.0 H\u0002J\n\u0010=\u001a\u0004\u0018\u00010>H\u0002J@\u0010?\u001a\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001a\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\"0!0 0\u00182\u0006\u0010@\u001a\u00020\u001e2\u0006\u0010A\u001a\u00020B2\u0006\u00106\u001a\u00020CH\u0002J\u0018\u0010D\u001a\u0004\u0018\u0001052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\"0\u001aH\u0002JV\u0010E\u001a@\u0012\u0004\u0012\u00020\u0019\u00126\u00124\u0012*\u0012(\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001e0\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\"0!0 0F\u0012\u0004\u0012\u00020(0\u001c0\u00182\u0006\u00102\u001a\u00020\u00162\u0006\u00108\u001a\u00020\u001dH\u0002J\u0006\u0010G\u001a\u00020>Jx\u0010H\u001a4\u0012\u0004\u0012\u00020\u0019\u0012*\u0012(\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001e0\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\"0!0 0F0\u00182\u0006\u0010I\u001a\u00020\u001d2\u0018\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001e0\u001c0-2\u0006\u00102\u001a\u0002032\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010A\u001a\u00020BJ\u0010\u0010K\u001a\u00020L2\u0006\u0010'\u001a\u00020(H\u0002J\u0018\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020O2\u0006\u0010@\u001a\u00020\u001eH\u0002J\u0018\u0010M\u001a\u00020L2\u0006\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u000205H\u0002J\u0018\u0010Q\u001a\u00020L2\u0006\u0010N\u001a\u00020O2\u0006\u0010@\u001a\u00020\u001eH\u0002J\u0018\u0010Q\u001a\u00020L2\u0006\u0010N\u001a\u00020O2\u0006\u0010R\u001a\u000205H\u0002J\u001e\u0010S\u001a\u00020*2\u0014\u0010T\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\"0!0 H\u0002J\"\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010X2\u0006\u0010'\u001a\u00020(2\u0006\u0010Y\u001a\u00020VH\u0002J.\u0010Z\u001a\u00020L2\f\u00100\u001a\b\u0012\u0004\u0012\u0002010 2\u0006\u00102\u001a\u0002032\u000e\u0010[\u001a\n\u0012\u0006\b\u0001\u0012\u00020\"0!H\u0002J\u001c\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020V0\u00182\u0006\u0010]\u001a\u00020\u0016H\u0016JZ\u0010^\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020V0\u00182\u0006\u0010_\u001a\u0002012\u0006\u0010'\u001a\u00020(2\u0006\u0010`\u001a\u00020L2,\u0010a\u001a(\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u001e0\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\"0!0 0FH\u0002J0\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00190c2\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010f\u001a\u0002052\u0006\u0010@\u001a\u00020\u001e2\u0006\u0010g\u001a\u000205H\u0002J\u001a\u0010h\u001a\u00020*2\b\u0010W\u001a\u0004\u0018\u00010X2\u0006\u0010i\u001a\u00020&H\u0002J\u0018\u0010j\u001a\b\u0012\u0004\u0012\u00020.0\u001a*\b\u0012\u0004\u0012\u00020k0-H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006m",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerFlashServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerFlashService;",
         "manufactureLogEntryFactory",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ManufactureLogEntryFactory;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "bikeFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "bes3Bike",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "securityModuleService",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;",
         "lbtpAdapter",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/LbtpAdapter;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ManufactureLogEntryFactory;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;Lcom/bosch/ebike/diagnostic/domain/common/resource/api/LbtpAdapter;)V",
         "addBikeIdToCompleteConfigurationBuilderIfNeeded",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration$Builder;",
         "builder",
         "bikeProductionData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "checkCompatibility",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "pair",
         "Lkotlin/Pair;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "collectFilesForTransfer",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
         "args",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$CollectFilesForTransferArgs;",
         "determineFlashResult",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ManufactureLogEntryFactory$FLASH_RESULT;",
         "configuration",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
         "doInit",
         "",
         "getApplicationsForComponent",
         "blacklistedComponentsConfiguration",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "applications",
         "assistModeIds",
         "",
         "configData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "getBootloaderSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "resources",
         "getCompleteConfiguration",
         "containerId",
         "getComponentInformations",
         "blacklistedComponents",
         "getConnectedComponents",
         "componentBlacklist",
         "getExistingBikeId",
         "Ljava/util/UUID;",
         "getFirmwareAndBootloaderForComponent",
         "versionInfo",
         "forceFlashMode",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ForceFlashController$ForceFlashMode;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ComponentResources;",
         "getFirmwareSoftwareVersion",
         "getFirmwaresAndConfiguration",
         "",
         "getNewOrExistingBikeId",
         "getThingsToUpload",
         "productionContainerId",
         "identificationDatas",
         "isBduMissingOrNotToConfigure",
         "",
         "isMinReqBlVersionGreaterThanActual",
         "blOrFirmware",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasVersions;",
         "blVersion",
         "isMinReqSwVersionGreaterThanActual",
         "swVersion",
         "logManifestMetaInformationToLogger",
         "firmwares",
         "postProcessUploadProgress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "logEntry",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/manufacturelog/LogEntry;",
         "progress",
         "shouldSelectApplication",
         "hasPathWithResource",
         "startTransfer",
         "productionData",
         "uploadEverythingAndCreateLogEntry",
         "hsmSerialNumber",
         "forceFlash",
         "componentResourcesMap",
         "validateBootloaderUpdate",
         "",
         "bootloader",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Bootloader;",
         "requiredBlVersion",
         "actualBlVersion",
         "writeManufactureLogEntry",
         "flashResult",
         "toBes3Components",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Companion",
         "eds-domain-bes3"
   }
)
public final class ProductionContainerFlashServiceImpl extends AbstractService implements ProductionContainerFlashService {
   @NotNull
   public static final ProductionContainerFlashServiceImpl.Companion Companion = new ProductionContainerFlashServiceImpl.Companion(null);
   @NotNull
   private final ManufactureLogEntryFactory manufactureLogEntryFactory;
   @NotNull
   private final Settings settings;
   @NotNull
   private final Bus bus;
   @NotNull
   private final BikeFlashService bikeFlashService;
   @NotNull
   private final Bes3BusBikeInformationService bes3Bike;
   @NotNull
   private final SecurityModuleService securityModuleService;
   @NotNull
   private final LbtpAdapter lbtpAdapter;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionContainerFlashServiceImpl.class);

   @Inject
   private ProductionContainerFlashServiceImpl(
      ManufactureLogEntryFactory manufactureLogEntryFactory,
      Settings settings,
      Bus bus,
      BikeFlashService bikeFlashService,
      Bes3BusBikeInformationService bes3Bike,
      SecurityModuleService securityModuleService,
      LbtpAdapter lbtpAdapter
   ) {
      super(CollectionsKt.listOf(new IService[]{bikeFlashService, bes3Bike, securityModuleService, lbtpAdapter}));
      this.manufactureLogEntryFactory = manufactureLogEntryFactory;
      this.settings = settings;
      this.bus = bus;
      this.bikeFlashService = bikeFlashService;
      this.bes3Bike = bes3Bike;
      this.securityModuleService = securityModuleService;
      this.lbtpAdapter = lbtpAdapter;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   @Override
   public Either<ErrorResult, List<ErrorResult>> checkCompatibility(@NotNull Pair<Long, ? extends IdentificationData> pair) {
      Intrinsics.checkNotNullParameter(pair, "pair");
      long productionContainerId = ((Number)pair.component1()).longValue();
      IdentificationData versionInfo = (IdentificationData)pair.component2();
      Either result = this.bus
         .rpcSync(GetResourcesForComponent.INSTANCE, new Pair<>(productionContainerId, versionInfo))
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.checkCompatibility$lambda$0(this, versionInfo, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "bus\n      .rpcSync(Produ\u2026.orElse(listOf())\n      }");
      return result;
   }

   @NotNull
   public final Either<ErrorResult, Map<Pair<Bes3Component, IdentificationData>, Set<WithResource<? extends HasPath>>>> getThingsToUpload(
      long productionContainerId,
      @NotNull Collection<? extends Pair<? extends Bes3Component, ? extends IdentificationData>> identificationDatas,
      @NotNull ConfigurationData configData,
      @NotNull Collection<? extends Bes3Component> blacklistedComponentsConfiguration,
      @NotNull ForceFlashMode forceFlashMode
   ) {
      Intrinsics.checkNotNullParameter(identificationDatas, "identificationDatas");
      Intrinsics.checkNotNullParameter(configData, "configData");
      Intrinsics.checkNotNullParameter(blacklistedComponentsConfiguration, "blacklistedComponentsConfiguration");
      Intrinsics.checkNotNullParameter(forceFlashMode, "forceFlashMode");
      LOGGER.info("getThingsToUpload({}, {})", productionContainerId, identificationDatas);
      Set<AssistModeData> assistModes = configData.getAssistModes();
      Set assistModeIds = assistModes.stream()
         .filter(ProductionContainerFlashServiceImpl::getThingsToUpload$isAvailableOnBike__proxy)
         .map(AssistModeData::getIdInProductionContainer)
         .collect(Collectors.toSet());
      Either result = ((Either)identificationDatas.stream()
            .map(lp$0 -> (Either<Object, Object>)ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$5(this, productionContainerId, forceFlashMode, blacklistedComponentsConfiguration, assistModeIds, configData, lp$0))
            .collect(EitherUtils.streamCollectDirect()))
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$8((java.util.stream.Stream)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "identificationDatas.stre\u2026 -> pair.second }))\n    }");
      return result;
   }

   private final Either<List<ErrorResult>, Set<WithResource<? extends HasPath>>> getFirmwareAndBootloaderForComponent(
      IdentificationData versionInfo, ForceFlashMode forceFlashMode, ComponentResources resources
   ) {
      List errors = new ArrayList();
      Set newResources = new LinkedHashSet();
      boolean inBootloader = versionInfo.getInBootloader();
      boolean forceFlashBootloader = forceFlashMode == ForceFlashMode.BOOTLOADER;
      boolean forceFlashApplication = forceFlashBootloader | forceFlashMode == ForceFlashMode.APPLICATION;
      Firmware firmware = resources.getFirmware().getSelf();
      WithResource bootloaderResource = resources.getBootloader();
      Bootloader bootloader = bootloaderResource != null ? (Bootloader)bootloaderResource.getSelf() : null;
      ProductionContainerFlashServiceImpl.Companion requiredBlVersionCompanion = Companion;
      String versionText = firmware.getMinimumRequiredBootloaderVersion();
      Intrinsics.checkNotNullExpressionValue(versionText, "firmware.minimumRequiredBootloaderVersion");
      Semver requiredBlVersion = ProductionContainerFlashServiceImpl.Companion.access$trim(requiredBlVersionCompanion, versionText);
      Semver actualBlVersion = ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, versionInfo.getBootloaderVersion());
      boolean needsBlUpdate = requiredBlVersion.compareTo(actualBlVersion) > 0;
      List blErrors = this.validateBootloaderUpdate(bootloader, requiredBlVersion, versionInfo, actualBlVersion);
      if (needsBlUpdate) {
         CollectionsKt.addAll(errors, blErrors);
      }

      var $this$none$iv = blErrors;
      boolean noBlockingError;
      if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
         noBlockingError = true;
      } else {
         Iterator canSelectFirmware = $this$none$iv.iterator();

         while (true) {
            if (!canSelectFirmware.hasNext()) {
               noBlockingError = true;
               break;
            }

            Object element$iv = canSelectFirmware.next();
            ErrorResult it = (ErrorResult)element$iv;
            if (it instanceof BlMissing || it instanceof BlIncompatibleBlOutdated || it instanceof BlDowngrade) {
               noBlockingError = false;
               break;
            }
         }
      }

      boolean canSelectBootloader;
      boolean selectBootloaderRaw;
      label116: {
         label115: {
            canSelectBootloader = noBlockingError;
            if (canSelectBootloader) {
               if (needsBlUpdate || forceFlashBootloader) {
                  break label115;
               }

               Intrinsics.checkNotNull(bootloader);
               if (this.isMinReqSwVersionGreaterThanActual(bootloader, versionInfo.getBootloaderVersion())) {
                  break label115;
               }
            }

            selectBootloaderRaw = false;
            break label116;
         }

         selectBootloaderRaw = true;
      }

      boolean selectBootloader = selectBootloaderRaw;
      Semver effectiveBootloaderVersion = versionInfo.getBootloaderVersion();
      if (selectBootloader) {
         WithResource selectedBootloaderResource = resources.getBootloader();
         Intrinsics.checkNotNull(selectedBootloaderResource);
         newResources.add(selectedBootloaderResource);
         ProductionContainerFlashServiceImpl.Companion bootloaderVersionCompanion = Companion;
         Intrinsics.checkNotNull(bootloader);
         versionText = bootloader.getSoftwareVersion();
         Intrinsics.checkNotNullExpressionValue(versionText, "bootloader!!.softwareVersion");
         effectiveBootloaderVersion = ProductionContainerFlashServiceImpl.Companion.access$trim(bootloaderVersionCompanion, versionText);
      }

      boolean canSelectFirmwareRaw;
      label104: {
         if (!this.isMinReqBlVersionGreaterThanActual(firmware, effectiveBootloaderVersion)) {
            ProductionContainerFlashServiceImpl.Companion firmwareVersionCompanion = Companion;
            versionText = firmware.getSoftwareVersion();
            Intrinsics.checkNotNullExpressionValue(versionText, "firmware.softwareVersion");
            if (ProductionContainerFlashServiceImpl.Companion.access$trim(firmwareVersionCompanion, versionText)
                  .compareTo(ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, versionInfo.getSoftwareVersion()))
               >= 0) {
               canSelectFirmwareRaw = true;
               break label104;
            }
         }

         canSelectFirmwareRaw = false;
      }

      boolean canSelectFirmware = canSelectFirmwareRaw;
      if (this.isMinReqBlVersionGreaterThanActual(firmware, effectiveBootloaderVersion) && canSelectBootloader) {
         Collection swIncompatibleBlErrors = errors;
         ProductionContainerFlashServiceImpl.Companion minReqBlVersionCompanion = Companion;
         String requiredBlVersionText = firmware.getMinimumRequiredBootloaderVersion();
         Intrinsics.checkNotNullExpressionValue(requiredBlVersionText, "firmware.minimumRequiredBootloaderVersion");
         swIncompatibleBlErrors.add(new SwIncompatibleBlOutdated(ProductionContainerFlashServiceImpl.Companion.access$trim(minReqBlVersionCompanion, requiredBlVersionText)));
      } else {
         ProductionContainerFlashServiceImpl.Companion swVersionCompanion = Companion;
         versionText = firmware.getSoftwareVersion();
         Intrinsics.checkNotNullExpressionValue(versionText, "firmware.softwareVersion");
         if (ProductionContainerFlashServiceImpl.Companion.access$trim(swVersionCompanion, versionText)
               .compareTo(ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, versionInfo.getSoftwareVersion()))
            < 0) {
            Collection swDowngradeErrors = errors;
            ProductionContainerFlashServiceImpl.Companion downgradeVersionCompanion = Companion;
            String firmwareVersionText = firmware.getSoftwareVersion();
            Intrinsics.checkNotNullExpressionValue(firmwareVersionText, "firmware.softwareVersion");
            swDowngradeErrors.add(new SwDowngrade(ProductionContainerFlashServiceImpl.Companion.access$trim(downgradeVersionCompanion, firmwareVersionText)));
         }
      }

      boolean needsFirmware = inBootloader || selectBootloader || this.isMinReqSwVersionGreaterThanActual(firmware, versionInfo);
      boolean selectFirmware = forceFlashApplication || needsFirmware;
      if (canSelectFirmware && selectFirmware) {
         newResources.add(resources.getFirmware());
      }

      Either result;
      if (!errors.isEmpty()) {
         result = Either.left(errors);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.left(errors)\n    }");
      } else {
         result = Either.right(newResources);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.right(newResources)\n    }");
      }

      return result;
   }

   private final List<ErrorResult> validateBootloaderUpdate(
      Bootloader bootloader, Semver requiredBlVersion, IdentificationData versionInfo, Semver actualBlVersion
   ) {
      List errors = new ArrayList();
      if (bootloader == null) {
         errors.add(new BlMissing(requiredBlVersion));
      } else if (this.isMinReqBlVersionGreaterThanActual(bootloader, versionInfo)) {
         Collection blIncompatibleErrors = errors;
         ProductionContainerFlashServiceImpl.Companion blIncompatibleCompanion = Companion;
         String requiredBlVersionText = bootloader.getMinimumRequiredBootloaderVersion();
         Intrinsics.checkNotNullExpressionValue(requiredBlVersionText, "bootloader.minimumRequiredBootloaderVersion");
         blIncompatibleErrors.add(new BlIncompatibleBlOutdated(ProductionContainerFlashServiceImpl.Companion.access$trim(blIncompatibleCompanion, requiredBlVersionText)));
      } else {
         ProductionContainerFlashServiceImpl.Companion downgradeCompanion = Companion;
         String bootloaderVersionText = bootloader.getSoftwareVersion();
         Intrinsics.checkNotNullExpressionValue(bootloaderVersionText, "bootloader.softwareVersion");
         if (ProductionContainerFlashServiceImpl.Companion.access$trim(downgradeCompanion, bootloaderVersionText).compareTo(actualBlVersion) < 0) {
            Collection blDowngradeErrors = errors;
            ProductionContainerFlashServiceImpl.Companion blDowngradeCompanion = Companion;
            String blDowngradeVersionText = bootloader.getSoftwareVersion();
            Intrinsics.checkNotNullExpressionValue(blDowngradeVersionText, "bootloader.softwareVersion");
            blDowngradeErrors.add(new BlDowngrade(ProductionContainerFlashServiceImpl.Companion.access$trim(blDowngradeCompanion, blDowngradeVersionText)));
         }
      }

      return errors;
   }

   private final Either<ErrorResult, Set<WithResource<? extends HasPath>>> getApplicationsForComponent(
      Collection<? extends Bes3Component> blacklistedComponentsConfiguration,
      List<WithResource<HasPath>> applications,
      Set<String> assistModeIds,
      ConfigurationData configData
   ) {
      Either result;
      if (!blacklistedComponentsConfiguration.contains(Bes3Component.Motor.INSTANCE)) {
         result = Either.right(
            applications.stream().filter(lp$0 -> ProductionContainerFlashServiceImpl.getApplicationsForComponent$lambda$10(this, assistModeIds, configData, lp$0)).collect(Collectors.toSet())
         );
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.right(app\u2026ollectors.toSet()))\n    }");
      } else {
         result = Either.right(SetsKt.emptySet());
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.right(setOf())\n    }");
      }

      return result;
   }

   private final boolean shouldSelectApplication(Set<String> assistModeIds, ConfigurationData configData, WithResource<? extends HasPath> hasPathWithResource) {
      HasPath hasPath = hasPathWithResource.getSelf();
      if (hasPath instanceof AssistMode) {
         return assistModeIds.contains(((AssistMode)hasPath).getId());
      } else if (hasPath instanceof Gear) {
         return Intrinsics.areEqual(configData.getGearshiftTypeId(), ((Gear)hasPath).getId());
      } else if (hasPath instanceof SpeedRegion) {
         return Intrinsics.areEqual(configData.getRegioSpeedId(), ((SpeedRegion)hasPath).getId());
      } else {
         return hasPath instanceof Product ? Intrinsics.areEqual(configData.getProductApplicationId(), ((Product)hasPath).getId()) : true;
      }
   }

   private final boolean isMinReqSwVersionGreaterThanActual(HasVersions blOrFirmware, IdentificationData versionInfo) {
      return this.isMinReqSwVersionGreaterThanActual(blOrFirmware, versionInfo.getSoftwareVersion());
   }

   private final boolean isMinReqSwVersionGreaterThanActual(HasVersions blOrFirmware, Semver swVersion) {
      String minReqVersRaw = blOrFirmware.getMinimumRequiredOemSoftwareVersion();
      Intrinsics.checkNotNullExpressionValue(minReqVersRaw, "blOrFirmware.minimumRequiredOemSoftwareVersion");
      String minReqVers = minReqVersRaw;
      return ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, minReqVers)
            .compareTo(ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, swVersion))
         > 0;
   }

   private final boolean isMinReqBlVersionGreaterThanActual(HasVersions blOrFirmware, IdentificationData versionInfo) {
      return this.isMinReqBlVersionGreaterThanActual(blOrFirmware, versionInfo.getBootloaderVersion());
   }

   private final boolean isMinReqBlVersionGreaterThanActual(HasVersions blOrFirmware, Semver blVersion) {
      String minReqVersRaw = blOrFirmware.getMinimumRequiredBootloaderVersion();
      Intrinsics.checkNotNullExpressionValue(minReqVersRaw, "blOrFirmware.minimumRequiredBootloaderVersion");
      String minReqVers = minReqVersRaw;
      return ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, minReqVers)
            .compareTo(ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, blVersion))
         > 0;
   }

   @NotNull
   public final UUID getNewOrExistingBikeId() {
      UUID existingId = this.getExistingBikeId();
      UUID bikeId = existingId;
      if (existingId == null) {
         bikeId = UUID.randomUUID();
         Intrinsics.checkNotNullExpressionValue(bikeId, "randomUUID()");
      }

      return bikeId;
   }

   private final UUID getExistingBikeId() {
      if (!Intrinsics.areEqual(Boolean.TRUE, this.bus.read(IsIdConflictPresent.INSTANCE))) {
         UUID bikeId = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
         if (bikeId != null && (bikeId.getMostSignificantBits() != 0L || bikeId.getLeastSignificantBits() != 0L)) {
            return bikeId;
         }
      }

      return null;
   }

   private final Builder addBikeIdToCompleteConfigurationBuilderIfNeeded(Builder builder, BikeProductionData bikeProductionData) {
      UUID boschBikeId = bikeProductionData.getBlacklistedComponentsConfiguration().contains(DriveUnit.INSTANCE) ? (UUID)null : this.getNewOrExistingBikeId();
      if (Objects.nonNull(boschBikeId)) {
         builder.bikeId(boschBikeId);
      }

      return builder;
   }

   private final Either<ErrorResult, CompleteConfiguration> getCompleteConfiguration(BikeProductionData configData, long containerId) {
      Either result = Either.<ErrorResult, Builder>right(CompleteConfiguration.Companion.newBuilder().configurationContainer(configData))
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getCompleteConfiguration$lambda$11(this, configData, lp$0))
         .and(this.bus.rpcSync(GetProductionContainerData.INSTANCE, containerId))
         .mapRight(ProductionContainerFlashServiceImpl::getCompleteConfiguration$lambda$12)
         .mapRight(Builder::build);
      Intrinsics.checkNotNullExpressionValue(result, "right<ErrorResult, Compl\u2026iguration.Builder::build)");
      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Set<WithResource<? extends HasPath>>> collectFilesForTransfer(@NotNull CollectFilesForTransferArgs args) {
      Intrinsics.checkNotNullParameter(args, "args");
      BikeProductionData productionData = args.getBikeProductionData();
      if (productionData.isEditWithoutContainer()) {
         Either emptyResourcesResult = Either.right(new LinkedHashSet());
         Intrinsics.checkNotNullExpressionValue(emptyResourcesResult, "right(mutableSetOf())");
         return emptyResourcesResult;
      }

      Long containerId = this.bus.read(productionData.getConfigurationData().getParent().getDataPoints().getProductionContainer());
      if (containerId == null) {
         LOGGER.error("No production container exists for this configuration!");
         Either invalidArgumentResult = Either.left(InvalidArgument.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(invalidArgumentResult, "left(ErrorResult.InvalidArgument)");
         return invalidArgumentResult;
      }

      long containerIdValue = containerId;
      Iterable $this$map$iv = args.getComponents();
      long productionContainerId = containerIdValue;
      ProductionContainerFlashServiceImpl self = this;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         Pair componentPair = (Pair)element$iv$iv;
         Component c = (Component)componentPair.component1();
         if (!productionData.getBlacklistedComponentsFlash().contains(c)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      Collection componentPairs = (List)destination$iv$iv;
      $this$map$iv = componentPairs;
      productionContainerId = productionContainerId;
      self = self;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Pair componentDataPair = (Pair)item$iv$iv;
         componentPairs = destination$iv$iv;
         Component c = (Component)componentDataPair.component1();
         IdentificationData data = (IdentificationData)componentDataPair.component2();
         componentPairs.add(TuplesKt.to(Bes3BaseBikeInformationService.Companion.toBes3Component(c), data));
      }

      componentPairs = (List)destination$iv$iv;
      Collection identificationDatas = componentPairs;
      ConfigurationData configurationData = productionData.getConfigurationData();
      Intrinsics.checkNotNullExpressionValue(configurationData, "productionData.configurationData");
      Either result = self.getThingsToUpload(productionContainerId, identificationDatas, configurationData, SetsKt.emptySet(), ForceFlashMode.BOOTLOADER)
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.collectFilesForTransfer$lambda$15((java.util.Map)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "getThingsToUpload(\n     \u2026s.flatten().toSet()\n    }");
      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, SubscribableProgress> startTransfer(@NotNull BikeProductionData productionData) {
      Intrinsics.checkNotNullParameter(productionData, "productionData");
      if (productionData.isEditWithoutContainer()) {
         CompleteConfiguration configuration = CompleteConfiguration.Companion
            .newBuilder()
            .configurationContainer(productionData)
            .bikeId(this.getExistingBikeId())
            .build();
         String smSerialNumberRaw = this.securityModuleService.getSerialNumber().getValue();
         if (smSerialNumberRaw == null) {
            Either nullSerialNumberResult = Either.left(new ErrorMessage("Serial number of security module is null"));
            Intrinsics.checkNotNullExpressionValue(nullSerialNumberResult, "left(\n        ErrorResul\u2026ecurity module is null\"))");
            return nullSerialNumberResult;
         } else {
            String smSerialNumber = smSerialNumberRaw;
            Either componentInformationsResult = this.getComponentInformations(SetsKt.emptySet()).andThen(lp$0 -> ProductionContainerFlashServiceImpl.startTransfer$lambda$17(this, smSerialNumber, configuration, productionData, lp$0));
            Intrinsics.checkNotNullExpressionValue(componentInformationsResult, "getComponentInformations\u2026With { setOf() })\n      }");
            return componentInformationsResult;
         }
      } else {
         Long containerId = this.bus.read(productionData.getConfigurationData().getParent().getDataPoints().getProductionContainer());
         if (containerId == null) {
            LOGGER.error("No production container exists for this configuration!");
            Either invalidArgumentResult = Either.left(InvalidArgument.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(invalidArgumentResult, "left(ErrorResult.InvalidArgument)");
            return invalidArgumentResult;
         } else {
            Either result = this.getFirmwaresAndConfiguration(productionData, containerId)
               .andThen(lp$0 -> ProductionContainerFlashServiceImpl.startTransfer$lambda$19(this, productionData, lp$0))
               .observeLeft(EitherUtils.log(LOGGER));
            Intrinsics.checkNotNullExpressionValue(result, "getFirmwaresAndConfigura\u2026(EitherUtils.log(LOGGER))");
            return result;
         }
      }
   }

   private final Either<ErrorResult, SubscribableProgress> uploadEverythingAndCreateLogEntry(
      String hsmSerialNumber,
      CompleteConfiguration configuration,
      boolean forceFlash,
      Map<Pair<Bes3Component, IdentificationData>, ? extends Set<? extends WithResource<? extends HasPath>>> componentResourcesMap
   ) {
      Set resources = componentResourcesMap.keySet();
      Iterable logEntry = resources;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(resources, 10));

      for (Object item$iv$iv : logEntry) {
         Pair element$iv$iv = (Pair)item$iv$iv;
         Collection componentList = destination$iv$iv;
         componentList.add((Bes3Component)element$iv$iv.getFirst());
      }

      Set componentSet = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      Set blacklistedComponents = configuration.getBikeProductionData().getBlacklistedComponentsConfiguration();
      Intrinsics.checkNotNullExpressionValue(blacklistedComponents, "configuration.bikeProduc\u2026edComponentsConfiguration");
      Set componentsToConfigure = SetsKt.minus(componentSet, CollectionsKt.toSet(this.toBes3Components(blacklistedComponents)));
      Iterable componentResources = componentResourcesMap.values();
      var destination$iv$ivx = new ArrayList();

      for (Object element$iv$iv : componentResources) {
         Set resourcesx = (Set)element$iv$iv;
         Iterable $this$map$iv = resourcesx;
         Iterable withResources = $this$map$iv;
         var destination$iv$ivxx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : withResources) {
            WithResource result = (WithResource)item$iv$iv;
            Collection resourceList = destination$iv$ivxx;
            resourceList.add(result.getResource());
         }

         Iterable resourcesList = (Iterable)destination$iv$ivxx;
         CollectionsKt.addAll(destination$iv$ivx, resourcesList);
      }

      resources = CollectionsKt.toSet((Iterable & List)destination$iv$ivx);
      Map $this$map$iv = componentResourcesMap;
      Map componentResourcesMapCopy = $this$map$iv;
      var destination$iv$ivxx = new ArrayList($this$map$iv.size());

      for (Entry item$iv$iv : (Set<Entry>)componentResourcesMapCopy.entrySet()) {
         Entry componentEntry = item$iv$iv;
         Collection componentVersionPairs = destination$iv$ivxx;
         Pair componentPair = (Pair)componentEntry.getKey();
         Set withResources = (Set)componentEntry.getValue();
         Iterable $this$map$ivx = withResources;
         Iterable withResourcesValues = $this$map$ivx;
         var destination$iv$ivxxx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));

         for (Object item$iv$ivx : withResourcesValues) {
            WithResource it = (WithResource)item$iv$ivx;
            Collection hasPathList = destination$iv$ivxxx;
            hasPathList.add(it.getSelf());
         }

         List hasPaths = (List)destination$iv$ivxxx;
         Semver firmware = this.getFirmwareSoftwareVersion(hasPaths);
         Semver bootloader = this.getBootloaderSoftwareVersion(hasPaths);
         Bes3Component component = (Bes3Component)componentPair.component1();
         IdentificationData identificationData = (IdentificationData)componentPair.component2();
         EffectiveVersions effectiveVersionsRaw;
         Semver effectiveBootloaderVersion = bootloader;
         if (bootloader == null) {
            effectiveBootloaderVersion = identificationData.getBootloaderVersion();
         }

         Semver effectiveSoftwareVersion = firmware;
         if (firmware == null) {
            effectiveSoftwareVersion = identificationData.getSoftwareVersion();
         }

         effectiveVersionsRaw = new EffectiveVersions(effectiveBootloaderVersion, effectiveSoftwareVersion);
         EffectiveVersions result = effectiveVersionsRaw;
         componentVersionPairs.add(TuplesKt.to(component, result));
      }

      Map componentVersionMap = MapsKt.toMap((Iterable & List)destination$iv$ivxx);
      LogEntry logEntryx = this.manufactureLogEntryFactory.getLogEntry(configuration, componentVersionMap, hsmSerialNumber);
      Either uploadResult = this.bikeFlashService
         .uploadConfiguration(
            new BikeFlashUploadArgs.Configuration(
               resources,
               componentsToConfigure,
               configuration,
               new BikeFlashFlags(true, forceFlash, this.settings.get(Setting.OemFlashSuccessBikeShutdownWaitMs).longValue())
            )
         )
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.uploadEverythingAndCreateLogEntry$lambda$25(this, logEntryx, configuration, (com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate)lp$0));
      Intrinsics.checkNotNullExpressionValue(uploadResult, "bikeFlashService\n      .\u2026figuration, p.progress) }");
      return uploadResult;
   }

   private final Semver getFirmwareSoftwareVersion(List<? extends HasPath> resources) {
      Iterable $this$filterIsInstance$iv = resources;
      Iterable $this$mapTo$iv$iv = $this$filterIsInstance$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         if (element$iv$iv instanceof Firmware) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filterIsInstance$iv = (Iterable & List)destination$iv$iv;
      $this$mapTo$iv$iv = $this$filterIsInstance$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filterIsInstance$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Firmware it = (Firmware)item$iv$iv;
         Collection semverList = destination$iv$iv;
         semverList.add(SemverUtils.tryParseVersion(it.getSoftwareVersion()));
      }

      return CollectionsKt.firstOrNull((List<? extends Semver>)destination$iv$iv);
   }

   private final Semver getBootloaderSoftwareVersion(List<? extends HasPath> resources) {
      Iterable $this$map$iv = resources;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         if (element$iv$iv instanceof Bootloader) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bootloader it = (Bootloader)item$iv$iv;
         Collection semverList = destination$iv$iv;
         semverList.add(SemverUtils.tryParseVersion(it.getSoftwareVersion()));
      }

      return CollectionsKt.firstOrNull((List<? extends Semver>)destination$iv$iv);
   }

   private final void logManifestMetaInformationToLogger(Set<? extends WithResource<? extends HasPath>> firmwares) {
      String ccfLogFormatter = "Manifest Meta Infos: {} | {} | {} | {} | {} | {}";
      String ucfLogFormatter = "Manifest Meta Infos: {} | {} | {} | {} | {} | {} | {}";
      Iterable $this$forEach$iv = firmwares;

      for (Object element$iv : $this$forEach$iv) {
         WithResource it = (WithResource)element$iv;
         HasPath data = it.getSelf();
         if (data instanceof AssistMode) {
            Logger assistModeLogger = LOGGER;
            Object[] assistModeLogValues = new Object[]{
               "Application Assist Mode",
               ((AssistMode)data).getProductCode(),
               ((AssistMode)data).getVersion(),
               ((AssistMode)data).getId(),
               ((AssistMode)data).getFilename(),
               ((AssistMode)data).getPki()
            };
            assistModeLogger.info(ccfLogFormatter, assistModeLogValues);
         } else if (data instanceof Gear) {
            Logger gearLogger = LOGGER;
            Object[] gearLogValues = new Object[]{
               "Application Gear",
               ((Gear)data).getProductCode(),
               ((Gear)data).getVersion(),
               ((Gear)data).getId(),
               ((Gear)data).getFilename(),
               ((Gear)data).getPki()
            };
            gearLogger.info(ccfLogFormatter, gearLogValues);
         } else if (data instanceof SpeedRegion) {
            Logger speedRegionLogger = LOGGER;
            Object[] speedRegionLogValues = new Object[]{
               "Application Speed Region",
               ((SpeedRegion)data).getProductCode(),
               ((SpeedRegion)data).getVersion(),
               ((SpeedRegion)data).getId(),
               ((SpeedRegion)data).getFilename(),
               ((SpeedRegion)data).getPki()
            };
            speedRegionLogger.info(ccfLogFormatter, speedRegionLogValues);
         } else if (data instanceof Product) {
            Logger productLogger = LOGGER;
            Object[] productLogValues = new Object[]{
               "Application Product",
               ((Product)data).getProductCode(),
               ((Product)data).getVersion(),
               ((Product)data).getId(),
               ((Product)data).getFilename(),
               ((Product)data).getPki()
            };
            productLogger.info(ccfLogFormatter, productLogValues);
         } else if (data instanceof Firmware) {
            Logger firmwareLogger = LOGGER;
            Object[] firmwareLogValues = new Object[]{
               "Firmware",
               ((Firmware)data).getProductCode(),
               ((Firmware)data).getSoftwareVersion(),
               ((Firmware)data).getHardwareSoftwareVersion(),
               ((Firmware)data).getMinimumRequiredBootloaderVersion(),
               ((Firmware)data).getFilename(),
               ((Firmware)data).getPki()
            };
            firmwareLogger.info(ucfLogFormatter, firmwareLogValues);
         } else if (data instanceof Bootloader) {
            Logger bootloaderLogger = LOGGER;
            Object[] bootloaderLogValues = new Object[]{
               "Bootloader",
               ((Bootloader)data).getProductCode(),
               ((Bootloader)data).getSoftwareVersion(),
               ((Bootloader)data).getHardwareSoftwareVersion(),
               ((Bootloader)data).getMinimumRequiredBootloaderVersion(),
               ((Bootloader)data).getFilename(),
               ((Bootloader)data).getPki()
            };
            bootloaderLogger.info(ucfLogFormatter, bootloaderLogValues);
         } else {
            LOGGER.info("Manifest Meta Infos: ");
         }
      }
   }

   private final SubscribableProgress postProcessUploadProgress(LogEntry logEntry, CompleteConfiguration configuration, SubscribableProgress progress) {
      progress.subscribeAndReadCompleted(lp$0 -> ProductionContainerFlashServiceImpl.postProcessUploadProgress$lambda$29(this, configuration, logEntry, lp$0));
      progress.subscribeAndReadAborted(lp$0 -> ProductionContainerFlashServiceImpl.postProcessUploadProgress$lambda$30(this, configuration, logEntry, lp$0));
      return progress;
   }

   private final ManufactureLogEntryFactory.FLASH_RESULT determineFlashResult(CompleteConfiguration configuration) {
      InstallationMethod installationMethod = configuration.getBikeProductionData().getInstallationMethod();
      return (installationMethod == null ? -1 : ProductionContainerFlashServiceImpl.WhenMappings.$EnumSwitchMapping$0[installationMethod.ordinal()]) == 1
         ? ManufactureLogEntryFactory.FLASH_RESULT.TRANSFER_SUCCESS
         : ManufactureLogEntryFactory.FLASH_RESULT.BIKE_SUCCESS;
   }

   private final boolean isBduMissingOrNotToConfigure(CompleteConfiguration configuration) {
      String systemId = Objects.toString(configuration.getBikeId(), null);
      BikeProductionData configData = configuration.getBikeProductionData();
      return configData.getBlacklistedComponentsConfiguration().contains(DriveUnit.INSTANCE) ? true : StringUtils.isEmpty(systemId);
   }

   private final Either<ErrorResult, Pair<Map<Pair<Bes3Component, IdentificationData>, Set<WithResource<? extends HasPath>>>, CompleteConfiguration>> getFirmwaresAndConfiguration(
      BikeProductionData configData, long containerId
   ) {
      Set blacklistedComponentsFlash = configData.getBlacklistedComponentsFlash();
      Intrinsics.checkNotNullExpressionValue(blacklistedComponentsFlash, "configData.blacklistedComponentsFlash");
      Either versionInfos = this.getComponentInformations(CollectionsKt.toSet(this.toBes3Components(blacklistedComponentsFlash)));
      Either result = versionInfos.andThen(lp$0 -> ProductionContainerFlashServiceImpl.getFirmwaresAndConfiguration$lambda$31(this, containerId, configData, (java.util.Set)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "versionInfos.andThen { c\u2026Data, containerId))\n    }");
      return result;
   }

   private final List<Bes3Component> toBes3Components(Collection<? extends Component> $this$toBes3Components) {
      Iterable $this$map$iv = $this$toBes3Components;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Component it = (Component)item$iv$iv;
         Collection bes3ComponentList = destination$iv$iv;
         bes3ComponentList.add(Bes3BaseBikeInformationService.Companion.toBes3Component(it));
      }

      return (List<Bes3Component>)destination$iv$iv;
   }

   private final Either<ErrorResult, Set<Pair<Bes3Component, IdentificationData>>> getComponentInformations(Set<? extends Bes3Component> blacklistedComponents) {
      Either connectedComponents = this.getConnectedComponents(blacklistedComponents);
      Either versionInfos = connectedComponents.andThen(lp$0 -> ProductionContainerFlashServiceImpl.getComponentInformations$lambda$35(this, (java.util.Set)lp$0));
      Intrinsics.checkNotNullExpressionValue(versionInfos, "versionInfos");
      return versionInfos;
   }

   private final Either<ErrorResult, Set<Bes3Component>> getConnectedComponents(Set<? extends Bes3Component> componentBlacklist) {
      Either result = this.bes3Bike.getMessageBusComponentsConnected().mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getConnectedComponents$lambda$37(componentBlacklist, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "bes3Bike.getMessageBusCo\u2026Collectors.toSet())\n    }");
      return result;
   }

   private final void writeManufactureLogEntry(LogEntry logEntry, ManufactureLogEntryFactory.FLASH_RESULT flashResult) {
      if (logEntry != null) {
         logEntry.setFlashResult(flashResult.name());
         this.bus.rpcAsync(AddLogEntry.INSTANCE, logEntry, ProductionContainerFlashServiceImpl.writeManufactureLogEntry$1.INSTANCE);
      }
   }

   private static final List checkCompatibility$lambda$0(
      ProductionContainerFlashServiceImpl this$0, IdentificationData $versionInfo, ComponentResources resources
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($versionInfo, "$versionInfo");
      ForceFlashMode forceFlashMode = ForceFlashMode.BOOTLOADER;
      Intrinsics.checkNotNullExpressionValue(resources, "resources");
      return this$0.getFirmwareAndBootloaderForComponent($versionInfo, forceFlashMode, resources).swap().orElse(CollectionsKt.emptyList());
   }

   private static final Boolean getThingsToUpload$isAvailableOnBike__proxy(AssistModeData p0$$this$) {
      return p0$$this$.isAvailableOnBike();
   }

   private static final ErrorResult getThingsToUpload$lambda$5$lambda$2$lambda$1(List it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return new Composed(it);
   }

   private static final Either getThingsToUpload$lambda$5$lambda$2(
      ProductionContainerFlashServiceImpl this$0,
      Pair $versionInfo,
      ForceFlashMode $forceFlashMode,
      Collection $blacklistedComponentsConfiguration,
      Set $assistModeIds,
      ConfigurationData $configData,
      ComponentResources resources
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($forceFlashMode, "$forceFlashMode");
      Intrinsics.checkNotNullParameter($blacklistedComponentsConfiguration, "$blacklistedComponentsConfiguration");
      Intrinsics.checkNotNullParameter($configData, "$configData");
      IdentificationData identificationData = (IdentificationData)$versionInfo.getSecond();
      Intrinsics.checkNotNullExpressionValue(resources, "resources");
      Either result = this$0.getFirmwareAndBootloaderForComponent(identificationData, $forceFlashMode, resources)
         .mapLeft(ProductionContainerFlashServiceImpl::getThingsToUpload$lambda$5$lambda$2$lambda$1);
      List applications = resources.getApplications();
      Intrinsics.checkNotNullExpressionValue($assistModeIds, "assistModeIds");
      return result.and(this$0.getApplicationsForComponent($blacklistedComponentsConfiguration, applications, $assistModeIds, $configData));
   }

   private static final Set getThingsToUpload$lambda$5$lambda$3(Pair pair) {
      Set a = (Set)pair.component1();
      Set b = (Set)pair.component2();
      Intrinsics.checkNotNullExpressionValue(a, "a");
      Intrinsics.checkNotNullExpressionValue(b, "b");
      return SetsKt.plus(a, b);
   }

   private static final Pair getThingsToUpload$lambda$5$lambda$4(Pair $versionInfo, Set it) {
      return TuplesKt.to($versionInfo, it);
   }

   private static final Either getThingsToUpload$lambda$5(
      ProductionContainerFlashServiceImpl this$0,
      long $productionContainerId,
      ForceFlashMode $forceFlashMode,
      Collection $blacklistedComponentsConfiguration,
      Set $assistModeIds,
      ConfigurationData $configData,
      Pair versionInfo
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($forceFlashMode, "$forceFlashMode");
      Intrinsics.checkNotNullParameter($blacklistedComponentsConfiguration, "$blacklistedComponentsConfiguration");
      Intrinsics.checkNotNullParameter($configData, "$configData");
      return this$0.bus
         .rpcSync(GetResourcesForComponent.INSTANCE, new Pair<>($productionContainerId, (IdentificationData)versionInfo.getSecond()))
         .andThen(lp$0 -> ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$5$lambda$2(this$0, versionInfo, $forceFlashMode, $blacklistedComponentsConfiguration, $assistModeIds, $configData, lp$0))
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$5$lambda$3((kotlin.Pair)lp$0))
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$5$lambda$4(versionInfo, (java.util.Set)lp$0));
   }

   private static final Pair getThingsToUpload$lambda$8$lambda$6(Pair pair) {
      return (Pair)pair.getFirst();
   }

   private static final Set getThingsToUpload$lambda$8$lambda$7(Pair pair) {
      return (Set)pair.getSecond();
   }

   private static final Map getThingsToUpload$lambda$8(Stream results) {
      return (Map)results.collect(
         Collectors.toMap(
            lp$0 -> ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$8$lambda$6((kotlin.Pair)lp$0), lp$0 -> ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$8$lambda$7((kotlin.Pair)lp$0)
         )
      );
   }

   private static final boolean getApplicationsForComponent$lambda$10(
      ProductionContainerFlashServiceImpl this$0, Set $assistModeIds, ConfigurationData $configData, WithResource hasPathWithResource
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($assistModeIds, "$assistModeIds");
      Intrinsics.checkNotNullParameter($configData, "$configData");
      Intrinsics.checkNotNullExpressionValue(hasPathWithResource, "hasPathWithResource");
      return this$0.shouldSelectApplication($assistModeIds, $configData, hasPathWithResource);
   }

   private static final Builder getCompleteConfiguration$lambda$11(ProductionContainerFlashServiceImpl this$0, BikeProductionData $configData, Builder builder) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($configData, "$configData");
      Intrinsics.checkNotNullExpressionValue(builder, "builder");
      return this$0.addBikeIdToCompleteConfigurationBuilderIfNeeded(builder, $configData);
   }

   private static final Builder getCompleteConfiguration$lambda$12(Pair pair) {
      Builder first = (Builder)pair.component1();
      ProductionContainerData second = (ProductionContainerData)pair.component2();
      Intrinsics.checkNotNullExpressionValue(second, "second");
      return first.productionContainer(second);
   }

   private static final Set collectFilesForTransfer$lambda$15(Map it) {
      return CollectionsKt.toSet(CollectionsKt.flatten(it.values()));
   }

   private static final Either startTransfer$lambda$17(
      ProductionContainerFlashServiceImpl this$0,
      String $smSerialNumber,
      CompleteConfiguration $configuration,
      BikeProductionData $productionData,
      Set components
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($smSerialNumber, "$smSerialNumber");
      Intrinsics.checkNotNullParameter($configuration, "$configuration");
      Intrinsics.checkNotNullParameter($productionData, "$productionData");
      boolean forceFlashFlag = $productionData.getForceFlashMode().getBrcForceFlashFlag();
      Intrinsics.checkNotNullExpressionValue(components, "components");
      Iterable $this$associateWith$iv = components;
      boolean forceFlashFlagCopy = forceFlashFlag;
      CompleteConfiguration configurationCopy = $configuration;
      String smSerialNumberCopy = $smSerialNumber;
      ProductionContainerFlashServiceImpl self = this$0;
      LinkedHashMap result$iv = new LinkedHashMap(
         RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16)
      );
      Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;

      for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
         Map componentResourcesMap = result$iv;
         Pair it = (Pair)element$iv$iv;
         Object componentKey = element$iv$iv;
         Map targetMap = componentResourcesMap;
         Set emptyResources = SetsKt.emptySet();
         targetMap.put(componentKey, emptyResources);
      }

      Map componentResourcesMapCopy = result$iv;
      return self.uploadEverythingAndCreateLogEntry(smSerialNumberCopy, configurationCopy, forceFlashFlagCopy, componentResourcesMapCopy);
   }

   private static final Either startTransfer$lambda$19(ProductionContainerFlashServiceImpl this$0, BikeProductionData $productionData, Pair pair) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($productionData, "$productionData");
      Map firmwaresAndResources = (Map)pair.component1();
      CompleteConfiguration configuration = (CompleteConfiguration)pair.component2();
      Map serialNumber = firmwaresAndResources;
      ProductionContainerFlashServiceImpl self = this$0;
      Map $this$flatMapTo$iv$iv = serialNumber;
      var destination$iv$iv = new ArrayList();

      for (Entry element$iv$iv : (Set<Entry>)$this$flatMapTo$iv$iv.entrySet()) {
         Entry it = element$iv$iv;
         var list$iv$iv = (Iterable & Set)it.getValue();
         CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
      }

      self.logManifestMetaInformationToLogger(CollectionsKt.toSet(destination$iv$iv));
      String serialNumberx = this$0.securityModuleService.getSerialNumber().getValue();
      Either result;
      if (serialNumberx != null) {
         result = this$0.uploadEverythingAndCreateLogEntry(
            serialNumberx, configuration, $productionData.getForceFlashMode().getBrcForceFlashFlag(), firmwaresAndResources
         );
      } else {
         result = Either.left(new ErrorMessage("Serial number of security module is null"));
         Intrinsics.checkNotNullExpressionValue(result, "{\n        Either.left(Er\u2026module is null\"))\n      }");
      }

      return result;
   }

   private static final SubscribableProgress uploadEverythingAndCreateLogEntry$lambda$25(
      ProductionContainerFlashServiceImpl this$0, LogEntry $logEntry, CompleteConfiguration $configuration, Bes3BikeUpdate p
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($configuration, "$configuration");
      return this$0.postProcessUploadProgress($logEntry, $configuration, p.getProgress());
   }

   private static final void postProcessUploadProgress$lambda$29(
      ProductionContainerFlashServiceImpl this$0, CompleteConfiguration $configuration, LogEntry $logEntry, Boolean completed
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($configuration, "$configuration");
      if (Intrinsics.areEqual(true, completed)) {
         if (this$0.isBduMissingOrNotToConfigure($configuration)) {
            this$0.writeManufactureLogEntry($logEntry, ManufactureLogEntryFactory.FLASH_RESULT.SUCCESS_BUT_MISS_COMPONENTS);
         } else {
            this$0.writeManufactureLogEntry($logEntry, this$0.determineFlashResult($configuration));
         }
      }
   }

   private static final void postProcessUploadProgress$lambda$30(
      ProductionContainerFlashServiceImpl this$0, CompleteConfiguration $configuration, LogEntry $logEntry, ErrorResult aborted
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($configuration, "$configuration");
      if (aborted != null) {
         this$0.lbtpAdapter.resetStateMachine();
         if (this$0.isBduMissingOrNotToConfigure($configuration)) {
            this$0.writeManufactureLogEntry($logEntry, ManufactureLogEntryFactory.FLASH_RESULT.ERROR_BUT_MISS_COMPONENTS);
         } else {
            this$0.writeManufactureLogEntry($logEntry, ManufactureLogEntryFactory.FLASH_RESULT.BIKE_FAILED);
         }
      }
   }

   private static final Either getFirmwaresAndConfiguration$lambda$31(
      ProductionContainerFlashServiceImpl this$0, long $containerId, BikeProductionData $configData, Set components
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($configData, "$configData");
      Intrinsics.checkNotNullExpressionValue(components, "components");
      Collection identificationDatas = components;
      ConfigurationData configurationData = $configData.getConfigurationData();
      Intrinsics.checkNotNullExpressionValue(configurationData, "configData.configurationData");
      Set blacklistedComponents = $configData.getBlacklistedComponentsConfiguration();
      Intrinsics.checkNotNullExpressionValue(blacklistedComponents, "configData.blacklistedComponentsConfiguration");
      Collection blacklistedBes3Components = this$0.toBes3Components(blacklistedComponents);
      ForceFlashMode forceFlashMode = $configData.getForceFlashMode();
      Intrinsics.checkNotNullExpressionValue(forceFlashMode, "configData.forceFlashMode");
      return this$0.getThingsToUpload($containerId, identificationDatas, configurationData, blacklistedBes3Components, forceFlashMode).and(this$0.getCompleteConfiguration($configData, $containerId));
   }

   private static final Pair getComponentInformations$lambda$35$lambda$34$lambda$33(Bes3Component $c, IdentificationData it) {
      return TuplesKt.to($c, it);
   }

   private static final Either getComponentInformations$lambda$35$lambda$34(ProductionContainerFlashServiceImpl this$0, Bes3Component c) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bes3BusBikeInformationService bes3BikeValue = this$0.bes3Bike;
      Intrinsics.checkNotNullExpressionValue(c, "c");
      return bes3BikeValue.getAdapter(c)
         .getIdentificationData()
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getComponentInformations$lambda$35$lambda$34$lambda$33(c, lp$0));
   }

   private static final Either getComponentInformations$lambda$35(ProductionContainerFlashServiceImpl this$0, Set cs) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(cs, "cs");
      return (Either)cs.stream().map(lp$0 -> ProductionContainerFlashServiceImpl.getComponentInformations$lambda$35$lambda$34(this$0, (com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component)lp$0)).collect(EitherUtils.setCollectDirect());
   }

   private static final boolean getConnectedComponents$lambda$37$lambda$36(Set $componentBlacklist, Bes3Component c) {
      Intrinsics.checkNotNullParameter($componentBlacklist, "$componentBlacklist");
      return !$componentBlacklist.contains(c);
   }

   private static final Set getConnectedComponents$lambda$37(Set $componentBlacklist, List components) {
      Intrinsics.checkNotNullParameter($componentBlacklist, "$componentBlacklist");
      return (Set)components.stream().filter(lp$0 -> ProductionContainerFlashServiceImpl.getConnectedComponents$lambda$37$lambda$36($componentBlacklist, (com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component)lp$0)).collect(Collectors.toSet());
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   public static final Logger access$getLOGGER$cp$ProductionContainerFlashServiceImpl() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\f\u0010\u0006\u001a\u00020\u0007*\u00020\u0007H\u0002J\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerFlashServiceImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "trim",
            "Lcom/vdurmont/semver4j/Semver;",
            "",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final Semver trim(String $this$trim) {
         return this.trim(new Semver($this$trim));
      }

      private final Semver trim(Semver $this$trim) {
         Semver trimmedVersion = $this$trim.withClearedSuffixAndBuild();
         Intrinsics.checkNotNullExpressionValue(trimmedVersion, "withClearedSuffixAndBuild()");
         return trimmedVersion;
      }

      public static final Semver access$trim(ProductionContainerFlashServiceImpl.Companion $this, String $receiver) {
         return $this.trim($receiver);
      }

      public static final Semver access$trim(ProductionContainerFlashServiceImpl.Companion $this, Semver $receiver) {
         return $this.trim($receiver);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "",
            "e",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "invoke"
      }
   )
   static final class writeManufactureLogEntry$1 extends Lambda implements Function1 {
      public static final ProductionContainerFlashServiceImpl.writeManufactureLogEntry$1 INSTANCE = new ProductionContainerFlashServiceImpl.writeManufactureLogEntry$1();

      writeManufactureLogEntry$1() {
         super(1);
      }

      public final void invoke(@NotNull Either<ErrorResult, Unit> e) {
         Intrinsics.checkNotNullParameter(e, "e");
         e.handle(
            EitherUtils.log(ProductionContainerFlashServiceImpl.access$getLOGGER$cp$ProductionContainerFlashServiceImpl(), "Creating manufacture log entry failed."),
            ProductionContainerFlashServiceImpl.writeManufactureLogEntry$1::invoke$lambda$0
         );
      }

      private static final void invoke$lambda$0(Unit it) {
         ProductionContainerFlashServiceImpl.access$getLOGGER$cp$ProductionContainerFlashServiceImpl().info("Creating manufacture log entry was successful.");
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         this.invoke(((com.bosch.ebike.diagnostic.common.common.either.Either)p1));
         return kotlin.Unit.INSTANCE;
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod.SHORTEN.ordinal()] = 1;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
