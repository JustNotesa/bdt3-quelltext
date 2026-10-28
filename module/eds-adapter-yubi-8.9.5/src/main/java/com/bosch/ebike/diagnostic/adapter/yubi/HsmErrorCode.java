package com.bosch.ebike.diagnostic.adapter.yubi;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "()V",
         "DRIVER_ERROR",
         "LIBRARY_LOAD_ERROR",
         "NO_DONGLE",
         "OTHER",
         "SERVICE_NOT_RUNNING",
         "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$DRIVER_ERROR;",
         "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$LIBRARY_LOAD_ERROR;",
         "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$NO_DONGLE;",
         "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$OTHER;",
         "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$SERVICE_NOT_RUNNING;",
         "eds-adapter-yubi"
   }
)
public abstract sealed class HsmErrorCode
   extends ErrorResult
   permits HsmErrorCode.DRIVER_ERROR,
   HsmErrorCode.LIBRARY_LOAD_ERROR,
   HsmErrorCode.NO_DONGLE,
   HsmErrorCode.OTHER,
   HsmErrorCode.SERVICE_NOT_RUNNING {
   private HsmErrorCode() {
   }

   public HsmErrorCode(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$DRIVER_ERROR;",
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode;",
            "()V",
            "eds-adapter-yubi"
      }
   )
   public static final class DRIVER_ERROR extends HsmErrorCode {
      @NotNull
      public static final HsmErrorCode.DRIVER_ERROR INSTANCE = new HsmErrorCode.DRIVER_ERROR();

      private DRIVER_ERROR() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$LIBRARY_LOAD_ERROR;",
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode;",
            "()V",
            "eds-adapter-yubi"
      }
   )
   public static final class LIBRARY_LOAD_ERROR extends HsmErrorCode {
      @NotNull
      public static final HsmErrorCode.LIBRARY_LOAD_ERROR INSTANCE = new HsmErrorCode.LIBRARY_LOAD_ERROR();

      private LIBRARY_LOAD_ERROR() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$NO_DONGLE;",
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode;",
            "()V",
            "eds-adapter-yubi"
      }
   )
   public static final class NO_DONGLE extends HsmErrorCode {
      @NotNull
      public static final HsmErrorCode.NO_DONGLE INSTANCE = new HsmErrorCode.NO_DONGLE();

      private NO_DONGLE() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {"Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$OTHER;", "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode;", "()V", "eds-adapter-yubi"}
   )
   public static final class OTHER extends HsmErrorCode {
      @NotNull
      public static final HsmErrorCode.OTHER INSTANCE = new HsmErrorCode.OTHER();

      private OTHER() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode$SERVICE_NOT_RUNNING;",
            "Lcom/bosch/ebike/diagnostic/adapter/yubi/HsmErrorCode;",
            "()V",
            "eds-adapter-yubi"
      }
   )
   public static final class SERVICE_NOT_RUNNING extends HsmErrorCode {
      @NotNull
      public static final HsmErrorCode.SERVICE_NOT_RUNNING INSTANCE = new HsmErrorCode.SERVICE_NOT_RUNNING();

      private SERVICE_NOT_RUNNING() {
         super(null);
      }
   }
}
