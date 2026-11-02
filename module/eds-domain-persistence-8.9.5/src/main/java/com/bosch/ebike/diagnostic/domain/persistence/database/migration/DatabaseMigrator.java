package com.bosch.ebike.diagnostic.domain.persistence.database.migration;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.DbConf;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Forbidden;
import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseFlavour;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.persistence.database.connector.DatabaseConnector;
import com.bosch.ebike.diagnostic.domain.persistence.database.connector.HibernateConnector;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.lang.reflect.InvocationTargetException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hibernate.dialect.Dialect;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 %2\u00020\u0001:\u0002%&B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0014\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002\u00a2\u0006\u0002\u0010\u001fJ\u0006\u0010 \u001a\u00020!J\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\u001cH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/DatabaseMigrator;",
         "",
         "connectorFactory",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/connector/HibernateConnector$Factory;",
         "dbConf",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
         "creds",
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "(Lcom/bosch/ebike/diagnostic/domain/persistence/database/connector/HibernateConnector$Factory;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;)V",
         "getConnectorFactory",
         "()Lcom/bosch/ebike/diagnostic/domain/persistence/database/connector/HibernateConnector$Factory;",
         "getCreds",
         "()Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "getDbConf",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
         "checkSchemaVersion",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode;",
         "createSchemaVersionTableIfNotExists",
         "",
         "doConnectionTest",
         "",
         "doMigrate",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationInformation;",
         "getConnection",
         "Ljava/sql/Connection;",
         "getCurrentSchemaVersion",
         "",
         "stmt",
         "Ljava/sql/Statement;",
         "(Ljava/sql/Statement;)Ljava/lang/Integer;",
         "getDialect",
         "Lorg/hibernate/dialect/Dialect;",
         "migrate",
         "updateSchemaVersion",
         "toVersion",
         "Companion",
         "Factory",
         "eds-domain-persistence"
   }
)
public final class DatabaseMigrator {
   @NotNull
   public static final DatabaseMigrator.Companion Companion = new DatabaseMigrator.Companion(null);
   @NotNull
   private final HibernateConnector.Factory connectorFactory;
   @NotNull
   private final DbConf dbConf;
   @Nullable
   private final Credentials creds;
   private static final Logger LOGGER = LoggerFactory.getLogger(DatabaseMigrator.class);
   @NotNull
   private static final String SCHEMA_VERSIONS = "SCHEMA_VERSIONS";
   private static final int CURRENT_VERSION_IDX = 0;

   @Inject
   public DatabaseMigrator(
      @NotNull HibernateConnector.Factory connectorFactory, @Assisted @NotNull DbConf dbConf, @Assisted @javax.annotation.Nullable @Nullable Credentials creds
   ) {
      super();
      Intrinsics.checkNotNullParameter(connectorFactory, "connectorFactory");
      Intrinsics.checkNotNullParameter(dbConf, "dbConf");
      this.connectorFactory = connectorFactory;
      this.dbConf = dbConf;
      this.creds = creds;
   }

   @NotNull
   public final HibernateConnector.Factory getConnectorFactory() {
      return this.connectorFactory;
   }

   @NotNull
   public final DbConf getDbConf() {
      return this.dbConf;
   }

   @Nullable
   public final Credentials getCreds() {
      return this.creds;
   }

   public final boolean doConnectionTest() {
      try {
         var e = this.getConnection();
         Throwable connectionThrowable = null;

         try {
            Connection it = (Connection)e;
            return true;
         } catch (Throwable caughtThrowable) {
            connectionThrowable = caughtThrowable;
            throw caughtThrowable;
         } finally {
            AutoCloseableKt.closeFinally(e, connectionThrowable);
         }
      } catch (Exception e) {
         LOGGER.error(e.getMessage(), e);
         return false;
      }
   }

   @NotNull
   public final MigrationMode checkSchemaVersion() throws Exception {
      LOGGER.trace("Check schema version");
      var connection = this.getConnection();
      Throwable connectionThrowable = null;

      try {
         Connection session = (Connection)connection;
         session.setAutoCommit(false);

         try {
            var statement = session.createStatement();
            Throwable e = null;

            try {
               Statement stmt = (Statement)statement;
               stmt.execute(this.createSchemaVersionTableIfNotExists());
               Intrinsics.checkNotNullExpressionValue(stmt, "stmt");
               Integer version = this.getCurrentSchemaVersion(stmt);
               session.commit();
               return Companion.getMigrationModeForVersion(version);
            } catch (Throwable statementThrowable) {
               e = statementThrowable;
               throw statementThrowable;
            } finally {
               AutoCloseableKt.closeFinally(statement, e);
            }
         } catch (Exception e) {
            session.rollback();
            throw e;
         }
      } catch (Throwable caughtThrowable) {
         connectionThrowable = caughtThrowable;
         throw caughtThrowable;
      } finally {
         AutoCloseableKt.closeFinally(connection, connectionThrowable);
      }
   }

