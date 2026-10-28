package com.bosch.ebike.diagnostic.domain.bct.api.status;

import java.util.EnumSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "",
         "(Ljava/lang/String;I)V",
         "READY",
         "MEASUREMENT_RUNNING",
         "MEASUREMENT_INTERRUPTED",
         "MEASUREMENT_FINISHED",
         "MEASUREMENT_ERROR",
         "DISCHARGE_RUNNING",
         "DISCHARGE_INTERRUPTED",
         "DISCHARGE_FINISHED",
         "DISCHARGE_ERROR",
         "BATTERY_DATA_QUERY_RUNNING",
         "BATTERY_DATA_QUERY_FINISHED",
         "BATTERY_DATA_QUERY_ERROR",
         "EOL_MODE",
         "UNKNOWN_HW_STATUS",
         "BCT_NOT_RESPONSIVE",
         "BCT_NOT_CONNECTED",
         "Companion",
         "eds-domain-bct"
   }
)
public enum BctOperationStatus {
   READY,
   MEASUREMENT_RUNNING,
   MEASUREMENT_INTERRUPTED,
   MEASUREMENT_FINISHED,
   MEASUREMENT_ERROR,
   DISCHARGE_RUNNING,
   DISCHARGE_INTERRUPTED,
   DISCHARGE_FINISHED,
   DISCHARGE_ERROR,
   BATTERY_DATA_QUERY_RUNNING,
   BATTERY_DATA_QUERY_FINISHED,
   BATTERY_DATA_QUERY_ERROR,
   EOL_MODE,
   UNKNOWN_HW_STATUS,
   BCT_NOT_RESPONSIVE,
   BCT_NOT_CONNECTED;

   @NotNull
   public static final BctOperationStatus.Companion Companion = new BctOperationStatus.Companion(null);
   @NotNull
   private static final EnumSet<BctOperationStatus> MEASUREMENT_FINISHED_OR_ERROR_STATES;
   @NotNull
   private static final EnumSet<BctOperationStatus> DISCHARGE_FINISHED_OR_ERROR_STATES;
   @NotNull
   private static final EnumSet<BctOperationStatus> MEASUREMENT_STATES;
   @NotNull
   private static final EnumSet<BctOperationStatus> DISCHARGE_STATES;
   @NotNull
   private static final Set<BctOperationStatus> BCT_ACTION_FINISHED_OR_ERROR_STATES;
   @NotNull
   private static final Set<BctOperationStatus> STORED_DATA_AVAILABLE_STATES;
   @JvmField
   @NotNull
   public static final EnumSet<BctOperationStatus> BATTERY_QUERY_FINISHED_OR_ERROR;
   @NotNull
   private static final Set<BctOperationStatus> TERMINAL_STATES;
   @JvmField
   @NotNull
   public static final Set<BctOperationStatus> REINIT_POSSIBLE_STATES;
   @JvmField
   @NotNull
   public static final Set<BctOperationStatus> BLOCK_START_BCT_ACTIONS_STATES;
   @JvmField
   @NotNull
   public static final EnumSet<BctOperationStatus> STOP_MEASUREMENT_STATES;
   @JvmField
   @NotNull
   public static final EnumSet<BctOperationStatus> STOP_DISCHARGE_STATES;
   @NotNull
   private static final Set<BctOperationStatus> BCT_ACTION_RUNNING_OR_INTERRUPTED_STATES;
   @NotNull
   private static final EnumSet<BctOperationStatus> INTERRUPTED_STATES;
   @NotNull
   private static final EnumSet<BctOperationStatus> JUST_CONTINUE_POLLING_STATES;
   @NotNull
   private static final EnumSet<BctOperationStatus> BATTERY_NOT_YET_CONNECTED_STATES;
   @NotNull
   private static final Set<BctOperationStatus> CONNECT_BATTERY_SUCCESSFUL_STATES;
   @NotNull
   private static final Set<BctOperationStatus> BCT_BUSY_STATES;
   @NotNull
   private static final Set<BctOperationStatus> BCT_BUSY_OR_NOT_CONNECTED;
   private static final BctOperationStatus[] $VALUES = $values();

