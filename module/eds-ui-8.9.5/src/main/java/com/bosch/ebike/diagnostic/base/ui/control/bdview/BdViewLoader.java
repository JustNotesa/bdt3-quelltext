package com.bosch.ebike.diagnostic.base.ui.control.bdview;

import de.saxsys.mvvmfx.ViewTuple;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BooleanSupplier;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.Parent;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdViewLoader<T extends BdViewModel> {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdViewLoader.class);
   private final BdFluentViewLoader delegateViewLoader;
   private final BooleanProperty viewAssignedProperty;
   private final BooleanProperty loadedProperty;
   private final ObjectProperty<Parent> viewNodeProperty;
   private final ObjectProperty<T> viewModelProperty;
   private BooleanSupplier viewLoader = () -> false;
   private List<BdViewLoader.OnViewLoadedAction<T>> onViewLoadedActions = new ArrayList<>();

   private BdViewLoader(BdFluentViewLoader viewLoader) {
      this.delegateViewLoader = viewLoader;
      this.viewAssignedProperty = new SimpleBooleanProperty(false);
      this.loadedProperty = new SimpleBooleanProperty(false);
      this.viewNodeProperty = new SimpleObjectProperty<Parent>() {
         public Parent get() {
            if (BdViewLoader.this.viewAssignedProperty.get() && !BdViewLoader.this.loadedProperty.get()) {
               BdViewLoader.LOGGER.debug("Trying to access a view node before being loaded...");
            }

            return (Parent)super.get();
         }
      };
      this.viewModelProperty = new SimpleObjectProperty<T>() {
         public T get() {
            if (BdViewLoader.this.viewAssignedProperty.get() && !BdViewLoader.this.loadedProperty.get()) {
               BdViewLoader.LOGGER.debug("Trying to access a view node before being loaded...");
            }

            return (T)super.get();
         }
      };
   }

   public void addListener(BdViewLoader.OnViewLoadedAction<T> action) {
      if (this.isLoaded()) {
         action.perform(this.getViewNode(), this.getViewModel());
      } else {
         this.onViewLoadedActions.add(action);
      }
   }

   public <U extends BdView<V>, V extends T> BdViewLoader(BdFluentViewLoader viewLoader, Class<U> explicitViewClass) {
      this(viewLoader, explicitViewClass, null);
   }

   public <U extends BdView<V>, V extends T> BdViewLoader(BdFluentViewLoader viewLoader, Class<U> explicitViewClass, @Nullable V viewModel) {
      this(viewLoader);
      this.assignViewClass(explicitViewClass, viewModel);
   }

   public synchronized ReadOnlyBooleanProperty viewAssignedProperty() {
      return this.viewAssignedProperty;
   }

   public synchronized ReadOnlyBooleanProperty loadedProperty() {
      return this.loadedProperty;
   }

   public synchronized ReadOnlyObjectProperty<Parent> viewNodeProperty() {
      return this.viewNodeProperty;
   }

   public synchronized ReadOnlyObjectProperty<T> viewModelProperty() {
      return this.viewModelProperty;
   }

   public synchronized boolean load() {
      return this.viewLoader.getAsBoolean();
   }

   public synchronized boolean isViewAssigned() {
      return this.viewAssignedProperty.get();
   }

   public synchronized boolean isLoaded() {
      return this.loadedProperty.get();
   }

   public synchronized Parent getViewNode() {
      return this.viewNodeProperty.get();
   }

   public synchronized T getViewModel() {
      return this.viewModelProperty.get();
   }

   public <U extends BdView<V>, V extends T> void assignViewClass(Class<U> explicitViewClass, @Nullable V explicitViewModel) {
      if (null != explicitViewClass) {
         this.viewLoader = () -> {
            if (!this.loadedProperty.get()) {
               ViewTuple<U, V> viewTuple;
               if (explicitViewModel != null) {
                  viewTuple = this.delegateViewLoader.load(explicitViewClass, explicitViewModel);
               } else {
                  viewTuple = this.delegateViewLoader.load(explicitViewClass);
               }

               this.loadedProperty.set(true);
               this.viewNodeProperty.set(viewTuple.getView());
               this.viewModelProperty.set((T)((BdViewModel)viewTuple.getViewModel()));

               for (BdViewLoader.OnViewLoadedAction<T> action : this.onViewLoadedActions) {
                  action.perform(viewTuple.getView(), (T)((BdViewModel)viewTuple.getViewModel()));
               }
            }

            return true;
         };
         this.viewAssignedProperty.set(true);
      } else {
         this.viewLoader = () -> false;
         this.viewAssignedProperty.set(false);
      }

      this.loadedProperty.set(false);
      this.viewNodeProperty.set(null);
      this.viewModelProperty.set(null);
   }

   @FunctionalInterface
   public interface OnViewLoadedAction<T> {
      void perform(Parent parent, T viewModel);
   }
}
