package com.bosch.ebike.diagnostic.feature.diagnostic.detail.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\tJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
         "",
         "addingAssistModesLocked",
         "",
         "startupAssistModeConfiguration",
         "Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/StartAssistModePosition;",
         "startupAssistModeConfigurable",
         "(Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/StartAssistModePosition;Ljava/lang/Boolean;)V",
         "getAddingAssistModesLocked",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getStartupAssistModeConfigurable",
         "getStartupAssistModeConfiguration",
         "()Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/StartAssistModePosition;",
         "component1",
         "component2",
         "component3",
         "copy",
         "(Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/StartAssistModePosition;Ljava/lang/Boolean;)Lcom/bosch/ebike/diagnostic/feature/diagnostic/detail/data/AssistModeConfiguration;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-feature"
   }
)
public final class AssistModeConfiguration {
   @Nullable
   private final Boolean addingAssistModesLocked;
   @Nullable
   private final StartAssistModePosition startupAssistModeConfiguration;
   @Nullable
   private final Boolean startupAssistModeConfigurable;

   public AssistModeConfiguration(
      @Nullable Boolean addingAssistModesLocked,
      @Nullable StartAssistModePosition startupAssistModeConfiguration,
      @Nullable Boolean startupAssistModeConfigurable
   ) {
      this.addingAssistModesLocked = addingAssistModesLocked;
      this.startupAssistModeConfiguration = startupAssistModeConfiguration;
      this.startupAssistModeConfigurable = startupAssistModeConfigurable;
   }

   @Nullable
   public final Boolean getAddingAssistModesLocked() {
      return this.addingAssistModesLocked;
   }

   @Nullable
   public final StartAssistModePosition getStartupAssistModeConfiguration() {
      return this.startupAssistModeConfiguration;
   }

   @Nullable
   public final Boolean getStartupAssistModeConfigurable() {
      return this.startupAssistModeConfigurable;
   }

   @Nullable
   public final Boolean component1() {
      return this.addingAssistModesLocked;
   }

   @Nullable
   public final StartAssistModePosition component2() {
      return this.startupAssistModeConfiguration;
   }

   @Nullable
   public final Boolean component3() {
      return this.startupAssistModeConfigurable;
   }

   @NotNull
   public final AssistModeConfiguration copy(
      @Nullable Boolean addingAssistModesLocked,
      @Nullable StartAssistModePosition startupAssistModeConfiguration,
      @Nullable Boolean startupAssistModeConfigurable
   ) {
      return new AssistModeConfiguration(addingAssistModesLocked, startupAssistModeConfiguration, startupAssistModeConfigurable);
   }

   public static AssistModeConfiguration copy$default(
      AssistModeConfiguration this$0, Boolean addingAssistModesLocked, StartAssistModePosition startupAssistModeConfiguration, Boolean startupAssistModeConfigurable, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         addingAssistModesLocked = this$0.addingAssistModesLocked;
      }

      if ((mask & 2) != 0) {
         startupAssistModeConfiguration = this$0.startupAssistModeConfiguration;
      }

      if ((mask & 4) != 0) {
         startupAssistModeConfigurable = this$0.startupAssistModeConfigurable;
      }

      return this$0.copy(addingAssistModesLocked, startupAssistModeConfiguration, startupAssistModeConfigurable);
   }

   @NotNull
   @Override
   public String toString() {
      return "AssistModeConfiguration(addingAssistModesLocked="
         + this.addingAssistModesLocked
         + ", startupAssistModeConfiguration="
         + this.startupAssistModeConfiguration
         + ", startupAssistModeConfigurable="
         + this.startupAssistModeConfigurable
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.addingAssistModesLocked == null ? 0 : this.addingAssistModesLocked.hashCode();
      result = result * 31 + (this.startupAssistModeConfiguration == null ? 0 : this.startupAssistModeConfiguration.hashCode());
      return result * 31 + (this.startupAssistModeConfigurable == null ? 0 : this.startupAssistModeConfigurable.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof AssistModeConfiguration otherAssistModeConfiguration)) {
         return false;
      } else if (!Intrinsics.areEqual(this.addingAssistModesLocked, otherAssistModeConfiguration.addingAssistModesLocked)) {
         return false;
      } else {
         return this.startupAssistModeConfiguration != otherAssistModeConfiguration.startupAssistModeConfiguration
            ? false
            : Intrinsics.areEqual(this.startupAssistModeConfigurable, otherAssistModeConfiguration.startupAssistModeConfigurable);
      }
   }
}
