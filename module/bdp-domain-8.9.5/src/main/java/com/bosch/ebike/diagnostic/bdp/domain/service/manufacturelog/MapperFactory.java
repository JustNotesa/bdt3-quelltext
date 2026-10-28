package com.bosch.ebike.diagnostic.bdp.domain.service.manufacturelog;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.csv.CsvMapper;

public class MapperFactory {
   public ObjectMapper createObjectMapper() {
      return new ObjectMapper();
   }

   public CsvMapper createCsvMapper() {
      return new CsvMapper();
   }
}
