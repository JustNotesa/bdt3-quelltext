package com.bosch.ebike.diagnostic.service.bes3.actuatortest;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BrcAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Button;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0014J/\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/actuatortest/ButtonTestService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "brcAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;)V",
         "getBrcAdapter",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;",
         "pressedButtons",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;",
         "getPressedButtons",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "doInit",
         "",
         "getPeripheralForButtonDevice",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "device",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;",
         "inForeground",
         "",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-domain-bes3"
   }
)
public final class ButtonTestService extends AbstractService {
   @NotNull
   private final Bes3BrcAdapter brcAdapter;
   @NotNull
   private final BikeState<List<Button>> pressedButtons;

   @Inject
   private ButtonTestService(Bes3BrcAdapter brcAdapter) {
      super(CollectionsKt.listOf(brcAdapter));
      this.brcAdapter = brcAdapter;
      this.pressedButtons = this.brcAdapter.getPressedButtons();
   }

   @NotNull
   public final Bes3BrcAdapter getBrcAdapter() {
      return this.brcAdapter;
   }

   @NotNull
   public final BikeState<List<Button>> getPressedButtons() {
      return this.pressedButtons;
   }

   @Override
   protected void doInit() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Nullable
   public final Object getPeripheralForButtonDevice(
      @NotNull ButtonDevice device, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Integer>> completion
   ) {
      ButtonTestService.getPeripheralForButtonDevice$1 $continuation;
      label50: {
         if (completion instanceof ButtonTestService.getPeripheralForButtonDevice$1) {
            $continuation = (ButtonTestService.getPeripheralForButtonDevice$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label50;
            }
         }

         $continuation = new ButtonTestService.getPeripheralForButtonDevice$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object peripheralResult;
      // Kotlin-Inline-Marker: werden im Bytecode in beiden Zweigen nur auf 0 gesetzt und nie gelesen.
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);

            try {
               Bes3BrcAdapter brcAdapter = this.brcAdapter;
               $continuation.label = 1;
               peripheralResult = brcAdapter.getPeripheralForButtonDevice(device, inForeground, $continuation);
            } catch (Throwable e$iv) {
               // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
               // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
               // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
               // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
               // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
               if (e$iv instanceof InterruptedException) {
                  Thread.currentThread().interrupt();
                  String msg$iv = "call was interrupted";
                  AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
                  Either interruptedResultRaw = Either.left(new Interrupted(msg$iv));
                  Intrinsics.checkNotNullExpressionValue(interruptedResultRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                  Either interruptedResult = interruptedResultRaw;
                  return interruptedResult;
               } else {
                  AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
                  Either exceptionResultRaw = Either.left(new ExceptionThrown(e$iv));
                  Intrinsics.checkNotNullExpressionValue(exceptionResultRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                  Either exceptionResult = exceptionResultRaw;
                  return exceptionResult;
               }
            }

            if (peripheralResult == suspended) {
               return suspended;
            }
            break;
         case 1:
            Either eitherResult;
            try {
               ResultKt.throwOnFailure($result);
               peripheralResult = $result;
               break;
            } catch (Throwable throwable) {
               // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
               // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
               // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
               // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
               // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
               if (throwable instanceof InterruptedException) {
                  Thread.currentThread().interrupt();
                  String msg$iv = "call was interrupted";
                  AbstractService.Companion.getLOGGER().warn(msg$iv, throwable);
                  Either interruptedResultRaw = Either.left(new Interrupted(msg$iv));
                  Intrinsics.checkNotNullExpressionValue(interruptedResultRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                  eitherResult = interruptedResultRaw;
               } else {
                  AbstractService.Companion.getLOGGER().error("call threw {}", throwable.getClass().getSimpleName(), throwable);
                  Either exceptionResultRaw = Either.left(new ExceptionThrown(throwable));
                  Intrinsics.checkNotNullExpressionValue(exceptionResultRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                  eitherResult = exceptionResultRaw;
               }
            }

            return eitherResult;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either eitherResult;
      try {
         eitherResult = (Either)peripheralResult;
      } catch (Throwable throwable) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (throwable instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String interruptedMessage = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(interruptedMessage, throwable);
            Either interruptedResultRaw = Either.left(new Interrupted(interruptedMessage));
            Intrinsics.checkNotNullExpressionValue(interruptedResultRaw, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            eitherResult = interruptedResultRaw;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", throwable.getClass().getSimpleName(), throwable);
            Either exceptionResultRaw = Either.left(new ExceptionThrown(throwable));
            Intrinsics.checkNotNullExpressionValue(exceptionResultRaw, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            eitherResult = exceptionResultRaw;
         }
      }

      return eitherResult;
   }

   public static Object getPeripheralForButtonDevice$default(ButtonTestService this$0, ButtonDevice device, boolean inForeground, Continuation completion, int mask, Object marker) {
      if ((mask & 2) != 0) {
         inForeground = true;
      }

      return this$0.getPeripheralForButtonDevice(device, inForeground, completion);
   }

   @DebugMetadata(
      f = "ButtonTestService.kt",
      l = 33,
      i = {},
      s = {},
      n = {},
      m = "getPeripheralForButtonDevice",
      c = "com.bosch.ebike.diagnostic.service.bes3.actuatortest.ButtonTestService"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getPeripheralForButtonDevice$1 extends ContinuationImpl {
      Object result;
      final ButtonTestService this$0;
      int label;

      getPeripheralForButtonDevice$1(ButtonTestService this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.getPeripheralForButtonDevice(null, false, this);
      }
   }
}
