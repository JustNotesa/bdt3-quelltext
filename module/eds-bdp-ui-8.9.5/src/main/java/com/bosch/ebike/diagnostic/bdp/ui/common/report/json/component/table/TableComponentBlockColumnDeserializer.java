package com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table;

import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.batterycharge.BatteryChargeTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTable;
import com.bosch.ebike.diagnostic.bdp.ui.common.report.json.component.table.innertable.InnerTableRow;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.io.IOException;

public class TableComponentBlockColumnDeserializer extends StdDeserializer<TableComponentColumnBase> {
   public static final long serialVersionUID = 1L;

   public TableComponentBlockColumnDeserializer() {
      this(null);
   }

   protected TableComponentBlockColumnDeserializer(Class<?> clazz) {
      super(clazz);
   }

   public TableComponentColumnBase deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
      JsonNode node = jsonParser.getCodec().readTree(jsonParser);
      JsonNode typeProperty = node.get("type");
      if (typeProperty != null) {
         String type = typeProperty.asText();
         if (type.equals("table")) {
            return this.deserializeToInnerTable(node);
         }

         if (type.equals("battery-charge-table")) {
            return jsonParser.getCodec().readValue(jsonParser, BatteryChargeTable.class);
         }
      }

      return this.deserializeToStringWrapper(node);
   }

   private InnerTable deserializeToInnerTable(JsonNode innerTable) {
      InnerTable table = new InnerTable();
      innerTable.get("rows").forEach(row -> {
         InnerTableRow tableRow = new InnerTableRow();
         row.get("columns").forEach(column -> tableRow.addColumn(column.asText()));
         table.addRow(tableRow);
      });
      return table;
   }

   private StringWrapper deserializeToStringWrapper(JsonNode stringValue) {
      return new StringWrapper(stringValue.asText());
   }
}
