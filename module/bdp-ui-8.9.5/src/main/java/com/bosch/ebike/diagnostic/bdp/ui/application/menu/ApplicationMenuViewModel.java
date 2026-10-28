package com.bosch.ebike.diagnostic.bdp.ui.application.menu;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlDeactivationImpl;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.DataPoints.AddingAssistModesLocked;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.Events.BikeReconnectedWithExistingUnsavedEntries;
import com.bosch.ebike.diagnostic.bdp.ui.application.menu.menubutton.BdMenuButton;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.SetChangeListener;
import javafx.css.PseudoClass;
import javafx.scene.Node;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Unit;
import org.apache.commons.lang3.tuple.ImmutablePair;
import org.apache.commons.lang3.tuple.Pair;

@Singleton
public class ApplicationMenuViewModel implements BdViewModel, Menu {
   private final UserActionEventPublisher publisher;
   private final ApplicationMenuViewModel.SortedList navigationItems;
   private final ApplicationMenuViewModel.SortedList metaNavigationItems;
   private final ObjectProperty<BdMenuButton> minimizedNavigationItem = new SimpleObjectProperty<>();
   private final ObservableList<BdMenuButton> homeNavigationItems = FXCollections.synchronizedObservableList(FXCollections.observableArrayList());
   private final ObservableList<BdMenuButton> maximizedNavigationItems = FXCollections.synchronizedObservableList(FXCollections.observableArrayList());
   private final ObservableList<BdMenuButton> minimizedNavigationItems = FXCollections.synchronizedObservableList(FXCollections.observableArrayList());
   private final ObservableList<BdMenuButton> minimizedDropdownItems = FXCollections.synchronizedObservableList(FXCollections.observableArrayList());
   private final ObservableList<BdMenuButton> subNavigationItems = FXCollections.synchronizedObservableList(FXCollections.observableArrayList());
   final BooleanProperty dropDownShowingProperty = new SimpleBooleanProperty();
   final ObjectProperty<BdMenuButton> selectedMainNavigationItem = new SimpleObjectProperty<>();
   final ObjectProperty<BdMenuButton> selectedSubNavigationItem = new SimpleObjectProperty<>();
   final ObjectProperty<BdMenuButton> selectedNavigationItem = new SimpleObjectProperty<>();
   final ObjectProperty<BdMenuButton> serviceBookItemProperty = new SimpleObjectProperty<>();
   final ObjectProperty<BdMenuButton> serviceAndReportsItemProperty = new SimpleObjectProperty<>();
   final ObjectProperty<BdMenuButton> supportModesNaviationProperty = new SimpleObjectProperty<>();
   private final UiParticipantMixin mixin;
   private final BooleanProperty isAddingAssistModesLocked = new SimpleBooleanProperty();
   private final ApplicationMenuModel model;
   final ApplicationMenuViewModel.ApplicationMenuTextProperties textProperties;
   private final ApplicationMenuViewModel.DriveUnitAssistModeTextProperties assistModeTextProperties;

   @Inject
   public ApplicationMenuViewModel(
      UiParticipantMixin mixin, UserActionEventPublisher publisher, BdPropertiesFactory propertiesFactory, ApplicationMenuModel model
   ) {
      this.mixin = mixin;
      this.publisher = publisher;
      this.model = model;
      this.navigationItems = new ApplicationMenuViewModel.SortedList();
      this.metaNavigationItems = new ApplicationMenuViewModel.SortedList();
      this.textProperties = propertiesFactory.createTextProperties(ApplicationMenuViewModel.ApplicationMenuTextProperties.class);
      this.assistModeTextProperties = propertiesFactory.createTextProperties(ApplicationMenuViewModel.DriveUnitAssistModeTextProperties.class);
   }

