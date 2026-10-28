package com.bosch.ebike.diagnostic.domain.persistence.database;

import java.util.Objects;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracked;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DeletionTracker;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Field;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.GetOrCreateArgs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.DeletedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.NoValue;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.UnmanagedClass;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.UpdatedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Delete;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.DeleteById;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetAll;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetById;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetByIdAndTransform;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetChildren;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetDeleted;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetIds;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetModified;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetNew;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetOrCreate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetStatisticWithCustomQuery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWhereEquals;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWithCustomQuery;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.GetWithCustomQueryNoChecksum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Migrate;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Put;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Methods.Update;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.LocalDatabasePath;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.DbConf;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.InitializationErrors;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ThrowingFunction;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Forbidden;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InitializationError;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseDialect;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.credentialmanager.CredentialManager;
import com.bosch.ebike.diagnostic.domain.credentialmanager.Credentials;
import com.bosch.ebike.diagnostic.domain.persistence.database.backup.LocalDbBackupManager;
import com.bosch.ebike.diagnostic.domain.persistence.database.connector.HibernateConnector;
import com.bosch.ebike.diagnostic.domain.persistence.database.migration.ConnectionMode;
import com.bosch.ebike.diagnostic.domain.persistence.database.migration.DatabaseMigrator;
import com.bosch.ebike.diagnostic.domain.persistence.database.migration.MigrationMode;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.query.criteria.JpaCriteriaDelete;
import org.hibernate.query.criteria.JpaCriteriaQuery;
import org.hibernate.query.criteria.JpaPath;
import org.hibernate.query.criteria.JpaRoot;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DatabaseParticipant extends AbstractParticipant {
   public static Method<Pair<DbConf, Credentials>, Boolean> TestDbConnection = new Method<Pair<DbConf, Credentials>, Boolean>() {
      @NotNull
      @Override
      public URI getBaseAddress() {
         return Database.INSTANCE.getAddress();
      }
   };
   protected static final Logger LOGGER = LoggerFactory.getLogger(DatabaseParticipant.class);
   public static final String DATABASE_CREDENTIALS_ID = "22888d7e-1d0c-4a2e-b3b8-995d251b9bd2";
   @Inject
   protected Settings settings;
   @Inject
   protected CredentialManager credentialManager;
   @Inject
   protected LocalDbBackupManager backupManager;
   @Inject
   protected HibernateConnector.Factory connectorFactory;
   public HibernateConnector mainConnector;
   @Inject
   @Named("DatabaseConfiguration_Main")
   protected DatabaseConfiguration databaseConfiguration;
   @Inject
   private DatabaseMigrator.Factory databaseMigratorFactory;
   private DatabaseMigrator databaseMigrator;
   @Nullable
   private Credentials creds;

   public static <T extends DatabaseObject> Either<ErrorResult, T> checkChecksum(T obj, boolean skipCheck) {
      Long storedChecksum = obj.getDbChecksum();
      return skipCheck || storedChecksum != null && obj.checkChecksum(storedChecksum) ? Either.right(obj) : Either.left(new Forbidden("Manipulated object!"));
   }

   public DatabaseParticipant() {
      super(Database.INSTANCE, List.of());
   }

   @Override
   protected void doInit() {
      this.afterInitialization(Filesystem.INSTANCE, this::initDb);
      this.registerMethodWrapped(TestDbConnection, this::testDbConnection);
      this.registerMethod(Migrate.INSTANCE, this::migrate);
      this.registerMethod(GetIds.INSTANCE, this::getIds);
      this.registerMethod(Put.INSTANCE, this::put);
      this.registerMethod(Delete.INSTANCE, this::delete);
      this.registerMethod(GetStatisticWithCustomQuery.INSTANCE, this::getStatisticWithCustomQuery);
      this.databaseConfiguration.getDbClasses().forEach(this::registerMethods);
      this.databaseConfiguration.getDbChildClasses().forEach(this::registerGetChildren);
      this.registerGetDeleted();
   }

   private void registerGetDeleted() {
      this.databaseConfiguration.getDeletionTrackedClasses().forEach(clazz -> this.registerGetDeleted((Class)clazz));
   }

   @Override
   public void shutdown() {
      super.shutdown();
      if (this.mainConnector != null) {
         this.mainConnector.shutdown();
      }
   }

   protected DbConf getDbConfig(boolean useServer) {
      String path;
      DatabaseDialect dialect;
      if (useServer) {
         path = this.settings.get(Setting.DatabaseUrl);
         dialect = this.settings.get(Setting.DatabaseDialect);
      } else {
         path = this.bus.rpcSync(LocalDatabasePath.INSTANCE).orElse(null);
         dialect = DatabaseDialect.H2_DIALECT;
      }

      return Strings.isNullOrEmpty(path) ? null : new DbConf(path, dialect == null ? DatabaseDialect.H2_DIALECT : dialect);
   }

   @Nullable
   public Credentials getCreds(boolean useServer) {
      if (useServer) {
         String unsafeCleartextUsername = this.settings.get(Setting.DatabaseCleartextUsername);
         String unsafeCleartextPassword = this.settings.get(Setting.DatabaseCleartextPassword);
         if (Strings.isNullOrEmpty(unsafeCleartextUsername) && Strings.isNullOrEmpty(unsafeCleartextPassword)) {
            return this.credentialManager.getCredentialsByName("22888d7e-1d0c-4a2e-b3b8-995d251b9bd2");
         }

         Credentials cred = new Credentials();
         cred.setUsername(unsafeCleartextUsername);
         cred.setPassword(unsafeCleartextPassword == null ? new char[0] : unsafeCleartextPassword.toCharArray());
         return cred;
      } else {
         return null;
      }
   }

   protected void initDb() {
      LOGGER.trace("initDb()");
      Boolean useServer = this.settings.get(Setting.DatabaseUseOwnServer);
      DbConf dbConf = this.getDbConfig(useServer);
      this.creds = this.getCreds(useServer);
      if (dbConf == null) {
         this.addInitError(Errors.getInvalidConfiguration());
      } else {
         this.mainConnector = this.connectorFactory.get(dbConf, this.creds, this.databaseConfiguration.getDbClasses());
         this.databaseMigrator = this.databaseMigratorFactory.get(dbConf, this.creds);

         try {
            MigrationMode migrationMode = this.databaseMigrator.checkSchemaVersion();
            this.tryToConnectAndManageBackups(migrationMode, dbConf, useServer);
         } catch (Throwable e) {
            LOGGER.error(e.getMessage(), e);
            this.shutdown();
            this.addInitError(new ExceptionThrown(e));
         }
      }
   }

   protected void tryToConnectAndManageBackups(MigrationMode migrationMode, DbConf dbConf, Boolean useServer) {
      Object selector = Objects.requireNonNull(migrationMode);
      if (selector instanceof MigrationMode.AllOk) {
         MigrationMode.AllOk m = (MigrationMode.AllOk)selector;
         if (!useServer) {
            this.backupManager.checkAndCreateBackup(dbConf, this.creds);
         }

         this.mainConnector.connectToDatabase(m.getMode().getModeName());
         if (!useServer) {
            this.backupManager.autoDeleteOldBackups();
         }
      } else if (selector instanceof MigrationMode.MigrationNeeded) {
         this.addInitError(Errors.getMigrationNeeded());
      } else if (selector instanceof MigrationMode.BdpUpgradeNeeded) {
         this.addInitError(Errors.getBdpUpgradeNeeded());
      } else {
         this.addInitError(new InitializationError("Unexpected schema migration value : " + migrationMode));
      }
   }

   private void addInitError(ErrorResult e) {
      this.modify(new InitializationErrors(Database.INSTANCE), es -> {
         es.add(e);
         return es;
      });
   }

   public Either<ErrorResult, Unit> migrate(Unit unit) {
      Either<ErrorResult, Unit> either = this.databaseMigrator
         .migrate()
         .andThen(
            migrationInformation -> {
               try {
                  this.mainConnector.connectToDatabase(ConnectionMode.VALIDATE.getModeName());
                  Set<Class<? extends DatabaseObject>> classesToRecalculateChecksumFor = migrationInformation.getMigratedClasses();
                  return classesToRecalculateChecksumFor.stream()
                     .<Supplier<Either<ErrorResult, Unit>>>map(clazz -> () -> this.recalculateChecksums((Class<? extends DatabaseObject>)clazz))
                     .collect(EitherUtils.chainCollect(Unit.INSTANCE));
               } catch (Exception e) {
                  LOGGER.error("Error migrating!", e);
                  this.shutdown();
                  return Either.left(new ExceptionThrown(e));
               }
            }
         );
      LOGGER.trace("migrate() -> '{}'", either);
      return either;
   }

   private <T extends DatabaseObject> Either<ErrorResult, Unit> recalculateChecksums(Class<T> clazz) {
      AtomicInteger count = new AtomicInteger();
      return this.withSessionInTransaction(session -> {
         JpaCriteriaQuery<T> query = session.getCriteriaBuilder().createQuery(clazz);
         JpaRoot<T> root = query.from(clazz);
         query.select(root);
         session.createQuery(query).stream().forEach(it -> {
            it.setDbChecksum(it.generateChecksum());
            session.save(it);
            if (count.incrementAndGet() % 20 == 0) {
               session.flush();
               session.clear();
            }
         });
         return Either.right(Unit.INSTANCE);
      });
   }

   public boolean testDbConnection(Pair<? extends DbConf, ? extends Credentials> configAndDatabaseJdbcPathUsernamePassword) {
      boolean isOk = this.testDbConnection(configAndDatabaseJdbcPathUsernamePassword.getFirst(), configAndDatabaseJdbcPathUsernamePassword.getSecond());
      LOGGER.trace("testDbConnection() -> '{}'", isOk);
      return isOk;
   }

   public boolean testDbConnection(DbConf config, Credentials databaseJdbcPathUsernamePassword) {
      return this.databaseMigratorFactory.get(config, databaseJdbcPathUsernamePassword).doConnectionTest();
   }

   private <T extends DatabaseObject> void registerMethods(Class<T> clazz) {
      this.registerUpdate(clazz);
      this.registerGetAll(clazz);
      this.registerGetById(clazz);
      this.registerGetWhereEquals(clazz);
      this.registerGetWithCustomQuery(clazz);
      this.registerDeleteById(clazz);
      this.registerGetNew(clazz);
      this.registerGetModified(clazz);
      this.registerGetOrCreate(clazz);
   }

   private <T extends DatabaseObject> void registerUpdate(Class<T> clazz) {
      this.registerMethod(new Update<>(clazz), this::update);
   }

   private <T extends DatabaseObject> void registerGetAll(Class<T> clazz) {
      this.registerMethod(new GetAll<>(clazz), unit -> this.getAll(clazz));
   }

   private <T extends DatabaseObject> void registerGetById(Class<T> clazz) {
      this.registerMethod(new GetById<>(clazz), id -> this.getByIdAndTransform(clazz, id, Either::right));
      this.registerMethod(
         new GetByIdAndTransform<>(clazz), idAndFun -> this.getByIdAndTransform(clazz, (Long)idAndFun.getFirst(), (Function)idAndFun.getSecond())
      );
   }

   private <T extends DatabaseObject> void registerDeleteById(Class<T> clazz) {
      this.registerMethod(new DeleteById<>(clazz), id -> this.deleteById(clazz, id));
   }

   private <T extends DatabaseObject> void registerGetNew(Class<T> clazz) {
      this.registerMethod(new GetNew<>(clazz), sinceWhen -> this.getNew(clazz, sinceWhen));
   }

   private <T extends DatabaseObject> void registerGetModified(Class<T> clazz) {
      this.registerMethod(new GetModified<>(clazz), sinceWhen -> this.getModified(clazz, sinceWhen));
   }

   private <T extends DatabaseObject> void registerGetOrCreate(Class<T> clazz) {
      this.registerMethod(new GetOrCreate<>(clazz), args -> this.getOrCreate(clazz, (GetOrCreateArgs<T>)args));
   }

   private <T extends DatabaseObject> void registerGetWhereEquals(Class<T> clazz) {
      this.registerMethod(new GetWhereEquals<>(clazz), fieldAndValue -> this.getByField(clazz, fieldAndValue.getField(), fieldAndValue.getValue()));
   }

   private <T extends DatabaseObject> void registerGetWithCustomQuery(Class<T> clazz) {
      this.registerMethod(
         new GetWithCustomQuery<>(clazz),
         f -> this.getWithCustomQuery(
            clazz, false, (Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>>)f
         )
      );
      this.registerMethod(
         new GetWithCustomQueryNoChecksum<>(clazz),
         f -> this.getWithCustomQuery(
            clazz, true, (Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>>)f
         )
      );
   }

   private <T extends ChildObject> void registerGetChildren(Class<T> clazz) {
      this.registerMethod(new GetChildren<>(clazz), id -> this.getChildren(clazz, id));
   }

   private <T extends DatabaseObject & DeletionTracked<?>> void registerGetDeleted(Class<T> clazz) {
      this.registerMethod(new GetDeleted<>(clazz), sinceWhen -> this.getDeleted(clazz, sinceWhen));
   }

   public <T extends ChildObject> Either<ErrorResult, List<T>> getChildren(Class<T> clazz, Long parentId) {
      if (!this.databaseConfiguration.getDbClasses().contains(clazz)) {
         return Either.left(new UnmanagedClass(clazz));
      }

      Either<ErrorResult, List<T>> either = this.withSessionInTransaction(
         session -> {
            HibernateCriteriaBuilder builder = session.getCriteriaBuilder();
            JpaCriteriaQuery<T> query = builder.createQuery(clazz);
            JpaRoot<T> root = query.from(clazz);
            query.select(root);
            query.where(builder.equal(root.get("parentId"), parentId));
            return session.createQuery(query)
               .getResultStream()
               .map(e -> Hibernate.unproxy(e, clazz))
               .map(obj -> checkChecksum(obj, Database.skipDbIntegrityCheck(this.settings)))
               .collect(EitherUtils.listCollectDirect());
         }
      );
      LOGGER.trace("getChildren('{}', '{}') -> '{}'", clazz.getSimpleName(), parentId, either);
      return either;
   }

   public Either<ErrorResult, List<? extends Long>> getIds(Class<? extends DatabaseObject> clazz) {
      if (!this.databaseConfiguration.getDbClasses().contains(clazz)) {
         return Either.left(new UnmanagedClass(clazz));
      }

      Either<ErrorResult, List<? extends Long>> either = this.withSessionInTransaction(session -> {
         JpaCriteriaQuery<Long> query = session.getCriteriaBuilder().createQuery(Long.class);
         JpaRoot<? extends DatabaseObject> root = query.from(clazz);
         JpaPath<Long> idQuery = root.get(DatabaseObject._dbId.getName());
         query.select(idQuery);
         return Either.right(session.createQuery(query).getResultList());
      });
      LOGGER.trace("getIds('{}') -> '{}'", clazz.getSimpleName(), either);
      return either;
   }

   public Either<ErrorResult, Long> put(DatabaseObject obj) {
      return this.withSessionInTransaction(session -> this.put(session, obj));
   }

   @NotNull
   private Either<ErrorResult, Long> put(Session session, DatabaseObject obj) {
      if (!this.databaseConfiguration.getDbClasses().contains(obj.getClass())) {
         return Either.left(new UnmanagedClass(obj.getClass()));
      }

      if (obj.getDbChecksum() != null && !Database.skipDbIntegrityCheck(this.settings) && !obj.checkChecksum(obj.getDbChecksum())) {
         return Either.left(new Forbidden("Manipulated object!"));
      }

      obj.setDbChecksum(obj.generateChecksum());
      obj.getAllChildren().forEach(it -> it.setDbChecksum(it.generateChecksum()));
      return obj.getDbChecksum() == null ? Either.left(new Forbidden("Object without checksum!")) : this.internalPutWithSession(session, obj);
   }

   @NotNull
   private Either<ErrorResult, Long> internalPutWithSession(Session session, DatabaseObject obj) {
      session.save(obj);
      obj.getAllChildren().forEach(it -> {
         if (it instanceof ChildObject childObject) {
            childObject.setParentId(obj.getDbId());
            session.save(it);
         }
      });
      LOGGER.info("Created: {} {} ({})", obj.getDbId(), obj.getClass().getSimpleName(), obj);
      return Either.right(obj.getDbId());
   }

   public Either<ErrorResult, Unit> delete(DatabaseObject obj) {
      if (!this.databaseConfiguration.getDbClasses().contains(obj.getClass())) {
         return Either.left(new UnmanagedClass(obj.getClass()));
      }

      Either<ErrorResult, Unit> either = this.withSessionInTransaction(session -> this.prepareForModification(session, obj).sequence(() -> {
         session.delete(obj);
         LOGGER.info("Deleted: {} {} ({})", obj.getDbId(), obj.getClass().getSimpleName(), obj);
         if (obj instanceof DeletionTracked) {
            Class<? extends DeletionTracker> trackerCls = ((DeletionTracked)obj).getTrackerClass();
            return this.bookkeepDelete(session, obj.getDbId(), trackerCls);
         } else {
            return Either.right(Unit.INSTANCE);
         }
      }));
      LOGGER.trace("delete('{}') -> '{}'", obj, either);
      return either;
   }

   private Either<ErrorResult, Unit> prepareForModification(Session session, DatabaseObject obj) {
      DatabaseObject oldObj = session.get((Class<DatabaseObject>)obj.getClass(), obj.getDbId());
      if (oldObj == null) {
         if (obj instanceof DeletionTracked) {
            Class<DeletionTracker> deletionTracker = this.getDeletionTrackerClass(obj.getClass());
            Either<ErrorResult, List<DeletionTracker>> objWasDeleted = this.getWithCustomQuery(deletionTracker, true, (criteriaBuilder, q, em) -> {
               Root<DeletionTracker> root = q.from(deletionTracker);
               return q.where(criteriaBuilder.equal(root.get(DeletionTracker._deletedId.getName()), obj.getDbId()));
            });
            if (!objWasDeleted.isLeft() && !objWasDeleted.getRight().isEmpty()) {
               return Either.left(DeletedBySomeoneElse.INSTANCE);
            }

            LOGGER.error("Updating a non-existing object");
            return Either.left(InvalidArgument.INSTANCE);
         } else {
            LOGGER.error("Updating a non-existing object");
            return Either.left(InvalidArgument.INSTANCE);
         }
      } else if (oldObj.getModified() == null || obj.getModified() != null && !oldObj.getModified().after(obj.getModified())) {
         session.evict(oldObj);
         return Either.right(Unit.INSTANCE);
      } else {
         return Either.left(new UpdatedBySomeoneElse(oldObj));
      }
   }

   private Either<ErrorResult, Unit> bookkeepDelete(Session session, Long id, Class<? extends DeletionTracker> trackerCls) {
      try {
         DeletionTracker tracker = trackerCls.getDeclaredConstructor().newInstance();
         tracker.setDeletedId(id);
         tracker.setDbChecksum(tracker.generateChecksum());
         return this.internalPutWithSession(session, tracker).discard().observeLeft(EitherUtils.log(LOGGER));
      } catch (InstantiationException | NoSuchMethodException | InvocationTargetException | IllegalAccessException e) {
         LOGGER.error(e.getMessage(), e);
         return Either.left(new ExceptionThrown(e));
      }
   }

   public <T extends DatabaseObject> Either<ErrorResult, T> update(T obj) {
      if (!this.databaseConfiguration.getDbClasses().contains(obj.getClass())) {
         return Either.left(new UnmanagedClass(obj.getClass()));
      }

      Either<ErrorResult, T> either = this.withSessionInTransaction(session -> this.prepareForModification(session, obj).sequence(() -> {
         obj.setDbChecksum(obj.generateChecksum());
         session.update(obj);
         obj.getAllChildren().forEach(it -> {
            it.setDbChecksum(it.generateChecksum());
            if (it instanceof ChildObject) {
               ((ChildObject)it).setParentId(obj.getDbId());
            }

            session.update(it);
         });
         return Either.right(obj);
      }));
      LOGGER.trace("update('{}') -> '{}'", obj, either);
      return either;
   }

   public <T extends DatabaseObject> Either<ErrorResult, List<T>> getAll(Class<T> clazz) {
      return !this.databaseConfiguration.getDbClasses().contains(clazz)
         ? Either.left(new UnmanagedClass(clazz))
         : this.withSessionInTransaction(
            session -> {
               JpaCriteriaQuery<T> query = session.getCriteriaBuilder().createQuery(clazz);
               JpaRoot<T> root = query.from(clazz);
               query.select(root);
               Query<T> typedQuery = session.createQuery(query);
               return typedQuery.getResultStream()
                  .map(e -> Hibernate.unproxy(e, clazz))
                  .map(obj -> checkChecksum(obj, Database.skipDbIntegrityCheck(this.settings)))
                  .collect(EitherUtils.listCollectDirect());
            }
         );
   }

   public <T extends DatabaseObject, R> Either<ErrorResult, R> getByIdAndTransform(Class<T> clazz, Long id, Function<T, Either<ErrorResult, R>> transformer) {
      if (!this.databaseConfiguration.getDbClasses().contains(clazz)) {
         return Either.left(new UnmanagedClass(clazz));
      }

      Either<ErrorResult, R> either = this.withSessionInTransaction(
         session -> {
            T obj = session.get(clazz, id);
            return obj == null
               ? Either.left(NoValue.INSTANCE)
               : Either.<ErrorResult, T>right(Hibernate.unproxy(obj, clazz))
                  .andThen(o -> checkChecksum(o, Database.skipDbIntegrityCheck(this.settings)))
                  .andThen(transformer);
         }
      );
      LOGGER.trace("getById('{}', '{}') -> '{}'", clazz.getSimpleName(), id, either);
      return either;
   }

   public <T extends DatabaseObject> Either<ErrorResult, Unit> deleteById(Class<T> clazz, Long id) {
      if (!this.databaseConfiguration.getDbClasses().contains(clazz)) {
         return Either.left(new UnmanagedClass(clazz));
      }

      Either<ErrorResult, Unit> either = this.withSessionInTransaction(session -> {
         HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
         JpaCriteriaDelete<T> query = criteriaBuilder.createCriteriaDelete(clazz);
         Root<T> root = query.from(clazz);
         query.where(criteriaBuilder.equal(root.get(DatabaseObject._dbId.getName()), id));
         session.createQuery(query).executeUpdate();
         LOGGER.info("Deleted: {} {} (<deleted by ID>)", id, clazz.getSimpleName());
         if (DeletionTracked.class.isAssignableFrom(clazz)) {
            Class<DeletionTracker> trackerCls = this.getDeletionTrackerClass(clazz);
            if (trackerCls != null) {
               return this.bookkeepDelete(session, id, trackerCls);
            }
         }

         return Either.right(Unit.INSTANCE);
      });
      LOGGER.trace("deleteById('{}', '{}') -> '{}'", clazz.getSimpleName(), id, either);
      return either;
   }

   public <T extends DatabaseObject, V> Either<ErrorResult, List<T>> getByField(Class<T> clazz, Field<T, V> field, V value) {
      Either<ErrorResult, List<T>> either = this.getWithCustomQuery(clazz, false, (criteriaBuilder, q, em) -> {
         Root<T> root = q.from(clazz);
         return q.where(criteriaBuilder.equal(root.get(field.getName()), value));
      });
      LOGGER.trace("getByField('{}', '{}', '{}') -> '{}'", clazz.getSimpleName(), field.getName(), value, either);
      return either;
   }

   public <T extends DatabaseObject> Either<ErrorResult, List<T>> getWithCustomQuery(
      Class<T> clazz, boolean skipCheck, Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>> f
   ) {
      return !this.databaseConfiguration.getDbClasses().contains(clazz)
         ? Either.left(new UnmanagedClass(clazz))
         : this.withSessionInTransaction(session -> this.getWithCustomQuery(clazz, skipCheck, f, session));
   }

   public <T extends DatabaseObject> Either<ErrorResult, List<T>> getWithCustomQuery(
      Class<T> clazz,
      boolean skipCheck,
      Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>> f,
      Session session
   ) {
      HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
      CriteriaQuery<T> query = criteriaBuilder.createQuery(clazz);
      query = (CriteriaQuery<T>)f.invoke(criteriaBuilder, query, session);
      Either<ErrorResult, List<T>> either = session.createQuery(query)
         .getResultStream()
         .map(e -> Hibernate.unproxy(e, clazz))
         .map(obj -> checkChecksum(obj, skipCheck || Database.skipDbIntegrityCheck(this.settings)))
         .collect(EitherUtils.listCollectDirect());
      LOGGER.trace("getWithCustomQuery('{}') -> '{}'", clazz.getSimpleName(), either);
      return either;
   }

   public Either<ErrorResult, Long> getStatisticWithCustomQuery(Function2<? super CriteriaBuilder, ? super EntityManager, ? extends CriteriaQuery<Long>> f) {
      return this.withSessionInTransaction(session -> {
         HibernateCriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
         return Either.right(session.createQuery((CriteriaQuery<Long>)f.invoke(criteriaBuilder, session)).getSingleResult());
      });
   }

   public <T> Either<ErrorResult, T> withSessionInTransaction(ThrowingFunction<Session, Either<ErrorResult, T>> f) {
      Transaction transaction = null;
      if (this.mainConnector != null && this.mainConnector.hasSessionFactory()) {
         try (Session session = this.mainConnector.openSession()) {
            Transaction t = transaction = session.beginTransaction();
            Either<ErrorResult, T> result = f.apply(session);
            result.handle(onError -> t.rollback(), onSuccess -> t.commit());
            return result;
         } catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
            if (transaction != null && transaction.getStatus().canRollback()) {
               transaction.rollback();
            }

            return Either.left(new ExceptionThrown(e));
         }
      } else {
         return Either.left(Errors.getNoSessionFactory());
      }
   }

   public <T extends DatabaseObject> Either<ErrorResult, List<T>> getNew(Class<T> clazz, Instant sinceWhen) {
      Either<ErrorResult, List<T>> either = this.getWithCustomQuery(clazz, false, (builder, q, em) -> {
         Root<T> root = q.from(clazz);
         q.select(root);
         return q.where(builder.greaterThanOrEqualTo(root.get(DatabaseObject._created.getName()), Timestamp.from(sinceWhen)));
      });
      LOGGER.trace("getNew('{}', '{}') -> '{}'", clazz.getSimpleName(), sinceWhen, either);
      return either;
   }

   public <T extends DatabaseObject> Either<ErrorResult, List<T>> getModified(Class<T> clazz, Instant sinceWhen) {
      Either<ErrorResult, List<T>> either = this.getWithCustomQuery(clazz, false, (builder, q, em) -> {
         Root<T> root = q.from(clazz);
         q.select(root);
         return q.where(builder.greaterThanOrEqualTo(root.get(DatabaseObject._modified.getName()), Timestamp.from(sinceWhen)));
      });
      LOGGER.trace("getModified('{}', '{}') -> '{}'", clazz.getSimpleName(), sinceWhen, either);
      return either;
   }

   public <T extends DatabaseObject> Either<ErrorResult, Pair<? extends Boolean, ? extends T>> getOrCreate(Class<T> clazz, GetOrCreateArgs<T> args) {
      return this.withSessionInTransaction(session -> this.getWithCustomQuery(clazz, args.getSkipChecksumCheck(), args.getQuery(), session).andThen(ts -> {
         if (ts.isEmpty()) {
            T newInstance = args.getSupplier().invoke();
            return this.put(session, newInstance).mapRight(it -> new Pair<>(false, newInstance));
         } else {
            return ts.size() == 1 ? Either.right(new Pair<>(true, ts.stream().findAny().get())) : Either.left(new ErrorMessage("more than one result!"));
         }
      }));
   }

   private <T extends DatabaseObject> Class<DeletionTracker> getDeletionTrackerClass(Class<T> clazz) {
      if (!DeletionTracked.class.isAssignableFrom(clazz)) {
         return null;
      }

      try {
         DeletionTracked<DeletionTracker> obj = (DeletionTracked<DeletionTracker>)clazz.getDeclaredConstructor().newInstance();
         return obj.getTrackerClass();
      } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
         LOGGER.error(e.getMessage(), e);
         return null;
      }
   }

   public <T extends DatabaseObject & DeletionTracked<?>> Either<ErrorResult, List<DeletionTracker>> getDeleted(Class<T> clazz, Instant sinceWhen) {
      Class<DeletionTracker> deletionTrackerClass = this.getDeletionTrackerClass(clazz);
      if (deletionTrackerClass == null) {
         return Either.left(InvalidArgument.INSTANCE);
      }

      Either<ErrorResult, List<DeletionTracker>> either = this.getNew(deletionTrackerClass, sinceWhen);
      LOGGER.trace("getDeleted('{}', '{}') -> '{}'", clazz.getSimpleName(), sinceWhen, either);
      return either;
   }
}
