package com.bosch.ebike.diagnostic.domain.hsm;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier.KnownRoot;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.net.URI;
import java.time.ZonedDateTime;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0004\u0007\b\t\nB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Errors",
         "Events",
         "Methods",
         "eds-domain-hsm"
   }
)
public final class Hsm extends AddressBook {
   @NotNull
   public static final Hsm INSTANCE = new Hsm();
   @NotNull
   private static final URI address;

   static {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         address = new URI("/HSM/*");
      } catch (java.net.URISyntaxException $e) {
         throw Hsm.<RuntimeException>sneakyThrow($e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private Hsm() {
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
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ExpirationDate",
            "Role",
            "SerialNumber",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints$ExpirationDate;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints$Role;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints$SerialNumber;",
            "eds-domain-hsm"
      }
   )
   public abstract static sealed class DataPoints<T>
      extends DataPoint<T>
      permits Hsm.DataPoints.ExpirationDate,
      Hsm.DataPoints.Role,
      Hsm.DataPoints.SerialNumber {
      @NotNull
      private final URI baseAddress = Hsm.INSTANCE.getAddress();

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
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints$ExpirationDate;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints;",
               "Ljava/time/ZonedDateTime;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class ExpirationDate extends Hsm.DataPoints<ZonedDateTime> {
         @NotNull
         public static final Hsm.DataPoints.ExpirationDate INSTANCE = new Hsm.DataPoints.ExpirationDate();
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
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("ExpirationDate/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"ExpirationDate/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints$Role;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class Role extends Hsm.DataPoints<Dongle> {
         @NotNull
         public static final Hsm.DataPoints.Role INSTANCE = new Hsm.DataPoints.Role();
         @NotNull
         private static final URI baseAddress;

         private Role() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("Role/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"Role/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints$SerialNumber;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$DataPoints;",
               "",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class SerialNumber extends Hsm.DataPoints<String> {
         @NotNull
         public static final Hsm.DataPoints.SerialNumber INSTANCE = new Hsm.DataPoints.SerialNumber();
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
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("SerialNumber/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"SerialNumber/\")");
            baseAddress = baseAddressRaw;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "InvalidCertificate",
            "MultipleDongles",
            "NoDongle",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors$InvalidCertificate;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors$MultipleDongles;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors$NoDongle;",
            "eds-domain-hsm"
      }
   )
   public abstract static sealed class Errors extends ErrorResult permits Hsm.Errors.InvalidCertificate, Hsm.Errors.MultipleDongles, Hsm.Errors.NoDongle {
      private Errors() {
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors$InvalidCertificate;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors;",
               "()V",
               "eds-domain-hsm"
         }
      )
      public static final class InvalidCertificate extends Hsm.Errors {
         @NotNull
         public static final Hsm.Errors.InvalidCertificate INSTANCE = new Hsm.Errors.InvalidCertificate();

         private InvalidCertificate() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors$MultipleDongles;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors;",
               "()V",
               "eds-domain-hsm"
         }
      )
      public static final class MultipleDongles extends Hsm.Errors {
         @NotNull
         public static final Hsm.Errors.MultipleDongles INSTANCE = new Hsm.Errors.MultipleDongles();

         private MultipleDongles() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {"Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors$NoDongle;", "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Errors;", "()V", "eds-domain-hsm"}
      )
      public static final class NoDongle extends Hsm.Errors {
         @NotNull
         public static final Hsm.Errors.NoDongle INSTANCE = new Hsm.Errors.NoDongle();

         private NoDongle() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0003\u0004\u0005\u0006B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "ClearDongles",
            "DongleAdded",
            "DongleRemoved",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events$ClearDongles;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events$DongleAdded;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events$DongleRemoved;",
            "eds-domain-hsm"
      }
   )
   public abstract static sealed class Events<T> extends Event<T> permits Hsm.Events.ClearDongles, Hsm.Events.DongleAdded, Hsm.Events.DongleRemoved {
      private Events() {
      }

      public Events(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events$ClearDongles;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events;",
               "",
               "()V",
               "eds-domain-hsm"
         }
      )
      public static final class ClearDongles extends Hsm.Events<Unit> {
         @NotNull
         public static final Hsm.Events.ClearDongles INSTANCE = new Hsm.Events.ClearDongles();

         private ClearDongles() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events$DongleAdded;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
               "()V",
               "eds-domain-hsm"
         }
      )
      public static final class DongleAdded extends Hsm.Events<Dongle> {
         @NotNull
         public static final Hsm.Events.DongleAdded INSTANCE = new Hsm.Events.DongleAdded();

         private DongleAdded() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events$DongleRemoved;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Events;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
               "()V",
               "eds-domain-hsm"
         }
      )
      public static final class DongleRemoved extends Hsm.Events<Dongle> {
         @NotNull
         public static final Hsm.Events.DongleRemoved INSTANCE = new Hsm.Events.DongleRemoved();

