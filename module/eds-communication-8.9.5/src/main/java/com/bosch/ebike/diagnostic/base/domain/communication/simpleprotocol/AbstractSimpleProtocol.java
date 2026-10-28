package com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol;

import kotlin.ExperimentalStdlibApi;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B7\b\u0004\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00010\u0006\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u000fR\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/AbstractSimpleProtocol;",
         "Q",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage;",
         "R",
         "",
         "queryMapper",
         "Lkotlin/Function1;",
         "",
         "transport",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;",
         "responseMapper",
         "(Lkotlin/jvm/functions/Function1;Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;Lkotlin/jvm/functions/Function1;)V",
         "composed",
         "send",
         "query",
         "(Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage;)Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage;",
         "eds-communication"
   }
)
@ExperimentalUnsignedTypes
@ExperimentalStdlibApi
public abstract class AbstractSimpleProtocol<Q extends BulkMessage, R extends BulkMessage> {
   @NotNull
   private final Function1<Q, R> composed;

   protected AbstractSimpleProtocol(
      @NotNull Function1<? super Q, byte[]> queryMapper, @NotNull SimpleProtocolTransport transport, @NotNull Function1<byte[], ? extends R> responseMapper
   ) {
      super();
      Intrinsics.checkNotNullParameter(queryMapper, "queryMapper");
      Intrinsics.checkNotNullParameter(transport, "transport");
      Intrinsics.checkNotNullParameter(responseMapper, "responseMapper");
      this.composed = new AbstractSimpleProtocol.$1<>(responseMapper, transport, queryMapper);
   }

   @NotNull
   public final synchronized R send(@NotNull Q query) {
      Intrinsics.checkNotNullParameter(query, "query");
      return this.composed.invoke((Q)query);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\b\b\u0001\u0010\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "R",
            "Q",
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage;",
            "it",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage;)Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/BulkMessage;"
      }
   )
   static final class $1<Q extends BulkMessage, R extends BulkMessage> extends Lambda implements Function1<Q, R> {
      final Function1<byte[], R> $responseMapper;
      final SimpleProtocolTransport $transport;
      final Function1<Q, byte[]> $queryMapper;

      $1(Function1<byte[], ? extends R> $responseMapper, SimpleProtocolTransport $transport, Function1<? super Q, byte[]> $queryMapper) {
         super(1);
         this.$responseMapper = $responseMapper;
         this.$transport = $transport;
         this.$queryMapper = $queryMapper;
      }

      @NotNull
      public final R invoke(@NotNull Q it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.$responseMapper.invoke(this.$transport.send(this.$queryMapper.invoke((Q)it)));
      }
   }
}
