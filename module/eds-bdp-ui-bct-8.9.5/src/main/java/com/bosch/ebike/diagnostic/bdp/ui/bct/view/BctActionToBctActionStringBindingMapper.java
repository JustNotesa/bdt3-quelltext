package com.bosch.ebike.diagnostic.bdp.ui.bct.view;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.base.ui.util.BindingUtils.ConstantBinding;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctActionToBctActionStringBindingMapper;",
         "",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "bctOverviewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctOverviewTexts;",
         "sharedTxtProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "button",
         "Ljavafx/beans/binding/StringBinding;",
         "bctAction",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;",
         "description",
         "error",
         "resultNotPresent",
         "bctDomainElement",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "title",
         "Companion",
         "eds-bdp-ui-bct"
   }
)
public final class BctActionToBctActionStringBindingMapper {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] domainElementMapping = new int[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.values().length];
         domainElementMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST.ordinal()] = 1;
         domainElementMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.WINTER_STORAGE.ordinal()] = 2;
         domainElementMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BATTERY.ordinal()] = 3;
         $EnumSwitchMapping$0 = domainElementMapping;
         int[] actionMapping = new int[com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction.values().length];
         actionMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction.CAPACITY_TEST.ordinal()] = 1;
         actionMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction.WINTER_STORAGE.ordinal()] = 2;
         $EnumSwitchMapping$1 = actionMapping;
      }
   }

   @NotNull
   public static final BctActionToBctActionStringBindingMapper.Companion Companion = new BctActionToBctActionStringBindingMapper.Companion(null);
   @NotNull
   private TxtProperties sharedTxtProperties;
   @NotNull
   private BctOverviewTexts bctOverviewTexts;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public BctActionToBctActionStringBindingMapper(@NotNull BdPropertiesFactory propertiesFactory) {
      super();
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      TextProperties textProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "propertiesFactory.create\u2026xtProperties::class.java)");
      this.sharedTxtProperties = (TxtProperties)textProperties;
      textProperties = propertiesFactory.createTextProperties(BctOverviewTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "propertiesFactory.create\u2026verviewTexts::class.java)");
      this.bctOverviewTexts = (BctOverviewTexts)textProperties;
   }

   @NotNull
   public final StringBinding title(@NotNull BctDomainElement bctDomainElement) {
      Intrinsics.checkNotNullParameter(bctDomainElement, "bctDomainElement");
      StringBinding titleBinding;
      switch (BctActionToBctActionStringBindingMapper.WhenMappings.$EnumSwitchMapping$0[bctDomainElement.ordinal()]) {
         case 1:
            titleBinding = this.bctOverviewTexts.testResultTitle();
            Intrinsics.checkNotNullExpressionValue(titleBinding, "bctOverviewTexts.testResultTitle()");
            break;
         case 2:
            titleBinding = this.sharedTxtProperties.batteryInfo();
            Intrinsics.checkNotNullExpressionValue(titleBinding, "sharedTxtProperties.batteryInfo()");
            break;
         case 3:
            titleBinding = this.bctOverviewTexts.availableCapacity();
            Intrinsics.checkNotNullExpressionValue(titleBinding, "bctOverviewTexts.availableCapacity()");
            break;
         default:
            LOGGER.warn("BctDomainElement." + bctDomainElement + " is not supported for BctAction-Outcome title.");
            titleBinding = new ConstantBinding("");
      }

      return titleBinding;
   }

   @NotNull
   public final StringBinding description(@NotNull BctAction bctAction) {
      Intrinsics.checkNotNullParameter(bctAction, "bctAction");
      StringBinding descriptionBinding;
      switch (BctActionToBctActionStringBindingMapper.WhenMappings.$EnumSwitchMapping$1[bctAction.ordinal()]) {
         case 1:
            descriptionBinding = this.bctOverviewTexts.batteryCapacityTestDescription();
            Intrinsics.checkNotNullExpressionValue(descriptionBinding, "bctOverviewTexts.batteryCapacityTestDescription()");
            break;
         case 2:
            descriptionBinding = this.bctOverviewTexts.winterStorageDescription();
            Intrinsics.checkNotNullExpressionValue(descriptionBinding, "bctOverviewTexts.winterStorageDescription()");
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return descriptionBinding;
   }

   @NotNull
   public final StringBinding button(@NotNull BctAction bctAction) {
      Intrinsics.checkNotNullParameter(bctAction, "bctAction");
      StringBinding buttonBinding;
      switch (BctActionToBctActionStringBindingMapper.WhenMappings.$EnumSwitchMapping$1[bctAction.ordinal()]) {
         case 1:
            buttonBinding = this.bctOverviewTexts.startNewTest();
            Intrinsics.checkNotNullExpressionValue(buttonBinding, "bctOverviewTexts.startNewTest()");
            break;
         case 2:
            buttonBinding = this.bctOverviewTexts.startNewWinterStorage();
            Intrinsics.checkNotNullExpressionValue(buttonBinding, "bctOverviewTexts.startNewWinterStorage()");
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return buttonBinding;
   }

   @NotNull
   public final StringBinding resultNotPresent(@NotNull BctDomainElement bctDomainElement) {
      Intrinsics.checkNotNullParameter(bctDomainElement, "bctDomainElement");
      StringBinding resultNotPresentBinding;
      switch (BctActionToBctActionStringBindingMapper.WhenMappings.$EnumSwitchMapping$0[bctDomainElement.ordinal()]) {
         case 1:
            resultNotPresentBinding = this.bctOverviewTexts.testResultNotPresent();
            Intrinsics.checkNotNullExpressionValue(resultNotPresentBinding, "bctOverviewTexts.testResultNotPresent()");
            break;
         case 2:
            resultNotPresentBinding = this.bctOverviewTexts.winterStorageResultNotPresent();
            Intrinsics.checkNotNullExpressionValue(resultNotPresentBinding, "bctOverviewTexts.winterStorageResultNotPresent()");
            break;
         case 3:
            resultNotPresentBinding = this.bctOverviewTexts.capacityTestResultNotPresent();
            Intrinsics.checkNotNullExpressionValue(resultNotPresentBinding, "bctOverviewTexts.capacityTestResultNotPresent()");
            break;
         default:
            LOGGER.warn("BctDomainElement." + bctDomainElement + " is not supported for BctAction-Outcome resultNotPresent.");
            resultNotPresentBinding = new ConstantBinding("");
      }

      return resultNotPresentBinding;
   }

   @NotNull
   public final StringBinding error(@NotNull BctAction bctAction) {
      Intrinsics.checkNotNullParameter(bctAction, "bctAction");
      StringBinding errorBinding;
      switch (BctActionToBctActionStringBindingMapper.WhenMappings.$EnumSwitchMapping$1[bctAction.ordinal()]) {
         case 1:
            errorBinding = this.bctOverviewTexts.bctMeasurementErrorResult();
            Intrinsics.checkNotNullExpressionValue(errorBinding, "bctOverviewTexts.bctMeasurementErrorResult()");
            break;
         case 2:
            errorBinding = this.bctOverviewTexts.bctDischargeErrorResult();
            Intrinsics.checkNotNullExpressionValue(errorBinding, "bctOverviewTexts.bctDischargeErrorResult()");
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return errorBinding;
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   static {
      Logger logger = LoggerFactory.getLogger(Companion.getClass());
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(this::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctActionToBctActionStringBindingMapper$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "eds-bdp-ui-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return BctActionToBctActionStringBindingMapper.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
