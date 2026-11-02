package com.bosch.ebike.diagnostic.communication.bct.bes3;

import com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.BulkMessage;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.BctCommand;
import java.util.Arrays;
import java.util.Objects;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bB\u0018\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u0006\u0010\u000e\u001a\u00020\u0003J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u0010\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/BctBulkMessage;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage;",
         "command",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctCommand;",
         "error",
         "",
         "payload",
         "",
         "(Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctCommand;Z[B)V",
         "header",
         "Lkotlin/UByte;",
         "(B[BLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "LOGGER",
         "Lorg/slf4j/Logger;",
         "bctCommand",
         "equals",
         "other",
         "",
         "hashCode",
         "",
         "eds-communication-bct"
   }
)
@ExperimentalUnsignedTypes
public class BctBulkMessage extends BulkMessage {
   @JvmField
   @NotNull
   public final Logger LOGGER;

   private BctBulkMessage(byte header, byte[] payload) {
      super(header, payload, null);
      Logger logger = LoggerFactory.getLogger(BctBulkMessage.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(BctBulkMessage::class.java)");
      this.LOGGER = logger;
   }

   public BctBulkMessage(@NotNull BctCommand command, boolean error, @NotNull byte[] payload) {
      this(BulkMessage.generateHeader$Iymvxus(command.ordinal(), error), payload, null);
      Intrinsics.checkNotNullParameter(command, "command");
      Intrinsics.checkNotNullParameter(payload, "payload");
   }

   @NotNull
   public final BctCommand bctCommand() {
      BctCommand[] values = BctCommand.values();
      int commandId = this.commandId();
      BctCommand command;
      if (commandId < values.length - 1) {
         command = values[commandId];
      } else {
         this.LOGGER.error("CommandId : " + commandId + " not found, thus returning BctCommand.UNKNOWN");
         command = BctCommand.UNKNOWN;
      }

      return command;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof BctBulkMessage)
            ? false
            : this.getHeader$w2LRezQ() == ((BctBulkMessage)other).getHeader$w2LRezQ() && Arrays.equals(this.getPayload(), ((BctBulkMessage)other).getPayload());
      }
   }

   @Override
   public int hashCode() {
      Object[] hashArguments = new Object[]{KotlinBruecke.UByte_box$impl(this.getHeader$w2LRezQ()), Arrays.hashCode(this.getPayload())};
      return Objects.hash(hashArguments);
   }

   public BctBulkMessage(byte header, byte[] payload, DefaultConstructorMarker $constructor_marker) {
      this(header, payload);
   }
}
