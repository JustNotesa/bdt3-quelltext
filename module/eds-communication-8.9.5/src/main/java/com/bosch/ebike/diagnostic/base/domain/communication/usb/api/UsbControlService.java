package com.bosch.ebike.diagnostic.base.domain.communication.usb.api;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.google.inject.ImplementedBy;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;

// ACHTUNG (Java-Grenze): Original trägt @ImplementedBy(UsbControlServiceImpl.class). UsbControlServiceImpl liegt im
// Default-Paket (so im Bosch-Jar); Java kann aus einem benannten Paket keine Klasse des Default-Pakets referenzieren.
// Ohne die Annotation fehlt Guice die Just-in-time-Bindung -> muss nach dem Bau per Bytecode-Nachbearbeitung
// wieder eingesetzt werden (Annotation-Wert: LUsbControlServiceImpl;).
// @ImplementedBy(UsbControlServiceImpl.class)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\n\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\"\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\u0006\u0010\u0010\u001a\u00020\u0011H&J*\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u000e0\f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "usbEvent",
         "Lkotlinx/coroutines/flow/SharedFlow;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;",
         "getUsbEvent",
         "()Lkotlinx/coroutines/flow/SharedFlow;",
         "usbHardwareInterface",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;",
         "getUsbHardwareInterface",
         "()Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;",
         "getUsbDevices",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Ljava/util/stream/Stream;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice;",
         "deviceType",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice$DeviceType;",
         "getUsbSerialNumbers",
         "",
         "vid",
         "",
         "pid",
         "eds-communication"
   }
)
public interface UsbControlService extends IService {
   @NotNull
   WinUsb getUsbHardwareInterface();

   @NotNull
   Either<ErrorResult, Stream<String>> getUsbSerialNumbers(short vid, short pid);

   @NotNull
   Either<ErrorResult, Stream<UsbDevice>> getUsbDevices(@NotNull UsbDevice.DeviceType deviceType);

   @NotNull
   SharedFlow<UsbEventData> getUsbEvent();
}
