package com.bosch.ebike.diagnostic.base.ui.util;

import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.google.common.collect.Streams;
import com.sun.javafx.binding.StringFormatter;
import java.text.MessageFormat;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.Observable;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.BooleanExpression;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableObjectValue;
import javafx.beans.value.ObservableStringValue;
import javafx.beans.value.ObservableValue;
import javafx.scene.Node;
import org.apache.commons.lang3.StringUtils;

public class BindingUtils {
   private BindingUtils() {
   }

   public static BooleanBinding createAndBinding(Collection<? extends BooleanExpression> dependencies) {
      return Bindings.createBooleanBinding(
         () -> dependencies.stream().map(BooleanExpression::getValue).reduce(Boolean::logicalAnd).orElse(false), dependencies.toArray(new Observable[0])
      );
   }

   public static BooleanBinding createOrBinding(Collection<? extends BooleanExpression> dependencies) {
      return Bindings.createBooleanBinding(
         () -> dependencies.stream().map(BooleanExpression::getValue).reduce(Boolean::logicalOr).orElse(true), dependencies.toArray(new Observable[0])
      );
   }

   public static BooleanBinding createWhenThenBinding(BooleanExpression when, BooleanExpression then) {
      return when.not().or(then);
   }

   public static <T> BooleanBinding when(final Predicate<T> predicate, final ObservableValue<T> observableValue) {
      return new BooleanBinding() {
         {
            this.bind(observableValue);
         }

         @Override
         protected boolean computeValue() {
            return predicate.test(observableValue.getValue());
         }
      };
   }

   public static <T> BooleanBinding whenNotNullAnd(final Predicate<T> predicate, final ObservableValue<T> observableValue) {
      return new BooleanBinding() {
         {
            this.bind(observableValue);
         }

         @Override
         protected boolean computeValue() {
            return observableValue.getValue() != null && predicate.test(observableValue.getValue());
         }
      };
   }

   public static StringBinding createStringBindingBinding(final Supplier<StringBinding> mapping, final Observable... dependencies) {
      return new StringBinding() {
         StringBinding current = null;

         {
            this.bind(dependencies);
         }

         @Override
         protected String computeValue() {
            if (this.current != null) {
               this.unbind(this.current);
               this.current = null;
            }

            this.current = mapping.get();
            this.bind(this.current);
            return this.current.get();
         }
      };
   }

   public static StringBinding concat(CharSequence delimiter, StringExpression... stringExpressions) {
      return Bindings.createStringBinding(() -> {
         List<String> nonNullStrings = Arrays.stream(stringExpressions).map(ObservableObjectValue::get).filter(Objects::nonNull).toList();
         if (nonNullStrings.isEmpty()) {
            return null;
         }

         List<String> nonEmptyStrings = nonNullStrings.stream().filter(Predicate.not(String::isEmpty)).toList();
         return nonEmptyStrings.isEmpty() ? "" : nonEmptyStrings.stream().collect(Collectors.joining(delimiter));
      }, stringExpressions);
   }

   public static BooleanBinding stringMatchesExpression(StringProperty stringProperty, String regex) {
      Pattern pattern = Pattern.compile(regex);
      return Bindings.createBooleanBinding(() -> stringProperty.get() != null && pattern.matcher(stringProperty.get()).matches(), stringProperty);
   }

   public static StringBinding defaultIfBlank(ObservableStringValue observableValue, String defaultValue) {
      return Bindings.createStringBinding(() -> StringUtils.defaultIfBlank(observableValue.get(), defaultValue), observableValue);
   }

   public static void managedPropertyToVisibilityBinding(Node node) {
      node.managedProperty().bind(node.visibleProperty());
   }

   public static <T, R> ObservableValue<R> createMappedBinding(ObservableValue<T> observableValue, Function<T, R> mapper) {
      return Bindings.createObjectBinding(() -> (T)mapper.apply(observableValue.getValue()), observableValue);
   }

   public static StringBinding format(ObservableValue<String> format, Object... args) {
      Observable[] dependencies = Streams.concat(Stream.of(format), getObservables(args)).toArray(Observable[]::new);
      return Bindings.createStringBinding(() -> Bindings.format(format.getValue(), args).get(), dependencies);
   }

   public static StringExpression messageFormat(ObservableValue<String> formatProperty, ObjectProperty<BdLanguage> languageProperty, Object... args) {
      return new BindingUtils.MessageFormatStringFormatter(formatProperty, languageProperty, args);
   }

   public static StringExpression messageFormat(ObservableValue<String> formatProperty, Object... args) {
      SimpleObjectProperty<BdLanguage> defaultLanguage = new SimpleObjectProperty<>(BdLanguage.GERMAN);
      return new BindingUtils.MessageFormatStringFormatter(formatProperty, defaultLanguage, args);
   }

   private static Stream<Observable> getObservables(Object... args) {
      return Arrays.stream(args).filter(Observable.class::isInstance).map(Observable.class::cast);
   }

   public static class ConstantBinding extends StringBinding {
      private final String constant;

      public ConstantBinding(String constant) {
         this.constant = constant;
      }

      @Override
      protected String computeValue() {
         return this.constant;
      }
   }

   private static class MessageFormatStringFormatter extends StringFormatter {
      private final ObservableValue<String> formatProperty;
      private final ObjectProperty<BdLanguage> languageProperty;
      private final Object[] args;

      public MessageFormatStringFormatter(ObservableValue<String> formatProperty, ObjectProperty<BdLanguage> languageProperty, Object[] args) {
         this.formatProperty = formatProperty;
         this.languageProperty = languageProperty;
         this.args = args;
         super.bind(Stream.concat(Stream.of(languageProperty, formatProperty), BindingUtils.getObservables(args)).toArray(Observable[]::new));
      }

      @Override
      protected String computeValue() {
         return new MessageFormat(this.formatProperty.getValue(), this.languageProperty.get().getLocale())
            .format(Arrays.stream(this.args).map(obj -> obj instanceof ObservableValue ? ((ObservableValue)obj).getValue() : obj).toArray(Object[]::new));
      }
   }
}
