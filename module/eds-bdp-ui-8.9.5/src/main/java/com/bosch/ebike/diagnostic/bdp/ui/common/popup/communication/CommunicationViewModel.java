package com.bosch.ebike.diagnostic.bdp.ui.common.popup.communication;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.google.inject.Inject;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CommunicationViewModel implements BdViewModel {
   private final IntegerProperty remainingRequestsProperty = new SimpleIntegerProperty();
   private int maximumRequests = 0;
   private final LongProperty percentRequests = new SimpleLongProperty(0L);
   @Inject
   private UIExecutor uiExecutor;
   private BooleanProperty noProgressMode = new SimpleBooleanProperty(false);
   private StringProperty headerTextProperty = new SimpleStringProperty();

   @Override
   public void init() {
      this.remainingRequestsProperty.addListener((obs, oldValue, newValue) -> this.handleRemainingRequestsChange(oldValue.intValue(), newValue.intValue()));
   }

   public IntegerProperty remainingRequestsProperty() {
      return this.remainingRequestsProperty;
   }

   public void handleRemainingRequestsChange(int oldValue, int newValue) {
      int increment = newValue - oldValue;
      if (increment > 0) {
         this.maximumRequests += increment;
      }

      this.setPercentRequests();
   }

   public void setPercentRequests() {
      if (this.maximumRequests != 0) {
         long quo = Math.round(100.0 * (this.maximumRequests - this.remainingRequestsProperty.getValue()) / this.maximumRequests);
         if (quo > this.percentRequests.get()) {
            this.uiExecutor.execute(() -> this.percentRequests.set(quo));
         }
      }
   }

   public LongProperty percentRequestsProperty() {
      return this.percentRequests;
   }

   public BooleanProperty getNoProgressMode() {
      return this.noProgressMode;
   }

   public StringProperty getHeaderTextProperty() {
      return this.headerTextProperty;
   }
}