   @Override
   public void init() {
      this.selectedMainNavigationItem.addListener((observable, oldValue, newValue) -> this.selectNavigationMenuItem(oldValue, newValue));
      Consumer<Boolean> toStartCenter = doIt -> {
         if (Boolean.TRUE.equals(doIt)) {
            this.selectedMainNavigationItem.set(null);
         }
      };
      ListenerHandle.createReadableFor(this.selectedMainNavigationItem, Node::disabledProperty, toStartCenter).subscribe();
      ListenerHandle.createReadableFor(this.selectedMainNavigationItem, ControlDeactivationImpl::deactivatedProperty, toStartCenter).subscribe();
      ListenerHandle.<BdMenuButton>createReadableFor(
            this.subNavigationItems,
            addedItem -> ListenerHandle.<Boolean>createReadableFor(
                  addedItem.selectedProperty(),
                  () -> this.selectedSubNavigationItem.set(this.subNavigationItems.stream().filter(BdMenuButton::isSelected).findFirst().orElse(null))
               )
               .readAndSubscribeUntilObjectRemoved(this.subNavigationItems, addedItem),
            null
         )
         .readAndSubscribe();
      Runnable updateSelectedNavigationItem = () -> {
         if (this.selectedSubNavigationItem.get() != null) {
            this.selectedNavigationItem.set(this.selectedSubNavigationItem.get());
         } else if (this.selectedMainNavigationItem.get() != null) {
            this.selectedNavigationItem.set(this.selectedMainNavigationItem.get());
         } else {
            this.selectedNavigationItem.set(null);
         }
      };
      ListenerHandle.createReadableFor(this.selectedMainNavigationItem, updateSelectedNavigationItem).subscribe();
      ListenerHandle.createReadableFor(this.selectedSubNavigationItem, updateSelectedNavigationItem).subscribe();
      Consumer<Boolean> doNavigateOnDisableOrDeactivation = update -> {
         if (update != null && update && this.selectedNavigationItem.get() == this.selectedSubNavigationItem.get()) {
            this.selectedSubNavigationItem.get().setSelected(false);
            switch (this.selectedMainNavigationItem.get().getMenuItem()) {
               case SERVICE_AND_REPORTS:
                  this.publisher.publishEvent(MenuItem.HOME);
                  break;
               default:
                  this.publisher.publishEvent(this.selectedMainNavigationItem.get().getMenuItem());
            }
         }
      };
      ListenerHandle.createReadableFor(this.selectedNavigationItem, Node::disabledProperty, doNavigateOnDisableOrDeactivation).subscribe();
      ListenerHandle.createReadableFor(this.selectedNavigationItem, ControlDeactivationImpl::deactivatedProperty, doNavigateOnDisableOrDeactivation)
         .subscribe();
      this.publisher.registerForUserActionEvents(event -> this.mixin.getUiExecutor().execute(() -> this.onActionEvent(event)));
      this.manageAssistModesBadge();
      this.manageServiceBookBadges();
      this.model.startSubscriptions();
   }

   protected void updateServiceBookBadgeCounter() {
      RoleType role = this.mixin.getBus().read(CurrentRole.INSTANCE);
      int badgeCounter = 0;
      if (role != null && role.isIbd()) {
         List<? extends ServiceBookEntry> unsavedEntries = this.mixin.getBus().read(UnsavedEntriesOfCurrentBike.INSTANCE);
         badgeCounter = unsavedEntries != null ? unsavedEntries.size() : 0;
      }

      if (this.serviceAndReportsItemProperty.get() != null) {
         this.serviceAndReportsItemProperty.get().getBadge().setCounter(badgeCounter);
      }

      if (this.serviceBookItemProperty.get() != null) {
         this.serviceBookItemProperty.get().getBadge().setCounter(badgeCounter);
      }
   }

