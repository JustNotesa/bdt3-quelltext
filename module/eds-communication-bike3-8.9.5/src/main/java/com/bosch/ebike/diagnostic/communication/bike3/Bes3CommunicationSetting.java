package com.bosch.ebike.diagnostic.communication.bike3;

import com.bosch.ebike.diagnostic.common.common.settings.SettingBase;
import com.bosch.ebike.diagnostic.common.common.settings.impl.SettingName;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/communication/bike3/Bes3CommunicationSetting;", "", "()V", "Companion", "eds-communication-bike3"}
)
public final class Bes3CommunicationSetting {
   @NotNull
   public static final Bes3CommunicationSetting.Companion Companion = new Bes3CommunicationSetting.Companion(null);
   @JvmField
   @NotNull
   public static final SettingBase<Long> UsbReadRetryDelay = SettingBase.Companion.mkLong(SettingName.USB_READ_RETRY_DELAY, 50L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> UsbWriteRetryDelay = SettingBase.Companion.mkLong(SettingName.USB_WRITE_RETRY_DELAY, 50L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> UsbReconnectDelay = SettingBase.Companion.mkLong(SettingName.USB_RECONNECT_DELAY, 2000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> McspDelayBetweenStates = SettingBase.Companion.mkLong(SettingName.MCSP_DELAY_BETWEEN_STATES, 5L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> McspMicroDelay = SettingBase.Companion.mkLong(SettingName.MCSP_MICRO_DELAY, 2L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> McspDelayBeforeReconnect = SettingBase.Companion.mkLong(SettingName.MCSP_DELAY_BEFORE_RECONNECT, 100L);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> ToBrcMcspMtuSize = SettingBase.Companion.mkInt(SettingName.TO_BRC_MCSP_MTU_SIZE, 32768);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> FromBrcMcspMtuSize = SettingBase.Companion.mkInt(SettingName.FROM_BRC_MCSP_MTU_SIZE, 1024);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DebugSaveTransferredFilesToDisk = SettingBase.Companion
      .mkBool(SettingName.DEBUG_SAVE_TRANSFERRED_FILES_TO_DISK, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> SubscribeTimeout = SettingBase.Companion.mkLong(SettingName.SUBSCRIBE_TIMEOUT, 5000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> SubscriptionTimeoutCheckInterval = SettingBase.Companion
      .mkLong(SettingName.SUBSCRIPTION_TIMEOUT_CHECK_INTERVAL, 1000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> MaxRetryCountPerRequest = SettingBase.Companion.mkLong(SettingName.MAX_RETRY_COUNT_PER_REQUEST, 4L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BikeDelayBetweenBulkRequests = SettingBase.Companion.mkLong(SettingName.BIKE_DELAY_BETWEEN_BULK_REQUESTS, 0L);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> EnableMessagebusLogging = SettingBase.Companion.mkBool(SettingName.ENABLE_MESSAGEBUS_LOGGING, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BikeDelaySubscriptions = SettingBase.Companion.mkLong(SettingName.BIKE_DELAY_SUBSCRIPTIONS, 100L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> MaxRetryCountPerComponent = SettingBase.Companion.mkLong(SettingName.MAX_RETRY_COUNT_PER_COMPONENT, 100L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BikeRpcTimeout = SettingBase.Companion.mkLong(SettingName.BIKE_RPC_TIMEOUT, 3000L);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> MessageBusMaximumParallelRequests = SettingBase.Companion
      .mkInt(SettingName.MESSAGE_BUS_MAXIMUM_PARALLEL_REQUESTS, 16);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BrcDelayBetweenBulkRequests = SettingBase.Companion.mkLong(SettingName.BRC_DELAY_BETWEEN_BULK_REQUESTS, 0L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BduDelayBetweenBulkRequests = SettingBase.Companion.mkLong(SettingName.BDU_DELAY_BETWEEN_BULK_REQUESTS, 0L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BbpDelayBetweenBulkRequests = SettingBase.Companion.mkLong(SettingName.BBP_DELAY_BETWEEN_BULK_REQUESTS, 0L);

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/bike3/Bes3CommunicationSetting$Companion;",
            "",
            "()V",
            "BbpDelayBetweenBulkRequests",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "BduDelayBetweenBulkRequests",
            "BikeDelayBetweenBulkRequests",
            "BikeDelaySubscriptions",
            "BikeRpcTimeout",
            "BrcDelayBetweenBulkRequests",
            "DebugSaveTransferredFilesToDisk",
            "",
            "EnableMessagebusLogging",
            "FromBrcMcspMtuSize",
            "",
            "MaxRetryCountPerComponent",
            "MaxRetryCountPerRequest",
            "McspDelayBeforeReconnect",
            "McspDelayBetweenStates",
            "McspMicroDelay",
            "MessageBusMaximumParallelRequests",
            "SubscribeTimeout",
            "SubscriptionTimeoutCheckInterval",
            "ToBrcMcspMtuSize",
            "UsbReadRetryDelay",
            "UsbReconnectDelay",
            "UsbWriteRetryDelay",
            "eds-communication-bike3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
