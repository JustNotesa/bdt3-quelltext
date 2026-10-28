package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import java.net.URI;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0007\u0007\b\t\n\u000b\f\rB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Errors",
         "LicenseState",
         "Methods",
         "SystemAliasState",
         "UpdateLicenseResult",
         "UpdateSystemAlias",
         "domain-framework"
   }
)
public final class IbdLicense extends AddressBook {
   @NotNull
   public static final IbdLicense INSTANCE = new IbdLicense();
   @NotNull
   private static final URI address = uri$init("/License/");

   private IbdLicense() {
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
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0005\b\t\n\u000b\fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CurrentLicenseState",
            "DeviceName",
            "ExpirationDate",
            "SystemAliasFromCloud",
            "SystemAliasState",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$CurrentLicenseState;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$DeviceName;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$ExpirationDate;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$SystemAliasFromCloud;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$SystemAliasState;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<PayloadType>
      extends DataPoint<PayloadType>
      permits IbdLicense.DataPoints.CurrentLicenseState,
      IbdLicense.DataPoints.DeviceName,
      IbdLicense.DataPoints.ExpirationDate,
      IbdLicense.DataPoints.SystemAliasFromCloud,
      IbdLicense.DataPoints.SystemAliasState {
      @NotNull
      private final URI baseAddress = IbdLicense.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$CurrentLicenseState;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$LicenseState;",
               "()V",
               "domain-framework"
         }
      )
      public static final class CurrentLicenseState extends IbdLicense.DataPoints<IbdLicense.LicenseState> {
         @NotNull
         public static final IbdLicense.DataPoints.CurrentLicenseState INSTANCE = new IbdLicense.DataPoints.CurrentLicenseState();

         private CurrentLicenseState() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$DeviceName;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class DeviceName extends IbdLicense.DataPoints<String> {
         @NotNull
         public static final IbdLicense.DataPoints.DeviceName INSTANCE = new IbdLicense.DataPoints.DeviceName();

         private DeviceName() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$ExpirationDate;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints;",
               "Ljava/time/LocalDate;",
               "()V",
               "domain-framework"
         }
      )
      public static final class ExpirationDate extends IbdLicense.DataPoints<LocalDate> {
         @NotNull
         public static final IbdLicense.DataPoints.ExpirationDate INSTANCE = new IbdLicense.DataPoints.ExpirationDate();

         private ExpirationDate() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$SystemAliasFromCloud;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class SystemAliasFromCloud extends IbdLicense.DataPoints<String> {
         @NotNull
         public static final IbdLicense.DataPoints.SystemAliasFromCloud INSTANCE = new IbdLicense.DataPoints.SystemAliasFromCloud();

         private SystemAliasFromCloud() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints$SystemAliasState;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$SystemAliasState;",
               "()V",
               "domain-framework"
         }
      )
      public static final class SystemAliasState extends IbdLicense.DataPoints<IbdLicense.SystemAliasState> {
         @NotNull
         public static final IbdLicense.DataPoints.SystemAliasState INSTANCE = new IbdLicense.DataPoints.SystemAliasState();

