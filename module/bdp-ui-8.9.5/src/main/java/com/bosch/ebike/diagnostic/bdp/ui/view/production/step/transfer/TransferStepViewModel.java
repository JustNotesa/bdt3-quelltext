package com.bosch.ebike.diagnostic.bdp.ui.view.production.step.transfer;

import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout.CertificateCalloutBehaviour;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.ProductionViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.InputValidationResult;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepOwner;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.production.step.ProductionStepViewModel;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.BikeFlashAutomatism;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableBooleanValue;

public class TransferStepViewModel extends ProductionStepViewModel {
   private final BooleanBinding transferDisabled;
   private final BooleanProperty transferPermissionProperty = new SimpleBooleanProperty();
   private final ObjectProperty<Runnable> startTransfer = new SimpleObjectProperty<>();
   @Inject
   Settings settings;

   @Inject
   protected TransferStepViewModel(
      @Assisted ProductionViewTexts translation, @Assisted ProductionStepOwner owner, @Assisted CertificateCalloutBehaviour certificateCalloutBehaviour
   ) {
      super(new ProductionStepProperty(owner, ProductionStepProperty.ProductionStep.TRANSFER, translation.transferLabel(), translation.transferHint()), owner);
      this.transferDisabled = this.transferPermissionProperty.not().or(certificateCalloutBehaviour.dongleCompletelyExpiredProperty());
   }

   @Override
   public void reset(boolean forceReset) {
   }

   @Override
   public List<String> getInputs() {
      return new ArrayList<>();
   }

   @Override
   public InputValidationResult onAnyInputChanged(List<String> allInputs, ProductionStepProperty.ProductionStep focussedProductionStep) {
      return new InputValidationResult();
   }

   public void startTransferIfEnabled() {
      if (!this.transferDisabledProperty().get()) {
         this.startTransfer.get().run();
      }
   }

   public void autoTransferIfEnabled() {
      boolean enabledBySettings = this.settings.get(Setting.ProductionTransferToBike) == BikeFlashAutomatism.AUTOMATIC;
      if (enabledBySettings) {
         this.startTransferIfEnabled();
      }
   }

   public BooleanProperty transferPermissionProperty() {
      return this.transferPermissionProperty;
   }

   public ObservableBooleanValue transferDisabledProperty() {
      return this.transferDisabled;
   }

   public void setStartTransfer(Runnable startTransfer) {
      this.startTransfer.set(startTransfer);
   }

   public interface Factory {
      TransferStepViewModel get(ProductionViewTexts translation, ProductionStepOwner owner, CertificateCalloutBehaviour certificateCalloutBehaviour);
   }
}
