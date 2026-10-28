package com.bosch.ebike.diagnostic.common.common.datamodel.db;

import java.util.function.Supplier;
import org.hibernate.dialect.DatabaseVersion;
import org.hibernate.dialect.Dialect;
import org.hibernate.dialect.H2Dialect;
import org.hibernate.dialect.MariaDBDialect;
import org.hibernate.dialect.OracleDialect;
import org.hibernate.dialect.PostgreSQLDialect;
import org.hibernate.dialect.SQLServerDialect;
import org.hibernate.dialect.SybaseASEDialect;

public enum DatabaseDialect {
   H2_DIALECT(DatabaseFlavour.H2, H2Dialect::new),
   MARIA_DB_103_DIALECT(DatabaseFlavour.MARIA_DB, () -> new MariaDBDialect(DatabaseVersion.make(10, 3))),
   POSTGRE_SQL_10_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(10))),
   POSTGRE_SQL_81_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(8, 1))),
   POSTGRE_SQL_82_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(8, 2))),
   POSTGRE_SQL_91_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(9, 1))),
   POSTGRE_SQL_92_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(9, 2))),
   POSTGRE_SQL_93_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(9, 3))),
   POSTGRE_SQL_94_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(9, 4))),
   POSTGRE_SQL_95_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(9, 5))),
   POSTGRE_SQL_9_DIALECT(DatabaseFlavour.POSTGRE_SQL, () -> new PostgreSQLDialect(DatabaseVersion.make(9))),
   SQL_SERVER_2012_DIALECT(DatabaseFlavour.MICROSOFT_SQL, () -> new SQLServerDialect(DatabaseVersion.make(11))),
   SAP_SQL_ANYWHERE_17_DIALECT(DatabaseFlavour.SAP_SQL_ANYWHERE, SybaseASEDialect::new),
   ORACLE_SQL_9_2_DIALECT(DatabaseFlavour.ORACLE_SQL, () -> new OracleDialect(DatabaseVersion.make(9)));

   private final DatabaseFlavour parent;
   private final Supplier<Dialect> dialectSupplier;

   DatabaseDialect(DatabaseFlavour parent, Supplier<Dialect> dialectSupplier) {
      this.parent = parent;
      this.dialectSupplier = dialectSupplier;
   }

   public DatabaseFlavour getParent() {
      return this.parent;
   }

   public Dialect getDialect() {
      return this.dialectSupplier.get();
   }
}
