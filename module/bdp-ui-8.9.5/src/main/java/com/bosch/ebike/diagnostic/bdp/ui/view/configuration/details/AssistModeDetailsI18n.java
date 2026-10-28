package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.details;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.NameI18n;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.google.common.base.Strings;
import java.lang.reflect.Method;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.ObjectExpression;
import javafx.beans.binding.StringBinding;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AssistModeDetailsI18n {
   private static final Logger LOGGER = LoggerFactory.getLogger(AssistModeDetailsI18n.class);

   private AssistModeDetailsI18n() {
   }

   public static StringBinding getTranslation(ObjectExpression<BdLanguage> languageProperty, AssistMode assistMode) {
      return Bindings.createStringBinding(() -> {
         BdLanguage language = languageProperty.get();
         NameI18n translations = assistMode.getNameI18n();
         if (language == null) {
            return translations.getEn();
         }

         String languageCode = language.getLocale().getLanguage();
         String accessorName = "get" + StringUtils.capitalize(languageCode.toLowerCase());

         try {
            Method getter = translations.getClass().getMethod(accessorName);
            String result = (String)getter.invoke(translations);
            return Strings.isNullOrEmpty(result) ? translations.getEn() : result;
         } catch (NoSuchMethodException | IllegalAccessException | IllegalArgumentException | ClassCastException e) {
            LOGGER.error(e.getMessage(), e);
            return translations.getEn();
         }
      }, languageProperty);
   }
}