         private DongleRemoved() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u000b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u000b\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u00a8\u0006\u001f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetCertificateSerialNumber",
            "GetCurrentDongleCertificate",
            "GetDongleCreationDate",
            "GetDongleExpirationDate",
            "GetDongleOwnerId",
            "GetDonglePermissionList",
            "GetDongleRoot",
            "GetDongleType",
            "GetDongles",
            "GetSerialNumber",
            "ValidateCertificate",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetCertificateSerialNumber;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetCurrentDongleCertificate;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleCreationDate;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleExpirationDate;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleOwnerId;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDonglePermissionList;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleRoot;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleType;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongles;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetSerialNumber;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$ValidateCertificate;",
            "eds-domain-hsm"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits Hsm.Methods.GetCertificateSerialNumber,
      Hsm.Methods.GetCurrentDongleCertificate,
      Hsm.Methods.GetDongleCreationDate,
      Hsm.Methods.GetDongleExpirationDate,
      Hsm.Methods.GetDongleOwnerId,
      Hsm.Methods.GetDonglePermissionList,
      Hsm.Methods.GetDongleRoot,
      Hsm.Methods.GetDongleType,
      Hsm.Methods.GetDongles,
      Hsm.Methods.GetSerialNumber,
      Hsm.Methods.ValidateCertificate {
      @NotNull
      private final URI baseAddress = Hsm.INSTANCE.getAddress();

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
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetCertificateSerialNumber;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetCertificateSerialNumber extends Hsm.Methods<Unit, byte[]> {
         @NotNull
         public static final Hsm.Methods.GetCertificateSerialNumber INSTANCE = new Hsm.Methods.GetCertificateSerialNumber();
         @NotNull
         private static final URI baseAddress;

         private GetCertificateSerialNumber() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("GetCertificateSerialNumber/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetCertificateSerialNumber/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetCurrentDongleCertificate;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetCurrentDongleCertificate extends Hsm.Methods<Unit, Bes3Certificate> {
         @NotNull
         public static final Hsm.Methods.GetCurrentDongleCertificate INSTANCE = new Hsm.Methods.GetCurrentDongleCertificate();
         @NotNull
         private static final URI baseAddress;

         private GetCurrentDongleCertificate() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("GetCurrentDongleCertificate/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetCurrentDongleCertificate/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleCreationDate;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "Ljava/time/ZonedDateTime;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetDongleCreationDate extends Hsm.Methods<Unit, ZonedDateTime> {
         @NotNull
         public static final Hsm.Methods.GetDongleCreationDate INSTANCE = new Hsm.Methods.GetDongleCreationDate();
         @NotNull
         private static final URI baseAddress;

         private GetDongleCreationDate() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("GetDongleCreationDate/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetDongleCreationDate/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleExpirationDate;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "Ljava/time/ZonedDateTime;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetDongleExpirationDate extends Hsm.Methods<Unit, ZonedDateTime> {
         @NotNull
         public static final Hsm.Methods.GetDongleExpirationDate INSTANCE = new Hsm.Methods.GetDongleExpirationDate();
         @NotNull
         private static final URI baseAddress;

         private GetDongleExpirationDate() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("ExpirationDate/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"ExpirationDate/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleOwnerId;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetDongleOwnerId extends Hsm.Methods<Unit, String> {
         @NotNull
         public static final Hsm.Methods.GetDongleOwnerId INSTANCE = new Hsm.Methods.GetDongleOwnerId();
         @NotNull
         private static final URI baseAddress;

         private GetDongleOwnerId() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("GetDongleOwnerId/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetDongleOwnerId/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDonglePermissionList;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetDonglePermissionList extends Hsm.Methods<Unit, byte[]> {
         @NotNull
         public static final Hsm.Methods.GetDonglePermissionList INSTANCE = new Hsm.Methods.GetDonglePermissionList();
         @NotNull
         private static final URI baseAddress;

         private GetDonglePermissionList() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("GetDonglePermissionList/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetDonglePermissionList/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleRoot;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier$KnownRoot;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetDongleRoot extends Hsm.Methods<Unit, KnownRoot> {
         @NotNull
         public static final Hsm.Methods.GetDongleRoot INSTANCE = new Hsm.Methods.GetDongleRoot();
         @NotNull
         private static final URI baseAddress;

         private GetDongleRoot() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("baseAddress/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"baseAddress/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongleType;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetDongleType extends Hsm.Methods<Unit, Dongle> {
         @NotNull
         public static final Hsm.Methods.GetDongleType INSTANCE = new Hsm.Methods.GetDongleType();
         @NotNull
         private static final URI baseAddress;

         private GetDongleType() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("GetDongleType/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetDongleType/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetDongles;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetDongles extends Hsm.Methods<Unit, List<? extends Dongle>> {
         @NotNull
         public static final Hsm.Methods.GetDongles INSTANCE = new Hsm.Methods.GetDongles();
         @NotNull
         private static final URI baseAddress;

         private GetDongles() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("GetDongles/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetDongles/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$GetSerialNumber;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class GetSerialNumber extends Hsm.Methods<Unit, String> {
         @NotNull
         public static final Hsm.Methods.GetSerialNumber INSTANCE = new Hsm.Methods.GetSerialNumber();
         @NotNull
         private static final URI baseAddress;

         private GetSerialNumber() {
            super(null);
         }

         @NotNull
         @Override
         public URI getBaseAddress() {
            return baseAddress;
         }

         static {
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("GetSerialNumber/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"GetSerialNumber/\")");
            baseAddress = baseAddressRaw;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods$ValidateCertificate;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Hsm$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
               "()V",
               "baseAddress",
               "Ljava/net/URI;",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "eds-domain-hsm"
         }
      )
      public static final class ValidateCertificate extends Hsm.Methods<Unit, ValidationResult> {
         @NotNull
         public static final Hsm.Methods.ValidateCertificate INSTANCE = new Hsm.Methods.ValidateCertificate();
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
            URI baseAddressRaw = Hsm.INSTANCE.getAddress().resolve("ValidateCertificate/");
            Intrinsics.checkNotNullExpressionValue(baseAddressRaw, "address.resolve(\"ValidateCertificate/\")");
            baseAddress = baseAddressRaw;
         }
      }
   }
}
