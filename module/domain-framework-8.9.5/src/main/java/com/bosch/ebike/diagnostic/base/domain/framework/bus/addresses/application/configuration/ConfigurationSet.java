package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildEvents;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildMethods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbChildClientAddressBook;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbClientAddressBook;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import java.net.URI;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004\"#$%B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\u0018\u001a\u00020\u0004H\u00c6\u0003J\u0013\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006&",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationSetData;",
         "id",
         "",
         "(J)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Events",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetEvents;",
         "getEvents",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetEvents;",
         "Events$delegate",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetMethods;",
         "Methods$delegate",
         "getId",
         "()J",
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
         "ConfigurationSetDataPoints",
         "ConfigurationSetEvents",
         "ConfigurationSetMethods",
         "FolderChildMethods",
         "domain-framework"
   }
)
public final class ConfigurationSet extends DbChildClientAddressBook<ConfigurationSetData> {
   private final long id;
   @NotNull
   private final Lazy DataPoints$delegate;
   @NotNull
   private final Lazy Methods$delegate;
   @NotNull
   private final Lazy Events$delegate;

   public ConfigurationSet(long id) {
      super(id);
      this.id = id;
      this.DataPoints$delegate = LazyKt.lazy(new ConfigurationSet.DataPoints$2(this));
      this.Methods$delegate = LazyKt.lazy(new ConfigurationSet.Methods$2(this));
      this.Events$delegate = LazyKt.lazy(ConfigurationSet.Events$2.INSTANCE);
   }

   @Override
   public long getId() {
      return this.id;
   }

   @NotNull
   public ConfigurationSet.ConfigurationSetDataPoints getDataPoints() {
      Lazy var1 = this.DataPoints$delegate;
      return (ConfigurationSet.ConfigurationSetDataPoints)var1.getValue();
   }

   @NotNull
   public ConfigurationSet.ConfigurationSetMethods getMethods() {
      Lazy var1 = this.Methods$delegate;
      return (ConfigurationSet.ConfigurationSetMethods)var1.getValue();
   }

   @NotNull
   public ConfigurationSet.ConfigurationSetEvents getEvents() {
      Lazy var1 = this.Events$delegate;
      return (ConfigurationSet.ConfigurationSetEvents)var1.getValue();
   }

   public final long component1() {
      return this.getId();
   }

   @NotNull
   public final ConfigurationSet copy(long id) {
      return new ConfigurationSet(id);
   }

   public static ConfigurationSet copy$default(ConfigurationSet var0, long var1, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.getId();
      }

      return var0.copy(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "ConfigurationSet(id=" + this.getId() + ")";
   }

