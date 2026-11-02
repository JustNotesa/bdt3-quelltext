package com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b,\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002CDB\u00b9\u0001\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\u0002\u0010\u0016J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u000b\u0010/\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u000b\u00101\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0002\u0010\u001eJ\u000b\u00103\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u00c2\u0001\u0010;\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u00c6\u0001\u00a2\u0006\u0002\u0010<J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010@\u001a\u00020AH\u00d6\u0001J\t\u0010B\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b+\u0010\u001e\u00a8\u0006E",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment;",
         "",
         "attachmentId",
         "Ljava/util/UUID;",
         "bucket",
         "",
         "objectKey",
         "transactionId",
         "referenceId",
         "origin",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Origin;",
         "category",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Category;",
         "fileName",
         "fileExtension",
         "mimeType",
         "createdAt",
         "",
         "uploadUrl",
         "uploadUrlExpiration",
         "downloadUrl",
         "downloadUrlExpiration",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Origin;Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)V",
         "getAttachmentId",
         "()Ljava/util/UUID;",
         "getBucket",
         "()Ljava/lang/String;",
         "getCategory",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Category;",
         "getCreatedAt",
         "()Ljava/lang/Long;",
         "Ljava/lang/Long;",
         "getDownloadUrl",
         "getDownloadUrlExpiration",
         "getFileExtension",
         "getFileName",
         "getMimeType",
         "getObjectKey",
         "getOrigin",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Origin;",
         "getReferenceId",
         "getTransactionId",
         "getUploadUrl",
         "getUploadUrlExpiration",
         "component1",
         "component10",
         "component11",
         "component12",
         "component13",
         "component14",
         "component15",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Ljava/util/UUID;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Origin;Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;)Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "Category",
         "Origin",
         "bdp-service-case-client"
   }
)
public final class Attachment {
   @Nullable
   private final UUID attachmentId;
   @Nullable
   private final String bucket;
   @Nullable
   private final String objectKey;
   @Nullable
   private final String transactionId;
   @Nullable
   private final String referenceId;
   @Nullable
   private final Attachment.Origin origin;
   @Nullable
   private final Attachment.Category category;
   @Nullable
   private final String fileName;
   @Nullable
   private final String fileExtension;
   @Nullable
   private final String mimeType;
   @Nullable
   private final Long createdAt;
   @Nullable
   private final String uploadUrl;
   @Nullable
   private final Long uploadUrlExpiration;
   @Nullable
   private final String downloadUrl;
   @Nullable
   private final Long downloadUrlExpiration;

   public Attachment(
      @Json(name = "attachmentId") @Nullable UUID attachmentId,
      @Json(name = "bucket") @Nullable String bucket,
      @Json(name = "objectKey") @Nullable String objectKey,
      @Json(name = "transactionId") @Nullable String transactionId,
      @Json(name = "referenceId") @Nullable String referenceId,
      @Json(name = "origin") @Nullable Attachment.Origin origin,
      @Json(name = "category") @Nullable Attachment.Category category,
      @Json(name = "fileName") @Nullable String fileName,
      @Json(name = "fileExtension") @Nullable String fileExtension,
      @Json(name = "mimeType") @Nullable String mimeType,
      @Json(name = "createdAt") @Nullable Long createdAt,
      @Json(name = "uploadUrl") @Nullable String uploadUrl,
      @Json(name = "uploadUrlExpiration") @Nullable Long uploadUrlExpiration,
      @Json(name = "downloadUrl") @Nullable String downloadUrl,
      @Json(name = "downloadUrlExpiration") @Nullable Long downloadUrlExpiration
   ) {
      this.attachmentId = attachmentId;
      this.bucket = bucket;
      this.objectKey = objectKey;
      this.transactionId = transactionId;
      this.referenceId = referenceId;
      this.origin = origin;
      this.category = category;
      this.fileName = fileName;
      this.fileExtension = fileExtension;
      this.mimeType = mimeType;
      this.createdAt = createdAt;
      this.uploadUrl = uploadUrl;
      this.uploadUrlExpiration = uploadUrlExpiration;
      this.downloadUrl = downloadUrl;
      this.downloadUrlExpiration = downloadUrlExpiration;
   }

