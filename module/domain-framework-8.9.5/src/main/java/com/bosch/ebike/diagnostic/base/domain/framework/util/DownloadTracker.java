package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.common.common.Tracker;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import java.util.List;

public class DownloadTracker {
   public SubscribableProgress trackDownloadPercentages(List<DownloadProgress> downloads, boolean completeOnAbort) {
      SubscribableProgress overallProgress = new SubscribableProgress();
      int downloadCount = downloads.size();
      Tracker<Integer> completedDownloadsTracker = new Tracker<>(0);
      downloads.forEach(progressForComponent -> {
         progressForComponent.subscribeAndReadProgress(p -> overallProgress.setProgress(this.recomputeDownloadPercentages(downloads)));
         progressForComponent.subscribeAndReadAborted(aborted -> {
            if (aborted != null) {
               overallProgress.setAbortedReason(aborted);
               if (completeOnAbort) {
                  progressForComponent.setCompleted(true);
               }
            }
         });
         progressForComponent.subscribeAndReadCompleted(hasBeenCompleted -> {
            if (Boolean.TRUE.equals(hasBeenCompleted)) {
               Integer newCount = completedDownloadsTracker.modifyAtomic(i -> i + 1);
               if (newCount == downloadCount) {
                  overallProgress.setCompleted(true);
               }
            }
         });
      });
      if (downloads.isEmpty()) {
         overallProgress.setProgress(1.0);
         overallProgress.setCompleted(true);
      }

      return overallProgress;
   }

   private double recomputeDownloadPercentages(List<DownloadProgress> downloads) {
      int numberOfComponents = downloads.size();
      return downloads.stream().mapToDouble(progress -> progress.getProgress() / numberOfComponents).sum();
   }
}