   @NotNull
   public final Either<ErrorResult, MigrationInformation> migrate() {
      LOGGER.trace("Start DB migration");

      Either result;
      try {
         result = this.doMigrate();
      } catch (Exception e) {
         LOGGER.error("Error during migration!", e);
         Either leftResult = Either.left(new ExceptionThrown(e));
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n      LOGGER.error(\"Er\u2026ExceptionThrown(e))\n    }");
         result = leftResult;
      }

      return result;
   }

   // Kotlin deklariert hier keine Ausnahmen: die geprüften Ausnahmen der Aufrufe laufen unverändert
   // in migrate() weiter, das sie als Exception fängt.
   private final Either<ErrorResult, MigrationInformation> doMigrate() throws Exception {
      var connection = this.getConnection();
      Throwable connectionThrowable = null;

      try {
         Connection session = (Connection)connection;
         session.setAutoCommit(false);
         var migrationInformation = session.createStatement();
         Throwable dialect = null;

         Integer startingVersionValue;
         try {
            Statement stmt = (Statement)migrationInformation;
            stmt.execute(this.createSchemaVersionTableIfNotExists());
            Intrinsics.checkNotNullExpressionValue(stmt, "stmt");
            startingVersionValue = this.getCurrentSchemaVersion(stmt);
         } catch (Throwable caughtThrowable) {
            dialect = caughtThrowable;
            throw caughtThrowable;
         } finally {
            AutoCloseableKt.closeFinally(migrationInformation, dialect);
         }

         Integer startingVersion = startingVersionValue;
         if (startingVersion != null && startingVersion >= 0 && startingVersion <= 30) {
            Object migrationInformationx = null;
            migrationInformationx = new MigrationInformation(startingVersion, SetsKt.emptySet());
            Dialect dialectx = this.getDialect();

            boolean done;
            do {
               var statement = session.createStatement();
               Throwable statementThrowable = null;

               boolean doneValue;
               try {
                  Statement stmt = (Statement)statement;
                  Intrinsics.checkNotNullExpressionValue(stmt, "stmt");
                  Integer currentVersionValue = this.getCurrentSchemaVersion(stmt);
                  Intrinsics.checkNotNull(currentVersionValue);
                  int version = currentVersionValue;
                  MigrationAction action = MigrationScripts.INSTANCE.getForVersion(startingVersion, version, this.dbConf.getDialect());
                  MigrationAction actionValue = action;
                  if (actionValue instanceof MigrationAction.AutoReCreateTable) {
                     Iterable $this$forEach$iv = ((MigrationAction.AutoReCreateTable)action).getTablesToDelete();

                     for (Object element$iv : $this$forEach$iv) {
                        String tableName = (String)element$iv;
                        stmt.execute(dialectx.getDropTableString(tableName));
                     }

                     session.commit();
                     HibernateConnector connector = this.connectorFactory.get(this.dbConf, this.creds, ((MigrationAction.AutoReCreateTable)action).getTables());
                     String modeNameValue = ConnectionMode.CREATE.getModeName();
                     Intrinsics.checkNotNullExpressionValue(modeNameValue, "CREATE.modeName");
                     connector.connectToDatabase(modeNameValue);
                     connector.shutdown();
                  } else if (actionValue instanceof MigrationAction.InteractiveMigration) {
                     ((MigrationAction.InteractiveMigration)action).getAction().invoke(new DatabaseMigrator.doMigrate$1$done$1$2(session), stmt, dialectx);
                  } else if (actionValue instanceof MigrationAction.SimpleMigration) {
                     Iterable $this$forEach$iv = ((MigrationAction.SimpleMigration)action).getCommands();

                     for (Object element$iv : $this$forEach$iv) {
                        String it = (String)element$iv;
                        stmt.execute(it);
                     }
                  } else if (actionValue instanceof MigrationAction.None) {
                  }

                  migrationInformationx = ((MigrationInformation)migrationInformationx).merge(
                     new MigrationInformation(action.getNewVersion(), action.getChangedTables())
                  );
                  stmt.execute(this.updateSchemaVersion(((MigrationInformation)migrationInformationx).getVersion()));
                  doneValue = 30 == ((MigrationInformation)migrationInformationx).getVersion();
               } catch (Throwable caughtThrowable) {
                  statementThrowable = caughtThrowable;
                  throw caughtThrowable;
               } finally {
                  AutoCloseableKt.closeFinally(statement, statementThrowable);
               }

               done = doneValue;
            } while (!done);

            session.commit();
            Either rightResult = Either.right(migrationInformationx);
            Intrinsics.checkNotNullExpressionValue(rightResult, "right(migrationInformation)");
            return rightResult;
         } else {
            String msg = "trying to migrate on an empty DB!";
            LOGGER.error(msg);
            Either leftResult = Either.left(new Forbidden(msg));
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(Forbidden(msg))");
            return leftResult;
         }
      } catch (Throwable caughtThrowable) {
         connectionThrowable = caughtThrowable;
         throw caughtThrowable;
      } finally {
         AutoCloseableKt.closeFinally(connection, connectionThrowable);
      }
   }

   // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Funktionsreferenz Connection::prepareStatement (fehlte im Decompilat)
   static final class doMigrate$1$done$1$2 extends kotlin.jvm.internal.FunctionReferenceImpl implements Function1 {
      doMigrate$1$done$1$2(Object p0) {
         super(1, p0, Connection.class, "prepareStatement", "prepareStatement(Ljava/lang/String;)Ljava/sql/PreparedStatement;", 0);
      }

      public final PreparedStatement invoke(String p1) {
         try {
            return ((Connection)this.receiver).prepareStatement(p1);
         } catch (SQLException $e) {
            // Kotlin kennt keine geprüften Ausnahmen: SQLException unverändert weiterwerfen
            throw DatabaseMigrator.<RuntimeException>$sneakyThrow($e);
         }
      }

      // Brückenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p1) {
         return this.invoke((String)p1);
      }
   }

   @NotNull
   public final String createSchemaVersionTableIfNotExists() throws Exception {
      Dialect dialect = this.getDialect();
      String intType = MigrationScripts.INSTANCE.getDdlTypeRegistry$eds_domain_persistence(dialect).getTypeName(4, dialect);
      if (this.dbConf.getDialect().getParent() == DatabaseFlavour.MICROSOFT_SQL) {
         return "IF NOT EXISTS (SELECT [name] FROM sys.tables WHERE [name] = 'SCHEMA_VERSIONS') CREATE TABLE SCHEMA_VERSIONS(id "
            + intType
            + " NOT NULL, version "
            + intType
            + " NOT NULL, PRIMARY KEY (id))";
      } else {
         return this.dbConf.getDialect().getParent() == DatabaseFlavour.ORACLE_SQL
            ? "DECLARE v_emp int:=0; BEGIN   SELECT count(*) into v_emp FROM user_tables where table_name = 'SCHEMA_VERSIONS';   if v_emp<=0 then      EXECUTE IMMEDIATE 'CREATE TABLE SCHEMA_VERSIONS(       id "
               + intType
               + " NOT NULL,        version "
               + intType
               + " NOT NULL,        PRIMARY KEY (id)     )';  end if; END;"
            : "CREATE TABLE IF NOT EXISTS SCHEMA_VERSIONS(id " + intType + " NOT NULL, version " + intType + " NOT NULL, PRIMARY KEY (id))";
      }
   }

   private final Integer getCurrentSchemaVersion(Statement stmt) throws SQLException {
      var resultSet = stmt.executeQuery("SELECT version FROM SCHEMA_VERSIONS WHERE id=0");
      Throwable resultSetThrowable = null;

      try {
         ResultSet objects = (ResultSet)resultSet;
         if (!objects.next()) {
            stmt.executeUpdate("INSERT INTO SCHEMA_VERSIONS VALUES(0, 30)");
            return null;
         } else {
            int version = objects.getInt("version");
            LOGGER.debug("Current version is: '{}'", version);
            return version;
         }
      } catch (Throwable caughtThrowable) {
         resultSetThrowable = caughtThrowable;
         throw caughtThrowable;
      } finally {
         AutoCloseableKt.closeFinally(resultSet, resultSetThrowable);
      }
   }

   @NotNull
   public final Dialect getDialect() throws InstantiationException, IllegalAccessException, InvocationTargetException, NoSuchMethodException, ClassNotFoundException {
      Dialect dialectValue = this.dbConf.getDialect().getDialect();
      Intrinsics.checkNotNullExpressionValue(dialectValue, "dbConf.dialect.dialect");
      return dialectValue;
   }

   private final Connection getConnection() throws SQLException {
      return DatabaseConnector.INSTANCE.getConnection(this.dbConf, this.creds);
   }

   private final String updateSchemaVersion(int toVersion) {
      return "UPDATE SCHEMA_VERSIONS SET version=" + toVersion + " WHERE id=0";
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0015\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/DatabaseMigrator$Companion;",
            "",
            "()V",
            "CURRENT_VERSION_IDX",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "SCHEMA_VERSIONS",
            "",
            "getMigrationModeForVersion",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode;",
            "version",
            "(Ljava/lang/Integer;)Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationMode;",
            "eds-domain-persistence"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final MigrationMode getMigrationModeForVersion(@Nullable Integer version) {
         MigrationMode migrationMode;
         if (version == null) {
            migrationMode = new MigrationMode.AllOk(ConnectionMode.CREATE);
         } else {
            byte currentVersion = 30;
            migrationMode = version == currentVersion
               ? new MigrationMode.AllOk(ConnectionMode.VALIDATE)
               : (version < 30 ? new MigrationMode.MigrationNeeded() : new MigrationMode.BdpUpgradeNeeded());
         }

         return migrationMode;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/DatabaseMigrator$Factory;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/DatabaseMigrator;",
            "dbConf",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
            "creds",
            "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
            "eds-domain-persistence"
      }
   )
   public interface Factory {
      @NotNull
      DatabaseMigrator get(@NotNull DbConf dbConf, @javax.annotation.Nullable @Nullable Credentials creds);
   }
}
