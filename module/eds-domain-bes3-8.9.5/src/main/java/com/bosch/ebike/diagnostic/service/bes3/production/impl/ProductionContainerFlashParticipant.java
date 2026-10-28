package com.bosch.ebike.diagnostic.service.bes3.production.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.WithResource;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.CollectFilesForTransferArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Methods.CheckCompatibility;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Methods.CollectFilesForTransfer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.Methods.StartTransfer;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasPath;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerFlashService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/impl/ProductionContainerFlashParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerFlashService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerFlashService;)V",
         "getDelegate$eds_domain_bes3",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerFlashService;",
         "doInit",
         "",
         "eds-domain-bes3"
   }
)
public final class ProductionContainerFlashParticipant extends LegacyParticipant {
   @NotNull
   private final ProductionContainerFlashService delegate;

   @Inject
   private ProductionContainerFlashParticipant(ProductionContainerFlashService delegate) {
      super(ProductionContainerFlash.INSTANCE, CollectionsKt.emptyList());
      this.delegate = delegate;
   }

   @NotNull
   public final ProductionContainerFlashService getDelegate$eds_domain_bes3() {
      return this.delegate;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.delegate, () -> ProductionContainerFlashParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(ProductionContainerFlashParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.registerMethod(StartTransfer.INSTANCE, new ProductionContainerFlashParticipant.doInit$1$1(this$0));
      this$0.registerMethod(CollectFilesForTransfer.INSTANCE, new ProductionContainerFlashParticipant.doInit$1$2(this$0));
      this$0.registerMethod(CheckCompatibility.INSTANCE, new ProductionContainerFlashParticipant.doInit$1$3(this$0));
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "invoke"
      }
   )
   static final class doInit$1$1
      extends Lambda<Either<ErrorResult, SubscribableProgress>>
      implements Function1<BikeProductionData, Either<ErrorResult, SubscribableProgress>> {
      final ProductionContainerFlashParticipant this$0;

      doInit$1$1(ProductionContainerFlashParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, SubscribableProgress> invoke(@NotNull BikeProductionData it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate$eds_domain_bes3().startTransfer(it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u00030\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$WithResource;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ProductionContainerFlash$CollectFilesForTransferArgs;",
            "invoke"
      }
   )
   static final class doInit$1$2
      extends Lambda
      implements Function1 {
      final ProductionContainerFlashParticipant this$0;

      doInit$1$2(ProductionContainerFlashParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Set<WithResource<? extends HasPath>>> invoke(@NotNull CollectFilesForTransferArgs it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate$eds_domain_bes3().collectFilesForTransfer(it);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ProductionContainerFlash.CollectFilesForTransferArgs)p1));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "Lkotlin/Pair;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "invoke"
      }
   )
   static final class doInit$1$3
      extends Lambda
      implements Function1 {
      final ProductionContainerFlashParticipant this$0;

      doInit$1$3(ProductionContainerFlashParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, List<ErrorResult>> invoke(@NotNull Pair<Long, ? extends IdentificationData> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getDelegate$eds_domain_bes3().checkCompatibility(it);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Pair)p1));
      }
   }
}