   private static final BctOperationStatus[] $values() {
      return new BctOperationStatus[]{
         READY,
         MEASUREMENT_RUNNING,
         MEASUREMENT_INTERRUPTED,
         MEASUREMENT_FINISHED,
         MEASUREMENT_ERROR,
         DISCHARGE_RUNNING,
         DISCHARGE_INTERRUPTED,
         DISCHARGE_FINISHED,
         DISCHARGE_ERROR,
         BATTERY_DATA_QUERY_RUNNING,
         BATTERY_DATA_QUERY_FINISHED,
         BATTERY_DATA_QUERY_ERROR,
         EOL_MODE,
         UNKNOWN_HW_STATUS,
         BCT_NOT_RESPONSIVE,
         BCT_NOT_CONNECTED
      };
   }

   public static final EnumSet access$getMEASUREMENT_FINISHED_OR_ERROR_STATES$cp() {
      return MEASUREMENT_FINISHED_OR_ERROR_STATES;
   }

   public static final EnumSet access$getDISCHARGE_FINISHED_OR_ERROR_STATES$cp() {
      return DISCHARGE_FINISHED_OR_ERROR_STATES;
   }

   public static final EnumSet access$getMEASUREMENT_STATES$cp() {
      return MEASUREMENT_STATES;
   }

   public static final EnumSet access$getDISCHARGE_STATES$cp() {
      return DISCHARGE_STATES;
   }

   public static final Set access$getBCT_ACTION_FINISHED_OR_ERROR_STATES$cp() {
      return BCT_ACTION_FINISHED_OR_ERROR_STATES;
   }

   public static final Set access$getSTORED_DATA_AVAILABLE_STATES$cp() {
      return STORED_DATA_AVAILABLE_STATES;
   }

   public static final Set access$getTERMINAL_STATES$cp() {
      return TERMINAL_STATES;
   }

   public static final Set access$getBCT_ACTION_RUNNING_OR_INTERRUPTED_STATES$cp() {
      return BCT_ACTION_RUNNING_OR_INTERRUPTED_STATES;
   }

   public static final EnumSet access$getINTERRUPTED_STATES$cp() {
      return INTERRUPTED_STATES;
   }

   public static final EnumSet access$getJUST_CONTINUE_POLLING_STATES$cp() {
      return JUST_CONTINUE_POLLING_STATES;
   }

   public static final EnumSet access$getBATTERY_NOT_YET_CONNECTED_STATES$cp() {
      return BATTERY_NOT_YET_CONNECTED_STATES;
   }

   public static final Set access$getCONNECT_BATTERY_SUCCESSFUL_STATES$cp() {
      return CONNECT_BATTERY_SUCCESSFUL_STATES;
   }

   public static final Set access$getBCT_BUSY_STATES$cp() {
      return BCT_BUSY_STATES;
   }

   public static final Set access$getBCT_BUSY_OR_NOT_CONNECTED$cp() {
      return BCT_BUSY_OR_NOT_CONNECTED;
   }

