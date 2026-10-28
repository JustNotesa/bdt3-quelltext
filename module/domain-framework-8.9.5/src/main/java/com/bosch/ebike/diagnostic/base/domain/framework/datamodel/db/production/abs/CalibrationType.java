package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;
import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;
import org.hibernate.annotations.Proxy;

@Entity
@Proxy(lazy = false)
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
@Table(name = "CalibrationType")
public class CalibrationType extends DatabaseObject {
   public static final String TOURING = "TOURING";
   public static final String ALLROAD = "ALLROAD";
   public static final String TRAIL = "TRAIL";
   public static final String RACE = "RACE";
   public static final String CARGO_LJ = "CARGOLJ";
   public static final String CARGO_LT = "CARGOLT";
   public static final String TABLE_NAME = "CalibrationType";
   public static final Field<CalibrationType, Long> _frontBrakeHoseLengthControlUnitWheelCaliper_dbId = new Field<>(
      "frontBrakeHoseLengthControlUnitWheelCaliper_dbId"
   );
   public static final Field<CalibrationType, Long> _frontBrakeHoseLengthMasterCylinderControlUnit_dbId = new Field<>(
      "frontBrakeHoseLengthMasterCylinderControlUnit_dbId"
   );
   static final ObjectMapper checksumCalculator = mkChecksumCalculator();
   private String value;
   private String productCode;
   private Set<SystemType> systemTypes;
   private FrontBrakeHoseLengthControlUnitWheelCaliper frontBrakeHoseLengthControlUnitWheelCaliper;
   private FrontBrakeHoseLengthMasterCylinderControlUnit frontBrakeHoseLengthMasterCylinderControlUnit;

   public static boolean hasBrakeHoses(String calibration) {
      return "CARGOLJ".equalsIgnoreCase(calibration) || "CARGOLT".equalsIgnoreCase(calibration);
   }

   @JsonIgnore
   @Transient
   @Override
   public ObjectMapper getChecksumCalculator() {
      return checksumCalculator;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String value) {
      this.value = value;
   }

   public String getProductCode() {
      return this.productCode;
   }

   public void setProductCode(String productCode) {
      this.productCode = productCode;
   }

   @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Fetch(FetchMode.SUBSELECT)
   public Set<SystemType> getSystemTypes() {
      return this.systemTypes;
   }

   public void setSystemTypes(Set<SystemType> systemTypes) {
      this.systemTypes = systemTypes;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Nullable
   public FrontBrakeHoseLengthControlUnitWheelCaliper getFrontBrakeHoseLengthControlUnitWheelCaliper() {
      return this.frontBrakeHoseLengthControlUnitWheelCaliper;
   }

   public void setFrontBrakeHoseLengthControlUnitWheelCaliper(FrontBrakeHoseLengthControlUnitWheelCaliper frontBrakeHoseLengthControlUnitWheelCaliper) {
      this.frontBrakeHoseLengthControlUnitWheelCaliper = frontBrakeHoseLengthControlUnitWheelCaliper;
   }

   @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
   @Nullable
   public FrontBrakeHoseLengthMasterCylinderControlUnit getFrontBrakeHoseLengthMasterCylinderControlUnit() {
      return this.frontBrakeHoseLengthMasterCylinderControlUnit;
   }

   public void setFrontBrakeHoseLengthMasterCylinderControlUnit(FrontBrakeHoseLengthMasterCylinderControlUnit frontBrakeHoseLengthMasterCylinderControlUnit) {
      this.frontBrakeHoseLengthMasterCylinderControlUnit = frontBrakeHoseLengthMasterCylinderControlUnit;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof CalibrationType that)
            ? false
            : Objects.equals(this.getValue(), that.getValue())
               && Objects.equals(this.getProductCode(), that.getProductCode())
               && Objects.equals(this.getSystemTypes(), that.getSystemTypes())
               && Objects.equals(this.getFrontBrakeHoseLengthControlUnitWheelCaliper(), that.getFrontBrakeHoseLengthControlUnitWheelCaliper())
               && Objects.equals(this.getFrontBrakeHoseLengthMasterCylinderControlUnit(), that.getFrontBrakeHoseLengthMasterCylinderControlUnit());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getValue(),
         this.getProductCode(),
         this.getSystemTypes(),
         this.getFrontBrakeHoseLengthControlUnitWheelCaliper(),
         this.getFrontBrakeHoseLengthMasterCylinderControlUnit()
      );
   }
}
