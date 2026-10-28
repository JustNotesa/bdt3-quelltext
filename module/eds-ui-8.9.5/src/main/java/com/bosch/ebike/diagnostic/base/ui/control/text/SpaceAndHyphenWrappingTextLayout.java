package com.bosch.ebike.diagnostic.base.ui.control.text;

import com.bosch.ebike.diagnostic.base.ui.util.LazyFunction;
import com.sun.javafx.scene.control.skin.Utils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javafx.beans.value.ObservableValue;
import javafx.scene.text.Font;
import javafx.scene.text.TextBoundsType;
import javax.annotation.Nullable;

public class SpaceAndHyphenWrappingTextLayout extends WrappingTextLayout {
   public static final String INNER_WORD_HYPHEN_REGEX = "(\\S)-(\\S)";
   public static final Pattern INNER_WORD_HYPHEN_PATTERN = Pattern.compile("(\\S)-(\\S)");
   protected final LazyFunction<String, String[]> wordsForLongesWordAnalysisCache = new LazyFunction<>(
      text -> text != null ? text.replaceAll("(\\S)-(\\S)", "$1- $2").split(" ") : null
   );
   protected final LazyFunction<String, String[]> innerWordHyphenSplittedTextCache = new LazyFunction<>(this::estimateInnerWordHyphenSplittedText);

   public SpaceAndHyphenWrappingTextLayout(
      ObservableValue<Font> fontObservable, ObservableValue<TextBoundsType> textBoundsTypeObservable, ObservableValue<Number> lineSpacingObservable
   ) {
      super(fontObservable, textBoundsTypeObservable, lineSpacingObservable);
   }

   @Override
   public String[] splitWordsForLongestWordAnalysis(String text) {
      return this.wordsForLongesWordAnalysisCache.get(text);
   }

   @Override
   public String composeTextForMaxWidth(@Nullable String text, double wrappingWidth) {
      String[] innerWordHyphenSplittedText = this.innerWordHyphenSplittedTextCache.get(text);
      if (innerWordHyphenSplittedText == null) {
         return null;
      }

      if (wrappingWidth == 0.0) {
         return text;
      }

      StringBuilder textBuilder = new StringBuilder();
      textBuilder.append(innerWordHyphenSplittedText[0]);

      for (int idx = 1; idx < innerWordHyphenSplittedText.length; idx++) {
         String nextPart = innerWordHyphenSplittedText[idx];
         int nextWordPartEnd = nextPart.indexOf(" ");
         String nextWordPart = -1 < nextWordPartEnd ? nextPart.substring(0, nextWordPartEnd) : nextPart;
         String textWithNextWordPart = textBuilder + nextWordPart;
         double textHeightWithNextWordPart = Utils.computeTextHeight(
            this.getFont(), textWithNextWordPart, wrappingWidth, this.getLineSpacing(), this.getTextBoundsType()
         );
         double textHeight = Utils.computeTextHeight(this.getFont(), textBuilder.toString(), wrappingWidth, this.getLineSpacing(), this.getTextBoundsType());
         if (textHeight + 1.0 < textHeightWithNextWordPart) {
            textBuilder.append(" ");
         }

         textBuilder.append(nextPart);
      }

      return textBuilder.toString();
   }

   private String[] estimateInnerWordHyphenSplittedText(String text) {
      if (text == null) {
         return null;
      }

      ArrayList<Object> splittedText = new ArrayList<>();
      if (!text.isEmpty()) {
         Matcher matcher = INNER_WORD_HYPHEN_PATTERN.matcher(text);
         if (matcher.find()) {
            int endIdx = matcher.end() - 1;
            splittedText.add(text.substring(0, endIdx));
            int startIdx = endIdx;

            while (matcher.find()) {
               endIdx = matcher.end() - 1;
               splittedText.add(text.substring(startIdx, endIdx));
               startIdx = endIdx;
            }

            splittedText.add(text.substring(startIdx));
         } else {
            splittedText.add(text);
         }
      } else {
         splittedText.add(text);
      }

      return splittedText.toArray(new String[0]);
   }
}
