package com.bosch.ebike.diagnostic.communication.obc.bes2.client.modelPackage;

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
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\u000e\b\u0003\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0006H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetJsonApiRequest;",
         "",
         "components",
         "",
         "Lcom/bosch/ebike/diagnostic/communication/obc/bes2/client/modelPackage/UpdateSetBikeComponent;",
         "application",
         "",
         "(Ljava/util/List;Ljava/lang/String;)V",
         "getApplication",
         "()Ljava/lang/String;",
         "getComponents",
         "()Ljava/util/List;",
         "component1",
         "component2",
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
public final class UpdateSetJsonApiRequest {
   @NotNull
   private final List<UpdateSetBikeComponent> components;
   @Nullable
   private final String application;

   public UpdateSetJsonApiRequest(
      @Json(name = "components") @NotNull List<UpdateSetBikeComponent> components, @Json(name = "application") @Nullable String application
   ) {
      super();
      Intrinsics.checkNotNullParameter(components, "components");
      this.components = components;
      this.application = application;
   }

   public UpdateSetJsonApiRequest(List components, String application, int mask, DefaultConstructorMarker marker) {
      this(components, ((mask & 2) != 0 ? null : application));
   }

   @NotNull
   public final List<UpdateSetBikeComponent> getComponents() {
      return this.components;
   }

   @Nullable
   public final String getApplication() {
      return this.application;
   }

   @NotNull
   public final List<UpdateSetBikeComponent> component1() {
      return this.components;
   }

   @Nullable
   public final String component2() {
      return this.application;
   }

   @NotNull
   public final UpdateSetJsonApiRequest copy(
      @Json(name = "components") @NotNull List<UpdateSetBikeComponent> components, @Json(name = "application") @Nullable String application
   ) {
      Intrinsics.checkNotNullParameter(components, "components");
      return new UpdateSetJsonApiRequest(components, application);
   }

   public static UpdateSetJsonApiRequest copy$default(UpdateSetJsonApiRequest self, List components, String application, int mask, Object marker) {
      if ((mask & 1) != 0) {
         components = self.components;
      }

      if ((mask & 2) != 0) {
         application = self.application;
      }

      return self.copy(components, application);
   }

   @NotNull
   @Override
   public String toString() {
      return "UpdateSetJsonApiRequest(components=" + this.components + ", application=" + this.application + ')';
   }

   @Override
   public int hashCode() {
      int result = this.components.hashCode();
      return result * 31 + (this.application == null ? 0 : this.application.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      }

      if (!(other instanceof UpdateSetJsonApiRequest)) {
         return false;
      }

      UpdateSetJsonApiRequest otherRequest = (UpdateSetJsonApiRequest)other;
      return !Intrinsics.areEqual(this.components, otherRequest.components) ? false : Intrinsics.areEqual(this.application, otherRequest.application);
   }
}
