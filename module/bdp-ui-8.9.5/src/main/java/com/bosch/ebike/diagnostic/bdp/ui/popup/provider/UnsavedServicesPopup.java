package com.bosch.ebike.diagnostic.bdp.ui.popup.provider;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderService;
import com.bosch.ebike.diagnostic.base.ui.control.BdLabel;
import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.checkbox.BdCheckbox;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink.Size;
import com.bosch.ebike.diagnostic.base.ui.control.link.BdLink.Type;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle.Key;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableListChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.browser.BrowserStarter;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupView;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.table.UnsavedServicesTable;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.DoubleProperty;
import javafx.beans.value.ObservableDoubleValue;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumnBase;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;
import javax.annotation.Nullable;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UnsavedServicesPopup extends BdJavaViewPopup<BdSimplePopupView, BdSimplePopupViewModel, Void> {
   private static final Logger LOGGER = LoggerFactory.getLogger(UnsavedServicesPopup.class);
   public static final String UNSAVED_SERVICES_POPUP_ID = "unsavedServicesPopup";
   public static final String UNSAVED_SERVICES_POPUP_BTN_DISCARD_ALL_ID = "btnDiscardAll";
   public static final String UNSAVED_SERVICES_POPUP_BTN_ENTER_ID = "btnEnter";
   private static final PopupPriority popupPriority = PopupPriority.UNSAVED_SERVICES;
   private static final String HINT_SIZE_STYLE_CLASS = "bd-font-size--16";

   @Inject
   UnsavedServicesPopup(
      @Assisted Consumer<Void> consumer,
      @Assisted ObservableList<ServiceBookEntry> unsavedServices,
      @Assisted("consentWasConfirmed") boolean consentWasConfirmed,
      @Assisted("hasIdConflict") boolean hasIdConflict,
      @Assisted Function<ServiceBookEntry, Runnable> showPdfActionSupplier,
      @Assisted("onDiscardAll") Consumer<List<ServiceBookEntry>> onDiscardAll,
      @Assisted("onEnterConfirmed") Consumer<List<ServiceBookEntry>> onEnterConfirmed,
      @Assisted("onPopupClosed") Runnable onPopupCloseAction,
      @Nullable @Assisted("onPopupCancelled") Runnable onPopupCancelled,
      BdPropertiesFactory propertiesFactory,
      BdFluentViewLoader viewLoader,
      KilometerMilesUnitSystemWrapper unitSystem,
      BdFormatter formatter,
      SystemStateService systemStateService,
      BrowserStarter browserStarter,
      UrlProviderService urlProviderService
   ) {
      super(consumer, popupPriority.getContext(), popupPriority.getPriority(), viewLoader);
      BdSimplePopupViewModel viewModel = this.getViewModel();
      UnsavedServicesPopup.PopupTexts popupText = propertiesFactory.createTextProperties(UnsavedServicesPopup.PopupTexts.class);
      viewModel.idProperty().set("unsavedServicesPopup");
      viewModel.getIcons().add(BdIcon.ALERT_WARNING_FILLED);
      viewModel.titleTextProperty().bind(popupText.title());
      viewModel.descriptionTextProperty().bind(popupText.description());
      List<Runnable> cleanupActions = new ArrayList<>();
      Runnable closeAction = () -> {
         cleanupActions.forEach(Runnable::run);
         this.close(null);
         onPopupCloseAction.run();
      };
      if (onPopupCancelled != null) {
         viewModel.closeActionProperty().set(() -> {
            cleanupActions.forEach(Runnable::run);
            this.close(null);
            onPopupCancelled.run();
         });
      }

      VBox content = new VBox();
      content.setSpacing(30.0);
      this.getView().contentRegionProperty().set(content);
      content.setFillWidth(true);
      ReadableListChangeListenerHandle<Node> contentChangedListener = ListenerHandle.createReadableFor(
         content.getChildren(),
         () -> {
            content.minWidthProperty().unbind();
            List<DoubleProperty> propertiesList = content.getChildren()
               .stream()
               .filter(Region.class::isInstance)
               .map(Region.class::cast)
               .map(Region::minWidthProperty)
               .toList();
            DoubleBinding minWidthBinding = Bindings.createDoubleBinding(
               () -> propertiesList.stream().mapToDouble(ObservableDoubleValue::get).sum() + 60.0, propertiesList.toArray(new Observable[0])
            );
            content.minWidthProperty().bind(minWidthBinding);
         }
      );
      contentChangedListener.readAndSubscribe();
      cleanupActions.add(contentChangedListener::unsubscribe);
      UnsavedServicesTable unsavedServicesTable = new UnsavedServicesTable(propertiesFactory, formatter, unitSystem);
      unsavedServicesTable.setMinHeight(Double.NEGATIVE_INFINITY);
      ReadableListChangeListenerHandle<ServiceBookEntry> updateUnsavedServicesListenerHandle = ListenerHandle.<ServiceBookEntry>createReadableFor(
            unsavedServices, () -> unsavedServicesTable.getItems().setAll(unsavedServices)
         )
         .readAndSubscribe();
      cleanupActions.add(updateUnsavedServicesListenerHandle::unsubscribe);
      unsavedServicesTable.setShowPdfActionSupplier(showPdfActionSupplier);
      URL stylesheet = this.getClassNamedStylesheet(UnsavedServicesTable.class);
      unsavedServicesTable.getStylesheets().add(stylesheet.toExternalForm());
      unsavedServicesTable.showExpandActionColumn(false);
      ObservableList<ServiceBookEntry> myUnsavedServices = unsavedServicesTable.getItems();
      unsavedServicesTable.selectedItems().setAll(myUnsavedServices);
      ReadableListChangeListenerHandle<TableColumn<ServiceBookEntry, ?>> columnsChangedListener = ListenerHandle.createReadableFor(
         unsavedServicesTable.getColumns(),
         () -> {
            unsavedServicesTable.minWidthProperty().unbind();
            List<DoubleProperty> propertiesList = unsavedServicesTable.getColumns().stream().map(TableColumnBase::minWidthProperty).toList();
            DoubleBinding minWidthBinding = Bindings.createDoubleBinding(
               () -> propertiesList.stream().mapToDouble(ObservableDoubleValue::get).sum(), propertiesList.toArray(new Observable[0])
            );
            unsavedServicesTable.minWidthProperty().bind(minWidthBinding);
         }
      );
      columnsChangedListener.readAndSubscribe();
      cleanupActions.add(columnsChangedListener::unsubscribe);
      content.getChildren().add(unsavedServicesTable);
      BdText hintContent = new BdText();
      hintContent.textProperty().bind(popupText.hintContent());
      hintContent.getStyleClass().add("bd-font-size--16");
      content.getChildren().add(new TextFlow(hintContent));
      BdCheckbox chbConsentGranted = new BdCheckbox();
      chbConsentGranted.selectedProperty().set(consentWasConfirmed);
      BdLabel lblConsent = new BdLabel(popupText.consentGranted());
      lblConsent.getStyleClass().add("bd-font-size--16");
      BdLink lnkDataProtection = new BdLink();
      lnkDataProtection.setId("lnkDataProtection");
      lnkDataProtection.setSize(Size.SMALL);
      lnkDataProtection.setType(Type.INLINE);
      lnkDataProtection.setAlignment(Pos.CENTER_LEFT);
      lnkDataProtection.textProperty().bind(popupText.privacy());
      lnkDataProtection.setOnAction(
         event -> urlProviderService.getUrl(ExternalSystemUrl.DATA_PROTECTION)
            .observeLeft(EitherUtils.log(LOGGER, "Showing privacy notes failed!"))
            .handleRight(url -> {
               try {
                  URI targetUri = url.toURI();
                  browserStarter.browseTo(targetUri);
                  LOGGER.info("Show HTML page '{}'", targetUri);
               } catch (IOException | URISyntaxException e) {
                  LOGGER.error("Showing privacy notes failed!", e);
               }
            })
      );
      VBox consentLabelBox = new VBox(lblConsent, lnkDataProtection);
      consentLabelBox.setSpacing(5.0);
      HBox consentBox = new HBox(chbConsentGranted, consentLabelBox);
      consentBox.setSpacing(10.0);
      consentBox.setAlignment(Pos.CENTER_LEFT);
      content.getChildren().add(consentBox);
      viewModel.addSecondaryButton(popupText.discardAll(), () -> {
         closeAction.run();
         onDiscardAll.accept(myUnsavedServices);
      }, "btnDiscardAll");
      BdButtonProperty btnEnterProperty = viewModel.addPrimaryButton(
         popupText.enter(), () -> onEnterConfirmed.accept(unsavedServicesTable.selectedItems()), "btnEnter"
      );
      if (hasIdConflict) {
         btnEnterProperty.deactivationTextProperty().bind(popupText.systemIdConflict());
      } else if (!systemStateService.isLoggedInNow()) {
         btnEnterProperty.deactivationTextProperty().bind(popupText.youAreNotLoggedIn());
      } else {
         if (btnEnterProperty.deactivationTextProperty() != null && btnEnterProperty.deactivationTextProperty().isBound()) {
            btnEnterProperty.deactivationTextProperty().unbind();
            btnEnterProperty.deactivationTextProperty().set(null);
         }

         btnEnterProperty.disableProperty().bind(Bindings.isEmpty(unsavedServicesTable.selectedItems()).or(chbConsentGranted.selectedProperty().not()));
      }

      ListenerHandle.<ServiceBookEntry>createReadableFor(myUnsavedServices, () -> {
         if (myUnsavedServices.isEmpty()) {
            closeAction.run();
         }
      }).readAndSubscribe();
   }

   private <T> URL getClassNamedStylesheet(Class<T> clazz) {
      return this.getClass().getResource("/" + clazz.getPackage().getName().replace('.', '/') + "/" + clazz.getSimpleName() + ".css");
   }

   @Bundle(tag = "diagnostic", prefix = "UnsavedServicesPopup")
   public interface PopupTexts extends TextProperties {
      StringBinding title();

      StringBinding description();

      @Key(tag = "diagnostic", prefix = "ServiceBookView", key = "consentAgreement")
      StringBinding consentGranted();

      StringBinding correctnessAssured();

      @Key(tag = "diagnostic", prefix = "ServiceBookView", key = "consentDescription")
      StringBinding hintContent();

      StringBinding discardAll();

      StringBinding enter();

      StringBinding systemIdConflict();

      @Key(tag = "diagnostic", prefix = "LoginStateView")
      StringBinding youAreNotLoggedIn();

      @Key(tag = "shared", prefix = "SharedProperties")
      StringBinding privacy();
   }

   public interface Provider {
      UnsavedServicesPopup get(
         Consumer<Void> consumer,
         @NotNull ObservableList<ServiceBookEntry> unsavedServices,
         @Assisted("consentWasConfirmed") boolean consentWasConfirmed,
         @Assisted("hasIdConflict") boolean hasIdConflict,
         @NotNull Function<ServiceBookEntry, Runnable> showPdfActionSupplier,
         @Assisted("onDiscardAll") Consumer<List<ServiceBookEntry>> onDiscardAll,
         @Assisted("onEnterConfirmed") Consumer<List<ServiceBookEntry>> onEnterConfirmed,
         @Assisted("onPopupCancelled") Runnable onPopupCancelled,
         @Assisted("onPopupClosed") Runnable onPopupClosed
      );
   }
}
