package com.bosch.ebike.diagnostic.feature.serviceinspection;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.feature.serviceinspection.data.BikeIdentifier;
import com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2CombiningBikeService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ProductNameService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.ABS;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Display;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Motor;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\b\u0010\u0016\u001a\u00020\u0017H\u0014J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0011J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0000\u00a2\u0006\u0002\b\u001eJ\b\u0010\u001f\u001a\u0004\u0018\u00010 J\u0018\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u00118F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/ServiceInspectionSourceBes2;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2CombiningBikeService;",
         "bikeInformationService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "productNameService",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;)V",
         "connectedComponents",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
         "getConnectedComponents",
         "()Lkotlinx/coroutines/flow/Flow;",
         "doInit",
         "",
         "getBikeIdentifier",
         "Lcom/bosch/ebike/diagnostic/feature/serviceinspection/data/BikeIdentifier;",
         "getCategoryType",
         "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategoryType;",
         "it",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "getCategoryType$bdp_feature",
         "getOemBikeId",
         "",
         "toServiceInspectionComponent",
         "bdp-feature"
   }
)
public final class ServiceInspectionSourceBes2 extends Bes2CombiningBikeService {
   @NotNull
   private final Bes2BikeInformationService bikeInformationService;
   @NotNull
   private final Bes2ProductNameService productNameService;

   @Inject
   public ServiceInspectionSourceBes2(
      @NotNull Bes2BikeInformationService bikeInformationService,
      @NotNull Bes2DisplayInformationService display,
      @NotNull Bes2MotorInformationService motor,
      @Named("BBP1") @NotNull Bes2BatteryInformationService battery1,
      @Named("BBP2") @NotNull Bes2BatteryInformationService battery2,
      @NotNull Bes2AbsInformationService abs,
      @NotNull Bes2ProductNameService productNameService
   ) {
      super(CollectionsKt.listOf(new Bes2CombiningBikeService[]{bikeInformationService, productNameService}), display, motor, battery1, battery2, abs);
      Intrinsics.checkNotNullParameter(bikeInformationService, "bikeInformationService");
      Intrinsics.checkNotNullParameter(display, "display");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(battery1, "battery1");
      Intrinsics.checkNotNullParameter(battery2, "battery2");
      Intrinsics.checkNotNullParameter(abs, "abs");
      Intrinsics.checkNotNullParameter(productNameService, "productNameService");
      this.bikeInformationService = bikeInformationService;
      this.productNameService = productNameService;
   }

   @NotNull
   public final Flow<List<InspectionCategory>> getConnectedComponents() {
      Flow $this$flatMapLatest$iv = this.bikeInformationService.getConnectedComponents();
      return FlowKt.transformLatest($this$flatMapLatest$iv, new ServiceInspectionSourceBes2$special$$inlined$flatMapLatest$1(null, this));
   }

   private final Flow<InspectionCategory> toServiceInspectionComponent(Bes2Component it) {
      Bes2ComponentInformationService infoService = this.getInformationService(it);
      TYPE_VARIANT fallbackTypeVariant = this.getFallbackTypeVariant(it);
      InspectionCategoryType category = this.getCategoryType$bdp_feature(it);
      return FlowKt.flowCombine(
         infoService.getComponentConnectedAndReadOut(),
         this.productNameService.latestKnownProductName(it),
         new ServiceInspectionSourceBes2.toServiceInspectionComponent$1(category, infoService, fallbackTypeVariant, null)
      );
   }

