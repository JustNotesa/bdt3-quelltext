package com.bosch.ebike.diagnostic.base.ui.control.text;

import com.sun.javafx.scene.control.skin.Utils;
import javafx.beans.value.ObservableValue;
import javafx.scene.text.Font;
import javafx.scene.text.TextBoundsType;
import javafx.util.Pair;
import javax.annotation.Nullable;

public abstract class WrappingTextLayout extends TextLayout {
   protected WrappingTextLayout(
      ObservableValue<Font> fontObservable, ObservableValue<TextBoundsType> textBoundsTypeObservable, ObservableValue<Number> lineSpacingObservable
   ) {
      super(fontObservable, textBoundsTypeObservable, lineSpacingObservable);
   }

   public double computeMinWrappingWidthForMaxHeight(@Nullable String text, double maxTextHeight, double precision) {
      double minWrappingWidth = this.computeTextWidth(text);
      if (this.computeTextHeightForLines(2) <= maxTextHeight) {
         double invalidWrappingWidth = 0.0;

         while (precision < minWrappingWidth - invalidWrappingWidth) {
            double currWrappingWidth = (invalidWrappingWidth + minWrappingWidth) * 0.5;
            double textHeightForCurrWrappingWidth = this.computeTextHeightForMaxWidth(text, currWrappingWidth);
            if (textHeightForCurrWrappingWidth <= maxTextHeight) {
               minWrappingWidth = currWrappingWidth;
            } else {
               invalidWrappingWidth = currWrappingWidth;
            }
         }
      }

      return minWrappingWidth;
   }

   public double computeMinWrappingWidthForMaxHeight(@Nullable String text, double maxTextHeight) {
      return this.computeMinWrappingWidthForMaxHeight(text, maxTextHeight, 1.0);
   }

   public double computeMinWrappingWidthForMaxLines(@Nullable String text, int maxLines, double precision) {
      return 0 < maxLines ? this.computeMinWrappingWidthForMaxHeight(text, this.computeTextHeightForLines(maxLines), precision) : 0.0;
   }

   public double computeMinWrappingWidthForMaxLines(@Nullable String text, int maxLines) {
      return this.computeMinWrappingWidthForMaxLines(text, maxLines, 1.0);
   }

   public double computeTextWidthForMaxWidth(@Nullable String text, double wrappingWidth) {
      String textForMaxWidth = this.composeTextForMaxWidth(text, wrappingWidth);
      return Utils.computeTextWidth(this.getFont(), textForMaxWidth, wrappingWidth);
   }

   public double computeTextHeightForMaxWidth(@Nullable String text, double wrappingWidth) {
      String textForMaxWidth = this.composeTextForMaxWidth(text, wrappingWidth);
      return Utils.computeTextHeight(this.getFont(), textForMaxWidth, wrappingWidth, this.getLineSpacing(), this.getTextBoundsType());
   }

   public Pair<String, Double> getLongestWordInfo(@Nullable String text) {
      String[] words = this.splitWordsForLongestWordAnalysis(text);
      return this.getLongestWordInfo(words);
   }

   public String getLongestWord(@Nullable String text) {
      return this.getLongestWordInfo(text).getKey();
   }

   public double getLongestWordWidth(@Nullable String text) {
      return this.getLongestWordInfo(text).getValue();
   }

   protected abstract String[] splitWordsForLongestWordAnalysis(@Nullable String text);

   public abstract String composeTextForMaxWidth(@Nullable String text, double wrappingWidth);
}
