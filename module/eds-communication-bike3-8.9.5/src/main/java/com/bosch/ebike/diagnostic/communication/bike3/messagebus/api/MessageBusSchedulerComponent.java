package com.bosch.ebike.diagnostic.communication.bike3.messagebus.api;

import kotlin.Metadata;
import kotlinbruecke.KotlinBruecke;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001a\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0005J\u001d\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003H\u0000\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\r\u0010\u000eR\u001f\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u001f\u0010\u0004\u001a\u00020\u0003X\u0080\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\t\u0010\u0007j\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "",
         "base",
         "Lkotlin/UInt;",
         "mask",
         "(Ljava/lang/String;III)V",
         "getBase-pVg5ArA$eds_communication_bike3",
         "()I",
         "I",
         "getMask-pVg5ArA$eds_communication_bike3",
         "handles",
         "",
         "address",
         "handles-WZ4Q5Ns$eds_communication_bike3",
         "(I)Z",
         "ConnectModule",
         "RemoteControl",
         "AntiLockBrakeSystem",
         "HeadUnit",
         "DriveUnit",
         "BatteryOne",
         "BatteryTwo",
         "Mocked",
         "eds-communication-bike3"
   }
)
public enum MessageBusSchedulerComponent {
   ConnectModule(2560, 65024),
   RemoteControl(8192, 63488),
   AntiLockBrakeSystem(2048, 65024),
   HeadUnit(3072, 65024),
   DriveUnit(4096, 61440),
   BatteryOne(0, 65024),
   BatteryTwo(512, 65024),
   Mocked(65280, 65280);

   private final int base;
   private final int mask;
   private static final MessageBusSchedulerComponent[] $VALUES = $values();

   MessageBusSchedulerComponent(int base, int mask) {
      this.base = base;
      this.mask = mask;
   }

   public final int getBase$pVg5ArA$eds_communication_bike3() {
      return this.base;
   }

   public final int getMask$pVg5ArA$eds_communication_bike3() {
      return this.mask;
   }

   public final boolean handles$WZ4Q5Ns$eds_communication_bike3(int address) {
      return KotlinBruecke.UInt_constructor$impl(address & this.mask) == this.base;
   }

   private static final MessageBusSchedulerComponent[] $values() {
      return new MessageBusSchedulerComponent[]{ConnectModule, RemoteControl, AntiLockBrakeSystem, HeadUnit, DriveUnit, BatteryOne, BatteryTwo, Mocked};
   }
}