   @Override
   public int hashCode() {
      return Long.hashCode(this.getId());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof ConfigurationSet var2) ? false : this.getId() == var2.getId();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u000bH\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\tR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001c",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetDataPoints;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook$DbChildClientDataPoints;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;)V",
            "GrantForProduction",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "",
            "getGrantForProduction",
            "()Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "Name",
            "",
            "getName",
            "ProductionContainer",
            "",
            "getProductionContainer",
            "ReleaseSetId",
            "getReleaseSetId",
            "getBase",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
            "component1",
            "copy",
            "equals",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "domain-framework"
      }
   )
   public static final class ConfigurationSetDataPoints extends DbChildClientAddressBook.DbChildClientDataPoints {
      @NotNull
      private final ConfigurationSet base;
      @NotNull
      private final WritableDataPoint<String> Name;
      @NotNull
      private final WritableDataPoint<String> ReleaseSetId;
      @NotNull
      private final WritableDataPoint<Long> ProductionContainer;
      @NotNull
      private final WritableDataPoint<Boolean> GrantForProduction;

      public ConfigurationSetDataPoints(@NotNull ConfigurationSet base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.Name = new ConfigurationSet.ConfigurationSetDataPoints.Name$1(this);
         this.ReleaseSetId = new ConfigurationSet.ConfigurationSetDataPoints.ReleaseSetId$1(this);
         this.ProductionContainer = new ConfigurationSet.ConfigurationSetDataPoints.ProductionContainer$1(this);
         this.GrantForProduction = new ConfigurationSet.ConfigurationSetDataPoints.GrantForProduction$1(this);
      }

      @NotNull
      public final ConfigurationSet getBase() {
         return this.base;
      }

      @NotNull
      public final WritableDataPoint<String> getName() {
         return this.Name;
      }

      @NotNull
      public final WritableDataPoint<String> getReleaseSetId() {
         return this.ReleaseSetId;
      }

      @NotNull
      public final WritableDataPoint<Long> getProductionContainer() {
         return this.ProductionContainer;
      }

      @NotNull
      public final WritableDataPoint<Boolean> getGrantForProduction() {
         return this.GrantForProduction;
      }

      @NotNull
      public final ConfigurationSet component1() {
         return this.base;
      }

      @NotNull
      public final ConfigurationSet.ConfigurationSetDataPoints copy(@NotNull ConfigurationSet base) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new ConfigurationSet.ConfigurationSetDataPoints(base);
      }

      public static ConfigurationSet.ConfigurationSetDataPoints copy$default(
         ConfigurationSet.ConfigurationSetDataPoints var0, ConfigurationSet var1, int var2, Object var3
      ) {
         if ((var2 & 1) != 0) {
            var1 = var0.base;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "ConfigurationSetDataPoints(base=" + this.base + ")";
      }

      @Override
      public int hashCode() {
         return this.base.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof ConfigurationSet.ConfigurationSetDataPoints var2) ? false : Intrinsics.areEqual(this.base, var2.base);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetDataPoints$GrantForProduction$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GrantForProduction$1 extends WritableDataPoint<Boolean> {
         private final URI baseAddress;

         GrantForProduction$1(ConfigurationSet.ConfigurationSetDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("GrantForProduction/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetDataPoints$Name$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class Name$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         Name$1(ConfigurationSet.ConfigurationSetDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("Name/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetDataPoints$ProductionContainer$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ProductionContainer$1 extends WritableDataPoint<Long> {
         private final URI baseAddress;

         ProductionContainer$1(ConfigurationSet.ConfigurationSetDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("ProductionContainer/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetDataPoints$ReleaseSetId$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ReleaseSetId$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         ReleaseSetId$1(ConfigurationSet.ConfigurationSetDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("ReleaseSetId/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetEvents;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientEvents;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationSetData;",
            "()V",
            "Configurations",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildEvents;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration;",
            "getConfigurations",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildEvents;",
            "Folders",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder;",
            "getFolders",
            "domain-framework"
      }
   )
   public static class ConfigurationSetEvents extends DbClientAddressBook.DbClientEvents<ConfigurationSetData> {
      @NotNull
      private final ChildEvents<Configuration> Configurations = new ChildEvents<>();
      @NotNull
      private final ChildEvents<ConfigurationFolder> Folders = new ChildEvents<>();

      @NotNull
      public final ChildEvents<Configuration> getConfigurations() {
         return this.Configurations;
      }

      @NotNull
      public final ChildEvents<ConfigurationFolder> getFolders() {
         return this.Folders;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\u0012\u001a\u00020\u0004H\u00c6\u0003J\u0013\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001c",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationSetData;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;)V",
            "Configurations",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Configuration;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
            "getConfigurations",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;",
            "Folders",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$FolderChildMethods;",
            "getFolders",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$FolderChildMethods;",
            "getBase",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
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
   public static final class ConfigurationSetMethods extends DbClientAddressBook.DbClientMethods<ConfigurationSetData> {
      @NotNull
      private final ConfigurationSet base;
      @NotNull
      private final ChildMethods<Configuration, ConfigurationData> Configurations;
      @NotNull
      private final ConfigurationSet.FolderChildMethods Folders;

      public ConfigurationSetMethods(@NotNull ConfigurationSet base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.Configurations = new ChildMethods<>(this.base, Configuration.class);
         this.Folders = new ConfigurationSet.FolderChildMethods(this.base);
      }

      @NotNull
      public final ConfigurationSet getBase() {
         return this.base;
      }

      @NotNull
      public final ChildMethods<Configuration, ConfigurationData> getConfigurations() {
         return this.Configurations;
      }

      @NotNull
      public final ConfigurationSet.FolderChildMethods getFolders() {
         return this.Folders;
      }

      @NotNull
      public final ConfigurationSet component1() {
         return this.base;
      }

      @NotNull
      public final ConfigurationSet.ConfigurationSetMethods copy(@NotNull ConfigurationSet base) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new ConfigurationSet.ConfigurationSetMethods(base);
      }

      public static ConfigurationSet.ConfigurationSetMethods copy$default(
         ConfigurationSet.ConfigurationSetMethods var0, ConfigurationSet var1, int var2, Object var3
      ) {
         if ((var2 & 1) != 0) {
            var1 = var0.base;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "ConfigurationSetMethods(base=" + this.base + ")";
      }

      @Override
      public int hashCode() {
         return this.base.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof ConfigurationSet.ConfigurationSetMethods var2) ? false : Intrinsics.areEqual(this.base, var2.base);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetDataPoints;",
            "invoke"
      }
   )
   static final class DataPoints$2
      extends Lambda<ConfigurationSet.ConfigurationSetDataPoints>
      implements Function0<ConfigurationSet.ConfigurationSetDataPoints> {
      final ConfigurationSet this$0;

      DataPoints$2(ConfigurationSet $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ConfigurationSet.ConfigurationSetDataPoints invoke() {
         return new ConfigurationSet.ConfigurationSetDataPoints(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetEvents;",
            "invoke"
      }
   )
   static final class Events$2 extends Lambda<ConfigurationSet.ConfigurationSetEvents> implements Function0<ConfigurationSet.ConfigurationSetEvents> {
      public static final ConfigurationSet.Events$2 INSTANCE = new ConfigurationSet.Events$2();

      Events$2() {
         super(0);
      }

      @NotNull
      public final ConfigurationSet.ConfigurationSetEvents invoke() {
         return new ConfigurationSet.ConfigurationSetEvents();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$FolderChildMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationFolderData;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;)V",
            "GetOrCreateAllByPath",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "getGetOrCreateAllByPath",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "GetOrCreateSingleByPath",
            "getGetOrCreateSingleByPath",
            "domain-framework"
      }
   )
   public static class FolderChildMethods extends ChildMethods<ConfigurationFolder, ConfigurationFolderData> {
      @NotNull
      private final Method<String, ConfigurationFolderData> GetOrCreateSingleByPath;
      @NotNull
      private final Method<String, ConfigurationFolderData> GetOrCreateAllByPath;

      public FolderChildMethods(@NotNull ConfigurationSet base) {
         super(base, ConfigurationFolder.class);
         Intrinsics.checkNotNullParameter(base, "base");
         this.GetOrCreateSingleByPath = new ConfigurationSet.FolderChildMethods.GetOrCreateSingleByPath$1(base);
         this.GetOrCreateAllByPath = new ConfigurationSet.FolderChildMethods.GetOrCreateAllByPath$1(base);
      }

      @NotNull
      public final Method<String, ConfigurationFolderData> getGetOrCreateSingleByPath() {
         return this.GetOrCreateSingleByPath;
      }

      @NotNull
      public final Method<String, ConfigurationFolderData> getGetOrCreateAllByPath() {
         return this.GetOrCreateAllByPath;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$FolderChildMethods$GetOrCreateAllByPath$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationFolderData;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GetOrCreateAllByPath$1 extends Method<String, ConfigurationFolderData> {
         private final URI baseAddress;

         GetOrCreateAllByPath$1(ConfigurationSet $base) {
            this.baseAddress = $base.getAddress().resolve("GetOrCreateAllByPath/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$FolderChildMethods$GetOrCreateSingleByPath$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationFolderData;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GetOrCreateSingleByPath$1 extends Method<String, ConfigurationFolderData> {
         private final URI baseAddress;

         GetOrCreateSingleByPath$1(ConfigurationSet $base) {
            this.baseAddress = $base.getAddress().resolve("GetOrCreateSingleByPath/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet$ConfigurationSetMethods;",
            "invoke"
      }
   )
   static final class Methods$2 extends Lambda<ConfigurationSet.ConfigurationSetMethods> implements Function0<ConfigurationSet.ConfigurationSetMethods> {
      final ConfigurationSet this$0;

      Methods$2(ConfigurationSet $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ConfigurationSet.ConfigurationSetMethods invoke() {
         return new ConfigurationSet.ConfigurationSetMethods(this.this$0);
      }
   }
}
