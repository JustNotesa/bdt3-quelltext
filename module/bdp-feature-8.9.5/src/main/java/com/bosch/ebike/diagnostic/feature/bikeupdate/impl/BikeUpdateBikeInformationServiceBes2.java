package com.bosch.ebike.diagnostic.feature.bikeupdate.impl;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfoBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.service.bes2.Bes2AbsInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BatteryInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2CombiningBikeService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2DisplayInformationService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.ABS;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryOne;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.BatteryTwo;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Display;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component.Motor;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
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

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B;\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0014J\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0013\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014J\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u0014J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes2;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2CombiningBikeService;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;)V",
         "doInit",
         "",
         "getComponentInfos",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "component",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/IbdUpdateComponentIdBes2;",
         "getComponentInfosNow",
         "getComponentsInApplication",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "getCoreComponents",
         "getFallbackType",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE;",
         "getUpdatableComponents",
         "bdp-feature"
   }
)
public final class BikeUpdateBikeInformationServiceBes2 extends Bes2CombiningBikeService {
   @NotNull
   private final Bes2BikeInformationService bike;

   @Inject
   private BikeUpdateBikeInformationServiceBes2(
      Bes2DisplayInformationService display,
      Bes2MotorInformationService motor,
      @Named("BBP1") Bes2BatteryInformationService battery1,
      @Named("BBP2") Bes2BatteryInformationService battery2,
      Bes2AbsInformationService abs,
      Bes2BikeInformationService bike
   ) {
      super(CollectionsKt.listOf(bike), display, motor, battery1, battery2, abs);
      this.bike = bike;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final List<IbdUpdateComponentId> getUpdatableComponents() {
      List updatableComponents;
      if (this.getDisplay().isUpdatable()) {
         IbdUpdateComponentIdBes2[] componentIdsWithDisplay = new IbdUpdateComponentIdBes2[]{
            new IbdUpdateComponentIdBes2(Display.INSTANCE),
            new IbdUpdateComponentIdBes2(BatteryOne.INSTANCE),
            new IbdUpdateComponentIdBes2(BatteryTwo.INSTANCE),
            new IbdUpdateComponentIdBes2(Motor.INSTANCE),
            new IbdUpdateComponentIdBes2(ABS.INSTANCE)
         };
         updatableComponents = CollectionsKt.listOf(componentIdsWithDisplay);
      } else {
         IbdUpdateComponentIdBes2[] componentIdsWithoutDisplay = new IbdUpdateComponentIdBes2[]{
            new IbdUpdateComponentIdBes2(BatteryOne.INSTANCE),
            new IbdUpdateComponentIdBes2(BatteryTwo.INSTANCE),
            new IbdUpdateComponentIdBes2(Motor.INSTANCE),
            new IbdUpdateComponentIdBes2(ABS.INSTANCE)
         };
         updatableComponents = CollectionsKt.listOf(componentIdsWithoutDisplay);
      }

      return updatableComponents;
   }

   @NotNull
   public final List<IbdUpdateComponentId> getCoreComponents() {
      Iterable $this$map$iv = this.bike.getCoreComponentsNow();
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes2Component it = (Bes2Component)item$iv$iv;
         Collection componentIds = destination$iv$iv;
         componentIds.add(new IbdUpdateComponentIdBes2(it));
      }

      return (List<IbdUpdateComponentId>)destination$iv$iv;
   }

   @NotNull
   public final Flow<BikeUpdateComponentInfo> getComponentInfos(@NotNull IbdUpdateComponentIdBes2 component) {
      Intrinsics.checkNotNullParameter(component, "component");
      Bes2ComponentInformationService informationService = this.getInformationService(component.getBase());
      return FlowKt.combine(
         informationService.getConnectedState(),
         informationService.getTypeVariant(),
         new BikeUpdateBikeInformationServiceBes2.getComponentInfos$1(this, component, null)
      );
   }

   @NotNull
   public final BikeUpdateComponentInfo getComponentInfosNow(@NotNull IbdUpdateComponentIdBes2 component) {
      Intrinsics.checkNotNullParameter(component, "component");
      Bes2ComponentInformationService informationService = this.getInformationService(component.getBase());
      BikeUpdateComponentInfoBes2 componentInfo;
      EConnectedState connectedState = (EConnectedState)informationService.getConnectedState().getValue();
      TYPE_VARIANT typeVariant = (TYPE_VARIANT)informationService.getTypeVariant().getValue();
      if (typeVariant == null) {
         typeVariant = this.getFallbackTypeVariant(component.getBase());
      }

      componentInfo = new BikeUpdateComponentInfoBes2(connectedState, typeVariant);
      return componentInfo;
   }

   @NotNull
   public final List<IbdUpdateComponentId> getComponentsInApplication() {
      Iterable $this$map$iv = this.bike.getConnectedComponentsInApplication();
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes2Component it = (Bes2Component)item$iv$iv;
         Collection componentIds = destination$iv$iv;
         componentIds.add(new IbdUpdateComponentIdBes2(it));
      }

      return (List<IbdUpdateComponentId>)destination$iv$iv;
   }

   @NotNull
   public final TYPE getFallbackType(@NotNull IbdUpdateComponentIdBes2 component) {
      Intrinsics.checkNotNullParameter(component, "component");
      TYPE fallbackType = this.getFallbackTypeVariant(component.getBase()).getType();
      Intrinsics.checkNotNullExpressionValue(fallbackType, "getFallbackTypeVariant(component.base).type");
      return fallbackType;
   }

   public static final TYPE_VARIANT access$getFallbackTypeVariant(BikeUpdateBikeInformationServiceBes2 $this, Bes2Component comp) {
      return $this.getFallbackTypeVariant(comp);
   }

   @DebugMetadata(
      f = "BikeUpdateBikeInformationServiceBes2.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateBikeInformationServiceBes2$getComponentInfos$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfoBes2;",
            "connectedState",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
            "typeVariant",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;"
      }
   )
   static final class getComponentInfos$1
      extends SuspendLambda
      implements Function3<EConnectedState, TYPE_VARIANT, Continuation<? super BikeUpdateComponentInfoBes2>, Object> {
      int label;
      Object L$0;
      Object L$1;
      final BikeUpdateBikeInformationServiceBes2 this$0;
      final IbdUpdateComponentIdBes2 $component;

      getComponentInfos$1(BikeUpdateBikeInformationServiceBes2 $receiver, IbdUpdateComponentIdBes2 $component, Continuation $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
         this.$component = $component;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState connectedState = (EConnectedState)this.L$0;
               TYPE_VARIANT typeVariant = (TYPE_VARIANT)this.L$1;
               BikeUpdateComponentInfoBes2 componentInfo;
               TYPE_VARIANT typeVariantOrFallback = typeVariant;
               if (typeVariant == null) {
                  typeVariantOrFallback = BikeUpdateBikeInformationServiceBes2.access$getFallbackTypeVariant(this.this$0, this.$component.getBase());
               }

               componentInfo = new BikeUpdateComponentInfoBes2(connectedState, typeVariantOrFallback);
               return componentInfo;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, @Nullable TYPE_VARIANT p2, @Nullable Continuation<? super BikeUpdateComponentInfoBes2> p3) {
         BikeUpdateBikeInformationServiceBes2.getComponentInfos$1 lambda = new BikeUpdateBikeInformationServiceBes2.getComponentInfos$1(
            this.this$0, this.$component, p3
         );
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }
}
