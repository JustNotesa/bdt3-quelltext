package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.sun.javafx.collections.ObservableListWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.ObservableList;
import javafx.geometry.Bounds;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.layout.Region;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SizeProperties {
   private static final Logger LOGGER = LoggerFactory.getLogger(SizeProperties.class);
   public static final ReadOnlyDoubleProperty USE_COMPUTED_SIZE_PROPERTY = new SimpleDoubleProperty(-1.0);

   public static double getHorInset(@NotNull Region region) {
      return region.snappedLeftInset() + region.snappedRightInset();
   }

   public static double getVerInset(@NotNull Region region) {
      return region.snappedTopInset() + region.snappedBottomInset();
   }

   public static SizeProperties.Dimension invert(@NotNull SizeProperties.Dimension dimension) {
      return dimension == SizeProperties.Dimension.WIDTH ? SizeProperties.Dimension.HEIGHT : SizeProperties.Dimension.WIDTH;
   }

   public static double getInset(@NotNull Region region, @NotNull SizeProperties.Dimension dimension) {
      return dimension == SizeProperties.Dimension.WIDTH ? getHorInset(region) : getVerInset(region);
   }

   public static ReadOnlyDoubleProperty insetProperty(@NotNull final Region region, @NotNull final SizeProperties.Dimension dimension) {
      return new SimpleDoubleProperty(getInset(region, dimension)) {
         final Runnable update = () -> this.set(SizeProperties.getInset(region, dimension));

         {
            ListenerHandle.createWeakReadableFor(region.insetsProperty(), this.update).readAndSubscribe();
         }
      };
   }

   public static boolean isRegionSizeCode(double size) {
      return size == -1.0 || size == Double.NEGATIVE_INFINITY;
   }

   public static double compensateOffsetFromSize(double size, double offset) {
      if (!isRegionSizeCode(size)) {
         size -= offset;
      }

      return size;
   }

   public static ReadOnlyDoubleProperty offsetCompensatedSizeProperty(@NotNull final ReadOnlyDoubleProperty sizeProperty, final double offset) {
      return new SimpleDoubleProperty() {
         final Runnable update = () -> this.set(SizeProperties.compensateOffsetFromSize(sizeProperty.get(), offset));

         {
            ListenerHandle.createWeakReadableFor(sizeProperty, this.update).readAndSubscribe();
         }
      };
   }

   public static ReadOnlyDoubleProperty offsetCompensatedSizeProperty(
      @NotNull final ReadOnlyDoubleProperty sizeProperty, @NotNull final ReadOnlyDoubleProperty offsetProperty
   ) {
      return new SimpleDoubleProperty() {
         final Runnable update = () -> this.set(SizeProperties.compensateOffsetFromSize(sizeProperty.get(), offsetProperty.get()));

         {
            ListenerHandle.createWeakReadableFor(sizeProperty, this.update).subscribe();
            ListenerHandle.createWeakReadableFor(offsetProperty, this.update).subscribe();
            this.update.run();
         }
      };
   }

   public static ReadOnlyDoubleProperty getSizeProperty(@NotNull Region region, @NotNull SizeProperties.Dimension dimension) {
      return dimension == SizeProperties.Dimension.WIDTH ? region.widthProperty() : region.heightProperty();
   }

   public static ReadOnlyDoubleProperty insetCompensatedSizeProperty(@NotNull final Region region, @NotNull final SizeProperties.Dimension dimension) {
      return new SimpleDoubleProperty() {
         final ReadOnlyDoubleProperty sizeProperty = SizeProperties.getSizeProperty(region, dimension);
         final ReadOnlyDoubleProperty insetProperty = SizeProperties.insetProperty(region, dimension);
         final ReadOnlyDoubleProperty insetCompensatedSizeProperty = SizeProperties.offsetCompensatedSizeProperty(this.sizeProperty, this.insetProperty);
         final Runnable update = () -> this.setValue(this.insetCompensatedSizeProperty.getValue());

         {
            ListenerHandle.createWeakReadableFor(this.insetCompensatedSizeProperty, this.update).readAndSubscribe();
         }
      };
   }

   public static DoubleProperty getSizeTypeProperty(@NotNull Region region, @NotNull SizeProperties.Dimension dimension, @NotNull SizeProperties.Type type) {
      if (type == SizeProperties.Type.MIN) {
         return dimension == SizeProperties.Dimension.WIDTH ? region.minWidthProperty() : region.minHeightProperty();
      } else if (type == SizeProperties.Type.PREF) {
         return dimension == SizeProperties.Dimension.WIDTH ? region.prefWidthProperty() : region.prefHeightProperty();
      } else {
         return dimension == SizeProperties.Dimension.WIDTH ? region.maxWidthProperty() : region.maxHeightProperty();
      }
   }

   public static ReadOnlyDoubleProperty insetCompensatedSizeTypeProperty(
      @NotNull final Region region, @NotNull final SizeProperties.Dimension dimension, @NotNull final SizeProperties.Type type
   ) {
      return new SimpleDoubleProperty() {
         final ReadOnlyDoubleProperty sizeTypeProperty = SizeProperties.getSizeTypeProperty(region, dimension, type);
         final ReadOnlyDoubleProperty insetProperty = SizeProperties.insetProperty(region, dimension);
         final ReadOnlyDoubleProperty insetCompensatedSizeTypeProperty = SizeProperties.offsetCompensatedSizeProperty(this.sizeTypeProperty, this.insetProperty);
         final Runnable update = () -> this.setValue(this.insetCompensatedSizeTypeProperty.getValue());

         {
            ListenerHandle.createWeakReadableFor(this.insetCompensatedSizeTypeProperty, this.update).readAndSubscribe();
         }
      };
   }

   public static void bindInsetCompensatedSizeTypeProperty(
      @NotNull Region targetRegion, Region sourceRegion, @NotNull SizeProperties.Dimension dimension, @NotNull SizeProperties.Type type
   ) {
      getSizeTypeProperty(targetRegion, dimension, type).bind(insetCompensatedSizeTypeProperty(sourceRegion, dimension, type));
   }

   public static ReadOnlyDoubleProperty getComputedSizeProperty(
      @NotNull HasComputedSizeProperties instance, @NotNull SizeProperties.Dimension dimension, @NotNull SizeProperties.Type type
   ) {
      if (type == SizeProperties.Type.MIN) {
         return dimension == SizeProperties.Dimension.WIDTH ? instance.computedMinWidthProperty() : instance.computedMinHeightProperty();
      } else if (type == SizeProperties.Type.PREF) {
         return dimension == SizeProperties.Dimension.WIDTH ? instance.computedPrefWidthProperty() : instance.computedPrefHeightProperty();
      } else {
         return dimension == SizeProperties.Dimension.WIDTH ? instance.computedMaxWidthProperty() : instance.computedMaxHeightProperty();
      }
   }

   public static Function<Double, Double> getSizeEvaluationMethod(
      @NotNull Region region, @NotNull SizeProperties.Dimension dimension, @NotNull SizeProperties.Type type
   ) {
      if (type == SizeProperties.Type.MIN) {
         return dimension == SizeProperties.Dimension.WIDTH ? region::minWidth : region::minHeight;
      } else if (type == SizeProperties.Type.PREF) {
         return dimension == SizeProperties.Dimension.WIDTH ? region::prefWidth : region::prefHeight;
      } else {
         return dimension == SizeProperties.Dimension.WIDTH ? region::maxWidth : region::maxHeight;
      }
   }

   public static ReadOnlyDoubleProperty computedSizeProperty(
      @NotNull final Function<Double, Double> computeSize,
      @NotNull final ReadOnlyDoubleProperty forSizeProperty,
      @NotNull final ObservableList<ObservableValue<?>> dependencies
   ) {
      return new SimpleDoubleProperty() {
         Consumer<ObservableValue<?>> handleDependency;
         boolean doUpdate = false;
         final Consumer<Number> helper;
         final Consumer<ObservableValue<?>> onDependencyAdded;
         final Runnable update = () -> {
            if (this.doUpdate) {
               this.setValue(computeSize.apply(forSizeProperty.get()));
            }
         };

         {
            this.helper = forSize -> {
               if (forSize != null && (Double)forSize != -1.0 && !dependencies.contains(forSizeProperty)) {
                  SizeProperties.LOGGER.warn("CAUTION: forSizeProperty does change but is NOT listed as depencendy");
               }
            };
            ListenerHandle.createWeakReadableFor(forSizeProperty, this.helper).readAndSubscribe();
            this.onDependencyAdded = dependency -> ListenerHandle.createWeakReadableFor(dependency, this.update)
               .readAndSubscribeUntilObjectRemoved(dependencies, dependency);
            ListenerHandle.createWeakReadableFor(dependencies, this.onDependencyAdded, null).readAndSubscribe();
            this.doUpdate = true;
            this.update.run();
         }
      };
   }

   public static ReadOnlyDoubleProperty computedSizeProperty(
      @NotNull final Parent parent, @NotNull final Function<Double, Double> computeSize, @NotNull final ReadOnlyDoubleProperty forSizeProperty
   ) {
      return new SimpleDoubleProperty() {
         final Map<Node, Runnable> childCleanupActions = new WeakHashMap<>();
         final Consumer<Node> onChildAdded;
         final Consumer<Node> onChildRemoved;
         final Consumer<Boolean> onNeedsLayoutChanged;
         boolean doUpdate = false;
         final Runnable update = () -> {
            if (this.doUpdate) {
               this.setValue(computeSize.apply(forSizeProperty.get()));
            }
         };

         {
            this.onChildAdded = addedChild -> {
               ReadableChangeListenerHandle<Bounds> listenerHandle = ListenerHandle.createWeakReadableFor(addedChild.layoutBoundsProperty(), this.update)
                  .readAndSubscribe();
               this.childCleanupActions.put(addedChild, () -> listenerHandle.unsubscribe());
            };
            this.onChildRemoved = removedChild -> {
               Runnable cleanupAction = this.childCleanupActions.remove(removedChild);
               if (cleanupAction != null) {
                  cleanupAction.run();
               }
            };
            this.onNeedsLayoutChanged = needsLayout -> {
               if (!needsLayout) {
                  this.update.run();
               }
            };
            ListenerHandle.createWeakReadableFor(parent.getChildrenUnmodifiable(), this.onChildAdded, this.onChildRemoved).readAndSubscribe();
            ListenerHandle.createWeakReadableFor(forSizeProperty, this.update).subscribe();
            ListenerHandle.createWeakReadableFor(parent.needsLayoutProperty(), this.onNeedsLayoutChanged).subscribe();
            this.doUpdate = true;
            this.update.run();
         }
      };
   }

   public static ReadOnlyDoubleProperty evaluatedPrefSizeProperty(
      @NotNull final ReadOnlyDoubleProperty prefSizeProperty, @Nullable final Supplier<ReadOnlyDoubleProperty> computedPrefSizePropertyProvider
   ) {
      return new SimpleDoubleProperty() {
         ReadOnlyDoubleProperty _computedPrefSizeProperty = null;
         final Consumer<Number> onComputedPrefSizeChanged = this::setValue;
         final Consumer<Number> onPrefSizeChanged = prefSize -> {
            try {
               if ((Double)prefSize == -1.0) {
                  if (this._computedPrefSizeProperty == null) {
                     if (computedPrefSizePropertyProvider == null) {
                        throw new SizeProperties.EvaluationException(
                           "Region.USE_COMPUTED_SIZE configured as pref size property, with no such functionality provided"
                        );
                     }

                     this._computedPrefSizeProperty = computedPrefSizePropertyProvider.get();
                  }

                  ListenerHandle.createWeakReadableFor(this._computedPrefSizeProperty, this.onComputedPrefSizeChanged)
                     .readAndSubscribeUntilChangeOf(prefSizeProperty);
               } else {
                  if ((Double)prefSize == Double.NEGATIVE_INFINITY) {
                     throw new SizeProperties.EvaluationException("Region.USE_PREF_SIZE configured as pref size property (invalid)");
                  }

                  this.setValue(prefSize);
               }
            } catch (Exception e) {
               SizeProperties.LOGGER.error(e.getMessage(), e);
            }
         };

         {
            ListenerHandle.createWeakReadableFor(prefSizeProperty, this.onPrefSizeChanged).readAndSubscribe();
         }
      };
   }

   public static ReadOnlyDoubleProperty evaluatedSizeLimitProperty(
      @NotNull final ReadOnlyDoubleProperty sizeLimitProperty,
      @Nullable final Supplier<ReadOnlyDoubleProperty> computedSizeLimitPropertyProvider,
      @NotNull final ReadOnlyDoubleProperty prefSizeProperty,
      @Nullable final Supplier<ReadOnlyDoubleProperty> computedPrefSizePropertyProvider
   ) {
      return new SimpleDoubleProperty() {
         ReadOnlyDoubleProperty _computedSizeLimitProperty = null;
         ReadOnlyDoubleProperty _evaluatedPrefSizeProperty = null;
         final Consumer<Number> onComputedSizeLimitChanged = this::setValue;
         final Consumer<Number> onSizeLimitChanged = sizeLimit -> {
            try {
               if ((Double)sizeLimit == -1.0) {
                  if (this._computedSizeLimitProperty == null) {
                     if (computedSizeLimitPropertyProvider == null) {
                        throw new SizeProperties.EvaluationException(
                           "Region.USE_COMPUTED_SIZE configured as size limit property, with no such functionality provided"
                        );
                     }

                     this._computedSizeLimitProperty = computedSizeLimitPropertyProvider.get();
                  }

                  ListenerHandle.createWeakReadableFor(this._computedSizeLimitProperty, this.onComputedSizeLimitChanged)
                     .readAndSubscribeUntilChangeOf(sizeLimitProperty);
               } else if ((Double)sizeLimit == Double.NEGATIVE_INFINITY) {
                  if (this._evaluatedPrefSizeProperty == null) {
                     this._evaluatedPrefSizeProperty = SizeProperties.evaluatedPrefSizeProperty(prefSizeProperty, computedPrefSizePropertyProvider);
                  }

                  ListenerHandle.createWeakReadableFor(this._evaluatedPrefSizeProperty, this.onComputedSizeLimitChanged)
                     .readAndSubscribeUntilChangeOf(sizeLimitProperty);
               } else {
                  this.setValue(sizeLimit);
               }
            } catch (Exception e) {
               SizeProperties.LOGGER.error(e.getMessage(), e);
            }
         };

         {
            ListenerHandle.createWeakReadableFor(sizeLimitProperty, this.onSizeLimitChanged).readAndSubscribe();
         }
      };
   }

   public static ReadOnlyDoubleProperty layoutSizeProperty(@NotNull final Node node, @NotNull final SizeProperties.Dimension dimension) {
      return new SimpleDoubleProperty() {
         final Consumer<Bounds> update = bounds -> this.set(dimension == SizeProperties.Dimension.WIDTH ? bounds.getWidth() : bounds.getHeight());

         {
            ListenerHandle.createWeakReadableFor(node.layoutBoundsProperty(), this.update).readAndSubscribe();
         }
      };
   }

   public static ReadOnlyDoubleProperty evaluatedSizeProperty(
      @NotNull Region region, @NotNull SizeProperties.Dimension dimension, @NotNull SizeProperties.Type type
   ) {
      DoubleProperty prefSizeProperty = getSizeTypeProperty(region, dimension, SizeProperties.Type.PREF);
      Supplier<ReadOnlyDoubleProperty> computedPrefSizePropertySupplier = null;
      if (region instanceof HasComputedSizeProperties) {
         computedPrefSizePropertySupplier = () -> getComputedSizeProperty((HasComputedSizeProperties)region, dimension, SizeProperties.Type.PREF);
      }

      if (type == SizeProperties.Type.PREF) {
         return evaluatedPrefSizeProperty(prefSizeProperty, computedPrefSizePropertySupplier);
      }

      DoubleProperty sizeLimitProperty = getSizeTypeProperty(region, dimension, type);
      Supplier<ReadOnlyDoubleProperty> computedSizeLimitPropertySupplier = null;
      if (region instanceof HasComputedSizeProperties) {
         computedSizeLimitPropertySupplier = () -> getComputedSizeProperty((HasComputedSizeProperties)region, dimension, type);
      }

      return evaluatedSizeLimitProperty(sizeLimitProperty, computedSizeLimitPropertySupplier, prefSizeProperty, computedPrefSizePropertySupplier);
   }

   public static ObservableList<ReadOnlyDoubleProperty> evaluatedNodeSizeProperties(
      @NotNull final ObservableList<Node> children, @NotNull final SizeProperties.Dimension dimension, @NotNull final SizeProperties.Type type
   ) {
      return new ObservableListWrapper<ReadOnlyDoubleProperty>(new ArrayList()) {
         final Consumer<Node> onChildAdded;
         final Consumer<Node> onChildRemoved;
         final Map<Node, ReadOnlyDoubleProperty> child2property = new WeakHashMap<>();

         {
            this.onChildAdded = child -> {
               if (child instanceof Region) {
                  ReadOnlyDoubleProperty evaluatedSizeProperty = SizeProperties.evaluatedSizeProperty((Region)child, dimension, type);
                  this.add(evaluatedSizeProperty);
                  this.child2property.put(child, evaluatedSizeProperty);
               } else {
                  SizeProperties.LOGGER.error("size properties can NOT be evaluated for children NOT extending from Region");
               }
            };
            this.onChildRemoved = child -> this.remove(this.child2property.remove(child));
            ListenerHandle.createWeakReadableFor(children, this.onChildAdded, this.onChildRemoved).readAndSubscribe();
         }
      };
   }

   public enum Dimension {
      WIDTH,
      HEIGHT;
   }

   public static class EvaluationException extends RuntimeException {
      private static final long serialVersionUID = 6854910212559702374L;

      public EvaluationException(String message) {
         super(message);
      }
   }

   public enum Type {
      MIN,
      PREF,
      MAX;
   }
}
