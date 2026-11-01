package com.bosch.ebike.diagnostic.feature.bikeupdate.api;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Bes2UpdateDownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.SimpleDownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2ComponentFirmware;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.Bes2DuApplication;
import com.bosch.ebike.diagnostic.bdp.domain.service.releaseset.ComponentUpdateCheckStatus;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.CommonFileSystem;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateInstallationReport;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateResult;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.IbdBikeUpdateServiceBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.IbdBikeUpdateServiceBes3;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfo;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateReleaseSetInfoBes3;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetService;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.api.ReleaseSetServiceBes3;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okhttp3.Call;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u000289BO\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\u001c\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020!0\u00172\u0006\u0010\"\u001a\u00020#H\u0002J2\u0010$\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00190%2\u0018\u0010'\u001a\u0014\u0012\u0004\u0012\u00020&\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00190%J\u0012\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010*\u001a\u00020+H\u0002J\u001a\u0010,\u001a\u0016\u0012\u0004\u0012\u00020\u0018\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0017J\u000e\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020/J5\u0010-\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0\u00172\u0006\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u000204H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00105J\u000e\u00106\u001a\u00020\u001e2\u0006\u00100\u001a\u00020\u001aJ\u0006\u00107\u001a\u00020\u001eR+\u0010\u0015\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0018\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00170\u00168F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006:",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "releaseSetsBes2",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;",
         "releaseSetsBes3",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;",
         "ibdBikeUpdateServiceBes2",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes2;",
         "ibdBikeUpdateServiceBes3",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes3;",
         "bikeUpdateService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "httpHelper",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/HttpHelper;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "commonFileSystem",
         "Lcom/bosch/ebike/diagnostic/common/common/CommonFileSystem;",
         "(Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes2;Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetServiceBes3;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes2;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/IbdBikeUpdateServiceBes3;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/base/domain/obc/service/http/HttpHelper;Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/common/common/CommonFileSystem;)V",
         "availableReleaseSets",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/releaseset/ComponentUpdateCheckStatus;",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "getAvailableReleaseSets",
         "()Lkotlinx/coroutines/flow/Flow;",
         "doInit",
         "",
         "downloadArtifact",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadProgress;",
         "artifact",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "downloadComponentArtefacts",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "componentsUpdateInfos",
         "getReleaseSetService",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/api/ReleaseSetService;",
         "gen",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "getUpdateCheckStatusNow",
         "reportInstallationResult",
         "report",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateInstallationReport;",
         "updateSet",
         "softwareUpdateStatus",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
         "overallState",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;",
         "(Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "reportUpdateWhenComplete",
         "triggerUpdateCheck",
         "DownloadError",
         "HttpError",
         "bdp-feature"
   }
)
public final class IbdBikeUpdateService extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.values().length];
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES2.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES3.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.NONE.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.AMBIGUOUS.ordinal()] = 4;
         $EnumSwitchMapping$0 = var0;
      }
   }

   @NotNull
   private final ReleaseSetServiceBes2 releaseSetsBes2;
   @NotNull
   private final ReleaseSetServiceBes3 releaseSetsBes3;
   @NotNull
   private final IbdBikeUpdateServiceBes2 ibdBikeUpdateServiceBes2;
   @NotNull
   private final IbdBikeUpdateServiceBes3 ibdBikeUpdateServiceBes3;
   @NotNull
   private final BikeUpdateService bikeUpdateService;
   @NotNull
   private final GenerationService generation;
   @NotNull
   private final HttpHelper httpHelper;
   @NotNull
   private final Bus bus;
   @NotNull
   private final CommonFileSystem commonFileSystem;

   @Inject
   private IbdBikeUpdateService(
      ReleaseSetServiceBes2 releaseSetsBes2,
      ReleaseSetServiceBes3 releaseSetsBes3,
      IbdBikeUpdateServiceBes2 ibdBikeUpdateServiceBes2,
      IbdBikeUpdateServiceBes3 ibdBikeUpdateServiceBes3,
      BikeUpdateService bikeUpdateService,
      GenerationService generation,
      HttpHelper httpHelper,
      Bus bus,
      CommonFileSystem commonFileSystem
   ) {
      super(CollectionsKt.listOf(new IService[]{releaseSetsBes2, releaseSetsBes3, ibdBikeUpdateServiceBes2, ibdBikeUpdateServiceBes3, generation}));
      this.releaseSetsBes2 = releaseSetsBes2;
      this.releaseSetsBes3 = releaseSetsBes3;
      this.ibdBikeUpdateServiceBes2 = ibdBikeUpdateServiceBes2;
      this.ibdBikeUpdateServiceBes3 = ibdBikeUpdateServiceBes3;
      this.bikeUpdateService = bikeUpdateService;
      this.generation = generation;
      this.httpHelper = httpHelper;
      this.bus = bus;
      this.commonFileSystem = commonFileSystem;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Flow<Either<ComponentUpdateCheckStatus, ? extends List<IbdUpdateReleaseSetInfo>>> getAvailableReleaseSets() {
      Flow $this$flatMapLatest$iv = this.generation.getGeneration();
      int $i$f$flatMapLatest$1 = 0;
      return FlowKt.transformLatest($this$flatMapLatest$iv, new IbdBikeUpdateService$special$$inlined$flatMapLatest$1(null, this));
   }

   @NotNull
   public final Either<ComponentUpdateCheckStatus, ? extends List<IbdUpdateReleaseSetInfo>> getUpdateCheckStatusNow() {
      ReleaseSetService var10000 = this.getReleaseSetService(this.generation.getGeneration().getValue());
      if (var10000 != null) {
         StateFlow var1 = var10000.getAvailableReleaseSets();
         if (var1 != null) {
            Either var2 = (Either)var1.getValue();
            if (var2 != null) {
               return var2;
            }
         }
      }

      Either var3 = Either.left(ComponentUpdateCheckStatus.NO_BIKE_CONNECTED);
      Intrinsics.checkNotNullExpressionValue(var3, "left(\n      ComponentUpd\u2026Status.NO_BIKE_CONNECTED)");
      return var3;
   }

   public final void triggerUpdateCheck() {
      ReleaseSetService var10000 = this.getReleaseSetService(this.generation.getGeneration().getValue());
      if (var10000 != null) {
         var10000.triggerUpdateCheck();
      }
   }

   private final ReleaseSetService getReleaseSetService(BikeGeneration gen) {
      return switch (IbdBikeUpdateService.WhenMappings.$EnumSwitchMapping$0[gen.ordinal()]) {
         case 1 -> (ReleaseSetService)this.releaseSetsBes2;
         case 2 -> (ReleaseSetService)this.releaseSetsBes3;
         case 3, 4 -> null;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @NotNull
   public final Map<IbdUpdateComponentId, List<DownloadProgress>> downloadComponentArtefacts(
      @NotNull Map<IbdUpdateComponentId, ? extends List<? extends IbdVersionInfo>> componentsUpdateInfos
   ) {
      Intrinsics.checkNotNullParameter(componentsUpdateInfos, "componentsUpdateInfos");
      Iterable $this$map$iv = componentsUpdateInfos.entrySet();
      int $i$f$map$2 = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo$3 = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Entry entry = (Entry)item$iv$iv;
         Collection var12 = destination$iv$iv;
         int $i$a$$map$IbdBikeUpdateService$downloadComponentArtefacts$1$4 = 0;
         ArrayList componentDownloadProgresses = new ArrayList();
         ((List<IbdVersionInfo>)entry.getValue())
            .stream()
            .map(this::downloadArtifact)
            .collect(EitherUtils.listCollectDirect())
            .handle(($a0) -> downloadComponentArtefacts$lambda$3$lambda$1(entry, componentDownloadProgresses, (ErrorResult)$a0), ($a0) -> downloadComponentArtefacts$lambda$3$lambda$2(entry, componentDownloadProgresses, (List)$a0));
         var12.add(new Pair<>(entry.getKey(), componentDownloadProgresses));
      }

      return MapsKt.toMap(destination$iv$iv);
   }

   private final Either<ErrorResult, DownloadProgress> downloadArtifact(IbdVersionInfo artifact) {
      try {
         String var25 = artifact.getDownloadUrl();
         if (var25 == null) {
            Either var31 = Either.left(InvalidArgument.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(var31, "left(ErrorResult.InvalidArgument)");
            return var31;
         }

         String downloadUrl = var25;
         URI url = new URI(downloadUrl);
         if (Intrinsics.areEqual("https://fota.internetkurort.de/bdu/bdu-3600-hw1.0.0-bl1.0.0-sw1.0.0.img", url.toString())) {
            Path file = Files.createTempFile("", ".ccf");
            byte[] var15 = new byte[]{-85, -83, 29, -22};
            Files.write(file, var15);
            Intrinsics.checkNotNullExpressionValue(file, "file");
            DownloadProgress result = new DownloadProgress(new SimpleDownloadArtifact(file), artifact.getVersion());
            result.setProgress(1.0);
            result.setCompleted(true);
            Either var30 = Either.right(result);
            Intrinsics.checkNotNullExpressionValue(var30, "right(result)");
            return var30;
         }

         List var27;
         label40: {
            var25 = url.getPath();
            Intrinsics.checkNotNullExpressionValue(var25, "url.path");
            CharSequence fileName = var25;
            Regex filePath = new Regex("/");
            byte r1 = 0;
            List var12 = filePath.split(fileName, r1);
            int $i$f$dropLastWhile$5 = 0;
            if (!var12.isEmpty()) {
               ListIterator iterator$iv = var12.listIterator(var12.size());

               while (iterator$iv.hasPrevious()) {
                  String it = (String)iterator$iv.previous();
                  int $i$a$$dropLastWhile$IbdBikeUpdateService$downloadArtifact$segments$1$6 = 0;
                  if (it.length() != 0) {
                     var27 = CollectionsKt.take(var12, iterator$iv.nextIndex() + 1);
                     break label40;
                  }
               }
            }

            var27 = CollectionsKt.emptyList();
         }

         Collection var13 = var27;
         int $i$f$toTypedArray$7 = 0;
         Collection thisCollection$iv = var13;
         String[] segments = (String[])thisCollection$iv.toArray(new String[0]);
         String fileName = segments[segments.length - 2] + "_" + segments[segments.length - 1];
         Path var28 = this.commonFileSystem.getTemp().resolve(fileName);
         Intrinsics.checkNotNullExpressionValue(var28, "commonFileSystem.temp.resolve(fileName)");
         Path filePath = var28;
         IbdVersionInfo var23 = artifact;
         DownloadProgress r1 = var23 instanceof Bes2ComponentFirmware
            ? new DownloadProgress(new Bes2UpdateDownloadArtifact(filePath, artifact), artifact.getVersion())
            : (
               var23 instanceof Bes2DuApplication
                  ? new DownloadProgress(new Bes2UpdateDownloadArtifact(filePath, artifact), artifact.getVersion())
                  : new DownloadProgress(new SimpleDownloadArtifact(filePath), artifact.getVersion())
            );
         Call call = this.httpHelper
            .downloadFileAsync(
               url,
               0L,
               filePath,
               () -> downloadArtifact$lambda$5(r1),
               ($a0) -> downloadArtifact$lambda$6(r1, (ErrorResult)$a0),
               ($a0) -> downloadArtifact$lambda$7(r1, (double)$a0),
               null
            );
         r1.setCancelAction(() -> downloadArtifact$lambda$8(call));
         Either var29 = Either.right(r1);
         Intrinsics.checkNotNullExpressionValue(var29, "right(r1)");
         return var29;
      } catch (Exception e) {
         AbstractService.Companion.getLOGGER().error("Error downloading file: {}", artifact, e);
         Either var10000 = Either.left(new IbdBikeUpdateService.HttpError(e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(var10000, "left(HttpError(e.message))");
         return var10000;
      }
   }

   public final void reportInstallationResult(@NotNull BikeUpdateInstallationReport report) {
      Intrinsics.checkNotNullParameter(report, "report");
      BikeUpdateInstallationReport var2 = report;
      if (var2 instanceof BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport) {
         this.ibdBikeUpdateServiceBes2.reportInstallationResult((BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport)report);
      } else if (var2 instanceof BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport) {
         this.ibdBikeUpdateServiceBes3.reportInstallationResult((BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport)report);
      }
   }

   public final void reportUpdateWhenComplete(@NotNull IbdUpdateReleaseSetInfo updateSet) {
      Intrinsics.checkNotNullParameter(updateSet, "updateSet");
      FlowKt.launchIn(
         FlowKt.takeWhile(
            this.bikeUpdateService.getUpdateStatus(updateSet.getGeneration()), new IbdBikeUpdateService.reportUpdateWhenComplete$1(this, updateSet, null)
         ),
         this.getScope()
      );
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private final Object reportInstallationResult(
      IbdUpdateReleaseSetInfo updateSet,
      BikeUpdateProgress softwareUpdateStatus,
      BikeUpdateResult overallState,
      Continuation<? super Either<ErrorResult, Unit>> var4
   ) {
      IbdBikeUpdateService.reportInstallationResult$1 $continuation;
      label67: {
         if (var4 instanceof IbdBikeUpdateService.reportInstallationResult$1) {
            $continuation = (IbdBikeUpdateService.reportInstallationResult$1)var4;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label67;
            }
         }

         $continuation = new IbdBikeUpdateService.reportInstallationResult$1(this, var4);
      }

      Either var37;
      // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT sofort auf Either
      // gecastet, sondern zuerst mit COROUTINE_SUSPENDED verglichen (Original-Bytecode:
      // 142 invokevirtual reportInstallationResult; 145: dup; 146: aload 13; 148: if_acmpne 168 -
      // kein checkcast). Der Cast auf Either erfolgt erst danach (Original-Bytecode 168).
      Object var10010;
      label60: {
         IbdUpdateReleaseSetInfo var7;
         label59: {
            Object $result = $continuation.result;
            Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  int $i$f$safe$8 = 0;

                  try {
                     int $i$a$$safe$IbdBikeUpdateService$reportInstallationResult$2$9 = 0;
                     var7 = updateSet;
                     if (!(var7 instanceof IbdUpdateReleaseSetInfoBes2)) {
                        break label59;
                     }

                     IbdBikeUpdateServiceBes2 var34 = this.ibdBikeUpdateServiceBes2;
                     IbdUpdateReleaseSetInfoBes2 var10001 = (IbdUpdateReleaseSetInfoBes2)updateSet;
                     $continuation.label = 1;
                     var10010 = var34.reportInstallationResult(var10001, softwareUpdateStatus, overallState, $continuation);
                  } catch (Throwable e$iv) {
                     if (e$iv instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                        String msg$iv = "call was interrupted";
                        AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
                        var37 = Either.left(new Interrupted(msg$iv));
                        Intrinsics.checkNotNullExpressionValue(var37, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                        Either var43 = var37;
                        return var43;
                     }

                     AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
                     var37 = Either.left(new ExceptionThrown(e$iv));
                     Intrinsics.checkNotNullExpressionValue(var37, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                     Either var42 = var37;
                     return var42;
                  }

                  if (var10010 == var13) {
                     return var13;
                  }
                  break;
               case 1:
                  int $i$f$safe$10 = 0;
                  int $i$a$$safe$IbdBikeUpdateService$reportInstallationResult$2$11 = 0;

                  Either var8;
                  try {
                     ResultKt.throwOnFailure($result);
                     var10010 = $result;
                     break;
                  } catch (Throwable var21) {
                     if (var21 instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                        String msg$iv = "call was interrupted";
                        AbstractService.Companion.getLOGGER().warn(msg$iv, var21);
                        var37 = Either.left(new Interrupted(msg$iv));
                        Intrinsics.checkNotNullExpressionValue(var37, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                        var8 = var37;
                     } else {
                        AbstractService.Companion.getLOGGER().error("call threw {}", var21.getClass().getSimpleName(), var21);
                        var37 = Either.left(new ExceptionThrown(var21));
                        Intrinsics.checkNotNullExpressionValue(var37, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                        var8 = var37;
                     }
                  }

                  return var8;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               var37 = (Either)var10010;
               break label60;
            } catch (Throwable var19) {
               if (var19 instanceof InterruptedException) {
                  Thread.currentThread().interrupt();
                  String var27 = "call was interrupted";
                  AbstractService.Companion.getLOGGER().warn(var27, var19);
                  var37 = Either.left(new Interrupted(var27));
                  Intrinsics.checkNotNullExpressionValue(var37, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                  Either var45 = var37;
                  return var45;
               }

               AbstractService.Companion.getLOGGER().error("call threw {}", var19.getClass().getSimpleName(), var19);
               var37 = Either.left(new ExceptionThrown(var19));
               Intrinsics.checkNotNullExpressionValue(var37, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
               Either var44 = var37;
               return var44;
            }
         }

         try {
            if (!(var7 instanceof IbdUpdateReleaseSetInfoBes3)) {
               throw new NoWhenBranchMatchedException();
            }

            var37 = this.ibdBikeUpdateServiceBes3.reportInstallationResult((IbdUpdateReleaseSetInfoBes3)updateSet, overallState);
         } catch (Throwable var17) {
            if (var17 instanceof InterruptedException) {
               Thread.currentThread().interrupt();
               String var28 = "call was interrupted";
               AbstractService.Companion.getLOGGER().warn(var28, var17);
               var37 = Either.left(new Interrupted(var28));
               Intrinsics.checkNotNullExpressionValue(var37, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
               Either var47 = var37;
               return var47;
            }

            AbstractService.Companion.getLOGGER().error("call threw {}", var17.getClass().getSimpleName(), var17);
            var37 = Either.left(new ExceptionThrown(var17));
            Intrinsics.checkNotNullExpressionValue(var37, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            Either var46 = var37;
            return var46;
         }
      }

      Either var48;
      try {
         var48 = var37;
      } catch (Throwable var15) {
         if (var15 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String var29 = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(var29, var15);
            var37 = Either.left(new Interrupted(var29));
            Intrinsics.checkNotNullExpressionValue(var37, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var48 = var37;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", var15.getClass().getSimpleName(), var15);
            var37 = Either.left(new ExceptionThrown(var15));
            Intrinsics.checkNotNullExpressionValue(var37, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var48 = var37;
         }
      }

      return var48;
   }

   private static final void downloadComponentArtefacts$lambda$3$lambda$1(Entry $entry, ArrayList $componentDownloadProgresses, ErrorResult it) {
      Intrinsics.checkNotNullParameter($entry, "$entry");
      Intrinsics.checkNotNullParameter($componentDownloadProgresses, "$componentDownloadProgresses");
      AbstractService.Companion.getLOGGER().error("Could not start download of update resources for {}:\n{}", $entry.getKey(), it);
      Path var10004 = Paths.get("");
      Intrinsics.checkNotNullExpressionValue(var10004, "get(\"\")");
      DownloadProgress downloadProgress = new DownloadProgress(new SimpleDownloadArtifact(var10004), null);
      downloadProgress.setAbortedReason(it);
      $componentDownloadProgresses.add(downloadProgress);
   }

   private static final void downloadComponentArtefacts$lambda$3$lambda$2(Entry $entry, ArrayList $componentDownloadProgresses, List it) {
      Intrinsics.checkNotNullParameter($entry, "$entry");
      Intrinsics.checkNotNullParameter($componentDownloadProgresses, "$componentDownloadProgresses");
      AbstractService.Companion.getLOGGER().info("Started to download update resources for {}", $entry.getKey());
      $componentDownloadProgresses.addAll(it);
   }

   private static final void downloadArtifact$lambda$5(DownloadProgress $r1) {
      Intrinsics.checkNotNullParameter($r1, "$r1");
      $r1.setCompleted(true);
   }

   private static final void downloadArtifact$lambda$6(DownloadProgress $r1, ErrorResult errorResult) {
      Intrinsics.checkNotNullParameter($r1, "$r1");
      $r1.setAbortedReason(new IbdBikeUpdateService.DownloadError(errorResult));
   }

   private static final void downloadArtifact$lambda$7(DownloadProgress $r1, double newProgress) {
      Intrinsics.checkNotNullParameter($r1, "$r1");
      $r1.setProgress(newProgress);
   }

   private static final void downloadArtifact$lambda$8(Call $call) {
      $call.cancel();
   }

   public static final Object access$reportInstallationResult(
      IbdBikeUpdateService $this,
      IbdUpdateReleaseSetInfo updateSet,
      BikeUpdateProgress softwareUpdateStatus,
      BikeUpdateResult overallState,
      Continuation $completion
   ) {
      return $this.reportInstallationResult(updateSet, softwareUpdateStatus, overallState, $completion);
   }

   public static final ReleaseSetService access$getReleaseSetService(IbdBikeUpdateService $this, BikeGeneration gen) {
      return $this.getReleaseSetService(gen);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\u0002\u0010\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u00c6\u0003J\u0015\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u00c6\u0001J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService$DownloadError;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "error",
            "(Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;)V",
            "getError",
            "()Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "bdp-feature"
      }
   )
   public static final class DownloadError extends ErrorResult {
      @Nullable
      private final ErrorResult error;

      public DownloadError(@Nullable ErrorResult error) {
         this.error = error;
      }

      @Nullable
      public final ErrorResult getError() {
         return this.error;
      }

      @Nullable
      public final ErrorResult component1() {
         return this.error;
      }

      @NotNull
      public final IbdBikeUpdateService.DownloadError copy(@Nullable ErrorResult error) {
         return new IbdBikeUpdateService.DownloadError(error);
      }

      public static IbdBikeUpdateService.DownloadError copy$default(IbdBikeUpdateService.DownloadError var0, ErrorResult var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.error;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "DownloadError(error=" + this.error + ")";
      }

      @Override
      public int hashCode() {
         return this.error == null ? 0 : this.error.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof IbdBikeUpdateService.DownloadError var2) ? false : Intrinsics.areEqual(this.error, var2.error);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/IbdBikeUpdateService$HttpError;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "msg",
            "",
            "(Ljava/lang/String;)V",
            "getMsg",
            "()Ljava/lang/String;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "bdp-feature"
      }
   )
   public static final class HttpError extends ErrorResult {
      @Nullable
      private final String msg;

      public HttpError(@Nullable String msg) {
         this.msg = msg;
      }

      @Nullable
      public final String getMsg() {
         return this.msg;
      }

      @Nullable
      public final String component1() {
         return this.msg;
      }

      @NotNull
      public final IbdBikeUpdateService.HttpError copy(@Nullable String msg) {
         return new IbdBikeUpdateService.HttpError(msg);
      }

      public static IbdBikeUpdateService.HttpError copy$default(IbdBikeUpdateService.HttpError var0, String var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.msg;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "HttpError(msg=" + this.msg + ")";
      }

      @Override
      public int hashCode() {
         return this.msg == null ? 0 : this.msg.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof IbdBikeUpdateService.HttpError var2) ? false : Intrinsics.areEqual(this.msg, var2.msg);
         }
      }
   }

   @DebugMetadata(
      f = "IbdBikeUpdateService.kt",
      l = 174,
      i = {},
      s = {},
      n = {},
      m = "reportInstallationResult",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class reportInstallationResult$1 extends ContinuationImpl {
      Object result;
      final IbdBikeUpdateService this$0;
      int label;

      reportInstallationResult$1(IbdBikeUpdateService this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return IbdBikeUpdateService.access$reportInstallationResult(this.this$0, null, null, null, this);
      }
   }

   @DebugMetadata(
      f = "IbdBikeUpdateService.kt",
      l = 165,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.api.IbdBikeUpdateService$reportUpdateWhenComplete$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "softwareUpdateStatus", "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;"}
   )
   static final class reportUpdateWhenComplete$1 extends SuspendLambda implements Function2<BikeUpdateProgress, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      final IbdBikeUpdateService this$0;
      final IbdUpdateReleaseSetInfo $updateSet;

      reportUpdateWhenComplete$1(IbdBikeUpdateService $receiver, IbdUpdateReleaseSetInfo $updateSet, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$updateSet = $updateSet;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         BikeUpdateResult var11;
         label25: {
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            BikeUpdateResult var4;
            switch (this.label) {
               case 0: {
                  ResultKt.throwOnFailure($result);
                  BikeUpdateProgress softwareUpdateStatus = (BikeUpdateProgress)this.L$0;
                  var11 = softwareUpdateStatus.getUpdateFinished();
                  if (var11 == null) {
                     var11 = null;
                     break label25;
                  }

                  var4 = var11;
                  IbdBikeUpdateService var5 = this.this$0;
                  IbdUpdateReleaseSetInfo var6 = this.$updateSet;
                  BikeUpdateResult overallState = var4;
                  int $i$a$$also$IbdBikeUpdateService$reportUpdateWhenComplete$1$softwareUpdateDone$1$12 = 0;
                  this.L$0 = var4;
                  this.label = 1;
                  if (IbdBikeUpdateService.access$reportInstallationResult(var5, var6, softwareUpdateStatus, overallState, this) == var9) {
                     return var9;
                  }
                  break;
               }
               case 1: {
                  int $i$a$$also$IbdBikeUpdateService$reportUpdateWhenComplete$1$softwareUpdateDone$1$13 = 0;
                  var4 = (BikeUpdateResult)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var11 = var4;
         }

         BikeUpdateResult softwareUpdateDone = var11;
         return Boxing.boxBoolean(softwareUpdateDone == null);
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         IbdBikeUpdateService.reportUpdateWhenComplete$1 var3 = new IbdBikeUpdateService.reportUpdateWhenComplete$1(this.this$0, this.$updateSet, $completion);
         var3.L$0 = value;
         return (Continuation<Unit>)(Object)var3;
      }

      @Nullable
      public final Object invoke(@NotNull BikeUpdateProgress p1, @Nullable Continuation<? super Boolean> p2) {
         return ((IbdBikeUpdateService.reportUpdateWhenComplete$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
