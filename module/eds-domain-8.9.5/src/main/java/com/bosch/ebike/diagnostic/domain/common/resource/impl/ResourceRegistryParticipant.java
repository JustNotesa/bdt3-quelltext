package com.bosch.ebike.diagnostic.domain.common.resource.impl;

import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistryService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UShort;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0014R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/impl/ResourceRegistryParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "delegate",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;",
         "(Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;)V",
         "getDelegate",
         "()Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;",
         "doInit",
         "",
         "eds-domain"
   }
)
public final class ResourceRegistryParticipant extends LegacyParticipant {
   @NotNull
   private final ResourceRegistryService delegate;

   @Inject
   private ResourceRegistryParticipant(ResourceRegistryService delegate) {
      super(ResourceRegistry.INSTANCE, CollectionsKt.emptyList());
      this.delegate = delegate;
   }

   @NotNull
   public final ResourceRegistryService getDelegate() {
      return this.delegate;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.delegate, () -> ResourceRegistryParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(ResourceRegistryParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.registerMethod(ResourceRegistry.Methods.GetResourceById.INSTANCE, new ResourceRegistryParticipant.doInit$1$1(this$0));
      this$0.registerMethod(ResourceRegistry.Methods.RegisterResource.INSTANCE, new ResourceRegistryParticipant.doInit$1$2(this$0));
      this$0.registerMethod(ResourceRegistry.Methods.CreateResourceForLbtpPushToDataPoint.INSTANCE, new ResourceRegistryParticipant.doInit$1$3(this$0));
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
            "resourceId",
            "",
            "invoke"
      }
   )
   static final class doInit$1$1 extends Lambda<Either<ErrorResult, Resource>> implements Function1<String, Either<ErrorResult, Resource>> {
      final ResourceRegistryParticipant this$0;

      doInit$1$1(ResourceRegistryParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Resource> invoke(@NotNull String resourceId) {
         Intrinsics.checkNotNullParameter(resourceId, "resourceId");
         return this.this$0.getDelegate().getResourceById(resourceId);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "resource",
            "invoke"
      }
   )
   static final class doInit$1$2 extends Lambda<Either<ErrorResult, Resource>> implements Function1<Resource, Either<ErrorResult, Resource>> {
      final ResourceRegistryParticipant this$0;

      doInit$1$2(ResourceRegistryParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Resource> invoke(@NotNull Resource resource) {
         Intrinsics.checkNotNullParameter(resource, "resource");
         return this.this$0.getDelegate().registerResource(resource);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lkotlin/UShort;",
            "",
            "invoke"
      }
   )
   static final class doInit$1$3
      extends Lambda<Either<ErrorResult, Resource>>
      implements Function1<Pair<? extends UShort, ? extends String>, Either<ErrorResult, Resource>> {
      final ResourceRegistryParticipant this$0;

      doInit$1$3(ResourceRegistryParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Resource> invoke(@NotNull Pair<? extends UShort, ? extends String> addressAndId) {
         Intrinsics.checkNotNullParameter(addressAndId, "<name for destructuring parameter 0>");
         short address = KotlinBruecke.UShort_unbox$impl((UShort)addressAndId.component1());
         String id = (String)addressAndId.component2();
         return this.this$0.getDelegate().createResourceForLbtpPushToDataPoint$vckuEUM(address, id);
      }
   }
}
