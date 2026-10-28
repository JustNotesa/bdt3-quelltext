package com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog.logentry.serialize;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.util.NameTransformer;
import java.io.IOException;
import java.util.EnumMap;

public class EnumMapSerializer extends JsonSerializer<EnumMap> {
   @Override
   public boolean isUnwrappingSerializer() {
      return true;
   }

   public void serialize(EnumMap value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
      for (Object mapKey : value.keySet()) {
         Object mapValue = value.get(mapKey);
         JsonSerializer<Object> valueSerializer = serializers.findValueSerializer(mapValue.getClass());
         JsonSerializer<Object> objectJsonSerializer = valueSerializer.unwrappingSerializer(NameTransformer.simpleTransformer(mapKey.toString(), null));
         objectJsonSerializer.serialize(mapValue, gen, serializers);
      }
   }
}
