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
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J)\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/SetStepTestResultParams;",
         "",
         "stepId",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepId;",
         "stepResult",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepResult;",
         "deviceId",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepId;Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepResult;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;)V",
         "getDeviceId",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "getStepId",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepId;",
         "getStepResult",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepResult;",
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
         "",
         "bdp-domain"
   }
)
public final class SetStepTestResultParams {
   @NotNull
   private final ActuatorTestStepId stepId;
   @NotNull
   private final ActuatorTestStepResult stepResult;
   @Nullable
   private final DeviceIdentifier deviceId;

   public SetStepTestResultParams(@NotNull ActuatorTestStepId stepId, @NotNull ActuatorTestStepResult stepResult, @Nullable DeviceIdentifier deviceId) {
      super();
      Intrinsics.checkNotNullParameter(stepId, "stepId");
      Intrinsics.checkNotNullParameter(stepResult, "stepResult");
      this.stepId = stepId;
      this.stepResult = stepResult;
      this.deviceId = deviceId;
   }

   public SetStepTestResultParams(ActuatorTestStepId stepId, ActuatorTestStepResult stepResult, DeviceIdentifier deviceId, int mask, DefaultConstructorMarker marker) {
      this(stepId, stepResult, ((mask & 4) != 0 ? null : deviceId));
   }

   @NotNull
   public final ActuatorTestStepId getStepId() {
      return this.stepId;
   }

   @NotNull
   public final ActuatorTestStepResult getStepResult() {
      return this.stepResult;
   }

   @Nullable
   public final DeviceIdentifier getDeviceId() {
      return this.deviceId;
   }

   @NotNull
   public final ActuatorTestStepId component1() {
      return this.stepId;
   }

   @NotNull
   public final ActuatorTestStepResult component2() {
      return this.stepResult;
   }

   @Nullable
   public final DeviceIdentifier component3() {
      return this.deviceId;
   }

   @NotNull
   public final SetStepTestResultParams copy(
      @NotNull ActuatorTestStepId stepId, @NotNull ActuatorTestStepResult stepResult, @Nullable DeviceIdentifier deviceId
   ) {
      Intrinsics.checkNotNullParameter(stepId, "stepId");
      Intrinsics.checkNotNullParameter(stepResult, "stepResult");
      return new SetStepTestResultParams(stepId, stepResult, deviceId);
   }

   public static SetStepTestResultParams copy$default(
      SetStepTestResultParams this$0, ActuatorTestStepId stepId, ActuatorTestStepResult stepResult, DeviceIdentifier deviceId, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         stepId = this$0.stepId;
      }

      if ((mask & 2) != 0) {
         stepResult = this$0.stepResult;
      }

      if ((mask & 4) != 0) {
         deviceId = this$0.deviceId;
      }

      return this$0.copy(stepId, stepResult, deviceId);
   }

   @NotNull
   @Override
   public String toString() {
      return "SetStepTestResultParams(stepId=" + this.stepId + ", stepResult=" + this.stepResult + ", deviceId=" + this.deviceId + ")";
   }

   @Override
   public int hashCode() {
      int result = this.stepId.hashCode();
      result = result * 31 + this.stepResult.hashCode();
      return result * 31 + (this.deviceId == null ? 0 : this.deviceId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof SetStepTestResultParams otherParams)) {
         return false;
      } else if (this.stepId != otherParams.stepId) {
         return false;
      } else {
         return this.stepResult != otherParams.stepResult ? false : Intrinsics.areEqual(this.deviceId, otherParams.deviceId);
      }
   }
}
