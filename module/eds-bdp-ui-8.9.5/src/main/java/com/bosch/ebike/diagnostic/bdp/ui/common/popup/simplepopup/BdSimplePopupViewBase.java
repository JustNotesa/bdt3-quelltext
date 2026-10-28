package com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdJavaView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.container.buttonbox.BdButtonBox;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javafx.animation.Interpolator;
import javafx.animation.RotateTransition;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.css.PseudoClass;
import javafx.geometry.Pos;
import javafx.scene.CacheHint;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public abstract class BdSimplePopupViewBase<T extends BdSimplePopupViewModelBase> extends BdJavaView<T> {
   public static final PseudoClass AGREEMENT_REQUESTED = PseudoClass.getPseudoClass("agreementRequested");
   public static final PseudoClass AGREED = PseudoClass.getPseudoClass("agreed");
   public static final String POPUP_STYLE_CLASS = "bd-simple-popup";
   public static final String POPUP_SECTIONS_STYLE_CLASS = "popup-sections";
   public static final String POPUP_ICONS_STYLE_CLASS = "popup-icons";
   public static final String POPUP_ICON_STYLE_CLASS = "popup-icon";
   public static final String POPUP_BUTTON_STYLE_CLASS = "popup-button";
   public static final String POPUP_TITLE_TEXT_STYLE_CLASS = "popup-title-text";
   public static final String POPUP_DESCRIPTION_TEXT_STYLE_CLASS = "popup-description-text";
   public static final String POPUP_NORMAL_TEXT_STYLE_CLASS = "popup-normal-text";
   public static final String POPUP_NORMAL_TEXT_ICON_STYLE_CLASS = "popup-normal-text-icon";
   public static final String POPUP_SUBDESCRIPTION_TEXT_STYLE_CLASS = "popup-subdescription-text";
   public static final String POPUP_CONTENT_PANE_STYLE_CLASS = "popup-content-pane";
   public static final String POPUP_AGREEMENT_CHECKBOX_STYLE_CLASS = "popup-agreement-checkbox";
   public static final String POPUP_BUTTONS_STYLE_CLASS = "popup-button-box";
   public static final String POPUP_CLOSE_BUTTON_STYLE_CLASS = "popup-close-button";
   public static final String LST_SECTIONS = "lstSections";
   public static final String PAN_ICONS = "panIcons";
   public static final String TXT_TITLE = "txtTitle";
   public static final String TXT_DESCRIPTION = "txtDescription";
   public static final String TXT_SUBDESCRIPTION = "txtSubDescription";
   public static final String PAN_CONTENT = "panContent";
   public static final String CHB_AGREEMENT = "chbAgreement";
   public static final String PAN_BUTTONS = "panButtons";
   public static final String BTN_CLOSE = "btnClose";
   public static final String BTN_OK = "btnOk";
   public static final String BTN_CANCEL = "btnCancel";
   public static final String BTN_YES = "btnYes";
   public static final String BTN_NO = "btnNo";
   public static final String FONT_WEIGHT_LIGHT = "bd-font-weight--light";
   private final Map<BdButtonProperty, BdButton> buttonMap = new HashMap<>();
   private final VBox lstSections = new VBox();
   private final HBox panIcons = new HBox();
   private final BdLabel lblTitle = new BdLabel();
   private final BdLabel lblDescription = new BdLabel();
   private final BdLabel lblSubDescription = new BdLabel();
   private final BdStackPane panContent = new BdStackPane();
   private final BdCheckbox chbAgreement = new BdCheckbox();
   private final BdButtonBox panButtons = new BdButtonBox();
   private final BdButton btnClose = new BdButton();
   private final ObjectProperty<Region> contentRegionProperty = new SimpleObjectProperty<>();

   public static String popupIconId(int idx) {
      return "panPopupIcon_" + idx;
   }

   public static String popupButtonId(int idx) {
      return "btnPopup_" + idx;
   }

   public final ObjectProperty<Region> contentRegionProperty() {
      return this.contentRegionProperty;
   }

   private void setupIconsSection(
      HBox iconBox,
      ObservableList<BdIcon> headingIcons,
      ReadOnlyObjectProperty<BdColor> iconColorProperty,
      ObservableList<BdSimplePopupImageProperty> headingImages
   ) {
      iconBox.setId("panIcons");
      iconBox.getStyleClass().add("popup-icons");
      ObservableList<Node> iconNodes = iconBox.getChildren();
      iconBox.setVisible(false);
      iconBox.managedProperty().bind(iconBox.visibleProperty());
      Consumer<BdIcon> addHeadingIcon = headingIcon -> {
         BdIconView icoHeading = new BdIconView();
         icoHeading.setId(popupIconId(iconNodes.size()));
         icoHeading.getStyleClass().add("popup-icon");
         ReadableChangeListenerHandle<BdColor> colorListener = ListenerHandle.<BdColor>createReadableFor(
               iconColorProperty, iconColor -> icoHeading.setFill(iconColor != null ? iconColor.get() : BdColor.BLACK.get())
            )
            .readAndSubscribe();
         icoHeading.setIcon(headingIcon);
         iconBox.setVisible(true);
         iconBox.getChildren().add(icoHeading);
         BdListenerUtils.onceObjectRemoved(headingIcons, headingIcon, () -> {
            iconBox.getChildren().remove(icoHeading);
            colorListener.unsubscribe();
            iconBox.setVisible(!iconNodes.isEmpty());
         });
      };
      ListenerHandle.createReadableFor(headingIcons, addHeadingIcon, null).readAndSubscribe();
      Consumer<BdSimplePopupImageProperty> addHeadingImage = image -> {
         ImageView imgHeading = new ImageView(image.getImage());
         imgHeading.setPreserveRatio(image.isPreserveRatio());
         if (image.getFitWidth() != 0.0) {
            imgHeading.setFitWidth(image.getFitWidth());
         }

         imgHeading.setId(popupIconId(iconNodes.size()));
         iconBox.setVisible(true);
         iconBox.getChildren().add(imgHeading);
         BdListenerUtils.onceObjectRemoved(headingImages, image, () -> {
            iconBox.getChildren().remove(imgHeading);
            iconBox.setVisible(!iconNodes.isEmpty());
         });
      };
      ListenerHandle.createReadableFor(headingImages, addHeadingImage, null).readAndSubscribe();
      iconBox.setMaxWidth(Double.NEGATIVE_INFINITY);
      ListenerHandle.<Node>createReadableFor(iconBox.getChildren(), addedChild -> {
         addedChild.setCache(true);
         RotateTransition rotateTransition = new RotateTransition(Duration.seconds(1.5), addedChild);
         rotateTransition.setFromAngle(0.0);
         rotateTransition.setToAngle(360.0);
         rotateTransition.setCycleCount(-1);
         rotateTransition.setInterpolator(Interpolator.LINEAR);
         ReadableChangeListenerHandle<Boolean> listener = ListenerHandle.<Boolean>createReadableFor(this.viewModel.rotateIcons(), rotate -> {
            if (Boolean.TRUE.equals(rotate)) {
               addedChild.setCacheHint(CacheHint.ROTATE);
               rotateTransition.play();
            } else {
               addedChild.setCacheHint(CacheHint.DEFAULT);
               rotateTransition.setToAngle(0.0);
               rotateTransition.stop();
            }
         }).readAndSubscribe();
         BdListenerUtils.onceObjectRemoved(iconBox.getChildren(), addedChild, listener::unsubscribe);
      }, removedChild -> {}).readAndSubscribe();
   }

   private void setupTitelSection(BdLabel lblTitle, ReadOnlyStringProperty titleTextProperty) {
      lblTitle.setId("txtTitle");
      lblTitle.getStyleClass().addAll("popup-title-text", "bd-font-weight--light");
      lblTitle.managedProperty().bind(lblTitle.visibleProperty());
      ListenerHandle.<String>createReadableFor(titleTextProperty, text -> {
         lblTitle.setText(text);
         lblTitle.setVisible(text != null && !text.isBlank());
      }).readAndSubscribe();
   }

   private void setupDescriptionSection(BdLabel lblDescription, ReadOnlyStringProperty descriptionTextProperty) {
      lblDescription.setId("txtDescription");
      lblDescription.getStyleClass().addAll("popup-description-text", "bd-font-weight--light");
      lblDescription.managedProperty().bind(lblDescription.visibleProperty());
      ListenerHandle.<String>createReadableFor(descriptionTextProperty, text -> {
         lblDescription.setText(text);
         lblDescription.setVisible(text != null && !text.isBlank());
      }).readAndSubscribe();
   }

   private void setupSubDescriptionSection(BdLabel lblSubDescription, ReadOnlyStringProperty subDescriptionTextProperty) {
      lblSubDescription.setId("txtSubDescription");
      lblSubDescription.getStyleClass().addAll("popup-subdescription-text", "bd-font-weight--light");
      lblSubDescription.managedProperty().bind(lblSubDescription.visibleProperty());
      ListenerHandle.<String>createReadableFor(subDescriptionTextProperty, text -> {
         lblSubDescription.setText(text);
         lblSubDescription.setVisible(text != null && !text.isBlank());
      }).readAndSubscribe();
   }

   private void setupContentSection(BdStackPane panContent, ReadOnlyObjectProperty<Region> contentRegionProperty) {
      panContent.setId("panContent");
      panContent.getStyleClass().addAll("popup-content-pane");
      panContent.managedProperty().bind(panContent.visibleProperty());
      ListenerHandle.<Region>createReadableFor(contentRegionProperty, region -> {
         panContent.getChildren().clear();
         if (region != null) {
            panContent.getChildren().add(region);
         }

         panContent.setVisible(!panContent.getChildren().isEmpty());
      }).readAndSubscribe();
   }

   private void setupAgreementSection(
      BdCheckbox chbAgreement, ReadOnlyStringProperty agreementTextProperty, ReadOnlyBooleanProperty agreementRequestedProperty, BooleanProperty agreedProperty
   ) {
      chbAgreement.setId("chbAgreement");
      chbAgreement.getStyleClass().add("popup-agreement-checkbox");
      chbAgreement.visibleProperty().bind(agreementRequestedProperty);
      chbAgreement.managedProperty().bind(chbAgreement.visibleProperty());
      chbAgreement.labelTextProperty().bind(agreementTextProperty);
      chbAgreement.selectedProperty().bindBidirectional(agreedProperty);
      ListenerHandle.<Boolean>createReadableFor(agreedProperty, agreed -> chbAgreement.pseudoClassStateChanged(AGREED, agreed)).readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            agreementRequestedProperty, agreementRequested -> chbAgreement.pseudoClassStateChanged(AGREEMENT_REQUESTED, agreementRequested)
         )
         .readAndSubscribe();
      chbAgreement.setMaxWidth(-1.0);
   }

   private void setupButtonSection(BdButtonBox panButtons, ObservableList<BdButtonProperty> buttons) {
      panButtons.setId("panButtons");
      panButtons.getStyleClass().add("popup-button-box");
      panButtons.managedProperty().bind(panButtons.visibleProperty());
      panButtons.setVisible(false);
      Consumer<BdButtonProperty> addButton = buttonProperty -> {
         BdButton button = new BdButton();
         button.setId(popupButtonId(panButtons.getChildren().size()));
         button.getStyleClass().add("popup-button");
         button.focusTraversableProperty().setValue(true);
         buttonProperty.assign(button);
         panButtons.setVisible(true);
         panButtons.getChildren().add(button);
         this.buttonMap.put(buttonProperty, button);
         BdListenerUtils.onceObjectRemoved(buttons, buttonProperty, () -> {
            buttonProperty.unassign(button);
            panButtons.getChildren().remove(button);
            panButtons.setVisible(!panButtons.getChildren().isEmpty());
            this.buttonMap.remove(buttonProperty);
         });
      };
      ListenerHandle.createReadableFor(buttons, addButton, null).readAndSubscribe();
   }

   private void setupCloseButton(BdButton btnClose, ReadOnlyObjectProperty<Runnable> closeActionProperty) {
      btnClose.setId("btnClose");
      btnClose.getStyleClass().add("popup-close-button");
      btnClose.managedProperty().bind(btnClose.visibleProperty());
      ListenerHandle.<Runnable>createReadableFor(closeActionProperty, action -> {
         btnClose.setOnAction(action != null ? e -> action.run() : null);
         btnClose.setVisible(action != null);
      }).readAndSubscribe();
   }

   @Override
   protected final void doInitialize() {
      this.getStyleClass().add("bd-simple-popup");
      this.idProperty().bindBidirectional(this.viewModel.idProperty());
      this.lstSections.setId("lstSections");
      this.lstSections.getStyleClass().add("popup-sections");
      this.lstSections.setFillWidth(true);
      this.getChildren().add(this.lstSections);
      this.setupIconsSection(this.panIcons, this.viewModel.getIcons(), this.viewModel.iconColorProperty(), this.viewModel.getImages());
      this.lstSections.getChildren().add(this.panIcons);
      this.setupTitelSection(this.lblTitle, this.viewModel.titleTextProperty());
      this.lstSections.getChildren().add(this.lblTitle);
      this.setupDescriptionSection(this.lblDescription, this.viewModel.descriptionTextProperty());
      this.lstSections.getChildren().add(this.lblDescription);
      this.setupContentSection(this.panContent, this.contentRegionProperty);
      this.lstSections.getChildren().add(this.panContent);
      this.setupSubDescriptionSection(this.lblSubDescription, this.viewModel.subDescriptionTextProperty());
      this.lstSections.getChildren().add(this.lblSubDescription);
      this.setupAgreementSection(
         this.chbAgreement, this.viewModel.agreementTextProperty(), this.viewModel.agreementRequestedProperty(), this.viewModel.agreedProperty()
      );
      this.lstSections.getChildren().add(this.chbAgreement);
      this.setupButtonSection(this.panButtons, this.viewModel.getButtons());
      this.lstSections.getChildren().add(this.panButtons);
      this.setupCloseButton(this.btnClose, this.viewModel.closeActionProperty());
      setAlignment(this.btnClose, Pos.TOP_RIGHT);
      this.getChildren().add(this.btnClose);
      this.extend();
   }

   protected abstract void extend();

   public Map<BdButtonProperty, BdButton> getButtonMap() {
      return this.buttonMap;
   }
}
