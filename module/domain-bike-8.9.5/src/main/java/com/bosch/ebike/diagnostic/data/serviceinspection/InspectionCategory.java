package com.bosch.ebike.diagnostic.data.serviceinspection;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\tH\u00c6\u0003J5\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001f\u001a\u00020 H\u0016J\t\u0010!\u001a\u00020\u0007H\u00d6\u0001R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "",
         "type",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "serialNumber",
         "",
         "categoryName",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName;",
         "(Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName;)V",
         "getCategoryName",
         "()Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName;",
         "setCategoryName",
         "(Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryName;)V",
         "getSerialNumber",
         "()Ljava/lang/String;",
         "getType",
         "()Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "getTypeVariant",
         "()Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "setTypeVariant",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;)V",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "domain-bike"
   }
)
public final class InspectionCategory {
   @NotNull
   private final InspectionCategoryType type;
   @Nullable
   private TYPE_VARIANT typeVariant;
   @Nullable
   private final String serialNumber;
   @NotNull
   private InspectionCategoryName categoryName;

   public InspectionCategory(
      @NotNull InspectionCategoryType type, @Nullable TYPE_VARIANT typeVariant, @Nullable String serialNumber, @NotNull InspectionCategoryName categoryName
   ) {
      super();
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(categoryName, "categoryName");
      this.type = type;
      this.typeVariant = typeVariant;
      this.serialNumber = serialNumber;
      this.categoryName = categoryName;
   }

   @NotNull
   public final InspectionCategoryType getType() {
      return this.type;
   }

   @Nullable
   public final TYPE_VARIANT getTypeVariant() {
      return this.typeVariant;
   }

   public final void setTypeVariant(@Nullable TYPE_VARIANT $set$$$) {
      this.typeVariant = $set$$$;
   }

   @Nullable
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   public final InspectionCategoryName getCategoryName() {
      return this.categoryName;
   }

   public final void setCategoryName(@NotNull InspectionCategoryName $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.categoryName = $set$$$;
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!Intrinsics.areEqual(this.getClass(), other != null ? other.getClass() : null)) {
         return false;
      } else {
         Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory");
         if (this.type != ((InspectionCategory)other).type) {
            return false;
         } else if (this.typeVariant != ((InspectionCategory)other).typeVariant) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.serialNumber, ((InspectionCategory)other).serialNumber)
               ? false
               : Intrinsics.areEqual(this.categoryName, ((InspectionCategory)other).categoryName);
         }
      }
   }

   @Override
   public int hashCode() {
      int result = this.type.hashCode();
      result = 31 * result + (this.typeVariant != null ? this.typeVariant.hashCode() : 0);
      result = 31 * result + (this.serialNumber != null ? this.serialNumber.hashCode() : 0);
      return 31 * result + this.categoryName.hashCode();
   }

   @NotNull
   public final InspectionCategoryType component1() {
      return this.type;
   }

   @Nullable
   public final TYPE_VARIANT component2() {
      return this.typeVariant;
   }

   @Nullable
   public final String component3() {
      return this.serialNumber;
   }

   @NotNull
   public final InspectionCategoryName component4() {
      return this.categoryName;
   }

   @NotNull
   public final InspectionCategory copy(
      @NotNull InspectionCategoryType type, @Nullable TYPE_VARIANT typeVariant, @Nullable String serialNumber, @NotNull InspectionCategoryName categoryName
   ) {
      Intrinsics.checkNotNullParameter(type, "type");
      Intrinsics.checkNotNullParameter(categoryName, "categoryName");
      return new InspectionCategory(type, typeVariant, serialNumber, categoryName);
   }

   public static InspectionCategory copy$default(
      InspectionCategory category, InspectionCategoryType type, TYPE_VARIANT typeVariant, String serialNumber, InspectionCategoryName categoryName, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         type = category.type;
      }

      if ((mask & 2) != 0) {
         typeVariant = category.typeVariant;
      }

      if ((mask & 4) != 0) {
         serialNumber = category.serialNumber;
      }

      if ((mask & 8) != 0) {
         categoryName = category.categoryName;
      }

      return category.copy(type, typeVariant, serialNumber, categoryName);
   }

   @NotNull
   @Override
   public String toString() {
      return "InspectionCategory(type="
         + this.type
         + ", typeVariant="
         + this.typeVariant
         + ", serialNumber="
         + this.serialNumber
         + ", categoryName="
         + this.categoryName
         + ")";
   }
}
