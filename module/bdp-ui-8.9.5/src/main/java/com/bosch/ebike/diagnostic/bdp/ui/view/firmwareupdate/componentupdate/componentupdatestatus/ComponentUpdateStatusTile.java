package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdate.componentupdatestatus;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.util.BdStyling;
import javafx.beans.binding.Bindings;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextBoundsType;

public class ComponentUpdateStatusTile extends VBox implements ComponentUpdateStatusTileBase {
   public static final String IMAGE_PANE_STYLE_CLASS = "bd-component-update-status-tile-image-pane";
   public static final String IMAGE_VIEW_STYLE_CLASS = "bd-component-update-status-tile-image-view";
   public static final String PROGRESS_PANE_STYLE_CLASS = "bd-component-update-status-tile-progress-pane";
   public static final String PROGRESS_TEXT_BOX_STYLE_CLASS = "bd-component-update-status-tile-progress-text-box";
   public static final String PROGRESS_TEXT_NUMBER_STYLE_CLASS = "bd-component-update-status-tile-progress-text-number";
   public static final String PROGRESS_PERCENT_SYMBOL_STYLE_CLASS = "bd-component-update-status-tile-progress-text-percent-symbol";
   public static final String PROGRESS_ICON_STYLE_CLASS = "bd-component-update-status-tile-progress-icon";
   private final ControlBaseBehavior baseBehavior;
   private final BdIconView progressIcon = new BdIconView();
   private final BdText progressTextPercentSymbolLeft = new BdText("%");
   private final BdText progressTextNumber = new BdText();
   private final BdText progressTextPercentSymbol = new BdText("%");
   protected final HBox progressTextBox = new HBox(this.progressTextPercentSymbolLeft, this.progressTextNumber, this.progressTextPercentSymbol);
   private final StackPane progressPane = new StackPane(this.progressIcon, this.progressTextBox);
   private final ImageView imageView = new ImageView();
   private final StackPane imagePane = new StackPane(this.imageView);
   private final ObjectProperty<Integer> percentProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<ComponentUpdateStatusTileBase.State> stateProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<BdIcon> iconProperty = new SimpleObjectProperty<>();

   public ComponentUpdateStatusTile() {
      this.getStyleClass().add("bd-component-update-status-tile");
      this.setMinWidth(Double.NEGATIVE_INFINITY);
      this.setMaxWidth(Double.NEGATIVE_INFINITY);
      this.setMaxHeight(Double.NEGATIVE_INFINITY);
      this.baseBehavior = new ControlBaseBehavior(this);
      this.configureImageArea();
      this.getChildren().add(this.imagePane);
      this.configureProgressArea();
      this.getChildren().add(this.progressPane);
      this.manageState();
   }

   void configureImageArea() {
      this.imagePane.getStyleClass().add("bd-component-update-status-tile-image-pane");
      this.imagePane.setMaxHeight(Double.NEGATIVE_INFINITY);
      this.imageView.getStyleClass().add("bd-component-update-status-tile-image-view");
      this.imageView.setPreserveRatio(true);
      this.imageView.fitWidthProperty().bind(this.imagePane.prefWidthProperty());
      this.imageView.fitHeightProperty().bind(this.imagePane.prefHeightProperty());
   }

   void configureProgressArea() {
      this.progressPane.getStyleClass().add("bd-component-update-status-tile-progress-pane");
      this.progressTextBox
         .visibleProperty()
         .bind(
            this.progressIcon
               .visibleProperty()
               .not()
               .and(this.percentProperty.isNotNull())
               .and(this.stateProperty.isNotEqualTo(ComponentUpdateStatusTileBase.State.PASSIVE))
         );
      this.progressTextBox.getStyleClass().add("bd-component-update-status-tile-progress-text-box");
      this.progressTextBox.setAlignment(Pos.BOTTOM_LEFT);
      this.progressTextBox.setMaxWidth(Double.NEGATIVE_INFINITY);
      this.progressTextBox.setMaxHeight(Double.NEGATIVE_INFINITY);
      this.progressTextPercentSymbolLeft.getStyleClass().add("bd-component-update-status-tile-progress-text-percent-symbol");
      this.progressTextPercentSymbolLeft.setBoundsType(TextBoundsType.LOGICAL_VERTICAL_CENTER);
      this.progressTextPercentSymbolLeft.setVisible(false);
      this.progressTextNumber.getStyleClass().add("bd-component-update-status-tile-progress-text-number");
      this.progressTextNumber.setBoundsType(TextBoundsType.LOGICAL_VERTICAL_CENTER);
      this.progressTextNumber
         .textProperty()
         .bind(Bindings.createStringBinding(() -> this.percentProperty.get() != null ? this.percentProperty.get().toString() : "", this.percentProperty));
      this.progressTextPercentSymbol.getStyleClass().add("bd-component-update-status-tile-progress-text-percent-symbol");
      this.progressTextPercentSymbol.setBoundsType(TextBoundsType.LOGICAL_VERTICAL_CENTER);
      this.progressIcon.getStyleClass().add("bd-component-update-status-tile-progress-icon");
      ListenerHandle.createReadableFor(this.iconProperty, this.progressIcon::setIcon).subscribe();
      this.progressIcon.visibleProperty().bind(this.iconProperty.isNotNull());
   }

   void manageState() {
      BdStyling.propagateFromEnum(this, this.stateProperty);
      this.stateProperty.set(ComponentUpdateStatusTileBase.State.PASSIVE);
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseBehavior;
   }

   @Override
   public ObjectProperty<ComponentUpdateStatusTileBase.State> stateProperty() {
      return this.stateProperty;
   }

   @Override
   public ObjectProperty<Integer> percentProperty() {
      return this.percentProperty;
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.iconProperty;
   }

   @Override
   public ObjectProperty<Image> imageProperty() {
      return this.imageView.imageProperty();
   }

   @Override
   public void setBackgroundType(BdBackgroundType backgroundType) {
      this.backgroundTypeProperty().set(backgroundType);
   }

   @Override
   public BdBackgroundType getBackgroundType() {
      return this.backgroundTypeProperty().get();
   }
}
