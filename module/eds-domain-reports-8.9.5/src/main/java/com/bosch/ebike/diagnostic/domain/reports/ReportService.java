package com.bosch.ebike.diagnostic.domain.reports;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailId;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroup;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.component.DiagnosticDetailsService;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeChartData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.AssistModeConfiguration;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.GeneralStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.data.RideStatisticsData;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsService;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002'(B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J.\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0010\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"0!H\u0002J6\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0\u001d2\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0\u001d2\u0010\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"0!H\u0002J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0011\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0014\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006)",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;",
         "",
         "systemDetails",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;",
         "details",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsService;",
         "overview",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsService;Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;)V",
         "customerReportFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "getCustomerReportFlow",
         "()Lkotlinx/coroutines/flow/Flow;",
         "customerReportFlow$delegate",
         "Lkotlin/Lazy;",
         "dealerReportFlow",
         "getDealerReportFlow",
         "dealerReportFlow$delegate",
         "manufacturerReportFlow",
         "getManufacturerReportFlow",
         "manufacturerReportFlow$delegate",
         "getFilteredComponentFlow",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportComponentData;",
         "component",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "content",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportContentDefinition;",
         "getFilteredDetailsGroups",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailsGroup;",
         "groups",
         "idFilterSet",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "getFilteredDetailsList",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "ids",
         "getGenericReportFlow",
         "AssistModes",
         "Statistics",
         "eds-domain-reports"
   }
)
public final class ReportService {
   @NotNull
   private final SystemDetailsService systemDetails;
   @NotNull
   private final DiagnosticDetailsService details;
   @NotNull
   private final DiagnosticOverviewService overview;
   @NotNull
   private final Lazy customerReportFlow$delegate;
   @NotNull
   private final Lazy dealerReportFlow$delegate;
   @NotNull
   private final Lazy manufacturerReportFlow$delegate;

   @Inject
   public ReportService(@NotNull SystemDetailsService systemDetails, @NotNull DiagnosticDetailsService details, @NotNull DiagnosticOverviewService overview) {
      super();
      Intrinsics.checkNotNullParameter(systemDetails, "systemDetails");
      Intrinsics.checkNotNullParameter(details, "details");
      Intrinsics.checkNotNullParameter(overview, "overview");
      this.systemDetails = systemDetails;
      this.details = details;
      this.overview = overview;
      this.customerReportFlow$delegate = LazyKt.lazy(new ReportService.customerReportFlow$2(this));
      this.dealerReportFlow$delegate = LazyKt.lazy(new ReportService.dealerReportFlow$2(this));
      this.manufacturerReportFlow$delegate = LazyKt.lazy(new ReportService.manufacturerReportFlow$2(this));
   }

   @NotNull
   public final Flow<ReportData> getCustomerReportFlow() {
      Lazy var1 = this.customerReportFlow$delegate;
      return (Flow<ReportData>)var1.getValue();
   }

   @NotNull
   public final Flow<ReportData> getDealerReportFlow() {
      Lazy var1 = this.dealerReportFlow$delegate;
      return (Flow<ReportData>)var1.getValue();
   }

   @NotNull
   public final Flow<ReportData> getManufacturerReportFlow() {
      Lazy var1 = this.manufacturerReportFlow$delegate;
      return (Flow<ReportData>)var1.getValue();
   }

