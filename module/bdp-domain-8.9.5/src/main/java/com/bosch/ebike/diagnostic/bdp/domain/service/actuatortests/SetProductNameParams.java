package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/SetProductNameParams;",
         "",
         "testId",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "componentName",
         "",
         "deviceId",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;)V",
         "getComponentName",
         "()Ljava/lang/String;",
         "getDeviceId",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "getTestId",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-domain"
   }
)
public final class SetProductNameParams {
   @NotNull
   private final ActuatorTestId testId;
   @Nullable
   private final String componentName;
   @Nullable
   private final DeviceIdentifier deviceId;

   public SetProductNameParams(@NotNull ActuatorTestId testId, @Nullable String componentName, @Nullable DeviceIdentifier deviceId) {
      super();
      Intrinsics.checkNotNullParameter(testId, "testId");
      this.testId = testId;
      this.componentName = componentName;
      this.deviceId = deviceId;
   }

   public SetProductNameParams(ActuatorTestId testId, String componentName, DeviceIdentifier deviceId, int mask, DefaultConstructorMarker marker) {
      this(testId, componentName, ((mask & 4) != 0 ? null : deviceId));
   }

   @NotNull
   public final ActuatorTestId getTestId() {
      return this.testId;
   }

   @Nullable
   public final String getComponentName() {
      return this.componentName;
   }

   @Nullable
   public final DeviceIdentifier getDeviceId() {
      return this.deviceId;
   }

   @NotNull
   public final ActuatorTestId component1() {
      return this.testId;
   }

   @Nullable
   public final String component2() {
      return this.componentName;
   }

   @Nullable
   public final DeviceIdentifier component3() {
      return this.deviceId;
   }

   @NotNull
   public final SetProductNameParams copy(@NotNull ActuatorTestId testId, @Nullable String componentName, @Nullable DeviceIdentifier deviceId) {
      Intrinsics.checkNotNullParameter(testId, "testId");
      return new SetProductNameParams(testId, componentName, deviceId);
   }

   public static SetProductNameParams copy$default(SetProductNameParams this$0, ActuatorTestId testId, String componentName, DeviceIdentifier deviceId, int mask, Object marker) {
      if ((mask & 1) != 0) {
         testId = this$0.testId;
      }

      if ((mask & 2) != 0) {
         componentName = this$0.componentName;
      }

      if ((mask & 4) != 0) {
         deviceId = this$0.deviceId;
      }

      return this$0.copy(testId, componentName, deviceId);
   }

   @NotNull
   @Override
   public String toString() {
      return "SetProductNameParams(testId=" + this.testId + ", componentName=" + this.componentName + ", deviceId=" + this.deviceId + ")";
   }

   @Override
   public int hashCode() {
      int result = this.testId.hashCode();
      result = result * 31 + (this.componentName == null ? 0 : this.componentName.hashCode());
      return result * 31 + (this.deviceId == null ? 0 : this.deviceId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SetProductNameParams otherParams)) {
         return false;
      } else if (this.testId != otherParams.testId) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.componentName, otherParams.componentName) ? false : Intrinsics.areEqual(this.deviceId, otherParams.deviceId);
      }
   }
}
