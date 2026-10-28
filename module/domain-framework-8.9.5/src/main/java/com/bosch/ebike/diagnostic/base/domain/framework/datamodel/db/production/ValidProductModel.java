package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import java.util.List;
import java.util.Objects;

public class ValidProductModel {
   private List<BikeModel> bikeModels;
   private String product;

   public List<BikeModel> getBikeModels() {
      return this.bikeModels;
   }

   public String getProduct() {
      return this.product;
   }

   public void setBikeModels(List<BikeModel> bikeModels) {
      this.bikeModels = bikeModels;
   }

   public void setProduct(String product) {
      this.product = product;
   }

   @Override
   public boolean equals(Object o) {
      if (o == this) {
         return true;
      } else if (!(o instanceof ValidProductModel other)) {
         return false;
      } else {
         if (!other.canEqual(this)) {
            return false;
         }

         Object thisBikeModels = this.bikeModels;
         Object otherBikeModels = other.bikeModels;
         if (!Objects.equals(thisBikeModels, otherBikeModels)) {
            return false;
         }

         Object thisProduct = this.product;
         Object otherProduct = other.product;
         return Objects.equals(thisProduct, otherProduct);
      }
   }

   protected boolean canEqual(Object other) {
      return other instanceof ValidProductModel;
   }

   @Override
   public int hashCode() {
      int PRIME = 59;
      int result = 1;
      Object thisBikeModels = this.bikeModels;
      result = result * 59 + (thisBikeModels == null ? 43 : thisBikeModels.hashCode());
      Object thisProduct = this.product;
      return result * 59 + (thisProduct == null ? 43 : thisProduct.hashCode());
   }

   @Override
   public String toString() {
      return "ValidProductModel(bikeModels=" + this.bikeModels + ", product=" + this.product + ")";
   }
}
