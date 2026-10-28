package com.bosch.ebike.diagnostic.bdp.ui.common.control.progressspinner;

import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.CacheHint;
import javafx.util.Duration;

public class ProgressSpinnerSingleIcon extends BdStackPane implements ProgressSpinnerSingleIconBase {
   public static final String SPINNER_ICO_ID = "progress-spinner-icon";
   private final BdIconView spinningIcon = new BdIconView("progress-spinner-icon");
   private final RotateTransition rotateTransition = new RotateTransition(new Duration(2500.0), this.spinningIcon);
   private final BooleanProperty isSpinning = new SimpleBooleanProperty(false);

   public ProgressSpinnerSingleIcon() {
      this.spinningIcon.setCacheShape(true);
      this.spinningIcon.setCache(true);
      this.spinningIcon.setCacheHint(CacheHint.ROTATE);
      this.getChildren().add(this.spinningIcon);
      this.initRotateTransitionBehaviour();
      this.initListener();
   }

   private void initListener() {
      ListenerHandle.<Boolean>createReadableFor(this.isSpinningProperty(), isSpinningNewValue -> {
         if (Boolean.TRUE.equals(isSpinningNewValue)) {
            Platform.runLater(this.rotateTransition::play);
         } else {
            Platform.runLater(() -> {
               this.rotateTransition.stop();
               this.spinningIcon.setRotate(0.0);
            });
         }
      }).readAndSubscribe();
   }

   private void initRotateTransitionBehaviour() {
      this.rotateTransition.setFromAngle(0.0);
      this.rotateTransition.setToAngle(360.0);
      this.rotateTransition.setCycleCount(-1);
      this.rotateTransition.setInterpolator(Interpolator.LINEAR);
   }

   @Override
   public RotateTransition getRotateTransition() {
      return this.rotateTransition;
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
}
