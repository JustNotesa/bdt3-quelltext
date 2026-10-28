package com.bosch.ebike.diagnostic.service.bes3.manifest.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.UpdateContainers;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource.Direct;
import com.bosch.ebike.domain.util.InstallationManifest;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ManifestUtils {
   private static final Logger LOGGER = LoggerFactory.getLogger(ManifestUtils.class);

   private ManifestUtils() {
   }

   public static Either<ErrorResult, Path> writeInstallationManifest(Bus bus, Iterable<String> contentFileNames) {
      try {
         return writeInstallationManifest(Files.createTempDirectory(bus.rpcSync(UpdateContainers.INSTANCE).getRight(), ""), createManifest(contentFileNames));
      } catch (Exception e) {
         LOGGER.error(e.getMessage(), e);
         return Either.left(new ExceptionThrown(e));
      }
   }

   public static Either<ErrorResult, Direct> writeInstallationManifestToBytes(Iterable<String> contentFileNames) {
      InstallationManifest manifest = createManifest(contentFileNames);
      byte[] manifestBytes = manifest.toByteArray();
      return getResourceId(manifestBytes).mapRight(id -> new Direct(id, manifestBytes));
   }

   private static Either<ErrorResult, String> getResourceId(byte[] manifestBytes) {
      String fileName = DigestUtils.sha256Hex(manifestBytes);
      if (fileName.length() < 32) {
         LOGGER.error("SHA256 too short");
         return Either.left(InvalidArgument.INSTANCE);
      } else {
         fileName = fileName.substring(0, 32);
         return Either.right(fileName + ".mf");
      }
   }

   public static InstallationManifest createManifest(Iterable<String> fileNames) {
      ArrayList<String> sorted = Lists.newArrayList(fileNames);
      sorted.sort(String::compareTo);
      return InstallationManifest.newBuilder().addAllInstallationFiles(sorted).build();
   }

   public static Either<ErrorResult, Path> writeInstallationManifest(Path targetDirectory, InstallationManifest manifest) {
      try {
         Path tempFile = Files.createTempFile(targetDirectory, "manifest", ".tmp");

         try (OutputStream fileOutputStream = Files.newOutputStream(tempFile, StandardOpenOption.WRITE)) {
            manifest.writeTo(fileOutputStream);
         }

         String fileName = null;

         try (InputStream fileInputStream = Files.newInputStream(tempFile, StandardOpenOption.READ)) {
            fileName = DigestUtils.sha256Hex(fileInputStream);
         }

         if (fileName.length() < 32) {
            LOGGER.error("SHA256 too short");
            return Either.left(InvalidArgument.INSTANCE);
         } else {
            fileName = fileName.substring(0, 32);
            Path resultPath = targetDirectory.resolve(fileName + ".mf");
            Files.move(tempFile, resultPath);
            return Either.right(resultPath);
         }
      } catch (IOException e) {
         LOGGER.error(e.getMessage(), e);
         return Either.left(new ExceptionThrown(e));
      }
   }
}
