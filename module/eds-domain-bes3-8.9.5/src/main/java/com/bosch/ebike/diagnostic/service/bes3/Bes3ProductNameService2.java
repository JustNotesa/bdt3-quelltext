package com.bosch.ebike.diagnostic.service.bes3;

import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.Given;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.UnknownName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService.Companion;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BduAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduApplicationWithName;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u000b\u001a\u00020\fH\u0014J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0012H\u0002J\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0002J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u000f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3ProductNameService2;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductNameService;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "bes3Bike",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BaseBikeInformationService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BaseBikeInformationService;)V",
         "latestKnownProductNameStorage",
         "Ljava/util/concurrent/ConcurrentMap;",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "doInit",
         "",
         "getProductNameImpl",
         "Lkotlinx/coroutines/flow/Flow;",
         "comp",
         "getProductNameNow",
         "getProductNameValue",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "getSerialNumber",
         "",
         "latestKnownProductName",
         "productNames",
         "eds-domain-bes3"
   }
)
public final class Bes3ProductNameService2 extends AbstractService implements ProductNameService<Bes3Component> {
   @NotNull
   private final Bes3BaseBikeInformationService bes3Bike;
   @NotNull
   private final ConcurrentMap<Bes3Component, StateFlow<ProductName>> latestKnownProductNameStorage;

   @Inject
   public Bes3ProductNameService2(@NotNull Bes3BaseBikeInformationService bes3Bike) {
      super(CollectionsKt.listOf(bes3Bike));
      Intrinsics.checkNotNullParameter(bes3Bike, "bes3Bike");
      this.bes3Bike = bes3Bike;
      this.latestKnownProductNameStorage = new ConcurrentHashMap<>();
   }

   private final Flow<ProductName> getProductNameImpl(Bes3Component comp) {
      Bes3ComponentAdapter adapter = this.bes3Bike.getAdapter(comp);
      StateFlow[] $i$f$combine = new StateFlow[]{adapter.getConnectedState(), adapter.getProductCode()};
      List dependencies = CollectionsKt.plus(
         CollectionsKt.listOf($i$f$combine),
         adapter instanceof Bes3BduAdapter
            ? CollectionsKt.listOf(((Bes3BduAdapter)adapter).getProductApplicationAvailable())
            : CollectionsKt.listOf(adapter.getProductName())
      );
      Collection $this$toTypedArray$iv$iv = CollectionsKt.toList(dependencies);
      Collection thisCollection$iv$iv = $this$toTypedArray$iv$iv;
      Object[] flowArrayRaw = thisCollection$iv$iv.toArray(new Flow[0]);
      if (flowArrayRaw == null) {
         throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
      }

      Flow[] flowArray$iv = (Flow[])flowArrayRaw;
      return new Bes3ProductNameService2$getProductNameImpl$$inlined$combine$1(flowArray$iv, this, adapter);
   }

   @NotNull
   public Flow<ProductName> productNames(@NotNull Bes3Component comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      return this.getProductNameImpl(comp);
   }

   @NotNull
   public ProductName getProductNameNow(@NotNull Bes3Component comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      return this.getProductNameValue(this.bes3Bike.getAdapter(comp));
   }

   @NotNull
   public StateFlow<ProductName> latestKnownProductName(@NotNull Bes3Component comp) {
      Intrinsics.checkNotNullParameter(comp, "comp");
      return com.bosch.ebike.diagnostic.domain.common.productname.ProductNameService.Companion.latestKnownProductNameDefaultImpl$default(
         ProductNameService.Companion, this, this.latestKnownProductNameStorage, this.getScope(), this.getSerialNumber(comp), comp, null, 16, null
      );
   }

   private final Flow<String> getSerialNumber(Bes3Component comp) {
      return this.bes3Bike.getAdapter(comp).getSerialNumber();
   }

   private final ProductName getProductNameValue(Bes3ComponentAdapter comp) {
      if (!EConnectedState.Companion.isConnected(comp.getConnectedState().getValue())) {
         return UnknownName.INSTANCE;
      }

      String normalNameRaw;
      if (comp instanceof Bes3BduAdapter) {
         BduApplicationWithName productApplicationAvailable = ((Bes3BduAdapter)comp).getProductApplicationAvailable().getValue();
         normalNameRaw = productApplicationAvailable != null ? productApplicationAvailable.getName() : null;
      } else {
         normalNameRaw = comp.getProductName().getValue();
      }

      String normalName = normalNameRaw;
      if (normalName != null) {
         return new Given(normalName);
      }

      String productCode = comp.getProductCode().getValue();
      return productCode != null ? new Given(productCode) : UnknownName.INSTANCE;
   }

   @Override
   protected void doInit() {
   }

   public static final ProductName access$getProductNameValue(Bes3ProductNameService2 $this, Bes3ComponentAdapter comp) {
      return $this.getProductNameValue(comp);
   }
}
