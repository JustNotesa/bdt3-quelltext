package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.DeletedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Database.Errors.UpdatedBySomeoneElse;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.bdp.ui.contract.popup.BdPopupProvider;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree.ConfigurationTreeManager;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.google.inject.Inject;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.binding.StringExpression;
import kotlin.Pair;

public class BulkOperationUiInteraction {
   @Inject
   protected BdPopupProvider popupProvider;
   protected final TxtProperties sharedProperties;
   protected final BulkOperationUiInteraction.BulkOperationUiInteractionTexts translation;

   @Inject
   public BulkOperationUiInteraction(BdPropertiesFactory propertiesFactory) {
      this.sharedProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      this.translation = propertiesFactory.createTextProperties(BulkOperationUiInteraction.BulkOperationUiInteractionTexts.class);
   }

   public <T> void showRetryPopup(
      Map<ProductionConfiguration, Either<ErrorResult, T>> results,
      StringBinding actionFailureDescription,
      Runnable additionalCloseAction,
      StringBinding hintText
   ) {
      this.showRetryPopup(results, actionFailureDescription, additionalCloseAction, hintText, it -> true);
   }

   public <T> void showRetryPopup(
      Map<ProductionConfiguration, Either<ErrorResult, T>> results,
      StringBinding actionFailureDescription,
      Runnable additionalCloseAction,
      StringBinding hintText,
      Predicate<ErrorResult> filter
   ) {
      List<Pair<ProductionConfiguration, ErrorResult>> fails = results.entrySet()
         .stream()
         .filter(it -> it.getValue().isLeft() && it.getValue().getLeft() != ConfigurationTreeManager.SKIPPED)
         .map(it -> new Pair<>(it.getKey(), it.getValue().getLeft()))
         .filter(it -> filter.test(it.getSecond()))
         .collect(Collectors.toList());
      if (!fails.isEmpty()) {
         this.showRetryPopup(fails, actionFailureDescription, additionalCloseAction, hintText);
      }
   }

   public void showRetryPopup(
      List<Pair<ProductionConfiguration, ErrorResult>> fails, StringBinding actionFailureDescription, Runnable additionalCloseAction, StringBinding hintText
   ) {
      Object[] failTexts = fails.stream()
         .map(it -> Bindings.concat(" - ", it.getFirst().getDetails().getName(), ": ", this.getErrorText(it.getSecond()), "\n"))
         .toArray();
      StringExpression description = Bindings.concat(actionFailureDescription, "\n", Bindings.concat(failTexts), "\n", hintText);
      this.popupProvider.getBulkOperationRetry(result -> additionalCloseAction.run(), false, description).show();
   }

   protected StringBinding getErrorText(ErrorResult error) {
      if (error instanceof UpdatedBySomeoneElse) {
         return this.translation.modified();
      } else {
         return error instanceof DeletedBySomeoneElse ? this.translation.deleted() : this.sharedProperties.unknown();
      }
   }

   public BulkOperationUiInteraction.BulkOperationUiInteractionTexts getTranslation() {
      return this.translation;
   }

   public void showOtherErrorPopup(ErrorResult e, StringBinding errorMessage, Runnable closeAction) {
      StringBuilder msg = new StringBuilder("\n");
      if (e instanceof ExceptionThrown) {
         Throwable exception = ((ExceptionThrown)e).getE();

         do {
            msg.append(exception.getMessage()).append("\n");
            exception = exception.getCause();
         } while (exception != null && exception != exception.getCause());
      } else {
         msg.append(e.toString());
      }

      msg.append("\n");
      StringExpression description = Bindings.concat(errorMessage, msg, this.getTranslation().pleaseTryAgain());
      this.popupProvider.getBulkOperationRetry(result -> closeAction.run(), true, description).show();
   }

   @Bundle(tag = "diagnostic", prefix = "BulkOperationUiInteractionTexts")
   public interface BulkOperationUiInteractionTexts extends TextProperties {
      StringBinding pleaseTryAgain();

      StringBinding databaseSynchronised();

      StringBinding startingDatabaseSynchronisation();

      StringBinding modified();

      StringBinding deleted();
   }
}
