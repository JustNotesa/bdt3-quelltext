package com.bosch.ebike.diagnostic.common.common.util;

import java.util.Objects;
import java.util.function.Supplier;
import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ByteUtils {
   private static final Logger LOGGER = LoggerFactory.getLogger(ByteUtils.class);
   private static final char[] HEX_ARRAY = "0123456789ABCDEF".toCharArray();

   private ByteUtils() {
   }

   @Contract(pure = true)
   @NotNull
   public static Object lazyString(@NotNull final Supplier<String> cb) {
      return new Object() {
         @Override
         public String toString() {
            return cb.get();
         }
      };
   }

   @Contract(pure = true)
   public static String bytesToHex(@NotNull byte[] bytes) {
      StringBuilder stringBuilder = new StringBuilder();

      for (byte b : bytes) {
         char[] hexChar = new char[2];
         int v = b & 255;
         hexChar[0] = HEX_ARRAY[v >>> 4];
         hexChar[1] = HEX_ARRAY[v & 15];
         stringBuilder.append("0x");
         stringBuilder.append(new String(hexChar));
         stringBuilder.append(" ");
      }

      return stringBuilder.toString().trim();
   }

   public static Object lazyBytesToHex(@NotNull byte[] bytes) {
      return lazyString(() -> bytesToHex(bytes));
   }

   @Nullable
   public static byte[] parseMacAddress(String macAddress) {
      try {
         return Hex.decodeHex(macAddress.replace(":", ""));
      } catch (DecoderException e) {
         LOGGER.error("Error decoding MAC {}", macAddress, e);
         return null;
      }
   }

   public static String formatMacAddress(byte[] mac) {
      Objects.requireNonNull(mac);
      StringBuilder result = new StringBuilder();

      for (int i = 0; i < mac.length; i++) {
         result.append(String.format("%02X%s", mac[i], i < mac.length - 1 ? ":" : ""));
      }

      return result.toString();
   }
}
