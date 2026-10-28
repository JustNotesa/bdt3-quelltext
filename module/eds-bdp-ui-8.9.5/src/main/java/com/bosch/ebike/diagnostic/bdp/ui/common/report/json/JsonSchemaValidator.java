package com.bosch.ebike.diagnostic.bdp.ui.common.report.json;

import java.io.InputStream;
import org.everit.json.schema.Schema;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONObject;
import org.json.JSONTokener;

public class JsonSchemaValidator {
   private static final String REPORT_SCHEMA_FILENAME = "json/report.schema.json";
   private final Schema schema;

   public JsonSchemaValidator() {
      this("json/report.schema.json");
   }

   public JsonSchemaValidator(String schemaFileName) {
      JSONObject rawSchema = this.getJsonContent(schemaFileName);
      this.schema = SchemaLoader.load(rawSchema);
   }

   public JSONObject getJsonContent(String fileName) {
      ClassLoader classLoader = this.getClass().getClassLoader();
      InputStream inputStream = classLoader.getResourceAsStream(fileName);
      JSONTokener jsonTokener = new JSONTokener(inputStream);
      return new JSONObject(jsonTokener);
   }

   public void validateFileAgainstSchema(String filePath) {
      JSONObject content = this.getJsonContent(filePath);
      this.validateAgainstSchema(content);
   }

   public void validateAgainstSchema(String json) {
      JSONObject jsonObject = new JSONObject(json);
      this.validateAgainstSchema(jsonObject);
   }

   public void validateAgainstSchema(JSONObject json) {
      this.schema.validate(json);
   }
}
