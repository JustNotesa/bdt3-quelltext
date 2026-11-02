package com.bosch.ebike.diagnostic.domain.common.resource.api;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.common.resource.impl.ResourceRegistryServiceImpl;
import com.google.inject.ImplementedBy;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;

@ImplementedBy(ResourceRegistryServiceImpl.class)
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H&\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u000e\u001a\u00020\u0005H&J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00060\n2\u0006\u0010\u0013\u001a\u00020\u0006H&J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0006H&R$\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u0016",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "resources",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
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
         "getResourceById",
         "registerResource",
         "resource",
         "unregisterResource",
         "",
         "eds-domain"
   }
)
public interface ResourceRegistryService extends IService {
   @NotNull
   StateFlow<Map<String, Resource>> getResources();

   @NotNull
   Either<ErrorResult, Resource> getResourceById(@NotNull String id);

   @NotNull
   Either<ErrorResult, Resource> registerResource(@NotNull Resource resource);

   void unregisterResource(@NotNull Resource resource);

   @NotNull
   Either<ErrorResult, Resource> createResourceForLbtpPushToDataPoint$vckuEUM(short address, @NotNull String id);
}
