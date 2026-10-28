package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc;

import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.vdurmont.semver4j.Semver;
import java.nio.file.Path;

public class DownloadProgress extends SubscribableProgress {
   protected final DownloadArtifact artifact;
   protected final Semver version;
   protected Runnable cancelAction;

   public DownloadProgress(Path path, Semver version) {
      this(new SimpleDownloadArtifact(path), version);
   }

   public DownloadProgress(DownloadArtifact artifact, Semver version) {
      this.artifact = artifact;
      this.version = version;
   }

   @Override
   public void cancel() {
      super.cancel();
      Runnable c = this.cancelAction;
      if (c != null) {
         this.cancelAction.run();
      }
   }

   public Semver getVersion() {
      return this.version;
   }

   public Path getPath() {
      return this.artifact.getPath();
   }

   public DownloadArtifact getArtifact() {
      return this.artifact;
   }

   public void setCancelAction(Runnable cancelAction) {
      this.cancelAction = cancelAction;
   }
}
