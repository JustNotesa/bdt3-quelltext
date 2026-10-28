package com.bosch.ebike.diagnostic.bdp.ui.common.control.details;

import java.util.Objects;
import java.util.StringJoiner;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableStringValue;
import javafx.beans.value.ObservableValue;

public class BdDetail<T> {
   private final String nodeId;
   private final BooleanProperty erroneous = new SimpleBooleanProperty(false);
   private final BooleanProperty managed = new SimpleBooleanProperty(true);
   private final BooleanProperty visible = new SimpleBooleanProperty(true);
   private final StringProperty key = new SimpleStringProperty();
   private final IntegerProperty keyMaxLines = new SimpleIntegerProperty(0);
   private final BooleanProperty preferNoEllipsisProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty keyPreferNoWordSplit = new SimpleBooleanProperty(true);
   private final ObjectProperty<T> value = new SimpleObjectProperty<>();
   private final StringProperty displayValue = new SimpleStringProperty();
   private final IntegerProperty valueMaxLines = new SimpleIntegerProperty(0);
   private final BooleanProperty valuePreferNoWordSplit = new SimpleBooleanProperty(true);
   private final StringProperty tooltip = new SimpleStringProperty();

   public BdDetail() {
      this(null);
   }

   public BdDetail(String nodeId) {
      this.nodeId = nodeId;
   }

   public BdDetail(String nodeId, ObservableStringValue keyObs) {
      this(nodeId);
      this.key.bind(keyObs);
   }

   public BdDetail(String key, T value, String displayValue) {
      this();
      this.key.set(key);
      this.value.set(value);
      this.displayValue.set(displayValue);
   }

   public BdDetail(String key, T value, ObservableStringValue displayValueObs) {
      this();
      this.key.set(key);
      this.value.set(value);
      this.displayValue.bind(displayValueObs);
   }

   public BdDetail(ObservableStringValue keyObs, T value, String displayValue) {
      this(keyObs, value, displayValue, null);
   }

   public BdDetail(ObservableStringValue keyObs, T value, String displayValue, String nodeId) {
      this(nodeId);
      this.key.bind(keyObs);
      this.value.set(value);
      this.displayValue.set(displayValue);
   }

   public BdDetail(ObservableStringValue keyObs, T value, ObservableStringValue displayValueObs) {
      this(keyObs, value, displayValueObs, null);
   }

   public BdDetail(ObservableStringValue keyObs, T value, ObservableStringValue displayValueObs, String nodeId) {
      this(nodeId);
      this.key.bind(keyObs);
      this.displayValue.bind(displayValueObs);
      this.setValue(value);
   }

   public BdDetail(ObservableStringValue keyObs, ObservableValue<? extends T> valueObs, ObservableStringValue displayValueObs, String nodeId) {
      this(nodeId);
      this.key.bind(keyObs);
      this.displayValue.bind(displayValueObs);
      this.value.bind(valueObs);
   }

   public boolean getErroneous() {
      return this.erroneous.get();
   }

   public void setErroneous(boolean erroneous) {
      this.erroneous.set(erroneous);
   }

   public BooleanProperty erroneousProperty() {
      return this.erroneous;
   }

   public boolean getManaged() {
      return this.managed.get();
   }

   public void setManaged(boolean managed) {
      this.managed.set(managed);
   }

   public BooleanProperty managedProperty() {
      return this.managed;
   }

   public boolean getVisible() {
      return this.visible.get();
   }

   public void setVisible(boolean visible) {
      this.visible.set(visible);
   }

   public BooleanProperty visibleProperty() {
      return this.visible;
   }

   public String getKey() {
      return this.key.get();
   }

   public void setKey(String key) {
      this.key.set(key);
   }

   public StringProperty keyProperty() {
      return this.key;
   }

   public int getKeyMaxLines() {
      return this.keyMaxLines.get();
   }

   public void setKeyMaxLines(int keyMaxLines) {
      this.keyMaxLines.set(keyMaxLines);
   }

   public IntegerProperty keyMaxLinesProperty() {
      return this.keyMaxLines;
   }

   public BooleanProperty preferNoEllipsisProperty() {
      return this.preferNoEllipsisProperty;
   }

   public boolean getPreferNoEllipsisProperty() {
      return this.preferNoEllipsisProperty.get();
   }

   public void setPreferNoEllipsisProperty(boolean isTextWrappedInEllipsis) {
      this.preferNoEllipsisProperty.set(isTextWrappedInEllipsis);
   }

