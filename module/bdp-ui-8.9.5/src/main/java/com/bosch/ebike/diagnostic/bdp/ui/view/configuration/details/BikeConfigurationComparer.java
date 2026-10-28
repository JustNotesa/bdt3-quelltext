package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistModeMut;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.DataComparer;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.google.common.collect.Streams;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javafx.beans.binding.StringBinding;
import kotlin.Pair;

public class BikeConfigurationComparer extends DataComparer<BikeConfigurationDetails, BikeConfigurationDetailsI18n> {
   @Inject
   protected BdPropertiesFactory propertiesFactory;
   protected TxtProperties sharedProperties;

   @Inject
   public BikeConfigurationComparer(Provider<BikeConfigurationDetailsI18n> delegateProvider) {
      super(delegateProvider);
   }

   protected TxtProperties getSharedProperties() {
      if (this.sharedProperties == null) {
         this.sharedProperties = this.propertiesFactory.createTextProperties(TxtProperties.class);
      }

      return this.sharedProperties;
   }

   protected StringBinding translateAvailability(Boolean available) {
      return Boolean.TRUE.equals(available) ? this.getSharedProperties().available() : this.getSharedProperties().notAvailable();
   }

   protected BdDetail<Boolean> fromAssistMode(IbdAssistModeMut assistMode) {
      return new BdDetail<>(assistMode.getLongName(), assistMode.getActive(), this.translateAvailability(assistMode.getActive()));
   }

   protected Stream<? extends DataComparer.BdDetailChanged<?>> doCompare(
      Predicate<Detail<?>> detailFilter, BikeConfigurationDetails cOld, BikeConfigurationDetails cNew
   ) {
      Stream<? extends DataComparer.BdDetailChanged<?>> baseDiff = super.doCompare(detailFilter, cOld, cNew);
      Stream<DataComparer.BdDetailChanged<Boolean>> assistModeDiff = Streams.zip(
            cOld.getAssistModes().stream().sorted(IbdAssistModeMut.getComparer()),
            cNew.getAssistModes().stream().sorted(IbdAssistModeMut.getComparer()),
            Pair::new
         )
         .filter(a1a2 -> !Objects.equals(((IbdAssistModeMut)a1a2.getFirst()).getActive(), ((IbdAssistModeMut)a1a2.getSecond()).getActive()))
         .map(
            a1a2 -> new DataComparer.BdDetailChanged<>(
               this.fromAssistMode((IbdAssistModeMut)a1a2.getFirst()), this.fromAssistMode((IbdAssistModeMut)a1a2.getSecond())
            )
         );
      return Streams.concat(baseDiff, assistModeDiff);
   }
}
