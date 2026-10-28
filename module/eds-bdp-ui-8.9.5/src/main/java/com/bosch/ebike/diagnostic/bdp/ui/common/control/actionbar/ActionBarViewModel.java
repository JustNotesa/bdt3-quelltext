package com.bosch.ebike.diagnostic.bdp.ui.common.control.actionbar;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ActionBarViewModel implements ActionBarControl {
   private final ObservableList<ControlCollapse> optionalCollapsibleChildren = FXCollections.observableArrayList(new ArrayList<>());
   private final BooleanProperty serviceIntervalVisibleAndManaged = new SimpleBooleanProperty(true);
   private final BooleanProperty collapsed = new SimpleBooleanProperty(false);
   private final BooleanProperty visible = new SimpleBooleanProperty(false);
   private final BooleanProperty managed = new SimpleBooleanProperty(false);
   private final ActionBarTexts textProperties;
   private final StringBinding collapseButtonText;
   private final ObjectBinding<BdIcon> collapseIcon;
   private final Settings settings;
   private final ActionBarModel actionBarModel;
   private final Consumer<Boolean> collapsedConsumer = this.collapsed::set;

   @Inject
   public ActionBarViewModel(Settings settings, BdPropertiesFactory propertiesFactory, ActionBarModel actionBarModel) {
      this.settings = settings;
      this.actionBarModel = actionBarModel;
      this.actionBarModel.startSubscriptions();
      this.textProperties = propertiesFactory.createTextProperties(ActionBarTexts.class);
      this.collapseButtonText = Bindings.when(this.collapsed).then(this.textProperties.btnTextExpand()).otherwise(this.textProperties.btnTextCollapse());
      this.collapseIcon = Bindings.when(this.collapsed).then(BdIcon.BACK_LEFT_DOUBLE).otherwise(BdIcon.FORWARD_RIGHT_DOUBLE);
      this.collapsed.set(settings.get(Setting.ActionBarCollapsed));
   }

   @Override
   public void load() {
      this.settings.readAndSubscribe(Setting.ActionBarCollapsed, this.collapsedConsumer);
   }

   @Override
   public void unload() {
      this.settings.unsubscribe(Setting.ActionBarCollapsed, this.collapsedConsumer);
   }

   @Override
   public void addCollapsibleChild(ControlCollapse collapsibleChildNode) {
      this.optionalCollapsibleChildren.add(collapsibleChildNode);
   }

   @Override
   public void addAllCollapsibleChildren(Collection<? extends ControlCollapse> collapsibleChildren) {
      this.optionalCollapsibleChildren.addAll(collapsibleChildren);
   }

   @Override
   public void addAllCollapsibleChildren(ControlCollapse... collapsibleChildren) {
      this.optionalCollapsibleChildren.addAll(collapsibleChildren);
   }

   @Override
   public int numberOfCollapsibleChildren() {
      return this.optionalCollapsibleChildren.size();
   }

   @Override
   public void clearCollapsibleChildren() {
      this.optionalCollapsibleChildren.clear();
   }

   public BooleanProperty serviceIntervalVisibleAndManagedProperty() {
      return this.serviceIntervalVisibleAndManaged;
   }

   @Override
   public void setServiceIntervalManagedAndVisible(boolean managedAndVisible) {
      this.serviceIntervalVisibleAndManaged.set(managedAndVisible);
   }

   public StringBinding collapseButtonText() {
      return this.collapseButtonText;
   }

   public ObjectBinding<BdIcon> collapseButtonIcon() {
      return this.collapseIcon;
   }

   public ReadOnlyBooleanProperty collapsedProperty() {
      return this.collapsed;
   }

   public BooleanProperty visibleProperty() {
      return this.visible;
   }

   @Override
   public boolean isVisible() {
      return this.visible.get();
   }

   public BooleanProperty managedProperty() {
      return this.managed;
   }

   @Override
   public boolean isManaged() {
      return this.managed.get();
   }

   @Override
   public void setManagedAndVisible(boolean isManagedAndVisible) {
      this.managed.set(isManagedAndVisible);
      this.visible.set(isManagedAndVisible);
   }

   public void onCollapseAction() {
      this.settings.put(Setting.ActionBarCollapsed, !this.collapsed.get());
   }

   public ObservableList<ControlCollapse> getCollapsibleChildren() {
      return this.optionalCollapsibleChildren;
   }

   protected ReadOnlyBooleanProperty hasPermissionToSeeServiceInterval() {
      return this.actionBarModel.getHasPermissionToSeeServiceInterval();
   }
}
