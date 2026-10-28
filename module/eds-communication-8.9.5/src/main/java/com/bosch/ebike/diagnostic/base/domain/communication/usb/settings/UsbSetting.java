package com.bosch.ebike.diagnostic.base.domain.communication.usb.settings;

import com.bosch.ebike.diagnostic.common.common.settings.SettingBase;
import com.bosch.ebike.diagnostic.common.common.settings.impl.SettingName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/settings/UsbSetting;", "", "()V", "Companion", "eds-communication"}
)
public final class UsbSetting {
   @NotNull
   public static final UsbSetting.Companion Companion = new UsbSetting.Companion(null);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> detectBrcInBootloaderAsBct = SettingBase.Companion.mkBool(SettingName.DETECT_BRC_IN_BOOTLOADER_AS_BCT, false);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/settings/UsbSetting$Companion;",
            "",
            "()V",
            "detectBrcInBootloaderAsBct",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "eds-communication"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
