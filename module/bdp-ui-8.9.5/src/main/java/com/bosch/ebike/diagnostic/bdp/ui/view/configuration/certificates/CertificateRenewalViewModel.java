package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.certificates;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.Events;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.StateMachineAddress.Methods.DispatchEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.control.textflow.BdStylableText;
import com.bosch.ebike.diagnostic.base.ui.control.textflow.BdTextFlowProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CertificateRenewalResult;
import com.bosch.ebike.diagnostic.bdp.ui.data.licensing.LicenseRenewState;
import com.bosch.ebike.diagnostic.bdp.ui.util.ApplicationUtils;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.Events.DongleRemoved;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.ExpirationDate;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.IsSoftwareSecurityModule;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.DataPoints.SerialNumber;
import com.google.inject.Inject;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class CertificateRenewalViewModel extends BdSimplePopupViewModelBase {
   public static final long WARN_BELOW_SSM_DAYS_UNTIL_EXPIRATION = 14L;
   public static final long WARN_BELOW_HSM_DAYS_UNTIL_EXPIRATION = 30L;
   public static final String PLACEHOLDER_SECURITY_MODULE = "%SM%";
   public static final String PLACEHOLDER_ID = "%ID%";
   public static final String PLACEHOLDER_DAYS = "%DAYS%";
   public static final String PLACEHOLDER_DATE = "%DATE%";
   private CertificateRenewalTexts textProperties;
   private BdPopupProvider popupProvider;
   private UiParticipantMixin mixin;
   private BdFormatter formatter;
   private CertificateRenewalModel model;
   protected final BooleanProperty isSwsm = new SimpleBooleanProperty();
   protected final BooleanProperty isLoggedIn = new SimpleBooleanProperty();
   protected final StringProperty serialNumberProperty = new SimpleStringProperty();
   protected final ObjectProperty<ZonedDateTime> expirationDateProperty = new SimpleObjectProperty<>();
   private final BdLabelProperty signInInstructionLabelProperty = new BdLabelProperty();
   private final BdLabelProperty warningLabelProperty = new BdLabelProperty();
   private final ObjectProperty<CertificateRenewalViewModel.CloseOption> closeOptionProperty = new SimpleObjectProperty<>();
   private final BdButtonProperty closeButtonProperty = new BdButtonProperty();
   private final ObjectProperty<CertificateRenewalViewModel.ContinueOption> continueOptionProperty = new SimpleObjectProperty<>();
   private final BdButtonProperty continueButtonProperty = new BdButtonProperty();
   private Consumer<CompletableFuture<CertificateRenewalResult>> onCloseAction = ignore -> {};
   private final BdTextFlowProperty expirationStatusTextFlowProperty = new BdTextFlowProperty();

   @Inject
   public CertificateRenewalViewModel(
      BdPropertiesFactory factory, BdFormatter formatter, BdPopupProvider popupProvider, UiParticipantMixin mixin, CertificateRenewalModel model
   ) {
      this.textProperties = factory.createTextProperties(CertificateRenewalTexts.class);
      this.popupProvider = popupProvider;
      this.formatter = formatter;
      this.mixin = mixin;
      this.model = model;
   }

   @Override
   protected void extend() {
      this.model.startSubscriptions();
      this.getIcons().add(BdIcon.BADGE_CHECKMARK);
      this.iconColorProperty().set(BdColor.WARNING);
      this.initTitle();
      this.initExpirationStatus();
      this.initSignInInstruction();
      this.initWarning();
      this.initOptions();
      this.initCloseButton();
      this.initContinueButton();
   }

   protected Long getDaysUntilExpiration(ZonedDateTime expirationDate) {
      return expirationDate != null ? LocalDate.now().until(expirationDate, ChronoUnit.DAYS) : null;
   }

   void initTitle() {
      ListenerHandle.<Boolean>createReadableFor(
            this.isSwsm,
            swsm -> this.titleTextProperty()
               .bind(Boolean.TRUE.equals(swsm) ? this.textProperties.softwareCertificate() : this.textProperties.certificateRenewal())
         )
         .readAndSubscribe();
   }

   void initExpirationStatus() {
      Runnable updateExpirationDetails = () -> {
         this.expirationStatusTextFlowProperty.getTextParts().clear();
         String securityModuleString = this.isSwsm.get() ? this.textProperties.ssm().get() : this.textProperties.hsm().get();
         String idString = this.serialNumberProperty.get() != null ? this.serialNumberProperty.get() : "???";
         ZonedDateTime expirationDate = this.expirationDateProperty.get();
         Long remainingDays = this.getDaysUntilExpiration(expirationDate);
         boolean isExpired = remainingDays != null && 0L > remainingDays;
         String expirationDaysString = remainingDays != null ? String.valueOf(Math.abs(remainingDays)) : "???";
         String expirationDateString = expirationDate != null ? this.formatter.localizeDate(expirationDate, FormatStyle.SHORT).get() : "???";
         String rawExpirationStatusString = (isExpired ? this.textProperties.expiredStatus().get() : this.textProperties.expiresStatus().get())
            .replace("%ID%", idString)
            .replace("%DATE%", expirationDateString);
         String[] smSplit = rawExpirationStatusString.split("%SM%");
         if (smSplit.length == 2) {
            String[] daysSplit = smSplit[1].split("%DAYS%");
            if (daysSplit.length == 2) {
               this.expirationStatusTextFlowProperty.addTextPart(smSplit[0]);
               this.expirationStatusTextFlowProperty.addTextPart(securityModuleString, "bd-font-weight--bold");
               this.expirationStatusTextFlowProperty.addTextPart(daysSplit[0]);
               BdStylableText expirationPart = this.expirationStatusTextFlowProperty.addTextPart(expirationDaysString, "bd-font-weight--bold");
               this.expirationStatusTextFlowProperty.addTextPart(daysSplit[1]);
               if (this.isSwsm.get() && remainingDays != null && remainingDays <= 14L || !this.isSwsm.get() && remainingDays != null && remainingDays <= 30L) {
                  expirationPart.addStyleClass("bd-fill--error");
               }
            }
         }
      };
      updateExpirationDetails.run();
      ListenerHandle.createReadableFor(this.isSwsm, updateExpirationDetails).subscribe();
      ListenerHandle.createReadableFor(this.serialNumberProperty, updateExpirationDetails).subscribe();
      ListenerHandle.createReadableFor(this.expirationDateProperty, updateExpirationDetails).subscribe();
   }

   void initSignInInstruction() {
      this.signInInstructionLabelProperty.textProperty().bind(this.textProperties.loginInstruction());
      ListenerHandle.<CertificateRenewalViewModel.ContinueOption>createReadableFor(
            this.continueOptionProperty,
            option -> this.signInInstructionLabelProperty.setVisible(CertificateRenewalViewModel.ContinueOption.SIGN_IN.equals(option))
         )
         .readAndSubscribe();
      this.signInInstructionLabelProperty.managedProperty().bind(this.signInInstructionLabelProperty.visibleProperty());
   }

   void initWarning() {
      this.warningLabelProperty.textProperty().bind(this.textProperties.txtWarning());
   }

   void initOptions() {
      Runnable selectOptions = () -> {
         Long remainingDays = this.getDaysUntilExpiration(this.expirationDateProperty.get());
         boolean isExpired = remainingDays != null && 0L > remainingDays;
         if (!this.model.getMayRenewCertificate().get()) {
            this.closeOptionProperty.set(isExpired ? CertificateRenewalViewModel.CloseOption.CLOSE_PROGRAM : CertificateRenewalViewModel.CloseOption.CLOSE);
            this.continueOptionProperty.set(null);
         } else if (this.isSwsm.get()) {
            this.closeOptionProperty.set(isExpired ? CertificateRenewalViewModel.CloseOption.CLOSE_PROGRAM : CertificateRenewalViewModel.CloseOption.CLOSE);
            this.continueOptionProperty.set(CertificateRenewalViewModel.ContinueOption.SWSM_NOT_RENEWABLE);
         } else if (!this.isLoggedIn.get()) {
            this.closeOptionProperty.set(CertificateRenewalViewModel.CloseOption.CLOSE);
            this.continueOptionProperty.set(CertificateRenewalViewModel.ContinueOption.SIGN_IN);
         } else {
            this.closeOptionProperty.set(CertificateRenewalViewModel.CloseOption.CLOSE);
            this.continueOptionProperty.set(CertificateRenewalViewModel.ContinueOption.RENEW);
         }
      };
      selectOptions.run();
      ListenerHandle.createReadableFor(this.isSwsm, selectOptions).subscribe();
      ListenerHandle.createReadableFor(this.isLoggedIn, selectOptions).subscribe();
      ListenerHandle.createReadableFor(this.model.getMayRenewCertificate(), selectOptions).subscribe();
      ListenerHandle.createReadableFor(this.expirationDateProperty, selectOptions).subscribe();
   }

   void applyCloseOption(CertificateRenewalViewModel.CloseOption option) {
      if (option == CertificateRenewalViewModel.CloseOption.CLOSE_PROGRAM) {
         this.closeButtonProperty.labelTextProperty().bind(this.textProperties.closeProgram());
         this.closeButtonProperty.setOnAction(e -> {
            ApplicationUtils.shutdownApplication(0);
            this.onCloseAction.accept(CompletableFuture.completedFuture(CertificateRenewalResult.NOT_RENEWED));
         });
      } else if (option == CertificateRenewalViewModel.CloseOption.CLOSE) {
         this.closeButtonProperty.labelTextProperty().bind(this.textProperties.close());
         this.closeButtonProperty.setOnAction(e -> this.onCloseAction.accept(CompletableFuture.completedFuture(CertificateRenewalResult.NOT_RENEWED)));
      } else {
         this.closeButtonProperty.labelTextProperty().unbind();
         this.closeButtonProperty.labelTextProperty().set(null);
         this.closeButtonProperty.setOnAction(e -> {});
      }

      this.closeButtonProperty.setVisible(option != null);
      this.closeButtonProperty.setManaged(option != null);
   }

   void initCloseButton() {
      ListenerHandle.<ButtonType>createReadableFor(
            this.continueButtonProperty.typeProperty(),
            type -> this.closeButtonProperty.setType(ButtonType.PRIMARY.equals(type) ? ButtonType.SECONDARY : ButtonType.PRIMARY)
         )
         .readAndSubscribe();
      ListenerHandle.createReadableFor(this.closeOptionProperty, this::applyCloseOption).readAndSubscribe();
      this.getButtons().add(this.closeButtonProperty);
   }

   void applyContinueOption(CertificateRenewalViewModel.ContinueOption option) {
      if (option == CertificateRenewalViewModel.ContinueOption.SWSM_NOT_RENEWABLE || option == CertificateRenewalViewModel.ContinueOption.RENEW) {
         this.continueButtonProperty.labelTextProperty().bind(this.textProperties.renewCertificate());
         this.continueButtonProperty.setOnAction(e -> this.renewCertificateOnHsm());
      } else if (option == CertificateRenewalViewModel.ContinueOption.SIGN_IN) {
         this.continueButtonProperty.labelTextProperty().bind(this.textProperties.signIn());
         this.continueButtonProperty.setOnAction(e -> this.mixin.getBus().rpcSync(DispatchEvent.INSTANCE, Events.TRIGGER));
      } else {
         this.continueButtonProperty.labelTextProperty().unbind();
         this.continueButtonProperty.labelTextProperty().set(null);
         this.continueButtonProperty.setOnAction(e -> {});
      }

      this.continueButtonProperty.setVisible(option != null);
      this.continueButtonProperty.setManaged(option != null);
      this.continueButtonProperty
         .setDeactivationText(option == CertificateRenewalViewModel.ContinueOption.SWSM_NOT_RENEWABLE ? this.textProperties.swsmNotRenewable().get() : null);
   }

   void initContinueButton() {
      this.continueButtonProperty
         .typeProperty()
         .bind(
            Bindings.createObjectBinding(
               () -> this.continueButtonProperty.isVisible() && !this.continueButtonProperty.isDeactivated() ? ButtonType.PRIMARY : ButtonType.SECONDARY,
               this.continueButtonProperty.visibleProperty(),
               this.continueButtonProperty.deactivatedProperty()
            )
         );
      ListenerHandle.createReadableFor(this.continueOptionProperty, this::applyContinueOption).readAndSubscribe();
      this.getButtons().add(this.continueButtonProperty);
   }

   @Override
   public void load() {
      super.load();
      this.mixin.subscribeToDataPointAndReadFromUi(IsLoggedIn.INSTANCE, isOnline -> this.isLoggedIn.set(Boolean.TRUE.equals(isOnline)));
      this.mixin.subscribeToDataPointAndReadFromUi(SerialNumber.INSTANCE, serial -> this.serialNumberProperty.set(Objects.toString(serial, "")));
      this.mixin.subscribeToDataPointAndReadFromUi(IsSoftwareSecurityModule.INSTANCE, this.isSwsm::set);
      this.mixin.subscribeToDataPointAndReadFromUi(ExpirationDate.INSTANCE, this.expirationDateProperty::set);
      this.mixin.subscribeFromUi(DongleRemoved.INSTANCE, it -> {
         if (!this.isSwsm.get()) {
            this.onCloseAction.accept(CompletableFuture.completedFuture(CertificateRenewalResult.HIDDEN_WITHOUT_INTERACTION));
         }
      });
   }

   @Override
   public void unload() {
      super.unload();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
   }

   protected void renewCertificateOnHsm() {
      CompletableFuture<CertificateRenewalResult> future = new CompletableFuture<>();
      final SimpleObjectProperty<LicenseRenewState> licenseRenewState = new SimpleObjectProperty<>(LicenseRenewState.RENEW);
      var retryAction = new Runnable() {
         BdPopupControl<Boolean> popup;

         @Override
         public void run() {
            licenseRenewState.set(LicenseRenewState.RENEW);
            CertificateRenewalViewModel.this.runHsmUpdate(licenseRenewState);
         }
      };
      retryAction.popup = this.popupProvider.getCertificateRenewalProgress(licenseRenewState, retryAction, success -> {
         if (Boolean.TRUE.equals(success)) {
            future.complete(CertificateRenewalResult.RENEWED);
         } else {
            future.complete(CertificateRenewalResult.NOT_RENEWED);
         }
      });
      retryAction.popup.show();
      this.runHsmUpdate(licenseRenewState);
      this.onCloseAction.accept(future);
   }

   private void runHsmUpdate(ObjectProperty<LicenseRenewState> licenseState) {
      this.model.updateHsm(licenseState::set);
   }

   protected BdTextFlowProperty expirationStatusTextFlowProperty() {
      return this.expirationStatusTextFlowProperty;
   }

   protected BdLabelProperty signInInstructionLabelProperty() {
      return this.signInInstructionLabelProperty;
   }

   protected BdLabelProperty warningLabelProperty() {
      return this.warningLabelProperty;
   }

   protected BdButtonProperty closeButtonProperty() {
      return this.closeButtonProperty;
   }

   protected BdButtonProperty continueButtonProperty() {
      return this.continueButtonProperty;
   }

   public void setOnCloseAction(Consumer<CompletableFuture<CertificateRenewalResult>> onCloseAction) {
      this.onCloseAction = onCloseAction;
   }

   protected enum CloseOption {
      CLOSE,
      CLOSE_PROGRAM;
   }

   protected enum ContinueOption {
      SWSM_NOT_RENEWABLE,
      SIGN_IN,
      RENEW;
   }
}
