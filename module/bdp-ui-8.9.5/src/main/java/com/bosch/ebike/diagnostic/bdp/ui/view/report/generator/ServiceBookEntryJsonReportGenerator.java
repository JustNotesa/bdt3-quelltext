package com.bosch.ebike.diagnostic.bdp.ui.view.report.generator;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.EntryType;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.BikeIdChangeReportDataCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.ComponentTestReportDataCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.CustomerReportDataCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.InspectionReportDataCollector;
import com.bosch.ebike.diagnostic.bdp.ui.reports.collectors.SoftwareUpdateReportDataCollector;
import com.google.inject.Inject;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/ServiceBookEntryJsonReportGenerator;",
         "",
         "componentTestReportDataCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/ComponentTestReportDataCollector;",
         "inspectionReportDataCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/InspectionReportDataCollector;",
         "softwareUpdateReportDataCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/SoftwareUpdateReportDataCollector;",
         "customerReportDataCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/CustomerReportDataCollector;",
         "bikeIdChangeReportDataCollector",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/BikeIdChangeReportDataCollector;",
         "(Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/ComponentTestReportDataCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/InspectionReportDataCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/SoftwareUpdateReportDataCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/CustomerReportDataCollector;Lcom/bosch/ebike/diagnostic/bdp/ui/reports/collectors/BikeIdChangeReportDataCollector;)V",
         "generateJson",
         "",
         "entry",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ServiceBookEntryJsonReportGenerator {
   @NotNull
   private final ComponentTestReportDataCollector componentTestReportDataCollector;
   @NotNull
   private final InspectionReportDataCollector inspectionReportDataCollector;
   @NotNull
   private final SoftwareUpdateReportDataCollector softwareUpdateReportDataCollector;
   @NotNull
   private final CustomerReportDataCollector customerReportDataCollector;
   @NotNull
   private final BikeIdChangeReportDataCollector bikeIdChangeReportDataCollector;

   @Inject
   public ServiceBookEntryJsonReportGenerator(
      @NotNull ComponentTestReportDataCollector componentTestReportDataCollector,
      @NotNull InspectionReportDataCollector inspectionReportDataCollector,
      @NotNull SoftwareUpdateReportDataCollector softwareUpdateReportDataCollector,
      @NotNull CustomerReportDataCollector customerReportDataCollector,
      @NotNull BikeIdChangeReportDataCollector bikeIdChangeReportDataCollector
   ) {
      super();
      Intrinsics.checkNotNullParameter(componentTestReportDataCollector, "componentTestReportDataCollector");
      Intrinsics.checkNotNullParameter(inspectionReportDataCollector, "inspectionReportDataCollector");
      Intrinsics.checkNotNullParameter(softwareUpdateReportDataCollector, "softwareUpdateReportDataCollector");
      Intrinsics.checkNotNullParameter(customerReportDataCollector, "customerReportDataCollector");
      Intrinsics.checkNotNullParameter(bikeIdChangeReportDataCollector, "bikeIdChangeReportDataCollector");
      this.componentTestReportDataCollector = componentTestReportDataCollector;
      this.inspectionReportDataCollector = inspectionReportDataCollector;
      this.softwareUpdateReportDataCollector = softwareUpdateReportDataCollector;
      this.customerReportDataCollector = customerReportDataCollector;
      this.bikeIdChangeReportDataCollector = bikeIdChangeReportDataCollector;
   }

   @Nullable
   public final String generateJson(@NotNull ServiceBookEntry entry) {
      Intrinsics.checkNotNullParameter(entry, "entry");

      return switch (ServiceBookEntryJsonReportGenerator.WhenMappings.$EnumSwitchMapping$0[entry.getEntryType().ordinal()]) {
         case 1 -> this.componentTestReportDataCollector.generateJson(entry);
         case 2 -> this.inspectionReportDataCollector.generateJson(entry);
         case 3 -> this.softwareUpdateReportDataCollector.generateJson(entry);
         case 4 -> this.customerReportDataCollector.generateJson(entry);
         case 5 -> this.bikeIdChangeReportDataCollector.generateJson(entry);
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[EntryType.values().length];
         enumSwitchMapping[EntryType.COMPONENT_TEST.ordinal()] = 1;
         enumSwitchMapping[EntryType.SERVICE_INSPECTION.ordinal()] = 2;
         enumSwitchMapping[EntryType.SOFTWARE_UPDATE.ordinal()] = 3;
         enumSwitchMapping[EntryType.CUSTOMER_REPORT.ordinal()] = 4;
         enumSwitchMapping[EntryType.BIKE_ID_CHANGE.ordinal()] = 5;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
