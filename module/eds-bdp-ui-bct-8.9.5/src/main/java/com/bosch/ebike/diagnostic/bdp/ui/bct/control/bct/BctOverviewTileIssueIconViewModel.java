package com.bosch.ebike.diagnostic.bdp.ui.bct.control.bct;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctIssuesModel;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ComponentUtils;
import com.google.inject.Inject;
import java.util.List;

public class BctOverviewTileIssueIconViewModel extends BctOverviewTileViewModel {
   @Inject
   private BctIssuesModel issuesModel;

   @Override
   public void init() {
      super.init();
      ListenerHandle.createReadableFor(this.issuesModel.getIssues(), this::updateIssuesIcons).readAndSubscribe();
   }

   @Override
   public void load() {
      super.load();
      this.issuesModel.startSubscriptions();
   }

   @Override
   public void unload() {
      this.issuesModel.stopSubscriptions();
   }

   void updateIssuesIcons(List<BctIssue> issues) {
      this.getComponentTileIconsVisibility().setIssueIconVisibilities(ComponentUtils.evaluateWorstIssueSeverity(issues));
   }
}
