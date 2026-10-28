package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "Methods",
         "domain-framework"
   }
)
public final class UserAddress extends AddressBook {
   @NotNull
   public static final UserAddress INSTANCE = new UserAddress();
   @NotNull
   private static final URI address = uri$init("/Role/");

   private UserAddress() {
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "AvailableRoles",
            "CurrentRole",
            "IsLoggedIn",
            "UserName",
            "WorkerMode",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$AvailableRoles;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$CurrentRole;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$IsLoggedIn;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$UserName;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$WorkerMode;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<PayloadType>
      extends DataPoint<PayloadType>
      permits UserAddress.DataPoints.AvailableRoles,
      UserAddress.DataPoints.CurrentRole,
      UserAddress.DataPoints.IsLoggedIn,
      UserAddress.DataPoints.UserName,
      UserAddress.DataPoints.WorkerMode {
      @NotNull
      private final URI baseAddress = UserAddress.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$AvailableRoles;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints;",
               "",
               "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
               "()V",
               "domain-framework"
         }
      )
      public static final class AvailableRoles extends UserAddress.DataPoints<List<? extends RoleType>> {
         @NotNull
         public static final UserAddress.DataPoints.AvailableRoles INSTANCE = new UserAddress.DataPoints.AvailableRoles();

         private AvailableRoles() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$CurrentRole;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
               "()V",
               "domain-framework"
         }
      )
      public static final class CurrentRole extends UserAddress.DataPoints<RoleType> {
         @NotNull
         public static final UserAddress.DataPoints.CurrentRole INSTANCE = new UserAddress.DataPoints.CurrentRole();

         private CurrentRole() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$IsLoggedIn;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class IsLoggedIn extends UserAddress.DataPoints<Boolean> {
         @NotNull
         public static final UserAddress.DataPoints.IsLoggedIn INSTANCE = new UserAddress.DataPoints.IsLoggedIn();

         private IsLoggedIn() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$UserName;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class UserName extends UserAddress.DataPoints<String> {
         @NotNull
         public static final UserAddress.DataPoints.UserName INSTANCE = new UserAddress.DataPoints.UserName();

         private UserName() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints$WorkerMode;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class WorkerMode extends UserAddress.DataPoints<Boolean> {
         @NotNull
         public static final UserAddress.DataPoints.WorkerMode INSTANCE = new UserAddress.DataPoints.WorkerMode();

         private WorkerMode() {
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "SetWorkerModeForCurrentSessionOnly",
            "SetWorkerModeForNextSessionOnly",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$Methods$SetWorkerModeForCurrentSessionOnly;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$Methods$SetWorkerModeForNextSessionOnly;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits UserAddress.Methods.SetWorkerModeForCurrentSessionOnly,
      UserAddress.Methods.SetWorkerModeForNextSessionOnly {
      @NotNull
      private final URI baseAddress = UserAddress.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$Methods$SetWorkerModeForCurrentSessionOnly;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$Methods;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class SetWorkerModeForCurrentSessionOnly extends UserAddress.Methods<Boolean, Unit> {
         @NotNull
         public static final UserAddress.Methods.SetWorkerModeForCurrentSessionOnly INSTANCE = new UserAddress.Methods.SetWorkerModeForCurrentSessionOnly();

         private SetWorkerModeForCurrentSessionOnly() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$Methods$SetWorkerModeForNextSessionOnly;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/UserAddress$Methods;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class SetWorkerModeForNextSessionOnly extends UserAddress.Methods<Boolean, Unit> {
         @NotNull
         public static final UserAddress.Methods.SetWorkerModeForNextSessionOnly INSTANCE = new UserAddress.Methods.SetWorkerModeForNextSessionOnly();

         private SetWorkerModeForNextSessionOnly() {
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
