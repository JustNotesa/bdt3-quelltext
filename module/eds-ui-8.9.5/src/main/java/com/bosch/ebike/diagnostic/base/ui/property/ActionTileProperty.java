package com.bosch.ebike.diagnostic.base.ui.property;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class ActionTileProperty extends BdButtonProperty {
   private final ObjectProperty<BdIcon> iconProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> handler = new SimpleObjectProperty<>();
   private final String id;

   public ActionTileProperty(StringBinding text, BdIcon icon, Runnable handler) {
      this(text, icon, handler, null, BdButtonBase.ButtonType.TERTIARY);
   }

   public ActionTileProperty(StringBinding text, BdIcon icon, Runnable handler, BdButtonBase.ButtonType type) {
      this(text, icon, handler, null, type);
   }

   public ActionTileProperty(StringBinding text, BdIcon icon, Runnable handler, String id) {
      this(text, icon, handler, id, BdButtonBase.ButtonType.TERTIARY);
   }

   private ActionTileProperty(StringBinding text, BdIcon icon, Runnable handler, String id, BdButtonBase.ButtonType type) {
      this.labelTextProperty().bind(text);
      this.iconProperty.set(icon);
      this.handler.set(handler);
      this.id = id;
      this.typeProperty().set(type);
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.iconProperty;
   }

   public ObjectProperty<Runnable> handlerProperty() {
      return this.handler;
   }

   @Override
   public String getId() {
      return this.id;
   }

   public enum Icon {
      DELETE(BdIcon.DELETE),
      REMOTE_CONNECTION(BdIcon.WORLDWIDEWEB),
      CREATE_ISSUE(BdIcon.SERVICE_AGENT),
      UPDATE(BdIcon.CLOUD_DOWNLOAD),
      IMPORT(BdIcon.IMPORT),
      EXPORT(BdIcon.EXPORT),
      TRANSFER_TO_BIKE(BdIcon.BICYCLE_E),
      RESET_STATISTICS(BdIcon.RESET);

      BdIcon bdIcon;

      Icon(BdIcon bdIcon) {
         this.bdIcon = bdIcon;
      }

      public String getStyleClass() {
         return this.bdIcon.getStyleClass();
      }

      public BdIcon getBdIcon() {
         return this.bdIcon;
      }
   }
}
