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
         int[] var0 = new int[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.values().length];
         var0[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.COMPONENT_NOT_AVAILABLE.ordinal()] = 1;
         var0[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_NOT_AVAILABLE.ordinal()] = 2;
         var0[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_PENDING.ordinal()] = 3;
         var0[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_RUNNING.ordinal()] = 4;
         var0[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_FINISHED_SUCCESSFULLY.ordinal()] = 5;
         var0[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UPDATE_FINISHED_ERROR.ordinal()] = 6;
         var0[com.bosch.ebike.bes3.messagebus.ComponentUpdateStateEnumType.ComponentUpdateStateEnum.UNRECOGNIZED.ordinal()] = 7;
         $EnumSwitchMapping$0 = var0;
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
      int $i$f$flatMapLatest = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new BikeUpdateServiceBes3$overallProgress$$inlined$flatMapLatest$1(null, this));
   }

   @NotNull
   public final BikeUpdateResult encodeBikeFlashError$bdp_feature(@NotNull ErrorResult it) {
      Intrinsics.checkNotNullParameter(it, "it");
      ErrorResult var2 = it;
      BikeUpdateResult var10000;
      if (Intrinsics.areEqual(var2, LowBrcCharge.INSTANCE)) {
         var10000 = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BRC_CHARGE, null, 2, null);
      } else if (Intrinsics.areEqual(var2, LowBbp1Charge.INSTANCE)) {
         var10000 = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP1_CHARGE, null, 2, null);
      } else if (Intrinsics.areEqual(var2, LowBbp2Charge.INSTANCE)) {
         var10000 = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_LOW_BBP2_CHARGE, null, 2, null);
      } else if ((
            (Intrinsics.areEqual(var2, ResourceInvalid.INSTANCE) ? true : Intrinsics.areEqual(var2, FilesystemError.INSTANCE))
               ? true
               : Intrinsics.areEqual(var2, FilesystemCorrupted.INSTANCE)
         )
         ? true
         : Intrinsics.areEqual(var2, LastDownloadFailed.INSTANCE)) {
         var10000 = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_TRANSFER_FAILED, null, 2, null);
      } else if (var2 instanceof ComponentDisconnected) {
         var10000 = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ERROR_COMPONENT_DISCONNECTED, ((ComponentDisconnected)it).getComponents());
      } else {
         LOGGER.error("other error during bike flash: {}", it);
         var10000 = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.OTHER_ERROR, null, 2, null);
      }

      return var10000;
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
      int $i$f$mapNotNull = 0;
      Map $this$mapNotNullTo$iv$iv = $this$mapNotNull$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$mapNotNullTo = 0;
      Map $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
      int $i$f$forEach = 0;

      for (Entry element$iv$iv$iv : ((Map<?, ?>)$this$forEach$iv$iv$iv).entrySet()) {
         Entry element$iv$iv = element$iv$iv$iv;
         int $i$a$$forEach$MapsKt___MapsKt$mapNotNullTo$1$iv$iv = 0;
         Entry var15 = element$iv$iv;
         int $i$a$$mapNotNull$BikeUpdateServiceBes3$fromBes3SoftwareUpdateStatus$componentProgress$1 = 0;
         Bes3Component component = (Bes3Component)var15.getKey();
         ComponentSoftwareUpdateStatus it = (ComponentSoftwareUpdateStatus)var15.getValue();
         IbdUpdateComponentId var10000 = new IbdUpdateComponentIdBes3(component);
         int var10003 = it.getUpdateProgress();
         ComponentUpdateStateEnum var10005 = it.getUpdateState();
         Intrinsics.checkNotNullExpressionValue(var10005, "it.updateState");
         Pair var22 = TuplesKt.to(var10000, new BikeUpdateComponentProgress(var10003, this.toIbdUpdateComponentStatus(var10005)));
         if (var22 != null) {
            Object it$iv$iv = var22;
            int $i$a$$let$MapsKt___MapsKt$mapNotNullTo$1$1$iv$iv = 0;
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
      int $i$f$safe = 0;

      Either var7;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$BikeUpdateServiceBes3$startTransfer$1 = 0;
         Either var13 = ((Either)((java.util.stream.Stream)allUpdateFiles.stream().map(($a0) -> startTransfer$lambda$9$lambda$5(this, (Path)$a0))).collect(EitherUtils.setCollectDirect()))
            .andThen(($a0) -> startTransfer$lambda$9$lambda$8(this, involvedComponents, forceFlash, (Set)$a0));
         Intrinsics.checkNotNullExpressionValue(var13, "allUpdateFiles.stream().\u2026ght { it.progress }\n    }");
         var7 = var13;
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
         Either var12 = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(var12, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var7 = var12;
      } catch (Throwable e$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var7 = var10000;
      }

      return var7;
   }

   private final Either<ErrorResult, String> fixName(Path p) {
      String filename = p.getFileName().toString();
      if (filename.length() >= 36) {
         String var10000 = filename.substring(filename.length() - 36);
         Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).substring(startIndex)");
         String filenameMax36 = var10000;
         if (BIKE_RESOURCE_FILENAME_VALIDATOR.matches(filenameMax36)) {
            Either var16 = Either.right(filenameMax36);
            Intrinsics.checkNotNullExpressionValue(var16, "right(filenameMax36)");
            return var16;
         }
      }

      Either var10;
      try {
         byte[] checksum = DigestUtils.sha256(Files.newInputStream(p));
         String var13 = filename.substring(KotlinBruecke.StringsKt_lastIndexOf$default(filename, '.', 0, false, 6, null));
         Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String).substring(startIndex)");
         String fileExtension = var13;
         var13 = Hex.toHexString(checksum);
         Intrinsics.checkNotNullExpressionValue(var13, "toHexString(checksum)");
         String var6 = var13;
         byte var7 = 0;
         byte var8 = 32;
         var13 = var6.substring(var7, var8);
         Intrinsics.checkNotNullExpressionValue(var13, "this as java.lang.String\u2026ing(startIndex, endIndex)");
         var10 = Either.right(var13 + fileExtension);
         Intrinsics.checkNotNullExpressionValue(var10, "{\n      val checksum = D\u20262) + fileExtension)\n    }");
         var10 = var10;
      } catch (IOException e) {
         LOGGER.error("Error calculating checksum", e);
         Either var12 = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(var12, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         var10 = var12;
      }

      return var10;
   }

   private static final Object overallProgress$lambda$2$lambda$1$lambda$0(BikeUpdateResult p0, double p1, Continuation $completion) {
      return new Pair<>(p0, Boxing.boxDouble(p1));
   }

   private static final Either startTransfer$lambda$9$lambda$5$lambda$4(BikeUpdateServiceBes3 this$0, Path $it, String name) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bus var10000 = this$0.bus;
      Method var10001 = RegisterResource.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(name, "name");
      Intrinsics.checkNotNullExpressionValue($it, "it");
      return var10000.rpcSync(var10001, new PathBased(name, $it));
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
      BikeFlashService var13 = this$0.bikeFlashService;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         IbdUpdateComponentIdBes3 it = (IbdUpdateComponentIdBes3)item$iv$iv;
         Collection var14 = destination$iv$iv;
         int $i$a$$map$BikeUpdateServiceBes3$startTransfer$1$2$1 = 0;
         var14.add(it.getBase());
      }

      Set var10001 = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
      Intrinsics.checkNotNullExpressionValue(resources, "resources");
      Set var10003 = SetsKt.emptySet();
      BikeFlashFlags var15 = new BikeFlashFlags(true, true, false, $forceFlash, this$0.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs).longValue());
      Object var16 = null;
      Set var17 = var10003;
      Set var18 = resources;
      Set var19 = var10001;
      return var13.uploadAndApplyResources(new Direct(var19, var18, var17, (byte[])var16, var15), null)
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
               Pair var3 = (Pair)this.L$1;
               BikeUpdateResult overallState = (BikeUpdateResult)var3.component1();
               double overallProgress = ((Number)var3.component2()).doubleValue();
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
         BikeUpdateServiceBes3.getUpdateStatus$1 var4 = new BikeUpdateServiceBes3.getUpdateStatus$1(this.this$0, p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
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
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               ProducerScope $this$callbackFlow = (ProducerScope)this.L$0;
               this.$bes3BikeUpdate
                  .getProgress()
                  .subscribeAndReadProgress(new BikeUpdateServiceBes3.overallProgress$1$1$progress$1.$1(this.this$0, $this$callbackFlow));
               Continuation var10002 = this;
               this.label = 1;
               if (KotlinBruecke.ProduceKt_awaitClose$default($this$callbackFlow, null, var10002, 1, null) == var3) {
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
         BikeUpdateServiceBes3.overallProgress$1$1$progress$1 var3 = new BikeUpdateServiceBes3.overallProgress$1$1$progress$1(
            this.$bes3BikeUpdate, this.this$0, $completion
         );
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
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
               new BikeUpdateServiceBes3.overallProgress$1$1$progress$1.$1.$1$1(this.$$this$callbackFlow, it, null),
               3,
               null
            );
         }

         @DebugMetadata(
            f = "BikeUpdateServiceBes3.kt",
            l = 108,
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3$overallProgress$1$1$progress$1$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
            d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final ProducerScope<Double> $$this$callbackFlow;
            final double $it;

            $1$1(ProducerScope $$this$callbackFlow, double $it, Continuation $completion) {
               super(2, $completion);
               this.$$this$callbackFlow = $$this$callbackFlow;
               this.$it = $it;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProducerScope var10000 = this.$$this$callbackFlow;
                     Double var10001 = Boxing.boxDouble(this.$it);
                     Continuation var10002 = this;
                     this.label = 1;
                     if (var10000.send(var10001, var10002) == var2) {
                        return var2;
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
               return (Continuation<Unit>)(Object)new BikeUpdateServiceBes3.overallProgress$1$1$progress$1.$1.$1$1(this.$$this$callbackFlow, this.$it, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((BikeUpdateServiceBes3.overallProgress$1$1$progress$1.$1.$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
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
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         ProducerScope $this$callbackFlow;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               $this$callbackFlow = (ProducerScope)this.L$0;
               Continuation var10002 = this;
               this.L$0 = $this$callbackFlow;
               this.label = 1;
               if ($this$callbackFlow.send(null, var10002) == var3) {
                  return var3;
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
         Continuation var4 = this;
         this.L$0 = null;
         this.label = 2;
         return KotlinBruecke.ProduceKt_awaitClose$default($this$callbackFlow, null, var4, 1, null) == var3 ? var3 : Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeUpdateServiceBes3.overallProgress$1$1$state$1 var3 = new BikeUpdateServiceBes3.overallProgress$1$1$state$1(
            this.$bes3BikeUpdate, this.this$0, $completion
         );
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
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
                  new BikeUpdateServiceBes3.overallProgress$1$1$state$1.$1.$1$1(this.$$this$callbackFlow, null),
                  3,
                  null
               );
            }
         }

         @DebugMetadata(
            f = "BikeUpdateServiceBes3.kt",
            l = 96,
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3$overallProgress$1$1$state$1$1$1"
         )
         @Metadata(
            mv = {1, 7, 1},
            k = 3,
            xi = 48,
            d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
            d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
         )
         static final class $1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final ProducerScope<BikeUpdateResult> $$this$callbackFlow;

            $1$1(ProducerScope $$this$callbackFlow, Continuation $completion) {
               super(2, $completion);
               this.$$this$callbackFlow = $$this$callbackFlow;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProducerScope var10000 = this.$$this$callbackFlow;
                     BikeUpdateResult var10001 = new BikeUpdateResult(BikeUpdateResult.BikeUpdateFinishedReason.ALL_OK, null, 2, null);
                     Continuation var10002 = this;
                     this.label = 1;
                     if (var10000.send(var10001, var10002) == var2) {
                        return var2;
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
               return (Continuation<Unit>)(Object)new BikeUpdateServiceBes3.overallProgress$1$1$state$1.$1.$1$1(this.$$this$callbackFlow, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((BikeUpdateServiceBes3.overallProgress$1$1$state$1.$1.$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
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
                  new BikeUpdateServiceBes3.overallProgress$1$1$state$1.$2.$1(this.$$this$callbackFlow, this.this$0, it, null),
                  3,
                  null
               );
            }
         }

         @DebugMetadata(
            f = "BikeUpdateServiceBes3.kt",
            l = 101,
            i = {},
            s = {},
            n = {},
            m = "invokeSuspend",
            c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3$overallProgress$1$1$state$1$2$1"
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
            final ProducerScope<BikeUpdateResult> $$this$callbackFlow;
            final BikeUpdateServiceBes3 this$0;
            final ErrorResult $it;

            $1(ProducerScope $$this$callbackFlow, BikeUpdateServiceBes3 $receiver, ErrorResult $it, Continuation $completion) {
               super(2, $completion);
               this.$$this$callbackFlow = $$this$callbackFlow;
               this.this$0 = $receiver;
               this.$it = $it;
            }

            @Nullable
            @Override
            public final Object invokeSuspend(@NotNull Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     ProducerScope var10000 = this.$$this$callbackFlow;
                     BikeUpdateServiceBes3 var10001 = this.this$0;
                     ErrorResult var10002 = this.$it;
                     Intrinsics.checkNotNullExpressionValue(this.$it, "it");
                     BikeUpdateResult var3 = var10001.encodeBikeFlashError$bdp_feature(var10002);
                     Continuation var4 = this;
                     this.label = 1;
                     if (var10000.send(var3, var4) == var2) {
                        return var2;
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
               return (Continuation<Unit>)(Object)new BikeUpdateServiceBes3.overallProgress$1$1$state$1.$2.$1(this.$$this$callbackFlow, this.this$0, this.$it, $completion);
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
               return ((BikeUpdateServiceBes3.overallProgress$1$1$state$1.$2.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }
      }
   }
}
