package com.bosch.ebike.diagnostic.bdp.ui.bct.view.bbpguarantee;

import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ$\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0096\u0002\u00a2\u0006\u0002\u0010\rR\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/bbpguarantee/GuaranteeResultToTextMapper;",
         "Lkotlin/Function1;",
         "",
         "Lkotlin/Pair;",
         "Ljavafx/beans/binding/StringBinding;",
         "Lcom/bosch/ebike/diagnostic/base/ui/control/callout/BdCalloutBase$CalloutType;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "bctOverviewTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/view/BctOverviewTexts;",
         "invoke",
         "isInGuarantee",
         "(Ljava/lang/Boolean;)Lkotlin/Pair;",
         "eds-bdp-ui-bct"
   }
)
public final class GuaranteeResultToTextMapper implements Function1<Boolean, Pair<? extends StringBinding, ? extends CalloutType>> {
   @NotNull
   private BctOverviewTexts bctOverviewTexts;

   @Inject
   public GuaranteeResultToTextMapper(@NotNull BdPropertiesFactory propertiesFactory) {
      super();
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      TextProperties textProperties = propertiesFactory.createTextProperties(BctOverviewTexts.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "propertiesFactory.create\u2026verviewTexts::class.java)");
      this.bctOverviewTexts = (BctOverviewTexts)textProperties;
   }

   @NotNull
   public Pair<StringBinding, CalloutType> invoke(@Nullable Boolean isInGuarantee) {
      return isInGuarantee == null
         ? TuplesKt.to(this.bctOverviewTexts.noBatteryData(), CalloutType.WARNING)
         : (
            isInGuarantee
               ? TuplesKt.to(this.bctOverviewTexts.guaranteeAssessmentSuccess(), CalloutType.SUCCESS)
               : TuplesKt.to(this.bctOverviewTexts.guaranteeAssessmentFailure(), CalloutType.ERROR)
         );
   }
}
