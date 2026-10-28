package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.ComponentSoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.ComponentUpdateErrorEnumType.ComponentUpdateErrorEnum;
import com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum;
import com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum;
import com.bosch.ebike.bes3.messagebus.OverallUpdateStateEnumType.OverallUpdateStateEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.ConnectModule;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Display;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Motor;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.RemoteControl;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateComponentProgress;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateComponentStatus;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateComponentStep;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3OverallUpdateState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\rH\u0002J\u0010\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000fH\u0002J\u0010\u0010\u000b\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u0011H\u0002J\u000e\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\bJ,\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/SoftwareUpdateStatusConverter;",
         "",
         "()V",
         "composeErrorMessage",
         "",
         "componentName",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateStatus;",
         "component",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentSoftwareUpdateStatus;",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStatus;",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentUpdateStateEnumType$ComponentUpdateStateEnum;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentStep;",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentUpdateStepEnumType$ComponentUpdateStepEnum;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3OverallUpdateState;",
         "Lcom/bosch/ebike/bes3/messagebus/OverallUpdateStateEnumType$OverallUpdateStateEnum;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateComponentProgress;",
         "eds-adapter-bes3"
   }
)
public final class SoftwareUpdateStatusConverter {
   @NotNull
   public static final SoftwareUpdateStatusConverter INSTANCE = new SoftwareUpdateStatusConverter();

   private SoftwareUpdateStatusConverter() {
   }

   @NotNull
   public final Bes3BikeUpdateProgress fromMessageBus(@NotNull SoftwareUpdateStatus value) {
      Intrinsics.checkNotNullParameter(value, "value");
      double var10002 = value.getOverallProgress() / 100.0;
      OverallUpdateStateEnum var10004 = value.getOverallState();
      Intrinsics.checkNotNullExpressionValue(var10004, "value.overallState");
      Bes3OverallUpdateState var10003 = this.fromMessageBus(var10004);
      Pair[] var2 = new Pair[7];
      Bes3Component var10007 = RemoteControl.INSTANCE;
      ComponentSoftwareUpdateStatus var10009 = value.getRemoteControlUpdateStatus();
      Intrinsics.checkNotNullExpressionValue(var10009, "value.remoteControlUpdateStatus");
      var2[0] = this.fromMessageBus(var10007, value, var10009);
      var10007 = Motor.INSTANCE;
      var10009 = value.getDriveUnitUpdateStatus();
      Intrinsics.checkNotNullExpressionValue(var10009, "value.driveUnitUpdateStatus");
      var2[1] = this.fromMessageBus(var10007, value, var10009);
      var10007 = BatteryOne.INSTANCE;
      var10009 = value.getBatteryPack1UpdateStatus();
      Intrinsics.checkNotNullExpressionValue(var10009, "value.batteryPack1UpdateStatus");
      var2[2] = this.fromMessageBus(var10007, value, var10009);
      var10007 = BatteryTwo.INSTANCE;
      var10009 = value.getBatteryPack2UpdateStatus();
      Intrinsics.checkNotNullExpressionValue(var10009, "value.batteryPack2UpdateStatus");
      var2[3] = this.fromMessageBus(var10007, value, var10009);
      var10007 = Display.INSTANCE;
      var10009 = value.getHeadUnitUpdateStatus();
      Intrinsics.checkNotNullExpressionValue(var10009, "value.headUnitUpdateStatus");
      var2[4] = this.fromMessageBus(var10007, value, var10009);
      var10007 = AntiLockBrakeSystem.INSTANCE;
      var10009 = value.getAntiLockBrakeSystemUpdateStatus();
      Intrinsics.checkNotNullExpressionValue(var10009, "value.antiLockBrakeSystemUpdateStatus");
      var2[5] = this.fromMessageBus(var10007, value, var10009);
      var10007 = ConnectModule.INSTANCE;
      var10009 = value.getConnectModuleUpdateStatus();
      Intrinsics.checkNotNullExpressionValue(var10009, "value.connectModuleUpdateStatus");
      var2[6] = this.fromMessageBus(var10007, value, var10009);
      return new Bes3BikeUpdateProgress(var10002, var10003, MapsKt.mapOf(var2));
   }

