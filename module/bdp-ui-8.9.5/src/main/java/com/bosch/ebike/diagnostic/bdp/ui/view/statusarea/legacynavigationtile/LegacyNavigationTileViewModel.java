package com.bosch.ebike.diagnostic.bdp.ui.view.statusarea.legacynavigationtile;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile.ComponentTileIconsVisibility;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.util.Optional;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class LegacyNavigationTileViewModel implements BdViewModel {
   private static final String ICON_COLOR_GREEN = "bd-fill--light-green";
   private static final String ICON_COLOR_GREY = "bd-color--gray-40";
   private static final String ICON_COLOR_BLUE = "bd-fill--light-blue";
   private static final String ICON_COLOR_RED = "bd-fill--red";
   private final ComponentTileIconsVisibility componentTileIconsVisibility = new ComponentTileIconsVisibility();
   private final BooleanProperty updateIconVisible = new SimpleBooleanProperty();
   private final ObjectProperty<BdIcon> iconProperty = new SimpleObjectProperty<>();
   private final StringProperty iconColorProperty = new SimpleStringProperty();
   private final BooleanProperty isLoggedInIbdProperty = new SimpleBooleanProperty();
   private final BooleanProperty removeProperty = new SimpleBooleanProperty();
   private final BooleanProperty notConnectedIconVisible = new SimpleBooleanProperty();
   private final StringProperty titleProperty = new SimpleStringProperty();
   private final StringProperty subTitleProperty = new SimpleStringProperty();
   private final BooleanProperty preferredLayoutHeightMode = new SimpleBooleanProperty(true);
   private final BooleanProperty preferredIconHeightMode = new SimpleBooleanProperty(true);
   private final ObjectProperty<ActuatorTestModel.ComponentTestState> testStatusProperty = new SimpleObjectProperty<>();
   private final BooleanProperty selectedProperty = new SimpleBooleanProperty();
   private final BooleanProperty connectedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty deactivatedProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty bikeNotConnectedProperty = new SimpleBooleanProperty(false);
   private Optional<Command> tileClickedCommand = Optional.empty();
   private Optional<Command> tileRemovedCommand = Optional.empty();
   private TYPE_VARIANT typeVariant;
   private ActuatorTestModel actuatorTestModel;
   private final ParticipantMixin mixin;

   @Inject
   public LegacyNavigationTileViewModel(ParticipantMixin mixin) {
      this.mixin = mixin;
   }

   public void setTileClickedAction(Action action) {
      this.tileClickedCommand = Optional.of(new DelegateCommand(() -> action));
   }

   public void setTileRemovedClickedAction(Action action) {
      this.tileRemovedCommand = Optional.of(new DelegateCommand(() -> action));
   }

   public void removeTileRemovedClickedAction() {
      this.tileRemovedCommand = Optional.empty();
   }

   @Override
   public void init() {
      this.testStatusProperty.addListener((observable, oldValue, newValue) -> {
         switch (newValue) {
            case TEST_SUCCESSFUL:
               this.iconProperty.set(BdIcon.CHECKMARK);
               this.iconColorProperty.set("bd-fill--light-green");
               break;
            case TEST_FAILED:
               this.iconProperty.set(BdIcon.ALERT_ERROR_FILLED);
               this.iconColorProperty.set("bd-fill--red");
               break;
            case NOT_YET_TESTED:
               this.iconProperty.set(BdIcon.EDIT);
               this.iconColorProperty.set("bd-color--gray-40");
               break;
            case TEST_RUNNING:
               this.iconProperty.set(BdIcon.PLAY);
               this.iconColorProperty.set("bd-fill--light-blue");
         }
      });
      this.subscribeIsLoggedInIbd();
   }

   private void subscribeIsLoggedInIbd() {
      this.mixin.subscribeToDataPointAndRead(CurrentRole.INSTANCE, role -> {
         Boolean isLoggedIn = this.mixin.getBus().read(IsLoggedIn.INSTANCE);
         this.updateIsLoggedInIbdProperty(isLoggedIn, role);
      });
      this.mixin.subscribeToDataPointAndRead(IsLoggedIn.INSTANCE, isLoggedIn -> {
         RoleType role = this.mixin.getBus().read(CurrentRole.INSTANCE);
         this.updateIsLoggedInIbdProperty(isLoggedIn, role);
      });
   }

   private void updateIsLoggedInIbdProperty(Boolean isLoggedIn, RoleType role) {
      this.isLoggedInIbdProperty.set(Boolean.TRUE.equals(isLoggedIn) && role == RoleType.IBD);
   }

   public ObjectProperty<ActuatorTestModel.ComponentTestState> getTestStatusProperty() {
      return this.testStatusProperty;
   }

   public ObjectProperty<BdIcon> getIconProperty() {
      return this.iconProperty;
   }

   public StringProperty getIconColorProperty() {
      return this.iconColorProperty;
   }

   public StringProperty getTitleProperty() {
      return this.titleProperty;
   }

   public StringProperty getSubTitleProperty() {
      return this.subTitleProperty;
   }

   public BooleanProperty getSelectedProperty() {
      return this.selectedProperty;
   }

   public ActuatorTestModel getActuatorTestModel() {
      return this.actuatorTestModel;
   }

   public void setActuatorTestModel(ActuatorTestModel actuatorTestModel) {
      this.actuatorTestModel = actuatorTestModel;
   }

   public TYPE_VARIANT getTypeVariant() {
      return this.typeVariant;
   }

   public void setTypeVariant(TYPE_VARIANT typeVariant) {
      this.typeVariant = typeVariant;
   }

   public void onTileRemovedClicked() {
   }

   public ComponentTileIconsVisibility getComponentTileIconsVisibility() {
      return this.componentTileIconsVisibility;
   }

   public BooleanProperty getUpdateIconVisible() {
      return this.updateIconVisible;
   }

   public BooleanProperty isLoggedInIbdProperty() {
      return this.isLoggedInIbdProperty;
   }

   public BooleanProperty getRemoveProperty() {
      return this.removeProperty;
   }

   public BooleanProperty getConnectedProperty() {
      return this.connectedProperty;
   }

   public BooleanProperty getDeactivatedProperty() {
      return this.deactivatedProperty;
   }

   public BooleanProperty getBikeNotConnectedProperty() {
      return this.bikeNotConnectedProperty;
   }

   public Optional<Command> getTileClickedCommand() {
      return this.tileClickedCommand;
   }

   public Optional<Command> getTileRemovedCommand() {
      return this.tileRemovedCommand;
   }

   public BooleanProperty getPreferredLayoutHeightMode() {
      return this.preferredLayoutHeightMode;
   }

   public BooleanProperty getPreferredIconHeightMode() {
      return this.preferredIconHeightMode;
   }

   public BooleanProperty getNotConnectedIconVisible() {
      return this.notConnectedIconVisible;
   }
}
