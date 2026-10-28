package com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.als;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.bdp.domain.service.actuatortests.ActuatorTestId;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.ActuatorTestBasicViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorBasicTable;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ActuatorTestBasicViewModelTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.actuatortests.tablebasic.ThreeColumnsIconTextCheckboxTableRow;
import com.bosch.ebike.diagnostic.bdp.ui.view.componenttest.model.ActuatorTestModel;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.google.inject.Inject;
import java.util.Objects;
import java.util.function.Consumer;
import javafx.beans.binding.StringBinding;

public class ActuatorTestAlsViewModel extends ActuatorTestBasicViewModel<ActuatorAlsTable, ThreeColumnsIconTextCheckboxTableRow> {
   private final ParticipantMixin participantMixin;
   @InjectTexts
   private ActuatorTestAlsTexts texts;

   @Inject
   public ActuatorTestAlsViewModel(TYPE_VARIANT typeVariant, ActuatorAlsTable actuatorTableAls, ParticipantMixin mixin, ActuatorTestModel actuatorTestModel) {
      super(TestTileProperty.TestTypeVariant.AMBIENT_LIGHT_SENSOR, typeVariant, actuatorTableAls, actuatorTestModel);
      this.participantMixin = mixin;
      this.subscribeSiLa(typeVariant);
   }

   private void subscribeSiLa(TYPE_VARIANT typeVariant) {
      if (TYPE_VARIANT.REMOTE_CONTROL_BRC3100.equals(typeVariant)) {
         this.unsubscribeSiLaState();
         this.subscribeSiLaState();
      }
   }

   private void subscribeSiLaState() {
      this.participantMixin
         .subscribeToDataPointAndRead(
            RemoteControl.INSTANCE.getDataPoints().getSiLaLedEnabled(), (Consumer<Boolean>) isSiLaEnabled -> this.forceDisableProperty().set(Boolean.TRUE.equals(isSiLaEnabled))
         );
   }

   private void unsubscribeSiLaState() {
      this.participantMixin.unsubscribeAllFromDataPoint(RemoteControl.INSTANCE.getDataPoints().getSiLaLedEnabled());
   }

   @Override
   public StringBinding description() {
      if (Objects.isNull(this.getComponentTypeVariant())) {
         return ActuatorBasicTable.EMPTY_STRING_BINDING;
      }

      if (this.getComponentTypeVariant().getType() == TYPE.REMOTE_CONTROL) {
         if (this.getComponentTypeVariant().equals(TYPE_VARIANT.REMOTE_CONTROL_BRC3100)) {
            return this.texts.descriptionRemoteBRC3100();
         } else {
            return this.getComponentTypeVariant().equals(TYPE_VARIANT.REMOTE_CONTROL_BRC3800)
               ? this.texts.descriptionRemoteBRC3800()
               : this.texts.descriptionRemote();
         }
      } else {
         return ActuatorBasicTable.EMPTY_STRING_BINDING;
      }
   }

   @Override
   public StringBinding tooltipDisabledStartTestButton() {
      return this.forceDisableProperty().get() ? this.texts.silaOnDisabledStartTestButton() : super.tooltipDisabledStartTestButton();
   }

   @Override
   public ActuatorTestBasicViewModelTexts getBasicTexts() {
      return this.texts;
   }

   @Override
   protected ActuatorTestId getActuatorTestId() {
      return ActuatorTestId.AMBIENT_LIGHT_SENSOR_TEST;
   }
}
