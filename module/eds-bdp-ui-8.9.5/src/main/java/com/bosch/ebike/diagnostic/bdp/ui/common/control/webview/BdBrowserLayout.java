package com.bosch.ebike.diagnostic.bdp.ui.common.control.webview;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.DoubleUnaryOperator;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.geometry.Dimension2D;

public class BdBrowserLayout {
   public static final double BUFFER_PX = 2.0;
   private final BdBrowser browser;
   private final List<Runnable> onInfoUpdateActions = new ArrayList<>();
   final ObjectProperty<Dimension2D> maxCompressedFittingDocDimensionJsProperty = new SimpleObjectProperty<>();
   final ObjectProperty<Dimension2D> widestFittingDocDimensionJsProperty = new SimpleObjectProperty<>();
   final ObjectProperty<Dimension2D> uncompressedFittingDocDimensionJsProperty = new SimpleObjectProperty<>();
   final List<Dimension2D> fittingDocDimensionJsHistory = new ArrayList<>();

   public BdBrowserLayout(BdBrowser browser) {
      this.browser = browser;
      ListenerHandle.createReadableFor(this.maxCompressedFittingDocDimensionJsProperty, this::onInfoUpdate).subscribe();
      ListenerHandle.createReadableFor(this.uncompressedFittingDocDimensionJsProperty, this::onInfoUpdate).subscribe();
      ListenerHandle.createReadableFor(this.widestFittingDocDimensionJsProperty, this::onInfoUpdate).subscribe();
   }

   public void addOnUpdateAction(Runnable onInfoUpdatesAction) {
      this.onInfoUpdateActions.add(onInfoUpdatesAction);
   }

   protected void onInfoUpdate() {
      this.onInfoUpdateActions.forEach(Runnable::run);
   }

   public Either<ErrorMessage, Dimension2D> requestFittingDocDimensionJs() {
      return this.browser.requestDimensionJs("getFittingDocWidth();", "getFittingDocHeight();");
   }

   public Either<ErrorMessage, Dimension2D> getMaxCompressedWidthFittingDocDimensionJs() {
      return this.maxCompressedFittingDocDimensionJsProperty.get() != null
         ? Either.right(this.maxCompressedFittingDocDimensionJsProperty.get())
         : Either.left(new ErrorMessage("No max compressed width fitting doc dimension available"));
   }

   public Either<ErrorMessage, Dimension2D> updateMaxCompressedWidthFittingDocDimensionJs() {
      if (this.browser.requestFlagJs("(0 == getDocWidth()) || (getDocWidth() < getFittingDocWidth());").orElse(false)) {
         this.requestFittingDocDimensionJs()
            .observeRight(
               fitDim -> {
                  double width = this.maxCompressedFittingDocDimensionJsProperty.get() != null
                     ? this.maxCompressedFittingDocDimensionJsProperty.get().getWidth()
                     : fitDim.getWidth();
                  this.maxCompressedFittingDocDimensionJsProperty.set(new Dimension2D(width, fitDim.getHeight()));
               }
            );
      }

      return this.getMaxCompressedWidthFittingDocDimensionJs();
   }

   public Either<ErrorMessage, Dimension2D> getWidestFittingDocDimensionJs() {
      return this.widestFittingDocDimensionJsProperty.get() != null
         ? Either.right(this.widestFittingDocDimensionJsProperty.get())
         : Either.left(new ErrorMessage("No widest fitting doc dimension available"));
   }

   public Either<ErrorMessage, Dimension2D> updateWidestFittingDocDimensionJs() {
      this.requestFittingDocDimensionJs().observeRight(dim -> {
         if (this.widestFittingDocDimensionJsProperty.get() == null || this.widestFittingDocDimensionJsProperty.get().getWidth() <= dim.getWidth()) {
            this.widestFittingDocDimensionJsProperty.set(dim);
         }
      });
      return this.getWidestFittingDocDimensionJs();
   }

