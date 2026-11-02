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
      Continuation<? super Either<ErrorResult, List<Triple<ApplicationIdentifier, AssistModeInformation, Integer>>>> $completion
   ) {
      BduAssistModeReader.getDetails$1 $continuation;
      label54: {
         if ($completion instanceof BduAssistModeReader.getDetails$1) {
            $continuation = (BduAssistModeReader.getDetails$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label54;
            }
         }

         $continuation = new BduAssistModeReader.getDetails$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Collection destination$iv$iv;
      Iterator iterator;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Iterable $this$map$iv = $this$getDetails;
            Iterable $this$mapTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
            iterator = $this$mapTo$iv$iv.iterator();
            break;
         }
         case 1: {
            inForeground = $continuation.Z$0;
            Collection destinationCollection = (Collection)$continuation.L$5;
            Either identifierResult = (Either)$continuation.L$4;
            Deferred strength = (Deferred)$continuation.L$3;
            iterator = (Iterator)$continuation.L$2;
            destination$iv$iv = (Collection)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Either infoResult = (Either)$result;
            identifierResult = identifierResult;
            $continuation.L$0 = this;
            $continuation.L$1 = destination$iv$iv;
            $continuation.L$2 = iterator;
            $continuation.L$3 = identifierResult;
            $continuation.L$4 = infoResult;
            $continuation.L$5 = destinationCollection;
            $continuation.Z$0 = inForeground;
            $continuation.label = 2;
            Object strengthAwaitResult = strength.await($continuation);
            if (strengthAwaitResult == coroutineSuspended) {
               return coroutineSuspended;
            }

            Object strengthResult = strengthAwaitResult;
            destinationCollection.add(identifierResult.and(infoResult, (Either)strengthResult));
            break;
         }
         case 2: {
            inForeground = $continuation.Z$0;
            Collection resumedDestination = (Collection)$continuation.L$5;
            Either resumedInfoResult = (Either)$continuation.L$4;
            Either resumedIdentifierResult = (Either)$continuation.L$3;
            iterator = (Iterator)$continuation.L$2;
            destination$iv$iv = (Collection)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            Object resumedStrengthResult = $result;
            resumedDestination.add(resumedIdentifierResult.and(resumedInfoResult, (Either)resumedStrengthResult));
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (iterator.hasNext()) {
         Object item$iv$iv = iterator.next();
         ApplicationIdentifier applicationIdentifier = (ApplicationIdentifier)item$iv$iv;
         Collection itemDestination = destination$iv$iv;
         Deferred info = KotlinBruecke.BuildersKt_async$default(
            this.scope, this.io, null, new BduAssistModeReader.getDetails$2$info$1(this, applicationIdentifier, inForeground, null), 2, null
         );
         Deferred strength = KotlinBruecke.BuildersKt_async$default(
            this.scope, this.io, null, new BduAssistModeReader.getDetails$2$strength$1(this, applicationIdentifier, inForeground, null), 2, null
         );
         Either identifierResultForItem = Either.right(applicationIdentifier);
         $continuation.L$0 = this;
         $continuation.L$1 = destination$iv$iv;
         $continuation.L$2 = iterator;
         $continuation.L$3 = strength;
         $continuation.L$4 = identifierResultForItem;
         $continuation.L$5 = itemDestination;
         $continuation.Z$0 = inForeground;
         $continuation.label = 1;
         Object awaitResult = info.await($continuation);
         if (awaitResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         Either infoResultForItem = (Either)awaitResult;
         identifierResultForItem = identifierResultForItem;
         $continuation.L$0 = this;
         $continuation.L$1 = destination$iv$iv;
         $continuation.L$2 = iterator;
         $continuation.L$3 = identifierResultForItem;
         $continuation.L$4 = infoResultForItem;
         $continuation.L$5 = itemDestination;
         $continuation.Z$0 = inForeground;
         $continuation.label = 2;
         awaitResult = strength.await($continuation);
         if (awaitResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         Object strengthResultForItem = awaitResult;
         itemDestination.add(identifierResultForItem.and(infoResultForItem, (Either)strengthResultForItem));
      }

      return KEitherUtilsKt.flattenAsList((Iterable & List)destination$iv$iv);
   }

   @Nullable
   public final Object getAssistModes$eds_adapter_bes3(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, List<BduAssistMode>>> $completion) {
      BduAssistModeReader.getAssistModes$1 $continuation;
      label54: {
         if ($completion instanceof BduAssistModeReader.getAssistModes$1) {
            $continuation = (BduAssistModeReader.getAssistModes$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label54;
            }
         }

         $continuation = new BduAssistModeReader.getAssistModes$1(this, $completion);
      }

      Either combinedResult;
      Object awaitResult;
      label47: {
         Deferred activeAmsDeferred;
         Object coroutineSuspended;
         label46: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
                  awaitResult = assistModesLower.await($continuation);
                  if (awaitResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  activeAmsDeferred = (Deferred)$continuation.L$1;
                  assistModesUpper = (Deferred)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  awaitResult = $result;
                  break;
               case 2:
                  combinedResult = (Either)$continuation.L$1;
                  activeAmsDeferred = (Deferred)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  awaitResult = $result;
                  break label46;
               case 3:
                  combinedResult = (Either)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  awaitResult = $result;
                  break label47;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            combinedResult = (Either)awaitResult;
            $continuation.L$0 = activeAmsDeferred;
            $continuation.L$1 = combinedResult;
            $continuation.label = 2;
            awaitResult = assistModesUpper.await($continuation);
            if (awaitResult == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         combinedResult = combinedResult.and((Either)awaitResult).mapRight(lp$0 -> BduAssistModeReader.getAssistModes$lambda$1((kotlin.Pair)lp$0));
         $continuation.L$0 = combinedResult;
         $continuation.L$1 = null;
         $continuation.label = 3;
         awaitResult = activeAmsDeferred.await($continuation);
         if (awaitResult == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      Either result = combinedResult.and((Either)awaitResult).mapRight(lp$0 -> BduAssistModeReader.getAssistModes$lambda$3((kotlin.Pair)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "result");
      return result;
   }

   private static final List getAssistModes$lambda$1(Pair pair) {
      List amLower = (List)pair.component1();
      List amUpper = (List)pair.component2();
      Intrinsics.checkNotNullExpressionValue(amLower, "amLower");
      Collection amLowerCollection = amLower;
      Intrinsics.checkNotNullExpressionValue(amUpper, "amUpper");
      return CollectionsKt.plus(amLowerCollection, amUpper);
   }

   private static final List getAssistModes$lambda$3(Pair pair) {
      List allAms = (List)pair.component1();
      List activeAms = (List)pair.component2();
      Intrinsics.checkNotNullExpressionValue(allAms, "allAms");
      Iterable $this$map$iv = allAms;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Triple triple = (Triple)item$iv$iv;
         Collection assistModes = destination$iv$iv;
         ApplicationIdentifier identifier = (ApplicationIdentifier)triple.component1();
         AssistModeInformation info = (AssistModeInformation)triple.component2();
         int strength = ((Number)triple.component3()).intValue();
         String nameShort = info.getNameShort();
         Intrinsics.checkNotNullExpressionValue(nameShort, "info.nameShort");
         String nameLong = info.getNameLong();
         Intrinsics.checkNotNullExpressionValue(nameLong, "info.nameLong");
         String configIdValue = identifier.getConfigId().getValue();
         Intrinsics.checkNotNullExpressionValue(configIdValue, "identifier.configId.value");
         assistModes.add(
            new BduAssistMode(nameShort, nameLong, configIdValue, identifier.getConfigVersion(), activeAms.contains(identifier.getConfigId().getValue()), strength)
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

      getAssistModes$1(BduAssistModeReader this$0, Continuation $completion) {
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
      implements Function2<Object, Object, Object> {
      int label;
      final BduAssistModeReader this$0;
      final boolean $inForeground;

      getAssistModes$activeAmsDeferred$1(BduAssistModeReader $receiver, boolean $inForeground, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object updateResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               updateResult = BduAssistModeReader.access$getActiveAssistModes$p(this.this$0);
               boolean inForeground = this.$inForeground;
               Continuation continuation = this;
               this.label = 1;
               updateResult = ((BikeStateImpl)updateResult).forceUpdate(inForeground, continuation);
               if (updateResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               updateResult = (BikeStateImpl)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return updateResult;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getAssistModes$activeAmsDeferred$1(this.this$0, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, List<String>>> p2) {
         return ((BduAssistModeReader.getAssistModes$activeAmsDeferred$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2) {
         return this.invoke(((kotlinx.coroutines.CoroutineScope)p1), ((kotlin.coroutines.Continuation)p2));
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
      implements Function2<Object, Object, Object> {
      int label;
      final BduAssistModeReader this$0;
      final boolean $inForeground;

      getAssistModes$assistModesLower$1(BduAssistModeReader $receiver, boolean $inForeground, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object updateResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeStateImpl assistModesLowerState = BduAssistModeReader.access$getAvailableAssistModesLower$p(this.this$0);
               boolean forceUpdateInForeground = this.$inForeground;
               Continuation continuation = this;
               this.label = 1;
               updateResult = assistModesLowerState.forceUpdate(forceUpdateInForeground, continuation);
               if (updateResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               updateResult = $result;
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               return (Either)$result;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either $this$andThenKt$iv = (Either)updateResult;
         BduAssistModeReader reader = this.this$0;
         boolean inForeground = this.$inForeground;
         if ($this$andThenKt$iv.isLeft()) {
            Either leftResult = $this$andThenKt$iv.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(leftResult, "{\n    this.coerceLeft()\n  }");
            return leftResult;
         } else {
            List it = (List)$this$andThenKt$iv.getRight();
            this.label = 2;
            updateResult = BduAssistModeReader.access$getDetails(reader, it, inForeground, this);
            return updateResult == coroutineSuspended ? coroutineSuspended : (Either)updateResult;
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getAssistModes$assistModesLower$1(this.this$0, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(
         @NotNull CoroutineScope p1,
         @Nullable Continuation<? super Either<ErrorResult, List<Triple<ApplicationIdentifier, AssistModeInformation, Integer>>>> p2
      ) {
         return ((BduAssistModeReader.getAssistModes$assistModesLower$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2) {
         return this.invoke(((kotlinx.coroutines.CoroutineScope)p1), ((kotlin.coroutines.Continuation)p2));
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
      implements Function2<Object, Object, Object> {
      int label;
      final BduAssistModeReader this$0;
      final boolean $inForeground;

      getAssistModes$assistModesUpper$1(BduAssistModeReader $receiver, boolean $inForeground, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object updateResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeStateImpl assistModesUpperState = BduAssistModeReader.access$getAvailableAssistModesUpper$p(this.this$0);
               boolean forceUpdateInForeground = this.$inForeground;
               Continuation continuation = this;
               this.label = 1;
               updateResult = assistModesUpperState.forceUpdate(forceUpdateInForeground, continuation);
               if (updateResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               updateResult = $result;
               break;
            case 2:
               ResultKt.throwOnFailure($result);
               return (Either)$result;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either $this$andThenKt$iv = (Either)updateResult;
         BduAssistModeReader reader = this.this$0;
         boolean inForeground = this.$inForeground;
         if ($this$andThenKt$iv.isLeft()) {
            Either leftResult = $this$andThenKt$iv.coerceLeft();
            Intrinsics.checkNotNullExpressionValue(leftResult, "{\n    this.coerceLeft()\n  }");
            return leftResult;
         } else {
            List it = (List)$this$andThenKt$iv.getRight();
            this.label = 2;
            updateResult = BduAssistModeReader.access$getDetails(reader, it, inForeground, this);
            return updateResult == coroutineSuspended ? coroutineSuspended : (Either)updateResult;
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getAssistModes$assistModesUpper$1(this.this$0, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(
         @NotNull CoroutineScope p1,
         @Nullable Continuation<? super Either<ErrorResult, List<Triple<ApplicationIdentifier, AssistModeInformation, Integer>>>> p2
      ) {
         return ((BduAssistModeReader.getAssistModes$assistModesUpper$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2) {
         return this.invoke(((kotlinx.coroutines.CoroutineScope)p1), ((kotlin.coroutines.Continuation)p2));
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

      getDetails$1(BduAssistModeReader this$0, Continuation $completion) {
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

      getDetails$2$info$1(BduAssistModeReader $receiver, ApplicationIdentifier $applicationIdentifier, boolean $inForeground, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$applicationIdentifier = $applicationIdentifier;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object assistModeInfoResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               assistModeInfoResult = this.this$0;
               ConfigId configId = this.$applicationIdentifier.getConfigId();
               Intrinsics.checkNotNullExpressionValue(configId, "applicationIdentifier.configId");
               boolean inForeground = this.$inForeground;
               Continuation continuation = this;
               this.label = 1;
               assistModeInfoResult = BduAssistModeReader.access$getAssistModeInformation((BduAssistModeReader)assistModeInfoResult, configId, inForeground, continuation);
               if (assistModeInfoResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               assistModeInfoResult = (BduAssistModeReader)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return assistModeInfoResult;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getDetails$2$info$1(this.this$0, this.$applicationIdentifier, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, AssistModeInformation>> p2) {
         return ((BduAssistModeReader.getDetails$2$info$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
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

      getDetails$2$strength$1(BduAssistModeReader $receiver, ApplicationIdentifier $applicationIdentifier, boolean $inForeground, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$applicationIdentifier = $applicationIdentifier;
         this.$inForeground = $inForeground;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object assistModeStrengthResult;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               assistModeStrengthResult = this.this$0;
               ConfigId configId = this.$applicationIdentifier.getConfigId();
               Intrinsics.checkNotNullExpressionValue(configId, "applicationIdentifier.configId");
               boolean inForeground = this.$inForeground;
               Continuation continuation = this;
               this.label = 1;
               assistModeStrengthResult = BduAssistModeReader.access$getAssistModeStrength((BduAssistModeReader)assistModeStrengthResult, configId, inForeground, continuation);
               if (assistModeStrengthResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               assistModeStrengthResult = (BduAssistModeReader)$result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return assistModeStrengthResult;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BduAssistModeReader.getDetails$2$strength$1(this.this$0, this.$applicationIdentifier, this.$inForeground, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, Integer>> p2) {
         return ((BduAssistModeReader.getDetails$2$strength$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
