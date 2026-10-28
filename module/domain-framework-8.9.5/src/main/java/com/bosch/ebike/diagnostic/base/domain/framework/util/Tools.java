package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Tools {
   protected static final Logger LOGGER = LoggerFactory.getLogger(Tools.class);
   public static final String SHA256_NAME = "SHA-256";

   private Tools() {
   }

   public static String applyHashAndEncode(String str) {
      try {
         MessageDigest digest = MessageDigest.getInstance("SHA-256");
         digest.update(str.getBytes(StandardCharsets.UTF_8));
         String encodedHash = Base64.getEncoder().encodeToString(digest.digest());
         encodedHash = encodedHash.replace("=", "");
         encodedHash = encodedHash.replace("+", "-");
         return encodedHash.replace("/", "_");
      } catch (NoSuchAlgorithmException | NullPointerException e) {
         LOGGER.error("Could not apply hash function: {}", e.getMessage());
         return null;
      }
   }
}
