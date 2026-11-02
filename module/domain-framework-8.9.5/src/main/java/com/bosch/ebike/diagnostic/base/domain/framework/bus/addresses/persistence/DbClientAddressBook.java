package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import java.net.URI;
import java.sql.Timestamp;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0003\u001e\u001f B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\b8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR!\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00138VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006!",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;",
         "BeanType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "id",
         "",
         "(J)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Events",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientEvents;",
         "getEvents",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientEvents;",
         "Events$delegate",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods;",
         "Methods$delegate",
         "address",
         "Ljava/net/URI;",
         "getAddress",
         "()Ljava/net/URI;",
         "address$delegate",
         "getId",
         "()J",
         "DbClientDataPoints",
         "DbClientEvents",
         "DbClientMethods",
         "domain-framework"
   }
)
public abstract class DbClientAddressBook<BeanType extends DatabaseObject> extends AddressBook {
   private final long id;
   @NotNull
   private final Lazy address$delegate;
   @NotNull
   private final Lazy DataPoints$delegate;
   @NotNull
   private final Lazy Methods$delegate;
   @NotNull
   private final Lazy Events$delegate;

   public DbClientAddressBook(long id) {
      this.id = id;
      this.address$delegate = LazyKt.lazy(new DbClientAddressBook.address$2(this));
      this.DataPoints$delegate = LazyKt.lazy(new DbClientAddressBook.DataPoints$2(this));
      this.Methods$delegate = LazyKt.lazy(new DbClientAddressBook.Methods$2<>(this));
      this.Events$delegate = LazyKt.lazy(DbClientAddressBook.Events$2.INSTANCE);
   }

   public long getId() {
      return this.id;
   }

   @NotNull
   @Override
   public URI getAddress() {
      Lazy addressDelegate = this.address$delegate;
      return (URI)addressDelegate.getValue();
   }

   @NotNull
   public DbClientAddressBook.DbClientDataPoints getDataPoints() {
      Lazy dataPointsDelegate = this.DataPoints$delegate;
      return (DbClientAddressBook.DbClientDataPoints)dataPointsDelegate.getValue();
   }

   @NotNull
   public DbClientAddressBook.DbClientMethods<BeanType> getMethods() {
      Lazy methodsDelegate = this.Methods$delegate;
      return (DbClientAddressBook.DbClientMethods<BeanType>)methodsDelegate.getValue();
   }

