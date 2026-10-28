package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BikeIdValidator {
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeIdValidator.class);

   private BikeIdValidator() {
   }

   public static boolean validateBikeId(String oemBikeId) {
      return oemBikeId == null ? false : oemBikeId.codePoints().allMatch(c -> {
         boolean isAllowedAscii = false;
         if (c < 127 && c > 31 && c != 92 && c != 47 && c != 58 && c != 42 && c != 63 && c != 34 && c != 60 && c != 62 && c != 124) {
            isAllowedAscii = true;
         } else {
            LOGGER.warn("OemBikeId contains permitted character: ASCII {}.", c);
         }

         return isAllowedAscii;
      });
   }

   public static boolean validateBikeId(Character oemBikeIdChar) {
      return validateBikeId(String.valueOf(oemBikeIdChar));
   }
}
