package com.bosch.ebike.diagnostic.bdp.ui.service.listener;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdProperties;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.PopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.popup.communication.CommunicationPopup.BikeCommunicationViewPopupTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.AbstractUiService;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.feature.bikecommunication.BikeCommunicationStateService;
import com.bosch.ebike.diagnostic.feature.bikecommunication.CommunicationState;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0014J!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0019R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/listener/BikeCommunicationListener;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/service/AbstractUiService;",
         "popupProvider",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/PopupProvider;",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "bikeCommunicationStateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikecommunication/BikeCommunicationStateService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/PopupProvider;Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/feature/bikecommunication/BikeCommunicationStateService;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "bikeCommunicationViewPopupTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/communication/CommunicationPopup$BikeCommunicationViewPopupTexts;",
         "popup",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "Ljava/lang/Void;",
         "remainingRequestsProperty",
         "Ljavafx/beans/property/IntegerProperty;",
         "doInit",
         "",
         "showOrHidePopup",
         "info",
         "Lcom/bosch/ebike/diagnostic/feature/bikecommunication/CommunicationState;",
         "showPopup",
         "",
         "(Lcom/bosch/ebike/diagnostic/feature/bikecommunication/CommunicationState;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "bdp-ui"
   }
)
public final class BikeCommunicationListener extends AbstractUiService {
   @NotNull
   private final PopupProvider popupProvider;
   @NotNull
   private final BikeCommunicationStateService bikeCommunicationStateService;
   @NotNull
   private final Settings settings;
   @Nullable
   private BdPopupControl<Void> popup;
   @NotNull
   private final IntegerProperty remainingRequestsProperty;
   @NotNull
   private final BikeCommunicationViewPopupTexts bikeCommunicationViewPopupTexts;

   @Inject
   public BikeCommunicationListener(
      @NotNull PopupProvider popupProvider,
      @NotNull BdPropertiesFactory propertiesFactory,
      @NotNull BikeCommunicationStateService bikeCommunicationStateService,
      @NotNull Settings settings
   ) {
      super(CollectionsKt.listOf(bikeCommunicationStateService));
      Intrinsics.checkNotNullParameter(popupProvider, "popupProvider");
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(bikeCommunicationStateService, "bikeCommunicationStateService");
      Intrinsics.checkNotNullParameter(settings, "settings");
      this.popupProvider = popupProvider;
      this.bikeCommunicationStateService = bikeCommunicationStateService;
      this.settings = settings;
      this.remainingRequestsProperty = new SimpleIntegerProperty();
      BdProperties var10001 = propertiesFactory.create(BikeCommunicationViewPopupTexts.class);
      Intrinsics.checkNotNullExpressionValue(var10001, "propertiesFactory.create\u2026ewPopupTexts::class.java)");
      this.bikeCommunicationViewPopupTexts = (BikeCommunicationViewPopupTexts)var10001;
   }