   protected void updateServiceBookBadgeSuppression() {
      BdMenuButton sarItem = this.serviceAndReportsItemProperty.get();
      if (sarItem != null) {
         sarItem.getBadge().setSuppress(sarItem.isSelected() || 0 == sarItem.getBadge().getCounter());
      }

      BdMenuButton sbItem = this.serviceBookItemProperty.get();
      if (sbItem != null) {
         sbItem.getBadge().setSuppress(sbItem == this.selectedNavigationItem.get() || 0 == sbItem.getBadge().getCounter());
      }
   }

   private void manageServiceBookBadges() {
      this.updateServiceBookBadgeCounter();
      this.mixin.subscribeToDataPointFromUi(CurrentRole.INSTANCE, role -> this.updateServiceBookBadgeCounter());
      this.mixin.subscribeToDataPointFromUi(UnsavedEntriesOfCurrentBike.INSTANCE, unsavedEntries -> {
         this.updateServiceBookBadgeCounter();
         this.updateServiceBookBadgeSuppression();
      });
      ListenerHandle.<BdMenuButton>createReadableFor(this.serviceBookItemProperty, () -> {
         this.updateServiceBookBadgeCounter();
         this.updateServiceBookBadgeSuppression();
      }).subscribe();
      ListenerHandle.<BdMenuButton>createReadableFor(this.serviceAndReportsItemProperty, () -> {
         this.updateServiceBookBadgeCounter();
         this.updateServiceBookBadgeSuppression();
      }).subscribe();
      ListenerHandle.createReadableFor(this.selectedNavigationItem, this::updateServiceBookBadgeSuppression).subscribe();
      this.manageBikeReconnects();
   }

   private void manageBikeReconnects() {
      // Bytecode: subscribe:(Event, java.util.function.Consumer) – daher der Cast auf Consumer
      this.mixin.subscribe(BikeReconnectedWithExistingUnsavedEntries.INSTANCE, (Consumer<Unit>)ignore -> this.updateServiceBookBadgeSuppression());
   }

   void manageMinimizedNavigationItemBadge() {
      ListenerHandle.<BdMenuButton>createReadableFor(this.minimizedNavigationItem, item -> {
         if (item != null) {
            item.getPseudoClassStates().addListener((SetChangeListener<PseudoClass>)change -> {
               if (change.wasAdded() && change.getElementAdded().equals(BdMenuButton.DROPDOWN_SHOWING_PSEUDO_CLASS)) {
                  item.getBadge().labelTextProperty().unbind();
                  item.getBadge().setLabelText(null);
                  this.dropDownShowingProperty.set(true);
               }

               if (change.wasRemoved() && change.getElementRemoved().equals(BdMenuButton.DROPDOWN_SHOWING_PSEUDO_CLASS)) {
                  this.dropDownShowingProperty.set(false);
                  this.createReadableForItemProperty(item);
               }
            });
            if (!item.getPseudoClassStates().contains(BdMenuButton.DROPDOWN_SHOWING_PSEUDO_CLASS)) {
               this.createReadableForItemProperty(item);
            }
         }
      }).readAndSubscribe();
   }

   private void createReadableForItemProperty(BdMenuButton item) {
      ListenerHandle.<BdMenuButton>createReadableFor(this.serviceAndReportsItemProperty, partnerItem -> {
         if (partnerItem != null) {
            item.getBadge().labelTextProperty().bind(partnerItem.getBadge().labelTextProperty());
         } else {
            item.getBadge().labelTextProperty().unbind();
            item.setLabelText(null);
         }
      }).readAndSubscribeUntilChangeOf(this.dropDownShowingProperty);
   }

   private void manageAssistModesBadge() {
      this.mixin.subscribeToDataPointAndReadFromUi(CurrentRole.INSTANCE, role -> {
         BdMenuButton button = this.supportModesNaviationProperty.get();
         if (button != null) {
            button.getBadge().setSuppress(role == null || !role.isIbd());
         }
      });
      ListenerHandle.<Number>createReadableFor(
            this.model.getNumberOfAvailableApplications(), () -> this.mixin.getUiExecutor().execute(this::updateAssistModeBadgeText)
         )
         .readAndSubscribe();
      this.mixin.subscribeToDataPointAndReadFromUi(AddingAssistModesLocked.INSTANCE, this.isAddingAssistModesLocked::set);
      ListenerHandle.createReadableFor(this.isAddingAssistModesLocked, this::updateAssistModeBadgeText).readAndSubscribe();
   }

