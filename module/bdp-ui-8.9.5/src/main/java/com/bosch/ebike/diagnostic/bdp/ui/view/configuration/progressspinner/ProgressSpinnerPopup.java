package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.progressspinner;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProgressSpinnerPopup extends BdViewPopup<ProgressSpinnerView, ProgressSpinnerViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProgressSpinnerPopup.class);
   protected final SubscribableProgress progressToWaitFor;

   @Inject
   public ProgressSpinnerPopup(
      BdFluentViewLoader viewLoader,
      @Assisted ProgressSpinnerTexts texts,
      @Assisted SubscribableProgress progressToWaitFor,
      @Assisted PopupPriority popupPriority
   ) {
      super(discard -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.progressToWaitFor = progressToWaitFor;
      this.getView().bindTexts(texts, progressToWaitFor);
   }

   @Override
   protected void bindActions() {
   }

   @Override
   public void show() {
      super.show();
      this.progressToWaitFor.subscribeAndReadCompleted(b -> {
         if (Boolean.TRUE.equals(b)) {
            this.close((Void)null);
         }
      });
      this.progressToWaitFor.subscribeAndReadAborted(abortedReason -> {
         if (abortedReason != null) {
            EitherUtils.log(LOGGER, abortedReason);
            this.close((Void)null);
         }
      });
   }

   public void close(@Nullable Void result) {
      super.close(result);
      this.getView().destroyAnimation();
   }

   public interface Provider {
      ProgressSpinnerPopup get(ProgressSpinnerTexts texts, SubscribableProgress progressToWaitFor, PopupPriority popupPriority);
   }
}
