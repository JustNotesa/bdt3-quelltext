package com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.IssueMetaData;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.ReadableListChangeListenerHandle;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes2;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponentIdBes3;
import com.google.inject.Inject;
import java.util.List;

public class ProblemDiagnosticViewModel extends AbstractProblemViewModel {
   private ReadableListChangeListenerHandle<Issue<? extends IssueMetaData>> errorListener;

   @Inject
   public ProblemDiagnosticViewModel(BdPropertiesFactory propertiesFactory) {
      super(propertiesFactory);
   }

   @Override
   public void load() {
      super.load();
      this.errorListener = ListenerHandle.<Issue<? extends IssueMetaData>>createReadableFor(
            this.model.getIssues(), () -> this.problemDetailsProperty().errorList().setAll(this.model.getIssues())
         )
         .readAndSubscribe();
   }

   @Override
   public void unload() {
      super.unload();
      this.errorListener.unsubscribe();
   }

   public void setDiagnosticOverviewComponent(DiagnosticOverviewComponent overviewComponent) {
      if (overviewComponent.getIdObj() instanceof DiagnosticOverviewComponentIdBes3 wrapper && wrapper.getBase() instanceof Component component) {
         this.model.setComponent(overviewComponent);
         this.problemDetailsProperty().tableIdProperty().set(component.getBase().toString().replace("/", ""));
      } else if (overviewComponent.getIdObj() instanceof DiagnosticOverviewComponentIdBes2 wrapper) {
         this.model.setComponent(overviewComponent);
         this.problemDetailsProperty().tableIdProperty().set(wrapper.getBase().toString().replace("/", ""));
      }
   }

   @Override
   public void deleteIssues(List<Issue<?>> issues, Runnable onSuccess, Runnable onError) {
      this.model.deleteIssues(issues, onSuccess, onError);
   }
}
