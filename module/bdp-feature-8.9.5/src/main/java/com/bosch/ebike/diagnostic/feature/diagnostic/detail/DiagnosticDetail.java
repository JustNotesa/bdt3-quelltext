package com.bosch.ebike.diagnostic.feature.diagnostic.detail;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010\u0006J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u00c6\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00018\u0000H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ0\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00018\u0000H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "T",
         "",
         "detail",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "value",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;Ljava/lang/Object;)V",
         "getDetail",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;",
         "getValue",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "component1",
         "component2",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetailId;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/DiagnosticDetail;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-feature"
   }
)
public final class DiagnosticDetail<T> {
   @NotNull
   private final DiagnosticDetailId<T> detail;
   @Nullable
   private final T value;

   public DiagnosticDetail(@NotNull DiagnosticDetailId<T> detail, @Nullable T value) {
      super();
      Intrinsics.checkNotNullParameter(detail, "detail");
      this.detail = detail;
      this.value = (T)value;
   }

   @NotNull
   public final DiagnosticDetailId<T> getDetail() {
      return this.detail;
   }

   @Nullable
   public final T getValue() {
      return this.value;
   }

   @NotNull
   public final DiagnosticDetailId<T> component1() {
      return this.detail;
   }

   @Nullable
   public final T component2() {
      return this.value;
   }

   @NotNull
   public final DiagnosticDetail<T> copy(@NotNull DiagnosticDetailId<T> detail, @Nullable T value) {
      Intrinsics.checkNotNullParameter(detail, "detail");
      return new DiagnosticDetail<>(detail, (T)value);
   }

   public static DiagnosticDetail copy$default(DiagnosticDetail this$0, DiagnosticDetailId detail, Object value, int mask, Object marker) {
      if ((mask & 1) != 0) {
         detail = this$0.detail;
      }

      if ((mask & 2) != 0) {
         value = this$0.value;
      }

      return this$0.copy(detail, value);
   }

   @NotNull
   @Override
   public String toString() {
      return "DiagnosticDetail(detail=" + this.detail + ", value=" + this.value + ")";
   }

   @Override
   public int hashCode() {
      int result = this.detail.hashCode();
      return result * 31 + (this.value == null ? 0 : this.value.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DiagnosticDetail otherDetail)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.detail, otherDetail.detail) ? false : Intrinsics.areEqual(this.value, otherDetail.value);
      }
   }
}
