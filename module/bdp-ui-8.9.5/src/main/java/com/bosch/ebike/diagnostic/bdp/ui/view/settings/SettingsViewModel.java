package com.bosch.ebike.diagnostic.bdp.ui.view.settings;

public interface SettingsViewModel {
   void onSave();

   void onCancel();

   void onClose();

   void load();

   void unload();
}
