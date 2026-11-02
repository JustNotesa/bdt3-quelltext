package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.stage.Window;

public class ContainerDeleteViewPopup extends BdViewPopup<ContainerDeleteView, ContainerDeleteViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.DELETE_CONTAINER;

   @Inject
   public ContainerDeleteViewPopup(
      @Assisted ConfigurationTreeItem item, @Assisted Consumer<Boolean> listener, @Assisted Consumer<Window> exportAction, BdFluentViewLoader loader
   ) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ContainerDeleteViewModel vm = this.getViewModel();
      vm.itemToDeleteProperty().set(item);
      vm.exportActionProperty().set(() -> exportAction.accept(this.getPopup().getRootView().getScene().getWindow()));
   }

   @Override
   protected void bindActions() {
      this.getViewModel().deleteButtonProperty().setOnAction(event -> this.close(true));
      this.getViewModel().cancelButtonProperty().setOnAction(event -> this.close(false));
      this.getViewModel().closeButtonProperty().setOnAction(event -> this.close(false));
   }

   public interface Provider {
      ContainerDeleteViewPopup get(ConfigurationTreeItem item, Consumer<Boolean> listener, Consumer<Window> exportAction);
   }
}
