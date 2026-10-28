package com.bosch.ebike.diagnostic.common.service;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "collectedDependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "(Ljava/util/List;)V",
         "_allServicesInitialized",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "allServicesInitialized",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAllServicesInitialized",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "doInit",
         "",
         "doShutdown",
         "getUninitialized",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "eds-common-service"
   }
)
public abstract class ServicesInitializer extends AbstractService {
   @NotNull
   private final List<Initializable> collectedDependencies;
   @NotNull
   private final MutableStateFlow<Boolean> _allServicesInitialized;

   public ServicesInitializer(@NotNull List<? extends Initializable> collectedDependencies) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(collectedDependencies, "collectedDependencies");
      this.collectedDependencies = (List<Initializable>)collectedDependencies;
      this._allServicesInitialized = AbstractService.Companion.state(false);
   }

   @NotNull
   public final StateFlow<Boolean> getAllServicesInitialized() {
      return FlowKt.asStateFlow(this._allServicesInitialized);
   }

   @Override
   protected void doInit() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new ServicesInitializer.doInit$1(this, null), 3, null);
      Iterable $this$forEach$iv = this.collectedDependencies;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Initializable p0 = (Initializable)element$iv;
         int $i$a$$forEach$ServicesInitializer$doInit$2 = 0;
         p0.init();
      }
   }

   @NotNull
   public final List<IService> getUninitialized() {
      return SequencesKt.toList(
         SequencesKt.flatMapIterable(
            SequencesKt.filterNot(CollectionsKt.asSequence(this.collectedDependencies), ServicesInitializer.getUninitialized$1.INSTANCE),
            ServicesInitializer.getUninitialized$2.INSTANCE
         )
      );
   }

   @Override
   public void doShutdown() {
      Iterable $this$forEach$iv = CollectionsKt.asReversed(this.collectedDependencies);
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Initializable p0 = (Initializable)element$iv;
         int $i$a$$forEach$ServicesInitializer$doShutdown$1 = 0;
         p0.shutdown();
      }
   }

   public static final List access$getCollectedDependencies$p(ServicesInitializer $this) {
      return $this.collectedDependencies;
   }

   public static final MutableStateFlow access$get_allServicesInitialized$p(ServicesInitializer $this) {
      return $this._allServicesInitialized;
   }

   @DebugMetadata(
      f = "ServicesInitializer.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.common.service.ServicesInitializer$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final ServicesInitializer this$0;

      doInit$1(ServicesInitializer $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(ServicesInitializer.access$getCollectedDependencies$p(this.this$0));
               int $i$f$filterIsInstance = 0;
               Sequence var10000 = SequencesKt.filter(
                  $this$filterIsInstance$iv, ServicesInitializer$doInit$1$invokeSuspend$$inlined$filterIsInstance$1.INSTANCE
               );
               Intrinsics.checkNotNull(
                  var10000, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
               );
               Collection $this$toTypedArray$iv = SequencesKt.toList(SequencesKt.map(var10000, ServicesInitializer.doInit$1.$1.INSTANCE));
               $i$f$filterIsInstance = 0;
               Collection thisCollection$iv = $this$toTypedArray$iv;
               Object[] var21 = thisCollection$iv.toArray(new StateFlow[0]);
               Intrinsics.checkNotNull(var21, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               Flow[] flows$iv = (StateFlow[])var21;
               flows$iv = Arrays.copyOf(flows$iv, flows$iv.length);
               int $i$f$combine = 0;
               $i$f$filterIsInstance = 0;
               FlowKt.launchIn(
                  FlowKt.onEach(
                     new ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$1(flows$iv), new ServicesInitializer.doInit$1.$3(this.this$0, null)
                  ),
                  $this$launch
               );
               List servicesInitialized = SequencesKt.toList(
                  SequencesKt.filterNotNull(
                     SequencesKt.map(
                        CollectionsKt.asSequence(ServicesInitializer.access$getCollectedDependencies$p(this.this$0)),
                        ServicesInitializer.doInit$1.servicesInitialized$1.INSTANCE
                     )
                  )
               );
               Collection $this$toTypedArray$ivx = servicesInitialized;
               int $i$f$toTypedArray = 0;
               Collection thisCollection$ivx = $this$toTypedArray$ivx;
               Object[] var22 = thisCollection$ivx.toArray(new StateFlow[0]);
               Intrinsics.checkNotNull(var22, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
               StateFlow[] var12 = (StateFlow[])var22;
               Flow[] var13 = Arrays.copyOf(var12, var12.length);
               ServicesInitializer var17 = this.this$0;
               int $i$f$combinex = 0;
               int $i$f$unsafeFlow = 0;
               FlowKt.launchIn(new ServicesInitializer$doInit$1$invokeSuspend$$inlined$combine$2(var13, var17, servicesInitialized), $this$launch);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServicesInitializer.doInit$1 var3 = new ServicesInitializer.doInit$1(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServicesInitializer.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode (ServicesInitializer$doInit$1$$1: Kotlin-Eigenschaftsreferenz IService::initializationErrors, fehlte im Decompilat)
      static final class $1 extends kotlin.jvm.internal.PropertyReference1Impl {
         public static final ServicesInitializer.doInit$1.$1 INSTANCE = new ServicesInitializer.doInit$1.$1();

         $1() {
            super(IService.class, "initializationErrors", "getInitializationErrors()Lkotlinx/coroutines/flow/StateFlow;", 0);
         }

         @Nullable
         @Override
         public Object get(@Nullable Object receiver) {
            return ((IService)receiver).getInitializationErrors();
         }
      }

      @DebugMetadata(
         f = "ServicesInitializer.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.common.service.ServicesInitializer$doInit$1$3"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;"}
      )
      static final class $3 extends SuspendLambda implements Function2<List<? extends ErrorResult>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final ServicesInitializer this$0;

         $3(ServicesInitializer $receiver, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  List it = (List)this.L$0;
                  this.this$0.get_initializationErrors().setValue(it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ServicesInitializer.doInit$1.$3 var3 = new ServicesInitializer.doInit$1.$3(this.this$0, $completion);
            var3.L$0 = value;
            return var3;
         }

         @Nullable
         public final Object invoke(@NotNull List<? extends ErrorResult> p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServicesInitializer.doInit$1.$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
         d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/StateFlow;", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/Initializable;", "invoke"}
      )
      static final class servicesInitialized$1 extends Lambda<StateFlow<? extends Boolean>> implements Function1<Initializable, StateFlow<? extends Boolean>> {
         public static final ServicesInitializer.doInit$1.servicesInitialized$1 INSTANCE = new ServicesInitializer.doInit$1.servicesInitialized$1();

         servicesInitialized$1() {
            super(1);
         }

         @Nullable
         public final StateFlow<Boolean> invoke(@NotNull Initializable it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Initializable var2 = it;
            return var2 instanceof ServicesInitializer
               ? ((ServicesInitializer)it).getAllServicesInitialized()
               : (var2 instanceof IService ? ((IService)it).isInitialized() : null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/common/common/Initializable;)Ljava/lang/Boolean;"
      }
   )
   static final class getUninitialized$1 extends Lambda<Boolean> implements Function1<Initializable, Boolean> {
      public static final ServicesInitializer.getUninitialized$1 INSTANCE = new ServicesInitializer.getUninitialized$1();

      getUninitialized$1() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(@NotNull Initializable it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Initializable var2 = it;
         return var2 instanceof ServicesInitializer
            ? ((ServicesInitializer)it).getAllServicesInitialized().getValue()
            : (var2 instanceof IService ? ((IService)it).isInitialized().getValue() : true);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/common/service/IService;",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
            "invoke"
      }
   )
   static final class getUninitialized$2 extends Lambda<List<? extends IService>> implements Function1<Initializable, List<? extends IService>> {
      public static final ServicesInitializer.getUninitialized$2 INSTANCE = new ServicesInitializer.getUninitialized$2();

      getUninitialized$2() {
         super(1);
      }

      @NotNull
      public final List<IService> invoke(@NotNull Initializable it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Initializable var2 = it;
         return var2 instanceof ServicesInitializer
            ? (List<IService>)CollectionsKt.plus((Collection)CollectionsKt.listOf(it), (Iterable)((ServicesInitializer)it).getUninitialized())
            : (var2 instanceof IService ? (List<IService>)(Object)CollectionsKt.listOf(it) : CollectionsKt.<IService>emptyList());
      }
   }
}
