package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.vdurmont.semver4j.Semver;
import java.nio.file.Path;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FileSystemArtifact extends Artifact {
   protected Path path;

   public FileSystemArtifact(@Nullable String locale, @Nullable Object identifier, @Nullable Semver version, @NotNull Path pathToArtifact) {
      super(locale, identifier, version);
      this.path = pathToArtifact;
   }

   public Path getPath() {
      return this.path;
   }

   @Override
   public boolean equals(@Nullable Object other, boolean ignoreVersion) {
      return super.equals(other, ignoreVersion) && other instanceof FileSystemArtifact && Objects.equals(this.getPath(), ((FileSystemArtifact)other).getPath());
   }

   @Override
   public String toString() {
      return super.toString("path: " + this.path);
   }
}
