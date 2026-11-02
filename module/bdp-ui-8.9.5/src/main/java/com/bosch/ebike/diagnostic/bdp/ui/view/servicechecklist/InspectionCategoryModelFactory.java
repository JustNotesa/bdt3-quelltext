package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName.Empty;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName.Given;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName.NotAvailable;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryName.UnknownName;
import com.google.inject.Inject;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import javafx.beans.value.ObservableStringValue;
import javafx.scene.image.Image;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\"\u0010\t\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0010\u0010\u0013\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicechecklist/InspectionCategoryModelFactory;",
         "",
         "propertiesFactory",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "(Lcom/bosch/ebike/diagnostic/base/ui/i18n/BdPropertiesFactory;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;)V",
         "inspectionCategoryTexts",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicechecklist/InspectionCategoryTexts;",
         "createInstanceFor",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicechecklist/InspectionCategoryModel;",
         "inspectionCategory",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "type",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "typeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "serialNumber",
         "",
         "getTextForInspectionCategory",
         "Ljavafx/beans/value/ObservableStringValue;",
         "getTextForProductName",
         "Companion",
         "bdp-ui"
   }
)
public final class InspectionCategoryModelFactory {
   @NotNull
   public static final InspectionCategoryModelFactory.Companion Companion = new InspectionCategoryModelFactory.Companion(null);
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final InspectionCategoryTexts inspectionCategoryTexts;
   private static final StringBinding DEFAULT_TEXT = Bindings.createStringBinding(InspectionCategoryModelFactory::DEFAULT_TEXT$lambda$0);

   @Inject
   public InspectionCategoryModelFactory(@NotNull BdPropertiesFactory propertiesFactory, @NotNull SharedProperties sharedProperties) {
      super();
      Intrinsics.checkNotNullParameter(propertiesFactory, "propertiesFactory");
      Intrinsics.checkNotNullParameter(sharedProperties, "sharedProperties");
      this.sharedProperties = sharedProperties;
      TextProperties categoryTexts = propertiesFactory.createTextProperties(InspectionCategoryTexts.class);
      Intrinsics.checkNotNullExpressionValue(categoryTexts, "propertiesFactory.create\u2026ategoryTexts::class.java)");
      this.inspectionCategoryTexts = (InspectionCategoryTexts)categoryTexts;
   }

   @NotNull
   public final InspectionCategoryModel createInstanceFor(@NotNull InspectionCategory inspectionCategory) {
      Intrinsics.checkNotNullParameter(inspectionCategory, "inspectionCategory");
      if (inspectionCategory.getType() == InspectionCategoryType.MISC) {
         return new InspectionCategoryModel(inspectionCategory, null, this.getTextForInspectionCategory(inspectionCategory));
      }

      Image image = this.sharedProperties.typeVariantToIcon(inspectionCategory.getTypeVariant());
      return new InspectionCategoryModel(inspectionCategory, image, this.getTextForInspectionCategory(inspectionCategory));
   }

   @NotNull
   public final InspectionCategoryModel createInstanceFor(
      @NotNull InspectionCategoryType type, @Nullable TYPE_VARIANT typeVariant, @Nullable String serialNumber
   ) {
      Intrinsics.checkNotNullParameter(type, "type");
      InspectionCategory category = new InspectionCategory(type, typeVariant, serialNumber, Empty.INSTANCE);
      return this.createInstanceFor(category);
   }

   @NotNull
   public final ObservableStringValue getTextForInspectionCategory(@Nullable InspectionCategory inspectionCategory) {
      if (inspectionCategory == null) {
         StringBinding defaultText = DEFAULT_TEXT;
         Intrinsics.checkNotNullExpressionValue(DEFAULT_TEXT, "DEFAULT_TEXT");
         return defaultText;
      }

      StringBinding categoryText = switch (InspectionCategoryModelFactory.WhenMappings.$EnumSwitchMapping$0[inspectionCategory.getType().ordinal()]) {
         case 1 -> this.inspectionCategoryTexts.display();
         case 2 -> this.inspectionCategoryTexts.battery();
         case 3 -> this.inspectionCategoryTexts.driveUnit();
         case 4 -> this.inspectionCategoryTexts.abs();
         case 5 -> this.inspectionCategoryTexts.bcm();
         case 6 -> this.inspectionCategoryTexts.misc();
         case 7 -> this.inspectionCategoryTexts.remote();
         case 8 -> this.inspectionCategoryTexts.remote();
         case 9 -> this.inspectionCategoryTexts.display();
         default -> DEFAULT_TEXT;
      };
      String productName = this.getTextForProductName(inspectionCategory);
      Object[] concatArgs = new Object[]{categoryText, " ", productName};
      StringExpression concatExpression = Bindings.concat(concatArgs);
      Intrinsics.checkNotNullExpressionValue(concatExpression, "concat(categoryText, \" \", productName)");
      return concatExpression;
   }

   private final String getTextForProductName(InspectionCategory inspectionCategory) {
      InspectionCategoryName p = inspectionCategory.getCategoryName();
      String productName;
      if (p instanceof Given) {
         productName = ((Given)p).getName();
      } else if (Intrinsics.areEqual(p, NotAvailable.INSTANCE)) {
         productName = this.sharedProperties.getTextProperty().notAvailable().get();
         Intrinsics.checkNotNullExpressionValue(productName, "sharedProperties.textProperty.notAvailable().get()");
      } else if (Intrinsics.areEqual(p, UnknownName.INSTANCE)) {
         productName = this.sharedProperties.getTextProperty().unknownName().get();
         Intrinsics.checkNotNullExpressionValue(productName, "sharedProperties.textProperty.unknownName().get()");
      } else {
         if (!Intrinsics.areEqual(p, Empty.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         productName = "";
      }

      return productName;
   }

   private static final String DEFAULT_TEXT$lambda$0() {
      return "";
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicechecklist/InspectionCategoryModelFactory$Companion;",
            "",
            "()V",
            "DEFAULT_TEXT",
            "Ljavafx/beans/binding/StringBinding;",
            "kotlin.jvm.PlatformType",
            "bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] enumSwitchMapping = new int[InspectionCategoryType.values().length];
         enumSwitchMapping[InspectionCategoryType.HEAD_UNIT.ordinal()] = 1;
         enumSwitchMapping[InspectionCategoryType.BATTERY.ordinal()] = 2;
         enumSwitchMapping[InspectionCategoryType.DRIVE_UNIT.ordinal()] = 3;
         enumSwitchMapping[InspectionCategoryType.ABS.ordinal()] = 4;
         enumSwitchMapping[InspectionCategoryType.BCM.ordinal()] = 5;
         enumSwitchMapping[InspectionCategoryType.MISC.ordinal()] = 6;
         enumSwitchMapping[InspectionCategoryType.REMOTE.ordinal()] = 7;
         enumSwitchMapping[InspectionCategoryType.REMOTE_BLE.ordinal()] = 8;
         enumSwitchMapping[InspectionCategoryType.HEAD_UNIT_BLE.ordinal()] = 9;
         $EnumSwitchMapping$0 = enumSwitchMapping;
      }
   }
}
