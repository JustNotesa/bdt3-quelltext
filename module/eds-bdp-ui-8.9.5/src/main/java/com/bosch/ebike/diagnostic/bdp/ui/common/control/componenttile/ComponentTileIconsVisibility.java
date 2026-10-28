package com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentStateWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class ComponentTileIconsVisibility {
   private final BooleanProperty okIconVisible = new SimpleBooleanProperty();
   private final BooleanProperty unprogrammedIconVisible = new SimpleBooleanProperty();
   private final SeverityIconVisibility severityIconVisibility = new SeverityIconVisibility();

   public BooleanProperty getOkIconVisible() {
      return this.okIconVisible;
   }

   public BooleanProperty getUnprogrammedIconVisible() {
      return this.unprogrammedIconVisible;
   }

   public SeverityIconVisibility getSeverityIconVisibility() {
      return this.severityIconVisibility;
   }

   public void setOkIconVisibility(boolean visible) {
      this.getOkIconVisible().set(visible);
      this.getUnprogrammedIconVisible().set(false);
      this.getSeverityIconVisibility().setIconsInvisible();
   }

   public void setOkIconVisible() {
      this.setOkIconVisibility(true);
   }

   public void setUnprogrammedIconVisible() {
      this.getUnprogrammedIconVisible().set(true);
      this.getOkIconVisible().set(false);
      this.getSeverityIconVisibility().setIconsInvisible();
   }

   public void setSeverityIconVisible(Severity severity) {
      this.getSeverityIconVisibility().setIconVisibilities(severity);
      this.getOkIconVisible().set(false);
      this.getUnprogrammedIconVisible().set(false);
   }

   public void setIssueIconVisibilities(Severity worstIssueSeverity) {
      this.setIconVisibilities(worstIssueSeverity, null);
   }

   public void setIconsInvisible() {
      this.setOkIconVisibility(false);
   }

   public void setIconVisibilities(Severity worstIssueSeverity, ComponentStateWrapper worstComponentState) {
      if (ComponentRuntimeState.UNPROGRAMMED.isWrappedIn(worstComponentState)) {
         this.setUnprogrammedIconVisible();
      } else if (worstIssueSeverity != null) {
         this.setSeverityIconVisible(worstIssueSeverity);
      } else if (!ComponentRuntimeState.MISSING.isWrappedIn(worstComponentState)) {
         this.setOkIconVisible();
      } else {
         this.setIconsInvisible();
      }
   }
}