   private final Bes3OverallUpdateState fromMessageBus(OverallUpdateStateEnum value) {
      return switch (SoftwareUpdateStatusConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> Bes3OverallUpdateState.SYSTEM_UPDATE_NOT_RUNNING;
         case 2 -> Bes3OverallUpdateState.SYSTEM_UPDATE_RUNNING;
         case 3 -> Bes3OverallUpdateState.SYSTEM_UPDATE_FINISHED_SUCCESSFULLY;
         case 4 -> Bes3OverallUpdateState.SYSTEM_UPDATE_FINISHED_ERROR;
         case 5 -> Bes3OverallUpdateState.SYSTEM_UPDATE_FINISHED_ERROR;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final Bes3BikeUpdateComponentStatus fromMessageBus(ComponentUpdateStateEnum value) {
      return switch (SoftwareUpdateStatusConverter.WhenMappings.$EnumSwitchMapping$1[value.ordinal()]) {
         case 1 -> Bes3BikeUpdateComponentStatus.COMPONENT_NOT_AVAILABLE;
         case 2 -> Bes3BikeUpdateComponentStatus.UPDATE_NOT_AVAILABLE;
         case 3 -> Bes3BikeUpdateComponentStatus.UPDATE_PENDING;
         case 4 -> Bes3BikeUpdateComponentStatus.UPDATE_RUNNING;
         case 5 -> Bes3BikeUpdateComponentStatus.UPDATE_FINISHED_SUCCESSFULLY;
         case 6 -> Bes3BikeUpdateComponentStatus.UPDATE_FINISHED_ERROR;
         case 7 -> Bes3BikeUpdateComponentStatus.UPDATE_FINISHED_ERROR;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final Bes3BikeUpdateComponentStep fromMessageBus(ComponentUpdateStepEnum value) {
      return switch (SoftwareUpdateStatusConverter.WhenMappings.$EnumSwitchMapping$2[value.ordinal()]) {
         case 1 -> Bes3BikeUpdateComponentStep.UNKNOWN_UPDATE_STEP;
         case 2 -> Bes3BikeUpdateComponentStep.START_PROGRAMMING_SESSION;
         case 3 -> Bes3BikeUpdateComponentStep.ERASE_MEMORY;
         case 4 -> Bes3BikeUpdateComponentStep.PROGRAM;
         case 5 -> Bes3BikeUpdateComponentStep.VERIFY;
         case 6 -> Bes3BikeUpdateComponentStep.CONFIGURE;
         case 7 -> Bes3BikeUpdateComponentStep.UNKNOWN_UPDATE_STEP;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final Pair<Bes3Component, Bes3BikeUpdateComponentProgress> fromMessageBus(
      Bes3Component componentName, SoftwareUpdateStatus value, ComponentSoftwareUpdateStatus component
   ) {
      double var10003 = component.getUpdateProgress() / 100.0;
      ComponentUpdateStateEnum var10005 = component.getUpdateState();
      Intrinsics.checkNotNullExpressionValue(var10005, "component.updateState");
      Bes3BikeUpdateComponentStatus var10004 = this.fromMessageBus(var10005);
      ComponentUpdateStepEnum var10006 = component.getUpdateStep();
      Intrinsics.checkNotNullExpressionValue(var10006, "component.updateStep");
      return TuplesKt.to(
         componentName,
         new Bes3BikeUpdateComponentProgress(var10003, var10004, this.fromMessageBus(var10006), this.composeErrorMessage(componentName, value, component))
      );
   }

   private final String composeErrorMessage(Bes3Component componentName, SoftwareUpdateStatus value, ComponentSoftwareUpdateStatus component) {
      return value.getOverallState() == OverallUpdateStateEnum.UNRECOGNIZED || component.getUpdateState() == ComponentUpdateStateEnum.UNRECOGNIZED
         ? "Error in deserialization: " + value.getOverallState() + " | " + component.getUpdateState()
         : (
            component.getUpdateError() != ComponentUpdateErrorEnum.NO_UPDATE_ERROR
               ? "Error in update of "
                  + componentName
                  + ": "
                  + component.getUpdateError()
                  + "; last UDS call "
                  + component.getUdsServiceRequest().getValueList()
                  + " returned 0x"
                  + Integer.toHexString(component.getUdsResponseCode())
               : (String)null
         );
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;
      public static final int[] $EnumSwitchMapping$2;

      static {
         int[] var0 = new int[com.bosch.ebike.bes3.messagebus.OverallUpdateStateEnumType.OverallUpdateStateEnum.values().length];
         var0[com.bosch.ebike.bes3.messagebus.OverallUpdateStateEnumType.OverallUpdateStateEnum.SYSTEM_UPDATE_NOT_RUNNING.ordinal()] = 1;
         var0[com.bosch.ebike.bes3.messagebus.OverallUpdateStateEnumType.OverallUpdateStateEnum.SYSTEM_UPDATE_RUNNING.ordinal()] = 2;
         var0[com.bosch.ebike.bes3.messagebus.OverallUpdateStateEnumType.OverallUpdateStateEnum.SYSTEM_UPDATE_FINISHED_SUCCESSFULLY.ordinal()] = 3;
         var0[com.bosch.ebike.bes3.messagebus.OverallUpdateStateEnumType.OverallUpdateStateEnum.SYSTEM_UPDATE_FINISHED_ERROR.ordinal()] = 4;
         var0[com.bosch.ebike.bes3.messagebus.OverallUpdateStateEnumType.OverallUpdateStateEnum.UNRECOGNIZED.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
         int[] var1 = new int[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.values().length];
         var1[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.COMPONENT_NOT_AVAILABLE.ordinal()] = 1;
         var1[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_NOT_AVAILABLE.ordinal()] = 2;
         var1[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_PENDING.ordinal()] = 3;
         var1[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_RUNNING.ordinal()] = 4;
         var1[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_FINISHED_SUCCESSFULLY.ordinal()] = 5;
         var1[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_FINISHED_ERROR.ordinal()] = 6;
         var1[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UNRECOGNIZED.ordinal()] = 7;
         $EnumSwitchMapping$1 = var1;
         int[] var2 = new int[com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum.values().length];
         var2[com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum.UNKNOWN_UPDATE_STEP.ordinal()] = 1;
         var2[com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum.START_PROGRAMMING_SESSION.ordinal()] = 2;
         var2[com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum.ERASE_MEMORY.ordinal()] = 3;
         var2[com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum.PROGRAM.ordinal()] = 4;
         var2[com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum.VERIFY.ordinal()] = 5;
         var2[com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum.CONFIGURE.ordinal()] = 6;
         var2[com.bosch.ebike.bes3.messagebus.ComponentUpdateStepEnumType.ComponentUpdateStepEnum.UNRECOGNIZED.ordinal()] = 7;
         $EnumSwitchMapping$2 = var2;
      }
   }
}
