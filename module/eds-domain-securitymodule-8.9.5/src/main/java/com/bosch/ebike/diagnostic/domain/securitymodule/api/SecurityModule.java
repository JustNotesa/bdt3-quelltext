package com.bosch.ebike.diagnostic.domain.securitymodule.api;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.net.URI;
import java.time.ZonedDateTime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Methods",
         "eds-domain-securitymodule"
   }
)
public final class SecurityModule extends AddressBook {
   @NotNull
   public static final SecurityModule INSTANCE = new SecurityModule();
   @NotNull
   private static final URI address = uri$init("/SecurityModule/*");

   private SecurityModule() {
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
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0003\b\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ExpirationDate",
            "IsSoftwareSecurityModule",
            "SerialNumber",
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints$ExpirationDate;",
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints$IsSoftwareSecurityModule;",
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints$SerialNumber;",
            "eds-domain-securitymodule"
      }
   )
   public abstract static sealed class DataPoints<T>
      extends DataPoint<T>
      permits SecurityModule.DataPoints.ExpirationDate,
      SecurityModule.DataPoints.IsSoftwareSecurityModule,
      SecurityModule.DataPoints.SerialNumber {
      @NotNull
      private final URI baseAddress = SecurityModule.INSTANCE.getAddress();

      private DataPoints() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public DataPoints(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints$ExpirationDate;",
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints;",
               "Ljava/time/ZonedDateTime;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-securitymodule"
         }
      )
      public static final class ExpirationDate extends SecurityModule.DataPoints<ZonedDateTime> {
         @NotNull
         public static final SecurityModule.DataPoints.ExpirationDate INSTANCE = new SecurityModule.DataPoints.ExpirationDate();
         @NotNull
         private static final URI baseAddress;

         private ExpirationDate() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = SecurityModule.INSTANCE.getAddress().resolve("ExpirationDate/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"ExpirationDate/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints$IsSoftwareSecurityModule;",
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints;",
               "",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-securitymodule"
         }
      )
      public static final class IsSoftwareSecurityModule extends SecurityModule.DataPoints<Boolean> {
         @NotNull
         public static final SecurityModule.DataPoints.IsSoftwareSecurityModule INSTANCE = new SecurityModule.DataPoints.IsSoftwareSecurityModule();
         @NotNull
         private static final URI baseAddress;

         private IsSoftwareSecurityModule() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = SecurityModule.INSTANCE.getAddress().resolve("IsSoftwareSecurityModule/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"IsSoftwareSecurityModule/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints$SerialNumber;",
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$DataPoints;",
               "",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-securitymodule"
         }
      )
      public static final class SerialNumber extends SecurityModule.DataPoints<String> {
         @NotNull
         public static final SecurityModule.DataPoints.SerialNumber INSTANCE = new SecurityModule.DataPoints.SerialNumber();
         @NotNull
         private static final URI baseAddress;

         private SerialNumber() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = SecurityModule.INSTANCE.getAddress().resolve("SerialNumber/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"SerialNumber/\")");
            baseAddress = baseAddressRaw;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0002\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetCurrentCertificate",
            "ValidateCertificate",
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$Methods$GetCurrentCertificate;",
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$Methods$ValidateCertificate;",
            "eds-domain-securitymodule"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits SecurityModule.Methods.GetCurrentCertificate,
      SecurityModule.Methods.ValidateCertificate {
      @NotNull
      private final URI baseAddress = SecurityModule.INSTANCE.getAddress();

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
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$Methods$GetCurrentCertificate;",
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$Methods;",
               "",
               "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-securitymodule"
         }
      )
      public static final class GetCurrentCertificate extends SecurityModule.Methods<Unit, Bes3Certificate> {
         @NotNull
         public static final SecurityModule.Methods.GetCurrentCertificate INSTANCE = new SecurityModule.Methods.GetCurrentCertificate();
         @NotNull
         private static final URI baseAddress;

         private GetCurrentCertificate() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = SecurityModule.INSTANCE.getAddress().resolve("GetCurrentCertificate/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetCurrentCertificate/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$Methods$ValidateCertificate;",
               "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModule$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-securitymodule"
         }
      )
      public static final class ValidateCertificate extends SecurityModule.Methods<Unit, ValidationResult> {
         @NotNull
         public static final SecurityModule.Methods.ValidateCertificate INSTANCE = new SecurityModule.Methods.ValidateCertificate();
         @NotNull
         private static final URI baseAddress;

         private ValidateCertificate() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = SecurityModule.INSTANCE.getAddress().resolve("ValidateCertificate/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"ValidateCertificate/\")");
            baseAddress = baseAddressRaw;
         }
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static URI uri$init(String uri) {
      try {
         return new URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
