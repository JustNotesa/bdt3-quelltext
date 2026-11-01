package com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol;

import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import java.util.Arrays;
import java.util.UUID;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bB\u0018\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u0006\u0010\u0011\u001a\u00020\u0007J\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u0015\u001a\u00020\u0016\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\b\u0010\u001b\u001a\u00020\u0014H\u0016R\u001c\u0010\t\u001a\u00020\n\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage;",
         "",
         "commandId",
         "",
         "isError",
         "",
         "payload",
         "",
         "(IZ[B)V",
         "header",
         "Lkotlin/UByte;",
         "(B[BLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "getHeader-w2LRezQ",
         "()B",
         "B",
         "getPayload",
         "()[B",
         "bytes",
         "payloadAsInt",
         "payloadAsString",
         "",
         "payloadAsUInt",
         "Lkotlin/UInt;",
         "payloadAsUInt-pVg5ArA",
         "()I",
         "payloadAsUuid",
         "Ljava/util/UUID;",
         "toString",
         "Companion",
         "eds-communication"
   }
)
@ExperimentalUnsignedTypes
public class BulkMessage {
   @NotNull
   public static final BulkMessage.Companion Companion = new BulkMessage.Companion(null);
   private final byte header;
   @NotNull
   private final byte[] payload;

   private BulkMessage(byte header, byte[] payload) {
      this.header = header;
      this.payload = payload;
   }

   public final byte getHeader$w2LRezQ() {
      return this.header;
   }

   @NotNull
   public final byte[] getPayload() {
      return this.payload;
   }

   public BulkMessage(int commandId, boolean isError, @NotNull byte[] payload) {
      this(generateHeader$Iymvxus(commandId, isError), payload, null);
      Intrinsics.checkNotNullParameter(payload, "payload");
   }

   public final int commandId() {
      return SimpleProtocolUtilsKt.extractLsbs$0ky7B_Q(this.header, 7);
   }

   public final boolean isError() {
      return SimpleProtocolUtilsKt.isMsbSet$7apg3OU(this.header);
   }

   @NotNull
   public final String payloadAsString() {
      String payloadString = new String(this.payload, Charsets.UTF_8);
      char[] trimChars = new char[]{'\u0000'};
      return StringsKt.trim(payloadString, trimChars);
   }

   public final int payloadAsInt() {
      return ConversionsKt.byteArrayToInt$default(this.payload, null, 2, null);
   }

   public final int payloadAsUInt$pVg5ArA() {
      return ConversionsKt.byteArrayToUInt$default(this.payload, null, 2, null);
   }

   @NotNull
   public final UUID payloadAsUuid() {
      return ConversionsKt.byteArrayToUuid(this.payload);
   }

   @NotNull
   public final byte[] bytes() {
      int index = 0;
      byte[] headerBytes = new byte[1];

      while (index < 1) {
         int storeIndex = index;
         headerBytes[storeIndex] = this.header;
         index++;
      }

      return ArraysKt.plus(headerBytes, this.payload);
   }

   @NotNull
   @Override
   public String toString() {
      String className = this.getClass().getSimpleName();
      String headerText = KotlinBruecke.UByte_toString$impl(this.header);
      String payloadText = Arrays.toString(this.payload);
      Intrinsics.checkNotNullExpressionValue(payloadText, "toString(this)");
      return className + "(header=" + headerText + ", payload=" + payloadText + ")";
   }

   @JvmStatic
   protected static final byte generateHeader$Iymvxus(int commandId, boolean isError) {
      return Companion.generateHeader$Iymvxus(commandId, isError);
   }

   public BulkMessage(byte header, byte[] payload, DefaultConstructorMarker $constructor_marker) {
      this(header, payload);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0005\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\b\t\u0010\n\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage$Companion;",
            "",
            "()V",
            "generateHeader",
            "Lkotlin/UByte;",
            "commandId",
            "",
            "isError",
            "",
            "generateHeader-Iymvxus",
            "(IZ)B",
            "eds-communication"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      protected final byte generateHeader$Iymvxus(int commandId, boolean isError) {
         if (commandId <= 127 && commandId >= 0) {
            byte it = KotlinBruecke.UByte_constructor$impl((byte)commandId);
            return isError ? ConversionsKt.setMSB$7apg3OU(it) : it;
         } else {
            throw new IllegalArgumentException("Only commands between 0 and 127 are allowed");
         }
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
