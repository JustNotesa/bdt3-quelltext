package com.bosch.ebike.diagnostic.communication.servicecase.client.modelPackage;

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
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001f BA\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JE\u0010\u0018\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO;",
         "",
         "transactionId",
         "",
         "referenceId",
         "origin",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO$Origin;",
         "category",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO$Category;",
         "fileName",
         "(Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO$Origin;Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO$Category;Ljava/lang/String;)V",
         "getCategory",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO$Category;",
         "getFileName",
         "()Ljava/lang/String;",
         "getOrigin",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO$Origin;",
         "getReferenceId",
         "getTransactionId",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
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
public final class AttachmentDTO {
   @Nullable
   private final String transactionId;
   @Nullable
   private final String referenceId;
   @Nullable
   private final AttachmentDTO.Origin origin;
   @Nullable
   private final AttachmentDTO.Category category;
   @Nullable
   private final String fileName;

   public AttachmentDTO(
      @Json(name = "transactionId") @Nullable String transactionId,
      @Json(name = "referenceId") @Nullable String referenceId,
      @Json(name = "origin") @Nullable AttachmentDTO.Origin origin,
      @Json(name = "category") @Nullable AttachmentDTO.Category category,
      @Json(name = "fileName") @Nullable String fileName
   ) {
      this.transactionId = transactionId;
      this.referenceId = referenceId;
      this.origin = origin;
      this.category = category;
      this.fileName = fileName;
   }

   public AttachmentDTO(String transactionId, String referenceId, AttachmentDTO.Origin origin, AttachmentDTO.Category category, String fileName, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : transactionId), ((mask & 2) != 0 ? null : referenceId), ((mask & 4) != 0 ? null : origin), ((mask & 8) != 0 ? null : category), ((mask & 16) != 0 ? null : fileName));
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
   public final AttachmentDTO.Origin getOrigin() {
      return this.origin;
   }

   @Nullable
   public final AttachmentDTO.Category getCategory() {
      return this.category;
   }

   @Nullable
   public final String getFileName() {
      return this.fileName;
   }

   @Nullable
   public final String component1() {
      return this.transactionId;
   }

   @Nullable
   public final String component2() {
      return this.referenceId;
   }

   @Nullable
   public final AttachmentDTO.Origin component3() {
      return this.origin;
   }

   @Nullable
   public final AttachmentDTO.Category component4() {
      return this.category;
   }

   @Nullable
   public final String component5() {
      return this.fileName;
   }

   @NotNull
   public final AttachmentDTO copy(
      @Json(name = "transactionId") @Nullable String transactionId,
      @Json(name = "referenceId") @Nullable String referenceId,
      @Json(name = "origin") @Nullable AttachmentDTO.Origin origin,
      @Json(name = "category") @Nullable AttachmentDTO.Category category,
      @Json(name = "fileName") @Nullable String fileName
   ) {
      return new AttachmentDTO(transactionId, referenceId, origin, category, fileName);
   }

   public static AttachmentDTO copy$default(
      AttachmentDTO attachmentDTO, String transactionId, String referenceId, AttachmentDTO.Origin origin, AttachmentDTO.Category category, String fileName, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         transactionId = attachmentDTO.transactionId;
      }

      if ((mask & 2) != 0) {
         referenceId = attachmentDTO.referenceId;
      }

      if ((mask & 4) != 0) {
         origin = attachmentDTO.origin;
      }

      if ((mask & 8) != 0) {
         category = attachmentDTO.category;
      }

      if ((mask & 16) != 0) {
         fileName = attachmentDTO.fileName;
      }

      return attachmentDTO.copy(transactionId, referenceId, origin, category, fileName);
   }

   @NotNull
   @Override
   public String toString() {
      return "AttachmentDTO(transactionId="
         + this.transactionId
         + ", referenceId="
         + this.referenceId
         + ", origin="
         + this.origin
         + ", category="
         + this.category
         + ", fileName="
         + this.fileName
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.transactionId == null ? 0 : this.transactionId.hashCode();
      result = result * 31 + (this.referenceId == null ? 0 : this.referenceId.hashCode());
      result = result * 31 + (this.origin == null ? 0 : this.origin.hashCode());
      result = result * 31 + (this.category == null ? 0 : this.category.hashCode());
      return result * 31 + (this.fileName == null ? 0 : this.fileName.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AttachmentDTO attachmentDTO)) {
         return false;
      } else if (!Intrinsics.areEqual(this.transactionId, attachmentDTO.transactionId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.referenceId, attachmentDTO.referenceId)) {
         return false;
      } else if (this.origin != attachmentDTO.origin) {
         return false;
      } else {
         return this.category != attachmentDTO.category ? false : Intrinsics.areEqual(this.fileName, attachmentDTO.fileName);
      }
   }

   public AttachmentDTO() {
      this(null, null, null, null, null, 31, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO$Category;",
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
      private static final AttachmentDTO.Category[] $VALUES = $values();

      Category(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final AttachmentDTO.Category[] $values() {
         return new AttachmentDTO.Category[]{diagnosticReport, invoiceDocument, shippingDocument, letter, pictureReference, bugReport, other, unclassified};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentDTO$Origin;",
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
      private static final AttachmentDTO.Origin[] $VALUES = $values();

      Origin(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final AttachmentDTO.Origin[] $values() {
         return new AttachmentDTO.Origin[]{emailAttachment, bdpTool, pcTool, agentUpload, formHandler};
      }
   }
}
