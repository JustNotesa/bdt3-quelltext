package com.bosch.ebike.diagnostic.feature.softwareupdate;

import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ProductNameService;
import com.google.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/softwareupdate/SoftwareUpdateResultSourceBes2;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;)V",
         "doInit",
         "",
         "getBikeIdentifier",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "bdp-feature"
   }
)
public final class SoftwareUpdateResultSourceBes2 extends AbstractService {
   @NotNull
   private final Bes2BikeInformationService bikeInformationService;
   @NotNull
   private final Bes2MotorInformationService motor;
   @NotNull
   private final Bes2ProductNameService productNameService;

   @Inject
   public SoftwareUpdateResultSourceBes2(
      @NotNull Bes2BikeInformationService bikeInformationService,
      @NotNull Bes2MotorInformationService motor,
      @NotNull Bes2ProductNameService productNameService
   ) {
      Intrinsics.checkNotNullParameter(bikeInformationService, "bikeInformationService");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(productNameService, "productNameService");
      AbstractService[] var4 = new AbstractService[]{bikeInformationService, motor, productNameService};
      super(CollectionsKt.listOf(var4));
      this.bikeInformationService = bikeInformationService;
      this.motor = motor;
      this.productNameService = productNameService;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Flow<BikeIdentifier> getBikeIdentifier() {
      return FlowKt.flowCombine(
         FlowKt.filterNotNull(this.motor.getSerialNumberBase()),
         FlowKt.filterNotNull(this.motor.getPartNumberBase()),
         new SoftwareUpdateResultSourceBes2.getBikeIdentifier$1(null)
      );
   }

   @DebugMetadata(
      f = "SoftwareUpdateResultSourceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.softwareupdate.SoftwareUpdateResultSourceBes2$getBikeIdentifier$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier$Bes2BikeIdentifier;", "s", "", "p"}
   )
   static final class getBikeIdentifier$1
      extends SuspendLambda
      implements Function3<String, String, Continuation<? super BikeIdentifier.Bes2BikeIdentifier>, Object> {
      int label;
      Object L$0;
      Object L$1;

      getBikeIdentifier$1(Continuation<? super SoftwareUpdateResultSourceBes2.getBikeIdentifier$1> $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               String s = (String)this.L$0;
               String p = (String)this.L$1;
               return new BikeIdentifier.Bes2BikeIdentifier(s, p);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull String p1, @NotNull String p2, @Nullable Continuation<? super BikeIdentifier.Bes2BikeIdentifier> p3) {
         SoftwareUpdateResultSourceBes2.getBikeIdentifier$1 var4 = new SoftwareUpdateResultSourceBes2.getBikeIdentifier$1(p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }
}
