package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0087\u0001\u0010\u001b\u001a\u00020\u00002\u0010\b\u0003\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0003\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\"H\u00d6\u0001R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTest;",
         "",
         "remoteControl",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsActuatorTestStep;",
         "driveUnit",
         "battery1",
         "battery2",
         "headUnit",
         "antiLockBrakeSystem",
         "connectModule",
         "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V",
         "getAntiLockBrakeSystem",
         "()Ljava/util/List;",
         "getBattery1",
         "getBattery2",
         "getConnectModule",
         "getDriveUnit",
         "getHeadUnit",
         "getRemoteControl",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetailsActuatorTest {
   @Nullable
   private final List<EntryDetailsActuatorTestStep> remoteControl;
   @Nullable
   private final List<EntryDetailsActuatorTestStep> driveUnit;
   @Nullable
   private final List<EntryDetailsActuatorTestStep> battery1;
   @Nullable
   private final List<EntryDetailsActuatorTestStep> battery2;
   @Nullable
   private final List<EntryDetailsActuatorTestStep> headUnit;
   @Nullable
   private final List<EntryDetailsActuatorTestStep> antiLockBrakeSystem;
   @Nullable
   private final List<EntryDetailsActuatorTestStep> connectModule;

   public EntryDetailsActuatorTest(
      @Json(name = "remoteControl") @Nullable List<EntryDetailsActuatorTestStep> remoteControl,
      @Json(name = "driveUnit") @Nullable List<EntryDetailsActuatorTestStep> driveUnit,
      @Json(name = "battery1") @Nullable List<EntryDetailsActuatorTestStep> battery1,
      @Json(name = "battery2") @Nullable List<EntryDetailsActuatorTestStep> battery2,
      @Json(name = "headUnit") @Nullable List<EntryDetailsActuatorTestStep> headUnit,
      @Json(name = "antiLockBrakeSystem") @Nullable List<EntryDetailsActuatorTestStep> antiLockBrakeSystem,
      @Json(name = "connectModule") @Nullable List<EntryDetailsActuatorTestStep> connectModule
   ) {
      this.remoteControl = remoteControl;
      this.driveUnit = driveUnit;
      this.battery1 = battery1;
      this.battery2 = battery2;
      this.headUnit = headUnit;
      this.antiLockBrakeSystem = antiLockBrakeSystem;
      this.connectModule = connectModule;
   }

   public EntryDetailsActuatorTest(List remoteControl, List driveUnit, List battery1, List battery2, List headUnit, List antiLockBrakeSystem, List connectModule, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : remoteControl), ((mask & 2) != 0 ? null : driveUnit), ((mask & 4) != 0 ? null : battery1), ((mask & 8) != 0 ? null : battery2), ((mask & 16) != 0 ? null : headUnit), ((mask & 32) != 0 ? null : antiLockBrakeSystem), ((mask & 64) != 0 ? null : connectModule));
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> getRemoteControl() {
      return this.remoteControl;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> getDriveUnit() {
      return this.driveUnit;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> getBattery1() {
      return this.battery1;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> getBattery2() {
      return this.battery2;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> getHeadUnit() {
      return this.headUnit;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> getAntiLockBrakeSystem() {
      return this.antiLockBrakeSystem;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> getConnectModule() {
      return this.connectModule;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> component1() {
      return this.remoteControl;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> component2() {
      return this.driveUnit;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> component3() {
      return this.battery1;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> component4() {
      return this.battery2;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> component5() {
      return this.headUnit;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> component6() {
      return this.antiLockBrakeSystem;
   }

   @Nullable
   public final List<EntryDetailsActuatorTestStep> component7() {
      return this.connectModule;
   }

   @NotNull
   public final EntryDetailsActuatorTest copy(
      @Json(name = "remoteControl") @Nullable List<EntryDetailsActuatorTestStep> remoteControl,
      @Json(name = "driveUnit") @Nullable List<EntryDetailsActuatorTestStep> driveUnit,
      @Json(name = "battery1") @Nullable List<EntryDetailsActuatorTestStep> battery1,
      @Json(name = "battery2") @Nullable List<EntryDetailsActuatorTestStep> battery2,
      @Json(name = "headUnit") @Nullable List<EntryDetailsActuatorTestStep> headUnit,
      @Json(name = "antiLockBrakeSystem") @Nullable List<EntryDetailsActuatorTestStep> antiLockBrakeSystem,
      @Json(name = "connectModule") @Nullable List<EntryDetailsActuatorTestStep> connectModule
   ) {
      return new EntryDetailsActuatorTest(remoteControl, driveUnit, battery1, battery2, headUnit, antiLockBrakeSystem, connectModule);
   }

   public static EntryDetailsActuatorTest copy$default(
      EntryDetailsActuatorTest instance, List remoteControl, List driveUnit, List battery1, List battery2, List headUnit, List antiLockBrakeSystem, List connectModule, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         remoteControl = instance.remoteControl;
      }

      if ((mask & 2) != 0) {
         driveUnit = instance.driveUnit;
      }

      if ((mask & 4) != 0) {
         battery1 = instance.battery1;
      }

      if ((mask & 8) != 0) {
         battery2 = instance.battery2;
      }

      if ((mask & 16) != 0) {
         headUnit = instance.headUnit;
      }

      if ((mask & 32) != 0) {
         antiLockBrakeSystem = instance.antiLockBrakeSystem;
      }

      if ((mask & 64) != 0) {
         connectModule = instance.connectModule;
      }

      return instance.copy(remoteControl, driveUnit, battery1, battery2, headUnit, antiLockBrakeSystem, connectModule);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsActuatorTest(remoteControl="
         + this.remoteControl
         + ", driveUnit="
         + this.driveUnit
         + ", battery1="
         + this.battery1
         + ", battery2="
         + this.battery2
         + ", headUnit="
         + this.headUnit
         + ", antiLockBrakeSystem="
         + this.antiLockBrakeSystem
         + ", connectModule="
         + this.connectModule
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.remoteControl == null ? 0 : this.remoteControl.hashCode();
      result = result * 31 + (this.driveUnit == null ? 0 : this.driveUnit.hashCode());
      result = result * 31 + (this.battery1 == null ? 0 : this.battery1.hashCode());
      result = result * 31 + (this.battery2 == null ? 0 : this.battery2.hashCode());
      result = result * 31 + (this.headUnit == null ? 0 : this.headUnit.hashCode());
      result = result * 31 + (this.antiLockBrakeSystem == null ? 0 : this.antiLockBrakeSystem.hashCode());
      return result * 31 + (this.connectModule == null ? 0 : this.connectModule.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsActuatorTest otherEntryDetailsActuatorTest)) {
         return false;
      } else if (!Intrinsics.areEqual(this.remoteControl, otherEntryDetailsActuatorTest.remoteControl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.driveUnit, otherEntryDetailsActuatorTest.driveUnit)) {
         return false;
      } else if (!Intrinsics.areEqual(this.battery1, otherEntryDetailsActuatorTest.battery1)) {
         return false;
      } else if (!Intrinsics.areEqual(this.battery2, otherEntryDetailsActuatorTest.battery2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.headUnit, otherEntryDetailsActuatorTest.headUnit)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.antiLockBrakeSystem, otherEntryDetailsActuatorTest.antiLockBrakeSystem) ? false : Intrinsics.areEqual(this.connectModule, otherEntryDetailsActuatorTest.connectModule);
      }
   }

   public EntryDetailsActuatorTest() {
      this(null, null, null, null, null, null, null, 127, null);
   }
}
