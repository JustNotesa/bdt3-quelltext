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
         int[] var0 = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic.values().length];
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic.BES2.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic.BES3.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
         int[] var1 = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.values().length];
         var1[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES2.ordinal()] = 1;
         var1[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES3.ordinal()] = 2;
         $EnumSwitchMapping$1 = var1;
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
      int $i$f$safe$1 = 0;

      Either var21;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$BikeUpdateService$startTransfer$1$2 = 0;
         BikeGeneration gen = this.generation.getGeneration().getValue();
         Either var63;
         switch (BikeUpdateService.WhenMappings.$EnumSwitchMapping$1[gen.ordinal()]) {
            case 1:
               Iterable var27 = artifacts;
               BikeUpdateServiceBes2 var30 = this.bikeUpdateServiceBes2;
               int $i$f$map = 0;
               Iterable var36 = var27;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var27, 10));
               int $i$f$mapTo = 0;

               for (Object item$iv$iv : var36) {
                  DownloadArtifact var51 = (DownloadArtifact)item$iv$iv;
                  Collection var54 = destination$iv$iv;
                  int $i$a$$map$BikeUpdateService$startTransfer$1$1$3 = 0;
                  Intrinsics.checkNotNull(
                     var51, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.Bes2UpdateDownloadArtifact"
                  );
                  var54.add((Bes2UpdateDownloadArtifact)var51);
               }

               List var65 = (List)destination$iv$iv;
               var27 = involvedComponents;
               List var55 = var65;
               var30 = var30;
               $i$f$map = 0;
               var36 = var27;
               destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var27, 10));
               $i$f$mapTo = 0;

               for (Object item$iv$iv : var36) {
                  IbdUpdateComponentId var52 = (IbdUpdateComponentId)item$iv$iv;
                  Collection var60 = destination$iv$iv;
                  int $i$a$$map$BikeUpdateService$startTransfer$1$2$4 = 0;
                  Intrinsics.checkNotNull(var52, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2");
                  var60.add((IbdUpdateComponentIdBes2)var52);
               }

               List var61 = (List)destination$iv$iv;
               var63 = var30.startTransfer(var55, var61, forceFlash, allowApplicationChange);
               break;
            case 2:
               Iterable $this$map$iv = artifacts;
               BikeUpdateServiceBes3 var10 = this.bikeUpdateServiceBes3;
               int $i$f$map$c2 = 0;
               Iterable $this$mapTo$iv$iv = $this$map$iv;
               var destination$iv$iv$c2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
               int $i$f$mapTo$c2 = 0;

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  DownloadArtifact it = (DownloadArtifact)item$iv$iv;
                  Collection var18 = destination$iv$iv$c2;
                  int $i$a$$map$BikeUpdateService$startTransfer$1$3$5 = 0;
                  var18.add(it.getPath());
               }

               List var10001 = (List)destination$iv$iv$c2;
               $this$map$iv = involvedComponents;
               List var53 = var10001;
               var10 = var10;
               $i$f$map$c2 = 0;
               $this$mapTo$iv$iv = $this$map$iv;
               destination$iv$iv$c2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
               $i$f$mapTo$c2 = 0;

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  IbdUpdateComponentId var50 = (IbdUpdateComponentId)item$iv$iv;
                  Collection var20 = destination$iv$iv$c2;
                  int $i$a$$map$BikeUpdateService$startTransfer$1$4$6 = 0;
                  Intrinsics.checkNotNull(var50, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3");
                  var20.add((IbdUpdateComponentIdBes3)var50);
               }

               List var59 = (List)destination$iv$iv$c2;
               var63 = var10.startTransfer(var53, var59, forceFlash).discard();
               break;
            default:
               return Either.left(new ErrorMessage("no bike connected! " + gen));
         }

         var63 = var63.mapRight(($a0) -> startTransfer$lambda$5$lambda$4(this, involvedComponents, (Unit)$a0));
         Intrinsics.checkNotNullExpressionValue(var63, "when (val gen = generati\u2026,\n        listOf())\n    }");
         var21 = var63;
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
         Either var62 = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(var62, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var21 = var62;
      } catch (Throwable e$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var21 = var10000;
      }

      return var21;
   }

   public static Either startTransfer$default(BikeUpdateService var0, List var1, List var2, boolean var3, boolean var4, int var5, Object var6) {
      if ((var5 & 8) != 0) {
         var4 = false;
      }

      return var0.startTransfer(var1, var2, var3, var4);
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