   public boolean isKeyPreferNoWordSplit() {
      return this.keyPreferNoWordSplit.get();
   }

   public void setKeyPreferNoWordSplit(boolean keyPreferNoWordSplit) {
      this.keyPreferNoWordSplit.set(keyPreferNoWordSplit);
   }

   public BooleanProperty keyPreferNoWordSplitProperty() {
      return this.keyPreferNoWordSplit;
   }

   public T getValue() {
      return this.value.get();
   }

   public void setValue(T value) {
      this.value.unbind();
      this.value.set(value);
   }

   public ObjectProperty<T> valueProperty() {
      return this.value;
   }

   public String getDisplayValue() {
      return this.displayValue.get();
   }

   public void setDisplayValue(String displayValue) {
      this.displayValue.set(displayValue);
   }

   public StringProperty displayValueProperty() {
      return this.displayValue;
   }

   public int getValueMaxLines() {
      return this.valueMaxLines.get();
   }

   public void setValueMaxLines(int valueMaxLines) {
      this.valueMaxLines.set(valueMaxLines);
   }

   public IntegerProperty valueMaxLinesProperty() {
      return this.valueMaxLines;
   }

   public boolean isValuePreferNoWordSplit() {
      return this.valuePreferNoWordSplit.get();
   }

   public void setValuePreferNoWordSplit(boolean valuePreferNoWordSplit) {
      this.valuePreferNoWordSplit.set(valuePreferNoWordSplit);
   }

   public BooleanProperty valuePreferNoWordSplitProperty() {
      return this.valuePreferNoWordSplit;
   }

   public String getTooltip() {
      return this.tooltip.get();
   }

   public void setTooltip(String tooltip) {
      this.tooltip.set(tooltip);
   }

   public StringProperty tooltipProperty() {
      return this.tooltip;
   }

   public String getNodeId() {
      return this.nodeId;
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else {
         return !(o instanceof BdDetail<?> bdDetail)
            ? false
            : Objects.equals(this.getNodeId(), bdDetail.getNodeId())
               && Objects.equals(this.getErroneous(), bdDetail.getErroneous())
               && Objects.equals(this.getManaged(), bdDetail.getManaged())
               && Objects.equals(this.getVisible(), bdDetail.getVisible())
               && Objects.equals(this.getKey(), bdDetail.getKey())
               && Objects.equals(this.getKeyMaxLines(), bdDetail.getKeyMaxLines())
               && Objects.equals(this.getPreferNoEllipsisProperty(), bdDetail.getPreferNoEllipsisProperty())
               && Objects.equals(this.isKeyPreferNoWordSplit(), bdDetail.isKeyPreferNoWordSplit())
               && Objects.equals(this.getValue(), bdDetail.getValue())
               && Objects.equals(this.getDisplayValue(), bdDetail.getDisplayValue())
               && Objects.equals(this.getValueMaxLines(), bdDetail.getValueMaxLines())
               && Objects.equals(this.getTooltip(), bdDetail.getTooltip())
               && Objects.equals(this.isValuePreferNoWordSplit(), bdDetail.isValuePreferNoWordSplit());
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.getNodeId(),
         this.getErroneous(),
         this.getManaged(),
         this.getVisible(),
         this.getKey(),
         this.getKeyMaxLines(),
         this.getPreferNoEllipsisProperty(),
         this.isKeyPreferNoWordSplit(),
         this.getValue(),
         this.getDisplayValue(),
         this.getValueMaxLines(),
         this.isValuePreferNoWordSplit(),
         this.getTooltip()
      );
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", BdDetail.class.getSimpleName() + "[", "]")
         .add("nodeId='" + this.nodeId + "'")
         .add("erroneousProperty=" + this.erroneous.get())
         .add("managedProperty=" + this.managed.get())
         .add("visibleProperty=" + this.visible.get())
         .add("key=" + this.key.get())
         .add("keyMaxLines=" + this.keyMaxLines.get())
         .add("textWrappedInEllipsis=" + this.preferNoEllipsisProperty.get())
         .add("keyPreferNoWordSplit=" + this.keyPreferNoWordSplit.get())
         .add("value=" + this.value.get())
         .add("displayValue=" + this.displayValue.get())
         .add("valueMaxLines=" + this.valueMaxLines.get())
         .add("tooltip=" + this.tooltip.get())
         .add("valuePreferNoWordSplit=" + this.valuePreferNoWordSplit.get())
         .toString();
   }
}
