package com.bosch.ebike.diagnostic.base.domain.service.obc.configuration;

import com.bosch.ebike.bes3.messagebus.CertificateNullable;
import com.bosch.ebike.bes3.messagebus.UuidNullable;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.MessageBusConversionsKt;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.Converter;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.GeneratedMessageV3.Builder;
import com.google.protobuf.util.JsonFormat;
import com.google.protobuf.util.JsonFormat.Parser;
import com.google.protobuf.util.JsonFormat.Printer;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Optional;
import java.util.Set;
import org.apache.commons.lang3.reflect.MethodUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DeSerializers {
   private static final Logger LOGGER = LoggerFactory.getLogger(DeSerializers.class);

   private DeSerializers() {
   }

   public static StdDelegatingSerializer semverSerializer() {
      return new StdDelegatingSerializer(new Converter<Semver, String>() {
         public String convert(Semver value) {
            return value.getValue();
         }

         @Override
         public JavaType getInputType(TypeFactory typeFactory) {
            return typeFactory.constructType(Semver.class);
         }

         @Override
         public JavaType getOutputType(TypeFactory typeFactory) {
            return typeFactory.constructType(String.class);
         }
      });
   }

   public static JsonDeserializer<Semver> semverDeserializer() {
      return new StdDelegatingDeserializer<>(new Converter<String, Semver>() {
         public Semver convert(String value) {
            return new Semver(value);
         }

         @Override
         public JavaType getInputType(TypeFactory typeFactory) {
            return typeFactory.constructType(String.class);
         }

         @Override
         public JavaType getOutputType(TypeFactory typeFactory) {
            return typeFactory.constructType(Semver.class);
         }
      });
   }

   public static void configureDeSerializerForProtobufClasses(ObjectMapper mapper, Set<Class<? extends GeneratedMessageV3>> classes) {
      SimpleModule module = new SimpleModule();
      module.addSerializer(new JsonSerializer<GeneratedMessageV3>() {
         final Printer delegate = JsonFormat.printer();

         public void serialize(GeneratedMessageV3 value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            gen.writeRawValue(this.delegate.includingDefaultValueFields().print(value));
         }

         @Override
         public Class<GeneratedMessageV3> handledType() {
            return GeneratedMessageV3.class;
         }
      });
      Parser protobufDeserializerDelegate = JsonFormat.parser();
      classes.forEach(it -> addProtobufDeserializer(module, protobufDeserializerDelegate, (Class<? extends GeneratedMessageV3>)it));
      mapper.registerModule(module);
   }

   private static <T extends GeneratedMessageV3> void addProtobufDeserializer(SimpleModule module, Parser delegate, Class<T> clazz) {
      module.addDeserializer(clazz, createProtobufDeserializer(delegate, clazz));
   }

   private static <T extends GeneratedMessageV3> JsonDeserializer<T> createProtobufDeserializer(final Parser delegate, final Class<T> clazz) {
      return new JsonDeserializer<T>() {
         public T deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
            try {
               Builder<? extends Builder<?>> builder = (Builder<? extends Builder<?>>)MethodUtils.invokeExactStaticMethod(clazz, "newBuilder");
               delegate.merge(p.readValueAsTree().toString(), builder);
               return (T)builder.build();
            } catch (NoSuchMethodException | InvocationTargetException | IllegalAccessException | ClassCastException e) {
               DeSerializers.LOGGER.error("error in deserialization", e);
               throw new IOException(e);
            }
         }

         @Override
         public Class<?> handledType() {
            return clazz;
         }
      };
   }

   public static <T> JsonDeserializer<T> recoveringDeserializer(final Class<T> clazz, final ObjectMapper delegate) {
      return new JsonDeserializer<T>() {
         @Override
         public T deserialize(JsonParser p, DeserializationContext ctxt) {
            try {
               return delegate.readValue(p, clazz);
            } catch (IOException e) {
               DeSerializers.LOGGER.warn("Error deserializing instance of {}", clazz.getSimpleName(), e);
               return null;
            }
         }

         @Override
         public Class<?> handledType() {
            return clazz;
         }
      };
   }

   public static JsonSerializer<CertificateNullable> certificateSerializer() {
      return new JsonSerializer<CertificateNullable>() {
         public void serialize(CertificateNullable value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            gen.writeString(MessageBusConversionsKt.toHexString(value));
         }
      };
   }

   public static JsonSerializer<UuidNullable> uuidSerializer() {
      return new JsonSerializer<UuidNullable>() {
         public void serialize(UuidNullable value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
            gen.writeString(Optional.of(value).map(MessageBusConversionsKt::toUuid).map(Object::toString).orElse(""));
         }
      };
   }
}
