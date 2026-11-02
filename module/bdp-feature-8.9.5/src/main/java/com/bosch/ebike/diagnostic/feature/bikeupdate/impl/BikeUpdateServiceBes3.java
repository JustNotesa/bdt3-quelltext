package com.bosch.ebike.diagnostic.feature.bikeupdate.impl;

import com.bosch.ebike.bes3.messagebus.ComponentSoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.Resource.PathBased;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateComponentStatus;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.ConnectModule;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Display;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Motor;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashFlags;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.ComponentDisconnected;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.FilesystemCorrupted;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.FilesystemError;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.LastDownloadFailed;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.LowBbp1Charge;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.LowBbp2Charge;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.LowBrcCharge;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors.ResourceInvalid;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs.Direct;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.codec.digest.DigestUtils;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014J\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0000\u00a2\u0006\u0002\b\u000fJ\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u00162\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\u001c\u0010\u001e\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020 0\u001f0\u001cH\u0002J6\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\"0\u00112\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0$2\u0006\u0010'\u001a\u00020(J\f\u0010)\u001a\u00020**\u00020+H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "bikeFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;)V",
         "doInit",
         "",
         "encodeBikeFlashError",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "it",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "encodeBikeFlashError$bdp_feature",
         "fixName",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "",
         "p",
         "Ljava/nio/file/Path;",
         "fromBes3SoftwareUpdateStatus",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentProgress;",
         "softwareUpdateStatus",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateStatus;",
         "getUpdateStatus",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
         "overallProgress",
         "Lkotlin/Pair;",
         "",
         "startTransfer",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "allUpdateFiles",
         "",
         "involvedComponents",
         "Lcom/bosch/ebike/diagnostic/service/bes3/IbdUpdateComponentIdBes3;",
         "forceFlash",
         "",
         "toIbdUpdateComponentStatus",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateComponentStatus;",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentUpdateStateEnumType$ComponentUpdateStateEnum;",
         "Companion",
         "bdp-feature"
   }
)
public final class BikeUpdateServiceBes3 extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] componentUpdateStateMapping = new int[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.values().length];
         componentUpdateStateMapping[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.COMPONENT_NOT_AVAILABLE.ordinal()] = 1;
         componentUpdateStateMapping[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_NOT_AVAILABLE.ordinal()] = 2;
         componentUpdateStateMapping[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_PENDING.ordinal()] = 3;
         componentUpdateStateMapping[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_RUNNING.ordinal()] = 4;
         componentUpdateStateMapping[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_FINISHED_SUCCESSFULLY.ordinal()] = 5;
         componentUpdateStateMapping[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_FINISHED_ERROR.ordinal()] = 6;
         componentUpdateStateMapping[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UNRECOGNIZED.ordinal()] = 7;
         $EnumSwitchMapping$0 = componentUpdateStateMapping;
      }
   }

   @NotNull
   public static final BikeUpdateServiceBes3.Companion Companion = new BikeUpdateServiceBes3.Companion(null);
   @NotNull
   private final Bus bus;
   @NotNull
   private final Settings settings;
   @NotNull
   private final BikeFlashService bikeFlashService;
   @NotNull
   private static final Regex BIKE_RESOURCE_FILENAME_VALIDATOR = new Regex("[0-9a-fA-F]{32}\\.(ccf|ucf)");
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeUpdateServiceBes3.class);

   @Inject
   private BikeUpdateServiceBes3(Bus bus, Settings settings, BikeFlashService bikeFlashService) {
      super(CollectionsKt.listOf(bikeFlashService));
      this.bus = bus;
      this.settings = settings;
      this.bikeFlashService = bikeFlashService;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Flow<BikeUpdateProgress> getUpdateStatus() {
      return FlowKt.flowCombine(
         FlowKt.filterNotNull(BusFlowKt.busFlow(this.bus, RemoteControl.INSTANCE.getDataPoints().getSoftwareUpdateStatus())),
         this.overallProgress(),
         new BikeUpdateServiceBes3.getUpdateStatus$1(this, null)
      );
   }

   private final Flow<Pair<BikeUpdateResult, Double>> overallProgress() {
      Flow $this$flatMapLatest$iv = this.bikeFlashService.getCurrentProgress();
      return FlowKt.transformLatest($this$flatMapLatest$iv, new BikeUpdateServiceBes3$overallProgress$$inlined$flatMapLatest$1(null, this));
   }

   @NotNull
   public final BikeUpdateResult encodeBikeFlashError$bdp_feature(@NotNull ErrorResult it) {
      Intrinsics.checkNotNullParameter(it, "it");
      ErrorResult errorResult = it;
      BikeUpdateResult result;
      if (Intrinsics.areEqual(errorResult, LowBrcCharge.INSTANCE)) {
         result = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BRC_CHARGE, null, 2, null);
      } else if (Intrinsics.areEqual(errorResult, LowBbp1Charge.INSTANCE)) {
         result = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP1_CHARGE, null, 2, null);
      } else if (Intrinsics.areEqual(errorResult, LowBbp2Charge.INSTANCE)) {
         result = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP2_CHARGE, null, 2, null);
      } else if ((
            (Intrinsics.areEqual(errorResult, ResourceInvalid.INSTANCE) ? true : Intrinsics.areEqual(errorResult, FilesystemError.INSTANCE))
               ? true
               : Intrinsics.areEqual(errorResult, FilesystemCorrupted.INSTANCE)
         )
         ? true
         : Intrinsics.areEqual(errorResult, LastDownloadFailed.INSTANCE)) {
         result = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_TRANSFER_FAILED, null, 2, null);
      } else if (errorResult instanceof ComponentDisconnected) {
         result = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_COMPONENT_DISCONNECTED, ((ComponentDisconnected)it).getComponents());
      } else {
         LOGGER.error("other error during bike flash: {}", it);
         result = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.OTHER_ERROR, null, 2, null);
      }

      return result;
   }

   private final Map<IbdUpdateComponentId, BikeUpdateComponentProgress> fromBes3SoftwareUpdateStatus(SoftwareUpdateStatus softwareUpdateStatus) {
      Pair[] componentProgress = new Pair[]{
         TuplesKt.to(
            com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.RemoteControl.INSTANCE, softwareUpdateStatus.getRemoteControlUpdateStatus()
         ),
         TuplesKt.to(Motor.INSTANCE, softwareUpdateStatus.getDriveUnitUpdateStatus()),
         TuplesKt.to(BatteryOne.INSTANCE, softwareUpdateStatus.getBatteryPack1UpdateStatus()),
         TuplesKt.to(BatteryTwo.INSTANCE, softwareUpdateStatus.getBatteryPack2UpdateStatus()),
         TuplesKt.to(Display.INSTANCE, softwareUpdateStatus.getHeadUnitUpdateStatus()),
         TuplesKt.to(AntiLockBrakeSystem.INSTANCE, softwareUpdateStatus.getAntiLockBrakeSystemUpdateStatus()),
         TuplesKt.to(ConnectModule.INSTANCE, softwareUpdateStatus.getConnectModuleUpdateStatus())
      };
      Map rawState = MapsKt.mapOf(componentProgress);
      Map $this$mapNotNull$iv = rawState;
      Map $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      Map $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;

      for (Entry element$iv$iv$iv : ((Map<?, ?>)$this$forEach$iv$iv$iv).entrySet()) {
         Entry element$iv$iv = element$iv$iv$iv;
         Entry entry = element$iv$iv;
         Bes3Component component = (Bes3Component)entry.getKey();
         ComponentSoftwareUpdateStatus it = (ComponentSoftwareUpdateStatus)entry.getValue();
         IbdUpdateComponentId componentId = new IbdUpdateComponentIdBes3(component);
         int updateProgress = it.getUpdateProgress();
         ComponentUpdateStateEnum updateState = it.getUpdateState();
         Intrinsics.checkNotNullExpressionValue(updateState, "it.updateState");
         Pair componentProgressEntry = TuplesKt.to(componentId, new BikeUpdateComponentProgress(updateProgress, this.toIbdUpdateComponentStatus(updateState)));
         if (componentProgressEntry != null) {
            Object it$iv$iv = componentProgressEntry;
            destination$iv$iv.add(it$iv$iv);
         }
      }

      return MapsKt.toMap(destination$iv$iv);
   }

   private final BikeUpdateComponentStatus toIbdUpdateComponentStatus(ComponentUpdateStateEnum $this$toIbdUpdateComponentStatus) {
      return switch (BikeUpdateServiceBes3.WhenMappings.$EnumSwitchMapping$0[$this$toIbdUpdateComponentStatus.ordinal()]) {
         case 1 -> BikeUpdateComponentStatus.COMPONENT_NOT_AVAILABLE;
         case 2 -> BikeUpdateComponentStatus.IDLE;
         case 3 -> BikeUpdateComponentStatus.IDLE;
         case 4 -> BikeUpdateComponentStatus.RUNNING;
         case 5 -> BikeUpdateComponentStatus.FINISHED_SUCCESSFULLY;
         case 6 -> BikeUpdateComponentStatus.FINISHED_ERROR;
         case 7 -> BikeUpdateComponentStatus.FINISHED_ERROR;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final Either<ErrorResult, SubscribableProgress> startTransfer(
      @NotNull List<? extends Path> allUpdateFiles, @NotNull List<IbdUpdateComponentIdBes3> involvedComponents, boolean forceFlash
   ) {
      Intrinsics.checkNotNullParameter(allUpdateFiles, "allUpdateFiles");
      Intrinsics.checkNotNullParameter(involvedComponents, "involvedComponents");
      AbstractService this_$iv = this;

      Either transferResult;
      try {
         Either filesResult = ((Either)((java.util.stream.Stream)allUpdateFiles.stream().map(($a0) -> startTransfer$lambda$9$lambda$5(this, (Path)$a0))).collect(EitherUtils.setCollectDirect()))
            .andThen(($a0) -> startTransfer$lambda$9$lambda$8(this, involvedComponents, forceFlash, (Set)$a0));
         Intrinsics.checkNotNullExpressionValue(filesResult, "allUpdateFiles.stream().\u2026ght { it.progress }\n    }");
         transferResult = filesResult;
      } catch (Throwable e$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
            Either interruptedResult = Either.left(new Interrupted(msg$iv));
            Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            transferResult = interruptedResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
            Either exceptionResult = Either.left(new ExceptionThrown(e$iv));
            Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            transferResult = exceptionResult;
         }
      }

      return transferResult;
   }

   private final Either<ErrorResult, String> fixName(Path p) {
      String filename = p.getFileName().toString();
      if (filename.length() >= 36) {
         String filenameMax36Raw = filename.substring(filename.length() - 36);
         Intrinsics.checkNotNullExpressionValue(filenameMax36Raw, "this as java.lang.String).substring(startIndex)");
         String filenameMax36 = filenameMax36Raw;
         if (BIKE_RESOURCE_FILENAME_VALIDATOR.matches(filenameMax36)) {
            Either validNameResult = Either.right(filenameMax36);
            Intrinsics.checkNotNullExpressionValue(validNameResult, "right(filenameMax36)");
            return validNameResult;
         }
      }

      Either nameResult;
      try {
         byte[] checksum = DigestUtils.sha256(Files.newInputStream(p));
         String extensionOrHash = filename.substring(KotlinBruecke.StringsKt_lastIndexOf$default(filename, '.', 0, false, 6, null));
         Intrinsics.checkNotNullExpressionValue(extensionOrHash, "this as java.lang.String).substring(startIndex)");
         String fileExtension = extensionOrHash;
         extensionOrHash = Hex.toHexString(checksum);
         Intrinsics.checkNotNullExpressionValue(extensionOrHash, "toHexString(checksum)");
         String hashHex = extensionOrHash;
         byte startIndex = 0;
         byte endIndex = 32;
         extensionOrHash = hashHex.substring(startIndex, endIndex);
         Intrinsics.checkNotNullExpressionValue(extensionOrHash, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         nameResult = Either.right(extensionOrHash + fileExtension);
         Intrinsics.checkNotNullExpressionValue(nameResult, "{\n      val checksum = D\u20262) + fileExtension)\n    }");
         nameResult = nameResult;
      } catch (IOException e) {
         LOGGER.error("Error calculating checksum", e);
         Either exceptionResult = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         nameResult = exceptionResult;
      }

      return nameResult;
   }

   private static final Object overallProgress$lambda$2$lambda$1$lambda$0(BikeUpdateResult p0, double p1, Continuation $completion) {
      return new Pair<>(p0, Boxing.boxDouble(p1));
   }

   private static final Either startTransfer$lambda$9$lambda$5$lambda$4(BikeUpdateServiceBes3 this$0, Path $it, String name) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bus busService = this$0.bus;
      Method method = RegisterResource.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(name, "name");
      Intrinsics.checkNotNullExpressionValue($it, "it");
      return busService.rpcSync(method, new PathBased(name, $it));
   }

   private static final Either startTransfer$lambda$9$lambda$5(BikeUpdateServiceBes3 this$0, Path it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return this$0.fixName(it).andThen(($a0) -> startTransfer$lambda$9$lambda$5$lambda$4(this$0, it, (String)$a0));
   }

   private static final SubscribableProgress startTransfer$lambda$9$lambda$8$lambda$7(Bes3BikeUpdate it) {
      return it.getProgress();
   }

   private static final Either startTransfer$lambda$9$lambda$8(BikeUpdateServiceBes3 this$0, List $involvedComponents, boolean $forceFlash, Set resources) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($involvedComponents, "$involvedComponents");
      Iterable $this$map$iv = $involvedComponents;
      BikeFlashService flashService = this$0.bikeFlashService;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdUpdateComponentIdBes3 it = (IbdUpdateComponentIdBes3)item$iv$iv;
         Collection destination = destination$iv$iv;
         destination.add(it.getBase());
      }

      Set baseComponents = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      Intrinsics.checkNotNullExpressionValue(resources, "resources");
      Set emptyConfigCcfs = SetsKt.emptySet();
      BikeFlashFlags flags = new BikeFlashFlags(true, true, false, $forceFlash, this$0.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs).longValue());
      Object brcBackup = null;
      Set configCcfs = emptyConfigCcfs;
      Set filesInManifest = resources;
      Set expectedComponents = baseComponents;
      return flashService.uploadAndApplyResources(new Direct(expectedComponents, filesInManifest, configCcfs, (byte[])brcBackup, flags), null)
         .mapRight(BikeUpdateServiceBes3::startTransfer$lambda$9$lambda$8$lambda$7);
   }

   public static final Regex access$getBIKE_RESOURCE_FILENAME_VALIDATOR$cp() {
      return BIKE_RESOURCE_FILENAME_VALIDATOR;
   }

   public static final Map access$fromBes3SoftwareUpdateStatus(BikeUpdateServiceBes3 $this, SoftwareUpdateStatus softwareUpdateStatus) {
      return $this.fromBes3SoftwareUpdateStatus(softwareUpdateStatus);
   }

   public static final Object access$overallProgress$lambda$2$lambda$1$lambda$0(BikeUpdateResult p0, double p1, Continuation $completion) {
      return overallProgress$lambda$2$lambda$1$lambda$0(p0, p1, $completion);
   }

   public static final CoroutineScope access$getScope(BikeUpdateServiceBes3 $this) {
      return $this.getScope();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes3$Companion;",
            "",
            "()V",
            "BIKE_RESOURCE_FILENAME_VALIDATOR",
            "Lkotlin/text/Regex;",
            "getBIKE_RESOURCE_FILENAME_VALIDATOR",
            "()Lkotlin/text/Regex;",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "bdp-feature"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Regex getBIKE_RESOURCE_FILENAME_VALIDATOR() {
         return BikeUpdateServiceBes3.access$getBIKE_RESOURCE_FILENAME_VALIDATOR$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "BikeUpdateServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3$getUpdateStatus$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
            "softwareUpdateStatus",
            "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateStatus;",
            "<name for destructuring parameter 1>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
            ""
      }
   )
   static final class getUpdateStatus$1
      extends SuspendLambda
      implements Function3<SoftwareUpdateStatus, Pair<BikeUpdateResult, Double>, Continuation<? super BikeUpdateProgress>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final BikeUpdateServiceBes3 this$0;

      getUpdateStatus$1(BikeUpdateServiceBes3 $receiver, Continuation $completion) {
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
               SoftwareUpdateStatus softwareUpdateStatus = (SoftwareUpdateStatus)this.L$0;
               Pair pair = (Pair)this.L$1;
               BikeUpdateResult overallState = (BikeUpdateResult)pair.component1();
               double overallProgress = ((Number)pair.component2()).doubleValue();
               return new BikeUpdateProgress(
                  overallProgress, overallState, BikeUpdateServiceBes3.access$fromBes3SoftwareUpdateStatus(this.this$0, softwareUpdateStatus)
               );
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @NotNull SoftwareUpdateStatus p1, @NotNull Pair<BikeUpdateResult, Double> p2, @Nullable Continuation<? super BikeUpdateProgress> p3
      ) {
         BikeUpdateServiceBes3.getUpdateStatus$1 lambda = new BikeUpdateServiceBes3.getUpdateStatus$1(this.this$0, p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Funktionsreferenz auf den Pair-Konstruktor (suspend, adaptiert)
   static final class overallProgress$1$1$2
      extends kotlin.jvm.internal.AdaptedFunctionReference
      implements kotlin.jvm.functions.Function3, kotlin.coroutines.jvm.internal.SuspendFunction {
      public static final overallProgress$1$1$2 INSTANCE = new overallProgress$1$1$2();

      overallProgress$1$1$2() {
         super(3, kotlin.Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
      }

      public final Object invoke(BikeUpdateResult p0, double p1, Continuation $completion) {
         return BikeUpdateServiceBes3.access$overallProgress$lambda$2$lambda$1$lambda$0(p0, p1, $completion);
      }

      // Bruecke wie im Bytecode: javac erzeugt die Object-Bruecke (invoke(Object x3)) selbst
      @Override
      public Object invoke(Object p0, Object p1, Object p2) {
         return this.invoke((BikeUpdateResult)p0, ((Number)p1).doubleValue(), (Continuation)p2);
      }
   }

   @DebugMetadata(
      f = "BikeUpdateServiceBes3.kt",
      l = 110,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3$overallProgress$1$1$progress$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", ""}
   )
   static final class overallProgress$1$1$progress$1
      extends SuspendLambda
      implements Function2<ProducerScope<? super Double>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Bes3BikeUpdate $bes3BikeUpdate;
      final BikeUpdateServiceBes3 this$0;

      overallProgress$1$1$progress$1(Bes3BikeUpdate $bes3BikeUpdate, BikeUpdateServiceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.$bes3BikeUpdate = $bes3BikeUpdate;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ProducerScope $this$callbackFlow = (ProducerScope)this.L$0;
               this.$bes3BikeUpdate
                  .getProgress()
                  .subscribeAndReadProgress(new BikeUpdateServiceBes3.overallProgress$1$1$progress$1.$1(this.this$0, $this$callbackFlow));
               Continuation continuation = this;
               this.label = 1;
               if (KotlinBruecke.ProduceKt_awaitClose$default($this$callbackFlow, null, continuation, 1, null) == suspended) {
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
         BikeUpdateServiceBes3.overallProgress$1$1$progress$1 lambda = new BikeUpdateServiceBes3.overallProgress$1$1$progress$1(
            this.$bes3BikeUpdate, this.this$0, $completion
         );
         lambda.L$0 = value;
         return (Continuation<Unit>)(Object)lambda;
      }

      @Nullable
      public final Object invoke(@NotNull ProducerScope<? super Double> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeUpdateServiceBes3.overallProgress$1$1$progress$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "it", "", "accept"}
      )
      static final class $1 implements DoubleConsumer {
         final BikeUpdateServiceBes3 this$0;
         final ProducerScope<Double> $$this$callbackFlow;

         $1(BikeUpdateServiceBes3 $receiver, ProducerScope $$this$callbackFlow) {
            this.this$0 = $receiver;
            this.$$this$callbackFlow = $$this$callbackFlow;
         }

         @Override
         public final void accept(double it) {
            KotlinBruecke.BuildersKt_launch$default(
               BikeUpdateServiceBes3.access$getScope(this.this$0),
               null,
               null,
               new BikeUpdateServiceBes3$overallProgress$1$1$progress$1$$1$$1(this.$$this$callbackFlow, it, null),
               3,
               null
            );
         }
      }
   }

   @DebugMetadata(
      f = "BikeUpdateServiceBes3.kt",
      l = {93, 104},
      i = 0,
      s = "L$0",
      n = "$this$callbackFlow",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3$overallProgress$1$1$state$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;"}
   )
   static final class overallProgress$1$1$state$1
      extends SuspendLambda
      implements Function2<ProducerScope<? super BikeUpdateResult>, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Bes3BikeUpdate $bes3BikeUpdate;
      final BikeUpdateServiceBes3 this$0;

      overallProgress$1$1$state$1(Bes3BikeUpdate $bes3BikeUpdate, BikeUpdateServiceBes3 $receiver, Continuation $completion) {
         super(2, $completion);
         this.$bes3BikeUpdate = $bes3BikeUpdate;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ProducerScope $this$callbackFlow;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$callbackFlow = (ProducerScope)this.L$0;
               Continuation sendContinuation = this;
               this.L$0 = $this$callbackFlow;
               this.label = 1;
               if ($this$callbackFlow.send(null, sendContinuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               $this$callbackFlow = (ProducerScope)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         this.$bes3BikeUpdate
            .getProgress()
            .subscribeAndReadCompleted(new BikeUpdateServiceBes3.overallProgress$1$1$state$1.$1<>(this.$bes3BikeUpdate, this.this$0, $this$callbackFlow));
         this.$bes3BikeUpdate
            .getProgress()
            .subscribeAndReadAborted(new BikeUpdateServiceBes3.overallProgress$1$1$state$1.$2<>(this.this$0, $this$callbackFlow));
         Continuation awaitCloseContinuation = this;
         this.L$0 = null;
         this.label = 2;
         return KotlinBruecke.ProduceKt_awaitClose$default($this$callbackFlow, null, awaitCloseContinuation, 1, null) == suspended ? suspended : Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeUpdateServiceBes3.overallProgress$1$1$state$1 lambda = new BikeUpdateServiceBes3.overallProgress$1$1$state$1(
            this.$bes3BikeUpdate, this.this$0, $completion
         );
         lambda.L$0 = value;
         return (Continuation<Unit>)(Object)lambda;
      }

      @Nullable
      public final Object invoke(@NotNull ProducerScope<? super BikeUpdateResult> p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeUpdateServiceBes3.overallProgress$1$1$state$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
         d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Boolean;)V"}
      )
      static final class $1<T> implements Consumer<Boolean> {
         final Bes3BikeUpdate $bes3BikeUpdate;
         final BikeUpdateServiceBes3 this$0;
         final ProducerScope<BikeUpdateResult> $$this$callbackFlow;

         $1(Bes3BikeUpdate $bes3BikeUpdate, BikeUpdateServiceBes3 $receiver, ProducerScope $$this$callbackFlow) {
            this.$bes3BikeUpdate = $bes3BikeUpdate;
            this.this$0 = $receiver;
            this.$$this$callbackFlow = $$this$callbackFlow;
         }

         public final void accept(Boolean it) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            if (it && !this.$bes3BikeUpdate.getProgress().isAborted()) {
               KotlinBruecke.BuildersKt_launch$default(
                  BikeUpdateServiceBes3.access$getScope(this.this$0),
                  null,
                  null,
                  new BikeUpdateServiceBes3$overallProgress$1$1$state$1$$1$$1(this.$$this$callbackFlow, null),
                  3,
                  null
               );
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005",
         d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;", "kotlin.jvm.PlatformType", "accept"}
      )
      static final class $2<T> implements Consumer<ErrorResult> {
         final BikeUpdateServiceBes3 this$0;
         final ProducerScope<BikeUpdateResult> $$this$callbackFlow;

         $2(BikeUpdateServiceBes3 $receiver, ProducerScope $$this$callbackFlow) {
            this.this$0 = $receiver;
            this.$$this$callbackFlow = $$this$callbackFlow;
         }

         public final void accept(ErrorResult it) {
            if (it != null) {
               KotlinBruecke.BuildersKt_launch$default(
                  BikeUpdateServiceBes3.access$getScope(this.this$0),
                  null,
                  null,
                  new BikeUpdateServiceBes3$overallProgress$1$1$state$1$$2$$1(this.$$this$callbackFlow, this.this$0, it, null),
                  3,
                  null
               );
            }
         }
      }
   }
}
