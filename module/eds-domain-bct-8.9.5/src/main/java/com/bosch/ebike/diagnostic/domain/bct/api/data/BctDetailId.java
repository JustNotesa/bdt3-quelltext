package com.bosch.ebike.diagnostic.domain.bct.api.data;

import com.bosch.ebike.diagnostic.feature.common.detail.HardwareDetailId;
import com.bosch.ebike.diagnostic.feature.common.detail.NamedDetailId;
import com.bosch.ebike.diagnostic.feature.common.detail.NamedDetailId.DefaultImpls;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\u0004\u0005\u0006\u0007B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b\u00a8\u0006\f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId;",
         "T",
         "Lcom/bosch/ebike/diagnostic/feature/common/detail/NamedDetailId;",
         "()V",
         "NominalCapacity",
         "NumberOfFullChargeCycles",
         "Soc",
         "WrappedHardwareDetailId",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId$NominalCapacity;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId$NumberOfFullChargeCycles;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId$Soc;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId$WrappedHardwareDetailId;",
         "eds-domain-bct"
   }
)
public abstract sealed class BctDetailId<T>
   implements NamedDetailId
   permits BctDetailId.NominalCapacity,
   BctDetailId.NumberOfFullChargeCycles,
   BctDetailId.Soc,
   BctDetailId.WrappedHardwareDetailId {
   private BctDetailId() {
   }

   @NotNull
   @Override
   public String getName() {
      return DefaultImpls.getName(this);
   }

   public BctDetailId(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId$NominalCapacity;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId;",
            "",
            "()V",
            "eds-domain-bct"
      }
   )
   public static final class NominalCapacity extends BctDetailId<Integer> {
      @NotNull
      public static final BctDetailId.NominalCapacity INSTANCE = new BctDetailId.NominalCapacity();

      private NominalCapacity() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId$NumberOfFullChargeCycles;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId;",
            "",
            "()V",
            "eds-domain-bct"
      }
   )
   public static final class NumberOfFullChargeCycles extends BctDetailId<Double> {
      @NotNull
      public static final BctDetailId.NumberOfFullChargeCycles INSTANCE = new BctDetailId.NumberOfFullChargeCycles();

      private NumberOfFullChargeCycles() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003\u00a8\u0006\u0004",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId$Soc;",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId;",
            "",
            "()V",
            "eds-domain-bct"
      }
   )
   public static final class Soc extends BctDetailId<Integer> {
      @NotNull
      public static final BctDetailId.Soc INSTANCE = new BctDetailId.Soc();

      private Soc() {
         super(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u00c6\u0003J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u000fH\u00d6\u0001R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId$WrappedHardwareDetailId;",
            "T",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDetailId;",
            "hardwareDetailId",
            "Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "(Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;)V",
            "getHardwareDetailId",
            "()Lcom/bosch/ebike/diagnostic/feature/common/detail/HardwareDetailId;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "getName",
            "",
            "hashCode",
            "",
            "toString",
            "eds-domain-bct"
      }
   )
   public static final class WrappedHardwareDetailId<T> extends BctDetailId<T> {
      @NotNull
      private final HardwareDetailId<T> hardwareDetailId;

      public WrappedHardwareDetailId(@NotNull HardwareDetailId<T> hardwareDetailId) {
         super(null);
         Intrinsics.checkNotNullParameter(hardwareDetailId, "hardwareDetailId");
         this.hardwareDetailId = hardwareDetailId;
      }

      @NotNull
      public final HardwareDetailId<T> getHardwareDetailId() {
         return this.hardwareDetailId;
      }

      @NotNull
      @Override
      public String getName() {
         return this.hardwareDetailId.getName();
      }

      @NotNull
      public final HardwareDetailId<T> component1() {
         return this.hardwareDetailId;
      }

      @NotNull
      public final BctDetailId.WrappedHardwareDetailId<T> copy(@NotNull HardwareDetailId<T> hardwareDetailId) {
         Intrinsics.checkNotNullParameter(hardwareDetailId, "hardwareDetailId");
         return new BctDetailId.WrappedHardwareDetailId<>(hardwareDetailId);
      }

      public static BctDetailId.WrappedHardwareDetailId copy$default(BctDetailId.WrappedHardwareDetailId this$0, HardwareDetailId hardwareDetailId, int mask, Object marker) {
         if ((mask & 1) != 0) {
            hardwareDetailId = this$0.hardwareDetailId;
         }

         return this$0.copy(hardwareDetailId);
      }

      @NotNull
      @Override
      public String toString() {
         return "WrappedHardwareDetailId(hardwareDetailId=" + this.hardwareDetailId + ")";
      }

      @Override
      public int hashCode() {
         return this.hardwareDetailId.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof BctDetailId.WrappedHardwareDetailId otherWrappedHardwareDetailId) ? false : Intrinsics.areEqual(this.hardwareDetailId, otherWrappedHardwareDetailId.hardwareDetailId);
         }
      }
   }
}
