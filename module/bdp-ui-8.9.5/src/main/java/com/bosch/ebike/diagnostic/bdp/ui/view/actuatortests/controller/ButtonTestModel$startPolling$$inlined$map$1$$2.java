package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.controller;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Button;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice;
import com.google.common.cache.LoadingCache;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b",
   d2 = {
         "<anonymous>",
         "",
         "T",
         "R",
         "value",
         "emit",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1",
         "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"
   }
)
public final class ButtonTestModel$startPolling$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final boolean $isBle$inlined;
   final ButtonTestModel this$0;
   final DeviceIdentifier $deviceIdentifier$inlined;

   public ButtonTestModel$startPolling$$inlined$map$1$$2(FlowCollector $receiver, boolean isBle, ButtonTestModel model, DeviceIdentifier deviceIdentifier) {
      this.$this_unsafeFlow = $receiver;
      this.$isBle$inlined = isBle;
      this.this$0 = model;
      this.$deviceIdentifier$inlined = deviceIdentifier;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation completion) {
      ButtonTestModel$startPolling$$inlined$map$1$$2$$1 $continuation;
      label63: {
         if (completion instanceof ButtonTestModel$startPolling$$inlined$map$1$$2$$1) {
            $continuation = (ButtonTestModel$startPolling$$inlined$map$1$$2$$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label63;
            }
         }

         $continuation = new ButtonTestModel$startPolling$$inlined$map$1$$2$$1(this, completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector downstreamCollector = $this$map_u24lambda_u2d4;
            List it = (List)valuex;
            Button matchingButton;
            if (it == null) {
               matchingButton = null;
            } else {
               Iterable $this$firstOrNull$iv = it;
               Iterator iterator = $this$firstOrNull$iv.iterator();

               while (true) {
                  if (!iterator.hasNext()) {
                     matchingButton = null;
                     break;
                  }

                  Object element$iv = iterator.next();
                  Button button = (Button)element$iv;
                  boolean matches;
                  if (this.$isBle$inlined && button.getDevice() != ButtonDevice.REMOTE_CONTROL) {
                     Integer cachedDeviceId = ButtonTestModel$startPolling$$inlined$map$1$$2.cacheGet(this.this$0.getBrcButtonDeviceToDeviceIdCache(), button.getDevice());
                     int deviceId = this.this$0.getDeviceId(this.$deviceIdentifier$inlined);
                     matches = cachedDeviceId != null && cachedDeviceId == deviceId;
                  } else {
                     matches = !this.$isBle$inlined ? ButtonDevice.REMOTE_CONTROL == button.getDevice() : false;
                  }

                  if (matches) {
                     matchingButton = (Button)element$iv;
                     break;
                  }
               }

               matchingButton = matchingButton;
            }

            $continuation.label = 1;
            if (downstreamCollector.emit(matchingButton, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         }
         case 1: {
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }

   // Kotlin: LoadingCache.get wirft ExecutionException ungeprueft weiter; emit hat im Bytecode keine
   // Exception-Tabelle -> Ausnahme hier unveraendert weiterreichen.
   private static Integer cacheGet(LoadingCache<ButtonDevice, Integer> cache, ButtonDevice device) {
      try {
         return cache.get(device);
      } catch (ExecutionException e) {
         throw ButtonTestModel$startPolling$$inlined$map$1$$2.<RuntimeException>sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
