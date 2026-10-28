package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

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
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/CreateSoftwareComponentRestModelReleaseNotesI18n;",
         "",
         "text",
         "",
         "(Ljava/lang/String;)V",
         "getText",
         "()Ljava/lang/String;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-obc-bes2-client"
   }
)
public final class CreateSoftwareComponentRestModelReleaseNotesI18n {
   @Nullable
   private final String text;

   public CreateSoftwareComponentRestModelReleaseNotesI18n(@Json(name = "text") @Nullable String text) {
      this.text = text;
   }

   public CreateSoftwareComponentRestModelReleaseNotesI18n(String var1, int var2, DefaultConstructorMarker var3) {
      if ((var2 & 1) != 0) {
         var1 = null;
      }

      this(var1);
   }

   @Nullable
   public final String getText() {
      return this.text;
   }

   @Nullable
   public final String component1() {
      return this.text;
   }

   @NotNull
   public final CreateSoftwareComponentRestModelReleaseNotesI18n copy(@Json(name = "text") @Nullable String text) {
      return new CreateSoftwareComponentRestModelReleaseNotesI18n(text);
   }

   public static CreateSoftwareComponentRestModelReleaseNotesI18n copy$default(
      CreateSoftwareComponentRestModelReleaseNotesI18n var0, String var1, int var2, Object var3
   ) {
      if ((var2 & 1) != 0) {
         var1 = var0.text;
      }

      return var0.copy(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "CreateSoftwareComponentRestModelReleaseNotesI18n(text=" + this.text + ')';
   }

   @Override
   public int hashCode() {
      return this.text == null ? 0 : this.text.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof CreateSoftwareComponentRestModelReleaseNotesI18n)) {
         return false;
      }

      CreateSoftwareComponentRestModelReleaseNotesI18n var2 = (CreateSoftwareComponentRestModelReleaseNotesI18n)other;
      return Intrinsics.areEqual(this.text, var2.text);
   }

   public CreateSoftwareComponentRestModelReleaseNotesI18n() {
      this(null, 1, null);
   }
}
