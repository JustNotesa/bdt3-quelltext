package com.bosch.ebike.diagnostic.bdp.ui.common.view;

import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import kotlin.Metadata;
import kotlinbruecke.KotlinBruecke;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "()V",
         "doInit",
         "",
         "startSubscriptions",
         "stopSubscriptions",
         "eds-bdp-ui"
   }
)
public abstract class BdModel extends AbstractUiService {
   public BdModel() {
      super(null, 1, null);
   }

   @Override
   protected void doInit() {
   }

   public void startSubscriptions() {
      KotlinBruecke.JobKt_cancelChildren$default(this.getScope().getCoroutineContext(), null, 1, null);
   }

   public void stopSubscriptions() {
      KotlinBruecke.JobKt_cancelChildren$default(this.getScope().getCoroutineContext(), null, 1, null);
   }
}
