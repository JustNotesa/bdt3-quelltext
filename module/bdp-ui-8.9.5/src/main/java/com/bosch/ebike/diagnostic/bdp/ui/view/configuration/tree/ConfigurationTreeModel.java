package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree;

import com.bosch.ebike.bes3.messagebus.RemoteControlStaticFeatureProperties;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Events.ForceRecalculationOfBrowserViewErrorsAndWarnings;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.BrandKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Events.BrandAdded;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Events.BrandRemoved;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.GetAllBrands;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationDb.Methods.UpdateFromDb;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CompatibilityIssue;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeRootItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FolderItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserMode;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper.ProductionConfigurationHelper;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BusBikeInformationService;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.stream.Stream;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00b8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0006\u0018\u0000 _2\u00020\u0001:\u0002_`B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020!H\u0014J0\u0010#\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010\n2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\u0006\u0010&\u001a\u00020\u0016H\u0002J\b\u0010'\u001a\u0004\u0018\u00010\nJ\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eJ\u000e\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\u0010\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020*J\u0006\u00100\u001a\u00020\u0013J\u000e\u00101\u001a\u00020,2\u0006\u00102\u001a\u000203J\u0010\u00104\u001a\u0004\u0018\u00010.2\u0006\u0010+\u001a\u00020,J\u000e\u00105\u001a\u00020.2\u0006\u00106\u001a\u000207J\"\u00108\u001a\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020;092\u0006\u0010<\u001a\u00020,2\u0006\u0010=\u001a\u00020.J\u0010\u0010>\u001a\u0004\u0018\u00010.2\u0006\u0010?\u001a\u00020@J\b\u0010A\u001a\u00020!H\u0002J\u0010\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u000fH\u0002J\b\u0010D\u001a\u00020!H\u0002J\u0010\u0010D\u001a\u00020!2\b\u0010E\u001a\u0004\u0018\u00010@J\u000e\u0010F\u001a\u00020!2\u0006\u0010\u0011\u001a\u00020\u0013J&\u0010G\u001a\u00020!2\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e2\b\u0010$\u001a\u0004\u0018\u00010\nJ\u0006\u0010H\u001a\u00020\u0016J\b\u0010I\u001a\u00020!H\u0016J\u0018\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020!090KJ&\u0010L\u001a\u00020!2\u000e\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0N2\u000e\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0NJ.\u0010P\u001a\u00020!2\u0006\u0010+\u001a\u00020,2\u000e\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030N2\u000e\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030NJ.\u0010S\u001a\u00020!2\u0006\u0010/\u001a\u00020*2\u000e\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0N2\u000e\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010,0NJ.\u0010V\u001a\u00020!2\u0006\u0010+\u001a\u00020,2\u000e\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070N2\u000e\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070NJ\u001e\u0010Y\u001a\u00020!2\u0006\u00102\u001a\u0002032\u000e\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0NJ\u000e\u0010\\\u001a\u00020!2\u0006\u0010+\u001a\u00020,J\u000e\u0010]\u001a\u00020!2\u0006\u00102\u001a\u000203J\u000e\u0010^\u001a\u00020!2\u0006\u0010/\u001a\u00020*R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0014*\u0004\u0018\u00010\u00130\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0082.\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModuleModel;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "productionConfigurationHelper",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/details/helper/ProductionConfigurationHelper;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/details/helper/ProductionConfigurationHelper;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BusBikeInformationService;)V",
         "bikeConfigurationCached",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "bikeConnectedAndReadOutProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "bikeDataCached",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "browserMode",
         "Ljavafx/beans/property/SimpleObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/browser/ConfigurationBrowserMode;",
         "kotlin.jvm.PlatformType",
         "isBikeConnectedAndReadOut",
         "",
         "()Z",
         "recalculateCompatibilitySink",
         "Lkotlinx/coroutines/channels/SendChannel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel$RecalculateCompatibilityStartArgs;",
         "root",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ConfigurationTreeRootItem;",
         "getRoot",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ConfigurationTreeRootItem;",
         "browserModeProperty",
         "cacheBikeAndRecalculateCompatibility",
         "",
         "doInit",
         "doRecalculateCompatibility",
         "bikeConfiguration",
         "bikeData",
         "bikeConnectedAndReadOut",
         "getBikeConfigurationLive",
         "getBikeDataLive",
         "getBrand",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand;",
         "configurationSet",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
         "getBrandName",
         "",
         "brand",
         "getBrowserMode",
         "getConfigurationSet",
         "configuration",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration;",
         "getConfigurationSetName",
         "getFolderPath",
         "configurationFolder",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder;",
         "getOrCreateFolder",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationFolderData;",
         "configSet",
         "fullPath",
         "getProductionConfigurationPath",
         "productionConfiguration",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration;",
         "initializeRecalculateCompatibilitySink",
         "isComponentReadableByBrc",
         "component",
         "recalculateCompatibility",
         "config",
         "setBrowserMode",
         "setOfflineBike",
         "settingsDatabaseUseOwnServer",
         "startSubscriptions",
         "startUpdateFromDb",
         "Ljava/util/concurrent/CompletableFuture;",
         "subscribeAndReadForBrands",
         "addBrand",
         "Ljava/util/function/Consumer;",
         "removeBrand",
         "subscribeAndReadForConfigurationChanges",
         "addConfiguration",
         "removeConfiguration",
         "subscribeAndReadForConfigurationSetsChanges",
         "addedConsumer",
         "removedConsumer",
         "subscribeAndReadForFolderChanges",
         "addFolder",
         "removeFolder",
         "subscribeForConfigurationModification",
         "modified",
         "",
         "unsubscribeForConfigurationChanges",
         "unsubscribeForConfigurationModification",
         "unsubscribeForConfigurationSetsChanges",
         "Companion",
         "RecalculateCompatibilityStartArgs",
         "bdp-ui"
   }
)
public final class ConfigurationTreeModel extends BdModuleModel {
   @NotNull
   public static final ConfigurationTreeModel.Companion Companion = new ConfigurationTreeModel.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final ProductionConfigurationHelper productionConfigurationHelper;
   @NotNull
   private final Bes3BusBikeInformationService bikeInformationService;
   @Nullable
   private ConfigurationData bikeConfigurationCached;
   @Nullable
   private Map<Component, ? extends IdentificationData> bikeDataCached;
   @NotNull
   private final SimpleObjectProperty<ConfigurationBrowserMode> browserMode;
   @NotNull
   private final BooleanProperty bikeConnectedAndReadOutProperty;
   @NotNull
   private final ConfigurationTreeRootItem root;
   private SendChannel<? super ConfigurationTreeModel.RecalculateCompatibilityStartArgs> recalculateCompatibilitySink;
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationTreeModel.class);

   @Inject
   private ConfigurationTreeModel(
      Settings settings, ProductionConfigurationHelper productionConfigurationHelper, Bes3BusBikeInformationService bikeInformationService
   ) {
      this.settings = settings;
      this.productionConfigurationHelper = productionConfigurationHelper;
      this.bikeInformationService = bikeInformationService;
      this.browserMode = new SimpleObjectProperty<>(ConfigurationBrowserMode.CONFIG_MANAGEMENT);
      this.bikeConnectedAndReadOutProperty = new SimpleBooleanProperty();
      this.root = new ConfigurationTreeRootItem("root");
   }

   @NotNull
   public final ConfigurationTreeRootItem getRoot() {
      return this.root;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.initializeRecalculateCompatibilitySink();
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      if (this.browserMode.get() == ConfigurationBrowserMode.CONFIG_MANAGEMENT || this.browserMode.get() == ConfigurationBrowserMode.PRODUCTION) {
         FlowKt.launchIn(
            FlowKt.onEach(
               FlowKt.sample(this.bikeInformationService.getConfiguredComponents(), 50L), new ConfigurationTreeModel.startSubscriptions$1(this, null)
            ),
            this.getScope()
         );
      } else if (this.browserMode.get() == ConfigurationBrowserMode.REMOTE_CONFIG_CHANGE) {
         this.bikeConnectedAndReadOutProperty.set(true);
         this.recalculateCompatibility();
      }

      this.getParticipant().subscribe(ForceRecalculationOfBrowserViewErrorsAndWarnings.INSTANCE, new ConfigurationTreeModel.startSubscriptions$2(this));
   }

   private final void cacheBikeAndRecalculateCompatibility() {
      boolean isBikeConnectedAndReadOut = Intrinsics.areEqual(true, this.getBus().read(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut()));
      this.bikeConnectedAndReadOutProperty.set(isBikeConnectedAndReadOut);
      this.bikeDataCached = this.getBikeDataLive();
      Map bikeData = this.bikeDataCached;
      this.bikeConfigurationCached = this.getBikeConfigurationLive();
      ConfigurationData config = this.bikeConfigurationCached;
      this.doRecalculateCompatibility(config, bikeData, isBikeConnectedAndReadOut);
   }

   @Nullable
   public final String getBrandName(@NotNull Brand brand) {
      Intrinsics.checkNotNullParameter(brand, "brand");
      return this.getBus().read(brand.getDataPoints().getName());
   }

   @Nullable
   public final String getConfigurationSetName(@NotNull ConfigurationSet configurationSet) {
      Intrinsics.checkNotNullParameter(configurationSet, "configurationSet");
      return this.getBus().read(configurationSet.getDataPoints().getName());
   }

   @NotNull
   public final String getFolderPath(@NotNull ConfigurationFolder configurationFolder) {
      Intrinsics.checkNotNullParameter(configurationFolder, "configurationFolder");
      return ConfigurationFolderKt.normalize(this.getBus().read(configurationFolder.getDataPoints().getPath()));
   }

   @Nullable
   public final String getProductionConfigurationPath(@NotNull ProductionConfiguration productionConfiguration) {
      Intrinsics.checkNotNullParameter(productionConfiguration, "productionConfiguration");
      return this.getBus().read(productionConfiguration.getDetails().getFolderBase().getDataPoints().getPath());
   }

   @NotNull
   public final ConfigurationSet getConfigurationSet(@NotNull Configuration configuration) {
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      Object var10000 = this.getBus().read(configuration.getDataPoints().getParentId());
      Intrinsics.checkNotNull(var10000);
      return ConfigurationSetKt.GetConfigurationSet(((Number)var10000).longValue());
   }

   @NotNull
   public final Brand getBrand(@NotNull ConfigurationSet configurationSet) {
      Intrinsics.checkNotNullParameter(configurationSet, "configurationSet");
      Object var10000 = this.getBus().read(configurationSet.getDataPoints().getParentId());
      Intrinsics.checkNotNull(var10000);
      return BrandKt.GetBrand(((Number)var10000).longValue());
   }

   public final void subscribeAndReadForBrands(@NotNull Consumer<Brand> addBrand, @NotNull Consumer<Brand> removeBrand) {
      Intrinsics.checkNotNullParameter(addBrand, "addBrand");
      Intrinsics.checkNotNullParameter(removeBrand, "removeBrand");
      this.getParticipant().subscribe(BrandAdded.INSTANCE, addBrand);
      this.getParticipant().subscribe(BrandRemoved.INSTANCE, removeBrand);
      this.getBus()
         .rpcAsync(GetAllBrands.INSTANCE)
         .whenComplete((result, throwable) -> ConfigurationTreeModel.subscribeAndReadForBrands$lambda$1(addBrand, result, throwable));
   }

   public final void subscribeAndReadForConfigurationSetsChanges(
      @NotNull Brand brand, @NotNull Consumer<ConfigurationSet> addedConsumer, @NotNull Consumer<ConfigurationSet> removedConsumer
   ) {
      Intrinsics.checkNotNullParameter(brand, "brand");
      Intrinsics.checkNotNullParameter(addedConsumer, "addedConsumer");
      Intrinsics.checkNotNullParameter(removedConsumer, "removedConsumer");
      this.getParticipant().subscribe(brand.getEvents().getConfigurationSets().getAdded(), addedConsumer);
      this.getParticipant().subscribe(brand.getEvents().getConfigurationSets().getRemoved(), removedConsumer);
      this.getBus()
         .rpcSync(brand.getMethods().getConfigurationSets().getAll())
         .handle(EitherUtils.log(LOGGER), (sets) -> ConfigurationTreeModel.subscribeAndReadForConfigurationSetsChanges$lambda$2(addedConsumer, sets));
   }

   public final void subscribeAndReadForFolderChanges(
      @NotNull ConfigurationSet configurationSet, @NotNull Consumer<ConfigurationFolder> addFolder, @NotNull Consumer<ConfigurationFolder> removeFolder
   ) {
      Intrinsics.checkNotNullParameter(configurationSet, "configurationSet");
      Intrinsics.checkNotNullParameter(addFolder, "addFolder");
      Intrinsics.checkNotNullParameter(removeFolder, "removeFolder");
      this.getParticipant().subscribe(configurationSet.getEvents().getFolders().getAdded(), addFolder);
      this.getParticipant().subscribe(configurationSet.getEvents().getFolders().getRemoved(), removeFolder);
      this.getBus()
         .rpcSync(configurationSet.getMethods().getFolders().getAll())
         .handle(EitherUtils.log(LOGGER), (folders) -> ConfigurationTreeModel.subscribeAndReadForFolderChanges$lambda$3(addFolder, folders));
   }

   public final void subscribeAndReadForConfigurationChanges(
      @NotNull ConfigurationSet configurationSet, @NotNull Consumer<Configuration> addConfiguration, @NotNull Consumer<Configuration> removeConfiguration
   ) {
      Intrinsics.checkNotNullParameter(configurationSet, "configurationSet");
      Intrinsics.checkNotNullParameter(addConfiguration, "addConfiguration");
      Intrinsics.checkNotNullParameter(removeConfiguration, "removeConfiguration");
      this.getParticipant().subscribe(configurationSet.getEvents().getConfigurations().getAdded(), addConfiguration);
      this.getParticipant().subscribe(configurationSet.getEvents().getConfigurations().getRemoved(), removeConfiguration);
      this.getBus()
         .rpcSync(configurationSet.getMethods().getConfigurations().getAll())
         .handle(EitherUtils.log(LOGGER), (configurations) -> ConfigurationTreeModel.subscribeAndReadForConfigurationChanges$lambda$4(addConfiguration, configurations));
   }

   public final void subscribeForConfigurationModification(@NotNull Configuration configuration, @NotNull Consumer<Long> modified) {
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      Intrinsics.checkNotNullParameter(modified, "modified");
      this.getParticipant().subscribe(configuration.getEvents().getModified(), modified);
   }

   public final void unsubscribeForConfigurationSetsChanges(@NotNull Brand brand) {
      Intrinsics.checkNotNullParameter(brand, "brand");
      this.getParticipant().unsubscribeAll(brand.getEvents().getConfigurationSets().getAdded());
      this.getParticipant().unsubscribeAll(brand.getEvents().getConfigurationSets().getRemoved());
   }

   public final void unsubscribeForConfigurationChanges(@NotNull ConfigurationSet configurationSet) {
      Intrinsics.checkNotNullParameter(configurationSet, "configurationSet");
      this.getParticipant().unsubscribeAll(configurationSet.getEvents().getConfigurations().getAdded());
      this.getParticipant().unsubscribeAll(configurationSet.getEvents().getConfigurations().getRemoved());
   }

   public final void unsubscribeForConfigurationModification(@NotNull Configuration configuration) {
      Intrinsics.checkNotNullParameter(configuration, "configuration");
      this.getParticipant().unsubscribeAll(configuration.getEvents().getModified());
   }

   @NotNull
   public final Either<ErrorResult, ConfigurationFolderData> getOrCreateFolder(@NotNull ConfigurationSet configSet, @NotNull String fullPath) {
      Intrinsics.checkNotNullParameter(configSet, "configSet");
      Intrinsics.checkNotNullParameter(fullPath, "fullPath");
      return this.getBus().rpcSync(configSet.getMethods().getFolders().getGetOrCreateSingleByPath(), fullPath);
   }

   public final boolean settingsDatabaseUseOwnServer() {
      return this.settings.get(Setting.DatabaseUseOwnServer);
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, Unit>> startUpdateFromDb() {
      return this.getBus().rpcAsync(UpdateFromDb.INSTANCE);
   }

   @Nullable
   public final Map<Component, IdentificationData> getBikeDataLive() {
      return (Map<Component, IdentificationData>)this.getBus()
         .rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsAll())
         .andThen((components) -> ConfigurationTreeModel.getBikeDataLive$lambda$8(this, components))
         .mapRight((entries) -> ConfigurationTreeModel.getBikeDataLive$lambda$9((List)entries))
         .observeLeft(EitherUtils.log(LOGGER, "Error reading bike data"))
         .orElse(null);
   }

   private final boolean isComponentReadableByBrc(Component component) {
      if (component != Components.INSTANCE.Battery(1)) {
         return true;
      }

      RemoteControlStaticFeatureProperties featureProperties = this.getBus()
         .read(RemoteControl.INSTANCE.getDataPoints().getRemoteControlStaticFeatureProperties());
      return featureProperties != null && featureProperties.getDualBatterySoftwareUpdate();
   }

   @Nullable
   public final ConfigurationData getBikeConfigurationLive() {
      return this.getBus()
         .rpcSync(Bike.INSTANCE.getMethods().getReadOemConfiguration())
         .observeLeft(EitherUtils.log(LOGGER, "Error reading bike configuration"))
         .orElse(null);
   }

   private final boolean isBikeConnectedAndReadOut() {
      return this.bikeConnectedAndReadOutProperty.get();
   }

   @NotNull
   public final ConfigurationBrowserMode getBrowserMode() {
      Object var10000 = this.browserMode.get();
      Intrinsics.checkNotNullExpressionValue(var10000, "browserMode.get()");
      return (ConfigurationBrowserMode)var10000;
   }

   @NotNull
   public final SimpleObjectProperty<ConfigurationBrowserMode> browserModeProperty() {
      return this.browserMode;
   }

   public final void setBrowserMode(@NotNull ConfigurationBrowserMode browserMode) {
      Intrinsics.checkNotNullParameter(browserMode, "browserMode");
      this.browserMode.set(browserMode);
   }

   public final void setOfflineBike(@Nullable Map<Component, ? extends IdentificationData> bikeData, @Nullable ConfigurationData bikeConfiguration) {
      this.bikeDataCached = bikeData;
      this.bikeConfigurationCached = bikeConfiguration;
      this.recalculateCompatibility();
   }

   private final void initializeRecalculateCompatibilitySink() {
      Channel var1 = KotlinBruecke.ChannelKt_Channel$default(1, BufferOverflow.DROP_OLDEST, null, 4, null);
      Channel sendChannel = var1;
      ConfigurationTreeModel var4 = this;
      int $i$a$$also$ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1 = 0;
      FlowKt.launchIn(
         FlowKt.flowOn(
            FlowKt.onEach(
               FlowKt.flowOn(
                  FlowKt.mapLatest(FlowKt.consumeAsFlow(sendChannel), new ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$1(this, null)),
                  this.getDefault()
               ),
               new ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$2(null)
            ),
            this.getJavaFx()
         ),
         CoroutineScopeKt.plus(this.getScope(), KotlinBruecke.JobKt_Job$default(null, 1, null))
      );
      var4.recalculateCompatibilitySink = var1;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00007\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J2\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001c",
      d2 = {
            "com/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs",
            "",
            "config",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration;",
            "compatibility",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration$ContainerCompatibility;",
            "issues",
            "",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/CompatibilityIssue;",
            "(Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration;Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration$ContainerCompatibility;Ljava/util/List;)V",
            "getCompatibility",
            "()Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration$ContainerCompatibility;",
            "getConfig",
            "()Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration;",
            "getIssues",
            "()Ljava/util/List;",
            "component1",
            "component2",
            "component3",
            "copy",
            "(Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration;Lcom/bosch/ebike/diagnostic/bdp/ui/data/configuration/ProductionConfiguration$ContainerCompatibility;Ljava/util/List;)Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs;",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "bdp-ui"
      }
   )
   public static final class initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs {
      @NotNull
      private final ProductionConfiguration config;
      @NotNull
      private final ProductionConfiguration.ContainerCompatibility compatibility;
      @NotNull
      private final List<CompatibilityIssue> issues;

      public initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs(
         @NotNull ProductionConfiguration config,
         @NotNull ProductionConfiguration.ContainerCompatibility compatibility,
         @NotNull List<? extends CompatibilityIssue> issues
      ) {
         super();
         Intrinsics.checkNotNullParameter(config, "config");
         Intrinsics.checkNotNullParameter(compatibility, "compatibility");
         Intrinsics.checkNotNullParameter(issues, "issues");
         this.config = config;
         this.compatibility = compatibility;
         this.issues = (List<CompatibilityIssue>)(Object)issues;
      }

      @NotNull
      public final ProductionConfiguration getConfig() {
         return this.config;
      }

      @NotNull
      public final ProductionConfiguration.ContainerCompatibility getCompatibility() {
         return this.compatibility;
      }

      @NotNull
      public final List<CompatibilityIssue> getIssues() {
         return this.issues;
      }

      @NotNull
      public final ProductionConfiguration component1() {
         return this.config;
      }

      @NotNull
      public final ProductionConfiguration.ContainerCompatibility component2() {
         return this.compatibility;
      }

      @NotNull
      public final List<CompatibilityIssue> component3() {
         return this.issues;
      }

      @NotNull
      public final ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs copy(
         @NotNull ProductionConfiguration config,
         @NotNull ProductionConfiguration.ContainerCompatibility compatibility,
         @NotNull List<? extends CompatibilityIssue> issues
      ) {
         Intrinsics.checkNotNullParameter(config, "config");
         Intrinsics.checkNotNullParameter(compatibility, "compatibility");
         Intrinsics.checkNotNullParameter(issues, "issues");
         return new ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs(config, compatibility, issues);
      }

      public static ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs copy$default(
         ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs var0,
         ProductionConfiguration var1,
         ProductionConfiguration.ContainerCompatibility var2,
         List var3,
         int var4,
         Object var5
      ) {
         if ((var4 & 1) != 0) {
            var1 = var0.config;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.compatibility;
         }

         if ((var4 & 4) != 0) {
            var3 = var0.issues;
         }

         return var0.copy(var1, var2, var3);
      }

      @NotNull
      @Override
      public String toString() {
         return "RecalculateCompatibilityIntermediateArgs(config=" + this.config + ", compatibility=" + this.compatibility + ", issues=" + this.issues + ")";
      }

      @Override
      public int hashCode() {
         int result = this.config.hashCode();
         result = result * 31 + this.compatibility.hashCode();
         return result * 31 + this.issues.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.config, var2.config)) {
            return false;
         } else {
            return this.compatibility != var2.compatibility ? false : Intrinsics.areEqual(this.issues, var2.issues);
         }
      }
   }

   private final void recalculateCompatibility() {
      this.doRecalculateCompatibility(this.bikeConfigurationCached, this.bikeDataCached, this.isBikeConnectedAndReadOut());
   }

   private final void doRecalculateCompatibility(
      ConfigurationData bikeConfiguration, Map<Component, ? extends IdentificationData> bikeData, boolean bikeConnectedAndReadOut
   ) {
      KotlinBruecke.BuildersKt_runBlocking$default(
         null, new ConfigurationTreeModel.doRecalculateCompatibility$1(this, bikeConfiguration, bikeData, bikeConnectedAndReadOut, null), 1, null
      );
   }

   public final void recalculateCompatibility(@Nullable ProductionConfiguration config) {
      ProductionConfigurationHelper var10000 = this.productionConfigurationHelper;
      ConfigurationData var10001 = this.bikeConfigurationCached;
      Intrinsics.checkNotNull(config);
      var10000.evaluateContainerCompatibility(
         var10001, config, false, !this.isBikeConnectedAndReadOut(), (Map<Component, IdentificationData>)(Object)this.bikeDataCached
      );
   }

   private static final void subscribeAndReadForBrands$lambda$1$lambda$0(Consumer $addBrand, Stream brands) {
      Intrinsics.checkNotNullParameter($addBrand, "$addBrand");
      brands.forEach($addBrand);
   }

   private static final void subscribeAndReadForBrands$lambda$1(Consumer $addBrand, Either it, Throwable var2) {
      Intrinsics.checkNotNullParameter($addBrand, "$addBrand");
      it.handle(EitherUtils.log(LOGGER), (brands) -> ConfigurationTreeModel.subscribeAndReadForBrands$lambda$1$lambda$0($addBrand, (Stream)brands));
   }

   private static final void subscribeAndReadForConfigurationSetsChanges$lambda$2(Consumer $addedConsumer, Stream sets) {
      Intrinsics.checkNotNullParameter($addedConsumer, "$addedConsumer");
      sets.forEach($addedConsumer);
   }

   private static final void subscribeAndReadForFolderChanges$lambda$3(Consumer $addFolder, Stream folders) {
      Intrinsics.checkNotNullParameter($addFolder, "$addFolder");
      folders.forEach($addFolder);
   }

   private static final void subscribeAndReadForConfigurationChanges$lambda$4(Consumer $addConfiguration, Stream configurations) {
      Intrinsics.checkNotNullParameter($addConfiguration, "$addConfiguration");
      configurations.forEach($addConfiguration);
   }

   private static final boolean getBikeDataLive$lambda$8$lambda$5(ConfigurationTreeModel this$0, Component it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return this$0.isComponentReadableByBrc(it);
   }

   private static final Pair getBikeDataLive$lambda$8$lambda$7$lambda$6(Component $component, IdentificationData data) {
      return TuplesKt.to($component, data);
   }

   private static final Either getBikeDataLive$lambda$8$lambda$7(ConfigurationTreeModel this$0, Component component) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bes3BusBikeInformationService var10000 = this$0.bikeInformationService;
      Intrinsics.checkNotNullExpressionValue(component, "component");
      return var10000.getComponentAdapter(component).getIdentificationData().mapRight(
         (data) -> ConfigurationTreeModel.getBikeDataLive$lambda$8$lambda$7$lambda$6(component, data)
      );
   }

   private static final Either getBikeDataLive$lambda$8(ConfigurationTreeModel this$0, List components) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return (Either)components.stream()
         .filter((component) -> ConfigurationTreeModel.getBikeDataLive$lambda$8$lambda$5(this$0, (Component)component))
         .map((component) -> ConfigurationTreeModel.getBikeDataLive$lambda$8$lambda$7(this$0, (Component)component))
         .collect(EitherUtils.listCollectDirect());
   }

   private static final Map getBikeDataLive$lambda$9(List entries) {
      Intrinsics.checkNotNullExpressionValue(entries, "entries");
      return MapsKt.toMap(entries);
   }

   public static final void access$cacheBikeAndRecalculateCompatibility(ConfigurationTreeModel $this) {
      $this.cacheBikeAndRecalculateCompatibility();
   }

   public static final void access$recalculateCompatibility(ConfigurationTreeModel $this) {
      $this.recalculateCompatibility();
   }

   public static final SendChannel access$getRecalculateCompatibilitySink$p(ConfigurationTreeModel $this) {
      return $this.recalculateCompatibilitySink;
   }

   public static final ProductionConfigurationHelper access$getProductionConfigurationHelper$p(ConfigurationTreeModel $this) {
      return $this.productionConfigurationHelper;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\tH\u00c6\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel$RecalculateCompatibilityStartArgs;",
            "",
            "bikeConfiguration",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
            "bikeData",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "bikeConnectedAndReadOut",
            "",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;Ljava/util/Map;Z)V",
            "getBikeConfiguration",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
            "getBikeConnectedAndReadOut",
            "()Z",
            "getBikeData",
            "()Ljava/util/Map;",
            "component1",
            "component2",
            "component3",
            "copy",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "bdp-ui"
      }
   )
   private static final class RecalculateCompatibilityStartArgs {
      @Nullable
      private final ConfigurationData bikeConfiguration;
      @Nullable
      private final Map<Component, IdentificationData> bikeData;
      private final boolean bikeConnectedAndReadOut;

      public RecalculateCompatibilityStartArgs(
         @Nullable ConfigurationData bikeConfiguration, @Nullable Map<Component, ? extends IdentificationData> bikeData, boolean bikeConnectedAndReadOut
      ) {
         this.bikeConfiguration = bikeConfiguration;
         this.bikeData = (Map<Component, IdentificationData>)(Object)bikeData;
         this.bikeConnectedAndReadOut = bikeConnectedAndReadOut;
      }

      @Nullable
      public final ConfigurationData getBikeConfiguration() {
         return this.bikeConfiguration;
      }

      @Nullable
      public final Map<Component, IdentificationData> getBikeData() {
         return this.bikeData;
      }

      public final boolean getBikeConnectedAndReadOut() {
         return this.bikeConnectedAndReadOut;
      }

      @Nullable
      public final ConfigurationData component1() {
         return this.bikeConfiguration;
      }

      @Nullable
      public final Map<Component, IdentificationData> component2() {
         return this.bikeData;
      }

      public final boolean component3() {
         return this.bikeConnectedAndReadOut;
      }

      @NotNull
      public final ConfigurationTreeModel.RecalculateCompatibilityStartArgs copy(
         @Nullable ConfigurationData bikeConfiguration, @Nullable Map<Component, ? extends IdentificationData> bikeData, boolean bikeConnectedAndReadOut
      ) {
         return new ConfigurationTreeModel.RecalculateCompatibilityStartArgs(bikeConfiguration, bikeData, bikeConnectedAndReadOut);
      }

      public static ConfigurationTreeModel.RecalculateCompatibilityStartArgs copy$default(
         ConfigurationTreeModel.RecalculateCompatibilityStartArgs var0, ConfigurationData var1, Map var2, boolean var3, int var4, Object var5
      ) {
         if ((var4 & 1) != 0) {
            var1 = var0.bikeConfiguration;
         }

         if ((var4 & 2) != 0) {
            var2 = var0.bikeData;
         }

         if ((var4 & 4) != 0) {
            var3 = var0.bikeConnectedAndReadOut;
         }

         return var0.copy(var1, var2, var3);
      }

      @NotNull
      @Override
      public String toString() {
         return "RecalculateCompatibilityStartArgs(bikeConfiguration="
            + this.bikeConfiguration
            + ", bikeData="
            + this.bikeData
            + ", bikeConnectedAndReadOut="
            + this.bikeConnectedAndReadOut
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.bikeConfiguration == null ? 0 : this.bikeConfiguration.hashCode();
         result = result * 31 + (this.bikeData == null ? 0 : this.bikeData.hashCode());
         int var10000 = result * 31;
         int var10001 = this.bikeConnectedAndReadOut ? 1 : 0;

         return var10000 + var10001;
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ConfigurationTreeModel.RecalculateCompatibilityStartArgs var2)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bikeConfiguration, var2.bikeConfiguration)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.bikeData, var2.bikeData) ? false : this.bikeConnectedAndReadOut == var2.bikeConnectedAndReadOut;
         }
      }
   }

   @DebugMetadata(
      f = "ConfigurationTreeModel.kt",
      l = 310,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeModel$doRecalculateCompatibility$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doRecalculateCompatibility$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final ConfigurationTreeModel this$0;
      final ConfigurationData $bikeConfiguration;
      final Map<Component, IdentificationData> $bikeData;
      final boolean $bikeConnectedAndReadOut;

      doRecalculateCompatibility$1(
         ConfigurationTreeModel $receiver, ConfigurationData $bikeConfiguration, Map $bikeData, boolean $bikeConnectedAndReadOut, Continuation $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$bikeConfiguration = $bikeConfiguration;
         this.$bikeData = $bikeData;
         this.$bikeConnectedAndReadOut = $bikeConnectedAndReadOut;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               SendChannel var10000 = ConfigurationTreeModel.access$getRecalculateCompatibilitySink$p(this.this$0);
               if (var10000 == null) {
                  Intrinsics.throwUninitializedPropertyAccessException("recalculateCompatibilitySink");
                  var10000 = null;
               }

               ConfigurationTreeModel.RecalculateCompatibilityStartArgs var10001 = new ConfigurationTreeModel.RecalculateCompatibilityStartArgs(
                  this.$bikeConfiguration, this.$bikeData, this.$bikeConnectedAndReadOut
               );
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.send(var10001, var10002) == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new ConfigurationTreeModel.doRecalculateCompatibility$1(
            this.this$0, this.$bikeConfiguration, this.$bikeData, this.$bikeConnectedAndReadOut, $completion
         );
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ConfigurationTreeModel.doRecalculateCompatibility$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ConfigurationTreeModel.kt",
      l = 280,
      i = {0, 0, 0, 0, 0},
      s = {"L$0", "L$1", "L$3", "L$5", "Z$0"},
      n = {"bikeConfiguration", "bikeData", "destination$iv$iv", "it", "bikeConnectedAndReadOut"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0011\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002*\u0001\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "com/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs",
            "<name for destructuring parameter 0>",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel$RecalculateCompatibilityStartArgs;"
      }
   )
   static final class initializeRecalculateCompatibilitySink$1$1
      extends SuspendLambda
      implements Function2<ConfigurationTreeModel.RecalculateCompatibilityStartArgs, Continuation<? super List<? extends ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs>>, Object> {
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;
      Object L$5;
      Object L$6;
      boolean Z$0;
      int label;
      Object L$0;
      final ConfigurationTreeModel this$0;

      initializeRecalculateCompatibilitySink$1$1(ConfigurationTreeModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var20 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ConfigurationData bikeConfiguration;
         Map bikeData;
         boolean bikeConnectedAndReadOut;
         ConfigurationTreeModel $i$f$flatMap;
         Collection destination$iv$iv;
         Iterator element$iv$iv;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ConfigurationTreeModel.RecalculateCompatibilityStartArgs var2 = (ConfigurationTreeModel.RecalculateCompatibilityStartArgs)this.L$0;
               bikeConfiguration = var2.component1();
               bikeData = var2.component2();
               bikeConnectedAndReadOut = var2.component3();
               List var10000 = this.this$0.getRoot().stream(ConfigurationTreeItem.Order.PRE_ORDER).toList();
               Intrinsics.checkNotNullExpressionValue(var10000, "root\n            .stream\u2026ER)\n            .toList()");
               Iterable $this$filterIsInstance$iv = var10000;
               int $i$f$filterIsInstance = 0;
               Iterable var25 = $this$filterIsInstance$iv;
               var destination$iv$ivx = new ArrayList();
               int $i$f$filterIsInstanceTo = 0;

               for (Object element$iv$ivx : var25) {
                  if (element$iv$ivx instanceof FolderItem) {
                     destination$iv$ivx.add(element$iv$ivx);
                  }
               }

               $this$filterIsInstance$iv = (Iterable & List)destination$iv$ivx;
               int $i$f$flatMapx = 0;
               var25 = $this$filterIsInstance$iv;
               destination$iv$ivx = new ArrayList();
               int $i$f$flatMapTo = 0;

               for (Object element$iv$ivx : var25) {
                  FolderItem obj = (FolderItem)element$iv$ivx;
                  int $i$a$$flatMap$ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$1$1 = 0;
                  var10000 = obj.getConfigurationsCopy();
                  Intrinsics.checkNotNullExpressionValue(var10000, "obj.configurationsCopy");
                  Iterable list$iv$iv = var10000;
                  CollectionsKt.addAll(destination$iv$ivx, list$iv$iv);
               }

               $this$filterIsInstance$iv = (Iterable & List)destination$iv$ivx;
               $i$f$flatMap = this.this$0;
               int $i$f$map = 0;
               Iterable var29 = $this$filterIsInstance$iv;
               destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$filterIsInstance$iv, 10));
               int $i$f$mapTo = 0;
               element$iv$iv = var29.iterator();
               break;
            case 1:
               int $i$f$map$resume = 0;
               int $i$f$mapTo$resume = 0;
               int $i$a$$map$ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$1$2 = 0;
               bikeConnectedAndReadOut = this.Z$0;
               Collection var19 = (Collection)this.L$6;
               ProductionConfiguration it = (ProductionConfiguration)this.L$5;
               element$iv$iv = (Iterator)this.L$4;
               destination$iv$iv = (Collection)this.L$3;
               $i$f$flatMap = (ConfigurationTreeModel)this.L$2;
               bikeData = (Map)this.L$1;
               bikeConfiguration = (ConfigurationData)this.L$0;
               ResultKt.throwOnFailure($result);
               Pair var16 = ConfigurationTreeModel.access$getProductionConfigurationHelper$p($i$f$flatMap)
                  .evaluateContainerCompatibilityPure(bikeConfiguration, it, false, !bikeConnectedAndReadOut, bikeData);
               ProductionConfiguration.ContainerCompatibility first = (ProductionConfiguration.ContainerCompatibility)var16.component1();
               List second = (List)var16.component2();
               Intrinsics.checkNotNullExpressionValue(it, "it");
               Intrinsics.checkNotNullExpressionValue(first, "first");
               Intrinsics.checkNotNullExpressionValue(second, "second");
               var19.add(new ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs(it, first, second));
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         while (element$iv$iv.hasNext()) {
            Object item$iv$iv = element$iv$iv.next();
            ProductionConfiguration var40 = (ProductionConfiguration)item$iv$iv;
            Collection var45 = destination$iv$iv;
            int $i$a$$map$ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$1$2 = 0;
            this.L$0 = bikeConfiguration;
            this.L$1 = bikeData;
            this.L$2 = $i$f$flatMap;
            this.L$3 = destination$iv$iv;
            this.L$4 = element$iv$iv;
            this.L$5 = var40;
            this.L$6 = var45;
            this.Z$0 = bikeConnectedAndReadOut;
            this.label = 1;
            if (KotlinBruecke.YieldKt_yield_(this) == var20) {
               return var20;
            }

            Pair var42 = ConfigurationTreeModel.access$getProductionConfigurationHelper$p($i$f$flatMap)
               .evaluateContainerCompatibilityPure(bikeConfiguration, var40, false, !bikeConnectedAndReadOut, bikeData);
            ProductionConfiguration.ContainerCompatibility first = (ProductionConfiguration.ContainerCompatibility)var42.component1();
            List second = (List)var42.component2();
            Intrinsics.checkNotNullExpressionValue(var40, "it");
            Intrinsics.checkNotNullExpressionValue(first, "first");
            Intrinsics.checkNotNullExpressionValue(second, "second");
            var45.add(new ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs(var40, first, second));
         }

         return CollectionsKt.toList((Iterable & List)destination$iv$iv);
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$1 var3 = new ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$1(
            this.this$0, $completion
         );
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(
         @NotNull ConfigurationTreeModel.RecalculateCompatibilityStartArgs p1,
         @Nullable Continuation<? super List<? extends ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs>> p2
      ) {
         return ((ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ConfigurationTreeModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0011\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0000*\u0001\u0004\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "",
            "com/bosch/ebike/diagnostic/bdp/ui/view/configuration/tree/ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs"
      }
   )
   static final class initializeRecalculateCompatibilitySink$1$2
      extends SuspendLambda
      implements Function2<List<? extends ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;

      initializeRecalculateCompatibilitySink$1$2(Continuation $completion) {
         super(2, $completion);
      }

      // $VF: Extended synchronized range to monitorexit
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               List it = (List)this.L$0;
               Iterable $this$forEach$iv = it;
               int $i$f$forEach = 0;

               for (Object element$iv : $this$forEach$iv) {
                  ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs var7 = (ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs)element$iv;
                  int $i$a$$forEach$ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$2$1 = 0;
                  ProductionConfiguration config = var7.component1();
                  ProductionConfiguration.ContainerCompatibility compatibility = var7.component2();
                  List issues = var7.component3();
                  synchronized (config) {
                     int $i$a$$synchronized$ConfigurationTreeModel$initializeRecalculateCompatibilitySink$1$2$1$1 = 0;
                     config.getContainerCompatibilityIssues().clear();
                     config.setContainerCompatibility(compatibility);
                     config.getContainerCompatibilityIssues().addAll(issues);
                     Unit var15 = Unit.INSTANCE;
                  }
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$2 var3 = new ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$2(
            $completion
         );
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@NotNull List<? extends ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$RecalculateCompatibilityIntermediateArgs> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ConfigurationTreeModel.initializeRecalculateCompatibilitySink$1$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ConfigurationTreeModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<List<? extends Diagnosable>, Continuation<? super Unit>, Object> {
      int label;
      final ConfigurationTreeModel this$0;

      startSubscriptions$1(ConfigurationTreeModel $receiver, Continuation $completion) {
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
               ConfigurationTreeModel.access$cacheBikeAndRecalculateCompatibility(this.this$0);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation<Unit>)(Object)new ConfigurationTreeModel.startSubscriptions$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull List<? extends Diagnosable> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ConfigurationTreeModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/Boolean;)V"}
   )
   static final class startSubscriptions$2 extends Lambda<Unit> implements Function1<Boolean, Unit> {
      final ConfigurationTreeModel this$0;

      startSubscriptions$2(ConfigurationTreeModel $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final Unit invoke(@Nullable Boolean it) {
         ConfigurationTreeModel.access$recalculateCompatibility(this.this$0);
         return Unit.INSTANCE;
      }
   }
}
