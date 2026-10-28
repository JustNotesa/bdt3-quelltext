package com.bosch.ebike.diagnostic.base.ui.property;

import com.bosch.ebike.diagnostic.base.ui.control.filecell.BdFileCell;
import de.saxsys.mvvmfx.utils.commands.Command;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class BdFileCellProperty {
   private StringProperty fileNameProperty = new SimpleStringProperty();
   private StringProperty stateTextProperty = new SimpleStringProperty();
   private BooleanProperty deleteIconVisibilityProperty = new SimpleBooleanProperty();
   private DoubleProperty progressProperty = new SimpleDoubleProperty();
   private ObjectProperty<BdFileCell.BdFileCellStatus> fileCellStateProperty = new SimpleObjectProperty<>(BdFileCell.BdFileCellStatus.PASSIVE);
   private ObjectProperty<Command> commandProperty = new SimpleObjectProperty<>();

   public StringProperty fileNameProperty() {
      return this.fileNameProperty;
   }

   public StringProperty stateTextProperty() {
      return this.stateTextProperty;
   }

   public BooleanProperty actionableIconVisibility() {
      return this.deleteIconVisibilityProperty;
   }

   public ObjectProperty<BdFileCell.BdFileCellStatus> fileCellStateProperty() {
      return this.fileCellStateProperty;
   }

   public ObjectProperty<Command> deleteButtonCommandProperty() {
      return this.commandProperty;
   }

   public DoubleProperty progressProperty() {
      return this.progressProperty;
   }
}
