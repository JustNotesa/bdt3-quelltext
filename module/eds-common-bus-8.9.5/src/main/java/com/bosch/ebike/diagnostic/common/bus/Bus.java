package com.bosch.ebike.diagnostic.common.bus;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.KEitherUtils;
import java.net.URI;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.ReadLock;
import java.util.concurrent.locks.ReentrantReadWriteLock.WriteLock;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin._Assertions;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 C2\u00020\u0001:\u0001CB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJ \u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0014\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0017J\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002J\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u001b2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000eH\u0002J\u001a\u0010\u001c\u001a\u00020\u001d2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0012\u001a\u00020\bJB\u0010\u001e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0015\u0012\u0006\u0012\u0004\u0018\u0001H\u00150\u001f\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150 2\u0016\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0015\u0012\u0006\u0012\u0004\u0018\u0001H\u00150\"J)\u0010#\u001a\u00020\u0011\"\u0004\b\u0000\u0010$2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H$0\u000e2\b\u0010%\u001a\u0004\u0018\u0001H$\u00a2\u0006\u0002\u0010&J\u0014\u0010#\u001a\u00020\u00112\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eJ!\u0010'\u001a\u0004\u0018\u0001H\u0015\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150\u0017\u00a2\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\bJE\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002H.0,0+\"\u0004\b\u0000\u0010/\"\u0004\b\u0001\u0010.2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H/\u0012\u0004\u0012\u0002H.012\u0006\u0010%\u001a\u0002H/\u00a2\u0006\u0002\u00102J_\u0010*\u001a\b\u0012\u0004\u0012\u0002H\u00150+\"\u0004\b\u0000\u0010/\"\u0004\b\u0001\u0010.\"\u0004\b\u0002\u0010\u00152\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H/\u0012\u0004\u0012\u0002H.012\u0006\u0010%\u001a\u0002H/2\u001e\u00103\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002H.0,\u0012\u0004\u0012\u0002H\u00150\"\u00a2\u0006\u0002\u00104JS\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00110+\"\u0004\b\u0000\u0010/\"\u0004\b\u0001\u0010.2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H/\u0012\u0004\u0012\u0002H.012\u0006\u0010%\u001a\u0002H/2\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002H.0,05\u00a2\u0006\u0002\u00106J2\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002H.0,0+\"\u0004\b\u0000\u0010.2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H.01JW\u00107\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002H.0,0+\"\u0004\b\u0000\u0010/\"\u0004\b\u0001\u0010.2$\u00100\u001a \u0012\u0004\u0012\u0002H/\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002H.0,0+012\u0006\u0010%\u001a\u0002H/\u00a2\u0006\u0002\u00102J?\u00108\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002H.0,\"\u0004\b\u0000\u0010/\"\u0004\b\u0001\u0010.2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u0002H/\u0012\u0004\u0012\u0002H.012\u0006\u0010%\u001a\u0002H/\u00a2\u0006\u0002\u00109J,\u00108\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u0002H.0,\"\u0004\b\u0000\u0010.2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H.01J\u0006\u0010:\u001a\u00020\u0011J\u001a\u0010;\u001a\u00020\u00112\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0012\u001a\u00020\bJ\u001a\u0010<\u001a\u00020\u00112\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0012\u001a\u00020\bJ\u001a\u0010=\u001a\u00020\u001d2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u000e2\u0006\u0010\u0012\u001a\u00020\bJ\u001a\u0010>\u001a\u00020\u001d2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u00172\u0006\u0010\u0012\u001a\u00020\bJ)\u0010?\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00150 2\b\u0010@\u001a\u0004\u0018\u0001H\u0015\u00a2\u0006\u0002\u0010AJ\u000e\u0010B\u001a\u0004\u0018\u00010\b*\u00020\u0007H\u0002R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\r\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006D",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "",
         "taskExecutor",
         "Ljava/util/concurrent/ExecutorService;",
         "(Ljava/util/concurrent/ExecutorService;)V",
         "routing",
         "",
         "Ljava/net/URI;",
         "Lcom/bosch/ebike/diagnostic/common/bus/Participant;",
         "routingLock",
         "Ljava/util/concurrent/locks/ReentrantReadWriteLock;",
         "starRouting",
         "starRoutingLock",
         "subscribers",
         "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
         "",
         "addParticipant",
         "",
         "p",
         "getConstraints",
         "Lcom/bosch/ebike/diagnostic/common/bus/Constraint;",
         "T",
         "d",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "getSubscribers",
         "n",
         "getSubscribersSnapshot",
         "",
         "isSubscribed",
         "",
         "modify",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
         "f",
         "Lkotlin/Function1;",
         "publish",
         "PayloadType",
         "arg",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Event;Ljava/lang/Object;)V",
         "read",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)Ljava/lang/Object;",
         "removeParticipant",
         "rpcAsync",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "ReturnType",
         "ArgType",
         "m",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Method;Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;",
         "callback",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Method;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/concurrent/CompletableFuture;",
         "Ljava/util/function/Consumer;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Method;Ljava/lang/Object;Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;",
         "rpcAsyncNative",
         "rpcSync",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Method;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "shutdown",
         "subscribe",
         "subscribeToDataPoint",
         "unsubscribe",
         "unsubscribeFromDataPoint",
         "write",
         "data",
         "(Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;Ljava/lang/Object;)V",
         "getHandler",
         "Companion",
         "eds-common-bus"
   }
)
public final class Bus {
   @NotNull
   public static final Bus.Companion Companion = new Bus.Companion(null);
   @NotNull
   private final ExecutorService taskExecutor;
   @NotNull
   private final Map<URI, Participant> routing;
   @NotNull
   private final ReentrantReadWriteLock routingLock;
   @NotNull
   private final Map<URI, Participant> starRouting;
   @NotNull
   private final ReentrantReadWriteLock starRoutingLock;
   @NotNull
   private final Map<Event<?>, List<Participant>> subscribers;
   @NotNull
   private static final Logger LOGGER;

