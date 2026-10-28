package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.helper;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.BrakeDiskFront;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.Category;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeDiskCaliper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.SystemType;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceFrontRange;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.WheelCircumferenceRearRange;

public record AbsConfig(
   Category category,
   WheelCircumferenceRearRange rearRange,
   WheelCircumferenceFrontRange frontRange,
   CalibrationType calibration,
   SystemType system,
   FrontBrakeDiskCaliper frontBrakeDiskCaliper,
   BrakeDiskFront brakeDiskFront
) {
   public static class Builder {
      private Category category;
      private WheelCircumferenceRearRange rearRange;
      private WheelCircumferenceFrontRange frontRange;
      private CalibrationType calibration;
      private SystemType system;
      private FrontBrakeDiskCaliper frontBrakeDiskCaliper;
      private BrakeDiskFront brakeDiskFront;

      public AbsConfig.Builder setCategory(Category category) {
         this.category = category;
         return this;
      }

      public AbsConfig.Builder setRearRange(WheelCircumferenceRearRange rearRange) {
         this.rearRange = rearRange;
         return this;
      }

      public AbsConfig.Builder setFrontRange(WheelCircumferenceFrontRange frontRange) {
         this.frontRange = frontRange;
         return this;
      }

      public AbsConfig.Builder setCalibration(CalibrationType calibration) {
         this.calibration = calibration;
         return this;
      }

      public AbsConfig.Builder setSystem(SystemType system) {
         this.system = system;
         return this;
      }

      public AbsConfig.Builder setFrontBrakeDiskCaliper(FrontBrakeDiskCaliper frontBrakeDiskCaliper) {
         this.frontBrakeDiskCaliper = frontBrakeDiskCaliper;
         return this;
      }

      public AbsConfig.Builder setBrakeDiskFront(BrakeDiskFront brakeDiskFront) {
         this.brakeDiskFront = brakeDiskFront;
         return this;
      }

      public AbsConfig build() {
         return new AbsConfig(this.category, this.rearRange, this.frontRange, this.calibration, this.system, this.frontBrakeDiskCaliper, this.brakeDiskFront);
      }

      public AbsConfig.Builder copy() {
         return new AbsConfig.Builder()
            .setCategory(this.category)
            .setRearRange(this.rearRange)
            .setFrontRange(this.frontRange)
            .setCalibration(this.calibration)
            .setSystem(this.system)
            .setFrontBrakeDiskCaliper(this.frontBrakeDiskCaliper)
            .setBrakeDiskFront(this.brakeDiskFront);
      }
   }
}
