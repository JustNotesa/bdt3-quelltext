package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.service.IService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\bf\u0018\u0000 \n2\u00020\u0001:\u0001\nR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "bes2Bike",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "getBes2Bike",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "bes2Pid",
         "",
         "getBes2Pid",
         "Companion",
         "eds-domain-bes2"
   }
)
public interface Bes2BikeConnectionStateService extends IService {
   @NotNull
   Bes2BikeConnectionStateService.Companion Companion = Bes2BikeConnectionStateService.Companion.$$INSTANCE;
   short BOSCH_VID = 4236;

   @NotNull
   StateFlow<Short> getBes2Pid();

   @NotNull
   StateFlow<Boolean> getBes2Bike();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\n\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeConnectionStateService$Companion;",
            "",
            "()V",
            "BOSCH_VID",
            "",
            "boschBes2PidList",
            "",
            "",
            "getBoschBes2PidList",
            "()Ljava/util/List;",
            "boschBes3PidList",
            "getBoschBes3PidList",
            "eds-domain-bes2"
      }
   )
   final class Companion {
      static final Bes2BikeConnectionStateService.Companion $$INSTANCE = new Bes2BikeConnectionStateService.Companion();
      public static final short BOSCH_VID = 4236;
      @NotNull
      private static final List<Integer> boschBes2PidList;
      @NotNull
      private static final List<Integer> boschBes3PidList;

      private Companion() {
      }

      @NotNull
      public final List<Integer> getBoschBes2PidList() {
         return boschBes2PidList;
      }

      @NotNull
      public final List<Integer> getBoschBes3PidList() {
         return boschBes3PidList;
      }

      static {
         Integer[] pidArray = new Integer[]{385, 386, 340, 341, 342, 343, 373, 390, 392, 391, 402, 403, 420, 419, 441, 440, 395, 396};
         boschBes2PidList = CollectionsKt.listOf(pidArray);
         pidArray = new Integer[]{447, 448, 451, 452, 453, 454, 461, 462};
         boschBes3PidList = CollectionsKt.listOf(pidArray);
      }
   }
}
