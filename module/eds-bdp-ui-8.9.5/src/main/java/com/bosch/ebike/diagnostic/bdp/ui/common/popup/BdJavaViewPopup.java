package com.bosch.ebike.diagnostic.bdp.ui.common.popup;

import com.bosch.ebike.diagnostic.base.ui.control.base.BdStackPane;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdFluentViewLoader;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdJavaView;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.ViewTuple;
import java.lang.reflect.ParameterizedType;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BdJavaViewPopup<V extends BdJavaView<VM>, VM extends BdViewModel, T> extends BdStackPane implements BdViewPopupBase<V, VM, T> {
   @Inject
   protected BdPopupManager manager;
   private final V view;
   private final VM viewModel;
   private final BdPopup<T> popup;
   private final int context;
   private final int priorityLevel;

   @Deprecated(since = "3.5.0", forRemoval = false)
   public BdJavaViewPopup(Consumer<T> listener, int context, int priorityLevel) {
      this(listener, context, priorityLevel, new BdFluentViewLoader());
   }

   public BdJavaViewPopup(Consumer<T> listener, int context, int priorityLevel, BdFluentViewLoader viewLoader) {
      this.context = context;
      this.priorityLevel = priorityLevel;
      Class<V> viewClass = (Class<V>)((ParameterizedType)this.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
      ViewTuple<V, VM> viewTuple = viewLoader.loadJavaView(viewClass);
      this.view = viewTuple.getCodeBehind();
      this.viewModel = viewTuple.getViewModel();
      this.popup = new BdPopup<>(this.getContext(), this.getPriorityLevel(), listener, viewTuple.getView());
   }

   @Override
   public void show() {
      this.prepareBeforeShow();
      this.manager.showPopup(this.getPopup());
   }

   @Override
   public boolean isShown() {
      return this.manager.isShowingOrInQueue(this.getPopup());
   }

   @Override
   public void close(@Nullable T result) {
      this.getPopup().popupDone(result);
      this.viewModel.unload();
   }

   public V getView() {
      return this.view;
   }

   @Override
   public VM getViewModel() {
      return this.viewModel;
   }

   @NotNull
   @Override
   public int getPriorityLevel() {
      return this.priorityLevel;
   }

   @NotNull
   @Override
   public int getContext() {
      return this.context;
   }

   @Override
   public BdPopup<T> getPopup() {
      return this.popup;
   }

   protected void prepareBeforeShow() {
      this.viewModel.load();
   }
}
