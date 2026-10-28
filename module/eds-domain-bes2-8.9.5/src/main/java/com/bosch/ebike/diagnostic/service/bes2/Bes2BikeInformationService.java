package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.base.domain.bike.service.bike.BikeInformationService;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\b\u0010$\u001a\u00020%H\u0014J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019J\b\u0010*\u001a\u00020\u0013H\u0002J\u0010\u0010+\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020-H\u0002J \u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010/\u001a\u000200H\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u0015R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u0015R\u001d\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00128F\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u0015R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010\u0015R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015\u00a8\u00061",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2CombiningBikeService;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/BikeInformationService;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;)V",
         "getBike",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BikeAdapter;",
         "bikeConnected",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "getBikeConnected",
         "()Lkotlinx/coroutines/flow/Flow;",
         "bikeConnectedAndReadOut",
         "getBikeConnectedAndReadOut",
         "configuredComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "getConfiguredComponents",
         "connectedComponents",
         "getConnectedComponents",
         "openRequestCount",
         "",
         "getOpenRequestCount",
         "readingOutOther",
         "getReadingOutOther",
         "atLeastCoreComponents",
         "doInit",
         "",
         "getConfiguredComponentsNow",
         "getConnectedComponentsInApplication",
         "getConnectedComponentsNow",
         "getCoreComponentsNow",
         "isAbsConfigured",
         "toBes2Component",
         "canComp",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2UdsComponent;",
         "combineConnectedAndReadOut",
         "component",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BasicComponentInformationService;",
         "eds-domain-bes2"
   }
)
public final class Bes2BikeInformationService extends Bes2CombiningBikeService implements BikeInformationService {
   @NotNull
   private final Bes2BikeAdapter bike;
   @NotNull
   private final Flow<Boolean> readingOutOther;

   @Inject
   public Bes2BikeInformationService(
      @NotNull Bes2BikeAdapter bike,
      @NotNull Bes2DisplayInformationService display,
      @NotNull Bes2MotorInformationService motor,
      @Named("BBP1") @NotNull Bes2BatteryInformationService battery1,
      @Named("BBP2") @NotNull Bes2BatteryInformationService battery2,
      @NotNull Bes2AbsInformationService abs
   ) {
      super(CollectionsKt.listOf(bike), display, motor, battery1, battery2, abs);
      Intrinsics.checkNotNullParameter(bike, "bike");
      Intrinsics.checkNotNullParameter(display, "display");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(battery1, "battery1");
      Intrinsics.checkNotNullParameter(battery2, "battery2");
      Intrinsics.checkNotNullParameter(abs, "abs");
      this.bike = bike;
      this.readingOutOther = FlowKt.flowOf(false);
   }

   @NotNull
   public final Bes2BikeAdapter getBike() {
      return this.bike;
   }

   @NotNull
   @Override
   public Flow<Boolean> getBikeConnected() {
      Flow $this$map$iv = this.bike.getConnectedBui();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return new Bes2BikeInformationService$special$$inlined$map$1($this$unsafeTransform$iv$iv);
   }

   @NotNull
   @Override
   public Flow<Boolean> getBikeConnectedAndReadOut() {
      return this.combineConnectedAndReadOut(
         this.combineConnectedAndReadOut(
            this.combineConnectedAndReadOut(
               this.combineConnectedAndReadOut(this.getDisplay().getComponentConnectedAndReadOut(), this.getMotor()), this.getBattery1()
            ),
            this.getBattery2()
         ),
         this.getAbs()
      );
   }

   @NotNull
   public final Flow<List<Bes2Component>> getConfiguredComponents() {
      Flow $this$map$iv = this.bike.getConnectedCanComponents();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return (Flow<List<Bes2Component>>)(Object)new Bes2BikeInformationService$special$$inlined$map$2($this$unsafeTransform$iv$iv, this);
   }

   private final List<Bes2Component> getConfiguredComponentsNow() {
      Iterable $this$map$iv = this.bike.getConnectedCanComponents().getValue();
      Bes2BikeInformationService var10 = this;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes2UdsComponent p0 = (Bes2UdsComponent)item$iv$iv;
         Collection var11 = destination$iv$iv;
         int $i$a$$map$Bes2BikeInformationService$getConfiguredComponentsNow$1 = 0;
         var11.add(this.toBes2Component(p0));
      }

