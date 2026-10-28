package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration;

import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum;
import com.bosch.ebike.diagnostic.common.common.language.Translated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/language/Translated;",
         "mbValue",
         "Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;",
         "(Ljava/lang/String;ILcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;)V",
         "getMbValue",
         "()Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;",
         "DEACTIVATED",
         "THIRD_PARTY",
         "LIGHT",
         "Companion",
         "domain-framework"
   }
)
public enum MultiPurposePortStatus implements Translated {
   DEACTIVATED(MultiPurposePortConfigurationEnum.UNUSED),
   THIRD_PARTY(MultiPurposePortConfigurationEnum.THIRD_PARTY),
   LIGHT(MultiPurposePortConfigurationEnum.LIGHT);

   @NotNull
   public static final MultiPurposePortStatus.Companion Companion = new MultiPurposePortStatus.Companion(null);
   @NotNull
   private final MultiPurposePortConfigurationEnum mbValue;
   private static final MultiPurposePortStatus[] $VALUES = $values();

   MultiPurposePortStatus(MultiPurposePortConfigurationEnum mbValue) {
      this.mbValue = mbValue;
   }

   @NotNull
   public final MultiPurposePortConfigurationEnum getMbValue() {
      return this.mbValue;
   }

   private static final MultiPurposePortStatus[] $values() {
      return new MultiPurposePortStatus[]{DEACTIVATED, THIRD_PARTY, LIGHT};
   }

   @JvmStatic
   @NotNull
   public static final MultiPurposePortStatus of(@Nullable MultiPurposePortConfigurationEnum it) {
      return Companion.of(it);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus$Companion;",
            "",
            "()V",
            "of",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumType$MultiPurposePortConfigurationEnum;",
            "domain-framework"
      }
   )
   public static final class Companion {
      // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum.values().length];
            var0[com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum.UNUSED.ordinal()] = 1;
            var0[com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum.THIRD_PARTY.ordinal()] = 2;
            var0[com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum.LIGHT.ordinal()] = 3;
            var0[com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum.UNRECOGNIZED.ordinal()] = 4;
            $EnumSwitchMapping$0 = var0;
         }
      }

      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final MultiPurposePortStatus of(@Nullable MultiPurposePortConfigurationEnum it) {
         return switch (it == null ? -1 : WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
            case -1, 4 -> MultiPurposePortStatus.DEACTIVATED;
            default -> throw new NoWhenBranchMatchedException();
            case 1 -> MultiPurposePortStatus.DEACTIVATED;
            case 2 -> MultiPurposePortStatus.THIRD_PARTY;
            case 3 -> MultiPurposePortStatus.LIGHT;
         };
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
