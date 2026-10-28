package com.bosch.ebike.diagnostic.bdp.ui.bct.view.componentpanel;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import kotlin.Pair;

public class BctWinterStorageOutcomeViewModel implements BdViewModel {
   @Inject
   private BctMeasurementModel bctMeasurementModel;
   @Inject
   private BctBbpModel bctBbpModel;
   @InjectTexts
   private BctOverviewTexts bctOverviewTexts;
   private final BdCalloutProperty bctWinterStorageSocCalloutProperty = new BdCalloutProperty();
   private final SimpleIntegerProperty socWidgetProperty = new SimpleIntegerProperty();
   private final SimpleBooleanProperty isWinterStorageWidgetVisible = new SimpleBooleanProperty(true);
   private static final int MIN_SOC_FOR_STARTING_WINTER_STORAGE = 60;
   private static final int MIN_SOC_OKAY_FOR_WINTER_STORAGE = 30;

   public BdCalloutProperty getBctWinterStorageSocCalloutProperty() {
      return this.bctWinterStorageSocCalloutProperty;
   }

   public SimpleIntegerProperty getSocWidgetProperty() {
      return this.socWidgetProperty;
   }

   public SimpleBooleanProperty getIsWinterStorageWidgetVisibleProperty() {
      return this.isWinterStorageWidgetVisible;
   }

   @Override
   public void init() {
      ListenerHandle.<Pair<BctOperationStatus, Boolean>>createReadableFor(this.bctBbpModel.getOperationState(), statePair -> this.updateView()).subscribe();
      ListenerHandle.<BbpDetails>createReadableFor(this.bctMeasurementModel.getBbpDetails(), bbpDetails -> {
         Integer newSoc = bbpDetails.getSoc();
         this.socWidgetProperty.set(null == newSoc ? 0 : newSoc);
         this.updateView();
      }).readAndSubscribe();
   }

   @Override
   public void load() {
      this.bctMeasurementModel.startSubscriptions();
      this.bctBbpModel.startSubscriptions();
   }

   @Override
   public void unload() {
      this.bctBbpModel.stopSubscriptions();
      this.bctMeasurementModel.stopSubscriptions();
   }

   private void updateView() {
      Integer soc = this.bctMeasurementModel.getBbpDetails().get().getSoc();
      BctOperationStatus bctOperationStatus = this.bctBbpModel.getOperationState().get().getFirst();
      CalloutType type = CalloutType.WARNING;
      boolean isWidgetVisible = true;
      if (bctOperationStatus == BctOperationStatus.DISCHARGE_ERROR) {
         type = CalloutType.ERROR;
         this.bctWinterStorageSocCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.bctDischargeErrorResult());
      } else if (bctOperationStatus == BctOperationStatus.MEASUREMENT_ERROR || bctOperationStatus == BctOperationStatus.MEASUREMENT_FINISHED) {
         this.bctWinterStorageSocCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.bctSocUnknown());
         isWidgetVisible = false;
      } else if (bctOperationStatus == BctOperationStatus.BATTERY_DATA_QUERY_ERROR) {
         this.bctWinterStorageSocCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.bctNoBatteryConnected());
         isWidgetVisible = false;
      } else if (null != soc && soc >= 0) {
         if (soc < 30) {
            this.bctWinterStorageSocCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.bctSocTooLowForWinterStorage());
         } else if (soc < 60) {
            this.bctWinterStorageSocCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.bctSocOkForWinterStorage());
            type = CalloutType.SUCCESS;
         } else {
            this.bctWinterStorageSocCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.bctSocTooHighForWinterStorage());
         }
      } else {
         this.bctWinterStorageSocCalloutProperty.labelTextProperty().bind(this.bctOverviewTexts.bctSocUnknown());
         isWidgetVisible = false;
      }

      this.bctWinterStorageSocCalloutProperty.typeProperty().set(type);
      this.isWinterStorageWidgetVisible.set(isWidgetVisible);
   }
}
