package com.bosch.ebike.diagnostic.domain.persistence.database.connector;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.DbConf;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;
import java.util.Properties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/connector/DatabaseConnector;",
         "",
         "()V",
         "getConnection",
         "Ljava/sql/Connection;",
         "dbConf",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
         "creds",
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "eds-domain-persistence"
   }
)
public final class DatabaseConnector {
   @NotNull
   public static final DatabaseConnector INSTANCE = new DatabaseConnector();

   private DatabaseConnector() {
   }

   @NotNull
   public final Connection getConnection(@NotNull DbConf dbConf, @Nullable Credentials creds) throws SQLException {
      Intrinsics.checkNotNullParameter(dbConf, "dbConf");
      Properties connectionProperties = new Properties();
      if (creds != null) {
         connectionProperties.put("user", creds.getUsername());
         Map propertiesMap = connectionProperties;
         String passwordKey = "password";
         char[] passwordChars = creds.getPassword();
         Intrinsics.checkNotNullExpressionValue(passwordChars, "creds.password");
         char[] passwordCharsCopy = passwordChars;
         String passwordValue = new String(passwordCharsCopy);
         propertiesMap.put(passwordKey, passwordValue);
      }

      Connection connection = DriverManager.getConnection(dbConf.getJdbcPath(), connectionProperties);
      Intrinsics.checkNotNullExpressionValue(connection, "getConnection(dbConf.jdb\u2026th, connectionProperties)");
      return connection;
   }
}
