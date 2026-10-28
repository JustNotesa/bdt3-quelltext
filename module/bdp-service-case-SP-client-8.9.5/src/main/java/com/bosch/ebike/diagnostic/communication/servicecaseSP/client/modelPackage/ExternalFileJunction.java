package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage;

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
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0092\u0001\u0010(\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010)J\u0013\u0010*\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020-H\u00d6\u0001J\t\u0010.\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0004\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011\u00a8\u0006/",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunction;",
         "",
         "id",
         "",
         "isDeleted",
         "",
         "name",
         "createdDate",
         "createdById",
         "lastModifiedDate",
         "lastModifiedById",
         "systemModstamp",
         "externalFile",
         "uniqueId",
         "linkedEntityId",
         "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getCreatedById",
         "()Ljava/lang/String;",
         "getCreatedDate",
         "getExternalFile",
         "getId",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getLastModifiedById",
         "getLastModifiedDate",
         "getLinkedEntityId",
         "getName",
         "getSystemModstamp",
         "getUniqueId",
         "component1",
         "component10",
         "component11",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunction;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-service-case-SP-client"
   }
)
public final class ExternalFileJunction {
   @Nullable
   private final String id;
   @Nullable
   private final Boolean isDeleted;
   @Nullable
   private final String name;
   @Nullable
   private final String createdDate;
   @Nullable
   private final String createdById;
   @Nullable
   private final String lastModifiedDate;
   @Nullable
   private final String lastModifiedById;
   @Nullable
   private final String systemModstamp;
   @Nullable
   private final String externalFile;
   @Nullable
   private final String uniqueId;
   @Nullable
   private final String linkedEntityId;

