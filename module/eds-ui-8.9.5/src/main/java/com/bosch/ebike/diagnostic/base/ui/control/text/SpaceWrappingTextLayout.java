package com.bosch.ebike.diagnostic.base.ui.control.text;

import com.bosch.ebike.diagnostic.base.ui.util.LazyFunction;
import javafx.beans.value.ObservableValue;
import javafx.scene.text.Font;
import javafx.scene.text.TextBoundsType;
import javax.annotation.Nullable;

public class SpaceWrappingTextLayout extends WrappingTextLayout {
   protected final LazyFunction<String, String[]> wordsForLongesWordAnalysisCache = new LazyFunction<>(text -> text != null ? text.split(" ") : null);

   public SpaceWrappingTextLayout(
      ObservableValue<Font> fontObservable, ObservableValue<TextBoundsType> textBoundsTypeObservable, ObservableValue<Number> lineSpacingObservable
   ) {
      super(fontObservable, textBoundsTypeObservable, lineSpacingObservable);
   }

   @Override
   protected String[] splitWordsForLongestWordAnalysis(@Nullable String text) {
      return this.wordsForLongesWordAnalysisCache.get(text);
   }

   @Override
   public String composeTextForMaxWidth(@Nullable String text, double wrappingWidth) {
      return text;
   }
}