   public Bus(@NotNull ExecutorService taskExecutor) {
      super();
      Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
      this.taskExecutor = taskExecutor;
      this.routing = new LinkedHashMap<>();
      this.routingLock = new ReentrantReadWriteLock();
      this.starRouting = new LinkedHashMap<>();
      this.starRoutingLock = new ReentrantReadWriteLock();
      this.subscribers = new LinkedHashMap<>();
   }

   public final void addParticipant(@NotNull Participant p) {
      Intrinsics.checkNotNullParameter(p, "p");
      String var10000 = p.getAddress().getPath();
      Intrinsics.checkNotNullExpressionValue(var10000, "p.address.path");
      if (KotlinBruecke.StringsKt_endsWith$default(var10000, "*", false, 2, null)) {
         URI starAddress = p.getAddress().resolve(".");
         WriteLock var19 = this.starRoutingLock.writeLock();
         Intrinsics.checkNotNullExpressionValue(var19, "starRoutingLock.writeLock()");
         Lock $i$a$$withLock$Bus$addParticipant$2 = var19;
         $i$a$$withLock$Bus$addParticipant$2.lock();

         try {
            int $i$a$$withLock$Bus$addParticipant$1 = 0;
            boolean var5 = !this.starRouting.containsKey(starAddress);
            if (_Assertions.ENABLED && !var5) {
               String var6 = "Assertion failed";
               throw new AssertionError(var6);
            }

            Map var20 = this.starRouting;
            Intrinsics.checkNotNullExpressionValue(starAddress, "starAddress");
            var20.put(starAddress, p);
            Unit var16 = Unit.INSTANCE;
         } finally {
            $i$a$$withLock$Bus$addParticipant$2.unlock();
         }
      } else {
         WriteLock var21 = this.routingLock.writeLock();
         Intrinsics.checkNotNullExpressionValue(var21, "routingLock.writeLock()");
         Lock var13 = var21;
         var13.lock();

         try {
            int $i$a$$withLock$Bus$addParticipant$2 = 0;
            boolean var17 = !this.routing.containsKey(p.getAddress());
            if (_Assertions.ENABLED && !var17) {
               String var18 = "Assertion failed";
               throw new AssertionError(var18);
            }

            this.routing.put(p.getAddress(), p);
            Unit var15 = Unit.INSTANCE;
         } finally {
            var13.unlock();
         }
      }

      LOGGER.trace("Added participant('{}')", p.getAddress().getPath());
   }

