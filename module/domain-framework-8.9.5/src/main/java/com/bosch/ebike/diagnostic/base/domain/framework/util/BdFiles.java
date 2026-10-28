package com.bosch.ebike.diagnostic.base.domain.framework.util;

import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.List;

public class BdFiles {
   public boolean exists(Path path, LinkOption... options) {
      return Files.exists(path, options);
   }

   public boolean isDirectory(Path path, LinkOption... options) {
      return Files.isDirectory(path, options);
   }

   public void delete(Path path) throws IOException {
      Files.delete(path);
   }

   public void write(Path path, byte[] bytes) throws IOException {
      Files.write(path, bytes);
   }

   public long size(Path path) throws IOException {
      return Files.size(path);
   }

   public void write(Path path, Iterable<? extends CharSequence> lines, OpenOption... options) throws IOException {
      Files.write(path, lines, options);
   }

   public void createDirectories(Path path) throws IOException {
      Files.createDirectories(path);
   }

   public List<String> readAllLines(Path path) throws IOException {
      return Files.readAllLines(path);
   }

   public void copy(Path source, Path target, CopyOption... options) throws IOException {
      Files.copy(source, target, options);
   }
}
