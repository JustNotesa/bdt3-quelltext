package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.CertificateChainResponse;
import com.bosch.ebike.diagnostic.communication.obc.kms.modelPackage.IssueCertificateResponse;
import java.net.URI;
import kotlin.Metadata;
import kotlin.Pair;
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
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms;",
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
public final class Kms extends AddressBook {
   @NotNull
   public static final Kms INSTANCE = new Kms();
   @NotNull
   private static final URI address = uri$init("/Kms/");

   private Kms() {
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
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "ApiException",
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
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Errors$ApiException;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "msg",
               "",
               "statusCode",
               "",
               "(Ljava/lang/String;Ljava/lang/Integer;)V",
               "getMsg",
               "()Ljava/lang/String;",
               "getStatusCode",
               "()Ljava/lang/Integer;",
               "Ljava/lang/Integer;",
               "component1",
               "component2",
               "copy",
               "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Errors$ApiException;",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "toString",
               "domain-framework"
         }
      )
      public static final class ApiException extends ErrorResult {
         @Nullable
         private final String msg;
         @Nullable
         private final Integer statusCode;

         public ApiException(@Nullable String msg, @Nullable Integer statusCode) {
            this.msg = msg;
            this.statusCode = statusCode;
         }

         @Nullable
         public final String getMsg() {
            return this.msg;
         }

         @Nullable
         public final Integer getStatusCode() {
            return this.statusCode;
         }

         @Nullable
         public final String component1() {
            return this.msg;
         }

         @Nullable
         public final Integer component2() {
            return this.statusCode;
         }

         @NotNull
         public final Kms.Errors.ApiException copy(@Nullable String msg, @Nullable Integer statusCode) {
            return new Kms.Errors.ApiException(msg, statusCode);
         }

         public static Kms.Errors.ApiException copy$default(Kms.Errors.ApiException this$0, String msg, Integer statusCode, int mask, Object marker) {
            if ((mask & 1) != 0) {
               msg = this$0.msg;
            }

            if ((mask & 2) != 0) {
               statusCode = this$0.statusCode;
            }

            return this$0.copy(msg, statusCode);
         }

         @NotNull
         @Override
         public String toString() {
            return "ApiException(msg=" + this.msg + ", statusCode=" + this.statusCode + ")";
         }

         @Override
         public int hashCode() {
            int result = this.msg == null ? 0 : this.msg.hashCode();
            return result * 31 + (this.statusCode == null ? 0 : this.statusCode.hashCode());
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof Kms.Errors.ApiException otherApiException)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.msg, otherApiException.msg) ? false : Intrinsics.areEqual(this.statusCode, otherApiException.statusCode);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0007\t\n\u000b\f\r\u000e\u000fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0007\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "Bes2ChallengeL0",
            "Bes2ChallengeL1",
            "Bes2ChallengeL2",
            "ComputeOwnerId",
            "IssueCertificate",
            "RenewCertificate",
            "UpdateUrls",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$Bes2ChallengeL0;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$Bes2ChallengeL1;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$Bes2ChallengeL2;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$ComputeOwnerId;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$IssueCertificate;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$RenewCertificate;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$UpdateUrls;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits Kms.Methods.Bes2ChallengeL0,
      Kms.Methods.Bes2ChallengeL1,
      Kms.Methods.Bes2ChallengeL2,
      Kms.Methods.ComputeOwnerId,
      Kms.Methods.IssueCertificate,
      Kms.Methods.RenewCertificate,
      Kms.Methods.UpdateUrls {
      @NotNull
      private final URI baseAddress = Kms.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$Bes2ChallengeL0;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2ChallengeArgs;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class Bes2ChallengeL0 extends Kms.Methods<Bes2ChallengeArgs, byte[]> {
         @NotNull
         public static final Kms.Methods.Bes2ChallengeL0 INSTANCE = new Kms.Methods.Bes2ChallengeL0();

         private Bes2ChallengeL0() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$Bes2ChallengeL1;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2ChallengeArgs;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class Bes2ChallengeL1 extends Kms.Methods<Bes2ChallengeArgs, byte[]> {
         @NotNull
         public static final Kms.Methods.Bes2ChallengeL1 INSTANCE = new Kms.Methods.Bes2ChallengeL1();

         private Bes2ChallengeL1() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$Bes2ChallengeL2;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2ChallengeArgs;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class Bes2ChallengeL2 extends Kms.Methods<Bes2ChallengeArgs, byte[]> {
         @NotNull
         public static final Kms.Methods.Bes2ChallengeL2 INSTANCE = new Kms.Methods.Bes2ChallengeL2();

         private Bes2ChallengeL2() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0004\u0012\u00020\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$ComputeOwnerId;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods;",
               "Lkotlin/Pair;",
               "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ComputeOwnerId extends Kms.Methods<Pair<? extends RoleType, ? extends String>, String> {
         @NotNull
         public static final Kms.Methods.ComputeOwnerId INSTANCE = new Kms.Methods.ComputeOwnerId();

         private ComputeOwnerId() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$IssueCertificate;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IssueCertificateParameters;",
               "Lcom/bosch/ebike/diagnostic/communication/obc/kms/modelPackage/IssueCertificateResponse;",
               "()V",
               "domain-framework"
         }
      )
      public static final class IssueCertificate extends Kms.Methods<IssueCertificateParameters, IssueCertificateResponse> {
         @NotNull
         public static final Kms.Methods.IssueCertificate INSTANCE = new Kms.Methods.IssueCertificate();

         private IssueCertificate() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$RenewCertificate;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/RenewCertificateParameters;",
               "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CertificateChainResponse;",
               "()V",
               "domain-framework"
         }
      )
      public static final class RenewCertificate extends Kms.Methods<RenewCertificateParameters, CertificateChainResponse> {
         @NotNull
         public static final Kms.Methods.RenewCertificate INSTANCE = new Kms.Methods.RenewCertificate();

         private RenewCertificate() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods$UpdateUrls;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Kms$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateUrls extends Kms.Methods<UrlFileLookupMode, Unit> {
         @NotNull
         public static final Kms.Methods.UpdateUrls INSTANCE = new Kms.Methods.UpdateUrls();

         private UpdateUrls() {
            super(null);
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
