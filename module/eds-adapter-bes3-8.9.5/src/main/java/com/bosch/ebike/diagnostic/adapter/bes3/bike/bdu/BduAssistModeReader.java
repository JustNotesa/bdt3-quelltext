package com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu;

import com.bosch.ebike.bes3.messagebus.ApplicationIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf4ActiveAssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.AssistModeInformation;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BduAdapterImpl;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.KEitherUtilsKt;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduAssistMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\"\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000b\u0010\u0006\u001a\u00070\u0007\u00a2\u0006\u0002\b\b\u00a2\u0006\u0002\u0010\tJ-\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001eJ-\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020 0\u00172\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u001eJ-\u0010!\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\r0\u00172\u0006\u0010\u001c\u001a\u00020\u001dH\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\b#\u0010$JG\u0010%\u001a&\u0012\u0004\u0012\u00020\u0018\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020 0&0\r0\u0017*\b\u0012\u0004\u0012\u00020\u00120\r2\u0006\u0010\u001c\u001a\u00020\u001dH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010'R(\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\f\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0\r0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R(\u0010\u0010\u001a\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00120\u00120\r0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R(\u0010\u0013\u001a\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00120\u00120\r0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0013\u0010\u0006\u001a\u00070\u0007\u00a2\u0006\u0002\b\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R(\u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00120\u00120\r0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R(\u0010\u0015\u001a\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00120\u00120\r0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bdu/BduAssistModeReader;",
         "",
         "owner",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;",
         "scope",
         "Lkotlinx/coroutines/CoroutineScope;",
         "io",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "Lorg/jetbrains/annotations/BlockingExecutor;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;)V",
         "activeAssistModes",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf4ActiveAssistModeIdentifier;",
         "",
         "",
         "kotlin.jvm.PlatformType",
         "availableAssistModesLower",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
         "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
         "availableAssistModesUpper",
         "requiredAssistModesLower",
         "requiredAssistModesUpper",
         "getAssistModeInformation",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/bes3/messagebus/AssistModeInformation;",
         "id",
         "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
         "inForeground",
         "",
         "(Lcom/bosch/ebike/bes3/messagebus/ConfigId;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getAssistModeStrength",
         "",
         "getAssistModes",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduAssistMode;",
         "getAssistModes$eds_adapter_bes3",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getDetails",
         "Lkotlin/Triple;",
         "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "eds-adapter-bes3"
   }
)
public final class BduAssistModeReader {
   @NotNull
   private final Bes3BduAdapterImpl owner;
   @NotNull
   private final CoroutineScope scope;
   @NotNull
   private final CoroutineDispatcher io;
   @NotNull
   private final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> availableAssistModesLower;
   @NotNull
   private final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> availableAssistModesUpper;
   @NotNull
   private final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> requiredAssistModesLower;
   @NotNull
   private final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> requiredAssistModesUpper;
   @NotNull
   private final BikeStateImpl<ArrayOf4ActiveAssistModeIdentifier, List<String>> activeAssistModes;

   public BduAssistModeReader(@NotNull Bes3BduAdapterImpl owner, @NotNull CoroutineScope scope, @NotNull CoroutineDispatcher io) {
      super();
      Intrinsics.checkNotNullParameter(owner, "owner");
      Intrinsics.checkNotNullParameter(scope, "scope");
      Intrinsics.checkNotNullParameter(io, "io");
      this.owner = owner;
      this.scope = scope;
      this.io = io;
      this.availableAssistModesLower = this.owner.getAvailableAssistModesLower$eds_adapter_bes3();
      this.availableAssistModesUpper = this.owner.getAvailableAssistModesUpper$eds_adapter_bes3();
      this.requiredAssistModesLower = this.owner.getRequiredAssistModesLower$eds_adapter_bes3();
      this.requiredAssistModesUpper = this.owner.getRequiredAssistModesUpper$eds_adapter_bes3();
      this.activeAssistModes = this.owner.getActiveAssistModes$eds_adapter_bes3();
   }

