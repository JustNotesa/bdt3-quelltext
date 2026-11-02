package com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.details.navigation;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.statusarea.StatusAreaTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ComponentTestsModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.legacynavigationtile.LegacyNavigationTileViewModel;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class TestNavigationViewModel implements BdViewModel {
   private Optional<Command> backButtonPressedCommand = Optional.empty();
   private final List<TestNavigationViewModel.OnTestTileSelectedListener> listeners;
   private final ComponentTestsModel componentTestsModel;
   private final TestTileProperty.TestTypeVariantProperties properties;
   private final List<LegacyNavigationTileViewModel> testTileViewModelList = new ArrayList<>();
   private final BdButtonProperty backButtonProperty = new BdButtonProperty();
   private final BooleanProperty showBackButtonProperty = new SimpleBooleanProperty(false);
   private final StatusAreaTexts statusAreaTexts;

   @Inject
   private TestNavigationViewModel(BdPropertiesFactory bdPropertiesFactory, ComponentTestsModel componentTestsModel) {
      this.componentTestsModel = componentTestsModel;
      this.listeners = new ArrayList<>();
      this.statusAreaTexts = bdPropertiesFactory.create(StatusAreaTexts.class);
      this.properties = bdPropertiesFactory.create(TestTileProperty.TestTypeVariantProperties.class);
      this.installBackButtonBehaviour();
   }

   public TestTileProperty.TestTypeVariantProperties getTestTypeVariantProperties() {
      return this.properties;
   }

   public ComponentTestsModel getComponentTestsModel() {
      return this.componentTestsModel;
   }

   public void setTileSelected(ActuatorTestModel actuatorTestModel) {
      this.selectTestNavigationTile(actuatorTestModel);
   }

   public void selectTestNavigationTileAndFireEvent(ActuatorTestModel actuatorTestModel) {
      this.selectTestNavigationTile(actuatorTestModel);
      this.fireTestTileSelected(actuatorTestModel);
   }

   private void selectTestNavigationTile(ActuatorTestModel actuatorTestModel) {
      this.testTileViewModelList
         .forEach(
            testNavigationTileViewModel -> {
               testNavigationTileViewModel.getSelectedProperty().set(false);
               if (testNavigationTileViewModel.getActuatorTestModel().getTypeVariant() == actuatorTestModel.getTypeVariant()
                  && testNavigationTileViewModel.getActuatorTestModel() == actuatorTestModel) {
                  testNavigationTileViewModel.getSelectedProperty().set(true);
               }
            }
         );
   }

   public BooleanProperty getShowBackButtonProperty() {
      return this.showBackButtonProperty;
   }

   public void installBackButtonBehaviour() {
      this.backButtonProperty.visibleProperty().bind(this.showBackButtonProperty);
      this.backButtonProperty.managedProperty().bind(this.showBackButtonProperty);
      this.backButtonProperty.labelTextProperty().bind(this.statusAreaTexts.backToOverview());
      this.backButtonProperty.onActionProperty().set(event -> this.onBackButtonPressed());
   }

   public void addTestTileSelectedListener(TestNavigationViewModel.OnTestTileSelectedListener listener) {
      this.listeners.add(listener);
   }

   private void fireTestTileSelected(ActuatorTestModel actuatorTestModel) {
      this.listeners.forEach(onTestTileSelectedListener -> onTestTileSelectedListener.testSelected(actuatorTestModel));
   }

   public List<LegacyNavigationTileViewModel> getTestTileViewModelList() {
      return this.testTileViewModelList;
   }

   public void onBackButtonPressed() {
      this.backButtonPressedCommand.ifPresent(Command::execute);
   }

   public void setBackButtonPressedCommand(Action backButtonPressedCommand) {
      this.backButtonPressedCommand = Optional.of(new DelegateCommand(() -> backButtonPressedCommand));
   }

   public BdButtonProperty getBackButtonProperty() {
      return this.backButtonProperty;
   }

   @FunctionalInterface
   public interface OnTestTileSelectedListener {
      void testSelected(ActuatorTestModel actuatorTestModel);
   }
}
