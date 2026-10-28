package com.bosch.ebike.diagnostic.base.ui.i18n;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@Documented
public @interface Bundle {
   String tag();

   String prefix();

   @Retention(RetentionPolicy.RUNTIME)
   @Target(ElementType.METHOD)
   @Documented
   @interface Key {
      String NOT_SET = "__NOT_SET__";

      String tag() default "__NOT_SET__";

      String prefix() default "__NOT_SET__";

      String key() default "__NOT_SET__";

      String valueFallback() default "__NOT_SET__";

      String language() default "__NOT_SET__";

      Postfix valuePostfix() default Postfix.NONE;

      Case firstLetterCase() default Case.NO_CHANGE;
   }
}
