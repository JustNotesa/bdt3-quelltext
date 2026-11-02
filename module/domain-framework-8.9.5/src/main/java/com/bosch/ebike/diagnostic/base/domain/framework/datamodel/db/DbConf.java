package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db;

import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseDialect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
         "",
         "path",
         "",
         "dialect",
         "Lcom/bosch/ebike/diagnostic/common/common/datamodel/db/DatabaseDialect;",
         "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/common/common/datamodel/db/DatabaseDialect;)V",
         "getDialect",
         "()Lcom/bosch/ebike/diagnostic/common/common/datamodel/db/DatabaseDialect;",
         "driver",
         "getDriver",
         "()Ljava/lang/String;",
         "jdbcPath",
         "getJdbcPath",
         "domain-framework"
   }
)
public final class DbConf {
   @NotNull
   private final String jdbcPath;
   @NotNull
   private final DatabaseDialect dialect;

   public DbConf(@NotNull String path, @NotNull DatabaseDialect dialect) {
      super();
      Intrinsics.checkNotNullParameter(path, "path");
      Intrinsics.checkNotNullParameter(dialect, "dialect");
      this.jdbcPath = "jdbc:" + dialect.getParent().getJdbcName() + ":" + path;
      this.dialect = dialect;
   }

   @NotNull
   public final String getJdbcPath() {
      return this.jdbcPath;
   }

   @NotNull
   public final DatabaseDialect getDialect() {
      return this.dialect;
   }

   @NotNull
   public final String getDriver() {
      String driverClass = this.dialect.getParent().getDriverClass();
      Intrinsics.checkNotNullExpressionValue(driverClass, "dialect.parent.driverClass");
      return driverClass;
   }
}
