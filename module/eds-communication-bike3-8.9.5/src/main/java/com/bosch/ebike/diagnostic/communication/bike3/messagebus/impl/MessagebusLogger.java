package com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl;

import com.bosch.ebike.messagebus.constants.AntiLockBrakeSystemAddresses;
import com.bosch.ebike.messagebus.constants.Battery2Addresses;
import com.bosch.ebike.messagebus.constants.BatteryAddresses;
import com.bosch.ebike.messagebus.constants.ConnectModuleAddresses;
import com.bosch.ebike.messagebus.constants.DriveUnitAddresses;
import com.bosch.ebike.messagebus.constants.HeadUnitAddresses;
import com.bosch.ebike.messagebus.constants.RemoteControlAddresses;
import com.bosch.ebike.messagebus.message.Directed;
import com.bosch.ebike.messagebus.message.Message;
import com.bosch.ebike.messagebus.message.NotifyMessage;
import com.bosch.ebike.messagebus.message.Payloaded;
import com.bosch.ebike.messagebus.message.RequestMessage;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.util.JsonFormat;
import com.google.protobuf.util.JsonFormat.Printer;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.SendChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 )2\u00020\u0001:\u0001)B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aJ\b\u0010\u001e\u001a\u00020\u001cH\u0002J \u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\bH\u0002J\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!J\u000e\u0010%\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!J\u0012\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u0002J\f\u0010(\u001a\u00020\b*\u00020!H\u0002R-\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\tX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u000bX\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006*",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger;",
         "",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "(Lkotlinx/coroutines/CoroutineScope;)V",
         "addressesMap",
         "Ljava/util/HashMap;",
         "Lkotlin/UShort;",
         "",
         "Lkotlin/collections/HashMap;",
         "file",
         "Ljava/io/File;",
         "getFile",
         "()Ljava/io/File;",
         "setFile",
         "(Ljava/io/File;)V",
         "formatter",
         "Ljava/time/format/DateTimeFormatter;",
         "messageQueue",
         "Lkotlinx/coroutines/channels/Channel;",
         "protobufPrinter",
         "Lcom/google/protobuf/util/JsonFormat$Printer;",
         "kotlin.jvm.PlatformType",
         "getScope",
         "()Lkotlinx/coroutines/CoroutineScope;",
         "validExistingLogFile",
         "",
         "init",
         "",
         "enableMessagebusLogging",
         "initEnumAddressMapping",
         "logData",
         "message",
         "Lcom/bosch/ebike/messagebus/message/Message;",
         "prefix",
         "dataPointName",
         "logRecvData",
         "logSendData",
         "payloadObjToString",
         "payload",
         "payloadToString",
         "Companion",
         "eds-communication-bike3"
   }
)
public final class MessagebusLogger {
   @NotNull
   public static final MessagebusLogger.Companion Companion = new MessagebusLogger.Companion(null);
   @NotNull
   private final CoroutineScope scope;
   public File file;
   private boolean validExistingLogFile;
   @NotNull
   private final HashMap<UShort, String> addressesMap;
   @NotNull
   private final DateTimeFormatter formatter;
   @NotNull
   private final Channel<String> messageQueue;
   private final Printer protobufPrinter;
   private static final int CAPACITY = 512;
   @NotNull
   private static final String unknownString = "UNKNOWN";
   @NotNull
   private static final String sendPrefix = "SEND";
   @NotNull
   private static final String recvPrevix = "RECV";
   @NotNull
   private static final String logFolder;
   @NotNull
   private static final String logFileName = "messagebus.txt";

   public MessagebusLogger(@NotNull CoroutineScope scope) {
      super();
      Intrinsics.checkNotNullParameter(scope, "scope");
      this.scope = scope;
      this.addressesMap = new HashMap<>();
      DateTimeFormatter var10001 = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
      Intrinsics.checkNotNullExpressionValue(var10001, "ofPattern(\"HH:mm:ss.SSS\")");
      this.formatter = var10001;
      this.messageQueue = KotlinBruecke.ChannelKt_Channel$default(512, null, null, 6, null);
      this.protobufPrinter = JsonFormat.printer().includingDefaultValueFields();
   }

   @NotNull
   public final CoroutineScope getScope() {
      return this.scope;
   }

   @NotNull
   public final File getFile() {
      if (this.file != null) {
         return this.file;
      }

      Intrinsics.throwUninitializedPropertyAccessException("file");
      return null;
   }

   public final void setFile(@NotNull File $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.file = $set$$$;
   }

