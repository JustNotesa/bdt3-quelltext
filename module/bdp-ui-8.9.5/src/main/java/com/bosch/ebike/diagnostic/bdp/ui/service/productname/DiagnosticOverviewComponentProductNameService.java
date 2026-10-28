package com.bosch.ebike.diagnostic.bdp.ui.service.productname;

import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.Given;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.NotAvailable;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.UnknownName;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import com.google.inject.name.Named;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableStringValue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001!B3\b\u0003\u0012\u000e\b\u0001\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u0012\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/DiagnosticOverviewComponentProductNameService;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/ProductNameService;",
         "componentFlow",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
         "sharedProperties",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "javaFx",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "(Lkotlinx/coroutines/flow/Flow;Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;)V",
         "getComponentFlow",
         "()Lkotlinx/coroutines/flow/Flow;",
         "getJavaFx",
         "()Lkotlinx/coroutines/CoroutineDispatcher;",
         "job",
         "Lkotlinx/coroutines/Job;",
         "productName",
         "Ljavafx/beans/property/StringProperty;",
         "getScope",
         "()Lkotlinx/coroutines/CoroutineScope;",
         "getSharedProperties",
         "()Lcom/bosch/ebike/diagnostic/bdp/ui/common/util/translation/SharedProperties;",
         "getProductNameForReport",
         "",
         "Ljavafx/beans/value/ObservableStringValue;",
         "startSubscriptions",
         "",
         "stopSubscriptions",
         "updateName",
         "newProductName",
         "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;",
         "Provider",
         "bdp-ui"
   }
)
public final class DiagnosticOverviewComponentProductNameService implements ProductNameService {
   @NotNull
   private final Flow<DiagnosticOverviewComponent> componentFlow;
   @NotNull
   private final SharedProperties sharedProperties;
   @NotNull
   private final CoroutineScope scope;
   @NotNull
   private final CoroutineDispatcher javaFx;
   @NotNull
   private final StringProperty productName;
   @Nullable
   private Job job;

   @Inject
   private DiagnosticOverviewComponentProductNameService(
      @Assisted Flow<? extends DiagnosticOverviewComponent> componentFlow,
      SharedProperties sharedProperties,
      @Named("CoroutineScope_DefaultScope") CoroutineScope scope,
      @Named("Dispatcher_JavaFX") CoroutineDispatcher javaFx
   ) {
      this.componentFlow = componentFlow;
      this.sharedProperties = sharedProperties;
      this.scope = scope;
      this.javaFx = javaFx;
      this.productName = new SimpleStringProperty();
   }

   @NotNull
   public final Flow<DiagnosticOverviewComponent> getComponentFlow() {
      return this.componentFlow;
   }

   @NotNull
   public final SharedProperties getSharedProperties() {
      return this.sharedProperties;
   }

   @NotNull
   public final CoroutineScope getScope() {
      return this.scope;
   }

   @NotNull
   public final CoroutineDispatcher getJavaFx() {
      return this.javaFx;
   }

   private final void updateName(ProductName newProductName) {
      this.productName.unbind();
      ProductName p = newProductName;
      if (p instanceof Given) {
         this.productName.set(((Given)p).getName());
      } else if (Intrinsics.areEqual(p, NotAvailable.INSTANCE)) {
         this.productName.bind(this.sharedProperties.getTextProperty().notAvailable());
      } else if (Intrinsics.areEqual(p, UnknownName.INSTANCE)) {
         this.productName.bind(this.sharedProperties.getTextProperty().unknownName());
      }
   }

   @Override
   public void startSubscriptions() {
      this.stopSubscriptions();
      Flow $this$map$iv = this.componentFlow;
      int $i$f$map = 0;
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      int $i$f$unsafeTransform = 0;
      int $i$f$unsafeFlow = 0;
      this.job = FlowKt.launchIn(
         FlowKt.onEach(
            new DiagnosticOverviewComponentProductNameService$startSubscriptions$$inlined$map$1($this$unsafeTransform$iv$iv),
            new DiagnosticOverviewComponentProductNameService.startSubscriptions$2(this, null)
         ),
         CoroutineScopeKt.plus(this.scope, this.javaFx)
      );
   }

   @Override
   public void stopSubscriptions() {
      if (this.job != null) {
         KotlinBruecke.Job_DefaultImpls_cancel$default(this.job, null, 1, null);
      }

      this.job = null;
   }

   @NotNull
   @Override
   public ObservableStringValue productName() {
      return this.productName;
   }

   @NotNull
   @Override
   public String getProductNameForReport() {
      Object var10000 = this.productName.get();
      Intrinsics.checkNotNullExpressionValue(var10000, "productName.get()");
      return (String)var10000;
   }

   public static final void access$updateName(DiagnosticOverviewComponentProductNameService $this, ProductName newProductName) {
      $this.updateName(newProductName);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a6\u0002\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/DiagnosticOverviewComponentProductNameService$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/bdp/ui/service/productname/DiagnosticOverviewComponentProductNameService;",
            "c",
            "Lkotlinx/coroutines/flow/Flow;",
            "Lcom/bosch/ebike/diagnostic/feature/diagnostic/overview/DiagnosticOverviewComponent;",
            "bdp-ui"
      }
   )
   public interface Provider {
      @NotNull
      DiagnosticOverviewComponentProductNameService get(@NotNull Flow<? extends DiagnosticOverviewComponent> var1);
   }

   @DebugMetadata(
      f = "DiagnosticOverviewComponentProductNameService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosticOverviewComponentProductNameService$startSubscriptions$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/common/productname/ProductName;"}
   )
   static final class startSubscriptions$2 extends SuspendLambda implements Function2<ProductName, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final DiagnosticOverviewComponentProductNameService this$0;

      startSubscriptions$2(
         DiagnosticOverviewComponentProductNameService $receiver,
         Continuation<? super DiagnosticOverviewComponentProductNameService.startSubscriptions$2> $completion
      ) {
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
               ProductName it = (ProductName)this.L$0;
               DiagnosticOverviewComponentProductNameService.access$updateName(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         DiagnosticOverviewComponentProductNameService.startSubscriptions$2 var3 = new DiagnosticOverviewComponentProductNameService.startSubscriptions$2(
            this.this$0, $completion
         );
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull ProductName p1, @Nullable Continuation<? super Unit> p2) {
         return ((DiagnosticOverviewComponentProductNameService.startSubscriptions$2)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
