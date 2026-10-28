package com.bosch.ebike.diagnostic.base.ui.control.bdview;

import de.saxsys.mvvmfx.FluentViewLoader;
import de.saxsys.mvvmfx.FxmlView;
import de.saxsys.mvvmfx.JavaView;
import de.saxsys.mvvmfx.ViewModel;
import de.saxsys.mvvmfx.ViewTuple;
import java.util.Objects;
import javax.inject.Singleton;

@Singleton
public class BdFluentViewLoader {
   public <V extends FxmlView<M>, M extends ViewModel> ViewTuple<V, M> load(Class<V> viewType) {
      return FluentViewLoader.<V, M>fxmlView(viewType).load();
   }

   public <V extends FxmlView<? extends M>, M extends ViewModel> ViewTuple<V, M> load(Class<V> viewType, M viewModel) {
      return (ViewTuple<V, M>)FluentViewLoader.fxmlView(viewType).viewModel(Objects.requireNonNull(viewModel)).load();
   }

   public <V extends JavaView<? extends M>, M extends ViewModel> ViewTuple<V, M> loadJavaView(Class<V> viewType) {
      return (ViewTuple<V, M>)FluentViewLoader.javaView(viewType).load();
   }
}
