package com.bosch.ebike.diagnostic.communication.bct.bes3;

import com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.AbstractSimpleProtocol;
import com.bosch.ebike.diagnostic.base.domain.communication.simpleprotocol.SimpleProtocolTransport;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.BctQuery;
import com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse;
import com.bosch.ebike.diagnostic.communication.bct.bes3.response.BytesToBctResponseMapper;
import kotlin.ExperimentalStdlibApi;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/Bes3BctProtocol;",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/AbstractSimpleProtocol;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctQuery;",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;",
         "simpleProtocolTransport",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/communication/simpleprotocol/SimpleProtocolTransport;)V",
         "eds-communication-bct"
   }
)
@ExperimentalUnsignedTypes
@ExperimentalStdlibApi
public final class Bes3BctProtocol extends AbstractSimpleProtocol<BctQuery, BctResponse> {
   public Bes3BctProtocol(@NotNull SimpleProtocolTransport simpleProtocolTransport) {
      super(Bes3BctProtocol.$1.INSTANCE, simpleProtocolTransport, new Bes3BctProtocol.$2(BytesToBctResponseMapper.INSTANCE));
      Intrinsics.checkNotNullParameter(simpleProtocolTransport, "simpleProtocolTransport");
   }

   // REKONSTRUIERT aus Bytecode (Bes3BctProtocol$$1: Kotlin-Funktionsreferenz BctQuery::bytes, fehlte im Decompilat)
   static final class $1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 { // generisch im Original: Function1<BctQuery, byte[]>
      public static final Bes3BctProtocol.$1 INSTANCE = new Bes3BctProtocol.$1();

      $1() {
         super(1, BctQuery.class, "bytes", "bytes()[B", 0);
      }

      @NotNull
      public final byte[] invoke(@NotNull BctQuery p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return p0.bytes();
      }

      @Override
      public Object invoke(Object p1) {
         return this.invoke((BctQuery)p1);
      }
   }

   // REKONSTRUIERT aus Bytecode (Bes3BctProtocol$$2: gebundene Funktionsreferenz BytesToBctResponseMapper::map)
   static final class $2 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 { // generisch im Original: Function1<byte[], BctResponse>
      $2(Object receiver) {
         super(1, receiver, BytesToBctResponseMapper.class, "map", "map([B)Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;", 0);
      }

      @NotNull
      public final BctResponse invoke(@NotNull byte[] p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return ((BytesToBctResponseMapper)this.receiver).map(p0);
      }

      @Override
      public Object invoke(Object p1) {
         return this.invoke((byte[])p1);
      }
   }
}
