package com.bosch.ebike.diagnostic.domain.persistence.database.migration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.google.common.collect.Sets;
import com.google.common.collect.Sets.SetView;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0006\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005J\u000e\u0010\r\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0000R\u001c\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationInformation;",
         "",
         "version",
         "",
         "migratedClasses",
         "",
         "Ljava/lang/Class;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
         "(ILjava/util/Set;)V",
         "",
         "getVersion",
         "()I",
         "getMigratedClasses",
         "merge",
         "other",
         "eds-domain-persistence"
   }
)
public final class MigrationInformation {
   private final int version;
   @NotNull
   private final Set<Class<? extends DatabaseObject>> migratedClasses;

   public MigrationInformation(int version, @NotNull Set<? extends Class<? extends DatabaseObject>> migratedClasses) {
      super();
      Intrinsics.checkNotNullParameter(migratedClasses, "migratedClasses");
      this.version = version;
      this.migratedClasses = new HashSet<>();
      this.migratedClasses.addAll(migratedClasses);
   }

   public final int getVersion() {
      return this.version;
   }

   @NotNull
   public final MigrationInformation merge(@NotNull MigrationInformation other) {
      Intrinsics.checkNotNullParameter(other, "other");
      int mergedVersion = Math.max(this.version, other.version);
      SetView mergedClasses = Sets.union(this.migratedClasses, other.migratedClasses);
      Intrinsics.checkNotNullExpressionValue(mergedClasses, "union(migratedClasses, other.migratedClasses)");
      return new MigrationInformation(mergedVersion, mergedClasses);
   }

   @NotNull
   public final Set<Class<? extends DatabaseObject>> getMigratedClasses() {
      return this.migratedClasses;
   }
}
