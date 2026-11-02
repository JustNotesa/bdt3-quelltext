package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.property.StringProperty;

public class ActuatorTestErrorHint extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final PopupPriority popupPriority = PopupPriority.ACUTATOR_TEST_ERROR_HINT;

   @Inject
   public ActuatorTestErrorHint(@Assisted StringProperty errorHintText, UiParticipantMixin participant, BdFluentViewLoader viewLoader) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      viewModel.descriptionTextProperty().set(errorHintText.get());
      viewModel.closeActionProperty().set(() -> {
         participant.unsubscribeAllFromDataPoint(RemoteControl.INSTANCE.getDataPoints().getConnectedState());
         this.close(null);
      });
      participant.subscribeToDataPointFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), connected -> {
         if (connected == EConnectedState.DISCONNECTED) {
            viewModel.closeActionProperty().get().run();
         }
      });
   }

   public interface Provider {
      ActuatorTestErrorHint get(StringProperty errorHintText);
   }
}