   public Either<ErrorMessage, Dimension2D> getUncompressedFittingDocDimensionJs() {
      return this.uncompressedFittingDocDimensionJsProperty.get() != null
         ? Either.right(this.uncompressedFittingDocDimensionJsProperty.get())
         : Either.left(new ErrorMessage("No uncompressed fitting doc dimension available"));
   }

   public Either<ErrorMessage, Dimension2D> updateUncompressedFittingDocDimensionJs() {
      if (this.browser.requestFlagJs("(0 < getDocWidth()) && (0 < getFittingDocWidth()) && (getDocWidth() > getFittingDocWidth());").orElse(false)) {
         this.requestFittingDocDimensionJs()
            .observeRight(
               fitDim -> {
                  double width = this.uncompressedFittingDocDimensionJsProperty.get() != null
                     ? this.uncompressedFittingDocDimensionJsProperty.get().getWidth()
                     : fitDim.getWidth();
                  this.uncompressedFittingDocDimensionJsProperty.set(new Dimension2D(width, fitDim.getHeight()));
               }
            );
      }

      return this.getUncompressedFittingDocDimensionJs();
   }

   List<Dimension2D> updateFittingDocDimensionHistoryJs() {
      this.requestFittingDocDimensionJs().observeRight(dimensionJs -> {
         double widthJs = dimensionJs.getWidth();
         double heightJs = dimensionJs.getHeight();
         Dimension2D maxCompressedDimJs = this.maxCompressedFittingDocDimensionJsProperty.get();
         if (maxCompressedDimJs == null || !(maxCompressedDimJs.getWidth() >= widthJs)) {
            Dimension2D uncompressedDimJs = this.uncompressedFittingDocDimensionJsProperty.get();
            if (uncompressedDimJs != null && uncompressedDimJs.getWidth() <= widthJs) {
               this.widestFittingDocDimensionJsProperty.set(uncompressedDimJs);
            } else {
               Dimension2D widestDimJs = this.widestFittingDocDimensionJsProperty.get();
               if (widestDimJs == null || widestDimJs.getWidth() < widthJs) {
                  this.widestFittingDocDimensionJsProperty.set(dimensionJs);
               }

               boolean widthUpdateOnly = this.fittingDocDimensionJsHistory.removeIf(entry -> widthJs < entry.getWidth() && entry.getHeight() == heightJs);
               boolean isRedundant = this.fittingDocDimensionJsHistory.stream().anyMatch(entry -> widthJs >= entry.getWidth() && entry.getHeight() == heightJs);
               if (!isRedundant) {
                  this.fittingDocDimensionJsHistory.add(dimensionJs);
                  this.fittingDocDimensionJsHistory.sort(Comparator.comparing(Dimension2D::getWidth));
                  if (!widthUpdateOnly) {
                     this.onInfoUpdate();
                  }
               }
            }
         }
      });
      return this.fittingDocDimensionJsHistory;
   }

