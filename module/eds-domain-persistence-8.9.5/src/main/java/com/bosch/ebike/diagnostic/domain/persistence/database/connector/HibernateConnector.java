package com.bosch.ebike.diagnostic.domain.persistence.database.connector;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.DbConf;
import com.bosch.ebike.diagnostic.common.common.Initializable;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 /2\u00020\u0001:\u0002/0B=\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0001\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t\u00a2\u0006\u0002\u0010\fJ\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020*J\b\u0010+\u001a\u00020&H\u0016J\u0006\u0010,\u001a\u00020-J\b\u0010.\u001a\u00020&H\u0016R\u0014\u0010\r\u001a\u00020\u000eX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001f\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0084\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/persistence/database/connector/HibernateConnector;",
         "Lcom/bosch/ebike/diagnostic/common/common/Initializable;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "dbConf",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
         "creds",
         "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "dbClasses",
         "",
         "Ljava/lang/Class;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;Ljava/util/Set;)V",
         "configuration",
         "Lorg/hibernate/cfg/Configuration;",
         "getConfiguration",
         "()Lorg/hibernate/cfg/Configuration;",
         "getCreds",
         "()Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
         "getDbClasses",
         "()Ljava/util/Set;",
         "getDbConf",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
         "serviceRegistry",
         "Lorg/hibernate/service/ServiceRegistry;",
         "getServiceRegistry",
         "()Lorg/hibernate/service/ServiceRegistry;",
         "setServiceRegistry",
         "(Lorg/hibernate/service/ServiceRegistry;)V",
         "sessionFactory",
         "Lorg/hibernate/SessionFactory;",
         "getSessionFactory",
         "()Lorg/hibernate/SessionFactory;",
         "setSessionFactory",
         "(Lorg/hibernate/SessionFactory;)V",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "connectToDatabase",
         "",
         "autoMode",
         "",
         "hasSessionFactory",
         "",
         "init",
         "openSession",
         "Lorg/hibernate/Session;",
         "shutdown",
         "Companion",
         "Factory",
         "eds-domain-persistence"
   }
)
public final class HibernateConnector implements Initializable {
   @NotNull
   public static final HibernateConnector.Companion Companion = new HibernateConnector.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final DbConf dbConf;
   @Nullable
   private final Credentials creds;
   @NotNull
   private final Set<Class<? extends DatabaseObject>> dbClasses;
   @Nullable
   private ServiceRegistry serviceRegistry;
   @Nullable
   private SessionFactory sessionFactory;
   @NotNull
   private final Configuration configuration;
   private static final Logger LOGGER = LoggerFactory.getLogger(HibernateConnector.class);

   @Inject
   public HibernateConnector(
      @NotNull Settings settings,
      @Assisted @NotNull DbConf dbConf,
      @Assisted @javax.annotation.Nullable @Nullable Credentials creds,
      @Assisted @NotNull Set<? extends Class<? extends DatabaseObject>> dbClasses
   ) {
      super();
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(dbConf, "dbConf");
      Intrinsics.checkNotNullParameter(dbClasses, "dbClasses");
      this.settings = settings;
      this.dbConf = dbConf;
      this.creds = creds;
      this.dbClasses = (Set)dbClasses;
      Configuration configurationValue = new Configuration().configure();
      Intrinsics.checkNotNullExpressionValue(configurationValue, "Configuration().configure()");
      this.configuration = configurationValue;
   }

   @NotNull
   public final Settings getSettings() {
      return this.settings;
   }

   @NotNull
   public final DbConf getDbConf() {
      return this.dbConf;
   }

   @Nullable
   public final Credentials getCreds() {
      return this.creds;
   }

   @NotNull
   public final Set<Class<? extends DatabaseObject>> getDbClasses() {
      return this.dbClasses;
   }

   @Nullable
   protected final ServiceRegistry getServiceRegistry() {
      return this.serviceRegistry;
   }

   protected final void setServiceRegistry(@Nullable ServiceRegistry $set$$$) {
      this.serviceRegistry = $set$$$;
   }

   @Nullable
   protected final SessionFactory getSessionFactory() {
      return this.sessionFactory;
   }

