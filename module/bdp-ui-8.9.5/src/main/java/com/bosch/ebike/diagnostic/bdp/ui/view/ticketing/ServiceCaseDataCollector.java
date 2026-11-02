package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.UserName;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctMeasurementModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.provider.UnitHint;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.formatter.ReportsFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.generator.JsonReportGenerator;
import com.bosch.ebike.diagnostic.bdp.ui.view.report.reportdata.DealerReportData;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileLoggedInUserDto;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BbpDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.BctDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Issues;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.NumberOfBcts;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.Methods.MapStatusToBctActionIssues;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.bosch.ebike.diagnostic.domain.reports.ReportData;
import com.bosch.ebike.diagnostic.domain.reports.ReportService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 C2\u00020\u0001:\u0001CB?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0014H\u0002J \u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\b\u0010 \u001a\u0004\u0018\u00010!H\u0002J9\u0010\"\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130#2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010$\u001a\u0004\u0018\u00010%H\u0002\u00a2\u0006\u0002\u0010&J\u001e\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J2\u0010*\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130#2\b\u0010 \u001a\u0004\u0018\u00010!2\u0006\u0010+\u001a\u00020%H\u0002J%\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00132\b\u0010+\u001a\u0004\u0018\u00010%H\u0002\u00a2\u0006\u0002\u0010-J6\u0010.\u001a \u0012\u0004\u0012\u00020\u0014\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130/0#2\u000e\u00100\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101H\u0002J.\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\u00104\u001a\u0004\u0018\u0001052\u000e\u00106\u001a\n\u0012\u0004\u0012\u000202\u0018\u000101H\u0002J\b\u00107\u001a\u0004\u0018\u00010\u0014J\u0018\u00108\u001a\b\u0012\u0004\u0012\u000202012\b\u00109\u001a\u0004\u0018\u00010!H\u0002J\\\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\b\u00104\u001a\u0004\u0018\u0001052\b\u0010 \u001a\u0004\u0018\u00010!2\u000e\u00106\u001a\n\u0012\u0004\u0012\u000202\u0018\u0001012\u0006\u0010;\u001a\u00020%2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010<\u001a\u0004\u0018\u00010=2\u0006\u0010>\u001a\u00020?H\u0002J\u001c\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010A\u001a\u00020BH\u0016R#\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R#\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00130\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006D",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/ServiceCaseDataCollector;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "reportService",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;",
         "reportsFormatter",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsFormatter;",
         "jsonGenerator",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/JsonReportGenerator;",
         "bctMeasurementModel",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/domain/reports/ReportService;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/formatter/ReportsFormatter;Lcom/bosch/ebike/diagnostic/bdp/ui/view/report/generator/JsonReportGenerator;Lcom/bosch/ebike/diagnostic/bdp/ui/bct/common/bct/BctMeasurementModel;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/service/GenerationService;)V",
         "bctBbpDataProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "",
         "",
         "",
         "getBctBbpDataProperty",
         "()Ljavafx/beans/property/ObjectProperty;",
         "dealerReportDataProperty",
         "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
         "isBctConnected",
         "Ljavafx/beans/property/BooleanProperty;",
         "metaDataProperty",
         "getMetaDataProperty",
         "determineUserName",
         "generateDischargeOrMeasurementResultMap",
         "bctStatusInfo",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "getBbpDischargeData",
         "Lkotlin/Pair;",
         "stateOfCharge",
         "",
         "(Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;Ljava/lang/Integer;)Lkotlin/Pair;",
         "getBbpJsonDetails",
         "bbpDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
         "getBbpMeasurementData",
         "capacity",
         "getBbpNominalCapacity",
         "(Ljava/lang/Integer;)Ljava/util/Map;",
         "getBctIssues",
         "",
         "issues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "getBctJsonDetails",
         "bctDetails",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
         "bctIssues",
         "getDealerReportJsonString",
         "loadBctTestIssues",
         "status",
         "mapBctDetails",
         "measuredCapacity",
         "accessToken",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/AccessToken;",
         "creationDate",
         "",
         "mapMetaData",
         "startSubscriptions",
         "",
         "Companion",
         "bdp-ui"
   }
)
@ExperimentalUnsignedTypes
public final class ServiceCaseDataCollector extends BdModel {
   @NotNull
   public static final ServiceCaseDataCollector.Companion Companion = new ServiceCaseDataCollector.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final ReportService reportService;
   @NotNull
   private final ReportsFormatter reportsFormatter;
   @NotNull
   private final JsonReportGenerator jsonGenerator;
   @NotNull
   private final BctMeasurementModel bctMeasurementModel;
   @NotNull
   private final Settings settings;
   @NotNull
   private final GenerationService generation;
   @NotNull
   private final ObjectProperty<Map<String, Object>> bctBbpDataProperty;
   @NotNull
   private final ObjectProperty<Map<String, Object>> metaDataProperty;
   @NotNull
   private final BooleanProperty isBctConnected;
   @NotNull
   private final ObjectProperty<ReportData> dealerReportDataProperty;
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceCaseDataCollector.class);

   @Inject
   public ServiceCaseDataCollector(
      @NotNull Bus bus,
      @NotNull ReportService reportService,
      @NotNull ReportsFormatter reportsFormatter,
      @NotNull JsonReportGenerator jsonGenerator,
      @NotNull BctMeasurementModel bctMeasurementModel,
      @NotNull Settings settings,
      @NotNull GenerationService generation
   ) {
      super();
      Intrinsics.checkNotNullParameter(bus, "bus");
      Intrinsics.checkNotNullParameter(reportService, "reportService");
      Intrinsics.checkNotNullParameter(reportsFormatter, "reportsFormatter");
      Intrinsics.checkNotNullParameter(jsonGenerator, "jsonGenerator");
      Intrinsics.checkNotNullParameter(bctMeasurementModel, "bctMeasurementModel");
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(generation, "generation");
      this.bus = bus;
      this.reportService = reportService;
      this.reportsFormatter = reportsFormatter;
      this.jsonGenerator = jsonGenerator;
      this.bctMeasurementModel = bctMeasurementModel;
      this.settings = settings;
      this.generation = generation;
      this.bctBbpDataProperty = new SimpleObjectProperty<>(MapsKt.emptyMap());
      this.metaDataProperty = new SimpleObjectProperty<>(MapsKt.emptyMap());
      this.isBctConnected = new SimpleBooleanProperty(false);
      this.dealerReportDataProperty = new SimpleObjectProperty<>();
   }

   @NotNull
   public final ObjectProperty<Map<String, Object>> getBctBbpDataProperty() {
      return this.bctBbpDataProperty;
   }

   @NotNull
   public final ObjectProperty<Map<String, Object>> getMetaDataProperty() {
      return this.metaDataProperty;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      Flow bctDetailsFlow = BusFlowKt.busFlow(this.bus, BctDetails.INSTANCE);
      Flow bctStatusFlow = FlowKt.distinctUntilChanged(BusFlowKt.busFlow(this.bus, Status.INSTANCE));
      Flow bctIssuesFlow = FlowKt.distinctUntilChanged(BusFlowKt.busFlow(this.bus, Issues.INSTANCE));
      Flow bbpDetailsFlow = BusFlowKt.busFlow(this.bus, BbpDetails.INSTANCE);
      Flow bctNumberFlow = BusFlowKt.busFlow(this.bus, NumberOfBcts.INSTANCE);
      Flow tokenFlow = BusFlowKt.busFlow(this.bus, AccessToken.INSTANCE);
      Flow measuredCapacityFlow = this.bctMeasurementModel.getCappedMeasuredCapacityFlow();
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(),
         null,
         null,
         new ServiceCaseDataCollector.startSubscriptions$1(
            bctDetailsFlow, bctStatusFlow, bctIssuesFlow, measuredCapacityFlow, bbpDetailsFlow, tokenFlow, bctNumberFlow, this, null
         ),
         3,
         null
      );
   }

   private final Map<String, Object> mapMetaData(long creationDate) {
      String userMail = this.bus.read(UserName.INSTANCE);
      String userLanguage = this.settings.get(Setting.Language).getLanguageTag();
      String userName = this.determineUserName();
      Pair[] metaDataPairs = new Pair[4];
      Pair metaDataPair;
      String metaDataValue = userMail;
      if (userMail == null) {
         metaDataValue = "";
      }

      metaDataPair = new Pair("userMail", metaDataValue);
      metaDataPairs[0] = metaDataPair;

      metaDataValue = userName;
      if (userName == null) {
         metaDataValue = "";
      }

      metaDataPair = new Pair("userName", metaDataValue);
      metaDataPairs[1] = metaDataPair;

      metaDataValue = userLanguage;
      if (userLanguage == null) {
         metaDataValue = "";
      }

      metaDataPair = new Pair("userLanguage", metaDataValue);
      metaDataPairs[2] = metaDataPair;
      metaDataPairs[3] = new Pair<>("creationDate", creationDate);
      return MapsKt.mapOf(metaDataPairs);
   }

   private final Map<String, Object> mapBctDetails(
      com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails bctDetails,
      BctStatusInfo bctStatusInfo,
      List<BctIssue> bctIssues,
      int measuredCapacity,
      com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails bbpDetails,
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken accessToken,
      long creationDate
   ) {
      Map capacityTesterData = new LinkedHashMap();
      Boolean isBctConnectedValue = this.isBctConnected.getValue();
      Intrinsics.checkNotNullExpressionValue(isBctConnectedValue, "isBctConnected.value");
      if (isBctConnectedValue) {
         capacityTesterData.put("generation", BikeGeneration.BES3.name());
         capacityTesterData.put("bct", this.getBctJsonDetails(bctDetails, bctIssues));
         capacityTesterData.put("battery1", this.getBbpJsonDetails(bbpDetails));
         Pair[] uuid = new Pair[]{
            this.getBbpMeasurementData(bctStatusInfo, measuredCapacity),
            this.getBbpDischargeData(bctStatusInfo, bbpDetails != null ? bbpDetails.getSoc() : null)
         };
         capacityTesterData.putAll(MapsKt.mapOf(uuid));
         if ((bctStatusInfo != null ? bctStatusInfo.getOperationStatus() : null) == BctOperationStatus.MEASUREMENT_FINISHED
            && !Strings.isNullOrEmpty(bbpDetails != null ? bbpDetails.getSerialNumber() : null)) {
            String uuidx = accessToken != null ? accessToken.getBoschUUID() : null;
            String checksum = ServiceCaseChecksumCalculator.calculateChecksum(
               uuidx, creationDate, bbpDetails != null ? bbpDetails.getSerialNumber() : null, measuredCapacity
            );
            if (checksum != null) {
               capacityTesterData.put("checksum", checksum);
            }
         }
      }

      return capacityTesterData;
   }

   private final Map<String, Object> getBctJsonDetails(com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails bctDetails, List<BctIssue> bctIssues) {
      Map bctJsonDetails;
      if (bctDetails == null) {
         bctJsonDetails = MapsKt.emptyMap();
      } else {
         Pair[] bctDetailPairs = new Pair[]{
            Companion.newValueField("partNumber", bctDetails.getPartNumber()),
            Companion.newValueField("productCode", bctDetails.getProductCode()),
            Companion.newValueField("productName", bctDetails.getProductName()),
            Companion.newValueField("serialNumber", bctDetails.getSerialNumber()),
            Companion.newValueField("hardwareVersion", bctDetails.getHwVersion()),
            Companion.newValueField("softwareVersion", bctDetails.getSwVersion()),
            this.getBctIssues(bctIssues)
         };
         bctJsonDetails = MapsKt.mapOf(bctDetailPairs);
      }

      return bctJsonDetails;
   }

   private final Map<String, Object> getBbpJsonDetails(com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails bbpDetails) {
      Map bbpJsonDetails;
      if (bbpDetails == null) {
         bbpJsonDetails = MapsKt.emptyMap();
      } else {
         Pair[] bbpDetailPairs = new Pair[]{
            Companion.newValueField("partNumber", bbpDetails.getPartNumber()),
            Companion.newValueField("productCode", bbpDetails.getProductCode()),
            Companion.newValueField("productName", bbpDetails.getProductName()),
            Companion.newValueField("serialNumber", bbpDetails.getSerialNumber()),
            Companion.newValueField("hardwareVersion", bbpDetails.getHwVersion()),
            Companion.newValueField("softwareVersion", bbpDetails.getSwVersion()),
            Companion.newValueField("bootloaderSoftwareVersion", bbpDetails.getBootloaderVersion()),
            Companion.newValueField("manufacturingDate", bbpDetails.getManufacturingDate()),
            new Pair<>("nominalCapacity", this.getBbpNominalCapacity(bbpDetails.getNominalCapacity())),
            Companion.newValueField("numberOfCumulatedChargeCycles", bbpDetails.getFullChargeCycles())
         };
         bbpJsonDetails = MapsKt.mapOf(bbpDetailPairs);
      }

      return bbpJsonDetails;
   }

   private final Map<String, Object> getBbpNominalCapacity(Integer capacity) {
      Pair[] nominalCapacityPairs = new Pair[]{new Pair<>("value", capacity), new Pair<>("unitHint", UnitHint.WATT_HOURS.getUnitString())};
      return MapsKt.mapOf(nominalCapacityPairs);
   }

   private final Pair<String, Map<String, Object>> getBbpMeasurementData(BctStatusInfo bctStatusInfo, int capacity) {
      BctOperationStatus operationStatus = bctStatusInfo != null ? bctStatusInfo.getOperationStatus() : null;
      Pair measurementData;
      if (BctOperationStatus.Companion.getMEASUREMENT_STATES().contains(operationStatus) && operationStatus != BctOperationStatus.DISCHARGE_RUNNING) {
         Pair[] measurementDataPairs = new Pair[2];
         Pair[] measuredCapacityPairs = new Pair[]{new Pair<>("value", capacity), new Pair<>("unitHint", UnitHint.WATT_HOURS.getUnitString())};
         measurementDataPairs[0] = new Pair<>("measuredCapacity", MapsKt.mapOf(measuredCapacityPairs));
         measurementDataPairs[1] = new Pair<>("result", this.generateDischargeOrMeasurementResultMap(bctStatusInfo));
         measurementData = new Pair<>("measurementData", MapsKt.mapOf(measurementDataPairs));
      } else {
         measurementData = new Pair<>("measurementData", MapsKt.emptyMap());
      }

      return measurementData;
   }

   private final Pair<String, Map<String, Object>> getBbpDischargeData(BctStatusInfo bctStatusInfo, Integer stateOfCharge) {
      BctOperationStatus operationStatus = bctStatusInfo != null ? bctStatusInfo.getOperationStatus() : null;
      Pair dischargeData;
      if (BctOperationStatus.Companion.getDISCHARGE_STATES().contains(operationStatus) && operationStatus != BctOperationStatus.DISCHARGE_RUNNING) {
         Pair[] dischargeDataPairs = new Pair[2];
         Pair[] stateOfChargePairs = new Pair[]{new Pair<>("value", stateOfCharge), new Pair<>("unitHint", UnitHint.PERCENT.getUnitString())};
         dischargeDataPairs[0] = new Pair<>("stateOfChargeAfterDischarge", MapsKt.mapOf(stateOfChargePairs));
         dischargeDataPairs[1] = new Pair<>("result", this.generateDischargeOrMeasurementResultMap(bctStatusInfo));
         dischargeData = new Pair<>("dischargeData", MapsKt.mapOf(dischargeDataPairs));
      } else {
         dischargeData = new Pair<>("dischargeData", MapsKt.emptyMap());
      }

      return dischargeData;
   }

   private final Map<String, String> generateDischargeOrMeasurementResultMap(BctStatusInfo bctStatusInfo) {
      List issues;
      Pair[] $this$forEach$iv;
      String operationStatusName;
      Pair operationStatusPair;
      label21: {
         issues = this.loadBctTestIssues(bctStatusInfo);
         $this$forEach$iv = new Pair[1];

         if (bctStatusInfo != null) {
            BctOperationStatus operationStatus = bctStatusInfo.getOperationStatus();
            if (operationStatus != null) {
               operationStatusName = operationStatus.name();
               break label21;
            }
         }

         operationStatusName = null;
      }

      operationStatusPair = new Pair("operationStatus", operationStatusName);
      $this$forEach$iv[0] = operationStatusPair;
      Map resultMap = MapsKt.mutableMapOf($this$forEach$iv);
      Iterable $this$forEach$ivx = issues;

      for (Object element$iv : $this$forEach$ivx) {
         BctIssue it = (BctIssue)element$iv;
         resultMap.put(it.getIssueId(), it.getDescription());
      }

      return resultMap;
   }

   private final Pair<String, Map<String, Object>[]> getBctIssues(List<BctIssue> issues) {
      List mappedIssuesRaw;
      if (issues != null) {
         Iterable $this$map$iv = issues;
         Iterable thisCollection$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : thisCollection$iv) {
            BctIssue issue = (BctIssue)item$iv$iv;
            Collection destination = destination$iv$iv;
            Pair[] issuePairs = new Pair[]{
               Companion.newValueField("issueId", issue.getIssueId()),
               Companion.newValueField("numberOfOccurrences", issue.getNoOccurrences()),
               Companion.newValueField("lastOccurrence", issue.getLastOccurrence())
            };
            destination.add(MapsKt.mapOf(issuePairs));
         }

         mappedIssuesRaw = (List)destination$iv$iv;
      } else {
         mappedIssuesRaw = null;
      }

      List mappedIssues = mappedIssuesRaw;
      Pair issuesPair;
      if (mappedIssues == null) {
         issuesPair = new Pair<>("issues", new Map[0]);
      } else {
         Collection $this$toTypedArray$iv = mappedIssues;
         Collection thisCollection$iv = $this$toTypedArray$iv;
         issuesPair = new Pair<>("issues", thisCollection$iv.toArray(new Map[0]));
      }

      return issuesPair;
   }

   private final List<BctIssue> loadBctTestIssues(BctStatusInfo status) {
      List issues;
      if (status == null) {
         issues = CollectionsKt.emptyList();
      } else {
         issues = this.bus
            .rpcSync(MapStatusToBctActionIssues.INSTANCE, status)
            .observeLeft(EitherUtils.log(LOGGER, "Could not fetch discharge/measurement issues for BCT service case attachment"))
            .orElse(CollectionsKt.emptyList());
         Intrinsics.checkNotNullExpressionValue(issues, "bus\n      .rpcSync(BctAd\u2026)\n      .orElse(listOf())");
         issues = issues;
      }

      return issues;
   }

   @Nullable
   public final String getDealerReportJsonString() {
      ReportData dealerReport = this.dealerReportDataProperty.getValue();
      String dealerReportJson;
      if (dealerReport != null) {
         DealerReportData formattedDealerReport = this.reportsFormatter.formatDealerReport(dealerReport, Context.IBD);
         dealerReportJson = this.jsonGenerator.generateDealerReport(formattedDealerReport);
      } else {
         dealerReportJson = null;
      }

      return dealerReportJson;
   }

   private final String determineUserName() {
      UserProfileData userProfileData = this.bus.read(Profile.INSTANCE);
      if (userProfileData != null && userProfileData.getIbd() != null) {
         IbdUserProfileLoggedInUserDto loggedInUser = userProfileData.getIbd().getLoggedInUser();
         String firstName = loggedInUser.component1();
         String lastName = loggedInUser.component2();
         String formatString = "%s %s";
         Object[] formatArgs = new Object[]{firstName, lastName};
         formatArgs = formatArgs;
         String fullName = String.format(formatString, Arrays.copyOf(formatArgs, formatArgs.length));
         Intrinsics.checkNotNullExpressionValue(fullName, "format(format, *args)");
         return fullName;
      } else {
         return null;
      }
   }

   public static final Map access$mapBctDetails(
      ServiceCaseDataCollector $this,
      com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails bctDetails,
      BctStatusInfo bctStatusInfo,
      List bctIssues,
      int measuredCapacity,
      com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails bbpDetails,
      com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken accessToken,
      long creationDate
   ) {
      return $this.mapBctDetails(bctDetails, bctStatusInfo, bctIssues, measuredCapacity, bbpDetails, accessToken, creationDate);
   }

   public static final Map access$mapMetaData(ServiceCaseDataCollector $this, long creationDate) {
      return $this.mapMetaData(creationDate);
   }

   public static final BooleanProperty access$isBctConnected$p(ServiceCaseDataCollector $this) {
      return $this.isBctConnected;
   }

   public static final ReportService access$getReportService$p(ServiceCaseDataCollector $this) {
      return $this.reportService;
   }

   public static final GenerationService access$getGeneration$p(ServiceCaseDataCollector $this) {
      return $this.generation;
   }

   public static final ObjectProperty access$getDealerReportDataProperty$p(ServiceCaseDataCollector $this) {
      return $this.dealerReportDataProperty;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J2\u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t0\u00072\u0006\u0010\n\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/ServiceCaseDataCollector$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "newValueField",
            "Lkotlin/Pair;",
            "",
            "",
            "fieldName",
            "fieldValue",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Pair<String, Map<String, Object>> newValueField(@NotNull String fieldName, @Nullable Object fieldValue) {
         Intrinsics.checkNotNullParameter(fieldName, "fieldName");
         return new Pair<>(fieldName, MapsKt.mapOf(new Pair<>("value", fieldValue)));
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "ServiceCaseDataCollector.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.ServiceCaseDataCollector$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Flow<com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails> $bctDetailsFlow;
      final Flow<BctStatusInfo> $bctStatusFlow;
      final Flow<List<BctIssue>> $bctIssuesFlow;
      final Flow<Integer> $measuredCapacityFlow;
      final Flow<com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails> $bbpDetailsFlow;
      final Flow<com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken> $tokenFlow;
      final Flow<Integer> $bctNumberFlow;
      final ServiceCaseDataCollector this$0;

      startSubscriptions$1(
         Flow $bctDetailsFlow,
         Flow $bctStatusFlow,
         Flow $bctIssuesFlow,
         Flow $measuredCapacityFlow,
         Flow $bbpDetailsFlow,
         Flow $tokenFlow,
         Flow $bctNumberFlow,
         ServiceCaseDataCollector $receiver,
         Continuation $completion
      ) {
         super(2, $completion);
         this.$bctDetailsFlow = $bctDetailsFlow;
         this.$bctStatusFlow = $bctStatusFlow;
         this.$bctIssuesFlow = $bctIssuesFlow;
         this.$measuredCapacityFlow = $measuredCapacityFlow;
         this.$bbpDetailsFlow = $bbpDetailsFlow;
         this.$tokenFlow = $tokenFlow;
         this.$bctNumberFlow = $bctNumberFlow;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               FlowKt.launchIn(
                  FlowKt.onEach(
                     FlowKt.conflate(
                        FlowKt.combine(
                           FlowKt.combine(
                              this.$bctDetailsFlow, this.$bctStatusFlow, this.$bctIssuesFlow, ServiceCaseDataCollector.startSubscriptions$1.$2.INSTANCE
                           ),
                           FlowKt.combine(
                              this.$measuredCapacityFlow, this.$bbpDetailsFlow, this.$tokenFlow, ServiceCaseDataCollector.startSubscriptions$1.$4.INSTANCE
                           ),
                           new ServiceCaseDataCollector.startSubscriptions$1.$5(this.this$0, null)
                        )
                     ),
                     new ServiceCaseDataCollector.startSubscriptions$1.$6(this.this$0, null)
                  ),
                  $this$launch
               );
               FlowKt.launchIn(FlowKt.onEach(this.$bctNumberFlow, new ServiceCaseDataCollector.startSubscriptions$1.$7(this.this$0, null)), $this$launch);
               FlowKt.launchIn(
                  FlowKt.onEach(
                     FlowKt.combine(
                        ServiceCaseDataCollector.access$getReportService$p(this.this$0).getDealerReportFlow(),
                        ServiceCaseDataCollector.access$getGeneration$p(this.this$0).getGeneration(),
                        new ServiceCaseDataCollector.startSubscriptions$1.$8(null)
                     ),
                     new ServiceCaseDataCollector.startSubscriptions$1.$9(this.this$0, null)
                  ),
                  $this$launch
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ServiceCaseDataCollector.startSubscriptions$1 continuation = new ServiceCaseDataCollector.startSubscriptions$1(
            this.$bctDetailsFlow,
            this.$bctStatusFlow,
            this.$bctIssuesFlow,
            this.$measuredCapacityFlow,
            this.$bbpDetailsFlow,
            this.$tokenFlow,
            this.$bctNumberFlow,
            this.this$0,
            $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((ServiceCaseDataCollector.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final Object invokeSuspend$lambda$0(
         com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails p0, BctStatusInfo p1, List p2, Continuation $completion
      ) {
         return new Triple<>(p0, p1, p2);
      }

      private static final Object invokeSuspend$lambda$1(
         int p0,
         com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails p1,
         com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken p2,
         Continuation $completion
      ) {
         return new Triple<>(Boxing.boxInt(p0), p1, p2);
      }

      public static final Object access$invokeSuspend$lambda$0(
         com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails p0, BctStatusInfo p1, List p2, Continuation $completion
      ) {
         return invokeSuspend$lambda$0(p0, p1, p2, $completion);
      }

      public static final Object access$invokeSuspend$lambda$1(
         int p0,
         com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails p1,
         com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken p2,
         Continuation $completion
      ) {
         return invokeSuspend$lambda$1(p0, p1, p2, $completion);
      }

      // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz (Triple-Konstruktor)
      static final class $2 extends kotlin.jvm.internal.AdaptedFunctionReference
         // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
         // Function4 waere kotlin.Function<Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
         implements kotlin.jvm.functions.Function4,
         kotlin.coroutines.jvm.internal.SuspendFunction {
         public static final ServiceCaseDataCollector.startSubscriptions$1.$2 INSTANCE = new ServiceCaseDataCollector.startSubscriptions$1.$2();

         $2() {
            super(4, kotlin.Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
         }

         public final Object invoke(
            com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails p0,
            BctStatusInfo p1,
            List<? extends BctIssue> p2,
            Continuation<
               ? super Triple<
                  ? extends com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails,
                  ? extends BctStatusInfo,
                  ? extends List<? extends BctIssue>>> $completion
         ) {
            return ServiceCaseDataCollector.startSubscriptions$1.access$invokeSuspend$lambda$0(p0, p1, p2, $completion);
         }

         // Bruecke wie im Bytecode
         @Override
         public Object invoke(Object p0, Object p1, Object p2, Object p3) {
            return this.invoke(
               (com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails)p0,
               (BctStatusInfo)p1,
               (List)p2,
               (Continuation)p3
            );
         }
      }

      // REKONSTRUIERT aus Bytecode: von Vineflower ausgelassene Kotlin-Funktionsreferenz (Triple-Konstruktor)
      static final class $4 extends kotlin.jvm.internal.AdaptedFunctionReference
         // Function4 roh: AdaptedFunctionReference erbt kotlin.Function bereits roh - mit parameterisiertem
         // Function4 waere kotlin.Function<Object> und kotlin.Function<> gleichzeitig geerbt (JLS 8.1.5).
         implements kotlin.jvm.functions.Function4,
         kotlin.coroutines.jvm.internal.SuspendFunction {
         public static final ServiceCaseDataCollector.startSubscriptions$1.$4 INSTANCE = new ServiceCaseDataCollector.startSubscriptions$1.$4();

         $4() {
            super(4, kotlin.Triple.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", 4);
         }

         public final Object invoke(
            int p0,
            com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails p1,
            com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken p2,
            Continuation<
               ? super Triple<
                  ? extends Integer,
                  ? extends com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails,
                  ? extends com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken>> $completion
         ) {
            return ServiceCaseDataCollector.startSubscriptions$1.access$invokeSuspend$lambda$1(p0, p1, p2, $completion);
         }

         // Bruecke wie im Bytecode
         @Override
         public Object invoke(Object p0, Object p1, Object p2, Object p3) {
            return this.invoke(
               ((Number)p0).intValue(),
               (com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails)p1,
               (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)p2,
               (Continuation)p3
            );
         }
      }

      @DebugMetadata(
         f = "ServiceCaseDataCollector.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.ServiceCaseDataCollector$startSubscriptions$1$5"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u00012$\u0010\u0005\u001a \u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\u00062\u001c\u0010\u000b\u001a\u0018\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0006H\u008a@",
         d2 = {
               "<anonymous>",
               "Lkotlin/Pair;",
               "",
               "",
               "",
               "f1",
               "Lkotlin/Triple;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetails;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
               "f2",
               "",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BbpDetails;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/AccessToken;"
         }
      )
      static final class $5
         extends SuspendLambda
         implements Function3<Triple<? extends com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails, ? extends BctStatusInfo, ? extends List<? extends BctIssue>>, Triple<? extends Integer, ? extends com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails, ? extends com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken>, Continuation<? super Pair<? extends Map<String, ? extends Object>, ? extends Map<String, ? extends Object>>>, Object> {
         int label;
         Object L$0;
         Object L$1;
         final ServiceCaseDataCollector this$0;

         $5(ServiceCaseDataCollector $receiver, Continuation $completion) {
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
                  Triple f1 = (Triple)this.L$0;
                  Triple f2 = (Triple)this.L$1;
                  long creationDate = Instant.now().getEpochSecond();
                  return new Pair<>(
                     ServiceCaseDataCollector.access$mapBctDetails(
                        this.this$0,
                        (com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails)f1.getFirst(),
                        (BctStatusInfo)f1.getSecond(),
                        (List)f1.getThird(),
                        ((Number)f2.getFirst()).intValue(),
                        (com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails)f2.getSecond(),
                        (com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken)f2.getThird(),
                        creationDate
                     ),
                     ServiceCaseDataCollector.access$mapMetaData(this.this$0, creationDate)
                  );
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @Nullable
         public final Object invoke(
            @NotNull Triple<
               ? extends com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetails,
               ? extends BctStatusInfo,
               ? extends List<? extends BctIssue>> p1,
            @NotNull Triple<
               ? extends Integer,
               ? extends com.bosch.ebike.diagnostic.domain.bct.api.data.BbpDetails,
               ? extends com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken> p2,
            @Nullable Continuation<? super Pair<? extends Map<String, ? extends Object>, ? extends Map<String, ? extends Object>>> p3
         ) {
            ServiceCaseDataCollector.startSubscriptions$1.$5 continuation = new ServiceCaseDataCollector.startSubscriptions$1.$5(this.this$0, p3);
            continuation.L$0 = p1;
            continuation.L$1 = p2;
            return continuation.invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "ServiceCaseDataCollector.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.ServiceCaseDataCollector$startSubscriptions$1$6"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "", "", ""}
      )
      static final class $6
         extends SuspendLambda
         implements Function2<Pair<? extends Map<String, ? extends Object>, ? extends Map<String, ? extends Object>>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final ServiceCaseDataCollector this$0;

         $6(ServiceCaseDataCollector $receiver, Continuation $completion) {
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
                  Pair it = (Pair)this.L$0;
                  this.this$0.getBctBbpDataProperty().setValue((Map<String, Object>)it.getFirst());
                  this.this$0.getMetaDataProperty().setValue((Map<String, Object>)it.getSecond());
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ServiceCaseDataCollector.startSubscriptions$1.$6 continuation = new ServiceCaseDataCollector.startSubscriptions$1.$6(this.this$0, $completion);
            continuation.L$0 = value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(
            @NotNull Pair<? extends Map<String, ? extends Object>, ? extends Map<String, ? extends Object>> p1, @Nullable Continuation<? super Unit> p2
         ) {
            return ((ServiceCaseDataCollector.startSubscriptions$1.$6)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "ServiceCaseDataCollector.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.ServiceCaseDataCollector$startSubscriptions$1$7"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", ""}
      )
      static final class $7 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final ServiceCaseDataCollector this$0;

         $7(ServiceCaseDataCollector $receiver, Continuation $completion) {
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
                  Integer it = (Integer)this.L$0;
                  BooleanProperty isBctConnectedProperty = ServiceCaseDataCollector.access$isBctConnected$p(this.this$0);
                  byte oneBctCount = 1;
                  isBctConnectedProperty.set(it != null && it == oneBctCount);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ServiceCaseDataCollector.startSubscriptions$1.$7 continuation = new ServiceCaseDataCollector.startSubscriptions$1.$7(this.this$0, $completion);
            continuation.L$0 = value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@Nullable Integer p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceCaseDataCollector.startSubscriptions$1.$7)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "ServiceCaseDataCollector.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.ServiceCaseDataCollector$startSubscriptions$1$8"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;",
               "reportData",
               "bikeGeneration",
               "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;"
         }
      )
      static final class $8 extends SuspendLambda implements Function3<ReportData, BikeGeneration, Continuation<? super ReportData>, Object> {
         int label;
         Object L$0;
         Object L$1;

         $8(Continuation $completion) {
            super(3, $completion);
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ReportData reportData = (ReportData)this.L$0;
                  BikeGeneration bikeGeneration = (BikeGeneration)this.L$1;
                  BikeGeneration generation = bikeGeneration;

                  return switch (ServiceCaseDataCollector$startSubscriptions$1$8$WhenMappings.$EnumSwitchMapping$0[generation.ordinal()]) {
                     case 1, 2 -> reportData;
                     case 3, 4 -> null;
                     default -> throw new NoWhenBranchMatchedException();
                  };
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @Nullable
         public final Object invoke(@NotNull ReportData p1, @NotNull BikeGeneration p2, @Nullable Continuation<? super ReportData> p3) {
            ServiceCaseDataCollector.startSubscriptions$1.$8 continuation = new ServiceCaseDataCollector.startSubscriptions$1.$8(p3);
            continuation.L$0 = p1;
            continuation.L$1 = p2;
            return continuation.invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "ServiceCaseDataCollector.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.ticketing.ServiceCaseDataCollector$startSubscriptions$1$9"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/reports/ReportData;"}
      )
      static final class $9 extends SuspendLambda implements Function2<ReportData, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final ServiceCaseDataCollector this$0;

         $9(ServiceCaseDataCollector $receiver, Continuation $completion) {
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
                  ReportData it = (ReportData)this.L$0;
                  ServiceCaseDataCollector.access$getDealerReportDataProperty$p(this.this$0).setValue(it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            ServiceCaseDataCollector.startSubscriptions$1.$9 continuation = new ServiceCaseDataCollector.startSubscriptions$1.$9(this.this$0, $completion);
            continuation.L$0 = value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@Nullable ReportData p1, @Nullable Continuation<? super Unit> p2) {
            return ((ServiceCaseDataCollector.startSubscriptions$1.$9)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
