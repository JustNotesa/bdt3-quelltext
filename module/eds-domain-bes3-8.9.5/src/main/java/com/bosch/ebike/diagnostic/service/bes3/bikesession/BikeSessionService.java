package com.bosch.ebike.diagnostic.service.bes3.bikesession;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.google.inject.Provider;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0015\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0014J\b\u0010\u001c\u001a\u00020\u001aH\u0016J\u0006\u0010\u001d\u001a\u00020\bJ\u0014\u0010\u001e\u001a\u00020\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0014J\u000e\u0010\u0018\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020\nJ\b\u0010!\u001a\u00020\fH\u0002J\u0014\u0010\"\u001a\u00020\u001a2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u0014J\b\u0010#\u001a\u00020\u001aH\u0002J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\bH\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000e8F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n \u0017*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "mixinProvider",
         "Lcom/google/inject/Provider;",
         "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "(Lcom/google/inject/Provider;)V",
         "_bikeSessionFlow",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession;",
         "bduBikeId",
         "Ljava/util/UUID;",
         "bikeConnectedAndFullyReadOut",
         "",
         "bikeSessionFlow",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getBikeSessionFlow",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "brcBikeId",
         "onBikeSessionChangedConsumers",
         "",
         "Ljava/util/function/Consumer;",
         "session",
         "sessionMixin",
         "kotlin.jvm.PlatformType",
         "setIdConflictSolved",
         "closeSessionIfOpen",
         "",
         "doInit",
         "doShutdown",
         "getBikeSession",
         "registerForBikeSessionChanges",
         "onBikeSessionChanged",
         "newBikeId",
         "tryToChangeBikeId",
         "unregisterFromBikeSessionChanges",
         "update",
         "updateSession",
         "Companion",
         "eds-domain-bes3"
   }
)
public final class BikeSessionService extends AbstractService {
   @NotNull
   public static final BikeSessionService.Companion Companion = new BikeSessionService.Companion(null);
   private final ParticipantMixin sessionMixin;
   @NotNull
   private BikeSession session;
   @Nullable
   private UUID brcBikeId;
   @Nullable
   private UUID bduBikeId;
   private boolean bikeConnectedAndFullyReadOut;
   @Nullable
   private UUID setIdConflictSolved;
   @NotNull
   private final List<Consumer<BikeSession>> onBikeSessionChangedConsumers;
   @NotNull
   private final MutableStateFlow<BikeSession> _bikeSessionFlow;
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeSessionService.class);

   @Inject
   public BikeSessionService(@NotNull Provider<ParticipantMixin> mixinProvider) {
      super(CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(mixinProvider, "mixinProvider");
      this.sessionMixin = (ParticipantMixin)mixinProvider.get();
      this.session = new BikeSession.Closed(BikeSession.Closed.SubState.WaitingForBike.INSTANCE);
      this.onBikeSessionChangedConsumers = new ArrayList<>();
      this._bikeSessionFlow = StateFlowKt.MutableStateFlow(this.session);
   }

   @NotNull
   public final StateFlow<BikeSession> getBikeSessionFlow() {
      return FlowKt.asStateFlow(this._bikeSessionFlow);
   }

   @NotNull
   public final BikeSession getBikeSession() {
      return this.session;
   }

   public final void registerForBikeSessionChanges(@NotNull Consumer<BikeSession> onBikeSessionChanged) {
      Intrinsics.checkNotNullParameter(onBikeSessionChanged, "onBikeSessionChanged");
      this.onBikeSessionChangedConsumers.add(onBikeSessionChanged);
   }

   public final void unregisterFromBikeSessionChanges(@NotNull Consumer<BikeSession> onBikeSessionChanged) {
      Intrinsics.checkNotNullParameter(onBikeSessionChanged, "onBikeSessionChanged");
      this.onBikeSessionChangedConsumers.remove(onBikeSessionChanged);
   }

   public final void setIdConflictSolved(@NotNull UUID newBikeId) {
      Intrinsics.checkNotNullParameter(newBikeId, "newBikeId");
      if (!Intrinsics.areEqual(newBikeId, this.session.getBikeId())) {
         LOGGER.info("ID conflict solved to: {}", newBikeId);
         this.setIdConflictSolved = newBikeId;
         this.tryToChangeBikeId();
      }
   }

   private final void updateSession(BikeSession session) {
      if (!this.session.equals(session)) {
         LOGGER.info("Bike session update: " + session);
         this.session = session;
         this._bikeSessionFlow.setValue(session);
         Iterable $this$forEach$iv = this.onBikeSessionChangedConsumers;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            Consumer it = (Consumer)element$iv;
            int $i$a$$forEach$BikeSessionService$updateSession$1 = 0;
            it.accept(session);
         }
      }
   }

   private final void closeSessionIfOpen() {
      if (this.session.getSessionId() != null) {
         UUID var10003 = this.session.getSessionId();
         Intrinsics.checkNotNull(var10003);
         UUID var10004 = this.session.getBikeId();
         Intrinsics.checkNotNull(var10004);
         this.updateSession(new BikeSession.Closing(var10003, var10004, BikeSession.Closing.SubState.Closing$.INSTANCE));
         this.updateSession(new BikeSession.Closed(BikeSession.Closed.SubState.Closed$.INSTANCE));
      }
   }

   private final boolean tryToChangeBikeId() {
      UUID newBikeId = this.setIdConflictSolved;
      BikeSession currSession = this.session;
      if (newBikeId != null) {
         if (currSession instanceof BikeSession.Passive) {
            this.setIdConflictSolved = null;
            this.updateSession(
               new BikeSession.BikeIdChanged(
                  ((BikeSession.Passive)currSession).getSessionId(),
                  ((BikeSession.Passive)currSession).getBikeId(),
                  newBikeId,
                  BikeSession.BikeIdChanged.SubState.BikeIdChanged$.INSTANCE
               )
            );
            this.updateSession(
               new BikeSession.Passive(((BikeSession.Passive)currSession).getSessionId(), newBikeId, BikeSession.Passive.SubState.Disconnected.INSTANCE)
            );
            return true;
         }

         if (currSession instanceof BikeSession.Closed
            && Intrinsics.areEqual(((BikeSession.Closed)currSession).getSubState(), BikeSession.Closed.SubState.WaitingForBike.INSTANCE)) {
            this.setIdConflictSolved = null;
            UUID var10003 = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(var10003, "randomUUID()");
            this.updateSession(new BikeSession.Passive(var10003, newBikeId, BikeSession.Passive.SubState.Disconnected.INSTANCE));
            return true;
         }
      }

      return false;
   }

   private final void update() {
      if (this.brcBikeId == null) {
         if (this.session instanceof BikeSession.Active) {
            BikeSession var10000 = this.session;
            Intrinsics.checkNotNull(this.session, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.service.bes3.bikesession.BikeSession.Active");
            BikeSession.Active activeSession = (BikeSession.Active)var10000;
            this.updateSession(
               new BikeSession.Passive(activeSession.getSessionId(), activeSession.getBikeId(), BikeSession.Passive.SubState.Disconnected.INSTANCE)
            );
            this.tryToChangeBikeId();
         }

         if (this.session instanceof BikeSession.Closed) {
            this.updateSession(new BikeSession.Closed(BikeSession.Closed.SubState.WaitingForBike.INSTANCE));
            this.tryToChangeBikeId();
         }
      } else if (this.bikeConnectedAndFullyReadOut) {
         if (this.bduBikeId == null || Intrinsics.areEqual(this.brcBikeId, this.bduBikeId)) {
            if (!Intrinsics.areEqual(this.session.getBikeId(), this.brcBikeId)) {
               this.closeSessionIfOpen();
            }

            BikeSession.Active var10001;
            UUID var2 = this.session.getSessionId();
            if (var2 == null) {
               var2 = UUID.randomUUID();
            }

            Intrinsics.checkNotNullExpressionValue(var2, "session.sessionId?:UUID.randomUUID()");
            UUID var3 = this.brcBikeId;
            Intrinsics.checkNotNull(this.brcBikeId);
            var10001 = new BikeSession.Active(var2, var3, BikeSession.Active.SubState.NoIdConflict.INSTANCE);
            this.updateSession(var10001);
         } else if (this.session.getBikeId() != null
            && (Intrinsics.areEqual(this.session.getBikeId(), this.brcBikeId) || Intrinsics.areEqual(this.session.getBikeId(), this.bduBikeId))) {
            UUID var10003 = this.session.getSessionId();
            Intrinsics.checkNotNull(var10003);
            UUID var10004 = this.session.getBikeId();
            Intrinsics.checkNotNull(var10004);
            this.updateSession(
               new BikeSession.Active(
                  var10003,
                  var10004,
                  Intrinsics.areEqual(this.session.getBikeId(), this.brcBikeId)
                     ? BikeSession.Active.SubState.ConflictingBdu.INSTANCE
                     : BikeSession.Active.SubState.ConflictingBrc.INSTANCE
               )
            );
         } else {
            this.closeSessionIfOpen();
            this.updateSession(new BikeSession.Closed(BikeSession.Closed.SubState.InitialIdConflict.INSTANCE));
         }
      }
   }

   @Override
   protected void doInit() {
      this.bikeConnectedAndFullyReadOut = Intrinsics.areEqual(this.sessionMixin.getBus().read(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut()), true);
      this.brcBikeId = this.sessionMixin.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      this.bduBikeId = this.sessionMixin.getBus().read(DriveUnit.INSTANCE.getDataPoints().getBikeId());
      this.update();
      this.sessionMixin.subscribeToDataPoint(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), (java.util.function.Consumer) lp$0 -> BikeSessionService.doInit$lambda$1(this, (Boolean)lp$0));
      this.sessionMixin.subscribeToDataPoint(RemoteControl.INSTANCE.getDataPoints().getBikeId(), (java.util.function.Consumer) lp$0 -> BikeSessionService.doInit$lambda$2(this, (java.util.UUID)lp$0));
      this.sessionMixin.subscribeToDataPoint(DriveUnit.INSTANCE.getDataPoints().getBikeId(), (java.util.function.Consumer) lp$0 -> BikeSessionService.doInit$lambda$3(this, (java.util.UUID)lp$0));
   }

   @Override
   public void doShutdown() {
      Iterable $this$forEach$iv = this.sessionMixin.getAllOpenSubscriptions();
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Event it = (Event)element$iv;
         int $i$a$$forEach$BikeSessionService$doShutdown$1 = 0;
         this.sessionMixin.unsubscribeAll(it);
      }

      super.doShutdown();
   }

   private static final void doInit$lambda$1(BikeSessionService this$0, Boolean it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!Intrinsics.areEqual(this$0.bikeConnectedAndFullyReadOut, it)) {
         this$0.bikeConnectedAndFullyReadOut = Intrinsics.areEqual(true, it);
         this$0.update();
      }
   }

   private static final void doInit$lambda$2(BikeSessionService this$0, UUID it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!Intrinsics.areEqual(this$0.brcBikeId, it)) {
         this$0.brcBikeId = it;
         this$0.update();
      }
   }

   private static final void doInit$lambda$3(BikeSessionService this$0, UUID it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (!Intrinsics.areEqual(this$0.bduBikeId, it)) {
         this$0.bduBikeId = it;
         this$0.update();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSessionService$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
