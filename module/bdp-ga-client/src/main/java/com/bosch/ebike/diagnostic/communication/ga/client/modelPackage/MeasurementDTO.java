package com.bosch.ebike.diagnostic.communication.ga.client.modelPackage;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00c6\u0003JP\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0003\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/modelPackage/MeasurementDTO;",
         "",
         "clientId",
         "",
         "userId",
         "timestampMicros",
         "nonPersonalizedAds",
         "",
         "events",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/ga/client/modelPackage/MeasurementDTOEvents;",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V",
         "getClientId",
         "()Ljava/lang/String;",
         "getEvents",
         "()Ljava/util/List;",
         "getNonPersonalizedAds",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getTimestampMicros",
         "getUserId",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/bosch/ebike/diagnostic/communication/ga/client/modelPackage/MeasurementDTO;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "bdp-ga-client"
   }
)
public final class MeasurementDTO {
   @Nullable
   private final String clientId;
   @Nullable
   private final String userId;
   @Nullable
   private final String timestampMicros;
   @Nullable
   private final Boolean nonPersonalizedAds;
   @Nullable
   private final List<MeasurementDTOEvents> events;

   public MeasurementDTO(
      @Json(name = "client_id") @Nullable String clientId,
      @Json(name = "user_id") @Nullable String userId,
      @Json(name = "timestamp_micros") @Nullable String timestampMicros,
      @Json(name = "non_personalized_ads") @Nullable Boolean nonPersonalizedAds,
      @Json(name = "events") @Nullable List<MeasurementDTOEvents> events
   ) {
      this.clientId = clientId;
      this.userId = userId;
      this.timestampMicros = timestampMicros;
      this.nonPersonalizedAds = nonPersonalizedAds;
      this.events = events;
   }

   public MeasurementDTO(String clientId, String userId, String timestampMicros, Boolean nonPersonalizedAds, List events, int mask, DefaultConstructorMarker marker) {
      this(((mask & 1) != 0 ? null : clientId), ((mask & 2) != 0 ? null : userId), ((mask & 4) != 0 ? null : timestampMicros), ((mask & 8) != 0 ? null : nonPersonalizedAds), ((mask & 16) != 0 ? null : events));
   }

   @Nullable
   public final String getClientId() {
      return this.clientId;
   }

   @Nullable
   public final String getUserId() {
      return this.userId;
   }

   @Nullable
   public final String getTimestampMicros() {
      return this.timestampMicros;
   }

   @Nullable
   public final Boolean getNonPersonalizedAds() {
      return this.nonPersonalizedAds;
   }

   @Nullable
   public final List<MeasurementDTOEvents> getEvents() {
      return this.events;
   }

   @Nullable
   public final String component1() {
      return this.clientId;
   }

   @Nullable
   public final String component2() {
      return this.userId;
   }

   @Nullable
   public final String component3() {
      return this.timestampMicros;
   }

   @Nullable
   public final Boolean component4() {
      return this.nonPersonalizedAds;
   }

   @Nullable
   public final List<MeasurementDTOEvents> component5() {
      return this.events;
   }

   @NotNull
   public final MeasurementDTO copy(
      @Json(name = "client_id") @Nullable String clientId,
      @Json(name = "user_id") @Nullable String userId,
      @Json(name = "timestamp_micros") @Nullable String timestampMicros,
      @Json(name = "non_personalized_ads") @Nullable Boolean nonPersonalizedAds,
      @Json(name = "events") @Nullable List<MeasurementDTOEvents> events
   ) {
      return new MeasurementDTO(clientId, userId, timestampMicros, nonPersonalizedAds, events);
   }

   public static MeasurementDTO copy$default(MeasurementDTO this$0, String clientId, String userId, String timestampMicros, Boolean nonPersonalizedAds, List events, int mask, Object marker) {
      if ((mask & 1) != 0) {
         clientId = this$0.clientId;
      }

      if ((mask & 2) != 0) {
         userId = this$0.userId;
      }

      if ((mask & 4) != 0) {
         timestampMicros = this$0.timestampMicros;
      }

      if ((mask & 8) != 0) {
         nonPersonalizedAds = this$0.nonPersonalizedAds;
      }

      if ((mask & 16) != 0) {
         events = this$0.events;
      }

      return this$0.copy(clientId, userId, timestampMicros, nonPersonalizedAds, events);
   }

   @NotNull
   @Override
   public String toString() {
      return "MeasurementDTO(clientId="
         + this.clientId
         + ", userId="
         + this.userId
         + ", timestampMicros="
         + this.timestampMicros
         + ", nonPersonalizedAds="
         + this.nonPersonalizedAds
         + ", events="
         + this.events
         + ')';
   }

   @Override
   public int hashCode() {
      int result = this.clientId == null ? 0 : this.clientId.hashCode();
      result = result * 31 + (this.userId == null ? 0 : this.userId.hashCode());
      result = result * 31 + (this.timestampMicros == null ? 0 : this.timestampMicros.hashCode());
      result = result * 31 + (this.nonPersonalizedAds == null ? 0 : this.nonPersonalizedAds.hashCode());
      return result * 31 + (this.events == null ? 0 : this.events.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof MeasurementDTO)) {
         return false;
      } else {
         MeasurementDTO otherMeasurement = (MeasurementDTO)other;
         if (!Intrinsics.areEqual(this.clientId, otherMeasurement.clientId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.userId, otherMeasurement.userId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.timestampMicros, otherMeasurement.timestampMicros)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.nonPersonalizedAds, otherMeasurement.nonPersonalizedAds) ? false : Intrinsics.areEqual(this.events, otherMeasurement.events);
         }
      }
   }

   public MeasurementDTO() {
      this(null, null, null, null, null, 31, null);
   }
}
