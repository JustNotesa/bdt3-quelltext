package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ForceFlashController;",
         "",
         "setForceFlashMode",
         "",
         "newValue",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ForceFlashController$ForceFlashMode;",
         "ForceFlashMode",
         "domain-framework"
   }
)
public interface ForceFlashController {
   void setForceFlashMode(@NotNull ForceFlashController.ForceFlashMode newValue);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/ForceFlashController$ForceFlashMode;",
            "",
            "brcForceFlashFlag",
            "",
            "(Ljava/lang/String;IZ)V",
            "getBrcForceFlashFlag",
            "()Z",
            "NONE",
            "APPLICATION",
            "BOOTLOADER",
            "domain-framework"
      }
   )
   enum ForceFlashMode {
      NONE(false),
      APPLICATION(true),
      BOOTLOADER(true);

      private final boolean brcForceFlashFlag;
      private static final ForceFlashController.ForceFlashMode[] $VALUES = $values();

      ForceFlashMode(boolean brcForceFlashFlag) {
         this.brcForceFlashFlag = brcForceFlashFlag;
      }

      public final boolean getBrcForceFlashFlag() {
         return this.brcForceFlashFlag;
      }

      private static final ForceFlashController.ForceFlashMode[] $values() {
         return new ForceFlashController.ForceFlashMode[]{NONE, APPLICATION, BOOTLOADER};
      }
   }
}
