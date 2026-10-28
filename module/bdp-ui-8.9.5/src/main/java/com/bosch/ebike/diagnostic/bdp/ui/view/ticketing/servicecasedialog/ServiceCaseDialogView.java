package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.servicecasedialog;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCallout;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelText;
import com.bosch.ebike.diagnostic.base.ui.control.list.BdList;
import com.bosch.ebike.diagnostic.base.ui.control.textflow.BdTextFlow;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicecase.ServiceCaseIdValidationUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.BdControlPropertyBinder;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewBase;
import java.util.List;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.collections.ObservableList;
import javafx.scene.layout.VBox;
import kotlin.Pair;

public class ServiceCaseDialogView extends BdSimplePopupViewBase<ServiceCaseDialogViewModel> {
   public static final String ID_WARNING_CALLOUT = "coWarning";
   public static final String ID_WARNING_BBP_CALLOUT = "coBbpWarning";
   public static final String ID_DESCRIPTION = "txtDescription";
   public static final String ID_CASE_NUMBER = "txtCaseNumber";
   public static final String ID_LIST_BLACK = "listBlack";
   public static final String ID_LIST_GREY = "listGrey";
   public static final String ID_TEXT_ATTACHED = "txtAttached";
   public static final String BD_FONT_SIZE_16 = "bd-font-size--16";
   public static final String BD_FONT_SIZE_18 = "bd-font-size--18";
   public static final String BD_FONT_WEIGHT_BOLD = "bd-font-weight--bold";
   public static final String BD_FONT_WEIGHT_LIGHT = "bd-font-weight--light";
   private final BdList bdListGeneralInfo = new BdList();
   private final BdList bdListBikeInfo = new BdList();
   private final BdList bdListBctInfo = new BdList();
   private final BdList bdListBbpInfo = new BdList();

   @Override
   protected void extend() {
      this.fillCustomRegion();
   }

   private void fillCustomRegion() {
      this.createLists();
      VBox container = new VBox();
      container.spacingProperty().setValue(15.0);
      BdText attachmentLabel = this.createAttachedText(this.viewModel.textProperties().attachment());
      if (this.viewModel.getIsContextSPPropertyNow()) {
         container.getChildren()
            .addAll(
               this.createServiceCaseNumberTextField(),
               attachmentLabel,
               this.bdListGeneralInfo,
               this.bdListBikeInfo,
               this.bdListBctInfo,
               this.bdListBbpInfo,
               this.createCallouts().getFirst(),
               this.createCallouts().getSecond()
            );
      } else {
         BdTextFlow description = this.createCustomDescription();
         container.getChildren()
            .addAll(
               description,
               attachmentLabel,
               this.bdListGeneralInfo,
               this.bdListBikeInfo,
               this.bdListBctInfo,
               this.bdListBbpInfo,
               this.createCallouts().getFirst(),
               this.createCallouts().getSecond()
            );
      }

      this.contentRegionProperty().set(container);
   }

   private BdTextFlow createCustomDescription() {
      BdTextFlow description = new BdTextFlow();
      description.setId("txtDescription");
      BdText partBeforeFileName = new BdText();
      partBeforeFileName.getStyleClass().addAll("bd-font-weight--light", "bd-font-size--18");
      partBeforeFileName.textProperty().bind(this.viewModel.descriptionSplit1());
      BdText fileName = new BdText();
      fileName.textProperty().bind(this.viewModel.fileName());
      fileName.getStyleClass().addAll("bd-font-weight--bold", "bd-font-size--18");
      BdText partAfterFileName = new BdText();
      partAfterFileName.textProperty().bind(this.viewModel.descriptionSplit2());
      partAfterFileName.getStyleClass().addAll("bd-font-weight--light", "bd-font-size--18");
      description.getChildren().addAll(partBeforeFileName, fileName, partAfterFileName);
      return description;
   }

