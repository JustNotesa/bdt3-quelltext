package com.bosch.ebike.diagnostic.bdp.ui.view.confirmation;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;

public class ConfirmationPopup extends BdViewPopup<ConfirmationView, ConfirmationViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.CONFIRMATION;

   @Inject
   public ConfirmationPopup(
      @Assisted Consumer<Boolean> consumer,
      @Assisted BooleanProperty dontAskAgainProperty,
      @Assisted("localizedType") String localizedType,
      @Assisted("localizedName") String localizedName,
      BdFluentViewLoader viewLoader
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      dontAskAgainProperty.unbind();
      dontAskAgainProperty.bind(this.getViewModel().dontAskAgainProperty());
      this.getViewModel().setLocalizedName(localizedName);
      this.getViewModel().setLocalizedType(localizedType);
   }

   @Override
   protected void bindActions() {
      this.getView().getBtnYes().setOnAction(e -> this.close(true));
      this.getView().getBtnCancel().setOnAction(e -> this.close(false));
   }

   public interface Provider {
      ConfirmationPopup get(Consumer<Boolean> consumer, BooleanProperty dontAskAgainProperty, @Assisted("localizedType") String localizedType, @Assisted("localizedName") String localizedName);
   }
}
