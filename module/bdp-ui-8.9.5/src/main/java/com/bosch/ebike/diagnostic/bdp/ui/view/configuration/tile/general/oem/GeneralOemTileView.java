package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.general.oem;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Brand;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdswitch.BdSwitch;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdView;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDown;
import com.bosch.ebike.diagnostic.base.ui.control.labellist.BdLabelList;
import com.bosch.ebike.diagnostic.base.ui.control.labellist.ListItem;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.labeltextbutton.BdLabelTextButton;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinner;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.spinner.BdSpinnerProperty;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.List;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;

public class GeneralOemTileView extends BdView<GeneralOemTileViewModel> {
   public static final String GENERAL_OEM_TILE_VIEW = "generalOemTileView";
   public static final String TXT_TITLE = "txtTitle";
   public static final String DRP_BRANDNAME = "drpBrandName";
   public static final String DRP_CONTAINER = "drpContainer";
   public static final String TXT_CONFIG_NAME_LABEL = "txtConfigNameLabel";
   public static final String TXT_PRODUCTION_LOCATION_LABEL = "txtProductionLocationLabel";
   public static final String BTN_PART_NUMBER_LABEL = "btnPartNumberLabel";
   public static final String LBL_ADDED_PART_NUMBERS_FOR_CONFIG = "lblAddedPartNumbersForConfig";
   public static final String DRP_PRODUCTLINE = "drpProductLine";
   public static final String DRP_MODEL = "drpModel";
   public static final String DRP_GEARS = "drpGears";
   public static final String DRP_SPEED = "drpSpeed";
   public static final String SPN_REAR_WHEEL_CIRCUMFERENCE = "spnRearWheelCircumference";
   public static final String SW_SP_APPLICATION_RENDER_WITH_ID = "swSpApplicationRenderWithId";
   public static final String PNL_ANCHOR_CONFIG_NAME = "pnlAnchorConfigName";
   public static final String TXT_REARWHEEL_CIRCUMFERENCE = "txtRearWheelCircumferenceInvalidTooltip";
   public static final String PAN_MANDATORY_HINT = "panHint";
   @FXML
   private BdText txtTitle;
   @FXML
   private BdDropDown<Brand> drpBrandName;
   @FXML
   private BdDropDown<ConfigurationSet> drpContainer;
   @FXML
   private BdLabelText txtConfigNameLabel;
   @FXML
   private BdLabelText txtProductionLocationLabel;
   @FXML
   private BdLabelTextButton btnPartNumberLabel;
   @FXML
   private BdLabelList lblAddedPartNumbersForConfig;
   @FXML
   private BdDropDown<String> drpProductLine;
   @FXML
   private BdDropDown<BikeCategoryEnum> drpModel;
   @FXML
   private BdDropDown<String> drpGears;
   @FXML
   private BdDropDown<String> drpSpeed;
   @FXML
   private BdSpinner<Double> spnRearWheelCircumference;
   @FXML
   private BdSwitch swSpApplicationRenderWithId;
   @FXML
   private AnchorPane pnlAnchorConfigName;
   @FXML
   private VBox panHint;
   @FXML
   private BdLabel txtMandatoryFields;
   private final BdLabel txtRearWheelCircumferenceInvalidTooltip = new BdLabel("");
   private final BiMap<ListItem, ItemNumber> partNumbersMap = HashBiMap.create();

   @Override
   protected void doInitialize() {
      this.bindControls();
      this.bindTexts();
      this.initControls();
      this.bindTooltips();
      this.btnPartNumberLabel
         .setButtonAction(this.viewModel.createPartNumberLabelTextButtonAction(() -> this.btnPartNumberLabel.getTextfieldTextProperty().set("")));
   }

   private void bindTooltips() {
      BdSpinnerProperty<Double> spinnerProperty = this.viewModel.rearWheelCircumferenceProperty();
      ListenerHandle.<Boolean>createReadableFor(
            spinnerProperty.validValueProperty(),
            isValid -> spinnerProperty.setErrorContent(Boolean.TRUE.equals(isValid) ? null : this.txtRearWheelCircumferenceInvalidTooltip)
         )
         .readAndSubscribe();
   }

