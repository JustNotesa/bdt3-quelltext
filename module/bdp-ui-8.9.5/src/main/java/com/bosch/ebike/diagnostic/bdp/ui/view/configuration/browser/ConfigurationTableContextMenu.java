package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.ui.control.contextmenu.BdContextMenu;
import com.bosch.ebike.diagnostic.base.ui.control.contextmenu.BdContextMenuItem;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.control.ContextMenu;

public class ConfigurationTableContextMenu {
   public static final String CONFIGURATION_TABLE_CONTEXT_MENU = "configurationTableContextMenu";
   public static final String PASTE_ONLY_CONFIGURATION_TABLE_CONTECT_MENU = "pasteOnlyConfigurationTableContextMenu";
   public static final String PASTE_TARGET_INVALID = "PASTE_TARGET_INVALID";
   public static final String PASTE = "PASTE";
   public static final String EDIT = "EDIT";
   public static final String COPY = "COPY";
   public static final String PATH_COPY = "PATH_COPY";
   public static final String CUT = "CUT";
   public static final String EXPORT = "EXPORT";
   public static final String DELETE = "DELETE";
   public static final String RETRACT_FROM_PRODUCTION = "RETRACT_FROM_PRODUCTION";
   public static final String RELEASE_FOR_PRODUCTION = "RELEASE_FOR_PRODUCTION";
   private final ConfigurationTableViewTexts textProperties;
   private final BdContextMenu bdContextMenu = new BdContextMenu();
   private final BdContextMenu bdPasteOnlyContextMenu = new BdContextMenu();
   private final SimpleBooleanProperty editVisible = new SimpleBooleanProperty(true);
   private final SimpleBooleanProperty exportVisible = new SimpleBooleanProperty(true);
   private final SimpleBooleanProperty pasteVisible = new SimpleBooleanProperty(false);
   private final SimpleBooleanProperty pasteTargetInvalidVisible = new SimpleBooleanProperty(false);
   private final SimpleBooleanProperty pathCopyVisible = new SimpleBooleanProperty(true);
   private final SimpleBooleanProperty releaseForProductionVisible = new SimpleBooleanProperty(true);
   private final SimpleBooleanProperty retractFromProductionVisible = new SimpleBooleanProperty(true);
   private final SimpleBooleanProperty releaseMultipleForProductionVisible = new SimpleBooleanProperty(true);
   private final SimpleBooleanProperty retractMultipleFromProductionVisible = new SimpleBooleanProperty(true);

   public ConfigurationTableContextMenu(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(ConfigurationTableViewTexts.class);
      this.bdContextMenu.setAutoHide(true);
      this.bdContextMenu.setId("configurationTableContextMenu");
      this.bdPasteOnlyContextMenu.setAutoHide(true);
      this.bdPasteOnlyContextMenu.setId("pasteOnlyConfigurationTableContextMenu");
   }

   public SimpleBooleanProperty editVisibleProperty() {
      return this.editVisible;
   }

   public SimpleBooleanProperty exportVisibleProperty() {
      return this.exportVisible;
   }

   public SimpleBooleanProperty pasteVisibleProperty() {
      return this.pasteVisible;
   }

   public SimpleBooleanProperty pasteTargetInvalidVisibleProperty() {
      return this.pasteTargetInvalidVisible;
   }

   public SimpleBooleanProperty pathCopyVisibleProperty() {
      return this.pathCopyVisible;
   }

   public SimpleBooleanProperty releaseForProductionVisibleProperty() {
      return this.releaseForProductionVisible;
   }

   public SimpleBooleanProperty retractFromProductionVisibleProperty() {
      return this.retractFromProductionVisible;
   }

   public SimpleBooleanProperty releaseMultipleForProductionVisibleProperty() {
      return this.releaseMultipleForProductionVisible;
   }

   public SimpleBooleanProperty retractMultipleFromProductionVisibleProperty() {
      return this.retractMultipleFromProductionVisible;
   }

   public BdContextMenu getContextMenu(ConfigurationTableContextMenuListener listener) {
      this.bdContextMenu.getItems().clear();
      this.addElementsToContextMenu(listener);
      return this.bdContextMenu;
   }

   public BdContextMenu getPasteOnlyContextMenu(ConfigurationTableContextMenuListener listener) {
      this.bdPasteOnlyContextMenu.getItems().clear();
      this.addElementsToPasteOnlyContextMenu(listener);
      return this.bdPasteOnlyContextMenu;
   }

