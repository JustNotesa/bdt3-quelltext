package com.bosch.ebike.messagebus.message;

import com.bosch.ebike.messagebus.constants.ResponseMessageStatusCode;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000@\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aw\u0010\u0005\u001a\u00020\u0006*\u00020\u00072(\u0010\b\u001a$\u0012 \u0012\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n0\t2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u0013H\u0086@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0014\u0010\u0015\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u0013\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0004\n\u0002\u0010\u0004*B\u0010\u0016\"\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n2\u001e\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\n\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u0017",
   d2 = {
         "MAXIMUM_MAX_ATTEMPTS",
         "",
         "RETRY_BACKOFF",
         "Lkotlin/time/Duration;",
         "J",
         "sendAndAwaitResponseWithRetry",
         "Lcom/bosch/ebike/messagebus/message/ResponseMessage;",
         "Lcom/bosch/ebike/messagebus/message/RequestMessage;",
         "callbacks",
         "",
         "Lkotlin/Function2;",
         "Lkotlin/coroutines/Continuation;",
         "",
         "",
         "retryOnTimeout",
         "",
         "timeout",
         "maxAttempts",
         "send",
         "Lkotlin/Function1;",
         "sendAndAwaitResponseWithRetry-45ZY6uE",
         "(Lcom/bosch/ebike/messagebus/message/RequestMessage;Ljava/util/Collection;ZJILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "ResponseCallback",
         "MessageBus"
   }
)
public final class SendAndAwaitResponseWithRetryKt {
   private static final int MAXIMUM_MAX_ATTEMPTS = 3;
   private static final long RETRY_BACKOFF = DurationKt.toDuration(100, DurationUnit.MILLISECONDS);

