package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BikeInformation;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.InstallationReportRequest;
import java.net.URI;
import java.util.Set;
import kotlin.Metadata;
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
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "Errors",
         "Methods",
         "eds-domain-obc"
   }
)
public final class IbdUpdateFacade extends AddressBook {
   @NotNull
   public static final IbdUpdateFacade INSTANCE = new IbdUpdateFacade();
   @NotNull
   private static final URI address;

   static {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         address = new URI("/IbdUpdateFacade/");
      } catch (java.net.URISyntaxException $e) {
         throw IbdUpdateFacade.<RuntimeException>sneakyThrow($e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private IbdUpdateFacade() {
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
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Errors;",
            "",
            "()V",
            "DownloadError",
            "HttpError",
            "eds-domain-obc"
      }
   )
   public abstract static class Errors {
      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0002\u0010\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u0015\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u00c6\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Errors$DownloadError;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "error",
               "(Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;)V",
               "getError",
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
               "eds-domain-obc"
         }
      )
      public static final class DownloadError extends ErrorResult {
         @Nullable
         private final ErrorResult error;

         public DownloadError(@Nullable ErrorResult error) {
            this.error = error;
         }

         @Nullable
         public final ErrorResult getError() {
            return this.error;
         }

         @Nullable
         public final ErrorResult component1() {
            return this.error;
         }

         @NotNull
         public final IbdUpdateFacade.Errors.DownloadError copy(@Nullable ErrorResult error) {
            return new IbdUpdateFacade.Errors.DownloadError(error);
         }

         public static IbdUpdateFacade.Errors.DownloadError copy$default(IbdUpdateFacade.Errors.DownloadError var0, ErrorResult var1, int var2, Object var3) {
            if ((var2 & 1) != 0) {
               var1 = var0.error;
            }

            return var0.copy(var1);
         }

         @NotNull
         @Override
         public String toString() {
            return "DownloadError(error=" + this.error + ")";
         }

         @Override
         public int hashCode() {
            return this.error == null ? 0 : this.error.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof IbdUpdateFacade.Errors.DownloadError var2) ? false : Intrinsics.areEqual(this.error, var2.error);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Errors$HttpError;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "code",
               "",
               "msg",
               "",
               "(ILjava/lang/String;)V",
               "getCode",
               "()I",
               "getMsg",
               "()Ljava/lang/String;",
               "component1",
               "component2",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "toString",
               "eds-domain-obc"
         }
      )
      public static final class HttpError extends ErrorResult {
         private final int code;
         @Nullable
         private final String msg;

         public HttpError(int code, @Nullable String msg) {
            this.code = code;
            this.msg = msg;
         }

         public final int getCode() {
            return this.code;
         }

         @Nullable
         public final String getMsg() {
            return this.msg;
         }

         public final int component1() {
            return this.code;
         }

         @Nullable
         public final String component2() {
            return this.msg;
         }

         @NotNull
         public final IbdUpdateFacade.Errors.HttpError copy(int code, @Nullable String msg) {
            return new IbdUpdateFacade.Errors.HttpError(code, msg);
         }

         public static IbdUpdateFacade.Errors.HttpError copy$default(IbdUpdateFacade.Errors.HttpError var0, int var1, String var2, int var3, Object var4) {
            if ((var3 & 1) != 0) {
               var1 = var0.code;
            }

            if ((var3 & 2) != 0) {
               var2 = var0.msg;
            }

            return var0.copy(var1, var2);
         }

         @NotNull
         @Override
         public String toString() {
            return "HttpError(code=" + this.code + ", msg=" + this.msg + ")";
         }

         @Override
         public int hashCode() {
            int result = Integer.hashCode(this.code);
            return result * 31 + (this.msg == null ? 0 : this.msg.hashCode());
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof IbdUpdateFacade.Errors.HttpError var2)) {
               return false;
            } else {
               return this.code != var2.code ? false : Intrinsics.areEqual(this.msg, var2.msg);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0002\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Methods;",
            "ArgType",
            "ResultType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetAvailableReleaseSets",
            "ReportInstallationResult",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Methods$GetAvailableReleaseSets;",
            "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Methods$ReportInstallationResult;",
            "eds-domain-obc"
      }
   )
   public abstract static sealed class Methods<ArgType, ResultType>
      extends Method<ArgType, ResultType>
      permits IbdUpdateFacade.Methods.GetAvailableReleaseSets,
      IbdUpdateFacade.Methods.ReportInstallationResult {
      @NotNull
      private final URI baseAddress = IbdUpdateFacade.INSTANCE.getAddress();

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
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Methods$GetAvailableReleaseSets;",
               "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BikeInformation;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSetBes3;",
               "()V",
               "eds-domain-obc"
         }
      )
      public static final class GetAvailableReleaseSets extends IbdUpdateFacade.Methods<BikeInformation, Set<? extends IbdUpdateReleaseSetBes3>> {
         @NotNull
         public static final IbdUpdateFacade.Methods.GetAvailableReleaseSets INSTANCE = new IbdUpdateFacade.Methods.GetAvailableReleaseSets();

         private GetAvailableReleaseSets() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Methods$ReportInstallationResult;",
               "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/IbdUpdateFacade$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes3InstallationResultStatus;",
               "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/InstallationReportRequest;",
               "()V",
               "eds-domain-obc"
         }
      )
      public static final class ReportInstallationResult extends IbdUpdateFacade.Methods<Bes3InstallationResultStatus, InstallationReportRequest> {
         @NotNull
         public static final IbdUpdateFacade.Methods.ReportInstallationResult INSTANCE = new IbdUpdateFacade.Methods.ReportInstallationResult();

         private ReportInstallationResult() {
            super(null);
         }
      }
   }
}
