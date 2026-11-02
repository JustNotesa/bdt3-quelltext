package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus;

import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfo;
import com.bosch.ebike.diagnostic.feature.bikeupdate.api.BikeUpdateBikeInformationService;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\fH\u0016J\"\u0010\r\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/firmwareupdate/componentupdate/componentupdatestatus/ComponentUpdateStatusTileModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bikeUpdateBikeInformationService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;",
         "(Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;)V",
         "otherSubscriptions",
         "Lkotlinx/coroutines/CompletableJob;",
         "getTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "component",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "stopSubscriptions",
         "",
         "subscribeToComponentChanges",
         "Lkotlinx/coroutines/Job;",
         "callback",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "bdp-ui"
   }
)
public final class ComponentUpdateStatusTileModel extends BdModel {
   @NotNull
   private final BikeUpdateBikeInformationService bikeUpdateBikeInformationService;
   @NotNull
   private final CompletableJob otherSubscriptions;

   @Inject
   private ComponentUpdateStatusTileModel(BikeUpdateBikeInformationService bikeUpdateBikeInformationService) {
      this.bikeUpdateBikeInformationService = bikeUpdateBikeInformationService;
      this.otherSubscriptions = KotlinBruecke.JobKt_Job$default(null, 1, null);
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      KotlinBruecke.JobKt_cancelChildren$default(this.otherSubscriptions, null, 1, null);
   }

   @NotNull
   public final Job subscribeToComponentChanges(@NotNull IbdUpdateComponentId component, @NotNull Function1<? super BikeUpdateComponentInfo, Unit> callback) {
      Intrinsics.checkNotNullParameter(component, "component");
      Intrinsics.checkNotNullParameter(callback, "callback");
      return KotlinBruecke.BuildersKt_launch$default(
         this.getScope(),
         this.getJavaFx().plus(this.otherSubscriptions),
         null,
         new ComponentUpdateStatusTileModel.subscribeToComponentChanges$1(this, component, callback, null),
         2,
         null
      );
   }

   @NotNull
   public final TYPE_VARIANT getTypeVariant(@NotNull IbdUpdateComponentId component) {
      Intrinsics.checkNotNullParameter(component, "component");
      return this.bikeUpdateBikeInformationService.getComponentInfoNow(component).getTypeVariant();
   }

   public static final BikeUpdateBikeInformationService access$getBikeUpdateBikeInformationService$p(ComponentUpdateStatusTileModel $this) {
      return $this.bikeUpdateBikeInformationService;
   }

   @DebugMetadata(
      f = "ComponentUpdateStatusTileModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus.ComponentUpdateStatusTileModel$subscribeToComponentChanges$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class subscribeToComponentChanges$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final ComponentUpdateStatusTileModel this$0;
      final IbdUpdateComponentId $component;
      final Function1<BikeUpdateComponentInfo, Unit> $callback;

      subscribeToComponentChanges$1(ComponentUpdateStatusTileModel $receiver, IbdUpdateComponentId $component, Function1 $callback, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$component = $component;
         this.$callback = $callback;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               FlowKt.launchIn(
                  FlowKt.onEach(
                     ComponentUpdateStatusTileModel.access$getBikeUpdateBikeInformationService$p(this.this$0).getComponentInfo(this.$component),
                     new ComponentUpdateStatusTileModel.subscribeToComponentChanges$1.$1(this.$callback)
                  ),
                  $this$launch
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ComponentUpdateStatusTileModel.subscribeToComponentChanges$1 continuation = new ComponentUpdateStatusTileModel.subscribeToComponentChanges$1(
            this.this$0, this.$component, this.$callback, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentUpdateStatusTileModel.subscribeToComponentChanges$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final Object invokeSuspend$suspendConversion0(
         Function1 $this$invokeSuspend_u24suspendConversion0, BikeUpdateComponentInfo p0, Continuation $completion
      ) {
         $this$invokeSuspend_u24suspendConversion0.invoke(p0);
         return Unit.INSTANCE;
      }

      public static final Object access$invokeSuspend$suspendConversion0(Function1 $receiver, BikeUpdateComponentInfo p0, Continuation $completion) {
         return invokeSuspend$suspendConversion0($receiver, p0, $completion);
      }

      // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz auf invokeSuspend$suspendConversion0
      // (Original: ComponentUpdateStatusTileModel$subscribeToComponentChanges$1$$1)
      static final class $1 extends FunctionReferenceImpl implements Function2, SuspendFunction {
         $1(Object $receiver) {
            super(
               2,
               $receiver,
               Intrinsics.Kotlin.class,
               "suspendConversion0",
               "invokeSuspend$suspendConversion0(Lkotlin/jvm/functions/Function1;Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
               0
            );
         }

         @Nullable
         public final Object invoke(@NotNull BikeUpdateComponentInfo p1, @Nullable Continuation<? super Unit> p2) {
            return ComponentUpdateStatusTileModel.subscribeToComponentChanges$1.access$invokeSuspend$suspendConversion0((Function1)this.receiver, p1, p2);
         }

         // Brücke wie im Original-Bytecode (invoke(Object,Object))
         @Override
         public Object invoke(Object p1, Object p2) {
            return this.invoke((BikeUpdateComponentInfo)p1, (Continuation<? super Unit>)p2);
         }
      }
   }
}
