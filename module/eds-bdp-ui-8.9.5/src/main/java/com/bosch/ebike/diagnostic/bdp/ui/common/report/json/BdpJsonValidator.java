package com.bosch.ebike.diagnostic.bdp.ui.common.report.json;

import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdpJsonValidator {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdpJsonValidator.class);
   public static final String COLUMNS = "columns";

   private BdpJsonValidator() {
   }

   public static void validateReport(JsonNode viewElements) {
      JsonNode contents = viewElements.get("content");
      validate(contents, false);
   }

   static void validate(JsonNode viewElements, boolean isNested) {
      if (viewElements.isArray()) {
         for (JsonNode viewElement : viewElements) {
            validateNode(viewElement, isNested);
         }
      } else {
         validateNode(viewElements, isNested);
      }
   }

   private static void validateNode(JsonNode viewElement, boolean isNested) {
      String type = viewElement.get("type").asText();
      String element = viewElement.asText();
      LOGGER.debug("Validating node of type {} with content {}", type, element);
      if ("table".equals(type)) {
         validateTable(viewElement, getAmountOfColumns(viewElement.get("rows").get(0)), isNested);
      } else if ("component".equals(type)) {
         validateContentWithTable(viewElement, "properties", isNested);
      } else if ("supportmodes".equals(type)) {
         validateContentWithTable(viewElement, "supportModeTable", isNested);
         validateContentWithTable(viewElement, "miscellaneous", isNested);
      } else if ("statistics".equals(type)) {
         validateChart(viewElement.get("chart"));
      }
   }

   private static void validateContentWithTable(JsonNode viewElement, String contentType, boolean isNested) {
      for (JsonNode prop : viewElement.get(contentType)) {
         if ("table".equals(prop.get("type").asText())) {
            validateTable(prop, getAmountOfColumns(prop.get("rows").get(0)), isNested);
         } else if ("updateblock".equals(prop.get("type").asText())) {
            validateTable(prop.get("table"), 3, isNested);
         }
      }
   }

   private static int getAmountOfColumns(JsonNode row) {
      return row.get("columns").size();
   }

   static void validateTable(JsonNode table, int amountOfColumns, boolean isNested) {
      if (table.get("header") != null && table.get("header").size() != amountOfColumns) {
         throw new IllegalArgumentException("Illegal amount of columns in header. Should have " + amountOfColumns + " columns. " + table.toString());
      }

      if (amountOfColumns >= 2 && amountOfColumns <= 4) {
         boolean stdTable = amountOfColumns > 2 && !isNested || amountOfColumns == 2 && !hasNested(table);

         for (JsonNode row : table.get("rows")) {
            if (getAmountOfColumns(row) != amountOfColumns) {
               throw new IllegalArgumentException(
                  "Unequal or illegal amount of columns in table. Expected "
                     + amountOfColumns
                     + " columns, got "
                     + getAmountOfColumns(row)
                     + ". "
                     + table.asText()
               );
            }

            if (stdTable) {
               validateStandardTableRow(table, row);
            } else {
               validateNestedTableRow(table, row, amountOfColumns, isNested);
            }
         }
      } else {
         throw new IllegalArgumentException("Illegal amount of columns in header. Should have 2 to 4 columns. " + table.toString());
      }
   }

   private static void validateStandardTableRow(JsonNode table, JsonNode row) {
      for (JsonNode col : row.get("columns")) {
         if (!col.isTextual()) {
            JsonNode type = col.get("type");
            if (type == null || !type.asText().equals("battery-charge-table") && !type.asText().equals("colored-text-icon")) {
               throw new IllegalArgumentException(
                  "Illegal content '" + col + "' in table column (only strings or battery charge tables are allowed): " + table.toString()
               );
            }
         }
      }
   }

   private static void validateNestedTableRow(JsonNode table, JsonNode row, int amountOfColumns, boolean isNested) {
      if (isNested && amountOfColumns != 2) {
         throw new IllegalArgumentException("Nested tables must have exactly two columns! " + table.toString());
      }

      for (JsonNode col : row.get("columns")) {
         if (col.get("type") != null) {
            if (isNested) {
               throw new IllegalArgumentException("Nested tables are not allowed to include further nested tables " + table.toString());
            }

            validate(col, true);
         }
      }
   }

   static boolean hasNested(JsonNode table) {
      for (JsonNode row : table.get("rows")) {
         for (JsonNode cell : row.get("columns")) {
            JsonNode type = cell.get("type");
            if (type != null && ("table".equals(type.asText()) || "contactinfo".equals(type.asText()))) {
               return true;
            }
         }
      }

      return false;
   }

   static void validateChart(JsonNode chart) {
      int height = chart.get("image_height").asInt();
      int width = chart.get("image_width").asInt();
      LOGGER.debug("Validating chart: height={}, , width={}", height, width);
      if (width > 480 || width < 1) {
         throw new IllegalArgumentException("Illegal image width: " + width);
      } else if (height > 756 || height < 1) {
         throw new IllegalArgumentException("Illegal image height: " + height);
      }
   }
}