   protected Either<ErrorMessage, BdBrowserLayout.LayoutData> computeLayout(double forWidthJs, boolean autoZoom, double maxAutoZoom) {
      DoubleUnaryOperator computeAutoZoomFactor = sizeJs -> autoZoom ? Math.min(forWidthJs, sizeJs * maxAutoZoom) / sizeJs : 1.0;
      Either<ErrorMessage, Dimension2D> uncompressedResult = this.updateUncompressedFittingDocDimensionJs();
      if (uncompressedResult.isRight() && uncompressedResult.getRight().getWidth() <= forWidthJs) {
         double width = uncompressedResult.getRight().getWidth() + 2.0;
         double height = uncompressedResult.getRight().getHeight() + 2.0;
         double autoZoomFac = computeAutoZoomFactor.applyAsDouble(width);
         return Either.right(new BdBrowserLayout.LayoutData(new Dimension2D(width * autoZoomFac, height * autoZoomFac), autoZoomFac));
      }

      Either<ErrorMessage, Dimension2D> maxCompressedResult = this.updateMaxCompressedWidthFittingDocDimensionJs();
      if (maxCompressedResult.isRight() && forWidthJs <= maxCompressedResult.getRight().getWidth()) {
         double width = maxCompressedResult.getRight().getWidth() - 2.0;
         double height = maxCompressedResult.getRight().getHeight() + 2.0;
         double autoZoomFac = computeAutoZoomFactor.applyAsDouble(width);
         return Either.right(new BdBrowserLayout.LayoutData(new Dimension2D(width * autoZoomFac, height * autoZoomFac), autoZoomFac));
      }

      Either<ErrorMessage, Dimension2D> widestResult = this.updateWidestFittingDocDimensionJs();
      if (widestResult.isRight() && widestResult.getRight().getWidth() <= forWidthJs) {
         double height = widestResult.getRight().getHeight() + 2.0;
         return Either.right(new BdBrowserLayout.LayoutData(new Dimension2D(forWidthJs, height), 1.0));
      }

      ArrayList<Dimension2D> tmpFittingDimensionJsHistory = new ArrayList<>(this.updateFittingDocDimensionHistoryJs());
      if (!tmpFittingDimensionJsHistory.isEmpty()) {
         Dimension2D mostNarrowDimensionJs = tmpFittingDimensionJsHistory.get(0);
         if (forWidthJs <= mostNarrowDimensionJs.getWidth()) {
            double height = mostNarrowDimensionJs.getHeight() + 2.0;
            return Either.right(new BdBrowserLayout.LayoutData(new Dimension2D(forWidthJs, height), 1.0));
         }
      }

      this.getWidestFittingDocDimensionJs().observeRight(tmpFittingDimensionJsHistory::add);
      Dimension2D prevDimensionJs = null;

      for (Dimension2D dimensionJs : tmpFittingDimensionJsHistory) {
         if (forWidthJs == dimensionJs.getWidth()) {
            return Either.right(new BdBrowserLayout.LayoutData(dimensionJs, 1.0));
         }

         if (forWidthJs < dimensionJs.getWidth() && prevDimensionJs != null && prevDimensionJs.getWidth() <= forWidthJs) {
            double height = prevDimensionJs.getHeight() + 2.0;
            return Either.right(new BdBrowserLayout.LayoutData(new Dimension2D(forWidthJs, height), 1.0));
         }

         prevDimensionJs = dimensionJs;
      }

      return Either.left(new ErrorMessage("WebView layout cannot be predicted..."));
   }

   public Either<ErrorMessage, Double> computeMinWidth() {
      return this.updateMaxCompressedWidthFittingDocDimensionJs().mapRight(dim -> dim.getWidth() - 2.0);
   }

   public Either<ErrorMessage, Double> computePrefWidth() {
      return this.updateUncompressedFittingDocDimensionJs()
         .mapRight(dim -> dim.getWidth() + 2.0)
         .orElseTry(this.updateWidestFittingDocDimensionJs().mapRight(Dimension2D::getWidth));
   }

   public Either<ErrorMessage, Double> predictHeight(double forWidthJs, boolean autoZoom, double maxAutoZoom) {
      return this.computeLayout(forWidthJs, autoZoom, maxAutoZoom)
         .mapRight(BdBrowserLayout.LayoutData::dimension)
         .mapRight(Dimension2D::getHeight)
         .orElseTry(this.requestFittingDocDimensionJs().mapRight(dim -> dim.getHeight() + 2.0));
   }

   public void reset() {
      this.fittingDocDimensionJsHistory.clear();
      this.widestFittingDocDimensionJsProperty.set(null);
      this.maxCompressedFittingDocDimensionJsProperty.set(null);
      this.uncompressedFittingDocDimensionJsProperty.set(null);
   }

   public record LayoutData(Dimension2D dimension, double forZoomFactor) {
   }
}
