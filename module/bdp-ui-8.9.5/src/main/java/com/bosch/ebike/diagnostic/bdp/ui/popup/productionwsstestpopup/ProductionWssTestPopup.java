package com.bosch.ebike.diagnostic.bdp.ui.popup.productionwsstestpopup;

import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.BdJavaViewPopup;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.PopupPriority;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.function.Consumer;
import javafx.event.EventHandler;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionWssTestPopup extends BdJavaViewPopup<ProductionWssTestPopupView, ProductionWssTestPopupViewModel, Boolean> {
   private static final PopupPriority popupPriority = PopupPriority.PRODUCTION_WSS_TEST;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionWssTestPopup.class);
   public static final long DEFAULT_AUTO_CLOSE_POPUP_ON_SUCCESS_AFTER_MS = 2000L;
   public static final long DEFAULT_AUTO_CLOSE_POPUP_ON_FAILED_AFTER_MS = 5000L;
   @Inject
   private TaskFactory taskFactory;
   private Task<Void> autoclose = null;
   private final EventHandler<KeyEvent> sceneEventFilter = event -> {
      if (KeyCode.ESCAPE.equals(event.getCode())) {
         this.taskFactory.create(() -> {}).onSuccessUI(aVoid -> this.getViewModel().closeActionProperty().get().run()).execute();
         event.consume();
      } else if (KeyCode.F5.equals(event.getCode())) {
         this.taskFactory.create(() -> {}).onSuccessUI(aVoid -> this.getViewModel().runTest()).execute();
         event.consume();
      }
   };

   @Inject
   public ProductionWssTestPopup(@Assisted Consumer<Boolean> isTestSuccess) {
      super(isTestSuccess, popupPriority.getContext(), popupPriority.getPriority());
      this.getViewModel().closeActionProperty().set(() -> this.close(this.getViewModel().isOveralResultSuccess()));
      this.getViewModel().testsCompletedResult().addListener((observableValue, oldValue, newValue) -> {
         if (this.autoclose != null && !this.autoclose.isDone() && !this.autoclose.isCancelled()) {
            LOGGER.debug("cancel the autoclose timer");
            this.autoclose.cancel();
         }

         long delayMs = this.getAutocloseTimeout(newValue);
         if (delayMs >= 0L) {
            LOGGER.debug("create timer for autoclose for result {} with timeout {} ms", newValue, delayMs);
            this.autoclose = this.taskFactory.create(() -> {}).onSuccessUI(aVoid -> this.closePopupIfAllowed()).executeWithDelay(delayMs);
         }
      });
      this.getView().sceneProperty().addListener((o, oc, nc) -> {
         if (nc != null) {
            nc.addEventFilter(KeyEvent.KEY_PRESSED, this.sceneEventFilter);
            this.taskFactory.create(() -> {}).onSuccessUI(aVoid -> {
               if (this.getViewModel().getButtons().get(0).isVisible()) {
                  this.getViewModel().getButtons().get(0).requestFocus();
               } else {
                  this.getViewModel().getButtons().get(1).requestFocus();
               }
            }).executeWithDelay(50L);
         }

         if (oc != null) {
            oc.removeEventFilter(KeyEvent.KEY_PRESSED, this.sceneEventFilter);
         }
      });
   }

   private void closePopupIfAllowed() {
      if (this.getAutocloseTimeout(this.getViewModel().testsCompletedResult().get()) >= 0L) {
         this.taskFactory.create(() -> {}).onSuccessUI(aVoid -> {
            LOGGER.debug("execute the autoclose action");
            this.getViewModel().closeActionProperty().get().run();
         }).execute();
      } else {
         LOGGER.debug("autoclose for the popup is no longer valid");
      }
   }

   private long getAutocloseTimeout(TestResultEnum testResult) {
      return !this.isShown() ? -1L : this.getViewModel().getAutocloseTimeout(testResult);
   }

   public interface Provider {
      ProductionWssTestPopup get(Consumer<Boolean> isTestSuccess);
   }
}
