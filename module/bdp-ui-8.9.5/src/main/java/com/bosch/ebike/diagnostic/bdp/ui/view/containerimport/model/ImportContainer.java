package com.bosch.ebike.diagnostic.bdp.ui.view.containerimport.model;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.io.File;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyBooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleObjectProperty;
import kotlin.Unit;

public class ImportContainer {
   private String brandName = "";
   private final String name;
   private final String brandId;
   private UUID releaseSet;
   private File localFilePath = null;
   private CompletableFuture<Either<ErrorResult, Unit>> runningDownload;
   private final DoubleProperty progressProperty = new SimpleDoubleProperty(0.0);
   private final ObjectProperty<ErrorResult> errorOccurred = new SimpleObjectProperty<>(null);
   private final BooleanProperty importFinishedProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty downloadFinishedProperty = new SimpleBooleanProperty(false);
   private boolean cancelled = false;

   public ImportContainer(File localFilePath) {
      this(localFilePath.getName(), null);
      this.localFilePath = localFilePath;
   }

   public ImportContainer(String name, String brandId, String brandName, UUID releaseSetId) {
      this(name, brandId);
      this.releaseSet = releaseSetId;
      this.brandName = brandName;
   }

   public ImportContainer(String name, String brandId) {
      this.name = name;
      this.brandId = brandId;
      this.importFinishedProperty.bind(this.progressProperty.greaterThanOrEqualTo(1).or(this.errorOccurred.isNotNull()));
   }

   public String getName() {
      return this.name;
   }

   public String getBrandId() {
      return this.brandId;
   }

   public String getBrandName() {
      return this.brandName;
   }

   public UUID getReleaseSet() {
      return this.releaseSet;
   }

   public File getLocalFilePath() {
      return this.localFilePath;
   }

   public void setLocalFilePath(File localFilePath) {
      this.localFilePath = localFilePath;
   }

   public boolean isLocalImport() {
      return this.localFilePath != null;
   }

   public boolean isRemoteImport() {
      return this.localFilePath == null;
   }

   public DoubleProperty progressProperty() {
      return this.progressProperty;
   }

   public BooleanProperty downloadFinishedProperty() {
      return this.downloadFinishedProperty;
   }

   public ReadOnlyBooleanProperty importFinishedProperty() {
      return this.importFinishedProperty;
   }

   public ErrorResult getErrorOccurred() {
      return this.errorOccurred.get();
   }

   public ObjectProperty<ErrorResult> errorOccurredProperty() {
      return this.errorOccurred;
   }

   public void setErrorOccurred(ErrorResult errorOccurred) {
      this.errorOccurred.set(errorOccurred);
   }

   public void resetState() {
      this.progressProperty.set(0.0);
      this.errorOccurred.set(null);
      this.downloadFinishedProperty.set(false);
   }

   @Override
   public String toString() {
      return "ImportContainer{name='"
         + this.name
         + "', brand='"
         + this.brandId
         + "', releaseSet='"
         + this.releaseSet
         + "', localFilePath='"
         + this.localFilePath
         + "', progress='"
         + this.progressProperty.getValue()
         + "', errorOccurred='"
         + this.errorOccurred.getValue()
         + "', importFinished='"
         + this.importFinishedProperty.getValue()
         + "}";
   }

   public void setRunningDownload(CompletableFuture<Either<ErrorResult, Unit>> runningDownload) {
      this.runningDownload = runningDownload;
   }

   public void cancelDownload() {
      if (this.runningDownload != null) {
         this.runningDownload.cancel(true);
         this.cancelled = true;
      }
   }

   public boolean isCancelled() {
      return this.cancelled;
   }
}
