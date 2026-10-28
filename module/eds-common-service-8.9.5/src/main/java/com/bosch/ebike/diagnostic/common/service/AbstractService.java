package com.bosch.ebike.diagnostic.common.service;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 02\u00020\u0001:\u00010B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010 \u001a\u00020!H$J\b\u0010\"\u001a\u00020!H\u0016J\u0006\u0010#\u001a\u00020!J\u001e\u0010$\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ8\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H'0&\"\u0004\b\u0000\u0010'2\u0018\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H'0&0)H\u0084\b\u00f8\u0001\u0000J,\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002H'0&\"\u0004\b\u0000\u0010'2\f\u0010(\u001a\b\u0012\u0004\u0012\u0002H'0)H\u0084\b\u00f8\u0001\u0000J\u0006\u0010+\u001a\u00020!J<\u0010,\u001a\u000e\u0012\u0004\u0012\u0002H'\u0012\u0004\u0012\u0002H'0-\"\u0004\b\u0000\u0010'*\b\u0012\u0004\u0012\u0002H'0\u00062\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u0002H'\u0012\u0004\u0012\u0002H'0/H\u0084\b\u00f8\u0001\u0000R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0006X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r8\u0004@BX\u0085.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R*\u0010\u0019\u001a\u00070\r\u00a2\u0006\u0002\b\u00182\u000b\u0010\f\u001a\u00070\r\u00a2\u0006\u0002\b\u00188\u0004@BX\u0085.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0010R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0015X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R \u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u001c8\u0004@BX\u0085.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "dependencies",
         "",
         "(Ljava/util/List;)V",
         "_initializationErrors",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "get_initializationErrors",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "_isInitialized",
         "",
         "<set-?>",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "default",
         "getDefault",
         "()Lkotlinx/coroutines/CoroutineDispatcher;",
         "getDependencies",
         "()Ljava/util/List;",
         "initCalled",
         "initializationErrors",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getInitializationErrors",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "Lorg/jetbrains/annotations/BlockingExecutor;",
         "io",
         "getIo",
         "isInitialized",
         "Lkotlinx/coroutines/CoroutineScope;",
         "scope",
         "getScope",
         "()Lkotlinx/coroutines/CoroutineScope;",
         "doInit",
         "",
         "doShutdown",
         "init",
         "manualInjections",
         "safe",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "T",
         "actual",
         "Lkotlin/Function0;",
         "safeWrap",
         "shutdown",
         "getUpdateAndGet",
         "Lkotlin/Pair;",
         "function",
         "Lkotlin/Function1;",
         "Companion",
         "eds-common-service"
   }
)
public abstract class AbstractService implements IService {
   @NotNull
   public static final AbstractService.Companion Companion = new AbstractService.Companion(null);
   @NotNull
   private final List<IService> dependencies;
   @NotNull
   private final MutableStateFlow<Boolean> _isInitialized;
   @NotNull
   private final StateFlow<Boolean> isInitialized;
   @NotNull
   private final MutableStateFlow<List<ErrorResult>> _initializationErrors;
   private volatile boolean initCalled;
   @Inject
   @Named("CoroutineScope_DefaultScope")
   private CoroutineScope scope;
   @Inject
   @Named("Dispatcher_IO")
   private CoroutineDispatcher io;
   @Inject
   @Named("Dispatcher_Default")
   private CoroutineDispatcher default_;
   private static final Logger LOGGER = LoggerFactory.getLogger(AbstractService.class);

   public AbstractService(@NotNull List<? extends IService> dependencies) {
      super();
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
      this.dependencies = (List<IService>)dependencies;
      this._isInitialized = Companion.state(false);
      this.isInitialized = FlowKt.asStateFlow(this._isInitialized);
      this._initializationErrors = Companion.state(CollectionsKt.emptyList());
   }

   @NotNull
   public final List<IService> getDependencies() {
      return this.dependencies;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isInitialized() {
      return this.isInitialized;
   }

   @NotNull
   protected final MutableStateFlow<List<ErrorResult>> get_initializationErrors() {
      return this._initializationErrors;
   }

   @NotNull
   @Override
   public StateFlow<List<ErrorResult>> getInitializationErrors() {
      return FlowKt.asStateFlow(this._initializationErrors);
   }

   @NotNull
   protected final CoroutineScope getScope() {
      if (this.scope != null) {
         return this.scope;
      }

      Intrinsics.throwUninitializedPropertyAccessException("scope");
      return null;
   }

   @NotNull
   protected final CoroutineDispatcher getIo() {
      if (this.io != null) {
         return this.io;
      }

      Intrinsics.throwUninitializedPropertyAccessException("io");
      return null;
   }

   @NotNull
   protected final CoroutineDispatcher getDefault() {
      if (this.default_ != null) {
         return this.default_;
      }

      Intrinsics.throwUninitializedPropertyAccessException("default");
      return null;
   }

   public final void manualInjections(@NotNull CoroutineScope scope, @NotNull CoroutineDispatcher io, @NotNull CoroutineDispatcher default_) {
      Intrinsics.checkNotNullParameter(scope, "scope");
      Intrinsics.checkNotNullParameter(io, "io");
      Intrinsics.checkNotNullParameter(default_, "default");
      this.scope = scope;
      this.io = io;
      this.default_ = default_;
   }

   @Override
   public final void init() {
      label37: {
         synchronized (this) {
            int $i$a$$synchronized$AbstractService$init$1 = 0;
            if (!this.initCalled) {
               this.initCalled = true;
               Unit var5 = Unit.INSTANCE;
               break label37;
            }
         }

         return;
      }

      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new AbstractService.init$2(this, null), 3, null);
   }

