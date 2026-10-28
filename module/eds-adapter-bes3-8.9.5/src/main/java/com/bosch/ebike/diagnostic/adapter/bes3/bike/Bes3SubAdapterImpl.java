package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.ComponentMessageBusWrapper;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState.DefaultImpls;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.DelayKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001BA\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u00a2\u0006\u0002\u0010\u000fJ\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u0011\u0010\u0017\u001a\u00020\u0016H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0018R\u001a\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3SubAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl;",
         "messageBusWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "singleThreadedDispatcher",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "dataPointCacheManagerFactory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;",
         "brcAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;",
         "additionalDependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;Ljava/util/List;)V",
         "udsIdentificationData",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
         "getUdsIdentificationData",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "doInit",
         "",
         "readBootloaderState",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-adapter-bes3"
   }
)
public abstract class Bes3SubAdapterImpl extends Bes3ComponentAdapterImpl {
   protected Bes3SubAdapterImpl(
      @NotNull ComponentMessageBusWrapper messageBusWrapper,
      @NotNull MessageBusSchedulerService messageBusScheduler,
      @Named("Dispatcher_SingleThreaded") @NotNull CoroutineDispatcher singleThreadedDispatcher,
      @NotNull DataPointCacheManager.Factory dataPointCacheManagerFactory,
      @NotNull Bes3BrcAdapterImpl brcAdapter,
      @NotNull List<? extends IService> additionalDependencies
   ) {
      super(
         messageBusWrapper,
         messageBusScheduler,
         singleThreadedDispatcher,
         dataPointCacheManagerFactory,
         CollectionsKt.plus(CollectionsKt.listOf(brcAdapter), additionalDependencies)
      );
      Intrinsics.checkNotNullParameter(messageBusWrapper, "messageBusWrapper");
      Intrinsics.checkNotNullParameter(messageBusScheduler, "messageBusScheduler");
      Intrinsics.checkNotNullParameter(singleThreadedDispatcher, "singleThreadedDispatcher");
      Intrinsics.checkNotNullParameter(dataPointCacheManagerFactory, "dataPointCacheManagerFactory");
      Intrinsics.checkNotNullParameter(brcAdapter, "brcAdapter");
      Intrinsics.checkNotNullParameter(additionalDependencies, "additionalDependencies");
   }

