package com.bosch.ebike.diagnostic.service.bes3.container.util;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.production.HasChecksums;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.Objects;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

public class ConfigurationUtils {
   private ConfigurationUtils() {
   }

   public static Either<ErrorResult, Unit> validateAbsChecksums(@NotNull ConfigurationData config) {
      if (!Boolean.TRUE.equals(config.getAbsBuiltIn())) {
         return Either.right(Unit.INSTANCE);
      }

      if (isChecksumInvalid(config.getAbsCalibration(), config.getAbsCalibrationChecksum())) {
         return Either.left(new ErrorMessage("ABS calibration checksum mismatch"));
      }

      if (isFrontWheelCircumferenceChecksumInvalid(config.getFrontWheelCircumference(), config.getFrontWheelCircumferenceChecksum())) {
         return Either.left(new ErrorMessage("Front wheel circumference checksum mismatch"));
      }

      if (isChecksumInvalid(config.getFrontBrakeDiscCalliper(), config.getFrontBrakeDiscCalliperChecksum())) {
         return Either.left(new ErrorMessage("Front brake disc caliper checksum mismatch"));
      }

      if (isShortChecksumInvalid(config.getFrontBrakeDiscDiameter(), config.getFrontBrakeDiscDiameterChecksum())) {
         return Either.left(new ErrorMessage("Front brake disc diameter checksum mismatch"));
      }

      if (CalibrationType.hasBrakeHoses(config.getAbsCalibration())) {
         if (isShortChecksumInvalid(config.getBrakeHoseLengthFromCaliper(), config.getBrakeHoseLengthFromCaliperChecksum())) {
            return Either.left(new ErrorMessage("Brake hose length from caliper checksum mismatch"));
         }

         if (isShortChecksumInvalid(config.getBrakeHoseLengthFromMasterCylinder(), config.getBrakeHoseLengthFromMasterCylinderChecksum())) {
            return Either.left(new ErrorMessage("Brake hose length from master cylinder checksum mismatch"));
         }
      }

      return Either.right(Unit.INSTANCE);
   }

   public static void calculateChecksums(HasChecksums pojo) {
      pojo.setBikeCategoryChecksum(Bike.INSTANCE.calculateBikeCategoryChecksum(pojo.getBikeCategory()));
      pojo.setRearWheelCircumferenceChecksum(Bike.INSTANCE.calculateRearWheelCircumferenceChecksum(pojo.getRearWheelCircumferenceOem()));
      if (Boolean.TRUE.equals(pojo.isAbsBuiltIn())) {
         pojo.setAbsCalibrationChecksum(Bike.INSTANCE.getChecksum(pojo.getAbsCalibration()));
         pojo.setFrontBrakeDiscCalliperChecksum(Bike.INSTANCE.getChecksum(pojo.getFrontBrakeDiscCalliper()));
         pojo.setFrontBrakeDiscDiameterChecksum(Bike.INSTANCE.getChecksum(pojo.getFrontBrakeDiscDiameter().shortValue()));
         pojo.setFrontWheelCircumferenceChecksum(Bike.INSTANCE.calculateFrontWheelCircumferenceChecksum(pojo.getFrontWheelCircumference()));
         if (CalibrationType.hasBrakeHoses(pojo.getAbsCalibration())) {
            pojo.setBrakeHoseLengthFromCaliperChecksum(Bike.INSTANCE.getChecksum(pojo.getBrakeHoseLengthFromCaliper().shortValue()));
            pojo.setBrakeHoseLengthFromMasterCylinderChecksum(Bike.INSTANCE.getChecksum(pojo.getBrakeHoseLengthFromMasterCylinder().shortValue()));
         }
      }
   }

   private static boolean isShortChecksumInvalid(Integer value, Short checksum) {
      return value == null || isChecksumInvalid(value.shortValue(), checksum);
   }

   private static boolean isFrontWheelCircumferenceChecksumInvalid(Double value, Short checksum) {
      return value == null || !Objects.equals(Bike.INSTANCE.calculateFrontWheelCircumferenceChecksum(value), checksum);
   }

   private static boolean isChecksumInvalid(String value, Short checksum) {
      return value == null || !Objects.equals(Bike.INSTANCE.getChecksum(value), checksum);
   }

   private static boolean isChecksumInvalid(Short value, Short checksum) {
      return value == null || !Objects.equals(Bike.INSTANCE.getChecksum(value), checksum);
   }
}
