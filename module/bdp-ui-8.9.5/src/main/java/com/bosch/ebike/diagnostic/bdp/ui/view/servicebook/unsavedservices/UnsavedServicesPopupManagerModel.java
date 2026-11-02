package com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices;

import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookEntry;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.UnsavedEntriesOfCurrentBike;
import com.bosch.ebike.diagnostic.bdp.domain.service.servicebook.ServiceBookAddress.DataPoints.UnsavedEntriesOfLastMissingBike;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.BdModuleModel;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.legacy.BusFlowKt;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BikeAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.google.inject.Inject;
import java.util.List;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006\u0015",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/servicebook/unsavedservices/UnsavedServicesPopupManagerModel;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/view/BdModuleModel;",
         "bikeFlashService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "bikeAdapter",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BikeAdapter;)V",
         "noConnectionSinceLastBikeUpdateProperty",
         "Ljavafx/beans/property/SimpleBooleanProperty;",
         "getNoConnectionSinceLastBikeUpdateProperty",
         "()Ljavafx/beans/property/SimpleBooleanProperty;",
         "unsavedEntriesOfCurrentBikeProperty",
         "Ljavafx/beans/property/ObjectProperty;",
         "",
         "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;",
         "getUnsavedEntriesOfCurrentBikeProperty",
         "()Ljavafx/beans/property/ObjectProperty;",
         "unsavedEntriesOfLastMissingBikeProperty",
         "getUnsavedEntriesOfLastMissingBikeProperty",
         "startSubscriptions",
         "",
         "bdp-ui"
   }
)
public final class UnsavedServicesPopupManagerModel extends BdModuleModel {
   @NotNull
   private final BikeFlashService bikeFlashService;
   @NotNull
   private final Bes3BikeAdapter bikeAdapter;
   @NotNull
   private final SimpleBooleanProperty noConnectionSinceLastBikeUpdateProperty;
   @NotNull
   private final ObjectProperty<List<ServiceBookEntry>> unsavedEntriesOfCurrentBikeProperty;
   @NotNull
   private final ObjectProperty<List<ServiceBookEntry>> unsavedEntriesOfLastMissingBikeProperty;

   @Inject
   public UnsavedServicesPopupManagerModel(@NotNull BikeFlashService bikeFlashService, @NotNull Bes3BikeAdapter bikeAdapter) {
      super();
      Intrinsics.checkNotNullParameter(bikeFlashService, "bikeFlashService");
      Intrinsics.checkNotNullParameter(bikeAdapter, "bikeAdapter");
      this.bikeFlashService = bikeFlashService;
      this.bikeAdapter = bikeAdapter;
      this.noConnectionSinceLastBikeUpdateProperty = new SimpleBooleanProperty(false);
      this.unsavedEntriesOfCurrentBikeProperty = new SimpleObjectProperty<>(null);
      this.unsavedEntriesOfLastMissingBikeProperty = new SimpleObjectProperty<>(null);
   }

   @NotNull
   public final SimpleBooleanProperty getNoConnectionSinceLastBikeUpdateProperty() {
      return this.noConnectionSinceLastBikeUpdateProperty;
   }

   @NotNull
   public final ObjectProperty<List<ServiceBookEntry>> getUnsavedEntriesOfCurrentBikeProperty() {
      return this.unsavedEntriesOfCurrentBikeProperty;
   }

   @NotNull
   public final ObjectProperty<List<ServiceBookEntry>> getUnsavedEntriesOfLastMissingBikeProperty() {
      return this.unsavedEntriesOfLastMissingBikeProperty;
   }

