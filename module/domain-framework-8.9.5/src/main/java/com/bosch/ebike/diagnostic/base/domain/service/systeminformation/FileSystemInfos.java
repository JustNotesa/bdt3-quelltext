package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oshi.SystemInfo;
import oshi.software.os.FileSystem;
import oshi.software.os.OSFileStore;

class FileSystemInfos extends AbstractBasicSystemInformation {
   private final LinkedHashMap<SystemInformation, String> fileSystemData = new LinkedHashMap<>();
   private final ArrayList<LinkedHashMap<SystemInformation, String>> fileStoresData = new ArrayList<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.fileSystemData.clear();
      this.fileStoresData.forEach(Map::clear);
      this.fileStoresData.clear();
      FileSystem fileSystem = systemInfo.getOperatingSystem().getFileSystem();
      this.fileSystemData.put(SystemInformation.FILE_SYSTEM_OPEN_FILE_DESCRIPTORS, String.valueOf(fileSystem.getOpenFileDescriptors()));
      this.fileSystemData.put(SystemInformation.FILE_SYSTEM_MAX_FILE_DESCRIPTORS, String.valueOf(fileSystem.getMaxFileDescriptors()));
      List<OSFileStore> osFileStores = fileSystem.getFileStores();
      osFileStores.forEach(osFileStore -> {
         LinkedHashMap<SystemInformation, String> fileStoreInfo = new LinkedHashMap<>();
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_USABLE_SPACE, String.valueOf(osFileStore.getUsableSpace()));
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_TOTAL_SPACE, String.valueOf(osFileStore.getTotalSpace()));
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_LOGICAL_VOLUME, osFileStore.getLogicalVolume());
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_NAME, osFileStore.getName());
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_DESCRIPTION, osFileStore.getDescription());
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_TYPE, osFileStore.getType());
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_FREE_INODES, String.valueOf(osFileStore.getFreeInodes()));
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_TOTAL_INODES, String.valueOf(osFileStore.getTotalInodes()));
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_VOLUME, osFileStore.getVolume());
         fileStoreInfo.put(SystemInformation.OS_FILE_STORE_MOUNT, osFileStore.getMount());
         this.fileStoresData.add(fileStoreInfo);
      });
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      Map<SystemInformation, String> result = new EnumMap<>(this.fileSystemData);
      result.put(SystemInformation.OS_FILE_STORE_COUNT, String.valueOf(this.fileStoresData.size()));
      this.fileStoresData.forEach(fileStore -> fileStore.forEach((key, value) -> result.merge(key, value, (v1, v2) -> v1 + key.getSeparator() + v2)));
      return result;
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      this.printLinkedList(
         SystemInformation.FILE_SYSTEM.getDisplayText() + ": ", this.fileSystemData, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
      );
      this.fileStoresData
         .forEach(
            value -> this.printLinkedList(
               AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1 + SystemInformation.OS_FILE_STORE.getDisplayText() + ": ",
               (LinkedHashMap<SystemInformation, String>)value,
               AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_2,
               stringBuilder
            )
         );
   }
}
