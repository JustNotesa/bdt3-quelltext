package com.bosch.ebike.diagnostic.domain.persistence.database.migration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ItemNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData.ConfigurationFolderDeletion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.LogEntry;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureComponent;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.manufacturelog.ManufactureData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Bootloader;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.BrakeDiskFront;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeDiskCaliper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeHoseLengthControlUnitWheelCaliper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.FrontBrakeHoseLengthMasterCylinderControlUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.SystemType;
import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseDialect;
import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseFlavour;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import org.hibernate.dialect.Dialect;
import org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import org.hibernate.type.spi.TypeConfiguration;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J0\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u000bH\u0002J8\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00122\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J(\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J(\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0012H\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010 \u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J \u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J(\u0010%\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J(\u0010'\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010(\u001a\u00020\u001bH\u0002J\u0010\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u001dH\u0002J\u0018\u0010+\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010,\u001a\u00020\u001bH\u0002J \u0010-\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J(\u0010.\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0018\u0010/\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0004H\u0002J \u00100\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u0004H\u0002J\u0018\u00101\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0004H\u0002J\u0018\u00102\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u00103\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u00104\u001a\u00020\u001bH\u0002J\b\u00105\u001a\u00020\u001bH\u0002J\b\u00106\u001a\u00020\u001bH\u0002J\b\u00107\u001a\u00020\u001bH\u0002J\b\u00108\u001a\u00020\u001bH\u0002J\u0018\u00109\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010:\u001a\u00020\u001bH\u0002J \u0010;\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010<\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$H\u0002J\u0018\u0010=\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010>\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020$H\u0002J\u0018\u0010?\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020$2\u0006\u0010@\u001a\u00020AH\u0002J\u0015\u0010B\u001a\u00020\u001d2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u00a2\u0006\u0002\bCJ\u001e\u0010D\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\u00042\u0006\u0010#\u001a\u00020$J2\u0010F\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u000e\u0010\u0011\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00122\b\u0010G\u001a\u0004\u0018\u00010\u000b2\u0006\u0010H\u001a\u00020\u000bH\u0002J\u0010\u0010I\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020\u000bH\u0002J\u0012\u0010J\u001a\u00020\u000b2\b\u0010@\u001a\u0004\u0018\u00010\u000bH\u0002J\f\u0010K\u001a\u00020\u000b*\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006L",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationScripts;",
         "",
         "()V",
         "CREATE_ABS_CONFIG_DETAILED_HOSE_LENGTH_LIMITS",
         "",
         "CREATE_CONFIGURATION_FOLDER_DATA",
         "HIBERNATE_6_MIGRATION",
         "LOGGER",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "MAIN_ID_SEQUENCE",
         "",
         "RECREATE_LOGENTRY_VERSION",
         "addColumn",
         "dialect",
         "Lorg/hibernate/dialect/Dialect;",
         "tableName",
         "column",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Field;",
         "columnType",
         "addColumnWithDefaultTextValue",
         "defaultValue",
         "decrementAllHigherThan",
         "limit",
         "",
         "deleteColumn",
         "get10to11Script",
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/migration/MigrationAction;",
         "typeRegistry",
         "Lorg/hibernate/type/descriptor/sql/spi/DdlTypeRegistry;",
         "get11to12Script",
         "get12to13Script",
         "get13to14Script",
         "get14to15Script",
         "get15to16Script",
         "dbDialect",
         "Lcom/bosch/ebike/diagnostic/common/common/datamodel/db/DatabaseDialect;",
         "get16to17Script",
         "startingVersion",
         "get17to18Script",
         "get18to19Script",
         "get19to20Script",
         "ddlTypeRegistry",
         "get1to2Script",
         "get20to21Script",
         "get21to22Script",
         "get22to23Script",
         "get23to24Script",
         "get24to25Script",
         "get25to26Script",
         "get26to27Script",
         "get27to28Script",
         "get28to29Script",
         "get29to30Script",
         "get2to3Script",
         "get3to4Script",
         "get4to5Script",
         "get5to6Script",
         "get6to7Script",
         "get7to8Script",
         "get8to9Script",
         "get9to10Script",
         "getAlterColumnString",
         "getBooleanDefault",
         "value",
         "",
         "getDdlTypeRegistry",
         "getDdlTypeRegistry$eds_domain_persistence",
         "getForVersion",
         "version",
         "replaceValues",
         "oldValue",
         "newValue",
         "setBdpVersionInConfiguration",
         "toSqlStringEquals",
         "quoteStringLiteral",
         "eds-domain-persistence"
   }
)
public final class MigrationScripts {
   @NotNull
   public static final MigrationScripts INSTANCE = new MigrationScripts();
   private static final Logger LOGGER = LoggerFactory.getLogger(MigrationScripts.class);
   private static final int CREATE_CONFIGURATION_FOLDER_DATA = 19;
   private static final int RECREATE_LOGENTRY_VERSION = 15;
   private static final int HIBERNATE_6_MIGRATION = 26;
   private static final int CREATE_ABS_CONFIG_DETAILED_HOSE_LENGTH_LIMITS = 28;
   @NotNull
   private static final String MAIN_ID_SEQUENCE = "hibernate_sequence";

   private MigrationScripts() {
   }

   @NotNull
   public final MigrationAction getForVersion(int startingVersion, int version, @NotNull DatabaseDialect dbDialect) {
      Intrinsics.checkNotNullParameter(dbDialect, "dbDialect");
      Dialect dialect = dbDialect.getDialect();
      Intrinsics.checkNotNullExpressionValue(dialect, "dialect");
      DdlTypeRegistry typeRegistry = this.getDdlTypeRegistry$eds_domain_persistence(dialect);
      LOGGER.info("Migrating from v{}...", version);

      return switch (version) {
         case 1 -> this.get1to2Script(dialect, typeRegistry);
         case 2 -> this.get2to3Script();
         case 3 -> this.get3to4Script();
         case 4 -> this.get4to5Script();
         case 5 -> this.get5to6Script(dialect, typeRegistry);
         case 6 -> this.get6to7Script();
         case 7 -> this.get7to8Script(dbDialect, dialect, typeRegistry);
         case 8 -> this.get8to9Script(dbDialect);
         case 9 -> this.get9to10Script(dialect, typeRegistry);
         case 10 -> this.get10to11Script(dialect, typeRegistry);
         case 11 -> this.get11to12Script(dialect, typeRegistry);
         case 12 -> this.get12to13Script(dialect, typeRegistry);
         case 13 -> this.get13to14Script(dialect, typeRegistry);
         case 14 -> this.get14to15Script();
         case 15 -> this.get15to16Script(dbDialect, dialect, typeRegistry);
         case 16 -> this.get16to17Script(dbDialect, dialect, startingVersion, typeRegistry);
         case 17 -> this.get17to18Script(dbDialect, dialect, startingVersion, typeRegistry);
         case 18 -> this.get18to19Script();
         case 19 -> this.get19to20Script(typeRegistry);
         case 20 -> this.get20to21Script();
         case 21 -> this.get21to22Script(dialect, startingVersion, typeRegistry);
         case 22 -> this.get22to23Script(dbDialect, dialect, startingVersion, typeRegistry);
         case 23 -> this.get23to24Script(dialect, startingVersion);
         case 24 -> this.get24to25Script(dbDialect, dialect, startingVersion);
         case 25 -> this.get25to26Script(dbDialect, startingVersion);
         case 26 -> this.get26to27Script(dbDialect, dialect);
         case 27 -> this.get27to28Script(dialect, typeRegistry);
         case 28 -> this.get28to29Script();
         case 29 -> this.get29to30Script();
         default -> (MigrationAction)(new MigrationAction.None(version));
      };
   }

   private final MigrationAction get1to2Script(Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 2;
      String stringType = typeRegistry.getTypeName(-9, 255L, 0, 0);
      Field column = ConfigurationData._bdpVersion;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._bdpVersion, "_bdpVersion");
      Intrinsics.checkNotNullExpressionValue(stringType, "stringType");
      String s1 = this.addColumn(dialect, "Configuration", column, stringType);
      String s2 = this.setBdpVersionInConfiguration("<=0.28.0-pi21-03-2");
      column = ConfigurationData._dongleId;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._dongleId, "_dongleId");
      String s3 = this.addColumn(dialect, "Configuration", column, stringType);
      String[] statements = new String[]{s1, s2, s3};
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(statements), SetsKt.setOf(ConfigurationData.class));
   }

   private final MigrationAction get2to3Script() {
      int newVersion = 3;
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.emptyList(), SetsKt.setOf(ConfigurationData.class));
   }

   private final MigrationAction get3to4Script() {
      int newVersion = 4;
      Field column = ConfigurationData._bikeCategory;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._bikeCategory, "_bikeCategory");
      String s1 = this.decrementAllHigherThan("Configuration", column, 4L);
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(s1), SetsKt.setOf(ConfigurationData.class));
   }

   private final MigrationAction get4to5Script() {
      int newVersion = 5;
      return new MigrationAction.InteractiveMigration(newVersion, SetsKt.emptySet(), MigrationScripts.get4to5Script$1.INSTANCE);
   }

   private final MigrationAction get5to6Script(Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 6;
      String stringType = typeRegistry.getTypeName(12, 255L, 0, 0);
      Field column = AssistMode._pki;
      Intrinsics.checkNotNullExpressionValue(AssistMode._pki, "_pki");
      Intrinsics.checkNotNullExpressionValue(stringType, "stringType");
      String s1 = this.addColumnWithDefaultTextValue(dialect, "assistmode", column, stringType, "'UNKNOWN'");
      column = Bootloader._pki;
      Intrinsics.checkNotNullExpressionValue(Bootloader._pki, "_pki");
      String s2 = this.addColumnWithDefaultTextValue(dialect, "bootloader", column, stringType, "'UNKNOWN'");
      column = Firmware._pki;
      Intrinsics.checkNotNullExpressionValue(Firmware._pki, "_pki");
      String s3 = this.addColumnWithDefaultTextValue(dialect, "firmware", column, stringType, "'UNKNOWN'");
      column = Gear._pki;
      Intrinsics.checkNotNullExpressionValue(Gear._pki, "_pki");
      String s4 = this.addColumnWithDefaultTextValue(dialect, "gear", column, stringType, "'UNKNOWN'");
      column = Product._pki;
      Intrinsics.checkNotNullExpressionValue(Product._pki, "_pki");
      String s5 = this.addColumnWithDefaultTextValue(dialect, "product", column, stringType, "'UNKNOWN'");
      column = SpeedRegion._pki;
      Intrinsics.checkNotNullExpressionValue(SpeedRegion._pki, "_pki");
      String s6 = this.addColumnWithDefaultTextValue(dialect, "speedregion", column, stringType, "'UNKNOWN'");
      String[] statements = new String[]{s1, s2, s3, s4, s5, s6};
      List statementList = CollectionsKt.listOf(statements);
      Class[] classes = new Class[]{AssistMode.class, Bootloader.class, Firmware.class, Gear.class, Product.class, SpeedRegion.class};
      return new MigrationAction.SimpleMigration(newVersion, statementList, (Set)(SetsKt.setOf(classes)));
   }

   private final MigrationAction get6to7Script() {
      int newVersion = 7;
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.emptyList(), SetsKt.setOf(ProductionContainerData.class));
   }

   private final String getAlterColumnString(DatabaseDialect dialect) {
      return dialect.getParent() == DatabaseFlavour.ORACLE_SQL ? "MODIFY" : "ALTER COLUMN";
   }

   private final MigrationAction get7to8Script(DatabaseDialect dbDialect, Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 8;
      String stringType = typeRegistry.getTypeName(12, 255L, 0, 0);
      Field column = ConfigurationData._folder;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._folder, "_folder");
      String s1 = this.replaceValues("Configuration", column, null, "");
      if (dbDialect.getParent() != DatabaseFlavour.ORACLE_SQL) {
         String s2 = dialect.getAlterTableString(
            "Configuration " + this.getAlterColumnString(dbDialect) + " " + ConfigurationData._folder.getName() + " " + stringType + " NOT NULL"
         );
         String[] statements = new String[]{s1, s2};
         return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(statements), SetsKt.setOf(ConfigurationData.class));
      } else {
         return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(s1), SetsKt.setOf(ConfigurationData.class));
      }
   }

   private final MigrationAction get8to9Script(DatabaseDialect dbDialect) {
      int newVersion = 9;
      List statements = EightToNineMigrationScripts.getEightToNineStatements(dbDialect);
      Intrinsics.checkNotNullExpressionValue(statements, "getEightToNineStatements(dbDialect)");
      return new MigrationAction.SimpleMigration(newVersion, statements, SetsKt.setOf(LogEntry.class));
   }

   private final MigrationAction get9to10Script(Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 10;
      List stmts = new ArrayList();
      String typeName = typeRegistry.getTypeName(5, dialect);
      Intrinsics.checkNotNullExpressionValue(typeName, "typeRegistry.getTypeName(Types.SMALLINT, dialect)");
      String shortType = typeName;
      typeName = typeRegistry.getTypeName(4, dialect);
      Intrinsics.checkNotNullExpressionValue(typeName, "typeRegistry.getTypeName(Types.INTEGER, dialect)");
      String intType = typeName;
      Field[] shortFields = new Field[]{ConfigurationData._brakeHoseLengthFromCaliperChecksum, ConfigurationData._brakeHoseLengthFromMasterCylinderChecksum};

      for (Field field : CollectionsKt.listOf(shortFields)) {
         Collection shortColumnStatements = stmts;
         Intrinsics.checkNotNullExpressionValue(field, "field");
         shortColumnStatements.add(this.addColumn(dialect, "Configuration", field, shortType));
      }

      Field[] intFields = new Field[]{ConfigurationData._brakeHoseLengthFromCaliper, ConfigurationData._brakeHoseLengthFromMasterCylinder};

      for (Field field : CollectionsKt.listOf(intFields)) {
         Collection intColumnStatements = stmts;
         Intrinsics.checkNotNullExpressionValue(field, "field");
         intColumnStatements.add(this.addColumn(dialect, "Configuration", field, intType));
      }

      Collection statements = stmts;
      Field column = ConfigurationData._connectModuleReadiness;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._connectModuleReadiness, "_connectModuleReadiness");
      statements.add(
         this.addColumnWithDefaultTextValue(
            dialect, "Configuration", column, intType, String.valueOf(EConnectModuleReadiness.NOT_READY_NOT_ASSEMBLED.ordinal())
         )
      );
      return new MigrationAction.SimpleMigration(newVersion, stmts, SetsKt.setOf(ConfigurationData.class));
   }

   private final MigrationAction get10to11Script(Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 11;
      String stringTypeRaw = typeRegistry.getTypeName(12, 255L, 0, 0);
      Intrinsics.checkNotNullExpressionValue(stringTypeRaw, "typeRegistry.getTypeName(Types.VARCHAR, 255, 0, 0)");
      String stringType = stringTypeRaw;
      Field column = LogEntry._brakeHoseLengthMaster;
      Intrinsics.checkNotNullExpressionValue(LogEntry._brakeHoseLengthMaster, "_brakeHoseLengthMaster");
      String s1 = this.addColumn(dialect, "logentry", column, stringType);
      column = LogEntry._brakeHoseLengthCaliper;
      Intrinsics.checkNotNullExpressionValue(LogEntry._brakeHoseLengthCaliper, "_brakeHoseLengthCaliper");
      String s2 = this.addColumn(dialect, "logentry", column, stringType);
      String[] statements = new String[]{s1, s2};
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(statements), SetsKt.setOf(LogEntry.class));
   }

   private final MigrationAction get11to12Script(Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 12;
      String stringTypeRaw = typeRegistry.getTypeName(12, 255L, 0, 0);
      Intrinsics.checkNotNullExpressionValue(stringTypeRaw, "typeRegistry.getTypeName(Types.VARCHAR, 255, 0, 0)");
      String stringType = stringTypeRaw;
      Field column = LogEntry._absAssembled;
      Intrinsics.checkNotNullExpressionValue(LogEntry._absAssembled, "_absAssembled");
      String s1 = this.addColumn(dialect, "logentry", column, stringType);
      column = LogEntry._frontWheelSensorTest;
      Intrinsics.checkNotNullExpressionValue(LogEntry._frontWheelSensorTest, "_frontWheelSensorTest");
      String s2 = this.addColumn(dialect, "logentry", column, stringType);
      column = LogEntry._rearWheelSensorTest;
      Intrinsics.checkNotNullExpressionValue(LogEntry._rearWheelSensorTest, "_rearWheelSensorTest");
      String s3 = this.addColumn(dialect, "logentry", column, stringType);
      String[] statements = new String[]{s1, s2, s3};
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(statements), SetsKt.setOf(LogEntry.class));
   }

   private final MigrationAction get12to13Script(Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 13;
      String stringTypeRaw = typeRegistry.getTypeName(12, 255L, 0, 0);
      Intrinsics.checkNotNullExpressionValue(stringTypeRaw, "typeRegistry.getTypeName(Types.VARCHAR, 255, 0, 0)");
      String stringType = stringTypeRaw;
      Field column = LogEntry._connectModuleReadiness;
      Intrinsics.checkNotNullExpressionValue(LogEntry._connectModuleReadiness, "_connectModuleReadiness");
      String s1 = this.addColumn(dialect, "logentry", column, stringType);
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(s1), SetsKt.setOf(LogEntry.class));
   }

   private final MigrationAction get13to14Script(Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 14;
      String bigIntTypeRaw = typeRegistry.getTypeName(-5, dialect);
      Intrinsics.checkNotNullExpressionValue(bigIntTypeRaw, "typeRegistry.getTypeName(Types.BIGINT, dialect)");
      String bigIntType = bigIntTypeRaw;
      Field column = LogEntry._connectModuleComponentData_dbId;
      Intrinsics.checkNotNullExpressionValue(LogEntry._connectModuleComponentData_dbId, "_connectModuleComponentData_dbId");
      String s1 = this.addColumn(dialect, "logentry", column, bigIntType);
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(s1), SetsKt.setOf(LogEntry.class));
   }

   private final MigrationAction get14to15Script() {
      int newVersion = 15;
      Class[] classes = new Class[]{LogEntry.class, ManufactureData.class, ManufactureConfiguration.class, ManufactureComponent.class};
      return new MigrationAction.AutoReCreateTable(newVersion, (Set)(SetsKt.setOf(classes)), SetsKt.setOf("logentry"));
   }

   private final MigrationAction get15to16Script(DatabaseDialect dbDialect, Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 16;
      String booleanTypeRaw = typeRegistry.getTypeName(16, dialect);
      Intrinsics.checkNotNullExpressionValue(booleanTypeRaw, "typeRegistry.getTypeName(Types.BOOLEAN, dialect)");
      String booleanType = booleanTypeRaw;
      Field column = ConfigurationData._rangeExtenderReadiness;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._rangeExtenderReadiness, "_rangeExtenderReadiness");
      return new MigrationAction.SimpleMigration(
         newVersion,
         CollectionsKt.listOf(this.addColumnWithDefaultTextValue(dialect, "Configuration", column, booleanType, this.getBooleanDefault(dbDialect, false))),
         SetsKt.setOf(ConfigurationData.class)
      );
   }

   private final MigrationAction get16to17Script(DatabaseDialect dbDialect, Dialect dialect, int startingVersion, DdlTypeRegistry typeRegistry) {
      int newVersion = 17;
      if (startingVersion < 15) {
         return new MigrationAction.None(newVersion);
      }

      String booleanTypeRaw = typeRegistry.getTypeName(16, dialect);
      Intrinsics.checkNotNullExpressionValue(booleanTypeRaw, "typeRegistry.getTypeName(Types.BOOLEAN, dialect)");
      String booleanType = booleanTypeRaw;
      Field column = ManufactureConfiguration._rangeExtenderReadiness;
      Intrinsics.checkNotNullExpressionValue(ManufactureConfiguration._rangeExtenderReadiness, "_rangeExtenderReadiness");
      return new MigrationAction.SimpleMigration(
         newVersion,
         CollectionsKt.listOf(
            this.addColumnWithDefaultTextValue(dialect, "manufactureconfiguration", column, booleanType, this.getBooleanDefault(dbDialect, false))
         ),
         SetsKt.setOf(ManufactureConfiguration.class)
      );
   }

   private final MigrationAction get17to18Script(DatabaseDialect dbDialect, Dialect dialect, int startingVersion, DdlTypeRegistry typeRegistry) {
      int newVersion = 18;
      String booleanType = typeRegistry.getTypeName(16, dialect);
      String smallIntType = typeRegistry.getTypeName(5, dialect);
      String stringType = typeRegistry.getTypeName(12, 255L, 0, 0);
      Field column = ConfigurationData._connectBleDevices;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._connectBleDevices, "_connectBleDevices");
      Intrinsics.checkNotNullExpressionValue(booleanType, "booleanType");
      String s1 = this.addColumnWithDefaultTextValue(dialect, "Configuration", column, booleanType, this.getBooleanDefault(dbDialect, false));
      column = ConfigurationData._numberOfBleDevices;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._numberOfBleDevices, "_numberOfBleDevices");
      Intrinsics.checkNotNullExpressionValue(smallIntType, "smallIntType");
      String s2 = this.addColumn(dialect, "Configuration", column, smallIntType);
      if (startingVersion < 15) {
         String[] configStatements = new String[]{s1, s2};
         return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(configStatements), SetsKt.setOf(ConfigurationData.class));
      } else {
         column = LogEntry._flashedFromProduction;
         Intrinsics.checkNotNullExpressionValue(LogEntry._flashedFromProduction, "_flashedFromProduction");
         String s3 = this.addColumn(dialect, "logentry", column, booleanType);
         column = ManufactureData._connectedBleDevices;
         Intrinsics.checkNotNullExpressionValue(ManufactureData._connectedBleDevices, "_connectedBleDevices");
         Intrinsics.checkNotNullExpressionValue(stringType, "stringType");
         String s4 = this.addColumn(dialect, "manufacturedata", column, stringType);
         String[] extendedStatements = new String[]{s1, s2, s3, s4};
         return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(extendedStatements), SetsKt.setOf(ConfigurationData.class));
      }
   }

   private final MigrationAction get18to19Script() {
      Class[] classes = new Class[]{ConfigurationFolderData.class, ConfigurationFolderDeletion.class};
      return new MigrationAction.AutoReCreateTable(19, SetsKt.setOf(classes), null, 4, null);
   }

   private final MigrationAction get19to20Script(DdlTypeRegistry ddlTypeRegistry) {
      Class[] classes = new Class[]{ConfigurationFolderData.class, ConfigurationData.class};
      return new MigrationAction.InteractiveMigration(20, (Set)(SetsKt.setOf(classes)), new MigrationScripts.get19to20Script$1(ddlTypeRegistry));
   }

   private final MigrationAction get20to21Script() {
      Field column = ConfigurationData._displayLanguage;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._displayLanguage, "_displayLanguage");
      return new MigrationAction.SimpleMigration(
         21, CollectionsKt.listOf(this.replaceValues("Configuration", column, "en_GB", "en-GB")), SetsKt.setOf(ConfigurationData.class)
      );
   }

   private final MigrationAction get21to22Script(Dialect dialect, int startingVersion, DdlTypeRegistry typeRegistry) {
      int newVersion = 22;
      if (startingVersion < 15) {
         return new MigrationAction.None(newVersion);
      }

      String stringTypeRaw = typeRegistry.getTypeName(12, 255L, 0, 0);
      Intrinsics.checkNotNullExpressionValue(stringTypeRaw, "typeRegistry.getTypeName(Types.VARCHAR, 255, 0, 0)");
      String stringType = stringTypeRaw;
      Field column = ManufactureData._oemBikeModelId;
      Intrinsics.checkNotNullExpressionValue(ManufactureData._oemBikeModelId, "_oemBikeModelId");
      String s1 = this.addColumn(dialect, "manufacturedata", column, stringType);
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(s1), SetsKt.setOf(ManufactureData.class));
   }

   private final MigrationAction get22to23Script(DatabaseDialect dbDialect, Dialect dialect, int startingVersion, DdlTypeRegistry typeRegistry) {
      int newVersion = 23;
      String intType = typeRegistry.getTypeName(4, dialect);
      String booleanType = typeRegistry.getTypeName(16, dialect);
      Field column = ConfigurationData._multiPurposePortStatus;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._multiPurposePortStatus, "_multiPurposePortStatus");
      Intrinsics.checkNotNullExpressionValue(intType, "intType");
      String addConfigStatus = this.addColumn(dialect, "Configuration", column, intType);
      column = ConfigurationData._multiPurposePortConfigurableIbd;
      Intrinsics.checkNotNullExpressionValue(ConfigurationData._multiPurposePortConfigurableIbd, "_multiPurposePortConfigurableIbd");
      Intrinsics.checkNotNullExpressionValue(booleanType, "booleanType");
      String addConfigIbd = this.addColumnWithDefaultTextValue(dialect, "Configuration", column, booleanType, this.getBooleanDefault(dbDialect, true));
      if (startingVersion < 15) {
         String[] configStatements = new String[]{addConfigStatus, addConfigIbd};
         return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(configStatements), SetsKt.setOf(ConfigurationData.class));
      } else {
         column = ManufactureConfiguration._multiPurposePortConfiguration;
         Intrinsics.checkNotNullExpressionValue(ManufactureConfiguration._multiPurposePortConfiguration, "_multiPurposePortConfiguration");
         String addManlogStatus = this.addColumn(dialect, "manufactureconfiguration", column, intType);
         column = ManufactureConfiguration._multiPurposePortConfigurationCapability;
         Intrinsics.checkNotNullExpressionValue(ManufactureConfiguration._multiPurposePortConfigurationCapability, "_multiPurposePortConfigurationCapability");
         String addManlogIbd = this.addColumnWithDefaultTextValue(
            dialect, "manufactureconfiguration", column, booleanType, this.getBooleanDefault(dbDialect, true)
         );
         String[] extendedStatements = new String[]{addConfigStatus, addConfigIbd, addManlogStatus, addManlogIbd};
         List statementList = CollectionsKt.listOf(extendedStatements);
         Class[] classes = new Class[]{ConfigurationData.class, ManufactureConfiguration.class, ManufactureData.class};
         return new MigrationAction.SimpleMigration(newVersion, statementList, (Set)(SetsKt.setOf(classes)));
      }
   }

   private final MigrationAction get23to24Script(Dialect dialect, int startingVersion) {
      int newVersion = 24;
      if (startingVersion < 15) {
         return new MigrationAction.None(newVersion);
      }

      String stringTypeRaw = this.getDdlTypeRegistry$eds_domain_persistence(dialect).getTypeName(12, 255L, 0, 0);
      Intrinsics.checkNotNullExpressionValue(stringTypeRaw, "getDdlTypeRegistry(diale\u2026Types.VARCHAR, 255, 0, 0)");
      String stringType = stringTypeRaw;
      Field column = ManufactureData._installationMethod;
      Intrinsics.checkNotNullExpressionValue(ManufactureData._installationMethod, "_installationMethod");
      return new MigrationAction.SimpleMigration(
         newVersion,
         CollectionsKt.listOf(
            this.addColumnWithDefaultTextValue(dialect, "manufacturedata", column, stringType, "'" + InstallationMethod.NORMAL.name() + "'")
         ),
         SetsKt.setOf(ManufactureData.class)
      );
   }

   private final MigrationAction get24to25Script(DatabaseDialect dbDialect, Dialect dialect, int startingVersion) {
      int newVersion = 25;
      Pair[] scripts = new Pair[6];
      Pair[] $this$flatMap$iv = new Pair[]{
         TuplesKt.to(DatabaseObject._created, "brand_created_idx"), TuplesKt.to(DatabaseObject._modified, "brand_modified_idx")
      };
      scripts[0] = TuplesKt.to("Brand", CollectionsKt.listOf($this$flatMap$iv));
      $this$flatMap$iv = new Pair[]{
         TuplesKt.to(DatabaseObject._created, "branddel_created_idx"), TuplesKt.to(DatabaseObject._modified, "branddel_modified_idx")
      };
      scripts[1] = TuplesKt.to("BrandData$BrandDeletion", CollectionsKt.listOf($this$flatMap$iv));
      $this$flatMap$iv = new Pair[]{
         TuplesKt.to(DatabaseObject._created, "configset_created_idx"), TuplesKt.to(DatabaseObject._modified, "configset_modified_idx")
      };
      scripts[2] = TuplesKt.to("ConfigurationSet", CollectionsKt.listOf($this$flatMap$iv));
      $this$flatMap$iv = new Pair[]{
         TuplesKt.to(DatabaseObject._created, "configsetdel_created_idx"), TuplesKt.to(DatabaseObject._modified, "configsetdel_modified_idx")
      };
      scripts[3] = TuplesKt.to("ConfigurationSetData$ConfigurationSetDeletion", CollectionsKt.listOf($this$flatMap$iv));
      $this$flatMap$iv = new Pair[]{TuplesKt.to(DatabaseObject._created, "config_created_idx"), TuplesKt.to(DatabaseObject._modified, "config_modified_idx")};
      scripts[4] = TuplesKt.to("Configuration", CollectionsKt.listOf($this$flatMap$iv));
      $this$flatMap$iv = new Pair[]{
         TuplesKt.to(DatabaseObject._created, "configdel_created_idx"), TuplesKt.to(DatabaseObject._modified, "configdel_modified_idx")
      };
      scripts[5] = TuplesKt.to("ConfigurationData$ConfigurationDeletion", CollectionsKt.listOf($this$flatMap$iv));
      Collection baseTablePairs = CollectionsKt.listOf(scripts);
      List folderTablePairs;
      if (startingVersion < 19) {
         folderTablePairs = CollectionsKt.emptyList();
      } else {
         scripts = new Pair[2];
         $this$flatMap$iv = new Pair[]{
            TuplesKt.to(DatabaseObject._created, "configfolder_created_idx"), TuplesKt.to(DatabaseObject._modified, "configfolder_modified_idx")
         };
         scripts[0] = TuplesKt.to("configurationFolder", CollectionsKt.listOf($this$flatMap$iv));
         $this$flatMap$iv = new Pair[]{
            TuplesKt.to(DatabaseObject._created, "configfolderdel_created_idx"), TuplesKt.to(DatabaseObject._modified, "configfolderdel_modified_idx")
         };
         scripts[1] = TuplesKt.to("ConfigurationFolderData$ConfigurationFolderDeletion", CollectionsKt.listOf($this$flatMap$iv));
         folderTablePairs = CollectionsKt.listOf(scripts);
      }

      List tableNames = CollectionsKt.plus(baseTablePairs, folderTablePairs);
      Iterable $this$flatMap$ivx = tableNames;
      Iterable $this$flatMapTo$iv$iv = $this$flatMap$ivx;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
         Pair list$iv$iv = (Pair)element$iv$iv;
         String tableName = (String)list$iv$iv.component1();
         List columns = (List)list$iv$iv.component2();
         Iterable $this$map$iv = columns;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Pair columnPair = (Pair)item$iv$iv;
            Collection indexStatements = destination$iv$ivx;
            Field column = (Field)columnPair.component1();
            String idxName = (String)columnPair.component2();
            String columnName = column.getName();
            String indexName = dialect.qualifyIndexName() && dbDialect.getParent() != DatabaseFlavour.H2 ? tableName + "." + idxName : idxName;
            String createIndex = "CREATE INDEX " + indexName + " ON " + tableName + " (" + columnName + ")";
            indexStatements.add(createIndex);
         }

         var list$iv$ivx = (Iterable & List)destination$iv$ivx;
         CollectionsKt.addAll(destination$iv$iv, list$iv$ivx);
      }

      List scriptsx = (List)destination$iv$iv;
      return new MigrationAction.SimpleMigration(newVersion, scriptsx, SetsKt.emptySet());
   }

   private final MigrationAction get25to26Script(DatabaseDialect dbDialect, int startingVersion) {
      int newVersion = 26;
      String[] scripts = new String[]{"BrandData$BrandDeletion", "ConfigurationSetData$ConfigurationSetDeletion", "ConfigurationData$ConfigurationDeletion"};
      List tables = CollectionsKt.plus(
         CollectionsKt.listOf(scripts),
         startingVersion < 19 ? CollectionsKt.emptyList() : CollectionsKt.listOf("ConfigurationFolderData$ConfigurationFolderDeletion")
      );
      MigrationAction migration;
      if (dbDialect == DatabaseDialect.H2_DIALECT) {
         Iterable $this$map$iv = tables;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            String table = (String)item$iv$iv;
            Collection upperCaseRenameStatements = destination$iv$iv;
            String upperCaseTableName = table.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCaseTableName, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            upperCaseRenameStatements.add("ALTER TABLE " + upperCaseTableName + " RENAME TO \"" + table + "\"");
         }

         List scriptsx = (List)destination$iv$iv;
         migration = new MigrationAction.SimpleMigration(newVersion, scriptsx, SetsKt.emptySet());
      } else if (dbDialect.getParent() == DatabaseFlavour.POSTGRE_SQL) {
         Iterable $this$map$iv = tables;
         Iterable tablesIterable = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : tablesIterable) {
            String tableName = (String)item$iv$iv;
            Collection lowerCaseRenameStatements = destination$iv$iv;
            String lowerCaseTableName = tableName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCaseTableName, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            lowerCaseRenameStatements.add("ALTER TABLE " + lowerCaseTableName + " RENAME TO \"" + tableName + "\"");
         }

         List scriptsx = (List)destination$iv$iv;
         migration = new MigrationAction.SimpleMigration(newVersion, scriptsx, SetsKt.emptySet());
      } else {
         migration = new MigrationAction.None(newVersion);
      }

      return migration;
   }

   private final MigrationAction get26to27Script(DatabaseDialect dbDialect, Dialect dialect) {
      int newVersion = 27;
      Pair[] scripts = new Pair[]{
         TuplesKt.to("ItemNumber", CollectionsKt.listOf(TuplesKt.to(ItemNumber._value, "itemnumber_value_idx"))),
         TuplesKt.to("Configuration", CollectionsKt.listOf(TuplesKt.to(ConfigurationData._parentId, "config_parentid_idx")))
      };
      List tableNames = CollectionsKt.listOf(scripts);
      Iterable $this$flatMap$iv = tableNames;
      Iterable $this$flatMapTo$iv$iv = $this$flatMap$iv;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
         Pair list$iv$iv = (Pair)element$iv$iv;
         String tableName = (String)list$iv$iv.component1();
         List columns = (List)list$iv$iv.component2();
         Iterable $this$map$iv = columns;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$ivx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            Pair columnPair = (Pair)item$iv$iv;
            Collection indexStatements = destination$iv$ivx;
            Field column = (Field)columnPair.component1();
            String idxName = (String)columnPair.component2();
            String columnName = column.getName();
            String indexName = dialect.qualifyIndexName() && dbDialect.getParent() != DatabaseFlavour.H2 ? tableName + "." + idxName : idxName;
            String createIndex = "CREATE INDEX " + indexName + " ON " + tableName + " (" + columnName + ")";
            indexStatements.add(createIndex);
         }

         var list$iv$ivx = (Iterable & List)destination$iv$ivx;
         CollectionsKt.addAll(destination$iv$iv, list$iv$ivx);
      }

      List scriptsx = (List)destination$iv$iv;
      return new MigrationAction.SimpleMigration(newVersion, scriptsx, SetsKt.emptySet());
   }

   private final MigrationAction get27to28Script(Dialect dialect, DdlTypeRegistry typeRegistry) {
      int newVersion = 28;
      String bigIntTypeRaw = typeRegistry.getTypeName(-5, dialect);
      Intrinsics.checkNotNullExpressionValue(bigIntTypeRaw, "typeRegistry.getTypeName(Types.BIGINT, dialect)");
      String bigIntType = bigIntTypeRaw;
      String[] statements = new String[2];
      Field column = CalibrationType._frontBrakeHoseLengthControlUnitWheelCaliper_dbId;
      Intrinsics.checkNotNullExpressionValue(
         CalibrationType._frontBrakeHoseLengthControlUnitWheelCaliper_dbId, "_frontBrakeHoseLengthControlUnitWheelCaliper_dbId"
      );
      statements[0] = this.addColumn(dialect, "CalibrationType", column, bigIntType);
      column = CalibrationType._frontBrakeHoseLengthMasterCylinderControlUnit_dbId;
      Intrinsics.checkNotNullExpressionValue(
         CalibrationType._frontBrakeHoseLengthMasterCylinderControlUnit_dbId, "_frontBrakeHoseLengthMas\u2026rCylinderControlUnit_dbId"
      );
      statements[1] = this.addColumn(dialect, "CalibrationType", column, bigIntType);
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.listOf(statements), SetsKt.setOf(CalibrationType.class));
   }

   private final MigrationAction get28to29Script() {
      int newVersion = 29;
      Class[] classes = new Class[]{
         CalibrationType.class,
         SystemType.class,
         FrontBrakeDiskCaliper.class,
         BrakeDiskFront.class,
         FrontBrakeHoseLengthMasterCylinderControlUnit.class,
         FrontBrakeHoseLengthControlUnitWheelCaliper.class
      };
      return new MigrationAction.AutoReCreateTable(newVersion, (Set)(SetsKt.setOf(classes)), SetsKt.emptySet());
   }

   private final MigrationAction get29to30Script() {
      int newVersion = 30;
      return new MigrationAction.SimpleMigration(newVersion, CollectionsKt.emptyList(), SetsKt.setOf(AbsConfigData.class));
   }

   private final String addColumn(Dialect dialect, String tableName, Field<?, ?> column, String columnType) {
      return dialect.getAlterTableString(tableName) + " " + dialect.getAddColumnString() + " " + column.getName() + " " + columnType;
   }

   private final String deleteColumn(Dialect dialect, String tableName, Field<?, ?> column) {
      return dialect.getAlterTableString(tableName) + " DROP COLUMN " + column.getName();
   }

   private final String decrementAllHigherThan(String tableName, Field<?, ?> column, long limit) {
      return "UPDATE " + tableName + " SET " + column.getName() + "=" + column.getName() + "-1 WHERE " + column.getName() + ">" + limit;
   }

   private final String quoteStringLiteral(String $this$quoteStringLiteral) {
      return "'" + $this$quoteStringLiteral + "'";
   }

   private final String addColumnWithDefaultTextValue(Dialect dialect, String tableName, Field<?, ?> column, String columnType, String defaultValue) {
      return this.addColumn(dialect, tableName, column, columnType) + " DEFAULT " + defaultValue;
   }

   private final String toSqlStringEquals(String value) {
      return value == null ? " IS NULL" : "=" + this.quoteStringLiteral(value);
   }

   private final String replaceValues(String tableName, Field<?, ?> column, String oldValue, String newValue) {
      return "UPDATE " + tableName + " SET " + column.getName() + "='" + newValue + "' WHERE " + column.getName() + this.toSqlStringEquals(oldValue);
   }

   private final String setBdpVersionInConfiguration(String version) {
      return "UPDATE Configuration SET " + ConfigurationData._bdpVersion.getName() + "='" + version + "'";
   }

   private final String getBooleanDefault(DatabaseDialect dialect, boolean value) {
      if (dialect.getParent() == DatabaseFlavour.POSTGRE_SQL) {
         return value ? "true" : "false";
      } else {
         return value ? "1" : "0";
      }
   }

   @NotNull
   public final DdlTypeRegistry getDdlTypeRegistry$eds_domain_persistence(@NotNull Dialect dialect) {
      Intrinsics.checkNotNullParameter(dialect, "dialect");
      TypeConfiguration typeMap = new TypeConfiguration();
      dialect.contributeTypes(() -> MigrationScripts.getDdlTypeRegistry$lambda$6(typeMap), null);
      DdlTypeRegistry typeRegistry = typeMap.getDdlTypeRegistry();
      Intrinsics.checkNotNullExpressionValue(typeRegistry, "typeMap.ddlTypeRegistry");
      return typeRegistry;
   }

   private static final TypeConfiguration getDdlTypeRegistry$lambda$6(TypeConfiguration $typeMap) {
      Intrinsics.checkNotNullParameter($typeMap, "$typeMap");
      return $typeMap;
   }

   public static final String access$addColumn(MigrationScripts $this, Dialect dialect, String tableName, Field column, String columnType) {
      return $this.addColumn(dialect, tableName, column, columnType);
   }

   public static final String access$deleteColumn(MigrationScripts $this, Dialect dialect, String tableName, Field column) {
      return $this.deleteColumn(dialect, tableName, column);
   }

   public static final Logger access$getLOGGER$p() {
      return LOGGER;
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t; // Kotlin kennt keine geprüften Ausnahmen: unverändert weiterwerfen
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0002\b\n",
      d2 = {
            "<anonymous>",
            "",
            "stmtFactory",
            "Lkotlin/Function1;",
            "",
            "Ljava/sql/PreparedStatement;",
            "stmt",
            "Ljava/sql/Statement;",
            "dialect",
            "Lorg/hibernate/dialect/Dialect;",
            "invoke"
      }
   )
   static final class get19to20Script$1
      extends Lambda
      implements Function3 {
      final DdlTypeRegistry $ddlTypeRegistry;

      get19to20Script$1(DdlTypeRegistry $ddlTypeRegistry) {
         super(3);
         this.$ddlTypeRegistry = $ddlTypeRegistry;
      }

      public final void invoke(@NotNull Function1<? super String, ? extends PreparedStatement> stmtFactory, @NotNull Statement stmt, @NotNull Dialect dialect) {
         Intrinsics.checkNotNullParameter(stmtFactory, "stmtFactory");
         Intrinsics.checkNotNullParameter(stmt, "stmt");
         Intrinsics.checkNotNullParameter(dialect, "dialect");

         try {
            this.invokeSql(stmtFactory, stmt, dialect);
         } catch (SQLException $e) {
            throw MigrationScripts.<RuntimeException>$sneakyThrow($e);
         }
      }

      // Das Kotlin-Original kennt keine geprüften Ausnahmen: der Rumpf steht deshalb unverändert hier,
      // die SQLException wird im sichtbaren invoke per sneakyThrow unverändert weitergereicht.
      private final void invokeSql(@NotNull Function1<? super String, ? extends PreparedStatement> stmtFactory, @NotNull Statement stmt, @NotNull Dialect dialect) throws SQLException {
         String bigIntType = this.$ddlTypeRegistry.getTypeName(-5, dialect);
         Map<Pair<Long, String>, Set<Long>> allFolders = new LinkedHashMap<>();
         var insertIntoFolder = stmt.executeQuery(
            StringsKt.trimIndent(
               "\n            SELECT "
                  + DatabaseObject._dbId.getName()
                  + ", "
                  + ChildObject._parentId.getName()
                  + ", "
                  + ConfigurationData._folder.getName()
                  + " \n            FROM Configuration\n          "
            )
         );
         Throwable getFolderDbId = null;

         try {
            ResultSet resultSet = (ResultSet)insertIntoFolder;

            while (resultSet.next()) {
               long configurationId = resultSet.getLong(1);
               long configurationSetId = resultSet.getLong(2);
               String folderPath = ConfigurationFolderKt.normalize(resultSet.getString(3));
               CharSequence pathChars = folderPath;
               String[] element$iv = new String[]{"/"};
               List pathSegments = KotlinBruecke.StringsKt_split$default(pathChars, element$iv, false, 0, 6, null);
               String currentPrefix = "";
               Iterable $this$forEach$iv = pathSegments;

               for (Object element$ivx : $this$forEach$iv) {
                  String it = (String)element$ivx;
                  currentPrefix = currentPrefix + "/" + it;
                  Long configurationSetIdValue = configurationSetId;
                  String currentFolderPath = currentPrefix.substring(1);
                  Intrinsics.checkNotNullExpressionValue(currentFolderPath, "this as java.lang.String).substring(startIndex)");
                  allFolders.computeIfAbsent(TuplesKt.to(configurationSetIdValue, currentFolderPath), MigrationScripts.get19to20Script$1::invoke$lambda$2$lambda$1$lambda$0);
               }

               Long configurationIdValue = configurationId;
               Object folderIds = allFolders.get(TuplesKt.to(configurationSetId, folderPath));
               Intrinsics.checkNotNull(folderIds);
               ((Collection)folderIds).add(configurationIdValue);
            }

            Unit selectFoldersUnit = Unit.INSTANCE;
         } catch (Throwable selectFoldersThrowable) {
            getFolderDbId = selectFoldersThrowable;
            throw selectFoldersThrowable;
         } finally {
            AutoCloseableKt.closeFinally(insertIntoFolder, getFolderDbId);
         }

         MigrationScripts migrationScripts = MigrationScripts.INSTANCE;
         Field column = ConfigurationData._folderId;
         Intrinsics.checkNotNullExpressionValue(ConfigurationData._folderId, "_folderId");
         Intrinsics.checkNotNullExpressionValue(bigIntType, "bigIntType");
         stmt.execute(MigrationScripts.access$addColumn(migrationScripts, dialect, "Configuration", column, bigIntType));
         String insertStatement = StringsKt.trimIndent(
            "\n          INSERT INTO configurationFolder (\n            "
               + DatabaseObject._dbId.getName()
               + ", \n            "
               + ChildObject._parentId.getName()
               + ", \n            "
               + ConfigurationFolderData._path.getName()
               + ") \n          VALUES("
               + dialect.getSequenceSupport().getSelectSequenceNextValString("hibernate_sequence")
               + ", ?, ?)\n        "
         );
         Iterable folderKeys = allFolders.keySet();
         boolean unusedFlag = false;

         for (Object element$iv : folderKeys) {
            Pair $i$a$$use$MigrationScripts$get19to20Script$1$3 = (Pair)element$iv;
            long configurationSetId = ((Number)$i$a$$use$MigrationScripts$get19to20Script$1$3.component1()).longValue();
            String folderPath = (String)$i$a$$use$MigrationScripts$get19to20Script$1$3.component2();
            AutoCloseable insertStatementHandle = (AutoCloseable)stmtFactory.invoke(insertStatement);
            Throwable insertPendingThrowable = null;

            try {
               PreparedStatement preparedStmt = (PreparedStatement)insertStatementHandle;
               MigrationScripts.access$getLOGGER$p().info("adding folder {}", folderPath);
               preparedStmt.setLong(1, configurationSetId);
               preparedStmt.setString(2, folderPath);
               preparedStmt.execute();
               Unit insertFolderUnit = Unit.INSTANCE;
            } catch (Throwable insertCaughtThrowable) {
               insertPendingThrowable = insertCaughtThrowable;
               throw insertCaughtThrowable;
            } finally {
               AutoCloseableKt.closeFinally(insertStatementHandle, insertPendingThrowable);
            }
         }

         String getFolderDbIdx = StringsKt.trimIndent(
            "\n          SELECT "
               + DatabaseObject._dbId.getName()
               + " \n          FROM configurationFolder \n          WHERE "
               + ChildObject._parentId.getName()
               + "=?\n            AND "
               + ConfigurationFolderData._path.getName()
               + "=?\n        "
         );
         AutoCloseable selectStatementHandle = (AutoCloseable)stmtFactory.invoke(getFolderDbIdx);
         Throwable selectPendingThrowable = null;

         try {
            PreparedStatement preparedStmt = (PreparedStatement)selectStatementHandle;
            int $i$a$$use$MigrationScripts$get19to20Script$1$3 = 0;
            Iterable $this$forEach$iv = allFolders.entrySet();

            for (Object element$iv : $this$forEach$iv) {
               Entry folderEntry = (Entry)element$iv;
               Pair it = (Pair)folderEntry.getKey();
               Set configurationIds = (Set)folderEntry.getValue();
               long configurationSetId = ((Number)it.component1()).longValue();
               String folderName = (String)it.component2();
               preparedStmt.setLong(1, configurationSetId);
               preparedStmt.setString(2, folderName);
               var queryResult = preparedStmt.executeQuery();
               Throwable updatePendingThrowable = null;

               try {
                  ResultSet folderIdResult = (ResultSet)queryResult;
                  folderIdResult.first();
                  long folderId = folderIdResult.getLong(1);
                  Iterable $this$forEach$ivx = configurationIds;

                  for (Object element$ivx : $this$forEach$ivx) {
                     long configurationId = ((Number)element$ivx).longValue();
                     stmt.addBatch(
                        StringsKt.trimIndent(
                           "\n              UPDATE Configuration \n              SET "
                              + ConfigurationData._folderId.getName()
                              + "="
                              + folderId
                              + " \n              WHERE "
                              + DatabaseObject._dbId.getName()
                              + "="
                              + configurationId
                              + "\n            "
                        )
                     );
                  }

                  stmt.executeBatch();
                  Unit updateConfigurationUnit = Unit.INSTANCE;
               } catch (Throwable updateCaughtThrowable) {
                  updatePendingThrowable = updateCaughtThrowable;
                  throw updateCaughtThrowable;
               } finally {
                  AutoCloseableKt.closeFinally(queryResult, updatePendingThrowable);
               }
            }

            Unit selectFolderDbUnit = Unit.INSTANCE;
         } catch (Throwable selectCaughtThrowable) {
            selectPendingThrowable = selectCaughtThrowable;
            throw selectCaughtThrowable;
         } finally {
            AutoCloseableKt.closeFinally(selectStatementHandle, selectPendingThrowable);
         }

         migrationScripts = MigrationScripts.INSTANCE;
         column = ConfigurationData._folder;
         Intrinsics.checkNotNullExpressionValue(ConfigurationData._folder, "_folder");
         stmt.execute(MigrationScripts.access$deleteColumn(migrationScripts, dialect, "Configuration", column));
      }

      private static final Set<Long> invoke$lambda$2$lambda$1$lambda$0(Pair<Long, String> it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return new LinkedHashSet<>();
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1, Object p2, Object p3) {
         this.invoke((Function1)p1, (Statement)p2, (Dialect)p3);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0002\b\n",
      d2 = {
            "<anonymous>",
            "",
            "<anonymous parameter 0>",
            "Lkotlin/Function1;",
            "",
            "Ljava/sql/PreparedStatement;",
            "stmt",
            "Ljava/sql/Statement;",
            "dialect",
            "Lorg/hibernate/dialect/Dialect;",
            "invoke"
      }
   )
   static final class get4to5Script$1
      extends Lambda
      implements Function3 {
      public static final MigrationScripts.get4to5Script$1 INSTANCE = new MigrationScripts.get4to5Script$1();

      get4to5Script$1() {
         super(3);
      }

      public final void invoke(@NotNull Function1<? super String, ? extends PreparedStatement> stmtFactory, @NotNull Statement stmt, @NotNull Dialect dialect) {
         Intrinsics.checkNotNullParameter(stmtFactory, "<anonymous parameter 0>");
         Intrinsics.checkNotNullParameter(stmt, "stmt");
         Intrinsics.checkNotNullParameter(dialect, "dialect");

         try {
            this.invokeSql(stmtFactory, stmt, dialect);
         } catch (SQLException $e) {
            throw MigrationScripts.<RuntimeException>$sneakyThrow($e);
         }
      }

      // Das Kotlin-Original kennt keine geprüften Ausnahmen: der Rumpf steht deshalb unverändert hier,
      // die SQLException wird im sichtbaren invoke per sneakyThrow unverändert weitergereicht.
      private final void invokeSql(@NotNull Function1<? super String, ? extends PreparedStatement> stmtFactory, @NotNull Statement stmt, @NotNull Dialect dialect) throws SQLException {
         String[] maxId = new String[]{
            "absconfigdata",
            "assistmode",
            "assistmodedata",
            "assistmodereference",
            "bootloader",
            "brakediskfront",
            "brand",
            "branddata$branddeletion",
            "calibrationtype",
            "category",
            "compatibility",
            "configuration",
            "configurationdata$configurationdeletion",
            "configurationset",
            "descriptioni18n",
            "firmware",
            "frontbrakediskcaliper",
            "gear",
            "itemnumber",
            "namei18n",
            "product",
            "productioncontainerdata",
            "productioncontainerfile",
            "speedregion",
            "systemtype",
            "wheelcircumferencefrontrange",
            "wheelcircumferencerearrange"
         };
         Set<String> tables = SetsKt.<String>setOf(maxId);
         int maxIdx = 0;
         int maxDbId = 1;

         for (String table : tables) {
            var queryResult = stmt.executeQuery("SELECT max(" + DatabaseObject._dbId.getName() + ") FROM " + table);
            Throwable s = null;

            try {
               ResultSet maximum = (ResultSet)queryResult;
               maximum.first();
               maxDbId = Math.max(maxDbId, maximum.getInt(1));
               Unit unit = Unit.INSTANCE;
            } catch (Throwable throwable) {
               s = throwable;
               throw throwable;
            } finally {
               AutoCloseableKt.closeFinally(queryResult, s);
            }
         }

         String[] sequenceStatementsRaw = dialect.getSequenceSupport().getCreateSequenceStrings("hibernate_sequence", maxDbId + 1, 1);
         Intrinsics.checkNotNullExpressionValue(sequenceStatementsRaw, "dialect.sequenceSupport.\u2026_sequence\", maxId + 1, 1)");
         String[] sequenceStatements = sequenceStatementsRaw;
         int index = 0;

         for (int length = sequenceStatements.length; index < length; index++) {
            String s = sequenceStatements[index];
            stmt.execute(s);
         }
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1, Object p2, Object p3) {
         this.invoke((Function1)p1, (Statement)p2, (Dialect)p3);
         return Unit.INSTANCE;
      }
   }
}
