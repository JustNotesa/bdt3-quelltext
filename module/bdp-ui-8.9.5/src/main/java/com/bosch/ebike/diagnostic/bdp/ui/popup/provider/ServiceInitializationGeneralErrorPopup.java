package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.util.ApplicationUtils;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;

public class ServiceInitializationGeneralErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   public static final String DATABASE_ERROR_VIEW = "databaseErrorView";
   public static final String BTN_IGNORE = "btnIgnore";
   public static final String BTN_QUIT = "btnQuit";
   private static final PopupPriority popupPriority = PopupPriority.SERVICE_INIT_ERROR;

   @Inject
   public ServiceInitializationGeneralErrorPopup(
      @Assisted String className, @Assisted ErrorResult error, BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory
   ) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ServiceInitializationGeneralErrorPopup.ServiceErrorTexts serviceErrorTexts = propertiesFactory.createTextProperties(
         ServiceInitializationGeneralErrorPopup.ServiceErrorTexts.class
      );
      BdSimplePopupViewModel vm = this.getViewModel();
      this.getView().setId("databaseErrorView");
      vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      vm.iconColorProperty().set(BdColor.ERROR);
      vm.addSecondaryButton(serviceErrorTexts.ignore(), () -> this.close(null), "btnIgnore");
      vm.addPrimaryButton(serviceErrorTexts.quit(), () -> {
         this.close(null);
         ApplicationUtils.shutdownApplication(-1);
      }, "btnQuit");
      vm.titleTextProperty().bind(serviceErrorTexts.header());
      vm.descriptionTextProperty().bind(Bindings.concat(serviceErrorTexts.errorOccurred(), " ", className, " (", this.getMessage(error), ")"));
   }

   private String getMessage(ErrorResult e) {
      return e instanceof ExceptionThrown ? ((ExceptionThrown)e).getE().getMessage() : e.toString();
   }

   public interface Provider {
      ServiceInitializationGeneralErrorPopup get(String className, ErrorResult error);
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceError")
   public interface ServiceErrorTexts extends TextProperties {
      StringBinding quit();

      StringBinding ignore();

      StringBinding header();

      StringBinding errorOccurred();
   }
}
