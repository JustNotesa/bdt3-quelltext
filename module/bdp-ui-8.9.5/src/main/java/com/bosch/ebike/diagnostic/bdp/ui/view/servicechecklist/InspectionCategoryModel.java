package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.InspectionReportDataCategory;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import java.util.Objects;
import java.util.Optional;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableStringValue;
import javafx.scene.image.Image;

public class InspectionCategoryModel implements InspectionReportDataCategory {
   private final Image componentImage;
   private String tableSubtitle;
   private final InspectionCategory category;
   private final StringProperty displayText = new SimpleStringProperty("");

   public InspectionCategoryModel(InspectionCategory category, Image componentImage, ObservableStringValue displayText) {
      this.category = category;
      this.componentImage = componentImage;
      this.displayText.bind(displayText);
   }

   public InspectionCategoryType getType() {
      return this.category.getType();
   }

   public InspectionCategory getCategory() {
      return this.category;
   }

   public TYPE_VARIANT getTypeVariant() {
      return this.category.getTypeVariant();
   }

   boolean isCollapsible() {
      return !this.getType().equals(InspectionCategoryType.MISC);
   }

   public void rebindDisplayText(ObservableStringValue newText) {
      this.displayText.bind(newText);
   }

   Optional<Image> getDisplayImage() {
      return Optional.ofNullable(this.componentImage);
   }

   ObservableStringValue getDisplayText() {
      return this.displayText;
   }

   String name() {
      return this.getType().name();
   }

   @Override
   public String getCategoryText() {
      return this.getDisplayText().get();
   }

   @Override
   public String getTableSubtitle() {
      return this.tableSubtitle;
   }

   public void setTableSubtitle(String tableSubtitle) {
      this.tableSubtitle = tableSubtitle;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof InspectionCategoryModel that)
            ? false
            : Objects.equals(this.componentImage, that.componentImage) && this.getType() == that.getType() && Objects.equals(this.category, that.category);
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.componentImage, this.getType());
   }
}