   public final void removeParticipant(@NotNull Participant p) {
      Intrinsics.checkNotNullParameter(p, "p");
      String var10000 = p.getAddress().getPath();
      Intrinsics.checkNotNullExpressionValue(var10000, "p.address.path");
      if (KotlinBruecke.StringsKt_endsWith$default(var10000, "*", false, 2, null)) {
         URI starAddress = p.getAddress().resolve(".");
         WriteLock var21 = this.starRoutingLock.writeLock();
         Intrinsics.checkNotNullExpressionValue(var21, "starRoutingLock.writeLock()");
         Lock $i$f$forEach = var21;
         $i$f$forEach.lock();

         try {
            int $i$a$$withLock$Bus$removeParticipant$1 = 0;
            if (!this.starRouting.containsKey(starAddress)) {
               LOGGER.warn("ignoring removal of unknown participant: {}", starAddress);
            }

            Participant var19 = this.starRouting.remove(starAddress);
         } finally {
            $i$f$forEach.unlock();
         }
      } else {
         WriteLock var22 = this.routingLock.writeLock();
         Intrinsics.checkNotNullExpressionValue(var22, "routingLock.writeLock()");
         Lock var14 = var22;
         var14.lock();

         try {
            int $i$a$$withLock$Bus$removeParticipant$2 = 0;
            if (!this.routing.containsKey(p.getAddress())) {
               LOGGER.warn("ignoring removal of unknown participant: {}", p.getAddress());
            }

            Participant var17 = this.routing.remove(p.getAddress());
         } finally {
            var14.unlock();
         }
      }

      Iterable $this$forEach$iv = p.getAllOpenSubscriptions();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Event it = (Event)element$iv;
         int $i$a$$forEach$Bus$removeParticipant$3 = 0;
         this.unsubscribe(it, p);
      }
   }

   private final Participant getHandler(URI $this$getHandler) {
      String var10000 = $this$getHandler.toString();
      Intrinsics.checkNotNullExpressionValue(var10000, "this.toString()");
      if (!KotlinBruecke.StringsKt_startsWith$default(var10000, "/", false, 2, null)) {
         throw new IllegalArgumentException("Paths must start with /, but path was " + $this$getHandler);
      }

      ReadLock var23 = this.routingLock.readLock();
      Intrinsics.checkNotNullExpressionValue(var23, "routingLock.readLock()");
      Lock var2 = var23;
      var2.lock();

      Participant var20;
      try {
         int $i$a$$withLock$Bus$getHandler$1 = 0;
         var20 = this.routing.get($this$getHandler);
      } finally {
         var2.unlock();
      }

      Object var24 = var20;
      if (var20 == null) {
         ReadLock var25 = this.starRoutingLock.readLock();
         Intrinsics.checkNotNullExpressionValue(var25, "starRoutingLock\n      .readLock()");
         var2 = var25;
         var2.lock();

         try {
            int $i$a$$withLock$Bus$getHandler$2 = 0;
            Sequence $this$fold$iv = SequencesKt.generateSequence($this$getHandler, Bus.getHandler$2$1.INSTANCE);
            Object initial$iv = (Participant)null;
            int $i$f$fold = 0;
            Object accumulator$iv = initial$iv;

            for (java.util.Iterator element$iv$it = $this$fold$iv.iterator(); element$iv$it.hasNext(); ) {
               Object element$iv = (Object)element$iv$it.next();
               URI uri = (URI)element$iv;
               Participant acc = (Participant)accumulator$iv;
               int $i$a$$fold$Bus$getHandler$2$2 = 0;
               Object var26 = acc;
               if (acc == null) {
                  var26 = this.starRouting.get(uri);
               }

               accumulator$iv = var26;
            }

            var20 = (Participant)accumulator$iv;
         } finally {
            var2.unlock();
         }

         var24 = var20;
      }

      return (Participant)var24;
   }

   @NotNull
   public final <ReturnType> Either<ErrorResult, ReturnType> rpcSync(@NotNull Method<Unit, ReturnType> m) {
      Intrinsics.checkNotNullParameter(m, "m");
      return this.rpcSync(m, Unit.INSTANCE);
   }

   @NotNull
   public final <ArgType, ReturnType> Either<ErrorResult, ReturnType> rpcSync(@NotNull Method<ArgType, ReturnType> m, ArgType arg) {
      Intrinsics.checkNotNullParameter(m, "m");

      Either handler;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         Participant handlerx = this.getHandler(m.getBaseAddress());
         Either var12;
         if (handlerx != null) {
            var12 = handlerx.call(m, arg);
         } else {
            LOGGER.warn("No receiver: {}", m.getBaseAddress().getPath());
            var12 = Either.left(new BusErrorResult.NoReceiver(m));
            Intrinsics.checkNotNullExpressionValue(var12, "{\n        LOGGER.warn(\"N\u2026lt.NoReceiver(m))\n      }");
         }

         handler = var12;
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
         String msg = "Error in RPC call: " + m.getBaseAddress() + "." + m + "(" + arg + ") was interrupted";
         LOGGER.warn(msg, e);
         Either var11 = Either.left(new Interrupted(msg));
         Intrinsics.checkNotNullExpressionValue(var11, "{\n      Thread.currentTh\u2026t.Interrupted(msg))\n    }");
         handler = var11;
      } catch (Throwable e) {
         Logger var10000 = LOGGER;
         Object[] msg = new Object[]{m.getBaseAddress(), m, arg, e.getClass().getSimpleName(), e};
         var10000.error("Error in RPC call: {}.{}({}) threw {}", msg);
         Either var10 = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(var10, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         handler = var10;
      }

      return handler;
   }

   @NotNull
   public final <ArgType, ReturnType> CompletableFuture<Either<ErrorResult, ReturnType>> rpcAsyncNative(
      @NotNull Method<ArgType, CompletableFuture<Either<ErrorResult, ReturnType>>> m, ArgType arg
   ) {
      Intrinsics.checkNotNullParameter(m, "m");
      return KEitherUtils.flatten(this.rpcSync(m, arg));
   }

   @NotNull
   public final <ArgType, ReturnType, T> CompletableFuture<T> rpcAsync(
      @NotNull Method<ArgType, ReturnType> m, ArgType arg, @NotNull Function1<? super Either<ErrorResult, ReturnType>, ? extends T> callback
   ) {
      Intrinsics.checkNotNullParameter(m, "m");
      Intrinsics.checkNotNullParameter(callback, "callback");
      CompletableFuture result = new CompletableFuture();

      try {
         Future future = this.taskExecutor.submit(() -> Bus.rpcAsync$lambda$8(result, callback, this, m, arg));
         result.whenComplete((var2, error) -> Bus.rpcAsync$lambda$9(m, future, var2, (Throwable)error));
      } catch (RejectedExecutionException e) {
         LOGGER.error("Error calling {} asynchronously, ExecutorService rejected execution!", m);
      }

      return result;
   }

   @NotNull
   public final <ArgType, ReturnType> CompletableFuture<Unit> rpcAsync(
      @NotNull Method<ArgType, ReturnType> m, ArgType arg, @NotNull Consumer<Either<ErrorResult, ReturnType>> callback
   ) {
      Intrinsics.checkNotNullParameter(m, "m");
      Intrinsics.checkNotNullParameter(callback, "callback");
      return this.rpcAsync(m, arg, new Bus.rpcAsync$2<ReturnType>(callback));
   }

   @NotNull
   public final <ArgType, ReturnType> CompletableFuture<Either<ErrorResult, ReturnType>> rpcAsync(@NotNull Method<ArgType, ReturnType> m, ArgType arg) {
      Intrinsics.checkNotNullParameter(m, "m");
      return this.rpcAsync(m, arg, Bus.rpcAsync$3.INSTANCE);
   }

   @NotNull
   public final <ReturnType> CompletableFuture<Either<ErrorResult, ReturnType>> rpcAsync(@NotNull Method<Unit, ReturnType> m) {
      Intrinsics.checkNotNullParameter(m, "m");
      return this.rpcAsync(m, Unit.INSTANCE);
   }

   public final void publish(@NotNull Event<Unit> n) {
      Intrinsics.checkNotNullParameter(n, "n");
      this.publish(n, Unit.INSTANCE);
   }

   public final <PayloadType> void publish(@NotNull Event<PayloadType> n, @Nullable PayloadType arg) {
      Intrinsics.checkNotNullParameter(n, "n");
      Iterable $this$forEach$iv = this.getSubscribersSnapshot(n);
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Participant it = (Participant)element$iv;
         int $i$a$$forEach$Bus$publish$1 = 0;

         try {
            it.receiveEvent(n, arg);
         } catch (Exception e) {
            LOGGER.error("Error thrown when publishing event {}", n, e);
         }
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final void subscribe(@NotNull Event<?> n, @NotNull Participant p) {
      Intrinsics.checkNotNullParameter(n, "n");
      Intrinsics.checkNotNullParameter(p, "p");
      synchronized (this.subscribers) {
         int $i$a$$synchronized$Bus$subscribe$1 = 0;
         this.getSubscribers(n).add(p);
         p.noticeSubscription(n);
         Unit var6 = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   public final boolean isSubscribed(@NotNull Event<?> n, @NotNull Participant p) {
      Intrinsics.checkNotNullParameter(n, "n");
      Intrinsics.checkNotNullParameter(p, "p");
      synchronized (this.subscribers) {
         int $i$a$$synchronized$Bus$isSubscribed$1 = 0;
         return this.getSubscribers(n).contains(p);
      }
   }

   public final void subscribeToDataPoint(@NotNull DataPoint<?> d, @NotNull Participant p) {
      Intrinsics.checkNotNullParameter(d, "d");
      Intrinsics.checkNotNullParameter(p, "p");
      this.subscribe(new NewValue(d), p);
   }

   // $VF: Extended synchronized range to monitorexit
   public final boolean unsubscribe(@NotNull Event<?> n, @NotNull Participant p) {
      Intrinsics.checkNotNullParameter(n, "n");
      Intrinsics.checkNotNullParameter(p, "p");
      p.noticeUnsubscription(n);
      synchronized (this.subscribers) {
         int $i$a$$synchronized$Bus$unsubscribe$1 = 0;
         return this.getSubscribers(n).remove(p);
      }
   }

   public final boolean unsubscribeFromDataPoint(@NotNull DataPoint<?> d, @NotNull Participant p) {
      Intrinsics.checkNotNullParameter(d, "d");
      Intrinsics.checkNotNullParameter(p, "p");
      return this.unsubscribe(new NewValue(d), p);
   }

   @Nullable
   public final <T> T read(@NotNull DataPoint<T> d) {
      Intrinsics.checkNotNullParameter(d, "d");
      Participant var10000 = this.getHandler(d.getBaseAddress());
      return var10000 != null ? var10000.readOwn(d) : null;
   }

   @NotNull
   public final <T> Constraint<T> getConstraints(@NotNull DataPoint<T> d) {
      Intrinsics.checkNotNullParameter(d, "d");
      Object var10000 = this.rpcSync((Method<Unit, Constraint<? super T>>)(new GetDataPointConstraint<>(d))).orElse(Constraint.Absurdity.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(var10000, "rpcSync(GetDataPointCons\u2026lse(Constraint.Absurdity)");
      return (Constraint<T>)var10000;
   }

   public final <T> void write(@NotNull WritableDataPoint<T> d, @Nullable T data) {
      Intrinsics.checkNotNullParameter(d, "d");
      Participant var10000 = this.getHandler(d.getBaseAddress());
      if (var10000 != null) {
         var10000.writeOwn(d, data);
      }
   }

   @NotNull
   public final <T> Pair<T, T> modify(@NotNull WritableDataPoint<T> d, @NotNull Function1<? super T, ? extends T> f) {
      Intrinsics.checkNotNullParameter(d, "d");
      Intrinsics.checkNotNullParameter(f, "f");
      Object oldValue = this.read(d);
      Object newValue = f.invoke((T)oldValue);
      this.write(d, (T)newValue);
      return TuplesKt.to((T)oldValue, (T)newValue);
   }

   // $VF: Extended synchronized range to monitorexit
   private final List<Participant> getSubscribers(Event<?> n) {
      synchronized (this.subscribers) {
         int $i$a$$synchronized$Bus$getSubscribers$1 = 0;
         Object var10000 = this.subscribers.computeIfAbsent(n, Bus::getSubscribers$lambda$15$lambda$14);
         Intrinsics.checkNotNullExpressionValue(var10000, "subscribers.computeIfAbsent(n) { mutableListOf() }");
         return (List<Participant>)var10000;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   private final List<Participant> getSubscribersSnapshot(Event<?> n) {
      synchronized (this.subscribers) {
         int $i$a$$synchronized$Bus$getSubscribersSnapshot$1 = 0;
         return new ArrayList<>(this.getSubscribers(n));
      }
   }

   public final void shutdown() {
      this.taskExecutor.shutdownNow();

      try {
         this.taskExecutor.awaitTermination(5000L, TimeUnit.MILLISECONDS);
      } catch (InterruptedException e) {
         LOGGER.error("Error shutting down tasks", e);
         Thread.currentThread().interrupt();
      }
   }

   private static final Boolean rpcAsync$lambda$8(CompletableFuture $result, Function1 $callback, Bus this$0, Method $m, Object $arg) {
      Intrinsics.checkNotNullParameter($result, "$result");
      Intrinsics.checkNotNullParameter($callback, "$callback");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($m, "$m");
      return $result.complete($callback.invoke(this$0.rpcSync($m, $arg)));
   }

   private static final void rpcAsync$lambda$9(Method $m, Future $future, Object var2, Throwable error) {
      Intrinsics.checkNotNullParameter($m, "$m");
      if (error != null) {
         LOGGER.error("Error calling {} asynchronously!", $m);
         $future.cancel(true);
      }
   }

   private static final List getSubscribers$lambda$15$lambda$14(Event it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return new ArrayList<>();
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(Bus.class);
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(Bus::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/common/bus/Bus$Companion;", "", "()V", "LOGGER", "Lorg/slf4j/Logger;", "eds-common-bus"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Ljava/net/URI;", "it", "invoke"}
   )
   static final class getHandler$2$1 extends Lambda<URI> implements Function1<URI, URI> {
      public static final Bus.getHandler$2$1 INSTANCE = new Bus.getHandler$2$1();

      getHandler$2$1() {
         super(1);
      }

      @Nullable
      public final URI invoke(@NotNull URI it) {
         Intrinsics.checkNotNullParameter(it, "it");
         try {
            return Intrinsics.areEqual(it, new URI("/")) ? null : it.resolve("..");
         } catch (java.net.URISyntaxException $e) {
            throw Bus.<RuntimeException>$sneakyThrow($e);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00030\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "",
            "ArgType",
            "ReturnType",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "invoke"
      }
   )
   static final class rpcAsync$2<ReturnType> extends Lambda<Unit> implements Function1<Either<ErrorResult, ReturnType>, Unit> {
      final Consumer<Either<ErrorResult, ReturnType>> $callback;

      rpcAsync$2(Consumer $callback) {
         super(1);
         this.$callback = $callback;
      }

      // Original: void invoke(..) + Brücke Object invoke(..) -> Unit; in Java eine Methode
      public final Unit invoke(@NotNull Either<ErrorResult, ReturnType> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         this.$callback.accept(it);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "ReturnType",
            "ArgType",
            "it",
            "invoke"
      }
   )
   static final class rpcAsync$3<ReturnType>
      extends Lambda<Either<ErrorResult, ReturnType>>
      implements Function1<Either<ErrorResult, ReturnType>, Either<ErrorResult, ReturnType>> {
      public static final Bus.rpcAsync$3 INSTANCE = new Bus.rpcAsync$3();

      rpcAsync$3() {
         super(1);
      }

      @NotNull
      public final Either<ErrorResult, ReturnType> invoke(@NotNull Either<ErrorResult, ReturnType> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it;
      }
   }
   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }
}
