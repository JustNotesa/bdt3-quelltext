package com.bosch.ebike.diagnostic.service.bes3.container.api;

import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UpdateContainerParser {
   public static final int HEADER_LENGTH = 32;
   public static final int HEADER_LENGTH_OFFSET = 10;
   public static final int HEADER_VERSION_OFFSET = 11;
   public static final int HEADER_OFFSET_METADATA_OFFSET = 12;
   public static final int METADATA_PRODUCT_CODE_LENGTH = 7;
   public static final int HEADER_MAGIC_LENGTH = 10;
   private static final String UNEXPECTED_END_OF_INPUT_STREAM = "Unexpected end of InputStream!";
   private static final Logger LOGGER = LoggerFactory.getLogger(UpdateContainerParser.class);
   private static final int MAXIMUM_NO_OF_SERIAL_NUBMERS_TO_DECODE = 10;
   private static final int MAXIMUM_SERIAL_NUMBER_LENGTH = 100;
   private boolean parsingSucceeded = false;
   private String productCode;
   private String softwareVersion;
   private String hardwareSoftwareVersion;
   private String buildTime;
   private String minimumBootloaderVersion;
   private short flags;
   private UpdateContainerParser.ComponentType componentType = UpdateContainerParser.ComponentType.UNKNOWN;
   private List<String> serialNumbersAlwaysInstall = new ArrayList<>();

   public short getFlags() {
      return this.flags;
   }

   @Inject
   public UpdateContainerParser(@Assisted InputStream inputStream) {
      this.decode(inputStream);
   }

   private void decode(InputStream inputStream) {
      try {
         int bytesRead = 0;
         byte[] headerRaw = new byte[32];
         bytesRead = inputStream.read(headerRaw);
         if (bytesRead != 32) {
            throw new IOException("Unexpected end of InputStream!");
         }

         ByteBuffer header = ByteBuffer.wrap(headerRaw);
         header.order(ByteOrder.LITTLE_ENDIAN);
         byte[] headermagic = new byte[10];
         header.get(headermagic);
         String headerMagicString = new String(headermagic);
         int headerLength = header.get(10);
         int version = header.get(11);
         if (!"BES3UPDATE".equals(headerMagicString) || headerLength != 32 || version != 3) {
            throw new UnsupportedEncodingException("Invalid update container encoding, wrong magic, header length or header version!");
         }

         int metaDataOffset = header.getInt(12);
         long skipAmount = metaDataOffset - 32;
         if (inputStream.skip(skipAmount) != skipAmount) {
            throw new IOException("Unexpected end of InputStream!");
         }

         int metaDataLength = inputStream.read();
         byte[] metaRaw = new byte[metaDataLength - 1];
         bytesRead = inputStream.read(metaRaw);
         if (bytesRead != metaDataLength - 1) {
            throw new IOException("Unexpected end of InputStream!");
         }

         ByteBuffer meta = ByteBuffer.wrap(metaRaw);
         meta.order(ByteOrder.LITTLE_ENDIAN);
         int metaDataVersion = meta.get();
         if (metaDataVersion != 3) {
            throw new UnsupportedEncodingException("Invalid update container encoding, metadata format version not supported!");
         }

         byte[] productCodeRaw = new byte[7];
         meta.get(productCodeRaw);
         this.productCode = new String(productCodeRaw);
         this.initializeComponentTypeFromProductCode();
         int softwareVersionLength = meta.get();
         byte[] softwareVersionRaw = new byte[softwareVersionLength];
         meta.get(softwareVersionRaw);
         this.softwareVersion = new String(softwareVersionRaw);
         int buildTimeLength = meta.get();
         byte[] buildTimeRaw = new byte[buildTimeLength];
         meta.get(buildTimeRaw);
         this.buildTime = new String(buildTimeRaw);
         int hwSwVersionLength = meta.get();
         byte[] hwSwVersionRaw = new byte[hwSwVersionLength];
         meta.get(hwSwVersionRaw);
         this.hardwareSoftwareVersion = new String(hwSwVersionRaw);
         int minimumBootloaderVersionLength = meta.get();
         byte[] minimumBootloaderVersionRaw = new byte[minimumBootloaderVersionLength];
         meta.get(minimumBootloaderVersionRaw);
         this.minimumBootloaderVersion = new String(minimumBootloaderVersionRaw);
         this.flags = meta.getShort();
         int remainingBytes = meta.remaining();
         int serialNumberSize = Math.min(meta.getShort(), Math.min(1000, remainingBytes));

         for (int i = 0; i < serialNumberSize; i++) {
            ByteBuffer stringView = meta.slice();
            int charCount = 0;

            while (meta.hasRemaining() && meta.get() != 0 && charCount < 100) {
               charCount++;
            }

            stringView.limit(charCount);
            this.serialNumbersAlwaysInstall.add(StandardCharsets.UTF_8.decode(stringView).toString());
            i += charCount;
         }

         this.parsingSucceeded = true;
      } catch (IOException e) {
         LOGGER.error("Got IOException during decode!", e);
      }
   }

   private void initializeComponentTypeFromProductCode() {
      this.componentType = UpdateContainerParser.ComponentType.UNKNOWN;
      if (this.productCode != null) {
         if (this.productCode.startsWith("BRC")) {
            this.componentType = UpdateContainerParser.ComponentType.BRC;
         } else if (this.productCode.startsWith("BDU")) {
            this.componentType = UpdateContainerParser.ComponentType.BDU;
         } else if (this.productCode.startsWith("BBP")) {
            this.componentType = UpdateContainerParser.ComponentType.BBP;
         }
      }
   }

   public String getMinimumBootloaderVersion() {
      return this.minimumBootloaderVersion;
   }

   public String getProductCode() {
      return this.productCode;
   }

   public String getSoftwareVersion() {
      return this.softwareVersion;
   }

   public String getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   public String getBuildTime() {
      return this.buildTime;
   }

   public UpdateContainerParser.ComponentType getComponentType() {
      return this.componentType;
   }

   public boolean isBootloader() {
      return (this.flags & 1) > 0;
   }

   public boolean isParsingSucceeded() {
      return this.parsingSucceeded;
   }

   public List<String> getSerialNumbersAlwaysInstall() {
      return this.serialNumbersAlwaysInstall;
   }

   @Override
   public String toString() {
      return "UpdateContainerParser{parsingSucceeded="
         + this.parsingSucceeded
         + ", productCode='"
         + this.productCode
         + "', softwareVersion='"
         + this.softwareVersion
         + "', hardwareSoftwareVersion='"
         + this.hardwareSoftwareVersion
         + "', buildTime='"
         + this.buildTime
         + "', minimumBootloaderVersion='"
         + this.minimumBootloaderVersion
         + "', flags="
         + this.flags
         + ", componentType="
         + this.componentType
         + ", serialNumbersAlwaysInstall="
         + this.serialNumbersAlwaysInstall
         + "}";
   }

   public enum ComponentType {
      BDU,
      BRC,
      BBP,
      UNKNOWN;
   }

   public interface Provider {
      UpdateContainerParser get(InputStream inputStream);
   }
}
