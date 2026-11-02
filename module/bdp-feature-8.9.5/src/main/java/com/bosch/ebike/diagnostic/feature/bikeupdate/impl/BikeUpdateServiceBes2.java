package com.bosch.ebike.diagnostic.feature.bikeupdate.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Bes2UpdateDownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2SoftwareComponentType;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentStatus;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffContainer;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashBlock;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashDataSet;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdatePackage;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.ABS;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Display;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Motor;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2BikeUpdateService;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2CffAdapter;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2ComponentUpdateState;
import com.bosch.ebike.diagnostic.service.bes2.update.IntelHexReader;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00d6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 V2\u00020\u0001:\u0001VBC\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\u0018\u0010 \u001a\u0004\u0018\u00010!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#H\u0002J$\u0010$\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010'0%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#H\u0002J\"\u0010(\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0#0%2\u0006\u0010*\u001a\u00020!H\u0002J(\u0010+\u001a\u0004\u0018\u00010!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0002J<\u0010.\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0006\u0012\u0004\u0018\u00010'0%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020-2\u0006\u0010,\u001a\u00020-H\u0002J\"\u00100\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0#0%2\u0006\u0010*\u001a\u00020!H\u0002J$\u00101\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u0002020%2\u0006\u0010*\u001a\u00020!2\u0006\u0010/\u001a\u00020-H\u0002J,\u00103\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u000202\u0018\u00010%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J \u00104\u001a\u0004\u0018\u00010!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J0\u00105\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0#0%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#2\u0006\u0010,\u001a\u00020-H\u0002J\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u001807J0\u00108\u001a\u00020\u00182\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u001a2\u0006\u0010<\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020>H\u0002J>\u0010?\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u001f0%2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0#2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0#2\u0006\u0010,\u001a\u00020-2\u0006\u0010B\u001a\u00020-J\b\u0010C\u001a\u00020\u001fH\u0002J\u0012\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001a0#*\u00020!H\u0002J\u0016\u0010E\u001a\f\u0012\u0006\b\u0001\u0012\u00020G\u0018\u00010F*\u00020\u001cH\u0002J\u000e\u0010H\u001a\u0004\u0018\u00010I*\u00020!H\u0002J\f\u0010J\u001a\u00020-*\u00020KH\u0002J\f\u0010L\u001a\u00020-*\u00020KH\u0002J\u001c\u0010M\u001a\u00020-*\u00020K2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0002J\u0014\u0010N\u001a\u00020-*\u00020K2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\f\u0010O\u001a\u00020-*\u00020\u001cH\u0002J\u000e\u0010P\u001a\u0004\u0018\u00010Q*\u00020\u001cH\u0002J\f\u0010R\u001a\u00020S*\u00020\u001aH\u0002J\u000e\u0010T\u001a\u0004\u0018\u00010U*\u00020:H\u0002R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006W",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes2;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2BikeUpdateService;",
         "bes2CffAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffAdapter;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2BikeUpdateService;Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2CffAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;)V",
         "lastCffContainer",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;",
         "getLastCffContainer",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;",
         "setLastCffContainer",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;)V",
         "progress",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
         "calculateComponentProgress",
         "",
         "step",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateStep;",
         "stepProgress",
         "doInit",
         "",
         "getApplicationArtifact",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/Bes2UpdateDownloadArtifact;",
         "artifacts",
         "",
         "getApplicationUpdateStepData",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdatePackage;",
         "getBui330FirmwareAsFlashBlocks",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashBlock;",
         "artifact",
         "getFirmwareArtifact",
         "forceFlash",
         "",
         "getFirmwareUpdateStepData",
         "encrypted",
         "getFlashBlocks",
         "getFlashDataSet",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashDataSet;",
         "getFlashDriver",
         "getFlashDriverArtifact",
         "getUpdatePackages",
         "getUpdateStatus",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "mapBikeUpdateProgressToIbdUpdateProgress",
         "updateState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateState;",
         "overallProgress",
         "updateStep",
         "stepState",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2ComponentUpdateState;",
         "startTransfer",
         "components",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/IbdUpdateComponentIdBes2;",
         "allowApplicationChange",
         "subscribeBikeUpdateProgress",
         "getBlockSizes",
         "getComponentInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "getSignature",
         "",
         "isFirmware",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/obc/ibdupdate/Bes2ComponentFirmware;",
         "isFlashDriver",
         "matchesComponentVersion",
         "matchesStep",
         "needsDriver",
         "toIbdUpdateComponentId",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "toIbdUpdateComponentStatus",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentStatus;",
         "toIbdUpdateStatus",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "Companion",
         "bdp-feature"
   }
)
public final class BikeUpdateServiceBes2 extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;
      public static final int[] $EnumSwitchMapping$2;

      static {
         int[] updateStateMapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateState.values().length];
         updateStateMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateState.PENDING.ordinal()] = 1;
         updateStateMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateState.RUNNING.ordinal()] = 2;
         updateStateMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateState.SUCCESS.ordinal()] = 3;
         updateStateMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateState.FAILED.ordinal()] = 4;
         $EnumSwitchMapping$0 = updateStateMapping;
         int[] updateStepMapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.values().length];
         updateStepMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BUI_FIRMWARE.ordinal()] = 1;
         updateStepMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BBP_ONE_FIRMWARE.ordinal()] = 2;
         updateStepMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BBP_TWO_FIRMWARE.ordinal()] = 3;
         updateStepMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BDU_FIRMWARE.ordinal()] = 4;
         updateStepMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BDU_APPLICATION.ordinal()] = 5;
         updateStepMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.BAS_FIRMWARE.ordinal()] = 6;
         updateStepMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2UpdateStep.PREPARE.ordinal()] = 7;
         $EnumSwitchMapping$1 = updateStepMapping;
         int[] productLineMapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.values().length];
         productLineMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_COMFORT_LINE.ordinal()] = 1;
         productLineMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_PERFORMANCE_LINE.ordinal()] = 2;
         productLineMapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_X_LINE.ordinal()] = 3;
         $EnumSwitchMapping$2 = productLineMapping;
      }
   }

   @NotNull
   public static final BikeUpdateServiceBes2.Companion Companion = new BikeUpdateServiceBes2.Companion(null);
   @NotNull
   private final Bes2BikeUpdateService bikeUpdateService;
   @NotNull
   private final Bes2CffAdapter bes2CffAdapter;
   @NotNull
   private final Bes2DisplayInformationService display;
   @NotNull
   private final Bes2MotorInformationService motor;
   @NotNull
   private final Bes2BatteryInformationService battery1;
   @NotNull
   private final Bes2BatteryInformationService battery2;
   @NotNull
   private final Bes2AbsInformationService abs;
   @NotNull
   private final MutableStateFlow<BikeUpdateProgress> progress;
   @Nullable
   private CffContainer lastCffContainer;
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeUpdateServiceBes2.class);

   @Inject
   private BikeUpdateServiceBes2(
      Bes2BikeUpdateService bikeUpdateService,
      Bes2CffAdapter bes2CffAdapter,
      Bes2DisplayInformationService display,
      Bes2MotorInformationService motor,
      @Named("BBP1") Bes2BatteryInformationService battery1,
      @Named("BBP2") Bes2BatteryInformationService battery2,
      Bes2AbsInformationService abs
   ) {
      super(CollectionsKt.listOf(bikeUpdateService));
      this.bikeUpdateService = bikeUpdateService;
      this.bes2CffAdapter = bes2CffAdapter;
      this.display = display;
      this.motor = motor;
      this.battery1 = battery1;
      this.battery2 = battery2;
      this.abs = abs;
      this.progress = AbstractService.Companion.state(new BikeUpdateProgress(0.0, null, MapsKt.emptyMap()));
   }

   @Nullable
   public final CffContainer getLastCffContainer() {
      return this.lastCffContainer;
   }

   public final void setLastCffContainer(@Nullable CffContainer $set$$$) {
      this.lastCffContainer = $set$$$;
   }

   @Override
   protected void doInit() {
      this.subscribeBikeUpdateProgress();
   }

   @NotNull
   public final StateFlow<BikeUpdateProgress> getUpdateStatus() {
      return FlowKt.asStateFlow(this.progress);
   }

   private final void subscribeBikeUpdateProgress() {
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(
               this.bikeUpdateService.getOverallState(),
               this.bikeUpdateService.getOverallProgress(),
               this.bikeUpdateService.getStepUpdating(),
               this.bikeUpdateService.getStepProgress(),
               this.bikeUpdateService.getStepState(),
               new BikeUpdateServiceBes2.subscribeBikeUpdateProgress$1(this, null)
            ),
            new BikeUpdateServiceBes2.subscribeBikeUpdateProgress$2(this, null)
         ),
         this.getScope()
      );
   }

   private final BikeUpdateProgress mapBikeUpdateProgressToIbdUpdateProgress(
      Bes2UpdateState updateState, int overallProgress, Bes2UpdateStep updateStep, int stepProgress, Bes2ComponentUpdateState stepState
   ) {
      BikeUpdateResult status = this.toIbdUpdateStatus(updateState);
      IbdUpdateComponentId component = this.toIbdUpdateComponentId(updateStep);
      Map componentProgresses = MapsKt.toMutableMap(this.progress.getValue().getComponentProgresses());
      if (component != null) {
         BikeUpdateComponentStatus componentStatus = updateState == Bes2UpdateState.FAILED
            ? BikeUpdateComponentStatus.FINISHED_ERROR
            : (
               stepState == Bes2ComponentUpdateState.WAITING
                  ? BikeUpdateComponentStatus.WAITING_FOR_USER_INTERACTION
                  : this.toIbdUpdateComponentStatus(stepProgress)
            );
         int componentProgress = this.calculateComponentProgress(updateStep, stepProgress);
         BikeUpdateComponentProgress previousComponentProgress = (BikeUpdateComponentProgress)componentProgresses.put(component, new BikeUpdateComponentProgress(componentProgress, componentStatus));
      }

      return new BikeUpdateProgress(overallProgress / 100.0, status, componentProgresses);
   }

   private final BikeUpdateResult toIbdUpdateStatus(Bes2UpdateState $this$toIbdUpdateStatus) {
      return switch (BikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$0[$this$toIbdUpdateStatus.ordinal()]) {
         case 1, 2 -> null;
         case 3 -> new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ALL_OK, null, 2, null);
         case 4 -> new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.OTHER_ERROR, null, 2, null);
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final IbdUpdateComponentId toIbdUpdateComponentId(Bes2UpdateStep $this$toIbdUpdateComponentId) {
      return switch (BikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$1[$this$toIbdUpdateComponentId.ordinal()]) {
         case 1 -> (IbdUpdateComponentId)(new IbdUpdateComponentIdBes2(Display.INSTANCE));
         case 2 -> (IbdUpdateComponentId)(new IbdUpdateComponentIdBes2(BatteryOne.INSTANCE));
         case 3 -> (IbdUpdateComponentId)(new IbdUpdateComponentIdBes2(BatteryTwo.INSTANCE));
         case 4 -> (IbdUpdateComponentId)(new IbdUpdateComponentIdBes2(Motor.INSTANCE));
         case 5 -> (IbdUpdateComponentId)(new IbdUpdateComponentIdBes2(Motor.INSTANCE));
         case 6 -> (IbdUpdateComponentId)(new IbdUpdateComponentIdBes2(ABS.INSTANCE));
         case 7 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final BikeUpdateComponentStatus toIbdUpdateComponentStatus(int $this$toIbdUpdateComponentStatus) {
      return switch ($this$toIbdUpdateComponentStatus) {
         case 0 -> BikeUpdateComponentStatus.IDLE;
         case 100 -> BikeUpdateComponentStatus.FINISHED_SUCCESSFULLY;
         default -> BikeUpdateComponentStatus.RUNNING;
      };
   }

   private final int calculateComponentProgress(Bes2UpdateStep step, int stepProgress) {
      return switch (BikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$1[step.ordinal()]) {
         case 4 -> stepProgress * 3 / 4;
         case 5 -> 75 + stepProgress / 4;
         default -> stepProgress;
      };
   }

   @NotNull
   public final Either<ErrorResult, Unit> startTransfer(
      @NotNull List<Bes2UpdateDownloadArtifact> artifacts,
      @NotNull List<IbdUpdateComponentIdBes2> components,
      boolean forceFlash,
      boolean allowApplicationChange
   ) {
      Intrinsics.checkNotNullParameter(artifacts, "artifacts");
      Intrinsics.checkNotNullParameter(components, "components");
      LOGGER.info("BES2 update - Files:       {}", artifacts);
      LOGGER.info("BES2 update - Components:  {}", components);
      LOGGER.info("BES2 update - Force flash: {}", forceFlash);
      this.progress.setValue(new BikeUpdateProgress(0.0, null, MapsKt.emptyMap()));
      Either transferResult;
      if (this.lastCffContainer != null) {
         Bes2CffAdapter cffAdapter = this.bes2CffAdapter;
         CffContainer cffContainer = this.lastCffContainer;
         Intrinsics.checkNotNull(this.lastCffContainer);
         transferResult = Either.right(cffAdapter.getUpdatePackages(cffContainer, forceFlash));
         Intrinsics.checkNotNullExpressionValue(transferResult, "{\n      Either.right(bes\u2026ner!!, forceFlash))\n    }");
      } else {
         transferResult = this.getUpdatePackages(artifacts, forceFlash);
      }

      Either updatePackages = transferResult;
      transferResult = updatePackages.andThen(($a0) -> startTransfer$lambda$1(updatePackages, this, components, allowApplicationChange, (List)$a0));
      Intrinsics.checkNotNullExpressionValue(transferResult, "updatePackages.andThen {\u2026 Either.right(Unit)\n    }");
      return transferResult;
   }

   private final Either<ErrorResult, List<Bes2UpdatePackage>> getUpdatePackages(List<Bes2UpdateDownloadArtifact> artifacts, boolean forceFlash) {
      List updatePackages = new ArrayList();
      Either updatePackagesResult = this.getFirmwareUpdateStepData(artifacts, Bes2UpdateStep.BUI_FIRMWARE, false, forceFlash)
         .andThen(($a0) -> getUpdatePackages$lambda$3(this, artifacts, forceFlash, updatePackages, (Bes2UpdatePackage)$a0))
         .andThen(($a0) -> getUpdatePackages$lambda$5(this, artifacts, forceFlash, updatePackages, (Bes2UpdatePackage)$a0))
         .andThen(($a0) -> getUpdatePackages$lambda$7(this, artifacts, forceFlash, updatePackages, (Bes2UpdatePackage)$a0))
         .andThen(($a0) -> getUpdatePackages$lambda$9(this, artifacts, forceFlash, updatePackages, (Bes2UpdatePackage)$a0))
         .andThen(($a0) -> getUpdatePackages$lambda$13(this, artifacts, updatePackages, (Bes2UpdatePackage)$a0));
      Intrinsics.checkNotNullExpressionValue(updatePackagesResult, "getFirmwareUpdateStepDat\u2026tePackages)\n      }\n    }");
      return updatePackagesResult;
   }

   private final Either<ErrorResult, Bes2UpdatePackage> getFirmwareUpdateStepData(
      List<Bes2UpdateDownloadArtifact> artifacts, Bes2UpdateStep step, boolean encrypted, boolean forceFlash
   ) {
      Bes2UpdateDownloadArtifact firmwareArtifact = this.getFirmwareArtifact(artifacts, step, forceFlash);
      Either stepData;
      if (firmwareArtifact != null) {
         Bes2UpdateDownloadArtifact it = firmwareArtifact;
         stepData = this.getFlashDataSet(it, encrypted);
      } else {
         stepData = null;
      }

      Either firmware = stepData;
      if (firmware == null) {
         LOGGER.warn("No firmware found for {}", step);
         stepData = Either.right(null);
         Intrinsics.checkNotNullExpressionValue(stepData, "right(null)");
         return stepData;
      } else {
         Either driver = this.getFlashDriver(artifacts, step);
         if (driver != null ? driver.isLeft() : false) {
            stepData = Either.left(driver.getLeft());
            Intrinsics.checkNotNullExpressionValue(stepData, "left(driver.left)");
            return stepData;
         } else {
            stepData = firmware.andThen(($a0) -> getFirmwareUpdateStepData$lambda$15(firmwareArtifact, step, driver, firmware, (Bes2FlashDataSet)$a0));
            Intrinsics.checkNotNullExpressionValue(stepData, "firmware.andThen {\n     \u2026, firmware.right)))\n    }");
            return stepData;
         }
      }
   }

   private final Either<ErrorResult, Bes2UpdatePackage> getApplicationUpdateStepData(List<Bes2UpdateDownloadArtifact> artifacts) {
      Bes2UpdateStep step = Bes2UpdateStep.BDU_APPLICATION;
      Bes2UpdateDownloadArtifact applicationArtifact = this.getApplicationArtifact(artifacts);
      Either stepData;
      if (applicationArtifact != null) {
         Bes2UpdateDownloadArtifact it = applicationArtifact;
         stepData = this.getFlashDataSet(it, true);
      } else {
         stepData = null;
      }

      Either application = stepData;
      if (application == null) {
         LOGGER.warn("No application found for {}", step);
         stepData = Either.right(null);
         Intrinsics.checkNotNullExpressionValue(stepData, "right(null)");
         return stepData;
      } else {
         Either driver = this.getFlashDriver(artifacts, step);
         if (driver != null ? driver.isLeft() : false) {
            stepData = Either.left(driver.getLeft());
            Intrinsics.checkNotNullExpressionValue(stepData, "left(driver.left)");
            return stepData;
         } else {
            stepData = application.andThen(($a0) -> getApplicationUpdateStepData$lambda$17(applicationArtifact, step, this, driver, application, (Bes2FlashDataSet)$a0));
            Intrinsics.checkNotNullExpressionValue(stepData, "application.andThen {\n  \u2026ctLine, info.name))\n    }");
            return stepData;
         }
      }
   }

   private final Either<ErrorResult, Bes2FlashDataSet> getFlashDriver(List<Bes2UpdateDownloadArtifact> artifacts, Bes2UpdateStep step) {
      Either driverResult;
      if (this.needsDriver(step)) {
         Bes2UpdateDownloadArtifact driverArtifact = this.getFlashDriverArtifact(artifacts, step);
         if (driverArtifact != null) {
            Bes2UpdateDownloadArtifact it = driverArtifact;
            driverResult = this.getFlashDataSet(it, false);
         } else {
            driverResult = null;
         }

         Either driver = driverResult;
         if (driver == null) {
            LOGGER.error("Flash driver missing for {}", step);
            driverResult = Either.left(new ErrorMessage("Flash driver missing for " + step));
            Intrinsics.checkNotNullExpressionValue(driverResult, "{\n        LOGGER.error(\"\u2026sing for $step\"))\n      }");
         } else {
            driverResult = driver;
         }
      } else {
         driverResult = (Either)null;
      }

      return driverResult;
   }

   private final boolean matchesStep(Bes2ComponentFirmware $this$matchesStep, Bes2UpdateStep step) {
      return switch (BikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$1[step.ordinal()]) {
         case 1 -> KotlinBruecke.StringsKt_startsWith$default($this$matchesStep.getComponentType().name(), "COMP_BUI", false, 2, null);
         case 2 -> KotlinBruecke.StringsKt_startsWith$default($this$matchesStep.getComponentType().name(), "COMP_BBP", false, 2, null);
         case 3 -> KotlinBruecke.StringsKt_startsWith$default($this$matchesStep.getComponentType().name(), "COMP_BBP", false, 2, null);
         case 4 -> KotlinBruecke.StringsKt_startsWith$default($this$matchesStep.getComponentType().name(), "COMP_BDU", false, 2, null);
         case 5 -> KotlinBruecke.StringsKt_startsWith$default($this$matchesStep.getComponentType().name(), "COMP_BDU", false, 2, null);
         case 6 -> KotlinBruecke.StringsKt_startsWith$default($this$matchesStep.getComponentType().name(), "COMP_BBA", false, 2, null);
         case 7 -> false;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final boolean matchesComponentVersion(Bes2ComponentFirmware $this$matchesComponentVersion, Bes2UpdateStep step, boolean forceFlash) {
      Semver versionRaw;
      label52: {
         Bes2ComponentInformationService componentService = this.getComponentInformationService(step);
         if (componentService != null) {
            StateFlow softwareVersionFlow = componentService.getSoftwareVersion();
            if (softwareVersionFlow != null) {
               versionRaw = (Semver)softwareVersionFlow.getValue();
               break label52;
            }
         }

         versionRaw = null;
      }

      Semver version = versionRaw;
      if (version == null) {
         return false;
      }

      EConnectedState connectedStateRaw;
      label46: {
         Bes2ComponentInformationService componentService = this.getComponentInformationService(step);
         if (componentService != null) {
            StateFlow connectedStateFlow = componentService.getConnectedState();
            if (connectedStateFlow != null) {
               connectedStateRaw = (EConnectedState)connectedStateFlow.getValue();
               break label46;
            }
         }

         connectedStateRaw = null;
      }

      EConnectedState connectedState = connectedStateRaw;
      if (connectedState == null) {
         return false;
      }

      boolean allowSameGrade = connectedState == EConnectedState.BOOTLOADER || forceFlash;
      return version.withClearedSuffixAndBuild().compareTo($this$matchesComponentVersion.getVersion().withClearedSuffixAndBuild()) < 0
         || allowSameGrade && Intrinsics.areEqual(version.withClearedSuffixAndBuild(), $this$matchesComponentVersion.getVersion().withClearedSuffixAndBuild());
   }

   private final Bes2ComponentInformationService<? extends Bes2ComponentAdapter> getComponentInformationService(
      Bes2UpdateStep $this$getComponentInformationService
   ) {
      return switch (BikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$1[$this$getComponentInformationService.ordinal()]) {
         case 1 -> (Bes2ComponentInformationService)this.display;
         case 2 -> (Bes2ComponentInformationService)this.battery1;
         case 3 -> (Bes2ComponentInformationService)this.battery2;
         case 4, 5 -> (Bes2ComponentInformationService)this.motor;
         case 6 -> (Bes2ComponentInformationService)this.abs;
         default -> null;
      };
   }

   private final boolean isFlashDriver(Bes2ComponentFirmware $this$isFlashDriver) {
      return $this$isFlashDriver.getFirmwareType() == Bes2SoftwareComponentType.FLASH_DRIVER;
   }

   private final boolean isFirmware(Bes2ComponentFirmware $this$isFirmware) {
      return $this$isFirmware.getFirmwareType() == Bes2SoftwareComponentType.FIRMWARE;
   }

   private final boolean needsDriver(Bes2UpdateStep $this$needsDriver) {
      return switch (BikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$1[$this$needsDriver.ordinal()]) {
         case 2 -> true;
         case 3 -> true;
         case 4 -> true;
         case 5 -> true;
         default -> false;
      };
   }

   private final Bes2UpdateDownloadArtifact getFirmwareArtifact(List<Bes2UpdateDownloadArtifact> artifacts, Bes2UpdateStep step, boolean forceFlash) {
      for (Bes2UpdateDownloadArtifact artifact : artifacts) {
         IbdVersionInfo info = artifact.getVersionInfo();
         if (info instanceof Bes2ComponentFirmware
            && this.isFirmware((Bes2ComponentFirmware)info)
            && this.matchesStep((Bes2ComponentFirmware)info, step)
            && this.matchesComponentVersion((Bes2ComponentFirmware)info, step, forceFlash)) {
            return artifact;
         }
      }

      return null;
   }

   private final Bes2UpdateDownloadArtifact getFlashDriverArtifact(List<Bes2UpdateDownloadArtifact> artifacts, Bes2UpdateStep step) {
      for (Bes2UpdateDownloadArtifact artifact : artifacts) {
         IbdVersionInfo info = artifact.getVersionInfo();
         if (info instanceof Bes2ComponentFirmware && this.isFlashDriver((Bes2ComponentFirmware)info) && this.matchesStep((Bes2ComponentFirmware)info, step)) {
            return artifact;
         }
      }

      return null;
   }

   private final Bes2UpdateDownloadArtifact getApplicationArtifact(List<Bes2UpdateDownloadArtifact> artifacts) {
      for (Bes2UpdateDownloadArtifact artifact : artifacts) {
         if (artifact.getVersionInfo() instanceof Bes2DuApplication) {
            return artifact;
         }
      }

      return null;
   }

   private final Either<ErrorResult, List<Bes2FlashBlock>> getFlashBlocks(Bes2UpdateDownloadArtifact artifact) {
      Either result;
      try {
         byte[] bytes = Files.readAllBytes(artifact.getPath());
         Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
         String hexFile = new String(bytes, Charsets.UTF_8);
         result = Either.right(IntelHexReader.readHexFile(hexFile, this.getBlockSizes(artifact)));
         Intrinsics.checkNotNullExpressionValue(result, "{\n      val bytes = File\u2026t.getBlockSizes()))\n    }");
         result = result;
      } catch (IOException e) {
         LOGGER.error("Parsing hex firmware failed", e);
         Either errorResult = Either.left(new ErrorMessage("Parsing hex firmware failed"));
         Intrinsics.checkNotNullExpressionValue(errorResult, "{\n      LOGGER.error(\"Pa\u2026 firmware failed\"))\n    }");
         result = errorResult;
      }

      return result;
   }

   private final Either<ErrorResult, List<Bes2FlashBlock>> getBui330FirmwareAsFlashBlocks(Bes2UpdateDownloadArtifact artifact) {
      Either result;
      try {
         byte[] bytes = Files.readAllBytes(artifact.getPath());
         byte[] address = new byte[0];
         Intrinsics.checkNotNullExpressionValue(bytes, "bytes");
         List blocks = CollectionsKt.listOf(new Bes2FlashBlock(address, bytes, bytes.length));
         result = Either.right(blocks);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      val bytes = File\u2026ither.right(blocks)\n    }");
         result = result;
      } catch (IOException e) {
         LOGGER.error("Copying firmware failed", e);
         Either errorResult = Either.left(new ErrorMessage("Copying firmware failed"));
         Intrinsics.checkNotNullExpressionValue(errorResult, "{\n      LOGGER.error(\"Co\u2026 firmware failed\"))\n    }");
         result = errorResult;
      }

      return result;
   }

   private final Either<ErrorResult, Bes2FlashDataSet> getFlashDataSet(Bes2UpdateDownloadArtifact artifact, boolean encrypted) {
      Either result;
      label12: {
         if (artifact.getVersionInfo() instanceof Bes2ComponentFirmware) {
            IbdVersionInfo versionInfo = artifact.getVersionInfo();
            Intrinsics.checkNotNull(
               versionInfo, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware"
            );
            if (((Bes2ComponentFirmware)versionInfo).getComponentType() == Bes2ComponentType.COMP_BUI330) {
               result = this.getBui330FirmwareAsFlashBlocks(artifact);
               break label12;
            }
         }

         result = this.getFlashBlocks(artifact);
      }

      Either flashBlocks = result;
      result = flashBlocks.andThen(($a0) -> getFlashDataSet$lambda$19(artifact, this, encrypted, (List)$a0));
      Intrinsics.checkNotNullExpressionValue(result, "flashBlocks.andThen {\n  \u2026ture(), encrypted))\n    }");
      return result;
   }

   private final List<Integer> getBlockSizes(Bes2UpdateDownloadArtifact $this$getBlockSizes) {
      IbdVersionInfo info = $this$getBlockSizes.getVersionInfo();
      List blockSizes;
      if (info instanceof Bes2ComponentFirmware) {
         blockSizes = ((Bes2ComponentFirmware)info).getSegments();
      } else if (info instanceof Bes2DuApplication) {
         switch (BikeUpdateServiceBes2.WhenMappings.$EnumSwitchMapping$2[((Bes2DuApplication)info).getProductLine().ordinal()]) {
            case 1:
            case 2:
            case 3:
               blockSizes = CollectionsKt.listOf(844);
               break;
            default:
               blockSizes = CollectionsKt.listOf(1070);
         }
      } else {
         blockSizes = CollectionsKt.emptyList();
      }

      return blockSizes;
   }

   private final byte[] getSignature(Bes2UpdateDownloadArtifact $this$getSignature) {
      IbdVersionInfo info = $this$getSignature.getVersionInfo();
      return info instanceof Bes2DuApplication
         ? ((Bes2DuApplication)info).getFblSignature()
         : (info instanceof Bes2ComponentFirmware ? ((Bes2ComponentFirmware)info).getFblSignature() : null);
   }

   private static final Either startTransfer$lambda$1(
      Either $updatePackages, BikeUpdateServiceBes2 this$0, List $components, boolean $allowApplicationChange, List it
   ) {
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($components, "$components");
      LOGGER.info("BES2 update - Packages: {}", $updatePackages);
      KotlinBruecke.BuildersKt_launch$default(
         this$0.getScope(),
         null,
         null,
         new BikeUpdateServiceBes2.startTransfer$1$1(this$0, $updatePackages, $components, $allowApplicationChange, null),
         3,
         null
      );
      return Either.right(Unit.INSTANCE);
   }

   private static final Either getUpdatePackages$lambda$3(
      BikeUpdateServiceBes2 this$0, List $artifacts, boolean $forceFlash, List $updatePackages, Bes2UpdatePackage it
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($artifacts, "$artifacts");
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      if (it != null) {
         Bes2UpdatePackage itx = it;
         $updatePackages.add(itx);
      }

      return this$0.getFirmwareUpdateStepData($artifacts, Bes2UpdateStep.BBP_ONE_FIRMWARE, true, $forceFlash);
   }

   private static final Either getUpdatePackages$lambda$5(
      BikeUpdateServiceBes2 this$0, List $artifacts, boolean $forceFlash, List $updatePackages, Bes2UpdatePackage it
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($artifacts, "$artifacts");
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      if (it != null) {
         Bes2UpdatePackage itx = it;
         $updatePackages.add(itx);
      }

      return this$0.getFirmwareUpdateStepData($artifacts, Bes2UpdateStep.BBP_TWO_FIRMWARE, true, $forceFlash);
   }

   private static final Either getUpdatePackages$lambda$7(
      BikeUpdateServiceBes2 this$0, List $artifacts, boolean $forceFlash, List $updatePackages, Bes2UpdatePackage it
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($artifacts, "$artifacts");
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      if (it != null) {
         Bes2UpdatePackage itx = it;
         $updatePackages.add(itx);
      }

      return this$0.getFirmwareUpdateStepData($artifacts, Bes2UpdateStep.BAS_FIRMWARE, true, $forceFlash);
   }

   private static final Either getUpdatePackages$lambda$9(
      BikeUpdateServiceBes2 this$0, List $artifacts, boolean $forceFlash, List $updatePackages, Bes2UpdatePackage it
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($artifacts, "$artifacts");
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      if (it != null) {
         Bes2UpdatePackage itx = it;
         $updatePackages.add(itx);
      }

      return this$0.getFirmwareUpdateStepData($artifacts, Bes2UpdateStep.BDU_FIRMWARE, true, $forceFlash);
   }

   private static final Either getUpdatePackages$lambda$13$lambda$12(List $updatePackages, Bes2UpdatePackage application) {
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      if (application != null) {
         $updatePackages.add(application);
      }

      return Either.right($updatePackages);
   }

   private static final Either getUpdatePackages$lambda$13(BikeUpdateServiceBes2 this$0, List $artifacts, List $updatePackages, Bes2UpdatePackage it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($artifacts, "$artifacts");
      Intrinsics.checkNotNullParameter($updatePackages, "$updatePackages");
      if (it != null) {
         Bes2UpdatePackage itx = it;
         $updatePackages.add(itx);
      }

      return this$0.getApplicationUpdateStepData($artifacts).andThen(($a0) -> getUpdatePackages$lambda$13$lambda$12($updatePackages, (Bes2UpdatePackage)$a0));
   }

   private static final Either getFirmwareUpdateStepData$lambda$15(
      Bes2UpdateDownloadArtifact $firmwareArtifact, Bes2UpdateStep $step, Either $driver, Either $firmware, Bes2FlashDataSet it
   ) {
      Intrinsics.checkNotNullParameter($step, "$step");
      IbdVersionInfo versionInfo = $firmwareArtifact.getVersionInfo();
      Intrinsics.checkNotNull(
         versionInfo, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware"
      );
      Bes2ComponentFirmware info = (Bes2ComponentFirmware)versionInfo;
      Bes2ComponentType componentType = info.getComponentType();
      Semver version = info.getVersion();
      Bes2FlashDataSet driverDataSet = $driver != null ? (Bes2FlashDataSet)$driver.getRight() : null;
      Object firmwareDataSet = $firmware.getRight();
      Intrinsics.checkNotNullExpressionValue(firmwareDataSet, "firmware.right");
      return Either.right(new Bes2UpdatePackage($step, componentType, version, new Bes2FlashData(driverDataSet, (Bes2FlashDataSet)firmwareDataSet), null, null, 48, null));
   }

   private static final Either getApplicationUpdateStepData$lambda$17(
      Bes2UpdateDownloadArtifact $applicationArtifact,
      Bes2UpdateStep $step,
      BikeUpdateServiceBes2 this$0,
      Either $driver,
      Either $application,
      Bes2FlashDataSet it
   ) {
      Intrinsics.checkNotNullParameter($step, "$step");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      IbdVersionInfo versionInfo = $applicationArtifact.getVersionInfo();
      Intrinsics.checkNotNull(
         versionInfo, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication"
      );
      Bes2DuApplication info = (Bes2DuApplication)versionInfo;
      Bes2UpdatePackage updatePackage;
      Bes2ComponentType componentType = this$0.motor.getComponentType().getValue();
      if (componentType == null) {
         componentType = Bes2ComponentType.COMP_UNSPECIFIED;
      }

      Semver version = info.getVersion();
      Bes2FlashDataSet driverDataSet = $driver != null ? (Bes2FlashDataSet)$driver.getRight() : null;
      Object applicationDataSet = $application.getRight();
      Intrinsics.checkNotNullExpressionValue(applicationDataSet, "application.right");
      updatePackage = new Bes2UpdatePackage(
         $step, componentType, version, new Bes2FlashData(driverDataSet, (Bes2FlashDataSet)applicationDataSet), info.getProductLine(), info.getName()
      );
      return Either.right(updatePackage);
   }

   private static final Either getFlashDataSet$lambda$19(Bes2UpdateDownloadArtifact $artifact, BikeUpdateServiceBes2 this$0, boolean $encrypted, List it) {
      Intrinsics.checkNotNullParameter($artifact, "$artifact");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Semver version = $artifact.getVersionInfo().getVersion();
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return Either.right(new Bes2FlashDataSet(version, it, this$0.getSignature($artifact), $encrypted));
   }

   public static final BikeUpdateProgress access$mapBikeUpdateProgressToIbdUpdateProgress(
      BikeUpdateServiceBes2 $this,
      Bes2UpdateState updateState,
      int overallProgress,
      Bes2UpdateStep updateStep,
      int stepProgress,
      Bes2ComponentUpdateState stepState
   ) {
      return $this.mapBikeUpdateProgressToIbdUpdateProgress(updateState, overallProgress, updateStep, stepProgress, stepState);
   }

   public static final MutableStateFlow access$getProgress$p(BikeUpdateServiceBes2 $this) {
      return $this.progress;
   }

   public static final Bes2BikeUpdateService access$getBikeUpdateService$p(BikeUpdateServiceBes2 $this) {
      return $this.bikeUpdateService;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes2$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "BikeUpdateServiceBes2.kt",
      l = 167,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes2$startTransfer$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startTransfer$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BikeUpdateServiceBes2 this$0;
      final Either<ErrorResult, List<Bes2UpdatePackage>> $updatePackages;
      final List<IbdUpdateComponentIdBes2> $components;
      final boolean $allowApplicationChange;

      startTransfer$1$1(BikeUpdateServiceBes2 $receiver, Either $updatePackages, List $components, boolean $allowApplicationChange, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$updatePackages = $updatePackages;
         this.$components = $components;
         this.$allowApplicationChange = $allowApplicationChange;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2BikeUpdateService bikeUpdateService = BikeUpdateServiceBes2.access$getBikeUpdateService$p(this.this$0);
               List updatePackages = this.$updatePackages.getRight();
               Intrinsics.checkNotNullExpressionValue(updatePackages, "updatePackages.right");
               updatePackages = updatePackages;
               Iterable $this$map$iv = this.$components;
               List packages = updatePackages;
               Bes2BikeUpdateService updateService = bikeUpdateService;
               Iterable $this$mapTo$iv$iv = $this$map$iv;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  IbdUpdateComponentIdBes2 it = (IbdUpdateComponentIdBes2)item$iv$iv;
                  Collection baseComponents = destination$iv$iv;
                  baseComponents.add(it.getBase());
               }

               List baseComponentList = (List)destination$iv$iv;
               boolean allowApplicationChange = this.$allowApplicationChange;
               Continuation continuation = this;
               this.label = 1;
               if (updateService.startUpdate(packages, baseComponentList, allowApplicationChange, continuation) == suspended) {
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
         return (Continuation<Unit>)(Object)new BikeUpdateServiceBes2.startTransfer$1$1(this.this$0, this.$updatePackages, this.$components, this.$allowApplicationChange, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeUpdateServiceBes2.startTransfer$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeUpdateServiceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes2$subscribeBikeUpdateProgress$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
            "overallState",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateState;",
            "overallProgress",
            "",
            "step",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2UpdateStep;",
            "stepProgress",
            "stepState",
            "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2ComponentUpdateState;"
      }
   )
   static final class subscribeBikeUpdateProgress$1
      extends SuspendLambda
      implements Function6<Bes2UpdateState, Integer, Bes2UpdateStep, Integer, Bes2ComponentUpdateState, Continuation<? super BikeUpdateProgress>, Object> {
      int label;
      Object L$0;
      int I$0;
      Object L$1;
      int I$1;
      Object L$2;
      final BikeUpdateServiceBes2 this$0;

      subscribeBikeUpdateProgress$1(BikeUpdateServiceBes2 $receiver, Continuation $completion) {
         super(6, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2UpdateState overallState = (Bes2UpdateState)this.L$0;
               int overallProgress = this.I$0;
               Bes2UpdateStep step = (Bes2UpdateStep)this.L$1;
               int stepProgress = this.I$1;
               Bes2ComponentUpdateState stepState = (Bes2ComponentUpdateState)this.L$2;
               return BikeUpdateServiceBes2.access$mapBikeUpdateProgressToIbdUpdateProgress(
                  this.this$0, overallState, overallProgress, step, stepProgress, stepState
               );
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @NotNull Bes2UpdateState p1,
         int p2,
         @NotNull Bes2UpdateStep p3,
         int p4,
         @NotNull Bes2ComponentUpdateState p5,
         @Nullable Continuation<? super BikeUpdateProgress> p6
      ) {
         BikeUpdateServiceBes2.subscribeBikeUpdateProgress$1 lambda = new BikeUpdateServiceBes2.subscribeBikeUpdateProgress$1(this.this$0, p6);
         lambda.L$0 = p1;
         lambda.I$0 = p2;
         lambda.L$1 = p3;
         lambda.I$1 = p4;
         lambda.L$2 = p5;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(Bes2UpdateState p1, Integer p2, Bes2UpdateStep p3, Integer p4, Bes2ComponentUpdateState p5, Continuation<? super BikeUpdateProgress> p6) {
         return this.invoke(p1, p2.intValue(), p3, p4.intValue(), p5, p6);
      }
   }

   @DebugMetadata(
      f = "BikeUpdateServiceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes2$subscribeBikeUpdateProgress$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;"}
   )
   static final class subscribeBikeUpdateProgress$2 extends SuspendLambda implements Function2<BikeUpdateProgress, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BikeUpdateServiceBes2 this$0;

      subscribeBikeUpdateProgress$2(BikeUpdateServiceBes2 $receiver, Continuation $completion) {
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
               BikeUpdateProgress it = (BikeUpdateProgress)this.L$0;
               BikeUpdateServiceBes2.access$getProgress$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeUpdateServiceBes2.subscribeBikeUpdateProgress$2 lambda = new BikeUpdateServiceBes2.subscribeBikeUpdateProgress$2(this.this$0, $completion);
         lambda.L$0 = value;
         return (Continuation<Unit>)(Object)lambda;
      }

      @Nullable
      public final Object invoke(@NotNull BikeUpdateProgress p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeUpdateServiceBes2.subscribeBikeUpdateProgress$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
