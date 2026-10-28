package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import java.util.Arrays;
import java.util.Set;
import java.util.regex.Pattern;

public class ProductCodeUtils {
   private ProductCodeUtils() {
      throw new IllegalStateException("Utility class");
   }

   public static boolean matches(String productCodeSpecification, String productCode) {
      return productCodeSpecification != null && productCode != null
         ? Pattern.compile(productCodeSpecification.toUpperCase().replace("X", ".")).matcher(productCode.toUpperCase()).find()
         : false;
   }

   public static String determineKey(String productCode, Set<String> keySetWithPatterns) {
      return keySetWithPatterns.stream()
         .filter(productCodePattern -> Pattern.compile(Bike.convertProductCodeToRegex(productCodePattern)).matcher(productCode).find())
         .findAny()
         .orElse("n/a");
   }

   public static TYPE_VARIANT getTypeVariantFromProductCode(String productCode) {
      String shortened = productCode.toUpperCase().substring(0, productCode.length() - 1);
      return Arrays.stream(TYPE_VARIANT.values())
         .filter(tv -> tv.toString().contains(shortened))
         .findFirst()
         .orElse(shortened.length() >= 3 ? getTypeVariantFromProductCode(shortened) : null);
   }
}