   private BdLabelText createServiceCaseNumberTextField() {
      BdLabelText text = new BdLabelText();
      text.setPrefWidth(800.0);
      text.setId("txtCaseNumber");
      this.viewModel.getCaseIdProperty().assign(text);
      text.textProperty().addListener((obd, oldVal, newVal) -> this.validateCaseId(text, newVal));
      return text;
   }

   private void validateCaseId(BdLabelText text, String newVal) {
      if (!ServiceCaseIdValidationUtils.isValidCaseId(newVal)) {
         text.getValidationImpl().errorTextProperty().set(this.viewModel.textProperties().caseNumberInvalidSp().get());
      } else {
         text.getValidationImpl().errorTextProperty().set(null);
      }
   }

   private BdText createAttachedText(StringBinding textBinding) {
      BdText text = new BdText();
      text.setId("txtAttached");
      text.getStyleClass().add("bd-font-size--16");
      text.textProperty().bind(textBinding);
      return text;
   }

   private Pair<BdCallout, BdCallout> createCallouts() {
      BdCallout noBikeOrBctCallout = new BdCallout();
      noBikeOrBctCallout.setId("coWarning");
      noBikeOrBctCallout.setType(CalloutType.WARNING);
      this.viewModel.noBctOrBikeWarningCalloutProperty().assign(noBikeOrBctCallout);
      BdCallout noBatteryInfoCallout = new BdCallout();
      noBatteryInfoCallout.setId("coBbpWarning");
      noBatteryInfoCallout.setType(CalloutType.WARNING);
      this.viewModel.noBbpInfoWarningCalloutProperty().assign(noBatteryInfoCallout);
      return new Pair<>(noBikeOrBctCallout, noBatteryInfoCallout);
   }

   private void createLists() {
      this.bdListGeneralInfo.setId("listBlack");
      this.bdListGeneralInfo.getStylesheets().add(this.getClass().getResource("ServiceCaseDialogView.css").toExternalForm());
      List.of(this.bdListBikeInfo, this.bdListBctInfo, this.bdListBbpInfo).forEach(list -> {
         list.setId("listGrey");
         list.getStylesheets().add(this.getClass().getResource("ServiceCaseDialogView.css").toExternalForm());
      });
      this.bdListGeneralInfo
         .prefHeightProperty()
         .bind(
            Bindings.createDoubleBinding(
               () -> this.computePrefHeight(this.viewModel.listBlackProperty().itemsProperty()), this.viewModel.listBlackProperty().itemsProperty()
            )
         );
      this.bdListBikeInfo
         .prefHeightProperty()
         .bind(
            Bindings.createDoubleBinding(
               () -> this.computePrefHeight(this.viewModel.listBikeInfoProperty().itemsProperty()), this.viewModel.listBikeInfoProperty().itemsProperty()
            )
         );
      this.bdListBctInfo
         .prefHeightProperty()
         .bind(
            Bindings.createDoubleBinding(
               () -> this.computePrefHeight(this.viewModel.listBctInfoProperty().itemsProperty()), this.viewModel.listBctInfoProperty().itemsProperty()
            )
         );
      this.bdListBbpInfo
         .prefHeightProperty()
         .bind(
            Bindings.createDoubleBinding(
               () -> this.computePrefHeight(this.viewModel.listBbpInfoProperty().itemsProperty()), this.viewModel.listBbpInfoProperty().itemsProperty()
            )
         );
      BdControlPropertyBinder.bind(this.bdListGeneralInfo, this.viewModel.listBlackProperty());
      BdControlPropertyBinder.bind(this.bdListBikeInfo, this.viewModel.listBikeInfoProperty());
      BdControlPropertyBinder.bind(this.bdListBctInfo, this.viewModel.listBctInfoProperty());
      BdControlPropertyBinder.bind(this.bdListBbpInfo, this.viewModel.listBbpInfoProperty());
   }

   private double computePrefHeight(ObjectProperty<ObservableList<String>> itemsProperty) {
      return itemsProperty.get() != null ? itemsProperty.get().size() * 43.0 : 0.0;
   }
}
