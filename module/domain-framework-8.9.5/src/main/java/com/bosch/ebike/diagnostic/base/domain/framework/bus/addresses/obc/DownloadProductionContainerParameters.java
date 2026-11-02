package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc;

import java.io.File;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\b\u0010\"\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006#",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/DownloadProductionContainerParameters;",
         "",
         "brandId",
         "",
         "releaseSetId",
         "Ljava/util/UUID;",
         "onProgress",
         "Ljava/util/function/DoubleConsumer;",
         "onFailure",
         "Ljava/util/function/Consumer;",
         "",
         "onCompletion",
         "Ljava/io/File;",
         "(Ljava/lang/String;Ljava/util/UUID;Ljava/util/function/DoubleConsumer;Ljava/util/function/Consumer;Ljava/util/function/Consumer;)V",
         "getBrandId",
         "()Ljava/lang/String;",
         "getOnCompletion",
         "()Ljava/util/function/Consumer;",
         "getOnFailure",
         "getOnProgress",
         "()Ljava/util/function/DoubleConsumer;",
         "getReleaseSetId",
         "()Ljava/util/UUID;",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class DownloadProductionContainerParameters {
   @NotNull
   private final String brandId;
   @NotNull
   private final UUID releaseSetId;
   @NotNull
   private final DoubleConsumer onProgress;
   @NotNull
   private final Consumer<Throwable> onFailure;
   @NotNull
   private final Consumer<File> onCompletion;

   public DownloadProductionContainerParameters(
      @NotNull String brandId,
      @NotNull UUID releaseSetId,
      @NotNull DoubleConsumer onProgress,
      @NotNull Consumer<Throwable> onFailure,
      @NotNull Consumer<File> onCompletion
   ) {
      super();
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(releaseSetId, "releaseSetId");
      Intrinsics.checkNotNullParameter(onProgress, "onProgress");
      Intrinsics.checkNotNullParameter(onFailure, "onFailure");
      Intrinsics.checkNotNullParameter(onCompletion, "onCompletion");
      this.brandId = brandId;
      this.releaseSetId = releaseSetId;
      this.onProgress = onProgress;
      this.onFailure = onFailure;
      this.onCompletion = onCompletion;
   }

   @NotNull
   public final String getBrandId() {
      return this.brandId;
   }

   @NotNull
   public final UUID getReleaseSetId() {
      return this.releaseSetId;
   }

   @NotNull
   public final DoubleConsumer getOnProgress() {
      return this.onProgress;
   }

   @NotNull
   public final Consumer<Throwable> getOnFailure() {
      return this.onFailure;
   }

   @NotNull
   public final Consumer<File> getOnCompletion() {
      return this.onCompletion;
   }

   @NotNull
   @Override
   public String toString() {
      return "(" + this.brandId + ", " + this.releaseSetId + ", " + this.onProgress + ", " + this.onFailure + ", " + this.onCompletion + ")";
   }

   @NotNull
   public final String component1() {
      return this.brandId;
   }

   @NotNull
   public final UUID component2() {
      return this.releaseSetId;
   }

   @NotNull
   public final DoubleConsumer component3() {
      return this.onProgress;
   }

   @NotNull
   public final Consumer<Throwable> component4() {
      return this.onFailure;
   }

   @NotNull
   public final Consumer<File> component5() {
      return this.onCompletion;
   }

   @NotNull
   public final DownloadProductionContainerParameters copy(
      @NotNull String brandId,
      @NotNull UUID releaseSetId,
      @NotNull DoubleConsumer onProgress,
      @NotNull Consumer<Throwable> onFailure,
      @NotNull Consumer<File> onCompletion
   ) {
      Intrinsics.checkNotNullParameter(brandId, "brandId");
      Intrinsics.checkNotNullParameter(releaseSetId, "releaseSetId");
      Intrinsics.checkNotNullParameter(onProgress, "onProgress");
      Intrinsics.checkNotNullParameter(onFailure, "onFailure");
      Intrinsics.checkNotNullParameter(onCompletion, "onCompletion");
      return new DownloadProductionContainerParameters(brandId, releaseSetId, onProgress, onFailure, onCompletion);
   }

   public static DownloadProductionContainerParameters copy$default(
      DownloadProductionContainerParameters this$0, String brandId, UUID releaseSetId, DoubleConsumer onProgress, Consumer onFailure, Consumer onCompletion, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         brandId = this$0.brandId;
      }

      if ((mask & 2) != 0) {
         releaseSetId = this$0.releaseSetId;
      }

      if ((mask & 4) != 0) {
         onProgress = this$0.onProgress;
      }

      if ((mask & 8) != 0) {
         onFailure = this$0.onFailure;
      }

      if ((mask & 16) != 0) {
         onCompletion = this$0.onCompletion;
      }

      return this$0.copy(brandId, releaseSetId, onProgress, onFailure, onCompletion);
   }

   @Override
   public int hashCode() {
      int result = this.brandId.hashCode();
      result = result * 31 + this.releaseSetId.hashCode();
      result = result * 31 + this.onProgress.hashCode();
      result = result * 31 + this.onFailure.hashCode();
      return result * 31 + this.onCompletion.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DownloadProductionContainerParameters otherDownloadProductionContainerParameters)) {
         return false;
      } else if (!Intrinsics.areEqual(this.brandId, otherDownloadProductionContainerParameters.brandId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.releaseSetId, otherDownloadProductionContainerParameters.releaseSetId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.onProgress, otherDownloadProductionContainerParameters.onProgress)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.onFailure, otherDownloadProductionContainerParameters.onFailure) ? false : Intrinsics.areEqual(this.onCompletion, otherDownloadProductionContainerParameters.onCompletion);
      }
   }
}
