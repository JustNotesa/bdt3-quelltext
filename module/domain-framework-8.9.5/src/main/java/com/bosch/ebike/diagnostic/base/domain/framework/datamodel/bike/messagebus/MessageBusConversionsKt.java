package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import kotlin.Unit;
import com.bosch.ebike.bes3.messagebus.AlarmFeatureEnabledConfiguration;
import com.bosch.ebike.bes3.messagebus.Certificate;
import com.bosch.ebike.bes3.messagebus.CertificateNullable;
import com.bosch.ebike.bes3.messagebus.ModemFirmwareVersion;
import com.bosch.ebike.bes3.messagebus.ModemFirmwareVersionNullable;
import com.bosch.ebike.bes3.messagebus.ProductionLine;
import com.bosch.ebike.bes3.messagebus.ProductionPlantCode;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.TimestampNullable;
import com.bosch.ebike.bes3.messagebus.Uuid;
import com.bosch.ebike.bes3.messagebus.UuidNullable;
import com.bosch.ebike.bes3.messagebus.Certificate.Builder;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.bosch.ebike.messagebus.internal.Address;
import com.google.protobuf.ByteString;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000Z\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004\u001a\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\n\u001a\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00060\n\u001a\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\nH\u0007\u001a\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0002\u0010\u0015\u001a\n\u0010\u0016\u001a\u00020\u0017*\u00020\u0006\u001a\n\u0010\u0018\u001a\u00020\u0006*\u00020\u0017\u001a\f\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u001b\u001a\f\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u001c\u001a\n\u0010\u0019\u001a\u00020\u001c*\u00020\u001a\u00a8\u0006\u001d",
   d2 = {
         "alarmFeatureEnabledToBoolean",
         "",
         "alarmFeatureEnabled",
         "Lcom/bosch/ebike/bes3/messagebus/AlarmFeatureEnabledConfiguration;",
         "(Lcom/bosch/ebike/bes3/messagebus/AlarmFeatureEnabledConfiguration;)Ljava/lang/Boolean;",
         "modemFirmwareVersionToString",
         "",
         "modemFirmwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ModemFirmwareVersionNullable;",
         "productionLineToString",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/bes3/messagebus/ProductionLine;",
         "productionPlantCodeToString",
         "Lcom/bosch/ebike/bes3/messagebus/ProductionPlantCode;",
         "shortToAddress",
         "",
         "Lcom/bosch/ebike/messagebus/internal/Address;",
         "timeStampNullableToLong",
         "",
         "timeStampNullable",
         "Lcom/bosch/ebike/bes3/messagebus/TimestampNullable;",
         "(Lcom/bosch/ebike/bes3/messagebus/TimestampNullable;)Ljava/lang/Long;",
         "toCertificateFromHex",
         "Lcom/bosch/ebike/bes3/messagebus/CertificateNullable;",
         "toHexString",
         "toUuid",
         "Ljava/util/UUID;",
         "Lcom/bosch/ebike/bes3/messagebus/Uuid;",
         "Lcom/bosch/ebike/bes3/messagebus/UuidNullable;",
         "domain-framework"
   }
)
public final class MessageBusConversionsKt {
   @Nullable
   public static final UUID toUuid(@NotNull UuidNullable $this$toUuid) {
      Intrinsics.checkNotNullParameter($this$toUuid, "<this>");
      ByteString valueByteString = $this$toUuid.getValue().getValue();
      Intrinsics.checkNotNullExpressionValue(valueByteString, "value.value");
      Iterable $this$map$iv = valueByteString;
      Iterable $i$a$$let$MessageBusConversionsKt$toUuid$2 = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $i$a$$let$MessageBusConversionsKt$toUuid$2) {
         Byte it = (Byte)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(it);
      }

      List it = (List)destination$iv$iv;
      UUID uuid;
      if (it.isEmpty()) {
         uuid = null;
      } else {
         ByteBuffer byteBuffer = ByteBuffer.wrap(CollectionsKt.toByteArray(it));
         long high = byteBuffer.getLong();
         long low = byteBuffer.getLong();
         uuid = new UUID(high, low);
      }

