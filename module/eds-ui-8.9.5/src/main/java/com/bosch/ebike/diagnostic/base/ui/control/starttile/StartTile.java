package com.bosch.ebike.diagnostic.base.ui.control.starttile;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlDeactivationBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.OnActionProperty;
import java.net.URL;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.css.CssMetaData;
import javafx.css.Styleable;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.text.TextAlignment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StartTile extends VBox implements StartTileBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(StartTile.class);
   public static final String IMG_TILE = "imgTile";
   public static final String TXT_TILE_NAME = "txtTileName";
   public static final String TXT_TILE_DESCRIPTION = "txtTileDescription";
   public static final String START_TILE_DISABLED_ACTIONS = "startTileDisabledActions";
   public static final String START_TILE_DISABLED_ACTION_LOGIN = "startTileDisabledActionLogin";
   public static final String START_TILE_DISABLED_ACTION_READ_MODE = "startTileDisabledActionReadMode";
   public static final String START_TILE_DISABLED_ACTION_ANALYZE_CONNECTION_PROBLEM = "startTileDisabledActionAnalyzeConnectionProblem";
   public static final String START_TILE_DISABLED_ACTION_CHECK_CONNECTION = "startTileDisabledActionCheckConnection";
   public static final String START_TILE_DISABLED_ACTION_CHECK_DATABASE_SETTINGS_AND_RESTART_TOOL = "startTileDisabledActionCheckDatabaseSettingsAndRestartTool";
   public static final String START_TILE_DISABLED_ACTION_ANALYZE_BCT_CONNECTION_PROBLEM = "startTileDisabledActionAnalyzeBctConnectionProblem";
   private final VBox content = new VBox();
   private final BdIconView icoTile = new BdIconView();
   private final BdLabel txtHeading = new BdLabel();
   private final BdLabel txtDescription = new BdLabel();
   private final BdButton btnDisabledAction = new BdButton();
   private final BooleanProperty collapseProperty = new SimpleBooleanProperty();
   private final ObjectProperty<BdButtonProperty> disabledActionButtonProperty = new SimpleObjectProperty<>(new BdButtonProperty());
   private final ObjectProperty<TileState> tileStateProperty = new SimpleObjectProperty<>(TileState.INVISIBLE);
   private final BooleanProperty restrictedProperty = new SimpleBooleanProperty(false);
   private final ControlDeactivationBehavior deactivationData = new ControlDeactivationBehavior(this, this.content);
   private final BdTooltip tooltip = new BdTooltip();
   private ObjectProperty<EventHandler<ActionEvent>> onActionProperty;
   private final StringProperty descriptionProperty = new SimpleStringProperty();

   public StartTile() {
      URL stylesheetURL = this.getClass()
         .getResource("/" + StartTile.class.getPackageName().replace('.', '/') + "/" + StartTile.class.getSimpleName() + ".css");
      String stylesheet = stylesheetURL.toExternalForm();
      this.getStylesheets().add(stylesheet);
      this.getStyleClass().add("start-tile");
      this.visibleProperty().bind(this.tileStateProperty().isNotEqualTo(TileState.INVISIBLE));
      this.managedProperty().bind(this.visibleProperty());
      this.initDisabledActionButton();
      ListenerHandle.<Boolean>createReadableFor(this.collapseProperty, collapse -> {
         this.txtDescription.setVisible(!Boolean.TRUE.equals(collapse));
         this.txtDescription.setManaged(!Boolean.TRUE.equals(collapse));
         if (Boolean.TRUE.equals(collapse)) {
            this.tooltip.install(this);
         } else {
            this.tooltip.uninstall(this);
         }
      }).readAndSubscribe();
      this.getChildren().add(this.content);
      VBox.setVgrow(this.content, Priority.ALWAYS);
      this.content.setAlignment(Pos.CENTER);
      this.content.getStyleClass().add("content");
      this.content.getChildren().add(this.icoTile);
      this.icoTile.setId("imgTile");
      this.icoTile.getStyleClass().add("heading-icon");
      this.content.getChildren().add(this.txtHeading);
      VBox.setVgrow(this.txtHeading, Priority.SOMETIMES);
      this.txtHeading.setId("txtTileName");
      this.txtHeading.getStyleClass().add("heading-text");
      this.txtHeading.setAlignment(Pos.TOP_CENTER);
      this.txtHeading.setTextAlignment(TextAlignment.CENTER);
      this.txtHeading.setMaxLines(2);
      this.content.getChildren().add(this.txtDescription);
      VBox.setVgrow(this.txtDescription, Priority.ALWAYS);
      this.txtDescription.setAlignment(Pos.CENTER);
      this.txtDescription.setId("txtTileDescription");
      this.txtDescription.getStyleClass().add("description-text");
      this.txtDescription.setAlignment(Pos.TOP_CENTER);
      this.txtDescription.setTextAlignment(TextAlignment.CENTER);
      this.txtDescription.setMaxLines(3);
      this.txtDescription.textProperty().bind(this.descriptionProperty());
      this.addEventHandler(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (keyEvent.getCode() == KeyCode.ENTER) {
            this.fire();
         }
      });
      this.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> this.fire());
      this.getChildren().add(this.btnDisabledAction);
      this.btnDisabledAction.addEventHandler(MouseEvent.MOUSE_CLICKED, Event::consume);
      this.tooltip.textProperty().bind(this.txtDescription.textProperty());
      this.restrictedProperty.addListener((observable, oldValue, newValue) -> this.deactivationTextProperty().unbind());
   }

   private void initDisabledActionButton() {
      this.btnDisabledAction.setMaxWidth(Double.MAX_VALUE);
      this.btnDisabledAction.setType(BdButtonBase.ButtonType.TERTIARY);
      this.btnDisabledAction.setId("startTileDisabledActions");
      this.btnDisabledAction.setVisible(false);
      ListenerHandle.<BdButtonProperty>createReadableFor(this.disabledActionButtonProperty, property -> {
         if (property != null) {
            property.assign(this.btnDisabledAction);
            BdListenerUtils.onceValueChanged(this.disabledActionButtonProperty, () -> property.unassign(this.btnDisabledAction));
         }
      }).readAndSubscribe();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   @Override
   protected void layoutChildren() {
      this.collapseProperty.set(this.getHeight() < this.getPrefHeight());
      super.layoutChildren();
   }

   public final ObjectProperty<EventHandler<ActionEvent>> onActionProperty() {
      if (null == this.onActionProperty) {
         this.onActionProperty = new OnActionProperty(this);
      }

      return this.onActionProperty;
   }

   public void setOnAction(EventHandler<ActionEvent> value) {
      this.onActionProperty().set(value);
   }

   public EventHandler<ActionEvent> getOnAction() {
      return this.onActionProperty().get();
   }

   public void fire() {
      if (!this.deactivationData.isDeactivated()) {
         LOGGER.info("Triggered '{}' tile (ID '{}')", this.txtHeading.getText(), this.getId());
         this.fireEvent(new ActionEvent());
      }
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationData;
   }

   @Override
   public ObjectProperty<BdButtonProperty> btnDisabledActionProperty() {
      return this.disabledActionButtonProperty;
   }

   @Override
   public BdButtonProperty getBtnDisabledActionProperty() {
      return this.disabledActionButtonProperty.get();
   }

   @Override
   public void setBtnDisabledActionProperty(BdButtonProperty bdButtonProperty) {
      this.disabledActionButtonProperty.set(bdButtonProperty);
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.icoTile.iconProperty();
   }

   @Override
   public BdIcon getIcon() {
      return this.iconProperty().get();
   }

   @Override
   public void setIcon(BdIcon icon) {
      this.iconProperty().set(icon);
   }

   @Override
   public ObjectProperty<Paint> iconFillProperty() {
      return this.icoTile.fillProperty();
   }

   @Override
   public Paint getIconFill() {
      return this.iconFillProperty().get();
   }

   @Override
   public void setIconFill(Paint fill) {
      this.iconFillProperty().set(fill);
   }

   @Override
   public ObjectProperty<TileState> tileStateProperty() {
      return this.tileStateProperty;
   }

   @Override
   public TileState getTileState() {
      return this.tileStateProperty.get();
   }

   @Override
   public StringProperty headingProperty() {
      return this.txtHeading.textProperty();
   }

   @Override
   public String getHeading() {
      return this.headingProperty().get();
   }

   @Override
   public void setHeading(String heading) {
      this.headingProperty().set(heading);
   }

   @Override
   public StringProperty descriptionProperty() {
      return this.descriptionProperty;
   }

   @Override
   public String getDescription() {
      return this.descriptionProperty().get();
   }

   @Override
   public void setDescription(String description) {
      this.descriptionProperty().set(description);
   }
}
