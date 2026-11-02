package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.speedindicator.SpeedIndicatorView;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttester.speedindicator.SpeedIndicatorViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class SpeedIndicatorPopup extends BdViewPopup<SpeedIndicatorView, SpeedIndicatorViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.SPEED_IDENTICATOR;

   @Inject
   SpeedIndicatorPopup(
      @Assisted EventHandler<ActionEvent> onClose, @Assisted StringProperty speedText, @Assisted BooleanProperty testSuccessful, BdFluentViewLoader loader
   ) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      this.getPopup().setDarkenAndBlurEffectVisible(false);
      this.getViewModel().getCloseButtonProperty().setOnAction(onClose);
      this.getViewModel().speedText().bind(speedText);
      this.getViewModel().testSuccessful().bind(testSuccessful);
   }

   @Override
   protected void bindActions() {
   }

   public interface Provider {
      SpeedIndicatorPopup get(EventHandler<ActionEvent> onClose, StringProperty speedText, BooleanProperty testSuccessful);
   }
}
