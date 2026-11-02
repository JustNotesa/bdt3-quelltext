package com.bosch.ebike.diagnostic.service.bes3.container.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Methods.BuildConfigurationContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Methods.BuildConfigurationContainerForBackup;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerService;
import com.google.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0014R\u0012\u0010\u0003\u001a\u00020\u00048\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/impl/ConfigurationContainerParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "()V",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerService;",
         "doInit",
         "",
         "eds-domain-bes3"
   }
)
@ExperimentalUnsignedTypes
public final class ConfigurationContainerParticipant extends LegacyParticipant {
   @Inject
   private ConfigurationContainerService delegate;

   public ConfigurationContainerParticipant() {
      super(ConfigurationContainer.INSTANCE, CollectionsKt.emptyList());
   }

   @Override
   protected void doInit() {
      ConfigurationContainerService delegateValue = this.delegate;
      if (this.delegate == null) {
         Intrinsics.throwUninitializedPropertyAccessException("delegate");
         delegateValue = null;
      }

      this.afterInitialization(delegateValue, () -> ConfigurationContainerParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(ConfigurationContainerParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.registerMethod(BuildConfigurationContainer.INSTANCE, new ConfigurationContainerParticipant.doInit$1$1(this$0));
      this$0.registerMethod(BuildConfigurationContainerForBackup.INSTANCE, new ConfigurationContainerParticipant.doInit$1$2(this$0));
   }

   public static final ConfigurationContainerService access$getDelegate$p(ConfigurationContainerParticipant $this) {
      return $this.delegate;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
            "invoke"
      }
   )
   static final class doInit$1$1
      extends Lambda
      implements Function1 {
      final ConfigurationContainerParticipant this$0;

      doInit$1$1(ConfigurationContainerParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Resource> invoke(@NotNull Pair<? extends IdentificationData, CompleteConfiguration> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         IdentificationData component = (IdentificationData)params.component1();
         CompleteConfiguration config = (CompleteConfiguration)params.component2();
         ConfigurationContainerService delegateValue = ConfigurationContainerParticipant.access$getDelegate$p(this.this$0);
         if (delegateValue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            delegateValue = null;
         }

         return delegateValue.buildConfigurationContainer(component, config);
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
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
            "invoke"
      }
   )
   static final class doInit$1$2
      extends Lambda
      implements Function1 {
      final ConfigurationContainerParticipant this$0;

      doInit$1$2(ConfigurationContainerParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, byte[]> invoke(@NotNull Pair<? extends IdentificationData, CompleteConfiguration> params) {
         Intrinsics.checkNotNullParameter(params, "<name for destructuring parameter 0>");
         IdentificationData component = (IdentificationData)params.component1();
         CompleteConfiguration config = (CompleteConfiguration)params.component2();
         ConfigurationContainerService delegateValue = ConfigurationContainerParticipant.access$getDelegate$p(this.this$0);
         if (delegateValue == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            delegateValue = null;
         }

         return delegateValue.buildConfigurationContainerForBackup(component, config);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((kotlin.Pair)p1));
      }
   }
}
