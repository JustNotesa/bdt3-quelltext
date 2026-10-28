package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

import java.time.OffsetDateTime;

public class OemInformation {
   private final String oemBrandIdentifier;
   private final String oemBikeId;
   private final String oemManufacturingLocation;
   private final OffsetDateTime oemManufacturingDate;
   private final String oemFreeTextField;

   public OemInformation(
      String oemBrandIdentifier, String oemBikeId, String oemManufacturingLocation, OffsetDateTime oemManufacturingDate, String oemFreeTextField
   ) {
      this.oemBrandIdentifier = oemBrandIdentifier;
      this.oemBikeId = oemBikeId;
      this.oemManufacturingLocation = oemManufacturingLocation;
      this.oemManufacturingDate = oemManufacturingDate;
      this.oemFreeTextField = oemFreeTextField;
   }

   public String getOemBrandIdentifier() {
      return this.oemBrandIdentifier;
   }

   public String getOemBikeId() {
      return this.oemBikeId;
   }

   public String getOemManufacturingLocation() {
      return this.oemManufacturingLocation;
   }

   public OffsetDateTime getOemManufacturingDate() {
      return this.oemManufacturingDate;
   }

   public String getOemFreeTextField() {
      return this.oemFreeTextField;
   }
}
