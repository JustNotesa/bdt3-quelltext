package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableStringValue;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;

abstract class BaseProductNameService implements ProductNameService {
   @Inject
   UiParticipantMixin uiParticipantMixin;
   @Inject
   SharedProperties sharedProperties;
   final SimpleStringProperty productName = new SimpleStringProperty("");

   @Override
   public final void startSubscriptions() {
      this.uiParticipantMixin.subscribeToDataPointFromUi(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), this::updateProductName);
      this.startSubscriptionForDiagnosable();
      this.uiParticipantMixin.getUiExecutor().execute(this::updateProductName);
   }

   @Override
   public final void stopSubscriptions() {
      this.uiParticipantMixin.getAllOpenSubscriptions().forEach(this.uiParticipantMixin::unsubscribeAll);
   }

   @Override
   public final ObservableStringValue productName() {
      return this.productName;
   }

   abstract void startSubscriptionForDiagnosable();

   protected boolean isBikeConnectedAndReadOut() {
      return Boolean.TRUE == this.uiParticipantMixin.getBus().read(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut());
   }

   abstract boolean isProductNameReadable();

   abstract String getProductName();

   abstract String getProductNameFallback();

   final void updateProductName() {
      this.productName.unbind();
      if (this.isBikeConnectedAndReadOut()) {
         if (this.isProductNameReadable()) {
            String name = StringUtils.getIfEmpty(this.getProductName(), this::getProductNameFallback);
            if (StringUtils.isEmpty(name)) {
               this.productName.bind(this.sharedProperties.getTextProperty().unknownName());
            } else {
               this.productName.set(name);
            }
         } else {
            this.productName.bind(this.sharedProperties.getTextProperty().unknownName());
         }
      } else {
         this.productName.bind(this.sharedProperties.getTextProperty().notAvailable());
      }
   }

   @NotNull
   @Override
   public String getProductNameForReport() {
      return this.isBikeConnectedAndReadOut() && this.isProductNameReadable() ? Strings.nullToEmpty(this.getProductName()) : "";
   }
}