   public Attachment(
      UUID attachmentId,
      String bucket,
      String objectKey,
      String transactionId,
      String referenceId,
      Attachment.Origin origin,
      Attachment.Category category,
      String fileName,
      String fileExtension,
      String mimeType,
      Long createdAt,
      String uploadUrl,
      Long uploadUrlExpiration,
      String downloadUrl,
      Long downloadUrlExpiration,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(((mask & 1) != 0 ? null : attachmentId), ((mask & 2) != 0 ? null : bucket), ((mask & 4) != 0 ? null : objectKey), ((mask & 8) != 0 ? null : transactionId), ((mask & 16) != 0 ? null : referenceId), ((mask & 32) != 0 ? null : origin), ((mask & 64) != 0 ? null : category), ((mask & 128) != 0 ? null : fileName), ((mask & 256) != 0 ? null : fileExtension), ((mask & 512) != 0 ? null : mimeType), ((mask & 1024) != 0 ? null : createdAt), ((mask & 2048) != 0 ? null : uploadUrl), ((mask & 4096) != 0 ? null : uploadUrlExpiration), ((mask & 8192) != 0 ? null : downloadUrl), ((mask & 16384) != 0 ? null : downloadUrlExpiration));
   }

   @Nullable
   public final UUID getAttachmentId() {
      return this.attachmentId;
   }

   @Nullable
   public final String getBucket() {
      return this.bucket;
   }

   @Nullable
   public final String getObjectKey() {
      return this.objectKey;
   }

   @Nullable
   public final String getTransactionId() {
      return this.transactionId;
   }

   @Nullable
   public final String getReferenceId() {
      return this.referenceId;
   }

   @Nullable
   public final Attachment.Origin getOrigin() {
      return this.origin;
   }

   @Nullable
   public final Attachment.Category getCategory() {
      return this.category;
   }

   @Nullable
   public final String getFileName() {
      return this.fileName;
   }

   @Nullable
   public final String getFileExtension() {
      return this.fileExtension;
   }

   @Nullable
   public final String getMimeType() {
      return this.mimeType;
   }

   @Nullable
   public final Long getCreatedAt() {
      return this.createdAt;
   }

   @Nullable
   public final String getUploadUrl() {
      return this.uploadUrl;
   }

   @Nullable
   public final Long getUploadUrlExpiration() {
      return this.uploadUrlExpiration;
   }

   @Nullable
   public final String getDownloadUrl() {
      return this.downloadUrl;
   }

   @Nullable
   public final Long getDownloadUrlExpiration() {
      return this.downloadUrlExpiration;
   }

   @Nullable
   public final UUID component1() {
      return this.attachmentId;
   }

   @Nullable
   public final String component2() {
      return this.bucket;
   }

   @Nullable
   public final String component3() {
      return this.objectKey;
   }

   @Nullable
   public final String component4() {
      return this.transactionId;
   }

   @Nullable
   public final String component5() {
      return this.referenceId;
   }

   @Nullable
   public final Attachment.Origin component6() {
      return this.origin;
   }

   @Nullable
   public final Attachment.Category component7() {
      return this.category;
   }

   @Nullable
   public final String component8() {
      return this.fileName;
   }

   @Nullable
   public final String component9() {
      return this.fileExtension;
   }

   @Nullable
   public final String component10() {
      return this.mimeType;
   }

   @Nullable
   public final Long component11() {
      return this.createdAt;
   }

   @Nullable
   public final String component12() {
      return this.uploadUrl;
   }

   @Nullable
   public final Long component13() {
      return this.uploadUrlExpiration;
   }

   @Nullable
   public final String component14() {
      return this.downloadUrl;
   }

   @Nullable
   public final Long component15() {
      return this.downloadUrlExpiration;
   }

