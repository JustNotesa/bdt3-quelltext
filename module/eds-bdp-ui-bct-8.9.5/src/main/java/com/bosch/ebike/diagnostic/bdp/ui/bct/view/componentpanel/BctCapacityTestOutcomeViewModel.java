package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctGeneralStatus;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class BctCapacityTestOutcomeViewModel implements BdViewModel {
   @Inject
   private UIExecutor uiExecutor;
   private final BctOverviewTexts bctOverviewTexts;
   private final BctDomainElement bctDomainElement;
   private final BctComponentTileModel bctComponentTileModel;
   private final BooleanProperty calloutVisibility = new SimpleBooleanProperty(false);
   private final BdCalloutProperty callout = new BdCalloutProperty();

   @Inject
   public BctCapacityTestOutcomeViewModel(
      BctComponentTileModel.Provider bctComponentTileModelProvider, @Assisted BctDomainElement bctDomainElement, BdPropertiesFactory factory
   ) {
      this.bctDomainElement = bctDomainElement;
      this.bctComponentTileModel = bctComponentTileModelProvider.get();
      this.bctOverviewTexts = factory.createTextProperties(BctOverviewTexts.class);
   }

   public final BooleanProperty getCalloutVisibility() {
      return this.calloutVisibility;
   }

   public final BdCalloutProperty getCallout() {
      return this.callout;
   }

   @Override
   public void init() {
      this.updateCapacityTestOutcomeWidgetOn(new BctStatusInfo(BctGeneralStatus.OK, BctOperationStatus.READY, BctProtocolError.NO_FAULT, ""));
      ListenerHandle.createReadableFor(this.bctComponentTileModel.getBctStatusInfoProperty(), this::updateCapacityTestOutcomeWidgetOn).subscribe();
   }

   @Override
   public void load() {
      this.bctComponentTileModel.startSubscriptions();
   }

   @Override
   public void unload() {
      this.bctComponentTileModel.stopSubscriptions();
   }

   private void updateCapacityTestOutcomeWidgetOn(BctStatusInfo bctStatusInfo) {
      if (bctStatusInfo != null) {
         if (BctDomainElement.CAPACITY_TEST == this.bctDomainElement) {
            this.updateCalloutForStatus(bctStatusInfo);
         } else if (BctDomainElement.BATTERY == this.bctDomainElement) {
            if (BctOperationStatus.MEASUREMENT_FINISHED == bctStatusInfo.getOperationStatus()) {
               this.calloutVisibility.set(false);
            } else {
               this.calloutVisibility.set(true);
               this.revealCallout(this.bctOverviewTexts.capacityTestResultNotPresent(), CalloutType.INFO);
            }
         }
      }
   }

   private void updateCalloutForStatus(BctStatusInfo bctStatusInfo) {
      this.calloutVisibility.set(true);
      switch (bctStatusInfo.getOperationStatus()) {
         case BATTERY_DATA_QUERY_ERROR:
            this.revealCallout(this.bctOverviewTexts.bctNoBatteryConnected(), CalloutType.WARNING);
            break;
         case MEASUREMENT_ERROR:
            this.revealCallout(this.bctOverviewTexts.bctMeasurementErrorResult(), CalloutType.ERROR);
            break;
         case MEASUREMENT_FINISHED:
            this.calloutVisibility.set(false);
            break;
         default:
            this.revealCallout(this.bctOverviewTexts.testResultNotPresent(), CalloutType.WARNING);
      }
   }

   private void revealCallout(StringBinding textProperty, CalloutType calloutType) {
      this.callout.labelTextProperty().unbind();
      this.callout.labelTextProperty().bind(textProperty);
      this.uiExecutor.execute(() -> this.callout.typeProperty().set(calloutType));
      this.calloutVisibility.set(true);
   }

   public interface Provider {
      BctCapacityTestOutcomeViewModel get(BctDomainElement bctDomainElement);
   }
}
