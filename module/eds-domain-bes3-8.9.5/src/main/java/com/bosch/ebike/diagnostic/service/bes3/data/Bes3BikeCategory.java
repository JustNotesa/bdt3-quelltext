package com.bosch.ebike.diagnostic.service.bes3.data;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0001\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory;",
         "",
         "(Ljava/lang/String;I)V",
         "toMessageBus",
         "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
         "BIKE_CATEGORY_NOT_CONFIGURED",
         "CITY",
         "TREKKING",
         "M_T_B_TOUR",
         "M_T_B_TRAIL",
         "ROAD",
         "GRAVEL",
         "KIDS",
         "CARGO",
         "FLEET",
         "OTHERS",
         "E_CARGO_LONG_TAIL",
         "UNRECOGNIZED",
         "Companion",
         "eds-domain-bes3"
   }
)
public enum Bes3BikeCategory {
   BIKE_CATEGORY_NOT_CONFIGURED,
   CITY,
   TREKKING,
   M_T_B_TOUR,
   M_T_B_TRAIL,
   ROAD,
   GRAVEL,
   KIDS,
   CARGO,
   FLEET,
   OTHERS,
   E_CARGO_LONG_TAIL,
   UNRECOGNIZED;

   @NotNull
   public static final Bes3BikeCategory.Companion Companion = new Bes3BikeCategory.Companion(null);
   private static final Bes3BikeCategory[] $VALUES = $values();

   @NotNull
   public final BikeCategoryEnum toMessageBus() {
      return switch (Bes3BikeCategory.WhenMappings.$EnumSwitchMapping$0[this.ordinal()]) {
         case 1 -> BikeCategoryEnum.BIKE_CATEGORY_NOT_CONFIGURED;
         case 2 -> BikeCategoryEnum.CITY;
         case 3 -> BikeCategoryEnum.TREKKING;
         case 4 -> BikeCategoryEnum.M_T_B_TOUR;
         case 5 -> BikeCategoryEnum.M_T_B_TRAIL;
         case 6 -> BikeCategoryEnum.ROAD;
         case 7 -> BikeCategoryEnum.GRAVEL;
         case 8 -> BikeCategoryEnum.KIDS;
         case 9 -> BikeCategoryEnum.CARGO;
         case 10 -> BikeCategoryEnum.FLEET;
         case 11 -> BikeCategoryEnum.OTHERS;
         case 12 -> BikeCategoryEnum.E_CARGO_LONG_TAIL;
         case 13 -> BikeCategoryEnum.UNRECOGNIZED;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private static final Bes3BikeCategory[] $values() {
      return new Bes3BikeCategory[]{
         BIKE_CATEGORY_NOT_CONFIGURED, CITY, TREKKING, M_T_B_TOUR, M_T_B_TRAIL, ROAD, GRAVEL, KIDS, CARGO, FLEET, OTHERS, E_CARGO_LONG_TAIL, UNRECOGNIZED
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings (Enum-Ebene, $EnumSwitchMapping$0 = Ordinal dieses Enums)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[Bes3BikeCategory.values().length];
         enumSwitchMapping[Bes3BikeCategory.BIKE_CATEGORY_NOT_CONFIGURED.ordinal()] = 1;
         enumSwitchMapping[Bes3BikeCategory.CITY.ordinal()] = 2;
         enumSwitchMapping[Bes3BikeCategory.TREKKING.ordinal()] = 3;
         enumSwitchMapping[Bes3BikeCategory.M_T_B_TOUR.ordinal()] = 4;
         enumSwitchMapping[Bes3BikeCategory.M_T_B_TRAIL.ordinal()] = 5;
         enumSwitchMapping[Bes3BikeCategory.ROAD.ordinal()] = 6;
         enumSwitchMapping[Bes3BikeCategory.GRAVEL.ordinal()] = 7;
         enumSwitchMapping[Bes3BikeCategory.KIDS.ordinal()] = 8;
         enumSwitchMapping[Bes3BikeCategory.CARGO.ordinal()] = 9;
         enumSwitchMapping[Bes3BikeCategory.FLEET.ordinal()] = 10;
         enumSwitchMapping[Bes3BikeCategory.OTHERS.ordinal()] = 11;
         enumSwitchMapping[Bes3BikeCategory.E_CARGO_LONG_TAIL.ordinal()] = 12;
         enumSwitchMapping[Bes3BikeCategory.UNRECOGNIZED.ordinal()] = 13;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory$Companion;",
            "",
            "()V",
            "ofMessageBus",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumType$BikeCategoryEnum;",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes3BikeCategory ofMessageBus(@NotNull BikeCategoryEnum it) {
         Intrinsics.checkNotNullParameter(it, "it");

         return switch (WhenMappings.$EnumSwitchMapping$0[it.ordinal()]) {
            case 1 -> Bes3BikeCategory.BIKE_CATEGORY_NOT_CONFIGURED;
            case 2 -> Bes3BikeCategory.CITY;
            case 3 -> Bes3BikeCategory.TREKKING;
            case 4 -> Bes3BikeCategory.M_T_B_TOUR;
            case 5 -> Bes3BikeCategory.M_T_B_TRAIL;
            case 6 -> Bes3BikeCategory.ROAD;
            case 7 -> Bes3BikeCategory.GRAVEL;
            case 8 -> Bes3BikeCategory.KIDS;
            case 9 -> Bes3BikeCategory.CARGO;
            case 10 -> Bes3BikeCategory.FLEET;
            case 11 -> Bes3BikeCategory.OTHERS;
            case 12 -> Bes3BikeCategory.E_CARGO_LONG_TAIL;
            case 13 -> Bes3BikeCategory.UNRECOGNIZED;
            default -> throw new NoWhenBranchMatchedException();
         };
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] enumSwitchMapping = new int[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.values().length];
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.BIKE_CATEGORY_NOT_CONFIGURED.ordinal()] = 1;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.CITY.ordinal()] = 2;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.TREKKING.ordinal()] = 3;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.M_T_B_TOUR.ordinal()] = 4;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.M_T_B_TRAIL.ordinal()] = 5;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.ROAD.ordinal()] = 6;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.GRAVEL.ordinal()] = 7;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.KIDS.ordinal()] = 8;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.CARGO.ordinal()] = 9;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.FLEET.ordinal()] = 10;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.OTHERS.ordinal()] = 11;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.E_CARGO_LONG_TAIL.ordinal()] = 12;
            enumSwitchMapping[com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum.UNRECOGNIZED.ordinal()] = 13;
            $EnumSwitchMapping$0 = enumSwitchMapping;
         }
      }
   }
}
