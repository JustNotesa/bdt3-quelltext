package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.ibd;

import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumType.StartAssistModePositionEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BikeConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistModeMut;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.AssistModeDetails;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared.BrcSupportModeController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details.BikeConfigurationDataWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.AssistModeCheckboxProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import kotlin.Pair;

public class IbdAssistModeController extends WorkshopConfigurationController {
   @Inject
   protected LanguageWrapper languageWrapper;
   @Inject
   private SharedProperties sharedProperties;
   private final ObservableList<Pair<AssistModeDetails, Boolean>> compatibleAssistModes = FXCollections.observableArrayList();
   private final RemoteSupportModeTileViewModel viewModel;
   private final BrcSupportModeController<BikeConfigurationData, BikeConfigurationDataWrapper> brcSupportModeController;

   @Inject
   public IbdAssistModeController(
      @Assisted RemoteSupportModeTileViewModel viewModel,
      BrcSupportModeController.Factory<BikeConfigurationData, BikeConfigurationDataWrapper> brcSupportModeControllerFactory
   ) {
      this.viewModel = viewModel;
      this.brcSupportModeController = brcSupportModeControllerFactory.get(viewModel, this.compatibleAssistModes);
   }

   @Override
   protected List<BaseController<BikeConfigurationData, BikeConfigurationDataWrapper>> getChildren() {
      return List.of(this.brcSupportModeController);
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.initCheckboxHandling();
      this.initDropDown();
   }

   private void initCheckboxHandling() {
      this.compatibleAssistModes.addListener((ListChangeListener<Pair<AssistModeDetails, Boolean>>)change -> {
         while (change.next()) {
            change.getRemoved().forEach(this.brcSupportModeController::onRemoved);
            change.getAddedSubList().forEach(assistModeAndDefault -> {
               AssistModeCheckboxProperty checkBox = this.brcSupportModeController.getOnBrcProperty(assistModeAndDefault.getFirst());
               this.brcSupportModeController.onAdded(checkBox);
               checkBox.selectedProperty().addListener((observable, oldValue, newValue) -> this.getWrapper().makeDirty());
            });
         }
      });
      ListenerHandle.<Set<IbdAssistModeMut>>createReadableFor(this.getWrapper().assistModesProperty(), assistModes -> {
         if (assistModes == null) {
            this.compatibleAssistModes.clear();
         } else {
            this.compatibleAssistModes.setAll(assistModes.stream().sorted(IbdAssistModeMut.getComparer()).map(assistMode -> {
               AssistModeDetails result = new AssistModeDetails();
               result.setIdInProductionContainer(assistMode.getId());
               result.setName(assistMode.getLongName());
               result.setShortName(assistMode.getShortName());
               result.setAvailableOnBrc(assistMode.getActive());
               result.availableOnBrcProperty().addListener((obs, ov, nv) -> assistMode.setActive(nv));
               result.setAvailableOnBike(true);
               result.setStrength(assistMode.getStrength());
               result.setVersion(assistMode.getVersion());
               return result;
            }).map(it -> new Pair<>(it, false)).collect(Collectors.toList()));
         }
      }).readAndSubscribe();
   }

   private void initDropDown() {
      this.viewModel.getStartupAssistMode().setItemTranslator(this.viewModel.getStartAssistModeProperties()::translate);
      this.viewModel
         .getStartupAssistMode()
         .itemsProperty()
         .get()
         .setAll(List.of(StartAssistModePositionEnum.START_ASSIST_MODE_LAST_USED, StartAssistModePositionEnum.START_ASSIST_MODE_POSITION0));
      this.viewModel.getStartupAssistMode().valueProperty().bindBidirectional(this.getWrapper().startupAssistModeProperty());
      this.viewModel.getStartupAssistMode().disableProperty().bind(this.getWrapper().startupAssistModeConfigurableProperty().isNotEqualTo(Boolean.TRUE));
      this.viewModel
         .getStartupAssistMode()
         .getDeactivationImpl()
         .deactivationTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> Boolean.TRUE.equals(this.getWrapper().getStartupAssistModeConfigurable())
                  ? null
                  : this.sharedProperties.getTextProperty().lockedByManufacturerTooltip().get(),
               this.getWrapper().startupAssistModeConfigurableProperty(),
               this.languageWrapper.selectedLanguageProperty()
            )
         );
   }

   public RemoteSupportModeTileViewModel getModel() {
      return this.viewModel;
   }

   public interface Factory {
      IbdAssistModeController get(RemoteSupportModeTileViewModel viewModel);
   }
}
