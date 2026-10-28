package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\u000b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;",
         "",
         "ready",
         "",
         "(Ljava/lang/String;IZ)V",
         "getReady",
         "()Z",
         "NOT_READY_NOT_ASSEMBLED",
         "READY_NOT_ASSEMBLED",
         "READY_ASSEMBLED",
         "Companion",
         "domain-framework"
   }
)
public enum EConnectModuleReadiness {
   NOT_READY_NOT_ASSEMBLED(false),
   READY_NOT_ASSEMBLED(true),
   READY_ASSEMBLED(true);

   @NotNull
   public static final EConnectModuleReadiness.Companion Companion = new EConnectModuleReadiness.Companion(null);
   private final boolean ready;
   private static final EConnectModuleReadiness[] $VALUES = $values();

   EConnectModuleReadiness(boolean ready) {
      this.ready = ready;
   }

   public final boolean getReady() {
      return this.ready;
   }

   private static final EConnectModuleReadiness[] $values() {
      return new EConnectModuleReadiness[]{NOT_READY_NOT_ASSEMBLED, READY_NOT_ASSEMBLED, READY_ASSEMBLED};
   }

   @JvmStatic
   @NotNull
   public static final EConnectModuleReadiness fromBooleans(boolean ready, boolean connected) {
      return Companion.fromBooleans(ready, connected);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness$Companion;",
            "",
            "()V",
            "fromBooleans",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/EConnectModuleReadiness;",
            "ready",
            "",
            "connected",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final EConnectModuleReadiness fromBooleans(boolean ready, boolean connected) {
         return ready && connected
            ? EConnectModuleReadiness.READY_ASSEMBLED
            : (ready && !connected ? EConnectModuleReadiness.READY_NOT_ASSEMBLED : EConnectModuleReadiness.NOT_READY_NOT_ASSEMBLED);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
