package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumType.DownloadRequestReturnEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadRequestReturn;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/DownloadRequestReturnConverter;",
         "",
         "()V",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadRequestReturn;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/DownloadRequestReturnEnumType$DownloadRequestReturnEnum;",
         "eds-adapter-bes3"
   }
)
public final class DownloadRequestReturnConverter {
   @NotNull
   public static final DownloadRequestReturnConverter INSTANCE = new DownloadRequestReturnConverter();

   private DownloadRequestReturnConverter() {
   }

   @NotNull
   public final DownloadRequestReturn fromMessageBus(@NotNull DownloadRequestReturnEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (DownloadRequestReturnConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> DownloadRequestReturn.ACCEPTED;
         case 2 -> DownloadRequestReturn.NOT_ACCEPTED;
         case 3 -> DownloadRequestReturn.ALREADY_AVAILABLE;
         case 4 -> DownloadRequestReturn.NOT_ACCEPTED;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumType.DownloadRequestReturnEnum.values().length];
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumType.DownloadRequestReturnEnum.ACCEPTED.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumType.DownloadRequestReturnEnum.NOT_ACCEPTED.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumType.DownloadRequestReturnEnum.ALREADY_AVAILABLE.ordinal()] = 3;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumType.DownloadRequestReturnEnum.UNRECOGNIZED.ordinal()] = 4;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
