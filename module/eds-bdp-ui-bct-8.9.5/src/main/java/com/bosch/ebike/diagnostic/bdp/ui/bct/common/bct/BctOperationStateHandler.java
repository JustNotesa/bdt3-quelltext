package com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.PopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEvent;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionEventPublisher;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.UserActionListener;
import com.bosch.ebike.diagnostic.bdp.ui.common.event.type.MenuItem;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.communication.CommunicationPopup.BctProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.EnumSet;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\b\u0010#\u001a\u00020$H\u0014J\u001a\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00162\b\b\u0002\u0010'\u001a\u00020(H\u0002J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*H\u0002J\u0010\u0010,\u001a\u00020$2\u0006\u0010-\u001a\u00020\u0014H\u0002J\u0018\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0018H\u0002J\u0012\u00101\u001a\u00020$2\b\u00102\u001a\u0004\u0018\u000103H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctOperationStateHandler;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/event/UserActionListener;",
         "uiParticipantMixin",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;",
         "popupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/PopupProvider;",
         "bctPopupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctPopupProvider;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "eventPublisher",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/event/UserActionEventPublisher;",
         "bctDomainElementSelectionHolder",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctDomainElementSelectionHolder;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/UiParticipantMixin;Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/PopupProvider;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctPopupProvider;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/event/UserActionEventPublisher;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctDomainElementSelectionHolder;)V",
         "bctProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/communication/CommunicationPopup$BctProperties;",
         "bctProtocolError",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctProtocolError;",
         "lastClickedMenuItem",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/event/type/MenuItem;",
         "operationStatus",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
         "popupBctAction",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "Ljava/lang/Void;",
         "popupBctBatteryIssue",
         "popupBctDisconnectTimeout",
         "popupBctEolMode",
         "popupBctMemoryFault",
         "popupBctNotResponsive",
         "popupBctWatchdogReset",
         "popupCommunication",
         "doInit",
         "",
         "doNecessaryNavigationJumps",
         "jumpToItem",
         "bctDomainElement",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "getStatusInfoFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "onBctProtocolErrorChanged",
         "newError",
         "onOperationStatusChanged",
         "oldStatus",
         "newStatus",
         "onUserAction",
         "event",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/event/UserActionEvent;",
         "Companion",
         "eds-bdp-ui-bct"
   }
)
public final class BctOperationStateHandler extends AbstractUiService implements UserActionListener {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError.values().length];
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError.BCT_MEMORY_FAULT.ordinal()] = 1;
         enumSwitchMapping[com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError.BCT_WATCHDOG_RESET.ordinal()] = 2;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }

   @NotNull
   public static final BctOperationStateHandler.Companion Companion = new BctOperationStateHandler.Companion(null);
   @NotNull
   private final UiParticipantMixin uiParticipantMixin;
   @NotNull
   private final PopupProvider popupProvider;
   @NotNull
   private final BctPopupProvider bctPopupProvider;
   @NotNull
   private final UserActionEventPublisher eventPublisher;
   @NotNull
   private final BctDomainElementSelectionHolder bctDomainElementSelectionHolder;
   @Nullable
   private BdPopupControl<Void> popupCommunication;
   @Nullable
   private BdPopupControl<Void> popupBctAction;
   @Nullable
   private BdPopupControl<Void> popupBctDisconnectTimeout;
   @Nullable
   private BdPopupControl<Void> popupBctBatteryIssue;
   @Nullable
   private BdPopupControl<Void> popupBctNotResponsive;
   @Nullable
   private BdPopupControl<Void> popupBctMemoryFault;
   @Nullable
   private BdPopupControl<Void> popupBctWatchdogReset;
   @Nullable
   private BdPopupControl<Void> popupBctEolMode;
   @NotNull
   private ObjectProperty<BctProtocolError> bctProtocolError;
   @NotNull
   private MenuItem lastClickedMenuItem;
   @NotNull
   private final ObjectProperty<BctOperationStatus> operationStatus;
   @NotNull
   private final BctProperties bctProperties;
   @JvmField
   @NotNull
   public static final Logger LOGGER;
   private static final EnumSet<BctOperationStatus> NAVIGATE_TO_CAPACITY_TEST_STATES = EnumSet.of(
      BctOperationStatus.MEASUREMENT_RUNNING, BctOperationStatus.MEASUREMENT_FINISHED, BctOperationStatus.MEASUREMENT_ERROR
   );
   private static final EnumSet<BctOperationStatus> NAVIGATE_TO_WINTER_STORAGE_STATES = EnumSet.of(
      BctOperationStatus.DISCHARGE_RUNNING, BctOperationStatus.DISCHARGE_FINISHED, BctOperationStatus.DISCHARGE_ERROR
   );
   private static final EnumSet<BctOperationStatus> BCT_ACTION_RUNNING_STATES = EnumSet.of(
      BctOperationStatus.MEASUREMENT_RUNNING, BctOperationStatus.DISCHARGE_RUNNING
   );
   private static final EnumSet<BctOperationStatus> BCT_ACTION_INTERRUPTED_STATES = EnumSet.of(
      BctOperationStatus.MEASUREMENT_INTERRUPTED, BctOperationStatus.DISCHARGE_INTERRUPTED
   );

   @Inject
   public BctOperationStateHandler(
      @NotNull UiParticipantMixin uiParticipantMixin,
      @NotNull PopupProvider popupProvider,
      @NotNull BctPopupProvider bctPopupProvider,
      @NotNull BdPropertiesFactory propertiesFactory,
      @NotNull UserActionEventPublisher eventPublisher,
      @NotNull BctDomainElementSelectionHolder bctDomainElementSelectionHolder
   ) {
      super(null, 1, null);
      Intrinsics.checkNotNullParameter(uiParticipantMixin, "uiParticipantMixin");
      Intrinsics.checkNotNullParameter(popupProvider, "popupProvider");
      Intrinsics.checkNotNullParameter(bctPopupProvider, "bctPopupProvider");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(eventPublisher, "eventPublisher");
      Intrinsics.checkNotNullParameter(bctDomainElementSelectionHolder, "bctDomainElementSelectionHolder");
      this.uiParticipantMixin = uiParticipantMixin;
      this.popupProvider = popupProvider;
      this.bctPopupProvider = bctPopupProvider;
      this.eventPublisher = eventPublisher;
      this.bctDomainElementSelectionHolder = bctDomainElementSelectionHolder;
      this.bctProtocolError = new SimpleObjectProperty<>(BctProtocolError.NO_FAULT);
      this.lastClickedMenuItem = MenuItem.HOME;
      this.operationStatus = new SimpleObjectProperty<>(BctOperationStatus.BCT_NOT_CONNECTED);
      BdProperties bctPropertiesValue = propertiesFactory.create(BctProperties.class);
      Intrinsics.checkNotNullExpressionValue(bctPropertiesValue, "propertiesFactory.create\u2026ctProperties::class.java)");
      this.bctProperties = (BctProperties)bctPropertiesValue;
   }

   @Override
   public void onUserAction(@Nullable UserActionEvent event) {
      MenuItem newItemRaw = event != null ? event.getClickedMenuButton() : null;
      if (newItemRaw == null) {
         newItemRaw = MenuItem.HOME;
      }

      MenuItem newItem = newItemRaw;
      if (!newItem.isMetaNavigationMenuButton()) {
         this.lastClickedMenuItem = newItem;
      }
   }

   @Override
   protected void doInit() {
      Flow $this$map$iv = FlowKt.onEach(this.getStatusInfoFlow(), new BctOperationStateHandler.doInit$1(this, null));
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.distinctUntilChanged(new BctOperationStateHandler$doInit$$inlined$map$1($this$unsafeTransform$iv$iv)),
            new BctOperationStateHandler.doInit$3(this, null)
         ),
         this.getScope()
      );
      this.eventPublisher.registerForUserActionEvents(this);
      this.operationStatus.addListener((observable, oldStatus, newStatus) -> BctOperationStateHandler.doInit$lambda$1(this, observable, oldStatus, newStatus));
      this.bctProtocolError.addListener((observable, oldError, newError) -> BctOperationStateHandler.doInit$lambda$2(this, observable, oldError, newError));
   }

   private final void doNecessaryNavigationJumps(MenuItem jumpToItem, BctDomainElement bctDomainElement) {
      if (this.lastClickedMenuItem != jumpToItem) {
         this.eventPublisher.publishEvent(jumpToItem);
      }

      this.bctDomainElementSelectionHolder.selectedBctDomainElement.set(bctDomainElement);
   }

   static void doNecessaryNavigationJumps$default(BctOperationStateHandler this$0, MenuItem jumpToItem, BctDomainElement bctDomainElement, int mask, Object marker) {
      if ((mask & 2) != 0) {
         bctDomainElement = BctDomainElement.UNKNOWN;
      }

      this$0.doNecessaryNavigationJumps(jumpToItem, bctDomainElement);
   }

   private final void onOperationStatusChanged(BctOperationStatus oldStatus, BctOperationStatus newStatus) {
      LOGGER.info("Changed BctOperationStatus: {}.", this.operationStatus);
      if (newStatus != BctOperationStatus.BATTERY_DATA_QUERY_RUNNING) {
         if (this.popupCommunication != null) {
            this.popupCommunication.close(null);
         }

         this.popupCommunication = null;
      }

      if (!BCT_ACTION_INTERRUPTED_STATES.contains(newStatus)) {
         if (this.popupBctDisconnectTimeout != null) {
            this.popupBctDisconnectTimeout.close(null);
         }

         this.popupBctDisconnectTimeout = null;
      }

      if (newStatus != BctOperationStatus.BATTERY_DATA_QUERY_ERROR) {
         if (this.popupBctBatteryIssue != null) {
            this.popupBctBatteryIssue.close(null);
         }

         this.popupBctBatteryIssue = null;
      }

      if (newStatus != BctOperationStatus.BCT_NOT_RESPONSIVE) {
         if (this.popupBctNotResponsive != null) {
            this.popupBctNotResponsive.close(null);
         }

         this.popupBctNotResponsive = null;
      }

      if (newStatus != BctOperationStatus.EOL_MODE) {
         if (this.popupBctEolMode != null) {
            this.popupBctEolMode.close(null);
         }

         this.popupBctEolMode = null;
      }

      if (NAVIGATE_TO_CAPACITY_TEST_STATES.contains(newStatus)) {
         this.doNecessaryNavigationJumps(MenuItem.BCT, BctDomainElement.CAPACITY_TEST);
      }

      if (NAVIGATE_TO_WINTER_STORAGE_STATES.contains(newStatus)) {
         this.doNecessaryNavigationJumps(MenuItem.BCT, BctDomainElement.WINTER_STORAGE);
      }

      BctOperationStatus status = newStatus;
      if (status == BctOperationStatus.BATTERY_DATA_QUERY_RUNNING) {
         if (this.popupCommunication == null) {
            this.popupCommunication = this.popupProvider.getCommunication(null, this.bctProperties.header());
            if (this.popupCommunication != null) {
               this.popupCommunication.show();
            }
         }
      } else if (BCT_ACTION_RUNNING_STATES.contains(status)) {
         if (this.popupBctAction != null) {
            this.popupBctAction.close(null);
         }

         this.popupBctAction = this.bctPopupProvider.getBctActionPopup();
         if (this.popupBctAction != null) {
            this.popupBctAction.show();
         }
      } else if (status == BctOperationStatus.BCT_NOT_CONNECTED) {
         if (this.popupBctAction != null) {
            this.popupBctAction.close(null);
         }

         this.popupBctAction = null;
         doNecessaryNavigationJumps$default(this, MenuItem.HOME, null, 2, null);
      } else if (status == BctOperationStatus.BATTERY_DATA_QUERY_ERROR) {
         if (oldStatus != BctOperationStatus.BCT_NOT_CONNECTED) {
            this.popupBctBatteryIssue = this.bctPopupProvider.getBctBatteryIssuePopup(this.bctProtocolError.get());
            if (this.popupBctBatteryIssue != null) {
               this.popupBctBatteryIssue.show();
            }
         }
      } else if (BCT_ACTION_INTERRUPTED_STATES.contains(status)) {
         if (this.popupBctDisconnectTimeout == null) {
            this.popupBctDisconnectTimeout = this.bctPopupProvider.getBctActionTimeoutPopup();
            if (this.popupBctDisconnectTimeout != null) {
               this.popupBctDisconnectTimeout.show();
            }
         }
      } else if (status == BctOperationStatus.BCT_NOT_RESPONSIVE) {
         if (this.popupBctNotResponsive != null) {
            this.popupBctNotResponsive.close(null);
         }

         this.popupBctNotResponsive = this.bctPopupProvider.getBctNotResponsivePopup();
         if (this.popupBctNotResponsive != null) {
            this.popupBctNotResponsive.show();
         }
      } else if (status == BctOperationStatus.EOL_MODE) {
         if (this.popupBctEolMode != null) {
            this.popupBctEolMode.close(null);
         }

         this.popupBctEolMode = this.bctPopupProvider.getBctEolModePopup();
         if (this.popupBctEolMode != null) {
            this.popupBctEolMode.show();
         }
      }
   }

   private final void onBctProtocolErrorChanged(BctProtocolError newError) {
      LOGGER.info("Changed BctProtocolError: {}.", newError);
      if (this.popupBctMemoryFault != null) {
         this.popupBctMemoryFault.close(null);
      }

      if (this.popupBctWatchdogReset != null) {
         this.popupBctWatchdogReset.close(null);
      }

      switch (BctOperationStateHandler.WhenMappings.$EnumSwitchMapping$0[newError.ordinal()]) {
         case 1:
            this.popupBctMemoryFault = this.bctPopupProvider.getBctMemoryFaultPopup();
            if (this.popupBctMemoryFault != null) {
               this.popupBctMemoryFault.show();
            }
            break;
         case 2:
            this.popupBctWatchdogReset = this.bctPopupProvider.getBctWatchdogResetPopup();
            if (this.popupBctWatchdogReset != null) {
               this.popupBctWatchdogReset.show();
            }
      }
   }

   private final Flow<BctStatusInfo> getStatusInfoFlow() {
      return UiFlowUtils.INSTANCE.getNotNullConflatedFlow(this.uiParticipantMixin, Status.INSTANCE);
   }

   private static final void doInit$lambda$1(BctOperationStateHandler this$0, ObservableValue observable, BctOperationStatus oldStatus, BctOperationStatus newStatus) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(oldStatus, "oldStatus");
      Intrinsics.checkNotNullExpressionValue(newStatus, "newStatus");
      this$0.onOperationStatusChanged(oldStatus, newStatus);
   }

   private static final void doInit$lambda$2(BctOperationStateHandler this$0, ObservableValue observable, BctProtocolError oldError, BctProtocolError newError) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(newError, "newError");
      this$0.onBctProtocolErrorChanged(newError);
   }

   public static final EnumSet access$getNAVIGATE_TO_CAPACITY_TEST_STATES$cp() {
      return NAVIGATE_TO_CAPACITY_TEST_STATES;
   }

   public static final EnumSet access$getNAVIGATE_TO_WINTER_STORAGE_STATES$cp() {
      return NAVIGATE_TO_WINTER_STORAGE_STATES;
   }

   public static final EnumSet access$getBCT_ACTION_RUNNING_STATES$cp() {
      return BCT_ACTION_RUNNING_STATES;
   }

   public static final EnumSet access$getBCT_ACTION_INTERRUPTED_STATES$cp() {
      return BCT_ACTION_INTERRUPTED_STATES;
   }

   public static final CoroutineDispatcher access$getJavaFx(BctOperationStateHandler $this) {
      return $this.getJavaFx();
   }

   public static final ObjectProperty access$getBctProtocolError$p(BctOperationStateHandler $this) {
      return $this.bctProtocolError;
   }

   public static final ObjectProperty access$getOperationStatus$p(BctOperationStateHandler $this) {
      return $this.operationStatus;
   }

   static {
      Logger logger = LoggerFactory.getLogger(BctOperationStateHandler.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(BctOperationStateHandler::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R8\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR8\u0010\t\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0010\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R8\u0010\r\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR8\u0010\u000f\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\b\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctOperationStateHandler$Companion;",
            "",
            "()V",
            "BCT_ACTION_INTERRUPTED_STATES",
            "Ljava/util/EnumSet;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;",
            "kotlin.jvm.PlatformType",
            "getBCT_ACTION_INTERRUPTED_STATES$eds_bdp_ui_bct",
            "()Ljava/util/EnumSet;",
            "BCT_ACTION_RUNNING_STATES",
            "getBCT_ACTION_RUNNING_STATES$eds_bdp_ui_bct",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "NAVIGATE_TO_CAPACITY_TEST_STATES",
            "getNAVIGATE_TO_CAPACITY_TEST_STATES$eds_bdp_ui_bct",
            "NAVIGATE_TO_WINTER_STORAGE_STATES",
            "getNAVIGATE_TO_WINTER_STORAGE_STATES$eds_bdp_ui_bct",
            "eds-bdp-ui-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public final EnumSet<BctOperationStatus> getNAVIGATE_TO_CAPACITY_TEST_STATES$eds_bdp_ui_bct() {
         return BctOperationStateHandler.access$getNAVIGATE_TO_CAPACITY_TEST_STATES$cp();
      }

      public final EnumSet<BctOperationStatus> getNAVIGATE_TO_WINTER_STORAGE_STATES$eds_bdp_ui_bct() {
         return BctOperationStateHandler.access$getNAVIGATE_TO_WINTER_STORAGE_STATES$cp();
      }

      public final EnumSet<BctOperationStatus> getBCT_ACTION_RUNNING_STATES$eds_bdp_ui_bct() {
         return BctOperationStateHandler.access$getBCT_ACTION_RUNNING_STATES$cp();
      }

      public final EnumSet<BctOperationStatus> getBCT_ACTION_INTERRUPTED_STATES$eds_bdp_ui_bct() {
         return BctOperationStateHandler.access$getBCT_ACTION_INTERRUPTED_STATES$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "BctOperationStateHandler.kt",
      l = 108,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctOperationStateHandler$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<BctStatusInfo, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctOperationStateHandler this$0;

      doInit$1(BctOperationStateHandler $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctStatusInfo it = (BctStatusInfo)this.L$0;
               CoroutineContext context = BctOperationStateHandler.access$getJavaFx(this.this$0);
               Function2 block = new BctOperationStateHandler.doInit$1.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctOperationStateHandler.doInit$1 continuation = new BctOperationStateHandler.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BctStatusInfo p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctOperationStateHandler.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctOperationStateHandler.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctOperationStateHandler$doInit$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BctOperationStateHandler this$0;
         final BctStatusInfo $it;

         $1(BctOperationStateHandler $receiver, BctStatusInfo $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  BctOperationStateHandler.access$getBctProtocolError$p(this.this$0).set(this.$it.getBctProtocolError());
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctOperationStateHandler.doInit$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctOperationStateHandler.doInit$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BctOperationStateHandler.kt",
      l = 110,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctOperationStateHandler$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/bct/api/status/BctOperationStatus;"}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<BctOperationStatus, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BctOperationStateHandler this$0;

      doInit$3(BctOperationStateHandler $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BctOperationStatus it = (BctOperationStatus)this.L$0;
               CoroutineContext context = BctOperationStateHandler.access$getJavaFx(this.this$0);
               Function2 block = new BctOperationStateHandler.doInit$3.$1(this.this$0, it, null);
               Continuation continuation = this;
               this.label = 1;
               if (BuildersKt.withContext(context, block, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BctOperationStateHandler.doInit$3 continuation = new BctOperationStateHandler.doInit$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BctOperationStatus p1, @Nullable Continuation<? super Unit> p2) {
         return ((BctOperationStateHandler.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BctOperationStateHandler.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctOperationStateHandler$doInit$3$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final BctOperationStateHandler this$0;
         final BctOperationStatus $it;

         $1(BctOperationStateHandler $receiver, BctOperationStatus $it, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$it = $it;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  BctOperationStateHandler.access$getOperationStatus$p(this.this$0).set(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new BctOperationStateHandler.doInit$3.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((BctOperationStateHandler.doInit$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
