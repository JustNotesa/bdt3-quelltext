package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBodyData;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordType;",
         "attributes",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBodyDataAttributes;",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordType;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBodyDataAttributes;)V",
         "getAttributes",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordCreateBodyDataAttributes;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/ServiceRecordType;",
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
         "bdp-obc-digital-service-book-client"
   }
)
public final class ServiceRecordCreateBodyData {
   @NotNull
   private final ServiceRecordType type;
   @NotNull
   private final ServiceRecordCreateBodyDataAttributes attributes;

   public ServiceRecordCreateBodyData(
      @Json(name = "type") @NotNull ServiceRecordType type, @Json(name = "attributes") @NotNull ServiceRecordCreateBodyDataAttributes attributes
   ) {
      super();
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      this.type = type;
      this.attributes = attributes;
   }

   @NotNull
   public final ServiceRecordType getType() {
      return this.type;
   }

   @NotNull
   public final ServiceRecordCreateBodyDataAttributes getAttributes() {
      return this.attributes;
   }

   @NotNull
   public final ServiceRecordType component1() {
      return this.type;
   }

   @NotNull
   public final ServiceRecordCreateBodyDataAttributes component2() {
      return this.attributes;
   }

   @NotNull
   public final ServiceRecordCreateBodyData copy(
      @Json(name = "type") @NotNull ServiceRecordType type, @Json(name = "attributes") @NotNull ServiceRecordCreateBodyDataAttributes attributes
   ) {
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(attributes, "attributes");
      return new ServiceRecordCreateBodyData(type, attributes);
   }

   public static ServiceRecordCreateBodyData copy$default(
      ServiceRecordCreateBodyData var0, ServiceRecordType var1, ServiceRecordCreateBodyDataAttributes var2, int var3, Object var4
   ) {
      if ((var3 & 1) != 0) {
         var1 = var0.type;
      }

      if ((var3 & 2) != 0) {
         var2 = var0.attributes;
      }

      return var0.copy(var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      return "ServiceRecordCreateBodyData(type=" + this.type + ", attributes=" + this.attributes + ")";
   }

   @Override
   public int hashCode() {
      int result = this.type.hashCode();
      return result * 31 + this.attributes.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof ServiceRecordCreateBodyData var2)) {
         return false;
      } else {
         return this.type != var2.type ? false : Intrinsics.areEqual(this.attributes, var2.attributes);
      }
   }
}
