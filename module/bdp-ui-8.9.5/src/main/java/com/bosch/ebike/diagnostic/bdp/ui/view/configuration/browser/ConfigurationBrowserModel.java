package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.ExportConfigurations;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetAbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.DataPoints.IsCacheInitialized;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.UpdateConfigWithMove;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.UpdateFromDb;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Methods.CheckCompatibility;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Methods.StartTransfer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.idconflict.IdConflict.DataPoints.IsIdConflictPresent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.BrcClockState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.DataPoints.BrcTimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationDetails;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.dropdowntextfield.dropdown.ConfigurationItem;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.productionsettings.ArticleNumberMappingProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleService;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.io.File;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 z2\u00020\u00012\u00020\u0002:\u0001zB?\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u001a\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020>0\u00172\u0006\u0010?\u001a\u00020>J\u001a\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020>0\u00172\u0006\u0010A\u001a\u00020BJ\u0006\u0010C\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020DJ\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0EJ\f\u0010F\u001a\b\u0012\u0004\u0012\u00020*0)J\u000e\u0010G\u001a\u00020.2\u0006\u0010H\u001a\u00020IJ>\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020M2\u0006\u0010H\u001a\u00020I2\f\u0010N\u001a\b\u0012\u0004\u0012\u00020B0O2\u0018\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020K0\u00170-J\f\u0010/\u001a\b\u0012\u0004\u0012\u0002000EJ\u001a\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020R0\u00172\u0006\u0010S\u001a\u00020TJ\u0014\u0010U\u001a\u00020V2\f\u0010W\u001a\b\u0012\u0004\u0012\u00020X0OJ\u0006\u0010Y\u001a\u00020*J\u001a\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020>0\u00172\u0006\u0010[\u001a\u00020BJ\u0010\u0010\\\u001a\u0004\u0018\u00010\u00132\u0006\u0010A\u001a\u00020BJ\b\u0010]\u001a\u0004\u0018\u00010^J\u001c\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020T0\u00172\b\u0010`\u001a\u0004\u0018\u00010aJ\u0015\u0010b\u001a\u0004\u0018\u00010I2\u0006\u0010`\u001a\u00020a\u00a2\u0006\u0002\u0010cJ\u0006\u0010d\u001a\u00020.J\b\u0010e\u001a\u0004\u0018\u00010^J \u0010f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020>0\u00170g2\u0006\u0010[\u001a\u00020BJ\u0012\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020>0\u0017J\"\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020>0\u00172\u0006\u0010?\u001a\u00020>2\u0006\u0010j\u001a\u00020>J\u000e\u0010k\u001a\u00020K2\u0006\u0010(\u001a\u00020*J\u000e\u0010l\u001a\u00020K2\u0006\u0010A\u001a\u00020BJ\u0010\u0010m\u001a\u00020K2\u0006\u0010n\u001a\u000200H\u0016J\u0006\u0010o\u001a\u00020.J\u001a\u0010p\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u0002020\u00172\u0006\u0010q\u001a\u00020rJ\b\u0010s\u001a\u00020KH\u0016J\b\u0010t\u001a\u00020KH\u0016J\u001a\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020>0\u00172\u0006\u0010?\u001a\u00020>J\u0018\u0010v\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020K0\u00170gJ\u0006\u0010<\u001a\u00020DJ\u0010\u0010w\u001a\u00020K2\b\u0010x\u001a\u0004\u0018\u00010yR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00138F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178F\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 8F\u00a2\u0006\u0006\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010 8F\u00a2\u0006\u0006\u001a\u0004\b$\u0010\"R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010(\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010*0*0)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0-X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000&X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u00101\u001a\u000202\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00103R\u0013\u00104\u001a\u0004\u0018\u00010.8F\u00a2\u0006\u0006\u001a\u0004\b4\u00105R\u0013\u00106\u001a\u0004\u0018\u00010\u00138F\u00a2\u0006\u0006\u001a\u0004\b7\u0010\u0015R\u0013\u00108\u001a\u0004\u0018\u00010\u00138F\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u0015R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010:\u001a\u0004\u0018\u00010\u00138F\u00a2\u0006\u0006\u001a\u0004\b;\u0010\u0015R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006{",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationBrowserModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModuleModel;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ForceFlashController;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "articleNumberMappingProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/settings/productionsettings/ArticleNumberMappingProvider;",
         "uiExecutor",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;",
         "bikeFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "permissionModel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationBrowserPermissionModel;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "securityModuleService",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/bdp/ui/view/settings/productionsettings/ArticleNumberMappingProvider;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationBrowserPermissionModel;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleService;)V",
         "batteryLockKeyFromBdu",
         "",
         "getBatteryLockKeyFromBdu",
         "()Ljava/lang/String;",
         "bdpVersion",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/vdurmont/semver4j/Semver;",
         "getBdpVersion",
         "()Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "bikeConnectedAndReadOut",
         "Ljavafx/beans/property/BooleanProperty;",
         "bikeConnectedProperty",
         "bikeIdFromBdu",
         "Ljava/util/UUID;",
         "getBikeIdFromBdu",
         "()Ljava/util/UUID;",
         "bikeIdFromBrc",
         "getBikeIdFromBrc",
         "brcClockStateProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/timedate/TimeDateAddress$BrcClockState;",
         "browserMode",
         "Ljavafx/beans/property/SimpleObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationBrowserMode;",
         "kotlin.jvm.PlatformType",
         "dbUseOwnServerListener",
         "Ljava/util/function/Consumer;",
         "",
         "forceFlashModeProperty",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ForceFlashController$ForceFlashMode;",
         "isCacheInitializedProgress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "()Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "isIdConflictPresent",
         "()Ljava/lang/Boolean;",
         "noteFromBdu",
         "getNoteFromBdu",
         "oemBikeIdFromBdu",
         "getOemBikeIdFromBdu",
         "smSerialNumber",
         "getSmSerialNumber",
         "useRemoteDatabaseProperty",
         "addConfiguration",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "data",
         "addConfigurationData",
         "details",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ConfigurationDetails;",
         "bikeConnectedAndReadOutProperty",
         "Ljavafx/beans/property/ReadOnlyBooleanProperty;",
         "Ljavafx/beans/property/ReadOnlyObjectProperty;",
         "browserModeProperty",
         "doVersionsMatch",
         "productionContainerId",
         "",
         "exportConfigurations",
         "",
         "file",
         "Ljava/io/File;",
         "configurations",
         "",
         "consumer",
         "getAbsConfig",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/abs/AbsConfigData;",
         "productionContainer",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
         "getArticleNumberToConfigurationIdMapper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/settings/productionsettings/ArticleNumberMappingProvider$ArticleNumberToConfigurationIdMapper;",
         "availableConfigurations",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration;",
         "getBrowserMode",
         "getConfigurationData",
         "actualConfig",
         "getFolderPath",
         "getMayTransferConfigurationToBike",
         "Ljavafx/beans/binding/BooleanExpression;",
         "getProductionContainerData",
         "configurationSet",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
         "getProductionContainerId",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;)Ljava/lang/Long;",
         "isBikeConnectedAndReadOut",
         "isDongleConnected",
         "loadConfigurationDataFromDB",
         "Ljava/util/concurrent/CompletableFuture;",
         "readOemConfigurationFromBike",
         "setBean",
         "toBeSet",
         "setBrowserMode",
         "setFolderFromId",
         "setForceFlashMode",
         "newValue",
         "shouldIgnoreBduConfig",
         "startProductionContainerFlash",
         "bikeProductionData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "startSubscriptions",
         "stopSubscriptions",
         "updateConfigWithMove",
         "updateDatabase",
         "writeMainUseCaseDataPoint",
         "mainUseCase",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "Companion",
         "bdp-ui"
   }
)
public final class ConfigurationBrowserModel extends BdModuleModel implements ForceFlashController {
   @NotNull
   public static final ConfigurationBrowserModel.Companion Companion = new ConfigurationBrowserModel.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final ArticleNumberMappingProvider articleNumberMappingProvider;
   @NotNull
   private final UIExecutor uiExecutor;
   @NotNull
   private final BikeFlashService bikeFlashService;
   @NotNull
   private final ConfigurationBrowserPermissionModel permissionModel;
   @NotNull
   private final Bes3BusBikeInformationService bikeInformationService;
   @NotNull
   private final SecurityModuleService securityModuleService;
   @NotNull
   private final BooleanProperty bikeConnectedProperty;
   @NotNull
   private final BooleanProperty useRemoteDatabaseProperty;
   @NotNull
   private final ObjectProperty<BrcClockState> brcClockStateProperty;
   @NotNull
   private final Consumer<Boolean> dbUseOwnServerListener;
   @NotNull
   private final ObjectProperty<ForceFlashMode> forceFlashModeProperty;
   @NotNull
   private final BooleanProperty bikeConnectedAndReadOut;
   @NotNull
   private final SubscribableProgress isCacheInitializedProgress;
   @NotNull
   private final SimpleObjectProperty<ConfigurationBrowserMode> browserMode;
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationBrowserModel.class);

   @Inject
   private ConfigurationBrowserModel(
      Settings settings,
      ArticleNumberMappingProvider articleNumberMappingProvider,
      UIExecutor uiExecutor,
      BikeFlashService bikeFlashService,
      ConfigurationBrowserPermissionModel permissionModel,
      Bes3BusBikeInformationService bikeInformationService,
      SecurityModuleService securityModuleService
   ) {
      this.settings = settings;
      this.articleNumberMappingProvider = articleNumberMappingProvider;
      this.uiExecutor = uiExecutor;
      this.bikeFlashService = bikeFlashService;
      this.permissionModel = permissionModel;
      this.bikeInformationService = bikeInformationService;
      this.securityModuleService = securityModuleService;
      this.bikeConnectedProperty = new SimpleBooleanProperty();
      this.useRemoteDatabaseProperty = new SimpleBooleanProperty();
      this.brcClockStateProperty = new SimpleObjectProperty<>();
      this.dbUseOwnServerListener = (value) -> ConfigurationBrowserModel.dbUseOwnServerListener$lambda$0(this, value);
      this.forceFlashModeProperty = new SimpleObjectProperty<>(ForceFlashMode.NONE);
      this.bikeConnectedAndReadOut = new SimpleBooleanProperty();
      this.isCacheInitializedProgress = new SubscribableProgress();
      this.browserMode = new SimpleObjectProperty<>(ConfigurationBrowserMode.CONFIG_MANAGEMENT);
   }

   @NotNull
   public final SubscribableProgress isCacheInitializedProgress() {
      return this.isCacheInitializedProgress;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.permissionModel.startSubscriptions();
      ConfigurationBrowserMode[] browserModes = new ConfigurationBrowserMode[]{ConfigurationBrowserMode.CONFIG_MANAGEMENT, ConfigurationBrowserMode.PRODUCTION};
      if (SetsKt.setOf(browserModes).contains(this.browserMode.get())) {
         this.getParticipant()
            .subscribeToDataPointAndReadFromUi(
               RemoteControl.INSTANCE.getDataPoints().getConnectedState(),
               (connected) -> ConfigurationBrowserModel.startSubscriptions$lambda$1(this, connected)
            );
         this.getParticipant()
            .subscribeToDataPointAndReadFromUi(
               Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(),
               (it) -> ConfigurationBrowserModel.startSubscriptions$lambda$2(this, it)
            );
         this.getParticipant()
            .subscribeToDataPointAndReadFromUi(
               BrcTimeState.INSTANCE, (value) -> ConfigurationBrowserModel.startSubscriptions$lambda$3(this, value)
            );
      } else if (this.browserMode.get() == ConfigurationBrowserMode.REMOTE_CONFIG_CHANGE) {
         this.uiExecutor.execute(() -> ConfigurationBrowserModel.startSubscriptions$lambda$4(this));
      }

      this.settings.readAndSubscribe(Setting.DatabaseUseOwnServer, this.dbUseOwnServerListener);
      this.setForceFlashMode(ForceFlashMode.NONE);
      FlowKt.onEach(this.bikeFlashService.getCurrentProgress(), new ConfigurationBrowserModel.startSubscriptions$5(this, null));
      this.getParticipant()
         .subscribeToDataPointAndRead(
            IsCacheInitialized.INSTANCE,
            (Consumer<Boolean>)(isCacheInitialized) -> ConfigurationBrowserModel.startSubscriptions$lambda$5(this, isCacheInitialized)
         );
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.permissionModel.stopSubscriptions();
      this.settings.unsubscribe(Setting.DatabaseUseOwnServer, this.dbUseOwnServerListener);
   }

   @NotNull
   public final ReadOnlyBooleanProperty bikeConnectedProperty() {
      return this.bikeConnectedProperty;
   }

   public final boolean isBikeConnectedAndReadOut() {
      return this.bikeConnectedAndReadOut.get();
   }

   @NotNull
   public final BooleanProperty bikeConnectedAndReadOutProperty() {
      return this.bikeConnectedAndReadOut;
   }

   @NotNull
   public final ReadOnlyObjectProperty<BrcClockState> brcClockStateProperty() {
      return this.brcClockStateProperty;
   }

   @NotNull
   public final ReadOnlyBooleanProperty useRemoteDatabaseProperty() {
      return this.useRemoteDatabaseProperty;
   }

   public final void writeMainUseCaseDataPoint(@Nullable MainUseCase mainUseCase) {
      this.getBus().write(Bike.INSTANCE.getDataPoints().getMainUseCase(), mainUseCase);
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, Unit>> updateDatabase() {
      return this.getBus().rpcAsync(UpdateFromDb.INSTANCE);
   }

   @NotNull
   public final Either<ErrorResult, ProductionContainerData> getProductionContainerData(@Nullable ConfigurationSet configurationSet) {
      Either productionContainerResult;
      if (configurationSet == null) {
         productionContainerResult = Either.left(InvalidArgument.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(productionContainerResult, "{\n      Either.left(Erro\u2026lt.InvalidArgument)\n    }");
      } else {
         Long containerId = this.getBus().read(configurationSet.getDataPoints().getProductionContainer());
         if (containerId == null) {
            productionContainerResult = Either.left(InvalidArgument.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(productionContainerResult, "{\n        Either.left(Er\u2026.InvalidArgument)\n      }");
         } else {
            productionContainerResult = this.getBus().rpcSync(GetProductionContainerData.INSTANCE, containerId);
         }
      }

      return productionContainerResult;
   }

   @NotNull
   public final ArticleNumberMappingProvider.ArticleNumberToConfigurationIdMapper getArticleNumberToConfigurationIdMapper(
      @NotNull List<? extends ProductionConfiguration> availableConfigurations
   ) {
      Intrinsics.checkNotNullParameter(availableConfigurations, "availableConfigurations");
      ArticleNumberMappingProvider.ArticleNumberToConfigurationIdMapper articleNumberMapper = this.articleNumberMappingProvider
         .getArticleNumberToConfigurationIdMapper(
            this.getBus(),
            availableConfigurations.stream()
               .map((productionConfiguration) -> ConfigurationBrowserModel.getArticleNumberToConfigurationIdMapper$lambda$6(this, productionConfiguration))
               .collect(Collectors.toList())
         );
      Intrinsics.checkNotNullExpressionValue(articleNumberMapper, "articleNumberMappingProv\u2026ect(Collectors.toList()))");
      return articleNumberMapper;
   }

   @NotNull
   public final Either<ErrorResult, SubscribableProgress> startProductionContainerFlash(@NotNull BikeProductionData bikeProductionData) {
      Intrinsics.checkNotNullParameter(bikeProductionData, "bikeProductionData");
      return this.getBus().rpcSync(StartTransfer.INSTANCE, bikeProductionData);
   }

   @NotNull
   public final Either<ErrorResult, ConfigurationData> getConfigurationData(@NotNull ConfigurationDetails actualConfig) {
      Intrinsics.checkNotNullParameter(actualConfig, "actualConfig");
      return this.getBus().rpcSync(actualConfig.getBase().getMethods().getGetBean());
   }

   public final boolean shouldIgnoreBduConfig() {
      EConnectedState connectedState = this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getConnectedState());
      return connectedState != EConnectedState.APPLICATION;
   }

   @Nullable
   public final String getOemBikeIdFromBdu() {
      return this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId());
   }

   @Nullable
   public final String getBatteryLockKeyFromBdu() {
      return this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getBatteryKeyLockNumber());
   }

   @Nullable
   public final String getNoteFromBdu() {
      return this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOemFreeTextField());
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, ConfigurationData>> loadConfigurationDataFromDB(@NotNull ConfigurationDetails actualConfig) {
      Intrinsics.checkNotNullParameter(actualConfig, "actualConfig");
      return this.getBus().rpcAsync(actualConfig.getBase().getMethods().getLoadFromDb());
   }

   @Nullable
   public final String getFolderPath(@NotNull ConfigurationDetails details) {
      Intrinsics.checkNotNullParameter(details, "details");
      return this.getBus().read(details.getFolderBase().getDataPoints().getPath());
   }

   @NotNull
   public final Either<ErrorResult, Semver> getBdpVersion() {
      return this.getBus().rpcSync(GetCurrentBdpVersion.INSTANCE);
   }

   @Nullable
   public final String getSmSerialNumber() {
      return this.securityModuleService.getSerialNumber().getValue();
   }

   @NotNull
   public final Either<ErrorResult, ConfigurationData> addConfigurationData(@NotNull ConfigurationDetails details) {
      Intrinsics.checkNotNullParameter(details, "details");
      return this.getBus().rpcSync(details.getParent().getMethods().getConfigurations().getAdd(), new ConfigurationData(details));
   }

   @NotNull
   public final Either<ErrorResult, ConfigurationData> updateConfigWithMove(@NotNull ConfigurationData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return this.getBus().rpcSync(UpdateConfigWithMove.INSTANCE, data);
   }

   @NotNull
   public final Either<ErrorResult, ConfigurationData> setBean(@NotNull ConfigurationData data, @NotNull ConfigurationData toBeSet) {
      Intrinsics.checkNotNullParameter(data, "data");
      Intrinsics.checkNotNullParameter(toBeSet, "toBeSet");
      return this.getBus().rpcSync(data.getBase().getMethods().getSetBean(), toBeSet);
   }

   public final void setFolderFromId(@NotNull ConfigurationDetails details) {
      Intrinsics.checkNotNullParameter(details, "details");
      details.setFolderFromId(this.getBus());
   }

   @NotNull
   public final Either<ErrorResult, ConfigurationData> addConfiguration(@NotNull ConfigurationData data) {
      Intrinsics.checkNotNullParameter(data, "data");
      return this.getBus().rpcSync(data.getParent().getMethods().getConfigurations().getAdd(), new ConfigurationData(data));
   }

   @NotNull
   public final Either<ErrorResult, ConfigurationData> readOemConfigurationFromBike() {
      return this.getBus().rpcSync(Bike.INSTANCE.getMethods().getReadOemConfiguration());
   }

   @Nullable
   public final UUID getBikeIdFromBdu() {
      return this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
   }

   @Nullable
   public final UUID getBikeIdFromBrc() {
      return this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
   }

   @Nullable
   public final Boolean isIdConflictPresent() {
      return this.getBus().read(IsIdConflictPresent.INSTANCE);
   }

   @Nullable
   public final Long getProductionContainerId(@NotNull ConfigurationSet configurationSet) {
      Intrinsics.checkNotNullParameter(configurationSet, "configurationSet");
      return this.getBus().read(configurationSet.getDataPoints().getProductionContainer());
   }

   public final void exportConfigurations(
      @NotNull File file,
      long productionContainerId,
      @NotNull List<? extends ConfigurationDetails> configurations,
      @NotNull Consumer<Either<ErrorResult, Unit>> consumer
   ) {
      Intrinsics.checkNotNullParameter(file, "file");
      Intrinsics.checkNotNullParameter(configurations, "configurations");
      Intrinsics.checkNotNullParameter(consumer, "consumer");
      this.getBus().rpcAsync(ExportConfigurations.INSTANCE, new Triple<>(file.toPath(), productionContainerId, configurations), consumer);
   }

   public final boolean doVersionsMatch(long productionContainerId) {
      ConfigurationBrowserModel.Companion companion = Companion;
      Bes3BusBikeInformationService bikeInfoService = this.bikeInformationService;
      Bus bus = this.getBus();
      Intrinsics.checkNotNullExpressionValue(bus, "bus");
      return companion.doVersionsMatch(bikeInfoService, bus, productionContainerId);
   }

   @NotNull
   public final ReadOnlyObjectProperty<ForceFlashMode> forceFlashModeProperty() {
      return this.forceFlashModeProperty;
   }

   @Override
   public void setForceFlashMode(@NotNull ForceFlashMode newValue) {
      Intrinsics.checkNotNullParameter(newValue, "newValue");
      this.forceFlashModeProperty.set(newValue);
   }

   @NotNull
   public final ConfigurationBrowserMode getBrowserMode() {
      Object browserModeValue = this.browserMode.get();
      Intrinsics.checkNotNullExpressionValue(browserModeValue, "browserMode.get()");
      return (ConfigurationBrowserMode)browserModeValue;
   }

   @NotNull
   public final SimpleObjectProperty<ConfigurationBrowserMode> browserModeProperty() {
      return this.browserMode;
   }

   public final void setBrowserMode(@NotNull ConfigurationBrowserMode browserMode) {
      Intrinsics.checkNotNullParameter(browserMode, "browserMode");
      this.browserMode.set(browserMode);
   }

   @NotNull
   public final Either<ErrorResult, AbsConfigData> getAbsConfig(@NotNull ProductionContainerData productionContainer) {
      Intrinsics.checkNotNullParameter(productionContainer, "productionContainer");
      Bus bus = this.getBus();
      Method getAbsConfigData = GetAbsConfigData.INSTANCE;
      Long absConfigId = productionContainer.getAbsConfigId();
      Intrinsics.checkNotNullExpressionValue(absConfigId, "productionContainer.absConfigId");
      return bus.rpcSync(getAbsConfigData, absConfigId);
   }

   @Nullable
   public final BooleanExpression getMayTransferConfigurationToBike() {
      return this.permissionModel.getMayTransferConfigurationToBike();
   }

   @Nullable
   public final BooleanExpression isDongleConnected() {
      return this.permissionModel.isDongleConnected();
   }

   private static final void dbUseOwnServerListener$lambda$0(ConfigurationBrowserModel this$0, Boolean value) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      BooleanProperty useRemoteDatabaseProperty = this$0.useRemoteDatabaseProperty;
      Intrinsics.checkNotNull(value);
      useRemoteDatabaseProperty.set(value);
   }

   private static final void startSubscriptions$lambda$1(ConfigurationBrowserModel this$0, EConnectedState connected) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.bikeConnectedProperty.set(connected == EConnectedState.APPLICATION);
   }

   private static final void startSubscriptions$lambda$2(ConfigurationBrowserModel this$0, Boolean it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.bikeConnectedAndReadOut.set(Intrinsics.areEqual(Boolean.TRUE, it));
   }

   private static final void startSubscriptions$lambda$3(ConfigurationBrowserModel this$0, BrcClockState value) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(value, "value");
      this$0.brcClockStateProperty.set(value);
   }

   private static final void startSubscriptions$lambda$4(ConfigurationBrowserModel this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.bikeConnectedAndReadOut.set(true);
   }

   private static final void startSubscriptions$lambda$5(ConfigurationBrowserModel this$0, Boolean isCacheInitialized) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (Intrinsics.areEqual(Boolean.TRUE, isCacheInitialized)) {
         this$0.isCacheInitializedProgress.setCompleted(true);
         this$0.getParticipant().unsubscribeAllFromDataPoint(IsCacheInitialized.INSTANCE);
      }
   }

   private static final ConfigurationItem getArticleNumberToConfigurationIdMapper$lambda$6(
      ConfigurationBrowserModel this$0, ProductionConfiguration productionConfiguration
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(productionConfiguration, "productionConfiguration");
      Bus bus = this$0.getBus();
      Long dbId = productionConfiguration.getDetails().getDbId();
      Intrinsics.checkNotNullExpressionValue(dbId, "productionConfiguration.details.dbId");
      return ConfigurationItem.make(bus, dbId.longValue());
   }

   @JvmStatic
   public static final boolean doVersionsMatch(@NotNull Bes3BusBikeInformationService bikeInformationService, @NotNull Bus bus, long productionContainerId) {
      return Companion.doVersionsMatch(bikeInformationService, bus, productionContainerId);
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   private static final Logger access$getLOGGER$cp$ConfigurationBrowserModel() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationBrowserModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "doVersionsMatch",
            "",
            "bikeInformationService",
            "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
            "bus",
            "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
            "productionContainerId",
            "",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      public final boolean doVersionsMatch(@NotNull Bes3BusBikeInformationService bikeInformationService, @NotNull Bus bus, long productionContainerId) {
         Intrinsics.checkNotNullParameter(bikeInformationService, "bikeInformationService");
         Intrinsics.checkNotNullParameter(bus, "bus");
         Object versionsMatch = bus.rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInApplication())
            .andThen((cs) -> ConfigurationBrowserModel.Companion.doVersionsMatch$lambda$2(bikeInformationService, bus, productionContainerId, (List)cs))
            .observeLeft(EitherUtils.log(ConfigurationBrowserModel.access$getLOGGER$cp$ConfigurationBrowserModel(), "incompatible version"))
            .mapRight((issueLists) -> ConfigurationBrowserModel.Companion.doVersionsMatch$lambda$4((Stream)issueLists))
            .orElse(false);
         Intrinsics.checkNotNullExpressionValue(versionsMatch, "bus\n        .rpcSync(Met\u2026 }\n        .orElse(false)");
         return (Boolean)versionsMatch;
      }

      private static final Either doVersionsMatch$lambda$2$lambda$1$lambda$0(Bus $bus, long $productionContainerId, IdentificationData v) {
         Intrinsics.checkNotNullParameter($bus, "$bus");
         Intrinsics.checkNotNullParameter(v, "v");
         return $bus.rpcSync(CheckCompatibility.INSTANCE, new Pair<>($productionContainerId, v));
      }

      private static final Either doVersionsMatch$lambda$2$lambda$1(
         Bes3BusBikeInformationService $bikeInformationService, Bus $bus, long $productionContainerId, Component c
      ) {
         Intrinsics.checkNotNullParameter($bikeInformationService, "$bikeInformationService");
         Intrinsics.checkNotNullParameter($bus, "$bus");
         Intrinsics.checkNotNullParameter(c, "c");
         Bes3ComponentAdapter adapter = $bikeInformationService.getComponentAdapter(c);
         return adapter.getIdentificationData()
            .andThen((v) -> ConfigurationBrowserModel.Companion.doVersionsMatch$lambda$2$lambda$1$lambda$0($bus, $productionContainerId, v));
      }

      private static final Either doVersionsMatch$lambda$2(
         Bes3BusBikeInformationService $bikeInformationService, Bus $bus, long $productionContainerId, List cs
      ) {
         Intrinsics.checkNotNullParameter($bikeInformationService, "$bikeInformationService");
         Intrinsics.checkNotNullParameter($bus, "$bus");
         Intrinsics.checkNotNullParameter(cs, "cs");
         return ((List<Component>)cs).stream()
            .map(
               (c) -> (Either<ErrorResult, Object>)ConfigurationBrowserModel.Companion.doVersionsMatch$lambda$2$lambda$1(
                  $bikeInformationService, $bus, $productionContainerId, c
               )
            )
            .collect(EitherUtils.<ErrorResult, Object>streamCollectDirect());
      }

      private static final boolean doVersionsMatch$lambda$4$lambda$3(List obj) {
         Intrinsics.checkNotNullParameter(obj, "obj");
         return obj.isEmpty();
      }

      private static final Boolean doVersionsMatch$lambda$4(Stream issueLists) {
         Intrinsics.checkNotNullParameter(issueLists, "issueLists");
         return issueLists.allMatch((obj) -> ConfigurationBrowserModel.Companion.doVersionsMatch$lambda$4$lambda$3((List)obj));
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "ConfigurationBrowserModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserModel$startSubscriptions$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;"}
   )
   static final class startSubscriptions$5 extends SuspendLambda implements Function2<Bes3BikeUpdate, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ConfigurationBrowserModel this$0;

      startSubscriptions$5(ConfigurationBrowserModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes3BikeUpdate it = (Bes3BikeUpdate)this.L$0;
               if (it == null) {
                  this.this$0.setForceFlashMode(ForceFlashMode.NONE);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ConfigurationBrowserModel.startSubscriptions$5 continuation = new ConfigurationBrowserModel.startSubscriptions$5(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes3BikeUpdate p1, @Nullable Continuation<? super Unit> p2) {
         return ((ConfigurationBrowserModel.startSubscriptions$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
