package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bctactiontimeoutpopup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.UnitTranslations;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.google.inject.Inject;

public class BctActionTimeoutPopupViewModel implements BdViewModel {
   public static final String BTN_CANCEL_ACTION_NOW = "btnBctActionTimeoutPopupCancel";
   private final BdLabelProperty lblRemainingTimeProperty = new BdLabelProperty();
   private final BdLabelProperty lblRemainingTimeUnitProperty = new BdLabelProperty();
   private final BdLabelProperty lblTitleProperty = new BdLabelProperty();
   private final BdLabelProperty lblDescriptionProperty = new BdLabelProperty();
   private final BdButtonProperty btnCancelNowProperty = new BdButtonProperty();
   private Runnable closePopup;
   @Inject
   private BctActionTimeoutPopupModel model;
   @InjectTexts
   private BctActionTimeoutPopupTexts texts;
   @InjectTexts
   private UnitTranslations unitTranslations;

   @Override
   public void init() {
      this.lblRemainingTimeProperty.textProperty().bind(this.model.getRemainingTimeProperty().asString());
      this.lblRemainingTimeUnitProperty.textProperty().bind(this.unitTranslations.seconds());
      this.lblTitleProperty.textProperty().bind(this.texts.title());
      this.lblDescriptionProperty.textProperty().bind(this.texts.description());
      this.initCancelNowButton();
   }

   private void initCancelNowButton() {
      this.btnCancelNowProperty.labelTextProperty().bind(this.texts.cancelActionNow());
      this.btnCancelNowProperty.idProperty().set("btnBctActionTimeoutPopupCancel");
      this.btnCancelNowProperty.onActionProperty().set(e -> {
         this.model.stopBctAction();
         this.closePopup.run();
      });
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      this.model.stopSubscriptions();
   }

   public BdLabelProperty getLblRemainingTimeProperty() {
      return this.lblRemainingTimeProperty;
   }

   public BdLabelProperty getLblRemainingTimeUnitProperty() {
      return this.lblRemainingTimeUnitProperty;
   }

   public BdLabelProperty getLblTitleProperty() {
      return this.lblTitleProperty;
   }

   public BdLabelProperty getLblDescriptionProperty() {
      return this.lblDescriptionProperty;
   }

   public BdButtonProperty getBtnCancelNowProperty() {
      return this.btnCancelNowProperty;
   }

   public void setClosePopup(Runnable closePopup) {
      this.closePopup = closePopup;
   }
}
