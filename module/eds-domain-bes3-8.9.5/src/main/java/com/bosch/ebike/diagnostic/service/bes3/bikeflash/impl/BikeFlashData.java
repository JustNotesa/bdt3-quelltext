package com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl;

import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashFlags;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashData;",
         "",
         "manifest",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "resources",
         "",
         "backupConfiguration",
         "",
         "flags",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
         "originalArgs",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs;",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/Resource;Ljava/util/Set;[BLcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs;)V",
         "getBackupConfiguration",
         "()[B",
         "getFlags",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashFlags;",
         "getManifest",
         "()Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "getOriginalArgs",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs;",
         "getResources",
         "()Ljava/util/Set;",
         "eds-domain-bes3"
   }
)
public final class BikeFlashData {
   @NotNull
   private final Resource manifest;
   @NotNull
   private final Set<Resource> resources;
   @Nullable
   private final byte[] backupConfiguration;
   @NotNull
   private final BikeFlashFlags flags;
   @NotNull
   private final BikeFlashUploadArgs originalArgs;

   public BikeFlashData(
      @NotNull Resource manifest,
      @NotNull Set<? extends Resource> resources,
      @Nullable byte[] backupConfiguration,
      @NotNull BikeFlashFlags flags,
      @NotNull BikeFlashUploadArgs originalArgs
   ) {
      super();
      Intrinsics.checkNotNullParameter(manifest, "manifest");
      Intrinsics.checkNotNullParameter(resources, "resources");
      Intrinsics.checkNotNullParameter(flags, "flags");
      Intrinsics.checkNotNullParameter(originalArgs, "originalArgs");
      this.manifest = manifest;
      this.resources = (Set)resources;
      this.backupConfiguration = backupConfiguration;
      this.flags = flags;
      this.originalArgs = originalArgs;
   }

   @NotNull
   public final Resource getManifest() {
      return this.manifest;
   }

   @NotNull
   public final Set<Resource> getResources() {
      return this.resources;
   }

   @Nullable
   public final byte[] getBackupConfiguration() {
      return this.backupConfiguration;
   }

   @NotNull
   public final BikeFlashFlags getFlags() {
      return this.flags;
   }

   @NotNull
   public final BikeFlashUploadArgs getOriginalArgs() {
      return this.originalArgs;
   }
}
