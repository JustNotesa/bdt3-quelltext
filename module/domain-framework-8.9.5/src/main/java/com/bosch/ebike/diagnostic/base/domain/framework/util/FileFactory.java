package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class FileFactory {
   public File createFile(String pathname) {
      return new File(pathname);
   }

   public Path createPath(String directory, String pathname) {
      return Path.of(directory, pathname);
   }

   public boolean fileExists(Path p) {
      return Files.exists(p);
   }

   public void writeString(Path p, CharSequence s, OpenOption... openOptions) throws IOException {
      Files.writeString(p, s, openOptions);
   }

   public FileInputStream createFileInputStream(File file) throws FileNotFoundException {
      return new FileInputStream(file);
   }

   public FileOutputStream createFileOutputStream(String file) throws FileNotFoundException {
      return new FileOutputStream(file);
   }

   public FileOutputStream createFileOutputStream(File file) throws FileNotFoundException {
      return new FileOutputStream(file);
   }

   public FileOutputStream createFileOutputStream(File file, boolean append) throws FileNotFoundException {
      return new FileOutputStream(file, append);
   }

   public ZipOutputStream createZipOutputStream(FileOutputStream stream) {
      return new ZipOutputStream(stream);
   }

   public ZipEntry createZipEntry(String name) {
      return new ZipEntry(name);
   }
}
