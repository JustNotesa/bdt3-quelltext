package com.bosch.ebike.diagnostic.bdp.domain.service.fielddata.jsondata;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/fielddata/jsondata/FieldDataState;",
         "",
         "aui",
         "",
         "mainDataHash",
         "extendedDataHash",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getAui",
         "()Ljava/lang/String;",
         "getExtendedDataHash",
         "getMainDataHash",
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
         "bdp-domain"
   }
)
public final class FieldDataState {
   @Nullable
   private final String aui;
   @Nullable
   private final String mainDataHash;
   @Nullable
   private final String extendedDataHash;

   public FieldDataState(
      @Json(name = "aui") @Nullable String aui,
      @Json(name = "mainDataHash") @Nullable String mainDataHash,
      @Json(name = "extendedDataHash") @Nullable String extendedDataHash
   ) {
      this.aui = aui;
      this.mainDataHash = mainDataHash;
      this.extendedDataHash = extendedDataHash;
   }

   public FieldDataState(String aui, String mainDataHash, String extendedDataHash, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : aui), ((mask & 2) != 0 ? null : mainDataHash), ((mask & 4) != 0 ? null : extendedDataHash));
   }

   @Nullable
   public final String getAui() {
      return this.aui;
   }

   @Nullable
   public final String getMainDataHash() {
      return this.mainDataHash;
   }

   @Nullable
   public final String getExtendedDataHash() {
      return this.extendedDataHash;
   }

   @Nullable
   public final String component1() {
      return this.aui;
   }

   @Nullable
   public final String component2() {
      return this.mainDataHash;
   }

   @Nullable
   public final String component3() {
      return this.extendedDataHash;
   }

   @NotNull
   public final FieldDataState copy(
      @Json(name = "aui") @Nullable String aui,
      @Json(name = "mainDataHash") @Nullable String mainDataHash,
      @Json(name = "extendedDataHash") @Nullable String extendedDataHash
   ) {
      return new FieldDataState(aui, mainDataHash, extendedDataHash);
   }

   public static FieldDataState copy$default(FieldDataState this$0, String aui, String mainDataHash, String extendedDataHash, int mask, Object marker) {
      if ((mask & 1) != 0) {
         aui = this$0.aui;
      }

      if ((mask & 2) != 0) {
         mainDataHash = this$0.mainDataHash;
      }

      if ((mask & 4) != 0) {
         extendedDataHash = this$0.extendedDataHash;
      }

      return this$0.copy(aui, mainDataHash, extendedDataHash);
   }

   @NotNull
   @Override
   public String toString() {
      return "FieldDataState(aui=" + this.aui + ", mainDataHash=" + this.mainDataHash + ", extendedDataHash=" + this.extendedDataHash + ")";
   }

   @Override
   public int hashCode() {
      int result = this.aui == null ? 0 : this.aui.hashCode();
      result = result * 31 + (this.mainDataHash == null ? 0 : this.mainDataHash.hashCode());
      return result * 31 + (this.extendedDataHash == null ? 0 : this.extendedDataHash.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof FieldDataState otherFieldDataState)) {
         return false;
      } else if (!Intrinsics.areEqual(this.aui, otherFieldDataState.aui)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.mainDataHash, otherFieldDataState.mainDataHash) ? false : Intrinsics.areEqual(this.extendedDataHash, otherFieldDataState.extendedDataHash);
      }
   }

   public FieldDataState() {
      this(null, null, null, 7, null);
   }
}
