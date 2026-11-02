package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.overview.confirmation;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.data.ConfigurationDetailsI18n;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.math.RoundingMode;
import java.util.function.Consumer;

public class AbsConfirmationPopup extends BdViewPopup<AbsConfirmationView, AbsConfirmationViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.ABS_CONFIRMATION;

   @Inject
   public AbsConfirmationPopup(
      BdFluentViewLoader viewLoader,
      ConfigurationDetailsI18n translator,
      MilliMeterInchUnitSystemWrapper unitSystem,
      @Assisted Consumer<Boolean> listener,
      @Assisted ConfigurationData data
   ) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      AbsConfirmationViewModel vm = this.getViewModel();
      vm.setBikeCategory(translator.translate(data.getBikeCategory()).get());
      vm.setCalibrationType(translator.translateAbsCalibrationType(data.getAbsCalibration()).get());
      vm.setBrakeDiscSizeFront(unitSystem.toMillimeterUserString(data.getFrontBrakeDiscDiameter()));
      vm.setBrakeFoundationFront(translator.translateAbsFrontBrakeDiscCaliper(data.getFrontBrakeDiscCalliper()).get());
      vm.setFrontWheelCircumference(unitSystem.toMillimeterUserString(data.getFrontWheelCircumference(), RoundingMode.HALF_UP));
      vm.setRearWheelCircumference(unitSystem.toMillimeterUserString(data.getRearWheelCircumferenceOem(), RoundingMode.HALF_UP));
      if (CalibrationType.hasBrakeHoses(data.getAbsCalibration())) {
         vm.setBrakeHoseLengthFromCaliper(unitSystem.toMillimeterUserString(data.getBrakeHoseLengthFromCaliper()));
         vm.setBrakeHoseLengthFromMasterCylinder(unitSystem.toMillimeterUserString(data.getBrakeHoseLengthFromMasterCylinder()));
      }
   }

   @Override
   protected void bindActions() {
      this.getView().getBtnCancel().setOnAction(e -> this.close(false));
      this.getView().getBtnContinue().setOnAction(e -> this.close(true));
   }

   public interface Provider {
      AbsConfirmationPopup get(Consumer<Boolean> listener, ConfigurationData data);
   }
}
