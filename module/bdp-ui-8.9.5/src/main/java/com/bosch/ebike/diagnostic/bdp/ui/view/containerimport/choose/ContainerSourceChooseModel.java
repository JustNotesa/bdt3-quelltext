package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.BrandInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload.Methods.GetBrands;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProductionContainerDownload.Methods.GetReleaseSets;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.ReleaseSetOemResponse;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.google.inject.Inject;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.future.FutureKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J#\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001c0\u001aH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001dJ+\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001c0\u001a2\u0006\u0010\u001f\u001a\u00020\u0011H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\"H\u0016J\u0006\u0010#\u001a\u00020\"J\u0010\u0010$\u001a\u00020\"2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0011R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006%",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/containerimport/choose/ContainerSourceChooseModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModel;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;)V",
         "brandsFetchState",
         "Ljavafx/beans/property/ObjectProperty;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/containerimport/choose/FetchState;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BrandInfo;",
         "getBrandsFetchState",
         "()Ljavafx/beans/property/ObjectProperty;",
         "getBrandsTrigger",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "getReleaseSetsTrigger",
         "",
         "mayDownloadProductionContainer",
         "Ljavafx/beans/property/BooleanProperty;",
         "getMayDownloadProductionContainer",
         "()Ljavafx/beans/property/BooleanProperty;",
         "releaseSetsFetchState",
         "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse;",
         "getReleaseSetsFetchState",
         "getBrands",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getReleaseSets",
         "brandId",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "startSubscriptions",
         "",
         "triggerGetBrands",
         "triggerGetReleaseSets",
         "bdp-ui"
   }
)
public final class ContainerSourceChooseModel extends BdModel {
   @NotNull
   private final Bus bus;
   @NotNull
   private final PermissionsService permissionsService;
   @NotNull
   private final MutableStateFlow<Boolean> getBrandsTrigger;
   @NotNull
   private final MutableStateFlow<String> getReleaseSetsTrigger;
   @NotNull
   private final BooleanProperty mayDownloadProductionContainer;
   @NotNull
   private final ObjectProperty<FetchState<BrandInfo>> brandsFetchState;
   @NotNull
   private final ObjectProperty<FetchState<ReleaseSetOemResponse>> releaseSetsFetchState;

   @Inject
   private ContainerSourceChooseModel(Bus bus, PermissionsService permissionsService) {
      this.bus = bus;
      this.permissionsService = permissionsService;
      this.getBrandsTrigger = AbstractService.Companion.state(false);
      this.getReleaseSetsTrigger = AbstractService.Companion.state();
      this.mayDownloadProductionContainer = new SimpleBooleanProperty(false);
      this.brandsFetchState = new SimpleObjectProperty<>(new FetchState.FetchResult<>(CollectionsKt.emptyList()));
      this.releaseSetsFetchState = new SimpleObjectProperty<>(new FetchState.FetchResult<>(CollectionsKt.emptyList()));
   }

   @NotNull
   public final BooleanProperty getMayDownloadProductionContainer() {
      return this.mayDownloadProductionContainer;
   }

   @NotNull
   public final ObjectProperty<FetchState<BrandInfo>> getBrandsFetchState() {
      return this.brandsFetchState;
   }

   @NotNull
   public final ObjectProperty<FetchState<ReleaseSetOemResponse>> getReleaseSetsFetchState() {
      return this.releaseSetsFetchState;
   }