   private final Flow<ReportData> getGenericReportFlow(ReportContentDefinition content) {
      Flow filteredSystemDetailsFlow = this.overview.getConfiguredComponents();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = filteredSystemDetailsFlow;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      filteredSystemDetailsFlow = new ReportService$getGenericReportFlow$$inlined$map$1($this$unsafeTransform$iv$iv, this, content);
      $i$f$map = 0;
      Flow filteredComponentsFlow = FlowKt.transformLatest(filteredSystemDetailsFlow, new ReportService$getGenericReportFlow$$inlined$flatMapLatest$1(null));
      Flow $this$map$iv = this.systemDetails.getSystemDetailsFlow();
      int $i$f$mapx = 0;
      Flow $this$unsafeTransform$iv$ivx = $this$map$iv;
      $i$f$unsafeFlow = 0;
      int $i$f$unsafeFlowx = 0;
      filteredSystemDetailsFlow = FlowKt.distinctUntilChanged(
         new ReportService$getGenericReportFlow$$inlined$map$2($this$unsafeTransform$iv$ivx, this, content)
      );
      Flow statisticsFlow = FlowKt.distinctUntilChanged(
         FlowKt.combine(
            this.systemDetails.getGeneralStatistics(),
            this.systemDetails.getRideStatistics(),
            new ReportService.getGenericReportFlow$statisticsFlow$1(this, null)
         )
      );
      $this$unsafeTransform$iv$iv = FlowKt.distinctUntilChanged(
         FlowKt.combine(
            this.systemDetails.getAssistModes(),
            this.systemDetails.getAssistModeChart(),
            this.systemDetails.getAssistModeConfiguration(),
            new ReportService.getGenericReportFlow$assistModeFlow$1(this, null)
         )
      );
      return FlowKt.distinctUntilChanged(
         FlowKt.combine(
            filteredSystemDetailsFlow,
            filteredComponentsFlow,
            statisticsFlow,
            $this$unsafeTransform$iv$iv,
            this.systemDetails.getDependencyList(),
            new ReportService.getGenericReportFlow$1(content, null)
         )
      );
   }

   private final Flow<ReportComponentData> getFilteredComponentFlow(DiagnosticOverviewComponent component, ReportContentDefinition content) {
      TYPE var10001 = component.getType().getType();
      Intrinsics.checkNotNullExpressionValue(var10001, "component.type.type");
      Set idFilterSet = content.getComponentContentIds(var10001);
      Flow $this$map$iv = this.details.getDetailsFlow(component);
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new ReportService$getFilteredComponentFlow$$inlined$map$1($this$unsafeTransform$iv$iv, component, this, idFilterSet);
   }

   private final List<DiagnosticDetailsGroup> getFilteredDetailsGroups(List<DiagnosticDetailsGroup> groups, Set<? extends DiagnosticDetailId<?>> idFilterSet) {
      Iterable $this$map$iv = groups;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         DiagnosticDetailsGroup it = (DiagnosticDetailsGroup)item$iv$iv;
         Collection var12 = destination$iv$iv;
         int $i$a$$map$ReportService$getFilteredDetailsGroups$1 = 0;
         var12.add(new DiagnosticDetailsGroup(it.getType(), this.getFilteredDetailsList(it.getDetails(), idFilterSet)));
      }

