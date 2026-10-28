package com.bosch.ebike.diagnostic.base.ui.i18n;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;

@Singleton
public class BdPropertiesFactory {
   private final Map<Class<?>, Object> createdInstances = new HashMap<>(5000);
   private final BdResourceBundle bundle;
   private final PropertyResolver textPropertyResolver;
   private final PropertyResolver enumPropertyResolver;
   private final PropertyResolver stringPropertyResolver;
   protected static final Pattern ESPACE_INSECABLE = Pattern.compile("([ ]:)|([ ];)|([ ]\\?)|([ ]!)");

   protected static String ensureNonBreakingEspaceInsecable(String text) {
      char[] charArray = null;
      if (text != null) {
         for (Matcher matcher = ESPACE_INSECABLE.matcher(text); matcher.find(); charArray[matcher.start()] = 160) {
            if (charArray == null) {
               charArray = text.toCharArray();
            }
         }
      }

      return charArray != null ? new String(charArray) : text;
   }

   @Inject
   public BdPropertiesFactory(
      BdResourceBundle bundle,
      @Named("textPropertyResolver") PropertyResolver textPropertyResolver,
      @Named("enumPropertyResolver") PropertyResolver enumPropertyResolver,
      @Named("stringPropertyResolver") PropertyResolver stringPropertyResolver
   ) {
      this.bundle = bundle;
      this.textPropertyResolver = textPropertyResolver;
      this.enumPropertyResolver = enumPropertyResolver;
      this.stringPropertyResolver = stringPropertyResolver;
   }

   public <T extends BdProperties> T create(Class<T> clazz) {
      if (!this.createdInstances.containsKey(clazz)) {
         synchronized (this.createdInstances) {
            if (!this.createdInstances.containsKey(clazz)) {
               PropertyResolver resolver;
               if (TextProperties.class.isAssignableFrom(clazz)) {
                  resolver = this.textPropertyResolver;
               } else if (EnumProperties.class.isAssignableFrom(clazz)) {
                  resolver = this.enumPropertyResolver;
               } else {
                  resolver = this.stringPropertyResolver;
               }

               this.createdInstances.put(clazz, this.create(clazz, resolver));
            }
         }
      }

      return (T)this.createdInstances.get(clazz);
   }

   public <T extends ImageProperties> T createImageProperties(Class<T> clazz) {
      return this.create(clazz);
   }

   public <T extends FontProperties> T createFontProperties(Class<T> clazz) {
      return this.create(clazz);
   }

   public <T extends TextProperties> T createTextProperties(Class<T> clazz) {
      return this.create(clazz);
   }

   public <T extends BdProperties> T create(Class<T> clazz, PropertyResolver resolver) {
      BdPropertiesFactory.Props props = resolver.getProps(clazz);
      return (T)Proxy.newProxyInstance(
         clazz.getClassLoader(), new Class[]{clazz}, (proxy, method, args) -> resolver.getValue(props, method, args, this::getString)
      );
   }

   protected String getString(BdPropertiesFactory.Prop prop) {
      Properties properties = this.bundle.getProperties(prop.getTag(), prop.getLocale());
      String value = properties.getProperty(prop.getKey());
      if (value == null) {
         properties = this.bundle.getProperties(prop.getTag());
         value = properties.getProperty(prop.getKey());
      }

      if (value == null) {
         value = prop.getValueFallback();
      }

      String valuePostfix = prop.getValuePostfix();
      if (value != null && valuePostfix != null) {
         value = value + valuePostfix;
      }

      Case firstLetterCase = prop.getFirstLetterCase();
      if (value != null && !value.isEmpty() && firstLetterCase != null) {
         if (firstLetterCase.equals(Case.LOWER)) {
            value = value.substring(0, 1).toLowerCase() + value.substring(1);
         } else if (firstLetterCase.equals(Case.UPPER)) {
            value = value.substring(0, 1).toUpperCase() + value.substring(1);
         }
      }

      if (prop.getLocale() == Locale.FRENCH) {
         value = ensureNonBreakingEspaceInsecable(value);
      }

      return value;
   }

   protected interface Prop {
      String getTag();

      String getPrefix();

      String getKey();

      String getValueFallback();

      String getValuePostfix();

      Locale getLocale();

      Case getFirstLetterCase();
   }

   protected interface Props {
      Class<?> getInterface();

      String getTag();

      String getPrefix();
   }
}
