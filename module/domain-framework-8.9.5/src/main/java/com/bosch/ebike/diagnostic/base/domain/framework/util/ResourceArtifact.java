package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ResourceArtifact extends Artifact {
   String resourcePath;
   private static final Logger LOGGER = LoggerFactory.getLogger(ResourceArtifact.class);

   public ResourceArtifact(@Nullable String locale, @Nullable Object identifier, @Nullable Semver version, @NotNull String pathToArtifact) {
      super(locale, identifier, version);
      this.resourcePath = pathToArtifact;
   }

   public Either<ErrorResult, FileSystemArtifact> copyToFileSystem(@Nullable Path toTargetDirectory, boolean allowTemporaryDirectoryFallback) {
      label34:
      if (toTargetDirectory != null) {
         String artifactName;
         try {
            artifactName = this.resourcePath.substring(this.resourcePath.lastIndexOf("/") + 1);
         } catch (Exception e) {
            return Either.left(new ErrorMessage("Could not extract artifact name from resource path " + this.resourcePath + ":" + e.getMessage()));
         }

         Path targetPathToArtifact = toTargetDirectory.resolve(artifactName);

         try {
            InputStream inputStream = this.getClass().getResourceAsStream(this.resourcePath);
            if (inputStream == null) {
               return Either.left(new ErrorMessage("Could not read resource file: " + this.resourcePath));
            }

            Files.copy(inputStream, targetPathToArtifact, StandardCopyOption.REPLACE_EXISTING);
            return Either.right(new FileSystemArtifact(this.locale, this.identifier, this.version, targetPathToArtifact));
         } catch (Exception e) {
            LOGGER.error("Error copy artifact!", e);
            return Either.left(new ErrorMessage("Could not copy resource artifact from " + this.resourcePath + " to " + targetPathToArtifact + ": " + e));
         }
      } else {
         if (!allowTemporaryDirectoryFallback) {
            return Either.left(new ErrorMessage("Invalid target directory: null"));
         }

         try {
            toTargetDirectory = Files.createTempDirectory("ResourceArtifact");
            break label34;
         } catch (IOException e) {
            return Either.left(new ErrorMessage("Could not create temporary target directory"));
         }
      }
   }

   public String getResourcePath() {
      return this.resourcePath;
   }

   public URL getURL() {
      return this.resourcePath != null ? this.getClass().getResource(this.resourcePath) : null;
   }

   @Override
   public boolean equals(@Nullable Object other, boolean ignoreVersion) {
      return super.equals(other, ignoreVersion)
         && other instanceof ResourceArtifact
         && Objects.equals(this.resourcePath, ((ResourceArtifact)other).getResourcePath());
   }

   @Override
   public String toString() {
      return super.toString("path: " + this.resourcePath);
   }
}
