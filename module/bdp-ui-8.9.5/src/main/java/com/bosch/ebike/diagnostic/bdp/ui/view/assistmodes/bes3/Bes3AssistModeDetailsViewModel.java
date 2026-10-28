package com.bosch.ebike.diagnostic.bdp.ui.view.assistmodes.bes3;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSetBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ObcStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.System.Methods.GetObcStatus;
import com.bosch.ebike.diagnostic.base.ui.control.badge.BdBadgeProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonProperty;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButtonBase.ButtonType;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.dropdown.BdDropDownProperty;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistMode;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.DataPoints.AddingAssistModesLocked;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.Methods.IsTransferToBikePossible;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.Methods.SelectReleaseSet;
import com.bosch.ebike.diagnostic.bdp.domain.service.assistmode.AssistModeAddress.Methods.TransferToBike;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheck;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress.DataPoints.AvailableReleaseSets;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ReleaseSetAddress.Methods.UpdateAvailableReleaseSets;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.InjectTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.ModuleId;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.control.supportmodetable.SupportModeTableTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.biketransfer.bes3.Bes3BikeTransferViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.ActiveAssistModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.CustomizedAssistModeTileViewModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.DriveUnitAssistModeTextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tile.driveunitassistmodes.InstalledAssistModeTileViewModel;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.ObservableMap;
import kotlin.Pair;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Bes3AssistModeDetailsViewModel extends BdModuleViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes3AssistModeDetailsViewModel.class);
   private final BdDropDownProperty<IbdUpdateReleaseSetBes3> availableReleaseSetsDropDown = new BdDropDownProperty<>();
   private final InstalledAssistModeTileViewModel installedAssistModeTileViewModel;
   private final ActiveAssistModeTileViewModel activeAssistModeTileViewModel;
   private final CustomizedAssistModeTileViewModel customizedAssistModeTileViewModel;
   private final DriveUnitAssistModeTextProperties driveUnitAssistModeText;
   private final SupportModeTableTexts supportModeTableTexts;
   private final Bes3BikeTransferViewTexts bikeTransferViewTexts;
   private final BooleanProperty isAddingAssistModesLocked = new SimpleBooleanProperty();
   private final StringProperty txtAdditionalAssistModesHint = new SimpleStringProperty();
   private final BooleanProperty showBikeRemovableAssistModesTable = new SimpleBooleanProperty(false);
   private final BooleanProperty showInstallableAssistModesTable = new SimpleBooleanProperty(false);
   private final BdBadgeProperty installableAssistModesBadge = new BdBadgeProperty();
   private final ObservableList<AssistMode> installableAssistModesFromObc = FXCollections.observableArrayList();
   private ObservableList<AssistMode> bikeRemovableAssistModes = FXCollections.observableArrayList();
   private final BooleanProperty activateBtnTransferToBike = new SimpleBooleanProperty(false);
   private final List<Runnable> onLoadActions = new ArrayList<>();
   private final List<Runnable> onUnloadActions = new ArrayList<>();
   private boolean isViewModelLoaded = false;
   @InjectTexts
   private TxtProperties sharedTexts;
   @Inject
   private UserActionEventPublisher eventPublisher;
   @Inject
   private BdPopupProvider popupProvider;
   @Inject
   private Bes3AssistModeDetailsModel model;
   @Inject
   @Named("singleThreadedExecutor")
   private ExecutorService singleThreadedExecutor;
   @Inject
   private UiThreadDispatcher<List<IbdUpdateReleaseSetBes3>> dropDownItemUiUpdater;
   private BdPopupControl<Void> updatingReleaseSetsPopup;
   private BdPopupControl<Set<AssistMode>> assistModesSummaryPopup;
   protected UiParticipantMixin mixin;
   protected ObservableList<AssistMode> selectedAssistModeItemsInstall = FXCollections.observableArrayList();
   protected ObservableList<AssistMode> selectedAssistModeItemsRemove = FXCollections.observableArrayList();
   private final ObservableMap<String, AssistMode> allSelectedAssistModes = FXCollections.observableHashMap();
   private final BdButtonProperty transferToBikeButtonProperty = new BdButtonProperty();
   private final Consumer<ComponentUpdateCheck> componentUpdateCheckConsumer = update -> {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: invalid constant type: Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus; with value 1
      //   at org.jetbrains.java.decompiler.modules.decompiler.exps.ConstExprent.toJava(ConstExprent.java:364)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SwitchStatement.toJava(SwitchStatement.java:169)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.SequenceStatement.toJava(SequenceStatement.java:107)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:860)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.IfStatement.toJava(IfStatement.java:238)
      //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
      //   at org.jetbrains.java.decompiler.main.ClassWriter.methodLambdaToJava(ClassWriter.java:1017)
      //
      // Bytecode:
      // 00: aload 1
      // 01: ifnull 0b
      // 04: aload 1
      // 05: invokevirtual com/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheck.getStatus ()Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;
      // 08: ifnonnull 0c
      // 0b: return
      // 0c: aload 1
      // 0d: invokevirtual com/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheck.getStatus ()Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;
      // 10: astore 2
      // 11: new com/bosch/ebike/diagnostic/common/common/util/SubscribableProgress
      // 14: dup
      // 15: invokespecial com/bosch/ebike/diagnostic/common/common/util/SubscribableProgress.<init> ()V
      // 18: astore 3
      // 19: aload 2
      // 1a: astore 4
      // 1c: aload 4
      // 1e: ifnull 2d
      // 21: getstatic com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel$2.$SwitchMap$com$bosch$ebike$diagnostic$bdp$domain$service$releaseset$ComponentUpdateCheckStatus [I
      // 24: aload 4
      // 26: invokevirtual com/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus.ordinal ()I
      // 29: iaload
      // 2a: goto 2e
      // 2d: bipush -1
      // 2e: tableswitch 175 -1 9 175 175 58 58 58 58 88 88 88 88 123
      // 68: aload 0
      // 69: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.getUIExecutor ()Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;
      // 6c: aload 0
      // 6d: aload 3
      // 6e: invokedynamic run (Lcom/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel;Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.lambda$new$4 (Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;)V, ()V ]
      // 73: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor.execute (Ljava/lang/Runnable;)V 2
      // 78: aload 0
      // 79: getfield com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.dropDownItemUiUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
      // 7c: invokestatic java/util/List.of ()Ljava/util/List;
      // 7f: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
      // 82: pop
      // 83: goto dd
      // 86: aload 3
      // 87: bipush 1
      // 88: invokevirtual com/bosch/ebike/diagnostic/common/common/util/SubscribableProgress.setCompleted (Z)V
      // 8b: aload 0
      // 8c: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.getUIExecutor ()Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;
      // 8f: aload 0
      // 90: aload 3
      // 91: invokedynamic run (Lcom/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel;Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.lambda$new$5 (Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;)V, ()V ]
      // 96: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor.execute (Ljava/lang/Runnable;)V 2
      // 9b: aload 0
      // 9c: getfield com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.dropDownItemUiUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
      // 9f: invokestatic java/util/List.of ()Ljava/util/List;
      // a2: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
      // a5: pop
      // a6: goto dd
      // a9: aload 0
      // aa: getfield com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.mixin Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;
      // ad: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin.getBus ()Lcom/bosch/ebike/diagnostic/common/bus/Bus;
      // b0: getstatic com/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$FilteredAvailableReleaseSets.INSTANCE Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistModeAddress$DataPoints$FilteredAvailableReleaseSets;
      // b3: invokevirtual com/bosch/ebike/diagnostic/common/bus/Bus.read (Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)Ljava/lang/Object;
      // b6: checkcast java/util/List
      // b9: astore 4
      // bb: aload 0
      // bc: getfield com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.dropDownItemUiUpdater Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher;
      // bf: aload 4
      // c1: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/common/util/UiThreadDispatcher.callOnThread (Ljava/lang/Object;)Z
      // c4: pop
      // c5: aload 3
      // c6: bipush 1
      // c7: invokevirtual com/bosch/ebike/diagnostic/common/common/util/SubscribableProgress.setCompleted (Z)V
      // ca: aload 0
      // cb: invokevirtual com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.getUIExecutor ()Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor;
      // ce: aload 0
      // cf: aload 3
      // d0: invokedynamic run (Lcom/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel;Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;)Ljava/lang/Runnable; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ ()V, com/bosch/ebike/diagnostic/bdp/ui/view/assistmodes/bes3/Bes3AssistModeDetailsViewModel.lambda$new$6 (Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;)V, ()V ]
      // d5: invokeinterface com/bosch/ebike/diagnostic/bdp/ui/common/util/concurrent/UIExecutor.execute (Ljava/lang/Runnable;)V 2
      // da: goto dd
      // dd: return
   };
   private final BooleanProperty showHintNoAdditionalModiAvailable = new SimpleBooleanProperty(false);
   private final BdCalloutProperty warningCloudNotreachableProperty = new BdCalloutProperty();
   private final BdCalloutProperty warningMaxAssistModesExceededProperty = new BdCalloutProperty();
   private boolean isCloudreachable = false;

   public boolean isActivateBtnTransferToBike() {
      return this.activateBtnTransferToBike.get();
   }

   public BooleanProperty activateBtnTransferToBikeProperty() {
      return this.activateBtnTransferToBike;
   }

   @Inject
   public Bes3AssistModeDetailsViewModel(
      UiParticipantMixin mixin,
      UIExecutor uiExecutor,
      BdPropertiesFactory propertiesFactory,
      InstalledAssistModeTileViewModel installedAssistModeTileViewModel,
      ActiveAssistModeTileViewModel activeAssistModeTileViewModel,
      CustomizedAssistModeTileViewModel customizedAssistModeTileViewModel
   ) {
      super(mixin.getBus(), uiExecutor, ModuleId.ASSIST_MODE_DETAILS);
      this.mixin = mixin;
      this.installedAssistModeTileViewModel = installedAssistModeTileViewModel;
      this.activeAssistModeTileViewModel = activeAssistModeTileViewModel;
      this.customizedAssistModeTileViewModel = customizedAssistModeTileViewModel;
      this.driveUnitAssistModeText = propertiesFactory.createTextProperties(DriveUnitAssistModeTextProperties.class);
      this.supportModeTableTexts = propertiesFactory.createTextProperties(SupportModeTableTexts.class);
      this.bikeTransferViewTexts = propertiesFactory.createTextProperties(Bes3BikeTransferViewTexts.class);
      this.initWarningCloudNotreachableProperty();
      this.initWarningMaxAssistModesExceededProperty();
      this.configureTransferToBikeButton(this.transferToBikeButtonProperty);
   }

   void jumpToStartCenterIfFeasible(EConnectedState connected) {
      if (!EConnectedState.isConnected(connected)) {
         if (this.assistModesSummaryPopup != null) {
            this.assistModesSummaryPopup.close(Set.of());
         }

         this.eventPublisher.publishEvent(MenuItem.HOME);
      }
   }

   public BooleanProperty showBikeRemovableAssistModesTableProperty() {
      return this.showBikeRemovableAssistModesTable;
   }

   public BooleanProperty showInstallableAssistModesTableProperty() {
      return this.showInstallableAssistModesTable;
   }

   public void setBikeRemovableAssistModes(ObservableList<AssistMode> bikeRemovableAssistModes) {
      this.bikeRemovableAssistModes = bikeRemovableAssistModes;
   }

   public void setSelectedAssistModeItemsInstall(ObservableList<AssistMode> selectedAssistModeItemsInstall) {
      this.selectedAssistModeItemsInstall.forEach(oneAM -> this.allSelectedAssistModes.remove(oneAM.getId()));
      this.selectedAssistModeItemsInstall.clear();
      this.selectedAssistModeItemsInstall.setAll(selectedAssistModeItemsInstall);
      selectedAssistModeItemsInstall.forEach(oneAM -> this.allSelectedAssistModes.put(oneAM.getId(), oneAM));
      this.validateAssistmodesSelect();
   }

   public void setSelectedAssistModeItemsRemove(ObservableList<AssistMode> selectedAssistModeItemsRemove) {
      this.selectedAssistModeItemsRemove.forEach(oneAM -> this.allSelectedAssistModes.remove(oneAM.getId()));
      this.selectedAssistModeItemsRemove.clear();
      this.selectedAssistModeItemsRemove.addAll(selectedAssistModeItemsRemove);
      selectedAssistModeItemsRemove.forEach(oneAM -> this.allSelectedAssistModes.put(oneAM.getId(), oneAM));
      this.validateAssistmodesSelect();
   }

   private void validateAssistmodesSelect() {
      Either<ErrorResult, Boolean> result = this.mixin
         .getBus()
         .rpcSync(
            IsTransferToBikePossible.INSTANCE,
            new Pair<>(this.availableReleaseSetsDropDown.valueProperty().get(), new HashSet<>(this.allSelectedAssistModes.values()))
         );
      boolean isTransferImpossible = !Boolean.TRUE.equals(result.orElse(false));
      this.setWarningMaxAssistModesExceededVisible(isTransferImpossible && this.isCloudreachable && !this.allSelectedAssistModes.isEmpty());
      this.verifyIfActivateBtnTransferToBike();
   }

   private void setWarningMaxAssistModesExceededVisible(boolean visible) {
      this.warningMaxAssistModesExceededProperty.visibleProperty().set(visible);
      this.warningMaxAssistModesExceededProperty.managedProperty().set(visible);
      this.verifyIfActivateBtnTransferToBike();
   }

   public BdButtonProperty getTransferToBikeButtonProperty() {
      return this.transferToBikeButtonProperty;
   }

   protected void configureTransferToBikeButton(BdButtonProperty property) {
      property.labelTextProperty().bind(this.bikeTransferViewTexts.transferToBike());
      property.setIcon(BdIcon.BICYCLE_E_ARROWS_TOWARDS);
      property.setOnAction(
         event -> {
            this.assistModesSummaryPopup = this.popupProvider
               .getAssistModeTransferSummaryPopup(this.selectedAssistModeItemsInstall, this.selectedAssistModeItemsRemove, this::assistModeTransferConsumer);
            this.assistModesSummaryPopup.show();
         }
      );
      property.setType(ButtonType.PRIMARY);
      Runnable disableIfNoItems = () -> property.setDisable(!this.activateBtnTransferToBike.getValue());
      ListenerHandle.createReadableFor(this.activateBtnTransferToBike, disableIfNoItems).readAndSubscribe();
   }

   void assistModeTransferConsumer(Set<AssistMode> assistModes) {
      if (assistModes != null && !assistModes.isEmpty()) {
         Either<ErrorResult, SubscribableProgress> result = this.mixin
            .getBus()
            .rpcSync(TransferToBike.INSTANCE, new Pair<>(this.availableReleaseSetsDropDown.valueProperty().get(), assistModes));
         if (result.isLeft()) {
            LOGGER.error("Transfer of assist modes to bike failed. Reason {}", result.getLeft());
            this.load();
         } else {
            SubscribableProgress progress = result.getRight();
            progress.subscribeAndReadAborted(abortedReason -> {
               if (abortedReason != null) {
                  LOGGER.error("Transfer of assist modes to bike failed. Reason {}", abortedReason);
                  this.performConnectionTest();
                  this.mixin.getBus().rpcSync(UpdateAvailableReleaseSets.INSTANCE, Unit.INSTANCE);
               }
            });
         }
      }
   }

   @Override
   public void init() {
      super.init();
      ObservableList<IbdUpdateReleaseSetBes3> availableReleaseSetsList = FXCollections.observableArrayList();
      this.availableReleaseSetsDropDown.itemsProperty().set(availableReleaseSetsList);
      this.availableReleaseSetsDropDown.labelTextProperty().bind(this.sharedTexts.updateSet());
      this.dropDownItemUiUpdater.setCallback(newAvailableReleaseSets -> {
         availableReleaseSetsList.setAll(newAvailableReleaseSets);
         if (!newAvailableReleaseSets.isEmpty()) {
            this.availableReleaseSetsDropDown.valueProperty().set(newAvailableReleaseSets.get(0));
         }
      });
      this.availableReleaseSetsDropDown
         .itemTranslatorProperty()
         .set(releaseInfo -> Bindings.createStringBinding(() -> releaseInfo != null ? releaseInfo.getName() : ""));
      this.availableReleaseSetsDropDown
         .visibleProperty()
         .bind(Bindings.createBooleanBinding(() -> availableReleaseSetsList.size() > 1, availableReleaseSetsList));
      this.availableReleaseSetsDropDown.managedProperty().bind(this.availableReleaseSetsDropDown.visibleProperty());
      ListenerHandle.createReadableFor(this.availableReleaseSetsDropDown.valueProperty(), this::selectedReleaseSetChanged).subscribe();
      this.initInstallableAssistModesBadge();
   }

   private void initInstallableAssistModesBadge() {
      this.installableAssistModesBadge.infoTextProperty().bind(this.driveUnitAssistModeText.additionalAssistModesAvailable());
      ListenerHandle.createReadableFor(this.installableAssistModesFromObc, this::updateInstallableAssistModesBadgeCount).subscribe();
      ListenerHandle.createReadableFor(this.isAddingAssistModesLocked, this::updateInstallableAssistModesBadgeCount).subscribe();
   }

   private void updateInstallableAssistModesBadgeCount() {
      if (!this.isIsAddingAssistModesLocked()) {
         this.installableAssistModesBadge.setBadgeCounter(this.installableAssistModesFromObc.size());
      } else {
         this.installableAssistModesBadge.setBadgeCounter(0);
      }
   }

   private void showUpdatingReleaseSetsProgress(SubscribableProgress progress) {
      if (this.updatingReleaseSetsPopup != null) {
         this.updatingReleaseSetsPopup.close(null);
         this.updatingReleaseSetsPopup = null;
      }

      if (this.isViewModelLoaded) {
         var texts = new ProgressSpinnerTexts() {
            @Override
            public StringBinding header() {
               return Bes3AssistModeDetailsViewModel.this.driveUnitAssistModeText.loadingAssistModesTitle();
            }

            @Override
            public StringBinding progress() {
               return Bes3AssistModeDetailsViewModel.this.driveUnitAssistModeText.loadingAssistModesDescription();
            }
         };
         this.updatingReleaseSetsPopup = this.popupProvider.getLoadingSupportModesProgressSpinner(texts, progress);
         this.updatingReleaseSetsPopup.show();
      }
   }

   private void selectedReleaseSetChanged(IbdUpdateReleaseSetBes3 releaseInformation) {
      if (releaseInformation == null) {
         LOGGER.info("No release set selected");
         this.loadInstallableAssistModesFromObc(List.of());
         this.loadBikeRemovableAssistModes(List.of());
      } else {
         LOGGER.info("Selected release set: {}", releaseInformation.getName());
         this.mixin.getBus().rpcSync(SelectReleaseSet.INSTANCE, releaseInformation);
         Collection<AssistMode> installableAssistModes = this.model.getInstallableAssistModes(releaseInformation.getDuAssistModes());
         this.loadInstallableAssistModesFromObc(installableAssistModes);
         Collection<AssistMode> removableAssistModes = this.model.getRemovableAssistModes(releaseInformation.getDuAssistModes());
         this.loadBikeRemovableAssistModes(removableAssistModes);
      }
   }

   @Override
   public void load() {
      this.performConnectionTest();
      this.mixin.subscribeToDataPointAndReadFromUi(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this::jumpToStartCenterIfFeasible);
      this.readAllDatapoints();
      this.onLoadActions.forEach(Runnable::run);
      this.isViewModelLoaded = true;
      this.mixin.subscribeToDataPointAndRead(AvailableReleaseSets.INSTANCE, this.componentUpdateCheckConsumer);
      ComponentUpdateCheck lastReleaseSetUpdate = this.mixin.getBus().read(AvailableReleaseSets.INSTANCE);
      if (lastReleaseSetUpdate == null
         || lastReleaseSetUpdate.getStatus() == null
         || lastReleaseSetUpdate.getStatus() == ComponentUpdateCheckStatus.PENDING
         || lastReleaseSetUpdate.getStatus() == ComponentUpdateCheckStatus.UPDATE_CHECK_FAILED) {
         this.mixin.getBus().rpcSync(UpdateAvailableReleaseSets.INSTANCE, Unit.INSTANCE);
      }
   }

   @Override
   public void unload() {
      super.unload();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
      this.onUnloadActions.forEach(Runnable::run);
      this.isViewModelLoaded = false;
      if (this.updatingReleaseSetsPopup != null) {
         this.getUIExecutor().execute(() -> this.updatingReleaseSetsPopup.close(null));
      }
   }

   private void readAllDatapoints() {
      this.mixin.subscribeToDataPointAndReadFromUi(AddingAssistModesLocked.INSTANCE, this::setAddingAssistModesLocked);
   }

   public boolean isIsAddingAssistModesLocked() {
      return this.isAddingAssistModesLocked.get();
   }

   public BooleanProperty isAddingAssistModesLockedProperty() {
      return this.isAddingAssistModesLocked;
   }

   private void setAddingAssistModesLocked(Boolean isAddingAssistModesLockedInDataPoint) {
      boolean locked = !Boolean.FALSE.equals(isAddingAssistModesLockedInDataPoint);
      this.isAddingAssistModesLocked.set(locked);
      this.txtAdditionalAssistModesHint
         .bind(locked ? this.driveUnitAssistModeText.addingAssistModesLocked() : this.driveUnitAssistModeText.additionalSupportModiLabel());
      this.verifyShowInstallTableConditions();
      this.verifyIfActivateBtnTransferToBike();
   }

   public InstalledAssistModeTileViewModel getInstalledSupportModeTileViewModel() {
      return this.installedAssistModeTileViewModel;
   }

   public ActiveAssistModeTileViewModel getActiveSupportModeTileViewModel() {
      return this.activeAssistModeTileViewModel;
   }

   public CustomizedAssistModeTileViewModel getCustomizedSupportModeTileViewModel() {
      return this.customizedAssistModeTileViewModel;
   }

   public DriveUnitAssistModeTextProperties getProps() {
      return this.driveUnitAssistModeText;
   }

   public SupportModeTableTexts getSupportModeTableTexts() {
      return this.supportModeTableTexts;
   }

   public Bes3BikeTransferViewTexts getBikeTransferViewTexts() {
      return this.bikeTransferViewTexts;
   }

   public ObservableList<AssistMode> getBikeRemovableAssistModes() {
      return this.bikeRemovableAssistModes;
   }

   private void loadBikeRemovableAssistModes(Collection<AssistMode> bikeRemovableAssistModes) {
      this.bikeRemovableAssistModes.clear();
      if (bikeRemovableAssistModes != null) {
         this.bikeRemovableAssistModes.addAll(bikeRemovableAssistModes);
      }

      this.verifyShowRemovableTableConditions();
   }

   private void verifyShowRemovableTableConditions() {
      this.showBikeRemovableAssistModesTable.set(this.isCloudreachable && !this.isAddingAssistModesLocked.get() && !this.bikeRemovableAssistModes.isEmpty());
      if (Boolean.FALSE.equals(this.showBikeRemovableAssistModesTable.get())) {
         this.setWarningMaxAssistModesExceededVisible(false);
      }
   }

   public BooleanProperty showHintNoAdditionalModiAvailableProperty() {
      return this.showHintNoAdditionalModiAvailable;
   }

   private void loadInstallableAssistModesFromObc(Collection<AssistMode> installableAssistModes) {
      this.installableAssistModesFromObc.clear();
      if (installableAssistModes != null) {
         this.installableAssistModesFromObc.addAll(installableAssistModes);
      }

      this.verifyShowInstallTableConditions();
   }

   public ObservableList<AssistMode> getInstallableAssistModesFromObc() {
      return this.installableAssistModesFromObc;
   }

   public StringProperty getTxtAdditionalAssistModesHint() {
      return this.txtAdditionalAssistModesHint;
   }

   public BdCalloutProperty getWarningCloudNotreachableProperty() {
      return this.warningCloudNotreachableProperty;
   }

   public BdCalloutProperty getWarningMaxAssistModesExceededProperty() {
      return this.warningMaxAssistModesExceededProperty;
   }

   private void initWarningCloudNotreachableProperty() {
      this.warningCloudNotreachableProperty.visibleProperty().set(false);
      this.warningCloudNotreachableProperty.managedProperty().set(false);
      this.warningCloudNotreachableProperty.typeProperty().set(CalloutType.WARNING);
      this.warningCloudNotreachableProperty.labelTextProperty().bind(this.driveUnitAssistModeText.cloudNotReachable());
   }

   private void initWarningMaxAssistModesExceededProperty() {
      this.warningMaxAssistModesExceededProperty.visibleProperty().set(false);
      this.warningMaxAssistModesExceededProperty.managedProperty().set(false);
      this.warningMaxAssistModesExceededProperty.typeProperty().set(CalloutType.WARNING);
      this.warningMaxAssistModesExceededProperty.labelTextProperty().bind(this.driveUnitAssistModeText.maxInstallNumberOfAssistModesExceeded());
   }

   private void performConnectionTest() {
      this.mixin.getBus().rpcAsync(GetObcStatus.INSTANCE, Unit.INSTANCE, result -> this.getUIExecutor().execute(() -> {
         this.isCloudreachable = result.isRight() && ObcStatus.UP.equals(result.getRight());
         this.warningCloudNotreachableProperty.visibleProperty().set(!this.isCloudreachable);
         this.warningCloudNotreachableProperty.managedProperty().set(!this.isCloudreachable);
         this.verifyShowInstallTableConditions();
         this.verifyShowRemovableTableConditions();
         this.verifyIfActivateBtnTransferToBike();
      }));
   }

   private void verifyShowInstallTableConditions() {
      this.showInstallableAssistModesTable.set(this.isCloudreachable && !this.isAddingAssistModesLocked.get() && !this.installableAssistModesFromObc.isEmpty());
      this.showHintNoAdditionalModiAvailable.set(this.isCloudreachable && !this.showInstallableAssistModesTable.get());
   }

   private void verifyIfActivateBtnTransferToBike() {
      this.activateBtnTransferToBike
         .set(
            !this.isAddingAssistModesLocked.get()
               && this.isCloudreachable
               && !this.allSelectedAssistModes.isEmpty()
               && !this.warningMaxAssistModesExceededProperty.visibleProperty().get()
         );
   }

   public BdDropDownProperty<IbdUpdateReleaseSetBes3> availableReleaseSetsDropDownProperty() {
      return this.availableReleaseSetsDropDown;
   }

   public BdBadgeProperty getInstallableAssistModesBadge() {
      return this.installableAssistModesBadge;
   }
}
