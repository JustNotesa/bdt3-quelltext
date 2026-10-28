package com.bosch.ebike.diagnostic.bdp.domain.service.lock;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.lock.ToolIsUp;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.lock.ToolIsUp.DataPoints.WasLastToolTerminationCrash;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.lock.ToolIsUp.Methods.OnApplicationStart;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Logs;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileFactory;
import com.bosch.ebike.diagnostic.base.domain.framework.util.PropertiesFactory;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Properties;
import kotlin.Unit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class ToolIsUpParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(ToolIsUpParticipant.class);
   private static final String PROPERTY_FILE_NAME = ".lock";
   private static final String PROPERTY_KEY_PID = "pid";
   private final FileFactory fileFactory;
   private final PropertiesFactory propertiesFactory;

   @Inject
   public ToolIsUpParticipant(Bus bus, FileFactory fileFactory, PropertiesFactory propertiesFactory) {
      super(ToolIsUp.INSTANCE, List.of(WasLastToolTerminationCrash.INSTANCE));
      this.bus = bus;
      this.fileFactory = fileFactory;
      this.propertiesFactory = propertiesFactory;
   }

   @Override
   protected void doInit() {
      this.registerDataPoint(WasLastToolTerminationCrash.INSTANCE, this.doesLockFileExist());
      this.registerMethod(OnApplicationStart.INSTANCE, this::onApplicationStart);
   }

   private boolean doesLockFileExist() {
      try {
         boolean result = this.getLockFile().exists();
         LOGGER.debug("Does lock file exist: '{}'", result);
         return result;
      } catch (IOException ex) {
         LOGGER.warn("Failed to check whether lock file does exist", ex);
         return false;
      }
   }

   private File getLockFile() throws IOException {
      Either<ErrorResult, Path> either = this.bus.rpcSync(Logs.INSTANCE);
      if (either.isRight()) {
         return this.fileFactory.createFile(either.getRight().toString() + "/.lock");
      } else {
         throw new IOException("Failed to determine lock file path");
      }
   }

   private Either<ErrorResult, Unit> onApplicationStart(Unit u) {
      try {
         this.onApplicationStart();
         return Either.right(Unit.INSTANCE);
      } catch (IOException ex) {
         return Either.left(new ExceptionThrown(ex));
      }
   }

   private void onApplicationStart() throws IOException {
      LOGGER.trace("onApplicationStart() has been called");
      File file = this.getLockFile();

      try (FileOutputStream stream = this.fileFactory.createFileOutputStream(file)) {
         this.createFile(stream);
         this.registerFileDeletionOnApplicationTermination(file);
      }
   }

   private void createFile(FileOutputStream stream) throws IOException {
      LOGGER.debug("Create '{}' file", ".lock");
      Properties properties = this.propertiesFactory.create();
      long pid = ProcessHandle.current().pid();
      properties.setProperty("pid", String.valueOf(pid));
      properties.store(stream, null);
   }

   private void registerFileDeletionOnApplicationTermination(File file) {
      file.deleteOnExit();
      LOGGER.trace("Told VM to delete '{}' upon shutdown", file.getName());
   }
}
