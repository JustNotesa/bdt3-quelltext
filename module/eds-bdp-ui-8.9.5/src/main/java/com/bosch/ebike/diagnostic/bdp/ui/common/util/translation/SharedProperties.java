package com.bosch.ebike.diagnostic.bdp.ui.common.util.translation;

import com.bosch.ebike.bes3.messagebus.BleConnectionStateEnumType.BleConnectionStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.Battery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.ImageProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.scene.image.Image;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class SharedProperties {
   private static final Logger LOGGER = LoggerFactory.getLogger(SharedProperties.class);
   private final BdPropertiesFactory propertiesFactory;
   private SharedProperties.TxtProperties txtProps;
   private SharedProperties.ProductImages productImages;
   private SharedProperties.ActuatorTestImages actuatorTestImages;

   @Inject
   public SharedProperties(BdPropertiesFactory propertiesFactory) {
      this.propertiesFactory = propertiesFactory;
   }

   @Inject
   public void init() {
      this.txtProps = this.propertiesFactory.createTextProperties(SharedProperties.TxtProperties.class);
      this.productImages = this.propertiesFactory.createImageProperties(SharedProperties.ProductImages.class);
      this.actuatorTestImages = this.propertiesFactory.createImageProperties(SharedProperties.ActuatorTestImages.class);
   }

   public SharedProperties.ActuatorTestImages getActuatorTestImages() {
      return this.actuatorTestImages;
   }

   public SharedProperties.TxtProperties getTextProperty() {
      return this.txtProps;
   }

   public SharedProperties.ProductImages productImages() {
      return this.productImages;
   }

   public StringBinding typeToProperty(@Nullable TYPE_VARIANT typeVariant) {
      if (typeVariant == null) {
         return this.txtProps.unknown();
      }

      return switch (typeVariant.getType()) {
         case BATTERY -> this.txtProps.battery();
         case DRIVE_UNIT -> this.txtProps.driveUnit();
         case DISPLAY -> this.txtProps.display();
         case REMOTE_CONTROL -> this.txtProps.remoteControl();
         case ANTI_LOCK_BRAKE_SYSTEM -> this.txtProps.antiLockBrakeSystem();
         case CONNECT_MODULE -> this.txtProps.connectModule();
         case BOSCH_BLE_DEVICE -> this.bleTypeToProperty(typeVariant);
         case THIRD_PARTY_DEVICE -> this.thirdPartyTypeToProperty(typeVariant);
         case BES2_DISPLAY -> this.txtProps.display();
         case BES2_MOTOR -> this.txtProps.driveUnit();
         case BES2_BATTERY -> this.txtProps.battery();
         case BES2_ANTI_LOCK_BRAKE_SYSTEM -> this.txtProps.antiLockBrakeSystem();
      };
   }

   public StringBinding typeToProperty(@Nullable TYPE type) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE; with value 12
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ExitExprent.toJava(ExitExprent.java:85)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: aload 1
      // 001: astore 2
      // 002: aload 2
      // 003: ifnull 011
      // 006: getstatic com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$1.$SwitchMap$com$bosch$ebike$diagnostic$common$common$data$TypeVariant$TYPE [I
      // 009: aload 2
      // 00a: invokevirtual com/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE.ordinal ()I
      // 00d: iaload
      // 00e: goto 012
      // 011: bipush -1
      // 012: tableswitch 70 -1 12 78 70 90 102 114 126 138 150 162 191 203 215 227 239
      // 058: new java/lang/IncompatibleClassChangeError
      // 05b: dup
      // 05c: invokespecial java/lang/IncompatibleClassChangeError.<init> ()V
      // 05f: athrow
      // 060: aload 0
      // 061: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 064: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.unknown ()Ljavafx/beans/binding/StringBinding; 1
      // 069: goto 10a
      // 06c: aload 0
      // 06d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 070: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.battery ()Ljavafx/beans/binding/StringBinding; 1
      // 075: goto 10a
      // 078: aload 0
      // 079: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 07c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.driveUnit ()Ljavafx/beans/binding/StringBinding; 1
      // 081: goto 10a
      // 084: aload 0
      // 085: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 088: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.display ()Ljavafx/beans/binding/StringBinding; 1
      // 08d: goto 10a
      // 090: aload 0
      // 091: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 094: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.remoteControl ()Ljavafx/beans/binding/StringBinding; 1
      // 099: goto 10a
      // 09c: aload 0
      // 09d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 0a0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.antiLockBrakeSystem ()Ljavafx/beans/binding/StringBinding; 1
      // 0a5: goto 10a
      // 0a8: aload 0
      // 0a9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 0ac: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.connectModule ()Ljavafx/beans/binding/StringBinding; 1
      // 0b1: goto 10a
      // 0b4: getstatic com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.LOGGER Lorg/slf4j/Logger;
      // 0b7: ldc "Illegal argument for typeToProperty: BOSCH_BLE_DEVICE"
      // 0b9: new java/lang/Exception
      // 0bc: dup
      // 0bd: invokespecial java/lang/Exception.<init> ()V
      // 0c0: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // 0c5: aload 0
      // 0c6: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 0c9: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.unknown ()Ljavafx/beans/binding/StringBinding; 1
      // 0ce: goto 10a
      // 0d1: aload 0
      // 0d2: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 0d5: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.unknown ()Ljavafx/beans/binding/StringBinding; 1
      // 0da: goto 10a
      // 0dd: aload 0
      // 0de: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 0e1: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.display ()Ljavafx/beans/binding/StringBinding; 1
      // 0e6: goto 10a
      // 0e9: aload 0
      // 0ea: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 0ed: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.driveUnit ()Ljavafx/beans/binding/StringBinding; 1
      // 0f2: goto 10a
      // 0f5: aload 0
      // 0f6: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 0f9: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.battery ()Ljavafx/beans/binding/StringBinding; 1
      // 0fe: goto 10a
      // 101: aload 0
      // 102: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.txtProps Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties;
      // 105: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$TxtProperties.antiLockBrakeSystem ()Ljavafx/beans/binding/StringBinding; 1
      // 10a: areturn
   }

   public StringBinding componentToProperty(@Nullable Component component) {
      return switch (component) {
         case RemoteControl ignored -> this.txtProps.remoteControl();
         case Battery ignored -> this.txtProps.battery();
         case DriveUnit ignored -> this.txtProps.driveUnit();
         case HeadUnit ignored -> this.txtProps.display();
         case AntiLockBrakeSystem ignored -> this.txtProps.antiLockBrakeSystem();
         case ConnectModule ignored -> this.txtProps.connectModule();
         case null, default -> this.txtProps.unknown();
      };
   }

   private StringBinding bleTypeToProperty(@NotNull TYPE_VARIANT typeVariant) {
      return switch (typeVariant) {
         case BOSCH_BLE_DEVICE_BHU3200 -> this.txtProps.display();
         case BOSCH_BLE_DEVICE_BRC3300, BOSCH_BLE_DEVICE_BRC3310 -> this.txtProps.remoteControl();
         case BLE_E_SHIFT_DEVICE -> this.txtProps.eShift();
         default -> this.txtProps.unknown();
      };
   }

   private StringBinding thirdPartyTypeToProperty(TYPE_VARIANT typeVariant) {
      return switch (typeVariant) {
         case CAN_E_SHIFT_DEVICE -> this.txtProps.eShift();
         default -> this.txtProps.unknown();
      };
   }

   @NotNull
   public StringBinding productCodeToComponentPseudoName(String productCode) {
      StringBinding result = this.productCodeToComponentPseudoNameOrNull(productCode);
      return result == null ? Bindings.createStringBinding(() -> productCode) : result;
   }

   @Nullable
   public StringBinding productCodeToComponentPseudoNameOrNull(String productCode) {
      if (productCode.startsWith("BRC")) {
         return this.txtProps.remoteControl();
      } else if (productCode.startsWith("BDU")) {
         return this.txtProps.driveUnit();
      } else if (productCode.startsWith("BBP")) {
         return this.txtProps.battery();
      } else if (productCode.startsWith("BHU")) {
         return this.txtProps.display();
      } else if (productCode.startsWith("BAS")) {
         return this.txtProps.antiLockBrakeSystem();
      } else {
         return productCode.startsWith("BCM") ? this.txtProps.connectModule() : null;
      }
   }

   public Image typeVariantToIcon(@Nullable TYPE_VARIANT typeVariant) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT; with value 13
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.SwitchExprent.toJava(SwitchExprent.java:105)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:1054)
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:161)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:925)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:87)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 000: aload 1
      // 001: astore 3
      // 002: aload 3
      // 003: ifnull 011
      // 006: getstatic com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$1.$SwitchMap$com$bosch$ebike$diagnostic$common$common$data$TypeVariant$TYPE_VARIANT [I
      // 009: aload 3
      // 00a: invokevirtual com/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT.ordinal ()I
      // 00d: iaload
      // 00e: goto 012
      // 011: bipush -1
      // 012: tableswitch 398 -1 94 1462 398 958 934 946 982 994 406 418 430 442 454 466 478 490 502 514 526 538 550 562 574 586 598 610 610 622 634 646 658 670 682 694 706 718 730 742 754 766 778 790 802 814 826 838 850 862 874 886 898 898 898 910 910 922 970 1006 1018 1018 1030 1042 1054 1066 1066 1078 1090 1102 1114 1126 1138 1150 1162 1174 1186 1198 1210 1222 1234 1246 1258 1270 1282 1294 1306 1318 1330 1342 1354 1366 1378 1390 1402 1414 1426 1438 1450
      // 1a0: new java/lang/IncompatibleClassChangeError
      // 1a3: dup
      // 1a4: invokespecial java/lang/IncompatibleClassChangeError.<init> ()V
      // 1a7: athrow
      // 1a8: aload 0
      // 1a9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 1ac: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.remoteControlBRC3100 ()Ljava/lang/String; 1
      // 1b1: goto 5d1
      // 1b4: aload 0
      // 1b5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 1b8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.remoteControlBRC3800 ()Ljava/lang/String; 1
      // 1bd: goto 5d1
      // 1c0: aload 0
      // 1c1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 1c4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.remoteControlBRC3600 ()Ljava/lang/String; 1
      // 1c9: goto 5d1
      // 1cc: aload 0
      // 1cd: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 1d0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 1d5: goto 5d1
      // 1d8: aload 0
      // 1d9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 1dc: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitActiveLineBDU332X ()Ljava/lang/String; 1
      // 1e1: goto 5d1
      // 1e4: aload 0
      // 1e5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 1e8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitActiveLinePlusBDU334X ()Ljava/lang/String; 1
      // 1ed: goto 5d1
      // 1f0: aload 0
      // 1f1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 1f4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitPerformanceLineSxBDU314X ()Ljava/lang/String; 1
      // 1f9: goto 5d1
      // 1fc: aload 0
      // 1fd: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 200: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitPerformanceLineSprintBDU318X ()Ljava/lang/String; 1
      // 205: goto 5d1
      // 208: aload 0
      // 209: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 20c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitPerformanceLineBDU336X ()Ljava/lang/String; 1
      // 211: goto 5d1
      // 214: aload 0
      // 215: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 218: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitPerformanceLineSportBDU338X ()Ljava/lang/String; 1
      // 21d: goto 5d1
      // 220: aload 0
      // 221: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 224: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitCargoLineBDU374X ()Ljava/lang/String; 1
      // 229: goto 5d1
      // 22c: aload 0
      // 22d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 230: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitCargoLineBDU384X ()Ljava/lang/String; 1
      // 235: goto 5d1
      // 238: aload 0
      // 239: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 23c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitPerformanceLineCxBDU374X ()Ljava/lang/String; 1
      // 241: goto 5d1
      // 244: aload 0
      // 245: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 248: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitPerformanceLineCxBDU384X ()Ljava/lang/String; 1
      // 24d: goto 5d1
      // 250: aload 0
      // 251: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 254: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitPerformanceLineCxRaceBDU376X ()Ljava/lang/String; 1
      // 259: goto 5d1
      // 25c: aload 0
      // 25d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 260: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitPerformanceLineSpeedBDU388X ()Ljava/lang/String; 1
      // 265: goto 5d1
      // 268: aload 0
      // 269: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 26c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitSpeedBDU378X ()Ljava/lang/String; 1
      // 271: goto 5d1
      // 274: aload 0
      // 275: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 278: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.driveUnitNoLabel ()Ljava/lang/String; 1
      // 27d: goto 5d1
      // 280: aload 0
      // 281: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 284: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 289: goto 5d1
      // 28c: aload 0
      // 28d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 290: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.displayKiox300BHU3600 ()Ljava/lang/String; 1
      // 295: goto 5d1
      // 298: aload 0
      // 299: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 29c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.displayKiox500BHU3700 ()Ljava/lang/String; 1
      // 2a1: goto 5d1
      // 2a4: aload 0
      // 2a5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 2a8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.displayPurion400BHU3500 ()Ljava/lang/String; 1
      // 2ad: goto 5d1
      // 2b0: aload 0
      // 2b1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 2b4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 2b9: goto 5d1
      // 2bc: aload 0
      // 2bd: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 2c0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerPack400RackBBP334X ()Ljava/lang/String; 1
      // 2c5: goto 5d1
      // 2c8: aload 0
      // 2c9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 2cc: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerPack500RackBBP335X ()Ljava/lang/String; 1
      // 2d1: goto 5d1
      // 2d4: aload 0
      // 2d5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 2d8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 2dd: goto 5d1
      // 2e0: aload 0
      // 2e1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 2e4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerTube750BBP377X ()Ljava/lang/String; 1
      // 2e9: goto 5d1
      // 2ec: aload 0
      // 2ed: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 2f0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerTube625BBP376X ()Ljava/lang/String; 1
      // 2f5: goto 5d1
      // 2f8: aload 0
      // 2f9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 2fc: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerTube500BBP375X ()Ljava/lang/String; 1
      // 301: goto 5d1
      // 304: aload 0
      // 305: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 308: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerTube600BBP386X ()Ljava/lang/String; 1
      // 30d: goto 5d1
      // 310: aload 0
      // 311: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 314: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerTube800BBP388X ()Ljava/lang/String; 1
      // 319: goto 5d1
      // 31c: aload 0
      // 31d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 320: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 325: goto 5d1
      // 328: aload 0
      // 329: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 32c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerPack400FrameBBP354X ()Ljava/lang/String; 1
      // 331: goto 5d1
      // 334: aload 0
      // 335: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 338: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerPack500FrameBBP355X ()Ljava/lang/String; 1
      // 33d: goto 5d1
      // 340: aload 0
      // 341: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 344: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerPack600FrameBBP356X ()Ljava/lang/String; 1
      // 349: goto 5d1
      // 34c: aload 0
      // 34d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 350: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerPack725FrameBBP357X ()Ljava/lang/String; 1
      // 355: goto 5d1
      // 358: aload 0
      // 359: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 35c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerPack800FrameBBP358X ()Ljava/lang/String; 1
      // 361: goto 5d1
      // 364: aload 0
      // 365: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 368: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 36d: goto 5d1
      // 370: aload 0
      // 371: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 374: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryCompactTube400BBP324X ()Ljava/lang/String; 1
      // 379: goto 5d1
      // 37c: aload 0
      // 37d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 380: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.batteryPowerMore250BBP362X ()Ljava/lang/String; 1
      // 385: goto 5d1
      // 388: aload 0
      // 389: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 38c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 391: goto 5d1
      // 394: aload 0
      // 395: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 398: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.antiLockBrakeSystemBAS32XX ()Ljava/lang/String; 1
      // 39d: goto 5d1
      // 3a0: aload 0
      // 3a1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 3a4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.connectModule ()Ljava/lang/String; 1
      // 3a9: goto 5d1
      // 3ac: aload 0
      // 3ad: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 3b0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 3b5: goto 5d1
      // 3b8: aload 0
      // 3b9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 3bc: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.boschBleDeviceBRC3300 ()Ljava/lang/String; 1
      // 3c1: goto 5d1
      // 3c4: aload 0
      // 3c5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 3c8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.boschBleDeviceBRC3310 ()Ljava/lang/String; 1
      // 3cd: goto 5d1
      // 3d0: aload 0
      // 3d1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 3d4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.boschBleDeviceBHU3200 ()Ljava/lang/String; 1
      // 3d9: goto 5d1
      // 3dc: aload 0
      // 3dd: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 3e0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 3e5: goto 5d1
      // 3e8: aload 0
      // 3e9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 3ec: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.eShift ()Ljava/lang/String; 1
      // 3f1: goto 5d1
      // 3f4: aload 0
      // 3f5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 3f8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.eShift ()Ljava/lang/String; 1
      // 3fd: goto 5d1
      // 400: aload 0
      // 401: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 404: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 409: goto 5d1
      // 40c: aload 0
      // 40d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 410: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2DisplayBui21xPurion ()Ljava/lang/String; 1
      // 415: goto 5d1
      // 418: aload 0
      // 419: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 41c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2DisplayBui250Intuvia ()Ljava/lang/String; 1
      // 421: goto 5d1
      // 424: aload 0
      // 425: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 428: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2DisplayBui251Intuvia ()Ljava/lang/String; 1
      // 42d: goto 5d1
      // 430: aload 0
      // 431: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 434: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2DisplayBui255Intuvia ()Ljava/lang/String; 1
      // 439: goto 5d1
      // 43c: aload 0
      // 43d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 440: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2DisplayBui27xNyon ()Ljava/lang/String; 1
      // 445: goto 5d1
      // 448: aload 0
      // 449: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 44c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2DisplayBui330Kiox ()Ljava/lang/String; 1
      // 451: goto 5d1
      // 454: aload 0
      // 455: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 458: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2DisplayBui350Nyon ()Ljava/lang/String; 1
      // 45d: goto 5d1
      // 460: aload 0
      // 461: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 464: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2DisplayCui100Cobi ()Ljava/lang/String; 1
      // 469: goto 5d1
      // 46c: aload 0
      // 46d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 470: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 475: goto 5d1
      // 478: aload 0
      // 479: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 47c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 481: goto 5d1
      // 484: aload 0
      // 485: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 488: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineGen2 ()Ljava/lang/String; 1
      // 48d: goto 5d1
      // 490: aload 0
      // 491: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 494: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineGen2 ()Ljava/lang/String; 1
      // 499: goto 5d1
      // 49c: aload 0
      // 49d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 4a0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineGen2 ()Ljava/lang/String; 1
      // 4a5: goto 5d1
      // 4a8: aload 0
      // 4a9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 4ac: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineGen3 ()Ljava/lang/String; 1
      // 4b1: goto 5d1
      // 4b4: aload 0
      // 4b5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 4b8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineGen3 ()Ljava/lang/String; 1
      // 4bd: goto 5d1
      // 4c0: aload 0
      // 4c1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 4c4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineGen3 ()Ljava/lang/String; 1
      // 4c9: goto 5d1
      // 4cc: aload 0
      // 4cd: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 4d0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineCxGen2 ()Ljava/lang/String; 1
      // 4d5: goto 5d1
      // 4d8: aload 0
      // 4d9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 4dc: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineCxGen2 ()Ljava/lang/String; 1
      // 4e1: goto 5d1
      // 4e4: aload 0
      // 4e5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 4e8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineCxGen4 ()Ljava/lang/String; 1
      // 4ed: goto 5d1
      // 4f0: aload 0
      // 4f1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 4f4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineCxGen4 ()Ljava/lang/String; 1
      // 4f9: goto 5d1
      // 4fc: aload 0
      // 4fd: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 500: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorPerformanceLineGen4 ()Ljava/lang/String; 1
      // 505: goto 5d1
      // 508: aload 0
      // 509: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 50c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorActiveLineGen2 ()Ljava/lang/String; 1
      // 511: goto 5d1
      // 514: aload 0
      // 515: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 518: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorActiveLineGen2 ()Ljava/lang/String; 1
      // 51d: goto 5d1
      // 520: aload 0
      // 521: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 524: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorActiveLineGen2 ()Ljava/lang/String; 1
      // 529: goto 5d1
      // 52c: aload 0
      // 52d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 530: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorActiveLineGen3 ()Ljava/lang/String; 1
      // 535: goto 5d1
      // 538: aload 0
      // 539: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 53c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorActiveLineGen3 ()Ljava/lang/String; 1
      // 541: goto 5d1
      // 544: aload 0
      // 545: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 548: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorActiveLinePlusGen3 ()Ljava/lang/String; 1
      // 54d: goto 5d1
      // 550: aload 0
      // 551: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 554: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2MotorActiveLinePlusGen3 ()Ljava/lang/String; 1
      // 559: goto 5d1
      // 55c: aload 0
      // 55d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 560: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2BatteryRack400PerformanceLine ()Ljava/lang/String; 1
      // 565: goto 5d1
      // 568: aload 0
      // 569: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 56c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2BatteryFrame400PerformanceLine ()Ljava/lang/String; 1
      // 571: goto 5d1
      // 574: aload 0
      // 575: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 578: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2BatteryPowerTube500Horizontal ()Ljava/lang/String; 1
      // 57d: goto 5d1
      // 580: aload 0
      // 581: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 584: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2BatteryPowerTube500Vertical ()Ljava/lang/String; 1
      // 589: goto 5d1
      // 58c: aload 0
      // 58d: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 590: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2BatteryPowerTube600Horizontal ()Ljava/lang/String; 1
      // 595: goto 5d1
      // 598: aload 0
      // 599: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 59c: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2BatteryPowerTube600Vertical ()Ljava/lang/String; 1
      // 5a1: goto 5d1
      // 5a4: aload 0
      // 5a5: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 5a8: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 5ad: goto 5d1
      // 5b0: aload 0
      // 5b1: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 5b4: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.bes2Abs ()Ljava/lang/String; 1
      // 5b9: goto 5d1
      // 5bc: aload 0
      // 5bd: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 5c0: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.transparent ()Ljava/lang/String; 1
      // 5c5: goto 5d1
      // 5c8: aload 0
      // 5c9: getfield com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.productImages Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages;
      // 5cc: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties$ProductImages.unknownIcon ()Ljava/lang/String; 1
      // 5d1: astore 2
      // 5d2: new javafx/scene/image/Image
      // 5d5: dup
      // 5d6: aload 2
      // 5d7: aload 0
      // 5d8: invokedynamic get (Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;)Ljava/util/function/Supplier; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()Ljava/lang/Object;, com/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties.lambda$typeVariantToIcon$1 ()Ljava/lang/String;, ()Ljava/lang/String; ]
      // 5dd: invokestatic org/apache/commons/lang3/StringUtils.getIfEmpty (Ljava/lang/CharSequence;Ljava/util/function/Supplier;)Ljava/lang/CharSequence;
      // 5e0: checkcast java/lang/String
      // 5e3: invokespecial javafx/scene/image/Image.<init> (Ljava/lang/String;)V
      // 5e6: areturn
   }

   public StringBinding connectionStateToProperty(boolean isConnected) {
      return isConnected ? this.txtProps.connected() : this.txtProps.disconnected();
   }

   public EConnectedState getConnectedStateForBleConnectedState(BleConnectionStateEnum bleConnectionStateEnum) {
      return BleConnectionStateEnum.BLE_CONNECTED.equals(bleConnectionStateEnum) ? EConnectedState.APPLICATION : EConnectedState.DISCONNECTED;
   }

   public Image getBatteryUnknownImage() {
      return new Image(this.productImages.batteryUnknown());
   }

   @Bundle(tag = "image", prefix = "ActuatorTest")
   public interface ActuatorTestImages extends ImageProperties {
      String absWss120();

      String absWss320();

      String bbp35xxButtons120();

      String bbp35xxButtons320();

      String bbp35xxLed120();

      String bbp35xxLed320();

      String bbpButtons120();

      String bbpButtons320();

      String bbpLed120();

      String bbpLed320();

      String brc3100AmbientLight120();

      String brc3100AmbientLight320();

      String brc3100Buttons120();

      String brc3100Buttons320();

      String brc3100Led120();

      String brc3100Led320();

      String brc3300Buttons120();

      String brc3300Buttons320();

      String brcAmbientLight120();

      String brcAmbientLight320();

      String brc3800AmbientLight120();

      String brc3800AmbientLight320();

      String brc3800Buttons120();

      String brc3800Buttons320();

      String brc3800Lcd120();

      String brc3800Lcd320();

      String brcButtons120();

      String brcButtons320();

      String brcLed120();

      String brcLed320();

      String lightConnection120();

      String lightConnection320();

      String speedSensor120();

      String speedSensor320();
   }

   @Bundle(tag = "image", prefix = "ProductImage")
   public interface ProductImages extends ImageProperties {
      String smartSystem();

      String driveUnitActiveLineBDU332X();

      String driveUnitActiveLinePlusBDU334X();

      String driveUnitPerformanceLineSxBDU314X();

      String driveUnitPerformanceLineSprintBDU318X();

      String driveUnitPerformanceLineBDU336X();

      String driveUnitPerformanceLineSportBDU338X();

      String driveUnitPerformanceLineCxBDU374X();

      String driveUnitPerformanceLineCxBDU384X();

      String driveUnitCargoLineBDU374X();

      String driveUnitCargoLineBDU384X();

      String driveUnitPerformanceLineCxRaceBDU376X();

      String driveUnitPerformanceLineSpeedBDU388X();

      String driveUnitSpeedBDU378X();

      String driveUnitNoLabel();

      String batteryCompactTube400BBP324X();

      String batteryPowerMore250BBP362X();

      String batteryPowerTube750BBP377X();

      String batteryPowerTube625BBP376X();

      String batteryPowerTube500BBP375X();

      String batteryPowerTube600BBP386X();

      String batteryPowerTube800BBP388X();

      String batteryPowerPack400FrameBBP354X();

      String batteryPowerPack500FrameBBP355X();

      String batteryPowerPack600FrameBBP356X();

      String batteryPowerPack725FrameBBP357X();

      String batteryPowerPack800FrameBBP358X();

      String batteryPowerPack500RackBBP335X();

      String batteryPowerPack400RackBBP334X();

      String batteryUnknown();

      String remoteControlBRC3600();

      String remoteControlBRC3100();

      String remoteControlBRC3800();

      String boschBleDeviceBRC3300();

      String boschBleDeviceBRC3310();

      String displayKiox300BHU3600();

      String displayKiox500BHU3700();

      String displayPurion400BHU3500();

      String boschBleDeviceBHU3200();

      String eShift();

      String antiLockBrakeSystemBAS32XX();

      String connectModule();

      String capacityTesterBCT3990();

      String bes2BatteryRack400PerformanceLine();

      String bes2BatteryFrame400PerformanceLine();

      String bes2BatteryPowerTube500Horizontal();

      String bes2BatteryPowerTube500Vertical();

      String bes2BatteryPowerTube600Horizontal();

      String bes2BatteryPowerTube600Vertical();

      String bes2DisplayBui21xPurion();

      String bes2DisplayBui250Intuvia();

      String bes2DisplayBui251Intuvia();

      String bes2DisplayBui255Intuvia();

      String bes2DisplayBui27xNyon();

      String bes2DisplayBui330Kiox();

      String bes2DisplayBui350Nyon();

      String bes2DisplayCui100Cobi();

      String bes2MotorPerformanceLineGen2();

      String bes2MotorPerformanceLineGen3();

      String bes2MotorPerformanceLineGen4();

      String bes2MotorPerformanceLineCxGen2();

      String bes2MotorPerformanceLineCxGen4();

      String bes2MotorActiveLineGen2();

      String bes2MotorActiveLineGen3();

      String bes2MotorActiveLinePlusGen3();

      String bes2Abs();

      String unknownIcon();

      String transparent();
   }

   @Bundle(tag = "shared", prefix = "SharedProperties")
   public interface TxtProperties extends TextProperties {
      StringBinding bct();

      StringBinding bct3990();

      StringBinding battery();

      StringBinding batteryInfo();

      StringBinding code();

      StringBinding diagnostic();

      StringBinding display();

      StringBinding deleteAllEntries();

      StringBinding deleteNotPossible();

      StringBinding description();

      StringBinding details();

      StringBinding driveUnit();

      StringBinding remoteControl();

      StringBinding antiLockBrakeSystem();

      StringBinding connectModule();

      StringBinding eShift();

      StringBinding title();

      StringBinding unknown();

      StringBinding unknownName();

      StringBinding unknownErrorDescription();

      StringBinding connected();

      StringBinding disconnected();

      StringBinding deactivatedComponent();

      StringBinding manufacturerInformation();

      StringBinding componentInformation();

      StringBinding yes();

      StringBinding no();

      StringBinding cancel();

      StringBinding available();

      StringBinding nominalCapacity();

      StringBinding nominalValue();

      StringBinding notAvailable();

      StringBinding enabled();

      StringBinding disabled();

      StringBinding ok();

      StringBinding close();

      StringBinding notOk();

      StringBinding max();

      StringBinding kwh();

      StringBinding lockedByManufacturerTooltip();

      StringBinding userNotLoggedInTooltip();

      StringBinding supportModeModified();

      StringBinding ready();

      StringBinding notReady();

      StringBinding invalidInput();

      StringBinding reloadData();

      StringBinding savedData();

      StringBinding noData();

      StringBinding active();

      StringBinding inactive();

      StringBinding save();

      StringBinding updateSet();

      StringBinding components();

      StringBinding cancelProcess();

      StringBinding remaining();

      StringBinding finished();

      StringBinding information();

      StringBinding permissionNotGranted();

      StringBinding disconnectBike();

      StringBinding partNumber();

      StringBinding productCode();

      StringBinding serialNumber();

      StringBinding swVersion();

      StringBinding hwVersion();

      StringBinding blSwVersion();

      StringBinding dateOfManufacture();

      StringBinding occurrencePossibilityLabel();

      StringBinding lastOccurrenceLabel();

      StringBinding noMeasuresAvailable();

      StringBinding noContentPlaceholder();

      StringBinding suggestedSolutionsAndActions();

      StringBinding createNewServiceCase();

      StringBinding editServiceCase();
   }
}
