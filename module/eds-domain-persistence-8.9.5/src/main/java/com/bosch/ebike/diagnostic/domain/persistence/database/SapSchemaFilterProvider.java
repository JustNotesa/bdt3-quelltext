package com.bosch.ebike.diagnostic.domain.persistence.database;

import org.hibernate.mapping.Table;
import org.hibernate.tool.schema.internal.DefaultSchemaFilter;
import org.hibernate.tool.schema.internal.DefaultSchemaFilterProvider;
import org.hibernate.tool.schema.spi.SchemaFilter;

public class SapSchemaFilterProvider extends DefaultSchemaFilterProvider {
   @Override
   public SchemaFilter getValidateFilter() {
      return new DefaultSchemaFilter() {
         @Override
         public boolean includeTable(Table table) {
            return !"ProductionContainerFile".equalsIgnoreCase(table.getName());
         }
      };
   }
}
