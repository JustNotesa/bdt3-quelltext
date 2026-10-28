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
         int[] var0 = new int[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.values().length];
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.YES.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.NO.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.ENABLED.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.DISABLED.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.AVAILABLE.ordinal()] = 5;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.NOT_AVAILABLE.ordinal()] = 6;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.ACTIVE.ordinal()] = 7;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.INACTIVE.ordinal()] = 8;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.OK.ordinal()] = 9;
         var0[com.bosch.ebike.diagnostic.bdp.ui.common.data.details.provider.BooleanText.NOT_OK.ordinal()] = 10;
         $EnumSwitchMapping$0 = var0;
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
      TextProperties var10001 = this.propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "propertiesFactory.create\u2026xtProperties::class.java)");
      this.sharedProperties = (SharedProperties.TxtProperties)var10001;
   }

   @NotNull
   public final BdPropertiesFactory getPropertiesFactory() {
      return this.propertiesFactory;
   }

   @NotNull
   public final StringBinding translate(@NotNull BooleanText value) {
      Intrinsics.checkNotNullParameter(value, "value");
      StringBinding var10000;
      switch (BooleanTextTranslator.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1:
            var10000 = this.sharedProperties.yes();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.yes()");
            break;
         case 2:
            var10000 = this.sharedProperties.no();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.no()");
            break;
         case 3:
            var10000 = this.sharedProperties.enabled();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.enabled()");
            break;
         case 4:
            var10000 = this.sharedProperties.disabled();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.disabled()");
            break;
         case 5:
            var10000 = this.sharedProperties.available();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.available()");
            break;
         case 6:
            var10000 = this.sharedProperties.notAvailable();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.notAvailable()");
            break;
         case 7:
            var10000 = this.sharedProperties.active();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.active()");
            break;
         case 8:
            var10000 = this.sharedProperties.inactive();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.inactive()");
            break;
         case 9:
            var10000 = this.sharedProperties.ok();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.ok()");
            break;
         case 10:
            var10000 = this.sharedProperties.notOk();
            Intrinsics.checkNotNullExpressionValue(var10000, "sharedProperties.notOk()");
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }
}
