package com.bosch.ebike.diagnostic.common.common.jna;

import com.sun.jna.Library;
import com.sun.jna.Native;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NativeLoaderImpl<T extends Library> implements NativeLoader<T> {
   private static final Logger LOGGER = LoggerFactory.getLogger(NativeLoaderImpl.class);
   protected static final Set<String> libraryWhitelist = Set.of("libyubihsm_http", "libyubihsm_usb", "libyubihsm", "BdWinUsb");
   private T globalBindingInstance = (T)null;
   private final Object globalBindingInstanceLock = new Object();
   private final Class<T> clazz;
   private final Set<String> libraryDependencies;
   private final String libraryName;

   protected static boolean loadLibrary(String libraryName) {
      LOGGER.debug("loading {}", libraryName);

      try {
         System.loadLibrary(libraryName);
         return true;
      } catch (UnsatisfiedLinkError e) {
         return false;
      }
   }

   public NativeLoaderImpl(Class<T> clazz, Set<String> libraryDependencies, String libraryName) {
      if (libraryWhitelist.contains(libraryName) && libraryWhitelist.containsAll(libraryDependencies)) {
         this.clazz = clazz;
         this.libraryDependencies = new HashSet<>(libraryDependencies);
         this.libraryName = libraryName;
         this.libraryDependencies.add(libraryName);
      } else {
         throw new IllegalArgumentException(new IllegalAccessException("tried to load illegal libraries"));
      }
   }

   protected T createBinding() {
      return Native.load(this.libraryName, this.clazz);
   }

   @Override
   public Optional<T> getLibrary() {
      LOGGER.info(System.getProperty("java.library.path"));
      if (!this.libraryDependencies.isEmpty()) {
         this.libraryDependencies.removeIf(NativeLoaderImpl::loadLibrary);
      }

      if (!this.libraryDependencies.isEmpty()) {
         LOGGER.error("Couldn't load library: {}", this.libraryDependencies);
         return Optional.empty();
      }

      synchronized (this.globalBindingInstanceLock) {
         if (this.globalBindingInstance == null) {
            this.globalBindingInstance = this.createBinding();
         }
      }

      return Optional.of(this.globalBindingInstance);
   }
}
