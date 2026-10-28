package com.bosch.ebike.diagnostic.bdp.ui.bct.control.problem.bct;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.Issue;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctIssuesModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.problem.common.AbstractProblemViewModel;
import com.google.inject.Inject;
import java.util.List;

public class BctProblemViewModel extends AbstractProblemViewModel {
   @Inject
   private BctIssuesModel issuesModel;

   @Inject
   public BctProblemViewModel(BdPropertiesFactory propertiesFactory) {
      super(propertiesFactory);
   }

   @Override
   public void init() {
      ListenerHandle.createReadableFor(this.issuesModel.getIssues(), this::updateProblemDetailsIssues).readAndSubscribe();
   }

   @Override
   public void load() {
      super.load();
      this.issuesModel.startSubscriptions();
      this.issuesModel.loadIssues();
   }

   @Override
   public void unload() {
      this.issuesModel.stopSubscriptions();
      super.unload();
   }

   void updateProblemDetailsIssues(List<? extends Issue<?>> issues) {
      this.problemDetailsProperty().errorList().setAll(issues);
   }

   @Override
   public void deleteAllIssuesHandler(Runnable onSuccess, Runnable onError) {
      this.issuesModel.deleteIssues().handle(e -> onError.run(), s -> onSuccess.run());
   }

   @Override
   public void deleteIssues(List<Issue<?>> issues, Runnable onSuccess, Runnable onError) {
   }
}
