package com.bosch.ebike.diagnostic.base.ui.control.container;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.event.EventHandler;
import javafx.event.EventTarget;
import javafx.event.EventType;
import javafx.geometry.Orientation;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;

public class BdResizeNode extends StackPane {
   public static final String SEPARATOR_VERTICAL_ID = "separatorVertical";
   public static final String SEPARATOR_HORIZONTAL_ID = "separatorHorizontal";
   private final BdResizeNode.ResizeHandler resizeHandler = new BdResizeNode.ResizeHandler();
   private final BooleanProperty resizingProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty resizableProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty horResizableProperty = new SimpleBooleanProperty(false);
   private Node horResizeNode = null;
   private final BooleanProperty verResizableProperty = new SimpleBooleanProperty(true);
   private Node verResizeNode = null;
   private final DoubleProperty desiredWidth = new SimpleDoubleProperty();
   private final DoubleProperty desiredHeight = new SimpleDoubleProperty();

   public BdResizeNode() {
      this.initDependencies();
   }

   public void setResizableNode(Orientation orientation, Node node) {
      if (null == node) {
         throw new IllegalArgumentException("Node must not be null");
      }

      switch (orientation) {
         case VERTICAL:
            this.verResizeNode = node;
            this.verResizeNode.setId("separatorVertical");
            this.verResizableProperty.set(true);
            break;
         case HORIZONTAL:
            this.horResizeNode = node;
            this.horResizeNode.setId("separatorHorizontal");
            this.horResizableProperty.set(true);
            break;
         default:
            throw new IllegalArgumentException("Invalid orientation");
      }
   }

   void initDependencies() {
      this.resizableProperty.bind(this.horResizableProperty.or(this.verResizableProperty));
      ListenerHandle.<Boolean>createReadableFor(this.resizableProperty, () -> {
         if (this.resizableProperty.get()) {
            this.addEventHandler(MouseEvent.ANY, this.resizeHandler);
         } else {
            this.removeEventHandler(MouseEvent.ANY, this.resizeHandler);
            if (null != this.getScene()) {
               this.getScene().setCursor(Cursor.DEFAULT);
            }

            this.resizingProperty.set(false);
         }
      }).readAndSubscribe();
      this.prefWidthProperty()
         .bind(Bindings.createDoubleBinding(() -> Math.min(this.desiredWidth.get(), this.getMaxWidth()), this.desiredWidth, this.maxWidthProperty()));
      this.prefHeightProperty()
         .bind(Bindings.createDoubleBinding(() -> Math.min(this.desiredHeight.get(), this.getMaxWidth()), this.desiredHeight, this.maxHeightProperty()));
   }

   void resizeActionVertical(MouseEvent mouseEvent) {
      if (this.resizingProperty.get()) {
         double maxWidth = Math.min(mouseEvent.getX(), this.getMaxWidth());
         double prefWidth = Math.max(this.getMinWidth(), maxWidth);
         this.desiredWidth.set(prefWidth);
      }
   }

   private void resizeActionHorizontal(MouseEvent mouseEvent) {
      if (this.resizingProperty.get()) {
         double maxHeight = Math.min(mouseEvent.getY(), this.getMaxHeight());
         double prefHeight = Math.max(this.getMinHeight(), maxHeight);
         this.desiredHeight.set(prefHeight);
      }
   }

   public void setInitialWidth(double width) {
      this.desiredWidth.set(width);
   }

   protected class ResizeHandler implements EventHandler<MouseEvent> {
      public void handle(MouseEvent mouseEvent) {
         EventTarget target = mouseEvent.getTarget();
         if (target == BdResizeNode.this.verResizeNode || target == BdResizeNode.this.horResizeNode) {
            EventType<? extends MouseEvent> mouseEventType = mouseEvent.getEventType();
            if (MouseEvent.MOUSE_PRESSED.equals(mouseEventType)) {
               BdResizeNode.this.resizingProperty.set(true);
            } else if (MouseEvent.MOUSE_DRAGGED.equals(mouseEventType)) {
               if (BdResizeNode.this.verResizableProperty.get()) {
                  BdResizeNode.this.resizeActionVertical(mouseEvent);
               } else if (BdResizeNode.this.horResizableProperty.get()) {
                  BdResizeNode.this.resizeActionHorizontal(mouseEvent);
               }
            } else if (MouseEvent.MOUSE_RELEASED.equals(mouseEventType)) {
               BdResizeNode.this.resizingProperty.set(false);
            }
         }
      }
   }
}
