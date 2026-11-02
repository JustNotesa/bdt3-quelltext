package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import java.net.URI;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\rB\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u001b\u0010\u0007\u001a\u00020\b8VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook;",
         "BeanType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildObject;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;",
         "id",
         "",
         "(J)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook$DbChildClientDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook$DbChildClientDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "DbChildClientDataPoints",
         "domain-framework"
   }
)
public abstract class DbChildClientAddressBook<BeanType extends ChildObject> extends DbClientAddressBook<BeanType> {
   @NotNull
   private final Lazy DataPoints$delegate = LazyKt.lazy(new DbChildClientAddressBook.DataPoints$2(this));

   public DbChildClientAddressBook(long id) {
      super(id);
   }

   @NotNull
   public DbChildClientAddressBook.DbChildClientDataPoints getDataPoints() {
      Lazy dataPointsDelegate = this.DataPoints$delegate;
      return (DbChildClientAddressBook.DbChildClientDataPoints)dataPointsDelegate.getValue();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook$DbChildClientDataPoints;",
            "BeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildObject;",
            "invoke"
      }
   )
   static final class DataPoints$2<BeanType extends ChildObject>
      extends Lambda<DbChildClientAddressBook.DbChildClientDataPoints>
      implements Function0<DbChildClientAddressBook.DbChildClientDataPoints> {
      final DbChildClientAddressBook<BeanType> this$0;

      DataPoints$2(DbChildClientAddressBook $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final DbChildClientAddressBook.DbChildClientDataPoints invoke() {
         return new DbChildClientAddressBook.DbChildClientDataPoints(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u00a2\u0006\u0002\u0010\u0004R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook$DbChildClientDataPoints;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook$DbClientDataPoints;",
            "base",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;)V",
            "ParentId",
            "Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "",
            "getParentId",
            "()Lcom/bosch/ebike/diagnostic/common/bus/WritableDataPoint;",
            "domain-framework"
      }
   )
   public static class DbChildClientDataPoints extends DbClientAddressBook.DbClientDataPoints {
      @NotNull
      private final WritableDataPoint<Long> ParentId;

      public DbChildClientDataPoints(@NotNull DbClientAddressBook<?> base) {
         super(base);
         Intrinsics.checkNotNullParameter(base, "base");
         this.ParentId = new DbChildClientAddressBook.DbChildClientDataPoints.ParentId$1(base);
      }

      @NotNull
      public final WritableDataPoint<Long> getParentId() {
         return this.ParentId;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook$DbChildClientDataPoints$ParentId$1",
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
      public static final class ParentId$1 extends WritableDataPoint<Long> {
         private final URI baseAddress;

         ParentId$1(DbClientAddressBook $base) {
            this.baseAddress = $base.getAddress().resolve("ParentId/");
         }

         @Override
         public URI getBaseAddress() {
            return this.baseAddress;
         }
      }
   }
}
