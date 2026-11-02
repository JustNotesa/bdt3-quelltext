package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.textarea.BdTextArea;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;
import javafx.scene.layout.VBox;

public class ChangeRequestRejectionPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, String> {
   public static final String CHANGE_REQUEST_REJECTION_POPUP_ID = "changeRequestRejectionPopup";
   private static final PopupPriority popupPriority = PopupPriority.CHANGE_REQUEST_REJECT;

   @Inject
   private ChangeRequestRejectionPopup(@Assisted Consumer<String> listener, BdFluentViewLoader viewLoader, BdPropertiesFactory propertiesFactory) {
      super(listener, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.getViewModel().idProperty().set("changeRequestRejectionPopup");
      ChangeRequestRejectionPopup.Texts texts = propertiesFactory.createTextProperties(ChangeRequestRejectionPopup.Texts.class);
      TxtProperties sharedTexts = propertiesFactory.createTextProperties(TxtProperties.class);
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.getIcons().add(BdIcon.THUMB_DOWN);
      vm.titleTextProperty().bind(texts.title());
      vm.descriptionTextProperty().bind(texts.description());
      VBox contextBox = new VBox();
      BdLabel textBoxTitle = new BdLabel();
      textBoxTitle.getStyleClass().add("bd-font-size--16");
      textBoxTitle.textProperty().bind(texts.textBoxTitle());
      BdTextArea textBox = new BdTextArea();
      textBox.setId("txtReason");
      textBox.setMaxAllowedCharacters(512);
      textBox.setMinHeight(Double.NEGATIVE_INFINITY);
      textBox.setMaxHeight(Double.NEGATIVE_INFINITY);
      textBox.setPrefHeight(245.0);
      contextBox.getChildren().addAll(textBoxTitle, textBox);
      this.getView().contentRegionProperty().set(contextBox);
      vm.addButton(ButtonType.SECONDARY, sharedTexts.cancel(), null, "btnCancel", () -> this.close(null));
      vm.addButton(ButtonType.PRIMARY, texts.btnSend(), null, "btnSend", () -> this.close(Strings.nullToEmpty(textBox.textProperty().get())));
   }

   public interface Provider {
      ChangeRequestRejectionPopup get(Consumer<String> listener);
   }

   @Bundle(tag = "diagnostic", prefix = "RejectRequest")
   public interface Texts extends TextProperties {
      StringBinding title();

      StringBinding description();

      StringBinding textBoxTitle();

      StringBinding btnSend();
   }
}
