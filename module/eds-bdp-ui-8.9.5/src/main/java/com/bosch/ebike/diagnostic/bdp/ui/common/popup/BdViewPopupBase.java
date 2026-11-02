package com.bosch.ebike.diagnostic.bdp.ui.common.popup;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import org.jetbrains.annotations.Nullable;

public interface BdViewPopupBase<V, VM extends BdViewModel, T> extends BdPopupControl<T> {
   boolean isShown();

   @Override
   void close(@Nullable T result);

   V getView();

   VM getViewModel();

   int getPriorityLevel();

   int getContext();

   BdPopup<T> getPopup();
}
