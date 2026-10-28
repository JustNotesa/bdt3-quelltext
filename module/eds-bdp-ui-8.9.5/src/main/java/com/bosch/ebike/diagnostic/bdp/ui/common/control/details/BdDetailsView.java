package com.bosch.ebike.diagnostic.bdp.ui.common.control.details;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdTooltip;
import com.bosch.ebike.diagnostic.base.ui.control.container.BdFlowPane;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.google.common.base.Strings;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableStringValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.css.CssMetaData;
import javafx.css.PseudoClass;
import javafx.css.SimpleStyleableBooleanProperty;
import javafx.css.SimpleStyleableObjectProperty;
import javafx.css.Styleable;
import javafx.css.StyleableBooleanProperty;
import javafx.css.StyleablePropertyFactory;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdDetailsView extends BdFlowPane {
   protected static final Logger LOGGER = LoggerFactory.getLogger(BdDetailsView.class);
   private static final StyleablePropertyFactory<BdDetailsView> propertyFactory = new StyleablePropertyFactory<>(BdFlowPane.getClassCssMetaData());
   private static final CssMetaData<BdDetailsView, Boolean> typeCssMetaData = propertyFactory.createBooleanCssMetaData(
      "-bd-tooltips-always-managed", s -> s.tooltipsAlwaysManaged
   );
   protected final SimpleStyleableObjectProperty<Boolean> tooltipsAlwaysManaged = new SimpleStyleableObjectProperty<>(
      typeCssMetaData, this, "tooltipsAlwaysManaged", true
   );
   protected static final boolean DEFAULT_SHOW_SEPARATOR = Boolean.FALSE;
   private static final CssMetaData<BdDetailsView, Boolean> showSeparatorCssMetaData = propertyFactory.createBooleanCssMetaData(
      "-bd-show-separator", s -> s.showSeparatorProperty
   );
   private final StyleableBooleanProperty showSeparatorProperty = new SimpleStyleableBooleanProperty(
      showSeparatorCssMetaData, this, "showSeparatorProperty", DEFAULT_SHOW_SEPARATOR
   );
   private final ObjectProperty<ObservableList<BdDetailsView.DetailBundle>> detailBundlesProperty = new SimpleObjectProperty<>();
   private final ObservableList<BdDetailsView.DetailBundleUI> detailBundlesUI = FXCollections.observableArrayList();

   public static List<CssMetaData<? extends Styleable, ?>> getClassCssMetaData() {
      return propertyFactory.getCssMetaData();
   }

   @Override
   public List<CssMetaData<? extends Styleable, ?>> getCssMetaData() {
      return getClassCssMetaData();
   }

   public final StyleableBooleanProperty showSeparatorProperty() {
      return this.showSeparatorProperty;
   }

   public final void setShowSeparator(boolean showSeparator) {
      this.showSeparatorProperty.set(showSeparator);
   }

   public final boolean getShowSeparator() {
      return this.showSeparatorProperty.get();
   }

   public ObjectProperty<ObservableList<BdDetailsView.DetailBundle>> detailBundlesProperty() {
      return this.detailBundlesProperty;
   }

   public BdDetailsView() {
      ListenerHandle.<BdDetailsView.DetailBundleUI>createReadableFor(
            this.detailBundlesUI,
            addedDetailBundleUI -> {
               if (this.showSeparatorProperty.get()) {
                  Separator separator = new Separator(Orientation.HORIZONTAL);
                  VBox vBox = new VBox(separator);
                  setBundleId(vBox, System.identityHashCode(addedDetailBundleUI.detailBundle));
                  this.verDetailSpacingProperty()
                     .addListener(
                        (observable, oldValue, newValue) -> VBox.setMargin(
                           separator, new Insets(0.0, 0.0, this.getVerBundleSpacing() - this.getVerDetailSpacing(), 0.0)
                        )
                     );
                  this.verBundleSpacingProperty()
                     .addListener(
                        (observable, oldValue, newValue) -> VBox.setMargin(
                           separator, new Insets(0.0, 0.0, this.getVerBundleSpacing() - this.getVerDetailSpacing(), 0.0)
                        )
                     );
                  this.getChildren().add(vBox);
               }

               this.getChildren().add(addedDetailBundleUI.getHeadingNode());
               ListenerHandle.createReadableFor(addedDetailBundleUI.getDetailNodes(), this.getChildren()::add, this.getChildren()::remove)
                  .readAndSubscribeUntilObjectRemoved(this.detailBundlesUI, addedDetailBundleUI);
            },
            removedDetailBundleUI -> {
               this.getChildren().remove(removedDetailBundleUI.getHeadingNode());
               removedDetailBundleUI.getDetailNodes().forEach(this.getChildren()::remove);
            }
         )
         .subscribe();
      ListenerHandle.<ObservableList<BdDetailsView.DetailBundle>>createReadableFor(
            this.detailBundlesProperty,
            detailBundlesList -> ListenerHandle.<BdDetailsView.DetailBundle>createReadableFor(
                  detailBundlesList,
                  addedDetailBundle -> {
                     BdDetailsView.DetailBundleUI detailBundleUI = new BdDetailsView.DetailBundleUI(
                        addedDetailBundle, Bindings.createBooleanBinding(this.tooltipsAlwaysManaged::get, this.tooltipsAlwaysManaged)
                     );
                     this.detailBundlesUI.add(detailBundleUI);
                     BdListenerUtils.onceObjectRemoved(detailBundlesList, addedDetailBundle, () -> this.detailBundlesUI.remove(detailBundleUI));
                  },
                  null
               )
               .readAndSubscribeUntilChangeOf(this.detailBundlesProperty)
         )
         .subscribe();
   }

   public static class DetailBundle {
      private final StringProperty headingProperty = new SimpleStringProperty();
      private final ObservableList<BdDetail<?>> detailsList = FXCollections.observableArrayList(new ArrayList<>());

      public StringProperty headingProperty() {
         return this.headingProperty;
      }

      public ObservableList<BdDetail<?>> getDetailList() {
         return this.detailsList;
      }

      public DetailBundle() {
      }

      public DetailBundle(BdDetail<?>... details) {
         this.detailsList.addAll(details);
      }

      public DetailBundle(String headingText, BdDetail<?>... details) {
         this.headingProperty.set(headingText);
         this.detailsList.addAll(details);
      }

      public DetailBundle(ObservableStringValue heading, BdDetail<?>... details) {
         this.headingProperty.bind(heading);
         this.detailsList.addAll(details);
      }
   }

   public static class DetailBundleUI {
      private final BdDetailsView.DetailBundle detailBundle;
      private final Node headingNode;
      private final ObservableList<Node> detailNodes;

      public Node getHeadingNode() {
         return this.headingNode;
      }

      public ObservableList<Node> getDetailNodes() {
         return this.detailNodes;
      }

      public DetailBundleUI(BdDetailsView.DetailBundle detailBundle, BooleanBinding tooltipsAlwaysManaged) {
         this.detailBundle = detailBundle;
         int detailBundleHash = System.identityHashCode(detailBundle);
         this.headingNode = createHeadingNode(detailBundle.headingProperty, detailBundleHash);
         this.detailNodes = FXCollections.observableArrayList();
         ListenerHandle.<BdDetail<?>>createReadableFor(this.detailBundle.getDetailList(), addedDetail -> {
            HBox detailNode = createDetailNode(addedDetail, detailBundleHash, tooltipsAlwaysManaged);
            this.detailNodes.add(detailNode);
            BdListenerUtils.onceObjectRemoved(this.detailBundle.getDetailList(), addedDetail, () -> this.detailNodes.remove(detailNode));
         }, null).readAndSubscribe();
      }

      protected static BdLabel createHeadingNode(StringProperty headingProperty, int detailBundleHash) {
         BdLabel headingLabel = new BdLabel();
         BdFlowPane.setBundleId(headingLabel, detailBundleHash);
         headingLabel.setId("bd-details-view--heading-" + detailBundleHash);
         headingLabel.getStyleClass().addAll("bd-details-view--heading-text", "bd-font-weight--bold");
         headingLabel.textProperty().bind(headingProperty);
         ListenerHandle.<String>createReadableFor(headingLabel.textProperty(), text -> {
            boolean manage = null != text && !text.isBlank();
            headingLabel.managedProperty().set(manage);
            headingLabel.visibleProperty().set(manage);
         }).readAndSubscribe();
         return headingLabel;
      }

      protected static HBox createDetailNode(BdDetail<?> detail, int detailBundleHash, BooleanBinding tooltipsAlwaysManaged) {
         HBox detailBox = new HBox();
         BdFlowPane.setBundleId(detailBox, detailBundleHash);
         detailBox.setId("bd-details-view--detail-" + detailBundleHash);
         detailBox.getStyleClass().add("bd-details-view--detail");
         detailBox.managedProperty().bind(detail.managedProperty());
         detailBox.visibleProperty().bind(detail.visibleProperty());
         BdLabel keyLabel = new BdLabel();
         keyLabel.textProperty().bind(detail.keyProperty());
         keyLabel.preferNoWordSplitProperty().bind(detail.keyPreferNoWordSplitProperty());
         keyLabel.getStyleClass().add("bd-details-view--detail-key-text");
         keyLabel.setId(detail.getNodeId());
         keyLabel.setAlignment(Pos.TOP_LEFT);
         detailBox.getChildren().add(keyLabel);
         StackPane spacePane = new StackPane();
         HBox.setHgrow(spacePane, Priority.ALWAYS);
         detailBox.getChildren().add(spacePane);
         BdLabel valueLabel = new BdLabel();
         valueLabel.setTextAlignment(TextAlignment.RIGHT);
         valueLabel.preferNoWordSplitProperty().bind(detail.valuePreferNoWordSplitProperty());
         valueLabel.textProperty().bind(detail.displayValueProperty());
         valueLabel.getStyleClass().addAll("bd-details-view--detail-value-text", "bd-font-weight--bold");
         valueLabel.setId(detail.getNodeId() + "Value");
         valueLabel.preferNoEllipsisProperty().bind(detail.preferNoEllipsisProperty());
         valueLabel.setAlignment(Pos.BOTTOM_RIGHT);
         detailBox.getChildren().add(valueLabel);
         HBox hBox = new HBox();
         hBox.setAlignment(Pos.BOTTOM_RIGHT);
         hBox.setPadding(new Insets(0.0, 0.0, 2.0, 0.0));
         BdIconView iconView = new BdIconView();
         iconView.setId(detail.getNodeId() + "ToolTip");
         iconView.setIcon(BdIcon.I_CIRCLE);
         iconView.getStyleClass().add("bd-details-view--detail-tooltip-icon");
         hBox.getChildren().add(iconView);
         detailBox.getChildren().add(hBox);
         BdTooltip tooltip = new BdTooltip();
         tooltip.install(iconView);
         ListenerHandle.<String>createReadableFor(tooltip.textProperty(), text -> hBox.setVisible(!Strings.isNullOrEmpty(text))).readAndSubscribe();
         tooltip.textProperty().bind(detail.tooltipProperty());
         hBox.managedProperty().bind(hBox.visibleProperty().or(tooltipsAlwaysManaged));
         Runnable updateMaxLines = () -> {
            if (0 >= detail.getKeyMaxLines() && 0 >= detail.getValueMaxLines()) {
               if (keyLabel.computedPrefWidthProperty().get() < valueLabel.computedPrefWidthProperty().get()) {
                  detail.setKeyMaxLines(1);
                  detail.setValueMaxLines(2);
               } else {
                  detail.setKeyMaxLines(2);
                  detail.setValueMaxLines(1);
               }
            } else {
               keyLabel.setMaxLines(Math.max(1, detail.getKeyMaxLines()));
               valueLabel.setMaxLines(Math.max(1, detail.getValueMaxLines()));
            }
         };
         ListenerHandle.createReadableFor(detail.keyMaxLinesProperty(), updateMaxLines).readAndSubscribe();
         ListenerHandle.createReadableFor(detail.valueMaxLinesProperty(), updateMaxLines).readAndSubscribe();
         ListenerHandle.createReadableFor(keyLabel.computedPrefWidthProperty(), updateMaxLines).readAndSubscribe();
         ListenerHandle.createReadableFor(valueLabel.computedPrefWidthProperty(), updateMaxLines).readAndSubscribe();
         ListenerHandle.<Boolean>createReadableFor(detail.erroneousProperty(), erroneous -> {
            keyLabel.pseudoClassStateChanged(PseudoClass.getPseudoClass("ERROR"), Boolean.TRUE.equals(erroneous));
            valueLabel.pseudoClassStateChanged(PseudoClass.getPseudoClass("ERROR"), Boolean.TRUE.equals(erroneous));
         }).readAndSubscribe();
         return detailBox;
      }
   }
}
