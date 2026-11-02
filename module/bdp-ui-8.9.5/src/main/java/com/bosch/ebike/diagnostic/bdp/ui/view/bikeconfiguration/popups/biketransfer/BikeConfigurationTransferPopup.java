package com.bosch.ebike.diagnostic.bdp.ui.view.bikeconfiguration.popups.biketransfer;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.function.Consumer;
import javafx.collections.FXCollections;

public class BikeConfigurationTransferPopup extends BdViewPopup<BikeConfigurationTransferView, BikeConfigurationTransferViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.BIKE_CONFIGURATION_TRANSFER;

   @Inject
   public BikeConfigurationTransferPopup(
      @Assisted Consumer<Boolean> consumer,
      BdFluentViewLoader viewLoader,
      @Assisted BikeConfigurationData bikeConfigurationData,
      @Assisted List<DataComparer.BdDetailChanged<?>> configurationChanges
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.bindActions();
      this.getViewModel().setBdDetailsChangedList(FXCollections.observableArrayList(configurationChanges));
      this.getViewModel().setConfiguration(bikeConfigurationData);
   }

   @Override
   protected void bindActions() {
      this.getViewModel().onCloseHandlerProperty().set(() -> this.close(true));
      this.getViewModel().onCancelHandlerProperty().set(() -> this.close(false));
   }

   public interface Provider {
      BikeConfigurationTransferPopup get(Consumer<Boolean> consumer, BikeConfigurationData bikeConfigurationData, List<DataComparer.BdDetailChanged<?>> configurationChanges);
   }
}
