package com.bosch.ebike.diagnostic.feature.diagnostic;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.ServicesInitializer;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.component.DiagnosticDetailsService;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.component.DiagnosticDetailsSourceBes2;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.component.DiagnosticDetailsSourceBes3;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsService;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes2;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.system.SystemDetailsSourceBes3;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewService;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes2;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewSourceBes3;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BO\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/DiagnosticServices;",
         "Lcom/bosch/ebike/diagnostic/common/service/ServicesInitializer;",
         "overview",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;",
         "bes2Overview",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes2;",
         "bes3Overview",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes3;",
         "details",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsService;",
         "bes2Details",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes2;",
         "bes3Details",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes3;",
         "system",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;",
         "bes2System",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes2;",
         "bes3System",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes3;",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewService;Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes2;Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewSourceBes3;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsService;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes2;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/component/DiagnosticDetailsSourceBes3;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsService;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes2;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/system/SystemDetailsSourceBes3;)V",
         "bdp-feature"
   }
)
public final class DiagnosticServices extends ServicesInitializer {
   @Inject
   public DiagnosticServices(
      @NotNull DiagnosticOverviewService overview,
      @NotNull DiagnosticOverviewSourceBes2 bes2Overview,
      @NotNull DiagnosticOverviewSourceBes3 bes3Overview,
      @NotNull DiagnosticDetailsService details,
      @NotNull DiagnosticDetailsSourceBes2 bes2Details,
      @NotNull DiagnosticDetailsSourceBes3 bes3Details,
      @NotNull SystemDetailsService system,
      @NotNull SystemDetailsSourceBes2 bes2System,
      @NotNull SystemDetailsSourceBes3 bes3System
   ) {
      Intrinsics.checkNotNullParameter(overview, "overview");
      Intrinsics.checkNotNullParameter(bes2Overview, "bes2Overview");
      Intrinsics.checkNotNullParameter(bes3Overview, "bes3Overview");
      Intrinsics.checkNotNullParameter(details, "details");
      Intrinsics.checkNotNullParameter(bes2Details, "bes2Details");
      Intrinsics.checkNotNullParameter(bes3Details, "bes3Details");
      Intrinsics.checkNotNullParameter(system, "system");
      Intrinsics.checkNotNullParameter(bes2System, "bes2System");
      Intrinsics.checkNotNullParameter(bes3System, "bes3System");
      AbstractService[] var10 = new AbstractService[]{overview, bes2Overview, bes3Overview, details, bes2Details, bes3Details, system, bes2System, bes3System};
      super(CollectionsKt.listOf(var10));
   }
}
