package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringExpression;

public class BulkOperationRetryPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Boolean> {
   public static final String BULK_OPERATION_RETRY_POPUP_ID = "bulkOperationRetryPopup";
   private static final PopupPriority popupPriority = PopupPriority.BULK_OPERATION_RETRY;

   @Inject
   BulkOperationRetryPopup(
      @Assisted Consumer<Boolean> consumer,
      @Assisted Boolean isError,
      @Assisted StringExpression description,
      BdPropertiesFactory propertiesFactory,
      BdFluentViewLoader viewLoader
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().idProperty().set("bulkOperationRetryPopup");
      TxtProperties sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.closeActionProperty().set(() -> this.close(null));
      vm.addPrimaryButton(sharedProperties.ok(), () -> this.close(null), "okayButton");
      if (isError) {
         vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
         vm.iconColorProperty().set(BdColor.ERROR);
      } else {
         vm.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      }

      vm.descriptionTextProperty().bind(description);
   }

   public interface Provider {
      BulkOperationRetryPopup get(Consumer<Boolean> consumer, Boolean isError, StringExpression description);
   }
}
