package com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.additionalinfotable;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsViewProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.data.BikeDataI18n;
import com.google.inject.Inject;
import java.util.List;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class AdditionalSupportModeInfo extends StackPane {
   private final AdditionSupportModeInfoProperty property;
   private BikeDataI18n.Translation textProperties;
   private final BdDetailsViewProperty detailsViewProperty;

   @Inject
   public AdditionalSupportModeInfo(AdditionSupportModeInfoProperty property, BdPropertiesFactory propertiesFactory) {
      this.property = property;
      this.textProperties = propertiesFactory.create(BikeDataI18n.Translation.class);
      DetailBundle firstColumnDetailBundle = this.createFirstColumn();
      this.detailsViewProperty = new BdDetailsViewProperty(List.of(firstColumnDetailBundle));
      BdDetailsView detailsView = new BdDetailsView();
      BdControlPropertyBinder.bind(detailsView, this.detailsViewProperty);
      detailsView.getStyleClass().add("additional-supportmodeinfo-table");
      detailsView.getStylesheets()
         .addAll(this.getClass().getResource("AdditionalSupportMode.css").toExternalForm(), this.getClass().getResource("/css/main.css").toExternalForm());
      VBox moduleSection = new VBox(detailsView);
      moduleSection.getStyleClass().add("bd-spacing--module-section");
      this.setPrefWidth(900.0);
      this.getChildren().add(moduleSection);
   }

   private DetailBundle createFirstColumn() {
      DetailBundle firstColumnDetailBundle = new DetailBundle();
      BdDetail<String> assistanceModeConfigurationDetail = new BdDetail<>(
         this.textProperties.assistModesConfigurableIbd(),
         this.property.assistanceModeConfigurationProperty(),
         this.property.assistanceModeConfigurationProperty(),
         "txtAssistanceModeConfiguration"
      );
      BdDetail<String> startSupportModeDetail = new BdDetail<>(
         this.textProperties.startupAssistMode(), this.property.startSupportModeProperty(), this.property.startSupportModeProperty(), "txtStartSupportMode"
      );
      BdDetail<String> approvalOfSettingsDetail = new BdDetail<>(
         this.textProperties.startupAssistModeConfigurableIbd(),
         this.property.approvalOfSettingsProperty(),
         this.property.approvalOfSettingsProperty(),
         "txtApprovalOfSettings"
      );
      firstColumnDetailBundle.getDetailList().addAll(assistanceModeConfigurationDetail, startSupportModeDetail, approvalOfSettingsDetail);
      return firstColumnDetailBundle;
   }
}
