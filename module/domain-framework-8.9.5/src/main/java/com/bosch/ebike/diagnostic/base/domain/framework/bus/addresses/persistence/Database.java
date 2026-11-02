package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InitializationError;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import java.net.URI;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "()V",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "skipDbIntegrityCheck",
         "",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "Errors",
         "GetOrCreateArgs",
         "Methods",
         "domain-framework"
   }
)
public final class Database extends AddressBook {
   @NotNull
   public static final Database INSTANCE = new Database();
   @NotNull
   private static final URI address = uri$init("/Database/");

   private Database() {
   }

   @NotNull
   @Override
   public URI getAddress() {
      return address;
   }

   @JvmStatic
   public static final boolean skipDbIntegrityCheck(@NotNull Settings settings) {
      Intrinsics.checkNotNullParameter(settings, "settings");
      return settings.get(Setting.DatabaseUseOwnServer) || settings.get(Setting.DatabaseDisableChecksumCheck);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00032\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0004\b\t\n\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "()V",
            "Companion",
            "DeletedBySomeoneElse",
            "NoValue",
            "UnmanagedClass",
            "UpdatedBySomeoneElse",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$DeletedBySomeoneElse;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$NoValue;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$UnmanagedClass;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$UpdatedBySomeoneElse;",
            "domain-framework"
      }
   )
   public abstract static sealed class Errors
      extends ErrorResult
      permits Database.Errors.DeletedBySomeoneElse,
      Database.Errors.NoValue,
      Database.Errors.UnmanagedClass,
      Database.Errors.UpdatedBySomeoneElse {
      @NotNull
      public static final Database.Errors.Companion Companion = new Database.Errors.Companion(null);
      @NotNull
      private static final InitializationError MigrationNeeded = new InitializationError("Migration needed, please backup your DB!");
      @NotNull
      private static final InitializationError BdpUpgradeNeeded = new InitializationError("This DB requires a newer BDP version, please upgrade the BDP!");
      @NotNull
      private static final InitializationError InvalidConfiguration = new InitializationError("Invalid database configuration!");
      @NotNull
      private static final InitializationError NoSessionFactory = new InitializationError("Session factory not initialized!");

      private Errors() {
      }

      @NotNull
      public static final InitializationError getMigrationNeeded() {
         return Companion.getMigrationNeeded();
      }

      @NotNull
      public static final InitializationError getBdpUpgradeNeeded() {
         return Companion.getBdpUpgradeNeeded();
      }

      @NotNull
      public static final InitializationError getInvalidConfiguration() {
         return Companion.getInvalidConfiguration();
      }

      @NotNull
      public static final InitializationError getNoSessionFactory() {
         return Companion.getNoSessionFactory();
      }

      public Errors(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      public static final InitializationError access$getMigrationNeeded$cp() {
         return MigrationNeeded;
      }

      public static final InitializationError access$getBdpUpgradeNeeded$cp() {
         return BdpUpgradeNeeded;
      }

      public static final InitializationError access$getInvalidConfiguration$cp() {
         return InvalidConfiguration;
      }

      public static final InitializationError access$getNoSessionFactory$cp() {
         return NoSessionFactory;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0007\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$Companion;",
               "",
               "()V",
               "BdpUpgradeNeeded",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$InitializationError;",
               "getBdpUpgradeNeeded$annotations",
               "getBdpUpgradeNeeded",
               "()Lcom/bosch/ebike/diagnostic/common/common/ErrorResult$InitializationError;",
               "InvalidConfiguration",
               "getInvalidConfiguration$annotations",
               "getInvalidConfiguration",
               "MigrationNeeded",
               "getMigrationNeeded$annotations",
               "getMigrationNeeded",
               "NoSessionFactory",
               "getNoSessionFactory$annotations",
               "getNoSessionFactory",
               "domain-framework"
         }
      )
      public static final class Companion {
         private Companion() {
         }

         @NotNull
         public final InitializationError getMigrationNeeded() {
            return Database.Errors.access$getMigrationNeeded$cp();
         }

         /** @deprecated */
         @JvmStatic
         public static void getMigrationNeeded$annotations() {
         }

         @NotNull
         public final InitializationError getBdpUpgradeNeeded() {
            return Database.Errors.access$getBdpUpgradeNeeded$cp();
         }

         /** @deprecated */
         @JvmStatic
         public static void getBdpUpgradeNeeded$annotations() {
         }

         @NotNull
         public final InitializationError getInvalidConfiguration() {
            return Database.Errors.access$getInvalidConfiguration$cp();
         }

         /** @deprecated */
         @JvmStatic
         public static void getInvalidConfiguration$annotations() {
         }

         @NotNull
         public final InitializationError getNoSessionFactory() {
            return Database.Errors.access$getNoSessionFactory$cp();
         }

         /** @deprecated */
         @JvmStatic
         public static void getNoSessionFactory$annotations() {
         }

         public Companion(DefaultConstructorMarker $constructor_marker) {
            this();
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$DeletedBySomeoneElse;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class DeletedBySomeoneElse extends Database.Errors {
         @NotNull
         public static final Database.Errors.DeletedBySomeoneElse INSTANCE = new Database.Errors.DeletedBySomeoneElse();

         private DeletedBySomeoneElse() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$NoValue;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors;",
               "()V",
               "domain-framework"
         }
      )
      public static final class NoValue extends Database.Errors {
         @NotNull
         public static final Database.Errors.NoValue INSTANCE = new Database.Errors.NoValue();

         private NoValue() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\u0002\u0010\u0004J\r\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0003H\u00c6\u0003J\u0017\u0010\b\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$UnmanagedClass;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors;",
               "cls",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getCls",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class UnmanagedClass extends Database.Errors {
         @NotNull
         private final Class<?> cls;

         public UnmanagedClass(@NotNull Class<?> cls) {
            super(null);
            Intrinsics.checkNotNullParameter(cls, "cls");
            this.cls = cls;
         }

         @NotNull
         public final Class<?> getCls() {
            return this.cls;
         }

         @NotNull
         public final Class<?> component1() {
            return this.cls;
         }

         @NotNull
         public final Database.Errors.UnmanagedClass copy(@NotNull Class<?> cls) {
            Intrinsics.checkNotNullParameter(cls, "cls");
            return new Database.Errors.UnmanagedClass(cls);
         }

         public static Database.Errors.UnmanagedClass copy$default(Database.Errors.UnmanagedClass this$0, Class cls, int mask, Object marker) {
            if ((mask & 1) != 0) {
               cls = this$0.cls;
            }

            return this$0.copy(cls);
         }

         @NotNull
         @Override
         public String toString() {
            return "UnmanagedClass(cls=" + this.cls + ")";
         }

         @Override
         public int hashCode() {
            return this.cls.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Errors.UnmanagedClass otherUnmanagedClass) ? false : Intrinsics.areEqual(this.cls, otherUnmanagedClass.cls);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors$UpdatedBySomeoneElse;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Errors;",
               "newValue",
               "",
               "(Ljava/lang/Object;)V",
               "getNewValue",
               "()Ljava/lang/Object;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class UpdatedBySomeoneElse extends Database.Errors {
         @NotNull
         private final Object newValue;

         public UpdatedBySomeoneElse(@NotNull Object newValue) {
            super(null);
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            this.newValue = newValue;
         }

         @NotNull
         public final Object getNewValue() {
            return this.newValue;
         }

         @NotNull
         public final Object component1() {
            return this.newValue;
         }

         @NotNull
         public final Database.Errors.UpdatedBySomeoneElse copy(@NotNull Object newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            return new Database.Errors.UpdatedBySomeoneElse(newValue);
         }

         public static Database.Errors.UpdatedBySomeoneElse copy$default(Database.Errors.UpdatedBySomeoneElse this$0, Object newValue, int mask, Object marker) {
            if ((mask & 1) != 0) {
               newValue = this$0.newValue;
            }

            return this$0.copy(newValue);
         }

         @NotNull
         @Override
         public String toString() {
            return "UpdatedBySomeoneElse(newValue=" + this.newValue + ")";
         }

         @Override
         public int hashCode() {
            return this.newValue.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Errors.UpdatedBySomeoneElse otherUpdatedBySomeoneElse) ? false : Intrinsics.areEqual(this.newValue, otherUpdatedBySomeoneElse.newValue);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BK\b\u0007\u0012*\u0010\u0003\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ-\u0010\u0013\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0004H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u000bH\u00c6\u0003JW\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002,\b\u0002\u0010\u0003\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001R5\u0010\u0003\u001a&\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u001d",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$GetOrCreateArgs;",
            "T",
            "",
            "query",
            "Lkotlin/Function3;",
            "Ljakarta/persistence/criteria/CriteriaBuilder;",
            "Ljakarta/persistence/criteria/CriteriaQuery;",
            "Ljakarta/persistence/EntityManager;",
            "supplier",
            "Lkotlin/Function0;",
            "skipChecksumCheck",
            "",
            "(Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function0;Z)V",
            "getQuery",
            "()Lkotlin/jvm/functions/Function3;",
            "getSkipChecksumCheck",
            "()Z",
            "getSupplier",
            "()Lkotlin/jvm/functions/Function0;",
            "component1",
            "component2",
            "component3",
            "copy",
            "equals",
            "other",
            "hashCode",
            "",
            "toString",
            "",
            "domain-framework"
      }
   )
   public static final class GetOrCreateArgs<T> {
      @NotNull
      private final Function3<CriteriaBuilder, CriteriaQuery<T>, EntityManager, CriteriaQuery<T>> query;
      @NotNull
      private final Function0<T> supplier;
      private final boolean skipChecksumCheck;

      @JvmOverloads
      public GetOrCreateArgs(
         @NotNull Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>> query,
         @NotNull Function0<? extends T> supplier,
         boolean skipChecksumCheck
      ) {
         super();
         Intrinsics.checkNotNullParameter(query, "query");
         Intrinsics.checkNotNullParameter(supplier, "supplier");
         this.query = (Function3)query;
         this.supplier = (Function0)supplier;
         this.skipChecksumCheck = skipChecksumCheck;
      }

      public GetOrCreateArgs(Function3 query, Function0 supplier, boolean skipChecksumCheck, int mask, DefaultConstructorMarker marker) {
         this(query, supplier, ((mask & 4) != 0 ? false : skipChecksumCheck));
      }

      @NotNull
      public final Function3<CriteriaBuilder, CriteriaQuery<T>, EntityManager, CriteriaQuery<T>> getQuery() {
         return this.query;
      }

      @NotNull
      public final Function0<T> getSupplier() {
         return this.supplier;
      }

      public final boolean getSkipChecksumCheck() {
         return this.skipChecksumCheck;
      }

      @NotNull
      public final Function3<CriteriaBuilder, CriteriaQuery<T>, EntityManager, CriteriaQuery<T>> component1() {
         return this.query;
      }

      @NotNull
      public final Function0<T> component2() {
         return this.supplier;
      }

      public final boolean component3() {
         return this.skipChecksumCheck;
      }

      @NotNull
      public final Database.GetOrCreateArgs<T> copy(
         @NotNull Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>> query,
         @NotNull Function0<? extends T> supplier,
         boolean skipChecksumCheck
      ) {
         Intrinsics.checkNotNullParameter(query, "query");
         Intrinsics.checkNotNullParameter(supplier, "supplier");
         return new Database.GetOrCreateArgs<>(query, supplier, skipChecksumCheck);
      }

      public static Database.GetOrCreateArgs copy$default(Database.GetOrCreateArgs this$0, Function3 query, Function0 supplier, boolean skipChecksumCheck, int mask, Object marker) {
         if ((mask & 1) != 0) {
            query = this$0.query;
         }

         if ((mask & 2) != 0) {
            supplier = this$0.supplier;
         }

         if ((mask & 4) != 0) {
            skipChecksumCheck = this$0.skipChecksumCheck;
         }

         return this$0.copy(query, supplier, skipChecksumCheck);
      }

      @NotNull
      @Override
      public String toString() {
         return "GetOrCreateArgs(query=" + this.query + ", supplier=" + this.supplier + ", skipChecksumCheck=" + this.skipChecksumCheck + ")";
      }

      @Override
      public int hashCode() {
         int result = this.query.hashCode();
         result = result * 31 + this.supplier.hashCode();
         int resultTimes31 = result * 31;
         byte skipChecksumCheckFlag = (byte)(this.skipChecksumCheck ? 1 : 0);
         if (this.skipChecksumCheck) {
            skipChecksumCheckFlag = 1;
         }

         return resultTimes31 + skipChecksumCheckFlag;
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Database.GetOrCreateArgs otherGetOrCreateArgs)) {
            return false;
         } else if (!Intrinsics.areEqual(this.query, otherGetOrCreateArgs.query)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.supplier, otherGetOrCreateArgs.supplier) ? false : this.skipChecksumCheck == otherGetOrCreateArgs.skipChecksumCheck;
         }
      }

      @JvmOverloads
      public GetOrCreateArgs(
         @NotNull Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>> query,
         @NotNull Function0<? extends T> supplier
      ) {
         this(query, supplier, false, 4, null);
         Intrinsics.checkNotNullParameter(query, "query");
         Intrinsics.checkNotNullParameter(supplier, "supplier");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u0003:\u0012\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001aB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0012\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,\u00a8\u0006-",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "()V",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "Delete",
            "DeleteById",
            "GetAll",
            "GetById",
            "GetByIdAndTransform",
            "GetChildren",
            "GetDeleted",
            "GetIds",
            "GetModified",
            "GetNew",
            "GetOrCreate",
            "GetStatisticWithCustomQuery",
            "GetWhereEquals",
            "GetWithCustomQuery",
            "GetWithCustomQueryNoChecksum",
            "Migrate",
            "Put",
            "Update",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$Delete;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$DeleteById;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetAll;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetById;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetByIdAndTransform;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetChildren;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetDeleted;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetIds;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetModified;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetNew;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetOrCreate;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetStatisticWithCustomQuery;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetWhereEquals;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetWithCustomQuery;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetWithCustomQueryNoChecksum;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$Migrate;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$Put;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$Update;",
            "domain-framework"
      }
   )
   public abstract static sealed class Methods<A, R>
      extends Method<A, R>
      permits Database.Methods.Delete,
      Database.Methods.DeleteById,
      Database.Methods.GetAll,
      Database.Methods.GetById,
      Database.Methods.GetByIdAndTransform,
      Database.Methods.GetChildren,
      Database.Methods.GetDeleted,
      Database.Methods.GetIds,
      Database.Methods.GetModified,
      Database.Methods.GetNew,
      Database.Methods.GetOrCreate,
      Database.Methods.GetStatisticWithCustomQuery,
      Database.Methods.GetWhereEquals,
      Database.Methods.GetWithCustomQuery,
      Database.Methods.GetWithCustomQueryNoChecksum,
      Database.Methods.Migrate,
      Database.Methods.Put,
      Database.Methods.Update {
      @NotNull
      private final URI baseAddress = Database.INSTANCE.getAddress();

      private Methods() {
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }

      public Methods(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$Delete;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class Delete extends Database.Methods<DatabaseObject, Unit> {
         @NotNull
         public static final Database.Methods.Delete INSTANCE = new Database.Methods.Delete();

         private Delete() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003B\u0013\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0003J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$DeleteById;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class DeleteById<T extends DatabaseObject> extends Database.Methods<Long, Unit> {
         @NotNull
         private final Class<T> clazz;

         public DeleteById(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.DeleteById<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.DeleteById<>(clazz);
         }

         public static Database.Methods.DeleteById copy$default(Database.Methods.DeleteById this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "DeleteById(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.DeleteById otherDeleteById) ? false : Intrinsics.areEqual(this.clazz, otherDeleteById.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00050\u0003B\u0013\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0003J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetAll;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetAll<T extends DatabaseObject> extends Database.Methods<Unit, List<T>> {
         @NotNull
         private final Class<T> clazz;

         public GetAll(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetAll<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetAll<>(clazz);
         }

         public static Database.Methods.GetAll copy$default(Database.Methods.GetAll this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetAll(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetAll otherGetAll) ? false : Intrinsics.areEqual(this.clazz, otherGetAll.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006H\u00c6\u0003J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0014",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetById;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetById<T extends DatabaseObject> extends Database.Methods<Long, T> {
         @NotNull
         private final Class<T> clazz;

         public GetById(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetById<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetById<>(clazz);
         }

         public static Database.Methods.GetById copy$default(Database.Methods.GetById this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetById(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetById otherGetById) ? false : Intrinsics.areEqual(this.clazz, otherGetById.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u0002*\u0004\b\u0003\u0010\u000322\u0012(\u0012&\u0012\u0004\u0012\u00020\u0006\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u0002H\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u0002H\u00030\b0\u00070\u0005\u0012\u0004\u0012\u0002H\u00030\u0004B\u0013\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000bH\u00c6\u0003J%\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u000bH\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetByIdAndTransform;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "R",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Lkotlin/Pair;",
               "",
               "Ljava/util/function/Function;",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetByIdAndTransform<T extends DatabaseObject, R>
         extends Database.Methods<Pair<? extends Long, ? extends Function<T, Either<ErrorResult, R>>>, R> {
         @NotNull
         private final Class<T> clazz;

         public GetByIdAndTransform(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetByIdAndTransform<T, R> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetByIdAndTransform<>(clazz);
         }

         public static Database.Methods.GetByIdAndTransform copy$default(Database.Methods.GetByIdAndTransform this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetByIdAndTransform(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetByIdAndTransform otherGetByIdAndTransform) ? false : Intrinsics.areEqual(this.clazz, otherGetByIdAndTransform.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00050\u0003B\u0013\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0003J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetChildren;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetChildren<T extends ChildObject> extends Database.Methods<Long, List<T>> {
         @NotNull
         private final Class<T> clazz;

         public GetChildren(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetChildren<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetChildren<>(clazz);
         }

         public static Database.Methods.GetChildren copy$default(Database.Methods.GetChildren this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetChildren(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetChildren otherGetChildren) ? false : Intrinsics.areEqual(this.clazz, otherGetChildren.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0010\b\u0002\u0010\u0001*\u00020\u0002*\u0006\u0012\u0002\b\u00030\u00032\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004B\u0013\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00020\tH\u00c6\u0003J\u001f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\tH\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0017",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetDeleted;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DeletionTracked;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Ljava/time/Instant;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DeletionTracker;",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetDeleted<T extends DatabaseObject & DeletionTracked<?>> extends Database.Methods<Instant, List<DeletionTracker>> {
         @NotNull
         private final Class<T> clazz;

         public GetDeleted(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetDeleted<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetDeleted<>(clazz);
         }

         public static Database.Methods.GetDeleted copy$default(Database.Methods.GetDeleted this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetDeleted(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetDeleted otherGetDeleted) ? false : Intrinsics.areEqual(this.clazz, otherGetDeleted.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetIds;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Ljava/lang/Class;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetIds extends Database.Methods<Class<? extends DatabaseObject>, List<? extends Long>> {
         @NotNull
         public static final Database.Methods.GetIds INSTANCE = new Database.Methods.GetIds();

         private GetIds() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00050\u0003B\u0013\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0003J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetModified;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Ljava/time/Instant;",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetModified<T extends DatabaseObject> extends Database.Methods<Instant, List<T>> {
         @NotNull
         private final Class<T> clazz;

         public GetModified(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetModified<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetModified<>(clazz);
         }

         public static Database.Methods.GetModified copy$default(Database.Methods.GetModified this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetModified(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetModified otherGetModified) ? false : Intrinsics.areEqual(this.clazz, otherGetModified.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00050\u0003B\u0013\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0003J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetNew;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Ljava/time/Instant;",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetNew<T extends DatabaseObject> extends Database.Methods<Instant, List<T>> {
         @NotNull
         private final Class<T> clazz;

         public GetNew(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetNew<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetNew<>(clazz);
         }

         public static Database.Methods.GetNew copy$default(Database.Methods.GetNew this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetNew(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetNew otherGetNew) ? false : Intrinsics.areEqual(this.clazz, otherGetNew.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0002\u0010\u00012 \u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0003\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002H\u00010\u00040\u0002B\u0013\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0003J\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetOrCreate;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$GetOrCreateArgs;",
               "Lkotlin/Pair;",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetOrCreate<T> extends Database.Methods<Database.GetOrCreateArgs<T>, Pair<? extends Boolean, ? extends T>> {
         @NotNull
         private final Class<T> clazz;

         public GetOrCreate(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetOrCreate<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetOrCreate<>(clazz);
         }

         public static Database.Methods.GetOrCreate copy$default(Database.Methods.GetOrCreate this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetOrCreate(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetOrCreate otherGetOrCreate) ? false : Intrinsics.areEqual(this.clazz, otherGetOrCreate.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002&\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0002\u0012\u0004\u0012\u00020\u00060\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetStatisticWithCustomQuery;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Lkotlin/Function2;",
               "Ljakarta/persistence/criteria/CriteriaBuilder;",
               "Ljakarta/persistence/EntityManager;",
               "Ljakarta/persistence/criteria/CriteriaQuery;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class GetStatisticWithCustomQuery
         extends Database.Methods<Function2<? super CriteriaBuilder, ? super EntityManager, ? extends CriteriaQuery<Long>>, Long> {
         @NotNull
         public static final Database.Methods.GetStatisticWithCustomQuery INSTANCE = new Database.Methods.GetStatisticWithCustomQuery();

         private GetStatisticWithCustomQuery() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u0002*\u0004\b\u0003\u0010\u00032 \u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00060\u0004B\u0013\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00020\b\u00a2\u0006\u0002\u0010\tJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\bH\u00c6\u0003J%\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00020\bH\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetWhereEquals;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "V",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/FieldAndValue;",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetWhereEquals<T extends DatabaseObject, V> extends Database.Methods<FieldAndValue<T, V>, List<T>> {
         @NotNull
         private final Class<T> clazz;

         public GetWhereEquals(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetWhereEquals<T, V> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetWhereEquals<>(clazz);
         }

         public static Database.Methods.GetWhereEquals copy$default(Database.Methods.GetWhereEquals this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetWhereEquals(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetWhereEquals otherGetWhereEquals) ? false : Intrinsics.areEqual(this.clazz, otherGetWhereEquals.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u000228\u0012(\u0012&\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00060\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\b0\u0003B\u0013\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\nH\u00c6\u0003J\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\nH\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetWithCustomQuery;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Lkotlin/Function3;",
               "Ljakarta/persistence/criteria/CriteriaBuilder;",
               "Ljakarta/persistence/criteria/CriteriaQuery;",
               "Ljakarta/persistence/EntityManager;",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetWithCustomQuery<T extends DatabaseObject>
         extends Database.Methods<Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>>, List<T>> {
         @NotNull
         private final Class<T> clazz;

         public GetWithCustomQuery(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetWithCustomQuery<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetWithCustomQuery<>(clazz);
         }

         public static Database.Methods.GetWithCustomQuery copy$default(Database.Methods.GetWithCustomQuery this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetWithCustomQuery(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetWithCustomQuery otherGetWithCustomQuery) ? false : Intrinsics.areEqual(this.clazz, otherGetWithCustomQuery.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u000228\u0012(\u0012&\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u00060\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\b0\u0003B\u0013\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00020\nH\u00c6\u0003J\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\nH\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0018",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$GetWithCustomQueryNoChecksum;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Lkotlin/Function3;",
               "Ljakarta/persistence/criteria/CriteriaBuilder;",
               "Ljakarta/persistence/criteria/CriteriaQuery;",
               "Ljakarta/persistence/EntityManager;",
               "",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class GetWithCustomQueryNoChecksum<T extends DatabaseObject>
         extends Database.Methods<Function3<? super CriteriaBuilder, ? super CriteriaQuery<T>, ? super EntityManager, ? extends CriteriaQuery<T>>, List<T>> {
         @NotNull
         private final Class<T> clazz;

         public GetWithCustomQueryNoChecksum(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.GetWithCustomQueryNoChecksum<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.GetWithCustomQueryNoChecksum<>(clazz);
         }

         public static Database.Methods.GetWithCustomQueryNoChecksum copy$default(
            Database.Methods.GetWithCustomQueryNoChecksum this$0, Class clazz, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "GetWithCustomQueryNoChecksum(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.GetWithCustomQueryNoChecksum otherGetWithCustomQueryNoChecksum) ? false : Intrinsics.areEqual(this.clazz, otherGetWithCustomQueryNoChecksum.clazz);
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$Migrate;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class Migrate extends Database.Methods<Unit, Unit> {
         @NotNull
         public static final Database.Methods.Migrate INSTANCE = new Database.Methods.Migrate();

         private Migrate() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$Put;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "",
               "()V",
               "domain-framework"
         }
      )
      public static final class Put extends Database.Methods<DatabaseObject, Long> {
         @NotNull
         public static final Database.Methods.Put INSTANCE = new Database.Methods.Put();

         private Put() {
            super(null);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00010\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005H\u00c6\u0003J\u001f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0013",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods$Update;",
               "T",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Database$Methods;",
               "clazz",
               "Ljava/lang/Class;",
               "(Ljava/lang/Class;)V",
               "getClazz",
               "()Ljava/lang/Class;",
               "component1",
               "copy",
               "equals",
               "",
               "other",
               "",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class Update<T extends DatabaseObject> extends Database.Methods<T, T> {
         @NotNull
         private final Class<T> clazz;

         public Update(@NotNull Class<T> clazz) {
            super(null);
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            this.clazz = clazz;
         }

         @NotNull
         public final Class<T> getClazz() {
            return this.clazz;
         }

         @NotNull
         public final Class<T> component1() {
            return this.clazz;
         }

         @NotNull
         public final Database.Methods.Update<T> copy(@NotNull Class<T> clazz) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            return new Database.Methods.Update<>(clazz);
         }

         public static Database.Methods.Update copy$default(Database.Methods.Update this$0, Class clazz, int mask, Object marker) {
            if ((mask & 1) != 0) {
               clazz = this$0.clazz;
            }

            return this$0.copy(clazz);
         }

         @NotNull
         @Override
         public String toString() {
            return "Update(clazz=" + this.clazz + ")";
         }

         @Override
         public int hashCode() {
            return this.clazz.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Database.Methods.Update otherUpdate) ? false : Intrinsics.areEqual(this.clazz, otherUpdate.clazz);
            }
         }
      }
   }

   // Kotlin kennt keine geprüften Ausnahmen: new URI(...) wirft URISyntaxException unverändert weiter (sneakyThrow)
   private static java.net.URI uri$init(String uri) {
      try {
         return new java.net.URI(uri);
      } catch (java.net.URISyntaxException e) {
         throw uri$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E uri$sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }
}