   @Nullable
   public static final Object sendAndAwaitResponseWithRetry$45ZY6uE(
      @NotNull RequestMessage param0,
      @NotNull Collection<Function2<ResponseMessage, Continuation<? super Unit>, Object>> param1,
      boolean param2,
      long param3,
      int param5,
      @NotNull Function1<? super RequestMessage, Unit> param6,
      @NotNull Continuation<? super ResponseMessage> param7
   ) {
      // REKONSTRUIERT aus Bytecode
      //
      // Zustandsmaschine (ContinuationImpl): label 0 = Eintritt, 1 = nach withTimeout, 2 = nach delay.
      // Die Zustände 3/4/5 sind interne Sprungziele: 3 = Schleifenkopf, 4 = Rumpf (withTimeout),
      // 5 = nach dem Rumpf (Bedingung prüfen, attempts erhöhen, Backoff abwarten).
      sendAndAwaitResponseWithRetry$1 $continuation;
      Object $result;
      Object var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      RequestMessage request = null;
      Collection<Function2<ResponseMessage, Continuation<? super Unit>, Object>> callbacks = null;
      Function1<? super RequestMessage, Unit> send = null;
      ObjectRef<ResponseMessage> responseRef = null;
      IntRef attemptsRef = null;
      boolean retryOnTimeout = false;
      long timeout = 0L;
      int maxAttempts = 0;
      int state;

      if (param7 instanceof sendAndAwaitResponseWithRetry$1) {
         $continuation = (sendAndAwaitResponseWithRetry$1)param7;
         if (($continuation.label & Integer.MIN_VALUE) != 0) {
            $continuation.label -= Integer.MIN_VALUE;
         }
      } else {
         $continuation = new sendAndAwaitResponseWithRetry$1(param7);
      }

      $result = $continuation.result;
      state = $continuation.label;

      for (;;) {
         switch (state) {
            case 0: {
               ResultKt.throwOnFailure($result);
               if (param5 < 1 || param5 > MAXIMUM_MAX_ATTEMPTS) {
                  throw new IllegalArgumentException("maxAttempts must be strictly positive and at most 3");
               }
               request = param0;
               callbacks = param1;
               send = param6;
               retryOnTimeout = param2;
               timeout = param3;
               maxAttempts = param5;
               responseRef = new ObjectRef<>();
               responseRef.element = request.createResponse(ResponseMessageStatusCode.OVERLOADED);
               attemptsRef = new IntRef();
               attemptsRef.element = 1;
               state = 3;
               break;
            }
            case 1: {
               maxAttempts = $continuation.I$0;
               timeout = $continuation.J$0;
               retryOnTimeout = $continuation.Z$0;
               attemptsRef = (IntRef)$continuation.L$4;
               responseRef = (ObjectRef<ResponseMessage>)$continuation.L$3;
               request = (RequestMessage)$continuation.L$2;
               send = (Function1<? super RequestMessage, Unit>)$continuation.L$1;
               callbacks = (Collection<Function2<ResponseMessage, Continuation<? super Unit>, Object>>)$continuation.L$0;
               try {
                  ResultKt.throwOnFailure($result);
               } catch (TimeoutCancellationException e1) {
                  responseRef.element = request.createResponse(ResponseMessageStatusCode.TIMEOUT);
               }
               state = 5;
               break;
            }
            case 2: {
               maxAttempts = $continuation.I$0;
               timeout = $continuation.J$0;
               retryOnTimeout = $continuation.Z$0;
               attemptsRef = (IntRef)$continuation.L$4;
               responseRef = (ObjectRef<ResponseMessage>)$continuation.L$3;
               request = (RequestMessage)$continuation.L$2;
               send = (Function1<? super RequestMessage, Unit>)$continuation.L$1;
               callbacks = (Collection<Function2<ResponseMessage, Continuation<? super Unit>, Object>>)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               state = 3;
               break;
            }
            case 3: {
               if (!sendAndAwaitResponseWithRetry_45ZY6uE$shouldRetry(responseRef, retryOnTimeout, attemptsRef, maxAttempts)) {
                  return responseRef.element;
               }
               state = 4;
               break;
            }
            case 4: {
               try {
                  $continuation.L$0 = callbacks;
                  $continuation.L$1 = send;
                  $continuation.L$2 = request;
                  $continuation.L$3 = responseRef;
                  $continuation.L$4 = attemptsRef;
                  $continuation.Z$0 = retryOnTimeout;
                  $continuation.J$0 = timeout;
                  $continuation.I$0 = maxAttempts;
                  $continuation.label = 1;
                  Object var15 = KotlinBruecke.TimeoutKt_withTimeout$KLykuaI(
                     timeout, new sendAndAwaitResponseWithRetry$3(responseRef, callbacks, send, request, null), $continuation
                  );
                  if (var15 == var14) {
                     return var14;
                  }
               } catch (TimeoutCancellationException e4) {
                  responseRef.element = request.createResponse(ResponseMessageStatusCode.TIMEOUT);
               }
               state = 5;
               break;
            }
            case 5: {
               if (!sendAndAwaitResponseWithRetry_45ZY6uE$shouldRetry(responseRef, retryOnTimeout, attemptsRef, maxAttempts)) {
                  state = 3;
                  break;
               }
               int tmp = attemptsRef.element;
               attemptsRef.element = tmp + 1;
               long backoff = KotlinBruecke.Duration_times$UwyO8pc(RETRY_BACKOFF, Math.pow(2.0, attemptsRef.element - 1));
               $continuation.L$0 = callbacks;
               $continuation.L$1 = send;
               $continuation.L$2 = request;
               $continuation.L$3 = responseRef;
               $continuation.L$4 = attemptsRef;
               $continuation.Z$0 = retryOnTimeout;
               $continuation.J$0 = timeout;
               $continuation.I$0 = maxAttempts;
               $continuation.label = 2;
               Object var13 = KotlinBruecke.DelayKt_delay$VtjQ1oo(backoff, $continuation);
               if (var13 == var14) {
                  return var14;
               }
               state = 3;
               break;
            }
            default: {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }
      // Original-Bytecode:
      // 000: aload 7
      // 002: instanceof com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1
      // 005: ifeq 029
      // 008: aload 7
      // 00a: checkcast com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1
      // 00d: astore 13
      // 00f: aload 13
      // 011: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.label I
      // 014: ldc -2147483648
      // 016: iand
      // 017: ifeq 029
      // 01a: aload 13
      // 01c: dup
      // 01d: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.label I
      // 020: ldc -2147483648
      // 022: isub
      // 023: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.label I
      // 026: goto 034
      // 029: new com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1
      // 02c: dup
      // 02d: aload 7
      // 02f: invokespecial com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.<init> (Lkotlin/coroutines/Continuation;)V
      // 032: astore 13
      // 034: aload 13
      // 036: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.result Ljava/lang/Object;
      // 039: astore 12
      // 03b: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03e: astore 14
      // 040: aload 13
      // 042: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.label I
      // 045: tableswitch 544 0 2 27 232 459
      // 060: aload 12
      // 062: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 065: bipush 1
      // 066: iload 5
      // 068: if_icmpgt 079
      // 06b: iload 5
      // 06d: bipush 4
      // 06e: if_icmpge 075
      // 071: bipush 1
      // 072: goto 07a
      // 075: bipush 0
      // 076: goto 07a
      // 079: bipush 0
      // 07a: ifne 091
      // 07d: bipush 0
      // 07e: istore 9
      // 080: ldc "maxAttempts must be strictly positive and at most 3"
      // 082: astore 9
      // 084: new java/lang/IllegalArgumentException
      // 087: dup
      // 088: aload 9
      // 08a: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 08d: invokespecial java/lang/IllegalArgumentException.<init> (Ljava/lang/String;)V
      // 090: athrow
      // 091: aload 0
      // 092: astore 8
      // 094: new kotlin/jvm/internal/Ref$ObjectRef
      // 097: dup
      // 098: invokespecial kotlin/jvm/internal/Ref$ObjectRef.<init> ()V
      // 09b: astore 9
      // 09d: aload 9
      // 09f: aload 8
      // 0a1: getstatic com/bosch/ebike/messagebus/constants/ResponseMessageStatusCode.OVERLOADED Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;
      // 0a4: invokeinterface com/bosch/ebike/messagebus/message/RequestMessage.createResponse (Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;)Lcom/bosch/ebike/messagebus/message/ResponseMessage; 2
      // 0a9: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 0ac: new kotlin/jvm/internal/Ref$IntRef
      // 0af: dup
      // 0b0: invokespecial kotlin/jvm/internal/Ref$IntRef.<init> ()V
      // 0b3: astore 10
      // 0b5: aload 10
      // 0b7: bipush 1
      // 0b8: putfield kotlin/jvm/internal/Ref$IntRef.element I
      // 0bb: aload 9
      // 0bd: iload 2
      // 0be: ifeq 0c5
      // 0c1: bipush 1
      // 0c2: goto 0c6
      // 0c5: bipush 0
      // 0c6: aload 10
      // 0c8: iload 5
      // 0ca: invokestatic com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry_45ZY6uE$shouldRetry (Lkotlin/jvm/internal/Ref$ObjectRef;ZLkotlin/jvm/internal/Ref$IntRef;I)Z
      // 0cd: ifeq 25f
      // 0d0: nop
      // 0d1: lload 3
      // 0d2: new com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$3
      // 0d5: dup
      // 0d6: aload 9
      // 0d8: aload 1
      // 0d9: aload 6
      // 0db: aload 8
      // 0dd: aconst_null
      // 0de: invokespecial com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$3.<init> (Lkotlin/jvm/internal/Ref$ObjectRef;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;Lcom/bosch/ebike/messagebus/message/RequestMessage;Lkotlin/coroutines/Continuation;)V
      // 0e1: checkcast kotlin/jvm/functions/Function2
      // 0e4: aload 13
      // 0e6: aload 13
      // 0e8: aload 1
      // 0e9: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$0 Ljava/lang/Object;
      // 0ec: aload 13
      // 0ee: aload 6
      // 0f0: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$1 Ljava/lang/Object;
      // 0f3: aload 13
      // 0f5: aload 8
      // 0f7: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$2 Ljava/lang/Object;
      // 0fa: aload 13
      // 0fc: aload 9
      // 0fe: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$3 Ljava/lang/Object;
      // 101: aload 13
      // 103: aload 10
      // 105: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$4 Ljava/lang/Object;
      // 108: aload 13
      // 10a: iload 2
      // 10b: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.Z$0 Z
      // 10e: aload 13
      // 110: lload 3
      // 111: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.J$0 J
      // 114: aload 13
      // 116: iload 5
      // 118: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.I$0 I
      // 11b: aload 13
      // 11d: bipush 1
      // 11e: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.label I
      // 121: invokestatic kotlinbruecke/KotlinBruecke.TimeoutKt_withTimeout$KLykuaI (JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 124: dup
      // 125: aload 14
      // 127: if_acmpne 179
      // 12a: aload 14
      // 12c: areturn
      // 12d: aload 13
      // 12f: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.I$0 I
      // 132: istore 5
      // 134: aload 13
      // 136: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.J$0 J
      // 139: lstore 3
      // 13a: aload 13
      // 13c: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.Z$0 Z
      // 13f: istore 2
      // 140: aload 13
      // 142: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$4 Ljava/lang/Object;
      // 145: checkcast kotlin/jvm/internal/Ref$IntRef
      // 148: astore 10
      // 14a: aload 13
      // 14c: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$3 Ljava/lang/Object;
      // 14f: checkcast kotlin/jvm/internal/Ref$ObjectRef
      // 152: astore 9
      // 154: aload 13
      // 156: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$2 Ljava/lang/Object;
      // 159: checkcast com/bosch/ebike/messagebus/message/RequestMessage
      // 15c: astore 8
      // 15e: aload 13
      // 160: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$1 Ljava/lang/Object;
      // 163: checkcast kotlin/jvm/functions/Function1
      // 166: astore 6
      // 168: aload 13
      // 16a: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$0 Ljava/lang/Object;
      // 16d: checkcast java/util/Collection
      // 170: astore 1
      // 171: nop
      // 172: aload 12
      // 174: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 177: aload 12
      // 179: pop
      // 17a: goto 18e
      // 17d: astore 11
      // 17f: aload 9
      // 181: aload 8
      // 183: getstatic com/bosch/ebike/messagebus/constants/ResponseMessageStatusCode.TIMEOUT Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;
      // 186: invokeinterface com/bosch/ebike/messagebus/message/RequestMessage.createResponse (Lcom/bosch/ebike/messagebus/constants/ResponseMessageStatusCode;)Lcom/bosch/ebike/messagebus/message/ResponseMessage; 2
      // 18b: putfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 18e: aload 9
      // 190: iload 2
      // 191: ifeq 198
      // 194: bipush 1
      // 195: goto 199
      // 198: bipush 0
      // 199: aload 10
      // 19b: iload 5
      // 19d: invokestatic com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry_45ZY6uE$shouldRetry (Lkotlin/jvm/internal/Ref$ObjectRef;ZLkotlin/jvm/internal/Ref$IntRef;I)Z
      // 1a0: ifeq 0bb
      // 1a3: aload 10
      // 1a5: getfield kotlin/jvm/internal/Ref$IntRef.element I
      // 1a8: istore 11
      // 1aa: aload 10
      // 1ac: iload 11
      // 1ae: bipush 1
      // 1af: iadd
      // 1b0: putfield kotlin/jvm/internal/Ref$IntRef.element I
      // 1b3: getstatic com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt.RETRY_BACKOFF J
      // 1b6: ldc2_w 2.0
      // 1b9: aload 10
      // 1bb: getfield kotlin/jvm/internal/Ref$IntRef.element I
      // 1be: bipush 1
      // 1bf: isub
      // 1c0: i2d
      // 1c1: invokestatic java/lang/Math.pow (DD)D
      // 1c4: invokestatic kotlinbruecke/KotlinBruecke.Duration_times$UwyO8pc (JD)J
      // 1c7: aload 13
      // 1c9: aload 13
      // 1cb: aload 1
      // 1cc: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$0 Ljava/lang/Object;
      // 1cf: aload 13
      // 1d1: aload 6
      // 1d3: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$1 Ljava/lang/Object;
      // 1d6: aload 13
      // 1d8: aload 8
      // 1da: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$2 Ljava/lang/Object;
      // 1dd: aload 13
      // 1df: aload 9
      // 1e1: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$3 Ljava/lang/Object;
      // 1e4: aload 13
      // 1e6: aload 10
      // 1e8: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$4 Ljava/lang/Object;
      // 1eb: aload 13
      // 1ed: iload 2
      // 1ee: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.Z$0 Z
      // 1f1: aload 13
      // 1f3: lload 3
      // 1f4: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.J$0 J
      // 1f7: aload 13
      // 1f9: iload 5
      // 1fb: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.I$0 I
      // 1fe: aload 13
      // 200: bipush 2
      // 201: putfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.label I
      // 204: invokestatic kotlinbruecke/KotlinBruecke.DelayKt_delay$VtjQ1oo (JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 207: dup
      // 208: aload 14
      // 20a: if_acmpne 25b
      // 20d: aload 14
      // 20f: areturn
      // 210: aload 13
      // 212: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.I$0 I
      // 215: istore 5
      // 217: aload 13
      // 219: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.J$0 J
      // 21c: lstore 3
      // 21d: aload 13
      // 21f: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.Z$0 Z
      // 222: istore 2
      // 223: aload 13
      // 225: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$4 Ljava/lang/Object;
      // 228: checkcast kotlin/jvm/internal/Ref$IntRef
      // 22b: astore 10
      // 22d: aload 13
      // 22f: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$3 Ljava/lang/Object;
      // 232: checkcast kotlin/jvm/internal/Ref$ObjectRef
      // 235: astore 9
      // 237: aload 13
      // 239: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$2 Ljava/lang/Object;
      // 23c: checkcast com/bosch/ebike/messagebus/message/RequestMessage
      // 23f: astore 8
      // 241: aload 13
      // 243: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$1 Ljava/lang/Object;
      // 246: checkcast kotlin/jvm/functions/Function1
      // 249: astore 6
      // 24b: aload 13
      // 24d: getfield com/bosch/ebike/messagebus/message/SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$1.L$0 Ljava/lang/Object;
      // 250: checkcast java/util/Collection
      // 253: astore 1
      // 254: aload 12
      // 256: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 259: aload 12
      // 25b: pop
      // 25c: goto 0bb
      // 25f: aload 9
      // 261: getfield kotlin/jvm/internal/Ref$ObjectRef.element Ljava/lang/Object;
      // 264: areturn
      // 265: new java/lang/IllegalStateException
      // 268: dup
      // 269: ldc "call to 'resume' before 'invoke' with coroutine"
      // 26b: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 26e: athrow
      // try (83 -> 123): 163 kotlinx/coroutines/TimeoutCancellationException
      // try (157 -> 162): 163 kotlinx/coroutines/TimeoutCancellationException
   }

   public static Object sendAndAwaitResponseWithRetry$45ZY6uE$default(
      RequestMessage var0, Collection var1, boolean var2, long var3, int var5, Function1 var6, Continuation var7, int var8, Object var9
   ) {
      if ((var8 & 4) != 0) {
         var3 = DurationKt.toDuration(2, DurationUnit.SECONDS);
      }

      if ((var8 & 8) != 0) {
         var5 = 3;
      }

      return sendAndAwaitResponseWithRetry$45ZY6uE(var0, var1, var2, var3, var5, var6, var7);
   }

   private static final boolean sendAndAwaitResponseWithRetry_45ZY6uE$shouldRetry(
      ObjectRef<ResponseMessage> response, boolean $retryOnTimeout, IntRef attempts, int $maxAttempts
   ) {
      return ((ResponseMessage)response.element).getStatusCode() != ResponseMessageStatusCode.SUCCESS
         && (
            ((ResponseMessage)response.element).getStatusCode() == ResponseMessageStatusCode.OVERLOADED
               || ((ResponseMessage)response.element).getStatusCode() == ResponseMessageStatusCode.NOT_READY
               || ((ResponseMessage)response.element).getStatusCode() == ResponseMessageStatusCode.TIMEOUT && $retryOnTimeout
         )
         && attempts.element <= $maxAttempts;
   }

   @DebugMetadata(
      f = "SendAndAwaitResponseWithRetry.kt",
      l = {54, 81},
      i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1},
      s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "J$0", "I$0"},
      n = {
            "callbacks",
            "send",
            "request",
            "response",
            "attempts",
            "retryOnTimeout",
            "timeout",
            "maxAttempts",
            "callbacks",
            "send",
            "request",
            "response",
            "attempts",
            "retryOnTimeout",
            "timeout",
            "maxAttempts"
      },
      m = "sendAndAwaitResponseWithRetry-45ZY6uE",
      c = "com.bosch.ebike.messagebus.message.SendAndAwaitResponseWithRetryKt"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class sendAndAwaitResponseWithRetry$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;
      boolean Z$0;
      long J$0;
      int I$0;
      Object result;
      int label;

      sendAndAwaitResponseWithRetry$1(Continuation $completion) {
         super($completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$45ZY6uE(null, null, false, 0L, 0, null, this);
      }
   }

   @DebugMetadata(
      f = "SendAndAwaitResponseWithRetry.kt",
      l = 87,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.messagebus.message.SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class sendAndAwaitResponseWithRetry$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      int label;
      final ObjectRef<ResponseMessage> $response;
      final Collection<Function2<ResponseMessage, Continuation<? super Unit>, Object>> $callbacks;
      final Function1<RequestMessage, Unit> $send;
      final RequestMessage $request;

      sendAndAwaitResponseWithRetry$3(ObjectRef $response, Collection $callbacks, Function1 $send, RequestMessage $request, Continuation $completion) {
         super(2, $completion);
         this.$response = $response;
         this.$callbacks = $callbacks;
         this.$send = $send;
         this.$request = $request;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ObjectRef<ResponseMessage> var12;
         Object var10000;
         switch (this.label) {
            case 0: {
               ResultKt.throwOnFailure($result);
               Collection var2 = this.$callbacks;
               Function1 var3 = this.$send;
               RequestMessage var4 = this.$request;
               var12 = this.$response;
               int $i$f$suspendCancellableCoroutine = 0;
               this.L$0 = var2;
               this.L$1 = var3;
               this.L$2 = var4;
               this.L$3 = var12;
               this.label = 1;
               Continuation uCont$iv = this;
               int $i$a$$suspendCoroutineUninterceptedOrReturn$CancellableContinuationKt$suspendCancellableCoroutine$2$iv = 0;
               CancellableContinuationImpl cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted(uCont$iv), 1);
               cancellable$iv.initCancellability();
               CancellableContinuation continuation = cancellable$iv;
               int $i$a$$suspendCancellableCoroutine$SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$3$1 = 0;
               ObjectRef<Function2<ResponseMessage, Continuation<? super Unit>, Object>> callback = new ObjectRef<>();
               callback.element = new SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$3.$1$1(var4, var2, callback, continuation, null);
               var2.add(callback.element);
               continuation.invokeOnCancellation(new SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$3.$1$2(var2, callback));
               var3.invoke(var4);
               var10000 = cancellable$iv.getResult();
               if (var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                  DebugProbesKt.probeCoroutineSuspended((Continuation<?>)this);
               }

               if (var10000 == var13) {
                  return var13;
               }
               break;
            }
            case 1: {
               int $i$f$suspendCancellableCoroutine = 0;
               var12 = (ObjectRef<ResponseMessage>)this.L$3;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var12.element = (ResponseMessage)var10000;
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$3(this.$response, this.$callbacks, this.$send, this.$request, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "SendAndAwaitResponseWithRetry.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.messagebus.message.SendAndAwaitResponseWithRetryKt$sendAndAwaitResponseWithRetry$3$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "", "response", "Lcom/bosch/ebike/messagebus/message/ResponseMessage;"}
      )
      static final class $1$1 extends SuspendLambda implements Function2<ResponseMessage, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final RequestMessage $request;
         final Collection<Function2<ResponseMessage, Continuation<? super Unit>, Object>> $callbacks;
         final ObjectRef<Function2<ResponseMessage, Continuation<? super Unit>, Object>> $callback;
         final CancellableContinuation<ResponseMessage> $continuation;

         $1$1(RequestMessage $request, Collection $callbacks, ObjectRef $callback, CancellableContinuation $continuation, Continuation $completion) {
            super(2, $completion);
            this.$request = $request;
            this.$callbacks = $callbacks;
            this.$callback = $callback;
            this.$continuation = $continuation;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ResponseMessage response = (ResponseMessage)this.L$0;
                  if (response.isResponseTo(this.$request)) {
                     Collection var3 = this.$callbacks;
                     Object var4 = this.$callback.element;
                     TypeIntrinsics.asMutableCollection(var3).remove(var4);

                     try {
                        this.$continuation.resumeWith(KotlinBruecke.Result_constructor$impl(response));
                     } catch (IllegalStateException var5) {
                     }
                  }

                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$3.$1$1 var3 = new SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$3.$1$1(
               this.$request, this.$callbacks, this.$callback, this.$continuation, $completion
            );
            var3.L$0 = value;
            return var3;
         }

         @Nullable
         public final Object invoke(@NotNull ResponseMessage p1, @Nullable Continuation<? super Unit> p2) {
            return ((SendAndAwaitResponseWithRetryKt.sendAndAwaitResponseWithRetry$3.$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "it", "", "invoke"}
      )
      static final class $1$2 extends Lambda implements Function1 {  // Typargumente angepasst (Original generisch)
         final Collection<Function2<ResponseMessage, Continuation<? super Unit>, Object>> $callbacks;
         final ObjectRef<Function2<ResponseMessage, Continuation<? super Unit>, Object>> $callback;

         $1$2(Collection $callbacks, ObjectRef $callback) {
            super(1);
            this.$callbacks = $callbacks;
            this.$callback = $callback;
         }

         public final void invoke(@Nullable Throwable it) {
            this.$callbacks.remove(this.$callback.element);
         }

         // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
         @Override
         public Object invoke(Object p1) {
            this.invoke(((java.lang.Throwable)p1));
            return kotlin.Unit.INSTANCE;
         }
      }
   }
}
