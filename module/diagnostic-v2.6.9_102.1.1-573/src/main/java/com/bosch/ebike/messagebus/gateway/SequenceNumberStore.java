package com.bosch.ebike.messagebus.gateway;

import com.bosch.ebike.messagebus.internal.Address;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.channels.Channel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0019\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\nJ\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ#\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010R \u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore;",
         "",
         "()V",
         "store",
         "Ljava/util/concurrent/ConcurrentHashMap;",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "Lkotlinx/coroutines/channels/Channel;",
         "",
         "getFreeSequenceNumber",
         "address",
         "(Lcom/bosch/ebike/messagebus/internal/Address;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "newChannel",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "releaseSequenceNumber",
         "",
         "sequenceNumber",
         "(Lcom/bosch/ebike/messagebus/internal/Address;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "MessageBus"
   }
)
public final class SequenceNumberStore {
   @NotNull
   public static final SequenceNumberStore.Companion Companion = new SequenceNumberStore.Companion(null);
   @NotNull
   private final ConcurrentHashMap<Address, Channel<Integer>> store = new ConcurrentHashMap<>();
   public static final int maxSequence = 15;

   @Nullable
   public final Object getFreeSequenceNumber(@NotNull Address address, @NotNull Continuation<? super Integer> var2) {
      SequenceNumberStore.getFreeSequenceNumber$1 $continuation;
      label43: {
         if (var2 instanceof SequenceNumberStore.getFreeSequenceNumber$1) {
            $continuation = (SequenceNumberStore.getFreeSequenceNumber$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label43;
            }
         }

         $continuation = new SequenceNumberStore.getFreeSequenceNumber$1(this, var2);
      }

      Object var10;
      Object var14;
      label46: {
         Object $result = $continuation.result;
         var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ConcurrentMap $this$getOrPut$iv;
         switch ($continuation.label) {
            case 0: {
               ResultKt.throwOnFailure($result);
               $this$getOrPut$iv = this.store;
               int $i$f$getOrPut = 0;
               var14 = (Channel)$this$getOrPut$iv.get(address);
               if (var14 != null) {
                  break label46;
               }

               int $i$a$$getOrPut$SequenceNumberStore$getFreeSequenceNumber$2 = 0;
               $continuation.L$0 = address;
               $continuation.L$1 = $this$getOrPut$iv;
               $continuation.label = 1;
               var14 = this.newChannel($continuation);
               if (var14 == var10) {
                  return var10;
               }
               break;
            }
            case 1: {
               int $i$f$getOrPut = 0;
               int $i$a$$getOrPut$SequenceNumberStore$getFreeSequenceNumber$2 = 0;
               $this$getOrPut$iv = (ConcurrentMap)$continuation.L$1;
               address = (Address)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var14 = $result;
               break;
            }
            case 2:
               ResultKt.throwOnFailure($result);
               return $result;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Object default$iv = (Channel)var14;
         int $i$a$$let$MapsKt__MapsJVMKt$getOrPut$1$iv = 0;
         var14 = (Channel)$this$getOrPut$iv.putIfAbsent(address, default$iv);
         if (var14 == null) {
            var14 = (Channel)default$iv;
         }
      }

      var14 = var14;
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 2;
      Object var10000 = var14.receive($continuation);
      return var10000 == var10 ? var10 : var10000;
   }

   @Nullable
   public final Object releaseSequenceNumber(@NotNull Address address, int sequenceNumber, @NotNull Continuation<? super Unit> $completion) {
      Channel var10000 = this.store.get(address);
      Unit var5;
      if (var10000 != null) {
         Object var4 = var10000.send(Boxing.boxInt(sequenceNumber), $completion);
         if (var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return var4;
         }

         var5 = Unit.INSTANCE;
      } else {
         var5 = null;
      }

      return var5;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object newChannel(Continuation<? super Channel<Integer>> var1) {
      SequenceNumberStore.newChannel$1 $continuation;
      label33: {
         if (var1 instanceof SequenceNumberStore.newChannel$1) {
            $continuation = (SequenceNumberStore.newChannel$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new SequenceNumberStore.newChannel$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Channel var2;
      Channel $this$newChannel_u24lambda_u241;
      int x;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            var2 = KotlinBruecke.ChannelKt_Channel$default(16, null, null, 6, null);
            $this$newChannel_u24lambda_u241 = var2;
            int $i$a$$apply$SequenceNumberStore$newChannel$2 = 0;
            x = 0;
            break;
         }
         case 1: {
            int $i$a$$apply$SequenceNumberStore$newChannel$2 = 0;
            x = $continuation.I$0;
            $this$newChannel_u24lambda_u241 = (Channel)$continuation.L$1;
            var2 = (Channel)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            x++;
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (x < 16) {
         Integer var10001 = Boxing.boxInt(x);
         $continuation.L$0 = var2;
         $continuation.L$1 = $this$newChannel_u24lambda_u241;
         $continuation.I$0 = x;
         $continuation.label = 1;
         if ($this$newChannel_u24lambda_u241.send(var10001, $continuation) == var8) {
            return var8;
         }

         x++;
      }

      return var2;
   }

   public static final Object access$newChannel(SequenceNumberStore $this, Continuation $completion) {
      return $this.newChannel($completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/messagebus/gateway/SequenceNumberStore$Companion;", "", "()V", "maxSequence", "", "MessageBus"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "SequenceNumberStore.kt",
      l = {30, 30},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"address", "$this$getOrPut$iv"},
      m = "getFreeSequenceNumber",
      c = "com.bosch.ebike.messagebus.gateway.SequenceNumberStore"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getFreeSequenceNumber$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final SequenceNumberStore this$0;
      int label;

      getFreeSequenceNumber$1(SequenceNumberStore this$0, Continuation<? super SequenceNumberStore.getFreeSequenceNumber$1> $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.getFreeSequenceNumber(null, this);
      }
   }

   @DebugMetadata(
      f = "SequenceNumberStore.kt",
      l = 36,
      i = {0, 0},
      s = {"L$1", "I$0"},
      n = {"$this$newChannel_u24lambda_u241", "x"},
      m = "newChannel",
      c = "com.bosch.ebike.messagebus.gateway.SequenceNumberStore"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class newChannel$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      int I$0;
      Object result;
      final SequenceNumberStore this$0;
      int label;

      newChannel$1(SequenceNumberStore this$0, Continuation<? super SequenceNumberStore.newChannel$1> $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return SequenceNumberStore.access$newChannel(this.this$0, this);
      }
   }
}
