package com.bosch.ebike.diagnostic.bdp.ui.common.application.injection;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.google.inject.Inject;
import com.google.inject.Injector;
import com.google.inject.MembersInjector;
import com.google.inject.Module;
import com.google.inject.TypeLiteral;
import com.google.inject.matcher.Matchers;
import com.google.inject.spi.TypeEncounter;
import com.google.inject.spi.TypeListener;
import java.lang.reflect.Field;

public class TextInjectionListener implements TypeListener {
   @Inject
   protected Injector injector;

   public static Module getModule() {
      return b -> {
         TextInjectionListener listener = new TextInjectionListener();
         b.requestInjection(listener);
         b.bindListener(Matchers.any(), listener);
      };
   }

   @Override
   public <I> void hear(TypeLiteral<I> typeLiteral, TypeEncounter<I> encounter) {
      for (Class<?> clazz = typeLiteral.getRawType(); clazz != null; clazz = clazz.getSuperclass()) {
         for (Field field : clazz.getDeclaredFields()) {
            this.createInjectorAndRegister(encounter, field);
         }
      }
   }

   private <I> void createInjectorAndRegister(TypeEncounter<I> encounter, Field field) {
      if (TextProperties.class.isAssignableFrom(field.getType()) && field.isAnnotationPresent(InjectTexts.class)) {
         Class<? extends TextProperties> fieldType = (Class<? extends TextProperties>)field.getType();
         TextInjectionListener.TextPropertiesInjector<I> membersInjector = new TextInjectionListener.TextPropertiesInjector<>(field, fieldType);
         this.injector.injectMembers(membersInjector);
         encounter.register(membersInjector);
      } else if (EnumProperties.class.isAssignableFrom(field.getType()) && field.isAnnotationPresent(InjectTexts.class)) {
         Class<? extends EnumProperties<? extends Enum<?>>> fieldType = (Class<? extends EnumProperties<? extends Enum<?>>>)field.getType();
         TextInjectionListener.EnumPropertiesInjector<I> membersInjector = new TextInjectionListener.EnumPropertiesInjector<>(field, fieldType);
         this.injector.injectMembers(membersInjector);
         encounter.register(membersInjector);
      }
   }

   protected static class EnumPropertiesInjector<I> implements MembersInjector<I> {
      private final Field field;
      private final Class<? extends EnumProperties<? extends Enum<?>>> clazz;
      @Inject
      protected BdPropertiesFactory propertiesFactory;

      protected EnumPropertiesInjector(Field field, Class<? extends EnumProperties<? extends Enum<?>>> clazz) {
         this.field = field;
         this.clazz = clazz;
      }

      @Override
      public void injectMembers(I instance) {
         try {
            this.field.setAccessible(true);
            this.field.set(instance, this.propertiesFactory.create(this.clazz));
         } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
         }
      }
   }

   protected static class TextPropertiesInjector<I> implements MembersInjector<I> {
      private final Field field;
      private final Class<? extends TextProperties> clazz;
      @Inject
      protected BdPropertiesFactory propertiesFactory;

      protected TextPropertiesInjector(Field field, Class<? extends TextProperties> clazz) {
         this.field = field;
         this.clazz = clazz;
      }

      @Override
      public void injectMembers(I instance) {
         try {
            this.field.setAccessible(true);
            this.field.set(instance, this.propertiesFactory.createTextProperties(this.clazz));
         } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
         }
      }
   }
}
