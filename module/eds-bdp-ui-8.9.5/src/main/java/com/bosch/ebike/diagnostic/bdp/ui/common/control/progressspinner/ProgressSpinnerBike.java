package com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.List;
import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.CacheHint;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

public class ProgressSpinnerBike extends StackPane implements ProgressSpinnerBikeBase {
   private final BooleanProperty isSpinning = new SimpleBooleanProperty(false);
   private final Image imageBikeFrame = new Image("/images/bdp/eBike_noWheels.png");
   private static final double FRAME_BOTTOM_SPACE = 21.0;
   private static final double FRAME_AXIS_DIAMETER = 12.0;
   private final ProgressSpinnerBikeWheel frontWheel = new ProgressSpinnerBikeWheel();
   private final ProgressSpinnerBikeWheel rearWheel = new ProgressSpinnerBikeWheel();
   private final ImageView icoBikeFrame = new ImageView();
   private final RotateTransition frontWheelRotateTransition = new RotateTransition(new Duration(2500.0), this.frontWheel);
   private final RotateTransition rearWheelRotateTransition = new RotateTransition(new Duration(2500.0), this.rearWheel);

   public ProgressSpinnerBike() {
      this.initLayout();
      this.initRotateTransitions();
      this.initListener();
   }

   private void initLayout() {
      this.frontWheel.setCacheShape(true);
      this.frontWheel.setCache(true);
      this.frontWheel.setCacheHint(CacheHint.ROTATE);
      StackPane.setAlignment(this.frontWheel, Pos.BOTTOM_RIGHT);
      this.rearWheel.setCacheShape(true);
      this.rearWheel.setCache(true);
      this.rearWheel.setCacheHint(CacheHint.ROTATE);
      StackPane.setAlignment(this.rearWheel, Pos.BOTTOM_LEFT);
      this.icoBikeFrame.setImage(this.imageBikeFrame);
      StackPane.setAlignment(this.icoBikeFrame, Pos.TOP_CENTER);
      double horizontalSpacing = 30.0;
      double verticalSpacing = 9.0;
      StackPane.setMargin(this.icoBikeFrame, new Insets(0.0, horizontalSpacing, verticalSpacing, horizontalSpacing));
      this.setMaxSize(Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY);
      this.getChildren().addAll(this.frontWheel, this.rearWheel, this.icoBikeFrame);
   }

   private void initRotateTransitions() {
      List.of(this.frontWheelRotateTransition, this.rearWheelRotateTransition).forEach(transition -> {
         transition.setFromAngle(0.0);
         transition.setToAngle(360.0);
         transition.setCycleCount(-1);
         transition.setInterpolator(Interpolator.LINEAR);
      });
   }

   private void initListener() {
      ListenerHandle.<Boolean>createReadableFor(this.isSpinningProperty(), isSpinningNewValue -> {
         if (Boolean.TRUE.equals(isSpinningNewValue)) {
            Platform.runLater(() -> {
               this.frontWheelRotateTransition.play();
               this.rearWheelRotateTransition.play();
            });
         } else {
            Platform.runLater(() -> {
               this.frontWheelRotateTransition.stop();
               this.rearWheelRotateTransition.stop();
            });
         }
      }).readAndSubscribe();
   }

   @Override
   public BooleanProperty isSpinningProperty() {
      return this.isSpinning;
   }

   @Override
   public boolean isSpinning() {
      return this.isSpinning.get();
   }

   @Override
   public void setSpinning(boolean isSpinning) {
      this.isSpinning.set(isSpinning);
   }

   @Override
   public RotateTransition getFrontWheelRotateTransition() {
      return this.frontWheelRotateTransition;
   }

   @Override
   public RotateTransition getRearWheelRotateTransition() {
      return this.rearWheelRotateTransition;
   }
}
