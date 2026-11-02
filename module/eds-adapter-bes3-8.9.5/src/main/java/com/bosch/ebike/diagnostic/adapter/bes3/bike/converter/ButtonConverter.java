package com.bosch.ebike.diagnostic.adapter.bes3.bike.converter;

import com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum;
import com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Button;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonKeyCode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\bJ\u0010\u0010\u0003\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\nJ\u001c\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u000bJ\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0007\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/converter/ButtonConverter;",
         "",
         "()V",
         "fromMessageBus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;",
         "value",
         "Lcom/bosch/ebike/bes3/messagebus/Button;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;",
         "Lcom/bosch/ebike/bes3/messagebus/ButtonDeviceEnumType$ButtonDeviceEnum;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonKeyCode;",
         "Lcom/bosch/ebike/bes3/messagebus/ButtonKeyCodeEnumType$ButtonKeyCodeEnum;",
         "",
         "toMessageBus",
         "eds-adapter-bes3"
   }
)
public final class ButtonConverter {
   @NotNull
   public static final ButtonConverter INSTANCE = new ButtonConverter();

   private ButtonConverter() {
   }

   @Nullable
   public final List<Button> fromMessageBus(@NotNull List<com.bosch.ebike.bes3.messagebus.Button> value) {
      Intrinsics.checkNotNullParameter(value, "value");
      Iterable $this$map$iv = value;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         com.bosch.ebike.bes3.messagebus.Button it = (com.bosch.ebike.bes3.messagebus.Button)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(this.fromMessageBus(it));
      }

      $this$map$iv = (Iterable & List)destination$iv$iv;
      $this$mapTo$iv$iv = $this$map$iv;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Button button = (Button)item$iv$iv;
         Collection filteredDestination = destination$iv$iv;
         if (button == null) {
            return null;
         }

         filteredDestination.add(button);
      }

      return (List<Button>)destination$iv$iv;
   }

   @Nullable
   public final Button fromMessageBus(@NotNull com.bosch.ebike.bes3.messagebus.Button value) {
      Intrinsics.checkNotNullParameter(value, "value");
      Button button;
      ButtonDeviceEnum deviceEnum = value.getDevice();
      Intrinsics.checkNotNullExpressionValue(deviceEnum, "value.device");
      ButtonDevice device = this.fromMessageBus(deviceEnum);
      if (device == null) {
         return null;
      }

      ButtonKeyCodeEnum keyCodeEnum = value.getKeyCode();
      Intrinsics.checkNotNullExpressionValue(keyCodeEnum, "value.keyCode");
      ButtonKeyCode keyCode = this.fromMessageBus(keyCodeEnum);
      if (keyCode == null) {
         return null;
      }

      button = new Button(device, keyCode);
      return button;
   }

   @Nullable
   public final ButtonDevice fromMessageBus(@NotNull ButtonDeviceEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (ButtonConverter.WhenMappings.$EnumSwitchMapping$0[value.ordinal()]) {
         case 1 -> ButtonDevice.REMOTE_CONTROL;
         case 2 -> ButtonDevice.BLUETOOTH1;
         case 3 -> ButtonDevice.BLUETOOTH2;
         case 4 -> ButtonDevice.BLUETOOTH3;
         case 5 -> ButtonDevice.BLUETOOTH4;
         case 6 -> ButtonDevice.BLUETOOTH5;
         case 7 -> ButtonDevice.BLUETOOTH6;
         case 8 -> ButtonDevice.BLUETOOTH7;
         case 9 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @Nullable
   public final ButtonKeyCode fromMessageBus(@NotNull ButtonKeyCodeEnum value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (ButtonConverter.WhenMappings.$EnumSwitchMapping$1[value.ordinal()]) {
         case 1 -> ButtonKeyCode.LEFT;
         case 2 -> ButtonKeyCode.RIGHT;
         case 3 -> ButtonKeyCode.PLUS;
         case 4 -> ButtonKeyCode.MINUS;
         case 5 -> ButtonKeyCode.ENTER;
         case 6 -> ButtonKeyCode.POWER;
         case 7 -> ButtonKeyCode.MODE;
         case 8 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final ButtonDeviceEnum toMessageBus(@NotNull ButtonDevice value) {
      Intrinsics.checkNotNullParameter(value, "value");

      return switch (ButtonConverter.WhenMappings.$EnumSwitchMapping$2[value.ordinal()]) {
         case 1 -> ButtonDeviceEnum.REMOTE_CONTROL;
         case 2 -> ButtonDeviceEnum.BLUETOOTH1;
         case 3 -> ButtonDeviceEnum.BLUETOOTH2;
         case 4 -> ButtonDeviceEnum.BLUETOOTH3;
         case 5 -> ButtonDeviceEnum.BLUETOOTH4;
         case 6 -> ButtonDeviceEnum.BLUETOOTH5;
         case 7 -> ButtonDeviceEnum.BLUETOOTH6;
         case 8 -> ButtonDeviceEnum.BLUETOOTH7;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;
      public static final int[] $EnumSwitchMapping$2;

      static {
         int[] deviceMapping = new int[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.values().length];
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.REMOTE_CONTROL.ordinal()] = 1;
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.BLUETOOTH1.ordinal()] = 2;
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.BLUETOOTH2.ordinal()] = 3;
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.BLUETOOTH3.ordinal()] = 4;
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.BLUETOOTH4.ordinal()] = 5;
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.BLUETOOTH5.ordinal()] = 6;
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.BLUETOOTH6.ordinal()] = 7;
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.BLUETOOTH7.ordinal()] = 8;
         deviceMapping[com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumType.ButtonDeviceEnum.UNRECOGNIZED.ordinal()] = 9;
         $EnumSwitchMapping$0 = deviceMapping;
         int[] keyCodeMapping = new int[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.values().length];
         keyCodeMapping[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.LEFT.ordinal()] = 1;
         keyCodeMapping[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.RIGHT.ordinal()] = 2;
         keyCodeMapping[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.PLUS.ordinal()] = 3;
         keyCodeMapping[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.MINUS.ordinal()] = 4;
         keyCodeMapping[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.ENTER.ordinal()] = 5;
         keyCodeMapping[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.POWER.ordinal()] = 6;
         keyCodeMapping[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.MODE.ordinal()] = 7;
         keyCodeMapping[com.bosch.ebike.bes3.messagebus.ButtonKeyCodeEnumType.ButtonKeyCodeEnum.UNRECOGNIZED.ordinal()] = 8;
         $EnumSwitchMapping$1 = keyCodeMapping;
         int[] buttonDeviceMapping = new int[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.values().length];
         buttonDeviceMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.REMOTE_CONTROL.ordinal()] = 1;
         buttonDeviceMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.BLUETOOTH1.ordinal()] = 2;
         buttonDeviceMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.BLUETOOTH2.ordinal()] = 3;
         buttonDeviceMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.BLUETOOTH3.ordinal()] = 4;
         buttonDeviceMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.BLUETOOTH4.ordinal()] = 5;
         buttonDeviceMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.BLUETOOTH5.ordinal()] = 6;
         buttonDeviceMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.BLUETOOTH6.ordinal()] = 7;
         buttonDeviceMapping[com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice.BLUETOOTH7.ordinal()] = 8;
         $EnumSwitchMapping$2 = buttonDeviceMapping;
      }
   }
}