   @NotNull
   public final InspectionCategoryType getCategoryType$bdp_feature(@NotNull Bes2Component it) {
      Intrinsics.checkNotNullParameter(it, "it");
      Bes2Component component = it;
      InspectionCategoryType categoryType;
      if (Intrinsics.areEqual(component, BatteryOne.INSTANCE)) {
         categoryType = InspectionCategoryType.BATTERY;
      } else if (Intrinsics.areEqual(component, BatteryTwo.INSTANCE)) {
         categoryType = InspectionCategoryType.BATTERY;
      } else if (Intrinsics.areEqual(component, Display.INSTANCE)) {
         categoryType = InspectionCategoryType.HEAD_UNIT;
      } else if (Intrinsics.areEqual(component, Motor.INSTANCE)) {
         categoryType = InspectionCategoryType.DRIVE_UNIT;
      } else {
         if (!Intrinsics.areEqual(component, ABS.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
         }

         categoryType = InspectionCategoryType.ABS;
      }

      return categoryType;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Flow<BikeIdentifier> getBikeIdentifier() {
      return FlowKt.flowCombine(
         FlowKt.filterNotNull(this.getMotor().getSerialNumberBase()),
         FlowKt.filterNotNull(this.getMotor().getPartNumberBase()),
         new ServiceInspectionSourceBes2.getBikeIdentifier$1(null)
      );
   }

   @Nullable
   public final String getOemBikeId() {
      return this.getMotor().getOemBikeId().getValue();
   }

   public static final Flow access$toServiceInspectionComponent(ServiceInspectionSourceBes2 $this, Bes2Component it) {
      return $this.toServiceInspectionComponent(it);
   }

   @DebugMetadata(
      f = "ServiceInspectionSourceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.serviceinspection.ServiceInspectionSourceBes2$getBikeIdentifier$1"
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

      getBikeIdentifier$1(Continuation $completion) {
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
         ServiceInspectionSourceBes2.getBikeIdentifier$1 lambda = new ServiceInspectionSourceBes2.getBikeIdentifier$1(p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ServiceInspectionSourceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.serviceinspection.ServiceInspectionSourceBes2$toServiceInspectionComponent$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/data/serviceinspection/InspectionCategory;",
            "conn",
            "",
            "productName",
            "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;"
      }
   )
   static final class toServiceInspectionComponent$1
      extends SuspendLambda
      implements Function3<Boolean, ProductName, Continuation<? super InspectionCategory>, Object> {
      int label;
      boolean Z$0;
      Object L$0;
      final InspectionCategoryType $category;
      final Bes2ComponentInformationService<? extends Bes2ComponentAdapter> $infoService;
      final TYPE_VARIANT $fallbackTypeVariant;

      toServiceInspectionComponent$1(
         InspectionCategoryType $category, Bes2ComponentInformationService $infoService, TYPE_VARIANT $fallbackTypeVariant, Continuation $completion
      ) {
         super(3, $completion);
         this.$category = $category;
         this.$infoService = $infoService;
         this.$fallbackTypeVariant = $fallbackTypeVariant;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean conn = this.Z$0;
               ProductName productName = (ProductName)this.L$0;
               InspectionCategory inspectionCategory;
               if (conn) {

                  InspectionCategoryType category = this.$category;
                  TYPE_VARIANT typeVariant = this.$infoService.getTypeVariant().getValue();
                  if (typeVariant == null) {
                     typeVariant = this.$fallbackTypeVariant;
                  }

                  inspectionCategory = new InspectionCategory(
                     category, typeVariant, this.$infoService.getSerialNumber().getValue(), productName.toInspectionCategoryName()
                  );
               } else {
                  inspectionCategory = (InspectionCategory)null;
               }

               return inspectionCategory;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(boolean p1, @NotNull ProductName p2, @Nullable Continuation<? super InspectionCategory> p3) {
         ServiceInspectionSourceBes2.toServiceInspectionComponent$1 lambda = new ServiceInspectionSourceBes2.toServiceInspectionComponent$1(
            this.$category, this.$infoService, this.$fallbackTypeVariant, p3
         );
         lambda.Z$0 = p1;
         lambda.L$0 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }

      @Override
      public final Object invoke(Boolean p1, ProductName p2, Continuation<? super InspectionCategory> p3) {
         return this.invoke(p1.booleanValue(), p2, p3);
      }
   }
}
