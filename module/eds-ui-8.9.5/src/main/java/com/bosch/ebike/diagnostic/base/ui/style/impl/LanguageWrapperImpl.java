package com.bosch.ebike.diagnostic.base.ui.style.impl;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import java.util.Locale;
import java.util.Locale.Category;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class LanguageWrapperImpl implements LanguageWrapper {
   private final Settings settings;
   private static final BdLanguage defaultLanguage = BdLanguage.ENGLISH;
   private final ObjectProperty<BdLanguage> languageProperty = new SimpleObjectProperty<>();

   @Inject
   public LanguageWrapperImpl(Settings settings) {
      this.settings = settings;
      Runnable readLanguagePropertyFromSettings = () -> {
         BdLanguage language = defaultLanguage;
         if (settings != null) {
            language = settings.get(Setting.Language);
         }

         this.languageProperty.set(language);
      };
      if (settings != null) {
         settings.subscribe(Setting.Language, value -> readLanguagePropertyFromSettings.run());
      }

      readLanguagePropertyFromSettings.run();
      ListenerHandle.<BdLanguage>createReadableFor(this.languageProperty, language -> Locale.setDefault(Category.FORMAT, language.getLocale()))
         .readAndSubscribe();
   }

   @Override
   public ObjectProperty<BdLanguage> selectedLanguageProperty() {
      return this.languageProperty;
   }
}
