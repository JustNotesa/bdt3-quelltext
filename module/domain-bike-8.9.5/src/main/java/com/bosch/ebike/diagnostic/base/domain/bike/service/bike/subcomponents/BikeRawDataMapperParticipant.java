package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BikeRawDataMapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BikeRawDataMapper.Methods.GetBikeRawDataMap;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BleDevice.BleDeviceDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ble.BoschBleDevice.BoschBleDeviceDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.IbdAssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssueMetaData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.IssueMetaData;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty1;
import kotlin.reflect.full.KClasses;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0014J \u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0013\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u0012H\u0002J \u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00120\u0016J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\u00a2\u0006\u0002\b\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u001a2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u001e\u0010!\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00122\u0006\u0010\"\u001a\u00020#H\u0002J*\u0010$\u001a\u001c\u0012\u0004\u0012\u00020\u0013\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00120\u00122\u0006\u0010\u001c\u001a\u00020\u001dH\u0002JY\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0012\"\u0004\b\u0000\u0010&2\u0006\u0010'\u001a\u0002H&2\u0016\u0010(\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H&\u0012\u0002\b\u00030\u00050\u00042\u0016\u0010)\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030+\u0012\u0004\u0012\u00020,0*H\u0002\u00a2\u0006\u0002\u0010-R+\u0010\u0003\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u0006\u0012\u0002\b\u00030\u00050\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR+\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\f\u0012\u0002\b\u00030\u00050\u00048BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\r\u0010\b\u00a8\u0006/",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/BikeRawDataMapperParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant;",
         "()V",
         "baseBleDataPointAccessors",
         "",
         "Lkotlin/reflect/KProperty1;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints;",
         "getBaseBleDataPointAccessors",
         "()Ljava/util/Collection;",
         "baseBleDataPointAccessors$delegate",
         "Lkotlin/Lazy;",
         "boschBleDataPointAccessors",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints;",
         "getBoschBleDataPointAccessors",
         "boschBleDataPointAccessors$delegate",
         "doInit",
         "",
         "getAssistModeStatistics",
         "",
         "",
         "",
         "getBikeRawDataMap",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "getIssuesForComponent",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "component",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "getIssuesForComponent$domain_bike",
         "getIssuesFromBikeLiveBlocking",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "getMapOfDataPointsForBleDevice",
         "bleDevice",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
         "getMapOfDataPointsForComponent",
         "readByAccessors",
         "T",
         "dps",
         "accessors",
         "dpFilter",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "",
         "(Ljava/lang/Object;Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Map;",
         "Companion",
         "domain-bike"
   }
)
@ExperimentalUnsignedTypes
public final class BikeRawDataMapperParticipant extends AbstractParticipant {
   @NotNull
   public static final BikeRawDataMapperParticipant.Companion Companion = new BikeRawDataMapperParticipant.Companion(null);
   @NotNull
   private final Lazy baseBleDataPointAccessors$delegate = LazyKt.lazy(BikeRawDataMapperParticipant.baseBleDataPointAccessors$2.INSTANCE);
   @NotNull
   private final Lazy boschBleDataPointAccessors$delegate = LazyKt.lazy(BikeRawDataMapperParticipant.boschBleDataPointAccessors$2.INSTANCE);
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeRawDataMapperParticipant.class);
   @NotNull
   public static final String ISSUES = "issues";
   @NotNull
   public static final String DRIVE_UNIT_ASSIST_MODE_STATISTICS = "assistModeStatistics";
   @NotNull
   public static final String ASSIST_MODE_STATISTICS_DISTANCE_DRIVEN = "distanceDriven";
   @NotNull
   public static final String ASSIST_MODE_STATISTICS_ENERGY_CONSUMED = "energyConsumed";
   public static final long ISSUE_READ_TIMEOUT = 10000L;

   public BikeRawDataMapperParticipant() {
      super(BikeRawDataMapper.INSTANCE, CollectionsKt.emptyList());
   }

   @Override
   protected void doInit() {
      this.registerMethod(GetBikeRawDataMap.INSTANCE, new BikeRawDataMapperParticipant.doInit$1(this));
   }

   @NotNull
   public final Either<ErrorResult, Map<String, Object>> getBikeRawDataMap() {
      Either connectedComponentsResult = this.getBus().rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInApplication());
      if (connectedComponentsResult.isLeft()) {
         Either leftResult = Either.left(connectedComponentsResult.getLeft());
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(connectedComponentsResult.left)");
         return leftResult;
      }

      List rawList = (List)connectedComponentsResult.getRight();
      Intrinsics.checkNotNullExpressionValue(rawList, "connectedComponentsResult.right");
      Sequence bikeRawDataMap = SequencesKt.map(
         SequencesKt.flatMapIterable(
            SequencesKt.map(CollectionsKt.asSequence(rawList), new BikeRawDataMapperParticipant.getBikeRawDataMap$bikeRawDataMap$1(this)),
            BikeRawDataMapperParticipant.getBikeRawDataMap$bikeRawDataMap$2.INSTANCE
         ),
         BikeRawDataMapperParticipant.getBikeRawDataMap$bikeRawDataMap$3.INSTANCE
      );
      rawList = this.getBus().read(RemoteControl.INSTANCE.getDataPoints().getBleDevices());
      if (rawList == null) {
         rawList = CollectionsKt.emptyList();
      }

      List bleDevices = rawList;
      Sequence bleDataMap = SequencesKt.map(CollectionsKt.asSequence(bleDevices), new BikeRawDataMapperParticipant.getBikeRawDataMap$bleDataMap$1(this));
      Either rightResult = Either.right(MapsKt.toMap(SequencesKt.plus(bikeRawDataMap, bleDataMap)));
      Intrinsics.checkNotNullExpressionValue(rightResult, "right((bikeRawDataMap + bleDataMap).toMap())");
      return rightResult;
   }

   private final Collection<KProperty1<BleDeviceDataPoints, ?>> getBaseBleDataPointAccessors() {
      Lazy lazyDelegate = this.baseBleDataPointAccessors$delegate;
      return (Collection<KProperty1<BleDeviceDataPoints, ?>>)lazyDelegate.getValue();
   }

   private final Collection<KProperty1<BoschBleDeviceDataPoints, ?>> getBoschBleDataPointAccessors() {
      Lazy lazyDelegate = this.boschBleDataPointAccessors$delegate;
      return (Collection<KProperty1<BoschBleDeviceDataPoints, ?>>)lazyDelegate.getValue();
   }

   private final Map<String, Object> getMapOfDataPointsForBleDevice(BleDevice bleDevice) {
      DataPoint[] dpFilter = new DataPoint[]{
         bleDevice.getDataPoints().getReadingDataFromDevice(), bleDevice.getDataPoints().getRuntimeStates(), bleDevice.getDataPoints().getTypeVariant()
      };
      Set filteredDps = SetsKt.setOf(dpFilter);
      Function1 dpFilterx = new BikeRawDataMapperParticipant.getMapOfDataPointsForBleDevice$dpFilter$1(filteredDps);
      return bleDevice instanceof BoschBleDevice
         ? this.readByAccessors(((BoschBleDevice)bleDevice).getDataPoints(), this.getBoschBleDataPointAccessors(), dpFilterx)
         : this.readByAccessors(bleDevice.getDataPoints(), this.getBaseBleDataPointAccessors(), dpFilterx);
   }

   private final <T> Map<String, Object> readByAccessors(
      T dps, Collection<? extends KProperty1<T, ?>> accessors, Function1<? super DataPoint<?>, Boolean> dpFilter
   ) {
      return MapsKt.toMap(
         SequencesKt.map(
            SequencesKt.filter(
               SequencesKt.mapNotNull(
                  SequencesKt.map(
                     CollectionsKt.asSequence(accessors),
                     (Function1<? super KProperty1<T, ?>, ? extends Pair<? extends String, ? extends Object>>)(Object)(
                        new BikeRawDataMapperParticipant.readByAccessors$1<>(dps)
                     )
                  ),
                  BikeRawDataMapperParticipant.readByAccessors$2.INSTANCE
               ),
               new BikeRawDataMapperParticipant.readByAccessors$3(dpFilter)
            ),
            new BikeRawDataMapperParticipant.readByAccessors$4(this)
         )
      );
   }

   private final Map<String, Map<String, Object>> getMapOfDataPointsForComponent(Component component) {
      Map componentDataPointsMap = new LinkedHashMap();
      Set dps = this.getBus().rpcSync(component.getMethods().getGetAllDatapoints()).orElse(SetsKt.emptySet());
      Intrinsics.checkNotNullExpressionValue(dps, "dps");
      Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(dps);
      Sequence bikeDataPointSequence = SequencesKt.filter(
         $this$filterIsInstance$iv, BikeRawDataMapperParticipant$getMapOfDataPointsForComponent$$inlined$filterIsInstance$1.INSTANCE
      );
      Intrinsics.checkNotNull(
         bikeDataPointSequence, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      Map dataPointsMap = MapsKt.toMap(
         SequencesKt.filter(
            SequencesKt.map(bikeDataPointSequence, new BikeRawDataMapperParticipant.getMapOfDataPointsForComponent$dataPointsMap$1(this, component)),
            BikeRawDataMapperParticipant.getMapOfDataPointsForComponent$dataPointsMap$2.INSTANCE
         ),
         new LinkedHashMap()
      );
      List issues = this.getIssuesForComponent$domain_bike(component);
      dataPointsMap.put("issues", issues);
      if (Intrinsics.areEqual(DriveUnit.INSTANCE.getIdentifier(), component.getIdentifier())) {
         Map assistModeStats = this.getAssistModeStatistics();
         dataPointsMap.put("assistModeStatistics", assistModeStats);
      }

      componentDataPointsMap.put(component.getIdentifier(), dataPointsMap);
      return componentDataPointsMap;
   }

   @NotNull
   public final List<IssueMetaData> getIssuesForComponent$domain_bike(@NotNull Component component) {
      Intrinsics.checkNotNullParameter(component, "component");
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      List issueList;
      if ((currentRole != null ? currentRole.isOem() : false) && Intrinsics.areEqual(this.getBus().read(component.getDataPoints().getIssuesReadOut()), true)) {
         issueList = this.getBus().read(component.getDataPoints().getIssues());
         if (issueList == null) {
            issueList = this.getIssuesFromBikeLiveBlocking(component);
         }
      } else {
         issueList = this.getIssuesFromBikeLiveBlocking(component);
      }

      List issues = issueList;
      issueList = (List)issues.stream().map(x$0 -> BikeRawDataMapperParticipant.getIssuesForComponent$lambda$0((BikeComponentIssue)x$0)).collect(Collectors.toList());
      Intrinsics.checkNotNullExpressionValue(issueList, "issues.stream().map { ob\u2026lect(Collectors.toList())");
      return issueList;
   }

   private final List<BikeComponentIssue> getIssuesFromBikeLiveBlocking(Component component) {
      CompletableFuture issuesFuture = this.getBus()
         .rpcAsyncNative(component.getMethods().getGetIssuesForRole(), IssueRole.BOSCH)
         .thenCompose(x$0 -> BikeRawDataMapperParticipant.getIssuesFromBikeLiveBlocking$lambda$2(this, component, (Either)x$0));

      List bikeComponentIssues;
      try {
         Object bikeComponentIssuesRaw = ((Either)get$sneaky(issuesFuture, 10000L, TimeUnit.MILLISECONDS))
            .observeLeft(EitherUtils.log(LOGGER, "Error getting issues"))
            .orElse(CollectionsKt.emptyList());
         Intrinsics.checkNotNullExpressionValue(bikeComponentIssuesRaw, "{\n      issuesFuture\n   \u2026  .orElse(listOf())\n    }");
         bikeComponentIssues = (List)bikeComponentIssuesRaw;
      } catch (InterruptedException e) {
         LOGGER.warn("Interrupted getting issues", e);
         Thread.currentThread().interrupt();
         bikeComponentIssues = CollectionsKt.emptyList();
      }

      return bikeComponentIssues;
   }

   // Kotlin kennt keine geprüften Ausnahmen: ExecutionException/TimeoutException laufen unverändert durch (wie im Bytecode)
   private static Object get$sneaky(CompletableFuture future, long timeout, TimeUnit unit) throws InterruptedException {
      try {
         return future.get(timeout, unit);
      } catch (java.util.concurrent.ExecutionException | java.util.concurrent.TimeoutException e) {
         throw BikeRawDataMapperParticipant.<RuntimeException>sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private final Map<String, Map<String, Integer>> getAssistModeStatistics() {
      Set assistModeStatsRaw = this.getBus().read(DriveUnit.INSTANCE.getDataPoints().getAssistModesInformation());
      if (assistModeStatsRaw == null) {
         assistModeStatsRaw = SetsKt.emptySet();
      }

      Set assistModeStats = assistModeStatsRaw;
      Map assistModeToStats = new LinkedHashMap();
      Iterable $this$forEach$iv = assistModeStats;

      for (Object element$iv : $this$forEach$iv) {
         IbdAssistMode it = (IbdAssistMode)element$iv;
         Pair[] statPairs = new Pair[]{TuplesKt.to("distanceDriven", it.getDistanceDriven()), TuplesKt.to("energyConsumed", it.getEnergyConsumed())};
         Map stats = MapsKt.mapOf(statPairs);
         assistModeToStats.put(it.getId(), stats);
      }

      return assistModeToStats;
   }

   private static final BikeComponentIssueMetaData getIssuesForComponent$lambda$0(BikeComponentIssue obj) {
      Intrinsics.checkNotNullParameter(obj, "obj");
      return obj.getMetaData();
   }

   private static final CompletableFuture getIssuesFromBikeLiveBlocking$lambda$2$lambda$1(
      BikeRawDataMapperParticipant this$0, Component $component, ErrorResult it
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($component, "$component");
      return this$0.getBus().rpcAsyncNative($component.getMethods().getGetIssuesForRole(), IssueRole.OEM);
   }

   private static final CompletionStage getIssuesFromBikeLiveBlocking$lambda$2(BikeRawDataMapperParticipant this$0, Component $component, Either it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($component, "$component");
      return it.orElseTryAsync(x$0 -> BikeRawDataMapperParticipant.getIssuesFromBikeLiveBlocking$lambda$2$lambda$1(this$0, $component, (ErrorResult)x$0));
   }

   public static final Map access$getMapOfDataPointsForComponent(BikeRawDataMapperParticipant $this, Component component) {
      return $this.getMapOfDataPointsForComponent(component);
   }

   public static final Map access$getMapOfDataPointsForBleDevice(BikeRawDataMapperParticipant $this, BleDevice bleDevice) {
      return $this.getMapOfDataPointsForBleDevice(bleDevice);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/BikeRawDataMapperParticipant$Companion;",
            "",
            "()V",
            "ASSIST_MODE_STATISTICS_DISTANCE_DRIVEN",
            "",
            "ASSIST_MODE_STATISTICS_ENERGY_CONSUMED",
            "DRIVE_UNIT_ASSIST_MODE_STATISTICS",
            "ISSUES",
            "ISSUE_READ_TIMEOUT",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "domain-bike"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlin/reflect/KProperty1;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice$BleDeviceDataPoints;",
            "invoke"
      }
   )
   static final class baseBleDataPointAccessors$2
      extends Lambda<Collection<? extends KProperty1<BleDeviceDataPoints, ?>>>
      implements Function0<Collection<? extends KProperty1<BleDeviceDataPoints, ?>>> {
      public static final BikeRawDataMapperParticipant.baseBleDataPointAccessors$2 INSTANCE = new BikeRawDataMapperParticipant.baseBleDataPointAccessors$2();

      baseBleDataPointAccessors$2() {
         super(0);
      }

      @NotNull
      public final Collection<KProperty1<BleDeviceDataPoints, ?>> invoke() {
         return KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(BleDeviceDataPoints.class));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u0003\u0012\u0002\b\u00030\u00020\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlin/reflect/KProperty1;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BoschBleDevice$BoschBleDeviceDataPoints;",
            "invoke"
      }
   )
   static final class boschBleDataPointAccessors$2
      extends Lambda<Collection<? extends KProperty1<BoschBleDeviceDataPoints, ?>>>
      implements Function0<Collection<? extends KProperty1<BoschBleDeviceDataPoints, ?>>> {
      public static final BikeRawDataMapperParticipant.boschBleDataPointAccessors$2 INSTANCE = new BikeRawDataMapperParticipant.boschBleDataPointAccessors$2();

      boschBleDataPointAccessors$2() {
         super(0);
      }

      @NotNull
      public final Collection<KProperty1<BoschBleDeviceDataPoints, ?>> invoke() {
         return KClasses.getMemberProperties(Reflection.getOrCreateKotlinClass(BoschBleDeviceDataPoints.class));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\n\u00a2\u0006\u0004\b\b\u0010\t",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "",
            "",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1
      extends Lambda<Either<ErrorResult, Map<String, ? extends Object>>>
      implements Function1<Object, Either<ErrorResult, Map<String, ? extends Object>>> {
      final BikeRawDataMapperParticipant this$0;

      doInit$1(BikeRawDataMapperParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Map<String, Object>> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.getBikeRawDataMap();
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Either<ErrorResult, Map<String, ? extends Object>> invoke(Object p1) {
         return (Either<ErrorResult, Map<String, ? extends Object>>)(Object)this.invoke((Unit)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {"<anonymous>", "", "", "", "component", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;", "invoke"}
   )
   static final class getBikeRawDataMap$bikeRawDataMap$1
      extends Lambda<Map<String, ? extends Map<String, ? extends Object>>>
      implements Function1<Component, Map<String, ? extends Map<String, ? extends Object>>> {
      final BikeRawDataMapperParticipant this$0;

      getBikeRawDataMap$bikeRawDataMap$1(BikeRawDataMapperParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Map<String, Map<String, Object>> invoke(@NotNull Component component) {
         Intrinsics.checkNotNullParameter(component, "component");
         return BikeRawDataMapperParticipant.access$getMapOfDataPointsForComponent(this.this$0, component);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\"\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u00020\u00012 \u0010\u0006\u001a\u001c\u0012\u0004\u0012\u00020\u0003\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00040\u0004H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {"<anonymous>", "", "", "", "", "", "m", "invoke"}
   )
   static final class getBikeRawDataMap$bikeRawDataMap$2
      extends Lambda<Set<? extends Entry<? extends String, ? extends Map<String, ? extends Object>>>>
      implements Function1<Map<String, ? extends Map<String, ? extends Object>>, Set<? extends Entry<? extends String, ? extends Map<String, ? extends Object>>>> {
      public static final BikeRawDataMapperParticipant.getBikeRawDataMap$bikeRawDataMap$2 INSTANCE = new BikeRawDataMapperParticipant.getBikeRawDataMap$bikeRawDataMap$2();

      getBikeRawDataMap$bikeRawDataMap$2() {
         super(1);
      }

      @NotNull
      public final Set<Entry<String, Map<String, Object>>> invoke(@NotNull Map<String, ? extends Map<String, ? extends Object>> m) {
         Intrinsics.checkNotNullParameter(m, "m");
         return (Set)m.entrySet();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010&\n\u0000\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00012 \u0010\u0005\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "", "it", "", "invoke"}
   )
   static final class getBikeRawDataMap$bikeRawDataMap$3
      extends Lambda<Pair<? extends String, ? extends Map<String, ? extends Object>>>
      implements Function1<Object, Pair<? extends String, ? extends Map<String, ? extends Object>>> {
      public static final BikeRawDataMapperParticipant.getBikeRawDataMap$bikeRawDataMap$3 INSTANCE = new BikeRawDataMapperParticipant.getBikeRawDataMap$bikeRawDataMap$3();

      getBikeRawDataMap$bikeRawDataMap$3() {
         super(1);
      }

      @NotNull
      public final Pair<String, Map<String, Object>> invoke(@NotNull Entry<String, ? extends Map<String, ? extends Object>> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return TuplesKt.to((String)it.getKey(), (Map<String, Object>)it.getValue());
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Pair<? extends String, ? extends Map<String, ? extends Object>> invoke(Object p1) {
         return (Pair<? extends String, ? extends Map<String, ? extends Object>>)(Object)this.invoke((Entry<String, ? extends Map<String, ? extends Object>>)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lkotlin/Pair;",
            "",
            "",
            "",
            "bleDevice",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ble/BleDevice;",
            "invoke"
      }
   )
   static final class getBikeRawDataMap$bleDataMap$1
      extends Lambda<Pair<? extends String, ? extends Map<String, ? extends Object>>>
      implements Function1<BleDevice, Pair<? extends String, ? extends Map<String, ? extends Object>>> {
      final BikeRawDataMapperParticipant this$0;

      getBikeRawDataMap$bleDataMap$1(BikeRawDataMapperParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Pair<String, Map<String, Object>> invoke(@NotNull BleDevice bleDevice) {
         Intrinsics.checkNotNullParameter(bleDevice, "bleDevice");
         return TuplesKt.to("BleDevice" + bleDevice.getId(), BikeRawDataMapperParticipant.access$getMapOfDataPointsForBleDevice(this.this$0, bleDevice));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)Ljava/lang/Boolean;"
      }
   )
   static final class getMapOfDataPointsForBleDevice$dpFilter$1 extends Lambda<Boolean> implements Function1<DataPoint<?>, Boolean> {
      final Set<DataPoint<? extends Object>> $filteredDps;

      getMapOfDataPointsForBleDevice$dpFilter$1(Set $filteredDps) {
         super(1);
         this.$filteredDps = $filteredDps;
      }

      @NotNull
      public final Boolean invoke(@NotNull DataPoint<?> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return !CollectionsKt.contains(this.$filteredDps, it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0018\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00012\u000f\u0010\u0005\u001a\u000b\u0012\u0002\b\u00030\u0006\u00a2\u0006\u0002\b\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lkotlin/Pair;",
            "",
            "kotlin.jvm.PlatformType",
            "",
            "dp",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "Lkotlin/internal/NoInfer;",
            "invoke"
      }
   )
   static final class getMapOfDataPointsForComponent$dataPointsMap$1
      extends Lambda<Pair<? extends String, ? extends Object>>
      implements Function1<BikeDataPoint<?>, Pair<? extends String, ? extends Object>> {
      final BikeRawDataMapperParticipant this$0;
      final Component $component;

      getMapOfDataPointsForComponent$dataPointsMap$1(BikeRawDataMapperParticipant $receiver, Component $component) {
         super(1);
         this.this$0 = $receiver;
         this.$component = $component;
      }

      @NotNull
      public final Pair<String, Object> invoke(@NotNull BikeDataPoint<?> dp) {
         Intrinsics.checkNotNullParameter(dp, "dp");
         return new Pair<>(
            this.this$0.getBus().rpcSync(this.$component.getMethods().getMessagBusDataPointName(), dp).orElse(""), this.this$0.getBus().read(dp.getRawValue())
         );
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001c\u0010\u0002\u001a\u0018\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b",
      d2 = {
            "<anonymous>",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "kotlin.jvm.PlatformType",
            "",
            "invoke",
            "(Lkotlin/Pair;)Ljava/lang/Boolean;"
      }
   )
   static final class getMapOfDataPointsForComponent$dataPointsMap$2
      extends Lambda<Boolean>
      implements Function1<Object, Boolean> {
      public static final BikeRawDataMapperParticipant.getMapOfDataPointsForComponent$dataPointsMap$2 INSTANCE = new BikeRawDataMapperParticipant.getMapOfDataPointsForComponent$dataPointsMap$2();

      getMapOfDataPointsForComponent$dataPointsMap$2() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(@NotNull Pair<String, ? extends Object> pair) {
         Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
         String first = (String)pair.component1();
         CharSequence text = first;
         return text != null && !StringsKt.isBlank(text);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Boolean invoke(Object p1) {
         return (Boolean)(Object)this.invoke((Pair<String, ? extends Object>)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001\"\u0004\b\u0000\u0010\u00042\u0010\u0010\u0005\u001a\f\u0012\u0004\u0012\u0002H\u0004\u0012\u0002\b\u00030\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "T", "it", "Lkotlin/reflect/KProperty1;", "invoke"}
   )
   static final class readByAccessors$1<T>
      extends Lambda<Pair<? extends String, ? extends Object>>
      implements Function1<KProperty1<T, ?>, Pair<? extends String, ? extends Object>> {
      final T $dps;

      readByAccessors$1(Object $dps) {
         super(1);
         this.$dps = (T)$dps;
      }

      @NotNull
      public final Pair<String, Object> invoke(@NotNull KProperty1<T, ?> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return TuplesKt.to(it.getName(), it.get(this.$dps));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;", "T", "<name for destructuring parameter 0>", "", "invoke"}
   )
   static final class readByAccessors$2
      extends Lambda<Pair<? extends String, ? extends DataPoint<?>>>
      implements Function1<Object, Pair<? extends String, ? extends DataPoint<?>>> {
      public static final BikeRawDataMapperParticipant.readByAccessors$2 INSTANCE = new BikeRawDataMapperParticipant.readByAccessors$2();

      readByAccessors$2() {
         super(1);
      }

      @Nullable
      public final Pair<String, DataPoint<?>> invoke(@NotNull Pair<String, ? extends Object> pair) {
         Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
         String name = (String)pair.component1();
         Object dp = pair.component2();
         Pair dataPointPair;
         if ((dp instanceof DataPoint ? (DataPoint)dp : null) != null) {
            dataPointPair = TuplesKt.to(name, dp);
         } else {
            dataPointPair = null;
         }

         return dataPointPair;
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Pair<? extends String, ? extends DataPoint<?>> invoke(Object p1) {
         return (Pair<? extends String, ? extends DataPoint<?>>)(Object)this.invoke((Pair<String, ? extends Object>)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0004H\n\u00a2\u0006\u0004\b\u0007\u0010\b",
      d2 = {
            "<anonymous>",
            "",
            "T",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "invoke",
            "(Lkotlin/Pair;)Ljava/lang/Boolean;"
      }
   )
   static final class readByAccessors$3 extends Lambda<Boolean> implements Function1<Object, Boolean> {
      final Function1<DataPoint<?>, Boolean> $dpFilter;

      readByAccessors$3(Function1 $dpFilter) {
         super(1);
         this.$dpFilter = $dpFilter;
      }

      @NotNull
      public final Boolean invoke(@NotNull Pair<String, ? extends DataPoint<?>> pair) {
         Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
         DataPoint dp = (DataPoint)pair.component2();
         return this.$dpFilter.invoke(dp);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Boolean invoke(Object p1) {
         return (Boolean)(Object)this.invoke((Pair<String, ? extends DataPoint<?>>)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001\"\u0004\b\u0000\u0010\u00042\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0001H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {"<anonymous>", "Lkotlin/Pair;", "", "", "T", "<name for destructuring parameter 0>", "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;", "invoke"}
   )
   static final class readByAccessors$4
      extends Lambda<Pair<? extends String, ? extends Object>>
      implements Function1<Object, Pair<? extends String, ? extends Object>> {
      final BikeRawDataMapperParticipant this$0;

      readByAccessors$4(BikeRawDataMapperParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Pair<String, Object> invoke(@NotNull Pair<String, ? extends DataPoint<?>> pair) {
         Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
         String name = (String)pair.component1();
         DataPoint dp = (DataPoint)pair.component2();
         return TuplesKt.to(name, this.this$0.getBus().read(dp));
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Pair<? extends String, ? extends Object> invoke(Object p1) {
         return (Pair<? extends String, ? extends Object>)(Object)this.invoke((Pair<String, ? extends DataPoint<?>>)p1);
      }
   }
}
