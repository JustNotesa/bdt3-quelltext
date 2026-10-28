package com.bosch.ebike.diagnostic.base.ui.control.text;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.util.LazyFunction;
import com.sun.javafx.scene.control.skin.Utils;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.value.ObservableValue;
import javafx.scene.text.Font;
import javafx.scene.text.TextBoundsType;
import javafx.util.Pair;
import javax.annotation.Nullable;
import kotlin.Unit;

public class TextLayout {
   private final ObservableValue<Font> fontObservable;
   private final ObservableValue<TextBoundsType> textBoundsTypeObservable;
   private final ObservableValue<Number> lineSpacingObservable;
   protected final LazyFunction<Unit, Double> lineHeightCache = new LazyFunction<>(this::computeLineHeight);
   protected final LazyFunction<String, Double> textWidthCache = new LazyFunction<>(this::computeTextWidth);
   protected final LazyFunction<String[], Pair<String, Double>> longestWordInfoCache = new LazyFunction<>(this::estimateLongestWordInfo);
   private final List<Runnable> onLayoutInvalidatedActions = new ArrayList<>();

   public TextLayout(
      ObservableValue<Font> fontObservable, ObservableValue<TextBoundsType> textBoundsTypeObservable, ObservableValue<Number> lineSpacingObservable
   ) {
      this.fontObservable = fontObservable;
      this.textBoundsTypeObservable = textBoundsTypeObservable;
      this.lineSpacingObservable = lineSpacingObservable;
      ListenerHandle.createReadableFor(fontObservable, this::invalidate).subscribe();
      ListenerHandle.createReadableFor(textBoundsTypeObservable, this::invalidate).subscribe();
      ListenerHandle.createReadableFor(lineSpacingObservable, this::invalidate).subscribe();
      this.addOnLayoutInvalidatedAction(this.lineHeightCache::invalidate);
      this.addOnLayoutInvalidatedAction(this.textWidthCache::invalidate);
      this.addOnLayoutInvalidatedAction(this.longestWordInfoCache::invalidate);
   }

   public Font getFont() {
      return this.fontObservable.getValue();
   }

   public TextBoundsType getTextBoundsType() {
      return this.textBoundsTypeObservable.getValue();
   }

   public Double getLineSpacing() {
      return (Double)this.lineSpacingObservable.getValue();
   }

   public Double computeLineHeight(Unit unit) {
      return Utils.getLineHeight(this.getFont(), this.getTextBoundsType());
   }

   public Double getLineHeight() {
      return this.lineHeightCache.get(Unit.INSTANCE);
   }

   public int computeLineCount(double textHeight) {
      return (int)((textHeight + this.getLineSpacing()) / (this.getLineHeight() + this.getLineSpacing()));
   }

   public double computeTextHeightForLines(int textLines) {
      double textLinesHeight = this.getLineHeight() * textLines;
      return 1 < textLines ? textLinesHeight + this.getLineSpacing() * (textLines - 1) : textLinesHeight;
   }

   public double computeTextWidth(@Nullable String text) {
      return Utils.computeTextWidth(this.getFont(), text, 0.0);
   }

   public double getTextWidth(@Nullable String text) {
      return this.textWidthCache.get(text);
   }

   public Pair<String, Double> estimateLongestWordInfo(@Nullable String[] words) {
      String longestWordText = null;
      Double longestWordWidth = 0.0;
      if (null != words) {
         longestWordText = words[0];
         longestWordWidth = this.computeTextWidth(words[0]);

         for (int idx = 1; idx < words.length; idx++) {
            String word = words[idx];
            double wordWidth = this.computeTextWidth(word);
            if (longestWordWidth < wordWidth) {
               longestWordText = word;
               longestWordWidth = wordWidth;
            }
         }
      }

      return new Pair<>(longestWordText, longestWordWidth);
   }

   public Pair<String, Double> getLongestWordInfo(@Nullable String[] words) {
      return this.longestWordInfoCache.get(words);
   }

   public void invalidate() {
      this.onLayoutInvalidatedActions.forEach(Runnable::run);
   }

   public void addOnLayoutInvalidatedAction(Runnable onLayoutInvalidated) {
      this.onLayoutInvalidatedActions.add(onLayoutInvalidated);
   }

   public void removeOnLayoutInvalidatedAction(Runnable onLayoutInvalidated) {
      this.onLayoutInvalidatedActions.remove(onLayoutInvalidated);
   }
}
