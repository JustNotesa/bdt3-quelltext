package com.bosch.ebike.diagnostic.service.bes3.production.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ComponentResources;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ProductionContainerRepr;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.WithResource;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.MoreThanOneFileFound;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.NoContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Delete;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.DeleteById;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetById;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetByIdAndTransform;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWithCustomQuery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Put;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasPath;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasProductCode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerFile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.BusErrorResult.NotSupported;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.GetResourceById;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ProductionContainerParser;
import com.bosch.ebike.diagnostic.service.bes3.container.util.ConfigurationDataExportContainer;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00f2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0002`aB\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007B'\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\b\u0010\u001c\u001a\u00020\u001aH\u0014J2\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u000f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"H\u0016J$\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&H\u0016J\u001c\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J*\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-H\u0002J*\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0*0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u00100\u001a\u00020&H\u0002J*\u00101\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002020*0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u00100\u001a\u00020&H\u0016J&\u00103\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u0001020\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-H\u0002JN\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H50*0\u0018\"\b\b\u0000\u00105*\u0002062\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H509082\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u00100\u001a\u00020&H\u0002J*\u0010:\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0*0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u00100\u001a\u00020&H\u0016J$\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020;0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-H\u0002J*\u0010=\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0*0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u00100\u001a\u00020&H\u0002J0\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u0001020\u00182\u0018\u0010@\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u0002020\u00180*H\u0002J*\u0010A\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0*0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u00100\u001a\u00020&H\u0002J\u001c\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010D\u001a\u00020#H\u0016J\u001c\u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\u001a\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u00182\u0006\u0010\u001b\u001a\u00020\u000fJ$\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020G0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020-H\u0016J\"\u0010H\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0*0\u00182\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J*\u0010J\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0*0\u00182\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u00100\u001a\u00020&H\u0002J$\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u00020OH\u0016J$\u0010P\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000f0\u00182\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020OH\u0016J\u001c\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00100\u00182\u0006\u0010\u001b\u001a\u00020\u000fH\u0004J\u001c\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010\u001b\u001a\u00020\u000fH\u0004J\u001c\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00120\u00182\u0006\u0010\u001b\u001a\u00020\u000fH\u0004J\u0010\u0010W\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u0014H\u0016J!\u0010X\u001a\u00060YR\u00020\u00002\u0006\u0010N\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001fH\u0000\u00a2\u0006\u0002\bZJ\u001a\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020O0\u00182\u0006\u0010\u001e\u001a\u00020\u001fJ$\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u00182\u0006\u0010]\u001a\u00020^2\u0006\u0010_\u001a\u00020#H\u0002R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00140\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "zipFileHelper",
         "Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;",
         "productionContainerParser",
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ProductionContainerParser;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ProductionContainerParser;)V",
         "absConfigs",
         "Lcom/google/common/cache/LoadingCache;",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/abs/AbsConfigData;",
         "backingFiles",
         "",
         "containers",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
         "profiling_callCount",
         "",
         "deleteProductionContainer",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "id",
         "doInit",
         "exportConfigurations",
         "path",
         "Ljava/nio/file/Path;",
         "productionContainerId",
         "configurationData",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "findProductionContainer",
         "brandId",
         "",
         "releaseSetId",
         "getAbsConfigData",
         "getApplicationsForComponent",
         "Ljava/util/stream/Stream;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
         "bikeVersion",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "getAssistModeData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/AssistMode;",
         "productCode",
         "getBootloaderData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Bootloader;",
         "getBootloaderForComponent",
         "getDataForProductCode",
         "T",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasProductCode;",
         "getter",
         "Ljava/util/function/Function;",
         "",
         "getFirmwareData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Firmware;",
         "getFirmwareForComponent",
         "getGearData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Gear;",
         "getMatchingBootloaderFromOptionalResults",
         "eithers",
         "getProductData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Product;",
         "getProductionContainerData",
         "forConfig",
         "getProductionContainerFile",
         "getResourcesForComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ComponentResources;",
         "getResourcesInContainer",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "getSpeedRegionData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/SpeedRegion;",
         "importParsedProductionContainer",
         "containerPath",
         "data",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
         "importProductionContainerDirect",
         "fileHolder",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerFile;",
         "repr",
         "loadAbsConfigDataFromDb",
         "loadContainerDataFromDb",
         "loadContainerFileDataFromDb",
         "loadProductionContainer",
         "mkResource",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerServiceImpl$ProductionContainerResource;",
         "mkResource$eds_domain_bes3",
         "parseContainer",
         "saveConfigurationDataToZip",
         "fs",
         "Ljava/nio/file/FileSystem;",
         "config",
         "Companion",
         "ProductionContainerResource",
         "eds-domain-bes3"
   }
)
public class ProductionContainerServiceImpl extends AbstractService implements ProductionContainerService {
   @NotNull
   public static final ProductionContainerServiceImpl.Companion Companion = new ProductionContainerServiceImpl.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final ZipFileHelper zipFileHelper;
   @NotNull
   private final Settings settings;
   @NotNull
   private final ProductionContainerParser productionContainerParser;
   @NotNull
   private final LoadingCache<Long, ProductionContainerData> containers;
   @NotNull
   private final LoadingCache<Long, AbsConfigData> absConfigs;
   @NotNull
   private final LoadingCache<Long, byte[]> backingFiles;
   private int profiling_callCount;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionContainerService.class);
   public static final int INPUT_STREAM_BUFFER_SIZE = 65536;
   @NotNull
   private static final String DATABASE_CALLS_MSG = "database calls: {}";

   @Inject
   private ProductionContainerServiceImpl(Bus bus, ZipFileHelper zipFileHelper, Settings settings, ProductionContainerParser productionContainerParser) {
      super(CollectionsKt.emptyList());
      this.bus = bus;
      this.zipFileHelper = zipFileHelper;
      this.settings = settings;
      this.productionContainerParser = productionContainerParser;
      LoadingCache loadingCache = CacheBuilder.newBuilder()
         .maximumSize(this.settings.get(Setting.ProductionContainerCacheSize).longValue())
         .softValues()
         .expireAfterAccess(this.settings.get(Setting.ProductionContainerCacheExpiryTime).longValue(), TimeUnit.MINUTES)
         .build(new ProductionContainerServiceImpl.$1(this));
      Intrinsics.checkNotNullExpressionValue(loadingCache, "newBuilder()\n      .maxi\u2026ndling\n        }\n      })");
      this.containers = loadingCache;
      loadingCache = CacheBuilder.newBuilder()
         .maximumSize(this.settings.get(Setting.ProductionContainerCacheSize).longValue())
         .softValues()
         .expireAfterAccess(this.settings.get(Setting.ProductionContainerCacheExpiryTime).longValue(), TimeUnit.MINUTES)
         .build(new ProductionContainerServiceImpl.$2(this));
      Intrinsics.checkNotNullExpressionValue(loadingCache, "newBuilder()\n      .maxi\u2026ndling\n        }\n      })");
      this.absConfigs = loadingCache;
      loadingCache = CacheBuilder.newBuilder()
         .maximumSize(this.settings.get(Setting.ProductionContainerFileCacheSize).longValue())
         .build(new ProductionContainerServiceImpl.$3(this));
      Intrinsics.checkNotNullExpressionValue(loadingCache, "newBuilder()\n      .maxi\u2026ndling\n        }\n      })");
      this.backingFiles = loadingCache;
   }

   public ProductionContainerServiceImpl(@NotNull Bus bus, @NotNull Settings settings) {
      this(bus, new ZipFileHelper(settings), settings, new ProductionContainerParser(settings));
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(settings, "settings");
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   @Override
   public Either<ErrorResult, Long> importParsedProductionContainer(@NotNull Path containerPath, @NotNull ProductionContainerRepr data) {
      Intrinsics.checkNotNullParameter(containerPath, "containerPath");
      Intrinsics.checkNotNullParameter(data, "data");

      try {
         var e = new BufferedInputStream(new FileInputStream(containerPath.toFile()), 65536);
         Throwable closeThrowable = null;

         try {
            BufferedInputStream inputStream = e;
            ProductionContainerFile fileHolder = new ProductionContainerFile();
            fileHolder.setBackingContainer(inputStream.readAllBytes());
            return this.importProductionContainerDirect(fileHolder, data);
         } catch (Throwable caughtThrowable) {
            closeThrowable = caughtThrowable;
            throw caughtThrowable;
         } finally {
            CloseableKt.closeFinally(e, closeThrowable);
         }
      } catch (IOException e) {
         Either leftValue = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(leftValue, "left(ErrorResult.ExceptionThrown(e))");
         return leftValue;
      }
   }

   @NotNull
   @Override
   public Either<ErrorResult, Long> importProductionContainerDirect(@NotNull ProductionContainerFile fileHolder, @NotNull ProductionContainerRepr repr) {
      Intrinsics.checkNotNullParameter(fileHolder, "fileHolder");
      Intrinsics.checkNotNullParameter(repr, "repr");
      ProductionContainerData data = repr.getData();
      AbsConfigData absConfigData = repr.getAbsData();
      Either result = this.bus
         .rpcSync(Put.INSTANCE, fileHolder)
         .observeRight(data::setFileId)
         .sequence(() -> ProductionContainerServiceImpl.importProductionContainerDirect$lambda$1(this, absConfigData))
         .observeRight(data::setAbsConfigId)
         .sequence(() -> ProductionContainerServiceImpl.importProductionContainerDirect$lambda$2(this, data))
         .mapRight(lp$0 -> ProductionContainerServiceImpl.importProductionContainerDirect$lambda$3(this, data, (Long)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "bus.rpcSync(Database.Met\u2026iner(data)\n      id\n    }");
      return result;
   }

   @NotNull
   public final ProductionContainerServiceImpl.ProductionContainerResource mkResource$eds_domain_bes3(@NotNull ProductionContainerData data, @NotNull Path path) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(path, "path");
      ZipFileHelper zipHelper = this.zipFileHelper;
      Long dbId = data.getDbId();
      Intrinsics.checkNotNullExpressionValue(dbId, "data.dbId");
      return new ProductionContainerServiceImpl.ProductionContainerResource(this, zipHelper, dbId.longValue(), path);
   }

   @Override
   public void loadProductionContainer(@NotNull ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      this.containers.put(data.getDbId(), data);
      data.getFilePaths()
         .stream()
         .map(lp$0 -> ProductionContainerServiceImpl.loadProductionContainer$lambda$4(this, data, lp$0))
         .forEach(lp$0 -> ProductionContainerServiceImpl.loadProductionContainer$lambda$5(this, lp$0));
   }

   @NotNull
   @Override
   public Either<ErrorResult, Stream<Resource>> getResourcesInContainer(long id) {
      Either result = this.getProductionContainerData(id).andThen(lp$0 -> ProductionContainerServiceImpl.getResourcesInContainer$lambda$7(this, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "getProductionContainerDa\u2026eamCollectDirect())\n    }");
      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Long> findProductionContainer(@NotNull String brandId, @NotNull String releaseSetId) {
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(releaseSetId, "releaseSetId");
      Either result = this.bus
         .rpcSync(
            (Method<Function3<? super CriteriaBuilder, ? super CriteriaQuery<ProductionContainerData>, ? super EntityManager, ? extends CriteriaQuery<ProductionContainerData>>, List<ProductionContainerData>>)(
               new GetWithCustomQuery<>(ProductionContainerData.class)
            ),
            new ProductionContainerServiceImpl.findProductionContainer$1(brandId, releaseSetId)
         )
         .andThen(ProductionContainerServiceImpl::findProductionContainer$lambda$9);
      Intrinsics.checkNotNullExpressionValue(result, "brandId: String, release\u2026NoContainerData }\n      }");
      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, ProductionContainerData> getProductionContainerData(@NotNull ConfigurationData forConfig) {
      Intrinsics.checkNotNullParameter(forConfig, "forConfig");
      ConfigurationSet parentConfigSet = forConfig.getParent();
      if (parentConfigSet == null) {
         Either missingParentLeft = Either.left(InvalidArgument.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(missingParentLeft, "left(ErrorResult.InvalidArgument)");
         return missingParentLeft;
      } else {
         ConfigurationSet configSet = parentConfigSet;
         Long productionContainerIdValue = this.bus.read(configSet.getDataPoints().getProductionContainer());
         if (productionContainerIdValue != null) {
            long productionContainerId = productionContainerIdValue;
            return this.getProductionContainerData(productionContainerId);
         } else {
            Either missingContainerLeft = Either.left(InvalidArgument.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(missingContainerLeft, "left(\n      ErrorResult.InvalidArgument)");
            return missingContainerLeft;
         }
      }
   }

   @NotNull
   @Override
   public Either<ErrorResult, ProductionContainerData> getProductionContainerData(long id) {
      Either result;
      try {
         Either rightValue = Either.right(this.containers.get(id));
         Intrinsics.checkNotNullExpressionValue(rightValue, "{\n      Either.right(containers[id])\n    }");
         result = rightValue;
      } catch (Exception e) {
         LOGGER.error("Error loading container", e);
         Either leftValue = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(leftValue, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         result = leftValue;
      }

      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, AbsConfigData> getAbsConfigData(long id) {
      Either result;
      try {
         Either rightValue = Either.right(this.absConfigs.get(id));
         Intrinsics.checkNotNullExpressionValue(rightValue, "{\n      Either.right(absConfigs[id])\n    }");
         result = rightValue;
      } catch (Exception e) {
         LOGGER.error("Error loading abs config", e);
         Either leftValue = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(leftValue, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         result = leftValue;
      }

      return result;
   }

   @NotNull
   public final Either<ErrorResult, byte[]> getProductionContainerFile(long id) {
      Either result;
      try {
         Either rightValue = Either.right(this.backingFiles.get(id));
         Intrinsics.checkNotNullExpressionValue(rightValue, "{\n      Either.right(backingFiles[id])\n    }");
         result = rightValue;
      } catch (Exception e) {
         LOGGER.error("Error loading container file", e);
         Either leftValue = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(leftValue, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         result = leftValue;
      }

      return result;
   }

   @NotNull
   protected final Either<ErrorResult, ProductionContainerData> loadContainerDataFromDb(long id) {
      int previousCallCount = this.profiling_callCount++;
      LOGGER.trace("database calls: {}", this.profiling_callCount);
      return this.bus.rpcSync((Method<Long, ProductionContainerData>)(new GetById<>(ProductionContainerData.class)), id);
   }

   @NotNull
   protected final Either<ErrorResult, AbsConfigData> loadAbsConfigDataFromDb(long id) {
      int previousCallCount = this.profiling_callCount++;
      LOGGER.trace("database calls: {}", this.profiling_callCount);
      return this.bus.rpcSync((Method<Long, AbsConfigData>)(new GetById<>(AbsConfigData.class)), id);
   }

   @NotNull
   protected final Either<ErrorResult, byte[]> loadContainerFileDataFromDb(long id) {
      int previousCallCount = this.profiling_callCount++;
      LOGGER.trace("database calls: {}", this.profiling_callCount);
      return this.bus
         .rpcSync(
            new GetByIdAndTransform<>(ProductionContainerFile.class), new Pair<>(id, ProductionContainerServiceImpl::loadContainerFileDataFromDb$lambda$10)
         );
   }

   private final <T extends HasProductCode> Either<ErrorResult, Stream<T>> getDataForProductCode(
      Function<ProductionContainerData, Collection<T>> getter, long id, String productCode
   ) {
      Either result = this.getProductionContainerData(id).mapRight(lp$0 -> ProductionContainerServiceImpl.getDataForProductCode$lambda$12(getter, productCode, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "getProductionContainerDa\u2026ode).find()\n      }\n    }");
      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Stream<Firmware>> getFirmwareData(long id, @NotNull String productCode) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      return this.getDataForProductCode(ProductionContainerServiceImpl::getFirmwareData$lambda$13, id, productCode);
   }

   @NotNull
   @Override
   public Either<ErrorResult, Stream<Bootloader>> getBootloaderData(long id, @NotNull String productCode) {
      Intrinsics.checkNotNullParameter(productCode, "productCode");
      return this.getDataForProductCode(ProductionContainerServiceImpl::getBootloaderData$lambda$14, id, productCode);
   }

   private final Either<ErrorResult, Stream<Gear>> getGearData(long id, String productCode) {
      return this.getDataForProductCode(ProductionContainerServiceImpl::getGearData$lambda$15, id, productCode);
   }

   private final Either<ErrorResult, Stream<AssistMode>> getAssistModeData(long id, String productCode) {
      return this.getDataForProductCode(ProductionContainerServiceImpl::getAssistModeData$lambda$16, id, productCode);
   }

   private final Either<ErrorResult, Stream<Product>> getProductData(long id, String productCode) {
      return this.getDataForProductCode(ProductionContainerServiceImpl::getProductData$lambda$17, id, productCode);
   }

   private final Either<ErrorResult, Stream<SpeedRegion>> getSpeedRegionData(long id, String productCode) {
      return this.getDataForProductCode(ProductionContainerServiceImpl::getSpeedRegionData$lambda$18, id, productCode);
   }

   private final Either<ErrorResult, Firmware> getFirmwareForComponent(long id, IdentificationData bikeVersion) {
      String productCode = bikeVersion.getProductCode();
      Either result = this.getFirmwareData(id, productCode).andThen(lp$0 -> ProductionContainerServiceImpl.getFirmwareForComponent$lambda$19(bikeVersion, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "getFirmwareData(id, prod\u2026Version, firmwares)\n    }");
      return result;
   }

   private final Either<ErrorResult, Bootloader> getBootloaderForComponent(long id, IdentificationData bikeVersion) {
      String productCode = bikeVersion.getProductCode();
      Either result = this.getBootloaderData(id, productCode)
         .mapRight(lp$0 -> ProductionContainerServiceImpl.getBootloaderForComponent$lambda$21(bikeVersion, lp$0))
         .andThen(lp$0 -> ProductionContainerServiceImpl.getBootloaderForComponent$lambda$22(this, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "getBootloaderData(id, pr\u2026nalResults(eithers)\n    }");
      return result;
   }

   private final Either<ErrorResult, Bootloader> getMatchingBootloaderFromOptionalResults(Stream<Either<ErrorResult, Bootloader>> eithers) {
      List<Either<ErrorResult, Bootloader>> rights = eithers.filter(Either::isRight).collect(Collectors.toList());
      if (rights.size() == 1) {
         Either rightValue = ((Either)rights.get(0)).mapRight(lp$0 -> ProductionContainerServiceImpl.getMatchingBootloaderFromOptionalResults$lambda$23((com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader)lp$0));
         Intrinsics.checkNotNullExpressionValue(rightValue, "rights[0].mapRight { it }");
         return rightValue;
      } else if (rights.size() > 1) {
         List availableHwSwVersions = rights.stream().map(Either::getRight).map(Bootloader::getHardwareSoftwareVersion).collect(Collectors.toList());
         Intrinsics.checkNotNullExpressionValue(availableHwSwVersions, "availableHwSwVersions");
         Either leftValue = Either.left(new MoreThanOneFileFound(availableHwSwVersions));
         Intrinsics.checkNotNullExpressionValue(leftValue, "left(ProductionContainer\u2026d(availableHwSwVersions))");
         return leftValue;
      } else {
         Either emptyRightValue = Either.right(null);
         Intrinsics.checkNotNullExpressionValue(emptyRightValue, "right(null)");
         return emptyRightValue;
      }
   }

   private final Either<ErrorResult, Stream<HasPath>> getApplicationsForComponent(long id, IdentificationData bikeVersion) {
      String productCode = bikeVersion.getProductCode();
      Either[] applicationResults = new Either[]{
         this.getGearData(id, productCode),
         this.getAssistModeData(id, productCode),
         this.getProductData(id, productCode),
         this.getSpeedRegionData(id, productCode)
      };
      Stream apps = Stream.of(applicationResults).map(lp$0 -> ProductionContainerServiceImpl.getApplicationsForComponent$lambda$24(ProductionContainerServiceImpl.getApplicationsForComponent$apps$1.INSTANCE, lp$0));
      Either result = ((Either)apps.collect(EitherUtils.streamCollectDirect()))
         .mapRight(lp$0 -> ProductionContainerServiceImpl.getApplicationsForComponent$lambda$25((java.util.stream.Stream)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "apps.collect(EitherUtils\u2026unction.identity())\n    }");
      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, ComponentResources> getResourcesForComponent(long id, @NotNull IdentificationData bikeVersion) {
      Intrinsics.checkNotNullParameter(bikeVersion, "bikeVersion");
      Either firmware = this.getFirmwareForComponent(id, bikeVersion).andThen(lp$0 -> ProductionContainerServiceImpl.getResourcesForComponent$registerResource(this, id, lp$0));
      Either bootloader = this.getBootloaderForComponent(id, bikeVersion).andThen(lp$0 -> ProductionContainerServiceImpl.getResourcesForComponent$lambda$28(this, id, (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader)lp$0));
      Either result = this.getApplicationsForComponent(id, bikeVersion).andThen(lp$0 -> ProductionContainerServiceImpl.getResourcesForComponent$lambda$29(this, id, (java.util.stream.Stream)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "getApplicationsForCompon\u2026istCollectDirect())\n    }");
      Either applications = result;
      result = firmware.and(bootloader, applications).mapRight(lp$0 -> ProductionContainerServiceImpl.getResourcesForComponent$lambda$30((kotlin.Triple)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "firmware.and(bootloader,\u2026rst, second, third)\n    }");
      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> exportConfigurations(
      @NotNull Path path, long productionContainerId, @NotNull List<? extends ConfigurationData> configurationData
   ) {
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(configurationData, "configurationData");
      if (configurationData.size() <= this.settings.get(Setting.ConfigurationImportAndExportLimit).intValue()) {
         Either result = this.getProductionContainerData(productionContainerId)
            .andThen(lp$0 -> ProductionContainerServiceImpl.exportConfigurations$lambda$31(this, lp$0))
            .andThen(lp$0 -> ProductionContainerServiceImpl.exportConfigurations$lambda$35(path, this, configurationData, (byte[])lp$0));
         Intrinsics.checkNotNullExpressionValue(result, "getProductionContainerDa\u2026n))\n          }\n        }");
         return result;
      } else {
         LOGGER.error("Container contains too many configurations ({}) for export.", configurationData.size());
         Either leftValue = Either.left(ZipFileHelper.TooManyZipFileEntries);
         Intrinsics.checkNotNullExpressionValue(leftValue, "left(ZipFileHelper.TooManyZipFileEntries)");
         return leftValue;
      }
   }

   private final Either<ErrorResult, Unit> saveConfigurationDataToZip(FileSystem fs, ConfigurationData config) {
      try {
         String uuidValue = UUID.randomUUID().toString();
         Intrinsics.checkNotNullExpressionValue(uuidValue, "randomUUID().toString()");
         String filename = uuidValue;
         if (Database.skipDbIntegrityCheck(this.settings)) {
            config.setDbChecksum(config.generateChecksum());
            config.getAssistModes().forEach(ProductionContainerServiceImpl::saveConfigurationDataToZip$lambda$36);
         }

         ConfigurationDataExportContainer exportContainer = new ConfigurationDataExportContainer.Builder(config).build();
         this.zipFileHelper.addJsonToZip(fs, ProductionContainerParser.CONFIGS_DIRECTORY.resolve(filename + ".json"), exportContainer);
      } catch (Exception exception) {
         Either leftValue = Either.left(new ExceptionThrown(exception));
         Intrinsics.checkNotNullExpressionValue(leftValue, "left(ErrorResult.ExceptionThrown(exception))");
         return leftValue;
      }

      Either rightValue = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(rightValue, "right(Unit)");
      return rightValue;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> deleteProductionContainer(long id) {
      Either result = this.getProductionContainerData(id).andThen(lp$0 -> ProductionContainerServiceImpl.deleteProductionContainer$lambda$39(this, id, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "getProductionContainerDa\u2026ods.Delete, data) }\n    }");
      return result;
   }

   @NotNull
   public final Either<ErrorResult, ProductionContainerRepr> parseContainer(@NotNull Path path) {
      Intrinsics.checkNotNullParameter(path, "path");
      return this.productionContainerParser.parseContainer(path);
   }

   private static final Either<ErrorResult, Long> importProductionContainerDirect$lambda$1(ProductionContainerServiceImpl this$0, AbsConfigData $absConfigData) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($absConfigData, "$absConfigData");
      return this$0.bus.rpcSync(Put.INSTANCE, $absConfigData);
   }

   private static final Either<ErrorResult, Long> importProductionContainerDirect$lambda$2(ProductionContainerServiceImpl this$0, ProductionContainerData $data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($data, "$data");
      return this$0.bus.rpcSync(Put.INSTANCE, $data);
   }

   private static final Long importProductionContainerDirect$lambda$3(ProductionContainerServiceImpl this$0, ProductionContainerData $data, Long id) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($data, "$data");
      this$0.loadProductionContainer($data);
      return id;
   }

   private static final ProductionContainerServiceImpl.ProductionContainerResource loadProductionContainer$lambda$4(
      ProductionContainerServiceImpl this$0, ProductionContainerData $data, Path path
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($data, "$data");
      Intrinsics.checkNotNullExpressionValue(path, "path");
      return this$0.mkResource$eds_domain_bes3($data, path);
   }

   private static final void loadProductionContainer$lambda$5(
      ProductionContainerServiceImpl this$0, ProductionContainerServiceImpl.ProductionContainerResource it
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bus bus = this$0.bus;
      Method registerResourceMethod = RegisterResource.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      bus.rpcSync(registerResourceMethod, it);
   }

   private static final Either<ErrorResult, Resource> getResourcesInContainer$lambda$7$lambda$6(ProductionContainerServiceImpl this$0, Path it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bus bus = this$0.bus;
      Method getResourceByIdMethod = GetResourceById.INSTANCE;
      String resourceId = HasPath.getResourceIdFromPath(it);
      Intrinsics.checkNotNullExpressionValue(resourceId, "getResourceIdFromPath(it)");
      return bus.rpcSync(getResourceByIdMethod, resourceId);
   }

   private static final Either<ErrorResult, Stream<Resource>> getResourcesInContainer$lambda$7(ProductionContainerServiceImpl this$0, ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return data.getFilePaths()
         .stream()
         .map(lp$0 -> ProductionContainerServiceImpl.getResourcesInContainer$lambda$7$lambda$6(this$0, lp$0))
         .collect(EitherUtils.streamCollectDirect());
   }

   private static final ErrorResult findProductionContainer$lambda$9$lambda$8() {
      return NoContainerData.INSTANCE;
   }

   private static final Either<ErrorResult, Long> findProductionContainer$lambda$9(List<? extends DatabaseObject> it) {
      return Either.fromOptional(it.stream().findAny().map(DatabaseObject::getDbId), () -> ProductionContainerServiceImpl.findProductionContainer$lambda$9$lambda$8());
   }

   private static final Either loadContainerFileDataFromDb$lambda$10(ProductionContainerFile it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return Either.right(it.getBackingContainer());
   }

   private static final boolean getDataForProductCode$lambda$12$lambda$11(String $productCode, HasProductCode firmware) {
      Intrinsics.checkNotNullParameter($productCode, "$productCode");
      Intrinsics.checkNotNullParameter(firmware, "firmware");
      return Pattern.compile(Bike.convertProductCodeToRegex(firmware.getProductCode())).matcher($productCode).find();
   }

   private static final Stream getDataForProductCode$lambda$12(Function $getter, String $productCode, ProductionContainerData data) {
      Intrinsics.checkNotNullParameter($getter, "$getter");
      Intrinsics.checkNotNullParameter($productCode, "$productCode");
      return ((Collection)$getter.apply(data)).stream().filter(lp$0 -> ProductionContainerServiceImpl.getDataForProductCode$lambda$12$lambda$11($productCode, (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasProductCode)lp$0));
   }

   private static final Collection getFirmwareData$lambda$13(ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return data.getSoftware().getFirmware();
   }

   private static final Collection getBootloaderData$lambda$14(ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return data.getSoftware().getBootloader();
   }

   private static final Collection getGearData$lambda$15(ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return data.getApplications().getGear();
   }

   private static final Collection getAssistModeData$lambda$16(ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return data.getApplications().getAssistModes();
   }

   private static final Collection getProductData$lambda$17(ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return data.getApplications().getProduct();
   }

   private static final Collection getSpeedRegionData$lambda$18(ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return data.getApplications().getSpeedRegion();
   }

   private static final Either getFirmwareForComponent$lambda$19(IdentificationData $bikeVersion, Stream firmwares) {
      Intrinsics.checkNotNullParameter($bikeVersion, "$bikeVersion");
      ProductionContainerService.Companion companion = ProductionContainerService.Companion;
      Intrinsics.checkNotNullExpressionValue(firmwares, "firmwares");
      return companion.getFirmwareForComponent($bikeVersion, firmwares);
   }

   private static final Either getBootloaderForComponent$lambda$21$lambda$20(IdentificationData $bikeVersion, Bootloader it) {
      Intrinsics.checkNotNullParameter($bikeVersion, "$bikeVersion");
      return ProductionContainerService.Companion.checkVersions$eds_domain_bes3($bikeVersion, it);
   }

   private static final Stream getBootloaderForComponent$lambda$21(IdentificationData $bikeVersion, Stream firmwares) {
      Intrinsics.checkNotNullParameter($bikeVersion, "$bikeVersion");
      return firmwares.map(lp$0 -> ProductionContainerServiceImpl.getBootloaderForComponent$lambda$21$lambda$20($bikeVersion, (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader)lp$0));
   }

   private static final Either getBootloaderForComponent$lambda$22(ProductionContainerServiceImpl this$0, Stream eithers) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(eithers, "eithers");
      return this$0.getMatchingBootloaderFromOptionalResults(eithers);
   }

   private static final Bootloader getMatchingBootloaderFromOptionalResults$lambda$23(Bootloader it) {
      return it;
   }

   private static final Either getApplicationsForComponent$lambda$24(Function1 $tmp0, Either p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (Either)$tmp0.invoke(p0);
   }

   private static final Stream getApplicationsForComponent$lambda$25(Stream it) {
      return it.flatMap(Function.identity());
   }

   private static final WithResource getResourcesForComponent$registerResource$lambda$26(HasPath $t, Resource it) {
      Intrinsics.checkNotNullParameter($t, "$t");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return new WithResource<>($t, it);
   }

   private static final <T extends HasPath> Either<ErrorResult, WithResource<T>> getResourcesForComponent$registerResource(
      ProductionContainerServiceImpl this$0, long $id, T t
   ) {
      Bus bus = this$0.bus;
      Method registerResourceMethod = RegisterResource.INSTANCE;
      ZipFileHelper zipHelper = this$0.zipFileHelper;
      Path filePath = t.getFilePath();
      Intrinsics.checkNotNullExpressionValue(filePath, "t.filePath");
      return bus.<ProductionContainerServiceImpl.ProductionContainerResource, Resource>rpcSync(
            registerResourceMethod, this$0.new ProductionContainerResource(this$0, zipHelper, $id, filePath)
         )
         .mapRight(lp$0 -> ProductionContainerServiceImpl.getResourcesForComponent$registerResource$lambda$26(t, (com.bosch.ebike.diagnostic.common.common.file.Resource)lp$0));
   }

   private static final WithResource getResourcesForComponent$registerResourceNullable$lambda$27(WithResource it) {
      return it;
   }

   private static final <T extends HasPath> Either<ErrorResult, WithResource<T>> getResourcesForComponent$registerResourceNullable(
      ProductionContainerServiceImpl this$0, long $id, T t
   ) {
      Either result;
      label16: {
         if (t != null) {
            HasPath p0 = t;
            result = getResourcesForComponent$registerResource(this$0, $id, p0);
            if (result != null) {
               result = result.mapRight(lp$0 -> ProductionContainerServiceImpl.getResourcesForComponent$registerResourceNullable$lambda$27((com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.WithResource)lp$0));
               break label16;
            }
         }

         result = null;
      }

      if (result == null) {
         result = Either.right(null);
         Intrinsics.checkNotNullExpressionValue(result, "right(null)");
      }

      return result;
   }

   private static final Either getResourcesForComponent$lambda$28(ProductionContainerServiceImpl this$0, long $id, Bootloader it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return getResourcesForComponent$registerResourceNullable(this$0, $id, it);
   }

   private static final Either<ErrorResult, List<WithResource<HasPath>>> getResourcesForComponent$lambda$29(ProductionContainerServiceImpl this$0, long $id, Stream<HasPath> applications) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return applications.map(lp$0 -> ProductionContainerServiceImpl.getResourcesForComponent$registerResource(this$0, $id, lp$0)).collect(EitherUtils.listCollectDirect());
   }

   private static final ComponentResources getResourcesForComponent$lambda$30(Triple triple) {
      WithResource first = (WithResource)triple.component1();
      WithResource second = (WithResource)triple.component2();
      List third = (List)triple.component3();
      Intrinsics.checkNotNullExpressionValue(first, "first");
      Intrinsics.checkNotNullExpressionValue(third, "third");
      return new ComponentResources(first, second, third);
   }

   private static final Either<ErrorResult, byte[]> exportConfigurations$lambda$31(ProductionContainerServiceImpl this$0, ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Long fileId = data.getFileId();
      Intrinsics.checkNotNullExpressionValue(fileId, "data.fileId");
      return this$0.getProductionContainerFile(fileId.longValue());
   }

   private static final Either<ErrorResult, Unit> exportConfigurations$lambda$35$lambda$34$lambda$33$lambda$32(
      ConfigurationData $config, ProductionContainerServiceImpl this$0, FileSystem $fs
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($fs, "$fs");
      $config.setFolderFromId(this$0.bus);
      Intrinsics.checkNotNullExpressionValue($config, "config");
      return this$0.saveConfigurationDataToZip($fs, $config);
   }

   private static final Supplier<Either<ErrorResult, Unit>> exportConfigurations$lambda$35$lambda$34$lambda$33(
      ProductionContainerServiceImpl this$0, FileSystem $fs, ConfigurationData config
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($fs, "$fs");
      return () -> ProductionContainerServiceImpl.exportConfigurations$lambda$35$lambda$34$lambda$33$lambda$32(config, this$0, $fs);
   }

   private static final Either<ErrorResult, Unit> exportConfigurations$lambda$35$lambda$34(
      ProductionContainerServiceImpl this$0, Path $path, List<? extends ConfigurationData> $configurationData, FileSystem fs
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($path, "$path");
      Intrinsics.checkNotNullParameter($configurationData, "$configurationData");
      Intrinsics.checkNotNullParameter(fs, "fs");

      try {
         this$0.zipFileHelper.deleteFromZip(fs, ProductionContainerParser.CONFIGS_DIRECTORY);
      } catch (Exception exception) {
         // Kotlin kennt keine gepruefften Ausnahmen: der Original-Bytecode wirft die
         // IOException direkt (keine throws-Klausel) -> sneakyThrow, gleiche Instanz.
         throw ProductionContainerServiceImpl.<RuntimeException>sneakyThrow(new IOException("Unable to modify " + $path, exception));
      }

      return $configurationData.stream()
         .map(lp$0 -> ProductionContainerServiceImpl.exportConfigurations$lambda$35$lambda$34$lambda$33(this$0, fs, (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData)lp$0))
         .collect(EitherUtils.chainCollect(Unit.INSTANCE));
   }

   // Kotlin kennt keine gepruefften Ausnahmen: damit eine Exception unveraendert
   // (gleiche Instanz) weitergereicht werden kann.
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private static final Either exportConfigurations$lambda$35(Path $path, ProductionContainerServiceImpl this$0, List<? extends ConfigurationData> $configurationData, byte[] data) {
      Intrinsics.checkNotNullParameter($path, "$path");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($configurationData, "$configurationData");

      try {
         Files.write($path, data);
         return this$0.zipFileHelper.withZipFileSystem($path, lp$0 -> ProductionContainerServiceImpl.exportConfigurations$lambda$35$lambda$34(this$0, $path, $configurationData, lp$0));
      } catch (Exception exception) {
         try {
            Files.delete($path);
         } catch (IOException e) {
            LOGGER.error("Error deleting " + $path, e);
         }

         return Either.left(new ExceptionThrown(exception));
      }
   }

   private static final void saveConfigurationDataToZip$lambda$36(AssistModeData it) {
      it.setDbChecksum(it.generateChecksum());
   }

   private static final Either deleteProductionContainer$lambda$39$lambda$37(ProductionContainerServiceImpl this$0, Long $fileId) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bus bus = this$0.bus;
      Method deleteByIdMethod = new DeleteById<>(ProductionContainerFile.class);
      Intrinsics.checkNotNullExpressionValue($fileId, "fileId");
      return bus.rpcSync(deleteByIdMethod, $fileId);
   }

   private static final Either deleteProductionContainer$lambda$39$lambda$38(ProductionContainerServiceImpl this$0, ProductionContainerData $data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bus bus = this$0.bus;
      Method deleteMethod = Delete.INSTANCE;
      Intrinsics.checkNotNullExpressionValue($data, "data");
      return bus.rpcSync(deleteMethod, $data);
   }

   private static final Either deleteProductionContainer$lambda$39(ProductionContainerServiceImpl this$0, long $id, ProductionContainerData data) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Long fileId = data.getFileId();
      Long absConfigId = data.getAbsConfigId();
      this$0.containers.invalidate($id);
      this$0.backingFiles.invalidate(fileId);
      if (absConfigId != null) {
         this$0.absConfigs.invalidate(absConfigId);
      }

      Bus bus = this$0.bus;
      Method deleteByIdMethod = new DeleteById<>(AbsConfigData.class);
      Intrinsics.checkNotNullExpressionValue(absConfigId, "absConfigId");
      return bus.rpcSync(deleteByIdMethod, absConfigId)
         .sequence(() -> ProductionContainerServiceImpl.deleteProductionContainer$lambda$39$lambda$37(this$0, fileId))
         .sequence(() -> ProductionContainerServiceImpl.deleteProductionContainer$lambda$39$lambda$38(this$0, data));
   }

   @JvmStatic
   public static final boolean swVersionCheck(@NotNull Semver bikeSwVersion, @Nullable String containerSwVersion) {
      return Companion.swVersionCheck(bikeSwVersion, containerSwVersion);
   }

   @JvmStatic
   public static final boolean hardwareSoftwareVersionCheck(@NotNull Semver bikeHwSwVersion, @Nullable String containerHwSwVersion) {
      return Companion.hardwareSoftwareVersionCheck(bikeHwSwVersion, containerHwSwVersion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerServiceImpl$1",
            "Lcom/google/common/cache/CacheLoader;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
            "load",
            "key",
            "eds-domain-bes3"
      }
   )
   public static final class $1 extends CacheLoader {
      final ProductionContainerServiceImpl this$0;

      $1(ProductionContainerServiceImpl $receiver) {
         this.this$0 = $receiver;
      }

      @NotNull
      public ProductionContainerData load(long key) {
         Object rightValue = this.this$0.loadContainerDataFromDb(key).getRight();
         Intrinsics.checkNotNullExpressionValue(rightValue, "loadContainerDataFromDb(key).right");
         return (ProductionContainerData)rightValue;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object load(java.lang.Object p1) {
         return this.load(((java.lang.Number)p1).longValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerServiceImpl$2",
            "Lcom/google/common/cache/CacheLoader;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/abs/AbsConfigData;",
            "load",
            "key",
            "eds-domain-bes3"
      }
   )
   public static final class $2 extends CacheLoader {
      final ProductionContainerServiceImpl this$0;

      $2(ProductionContainerServiceImpl $receiver) {
         this.this$0 = $receiver;
      }

      @NotNull
      public AbsConfigData load(long key) {
         Object rightValue = this.this$0.loadAbsConfigDataFromDb(key).getRight();
         Intrinsics.checkNotNullExpressionValue(rightValue, "loadAbsConfigDataFromDb(key).right");
         return (AbsConfigData)rightValue;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object load(java.lang.Object p1) {
         return this.load(((java.lang.Number)p1).longValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0012\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0002H\u0016\u00a8\u0006\u0006",
      d2 = {
            "com/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerServiceImpl$3",
            "Lcom/google/common/cache/CacheLoader;",
            "",
            "",
            "load",
            "key",
            "eds-domain-bes3"
      }
   )
   public static final class $3 extends CacheLoader {
      final ProductionContainerServiceImpl this$0;

      $3(ProductionContainerServiceImpl $receiver) {
         this.this$0 = $receiver;
      }

      @NotNull
      public byte[] load(long key) {
         Object rightValue = this.this$0.loadContainerFileDataFromDb(key).getRight();
         Intrinsics.checkNotNullExpressionValue(rightValue, "loadContainerFileDataFromDb(key).right");
         return (byte[])rightValue;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object load(java.lang.Object p1) {
         return this.load(((java.lang.Number)p1).longValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerServiceImpl$Companion;",
            "",
            "()V",
            "DATABASE_CALLS_MSG",
            "",
            "INPUT_STREAM_BUFFER_SIZE",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "hardwareSoftwareVersionCheck",
            "",
            "bikeHwSwVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "containerHwSwVersion",
            "swVersionCheck",
            "bikeSwVersion",
            "containerSwVersion",
            "trimTag",
            "v",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final Semver trimTag(Semver v) {
         Semver trimmedVersion = v.withClearedSuffix().withClearedBuild();
         Intrinsics.checkNotNullExpressionValue(trimmedVersion, "v.withClearedSuffix().withClearedBuild()");
         return trimmedVersion;
      }

      @JvmStatic
      public final boolean swVersionCheck(@NotNull Semver bikeSwVersion, @Nullable String containerSwVersion) {
         Intrinsics.checkNotNullParameter(bikeSwVersion, "bikeSwVersion");
         return containerSwVersion == null ? false : this.trimTag(new Semver(containerSwVersion)).isGreaterThanOrEqualTo(this.trimTag(bikeSwVersion));
      }

      @JvmStatic
      public final boolean hardwareSoftwareVersionCheck(@NotNull Semver bikeHwSwVersion, @Nullable String containerHwSwVersion) {
         Intrinsics.checkNotNullParameter(bikeHwSwVersion, "bikeHwSwVersion");
         if (containerHwSwVersion == null) {
            return false;
         }

         Semver containerVersion = new Semver(containerHwSwVersion);
         return Intrinsics.areEqual(containerVersion.getMajor(), bikeHwSwVersion.getMajor());
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\u001c\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\"H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00058VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006#",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerServiceImpl$ProductionContainerResource;",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "zipFileHelper",
            "Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;",
            "dbId",
            "",
            "pathInContainer",
            "Ljava/nio/file/Path;",
            "(Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerServiceImpl;Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;JLjava/nio/file/Path;)V",
            "fileData",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "getFileData",
            "()Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "id",
            "",
            "getId",
            "()Ljava/lang/String;",
            "size",
            "getSize",
            "()Ljava/lang/Long;",
            "size$delegate",
            "Lkotlin/Lazy;",
            "equals",
            "",
            "other",
            "",
            "getContents",
            "offset",
            "",
            "hashCode",
            "writeBuffer",
            "b",
            "Ljava/nio/ByteBuffer;",
            "eds-domain-bes3"
      }
   )
   public final class ProductionContainerResource extends Resource {
      @NotNull
      private final ZipFileHelper zipFileHelper;
      private final long dbId;
      @NotNull
      private final Path pathInContainer;
      @NotNull
      private final Lazy size$delegate;
      final ProductionContainerServiceImpl this$0;

      public ProductionContainerResource(@NotNull ProductionContainerServiceImpl this$0, ZipFileHelper zipFileHelper, @NotNull long dbId, Path pathInContainer) {
         super();
         Intrinsics.checkNotNullParameter(zipFileHelper, "zipFileHelper");
         Intrinsics.checkNotNullParameter(pathInContainer, "pathInContainer");
         this.this$0 = this$0;
         this.zipFileHelper = zipFileHelper;
         this.dbId = dbId;
         this.pathInContainer = pathInContainer;
         this.size$delegate = LazyKt.lazy(new ProductionContainerServiceImpl.ProductionContainerResource.size$2(this));
      }

      @NotNull
      @Override
      public Either<ErrorResult, byte[]> getContents(int offset) {
         Either result = this.getFileData()
            .mapRight(ByteArrayInputStream::new)
            .mapRight(lp$0 -> ProductionContainerServiceImpl.ProductionContainerResource.getContents$lambda$0(this, offset, lp$0));
         Intrinsics.checkNotNullExpressionValue(result, "fileData.mapRight(::Byte\u2026ntainer), offset)\n      }");
         return result;
      }

      private final Either<ErrorResult, byte[]> getFileData() {
         Either result = this.this$0
            .getProductionContainerData(this.dbId)
            .andThen(lp$0 -> ProductionContainerServiceImpl.ProductionContainerResource._get_fileData_$lambda$1(this.this$0, lp$0));
         Intrinsics.checkNotNullExpressionValue(result, "getProductionContainerDa\u2026container.fileId)\n      }");
         return result;
      }

      @NotNull
      @Override
      public ErrorResult writeBuffer(@NotNull ByteBuffer b) {
         Intrinsics.checkNotNullParameter(b, "b");
         return new NotSupported(null);
      }

      @NotNull
      @Override
      public Long getSize() {
         Lazy sizeLazy = this.size$delegate;
         Object sizeValue = sizeLazy.getValue();
         Intrinsics.checkNotNullExpressionValue(sizeValue, "<get-size>(...)");
         return (Long)sizeValue;
      }

      @NotNull
      @Override
      public String getId() {
         String resourceId = HasPath.getResourceIdFromPath(this.pathInContainer);
         Intrinsics.checkNotNullExpressionValue(resourceId, "getResourceIdFromPath(pathInContainer)");
         return resourceId;
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (other != null && Intrinsics.areEqual(this.getClass(), other.getClass())) {
            ProductionContainerServiceImpl.ProductionContainerResource that = (ProductionContainerServiceImpl.ProductionContainerResource)other;
            return this.dbId == that.dbId && Intrinsics.areEqual(this.pathInContainer, that.pathInContainer);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         Object[] hashValues = new Object[]{this.dbId, this.pathInContainer};
         return Objects.hash(hashValues);
      }

      private static final byte[] getContents$lambda$0(
         ProductionContainerServiceImpl.ProductionContainerResource this$0, int $offset, ByteArrayInputStream stream
      ) {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         com.bosch.ebike.diagnostic.common.common.file.Resource.Companion companion = Resource.Companion;
         byte[] fileData = this$0.zipFileHelper.getFileDataFromZip(stream, this$0.pathInContainer);
         Intrinsics.checkNotNullExpressionValue(fileData, "zipFileHelper.getFileDat\u2026(stream, pathInContainer)");
         return companion.getPartial(fileData, $offset);
      }

      private static final Either _get_fileData_$lambda$1(ProductionContainerServiceImpl this$0, ProductionContainerData container) {
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         Intrinsics.checkNotNullParameter(container, "container");
         Long fileId = container.getFileId();
         Intrinsics.checkNotNullExpressionValue(fileId, "container.fileId");
         return this$0.getProductionContainerFile(fileId.longValue());
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
         d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "invoke", "()Ljava/lang/Long;"}
      )
      static final class size$2 extends Lambda<Long> implements Function0<Long> {
         final ProductionContainerServiceImpl.ProductionContainerResource this$0;

         size$2(ProductionContainerServiceImpl.ProductionContainerResource $receiver) {
            super(0);
            this.this$0 = $receiver;
         }

         public final Long invoke() {
            return this.this$0.getContents(0).mapRight(ProductionContainerServiceImpl.ProductionContainerResource.size$2::invoke$lambda$0).orElse(-1L);
         }

         private static final Long invoke$lambda$0(byte[] it) {
            return (long)it.length;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bH\n\u00a2\u0006\u0002\b\t",
      d2 = {
            "<anonymous>",
            "Ljakarta/persistence/criteria/CriteriaQuery;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
            "kotlin.jvm.PlatformType",
            "criteriaBuilder",
            "Ljakarta/persistence/criteria/CriteriaBuilder;",
            "q",
            "<anonymous parameter 2>",
            "Ljakarta/persistence/EntityManager;",
            "invoke"
      }
   )
   static final class findProductionContainer$1
      extends Lambda<CriteriaQuery<ProductionContainerData>>
      implements Function3<CriteriaBuilder, CriteriaQuery<ProductionContainerData>, EntityManager, CriteriaQuery<ProductionContainerData>> {
      final String $brandId;
      final String $releaseSetId;

      findProductionContainer$1(String $brandId, String $releaseSetId) {
         super(3);
         this.$brandId = $brandId;
         this.$releaseSetId = $releaseSetId;
      }

      public final CriteriaQuery<ProductionContainerData> invoke(
         @NotNull CriteriaBuilder criteriaBuilder, @NotNull CriteriaQuery<ProductionContainerData> q, @NotNull EntityManager entityManager
      ) {
         Intrinsics.checkNotNullParameter(criteriaBuilder, "criteriaBuilder");
         Intrinsics.checkNotNullParameter(q, "q");
         Intrinsics.checkNotNullParameter(entityManager, "<anonymous parameter 2>");
         Root root = q.from(ProductionContainerData.class);
         Predicate[] wherePredicates = new Predicate[2];
         Predicate[] brandIdPredicates = new Predicate[]{criteriaBuilder.equal(root.get(ProductionContainerData._containerBrandId.getName()), this.$brandId)};
         wherePredicates[0] = criteriaBuilder.and(brandIdPredicates);
         wherePredicates[1] = criteriaBuilder.equal(root.get(ProductionContainerData._releaseSetId.getName()), this.$releaseSetId);
         CriteriaQuery criteriaQuery = q.where(wherePredicates);
         Intrinsics.checkNotNullExpressionValue(criteriaQuery, "q.where(criteriaBuilder.\u2026tId.name), releaseSetId))");
         return criteriaQuery;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001az\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012(\u0012&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00050\u0005 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004 \u0003*<\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012(\u0012&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00050\u0005 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u00012:\u0010\u0006\u001a6\u0012\u0004\u0012\u00020\u0002\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0004 \u0003*\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u000e\b\u0001\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "Ljava/util/stream/Stream;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
            "it",
            "",
            "invoke"
      }
   )
   static final class getApplicationsForComponent$apps$1
      extends Lambda
      implements Function1 {
      public static final ProductionContainerServiceImpl.getApplicationsForComponent$apps$1 INSTANCE = new ProductionContainerServiceImpl.getApplicationsForComponent$apps$1();

      getApplicationsForComponent$apps$1() {
         super(1);
      }

      public final Either<ErrorResult, Stream<HasPath>> invoke(Either<ErrorResult, ? extends Stream<? extends Object>> it) {
         return it.mapRight(lp$0 -> ProductionContainerServiceImpl.getApplicationsForComponent$apps$1.invoke$lambda$0(ProductionContainerServiceImpl.getApplicationsForComponent$apps$1.$1.INSTANCE, lp$0));
      }

      private static final Stream<HasPath> invoke$lambda$0(Function1 $tmp0, Object p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return (Stream<HasPath>)$tmp0.invoke(p0);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00010\u00012\u001e\u0010\u0004\u001a\u001a\u0012\u0006\b\u0001\u0012\u00020\u0005 \u0003*\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0006",
         d2 = {
               "<anonymous>",
               "Ljava/util/stream/Stream;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
               "kotlin.jvm.PlatformType",
               "it2",
               "",
               "invoke"
         }
      )
      static final class $1 extends Lambda<Stream<HasPath>> implements Function1<Stream, Stream<HasPath>> {
         public static final ProductionContainerServiceImpl.getApplicationsForComponent$apps$1.$1 INSTANCE = new ProductionContainerServiceImpl.getApplicationsForComponent$apps$1.$1();

         $1() {
            super(1);
         }

         public final Stream<HasPath> invoke(Stream it2) {
            return it2.map(Function.identity());
         }
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((com.bosch.ebike.diagnostic.common.common.either.Either)p1));
      }
   }
}
