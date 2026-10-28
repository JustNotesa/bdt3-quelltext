package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.delete;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdScrollPane;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class ConfigurationDeletePopupView extends BdSimplePopupViewBase<ConfigurationDeletePopupViewModel> {
   public static final String CONFIGURATION_DELETE_VIEW = "configurationDeleteView";
   public static final String LST_ITEMS = "lstItems";
   public static final String BTN_DELETE = "btnDelete";
   public static final String BTN_CANCEL = "btnCancel";

   @Override
   public void extend() {
      this.setId("configurationDeleteView");
      ListenerHandle.<ProductionConfiguration>createReadableFor(this.getViewModel().configurationsToBeListed(), () -> {
         VBox lstItems = new VBox();
         lstItems.setId("lstItems");
         lstItems.setSpacing(10.0);
         lstItems.setAlignment(Pos.CENTER_LEFT);
         lstItems.setPadding(new Insets(0.0, 0.0, 10.0, 0.0));

         for (ProductionConfiguration configuration : this.getViewModel().configurationsToBeListed()) {
            BdText entry = new BdText(configuration.getDetails().getName());
            entry.getStyleClass().addAll("bd-font-size--16", "bd-fill--dark-blue");
            lstItems.getChildren().add(entry);
         }

         BdScrollPane scrollPane = new BdScrollPane();
         scrollPane.setMaxHeight(180.0);
         scrollPane.setContent(lstItems);
         scrollPane.setHbarPolicy(ScrollBarPolicy.NEVER);
         VBox.setVgrow(scrollPane, Priority.ALWAYS);
         this.contentRegionProperty().set(scrollPane);
      }).readAndSubscribe();
   }
}