   private void updateAssistModeBadgeText() {
      if (this.supportModesNaviationProperty.get() != null) {
         if (Boolean.FALSE.equals(this.isAddingAssistModesLocked.get())) {
            this.supportModesNaviationProperty.get().getBadge().setCounter(this.model.getNumberOfAvailableApplications().intValue());
         }

         this.supportModesNaviationProperty.get().getBadge().infoTextProperty().bind(this.assistModeTextProperties.additionalAssistModesAvailable());
      }
   }

   @Override
   public void addHomeNavigationItem(BdMenuButton item) {
      this.homeNavigationItems.add(item);
   }

   @Override
   public void addNavigationItem(BdMenuButton item) {
      this.navigationItems.addItem(item);
      if (MenuItem.SERVICE_AND_REPORTS.equals(item.getMenuItem())) {
         this.serviceAndReportsItemProperty.set(item);
         this.initListenerForSubMenuButton(item, MenuItem.SERVICE_BOOK, this.serviceBookItemProperty);
      } else if (MenuItem.DIAGNOSTIC.equals(item.getMenuItem())) {
         this.initListenerForSubMenuButton(item, MenuItem.ASSIST_MODES, this.supportModesNaviationProperty);
      }
   }

   private void initListenerForSubMenuButton(BdMenuButton parentButton, MenuItem subMenuButton, ObjectProperty<BdMenuButton> subMenuButtonProperty) {
      ListenerHandle.<BdMenuButton>createReadableFor(parentButton.getSubMenuButtons(), added -> {
         if (subMenuButton.equals(added.getMenuItem())) {
            subMenuButtonProperty.set(added);
         }
      }, removed -> {
         if (subMenuButton.equals(removed.getMenuItem())) {
            subMenuButtonProperty.set(removed);
         }
      }).readAndSubscribe();
   }

   @Override
   public void addMetaNavigationItem(BdMenuButton item) {
      this.metaNavigationItems.addItem(item);
   }

   @Override
   public void setMinimizedNavigationItem(BdMenuButton item) {
      this.minimizedNavigationItem.set(item);
   }

   @Override
   public void setMinimizedDropdownItems(List<BdMenuButton> item) {
      this.minimizedDropdownItems.setAll(item);
   }

   public ObservableList<BdMenuButton> getMinimizedDropdownItems() {
      return this.minimizedDropdownItems;
   }

   ObservableList<BdMenuButton> getHomeNavigationItems() {
      return this.homeNavigationItems;
   }

   ObservableList<BdMenuButton> getMaximizedNavigationItems() {
      return this.maximizedNavigationItems;
   }

   ObservableList<BdMenuButton> getMinimizedNavigationItems() {
      return this.minimizedNavigationItems;
   }

   ObservableList<BdMenuButton> getSubNavigationItems() {
      return this.subNavigationItems;
   }

   ObservableList<BdMenuButton> getMetaNavigationItems() {
      return this.metaNavigationItems.getItems();
   }

   private void selectNavigationMenuItem(BdMenuButton oldValue, BdMenuButton newValue) {
      this.mixin.getUiExecutor().execute(() -> {
         if (oldValue != newValue) {
            if (oldValue != null) {
               oldValue.setSelected(false);
               oldValue.getSubMenuButtons().forEach(subItem -> subItem.setSelected(false));
            }

            this.maximizedNavigationItems.clear();
            this.minimizedNavigationItems.clear();
            this.subNavigationItems.clear();
            if (newValue != null) {
               this.maximizedNavigationItems.addAll(this.navigationItems.getItems());
               if (this.minimizedNavigationItem.get() != null) {
                  this.minimizedNavigationItems.addAll(this.minimizedNavigationItem.get(), newValue);
               }

               newValue.setSelected(true);
               this.subNavigationItems.addAll(newValue.getSubMenuButtons());
               if (!newValue.getSubMenuButtons().isEmpty()) {
                  this.publishSelectedOrFirst(newValue.getSubMenuButtons());
               }
            }
         }
      });
   }