      return (List<DiagnosticDetailsGroup>)destination$iv$iv;
   }

   private final List<DiagnosticDetail<?>> getFilteredDetailsList(List<? extends DiagnosticDetail<?>> details, Set<? extends DiagnosticDetailId<?>> ids) {
      Iterable $this$filter$iv = details;
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         DiagnosticDetail it = (DiagnosticDetail)element$iv$iv;
         int $i$a$$filter$ReportService$getFilteredDetailsList$1 = 0;
         if (ids.contains(it.getDetail())) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<DiagnosticDetail<?>>)destination$iv$iv;
   }

   public static final Flow access$getFilteredComponentFlow(ReportService $this, DiagnosticOverviewComponent component, ReportContentDefinition content) {
      return $this.getFilteredComponentFlow(component, content);
   }

   public static final List access$getFilteredDetailsList(ReportService $this, List details, Set ids) {
      return $this.getFilteredDetailsList(details, ids);
   }

   public static final List access$getFilteredDetailsGroups(ReportService $this, List groups, Set idFilterSet) {
      return $this.getFilteredDetailsGroups(groups, idFilterSet);
   }

   public static final Flow access$getGenericReportFlow(ReportService $this, ReportContentDefinition content) {
      return $this.getGenericReportFlow(content);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService$AssistModes;",
            "",
            "assistModes",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
            "assistModeChart",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
            "assistModeConfiguration",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
            "(Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;Ljava/util/Set;Ljava/util/List;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;)V",
            "getAssistModeChart",
            "()Ljava/util/List;",
            "getAssistModeConfiguration",
            "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
            "getAssistModes",
            "()Ljava/util/Set;",
            "eds-domain-reports"
      }
   )
   public final class AssistModes {
      @NotNull
      private final Set<IbdAssistMode> assistModes;
      @NotNull
      private final List<AssistModeChartData> assistModeChart;
      @Nullable
      private final AssistModeConfiguration assistModeConfiguration;
      final ReportService this$0;

      public AssistModes(
         @NotNull ReportService this$0, @NotNull Set assistModes, @Nullable List assistModeChart, AssistModeConfiguration assistModeConfiguration
      ) {
         super();
         Intrinsics.checkNotNullParameter(assistModes, "assistModes");
         Intrinsics.checkNotNullParameter(assistModeChart, "assistModeChart");
         this.this$0 = this$0;
         this.assistModes = assistModes;
         this.assistModeChart = assistModeChart;
         this.assistModeConfiguration = assistModeConfiguration;
      }

      @NotNull
      public final Set<IbdAssistMode> getAssistModes() {
         return this.assistModes;
      }

      @NotNull
      public final List<AssistModeChartData> getAssistModeChart() {
         return this.assistModeChart;
      }

      @Nullable
      public final AssistModeConfiguration getAssistModeConfiguration() {
         return this.assistModeConfiguration;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService$Statistics;",
            "",
            "generalStatisticsData",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
            "rideStatisticsData",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
            "(Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;)V",
            "getGeneralStatisticsData",
            "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
            "getRideStatisticsData",
            "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;",
            "eds-domain-reports"
      }
   )
   public final class Statistics {
      @Nullable
      private final GeneralStatisticsData generalStatisticsData;
      @Nullable
      private final RideStatisticsData rideStatisticsData;
      final ReportService this$0;

      public Statistics(@Nullable ReportService this$0, @Nullable GeneralStatisticsData generalStatisticsData, RideStatisticsData rideStatisticsData) {
         this.this$0 = this$0;
         this.generalStatisticsData = generalStatisticsData;
         this.rideStatisticsData = rideStatisticsData;
      }

      @Nullable
      public final GeneralStatisticsData getGeneralStatisticsData() {
         return this.generalStatisticsData;
      }

      @Nullable
      public final RideStatisticsData getRideStatisticsData() {
         return this.rideStatisticsData;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/Flow;", "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;", "invoke"}
   )
   static final class customerReportFlow$2 extends Lambda implements Function0<Flow<? extends ReportData>> {
      final ReportService this$0;

      customerReportFlow$2(ReportService $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Flow<ReportData> invoke() {
         return ReportService.access$getGenericReportFlow(this.this$0, ReportContentDefinition.CustomerReportDefinition.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/Flow;", "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;", "invoke"}
   )
   static final class dealerReportFlow$2 extends Lambda implements Function0<Flow<? extends ReportData>> {
      final ReportService this$0;

      dealerReportFlow$2(ReportService $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Flow<ReportData> invoke() {
         return ReportService.access$getGenericReportFlow(this.this$0, ReportContentDefinition.DealerReportDefinition.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ReportService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.reports.ReportService$getGenericReportFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\u0010\u0007\u001a\u00060\bR\u00020\t2\n\u0010\n\u001a\u00060\u000bR\u00020\t2\u0010\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
            "systemDetails",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
            "components",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportComponentData;",
            "stats",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService$Statistics;",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;",
            "assistModes",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService$AssistModes;",
            "dependencies"
      }
   )
   static final class getGenericReportFlow$1
      extends SuspendLambda
      implements Function6<List<? extends DiagnosticDetail<?>>, List<? extends ReportComponentData>, ReportService.Statistics, ReportService.AssistModes, List<? extends DiagnosticDetail<?>>, Continuation<? super ReportData>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;
      final ReportContentDefinition $content;

      getGenericReportFlow$1(ReportContentDefinition $content, Continuation<? super ReportService.getGenericReportFlow$1> $completion) {
         super(6, $completion);
         this.$content = $content;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               List systemDetails = (List)this.L$0;
               List components = (List)this.L$1;
               ReportService.Statistics stats = (ReportService.Statistics)this.L$2;
               ReportService.AssistModes assistModes = (ReportService.AssistModes)this.L$3;
               List dependencies = (List)this.L$4;
               return new ReportData(
                  systemDetails,
                  components,
                  assistModes.getAssistModes(),
                  this.$content.getHasGeneralStatistics() ? stats.getGeneralStatisticsData() : null,
                  this.$content.getHasRideStatistics() ? stats.getRideStatisticsData() : null,
                  assistModes.getAssistModeChart(),
                  this.$content.getHasAssistModeConfiguration() ? assistModes.getAssistModeConfiguration() : null,
                  dependencies
               );
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @NotNull List<? extends DiagnosticDetail<?>> p1,
         @NotNull List<ReportComponentData> p2,
         @NotNull ReportService.Statistics p3,
         @NotNull ReportService.AssistModes p4,
         @NotNull List<? extends DiagnosticDetail<?>> p5,
         @Nullable Continuation<? super ReportData> p6
      ) {
         ReportService.getGenericReportFlow$1 var7 = new ReportService.getGenericReportFlow$1(this.$content, p6);
         var7.L$0 = p1;
         var7.L$1 = p2;
         var7.L$2 = p3;
         var7.L$3 = p4;
         var7.L$4 = p5;
         return var7.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ReportService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.reports.ReportService$getGenericReportFlow$assistModeFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00060\u0001R\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService$AssistModes;",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;",
            "assistModes",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
            "assistChart",
            "",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeChartData;",
            "assistConfig",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;"
      }
   )
   static final class getGenericReportFlow$assistModeFlow$1
      extends SuspendLambda
      implements Function4<Set<? extends IbdAssistMode>, List<? extends AssistModeChartData>, AssistModeConfiguration, Continuation<? super ReportService.AssistModes>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      final ReportService this$0;

      getGenericReportFlow$assistModeFlow$1(ReportService $receiver, Continuation<? super ReportService.getGenericReportFlow$assistModeFlow$1> $completion) {
         super(4, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Set assistModes = (Set)this.L$0;
               List assistChart = (List)this.L$1;
               AssistModeConfiguration assistConfig = (AssistModeConfiguration)this.L$2;
               return this.this$0.new AssistModes(this.this$0, assistModes, assistChart, assistConfig);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @NotNull Set<IbdAssistMode> p1,
         @NotNull List<? extends AssistModeChartData> p2,
         @Nullable AssistModeConfiguration p3,
         @Nullable Continuation<? super ReportService.AssistModes> p4
      ) {
         ReportService.getGenericReportFlow$assistModeFlow$1 var5 = new ReportService.getGenericReportFlow$assistModeFlow$1(this.this$0, p4);
         var5.L$0 = p1;
         var5.L$1 = p2;
         var5.L$2 = p3;
         return var5.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ReportService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.reports.ReportService$getGenericReportFlow$statisticsFlow$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00060\u0001R\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService$Statistics;",
            "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;",
            "generalStats",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/GeneralStatisticsData;",
            "rideStats",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/RideStatisticsData;"
      }
   )
   static final class getGenericReportFlow$statisticsFlow$1
      extends SuspendLambda
      implements Function3<GeneralStatisticsData, RideStatisticsData, Continuation<? super ReportService.Statistics>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final ReportService this$0;

      getGenericReportFlow$statisticsFlow$1(ReportService $receiver, Continuation<? super ReportService.getGenericReportFlow$statisticsFlow$1> $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               GeneralStatisticsData generalStats = (GeneralStatisticsData)this.L$0;
               RideStatisticsData rideStats = (RideStatisticsData)this.L$1;
               return this.this$0.new Statistics(this.this$0, generalStats, rideStats);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable GeneralStatisticsData p1, @Nullable RideStatisticsData p2, @Nullable Continuation<? super ReportService.Statistics> p3
      ) {
         ReportService.getGenericReportFlow$statisticsFlow$1 var4 = new ReportService.getGenericReportFlow$statisticsFlow$1(this.this$0, p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lkotlinx/coroutines/flow/Flow;", "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;", "invoke"}
   )
   static final class manufacturerReportFlow$2 extends Lambda implements Function0<Flow<? extends ReportData>> {
      final ReportService this$0;

      manufacturerReportFlow$2(ReportService $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Flow<ReportData> invoke() {
         return ReportService.access$getGenericReportFlow(this.this$0, ReportContentDefinition.ManufacturerReportDefinition.INSTANCE);
      }
   }
}
