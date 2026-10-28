package com.bosch.ebike.diagnostic.base.ui.property.sizeproperties;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.lang.ref.WeakReference;
import java.util.function.Consumer;
import javafx.beans.property.ReadOnlyDoubleProperty;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import org.jetbrains.annotations.NotNull;

public class LabelSizeProperties {
   public static double evaluateSize(@NotNull Label label, @NotNull SizeProperties.Dimension dimension, @NotNull SizeProperties.Type type) {
      double forSize = SizeProperties.getSizeProperty(label, SizeProperties.invert(dimension)).get();
      if (dimension == SizeProperties.Dimension.HEIGHT && type == SizeProperties.Type.MIN) {
         forSize -= SizeProperties.insetProperty(label, SizeProperties.invert(dimension)).get();
      }

      return SizeProperties.getSizeEvaluationMethod(label, dimension, type).apply(forSize);
   }

   public static ReadOnlyDoubleProperty evaluatedSizeProperty(
      @NotNull final ReadOnlyObjectProperty<Label> labelProperty, @NotNull final SizeProperties.Dimension dimension, @NotNull final SizeProperties.Type type
   ) {
      return new SimpleDoubleProperty() {
         private WeakReference<SimpleDoubleProperty> weakThis = new WeakReference<>(this);
         private final Runnable update = () -> {
            SimpleDoubleProperty thisRef = this.weakThis.get();
            if (thisRef != null) {
               thisRef.setValue(labelProperty.get() != null ? LabelSizeProperties.evaluateSize(labelProperty.get(), dimension, type) : null);
            }
         };
         @NotNull
         private final Consumer<Boolean> onNeedsLayoutChanged = needsLayout -> {
            if (!needsLayout) {
               this.update.run();
            }
         };
         @NotNull
         private final Consumer<Node> onGraphicChanged = graphic -> {
            if (graphic != null) {
               ReadOnlyDoubleProperty invertedSizeProperty = SizeProperties.getSizeProperty((Region)graphic, SizeProperties.invert(dimension));
               ListenerHandle.createWeakReadableFor(invertedSizeProperty, this.update).subscribeUntilChangeOf(labelProperty);
               ListenerHandle.createWeakReadableFor(((Region)graphic).needsLayoutProperty(), this.onNeedsLayoutChanged).subscribeUntilChangeOf(labelProperty);
            }

            this.update.run();
         };
         @NotNull
         private final Consumer<Label> onLabelChanged = label -> {
            if (label != null) {
               ListenerHandle.createWeakReadableFor(label.insetsProperty(), this.update).subscribeUntilChangeOf(labelProperty);
               ListenerHandle.createWeakReadableFor(label.graphicProperty(), this.onGraphicChanged).readAndSubscribeUntilChangeOf(labelProperty);
            }

            this.update.run();
         };

         {
            ListenerHandle.createWeakReadableFor(labelProperty, this.onLabelChanged).readAndSubscribe();
         }
      };
   }
}
