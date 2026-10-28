package com.bosch.ebike.diagnostic.base.ui.control.base.behavior;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInput;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlTooltipWithDefault;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlValidation;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.Node;
import org.jetbrains.annotations.Nullable;

public class ControlBehavior {
   private ControlBehavior() {
      throw new IllegalStateException("Utility class");
   }

   public static ReadOnlyStringProperty createLabelTextBinding(final Node control) {
      return new SimpleStringProperty() {
         final Runnable update = () -> this.set(ControlBehavior.computeLabelText(control));

         {
            if (control instanceof ControlLabel) {
               StringProperty labelTextProperty = ((ControlLabel)control).labelTextProperty();
               ListenerHandle.createReadableFor(labelTextProperty, this.update).subscribe();
               StringProperty asteriskTextProperty = ((ControlLabel)control).asteriskTextProperty();
               ListenerHandle.createReadableFor(asteriskTextProperty, this.update).subscribe();
            }

            if (control instanceof ControlInput) {
               StringProperty specificationTextProperty = ((ControlInput)control).specificationTextProperty();
               ListenerHandle.createReadableFor(specificationTextProperty, this.update).subscribe();
            }

            this.update.run();
         }
      };
   }

   @Nullable
   private static String computeLabelText(Node control) {
      String labelText = null;
      if (control instanceof ControlLabel controlLabel) {
         labelText = setLabelTextForControlLabel(labelText, controlLabel);
      }

      if (control instanceof ControlInput controlInput) {
         labelText = setLabelTextForControlInput(labelText, controlInput);
      }

      return labelText;
   }

   private static String setLabelTextForControlInput(String labelText, ControlInput control) {
      ControlInput inputControl = control;
      String specificationExp = inputControl.getSpecificationExpression();
      if (null != specificationExp) {
         labelText = null != labelText ? labelText + " " + specificationExp : specificationExp;
      }

      return labelText;
   }

   private static String setLabelTextForControlLabel(String labelText, ControlLabel control) {
      ControlLabel labelControl = control;
      if (null != labelControl.getLabelText()) {
         labelText = labelControl.getLabelText();
      }

      String asteriskText = labelControl.getAsteriskText();
      if (null != asteriskText) {
         labelText = null != labelText ? labelText + asteriskText : asteriskText;
      }

      return labelText;
   }

   public static ReadOnlyBooleanProperty createLabelVisibilityBinding(final Node control) {
      return new SimpleBooleanProperty() {
         final Runnable update = () -> this.set(ControlBehavior.computeLabelVisibility(control));

         {
            if (control instanceof ControlLabel) {
               ReadOnlyBooleanProperty labelProperty = ((ControlLabel)control).labelProperty();
               ListenerHandle.createWeakReadableFor(labelProperty, this.update).subscribe();
            }

            if (control instanceof ControlCollapse) {
               ReadOnlyBooleanProperty collapsedProperty = ((ControlCollapse)control).collapsedProperty();
               ListenerHandle.createWeakReadableFor(collapsedProperty, this.update).subscribe();
            }

            this.update.run();
         }
      };
   }

   private static boolean computeLabelVisibility(Node control) {
      boolean visible = false;
      if (control instanceof ControlLabel controlLabel) {
         visible = controlLabel.hasLabel();
      }

      if (control instanceof ControlCollapse controlCollapse) {
         visible = visible && !controlCollapse.isCollapsed();
      }

      return visible;
   }

   public static void installSingleStateTooltipBehavior(Node control, ControlTooltipBehavior tooltipData) {
      Runnable updateTooltip = () -> {
         if (!setTooltipDataIfDeactivated(control, tooltipData)) {
            if (!setTooltipDataIfHasLabelAndIsCollapsed(control, tooltipData)) {
               if (!setTooltipIfErrorOrWarningOrVerified(control, tooltipData)) {
                  if (!setTooltipIfHasInfo(control, tooltipData)) {
                     if (!setTooltipIfHasDefaultInfo(control, tooltipData)) {
                        tooltipData.removeTooltipText();
                        tooltipData.removeTooltipContent();
                     }
                  }
               }
            }
         }
      };
      updateTooltip.run();
      addListenerFor(control, updateTooltip);
   }

   private static void addListenerFor(Node control, Runnable updateTooltip) {
      if (control instanceof ControlDeactivation controlDeactivation) {
         ListenerHandle.createReadableFor(controlDeactivation.deactivatedProperty(), updateTooltip).subscribe();
      }

      if (control instanceof ControlCollapse controlCollapse) {
         ListenerHandle.createReadableFor(controlCollapse.collapsedProperty(), updateTooltip).subscribe();
      }

      if (control instanceof ControlValidation controlValidation) {
         ListenerHandle.createReadableFor(controlValidation.errorProperty(), updateTooltip).subscribe();
         ListenerHandle.createReadableFor(controlValidation.warningProperty(), updateTooltip).subscribe();
         ListenerHandle.createReadableFor(controlValidation.verifiedProperty(), updateTooltip).subscribe();
      }

      if (control instanceof ControlInfo controlInfo) {
         ListenerHandle.createReadableFor(controlInfo.infoProperty(), updateTooltip).subscribe();
      }
   }

   private static boolean setTooltipIfHasDefaultInfo(Node control, ControlTooltipBehavior tooltipData) {
      if (control instanceof ControlTooltipWithDefault controlInfo) {
         tooltipData.assignTooltipText(controlInfo.defaultTooltip());
         return true;
      } else {
         return false;
      }
   }

   private static boolean setTooltipIfHasInfo(Node control, ControlTooltipBehavior tooltipData) {
      if (control instanceof ControlInfo controlInfo && controlInfo.hasInfo()) {
         tooltipData.assignTooltipContent(controlInfo.infoContentProperty());
         tooltipData.assignTooltipText(controlInfo.infoTextProperty());
         return true;
      } else {
         return false;
      }
   }

   private static boolean setTooltipIfErrorOrWarningOrVerified(Node control, ControlTooltipBehavior tooltipData) {
      if (control instanceof ControlValidation controlValidation) {
         if (controlValidation.hasError()) {
            tooltipData.assignTooltipContent(controlValidation.errorContentProperty());
            tooltipData.assignTooltipText(controlValidation.errorTextProperty());
            return true;
         }

         if (controlValidation.hasWarning()) {
            tooltipData.assignTooltipContent(controlValidation.warningContentProperty());
            tooltipData.assignTooltipText(controlValidation.warningTextProperty());
            return true;
         }

         if (controlValidation.isVerified()) {
            tooltipData.assignTooltipContent(controlValidation.verifiedContentProperty());
            tooltipData.assignTooltipText(controlValidation.verifiedTextProperty());
            return true;
         }
      }

      return false;
   }

   private static boolean setTooltipDataIfHasLabelAndIsCollapsed(Node control, ControlTooltipBehavior tooltipData) {
      if (control instanceof ControlCollapse controlCollapse
         && control instanceof ControlLabel controlLabel
         && controlLabel.hasLabel()
         && controlCollapse.isCollapsed()) {
         tooltipData.removeTooltipContent();
         tooltipData.assignTooltipText(controlLabel.labelTextProperty());
         return true;
      } else {
         return false;
      }
   }

   private static boolean setTooltipDataIfDeactivated(Node control, ControlTooltipBehavior tooltipData) {
      if (control instanceof ControlDeactivation controlDeactivation && controlDeactivation.isDeactivated()) {
         tooltipData.removeTooltipContent();
         tooltipData.assignTooltipText(controlDeactivation.deactivationTextProperty());
         return true;
      } else {
         return false;
      }
   }
}
