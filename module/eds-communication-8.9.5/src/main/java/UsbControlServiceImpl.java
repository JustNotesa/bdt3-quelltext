import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbControlService;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbIdentifier;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsb;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsbImpl;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.WinUsbJna;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.impl.winusb.mock.WinUsbJnaMock;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.settings.UsbSetting;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.jna.NativeLoader;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt;
import kotlin.streams.jdk8.StreamsKt;
import kotlin.text.CharsKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0005\b\u0001\u0018\u0000 72\u00020\u00012\u00020\u0002:\u00017B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0011H\u0002J\b\u0010$\u001a\u00020\"H\u0014J\u0012\u0010%\u001a\u0004\u0018\u00010\u00122\u0006\u0010&\u001a\u00020\u0011H\u0002J\u0012\u0010'\u001a\u0004\u0018\u00010\u00122\u0006\u0010&\u001a\u00020\u0011H\u0002J\u0012\u0010(\u001a\u0004\u0018\u00010\u00122\u0006\u0010&\u001a\u00020\u0011H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\u00112\u0006\u0010*\u001a\u00020+H\u0002J\"\u0010,\u001a\u0014\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0-2\u0006\u0010*\u001a\u00020+H\u0016J*\u00101\u001a\u0014\u0012\u0004\u0012\u00020.\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110/0-2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000203H\u0016J\u0010\u00105\u001a\u00020+2\u0006\u00104\u001a\u000203H\u0002J\u001a\u00106\u001a\u0004\u0018\u00010+2\u0006\u0010#\u001a\u00020\u00112\u0006\u00104\u001a\u000203H\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000RN\u0010\u000f\u001aB\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00110\u0011\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00120\u0012 \u000e* \u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00110\u0011\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00120\u0012\u0018\u00010\u00130\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00158VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00198VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR \u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001d0\u0010X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00068",
   d2 = {
         "LUsbControlServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "libraryLoader",
         "Lcom/bosch/ebike/diagnostic/common/common/jna/NativeLoader;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/common/common/jna/NativeLoader;)V",
         "_usbEvent",
         "Lkotlinx/coroutines/flow/MutableSharedFlow;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;",
         "pathPattern",
         "Ljava/util/regex/Pattern;",
         "kotlin.jvm.PlatformType",
         "seenDevices",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceInfo;",
         "",
         "usbEvent",
         "Lkotlinx/coroutines/flow/SharedFlow;",
         "getUsbEvent",
         "()Lkotlinx/coroutines/flow/SharedFlow;",
         "usbHardwareInterface",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;",
         "getUsbHardwareInterface",
         "()Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsb;",
         "usbListeners",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceConnectionStateListener;",
         "getUsbListeners$eds_communication",
         "()Ljava/util/Map;",
         "winUsb",
         "createDeviceConnectionStateListener",
         "",
         "guid",
         "doInit",
         "getDeviceInfoFromLibrary",
         "path",
         "getDeviceInfoInternal",
         "getDeviceInfoWithRegex",
         "getGuid",
         "deviceType",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice$DeviceType;",
         "getUsbDevices",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Ljava/util/stream/Stream;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice;",
         "getUsbSerialNumbers",
         "vid",
         "",
         "pid",
         "lookupBes3DeviceType",
         "lookupDeviceType",
         "Companion",
         "eds-communication"
   }
)
public final class UsbControlServiceImpl extends AbstractService implements UsbControlService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType.values().length];
         mapping[com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType.BRC.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType.BCT.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType.HID.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType.YUBI.ordinal()] = 4;
         $EnumSwitchMapping$0 = mapping;
      }
   }

   @NotNull
   public static final UsbControlServiceImpl.Companion Companion = new UsbControlServiceImpl.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final WinUsb winUsb;
   private final Pattern pathPattern;
   private final Map<String, WinUsbJna.UsbDeviceInfo> seenDevices;
   @NotNull
   private final Map<String, WinUsbJna.UsbDeviceConnectionStateListener> usbListeners;
   @NotNull
   private final MutableSharedFlow<UsbEventData> _usbEvent;
   private static final Logger LOGGER = LoggerFactory.getLogger(UsbControlServiceImpl.class);
   @NotNull
   private static final String LIBRARY_NAME = "BdWinUsb";
   @NotNull
   public static final String HID_DEVICE_GUID = "{4D1E55B2-F16F-11CF-88CB-001111000030}";
   @NotNull
   public static final String BES3_DEVICE_GUID = "{568BC6B2-FB6A-4CFD-9500-7A57ABA997F5}";
   @NotNull
   public static final String YUBI_GUID = "{D1D3C87E-0574-4E38-8346-A56439234528}";

   @Inject
   public UsbControlServiceImpl(@NotNull Settings settings, @NotNull NativeLoader<WinUsbJna> libraryLoader) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(libraryLoader, "libraryLoader");
      this.settings = settings;
      WinUsbJna library = libraryLoader.getLibrary().orElseGet(UsbControlServiceImpl::_init_$lambda$0);
      this.winUsb = new WinUsbImpl(library);
      this.pathPattern = Pattern.compile("^\\\\\\\\\\?\\\\(USB|HID)#VID_([0-9a-f]+)&PID_([0-9a-f]+)(&COL[0-9]*)?#([0-9]&)*([0-9a-f]+).*$", 2);
      this.seenDevices = Collections.synchronizedMap(new LinkedHashMap<>());
      this.usbListeners = new LinkedHashMap<>();
      this._usbEvent = AbstractService.Companion.event();
   }

   @NotNull
   public final Map<String, WinUsbJna.UsbDeviceConnectionStateListener> getUsbListeners$eds_communication() {
      return this.usbListeners;
   }

   @NotNull
   @Override
   public SharedFlow<UsbEventData> getUsbEvent() {
      return FlowKt.asSharedFlow(this._usbEvent);
   }

   @Override
   protected void doInit() {
      this.createDeviceConnectionStateListener("{4D1E55B2-F16F-11CF-88CB-001111000030}");
      this.createDeviceConnectionStateListener("{D1D3C87E-0574-4E38-8346-A56439234528}");
      this.createDeviceConnectionStateListener("{568BC6B2-FB6A-4CFD-9500-7A57ABA997F5}");
   }

   @NotNull
   @Override
   public WinUsb getUsbHardwareInterface() {
      return this.winUsb;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Stream<String>> getUsbSerialNumbers(short vid, short pid) {
      AbstractService this_$iv = this;

      Either result;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         List deviceInfos = this.winUsb.listConnectedDevices("{D1D3C87E-0574-4E38-8346-A56439234528}");
         Intrinsics.checkNotNullExpressionValue(deviceInfos, "winUsb\n      .listConnectedDevices(YUBI_GUID)");
         Either rightResult = Either.right(
            StreamsKt.asStream(
               SequencesKt.map(
                  SequencesKt.filter(
                     SequencesKt.mapNotNull(CollectionsKt.asSequence(deviceInfos), new UsbControlServiceImpl.getUsbSerialNumbers$1$1(this)),
                     new UsbControlServiceImpl.getUsbSerialNumbers$1$2(vid, pid)
                  ),
                  UsbControlServiceImpl.getUsbSerialNumbers$1$3.INSTANCE
               )
            )
         );
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(actual())");
         result = rightResult;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         result = interruptedResult;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         result = exceptionResult;
      }

      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Stream<UsbDevice>> getUsbDevices(@NotNull UsbDevice.DeviceType deviceType) {
      Intrinsics.checkNotNullParameter(deviceType, "deviceType");
      AbstractService this_$iv = this;

      Either result;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         String guidRaw = this.getGuid(deviceType);
         Stream devices;
         if (guidRaw == null) {
            devices = Stream.of();
            Intrinsics.checkNotNullExpressionValue(devices, "of()");
         } else {
            String guid = guidRaw;
            List deviceInfos = this.winUsb.listConnectedDevices(guid);
            Intrinsics.checkNotNullExpressionValue(deviceInfos, "winUsb\n      .listConnectedDevices(guid)");
            devices = StreamsKt.asStream(
               SequencesKt.map(
                  SequencesKt.filter(
                     SequencesKt.mapNotNull(CollectionsKt.asSequence(deviceInfos), new UsbControlServiceImpl.getUsbDevices$1$1(this)),
                     new UsbControlServiceImpl.getUsbDevices$1$2(this, guid, deviceType)
                  ),
                  new UsbControlServiceImpl.getUsbDevices$1$3(deviceType)
               )
            );
         }

         Either rightResult = Either.right(devices);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(actual())");
         result = rightResult;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         result = interruptedResult;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         result = exceptionResult;
      }

      return result;
   }

   private final String getGuid(UsbDevice.DeviceType deviceType) {
      return switch (UsbControlServiceImpl.WhenMappings.$EnumSwitchMapping$0[deviceType.ordinal()]) {
         case 1, 2 -> "{568BC6B2-FB6A-4CFD-9500-7A57ABA997F5}";
         case 3 -> "{4D1E55B2-F16F-11CF-88CB-001111000030}";
         case 4 -> "{D1D3C87E-0574-4E38-8346-A56439234528}";
         default -> null;
      };
   }

   private final WinUsbJna.UsbDeviceInfo getDeviceInfoInternal(String path) {
      WinUsbJna.UsbDeviceInfo deviceInfo = this.getDeviceInfoWithRegex(path);
      if (deviceInfo == null) {
         deviceInfo = this.getDeviceInfoFromLibrary(path);
      }

      return deviceInfo;
   }

   private final WinUsbJna.UsbDeviceInfo getDeviceInfoWithRegex(String path) {
      Matcher pathMatcher = this.pathPattern.matcher(path);
      if (pathMatcher.matches() && pathMatcher.groupCount() >= 4) {
         try {
            String groupValue = pathMatcher.group(2);
            Intrinsics.checkNotNullExpressionValue(groupValue, "pathMatcher.group(2)");
            String pid = groupValue;
            byte sn = 16;
            short vid = Short.parseShort(pid, CharsKt.checkRadix(sn));
            groupValue = pathMatcher.group(3);
            Intrinsics.checkNotNullExpressionValue(groupValue, "pathMatcher.group(3)");
            String pidText = groupValue;
            byte radix = 16;
            short pidx = Short.parseShort(pidText, CharsKt.checkRadix(radix));
            String snx = pathMatcher.group(pathMatcher.groupCount());
            return new WinUsbJna.UsbDeviceInfo(snx, vid, pidx);
         } catch (NumberFormatException exception) {
         }
      }

      return null;
   }

   private final WinUsbJna.UsbDeviceInfo getDeviceInfoFromLibrary(String path) {
      WinUsbJna.UsbDeviceInfo result = new WinUsbJna.UsbDeviceInfo();
      int retcode = this.winUsb.getUsbDeviceDetail(result.getPointer(), path);
      if (retcode == 0) {
         result.read();
         return result;
      } else {
         return null;
      }
   }

   private final void createDeviceConnectionStateListener(String guid) {
      Preconditions.checkState(!this.usbListeners.containsKey(guid), "Duplicate usb listener creation for GUID %s", guid);
      WinUsbJna.UsbDeviceConnectionStateListener l = (connected, path) -> createDeviceConnectionStateListener$lambda$3(this, guid, connected, path);
      this.usbListeners.put(guid, l);
      this.winUsb.addUsbConnectionStateListener(l, guid);
   }

   private final UsbDevice.DeviceType lookupDeviceType(String guid, short pid) {
      String guidValue = guid;
      switch (guidValue.hashCode()) {
         case -1322688372:
            if (guidValue.equals("{D1D3C87E-0574-4E38-8346-A56439234528}")) {
               return UsbDevice.DeviceType.YUBI;
            }
            break;
         case -1310403576:
            if (guidValue.equals("{4D1E55B2-F16F-11CF-88CB-001111000030}")) {
               return UsbDevice.DeviceType.HID;
            }
            break;
         case 1727560472:
            if (guidValue.equals("{568BC6B2-FB6A-4CFD-9500-7A57ABA997F5}")) {
               return this.lookupBes3DeviceType(pid);
            }
      }

      return null;
   }

   private final UsbDevice.DeviceType lookupBes3DeviceType(short pid) {
      int pidInt = pid;
      boolean detectBrcInBootloaderAsBct = this.settings.get(UsbSetting.detectBrcInBootloaderAsBct);
      if (detectBrcInBootloaderAsBct && UsbIdentifier.getBrcBootloaderPids().contains(pidInt)) {
         return UsbDevice.DeviceType.BCT;
      } else {
         return !UsbIdentifier.getBrcApplicationPids().contains(pidInt) && !UsbIdentifier.getBrcBootloaderPids().contains(pidInt)
            ? (UsbIdentifier.getBctApplicationPids().contains(pidInt) ? UsbDevice.DeviceType.BCT : UsbDevice.DeviceType.UNKNOWN_BES3_DEVICE)
            : UsbDevice.DeviceType.BRC;
      }
   }

   private static final WinUsbJna _init_$lambda$0() {
      return new WinUsbJnaMock();
   }

   private static final void createDeviceConnectionStateListener$lambda$3(UsbControlServiceImpl this$0, String $guid, boolean connected, String path) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($guid, "$guid");
      Intrinsics.checkNotNullExpressionValue(path, "path");
      String result = path;
      Locale locale = Locale.getDefault();
      Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
      String pathUpperRaw = result.toUpperCase(locale);
      Intrinsics.checkNotNullExpressionValue(pathUpperRaw, "this as java.lang.String).toUpperCase(locale)");
      String pathUpper = pathUpperRaw;
      LOGGER.info("Path: {} connected = {}", pathUpper, connected);
      WinUsbJna.UsbDeviceInfo resultx = null;
      WinUsbJna.UsbDeviceInfo deviceInfo;
      if (connected) {
         deviceInfo = this$0.getDeviceInfoWithRegex(pathUpper);
         if (deviceInfo != null) {
            Map seenDevicesMap = this$0.seenDevices;
            Intrinsics.checkNotNullExpressionValue(this$0.seenDevices, "seenDevices");
            seenDevicesMap.put(pathUpper, deviceInfo);
         } else {
            LOGGER.warn("Could not get device info for path {}", pathUpper);
         }
      } else {
         deviceInfo = this$0.seenDevices.remove(pathUpper);
         if (deviceInfo == null) {
            LOGGER.warn("Removing device without device info for path {}", pathUpper);
         }
      }

      if (deviceInfo != null) {
         UsbEventData usbData = new UsbEventData(
            UsbEventData.UsbEventType.fromValue(connected), new UsbDevice(deviceInfo.VID, deviceInfo.PID, pathUpper, deviceInfo.serial, this$0.lookupDeviceType($guid, deviceInfo.PID))
         );
         KotlinBruecke.BuildersKt_runBlocking$default(null, new UsbControlServiceImpl.createDeviceConnectionStateListener$l$1$1(this$0, usbData, null), 1, null);
      } else {
         UsbEventData usbData = new UsbEventData(UsbEventData.UsbEventType.fromValue(connected), new UsbDevice((short)0, (short)0, pathUpper, null, null));
         KotlinBruecke.BuildersKt_runBlocking$default(null, new UsbControlServiceImpl.createDeviceConnectionStateListener$l$1$2(this$0, usbData, null), 1, null);
      }
   }

   public static final WinUsbJna.UsbDeviceInfo access$getDeviceInfoInternal(UsbControlServiceImpl $this, String path) {
      return $this.getDeviceInfoInternal(path);
   }

   public static final UsbDevice.DeviceType access$lookupDeviceType(UsbControlServiceImpl $this, String guid, short pid) {
      return $this.lookupDeviceType(guid, pid);
   }

   public static final MutableSharedFlow access$get_usbEvent$p(UsbControlServiceImpl $this) {
      return $this._usbEvent;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b",
      d2 = {
            "LUsbControlServiceImpl$Companion;",
            "",
            "()V",
            "BES3_DEVICE_GUID",
            "",
            "HID_DEVICE_GUID",
            "LIBRARY_NAME",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "YUBI_GUID",
            "eds-communication"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "UsbControlServiceImpl.kt",
      l = 171,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "UsbControlServiceImpl$createDeviceConnectionStateListener$l$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class createDeviceConnectionStateListener$l$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final UsbControlServiceImpl this$0;
      final UsbEventData $usbData;

      createDeviceConnectionStateListener$l$1$1(UsbControlServiceImpl $receiver, UsbEventData $usbData, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$usbData = $usbData;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow usbEvent = UsbControlServiceImpl.access$get_usbEvent$p(this.this$0);
               UsbEventData eventData = this.$usbData;
               Continuation completion = this;
               this.label = 1;
               if (usbEvent.emit(eventData, completion) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new UsbControlServiceImpl.createDeviceConnectionStateListener$l$1$1(this.this$0, this.$usbData, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbControlServiceImpl.createDeviceConnectionStateListener$l$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "UsbControlServiceImpl.kt",
      l = 175,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "UsbControlServiceImpl$createDeviceConnectionStateListener$l$1$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class createDeviceConnectionStateListener$l$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final UsbControlServiceImpl this$0;
      final UsbEventData $usbData;

      createDeviceConnectionStateListener$l$1$2(UsbControlServiceImpl $receiver, UsbEventData $usbData, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$usbData = $usbData;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow usbEvent = UsbControlServiceImpl.access$get_usbEvent$p(this.this$0);
               UsbEventData eventData = this.$usbData;
               Continuation completion = this;
               this.label = 1;
               if (usbEvent.emit(eventData, completion) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new UsbControlServiceImpl.createDeviceConnectionStateListener$l$1$2(this.this$0, this.$usbData, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((UsbControlServiceImpl.createDeviceConnectionStateListener$l$1$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lkotlin/Pair;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceInfo;",
            "path",
            "invoke"
      }
   )
   static final class getUsbDevices$1$1
      extends Lambda<Pair<? extends String, ? extends WinUsbJna.UsbDeviceInfo>>
      implements Function1<String, Pair<? extends String, ? extends WinUsbJna.UsbDeviceInfo>> {
      final UsbControlServiceImpl this$0;

      getUsbDevices$1$1(UsbControlServiceImpl $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @Nullable
      public final Pair<String, WinUsbJna.UsbDeviceInfo> invoke(@NotNull String path) {
         Intrinsics.checkNotNullParameter(path, "path");
         WinUsbJna.UsbDeviceInfo deviceInfo = UsbControlServiceImpl.access$getDeviceInfoInternal(this.this$0, path);
         Pair result;
         if (deviceInfo != null) {
            WinUsbJna.UsbDeviceInfo info = deviceInfo;
            result = TuplesKt.to(path, info);
         } else {
            result = null;
         }

         return result;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceInfo;",
            "invoke",
            "(Lkotlin/Pair;)Ljava/lang/Boolean;"
      }
   )
   static final class getUsbDevices$1$2 extends Lambda<Boolean> implements Function1<Pair<? extends String, ? extends WinUsbJna.UsbDeviceInfo>, Boolean> {
      final UsbControlServiceImpl this$0;
      final String $guid;
      final UsbDevice.DeviceType $deviceType;

      getUsbDevices$1$2(UsbControlServiceImpl $receiver, String $guid, UsbDevice.DeviceType $deviceType) {
         super(1);
         this.this$0 = $receiver;
         this.$guid = $guid;
         this.$deviceType = $deviceType;
      }

      @NotNull
      public final Boolean invoke(@NotNull Pair<? extends String, ? extends WinUsbJna.UsbDeviceInfo> pair) {
         Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
         WinUsbJna.UsbDeviceInfo info = (WinUsbJna.UsbDeviceInfo)pair.component2();
         return UsbControlServiceImpl.access$lookupDeviceType(this.this$0, this.$guid, info.PID) == this.$deviceType;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbDevice;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceInfo;",
            "invoke"
      }
   )
   static final class getUsbDevices$1$3 extends Lambda<UsbDevice> implements Function1<Pair<? extends String, ? extends WinUsbJna.UsbDeviceInfo>, UsbDevice> {
      final UsbDevice.DeviceType $deviceType;

      getUsbDevices$1$3(UsbDevice.DeviceType $deviceType) {
         super(1);
         this.$deviceType = $deviceType;
      }

      @NotNull
      public final UsbDevice invoke(@NotNull Pair<? extends String, ? extends WinUsbJna.UsbDeviceInfo> pair) {
         Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
         String path = (String)pair.component1();
         WinUsbJna.UsbDeviceInfo deviceInfo = (WinUsbJna.UsbDeviceInfo)pair.component2();
         short vid = deviceInfo.VID;
         short pid = deviceInfo.PID;
         String pathUpper = path.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(pathUpper, "this as java.lang.String).toUpperCase(Locale.ROOT)");
         return new UsbDevice(vid, pid, pathUpper, deviceInfo.serial, this.$deviceType);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceInfo;", "path", "", "invoke"}
   )
   static final class getUsbSerialNumbers$1$1 extends Lambda<WinUsbJna.UsbDeviceInfo> implements Function1<String, WinUsbJna.UsbDeviceInfo> {
      final UsbControlServiceImpl this$0;

      getUsbSerialNumbers$1$1(UsbControlServiceImpl $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @Nullable
      public final WinUsbJna.UsbDeviceInfo invoke(@NotNull String path) {
         Intrinsics.checkNotNullParameter(path, "path");
         return UsbControlServiceImpl.access$getDeviceInfoInternal(this.this$0, path);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "di",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceInfo;",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceInfo;)Ljava/lang/Boolean;"
      }
   )
   static final class getUsbSerialNumbers$1$2 extends Lambda<Boolean> implements Function1<WinUsbJna.UsbDeviceInfo, Boolean> {
      final short $vid;
      final short $pid;

      getUsbSerialNumbers$1$2(short $vid, short $pid) {
         super(1);
         this.$vid = $vid;
         this.$pid = $pid;
      }

      @NotNull
      public final Boolean invoke(@NotNull WinUsbJna.UsbDeviceInfo di) {
         Intrinsics.checkNotNullParameter(di, "di");
         return di.VID == this.$vid && di.PID == this.$pid;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "",
            "kotlin.jvm.PlatformType",
            "di",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/impl/winusb/WinUsbJna$UsbDeviceInfo;",
            "invoke"
      }
   )
   static final class getUsbSerialNumbers$1$3 extends Lambda<String> implements Function1<WinUsbJna.UsbDeviceInfo, String> {
      public static final UsbControlServiceImpl.getUsbSerialNumbers$1$3 INSTANCE = new UsbControlServiceImpl.getUsbSerialNumbers$1$3();

      getUsbSerialNumbers$1$3() {
         super(1);
      }

      public final String invoke(@NotNull WinUsbJna.UsbDeviceInfo di) {
         Intrinsics.checkNotNullParameter(di, "di");
         return di.serial;
      }
   }
}
