package com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Events.IssuesVersionUpdated;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentIssueDetailsVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ObcStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Methods.GetObcStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelPasswordTextProperty;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdRadioButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdSwitchProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdBackgroundType;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BdDetailManager;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.CertificateRenewalResult;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.BdDetailInfoList;
import com.bosch.ebike.diagnostic.bdp.ui.view.settings.SubSettingsViewModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode;
import com.bosch.ebike.diagnostic.common.common.settings.data.TemperatureUnit;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.DataPoints.ExpirationDate;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm.DataPoints.SerialNumber;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy.DataPoints.State;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy.Methods.SetState;
import com.google.common.primitives.Ints;
import com.google.inject.Inject;
import com.google.inject.Provider;
import com.google.inject.name.Named;
import com.vdurmont.semver4j.Semver;
import java.net.ProxySelector;
import java.text.MessageFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.FormatStyle;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.collections.FXCollections;
import javafx.scene.control.ToggleGroup;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseSettingsViewModel extends SubSettingsViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(BaseSettingsViewModel.class);
   static final String PLACEHOLDER_VERSION_UNKNOWN = "?.?.?";
   private final BdRadioButtonProperty noProxyRadioButtonProperty = new BdRadioButtonProperty();
   private final BdRadioButtonProperty systemProxyRadioButtonProperty = new BdRadioButtonProperty();
   private final BdRadioButtonProperty manuelProxyRadioButtonProperty = new BdRadioButtonProperty();
   private final BdButtonProperty updateToolButtonProperty = new BdButtonProperty();
   private final BdButtonProperty renewCertificateButtonProperty = new BdButtonProperty();
   private final BooleanProperty authenticatedProperty = new SimpleBooleanProperty();
   private final ListProperty<DetailBundle> securityModuleDetailBundlesProperty = new SimpleListProperty<>(FXCollections.observableArrayList());
   @Nullable
   private ProxyState proxyState;
   private LocalDateTime lastCloudReachableCheckTimeStamp;
   @Inject
   protected BdPopupProvider popupProvider;
   @Inject
   protected Settings settings;
   @Inject
   protected UserActionEventPublisher userActionEventPublisher;
   @Inject
   protected LanguageWrapper language;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   private SharedProperties sharedProperties;
   @Inject
   private BdFormatter bdFormatter;
   @Inject
   private Bus bus;
   @Inject
   private BdDetailInfoList detailInfoList;
   @Inject
   private Provider<BdDetailManager> detailManagerProvider;
   @Inject
   @Named("defaultProxySelector")
   private Provider<ProxySelector> defaultProxySelectorProvider;
   @Inject
   private BaseSettingsModel baseSettingsModel;
   protected BdDetail<String> hsmSerialNumberDetail;
   protected BdDetail<ZonedDateTime> hsmExpirationDateDetail;
   protected BdDetail<String> swsmSerialNumberDetail;
   protected BdDetail<ZonedDateTime> swsmExpirationDateDetail;
   private BaseSettingsText textProperties;
   private final BdSwitchProperty automaticOptionSwitchProperty = new BdSwitchProperty(false);
   private final ToggleGroup proxyToggleGroup = new ToggleGroup();
   BdDropDownProperty<UnitSystem> unitOfMeasureProperty = new BdDropDownProperty<>();
   BdDropDownProperty<TemperatureUnit> temperatureProperty = new BdDropDownProperty<>();
   BdDropDownProperty<BdLanguage> languageProperty = new BdDropDownProperty<>();
   private final ObjectProperty<BaseSettingsViewModel.ConnectionTestResult> testResultProperty = new SimpleObjectProperty<>();
   private final BooleanProperty isIbdProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty isSwsmProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty recommendToolRestartPanelVisibleProperty = new SimpleBooleanProperty(false);
   private final StringProperty connectionTextProperty = new SimpleStringProperty();
   private final StringProperty versionNameProperty = new SimpleStringProperty();
   private final StringProperty issueFileVersionNameProperty = new SimpleStringProperty();
   private final StringProperty dateTimeProperty = new SimpleStringProperty();
   private final StringProperty versionAndUpdateProperty = new SimpleStringProperty();
   private final StringProperty remainingCertificateMessage = new SimpleStringProperty();
   private final ChangeListener<Boolean> mayRenewCertificateListener = (observable, oldValue, newValue) -> this.handleRenewCertPermissionChange(
      oldValue, newValue
   );
   private BdLabelTextProperty proxyAddressNameProperty;
   private BdLabelTextProperty proxyPortNameProperty;
   private BdLabelTextProperty proxyUserNameProperty;
   private BdLabelPasswordTextProperty proxyPasswordProperty;
   protected UiThreadDispatcher<RoleType> updateCurrentRole;

   public BaseSettingsText textProperties() {
      return this.textProperties;
   }

   public BdRadioButtonProperty getNoProxyRadioButtonProperty() {
      return this.noProxyRadioButtonProperty;
   }

   public BdRadioButtonProperty getSystemProxyRadioButtonProperty() {
      return this.systemProxyRadioButtonProperty;
   }

   public BdRadioButtonProperty getManuelProxyRadioButtonProperty() {
      return this.manuelProxyRadioButtonProperty;
   }

   private void addSystemProxyRadioButtonListener() {
      this.systemProxyRadioButtonProperty.selectedProperty().addListener((observable, oldValue, newValue) -> this.emptyOrFillProxyTextfieldsBasedOnSelection());
      this.noProxyRadioButtonProperty.selectedProperty().addListener((observable, oldValue, newValue) -> this.emptyOrFillProxyTextfieldsBasedOnSelection());
      this.manuelProxyRadioButtonProperty.selectedProperty().addListener((observable, oldValue, newValue) -> this.emptyOrFillProxyTextfieldsBasedOnSelection());
   }

   @Override
   public void init() {
      BdDetailManager detailManager = this.detailManagerProvider.get();
      this.hsmSerialNumberDetail = detailManager.addDataPointWithValue(this.detailInfoList.getHsmSerialNumber(), this.bus.read(SerialNumber.INSTANCE));
      this.hsmExpirationDateDetail = detailManager.addDataPointWithValue(this.detailInfoList.getHsmExpirationDate(), this.bus.read(ExpirationDate.INSTANCE));
      this.swsmSerialNumberDetail = detailManager.addDataPointWithValue(
         this.detailInfoList.getSwsmSerialNumber(), this.bus.read(com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm.DataPoints.SerialNumber.INSTANCE)
      );
      this.swsmExpirationDateDetail = detailManager.addDataPointWithValue(
         this.detailInfoList.getSwsmExpirationDate(), this.bus.read(com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm.DataPoints.ExpirationDate.INSTANCE)
      );
      this.languageProperty.valueProperty().set(this.settings.get(Setting.Language));
      this.textProperties = this.propertiesFactory.createTextProperties(BaseSettingsText.class);
      this.manuelProxyRadioButtonProperty.toggleGroupProperty().set(this.proxyToggleGroup);
      this.noProxyRadioButtonProperty.toggleGroupProperty().set(this.proxyToggleGroup);
      this.systemProxyRadioButtonProperty.toggleGroupProperty().set(this.proxyToggleGroup);
      this.manuelProxyRadioButtonProperty.labelTextProperty().bind(this.textProperties.txtManuelProxy());
      this.noProxyRadioButtonProperty.labelTextProperty().bind(this.textProperties.txtNoProxy());
      this.systemProxyRadioButtonProperty.labelTextProperty().bind(this.textProperties.txtSystemProxy());
      this.proxyAddressNameProperty = new BdLabelTextProperty();
      this.proxyAddressNameProperty.labelTextProperty().bind(this.textProperties.address());
      this.proxyAddressNameProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.proxyAddressNameProperty.textProperty().addListener((observable, oldValue, newValue) -> this.handleProxyNameValueChange(newValue));
      this.proxyPortNameProperty = new BdLabelTextProperty();
      this.proxyPortNameProperty.labelTextProperty().bind(this.textProperties.port());
      this.proxyPortNameProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.proxyPortNameProperty.textProperty().addListener((observable, oldValue, newValue) -> this.handleProxyPortNumberValueChange(newValue));
      this.hasInvalidValuesProperty()
         .bind(
            this.manuelProxyRadioButtonProperty
               .selectedProperty()
               .and(this.proxyPortNameProperty.errorProperty().or(this.proxyAddressNameProperty.errorProperty()))
         );
      this.proxyUserNameProperty = new BdLabelTextProperty();
      this.proxyUserNameProperty.labelTextProperty().bind(this.textProperties.user());
      this.proxyUserNameProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.proxyPasswordProperty = new BdLabelPasswordTextProperty();
      this.proxyPasswordProperty.labelTextProperty().bind(this.textProperties.password());
      this.proxyPasswordProperty.backgroundTypeProperty().set(BdBackgroundType.SECONDARY);
      this.addSystemProxyRadioButtonListener();
      this.lastTestCheckSuccess();
      this.fillDropDowns(this.textProperties);
      this.performConnectionTest();
      this.getParticipant()
         .getBus()
         .rpcAsync(GetCurrentBdpVersion.INSTANCE, Unit.INSTANCE, (Consumer<Either<ErrorResult, Semver>>) v -> this.versionNameProperty.setValue(v.mapRight(Objects::toString).orElse("?.?.?")));
      this.bindRecommendToolRestartPanelVisibleProperty();
      this.registerLanguageSettingsUpdates();
      this.initUpdateToolButtonProperty();
      this.initRenewCertificateButtonProperty();
      this.handleRenewCertPermissionChange(null, this.baseSettingsModel.getMayRenewCertificate().get());
      if (this.settings.get(Setting.enableBct)) {
         this.automaticOptionSwitchProperty.labelTextProperty().bind(this.textProperties.autoStartOption());
      } else {
         this.automaticOptionSwitchProperty.labelTextProperty().bind(this.textProperties.tile());
      }
   }

   private void initUpdateToolButtonProperty() {
      this.updateToolButtonProperty.visibleProperty().bind(this.baseSettingsModel.getMayUpdateBdp());
      this.updateToolButtonProperty.managedProperty().bind(this.updateToolButtonProperty.visibleProperty());
      this.updateToolButtonProperty.labelTextProperty().bind(this.textProperties.updateManager());
      this.updateToolButtonProperty.setOnAction(e -> this.onOpenUpdateManagerClicked());
      ListenerHandle.<Boolean>createReadableFor(this.baseSettingsModel.isLoggedIn(), loggedIn -> {
         if (!loggedIn) {
            this.updateToolButtonProperty.deactivationTextProperty().bind(this.sharedProperties.getTextProperty().userNotLoggedInTooltip());
         } else {
            this.updateToolButtonProperty.deactivationTextProperty().unbind();
            this.updateToolButtonProperty.setDeactivationText(null);
         }
      }).readAndSubscribe();
   }

   private void initRenewCertificateButtonProperty() {
      this.renewCertificateButtonProperty.labelTextProperty().bind(this.textProperties.buttonRenewLbl());
      this.renewCertificateButtonProperty.setOnAction(e -> this.renewCertificateClicked());
      this.renewCertificateButtonProperty
         .deactivationTextProperty()
         .bind(
            Bindings.createStringBinding(
               () -> this.isSwsmProperty.get() ? this.textProperties.swsmRenewalNotAvailable().get() : null,
               this.isSwsmProperty,
               this.textProperties.swsmRenewalNotAvailable()
            )
         );
   }

   @Override
   public void load() {
      super.load();
      this.baseSettingsModel.startSubscriptions();
      this.getParticipant().subscribe(IssuesVersionUpdated.INSTANCE, (Consumer<Semver>) this::updateIssueFileVersion);
      this.getParticipant().subscribeToDataPointAndRead(CurrentRole.INSTANCE, this::handleRoleChange);
      this.getParticipant().subscribeToDataPointAndReadFromUi(IsLoggedIn.INSTANCE, value -> this.authenticatedProperty.set(Boolean.TRUE.equals(value)));
      this.baseSettingsModel.getMayRenewCertificate().addListener(this.mayRenewCertificateListener);
   }

   @Override
   public void unload() {
      super.unload();
      this.getParticipant().getAllOpenSubscriptions().forEach(this.getParticipant()::unsubscribeAll);
      this.baseSettingsModel.getMayRenewCertificate().removeListener(this.mayRenewCertificateListener);
      this.baseSettingsModel.stopSubscriptions();
   }

   private void bindRecommendToolRestartPanelVisibleProperty() {
      this.languageProperty.valueProperty().addListener((observable, oldValue, newValue) -> {
         if (Objects.nonNull(oldValue) && Objects.nonNull(newValue) && oldValue != newValue) {
            LOGGER.debug("Display 'RecommendToolRestartPanel'");
            this.recommendToolRestartPanelVisibleProperty.set(true);
         }
      });
   }

   private void registerLanguageSettingsUpdates() {
      this.settings.subscribe(Setting.Language, it -> this.onSettingChanged());
   }

   private void onSettingChanged() {
      this.updateLastCloudReachableCheckTimeStamp(this.lastCloudReachableCheckTimeStamp);
   }

   protected void handleRoleChange(RoleType currentRole) {
      this.uiExecutor.execute(() -> this.isIbdProperty.setValue(currentRole == null || !currentRole.isOem() && !currentRole.isSp()));
      this.updateIssueFileVersion();
   }

   private void handleRenewCertPermissionChange(Boolean oldVal, Boolean newVal) {
      if (!Objects.equals(newVal, oldVal)) {
         boolean hasPermission = Boolean.TRUE.equals(newVal);
         this.updateCertificateData(hasPermission);
         this.uiExecutor
            .execute(
               () -> this.versionAndUpdateProperty.bind(hasPermission ? this.textProperties().versionAndUpdatesOem() : this.textProperties().versionUpdates())
            );
      }
   }

   private void updateCertificateData(boolean hasPermission) {
      if (hasPermission) {
         this.hsmSerialNumberDetail.setValue(this.bus.read(SerialNumber.INSTANCE));
         this.hsmExpirationDateDetail.setValue(this.bus.read(ExpirationDate.INSTANCE));
         this.swsmSerialNumberDetail.setValue(this.bus.read(com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm.DataPoints.SerialNumber.INSTANCE));
         this.swsmExpirationDateDetail.setValue(this.bus.read(com.bosch.ebike.diagnostic.bdp.domain.service.swsm.Swsm.DataPoints.ExpirationDate.INSTANCE));
         boolean isSwsm = this.swsmSerialNumberDetail.valueProperty().get() != null;
         BdDetail<String> serialNumberDetail = isSwsm ? this.swsmSerialNumberDetail : this.hsmSerialNumberDetail;
         BdDetail<ZonedDateTime> expirationDateDetail = isSwsm ? this.swsmExpirationDateDetail : this.hsmExpirationDateDetail;
         ZonedDateTime expirationDate = expirationDateDetail.valueProperty().get();
         DetailBundle bundle = new DetailBundle();
         bundle.getDetailList().addAll(serialNumberDetail, expirationDateDetail);
         this.uiExecutor.execute(() -> {
            this.isSwsmProperty.set(isSwsm);
            this.securityModuleDetailBundlesProperty.get().setAll(bundle);
            this.updateRemainingCertificateMessage(expirationDate, isSwsm);
         });
      } else {
         this.uiExecutor.execute(() -> {
            this.isSwsmProperty.set(false);
            this.securityModuleDetailBundlesProperty.get().clear();
            this.updateRemainingCertificateMessage(null, false);
         });
      }
   }

   protected void updateRemainingCertificateMessage(ZonedDateTime expirationDate, boolean isSwsm) {
      Long remainingDays = expirationDate != null ? LocalDate.now().until(expirationDate.toLocalDate(), ChronoUnit.DAYS) : null;
      String message = null;
      if (remainingDays != null) {
         if (remainingDays < 0L) {
            message = this.textProperties.certificateExpired().get();
         } else if (remainingDays <= (isSwsm ? 14 : 90)) {
            message = MessageFormat.format(this.textProperties.certificateWarning().get(), remainingDays);
         }
      }

      this.remainingCertificateMessage.set(message);
   }

   void updateIssueFileVersion() {
      this.getParticipant().getBus().rpcSync(GetCurrentIssueDetailsVersion.INSTANCE).handle(err -> {
         LOGGER.error("Error getting issue texts versions.");
         this.updateIssueFileVersion(null);
      }, this::updateIssueFileVersion);
   }

   void updateIssueFileVersion(Semver version) {
      this.uiExecutor.execute(() -> {
         this.issueFileVersionNameProperty.setValue(Objects.toString(version, "?.?.?"));
         LOGGER.info("Current issue texts version is '{}'", version);
      });
   }

   public void lastTestCheckSuccess() {
      this.testResultProperty
         .addListener((observable, oldValue, newValue) -> this.uiExecutor.execute(() -> this.connectionTextProperty.set(this.testResultToText(newValue))));
      this.connectionTextProperty.set(this.testResultToText(this.testResultProperty.get()));
   }

   private String testResultToText(BaseSettingsViewModel.ConnectionTestResult testResult) {
      if (testResult == null) {
         return null;
      }

      return switch (testResult) {
         case SUCCESS -> this.textProperties.successfulVisibleProperty().get();
         case NO_INTERNET -> this.textProperties.connectionTestNoInternet().get();
         case OBC_DOWN -> this.textProperties.connectionTestBoschServerNotReachable().get();
         case ERROR -> this.textProperties.notSuccessfulVisibleProperty().get();
         case TEST_IN_PROGRESS -> this.textProperties.connectionTestInProgress().get();
      };
   }

   public void fillDropDowns(BaseSettingsText textProperties) {
      this.unitOfMeasureProperty.itemsProperty().setValue(FXCollections.observableList(List.of(UnitSystem.values())));
      this.unitOfMeasureProperty.labelTextProperty().bind(textProperties.unitOfMeasure());
      BaseSettingsViewModel.UnitSystemProperties unitSystemProperties = this.propertiesFactory.create(BaseSettingsViewModel.UnitSystemProperties.class);
      this.unitOfMeasureProperty.setItemTranslator(unitSystemProperties::translate);
      this.temperatureProperty.itemsProperty().setValue(FXCollections.observableList(List.of(TemperatureUnit.values())));
      this.temperatureProperty.labelTextProperty().bind(textProperties.temperature());
      BaseSettingsViewModel.TemperatureUnitProperties temperatureUnitProperties = this.propertiesFactory
         .create(BaseSettingsViewModel.TemperatureUnitProperties.class);
      this.temperatureProperty.setItemTranslator(temperatureUnitProperties::translate);
      this.languageProperty.itemsProperty().setValue(FXCollections.observableList(List.of(BdLanguage.values())));
      this.languageProperty.labelTextProperty().bind(textProperties.language());
      this.languageProperty
         .setItemTranslator(lang -> Bindings.createStringBinding(() -> lang != null ? lang.getNameI18n(lang) : "", this.language.selectedLanguageProperty()));
   }

   public StringProperty getConnectionTextProperty() {
      return this.connectionTextProperty;
   }

   public ObjectProperty<BaseSettingsViewModel.ConnectionTestResult> getTestResultProperty() {
      return this.testResultProperty;
   }

   public StringProperty getVersionNameProperty() {
      return this.versionNameProperty;
   }

   public StringProperty getIssueFileVersionNameProperty() {
      return this.issueFileVersionNameProperty;
   }

   public StringProperty versionAndUpdateProperty() {
      return this.versionAndUpdateProperty;
   }

   void updateLastCloudReachableCheckTimeStamp() {
      this.lastCloudReachableCheckTimeStamp = LocalDateTime.now();
      this.updateLastCloudReachableCheckTimeStamp(this.lastCloudReachableCheckTimeStamp);
   }

   void updateLastCloudReachableCheckTimeStamp(LocalDateTime dateTime) {
      if (dateTime != null) {
         this.dateTimeProperty.setValue(this.bdFormatter.formatDateTime(dateTime.atZone(ZoneId.systemDefault()), FormatStyle.SHORT));
      }
   }

   public StringProperty getDateTimeProperty() {
      return this.dateTimeProperty;
   }

   public BdLabelTextProperty getProxyAddressNameProperty() {
      return this.proxyAddressNameProperty;
   }

   public BdLabelTextProperty getProxyPortNameProperty() {
      return this.proxyPortNameProperty;
   }

   public BdLabelTextProperty getProxyUserNameProperty() {
      return this.proxyUserNameProperty;
   }

   public BdLabelPasswordTextProperty getProxyPasswordProperty() {
      return this.proxyPasswordProperty;
   }

   public BdDropDownProperty<UnitSystem> getUnitOfMeasureProperty() {
      return this.unitOfMeasureProperty;
   }

   public BdDropDownProperty<TemperatureUnit> getTemperatureProperty() {
      return this.temperatureProperty;
   }

   public BdDropDownProperty<BdLanguage> getLanguageProperty() {
      return this.languageProperty;
   }

   public BdSwitchProperty getAutomaticOptionSwitchProperty() {
      return this.automaticOptionSwitchProperty;
   }

   public StringProperty remainingCertificateMessageProperty() {
      return this.remainingCertificateMessage;
   }

   public BooleanProperty recommendToolRestartPanelVisibleProperty() {
      return this.recommendToolRestartPanelVisibleProperty;
   }

   public BooleanProperty getIsIbdProperty() {
      return this.isIbdProperty;
   }

   public BooleanProperty isSwsmProperty() {
      return this.isSwsmProperty;
   }

   public void setRemainingCertificateMessage(String remainingCertificateMessage) {
      this.remainingCertificateMessage.set(remainingCertificateMessage);
   }

   @Override
   public void onSave() {
      RoleType currentRole = this.getCurrentRole();
      if (currentRole != null && currentRole.isIbd()) {
         this.settings.put(Setting.StartupToDiagnostic, this.automaticOptionSwitchProperty.selectedProperty().getValue());
      }

      this.settings.put(Setting.UnitSystem, this.unitOfMeasureProperty.valueProperty().get());
      this.settings.put(Setting.TemperatureUnit, this.temperatureProperty.valueProperty().get());
      this.settings.put(Setting.Language, this.languageProperty.valueProperty().get());
      String username = this.proxyUserNameProperty.textProperty().get();
      String pw = this.proxyPasswordProperty.textProperty().get();
      Credentials credentials = Proxy.mkCredentials(username, pw);
      this.bus
         .rpcSync(
            SetState.INSTANCE,
            new ProxyState(
               this.defaultProxySelectorProvider,
               this.determineProxyMode(),
               this.proxyAddressNameProperty.textProperty().get(),
               Ints.tryParse(this.proxyPortNameProperty.textProperty().get()),
               credentials
            )
         )
         .handleLeft(EitherUtils.log(LOGGER, "Error setting proxy settings"));
      this.reloadProxySettings();
   }

   private ProxyMode determineProxyMode() {
      ProxyMode mode = ProxyMode.DISABLE;
      if (this.systemProxyRadioButtonProperty.selectedProperty().get()) {
         mode = ProxyMode.SYSTEM;
      } else if (this.manuelProxyRadioButtonProperty.selectedProperty().get()) {
         mode = ProxyMode.CUSTOM;
      }

      return mode;
   }

   protected void reloadProxySettings() {
      this.proxyState = this.bus.read(State.INSTANCE);
      this.setRadioButtonPropertySelection(this.proxyState == null ? ProxyMode.DISABLE : this.proxyState.getProxyMode());
      this.emptyOrFillProxyTextfieldsBasedOnSelection();
   }

   private void emptyProxySettingsTexts() {
      this.proxyAddressNameProperty.textProperty().set("");
      this.proxyPortNameProperty.textProperty().set("");
      this.proxyUserNameProperty.textProperty().set(null);
      this.proxyPasswordProperty.textProperty().set(null);
   }

   private void fillCustomProxySettingsTexts() {
      ProxyState state = this.proxyState;
      if (state != null) {
         this.proxyAddressNameProperty.textProperty().set(Objects.requireNonNullElse(state.getCustomProxyAddress(), ""));
         this.proxyPortNameProperty.textProperty().set(Objects.toString(state.getCustomProxyPort(), ""));
      } else {
         this.proxyAddressNameProperty.textProperty().set("");
         this.proxyPortNameProperty.textProperty().set("");
      }

      Credentials creds = this.proxyState == null ? null : this.proxyState.getCustomCredentials();
      if (creds != null) {
         this.proxyUserNameProperty.textProperty().set(creds.getUsername());
         this.proxyPasswordProperty.textProperty().set(String.valueOf(creds.getPassword()));
      } else {
         this.proxyUserNameProperty.textProperty().set(null);
         this.proxyPasswordProperty.textProperty().set(null);
      }
   }

   private void setRadioButtonPropertySelection(ProxyMode proxyMode) {
      switch (proxyMode) {
         case SYSTEM:
            this.systemProxyRadioButtonProperty.selectedProperty().set(true);
            break;
         case CUSTOM:
            this.manuelProxyRadioButtonProperty.selectedProperty().set(true);
            break;
         case DISABLE:
            this.noProxyRadioButtonProperty.selectedProperty().set(true);
      }
   }

   @Override
   public void onCancel() {
      RoleType currentRole = this.getCurrentRole();
      if (currentRole != null && currentRole.isIbd()) {
         this.automaticOptionSwitchProperty.selectedProperty().set(this.settings.get(Setting.StartupToDiagnostic));
      }

      this.unitOfMeasureProperty.valueProperty().set(this.settings.get(Setting.UnitSystem));
      this.temperatureProperty.valueProperty().set(this.settings.get(Setting.TemperatureUnit));
      this.languageProperty.valueProperty().set(this.settings.get(Setting.Language));
      this.reloadProxySettings();
   }

   public void performConnectionTest() {
      this.updateTestResultAndTimestamp(BaseSettingsViewModel.ConnectionTestResult.TEST_IN_PROGRESS);
      this.bus.rpcAsync(GetObcStatus.INSTANCE, Unit.INSTANCE, (Consumer<Either<ErrorResult, ObcStatus>>) result -> this.uiExecutor.execute(() -> result.handle(err -> {
         LOGGER.warn("Could not determine online state: {}", err);
         this.updateTestResultAndTimestamp(BaseSettingsViewModel.ConnectionTestResult.ERROR);
      }, this::handleObcState)));
   }

   private void handleObcState(ObcStatus obcStatus) {
      LOGGER.debug("OBC state: {}", obcStatus);
      switch (obcStatus) {
         case DOWN:
         case SERVER_ERROR:
         case TIMEOUT_BUT_ONLINE:
            this.updateTestResultAndTimestamp(BaseSettingsViewModel.ConnectionTestResult.OBC_DOWN);
            break;
         case CLIENT_ERROR:
         case TIMEOUT_AND_OFFLINE:
            this.updateTestResultAndTimestamp(BaseSettingsViewModel.ConnectionTestResult.NO_INTERNET);
            break;
         case UP:
            this.updateTestResultAndTimestamp(BaseSettingsViewModel.ConnectionTestResult.SUCCESS);
      }
   }

   private void updateTestResultAndTimestamp(BaseSettingsViewModel.ConnectionTestResult result) {
      this.testResultProperty.setValue(result);
      this.updateLastCloudReachableCheckTimeStamp();
   }

   private void emptyOrFillProxyTextfieldsBasedOnSelection() {
      if (this.systemProxyRadioButtonProperty.selectedProperty().get()) {
         this.emptyProxySettingsTexts();
      } else {
         this.fillCustomProxySettingsTexts();
      }
   }

   public void onOpenUpdateManagerClicked() {
      if (this.getCurrentRole() == RoleType.IBD) {
         this.userActionEventPublisher.publishEvent(MenuItem.TOOL_UPDATE);
      }
   }

   public void renewCertificateClicked() {
      LOGGER.info("certificate renew button clicked!");
      BdPopupControl<CompletableFuture<CertificateRenewalResult>> popup = this.popupProvider
         .getCertificateRenewal(resultFuture -> resultFuture.whenComplete((renewalResult, t) -> {
            if (renewalResult == CertificateRenewalResult.RENEWED) {
               this.handleRoleChange(this.getParticipant().getBus().read(CurrentRole.INSTANCE));
               this.handleRenewCertPermissionChange(null, this.baseSettingsModel.getMayRenewCertificate().get());
            }
         }));
      popup.show();
   }

   private void handleProxyNameValueChange(String newValue) {
      if (!this.isValidPortName(newValue) && !this.systemProxyRadioButtonProperty.selectedProperty().get()) {
         this.getProxyAddressNameProperty().errorTextProperty().bind(this.textProperties.proxyNameInvalid());
      } else {
         this.getProxyAddressNameProperty().errorTextProperty().unbind();
         this.getProxyAddressNameProperty().errorTextProperty().setValue((String)null);
      }
   }

   private boolean isValidPortName(String portName) {
      return portName != null && !portName.isBlank() && !portName.contains(" ") && !portName.contains("\t");
   }

   private void handleProxyPortNumberValueChange(String newValue) {
      if (!this.isValidPortNumber(newValue) && !this.systemProxyRadioButtonProperty.selectedProperty().get()) {
         this.getProxyPortNameProperty().errorTextProperty().bind(this.textProperties.proxyPortInvalid());
      } else {
         this.getProxyPortNameProperty().errorTextProperty().unbind();
         this.getProxyPortNameProperty().errorTextProperty().setValue((String)null);
      }
   }

   private boolean isValidPortNumber(String portNumber) {
      try {
         int port = Integer.parseInt(portNumber);
         return port >= 0 && port <= 65535;
      } catch (NumberFormatException e) {
         return false;
      }
   }

   private RoleType getCurrentRole() {
      return this.getParticipant().getBus().read(CurrentRole.INSTANCE);
   }

   protected BdButtonProperty getUpdateToolButtonProperty() {
      return this.updateToolButtonProperty;
   }

   protected BdButtonProperty getRenewCertificateButtonProperty() {
      return this.renewCertificateButtonProperty;
   }

   protected BooleanProperty getMayRenewCertificateProperty() {
      return this.baseSettingsModel.getMayRenewCertificate();
   }

   protected ListProperty<DetailBundle> securityModuleDetailBundlesProperty() {
      return this.securityModuleDetailBundlesProperty;
   }

   enum ConnectionTestResult {
      SUCCESS,
      NO_INTERNET,
      OBC_DOWN,
      ERROR,
      TEST_IN_PROGRESS;
   }

   @Bundle(tag = "enum", prefix = "BaseSettings")
   public interface TemperatureUnitProperties extends EnumProperties<TemperatureUnit> {
   }

   @Bundle(tag = "enum", prefix = "BaseSettings")
   public interface UnitSystemProperties extends EnumProperties<UnitSystem> {
   }
}
