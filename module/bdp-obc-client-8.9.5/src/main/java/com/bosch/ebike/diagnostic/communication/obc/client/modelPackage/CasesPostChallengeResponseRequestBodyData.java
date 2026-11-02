package com.bosch.ebike.diagnostic.communication.obc.client.modelPackage;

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
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001d\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyData;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyData$Type;",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyDataAttributes;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyData$Type;Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyDataAttributes;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyDataAttributes;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyData$Type;",
         "component1",
         "component2",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "Type",
         "bdp-obc-client"
   }
)
public final class CasesPostChallengeResponseRequestBodyData {
   @Nullable
   private final CasesPostChallengeResponseRequestBodyData.Type type;
   @Nullable
   private final CasesPostChallengeResponseRequestBodyDataAttributes attributes;

   public CasesPostChallengeResponseRequestBodyData(
      @Json(name = "type") @Nullable CasesPostChallengeResponseRequestBodyData.Type type,
      @Json(name = "attributes") @Nullable CasesPostChallengeResponseRequestBodyDataAttributes attributes
   ) {
      this.type = type;
      this.attributes = attributes;
   }

   public CasesPostChallengeResponseRequestBodyData(
      CasesPostChallengeResponseRequestBodyData.Type type,
      CasesPostChallengeResponseRequestBodyDataAttributes attributes,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(
         (CasesPostChallengeResponseRequestBodyData.Type)((mask & 1) != 0 ? null : type),
         (CasesPostChallengeResponseRequestBodyDataAttributes)((mask & 2) != 0 ? null : attributes)
      );
   }

   @Nullable
   public final CasesPostChallengeResponseRequestBodyData.Type getType() {
      return this.type;
   }

   @Nullable
   public final CasesPostChallengeResponseRequestBodyDataAttributes getAttributes() {
      return this.attributes;
   }

   @Nullable
   public final CasesPostChallengeResponseRequestBodyData.Type component1() {
      return this.type;
   }

   @Nullable
   public final CasesPostChallengeResponseRequestBodyDataAttributes component2() {
      return this.attributes;
   }

   @NotNull
   public final CasesPostChallengeResponseRequestBodyData copy(
      @Json(name = "type") @Nullable CasesPostChallengeResponseRequestBodyData.Type type,
      @Json(name = "attributes") @Nullable CasesPostChallengeResponseRequestBodyDataAttributes attributes
   ) {
      return new CasesPostChallengeResponseRequestBodyData(type, attributes);
   }

   public static CasesPostChallengeResponseRequestBodyData copy$default(
      CasesPostChallengeResponseRequestBodyData self,
      CasesPostChallengeResponseRequestBodyData.Type type,
      CasesPostChallengeResponseRequestBodyDataAttributes attributes,
      int mask,
      Object marker
   ) {
      if ((mask & 1) != 0) {
         type = self.type;
      }

      if ((mask & 2) != 0) {
         attributes = self.attributes;
      }

      return self.copy(type, attributes);
   }

   @NotNull
   @Override
   public String toString() {
      return "CasesPostChallengeResponseRequestBodyData(type=" + this.type + ", attributes=" + this.attributes + ")";
   }

   @Override
   public int hashCode() {
      int result = this.type == null ? 0 : this.type.hashCode();
      return result * 31 + (this.attributes == null ? 0 : this.attributes.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CasesPostChallengeResponseRequestBodyData otherCasesPostChallengeResponseRequestBodyData)) {
         return false;
      } else {
         return this.type != otherCasesPostChallengeResponseRequestBodyData.type
            ? false
            : Intrinsics.areEqual(this.attributes, otherCasesPostChallengeResponseRequestBodyData.attributes);
      }
   }

   public CasesPostChallengeResponseRequestBodyData() {
      this(null, null, 3, null);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/CasesPostChallengeResponseRequestBodyData$Type;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "challengeMinusResponseMinusChallenge",
            "bdp-obc-client"
      }
   )
   public enum Type {
      @Json(name = "challenge-response-challenge")
      challengeMinusResponseMinusChallenge("challenge-response-challenge");

      @NotNull
      private final String value;
      private static final CasesPostChallengeResponseRequestBodyData.Type[] $VALUES = $values();

      Type(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final CasesPostChallengeResponseRequestBodyData.Type[] $values() {
         return new CasesPostChallengeResponseRequestBodyData.Type[]{challengeMinusResponseMinusChallenge};
      }
   }
}
