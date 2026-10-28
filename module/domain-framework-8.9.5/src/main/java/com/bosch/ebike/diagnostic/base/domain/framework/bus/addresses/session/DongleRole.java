package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import java.net.URI;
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
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole;",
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
public final class DongleRole extends AddressBook {
   @NotNull
   public static final DongleRole INSTANCE = new DongleRole();
   @NotNull
   private static final URI address = uri$init("/DongleRole/");

   private DongleRole() {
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
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002\b\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "CurrentDongleRole",
            "CurrentDongleRoleUnknownReason",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$DataPoints$CurrentDongleRole;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$DataPoints$CurrentDongleRoleUnknownReason;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<PayloadType>
      extends DataPoint<PayloadType>
      permits DongleRole.DataPoints.CurrentDongleRole,
      DongleRole.DataPoints.CurrentDongleRoleUnknownReason {
      @NotNull
      private final URI baseAddress = DongleRole.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$DataPoints$CurrentDongleRole;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
               "()V",
               "domain-framework"
         }
      )
      public static final class CurrentDongleRole extends DongleRole.DataPoints<RoleType> {
         @NotNull
         public static final DongleRole.DataPoints.CurrentDongleRole INSTANCE = new DongleRole.DataPoints.CurrentDongleRole();

         private CurrentDongleRole() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$DataPoints$CurrentDongleRoleUnknownReason;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$DataPoints;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/RoleTypeUnknownReason;",
               "()V",
               "domain-framework"
         }
      )
      public static final class CurrentDongleRoleUnknownReason extends DongleRole.DataPoints<RoleTypeUnknownReason> {
         @NotNull
         public static final DongleRole.DataPoints.CurrentDongleRoleUnknownReason INSTANCE = new DongleRole.DataPoints.CurrentDongleRoleUnknownReason();

         private CurrentDongleRoleUnknownReason() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0001\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0001\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "RequestOemAdminWorkerToggle",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$Methods$RequestOemAdminWorkerToggle;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType> extends Method<ArgType, RetType> permits DongleRole.Methods.RequestOemAdminWorkerToggle {
      @NotNull
      private final URI baseAddress = DongleRole.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$Methods$RequestOemAdminWorkerToggle;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/session/DongleRole$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class RequestOemAdminWorkerToggle extends DongleRole.Methods<Unit, Unit> {
         @NotNull
         public static final DongleRole.Methods.RequestOemAdminWorkerToggle INSTANCE = new DongleRole.Methods.RequestOemAdminWorkerToggle();

         private RequestOemAdminWorkerToggle() {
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
