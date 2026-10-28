package com.bosch.ebike.diagnostic.communication.bct.bes3;

import com.bosch.ebike.diagnostic.communication.bct.bes3.query.BctCommand;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.EmptyQueryPayload;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.IntQueryPayload;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.QueryPayload;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.StringQueryPayload;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/BctBulkMessageToQueryPayload;",
         "",
         "()V",
         "map",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "message",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/BctBulkMessage;",
         "eds-communication-bct"
   }
)
@ExperimentalUnsignedTypes
public final class BctBulkMessageToQueryPayload {
   @NotNull
   public static final BctBulkMessageToQueryPayload INSTANCE = new BctBulkMessageToQueryPayload();

   private BctBulkMessageToQueryPayload() {
   }

   @NotNull
   public final QueryPayload map(@NotNull BctBulkMessage message) {
      Intrinsics.checkNotNullParameter(message, "message");
      BctCommand bctCommand = message.bctCommand();
      KClass clazz = bctCommand.getQueryPayloadClass();
      QueryPayload var10000;
      if (Intrinsics.areEqual(clazz, Reflection.getOrCreateKotlinClass(IntQueryPayload.class))) {
         var10000 = IntQueryPayload.box$impl(IntQueryPayload.constructor$impl(message.payloadAsInt()));
      } else if (Intrinsics.areEqual(clazz, Reflection.getOrCreateKotlinClass(StringQueryPayload.class))) {
         var10000 = StringQueryPayload.box$impl(StringQueryPayload.constructor$impl(message.payloadAsString()));
      } else {
         Class jClass = JvmClassMappingKt.getJavaClass(clazz);
         int $i$a$$let$BctBulkMessageToQueryPayload$map$1 = 0;
         var10000 = jClass.isEnum() ? ((QueryPayload[])jClass.getEnumConstants())[message.payloadAsInt()] : EmptyQueryPayload.INSTANCE;
         Intrinsics.checkNotNullExpressionValue(var10000, "clazz.java.let { jClass \u2026 else EmptyQueryPayload }");
      }

      return var10000;
   }
}
