package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.view;

import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIconView;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.base.ui.util.BdStyling;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails.ReleaseNoteView;
import com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails.ReleaseNoteViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.properties.ToolUpdateManagerText;
import com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager.viewmodel.ToolUpdateManagerViewModel;
import java.util.Objects;
import javafx.beans.value.ChangeListener;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javax.inject.Inject;

public class ToolUpdateManagerView extends BdView<ToolUpdateManagerViewModel> {
   public static final String TOOL_UPDATE_MANAGER_VIEW = "toolUpdateManagerView";
   public static final String BTN_UPDATE = "btnUpdate";
   public static final String BTN_TOOLBAR_CLOSE = "btnToolbarClose";
   public static final String BTN_HIDE = "btnHide";
   public static final String TXT_DESCRIPTION = "txtDescription";
   public static final String ICO_DESCRIPTION = "icoDescription";
   public static final String PRG_CIRCLE = "prgCircle";
   public static final String TXT_DESCRIPTION_HEADER = "txtDescriptionHeader";
   public static final String LNK_NEXT_INFO = "lnkNextInfo";
   public static final String TXT_INSTALLED_DETAIL_TITLE = "txtInstalledDetailTitle";
   @Inject
   private LanguageWrapper language;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private BdFluentViewLoader loader;
   @FXML
   private BdText txtHeader;
   @FXML
   private BdButton btnToolbarClose;
   @FXML
   protected VBox contentLeftSide;
   @FXML
   protected VBox description;
   @FXML
   protected ImageView imgToolIcon;
   @FXML
   protected BdLabel txtDescriptionHeader;
   @FXML
   protected BdIconView icoDescription;
   @FXML
   protected BdLabel txtDescription;
   @FXML
   protected BdProgressCircle prgCircle;
   @FXML
   protected VBox subDescription;
   @FXML
   protected HBox subDescriptionMainCallout;
   @FXML
   protected BdIconView icoSubDescriptionMainCallout;
   @FXML
   protected BdLabel txtSubDescriptionMainCallout;
   @FXML
   protected HBox subDescriptionSubCallout;
   @FXML
   protected BdIconView icoSubDescriptionSubCallout;
   @FXML
   protected BdLabel txtSubDescriptionSubCallout;
   @FXML
   protected BdButton btnUpdate;
   @FXML
   protected BdButton btnHide;
   @FXML
   protected VBox contentRightSide;
   @FXML
   private BdLabel txtDetailTitle;
   @FXML
   private VBox installedInfo;
   @FXML
   private BdLabel txtInstalledDetailTitle;
   @FXML
   private BdLabel txtInstalledDetailValue;
   @FXML
   private VBox updateInfo;
   @FXML
   private BdLabel txtUpdateDetailTitle;
   @FXML
   private BdLabel txtUpdateDetailValue;
   @FXML
   private BdLabel txtUpdateDetail;
   @FXML
   private VBox updateDetailContent;
   @FXML
   private BdLink lnkNextInfo;

   @Override
   protected void doInitialize() {
      ToolUpdateManagerText textProperties = this.propertiesFactory.createTextProperties(ToolUpdateManagerText.class);
      this.initLeftSide();
      this.initTexts(textProperties);
      this.initDetailContent(textProperties);
      this.initButtons();
      this.setInfoLinkAction();
   }

   private void initLeftSide() {
      this.imgToolIcon.visibleProperty().bind(this.txtDescriptionHeader.visibleProperty());
      this.imgToolIcon.managedProperty().bind(this.txtDescriptionHeader.managedProperty());
      this.viewModel.getDescriptionHeader().assign(this.txtDescriptionHeader);
      this.viewModel.getDescriptionIcon().assign(this.icoDescription);
      this.viewModel.getDescriptionText().assign(this.txtDescription);
      this.viewModel.getProgress().assign(this.prgCircle);
      this.viewModel.getSubDescriptionMainCalloutIcon().assign(this.icoSubDescriptionMainCallout);
      this.viewModel.getSubDescriptionMainCalloutText().assign(this.txtSubDescriptionMainCallout);
      this.viewModel.getSubDescriptionSubCalloutIcon().assign(this.icoSubDescriptionSubCallout);
      this.viewModel.getSubDescriptionSubCalloutText().assign(this.txtSubDescriptionSubCallout);
      this.viewModel.getBtnUpdate().assign(this.btnUpdate);
      this.viewModel.getBtnHide().assign(this.btnHide);
      BdStyling.propagateFromEnum(this.contentLeftSide, this.viewModel.stateProperty());
   }

   private void initTexts(ToolUpdateManagerText textProperties) {
      this.txtHeader.textProperty().bind(textProperties.popupHeader());
      this.lnkNextInfo.textProperty().bind(textProperties.nextInfoLink());
   }

   private void initDetailContent(ToolUpdateManagerText textProperties) {
      this.txtDetailTitle.textProperty().bind(textProperties.formattedDetailsUpdateTitle());
      this.installedInfo.visibleProperty().bind(this.viewModel.installedVersionProperty().isNotEmpty());
      this.installedInfo.managedProperty().bind(this.installedInfo.visibleProperty());
      this.txtInstalledDetailTitle.textProperty().bind(textProperties.detailsInstalledTitle());
      this.txtInstalledDetailValue.textProperty().bind(this.viewModel.installedVersionProperty());
      this.updateInfo.visibleProperty().bind(this.viewModel.updateVersionProperty().isNotEmpty());
      this.updateInfo.managedProperty().bind(this.updateInfo.visibleProperty());
      this.txtUpdateDetailTitle.textProperty().bind(textProperties.detailsUpdateTitle());
      this.txtUpdateDetailValue.textProperty().bind(this.viewModel.updateVersionProperty());
      ChangeListener<ReleaseNoteViewModel> changeListener = (observable, oldValue, newValue) -> {
         if (Objects.nonNull(newValue)) {
            this.updateDetailContent.getChildren().clear();
            this.updateDetailContent.getChildren().add(this.loader.load(ReleaseNoteView.class, newValue).getView());
         }
      };
      this.viewModel.updateContentProperty().addListener(changeListener);
      changeListener.changed(null, null, this.viewModel.updateContentProperty().getValue());
   }

   private void initButtons() {
      this.btnToolbarClose.setOnAction(event -> this.viewModel.closePopup());
   }

   private void setInfoLinkAction() {
      this.lnkNextInfo.setOnAction(event -> this.viewModel.openReleaseNotesInDealerPortal());
   }
}
