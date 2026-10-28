package com.bosch.ebike.diagnostic.domain.persistence.database.migration;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u00a8\u0006\u0005",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode;",
         "",
         "AllOk",
         "BdpUpgradeNeeded",
         "MigrationNeeded",
         "eds-domain-persistence"
   }
)
public interface MigrationMode {
   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode$AllOk;",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode;",
            "mode",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/ConnectionMode;",
            "(Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/ConnectionMode;)V",
            "getMode",
            "()Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/ConnectionMode;",
            "setMode",
            "eds-domain-persistence"
      }
   )
   final class AllOk implements MigrationMode {
      @NotNull
      private ConnectionMode mode;

      public AllOk(@NotNull ConnectionMode mode) {
         super();
         Intrinsics.checkNotNullParameter(mode, "mode");
         this.mode = mode;
      }

      @NotNull
      public final ConnectionMode getMode() {
         return this.mode;
      }

      public final void setMode(@NotNull ConnectionMode $set$$$) {
         Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
         this.mode = $set$$$;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode$BdpUpgradeNeeded;",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode;",
            "()V",
            "eds-domain-persistence"
      }
   )
   final class BdpUpgradeNeeded implements MigrationMode {
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode$MigrationNeeded;",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode;",
            "()V",
            "eds-domain-persistence"
      }
   )
   final class MigrationNeeded implements MigrationMode {
   }
}
