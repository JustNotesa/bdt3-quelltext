package com.bosch.ebike.diagnostic.communication.bike3.usb.api;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import java.net.URI;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u0007\b\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "BrcUsbEventType",
         "DataPoints",
         "Events",
         "eds-communication-bike3"
   }
)
public final class Brc extends AddressBook {
   @NotNull
   public static final Brc INSTANCE = new Brc();
   @NotNull
   private static final URI address;

   static {
      // Kotlin: geprüfte Ausnahme unverändert weiterwerfen (wie im Bytecode)
      try {
         address = new URI("/BRC3/");
      } catch (java.net.URISyntaxException $e) {
         throw Brc.<RuntimeException>sneakyThrow($e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private Brc() {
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
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$BrcUsbEventType;",
            "",
            "isConnected",
            "",
            "(Ljava/lang/String;IZ)V",
            "()Z",
            "APPLICATION",
            "BOOTLOADER",
            "DISCONNECTED",
            "eds-communication-bike3"
      }
   )
   public enum BrcUsbEventType {
      APPLICATION(true),
      BOOTLOADER(true),
      DISCONNECTED(false);

      private final boolean isConnected;
      private static final Brc.BrcUsbEventType[] $VALUES = $values();

      BrcUsbEventType(boolean isConnected) {
         this.isConnected = isConnected;
      }

      public final boolean isConnected() {
         return this.isConnected;
      }

      private static final Brc.BrcUsbEventType[] $values() {
         return new Brc.BrcUsbEventType[]{APPLICATION, BOOTLOADER, DISCONNECTED};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0004\b\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\f\r\u000e\u000f\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "BrcBootloaders",
            "BrcCount",
            "BrcCountApplication",
            "BrcCountBootloader",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints$BrcBootloaders;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints$BrcCount;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints$BrcCountApplication;",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints$BrcCountBootloader;",
            "eds-communication-bike3"
      }
   )
   public abstract static sealed class DataPoints<T>
      extends DataPoint<T>
      permits Brc.DataPoints.BrcBootloaders,
      Brc.DataPoints.BrcCount,
      Brc.DataPoints.BrcCountApplication,
      Brc.DataPoints.BrcCountBootloader {
      @NotNull
      private final URI baseAddress = Brc.INSTANCE.getAddress();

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
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints$BrcBootloaders;",
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints;",
               "",
               "",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class BrcBootloaders extends Brc.DataPoints<List<? extends Integer>> {
         @NotNull
         public static final Brc.DataPoints.BrcBootloaders INSTANCE = new Brc.DataPoints.BrcBootloaders();

         private BrcBootloaders() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints$BrcCount;",
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints;",
               "",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class BrcCount extends Brc.DataPoints<Integer> {
         @NotNull
         public static final Brc.DataPoints.BrcCount INSTANCE = new Brc.DataPoints.BrcCount();

         private BrcCount() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints$BrcCountApplication;",
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints;",
               "",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class BrcCountApplication extends Brc.DataPoints<Integer> {
         @NotNull
         public static final Brc.DataPoints.BrcCountApplication INSTANCE = new Brc.DataPoints.BrcCountApplication();

         private BrcCountApplication() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints$BrcCountBootloader;",
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$DataPoints;",
               "",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class BrcCountBootloader extends Brc.DataPoints<Integer> {
         @NotNull
         public static final Brc.DataPoints.BrcCountBootloader INSTANCE = new Brc.DataPoints.BrcCountBootloader();

         private BrcCountBootloader() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
      d2 = {"Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$Events;", "", "()V", "UsbChange", "eds-communication-bike3"}
   )
   public abstract static class Events {
      private Events() {
      }

      public Events(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$Events$UsbChange;",
               "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
               "Lcom/bosch/ebike/diagnostic/communication/bike3/usb/api/Brc$BrcUsbEventType;",
               "()V",
               "eds-communication-bike3"
         }
      )
      public static final class UsbChange extends Event<Brc.BrcUsbEventType> {
         @NotNull
         public static final Brc.Events.UsbChange INSTANCE = new Brc.Events.UsbChange();

         private UsbChange() {
         }
      }
   }
}
