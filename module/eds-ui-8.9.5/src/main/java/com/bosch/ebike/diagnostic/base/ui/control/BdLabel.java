package com.bosch.ebike.diagnostic.base.ui.control;

import com.bosch.ebike.diagnostic.base.ui.control.text.WrappingTextLayout;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.ComputedSizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.HasComputedSizePropertiesImpl;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.style.BdFont;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import com.bosch.ebike.diagnostic.base.ui.style.label.BdLabelI18n;
import com.google.common.base.Strings;
import java.util.List;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableBooleanProperty;
import javafx.css.SimpleStyleableIntegerProperty;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableBooleanProperty;
import javafx.css.StyleableIntegerProperty;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.layout.Region;
import javafx.scene.paint.Paint;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdLabel extends Region implements BdLabelBase, HasComputedSizePropertiesImpl, Comparable<BdLabel> {
   static final Logger LOGGER = LoggerFactory.getLogger(BdLabel.class);
   public static final String TXT_LABEL = "txtLabel";
   private static final StyleablePropertyFactory<BdLabel> propertyFactory = new StyleablePropertyFactory<>(Region.getClassCssMetaData());
   protected static final Pos DEFAULT_ALIGNMENT = Pos.TOP_LEFT;
   private static final CssMetaData<BdLabel, Pos> alignmentCssMetaData = propertyFactory.createEnumCssMetaData(
      Pos.class, "-fx-alignment", s -> s.alignmentProperty
   );
   private final StyleableObjectProperty<Pos> alignmentProperty = new SimpleStyleableObjectProperty<>(
      alignmentCssMetaData, this, "alignmentProperty", DEFAULT_ALIGNMENT
   );
   protected static final TextAlignment DEFAULT_TEXT_ALIGNMENT = TextAlignment.LEFT;
   private static final CssMetaData<BdLabel, TextAlignment> textAlignmentCssMetaData = propertyFactory.createEnumCssMetaData(
      TextAlignment.class, "-fx-text-alignment", s -> s.textAlignmentProperty
   );
   private final StyleableObjectProperty<TextAlignment> textAlignmentProperty = new SimpleStyleableObjectProperty<>(
      textAlignmentCssMetaData, this, "textAlignmentProperty", DEFAULT_TEXT_ALIGNMENT
   );
   private static final CssMetaData<BdLabel, Boolean> preferNoWordSplitCssMetaData = propertyFactory.createBooleanCssMetaData(
      "-bd-prefer-no-word-split", obj -> obj.preferNoWordSplitProperty
   );
   private final StyleableBooleanProperty preferNoWordSplitProperty = new SimpleStyleableBooleanProperty(
      preferNoWordSplitCssMetaData, this, "preferNoWordSplitProperty", true
   );
   private static final CssMetaData<BdLabel, Boolean> preferNoEllipsisCssMetaData = propertyFactory.createBooleanCssMetaData(
      "-bd-prefer-no-ellipsis", s -> s.preferNoEllipsisProperty
   );
   private final StyleableBooleanProperty preferNoEllipsisProperty = new SimpleStyleableBooleanProperty(
      preferNoEllipsisCssMetaData, this, "preferNoEllipsisProperty", true
   );
   public static final int NO_MAX_LINES = 0;
   private static final CssMetaData<BdLabel, Number> maxLinesCssMetaData = propertyFactory.createSizeCssMetaData("-bd-max-lines", obj -> obj.maxLinesProperty);
   protected final StyleableIntegerProperty maxLinesProperty = new SimpleStyleableIntegerProperty(maxLinesCssMetaData, this, "maxLines", 0);
   private static final Paint DEFAULT_FILL = BdColor.BLACK.get();
   private static final CssMetaData<BdLabel, Paint> fillCssMetaData = propertyFactory.createPaintCssMetaData("-fx-fill", obj -> obj.fillProperty);
   protected final StyleableObjectProperty<Paint> fillProperty = new SimpleStyleableObjectProperty<>(fillCssMetaData, this, "fillProperty", DEFAULT_FILL);
   private static final Font DEFAULT_FONT = Font.getDefault();
   private static final CssMetaData<BdLabel, Font> fontCssMetaData = propertyFactory.createFontCssMetaData("-fx-font", obj -> obj.fontProperty);
   protected final StyleableObjectProperty<Font> fontProperty = new SimpleStyleableObjectProperty<>(fontCssMetaData, this, "fontProperty", DEFAULT_FONT);
   protected final StringProperty fullTextProperty = new SimpleStringProperty("");
   protected final BdText visualText = new BdText();
   protected BdText _ellipsisText = null;
   private final BooleanProperty ellipsisShownProperty = new SimpleBooleanProperty(false);
   private final WrappingTextLayout layout = this.visualText.createLayout();
   private final WrappingTextLayout visualLayout = this.visualText.createLayout();
   private BdTooltip _tooltip = null;
   final ComputedSizeProperties computedSizeProperties;

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   @Override
   public ObjectProperty<Pos> alignmentProperty() {
      return this.alignmentProperty;
   }

   @Override
   public void setAlignment(Pos alignment) {
      this.alignmentProperty.set(alignment);
   }

   @Override
   public Pos getAlignment() {
      return this.alignmentProperty.get();
   }

   @Override
   public ObjectProperty<TextAlignment> textAlignmentProperty() {
      return this.textAlignmentProperty;
   }

   @Override
   public void setTextAlignment(TextAlignment textAlignment) {
      this.textAlignmentProperty.set(textAlignment);
   }

   @Override
   public TextAlignment getTextAlignment() {
      return this.textAlignmentProperty.get();
   }

   @Override
   public BooleanProperty preferNoWordSplitProperty() {
      return this.preferNoWordSplitProperty;
   }

   @Override
   public void setPreferNoWordSplit(boolean value) {
      this.preferNoWordSplitProperty().set(value);
   }

   @Override
   public boolean getPreferNoWordSplit() {
      return this.preferNoWordSplitProperty().get();
   }

   @Override
   public BooleanProperty preferNoEllipsisProperty() {
      return this.preferNoEllipsisProperty;
   }

   @Override
   public void setPreferNoEllipsis(boolean value) {
      this.preferNoEllipsisProperty().set(value);
   }

   @Override
   public boolean getPreferNoEllipsis() {
      return this.preferNoEllipsisProperty().get();
   }

   @Override
   public IntegerProperty maxLinesProperty() {
      return this.maxLinesProperty;
   }

   @Override
   public void setMaxLines(int maxLines) {
      this.maxLinesProperty().set(maxLines);
   }

   @Override
   public int getMaxLines() {
      return this.maxLinesProperty().get();
   }

   @Override
   public ObjectProperty<Paint> fillProperty() {
      return this.fillProperty;
   }

   @Override
   public ObjectProperty<Font> fontProperty() {
      return this.fontProperty;
   }

   @Override
   public StringProperty textProperty() {
      return this.fullTextProperty;
   }

   @Override
   public void setText(String text) {
      this.fullTextProperty.set(text != null ? text : "");
   }

   @Override
   public String getText() {
      return this.fullTextProperty.get();
   }

   private BdText ellipsisText() {
      if (null == this._ellipsisText) {
         this._ellipsisText = new BdText("...");
         this._ellipsisText.fontProperty().bind(this.fontProperty());
      }

      return this._ellipsisText;
   }

   public String getEllipsis() {
      return this.ellipsisText().getText();
   }

   @Override
   public ReadOnlyBooleanProperty ellipsisShownProperty() {
      return this.ellipsisShownProperty;
   }

   @Override
   public Orientation getContentBias() {
      return Orientation.HORIZONTAL;
   }

   public WrappingTextLayout createLayout() {
      return this.visualText.createLayout();
   }

   public BdLabel() {
      this.getStyleClass().addAll("bd-label", BdFontI18n.getStyleClass(), BdLabelI18n.getStyleClass());
      ListenerHandle.<String>createReadableFor(this.getStyleClass(), added -> {
         for (BdFont cmpFont : BdFont.values()) {
            if (added.equals(cmpFont.getStyleClass())) {
               LOGGER.error("CAUTION: Font family set manually: \n --> {} ", this);
            }
         }
      }, removed -> {}).subscribe();
      this.visualText.fillProperty().bind(this.fillProperty());
      this.visualText.fontProperty().bind(this.fontProperty());
      this.visualText.textAlignmentProperty().bind(this.textAlignmentProperty);
      this.visualText.setId("txtLabel");
      ListenerHandle.createReadableFor(this.alignmentProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.textAlignmentProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.textProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.maxLinesProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.insetsProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.visualText.boundsTypeProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.visualText.layoutBoundsProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.preferNoEllipsisProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.preferNoWordSplitProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.maxWidthProperty(), this::requestLayout).subscribe();
      ListenerHandle.createReadableFor(this.maxHeightProperty(), this::requestLayout).subscribe();
      this.getChildren().add(this.visualText);
      ListenerHandle.<Boolean>createReadableFor(this.ellipsisShownProperty, isEllipsisShown -> {
         if (isEllipsisShown) {
            if (this._tooltip == null) {
               this._tooltip = new BdTooltip();
               this._tooltip.textProperty().bind(this.textProperty());
            }

            this._tooltip.install(this);
         } else if (this._tooltip != null) {
            this._tooltip.uninstall(this);
         }
      }).readAndSubscribe();
      this.computedSizeProperties = new ComputedSizeProperties(
         this,
         this::computeMinWidth,
         this::computeMinHeight,
         this::computePrefWidth,
         this::computePrefHeight,
         x$0 -> this.computeMaxWidth(x$0),
         x$0 -> this.computeMaxHeight(x$0)
      );
   }

   public BdLabel(String text) {
      this();
      this.textProperty().set(text);
   }

   public BdLabel(StringExpression textExpression) {
      this();
      this.textProperty().bind(textExpression);
   }

   public BdLabel(double x, double y, String text) {
      this(text);
      this.visualText.setX(x);
      this.visualText.setY(y);
   }

   @Override
   protected double computeMinWidth(double forHeight) {
      double minTextWidth = 0.0;
      if (1 == this.getMaxLines()) {
         if (this.getPreferNoEllipsis()) {
            minTextWidth = this.layout.getTextWidth(this.getText());
         }
      } else {
         if (this.getPreferNoWordSplit()) {
            minTextWidth = this.layout.getLongestWordWidth(this.getText());
         }

         if (this.getPreferNoEllipsis()) {
            if (-1.0 != forHeight) {
               double maxTextHeight = forHeight - this.snappedTopInset() - this.snappedBottomInset();
               double minWrappingWidthForMaxHeight = this.layout.computeMinWrappingWidthForMaxHeight(this.getText(), maxTextHeight, 1.0);
               minTextWidth = Math.max(minTextWidth, minWrappingWidthForMaxHeight);
            }

            if (0 != this.getMaxLines()) {
               double minWrappingWidthForMaxLines = this.layout.computeMinWrappingWidthForMaxLines(this.getText(), this.getMaxLines(), 1.0);
               minTextWidth = Math.max(minTextWidth, minWrappingWidthForMaxLines);
            }
         }
      }

      double minWidth = this.snappedLeftInset() + minTextWidth + this.snappedRightInset();
      minWidth = Math.min(minWidth, this.maxWidth(forHeight));
      minWidth = Math.min(minWidth, this.prefWidth(forHeight));
      return Math.max(this.snappedLeftInset() + this.ellipsisText().getWidth() + this.snappedRightInset(), minWidth);
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      double minTextHeight = 0.0;
      if (-1.0 != forWidth) {
         if (this.preferNoEllipsisProperty().get()) {
            double textWidth = forWidth - this.snappedLeftInset() - this.snappedRightInset();
            double textHeight = this.layout.computeTextHeightForMaxWidth(this.getText(), textWidth);
            if (0 != this.getMaxLines()) {
               double maxLinesHeight = this.layout.computeTextHeightForLines(this.getMaxLines());
               textHeight = Math.min(textHeight, maxLinesHeight);
            }

            minTextHeight = Math.max(minTextHeight, textHeight);
         }
      } else {
         LOGGER.debug("Request to compute min height for an undefined width - which is not possible");
      }

      double minHeight = this.snappedTopInset() + minTextHeight + this.snappedBottomInset();
      minHeight = Math.min(minHeight, this.prefHeight(forWidth));
      minHeight = Math.min(minHeight, this.maxHeight(forWidth));
      return Math.max(this.snappedTopInset() + this.layout.getLineHeight() + this.snappedBottomInset(), minHeight);
   }

   @Override
   protected double computePrefWidth(double forHeight) {
      return this.snappedLeftInset() + this.layout.getTextWidth(this.getText()) + this.snappedRightInset();
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      double prefTextHeight = this.layout.getLineHeight();
      if (-1.0 != forWidth) {
         double textWidth = forWidth - this.snappedLeftInset() - this.snappedRightInset();
         double textHeight = this.layout.computeTextHeightForMaxWidth(this.getText(), textWidth);
         if (0 != this.getMaxLines()) {
            double maxLinesHeight = this.layout.computeTextHeightForLines(this.getMaxLines());
            textHeight = Math.min(textHeight, maxLinesHeight);
         }

         prefTextHeight = Math.max(prefTextHeight, textHeight);
      } else {
         LOGGER.debug("Request to compute pref height for an undefined width - which is not possible");
      }

      return this.snappedTopInset() + prefTextHeight + this.snappedBottomInset();
   }

   public int computeTextLineCount() {
      return this.visualLayout.computeLineCount(this.visualText.getHeight());
   }

   @Override
   protected void layoutChildren() {
      double availableTextWidth = this.getWidth() - this.snappedLeftInset() - this.snappedRightInset();
      double availableTextHeight = this.getHeight() - this.snappedTopInset() - this.snappedBottomInset();
      double maxTextHeight = availableTextHeight;
      if (0 != this.getMaxLines()) {
         double maxLinesHeight = this.layout.computeTextHeightForLines(this.getMaxLines());
         maxTextHeight = Math.min(maxTextHeight, maxLinesHeight);
      }

      maxTextHeight = Math.max(this.layout.getLineHeight(), maxTextHeight);
      double fullTextHeight = this.layout.computeTextHeightForMaxWidth(this.getText(), availableTextWidth);
      String text = this.layout.composeTextForMaxWidth(this.getText(), availableTextWidth);
      boolean ellipsisNeeded = !Strings.isNullOrEmpty(text) && maxTextHeight < fullTextHeight;
      if (ellipsisNeeded) {
         int visibleIdx = 0;
         int hiddenIdx = text.length();
         String visibleText = this.ellipsisText().getText();

         while (visibleIdx < hiddenIdx) {
            int idx = (visibleIdx + hiddenIdx) / 2;
            String subtextWithEllipsis = text.substring(0, idx + 1) + this.ellipsisText().getText();
            double subtextHeight = this.visualLayout.computeTextHeightForMaxWidth(subtextWithEllipsis, availableTextWidth);
            if (subtextHeight <= maxTextHeight) {
               visibleText = subtextWithEllipsis;
               if (idx == visibleIdx) {
                  break;
               }

               visibleIdx = idx;
            } else {
               hiddenIdx = idx;
            }
         }

         this.visualText.setText(visibleText);
      } else {
         this.visualText.setText(text);
      }

      this.visualText.setWrappingWidth(availableTextWidth);
      this.ellipsisShownProperty.set(ellipsisNeeded);
      this.layoutInArea(
         this.visualText,
         this.snappedLeftInset(),
         this.snappedTopInset(),
         availableTextWidth,
         availableTextHeight,
         0.0,
         this.getAlignment().getHpos(),
         this.getAlignment().getVpos()
      );
   }

   @Override
   public ComputedSizeProperties getComputedSizeProperties() {
      return this.computedSizeProperties;
   }

   public int compareTo(@NotNull BdLabel other) {
      return String.CASE_INSENSITIVE_ORDER.compare(this.getText(), other.getText());
   }
}
