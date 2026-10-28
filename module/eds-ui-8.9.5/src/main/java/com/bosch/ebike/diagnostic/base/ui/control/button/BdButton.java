package com.bosch.ebike.diagnostic.base.ui.control.button;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlBase;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlDeactivation;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlGoogleAnalyticsEventDispatcher;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlGoogleAnalyticsEventDispatcherFactory;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlInfo;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBaseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlCollapseBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlDeactivationBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlInfoBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlLabelBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.behavior.ControlTooltipBehavior;
import com.bosch.ebike.diagnostic.base.ui.control.base.impl.ControlTooltipImpl;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.ComputedSizeProperties;
import com.bosch.ebike.diagnostic.base.ui.property.sizeproperties.HasComputedSizePropertiesImpl;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.util.OnActionProperty;
import java.util.List;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.css.CssMetaData;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableObjectProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdButton extends StackPane implements BdButtonBase, ControlTooltipImpl, HasComputedSizePropertiesImpl {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdButton.class);
   static final double MIN_HEIGHT = 48.0;
   private static final StyleablePropertyFactory<BdButton> propertyFactory = new StyleablePropertyFactory<>(StackPane.getClassCssMetaData());
   private final ControlBaseBehavior baseData;
   private final ControlTooltipBehavior tooltipData;
   private final ControlInfoBehavior infoData;
   private final ControlLabelBehavior labelData;
   private final ControlCollapseBehavior collapseData;
   private final ControlDeactivationBehavior deactivationData;
   private static final CssMetaData<BdButton, BdButtonBase.ButtonType> typeCssMetaData = propertyFactory.createEnumCssMetaData(
      BdButtonBase.ButtonType.class, "-bd-button-type", s -> s.typeProperty
   );
   protected final StyleableObjectProperty<BdButtonBase.ButtonType> typeProperty = new SimpleStyleableObjectProperty<>(
      typeCssMetaData, this, "typeProperty", BdButtonBase.ButtonType.PRIMARY
   );
   private static final ControlGoogleAnalyticsEventDispatcher controlGoogleAnalyticsEventDispatcher = ControlGoogleAnalyticsEventDispatcherFactory.getControlGoogleAnalyticsEventDispatcherInstance();
   private ObjectProperty<EventHandler<ActionEvent>> _onActionProperty;
   protected final BdStackPane disableNode = new BdStackPane();
   protected final BdIconView iconLeft = new BdIconView();
   protected final ObjectProperty<Node> graphicProperty = new SimpleObjectProperty<>();
   protected final BdLabel label = new BdLabel();
   protected final BdIconView iconRight = new BdIconView();
   protected BooleanExpression labelVisibility;
   protected final ComputedSizeProperties computedSizeProperties;

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   @Override
   public ControlBase getBaseImpl() {
      return this.baseData;
   }

   @Override
   public ControlTooltip getTooltipImpl() {
      return this.tooltipData;
   }

   @Override
   public ControlInfo getInfoImpl() {
      return this.infoData;
   }

   @Override
   public ControlLabel getLabelImpl() {
      return this.labelData;
   }

   @Override
   public ControlCollapse getCollapseImpl() {
      return this.collapseData;
   }

   @Override
   public ControlDeactivation getDeactivationImpl() {
      return this.deactivationData;
   }

   @Override
   public final ObjectProperty<BdButtonBase.ButtonType> typeProperty() {
      return this.typeProperty;
   }

   @Override
   public void setType(BdButtonBase.ButtonType type) {
      this.typeProperty().set(type);
   }

   @Override
   public BdButtonBase.ButtonType getType() {
      return this.typeProperty().get();
   }

   @Override
   public final ObjectProperty<EventHandler<ActionEvent>> onActionProperty() {
      if (null == this._onActionProperty) {
         this._onActionProperty = new OnActionProperty(this);
         ListenerHandle.<EventHandler<ActionEvent>>createReadableFor(this._onActionProperty, onAction -> this.setFocusTraversable(onAction != null))
            .subscribe();
      }

      return this._onActionProperty;
   }

   @Override
   public void setOnAction(EventHandler<ActionEvent> value) {
      this.onActionProperty().set(value);
   }

   @Override
   public EventHandler<ActionEvent> getOnAction() {
      return this.onActionProperty().get();
   }

   public void fire() {
      if (!this.isDeactivated()) {
         LOGGER.info("Triggered '{}' button (ID '{}')", this.getLabelText(), this.getId());
         this.fireEvent(new ActionEvent());
         if (controlGoogleAnalyticsEventDispatcher != null) {
         }
      }
   }

   @Override
   public ObjectProperty<BdIcon> iconProperty() {
      return this.iconLeft.iconProperty();
   }

   @Override
   public void setIcon(BdIcon icon) {
      this.iconProperty().set(icon);
   }

   @Override
   public BdIcon getIcon() {
      return this.iconProperty().get();
   }

   @Override
   public ObjectProperty<BdIcon> iconRightProperty() {
      return this.iconRight.iconProperty();
   }

   @Override
   public void setIconRight(BdIcon icon) {
      this.iconRightProperty().set(icon);
   }

   @Override
   public BdIcon getIconRight() {
      return this.iconRightProperty().get();
   }

   @Override
   public ObjectProperty<Node> graphicProperty() {
      return this.graphicProperty;
   }

   @Override
   public void setGraphic(Node graphic) {
      this.graphicProperty.set(graphic);
   }

   @Override
   public Node getGraphic() {
      return this.graphicProperty().get();
   }

   @Override
   public BooleanProperty preferNoEllipsisProperty() {
      return this.label.preferNoEllipsisProperty();
   }

   @Override
   public void setPreferNoEllipsis(boolean value) {
      this.label.setPreferNoEllipsis(value);
   }

   @Override
   public boolean getPreferNoEllipsis() {
      return this.label.getPreferNoEllipsis();
   }

   @Override
   public IntegerProperty maxLinesProperty() {
      return this.label.maxLinesProperty();
   }

   @Override
   public void setMaxLines(int maxLines) {
      this.label.setMaxLines(maxLines);
   }

   @Override
   public int getMaxLines() {
      return this.label.getMaxLines();
   }

   public BdButton() {
      this.getStyleClass().add("bd-button");
      this.setMaxWidth(Double.NEGATIVE_INFINITY);
      this.setAlignment(Pos.CENTER);
      ListenerHandle.<BdButtonBase.ButtonType>createFor(this.typeProperty, (prev, curr) -> {
         this.getStyleClass().remove(prev.getStyleClass());
         this.getStyleClass().add(curr.getStyleClass());
      }).subscribe();
      this.setFocusTraversable(false);
      this.addEventHandler(MouseEvent.MOUSE_CLICKED, mouseEvent -> this.fire());
      this.addEventHandler(KeyEvent.KEY_PRESSED, keyEvent -> {
         if (keyEvent.getCode() == KeyCode.ENTER) {
            this.fire();
         }
      });
      this.baseData = new ControlBaseBehavior(this);
      this.tooltipData = new ControlTooltipBehavior(this);
      this.infoData = new ControlInfoBehavior(this);
      this.labelData = new ControlLabelBehavior(this);
      this.collapseData = new ControlCollapseBehavior(this) {
         @Override
         protected boolean allowCollapseChangedRequest(boolean collapse) {
            return BdButton.this.iconLeft.isVisible();
         }
      };
      ListenerHandle.<Boolean>createReadableFor(this.iconLeft.visibleProperty(), () -> this.collapseData.onCollapseChanged(this.collapseData.getCollapse()))
         .subscribe();
      this.deactivationData = new ControlDeactivationBehavior(this, this.disableNode);
      ControlBehavior.installSingleStateTooltipBehavior(this, this.tooltipData);
      this.iconLeft.getStyleClass().add("icon-left");
      this.iconLeft.setId("icoLeft");
      this.iconLeft.visibleProperty().bind(this.iconLeft.iconProperty().isNotNull());
      this.iconLeft.managedProperty().bind(this.iconLeft.visibleProperty());
      this.iconRight.getStyleClass().add("icon-right");
      this.iconRight.setId("icoRight");
      this.iconRight.visibleProperty().bind(this.collapsedProperty().not().and(this.iconRight.iconProperty().isNotNull()));
      this.iconRight.managedProperty().bind(this.iconRight.visibleProperty());
      this.label.setMaxLines(2);
      this.label.textProperty().bind(ControlBehavior.createLabelTextBinding(this));
      this.label.visibleProperty().bind(ControlBehavior.createLabelVisibilityBinding(this));
      this.label.managedProperty().bind(this.label.visibleProperty());
      HBox iconLabelBox = new HBox(this.iconLeft, this.label, this.iconRight);
      iconLabelBox.getStyleClass().add("iconLabelBox");
      iconLabelBox.setMaxWidth(Double.NEGATIVE_INFINITY);
      iconLabelBox.setMaxHeight(Double.NEGATIVE_INFINITY);
      ListenerHandle.<Node>createFor(this.graphicProperty, (obs, prevGraphic, currGraphic) -> {
         if (prevGraphic != null) {
            iconLabelBox.getChildren().remove(prevGraphic);
         }

         if (currGraphic != null) {
            iconLabelBox.getChildren().add(1, currGraphic);
         }
      }).subscribe();
      this.disableNode.getChildren().add(iconLabelBox);
      this.disableNode.setId("disableWrapper");
      this.disableNode.alignmentProperty().bind(this.alignmentProperty());
      this.disableNode.maxWidthProperty().bind(this.maxWidthProperty());
      this.getChildren().add(this.disableNode);
      this.computedSizeProperties = new ComputedSizeProperties(
         this,
         x$0 -> this.computeMinWidth(x$0),
         this::computeMinHeight,
         x$0 -> this.computePrefWidth(x$0),
         this::computePrefHeight,
         x$0 -> this.computeMaxWidth(x$0),
         this::computeMaxHeight
      );
   }

   @Override
   public Orientation getContentBias() {
      return Orientation.HORIZONTAL;
   }

   @Override
   protected double computeMinHeight(double forWidth) {
      return 48.0;
   }

   @Override
   protected double computePrefHeight(double forWidth) {
      return this.computeMinHeight(forWidth);
   }

   @Override
   protected double computeMaxHeight(double forWidth) {
      return this.getPrefHeight();
   }

   @Override
   public ComputedSizeProperties getComputedSizeProperties() {
      return this.computedSizeProperties;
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
