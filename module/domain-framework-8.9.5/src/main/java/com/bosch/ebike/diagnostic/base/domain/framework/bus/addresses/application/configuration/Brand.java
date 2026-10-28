package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildEvents;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.ChildMethods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DbClientAddressBook;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BrandData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationSetData;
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
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\"#$B\u000f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\u0018\u001a\u00020\u0004H\u00c6\u0003J\u0013\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006%",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BrandData;",
         "id",
         "",
         "(J)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Events",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandEvents;",
         "getEvents",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandEvents;",
         "Events$delegate",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandMethods;",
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
         "BrandDataPoints",
         "BrandEvents",
         "BrandMethods",
         "domain-framework"
   }
)
public final class Brand extends DbClientAddressBook<BrandData> {
   private final long id;
   @NotNull
   private final Lazy DataPoints$delegate;
   @NotNull
   private final Lazy Methods$delegate;
   @NotNull
   private final Lazy Events$delegate;

   public Brand(long id) {
      super(id);
      this.id = id;
      this.DataPoints$delegate = LazyKt.lazy(new Brand.DataPoints$2(this));
      this.Methods$delegate = LazyKt.lazy(new Brand.Methods$2(this));
      this.Events$delegate = LazyKt.lazy(Brand.Events$2.INSTANCE);
   }

   @Override
   public long getId() {
      return this.id;
   }

   @NotNull
   public Brand.BrandDataPoints getDataPoints() {
      Lazy var1 = this.DataPoints$delegate;
      return (Brand.BrandDataPoints)var1.getValue();
   }

   @NotNull
   public Brand.BrandMethods getMethods() {
      Lazy var1 = this.Methods$delegate;
      return (Brand.BrandMethods)var1.getValue();
   }

   @NotNull
   public Brand.BrandEvents getEvents() {
      Lazy var1 = this.Events$delegate;
      return (Brand.BrandEvents)var1.getValue();
   }

   public final long component1() {
      return this.getId();
   }

   @NotNull
   public final Brand copy(long id) {
      return new Brand(id);
   }

   public static Brand copy$default(Brand var0, long var1, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = var0.getId();
      }

      return var0.copy(var1);
   }

   @NotNull
   @Override
   public String toString() {
      return "Brand(id=" + this.getId() + ")";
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
         return !(other instanceof Brand var2) ? false : this.getId() == var2.getId();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\f\u001a\u00020\u0003H\u00c2\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0007H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandDataPoints;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand;)V",
            "BrandId",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "",
            "getBrandId",
            "()Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "Name",
            "getName",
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
   public static final class BrandDataPoints extends DbClientAddressBook.DbClientDataPoints {
      @NotNull
      private final Brand base;
      @NotNull
      private final WritableDataPoint<String> Name;
      @NotNull
      private final WritableDataPoint<String> BrandId;

      public BrandDataPoints(@NotNull Brand base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.Name = new Brand.BrandDataPoints.Name$1(this);
         this.BrandId = new Brand.BrandDataPoints.BrandId$1(this);
      }

      @NotNull
      public final WritableDataPoint<String> getName() {
         return this.Name;
      }

      @NotNull
      public final WritableDataPoint<String> getBrandId() {
         return this.BrandId;
      }

      private final Brand component1() {
         return this.base;
      }

      @NotNull
      public final Brand.BrandDataPoints copy(@NotNull Brand base) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new Brand.BrandDataPoints(base);
      }

      public static Brand.BrandDataPoints copy$default(Brand.BrandDataPoints var0, Brand var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.base;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "BrandDataPoints(base=" + this.base + ")";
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
            return !(other instanceof Brand.BrandDataPoints var2) ? false : Intrinsics.areEqual(this.base, var2.base);
         }
      }

      public static final Brand access$getBase$p(Brand.BrandDataPoints $this) {
         return $this.base;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandDataPoints$BrandId$1",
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
      public static final class BrandId$1 extends WritableDataPoint<String> {
         private final URI baseAddress;

         BrandId$1(Brand.BrandDataPoints $receiver) {
            this.baseAddress = Brand.BrandDataPoints.access$getBase$p($receiver).getAddress().resolve("BrandId/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandDataPoints$Name$1",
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

         Name$1(Brand.BrandDataPoints $receiver) {
            this.baseAddress = Brand.BrandDataPoints.access$getBase$p($receiver).getAddress().resolve("Name/");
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
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandEvents;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientEvents;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BrandData;",
            "()V",
            "ConfigurationSets",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildEvents;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
            "getConfigurationSets",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildEvents;",
            "domain-framework"
      }
   )
   public static class BrandEvents extends DbClientAddressBook.DbClientEvents<BrandData> {
      @NotNull
      private final ChildEvents<ConfigurationSet> ConfigurationSets = new ChildEvents<>();

      @NotNull
      public final ChildEvents<ConfigurationSet> getConfigurationSets() {
         return this.ConfigurationSets;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0004H\u00c2\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BrandData;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand;)V",
            "ConfigurationSets",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationSet;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationSetData;",
            "getConfigurationSets",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;",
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
   public static final class BrandMethods extends DbClientAddressBook.DbClientMethods<BrandData> {
      @NotNull
      private final Brand base;
      @NotNull
      private final ChildMethods<ConfigurationSet, ConfigurationSetData> ConfigurationSets;

      public BrandMethods(@NotNull Brand base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.base = base;
         this.ConfigurationSets = new ChildMethods<>(this.base, ConfigurationSet.class);
      }

      @NotNull
      public final ChildMethods<ConfigurationSet, ConfigurationSetData> getConfigurationSets() {
         return this.ConfigurationSets;
      }

      private final Brand component1() {
         return this.base;
      }

      @NotNull
      public final Brand.BrandMethods copy(@NotNull Brand base) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new Brand.BrandMethods(base);
      }

      public static Brand.BrandMethods copy$default(Brand.BrandMethods var0, Brand var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.base;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "BrandMethods(base=" + this.base + ")";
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
            return !(other instanceof Brand.BrandMethods var2) ? false : Intrinsics.areEqual(this.base, var2.base);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandDataPoints;", "invoke"}
   )
   static final class DataPoints$2 extends Lambda<Brand.BrandDataPoints> implements Function0<Brand.BrandDataPoints> {
      final Brand this$0;

      DataPoints$2(Brand $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Brand.BrandDataPoints invoke() {
         return new Brand.BrandDataPoints(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandEvents;", "invoke"}
   )
   static final class Events$2 extends Lambda<Brand.BrandEvents> implements Function0<Brand.BrandEvents> {
      public static final Brand.Events$2 INSTANCE = new Brand.Events$2();

      Events$2() {
         super(0);
      }

      @NotNull
      public final Brand.BrandEvents invoke() {
         return new Brand.BrandEvents();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/Brand$BrandMethods;", "invoke"}
   )
   static final class Methods$2 extends Lambda<Brand.BrandMethods> implements Function0<Brand.BrandMethods> {
      final Brand this$0;

      Methods$2(Brand $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Brand.BrandMethods invoke() {
         return new Brand.BrandMethods(this.this$0);
      }
   }
}