   private final Object getBrands(Continuation<? super Either<ErrorResult, List<BrandInfo>>> var1) {
      ContainerSourceChooseModel.getBrands$1 $continuation;
      label20: {
         if (var1 instanceof ContainerSourceChooseModel.getBrands$1) {
            $continuation = (ContainerSourceChooseModel.getBrands$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new ContainerSourceChooseModel.getBrands$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var10000 = this.bus.rpcAsync(GetBrands.INSTANCE);
            $continuation.label = 1;
            var10000 = (CompletionStage)FutureKt.await(var10000, $continuation);
            if (var10000 == var4) {
               return var4;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = (CompletionStage)$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Intrinsics.checkNotNullExpressionValue(var10000, "bus.rpcAsync(ProductionC\u2026ethods.GetBrands).await()");
      return var10000;
   }

   private final Object getReleaseSets(String brandId, Continuation<? super Either<ErrorResult, List<ReleaseSetOemResponse>>> var2) {
      ContainerSourceChooseModel.getReleaseSets$1 $continuation;
      label20: {
         if (var2 instanceof ContainerSourceChooseModel.getReleaseSets$1) {
            $continuation = (ContainerSourceChooseModel.getReleaseSets$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new ContainerSourceChooseModel.getReleaseSets$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            var10000 = this.bus.rpcAsync(GetReleaseSets.INSTANCE, brandId);
            $continuation.label = 1;
            var10000 = (CompletionStage)FutureKt.await(var10000, $continuation);
            if (var10000 == var5) {
               return var5;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = (CompletionStage)$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Intrinsics.checkNotNullExpressionValue(var10000, "bus.rpcAsync(ProductionC\u2026aseSets, brandId).await()");
      return var10000;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      this.brandsFetchState.setValue(new FetchState.FetchResult<>(CollectionsKt.emptyList()));
      this.releaseSetsFetchState.setValue(new FetchState.FetchResult<>(CollectionsKt.emptyList()));
      FlowKt.launchIn(
         FlowKt.flowOn(
            FlowKt.onEach(
               FlowKt.flowOn(FlowKt.transformLatest(this.getBrandsTrigger, new ContainerSourceChooseModel.startSubscriptions$1(this, null)), this.getIo()),
               new ContainerSourceChooseModel.startSubscriptions$2(this, null)
            ),
            this.getJavaFx()
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.flowOn(
            FlowKt.onEach(
               FlowKt.flowOn(FlowKt.transformLatest(this.getReleaseSetsTrigger, new ContainerSourceChooseModel.startSubscriptions$3(this, null)), this.getIo()),
               new ContainerSourceChooseModel.startSubscriptions$4(this, null)
            ),
            this.getJavaFx()
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            this.permissionsService.hasPermission(Permission.PRODUCTION_DOWNLOAD_CONTAINER), new ContainerSourceChooseModel.startSubscriptions$5(this, null)
         ),
         CoroutineScopeKt.plus(this.getScope(), this.getJavaFx())
      );
   }

   public final void triggerGetBrands() {
      MutableStateFlow $this$update$iv = this.getBrandsTrigger;
      int $i$f$update = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$update$iv.getValue();
         nextValue$iv = (Boolean)prevValue$iv;
         int $i$a$$update$ContainerSourceChooseModel$triggerGetBrands$1 = 0;
         nextValue$iv = !nextValue$iv;
      } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
   }

   public final void triggerGetReleaseSets(@Nullable String brandId) {
      this.getReleaseSetsTrigger.setValue(brandId);
   }

   public static final Object access$getBrands(ContainerSourceChooseModel $this, Continuation $completion) {
      return $this.getBrands($completion);
   }

   public static final Object access$getReleaseSets(ContainerSourceChooseModel $this, String brandId, Continuation $completion) {
      return $this.getReleaseSets(brandId, $completion);
   }

   @DebugMetadata(
      f = "ContainerSourceChooseModel.kt",
      l = 49,
      i = {},
      s = {},
      n = {},
      m = "getBrands",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseModel"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getBrands$1 extends ContinuationImpl {
      Object result;
      final ContainerSourceChooseModel this$0;
      int label;

      getBrands$1(ContainerSourceChooseModel this$0, Continuation<? super ContainerSourceChooseModel.getBrands$1> $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return ContainerSourceChooseModel.access$getBrands(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "ContainerSourceChooseModel.kt",
      l = 53,
      i = {},
      s = {},
      n = {},
      m = "getReleaseSets",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseModel"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getReleaseSets$1 extends ContinuationImpl {
      Object result;
      final ContainerSourceChooseModel this$0;
      int label;

      getReleaseSets$1(ContainerSourceChooseModel this$0, Continuation<? super ContainerSourceChooseModel.getReleaseSets$1> $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return ContainerSourceChooseModel.access$getReleaseSets(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "ContainerSourceChooseModel.kt",
      l = {63, 64, 64, 65},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"$this$transformLatest", "$this$transformLatest"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlinx/coroutines/flow/FlowCollector;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/containerimport/choose/FetchState;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BrandInfo;",
            "it",
            ""
      }
   )
   static final class startSubscriptions$1
      extends SuspendLambda
      implements Function3<FlowCollector<? super FetchState<BrandInfo>>, Boolean, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final ContainerSourceChooseModel this$0;

      startSubscriptions$1(ContainerSourceChooseModel $receiver, Continuation<? super ContainerSourceChooseModel.startSubscriptions$1> $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         FlowCollector $this$transformLatest;
         Object var7;
         Object var10000;
         label39: {
            var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$transformLatest = (FlowCollector)this.L$0;
                  FetchState var10001 = FetchState.fetching();
                  Intrinsics.checkNotNullExpressionValue(var10001, "fetching()");
                  Continuation var10002 = this;
                  this.L$0 = $this$transformLatest;
                  this.label = 1;
                  if ($this$transformLatest.emit(var10001, var10002) == var7) {
                     return var7;
                  }
                  break;
               case 1:
                  $this$transformLatest = (FlowCollector)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  $this$transformLatest = (FlowCollector)this.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break label39;
               case 3: {
                  int $i$f$handleKt = 0;
                  int $i$a$$handleKt$ContainerSourceChooseModel$startSubscriptions$1$1 = 0;
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               }
               case 4: {
                  int $i$f$handleKt = 0;
                  int $i$a$$handleKt$ContainerSourceChooseModel$startSubscriptions$1$2 = 0;
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ContainerSourceChooseModel var14 = this.this$0;
            Continuation var15 = this;
            this.L$0 = $this$transformLatest;
            this.label = 2;
            var10000 = ContainerSourceChooseModel.access$getBrands(var14, var15);
            if (var10000 == var7) {
               return var7;
            }
         }

         Either $this$handleKt$iv = (Either)var10000;
         int $i$f$handleKt = 0;
         if ($this$handleKt$iv.isLeft()) {
            ErrorResult e = (ErrorResult)$this$handleKt$iv.getLeft();
            int $i$a$$handleKt$ContainerSourceChooseModel$startSubscriptions$1$1 = 0;
            FetchState.FetchError var17 = new FetchState.FetchError(e);
            this.L$0 = null;
            this.label = 3;
            if ($this$transformLatest.emit(var17, this) == var7) {
               return var7;
            }
         } else {
            List it = (List)$this$handleKt$iv.getRight();
            int $i$a$$handleKt$ContainerSourceChooseModel$startSubscriptions$1$2 = 0;
            FetchState.FetchResult var16 = new FetchState.FetchResult(it);
            this.L$0 = null;
            this.label = 4;
            if ($this$transformLatest.emit(var16, this) == var7) {
               return var7;
            }
         }

         return Unit.INSTANCE;
      }

      @Nullable
      public final Object invoke(@NotNull FlowCollector<? super FetchState<BrandInfo>> p1, boolean p2, @Nullable Continuation<? super Unit> p3) {
         ContainerSourceChooseModel.startSubscriptions$1 var4 = new ContainerSourceChooseModel.startSubscriptions$1(this.this$0, p3);
         var4.L$0 = p1;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ContainerSourceChooseModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseModel$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/containerimport/choose/FetchState;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/BrandInfo;"
      }
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<FetchState<BrandInfo>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ContainerSourceChooseModel this$0;

      startSubscriptions$2(ContainerSourceChooseModel $receiver, Continuation<? super ContainerSourceChooseModel.startSubscriptions$2> $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               FetchState it = (FetchState)this.L$0;
               this.this$0.getBrandsFetchState().setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ContainerSourceChooseModel.startSubscriptions$2 var3 = new ContainerSourceChooseModel.startSubscriptions$2(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull FetchState<BrandInfo> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ContainerSourceChooseModel.startSubscriptions$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ContainerSourceChooseModel.kt",
      l = {71, 73, 74, 74, 75},
      i = {1, 1, 2},
      s = {"L$0", "L$1", "L$0"},
      n = {"$this$transformLatest", "brandId", "$this$transformLatest"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseModel$startSubscriptions$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "Lkotlinx/coroutines/flow/FlowCollector;",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/containerimport/choose/FetchState;",
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse;",
            "brandId",
            ""
      }
   )
   static final class startSubscriptions$3
      extends SuspendLambda
      implements Function3<FlowCollector<? super FetchState<ReleaseSetOemResponse>>, String, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      Object L$1;
      final ContainerSourceChooseModel this$0;

      startSubscriptions$3(ContainerSourceChooseModel $receiver, Continuation<? super ContainerSourceChooseModel.startSubscriptions$3> $completion) {
         super(3, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         FlowCollector $this$transformLatest;
         Object var8;
         Object var10000;
         label52: {
            var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            String brandId;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  $this$transformLatest = (FlowCollector)this.L$0;
                  brandId = (String)this.L$1;
                  if (brandId == null) {
                     FetchState.FetchResult var18 = new FetchState.FetchResult(CollectionsKt.emptyList());
                     Continuation var20 = this;
                     this.L$0 = null;
                     this.label = 1;
                     if ($this$transformLatest.emit(var18, var20) == var8) {
                        return var8;
                     }

                     return Unit.INSTANCE;
                  }

                  FetchState var10001 = FetchState.fetching();
                  Intrinsics.checkNotNullExpressionValue(var10001, "fetching()");
                  Continuation var10002 = this;
                  this.L$0 = $this$transformLatest;
                  this.L$1 = brandId;
                  this.label = 2;
                  if ($this$transformLatest.emit(var10001, var10002) == var8) {
                     return var8;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               case 2:
                  brandId = (String)this.L$1;
                  $this$transformLatest = (FlowCollector)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 3:
                  $this$transformLatest = (FlowCollector)this.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break label52;
               case 4: {
                  int $i$f$handleKt = 0;
                  int $i$a$$handleKt$ContainerSourceChooseModel$startSubscriptions$3$1 = 0;
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               }
               case 5: {
                  int $i$f$handleKt = 0;
                  int $i$a$$handleKt$ContainerSourceChooseModel$startSubscriptions$3$2 = 0;
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ContainerSourceChooseModel var15 = this.this$0;
            Continuation var19 = this;
            this.L$0 = $this$transformLatest;
            this.L$1 = null;
            this.label = 3;
            var10000 = ContainerSourceChooseModel.access$getReleaseSets(var15, brandId, var19);
            if (var10000 == var8) {
               return var8;
            }
         }

         Either $this$handleKt$iv = (Either)var10000;
         int $i$f$handleKt = 0;
         if ($this$handleKt$iv.isLeft()) {
            ErrorResult e = (ErrorResult)$this$handleKt$iv.getLeft();
            int $i$a$$handleKt$ContainerSourceChooseModel$startSubscriptions$3$1 = 0;
            FetchState.FetchError var17 = new FetchState.FetchError(e);
            this.L$0 = null;
            this.label = 4;
            if ($this$transformLatest.emit(var17, this) == var8) {
               return var8;
            }
         } else {
            List it = (List)$this$handleKt$iv.getRight();
            int $i$a$$handleKt$ContainerSourceChooseModel$startSubscriptions$3$2 = 0;
            FetchState.FetchResult var16 = new FetchState.FetchResult(it);
            this.L$0 = null;
            this.label = 5;
            if ($this$transformLatest.emit(var16, this) == var8) {
               return var8;
            }
         }

         return Unit.INSTANCE;
      }

      @Nullable
      public final Object invoke(
         @NotNull FlowCollector<? super FetchState<ReleaseSetOemResponse>> p1, @Nullable String p2, @Nullable Continuation<? super Unit> p3
      ) {
         ContainerSourceChooseModel.startSubscriptions$3 var4 = new ContainerSourceChooseModel.startSubscriptions$3(this.this$0, p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ContainerSourceChooseModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseModel$startSubscriptions$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/view/containerimport/choose/FetchState;",
            "Lcom/bosch/ebike/diagnostic/communication/obc/client/modelPackage/ReleaseSetOemResponse;"
      }
   )
   static final class startSubscriptions$4 extends SuspendLambda implements Function2<FetchState<ReleaseSetOemResponse>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ContainerSourceChooseModel this$0;

      startSubscriptions$4(ContainerSourceChooseModel $receiver, Continuation<? super ContainerSourceChooseModel.startSubscriptions$4> $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               FetchState it = (FetchState)this.L$0;
               this.this$0.getReleaseSetsFetchState().setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ContainerSourceChooseModel.startSubscriptions$4 var3 = new ContainerSourceChooseModel.startSubscriptions$4(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull FetchState<ReleaseSetOemResponse> p1, @Nullable Continuation<? super Unit> p2) {
         return ((ContainerSourceChooseModel.startSubscriptions$4)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "ContainerSourceChooseModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.choose.ContainerSourceChooseModel$startSubscriptions$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class startSubscriptions$5 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
      int label;
      boolean Z$0;
      final ContainerSourceChooseModel this$0;

      startSubscriptions$5(ContainerSourceChooseModel $receiver, Continuation<? super ContainerSourceChooseModel.startSubscriptions$5> $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               this.this$0.getMayDownloadProductionContainer().setValue(Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ContainerSourceChooseModel.startSubscriptions$5 var3 = new ContainerSourceChooseModel.startSubscriptions$5(this.this$0, $completion);
         var3.Z$0 = (Boolean)value;
         return var3;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((ContainerSourceChooseModel.startSubscriptions$5)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
