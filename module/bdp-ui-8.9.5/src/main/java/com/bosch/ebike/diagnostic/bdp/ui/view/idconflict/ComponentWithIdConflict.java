package com.bosch.ebike.diagnostic.bdp.ui.view.idconflict;

import java.util.UUID;
import javafx.scene.image.Image;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/idconflict/ComponentWithIdConflict;",
         "",
         "componentImage",
         "Ljavafx/scene/image/Image;",
         "componentName",
         "",
         "oldBikeId",
         "Ljava/util/UUID;",
         "newBikeId",
         "(Ljavafx/scene/image/Image;Ljava/lang/String;Ljava/util/UUID;Ljava/util/UUID;)V",
         "getComponentImage",
         "()Ljavafx/scene/image/Image;",
         "getComponentName",
         "()Ljava/lang/String;",
         "getNewBikeId",
         "()Ljava/util/UUID;",
         "getOldBikeId",
         "bdp-ui"
   }
)
public final class ComponentWithIdConflict {
   @Nullable
   private final Image componentImage;
   @Nullable
   private final String componentName;
   @Nullable
   private final UUID oldBikeId;
   @Nullable
   private final UUID newBikeId;

   public ComponentWithIdConflict(@Nullable Image componentImage, @Nullable String componentName, @Nullable UUID oldBikeId, @Nullable UUID newBikeId) {
      this.componentImage = componentImage;
      this.componentName = componentName;
      this.oldBikeId = oldBikeId;
      this.newBikeId = newBikeId;
   }

   @Nullable
   public final Image getComponentImage() {
      return this.componentImage;
   }

   @Nullable
   public final String getComponentName() {
      return this.componentName;
   }

   @Nullable
   public final UUID getOldBikeId() {
      return this.oldBikeId;
   }

   @Nullable
   public final UUID getNewBikeId() {
      return this.newBikeId;
   }
}
