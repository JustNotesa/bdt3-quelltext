package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oshi.SystemInfo;
import oshi.hardware.HWDiskStore;
import oshi.hardware.HWPartition;
import oshi.util.FormatUtil;

class DiskInfos extends AbstractBasicSystemInformation {
   private final ArrayList<LinkedHashMap<SystemInformation, String>> diskDatas = new ArrayList<>();

   @Override
   public void makeSnapshot(SystemInfo systemInfo) {
      this.diskDatas.forEach(Map::clear);
      this.diskDatas.clear();

      for (HWDiskStore disk : systemInfo.getHardware().getDiskStores()) {
         LinkedHashMap<SystemInformation, String> diskInfos = new LinkedHashMap<>();
         diskInfos.put(SystemInformation.DISK_STORE_NAME, disk.getName());
         diskInfos.put(SystemInformation.DISK_STORE_MODEL, disk.getModel());
         diskInfos.put(SystemInformation.DISK_STORE_SERIALNUMBER, disk.getSerial());
         diskInfos.put(SystemInformation.DISK_STORE_SIZE, disk.getSize() > 0L ? FormatUtil.formatBytesDecimal(disk.getSize()) : "?");
         long reads = disk.getReads();
         diskInfos.put(SystemInformation.DISK_STORE_READS, String.valueOf(reads));
         long writes = disk.getWrites();
         diskInfos.put(SystemInformation.DISK_STORE_WRITES, String.valueOf(writes));
         diskInfos.put(SystemInformation.DISK_STORE_READ_BYTES, reads > 0L ? FormatUtil.formatBytes(disk.getReadBytes()) : "?");
         diskInfos.put(SystemInformation.DISK_STORE_WRITE_BYTES, writes > 0L ? FormatUtil.formatBytes(disk.getWriteBytes()) : "?");
         List<HWPartition> partitions = disk.getPartitions();
         diskInfos.put(SystemInformation.DISK_STORE_PARTITION_COUNT, String.valueOf(partitions.size()));

         for (HWPartition part : partitions) {
            String partitionInfos = String.format(
               "id(%s), name (%s), type (%s), major (%d), size (%s), mountPoint (%s)",
               part.getIdentification(),
               part.getName(),
               part.getType(),
               part.getMajor(),
               FormatUtil.formatBytesDecimal(part.getSize()),
               part.getMountPoint()
            );
            this.putKeyValueOrAppendValueIfMapKeyExists(
               diskInfos, SystemInformation.DISK_STORE_PARTITION, partitionInfos, SystemInformation.DISK_STORE_PARTITION.getSubSeparator()
            );
         }

         this.diskDatas.add(diskInfos);
      }
   }

   @Override
   Map<SystemInformation, String> getInformationsMap(SystemInfo systemInfo) {
      this.makeSnapshot(systemInfo);
      Map<SystemInformation, String> result = new EnumMap<>(SystemInformation.class);
      result.put(SystemInformation.DISK_STORE_COUNT, String.valueOf(this.diskDatas.size()));
      this.diskDatas.forEach(disk -> disk.forEach((key, value) -> result.merge(key, value, (v1, v2) -> v1 + key.getSeparator() + v2)));
      return result;
   }

   @Override
   void writeSnapshotToStringBuilder(StringBuilder stringBuilder) {
      String title = SystemInformation.DISK_STORE.getDisplayText() + ": ";
      if (this.diskDatas.isEmpty()) {
         this.printString(title, null, stringBuilder);
      } else {
         this.diskDatas
            .forEach(
               value -> this.printLinkedList(
                  title, (LinkedHashMap<SystemInformation, String>)value, AbstractBasicSystemInformation.LIST_LINE_SEPARATOR_LEVEL_1, stringBuilder
               )
            );
      }
   }
}
