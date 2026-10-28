package com.bosch.ebike.diagnostic.base.ui.control;

import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.PseudoClass;

public class BdIssueIconView extends BdIconView {
   private ObjectProperty<BdIssueIconView.Severity> severityProperty = new SimpleObjectProperty<>();

   private ObjectProperty<BdIssueIconView.Severity> severityProperty() {
      return this.severityProperty;
   }

   public void setSeverity(BdIssueIconView.Severity severity) {
      this.severityProperty().set(severity);
   }

   public BdIssueIconView.Severity getSeverity() {
      return this.severityProperty().get();
   }

   public BdIssueIconView() {
      ListenerHandle.<BdIssueIconView.Severity>createReadableFor(
            this.severityProperty,
            severity -> {
               // REKONSTRUIERT aus Bytecode: Enum-Switch ueber SwitchMap BdIssueIconView$1 (null -> setIcon(null))
               if (severity == null) {
                  this.setIcon(null);
               } else {
                  switch (severity) {
                     case CRITICAL_ERROR:
                        this.setFill(BdColor.BLACK.get());
                        this.setIcon(BdIcon.ALERT_ERROR_FILLED);
                        break;
                     case ERROR:
                        this.setFill(BdColor.ERROR.get());
                        this.setIcon(BdIcon.ALERT_ERROR_FILLED);
                        break;
                     case FLASH_WARNING:
                        this.setFill(BdColor.WARNING.get());
                        this.setIcon(BdIcon.ALERT_FLASH_FILLED);
                        break;
                     case WARNING:
                        this.setIcon(BdIcon.ALERT_WARNING_FILLED);
                        break;
                     case INFO:
                        this.setFill(BdColor.BLACK.get());
                        this.setIcon(BdIcon.ALERT_INFO);
                        break;
                  }
               }
            }
         )
         .subscribe();
      this.severityProperty.addListener((observable, oldValue, newValue) -> {
         if (oldValue != null) {
            this.pseudoClassStateChanged(PseudoClass.getPseudoClass(oldValue.name()), false);
         }

         if (newValue != null) {
            this.pseudoClassStateChanged(PseudoClass.getPseudoClass(newValue.name()), true);
         }
      });
   }

   public enum Severity {
      INFO,
      WARNING,
      FLASH_WARNING,
      ERROR,
      CRITICAL_ERROR;
   }
}
