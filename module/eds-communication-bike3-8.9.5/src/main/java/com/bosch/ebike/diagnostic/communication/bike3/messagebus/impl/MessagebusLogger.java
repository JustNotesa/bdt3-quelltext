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
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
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
         // Kotlin kennt keine geprüften Ausnahmen: print(...) wirft InvalidProtocolBufferException
         // unverändert weiter (wie im Bytecode, das keine Exception-Tabelle hat)
         try {
            var10000 = this.protobufPrinter.print((MessageOrBuilder)payload);
         } catch (com.google.protobuf.InvalidProtocolBufferException $e) {
            throw MessagebusLogger.<RuntimeException>sneakyThrow($e);
         }

         Intrinsics.checkNotNullExpressionValue(var10000, "protobufPrinter.print(payload)");
      } else {
         var10000 = payload.toString();
      }

      return var10000;
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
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

      init$1(MessagebusLogger $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object param1) {
         // REKONSTRUIERT aus Bytecode (Vineflower: "Couldn't be decompiled").
         // Kotlin-Quelle sinngemäß (lokale suspend-Funktion "consume" aus init()):
         //   private suspend fun consume() {
         //      val channel = messageQueue as ReceiveChannel<String>
         //      var cause: Throwable? = null
         //      try {
         //         for (message in channel) { file.appendText("$message\n") }
         //      } catch (e: Throwable) {
         //         cause = e
         //         throw e
         //      } finally {
         //         channel.cancelConsumed(cause)
         //      }
         //   }
         // Zustände: label 0 = Start, label 1 = nach ChannelIterator.hasNext (Fortsetzung).
         // Bytecode: try-Bereich 65..112 und 159..215; Handler 225 merkt die Ursache (var7) und
         // wirft weiter, Handler 234 ("finally") ruft cancelConsumed(channel, cause) und wirft erneut.
         // Normaler Abschluss (hasNext == false): cancelConsumed(channel, null), dann Unit.INSTANCE.
         // Die Rückgabe von COROUTINE_SUSPENDED (Offset 118..120) liegt außerhalb des try-Bereichs
         // und läuft daher NICHT durch cancelConsumed – daher das Flag $suspended.
         Object var14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ReceiveChannel<String> channel;
         ChannelIterator<String> iterator = null;
         MessagebusLogger self;
         Object hasNext = null;
         boolean resumed = false;

         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure(param1);
               channel = (ReceiveChannel<String>)MessagebusLogger.access$getMessageQueue$p(this.this$0);
               self = this.this$0;
               break;
            case 1:
               iterator = (ChannelIterator<String>)this.L$2;
               channel = (ReceiveChannel<String>)this.L$1;
               self = (MessagebusLogger)this.L$0;
               resumed = true;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Throwable cause = null;
         boolean $suspended = false;

         try {
            if (resumed) {
               ResultKt.throwOnFailure(param1);
               hasNext = param1;
            } else {
               iterator = channel.iterator();
            }

            while (true) {
               if (!resumed) {
                  this.L$0 = self;
                  this.L$1 = channel;
                  this.L$2 = iterator;
                  this.label = 1;
                  hasNext = iterator.hasNext(this);

                  if (hasNext == var14) {
                     $suspended = true;
                     break;
                  }
               }

               resumed = false;

               if (!((Boolean)hasNext)) {
                  break;
               }

               String message = iterator.next();
               KotlinBruecke.FilesKt_appendText$default(self.getFile(), message + "\n", null, 2, null);
            }
         } catch (Throwable e) {
            cause = e;
            throw e;
         } finally {
            if (!$suspended) {
               ChannelsKt.cancelConsumed(channel, cause);
            }
         }

         if ($suspended) {
            return var14;
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new MessagebusLogger.init$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((MessagebusLogger.init$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
