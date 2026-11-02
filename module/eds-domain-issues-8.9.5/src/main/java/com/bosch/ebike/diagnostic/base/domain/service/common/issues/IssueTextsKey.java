package com.bosch.ebike.diagnostic.base.domain.service.common.issues;

import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0001H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueTextsKey;",
         "",
         "locale",
         "",
         "roleIdentifier",
         "bikeGeneration",
         "Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "(Ljava/lang/String;Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;)V",
         "getBikeGeneration",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/BikeGeneration;",
         "getLocale",
         "()Ljava/lang/String;",
         "getRoleIdentifier",
         "()Ljava/lang/Object;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-domain-issues"
   }
)
public final class IssueTextsKey {
   @NotNull
   private final String locale;
   @NotNull
   private final Object roleIdentifier;
   @NotNull
   private final BikeGeneration bikeGeneration;

   public IssueTextsKey(@NotNull String locale, @NotNull Object roleIdentifier, @NotNull BikeGeneration bikeGeneration) {
      super();
      Intrinsics.checkNotNullParameter(locale, "locale");
      Intrinsics.checkNotNullParameter(roleIdentifier, "roleIdentifier");
      Intrinsics.checkNotNullParameter(bikeGeneration, "bikeGeneration");
      this.locale = locale;
      this.roleIdentifier = roleIdentifier;
      this.bikeGeneration = bikeGeneration;
   }

   @NotNull
   public final String getLocale() {
      return this.locale;
   }

   @NotNull
   public final Object getRoleIdentifier() {
      return this.roleIdentifier;
   }

   @NotNull
   public final BikeGeneration getBikeGeneration() {
      return this.bikeGeneration;
   }

   @NotNull
   public final String component1() {
      return this.locale;
   }

   @NotNull
   public final Object component2() {
      return this.roleIdentifier;
   }

   @NotNull
   public final BikeGeneration component3() {
      return this.bikeGeneration;
   }

   @NotNull
   public final IssueTextsKey copy(@NotNull String locale, @NotNull Object roleIdentifier, @NotNull BikeGeneration bikeGeneration) {
      Intrinsics.checkNotNullParameter(locale, "locale");
      Intrinsics.checkNotNullParameter(roleIdentifier, "roleIdentifier");
      Intrinsics.checkNotNullParameter(bikeGeneration, "bikeGeneration");
      return new IssueTextsKey(locale, roleIdentifier, bikeGeneration);
   }

   public static IssueTextsKey copy$default(IssueTextsKey this$0, String locale, Object roleIdentifier, BikeGeneration bikeGeneration, int mask, Object marker) {
      if ((mask & 1) != 0) {
         locale = this$0.locale;
      }

      if ((mask & 2) != 0) {
         roleIdentifier = this$0.roleIdentifier;
      }

      if ((mask & 4) != 0) {
         bikeGeneration = this$0.bikeGeneration;
      }

      return this$0.copy(locale, roleIdentifier, bikeGeneration);
   }

   @NotNull
   @Override
   public String toString() {
      return "IssueTextsKey(locale=" + this.locale + ", roleIdentifier=" + this.roleIdentifier + ", bikeGeneration=" + this.bikeGeneration + ")";
   }

   @Override
   public int hashCode() {
      int result = this.locale.hashCode();
      result = result * 31 + this.roleIdentifier.hashCode();
      return result * 31 + this.bikeGeneration.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IssueTextsKey otherIssueTextsKey)) {
         return false;
      } else if (!Intrinsics.areEqual(this.locale, otherIssueTextsKey.locale)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.roleIdentifier, otherIssueTextsKey.roleIdentifier) ? false : this.bikeGeneration == otherIssueTextsKey.bikeGeneration;
      }
   }
}