   @NotNull
   public final Attachment copy(
      @Json(name = "attachmentId") @Nullable UUID attachmentId,
      @Json(name = "bucket") @Nullable String bucket,
      @Json(name = "objectKey") @Nullable String objectKey,
      @Json(name = "transactionId") @Nullable String transactionId,
      @Json(name = "referenceId") @Nullable String referenceId,
      @Json(name = "origin") @Nullable Attachment.Origin origin,
      @Json(name = "category") @Nullable Attachment.Category category,
      @Json(name = "fileName") @Nullable String fileName,
      @Json(name = "fileExtension") @Nullable String fileExtension,
      @Json(name = "mimeType") @Nullable String mimeType,
      @Json(name = "createdAt") @Nullable Long createdAt,
      @Json(name = "uploadUrl") @Nullable String uploadUrl,
      @Json(name = "uploadUrlExpiration") @Nullable Long uploadUrlExpiration,
      @Json(name = "downloadUrl") @Nullable String downloadUrl,
      @Json(name = "downloadUrlExpiration") @Nullable Long downloadUrlExpiration
   ) {
      return new Attachment(
         attachmentId,
         bucket,
         objectKey,
         transactionId,
         referenceId,
         origin,
         category,
         fileName,
         fileExtension,
         mimeType,
         createdAt,
         uploadUrl,
         uploadUrlExpiration,
         downloadUrl,
         downloadUrlExpiration
      );
   }

   public static Attachment copy$default(
      Attachment attachment,
      UUID attachmentId,
      String bucket,
      String objectKey,
      String transactionId,
      String referenceId,
      Attachment.Origin origin,
      Attachment.Category category,
      String fileName,
      String fileExtension,
      String mimeType,
      Long createdAt,
      String uploadUrl,
      Long uploadUrlExpiration,
      String downloadUrl,
      Long downloadUrlExpiration,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         attachmentId = attachment.attachmentId;
      }

      if ((mask & 2) != 0) {
         bucket = attachment.bucket;
      }

      if ((mask & 4) != 0) {
         objectKey = attachment.objectKey;
      }

      if ((mask & 8) != 0) {
         transactionId = attachment.transactionId;
      }

      if ((mask & 16) != 0) {
         referenceId = attachment.referenceId;
      }

      if ((mask & 32) != 0) {
         origin = attachment.origin;
      }

      if ((mask & 64) != 0) {
         category = attachment.category;
      }

      if ((mask & 128) != 0) {
         fileName = attachment.fileName;
      }

      if ((mask & 256) != 0) {
         fileExtension = attachment.fileExtension;
      }

      if ((mask & 512) != 0) {
         mimeType = attachment.mimeType;
      }

      if ((mask & 1024) != 0) {
         createdAt = attachment.createdAt;
      }

      if ((mask & 2048) != 0) {
         uploadUrl = attachment.uploadUrl;
      }

      if ((mask & 4096) != 0) {
         uploadUrlExpiration = attachment.uploadUrlExpiration;
      }

      if ((mask & 8192) != 0) {
         downloadUrl = attachment.downloadUrl;
      }

      if ((mask & 16384) != 0) {
         downloadUrlExpiration = attachment.downloadUrlExpiration;
      }

