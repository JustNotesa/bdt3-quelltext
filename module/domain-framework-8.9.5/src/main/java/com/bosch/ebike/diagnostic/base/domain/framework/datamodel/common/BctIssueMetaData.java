package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common;

import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import java.util.Arrays;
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
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0096\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u001b\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0007\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0012",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssueMetaData;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "issueId",
         "",
         "numberOfOccurrences",
         "",
         "issueArguments",
         "",
         "",
         "(Ljava/lang/String;I[Ljava/lang/Object;)V",
         "getIssueArguments",
         "()[Ljava/lang/Object;",
         "[Ljava/lang/Object;",
         "equals",
         "",
         "other",
         "hashCode",
         "toString",
         "domain-framework"
   }
)
public final class BctIssueMetaData extends IssueMetaData {
   @NotNull
   private final Object[] issueArguments;

   public BctIssueMetaData(@NotNull String issueId, int numberOfOccurrences, @NotNull Object[] issueArguments) {
      super(issueId, null, numberOfOccurrences, BikeGeneration.BES3);
      Intrinsics.checkNotNullParameter(issueId, "issueId");
      Intrinsics.checkNotNullParameter(issueArguments, "issueArguments");
      this.issueArguments = issueArguments;
   }

   public BctIssueMetaData(String issueId, int numberOfOccurrences, Object[] issueArguments, int mask, DefaultConstructorMarker marker) {
      this(issueId, ((mask & 2) != 0 ? 1 : numberOfOccurrences), ((mask & 4) != 0 ? new Object[0] : issueArguments));
   }

   @NotNull
   public final Object[] getIssueArguments() {
      return this.issueArguments;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      return !(other instanceof BctIssueMetaData) ? false : super.equals(other) && Arrays.equals(this.issueArguments, ((BctIssueMetaData)other).issueArguments);
   }

   @Override
   public int hashCode() {
      Object[] hashValues = new Object[]{this.getIssueId(), this.getNumberOfOccurrences(), this.issueArguments, this.getBikeGeneration()};
      return Objects.hash(hashValues);
   }

   @NotNull
   @Override
   public String toString() {
      return "ComponentIssueMetaData{issueId='"
         + this.getIssueId()
         + "', numberOfOccurrences="
         + this.getNumberOfOccurrences()
         + ", issueArguments="
         + this.issueArguments
         + ", bikeGenration="
         + this.getBikeGeneration()
         + "}";
   }
}