   protected final void setSessionFactory(@Nullable SessionFactory $set$$$) {
      this.sessionFactory = $set$$$;
   }

   @NotNull
   protected final Configuration getConfiguration() {
      return this.configuration;
   }

   @Override
   public void init() {
   }

   @Override
   public void shutdown() {
      try {
         if (this.sessionFactory != null) {
            this.sessionFactory.close();
         }
      } catch (Exception e) {
         LOGGER.error("Error shutting down", e);
      }

      if (this.serviceRegistry != null) {
         ServiceRegistry serviceRegistry = this.serviceRegistry;

         try {
            StandardServiceRegistryBuilder.destroy(serviceRegistry);
         } catch (Exception e) {
            LOGGER.error("Error shutting down", e);
         }
      }
   }

   public final void connectToDatabase(@NotNull String autoMode) {
      Intrinsics.checkNotNullParameter(autoMode, "autoMode");
      LOGGER.trace("connectToDatabase()");
      this.configuration
         .setProperty("hibernate.connection.driver_class", this.dbConf.getDriver())
         .setProperty("hibernate.dialect", this.dbConf.getDialect().getDialect().getClass().getName())
         .setProperty("hibernate.connection.url", this.dbConf.getJdbcPath())
         .setProperty("hibernate.hbm2ddl.auto", autoMode)
         .setProperty("hibernate.c3p0.timeout", String.valueOf(this.settings.get(Setting.DatabaseC3p0Timeout).intValue()));
      if (this.creds != null) {
         Configuration configurationValue = this.configuration.setProperty("hibernate.connection.username", this.creds.getUsername());
         char[] password = this.creds.getPassword();
         Intrinsics.checkNotNullExpressionValue(password, "creds.password");
         char[] sources = password;
         configurationValue.setProperty("hibernate.connection.password", new String(sources));
      }

      this.dbConf.getDialect().getParent().getAdditionalConfiguration().forEach(x$0 -> HibernateConnector.connectToDatabase$lambda$1(this, (Pair)x$0));
      this.serviceRegistry = new StandardServiceRegistryBuilder().configure().applySettings(this.configuration.getProperties()).build();
      MetadataSources sources = new MetadataSources(this.serviceRegistry);
      this.dbClasses.forEach(x$0 -> HibernateConnector.connectToDatabase$lambda$2(sources, (Class)x$0));
      this.sessionFactory = sources.buildMetadata().buildSessionFactory();
   }

   @NotNull
   public final Session openSession() {
      SessionFactory sessionFactoryValue = this.sessionFactory;
      Intrinsics.checkNotNull(this.sessionFactory);
      Session session = sessionFactoryValue.openSession();
      Intrinsics.checkNotNullExpressionValue(session, "sessionFactory!!.openSession()");
      return session;
   }

   public final boolean hasSessionFactory() {
      return this.sessionFactory != null;
   }

   private static final void connectToDatabase$lambda$1(HibernateConnector this$0, Pair configurationEntry) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(configurationEntry, "<name for destructuring parameter 0>");
      String first = (String)configurationEntry.component1();
      String second = (String)configurationEntry.component2();
      this$0.configuration.setProperty(first, second);
   }

   private static final void connectToDatabase$lambda$2(MetadataSources $sources, Class annotatedClass) {
      Intrinsics.checkNotNullParameter($sources, "$sources");
      $sources.addAnnotatedClass(annotatedClass);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/connector/HibernateConnector$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-persistence"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J2\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0014\u0010\b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n0\tH&\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/connector/HibernateConnector$Factory;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/domain/persistence/database/connector/HibernateConnector;",
            "dbConf",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/DbConf;",
            "creds",
            "Lcom/bosch/ebike/diagnostic/domain/credentialmanager/Credentials;",
            "dbClasses",
            "",
            "Ljava/lang/Class;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "eds-domain-persistence"
      }
   )
   public interface Factory {
      @NotNull
      HibernateConnector get(
         @NotNull DbConf dbConf, @javax.annotation.Nullable @Nullable Credentials creds, @NotNull Set<? extends Class<? extends DatabaseObject>> dbClasses
      );
   }
}
