package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.shared;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.HasDirty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.BaseController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.base.Wrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.controllers.oem.DriveUnitSupportModesController;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.ebikesupportmode.AssistModeCheckboxProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.remotesupportmode.RemoteSupportModeTileViewModel;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.value.ChangeListener;
import javafx.collections.ObservableList;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

public class BrcSupportModeController<M extends HasDirty, W extends Wrapper<M>> extends BaseController<M, W> {
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   protected LanguageWrapper languageWrapper;
   private final RemoteSupportModeTileViewModel viewModel;
   private final ObservableList<Pair<AssistModeDetails, Boolean>> compatibleAssistModes;
   private final Map<AssistModeDetails, AssistModeCheckboxProperty> dbItemBrcPropertyMap = Collections.synchronizedMap(new HashMap<>());
   private BooleanBinding currentAtLeastOneAssistModeIsSelected;
   private final ChangeListener<Boolean> oneToFourAssistModeTextPainter = (o, ov, nv) -> {
      if (Boolean.TRUE.equals(nv)) {
         this.getModel().getOneToFourLabel().fillProperty().set(BdColor.BLACK.get());
      } else {
         this.getModel().getOneToFourLabel().fillProperty().set(BdColor.ERROR.get());
      }
   };

   @Inject
   protected BrcSupportModeController(
      @Assisted RemoteSupportModeTileViewModel remoteModel, @Assisted ObservableList<Pair<AssistModeDetails, Boolean>> compatibleAssistModes
   ) {
      this.viewModel = remoteModel;
      this.compatibleAssistModes = compatibleAssistModes;
   }

   @Override
   protected List<BaseController<M, W>> getChildren() {
      return List.of();
   }

   @Override
   public void initBindings() {
      super.initBindings();
      this.reBindValidity();
      // Bytecode: ObservableList.addListener(InvalidationListener)
      this.compatibleAssistModes.addListener((InvalidationListener) c -> this.reBindValidity());
   }

   private void reBindValidity() {
      if (this.currentAtLeastOneAssistModeIsSelected != null) {
         this.currentAtLeastOneAssistModeIsSelected.removeListener(this.oneToFourAssistModeTextPainter);
      }

      this.currentAtLeastOneAssistModeIsSelected = Bindings.createBooleanBinding(() -> {
         long countOnBrc = this.compatibleAssistModes.stream().filter(it -> Boolean.TRUE.equals(it.getFirst().isAvailableOnBrc())).count();
         return countOnBrc > 0L && countOnBrc <= 4L;
      }, this.compatibleAssistModes.stream().map(it -> it.getFirst().availableOnBrcProperty()).toArray(Observable[]::new));
      this.selfIsValid.bind(this.currentAtLeastOneAssistModeIsSelected);
      this.currentAtLeastOneAssistModeIsSelected.addListener(this.oneToFourAssistModeTextPainter);
      this.oneToFourAssistModeTextPainter.changed(this.currentAtLeastOneAssistModeIsSelected, null, this.currentAtLeastOneAssistModeIsSelected.getValue());
   }

   @NotNull
   public AssistModeCheckboxProperty getOnBrcProperty(AssistModeDetails assistMode) {
      return this.dbItemBrcPropertyMap
         .computeIfAbsent(
            assistMode,
            am -> {
               AssistModeCheckboxProperty onBrcProperty = new AssistModeCheckboxProperty();
               onBrcProperty.getLabelImpl()
                  .labelTextProperty()
                  .bind(
                     DriveUnitSupportModesController.computeDisplayText(
                        this.spRoleProperty(), this.spApplicationRenderWithIdProperty(), am.getIdInProductionContainer(), am.getShortName(), am.getName()
                     )
                  );
               onBrcProperty.selectedProperty().bindBidirectional(am.availableOnBrcProperty());
               onBrcProperty.visibleProperty().bind(am.availableOnBikeProperty());
               onBrcProperty.managedProperty().bind(am.availableOnBikeProperty());
               onBrcProperty.infoTextProperty()
                  .bind(
                     DriveUnitSupportModesController.computeTooltipText(
                        this.spRoleProperty(), this.spApplicationRenderWithIdProperty(), am.getIdInProductionContainer(), am.getShortName(), am.getName()
                     )
                  );
               return onBrcProperty;
            }
         );
   }

   public void onAdded(AssistModeCheckboxProperty onBrcProperty) {
      this.uiExecutor.execute(() -> this.viewModel.getAssistModes().add(onBrcProperty));
   }

   public void onRemoved(Pair<AssistModeDetails, Boolean> dbItem) {
      AssistModeCheckboxProperty brcProperty = this.dbItemBrcPropertyMap.remove(dbItem.getFirst());
      this.uiExecutor.execute(() -> this.viewModel.getAssistModes().removeAll(brcProperty));
   }

   public RemoteSupportModeTileViewModel getModel() {
      return this.viewModel;
   }

   public interface Factory<M extends HasDirty, W extends Wrapper<M>> {
      BrcSupportModeController<M, W> get(RemoteSupportModeTileViewModel remoteModel, ObservableList<Pair<AssistModeDetails, Boolean>> compatibleAssistModes);
   }
}