   private final Object getAssistModeInformation(
      ConfigId id, boolean inForeground, Continuation<? super Either<ErrorResult, AssistModeInformation>> $completion
   ) {
      return this.owner.getAssistModeInformation$eds_adapter_bes3(id, inForeground, $completion);
   }

   private final Object getAssistModeStrength(ConfigId id, boolean inForeground, Continuation<? super Either<ErrorResult, Integer>> $completion) {
      return this.owner.getAssistModeStrength$eds_adapter_bes3(id, inForeground, $completion);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object getDetails(
      List<ApplicationIdentifier> $this$getDetails,
      boolean inForeground,
      Continuation<? super Either<ErrorResult, List<Triple<ApplicationIdentifier, AssistModeInformation, Integer>>>> var3
   ) {
      BduAssistModeReader.getDetails$1 $continuation;
      label54: {
         if (var3 instanceof BduAssistModeReader.getDetails$1) {
            $continuation = (BduAssistModeReader.getDetails$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label54;
            }
         }

         $continuation = new BduAssistModeReader.getDetails$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var21 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Collection destination$iv$iv;
      Iterator var9;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Iterable $this$map$iv = $this$getDetails;
            int $i$f$map = 0;
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            int $i$f$mapTo = 0;
            var9 = $this$mapTo$iv$iv.iterator();
            break;
         }
         case 1: {
            int $i$f$map = 0;
            int $i$f$mapTo = 0;
            int $i$a$$map$BduAssistModeReader$getDetails$2 = 0;
            inForeground = $continuation.Z$0;
            Collection var37 = (Collection)$continuation.L$5;
            Either var29 = (Either)$continuation.L$4;
            Deferred strength = (Deferred)$continuation.L$3;
            var9 = (Iterator)$continuation.L$2;
            destination$iv$iv = (Collection)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Either var33 = (Either)$result;
            var29 = var29;
            $continuation.L$0 = this;
            $continuation.L$1 = destination$iv$iv;
            $continuation.L$2 = var9;
            $continuation.L$3 = var29;
            $continuation.L$4 = var33;
            $continuation.L$5 = var37;
            $continuation.Z$0 = inForeground;
            $continuation.label = 2;
            Object var10000 = strength.await($continuation);
            if (var10000 == var21) {
               return var21;
            }

            Object var35 = var10000;
            var37.add(var29.and(var33, (Either)var35));
            break;
         }
         case 2: {
            int $i$f$map = 0;
            int $i$f$mapTo = 0;
            int $i$a$$map$BduAssistModeReader$getDetails$2 = 0;
            inForeground = $continuation.Z$0;
            Collection var18 = (Collection)$continuation.L$5;
            Either var16 = (Either)$continuation.L$4;
            Either var15 = (Either)$continuation.L$3;
            var9 = (Iterator)$continuation.L$2;
            destination$iv$iv = (Collection)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Object var17 = $result;
            var18.add(var15.and(var16, (Either)var17));
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (var9.hasNext()) {
         Object item$iv$iv = var9.next();
         ApplicationIdentifier applicationIdentifier = (ApplicationIdentifier)item$iv$iv;
         Collection var38 = destination$iv$iv;
         int $i$a$$map$BduAssistModeReader$getDetails$2 = 0;
         Deferred info = KotlinBruecke.BuildersKt_async$default(
            this.scope, this.io, null, new BduAssistModeReader.getDetails$2$info$1(this, applicationIdentifier, inForeground, null), 2, null
         );
         Deferred strength = KotlinBruecke.BuildersKt_async$default(
            this.scope, this.io, null, new BduAssistModeReader.getDetails$2$strength$1(this, applicationIdentifier, inForeground, null), 2, null
         );
         Either var31 = Either.right(applicationIdentifier);
         $continuation.L$0 = this;
         $continuation.L$1 = destination$iv$iv;
         $continuation.L$2 = var9;
         $continuation.L$3 = strength;
         $continuation.L$4 = var31;
         $continuation.L$5 = var38;
         $continuation.Z$0 = inForeground;
         $continuation.label = 1;
         Object var39 = info.await($continuation);
         if (var39 == var21) {
            return var21;
         }

         Either var34 = (Either)var39;
         var31 = var31;
         $continuation.L$0 = this;
         $continuation.L$1 = destination$iv$iv;
         $continuation.L$2 = var9;
         $continuation.L$3 = var31;
         $continuation.L$4 = var34;
         $continuation.L$5 = var38;
         $continuation.Z$0 = inForeground;
         $continuation.label = 2;
         var39 = strength.await($continuation);
         if (var39 == var21) {
            return var21;
         }

         Object var36 = var39;
         var38.add(var31.and(var34, (Either)var36));
      }

      return KEitherUtilsKt.flattenAsList((Iterable & List)destination$iv$iv);
   }

   @Nullable
   public final Object getAssistModes$eds_adapter_bes3(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, List<BduAssistMode>>> var2) {
      BduAssistModeReader.getAssistModes$1 $continuation;
      label54: {
         if (var2 instanceof BduAssistModeReader.getAssistModes$1) {
            $continuation = (BduAssistModeReader.getAssistModes$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label54;
            }
         }

         $continuation = new BduAssistModeReader.getAssistModes$1(this, var2);
      }

      Either var7;
      Object var10000;
      label47: {
         Deferred activeAmsDeferred;
         Object var10;
         label46: {
            Object $result = $continuation.result;
            var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Deferred assistModesUpper;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Deferred assistModesLower = KotlinBruecke.BuildersKt_async$default(
                     this.scope, this.io, null, new BduAssistModeReader.getAssistModes$assistModesLower$1(this, inForeground, null), 2, null
                  );
                  assistModesUpper = KotlinBruecke.BuildersKt_async$default(
                     this.scope, this.io, null, new BduAssistModeReader.getAssistModes$assistModesUpper$1(this, inForeground, null), 2, null
                  );
                  activeAmsDeferred = KotlinBruecke.BuildersKt_async$default(
                     this.scope, this.io, null, new BduAssistModeReader.getAssistModes$activeAmsDeferred$1(this, inForeground, null), 2, null
                  );
                  $continuation.L$0 = assistModesUpper;
                  $continuation.L$1 = activeAmsDeferred;
                  $continuation.label = 1;
                  var10000 = assistModesLower.await($continuation);
                  if (var10000 == var10) {
                     return var10;
                  }
                  break;
               case 1:
                  activeAmsDeferred = (Deferred)$continuation.L$1;
                  assistModesUpper = (Deferred)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break;
               case 2:
                  var7 = (Either)$continuation.L$1;
                  activeAmsDeferred = (Deferred)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break label46;
               case 3:
                  var7 = (Either)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break label47;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var7 = (Either)var10000;
            $continuation.L$0 = activeAmsDeferred;
            $continuation.L$1 = var7;
            $continuation.label = 2;
            var10000 = assistModesUpper.await($continuation);
            if (var10000 == var10) {
               return var10;
            }
         }

         var7 = var7.and((Either)var10000).mapRight(BduAssistModeReader::getAssistModes$lambda$1);
         $continuation.L$0 = var7;
         $continuation.L$1 = null;
         $continuation.label = 3;
         var10000 = activeAmsDeferred.await($continuation);
         if (var10000 == var10) {
            return var10;
         }
      }

      Either result = var7.and((Either)var10000).mapRight(BduAssistModeReader::getAssistModes$lambda$3);
      Intrinsics.checkNotNullExpressionValue(result, "result");
      return result;
   }

   private static final List getAssistModes$lambda$1(Pair var0) {
      List amLower = (List)var0.component1();
      List amUpper = (List)var0.component2();
      Intrinsics.checkNotNullExpressionValue(amLower, "amLower");
      Collection var10000 = amLower;
      Intrinsics.checkNotNullExpressionValue(amUpper, "amUpper");
      return CollectionsKt.plus(var10000, amUpper);
   }

   private static final List getAssistModes$lambda$3(Pair var0) {
      List allAms = (List)var0.component1();
      List activeAms = (List)var0.component2();
      Intrinsics.checkNotNullExpressionValue(allAms, "allAms");
      Iterable $this$map$iv = allAms;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Triple var10 = (Triple)item$iv$iv;
         Collection var15 = destination$iv$iv;
         int $i$a$$map$BduAssistModeReader$getAssistModes$result$2$1 = 0;
         ApplicationIdentifier identifier = (ApplicationIdentifier)var10.component1();
         AssistModeInformation info = (AssistModeInformation)var10.component2();
         int strength = ((Number)var10.component3()).intValue();
         String var10002 = info.getNameShort();
         Intrinsics.checkNotNullExpressionValue(var10002, "info.nameShort");
         String var10003 = info.getNameLong();
         Intrinsics.checkNotNullExpressionValue(var10003, "info.nameLong");
         String var10004 = identifier.getConfigId().getValue();
         Intrinsics.checkNotNullExpressionValue(var10004, "identifier.configId.value");
         var15.add(
            new BduAssistMode(var10002, var10003, var10004, identifier.getConfigVersion(), activeAms.contains(identifier.getConfigId().getValue()), strength)
         );
      }

      return (List)destination$iv$iv;
   }

   public static final Object access$getAssistModeInformation(BduAssistModeReader $this, ConfigId id, boolean inForeground, Continuation $completion) {
      return $this.getAssistModeInformation(id, inForeground, $completion);
   }

   public static final Object access$getAssistModeStrength(BduAssistModeReader $this, ConfigId id, boolean inForeground, Continuation $completion) {
      return $this.getAssistModeStrength(id, inForeground, $completion);
   }

   public static final Object access$getDetails(BduAssistModeReader $this, List $receiver, boolean inForeground, Continuation $completion) {
      return $this.getDetails($receiver, inForeground, $completion);
   }

   public static final BikeStateImpl access$getAvailableAssistModesLower$p(BduAssistModeReader $this) {
      return $this.availableAssistModesLower;
   }

   public static final BikeStateImpl access$getAvailableAssistModesUpper$p(BduAssistModeReader $this) {
      return $this.availableAssistModesUpper;
   }

   public static final BikeStateImpl access$getActiveAssistModes$p(BduAssistModeReader $this) {
      return $this.activeAssistModes;
   }

   @DebugMetadata(
      f = "BduAssistModeReader.kt",
      l = {59, 59, 61},
      i = {0, 0, 1},
      s = {"L$0", "L$1", "L$0"},
      n = {"assistModesUpper", "activeAmsDeferred", "activeAmsDeferred"},
      m = "getAssistModes$eds_adapter_bes3",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu.BduAssistModeReader"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getAssistModes$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final BduAssistModeReader this$0;
      int label;

      getAssistModes$1(BduAssistModeReader this$0, Continuation<? super BduAssistModeReader.getAssistModes$1> $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.getAssistModes$eds_adapter_bes3(false, this);
      }
   }

   @DebugMetadata(
      f = "BduAssistModeReader.kt",
      l = 58,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu.BduAssistModeReader$getAssistModes$activeAmsDeferred$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u00030\u0001*\u00020\u0006H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "",
            "kotlin.jvm.PlatformType",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class getAssistModes$activeAmsDeferred$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, List<? extends String>>>, Object> {
      int label;
      final BduAssistModeReader this$0;
      final boolean $inForeground;

      getAssistModes$activeAmsDeferred$1(
         BduAssistModeReader $receiver, boolean $inForeground, Continuation<? super BduAssistModeReader.getAssistModes$activeAmsDeferred$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = BduAssistModeReader.access$getActiveAssistModes$p(this.this$0);
               boolean var10001 = this.$inForeground;
               Continuation var10002 = this;
               this.label = 1;
               var10000 = (BikeStateImpl)var10000.forceUpdate(var10001, var10002);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = (BikeStateImpl)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getAssistModes$activeAmsDeferred$1(this.this$0, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, List<String>>> p2) {
         return ((BduAssistModeReader.getAssistModes$activeAmsDeferred$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BduAssistModeReader.kt",
      l = {53, 53},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu.BduAssistModeReader$getAssistModes$assistModesLower$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u00030\u0001*\u00020\bH\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lkotlin/Triple;",
            "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
            "Lcom/bosch/ebike/bes3/messagebus/AssistModeInformation;",
            "",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class getAssistModes$assistModesLower$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, List<? extends Triple<? extends ApplicationIdentifier, ? extends AssistModeInformation, ? extends Integer>>>>, Object> {
      int label;
      final BduAssistModeReader this$0;
      final boolean $inForeground;

      getAssistModes$assistModesLower$1(
         BduAssistModeReader $receiver, boolean $inForeground, Continuation<? super BduAssistModeReader.getAssistModes$assistModesLower$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var11;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeStateImpl var12 = BduAssistModeReader.access$getAvailableAssistModesLower$p(this.this$0);
               boolean var10001 = this.$inForeground;
               Continuation var10002 = this;
               this.label = 1;
               var11 = var12.forceUpdate(var10001, var10002);
               if (var11 == var8) {
                  return var8;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var11 = $result;
               break;
            case 2:
               int $i$f$andThenKt = 0;
               int $i$a$$andThenKt$BduAssistModeReader$getAssistModes$assistModesLower$1$1 = 0;
               ResultKt.throwOnFailure($result);
               return (Either)$result;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either $this$andThenKt$iv = (Either)var11;
         BduAssistModeReader var3 = this.this$0;
         boolean var4 = this.$inForeground;
         int $i$f$andThenKt = 0;
         if ($this$andThenKt$iv.isLeft()) {
            Either var13 = $this$andThenKt$iv.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(var13, "{\n    this.coerceLeft()\n  }");
            return var13;
         } else {
            List it = (List)$this$andThenKt$iv.getRight();
            int $i$a$$andThenKt$BduAssistModeReader$getAssistModes$assistModesLower$1$1 = 0;
            this.label = 2;
            var11 = BduAssistModeReader.access$getDetails(var3, it, var4, this);
            return var11 == var8 ? var8 : (Either)var11;
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getAssistModes$assistModesLower$1(this.this$0, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(
         @NotNull CoroutineScope p1,
         @Nullable Continuation<? super Either<ErrorResult, List<Triple<ApplicationIdentifier, AssistModeInformation, Integer>>>> p2
      ) {
         return ((BduAssistModeReader.getAssistModes$assistModesLower$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BduAssistModeReader.kt",
      l = {56, 56},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu.BduAssistModeReader$getAssistModes$assistModesUpper$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a&\u0012\u0004\u0012\u00020\u0002\u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00040\u00030\u0001*\u00020\bH\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lkotlin/Triple;",
            "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
            "Lcom/bosch/ebike/bes3/messagebus/AssistModeInformation;",
            "",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class getAssistModes$assistModesUpper$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, List<? extends Triple<? extends ApplicationIdentifier, ? extends AssistModeInformation, ? extends Integer>>>>, Object> {
      int label;
      final BduAssistModeReader this$0;
      final boolean $inForeground;

      getAssistModes$assistModesUpper$1(
         BduAssistModeReader $receiver, boolean $inForeground, Continuation<? super BduAssistModeReader.getAssistModes$assistModesUpper$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var11;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeStateImpl var12 = BduAssistModeReader.access$getAvailableAssistModesUpper$p(this.this$0);
               boolean var10001 = this.$inForeground;
               Continuation var10002 = this;
               this.label = 1;
               var11 = var12.forceUpdate(var10001, var10002);
               if (var11 == var8) {
                  return var8;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var11 = $result;
               break;
            case 2:
               int $i$f$andThenKt = 0;
               int $i$a$$andThenKt$BduAssistModeReader$getAssistModes$assistModesUpper$1$1 = 0;
               ResultKt.throwOnFailure($result);
               return (Either)$result;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either $this$andThenKt$iv = (Either)var11;
         BduAssistModeReader var3 = this.this$0;
         boolean var4 = this.$inForeground;
         int $i$f$andThenKt = 0;
         if ($this$andThenKt$iv.isLeft()) {
            Either var13 = $this$andThenKt$iv.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(var13, "{\n    this.coerceLeft()\n  }");
            return var13;
         } else {
            List it = (List)$this$andThenKt$iv.getRight();
            int $i$a$$andThenKt$BduAssistModeReader$getAssistModes$assistModesUpper$1$1 = 0;
            this.label = 2;
            var11 = BduAssistModeReader.access$getDetails(var3, it, var4, this);
            return var11 == var8 ? var8 : (Either)var11;
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getAssistModes$assistModesUpper$1(this.this$0, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(
         @NotNull CoroutineScope p1,
         @Nullable Continuation<? super Either<ErrorResult, List<Triple<ApplicationIdentifier, AssistModeInformation, Integer>>>> p2
      ) {
         return ((BduAssistModeReader.getAssistModes$assistModesUpper$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BduAssistModeReader.kt",
      l = {48, 48},
      i = {0, 0, 0, 0, 1, 1, 1},
      s = {"L$0", "L$1", "L$3", "Z$0", "L$0", "L$1", "Z$0"},
      n = {"this", "destination$iv$iv", "strength", "inForeground", "this", "destination$iv$iv", "inForeground"},
      m = "getDetails",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu.BduAssistModeReader"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getDetails$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object L$4;
      Object L$5;
      boolean Z$0;
      Object result;
      final BduAssistModeReader this$0;
      int label;

      getDetails$1(BduAssistModeReader this$0, Continuation<? super BduAssistModeReader.getDetails$1> $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BduAssistModeReader.access$getDetails(this.this$0, null, false, this);
      }
   }

   @DebugMetadata(
      f = "BduAssistModeReader.kt",
      l = 46,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu.BduAssistModeReader$getDetails$2$info$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/bes3/messagebus/AssistModeInformation;",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class getDetails$2$info$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, AssistModeInformation>>, Object> {
      int label;
      final BduAssistModeReader this$0;
      final ApplicationIdentifier $applicationIdentifier;
      final boolean $inForeground;

      getDetails$2$info$1(
         BduAssistModeReader $receiver,
         ApplicationIdentifier $applicationIdentifier,
         boolean $inForeground,
         Continuation<? super BduAssistModeReader.getDetails$2$info$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$applicationIdentifier = $applicationIdentifier;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = this.this$0;
               ConfigId var10001 = this.$applicationIdentifier.getConfigId();
               Intrinsics.checkNotNullExpressionValue(var10001, "applicationIdentifier.configId");
               boolean var10002 = this.$inForeground;
               Continuation var10003 = this;
               this.label = 1;
               var10000 = (BduAssistModeReader)BduAssistModeReader.access$getAssistModeInformation(var10000, var10001, var10002, var10003);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = (BduAssistModeReader)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getDetails$2$info$1(this.this$0, this.$applicationIdentifier, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, AssistModeInformation>> p2) {
         return ((BduAssistModeReader.getDetails$2$info$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BduAssistModeReader.kt",
      l = 47,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu.BduAssistModeReader$getDetails$2$strength$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class getDetails$2$strength$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, Integer>>, Object> {
      int label;
      final BduAssistModeReader this$0;
      final ApplicationIdentifier $applicationIdentifier;
      final boolean $inForeground;

      getDetails$2$strength$1(
         BduAssistModeReader $receiver,
         ApplicationIdentifier $applicationIdentifier,
         boolean $inForeground,
         Continuation<? super BduAssistModeReader.getDetails$2$strength$1> $completion
      ) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$applicationIdentifier = $applicationIdentifier;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = this.this$0;
               ConfigId var10001 = this.$applicationIdentifier.getConfigId();
               Intrinsics.checkNotNullExpressionValue(var10001, "applicationIdentifier.configId");
               boolean var10002 = this.$inForeground;
               Continuation var10003 = this;
               this.label = 1;
               var10000 = (BduAssistModeReader)BduAssistModeReader.access$getAssistModeStrength(var10000, var10001, var10002, var10003);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = (BduAssistModeReader)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getDetails$2$strength$1(this.this$0, this.$applicationIdentifier, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, Integer>> p2) {
         return ((BduAssistModeReader.getDetails$2$strength$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
