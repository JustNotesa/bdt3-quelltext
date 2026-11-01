package com.bosch.ebike.messagebus;

import com.bosch.ebike.messagebus.gateway.AppGatewayKt;
import com.bosch.ebike.messagebus.gateway.Result;
import com.bosch.ebike.messagebus.message.MessageBusException;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000N\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0001*\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0005\u001a\u000e\u0010\u0006\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\b\u001a3\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0086@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u000e\u0010\u000f\u001a#\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00122\u0006\u0010\u0013\u001a\u0002H\n\u00a2\u0006\u0002\u0010\u0014\u001a#\u0010\u0010\u001a\u00020\u0011\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00152\u0006\u0010\u0013\u001a\u0002H\n\u00a2\u0006\u0002\u0010\u0016\u001a#\u0010\u0017\u001a\u00020\u0011\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00182\u0006\u0010\u0019\u001a\u0002H\n\u00a2\u0006\u0002\u0010\u001a\u001a)\u0010\u001b\u001a\u00020\u001c\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u001d2\u0006\u0010\u0019\u001a\u0002H\nH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001e\u001a#\u0010\u001f\u001a\u00020\u0011\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00122\u0006\u0010 \u001a\u0002H\n\u00a2\u0006\u0002\u0010\u0014\u001a#\u0010\u001f\u001a\u00020\u0011\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00152\u0006\u0010 \u001a\u0002H\n\u00a2\u0006\u0002\u0010\u0016\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006!",
   d2 = {
         "callOrThrow",
         "R",
         "A",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "argument",
         "(Lcom/bosch/ebike/messagebus/CallableDataPoint;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getName",
         "",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "readOrThrow",
         "T",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "timeout",
         "Lkotlin/time/Duration;",
         "readOrThrow-8Mi8wO0",
         "(Lcom/bosch/ebike/messagebus/ReadableDataPoint;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "setDefaultProvider",
         "",
         "Lcom/bosch/ebike/messagebus/LocallyProvidedReadableSubscribableDataPoint;",
         "initialValue",
         "(Lcom/bosch/ebike/messagebus/LocallyProvidedReadableSubscribableDataPoint;Ljava/lang/Object;)V",
         "Lcom/bosch/ebike/messagebus/LocallyProvidedSubscribableDataPoint;",
         "(Lcom/bosch/ebike/messagebus/LocallyProvidedSubscribableDataPoint;Ljava/lang/Object;)V",
         "setFixedValueProvider",
         "Lcom/bosch/ebike/messagebus/LocallyProvidedReadableDataPoint;",
         "value",
         "(Lcom/bosch/ebike/messagebus/LocallyProvidedReadableDataPoint;Ljava/lang/Object;)V",
         "simpleWrite",
         "",
         "Lcom/bosch/ebike/messagebus/WritableDataPoint;",
         "(Lcom/bosch/ebike/messagebus/WritableDataPoint;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "updateValue",
         "newValue",
         "MessageBus"
   }
)
public final class DataPointExtensionsKt {
   public static final <T> void setFixedValueProvider(@NotNull LocallyProvidedReadableDataPoint<T> $this$setFixedValueProvider, T value) {
      Intrinsics.checkNotNullParameter($this$setFixedValueProvider, "<this>");
      $this$setFixedValueProvider.setProvider(new DataPointExtensionsKt.setFixedValueProvider$1<>(value));
   }

   public static final <T> void setDefaultProvider(@NotNull LocallyProvidedSubscribableDataPoint<T> $this$setDefaultProvider, T initialValue) {
      Intrinsics.checkNotNullParameter($this$setDefaultProvider, "<this>");
      $this$setDefaultProvider.setProvider(new DataPointExtensionsKt.setDefaultProvider$1<>());
      SubscribableDataPointProvider provider = $this$setDefaultProvider.getProvider();
      if (provider != null) {
         provider.updateValue(initialValue);
      }
   }

   public static final <T> void setDefaultProvider(@NotNull LocallyProvidedReadableSubscribableDataPoint<T> $this$setDefaultProvider, T initialValue) {
      Intrinsics.checkNotNullParameter($this$setDefaultProvider, "<this>");
      $this$setDefaultProvider.setProvider(new DataPointExtensionsKt.setDefaultProvider$2<>(initialValue));
      ReadableSubscribableDataPointProvider provider = $this$setDefaultProvider.getProvider();
      if (provider != null) {
         provider.updateValue(initialValue);
      }
   }

   public static final <T> void updateValue(@NotNull LocallyProvidedSubscribableDataPoint<T> $this$updateValue, T newValue) {
      Intrinsics.checkNotNullParameter($this$updateValue, "<this>");
      SubscribableDataPointProvider provider = $this$updateValue.getProvider();
      Unit unit;
      if (provider != null) {
         provider.updateValue(newValue);
         unit = Unit.INSTANCE;
      } else {
         unit = null;
      }

      if (unit == null) {
         throw new IllegalStateException("Can't update the value of a data point without a provider.".toString());
      }
   }

