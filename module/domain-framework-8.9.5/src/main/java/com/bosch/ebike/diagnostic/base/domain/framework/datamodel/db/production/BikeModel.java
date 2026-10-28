package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import java.util.Objects;

public class BikeModel {
   private String bikeModel;
   private Boolean defaultMode;
   private String id;
   private String name;

   public String getBikeModel() {
      return this.bikeModel;
   }

   public Boolean getDefaultMode() {
      return this.defaultMode;
   }

   public String getId() {
      return this.id;
   }

   public String getName() {
      return this.name;
   }

   public void setBikeModel(String bikeModel) {
      this.bikeModel = bikeModel;
   }

   public void setDefaultMode(Boolean defaultMode) {
      this.defaultMode = defaultMode;
   }

   public void setId(String id) {
      this.id = id;
   }

   public void setName(String name) {
      this.name = name;
   }

   @Override
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof BikeModel other)) {
         return false;
      } else {
         if (!other.canEqual(this)) {
            return false;
         }

         Object thisBikeModel = this.bikeModel;
         Object otherBikeModel = other.bikeModel;
         if (!Objects.equals(thisBikeModel, otherBikeModel)) {
            return false;
         }

         Object thisDefaultMode = this.defaultMode;
         Object otherDefaultMode = other.defaultMode;
         if (!Objects.equals(thisDefaultMode, otherDefaultMode)) {
            return false;
         }

         Object thisId = this.id;
         Object otherId = other.id;
         if (!Objects.equals(thisId, otherId)) {
            return false;
         }

         Object thisName = this.name;
         Object otherName = other.name;
         return Objects.equals(thisName, otherName);
      }
   }

   protected boolean canEqual(Object other) {
      return other instanceof BikeModel;
   }

   @Override
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object thisBikeModel = this.bikeModel;
      result = result * 59 + (thisBikeModel == null ? 43 : thisBikeModel.hashCode());
      Object thisDefaultMode = this.defaultMode;
      result = result * 59 + (thisDefaultMode == null ? 43 : thisDefaultMode.hashCode());
      Object thisId = this.id;
      result = result * 59 + (thisId == null ? 43 : thisId.hashCode());
      Object thisName = this.name;
      return result * 59 + (thisName == null ? 43 : thisName.hashCode());
   }

   @Override
   public String toString() {
      return "BikeModel(bikeModel=" + this.bikeModel + ", defaultMode=" + this.defaultMode + ", id=" + this.id + ", name=" + this.name + ")";
   }
}
