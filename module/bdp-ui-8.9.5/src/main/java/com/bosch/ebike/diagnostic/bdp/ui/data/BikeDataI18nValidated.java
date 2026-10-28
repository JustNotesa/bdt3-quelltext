package com.bosch.ebike.diagnostic.bdp.ui.data;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.contract.configuration.HasValidity;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import java.util.function.Function;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.value.ObservableValue;

public abstract class BikeDataI18nValidated<POJO extends HasValidity> extends BikeDataI18n<POJO> {
   protected BikeDataI18nValidated(LanguageWrapper language, BdPropertiesFactory propertiesFactory, BdFormatter formatter) {
      super(language, propertiesFactory, formatter);
   }

   @Override
   protected <T> void bind(Detail<T> key, Function<POJO, ObservableValue<T>> chainedObservableSupplier, Function<T, StringBinding> translator) {
      super.bind(key, chainedObservableSupplier, translator);
      this.bindErroneousProperty(key, chainedObservableSupplier);
   }

   protected <T> void bind(
      Detail<T> key, Function<POJO, ObservableValue<T>> chainedObservableSupplier, MilliMeterInchUnitSystemWrapper unitSystem, String numberFormatPattern
   ) {
      super.bind(key, chainedObservableSupplier, unitSystem, numberFormatPattern);
      this.bindErroneousProperty(key, chainedObservableSupplier);
   }

   protected <T> void bindErroneousProperty(Detail<T> key, Function<POJO, ObservableValue<T>> chainedObservableSupplier) {
      ListenerHandle.<POJO>createReadableFor(this.data(), pojo -> {
         BdDetail<T> detail = this.getDetail(key);
         detail.erroneousProperty().unbind();
         if (null != pojo) {
            ObservableValue<T> observable = chainedObservableSupplier.apply(pojo);
            ReadOnlyObjectProperty<Boolean> validityProperty = pojo.validityProperty(observable);
            detail.erroneousProperty().bind(Bindings.createBooleanBinding(() -> {
               Boolean validity = validityProperty.get();
               boolean valid = null == validity || validity;
               return !valid;
            }, validityProperty));
         } else {
            detail.erroneousProperty().set(false);
         }
      }).readAndSubscribe();
   }
}
