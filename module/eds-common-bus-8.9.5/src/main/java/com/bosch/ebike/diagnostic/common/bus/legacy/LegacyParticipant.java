package com.bosch.ebike.diagnostic.common.bus.legacy;

import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0014J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020\u0019H\u0016R \u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8\u0004@BX\u0085.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR \u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8\u0004@BX\u0085.\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001e\u0010\u000f\u001a\u00020\u00108\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant;",
         "addressBook",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;Ljava/util/List;)V",
         "<set-?>",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "default",
         "getDefault",
         "()Lkotlinx/coroutines/CoroutineDispatcher;",
         "io",
         "getIo",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "getScope",
         "()Lkotlinx/coroutines/CoroutineScope;",
         "setScope",
         "(Lkotlinx/coroutines/CoroutineScope;)V",
         "uninitializedServiceDependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "afterInitialization",
         "",
         "service",
         "then",
         "Ljava/lang/Runnable;",
         "calculateInitDone",
         "",
         "shutdown",
         "eds-common-bus"
   }
)
public abstract class LegacyParticipant extends AbstractParticipant {
   @Inject
   @Named("CoroutineScope_DefaultScope")
   protected CoroutineScope scope;
   @NotNull
   private final List<IService> uninitializedServiceDependencies;
   @Inject
   @Named("Dispatcher_IO")
   private CoroutineDispatcher io;
   @Inject
   @Named("Dispatcher_Default")
   private CoroutineDispatcher default_;

   public LegacyParticipant(@NotNull AddressBook addressBook, @NotNull List<? extends DataPoint<?>> dataPoints) {
      super(addressBook, dataPoints);
      Intrinsics.checkNotNullParameter(addressBook, "addressBook");
      Intrinsics.checkNotNullParameter(dataPoints, "dataPoints");
      this.uninitializedServiceDependencies = new ArrayList<>();
   }

   @NotNull
   protected final CoroutineScope getScope() {
      if (this.scope != null) {
         return this.scope;
      }

      Intrinsics.throwUninitializedPropertyAccessException("scope");
      return null;
   }

   protected final void setScope(@NotNull CoroutineScope $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.scope = $set$$$;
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

   protected void afterInitialization(@NotNull IService service, @NotNull Runnable then) {
      Intrinsics.checkNotNullParameter(service, "service");
      Intrinsics.checkNotNullParameter(then, "then");
      this.uninitializedServiceDependencies.add(service);
      Flow $this$filter$iv = service.isInitialized();
      int $i$f$filter = 0;
      Flow $this$unsafeTransform$iv$iv = $this$filter$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.take(new LegacyParticipant$afterInitialization$$inlined$filter$1($this$unsafeTransform$iv$iv), 1),
            new LegacyParticipant.afterInitialization$2(this, service, then, null)
         ),
         this.getScope()
      );
   }

   @Override
   protected boolean calculateInitDone() {
      return super.calculateInitDone() && this.uninitializedServiceDependencies.isEmpty();
   }

   @Override
   public void shutdown() {
      super.shutdown();
      KotlinBruecke.CoroutineScopeKt_cancel$default(this.getScope(), null, 1, null);
   }

   public static final List access$getUninitializedServiceDependencies$p(LegacyParticipant $this) {
      return $this.uninitializedServiceDependencies;
   }

   public static final void access$checkInitDone(LegacyParticipant $this) {
      $this.checkInitDone();
   }

   @DebugMetadata(
      f = "LegacyParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant$afterInitialization$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class afterInitialization$2 extends SuspendLambda implements Function2<Object, Object, Object> {  // Typargumente angepasst (Original generisch)
      int label;
      final LegacyParticipant this$0;
      final IService $service;
      final Runnable $then;

      afterInitialization$2(LegacyParticipant $receiver, IService $service, Runnable $then, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$service = $service;
         this.$then = $then;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               LegacyParticipant.access$getUninitializedServiceDependencies$p(this.this$0).remove(this.$service);
               this.$then.run();
               LegacyParticipant.access$checkInitDone(this.this$0);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new LegacyParticipant.afterInitialization$2(this.this$0, this.$service, this.$then, $completion);
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((LegacyParticipant.afterInitialization$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brücke wie im Original-Bytecode (Kotlin-Lambda mit primitiven/Unsigned-Typen)
      @Override
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }
}