   static {
      EnumSet var10000 = EnumSet.of(MEASUREMENT_FINISHED, MEASUREMENT_ERROR);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      MEASUREMENT_FI\u2026\n      MEASUREMENT_ERROR)");
      MEASUREMENT_FINISHED_OR_ERROR_STATES = var10000;
      var10000 = EnumSet.of(DISCHARGE_FINISHED, DISCHARGE_ERROR);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      DISCHARGE_FINI\u2026D,\n      DISCHARGE_ERROR)");
      DISCHARGE_FINISHED_OR_ERROR_STATES = var10000;
      var10000 = EnumSet.of(MEASUREMENT_RUNNING, MEASUREMENT_INTERRUPTED, MEASUREMENT_FINISHED, MEASUREMENT_ERROR);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      MEASUREMENT_RU\u2026\n      MEASUREMENT_ERROR)");
      MEASUREMENT_STATES = var10000;
      var10000 = EnumSet.of(DISCHARGE_RUNNING, DISCHARGE_INTERRUPTED, DISCHARGE_FINISHED, DISCHARGE_ERROR);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      DISCHARGE_RUNN\u2026D,\n      DISCHARGE_ERROR)");
      DISCHARGE_STATES = var10000;
      BCT_ACTION_FINISHED_OR_ERROR_STATES = SetsKt.plus(MEASUREMENT_FINISHED_OR_ERROR_STATES, DISCHARGE_FINISHED_OR_ERROR_STATES);
      STORED_DATA_AVAILABLE_STATES = BCT_ACTION_FINISHED_OR_ERROR_STATES;
      var10000 = EnumSet.of(BATTERY_DATA_QUERY_ERROR, BATTERY_DATA_QUERY_FINISHED);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      BATTERY_DATA_Q\u2026TERY_DATA_QUERY_FINISHED)");
      BATTERY_QUERY_FINISHED_OR_ERROR = var10000;
      TERMINAL_STATES = SetsKt.plus(BCT_ACTION_FINISHED_OR_ERROR_STATES, BctOperationStatus.BATTERY_DATA_QUERY_ERROR);
      REINIT_POSSIBLE_STATES = SetsKt.plus(TERMINAL_STATES, BctOperationStatus.BATTERY_DATA_QUERY_FINISHED);
      var10000 = EnumSet.of(MEASUREMENT_RUNNING, BATTERY_DATA_QUERY_RUNNING, DISCHARGE_RUNNING, UNKNOWN_HW_STATUS);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      MEASUREMENT_RU\u2026\n      UNKNOWN_HW_STATUS)");
      BLOCK_START_BCT_ACTIONS_STATES = SetsKt.plus(var10000, BCT_ACTION_FINISHED_OR_ERROR_STATES);
      var10000 = EnumSet.of(MEASUREMENT_RUNNING, MEASUREMENT_INTERRUPTED);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      MEASUREMENT_RU\u2026 MEASUREMENT_INTERRUPTED)");
      STOP_MEASUREMENT_STATES = var10000;
      var10000 = EnumSet.of(DISCHARGE_RUNNING, DISCHARGE_INTERRUPTED);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      DISCHARGE_RUNN\u2026   DISCHARGE_INTERRUPTED)");
      STOP_DISCHARGE_STATES = var10000;
      BCT_ACTION_RUNNING_OR_INTERRUPTED_STATES = SetsKt.plus(STOP_MEASUREMENT_STATES, STOP_DISCHARGE_STATES);
      var10000 = EnumSet.of(MEASUREMENT_INTERRUPTED, DISCHARGE_INTERRUPTED);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      MEASUREMENT_IN\u2026D, DISCHARGE_INTERRUPTED)");
      INTERRUPTED_STATES = var10000;
      var10000 = EnumSet.of(BATTERY_DATA_QUERY_FINISHED, BATTERY_DATA_QUERY_RUNNING);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      BATTERY_DATA_Q\u2026_DATA_QUERY_RUNNING\n    )");
      JUST_CONTINUE_POLLING_STATES = var10000;
      var10000 = EnumSet.of(READY, BATTERY_DATA_QUERY_RUNNING, UNKNOWN_HW_STATUS);
      Intrinsics.checkNotNullExpressionValue(var10000, "of(\n      READY,\n      B\u2026\n      UNKNOWN_HW_STATUS)");
      BATTERY_NOT_YET_CONNECTED_STATES = var10000;
      CONNECT_BATTERY_SUCCESSFUL_STATES = SetsKt.plus(
         SetsKt.plus(BCT_ACTION_RUNNING_OR_INTERRUPTED_STATES, BCT_ACTION_FINISHED_OR_ERROR_STATES), BctOperationStatus.BATTERY_DATA_QUERY_FINISHED
      );
      BCT_BUSY_STATES = SetsKt.plus(BCT_ACTION_RUNNING_OR_INTERRUPTED_STATES, BctOperationStatus.BATTERY_DATA_QUERY_RUNNING);
      BCT_BUSY_OR_NOT_CONNECTED = SetsKt.plus(BCT_BUSY_STATES, BctOperationStatus.BCT_NOT_CONNECTED);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b \b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\t\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u001f\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u001f\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001e\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0007R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0007R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0007R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0007R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u001e\u0010#\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001f\u0010&\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\rR\u001f\u0010(\u001a\u0010\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00050\u00050\n\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\r\u00a8\u0006*",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus$Companion;",
            "",
            "()V",
            "BATTERY_NOT_YET_CONNECTED_STATES",
            "Ljava/util/EnumSet;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
            "getBATTERY_NOT_YET_CONNECTED_STATES",
            "()Ljava/util/EnumSet;",
            "BATTERY_QUERY_FINISHED_OR_ERROR",
            "BCT_ACTION_FINISHED_OR_ERROR_STATES",
            "",
            "kotlin.jvm.PlatformType",
            "getBCT_ACTION_FINISHED_OR_ERROR_STATES",
            "()Ljava/util/Set;",
            "BCT_ACTION_RUNNING_OR_INTERRUPTED_STATES",
            "getBCT_ACTION_RUNNING_OR_INTERRUPTED_STATES",
            "BCT_BUSY_OR_NOT_CONNECTED",
            "getBCT_BUSY_OR_NOT_CONNECTED",
            "BCT_BUSY_STATES",
            "getBCT_BUSY_STATES",
            "BLOCK_START_BCT_ACTIONS_STATES",
            "CONNECT_BATTERY_SUCCESSFUL_STATES",
            "getCONNECT_BATTERY_SUCCESSFUL_STATES",
            "DISCHARGE_FINISHED_OR_ERROR_STATES",
            "getDISCHARGE_FINISHED_OR_ERROR_STATES",
            "DISCHARGE_STATES",
            "getDISCHARGE_STATES",
            "INTERRUPTED_STATES",
            "getINTERRUPTED_STATES",
            "JUST_CONTINUE_POLLING_STATES",
            "getJUST_CONTINUE_POLLING_STATES",
            "MEASUREMENT_FINISHED_OR_ERROR_STATES",
            "getMEASUREMENT_FINISHED_OR_ERROR_STATES",
            "MEASUREMENT_STATES",
            "getMEASUREMENT_STATES",
            "REINIT_POSSIBLE_STATES",
            "STOP_DISCHARGE_STATES",
            "STOP_MEASUREMENT_STATES",
            "STORED_DATA_AVAILABLE_STATES",
            "getSTORED_DATA_AVAILABLE_STATES",
            "TERMINAL_STATES",
            "getTERMINAL_STATES",
            "eds-domain-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final EnumSet<BctOperationStatus> getMEASUREMENT_FINISHED_OR_ERROR_STATES() {
         return BctOperationStatus.access$getMEASUREMENT_FINISHED_OR_ERROR_STATES$cp();
      }

      @NotNull
      public final EnumSet<BctOperationStatus> getDISCHARGE_FINISHED_OR_ERROR_STATES() {
         return BctOperationStatus.access$getDISCHARGE_FINISHED_OR_ERROR_STATES$cp();
      }

      @NotNull
      public final EnumSet<BctOperationStatus> getMEASUREMENT_STATES() {
         return BctOperationStatus.access$getMEASUREMENT_STATES$cp();
      }

      @NotNull
      public final EnumSet<BctOperationStatus> getDISCHARGE_STATES() {
         return BctOperationStatus.access$getDISCHARGE_STATES$cp();
      }

      @NotNull
      public final Set<BctOperationStatus> getBCT_ACTION_FINISHED_OR_ERROR_STATES() {
         return BctOperationStatus.access$getBCT_ACTION_FINISHED_OR_ERROR_STATES$cp();
      }

      @NotNull
      public final Set<BctOperationStatus> getSTORED_DATA_AVAILABLE_STATES() {
         return BctOperationStatus.access$getSTORED_DATA_AVAILABLE_STATES$cp();
      }

      @NotNull
      public final Set<BctOperationStatus> getTERMINAL_STATES() {
         return BctOperationStatus.access$getTERMINAL_STATES$cp();
      }

      @NotNull
      public final Set<BctOperationStatus> getBCT_ACTION_RUNNING_OR_INTERRUPTED_STATES() {
         return BctOperationStatus.access$getBCT_ACTION_RUNNING_OR_INTERRUPTED_STATES$cp();
      }

      @NotNull
      public final EnumSet<BctOperationStatus> getINTERRUPTED_STATES() {
         return BctOperationStatus.access$getINTERRUPTED_STATES$cp();
      }

      @NotNull
      public final EnumSet<BctOperationStatus> getJUST_CONTINUE_POLLING_STATES() {
         return BctOperationStatus.access$getJUST_CONTINUE_POLLING_STATES$cp();
      }

      @NotNull
      public final EnumSet<BctOperationStatus> getBATTERY_NOT_YET_CONNECTED_STATES() {
         return BctOperationStatus.access$getBATTERY_NOT_YET_CONNECTED_STATES$cp();
      }

      @NotNull
      public final Set<BctOperationStatus> getCONNECT_BATTERY_SUCCESSFUL_STATES() {
         return BctOperationStatus.access$getCONNECT_BATTERY_SUCCESSFUL_STATES$cp();
      }

      @NotNull
      public final Set<BctOperationStatus> getBCT_BUSY_STATES() {
         return BctOperationStatus.access$getBCT_BUSY_STATES$cp();
      }

      @NotNull
      public final Set<BctOperationStatus> getBCT_BUSY_OR_NOT_CONNECTED() {
         return BctOperationStatus.access$getBCT_BUSY_OR_NOT_CONNECTED$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
