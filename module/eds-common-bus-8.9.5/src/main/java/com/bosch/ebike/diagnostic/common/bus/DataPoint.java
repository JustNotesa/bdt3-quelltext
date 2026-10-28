package com.bosch.ebike.diagnostic.common.bus;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;", "T", "Lcom/bosch/ebike/diagnostic/common/bus/Addressable;", "()V", "eds-common-bus"}
)
public abstract class DataPoint<T> extends Addressable {
}
