package com.bosch.ebike.diagnostic.service.bes3.bike.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003JE\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u0007H\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduAssistMode;",
         "",
         "shortName",
         "",
         "longName",
         "configId",
         "configVersion",
         "",
         "availableOnBrc",
         "",
         "strength",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZI)V",
         "getAvailableOnBrc",
         "()Z",
         "getConfigId",
         "()Ljava/lang/String;",
         "getConfigVersion",
         "()I",
         "getLongName",
         "getShortName",
         "getStrength",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "copy",
         "equals",
         "other",
         "hashCode",
         "toString",
         "eds-domain-bes3"
   }
)
public final class BduAssistMode {
   @NotNull
   private final String shortName;
   @NotNull
   private final String longName;
   @NotNull
   private final String configId;
   private final int configVersion;
   private final boolean availableOnBrc;
   private final int strength;

   public BduAssistMode(@NotNull String shortName, @NotNull String longName, @NotNull String configId, int configVersion, boolean availableOnBrc, int strength) {
      super();
      Intrinsics.checkNotNullParameter(shortName, "shortName");
      Intrinsics.checkNotNullParameter(longName, "longName");
      Intrinsics.checkNotNullParameter(configId, "configId");
      this.shortName = shortName;
      this.longName = longName;
      this.configId = configId;
      this.configVersion = configVersion;
      this.availableOnBrc = availableOnBrc;
      this.strength = strength;
   }

   @NotNull
   public final String getShortName() {
      return this.shortName;
   }

   @NotNull
   public final String getLongName() {
      return this.longName;
   }

   @NotNull
   public final String getConfigId() {
      return this.configId;
   }

   public final int getConfigVersion() {
      return this.configVersion;
   }

   public final boolean getAvailableOnBrc() {
      return this.availableOnBrc;
   }

   public final int getStrength() {
      return this.strength;
   }

   @NotNull
   public final String component1() {
      return this.shortName;
   }

   @NotNull
   public final String component2() {
      return this.longName;
   }

   @NotNull
   public final String component3() {
      return this.configId;
   }

   public final int component4() {
      return this.configVersion;
   }

   public final boolean component5() {
      return this.availableOnBrc;
   }

   public final int component6() {
      return this.strength;
   }

   @NotNull
   public final BduAssistMode copy(
      @NotNull String shortName, @NotNull String longName, @NotNull String configId, int configVersion, boolean availableOnBrc, int strength
   ) {
      Intrinsics.checkNotNullParameter(shortName, "shortName");
      Intrinsics.checkNotNullParameter(longName, "longName");
      Intrinsics.checkNotNullParameter(configId, "configId");
      return new BduAssistMode(shortName, longName, configId, configVersion, availableOnBrc, strength);
   }

   public static BduAssistMode copy$default(BduAssistMode this$0, String shortName, String longName, String configId, int configVersion, boolean availableOnBrc, int strength, int mask, Object marker) {
      if ((mask & 1) != 0) {
         shortName = this$0.shortName;
      }

      if ((mask & 2) != 0) {
         longName = this$0.longName;
      }

      if ((mask & 4) != 0) {
         configId = this$0.configId;
      }

      if ((mask & 8) != 0) {
         configVersion = this$0.configVersion;
      }

      if ((mask & 16) != 0) {
         availableOnBrc = this$0.availableOnBrc;
      }

      if ((mask & 32) != 0) {
         strength = this$0.strength;
      }

      return this$0.copy(shortName, longName, configId, configVersion, availableOnBrc, strength);
   }

   @NotNull
   @Override
   public String toString() {
      return "BduAssistMode(shortName="
         + this.shortName
         + ", longName="
         + this.longName
         + ", configId="
         + this.configId
         + ", configVersion="
         + this.configVersion
         + ", availableOnBrc="
         + this.availableOnBrc
         + ", strength="
         + this.strength
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.shortName.hashCode();
      result = result * 31 + this.longName.hashCode();
      result = result * 31 + this.configId.hashCode();
      result = result * 31 + Integer.hashCode(this.configVersion);
      int resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.availableOnBrc ? 1 : 0);
      if (this.availableOnBrc) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      return result * 31 + Integer.hashCode(this.strength);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BduAssistMode otherBduAssistMode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.shortName, otherBduAssistMode.shortName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.longName, otherBduAssistMode.longName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.configId, otherBduAssistMode.configId)) {
         return false;
      } else if (this.configVersion != otherBduAssistMode.configVersion) {
         return false;
      } else {
         return this.availableOnBrc != otherBduAssistMode.availableOnBrc ? false : this.strength == otherBduAssistMode.strength;
      }
   }
}
