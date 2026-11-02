package com.bosch.ebike.diagnostic.service.bes3.production.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ComponentResources;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ProductionContainerRepr;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.DeleteProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.ExportConfigurations;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.FindProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetAbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetBootloaderData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetFirmwareData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetResourcesForComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.GetResourcesInContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.ImportParsedProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.ImportProductionContainerDirect;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.LoadProductionContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Methods.ParseContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetAll;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerFile;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ProductionContainerParser;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0014R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerLegacyParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "productionContainerService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerService;",
         "productionContainerParser",
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ProductionContainerParser;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerService;Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ProductionContainerParser;)V",
         "getProductionContainerParser",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ProductionContainerParser;",
         "getProductionContainerService",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerService;",
         "doInit",
         "",
         "Companion",
         "eds-domain-bes3"
   }
)
public class ProductionContainerLegacyParticipant extends LegacyParticipant {
   @NotNull
   public static final ProductionContainerLegacyParticipant.Companion Companion = new ProductionContainerLegacyParticipant.Companion(null);
   @NotNull
   private final ProductionContainerService productionContainerService;
   @NotNull
   private final ProductionContainerParser productionContainerParser;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionContainerLegacyParticipant.class);

   @Inject
   public ProductionContainerLegacyParticipant(
      @NotNull ProductionContainerService productionContainerService, @NotNull ProductionContainerParser productionContainerParser
   ) {
      super(ProductionContainer.INSTANCE, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(productionContainerService, "productionContainerService");
      Intrinsics.checkNotNullParameter(productionContainerParser, "productionContainerParser");
      this.productionContainerService = productionContainerService;
      this.productionContainerParser = productionContainerParser;
   }

   @NotNull
   protected final ProductionContainerService getProductionContainerService() {
      return this.productionContainerService;
   }

   @NotNull
   protected final ProductionContainerParser getProductionContainerParser() {
      return this.productionContainerParser;
   }

   @Override
   protected void doInit() {
      this.registerMethod(ParseContainer.INSTANCE, new ProductionContainerLegacyParticipant.doInit$1(this.productionContainerParser));
      this.registerMethod(ImportProductionContainerDirect.INSTANCE, new ProductionContainerLegacyParticipant.doInit$2(this));
      this.registerMethod(ImportParsedProductionContainer.INSTANCE, new ProductionContainerLegacyParticipant.doInit$3(this));
      this.registerMethod(GetProductionContainerData.INSTANCE, new ProductionContainerLegacyParticipant.doInit$4(this.productionContainerService));
      this.registerMethod(FindProductionContainer.INSTANCE, new ProductionContainerLegacyParticipant.doInit$5(this));
      this.registerMethod(GetAbsConfigData.INSTANCE, new ProductionContainerLegacyParticipant.doInit$6(this.productionContainerService));
      this.registerMethod(GetResourcesInContainer.INSTANCE, new ProductionContainerLegacyParticipant.doInit$7(this.productionContainerService));
      this.registerMethod(GetFirmwareData.INSTANCE, new ProductionContainerLegacyParticipant.doInit$8(this));
      this.registerMethod(GetBootloaderData.INSTANCE, new ProductionContainerLegacyParticipant.doInit$9(this));
      this.registerMethod(GetResourcesForComponent.INSTANCE, new ProductionContainerLegacyParticipant.doInit$10(this));
      this.registerMethod(ExportConfigurations.INSTANCE, new ProductionContainerLegacyParticipant.doInit$11(this));
      this.registerMethod(DeleteProductionContainer.INSTANCE, new ProductionContainerLegacyParticipant.doInit$12(this.productionContainerService));
      this.registerMethodWrapped(LoadProductionContainer.INSTANCE, new ProductionContainerLegacyParticipant.doInit$13(this.productionContainerService));
      this.afterInitialization(Database.INSTANCE, () -> ProductionContainerLegacyParticipant.doInit$lambda$1(this));
   }

   private static final void doInit$lambda$1$lambda$0(ProductionContainerLegacyParticipant this$0, List productionContainers) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(productionContainers, "productionContainers");
      Iterable $this$forEach$iv = productionContainers;
      ProductionContainerService productionContainerServiceValue = this$0.productionContainerService;

      for (Object element$iv : $this$forEach$iv) {
         ProductionContainerData p0 = (ProductionContainerData)element$iv;
         productionContainerServiceValue.loadProductionContainer(p0);
      }
   }

   private static final void doInit$lambda$1(ProductionContainerLegacyParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.getBus()
         .rpcSync((Method<Unit, List<ProductionContainerData>>)(new GetAll<>(ProductionContainerData.class)))
         .handle(EitherUtils.log(LOGGER), lp$0 -> ProductionContainerLegacyParticipant.doInit$lambda$1$lambda$0(this$0, lp$0));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerLegacyParticipant$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-bes3"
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
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ComponentResources;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "invoke"
      }
   )
   static final class doInit$10
      extends Lambda
      implements Function1 {
      final ProductionContainerLegacyParticipant this$0;

      doInit$10(ProductionContainerLegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, ComponentResources> invoke(@NotNull Pair<Long, ? extends IdentificationData> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         long id = ((Number)params.component1()).longValue();
         IdentificationData bikeData = (IdentificationData)params.component2();
         return this.this$0.getProductionContainerService().getResourcesForComponent(id, bikeData);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Pair)p1));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u001e\u0010\u0004\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0005H\n\u00a2\u0006\u0002\b\n",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Triple;",
            "Ljava/nio/file/Path;",
            "",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
            "invoke"
      }
   )
   static final class doInit$11
      extends Lambda
      implements Function1 {
      final ProductionContainerLegacyParticipant this$0;

      doInit$11(ProductionContainerLegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull Triple<? extends Path, Long, ? extends List<? extends ConfigurationData>> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         Path path = (Path)params.component1();
         long id = ((Number)params.component2()).longValue();
         List configs = (List)params.component3();
         return this.this$0.getProductionContainerService().exportConfigurations(path, id, configs);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Triple)p1));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerFile;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
            "invoke"
      }
   )
   static final class doInit$2
      extends Lambda
      implements Function1 {
      final ProductionContainerLegacyParticipant this$0;

      doInit$2(ProductionContainerLegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Long> invoke(@NotNull Pair<? extends ProductionContainerFile, ProductionContainerRepr> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         ProductionContainerFile file = (ProductionContainerFile)params.component1();
         ProductionContainerRepr repr = (ProductionContainerRepr)params.component2();
         return this.this$0.getProductionContainerService().importProductionContainerDirect(file, repr);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Pair)p1));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Ljava/nio/file/Path;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
            "invoke"
      }
   )
   static final class doInit$3
      extends Lambda
      implements Function1 {
      final ProductionContainerLegacyParticipant this$0;

      doInit$3(ProductionContainerLegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Long> invoke(@NotNull Pair<? extends Path, ProductionContainerRepr> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         Path path = (Path)params.component1();
         ProductionContainerRepr repr = (ProductionContainerRepr)params.component2();
         return this.this$0.getProductionContainerService().importParsedProductionContainer(path, repr);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Pair)p1));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "invoke"
      }
   )
   static final class doInit$5
      extends Lambda
      implements Function1 {
      final ProductionContainerLegacyParticipant this$0;

      doInit$5(ProductionContainerLegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Long> invoke(@NotNull Pair<String, String> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         String brandId = (String)params.component1();
         String releaseSetId = (String)params.component2();
         return this.this$0.getProductionContainerService().findProductionContainer(brandId, releaseSetId);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Pair)p1));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\n\u00a2\u0006\u0002\b\t",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/util/stream/Stream;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Firmware;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "",
            "invoke"
      }
   )
   static final class doInit$8
      extends Lambda
      implements Function1 {
      final ProductionContainerLegacyParticipant this$0;

      doInit$8(ProductionContainerLegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Stream<Firmware>> invoke(@NotNull Pair<Long, String> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         long id = ((Number)params.component1()).longValue();
         String productCode = (String)params.component2();
         return this.this$0.getProductionContainerService().getFirmwareData(id, productCode);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Pair)p1));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\n\u00a2\u0006\u0002\b\t",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/util/stream/Stream;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/Bootloader;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "",
            "invoke"
      }
   )
   static final class doInit$9
      extends Lambda
      implements Function1 {
      final ProductionContainerLegacyParticipant this$0;

      doInit$9(ProductionContainerLegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Stream<Bootloader>> invoke(@NotNull Pair<Long, String> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         long id = ((Number)params.component1()).longValue();
         String productCode = (String)params.component2();
         return this.this$0.getProductionContainerService().getBootloaderData(id, productCode);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Pair)p1));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class doInit$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      doInit$1(java.lang.Object receiver$0) {
         super(1, receiver$0, com.bosch.ebike.diagnostic.service.bes3.container.api.ProductionContainerParser.class, "parseContainer", "parseContainer(Ljava/nio/file/Path;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }
      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(java.nio.file.Path p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return ((com.bosch.ebike.diagnostic.service.bes3.container.api.ProductionContainerParser)this.receiver).parseContainer(p0);
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((java.nio.file.Path)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class doInit$12 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      doInit$12(java.lang.Object receiver$0) {
         super(1, receiver$0, com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService.class, "deleteProductionContainer", "deleteProductionContainer(J)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }
      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(long p0) {
         return ((com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService)this.receiver).deleteProductionContainer(p0);
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((java.lang.Number)p0).longValue());
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class doInit$13 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      doInit$13(java.lang.Object receiver$0) {
         super(1, receiver$0, com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService.class, "loadProductionContainer", "loadProductionContainer(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;)V", 0);
      }
      public final void invoke(com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         ((com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService)this.receiver).loadProductionContainer(p0);
         return;
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         this.invoke(((com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData)p0));
         return kotlin.Unit.INSTANCE;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class doInit$4 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      doInit$4(java.lang.Object receiver$0) {
         super(1, receiver$0, com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService.class, "getProductionContainerData", "getProductionContainerData(J)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }
      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(long p0) {
         return ((com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService)this.receiver).getProductionContainerData(p0);
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((java.lang.Number)p0).longValue());
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class doInit$6 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      doInit$6(java.lang.Object receiver$0) {
         super(1, receiver$0, com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService.class, "getAbsConfigData", "getAbsConfigData(J)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }
      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(long p0) {
         return ((com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService)this.receiver).getAbsConfigData(p0);
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((java.lang.Number)p0).longValue());
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class doInit$7 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      doInit$7(java.lang.Object receiver$0) {
         super(1, receiver$0, com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService.class, "getResourcesInContainer", "getResourcesInContainer(J)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }
      public final com.bosch.ebike.diagnostic.common.common.either.Either invoke(long p0) {
         return ((com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService)this.receiver).getResourcesInContainer(p0);
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((java.lang.Number)p0).longValue());
      }
   }
}