   @NotNull
   public DbClientAddressBook.DbClientEvents<BeanType> getEvents() {
      Lazy eventsDelegate = this.Events$delegate;
      return (DbClientAddressBook.DbClientEvents<BeanType>)eventsDelegate.getValue();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints;",
            "BeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "invoke"
      }
   )
   static final class DataPoints$2<BeanType extends DatabaseObject>
      extends Lambda<DbClientAddressBook.DbClientDataPoints>
      implements Function0<DbClientAddressBook.DbClientDataPoints> {
      final DbClientAddressBook<BeanType> this$0;

      DataPoints$2(DbClientAddressBook $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final DbClientAddressBook.DbClientDataPoints invoke() {
         return new DbClientAddressBook.DbClientDataPoints(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\t\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;)V",
            "Created",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "Ljava/sql/Timestamp;",
            "getCreated",
            "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "DbChecksum",
            "",
            "getDbChecksum",
            "Modified",
            "getModified",
            "domain-framework"
      }
   )
   public static class DbClientDataPoints {
      @NotNull
      private final DataPoint<Long> DbChecksum;
      @NotNull
      private final DataPoint<Timestamp> Created;
      @NotNull
      private final DataPoint<Timestamp> Modified;

      public DbClientDataPoints(@NotNull DbClientAddressBook<?> base) {
         super();
         Intrinsics.checkNotNullParameter(base, "base");
         this.DbChecksum = new DbClientAddressBook.DbClientDataPoints.DbChecksum$1(base);
         this.Created = new DbClientAddressBook.DbClientDataPoints.Created$1(base);
         this.Modified = new DbClientAddressBook.DbClientDataPoints.Modified$1(base);
      }

      @NotNull
      public final DataPoint<Long> getDbChecksum() {
         return this.DbChecksum;
      }

      @NotNull
      public final DataPoint<Timestamp> getCreated() {
         return this.Created;
      }

      @NotNull
      public final DataPoint<Timestamp> getModified() {
         return this.Modified;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints$Created$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Ljava/sql/Timestamp;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class Created$1 extends DataPoint<Timestamp> {
         private final URI baseAddress;

         Created$1(DbClientAddressBook $base) {
            this.baseAddress = $base.getAddress().resolve("Created/");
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
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints$DbChecksum$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class DbChecksum$1 extends DataPoint<Long> {
         private final URI baseAddress;

         DbChecksum$1(DbClientAddressBook $base) {
            this.baseAddress = $base.getAddress().resolve("DbChecksum/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints$Modified$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
               "Ljava/sql/Timestamp;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class Modified$1 extends DataPoint<Timestamp> {
         private final URI baseAddress;

         Modified$1(DbClientAddressBook $base) {
            this.baseAddress = $base.getAddress().resolve("Modified/");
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
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003B\u0005\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientEvents;",
            "BeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "",
            "()V",
            "Modified",
            "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "",
            "getModified",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Event;",
            "domain-framework"
      }
   )
   public static class DbClientEvents<BeanType extends DatabaseObject> {
      @NotNull
      private final Event<Long> Modified = new DbClientAddressBook.DbClientEvents.Modified$1();

      @NotNull
      public final Event<Long> getModified() {
         return this.Modified;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientEvents$Modified$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
               "",
               "domain-framework"
         }
      )
      public static final class Modified$1 extends Event<Long> {
         Modified$1() {
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0016\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\u00020\u0003B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u00a2\u0006\u0002\u0010\u0006R\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods;",
            "BeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;)V",
            "GetBean",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "getGetBean",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "LoadFromDb",
            "getLoadFromDb",
            "SetBean",
            "getSetBean",
            "SetBeanWithoutDbUpdate",
            "getSetBeanWithoutDbUpdate",
            "domain-framework"
      }
   )
   public static class DbClientMethods<BeanType extends DatabaseObject> {
      @NotNull
      private final Method<Unit, BeanType> GetBean;
      @NotNull
      private final Method<BeanType, BeanType> SetBean;
      @NotNull
      private final Method<BeanType, Unit> SetBeanWithoutDbUpdate;
      @NotNull
      private final Method<Unit, BeanType> LoadFromDb;

      public DbClientMethods(@NotNull DbClientAddressBook<BeanType> base) {
         super();
         Intrinsics.checkNotNullParameter(base, "base");
         this.GetBean = (Method<Unit, BeanType>)(new DbClientAddressBook.DbClientMethods.GetBean$1<>(base));
         this.SetBean = (Method<BeanType, BeanType>)(new DbClientAddressBook.DbClientMethods.SetBean$1<>(base));
         this.SetBeanWithoutDbUpdate = (Method<BeanType, Unit>)(new DbClientAddressBook.DbClientMethods.SetBeanWithoutDbUpdate$1<>(base));
         this.LoadFromDb = (Method<Unit, BeanType>)(new DbClientAddressBook.DbClientMethods.LoadFromDb$1<>(base));
      }

      @NotNull
      public final Method<Unit, BeanType> getGetBean() {
         return this.GetBean;
      }

      @NotNull
      public final Method<BeanType, BeanType> getSetBean() {
         return this.SetBean;
      }

      @NotNull
      public final Method<BeanType, Unit> getSetBeanWithoutDbUpdate() {
         return this.SetBeanWithoutDbUpdate;
      }

      @NotNull
      public final Method<Unit, BeanType> getLoadFromDb() {
         return this.LoadFromDb;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods$GetBean$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class GetBean$1<BeanType extends DatabaseObject> extends Method<Unit, BeanType> {
         private final URI baseAddress;

         GetBean$1(DbClientAddressBook $base) {
            this.baseAddress = $base.getAddress().resolve("GetBean/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods$LoadFromDb$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class LoadFromDb$1<BeanType extends DatabaseObject> extends Method<Unit, BeanType> {
         private final URI baseAddress;

         LoadFromDb$1(DbClientAddressBook $base) {
            this.baseAddress = $base.getAddress().resolve("LoadFromDb/");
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
         d1 = "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0001R\u001c\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods$SetBean$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class SetBean$1<BeanType extends DatabaseObject> extends Method<BeanType, BeanType> {
         private final URI baseAddress;

         SetBean$1(DbClientAddressBook $base) {
            this.baseAddress = $base.getAddress().resolve("SetBean/");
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
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods$SetBeanWithoutDbUpdate$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class SetBeanWithoutDbUpdate$1<BeanType extends DatabaseObject> extends Method<BeanType, Unit> {
         private final URI baseAddress;

         SetBeanWithoutDbUpdate$1(DbClientAddressBook $base) {
            this.baseAddress = $base.getAddress().resolve("SetBeanWithoutDbUpdate/");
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
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientEvents;",
            "BeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "invoke"
      }
   )
   static final class Events$2<BeanType extends DatabaseObject>
      extends Lambda<DbClientAddressBook.DbClientEvents<BeanType>>
      implements Function0<DbClientAddressBook.DbClientEvents<BeanType>> {
      public static final DbClientAddressBook.Events$2 INSTANCE = new DbClientAddressBook.Events$2();

      Events$2() {
         super(0);
      }

      @NotNull
      public final DbClientAddressBook.DbClientEvents<BeanType> invoke() {
         return new DbClientAddressBook.DbClientEvents<>();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientMethods;",
            "BeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "invoke"
      }
   )
   static final class Methods$2<BeanType extends DatabaseObject>
      extends Lambda<DbClientAddressBook.DbClientMethods<BeanType>>
      implements Function0<DbClientAddressBook.DbClientMethods<BeanType>> {
      final DbClientAddressBook<BeanType> this$0;

      Methods$2(DbClientAddressBook $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final DbClientAddressBook.DbClientMethods<BeanType> invoke() {
         return new DbClientAddressBook.DbClientMethods<>(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Ljava/net/URI;",
            "BeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DatabaseObject;",
            "invoke"
      }
   )
   static final class address$2<BeanType extends DatabaseObject> extends Lambda<URI> implements Function0<URI> {
      final DbClientAddressBook<BeanType> this$0;

      address$2(DbClientAddressBook $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final URI invoke() {
         return uri$init("/" + this.this$0.getClass().getSimpleName() + "/" + this.this$0.getId() + "/*");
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
