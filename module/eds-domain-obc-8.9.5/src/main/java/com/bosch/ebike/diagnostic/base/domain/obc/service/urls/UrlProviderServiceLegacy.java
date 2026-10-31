package com.bosch.ebike.diagnostic.base.domain.obc.service.urls;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.UrlFileLookupMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.DataPoints.CustomUrlsAreBeingUsed;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrlObject;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrlsPki;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrlsVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.ExternalSystemUrlFromJson;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.net.URL;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderServiceLegacy;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "service",
         "Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/obc/service/urls/UrlProviderService;)V",
         "doInit",
         "",
         "eds-domain-obc"
   }
)
public final class UrlProviderServiceLegacy extends LegacyParticipant {
   @NotNull
   private final UrlProviderService service;

   @Inject
   public UrlProviderServiceLegacy(@NotNull UrlProviderService service) {
      super(Urls.INSTANCE, CollectionsKt.listOf(CustomUrlsAreBeingUsed.INSTANCE));
      Intrinsics.checkNotNullParameter(service, "service");
      this.service = service;
   }

   @Override
   protected void doInit() {
      this.update(CustomUrlsAreBeingUsed.INSTANCE, false);
      this.afterInitialization(this.service, () -> UrlProviderServiceLegacy.doInit$lambda$0(this));
   }

   private static final void doInit$lambda$0(UrlProviderServiceLegacy this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      FlowKt.launchIn(FlowKt.onEach(this$0.service.getCustomUrlsAreBeingUsed(), new UrlProviderServiceLegacy.doInit$1$1(this$0, null)), this$0.getScope());
      this$0.registerMethod(GetUrlObject.INSTANCE, new UrlProviderServiceLegacy.doInit$1$2(this$0));
      this$0.registerMethod(GetUrl.INSTANCE, new UrlProviderServiceLegacy.doInit$1$3(this$0.service));
      this$0.registerMethod(GetUrlsVersion.INSTANCE, new UrlProviderServiceLegacy.doInit$1$4(this$0));
      this$0.registerMethod(GetUrlsPki.INSTANCE, new UrlProviderServiceLegacy.doInit$1$5(this$0));
   }

   public static final void access$update(UrlProviderServiceLegacy $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   public static final UrlProviderService access$getService$p(UrlProviderServiceLegacy $this) {
      return $this.service;
   }

   @DebugMetadata(
      f = "UrlProviderServiceLegacy.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.obc.service.urls.UrlProviderServiceLegacy$doInit$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$1$1 extends SuspendLambda implements Function2<Object, Object, Object> {
      int label;
      boolean Z$0;
      final UrlProviderServiceLegacy this$0;

      doInit$1$1(UrlProviderServiceLegacy $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean it = this.Z$0;
               UrlProviderServiceLegacy.access$update(this.this$0, CustomUrlsAreBeingUsed.INSTANCE, Boxing.boxBoolean(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         UrlProviderServiceLegacy.doInit$1$1 var3 = new UrlProviderServiceLegacy.doInit$1$1(this.this$0, $completion);
         var3.Z$0 = (Boolean)value;
         return (Continuation)var3;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((UrlProviderServiceLegacy.doInit$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // Brückenmethode wie im Kotlin-Bytecode (FunctionN roh implementiert).
      // Achtung: das Boolean muss explizit entboxt werden, sonst wählt javac in Phase 1
      // (nur Widening Reference Conversion) wieder diese Brücke selbst -> Rekursion.
      public Object invoke(Object p1, Object p2) {
         return this.invoke(((Boolean)p1).booleanValue(), (Continuation)p2);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/obc/ExternalSystemUrlFromJson;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/ExternalSystemUrl;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/UrlFileLookupMode;",
            "invoke"
      }
   )
   static final class doInit$1$2
      extends Lambda<Either<ErrorResult, ExternalSystemUrlFromJson>>
      implements Function1<Pair<? extends ExternalSystemUrl, ? extends UrlFileLookupMode>, Either<ErrorResult, ExternalSystemUrlFromJson>> {
      final UrlProviderServiceLegacy this$0;

      doInit$1$2(UrlProviderServiceLegacy $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, ExternalSystemUrlFromJson> invoke(@NotNull Pair<? extends ExternalSystemUrl, ? extends UrlFileLookupMode> var1) {
         Intrinsics.checkNotNullParameter(var1, "<name for destructuring parameter 0>");
         ExternalSystemUrl system = (ExternalSystemUrl)var1.component1();
         UrlFileLookupMode lookupMode = (UrlFileLookupMode)var1.component2();
         return UrlProviderServiceLegacy.access$getService$p(this.this$0).getUrlObject(system, lookupMode);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/vdurmont/semver4j/Semver;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$4 extends Lambda<Either<ErrorResult, Semver>> implements Function1<Unit, Either<ErrorResult, Semver>> {
      final UrlProviderServiceLegacy this$0;

      doInit$1$4(UrlProviderServiceLegacy $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Semver> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return UrlProviderServiceLegacy.access$getService$p(this.this$0).getUrlsVersion();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$1$5 extends Lambda<Either<ErrorResult, String>> implements Function1<Unit, Either<ErrorResult, String>> {
      final UrlProviderServiceLegacy this$0;

      doInit$1$5(UrlProviderServiceLegacy $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, String> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return UrlProviderServiceLegacy.access$getService$p(this.this$0).getUrlsPki();
      }
   }

   // REKONSTRUIERT aus Bytecode: UrlProviderServiceLegacy$doInit$1$3 (gebundene Funktionsreferenz
   // service::getUrl) - von Vineflower ausgelassen.
   static final class doInit$1$3 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      doInit$1$3(Object receiver) {
         super(1, receiver, UrlProviderService.class, "getUrl", "getUrl(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/urls/ExternalSystemUrl;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;", 0);
      }

      public final Either<ErrorResult, URL> invoke(ExternalSystemUrl p0) {
         Intrinsics.checkNotNullParameter(p0, "p0");
         return ((UrlProviderService)this.receiver).getUrl(p0);
      }

      // Brueckenmethode wie im Kotlin-Bytecode
      public Object invoke(Object p0) {
         return this.invoke((ExternalSystemUrl)p0);
      }
   }
}
