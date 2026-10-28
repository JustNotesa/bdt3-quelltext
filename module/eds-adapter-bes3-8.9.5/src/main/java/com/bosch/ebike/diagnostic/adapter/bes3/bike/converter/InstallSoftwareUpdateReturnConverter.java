package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateReturnEnumType.InstallSoftwareUpdateReturnEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.InstallSoftwareUpdateReturn;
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
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/InstallSoftwareUpdateReturnConverter;",
         "",
         "()V",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/InstallSoftwareUpdateReturn;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/InstallSoftwareUpdateReturnEnumType$InstallSoftwareUpdateReturnEnum;",
         "eds-adapter-bes3"
   }
)
public final class InstallSoftwareUpdateReturnConverter {
   @NotNull
   public static final InstallSoftwareUpdateReturnConverter INSTANCE = new InstallSoftwareUpdateReturnConverter();

   private InstallSoftwareUpdateReturnConverter() {
   }

   @Nullable
   public final InstallSoftwareUpdateReturn fromMessageBus(@NotNull InstallSoftwareUpdateReturnEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (InstallSoftwareUpdateReturnConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> InstallSoftwareUpdateReturn.INSTALLATION_STARTED;
         case 2 -> InstallSoftwareUpdateReturn.NO_CONTAINER_AVAILABLE;
         case 3 -> InstallSoftwareUpdateReturn.SOFTWARE_VERSION_CHECK_FAILED;
         case 4 -> InstallSoftwareUpdateReturn.HARDWARE_SOFTWARE_VERSION_CHECK_FAILED;
         case 5 -> InstallSoftwareUpdateReturn.BOOTLOADER_SOFTWARE_VERSION_CHECK_FAILED;
         case 6 -> InstallSoftwareUpdateReturn.SOFTWARE_INSTALLATION_STATE_PRECONDITIONS_UNFULFILLED;
         case 7 -> InstallSoftwareUpdateReturn.CONTAINER_NOT_READABLE;
         case 8 -> InstallSoftwareUpdateReturn.SOFTWARE_UPDATE_COMPONENT_INFORMATION_NOT_READY;
         case 9 -> InstallSoftwareUpdateReturn.UPDATE_PLAN_INCONSISTENT;
         case 10 -> InstallSoftwareUpdateReturn.SOFTWARE_UPDATE_COMPONENT_INFO_NOT_RECENTLY_UPDATED;
         case 11 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }
}
