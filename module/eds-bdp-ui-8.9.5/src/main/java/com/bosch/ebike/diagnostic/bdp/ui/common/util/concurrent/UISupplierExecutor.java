package com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent;

import java.util.function.Supplier;

public interface UISupplierExecutor {
   <T> T runSupplierAndWait(Supplier<T> supplier);
}
