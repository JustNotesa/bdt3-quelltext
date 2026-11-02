package com.bosch.ebike.diagnostic.bdp.ui.common.control.callout;

import java.util.function.Consumer;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PkiWarningProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.DataPoints.InconsistentPkiDetected;
import com.bosch.ebike.diagnostic.service.bes2.BootLoaderDetectionService;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013J\b\u0010\u0014\u001a\u00020\u0010H\u0016R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/control/callout/BdApplicationCalloutModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bootLoaderDetectionService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/BootLoaderDetectionService;",
         "mixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "pkiWarningProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/PkiWarningProvider;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/BootLoaderDetectionService;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/PkiWarningProvider;)V",
         "batteryInBootloaderProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "getBatteryInBootloaderProperty",
         "()Ljavafx/beans/property/BooleanProperty;",
         "getMixin",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "startBatteryBootloaderSubscription",
         "",
         "startPkiWarningSubscription",
         "pkiWarningCalloutProperty",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutProperty;",
         "stopSubscriptions",
         "eds-bdp-ui"
   }
)
public final class BdApplicationCalloutModel extends BdModel {
   @NotNull
   private final BootLoaderDetectionService bootLoaderDetectionService;
   @NotNull
   private final UiParticipantMixin mixin;
   @NotNull
   private final PkiWarningProvider pkiWarningProvider;
   @NotNull
   private final BooleanProperty batteryInBootloaderProperty;

   @Inject
   public BdApplicationCalloutModel(
      @NotNull BootLoaderDetectionService bootLoaderDetectionService, @NotNull UiParticipantMixin mixin, @NotNull PkiWarningProvider pkiWarningProvider
   ) {
      super();
      Intrinsics.checkNotNullParameter(bootLoaderDetectionService, "bootLoaderDetectionService");
      Intrinsics.checkNotNullParameter(mixin, "mixin");
      Intrinsics.checkNotNullParameter(pkiWarningProvider, "pkiWarningProvider");
      this.bootLoaderDetectionService = bootLoaderDetectionService;
      this.mixin = mixin;
      this.pkiWarningProvider = pkiWarningProvider;
      this.batteryInBootloaderProperty = new SimpleBooleanProperty(false);
   }

   @NotNull
   public final UiParticipantMixin getMixin() {
      return this.mixin;
   }

   @NotNull
   public final BooleanProperty getBatteryInBootloaderProperty() {
      return this.batteryInBootloaderProperty;
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.mixin.unsubscribeAllFromDataPoint(InconsistentPkiDetected.INSTANCE);
      this.batteryInBootloaderProperty.setValue(false);
   }

   public final void startBatteryBootloaderSubscription() {
      FlowKt.launchIn(
         FlowKt.onEach(
            this.bootLoaderDetectionService.getBatteryInFblDetected(), new BdApplicationCalloutModel.startBatteryBootloaderSubscription$1(this, null)
         ),
         this.getScope()
      );
   }

   public final void startPkiWarningSubscription(@NotNull BdCalloutProperty pkiWarningCalloutProperty) {
      Intrinsics.checkNotNullParameter(pkiWarningCalloutProperty, "pkiWarningCalloutProperty");
      this.mixin.subscribeToDataPointAndReadFromUi(InconsistentPkiDetected.INSTANCE, (Consumer<Boolean>)isInconsistent -> startPkiWarningSubscription$lambda$0(this, pkiWarningCalloutProperty, isInconsistent));
   }

   private static final void startPkiWarningSubscription$lambda$0(
      BdApplicationCalloutModel this$0, BdCalloutProperty $pkiWarningCalloutProperty, Boolean isInconsistent
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($pkiWarningCalloutProperty, "$pkiWarningCalloutProperty");
      this$0.pkiWarningProvider.showOrHideGeneralPkiWarning($pkiWarningCalloutProperty, isInconsistent);
   }

   public static final CoroutineDispatcher access$getJavaFx(BdApplicationCalloutModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "BdApplicationCalloutModel.kt",
      l = 39,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.common.control.callout.BdApplicationCalloutModel$startBatteryBootloaderSubscription$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startBatteryBootloaderSubscription$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final BdApplicationCalloutModel this$0;

      startBatteryBootloaderSubscription$1(BdApplicationCalloutModel $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               CoroutineContext context = BdApplicationCalloutModel.access$getJavaFx(this.this$0);
               Function2 block = new BdApplicationCalloutModel.startBatteryBootloaderSubscription$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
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
         BdApplicationCalloutModel.startBatteryBootloaderSubscription$1 continuation = new BdApplicationCalloutModel.startBatteryBootloaderSubscription$1(
            this.this$0, $completion
         );
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((BdApplicationCalloutModel.startBatteryBootloaderSubscription$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Nullable
      @Override
      public final Object invoke(Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }

      @DebugMetadata(
         f = "BdApplicationCalloutModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.common.control.callout.BdApplicationCalloutModel$startBatteryBootloaderSubscription$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BdApplicationCalloutModel this$0;
         final boolean $it;

         $1(BdApplicationCalloutModel $receiver, boolean $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getBatteryInBootloaderProperty().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BdApplicationCalloutModel.startBatteryBootloaderSubscription$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BdApplicationCalloutModel.startBatteryBootloaderSubscription$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
