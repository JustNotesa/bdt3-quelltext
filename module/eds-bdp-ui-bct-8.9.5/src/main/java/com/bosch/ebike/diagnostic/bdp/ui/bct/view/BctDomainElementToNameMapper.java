package com.bosch.ebike.diagnostic.bdp.ui.bct.view;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0013\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctDomainElementToNameMapper;",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "Ljavafx/beans/binding/StringBinding;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "bctOverviewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctOverviewTexts;",
         "sharedTxtProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "invoke",
         "bctDomainElement",
         "eds-bdp-ui-bct"
   }
)
public final class BctDomainElementToNameMapper implements Function1<BctDomainElement, StringBinding> {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BCT.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.BATTERY.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.CAPACITY_TEST.ordinal()] = 3;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement.WINTER_STORAGE.ordinal()] = 4;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }

   @NotNull
   private TxtProperties sharedTxtProperties;
   @NotNull
   private BctOverviewTexts bctOverviewTexts;

   @Inject
   public BctDomainElementToNameMapper(@NotNull BdPropertiesFactory propertiesFactory) {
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
   public StringBinding invoke(@Nullable BctDomainElement bctDomainElement) {
      StringBinding nameBinding;
      switch (bctDomainElement == null ? -1 : BctDomainElementToNameMapper.WhenMappings.$EnumSwitchMapping$0[bctDomainElement.ordinal()]) {
         case 1:
            nameBinding = this.sharedTxtProperties.bct();
            Intrinsics.checkNotNullExpressionValue(nameBinding, "sharedTxtProperties.bct()");
            break;
         case 2:
            nameBinding = this.sharedTxtProperties.battery();
            Intrinsics.checkNotNullExpressionValue(nameBinding, "sharedTxtProperties.battery()");
            break;
         case 3:
            nameBinding = this.bctOverviewTexts.batteryCapacityTest();
            Intrinsics.checkNotNullExpressionValue(nameBinding, "bctOverviewTexts.batteryCapacityTest()");
            break;
         case 4:
            nameBinding = this.bctOverviewTexts.prepareWinterStorage();
            Intrinsics.checkNotNullExpressionValue(nameBinding, "bctOverviewTexts.prepareWinterStorage()");
            break;
         default:
            nameBinding = this.sharedTxtProperties.unknown();
            Intrinsics.checkNotNullExpressionValue(nameBinding, "sharedTxtProperties.unknown()");
      }

      return nameBinding;
   }
}
