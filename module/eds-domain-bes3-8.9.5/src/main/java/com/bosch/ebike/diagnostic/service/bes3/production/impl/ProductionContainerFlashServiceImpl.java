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
      Either var10000 = this.bus
         .rpcSync(GetResourcesForComponent.INSTANCE, new Pair<>(productionContainerId, versionInfo))
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.checkCompatibility$lambda$0(this, versionInfo, lp$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "bus\n      .rpcSync(Produ\u2026.orElse(listOf())\n      }");
      return var10000;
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
      Either var10000 = ((Either)identificationDatas.stream()
            .map(lp$0 -> (Either<Object, Object>)ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$5(this, productionContainerId, forceFlashMode, blacklistedComponentsConfiguration, assistModeIds, configData, lp$0))
            .collect(EitherUtils.streamCollectDirect()))
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getThingsToUpload$lambda$8((java.util.stream.Stream)lp$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "identificationDatas.stre\u2026 -> pair.second }))\n    }");
      return var10000;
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
      WithResource var10000 = resources.getBootloader();
      Bootloader bootloader = var10000 != null ? (Bootloader)var10000.getSelf() : null;
      ProductionContainerFlashServiceImpl.Companion var29 = Companion;
      String var10001 = firmware.getMinimumRequiredBootloaderVersion();
      Intrinsics.checkNotNullExpressionValue(var10001, "firmware.minimumRequiredBootloaderVersion");
      Semver requiredBlVersion = ProductionContainerFlashServiceImpl.Companion.access$trim(var29, var10001);
      Semver actualBlVersion = ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, versionInfo.getBootloaderVersion());
      boolean needsBlUpdate = requiredBlVersion.compareTo(actualBlVersion) > 0;
      List blErrors = this.validateBootloaderUpdate(bootloader, requiredBlVersion, versionInfo, actualBlVersion);
      if (needsBlUpdate) {
         CollectionsKt.addAll(errors, blErrors);
      }

      var $this$none$iv = blErrors;
      int $i$f$none = 0;
      boolean var30;
      if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
         var30 = true;
      } else {
         Iterator canSelectFirmware = $this$none$iv.iterator();

         while (true) {
            if (!canSelectFirmware.hasNext()) {
               var30 = true;
               break;
            }

            Object element$iv = canSelectFirmware.next();
            ErrorResult it = (ErrorResult)element$iv;
            int $i$a$$none$ProductionContainerFlashServiceImpl$getFirmwareAndBootloaderForComponent$canSelectBootloader$1 = 0;
            if (it instanceof BlMissing || it instanceof BlIncompatibleBlOutdated || it instanceof BlDowngrade) {
               var30 = false;
               break;
            }
         }
      }

      boolean canSelectBootloader;
      boolean var31;
      label116: {
         label115: {
            canSelectBootloader = var30;
            if (canSelectBootloader) {
               if (needsBlUpdate || forceFlashBootloader) {
                  break label115;
               }

               Intrinsics.checkNotNull(bootloader);
               if (this.isMinReqSwVersionGreaterThanActual(bootloader, versionInfo.getBootloaderVersion())) {
                  break label115;
               }
            }

            var31 = false;
            break label116;
         }

         var31 = true;
      }

      boolean selectBootloader = var31;
      Semver effectiveBootloaderVersion = versionInfo.getBootloaderVersion();
      if (selectBootloader) {
         WithResource var37 = resources.getBootloader();
         Intrinsics.checkNotNull(var37);
         newResources.add(var37);
         ProductionContainerFlashServiceImpl.Companion var32 = Companion;
         Intrinsics.checkNotNull(bootloader);
         var10001 = bootloader.getSoftwareVersion();
         Intrinsics.checkNotNullExpressionValue(var10001, "bootloader!!.softwareVersion");
         effectiveBootloaderVersion = ProductionContainerFlashServiceImpl.Companion.access$trim(var32, var10001);
      }

      boolean var34;
      label104: {
         if (!this.isMinReqBlVersionGreaterThanActual(firmware, effectiveBootloaderVersion)) {
            ProductionContainerFlashServiceImpl.Companion var33 = Companion;
            var10001 = firmware.getSoftwareVersion();
            Intrinsics.checkNotNullExpressionValue(var10001, "firmware.softwareVersion");
            if (ProductionContainerFlashServiceImpl.Companion.access$trim(var33, var10001)
                  .compareTo(ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, versionInfo.getSoftwareVersion()))
               >= 0) {
               var34 = true;
               break label104;
            }
         }

         var34 = false;
      }

      boolean canSelectFirmware = var34;
      if (this.isMinReqBlVersionGreaterThanActual(firmware, effectiveBootloaderVersion) && canSelectBootloader) {
         Collection var26 = errors;
         ProductionContainerFlashServiceImpl.Companion var41 = Companion;
         String var42 = firmware.getMinimumRequiredBootloaderVersion();
         Intrinsics.checkNotNullExpressionValue(var42, "firmware.minimumRequiredBootloaderVersion");
         var26.add(new SwIncompatibleBlOutdated(ProductionContainerFlashServiceImpl.Companion.access$trim(var41, var42)));
      } else {
         ProductionContainerFlashServiceImpl.Companion var35 = Companion;
         var10001 = firmware.getSoftwareVersion();
         Intrinsics.checkNotNullExpressionValue(var10001, "firmware.softwareVersion");
         if (ProductionContainerFlashServiceImpl.Companion.access$trim(var35, var10001)
               .compareTo(ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, versionInfo.getSoftwareVersion()))
            < 0) {
            Collection var25 = errors;
            ProductionContainerFlashServiceImpl.Companion var10002 = Companion;
            String var10003 = firmware.getSoftwareVersion();
            Intrinsics.checkNotNullExpressionValue(var10003, "firmware.softwareVersion");
            var25.add(new SwDowngrade(ProductionContainerFlashServiceImpl.Companion.access$trim(var10002, var10003)));
         }
      }

      boolean needsFirmware = inBootloader || selectBootloader || this.isMinReqSwVersionGreaterThanActual(firmware, versionInfo);
      boolean selectFirmware = forceFlashApplication || needsFirmware;
      if (canSelectFirmware && selectFirmware) {
         newResources.add(resources.getFirmware());
      }

      Either var36;
      if (!errors.isEmpty()) {
         var36 = Either.left(errors);
         Intrinsics.checkNotNullExpressionValue(var36, "{\n      Either.left(errors)\n    }");
      } else {
         var36 = Either.right(newResources);
         Intrinsics.checkNotNullExpressionValue(var36, "{\n      Either.right(newResources)\n    }");
      }

      return var36;
   }

   private final List<ErrorResult> validateBootloaderUpdate(
      Bootloader bootloader, Semver requiredBlVersion, IdentificationData versionInfo, Semver actualBlVersion
   ) {
      List errors = new ArrayList();
      if (bootloader == null) {
         errors.add(new BlMissing(requiredBlVersion));
      } else if (this.isMinReqBlVersionGreaterThanActual(bootloader, versionInfo)) {
         Collection var6 = errors;
         ProductionContainerFlashServiceImpl.Companion var10002 = Companion;
         String var10003 = bootloader.getMinimumRequiredBootloaderVersion();
         Intrinsics.checkNotNullExpressionValue(var10003, "bootloader.minimumRequiredBootloaderVersion");
         var6.add(new BlIncompatibleBlOutdated(ProductionContainerFlashServiceImpl.Companion.access$trim(var10002, var10003)));
      } else {
         ProductionContainerFlashServiceImpl.Companion var10000 = Companion;
         String var10001 = bootloader.getSoftwareVersion();
         Intrinsics.checkNotNullExpressionValue(var10001, "bootloader.softwareVersion");
         if (ProductionContainerFlashServiceImpl.Companion.access$trim(var10000, var10001).compareTo(actualBlVersion) < 0) {
            Collection var7 = errors;
            ProductionContainerFlashServiceImpl.Companion var8 = Companion;
            String var9 = bootloader.getSoftwareVersion();
            Intrinsics.checkNotNullExpressionValue(var9, "bootloader.softwareVersion");
            var7.add(new BlDowngrade(ProductionContainerFlashServiceImpl.Companion.access$trim(var8, var9)));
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
      Either var10000;
      if (!blacklistedComponentsConfiguration.contains(Bes3Component.Motor.INSTANCE)) {
         var10000 = Either.right(
            applications.stream().filter(lp$0 -> ProductionContainerFlashServiceImpl.getApplicationsForComponent$lambda$10(this, assistModeIds, configData, lp$0)).collect(Collectors.toSet())
         );
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.right(app\u2026ollectors.toSet()))\n    }");
      } else {
         var10000 = Either.right(SetsKt.emptySet());
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n      Either.right(setOf())\n    }");
      }

      return var10000;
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
      String var10000 = blOrFirmware.getMinimumRequiredOemSoftwareVersion();
      Intrinsics.checkNotNullExpressionValue(var10000, "blOrFirmware.minimumRequiredOemSoftwareVersion");
      String minReqVers = var10000;
      return ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, minReqVers)
            .compareTo(ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, swVersion))
         > 0;
   }

   private final boolean isMinReqBlVersionGreaterThanActual(HasVersions blOrFirmware, IdentificationData versionInfo) {
      return this.isMinReqBlVersionGreaterThanActual(blOrFirmware, versionInfo.getBootloaderVersion());
   }

   private final boolean isMinReqBlVersionGreaterThanActual(HasVersions blOrFirmware, Semver blVersion) {
      String var10000 = blOrFirmware.getMinimumRequiredBootloaderVersion();
      Intrinsics.checkNotNullExpressionValue(var10000, "blOrFirmware.minimumRequiredBootloaderVersion");
      String minReqVers = var10000;
      return ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, minReqVers)
            .compareTo(ProductionContainerFlashServiceImpl.Companion.access$trim(Companion, blVersion))
         > 0;
   }

   @NotNull
   public final UUID getNewOrExistingBikeId() {
      UUID existingId = this.getExistingBikeId();
      UUID var10000 = existingId;
      if (existingId == null) {
         var10000 = UUID.randomUUID();
         Intrinsics.checkNotNullExpressionValue(var10000, "randomUUID()");
      }

      return var10000;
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
      Either var10000 = Either.<ErrorResult, Builder>right(CompleteConfiguration.Companion.newBuilder().configurationContainer(configData))
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getCompleteConfiguration$lambda$11(this, configData, lp$0))
         .and(this.bus.rpcSync(GetProductionContainerData.INSTANCE, containerId))
         .mapRight(ProductionContainerFlashServiceImpl::getCompleteConfiguration$lambda$12)
         .mapRight(Builder::build);
      Intrinsics.checkNotNullExpressionValue(var10000, "right<ErrorResult, Compl\u2026iguration.Builder::build)");
      return var10000;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Set<WithResource<? extends HasPath>>> collectFilesForTransfer(@NotNull CollectFilesForTransferArgs args) {
      Intrinsics.checkNotNullParameter(args, "args");
      BikeProductionData productionData = args.getBikeProductionData();
      if (productionData.isEditWithoutContainer()) {
         Either var34 = Either.right(new LinkedHashSet());
         Intrinsics.checkNotNullExpressionValue(var34, "right(mutableSetOf())");
         return var34;
      }

      Long containerId = this.bus.read(productionData.getConfigurationData().getParent().getDataPoints().getProductionContainer());
      if (containerId == null) {
         LOGGER.error("No production container exists for this configuration!");
         Either var10000 = Either.left(InvalidArgument.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var10000, "left(ErrorResult.InvalidArgument)");
         return var10000;
      }

      long var10001 = containerId;
      Iterable $this$map$iv = args.getComponents();
      long var17 = var10001;
      ProductionContainerFlashServiceImpl var16 = this;
      int $i$f$filter = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         Pair var12 = (Pair)element$iv$iv;
         int $i$a$$filter$ProductionContainerFlashServiceImpl$collectFilesForTransfer$1 = 0;
         Component c = (Component)var12.component1();
         if (!productionData.getBlacklistedComponentsFlash().contains(c)) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      Collection var19 = (List)destination$iv$iv;
      $this$map$iv = var19;
      var17 = var17;
      var16 = var16;
      $i$f$filter = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$filterTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Pair var27 = (Pair)item$iv$iv;
         var19 = destination$iv$iv;
         int $i$a$$map$ProductionContainerFlashServiceImpl$collectFilesForTransfer$2 = 0;
         Component c = (Component)var27.component1();
         IdentificationData data = (IdentificationData)var27.component2();
         var19.add(TuplesKt.to(Bes3BaseBikeInformationService.Companion.toBes3Component(c), data));
      }

      var19 = (List)destination$iv$iv;
      Collection var10002 = var19;
      ConfigurationData var10003 = productionData.getConfigurationData();
      Intrinsics.checkNotNullExpressionValue(var10003, "productionData.configurationData");
      Either var4 = var16.getThingsToUpload(var17, var10002, var10003, SetsKt.emptySet(), ForceFlashMode.BOOTLOADER)
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.collectFilesForTransfer$lambda$15((java.util.Map)lp$0));
      Intrinsics.checkNotNullExpressionValue(var4, "getThingsToUpload(\n     \u2026s.flatten().toSet()\n    }");
      return var4;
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
         String var6 = this.securityModuleService.getSerialNumber().getValue();
         if (var6 == null) {
            Either var8 = Either.left(new ErrorMessage("Serial number of security module is null"));
            Intrinsics.checkNotNullExpressionValue(var8, "left(\n        ErrorResul\u2026ecurity module is null\"))");
            return var8;
         } else {
            String smSerialNumber = var6;
            Either var7 = this.getComponentInformations(SetsKt.emptySet()).andThen(lp$0 -> ProductionContainerFlashServiceImpl.startTransfer$lambda$17(this, smSerialNumber, configuration, productionData, lp$0));
            Intrinsics.checkNotNullExpressionValue(var7, "getComponentInformations\u2026With { setOf() })\n      }");
            return var7;
         }
      } else {
         Long containerId = this.bus.read(productionData.getConfigurationData().getParent().getDataPoints().getProductionContainer());
         if (containerId == null) {
            LOGGER.error("No production container exists for this configuration!");
            Either var5 = Either.left(InvalidArgument.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(var5, "left(ErrorResult.InvalidArgument)");
            return var5;
         } else {
            Either var10000 = this.getFirmwaresAndConfiguration(productionData, containerId)
               .andThen(lp$0 -> ProductionContainerFlashServiceImpl.startTransfer$lambda$19(this, productionData, lp$0))
               .observeLeft(EitherUtils.log(LOGGER));
            Intrinsics.checkNotNullExpressionValue(var10000, "getFirmwaresAndConfigura\u2026(EitherUtils.log(LOGGER))");
            return var10000;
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
      int $i$f$map = 0;
      Iterable logEntry = resources;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(resources, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : logEntry) {
         Pair element$iv$iv = (Pair)item$iv$iv;
         Collection var30 = destination$iv$iv;
         int $i$a$$map$ProductionContainerFlashServiceImpl$uploadEverythingAndCreateLogEntry$componentsToConfigure$1 = 0;
         var30.add((Bes3Component)element$iv$iv.getFirst());
      }

      Set var10000 = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      Set var10002 = configuration.getBikeProductionData().getBlacklistedComponentsConfiguration();
      Intrinsics.checkNotNullExpressionValue(var10002, "configuration.bikeProduc\u2026edComponentsConfiguration");
      Set componentsToConfigure = SetsKt.minus(var10000, CollectionsKt.toSet(this.toBes3Components(var10002)));
      Iterable var32 = componentResourcesMap.values();
      int $i$f$flatMap = 0;
      var destination$iv$ivx = new ArrayList();
      int $i$f$flatMapTo = 0;

      for (Object element$iv$iv : var32) {
         Set resourcesx = (Set)element$iv$iv;
         int $i$a$$flatMap$ProductionContainerFlashServiceImpl$uploadEverythingAndCreateLogEntry$resources$1 = 0;
         Iterable $this$map$iv = resourcesx;
         int $i$f$mapx = 0;
         Iterable withResources = $this$map$iv;
         var destination$iv$ivxx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTox = 0;

         for (Object item$iv$iv : withResources) {
            WithResource result = (WithResource)item$iv$iv;
            Collection var24 = destination$iv$ivxx;
            int $i$a$$map$ProductionContainerFlashServiceImpl$uploadEverythingAndCreateLogEntry$resources$1$1 = 0;
            var24.add(result.getResource());
         }

         Iterable resourcesList = (Iterable)destination$iv$ivxx;
         CollectionsKt.addAll(destination$iv$ivx, resourcesList);
      }

      resources = CollectionsKt.toSet((Iterable & List)destination$iv$ivx);
      Map $this$map$iv = componentResourcesMap;
      int $i$f$mapx = 0;
      Map var40 = $this$map$iv;
      var destination$iv$ivxx = new ArrayList($this$map$iv.size());
      int $i$f$mapTox = 0;

      for (Entry item$iv$iv : (Set<Entry>)var40.entrySet()) {
         Entry var50 = item$iv$iv;
         Collection var66 = destination$iv$ivxx;
         int $i$a$$map$ProductionContainerFlashServiceImpl$uploadEverythingAndCreateLogEntry$componentVersionMap$1 = 0;
         Pair componentPair = (Pair)var50.getKey();
         Set withResources = (Set)var50.getValue();
         Iterable $this$map$ivx = withResources;
         int $i$f$mapxx = 0;
         Iterable var58 = $this$map$ivx;
         var destination$iv$ivxxx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
         int $i$f$mapToxx = 0;

         for (Object item$iv$ivx : var58) {
            WithResource it = (WithResource)item$iv$ivx;
            Collection var27 = destination$iv$ivxxx;
            int $i$a$$map$ProductionContainerFlashServiceImpl$uploadEverythingAndCreateLogEntry$componentVersionMap$1$hasPaths$1 = 0;
            var27.add(it.getSelf());
         }

         List hasPaths = (List)destination$iv$ivxxx;
         Semver firmware = this.getFirmwareSoftwareVersion(hasPaths);
         Semver bootloader = this.getBootloaderSoftwareVersion(hasPaths);
         Bes3Component component = (Bes3Component)componentPair.component1();
         IdentificationData identificationData = (IdentificationData)componentPair.component2();
         EffectiveVersions var67;
         Semver var69 = bootloader;
         if (bootloader == null) {
            var69 = identificationData.getBootloaderVersion();
         }

         Semver var10003 = firmware;
         if (firmware == null) {
            var10003 = identificationData.getSoftwareVersion();
         }

         var67 = new EffectiveVersions(var69, var10003);
         EffectiveVersions result = var67;
         var66.add(TuplesKt.to(component, result));
      }

      Map componentVersionMap = MapsKt.toMap((Iterable & List)destination$iv$ivxx);
      LogEntry logEntryx = this.manufactureLogEntryFactory.getLogEntry(configuration, componentVersionMap, hsmSerialNumber);
      Either var68 = this.bikeFlashService
         .uploadConfiguration(
            new BikeFlashUploadArgs.Configuration(
               resources,
               componentsToConfigure,
               configuration,
               new BikeFlashFlags(true, forceFlash, this.settings.get(Setting.OemFlashSuccessBikeShutdownWaitMs).longValue())
            )
         )
         .mapRight(lp$0 -> ProductionContainerFlashServiceImpl.uploadEverythingAndCreateLogEntry$lambda$25(this, logEntryx, configuration, (com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate)lp$0));
      Intrinsics.checkNotNullExpressionValue(var68, "bikeFlashService\n      .\u2026figuration, p.progress) }");
      return var68;
   }

   private final Semver getFirmwareSoftwareVersion(List<? extends HasPath> resources) {
      Iterable $this$filterIsInstance$iv = resources;
      int $i$f$filterIsInstance = 0;
      Iterable $this$mapTo$iv$iv = $this$filterIsInstance$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         if (element$iv$iv instanceof Firmware) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$filterIsInstance$iv = (Iterable & List)destination$iv$iv;
      $i$f$filterIsInstance = 0;
      $this$mapTo$iv$iv = $this$filterIsInstance$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filterIsInstance$iv, 10));
      $i$f$filterIsInstanceTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Firmware it = (Firmware)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int $i$a$$map$ProductionContainerFlashServiceImpl$getFirmwareSoftwareVersion$1 = 0;
         var11.add(SemverUtils.tryParseVersion(it.getSoftwareVersion()));
      }

      return CollectionsKt.firstOrNull((List<? extends Semver>)destination$iv$iv);
   }

   private final Semver getBootloaderSoftwareVersion(List<? extends HasPath> resources) {
      Iterable $this$map$iv = resources;
      int $i$f$filterIsInstance = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterIsInstanceTo = 0;

      for (Object element$iv$iv : $this$mapTo$iv$iv) {
         if (element$iv$iv instanceof Bootloader) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $i$f$filterIsInstance = 0;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      $i$f$filterIsInstanceTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bootloader it = (Bootloader)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int $i$a$$map$ProductionContainerFlashServiceImpl$getBootloaderSoftwareVersion$1 = 0;
         var11.add(SemverUtils.tryParseVersion(it.getSoftwareVersion()));
      }

      return CollectionsKt.firstOrNull((List<? extends Semver>)destination$iv$iv);
   }

   private final void logManifestMetaInformationToLogger(Set<? extends WithResource<? extends HasPath>> firmwares) {
      String ccfLogFormatter = "Manifest Meta Infos: {} | {} | {} | {} | {} | {}";
      String ucfLogFormatter = "Manifest Meta Infos: {} | {} | {} | {} | {} | {} | {}";
      Iterable $this$forEach$iv = firmwares;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         WithResource it = (WithResource)element$iv;
         int $i$a$$forEach$ProductionContainerFlashServiceImpl$logManifestMetaInformationToLogger$1 = 0;
         HasPath data = it.getSelf();
         if (data instanceof AssistMode) {
            Logger var10000 = LOGGER;
            Object[] var11 = new Object[]{
               "Application Assist Mode",
               ((AssistMode)data).getProductCode(),
               ((AssistMode)data).getVersion(),
               ((AssistMode)data).getId(),
               ((AssistMode)data).getFilename(),
               ((AssistMode)data).getPki()
            };
            var10000.info(ccfLogFormatter, var11);
         } else if (data instanceof Gear) {
            Logger var17 = LOGGER;
            Object[] var12 = new Object[]{
               "Application Gear",
               ((Gear)data).getProductCode(),
               ((Gear)data).getVersion(),
               ((Gear)data).getId(),
               ((Gear)data).getFilename(),
               ((Gear)data).getPki()
            };
            var17.info(ccfLogFormatter, var12);
         } else if (data instanceof SpeedRegion) {
            Logger var18 = LOGGER;
            Object[] var13 = new Object[]{
               "Application Speed Region",
               ((SpeedRegion)data).getProductCode(),
               ((SpeedRegion)data).getVersion(),
               ((SpeedRegion)data).getId(),
               ((SpeedRegion)data).getFilename(),
               ((SpeedRegion)data).getPki()
            };
            var18.info(ccfLogFormatter, var13);
         } else if (data instanceof Product) {
            Logger var19 = LOGGER;
            Object[] var14 = new Object[]{
               "Application Product",
               ((Product)data).getProductCode(),
               ((Product)data).getVersion(),
               ((Product)data).getId(),
               ((Product)data).getFilename(),
               ((Product)data).getPki()
            };
            var19.info(ccfLogFormatter, var14);
         } else if (data instanceof Firmware) {
            Logger var20 = LOGGER;
            Object[] var15 = new Object[]{
               "Firmware",
               ((Firmware)data).getProductCode(),
               ((Firmware)data).getSoftwareVersion(),
               ((Firmware)data).getHardwareSoftwareVersion(),
               ((Firmware)data).getMinimumRequiredBootloaderVersion(),
               ((Firmware)data).getFilename(),
               ((Firmware)data).getPki()
            };
            var20.info(ucfLogFormatter, var15);
         } else if (data instanceof Bootloader) {
            Logger var21 = LOGGER;
            Object[] var16 = new Object[]{
               "Bootloader",
               ((Bootloader)data).getProductCode(),
               ((Bootloader)data).getSoftwareVersion(),
               ((Bootloader)data).getHardwareSoftwareVersion(),
               ((Bootloader)data).getMinimumRequiredBootloaderVersion(),
               ((Bootloader)data).getFilename(),
               ((Bootloader)data).getPki()
            };
            var21.info(ucfLogFormatter, var16);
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
      InstallationMethod var10000 = configuration.getBikeProductionData().getInstallationMethod();
      return (var10000 == null ? -1 : ProductionContainerFlashServiceImpl.WhenMappings.$EnumSwitchMapping$0[var10000.ordinal()]) == 1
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
      Set var10002 = configData.getBlacklistedComponentsFlash();
      Intrinsics.checkNotNullExpressionValue(var10002, "configData.blacklistedComponentsFlash");
      Either versionInfos = this.getComponentInformations(CollectionsKt.toSet(this.toBes3Components(var10002)));
      Either var10000 = versionInfos.andThen(lp$0 -> ProductionContainerFlashServiceImpl.getFirmwaresAndConfiguration$lambda$31(this, containerId, configData, (java.util.Set)lp$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "versionInfos.andThen { c\u2026Data, containerId))\n    }");
      return var10000;
   }

   private final List<Bes3Component> toBes3Components(Collection<? extends Component> $this$toBes3Components) {
      Iterable $this$map$iv = $this$toBes3Components;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Component it = (Component)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int $i$a$$map$ProductionContainerFlashServiceImpl$toBes3Components$1 = 0;
         var11.add(Bes3BaseBikeInformationService.Companion.toBes3Component(it));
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
      Either var10000 = this.bes3Bike.getMessageBusComponentsConnected().mapRight(lp$0 -> ProductionContainerFlashServiceImpl.getConnectedComponents$lambda$37(componentBlacklist, lp$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "bes3Bike.getMessageBusCo\u2026Collectors.toSet())\n    }");
      return var10000;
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
      ForceFlashMode var10002 = ForceFlashMode.BOOTLOADER;
      Intrinsics.checkNotNullExpressionValue(resources, "resources");
      return this$0.getFirmwareAndBootloaderForComponent($versionInfo, var10002, resources).swap().orElse(CollectionsKt.emptyList());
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
      IdentificationData var10001 = (IdentificationData)$versionInfo.getSecond();
      Intrinsics.checkNotNullExpressionValue(resources, "resources");
      Either var10000 = this$0.getFirmwareAndBootloaderForComponent(var10001, $forceFlashMode, resources)
         .mapLeft(ProductionContainerFlashServiceImpl::getThingsToUpload$lambda$5$lambda$2$lambda$1);
      List var10003 = resources.getApplications();
      Intrinsics.checkNotNullExpressionValue($assistModeIds, "assistModeIds");
      return var10000.and(this$0.getApplicationsForComponent($blacklistedComponentsConfiguration, var10003, $assistModeIds, $configData));
   }

   private static final Set getThingsToUpload$lambda$5$lambda$3(Pair var0) {
      Set a = (Set)var0.component1();
      Set b = (Set)var0.component2();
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

   private static final Builder getCompleteConfiguration$lambda$12(Pair var0) {
      Builder first = (Builder)var0.component1();
      ProductionContainerData second = (ProductionContainerData)var0.component2();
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
      boolean var10003 = $productionData.getForceFlashMode().getBrcForceFlashFlag();
      Intrinsics.checkNotNullExpressionValue(components, "components");
      Iterable $this$associateWith$iv = components;
      boolean var17 = var10003;
      CompleteConfiguration var16 = $configuration;
      String var15 = $smSerialNumber;
      ProductionContainerFlashServiceImpl var14 = this$0;
      int $i$f$associateWith = 0;
      LinkedHashMap result$iv = new LinkedHashMap(
         RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault($this$associateWith$iv, 10)), 16)
      );
      Iterable $this$associateWithTo$iv$iv = $this$associateWith$iv;
      int $i$f$associateWithTo = 0;

      for (Object element$iv$iv : $this$associateWithTo$iv$iv) {
         Map var10000 = result$iv;
         Pair it = (Pair)element$iv$iv;
         Object var19 = element$iv$iv;
         Map var18 = var10000;
         int $i$a$$associateWith$ProductionContainerFlashServiceImpl$startTransfer$1$1 = 0;
         Set var20 = SetsKt.emptySet();
         var18.put(var19, var20);
      }

      Map var21 = result$iv;
      return var14.uploadEverythingAndCreateLogEntry(var15, var16, var17, var21);
   }

   private static final Either startTransfer$lambda$19(ProductionContainerFlashServiceImpl this$0, BikeProductionData $productionData, Pair var2) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($productionData, "$productionData");
      Map firmwaresAndResources = (Map)var2.component1();
      CompleteConfiguration configuration = (CompleteConfiguration)var2.component2();
      Map serialNumber = firmwaresAndResources;
      ProductionContainerFlashServiceImpl var14 = this$0;
      int $i$f$flatMap = 0;
      Map $this$flatMapTo$iv$iv = serialNumber;
      var destination$iv$iv = new ArrayList();
      int $i$f$flatMapTo = 0;

      for (Entry element$iv$iv : (Set<Entry>)$this$flatMapTo$iv$iv.entrySet()) {
         Entry it = element$iv$iv;
         int $i$a$$flatMap$ProductionContainerFlashServiceImpl$startTransfer$2$1 = 0;
         var list$iv$iv = (Iterable & Set)it.getValue();
         CollectionsKt.addAll(destination$iv$iv, list$iv$iv);
      }

      var14.logManifestMetaInformationToLogger(CollectionsKt.toSet(destination$iv$iv));
      String serialNumberx = this$0.securityModuleService.getSerialNumber().getValue();
      Either var10000;
      if (serialNumberx != null) {
         var10000 = this$0.uploadEverythingAndCreateLogEntry(
            serialNumberx, configuration, $productionData.getForceFlashMode().getBrcForceFlashFlag(), firmwaresAndResources
         );
      } else {
         var10000 = Either.left(new ErrorMessage("Serial number of security module is null"));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n        Either.left(Er\u2026module is null\"))\n      }");
      }

      return var10000;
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
      Collection var10002 = components;
      ConfigurationData var10003 = $configData.getConfigurationData();
      Intrinsics.checkNotNullExpressionValue(var10003, "configData.configurationData");
      Set var10005 = $configData.getBlacklistedComponentsConfiguration();
      Intrinsics.checkNotNullExpressionValue(var10005, "configData.blacklistedComponentsConfiguration");
      Collection var10004 = this$0.toBes3Components(var10005);
      ForceFlashMode var5 = $configData.getForceFlashMode();
      Intrinsics.checkNotNullExpressionValue(var5, "configData.forceFlashMode");
      return this$0.getThingsToUpload($containerId, var10002, var10003, var10004, var5).and(this$0.getCompleteConfiguration($configData, $containerId));
   }

   private static final Pair getComponentInformations$lambda$35$lambda$34$lambda$33(Bes3Component $c, IdentificationData it) {
      return TuplesKt.to($c, it);
   }

   private static final Either getComponentInformations$lambda$35$lambda$34(ProductionContainerFlashServiceImpl this$0, Bes3Component c) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bes3BusBikeInformationService var10000 = this$0.bes3Bike;
      Intrinsics.checkNotNullExpressionValue(c, "c");
      return var10000.getAdapter(c)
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
         Semver var10000 = $this$trim.withClearedSuffixAndBuild();
         Intrinsics.checkNotNullExpressionValue(var10000, "withClearedSuffixAndBuild()");
         return var10000;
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
         int[] var0 = new int[com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod.values().length];
         var0[com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod.SHORTEN.ordinal()] = 1;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
