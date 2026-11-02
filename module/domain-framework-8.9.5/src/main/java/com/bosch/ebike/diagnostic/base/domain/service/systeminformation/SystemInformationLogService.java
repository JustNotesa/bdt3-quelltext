package com.bosch.ebike.diagnostic.base.domain.service.systeminformation;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001a\u0010\u0006\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000bR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/service/systeminformation/SystemInformationLogService;",
         "",
         "()V",
         "LOGFILE_PATH",
         "Ljava/nio/file/Path;",
         "kotlin.jvm.PlatformType",
         "log",
         "",
         "text",
         "",
         "map",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/service/systeminformation/SystemInformation;",
         "domain-framework"
   }
)
public final class SystemInformationLogService {
   @NotNull
   public static final SystemInformationLogService INSTANCE = new SystemInformationLogService();
   private static final Path LOGFILE_PATH;

   private SystemInformationLogService() {
   }

   public final synchronized void log(@NotNull Map<SystemInformation, String> map) {
      Intrinsics.checkNotNullParameter(map, "map");
      this.log(map.entrySet().toString());
   }

   public final synchronized void log(@NotNull String text) {
      Intrinsics.checkNotNullParameter(text, "text");
      Path logFilePath = LOGFILE_PATH;
      Intrinsics.checkNotNullExpressionValue(LOGFILE_PATH, "LOGFILE_PATH");
      File file = new File(logFilePath.toAbsolutePath().toString());
      KotlinBruecke.FilesKt_appendText$default(
         file, LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS).format(DateTimeFormatter.ISO_LOCAL_DATE_TIME) + " " + text + "\n", null, 2, null
      );
   }

   static {
      String programData = System.getenv("PROGRAMDATA");
      String[] logFilePathParts = new String[]{"BoschDiagnosticTool3", "data", "HW-ID.log"};
      LOGFILE_PATH = Paths.get(programData, logFilePathParts);
   }
}
