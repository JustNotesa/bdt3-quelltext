package com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress;
import java.util.List;
import kotlin.Metadata;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR4\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n@FX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c@BX\u0086\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010'X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+\u00a8\u0006,",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashParticipantData;",
         "",
         "()V",
         "bikeFlashData",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashData;",
         "getBikeFlashData",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashData;",
         "setBikeFlashData",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashData;)V",
         "configurationContainersBeingUploaded",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "getConfigurationContainersBeingUploaded",
         "()Ljava/util/List;",
         "setConfigurationContainersBeingUploaded",
         "(Ljava/util/List;)V",
         "lastError",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "getLastError",
         "()Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "setLastError",
         "(Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;)V",
         "manifest",
         "getManifest",
         "()Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "setManifest",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/Resource;)V",
         "<set-?>",
         "",
         "totalNumberOfConfigurationContainers",
         "getTotalNumberOfConfigurationContainers",
         "()I",
         "updateStatus",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "getUpdateStatus",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "setUpdateStatus",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;)V",
         "uploadListener",
         "Lkotlinx/coroutines/Job;",
         "getUploadListener",
         "()Lkotlinx/coroutines/Job;",
         "setUploadListener",
         "(Lkotlinx/coroutines/Job;)V",
         "eds-domain-bes3"
   }
)
public final class BikeFlashParticipantData {
   @Nullable
   private BikeFlashData bikeFlashData;
   @Nullable
   private List<Resource> configurationContainersBeingUploaded;
   private int totalNumberOfConfigurationContainers;
   @Nullable
   private Bes3BikeUpdateProgress updateStatus;
   @Nullable
   private ErrorResult lastError;
   @Nullable
   private Job uploadListener;
   @Nullable
   private Resource manifest;

   @Nullable
   public final BikeFlashData getBikeFlashData() {
      return this.bikeFlashData;
   }

   public final void setBikeFlashData(@Nullable BikeFlashData $set$$$) {
      this.bikeFlashData = $set$$$;
   }

   @Nullable
   public final List<Resource> getConfigurationContainersBeingUploaded() {
      return this.configurationContainersBeingUploaded;
   }

   public final void setConfigurationContainersBeingUploaded(@Nullable List<Resource> configurationContainersBeingUploaded) {
      this.configurationContainersBeingUploaded = configurationContainersBeingUploaded;
      if (configurationContainersBeingUploaded != null) {
         this.totalNumberOfConfigurationContainers = configurationContainersBeingUploaded.size();
      }
   }

   public final int getTotalNumberOfConfigurationContainers() {
      return this.totalNumberOfConfigurationContainers;
   }

   @Nullable
   public final Bes3BikeUpdateProgress getUpdateStatus() {
      return this.updateStatus;
   }

   public final void setUpdateStatus(@Nullable Bes3BikeUpdateProgress $set$$$) {
      this.updateStatus = $set$$$;
   }

   @Nullable
   public final ErrorResult getLastError() {
      return this.lastError;
   }

   public final void setLastError(@Nullable ErrorResult $set$$$) {
      this.lastError = $set$$$;
   }

   @Nullable
   public final Job getUploadListener() {
      return this.uploadListener;
   }

   public final void setUploadListener(@Nullable Job $set$$$) {
      this.uploadListener = $set$$$;
   }

   @Nullable
   public final Resource getManifest() {
      return this.manifest;
   }

   public final void setManifest(@Nullable Resource $set$$$) {
      this.manifest = $set$$$;
   }
}
