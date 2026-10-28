package com.bosch.ebike.diagnostic.common.bus;

import com.google.inject.Inject;
import java.net.URI;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\tH\u0014J4\u0010\u000f\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00122\u0016\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0016J,\u0010\u000f\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00122\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\u0016H\u0016J4\u0010\u0017\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00192\u0016\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0016J,\u0010\u0017\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00192\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\u0016H\u0016J2\u0010\u001a\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00192\u0014\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u0001H\u0010\u0012\u0004\u0012\u00020\t0\u0014H\u0016J,\u0010\u001a\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00100\u00192\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00100\u0016H\u0016J\u001c\u0010\u001b\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0012H\u0016J\u001c\u0010\u001c\u001a\u00020\t\"\u0004\b\u0000\u0010\u00102\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00100\u0019H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin;",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant;",
         "bus",
         "Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "(Lcom/bosch/ebike/diagnostic/common/bus/Bus;)V",
         "getBus",
         "()Lcom/bosch/ebike/diagnostic/common/bus/Bus;",
         "setBus",
         "afterInitialization",
         "",
         "service",
         "Lcom/bosch/ebike/diagnostic/common/bus/AddressBook;",
         "then",
         "Ljava/lang/Runnable;",
         "doInit",
         "subscribe",
         "PayloadType",
         "e",
         "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
         "f",
         "Lkotlin/Function1;",
         "",
         "Ljava/util/function/Consumer;",
         "subscribeToDataPoint",
         "dp",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "subscribeToDataPointAndRead",
         "unsubscribeAll",
         "unsubscribeAllFromDataPoint",
         "Companion",
         "eds-common-bus"
   }
)
public class ParticipantMixin extends AbstractParticipant {
   @NotNull
   public static final ParticipantMixin.Companion Companion = new ParticipantMixin.Companion(null);
   @NotNull
   private Bus bus;
   @NotNull
   private static final AtomicLong nextInstanceId = new AtomicLong(0L);

   @Inject
   public ParticipantMixin(@NotNull Bus bus) {
      super(new AdHocAddressBook($uri("/ParticipantMixin" + nextInstanceId.incrementAndGet() + "/")), CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(bus, "bus");
      this.bus = bus;
   }

   @NotNull
   @Override
   public Bus getBus() {
      return this.bus;
   }

   @Override
   public void setBus(@NotNull Bus $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.bus = $set$$$;
   }

   @Override
   protected void doInit() {
   }

   @Override
   public <PayloadType> void subscribe(@NotNull Event<PayloadType> e, @NotNull Function1<? super PayloadType, ? extends Object> f) {
      Intrinsics.checkNotNullParameter(e, "e");
      Intrinsics.checkNotNullParameter(f, "f");
      super.subscribe(e, f);
   }

   @Override
   public <PayloadType> void subscribe(@NotNull Event<PayloadType> e, @NotNull Consumer<PayloadType> f) {
      Intrinsics.checkNotNullParameter(e, "e");
      Intrinsics.checkNotNullParameter(f, "f");
      super.subscribe(e, f);
   }

   @Override
   public <PayloadType> void subscribeToDataPoint(@NotNull DataPoint<PayloadType> dp, @NotNull Function1<? super PayloadType, ? extends Object> f) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(f, "f");
      super.subscribeToDataPoint(dp, f);
   }

   @Override
   public <PayloadType> void subscribeToDataPoint(@NotNull DataPoint<PayloadType> dp, @NotNull Consumer<PayloadType> f) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(f, "f");
      super.subscribeToDataPoint(dp, f);
   }

   @Override
   public <PayloadType> void subscribeToDataPointAndRead(@NotNull DataPoint<PayloadType> dp, @NotNull Function1<? super PayloadType, Unit> f) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(f, "f");
      super.subscribeToDataPointAndRead(dp, f);
   }

   @Override
   public <PayloadType> void subscribeToDataPointAndRead(@NotNull DataPoint<PayloadType> dp, @NotNull Consumer<PayloadType> f) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(f, "f");
      super.subscribeToDataPointAndRead(dp, f);
   }

   @Override
   public <PayloadType> void unsubscribeAll(@NotNull Event<PayloadType> e) {
      Intrinsics.checkNotNullParameter(e, "e");
      super.unsubscribeAll(e);
   }

   @Override
   public void afterInitialization(@NotNull AddressBook service, @NotNull Runnable then) {
      Intrinsics.checkNotNullParameter(service, "service");
      Intrinsics.checkNotNullParameter(then, "then");
      super.afterInitialization(service, then);
   }

   @Override
   public <PayloadType> void unsubscribeAllFromDataPoint(@NotNull DataPoint<PayloadType> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      super.unsubscribeAllFromDataPoint(dp);
   }

   public static final AtomicLong access$getNextInstanceId$cp() {
      return nextInstanceId;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/bus/ParticipantMixin$Companion;",
            "",
            "()V",
            "nextInstanceId",
            "Ljava/util/concurrent/atomic/AtomicLong;",
            "getNextInstanceId",
            "()Ljava/util/concurrent/atomic/AtomicLong;",
            "eds-common-bus"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final AtomicLong getNextInstanceId() {
         return ParticipantMixin.access$getNextInstanceId$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   // Kotlin: new URI(..) ohne Ausnahmebehandlung; geprüfte Ausnahme unverändert weiterwerfen
   private static URI $uri(String s) {
      try {
         return new URI(s);
      } catch (java.net.URISyntaxException e) {
         throw ParticipantMixin.<RuntimeException>$sneakyThrow(e);
      }
   }

   @SuppressWarnings("unchecked")
   private static <T extends Throwable> RuntimeException $sneakyThrow(Throwable t) throws T {
      throw (T)t;
   }
}
