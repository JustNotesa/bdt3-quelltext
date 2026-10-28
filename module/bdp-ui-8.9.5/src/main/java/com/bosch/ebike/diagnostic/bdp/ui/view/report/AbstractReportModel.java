package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.IdConflict;
import com.bosch.ebike.diagnostic.bdp.ui.common.service.UiFlowUtils;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.ReportData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\b\u0010,\u001a\u0004\u0018\u00010-J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020/H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\fX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000e\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001e\"\u0004\b!\u0010\"R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010#\u001a\b\u0012\u0004\u0012\u00020%0$X\u0086.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020%0+X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/AbstractReportModel;",
         "DATA",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/ReportData;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "hasIdConflictProperty",
         "Ljavafx/beans/property/BooleanProperty;",
         "getHasIdConflictProperty",
         "()Ljavafx/beans/property/BooleanProperty;",
         "hasReportPermission",
         "getHasReportPermission",
         "setHasReportPermission",
         "(Ljavafx/beans/property/BooleanProperty;)V",
         "languageFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/common/common/language/BdLanguage;",
         "getLanguageFlow",
         "()Lkotlinx/coroutines/flow/Flow;",
         "setLanguageFlow",
         "(Lkotlinx/coroutines/flow/Flow;)V",
         "profileProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/UserProfileData;",
         "getProfileProperty",
         "()Ljavafx/beans/property/ObjectProperty;",
         "reportData",
         "getReportData",
         "setReportData",
         "(Ljavafx/beans/property/ObjectProperty;)V",
         "unitFlow",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
         "getUnitFlow",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "setUnitFlow",
         "(Lkotlinx/coroutines/flow/MutableStateFlow;)V",
         "unitSystemListener",
         "Ljava/util/function/Consumer;",
         "readOemBikeId",
         "",
         "startSubscriptions",
         "",
         "stopSubscriptions",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public abstract class AbstractReportModel<DATA extends ReportData> extends BdModel {
   @NotNull
   private final LanguageWrapper languageWrapper;
   @NotNull
   private final Settings settings;
   @NotNull
   private final Bus bus;
   @NotNull
   private final Consumer<UnitSystem> unitSystemListener;
   public MutableStateFlow<UnitSystem> unitFlow;
   public Flow<? extends BdLanguage> languageFlow;
   @NotNull
   private final BooleanProperty hasIdConflictProperty;
   @NotNull
   private final ObjectProperty<UserProfileData> profileProperty;
   @NotNull
   private ObjectProperty<DATA> reportData;
   @NotNull
   private BooleanProperty hasReportPermission;

   public AbstractReportModel(@NotNull LanguageWrapper languageWrapper, @NotNull Settings settings, @NotNull Bus bus) {
      super();
      Intrinsics.checkNotNullParameter(languageWrapper, "languageWrapper");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.languageWrapper = languageWrapper;
      this.settings = settings;
      this.bus = bus;
      this.unitSystemListener = AbstractReportModel::unitSystemListener$lambda$0;
      this.hasIdConflictProperty = new SimpleBooleanProperty(false);
      this.profileProperty = new SimpleObjectProperty<>();
      this.reportData = new SimpleObjectProperty<>();
      this.hasReportPermission = new SimpleBooleanProperty(true);
   }

   @NotNull
   public final MutableStateFlow<UnitSystem> getUnitFlow() {
      if (this.unitFlow != null) {
         return this.unitFlow;
      }

      Intrinsics.throwUninitializedPropertyAccessException("unitFlow");
      return null;
   }

   public final void setUnitFlow(@NotNull MutableStateFlow<UnitSystem> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.unitFlow = $set$$$;
   }

   @NotNull
   public final Flow<BdLanguage> getLanguageFlow() {
      if (this.languageFlow != null) {
         return this.languageFlow;
      }

      Intrinsics.throwUninitializedPropertyAccessException("languageFlow");
      return null;
   }

   public final void setLanguageFlow(@NotNull Flow<? extends BdLanguage> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.languageFlow = $set$$$;
   }

   @NotNull
   public final BooleanProperty getHasIdConflictProperty() {
      return this.hasIdConflictProperty;
   }

   @NotNull
   public final ObjectProperty<UserProfileData> getProfileProperty() {
      return this.profileProperty;
   }

   @NotNull
   public final ObjectProperty<DATA> getReportData() {
      return this.reportData;
   }

   public final void setReportData(@NotNull ObjectProperty<DATA> $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.reportData = $set$$$;
   }

   @NotNull
   public final BooleanProperty getHasReportPermission() {
      return this.hasReportPermission;
   }

   public final void setHasReportPermission(@NotNull BooleanProperty $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.hasReportPermission = $set$$$;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      UiFlowUtils var10001 = this.settings.get(Setting.UnitSystem);
      Intrinsics.checkNotNullExpressionValue(var10001, "settings[Setting.UnitSystem]");
      this.setUnitFlow(StateFlowKt.MutableStateFlow(var10001));
      this.settings.subscribe(Setting.UnitSystem, this.unitSystemListener);
      var10001 = UiFlowUtils.INSTANCE;
      ObjectProperty var10002 = this.languageWrapper.selectedLanguageProperty();
      Intrinsics.checkNotNullExpressionValue(var10002, "languageWrapper.selectedLanguageProperty()");
      this.setLanguageFlow(var10001.asFlow(var10002));
      Flow idConflictFlow = BusFlowKt.busFlow(this.bus, IdConflict.INSTANCE);
      Flow profileFlow = BusFlowKt.busFlow(this.bus, Profile.INSTANCE);
      FlowKt.launchIn(
         FlowKt.onEach(
            idConflictFlow,
            (Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object>)(new AbstractReportModel.startSubscriptions$1<>(this, null))
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            profileFlow,
            (Function2<? super UserProfileData, ? super Continuation<? super Unit>, ? extends Object>)(
               new AbstractReportModel.startSubscriptions$2<>(this, null)
            )
         ),
         this.getScope()
      );
   }

   @Override
   public void stopSubscriptions() {
      super.stopSubscriptions();
      this.settings.unsubscribe(Setting.UnitSystem, this.unitSystemListener);
   }

   @Nullable
   public final String readOemBikeId() {
      return this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBikeId());
   }

   private static final void unitSystemListener$lambda$0(AbstractReportModel this$0, UnitSystem it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      MutableStateFlow var10000 = this$0.getUnitFlow();
      Intrinsics.checkNotNullExpressionValue(it, "it");
      var10000.setValue(it);
   }

   public static final CoroutineDispatcher access$getJavaFx(AbstractReportModel $this) {
      return $this.getJavaFx();
   }

   @DebugMetadata(
      f = "AbstractReportModel.kt",
      l = 69,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.AbstractReportModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {"<anonymous>", "", "DATA", "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/ReportData;", "it", ""}
   )
   static final class startSubscriptions$1<DATA extends ReportData> extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final AbstractReportModel<DATA> this$0;

      startSubscriptions$1(AbstractReportModel<DATA> $receiver, Continuation<? super AbstractReportModel.startSubscriptions$1> $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Boolean it = (Boolean)this.L$0;
               CoroutineContext var10000 = AbstractReportModel.access$getJavaFx(this.this$0);
               Function2 var10001 = new AbstractReportModel.startSubscriptions$1.$1<>(this.this$0, it, null);
               Continuation var10002 = this;
               this.label = 1;
               if (BuildersKt.withContext(var10000, var10001, var10002) == var3) {
                  return var3;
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
         AbstractReportModel.startSubscriptions$1 var3 = new AbstractReportModel.startSubscriptions$1<>(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractReportModel.startSubscriptions$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "AbstractReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.AbstractReportModel$startSubscriptions$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@",
         d2 = {"<anonymous>", "", "DATA", "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/ReportData;", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1<DATA extends ReportData> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final AbstractReportModel<DATA> this$0;
         final Boolean $it;

         $1(AbstractReportModel<DATA> $receiver, Boolean $it, Continuation<? super AbstractReportModel.startSubscriptions$1.$1> $completion) {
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
                  this.this$0.getHasIdConflictProperty().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new AbstractReportModel.startSubscriptions$1.$1<>(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((AbstractReportModel.startSubscriptions$1.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "AbstractReportModel.kt",
      l = 70,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.AbstractReportModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "DATA",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/ReportData;",
            "it",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/UserProfileData;"
      }
   )
   static final class startSubscriptions$2<DATA extends ReportData>
      extends SuspendLambda
      implements Function2<UserProfileData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final AbstractReportModel<DATA> this$0;

      startSubscriptions$2(AbstractReportModel<DATA> $receiver, Continuation<? super AbstractReportModel.startSubscriptions$2> $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               UserProfileData it = (UserProfileData)this.L$0;
               CoroutineContext var10000 = AbstractReportModel.access$getJavaFx(this.this$0);
               Function2 var10001 = new AbstractReportModel.startSubscriptions$2.$1<>(this.this$0, it, null);
               Continuation var10002 = this;
               this.label = 1;
               if (BuildersKt.withContext(var10000, var10001, var10002) == var3) {
                  return var3;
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
         AbstractReportModel.startSubscriptions$2 var3 = new AbstractReportModel.startSubscriptions$2<>(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable UserProfileData p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractReportModel.startSubscriptions$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "AbstractReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.AbstractReportModel$startSubscriptions$2$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@",
         d2 = {"<anonymous>", "", "DATA", "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/ReportData;", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1<DATA extends ReportData> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final AbstractReportModel<DATA> this$0;
         final UserProfileData $it;

         $1(AbstractReportModel<DATA> $receiver, UserProfileData $it, Continuation<? super AbstractReportModel.startSubscriptions$2.$1> $completion) {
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
                  this.this$0.getProfileProperty().setValue(this.$it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return new AbstractReportModel.startSubscriptions$2.$1<>(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((AbstractReportModel.startSubscriptions$2.$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
