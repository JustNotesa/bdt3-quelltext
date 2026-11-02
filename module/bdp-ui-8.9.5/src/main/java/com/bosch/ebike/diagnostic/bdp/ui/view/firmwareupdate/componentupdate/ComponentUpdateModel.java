package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate;

import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService;
import com.bosch.ebike.diagnostic.feature.releaseset.ISoftwareUpdateResultService;
import com.bosch.ebike.diagnostic.service.GenerationService;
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
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/ComponentUpdateModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "ibdBikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;",
         "softwareUpdateResultService",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/ISoftwareUpdateResultService;",
         "(Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;Lcom/bosch/ebike/diagnostic/feature/releaseset/ISoftwareUpdateResultService;)V",
         "bikeConnected",
         "Ljavafx/beans/property/BooleanProperty;",
         "getBikeConnected",
         "()Ljavafx/beans/property/BooleanProperty;",
         "getUpdateCheckStatus",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "startSubscriptions",
         "",
         "triggerUpdateCheck",
         "bdp-ui"
   }
)
public final class ComponentUpdateModel extends BdModel {
   @NotNull
   private final GenerationService generation;
   @NotNull
   private final IbdBikeUpdateService ibdBikeUpdateService;
   @NotNull
   private final ISoftwareUpdateResultService softwareUpdateResultService;
   @NotNull
   private final BooleanProperty bikeConnected;

   @Inject
   private ComponentUpdateModel(
      GenerationService generation, IbdBikeUpdateService ibdBikeUpdateService, ISoftwareUpdateResultService softwareUpdateResultService
   ) {
      this.generation = generation;
      this.ibdBikeUpdateService = ibdBikeUpdateService;
      this.softwareUpdateResultService = softwareUpdateResultService;
      this.bikeConnected = new SimpleBooleanProperty(true);
   }

   @NotNull
   public final BooleanProperty getBikeConnected() {
      return this.bikeConnected;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.bikeConnected.setValue(true);
      FlowKt.launchIn(FlowKt.onEach(this.generation.getGeneration(), new ComponentUpdateModel.startSubscriptions$1(this, null)), this.getScope());
   }

   @NotNull
   public final ComponentUpdateCheckStatus getUpdateCheckStatus() {
      Object updateCheckStatusValue = this.ibdBikeUpdateService.getUpdateCheckStatusNow().swap().orElse(ComponentUpdateCheckStatus.UPDATE_CHECK_FINISHED);
      Intrinsics.checkNotNullExpressionValue(updateCheckStatusValue, "ibdBikeUpdateService.get\u2026us.UPDATE_CHECK_FINISHED)");
      return (ComponentUpdateCheckStatus)updateCheckStatusValue;
   }

   public final void triggerUpdateCheck() {
      this.ibdBikeUpdateService.triggerUpdateCheck();
   }

   public static final CoroutineDispatcher access$getJavaFx(ComponentUpdateModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "ComponentUpdateModel.kt",
      l = 37,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.ComponentUpdateModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<BikeGeneration, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ComponentUpdateModel this$0;

      startSubscriptions$1(ComponentUpdateModel $receiver, Continuation $completion) {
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
               BikeGeneration it = (BikeGeneration)this.L$0;
               CoroutineContext context = ComponentUpdateModel.access$getJavaFx(this.this$0);
               Function2 block = new ComponentUpdateModel.startSubscriptions$1.$1(this.this$0, it, null);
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
         ComponentUpdateModel.startSubscriptions$1 continuation = new ComponentUpdateModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BikeGeneration p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentUpdateModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ComponentUpdateModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.ComponentUpdateModel$startSubscriptions$1$1"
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
         final ComponentUpdateModel this$0;
         final BikeGeneration $it;

         $1(ComponentUpdateModel $receiver, BikeGeneration $it, Continuation $completion) {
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
                  this.this$0.getBikeConnected().setValue(Boxing.boxBoolean(this.$it == BikeGeneration.BES2 || this.$it == BikeGeneration.BES3));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ComponentUpdateModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ComponentUpdateModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
