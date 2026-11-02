package com.bosch.ebike.diagnostic.feature.releaseset.api;

import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.BduApplications;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BikeInformation;
import com.vdurmont.semver4j.Semver;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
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
public final class ReleaseSetServiceBes3$doInit$$inlined$map$1$$2<T> implements FlowCollector {
   final FlowCollector $this_unsafeFlow;
   final ReleaseSetServiceBes3 this$0;

   public ReleaseSetServiceBes3$doInit$$inlined$map$1$$2(FlowCollector $receiver, ReleaseSetServiceBes3 service) {
      this.$this_unsafeFlow = $receiver;
      this.this$0 = service;
   }

   @Nullable
   @Override
   public final Object emit(Object value, @NotNull Continuation completion) {
      ReleaseSetServiceBes3$doInit$$inlined$map$1$$2$$1 $continuation;
      label25: {
         if (completion instanceof ReleaseSetServiceBes3$doInit$$inlined$map$1$$2$$1) {
            $continuation = (ReleaseSetServiceBes3$doInit$$inlined$map$1$$2$$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new ReleaseSetServiceBes3$doInit$$inlined$map$1$$2$$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Object valuex = value;
            FlowCollector $this$map_u24lambda_u2d4 = this.$this_unsafeFlow;
            FlowCollector collector = $this$map_u24lambda_u2d4;
            ReleaseSetServiceBes3.InternalBikeInfos internalBikeInfos = (ReleaseSetServiceBes3.InternalBikeInfos)valuex;
            Map componentInfos = internalBikeInfos.component1();
            BduApplications bduAppls = internalBikeInfos.component2();
            String brandId = internalBikeInfos.component3();
            Pair idPair = internalBikeInfos.component4();
            BikeCategoryEnum bikeCategory = internalBikeInfos.component5();
            BikeInformation bikeInformation;
            if (componentInfos != null) {
               UUID bikeId = (UUID)idPair.getFirst();
               String oemBikeId = (String)idPair.getSecond();
               Semver bdpVersion = ReleaseSetServiceBes3.access$getBdpVersion(this.this$0);
               Intrinsics.checkNotNullExpressionValue(bdpVersion, "getBdpVersion()");
               bikeInformation = new BikeInformation(componentInfos, bduAppls, brandId, bikeId, oemBikeId, bikeCategory, bdpVersion);
            } else {
               bikeInformation = (BikeInformation)null;
            }

            $continuation.label = 1;
            if (collector.emit(bikeInformation, $continuation) == suspended) {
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
