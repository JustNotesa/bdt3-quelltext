package com.bosch.ebike.diagnostic.domain.common.productname;

import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006J\b\u0010\u0002\u001a\u00020\u0003H&\u0082\u0001\u0003\u0007\b\t\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "",
         "toInspectionCategoryName",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName;",
         "Given",
         "NotAvailable",
         "UnknownName",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName$Given;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName$NotAvailable;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName$UnknownName;",
         "eds-domain"
   }
)
public sealed interface ProductName permits ProductName.Given, ProductName.NotAvailable, ProductName.UnknownName {
   @NotNull
   InspectionCategoryName toInspectionCategoryName();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName$Given;",
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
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
            "",
            "hashCode",
            "",
            "toInspectionCategoryName",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName$Given;",
            "toString",
            "eds-domain"
      }
   )
   final class Given implements ProductName {
      @NotNull
      private final String name;

      public Given(@NotNull String name) {
         super();
         Intrinsics.checkNotNullParameter(name, "name");
         this.name = name;
      }

      @NotNull
      public final String getName() {
         return this.name;
      }

      @NotNull
      @Override
      public String toString() {
         return this.name;
      }

      @NotNull
      public InspectionCategoryName.Given toInspectionCategoryName() {
         return new InspectionCategoryName.Given(this.name);
      }

      @NotNull
      public final String component1() {
         return this.name;
      }

      @NotNull
      public final ProductName.Given copy(@NotNull String name) {
         Intrinsics.checkNotNullParameter(name, "name");
         return new ProductName.Given(name);
      }

      public static ProductName.Given copy$default(ProductName.Given this$0, String name, int mask, Object marker) {
         if ((mask & 1) != 0) {
            name = this$0.name;
         }

         return this$0.copy(name);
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
            return !(other instanceof ProductName.Given otherGiven) ? false : Intrinsics.areEqual(this.name, otherGiven.name);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName$NotAvailable;",
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
            "()V",
            "toInspectionCategoryName",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName$NotAvailable;",
            "eds-domain"
      }
   )
   final class NotAvailable implements ProductName {
      @NotNull
      public static final ProductName.NotAvailable INSTANCE = new ProductName.NotAvailable();

      private NotAvailable() {
      }

      @NotNull
      public InspectionCategoryName.NotAvailable toInspectionCategoryName() {
         return InspectionCategoryName.NotAvailable.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName$UnknownName;",
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
            "()V",
            "toInspectionCategoryName",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName$UnknownName;",
            "eds-domain"
      }
   )
   final class UnknownName implements ProductName {
      @NotNull
      public static final ProductName.UnknownName INSTANCE = new ProductName.UnknownName();

      private UnknownName() {
      }

      @NotNull
      public InspectionCategoryName.UnknownName toInspectionCategoryName() {
         return InspectionCategoryName.UnknownName.INSTANCE;
      }
   }
}
