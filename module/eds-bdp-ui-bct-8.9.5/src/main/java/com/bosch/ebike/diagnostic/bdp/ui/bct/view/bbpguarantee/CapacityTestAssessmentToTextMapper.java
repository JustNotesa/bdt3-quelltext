package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee;

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0096\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/CapacityTestAssessmentToTextMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/bdp/services/bbpguaranteecheck/api/TestResultAssessment;",
         "Lkotlin/Pair;",
         "Ljavafx/beans/binding/StringBinding;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutBase$CalloutType;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "bctOverviewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctOverviewTexts;",
         "invoke",
         "capacityTestResultAssessment",
         "eds-bdp-ui-bct"
   }
)
public final class CapacityTestAssessmentToTextMapper implements Function1<TestResultAssessment, Pair<? extends StringBinding, ? extends CalloutType>> {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] switchMapping = new int[com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment.values().length];
         switchMapping[com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment.INCOMPLETE_BBP_DATA.ordinal()] = 1;
         switchMapping[com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment.NO_CAPACITY_TEST.ordinal()] = 2;
         switchMapping[com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment.CAPACITY_TEST_FAILED.ordinal()] = 3;
         switchMapping[com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment.INCOMPLETE_BBP_DATA_AND_NO_CAPACITY_TEST.ordinal()] = 4;
         switchMapping[com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment.OUTSIDE_GUARANTEE.ordinal()] = 5;
         switchMapping[com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment.WITHIN_GUARANTEE_OUTSIDE_SPEC.ordinal()] = 6;
         switchMapping[com.bosch.ebike.diagnostic.bdp.services.bbpguaranteecheck.api.TestResultAssessment.WITHIN_GUARANTEE_WITHIN_SPEC.ordinal()] = 7;
         $EnumSwitchMapping$0 = switchMapping;
      }
   }

   @NotNull
   private BctOverviewTexts bctOverviewTexts;

   @Inject
   public CapacityTestAssessmentToTextMapper(@NotNull BdPropertiesFactory propertiesFactory) {
      super();
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      TextProperties textProperties = propertiesFactory.createTextProperties(BctOverviewTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "propertiesFactory.create\u2026verviewTexts::class.java)");
      this.bctOverviewTexts = (BctOverviewTexts)textProperties;
   }

   @NotNull
   public Pair<StringBinding, CalloutType> invoke(@NotNull TestResultAssessment capacityTestResultAssessment) {
      Intrinsics.checkNotNullParameter(capacityTestResultAssessment, "capacityTestResultAssessment");

      return switch (CapacityTestAssessmentToTextMapper.WhenMappings.$EnumSwitchMapping$0[capacityTestResultAssessment.ordinal()]) {
         case 1 -> TuplesKt.to(this.bctOverviewTexts.noBatteryData(), CalloutType.WARNING);
         case 2 -> TuplesKt.to(this.bctOverviewTexts.executeMeasurement(), CalloutType.WARNING);
         case 3 -> TuplesKt.to(this.bctOverviewTexts.measurementFailedNoAssessmentPossible(), CalloutType.ERROR);
         case 4 -> TuplesKt.to(this.bctOverviewTexts.incompleteDataAndNoMeasurement(), CalloutType.WARNING);
         case 5 -> TuplesKt.to(this.bctOverviewTexts.outsideGuarantee(), CalloutType.INFO);
         case 6 -> TuplesKt.to(this.bctOverviewTexts.withinGuaranteeOutsideSpecification(), CalloutType.ERROR);
         case 7 -> TuplesKt.to(this.bctOverviewTexts.withinGuaranteeWithinSpecification(), CalloutType.SUCCESS);
         default -> throw new NoWhenBranchMatchedException();
      };
   }
}
