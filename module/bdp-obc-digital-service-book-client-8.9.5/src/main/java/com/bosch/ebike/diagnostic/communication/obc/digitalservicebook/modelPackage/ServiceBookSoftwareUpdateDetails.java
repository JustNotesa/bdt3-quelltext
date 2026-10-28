package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceBookSoftwareUpdateDetails;",
         "",
         "old",
         "",
         "new",
         "localizedReleaseNotes",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getLocalizedReleaseNotes",
         "()Ljava/lang/String;",
         "getNew",
         "getOld",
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
         "bdp-obc-digital-service-book-client"
   }
)
public final class ServiceBookSoftwareUpdateDetails {
   @Nullable
   private final String old;
   @Nullable
   private final String new_;
   @Nullable
   private final String localizedReleaseNotes;

   public ServiceBookSoftwareUpdateDetails(
      @Json(name = "old") @Nullable String old,
      @Json(name = "new") @Nullable String new_,
      @Json(name = "localizedReleaseNotes") @Nullable String localizedReleaseNotes
   ) {
      this.old = old;
      this.new_ = new_;
      this.localizedReleaseNotes = localizedReleaseNotes;
   }

   public ServiceBookSoftwareUpdateDetails(String var1, String var2, String var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 1) != 0) {
         var1 = null;
      }

      if ((var4 & 2) != 0) {
         var2 = null;
      }

      if ((var4 & 4) != 0) {
         var3 = null;
      }

      this(var1, var2, var3);
   }

   @Nullable
   public final String getOld() {
      return this.old;
   }

   @Nullable
   public final String getNew() {
      return this.new_;
   }

   @Nullable
   public final String getLocalizedReleaseNotes() {
      return this.localizedReleaseNotes;
   }

   @Nullable
   public final String component1() {
      return this.old;
   }

   @Nullable
   public final String component2() {
      return this.new_;
   }

   @Nullable
   public final String component3() {
      return this.localizedReleaseNotes;
   }

   @NotNull
   public final ServiceBookSoftwareUpdateDetails copy(
      @Json(name = "old") @Nullable String old,
      @Json(name = "new") @Nullable String new_,
      @Json(name = "localizedReleaseNotes") @Nullable String localizedReleaseNotes
   ) {
      return new ServiceBookSoftwareUpdateDetails(old, new_, localizedReleaseNotes);
   }

   public static ServiceBookSoftwareUpdateDetails copy$default(
      ServiceBookSoftwareUpdateDetails var0, String var1, String var2, String var3, int var4, Object var5
   ) {
      if ((var4 & 1) != 0) {
         var1 = var0.old;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.new_;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.localizedReleaseNotes;
      }

      return var0.copy(var1, var2, var3);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceBookSoftwareUpdateDetails(old=" + this.old + ", new=" + this.new_ + ", localizedReleaseNotes=" + this.localizedReleaseNotes + ")";
   }

   @Override
   public int hashCode() {
      int result = this.old == null ? 0 : this.old.hashCode();
      result = result * 31 + (this.new_ == null ? 0 : this.new_.hashCode());
      return result * 31 + (this.localizedReleaseNotes == null ? 0 : this.localizedReleaseNotes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceBookSoftwareUpdateDetails var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.old, var2.old)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.new_, var2.new_) ? false : Intrinsics.areEqual(this.localizedReleaseNotes, var2.localizedReleaseNotes);
      }
   }

   public ServiceBookSoftwareUpdateDetails() {
      this(null, null, null, 7, null);
   }
}
