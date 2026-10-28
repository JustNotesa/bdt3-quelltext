package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.viewelement;

import com.bosch.ebike.bes3.messagebus.ServiceDue;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.ServiceDue.Builder;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.base.ControlCollapse;
import com.bosch.ebike.diagnostic.base.ui.control.base.property.ControlCollapseProperty;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.ControlFactory;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.internal.BdDatePickerInternal;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.FocusRequestField;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.PopupResultSet;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.ServiceIntervalPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.google.inject.Singleton;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.FormatStyle;
import java.util.Objects;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.LongProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.WeakChangeListener;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ServiceintervalViewElementViewModel implements BdViewModel, ControlCollapse {
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceintervalViewElementViewModel.class);
   private final ServiceintervalViewElementViewTexts i18Texts;
   private final ObjectProperty<Long> daysNextServiceDeltaProperty = new SimpleObjectProperty<>();
   private final LongProperty meterNextServiceProperty = new SimpleLongProperty();
   private final LongProperty meterCurrentProperty = new SimpleLongProperty();
   private final ObjectProperty<Long> meterDistanceNextServiceDeltaProperty = new SimpleObjectProperty<>();
   private final ControlCollapseProperty controlCollapseProperty = new ControlCollapseProperty();
   private final ChangeListener<LocalDate> datePickerValueListener = (observable, oldValue, newValue) -> this.convertDateToI18NString(newValue);
   private BdDatePickerInternal datePicker;
   private final StringProperty datePickerFormattedValueOutput = new SimpleStringProperty();
   private final BooleanBinding isIntervalSet;
   private final Consumer<PopupResultSet> serviceIntervalPopupConsumer;
   private final ServiceIntervalPopupProvider popupProvider;
   private final ObjectProperty<FocusRequestField> focusRequestFieldProperty = new SimpleObjectProperty<>();
   private final BooleanProperty isManaged = new SimpleBooleanProperty();
   private final BooleanProperty disabled = new SimpleBooleanProperty(false);
   private final UiParticipantMixin participant;
   private StringBinding inDistance = null;
   private final LanguageWrapper languageWrapper;
   @Inject
   private KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper;
   @Inject
   private BdFormatter formatter;
   @Inject
   private UIExecutor uiExecutor;

   protected BooleanProperty managedProperty() {
      return this.isManaged;
   }

   @Inject
   public ServiceintervalViewElementViewModel(
      BdPropertiesFactory propertiesFactory,
      ControlFactory controlFactory,
      ServiceIntervalPopupProvider popupProvider,
      UiParticipantMixin participant,
      LanguageWrapper language
   ) {
      this.popupProvider = popupProvider;
      this.languageWrapper = language;
      this.participant = participant;
      this.datePicker = controlFactory.createBdDatePickerInternal();
      ChangeListener<BdLanguage> languageChangeListener = (o, ov, nv) -> this.onLanguageChanged(controlFactory);
      language.selectedLanguageProperty().addListener(new WeakChangeListener<>(languageChangeListener));
      this.isIntervalSet = Bindings.createBooleanBinding(
         () -> Objects.nonNull(this.daysNextServiceDeltaProperty.get()) || Objects.nonNull(this.meterDistanceNextServiceDeltaProperty.get()),
         this.daysNextServiceDeltaProperty,
         this.meterDistanceNextServiceDeltaProperty
      );
      this.addListener(this.datePicker);
      this.i18Texts = propertiesFactory.createTextProperties(ServiceintervalViewElementViewTexts.class);
      this.serviceIntervalPopupConsumer = popupResultSet -> {
         if (popupResultSet != null) {
            this.saveToBike(popupResultSet);
         }

         participant.unsubscribeAllFromDataPoint(RemoteControl.INSTANCE.getDataPoints().getConnectedState());
      };
      ListenerHandle.<Boolean>createReadableFor(
            this.managedProperty(),
            newValue -> {
               if (Boolean.TRUE.equals(newValue)) {
                  participant.subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getServiceDue(), this::updateServiceDue);
                  participant.subscribeToDataPointAndReadFromUi(DriveUnit.INSTANCE.getDataPoints().getOdometer(), this::updateOdometer);
                  participant.subscribeToDataPointAndReadFromUi(
                     DriveUnit.INSTANCE.getDataPoints().getComponentConnectedAndFullyReadOut(), connected -> this.disabled.set(!Boolean.TRUE.equals(connected))
                  );
               } else {
                  participant.unsubscribeAllFromDataPoint(RemoteControl.INSTANCE.getDataPoints().getServiceDue());
                  participant.unsubscribeAllFromDataPoint(DriveUnit.INSTANCE.getDataPoints().getOdometer());
                  participant.unsubscribeAllFromDataPoint(DriveUnit.INSTANCE.getDataPoints().getComponentConnectedAndFullyReadOut());
               }
            }
         )
         .readAndSubscribe();
      ListenerHandle.createReadableFor(this.meterNextServiceProperty, this::calculateNextServiceDelta).subscribe();
      ListenerHandle.createReadableFor(this.meterCurrentProperty, this::calculateNextServiceDelta).subscribe();
      this.calculateNextServiceDelta();
   }

   private Bus getBus() {
      return this.participant.getBus();
   }

   private void onLanguageChanged(ControlFactory controlFactory) {
      this.removeListener(this.datePicker);
      LocalDate selectedDate = this.datePicker.getValue();
      this.datePicker = controlFactory.createBdDatePickerInternal();
      this.addListener(this.datePicker);
      this.setServiceDueDateUpdateDaysLabel(selectedDate);
   }

   private void addListener(BdDatePickerInternal datePicker) {
      datePicker.valueProperty().addListener(this.datePickerValueListener);
   }

   private void removeListener(BdDatePickerInternal datePicker) {
      datePicker.valueProperty().removeListener(this.datePickerValueListener);
   }

   private void convertDateToI18NString(LocalDate newValue) {
      if (Objects.isNull(newValue)) {
         this.datePickerFormattedValueOutput.set("");
      } else {
         String formattedDate = this.formatter.localizeDate(newValue.atStartOfDay(ZoneId.systemDefault()), FormatStyle.SHORT).get();
         this.datePickerFormattedValueOutput.set(formattedDate);
      }
   }

   private void updateDaysLabel() {
      if (this.datePicker.getValue() == null) {
         this.daysNextServiceDeltaProperty.set(null);
      } else {
         this.daysNextServiceDeltaProperty.set(Duration.between(LocalDate.now().atStartOfDay(), this.datePicker.getValue().atStartOfDay()).toDays());
      }
   }

   public ServiceintervalViewElementViewTexts getI18Texts() {
      return this.i18Texts;
   }

   public StringBinding inDistance() {
      if (Objects.isNull(this.inDistance)) {
         this.inDistance = Bindings.createStringBinding(
            () -> UnitSystem.IMPERIAL.equals(this.kilometerMilesUnitSystemWrapper.get()) ? this.i18Texts.miles().get() : this.i18Texts.kilometers().get(),
            this.languageWrapper.selectedLanguageProperty(),
            this.kilometerMilesUnitSystemWrapper
         );
      }

      return this.inDistance;
   }

   public ObjectProperty<Long> daysNextServiceDeltaProperty() {
      return this.daysNextServiceDeltaProperty;
   }

   public ObjectProperty<Long> meterDistanceNextServiceDeltaProperty() {
      return this.meterDistanceNextServiceDeltaProperty;
   }

   public LongProperty meterCurrentProperty() {
      return this.meterCurrentProperty;
   }

   public StringBinding visualDistanceNextServiceDeltaBinding() {
      return this.kilometerMilesUnitSystemWrapper.getFormattedLongBinding(this.meterDistanceNextServiceDeltaProperty, 1000.0, "");
   }

   public StringBinding visualDistanceNextServiceDeltaWithoutUnitBinding() {
      return this.kilometerMilesUnitSystemWrapper.getFormattedLongWithoutUnitBinding(this.meterDistanceNextServiceDeltaProperty, 1000.0, "");
   }

   public StringProperty datePickerFormattedValueOutput() {
      return this.datePickerFormattedValueOutput;
   }

   public LocalDate getServiceDueDate() {
      return this.datePicker.getValue();
   }

   public void setServiceDueDateUpdateDaysLabel(LocalDate serviceDueDate) {
      this.datePicker.setValue(serviceDueDate);
      this.updateDaysLabel();
   }

   public void clearOdometer() {
      this.meterCurrentProperty.set(0L);
   }

   public void clearServiceDue() {
      this.setServiceDueDateUpdateDaysLabel(null);
      this.daysNextServiceDeltaProperty.set(null);
      this.meterDistanceNextServiceDeltaProperty.set(null);
      this.meterNextServiceProperty.set(0L);
   }

   public void createServiceIntervalPopupAndShow() {
      BdPopupControl<PopupResultSet> serviceIntervalPopup = this.popupProvider
         .getServiceInterval(
            this.serviceIntervalPopupConsumer,
            this.getServiceDueDate(),
            this.visualDistanceNextServiceDeltaWithoutUnitBinding().get(),
            this.meterCurrentProperty.get(),
            this.meterNextServiceProperty.get(),
            this.focusRequestFieldProperty.get()
         );
      serviceIntervalPopup.show();
      this.participant.subscribeToDataPointFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), connected -> {
         if (connected != EConnectedState.APPLICATION) {
            serviceIntervalPopup.close(null);
         }
      });
   }

   private void calculateNextServiceDelta() {
      if (this.meterNextServiceProperty.get() > 0L) {
         this.meterDistanceNextServiceDeltaProperty.set(Math.subtractExact(this.meterNextServiceProperty.get(), this.meterCurrentProperty.get()));
      } else {
         this.meterDistanceNextServiceDeltaProperty.set(null);
      }
   }

   private Long readOdomoterDu() {
      return this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getOdometer());
   }

   private void setFieldsFrom(ServiceDue serviceDueMessage) {
      if (serviceDueMessage != null) {
         this.meterNextServiceProperty.set(serviceDueMessage.getOdometer());
         if (serviceDueMessage.hasTimestamp()) {
            Timestamp timestamp = serviceDueMessage.getTimestamp();
            this.setServiceDueDateUpdateDaysLabel(this.toLocalDate(timestamp));
         } else {
            this.setServiceDueDateUpdateDaysLabel(null);
         }
      }
   }

   private LocalDate toLocalDate(Timestamp timestamp) {
      return timestamp == null ? LocalDate.EPOCH : LocalDate.ofInstant(Instant.ofEpochSecond(timestamp.getValue()), ZoneId.systemDefault());
   }

   private Timestamp toTimeStamp(LocalDate localDate) {
      return Timestamp.newBuilder().setValue(localDate.atStartOfDay(ZoneId.systemDefault()).toEpochSecond()).build();
   }

   private void saveToBike(PopupResultSet popupResultSet) {
      ServiceDue message = this.convertFrom(popupResultSet);
      this.writeToBus(message);
   }

   private void writeToBus(ServiceDue message) {
      this.getBus().rpcSync(RemoteControl.INSTANCE.getDataPoints().getServiceDue().getSet(), message).handleLeft(this::showSetServiceDueErrorPopup);
   }

   private void showSetServiceDueErrorPopup(ErrorResult error) {
      EitherUtils.log(LOGGER, error, "Error writing service due");
      BdPopupControl<Void> popup = this.popupProvider.getServiceDueError();
      popup.show();
   }

   public ServiceDue convertFrom(PopupResultSet popupResultSet) {
      Builder builder = ServiceDue.newBuilder();
      Long odometerDelta = popupResultSet.getMeterDelta();
      Long odometerDu = this.readOdomoterDu();
      if (odometerDelta != null && odometerDu != null) {
         int newServiceOdometer = Math.addExact(odometerDu.intValue(), odometerDelta.intValue());
         builder.setOdometer(newServiceOdometer);
      }

      if (popupResultSet.getLocalDate() != null) {
         builder.setTimestamp(this.toTimeStamp(popupResultSet.getLocalDate()));
      }

      return builder.build();
   }

   public Consumer<PopupResultSet> getServiceIntervalPopupConsumer() {
      return this.serviceIntervalPopupConsumer;
   }

   public BooleanBinding isServiceIntervalSet() {
      return this.isIntervalSet;
   }

   public ObjectProperty<FocusRequestField> getFocusRequestFieldProperty() {
      return this.focusRequestFieldProperty;
   }

   private void updateServiceDue(ServiceDue serviceDue) {
      this.uiExecutor.execute(() -> {
         this.clearServiceDue();
         this.setFieldsFrom(serviceDue);
      });
   }

   private void updateOdometer(Long odometer) {
      this.uiExecutor.execute(() -> {
         if (Objects.isNull(odometer)) {
            this.clearOdometer();
         } else {
            if (odometer != this.meterCurrentProperty.get()) {
               this.meterCurrentProperty.setValue(odometer);
            }
         }
      });
   }

   @Override
   public BooleanProperty collapseProperty() {
      return this.controlCollapseProperty.collapseProperty();
   }

   @Override
   public void setCollapse(boolean collapse) {
      this.collapseProperty().set(collapse);
   }

   @Override
   public boolean getCollapse() {
      return this.collapseProperty().get();
   }

   @Override
   public ReadOnlyBooleanProperty collapsedProperty() {
      return this.controlCollapseProperty.collapsedProperty();
   }

   @Override
   public boolean isCollapsed() {
      return this.collapseProperty().get();
   }

   public boolean getDisabled() {
      return this.disabled.get();
   }

   public BooleanProperty disabledProperty() {
      return this.disabled;
   }

   public void setDisabled(boolean disabled) {
      this.disabled.set(disabled);
   }
}
