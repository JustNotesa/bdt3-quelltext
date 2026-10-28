package com.bosch.ebike.diagnostic.base.ui.i18n;

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import javafx.beans.property.ReadOnlyObjectProperty;
import javax.inject.Inject;

public class PropertyResolver {
   private static final Set<Pattern> MAPPING_PREFIXES = Set.of(
         "btn", "txt", "img", "tbl", "lst", "chb", "ta", "rbtn", "cmb", "dtp", "drd", "cmn", "cmi", "co", "prg", "cht", "pan"
      )
      .stream()
      .map(mappingPrefix -> "(" + mappingPrefix + ")([A-Z])(\\w+)")
      .map(Pattern::compile)
      .collect(Collectors.toSet());
   protected final ReadOnlyObjectProperty<BdLanguage> language;

   @Inject
   public PropertyResolver(LanguageWrapper wrapper) {
      this.language = wrapper.selectedLanguageProperty();
   }

   public BdPropertiesFactory.Props getProps(Class<?> clazz) {
      return new PropertyResolver.ClassProps(clazz);
   }

   public Object getValue(BdPropertiesFactory.Props props, Method method, Object[] args, Function<BdPropertiesFactory.Prop, String> propertyReader) {
      if (!this.isSupportedReturnType(method.getReturnType())) {
         throw new PropertyResolver.UnsupportedTypeException(
            "Unsupported type \"" + method.getReturnType() + "\" for property \"" + props.getInterface().getName() + "." + method.getName() + "\""
         );
      }

      PropertyResolver.MethodProp prop = this.getProp(props, method, args);
      return this.getValue(prop, propertyReader);
   }

   protected boolean isSupportedReturnType(Class<?> returnType) {
      return String.class.isAssignableFrom(returnType);
   }

   protected PropertyResolver.MethodProp getProp(BdPropertiesFactory.Props props, Method method, Object[] args) {
      return new PropertyResolver.MethodProp(this.language, props, method, args);
   }

   protected Object getValue(PropertyResolver.MethodProp prop, Function<BdPropertiesFactory.Prop, String> propertyReader) {
      return propertyReader.apply(prop);
   }

   protected static class ClassProps implements BdPropertiesFactory.Props {
      protected static final String DEFAULT_TAG = "main";
      protected final Class<?> clazz;
      protected final Bundle annotation;

      public ClassProps(Class<?> clazz) {
         this.clazz = clazz;
         this.annotation = clazz.getAnnotation(Bundle.class);
      }

      @Override
      public Class<?> getInterface() {
         return this.clazz;
      }

      @Override
      public String getTag() {
         return this.annotation == null ? "main" : this.annotation.tag();
      }

      @Override
      public String getPrefix() {
         if (this.annotation != null && !"__NOT_SET__".equals(this.annotation.prefix())) {
            return this.annotation.prefix();
         }

         Class<?> prefixClazz = this.clazz;

         while (prefixClazz.getEnclosingClass() != null) {
            prefixClazz = prefixClazz.getEnclosingClass();
         }

         return prefixClazz.getSimpleName();
      }
   }

   protected static class MethodProp implements BdPropertiesFactory.Prop {
      protected final ReadOnlyObjectProperty<BdLanguage> language;
      protected final BdPropertiesFactory.Props props;
      protected final Method method;
      protected final Object[] args;
      protected final Bundle.Key annotation;
      protected final BdLanguage explicitLanguage;

      public MethodProp(ReadOnlyObjectProperty<BdLanguage> language, BdPropertiesFactory.Props props, Method method, Object[] args) {
         this.language = language;
         this.props = props;
         this.method = method;
         this.args = args;
         this.annotation = method.getAnnotation(Bundle.Key.class);
         this.explicitLanguage = this.getExplicitLanguage();
      }

      @Override
      public String getTag() {
         return this.annotation != null && !"__NOT_SET__".equals(this.annotation.tag()) ? this.annotation.tag() : this.props.getTag();
      }

      @Override
      public String getPrefix() {
         return this.annotation != null && !"__NOT_SET__".equals(this.annotation.prefix()) ? this.annotation.prefix() : this.props.getPrefix();
      }

      @Override
      public String getKey() {
         String key;
         if (this.annotation != null && !"__NOT_SET__".equals(this.annotation.key())) {
            key = this.annotation.key();
         } else {
            key = this.method.getName();
         }

         return this.prefixKey(key);
      }

      @Override
      public String getValueFallback() {
         return this.annotation != null && !"__NOT_SET__".equals(this.annotation.valueFallback()) ? this.annotation.valueFallback() : null;
      }

      @Override
      public String getValuePostfix() {
         return this.annotation != null && !Postfix.NONE.equals(this.annotation.valuePostfix()) ? this.annotation.valuePostfix().get(this.getLocale()) : null;
      }

      @Override
      public Case getFirstLetterCase() {
         return this.annotation != null ? this.annotation.firstLetterCase() : null;
      }

      @Override
      public Locale getLocale() {
         return (this.explicitLanguage != null ? this.explicitLanguage : this.language.get()).getLocale();
      }

      protected String mapKey(String key) {
         for (Pattern mappingPrefixPattern : PropertyResolver.MAPPING_PREFIXES) {
            Matcher matcher = mappingPrefixPattern.matcher(key);
            if (matcher.matches()) {
               return matcher.group(1) + "." + matcher.group(2).toLowerCase() + matcher.group(3);
            }
         }

         return key;
      }

      protected String prefixKey(String key) {
         String prefix = this.getPrefix();
         return prefix != null && !prefix.isEmpty() ? prefix + "." + key : key;
      }

      protected BdLanguage getExplicitLanguage() {
         if (this.annotation != null && !"__NOT_SET__".equals(this.annotation.language())) {
            String annotationLanguage = this.annotation.language();

            for (BdLanguage bdLanguage : BdLanguage.values()) {
               if (bdLanguage.getLocale().getLanguage().equals(annotationLanguage)) {
                  return bdLanguage;
               }
            }

            if (null != this.getValueFallback()) {
               return null;
            } else {
               throw new PropertyResolver.UnsupportedLanguageException(
                  "Unsupported language \""
                     + annotationLanguage
                     + "\" specified for property \""
                     + this.props.getInterface().getName()
                     + "."
                     + this.method.getName()
                     + "\""
               );
            }
         } else {
            return null;
         }
      }
   }

   public static class UnsupportedLanguageException extends RuntimeException {
      public UnsupportedLanguageException(String s) {
         super(s);
      }
   }

   public static class UnsupportedTypeException extends RuntimeException {
      public UnsupportedTypeException(String s) {
         super(s);
      }
   }
}
