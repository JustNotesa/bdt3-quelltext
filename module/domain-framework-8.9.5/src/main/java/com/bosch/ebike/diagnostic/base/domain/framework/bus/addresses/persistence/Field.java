package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\t\u001a\u00020\u0005H\u00c6\u0003J\u001f\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00d6\u0003J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001J\t\u0010\u0010\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\u0011",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/persistence/Field;",
         "T",
         "V",
         "",
         "name",
         "",
         "(Ljava/lang/String;)V",
         "getName",
         "()Ljava/lang/String;",
         "component1",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-framework"
   }
)
public final class Field<T, V> {
   @NotNull
   private final String name;

   public Field(@NotNull String name) {
      super();
      Intrinsics.checkNotNullParameter(name, "name");
      this.name = name;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String component1() {
      return this.name;
   }

   @NotNull
   public final Field<T, V> copy(@NotNull String name) {
      Intrinsics.checkNotNullParameter(name, "name");
      return new Field<>(name);
   }

   public static Field copy$default(Field this$0, String name, int mask, Object marker) {
      if ((mask & 1) != 0) {
         name = this$0.name;
      }

      return this$0.copy(name);
   }

   @NotNull
   @Override
   public String toString() {
      return "Field(name=" + this.name + ")";
   }

   @Override
   public int hashCode() {
      return this.name.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof Field otherField) ? false : Intrinsics.areEqual(this.name, otherField.name);
      }
   }
}
