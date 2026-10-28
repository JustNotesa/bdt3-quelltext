package com.bosch.ebike.diagnostic.base.ui.control.progressbar;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.SizeProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.BdFontWeight;
import javafx.animation.FadeTransition;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.PseudoClass;
import javafx.geometry.Bounds;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextBoundsType;
import javafx.util.Duration;

public class BdProgressBar extends VBox implements BdProgressBarBase {
   protected FadeTransition pulseAnimation;
   protected final ObjectProperty<BdIcon> iconProperty = new SimpleObjectProperty<>();
   private final IntegerProperty percentProperty = new SimpleIntegerProperty();
   private final StringProperty descriptionProperty = new SimpleStringProperty();
   private final ControlBaseBehavior baseBehavior;
   protected final ObjectProperty<BdProgressBarBase.State> stateProperty = new SimpleObjectProperty<>();
   protected final ObjectProperty<BdProgressBarBase.LabelMode> labelModeProperty = new SimpleObjectProperty<>();

   @Override
   public ControlBase getBaseImpl() {
      return this.baseBehavior;
   }

   @Override
   public IntegerProperty percentProperty() {
      return this.percentProperty;
   }

   @Override
   public StringProperty descriptionTextProperty() {
      return this.descriptionProperty;
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.iconProperty;
   }

   @Override
   public ObjectProperty<BdProgressBarBase.State> stateProperty() {
      return this.stateProperty;
   }

   public BdProgressBarBase.State getState() {
      return this.stateProperty.get();
   }

   public void setState(BdProgressBarBase.State state) {
      this.stateProperty.set(state);
   }

   @Override
   public ObjectProperty<BdProgressBarBase.LabelMode> labelModeProperty() {
      return this.labelModeProperty;
   }

   public BdProgressBarBase.LabelMode getLabelMode() {
      return this.labelModeProperty.get();
   }

   public void setLabelMode(BdProgressBarBase.LabelMode labelMode) {
      this.labelModeProperty.set(labelMode);
   }

   public BdProgressBar() {
      this(BdProgressBarBase.LabelMode.OUTER);
   }

   public BdProgressBar(BdProgressBarBase.LabelMode labelMode) {
      this.getStyleClass().add("bd-progress-bar");
      this.baseBehavior = new ControlBaseBehavior(this);
      this.labelModeProperty.set(labelMode);
      this.createLabel();
      this.createProgressBar();
      ListenerHandle.<BdProgressBarBase.LabelMode>createReadableFor(this.labelModeProperty, newLabelMode -> {
         if (SizeProperties.isRegionSizeCode(this.getMaxHeight())) {
            this.setMaxHeight(newLabelMode == BdProgressBarBase.LabelMode.OUTER ? -1.0 : Double.NEGATIVE_INFINITY);
         }
      }).readAndSubscribe();
   }

   private void createLabel() {
      BdIconView iconView = new BdIconView();
      iconView.getStyleClass().addAll("bd-progress-bar-icon", BdFontWeight.BOLD.getStyleClass());
      iconView.visibleProperty().bind(iconView.iconProperty().isNotNull());
      iconView.managedProperty().bind(iconView.visibleProperty());
      ListenerHandle.createReadableFor(this.iconProperty, iconView::setIcon).subscribe();
      this.getChildren().add(iconView);
      BdText numberText = new BdText();
      numberText.setBoundsType(TextBoundsType.LOGICAL_VERTICAL_CENTER);
      numberText.getStyleClass().addAll("bd-progress-bar-number", BdFontWeight.BOLD.getStyleClass());
      numberText.textProperty().bind(Bindings.createStringBinding(() -> String.valueOf(this.percentProperty().get()), this.percentProperty));
      numberText.setId("progressValue");
      BdText percentText = new BdText("%");
      percentText.setBoundsType(TextBoundsType.LOGICAL_VERTICAL_CENTER);
      percentText.getStyleClass().addAll("bd-progress-bar-percent", BdFontWeight.BOLD.getStyleClass());
      percentText.setId("progressLabel");
      percentText.translateYProperty().bind(Bindings.createDoubleBinding(() -> {
         double numberTextBottomSpace = numberText.getHeight() - numberText.getBaselineOffset();
         double percentTextBottomSpace = percentText.getHeight() - percentText.getBaselineOffset();
         return percentTextBottomSpace - numberTextBottomSpace;
      }, numberText.layoutBoundsProperty(), percentText.layoutBoundsProperty()));
      HBox labelBox = new HBox(numberText, percentText);
      labelBox.getStyleClass().add("bd-progress-bar-label-box");
      labelBox.visibleProperty().bind(iconView.visibleProperty().not());
      labelBox.managedProperty().bind(iconView.managedProperty().not());
      StackPane scalePane = new StackPane(labelBox, iconView);
      scalePane.getStyleClass().add("bd-progress-bar-scale-pane");
      scalePane.setMinWidth(Double.NEGATIVE_INFINITY);
      scalePane.setMinHeight(Double.NEGATIVE_INFINITY);
      scalePane.setMaxWidth(Double.NEGATIVE_INFINITY);
      scalePane.setMaxHeight(Double.NEGATIVE_INFINITY);
      StackPane labelPane = new StackPane(scalePane);
      labelPane.setAlignment(Pos.BOTTOM_CENTER);
      VBox.setVgrow(labelPane, Priority.ALWAYS);
      labelPane.visibleProperty().bind(this.labelModeProperty.isEqualTo(BdProgressBarBase.LabelMode.OUTER));
      labelPane.managedProperty().bind(labelPane.visibleProperty());
      this.getChildren().add(labelPane);
      DoubleBinding scaleBinding = Bindings.createDoubleBinding(() -> {
         Bounds layoutBounds = scalePane.layoutBoundsProperty().get();
         Bounds maxLayoutBounds = labelPane.layoutBoundsProperty().get();
         double scaleX = maxLayoutBounds.getWidth() / layoutBounds.getWidth();
         double scaleY = maxLayoutBounds.getHeight() / layoutBounds.getHeight();
         return Math.min(scaleX, scaleY);
      }, scalePane.layoutBoundsProperty(), labelPane.layoutBoundsProperty(), labelBox.visibleProperty());
      scalePane.scaleXProperty().bind(scaleBinding);
      scalePane.scaleYProperty().bind(scaleBinding);
      scalePane.translateYProperty()
         .bind(Bindings.createDoubleBinding(() -> scalePane.layoutBoundsProperty().get().getHeight() * (1.0 - scaleBinding.get()) * 0.5, scaleBinding));
   }

