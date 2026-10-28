package com.bosch.ebike.diagnostic.bdp.ui.popup.productionwsstestpopup;

import com.bosch.ebike.bes3.messagebus.TestResultEnumType.TestResultEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.EnumProperties;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableChangeListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdColor;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupImageProperty;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.simplepopup.BdSimplePopupViewModelBase;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTileProperty;
import com.bosch.ebike.diagnostic.bdp.ui.control.templatetiles.TestTilePropertyImageProvider;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.inject.Inject;
import java.text.MessageFormat;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableBooleanValue;
import javafx.beans.value.ObservableObjectValue;
import javafx.beans.value.ObservableStringValue;
import javafx.scene.paint.Paint;
import kotlin.Unit;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductionWssTestPopupViewModel extends BdSimplePopupViewModelBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionWssTestPopupViewModel.class);
   static final String PRODUCTION_WSS_TEST_POPUP = "productionWssTestPopup";
   private static final long TIMEOUT_FOR_START_SUBSCRIPTION = 500L;
   @Inject
   private TaskFactory taskFactory;
   @Inject
   private UiParticipantMixin uiParticipantMixin;
   @Inject
   private Settings settings;
   @InjectTexts
   private ProductionWssTestPopupTexts texts;
   @InjectTexts
   private ProductionWssTestPopupViewModel.TranslationTestResultEnum enumTexts;
   @Inject
   private TestTilePropertyImageProvider testTilePropertyImageProvider;
   @Inject
   private UIExecutor uiExecutor;
   private final SimpleObjectProperty<TestResultEnum> frontWheelResult = new SimpleObjectProperty<>(TestResultEnum.PENDING);
   private final SimpleObjectProperty<TestResultEnum> rearWheelResult = new SimpleObjectProperty<>(TestResultEnum.PENDING);
   private final SimpleBooleanProperty frontWheelAvailable = new SimpleBooleanProperty();
   private final SimpleBooleanProperty rearWheelAvailable = new SimpleBooleanProperty();
   private final SimpleBooleanProperty isFlashAllowedOnNegativ = new SimpleBooleanProperty();
   private final ObjectProperty<TestResultEnum> testsCompletedResult = new SimpleObjectProperty<>(TestResultEnum.PENDING);
   private final ObjectProperty<BdIcon> frontResultIcon = new SimpleObjectProperty<>();
   private final ObjectProperty<BdIcon> rearResultIcon = new SimpleObjectProperty<>();
   private final ObjectProperty<Paint> frontResultIconColor = new SimpleObjectProperty<>();
   private final ObjectProperty<Paint> rearResultIconColor = new SimpleObjectProperty<>();
   private final StringBinding frontResultText = Bindings.createStringBinding(
      () -> this.enumTexts.translate(this.frontWheelResult.get()).get(), this.frontWheelResult, this.isFlashAllowedOnNegativ
   );
   private final StringBinding rearResultText = Bindings.createStringBinding(
      () -> this.enumTexts.translate(this.rearWheelResult.get()).get(), this.rearWheelResult, this.isFlashAllowedOnNegativ
   );
   private final BooleanBinding isOneResultFailed = Bindings.createBooleanBinding(this::isOneResultFailed, this.frontWheelResult, this.rearWheelResult);
   private final StringBinding infoText = Bindings.createStringBinding(
      this::getInfoText, this.frontWheelResult, this.rearWheelResult, this.frontWheelAvailable, this.rearWheelAvailable, this.testsCompletedResult
   );
   private final StringBinding warningText = Bindings.createStringBinding(
      this::getWarningText, this.frontWheelResult, this.rearWheelResult, this.frontWheelAvailable, this.rearWheelAvailable
   );
   private ReadableChangeListenerHandle<TestResultEnum> frontWheelResultListener;
   private ReadableChangeListenerHandle<TestResultEnum> rearWheelResultListener;
   private ReadableChangeListenerHandle<Boolean> isFlashAllowedOnNegativListener;
   private ReadableChangeListenerHandle<Boolean> frontWheelAvailableListener;
   private ReadableChangeListenerHandle<Boolean> rearWheelAvailableListener;
   private ChangeListener<Boolean> focusButton;
   private Task<Void> startReadFront = null;
   private Task<Void> startReadRear = null;

   @Override
   protected void extend() {
      this.idProperty().set("productionWssTestPopup");
      BdButtonProperty btnRerunTest = this.addSecondaryButton(this.texts.btnRetry(), this::runTest, "btnRerunTest");
      this.addPrimaryButton(this.texts.btnCancelWithEsc(), () -> this.closeActionProperty().get().run(), "btnClose");
      btnRerunTest.visibleProperty().bind(this.isOneResultFailed);
      btnRerunTest.managedProperty().bind(btnRerunTest.visibleProperty());
      this.focusButton = (o, oc, nc) -> {
         if (Boolean.TRUE.equals(nc)) {
            this.taskFactory.create(() -> this.uiParticipantMixin.getUiExecutor().execute(() -> this.getButtons().get(0).requestFocus())).executeWithDelay(50L);
         } else {
            this.taskFactory.create(() -> this.uiParticipantMixin.getUiExecutor().execute(() -> this.getButtons().get(1).requestFocus())).executeWithDelay(50L);
         }
      };
      btnRerunTest.visibleProperty().addListener(this.focusButton);
      this.updatePropertiesTitleAndRerunBtn();
   }

   @Override
   public void load() {
      super.load();
      this.initListeners();
      this.frontWheelResultListener.readAndSubscribe();
      this.rearWheelResultListener.readAndSubscribe();
      this.isFlashAllowedOnNegativListener.subscribe();
      this.frontWheelAvailableListener.subscribe();
      this.rearWheelAvailableListener.subscribe();
      this.updatePropertiesTitleAndRerunBtn();
      this.runTest();
   }

   @Override
   public void unload() {
      super.unload();
      this.cancelStartReadTasks();
      this.uiParticipantMixin.getAllOpenSubscriptions().forEach(this.uiParticipantMixin::unsubscribeAll);
      this.frontWheelResultListener.unsubscribe();
      this.rearWheelResultListener.unsubscribe();
      this.isFlashAllowedOnNegativListener.unsubscribe();
      this.frontWheelAvailableListener.unsubscribe();
      this.rearWheelAvailableListener.unsubscribe();
   }

   private void initListeners() {
      this.frontWheelResultListener = ListenerHandle.createReadableFor(this.frontWheelResult, () -> {
         this.setWheelResultIcon(this.frontResultIcon, this.frontResultIconColor, this.frontWheelResult.get());
         this.updatePropertiesTitleAndRerunBtn();
      });
      this.rearWheelResultListener = ListenerHandle.createReadableFor(this.rearWheelResult, () -> {
         this.setWheelResultIcon(this.rearResultIcon, this.rearResultIconColor, this.rearWheelResult.get());
         this.updatePropertiesTitleAndRerunBtn();
      });
      this.isFlashAllowedOnNegativListener = ListenerHandle.createReadableFor(this.isFlashAllowedOnNegativ, () -> {
         this.setWheelResultIcon(this.frontResultIcon, this.frontResultIconColor, this.frontWheelResult.get());
         this.setWheelResultIcon(this.rearResultIcon, this.rearResultIconColor, this.rearWheelResult.get());
         this.updatePropertiesTitleAndRerunBtn();
      });
      this.frontWheelAvailableListener = ListenerHandle.createReadableFor(this.frontWheelAvailable, this::updatePropertiesTitleAndRerunBtn);
      this.rearWheelAvailableListener = ListenerHandle.createReadableFor(this.rearWheelAvailable, this::updatePropertiesTitleAndRerunBtn);
   }

   void runTest() {
      this.cancelStartReadTasks();
      this.uiParticipantMixin.getAllOpenSubscriptions().forEach(this.uiParticipantMixin::unsubscribeAll);
      this.setFrontWheelResult(TestResultEnum.PENDING);
      this.setRearWheelResult(TestResultEnum.PENDING);
      this.frontWheelAvailable.set(this.settings.get(Setting.AbsWssTestInProductionFront));
      this.rearWheelAvailable.set(this.settings.get(Setting.AbsWssTestInProductionRear));
      this.isFlashAllowedOnNegativ.set(this.settings.get(Setting.AbsWssTestInProductionAllowIfNegative));
      this.uiParticipantMixin
         .getBus()
         .rpcAsyncNative(AntiLockBrakeSystem.INSTANCE.getMethods().getResetWheelSpeedSensorAssemblyTestResult().getInBackgroundNativeAsync(), Unit.INSTANCE)
         .whenComplete((r, t) -> r.handle(e -> {
            EitherUtils.log(LOGGER, e);
            this.setFrontWheelResult(TestResultEnum.FAILED);
            this.setRearWheelResult(TestResultEnum.FAILED);
         }, u -> this.triggerFrontAndRear()));
   }

   private void setFrontWheelResult(TestResultEnum failed) {
      this.uiExecutor.execute(() -> this.frontWheelResult.set(failed));
   }

   private void setRearWheelResult(TestResultEnum failed) {
      this.uiExecutor.execute(() -> this.rearWheelResult.set(failed));
   }

   private void triggerFrontAndRear() {
      if (this.frontWheelAvailable.get()) {
         this.uiParticipantMixin
            .getBus()
            .rpcAsyncNative(AntiLockBrakeSystem.INSTANCE.getMethods().getTriggerFrontWheelSpeedSensorAssemblyTest().getInBackgroundNativeAsync(), Unit.INSTANCE)
            .whenComplete(
               (r, t) -> r.handle(
                  e -> {
                     EitherUtils.log(LOGGER, e);
                     this.setFrontWheelResult(TestResultEnum.FAILED);
                  },
                  u -> this.startReadFront = this.createStartSubscribeAndReadWithTimeout(
                     AntiLockBrakeSystem.INSTANCE.getDataPoints().getFrontWheelSpeedSensorAssemblyTest(), this.frontWheelResult
                  )
               )
            );
      }

      if (this.rearWheelAvailable.get()) {
         this.uiParticipantMixin
            .getBus()
            .rpcAsyncNative(AntiLockBrakeSystem.INSTANCE.getMethods().getTriggerRearWheelSpeedSensorAssemblyTest().getInBackgroundNativeAsync(), Unit.INSTANCE)
            .whenComplete(
               (r, t) -> r.handle(
                  e -> {
                     EitherUtils.log(LOGGER, e);
                     this.setRearWheelResult(TestResultEnum.FAILED);
                  },
                  u -> this.startReadRear = this.createStartSubscribeAndReadWithTimeout(
                     AntiLockBrakeSystem.INSTANCE.getDataPoints().getRearWheelSpeedSensorAssemblyTest(), this.rearWheelResult
                  )
               )
            );
      }
   }

   private void cancelStartReadTasks() {
      if (this.startReadFront != null && !this.startReadFront.isDone() && !this.startReadFront.isCancelled()) {
         this.startReadFront.cancel();
      }

      if (this.startReadRear != null && !this.startReadRear.isDone() && !this.startReadRear.isCancelled()) {
         this.startReadRear.cancel();
      }
   }

   private Task<Void> createStartSubscribeAndReadWithTimeout(BikeDataPoint<TestResultEnum> dp, SimpleObjectProperty<TestResultEnum> propertyToSet) {
      return this.taskFactory.create(() -> {}).onSuccessUI(unused -> {
         this.uiParticipantMixin.getBus().rpcSync(dp.getForceUpdate(), true);
         this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(dp, propertyToSet::set);
      }).executeWithDelay(500L);
   }

   private void setWheelResultIcon(ObjectProperty<BdIcon> wheelResultIcon, ObjectProperty<Paint> wheelResultIconColor, TestResultEnum testResult) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum; with value 5
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1351)
      //
      // Bytecode:
      // 00: aload 3
      // 01: astore 4
      // 03: aload 4
      // 05: ifnull 14
      // 08: getstatic com/bosch/ebike/diagnostic/bdp/ui/popup/productionwsstestpopup/ProductionWssTestPopupViewModel$1.$SwitchMap$com$bosch$ebike$bes3$messagebus$TestResultEnumType$TestResultEnum [I
      // 0b: aload 4
      // 0d: invokevirtual com/bosch/ebike/bes3/messagebus/TestResultEnumType$TestResultEnum.ordinal ()I
      // 10: iaload
      // 11: goto 15
      // 14: bipush -1
      // 15: tableswitch 120 -1 5 103 120 43 43 43 83 103
      // 40: aload 0
      // 41: getfield com/bosch/ebike/diagnostic/bdp/ui/popup/productionwsstestpopup/ProductionWssTestPopupViewModel.isFlashAllowedOnNegativ Ljavafx/beans/property/SimpleBooleanProperty;
      // 44: invokevirtual javafx/beans/property/SimpleBooleanProperty.get ()Z
      // 47: ifeq 54
      // 4a: aload 1
      // 4b: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_WARNING_FILLED Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
      // 4e: invokevirtual javafx/beans/property/ObjectProperty.set (Ljava/lang/Object;)V
      // 51: goto 8d
      // 54: aload 1
      // 55: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_ERROR_FILLED Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
      // 58: invokevirtual javafx/beans/property/ObjectProperty.set (Ljava/lang/Object;)V
      // 5b: aload 2
      // 5c: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.ERROR Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 5f: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 62: invokevirtual javafx/beans/property/ObjectProperty.set (Ljava/lang/Object;)V
      // 65: goto 8d
      // 68: aload 1
      // 69: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.ALERT_SUCCESS_FILLED Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
      // 6c: invokevirtual javafx/beans/property/ObjectProperty.set (Ljava/lang/Object;)V
      // 6f: aload 2
      // 70: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.OK Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 73: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 76: invokevirtual javafx/beans/property/ObjectProperty.set (Ljava/lang/Object;)V
      // 79: goto 8d
      // 7c: aload 1
      // 7d: getstatic com/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon.QUESTION_FRAME Lcom/bosch/ebike/diagnostic/base/ui/control/icon/BdIcon;
      // 80: invokevirtual javafx/beans/property/ObjectProperty.set (Ljava/lang/Object;)V
      // 83: aload 2
      // 84: getstatic com/bosch/ebike/diagnostic/base/ui/style/BdColor.BLACK Lcom/bosch/ebike/diagnostic/base/ui/style/BdColor;
      // 87: invokevirtual com/bosch/ebike/diagnostic/base/ui/style/BdColor.get ()Ljavafx/scene/paint/Paint;
      // 8a: invokevirtual javafx/beans/property/ObjectProperty.set (Ljava/lang/Object;)V
      // 8d: return
   }

   ObservableStringValue frontWheelText() {
      return this.texts.textFrontWheel();
   }

   ObservableStringValue rearWheelText() {
      return this.texts.textRearWheel();
   }

   ObservableStringValue frontResultText() {
      return this.frontResultText;
   }

   ObservableStringValue rearResultText() {
      return this.rearResultText;
   }

   ObservableStringValue infoText() {
      return this.infoText;
   }

   ObservableStringValue warningText() {
      return this.warningText;
   }

   ObservableObjectValue<BdIcon> frontWheelResultIcon() {
      return this.frontResultIcon;
   }

   ObservableObjectValue<BdIcon> rearWheelResultIcon() {
      return this.rearResultIcon;
   }

   ObjectProperty<Paint> frontWheelResultIconColor() {
      return this.frontResultIconColor;
   }

   ObjectProperty<Paint> rearWheelResultIconColor() {
      return this.rearResultIconColor;
   }

   ObservableBooleanValue frontWheelAvailable() {
      return this.frontWheelAvailable;
   }

   ObservableBooleanValue rearWheelAvailable() {
      return this.rearWheelAvailable;
   }

   ObservableObjectValue<TestResultEnum> testsCompletedResult() {
      return this.testsCompletedResult;
   }

   long getAutocloseTimeout(TestResultEnum testResult) {
      if (TestResultEnum.PASSED == testResult) {
         return this.settings.get(Setting.AbsWssTestInProductionAutoClosePopupOnSuccessAfterMs);
      } else {
         return TestResultEnum.PENDING != testResult && this.settings.get(Setting.AbsWssTestInProductionAllowIfNegative)
            ? this.settings.get(Setting.AbsWssTestInProductionAutoClosePopupOnFailedAfterMs)
            : -1L;
      }
   }

   boolean isOveralResultSuccess() {
      return this.frontWheelAvailable.get() && TestResultEnum.PASSED != this.frontWheelResult.get()
         ? false
         : !this.rearWheelAvailable.get() || TestResultEnum.PASSED == this.rearWheelResult.get();
   }

   private boolean isOneResultFailed() {
      return this.frontWheelAvailable.get() && TestResultEnum.PENDING != this.frontWheelResult.get() && TestResultEnum.PASSED != this.frontWheelResult.get()
         ? true
         : this.rearWheelAvailable.get() && TestResultEnum.PENDING != this.rearWheelResult.get() && TestResultEnum.PASSED != this.rearWheelResult.get();
   }

   private boolean isOneResultPending() {
      return this.frontWheelAvailable.get() && TestResultEnum.PENDING == this.frontWheelResult.get()
         ? true
         : this.rearWheelAvailable.get() && TestResultEnum.PENDING == this.rearWheelResult.get();
   }

   private void updatePropertiesTitleAndRerunBtn() {
      if (this.isOveralResultSuccess()) {
         this.getImages().clear();
         this.getIcons().setAll(BdIcon.ALERT_SUCCESS_FILLED);
         this.iconColorProperty().set(BdColor.OK);
         this.titleTextProperty().bind(this.texts.titleSuccess());
      } else if (!this.isOneResultFailed()) {
         this.getIcons().clear();
         this.getImages()
            .setAll(
               new BdSimplePopupImageProperty(
                  this.testTilePropertyImageProvider
                     .getActuatorTestImage(TestTileProperty.TestTypeVariant.ABS_WSS, TYPE_VARIANT.ANTI_LOCK_BRAKE_SYSTEM_BAS32XX, false)
               )
            );
         this.titleTextProperty().bind(this.texts.titlePending());
      } else {
         this.getImages().clear();
         if (this.isFlashAllowedOnNegativ.get()) {
            this.getIcons().setAll(BdIcon.ALERT_WARNING_FILLED);
         } else {
            this.getIcons().setAll(BdIcon.ALERT_ERROR_FILLED);
            this.iconColorProperty().set(BdColor.ERROR);
         }

         this.titleTextProperty().bind(this.texts.titlePending());
      }

      if (this.isOneResultPending()) {
         this.testsCompletedResult.set(TestResultEnum.PENDING);
      } else if (this.isOveralResultSuccess()) {
         this.testsCompletedResult.set(TestResultEnum.PASSED);
      } else {
         this.testsCompletedResult.set(TestResultEnum.FAILED);
      }
   }

   private String getInfoText() {
      TestResultEnum testResult = this.testsCompletedResult.get();
      long autocloseTimeout = this.getAutocloseTimeout(testResult);
      if (autocloseTimeout >= 0L) {
         return MessageFormat.format(this.texts.infoAutoclose().get(), autocloseTimeout / 1000L);
      } else if (this.frontWheelAvailable.get()
         && this.rearWheelAvailable.get()
         && TestResultEnum.PENDING == this.frontWheelResult.get()
         && TestResultEnum.PENDING == this.rearWheelResult.get()) {
         return this.texts.infoRotateBoth().get();
      } else if (this.frontWheelAvailable.get() && TestResultEnum.PENDING == this.frontWheelResult.get()) {
         return this.texts.infoRotateFrontOnly().get();
      } else {
         return this.rearWheelAvailable.get() && TestResultEnum.PENDING == this.rearWheelResult.get() ? this.texts.infoRotateRearOnly().get() : "";
      }
   }

   private String getWarningText() {
      if (this.isOneResultFailed.get()) {
         String frontText = this.testResultWarningText(this.frontWheelAvailable.get(), this.frontWheelResult.get(), true);
         String rearText = this.testResultWarningText(this.rearWheelAvailable.get(), this.rearWheelResult.get(), false);
         return Stream.of(frontText, rearText).filter(StringUtils::isNotEmpty).collect(Collectors.joining("\n"));
      } else {
         return "";
      }
   }

   private String testResultWarningText(boolean available, TestResultEnum result, boolean isFront) {
      List<TestResultEnum> checkMounting = List.of(TestResultEnum.FAILED, TestResultEnum.UNRECOGNIZED);
      List<TestResultEnum> rerunTest = List.of(TestResultEnum.INCOMPLETE);
      if (available) {
         if (checkMounting.contains(result)) {
            if (isFront) {
               return this.texts.attentionCheckAbsMountingPlateFront().get();
            }

            return this.texts.attentionCheckAbsMountingPlateRear().get();
         }

         if (rerunTest.contains(result)) {
            if (isFront) {
               return this.texts.attentionIncompleteRerunTestFront().get();
            }

            return this.texts.attentionIncompleteRerunTestRear().get();
         }
      }

      return "";
   }

   @Bundle(tag = "enum", prefix = "Production")
   interface TranslationTestResultEnum extends EnumProperties<TestResultEnum> {
   }
}
