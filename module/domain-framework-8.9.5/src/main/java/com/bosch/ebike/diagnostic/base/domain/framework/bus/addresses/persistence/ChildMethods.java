package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import com.bosch.ebike.diagnostic.common.bus.Method;
import java.net.URI;
import java.util.List;
import java.util.stream.Stream;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00030\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u00020\u0005:\u0001+B\u001f\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u00a2\u0006\u0002\u0010\nR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR#\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR-\u0010\u0013\u001a\u001e\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00150\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR'\u0010\u0017\u001a\u0018\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0001\u0012\u0002\b\u00030\u0014\u0012\u0004\u0012\u00028\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u001d\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00028\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000eR'\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u001d8FX\u0086\u0084\u0002\u00a2\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00100\f\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u000eR\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00100\f\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000eR\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010&\u001a\n (*\u0004\u0018\u00010'0'\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;",
         "ChildBook",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook;",
         "ChildBeanType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildObject;",
         "",
         "base",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;",
         "cbClass",
         "Ljava/lang/Class;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbClientAddressBook;Ljava/lang/Class;)V",
         "Add",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "getAdd",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "All",
         "",
         "Ljava/util/stream/Stream;",
         "getAll",
         "GetAllByField",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/FieldAndValue;",
         "",
         "getGetAllByField",
         "GetByField",
         "getGetByField",
         "GetById",
         "",
         "getGetById",
         "Internal",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$InternalMethods;",
         "getInternal",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$InternalMethods;",
         "Internal$delegate",
         "Lkotlin/Lazy;",
         "Remove",
         "getRemove",
         "RemoveById",
         "getRemoveById",
         "methodBaseAddress",
         "Ljava/net/URI;",
         "kotlin.jvm.PlatformType",
         "getMethodBaseAddress",
         "()Ljava/net/URI;",
         "InternalMethods",
         "domain-framework"
   }
)
public class ChildMethods<ChildBook extends DbChildClientAddressBook<ChildBeanType>, ChildBeanType extends ChildObject> {
   @NotNull
   private final DbClientAddressBook<?> base;
   @NotNull
   private final Class<ChildBook> cbClass;
   private final URI methodBaseAddress;
   @NotNull
   private final Method<ChildBeanType, ChildBeanType> Add;
   @NotNull
   private final Method<ChildBeanType, Unit> Remove;
   @NotNull
   private final Method<Long, Unit> RemoveById;
   @NotNull
   private final Method<Unit, Stream<ChildBook>> All;
   @NotNull
   private final Method<Long, ChildBeanType> GetById;
   @NotNull
   private final Method<FieldAndValue<ChildBeanType, ?>, ChildBeanType> GetByField;
   @NotNull
   private final Method<FieldAndValue<ChildBeanType, ?>, List<ChildBeanType>> GetAllByField;
   @NotNull
   private final Lazy Internal$delegate;

   public ChildMethods(@NotNull DbClientAddressBook<?> base, @NotNull Class<ChildBook> cbClass) {
      super();
      Intrinsics.checkNotNullParameter(base, "base");
      Intrinsics.checkNotNullParameter(cbClass, "cbClass");
      this.base = base;
      this.cbClass = cbClass;
      this.methodBaseAddress = this.base.getAddress().resolve(this.cbClass.getSimpleName() + "/");
      this.Add = new ChildMethods.Add$1<>(this);
      this.Remove = new ChildMethods.Remove$1<>(this);
      this.RemoveById = new ChildMethods.RemoveById$1<>(this);
      this.All = new ChildMethods.All$1<>(this);
      this.GetById = new ChildMethods.GetById$1<>(this);
      this.GetByField = new ChildMethods.GetByField$1<>(this);
      this.GetAllByField = new ChildMethods.GetAllByField$1<>(this);
      this.Internal$delegate = LazyKt.lazy((Function0<? extends ChildMethods.InternalMethods<ChildBook, ChildBeanType>>)(new ChildMethods.Internal$2<>(this)));
   }

   public final URI getMethodBaseAddress() {
      return this.methodBaseAddress;
   }

   @NotNull
   public final Method<ChildBeanType, ChildBeanType> getAdd() {
      return this.Add;
   }

   @NotNull
   public final Method<ChildBeanType, Unit> getRemove() {
      return this.Remove;
   }

   @NotNull
   public final Method<Long, Unit> getRemoveById() {
      return this.RemoveById;
   }

   @NotNull
   public final Method<Unit, Stream<ChildBook>> getAll() {
      return this.All;
   }

   @NotNull
   public final Method<Long, ChildBeanType> getGetById() {
      return this.GetById;
   }

   @NotNull
   public final Method<FieldAndValue<ChildBeanType, ?>, ChildBeanType> getGetByField() {
      return this.GetByField;
   }

   @NotNull
   public final Method<FieldAndValue<ChildBeanType, ?>, List<ChildBeanType>> getGetAllByField() {
      return this.GetAllByField;
   }

