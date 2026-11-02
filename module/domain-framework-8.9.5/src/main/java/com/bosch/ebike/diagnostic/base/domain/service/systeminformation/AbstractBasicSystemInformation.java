package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.security.InvalidParameterException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import oshi.SystemInfo;

public abstract class AbstractBasicSystemInformation {
   static final String LINE_SEPARATOR = System.lineSeparator();
   private static final String TAB = "\t";
   static final String LIST_LINE_SEPARATOR_LEVEL_1 = LINE_SEPARATOR + "\t";
   static final String LIST_LINE_SEPARATOR_LEVEL_2 = LINE_SEPARATOR + "\t\t";
   static final String TITLE_SUCCESSOR = ": ";
   private static final String TEXT_NO_DATA = "no Data";

   abstract void writeSnapshotToStringBuilder(StringBuilder stringBuilder);

   abstract void makeSnapshot(SystemInfo systemInfo);

   abstract Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo);

   public final void getSnapshot(StringBuilder stringBuilder) {
      if (stringBuilder == null) {
         throw new InvalidParameterException("parameter stringBuilder are not allowed to be null");
      }

      this.writeSnapshotToStringBuilder(stringBuilder);
   }

   void printString(String header, String value, StringBuilder stringBuilder) {
      stringBuilder.append(header);
      if (value == null) {
         stringBuilder.append("no Data");
      } else {
         stringBuilder.append(value);
      }
   }

   void printLinkedList(String header, LinkedHashMap<SystemInformation, String> list, String prefix, StringBuilder stringBuilder) {
      stringBuilder.append(header);
      if (list != null && !list.isEmpty()) {
         list.forEach((key, value) -> this.mapEntryToStringBuilder(key.getDisplayText(), value, prefix, stringBuilder));
      } else {
         stringBuilder.append("no Data");
      }
   }

   private void mapEntryToStringBuilder(String key, String value, String prefix, StringBuilder stringBuilder) {
      stringBuilder.append(prefix).append(key).append(": ").append(value);
   }

   protected void putKeyValueOrAppendValueIfMapKeyExists(
      @NotNull Map<SystemInformation, String> map, @NotNull SystemInformation key, @NotNull String value, @NotNull String separator
   ) {
      if (map.containsKey(key)) {
         map.put(key, map.get(key) + separator + value);
      } else {
         map.put(key, value);
      }
   }
}
