package com.bosch.ebike.diagnostic.bdp.domain.service.assistmode;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.Identifiable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/assistmode/AssistMode;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/Identifiable;",
         "id",
         "",
         "name",
         "description",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getDescription",
         "()Ljava/lang/String;",
         "getId",
         "getName",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "",
         "hashCode",
         "",
         "toString",
         "bdp-domain"
   }
)
public final class AssistMode implements Identifiable {
   @NotNull
   private final String id;
   @NotNull
   private final String name;
   @NotNull
   private final String description;

   public AssistMode(@NotNull String id, @NotNull String name, @NotNull String description) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(description, "description");
      this.id = id;
      this.name = name;
      this.description = description;
   }

   @NotNull
   @Override
   public String getId() {
      return this.id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getDescription() {
      return this.description;
   }

   @NotNull
   public final String component1() {
      return this.getId();
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.description;
   }

   @NotNull
   public final AssistMode copy(@NotNull String id, @NotNull String name, @NotNull String description) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(description, "description");
      return new AssistMode(id, name, description);
   }

   public static AssistMode copy$default(AssistMode this$0, String id, String name, String description, int mask, Object marker) {
      if ((mask & 1) != 0) {
         id = this$0.getId();
      }

      if ((mask & 2) != 0) {
         name = this$0.name;
      }

      if ((mask & 4) != 0) {
         description = this$0.description;
      }

      return this$0.copy(id, name, description);
   }

   @NotNull
   @Override
   public String toString() {
      return "AssistMode(id=" + this.getId() + ", name=" + this.name + ", description=" + this.description + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getId().hashCode();
      result = result * 31 + this.name.hashCode();
      return result * 31 + this.description.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AssistMode otherAssistMode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getId(), otherAssistMode.getId())) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.name, otherAssistMode.name) ? false : Intrinsics.areEqual(this.description, otherAssistMode.description);
      }
   }
}
