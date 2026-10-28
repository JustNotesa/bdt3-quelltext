package com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.control.datepicker.label.BdDatePickerLabelViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.serviceinterval.FocusRequestField;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KilometerMilesUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.serviceinterval.viewelement.ServiceintervalViewElementViewModel;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.google.common.util.concurrent.Runnables;
import java.time.Duration;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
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
import javafx.util.converter.NumberStringConverter;
import javax.inject.Inject;
import org.apache.commons.lang3.math.NumberUtils;
import org.jetbrains.annotations.NotNull;

public class ServiceIntervalPopupViewModel implements BdViewModel {
   private static final double DIVISOR = 1000.0;
   private final ObjectProperty<FocusRequestField> focusRequestProperty = new SimpleObjectProperty<>(FocusRequestField.DATE_INPUT_FIELD);
   private final ChangeListener<?> recalculateIsValidListener = (observable, oldValue, newValue) -> this.validateCurrentDateValid();
   private BdDatePickerLabelViewModel bdDatePickerLabelModel;
   private final StringProperty datePickerFormattedValueOutput = new SimpleStringProperty();
   private final StringProperty datePickerFormattedValueInput = new SimpleStringProperty();
   private final ObjectProperty<LocalDate> invalidateOnProperty = new SimpleObjectProperty<>();
   private final BooleanProperty isCurrentSelectedDateValid = new SimpleBooleanProperty();
   private final ObjectProperty<LocalDate> enabledFromProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<LocalDate> selectedValueProperty = new SimpleObjectProperty<>();
   private final StringProperty daysNextServiceDeltaProperty = new SimpleStringProperty();
   private final StringProperty distanceNextServiceDeltaProperty = new SimpleStringProperty("");
   private final LongProperty meterNextServiceProperty = new SimpleLongProperty();
   private final BooleanProperty serviceAtDistanceTxtVisibility = new SimpleBooleanProperty(false);
   private final LongProperty meterCurrentProperty = new SimpleLongProperty();
   private final BooleanProperty kmInputValidProperty = new SimpleBooleanProperty();
   private final BooleanProperty daysInputValidProperty = new SimpleBooleanProperty();
   private final BooleanProperty saveButtonDisableProperty = new SimpleBooleanProperty();
   private final StringBinding currentKilometres;
   private final StringBinding nextServiceKilometres;
   private final BooleanBinding serviceAtDistanceTxtInvalid;
   private final ServiceIntervalPopupTexts i18Texts;
   private Runnable saveAction = Runnables.doNothing();
   private Runnable cancelAction = Runnables.doNothing();
   private final StringBinding inDistance;
   @Inject
   private DateValidator dateValidator;

   public ObjectProperty<FocusRequestField> focusRequestProperty() {
      return this.focusRequestProperty;
   }

   public StringBinding getCurrentKilometres() {
      return this.currentKilometres;
   }

   public StringBinding getNextServiceKilometres() {
      return this.nextServiceKilometres;
   }

   public LongProperty getMeterCurrentProperty() {
      return this.meterCurrentProperty;
   }

   public BooleanProperty getServiceAtDistanceTxtVisibility() {
      return this.serviceAtDistanceTxtVisibility;
   }

   public BooleanBinding getServiceAtDistanceTxtInvalid() {
      return this.serviceAtDistanceTxtInvalid;
   }

   public StringProperty getDistanceNextServiceDeltaProperty() {
      return this.distanceNextServiceDeltaProperty;
   }

   public StringProperty daysNextServiceDeltaProperty() {
      return this.daysNextServiceDeltaProperty;
   }

   public LongProperty meterNextServiceProperty() {
      return this.meterNextServiceProperty;
   }

   public BooleanProperty saveButtonDisableProperty() {
      return this.saveButtonDisableProperty;
   }

   public BooleanProperty kmInputValidProperty() {
      return this.kmInputValidProperty;
   }

   public BooleanProperty daysInputValidProperty() {
      return this.daysInputValidProperty;
   }

   public void save() {
      this.saveAction.run();
   }

   public void cancel() {
      this.cancelAction.run();
   }

   public void setSaveAction(Runnable saveAction) {
      this.saveAction = saveAction;
   }

   public void setCancelAction(Runnable cancelAction) {
      this.cancelAction = cancelAction;
   }

   @Inject
   public ServiceIntervalPopupViewModel(
      BdPropertiesFactory propertiesFactory,
      LanguageWrapper language,
      KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper,
      ServiceintervalViewElementViewModel serviceintervalViewElementViewModel
   ) {
      this.inDistance = serviceintervalViewElementViewModel.inDistance();
      this.i18Texts = propertiesFactory.createTextProperties(ServiceIntervalPopupTexts.class);
      this.currentKilometres = kilometerMilesUnitSystemWrapper.getFormattedLongBinding(this.meterCurrentProperty.asObject(), 1000.0, "");
      this.nextServiceKilometres = kilometerMilesUnitSystemWrapper.getFormattedLongBinding(this.meterNextServiceProperty.asObject(), 1000.0, "");
      this.invalidateOnProperty.addListener(this.getRecalculateIsValidListener());
      this.selectedValueProperty.addListener(this.getRecalculateIsValidListener());
      language.selectedLanguageProperty().addListener(this.getRecalculateIsValidListener());
      this.saveButtonDisableProperty.bind(this.kmInputValidProperty.not().or(this.daysInputValidProperty.not()));
      this.daysNextServiceDeltaProperty.addListener((observable, oldValue, newValue) -> {
         if (NumberUtils.isParsable(newValue)) {
            Integer offset = Integer.parseInt(newValue);
            if (offset > 0) {
               this.selectedValueProperty.setValue(LocalDate.now().plus(offset.intValue(), ChronoUnit.DAYS));
            }
         } else {
            this.selectedValueProperty.setValue(null);
         }
      });
      this.serviceAtDistanceTxtInvalid = Bindings.createBooleanBinding(
         () -> this.meterNextServiceProperty.get() <= this.meterCurrentProperty.get(), this.meterNextServiceProperty, this.meterCurrentProperty
      );
      this.distanceNextServiceDeltaProperty
         .addListener((observable, oldValue, newValue) -> this.updateMeterNextService(kilometerMilesUnitSystemWrapper, newValue));
      this.kmInputValidProperty
         .addListener((o, ov, nv) -> this.updateMeterNextService(kilometerMilesUnitSystemWrapper, this.distanceNextServiceDeltaProperty.get()));
   }

