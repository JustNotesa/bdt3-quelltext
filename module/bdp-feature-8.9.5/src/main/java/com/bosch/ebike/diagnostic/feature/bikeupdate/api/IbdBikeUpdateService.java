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
         int[] generationMapping = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.values().length];
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES2.ordinal()] = 1;
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES3.ordinal()] = 2;
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.NONE.ordinal()] = 3;
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.AMBIGUOUS.ordinal()] = 4;
         $EnumSwitchMapping$0 = generationMapping;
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
      return FlowKt.transformLatest($this$flatMapLatest$iv, new IbdBikeUpdateService$special$$inlined$flatMapLatest$1(null, this));
   }

   @NotNull
   public final Either<ComponentUpdateCheckStatus, ? extends List<IbdUpdateReleaseSetInfo>> getUpdateCheckStatusNow() {
      ReleaseSetService releaseSetService = this.getReleaseSetService(this.generation.getGeneration().getValue());
      if (releaseSetService != null) {
         StateFlow availableReleaseSets = releaseSetService.getAvailableReleaseSets();
         if (availableReleaseSets != null) {
            Either updateCheckStatus = (Either)availableReleaseSets.getValue();
            if (updateCheckStatus != null) {
               return updateCheckStatus;
            }
         }
      }

      Either noBikeConnected = Either.left(ComponentUpdateCheckStatus.NO_BIKE_CONNECTED);
      Intrinsics.checkNotNullExpressionValue(noBikeConnected, "left(\n      ComponentUpd\u2026Status.NO_BIKE_CONNECTED)");
      return noBikeConnected;
   }

   public final void triggerUpdateCheck() {
      ReleaseSetService releaseSetService = this.getReleaseSetService(this.generation.getGeneration().getValue());
      if (releaseSetService != null) {
         releaseSetService.triggerUpdateCheck();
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
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Entry entry = (Entry)item$iv$iv;
         Collection destination = destination$iv$iv;
         ArrayList componentDownloadProgresses = new ArrayList();
         ((List<IbdVersionInfo>)entry.getValue())
            .stream()
            .map(this::downloadArtifact)
            .collect(EitherUtils.listCollectDirect())
            .handle(($a0) -> downloadComponentArtefacts$lambda$3$lambda$1(entry, componentDownloadProgresses, (ErrorResult)$a0), ($a0) -> downloadComponentArtefacts$lambda$3$lambda$2(entry, componentDownloadProgresses, (List)$a0));
         destination.add(new Pair<>(entry.getKey(), componentDownloadProgresses));
      }

      return MapsKt.toMap(destination$iv$iv);
   }

   private final Either<ErrorResult, DownloadProgress> downloadArtifact(IbdVersionInfo artifact) {
      try {
         String urlString = artifact.getDownloadUrl();
         if (urlString == null) {
            Either invalidArgumentResult = Either.left(InvalidArgument.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(invalidArgumentResult, "left(ErrorResult.InvalidArgument)");
            return invalidArgumentResult;
         }

         String downloadUrl = urlString;
         URI url = new URI(downloadUrl);
         if (Intrinsics.areEqual("https://fota.internetkurort.de/bdu/bdu-3600-hw1.0.0-bl1.0.0-sw1.0.0.img", url.toString())) {
            Path file = Files.createTempFile("", ".ccf");
            byte[] placeholderBytes = new byte[]{-85, -83, 29, -22};
            Files.write(file, placeholderBytes);
            Intrinsics.checkNotNullExpressionValue(file, "file");
            DownloadProgress result = new DownloadProgress(new SimpleDownloadArtifact(file), artifact.getVersion());
            result.setProgress(1.0);
            result.setCompleted(true);
            Either completedResult = Either.right(result);
            Intrinsics.checkNotNullExpressionValue(completedResult, "right(result)");
            return completedResult;
         }

         List pathSegments;
         label40: {
            urlString = url.getPath();
            Intrinsics.checkNotNullExpressionValue(urlString, "url.path");
            CharSequence fileName = urlString;
            Regex filePath = new Regex("/");
            byte r1 = 0;
            List splitSegments = filePath.split(fileName, r1);
            if (!splitSegments.isEmpty()) {
               ListIterator iterator$iv = splitSegments.listIterator(splitSegments.size());

               while (iterator$iv.hasPrevious()) {
                  String it = (String)iterator$iv.previous();
                  if (it.length() != 0) {
                     pathSegments = CollectionsKt.take(splitSegments, iterator$iv.nextIndex() + 1);
                     break label40;
                  }
               }
            }

            pathSegments = CollectionsKt.emptyList();
         }

         Collection segmentsCollection = pathSegments;
         Collection thisCollection$iv = segmentsCollection;
         String[] segments = (String[])thisCollection$iv.toArray(new String[0]);
         String fileName = segments[segments.length - 2] + "_" + segments[segments.length - 1];
         Path tempFilePath = this.commonFileSystem.getTemp().resolve(fileName);
         Intrinsics.checkNotNullExpressionValue(tempFilePath, "commonFileSystem.temp.resolve(fileName)");
         Path filePath = tempFilePath;
         IbdVersionInfo versionInfo = artifact;
         DownloadProgress r1 = versionInfo instanceof Bes2ComponentFirmware
            ? new DownloadProgress(new Bes2UpdateDownloadArtifact(filePath, artifact), artifact.getVersion())
            : (
               versionInfo instanceof Bes2DuApplication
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
         Either downloadProgressResult = Either.right(r1);
         Intrinsics.checkNotNullExpressionValue(downloadProgressResult, "right(r1)");
         return downloadProgressResult;
      } catch (Exception e) {
         AbstractService.Companion.getLOGGER().error("Error downloading file: {}", artifact, e);
         Either httpErrorResult = Either.left(new IbdBikeUpdateService.HttpError(e.getMessage()));
         Intrinsics.checkNotNullExpressionValue(httpErrorResult, "left(HttpError(e.message))");
         return httpErrorResult;
      }
   }

   public final void reportInstallationResult(@NotNull BikeUpdateInstallationReport report) {
      Intrinsics.checkNotNullParameter(report, "report");
      BikeUpdateInstallationReport installationReport = report;
      if (installationReport instanceof BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport) {
         this.ibdBikeUpdateServiceBes2.reportInstallationResult((BikeUpdateInstallationReport.Bes2BikeUpdateInstallationReport)report);
      } else if (installationReport instanceof BikeUpdateInstallationReport.Bes3BikeUpdateInstallationReport) {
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
      Continuation<? super Either<ErrorResult, Unit>> completion
   ) {
      IbdBikeUpdateService.reportInstallationResult$1 $continuation;
      label67: {
         if (completion instanceof IbdBikeUpdateService.reportInstallationResult$1) {
            $continuation = (IbdBikeUpdateService.reportInstallationResult$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label67;
            }
         }

         $continuation = new IbdBikeUpdateService.reportInstallationResult$1(this, completion);
      }

      Either eitherResult;
      // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT sofort auf Either
      // gecastet, sondern zuerst mit COROUTINE_SUSPENDED verglichen (Original-Bytecode:
      // 142 invokevirtual reportInstallationResult; 145: dup; 146: aload 13; 148: if_acmpne 168 -
      // kein checkcast). Der Cast auf Either erfolgt erst danach (Original-Bytecode 168).
      Object suspendResult;
      label60: {
         IbdUpdateReleaseSetInfo releaseSetInfo;
         label59: {
            Object $result = $continuation.result;
            Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);

                  try {
                     releaseSetInfo = updateSet;
                     if (!(releaseSetInfo instanceof IbdUpdateReleaseSetInfoBes2)) {
                        break label59;
                     }

                     IbdBikeUpdateServiceBes2 serviceBes2 = this.ibdBikeUpdateServiceBes2;
                     IbdUpdateReleaseSetInfoBes2 bes2ReleaseSet = (IbdUpdateReleaseSetInfoBes2)updateSet;
                     $continuation.label = 1;
                     suspendResult = serviceBes2.reportInstallationResult(bes2ReleaseSet, softwareUpdateStatus, overallState, $continuation);
                  } catch (Throwable e$iv) {
                     if (e$iv instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                        String msg$iv = "call was interrupted";
                        AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
                        eitherResult = Either.left(new Interrupted(msg$iv));
                        Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                        Either interruptedResult = eitherResult;
                        return interruptedResult;
                     }

                     AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
                     eitherResult = Either.left(new ExceptionThrown(e$iv));
                     Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                     Either exceptionResult = eitherResult;
                     return exceptionResult;
                  }

                  if (suspendResult == suspended) {
                     return suspended;
                  }
                  break;
               case 1:

                  Either resumedResult;
                  try {
                     ResultKt.throwOnFailure($result);
                     suspendResult = $result;
                     break;
                  } catch (Throwable resumeException) {
                     if (resumeException instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                        String msg$iv = "call was interrupted";
                        AbstractService.Companion.getLOGGER().warn(msg$iv, resumeException);
                        eitherResult = Either.left(new Interrupted(msg$iv));
                        Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                        resumedResult = eitherResult;
                     } else {
                        AbstractService.Companion.getLOGGER().error("call threw {}", resumeException.getClass().getSimpleName(), resumeException);
                        eitherResult = Either.left(new ExceptionThrown(resumeException));
                        Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
                        resumedResult = eitherResult;
                     }
                  }

                  return resumedResult;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            try {
               eitherResult = (Either)suspendResult;
               break label60;
            } catch (Throwable castException) {
               if (castException instanceof InterruptedException) {
                  Thread.currentThread().interrupt();
                  String castInterruptMessage = "call was interrupted";
                  AbstractService.Companion.getLOGGER().warn(castInterruptMessage, castException);
                  eitherResult = Either.left(new Interrupted(castInterruptMessage));
                  Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
                  Either castInterruptedResult = eitherResult;
                  return castInterruptedResult;
               }

               AbstractService.Companion.getLOGGER().error("call threw {}", castException.getClass().getSimpleName(), castException);
               eitherResult = Either.left(new ExceptionThrown(castException));
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
               Either castExceptionResult = eitherResult;
               return castExceptionResult;
            }
         }

         try {
            if (!(releaseSetInfo instanceof IbdUpdateReleaseSetInfoBes3)) {
               throw new NoWhenBranchMatchedException();
            }

            eitherResult = this.ibdBikeUpdateServiceBes3.reportInstallationResult((IbdUpdateReleaseSetInfoBes3)updateSet, overallState);
         } catch (Throwable bes3Exception) {
            if (bes3Exception instanceof InterruptedException) {
               Thread.currentThread().interrupt();
               String bes3InterruptMessage = "call was interrupted";
               AbstractService.Companion.getLOGGER().warn(bes3InterruptMessage, bes3Exception);
               eitherResult = Either.left(new Interrupted(bes3InterruptMessage));
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
               Either bes3InterruptedResult = eitherResult;
               return bes3InterruptedResult;
            }

            AbstractService.Companion.getLOGGER().error("call threw {}", bes3Exception.getClass().getSimpleName(), bes3Exception);
            eitherResult = Either.left(new ExceptionThrown(bes3Exception));
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            Either bes3ExceptionResult = eitherResult;
            return bes3ExceptionResult;
         }
      }

      Either finalResult;
      try {
         finalResult = eitherResult;
      } catch (Throwable finalException) {
         if (finalException instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String finalInterruptMessage = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(finalInterruptMessage, finalException);
            eitherResult = Either.left(new Interrupted(finalInterruptMessage));
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            finalResult = eitherResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", finalException.getClass().getSimpleName(), finalException);
            eitherResult = Either.left(new ExceptionThrown(finalException));
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            finalResult = eitherResult;
         }
      }

      return finalResult;
   }

   private static final void downloadComponentArtefacts$lambda$3$lambda$1(Entry $entry, ArrayList $componentDownloadProgresses, ErrorResult it) {
      Intrinsics.checkNotNullParameter($entry, "$entry");
      Intrinsics.checkNotNullParameter($componentDownloadProgresses, "$componentDownloadProgresses");
      AbstractService.Companion.getLOGGER().error("Could not start download of update resources for {}:\n{}", $entry.getKey(), it);
      Path emptyPath = Paths.get("");
      Intrinsics.checkNotNullExpressionValue(emptyPath, "get(\"\")");
      DownloadProgress downloadProgress = new DownloadProgress(new SimpleDownloadArtifact(emptyPath), null);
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

      public static IbdBikeUpdateService.DownloadError copy$default(IbdBikeUpdateService.DownloadError this$0, ErrorResult error, int mask, Object marker) {
         if ((mask & 1) != 0) {
            error = this$0.error;
         }

         return this$0.copy(error);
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
            return !(other instanceof IbdBikeUpdateService.DownloadError otherDownloadError) ? false : Intrinsics.areEqual(this.error, otherDownloadError.error);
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

      public static IbdBikeUpdateService.HttpError copy$default(IbdBikeUpdateService.HttpError this$0, String msg, int mask, Object marker) {
         if ((mask & 1) != 0) {
            msg = this$0.msg;
         }

         return this$0.copy(msg);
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
            return !(other instanceof IbdBikeUpdateService.HttpError otherHttpError) ? false : Intrinsics.areEqual(this.msg, otherHttpError.msg);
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
         BikeUpdateResult updateFinished;
         label25: {
            Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            BikeUpdateResult state;
            switch (this.label) {
               case 0: {
                  ResultKt.throwOnFailure($result);
                  BikeUpdateProgress softwareUpdateStatus = (BikeUpdateProgress)this.L$0;
                  updateFinished = softwareUpdateStatus.getUpdateFinished();
                  if (updateFinished == null) {
                     updateFinished = null;
                     break label25;
                  }

                  state = updateFinished;
                  IbdBikeUpdateService service = this.this$0;
                  IbdUpdateReleaseSetInfo updateSet = this.$updateSet;
                  BikeUpdateResult overallState = state;
                  this.L$0 = state;
                  this.label = 1;
                  if (IbdBikeUpdateService.access$reportInstallationResult(service, updateSet, softwareUpdateStatus, overallState, this) == suspended) {
                     return suspended;
                  }
                  break;
               }
               case 1: {
                  state = (BikeUpdateResult)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            updateFinished = state;
         }

         BikeUpdateResult softwareUpdateDone = updateFinished;
         return Boxing.boxBoolean(softwareUpdateDone == null);
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         IbdBikeUpdateService.reportUpdateWhenComplete$1 continuation = new IbdBikeUpdateService.reportUpdateWhenComplete$1(this.this$0, this.$updateSet, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull BikeUpdateProgress p1, @Nullable Continuation<? super Boolean> p2) {
         return ((IbdBikeUpdateService.reportUpdateWhenComplete$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