   public static final <T> void updateValue(@NotNull LocallyProvidedReadableSubscribableDataPoint<T> $this$updateValue, T newValue) {
      Intrinsics.checkNotNullParameter($this$updateValue, "<this>");
      ReadableSubscribableDataPointProvider provider = $this$updateValue.getProvider();
      Unit unit;
      if (provider != null) {
         provider.updateValue(newValue);
         unit = Unit.INSTANCE;
      } else {
         unit = null;
      }

      if (unit == null) {
         throw new IllegalStateException("Can't update the value of a data point without a provider.".toString());
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: readOrThrow ist – anders als callOrThrow – nicht mit
   // @Throws(MessageBusException) annotiert, hat also im Original-Bytecode kein Exceptions-Attribut.
   // Die Ausnahme muss deshalb ungeprüft (gleicher Typ, gleiche Meldung) weitergeworfen werden, ohne
   // die öffentliche Signatur zu ändern – sneakyThrow wirft die Originalinstanz, ohne sie zu ersetzen.
   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   @Nullable
   public static final <T> Object readOrThrow$8Mi8wO0(
      @NotNull ReadableDataPoint<T> $this$readOrThrow_u2d8Mi8wO0, long timeout, @NotNull Continuation<? super T> $completion
   ) {
      DataPointExtensionsKt.readOrThrow$1 $continuation;
      label29: {
         if ($completion instanceof DataPointExtensionsKt.readOrThrow$1) {
            $continuation = (DataPointExtensionsKt.readOrThrow$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label29;
            }
         }

         $continuation = new DataPointExtensionsKt.readOrThrow$1($completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object readResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.label = 1;
            readResult = ReadableDataPoint.read$KLykuaI$default($this$readOrThrow_u2d8Mi8wO0, timeout, 0, $continuation, 2, null);
            if (readResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            readResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Result result = (Result)readResult;
      if (result instanceof Result.Success) {
         return ((Result.Success)result).getValue();
      } else if (result instanceof Result.Failure) {
         // Ungeprüfte Ausnahme (Kotlin): MessageBusException unverändert weiterwerfen.
         throw DataPointExtensionsKt.<RuntimeException>sneakyThrow(new MessageBusException(((Result.Failure)result).getStatusCode()));
      } else {
         throw new NoWhenBranchMatchedException();
      }
   }

   public static Object readOrThrow$8Mi8wO0$default(ReadableDataPoint dataPoint, long timeout, Continuation continuation, int mask, Object marker) {
      if ((mask & 1) != 0) {
         timeout = AppGatewayKt.getDEFAULT_TIMEOUT();
      }

      return readOrThrow$8Mi8wO0(dataPoint, timeout, continuation);
   }

   @Nullable
   public static final <T> Object simpleWrite(@NotNull WritableDataPoint<T> $this$simpleWrite, T value, @NotNull Continuation<? super Boolean> $completion) {
      DataPointExtensionsKt.simpleWrite$1 $continuation;
      label20: {
         if ($completion instanceof DataPointExtensionsKt.simpleWrite$1) {
            $continuation = (DataPointExtensionsKt.simpleWrite$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new DataPointExtensionsKt.simpleWrite$1($completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object writeResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.label = 1;
            writeResult = WritableDataPoint.write$WPwdCS8$default($this$simpleWrite, value, 0L, 0, false, $continuation, 14, null);
            if (writeResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            writeResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Boxing.boxBoolean(writeResult instanceof Result.Success);
   }

   @Nullable
   public static final <A, R> Object callOrThrow(@NotNull CallableDataPoint<A, R> $this$callOrThrow, A argument, @NotNull Continuation<? super R> $completion) throws MessageBusException {
      DataPointExtensionsKt.callOrThrow$1 $continuation;
      label29: {
         if ($completion instanceof DataPointExtensionsKt.callOrThrow$1) {
            $continuation = (DataPointExtensionsKt.callOrThrow$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label29;
            }
         }

         $continuation = new DataPointExtensionsKt.callOrThrow$1($completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object callResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.label = 1;
            callResult = CallableDataPoint.invoke$WPwdCS8$default($this$callOrThrow, argument, 0L, 0, false, $continuation, 14, null);
            if (callResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            callResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Result result = (Result)callResult;
      Result outcome = result;
      if (outcome instanceof Result.Success) {
         return ((Result.Success)result).getValue();
      } else if (outcome instanceof Result.Failure) {
         throw new MessageBusException(((Result.Failure)result).getStatusCode());
      } else {
         throw new NoWhenBranchMatchedException();
      }
   }

   @NotNull
   public static final String getName(@NotNull DataPoint<?> $this$getName) {
      Intrinsics.checkNotNullParameter($this$getName, "<this>");
      Class enclosingClass = $this$getName.getClass().getEnclosingClass();
      String it = enclosingClass != null ? enclosingClass.getSimpleName() : null;
      CharSequence enclosingSimpleName = it;
      String namePrefix = enclosingSimpleName == null || StringsKt.isBlank(enclosingSimpleName) ? "" : it + ".";
      CharSequence dataPointToString = $this$getName.toString();
      String[] delimiters = new String[]{"$"};
      List nameParts = KotlinBruecke.StringsKt_split$default(dataPointToString, delimiters, false, 0, 6, null);
      String resultPrefix = namePrefix;
      List parts = nameParts;
      int itx = nameParts.size() - 2;
      Object simpleName;
      if (itx >= 0 && itx <= CollectionsKt.getLastIndex(parts)) {
         simpleName = parts.get(itx);
      } else {
         simpleName = $this$getName.getClass().getSimpleName();
      }

      return resultPrefix + (String)simpleName + "(address=" + KotlinBruecke.UShort_toString$impl($this$getName.getAddress().build$Mh2AYeg()) + ")";
   }

   @DebugMetadata(f = "DataPointExtensions.kt", l = 75, i = {}, s = {}, n = {}, m = "callOrThrow", c = "com.bosch.ebike.messagebus.DataPointExtensionsKt")
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class callOrThrow$1<A, R> extends ContinuationImpl {
      Object result;
      int label;

      callOrThrow$1(Continuation $completion) {
         super($completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         try {
            return DataPointExtensionsKt.callOrThrow(null, null, (Continuation<? super Object>)this);
         } catch (MessageBusException e) {
            // Kotlin: die Ausnahme ist ungeprüft und wird unverändert (gleiche Instanz) weitergeworfen.
            // invokeSuspend überschreibt BaseContinuationImpl.invokeSuspend (ohne throws-Klausel),
            // deshalb kann die Ausnahme hier nicht einfach deklariert werden.
            throw DataPointExtensionsKt.<RuntimeException>sneakyThrow(e);
         }
      }
   }

   @DebugMetadata(
      f = "DataPointExtensions.kt",
      l = 56,
      i = {},
      s = {},
      n = {},
      m = "readOrThrow-8Mi8wO0",
      c = "com.bosch.ebike.messagebus.DataPointExtensionsKt"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readOrThrow$1<T> extends ContinuationImpl {
      Object result;
      int label;

      readOrThrow$1(Continuation $completion) {
         super($completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return DataPointExtensionsKt.readOrThrow$8Mi8wO0(null, 0L, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001\u00a8\u0006\u0002",
      d2 = {"com/bosch/ebike/messagebus/DataPointExtensionsKt$setDefaultProvider$1", "Lcom/bosch/ebike/messagebus/SubscribableDataPointProvider;", "MessageBus"}
   )
   public static final class setDefaultProvider$1<T> extends SubscribableDataPointProvider<T> {
      setDefaultProvider$1() {
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0011\u0010\u0002\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0004",
      d2 = {
            "com/bosch/ebike/messagebus/DataPointExtensionsKt$setDefaultProvider$2",
            "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPointProvider;",
            "getValue",
            "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
            "MessageBus"
      }
   )
   public static final class setDefaultProvider$2<T> extends ReadableSubscribableDataPointProvider<T> {
      final T $initialValue;

      setDefaultProvider$2(Object $initialValue) {
         this.$initialValue = (T)$initialValue;
      }

      @Nullable
      @Override
      public Object getValue(@NotNull Continuation<? super T> $completion) {
         return this.$initialValue;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0011\u0010\u0002\u001a\u00028\u0000H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0004",
      d2 = {
            "com/bosch/ebike/messagebus/DataPointExtensionsKt$setFixedValueProvider$1",
            "Lcom/bosch/ebike/messagebus/ReadableDataPointProvider;",
            "getValue",
            "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
            "MessageBus"
      }
   )
   public static final class setFixedValueProvider$1<T> implements ReadableDataPointProvider<T> {
      final T $value;

      setFixedValueProvider$1(Object $value) {
         this.$value = (T)$value;
      }

      @Nullable
      @Override
      public Object getValue(@NotNull Continuation<? super T> $completion) {
         return this.$value;
      }
   }

   @DebugMetadata(f = "DataPointExtensions.kt", l = 66, i = {}, s = {}, n = {}, m = "simpleWrite", c = "com.bosch.ebike.messagebus.DataPointExtensionsKt")
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class simpleWrite$1<T> extends ContinuationImpl {
      Object result;
      int label;

      simpleWrite$1(Continuation $completion) {
         super($completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return DataPointExtensionsKt.simpleWrite(null, null, this);
      }
   }
}
