package com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.SeverityIconVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.polygon.BdTilePolygonBase.SizeType;
import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Stream;
import javafx.fxml.FXML;

public class BctTileView extends AbstractBctTileView<BctOverviewTileViewModel> {
   @FXML
   private BdIconView icoCriticalError;
   @FXML
   private BdIconView icoError;
   @FXML
   private BdIconView icoWarning;
   @FXML
   private BdIconView icoInfo;
   @FXML
   private BdIconView icoValid;
   private final BdTooltip validIconTooltip = new BdTooltip();
   private final BdTooltip criticalIconTooltip = new BdTooltip();
   private final BdTooltip errorIconTooltip = new BdTooltip();
   private final BdTooltip warningIconTooltip = new BdTooltip();
   private final BdTooltip infoIconTooltip = new BdTooltip();

   @Override
   protected SizeType getPolygonSize() {
      return SizeType.BIG;
   }

   @Override
   protected void doInitialize() {
      super.doInitialize();
      this.configureIssueIcons();
      this.installToolTips();
   }

   private void configureIssueIcons() {
      Map<Severity, BdIconView> severityIcons = new EnumMap<>(
         Map.of(Severity.CRITICAL_ERROR, this.icoCriticalError, Severity.ERROR, this.icoError, Severity.WARNING, this.icoWarning, Severity.INFO, this.icoInfo)
      );
      ComponentTileIconsVisibility componentTileIconsVisibility = this.viewModel.getComponentTileIconsVisibility();
      this.icoValid.visibleProperty().bind(componentTileIconsVisibility.getOkIconVisible());
      SeverityIconVisibility severityIconVisibility = componentTileIconsVisibility.getSeverityIconVisibility();
      Stream.of(Severity.values()).forEach(severity -> severityIcons.get(severity).visibleProperty().bind(severityIconVisibility.getIconVisibility(severity)));
   }

   @Override
   protected void visibilityBindings() {
      super.visibilityBindings();
      BindingUtils.managedPropertyToVisibilityBinding(this.icoValid);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoInfo);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoWarning);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoError);
      BindingUtils.managedPropertyToVisibilityBinding(this.icoCriticalError);
   }

   private void installToolTips() {
      this.validIconTooltip.install(this.icoValid);
      this.validIconTooltip.textProperty().bind(this.getViewModel().getComponentTileTexts().tooltipStatusOkay());
      this.criticalIconTooltip.install(this.icoCriticalError);
      this.criticalIconTooltip.textProperty().bind(this.getViewModel().getComponentTileTexts().tooltipStatusCriticalError());
      this.errorIconTooltip.install(this.icoError);
      this.errorIconTooltip.textProperty().bind(this.getViewModel().getComponentTileTexts().tooltipStatusError());
      this.warningIconTooltip.install(this.icoWarning);
      this.warningIconTooltip.textProperty().bind(this.getViewModel().getComponentTileTexts().tooltipStatusWarning());
      this.infoIconTooltip.install(this.icoInfo);
      this.infoIconTooltip.textProperty().bind(this.getViewModel().getComponentTileTexts().tooltipStatusInformation());
   }
}
