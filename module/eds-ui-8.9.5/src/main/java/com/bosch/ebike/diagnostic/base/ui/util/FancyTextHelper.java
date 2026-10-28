package com.bosch.ebike.diagnostic.base.ui.util;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;

public class FancyTextHelper {
   private FancyTextHelper() {
   }

   public static StringProperty dynamicFormat(StringExpression container, StringProperty inclusions) {
      StringProperty toReturn = new SimpleStringProperty();
      container.addListener((observable, oldValue, newValue) -> {
         toReturn.unbind();
         toReturn.bind(Bindings.format(newValue, inclusions));
      });
      toReturn.bind(Bindings.format(container.getValue(), inclusions));
      return toReturn;
   }

   public static List<Text> createLinkedBundle(StringExpression hostText, StringExpression urlText, EventHandler<? super MouseEvent> handler) {
      Text clickableText = new Text();
      clickableText.textProperty().bind(urlText);
      clickableText.setOnMouseClicked(handler);
      clickableText.getStyleClass().add("text-clickable");
      Text space = new Text(" ");
      Text hostTextHead = new Text();
      hostTextHead.textProperty().bind(hostText);
      return Arrays.asList(hostTextHead, space, clickableText);
   }

   public static List<BdText> createLinkedBundle(
      List<StringExpression> textList,
      List<StringExpression> urlList,
      List<Integer> clickableTextPositions,
      List<EventHandler<? super MouseEvent>> clickHandlers,
      String separator
   ) {
      List<BdText> textBundle = textList.stream().map(textx -> {
         BdText t = new BdText();
         t.textProperty().bind(textx);
         return t;
      }).collect(Collectors.toList());

      for (int i = 0; i < urlList.size(); i++) {
         StringExpression url = urlList.get(i);
         BdText t = new BdText();
         t.textProperty().bind(url);
         t.getStyleClass().add("text-clickable");
         t.setOnMouseClicked(clickHandlers.get(i));
         textBundle.add(clickableTextPositions.get(i), t);
      }

      List<BdText> toReturnBundle = new ArrayList<>();

      for (BdText text : textBundle) {
         toReturnBundle.add(text);
         toReturnBundle.add(new BdText(separator));
      }

      return toReturnBundle;
   }
}
