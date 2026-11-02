package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/UnitSystemConverter;",
         "",
         "()V",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/UnitEnumType$UnitEnum;",
         "eds-adapter-bes3"
   }
)
public final class UnitSystemConverter {
   @NotNull
   public static final UnitSystemConverter INSTANCE = new UnitSystemConverter();

   private UnitSystemConverter() {
   }

   @Nullable
   public final UnitSystem fromMessageBus(@NotNull UnitEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (UnitSystemConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> UnitSystem.METRIC;
         case 2 -> UnitSystem.IMPERIAL;
         case 3 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] unitSystemMapping = new int[com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum.values().length];
         unitSystemMapping[com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum.METRIC.ordinal()] = 1;
         unitSystemMapping[com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum.IMPERIAL.ordinal()] = 2;
         unitSystemMapping[com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum.UNRECOGNIZED.ordinal()] = 3;
         $EnumSwitchMapping$0 = unitSystemMapping;
      }
   }
}
