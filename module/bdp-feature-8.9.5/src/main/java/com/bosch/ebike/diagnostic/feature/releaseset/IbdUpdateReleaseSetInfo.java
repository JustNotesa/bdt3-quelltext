package com.bosch.ebike.diagnostic.feature.releaseset;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdUpdateReleaseSet;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfo;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.BikeGenerationStatic;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J0\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\u0014\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0017H&J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H&J\u0016\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\b\u0001\u0012\u00020\u00000\u0013H&J\u0016\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\b\u0001\u0012\u00020\u00000\u0013H&R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\u0006R\u0012\u0010\n\u001a\u00020\u000bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0001\u0002\u001d\u001e\u00a8\u0006\u001f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfo;",
         "",
         "artifacts",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/IbdVersionInfo;",
         "getArtifacts",
         "()Ljava/util/List;",
         "consideredComponents",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "getConsideredComponents",
         "generation",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;",
         "getGeneration",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/BikeGenerationStatic;",
         "releaseSet",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSet;",
         "getReleaseSet",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/IbdUpdateReleaseSet;",
         "getComponentClassification",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "withSamegradeOrInBootloader",
         "",
         "getPkiStrings",
         "",
         "",
         "getWithoutSamegradesExceptComponentInBootloaderMode",
         "getWithoutUnknownApplications",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes2;",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateReleaseSetInfoBes3;",
         "bdp-feature"
   }
)
public sealed interface IbdUpdateReleaseSetInfo permits IbdUpdateReleaseSetInfoBes2, IbdUpdateReleaseSetInfoBes3 {
   @NotNull
   IbdUpdateReleaseSet getReleaseSet();

   @NotNull
   List<IbdVersionInfo> getArtifacts();

   @NotNull
   List<IbdUpdateComponentId> getConsideredComponents();

   @NotNull
   BikeGenerationStatic getGeneration();

   @NotNull
   Either<ErrorResult, ? extends IbdUpdateReleaseSetInfo> getWithoutUnknownApplications();

   @NotNull
   Either<ErrorResult, ? extends IbdUpdateReleaseSetInfo> getWithoutSamegradesExceptComponentInBootloaderMode();

   @NotNull
   Either<ErrorResult, ? extends Map<IbdUpdateComponentId, List<IbdVersionInfo>>> getComponentClassification(boolean withSamegradeOrInBootloader);

   @NotNull
   Set<String> getPkiStrings();
}
