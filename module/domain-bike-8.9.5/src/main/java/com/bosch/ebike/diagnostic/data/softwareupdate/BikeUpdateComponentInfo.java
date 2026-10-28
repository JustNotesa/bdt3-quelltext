package com.bosch.ebike.diagnostic.data.softwareupdate;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0001\u0002\u0012\u0013\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "",
         "connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;)V",
         "getConnectedState",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfoBes2;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfoBes3;",
         "domain-bike"
   }
)
public abstract sealed class BikeUpdateComponentInfo permits BikeUpdateComponentInfoBes2, BikeUpdateComponentInfoBes3 {
   @NotNull
   private final EConnectedState connectedState;
   @NotNull
   private final TYPE_VARIANT typeVariant;

   private BikeUpdateComponentInfo(EConnectedState connectedState, TYPE_VARIANT typeVariant) {
      this.connectedState = connectedState;
      this.typeVariant = typeVariant;
   }

   @NotNull
   public final EConnectedState getConnectedState() {
      return this.connectedState;
   }

   @NotNull
   public final TYPE_VARIANT getTypeVariant() {
      return this.typeVariant;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof BikeUpdateComponentInfo)) {
         return false;
      } else {
         return this.connectedState != ((BikeUpdateComponentInfo)other).connectedState
            ? false
            : this.typeVariant == ((BikeUpdateComponentInfo)other).typeVariant;
      }
   }

   @Override
   public int hashCode() {
      int result = this.connectedState.hashCode();
      return 31 * result + this.typeVariant.hashCode();
   }

   @NotNull
   @Override
   public String toString() {
      return "BikeUpdateComponentInfo(connectedState=" + this.connectedState + ", typeVariant=" + this.typeVariant + ")";
   }

   public BikeUpdateComponentInfo(EConnectedState connectedState, TYPE_VARIANT typeVariant, DefaultConstructorMarker $constructor_marker) {
      this(connectedState, typeVariant);
   }
}