   private void updateMeterNextService(KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper, String distanceNextServiceDelta) {
      distanceNextServiceDelta = distanceNextServiceDelta.replace(",", ".");
      if (this.kmInputValidProperty.get() && NumberUtils.isParsable(distanceNextServiceDelta)) {
         Long serviceIntervalDistance = this.convertServiceIntervalInput(kilometerMilesUnitSystemWrapper, distanceNextServiceDelta);
         this.meterNextServiceProperty.set(Math.addExact(this.meterCurrentProperty.get(), serviceIntervalDistance));
         this.serviceAtDistanceTxtVisibility.setValue(true);
      } else {
         this.serviceAtDistanceTxtVisibility.setValue(false);
         this.meterNextServiceProperty.set(0L);
      }
   }

   public void setBdDatePickerLabelModel(BdDatePickerLabelViewModel bdDatePickerLabelModel) {
      this.bdDatePickerLabelModel = bdDatePickerLabelModel;
      this.init(bdDatePickerLabelModel);
   }

   public ServiceIntervalPopupTexts getI18Texts() {
      return this.i18Texts;
   }

   public StringBinding getInDistance() {
      return this.inDistance;
   }

   public StringProperty getDatePickerFormattedValueOutput() {
      return this.datePickerFormattedValueOutput;
   }

   public StringProperty getDatePickerFormattedValueInput() {
      return this.datePickerFormattedValueInput;
   }

   public ObjectProperty<LocalDate> invalidateOnProperty() {
      return this.invalidateOnProperty;
   }

   public ObjectProperty<LocalDate> selectedValueProperty() {
      return this.selectedValueProperty;
   }

   public ReadOnlyBooleanProperty isCurrentSelectedDateValidProperty() {
      return this.isCurrentSelectedDateValid;
   }

   public ObjectProperty<LocalDate> enabledFromProperty() {
      return this.enabledFromProperty;
   }

   public BdDatePickerLabelViewModel getBdDatePickerLabelModel() {
      return this.bdDatePickerLabelModel;
   }

   private void init(BdDatePickerLabelViewModel bdDatePickerLabelModel) {
      bdDatePickerLabelModel.dateValidProperty().bind(this.isCurrentSelectedDateValid);
      this.addListeners(bdDatePickerLabelModel);
   }

   private void addListeners(BdDatePickerLabelViewModel bdDatePickerLabelModel) {
      this.datePickerFormattedValueOutput.addListener((observable, oldValue, newValue) -> bdDatePickerLabelModel.textFieldText().set(newValue));
      bdDatePickerLabelModel.textEntered().addListener((observable, oldValue, newValue) -> this.datePickerFormattedValueInput.set(newValue));
      bdDatePickerLabelModel.shownTextProperty().addListener(this.getRecalculateIsValidListener());
   }

   @NotNull
   private Long convertServiceIntervalInput(KilometerMilesUnitSystemWrapper kilometerMilesUnitSystemWrapper, String newValue) {
      NumberStringConverter fromDelegate = new NumberStringConverter(Locale.ENGLISH, "#.##");
      Number km = fromDelegate.fromString(newValue);
      Long serviceIntervalDistance = Math.round(1000.0 * km.doubleValue());
      if (UnitSystem.IMPERIAL.equals(kilometerMilesUnitSystemWrapper.get())) {
         serviceIntervalDistance = (long)kilometerMilesUnitSystemWrapper.convertToInternal(serviceIntervalDistance.longValue());
      }

      return serviceIntervalDistance;
   }

   private boolean isEqualSelectedDate(LocalDate date) {
      return this.selectedValueProperty.get() != null && date != null && this.selectedValueProperty.get().equals(date);
   }

   private boolean isEqualNow(LocalDate date) {
      return date != null && date.equals(LocalDate.now());
   }

   public boolean isBefore(LocalDate date) {
      return date != null && date.isBefore(LocalDate.now());
   }

   private void validateCurrentDateValid() {
      this.isCurrentSelectedDateValid
         .setValue(
            !this.isEqualSelectedDate(this.invalidateOnProperty.get())
               && !this.isBefore(this.selectedValueProperty.get())
               && !this.isEqualNow(this.selectedValueProperty.get())
               && this.dateValidator.isValid(this.getBdDatePickerLabelModel().getShownText())
         );
      this.updateDaysLabel();
   }

   private void updateDaysLabel() {
      if (this.selectedValueProperty.get() == null) {
         this.daysNextServiceDeltaProperty.set(null);
      } else {
         this.daysNextServiceDeltaProperty
            .set(String.valueOf(Duration.between(LocalDate.now().atStartOfDay(), this.selectedValueProperty.get().atStartOfDay()).toDays()));
      }
   }

   private <T> ChangeListener<T> getRecalculateIsValidListener() {
      return new WeakChangeListener<>((ChangeListener<T>)this.recalculateIsValidListener);
   }
}
