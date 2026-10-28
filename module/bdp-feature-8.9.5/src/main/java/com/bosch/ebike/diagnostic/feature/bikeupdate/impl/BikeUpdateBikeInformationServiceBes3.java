package com.bosch.ebike.diagnostic.feature.bikeupdate.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfo;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfoBes3;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.feature.util.Bes3FallbackTypeVariant;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Motor;
import com.google.inject.Inject;
import com.google.inject.Singleton;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes3;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "doInit",
         "",
         "getComponentInfos",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "component",
         "Lcom/bosch/ebike/diagnostic/service/bes3/IbdUpdateComponentIdBes3;",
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
public final class BikeUpdateBikeInformationServiceBes3 extends AbstractService {
   @NotNull
   private final Bus bus;

   @Inject
   private BikeUpdateBikeInformationServiceBes3(Bus bus) {
      super(CollectionsKt.emptyList());
      this.bus = bus;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final List<IbdUpdateComponentId> getUpdatableComponents() {
      Iterable $this$map$iv = Bes3Component.Companion.getValues();
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component p0 = (Bes3Component)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$BikeUpdateBikeInformationServiceBes3$getUpdatableComponents$1 = 0;
         var10.add(new IbdUpdateComponentIdBes3(p0));
      }

      return (List<IbdUpdateComponentId>)destination$iv$iv;
   }

   @NotNull
   public final List<IbdUpdateComponentId> getCoreComponents() {
      List absIfConfigured = Intrinsics.areEqual(this.bus.read(DriveUnit.INSTANCE.getDataPoints().getFrontAntiLockBrakeSystemAssembled()), true)
         ? CollectionsKt.listOf(AntiLockBrakeSystem.INSTANCE)
         : CollectionsKt.emptyList();
      Iterable $this$map$iv = CollectionsKt.plus(absIfConfigured, Motor.INSTANCE);
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes3Component p0 = (Bes3Component)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int $i$a$$map$BikeUpdateBikeInformationServiceBes3$getCoreComponents$1 = 0;
         var11.add(new IbdUpdateComponentIdBes3(p0));
      }

      return (List<IbdUpdateComponentId>)destination$iv$iv;
   }

   @NotNull
   public final Flow<BikeUpdateComponentInfo> getComponentInfos(@NotNull IbdUpdateComponentIdBes3 component) {
      Intrinsics.checkNotNullParameter(component, "component");
      Component base = Bes3BaseBikeInformationService.Companion.toComponent(component.getBase());
      Bus var10000 = this.bus;
      DataPoint[] var3 = new DataPoint[]{
         base.getDataPoints().getConnectedState(),
         base.getDataPoints().getTypeVariant(),
         base.getDataPoints().getProductCode(),
         base.getDataPoints().getSoftwareVersion(),
         base.getDataPoints().getHardwareSoftwareVersion()
      };
      return BusFlowKt.busFlow(var10000, CollectionsKt.listOf(var3), new BikeUpdateBikeInformationServiceBes3.getComponentInfos$1(this, component, null));
   }

   @NotNull
   public final BikeUpdateComponentInfo getComponentInfosNow(@NotNull IbdUpdateComponentIdBes3 component) {
      Intrinsics.checkNotNullParameter(component, "component");
      Component base = Bes3BaseBikeInformationService.Companion.toComponent(component.getBase());
      BikeUpdateComponentInfoBes3 var10000;
      EConnectedState var10002 = this.bus.read(base.getDataPoints().getConnectedState());
      if (var10002 == null) {
         var10002 = EConnectedState.DISCONNECTED;
      }

      TYPE_VARIANT var10003 = this.bus.read(base.getDataPoints().getTypeVariant());
      if (var10003 == null) {
         var10003 = Bes3FallbackTypeVariant.INSTANCE.getFallbackTypeVariant(base);
      }

      var10000 = new BikeUpdateComponentInfoBes3(
         var10002,
         var10003,
         this.bus.read(base.getDataPoints().getProductCode()),
         this.bus.read(base.getDataPoints().getSoftwareVersion()),
         this.bus.read(base.getDataPoints().getHardwareSoftwareVersion())
      );
      return var10000;
   }

   @NotNull
   public final List<IbdUpdateComponentId> getComponentsInApplication() {
      Object var10000 = this.bus
         .rpcSync(Bike.INSTANCE.getMethods().getGetConnectedBikeComponentsInApplication())
         .observeLeft(EitherUtils.log(AbstractService.Companion.getLOGGER(), "Error getting connected components"))
         .orElse(new ArrayList<>());
      Intrinsics.checkNotNullExpressionValue(var10000, "bus\n      .rpcSync(Bike.\u2026 .orElse(mutableListOf())");
      Iterable $this$map$iv = (Iterable)var10000;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Component it = (Component)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$BikeUpdateBikeInformationServiceBes3$getComponentsInApplication$1 = 0;
         var10.add(new IbdUpdateComponentIdBes3(Bes3BaseBikeInformationService.Companion.toBes3Component(it)));
      }

      return (List<IbdUpdateComponentId>)destination$iv$iv;
   }

   @NotNull
   public final TYPE getFallbackType(@NotNull IbdUpdateComponentIdBes3 component) {
      Intrinsics.checkNotNullParameter(component, "component");
      TYPE var10000 = Bes3FallbackTypeVariant.INSTANCE
         .getFallbackTypeVariant(Bes3BaseBikeInformationService.Companion.toComponent(component.getBase()))
         .getType();
      Intrinsics.checkNotNullExpressionValue(var10000, "Bes3FallbackTypeVariant.\u2026ent(component.base)).type");
      return var10000;
   }

   @DebugMetadata(
      f = "BikeUpdateBikeInformationServiceBes3.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateBikeInformationServiceBes3$getComponentInfos$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class getComponentInfos$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BikeUpdateComponentInfo>, Object> {
      int label;
      final BikeUpdateBikeInformationServiceBes3 this$0;
      final IbdUpdateComponentIdBes3 $component;

      getComponentInfos$1(
         BikeUpdateBikeInformationServiceBes3 $receiver,
         IbdUpdateComponentIdBes3 $component,
         Continuation<? super BikeUpdateBikeInformationServiceBes3.getComponentInfos$1> $completion
      ) {
         super(2, $completion);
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
               return this.this$0.getComponentInfosNow(this.$component);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeUpdateBikeInformationServiceBes3.getComponentInfos$1(this.this$0, this.$component, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super BikeUpdateComponentInfo> p2) {
         return ((BikeUpdateBikeInformationServiceBes3.getComponentInfos$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
