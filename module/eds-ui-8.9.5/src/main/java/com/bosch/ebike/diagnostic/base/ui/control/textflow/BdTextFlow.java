package com.bosch.ebike.diagnostic.base.ui.control.textflow;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.base.ui.listener.BdListenerUtils;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableListChangeListenerHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.layout.Region;
import javafx.scene.text.TextFlow;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdTextFlow extends TextFlow implements BdTextFlowBase {
   static final Logger LOGGER = LoggerFactory.getLogger(BdTextFlow.class);
   private final ObjectProperty<ObservableList<BdStylableText>> textPartsProperty = new SimpleObjectProperty<>();
   private final Map<BdStylableText, Node> textPartNodes = new HashMap<>();

   public BdTextFlow() {
      this.init();
   }

   public BdTextFlow(Node... children) {
      super(children);
      this.init();
   }

   protected void init() {
      ListenerHandle.<ObservableList<BdStylableText>>createFor(
            this.textPartsProperty,
            (prevTextParts, newTextParts) -> {
               Consumer<BdStylableText> onPartInfoRemoved = removedPartInfo -> {
                  Node node = this.textPartNodes.get(removedPartInfo);
                  if (node != null) {
                     this.getChildren().remove(node);
                     this.textPartNodes.remove(removedPartInfo);
                  }
               };
               if (prevTextParts != null) {
                  prevTextParts.forEach(onPartInfoRemoved);
               }

               if (newTextParts != null) {
                  Consumer<BdStylableText> onPartInfoAdded = addedPartInfo -> {
                     StringExpression textExpression = addedPartInfo.textExpression();
                     ObservableList<String> styleClasses = addedPartInfo.styleClasses();
                     BdText node = new BdText(textExpression);
                     ReadableListChangeListenerHandle<String> listenerHandle = ListenerHandle.<String>createReadableFor(
                           styleClasses,
                           addedStyleClass -> node.getStyleClass().add(addedStyleClass),
                           removedStyleClass -> node.getStyleClass().remove(removedStyleClass)
                        )
                        .readAndSubscribe();
                     BdListenerUtils.onceObjectRemoved(newTextParts, addedPartInfo, listenerHandle::unsubscribe);
                     BdListenerUtils.onceValueChanged(this.textPartsProperty, listenerHandle::unsubscribe);
                     this.getChildren().add(node);
                     this.textPartNodes.put(addedPartInfo, node);
                  };
                  ListenerHandle.createReadableFor(newTextParts, onPartInfoAdded, onPartInfoRemoved).readAndSubscribeUntilChangeOf(this.textPartsProperty);
               }
            }
         )
         .subscribe();
   }

   @Override
   protected double computeMinWidth(double height) {
      double minChildWidth = 0.0;

      for (Node child : this.getManagedChildren()) {
         if (child instanceof Region region) {
            minChildWidth = Math.max(minChildWidth, region.minWidth(-1.0));
         }

         if (child instanceof BdText text) {
            LOGGER.warn("Try to replace children of instance BdText with BdLabel to make the size BdTextFlow size requests to be properly computed");
            minChildWidth = Math.max(minChildWidth, text.createLayout().getLongestWordWidth(text.getText()));
         }
      }

      return this.getInsets().getLeft() + minChildWidth + this.getInsets().getRight();
   }

   @Override
   public ObjectProperty<ObservableList<BdStylableText>> textPartsProperty() {
      return this.textPartsProperty;
   }
}
