package com.bosch.ebike.diagnostic.bdp.ui.view.configurationchange.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationChangePopup extends BdViewPopup<ConfigurationChangeView, ConfigurationChangeViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationChangePopup.class);
   private static final double ADDITIONAL_REQUIRED_SIZE_FOR_VIEW_IN_POPUP = 40.0;
   private static final PopupPriority popupPriority = PopupPriority.CONFIGURATION_CHANGE;

   @Inject
   public ConfigurationChangePopup(BdFluentViewLoader viewLoader) {
      super(nul -> {}, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      this.createPopup();
      this.getView().setResizeAction(this::updateSize);
      this.getView().setOnCloseAction(() -> this.close(null));
   }

   private void createPopup() {
      Node closeIcon = this.createCloseIcon();
      ((StackPane)this.getPopup().getRootView()).getChildren().add(closeIcon);
      StackPane.setAlignment(closeIcon, Pos.TOP_RIGHT);
   }

   private Node createCloseIcon() {
      BdIconView closeIcon = new BdIconView(BdIcon.CLOSE, "bd-font-size--20", "bd-fill--black");
      closeIcon.setOnMouseClicked(event -> this.close(null));
      closeIcon.setCursor(Cursor.HAND);
      HBox iconContainer = new HBox(closeIcon);
      iconContainer.setPadding(new Insets(15.0));
      iconContainer.setMaxSize(40.0, 40.0);
      return iconContainer;
   }

   private void updateSize(double width, double height) {
      LOGGER.debug("Resize popup: width='{}', height='{}'", width, height);
      this.getPopup().setPrefHeight(height + 40.0);
      this.getPopup().setPrefWidth(width + 40.0);
   }
}
