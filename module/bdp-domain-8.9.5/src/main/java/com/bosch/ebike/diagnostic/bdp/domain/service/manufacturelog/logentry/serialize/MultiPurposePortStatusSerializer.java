package com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog.logentry.serialize;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

public class MultiPurposePortStatusSerializer extends JsonSerializer<MultiPurposePortStatus> {
   public void serialize(MultiPurposePortStatus multiPurposePortStatus, JsonGenerator generator, SerializerProvider serializer) throws IOException {
      if (multiPurposePortStatus == MultiPurposePortStatus.DEACTIVATED) {
         generator.writeString("SPEED_SENSOR");
      } else {
         generator.writeString(multiPurposePortStatus.name());
      }
   }
}
