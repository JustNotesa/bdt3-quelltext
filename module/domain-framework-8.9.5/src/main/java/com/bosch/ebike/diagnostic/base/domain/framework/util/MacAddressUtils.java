package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.util.Locale;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;

public class MacAddressUtils {
   private static final Pattern patternBasic = Pattern.compile("^[@]?([0-9A-Fa-f]{2}[:-[\\s]]?){5}([0-9A-Fa-f]{2})$");
   private static final Pattern patternPublic = Pattern.compile("^[@]?([0-9A-Fa-f]{2}[:-[\\s]]?){6}(00|01)([:-[\\s]]?[0-9A-Fa-f]{2}){2}$");

   private MacAddressUtils() {
   }

   public static boolean isValidAddress(String macAddressString) {
      return macAddressString != null && (patternBasic.matcher(macAddressString).matches() || patternPublic.matcher(macAddressString).matches());
   }

   public static boolean isSameAddress(String macOne, String macTwo) {
      return isValidAddress(macOne) && isValidAddress(macTwo) && StringUtils.equals(toHexString(macOne).substring(0, 12), toHexString(macTwo).substring(0, 12));
   }

   public static String toHexString(String macAddressString) {
      return macAddressString.replace("@", "").replace(":", "").replace("-", "").replace(" ", "").toUpperCase(Locale.ROOT);
   }
}
