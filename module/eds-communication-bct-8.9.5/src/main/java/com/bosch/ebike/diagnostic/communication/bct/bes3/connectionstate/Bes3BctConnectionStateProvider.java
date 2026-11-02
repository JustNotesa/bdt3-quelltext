package com.bosch.ebike.diagnostic.communication.bct.bes3.connectionstate;

import com.bosch.ebike.diagnostic.common.common.Initializable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionStateProvider;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "addBctConnectionStateListener",
         "",
         "bctConnectionStateListener",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/connectionstate/Bes3BctConnectionStateListener;",
         "eds-communication-bct"
   }
)
public interface Bes3BctConnectionStateProvider extends Initializable {
   void addBctConnectionStateListener(@NotNull Bes3BctConnectionStateListener bctConnectionStateListener);
}
