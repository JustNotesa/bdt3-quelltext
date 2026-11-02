package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.crm;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.function.ThrowingConsumer;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.net.URI;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0005\u0007\b\t\n\u000bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "CaseParameters",
         "Errors",
         "Methods",
         "SearchParameters",
         "UpdateCaseSpParameters",
         "domain-framework"
   }
)
public final class ServiceCaseServiceAddress extends AddressBook {
   @NotNull
   public static final ServiceCaseServiceAddress INSTANCE = new ServiceCaseServiceAddress();
   @NotNull
   private static final URI address = uri$init("/CrmService/");

   private ServiceCaseServiceAddress() {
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
      d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u00c6\u0003J\u0017\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003JU\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u001d",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$CaseParameters;",
            "",
            "dealerReportJson",
            "",
            "bctBbpData",
            "",
            "metaData",
            "browseTo",
            "Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "Ljava/net/URI;",
            "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;)V",
            "getBctBbpData",
            "()Ljava/util/Map;",
            "getBrowseTo",
            "()Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "getDealerReportJson",
            "()Ljava/lang/String;",
            "getMetaData",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "domain-framework"
      }
   )
   public static final class CaseParameters {
      @Nullable
      private final String dealerReportJson;
      @Nullable
      private final Map<String, Object> bctBbpData;
      @Nullable
      private final Map<String, Object> metaData;
      @NotNull
      private final ThrowingConsumer<URI> browseTo;

      public CaseParameters(
         @Nullable String dealerReportJson,
         @Nullable Map<String, ? extends Object> bctBbpData,
         @Nullable Map<String, ? extends Object> metaData,
         @NotNull ThrowingConsumer<URI> browseTo
      ) {
         super();
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         this.dealerReportJson = dealerReportJson;
         this.bctBbpData = (Map)bctBbpData;
         this.metaData = (Map)metaData;
         this.browseTo = browseTo;
      }

      @Nullable
      public final String getDealerReportJson() {
         return this.dealerReportJson;
      }

      @Nullable
      public final Map<String, Object> getBctBbpData() {
         return this.bctBbpData;
      }

      @Nullable
      public final Map<String, Object> getMetaData() {
         return this.metaData;
      }

      @NotNull
      public final ThrowingConsumer<URI> getBrowseTo() {
         return this.browseTo;
      }

      @Nullable
      public final String component1() {
         return this.dealerReportJson;
      }

      @Nullable
      public final Map<String, Object> component2() {
         return this.bctBbpData;
      }

      @Nullable
      public final Map<String, Object> component3() {
         return this.metaData;
      }

      @NotNull
      public final ThrowingConsumer<URI> component4() {
         return this.browseTo;
      }

      @NotNull
      public final ServiceCaseServiceAddress.CaseParameters copy(
         @Nullable String dealerReportJson,
         @Nullable Map<String, ? extends Object> bctBbpData,
         @Nullable Map<String, ? extends Object> metaData,
         @NotNull ThrowingConsumer<URI> browseTo
      ) {
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         return new ServiceCaseServiceAddress.CaseParameters(dealerReportJson, bctBbpData, metaData, browseTo);
      }

      public static ServiceCaseServiceAddress.CaseParameters copy$default(
         ServiceCaseServiceAddress.CaseParameters original, String dealerReportJson, Map bctBbpData, Map metaData, ThrowingConsumer browseTo, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            dealerReportJson = original.dealerReportJson;
         }

         if ((mask & 2) != 0) {
            bctBbpData = original.bctBbpData;
         }

         if ((mask & 4) != 0) {
            metaData = original.metaData;
         }

         if ((mask & 8) != 0) {
            browseTo = original.browseTo;
         }

         return original.copy(dealerReportJson, bctBbpData, metaData, browseTo);
      }

      @NotNull
      @Override
      public String toString() {
         return "CaseParameters(dealerReportJson="
            + this.dealerReportJson
            + ", bctBbpData="
            + this.bctBbpData
            + ", metaData="
            + this.metaData
            + ", browseTo="
            + this.browseTo
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.dealerReportJson == null ? 0 : this.dealerReportJson.hashCode();
         result = result * 31 + (this.bctBbpData == null ? 0 : this.bctBbpData.hashCode());
         result = result * 31 + (this.metaData == null ? 0 : this.metaData.hashCode());
         return result * 31 + this.browseTo.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ServiceCaseServiceAddress.CaseParameters caseParameters)) {
            return false;
         } else if (!Intrinsics.areEqual(this.dealerReportJson, caseParameters.dealerReportJson)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bctBbpData, caseParameters.bctBbpData)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.metaData, caseParameters.metaData) ? false : Intrinsics.areEqual(this.browseTo, caseParameters.browseTo);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "HttpError",
            "InvalidCaseId",
            "domain-framework"
      }
   )
   public abstract static class Errors extends ErrorResult {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Errors$HttpError;",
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
      public static final class HttpError extends ErrorResult {
         @NotNull
         private final String msg;

         public HttpError(@NotNull String msg) {
            super();
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
         }

         @NotNull
         public final String getMsg() {
            return this.msg;
         }

         @NotNull
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final ServiceCaseServiceAddress.Errors.HttpError copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ServiceCaseServiceAddress.Errors.HttpError(msg);
         }

         public static ServiceCaseServiceAddress.Errors.HttpError copy$default(
            ServiceCaseServiceAddress.Errors.HttpError original, String msg, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               msg = original.msg;
            }

            return original.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "HttpError(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceCaseServiceAddress.Errors.HttpError httpError) ? false : Intrinsics.areEqual(this.msg, httpError.msg);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Errors$InvalidCaseId;",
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
      public static final class InvalidCaseId extends ErrorResult {
         @NotNull
         private final String msg;

         public InvalidCaseId(@NotNull String msg) {
            super();
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
         }

         @NotNull
         public final String getMsg() {
            return this.msg;
         }

         @NotNull
         public final String component1() {
            return this.msg;
         }

         @NotNull
         public final ServiceCaseServiceAddress.Errors.InvalidCaseId copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ServiceCaseServiceAddress.Errors.InvalidCaseId(msg);
         }

         public static ServiceCaseServiceAddress.Errors.InvalidCaseId copy$default(
            ServiceCaseServiceAddress.Errors.InvalidCaseId original, String msg, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               msg = original.msg;
            }

            return original.copy(msg);
         }

         @NotNull
         @Override
         public String toString() {
            return "InvalidCaseId(msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            return this.msg.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof ServiceCaseServiceAddress.Errors.InvalidCaseId invalidCaseId) ? false : Intrinsics.areEqual(this.msg, invalidCaseId.msg);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0004\t\n\u000b\fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CaseExists",
            "CreateCase",
            "UpdateCase",
            "UpdateCaseServicePartner",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods$CaseExists;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods$CreateCase;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods$UpdateCase;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods$UpdateCaseServicePartner;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits ServiceCaseServiceAddress.Methods.CaseExists,
      ServiceCaseServiceAddress.Methods.CreateCase,
      ServiceCaseServiceAddress.Methods.UpdateCase,
      ServiceCaseServiceAddress.Methods.UpdateCaseServicePartner {
      @NotNull
      private final URI baseAddress = ServiceCaseServiceAddress.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods$CaseExists;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class CaseExists extends ServiceCaseServiceAddress.Methods<String, String> {
         @NotNull
         public static final ServiceCaseServiceAddress.Methods.CaseExists INSTANCE = new ServiceCaseServiceAddress.Methods.CaseExists();

         private CaseExists() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods$CreateCase;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$CaseParameters;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
               "Ljava/net/URI;",
               "()V",
               "domain-framework"
         }
      )
      public static final class CreateCase
         extends ServiceCaseServiceAddress.Methods<ServiceCaseServiceAddress.CaseParameters, Pair<? extends SubscribableProgress, ? extends URI>> {
         @NotNull
         public static final ServiceCaseServiceAddress.Methods.CreateCase INSTANCE = new ServiceCaseServiceAddress.Methods.CreateCase();

         private CreateCase() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods$UpdateCase;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$CaseParameters;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
               "Ljava/net/URI;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateCase
         extends ServiceCaseServiceAddress.Methods<ServiceCaseServiceAddress.CaseParameters, Pair<? extends SubscribableProgress, ? extends URI>> {
         @NotNull
         public static final ServiceCaseServiceAddress.Methods.UpdateCase INSTANCE = new ServiceCaseServiceAddress.Methods.UpdateCase();

         private UpdateCase() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods$UpdateCaseServicePartner;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$UpdateCaseSpParameters;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
               "Ljava/net/URI;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateCaseServicePartner
         extends ServiceCaseServiceAddress.Methods<ServiceCaseServiceAddress.UpdateCaseSpParameters, Pair<? extends SubscribableProgress, ? extends URI>> {
         @NotNull
         public static final ServiceCaseServiceAddress.Methods.UpdateCaseServicePartner INSTANCE = new ServiceCaseServiceAddress.Methods.UpdateCaseServicePartner();

         private UpdateCaseServicePartner() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$SearchParameters;",
            "",
            "searchString",
            "",
            "browseTo",
            "Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "Ljava/net/URI;",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;)V",
            "getBrowseTo",
            "()Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "getSearchString",
            "()Ljava/lang/String;",
            "component1",
            "component2",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "domain-framework"
      }
   )
   public static final class SearchParameters {
      @Nullable
      private final String searchString;
      @NotNull
      private final ThrowingConsumer<URI> browseTo;

      public SearchParameters(@Nullable String searchString, @NotNull ThrowingConsumer<URI> browseTo) {
         super();
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         this.searchString = searchString;
         this.browseTo = browseTo;
      }

      @Nullable
      public final String getSearchString() {
         return this.searchString;
      }

      @NotNull
      public final ThrowingConsumer<URI> getBrowseTo() {
         return this.browseTo;
      }

      @Nullable
      public final String component1() {
         return this.searchString;
      }

      @NotNull
      public final ThrowingConsumer<URI> component2() {
         return this.browseTo;
      }

      @NotNull
      public final ServiceCaseServiceAddress.SearchParameters copy(@Nullable String searchString, @NotNull ThrowingConsumer<URI> browseTo) {
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         return new ServiceCaseServiceAddress.SearchParameters(searchString, browseTo);
      }

      public static ServiceCaseServiceAddress.SearchParameters copy$default(
         ServiceCaseServiceAddress.SearchParameters original, String searchString, ThrowingConsumer browseTo, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            searchString = original.searchString;
         }

         if ((mask & 2) != 0) {
            browseTo = original.browseTo;
         }

         return original.copy(searchString, browseTo);
      }

      @NotNull
      @Override
      public String toString() {
         return "SearchParameters(searchString=" + this.searchString + ", browseTo=" + this.browseTo + ")";
      }

      @Override
      public int hashCode() {
         int result = this.searchString == null ? 0 : this.searchString.hashCode();
         return result * 31 + this.browseTo.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ServiceCaseServiceAddress.SearchParameters searchParameters)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.searchString, searchParameters.searchString) ? false : Intrinsics.areEqual(this.browseTo, searchParameters.browseTo);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0017\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006H\u00c6\u0003J\u0017\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J_\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006 ",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/crm/ServiceCaseServiceAddress$UpdateCaseSpParameters;",
            "",
            "id",
            "",
            "dealerReportJson",
            "bctBbpData",
            "",
            "metaData",
            "browseTo",
            "Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "Ljava/net/URI;",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;)V",
            "getBctBbpData",
            "()Ljava/util/Map;",
            "getBrowseTo",
            "()Lcom/bosch/ebike/diagnostic/common/common/concurrent/function/ThrowingConsumer;",
            "getDealerReportJson",
            "()Ljava/lang/String;",
            "getId",
            "getMetaData",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "domain-framework"
      }
   )
   public static final class UpdateCaseSpParameters {
      @NotNull
      private final String id;
      @Nullable
      private final String dealerReportJson;
      @Nullable
      private final Map<String, Object> bctBbpData;
      @Nullable
      private final Map<String, Object> metaData;
      @NotNull
      private final ThrowingConsumer<URI> browseTo;

      public UpdateCaseSpParameters(
         @NotNull String id,
         @Nullable String dealerReportJson,
         @Nullable Map<String, ? extends Object> bctBbpData,
         @Nullable Map<String, ? extends Object> metaData,
         @NotNull ThrowingConsumer<URI> browseTo
      ) {
         super();
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         this.id = id;
         this.dealerReportJson = dealerReportJson;
         this.bctBbpData = (Map)bctBbpData;
         this.metaData = (Map)metaData;
         this.browseTo = browseTo;
      }

      @NotNull
      public final String getId() {
         return this.id;
      }

      @Nullable
      public final String getDealerReportJson() {
         return this.dealerReportJson;
      }

      @Nullable
      public final Map<String, Object> getBctBbpData() {
         return this.bctBbpData;
      }

      @Nullable
      public final Map<String, Object> getMetaData() {
         return this.metaData;
      }

      @NotNull
      public final ThrowingConsumer<URI> getBrowseTo() {
         return this.browseTo;
      }

      @NotNull
      public final String component1() {
         return this.id;
      }

      @Nullable
      public final String component2() {
         return this.dealerReportJson;
      }

      @Nullable
      public final Map<String, Object> component3() {
         return this.bctBbpData;
      }

      @Nullable
      public final Map<String, Object> component4() {
         return this.metaData;
      }

      @NotNull
      public final ThrowingConsumer<URI> component5() {
         return this.browseTo;
      }

      @NotNull
      public final ServiceCaseServiceAddress.UpdateCaseSpParameters copy(
         @NotNull String id,
         @Nullable String dealerReportJson,
         @Nullable Map<String, ? extends Object> bctBbpData,
         @Nullable Map<String, ? extends Object> metaData,
         @NotNull ThrowingConsumer<URI> browseTo
      ) {
         Intrinsics.checkNotNullParameter(id, "id");
         Intrinsics.checkNotNullParameter(browseTo, "browseTo");
         return new ServiceCaseServiceAddress.UpdateCaseSpParameters(id, dealerReportJson, bctBbpData, metaData, browseTo);
      }

      public static ServiceCaseServiceAddress.UpdateCaseSpParameters copy$default(
         ServiceCaseServiceAddress.UpdateCaseSpParameters original, String id, String dealerReportJson, Map bctBbpData, Map metaData, ThrowingConsumer browseTo, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            id = original.id;
         }

         if ((mask & 2) != 0) {
            dealerReportJson = original.dealerReportJson;
         }

         if ((mask & 4) != 0) {
            bctBbpData = original.bctBbpData;
         }

         if ((mask & 8) != 0) {
            metaData = original.metaData;
         }

         if ((mask & 16) != 0) {
            browseTo = original.browseTo;
         }

         return original.copy(id, dealerReportJson, bctBbpData, metaData, browseTo);
      }

      @NotNull
      @Override
      public String toString() {
         return "UpdateCaseSpParameters(id="
            + this.id
            + ", dealerReportJson="
            + this.dealerReportJson
            + ", bctBbpData="
            + this.bctBbpData
            + ", metaData="
            + this.metaData
            + ", browseTo="
            + this.browseTo
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.id.hashCode();
         result = result * 31 + (this.dealerReportJson == null ? 0 : this.dealerReportJson.hashCode());
         result = result * 31 + (this.bctBbpData == null ? 0 : this.bctBbpData.hashCode());
         result = result * 31 + (this.metaData == null ? 0 : this.metaData.hashCode());
         return result * 31 + this.browseTo.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ServiceCaseServiceAddress.UpdateCaseSpParameters updateCaseSpParameters)) {
            return false;
         } else if (!Intrinsics.areEqual(this.id, updateCaseSpParameters.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.dealerReportJson, updateCaseSpParameters.dealerReportJson)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bctBbpData, updateCaseSpParameters.bctBbpData)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.metaData, updateCaseSpParameters.metaData) ? false : Intrinsics.areEqual(this.browseTo, updateCaseSpParameters.browseTo);
         }
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
