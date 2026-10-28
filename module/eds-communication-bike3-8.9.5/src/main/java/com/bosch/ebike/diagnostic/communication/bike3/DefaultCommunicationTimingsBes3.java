package com.bosch.ebike.diagnostic.communication.bike3;

public class DefaultCommunicationTimingsBes3 {
   public static final long MCSP_DELAY_BETWEEN_STATES = 5L;
   public static final long MCSP_DELAY_BEFORE_RECONNECT = 100L;
   public static final long MCSP_MICRO_DELAY = 2L;
   public static final long USB_RECONNECT_DELAY = 2000L;
   public static final long USB_READ_RETRY_DELAY = 50L;
   public static final long USB_WRITE_RETRY_DELAY = 50L;
   public static final long SUBSCRIBE_TIMEOUT = 5000L;
   public static final long BIKE_RPC_TIMEOUT = 3000L;

   private DefaultCommunicationTimingsBes3() {
   }
}
