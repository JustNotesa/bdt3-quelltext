package com.bosch.ebike.diagnostic.bdp.ui.view.report;

import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter.ReportsFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.domain.reports.ReportService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/ManufacturerReportModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/AbstractReportModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/reportdata/DealerReportData;",
         "languageWrapper",
         "Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "reportService",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;",
         "reportsFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsFormatter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/style/LanguageWrapper;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsFormatter;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;)V",
         "getSystemStateService",
         "()Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "startSubscriptions",
         "",
         "bdp-ui"
   }
)
public final class ManufacturerReportModel extends AbstractReportModel<DealerReportData> {
   @NotNull
   private final Bus bus;
   @NotNull
   private final ReportService reportService;
   @NotNull
   private final ReportsFormatter reportsFormatter;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final PermissionsService permissionsService;

   @Inject
   public ManufacturerReportModel(
      @NotNull LanguageWrapper languageWrapper,
      @NotNull Settings settings,
      @NotNull Bus bus,
      @NotNull ReportService reportService,
      @NotNull ReportsFormatter reportsFormatter,
      @NotNull SystemStateService systemStateService,
      @NotNull PermissionsService permissionsService
   ) {
      super(languageWrapper, settings, bus);
      Intrinsics.checkNotNullParameter(languageWrapper, "languageWrapper");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(reportService, "reportService");
      Intrinsics.checkNotNullParameter(reportsFormatter, "reportsFormatter");
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(permissionsService, "permissionsService");
      this.bus = bus;
      this.reportService = reportService;
      this.reportsFormatter = reportsFormatter;
      this.systemStateService = systemStateService;
      this.permissionsService = permissionsService;
   }

   @NotNull
   protected final SystemStateService getSystemStateService() {
      return this.systemStateService;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      FlowKt.launchIn(
         FlowKt.onEach(
            this.permissionsService.hasPermission(Permission.SERVICE_MANUFACTURER_REPORT), new ManufacturerReportModel.startSubscriptions$1(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.conflate(
               FlowKt.combine(
                  this.reportService.getManufacturerReportFlow(),
                  this.getLanguageFlow(),
                  this.getUnitFlow(),
                  this.systemStateService.getCurrentContext(),
                  new ManufacturerReportModel.startSubscriptions$2(null)
               )
            ),
            new ManufacturerReportModel.startSubscriptions$3(this, null)
         ),
         this.getScope()
      );
   }

   public static final CoroutineDispatcher access$getJavaFx(ManufacturerReportModel $this) {
      return $this.getJavaFx();
   }

   public static final ReportsFormatter access$getReportsFormatter$p(ManufacturerReportModel $this) {
      return $this.reportsFormatter;
   }

   @DebugMetadata(
      f = "ManufacturerReportModel.kt",
      l = 44,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.ManufacturerReportModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final ManufacturerReportModel this$0;

      startSubscriptions$1(ManufacturerReportModel $receiver, Continuation $completion) {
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
               boolean it = this.Z$0;
               CoroutineContext context = ManufacturerReportModel.access$getJavaFx(this.this$0);
               Function2 block = new ManufacturerReportModel.startSubscriptions$1.$1(this.this$0, it, null);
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
         ManufacturerReportModel.startSubscriptions$1 continuation = new ManufacturerReportModel.startSubscriptions$1(this.this$0, $completion);
         continuation.Z$0 = (Boolean)value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ManufacturerReportModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Nullable
      @Override
      public final Object invoke(Boolean p1, @Nullable Continuation<? super Unit> p2) {
         return this.invoke(p1.booleanValue(), p2);
      }

      @DebugMetadata(
         f = "ManufacturerReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.ManufacturerReportModel$startSubscriptions$1$1"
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
         final ManufacturerReportModel this$0;
         final boolean $it;

         $1(ManufacturerReportModel $receiver, boolean $it, Continuation $completion) {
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
                  this.this$0.getHasReportPermission().setValue(Boxing.boxBoolean(this.$it));
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ManufacturerReportModel.startSubscriptions$1.$1(this.this$0, this.$it, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ManufacturerReportModel.startSubscriptions$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "ManufacturerReportModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.ManufacturerReportModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00012\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "Lkotlin/Triple;",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
            "Lcom/bosch/ebike/diagnostic/common/common/language/BdLanguage;",
            "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
            "report",
            "language",
            "<anonymous parameter 2>",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
            "context"
      }
   )
   static final class startSubscriptions$2
      extends SuspendLambda
      implements Function5<ReportData, BdLanguage, UnitSystem, Context, Continuation<? super Triple<? extends ReportData, ? extends BdLanguage, ? extends Context>>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;

      startSubscriptions$2(Continuation $completion) {
         super(5, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ReportData report = (ReportData)this.L$0;
               BdLanguage language = (BdLanguage)this.L$1;
               Context context = (Context)this.L$2;
               return new Triple<>(report, language, context);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @NotNull ReportData p1,
         @NotNull BdLanguage p2,
         @NotNull UnitSystem p3,
         @NotNull Context p4,
         @Nullable Continuation<? super Triple<? extends ReportData, ? extends BdLanguage, ? extends Context>> p5
      ) {
         ManufacturerReportModel.startSubscriptions$2 continuation = new ManufacturerReportModel.startSubscriptions$2(p5);
         continuation.L$0 = p1;
         continuation.L$1 = p2;
         continuation.L$2 = p4;
         return continuation.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ManufacturerReportModel.kt",
      l = 53,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.ManufacturerReportModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lkotlin/Triple;",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
            "Lcom/bosch/ebike/diagnostic/common/common/language/BdLanguage;",
            "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;"
      }
   )
   static final class startSubscriptions$3
      extends SuspendLambda
      implements Function2<Triple<? extends ReportData, ? extends BdLanguage, ? extends Context>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ManufacturerReportModel this$0;

      startSubscriptions$3(ManufacturerReportModel $receiver, Continuation $completion) {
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
               Triple it = (Triple)this.L$0;
               DealerReportData data = ManufacturerReportModel.access$getReportsFormatter$p(this.this$0)
                  .formatManufacturerReport((ReportData)it.getFirst(), (Context)it.getThird());
               CoroutineContext context = ManufacturerReportModel.access$getJavaFx(this.this$0);
               Function2 block = new ManufacturerReportModel.startSubscriptions$3.$1(this.this$0, data, null);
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
         ManufacturerReportModel.startSubscriptions$3 continuation = new ManufacturerReportModel.startSubscriptions$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(
         @NotNull Triple<? extends ReportData, ? extends BdLanguage, ? extends Context> p1, @Nullable Continuation<? super Unit> p2
      ) {
         return ((ManufacturerReportModel.startSubscriptions$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "ManufacturerReportModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.report.ManufacturerReportModel$startSubscriptions$3$1"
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
         final ManufacturerReportModel this$0;
         final DealerReportData $data;

         $1(ManufacturerReportModel $receiver, DealerReportData $data, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
            this.$data = $data;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  this.this$0.getReportData().setValue(this.$data);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation<Unit>)(Object)new ManufacturerReportModel.startSubscriptions$3.$1(this.this$0, this.$data, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((ManufacturerReportModel.startSubscriptions$3.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