   protected abstract void doInit();

   @Override
   public final void shutdown() {
      this.doShutdown();
      KotlinBruecke.CoroutineScopeKt_cancel$default(this.getScope(), null, 1, null);
   }

   public void doShutdown() {
   }

   @NotNull
   protected final <T> Either<ErrorResult, T> safe(@NotNull Function0<? extends Either<ErrorResult, T>> actual) {
      Intrinsics.checkNotNullParameter(actual, "actual");
      int $i$f$safe = 0;

      Either var3;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         var3 = (Either)actual.invoke();
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
         String msg = "call was interrupted";
         Companion.getLOGGER().warn(msg, e);
         Either var8 = Either.left(new Interrupted(msg));
         Intrinsics.checkNotNullExpressionValue(var8, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var3 = var8;
      } catch (Throwable e) {
         Companion.getLOGGER().error("call threw {}", e.getClass().getSimpleName(), e);
         Either var10000 = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var3 = var10000;
      }

      return var3;
   }

   @NotNull
   protected final <T> Either<ErrorResult, T> safeWrap(@NotNull Function0<? extends T> actual) {
      Intrinsics.checkNotNullParameter(actual, "actual");
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var6;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$AbstractService$safeWrap$1 = 0;
         Either var11 = Either.right(actual.invoke());
         Intrinsics.checkNotNullExpressionValue(var11, "right(actual())");
         var6 = var11;
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         Companion.getLOGGER().warn(msg$iv, e$iv);
         Either var10 = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(var10, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var6 = var10;
      } catch (Throwable e$iv) {
         Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var6 = var10000;
      }

      return var6;
   }

