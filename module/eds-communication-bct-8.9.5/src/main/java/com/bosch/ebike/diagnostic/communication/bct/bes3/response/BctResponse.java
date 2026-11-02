package com.bosch.ebike.diagnostic.communication.bct.bes3.response;

import com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.BulkMessage;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.bosch.ebike.diagnostic.communication.bct.bes3.BctBulkMessage;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctError;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctGeneralStatus;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctIssue;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctOperationStatus;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctStatus;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.Bes3BctDatamining;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bB\u0018\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00030\rJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/BctBulkMessage;",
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
         "payloadAsBes3BctDataminig",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/Bes3BctDatamining;",
         "payloadAsIssue",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctIssue;",
         "payloadAsStatus",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctStatus;",
         "eds-communication-bct"
   }
)
@ExperimentalUnsignedTypes
public final class BctResponse extends BctBulkMessage {
   private BctResponse(byte header, byte[] payload) {
      super(header, payload, null);
   }

   public BctResponse(int commandId, boolean isError, @NotNull byte[] payload) {
      this(BulkMessage.generateHeader$Iymvxus(commandId, isError), payload, null);
      Intrinsics.checkNotNullParameter(payload, "payload");
   }

   @NotNull
   public final Bes3BctStatus payloadAsStatus() {
      Bes3BctGeneralStatus operationalStatus;
      try {
         operationalStatus = Bes3BctGeneralStatus.values()[this.getPayload()[0]];
      } catch (ArrayIndexOutOfBoundsException exception) {
         operationalStatus = Bes3BctGeneralStatus.UNKNOWN_HW_STATUS;
      }

      Bes3BctGeneralStatus generalStatus = operationalStatus;

      Bes3BctOperationStatus error;
      try {
         error = Bes3BctOperationStatus.values()[this.getPayload()[1]];
      } catch (ArrayIndexOutOfBoundsException exception) {
         error = Bes3BctOperationStatus.UNKNOWN_HW_ERROR;
      }

      Bes3BctOperationStatus operationalStatusx = error;

      Bes3BctError exception;
      try {
         exception = Bes3BctError.values()[this.getPayload()[2]];
      } catch (ArrayIndexOutOfBoundsException exceptionx) {
         exception = Bes3BctError.UNKNOWN_HW_ERROR;
      }

      Bes3BctError errorx = exception;
      return new Bes3BctStatus(generalStatus, operationalStatusx, errorx);
   }

   @NotNull
   public final Bes3BctIssue payloadAsIssue() {
      if (this.getPayload().length == 6) {
         return new Bes3BctIssue(this.getPayload());
      } else {
         throw new IllegalArgumentException("Payload size is not 6 bytes");
      }
   }

   @NotNull
   public final Pair<Bes3BctDatamining, Integer> payloadAsBes3BctDataminig() {
      if (this.getPayload().length != 5) {
         throw new IllegalArgumentException("Payload size is not 5 bytes");
      }

      Bes3BctDatamining bes3BctDataminingRaw;
      try {
         bes3BctDataminingRaw = Bes3BctDatamining.values()[this.getPayload()[0]];
      } catch (ArrayIndexOutOfBoundsException exception) {
         bes3BctDataminingRaw = Bes3BctDatamining.UNKNOWN;
      }

      Bes3BctDatamining bes3BctDatamining = bes3BctDataminingRaw;
      byte[] payloadBytes = this.getPayload();
      byte exception = 1;
      byte toIndex = 5;
      return new Pair<>(bes3BctDatamining, ConversionsKt.byteArrayToInt$default(ArraysKt.copyOfRange(payloadBytes, exception, toIndex), null, 2, null));
   }

   public BctResponse(byte header, byte[] payload, DefaultConstructorMarker $constructor_marker) {
      this(header, payload);
   }
}
