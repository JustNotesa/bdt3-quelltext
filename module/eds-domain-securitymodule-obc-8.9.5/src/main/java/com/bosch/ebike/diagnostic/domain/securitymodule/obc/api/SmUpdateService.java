package com.bosch.ebike.diagnostic.domain.securitymodule.obc.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.UpdateableSecurityModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.obc.impl.SmUpdateServiceImpl;
import com.google.inject.ImplementedBy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ImplementedBy(SmUpdateServiceImpl.class)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0002\b\tJ\u001c\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/obc/api/SmUpdateService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "updateHsm",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "sm",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule;",
         "Blacklisted",
         "ObcError",
         "eds-domain-securitymodule-obc"
   }
)
public interface SmUpdateService extends IService {
   @NotNull
   Either<ErrorResult, Unit> updateHsm(@NotNull UpdateableSecurityModule sm);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/obc/api/SmUpdateService$Blacklisted;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "eds-domain-securitymodule-obc"
      }
   )
   final class Blacklisted extends ErrorResult {
      @NotNull
      public static final SmUpdateService.Blacklisted INSTANCE = new SmUpdateService.Blacklisted();

      private Blacklisted() {
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0002\u0010\u0003J\t\u0010\u0006\u001a\u00020\u0001H\u00c6\u0003J\u0013\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u00c6\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/obc/api/SmUpdateService$ObcError;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "cause",
            "(Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;)V",
            "getCause",
            "()Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-domain-securitymodule-obc"
      }
   )
   final class ObcError extends ErrorResult {
      @NotNull
      private final ErrorResult cause;

      public ObcError(@NotNull ErrorResult cause) {
         super();
         Intrinsics.checkNotNullParameter(cause, "cause");
         this.cause = cause;
      }

      @NotNull
      public final ErrorResult getCause() {
         return this.cause;
      }

      @NotNull
      public final ErrorResult component1() {
         return this.cause;
      }

      @NotNull
      public final SmUpdateService.ObcError copy(@NotNull ErrorResult cause) {
         Intrinsics.checkNotNullParameter(cause, "cause");
         return new SmUpdateService.ObcError(cause);
      }

      public static SmUpdateService.ObcError copy$default(SmUpdateService.ObcError this$0, ErrorResult cause, int mask, Object marker) {
         if ((mask & 1) != 0) {
            cause = this$0.cause;
         }

         return this$0.copy(cause);
      }

      @NotNull
      @Override
      public String toString() {
         return "ObcError(cause=" + this.cause + ")";
      }

      @Override
      public int hashCode() {
         return this.cause.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof SmUpdateService.ObcError otherObcError) ? false : Intrinsics.areEqual(this.cause, otherObcError.cause);
         }
      }
   }
}
