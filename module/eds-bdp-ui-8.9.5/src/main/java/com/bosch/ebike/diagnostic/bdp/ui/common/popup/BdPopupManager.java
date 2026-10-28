package com.bosch.ebike.diagnostic.bdp.ui.common.popup;

import com.google.inject.Singleton;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class BdPopupManager {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdPopupManager.class);
   private final Object sync = new Object();
   List<BdPopup<?>> queuedPopups = new ArrayList<>();
   List<BdPopup<?>> showingPopups = new ArrayList<>();
   BooleanProperty popupsShowingOrScheduled = new SimpleBooleanProperty(false);
   @Inject
   private PopupLayerManager popupLayerManager;

   public void showPopup(BdPopup<?> popup) {
      synchronized (this.sync) {
         LOGGER.info("Got request to show popup: {} - {}", popup == null ? null : popup.getRootView(), popup);
         if (popup == null) {
            LOGGER.warn("Cannot show 'null' popup");
         } else {
            this.logPopupQueue();
            popup.updateTimestamp();
            if (this.queuedPopups.contains(popup)) {
               LOGGER.info("Popup is already scheduled to be shown: {} - {}", popup.getRootView(), popup);
            } else if (this.showingPopups.contains(popup)) {
               LOGGER.info("Popup is already showing: {} - {}", popup.getRootView(), popup);
            } else {
               popup.setPopupManager(this);
               this.queuedPopups.add(popup);
            }

            this.update();
            if (this.queuedPopups.contains(popup)) {
               LOGGER.info("Popup is less relevant than the currently showing one(s) and thus queued: {} - {}", popup.getRootView(), popup);
            }
         }
      }
   }

   public void hidePopup(BdPopup<?> popup) {
      synchronized (this.sync) {
         LOGGER.info("Got request to hide popup: {} - {}", popup == null ? null : popup.getRootView(), popup);
         if (popup == null) {
            LOGGER.warn("Cannot hide 'null' popup");
         } else {
            this.logPopupQueue();
            popup.setPopupManager(null);
            if (this.queuedPopups.removeIf(queuedPopup -> queuedPopup == popup)) {
               LOGGER.info("Queued popup was removed: {} - {}", popup.getRootView(), popup);
            } else if (this.showingPopups.removeIf(showingPopup -> showingPopup == popup)) {
               LOGGER.info("Showing popup was removed: {} - {}", popup.getRootView(), popup);
            }

            this.update();
         }
      }
   }

   public void update() {
      while (!this.queuedPopups.isEmpty()) {
         this.queuedPopups.sort(Comparator.naturalOrder());
         BdPopup<?> topmostQueuedPopup = this.queuedPopups.get(this.queuedPopups.size() - 1);
         if (!this.showingPopups.isEmpty()) {
            BdPopup<?> topmostShowingPopup = this.showingPopups.get(this.showingPopups.size() - 1);
            if (topmostQueuedPopup.compareTo(topmostShowingPopup) < 0) {
               break;
            }
         }

         this.queuedPopups.remove(topmostQueuedPopup);
         this.showingPopups.add(topmostQueuedPopup);
         this.showingPopups.sort(Comparator.naturalOrder());
         LOGGER.info("Popup is showing: {} - {}", topmostQueuedPopup.getRootView(), topmostQueuedPopup);
      }

      this.showingPopups.sort(Comparator.naturalOrder());
      this.popupLayerManager.drawPopups(this.showingPopups);
      this.popupsShowingOrScheduled.set(!this.showingPopups.isEmpty() || !this.queuedPopups.isEmpty());
   }

   void logPopupQueue() {
      LOGGER.trace("\nElements of the priority queue (sorted):\n");
      this.showingPopups.forEach(popup -> LOGGER.trace(popup.toString()));
   }

   public String logShowingAndQueuedPopups() {
      synchronized (this.sync) {
         String showing = this.showingPopups
            .stream()
            .map(popup -> "popup: " + popup + ", class: " + (popup != null ? popup.getClass() : null))
            .collect(Collectors.joining("\n"));
         showing = "Showing popups of the priority queue (sorted):" + (!showing.isEmpty() ? "\n" + showing : " none");
         String queued = this.queuedPopups
            .stream()
            .map(popup -> "popup: " + popup + ", class: " + (popup != null ? popup.getClass() : null))
            .collect(Collectors.joining("\n"));
         queued = "Queued popups of the priority queue (sorted):" + (!queued.isEmpty() ? "\n" + queued : " none");
         String total = showing + "\n" + queued;
         LOGGER.warn(total);
         return total;
      }
   }

   public boolean isShowingOrInQueue(BdPopup<?> popup) {
      synchronized (this.sync) {
         return popup != null && (this.showingPopups.contains(popup) || this.queuedPopups.contains(popup));
      }
   }

   public boolean deleteUpToContext(int contextAsInt) {
      synchronized (this.sync) {
         return this.showingPopups.removeIf(p -> p.getContext() <= contextAsInt) || this.queuedPopups.removeIf(p -> p.getContext() <= contextAsInt);
      }
   }

   public BooleanExpression popupsShowingOrScheduled() {
      synchronized (this.sync) {
         return this.popupsShowingOrScheduled;
      }
   }
}
