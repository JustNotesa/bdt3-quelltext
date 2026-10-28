package com.bosch.ebike.diagnostic.base.ui.property;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabelBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlProperty;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNode;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeImpl;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlNodeProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.BooleanPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.IntegerPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.ObjectPropertyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.property.StringPropertyProperty;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Pos;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

public class BdLabelProperty implements BdLabelBase, ControlNodeImpl, ControlProperty<BdLabel> {
   private final ControlNodeProperty nodeProperty = new ControlNodeProperty();
   protected final ObjectPropertyProperty<Pos> lazyAlignmentProperty = new ObjectPropertyProperty<>();
   protected final ObjectPropertyProperty<TextAlignment> lazyTextAlignmentProperty = new ObjectPropertyProperty<>();
   protected final BooleanPropertyProperty lazyPreferNoWordSplitProperty = new BooleanPropertyProperty();
   protected final BooleanPropertyProperty lazyPreferNoEllipsisProperty = new BooleanPropertyProperty();
   protected final IntegerPropertyProperty lazyMaxLinesProperty = new IntegerPropertyProperty();
   protected final ObjectPropertyProperty<Paint> lazyFillProperty = new ObjectPropertyProperty<>();
   protected final ObjectPropertyProperty<Font> lazyFontProperty = new ObjectPropertyProperty<>();
   protected final StringPropertyProperty lazyTextProperty = new StringPropertyProperty();
   protected final BooleanProperty ellipsisShownProperty = new SimpleBooleanProperty();
   private BdLabel control = null;

   @Override
   public ControlNode getNodeImpl() {
      return this.nodeProperty;
   }

   @Override
   public ObjectProperty<Pos> alignmentProperty() {
      return this.lazyAlignmentProperty.property();
   }

   @Override
   public void setAlignment(Pos alignment) {
      this.lazyAlignmentProperty.set(alignment);
   }

   @Override
   public Pos getAlignment() {
      return this.lazyAlignmentProperty.get();
   }

   @Override
   public ObjectProperty<TextAlignment> textAlignmentProperty() {
      return this.lazyTextAlignmentProperty.property();
   }

   @Override
   public void setTextAlignment(TextAlignment textAlignment) {
      this.lazyTextAlignmentProperty.set(textAlignment);
   }

   @Override
   public TextAlignment getTextAlignment() {
      return this.lazyTextAlignmentProperty.get();
   }

   @Override
   public BooleanProperty preferNoWordSplitProperty() {
      return this.lazyPreferNoWordSplitProperty.property();
   }

   @Override
   public void setPreferNoWordSplit(boolean value) {
      this.lazyPreferNoWordSplitProperty.set(value);
   }

   @Override
   public boolean getPreferNoWordSplit() {
      return this.lazyPreferNoWordSplitProperty.get();
   }

   @Override
   public BooleanProperty preferNoEllipsisProperty() {
      return this.lazyPreferNoEllipsisProperty.property();
   }

   @Override
   public void setPreferNoEllipsis(boolean value) {
      this.lazyPreferNoEllipsisProperty.set(value);
   }

   @Override
   public boolean getPreferNoEllipsis() {
      return this.lazyPreferNoEllipsisProperty.get();
   }

   @Override
   public IntegerProperty maxLinesProperty() {
      return this.lazyMaxLinesProperty.property();
   }

   @Override
   public void setMaxLines(int maxLinesProperty) {
      this.lazyMaxLinesProperty.set(maxLinesProperty);
   }

   @Override
   public int getMaxLines() {
      return this.lazyMaxLinesProperty.get().intValue();
   }

   @Override
   public ObjectProperty<Paint> fillProperty() {
      return this.lazyFillProperty.property();
   }

   @Override
   public ObjectProperty<Font> fontProperty() {
      return this.lazyFontProperty.property();
   }

   @Override
   public StringProperty textProperty() {
      return this.lazyTextProperty.property();
   }

   @Override
   public void setText(String text) {
      this.lazyTextProperty.set(text);
   }

   @Override
   public String getText() {
      return this.lazyTextProperty.get();
   }

   @Override
   public ReadOnlyBooleanProperty ellipsisShownProperty() {
      return this.ellipsisShownProperty;
   }

   public void assign(BdLabel control) {
      if (this.control != null) {
         this.unassign();
      }

      this.nodeProperty.assign(control);
      this.lazyAlignmentProperty.assign(control.alignmentProperty());
      this.lazyTextAlignmentProperty.assign(control.textAlignmentProperty());
      this.lazyPreferNoWordSplitProperty.assign(control.preferNoWordSplitProperty());
      this.lazyPreferNoEllipsisProperty.assign(control.preferNoEllipsisProperty());
      this.lazyMaxLinesProperty.assign(control.maxLinesProperty());
      this.lazyFillProperty.assign(control.fillProperty());
      this.lazyFontProperty.assign(control.fontProperty());
      this.lazyTextProperty.assign(control.textProperty());
      this.ellipsisShownProperty.bind(control.ellipsisShownProperty());
      this.control = control;
   }

   public void unassign(BdLabel control) {
      this.nodeProperty.unassign(control);
      this.lazyAlignmentProperty.unassign(control.alignmentProperty());
      this.lazyTextAlignmentProperty.unassign(control.textAlignmentProperty());
      this.lazyPreferNoWordSplitProperty.unassign(control.preferNoWordSplitProperty());
      this.lazyPreferNoEllipsisProperty.unassign(control.preferNoEllipsisProperty());
      this.lazyMaxLinesProperty.unassign(control.maxLinesProperty());
      this.lazyFillProperty.unassign(control.fillProperty());
      this.lazyFontProperty.unassign(control.fontProperty());
      this.lazyTextProperty.unassign(control.textProperty());
      this.ellipsisShownProperty.unbind();
   }

   public void unassign() {
      if (this.control != null) {
         this.unassign(this.control);
         this.control = null;
      }
   }
}
