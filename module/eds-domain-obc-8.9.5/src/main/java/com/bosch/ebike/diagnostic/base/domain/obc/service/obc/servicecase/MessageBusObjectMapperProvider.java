package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.servicecase;

import com.bosch.ebike.bes3.messagebus.CertificateNullable;
import com.bosch.ebike.bes3.messagebus.UuidNullable;
import com.bosch.ebike.diagnostic.base.domain.service.obc.configuration.DeSerializers;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.kotlin.KotlinModule;
import com.vdurmont.semver4j.Semver;

public class MessageBusObjectMapperProvider {
   public ObjectMapper getObjectMapper() {
      return createObjectMapper();
   }

   private static ObjectMapper createObjectMapper() {
      ObjectMapper mapper = new ObjectMapper();
      mapper.registerModule(new KotlinModule());
      mapper.registerModule(new JavaTimeModule());
      DeSerializers.configureDeSerializerForProtobufClasses(mapper, MessageBusProtobufTypes.PROTOBUF_TYPES);
      return mapper.registerModule(createModuleForCustomDeserialization());
   }

   private static SimpleModule createModuleForCustomDeserialization() {
      return new SimpleModule()
         .addSerializer(UuidNullable.class, DeSerializers.uuidSerializer())
         .addSerializer(CertificateNullable.class, DeSerializers.certificateSerializer())
         .addSerializer(Semver.class, DeSerializers.semverSerializer());
   }
}
