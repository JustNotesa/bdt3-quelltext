package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B=\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0004J\u0016\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d2\u0006\u0010\u001a\u001a\u00020\u001bR\u0014\u0010\f\u001a\u00020\rX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\nX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\nX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0006X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\bX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2CombiningBikeService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "dependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;)V",
         "getAbs",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "getBattery1",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "getBattery2",
         "getDisplay",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "getMotor",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "getFallbackTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "comp",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "getInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "eds-domain-bes2"
   }
)
public abstract class Bes2CombiningBikeService extends AbstractService {
   @NotNull
   private final Bes2DisplayInformationService display;
   @NotNull
   private final Bes2MotorInformationService motor;
   @NotNull
   private final Bes2BatteryInformationService battery1;
   @NotNull
   private final Bes2BatteryInformationService battery2;
   @NotNull
   private final Bes2AbsInformationService abs;

   // Kotlin prüft die Parameter vor dem super-Aufruf; Java erlaubt dort keine Anweisungen -> gleiche Reihenfolge in Hilfsmethode
   private static List $superArg(
      List dependencies, Bes2DisplayInformationService display, Bes2MotorInformationService motor,
      Bes2BatteryInformationService battery1, Bes2BatteryInformationService battery2, Bes2AbsInformationService abs
   ) {
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
      Intrinsics.checkNotNullParameter(display, "display");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(battery1, "battery1");
      Intrinsics.checkNotNullParameter(battery2, "battery2");
      Intrinsics.checkNotNullParameter(abs, "abs");
      return CollectionsKt.plus(dependencies, CollectionsKt.listOf(new Bes2ComponentInformationService[]{display, motor, battery1, battery2, abs}));
   }

   @Inject
   public Bes2CombiningBikeService(
      @NotNull List<? extends IService> dependencies,
      @NotNull Bes2DisplayInformationService display,
      @NotNull Bes2MotorInformationService motor,
      @NotNull Bes2BatteryInformationService battery1,
      @NotNull Bes2BatteryInformationService battery2,
      @NotNull Bes2AbsInformationService abs
   ) {
      super($superArg(dependencies, display, motor, battery1, battery2, abs));
      this.display = display;
      this.motor = motor;
      this.battery1 = battery1;
      this.battery2 = battery2;
      this.abs = abs;
   }

   @NotNull
   protected final Bes2DisplayInformationService getDisplay() {
      return this.display;
   }

   @NotNull
   protected final Bes2MotorInformationService getMotor() {
      return this.motor;
   }

   @NotNull
   protected final Bes2BatteryInformationService getBattery1() {
      return this.battery1;
   }

   @NotNull
   protected final Bes2BatteryInformationService getBattery2() {
      return this.battery2;
   }

   @NotNull
   protected final Bes2AbsInformationService getAbs() {
      return this.abs;
   }

   @NotNull
   public final Bes2ComponentInformationService<? extends Bes2ComponentAdapter> getInformationService(@NotNull Bes2Component comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      Bes2Component component = comp;
      Bes2ComponentInformationService informationService;
      if (Intrinsics.areEqual(component, Bes2Component.Display.INSTANCE)) {
         informationService = this.display;
      } else if (Intrinsics.areEqual(component, Bes2Component.Motor.INSTANCE)) {
         informationService = this.motor;
      } else if (Intrinsics.areEqual(component, Bes2Component.BatteryOne.INSTANCE)) {
         informationService = this.battery1;
      } else if (Intrinsics.areEqual(component, Bes2Component.BatteryTwo.INSTANCE)) {
         informationService = this.battery2;
      } else {
         if (!Intrinsics.areEqual(component, Bes2Component.ABS.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         informationService = this.abs;
      }

      return informationService;
   }

   @NotNull
   protected final TYPE_VARIANT getFallbackTypeVariant(@NotNull Bes2Component comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      Bes2Component component = comp;
      TYPE_VARIANT typeVariant;
      if (Intrinsics.areEqual(component, Bes2Component.Display.INSTANCE)) {
         typeVariant = TYPE_VARIANT.BES2_DISPLAY_UNKNOWN;
      } else if (Intrinsics.areEqual(component, Bes2Component.Motor.INSTANCE)) {
         typeVariant = TYPE_VARIANT.BES2_MOTOR_UNKNOWN;
      } else if (Intrinsics.areEqual(component, Bes2Component.BatteryOne.INSTANCE)) {
         typeVariant = TYPE_VARIANT.BES2_BATTERY_UNKNOWN;
      } else if (Intrinsics.areEqual(component, Bes2Component.BatteryTwo.INSTANCE)) {
         typeVariant = TYPE_VARIANT.BES2_BATTERY_UNKNOWN;
      } else {
         if (!Intrinsics.areEqual(component, Bes2Component.ABS.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         typeVariant = TYPE_VARIANT.BES2_ANTI_LOCK_BRAKE_SYSTEM_UNKNOWN;
      }

      return typeVariant;
   }
}