   @Override
   protected void doInit() {
      Flow $this$map$iv = this.bikeCommunicationStateService.getCommunicationState();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      Flow openRequests = FlowKt.flowOn(new BikeCommunicationListener$doInit$$inlined$map$1($this$unsafeTransform$iv$iv), this.getDefault());
      Flow var9 = this.bikeCommunicationStateService.getCommunicationState();
      int $i$f$mapx = 0;
      Flow $this$unsafeTransform$iv$ivx = var9;
      $i$f$unsafeFlow = 0;
      int $i$f$unsafeFlowx = 0;
      $this$map$iv = FlowKt.flowOn(
         FlowKt.distinctUntilChanged(
            new BikeCommunicationListener$doInit$$inlined$map$2($this$unsafeTransform$iv$ivx), BikeCommunicationListener.doInit$showPopup$2.INSTANCE
         ),
         this.getDefault()
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.conflate(openRequests), new BikeCommunicationListener.doInit$1(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
      FlowKt.launchIn(
         FlowKt.onEach(FlowKt.conflate($this$map$iv), new BikeCommunicationListener.doInit$2(this, null)),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
   }

   private final Object showOrHidePopup(CommunicationState info, boolean showPopup, Continuation<? super Unit> var3) {
      BikeCommunicationListener.showOrHidePopup$1 $continuation;
      label56: {
         if (var3 instanceof BikeCommunicationListener.showOrHidePopup$1) {
            $continuation = (BikeCommunicationListener.showOrHidePopup$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label56;
            }
         }

         $continuation = new BikeCommunicationListener.showOrHidePopup$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Logger var10000 = AbstractService.Companion.getLOGGER();
            Object[] p = new Object[]{info, Boxing.boxBoolean(showPopup), Boxing.boxBoolean(this.popup == null)};
            var10000.info("Bike communication popup state change: {} | {} | {}", p);
            if (showPopup && this.popup == null) {
               BdPopupControl px = this.popupProvider.getCommunication(this.remainingRequestsProperty, this.bikeCommunicationViewPopupTexts.header());
               this.popup = px;
               px.show();
               return Unit.INSTANCE;
            }

            if (showPopup || this.popup == null) {
               return Unit.INSTANCE;
            }

            long var9 = this.settings.get(Setting.BikeInitializationPopupHideDelay).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = info;
            $continuation.Z$0 = showPopup;
            $continuation.label = 1;
            if (DelayKt.delay(var9, $continuation) == var7) {
               return var7;
            }
            break;
         case 1:
            showPopup = $continuation.Z$0;
            info = (CommunicationState)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      AbstractService.Companion.getLOGGER().info("Bike communication popup state change hide: {} | {}", info, Boxing.boxBoolean(showPopup));
      if (this.popup != null) {
         this.popup.close(null);
      }

      this.popup = null;
      return Unit.INSTANCE;
   }

   public static final IntegerProperty access$getRemainingRequestsProperty$p(BikeCommunicationListener $this) {
      return $this.remainingRequestsProperty;
   }

   public static final Object access$showOrHidePopup(BikeCommunicationListener $this, CommunicationState info, boolean showPopup, Continuation $completion) {
      return $this.showOrHidePopup(info, showPopup, $completion);
   }

   @DebugMetadata(
      f = "BikeCommunicationListener.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.listener.BikeCommunicationListener$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
      int label;
      int I$0;
      final BikeCommunicationListener this$0;

      doInit$1(BikeCommunicationListener $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int it = this.I$0;
               BikeCommunicationListener.access$getRemainingRequestsProperty$p(this.this$0).setValue(Boxing.boxInt(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeCommunicationListener.doInit$1 var3 = new BikeCommunicationListener.doInit$1(this.this$0, $completion);
         var3.I$0 = ((Number)value).intValue();
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(int p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeCommunicationListener.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      public final Object invoke(Integer p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.intValue(), p2);
      }
   }

   @DebugMetadata(
      f = "BikeCommunicationListener.kt",
      l = 52,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.listener.BikeCommunicationListener$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/feature/bikecommunication/CommunicationState;",
            ""
      }
   )
   static final class doInit$2
      extends SuspendLambda
      implements Function2<Pair<? extends CommunicationState, ? extends Boolean>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BikeCommunicationListener this$0;

      doInit$2(BikeCommunicationListener $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Pair var2 = (Pair)this.L$0;
               CommunicationState info = (CommunicationState)var2.component1();
               boolean showPopup = (Boolean)var2.component2();
               BikeCommunicationListener var10000 = this.this$0;
               Continuation var10003 = this;
               this.label = 1;
               if (BikeCommunicationListener.access$showOrHidePopup(var10000, info, showPopup, var10003) == var5) {
                  return var5;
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
         BikeCommunicationListener.doInit$2 var3 = new BikeCommunicationListener.doInit$2(this.this$0, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@NotNull Pair<? extends CommunicationState, ? extends Boolean> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeCommunicationListener.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/feature/bikecommunication/CommunicationState;",
            "<name for destructuring parameter 1>",
            "invoke",
            "(Lkotlin/Pair;Lkotlin/Pair;)Ljava/lang/Boolean;"
      }
   )
   static final class doInit$showPopup$2
      extends Lambda<Boolean>
      implements Function2<Pair<? extends CommunicationState, ? extends Boolean>, Pair<? extends CommunicationState, ? extends Boolean>, Boolean> {
      public static final BikeCommunicationListener.doInit$showPopup$2 INSTANCE = new BikeCommunicationListener.doInit$showPopup$2();

      doInit$showPopup$2() {
         super(2);
      }

      @NotNull
      public final Boolean invoke(@NotNull Pair<? extends CommunicationState, ? extends Boolean> var1, @NotNull Pair<? extends CommunicationState, ? extends Boolean> var2) {
         Intrinsics.checkNotNullParameter(var1, "<name for destructuring parameter 0>");
         Intrinsics.checkNotNullParameter(var2, "<name for destructuring parameter 1>");
         boolean showPopup1 = (Boolean)var1.component2();
         boolean showPopup2 = (Boolean)var2.component2();
         return showPopup1 == showPopup2;
      }
   }

   @DebugMetadata(
      f = "BikeCommunicationListener.kt",
      l = 64,
      i = {0, 0, 0},
      s = {"L$0", "L$1", "Z$0"},
      n = {"this", "info", "showPopup"},
      m = "showOrHidePopup",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.listener.BikeCommunicationListener"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class showOrHidePopup$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      boolean Z$0;
      Object result;
      final BikeCommunicationListener this$0;
      int label;

      showOrHidePopup$1(BikeCommunicationListener this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BikeCommunicationListener.access$showOrHidePopup(this.this$0, null, false, this);
      }
   }
}
