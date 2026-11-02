package com.bosch.ebike.diagnostic.service.bes3.bikeflash.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import java.util.Arrays;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002R\u0018\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r\u00a8\u0006\u000e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs;",
         "",
         "()V",
         "expectedComponents",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "getExpectedComponents",
         "()Ljava/util/Set;",
         "Configuration",
         "ConfigurationContainers",
         "Direct",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$Configuration;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$ConfigurationContainers;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$Direct;",
         "eds-domain-bes3"
   }
)
public abstract sealed class BikeFlashUploadArgs
   permits BikeFlashUploadArgs.Configuration,
   BikeFlashUploadArgs.ConfigurationContainers,
   BikeFlashUploadArgs.Direct {
   private BikeFlashUploadArgs() {
   }

   @NotNull
   public abstract Set<Bes3Component> getExpectedComponents();

   public BikeFlashUploadArgs(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0018\u001a\u00020\nH\u00c6\u0003J=\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\"",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$Configuration;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs;",
            "filesInManifest",
            "",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "componentsToConfigure",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "configuration",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
            "flags",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
            "(Ljava/util/Set;Ljava/util/Set;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;)V",
            "getComponentsToConfigure",
            "()Ljava/util/Set;",
            "getConfiguration",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
            "expectedComponents",
            "getExpectedComponents",
            "getFilesInManifest",
            "getFlags",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-domain-bes3"
      }
   )
   public static final class Configuration extends BikeFlashUploadArgs {
      @NotNull
      private final Set<Resource> filesInManifest;
      @NotNull
      private final Set<Bes3Component> componentsToConfigure;
      @NotNull
      private final CompleteConfiguration configuration;
      @NotNull
      private final BikeFlashFlags flags;

      public Configuration(
         @NotNull Set<? extends Resource> filesInManifest,
         @NotNull Set<? extends Bes3Component> componentsToConfigure,
         @NotNull CompleteConfiguration configuration,
         @NotNull BikeFlashFlags flags
      ) {
         super(null);
         Intrinsics.checkNotNullParameter(filesInManifest, "filesInManifest");
         Intrinsics.checkNotNullParameter(componentsToConfigure, "componentsToConfigure");
         Intrinsics.checkNotNullParameter(configuration, "configuration");
         Intrinsics.checkNotNullParameter(flags, "flags");
         this.filesInManifest = (Set)filesInManifest;
         this.componentsToConfigure = (Set)componentsToConfigure;
         this.configuration = configuration;
         this.flags = flags;
      }

      @NotNull
      public final Set<Resource> getFilesInManifest() {
         return this.filesInManifest;
      }

      @NotNull
      public final Set<Bes3Component> getComponentsToConfigure() {
         return this.componentsToConfigure;
      }

      @NotNull
      public final CompleteConfiguration getConfiguration() {
         return this.configuration;
      }

      @NotNull
      public final BikeFlashFlags getFlags() {
         return this.flags;
      }

      @NotNull
      @Override
      public Set<Bes3Component> getExpectedComponents() {
         return this.componentsToConfigure;
      }

      @NotNull
      public final Set<Resource> component1() {
         return this.filesInManifest;
      }

      @NotNull
      public final Set<Bes3Component> component2() {
         return this.componentsToConfigure;
      }

      @NotNull
      public final CompleteConfiguration component3() {
         return this.configuration;
      }

      @NotNull
      public final BikeFlashFlags component4() {
         return this.flags;
      }

      @NotNull
      public final BikeFlashUploadArgs.Configuration copy(
         @NotNull Set<? extends Resource> filesInManifest,
         @NotNull Set<? extends Bes3Component> componentsToConfigure,
         @NotNull CompleteConfiguration configuration,
         @NotNull BikeFlashFlags flags
      ) {
         Intrinsics.checkNotNullParameter(filesInManifest, "filesInManifest");
         Intrinsics.checkNotNullParameter(componentsToConfigure, "componentsToConfigure");
         Intrinsics.checkNotNullParameter(configuration, "configuration");
         Intrinsics.checkNotNullParameter(flags, "flags");
         return new BikeFlashUploadArgs.Configuration(filesInManifest, componentsToConfigure, configuration, flags);
      }

      public static BikeFlashUploadArgs.Configuration copy$default(
         BikeFlashUploadArgs.Configuration this$0, Set filesInManifest, Set componentsToConfigure, CompleteConfiguration configuration, BikeFlashFlags flags, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            filesInManifest = this$0.filesInManifest;
         }

         if ((mask & 2) != 0) {
            componentsToConfigure = this$0.componentsToConfigure;
         }

         if ((mask & 4) != 0) {
            configuration = this$0.configuration;
         }

         if ((mask & 8) != 0) {
            flags = this$0.flags;
         }

         return this$0.copy(filesInManifest, componentsToConfigure, configuration, flags);
      }

      @NotNull
      @Override
      public String toString() {
         return "Configuration(filesInManifest="
            + this.filesInManifest
            + ", componentsToConfigure="
            + this.componentsToConfigure
            + ", configuration="
            + this.configuration
            + ", flags="
            + this.flags
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.filesInManifest.hashCode();
         result = result * 31 + this.componentsToConfigure.hashCode();
         result = result * 31 + this.configuration.hashCode();
         return result * 31 + this.flags.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BikeFlashUploadArgs.Configuration otherConfiguration)) {
            return false;
         } else if (!Intrinsics.areEqual(this.filesInManifest, otherConfiguration.filesInManifest)) {
            return false;
         } else if (!Intrinsics.areEqual(this.componentsToConfigure, otherConfiguration.componentsToConfigure)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.configuration, otherConfiguration.configuration) ? false : Intrinsics.areEqual(this.flags, otherConfiguration.flags);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tB3\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\fB3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u000eH\u00c6\u0003J?\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006$",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$ConfigurationContainers;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs;",
            "expectedComponents",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "configurationContainers",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "shutdownWaitTimeMs",
            "",
            "(Ljava/util/Set;Ljava/util/Set;J)V",
            "completeConfig",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
            "(Ljava/util/Set;Ljava/util/Set;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;J)V",
            "flags",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
            "(Ljava/util/Set;Ljava/util/Set;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;)V",
            "getCompleteConfig",
            "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
            "getConfigurationContainers",
            "()Ljava/util/Set;",
            "getExpectedComponents",
            "getFlags",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
            "component1",
            "component2",
            "component3",
            "component4",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-domain-bes3"
      }
   )
   public static final class ConfigurationContainers extends BikeFlashUploadArgs {
      @NotNull
      private final Set<Bes3Component> expectedComponents;
      @NotNull
      private final Set<Resource> configurationContainers;
      @Nullable
      private final CompleteConfiguration completeConfig;
      @NotNull
      private final BikeFlashFlags flags;

      public ConfigurationContainers(
         @NotNull Set<? extends Bes3Component> expectedComponents,
         @NotNull Set<? extends Resource> configurationContainers,
         @Nullable CompleteConfiguration completeConfig,
         @NotNull BikeFlashFlags flags
      ) {
         super(null);
         Intrinsics.checkNotNullParameter(expectedComponents, "expectedComponents");
         Intrinsics.checkNotNullParameter(configurationContainers, "configurationContainers");
         Intrinsics.checkNotNullParameter(flags, "flags");
         this.expectedComponents = (Set)expectedComponents;
         this.configurationContainers = (Set)configurationContainers;
         this.completeConfig = completeConfig;
         this.flags = flags;
      }

      @NotNull
      @Override
      public Set<Bes3Component> getExpectedComponents() {
         return this.expectedComponents;
      }

      @NotNull
      public final Set<Resource> getConfigurationContainers() {
         return this.configurationContainers;
      }

      @Nullable
      public final CompleteConfiguration getCompleteConfig() {
         return this.completeConfig;
      }

      @NotNull
      public final BikeFlashFlags getFlags() {
         return this.flags;
      }

      public ConfigurationContainers(
         @NotNull Set<? extends Bes3Component> expectedComponents, @NotNull Set<? extends Resource> configurationContainers, long shutdownWaitTimeMs
      ) {
         this(expectedComponents, configurationContainers, null, new BikeFlashFlags(shutdownWaitTimeMs));
         Intrinsics.checkNotNullParameter(expectedComponents, "expectedComponents");
         Intrinsics.checkNotNullParameter(configurationContainers, "configurationContainers");
      }

      public ConfigurationContainers(
         @NotNull Set<? extends Bes3Component> expectedComponents,
         @NotNull Set<? extends Resource> configurationContainers,
         @NotNull CompleteConfiguration completeConfig,
         long shutdownWaitTimeMs
      ) {
         this(expectedComponents, configurationContainers, completeConfig, new BikeFlashFlags(shutdownWaitTimeMs));
         Intrinsics.checkNotNullParameter(expectedComponents, "expectedComponents");
         Intrinsics.checkNotNullParameter(configurationContainers, "configurationContainers");
         Intrinsics.checkNotNullParameter(completeConfig, "completeConfig");
      }

      @NotNull
      public final Set<Bes3Component> component1() {
         return this.getExpectedComponents();
      }

      @NotNull
      public final Set<Resource> component2() {
         return this.configurationContainers;
      }

      @Nullable
      public final CompleteConfiguration component3() {
         return this.completeConfig;
      }

      @NotNull
      public final BikeFlashFlags component4() {
         return this.flags;
      }

      @NotNull
      public final BikeFlashUploadArgs.ConfigurationContainers copy(
         @NotNull Set<? extends Bes3Component> expectedComponents,
         @NotNull Set<? extends Resource> configurationContainers,
         @Nullable CompleteConfiguration completeConfig,
         @NotNull BikeFlashFlags flags
      ) {
         Intrinsics.checkNotNullParameter(expectedComponents, "expectedComponents");
         Intrinsics.checkNotNullParameter(configurationContainers, "configurationContainers");
         Intrinsics.checkNotNullParameter(flags, "flags");
         return new BikeFlashUploadArgs.ConfigurationContainers(expectedComponents, configurationContainers, completeConfig, flags);
      }

      public static BikeFlashUploadArgs.ConfigurationContainers copy$default(
         BikeFlashUploadArgs.ConfigurationContainers this$0, Set expectedComponents, Set configurationContainers, CompleteConfiguration completeConfig, BikeFlashFlags flags, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            expectedComponents = this$0.getExpectedComponents();
         }

         if ((mask & 2) != 0) {
            configurationContainers = this$0.configurationContainers;
         }

         if ((mask & 4) != 0) {
            completeConfig = this$0.completeConfig;
         }

         if ((mask & 8) != 0) {
            flags = this$0.flags;
         }

         return this$0.copy(expectedComponents, configurationContainers, completeConfig, flags);
      }

      @NotNull
      @Override
      public String toString() {
         return "ConfigurationContainers(expectedComponents="
            + this.getExpectedComponents()
            + ", configurationContainers="
            + this.configurationContainers
            + ", completeConfig="
            + this.completeConfig
            + ", flags="
            + this.flags
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getExpectedComponents().hashCode();
         result = result * 31 + this.configurationContainers.hashCode();
         result = result * 31 + (this.completeConfig == null ? 0 : this.completeConfig.hashCode());
         return result * 31 + this.flags.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BikeFlashUploadArgs.ConfigurationContainers otherConfigurationContainers)) {
            return false;
         } else if (!Intrinsics.areEqual(this.getExpectedComponents(), otherConfigurationContainers.getExpectedComponents())) {
            return false;
         } else if (!Intrinsics.areEqual(this.configurationContainers, otherConfigurationContainers.configurationContainers)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.completeConfig, otherConfigurationContainers.completeConfig) ? false : Intrinsics.areEqual(this.flags, otherConfigurationContainers.flags);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BC\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fB9\b\u0016\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\rBA\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u000fH\u00c6\u0003JO\u0010\u001e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020&H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006'",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$Direct;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs;",
            "expectedComponents",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "filesInManifest",
            "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
            "configCcfs",
            "brcBackup",
            "",
            "shutdownWaitTimeMs",
            "",
            "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;[BJ)V",
            "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;J)V",
            "flags",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
            "(Ljava/util/Set;Ljava/util/Set;Ljava/util/Set;[BLcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;)V",
            "getBrcBackup",
            "()[B",
            "getConfigCcfs",
            "()Ljava/util/Set;",
            "getExpectedComponents",
            "getFilesInManifest",
            "getFlags",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-domain-bes3"
      }
   )
   public static final class Direct extends BikeFlashUploadArgs {
      @NotNull
      private final Set<Bes3Component> expectedComponents;
      @NotNull
      private final Set<Resource> filesInManifest;
      @NotNull
      private final Set<Resource> configCcfs;
      @Nullable
      private final byte[] brcBackup;
      @NotNull
      private final BikeFlashFlags flags;

      public Direct(
         @NotNull Set<? extends Bes3Component> expectedComponents,
         @NotNull Set<? extends Resource> filesInManifest,
         @NotNull Set<? extends Resource> configCcfs,
         @Nullable byte[] brcBackup,
         @NotNull BikeFlashFlags flags
      ) {
         super(null);
         Intrinsics.checkNotNullParameter(expectedComponents, "expectedComponents");
         Intrinsics.checkNotNullParameter(filesInManifest, "filesInManifest");
         Intrinsics.checkNotNullParameter(configCcfs, "configCcfs");
         Intrinsics.checkNotNullParameter(flags, "flags");
         this.expectedComponents = (Set)expectedComponents;
         this.filesInManifest = (Set)filesInManifest;
         this.configCcfs = (Set)configCcfs;
         this.brcBackup = brcBackup;
         this.flags = flags;
      }

      @NotNull
      @Override
      public Set<Bes3Component> getExpectedComponents() {
         return this.expectedComponents;
      }

      @NotNull
      public final Set<Resource> getFilesInManifest() {
         return this.filesInManifest;
      }

      @NotNull
      public final Set<Resource> getConfigCcfs() {
         return this.configCcfs;
      }

      @Nullable
      public final byte[] getBrcBackup() {
         return this.brcBackup;
      }

      @NotNull
      public final BikeFlashFlags getFlags() {
         return this.flags;
      }

      public Direct(
         @NotNull Set<? extends Bes3Component> expectedComponents,
         @NotNull Set<? extends Resource> filesInManifest,
         @NotNull Set<? extends Resource> configCcfs,
         @Nullable byte[] brcBackup,
         long shutdownWaitTimeMs
      ) {
         this(expectedComponents, filesInManifest, configCcfs, brcBackup, new BikeFlashFlags(shutdownWaitTimeMs));
         Intrinsics.checkNotNullParameter(expectedComponents, "expectedComponents");
         Intrinsics.checkNotNullParameter(filesInManifest, "filesInManifest");
         Intrinsics.checkNotNullParameter(configCcfs, "configCcfs");
      }

      public Direct(
         @NotNull Set<? extends Bes3Component> expectedComponents,
         @NotNull Set<? extends Resource> filesInManifest,
         @NotNull Set<? extends Resource> configCcfs,
         long shutdownWaitTimeMs
      ) {
         this(expectedComponents, filesInManifest, configCcfs, null, new BikeFlashFlags(shutdownWaitTimeMs));
         Intrinsics.checkNotNullParameter(expectedComponents, "expectedComponents");
         Intrinsics.checkNotNullParameter(filesInManifest, "filesInManifest");
         Intrinsics.checkNotNullParameter(configCcfs, "configCcfs");
      }

      @NotNull
      public final Set<Bes3Component> component1() {
         return this.getExpectedComponents();
      }

      @NotNull
      public final Set<Resource> component2() {
         return this.filesInManifest;
      }

      @NotNull
      public final Set<Resource> component3() {
         return this.configCcfs;
      }

      @Nullable
      public final byte[] component4() {
         return this.brcBackup;
      }

      @NotNull
      public final BikeFlashFlags component5() {
         return this.flags;
      }

      @NotNull
      public final BikeFlashUploadArgs.Direct copy(
         @NotNull Set<? extends Bes3Component> expectedComponents,
         @NotNull Set<? extends Resource> filesInManifest,
         @NotNull Set<? extends Resource> configCcfs,
         @Nullable byte[] brcBackup,
         @NotNull BikeFlashFlags flags
      ) {
         Intrinsics.checkNotNullParameter(expectedComponents, "expectedComponents");
         Intrinsics.checkNotNullParameter(filesInManifest, "filesInManifest");
         Intrinsics.checkNotNullParameter(configCcfs, "configCcfs");
         Intrinsics.checkNotNullParameter(flags, "flags");
         return new BikeFlashUploadArgs.Direct(expectedComponents, filesInManifest, configCcfs, brcBackup, flags);
      }

      public static BikeFlashUploadArgs.Direct copy$default(
         BikeFlashUploadArgs.Direct this$0, Set expectedComponents, Set filesInManifest, Set configCcfs, byte[] brcBackup, BikeFlashFlags flags, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            expectedComponents = this$0.getExpectedComponents();
         }

         if ((mask & 2) != 0) {
            filesInManifest = this$0.filesInManifest;
         }

         if ((mask & 4) != 0) {
            configCcfs = this$0.configCcfs;
         }

         if ((mask & 8) != 0) {
            brcBackup = this$0.brcBackup;
         }

         if ((mask & 16) != 0) {
            flags = this$0.flags;
         }

         return this$0.copy(expectedComponents, filesInManifest, configCcfs, brcBackup, flags);
      }

      @NotNull
      @Override
      public String toString() {
         return "Direct(expectedComponents="
            + this.getExpectedComponents()
            + ", filesInManifest="
            + this.filesInManifest
            + ", configCcfs="
            + this.configCcfs
            + ", brcBackup="
            + Arrays.toString(this.brcBackup)
            + ", flags="
            + this.flags
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getExpectedComponents().hashCode();
         result = result * 31 + this.filesInManifest.hashCode();
         result = result * 31 + this.configCcfs.hashCode();
         result = result * 31 + (this.brcBackup == null ? 0 : Arrays.hashCode(this.brcBackup));
         return result * 31 + this.flags.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof BikeFlashUploadArgs.Direct otherDirect)) {
            return false;
         } else if (!Intrinsics.areEqual(this.getExpectedComponents(), otherDirect.getExpectedComponents())) {
            return false;
         } else if (!Intrinsics.areEqual(this.filesInManifest, otherDirect.filesInManifest)) {
            return false;
         } else if (!Intrinsics.areEqual(this.configCcfs, otherDirect.configCcfs)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.brcBackup, otherDirect.brcBackup) ? false : Intrinsics.areEqual(this.flags, otherDirect.flags);
         }
      }
   }
}
