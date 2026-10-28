package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbChildClientAddressBook;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationFolderData;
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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\u000e\u001a\u00020\u0004H\u00c6\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationFolderData;",
         "id",
         "",
         "(J)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder$ConfigurationFolderDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder$ConfigurationFolderDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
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
         "ConfigurationFolderDataPoints",
         "domain-framework"
   }
)
public final class ConfigurationFolder extends DbChildClientAddressBook<ConfigurationFolderData> {
   private final long id;
   @NotNull
   private final Lazy DataPoints$delegate;

   public ConfigurationFolder(long id) {
      super(id);
      this.id = id;
      this.DataPoints$delegate = LazyKt.lazy(new ConfigurationFolder.DataPoints$2(this));
   }

   @Override
   public long getId() {
      return this.id;
   }

   @NotNull
   public ConfigurationFolder.ConfigurationFolderDataPoints getDataPoints() {
      Lazy var1 = this.DataPoints$delegate;
      return (ConfigurationFolder.ConfigurationFolderDataPoints)var1.getValue();
   }

   public final long component1() {
      return this.getId();
   }

   @NotNull
   public final ConfigurationFolder copy(long id) {
      return new ConfigurationFolder(id);
   }

   public static ConfigurationFolder copy$default(ConfigurationFolder var0, long var1, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.getId();
      }

      return var0.copy(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "ConfigurationFolder(id=" + this.getId() + ")";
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
         return !(other instanceof ConfigurationFolder var2) ? false : this.getId() == var2.getId();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0007H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder$ConfigurationFolderDataPoints;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook$DbChildClientDataPoints;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder;)V",
            "Path",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "",
            "getPath",
            "()Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "getBase",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "domain-framework"
      }
   )
   public static final class ConfigurationFolderDataPoints extends DbChildClientAddressBook.DbChildClientDataPoints {
      @NotNull
      private final ConfigurationFolder base;
      @NotNull
      private final WritableDataPoint<String> Path;

      public ConfigurationFolderDataPoints(@NotNull ConfigurationFolder base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.Path = new ConfigurationFolder.ConfigurationFolderDataPoints.Path$1(this);
      }

      @NotNull
      public final ConfigurationFolder getBase() {
         return this.base;
      }

      @NotNull
      public final WritableDataPoint<String> getPath() {
         return this.Path;
      }

      @NotNull
      public final ConfigurationFolder component1() {
         return this.base;
      }

      @NotNull
      public final ConfigurationFolder.ConfigurationFolderDataPoints copy(@NotNull ConfigurationFolder base) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new ConfigurationFolder.ConfigurationFolderDataPoints(base);
      }

      public static ConfigurationFolder.ConfigurationFolderDataPoints copy$default(
         ConfigurationFolder.ConfigurationFolderDataPoints var0, ConfigurationFolder var1, int var2, Object var3
      ) {
         if ((var2 & 1) != 0) {
            var1 = var0.base;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "ConfigurationFolderDataPoints(base=" + this.base + ")";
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
            return !(other instanceof ConfigurationFolder.ConfigurationFolderDataPoints var2) ? false : Intrinsics.areEqual(this.base, var2.base);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder$ConfigurationFolderDataPoints$Path$1",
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
      public static final class Path$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         Path$1(ConfigurationFolder.ConfigurationFolderDataPoints $receiver) {
            this.baseAddress = $receiver.getBase().getAddress().resolve("Path/");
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder$ConfigurationFolderDataPoints;",
            "invoke"
      }
   )
   static final class DataPoints$2
      extends Lambda<ConfigurationFolder.ConfigurationFolderDataPoints>
      implements Function0<ConfigurationFolder.ConfigurationFolderDataPoints> {
      final ConfigurationFolder this$0;

      DataPoints$2(ConfigurationFolder $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ConfigurationFolder.ConfigurationFolderDataPoints invoke() {
         return new ConfigurationFolder.ConfigurationFolderDataPoints(this.this$0);
      }
   }
}
