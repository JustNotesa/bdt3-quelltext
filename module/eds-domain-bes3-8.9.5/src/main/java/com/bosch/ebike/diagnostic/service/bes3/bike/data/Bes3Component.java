package com.bosch.ebike.diagnostic.service.bes3.bike.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \t2\u00020\u0001:\t\u0005\u0006\u0007\b\t\n\u000b\f\rB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "",
         "()V",
         "toString",
         "",
         "AntiLockBrakeSystem",
         "BatteryOne",
         "BatteryThree",
         "BatteryTwo",
         "Companion",
         "ConnectModule",
         "Display",
         "Motor",
         "RemoteControl",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$AntiLockBrakeSystem;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$BatteryOne;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$BatteryThree;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$BatteryTwo;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$ConnectModule;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$Display;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$Motor;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$RemoteControl;",
         "eds-domain-bes3"
   }
)
public abstract sealed class Bes3Component
   permits Bes3Component.AntiLockBrakeSystem,
   Bes3Component.BatteryOne,
   Bes3Component.BatteryThree,
   Bes3Component.BatteryTwo,
   Bes3Component.ConnectModule,
   Bes3Component.Display,
   Bes3Component.Motor,
   Bes3Component.RemoteControl {
   @NotNull
   public static final Bes3Component.Companion Companion = new Bes3Component.Companion(null);

   private Bes3Component() {
   }

   @NotNull
   @Override
   public String toString() {
      String simpleName = Reflection.getOrCreateKotlinClass(this.getClass()).getSimpleName();
      if (simpleName == null) {
         simpleName = super.toString();
      }

      return simpleName;
   }

   public Bes3Component(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$AntiLockBrakeSystem;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class AntiLockBrakeSystem extends Bes3Component {
      @NotNull
      public static final Bes3Component.AntiLockBrakeSystem INSTANCE = new Bes3Component.AntiLockBrakeSystem();

      private AntiLockBrakeSystem() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$BatteryOne;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class BatteryOne extends Bes3Component {
      @NotNull
      public static final Bes3Component.BatteryOne INSTANCE = new Bes3Component.BatteryOne();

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
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$BatteryThree;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class BatteryThree extends Bes3Component {
      @NotNull
      public static final Bes3Component.BatteryThree INSTANCE = new Bes3Component.BatteryThree();

      private BatteryThree() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$BatteryTwo;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class BatteryTwo extends Bes3Component {
      @NotNull
      public static final Bes3Component.BatteryTwo INSTANCE = new Bes3Component.BatteryTwo();

      private BatteryTwo() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$Companion;",
            "",
            "()V",
            "values",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "getValues",
            "()Ljava/util/List;",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final List<Bes3Component> getValues() {
         Bes3Component[] components = new Bes3Component[]{
            Bes3Component.RemoteControl.INSTANCE,
            Bes3Component.Display.INSTANCE,
            Bes3Component.Motor.INSTANCE,
            Bes3Component.BatteryOne.INSTANCE,
            Bes3Component.BatteryTwo.INSTANCE,
            Bes3Component.BatteryThree.INSTANCE,
            Bes3Component.AntiLockBrakeSystem.INSTANCE,
            Bes3Component.ConnectModule.INSTANCE
         };
         return CollectionsKt.listOf(components);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$ConnectModule;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class ConnectModule extends Bes3Component {
      @NotNull
      public static final Bes3Component.ConnectModule INSTANCE = new Bes3Component.ConnectModule();

      private ConnectModule() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$Display;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class Display extends Bes3Component {
      @NotNull
      public static final Bes3Component.Display INSTANCE = new Bes3Component.Display();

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
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$Motor;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class Motor extends Bes3Component {
      @NotNull
      public static final Bes3Component.Motor INSTANCE = new Bes3Component.Motor();

      private Motor() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$RemoteControl;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "()V",
            "eds-domain-bes3"
      }
   )
   public static final class RemoteControl extends Bes3Component {
      @NotNull
      public static final Bes3Component.RemoteControl INSTANCE = new Bes3Component.RemoteControl();

      private RemoteControl() {
         super(null);
      }
   }
}
