package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.FocusRequestField;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.PopupResultSet;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.time.LocalDate;
import java.util.function.Consumer;
import javafx.geometry.Pos;
import javax.annotation.Nullable;

public class ServiceIntervalPopup extends BdViewPopup<ServiceIntervalPopupView, ServiceIntervalPopupViewModel, PopupResultSet> {
   private static final PopupPriority popupPriority = PopupPriority.SERVICE_INTERVAL;

   @Inject
   public ServiceIntervalPopup(
      @Assisted Consumer<PopupResultSet> listener,
      @Assisted @Nullable LocalDate serviceDueDate,
      @Assisted String visualDistanceNextServiceDelta,
      @Assisted("meterCurrent") long meterCurrent,
      @Assisted("meterNextService") long meterNextService,
      @Assisted FocusRequestField focusRequestField,
      BdFluentViewLoader viewLoader
   ) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getPopup().alignmentProperty().set(Pos.CENTER_RIGHT);
      ServiceIntervalPopupViewModel viewModel = this.getViewModel();
      LocalDate today = LocalDate.now();
      viewModel.enabledFromProperty().setValue(today);
      if (serviceDueDate != null && (serviceDueDate.isBefore(today) || serviceDueDate.isEqual(LocalDate.now()))) {
         viewModel.invalidateOnProperty().set(serviceDueDate);
      }

      viewModel.selectedValueProperty().set(serviceDueDate);
      viewModel.getDistanceNextServiceDeltaProperty().set(visualDistanceNextServiceDelta);
      viewModel.getMeterCurrentProperty().set(meterCurrent);
      viewModel.meterNextServiceProperty().set(meterNextService);
      viewModel.focusRequestProperty().set(focusRequestField);
   }

   @Override
   protected void bindActions() {
      this.getViewModel()
         .setSaveAction(
            () -> {
               PopupResultSet result = new PopupResultSet();
               result.setLocalDate(this.getViewModel().selectedValueProperty().get());
               result.setMeterDelta(
                  this.getViewModel().meterNextServiceProperty().get() <= 0L
                     ? null
                     : Math.subtractExact(this.getViewModel().meterNextServiceProperty().get(), this.getViewModel().getMeterCurrentProperty().get())
               );
               this.getPopup().popupDone(result);
            }
         );
      this.getViewModel().setCancelAction(() -> this.getPopup().popupDone(null));
   }

   public interface Provider {
      ServiceIntervalPopup get(
         Consumer<PopupResultSet> listener,
         @Nullable LocalDate serviceDueDate,
         String visualDistanceNextServiceDelta,
         @Assisted("meterCurrent") long meterCurrent,
         @Assisted("meterNextService") long meterNextService,
         FocusRequestField focusRequestField
      );
   }
}
