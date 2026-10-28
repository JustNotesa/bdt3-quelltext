package com.bosch.ebike.diagnostic.common.common.datamodel.db;

import java.util.List;
import kotlin.Pair;

public enum DatabaseFlavour {
   H2("h2", "org.h2.Driver", "//"),
   MARIA_DB("mariadb", "org.mariadb.jdbc.Driver", "//"),
   POSTGRE_SQL("postgresql", "org.postgresql.Driver", "//"),
   MICROSOFT_SQL("sqlserver", "com.microsoft.sqlserver.jdbc.SQLServerDriver", "//"),
   SAP_SQL_ANYWHERE(
      "sqlanywhere",
      "sap.jdbc4.sqlanywhere.IDriver",
      "",
      List.of(
         new Pair<>("hibernate.hbm2ddl.jdbc_metadata_extraction_strategy", "individually"),
         new Pair<>("hibernate.hbm2ddl.schema_filter_provider", "com.bosch.ebike.diagnostic.base.domain.service.persistence.SapSchemaFilterProvider")
      )
   ),
   ORACLE_SQL("oracle:thin", "oracle.jdbc.OracleDriver", "@//");

   private final String jdbcName;
   private final String driverClass;
   private final String connectionStringPrefix;
   private final List<Pair<String, String>> additionalConfiguration;

   DatabaseFlavour(String jdbcName, String driverClass, String connectionStringPrefix) {
      this(jdbcName, driverClass, connectionStringPrefix, List.of());
   }

   DatabaseFlavour(String jdbcName, String driverClass, String connectionStringPrefix, List<Pair<String, String>> additionalConfiguration) {
      this.jdbcName = jdbcName;
      this.driverClass = driverClass;
      this.connectionStringPrefix = connectionStringPrefix;
      this.additionalConfiguration = additionalConfiguration;
   }

   public String getJdbcName() {
      return this.jdbcName;
   }

   public String getDriverClass() {
      return this.driverClass;
   }

   public String getConnectionStringPrefix() {
      return this.connectionStringPrefix;
   }

   public List<Pair<String, String>> getAdditionalConfiguration() {
      return this.additionalConfiguration;
   }
}
