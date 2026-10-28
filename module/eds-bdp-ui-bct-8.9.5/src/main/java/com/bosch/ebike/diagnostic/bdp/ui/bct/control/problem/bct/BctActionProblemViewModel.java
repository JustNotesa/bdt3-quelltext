package com.bosch.ebike.diagnostic.bdp.ui.bct.control.problem.bct;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctDomainElementSelectionHolder;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctIssuesModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.AbstractProblemViewModel;
import com.bosch.ebike.diagnostic.domain.bct.api.client.BctAddress.DataPoints.Status;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.google.inject.Inject;
import java.util.List;
import java.util.Optional;
import javafx.beans.binding.StringBinding;

public class BctActionProblemViewModel extends AbstractProblemViewModel {
   private final BctIssuesModel issuesModel;
   private final BctOverviewTexts bctOverviewTexts;
   private final BctDomainElementSelectionHolder bctDomainElementSelectionHolder;

   @Inject
   public BctActionProblemViewModel(
      BctDomainElementSelectionHolder bctDomainElementSelectionHolder, BdPropertiesFactory propertiesFactory, BctIssuesModel issuesModel
   ) {
      super(propertiesFactory);
      this.issuesModel = issuesModel;
      this.bctDomainElementSelectionHolder = bctDomainElementSelectionHolder;
      this.bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts.class);
   }

   @Override
   public void init() {
      super.init();
      ListenerHandle.createReadableFor(this.issuesModel.getBctActionIssues(), this::updateBctActionIssues).readAndSubscribe();
   }

   @Override
   public void load() {
      super.load();
      this.issuesModel.startSubscriptions();
      this.model.getHideDeleteIssuesProperty().set(true);
   }

   private void updateBctActionIssues(List<BctIssue> issues) {
      this.problemDetailsProperty().errorList().clear();
      BctOperationStatus status = Optional.ofNullable(this.uiParticipantMixin.getBus().read(Status.INSTANCE))
         .map(BctStatusInfo::getOperationStatus)
         .orElse(BctOperationStatus.UNKNOWN_HW_STATUS);
      BctDomainElement selected = this.bctDomainElementSelectionHolder.selectedBctDomainElement.get();
      if (selected == BctDomainElement.WINTER_STORAGE && status == BctOperationStatus.DISCHARGE_ERROR
         || selected == BctDomainElement.CAPACITY_TEST && status == BctOperationStatus.MEASUREMENT_ERROR) {
         this.problemDetailsProperty().errorList().setAll(issues);
      }
   }

   @Override
   public void unload() {
      super.unload();
      this.issuesModel.stopSubscriptions();
      this.model.getHideDeleteIssuesProperty().set(false);
      this.uiParticipantMixin.unsubscribeAllFromDataPoint(Status.INSTANCE);
   }

   @Override
   public StringBinding headerOfIssuesTable() {
      return this.bctOverviewTexts.headerActionProblems();
   }

   @Override
   public void deleteIssues(List<Issue<?>> issues, Runnable onSuccess, Runnable onError) {
   }
}
