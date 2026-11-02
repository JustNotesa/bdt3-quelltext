package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u00c6\u0003J-\u0010\r\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftware;",
         "",
         "bootloader",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareBootloader;",
         "firmware",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/UpdateSetsResponseAttributesSoftwareFirmware;",
         "(Ljava/util/List;Ljava/util/List;)V",
         "getBootloader",
         "()Ljava/util/List;",
         "getFirmware",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-client"
   }
)
public final class UpdateSetsResponseAttributesSoftware {
   @Nullable
   private final List<UpdateSetsResponseAttributesSoftwareBootloader> bootloader;
   @Nullable
   private final List<UpdateSetsResponseAttributesSoftwareFirmware> firmware;

   public UpdateSetsResponseAttributesSoftware(
      @Json(name = "bootloader") @Nullable List<UpdateSetsResponseAttributesSoftwareBootloader> bootloader,
      @Json(name = "firmware") @Nullable List<UpdateSetsResponseAttributesSoftwareFirmware> firmware
   ) {
      this.bootloader = bootloader;
      this.firmware = firmware;
   }

   public UpdateSetsResponseAttributesSoftware(List bootloader, List firmware, int mask, DefaultConstructorMarker marker) {
      this(
         (List)((mask & 1) != 0 ? null : bootloader),
         (List)((mask & 2) != 0 ? null : firmware)
      );
   }

   @Nullable
   public final List<UpdateSetsResponseAttributesSoftwareBootloader> getBootloader() {
      return this.bootloader;
   }

   @Nullable
   public final List<UpdateSetsResponseAttributesSoftwareFirmware> getFirmware() {
      return this.firmware;
   }

   @Nullable
   public final List<UpdateSetsResponseAttributesSoftwareBootloader> component1() {
      return this.bootloader;
   }

   @Nullable
   public final List<UpdateSetsResponseAttributesSoftwareFirmware> component2() {
      return this.firmware;
   }

   @NotNull
   public final UpdateSetsResponseAttributesSoftware copy(
      @Json(name = "bootloader") @Nullable List<UpdateSetsResponseAttributesSoftwareBootloader> bootloader,
      @Json(name = "firmware") @Nullable List<UpdateSetsResponseAttributesSoftwareFirmware> firmware
   ) {
      return new UpdateSetsResponseAttributesSoftware(bootloader, firmware);
   }

   public static UpdateSetsResponseAttributesSoftware copy$default(UpdateSetsResponseAttributesSoftware self, List bootloader, List firmware, int mask, Object marker) {
      if ((mask & 1) != 0) {
         bootloader = self.bootloader;
      }

      if ((mask & 2) != 0) {
         firmware = self.firmware;
      }

      return self.copy(bootloader, firmware);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetsResponseAttributesSoftware(bootloader=" + this.bootloader + ", firmware=" + this.firmware + ")";
   }

   @Override
   public int hashCode() {
      int result = this.bootloader == null ? 0 : this.bootloader.hashCode();
      return result * 31 + (this.firmware == null ? 0 : this.firmware.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof UpdateSetsResponseAttributesSoftware otherUpdateSetsResponseAttributesSoftware)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.bootloader, otherUpdateSetsResponseAttributesSoftware.bootloader) ? false : Intrinsics.areEqual(this.firmware, otherUpdateSetsResponseAttributesSoftware.firmware);
      }
   }

   public UpdateSetsResponseAttributesSoftware() {
      this(null, null, 3, null);
   }
}
