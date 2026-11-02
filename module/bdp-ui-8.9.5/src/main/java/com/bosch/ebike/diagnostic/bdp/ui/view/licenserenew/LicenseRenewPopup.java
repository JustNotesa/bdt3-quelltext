package com.bosch.ebike.diagnostic.bdp.ui.view.licenserenew;

import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.licensing.LicenseRenewState;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.property.ObjectProperty;

public class LicenseRenewPopup extends BdViewPopup<LicenseRenewPopupView, LicenseRenewPopupViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.CERTIFICATE_RENEWAL_PROGRESS;

   @Inject
   public LicenseRenewPopup(@Assisted Consumer<Boolean> consumer, @Assisted ObjectProperty<LicenseRenewState> licenseRenewState, @Assisted Runnable retryAction) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority());
      this.getViewModel().licenseStateProperty().bindBidirectional(licenseRenewState);
      Runnable closePopup = () -> this.close(this.getViewModel().getLicenseState() == LicenseRenewState.SUCCESS);
      this.getViewModel().setCanceledViewCancelButtonClicked(() -> this.close(false));
      this.getViewModel().setCanceledViewTryAgainButtonClicked(retryAction);
      this.getViewModel().setFailedViewTryAgainButtonClicked(retryAction);
      this.getViewModel().setFailedViewCancelButtonClicked(closePopup);
      this.getViewModel().setSuccessViewOkButtonClicked(closePopup);
      this.getViewModel().setCloseIconAction(closePopup);
      licenseRenewState.set(LicenseRenewState.RENEW);
   }

   @Override
   protected void bindActions() {
   }

   public interface Provider {
      LicenseRenewPopup get(Consumer<Boolean> consumer, ObjectProperty<LicenseRenewState> licenseRenewState, Runnable retryAction);
   }
}
