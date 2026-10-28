package com.bosch.ebike.diagnostic.base.domain.service.persistence;

import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.domain.persistence.Proxy;
import com.bosch.ebike.diagnostic.domain.persistence.ProxyState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/service/persistence/ProxyLegacyParticipant;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "proxyService",
         "Lcom/bosch/ebike/diagnostic/base/domain/service/persistence/ProxyService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/service/persistence/ProxyService;)V",
         "doInit",
         "",
         "eds-domain"
   }
)
public final class ProxyLegacyParticipant extends LegacyParticipant {
   @NotNull
   private final ProxyService proxyService;

   @Inject
   public ProxyLegacyParticipant(@NotNull ProxyService proxyService) {
      super(Proxy.INSTANCE, CollectionsKt.listOf(Proxy.DataPoints.State.INSTANCE));
      Intrinsics.checkNotNullParameter(proxyService, "proxyService");
      this.proxyService = proxyService;
   }

   @Override
   protected void doInit() {
      this.afterInitialization(this.proxyService, () -> ProxyLegacyParticipant.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(ProxyLegacyParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.update(Proxy.DataPoints.State.INSTANCE, this$0.proxyService.getProxySettings());
      this$0.registerMethodWrapped(Proxy.Methods.SetState.INSTANCE, new ProxyLegacyParticipant.doInit$1$1(this$0));
   }

   public static final ProxyService access$getProxyService$p(ProxyLegacyParticipant $this) {
      return $this.proxyService;
   }

   public static final void access$update(ProxyLegacyParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/domain/persistence/ProxyState;", "invoke"}
   )
   static final class doInit$1$1 extends Lambda implements Function1 {
      final ProxyLegacyParticipant this$0;

      doInit$1$1(ProxyLegacyParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@NotNull ProxyState it) {
         Intrinsics.checkNotNullParameter(it, "it");
         ProxyLegacyParticipant.access$getProxyService$p(this.this$0).setState(it);
         ProxyLegacyParticipant.access$update(
            this.this$0, Proxy.DataPoints.State.INSTANCE, ProxyLegacyParticipant.access$getProxyService$p(this.this$0).getProxySettings()
         );
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert)
      public Object invoke(Object p1) {
         this.invoke((ProxyState)p1);
         return Unit.INSTANCE;
      }
   }
}