   private void createProgressBar() {
      StackPane progressBar = new StackPane();
      progressBar.getStyleClass().add("bd-progress-bar-bar");
      this.getChildren().add(progressBar);
      StackPane progressBarFill = new StackPane();
      progressBarFill.getStyleClass().add("bd-progress-bar-bar-fill");
      progressBarFill.maxWidthProperty()
         .bind(
            Bindings.createDoubleBinding(
               () -> progressBar.widthProperty().get() * (this.percentProperty.get() / 100.0), progressBar.widthProperty(), this.percentProperty()
            )
         );
      progressBar.getChildren().add(progressBarFill);
      this.pulseAnimation = new FadeTransition();
      this.pulseAnimation.setDuration(Duration.millis(500.0));
      this.pulseAnimation.setFromValue(1.0);
      this.pulseAnimation.setToValue(0.4);
      this.pulseAnimation.setCycleCount(-1);
      this.pulseAnimation.setAutoReverse(true);
      this.pulseAnimation.setNode(progressBarFill);
      ListenerHandle.<BdProgressBarBase.State>createFor(this.stateProperty, (obj, oldState, newState) -> {
         if (oldState != null) {
            this.pseudoClassStateChanged(PseudoClass.getPseudoClass(oldState.name()), false);
         }

         if (newState != null) {
            this.pseudoClassStateChanged(PseudoClass.getPseudoClass(newState.name()), true);
         }

         if (this.stateProperty.get() == BdProgressBarBase.State.ACTIVE) {
            this.pulseAnimation.play();
         } else {
            this.pulseAnimation.stop();
            this.pulseAnimation.getNode().setOpacity(1.0);
         }
      }).subscribe();
      this.stateProperty.set(BdProgressBarBase.State.PASSIVE);
      BdText numberText = new BdText();
      numberText.getStyleClass().addAll("bd-progress-bar-inner-number", BdFontWeight.BOLD.getStyleClass());
      numberText.textProperty().bind(Bindings.createStringBinding(() -> String.valueOf(this.percentProperty().get()), this.percentProperty));
      numberText.setId("progressValue");
      BdText percentText = new BdText("%");
      percentText.getStyleClass().addAll("bd-progress-bar-inner-percent", BdFontWeight.BOLD.getStyleClass());
      percentText.setId("progressLabel");
      HBox numberPercentageBox = new HBox(numberText, percentText);
      numberPercentageBox.getStyleClass().add("bd-progress-bar-inner-number-percentage-box");
      BdText descriptionText = new BdText();
      descriptionText.getStyleClass().add("bd-progress-bar-inner-description");
      descriptionText.textProperty().bind(Bindings.createStringBinding(() -> this.descriptionTextProperty().get(), this.descriptionProperty));
      descriptionText.setId("progressDescription");
      StackPane descriptionBox = new StackPane(descriptionText);
      descriptionBox.paddingProperty()
         .bind(
            Bindings.createObjectBinding(
               () -> new Insets(
                  0.0, 0.0, numberText.getHeight() - numberText.getBaselineOffset() - (descriptionText.getHeight() - descriptionText.getBaselineOffset()), 0.0
               ),
               numberText.baselineOffsetProperty(),
               descriptionText.baselineOffsetProperty()
            )
         );
      HBox labelBox = new HBox(numberPercentageBox, descriptionBox);
      labelBox.getStyleClass().add("bd-progress-bar-inner-label-box");
      labelBox.visibleProperty().bind(this.labelModeProperty.isEqualTo(BdProgressBarBase.LabelMode.INNER));
      labelBox.managedProperty().bind(labelBox.visibleProperty());
      progressBar.getChildren().add(labelBox);
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.backgroundTypeProperty().set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.backgroundTypeProperty().get();
   }
}
