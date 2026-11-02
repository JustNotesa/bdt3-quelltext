package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadStatus;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/DownloadStatusConverter;",
         "",
         "()V",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadStatus;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/DownloadStatusEnumType$DownloadStatusEnum;",
         "eds-adapter-bes3"
   }
)
public final class DownloadStatusConverter {
   @NotNull
   public static final DownloadStatusConverter INSTANCE = new DownloadStatusConverter();

   private DownloadStatusConverter() {
   }

   @Nullable
   public final DownloadStatus fromMessageBus(@NotNull DownloadStatusEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (DownloadStatusConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> DownloadStatus.NEVER_DOWNLOADED_OR_CALLED_CANCEL;
         case 2 -> DownloadStatus.DOWNLOADS_PENDING;
         case 3 -> DownloadStatus.LAST_DOWNLOAD_SUCCESSFUL;
         case 4 -> DownloadStatus.RESOURCE_INVALID;
         case 5 -> DownloadStatus.FILESYSTEM_ERROR;
         case 6 -> DownloadStatus.FILESYSTEM_CORRUPTED;
         case 7 -> DownloadStatus.LAST_DOWNLOAD_FAILED;
         case 8 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.values().length];
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.NEVER_DOWNLOADED_OR_CALLED_CANCEL.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.DOWNLOADS_PENDING.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.LAST_DOWNLOAD_SUCCESSFUL.ordinal()] = 3;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.RESOURCE_INVALID.ordinal()] = 4;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.FILESYSTEM_ERROR.ordinal()] = 5;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.FILESYSTEM_CORRUPTED.ordinal()] = 6;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.LAST_DOWNLOAD_FAILED.ordinal()] = 7;
         enumSwitchMapping[com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum.UNRECOGNIZED.ordinal()] = 8;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
