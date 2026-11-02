package com.bosch.ebike.diagnostic.common.common.file;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ThrowingFunction;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.google.inject.Inject;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.channels.Channels;
import java.nio.channels.Pipe;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ZipFileHelper {
   private static final Logger LOGGER = LoggerFactory.getLogger(ZipFileHelper.class);
   public static final String SLASH = "/";
   private static final long MAXIMUM_EXTRACTION_SIZE = 1073741824L;
   private static final int MAXIMUM_IN_MEMORY_FILE_SIZE = 104857600;
   public static final ErrorResult TooManyZipFileEntries = new ErrorResult();
   private final Settings settings;

   @Inject
   public ZipFileHelper(Settings settings) {
      this.settings = settings;
   }

   protected static ObjectMapper getDeSerializer() {
      return JsonMapper.builder()
         .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS)
         .enable(DeserializationFeature.READ_UNKNOWN_ENUM_VALUES_AS_NULL)
         .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
         .build();
   }

   public <T> T getJsonFromFileInZip(Path zipFilePath, Path filePath, Class<T> jsonClass) {
      try {
         return getDeSerializer()
            .readValue(
               new String(this.getFileDataFromZip(new BufferedInputStream(Files.newInputStream(zipFilePath)), filePath), StandardCharsets.UTF_8), jsonClass
            );
      } catch (IOException e) {
         LOGGER.error("IOException: {}", e.getMessage(), e);
         return null;
      }
   }

   public byte[] getFileDataFromZip(InputStream inputStream, Path fileName) {
      long startTime = System.currentTimeMillis();

      try (ZipInputStream zis = new ZipInputStream(inputStream)) {
         ZipEntry ze;
         while ((ze = zis.getNextEntry()) != null) {
            if (!ze.isDirectory() && Path.of(ze.getName()).equals(fileName)) {
               LOGGER.trace("Time to get data from zip file: {}", System.currentTimeMillis() - startTime);
               return zis.readNBytes(104857600);
            }
         }

         LOGGER.error("File {} not found in zip file", fileName);
         return new byte[0];
      } catch (IOException e) {
         return new byte[0];
      }
   }

   public <T> Either<ErrorResult, List<T>> getEntriesFromZip(Path zipFilePath, Path subDirectory, Class<T> jsonClass) {
      long startTime = System.currentTimeMillis();
      ArrayList<T> result = new ArrayList<>();
      long totalBytesExtracted = 0L;
      int totalFilesExtracted = 0;

      try (ZipInputStream zis = new ZipInputStream(new BufferedInputStream(Files.newInputStream(zipFilePath)))) {
         ObjectMapper deserializer = getDeSerializer();

         ZipEntry ze;
         while ((ze = zis.getNextEntry()) != null) {
            Path entryPath = Path.of(ze.getName());
            if (!ze.isDirectory() && entryPath.startsWith(subDirectory) && ze.getName().endsWith(".json")) {
               totalBytesExtracted = this.addJsonEntry(totalBytesExtracted, jsonClass, result, zis, deserializer);
               if (++totalFilesExtracted > this.settings.get(Setting.ConfigurationImportAndExportLimit)) {
                  LOGGER.error("Zip file {} contains too many configurations ({}) for import.", zipFilePath, totalFilesExtracted);
                  return Either.left(TooManyZipFileEntries);
               }
            }
         }

         LOGGER.trace("Time to get data from zip file: {}", System.currentTimeMillis() - startTime);
         return Either.right(result);
      } catch (IOException e) {
         LOGGER.error(e.getMessage(), e);
         return Either.right(new ArrayList<>());
      }
   }

   private <T> long addJsonEntry(long totalBytesExtracted, Class<T> jsonClass, ArrayList<T> result, ZipInputStream zis, ObjectMapper deserializer) {
      try {
         Pipe buffer = Pipe.open();

         try (OutputStream os = Channels.newOutputStream(buffer.sink())) {
            totalBytesExtracted = this.copyWithLimit(totalBytesExtracted, zis, os);
         }

         T x = deserializer.readValue(Channels.newInputStream(buffer.source()), jsonClass);
         result.add(x);
      } catch (IOException e) {
         LOGGER.error("Error decoding json: ", e);
      }

      return totalBytesExtracted;
   }

   public void createZip(List<File> filesToZip, File outputZip) throws IOException {
      try (
         OutputStream fileOutputStream = Files.newOutputStream(outputZip.toPath());
         ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
      ) {
         for (File fileToZip : filesToZip) {
            this.addFileAndChildrenToZip(fileToZip, fileToZip.getName(), zipOutputStream);
         }
      }
   }

   public <T> T withZipFileSystem(Path zipFile, ThrowingFunction<FileSystem, T> actions) throws Exception {
      Map<String, String> env = Map.of("create", "false");
      URI uri = URI.create("jar:" + zipFile.toUri());

      try (FileSystem fs = FileSystems.newFileSystem(uri, env)) {
         return actions.apply(fs);
      }
   }

   public List<Path> filesInZip(Path zipFile) {
      try {
         return this.withZipFileSystem(zipFile, fs -> {
            List<Path> files = new ArrayList<>();

            for (Path root : fs.getRootDirectories()) {
               try (Stream<Path> filesStream = Files.walk(root, 1)) {
                  files.addAll(filesStream.filter(x$0 -> Files.isRegularFile(x$0)).map(Path::getFileName).toList());
               }
            }

            return files;
         });
      } catch (Exception e) {
         LOGGER.error("Error listing all files in zip: ", e);
         return List.of();
      }
   }

   public List<Path> allFilesInZip(Path zipFile) {
      try {
         return this.withZipFileSystem(zipFile, this::allFilesInZip);
      } catch (Exception e) {
         LOGGER.error("Error listing all files in zip: ", e);
         return List.of();
      }
   }

   @NotNull
   public List<Path> allFilesInZip(FileSystem fs) throws IOException {
      List<Path> files = new ArrayList<>();

      for (Path root : fs.getRootDirectories()) {
         try (Stream<Path> filesStream = Files.walk(root)) {
            files.addAll(filesStream.filter(x$0 -> Files.isRegularFile(x$0)).map(Path::toAbsolutePath).toList());
         }
      }

      return files;
   }

   public String getFileHash(Path zipFile, Path pathInZip) {
      try {
         return this.withZipFileSystem(zipFile, fs -> {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            Path path = fs.getPath(pathInZip.toString());
            InputStream inputStream = Files.newInputStream(path);

            try (DigestInputStream digestInputStream = new DigestInputStream(inputStream, md)) {
               digestInputStream.readAllBytes();
               md = digestInputStream.getMessageDigest();
            }

            StringBuilder result = new StringBuilder();

            for (byte b : md.digest()) {
               result.append(String.format("%02x", b));
            }

            return result.toString();
         });
      } catch (Exception e) {
         LOGGER.error("Error hashing file {} in zip archive {}", pathInZip, zipFile);
         return "0".repeat(64);
      }
   }

   public void addJsonToZip(Path zipFile, Path filePath, Object object) throws Exception {
      this.withZipFileSystem(zipFile, fs -> this.addJsonToZip(fs, filePath, object));
   }

   public Unit addJsonToZip(FileSystem fs, Path filePath, Object object) throws IOException {
      Path targetPath = fs.getPath(filePath.toString());
      Files.createDirectories(targetPath.resolve(".."));

      try (BufferedWriter writer = Files.newBufferedWriter(targetPath, StandardCharsets.UTF_8, StandardOpenOption.CREATE)) {
         getDeSerializer().writeValue(writer, object);
      }

      return Unit.INSTANCE;
   }

   public void deleteFromZip(Path zipFile, Path filePath) throws Exception {
      this.withZipFileSystem(zipFile, fs -> this.deleteFromZip(fs, filePath));
   }

   public Unit deleteFromZip(FileSystem fs, Path filePath) throws IOException {
      Path targetPath = fs.getPath(filePath.toString());
      this.deleteRecursively(targetPath);
      return Unit.INSTANCE;
   }

   public void extractFlatZip(Path pathToZipFile, Path outputDir) throws IOException {
      if (pathToZipFile != null && pathToZipFile.toFile().exists() && outputDir != null && outputDir.toFile().exists()) {
         long totalBytesExtracted = 0L;
         int totalFilesExtracted = 0;

         try (ZipFile zip = new ZipFile(pathToZipFile.toFile())) {
            Enumeration<? extends ZipEntry> entries = zip.entries();

            while (entries.hasMoreElements()) {
               Integer configurationImportAndExportLimit = this.settings.get(Setting.ConfigurationImportAndExportLimit);
               if (++totalFilesExtracted >= configurationImportAndExportLimit) {
                  throw new IOException("Exceeded maximum number of files (" + configurationImportAndExportLimit + ")");
               }

               ZipEntry entry = entries.nextElement();
               Path entryDestinationPath = outputDir.resolve(entry.getName());
               if (!entryDestinationPath.toAbsolutePath().startsWith(outputDir.toAbsolutePath())) {
                  throw new IOException("Output file path is not a subdir of outputDir");
               }

               File entryDestination = entryDestinationPath.toFile();

               try (
                  InputStream in = zip.getInputStream(entry);
                  OutputStream out = new FileOutputStream(entryDestination);
               ) {
                  totalBytesExtracted = this.copyWithLimit(totalBytesExtracted, in, out);
               } catch (IOException e) {
                  LOGGER.error("Error extracting contents of zip file {}", pathToZipFile);
                  throw e;
               }
            }
         }
      } else {
         LOGGER.error("Zip file {} or output path {} does not exist", pathToZipFile, outputDir);
         throw new IOException("Zip file or output path does not exist");
      }
   }

   private long copyWithLimit(long totalBytesExtracted, InputStream in, OutputStream out) throws IOException {
      byte[] buf = new byte[8192];

      int read;
      while ((read = in.read(buf)) >= 0) {
         out.write(buf, 0, read);
         totalBytesExtracted += read;
         if (totalBytesExtracted >= 1073741824L) {
            throw new IOException("Exceeded maximum bytes to extract (1GB)");
         }
      }

      return totalBytesExtracted;
   }

   private void deleteRecursively(Path p) throws IOException {
      if (Files.isDirectory(p)) {
         try (DirectoryStream<Path> d = Files.newDirectoryStream(p)) {
            for (Path subpath : d) {
               this.deleteRecursively(subpath);
            }
         }
      }

      Files.deleteIfExists(p);
   }

   private void addFileAndChildrenToZip(File fileToZip, String fileName, ZipOutputStream zipOutputStream) throws IOException {
      if (fileToZip.isDirectory()) {
         this.treatDirectoryCase(fileToZip, fileName, zipOutputStream);
      } else {
         try (FileInputStream fileInputStream = new FileInputStream(fileToZip)) {
            ZipEntry entry = new ZipEntry(fileName);
            zipOutputStream.putNextEntry(entry);
            fileInputStream.transferTo(zipOutputStream);
         }
      }
   }

   private void treatDirectoryCase(File fileToZip, String fileName, ZipOutputStream zipOutputStream) throws IOException {
      fileName = fileName.endsWith("/") ? fileName : fileName + "/";
      ZipEntry entry = new ZipEntry(fileName);
      zipOutputStream.putNextEntry(entry);
      zipOutputStream.closeEntry();
      File[] subFiles = fileToZip.listFiles();
      if (subFiles != null) {
         for (File subFile : subFiles) {
            this.addFileAndChildrenToZip(subFile, fileName + subFile.getName(), zipOutputStream);
         }
      }
   }
}
