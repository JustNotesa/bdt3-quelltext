package com.bosch.ebike.diagnostic.base.ui.control.link;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLinkProperty;
import com.bosch.ebike.diagnostic.base.ui.style.font.BdFontI18n;
import com.sun.javafx.scene.control.LabeledText;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.util.Duration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdLink extends Button {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdLink.class);
   private static final String CLASS_NAME = "bd-link";
   private static final String CLASS_NAME_PREFIX = "bd-link--";
   private static final Integer TEXT_GAP_TINY = 4;
   private static final Integer TEXT_GAP_SMALL = 6;
   private static final Integer TEXT_GAP_LARGE = 10;
   private static final Integer TEXT_GAP_TINY_HOVERED = 11;
   private static final Integer TEXT_GAP_SMALL_HOVERED = 14;
   private static final Integer TEXT_GAP_LARGE_HOVERED = 20;
   public static final int HOVER_ANIMATION_DURATION_MILLIS = 300;
   private final BdLinkProperty linkProperty;
   private final DoubleBinding iconTextGapBindingResultAnimated;
   private final DoubleBinding iconTextGapBindingResultNotAnimated;
   private final BdIconView arrowIcon;
   private final Timeline animationForIconTextGap = new Timeline();

   public BdLinkProperty linkProperty() {
      return this.linkProperty;
   }

   public BdLink() {
      this.setBaseStyleClass();
      this.assignProperFont();
      this.linkProperty = new BdLinkProperty();
      ListenerHandle.<BdLink.Size>createReadableFor(this.linkProperty.sizeProperty(), size -> {
         String styleClass = "bd-link--" + size.name().toLowerCase();
         this.getStyleClass().add(styleClass);
         BdListenerUtils.onceValueChanged(this.linkProperty.sizeProperty(), () -> this.getStyleClass().remove(styleClass));
      }).readAndSubscribe();
      ListenerHandle.<BdLink.Type>createReadableFor(this.linkProperty.typeProperty(), type -> {
         String styleClass = "bd-link--" + type.name().toLowerCase();
         this.getStyleClass().add(styleClass);
         BdListenerUtils.onceValueChanged(this.linkProperty.typeProperty(), () -> this.getStyleClass().remove(styleClass));
      }).readAndSubscribe();
      this.textProperty().bindBidirectional(this.linkProperty.textProperty());
      this.visibleProperty().bindBidirectional(this.linkProperty.visibleProperty());
      this.managedProperty().bindBidirectional(this.linkProperty.managedProperty());
      this.disableProperty().bindBidirectional(this.linkProperty.disableProperty());
      this.arrowIcon = new BdIconView();
      this.iconTextGapBindingResultAnimated = new DoubleBinding() {
         {
            super.bind(BdLink.this.hoverProperty());
         }

         @Override
         protected double computeValue() {
            return BdLink.this.calculateTheTextIconGap();
         }
      };
      this.iconTextGapBindingResultNotAnimated = new DoubleBinding() {
         {
            super.bind(BdLink.this.linkProperty.sizeProperty(), BdLink.this.linkProperty.typeProperty());
         }

         @Override
         protected double computeValue() {
            return BdLink.this.calculateTheTextIconGap();
         }
      };
      this.initIcon();
   }

   void assignProperFont() {
      ListenerHandle.<Node>createReadableFor(this.getChildren(), addedChild -> {
         if (addedChild instanceof LabeledText) {
            addedChild.getStyleClass().add(BdFontI18n.getStyleClass());
         }
      }, removedChild -> {
         if (removedChild instanceof LabeledText) {
            removedChild.getStyleClass().remove(BdFontI18n.getStyleClass());
         }
      }).readAndSubscribe();
   }

   private void initIcon() {
      this.contentDisplayProperty().setValue(ContentDisplay.RIGHT);
      this.arrowIcon.setIcon(BdIcon.FORWARD_RIGHT);
      this.setGraphic(this.arrowIcon);
      this.arrowIcon
         .visibleProperty()
         .bind(
            BooleanBinding.booleanExpression(
               this.linkProperty.typeProperty().isEqualTo(BdLink.Type.PRIMARY).or(this.linkProperty.typeProperty().isEqualTo(BdLink.Type.SECONDARY))
            )
         );
      this.arrowIcon.managedProperty().bind(this.arrowIcon.visibleProperty());
      this.arrowIcon.setId("icoArrow");
      this.iconTextGapBindingResultAnimated.addListener((observable, oldValue, newValue) -> {
         this.stopAndClearHoverAnimation();
         this.createAndPlayIconAnimation(this.graphicTextGapProperty(), newValue);
      });
      this.iconTextGapBindingResultNotAnimated.addListener((observable, oldValue, newValue) -> {
         this.stopAndClearHoverAnimation();
         this.graphicTextGapProperty().setValue(newValue);
      });
   }

   @Override
   public void fire() {
      LOGGER.info("Triggered '{}' link (ID '{}')", this.linkProperty.textProperty().get(), this.getId());
      super.fire();
   }

   private void stopAndClearHoverAnimation() {
      this.animationForIconTextGap.stop();
      this.animationForIconTextGap.getKeyFrames().clear();
   }

   private final double calculateTheTextIconGap() {
      if (this.linkProperty.typeProperty() != null
         && this.linkProperty.sizeProperty() != null
         && this.linkProperty.typeProperty().get() != null
         && this.linkProperty.sizeProperty().get() != null) {
         double retVal = 0.0;
         if (BdLink.Type.PRIMARY.equals(this.linkProperty.typeProperty().get()) || BdLink.Type.SECONDARY.equals(this.linkProperty.typeProperty().get())) {
            switch ((BdLink.Size)this.linkProperty.sizeProperty().get()) {
               case TINY:
                  retVal = (this.hoverProperty().get() ? TEXT_GAP_TINY_HOVERED : TEXT_GAP_TINY).intValue();
                  break;
               case SMALL:
                  retVal = (this.hoverProperty().get() ? TEXT_GAP_SMALL_HOVERED : TEXT_GAP_SMALL).intValue();
                  break;
               case LARGE:
                  retVal = (this.hoverProperty().get() ? TEXT_GAP_LARGE_HOVERED : TEXT_GAP_LARGE).intValue();
            }
         }

         return retVal;
      } else {
         return 0.0;
      }
   }

   private final void createAndPlayIconAnimation(DoubleProperty propertyToBeAnimated, Number newValue) {
      this.animationForIconTextGap.setAutoReverse(false);
      this.animationForIconTextGap.setCycleCount(1);
      this.animationForIconTextGap.getKeyFrames().add(new KeyFrame(Duration.millis(300.0), new KeyValue(propertyToBeAnimated, newValue)));
      this.animationForIconTextGap.playFromStart();
   }

   public final BdLink.Size getSize() {
      return this.linkProperty.sizeProperty().get();
   }

   public final ObjectProperty<BdLink.Size> sizeProperty() {
      return this.linkProperty.sizeProperty();
   }

   public final void setSize(BdLink.Size size) {
      this.sizeProperty().set(size);
   }

   public final BdLink.Type getType() {
      return this.linkProperty.typeProperty().get();
   }

   public final ObjectProperty<BdLink.Type> typeProperty() {
      return this.linkProperty.typeProperty();
   }

   public final void setType(BdLink.Type type) {
      this.typeProperty().set(type);
   }

   private void setBaseStyleClass() {
      this.getStyleClass().add("bd-link");
   }

   @Override
   protected double computeMinWidth(double height) {
      double remainingTravelDistance = 0.0;
      switch ((BdLink.Size)this.sizeProperty().get()) {
         case TINY:
            remainingTravelDistance = TEXT_GAP_TINY_HOVERED.intValue() - this.graphicTextGapProperty().get();
            break;
         case SMALL:
            remainingTravelDistance = TEXT_GAP_SMALL_HOVERED.intValue() - this.graphicTextGapProperty().get();
            break;
         case LARGE:
            remainingTravelDistance = TEXT_GAP_LARGE_HOVERED.intValue() - this.graphicTextGapProperty().get();
      }

      return super.computePrefWidth(height) + remainingTravelDistance;
   }

   public enum Size {
      TINY,
      SMALL,
      LARGE;
   }

   public enum Type {
      PRIMARY,
      SECONDARY,
      TERTIARY,
      INLINE;
   }
}
