package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import java.net.URI;
import java.time.OffsetDateTime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "Errors",
         "Methods",
         "domain-framework"
   }
)
public final class System extends AddressBook {
   @NotNull
   public static final System INSTANCE = new System();
   @NotNull
   private static final URI address = address$init();

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException ungeprüft weiter (sneakyThrow)
   private static URI address$init() {
      try {
         return new URI("/System/");
      } catch (java.net.URISyntaxException e) {
         throw System.<RuntimeException>sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private System() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0003\u0004\u0005\u0006\u0007\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0004\t\n\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "ApiException",
            "ClientError",
            "InternalDateTimeException",
            "ParseDateException",
            "ServerError",
            "TimeoutOrIOProblem",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$ClientError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$ParseDateException;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$ServerError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$TimeoutOrIOProblem;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits System.Errors.ClientError,
      System.Errors.ParseDateException,
      System.Errors.ServerError,
      System.Errors.TimeoutOrIOProblem {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$ApiException;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "msg",
               "",
               "(Ljava/lang/String;)V",
               "getMsg",
               "()Ljava/lang/String;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class ApiException extends ErrorResult {
         @Nullable
         private final String msg;

         public ApiException(@Nullable String msg) {
            this.msg = msg;
         }

         @Nullable
         public final String getMsg() {
            return this.msg;
         }

         @Nullable
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final System.Errors.ApiException copy(@Nullable String msg) {
            return new System.Errors.ApiException(msg);
         }

         public static System.Errors.ApiException copy$default(System.Errors.ApiException this$0, String msg, int mask, Object marker) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            return this$0.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "ApiException(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg == null ? 0 : this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof System.Errors.ApiException otherApiException) ? false : Intrinsics.areEqual(this.msg, otherApiException.msg);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$ClientError;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ClientError extends System.Errors {
         @NotNull
         public static final System.Errors.ClientError INSTANCE = new System.Errors.ClientError();

         private ClientError() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$InternalDateTimeException;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "msg",
               "",
               "(Ljava/lang/String;)V",
               "getMsg",
               "()Ljava/lang/String;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "domain-framework"
         }
      )
      public static final class InternalDateTimeException extends ErrorResult {
         @Nullable
         private final String msg;

         public InternalDateTimeException(@Nullable String msg) {
            this.msg = msg;
         }

         @Nullable
         public final String getMsg() {
            return this.msg;
         }

         @Nullable
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final System.Errors.InternalDateTimeException copy(@Nullable String msg) {
            return new System.Errors.InternalDateTimeException(msg);
         }

         public static System.Errors.InternalDateTimeException copy$default(System.Errors.InternalDateTimeException this$0, String msg, int mask, Object marker) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            return this$0.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "InternalDateTimeException(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg == null ? 0 : this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof System.Errors.InternalDateTimeException otherInternalDateTimeException) ? false : Intrinsics.areEqual(this.msg, otherInternalDateTimeException.msg);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$ParseDateException;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ParseDateException extends System.Errors {
         @NotNull
         public static final System.Errors.ParseDateException INSTANCE = new System.Errors.ParseDateException();

         private ParseDateException() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$ServerError;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ServerError extends System.Errors {
         @NotNull
         public static final System.Errors.ServerError INSTANCE = new System.Errors.ServerError();

         private ServerError() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors$TimeoutOrIOProblem;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class TimeoutOrIOProblem extends System.Errors {
         @NotNull
         public static final System.Errors.TimeoutOrIOProblem INSTANCE = new System.Errors.TimeoutOrIOProblem();

         private TimeoutOrIOProblem() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0002\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetObcStatus",
            "ReadCloudDateTime",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Methods$GetObcStatus;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Methods$ReadCloudDateTime;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits System.Methods.GetObcStatus,
      System.Methods.ReadCloudDateTime {
      @NotNull
      private final URI baseAddress = System.INSTANCE.getAddress();

      private Methods() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public Methods(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Methods$GetObcStatus;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/ObcStatus;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetObcStatus extends System.Methods<Unit, ObcStatus> {
         @NotNull
         public static final System.Methods.GetObcStatus INSTANCE = new System.Methods.GetObcStatus();

         private GetObcStatus() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Methods$ReadCloudDateTime;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/System$Methods;",
               "",
               "Ljava/time/OffsetDateTime;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ReadCloudDateTime extends System.Methods<Unit, OffsetDateTime> {
         @NotNull
         public static final System.Methods.ReadCloudDateTime INSTANCE = new System.Methods.ReadCloudDateTime();

         private ReadCloudDateTime() {
            super(null);
         }
      }
   }
}
