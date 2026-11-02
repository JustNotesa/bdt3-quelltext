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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bH\u00c6\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentResponse;",
         "",
         "success",
         "",
         "attachmentId",
         "Ljava/util/UUID;",
         "referenceId",
         "response",
         "Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment;",
         "(Ljava/lang/Boolean;Ljava/util/UUID;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment;)V",
         "getAttachmentId",
         "()Ljava/util/UUID;",
         "getReferenceId",
         "getResponse",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment;",
         "getSuccess",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "(Ljava/lang/Boolean;Ljava/util/UUID;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/Attachment;)Lcom/bosch/ebike/diagnostic/communication/servicecase/client/modelPackage/AttachmentResponse;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-service-case-client"
   }
)
public final class AttachmentResponse {
   @Nullable
   private final Boolean success;
   @Nullable
   private final UUID attachmentId;
   @Nullable
   private final UUID referenceId;
   @Nullable
   private final Attachment response;

   public AttachmentResponse(
      @Json(name = "success") @Nullable Boolean success,
      @Json(name = "attachmentId") @Nullable UUID attachmentId,
      @Json(name = "referenceId") @Nullable UUID referenceId,
      @Json(name = "response") @Nullable Attachment response
   ) {
      this.success = success;
      this.attachmentId = attachmentId;
      this.referenceId = referenceId;
      this.response = response;
   }

   public AttachmentResponse(Boolean success, UUID attachmentId, UUID referenceId, Attachment response, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : success), ((mask & 2) != 0 ? null : attachmentId), ((mask & 4) != 0 ? null : referenceId), ((mask & 8) != 0 ? null : response));
   }

   @Nullable
   public final Boolean getSuccess() {
      return this.success;
   }

   @Nullable
   public final UUID getAttachmentId() {
      return this.attachmentId;
   }

   @Nullable
   public final UUID getReferenceId() {
      return this.referenceId;
   }

   @Nullable
   public final Attachment getResponse() {
      return this.response;
   }

   @Nullable
   public final Boolean component1() {
      return this.success;
   }

   @Nullable
   public final UUID component2() {
      return this.attachmentId;
   }

   @Nullable
   public final UUID component3() {
      return this.referenceId;
   }

   @Nullable
   public final Attachment component4() {
      return this.response;
   }

   @NotNull
   public final AttachmentResponse copy(
      @Json(name = "success") @Nullable Boolean success,
      @Json(name = "attachmentId") @Nullable UUID attachmentId,
      @Json(name = "referenceId") @Nullable UUID referenceId,
      @Json(name = "response") @Nullable Attachment response
   ) {
      return new AttachmentResponse(success, attachmentId, referenceId, response);
   }

   public static AttachmentResponse copy$default(AttachmentResponse attachmentResponse, Boolean success, UUID attachmentId, UUID referenceId, Attachment response, int mask, Object marker) {
      if ((mask & 1) != 0) {
         success = attachmentResponse.success;
      }

      if ((mask & 2) != 0) {
         attachmentId = attachmentResponse.attachmentId;
      }

      if ((mask & 4) != 0) {
         referenceId = attachmentResponse.referenceId;
      }

      if ((mask & 8) != 0) {
         response = attachmentResponse.response;
      }

      return attachmentResponse.copy(success, attachmentId, referenceId, response);
   }

   @NotNull
   @Override
   public String toString() {
      return "AttachmentResponse(success="
         + this.success
         + ", attachmentId="
         + this.attachmentId
         + ", referenceId="
         + this.referenceId
         + ", response="
         + this.response
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.success == null ? 0 : this.success.hashCode();
      result = result * 31 + (this.attachmentId == null ? 0 : this.attachmentId.hashCode());
      result = result * 31 + (this.referenceId == null ? 0 : this.referenceId.hashCode());
      return result * 31 + (this.response == null ? 0 : this.response.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AttachmentResponse attachmentResponse)) {
         return false;
      } else if (!Intrinsics.areEqual(this.success, attachmentResponse.success)) {
         return false;
      } else if (!Intrinsics.areEqual(this.attachmentId, attachmentResponse.attachmentId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.referenceId, attachmentResponse.referenceId) ? false : Intrinsics.areEqual(this.response, attachmentResponse.response);
      }
   }

   public AttachmentResponse() {
      this(null, null, null, null, 15, null);
   }
}
