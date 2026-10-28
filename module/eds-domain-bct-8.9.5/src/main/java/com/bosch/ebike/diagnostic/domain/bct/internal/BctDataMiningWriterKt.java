package com.bosch.ebike.diagnostic.domain.bct.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
   d2 = {"JSON_KEY_BBP_DATA", "", "JSON_KEY_BCT_DATA_MINING", "JSON_KEY_BCT_SERIAL_NUMBER", "JSON_KEY_MEASURED_CAPACITY", "eds-domain-bct"}
)
public final class BctDataMiningWriterKt {
   @NotNull
   public static final String JSON_KEY_BCT_DATA_MINING = "BCT_DATA_MINING";
   @NotNull
   public static final String JSON_KEY_BBP_DATA = "BBP_DATA";
   @NotNull
   public static final String JSON_KEY_BCT_SERIAL_NUMBER = "BCT_SERIAL_NUMBER";
   @NotNull
   public static final String JSON_KEY_MEASURED_CAPACITY = "MEASURED_CAPACITY";
}
