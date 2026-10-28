package com.bosch.ebike.diagnostic.bdp.ui.view.settings.basesettings.location;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.ProductionLogs;
import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.google.common.base.Strings;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.inject.Inject;
import javax.inject.Singleton;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class LogLocationValidator {
   protected static final Logger LOGGER = LoggerFactory.getLogger(LogLocationValidator.class);
   private final Settings settings;
   private final ParticipantMixin mixin;
   private final BdFiles bdFiles;
   private final BdPopupProvider popupProvider;
   private BdPopupControl<Void> locationNotFoundPopup;

   @Inject
   public LogLocationValidator(Settings settings, ParticipantMixin mixin, BdFiles bdFiles, BdPopupProvider popupProvider) {
      this.settings = settings;
      this.mixin = mixin;
      this.bdFiles = bdFiles;
      this.popupProvider = popupProvider;
      settings.subscribe(Setting.LogSaveLocation, it -> this.ensureValidLogPathIsSet(it != null ? it.toString() : null));
   }

   public boolean isValidLogPath(String value) {
      boolean isValidResult = true;

      try {
         if (Strings.isNullOrEmpty(value) || !this.bdFiles.exists(Paths.get(value)) || !this.bdFiles.isDirectory(Paths.get(value))) {
            isValidResult = false;
         }
      } catch (InvalidPathException e) {
         isValidResult = false;
      }

      return isValidResult;
   }

   public void ensureValidLogPathIsSet() {
      Path path = this.settings.get(Setting.LogSaveLocation);
      this.ensureValidLogPathIsSet(path != null ? path.toString() : null);
   }

   void ensureValidLogPathIsSet(String path) {
      if (!this.isValidLogPath(path)) {
         if (Strings.isNullOrEmpty(path)) {
            this.writeDefaultProductionLogSetting();
         } else if (this.locationNotFoundPopup == null) {
            this.locationNotFoundPopup = this.popupProvider.getLogLocationPopup(() -> {
               if (this.locationNotFoundPopup != null) {
                  this.locationNotFoundPopup.close(null);
                  this.locationNotFoundPopup = null;
               }
            }, false);
            this.locationNotFoundPopup.show();
         }
      } else if (this.locationNotFoundPopup != null) {
         this.locationNotFoundPopup.close(null);
         this.locationNotFoundPopup = null;
      }
   }

   protected void writeDefaultProductionLogSetting() {
      this.mixin.getBus().rpcSync(ProductionLogs.INSTANCE).observeLeft(EitherUtils.log(LOGGER)).handleRight(defaultPath -> {
         if (defaultPath != null) {
            this.settings.put(Setting.LogSaveLocation, defaultPath);
         }
      });
   }
}