      return uuid;
   }

   @Nullable
   public static final UUID toUuid(@NotNull Uuid $this$toUuid) {
      Intrinsics.checkNotNullParameter($this$toUuid, "<this>");
      ByteString valueByteString = $this$toUuid.getValue();
      UUID uuid;
      if (valueByteString != null) {
         Iterable $this$map$iv = valueByteString;
         Iterable $i$a$$let$MessageBusConversionsKt$toUuid$4 = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $i$a$$let$MessageBusConversionsKt$toUuid$4) {
            Byte it = (Byte)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(it);
         }

         List it = (List)destination$iv$iv;
         if (it.isEmpty()) {
            uuid = null;
         } else {
            ByteBuffer byteBuffer = ByteBuffer.wrap(CollectionsKt.toByteArray(it));
            long high = byteBuffer.getLong();
            long low = byteBuffer.getLong();
            uuid = new UUID(high, low);
         }
      } else {
         uuid = null;
      }

      return uuid;
   }

   @NotNull
   public static final UuidNullable toUuid(@NotNull UUID $this$toUuid) {
      Intrinsics.checkNotNullParameter($this$toUuid, "<this>");
      ByteBuffer bytes = ConversionsKt.toByteBuffer($this$toUuid);
      UuidNullable uuidNullable = UuidNullable.newBuilder().setValue(Uuid.newBuilder().setValue(ByteString.copyFrom(bytes)).build()).build();
      Intrinsics.checkNotNullExpressionValue(uuidNullable, "newBuilder().setValue(Uu\u2026(bytes)).build()).build()");
      return uuidNullable;
   }

   @NotNull
   public static final String toHexString(@NotNull CertificateNullable $this$toHexString) {
      Intrinsics.checkNotNullParameter($this$toHexString, "<this>");
      ByteString valueByteString = $this$toHexString.getValue().getValue();
      byte[] valueBytes = valueByteString != null ? valueByteString.toByteArray() : null;
      byte[] bytesRaw;
      if (valueBytes == null) {
         String emptyString = "";
         bytesRaw = emptyString.getBytes(Charsets.UTF_8);
         Intrinsics.checkNotNullExpressionValue(bytesRaw, "this as java.lang.String).getBytes(charset)");
      } else {
         bytesRaw = valueBytes;
      }

      byte[] bytes = bytesRaw;
      String hexString = Hex.encodeHexString(bytes);
      Intrinsics.checkNotNullExpressionValue(hexString, "encodeHexString(bytes)");
      return hexString;
   }

   @NotNull
   public static final CertificateNullable toCertificateFromHex(@NotNull String $this$toCertificateFromHex) {
      Intrinsics.checkNotNullParameter($this$toCertificateFromHex, "<this>");
      // Kotlin kennt keine geprüften Ausnahmen: DecoderException unverändert weiterwerfen (sneakyThrow)
      byte[] decodedBytes;
      try {
         decodedBytes = Hex.decodeHex($this$toCertificateFromHex);
      } catch (org.apache.commons.codec.DecoderException e) {
         throw sneakyThrow(e);
      }

      ByteString byteString = ByteString.copyFrom(decodedBytes);
      Builder certificate = Certificate.newBuilder().setValue(byteString);
      CertificateNullable certificateNullable = CertificateNullable.newBuilder().setValue(certificate).build();
      Intrinsics.checkNotNullExpressionValue(certificateNullable, "newBuilder().setValue(certificate).build()");
      return certificateNullable;
   }

   @ExperimentalUnsignedTypes
   @NotNull
   public static final Function1<Short, Address> shortToAddress() {
      return MessageBusConversionsKt.shortToAddress$1.INSTANCE;
   }

   @NotNull
   public static final Function1<ProductionPlantCode, String> productionPlantCodeToString() {
      return MessageBusConversionsKt.productionPlantCodeToString$1.INSTANCE;
   }

   @NotNull
   public static final Function1<ProductionLine, String> productionLineToString() {
      return MessageBusConversionsKt.productionLineToString$1.INSTANCE;
   }

   @Nullable
   public static final Long timeStampNullableToLong(@Nullable TimestampNullable timeStampNullable) {
      if (timeStampNullable != null) {
         Timestamp timestamp = timeStampNullable.getValue();
         if (timestamp != null) {
            return timestamp.getValue();
         }
      }

      return null;
   }

   @Nullable
   public static final Boolean alarmFeatureEnabledToBoolean(@Nullable AlarmFeatureEnabledConfiguration alarmFeatureEnabled) {
      return alarmFeatureEnabled != null ? alarmFeatureEnabled.getAlarmFeatureEnabled() : null;
   }

   @Nullable
   public static final String modemFirmwareVersionToString(@Nullable ModemFirmwareVersionNullable modemFirmwareVersion) {
      if (modemFirmwareVersion != null) {
         ModemFirmwareVersion firmwareVersion = modemFirmwareVersion.getValue();
         if (firmwareVersion != null) {
            return firmwareVersion.getValue();
         }
      }

      return null;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "Lcom/bosch/ebike/bes3/messagebus/ProductionLine;", "invoke"}
   )
   static final class productionLineToString$1 extends Lambda<String> implements Function1<ProductionLine, String> {
      public static final MessageBusConversionsKt.productionLineToString$1 INSTANCE = new MessageBusConversionsKt.productionLineToString$1();

      productionLineToString$1() {
         super(1);
      }

      public final String invoke(@NotNull ProductionLine it) {
         Intrinsics.checkNotNullParameter(it, "it");
         String value = it.getValue();
         Intrinsics.checkNotNullExpressionValue(value, "it.value");
         return value;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "Lcom/bosch/ebike/bes3/messagebus/ProductionPlantCode;", "invoke"}
   )
   static final class productionPlantCodeToString$1 extends Lambda<String> implements Function1<ProductionPlantCode, String> {
      public static final MessageBusConversionsKt.productionPlantCodeToString$1 INSTANCE = new MessageBusConversionsKt.productionPlantCodeToString$1();

      productionPlantCodeToString$1() {
         super(1);
      }

      public final String invoke(@NotNull ProductionPlantCode it) {
         Intrinsics.checkNotNullParameter(it, "it");
         String value = it.getValue();
         Intrinsics.checkNotNullExpressionValue(value, "it.value");
         return value;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\n\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/messagebus/internal/Address;", "it", "", "invoke"}
   )
   static final class shortToAddress$1 extends Lambda implements Function1 {
      public static final MessageBusConversionsKt.shortToAddress$1 INSTANCE = new MessageBusConversionsKt.shortToAddress$1();

      shortToAddress$1() {
         super(1);
      }

      @NotNull
      public final Address invoke(short it) {
         return Address.Companion.fromRawAddress$xj2QHRw(KotlinBruecke.UShort_constructor$impl(it));
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         return this.invoke(((Number)p1).shortValue());
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