         private SystemAliasState() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "CloudNotLoggedIn",
            "GetSystemAliasFromCloudError",
            "GetSystemAliasFromCloudNoEntryFound",
            "UpdateLicenseError",
            "UpdateSystemAliasError",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$CloudNotLoggedIn;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$GetSystemAliasFromCloudError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$GetSystemAliasFromCloudNoEntryFound;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$UpdateLicenseError;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$UpdateSystemAliasError;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits IbdLicense.Errors.CloudNotLoggedIn,
      IbdLicense.Errors.GetSystemAliasFromCloudError,
      IbdLicense.Errors.GetSystemAliasFromCloudNoEntryFound,
      IbdLicense.Errors.UpdateLicenseError,
      IbdLicense.Errors.UpdateSystemAliasError {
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$CloudNotLoggedIn;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class CloudNotLoggedIn extends IbdLicense.Errors {
         @NotNull
         public static final IbdLicense.Errors.CloudNotLoggedIn INSTANCE = new IbdLicense.Errors.CloudNotLoggedIn();

         private CloudNotLoggedIn() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$GetSystemAliasFromCloudError;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetSystemAliasFromCloudError extends IbdLicense.Errors {
         @NotNull
         public static final IbdLicense.Errors.GetSystemAliasFromCloudError INSTANCE = new IbdLicense.Errors.GetSystemAliasFromCloudError();

         private GetSystemAliasFromCloudError() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$GetSystemAliasFromCloudNoEntryFound;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetSystemAliasFromCloudNoEntryFound extends IbdLicense.Errors {
         @NotNull
         public static final IbdLicense.Errors.GetSystemAliasFromCloudNoEntryFound INSTANCE = new IbdLicense.Errors.GetSystemAliasFromCloudNoEntryFound();

         private GetSystemAliasFromCloudNoEntryFound() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$UpdateLicenseError;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateLicenseError extends IbdLicense.Errors {
         @NotNull
         public static final IbdLicense.Errors.UpdateLicenseError INSTANCE = new IbdLicense.Errors.UpdateLicenseError();

         private UpdateLicenseError() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors$UpdateSystemAliasError;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateSystemAliasError extends IbdLicense.Errors {
         @NotNull
         public static final IbdLicense.Errors.UpdateSystemAliasError INSTANCE = new IbdLicense.Errors.UpdateSystemAliasError();

         private UpdateSystemAliasError() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$LicenseState;",
            "",
            "(Ljava/lang/String;I)V",
            "isLicenseValid",
            "",
            "LICENSE_VALID",
            "LICENSE_INVALID_EXPIRED",
            "LICENSE_INVALID_OTHER",
            "domain-framework"
      }
   )
   public enum LicenseState {
      LICENSE_VALID,
      LICENSE_INVALID_EXPIRED,
      LICENSE_INVALID_OTHER;

      private static final IbdLicense.LicenseState[] $VALUES = $values();

      public final boolean isLicenseValid() {
         return this == LICENSE_VALID;
      }

      private static final IbdLicense.LicenseState[] $values() {
         return new IbdLicense.LicenseState[]{LICENSE_VALID, LICENSE_INVALID_EXPIRED, LICENSE_INVALID_OTHER};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0006\t\n\u000b\f\r\u000eB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0006\u000f\u0010\u0011\u0012\u0013\u0014\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "ClearOfflineLicenseExpiredAndTrigger",
            "DoPeriodicLicenseCheck",
            "GetCurrentCertificate",
            "GetCurrentSystemAliasFromCloud",
            "UpdateLicenseFromCloud",
            "UpdateSystemAlias",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$ClearOfflineLicenseExpiredAndTrigger;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$DoPeriodicLicenseCheck;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$GetCurrentCertificate;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$GetCurrentSystemAliasFromCloud;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$UpdateLicenseFromCloud;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$UpdateSystemAlias;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits IbdLicense.Methods.ClearOfflineLicenseExpiredAndTrigger,
      IbdLicense.Methods.DoPeriodicLicenseCheck,
      IbdLicense.Methods.GetCurrentCertificate,
      IbdLicense.Methods.GetCurrentSystemAliasFromCloud,
      IbdLicense.Methods.UpdateLicenseFromCloud,
      IbdLicense.Methods.UpdateSystemAlias {
      @NotNull
      private final URI baseAddress = IbdLicense.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$ClearOfflineLicenseExpiredAndTrigger;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class ClearOfflineLicenseExpiredAndTrigger extends IbdLicense.Methods<Unit, Unit> {
         @NotNull
         public static final IbdLicense.Methods.ClearOfflineLicenseExpiredAndTrigger INSTANCE = new IbdLicense.Methods.ClearOfflineLicenseExpiredAndTrigger();

         private ClearOfflineLicenseExpiredAndTrigger() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$DoPeriodicLicenseCheck;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class DoPeriodicLicenseCheck extends IbdLicense.Methods<Unit, Unit> {
         @NotNull
         public static final IbdLicense.Methods.DoPeriodicLicenseCheck INSTANCE = new IbdLicense.Methods.DoPeriodicLicenseCheck();

         private DoPeriodicLicenseCheck() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$GetCurrentCertificate;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods;",
               "",
               "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetCurrentCertificate extends IbdLicense.Methods<Unit, Bes3Certificate> {
         @NotNull
         public static final IbdLicense.Methods.GetCurrentCertificate INSTANCE = new IbdLicense.Methods.GetCurrentCertificate();

         private GetCurrentCertificate() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$GetCurrentSystemAliasFromCloud;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetCurrentSystemAliasFromCloud extends IbdLicense.Methods<Unit, String> {
         @NotNull
         public static final IbdLicense.Methods.GetCurrentSystemAliasFromCloud INSTANCE = new IbdLicense.Methods.GetCurrentSystemAliasFromCloud();

         private GetCurrentSystemAliasFromCloud() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$UpdateLicenseFromCloud;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$UpdateLicenseResult;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateLicenseFromCloud extends IbdLicense.Methods<Unit, IbdLicense.UpdateLicenseResult> {
         @NotNull
         public static final IbdLicense.Methods.UpdateLicenseFromCloud INSTANCE = new IbdLicense.Methods.UpdateLicenseFromCloud();

         private UpdateLicenseFromCloud() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods$UpdateSystemAlias;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$UpdateSystemAlias;",
               "()V",
               "domain-framework"
         }
      )
      public static final class UpdateSystemAlias extends IbdLicense.Methods<String, IbdLicense.UpdateSystemAlias> {
         @NotNull
         public static final IbdLicense.Methods.UpdateSystemAlias INSTANCE = new IbdLicense.Methods.UpdateSystemAlias();

         private UpdateSystemAlias() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$SystemAliasState;",
            "",
            "(Ljava/lang/String;I)V",
            "hasBeenChecked",
            "",
            "UNKNOWN",
            "NOT_SET",
            "CONFLICT",
            "CONFIRMED",
            "domain-framework"
      }
   )
   public enum SystemAliasState {
      UNKNOWN,
      NOT_SET,
      CONFLICT,
      CONFIRMED;

      private static final IbdLicense.SystemAliasState[] $VALUES = $values();

      public final boolean hasBeenChecked() {
         return this != UNKNOWN;
      }

      private static final IbdLicense.SystemAliasState[] $values() {
         return new IbdLicense.SystemAliasState[]{UNKNOWN, NOT_SET, CONFLICT, CONFIRMED};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$UpdateLicenseResult;",
            "",
            "(Ljava/lang/String;I)V",
            "UPDATE_SUCCESSFUL",
            "NO_LICENSE_AVAILABLE",
            "domain-framework"
      }
   )
   public enum UpdateLicenseResult {
      UPDATE_SUCCESSFUL,
      NO_LICENSE_AVAILABLE;

      private static final IbdLicense.UpdateLicenseResult[] $VALUES = $values();

      private static final IbdLicense.UpdateLicenseResult[] $values() {
         return new IbdLicense.UpdateLicenseResult[]{UPDATE_SUCCESSFUL, NO_LICENSE_AVAILABLE};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdLicense$UpdateSystemAlias;",
            "",
            "(Ljava/lang/String;I)V",
            "SYSTEM_ALIAS_UPDATED",
            "SYSTEM_ALIAS_CONFLICT",
            "domain-framework"
      }
   )
   public enum UpdateSystemAlias {
      SYSTEM_ALIAS_UPDATED,
      SYSTEM_ALIAS_CONFLICT;

      private static final IbdLicense.UpdateSystemAlias[] $VALUES = $values();

      private static final IbdLicense.UpdateSystemAlias[] $values() {
         return new IbdLicense.UpdateSystemAlias[]{SYSTEM_ALIAS_UPDATED, SYSTEM_ALIAS_CONFLICT};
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
