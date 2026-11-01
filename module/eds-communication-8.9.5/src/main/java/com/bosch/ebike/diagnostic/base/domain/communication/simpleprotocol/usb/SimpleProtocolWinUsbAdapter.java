package com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.usb;

import com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.SimpleProtocolTransport;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.Pipe;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsbJna;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.sun.jna.ptr.IntByReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0002J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001a\u001a\u00020\fH\u0002J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0002R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/usb/SimpleProtocolWinUsbAdapter;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;",
         "winUsb",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;",
         "devicePath",
         "",
         "detectBrcInBootloaderAsBct",
         "",
         "(Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;Ljava/lang/String;Z)V",
         "bctCommandToReturnPayload",
         "",
         "",
         "",
         "deviceData",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$DeviceData;",
         "getDevicePath",
         "()Ljava/lang/String;",
         "brcSend",
         "byteArray",
         "checkRetCode",
         "message",
         "retCode",
         "",
         "closeUsbDevice",
         "",
         "openUsbDevice",
         "operationFailed",
         "send",
         "send2",
         "Companion",
         "eds-communication"
   }
)
@ExperimentalStdlibApi
public final class SimpleProtocolWinUsbAdapter implements SimpleProtocolTransport {
   @NotNull
   public static final SimpleProtocolWinUsbAdapter.Companion Companion = new SimpleProtocolWinUsbAdapter.Companion(null);
   @NotNull
   private final WinUsb winUsb;
   @NotNull
   private final String devicePath;
   private final boolean detectBrcInBootloaderAsBct;
   @NotNull
   private final WinUsbJna.DeviceData deviceData;
   @NotNull
   private final Map<Byte, byte[]> bctCommandToReturnPayload;
   @NotNull
   private static final Logger LOGGER;
   public static final long DELAY_AFTER_DEVICE_OPEN_MS = 10L;

   public SimpleProtocolWinUsbAdapter(@NotNull WinUsb winUsb, @NotNull String devicePath, boolean detectBrcInBootloaderAsBct) {
      super();
      Intrinsics.checkNotNullParameter(winUsb, "winUsb");
      Intrinsics.checkNotNullParameter(devicePath, "devicePath");
      this.winUsb = winUsb;
      this.devicePath = devicePath;
      this.detectBrcInBootloaderAsBct = detectBrcInBootloaderAsBct;
      this.deviceData = new WinUsbJna.DeviceData();
      Pair[] entries = new Pair[21];
      Byte command = (byte)0;
      String payloadText = "EB12 100 017";
      byte[] payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[0] = new Pair<>(command, payload);
      command = (byte)1;
      payloadText = "17813-0126-01-797-00-0016";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[1] = new Pair<>(command, payload);
      command = (byte)2;
      payloadText = "BBP3750";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[2] = new Pair<>(command, payload);
      command = (byte)3;
      payloadText = "Battery";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[3] = new Pair<>(command, payload);
      command = (byte)4;
      payloadText = "bl0.5.1";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[4] = new Pair<>(command, payload);
      command = (byte)5;
      payloadText = "sw0.3.8";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[5] = new Pair<>(command, payload);
      command = (byte)6;
      payloadText = "hw0.3.1";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[6] = new Pair<>(command, payload);
      command = (byte)7;
      payloadText = "11.12.2021";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[7] = new Pair<>(command, payload);
      command = (byte)8;
      byte[] payload8 = new byte[]{68, 17, -88, -68, -126, -121, 5, 65, 14, 89, 123, 51, 75, -77, 48, -34};
      entries[8] = new Pair<>(command, payload8);
      command = (byte)9;
      byte[] payload9 = new byte[]{3, 0};
      entries[9] = new Pair<>(command, payload9);
      command = (byte)10;
      byte[] payload10 = new byte[]{2, -18};
      entries[10] = new Pair<>(command, payload10);
      command = (byte)11;
      byte[] payload11 = new byte[]{2, -22};
      entries[11] = new Pair<>(command, payload11);
      command = (byte)12;
      byte[] payload12 = new byte[]{2};
      entries[12] = new Pair<>(command, payload12);
      command = (byte)13;
      payloadText = "57813-0126-01-797-00-0015";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[13] = new Pair<>(command, payload);
      command = (byte)14;
      payloadText = "bcthw1.2.3";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[14] = new Pair<>(command, payload);
      command = (byte)15;
      payloadText = "bctsw2.3.1";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[15] = new Pair<>(command, payload);
      command = (byte)16;
      payloadText = "BCT EB12 100 017";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[16] = new Pair<>(command, payload);
      entries[17] = new Pair<>((byte)17, new byte[0]);
      command = (byte)18;
      byte[] payload18 = new byte[]{1, 2};
      entries[18] = new Pair<>(command, payload18);
      command = (byte)19;
      byte[] payload19 = new byte[]{0, 1, 0};
      entries[19] = new Pair<>(command, payload19);
      command = (byte)20;
      payloadText = "Error!";
      payload = payloadText.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(payload, "this as java.lang.String).getBytes(charset)");
      entries[20] = new Pair<>(command, payload);
      this.bctCommandToReturnPayload = MapsKt.mapOf(entries);
   }

