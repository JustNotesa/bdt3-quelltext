package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextAreaProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTableViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import de.saxsys.mvvmfx.utils.commands.Action;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.value.ObservableBooleanValue;
import javafx.beans.value.ObservableStringValue;
import javafx.scene.Node;
import javafx.scene.image.Image;

public interface ActuatorTestViewModel extends BdViewModel {
   StringBinding title();

   ObservableStringValue subtitle();

   Image image();

   StringBinding description();

   StringBinding testButtonText();

   StringBinding testButtonIcon();

   StringBinding noteTitle();

   StringBinding tooltipDisabledStartTestButton();

   void setOnCloseAction(Action closeAction);

   void setOnTestButtonAction(Action buttonAction);

   void onClose();

   void onTest();

   BdTextAreaProperty note();

   ActuatorTableViewModel getActuatorTableViewModel();

   ObservableBooleanValue startStopTestButtonDisabledProperty();

   BooleanProperty someTestIsActiveProperty();

   ReadOnlyBooleanProperty isTestActive();

   ObjectProperty<Node> nodeBetweenTestButtonAndTable();

   ObjectProperty<ActuatorTestModel.ComponentTestState> getComponentTestStateProperty();

   void showGeneralWarningTestCouldNotStarted();

   ReadOnlyBooleanProperty isTestEnabledProperty();
}
