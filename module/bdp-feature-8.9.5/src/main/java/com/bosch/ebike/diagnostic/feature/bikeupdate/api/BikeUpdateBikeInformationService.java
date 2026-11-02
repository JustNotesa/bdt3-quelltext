package com.bosch.ebike.diagnostic.feature.bikeupdate.api;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.data.softwareupdate.BikeUpdateComponentInfo;
import com.bosch.ebike.diagnostic.feature.bikeupdate.IbdUpdateComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateBikeInformationServiceBes2;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateBikeInformationServiceBes3;
import com.bosch.ebike.diagnostic.feature.releaseset.IbdUpdateComponentId;
import com.bosch.ebike.diagnostic.service.GenerationService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0014J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012J\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/api/BikeUpdateBikeInformationService;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "generation",
         "Lcom/bosch/ebike/diagnostic/service/GenerationService;",
         "bikeUpdateBikeInformationServiceBes2",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes2;",
         "bikeUpdateBikeInformationServiceBes3",
         "Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes3;",
         "(Lcom/bosch/ebike/diagnostic/service/GenerationService;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes2;Lcom/bosch/ebike/diagnostic/feature/bikeupdate/impl/BikeUpdateBikeInformationServiceBes3;)V",
         "doInit",
         "",
         "getComponentInfo",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/BikeUpdateComponentInfo;",
         "component",
         "Lcom/bosch/ebike/diagnostic/feature/releaseset/IbdUpdateComponentId;",
         "getComponentInfoNow",
         "getComponentsInApplication",
         "",
         "getCoreComponents",
         "getFallbackType",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE;",
         "getUpdatableComponents",
         "bdp-feature"
   }
)
public final class BikeUpdateBikeInformationService extends AbstractService {
   // REKONSTRUIERT aus Bytecode (Kotlin-WhenMappings, von Vineflower ausgelassen)
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] generationMapping = new int[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.values().length];
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES2.ordinal()] = 1;
         generationMapping[com.bosch.ebike.diagnostic.common.common.data.BikeGeneration.BES3.ordinal()] = 2;
         $EnumSwitchMapping$0 = generationMapping;
      }
   }

   @NotNull
   private final GenerationService generation;
   @NotNull
   private final BikeUpdateBikeInformationServiceBes2 bikeUpdateBikeInformationServiceBes2;
   @NotNull
   private final BikeUpdateBikeInformationServiceBes3 bikeUpdateBikeInformationServiceBes3;

   @Inject
   private BikeUpdateBikeInformationService(
      GenerationService generation,
      BikeUpdateBikeInformationServiceBes2 bikeUpdateBikeInformationServiceBes2,
      BikeUpdateBikeInformationServiceBes3 bikeUpdateBikeInformationServiceBes3
   ) {
      super(CollectionsKt.listOf(new IService[]{generation, bikeUpdateBikeInformationServiceBes2, bikeUpdateBikeInformationServiceBes3}));
      this.generation = generation;
      this.bikeUpdateBikeInformationServiceBes2 = bikeUpdateBikeInformationServiceBes2;
      this.bikeUpdateBikeInformationServiceBes3 = bikeUpdateBikeInformationServiceBes3;
   }

   @Override
   protected void doInit() {
   }

   @NotNull
   public final Flow<BikeUpdateComponentInfo> getComponentInfo(@NotNull IbdUpdateComponentId component) {
      Intrinsics.checkNotNullParameter(component, "component");
      IbdUpdateComponentId componentId = component;
      Flow componentInfos;
      if (componentId instanceof IbdUpdateComponentIdBes2) {
         componentInfos = this.bikeUpdateBikeInformationServiceBes2.getComponentInfos((IbdUpdateComponentIdBes2)component);
      } else {
         if (!(componentId instanceof IbdUpdateComponentIdBes3)) {
            String unexpectedId = "unexpected ID: " + component;
            throw new NotImplementedError("An operation is not implemented: " + unexpectedId);
         }

         componentInfos = this.bikeUpdateBikeInformationServiceBes3.getComponentInfos((IbdUpdateComponentIdBes3)component);
      }

      return componentInfos;
   }

   @NotNull
   public final BikeUpdateComponentInfo getComponentInfoNow(@NotNull IbdUpdateComponentId component) {
      Intrinsics.checkNotNullParameter(component, "component");
      IbdUpdateComponentId componentId = component;
      BikeUpdateComponentInfo componentInfo;
      if (componentId instanceof IbdUpdateComponentIdBes2) {
         componentInfo = this.bikeUpdateBikeInformationServiceBes2.getComponentInfosNow((IbdUpdateComponentIdBes2)component);
      } else {
         if (!(componentId instanceof IbdUpdateComponentIdBes3)) {
            String unexpectedId = "unexpected ID: " + component;
            throw new NotImplementedError("An operation is not implemented: " + unexpectedId);
         }

         componentInfo = this.bikeUpdateBikeInformationServiceBes3.getComponentInfosNow((IbdUpdateComponentIdBes3)component);
      }

      return componentInfo;
   }

   @NotNull
   public final List<IbdUpdateComponentId> getUpdatableComponents() {
      return switch (BikeUpdateBikeInformationService.WhenMappings.$EnumSwitchMapping$0[this.generation.getGeneration().getValue().ordinal()]) {
         case 1 -> this.bikeUpdateBikeInformationServiceBes2.getUpdatableComponents();
         case 2 -> this.bikeUpdateBikeInformationServiceBes3.getUpdatableComponents();
         default -> CollectionsKt.emptyList();
      };
   }

   @NotNull
   public final List<IbdUpdateComponentId> getCoreComponents() {
      return switch (BikeUpdateBikeInformationService.WhenMappings.$EnumSwitchMapping$0[this.generation.getGeneration().getValue().ordinal()]) {
         case 1 -> this.bikeUpdateBikeInformationServiceBes2.getCoreComponents();
         case 2 -> this.bikeUpdateBikeInformationServiceBes3.getCoreComponents();
         default -> CollectionsKt.emptyList();
      };
   }

   @NotNull
   public final List<IbdUpdateComponentId> getComponentsInApplication() {
      return switch (BikeUpdateBikeInformationService.WhenMappings.$EnumSwitchMapping$0[this.generation.getGeneration().getValue().ordinal()]) {
         case 1 -> this.bikeUpdateBikeInformationServiceBes2.getComponentsInApplication();
         case 2 -> this.bikeUpdateBikeInformationServiceBes3.getComponentsInApplication();
         default -> CollectionsKt.emptyList();
      };
   }

   @NotNull
   public final TYPE getFallbackType(@NotNull IbdUpdateComponentId component) {
      Intrinsics.checkNotNullParameter(component, "component");
      IbdUpdateComponentId componentId = component;
      TYPE fallbackType;
      if (componentId instanceof IbdUpdateComponentIdBes2) {
         fallbackType = this.bikeUpdateBikeInformationServiceBes2.getFallbackType((IbdUpdateComponentIdBes2)component);
      } else {
         if (!(componentId instanceof IbdUpdateComponentIdBes3)) {
            String unexpectedId = "unexpected ID: " + component;
            throw new NotImplementedError("An operation is not implemented: " + unexpectedId);
         }

         fallbackType = this.bikeUpdateBikeInformationServiceBes3.getFallbackType((IbdUpdateComponentIdBes3)component);
      }

      return fallbackType;
   }
}