   public final void init(boolean enableMessagebusLogging) {
      if (enableMessagebusLogging) {
         this.setFile(new File(logFolder, "messagebus.txt"));
         KotlinBruecke.FilesKt_writeText$default(this.getFile(), "", null, 2, null);
         if (this.getFile().exists()) {
            KotlinBruecke.BuildersKt_launch$default(this.scope, null, null, new MessagebusLogger.init$1(this, null), 3, null);
            this.initEnumAddressMapping();
            this.validExistingLogFile = true;
         }
      }
   }

   public final void logSendData(@NotNull Message message) {
      Intrinsics.checkNotNullParameter(message, "message");
      if (this.validExistingLogFile) {
         if (message instanceof RequestMessage) {
            Object var10003 = this.addressesMap
               .getOrDefault(KotlinBruecke.UShort_box$impl(((RequestMessage)message).getDestination().build$Mh2AYeg()), "UNKNOWN");
            Intrinsics.checkNotNullExpressionValue(var10003, "addressesMap.getOrDefaul\u2026n.build(), unknownString)");
            this.logData(message, "SEND", (String)var10003);
         } else {
            this.logData(message, "SEND", "UNKNOWN");
         }
      }
   }

   public final void logRecvData(@NotNull Message message) {
      Intrinsics.checkNotNullParameter(message, "message");
      if (this.validExistingLogFile) {
         Message var2 = message;
         if (var2 instanceof Directed) {
            Object var10003 = this.addressesMap.getOrDefault(KotlinBruecke.UShort_box$impl(message.getSource().build$Mh2AYeg()), "UNKNOWN");
            Intrinsics.checkNotNullExpressionValue(var10003, "addressesMap.getOrDefaul\u2026e.build(), unknownString)");
            this.logData(message, "RECV", (String)var10003);
         } else if (var2 instanceof NotifyMessage) {
            Object var3 = this.addressesMap.getOrDefault(KotlinBruecke.UShort_box$impl(message.getSource().build$Mh2AYeg()), "UNKNOWN");
            Intrinsics.checkNotNullExpressionValue(var3, "addressesMap.getOrDefaul\u2026e.build(), unknownString)");
            this.logData(message, "RECV", (String)var3);
         } else {
            this.logData(message, "RECV", "UNKNOWN");
         }
      }
   }

   private final void logData(Message message, String prefix, String dataPointName) {
      SendChannel var10000 = this.messageQueue;
      String var10002 = LocalDateTime.now().format(this.formatter);
      String var10004 = KotlinBruecke.StringsKt_replace$default(message.toString(false), "\n", " ", false, 4, null);
      CharSequence var4 = this.payloadToString(message);
      Regex var5 = new Regex("[\\s\\n]+");
      String var6 = " ";
      ChannelsKt.trySendBlocking(var10000, prefix + " [" + var10002 + "] " + dataPointName + " -> " + var10004 + var5.replace(var4, var6));
   }

   private final String payloadToString(Message $this$payloadToString) {
      return $this$payloadToString instanceof Payloaded ? ", payload: " + this.payloadObjToString(((Payloaded)$this$payloadToString).getPayload()) : "";
   }

   private final String payloadObjToString(Object payload) {
      Object var2 = payload;
      String var10000;
      if (var2 == null) {
         var10000 = "null";
      } else if (var2 instanceof com.google.protobuf.Message) {
         var10000 = this.protobufPrinter.print((MessageOrBuilder)payload);
         Intrinsics.checkNotNullExpressionValue(var10000, "protobufPrinter.print(payload)");
      } else {
         var10000 = payload.toString();
      }

      return var10000;
   }

