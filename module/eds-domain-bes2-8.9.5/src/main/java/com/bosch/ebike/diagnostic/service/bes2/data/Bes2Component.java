package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0005\u0006\u0007\b\tB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u0082\u0001\u0005\n\u000b\f\r\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "",
         "()V",
         "toString",
         "",
         "ABS",
         "BatteryOne",
         "BatteryTwo",
         "Display",
         "Motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$ABS;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$BatteryOne;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$BatteryTwo;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$Display;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$Motor;",
         "eds-domain-bes2"
   }
)
public abstract sealed class Bes2Component
   permits Bes2Component.ABS,
   Bes2Component.BatteryOne,
   Bes2Component.BatteryTwo,
   Bes2Component.Display,
   Bes2Component.Motor {
   private Bes2Component() {
   }

   @NotNull
   @Override
   public String toString() {
      String simpleName = this.getClass().getSimpleName();
      Intrinsics.checkNotNullExpressionValue(simpleName, "this.javaClass.simpleName");
      return simpleName;
   }

   public Bes2Component(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$ABS;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
            "()V",
            "eds-domain-bes2"
      }
   )
   public static final class ABS extends Bes2Component {
      @NotNull
      public static final Bes2Component.ABS INSTANCE = new Bes2Component.ABS();

      private ABS() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$BatteryOne;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
            "()V",
            "eds-domain-bes2"
      }
   )
   public static final class BatteryOne extends Bes2Component {
      @NotNull
      public static final Bes2Component.BatteryOne INSTANCE = new Bes2Component.BatteryOne();

      private BatteryOne() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$BatteryTwo;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
            "()V",
            "eds-domain-bes2"
      }
   )
   public static final class BatteryTwo extends Bes2Component {
      @NotNull
      public static final Bes2Component.BatteryTwo INSTANCE = new Bes2Component.BatteryTwo();

      private BatteryTwo() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$Display;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
            "()V",
            "eds-domain-bes2"
      }
   )
   public static final class Display extends Bes2Component {
      @NotNull
      public static final Bes2Component.Display INSTANCE = new Bes2Component.Display();

      private Display() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component$Motor;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
            "()V",
            "eds-domain-bes2"
      }
   )
   public static final class Motor extends Bes2Component {
      @NotNull
      public static final Bes2Component.Motor INSTANCE = new Bes2Component.Motor();

      private Motor() {
         super(null);
      }
   }
}
