package com.bosch.ebike.diagnostic.bdp.ui.common.report.reportdata;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\t\u00a8\u0006\u001a",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/report/reportdata/ErrorCodeData;",
         "",
         "code",
         "",
         "title",
         "description",
         "additionalData",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getAdditionalData",
         "()Ljava/lang/String;",
         "setAdditionalData",
         "(Ljava/lang/String;)V",
         "getCode",
         "getDescription",
         "getTitle",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-bdp-ui"
   }
)
public final class ErrorCodeData {
   @NotNull
   private final String code;
   @NotNull
   private final String title;
   @NotNull
   private final String description;
   @Nullable
   private String additionalData;

   public ErrorCodeData(@NotNull String code, @NotNull String title, @NotNull String description, @Nullable String additionalData) {
      super();
      Intrinsics.checkNotNullParameter(code, "code");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(description, "description");
      this.code = code;
      this.title = title;
      this.description = description;
      this.additionalData = additionalData;
   }

   public ErrorCodeData(String code, String title, String description, String additionalData, int mask, DefaultConstructorMarker marker) {
      this(code, title, description, ((mask & 8) != 0 ? null : additionalData));
   }

   @NotNull
   public final String getCode() {
      return this.code;
   }

   @NotNull
   public final String getTitle() {
      return this.title;
   }

   @NotNull
   public final String getDescription() {
      return this.description;
   }

   @Nullable
   public final String getAdditionalData() {
      return this.additionalData;
   }

   public final void setAdditionalData(@Nullable String $set$$$) {
      this.additionalData = $set$$$;
   }

   @NotNull
   public final String component1() {
      return this.code;
   }

   @NotNull
   public final String component2() {
      return this.title;
   }

   @NotNull
   public final String component3() {
      return this.description;
   }

   @Nullable
   public final String component4() {
      return this.additionalData;
   }

   @NotNull
   public final ErrorCodeData copy(@NotNull String code, @NotNull String title, @NotNull String description, @Nullable String additionalData) {
      Intrinsics.checkNotNullParameter(code, "code");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(description, "description");
      return new ErrorCodeData(code, title, description, additionalData);
   }

   public static ErrorCodeData copy$default(ErrorCodeData this$0, String code, String title, String description, String additionalData, int mask, Object marker) {
      if ((mask & 1) != 0) {
         code = this$0.code;
      }

      if ((mask & 2) != 0) {
         title = this$0.title;
      }

      if ((mask & 4) != 0) {
         description = this$0.description;
      }

      if ((mask & 8) != 0) {
         additionalData = this$0.additionalData;
      }

      return this$0.copy(code, title, description, additionalData);
   }

   @NotNull
   @Override
   public String toString() {
      return "ErrorCodeData(code="
         + this.code
         + ", title="
         + this.title
         + ", description="
         + this.description
         + ", additionalData="
         + this.additionalData
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.code.hashCode();
      result = result * 31 + this.title.hashCode();
      result = result * 31 + this.description.hashCode();
      return result * 31 + (this.additionalData == null ? 0 : this.additionalData.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ErrorCodeData otherErrorCodeData)) {
         return false;
      } else if (!Intrinsics.areEqual(this.code, otherErrorCodeData.code)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, otherErrorCodeData.title)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.description, otherErrorCodeData.description) ? false : Intrinsics.areEqual(this.additionalData, otherErrorCodeData.additionalData);
      }
   }
}
