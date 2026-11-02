package com.bosch.ebike.diagnostic.base.domain.service.common.issues;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssueMetaData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssueMetaData;
import com.vdurmont.semver4j.Semver;
import java.util.concurrent.ExecutionException;

public interface IssueDetailsProvider {
   BikeComponentIssue createBikeComponentIssue(Object roleIdentifier, BikeComponentIssueMetaData issueData);

   BctIssue createBctIssue(Object roleIdentifier, BctIssueMetaData issueData);

   BctIssue createBctIssue(BctIssueMetaData issueData);

   Semver getIssueTextsVersion(Object roleIdentifier) throws ExecutionException;
}
