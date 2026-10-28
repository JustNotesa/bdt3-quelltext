package com.bosch.ebike.diagnostic.base.ui.util;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import java.util.function.BiConsumer;
import java.util.function.Function;
import javafx.beans.binding.ObjectExpression;
import javafx.css.PseudoClass;
import javafx.scene.Node;

public class BdStyling {
   private BdStyling() {
   }

   public static <T extends Enum<T>> void propagateFromEnum(Node owner, ObjectExpression<T> enumExpression) {
      BiConsumer<T, T> onEnumChanged = (prev, curr) -> {
         if (prev != null) {
            owner.pseudoClassStateChanged(PseudoClass.getPseudoClass(prev.name()), false);
         }

         if (curr != null) {
            owner.pseudoClassStateChanged(PseudoClass.getPseudoClass(curr.name()), true);
         }
      };
      ListenerHandle.createFor(enumExpression, onEnumChanged).subscribe();
      onEnumChanged.accept(null, enumExpression.get());
   }

   public static <T> void propagateFromObject(Node owner, ObjectExpression<T> objectExpression, Function<T, String> nonNullObjToName) {
      BiConsumer<T, T> onObjChanged = (prev, curr) -> {
         if (prev != null) {
            owner.pseudoClassStateChanged(PseudoClass.getPseudoClass(nonNullObjToName.apply(prev)), false);
         }

         if (curr != null) {
            owner.pseudoClassStateChanged(PseudoClass.getPseudoClass(nonNullObjToName.apply(curr)), true);
         }
      };
      ListenerHandle.createFor(objectExpression, onObjChanged).subscribe();
      onObjChanged.accept(null, objectExpression.get());
   }
}