   @NotNull
   protected final <T> Pair<T, T> getUpdateAndGet(@NotNull MutableStateFlow<T> $this$getUpdateAndGet, @NotNull Function1<? super T, ? extends T> function) {
      Intrinsics.checkNotNullParameter($this$getUpdateAndGet, "<this>");
      Intrinsics.checkNotNullParameter(function, "function");
      int $i$f$getUpdateAndGet = 0;

      Object prevValue;
      Object nextValue;
      do {
         prevValue = $this$getUpdateAndGet.getValue();
         nextValue = function.invoke((T)prevValue);
      } while (!$this$getUpdateAndGet.compareAndSet((T)prevValue, (T)nextValue));

      return TuplesKt.to((T)prevValue, (T)nextValue);
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   public static final MutableStateFlow access$get_isInitialized$p(AbstractService $this) {
      return $this._isInitialized;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\n0\t\"\u0004\b\u0000\u0010\nJ\u0014\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\n0\f\"\u0004\b\u0000\u0010\nJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\f\"\u0004\b\u0000\u0010\n2\u0006\u0010\r\u001a\u0002H\n\u00a2\u0006\u0002\u0010\u000eR\u0019\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/service/AbstractService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "event",
            "Lkotlinx/coroutines/flow/MutableSharedFlow;",
            "T",
            "state",
            "Lkotlinx/coroutines/flow/MutableStateFlow;",
            "initialValue",
            "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/MutableStateFlow;",
            "eds-common-service"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final <T> MutableStateFlow<T> state() {
         return StateFlowKt.MutableStateFlow(null);
      }

      @NotNull
      public final <T> MutableStateFlow<T> state(T initialValue) {
         return StateFlowKt.MutableStateFlow((T)initialValue);
      }

      @NotNull
      public final <T> MutableSharedFlow<T> event() {
         return KotlinBruecke.SharedFlowKt_MutableSharedFlow$default(0, 0, null, 7, null);
      }

      public final Logger getLOGGER() {
         return AbstractService.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "AbstractService.kt",
      l = 90,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.common.service.AbstractService$init$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class init$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final AbstractService this$0;

      init$2(AbstractService $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Iterable $this$map$iv = this.this$0.getDependencies();
               int $i$f$map = 0;
               Iterable $this$unsafeTransform$iv$iv = $this$map$iv;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
               int $i$f$mapTo = 0;

               for (Object item$iv$iv : $this$unsafeTransform$iv$iv) {
                  IService $i$a$$foldRight$AbstractService$init$2$2 = (IService)item$iv$iv;
                  Collection var11 = destination$iv$iv;
                  int $i$a$$map$AbstractService$init$2$1 = 0;
                  var11.add($i$a$$foldRight$AbstractService$init$2$2.isInitialized());
               }

               List $this$foldRight$iv = (List)destination$iv$iv;
               Object initial$iv = FlowKt.<Boolean>flowOf(Boxing.boxBoolean(true));
               int $i$f$foldRight = 0;
               Object accumulator$iv = initial$iv;
               if (!$this$foldRight$iv.isEmpty()) {
                  ListIterator iterator$iv = $this$foldRight$iv.listIterator($this$foldRight$iv.size());

                  while (iterator$iv.hasPrevious()) {
                     Object var10000 = iterator$iv.previous();
                     Object var23 = accumulator$iv;
                     StateFlow f1 = (StateFlow)var10000;
                     int $i$a$$foldRight$AbstractService$init$2$2 = 0;
                     accumulator$iv = FlowKt.flowCombine((Flow)f1, (Flow)var23, (Function3)new AbstractService.init$2.$2$1(null));
                  }
               }

               Flow $this$filter$iv = (Flow)accumulator$iv;
               Flow $this$unsafeTransform$iv$ivx = $this$filter$iv;
               Flow var26 = FlowKt.take(new AbstractService$init$2$invokeSuspend$$inlined$filter$1($this$unsafeTransform$iv$ivx), 1);
               FlowCollector var10001 = new AbstractService.init$2.$4(this.this$0);
               Continuation var10002 = this;
               this.label = 1;
               if (var26.collect(var10001, var10002) == var12) {
                  return var12;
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
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new AbstractService.init$2(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractService.init$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "AbstractService.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.common.service.AbstractService$init$2$2$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@",
         d2 = {"<anonymous>", "", "b1", "b2"}
      )
      static final class $2$1 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
         int label;
         boolean Z$0;
         boolean Z$1;

         $2$1(Continuation $completion) {
            super(3, $completion);
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  boolean b1 = this.Z$0;
                  boolean b2 = this.Z$1;
                  return Boxing.boxBoolean(b1 && b2);
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @Nullable
         public final Object invoke(boolean p1, boolean p2, @Nullable Continuation<? super Boolean> p3) {
            AbstractService.init$2.$2$1 var4 = new AbstractService.init$2.$2$1(p3);
            var4.Z$0 = p1;
            var4.Z$1 = p2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         // Brücke wie im Original-Bytecode (invoke(Object,Object,Object))
         @Override
         public Object invoke(Boolean p1, Boolean p2, Continuation<? super Boolean> p3) {
            return this.invoke(p1.booleanValue(), p2.booleanValue(), p3);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@\u00a2\u0006\u0004\b\u0004\u0010\u0005",
         d2 = {"<anonymous>", "", "it", "", "emit", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;"}
      )
      static final class $4<T> implements FlowCollector {
         final AbstractService this$0;

         $4(AbstractService $receiver) {
            this.this$0 = $receiver;
         }

         @Nullable
         public final Object emit(boolean it, @NotNull Continuation<? super Unit> $completion) {
            AbstractService this_$iv$iv = this.this$0;
            AbstractService var4 = this.this$0;
            int $i$f$safeWrap = 0;
            int $i$f$safe = 0;

            Either var10;
            try {
               if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
               int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
               int $i$a$$safeWrap$AbstractService$init$2$4$1 = 0;
               var4.doInit();
               AbstractService.access$get_isInitialized$p(var4).setValue(Boxing.boxBoolean(true));
               AbstractService.Companion.getLOGGER().info("{} init done", Reflection.getOrCreateKotlinClass(var4.getClass()).getSimpleName());
               Either var15 = Either.right(Unit.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var15, "right(actual())");
               var10 = var15;
            } catch (InterruptedException e$iv$iv) {
               Thread.currentThread().interrupt();
               String msg$iv$iv = "call was interrupted";
               AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
               Either var14 = Either.left(new Interrupted(msg$iv$iv));
               Intrinsics.checkNotNullExpressionValue(var14, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
               var10 = var14;
            } catch (Throwable e$iv$iv) {
               AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
               Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
               Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
               var10 = var10000;
            }

            var10.handleLeft(e -> AbstractService.init$2.$4.emit$lambda$2(this.this$0, (ErrorResult)e));
            return Unit.INSTANCE;
         }

         // Brücke wie im Original-Bytecode
         @Override
         public Object emit(Object value, Continuation $completion) {
            return this.emit(((Boolean)value).booleanValue(), $completion);
         }

         private static final void emit$lambda$2(AbstractService this$0, ErrorResult e) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            EitherUtils.log(AbstractService.Companion.getLOGGER(), e, Reflection.getOrCreateKotlinClass(this$0.getClass()).getSimpleName() + " init error");
            MutableStateFlow $this$update$iv = this$0.get_initializationErrors();
            int $i$f$update = 0;

            Object prevValue$iv;
            Object nextValue$iv;
            do {
               prevValue$iv = $this$update$iv.getValue();
               nextValue$iv = (List)prevValue$iv;
               int $i$a$$update$AbstractService$init$2$4$2$1 = 0;
               Collection var10000 = (Collection)nextValue$iv;
               Intrinsics.checkNotNullExpressionValue(e, "e");
               nextValue$iv = CollectionsKt.plus(var10000, e);
            } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
         }
      }
   }
}
