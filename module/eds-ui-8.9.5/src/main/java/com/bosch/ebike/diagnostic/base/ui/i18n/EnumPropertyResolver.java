package com.bosch.ebike.diagnostic.base.ui.i18n;

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import javafx.beans.property.ReadOnlyObjectProperty;
import javax.inject.Inject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EnumPropertyResolver extends TextPropertyResolver {
   private static final Logger LOGGER = LoggerFactory.getLogger(EnumPropertyResolver.class);
   private final Method translateMethod = this.getTranslateMethod();

   @Inject
   public EnumPropertyResolver(LanguageWrapper language) {
      super(language);
   }

   @Override
   public BdPropertiesFactory.Props getProps(Class<?> clazz) {
      return new EnumPropertyResolver.EnumClassProps(clazz);
   }

   @Override
   protected PropertyResolver.MethodProp getProp(BdPropertiesFactory.Props props, Method method, Object[] args) {
      if (method.equals(this.translateMethod)) {
         var result = new PropertyResolver.MethodProp(this.language, props, method, args) {
            final String actualKey;

            {
               String key = ((EnumPropertyResolver.EnumClassProps)this.props).enumClassName + "." + this.args[0];
               this.actualKey = this.prefixKey(key);
            }

            @Override
            public String getKey() {
               return this.actualKey;
            }
         };
         return result;
      } else {
         return super.getProp(props, method, args);
      }
   }

   private Method getTranslateMethod() {
      try {
         return EnumProperties.class.getMethod("translate", Enum.class);
      } catch (NoSuchMethodException e) {
         LOGGER.error("Failed to resolve translate method", e);
         return null;
      }
   }

   protected static class EnumClassProps extends PropertyResolver.ClassProps {
      protected final String enumClassName;

      public EnumClassProps(Class<?> clazz) {
         super(clazz);
         ParameterizedType genericInterface = (ParameterizedType)clazz.getGenericInterfaces()[0];
         this.enumClassName = ((Class)genericInterface.getActualTypeArguments()[0]).getSimpleName();
      }
   }
}