   private final void initEnumAddressMapping() {
      Object[] $this$forEach$iv = AntiLockBrakeSystemAddresses.values();
      int $i$f$forEach = 0;
      int var3 = 0;

      for (int var4 = $this$forEach$iv.length; var3 < var4; var3++) {
         Object element$iv = $this$forEach$iv[var3];
         AntiLockBrakeSystemAddresses element = (AntiLockBrakeSystemAddresses)element$iv;
         int $i$a$$forEach$MessagebusLogger$initEnumAddressMapping$1 = 0;
         this.addressesMap.put(KotlinBruecke.UShort_box$impl(element.getAddress().build$Mh2AYeg()), "ABS." + element.name());
      }

      $this$forEach$iv = Battery2Addresses.values();
      $i$f$forEach = 0;
      var3 = 0;

      for (int var26 = $this$forEach$iv.length; var3 < var26; var3++) {
         Object element$iv = $this$forEach$iv[var3];
         Battery2Addresses element = (Battery2Addresses)element$iv;
         int $i$a$$forEach$MessagebusLogger$initEnumAddressMapping$2 = 0;
         this.addressesMap.put(KotlinBruecke.UShort_box$impl(element.getAddress().build$Mh2AYeg()), "BAT2." + element.name());
      }

      $this$forEach$iv = BatteryAddresses.values();
      $i$f$forEach = 0;
      var3 = 0;

      for (int var27 = $this$forEach$iv.length; var3 < var27; var3++) {
         Object element$iv = $this$forEach$iv[var3];
         BatteryAddresses element = (BatteryAddresses)element$iv;
         int $i$a$$forEach$MessagebusLogger$initEnumAddressMapping$3 = 0;
         this.addressesMap.put(KotlinBruecke.UShort_box$impl(element.getAddress().build$Mh2AYeg()), "BAT." + element.name());
      }

      $this$forEach$iv = ConnectModuleAddresses.values();
      $i$f$forEach = 0;
      var3 = 0;

      for (int var28 = $this$forEach$iv.length; var3 < var28; var3++) {
         Object element$iv = $this$forEach$iv[var3];
         ConnectModuleAddresses element = (ConnectModuleAddresses)element$iv;
         int $i$a$$forEach$MessagebusLogger$initEnumAddressMapping$4 = 0;
         this.addressesMap.put(KotlinBruecke.UShort_box$impl(element.getAddress().build$Mh2AYeg()), "BCM." + element.name());
      }

      $this$forEach$iv = DriveUnitAddresses.values();
      $i$f$forEach = 0;
      var3 = 0;

      for (int var29 = $this$forEach$iv.length; var3 < var29; var3++) {
         Object element$iv = $this$forEach$iv[var3];
         DriveUnitAddresses element = (DriveUnitAddresses)element$iv;
         int $i$a$$forEach$MessagebusLogger$initEnumAddressMapping$5 = 0;
         this.addressesMap.put(KotlinBruecke.UShort_box$impl(element.getAddress().build$Mh2AYeg()), "BDU." + element.name());
      }

      $this$forEach$iv = HeadUnitAddresses.values();
      $i$f$forEach = 0;
      var3 = 0;

      for (int var30 = $this$forEach$iv.length; var3 < var30; var3++) {
         Object element$iv = $this$forEach$iv[var3];
         HeadUnitAddresses element = (HeadUnitAddresses)element$iv;
         int $i$a$$forEach$MessagebusLogger$initEnumAddressMapping$6 = 0;
         this.addressesMap.put(KotlinBruecke.UShort_box$impl(element.getAddress().build$Mh2AYeg()), "BHU." + element.name());
      }

      $this$forEach$iv = RemoteControlAddresses.values();
      $i$f$forEach = 0;
      var3 = 0;

      for (int var31 = $this$forEach$iv.length; var3 < var31; var3++) {
         Object element$iv = $this$forEach$iv[var3];
         RemoteControlAddresses element = (RemoteControlAddresses)element$iv;
         int $i$a$$forEach$MessagebusLogger$initEnumAddressMapping$7 = 0;
         this.addressesMap.put(KotlinBruecke.UShort_box$impl(element.getAddress().build$Mh2AYeg()), "BRC." + element.name());
      }
   }

   public static final Channel access$getMessageQueue$p(MessagebusLogger $this) {
      return $this.messageQueue;
   }

