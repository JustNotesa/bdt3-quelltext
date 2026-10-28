package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.version;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateResponseV2;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateResponseV2Bdp;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateResponseV2Issues;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateResponseV2IssuesPdfs;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateResponseV2IssuesTexts;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpUpdateResponseV2Manual;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.ArtifactRequest;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.LatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpBaseVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentIssueDetailsVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetIssueOverview;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetIssues;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetLatestBdpVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetLatestVersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetUserManual;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.IssueOverview;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Issues;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Temp;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.UserManual;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.IsLoggedIn;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.AccessToken;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ArtifactUtils;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileSystemArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.util.ResourceArtifact;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.base.domain.service.common.issues.IssueDetailsProvider;
import com.bosch.ebike.diagnostic.base.domain.service.version.CurrentBdpVersion;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.concurrent.Task;
import com.bosch.ebike.diagnostic.common.common.concurrent.TaskFactory;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.json.JsonMapper;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import com.vdurmont.semver4j.SemverException;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BdpUpdateService extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(BdpUpdateService.class);
   public static final String LATEST_VERSION_INFO_ARTIFACT_NAME = "latestVersionInfo";
   public static final String ISSUES_ARTIFACT_NAME = "issues";
   public static final String BES2_ISSUES_ARTIFACT_NAME = "BES2_issues";
   public static final String ISSUES_RESOURCE_FOLDER = "/issues";
   public static final String ISSUE_OVERVIEW_ARTIFACT_NAME = "IssueOverview";
   public static final String ISSUE_OVERVIEW_RESOURCE_FOLDER = "/issues";
   public static final String USER_MANUAL_ARTIFACT_NAME = "UserManual";
   public static final String USER_MANUAL_RESOURCE_FOLDER = "/manual";
   public static final Duration CHECK_FOR_UPDATE_PERIOD = Duration.of(24L, ChronoUnit.HOURS);
   public static final String COULD_NOT_FIND_ANY = "Could not find any ";
   public static final String COULD_NOT_GET_LATEST_VERSION_INFO = "Could not get latest version info: ";
   public static final String ROLE = ", role: ";
   public static final String WRONG_ROLE_IDENTIFIER_TYPE = "RoleIdentifier was not of type Context.";
   @Inject
   protected IssueDetailsProvider issueDetailsProvider;
   @Inject
   protected HttpHelper httpHelper;
   @Inject
   protected TaskFactory taskFactory;
   @Inject
   protected JsonMapper jsonMapper;
   @Inject
   protected SystemStateService systemStateService;
   protected int updateQueue = 0;
   protected Task<Boolean> updateTask;
   protected CompletableFuture<Either<ErrorResult, Boolean>> updateTaskResult;
   protected Task<Void> updateScheduleTask;
   private final BdpUpdateApiFacade updateApiFacade;
   protected BdpUpdateResponseV2 latestVersionInfo;
   protected ArtifactUtils latestVersionInfoUtils;
   protected ArtifactUtils issuesUtils;
   protected ArtifactUtils bes2IssuesUtils;
   protected ArtifactUtils issueOverviewUtils;
   protected ArtifactUtils userManualUtils;

   public static Function<Object, String> createRoleIdentifierMapping(String identifierIBD, String identifierOEM, String identifierSP, String identifierElse) {
      return o -> {
         if (o instanceof Context context) {
            if (context.equals(Context.OEM)) {
               return identifierOEM;
            }

            if (context.equals(Context.SP)) {
               return identifierSP;
            }

            if (context.equals(Context.IBD)) {
               return identifierIBD;
            }
         }

         return identifierElse;
      };
   }

   @Inject
   public BdpUpdateService(BdpUpdateApiFacade updateApiFacade) {
      super(BdpVersion.INSTANCE, List.of());
      this.updateApiFacade = updateApiFacade;
      this.updateTaskResult = null;
      this.latestVersionInfo = null;
      this.latestVersionInfoUtils = new ArtifactUtils(
         "latestVersionInfo", ArtifactUtils.NO_LOCALE_IDENTIFIER, ArtifactUtils.NO_ROLE_IDENTIFIER, ArtifactUtils.VERSION_IDENTIFIER_MAPPING, "json"
      );
      this.userManualUtils = new ArtifactUtils(
         "UserManual",
         ArtifactUtils.LOCALE_IDENTIFIER_MAPPING,
         createRoleIdentifierMapping("IBD", "OEM", "OEM", "IBD"),
         ArtifactUtils.VERSION_IDENTIFIER_MAPPING,
         "pdf"
      );
      this.issuesUtils = new ArtifactUtils(
         "issues",
         ArtifactUtils.LOCALE_IDENTIFIER_MAPPING,
         createRoleIdentifierMapping("IBD", "OEM", "SP", "IBD"),
         ArtifactUtils.VERSION_IDENTIFIER_MAPPING,
         "json"
      );
      this.bes2IssuesUtils = new ArtifactUtils(
         "BES2_issues",
         ArtifactUtils.LOCALE_IDENTIFIER_MAPPING,
         createRoleIdentifierMapping(null, null, null, null),
         ArtifactUtils.VERSION_IDENTIFIER_MAPPING,
         "json"
      );
      this.issueOverviewUtils = new ArtifactUtils(
         "IssueOverview",
         ArtifactUtils.LOCALE_IDENTIFIER_MAPPING,
         createRoleIdentifierMapping("IBD", "OEM", "SP", "IBD"),
         ArtifactUtils.VERSION_IDENTIFIER_MAPPING,
         "pdf"
      );
   }

   @Override
   protected void doInit() {
      this.registerMethod(GetCurrentBdpVersion.INSTANCE, this::getCurrentBdpVersion);
      this.registerMethod(GetCurrentBdpBaseVersion.INSTANCE, this::getCurrentBdpBaseVersion);
      this.registerMethod(GetCurrentIssueDetailsVersion.INSTANCE, this::getCurrentIssueDetailsVersion);
      this.registerMethod(GetLatestBdpVersionInfo.INSTANCE, this::getLatestBdpVersionInfo);
      this.registerMethod(GetLatestVersionInfo.INSTANCE, this::getLatestVersionInfo);
      this.registerMethod(GetIssues.INSTANCE, this::getIssues);
      this.registerMethod(GetIssueOverview.INSTANCE, this::getIssueOverview);
      this.registerMethod(GetUserManual.INSTANCE, this::getUserManual);
      this.activateAutoUpdateOfArtifactsTriggers();
   }

   protected <T> Either<ErrorResult, T> error(String errorMsg) {
      return Either.left(new ErrorMessage(errorMsg));
   }

   protected Either<ErrorResult, BdpUpdateResponseV2> updateLatestVersionInfo() {
      BdpUpdateApiFacade.BdpVersionInfoResult versionInfoFromCloud = this.updateApiFacade.getLatestVersionInfo();
      if (versionInfoFromCloud instanceof BdpUpdateApiFacade.BdpVersionInfoSuccess) {
         this.latestVersionInfo = ((BdpUpdateApiFacade.BdpVersionInfoSuccess)versionInfoFromCloud).getVersionInfo();
         return Either.right(this.latestVersionInfo);
      } else {
         return Either.left(new ErrorResult());
      }
   }

   protected Either<ErrorResult, BdpUpdateResponseV2> getLatestVersionInfo(boolean tryToUpdate) {
      if (tryToUpdate) {
         this.updateLatestVersionInfo().observeLeft(errorResult -> LOGGER.warn(errorResult.toString()));
      }

      return this.latestVersionInfo == null ? this.error("No latest version info available") : Either.right(this.latestVersionInfo);
   }

   protected Either<ErrorResult, Path> resolveTemporaryFile(@Nullable Path filePath) {
      return filePath == null ? this.error("file path is null") : this.bus.rpcSync(Temp.INSTANCE).andThen(fp -> {
         try {
            return Either.right(Files.createTempFile(fp, filePath.getFileName() + "_", ""));
         } catch (IOException e) {
            LOGGER.error("Error creating temp file", e);
            return Either.left(new ExceptionThrown(e));
         }
      });
   }

   protected CompletableFuture<Either<ErrorResult, FileSystemArtifact>> startArtifactDownload(
      @NotNull URI updateLink, @Nullable DoubleConsumer onDownloadProgress, @NotNull FileSystemArtifact targetArtifact
   ) {
      CompletableFuture<Either<ErrorResult, FileSystemArtifact>> completableFuture = new CompletableFuture<>();
      AccessToken accessToken = this.bus
         .read(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Authentication.DataPoints.AccessToken.INSTANCE);
      this.resolveTemporaryFile(targetArtifact.getPath())
         .handle(
            errorResult -> completableFuture.complete(Either.left(errorResult)), tmpPath -> this.httpHelper.downloadFileAsync(updateLink, 0L, tmpPath, () -> {
               try {
                  Files.move(tmpPath, targetArtifact.getPath(), StandardCopyOption.REPLACE_EXISTING);
                  completableFuture.complete(Either.right(targetArtifact));
               } catch (Exception e) {
                  completableFuture.complete(this.error("Could not move artifact file to target destination: " + e.getMessage()));
                  this.deleteFile(tmpPath);
               }
            }, e -> completableFuture.complete(this.error(e.toString())), onDownloadProgress, accessToken)
         );
      return completableFuture;
   }

   private void deleteFile(Path tmpPath) {
      boolean deletionSuccessful = false;

      try {
         deletionSuccessful = Files.deleteIfExists(tmpPath);
      } catch (IOException ex) {
         LOGGER.error("Could not delete temp file at {}: ", tmpPath, ex);
      }

      if (!deletionSuccessful) {
         LOGGER.error("Could not delete temp file at {}", tmpPath);
      }
   }

   protected Either<ErrorResult, FileSystemArtifact> downloadArtifact(
      @NotNull URI updateLink, @Nullable DoubleConsumer onDownloadProgress, @NotNull FileSystemArtifact targetArtifact
   ) {
      CompletableFuture<Either<ErrorResult, FileSystemArtifact>> completableFuture = this.startArtifactDownload(updateLink, onDownloadProgress, targetArtifact);

      try {
         Either<ErrorResult, FileSystemArtifact> downloadResult = completableFuture.get();
         return downloadResult.isLeft() ? this.error(downloadResult.getLeft() + "") : Either.right(downloadResult.getRight());
      } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
         return this.error(e.getMessage());
      } catch (Exception e) {
         return this.error(e.getMessage());
      }
   }

   private Either<ErrorResult, FileSystemArtifact> downloadArtifact(
      @NotNull String artifactNamePrefix,
      @NotNull Supplier<Either<ErrorResult, URI>> targetDownloadLinkSupplier,
      @Nullable DoubleConsumer onProgress,
      @NotNull FileSystemArtifact targetArtifact
   ) {
      return targetDownloadLinkSupplier.get()
         .andThen(
            downloadLink -> {
               LOGGER.info("Update version ({}) available for {} artifact", targetArtifact.getVersion(), artifactNamePrefix);
               return this.downloadArtifact(downloadLink, onProgress, targetArtifact)
                  .observeLeft(error -> LOGGER.warn("Could not update {} artifact to version {}: {}", artifactNamePrefix, targetArtifact.getVersion(), error))
                  .observeRight(
                     artifact -> LOGGER.info(
                        "Update of {} artifact to version {} was successful: {}", artifactNamePrefix, targetArtifact.getVersion(), artifact.getPath()
                     )
                  );
            }
         );
   }

   protected Either<ErrorResult, FileSystemArtifact> getExplicitArtifact(
      @NotNull Path directory,
      @NotNull ArtifactUtils artifactUtils,
      @Nullable String locale,
      @Nullable Context context,
      @Nullable Semver targetVersion,
      boolean updatesAllowed,
      @NotNull Supplier<Either<ErrorResult, URI>> targetDownloadLinkSupplier,
      @Nullable DoubleConsumer onProgress
   ) {
      FileSystemArtifact targetArtifact = artifactUtils.resolveFileSystemArtifact(directory, locale, context, targetVersion);
      if (Files.exists(targetArtifact.getPath())) {
         artifactUtils.tryToDeleteAllVersionsOtherThan(targetArtifact);
         return Either.right(targetArtifact);
      } else {
         return updatesAllowed
            ? this.downloadArtifact(artifactUtils.getNamePrefix(), targetDownloadLinkSupplier, onProgress, targetArtifact)
            : this.error("No permission to update");
      }
   }

   protected synchronized Either<ErrorResult, FileSystemArtifact> getFileSystemArtifact(
      @NotNull ArtifactUtils artifactUtils,
      @Nullable String locale,
      @Nullable Context context,
      @NotNull Methods<Path> directoryAddress,
      @NotNull Supplier<Either<ErrorResult, Semver>> targetVersionSupplier,
      boolean updatesAllowed,
      @NotNull Supplier<Either<ErrorResult, URI>> targetDownloadLinkSupplier,
      @Nullable DoubleConsumer onProgress,
      @Nullable String fallbackResourceFolder
   ) {
      String namePrefix = artifactUtils.getNamePrefix();
      return this.bus
         .rpcSync(directoryAddress)
         .andThen(
            directory -> targetVersionSupplier.get()
               .<FileSystemArtifact>andThen(
                  targetVersion -> this.getExplicitArtifact(
                     directory, artifactUtils, locale, context, targetVersion, updatesAllowed, targetDownloadLinkSupplier, onProgress
                  )
               )
               .orElseTry(() -> this.getLatestFileSystemArtifact(directory, artifactUtils, locale, context))
               .andThen(this::verifyJsonStructure)
               .orElseTry(
                  () -> this.getLatestResourceArtifact(fallbackResourceFolder, artifactUtils, locale, context)
                     .andThen(resourceArtifact -> resourceArtifact.copyToFileSystem(directory, false))
               )
         )
         .observeLeft(EitherUtils.log(LOGGER, "Could not find any " + namePrefix + " artifact version"))
         .orElseTry(() -> this.error("Could not find any " + namePrefix + " artifact version"));
   }

   protected Either<ErrorResult, FileSystemArtifact> verifyJsonStructure(FileSystemArtifact latestArtifact) {
      if (latestArtifact.getPath().toString().endsWith("json")) {
         try (JsonParser jsonParser = this.jsonMapper.createParser(latestArtifact.getPath().toFile())) {
            TreeNode parseResult = jsonParser.getCodec().readTree(jsonParser);

            while (parseResult != null) {
               parseResult = jsonParser.getCodec().readTree(jsonParser);
            }

            return Either.right(latestArtifact);
         } catch (JsonParseException jsonParseException) {
            try {
               Files.deleteIfExists(latestArtifact.getPath());
            } catch (IOException ioException) {
               LOGGER.warn("Could not delete json file with invalid structure.");
            }

            return this.error("Could not deserialize json file: " + jsonParseException.getMessage());
         } catch (IOException ioException) {
            return this.error("Could not read json file: " + ioException.getMessage());
         }
      } else {
         return Either.right(latestArtifact);
      }
   }

   private Either<ErrorResult, ResourceArtifact> getLatestResourceArtifact(
      @Nullable String resourceFolder, @NotNull ArtifactUtils artifactUtils, @Nullable String locale, @Nullable Context context
   ) {
      String namePrefix = artifactUtils.getNamePrefix();
      if (resourceFolder != null) {
         ResourceArtifact resourceArtifact = artifactUtils.findLatestResourceVersion(resourceFolder, locale, context);
         if (resourceArtifact != null) {
            return Either.right(resourceArtifact);
         }
      }

      return this.error("Could not find any " + namePrefix + " artifact version in resource folder '" + resourceFolder + "'");
   }

   private Either<ErrorResult, FileSystemArtifact> getLatestFileSystemArtifact(
      @Nullable Path finalDirectory, @NotNull ArtifactUtils artifactUtils, @Nullable String locale, @Nullable Context context
   ) {
      String namePrefix = artifactUtils.getNamePrefix();
      if (finalDirectory != null) {
         FileSystemArtifact latestArtifact = artifactUtils.findLatestFileSystemVersion(finalDirectory, locale, context);
         if (latestArtifact != null) {
            artifactUtils.tryToDeleteAllVersionsOtherThan(latestArtifact);
            return Either.right(latestArtifact);
         }
      }

      return this.error("Could not find any " + namePrefix + " artifact version in file system directory '" + finalDirectory + "'");
   }

   Either<ErrorResult, Boolean> minBdpVersionConstraintIsMet(@Nullable String minBdpVersionValue) {
      if (minBdpVersionValue != null) {
         Either<ErrorResult, Semver> bdpVersionResult = this.getCurrentBdpVersion(Unit.INSTANCE);
         if (!bdpVersionResult.isLeft() && bdpVersionResult.getRight() != null) {
            Semver bdpVersion = bdpVersionResult.getRight();

            try {
               Semver minBdpVersion = new Semver(minBdpVersionValue);
               return Either.right(-1 < ArtifactUtils.compareVersion(bdpVersion, minBdpVersion));
            } catch (SemverException e) {
               return Either.left(new ExceptionThrown(e));
            }
         } else {
            return this.error("Cannot verify BDP version matches min BDP version for artifact update");
         }
      } else {
         return Either.right(true);
      }
   }

   Either<ErrorResult, Semver> getIssuesTargetVersion() {
      Either<ErrorResult, BdpUpdateResponseV2> versionInfoResult = this.getLatestVersionInfo(false);
      if (versionInfoResult.isLeft()) {
         return this.error(versionInfoResult.getLeft() + "");
      }

      BdpUpdateResponseV2Issues latestIssues = versionInfoResult.getRight().getIssues();
      String targetVersionValue = latestIssues != null ? latestIssues.getVersion() : null;
      if (targetVersionValue == null) {
         return this.error("No target version available for issues artifact");
      }

      String minBdpVersionValue = latestIssues.getMinBdpVersion();
      Either<ErrorResult, Boolean> minBdpVersionConstraintIsMeetResult = this.minBdpVersionConstraintIsMet(minBdpVersionValue);
      if (minBdpVersionConstraintIsMeetResult.isLeft()) {
         return Either.left(minBdpVersionConstraintIsMeetResult.getLeft());
      }

      if (!minBdpVersionConstraintIsMeetResult.getRight()) {
         return this.error("BDP version does not meet minimum BDP version constraint of available issues update");
      }

      try {
         return Either.right(new Semver(targetVersionValue));
      } catch (SemverException e) {
         return this.error("Invalid target version for issues artifact: " + targetVersionValue);
      }
   }

   Either<ErrorResult, URI> getIssuesTargetDownloadLink(String locale, Context context) {
      Either<ErrorResult, BdpUpdateResponseV2> versionInfoResult = this.getLatestVersionInfo(false);
      if (versionInfoResult.isLeft()) {
         return this.error("Could not get latest version info: " + versionInfoResult.getLeft());
      }

      URI downloadLink = null;
      BdpUpdateResponseV2 versionInfo = versionInfoResult.getRight();
      if (context != null && versionInfo.getIssues() != null && versionInfo.getIssues().getTexts() != null) {
         BdpUpdateResponseV2IssuesTexts texts = versionInfo.getIssues().getTexts();
         if (context.equals(Context.IBD) && texts.getIbd() != null) {
            downloadLink = texts.getIbd().get(locale);
         } else if (context.equals(Context.OEM) && texts.getOem() != null) {
            downloadLink = texts.getOem().get(locale);
         } else if (context.equals(Context.SP) && texts.getSp() != null) {
            downloadLink = texts.getSp().get(locale);
         }
      }

      return downloadLink == null
         ? this.error("No issues download link available (locale: " + locale + ", role: " + context + ")")
         : Either.right(downloadLink);
   }

   protected Either<ErrorResult, FileSystemArtifact> getIssues(@NotNull ArtifactRequest artifactRequest) {
      String locale = artifactRequest.getLocale();
      BikeGeneration bikeGeneration = artifactRequest.getBikeGeneration();
      if (artifactRequest.getRoleIdentifier() instanceof Context context) {
         boolean tryToUpdate = artifactRequest.getUpdatesAllowed();
         return this.getFileSystemArtifact(
            bikeGeneration == BikeGeneration.BES2 ? this.bes2IssuesUtils : this.issuesUtils,
            locale,
            context,
            Issues.INSTANCE,
            this::getIssuesTargetVersion,
            tryToUpdate,
            () -> this.getIssuesTargetDownloadLink(locale, context),
            artifactRequest.getOnProgress(),
            "/issues"
         );
      } else {
         return this.error("RoleIdentifier was not of type Context.");
      }
   }

   Either<ErrorResult, Semver> getIssueOverviewTargetVersion() {
      return this.getIssuesTargetVersion();
   }

   Either<ErrorResult, URI> getIssueOverviewTargetDownloadLink(@Nullable String locale, @Nullable Context context) {
      Either<ErrorResult, BdpUpdateResponseV2> versionInfoResult = this.getLatestVersionInfo(false);
      if (versionInfoResult.isLeft()) {
         return this.error("Could not get latest version info: " + versionInfoResult.getLeft());
      }

      URI downloadLink = null;
      BdpUpdateResponseV2 versionInfo = versionInfoResult.getRight();
      if (locale != null && context != null && versionInfo.getIssues() != null && versionInfo.getIssues().getPdfs() != null) {
         BdpUpdateResponseV2IssuesPdfs pdfs = versionInfo.getIssues().getPdfs();
         if (context.equals(Context.IBD) && pdfs.getIbd() != null) {
            downloadLink = pdfs.getIbd().get(locale);
         } else if (context.equals(Context.OEM) && pdfs.getOem() != null) {
            downloadLink = pdfs.getOem().get(locale);
         } else if (context.equals(Context.SP) && pdfs.getSp() != null) {
            downloadLink = pdfs.getSp().get(locale);
         }
      }

      return downloadLink == null
         ? this.error("No issue overview download link available (locale: " + locale + ", role: " + context + ")")
         : Either.right(downloadLink);
   }

   protected Either<ErrorResult, FileSystemArtifact> getIssueOverview(@NotNull ArtifactRequest artifactRequest) {
      String locale = artifactRequest.getLocale();
      if (artifactRequest.getRoleIdentifier() instanceof Context context) {
         boolean tryToUpdate = artifactRequest.getUpdatesAllowed();
         return this.getFileSystemArtifact(
            this.issueOverviewUtils,
            locale,
            context,
            IssueOverview.INSTANCE,
            this::getIssueOverviewTargetVersion,
            tryToUpdate,
            () -> this.getIssueOverviewTargetDownloadLink(locale, context),
            artifactRequest.getOnProgress(),
            "/issues"
         );
      } else {
         return this.error("RoleIdentifier was not of type Context.");
      }
   }

   Either<ErrorResult, Semver> getUserManualTargetVersion() {
      Either<ErrorResult, BdpUpdateResponseV2> versionInfoResult = this.getLatestVersionInfo(false);
      if (versionInfoResult.isLeft()) {
         return this.error(versionInfoResult.getLeft() + "");
      }

      BdpUpdateResponseV2Manual latestManual = versionInfoResult.getRight().getManual();
      String targetVersionValue = latestManual != null ? latestManual.getVersion() : null;
      if (targetVersionValue == null) {
         return this.error("No target version available for user manual artifact");
      }

      String minBdpVersionValue = latestManual.getMinBdpVersion();
      Either<ErrorResult, Boolean> minBdpVersionConstraintIsMeetResult = this.minBdpVersionConstraintIsMet(minBdpVersionValue);
      if (minBdpVersionConstraintIsMeetResult.isLeft()) {
         return Either.left(minBdpVersionConstraintIsMeetResult.getLeft());
      }

      if (!minBdpVersionConstraintIsMeetResult.getRight()) {
         return this.error("BDP version does not meet minimum BDP version constraint of available user manual update");
      }

      try {
         return Either.right(new Semver(targetVersionValue));
      } catch (SemverException e) {
         return this.error("Invalid target version for user manual artifact: " + targetVersionValue);
      }
   }

   Either<ErrorResult, URI> getUserManualTargetDownloadLink(@Nullable String locale, @Nullable Context context) {
      Either<ErrorResult, BdpUpdateResponseV2> versionInfoResult = this.getLatestVersionInfo(false);
      if (versionInfoResult.isLeft()) {
         return this.error("Could not get latest version info: " + versionInfoResult.getLeft());
      }

      URI downloadLink = null;
      BdpUpdateResponseV2 versionInfo = versionInfoResult.getRight();
      if (locale != null && context != null && versionInfo.getManual() != null) {
         BdpUpdateResponseV2Manual manual = versionInfo.getManual();
         if (context.equals(Context.IBD) && manual.getIbd() != null) {
            downloadLink = manual.getIbd().get(locale);
         } else if ((context.equals(Context.SP) || context.equals(Context.OEM)) && manual.getOem() != null) {
            downloadLink = manual.getOem().get(locale);
         }
      }

      return downloadLink == null
         ? this.error("No user manual download link available (locale: " + locale + ", role: " + context + ")")
         : Either.right(downloadLink);
   }

   protected Either<ErrorResult, FileSystemArtifact> getUserManual(@NotNull ArtifactRequest artifactRequest) {
      String locale = artifactRequest.getLocale();
      if (artifactRequest.getRoleIdentifier() instanceof Context context) {
         boolean tryToUpdate = artifactRequest.getUpdatesAllowed();
         return this.getFileSystemArtifact(
            this.userManualUtils,
            locale,
            context,
            UserManual.INSTANCE,
            this::getUserManualTargetVersion,
            tryToUpdate,
            () -> this.getUserManualTargetDownloadLink(locale, context),
            artifactRequest.getOnProgress(),
            "/manual"
         );
      } else {
         return this.error("RoleIdentifier was not of type Context.");
      }
   }

   protected void updateIssuesSync(String locale, Context context) {
      ArtifactRequest autoUpdateRequest = new ArtifactRequest(locale, context, BikeGeneration.BES3, true, progress -> {});
      Either<ErrorResult, FileSystemArtifact> issuesResult = this.getIssues(autoUpdateRequest);
      if (issuesResult.isLeft()) {
         LOGGER.error("Could not update issue texts: " + issuesResult.getLeft());
      } else {
         LOGGER.debug("Issue texts are up-to-date: " + issuesResult.getRight());
      }
   }

   protected void updateIssueOverviewSync(String locale, Context context) {
      ArtifactRequest autoUpdateRequest = new ArtifactRequest(locale, context, BikeGeneration.BES3, true, progress -> {});
      Either<ErrorResult, FileSystemArtifact> issueOverviewResult = this.getIssueOverview(autoUpdateRequest);
      if (issueOverviewResult.isLeft()) {
         LOGGER.error("Could not update issue overview: " + issueOverviewResult.getLeft());
      } else {
         LOGGER.debug("Issue overview is up-to-date: " + issueOverviewResult.getRight());
      }
   }

   protected void updateUserManualSync(String locale, Context context) {
      ArtifactRequest autoUpdateRequest = new ArtifactRequest(locale, context, BikeGeneration.BES3, true, progress -> {});
      Either<ErrorResult, FileSystemArtifact> userManualResult = this.getUserManual(autoUpdateRequest);
      if (userManualResult.isLeft()) {
         LOGGER.error("Could not update user manual: " + userManualResult.getLeft());
      } else {
         LOGGER.debug("User manual is up-to-date: " + userManualResult.getRight());
      }
   }

   protected Boolean updateArtifactsSync() {
      Context context = this.systemStateService.getCurrentContextNow();
      Boolean isLoggedIn = this.bus.read(IsLoggedIn.INSTANCE);
      if (!Boolean.TRUE.equals(isLoggedIn)) {
         return false;
      }

      this.updateLatestVersionInfo();

      for (BdLanguage language : BdLanguage.values()) {
         this.updateIssuesSync(language.getLocale().getLanguage(), context);
         this.updateUserManualSync(language.getLocale().getLanguage(), context);
      }

      for (DtcOverviewFileLanguage language : DtcOverviewFileLanguage.values()) {
         this.updateIssueOverviewSync(language.getLocale().getLanguage(), context);
      }

      return true;
   }

   protected synchronized CompletableFuture<Either<ErrorResult, Boolean>> updateArtifactsAsync() {
      boolean isLoggedIn = Boolean.TRUE.equals(this.bus.read(IsLoggedIn.INSTANCE));
      if (isLoggedIn) {
         if (this.updateTaskResult == null) {
            LOGGER.trace("Start update of artifacts in background");
            CompletableFuture<Either<ErrorResult, Boolean>> future = new CompletableFuture<>();
            this.updateTaskResult = future;
            this.updateTask = this.taskFactory.create().backgroundCompute(this::updateArtifactsSync).onDone((result, error) -> {
               synchronized (this) {
                  if (error instanceof InterruptedException) {
                     future.complete(Either.left(new Interrupted("update of artifacts interrupted")));
                  } else if (error != null) {
                     future.complete(Either.left(new ExceptionThrown(error)));
                  } else {
                     future.complete(Either.right(result));
                  }

                  this.updateTaskResult = null;
                  if (0 < this.updateQueue) {
                     this.updateQueue--;
                     this.updateArtifactsAsync();
                  } else {
                     this.scheduleNextUpdate(CHECK_FOR_UPDATE_PERIOD);
                  }
               }
            }).execute();
         } else {
            LOGGER.trace("Update of artifacts is already performed in background -> next update postponed subsequently");
            this.updateQueue++;
         }
      }

      return this.updateTaskResult;
   }

   protected synchronized void cancelUpdateTask() {
      if (this.updateTask != null) {
         this.updateTask.cancelNow();
         this.updateTask = null;
      }

      this.cancelUpdateScheduleTask();
   }

   protected synchronized void scheduleNextUpdate(Duration initialDelay) {
      this.cancelUpdateScheduleTask();
      LOGGER.info("Schedule new artifact update in {}", initialDelay);
      this.updateScheduleTask = this.taskFactory
         .create(this::updateArtifactsAsync)
         .executeWithDelay(initialDelay.toMillis())
         .onDone((result, error) -> this.updateScheduleTask = null);
   }

   protected synchronized void cancelUpdateScheduleTask() {
      if (this.updateScheduleTask != null) {
         this.updateScheduleTask.cancelNow();
         this.updateScheduleTask = null;
      }
   }

   @Override
   public void shutdown() {
      this.cancelUpdateTask();
   }

   protected void activateAutoUpdateOfArtifactsTriggers() {
      LOGGER.info("Checking for silent update of issue texts, ...");
      // Bytecode: subscribeToDataPoint(DataPoint, Consumer) - expliziter Cast, da die Lambda sonst mehrdeutig ist
      this.subscribeToDataPoint(CurrentRole.INSTANCE, (Consumer<RoleType>) role -> this.updateArtifactsAsync());
      this.subscribeToDataPoint(IsLoggedIn.INSTANCE, (Consumer<Boolean>) isLoggedIn -> this.updateArtifactsAsync());
   }

   protected Either<ErrorResult, Semver> getCurrentBdpVersion(Unit u) {
      return this.getCurrentBdpVersion(Boolean.FALSE);
   }

   protected Either<ErrorResult, Semver> getCurrentBdpBaseVersion(Unit u) {
      return this.getCurrentBdpVersion(Boolean.TRUE);
   }

   protected Either<ErrorResult, Semver> getCurrentBdpVersion(boolean trimComplete) {
      String currentVersion = this.getTrimmedBDPversion(trimComplete);
      Semver semVer = new Semver(currentVersion);
      LOGGER.debug("Current BDP version determined: {}", semVer);
      return Either.right(semVer);
   }

   protected Either<ErrorResult, Semver> getCurrentIssueDetailsVersion(Unit u) {
      try {
         Semver currentVersion = this.issueDetailsProvider.getIssueTextsVersion(this.systemStateService.getCurrentContextNow());
         LOGGER.debug("Current issue text version determined: {}", currentVersion);
         return Either.right(currentVersion);
      } catch (ExecutionException e) {
         LOGGER.error("Could not read issues file to determine version: {}", e.getMessage());
         return Either.left(new ExceptionThrown(e));
      }
   }

   private String getTrimmedBDPversion(boolean trimmComplete) {
      String result = CurrentBdpVersion.getBdpVersion().replaceFirst("^\\D+", "");
      return this.trimVersion(result, trimmComplete);
   }

   private String trimVersion(String versionString, boolean trimComplete) {
      if (versionString.contains("-")) {
         return trimComplete ? versionString.substring(0, versionString.indexOf("-")) : versionString.substring(0, versionString.lastIndexOf("-"));
      } else {
         return versionString;
      }
   }

   public Either<ErrorResult, LatestBdpVersionInfo> getLatestBdpVersionInfo(Unit u) {
      return this.getLatestVersionInfo(true)
         .observeLeft(EitherUtils.log(LOGGER, "Could not get latest BDP version info"))
         .andThen(
            latestVersionInfoResult -> this.getCurrentBdpBaseVersion(Unit.INSTANCE)
               .mapRight(
                  currentVersion -> {
                     BdpUpdateResponseV2Bdp bdpInfo = latestVersionInfoResult.getBdp();
                     Semver latestVersion = new Semver(this.trimVersion(bdpInfo.getVersion(), false));
                     return new LatestBdpVersionInfo(
                        currentVersion, latestVersion, bdpInfo.getDownloadUrl(), bdpInfo.getDownloadSize().longValue(), bdpInfo.getReleaseNotes()
                     );
                  }
               )
         );
   }
}