   public ExternalFileJunction(
      @Json(name = "id") @Nullable String id,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "name") @Nullable String name,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "externalFile") @Nullable String externalFile,
      @Json(name = "uniqueId") @Nullable String uniqueId,
      @Json(name = "linkedEntityId") @Nullable String linkedEntityId
   ) {
      this.id = id;
      this.isDeleted = isDeleted;
      this.name = name;
      this.createdDate = createdDate;
      this.createdById = createdById;
      this.lastModifiedDate = lastModifiedDate;
      this.lastModifiedById = lastModifiedById;
      this.systemModstamp = systemModstamp;
      this.externalFile = externalFile;
      this.uniqueId = uniqueId;
      this.linkedEntityId = linkedEntityId;
   }

   public ExternalFileJunction(
      String var1,
      Boolean var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      int var12,
      DefaultConstructorMarker var13
   ) {
      if ((var12 & 1) != 0) {
         var1 = null;
      }

      if ((var12 & 2) != 0) {
         var2 = null;
      }

      if ((var12 & 4) != 0) {
         var3 = null;
      }

      if ((var12 & 8) != 0) {
         var4 = null;
      }

      if ((var12 & 16) != 0) {
         var5 = null;
      }

      if ((var12 & 32) != 0) {
         var6 = null;
      }

      if ((var12 & 64) != 0) {
         var7 = null;
      }

      if ((var12 & 128) != 0) {
         var8 = null;
      }

      if ((var12 & 256) != 0) {
         var9 = null;
      }

      if ((var12 & 512) != 0) {
         var10 = null;
      }

      if ((var12 & 1024) != 0) {
         var11 = null;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final Boolean isDeleted() {
      return this.isDeleted;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getCreatedDate() {
      return this.createdDate;
   }

   @Nullable
   public final String getCreatedById() {
      return this.createdById;
   }

   @Nullable
   public final String getLastModifiedDate() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String getLastModifiedById() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String getSystemModstamp() {
      return this.systemModstamp;
   }

   @Nullable
   public final String getExternalFile() {
      return this.externalFile;
   }

   @Nullable
   public final String getUniqueId() {
      return this.uniqueId;
   }

   @Nullable
   public final String getLinkedEntityId() {
      return this.linkedEntityId;
   }

   @Nullable
   public final String component1() {
      return this.id;
   }

   @Nullable
   public final Boolean component2() {
      return this.isDeleted;
   }

   @Nullable
   public final String component3() {
      return this.name;
   }

   @Nullable
   public final String component4() {
      return this.createdDate;
   }

   @Nullable
   public final String component5() {
      return this.createdById;
   }

   @Nullable
   public final String component6() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String component7() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String component8() {
      return this.systemModstamp;
   }

   @Nullable
   public final String component9() {
      return this.externalFile;
   }

   @Nullable
   public final String component10() {
      return this.uniqueId;
   }

   @Nullable
   public final String component11() {
      return this.linkedEntityId;
   }

   @NotNull
   public final ExternalFileJunction copy(
      @Json(name = "id") @Nullable String id,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "name") @Nullable String name,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "externalFile") @Nullable String externalFile,
      @Json(name = "uniqueId") @Nullable String uniqueId,
      @Json(name = "linkedEntityId") @Nullable String linkedEntityId
   ) {
      return new ExternalFileJunction(
         id, isDeleted, name, createdDate, createdById, lastModifiedDate, lastModifiedById, systemModstamp, externalFile, uniqueId, linkedEntityId
      );
   }

   public static ExternalFileJunction copy$default(
      ExternalFileJunction var0,
      String var1,
      Boolean var2,
      String var3,
      String var4,
      String var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      int var12,
      Object var13
   ) {
      if ((var12 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var12 & 2) != 0) {
         var2 = var0.isDeleted;
      }

      if ((var12 & 4) != 0) {
         var3 = var0.name;
      }

      if ((var12 & 8) != 0) {
         var4 = var0.createdDate;
      }

      if ((var12 & 16) != 0) {
         var5 = var0.createdById;
      }

      if ((var12 & 32) != 0) {
         var6 = var0.lastModifiedDate;
      }

      if ((var12 & 64) != 0) {
         var7 = var0.lastModifiedById;
      }

      if ((var12 & 128) != 0) {
         var8 = var0.systemModstamp;
      }

      if ((var12 & 256) != 0) {
         var9 = var0.externalFile;
      }

      if ((var12 & 512) != 0) {
         var10 = var0.uniqueId;
      }

      if ((var12 & 1024) != 0) {
         var11 = var0.linkedEntityId;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @NotNull
   @Override
   public String toString() {
      return "ExternalFileJunction(id="
         + this.id
         + ", isDeleted="
         + this.isDeleted
         + ", name="
         + this.name
         + ", createdDate="
         + this.createdDate
         + ", createdById="
         + this.createdById
         + ", lastModifiedDate="
         + this.lastModifiedDate
         + ", lastModifiedById="
         + this.lastModifiedById
         + ", systemModstamp="
         + this.systemModstamp
         + ", externalFile="
         + this.externalFile
         + ", uniqueId="
         + this.uniqueId
         + ", linkedEntityId="
         + this.linkedEntityId
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.isDeleted == null ? 0 : this.isDeleted.hashCode());
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.createdDate == null ? 0 : this.createdDate.hashCode());
      result = result * 31 + (this.createdById == null ? 0 : this.createdById.hashCode());
      result = result * 31 + (this.lastModifiedDate == null ? 0 : this.lastModifiedDate.hashCode());
      result = result * 31 + (this.lastModifiedById == null ? 0 : this.lastModifiedById.hashCode());
      result = result * 31 + (this.systemModstamp == null ? 0 : this.systemModstamp.hashCode());
      result = result * 31 + (this.externalFile == null ? 0 : this.externalFile.hashCode());
      result = result * 31 + (this.uniqueId == null ? 0 : this.uniqueId.hashCode());
      return result * 31 + (this.linkedEntityId == null ? 0 : this.linkedEntityId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ExternalFileJunction var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDeleted, var2.isDeleted)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdDate, var2.createdDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdById, var2.createdById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedDate, var2.lastModifiedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedById, var2.lastModifiedById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemModstamp, var2.systemModstamp)) {
         return false;
      } else if (!Intrinsics.areEqual(this.externalFile, var2.externalFile)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.uniqueId, var2.uniqueId) ? false : Intrinsics.areEqual(this.linkedEntityId, var2.linkedEntityId);
      }
   }

   public ExternalFileJunction() {
      this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
   }
}
