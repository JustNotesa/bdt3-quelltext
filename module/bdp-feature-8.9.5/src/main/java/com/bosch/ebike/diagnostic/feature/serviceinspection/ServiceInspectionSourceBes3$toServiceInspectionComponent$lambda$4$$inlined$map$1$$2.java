package com.bosch.ebike.diagnostic.feature.serviceinspection;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 3,
   xi = 48,
   d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\b",
   d2 = {
         "<anonymous>",
         "",
         "T",
         "R",
         "value",
         "emit",
         "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1",
         "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"
   }
)
public final class ServiceInspectionSourceBes3$toServiceInspectionComponent$lambda$4$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final InspectionCategoryType $category$inlined;
   final TYPE_VARIANT $typeVariant$inlined;
   final String $serialNumber$inlined;

   public ServiceInspectionSourceBes3$toServiceInspectionComponent$lambda$4$$inlined$map$1$$2(
      FlowCollector $receiver, InspectionCategoryType category, TYPE_VARIANT typeVariant, String serialNumber
   ) {
      this.$this_unsafeFlow = $receiver;
      this.$category$inlined = category;
      this.$typeVariant$inlined = typeVariant;
      this.$serialNumber$inlined = serialNumber;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation completion) {
      ServiceInspectionSourceBes3$toServiceInspectionComponent$lambda$4$$inlined$map$1$$2$$1 $continuation;
      label20: {
         if (completion instanceof ServiceInspectionSourceBes3$toServiceInspectionComponent$lambda$4$$inlined$map$1$$2$$1) {
            $continuation = (ServiceInspectionSourceBes3$toServiceInspectionComponent$lambda$4$$inlined$map$1$$2$$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new ServiceInspectionSourceBes3$toServiceInspectionComponent$lambda$4$$inlined$map$1$$2$$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector collector = $this$map_u24lambda_u2d4;
            ProductName productName = (ProductName)valuex;
            InspectionCategory inspectionCategory = new InspectionCategory(
               this.$category$inlined, this.$typeVariant$inlined, this.$serialNumber$inlined, productName.toInspectionCategoryName()
            );
            $continuation.label = 1;
            if (collector.emit(inspectionCategory, $continuation) == suspended) {
               return suspended;
            }
            break;
         }
         case 1: {
            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      return Unit.INSTANCE;
   }
}
