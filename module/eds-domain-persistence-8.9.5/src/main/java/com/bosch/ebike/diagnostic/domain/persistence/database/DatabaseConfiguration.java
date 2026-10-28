package com.bosch.ebike.diagnostic.domain.persistence.database;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0006\b\u0016\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012BG\u0012\u0014\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00040\u0003\u0012\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00040\u0003\u00a2\u0006\u0002\u0010\tR\u001f\u0010\u0002\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00040\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000bR\u001f\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/DatabaseConfiguration;",
         "",
         "dbChildClasses",
         "",
         "Ljava/lang/Class;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildObject;",
         "dbNonChildClasses",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
         "deletionTrackedClasses",
         "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V",
         "getDbChildClasses",
         "()Ljava/util/List;",
         "dbClasses",
         "",
         "getDbClasses",
         "()Ljava/util/Set;",
         "getDbNonChildClasses",
         "getDeletionTrackedClasses",
         "Companion",
         "eds-domain-persistence"
   }
)
public class DatabaseConfiguration {
   @NotNull
   public static final DatabaseConfiguration.Companion Companion = new DatabaseConfiguration.Companion(null);
   @NotNull
   private final List<Class<? extends ChildObject>> dbChildClasses;
   @NotNull
   private final List<Class<? extends DatabaseObject>> dbNonChildClasses;
   @NotNull
   private final List<Class<? extends DatabaseObject>> deletionTrackedClasses;
   @NotNull
   private final Set<Class<? extends DatabaseObject>> dbClasses;
   @NotNull
   public static final String BINDING_KEY = "DatabaseConfiguration_Main";

   public DatabaseConfiguration(
      @NotNull List<? extends Class<? extends ChildObject>> dbChildClasses,
      @NotNull List<? extends Class<? extends DatabaseObject>> dbNonChildClasses,
      @NotNull List<? extends Class<? extends DatabaseObject>> deletionTrackedClasses
   ) {
      super();
      Intrinsics.checkNotNullParameter(dbChildClasses, "dbChildClasses");
      Intrinsics.checkNotNullParameter(dbNonChildClasses, "dbNonChildClasses");
      Intrinsics.checkNotNullParameter(deletionTrackedClasses, "deletionTrackedClasses");
      this.dbChildClasses = (List)dbChildClasses;
      this.dbNonChildClasses = (List)dbNonChildClasses;
      this.deletionTrackedClasses = (List)deletionTrackedClasses;
      this.dbClasses = CollectionsKt.toSet(CollectionsKt.plus(this.dbChildClasses, this.dbNonChildClasses));
   }

   @NotNull
   public final List<Class<? extends ChildObject>> getDbChildClasses() {
      return this.dbChildClasses;
   }

   @NotNull
   public final List<Class<? extends DatabaseObject>> getDbNonChildClasses() {
      return this.dbNonChildClasses;
   }

   @NotNull
   public final List<Class<? extends DatabaseObject>> getDeletionTrackedClasses() {
      return this.deletionTrackedClasses;
   }

   @NotNull
   public final Set<Class<? extends DatabaseObject>> getDbClasses() {
      return this.dbClasses;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005",
      d2 = {"Lcom/bosch/ebike/diagnostic/domain/persistence/database/DatabaseConfiguration$Companion;", "", "()V", "BINDING_KEY", "", "eds-domain-persistence"}
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
