package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B!\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\u0007J\u0015\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u00c6\u0003J\u000e\u0010\u000e\u001a\u00028\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ:\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00028\u0001H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/FieldAndValue;",
         "T",
         "V",
         "",
         "field",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Field;",
         "value",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Field;Ljava/lang/Object;)V",
         "getField",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Field;",
         "getValue",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "component1",
         "component2",
         "copy",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Field;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/FieldAndValue;",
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
public final class FieldAndValue<T, V> {
   @NotNull
   private final Field<T, V> field;
   private final V value;

   public FieldAndValue(@NotNull Field<T, V> field, V value) {
      super();
      Intrinsics.checkNotNullParameter(field, "field");
      this.field = field;
      this.value = (V)value;
   }

   @NotNull
   public final Field<T, V> getField() {
      return this.field;
   }

   public final V getValue() {
      return this.value;
   }

   @NotNull
   public final Field<T, V> component1() {
      return this.field;
   }

   public final V component2() {
      return this.value;
   }

   @NotNull
   public final FieldAndValue<T, V> copy(@NotNull Field<T, V> field, V value) {
      Intrinsics.checkNotNullParameter(field, "field");
      return new FieldAndValue<>(field, (V)value);
   }

   public static FieldAndValue copy$default(FieldAndValue this$0, Field field, Object value, int mask, Object marker) {
      if ((mask & 1) != 0) {
         field = this$0.field;
      }

      if ((mask & 2) != 0) {
         value = this$0.value;
      }

      return this$0.copy(field, value);
   }

   @NotNull
   @Override
   public String toString() {
      return "FieldAndValue(field=" + this.field + ", value=" + this.value + ")";
   }

   @Override
   public int hashCode() {
      int result = this.field.hashCode();
      return result * 31 + (this.value == null ? 0 : this.value.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof FieldAndValue otherFieldAndValue)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.field, otherFieldAndValue.field) ? false : Intrinsics.areEqual(this.value, otherFieldAndValue.value);
      }
   }
}