      return attachment.copy(attachmentId, bucket, objectKey, transactionId, referenceId, origin, category, fileName, fileExtension, mimeType, createdAt, uploadUrl, uploadUrlExpiration, downloadUrl, downloadUrlExpiration);
   }

   @NotNull
   @Override
   public String toString() {
      return "Attachment(attachmentId="
         + this.attachmentId
         + ", bucket="
         + this.bucket
         + ", objectKey="
         + this.objectKey
         + ", transactionId="
         + this.transactionId
         + ", referenceId="
         + this.referenceId
         + ", origin="
         + this.origin
         + ", category="
         + this.category
         + ", fileName="
         + this.fileName
         + ", fileExtension="
         + this.fileExtension
         + ", mimeType="
         + this.mimeType
         + ", createdAt="
         + this.createdAt
         + ", uploadUrl="
         + this.uploadUrl
         + ", uploadUrlExpiration="
         + this.uploadUrlExpiration
         + ", downloadUrl="
         + this.downloadUrl
         + ", downloadUrlExpiration="
         + this.downloadUrlExpiration
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.attachmentId == null ? 0 : this.attachmentId.hashCode();
      result = result * 31 + (this.bucket == null ? 0 : this.bucket.hashCode());
      result = result * 31 + (this.objectKey == null ? 0 : this.objectKey.hashCode());
      result = result * 31 + (this.transactionId == null ? 0 : this.transactionId.hashCode());
      result = result * 31 + (this.referenceId == null ? 0 : this.referenceId.hashCode());
      result = result * 31 + (this.origin == null ? 0 : this.origin.hashCode());
      result = result * 31 + (this.category == null ? 0 : this.category.hashCode());
      result = result * 31 + (this.fileName == null ? 0 : this.fileName.hashCode());
      result = result * 31 + (this.fileExtension == null ? 0 : this.fileExtension.hashCode());
      result = result * 31 + (this.mimeType == null ? 0 : this.mimeType.hashCode());
      result = result * 31 + (this.createdAt == null ? 0 : this.createdAt.hashCode());
      result = result * 31 + (this.uploadUrl == null ? 0 : this.uploadUrl.hashCode());
      result = result * 31 + (this.uploadUrlExpiration == null ? 0 : this.uploadUrlExpiration.hashCode());
      result = result * 31 + (this.downloadUrl == null ? 0 : this.downloadUrl.hashCode());
      return result * 31 + (this.downloadUrlExpiration == null ? 0 : this.downloadUrlExpiration.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Attachment attachment)) {
         return false;
      } else if (!Intrinsics.areEqual(this.attachmentId, attachment.attachmentId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bucket, attachment.bucket)) {
         return false;
      } else if (!Intrinsics.areEqual(this.objectKey, attachment.objectKey)) {
         return false;
      } else if (!Intrinsics.areEqual(this.transactionId, attachment.transactionId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.referenceId, attachment.referenceId)) {
         return false;
      } else if (this.origin != attachment.origin) {
         return false;
      } else if (this.category != attachment.category) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileName, attachment.fileName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fileExtension, attachment.fileExtension)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mimeType, attachment.mimeType)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdAt, attachment.createdAt)) {
         return false;
      } else if (!Intrinsics.areEqual(this.uploadUrl, attachment.uploadUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.uploadUrlExpiration, attachment.uploadUrlExpiration)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.downloadUrl, attachment.downloadUrl) ? false : Intrinsics.areEqual(this.downloadUrlExpiration, attachment.downloadUrlExpiration);
      }
   }

   public Attachment() {
      this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Category;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "diagnosticReport",
            "invoiceDocument",
            "shippingDocument",
            "letter",
            "pictureReference",
            "bugReport",
            "other",
            "unclassified",
            "bdp-service-case-client"
      }
   )
   public enum Category {
      @Json(name = "DiagnosticReport")
      diagnosticReport("DiagnosticReport"),
      @Json(name = "InvoiceDocument")
      invoiceDocument("InvoiceDocument"),
      @Json(name = "ShippingDocument")
      shippingDocument("ShippingDocument"),
      @Json(name = "Letter")
      letter("Letter"),
      @Json(name = "PictureReference")
      pictureReference("PictureReference"),
      @Json(name = "BugReport")
      bugReport("BugReport"),
      @Json(name = "Other")
      other("Other"),
      @Json(name = "Unclassified")
      unclassified("Unclassified");

      @NotNull
      private final String value;
      private static final Attachment.Category[] $VALUES = $values();

      Category(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Attachment.Category[] $values() {
         return new Attachment.Category[]{diagnosticReport, invoiceDocument, shippingDocument, letter, pictureReference, bugReport, other, unclassified};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment$Origin;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "emailAttachment",
            "bdpTool",
            "pcTool",
            "agentUpload",
            "formHandler",
            "bdp-service-case-client"
      }
   )
   public enum Origin {
      @Json(name = "EmailAttachment")
      emailAttachment("EmailAttachment"),
      @Json(name = "BdpTool")
      bdpTool("BdpTool"),
      @Json(name = "PcTool")
      pcTool("PcTool"),
      @Json(name = "AgentUpload")
      agentUpload("AgentUpload"),
      @Json(name = "FormHandler")
      formHandler("FormHandler");

      @NotNull
      private final String value;
      private static final Attachment.Origin[] $VALUES = $values();

      Origin(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Attachment.Origin[] $values() {
         return new Attachment.Origin[]{emailAttachment, bdpTool, pcTool, agentUpload, formHandler};
      }
   }
}
