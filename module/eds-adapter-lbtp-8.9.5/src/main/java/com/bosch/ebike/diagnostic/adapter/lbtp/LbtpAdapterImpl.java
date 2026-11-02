package com.bosch.ebike.diagnostic.adapter.lbtp;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.LbtpStateMachine;
import com.bosch.ebike.diagnostic.domain.common.resource.api.EResourcePullStatus;
import com.bosch.ebike.diagnostic.domain.common.resource.api.LbtpAdapter;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistryService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u00012\u00020\u0002:\u0001\u0012B\u0017\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0014J\u0014\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000bH\u0016J\"\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/lbtp/LbtpAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/LbtpAdapter;",
         "resourceRegistryService",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;",
         "lbtpStateMachine",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine;",
         "(Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpStateMachine;)V",
         "doInit",
         "",
         "resetStateMachine",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "resourceShouldBePulled",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/EResourcePullStatus;",
         "resource",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "Companion",
         "eds-adapter-lbtp"
   }
)
public final class LbtpAdapterImpl extends AbstractService implements LbtpAdapter {
   @NotNull
   public static final LbtpAdapterImpl.Companion Companion = new LbtpAdapterImpl.Companion(null);
   @NotNull
   private final ResourceRegistryService resourceRegistryService;
   @NotNull
   private final LbtpStateMachine lbtpStateMachine;

   @Inject
   private LbtpAdapterImpl(ResourceRegistryService resourceRegistryService, LbtpStateMachine lbtpStateMachine) {
      super(CollectionsKt.listOf(new IService[]{resourceRegistryService, lbtpStateMachine}));
      this.resourceRegistryService = resourceRegistryService;
      this.lbtpStateMachine = lbtpStateMachine;
   }

   @Override
   protected void doInit() {
      this.lbtpStateMachine.setGetResourceCallback(new LbtpAdapterImpl.doInit$1(this));
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> resetStateMachine() {
      LbtpStateMachine.resetStateMachine$default(this.lbtpStateMachine, false, 1, null);
      Either result = Either.right(Unit.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(result, "right(lbtpStateMachine.resetStateMachine())");
      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Flow<EResourcePullStatus>> resourceShouldBePulled(@NotNull Resource resource) {
      Intrinsics.checkNotNullParameter(resource, "resource");
      Flow $this$map$iv = this.lbtpStateMachine.onResourceShouldBePulled(resource);
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      Either result = Either.right(new LbtpAdapterImpl$resourceShouldBePulled$$inlined$map$1($this$unsafeTransform$iv$iv));
      Intrinsics.checkNotNullExpressionValue(result, "right(lbtpStateMachine.o\u2026ce).map { toDomain(it) })");
      return result;
   }

   public static final ResourceRegistryService access$getResourceRegistryService$p(LbtpAdapterImpl $this) {
      return $this.resourceRegistryService;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0000\u00a2\u0006\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/lbtp/LbtpAdapterImpl$Companion;",
            "",
            "()V",
            "toDomain",
            "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/EResourcePullStatus;",
            "implValue",
            "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/EResourcePullStatus;",
            "toDomain$eds_adapter_lbtp",
            "eds-adapter-lbtp"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final EResourcePullStatus toDomain$eds_adapter_lbtp(
         @NotNull com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus implValue
      ) {
         Intrinsics.checkNotNullParameter(implValue, "implValue");

         return switch (WhenMappings.$EnumSwitchMapping$0[implValue.ordinal()]) {
            case 1 -> EResourcePullStatus.Waiting;
            case 2 -> EResourcePullStatus.PullReceived;
            case 3 -> EResourcePullStatus.ResourceOpened;
            case 4 -> EResourcePullStatus.SendingResource;
            case 5 -> EResourcePullStatus.SendComplete;
            case 6 -> EResourcePullStatus.ResourceNotFound;
            case 7 -> EResourcePullStatus.ErrorInSend;
            case 8 -> EResourcePullStatus.OtherError;
            default -> throw new NoWhenBranchMatchedException();
         };
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] enumSwitchMapping = new int[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.values().length];
            enumSwitchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.Waiting.ordinal()] = 1;
            enumSwitchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.PullReceived.ordinal()] = 2;
            enumSwitchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.ResourceOpened.ordinal()] = 3;
            enumSwitchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.SendingResource.ordinal()] = 4;
            enumSwitchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.SendComplete.ordinal()] = 5;
            enumSwitchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.ResourceNotFound.ordinal()] = 6;
            enumSwitchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.ErrorInSend.ordinal()] = 7;
            enumSwitchMapping[com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl.EResourcePullStatus.OtherError.ordinal()] = 8;
            $EnumSwitchMapping$0 = enumSwitchMapping;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "it",
            "",
            "invoke"
      }
   )
   static final class doInit$1 extends Lambda<Either<ErrorResult, Resource>> implements Function1<String, Either<ErrorResult, Resource>> {
      final LbtpAdapterImpl this$0;

      doInit$1(LbtpAdapterImpl $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Resource> invoke(@NotNull String it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return LbtpAdapterImpl.access$getResourceRegistryService$p(this.this$0).getResourceById(it);
      }
   }
}
