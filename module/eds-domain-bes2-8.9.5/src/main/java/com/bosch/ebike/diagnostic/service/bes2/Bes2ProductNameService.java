package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.Given;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.UnknownName;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2Component;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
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
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B3\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J\u0018\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00172\u0006\u0010\u0015\u001a\u00020\u0003H\u0002J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0015\u001a\u00020\u0003H\u0016J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00110\u00172\u0006\u0010\u0015\u001a\u00020\u0003H\u0016R \u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ProductNameService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2CombiningBikeService;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductNameService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2Component;",
         "display",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;",
         "motor",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "battery1",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;",
         "battery2",
         "abs",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2DisplayInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BatteryInformationService;Lcom/bosch/ebike/diagnostic/service/bes2/Bes2AbsInformationService;)V",
         "latestKnownProductNameStorage",
         "Ljava/util/concurrent/ConcurrentMap;",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "doInit",
         "",
         "getProductNameNow",
         "comp",
         "getSerialNumber",
         "Lkotlinx/coroutines/flow/Flow;",
         "",
         "latestKnownProductName",
         "productNames",
         "eds-domain-bes2"
   }
)
public final class Bes2ProductNameService extends Bes2CombiningBikeService implements ProductNameService<Bes2Component> {
   @NotNull
   private final ConcurrentMap<Bes2Component, StateFlow<ProductName>> latestKnownProductNameStorage;

   @Inject
   public Bes2ProductNameService(
      @NotNull Bes2DisplayInformationService display,
      @NotNull Bes2MotorInformationService motor,
      @Named("BBP1") @NotNull Bes2BatteryInformationService battery1,
      @Named("BBP2") @NotNull Bes2BatteryInformationService battery2,
      @NotNull Bes2AbsInformationService abs
   ) {
      super(CollectionsKt.emptyList(), display, motor, battery1, battery2, abs);
      Intrinsics.checkNotNullParameter(display, "display");
      Intrinsics.checkNotNullParameter(motor, "motor");
      Intrinsics.checkNotNullParameter(battery1, "battery1");
      Intrinsics.checkNotNullParameter(battery2, "battery2");
      Intrinsics.checkNotNullParameter(abs, "abs");
      this.latestKnownProductNameStorage = new ConcurrentHashMap<>();
   }

   @NotNull
   public Flow<ProductName> productNames(@NotNull Bes2Component comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      Bes2ComponentInformationService service = this.getInformationService(comp);
      return FlowKt.flowCombine(service.getProductName(), service.getProductCode(), new Bes2ProductNameService.productNames$1(null));
   }

   @NotNull
   public ProductName getProductNameNow(@NotNull Bes2Component comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      Bes2ComponentInformationService service = this.getInformationService(comp);
      String var10000 = service.getProductName().getValue();
      if (var10000 == null) {
         var10000 = service.getProductCode().getValue();
      }

      ProductName var5;
      if (var10000 != null) {
         String it = var10000;
         int $i$a$$let$Bes2ProductNameService$getProductNameNow$1 = 0;
         var5 = new Given(it);
      } else {
         var5 = UnknownName.INSTANCE;
      }

      return var5;
   }

   @NotNull
   public StateFlow<ProductName> latestKnownProductName(@NotNull Bes2Component comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      return ProductNameService.Companion.latestKnownProductNameDefaultImpl$default(
         ProductNameService.Companion, this, this.latestKnownProductNameStorage, this.getScope(), this.getSerialNumber(comp), comp, null, 16, null
      );
   }

   private final Flow<String> getSerialNumber(Bes2Component comp) {
      return this.getInformationService(comp).getSerialNumber();
   }

   @Override
   protected void doInit() {
   }

   @DebugMetadata(
      f = "Bes2ProductNameService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2ProductNameService$productNames$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;", "productName", "", "productCode"}
   )
   static final class productNames$1 extends SuspendLambda implements Function3<String, String, Continuation<? super ProductName>, Object> {
      int label;
      Object L$0;
      Object L$1;

      productNames$1(Continuation<? super Bes2ProductNameService.productNames$1> $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               String productName = (String)this.L$0;
               String productCode = (String)this.L$1;
               String var10000 = productName;
               if (productName == null) {
                  var10000 = productCode;
               }

               ProductName var6;
               if (var10000 != null) {
                  String it = var10000;
                  int $i$a$$let$Bes2ProductNameService$productNames$1$1 = 0;
                  var6 = new Given(it);
               } else {
                  var6 = UnknownName.INSTANCE;
               }

               return var6;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable String p2, @Nullable Continuation<? super ProductName> p3) {
         Bes2ProductNameService.productNames$1 var4 = new Bes2ProductNameService.productNames$1(p3);
         var4.L$0 = p1;
         var4.L$1 = p2;
         return var4.invokeSuspend(Unit.INSTANCE);
      }
   }
}
