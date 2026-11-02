package com.bosch.ebike.diagnostic.base.ui.listener;

import javafx.collections.ListChangeListener;
import javafx.collections.ListChangeListener.Change;

public interface OnItemsAddedOrRemovedBase<T> extends ListChangeListener<T> {
   void onChanged(Change<? extends T> change, boolean forceRunOnItemsChanged);
}