   public Bes3SubAdapterImpl(
      ComponentMessageBusWrapper var1,
      MessageBusSchedulerService var2,
      CoroutineDispatcher var3,
      DataPointCacheManager.Factory var4,
      Bes3BrcAdapterImpl var5,
      List var6,
      int var7,
      DefaultConstructorMarker var8
   ) {
      this(var1, var2, var3, var4, var5, (var7 & 32) != 0 ? CollectionsKt.emptyList() : var6);
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   protected abstract BikeState<UdsIdentificationData> getUdsIdentificationData();

   @Nullable
   @Override
   public Object readBootloaderState(@NotNull Continuation<? super Unit> $completion) {
      return readBootloaderState$suspendImpl(this, $completion);
   }

   static Object readBootloaderState$suspendImpl(Bes3SubAdapterImpl $this, Continuation var1) {
      Bes3SubAdapterImpl.readBootloaderState$1 $continuation;
      label75: {
         if (var1 instanceof Bes3SubAdapterImpl.readBootloaderState$1) {
            $continuation = (Bes3SubAdapterImpl.readBootloaderState$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label75;
            }
         }

         $continuation = new Bes3SubAdapterImpl.readBootloaderState$1($this, var1);
      }

      Either udsData;
      Object var6;
      label86: {
         label87: {
            label88: {
               label60: {
                  Object var10000;
                  label59: {
                     Object $result = $continuation.result;
                     var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch ($continuation.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           $continuation.L$0 = $this;
                           $continuation.label = 1;
                           if (DelayKt.delay(100L, $continuation) == var6) {
                              return var6;
                           }
                           break;
                        case 1:
                           $this = (Bes3SubAdapterImpl)$continuation.L$0;
                           ResultKt.throwOnFailure($result);
                           break;
                        case 2:
                           $this = (Bes3SubAdapterImpl)$continuation.L$0;
                           ResultKt.throwOnFailure($result);
                           var10000 = $result;
                           break label59;
                        case 3:
                           udsData = (Either)$continuation.L$1;
                           $this = (Bes3SubAdapterImpl)$continuation.L$0;
                           ResultKt.throwOnFailure($result);
                           break label60;
                        case 4:
                           udsData = (Either)$continuation.L$1;
                           $this = (Bes3SubAdapterImpl)$continuation.L$0;
                           ResultKt.throwOnFailure($result);
                           break label88;
                        case 5:
                           udsData = (Either)$continuation.L$1;
                           $this = (Bes3SubAdapterImpl)$continuation.L$0;
                           ResultKt.throwOnFailure($result);
                           break label87;
                        case 6:
                           udsData = (Either)$continuation.L$1;
                           $this = (Bes3SubAdapterImpl)$continuation.L$0;
                           ResultKt.throwOnFailure($result);
                           break label86;
                        case 7:
                           ResultKt.throwOnFailure($result);
                           return Unit.INSTANCE;
                        default:
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     BikeState var7 = $this.getUdsIdentificationData();
                     $continuation.L$0 = $this;
                     $continuation.label = 2;
                     var10000 = DefaultImpls.forceUpdate$default(var7, false, $continuation, 1, null);
                     if (var10000 == var6) {
                        return var6;
                     }
                  }

                  udsData = (Either)var10000;
                  BikeStateImpl var8 = $this.getProductCode();
                  Either var10001 = udsData.mapRight(lp$0 -> Bes3SubAdapterImpl.readBootloaderState$lambda$0((com.bosch.ebike.bes3.messagebus.UdsIdentificationData)lp$0));
                  Intrinsics.checkNotNullExpressionValue(var10001, "udsData.mapRight { it.productCode }");
                  $continuation.L$0 = $this;
                  $continuation.L$1 = udsData;
                  $continuation.label = 3;
                  if (var8.updateCacheExternal$eds_adapter_bes3(var10001, $continuation) == var6) {
                     return var6;
                  }
               }

               BikeStateImpl var9 = $this.getSerialNumber();
               Either var13 = udsData.mapRight(lp$0 -> Bes3SubAdapterImpl.readBootloaderState$lambda$1((com.bosch.ebike.bes3.messagebus.UdsIdentificationData)lp$0));
               Intrinsics.checkNotNullExpressionValue(var13, "udsData.mapRight { it.serialNumber }");
               $continuation.L$0 = $this;
               $continuation.L$1 = udsData;
               $continuation.label = 4;
               if (var9.updateCacheExternal$eds_adapter_bes3(var13, $continuation) == var6) {
                  return var6;
               }
            }

            BikeStateImpl var10 = $this.getSoftwareVersion();
            Either var14 = udsData.mapRight(lp$0 -> Bes3SubAdapterImpl.readBootloaderState$lambda$2((com.bosch.ebike.bes3.messagebus.UdsIdentificationData)lp$0));
            Intrinsics.checkNotNullExpressionValue(var14, "udsData.mapRight { it.softwareVersion }");
            $continuation.L$0 = $this;
            $continuation.L$1 = udsData;
            $continuation.label = 5;
            if (var10.updateCacheExternal$eds_adapter_bes3(var14, $continuation) == var6) {
               return var6;
            }
         }

         BikeStateImpl var11 = $this.getBootloaderVersion();
         Either var15 = udsData.mapRight(lp$0 -> Bes3SubAdapterImpl.readBootloaderState$lambda$3((com.bosch.ebike.bes3.messagebus.UdsIdentificationData)lp$0));
         Intrinsics.checkNotNullExpressionValue(var15, "udsData.mapRight { it.bootloaderSoftwareVersion }");
         $continuation.L$0 = $this;
         $continuation.L$1 = udsData;
         $continuation.label = 6;
         if (var11.updateCacheExternal$eds_adapter_bes3(var15, $continuation) == var6) {
            return var6;
         }
      }

      BikeStateImpl var12 = $this.getHardwareSoftwareVersion();
      Either var3 = udsData.mapRight(lp$0 -> Bes3SubAdapterImpl.readBootloaderState$lambda$4((com.bosch.ebike.bes3.messagebus.UdsIdentificationData)lp$0));
      Intrinsics.checkNotNullExpressionValue(var3, "udsData.mapRight { it.hardwareSoftwareVersion }");
      $continuation.L$0 = null;
      $continuation.L$1 = null;
      $continuation.label = 7;
      return var12.updateCacheExternal$eds_adapter_bes3(var3, $continuation) == var6 ? var6 : Unit.INSTANCE;
   }

   private static final ProductCode readBootloaderState$lambda$0(UdsIdentificationData it) {
      return it.getProductCode();
   }

   private static final SerialNumber readBootloaderState$lambda$1(UdsIdentificationData it) {
      return it.getSerialNumber();
   }

   private static final SoftwareVersion readBootloaderState$lambda$2(UdsIdentificationData it) {
      return it.getSoftwareVersion();
   }

   private static final SoftwareVersion readBootloaderState$lambda$3(UdsIdentificationData it) {
      return it.getBootloaderSoftwareVersion();
   }

   private static final ShortVersion readBootloaderState$lambda$4(UdsIdentificationData it) {
      return it.getHardwareSoftwareVersion();
   }

   @DebugMetadata(
      f = "Bes3SubAdapterImpl.kt",
      l = {50, 51, 52, 53, 54, 55, 56},
      i = {0, 1, 2, 2, 3, 3, 4, 4, 5, 5},
      s = {"L$0", "L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"},
      n = {"$this", "$this", "$this", "udsData", "$this", "udsData", "$this", "udsData", "$this", "udsData"},
      m = "readBootloaderState$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3SubAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readBootloaderState$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes3SubAdapterImpl this$0;
      int label;

      readBootloaderState$1(Bes3SubAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes3SubAdapterImpl.readBootloaderState$suspendImpl(this.this$0, this);
      }
   }
}
