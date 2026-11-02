package com.bosch.ebike.diagnostic.bdp.ui.common.util.translation;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText;
import com.google.inject.Inject;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/BooleanTextTranslator;",
         "",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;)V",
         "getPropertiesFactory",
         "()Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;",
         "translate",
         "Ljavafx/beans/binding/StringBinding;",
         "value",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/data/details/provider/BooleanText;",
         "eds-bdp-ui"
   }
)
public final class BooleanTextTranslator {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.YES.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.NO.ordinal()] = 2;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.ENABLED.ordinal()] = 3;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.DISABLED.ordinal()] = 4;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.AVAILABLE.ordinal()] = 5;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.NOT_AVAILABLE.ordinal()] = 6;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.ACTIVE.ordinal()] = 7;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.INACTIVE.ordinal()] = 8;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.OK.ordinal()] = 9;
         enumSwitchMapping[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.NOT_OK.ordinal()] = 10;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }

   @NotNull
   private final BdPropertiesFactory propertiesFactory;
   @NotNull
   private final SharedProperties.TxtProperties sharedProperties;

   @Inject
   public BooleanTextTranslator(@NotNull BdPropertiesFactory propertiesFactory) {
      super();
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      this.propertiesFactory = propertiesFactory;
      TextProperties textProperties = this.propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
      Intrinsics.checkNotNullExpressionValue(textProperties, "propertiesFactory.create\u2026xtProperties::class.java)");
      this.sharedProperties = (SharedProperties.TxtProperties)textProperties;
   }

   @NotNull
   public final BdPropertiesFactory getPropertiesFactory() {
      return this.propertiesFactory;
   }

   @NotNull
   public final StringBinding translate(@NotNull BooleanText value) {
      Intrinsics.checkNotNullParameter(value, "value");
      StringBinding textBinding;
      switch (BooleanTextTranslator.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1:
            textBinding = this.sharedProperties.yes();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.yes()");
            break;
         case 2:
            textBinding = this.sharedProperties.no();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.no()");
            break;
         case 3:
            textBinding = this.sharedProperties.enabled();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.enabled()");
            break;
         case 4:
            textBinding = this.sharedProperties.disabled();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.disabled()");
            break;
         case 5:
            textBinding = this.sharedProperties.available();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.available()");
            break;
         case 6:
            textBinding = this.sharedProperties.notAvailable();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.notAvailable()");
            break;
         case 7:
            textBinding = this.sharedProperties.active();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.active()");
            break;
         case 8:
            textBinding = this.sharedProperties.inactive();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.inactive()");
            break;
         case 9:
            textBinding = this.sharedProperties.ok();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.ok()");
            break;
         case 10:
            textBinding = this.sharedProperties.notOk();
            Intrinsics.checkNotNullExpressionValue(textBinding, "sharedProperties.notOk()");
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return textBinding;
   }
}
