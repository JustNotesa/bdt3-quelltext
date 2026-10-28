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
      ByteString var10000 = $this$toUuid.getValue().getValue();
      Intrinsics.checkNotNullExpressionValue(var10000, "value.value");
      Iterable $this$map$iv = var10000;
      int $i$f$map = 0;
      Iterable $i$a$$let$MessageBusConversionsKt$toUuid$2 = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $i$a$$let$MessageBusConversionsKt$toUuid$2) {
         Byte it = (Byte)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$MessageBusConversionsKt$toUuid$1 = 0;
         var10.add(it);
      }

      List it = (List)destination$iv$iv;
      int $i$a$$let$MessageBusConversionsKt$toUuid$2x = 0;
      UUID var16;
      if (it.isEmpty()) {
         var16 = null;
      } else {
         ByteBuffer byteBuffer = ByteBuffer.wrap(CollectionsKt.toByteArray(it));
         long high = byteBuffer.getLong();
         long low = byteBuffer.getLong();
         var16 = new UUID(high, low);
      }

      return var16;
   }

   @Nullable
   public static final UUID toUuid(@NotNull Uuid $this$toUuid) {
      Intrinsics.checkNotNullParameter($this$toUuid, "<this>");
      ByteString var10000 = $this$toUuid.getValue();
      UUID var16;
      if (var10000 != null) {
         Iterable $this$map$iv = var10000;
         int $i$f$map = 0;
         Iterable $i$a$$let$MessageBusConversionsKt$toUuid$4 = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : $i$a$$let$MessageBusConversionsKt$toUuid$4) {
            Byte it = (Byte)item$iv$iv;
            Collection var10 = destination$iv$iv;
            int $i$a$$map$MessageBusConversionsKt$toUuid$3 = 0;
            var10.add(it);
         }

         List it = (List)destination$iv$iv;
         int $i$a$$let$MessageBusConversionsKt$toUuid$4x = 0;
         if (it.isEmpty()) {
            var16 = null;
         } else {
            ByteBuffer byteBuffer = ByteBuffer.wrap(CollectionsKt.toByteArray(it));
            long high = byteBuffer.getLong();
            long low = byteBuffer.getLong();
            var16 = new UUID(high, low);
         }
      } else {
         var16 = null;
      }

      return var16;
   }

   @NotNull
   public static final UuidNullable toUuid(@NotNull UUID $this$toUuid) {
      Intrinsics.checkNotNullParameter($this$toUuid, "<this>");
      ByteBuffer bytes = ConversionsKt.toByteBuffer($this$toUuid);
      UuidNullable var10000 = UuidNullable.newBuilder().setValue(Uuid.newBuilder().setValue(ByteString.copyFrom(bytes)).build()).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "newBuilder().setValue(Uu\u2026(bytes)).build()).build()");
      return var10000;
   }

   @NotNull
   public static final String toHexString(@NotNull CertificateNullable $this$toHexString) {
      Intrinsics.checkNotNullParameter($this$toHexString, "<this>");
      ByteString var10000 = $this$toHexString.getValue().getValue();
      byte[] var2 = var10000 != null ? var10000.toByteArray() : null;
      byte[] var4;
      if (var2 == null) {
         String var3 = "";
         var4 = var3.getBytes(Charsets.UTF_8);
         Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String).getBytes(charset)");
      } else {
         var4 = var2;
      }

      byte[] bytes = var4;
      String var5 = Hex.encodeHexString(bytes);
      Intrinsics.checkNotNullExpressionValue(var5, "encodeHexString(bytes)");
      return var5;
   }

   @NotNull
   public static final CertificateNullable toCertificateFromHex(@NotNull String $this$toCertificateFromHex) {
      Intrinsics.checkNotNullParameter($this$toCertificateFromHex, "<this>");
      // Kotlin kennt keine geprüften Ausnahmen: DecoderException unverändert weiterwerfen (sneakyThrow)
      byte[] var1;
      try {
         var1 = Hex.decodeHex($this$toCertificateFromHex);
      } catch (org.apache.commons.codec.DecoderException e) {
         throw sneakyThrow(e);
      }

      ByteString byteString = ByteString.copyFrom(var1);
      Builder certificate = Certificate.newBuilder().setValue(byteString);
      CertificateNullable var10000 = CertificateNullable.newBuilder().setValue(certificate).build();
      Intrinsics.checkNotNullExpressionValue(var10000, "newBuilder().setValue(certificate).build()");
      return var10000;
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
         Timestamp var10000 = timeStampNullable.getValue();
         if (var10000 != null) {
            return var10000.getValue();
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
         ModemFirmwareVersion var10000 = modemFirmwareVersion.getValue();
         if (var10000 != null) {
            return var10000.getValue();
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
         String var10000 = it.getValue();
         Intrinsics.checkNotNullExpressionValue(var10000, "it.value");
         return var10000;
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
         String var10000 = it.getValue();
         Intrinsics.checkNotNullExpressionValue(var10000, "it.value");
         return var10000;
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
