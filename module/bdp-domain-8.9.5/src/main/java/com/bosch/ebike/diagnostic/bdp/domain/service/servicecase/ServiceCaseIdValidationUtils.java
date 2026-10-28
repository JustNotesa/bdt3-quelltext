package com.bosch.ebike.diagnostic.bdp.domain.service.servicecase;

import java.util.regex.Pattern;

public class ServiceCaseIdValidationUtils {
   private static final Pattern matchCaseId = Pattern.compile("^([a-zA-Z0-9]{8,20})$");
   private static final Pattern matchSalesforceId = Pattern.compile("^([a-zA-Z0-9]{15}|[a-zA-Z0-9]{18})$");

   private ServiceCaseIdValidationUtils() {
   }

   public static boolean isValidCaseId(String id) {
      return id == null ? false : matchCaseId.matcher(id).find();
   }

   public static boolean isValidSalesForceId(String id) {
      return id == null ? false : matchSalesforceId.matcher(id).find();
   }
}
