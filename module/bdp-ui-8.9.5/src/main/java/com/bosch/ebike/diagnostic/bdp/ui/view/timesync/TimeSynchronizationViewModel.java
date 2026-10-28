package com.bosch.ebike.diagnostic.bdp.ui.view.timesync;

import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelProperty;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.timesync.TimeSyncPhase;
import com.google.inject.Inject;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class TimeSynchronizationViewModel extends BdSimplePopupViewModelBase {
   @Inject
   private TimeSynchronizationModel model;
   @InjectTexts
   private TimeSynchronizationTexts textProperties;
   private final ObjectProperty<TimeSyncPhase> phaseProperty = new SimpleObjectProperty<>(TimeSyncPhase.PASSIVE);
   private BdLabelProperty infoLabelProperty = new BdLabelProperty();
   private BdButtonProperty primaryButtonProperty = new BdButtonProperty();
   private StringBinding noPermissionText = Bindings.createStringBinding(() -> null);
   private ObjectProperty<Runnable> syncActionProperty = new SimpleObjectProperty<>();
   private ObjectProperty<Consumer<Boolean>> closePopupActionProperty = new SimpleObjectProperty<>();

   @Override
   public void extend() {
      this.idProperty().set("timeSynchronizationView");
      this.noPermissionText = BindingUtils.concat(" ", this.textProperties.permissionNotGranted(), this.textProperties.disconnectBike());
      this.titleTextProperty().bind(this.textProperties.title());
      this.infoLabelProperty.visibleProperty().bind(this.infoLabelProperty.textProperty().isNotEmpty());
      this.infoLabelProperty.managedProperty().bind(this.infoLabelProperty.visibleProperty());
      this.initButtons();
      ListenerHandle.createReadableFor(this.phaseProperty, this::update).subscribe();
      ListenerHandle.createReadableFor(this.model.getMaySynchronizeTime(), this::update).subscribe();
      ListenerHandle.createReadableFor(this.syncActionProperty, this::update).subscribe();
      ListenerHandle.createReadableFor(this.closePopupActionProperty, this::update).subscribe();
      this.update();
   }

   @Override
   public void load() {
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      this.model.stopSubscriptions();
      this.rotateIcons().set(false);
   }

   EventHandler<ActionEvent> getOnSyncEventHandler() {
      Runnable syncAction = this.syncActionProperty.get();
      return syncAction != null ? e -> syncAction.run() : null;
   }

   Runnable getOnClosePopupRunnable(boolean result) {
      Consumer<Boolean> closePopupAction = this.closePopupActionProperty.get();
      return closePopupAction != null ? () -> closePopupAction.accept(result) : null;
   }

   EventHandler<ActionEvent> getOnClosePopupEventHandler(boolean result) {
      Consumer<Boolean> closePopupAction = this.closePopupActionProperty.get();
      return closePopupAction != null ? e -> closePopupAction.accept(result) : null;
   }

   void update() {
      switch ((TimeSyncPhase)this.phaseProperty.get()) {
         case PASSIVE:
            this.getIcons().setAll(BdIcon.CLOCK_STOP);
            this.iconColorProperty().set(BdColor.FUCHSIA_TO_VIOLET);
            this.descriptionTextProperty().bind(this.textProperties.descriptionPassive());
            this.infoLabelProperty.textProperty().bind(this.textProperties.infoPassive());
            this.primaryButtonProperty.labelTextProperty().bind(this.textProperties.buttonStart());
            this.primaryButtonProperty.setOnAction(this.getOnSyncEventHandler());
            this.closeActionProperty().set(null);
            if (!this.model.getMaySynchronizeTime().get()) {
               this.primaryButtonProperty.deactivationTextProperty().bind(this.noPermissionText);
            }
            break;
         case ONGOING:
            this.getIcons().setAll(BdIcon.REFRESH);
            this.iconColorProperty().set(BdColor.FUCHSIA_TO_VIOLET);
            this.descriptionTextProperty().bind(this.textProperties.descriptionOngoing());
            this.infoLabelProperty.textProperty().bind(this.textProperties.infoOngoing());
            this.primaryButtonProperty.labelTextProperty().unbind();
            this.primaryButtonProperty.labelTextProperty().set(null);
            this.primaryButtonProperty.setOnAction(null);
            this.closeActionProperty().set(null);
            break;
         case COMPLETE:
            this.getIcons().setAll(BdIcon.ALERT_SUCCESS_FILLED);
            this.iconColorProperty().set(BdColor.OK);
            this.descriptionTextProperty().bind(this.textProperties.descriptionComplete());
            this.infoLabelProperty.textProperty().unbind();
            this.infoLabelProperty.textProperty().set(null);
            this.primaryButtonProperty.labelTextProperty().bind(this.textProperties.buttonOk());
            this.primaryButtonProperty.setOnAction(this.getOnClosePopupEventHandler(true));
            this.closeActionProperty().set(this.getOnClosePopupRunnable(true));
            break;
         case FAILED:
            this.getIcons().setAll(BdIcon.DENIED);
            this.iconColorProperty().set(BdColor.ERROR);
            this.descriptionTextProperty().bind(this.textProperties.descriptionFailed());
            this.infoLabelProperty.textProperty().unbind();
            this.infoLabelProperty.textProperty().set(null);
            this.primaryButtonProperty.labelTextProperty().bind(this.textProperties.buttonRetry());
            this.primaryButtonProperty.setOnAction(this.getOnSyncEventHandler());
            this.closeActionProperty().set(this.getOnClosePopupRunnable(false));
            break;
         default:
            this.getIcons().clear();
            this.iconColorProperty().set(BdColor.BLACK);
            this.descriptionTextProperty().unbind();
            this.descriptionTextProperty().set(null);
            this.primaryButtonProperty.setOnAction(null);
            this.closeActionProperty().set(null);
      }

      this.rotateIcons().set(this.phaseProperty().get() == TimeSyncPhase.ONGOING);
      if (this.model.getMaySynchronizeTime().get()) {
         this.primaryButtonProperty.deactivationTextProperty().unbind();
         this.primaryButtonProperty.deactivationTextProperty().set(null);
      }
   }

   private void initButtons() {
      this.primaryButtonProperty.setType(ButtonType.PRIMARY);
      this.primaryButtonProperty.visibleProperty().bind(this.primaryButtonProperty.onActionProperty().isNotNull());
      this.primaryButtonProperty.managedProperty().bind(this.primaryButtonProperty.visibleProperty());
      this.getButtons().add(this.primaryButtonProperty);
   }

   public ObjectProperty<TimeSyncPhase> phaseProperty() {
      return this.phaseProperty;
   }

   public BdLabelProperty infoLabelProperty() {
      return this.infoLabelProperty;
   }

   public void setSyncAction(Runnable action) {
      this.syncActionProperty.set(action);
   }

   public void setClosePopupAction(Consumer<Boolean> action) {
      this.closePopupActionProperty.set(action);
   }
}