   @NotNull
   public final String getDevicePath() {
      return this.devicePath;
   }

   public final void openUsbDevice() {
      int retCode = this.winUsb.open(this.deviceData.getPointer(), this.devicePath);
      if (retCode != 0) {
         LOGGER.error("Error opening device: {}", retCode);
      }

      this.deviceData.read();
      try {
         Thread.sleep(10L);
      } catch (InterruptedException e) {
         throw SimpleProtocolWinUsbAdapter.<RuntimeException>$sneakyThrow(e); // Kotlin: ungeprüfte Ausnahme unverändert weiterwerfen
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t;
   }

   public final void closeUsbDevice() {
      this.winUsb.close(this.deviceData.getPointer());
   }

   @NotNull
   @Override
   public byte[] send(@NotNull byte[] byteArray) {
      Intrinsics.checkNotNullParameter(byteArray, "byteArray");
      return this.detectBrcInBootloaderAsBct ? this.brcSend(byteArray) : this.send2(byteArray);
   }

   private final byte[] brcSend(byte[] byteArray) {
      LOGGER.info("Received: {}", new String(byteArray, Charsets.UTF_8));
      byte bctCommand = byteArray[0];
      Object payloadRaw = this.bctCommandToReturnPayload.get(bctCommand);
      Intrinsics.checkNotNull(payloadRaw);
      byte[] payloadToReturn = (byte[])payloadRaw;
      int response = 0;
      byte[] brcEchoCommand = new byte[1];

      while (response < 1) {
         int index = response;
         brcEchoCommand[index] = 0;
         response++;
      }

      byte[] brcEchoCommandPlusPayload = ArraysKt.plus(brcEchoCommand, payloadToReturn);
      byte[] responsex = this.send2(brcEchoCommandPlusPayload);
      LOGGER.info("Response from BRC: {}", new String(byteArray, Charsets.UTF_8));
      return responsex;
   }

   private final byte[] send2(byte[] byteArray) {
      int retCode = this.winUsb
         .commandWrite(
            this.deviceData.WinusbHandle,
            SimpleProtocolUsbCommand.NEXT_PACKET_SIZE.getValue(),
            ConversionsKt.intToByteArray$default(byteArray.length, null, 2, null)
         );
      if (!this.checkRetCode("command write NEXT_PACKET_SIZE failed", retCode)) {
         return this.operationFailed();
      }

      retCode = this.winUsb.pipeWrite(this.deviceData.WinusbHandle, Pipe.PIPE1.getIdOut(), byteArray, new IntByReference());
      if (!this.checkRetCode("pipe write failed", retCode)) {
         return this.operationFailed();
      }

      retCode = this.winUsb.commandWrite(this.deviceData.WinusbHandle, SimpleProtocolUsbCommand.TX_DONE.getValue(), null);
      if (!this.checkRetCode("command write Tx_done failed", retCode)) {
         return this.operationFailed();
      }

      ByteBuffer rawBuffer = ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN);
      Intrinsics.checkNotNullExpressionValue(rawBuffer, "allocate(Int.SIZE_BYTES)\u2026(ByteOrder.LITTLE_ENDIAN)");
      ByteBuffer readLength = rawBuffer;
      retCode = this.winUsb.commandRead(this.deviceData.WinusbHandle, SimpleProtocolUsbCommand.GET_RETURN_SIZE.getValue(), readLength.array());
      if (!this.checkRetCode("command read GET_RETURN_SIZE failed", retCode)) {
         return this.operationFailed();
      }

      rawBuffer = ByteBuffer.allocate(readLength.getInt()).order(ByteOrder.LITTLE_ENDIAN);
      Intrinsics.checkNotNullExpressionValue(rawBuffer, "allocate(readLength.int)\u2026(ByteOrder.LITTLE_ENDIAN)");
      ByteBuffer buffer = rawBuffer;
      retCode = this.winUsb.pipeRead(this.deviceData.WinusbHandle, Pipe.PIPE1.getIdIn(), buffer.array(), new IntByReference());
      if (!this.checkRetCode("read: read", retCode)) {
         return this.operationFailed();
      }

      byte[] readBytes = buffer.array();
      Intrinsics.checkNotNullExpressionValue(readBytes, "buffer.array()");
      return readBytes;
   }

   private final byte[] operationFailed() {
      return new byte[0];
   }

   private final boolean checkRetCode(String message, int retCode) {
      if (retCode != 0) {
         LOGGER.error(message + " - Return code: " + retCode);
         return false;
      } else {
         return true;
      }
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   static {
      Logger logger = LoggerFactory.getLogger(SimpleProtocolWinUsbAdapter.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(SimpleProtocolWinUsbAdapter::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/usb/SimpleProtocolWinUsbAdapter$Companion;",
            "",
            "()V",
            "DELAY_AFTER_DEVICE_OPEN_MS",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "eds-communication"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return SimpleProtocolWinUsbAdapter.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
