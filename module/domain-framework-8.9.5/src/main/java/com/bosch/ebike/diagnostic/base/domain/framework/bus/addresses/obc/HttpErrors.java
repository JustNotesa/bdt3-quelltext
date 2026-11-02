package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
   d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/HttpErrors;", "", "()V", "BadStatusCode", "NoResponse", "domain-framework"}
)
public final class HttpErrors {
   @NotNull
   public static final HttpErrors INSTANCE = new HttpErrors();

   private HttpErrors() {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/HttpErrors$BadStatusCode;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "code",
            "",
            "(I)V",
            "getCode",
            "()I",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class BadStatusCode extends ErrorResult {
      private final int code;

      public BadStatusCode(int code) {
         this.code = code;
      }

      public final int getCode() {
         return this.code;
      }

      public final int component1() {
         return this.code;
      }

      @NotNull
      public final HttpErrors.BadStatusCode copy(int code) {
         return new HttpErrors.BadStatusCode(code);
      }

      public static HttpErrors.BadStatusCode copy$default(HttpErrors.BadStatusCode this$0, int code, int mask, Object marker) {
         if ((mask & 1) != 0) {
            code = this$0.code;
         }

         return this$0.copy(code);
      }

      @NotNull
      @Override
      public String toString() {
         return "BadStatusCode(code=" + this.code + ")";
      }

      @Override
      public int hashCode() {
         return Integer.hashCode(this.code);
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof HttpErrors.BadStatusCode otherBadStatusCode) ? false : this.code == otherBadStatusCode.code;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/HttpErrors$NoResponse;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "domain-framework"
      }
   )
   public static final class NoResponse extends ErrorResult {
      @NotNull
      public static final HttpErrors.NoResponse INSTANCE = new HttpErrors.NoResponse();

      private NoResponse() {
      }
   }
}
