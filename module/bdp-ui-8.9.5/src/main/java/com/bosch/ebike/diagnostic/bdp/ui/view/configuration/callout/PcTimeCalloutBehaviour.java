package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.callout;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.timedate.TimeDateAddress.BrcClockState;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.google.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PcTimeCalloutBehaviour {
   private static final Logger LOGGER = LoggerFactory.getLogger(PcTimeCalloutBehaviour.class);
   private final BdCalloutProperty calloutProperty = new BdCalloutProperty(CalloutType.WARNING);
   @Inject
   protected BdFormatter formatter;
   @InjectTexts
   protected PcTimeCalloutTexts translation;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected Bus bus;

   protected PcTimeCalloutBehaviour() {
      this.calloutProperty.managedProperty().bind(this.calloutProperty.visibleProperty());
      this.calloutProperty.visibleProperty().set(false);
   }

   public void checkForTimeMismatch(BrcClockState dateTimeState) {
      this.taskFactory
         .<Boolean>createFromSupplier(
            () -> BrcClockState.BRC_AT_LEAST_7_DAYS_IN_FUTURE.equals(dateTimeState) || BrcClockState.BRC_BETWEEN_1_AND_7_DAYS_IN_FUTURE.equals(dateTimeState)
         )
         .onDoneUI((showWarning, t) -> {
            if (t != null) {
               LOGGER.error("Exception thrown during time calculations", t);
            } else {
               if (showWarning) {
                  this.calloutProperty.labelTextProperty().bind(this.translation.timeMissmatch());
                  this.calloutProperty.visibleProperty().set(true);
               } else {
                  this.calloutProperty.visibleProperty().set(false);
               }
            }
         })
         .execute();
   }

   public BdCalloutProperty getCalloutProperty() {
      return this.calloutProperty;
   }
}