      return var10.atLeastCoreComponents((List<? extends Bes2Component>)destination$iv$iv);
   }

   @NotNull
   public final Flow<List<Bes2Component>> getConnectedComponents() {
      Flow $this$map$iv = this.getConfiguredComponents();
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      return (Flow<List<Bes2Component>>)(Object)new Bes2BikeInformationService$special$$inlined$map$3($this$unsafeTransform$iv$iv, this);
   }

   @NotNull
   public final List<Bes2Component> getConnectedComponentsNow() {
      Iterable $this$map$iv = this.bike.getConnectedCanComponents().getValue();
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Bes2UdsComponent it = (Bes2UdsComponent)item$iv$iv;
         Collection var10 = destination$iv$iv;
         int $i$a$$map$Bes2BikeInformationService$getConnectedComponentsNow$1 = 0;
         var10.add(this.toBes2Component(it));
      }

      return (List<Bes2Component>)destination$iv$iv;
   }

   @NotNull
   public final List<Bes2Component> getConnectedComponentsInApplication() {
      Iterable $this$filter$iv = this.getConfiguredComponentsNow();
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = $this$filter$iv;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         Bes2Component it = (Bes2Component)element$iv$iv;
         int $i$a$$filter$Bes2BikeInformationService$getConnectedComponentsInApplication$1 = 0;
         if (this.getInformationService(it).getConnectedState().getValue() == EConnectedState.APPLICATION) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      return (List<Bes2Component>)destination$iv$iv;
   }

   @NotNull
   public final List<Bes2Component> getCoreComponentsNow() {
      List var10000;
      if (this.isAbsConfigured()) {
         Bes2Component[] var1 = new Bes2Component[]{Bes2Component.Motor.INSTANCE, Bes2Component.ABS.INSTANCE};
         var10000 = CollectionsKt.listOf(var1);
      } else {
         var10000 = CollectionsKt.listOf(Bes2Component.Motor.INSTANCE);
      }

      return var10000;
   }

   private final List<Bes2Component> atLeastCoreComponents(List<? extends Bes2Component> connectedComponents) {
      Bes2Component[] var3 = new Bes2Component[]{Bes2Component.Display.INSTANCE, Bes2Component.Motor.INSTANCE, Bes2Component.BatteryOne.INSTANCE};
      List result = CollectionsKt.mutableListOf(var3);
      if (connectedComponents.contains(Bes2Component.BatteryTwo.INSTANCE)) {
         result.add(Bes2Component.BatteryTwo.INSTANCE);
      }

      if (connectedComponents.contains(Bes2Component.ABS.INSTANCE) || this.isAbsConfigured()) {
         result.add(Bes2Component.ABS.INSTANCE);
      }

      return result;
   }

   private final boolean isAbsConfigured() {
      UByte absVariantId = this.getMotor().getAbsVariantId().getValue();
      if (absVariantId != null) {
         byte var2 = KotlinBruecke.UByte_constructor$impl((byte)0);
         if (KotlinBruecke.UByte_unbox$impl(absVariantId) != var2) {
            return true;
         }
      }

      return false;
   }

   @NotNull
   @Override
   public Flow<Integer> getOpenRequestCount() {
      return FlowKt.flowCombine(
         FlowKt.flowCombine(
            FlowKt.flowCombine(
               FlowKt.flowCombine(
                  this.getDisplay().getOpenRequestCount(), this.getMotor().getOpenRequestCount(), new Bes2BikeInformationService.openRequestCount$1(null)
               ),
               this.getBattery1().getOpenRequestCount(),
               new Bes2BikeInformationService.openRequestCount$2(null)
            ),
            this.getBattery2().getOpenRequestCount(),
            new Bes2BikeInformationService.openRequestCount$3(null)
         ),
         this.getAbs().getOpenRequestCount(),
         new Bes2BikeInformationService.openRequestCount$4(null)
      );
   }

   @NotNull
   @Override
   public Flow<Boolean> getReadingOutOther() {
      return this.readingOutOther;
   }

   @Override
   protected void doInit() {
   }

   private final Bes2Component toBes2Component(Bes2UdsComponent canComp) {
      return switch (Bes2BikeInformationService.WhenMappings.$EnumSwitchMapping$0[canComp.ordinal()]) {
         case 1 -> (Bes2Component)Bes2Component.Display.INSTANCE;
         case 2 -> (Bes2Component)Bes2Component.BatteryOne.INSTANCE;
         case 3 -> (Bes2Component)Bes2Component.BatteryTwo.INSTANCE;
         case 4 -> (Bes2Component)Bes2Component.Motor.INSTANCE;
         case 5 -> (Bes2Component)Bes2Component.ABS.INSTANCE;
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final Flow<Boolean> combineConnectedAndReadOut(Flow<Boolean> $this$combineConnectedAndReadOut, Bes2BasicComponentInformationService component) {
      Flow componentConnectedImpliesReadOut = FlowKt.flowCombine(
         component.getConnectedState(),
         component.getComponentConnectedAndReadOut(),
         new Bes2BikeInformationService.combineConnectedAndReadOut$componentConnectedImpliesReadOut$1(null)
      );
      return FlowKt.flowCombine(
         $this$combineConnectedAndReadOut, componentConnectedImpliesReadOut, new Bes2BikeInformationService.combineConnectedAndReadOut$1(null)
      );
   }

   public static final Bes2Component access$toBes2Component(Bes2BikeInformationService $this, Bes2UdsComponent canComp) {
      return $this.toBes2Component(canComp);
   }

   public static final List access$atLeastCoreComponents(Bes2BikeInformationService $this, List connectedComponents) {
      return $this.atLeastCoreComponents(connectedComponents);
   }

   @DebugMetadata(
      f = "Bes2BikeInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService$combineConnectedAndReadOut$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "a", "b"}
   )
   static final class combineConnectedAndReadOut$1 extends SuspendLambda implements Function3<Boolean, Boolean, Continuation<? super Boolean>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(Boolean p1, Boolean p2, Continuation<? super Boolean> p3) {
         return this.invoke(p1.booleanValue(), p2.booleanValue(), p3);
      }

      int label;
      boolean Z$0;
      boolean Z$1;

      combineConnectedAndReadOut$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean a = this.Z$0;
               boolean b = this.Z$1;
               return Boxing.boxBoolean(a && b);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(boolean p1, boolean p2, @Nullable Continuation<? super Boolean> p3) {
         Bes2BikeInformationService.combineConnectedAndReadOut$1 var4 = new Bes2BikeInformationService.combineConnectedAndReadOut$1(p3);
         var4.Z$0 = p1;
         var4.Z$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService$combineConnectedAndReadOut$componentConnectedImpliesReadOut$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "state", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;", "readOut"}
   )
   static final class combineConnectedAndReadOut$componentConnectedImpliesReadOut$1
      extends SuspendLambda
      implements Function3<EConnectedState, Boolean, Continuation<? super Boolean>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(EConnectedState p1, Boolean p2, Continuation<? super Boolean> p3) {
         return this.invoke(p1, p2.booleanValue(), p3);
      }

      int label;
      Object L$0;
      boolean Z$0;

      combineConnectedAndReadOut$componentConnectedImpliesReadOut$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState state = (EConnectedState)this.L$0;
               boolean readOut = this.Z$0;
               return Boxing.boxBoolean(!state.getConnected() || readOut);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, boolean p2, @Nullable Continuation<? super Boolean> p3) {
         Bes2BikeInformationService.combineConnectedAndReadOut$componentConnectedImpliesReadOut$1 var4 = new Bes2BikeInformationService.combineConnectedAndReadOut$componentConnectedImpliesReadOut$1(
            p3
         );
         var4.L$0 = p1;
         var4.Z$0 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService$openRequestCount$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "a", "b"}
   )
   static final class openRequestCount$1 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Integer>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(Integer p1, Integer p2, Continuation<? super Integer> p3) {
         return this.invoke(p1.intValue(), p2.intValue(), p3);
      }

      int label;
      int I$0;
      int I$1;

      openRequestCount$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int a = this.I$0;
               int b = this.I$1;
               return Boxing.boxInt(a + b);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(int p1, int p2, @Nullable Continuation<? super Integer> p3) {
         Bes2BikeInformationService.openRequestCount$1 var4 = new Bes2BikeInformationService.openRequestCount$1(p3);
         var4.I$0 = p1;
         var4.I$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService$openRequestCount$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "a", "b"}
   )
   static final class openRequestCount$2 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Integer>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(Integer p1, Integer p2, Continuation<? super Integer> p3) {
         return this.invoke(p1.intValue(), p2.intValue(), p3);
      }

      int label;
      int I$0;
      int I$1;

      openRequestCount$2(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int a = this.I$0;
               int b = this.I$1;
               return Boxing.boxInt(a + b);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(int p1, int p2, @Nullable Continuation<? super Integer> p3) {
         Bes2BikeInformationService.openRequestCount$2 var4 = new Bes2BikeInformationService.openRequestCount$2(p3);
         var4.I$0 = p1;
         var4.I$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService$openRequestCount$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "a", "b"}
   )
   static final class openRequestCount$3 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Integer>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(Integer p1, Integer p2, Continuation<? super Integer> p3) {
         return this.invoke(p1.intValue(), p2.intValue(), p3);
      }

      int label;
      int I$0;
      int I$1;

      openRequestCount$3(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int a = this.I$0;
               int b = this.I$1;
               return Boxing.boxInt(a + b);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(int p1, int p2, @Nullable Continuation<? super Integer> p3) {
         Bes2BikeInformationService.openRequestCount$3 var4 = new Bes2BikeInformationService.openRequestCount$3(p3);
         var4.I$0 = p1;
         var4.I$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BikeInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2BikeInformationService$openRequestCount$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u008a@",
      d2 = {"<anonymous>", "", "a", "b"}
   )
   static final class openRequestCount$4 extends SuspendLambda implements Function3<Integer, Integer, Continuation<? super Integer>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(Integer p1, Integer p2, Continuation<? super Integer> p3) {
         return this.invoke(p1.intValue(), p2.intValue(), p3);
      }

      int label;
      int I$0;
      int I$1;

      openRequestCount$4(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               int a = this.I$0;
               int b = this.I$1;
               return Boxing.boxInt(a + b);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(int p1, int p2, @Nullable Continuation<? super Integer> p3) {
         Bes2BikeInformationService.openRequestCount$4 var4 = new Bes2BikeInformationService.openRequestCount$4(p3);
         var4.I$0 = p1;
         var4.I$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.service.bes2.Bes2UdsComponent.values().length];
         var0[com.bosch.ebike.diagnostic.service.bes2.Bes2UdsComponent.BUI.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.service.bes2.Bes2UdsComponent.BBP1.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.service.bes2.Bes2UdsComponent.BBP2.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.service.bes2.Bes2UdsComponent.BDU.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.service.bes2.Bes2UdsComponent.BAS.ordinal()] = 5;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
