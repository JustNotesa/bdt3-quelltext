package com.bosch.ebike.diagnostic.service.bes3.bike;

import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u0006R\u001a\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u001a\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "absCalibration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "",
         "getAbsCalibration",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "brakeHoseLengthFromFrontAbsToCaliper",
         "",
         "getBrakeHoseLengthFromFrontAbsToCaliper",
         "brakeHoseLengthFromMasterCylinderToFrontAbs",
         "getBrakeHoseLengthFromMasterCylinderToFrontAbs",
         "frontBrakeDiscDiameter",
         "getFrontBrakeDiscDiameter",
         "frontBrakeFoundation",
         "getFrontBrakeFoundation",
         "frontWheelCircumference",
         "",
         "getFrontWheelCircumference",
         "eds-domain-bes3"
   }
)
public interface Bes3BasAdapter extends Bes3ComponentAdapter {
   @NotNull
   BikeState<String> getAbsCalibration();

   @NotNull
   BikeState<String> getFrontBrakeFoundation();

   @NotNull
   BikeState<Integer> getFrontBrakeDiscDiameter();

   @NotNull
   BikeState<Double> getFrontWheelCircumference();

   @NotNull
   BikeState<Integer> getBrakeHoseLengthFromFrontAbsToCaliper();

   @NotNull
   BikeState<Integer> getBrakeHoseLengthFromMasterCylinderToFrontAbs();
}