   @Override
   public void startSubscriptions() {
      super.startSubscriptions();
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), this.getJavaFx(), null, new UnsavedServicesPopupManagerModel.startSubscriptions$1(this, null), 2, null
      );
   }

   public static final BikeFlashService access$getBikeFlashService$p(UnsavedServicesPopupManagerModel $this) {
      return $this.bikeFlashService;
   }

   public static final Bes3BikeAdapter access$getBikeAdapter$p(UnsavedServicesPopupManagerModel $this) {
      return $this.bikeAdapter;
   }

   public static final Bus access$getBus(UnsavedServicesPopupManagerModel $this) {
      return $this.getBus();
   }

   @DebugMetadata(
      f = "UnsavedServicesPopupManagerModel.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices.UnsavedServicesPopupManagerModel$startSubscriptions$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startSubscriptions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final UnsavedServicesPopupManagerModel this$0;

      startSubscriptions$1(UnsavedServicesPopupManagerModel $receiver, Continuation $completion) {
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
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               FlowKt.launchIn(
                  FlowKt.onEach(
                     FlowKt.combine(
                        UnsavedServicesPopupManagerModel.access$getBikeFlashService$p(this.this$0).getCurrentProgress(),
                        UnsavedServicesPopupManagerModel.access$getBikeAdapter$p(this.this$0).getBikeConnected(),
                        new UnsavedServicesPopupManagerModel.startSubscriptions$1.$1(null)
                     ),
                     new UnsavedServicesPopupManagerModel.startSubscriptions$1.$2(this.this$0, null)
                  ),
                  $this$launch
               );
               Bus bus = UnsavedServicesPopupManagerModel.access$getBus(this.this$0);
               Intrinsics.checkNotNullExpressionValue(bus, "bus");
               FlowKt.launchIn(
                  FlowKt.onEach(
                     BusFlowKt.busFlow(bus, UnsavedEntriesOfCurrentBike.INSTANCE),
                     new UnsavedServicesPopupManagerModel.startSubscriptions$1.$3(this.this$0, null)
                  ),
                  $this$launch
               );
               bus = UnsavedServicesPopupManagerModel.access$getBus(this.this$0);
               Intrinsics.checkNotNullExpressionValue(bus, "bus");
               FlowKt.launchIn(
                  FlowKt.onEach(
                     BusFlowKt.busFlow(bus, UnsavedEntriesOfLastMissingBike.INSTANCE),
                     new UnsavedServicesPopupManagerModel.startSubscriptions$1.$4(this.this$0, null)
                  ),
                  $this$launch
               );
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UnsavedServicesPopupManagerModel.startSubscriptions$1 continuation = new UnsavedServicesPopupManagerModel.startSubscriptions$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((UnsavedServicesPopupManagerModel.startSubscriptions$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "UnsavedServicesPopupManagerModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices.UnsavedServicesPopupManagerModel$startSubscriptions$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "Lkotlin/Pair;", "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;", "", "progress", "bikeConnected"}
      )
      static final class $1
         extends SuspendLambda
         implements Function3<Bes3BikeUpdate, Boolean, Continuation<? super Pair<? extends Bes3BikeUpdate, ? extends Boolean>>, Object> {
         int label;
         Object L$0;
         boolean Z$0;

         $1(Continuation $completion) {
            super(3, $completion);
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Bes3BikeUpdate progress = (Bes3BikeUpdate)this.L$0;
                  boolean bikeConnected = this.Z$0;
                  return new Pair<>(progress, Boxing.boxBoolean(bikeConnected));
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @Nullable
         public final Object invoke(@Nullable Bes3BikeUpdate p1, boolean p2, @Nullable Continuation<? super Pair<? extends Bes3BikeUpdate, ? extends Boolean>> p3) {
            UnsavedServicesPopupManagerModel.startSubscriptions$1.$1 continuation = new UnsavedServicesPopupManagerModel.startSubscriptions$1.$1(p3);
            continuation.L$0 = p1;
            continuation.Z$0 = p2;
            return continuation.invokeSuspend(Unit.INSTANCE);
         }

         @Override
         public final Object invoke(@Nullable Bes3BikeUpdate p1, @Nullable Boolean p2, @Nullable Continuation<? super Pair<? extends Bes3BikeUpdate, ? extends Boolean>> p3) {
            return this.invoke(p1, p2.booleanValue(), p3);
         }
      }

      @DebugMetadata(
         f = "UnsavedServicesPopupManagerModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices.UnsavedServicesPopupManagerModel$startSubscriptions$1$2"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", "Lkotlin/Pair;", "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;", ""}
      )
      static final class $2 extends SuspendLambda implements Function2<Pair<? extends Bes3BikeUpdate, ? extends Boolean>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final UnsavedServicesPopupManagerModel this$0;

         $2(UnsavedServicesPopupManagerModel $receiver, Continuation $completion) {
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
                  Pair it = (Pair)this.L$0;
                  if (it.getFirst() != null) {
                     this.this$0.getNoConnectionSinceLastBikeUpdateProperty().setValue(Boxing.boxBoolean(true));
                  } else if ((Boolean)it.getSecond()) {
                     this.this$0.getNoConnectionSinceLastBikeUpdateProperty().setValue(Boxing.boxBoolean(false));
                  }

                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            UnsavedServicesPopupManagerModel.startSubscriptions$1.$2 continuation = new UnsavedServicesPopupManagerModel.startSubscriptions$1.$2(
               this.this$0, $completion
            );
            continuation.L$0 = value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@NotNull Pair<? extends Bes3BikeUpdate, ? extends Boolean> p1, @Nullable Continuation<? super Unit> p2) {
            return ((UnsavedServicesPopupManagerModel.startSubscriptions$1.$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "UnsavedServicesPopupManagerModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices.UnsavedServicesPopupManagerModel$startSubscriptions$1$3"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;"}
      )
      static final class $3 extends SuspendLambda implements Function2<List<? extends ServiceBookEntry>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final UnsavedServicesPopupManagerModel this$0;

         $3(UnsavedServicesPopupManagerModel $receiver, Continuation $completion) {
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
                  List it = (List)this.L$0;
                  this.this$0.getUnsavedEntriesOfCurrentBikeProperty().setValue(it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            UnsavedServicesPopupManagerModel.startSubscriptions$1.$3 continuation = new UnsavedServicesPopupManagerModel.startSubscriptions$1.$3(
               this.this$0, $completion
            );
            continuation.L$0 = value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@Nullable List<? extends ServiceBookEntry> p1, @Nullable Continuation<? super Unit> p2) {
            return ((UnsavedServicesPopupManagerModel.startSubscriptions$1.$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "UnsavedServicesPopupManagerModel.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.bdp.ui.view.servicebook.unsavedservices.UnsavedServicesPopupManagerModel$startSubscriptions$1$4"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H\u008a@",
         d2 = {"<anonymous>", "", "it", "", "Lcom/bosch/ebike/diagnostic/bdp/domain/service/servicebook/ServiceBookEntry;"}
      )
      static final class $4 extends SuspendLambda implements Function2<List<? extends ServiceBookEntry>, Continuation<? super Unit>, Object> {
         int label;
         Object L$0;
         final UnsavedServicesPopupManagerModel this$0;

         $4(UnsavedServicesPopupManagerModel $receiver, Continuation $completion) {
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
                  List it = (List)this.L$0;
                  this.this$0.getUnsavedEntriesOfLastMissingBikeProperty().setValue(it);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            UnsavedServicesPopupManagerModel.startSubscriptions$1.$4 continuation = new UnsavedServicesPopupManagerModel.startSubscriptions$1.$4(
               this.this$0, $completion
            );
            continuation.L$0 = value;
            return (Continuation<Unit>)(Object)continuation;
         }

         @Nullable
         public final Object invoke(@Nullable List<? extends ServiceBookEntry> p1, @Nullable Continuation<? super Unit> p2) {
            return ((UnsavedServicesPopupManagerModel.startSubscriptions$1.$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }
}
