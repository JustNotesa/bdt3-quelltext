package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0096\u0002J\b\u0010\u000b\u001a\u00020\fH\u0016\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfoBes2;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;)V",
         "equals",
         "",
         "other",
         "",
         "toString",
         "",
         "domain-bike"
   }
)
public final class BikeUpdateComponentInfoBes2 extends BikeUpdateComponentInfo {
   public BikeUpdateComponentInfoBes2(@NotNull EConnectedState connectedState, @NotNull TYPE_VARIANT typeVariant) {
      super(connectedState, typeVariant, null);
      Intrinsics.checkNotNullParameter(connectedState, "connectedState");
      Intrinsics.checkNotNullParameter(typeVariant, "typeVariant");
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof BikeUpdateComponentInfoBes2) ? false : super.equals(other);
      }
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeUpdateComponentInfoBes2() " + super.toString();
   }
}
