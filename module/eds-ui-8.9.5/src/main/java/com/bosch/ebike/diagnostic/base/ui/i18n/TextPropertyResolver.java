package com.bosch.ebike.diagnostic.base.ui.i18n;

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import java.util.function.Function;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javax.inject.Inject;

public class TextPropertyResolver extends PropertyResolver {
   @Inject
   public TextPropertyResolver(LanguageWrapper language) {
      super(language);
   }

   @Override
   protected boolean isSupportedReturnType(Class<?> returnType) {
      return StringBinding.class.isAssignableFrom(returnType);
   }

   @Override
   protected Object getValue(PropertyResolver.MethodProp prop, Function<BdPropertiesFactory.Prop, String> propertyReader) {
      return prop.explicitLanguage != null
         ? Bindings.createStringBinding(() -> propertyReader.apply(prop))
         : Bindings.createStringBinding(() -> propertyReader.apply(prop), prop.language);
   }
}
