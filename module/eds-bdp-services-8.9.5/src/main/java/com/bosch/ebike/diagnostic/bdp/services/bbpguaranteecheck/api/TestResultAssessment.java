package com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api;

import kotlin.Metadata;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
         "",
         "(Ljava/lang/String;I)V",
         "INCOMPLETE_BBP_DATA",
         "NO_CAPACITY_TEST",
         "INCOMPLETE_BBP_DATA_AND_NO_CAPACITY_TEST",
         "CAPACITY_TEST_FAILED",
         "WITHIN_GUARANTEE_WITHIN_SPEC",
         "WITHIN_GUARANTEE_OUTSIDE_SPEC",
         "OUTSIDE_GUARANTEE",
         "eds-bdp-services"
   }
)
public enum TestResultAssessment {
   INCOMPLETE_BBP_DATA,
   NO_CAPACITY_TEST,
   INCOMPLETE_BBP_DATA_AND_NO_CAPACITY_TEST,
   CAPACITY_TEST_FAILED,
   WITHIN_GUARANTEE_WITHIN_SPEC,
   WITHIN_GUARANTEE_OUTSIDE_SPEC,
   OUTSIDE_GUARANTEE;

   private static final TestResultAssessment[] $VALUES = $values();

   private static final TestResultAssessment[] $values() {
      return new TestResultAssessment[]{
         INCOMPLETE_BBP_DATA,
         NO_CAPACITY_TEST,
         INCOMPLETE_BBP_DATA_AND_NO_CAPACITY_TEST,
         CAPACITY_TEST_FAILED,
         WITHIN_GUARANTEE_WITHIN_SPEC,
         WITHIN_GUARANTEE_OUTSIDE_SPEC,
         OUTSIDE_GUARANTEE
      };
   }
}
