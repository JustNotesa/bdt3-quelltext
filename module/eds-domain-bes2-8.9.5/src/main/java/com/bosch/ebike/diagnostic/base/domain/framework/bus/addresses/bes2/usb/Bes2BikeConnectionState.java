package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.usb;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import java.net.URI;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bes2/usb/Bes2BikeConnectionState;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "DataPoints",
         "eds-domain-bes2"
   }
)
public final class Bes2BikeConnectionState extends AddressBook {
   @NotNull
   public static final Bes2BikeConnectionState INSTANCE = new Bes2BikeConnectionState();
   @NotNull
   private static final URI address;

   static {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         address = new URI("/BikeConnectionStateChange/");
      } catch (java.net.URISyntaxException $e) {
         throw Bes2BikeConnectionState.<RuntimeException>sneakyThrow($e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private Bes2BikeConnectionState() {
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bes2/usb/Bes2BikeConnectionState$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "Bes2Bike",
            "Bes2Pid",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bes2/usb/Bes2BikeConnectionState$DataPoints$Bes2Bike;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bes2/usb/Bes2BikeConnectionState$DataPoints$Bes2Pid;",
            "eds-domain-bes2"
      }
   )
   public abstract static sealed class DataPoints<T>
      extends DataPoint<T>
      permits Bes2BikeConnectionState.DataPoints.Bes2Bike,
      Bes2BikeConnectionState.DataPoints.Bes2Pid {
      @NotNull
      private final URI baseAddress = Bes2BikeConnectionState.INSTANCE.getAddress();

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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bes2/usb/Bes2BikeConnectionState$DataPoints$Bes2Bike;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bes2/usb/Bes2BikeConnectionState$DataPoints;",
               "",
               "()V",
               "eds-domain-bes2"
         }
      )
      public static final class Bes2Bike extends Bes2BikeConnectionState.DataPoints<Boolean> {
         @NotNull
         public static final Bes2BikeConnectionState.DataPoints.Bes2Bike INSTANCE = new Bes2BikeConnectionState.DataPoints.Bes2Bike();

         private Bes2Bike() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bes2/usb/Bes2BikeConnectionState$DataPoints$Bes2Pid;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bes2/usb/Bes2BikeConnectionState$DataPoints;",
               "",
               "()V",
               "eds-domain-bes2"
         }
      )
      public static final class Bes2Pid extends Bes2BikeConnectionState.DataPoints<Short> {
         @NotNull
         public static final Bes2BikeConnectionState.DataPoints.Bes2Pid INSTANCE = new Bes2BikeConnectionState.DataPoints.Bes2Pid();

         private Bes2Pid() {
            super(null);
         }
      }
   }
}