   private void bindControls() {
      this.viewModel.getBrandDropDownProperty().assign(this.drpBrandName);
      this.viewModel.getConfigurationSetDropDownProperty().assign(this.drpContainer);
      this.viewModel.configNameLabelTextProperty().assign(this.txtConfigNameLabel);
      this.viewModel.productionLocationLabelTextProperty().assign(this.txtProductionLocationLabel);
      this.viewModel.getItemNumberInputProperty().assign(this.btnPartNumberLabel.getLabelTextControl());
      this.btnPartNumberLabel.getTextfieldTextProperty().bindBidirectional(this.viewModel.partNumberLabelTextButtonTextfieldTextProperty());
      this.btnPartNumberLabel.disableProperty().bind(this.viewModel.partNumberLabelTextButtonDisableProperty());
      this.btnPartNumberLabel.visibleProperty().bind(this.viewModel.partNumberRegionVisibilityProperty());
      this.lblAddedPartNumbersForConfig.visibleProperty().bind(this.viewModel.partNumberRegionVisibilityProperty());
      this.bindAddPartNumberForConfigurationLists();
      this.viewModel.productLineDropDownProperty().assign(this.drpProductLine);
      this.viewModel.modelDropDownProperty().assign(this.drpModel);
      this.viewModel.gearsDropDownProperty().assign(this.drpGears);
      this.viewModel.speedDropDownProperty().assign(this.drpSpeed);
      this.viewModel.rearWheelCircumferenceProperty().assign(this.spnRearWheelCircumference);
      this.viewModel.spApplicationRenderWithIdSwitchProperty().assign(this.swSpApplicationRenderWithId);
      this.pnlAnchorConfigName.visibleProperty().bind(this.viewModel.configNameLabelTextProperty().visibleProperty());
      this.pnlAnchorConfigName.managedProperty().bind(this.viewModel.configNameLabelTextProperty().visibleProperty());
      this.viewModel.mandatoryFieldLabelProperty().assign(this.txtMandatoryFields);
      this.panHint.visibleProperty().bind(this.txtMandatoryFields.visibleProperty());
      this.panHint.managedProperty().bind(this.panHint.visibleProperty());
   }

   private void bindAddPartNumberForConfigurationLists() {
      this.synchronizePartNumberLists();
      this.registerViewModelPartNumberListChanges();
      this.registerViewPartNumberListChanges();
      this.lblAddedPartNumbersForConfig.disableProperty().bind(this.viewModel.itemNumberListDisabledProperty());
   }

   private void synchronizePartNumberLists() {
      List<ItemNumber> itemsToBeAddedToViewModelList = this.lblAddedPartNumbersForConfig.getItemList().stream().map(viewItem -> {
         ItemNumber result = new ItemNumber();
         result.setValue(viewItem.getText());
         return result;
      }).toList();
      this.viewModel.getItemNumbers().forEach(this::addPartNumberItem);
      this.viewModel.getItemNumbers().addAll(itemsToBeAddedToViewModelList);
   }

   private void addPartNumberItem(ItemNumber viewModelItem) {
      if (viewModelItem != null) {
         boolean isDuplicate = this.viewModel.getDuplicateItemNumbers().stream().anyMatch(n -> viewModelItem.getValue().equals(n.getValue()));
         this.lblAddedPartNumbersForConfig.addItem(viewModelItem.getValue(), isDuplicate);
      }
   }

   private void registerViewModelPartNumberListChanges() {
      ListChangeListener<ItemNumber> listener = change -> {
         while (change.next()) {
            change.getRemoved().forEach(this::removeFromView);
            change.getAddedSubList().forEach(this::addToView);
         }
      };
      this.viewModel.getItemNumbers().addListener(listener);
   }

   private void addToView(ItemNumber viewModelItem) {
      ItemNumber existingItemNumber = this.partNumbersMap.values().stream().filter(v -> v.getValue().equals(viewModelItem.getValue())).findAny().orElse(null);
      if (existingItemNumber == null) {
         this.addPartNumberItem(viewModelItem);
         ObservableList<ListItem> viewItemsList = this.lblAddedPartNumbersForConfig.getItemList();
         ListItem viewItem = viewItemsList.get(viewItemsList.size() - 1);
         this.partNumbersMap.put(viewItem, viewModelItem);
      } else {
         ListItem existingListItem = this.partNumbersMap.inverse().get(existingItemNumber);
         this.partNumbersMap.put(existingListItem, viewModelItem);
      }
   }

   private void removeFromView(ItemNumber viewModelItem) {
      if (this.partNumbersMap.containsValue(viewModelItem)) {
         this.lblAddedPartNumbersForConfig.getItemList().remove(this.partNumbersMap.inverse().get(viewModelItem));
         this.partNumbersMap.inverse().remove(viewModelItem);
      }
   }

   private void registerViewPartNumberListChanges() {
      ListChangeListener<ListItem> listener = change -> {
         while (change.next()) {
            change.getRemoved().forEach(this::removeFromViewModel);
         }
      };
      this.lblAddedPartNumbersForConfig.getItemList().addListener(listener);
   }

   private void removeFromViewModel(ListItem viewItem) {
      if (this.partNumbersMap.containsKey(viewItem)) {
         this.viewModel.getItemNumbers().remove(this.partNumbersMap.get(viewItem));
         this.partNumbersMap.remove(viewItem);
      }
   }

   private void bindTexts() {
      this.txtTitle.textProperty().bind(this.viewModel.textProperties().heading());
      this.btnPartNumberLabel.getLabelTextProperty().bind(this.viewModel.textProperties().oemBikeModelIdSelectionHeading());
      this.lblAddedPartNumbersForConfig.getHeaderTextProperty().bind(this.viewModel.textProperties().addedOemBikeModelIdsForConfigListHeading());
      this.txtRearWheelCircumferenceInvalidTooltip.textProperty().bind(this.viewModel.textProperties().rearWheelCircumferenceInvalid());
   }

   private void initControls() {
      this.btnPartNumberLabel.getLabelTextGrayBackgroundProperty().set(BdBackgroundType.SECONDARY);
   }
}
