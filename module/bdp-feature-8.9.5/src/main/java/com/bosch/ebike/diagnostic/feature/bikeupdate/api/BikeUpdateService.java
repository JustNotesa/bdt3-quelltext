package com.bosch.ebike.diagnostic.feature.bikeupdate.api;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Bes2UpdateDownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadArtifact;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan.Factory;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.data.BikeUpdateProgress;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes3;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0014J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013JB\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00192\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "bikeUpdateServiceBes2",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes2;",
         "bikeUpdateServiceBes3",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes3;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;",
         "updatePlanFactory",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan$Factory;",
         "(Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes2;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateServiceBes3;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan$Factory;)V",
         "doInit",
         "",
         "getUpdateStatus",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/data/BikeUpdateProgress;",
         "forGeneration",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;",
         "startTransfer",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "artifacts",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/DownloadArtifact;",
         "involvedComponents",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "forceFlash",
         "",
         "allowApplicationChange",
         "bdp-feature"
   }
)
public final class BikeUpdateService extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] generationStaticMapping = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic.values().length];
         generationStaticMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic.BES2.ordinal()] = 1;
         generationStaticMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic.BES3.ordinal()] = 2;
         $EnumSwitchMapping$0 = generationStaticMapping;
         int[] generationMapping = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.values().length];
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES2.ordinal()] = 1;
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES3.ordinal()] = 2;
         $EnumSwitchMapping$1 = generationMapping;
      }
   }

   @NotNull
   private final GenerationService generation;
   @NotNull
   private final BikeUpdateServiceBes2 bikeUpdateServiceBes2;
   @NotNull
   private final BikeUpdateServiceBes3 bikeUpdateServiceBes3;
   @NotNull
   private final BikeUpdateBikeInformationService bikeInformationService;
   @NotNull
   private final Factory updatePlanFactory;

   @Inject
   private BikeUpdateService(
      GenerationService generation,
      BikeUpdateServiceBes2 bikeUpdateServiceBes2,
      BikeUpdateServiceBes3 bikeUpdateServiceBes3,
      BikeUpdateBikeInformationService bikeInformationService,
      Factory updatePlanFactory
   ) {
      super(CollectionsKt.listOf(new IService[]{generation, bikeUpdateServiceBes2, bikeUpdateServiceBes3, bikeInformationService}));
      this.generation = generation;
      this.bikeUpdateServiceBes2 = bikeUpdateServiceBes2;
      this.bikeUpdateServiceBes3 = bikeUpdateServiceBes3;
      this.bikeInformationService = bikeInformationService;
      this.updatePlanFactory = updatePlanFactory;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Flow<BikeUpdateProgress> getUpdateStatus(@NotNull BikeGenerationStatic forGeneration) {
      Intrinsics.checkNotNullParameter(forGeneration, "forGeneration");

      return switch (BikeUpdateService.WhenMappings.$EnumSwitchMapping$0[forGeneration.ordinal()]) {
         case 1 -> (Flow)this.bikeUpdateServiceBes2.getUpdateStatus();
         case 2 -> this.bikeUpdateServiceBes3.getUpdateStatus();
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   @JvmOverloads
   @NotNull
   public final Either<ErrorResult, UpdatePlan> startTransfer(
      @NotNull List<? extends DownloadArtifact> artifacts,
      @NotNull List<? extends IbdUpdateComponentId> involvedComponents,
      boolean forceFlash,
      boolean allowApplicationChange
   ) {
      Intrinsics.checkNotNullParameter(artifacts, "artifacts");
      Intrinsics.checkNotNullParameter(involvedComponents, "involvedComponents");
      AbstractService this_$iv = this;

      Either result;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         BikeGeneration gen = this.generation.getGeneration().getValue();
         Either transferResult;
         switch (BikeUpdateService.WhenMappings.$EnumSwitchMapping$1[gen.ordinal()]) {
            case 1:
               Iterable source = artifacts;
               BikeUpdateServiceBes2 serviceBes2 = this.bikeUpdateServiceBes2;
               Iterable sourceToMap = source;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(source, 10));

               for (Object item$iv$iv : sourceToMap) {
                  DownloadArtifact bes2Artifact = (DownloadArtifact)item$iv$iv;
                  Collection artifactDestination = destination$iv$iv;
                  Intrinsics.checkNotNull(
                     bes2Artifact, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Bes2UpdateDownloadArtifact"
                  );
                  artifactDestination.add((Bes2UpdateDownloadArtifact)bes2Artifact);
               }

               List bes2Artifacts = (List)destination$iv$iv;
               source = involvedComponents;
               List artifactsForTransfer = bes2Artifacts;
               serviceBes2 = serviceBes2;
               sourceToMap = source;
               destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(source, 10));

               for (Object item$iv$iv : sourceToMap) {
                  IbdUpdateComponentId bes2ComponentId = (IbdUpdateComponentId)item$iv$iv;
                  Collection bes2ComponentDestination = destination$iv$iv;
                  Intrinsics.checkNotNull(bes2ComponentId, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2");
                  bes2ComponentDestination.add((IbdUpdateComponentIdBes2)bes2ComponentId);
               }

               List bes2Components = (List)destination$iv$iv;
               transferResult = serviceBes2.startTransfer(artifactsForTransfer, bes2Components, forceFlash, allowApplicationChange);
               break;
            case 2:
               Iterable $this$map$iv = artifacts;
               BikeUpdateServiceBes3 serviceBes3 = this.bikeUpdateServiceBes3;
               Iterable $this$mapTo$iv$iv = $this$map$iv;
               var destination$iv$iv$c2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  DownloadArtifact it = (DownloadArtifact)item$iv$iv;
                  Collection pathDestination = destination$iv$iv$c2;
                  pathDestination.add(it.getPath());
               }

               List bes3ArtifactPaths = (List)destination$iv$iv$c2;
               $this$map$iv = involvedComponents;
               List pathsForTransfer = bes3ArtifactPaths;
               serviceBes3 = serviceBes3;
               $this$mapTo$iv$iv = $this$map$iv;
               destination$iv$iv$c2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  IbdUpdateComponentId bes3ComponentId = (IbdUpdateComponentId)item$iv$iv;
                  Collection bes3ComponentDestination = destination$iv$iv$c2;
                  Intrinsics.checkNotNull(bes3ComponentId, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3");
                  bes3ComponentDestination.add((IbdUpdateComponentIdBes3)bes3ComponentId);
               }

               List bes3Components = (List)destination$iv$iv$c2;
               transferResult = serviceBes3.startTransfer(pathsForTransfer, bes3Components, forceFlash).discard();
               break;
            default:
               return Either.left(new ErrorMessage("no bike connected! " + gen));
         }

         transferResult = transferResult.mapRight(($a0) -> startTransfer$lambda$5$lambda$4(this, involvedComponents, (Unit)$a0));
         Intrinsics.checkNotNullExpressionValue(transferResult, "when (val gen = generati\u2026,\n        listOf())\n    }");
         result = transferResult;
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         result = interruptedResult;
      } catch (Throwable e$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         result = exceptionResult;
      }

      return result;
   }

   public static Either startTransfer$default(BikeUpdateService this$0, List artifacts, List involvedComponents, boolean forceFlash, boolean allowApplicationChange, int mask, Object marker) {
      if ((mask & 8) != 0) {
         allowApplicationChange = false;
      }

      return this$0.startTransfer(artifacts, involvedComponents, forceFlash, allowApplicationChange);
   }

   @JvmOverloads
   @NotNull
   public final Either<ErrorResult, UpdatePlan> startTransfer(
      @NotNull List<? extends DownloadArtifact> artifacts, @NotNull List<? extends IbdUpdateComponentId> involvedComponents, boolean forceFlash
   ) {
      Intrinsics.checkNotNullParameter(artifacts, "artifacts");
      Intrinsics.checkNotNullParameter(involvedComponents, "involvedComponents");
      return startTransfer$default(this, artifacts, involvedComponents, forceFlash, false, 8, null);
   }

   private static final UpdatePlan startTransfer$lambda$5$lambda$4(BikeUpdateService this$0, List $involvedComponents, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($involvedComponents, "$involvedComponents");
      return this$0.updatePlanFactory
         .constructIbd(
            CollectionsKt.toSet($involvedComponents),
            CollectionsKt.toSet(this$0.bikeInformationService.getComponentsInApplication()),
            this$0.bikeInformationService.getCoreComponents(),
            CollectionsKt.emptyList()
         );
   }
}
