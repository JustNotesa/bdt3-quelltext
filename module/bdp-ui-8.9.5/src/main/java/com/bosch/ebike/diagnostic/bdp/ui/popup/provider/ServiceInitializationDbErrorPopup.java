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
import java.util.Arrays;
import java.util.function.Supplier;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;

public class ServiceInitializationDbErrorPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   static final String SERVICE_INITIALIZATION_DB_ERROR_POPUP_ID = "serviceInitializationDbErrorPopup";
   public static final String BTN_IGNORE = "btnIgnore";
   public static final String BTN_QUIT = "btnQuit";
   private static final PopupPriority popupPriority = PopupPriority.DB_SERVICE_INIT_ERROR;

   @Inject
   public ServiceInitializationDbErrorPopup(
      @Assisted String dbPath, @Assisted ErrorResult error, BdFluentViewLoader loader, BdPropertiesFactory propertiesFactory
   ) {
      super(null, popupPriority.getContext(), popupPriority.getPriority(), loader);
      ServiceInitializationDbErrorPopup.ServiceErrorTexts serviceErrorTexts = propertiesFactory.createTextProperties(
         ServiceInitializationDbErrorPopup.ServiceErrorTexts.class
      );
      BdSimplePopupViewModel vm = this.getViewModel();
      vm.idProperty().set("serviceInitializationDbErrorPopup");
      vm.getIcons().add(BdIcon.ALERT_ERROR_FILLED);
      vm.iconColorProperty().set(BdColor.ERROR);
      vm.addSecondaryButton(serviceErrorTexts.ignore(), () -> this.close(null), "btnIgnore");
      vm.addPrimaryButton(serviceErrorTexts.quit(), () -> {
         this.close(null);
         ApplicationUtils.shutdownApplication(-1);
      }, "btnQuit");
      vm.titleTextProperty().bind(serviceErrorTexts.headerDb());
      this.bindTextFormatted(
         vm.descriptionTextProperty(),
         () -> serviceErrorTexts.errorOccurredDb().get(),
         new SimpleStringProperty(dbPath),
         new SimpleStringProperty(this.getMessage(error))
      );
   }

   private void bindTextFormatted(StringProperty stringProperty, Supplier<String> formatSupplier, ObservableValue<?>... dependencies) {
      stringProperty.bind(
         Bindings.createStringBinding(
            () -> String.format(formatSupplier.get(), Arrays.stream(dependencies).map(ObservableValue::getValue).toArray()), dependencies
         )
      );
   }

   private String getMessage(ErrorResult e) {
      return e instanceof ExceptionThrown ? ((ExceptionThrown)e).getE().getMessage() : e.toString();
   }

   public interface Provider {
      ServiceInitializationDbErrorPopup get(String dbPath, ErrorResult error);
   }

   @Bundle(tag = "diagnostic", prefix = "ServiceError")
   public interface ServiceErrorTexts extends TextProperties {
      StringBinding quit();

      StringBinding ignore();

      StringBinding headerDb();

      StringBinding errorOccurredDb();
   }
}
