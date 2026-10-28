package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.google.inject.Inject;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UiParticipantMixin extends ParticipantMixin {
   private UIExecutor uiExecutor;
   private static final Logger LOGGER = LoggerFactory.getLogger(UiParticipantMixin.class);

   @Inject
   public UiParticipantMixin(@NotNull Bus bus, @NotNull UIExecutor uiExecutor) {
      super(bus);
      this.uiExecutor = uiExecutor;
   }

   public <PayloadType> void subscribeFromUi(@NotNull Event<PayloadType> event, @NotNull Runnable action) {
      super.subscribe(event, (Consumer<PayloadType>) ignore -> this.uiExecutor.execute(action));
   }

   public <PayloadType> void subscribeFromUi(@NotNull Event<PayloadType> event, @NotNull Consumer<PayloadType> consumer) {
      super.subscribe(event, (Consumer<PayloadType>) value -> this.uiExecutor.execute(() -> {
         try {
            consumer.accept((PayloadType)value);
         } catch (Exception ex) {
            LOGGER.error("", ex);
         }
      }));
   }

   public <PayloadType> void subscribeToDataPointFromUi(@NotNull DataPoint<PayloadType> dataPoint, @NotNull Runnable action) {
      super.subscribeToDataPoint(dataPoint, (Consumer<PayloadType>) ignore -> this.uiExecutor.execute(action));
   }

   public <PayloadType> void subscribeToDataPointAndReadFromUi(@NotNull DataPoint<PayloadType> dataPoint, @NotNull Runnable action) {
      super.subscribeToDataPointAndRead(dataPoint, (Consumer<PayloadType>) ignore -> this.uiExecutor.execute(action));
   }

   public <PayloadType> void subscribeToDataPointFromUi(@NotNull DataPoint<PayloadType> dataPoint, @NotNull Consumer<PayloadType> consumer) {
      super.subscribeToDataPoint(dataPoint, (Consumer<PayloadType>) value -> this.uiExecutor.execute(() -> {
         try {
            consumer.accept((PayloadType)value);
         } catch (Exception ex) {
            LOGGER.error("", ex);
         }
      }));
   }

   public <PayloadType> void subscribeToDataPointAndReadFromUi(@NotNull DataPoint<PayloadType> dataPoint, @NotNull Consumer<PayloadType> consumer) {
      super.subscribeToDataPointAndRead(dataPoint, (Consumer<PayloadType>) value -> this.uiExecutor.execute(() -> {
         try {
            consumer.accept((PayloadType)value);
         } catch (Exception ex) {
            LOGGER.error("", ex);
         }
      }));
   }

   public UIExecutor getUiExecutor() {
      return this.uiExecutor;
   }
}
