package com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup;

import org.jetbrains.annotations.Nullable;

public interface BdPopupControl<T> {
   void show();

   void close(@Nullable T result);
}
