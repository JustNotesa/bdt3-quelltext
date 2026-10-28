package com.bosch.ebike.diagnostic.service.bes2.update;

import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashBlock;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import org.apache.commons.lang3.StringUtils;

public class IntelHexReader {
   private static final int RECORD_TYPE_BEGIN_INDEX = 7;
   private static final int RECORD_TYPE_END_INDEX = 9;
   private static final int CHECKSUM_LENGTH = 2;

   private IntelHexReader() {
   }

   public static List<Bes2FlashBlock> readHexFile(String hexFile) throws IOException {
      byte[] blockAddress = null;
      int baseAddress = 0;
      int lastWrittenByte = 0;
      StringBuilder sb = new StringBuilder();
      List<Bes2FlashBlock> flashBlocks = new ArrayList<>();
      File f = new File(hexFile);

      try (BufferedReader br = f.exists()
            ? new BufferedReader(new FileReader(hexFile))
            : new BufferedReader(new InputStreamReader(new ByteArrayInputStream(hexFile.getBytes())))) {
         for (String line = br.readLine(); line != null; line = br.readLine()) {
            String recordType = line.substring(7, 9);
            switch (recordType) {
               case "01":
                  byte[] data = hexStringToByteArray(sb.toString());
                  byte[] address = blockAddress != null ? blockAddress : new byte[0];
                  flashBlocks.add(new Bes2FlashBlock(address, data, data.length));
                  return flashBlocks;
               case "02":
                  String sbaString = line.substring(9, 13);
                  byte[] sbaBa = hexStringToByteArray(sbaString);
                  int sbaInt = byteArrayToInteger(sbaBa);
                  baseAddress = sbaInt << 4;
                  break;
               case "00":
                  String recordAddress = line.substring(3, 7);
                  byte[] recordAddressArray = hexStringToByteArray(recordAddress);
                  int recordAddressInt = byteArrayToInteger(recordAddressArray);
                  int absoluteAddressInt = baseAddress + recordAddressInt;
                  if (lastWrittenByte == 0) {
                     blockAddress = integerToByteArray(absoluteAddressInt);
                     sb.append(line, 9, line.length() - 2);
                  } else if (absoluteAddressInt == lastWrittenByte) {
                     sb.append(line, 9, line.length() - 2);
                  } else {
                     byte[] dataArray = hexStringToByteArray(sb.toString());
                     flashBlocks.add(new Bes2FlashBlock(blockAddress, dataArray, dataArray.length));
                     sb.delete(0, sb.length());
                     blockAddress = integerToByteArray(absoluteAddressInt);
                     sb.append(line, 9, line.length() - 2);
                  }

                  String recordLengthString = line.subSequence(1, 3).toString();
                  byte[] recordLengthArray = hexStringToByteArray(recordLengthString);
                  int recordLengthInt = byteArrayToInteger(recordLengthArray);
                  lastWrittenByte = absoluteAddressInt + recordLengthInt;
                  break;
               case "04":
                  String elaString = line.substring(9, 13);
                  byte[] elaBa = hexStringToByteArray(elaString);
                  int elaInt = byteArrayToInteger(elaBa);
                  baseAddress = elaInt << 16;
               case "05":
                  break;
               default:
                  throw new IOException("Incorrect hex file: unknown record type." + recordType);
            }
         }

         return flashBlocks;
      } catch (Exception e) {
         throw new IOException("Incorrect hex file: " + e);
      }
   }

   public static List<Bes2FlashBlock> readHexFile(String hexFile, List<Integer> blockSizes) throws IOException {
      List<Bes2FlashBlock> blocks = readHexFile(hexFile);
      if (blocks.size() == blockSizes.size()) {
         for (int n = 0; n < blocks.size(); n++) {
            blocks.get(n).setSize(blockSizes.get(n));
         }
      }

      return blocks;
   }

   public static Bes2FlashBlock readHexFileData(String hexFileName) throws IOException {
      BufferedReader br = new BufferedReader(new FileReader(hexFileName));
      StringBuilder sb = new StringBuilder();

      Bes2FlashBlock flashBlock;
      try {
         for (String line = br.readLine(); line != null; line = br.readLine()) {
            String recordType = line.substring(7, 9);
            if (StringUtils.equals(recordType, "00")) {
               sb.append(line, 9, line.length() - 2);
            }
         }

         byte[] dataArray = hexStringToByteArray(sb.toString());
         flashBlock = new Bes2FlashBlock(new byte[0], dataArray, dataArray.length);
      } finally {
         br.close();
      }

      return flashBlock;
   }

   private static byte[] hexStringToByteArray(String hex) {
      return HexFormat.of().parseHex(hex);
   }

   public static int byteArrayToInteger(byte[] by) {
      if (by == null) {
         return 0;
      }

      int iSize = 4;
      int iVal = 0;
      if (by.length < iSize) {
         iSize = by.length;
      }

      for (int i = 0; i < iSize; i++) {
         iVal = (iVal << 8) + (by[i] & 255);
      }

      return iVal;
   }

   public static byte[] integerToByteArray(int value) {
      byte[] by = new byte[4];

      for (int i = 0; i < 4; i++) {
         int shift = i << 3;
         by[3 - i] = (byte)((value & 255 << shift) >>> shift);
      }

      return by;
   }

   public static byte[] concatByteArrays(byte[] by1, byte[] by2) {
      byte[] by = new byte[by1.length + by2.length];
      System.arraycopy(by1, 0, by, 0, by1.length);
      System.arraycopy(by2, 0, by, by1.length, by2.length);
      return by;
   }
}
