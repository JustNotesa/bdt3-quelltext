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
   implements Function3<FlowCollector<? super Permissions>, Permissions[], Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;

   public PermissionsService$doInit$$inlined$combine$1$$3(Continuation $completion) {
      super(3, $completion);
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
            Object[] it = (Object[])this.L$1;
            FlowCollector var5 = $this$combineInternal;
            Permissions[] listOfPermissions = (Permissions[])it;
            int $i$a$$combine$PermissionsService$doInit$2 = 0;
            Permissions[] $this$fold$iv = listOfPermissions;
            Object initial$iv = Permissions.Companion.getNONE();
            int $i$f$fold = 0;
            Object accumulator$iv = initial$iv;
            int var12 = 0;

            for (int var13 = $this$fold$iv.length; var12 < var13; var12++) {
               Object element$iv = $this$fold$iv[var12];
               Object b = element$iv;
               Permissions a = (Permissions)accumulator$iv;
               int $i$a$$fold$PermissionsService$doInit$2$1 = 0;
               accumulator$iv = a.plus((Permissions)b);
            }

            Continuation var10002 = this;
            this.label = 1;
            if (var5.emit(accumulator$iv, var10002) == var2) {
               return var2;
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
      PermissionsService$doInit$$inlined$combine$1$$3 var4 = new PermissionsService$doInit$$inlined$combine$1$$3(p3);
      var4.L$0 = p1;
      var4.L$1 = p2;
      return var4.invokeSuspend(Unit.INSTANCE);
   }
}
