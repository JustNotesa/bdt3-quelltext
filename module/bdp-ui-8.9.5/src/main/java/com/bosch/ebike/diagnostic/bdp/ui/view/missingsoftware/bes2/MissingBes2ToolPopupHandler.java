package com.bosch.ebike.diagnostic.bdp.ui.view.missingsoftware.bes2;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.interaction.Bes2Interaction.Methods.IsToolInstalled;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.interaction.Bes2Interaction.Methods.IsToolRunning;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.interaction.Bes2Interaction.Methods.StartTool;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bes2.usb.Bes2BikeConnectionState.DataPoints.Bes2Bike;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import java.util.Optional;
import javax.inject.Inject;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MissingBes2ToolPopupHandler {
   private static final Logger LOGGER = LoggerFactory.getLogger(MissingBes2ToolPopupHandler.class);
   public static final String MISSING_BES2_TOOL_VIEW = "missingBes2ToolView";
   public static final String BTN_OK = "btnOK";
   private BdPopupControl<Void> missingBes2ToolPopup;
   private final UiParticipantMixin mixin;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private Settings settings;

   @Inject
   public MissingBes2ToolPopupHandler(UiParticipantMixin mixin) {
      this.mixin = mixin;
   }

   public void init() {
      if (!this.settings.get(Setting.NativeBes2Diagnosis)) {
         this.mixin.subscribeToDataPointAndReadFromUi(Bes2Bike.INSTANCE, this::onBes2BikeConnectionStateChange);
      }
   }

   private Bus getBus() {
      return this.mixin.getBus();
   }

   private void onBes2BikeConnectionStateChange(Boolean newState) {
      this.onBes2BikeConnectionStateChangeTry(newState).ifPresent(e -> {
         if (e instanceof ExceptionThrown) {
            LOGGER.warn("'Bes2InteractionParticipant' crashed", ((ExceptionThrown)e).getE());
         } else {
            LOGGER.error("Unexpected error: {}", e);
         }
      });
   }

   private Optional<ErrorResult> onBes2BikeConnectionStateChangeTry(Boolean connected) {
      LOGGER.debug("Received BikeConnectionStateChangeEvent for BES2 bike with state: '{}'", connected);
      if (!Boolean.TRUE.equals(connected)) {
         if (this.missingBes2ToolPopup != null) {
            this.missingBes2ToolPopup.close(null);
            this.missingBes2ToolPopup = null;
         }

         return Optional.empty();
      } else {
         return this.getBus().rpcSync(IsToolInstalled.INSTANCE, Unit.INSTANCE).andThen(installed -> {
            if (!installed) {
               LOGGER.info("BES2 Tool is not installed, so show 'installation required' popup");
               if (this.missingBes2ToolPopup == null) {
                  this.missingBes2ToolPopup = this.popupProvider.getMissingBes2Tool();
               }

               this.missingBes2ToolPopup.show();
               return Either.right(Unit.INSTANCE);
            } else {
               return this.getBus().rpcSync(IsToolRunning.INSTANCE, Unit.INSTANCE).andThen(running -> {
                  if (!running) {
                     LOGGER.info("BES2 tool is not running, so start it now ...");
                     return this.getBus().rpcSync(StartTool.INSTANCE, Unit.INSTANCE);
                  } else {
                     return Either.right(Unit.INSTANCE);
                  }
               });
            }
         }).leftToOptional();
      }
   }
}
