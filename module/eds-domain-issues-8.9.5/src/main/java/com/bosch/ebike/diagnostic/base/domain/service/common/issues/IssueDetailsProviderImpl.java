package com.bosch.ebike.diagnostic.base.domain.service.common.issues;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.ArtifactRequest;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Events.IssuesVersionUpdated;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetIssues;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.fileversionupdate.IssueTextsFromJson;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssueMetaData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssueMetaData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ArtifactUtils;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileSystemArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.util.JsonUtils;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IssueDetailsProviderImpl implements IssueDetailsProvider {
   public static final String PLACE_HOLDER_UNKNOWN_ISSUE = "-";
   protected static final Logger LOGGER = LoggerFactory.getLogger(IssueDetailsProviderImpl.class);
   @Inject
   private Bus bus;
   @Inject
   private Settings settings;
   @Inject
   private SystemStateService systemStateService;
   private Semver issueTextsVersion = null;
   final LoadingCache<IssueTextsKey, IssueTextsFromJson> issueTextsFromJsonCache = CacheBuilder.newBuilder()
      .maximumSize(2L)
      .expireAfterAccess(120L, TimeUnit.SECONDS)
      .build(new CacheLoader<IssueTextsKey, IssueTextsFromJson>() {
         public IssueTextsFromJson load(@NotNull IssueTextsKey key) throws IOException {
            return IssueDetailsProviderImpl.this.loadIssuesJsonFile(key);
         }
      });

   @Override
   public BikeComponentIssue createBikeComponentIssue(Object roleIdentifier, BikeComponentIssueMetaData issueData) {
      ComponentIssueDetails issueDetails = this.loadIssueDetailsFromJson(roleIdentifier, issueData.getIssueId(), issueData.getBikeGeneration());
      return new BikeComponentIssue(issueData, issueDetails);
   }

   @Override
   public BctIssue createBctIssue(Object roleIdentifier, BctIssueMetaData issueData) {
      ComponentIssueDetails issueDetails = this.loadIssueDetailsFromJson(
         roleIdentifier, issueData.getIssueId(), issueData.getBikeGeneration(), issueData.getIssueArguments()
      );
      return new BctIssue(issueData, issueDetails);
   }

   @Override
   public BctIssue createBctIssue(BctIssueMetaData issueData) {
      return this.createBctIssue(this.systemStateService.getCurrentContextNow(), issueData);
   }

   @Override
   public Semver getIssueTextsVersion(Object roleIdentifier) throws ExecutionException {
      String locale = this.settings.get(Setting.Language).getLanguageTag();
      IssueTextsFromJson issueTextsFromJson = this.issueTextsFromJsonCache.get(new IssueTextsKey(locale, roleIdentifier, BikeGeneration.BES3));
      return new Semver(issueTextsFromJson.getVersion());
   }

   protected ComponentIssueDetails loadIssueDetailsFromJson(Object roleIdentifier, String issueId, BikeGeneration bikeGeneration, Object... issueArguments) {
      LOGGER.info("Loading details for issue id {}.", issueId);

      ComponentIssueDetails details;
      try {
         BdLanguage bdLanguage = this.settings.get(Setting.Language);
         IssueTextsFromJson issueTextsFromJson = this.issueTextsFromJsonCache
            .get(new IssueTextsKey(bdLanguage.getLanguageTag(), roleIdentifier, bikeGeneration));
         details = issueTextsFromJson.getIssues().get(issueId);
         if (details != null) {
            if (bikeGeneration == BikeGeneration.BES2) {
               details.setSeverity(Severity.ERROR);
               details.setIsAllowedToDelete(true);
               String name = details.getDescription();
               if (name.contains("<br />")) {
                  name = name.substring(0, name.indexOf("<br />"));
               }

               details.setName(name);
            }

            if (ArrayUtils.isNotEmpty(issueArguments)) {
               details = new ComponentIssueDetailsMessageFormatter(bdLanguage.getLocale(), issueArguments).apply(details);
            }
         }
      } catch (ExecutionException e) {
         LOGGER.error("Could not load issues json file: " + e.getMessage(), e);
         details = null;
      }

      if (details == null) {
         details = new ComponentIssueDetails();
         details.setName(issueId);
         details.setDescription("-");
         details.setIsAllowedToDelete(true);
         details.setMeasures("-");
         details.setSeverity(Severity.ERROR);
         LOGGER.warn("Unknown issue id {}: continue with placeholder details: {}", issueId, details);
      } else {
         LOGGER.info("Found for issue id {} information: {}", issueId, details);
      }

      return details;
   }

   protected IssueTextsFromJson loadIssuesJsonFile(IssueTextsKey key) throws IOException {
      ArtifactRequest artifactRequest = new ArtifactRequest(key.getLocale(), key.getRoleIdentifier(), key.getBikeGeneration(), false, onProgress -> {});
      Either<ErrorResult, FileSystemArtifact> artifactResult = this.bus.rpcSync(GetIssues.INSTANCE, artifactRequest);
      if (artifactResult.isLeft()) {
         this.updateIssueTextsVersion(null);
         throw new IOException("Could not get issues: " + artifactResult.getLeft());
      } else {
         Path issuesJsonFile = artifactResult.getRight().getPath();
         IssueTextsFromJson issueTexts = JsonUtils.jsonFileToObject(issuesJsonFile, IssueTextsFromJson.class);
         String versionString = issueTexts.getVersion() != null ? issueTexts.getVersion() : null;
         Semver version = versionString != null && !versionString.isEmpty() ? new Semver(versionString) : null;
         this.updateIssueTextsVersion(version);
         return issueTexts;
      }
   }

   protected void updateIssueTextsVersion(Semver version) {
      Semver prevVersion = this.issueTextsVersion;
      this.issueTextsVersion = version;
      if (0 != ArtifactUtils.compareVersion(prevVersion, version)) {
         this.bus.publish(IssuesVersionUpdated.INSTANCE, version);
      }
   }
}
