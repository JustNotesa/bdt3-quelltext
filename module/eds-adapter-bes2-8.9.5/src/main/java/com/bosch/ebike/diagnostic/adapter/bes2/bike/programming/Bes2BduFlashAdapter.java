package com.bosch.ebike.diagnostic.adapter.bes2.bike.programming;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewayPriorityView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2DriveUnitFlashAdapter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u0015\u0016B\u0005\u00a2\u0006\u0002\u0010\u0004J\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000e0\tH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\tH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\fJ%\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00120\t2\u0006\u0010\u0013\u001a\u00020\u000bH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BduFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2UdsFlashAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BDU;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2DriveUnitFlashAdapter;",
         "()V",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BDU;",
         "readApplicationId",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readComponentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "readProductLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "writeApplicationId",
         "",
         "id",
         "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "Provider",
         "eds-adapter-bes2"
   }
)
public final class Bes2BduFlashAdapter extends Bes2UdsFlashAdapter<Bes2Uds.BDU> implements Bes2DriveUnitFlashAdapter {
   @NotNull
   public static final Bes2BduFlashAdapter.Companion Companion = new Bes2BduFlashAdapter.Companion(null);
   @NotNull
   private final Bes2Uds.BDU base = Bes2Uds.BDU.INSTANCE;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BduFlashAdapter.class);

   @NotNull
   public Bes2Uds.BDU getBase() {
      return this.base;
   }

   @Nullable
   @Override
   public Object readProductLine(@NotNull Continuation<? super Either<ErrorResult, Bes2DuProductLine>> $completion) {
      return this.getGateway().readPriority(this.getBase().getProductLine(), $completion);
   }

   @Nullable
   @Override
   public Object readApplicationId(@NotNull Continuation<? super Either<ErrorResult, String>> $completion) {
      return this.getGateway().readPriority(this.getBase().getApplicationIdOem(), $completion);
   }

   @Nullable
   @Override
   public Object writeApplicationId(@NotNull String id, @NotNull Continuation<? super Either<ErrorResult, Unit>> var2) {
      Bes2BduFlashAdapter.writeApplicationId$1 $continuation;
      label37: {
         if (var2 instanceof Bes2BduFlashAdapter.writeApplicationId$1) {
            $continuation = (Bes2BduFlashAdapter.writeApplicationId$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new Bes2BduFlashAdapter.writeApplicationId$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var11;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            AccessLevel var10001 = AccessLevel.LEVEL1;
            Bes2Device var10002 = Bes2Device.BDU;
            $continuation.L$0 = this;
            $continuation.L$1 = id;
            $continuation.label = 1;
            var11 = this.securityAccess(var10001, var10002, $continuation);
            if (var11 == var8) {
               return var8;
            }
            break;
         case 1:
            id = (String)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var11 = $result;
            break;
         case 2:
            int $i$f$andThenKt = 0;
            int $i$a$$andThenKt$Bes2BduFlashAdapter$writeApplicationId$2 = 0;
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)var11;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         Either var14 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var14, "{\n    this.coerceLeft()\n  }");
         return var14;
      } else {
         Unit var12 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$Bes2BduFlashAdapter$writeApplicationId$2 = 0;
         Bes2GatewayPriorityView var13 = this.getGateway();
         Bes2UdsDataPoint.IWritable var15 = this.getBase().getApplicationIdIbd();
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.label = 2;
         Object var10000 = var13.writePriority(var15, id, $continuation);
         return var10000 == var8 ? var8 : (Either)var10000;
      }
   }

   @Nullable
   @Override
   public Object readComponentType(@NotNull Continuation<? super Either<ErrorResult, Bes2ComponentType>> var1) {
      Bes2BduFlashAdapter.readComponentType$1 $continuation;
      label60: {
         if (var1 instanceof Bes2BduFlashAdapter.readComponentType$1) {
            $continuation = (Bes2BduFlashAdapter.readComponentType$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label60;
            }
         }

         $continuation = new Bes2BduFlashAdapter.readComponentType$1(this, var1);
      }

      Either componentType;
      Object var10000;
      label64: {
         Object $result = $continuation.result;
         Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2GatewayPriorityView var9 = this.getGateway();
               Bes2UdsDataPoint.IReadable var10001 = this.getBase().getComponentType();
               $continuation.L$0 = this;
               $continuation.label = 1;
               var10000 = var9.readPriority(var10001, $continuation);
               if (var10000 == var7) {
                  return var7;
               }
               break;
            case 1:

               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            case 2:
               componentType = (Either)$continuation.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break label64;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         componentType = (Either)var10000;
         if (!componentType.isRight() || componentType.getRight() != Bes2ComponentType.COMP_UNSPECIFIED) {
            return componentType;
         }

         LOGGER.warn("Drive unit component type could not be read, try mapping via product line");
         $continuation.L$0 = componentType;
         $continuation.label = 2;
         var10000 = this.readProductLine($continuation);
         if (var10000 == var7) {
            return var7;
         }
      }

      Bes2DuProductLine productLine = (Bes2DuProductLine)((Either)var10000).mapRight(lp$0 -> Bes2BduFlashAdapter.readComponentType$lambda$1((com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine)lp$0)).orElse(null);

      Bes2ComponentType type = switch (productLine == null ? -1 : Bes2BduFlashAdapter.WhenMappings.$EnumSwitchMapping$0[productLine.ordinal()]) {
         case 1 -> Bes2ComponentType.COMP_BDU250;
         case 2 -> Bes2ComponentType.COMP_BDU250;
         case 3 -> Bes2ComponentType.COMP_BDU250;
         case 4 -> Bes2ComponentType.COMP_BDU310;
         case 5 -> Bes2ComponentType.COMP_BDU350;
         case 6 -> Bes2ComponentType.COMP_BDU365;
         case 7 -> Bes2ComponentType.COMP_BDU450;
         case 8 -> Bes2ComponentType.COMP_BDU490;
         default -> null;
      };
      if (type != null) {
         LOGGER.info("Component type mapped to {} by product line {}.", type, productLine);
         Either var11 = Either.right(type);
         Intrinsics.checkNotNullExpressionValue(var11, "right(type)");
         return var11;
      } else {
         LOGGER.error("Component type could not be mapped to product line {}.", productLine);
         return componentType;
      }
   }

   private static final Bes2DuProductLine readComponentType$lambda$1(Bes2DuProductLine it) {
      return it;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BduFlashAdapter$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-adapter-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BduFlashAdapter$Provider;",
            "",
            "get",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/programming/Bes2BduFlashAdapter;",
            "base",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BDU;",
            "eds-adapter-bes2"
      }
   )
   public interface Provider {
      @NotNull
      Bes2BduFlashAdapter get(@NotNull Bes2Uds.BDU var1);
   }

   @DebugMetadata(
      f = "Bes2BduFlashAdapter.kt",
      l = {53, 64},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "componentType"},
      m = "readComponentType",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BduFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readComponentType$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BduFlashAdapter this$0;
      int label;

      readComponentType$1(Bes2BduFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.readComponentType(this);
      }
   }

   @DebugMetadata(
      f = "Bes2BduFlashAdapter.kt",
      l = {47, 48},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "id"},
      m = "writeApplicationId",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.programming.Bes2BduFlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class writeApplicationId$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BduFlashAdapter this$0;
      int label;

      writeApplicationId$1(Bes2BduFlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.writeApplicationId(null, this);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      private WhenMappings() {
      }

      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.values().length];
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_COMFORT_LINE.ordinal()] = 1;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_PERFORMANCE_LINE.ordinal()] = 2;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_X_LINE.ordinal()] = 3;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_ACTIVE40_GEN3.ordinal()] = 4;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_ACTIVE50_GEN3.ordinal()] = 5;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_PERFORMANCE_GEN3_LINE.ordinal()] = 6;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_X_GEN4_LINE.ordinal()] = 7;
         var0[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_PERFORMANCE_GEN4_LINE.ordinal()] = 8;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