   private void addElementsToContextMenu(ConfigurationTableContextMenuListener listener) {
      BdContextMenuItem edit = this.createAndAddContextMenuItem(
         this.bdContextMenu, this.textProperties.contextEdit(), BdIcon.DOCUMENT_EDIT, ConfigurationTableContextMenuListener.Action.EDIT, listener
      );
      edit.visibleProperty().bind(this.editVisible);
      this.createAndAddContextMenuItem(
         this.bdContextMenu, this.textProperties.contextCopy(), BdIcon.DOCUMENT_COPY, ConfigurationTableContextMenuListener.Action.COPY, listener
      );
      this.createAndAddContextMenuItem(
         this.bdContextMenu, this.textProperties.contextCut(), BdIcon.SCISSORS, ConfigurationTableContextMenuListener.Action.CUT, listener
      );
      BdContextMenuItem pathCopy = this.createAndAddContextMenuItem(
         this.bdContextMenu, this.textProperties.contextPathCopy(), BdIcon.DOCUMENT_COPY, ConfigurationTableContextMenuListener.Action.PATH_COPY, listener
      );
      pathCopy.visibleProperty().bind(this.pathCopyVisible);
      BdContextMenuItem contextRetractSingle = this.createAndAddContextMenuItem(
         this.bdContextMenu,
         this.textProperties.contextRetractSingle(),
         BdIcon.WATCH_OFF_DISABLED_LIGHT,
         ConfigurationTableContextMenuListener.Action.RETRACT_FROM_PRODUCTION,
         listener
      );
      contextRetractSingle.visibleProperty().bind(this.retractFromProductionVisible);
      BdContextMenuItem contextRetractMultiple = this.createAndAddContextMenuItem(
         this.bdContextMenu,
         this.textProperties.contextRetractMultiple(),
         BdIcon.WATCH_OFF_DISABLED_LIGHT,
         ConfigurationTableContextMenuListener.Action.RETRACT_FROM_PRODUCTION,
         listener
      );
      contextRetractMultiple.visibleProperty().bind(this.retractMultipleFromProductionVisible);
      BdContextMenuItem contextReleaseSingle = this.createAndAddContextMenuItem(
         this.bdContextMenu,
         this.textProperties.contextReleaseSingle(),
         BdIcon.WATCH_ON,
         ConfigurationTableContextMenuListener.Action.RELEASE_FOR_PRODUCTION,
         listener
      );
      contextReleaseSingle.visibleProperty().bind(this.releaseForProductionVisible);
      BdContextMenuItem contextReleaseMultiple = this.createAndAddContextMenuItem(
         this.bdContextMenu,
         this.textProperties.contextReleaseMultiple(),
         BdIcon.WATCH_ON,
         ConfigurationTableContextMenuListener.Action.RELEASE_FOR_PRODUCTION,
         listener
      );
      contextReleaseMultiple.visibleProperty().bind(this.releaseMultipleForProductionVisible);
      BdContextMenuItem export = this.createAndAddContextMenuItem(
         this.bdContextMenu, this.textProperties.contextExport(), BdIcon.EXPORT, ConfigurationTableContextMenuListener.Action.EXPORT, listener
      );
      export.visibleProperty().bind(this.exportVisible);
      this.createAndAddContextMenuItem(
         this.bdContextMenu, this.textProperties.contextDelete(), BdIcon.DELETE, ConfigurationTableContextMenuListener.Action.DELETE, listener
      );
   }

   private void addElementsToPasteOnlyContextMenu(ConfigurationTableContextMenuListener listener) {
      BdContextMenuItem paste = this.createAndAddContextMenuItem(
         this.bdPasteOnlyContextMenu, this.textProperties.contextPaste(), BdIcon.CLIPBOARD, ConfigurationTableContextMenuListener.Action.PASTE, listener
      );
      paste.visibleProperty().bind(this.pasteVisible);
      BdContextMenuItem pasteTargetInvalid = this.createAndAddContextMenuItem(
         this.bdPasteOnlyContextMenu, this.textProperties.contextPasteTargetInvalid(), BdIcon.CLIPBOARD, null, listener
      );
      pasteTargetInvalid.setId("PASTE_TARGET_INVALID");
      pasteTargetInvalid.setDisable(true);
      pasteTargetInvalid.visibleProperty().bind(this.pasteTargetInvalidVisibleProperty());
   }

   private BdContextMenuItem createAndAddContextMenuItem(
      ContextMenu contextMenu,
      StringBinding text,
      BdIcon icon,
      ConfigurationTableContextMenuListener.Action action,
      ConfigurationTableContextMenuListener listener
   ) {
      BdContextMenuItem item = new BdContextMenuItem(text, icon);
      if (action != null) {
         item.setId(action.toString());
         item.setOnAction(event -> {
            if (listener != null) {
               listener.actionSelected(action);
            }
         });
      }

      contextMenu.getItems().add(item);
      return item;
   }
}
