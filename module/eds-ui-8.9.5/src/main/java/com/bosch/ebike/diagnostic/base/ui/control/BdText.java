package com.bosch.ebike.diagnostic.base.ui.control;

import com.bosch.ebike.diagnostic.base.ui.control.text.SpaceAndHyphenWrappingTextLayout;
import com.bosch.ebike.diagnostic.base.ui.control.text.WrappingTextLayout;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFontWeight;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import com.sun.javafx.scene.control.skin.Utils;
import java.util.List;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ObjectProperty;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextBoundsType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdText extends Text {
   static final Logger LOGGER = LoggerFactory.getLogger(BdText.class);
   public static final String TXT_LABEL = "txtLabel";
   private static final StyleablePropertyFactory<BdText> propertyFactory;
   private static final CssMetaData<BdText, BdFontWeight> fontWeightCssMetaData;
   private final StyleableObjectProperty<BdFontWeight> fontWeightProperty;
   private final WrappingTextLayout layout;

   static boolean isUtilsBuggy() {
      String text = "Thisisjustanexampletextfortestpurpose";
      Font font = Font.font("Bosch Sans Regular", FontWeight.NORMAL, FontPosture.REGULAR, 14.0);
      double res1 = Utils.computeTextHeight(font, text, 0.0, 0.0, TextBoundsType.LOGICAL);
      double res2 = Utils.computeTextHeight(font, text, 0.0, 0.0, TextBoundsType.LOGICAL_VERTICAL_CENTER);
      double res3 = Utils.computeTextHeight(font, text, 0.0, 0.0, TextBoundsType.LOGICAL);
      return res1 == res2 || res2 == res3;
   }

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   public ObjectProperty<BdFontWeight> fontWeightProperty() {
      return this.fontWeightProperty;
   }

   public void setFontWeight(BdFontWeight fontWeight) {
      this.fontWeightProperty().set(fontWeight);
   }

   public BdFontWeight getFontWeight() {
      return this.fontWeightProperty().get();
   }

   public WrappingTextLayout createLayout() {
      return new SpaceAndHyphenWrappingTextLayout(this.fontProperty(), this.boundsTypeProperty(), this.lineSpacingProperty());
   }

   public WrappingTextLayout getInternalLayout() {
      return this.layout;
   }

   public BdText() {
      this.fontWeightProperty = new SimpleStyleableObjectProperty<>(fontWeightCssMetaData, this, "fontWeightProperty");
      this.layout = this.createLayout();
      this.getStyleClass().addAll("bd-text", BdFontI18n.getStyleClass());
      this.addFontWeightSupport();
   }

   public BdText(String text) {
      this();
      this.setText(text);
      this.setId("txtLabel");
   }

   public BdText(StringExpression textExpression) {
      this();
      this.textProperty().bind(textExpression);
   }

   protected void addFontWeightSupport() {
      ListenerHandle.<BdFontWeight>createFor(this.fontWeightProperty, (prevFontWeight, currFontWeight) -> {
         if (prevFontWeight != null) {
            this.getStyleClass().remove(prevFontWeight.getStyleClass());
         }

         if (currFontWeight != null) {
            this.getStyleClass().add(currFontWeight.getStyleClass());
         }
      }).subscribe();
   }

   public double getWidth() {
      return this.getLayoutBounds().getWidth();
   }

   public double getHeight() {
      return this.getLayoutBounds().getHeight();
   }

   static {
      if (isUtilsBuggy()) {
         LOGGER.error(
            "PrismFontFactory caching bug not fixed\n\n-----------------------------------------------------------------------------------\n| CAUTION: Utils computations may be incorrect under certain circumstances.       |\n| To solve this, please pass the following Java runtime parameter during startup: |\n| -Dprism.cacheLayoutSize=0                                                       |\n-----------------------------------------------------------------------------------\n"
         );
      }

      propertyFactory = new StyleablePropertyFactory<>(Text.getClassCssMetaData());
      fontWeightCssMetaData = propertyFactory.createEnumCssMetaData(BdFontWeight.class, "-bd-font-weight", s -> s.fontWeightProperty);
   }
}