   @NotNull
   public final ChildMethods.InternalMethods<ChildBook, ChildBeanType> getInternal() {
      Lazy var1 = this.Internal$delegate;
      return (ChildMethods.InternalMethods<ChildBook, ChildBeanType>)var1.getValue();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0001R\u001c\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$Add$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class Add$1<ChildBeanType extends ChildObject, ChildBook extends DbChildClientAddressBook<ChildBeanType>>
      extends Method<ChildBeanType, ChildBeanType> {
      private final URI baseAddress;

      Add$1(ChildMethods<ChildBook, ChildBeanType> $receiver) {
         this.baseAddress = $receiver.getMethodBaseAddress().resolve("Add/");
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
      d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$All$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "Ljava/util/stream/Stream;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class All$1<ChildBook extends DbChildClientAddressBook<ChildBeanType>, ChildBeanType extends ChildObject>
      extends Method<Unit, Stream<ChildBook>> {
      private final URI baseAddress;

      All$1(ChildMethods<ChildBook, ChildBeanType> $receiver) {
         this.baseAddress = $receiver.getMethodBaseAddress().resolve("All/");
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
      d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u001e\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$GetAllByField$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/FieldAndValue;",
            "",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class GetAllByField$1<ChildBeanType extends ChildObject, ChildBook extends DbChildClientAddressBook<ChildBeanType>>
      extends Method<FieldAndValue<ChildBeanType, ?>, List<ChildBeanType>> {
      private final URI baseAddress;

      GetAllByField$1(ChildMethods<ChildBook, ChildBeanType> $receiver) {
         this.baseAddress = $receiver.getMethodBaseAddress().resolve("GetAllByField/");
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
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u0018\u0012\u000e\u0012\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00028\u00000\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$GetByField$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/FieldAndValue;",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class GetByField$1<ChildBeanType extends ChildObject, ChildBook extends DbChildClientAddressBook<ChildBeanType>>
      extends Method<FieldAndValue<ChildBeanType, ?>, ChildBeanType> {
      private final URI baseAddress;

      GetByField$1(ChildMethods<ChildBook, ChildBeanType> $receiver) {
         this.baseAddress = $receiver.getMethodBaseAddress().resolve("GetByField/");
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
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$GetById$1",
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
   public static final class GetById$1<ChildBeanType extends ChildObject, ChildBook extends DbChildClientAddressBook<ChildBeanType>>
      extends Method<Long, ChildBeanType> {
      private final URI baseAddress;

      GetById$1(ChildMethods<ChildBook, ChildBeanType> $receiver) {
         this.baseAddress = $receiver.getMethodBaseAddress().resolve("GetById/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00030\u0004\"\b\b\u0001\u0010\u0003*\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$InternalMethods;",
            "ChildBook",
            "ChildBeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildObject;",
            "invoke"
      }
   )
   static final class Internal$2<ChildBook extends DbChildClientAddressBook<ChildBeanType>, ChildBeanType extends ChildObject>
      extends Lambda
      implements Function0<ChildMethods.InternalMethods<ChildBook, ChildBeanType>> {
      final ChildMethods<ChildBook, ChildBeanType> this$0;

      Internal$2(ChildMethods<ChildBook, ChildBeanType> $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ChildMethods.InternalMethods<ChildBook, ChildBeanType> invoke() {
         return new ChildMethods.InternalMethods<>(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u000e\b\u0002\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00030\u0002*\b\b\u0003\u0010\u0003*\u00020\u00042\u00020\u0005B\u0019\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007\u00a2\u0006\u0002\u0010\bJ\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007H\u00c6\u0003J+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007H\u00c6\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR)\u0010\u000e\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000f\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR)\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u000f0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u00a8\u0006\u001f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$InternalMethods;",
            "ChildBook",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientAddressBook;",
            "ChildBeanType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildObject;",
            "",
            "owner",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;",
            "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;)V",
            "LoadFromDb",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "getLoadFromDb",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "ManageParticipant",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientParticipant;",
            "getManageParticipant",
            "UnmanageParticipant",
            "",
            "getUnmanageParticipant",
            "getOwner",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods;",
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
   public static final class InternalMethods<ChildBook extends DbChildClientAddressBook<ChildBeanType>, ChildBeanType extends ChildObject> {
      @NotNull
      private final ChildMethods<ChildBook, ChildBeanType> owner;
      @NotNull
      private final Method<Long, DbChildClientParticipant<ChildBook, ChildBeanType>> UnmanageParticipant;
      @NotNull
      private final Method<DbChildClientParticipant<ChildBook, ChildBeanType>, Unit> ManageParticipant;
      @NotNull
      private final Method<ChildBeanType, Unit> LoadFromDb;

      public InternalMethods(@NotNull ChildMethods<ChildBook, ChildBeanType> owner) {
         super();
         Intrinsics.checkNotNullParameter(owner, "owner");
         this.owner = owner;
         this.UnmanageParticipant = new ChildMethods.InternalMethods.UnmanageParticipant$1<>(this);
         this.ManageParticipant = new ChildMethods.InternalMethods.ManageParticipant$1<>(this);
         this.LoadFromDb = new ChildMethods.InternalMethods.LoadFromDb$1<>(this);
      }

      @NotNull
      public final ChildMethods<ChildBook, ChildBeanType> getOwner() {
         return this.owner;
      }

      @NotNull
      public final Method<Long, DbChildClientParticipant<ChildBook, ChildBeanType>> getUnmanageParticipant() {
         return this.UnmanageParticipant;
      }

      @NotNull
      public final Method<DbChildClientParticipant<ChildBook, ChildBeanType>, Unit> getManageParticipant() {
         return this.ManageParticipant;
      }

      @NotNull
      public final Method<ChildBeanType, Unit> getLoadFromDb() {
         return this.LoadFromDb;
      }

      @NotNull
      public final ChildMethods<ChildBook, ChildBeanType> component1() {
         return this.owner;
      }

      @NotNull
      public final ChildMethods.InternalMethods<ChildBook, ChildBeanType> copy(@NotNull ChildMethods<ChildBook, ChildBeanType> owner) {
         Intrinsics.checkNotNullParameter(owner, "owner");
         return new ChildMethods.InternalMethods<>(owner);
      }

      public static ChildMethods.InternalMethods copy$default(ChildMethods.InternalMethods var0, ChildMethods var1, int var2, Object var3) {
         if ((var2 & 1) != 0) {
            var1 = var0.owner;
         }

         return var0.copy(var1);
      }

      @NotNull
      @Override
      public String toString() {
         return "InternalMethods(owner=" + this.owner + ")";
      }

      @Override
      public int hashCode() {
         return this.owner.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof ChildMethods.InternalMethods var2) ? false : Intrinsics.areEqual(this.owner, var2.owner);
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$InternalMethods$LoadFromDb$1",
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
      public static final class LoadFromDb$1<ChildBeanType extends ChildObject, ChildBook extends DbChildClientAddressBook<ChildBeanType>>
         extends Method<ChildBeanType, Unit> {
         private final URI baseAddress;

         LoadFromDb$1(ChildMethods.InternalMethods<ChildBook, ChildBeanType> $receiver) {
            this.baseAddress = $receiver.getOwner().getMethodBaseAddress().resolve("LoadFromDb/");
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
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$InternalMethods$ManageParticipant$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientParticipant;",
               "",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class ManageParticipant$1<ChildBook extends DbChildClientAddressBook<ChildBeanType>, ChildBeanType extends ChildObject>
         extends Method<DbChildClientParticipant<ChildBook, ChildBeanType>, Unit> {
         private final URI baseAddress;

         ManageParticipant$1(ChildMethods.InternalMethods<ChildBook, ChildBeanType> $receiver) {
            this.baseAddress = $receiver.getOwner().getMethodBaseAddress().resolve("Add/");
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
         d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u001a\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
         d2 = {
               "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$InternalMethods$UnmanageParticipant$1",
               "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
               "",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/DbChildClientParticipant;",
               "baseAddress",
               "Ljava/net/URI;",
               "kotlin.jvm.PlatformType",
               "getBaseAddress",
               "()Ljava/net/URI;",
               "domain-framework"
         }
      )
      public static final class UnmanageParticipant$1<ChildBook extends DbChildClientAddressBook<ChildBeanType>, ChildBeanType extends ChildObject>
         extends Method<Long, DbChildClientParticipant<ChildBook, ChildBeanType>> {
         private final URI baseAddress;

         UnmanageParticipant$1(ChildMethods.InternalMethods<ChildBook, ChildBeanType> $receiver) {
            this.baseAddress = $receiver.getOwner().getMethodBaseAddress().resolve("Add/");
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
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00020\u0001R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$Remove$1",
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
   public static final class Remove$1<ChildBeanType extends ChildObject, ChildBook extends DbChildClientAddressBook<ChildBeanType>>
      extends Method<ChildBeanType, Unit> {
      private final URI baseAddress;

      Remove$1(ChildMethods<ChildBook, ChildBeanType> $receiver) {
         this.baseAddress = $receiver.getMethodBaseAddress().resolve("Remove/");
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
      d1 = "\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u001c\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/ChildMethods$RemoveById$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
            "",
            "",
            "baseAddress",
            "Ljava/net/URI;",
            "kotlin.jvm.PlatformType",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-framework"
      }
   )
   public static final class RemoveById$1<ChildBook extends DbChildClientAddressBook<ChildBeanType>, ChildBeanType extends ChildObject>
      extends Method<Long, Unit> {
      private final URI baseAddress;

      RemoveById$1(ChildMethods<ChildBook, ChildBeanType> $receiver) {
         this.baseAddress = $receiver.getMethodBaseAddress().resolve("Remove/");
      }

      @Override
      public URI getBaseAddress() {
         return this.baseAddress;
      }
   }
}
