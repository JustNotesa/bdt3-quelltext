package com.bosch.ebike.diagnostic.common.common.util;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ControlProcess {
   private static final Logger LOGGER = LoggerFactory.getLogger(ControlProcess.class);
   private static final String REGKEY_AUTOPLAYHANDLERS = "HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Explorer\\AutoplayHandlers";

   private ControlProcess() {
   }

   public static Either<ErrorResult, Unit> ejectDrive(String drive) {
      try {
         String[] commandList = new String[]{
            "powershell.exe",
            "(New-Object -comObject Shell.Application).Namespace(17).ParseName('&driveletter').Verbs() | ?{$_.Name.replace('&','') -match '^(Auswerfen|Eject)$'} | %{$_.Doit()}"
               .replace("&driveletter", drive)
         };
         ProcessBuilder pb = new ProcessBuilder(commandList);
         pb.start();
      } catch (IOException e) {
         return Either.left(new ErrorResult.ExceptionThrown(e));
      }

      return Either.right(Unit.INSTANCE);
   }

   public static Either<ErrorResult, Unit> formatDrive(String drive) {
      if (drive != null) {
         String cmd = "format.com " + drive.replace("\\", "") + " /FS:FAT /X /Q /Y";
         List<String> results = executeShellCommand(cmd);
         return results.size() > 1 ? Either.right(Unit.INSTANCE) : Either.left(new ErrorResult.ErrorMessage(results.toString()));
      } else {
         return Either.left(ErrorResult.InvalidArgument.INSTANCE);
      }
   }

   public static String disableAutoPlay() {
      String cmd = "REG ADD HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Explorer\\AutoplayHandlers /v DisableAutoplay /t REG_DWORD /d 1 /f";
      String autoPlaySetting = getAutoPlaySetting();
      executeShellCommand(cmd);
      return autoPlaySetting;
   }

   public static void enableAutoPlay(String autoPlaySetting) {
      String cmd = StringUtils.isEmpty(autoPlaySetting)
         ? "REG DELETE HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Explorer\\AutoplayHandlers /v DisableAutoplay /f"
         : "REG ADD HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Explorer\\AutoplayHandlers /v DisableAutoplay /t REG_DWORD /d "
            + autoPlaySetting
            + " /f";
      executeShellCommand(cmd);
   }

   private static String getAutoPlaySetting() {
      String cmd = "REG QUERY HKEY_CURRENT_USER\\SOFTWARE\\Microsoft\\Windows\\CurrentVersion\\Explorer\\AutoplayHandlers";

      for (String result : executeShellCommand(cmd)) {
         if (StringUtils.startsWith(result.trim(), "DisableAutoplay")) {
            return StringUtils.right(result, 1);
         }
      }

      return "";
   }

   private static List<String> executeShellCommand(String cmd) {
      List<String> result = new ArrayList<>();

      try {
         Process proc = Runtime.getRuntime().exec(cmd);

         try (
            BufferedReader stdInput = new BufferedReader(new InputStreamReader(proc.getInputStream()));
            BufferedReader stdError = new BufferedReader(new InputStreamReader(proc.getErrorStream()));
         ) {
            String error = stdError.readLine();
            if (error != null) {
               LOGGER.info("Executed shell command {} with error {}", cmd, error);
            }

            String line;
            while ((line = stdInput.readLine()) != null) {
               result.add(line);
            }

            LOGGER.info("Executed shell command {} with result {}", cmd, result);
         }
      } catch (IOException e) {
         LOGGER.error("Error executing shell command {}", cmd, e);
      }

      return result;
   }
}
