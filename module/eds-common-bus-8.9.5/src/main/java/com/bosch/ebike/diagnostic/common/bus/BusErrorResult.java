package com.bosch.ebike.diagnostic.common.bus;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0006",
   d2 = {"Lcom/bosch/ebike/diagnostic/common/bus/BusErrorResult;", "", "()V", "NoReceiver", "NotAllowed", "NotSupported", "eds-common-bus"}
)
public abstract class BusErrorResult {
   private BusErrorResult() {
   }

   public BusErrorResult(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/BusErrorResult$NoReceiver;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "target",
            "Lcom/bosch/ebike/diagnostic/common/bus/Addressable;",
            "(Lcom/bosch/ebike/diagnostic/common/bus/Addressable;)V",
            "getTarget",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Addressable;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-common-bus"
      }
   )
   public static final class NoReceiver extends ErrorResult {
      @Nullable
      private final Addressable target;

      public NoReceiver(@Nullable Addressable target) {
         this.target = target;
      }

      @Nullable
      public final Addressable getTarget() {
         return this.target;
      }

      @Nullable
      public final Addressable component1() {
         return this.target;
      }

      @NotNull
      public final BusErrorResult.NoReceiver copy(@Nullable Addressable target) {
         return new BusErrorResult.NoReceiver(target);
      }

      public static BusErrorResult.NoReceiver copy$default(BusErrorResult.NoReceiver this$0, Addressable target, int mask, Object marker) {
         if ((mask & 1) != 0) {
            target = this$0.target;
         }

         return this$0.copy(target);
      }

      @NotNull
      @Override
      public String toString() {
         return "NoReceiver(target=" + this.target + ")";
      }

      @Override
      public int hashCode() {
         return this.target == null ? 0 : this.target.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof BusErrorResult.NoReceiver otherNoReceiver) ? false : Intrinsics.areEqual(this.target, otherNoReceiver.target);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/BusErrorResult$NotAllowed;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "target",
            "Lcom/bosch/ebike/diagnostic/common/bus/Addressable;",
            "(Lcom/bosch/ebike/diagnostic/common/bus/Addressable;)V",
            "getTarget",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Addressable;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-common-bus"
      }
   )
   public static final class NotAllowed extends ErrorResult {
      @Nullable
      private final Addressable target;

      public NotAllowed(@Nullable Addressable target) {
         this.target = target;
      }

      @Nullable
      public final Addressable getTarget() {
         return this.target;
      }

      @Nullable
      public final Addressable component1() {
         return this.target;
      }

      @NotNull
      public final BusErrorResult.NotAllowed copy(@Nullable Addressable target) {
         return new BusErrorResult.NotAllowed(target);
      }

      public static BusErrorResult.NotAllowed copy$default(BusErrorResult.NotAllowed this$0, Addressable target, int mask, Object marker) {
         if ((mask & 1) != 0) {
            target = this$0.target;
         }

         return this$0.copy(target);
      }

      @NotNull
      @Override
      public String toString() {
         return "NotAllowed(target=" + this.target + ")";
      }

      @Override
      public int hashCode() {
         return this.target == null ? 0 : this.target.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof BusErrorResult.NotAllowed otherNotAllowed) ? false : Intrinsics.areEqual(this.target, otherNotAllowed.target);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/BusErrorResult$NotSupported;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "target",
            "Lcom/bosch/ebike/diagnostic/common/bus/Addressable;",
            "(Lcom/bosch/ebike/diagnostic/common/bus/Addressable;)V",
            "getTarget",
            "()Lcom/bosch/ebike/diagnostic/common/bus/Addressable;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-common-bus"
      }
   )
   public static final class NotSupported extends ErrorResult {
      @Nullable
      private final Addressable target;

      public NotSupported(@Nullable Addressable target) {
         this.target = target;
      }

      @Nullable
      public final Addressable getTarget() {
         return this.target;
      }

      @Nullable
      public final Addressable component1() {
         return this.target;
      }

      @NotNull
      public final BusErrorResult.NotSupported copy(@Nullable Addressable target) {
         return new BusErrorResult.NotSupported(target);
      }

      public static BusErrorResult.NotSupported copy$default(BusErrorResult.NotSupported this$0, Addressable target, int mask, Object marker) {
         if ((mask & 1) != 0) {
            target = this$0.target;
         }

         return this$0.copy(target);
      }

      @NotNull
      @Override
      public String toString() {
         return "NotSupported(target=" + this.target + ")";
      }

      @Override
      public int hashCode() {
         return this.target == null ? 0 : this.target.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof BusErrorResult.NotSupported otherNotSupported) ? false : Intrinsics.areEqual(this.target, otherNotSupported.target);
         }
      }
   }
}
