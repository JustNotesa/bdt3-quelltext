package com.bosch.ebike.diagnostic.bdp.ui.common.service;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
   d2 = {"Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/CoroutineUiBindings;", "", "()V", "DP_JAVAFX", "", "eds-bdp-ui"}
)
public final class CoroutineUiBindings {
   @NotNull
   public static final CoroutineUiBindings INSTANCE = new CoroutineUiBindings();
   @NotNull
   public static final String DP_JAVAFX = "Dispatcher_JavaFX";

   private CoroutineUiBindings() {
   }
}
