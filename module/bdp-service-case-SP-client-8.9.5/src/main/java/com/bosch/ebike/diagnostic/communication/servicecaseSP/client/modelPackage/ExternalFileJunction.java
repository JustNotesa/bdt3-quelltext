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
      String id,
      Boolean isDeleted,
      String name,
      String createdDate,
      String createdById,
      String lastModifiedDate,
      String lastModifiedById,
      String systemModstamp,
      String externalFile,
      String uniqueId,
      String linkedEntityId,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask & 1) != 0 ? null : id),
         (Boolean)((mask & 2) != 0 ? null : isDeleted),
         (String)((mask & 4) != 0 ? null : name),
         (String)((mask & 8) != 0 ? null : createdDate),
         (String)((mask & 16) != 0 ? null : createdById),
         (String)((mask & 32) != 0 ? null : lastModifiedDate),
         (String)((mask & 64) != 0 ? null : lastModifiedById),
         (String)((mask & 128) != 0 ? null : systemModstamp),
         (String)((mask & 256) != 0 ? null : externalFile),
         (String)((mask & 512) != 0 ? null : uniqueId),
         (String)((mask & 1024) != 0 ? null : linkedEntityId)
      );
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
      ExternalFileJunction self,
      String id,
      Boolean isDeleted,
      String name,
      String createdDate,
      String createdById,
      String lastModifiedDate,
      String lastModifiedById,
      String systemModstamp,
      String externalFile,
      String uniqueId,
      String linkedEntityId,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         id = self.id;
      }

      if ((mask & 2) != 0) {
         isDeleted = self.isDeleted;
      }

      if ((mask & 4) != 0) {
         name = self.name;
      }

      if ((mask & 8) != 0) {
         createdDate = self.createdDate;
      }

      if ((mask & 16) != 0) {
         createdById = self.createdById;
      }

      if ((mask & 32) != 0) {
         lastModifiedDate = self.lastModifiedDate;
      }

      if ((mask & 64) != 0) {
         lastModifiedById = self.lastModifiedById;
      }

      if ((mask & 128) != 0) {
         systemModstamp = self.systemModstamp;
      }

      if ((mask & 256) != 0) {
         externalFile = self.externalFile;
      }

      if ((mask & 512) != 0) {
         uniqueId = self.uniqueId;
      }

      if ((mask & 1024) != 0) {
         linkedEntityId = self.linkedEntityId;
      }

      return self.copy(id, isDeleted, name, createdDate, createdById, lastModifiedDate, lastModifiedById, systemModstamp, externalFile, uniqueId, linkedEntityId);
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
      } else if (!(other instanceof ExternalFileJunction otherExternalFileJunction)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherExternalFileJunction.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDeleted, otherExternalFileJunction.isDeleted)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherExternalFileJunction.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdDate, otherExternalFileJunction.createdDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdById, otherExternalFileJunction.createdById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedDate, otherExternalFileJunction.lastModifiedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedById, otherExternalFileJunction.lastModifiedById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemModstamp, otherExternalFileJunction.systemModstamp)) {
         return false;
      } else if (!Intrinsics.areEqual(this.externalFile, otherExternalFileJunction.externalFile)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.uniqueId, otherExternalFileJunction.uniqueId) ? false : Intrinsics.areEqual(this.linkedEntityId, otherExternalFileJunction.linkedEntityId);
      }
   }

   public ExternalFileJunction() {
      this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
   }
}
