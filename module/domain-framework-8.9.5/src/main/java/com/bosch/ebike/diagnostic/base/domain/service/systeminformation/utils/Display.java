package com.bosch.ebike.diagnostic.base.domain.service.systeminformation.utils;

import jakarta.xml.bind.DatatypeConverter;
import java.util.ArrayList;
import java.util.List;
import oshi.util.EdidUtil;

public class Display {
   private final String manufacturerId;
   private final int hcm;
   private final int vcm;
   private final String productId;
   private final String serialNo;
   private final String version;
   private final int calendarWeek;
   private final int year;
   private final List<String> serialNumbers = new ArrayList<>();
   private final List<String> unspecified = new ArrayList<>();
   private final List<DisplayRangeLimits> displayRangeLimitsList = new ArrayList<>();
   private final List<String> monitorNames = new ArrayList<>();
   private final List<String> whiteDataPointData = new ArrayList<>();
   private final List<String> standardTimingId = new ArrayList<>();
   private final List<String> manufacturerData = new ArrayList<>();
   private final List<DisplayTiming> preferedTiming = new ArrayList<>();

   public Display(byte[] edid) {
      this.manufacturerId = EdidUtil.getManufacturerID(edid);
      this.hcm = EdidUtil.getHcm(edid);
      this.vcm = EdidUtil.getVcm(edid);
      this.productId = EdidUtil.getProductID(edid);
      this.serialNo = EdidUtil.getSerialNo(edid);
      this.version = EdidUtil.getVersion(edid);
      this.calendarWeek = EdidUtil.getWeek(edid) * 12 / 52 + 1;
      this.year = EdidUtil.getYear(edid);
      this.parseDescriptors(EdidUtil.getDescriptors(edid));
   }

   private void parseDescriptors(byte[][] descriptors) {
      for (byte[] descriptor : descriptors) {
         switch (EdidUtil.getDescriptorType(descriptor)) {
            case 250:
               this.standardTimingId.add(DatatypeConverter.printHexBinary(descriptor));
               break;
            case 251:
               this.whiteDataPointData.add(DatatypeConverter.printHexBinary(descriptor));
               break;
            case 252:
               this.monitorNames.add(EdidUtil.getDescriptorText(descriptor));
               break;
            case 253:
               this.displayRangeLimitsList.add(new DisplayRangeLimits(descriptor));
               break;
            case 254:
               this.unspecified.add(EdidUtil.getDescriptorText(descriptor));
               break;
            case 255:
               this.serialNumbers.add(EdidUtil.getDescriptorText(descriptor));
               break;
            default:
               if (EdidUtil.getDescriptorType(descriptor) <= 15 && EdidUtil.getDescriptorType(descriptor) >= 0) {
                  this.manufacturerData.add(DatatypeConverter.printHexBinary(descriptor));
               } else {
                  this.preferedTiming.add(new DisplayTiming(descriptor));
               }
         }
      }
   }

   public String getManufacturerId() {
      return this.manufacturerId;
   }

   public int getHcm() {
      return this.hcm;
   }

   public int getVcm() {
      return this.vcm;
   }

   public String getProductId() {
      return this.productId;
   }

   public String getSerialNo() {
      return this.serialNo;
   }

   public String getVersion() {
      return this.version;
   }

   public int getCalendarWeek() {
      return this.calendarWeek;
   }

   public int getYear() {
      return this.year;
   }

   public List<String> getSerialNumbers() {
      return this.serialNumbers;
   }

   public List<String> getUnspecified() {
      return this.unspecified;
   }

   public List<DisplayRangeLimits> getDisplayRangeLimitsList() {
      return this.displayRangeLimitsList;
   }

   public List<String> getMonitorNames() {
      return this.monitorNames;
   }

   public List<String> getWhiteDataPointData() {
      return this.whiteDataPointData;
   }

   public List<String> getStandardTimingId() {
      return this.standardTimingId;
   }

   public List<String> getManufacturerData() {
      return this.manufacturerData;
   }

   public List<DisplayTiming> getPreferedTiming() {
      return this.preferedTiming;
   }
}