   protected BdMenuButton findFirstEnabled(List<BdMenuButton> buttons) {
      for (BdMenuButton curr : buttons) {
         if (!curr.isDisabled() && !curr.isDeactivated()) {
            return curr;
         }
      }

      return null;
   }

   private void publishSelectedOrFirst(List<BdMenuButton> buttons) {
      BdMenuButton button = buttons.stream().filter(BdMenuButton::isSelected).findFirst().orElse(this.findFirstEnabled(buttons));
      if (button != null) {
         this.publisher.publishEvent(button.getMenuItem());
      }
   }

   private void onActionEvent(UserActionEvent event) {
      MenuItem menuItem = event.getClickedMenuButton();
      MenuItem navigationMenuItem = menuItem.isSubNavigationMenuButton() ? menuItem.getNavigationMenuItem() : menuItem;
      if (!menuItem.isMetaNavigationMenuButton()) {
         if (menuItem.isHomeMenuButton()) {
            this.navigationItems.getItems().forEach(item -> item.getSubMenuButtons().forEach(subItem -> subItem.setSelected(false)));
         }

         this.navigationItems.getItems().stream().filter(item -> item.getMenuItem() == navigationMenuItem).findFirst().ifPresentOrElse(item -> {
            if (menuItem.isSubNavigationMenuButton()) {
               item.getSubMenuButtons().forEach(menuButton -> menuButton.setSelected(menuButton.getMenuItem() == menuItem));
            } else if (item == this.selectedMainNavigationItem.get()) {
               item.getSubMenuButtons().forEach(subItem -> subItem.setSelected(false));
               if (!item.getSubMenuButtons().isEmpty()) {
                  this.publishSelectedOrFirst(item.getSubMenuButtons());
               }
            } else {
               this.selectedMainNavigationItem.set(item);
            }
         }, () -> this.selectedMainNavigationItem.set(null));
      }
   }

   public ObjectProperty<BdMenuButton> selectedMainNavigationMenuItem() {
      return this.selectedMainNavigationItem;
   }

   @Bundle(tag = "diagnostic", prefix = "ApplicationMenu")
   public interface ApplicationMenuTextProperties extends TextProperties {
      StringBinding serviceBookBadge();
   }

   @Bundle(tag = "diagnostic", prefix = "DriveUnitSupportModiText")
   public interface DriveUnitAssistModeTextProperties extends TextProperties {
      StringBinding additionalAssistModesAvailable();
   }

   private static final class SortedList {
      private final ListProperty<BdMenuButton> items = new SimpleListProperty<>(FXCollections.observableArrayList());
      private final List<Pair<BdMenuButton, Integer>> sortedItems = new ArrayList<>();

      public SortedList() {
      }

      public ObservableList<BdMenuButton> getItems() {
         return this.items.get();
      }

      public ListProperty<BdMenuButton> itemsProperty() {
         return this.items;
      }

      public void addItem(BdMenuButton item) {
         ImmutablePair<BdMenuButton, Integer> pair = new ImmutablePair<>(item, item.getSortOrder());
         this.sortedItems.add(pair);
         this.sortedItems.sort(this::compareMenuButtons);
         int index = this.sortedItems.indexOf(pair);
         this.items.add(index, item);
      }

      private int compareMenuButtons(Pair<BdMenuButton, Integer> node1, Pair<BdMenuButton, Integer> node2) {
         return node1.getValue() - node2.getValue();
      }
   }
}
