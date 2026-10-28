package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.usb;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import java.net.URI;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0007\bB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "Events",
         "Methods",
         "eds-communication"
   }
)
public final class UsbControl extends AddressBook {
   @NotNull
   public static final UsbControl INSTANCE = new UsbControl();
   @NotNull
   private static final URI address;

   static {
      try {
         address = new URI("/UsbControl/");
      } catch (java.net.URISyntaxException e) {
         throw UsbControl.<RuntimeException>$sneakyThrow(e); // Kotlin: ungeprüfte Ausnahme unverändert weiterwerfen
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t;
   }

   private UsbControl() {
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
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0001\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0001\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Events;",
            "PayloadType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "()V",
            "UsbEvent",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Events$UsbEvent;",
            "eds-communication"
      }
   )
   public abstract static sealed class Events<PayloadType> extends Event<PayloadType> permits UsbControl.Events.UsbEvent {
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
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Events$UsbEvent;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Events;",
               "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;",
               "()V",
               "eds-communication"
         }
      )
      public static final class UsbEvent extends UsbControl.Events<UsbEventData> {
         @NotNull
         public static final UsbControl.Events.UsbEvent INSTANCE = new UsbControl.Events.UsbEvent();

         private UsbEvent() {
            super(null);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0003\t\n\u000bB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0003\f\r\u000e\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods;",
            "ArgType",
            "RetType",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "GetUsbDevices",
            "GetUsbHardwareInterface",
            "GetUsbSerialNumbers",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods$GetUsbDevices;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods$GetUsbHardwareInterface;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods$GetUsbSerialNumbers;",
            "eds-communication"
      }
   )
   public abstract static sealed class Methods<ArgType, RetType>
      extends Method<ArgType, RetType>
      permits UsbControl.Methods.GetUsbDevices,
      UsbControl.Methods.GetUsbHardwareInterface,
      UsbControl.Methods.GetUsbSerialNumbers {
      @NotNull
      private final URI baseAddress = UsbControl.INSTANCE.getAddress();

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
         d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods$GetUsbDevices;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice$DeviceType;",
               "Ljava/util/stream/Stream;",
               "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice;",
               "()V",
               "eds-communication"
         }
      )
      public static final class GetUsbDevices extends UsbControl.Methods<UsbDevice.DeviceType, Stream<UsbDevice>> {
         @NotNull
         public static final UsbControl.Methods.GetUsbDevices INSTANCE = new UsbControl.Methods.GetUsbDevices();

         private GetUsbDevices() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods$GetUsbHardwareInterface;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;",
               "()V",
               "eds-communication"
         }
      )
      public static final class GetUsbHardwareInterface extends UsbControl.Methods<Unit, WinUsb> {
         @NotNull
         public static final UsbControl.Methods.GetUsbHardwareInterface INSTANCE = new UsbControl.Methods.GetUsbHardwareInterface();

         private GetUsbHardwareInterface() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods$GetUsbSerialNumbers;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/communication/usb/UsbControl$Methods;",
               "Lkotlin/Pair;",
               "",
               "Ljava/util/stream/Stream;",
               "",
               "()V",
               "eds-communication"
         }
      )
      public static final class GetUsbSerialNumbers extends UsbControl.Methods<Pair<? extends Short, ? extends Short>, Stream<String>> {
         @NotNull
         public static final UsbControl.Methods.GetUsbSerialNumbers INSTANCE = new UsbControl.Methods.GetUsbSerialNumbers();

         private GetUsbSerialNumbers() {
            super(null);
         }
      }
   }
}
