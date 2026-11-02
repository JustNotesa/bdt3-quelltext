package com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.language.Translated;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Objects;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;
import javax.annotation.Nullable;

public class TestTileProperty extends ATileProperty {
   private final ObjectProperty<TestTileProperty.TestTypeVariant> testTypeVariantProperty = new SimpleObjectProperty<>();
   private final EnumProperties<TestTileProperty.TestTypeVariant> enumProperties;
   private final TestTilePropertyImageProvider testTilePropertyImageProvider;
   private final StringBinding titleBinding;
   private final ObjectBinding<Image> imageBinding;

   @Inject
   private TestTileProperty(
      @Assisted @Nullable Diagnosable diagnosable,
      @Assisted @Nullable TYPE_VARIANT typeVariant,
      @Assisted @Nullable String id,
      Bus bus,
      UIExecutor uiExecutor,
      BdPropertiesFactory bdPropertiesFactory,
      DiagnosableProductNameProvider diagnosableProductNameService,
      LanguageWrapper language,
      SharedProperties sharedProperties,
      TestTilePropertyImageProvider testTilePropertyImageProvider
   ) {
      super(diagnosable, typeVariant, bus, uiExecutor, sharedProperties, diagnosableProductNameService, id);
      this.testTilePropertyImageProvider = testTilePropertyImageProvider;
      this.enumProperties = bdPropertiesFactory.create(TestTileProperty.TestTypeVariantProperties.class);
      this.titleBinding = Bindings.createStringBinding(this::titleBind, this.testTypeVariantProperty, language.selectedLanguageProperty());
      if (typeVariant != null) {
         this.imageBinding = Bindings.createObjectBinding(
            () -> testTilePropertyImageProvider.getActuatorTestImage(this.testTypeVariantProperty.get(), typeVariant, true)
         );
      } else {
         this.imageBinding = Bindings.createObjectBinding(this::imageBind, this.testTypeVariantProperty, this.componentTypeVariantProperty);
      }
   }

   @Override
   public StringBinding title() {
      return this.titleBinding;
   }

   @Override
   public ObjectBinding<Image> image() {
      return this.imageBinding;
   }

   public ObjectProperty<TestTileProperty.TestTypeVariant> testTypeVariantProperty() {
      return this.testTypeVariantProperty;
   }

   private String titleBind() {
      String title = "";
      if (Objects.nonNull(this.testTypeVariantProperty.get())) {
         title = this.enumProperties.translate(this.testTypeVariantProperty.get()).get();
      }

      return title;
   }

   private Image imageBind() {
      return this.testTilePropertyImageProvider.getActuatorTestImage(this.testTypeVariantProperty.get(), this.componentTypeVariantProperty.get(), true);
   }

   public interface Provider {
      TestTileProperty get(@Nullable Diagnosable diagnosable, @Nullable TYPE_VARIANT typeVariant, @Nullable String id);
   }

   public enum TestTypeVariant implements Translated {
      KEYS,
      LED,
      AMBIENT_LIGHT_SENSOR,
      REED_SENSOR,
      RIM_SENSOR,
      LIGHT_POWER_PORT,
      ABS_REAR_SENSOR,
      ABS_WSS,
      LCD;
   }

   @Bundle(tag = "enum", prefix = "TestTile")
   public interface TestTypeVariantProperties extends EnumProperties<TestTileProperty.TestTypeVariant> {
   }
}
