package com.bosch.ebike.diagnostic.bdp.ui.view.profile.dongle;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailManager;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoList;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.DataPoints.SerialNumber;
import com.google.inject.Inject;
import com.google.inject.Provider;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class DongleIdViewModel implements BdViewModel {
   private final Bus bus;
   private final BdDetail<String> hsmSerialNumberDetail;
   private final BdDetail<String> swsmSerialNumberDetail;
   private final ObjectProperty<BdDetail<String>> detailProperty = new SimpleObjectProperty<>();

   @Inject
   public DongleIdViewModel(Bus bus, BdDetailInfoList detailInfoList, Provider<BdDetailManager> detailManagerProvider) {
      this.bus = bus;
      BdDetailManager detailManager = detailManagerProvider.get();
      this.hsmSerialNumberDetail = detailManager.addDataPointWithValue(detailInfoList.getHsmSerialNumber(), bus.read(SerialNumber.INSTANCE));
      this.swsmSerialNumberDetail = detailManager.addDataPointWithValue(
         detailInfoList.getSwsmSerialNumber(), bus.read(com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm.DataPoints.SerialNumber.INSTANCE)
      );
   }

   @Override
   public void init() {
      this.hsmSerialNumberDetail.setValue(this.bus.read(SerialNumber.INSTANCE));
      this.swsmSerialNumberDetail.setValue(this.bus.read(com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm.DataPoints.SerialNumber.INSTANCE));
      boolean useSwsm = this.swsmSerialNumberDetail.valueProperty().get() != null;
      this.detailProperty.set(useSwsm ? this.swsmSerialNumberDetail : this.hsmSerialNumberDetail);
   }

   protected ReadOnlyObjectProperty<BdDetail<String>> detailProperty() {
      return this.detailProperty;
   }
}
