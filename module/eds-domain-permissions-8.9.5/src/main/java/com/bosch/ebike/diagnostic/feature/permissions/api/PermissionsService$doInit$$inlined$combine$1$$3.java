package com.bosch.ebike.diagnostic.feature.permissions.api;

import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permissions;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "PermissionsService.kt",
   l = 333,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService$doInit$$inlined$combine$1$3"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u008a@\u00a8\u0006\u0007",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}
)
public final class PermissionsService$doInit$$inlined$combine$1$$3
   extends SuspendLambda
   implements Function3<FlowCollector<? super Permissions>, Object[], Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;

   public PermissionsService$doInit$$inlined$combine$1$$3(Continuation $completion) {
      super(3, $completion);
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
            Object[] it = (Object[])this.L$1;
            FlowCollector collector = $this$combineInternal;
            Permissions[] listOfPermissions = (Permissions[])it;
            Permissions[] $this$fold$iv = listOfPermissions;
            Object initial$iv = Permissions.Companion.getNONE();
            Object accumulator$iv = initial$iv;
            int index = 0;

            for (int length = $this$fold$iv.length; index < length; index++) {
               Object element$iv = $this$fold$iv[index];
               Object b = element$iv;
               Permissions a = (Permissions)accumulator$iv;
               accumulator$iv = a.plus((Permissions)b);
            }

            Continuation continuation = this;
            this.label = 1;
            if (collector.emit(accumulator$iv, continuation) == coroutineSuspended) {
               return coroutineSuspended;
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

   @Nullable
   public final Object invoke(@NotNull FlowCollector<? super Permissions> p1, @NotNull Object[] p2, @Nullable Continuation<? super Unit> p3) {
      PermissionsService$doInit$$inlined$combine$1$$3 continuation = new PermissionsService$doInit$$inlined$combine$1$$3(p3);
      continuation.L$0 = p1;
      continuation.L$1 = p2;
      return continuation.invokeSuspend(Unit.INSTANCE);
   }
}
