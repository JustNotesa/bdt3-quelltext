package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common;

import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import java.time.Instant;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "",
         "issueId",
         "",
         "lastOccurrence",
         "Ljava/time/Instant;",
         "numberOfOccurrences",
         "",
         "bikeGeneration",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "(Ljava/lang/String;Ljava/time/Instant;ILcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;)V",
         "getBikeGeneration",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "getIssueId",
         "()Ljava/lang/String;",
         "setIssueId",
         "(Ljava/lang/String;)V",
         "getLastOccurrence",
         "()Ljava/time/Instant;",
         "getNumberOfOccurrences",
         "()I",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "domain-framework"
   }
)
public abstract class IssueMetaData {
   @NotNull
   private String issueId;
   @Nullable
   private final Instant lastOccurrence;
   private final int numberOfOccurrences;
   @NotNull
   private final BikeGeneration bikeGeneration;

   public IssueMetaData(@NotNull String issueId, @Nullable Instant lastOccurrence, int numberOfOccurrences, @NotNull BikeGeneration bikeGeneration) {
      super();
      Intrinsics.checkNotNullParameter(issueId, "issueId");
      Intrinsics.checkNotNullParameter(bikeGeneration, "bikeGeneration");
      this.issueId = issueId;
      this.lastOccurrence = lastOccurrence;
      this.numberOfOccurrences = numberOfOccurrences;
      this.bikeGeneration = bikeGeneration;
   }

   public IssueMetaData(String var1, Instant var2, int var3, BikeGeneration var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = 1;
      }

      if ((var5 & 8) != 0) {
         var4 = BikeGeneration.NONE;
      }

      this(var1, var2, var3, var4);
   }

   @NotNull
   public final String getIssueId() {
      return this.issueId;
   }

   public final void setIssueId(@NotNull String $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.issueId = $set$$$;
   }

   @Nullable
   public final Instant getLastOccurrence() {
      return this.lastOccurrence;
   }

   public final int getNumberOfOccurrences() {
      return this.numberOfOccurrences;
   }

   @NotNull
   public final BikeGeneration getBikeGeneration() {
      return this.bikeGeneration;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      return !(other instanceof IssueMetaData)
         ? false
         : this.numberOfOccurrences == ((IssueMetaData)other).numberOfOccurrences
            && Intrinsics.areEqual(this.issueId, ((IssueMetaData)other).issueId)
            && Intrinsics.areEqual(this.lastOccurrence, ((IssueMetaData)other).lastOccurrence)
            && this.bikeGeneration == ((IssueMetaData)other).bikeGeneration;
   }

   @Override
   public int hashCode() {
      Object[] var1 = new Object[]{this.issueId, this.lastOccurrence, this.numberOfOccurrences, this.bikeGeneration};
      return Objects.hash(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "ComponentIssueMetaData{issueId='"
         + this.issueId
         + "', lastOccurrence="
         + this.lastOccurrence
         + ", numberOfOccurrences="
         + this.numberOfOccurrences
         + ", bikeGeneration="
         + this.bikeGeneration
         + "}";
   }
}
