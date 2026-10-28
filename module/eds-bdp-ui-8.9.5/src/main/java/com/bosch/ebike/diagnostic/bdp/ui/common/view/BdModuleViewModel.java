package com.bosch.ebike.diagnostic.bdp.ui.common.view;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar.ActionBarControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

public class BdModuleViewModel implements BdViewModel {
   private final BooleanProperty enableModuleSwitchProperty;
   private final BooleanProperty statusAreaManagedProperty;
   private final BooleanProperty statusAreaVisibleProperty;
   private final ObjectProperty<RoleType> currentRoleProperty;
   private final ObjectProperty<Boolean> isLoggedInProperty;
   private final List<Runnable> onLoadActions = new ArrayList<>();
   private final List<Runnable> onUnloadActions = new ArrayList<>();
   @Inject
   private ActionBarControl actionBarViewModel;
   @Inject
   private BdModuleStatusArea bdModuleStatusArea;
   private final UiParticipantMixin participant;
   private final ModuleId moduleId;

   public BdModuleViewModel(Bus bus, UIExecutor uiExecutor, ModuleId moduleId) {
      this.participant = new UiParticipantMixin(bus, uiExecutor);
      this.currentRoleProperty = new SimpleObjectProperty<>(RoleType.UNKNOWN);
      this.isLoggedInProperty = new SimpleObjectProperty<>(null);
      this.enableModuleSwitchProperty = new SimpleBooleanProperty(false);
      this.statusAreaManagedProperty = new SimpleBooleanProperty(false);
      this.statusAreaVisibleProperty = new SimpleBooleanProperty(false);
      this.moduleId = moduleId;
   }

   public BooleanProperty enableModuleSwitchProperty() {
      return this.enableModuleSwitchProperty;
   }

   public BooleanProperty statusAreaManagedProperty() {
      return this.statusAreaManagedProperty;
   }

   public BooleanProperty statusAreaVisibleProperty() {
      return this.statusAreaVisibleProperty;
   }

   @Override
   public void init() {
      this.getParticipant().init();
   }

   @Override
   public void load() {
      this.getParticipant().subscribeToDataPointAndReadFromUi(CurrentRole.INSTANCE, this.currentRoleProperty::set);
      this.getParticipant().subscribeToDataPointAndReadFromUi(IsLoggedIn.INSTANCE, this.isLoggedInProperty::set);
      this.onLoadActions.forEach(this.getUIExecutor()::execute);
      this.actionBarViewModel.load();
   }

   public List<Runnable> getOnLoadActions() {
      return this.onLoadActions;
   }

   @Override
   public void unload() {
      this.actionBarViewModel.unload();
      this.onUnloadActions.forEach(Runnable::run);
      this.isLoggedInProperty.set(null);
      this.getParticipant().getAllOpenSubscriptions().forEach(this.getParticipant()::unsubscribeAll);
   }

   public List<Runnable> getOnUnloadActions() {
      return this.onUnloadActions;
   }

   @Deprecated(since = "3.2.1", forRemoval = false)
   public RoleType getCurrentRole() {
      return this.currentRoleProperty.get();
   }

   @Deprecated(since = "3.2.1", forRemoval = false)
   public ObjectProperty<RoleType> currentRoleProperty() {
      return this.currentRoleProperty;
   }

   @Deprecated(since = "3.2.1", forRemoval = false)
   public Boolean isLoggedIn() {
      return this.isLoggedInProperty.get();
   }

   @Deprecated(since = "3.2.1", forRemoval = false)
   public ObjectProperty<Boolean> isLoggedInProperty() {
      return this.isLoggedInProperty;
   }

   public ActionBarControl getActionBarControl() {
      return this.actionBarViewModel;
   }

   @Deprecated(since = "3.2.1", forRemoval = false)
   protected Bus getBus() {
      return this.getParticipant().getBus();
   }

   @Deprecated(since = "3.2.1", forRemoval = false)
   protected UIExecutor getUIExecutor() {
      return this.getParticipant().getUiExecutor();
   }

   @Deprecated(since = "3.2.1", forRemoval = false)
   public UiParticipantMixin getParticipant() {
      return this.participant;
   }

   public BdModuleStatusArea getBdModuleStatusArea() {
      return this.bdModuleStatusArea;
   }

   public ModuleId getModuleId() {
      return this.moduleId;
   }
}
