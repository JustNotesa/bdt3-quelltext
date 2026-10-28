package com.bosch.ebike.diagnostic.domain.common.resource.impl;

import com.bosch.ebike.diagnostic.common.bus.BusErrorResult.NotSupported;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistryService;
import com.google.inject.Singleton;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J1\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0007H\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u001c\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u001c\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\b0\u000e2\u0006\u0010\u0019\u001a\u00020\bH\u0016J\u0010\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\bH\u0016R \u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\n8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/impl/ResourceRegistryServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;",
         "()V",
         "_resources",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "resources",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getResources",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "createResourceForLbtpPushToDataPoint",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "address",
         "Lkotlin/UShort;",
         "id",
         "createResourceForLbtpPushToDataPoint-vckuEUM",
         "(SLjava/lang/String;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "doInit",
         "",
         "getResourceById",
         "registerResource",
         "resource",
         "unregisterResource",
         "eds-domain"
   }
)
public final class ResourceRegistryServiceImpl extends AbstractService implements ResourceRegistryService {
   @NotNull
   private final MutableStateFlow<Map<String, Resource>> _resources = AbstractService.Companion.state(MapsKt.emptyMap());

   public ResourceRegistryServiceImpl() {
      super(CollectionsKt.emptyList());
   }

   @NotNull
   @Override
   public StateFlow<Map<String, Resource>> getResources() {
      return FlowKt.asStateFlow(this._resources);
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   @Override
   public Either<ErrorResult, Resource> getResourceById(@NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either var6;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$ResourceRegistryServiceImpl$getResourceById$1 = 0;
         Resource var12 = this.getResources().getValue().get(id);
         if (var12 == null) {
            Either var14 = Either.left(ResourceRegistry.Errors.UnknownResource.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(var14, "left(ResourceRegistry.Errors.UnknownResource)");
            return var14;
         }

         Resource resultPath = var12;
         Either var13 = Either.right(resultPath);
         Intrinsics.checkNotNullExpressionValue(var13, "right(resultPath)");
         return var13;
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
         Either var11 = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(var11, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var6 = var11;
      } catch (Throwable e$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var6 = var10000;
      }

      return var6;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Resource> registerResource(@NotNull Resource resource) {
      Intrinsics.checkNotNullParameter(resource, "resource");
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var13;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$ResourceRegistryServiceImpl$registerResource$1 = 0;
         MutableStateFlow $this$update$iv = this._resources;
         int $i$f$update = 0;

         Object prevValue$iv;
         Object nextValue$iv;
         do {
            prevValue$iv = $this$update$iv.getValue();
            nextValue$iv = (Map)prevValue$iv;
            int $i$a$$update$ResourceRegistryServiceImpl$registerResource$1$1 = 0;
            nextValue$iv = MapsKt.plus((Map<? extends String, ? extends Resource>)nextValue$iv, TuplesKt.to(resource.getId(), resource));
         } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

         Either var19 = Either.right(resource);
         Intrinsics.checkNotNullExpressionValue(var19, "right(actual())");
         var13 = var19;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either var18 = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var18, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         var13 = var18;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         var13 = var10000;
      }

      return var13;
   }

   @Override
   public void unregisterResource(@NotNull Resource resource) {
      Intrinsics.checkNotNullParameter(resource, "resource");
      MutableStateFlow $this$update$iv = this._resources;
      int $i$f$update = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$update$iv.getValue();
         nextValue$iv = (Map)prevValue$iv;
         int $i$a$$update$ResourceRegistryServiceImpl$unregisterResource$1 = 0;
         nextValue$iv = MapsKt.minus((Map)nextValue$iv, resource.getId());
      } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
   }

   @NotNull
   @Override
   public Either<ErrorResult, Resource> createResourceForLbtpPushToDataPoint$vckuEUM(short address, @NotNull String id) {
      Intrinsics.checkNotNullParameter(id, "id");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either $i$a$$safe$ResourceRegistryServiceImpl$createResourceForLbtpPushToDataPoint$1;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         int $i$a$$safe$ResourceRegistryServiceImpl$createResourceForLbtpPushToDataPoint$1x = 0;
         Either var12 = Either.left(new NotSupported(ResourceRegistry.Methods.CreateResourceForLbtpPushToDataPoint.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(var12, "left(NotSupported(Resour\u2026eForLbtpPushToDataPoint))");
         return var12;
      } catch (InterruptedException e$iv) {
         Thread.currentThread().interrupt();
         String msg$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
         Either var11 = Either.left(new Interrupted(msg$iv));
         Intrinsics.checkNotNullExpressionValue(var11, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         $i$a$$safe$ResourceRegistryServiceImpl$createResourceForLbtpPushToDataPoint$1 = var11;
      } catch (Throwable e$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
         Either var10000 = Either.left(new ExceptionThrown(e$iv));
         Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         $i$a$$safe$ResourceRegistryServiceImpl$createResourceForLbtpPushToDataPoint$1 = var10000;
      }

      return $i$a$$safe$ResourceRegistryServiceImpl$createResourceForLbtpPushToDataPoint$1;
   }
}
