package com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes2;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progressbar.BdProgressBarBase.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.data.BikeTransferDetails;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Bes2BikeTransferViewModel implements BdViewModel {
   private final StringProperty txtToolbarTitle = new SimpleStringProperty();
   private final ObjectProperty<BikeTransferDetails> transferDetails = new SimpleObjectProperty<>();
   private BdProgressBarProperty progressBarProperty = new BdProgressBarProperty();
   private BdCalloutProperty coInfoTextProperty = new BdCalloutProperty();
   private BdButtonProperty closeButtonProperty = new BdButtonProperty();
   @InjectTexts
   private Bes2BikeTransferViewModel.SharedTexts sharedTexts;
   @InjectTexts
   private Bes2BikeTransferViewModel.ComponentUpdateTexts componentUpdateTexts;
   @InjectTexts
   private Bes2BikeTransferViewModel.ComponentUpdateStepTexts componentUpdateStepTexts;

   @Override
   public void init() {
      this.txtToolbarTitle.bind(this.componentUpdateTexts.toolbarTitle());
      this.closeButtonProperty.labelTextProperty().bind(this.sharedTexts.close());
      this.closeButtonProperty.disableProperty().set(true);
      this.coInfoTextProperty.labelTextProperty().bind(this.componentUpdateStepTexts.flashingUserHint());
      this.coInfoTextProperty.typeProperty().set(CalloutType.INFO);
   }

   public ObjectProperty<BikeTransferDetails> transferDetailsProperty() {
      return this.transferDetails;
   }

   public BdProgressBarProperty progressBarProperty() {
      return this.progressBarProperty;
   }

   public BdCalloutProperty infoTextCalloutProperty() {
      return this.coInfoTextProperty;
   }

   public BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }

   public StringProperty titleProperty() {
      return this.txtToolbarTitle;
   }

   public void subscribeToProgress(SubscribableProgress progress) {
      this.progressBarProperty.stateProperty().set(State.ACTIVE);
      progress.subscribeAndReadProgress(progressValue -> this.progressBarProperty.percentProperty().set((int)progressValue * 100));
      progress.subscribeAndReadCompleted(completed -> {
         if (completed && !progress.isAborted()) {
            this.progressBarProperty.stateProperty().set(State.SUCCESS);
            this.closeButtonProperty.setDisable(false);
            this.coInfoTextProperty.setVisible(false);
         }
      });
      progress.subscribeAndReadAborted(error -> {
         if (error != null) {
            this.progressBarProperty.stateProperty().set(State.ERROR);
            this.coInfoTextProperty.typeProperty().set(CalloutType.ERROR);
            this.closeButtonProperty.setDisable(false);
            this.coInfoTextProperty.setVisible(true);
         }
      });
   }

   @Bundle(tag = "diagnostic", prefix = "ComponentUpdateStepView")
   interface ComponentUpdateStepTexts extends TextProperties {
      StringBinding flashingUserHint();
   }

   @Bundle(tag = "diagnostic", prefix = "ComponentUpdateView")
   interface ComponentUpdateTexts extends TextProperties {
      StringBinding toolbarTitle();
   }

   @Bundle(tag = "shared", prefix = "SharedProperties")
   interface SharedTexts extends TextProperties {
      StringBinding close();
   }
}
