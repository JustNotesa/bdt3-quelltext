package com.bosch.ebike.diagnostic.common.common.service;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/service/CoroutineBindings;",
         "",
         "()V",
         "DP_DEFAULT",
         "",
         "DP_IO",
         "DP_SINGLE_THREADED",
         "SCOPE",
         "eds-common"
   }
)
public final class CoroutineBindings {
   @NotNull
   public static final CoroutineBindings INSTANCE = new CoroutineBindings();
   @NotNull
   public static final String SCOPE = "CoroutineScope_DefaultScope";
   @NotNull
   public static final String DP_DEFAULT = "Dispatcher_Default";
   @NotNull
   public static final String DP_IO = "Dispatcher_IO";
   @NotNull
   public static final String DP_SINGLE_THREADED = "Dispatcher_SingleThreaded";

   private CoroutineBindings() {
   }
}
