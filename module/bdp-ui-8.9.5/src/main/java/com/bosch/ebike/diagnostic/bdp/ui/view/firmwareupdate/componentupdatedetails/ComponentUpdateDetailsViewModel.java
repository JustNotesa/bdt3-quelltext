package com.bosch.ebike.diagnostic.bdp.ui.view.firmwareupdate.componentupdatedetails;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import java.util.ArrayList;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.image.Image;
import javax.inject.Inject;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class ComponentUpdateDetailsViewModel implements BdViewModel {
   private final BdPropertiesFactory propertiesFactory;
   private ComponentUpdateDetailsViewTexts textProperties;
   private final StringProperty availableUpdateText = new SimpleStringProperty();
   private final ObjectProperty<ComponentUpdateDetails> componentUpdateDetailsProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Image> componentThumbnailProperty = new SimpleObjectProperty<>();
   private final StringProperty componentNameText = new SimpleStringProperty();
   private final ObservableList<ComponentUpdateParameter> updateParameters = FXCollections.observableList(new ArrayList<>());
   private final BooleanProperty expandedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty inputRequiredProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty inputValidProperty = new SimpleBooleanProperty(true);
   private final BooleanProperty minifiedProperty = new SimpleBooleanProperty(false);
   private final ParticipantMixin participantMixin;

   @Inject
   public ComponentUpdateDetailsViewModel(BdPropertiesFactory propertiesFactory, SharedProperties sharedProperties, ParticipantMixin participantMixin) {
      this.propertiesFactory = propertiesFactory;
      this.participantMixin = participantMixin;
      ListenerHandle.<ComponentUpdateDetails>createReadableFor(this.componentUpdateDetailsProperty, details -> {
         this.componentThumbnailProperty.setValue(sharedProperties.typeVariantToIcon(details.getComponent()));
         this.updateComponentName(details, sharedProperties);
         this.inputRequiredProperty.setValue(!details.getUpdateParameters().isEmpty());
         this.updateParameters.setAll(details.getUpdateParameters());
      }).subscribe();
      Runnable updateInputValidProperty = () -> this.inputValidProperty
         .set(this.updateParameters.stream().noneMatch(param -> param.invalidInputReason().isNotEmpty().get()));
      Consumer<ComponentUpdateParameter> monitorValidity = param -> ListenerHandle.createReadableFor(param.invalidInputReason(), updateInputValidProperty)
         .readAndSubscribeUntilObjectRemoved(this.updateParameters, param);
      ListenerHandle.createReadableFor(this.updateParameters, monitorValidity, null).subscribe();
   }

   private String readDataPointWithFallback(DataPoint<String> firstDataPoint, DataPoint<String> secondDataPoint) {
      String result = this.participantMixin.getBus().read(firstDataPoint);
      if (StringUtils.isBlank(result)) {
         result = this.participantMixin.getBus().read(secondDataPoint);
      }

      return result;
   }

   protected void updateComponentName(ComponentUpdateDetails details, SharedProperties sharedProperties) {
      String name = null;
      if (details.getComponent() != null) {
         name = switch (details.getComponent().getType()) {
            case REMOTE_CONTROL -> this.readDataPointWithFallback(
               RemoteControl.INSTANCE.getDataPoints().getProductName(), RemoteControl.INSTANCE.getDataPoints().getProductCode()
            );
            case DRIVE_UNIT -> this.readDataPointWithFallback(
               DriveUnit.INSTANCE.getDataPoints().getProductLine(), DriveUnit.INSTANCE.getDataPoints().getProductCode()
            );
            case BATTERY -> {
               if (details.getIbdUpdateComponentId() instanceof IbdUpdateComponentIdBes3 c) {
                  Component component = Bes3BaseBikeInformationService.Companion.toComponent(c.getBase());
                  yield this.readDataPointWithFallback(component.getDataPoints().getProductName(), component.getDataPoints().getProductCode());
               } else {
                  yield this.readDataPointWithFallback(
                     Components.INSTANCE.Battery(0).getDataPoints().getProductName(), Components.INSTANCE.Battery(0).getDataPoints().getProductCode()
                  );
               }
            }
            case DISPLAY -> this.readDataPointWithFallback(
               HeadUnit.INSTANCE.getDataPoints().getProductName(), HeadUnit.INSTANCE.getDataPoints().getProductCode()
            );
            case ANTI_LOCK_BRAKE_SYSTEM -> this.readDataPointWithFallback(
               AntiLockBrakeSystem.INSTANCE.getDataPoints().getProductName(), AntiLockBrakeSystem.INSTANCE.getDataPoints().getProductCode()
            );
            case CONNECT_MODULE -> this.readDataPointWithFallback(
               ConnectModule.INSTANCE.getDataPoints().getProductName(), ConnectModule.INSTANCE.getDataPoints().getProductCode()
            );
            case BOSCH_BLE_DEVICE -> null;
            case THIRD_PARTY_DEVICE -> null;
            case BES2_DISPLAY -> sharedProperties.getTextProperty().display().get();
            case BES2_MOTOR -> sharedProperties.getTextProperty().driveUnit().get();
            case BES2_BATTERY -> sharedProperties.getTextProperty().battery().get();
            case BES2_ANTI_LOCK_BRAKE_SYSTEM -> sharedProperties.getTextProperty().antiLockBrakeSystem().get();
         };
      }

      this.componentNameText.unbind();
      if (name != null) {
         this.componentNameText.setValue(name);
      } else {
         this.componentNameText.bind(sharedProperties.getTextProperty().unknownName());
      }
   }

   @Override
   public void init() {
      if (this.textProperties == null) {
         this.textProperties = this.propertiesFactory.createTextProperties(ComponentUpdateDetailsViewTexts.class);
         BooleanBinding isPluralBinding = Bindings.createBooleanBinding(
            () -> this.hasMoreThanOneUpdate(this.componentUpdateDetailsProperty.get()), this.componentUpdateDetailsProperty
         );
         this.availableUpdateText
            .bind(Bindings.when(isPluralBinding).then(this.textProperties.updatesAvailable()).otherwise(this.textProperties.updateAvailable()));
      }
   }

   protected ObservableList<ComponentUpdateParameter> getUpdateParameters() {
      return this.updateParameters;
   }

   protected ReadOnlyObjectProperty<Image> componentThumbnailProperty() {
      return this.componentThumbnailProperty;
   }

   protected StringExpression componentNameText() {
      return this.componentNameText;
   }

   protected StringExpression availableUpdateText() {
      return this.availableUpdateText;
   }

   protected StringExpression inputRequiredText() {
      return this.textProperties.configurationRequired();
   }

   protected StringExpression inputRequiredWarningText() {
      return this.textProperties.configurationRequiredWarning();
   }

   protected ReadOnlyBooleanProperty inputRequiredProperty() {
      return this.inputRequiredProperty;
   }

   protected void toggleExpanded() {
      this.expandedProperty.set(!this.expandedProperty.get());
   }

   public void setComponentUpdateDetails(ComponentUpdateDetails componentUpdateDetails) {
      this.componentUpdateDetailsProperty.set(componentUpdateDetails);
   }

   public ComponentUpdateDetails getComponentUpdateDetails() {
      return this.componentUpdateDetailsProperty.get();
   }

   public ObjectProperty<ComponentUpdateDetails> getComponentUpdateDetailsProperty() {
      return this.componentUpdateDetailsProperty;
   }

   public BooleanProperty inputValidProperty() {
      return this.inputValidProperty;
   }

   public BooleanProperty minifiedProperty() {
      return this.minifiedProperty;
   }

   public BooleanProperty expandedProperty() {
      return this.expandedProperty;
   }

   @Nullable
   public String getComponentId() {
      ComponentUpdateDetails componentUpdateDetails = this.getComponentUpdateDetails();
      if (componentUpdateDetails != null) {
         IbdUpdateComponentId id = componentUpdateDetails.getIbdUpdateComponentId();
         if (id != null) {
            return id.toString();
         }
      }

      return null;
   }

   private boolean hasMoreThanOneUpdate(ComponentUpdateDetails updateDetails) {
      return updateDetails != null && updateDetails.getVersionInfoNumber() > 1;
   }
}
