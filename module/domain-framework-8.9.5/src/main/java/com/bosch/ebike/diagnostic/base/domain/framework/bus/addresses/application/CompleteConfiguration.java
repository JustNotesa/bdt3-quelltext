package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\b\u0010\u001c\u001a\u00020\u001dH\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006 ",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
         "",
         "bikeProductionData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "productionContainer",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
         "bikeId",
         "Ljava/util/UUID;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;Ljava/util/UUID;)V",
         "getBikeId",
         "()Ljava/util/UUID;",
         "getBikeProductionData",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "configuration",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "getConfiguration",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "getProductionContainer",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
         "component1",
         "component2",
         "component3",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "Builder",
         "Companion",
         "domain-framework"
   }
)
public final class CompleteConfiguration {
   @NotNull
   public static final CompleteConfiguration.Companion Companion = new CompleteConfiguration.Companion(null);
   @NotNull
   private final BikeProductionData bikeProductionData;
   @Nullable
   private final ProductionContainerData productionContainer;
   @Nullable
   private final UUID bikeId;

   public CompleteConfiguration(@NotNull BikeProductionData bikeProductionData, @Nullable ProductionContainerData productionContainer, @Nullable UUID bikeId) {
      super();
      Intrinsics.checkNotNullParameter(bikeProductionData, "bikeProductionData");
      this.bikeProductionData = bikeProductionData;
      this.productionContainer = productionContainer;
      this.bikeId = bikeId;
   }

   @NotNull
   public final BikeProductionData getBikeProductionData() {
      return this.bikeProductionData;
   }

   @Nullable
   public final ProductionContainerData getProductionContainer() {
      return this.productionContainer;
   }

   @Nullable
   public final UUID getBikeId() {
      return this.bikeId;
   }

   @NotNull
   public final ConfigurationData getConfiguration() {
      ConfigurationData configurationData = this.bikeProductionData.getConfigurationData();
      Intrinsics.checkNotNullExpressionValue(configurationData, "bikeProductionData.configurationData");
      return configurationData;
   }

   @NotNull
   @Override
   public String toString() {
      return "CompleteConfiguration(bikeProduction=" + this.bikeProductionData + ", productionContainer=" + this.productionContainer + ")";
   }

   @NotNull
   public final BikeProductionData component1() {
      return this.bikeProductionData;
   }

   @Nullable
   public final ProductionContainerData component2() {
      return this.productionContainer;
   }

   @Nullable
   public final UUID component3() {
      return this.bikeId;
   }

   @NotNull
   public final CompleteConfiguration copy(
      @NotNull BikeProductionData bikeProductionData, @Nullable ProductionContainerData productionContainer, @Nullable UUID bikeId
   ) {
      Intrinsics.checkNotNullParameter(bikeProductionData, "bikeProductionData");
      return new CompleteConfiguration(bikeProductionData, productionContainer, bikeId);
   }

   public static CompleteConfiguration copy$default(
      CompleteConfiguration this$0, BikeProductionData bikeProductionData, ProductionContainerData productionContainer, UUID bikeId, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         bikeProductionData = this$0.bikeProductionData;
      }

      if ((mask & 2) != 0) {
         productionContainer = this$0.productionContainer;
      }

      if ((mask & 4) != 0) {
         bikeId = this$0.bikeId;
      }

      return this$0.copy(bikeProductionData, productionContainer, bikeId);
   }

   @Override
   public int hashCode() {
      int result = this.bikeProductionData.hashCode();
      result = result * 31 + (this.productionContainer == null ? 0 : this.productionContainer.hashCode());
      return result * 31 + (this.bikeId == null ? 0 : this.bikeId.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof CompleteConfiguration otherConfiguration)) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeProductionData, otherConfiguration.bikeProductionData)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.productionContainer, otherConfiguration.productionContainer) ? false : Intrinsics.areEqual(this.bikeId, otherConfiguration.bikeId);
      }
   }

   @JvmStatic
   @NotNull
   public static final CompleteConfiguration.Builder newBuilder() {
      return Companion.newBuilder();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration$Builder;",
            "",
            "()V",
            "bikeId",
            "Ljava/util/UUID;",
            "bikeProduction",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "productionContainer",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
            "build",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
            "configurationContainer",
            "domain-framework"
      }
   )
   public static final class Builder {
      private BikeProductionData bikeProduction;
      @Nullable
      private ProductionContainerData productionContainer;
      @Nullable
      private UUID bikeId;

      @NotNull
      public final CompleteConfiguration build() {
         CompleteConfiguration completeConfiguration;
         BikeProductionData bikeProductionValue = this.bikeProduction;
         if (this.bikeProduction == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bikeProduction");
            bikeProductionValue = null;
         }

         completeConfiguration = new CompleteConfiguration(bikeProductionValue, this.productionContainer, this.bikeId);
         return completeConfiguration;
      }

      @NotNull
      public final CompleteConfiguration.Builder configurationContainer(@NotNull BikeProductionData bikeProduction) {
         Intrinsics.checkNotNullParameter(bikeProduction, "bikeProduction");
         CompleteConfiguration.Builder builder = this;
         CompleteConfiguration.Builder $this$configurationContainer_u24lambda_u2d0 = builder;
         $this$configurationContainer_u24lambda_u2d0.bikeProduction = bikeProduction;
         return builder;
      }

      @NotNull
      public final CompleteConfiguration.Builder productionContainer(@NotNull ProductionContainerData productionContainer) {
         Intrinsics.checkNotNullParameter(productionContainer, "productionContainer");
         CompleteConfiguration.Builder builder = this;
         CompleteConfiguration.Builder $this$productionContainer_u24lambda_u2d1 = builder;
         $this$productionContainer_u24lambda_u2d1.productionContainer = productionContainer;
         return builder;
      }

      @NotNull
      public final CompleteConfiguration.Builder bikeId(@Nullable UUID bikeId) {
         CompleteConfiguration.Builder builder = this;
         CompleteConfiguration.Builder $this$bikeId_u24lambda_u2d2 = builder;
         $this$bikeId_u24lambda_u2d2.bikeId = bikeId;
         return builder;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration$Companion;",
            "",
            "()V",
            "newBuilder",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration$Builder;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final CompleteConfiguration.Builder newBuilder() {
         return new CompleteConfiguration.Builder();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
