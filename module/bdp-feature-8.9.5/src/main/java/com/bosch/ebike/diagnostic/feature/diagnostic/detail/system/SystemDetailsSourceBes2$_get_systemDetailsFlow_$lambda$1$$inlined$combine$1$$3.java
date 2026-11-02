package com.bosch.ebike.diagnostic.feature.diagnostic.detail.system;

import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@DebugMetadata(
   f = "SystemDetailsSourceBes2.kt",
   l = 350,
   i = {},
   s = {},
   n = {},
   m = "invokeSuspend",
   c = "com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes2$_get_systemDetailsFlow_$lambda-1$$inlined$combine$1$3"
)
@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00030\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u008a@\u00a8\u0006\u0007",
   d2 = {"<anonymous>", "", "T", "R", "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2"}
)
public final class SystemDetailsSourceBes2$_get_systemDetailsFlow_$lambda$1$$inlined$combine$1$$3
   extends SuspendLambda
   implements Function3<FlowCollector<? super List<? extends DiagnosticDetail<?>>>, Object[], Continuation<? super Unit>, Object> {
   int label;
   private Object L$0;
   Object L$1;
   final SystemDetailsSourceBes2 this$0;

   public SystemDetailsSourceBes2$_get_systemDetailsFlow_$lambda$1$$inlined$combine$1$$3(Continuation $completion, SystemDetailsSourceBes2 source) {
      super(3, $completion);
      this.this$0 = source;
   }

   @Nullable
   @Override
   public final Object invokeSuspend(@NotNull Object $result) {
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch (this.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            FlowCollector $this$combineInternal = (FlowCollector)this.L$0;
            Object[] it = (Object[])this.L$1;
            FlowCollector collector = $this$combineInternal;
            Bes2ComponentType motorType = this.this$0.getMotor().getComponentType().getValue();
            Bes2BikeCategory bikeType = this.this$0.getMotor().getBikeType().getValue();
            List bikeLightPower = !SystemDetailsSourceBes2.access$isGen2(this.this$0, motorType)
               ? CollectionsKt.listOf(new DiagnosticDetail<>(DiagnosticDetailId.BikeLightPower.INSTANCE, this.this$0.getMotor().getLightPower().getValue()))
               : CollectionsKt.emptyList();
            List hppEnabled = !SystemDetailsSourceBes2.access$isGen2(this.this$0, motorType) && !SystemDetailsSourceBes2.access$isGen3(this.this$0, motorType)
               ? CollectionsKt.listOf(
                  new DiagnosticDetail<>(DiagnosticDetailId.HighPowerPortActive.INSTANCE, this.this$0.getMotor().getHppEnabled().getValue())
               )
               : CollectionsKt.emptyList();
            List driveOffOrWalkAssistEnabled = SystemDetailsSourceBes2.access$showDriveOff(this.this$0, motorType, bikeType)
               ? CollectionsKt.listOf(
                  new DiagnosticDetail<>(DiagnosticDetailId.DriveOffEnabled.INSTANCE, this.this$0.getMotor().getDriveOffEnabled().getValue())
               )
               : CollectionsKt.listOf(
                  new DiagnosticDetail<>(DiagnosticDetailId.WalkAssistEnabledIbd.INSTANCE, this.this$0.getMotor().getWalkAssistEnabled().getValue())
               );
            DiagnosticDetail[] detailArray = new DiagnosticDetail[13];
            detailArray[0] = new DiagnosticDetail<>(DiagnosticDetailId.ApplicationId.INSTANCE, this.this$0.getMotor().getApplicationId().getValue());
            detailArray[1] = new DiagnosticDetail<>(DiagnosticDetailId.OemManufacturingDate.INSTANCE, this.this$0.getMotor().getOemManufactureDate().getValue());
            detailArray[2] = new DiagnosticDetail<>(
               DiagnosticDetailId.OemManufacturingLocation.INSTANCE, this.this$0.getMotor().getOemManufactureLocation().getValue()
            );
            detailArray[3] = new DiagnosticDetail<>(DiagnosticDetailId.OemBikeId.INSTANCE, this.this$0.getMotor().getOemBikeId().getValue());
            detailArray[4] = new DiagnosticDetail<>(DiagnosticDetailId.BatteryKeyLockNumber.INSTANCE, this.this$0.getMotor().getBatteryLockNumber().getValue());
            detailArray[5] = new DiagnosticDetail<>(DiagnosticDetailId.MaximumGearRatio.INSTANCE, this.this$0.getMotor().getMaxGearRatio().getValue());
            detailArray[6] = new DiagnosticDetail<>(DiagnosticDetailId.MinimumGearRatio.INSTANCE, this.this$0.getMotor().getMinGearRatio().getValue());
            DiagnosticDetailId rearWheelCircumferenceDetailId = DiagnosticDetailId.RearWheelCircumferenceOem.INSTANCE;
            Integer rearWheelCircumferenceValue = this.this$0.getMotor().getRearWheelCircumference().getValue();
            detailArray[7] = new DiagnosticDetail<>(rearWheelCircumferenceDetailId, rearWheelCircumferenceValue != null ? Boxing.boxDouble(rearWheelCircumferenceValue.intValue()) : null);
            detailArray[8] = new DiagnosticDetail<>(
               DiagnosticDetailId.RearWheelCircumferenceChecksum.INSTANCE, this.this$0.getMotor().getRearWheelCircumferenceChecksum().getValue()
            );
            rearWheelCircumferenceDetailId = DiagnosticDetailId.RearWheelCircumferenceUser.INSTANCE;
            UShort rearWheelCircumferenceCorrection = this.this$0.getMotor().getRearWheelCircumferenceCorrection().getValue();
            detailArray[9] = new DiagnosticDetail<>(rearWheelCircumferenceDetailId, rearWheelCircumferenceCorrection != null ? Boxing.boxDouble(KotlinBruecke.UShort_unbox$impl(rearWheelCircumferenceCorrection) & 65535) : null);
            detailArray[10] = new DiagnosticDetail<>(DiagnosticDetailId.BikeLightAvailable.INSTANCE, this.this$0.getMotor().getLightSupported().getValue());
            detailArray[11] = new DiagnosticDetail<>(
               DiagnosticDetailId.Bes2BikeLightConfiguration.INSTANCE, this.this$0.getMotor().getLightConfiguration().getValue()
            );
            detailArray[12] = new DiagnosticDetail<>(DiagnosticDetailId.BikeLightOutput.INSTANCE, this.this$0.getMotor().getLightOutput().getValue());
            Collection accumulatedDetails = CollectionsKt.plus(CollectionsKt.listOf(detailArray), bikeLightPower);
            detailArray = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.BikeLightConfigurableIbd.INSTANCE, this.this$0.getMotor().getLightConfigurable().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.AbsVariantId.INSTANCE, this.this$0.getMotor().getAbsVariantId().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.AbsVariantChecksum.INSTANCE, this.this$0.getMotor().getAbsVariantChecksum().getValue())
            };
            accumulatedDetails = CollectionsKt.plus(
               CollectionsKt.plus(CollectionsKt.plus(accumulatedDetails, CollectionsKt.listOf(detailArray)), hppEnabled), driveOffOrWalkAssistEnabled
            );
            detailArray = new DiagnosticDetail[]{
               new DiagnosticDetail<>(DiagnosticDetailId.Bes2BikeCategory.INSTANCE, this.this$0.getMotor().getBikeType().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.MaxAssistanceSpeed.INSTANCE, this.this$0.getMotor().getMaxSpeedForAssistance().getValue()),
               new DiagnosticDetail<>(DiagnosticDetailId.ModelYear.INSTANCE, this.this$0.getMotor().getModelYear().getValue())
            };
            List details = CollectionsKt.plus(
               CollectionsKt.plus(accumulatedDetails, CollectionsKt.listOf(detailArray)),
               SystemDetailsSourceBes2.access$getDisplayEntries(this.this$0, this.this$0.getDisplay())
            );
            Continuation continuation = this;
            this.label = 1;
            if (collector.emit(details, continuation) == suspended) {
               return suspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }

   @Nullable
   public final Object invoke(
      @NotNull FlowCollector<? super List<? extends DiagnosticDetail<?>>> p1, @NotNull Object[] p2, @Nullable Continuation<? super Unit> p3
   ) {
      SystemDetailsSourceBes2$_get_systemDetailsFlow_$lambda$1$$inlined$combine$1$$3 lambda = new SystemDetailsSourceBes2$_get_systemDetailsFlow_$lambda$1$$inlined$combine$1$$3(
         p3, this.this$0
      );
      lambda.L$0 = p1;
      lambda.L$1 = p2;
      return lambda.invokeSuspend(Unit.INSTANCE);
   }
}
