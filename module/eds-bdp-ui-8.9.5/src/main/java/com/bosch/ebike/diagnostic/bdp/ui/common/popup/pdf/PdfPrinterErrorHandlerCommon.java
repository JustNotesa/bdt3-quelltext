package com.bosch.ebike.diagnostic.bdp.ui.common.popup.pdf;

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PdfPrinter;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005\u00a2\u0006\u0002\u0010\u0002JN\u0010\u0003\u001a\u00020\u00042\u0018\u0010\u0005\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00070\u00062\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u000e\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/pdf/PdfPrinterErrorHandlerCommon;",
         "",
         "()V",
         "showProgressPopupAndHandleError",
         "",
         "future",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "progressPopupSupplier",
         "Ljava/util/function/Supplier;",
         "Lcom/bosch/ebike/diagnostic/bdp/ui/common/contract/popup/BdPopupControl;",
         "Ljava/lang/Void;",
         "errorPopupSupplier",
         "Ljava/util/function/Function;",
         "Companion",
         "eds-bdp-ui"
   }
)
public final class PdfPrinterErrorHandlerCommon {
   @NotNull
   public static final PdfPrinterErrorHandlerCommon.Companion Companion = new PdfPrinterErrorHandlerCommon.Companion(null);
   private static final Logger LOGGER = LoggerFactory.getLogger(PdfPrinterErrorHandlerCommon.class);

   public final void showProgressPopupAndHandleError(
      @NotNull CompletableFuture<Either<ErrorResult, Unit>> future,
      @NotNull Supplier<BdPopupControl<Void>> progressPopupSupplier,
      @NotNull Function<ErrorResult, BdPopupControl<Void>> errorPopupSupplier
   ) {
      Intrinsics.checkNotNullParameter(future, "future");
      Intrinsics.checkNotNullParameter(progressPopupSupplier, "progressPopupSupplier");
      Intrinsics.checkNotNullParameter(errorPopupSupplier, "errorPopupSupplier");
      Object var10000 = progressPopupSupplier.get();
      Intrinsics.checkNotNullExpressionValue(var10000, "progressPopupSupplier.get()");
      BdPopupControl popup = (BdPopupControl)var10000;
      popup.show();
      future.handle((r, e) -> showProgressPopupAndHandleError$lambda$0(popup, r, e))
         .whenComplete((result, t) -> showProgressPopupAndHandleError$lambda$3(popup, errorPopupSupplier, (Either)result, t));
   }

   private static final Either showProgressPopupAndHandleError$lambda$0(BdPopupControl $popup, Either r, Throwable e) {
      Intrinsics.checkNotNullParameter($popup, "$popup");
      Intrinsics.checkNotNullParameter(r, "r");
      if (e != null) {
         $popup.close(null);
         return Either.left(new ExceptionThrown(e));
      } else {
         return r;
      }
   }

   private static final void showProgressPopupAndHandleError$lambda$3(BdPopupControl $popup, Function $errorPopupSupplier, Either result, Throwable var3) {
      Intrinsics.checkNotNullParameter($popup, "$popup");
      Intrinsics.checkNotNullParameter($errorPopupSupplier, "$errorPopupSupplier");
      Intrinsics.checkNotNullParameter(result, "result");
      Either $this$handleKt$iv = result;
      int $i$f$handleKt = 0;
      if ($this$handleKt$iv.isLeft()) {
         ErrorResult e = (ErrorResult)$this$handleKt$iv.getLeft();
         int $i$a$$handleKt$PdfPrinterErrorHandlerCommon$showProgressPopupAndHandleError$2$1 = 0;
         $popup.close(null);
         if (e == PdfPrinter.CANCELLED) {
            LOGGER.info("User cancelled printing");
         } else {
            EitherUtils.log(LOGGER, e, "Error saving or printing");
            ((BdPopupControl)$errorPopupSupplier.apply(e)).show();
         }
      } else {
         Object it = $this$handleKt$iv.getRight();
         int $i$a$$handleKt$PdfPrinterErrorHandlerCommon$showProgressPopupAndHandleError$2$2 = 0;
         $popup.close(null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/ui/common/popup/pdf/PdfPrinterErrorHandlerCommon$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-bdp-ui"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
