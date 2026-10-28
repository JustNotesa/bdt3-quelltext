package com.bosch.ebike.diagnostic.bdp.ui.common.control.webview;

import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import javafx.geometry.Dimension2D;

public interface BdBrowser {
   Either<ErrorMessage, Object> executeScript(String var1);

   <T> Either<ErrorMessage, T> requestObjectJs(String var1, Class<T> var2);

   default Either<ErrorMessage, Double> requestRawSizeJs(String js) {
      return this.requestObjectJs(js, Number.class).mapRight(Number::doubleValue);
   }

   default Either<ErrorMessage, Double> requestSizeJs(String sizeRequestJs) {
      return this.requestRawSizeJs(sizeRequestJs)
         .andThen(sizeJs -> Double.isFinite(sizeJs) && 0.0 < sizeJs ? Either.right(sizeJs) : Either.left(new ErrorMessage("No valid size")));
   }

   default Either<ErrorMessage, Dimension2D> requestDimensionJs(String widthRequestJs, String heightRequestJs) {
      return this.requestSizeJs(widthRequestJs)
         .andThen(
            fittingWidthJs -> this.requestSizeJs(heightRequestJs).andThen(fittingHeightJs -> Either.right(new Dimension2D(fittingWidthJs, fittingHeightJs)))
         );
   }

   default Either<ErrorMessage, Boolean> requestFlagJs(String js) {
      return this.requestObjectJs(js, Boolean.class);
   }

   default void onResized() {
   }

   default void onLoaded() {
   }
}
