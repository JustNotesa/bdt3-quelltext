package com.bosch.ebike.diagnostic.base.ui.control.filecell;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import java.io.IOException;
import javafx.beans.property.BooleanProperty;

public abstract class BdFileCellWithExtraLabel extends BdFileCell {
   public static final String TXT_LOWER_LABEL = "txtLowerLabel";
   private BdText txtLowerLabel;

   public BdFileCellWithExtraLabel(String upperLabelText, String lowerLabelText) throws IOException {
      super(upperLabelText);
      this.addLabel(lowerLabelText);
   }

   private void addLabel(String lowerLabelText) {
      this.getStylesheets().add(BdFileCellWithExtraLabel.class.getResource("BdFileCellWithExtraLabel.css").toExternalForm());
      this.txtLowerLabel = new BdText(lowerLabelText);
      this.txtLowerLabel.getStyleClass().add("lower-label--color");
      this.txtLowerLabel.getStyleClass().add("bd-font-size--18");
      this.getChildren().add(this.txtLowerLabel);
   }

   public BooleanProperty lowerTextVisibilityProperty() {
      return this.txtLowerLabel.visibleProperty();
   }
}