   static {
      String var10000 = System.getenv("PROGRAMDATA");
      String[] var0 = new String[]{"BoschDiagnosticTool3\\logs"};
      Path var1 = Paths.get(var10000, var0);
      Intrinsics.checkNotNullExpressionValue(var1, "get(System.getenv(\"PROGR\u2026chDiagnosticTool3\\\\logs\")");
      logFolder = var1.toAbsolutePath().toString();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$Companion;",
            "",
            "()V",
            "CAPACITY",
            "",
            "logFileName",
            "",
            "logFolder",
            "recvPrevix",
            "sendPrefix",
            "unknownString",
            "eds-communication-bike3"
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
      f = "MessagebusLogger.kt",
      l = 167,
      i = 0,
      s = "L$1",
      n = "$this$consume$iv$iv",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.communication.bike3.messagebus.impl.MessagebusLogger$init$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class init$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      Object L$0;
      Object L$1;
      Object L$2;
      int label;
      final MessagebusLogger this$0;

      init$1(MessagebusLogger $receiver, Continuation<? super MessagebusLogger.init$1> $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
         //
         // Bytecode:
         // 000: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
         // 003: astore 14
         // 005: aload 0
         // 006: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.label I
         // 009: tableswitch 242 0 1 23 112
         // 020: aload 1
         // 021: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
         // 024: aload 0
         // 025: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger;
         // 028: invokestatic com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger.access$getMessageQueue$p (Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger;)Lkotlinx/coroutines/channels/Channel;
         // 02b: checkcast kotlinx/coroutines/channels/ReceiveChannel
         // 02e: astore 2
         // 02f: aload 0
         // 030: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.this$0 Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger;
         // 033: astore 3
         // 034: bipush 0
         // 035: istore 4
         // 037: aload 2
         // 038: astore 5
         // 03a: bipush 0
         // 03b: istore 6
         // 03d: nop
         // 03e: aconst_null
         // 03f: astore 7
         // 041: nop
         // 042: aload 5
         // 044: astore 8
         // 046: bipush 0
         // 047: istore 9
         // 049: aload 8
         // 04b: invokeinterface kotlinx/coroutines/channels/ReceiveChannel.iterator ()Lkotlinx/coroutines/channels/ChannelIterator; 1
         // 050: astore 10
         // 052: aload 10
         // 054: aload 0
         // 055: aload 0
         // 056: aload 3
         // 057: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.L$0 Ljava/lang/Object;
         // 05a: aload 0
         // 05b: aload 5
         // 05d: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.L$1 Ljava/lang/Object;
         // 060: aload 0
         // 061: aload 10
         // 063: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.L$2 Ljava/lang/Object;
         // 066: aload 0
         // 067: bipush 1
         // 068: putfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.label I
         // 06b: invokeinterface kotlinx/coroutines/channels/ChannelIterator.hasNext (Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 2
         // 070: dup
         // 071: aload 14
         // 073: if_acmpne 0a5
         // 076: aload 14
         // 078: areturn
         // 079: bipush 0
         // 07a: istore 4
         // 07c: bipush 0
         // 07d: istore 6
         // 07f: bipush 0
         // 080: istore 9
         // 082: aload 0
         // 083: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.L$2 Ljava/lang/Object;
         // 086: checkcast kotlinx/coroutines/channels/ChannelIterator
         // 089: astore 10
         // 08b: aconst_null
         // 08c: astore 7
         // 08e: aload 0
         // 08f: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.L$1 Ljava/lang/Object;
         // 092: checkcast kotlinx/coroutines/channels/ReceiveChannel
         // 095: astore 5
         // 097: aload 0
         // 098: getfield com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger$init$1.L$0 Ljava/lang/Object;
         // 09b: checkcast com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger
         // 09e: astore 3
         // 09f: nop
         // 0a0: aload 1
         // 0a1: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
         // 0a4: aload 1
         // 0a5: checkcast java/lang/Boolean
         // 0a8: invokevirtual java/lang/Boolean.booleanValue ()Z
         // 0ab: ifeq 0d6
         // 0ae: aload 10
         // 0b0: invokeinterface kotlinx/coroutines/channels/ChannelIterator.next ()Ljava/lang/Object; 1
         // 0b5: astore 11
         // 0b7: aload 11
         // 0b9: checkcast java/lang/String
         // 0bc: astore 12
         // 0be: bipush 0
         // 0bf: istore 13
         // 0c1: aload 3
         // 0c2: invokevirtual com/bosch/ebike/diagnostic/communication/bike3/messagebus/impl/MessagebusLogger.getFile ()Ljava/io/File;
         // 0c5: aload 12
         // 0c7: invokedynamic makeConcatWithConstants (Ljava/lang/String;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "\u0001\n" ]
         // 0cc: aconst_null
         // 0cd: bipush 2
         // 0ce: aconst_null
         // 0cf: invokestatic kotlinbruecke/KotlinBruecke.FilesKt_appendText$default (Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V
         // 0d2: nop
         // 0d3: goto 052
         // 0d6: nop
         // 0d7: aload 5
         // 0d9: aload 7
         // 0db: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
         // 0de: goto 0f6
         // 0e1: astore 8
         // 0e3: aload 8
         // 0e5: astore 7
         // 0e7: aload 8
         // 0e9: athrow
         // 0ea: astore 8
         // 0ec: aload 5
         // 0ee: aload 7
         // 0f0: invokestatic kotlinx/coroutines/channels/ChannelsKt.cancelConsumed (Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Throwable;)V
         // 0f3: aload 8
         // 0f5: athrow
         // 0f6: nop
         // 0f7: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
         // 0fa: areturn
         // 0fb: new java/lang/IllegalStateException
         // 0fe: dup
         // 0ff: ldc "call to 'resume' before 'invoke' with coroutine"
         // 101: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
         // 104: athrow
         // try (24 -> 47): 102 java/lang/Throwable
         // try (72 -> 98): 102 java/lang/Throwable
         // try (24 -> 47): 107 null
         // try (72 -> 98): 107 null
         // try (102 -> 107): 107 null
         // try (107 -> 108): 107 null
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new MessagebusLogger.init$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((MessagebusLogger.init$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
