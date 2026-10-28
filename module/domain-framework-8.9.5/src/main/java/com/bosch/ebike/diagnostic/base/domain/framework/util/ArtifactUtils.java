package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.vdurmont.semver4j.Semver;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ArtifactUtils {
   protected static final Logger LOGGER = LoggerFactory.getLogger(ArtifactUtils.class);
   public static final UnaryOperator<String> LOCALE_IDENTIFIER_MAPPING = locale -> locale;
   public static final Function<Semver, String> VERSION_IDENTIFIER_MAPPING = version -> version != null ? version.getValue() : null;
   public static final UnaryOperator<String> NO_LOCALE_IDENTIFIER = locale -> null;
   public static final Function<Object, String> NO_ROLE_IDENTIFIER = roleIdentifier -> null;
   protected String namePrefix;
   protected UnaryOperator<String> localeIdentifierMapping;
   protected Function<Object, String> roleIdentifierMapping;
   protected Function<Semver, String> versionIdentifierMapping;
   protected String fileExtension;
   protected final Map<String, List<String>> resourceFileNamesMap = new HashMap<>();

   public ArtifactUtils(
      @NotNull String namePrefix,
      @Nullable UnaryOperator<String> localeIdentifierMapping,
      @Nullable Function<Object, String> roleIdentifierMapping,
      @Nullable Function<Semver, String> versionIdentifierMapping,
      @Nullable String fileType
   ) {
      this.namePrefix = namePrefix;
      this.localeIdentifierMapping = localeIdentifierMapping;
      this.roleIdentifierMapping = roleIdentifierMapping;
      this.versionIdentifierMapping = versionIdentifierMapping;
      this.fileExtension = fileType != null && !fileType.isBlank() ? "." + fileType : "";
   }

   public String getNamePrefix() {
      return this.namePrefix;
   }

   public String getLocaleIdentifier(String locale) {
      return this.localeIdentifierMapping != null ? this.localeIdentifierMapping.apply(locale) : null;
   }

   public String getRoleIdentifier(Object role) {
      return this.roleIdentifierMapping != null ? this.roleIdentifierMapping.apply(role) : null;
   }

   public String getVersionIdentifier(Semver version) {
      return this.versionIdentifierMapping != null ? this.versionIdentifierMapping.apply(version) : null;
   }

   public String getFileExtension() {
      return this.fileExtension;
   }

   public String resolveFileName(String locale, Object role, Semver version, boolean addFileExtension) {
      String fileName = this.namePrefix;
      String localeIdentifier = this.getLocaleIdentifier(locale);
      if (localeIdentifier != null && !localeIdentifier.isBlank()) {
         fileName = fileName + "_" + localeIdentifier;
      }

      String roleIdentifier = this.getRoleIdentifier(role);
      if (roleIdentifier != null && !roleIdentifier.isBlank()) {
         fileName = fileName + "_" + roleIdentifier;
      }

      String versionIdentifier = this.getVersionIdentifier(version);
      if (versionIdentifier != null && !versionIdentifier.isBlank()) {
         fileName = fileName + "_" + versionIdentifier;
      }

      if (addFileExtension) {
         fileName = fileName + this.fileExtension;
      }

      return fileName;
   }

   public FileSystemArtifact resolveFileSystemArtifact(
      @NotNull Path directory, @Nullable String locale, @Nullable Object roleIdentifier, @Nullable Semver version
   ) {
      Path path = directory.resolve(this.resolveFileName(locale, roleIdentifier, version, true));
      return new FileSystemArtifact(locale, roleIdentifier, version, path);
   }

   public ResourceArtifact resolveResourceArtifact(
      @NotNull String resourceFolder, @Nullable String locale, @Nullable Object roleIdentifier, @Nullable Semver version
   ) {
      String fileName = this.resolveFileName(locale, roleIdentifier, version, true);
      String resourcePath = (resourceFolder.endsWith("/") ? resourceFolder : resourceFolder + "/") + fileName;
      return new ResourceArtifact(locale, roleIdentifier, version, resourcePath);
   }

   public boolean deleteOutdatedArtifact(@NotNull Path pathToArtifact) {
      try {
         Files.delete(pathToArtifact);
         return true;
      } catch (Exception e) {
         LOGGER.warn("Could not delete outdated artifact: {}\n{}", pathToArtifact, e.getMessage());
         return false;
      }
   }

   public static int compareVersion(@Nullable Semver leftVersion, @Nullable Semver rightVersion) {
      if (Objects.equals(leftVersion, rightVersion)) {
         return 0;
      } else if (leftVersion != null && rightVersion != null) {
         return leftVersion.compareTo(rightVersion);
      } else {
         return leftVersion == null ? -1 : 1;
      }
   }

   public Either<ErrorResult, Semver> extractNameEncodedVersion(@NotNull String fileNameOrPath, @Nullable String locale, @Nullable Object roleIdentifier) {
      try {
         String nonVersionedFileName = this.resolveFileName(locale, roleIdentifier, null, false);
         String fileName = fileNameOrPath.substring(
            fileNameOrPath.lastIndexOf(nonVersionedFileName),
            fileNameOrPath.endsWith(this.fileExtension) ? fileNameOrPath.length() - this.fileExtension.length() : fileNameOrPath.length()
         );
         String postfixVersion = fileName.substring(nonVersionedFileName.length());
         if (0 == postfixVersion.length()) {
            return Either.right(null);
         }

         String version = postfixVersion.substring(1);
         return Either.right(new Semver(version));
      } catch (Exception e) {
         return Either.left(new ErrorMessage("Could not extract version due to a parsing error"));
      }
   }

   public FileSystemArtifact findLatestFileSystemVersion(@NotNull Path directory, @Nullable String locale, @Nullable Object roleIdentifier) {
      File[] files = directory.toFile().listFiles();
      if (files == null) {
         return null;
      }

      Path latestArtifact = null;
      Semver latestVersion = null;

      for (File file : files) {
         if (!file.isDirectory()) {
            String fileName = file.getName();
            Either<ErrorResult, Semver> versionResult = this.extractNameEncodedVersion(fileName, locale, roleIdentifier);
            if (!versionResult.isLeft()) {
               Semver version = versionResult.getRight();
               Path artifact = Path.of(directory.toString(), fileName);
               if (latestArtifact == null) {
                  latestArtifact = artifact;
                  latestVersion = version;
               } else {
                  int versionCmp = compareVersion(version, latestVersion);
                  if (1 == versionCmp) {
                     latestArtifact = artifact;
                     latestVersion = version;
                  }
               }
            }
         }
      }

      return latestArtifact != null ? new FileSystemArtifact(locale, roleIdentifier, latestVersion, latestArtifact) : null;
   }

   public Either<ErrorResult, List<Path>> tryToDeleteAllVersionsOtherThan(@NotNull FileSystemArtifact artifact) {
      return artifact != null && artifact.getPath() != null && artifact.getPath().getParent() != null
         ? Either.right(
            this.tryToDeleteAllVersionsOtherThan(artifact.getPath().getParent(), artifact.getLocale(), artifact.getIdentifier(), artifact.getVersion())
         )
         : Either.left(new ErrorMessage("Could not determine parent directory of artifact"));
   }

   public List<Path> tryToDeleteAllVersionsOtherThan(
      @NotNull Path directory, @Nullable String locale, @Nullable Object roleIdentifier, @Nullable Semver keepVersion
   ) {
      File[] files = directory.toFile().listFiles();
      if (files == null) {
         return List.of();
      }

      List<Path> deletedFiles = new ArrayList<>();

      for (File file : files) {
         if (!file.isDirectory()) {
            String fileName = file.getName();
            Either<ErrorResult, Semver> versionResult = this.extractNameEncodedVersion(fileName, locale, roleIdentifier);
            if (!versionResult.isLeft()) {
               Semver version = versionResult.getRight();
               if (0 != compareVersion(version, keepVersion)) {
                  Path path = Path.of(directory.toString(), fileName);
                  if (this.deleteOutdatedArtifact(path)) {
                     deletedFiles.add(path);
                  }
               }
            }
         }
      }

      return deletedFiles;
   }

   public Either<ErrorResult, List<String>> listResourceFiles(@NotNull String resourceFolder, boolean errorIfDoesNotExist, boolean doCache) {
      if (doCache) {
         List<String> cachedResourceFileNames = this.resourceFileNamesMap.get(resourceFolder);
         if (cachedResourceFileNames != null) {
            return Either.right(cachedResourceFileNames);
         }
      }

      ArrayList<String> resourceFilePathsZipPathStyle = new ArrayList<>();
      URL resourceFolderURL = this.getClass().getResource(resourceFolder);
      if (resourceFolderURL == null) {
         return errorIfDoesNotExist
            ? Either.left(new ErrorMessage("Resource folder '" + resourceFolder + "' does not exist"))
            : Either.right(resourceFilePathsZipPathStyle);
      }

      try {
         URI resourceFolderURI = resourceFolderURL.toURI();
         boolean zipPathMode = "jar".equals(resourceFolderURI.getScheme());
         if (zipPathMode) {
            try (FileSystem fs = this.getNewOrExistingZipFileSystem(resourceFolderURI)) {
               Path resourceFolderPath = fs.getPath(resourceFolder);
               this.walkResourceFolder(resourceFolder, doCache, resourceFilePathsZipPathStyle, resourceFolderPath);
            }
         } else {
            Path resourceFolderPath = Paths.get(resourceFolderURI);
            this.walkResourceFolder(resourceFolder, doCache, resourceFilePathsZipPathStyle, resourceFolderPath);
         }

         return Either.right(resourceFilePathsZipPathStyle);
      } catch (Exception e) {
         return Either.left(new ErrorMessage("Could not convert URL into a path: " + e.getMessage()));
      }
   }

   private void walkResourceFolder(@NotNull String resourceFolder, boolean doCache, List<String> resourceFilePathsZipPathStyle, Path resourceFolderPath) throws IOException {
      String resourceFolderPathStr = resourceFolderPath.toString();

      try (Stream<Path> walk = Files.walk(resourceFolderPath, 1)) {
         Iterator<Path> it = walk.iterator();

         while (it.hasNext()) {
            Path resourceFilePath = it.next();
            String resourceFilePathStr = resourceFilePath.toString();
            if (!resourceFilePathStr.equals(resourceFolderPathStr)) {
               String resourceFileName = resourceFilePathStr.substring(resourceFolderPathStr.length() + 1);
               String resourceFilePathZipPathStyle = resourceFolder + (resourceFolder.endsWith("/") ? resourceFileName : "/" + resourceFileName);
               resourceFilePathsZipPathStyle.add(resourceFilePathZipPathStyle);
            }
         }
      }

      if (doCache) {
         this.resourceFileNamesMap.put(resourceFolder, resourceFilePathsZipPathStyle);
      }
   }

   private FileSystem getNewOrExistingZipFileSystem(URI resourceFolderURI) throws IOException {
      try {
         return FileSystems.getFileSystem(resourceFolderURI);
      } catch (FileSystemNotFoundException e) {
         return FileSystems.newFileSystem(resourceFolderURI, Collections.emptyMap());
      }
   }

   public ResourceArtifact findLatestResourceVersion(@NotNull String resourceFolder, @Nullable String locale, @Nullable Object roleIdentifier) {
      Either<ErrorResult, List<String>> resourceFilesResult = this.listResourceFiles(resourceFolder, false, true);
      if (resourceFilesResult.isLeft()) {
         return null;
      }

      String latestArtifact = null;
      Semver latestVersion = null;

      for (String resourceFile : resourceFilesResult.getRight()) {
         Either<ErrorResult, Semver> versionResult = this.extractNameEncodedVersion(resourceFile, locale, roleIdentifier);
         if (!versionResult.isLeft()) {
            Semver version = versionResult.getRight();
            if (latestArtifact == null) {
               latestArtifact = resourceFile;
               latestVersion = version;
            } else {
               int versionCmp = compareVersion(version, latestVersion);
               if (1 == versionCmp) {
                  latestArtifact = resourceFile;
                  latestVersion = version;
               }
            }
         }
      }

      return latestArtifact != null ? new ResourceArtifact(locale, roleIdentifier, latestVersion, latestArtifact) : null;
   }
}
