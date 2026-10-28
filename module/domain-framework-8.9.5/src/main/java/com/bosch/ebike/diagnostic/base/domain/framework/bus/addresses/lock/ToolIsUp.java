package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.lock;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Method;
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
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp;",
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
public final class ToolIsUp extends AddressBook {
   @NotNull
   public static final ToolIsUp INSTANCE = new ToolIsUp();
   @NotNull
   private static final URI address = uri$init("/ToolIsUp/");

   private ToolIsUp() {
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
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp$DataPoints;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "WasLastToolTerminationCrash",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp$DataPoints$WasLastToolTerminationCrash;",
            "domain-framework"
      }
   )
   public abstract static sealed class DataPoints<PayloadType> extends DataPoint<PayloadType> permits ToolIsUp.DataPoints.WasLastToolTerminationCrash {
      @NotNull
      private final URI baseAddress = ToolIsUp.INSTANCE.getAddress();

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
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp$DataPoints$WasLastToolTerminationCrash;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp$DataPoints;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class WasLastToolTerminationCrash extends ToolIsUp.DataPoints<Boolean> {
         @NotNull
         public static final ToolIsUp.DataPoints.WasLastToolTerminationCrash INSTANCE = new ToolIsUp.DataPoints.WasLastToolTerminationCrash();

         private WasLastToolTerminationCrash() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0001\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp$Methods;",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "OnApplicationStart",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp$Methods$OnApplicationStart;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods extends Method<Unit, Unit> permits ToolIsUp.Methods.OnApplicationStart {
      @NotNull
      private final URI baseAddress = ToolIsUp.INSTANCE.getAddress();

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
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp$Methods$OnApplicationStart;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/lock/ToolIsUp$Methods;",
               "()V",
               "domain-framework"
         }
      )
      public static final class OnApplicationStart extends ToolIsUp.Methods {
         @NotNull
         public static final ToolIsUp.Methods.OnApplicationStart INSTANCE = new ToolIsUp.Methods.OnApplicationStart();

         private OnApplicationStart() {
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
