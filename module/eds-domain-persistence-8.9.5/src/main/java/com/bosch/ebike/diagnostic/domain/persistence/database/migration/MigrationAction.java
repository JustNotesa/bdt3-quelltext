package com.bosch.ebike.diagnostic.domain.persistence.database.migration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hibernate.dialect.Dialect;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\r\u000e\u000f\u0010B%\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\u00a2\u0006\u0002\u0010\bR\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u0082\u0001\u0004\u0011\u0012\u0013\u0014\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction;",
         "",
         "newVersion",
         "",
         "changedTables",
         "",
         "Ljava/lang/Class;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
         "(ILjava/util/Set;)V",
         "getChangedTables",
         "()Ljava/util/Set;",
         "getNewVersion",
         "()I",
         "AutoReCreateTable",
         "InteractiveMigration",
         "None",
         "SimpleMigration",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction$AutoReCreateTable;",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction$InteractiveMigration;",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction$None;",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction$SimpleMigration;",
         "eds-domain-persistence"
   }
)
public abstract sealed class MigrationAction
   permits MigrationAction.AutoReCreateTable,
   MigrationAction.InteractiveMigration,
   MigrationAction.None,
   MigrationAction.SimpleMigration {
   private final int newVersion;
   @NotNull
   private final Set<Class<? extends DatabaseObject>> changedTables;

   private MigrationAction(int newVersion, Set<? extends Class<? extends DatabaseObject>> changedTables) {
      this.newVersion = newVersion;
      this.changedTables = (Set)changedTables;
   }

   public final int getNewVersion() {
      return this.newVersion;
   }

   @NotNull
   public final Set<Class<? extends DatabaseObject>> getChangedTables() {
      return this.changedTables;
   }

   public MigrationAction(int newVersion, Set changedTables, DefaultConstructorMarker $constructor_marker) {
      this(newVersion, changedTables);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u00a2\u0006\u0002\u0010\nR\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction$AutoReCreateTable;",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction;",
            "newVersion",
            "",
            "tables",
            "",
            "Ljava/lang/Class;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "tablesToDelete",
            "",
            "(ILjava/util/Set;Ljava/util/Set;)V",
            "getTables",
            "()Ljava/util/Set;",
            "getTablesToDelete",
            "eds-domain-persistence"
      }
   )
   public static final class AutoReCreateTable extends MigrationAction {
      @NotNull
      private final Set<Class<? extends DatabaseObject>> tables;
      @NotNull
      private final Set<String> tablesToDelete;

      public AutoReCreateTable(int newVersion, @NotNull Set<? extends Class<? extends DatabaseObject>> tables, @NotNull Set<String> tablesToDelete) {
         super(newVersion, SetsKt.emptySet(), null);
         Intrinsics.checkNotNullParameter(tables, "tables");
         Intrinsics.checkNotNullParameter(tablesToDelete, "tablesToDelete");
         this.tables = (Set)tables;
         this.tablesToDelete = tablesToDelete;
      }

      public AutoReCreateTable(int newVersion, Set tables, Set tablesToDelete, int mask, DefaultConstructorMarker $constructor_marker) {
         this(newVersion, tables, ((mask & 4) != 0 ? SetsKt.emptySet() : tablesToDelete));
      }

      @NotNull
      public final Set<Class<? extends DatabaseObject>> getTables() {
         return this.tables;
      }

      @NotNull
      public final Set<String> getTablesToDelete() {
         return this.tablesToDelete;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00060\u0005\u0012*\u0010\b\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\t\u00a2\u0006\u0002\u0010\u0010R5\u0010\b\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction$InteractiveMigration;",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction;",
            "newVersion",
            "",
            "changedTables",
            "",
            "Ljava/lang/Class;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "action",
            "Lkotlin/Function3;",
            "Lkotlin/Function1;",
            "",
            "Ljava/sql/PreparedStatement;",
            "Ljava/sql/Statement;",
            "Lorg/hibernate/dialect/Dialect;",
            "",
            "(ILjava/util/Set;Lkotlin/jvm/functions/Function3;)V",
            "getAction",
            "()Lkotlin/jvm/functions/Function3;",
            "eds-domain-persistence"
      }
   )
   public static final class InteractiveMigration extends MigrationAction {
      @NotNull
      private final Function3<Function1<? super String, ? extends PreparedStatement>, Statement, Dialect, Unit> action;

      public InteractiveMigration(
         int newVersion,
         @NotNull Set<? extends Class<? extends DatabaseObject>> changedTables,
         @NotNull Function3<? super Function1<? super String, ? extends PreparedStatement>, ? super Statement, ? super Dialect, Unit> action
      ) {
         super(newVersion, changedTables, null);
         Intrinsics.checkNotNullParameter(changedTables, "changedTables");
         Intrinsics.checkNotNullParameter(action, "action");
         this.action = (Function3)action;
      }

      @NotNull
      public final Function3<Function1<? super String, ? extends PreparedStatement>, Statement, Dialect, Unit> getAction() {
         return this.action;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction$None;",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction;",
            "newVersion",
            "",
            "(I)V",
            "eds-domain-persistence"
      }
   )
   public static final class None extends MigrationAction {
      public None(int newVersion) {
         super(newVersion, SetsKt.emptySet(), null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\n0\t0\b\u00a2\u0006\u0002\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction$SimpleMigration;",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction;",
            "newVersion",
            "",
            "commands",
            "",
            "",
            "changedTables",
            "",
            "Ljava/lang/Class;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "(ILjava/util/List;Ljava/util/Set;)V",
            "getCommands",
            "()Ljava/util/List;",
            "eds-domain-persistence"
      }
   )
   public static final class SimpleMigration extends MigrationAction {
      @NotNull
      private final List<String> commands;

      public SimpleMigration(int newVersion, @NotNull List<String> commands, @NotNull Set<? extends Class<? extends DatabaseObject>> changedTables) {
         super(newVersion, changedTables, null);
         Intrinsics.checkNotNullParameter(commands, "commands");
         Intrinsics.checkNotNullParameter(changedTables, "changedTables");
         this.commands = commands;
      }

      @NotNull
      public final List<String> getCommands() {
         return this.commands;
      }
   }
}
