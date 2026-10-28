package com.bosch.ebike.diagnostic.bdp.ui.data.details.provider;

import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import kotlin.jvm.functions.Function1;

public class BooleanTranslator {
   private BooleanTranslator() {
   }

   public static <T> Function1<Boolean, T> not(Function1<Boolean, T> f) {
      return b -> f.invoke(!Boolean.TRUE.equals(b));
   }

   public static Function1<Boolean, BooleanText> booleanToYesNo() {
      return b -> Boolean.TRUE.equals(b) ? BooleanText.YES : BooleanText.NO;
   }

   public static <T> Function1<T, BooleanText> toYesNo(Function1<T, Boolean> extractor) {
      return t -> Boolean.TRUE.equals(extractor.invoke(t)) ? BooleanText.YES : BooleanText.NO;
   }

   public static Function1<Boolean, BooleanText> booleanToActiveInactive() {
      return b -> Boolean.TRUE.equals(b) ? BooleanText.ACTIVE : BooleanText.INACTIVE;
   }

   public static <T> Function1<T, BooleanText> toActiveInactive(Function1<T, Boolean> extractor) {
      return t -> Boolean.TRUE.equals(extractor.invoke(t)) ? BooleanText.ACTIVE : BooleanText.INACTIVE;
   }

   public static Function1<Boolean, BooleanText> booleanToAvailableNotAvailable() {
      return b -> Boolean.TRUE.equals(b) ? BooleanText.AVAILABLE : BooleanText.NOT_AVAILABLE;
   }

   public static <T> Function1<T, BooleanText> toAvailableNotAvailable(Function1<T, Boolean> extractor) {
      return t -> Boolean.TRUE.equals(extractor.invoke(t)) ? BooleanText.AVAILABLE : BooleanText.NOT_AVAILABLE;
   }

   public static Function1<Boolean, BooleanText> booleanToEnabledDisabled() {
      return b -> Boolean.TRUE.equals(b) ? BooleanText.ENABLED : BooleanText.DISABLED;
   }

   public static <T> Function1<T, BooleanText> toEnabledDisabled(Function1<T, Boolean> extractor) {
      return t -> Boolean.TRUE.equals(extractor.invoke(t)) ? BooleanText.ENABLED : BooleanText.DISABLED;
   }

   public static Function1<Boolean, BooleanText> booleanToOkNotOk() {
      return b -> Boolean.TRUE.equals(b) ? BooleanText.OK : BooleanText.NOT_OK;
   }

   public static <T> Function1<T, BooleanText> toOkNotOk(Function1<T, Boolean> extractor) {
      return t -> Boolean.TRUE.equals(extractor.invoke(t)) ? BooleanText.OK : BooleanText.NOT_OK;
   }
}
