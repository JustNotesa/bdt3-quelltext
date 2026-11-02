package com.bosch.ebike.diagnostic.bdp.ui.view.remoteconfigurationchange.uploadchange;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle.State;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class UploadChangeViewPopup extends BdViewPopup<UploadChangeView, UploadChangeViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.UPLOAD_CHANGE;

   @Inject
   UploadChangeViewPopup(
      @Assisted Consumer<Boolean> onDone,
      @Assisted String serviceCaseId,
      @Assisted List<DataComparer.BdDetailChanged<?>> configurationChangeList,
      @Assisted Supplier<SubscribableProgress> uploadAction,
      BdFluentViewLoader viewLoader
   ) {
      super(onDone, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.initView(serviceCaseId, uploadAction);
      this.initViewModel(configurationChangeList);
   }

   private void initViewModel(List<DataComparer.BdDetailChanged<?>> configurationChangeList) {
      this.getViewModel().setBdDetailChangedList(configurationChangeList);
      this.getViewModel()
         .setCloseHandler(
            () -> this.getPopup().popupDone(State.COMPLETE.equals(this.getViewModel().getBikeConfigurationTransferViewModel().stateProperty().get()))
         );
   }

   private void initView(String serviceCaseId, Supplier<SubscribableProgress> uploadAction) {
      this.getView().exchangeTexts(serviceCaseId);
      this.getView().setStartCommand(uploadAction);
   }

   @Override
   protected void bindActions() {
   }

   public interface Provider {
      UploadChangeViewPopup get(Consumer<Boolean> onDone, String serviceCaseId, List<DataComparer.BdDetailChanged<?>> configurationChangeList, Supplier<SubscribableProgress> uploadAction);
   }
}
