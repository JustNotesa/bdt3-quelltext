/*
 *  Copyright 2023 Robert Bosch GmbH. All rights reserved.
 *
 *  This source code is copyright protected and proprietary
 *  to Robert Bosch GmbH. Only those rights that have been
 *  explicitly granted to you by Robert Bosch GmbH in written
 *  form may be exercised. All other rights remain with
 *  Robert Bosch GmbH.
 */
package com.bosch.ebike.diagnostic.bdp.ui.common.popup.pdf

import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PdfPrinter
import com.bosch.ebike.diagnostic.common.common.ErrorResult
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown
import com.bosch.ebike.diagnostic.common.common.either.Either
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils
import com.bosch.ebike.diagnostic.common.common.either.handleKt
import org.slf4j.LoggerFactory
import java.util.concurrent.CompletableFuture
import java.util.function.Supplier

class PdfPrinterErrorHandlerCommon {

  fun showProgressPopupAndHandleError(
    future: CompletableFuture<Either<ErrorResult, Unit>>,
    progressPopupSupplier: Supplier<BdPopupControl<Void>>,
    errorPopupSupplier: java.util.function.Function<ErrorResult, BdPopupControl<Void>>,
  ) {
    val popup = progressPopupSupplier.get()
    popup.show()

    future.handle { r: Either<ErrorResult, Unit>, e: Throwable? -> // just to be safe, wrap any exceptions not caught
      if (e != null) {
        popup.close(null)
        return@handle Either.left<ExceptionThrown, Any>(ExceptionThrown(e))
      }
      r
    }.whenComplete { result: Either<out ErrorResult, out Any>, _: Throwable? ->
      result.handleKt({ e: ErrorResult -> // then optionally show errors by handling left: cancel is ignored...
        popup.close(null)
        if (e === PdfPrinter.CANCELLED) {
          LOGGER.info("User cancelled printing")
        } else { // otherwise we show a message, depending on the error...
          EitherUtils.log(LOGGER, e, "Error saving or printing")
          errorPopupSupplier.apply(e).show()
        }
      }, { popup.close(null) })
    }
  }

  companion object {
    private val LOGGER = LoggerFactory.getLogger(PdfPrinterErrorHandlerCommon::class.java)
  }
}