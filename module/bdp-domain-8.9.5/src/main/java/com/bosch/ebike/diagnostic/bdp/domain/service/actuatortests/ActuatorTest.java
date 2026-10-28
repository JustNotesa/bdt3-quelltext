package com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.DeviceIdentifier;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IdentityDeviceIdentifier;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u00c6\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\b\u0010!\u001a\u00020\"H\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTest;",
         "",
         "id",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "stepIds",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStepId;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "deviceId",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "(Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;Ljava/util/List;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;)V",
         "getDeviceId",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/DeviceIdentifier;",
         "getId",
         "()Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestId;",
         "getStepIds",
         "()Ljava/util/List;",
         "steps",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/actuatortests/ActuatorTestStep;",
         "getSteps",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "component1",
         "component2",
         "component3",
         "component4",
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
public final class ActuatorTest {
   @NotNull
   private final ActuatorTestId id;
   @NotNull
   private final List<ActuatorTestStepId> stepIds;
   @Nullable
   private final TYPE_VARIANT typeVariant;
   @Nullable
   private final DeviceIdentifier deviceId;
   @NotNull
   private final List<ActuatorTestStep> steps;

   @JvmOverloads
   public ActuatorTest(
      @NotNull ActuatorTestId id, @NotNull List<? extends ActuatorTestStepId> stepIds, @Nullable TYPE_VARIANT typeVariant, @Nullable DeviceIdentifier deviceId
   ) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(stepIds, "stepIds");
      this.id = id;
      this.stepIds = stepIds;
      this.typeVariant = typeVariant;
      this.deviceId = deviceId;
      Iterable $this$map$iv = this.stepIds;
      ActuatorTest var14 = this;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         ActuatorTestStepId it = (ActuatorTestStepId)item$iv$iv;
         Collection var15 = destination$iv$iv;
         int $i$a$$map$ActuatorTest$steps$1 = 0;
         var15.add(new ActuatorTestStep(it));
      }

      var14.steps = (List<ActuatorTestStep>)destination$iv$iv;
   }

   public ActuatorTest(ActuatorTestId var1, List var2, TYPE_VARIANT var3, DeviceIdentifier var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = CollectionsKt.emptyList();
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = new IdentityDeviceIdentifier();
      }

      this(var1, var2, var3, var4);
   }

   @NotNull
   public final ActuatorTestId getId() {
      return this.id;
   }

   @NotNull
   public final List<ActuatorTestStepId> getStepIds() {
      return this.stepIds;
   }

   @Nullable
   public final TYPE_VARIANT getTypeVariant() {
      return this.typeVariant;
   }

   @Nullable
   public final DeviceIdentifier getDeviceId() {
      return this.deviceId;
   }

   @NotNull
   public final List<ActuatorTestStep> getSteps() {
      return this.steps;
   }

   @NotNull
   @Override
   public String toString() {
      String var1 = this.typeVariant + ": " + this.id;
      Object[] var2 = new Object[]{this};
      var2 = var2;
      String var10000 = String.format(var1, Arrays.copyOf(var2, var2.length));
      Intrinsics.checkNotNullExpressionValue(var10000, "format(this, *args)");
      return var10000;
   }

   @NotNull
   public final ActuatorTestId component1() {
      return this.id;
   }

   @NotNull
   public final List<ActuatorTestStepId> component2() {
      return this.stepIds;
   }

   @Nullable
   public final TYPE_VARIANT component3() {
      return this.typeVariant;
   }

   @Nullable
   public final DeviceIdentifier component4() {
      return this.deviceId;
   }

   @NotNull
   public final ActuatorTest copy(
      @NotNull ActuatorTestId id, @NotNull List<? extends ActuatorTestStepId> stepIds, @Nullable TYPE_VARIANT typeVariant, @Nullable DeviceIdentifier deviceId
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(stepIds, "stepIds");
      return new ActuatorTest(id, stepIds, typeVariant, deviceId);
   }

   public static ActuatorTest copy$default(ActuatorTest var0, ActuatorTestId var1, List var2, TYPE_VARIANT var3, DeviceIdentifier var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.stepIds;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.typeVariant;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.deviceId;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @Override
   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.stepIds.hashCode();
      result = result * 31 + (this.typeVariant == null ? 0 : this.typeVariant.hashCode());
      return result * 31 + (this.deviceId == null ? 0 : this.deviceId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ActuatorTest var2)) {
         return false;
      } else if (this.id != var2.id) {
         return false;
      } else if (!Intrinsics.areEqual(this.stepIds, var2.stepIds)) {
         return false;
      } else {
         return this.typeVariant != var2.typeVariant ? false : Intrinsics.areEqual(this.deviceId, var2.deviceId);
      }
   }

   @JvmOverloads
   public ActuatorTest(@NotNull ActuatorTestId id, @NotNull List<? extends ActuatorTestStepId> stepIds, @Nullable TYPE_VARIANT typeVariant) {
      this(id, stepIds, typeVariant, null, 8, null);
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(stepIds, "stepIds");
   }

   @JvmOverloads
   public ActuatorTest(@NotNull ActuatorTestId id, @NotNull List<? extends ActuatorTestStepId> stepIds) {
      this(id, stepIds, null, null, 12, null);
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(stepIds, "stepIds");
   }

   @JvmOverloads
   public ActuatorTest(@NotNull ActuatorTestId id) {
      this(id, null, null, null, 14, null);
      Intrinsics.checkNotNullParameter(id, "id");
   }
}
