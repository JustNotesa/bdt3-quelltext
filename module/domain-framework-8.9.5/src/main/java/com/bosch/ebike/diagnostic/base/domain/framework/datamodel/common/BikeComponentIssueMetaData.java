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
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0007H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016R\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssueMetaData;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "issueId",
         "",
         "lastOccurrence",
         "Ljava/time/Instant;",
         "numberOfOccurrences",
         "",
         "bikeGeneration",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "snapshot",
         "(Ljava/lang/String;Ljava/time/Instant;ILcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;Ljava/lang/String;)V",
         "getSnapshot",
         "()Ljava/lang/String;",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "toString",
         "domain-framework"
   }
)
public final class BikeComponentIssueMetaData extends IssueMetaData {
   @NotNull
   private final String snapshot;

   public BikeComponentIssueMetaData(
      @NotNull String issueId, @Nullable Instant lastOccurrence, int numberOfOccurrences, @NotNull BikeGeneration bikeGeneration, @NotNull String snapshot
   ) {
      super(issueId, lastOccurrence, numberOfOccurrences, bikeGeneration);
      Intrinsics.checkNotNullParameter(issueId, "issueId");
      Intrinsics.checkNotNullParameter(bikeGeneration, "bikeGeneration");
      Intrinsics.checkNotNullParameter(snapshot, "snapshot");
      this.snapshot = snapshot;
   }

   public BikeComponentIssueMetaData(String var1, Instant var2, int var3, BikeGeneration var4, String var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 2) != 0) {
         var2 = null;
      }

      if ((var6 & 4) != 0) {
         var3 = 1;
      }

      if ((var6 & 8) != 0) {
         var4 = BikeGeneration.NONE;
      }

      if ((var6 & 16) != 0) {
         var5 = "";
      }

      this(var1, var2, var3, var4, var5);
   }

   @NotNull
   public final String getSnapshot() {
      return this.snapshot;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      return !(other instanceof BikeComponentIssueMetaData)
         ? false
         : super.equals(other) && Intrinsics.areEqual(this.snapshot, ((BikeComponentIssueMetaData)other).snapshot);
   }

   @Override
   public int hashCode() {
      Object[] var1 = new Object[]{this.getIssueId(), this.getLastOccurrence(), this.getNumberOfOccurrences(), this.getBikeGeneration(), this.snapshot};
      return Objects.hash(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "ComponentIssueMetaData{issueId='"
         + this.getIssueId()
         + "', lastOccurrence="
         + this.getLastOccurrence()
         + ", numberOfOccurrences="
         + this.getNumberOfOccurrences()
         + ", bikeGeneration="
         + this.getBikeGeneration()
         + ", snapshot="
         + this.snapshot
         + "}";
   }
}
