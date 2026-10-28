package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common;

import java.time.Instant;
import java.util.Objects;
import java.util.StringJoiner;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0013\u0010$\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010\u0003H\u0096\u0002J\b\u0010&\u001a\u00020\u001dH\u0016J\b\u0010'\u001a\u00020\tH\u0016R\u0011\u0010\b\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\f\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\u0010\u0010\u000bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\t8F\u00a2\u0006\u0006\u001a\u0004\b\u0016\u0010\u000bR\u0013\u0010\u0004\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u0011\u0010\u001c\u001a\u00020\u001d8F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010 \u001a\u0004\u0018\u00010!8F\u00a2\u0006\u0006\u001a\u0004\b\"\u0010#\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/Issue;",
         "T",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "",
         "metaData",
         "details",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/ComponentIssueDetails;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/ComponentIssueDetails;)V",
         "description",
         "",
         "getDescription",
         "()Ljava/lang/String;",
         "isAllowedToDelete",
         "",
         "()Z",
         "issueId",
         "getIssueId",
         "lastOccurrence",
         "Ljava/time/Instant;",
         "getLastOccurrence",
         "()Ljava/time/Instant;",
         "measures",
         "getMeasures",
         "getMetaData",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/IssueMetaData;",
         "name",
         "getName",
         "noOccurrences",
         "",
         "getNoOccurrences",
         "()I",
         "severity",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/ComponentIssueDetails$Severity;",
         "getSeverity",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/ComponentIssueDetails$Severity;",
         "equals",
         "other",
         "hashCode",
         "toString",
         "domain-framework"
   }
)
public abstract class Issue<T extends IssueMetaData> {
   @NotNull
   private final T metaData;
   @NotNull
   private final ComponentIssueDetails details;

   public Issue(@NotNull T metaData, @NotNull ComponentIssueDetails details) {
      super();
      Intrinsics.checkNotNullParameter(metaData, "metaData");
      Intrinsics.checkNotNullParameter(details, "details");
      this.metaData = (T)metaData;
      this.details = details;
   }

   @NotNull
   public final T getMetaData() {
      return this.metaData;
   }

   @NotNull
   public final String getIssueId() {
      return this.metaData.getIssueId();
   }

   @NotNull
   public final String getName() {
      String var10000 = this.details.getName();
      Intrinsics.checkNotNullExpressionValue(var10000, "details.name");
      return var10000;
   }

   @Nullable
   public final ComponentIssueDetails.Severity getSeverity() {
      return this.details.getSeverity();
   }

   @NotNull
   public final String getDescription() {
      String var10000 = this.details.getDescription();
      Intrinsics.checkNotNullExpressionValue(var10000, "details.description");
      return var10000;
   }

   @Nullable
   public final Instant getLastOccurrence() {
      return this.metaData.getLastOccurrence();
   }

   @Nullable
   public final String getMeasures() {
      return this.details.getMeasures();
   }

   public final int getNoOccurrences() {
      return this.metaData.getNumberOfOccurrences();
   }

   public final boolean isAllowedToDelete() {
      return this.details.getIsAllowedToDelete();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!Intrinsics.areEqual(this.getClass(), other != null ? other.getClass() : null)) {
         return false;
      }

      Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue<*>");
      return Intrinsics.areEqual(this.metaData, ((Issue)other).metaData) && Intrinsics.areEqual(this.details, ((Issue)other).details);
   }

   @Override
   public int hashCode() {
      Object[] var1 = new Object[]{this.metaData, this.details};
      return Objects.hash(var1);
   }

   @NotNull
   @Override
   public String toString() {
      String var10000 = new StringJoiner(", ", Issue.class.getSimpleName() + "[", "]")
         .add("code='" + this.getIssueId() + "'")
         .add("name='" + this.getName() + "'")
         .add("severity=" + this.getSeverity())
         .add("description='" + this.getDescription() + "'")
         .add("measures='" + this.getMeasures() + "'")
         .add("lastOccurrence='" + this.getLastOccurrence() + "'")
         .add("numberOfOccurrences=" + this.getNoOccurrences())
         .toString();
      Intrinsics.checkNotNullExpressionValue(var10000, "StringJoiner(\", \", Issue\u2026ences\")\n      .toString()");
      return var10000;
   }
}
