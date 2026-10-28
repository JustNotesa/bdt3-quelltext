package com.bosch.ebike.diagnostic.base.domain.obc.service.obc.container;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit.DriveUnitDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ReleaseInformationLegacy;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Errors.DownloadError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Errors.HttpError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Methods.DownloadLatestAssistModes;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Methods.DownloadLatestFirmwares;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Methods.GetLatestFirmwareVersions;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IndividualBikeUpdateContainer.Methods.GetReleaseInformation;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.ExternalSystemUrl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data.BduApplication;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.DownloadProgress;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.IbdVersionInfoBes3;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.SimpleDownloadArtifact;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.VersionInfo;
import com.bosch.ebike.diagnostic.base.domain.framework.util.CollectionUtils;
import com.bosch.ebike.diagnostic.base.domain.obc.service.http.HttpHelper;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.api.ObcConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.ApiConfiguration;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.base.HttpServiceLegacy;
import com.bosch.ebike.diagnostic.base.domain.obc.service.obc.ibdupdate.IbdUpdateFacade;
import com.bosch.ebike.diagnostic.common.bus.WritableDataPoint;
import com.bosch.ebike.diagnostic.common.common.CommonFileSystem;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.obc.client.apiPackage.IndividualBikeUpdateApi;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ClientException;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.Response;
import com.bosch.ebike.diagnostic.communication.obc.client.invokerPackage.infrastructure.ServerException;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.BikeCategory;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.Client;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequest;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplications;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplicationsAssistModes;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplicationsGear;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplicationsProduct;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestApplicationsSpeed;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetIbdRequestComponents;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponse;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.UpdateSetsResponseData;
import com.bosch.ebike.diagnostic.communication.obc.client.modelPackage.Client.Type;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Pair;
import kotlin.Triple;
import org.apache.commons.lang3.EnumUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class IndividualBikeUpdateContainerService extends HttpServiceLegacy {
   private static final Logger LOGGER = LoggerFactory.getLogger(IndividualBikeUpdateContainerService.class);
   private static final UUID FALLBACK_UUID = UUID.fromString("00000000-0000-0000-0000-000000000000");
   public static final String DUMMY_DOWNLOAD_URL = "https://fota.internetkurort.de/bdu/bdu-3600-hw1.0.0-bl1.0.0-sw1.0.0.img";
   @Inject
   protected ObcConfiguration config;
   protected IndividualBikeUpdateApi api;
   @Inject
   private Settings settings;
   @Inject
   private CommonFileSystem commonFileSystem;
   private final HttpHelper httpHelper;
   private UUID updateSessionId;
   private UUID lastUpdateSetId;
   private UUID lastBikeId = FALLBACK_UUID;
   private String lastValidBrandId;

   @Inject
   public IndividualBikeUpdateContainerService(HttpHelper httpHelper) {
      super(IndividualBikeUpdateContainer.INSTANCE, List.of(), ExternalSystemUrl.OBC_BASEPATH);
      this.httpHelper = httpHelper;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerMethod(GetLatestFirmwareVersions.INSTANCE, this::getLatestFirmwareVersions);
      this.registerMethod(GetReleaseInformation.INSTANCE, this::getReleaseInformation);
      this.registerMethodWrapped(DownloadLatestFirmwares.INSTANCE, this::downloadLatestFirmwares);
      this.registerMethodWrapped(DownloadLatestAssistModes.INSTANCE, this::getDriveUnitAssistModesDownloadsRaw);
   }

   protected UpdateSetIbdRequestComponents toIbdBodyComponents(Component c) {
      List<String> missingInfos = new ArrayList<>();
      String productCode = this.bus.read(c.getDataPoints().getProductCode());
      if (productCode == null) {
         missingInfos.add("product code");
      }

      String partNumber = this.bus.read(c.getDataPoints().getPartNumber());
      String serialNumber = this.bus.read(c.getDataPoints().getSerialNumber());
      if (serialNumber == null) {
         missingInfos.add("serial number");
      }

      Semver swVersion = this.bus.read(c.getDataPoints().getSoftwareVersion());
      if (swVersion == null) {
         missingInfos.add("software version");
      }

      Semver hwVersion = this.determineHardwareVersion(c);
      Semver hwSwVersion = this.bus.read(c.getDataPoints().getHardwareSoftwareVersion());
      if (hwSwVersion == null) {
         missingInfos.add("hardware software version");
      }

      Semver blSwVersion = this.bus.read(c.getDataPoints().getBootloaderSoftwareVersion());
      if (blSwVersion == null) {
         missingInfos.add("bootloader software version");
      }

      if (!missingInfos.isEmpty()) {
         String infos = String.join(", ", missingInfos);
         LOGGER.error(
            "Unable to request update information for {} because of the following missing information details: {}", c.getClass().getSimpleName(), infos
         );
         return null;
      } else {
         assert swVersion != null;
         assert hwSwVersion != null;
         assert blSwVersion != null;
         return new UpdateSetIbdRequestComponents(
            productCode, swVersion.toString(), hwSwVersion.toString(), blSwVersion.toString(), partNumber, serialNumber, hwVersion.toString()
         );
      }
   }

   protected Semver determineHardwareVersion(Component c) {
      Semver hwVersion = this.bus.read(c.getDataPoints().getHardwareVersion());
      if (hwVersion == null) {
         LOGGER.warn("hardware version not set for {}, will use dummy one", c);
         hwVersion = new Semver("0.0.0");
      }

      Semver minimumVersionAcceptedByObc = new Semver("0.1.0");
      hwVersion = hwVersion.withClearedSuffixAndBuild();
      return hwVersion.compareTo(minimumVersionAcceptedByObc) > 0 ? hwVersion : minimumVersionAcceptedByObc;
   }

   public Either<ErrorResult, UpdateSetsResponseData> getLatestFirmwareVersions(Pair<? extends Set<Component>, ? extends UUID> componentsAndId) {
      UUID bikeId = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());
      if (bikeId == null) {
         LOGGER.warn("Missing bike ID information; will check for updates using dummy one.");
      }

      Set<Component> forComponents = (Set<Component>)componentsAndId.getFirst();
      UUID updateSetId = componentsAndId.getSecond();
      UpdateSetIbdRequest body = this.getUpdateSetIbdRequestBody(forComponents);

      try {
         List<UpdateSetsResponseData> updateSetsResponseData = this.getUpdateSetsIbdSync(bikeId, body).getData();
         Comparator<UpdateSetsResponseData> fromDate = Comparator.comparing(d -> d.getAttributes().getReleaseStateChangedAt());
         Comparator<UpdateSetsResponseData> newFirst = fromDate.reversed().thenComparing(d -> d.getAttributes().getName());
         Either<ErrorResult, UpdateSetsResponseData> result = updateSetsResponseData.stream()
            .filter(it -> updateSetId == null || updateSetId.compareTo(it.getId()) == 0)
            .sorted(newFirst)
            .findFirst()
            // Typargument explizit: sonst wird LEFT hier zu Object inferiert
            .<Either<ErrorResult, UpdateSetsResponseData>>map(Either::right)
            .orElseGet(() -> Either.left(InvalidArgument.INSTANCE));
         String brandId = this.bus.read(DriveUnit.INSTANCE.getDataPoints().getOemBrandIdentifier());
         result.handleRight(it -> this.updateLastSeenValues(it.getId(), bikeId, brandId));
         return result;
      } catch (InterruptedIOException e) {
         Thread.currentThread().interrupt();
         return Either.left(new Interrupted("Update check interrupted"));
      } catch (ServerException | ClientException e) {
         LOGGER.error("Error getting latest firmware versions: {}, code: {}, body: {}", e.getMessage(), this.getStatusCodeFrom(e), this.getResponseFrom(e));
         return Either.left(new HttpError(e.getMessage()));
      }
   }

   private void updateLastSeenValues(UUID lastUpdateSetId, UUID lastBikeId, String brandId) {
      this.setLastUpdateSetId(lastUpdateSetId);
      this.setLastBikeId(lastBikeId);
      this.setLastValidBrandIdIfNotNull(brandId);
   }

   private Response getResponseFrom(RuntimeException e) {
      if (e instanceof ClientException) {
         return ((ClientException)e).getResponse();
      } else {
         return e instanceof ServerException ? ((ServerException)e).getResponse() : null;
      }
   }

   private int getStatusCodeFrom(RuntimeException e) {
      if (e instanceof ClientException) {
         return ((ClientException)e).getStatusCode();
      } else {
         return e instanceof ServerException ? ((ServerException)e).getStatusCode() : 0;
      }
   }

   public Either<ErrorResult, Set<ReleaseInformationLegacy>> getReleaseInformation(Set<Component> components) {
      UpdateSetIbdRequest body = this.getUpdateSetIbdRequestBody(components);
      UUID bikeId = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getBikeId());

      try {
         List<UpdateSetsResponseData> updateSetsResponseData = this.getUpdateSetsIbdSync(bikeId, body).getData();
         return Either.right(
            updateSetsResponseData.stream()
               .map(
                  u -> new ReleaseInformationLegacy(
                     u.getId(),
                     u.getAttributes().getName(),
                     u.getAttributes().getReleaseState(),
                     u.getAttributes().getReleaseStateChangedAt(),
                     u.getAttributes().getMinimumBdpVersion()
                  )
               )
               .collect(Collectors.toSet())
         );
      } catch (SocketTimeoutException e) {
         LOGGER.error("Socket timeout while getting latest firmware version");
         return Either.left(new IbdUpdateFacade.Errors.HttpError(0, e.getMessage()));
      } catch (InterruptedIOException e) {
         Thread.currentThread().interrupt();
         return Either.left(new Interrupted("release check interrupted"));
      } catch (ServerException | ClientException e) {
         LOGGER.error("Error getting latest firmware versions: {}, code: {}, body: {}", e.getMessage(), this.getStatusCodeFrom(e), this.getResponseFrom(e));
         return Either.left(new HttpError(e.getMessage()));
      }
   }

   @NotNull
   private UpdateSetIbdRequest getUpdateSetIbdRequestBody(Set<Component> forComponents) {
      List<UpdateSetIbdRequestComponents> obcComponents = forComponents.stream()
         .map(this::toIbdBodyComponents)
         .filter(Objects::nonNull)
         .collect(Collectors.toList());
      DriveUnitDataPoints driveUnitDataPoints = DriveUnit.INSTANCE.getDataPoints();
      UpdateSetIbdRequestApplications applications;
      if (this.bus.read(driveUnitDataPoints.getConnectedState()) == EConnectedState.APPLICATION) {
         applications = this.getApplications();
      } else {
         applications = null;
      }

      String brandId = this.bus.read(driveUnitDataPoints.getOemBrandIdentifier());
      BikeCategory bikeCategory = EnumUtils.getEnumIgnoreCase(
         BikeCategory.class, String.valueOf(this.bus.read(driveUnitDataPoints.getBikeCategory())).replace("_", "")
      );
      String version = this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).mapRight(Semver::getValue).orElse("0.0.0");
      Client requestClient = new Client(Type.bdp, version);
      return new UpdateSetIbdRequest(obcComponents, requestClient, brandId, bikeCategory, applications);
   }

   private UpdateSetIbdRequestApplications getApplications() {
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      BduApplication productId = this.bus.read(duDps.getProductApplicationRequired());
      UpdateSetIbdRequestApplicationsProduct product;
      if (productId != null && !Strings.isNullOrEmpty(productId.getConfigId())) {
         String id = productId.getConfigId();
         product = new UpdateSetIbdRequestApplicationsProduct(id, productId.getConfigVersion());
      } else {
         product = null;
      }

      BduApplication gearId = this.bus.read(duDps.getGearshiftApplicationRequired());
      UpdateSetIbdRequestApplicationsGear gear;
      if (gearId != null && !Strings.isNullOrEmpty(gearId.getConfigId())) {
         String id = gearId.getConfigId();
         gear = new UpdateSetIbdRequestApplicationsGear(id, gearId.getConfigVersion());
      } else {
         gear = null;
      }

      BduApplication speedId = this.bus.read(duDps.getRegioSpeedApplicationRequired());
      UpdateSetIbdRequestApplicationsSpeed speed;
      if (speedId != null && !Strings.isNullOrEmpty(speedId.getConfigId())) {
         String id = speedId.getConfigId();
         speed = new UpdateSetIbdRequestApplicationsSpeed(id, speedId.getConfigVersion());
      } else {
         speed = null;
      }

      Map<String, Integer> availableAssistModesLower = this.bus.read(duDps.getAvailableAssistModesLower());
      Map<String, Integer> availableAssistModesUpper = this.bus.read(duDps.getAvailableAssistModesUpper());
      Map<String, Integer> availableAssistModes = CollectionUtils.safeUnion(availableAssistModesLower, availableAssistModesUpper);
      Map<String, Integer> requiredAssistModesLower = this.bus.read(duDps.getRequiredAssistModesLower());
      Map<String, Integer> requiredAssistModesUpper = this.bus.read(duDps.getRequiredAssistModesUpper());
      Map<String, Integer> requiredAssistModes = CollectionUtils.safeUnion(requiredAssistModesLower, requiredAssistModesUpper);
      Map<String, Integer> allAssistModes = CollectionUtils.safeUnion(requiredAssistModes, availableAssistModes);
      List<UpdateSetIbdRequestApplicationsAssistModes> assistModes = allAssistModes.entrySet()
         .stream()
         .filter(this::filterKnownBadAssistModeEntries)
         .map(idAndVersion -> new UpdateSetIbdRequestApplicationsAssistModes(idAndVersion.getKey(), idAndVersion.getValue(), null))
         .collect(Collectors.toList());
      return new UpdateSetIbdRequestApplications(product, gear, speed, assistModes, null);
   }

   private boolean filterKnownBadAssistModeEntries(Entry<String, Integer> entry) {
      return !"1".equals(entry.getKey()) || 0 != entry.getValue();
   }

   public List<DownloadProgress> downloadLatestFirmwares(Set<Component> forComponents) {
      Stream<DownloadProgress> downloads1 = this.getBasicDownloads(forComponents);
      Stream<DownloadProgress> downloads2 = this.getDriveUnitAssistModesDownloads(forComponents);
      return Stream.concat(downloads1, downloads2).collect(Collectors.toList());
   }

   @NotNull
   private Stream<DownloadProgress> getDriveUnitAssistModesDownloads(Set<Component> forComponents) {
      if (forComponents.contains(DriveUnit.INSTANCE)) {
         DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
         Map<String, VersionInfo> assistModeVersionInfos = this.bus.read(duDps.getAvailableAssistModesUpdates());
         LOGGER.info("Available assist mode updates: {}", assistModeVersionInfos);
         if (assistModeVersionInfos == null) {
            return Stream.empty();
         }

         Object mapMutex = new Object();
         Stream<Pair<String, VersionInfo>> versionInfos = assistModeVersionInfos.entrySet().stream().map(it -> new Pair<>(it.getKey(), it.getValue()));
         return this.startDownloads(versionInfos)
            .peek(
               it -> it.getThird()
                  .subscribeAndReadCompleted(
                     completed -> {
                        if (Boolean.TRUE.equals(completed)) {
                           synchronized (mapMutex) {
                              this.bus
                                 .modify(
                                    duDps.getAvailableAssistModesUpdates(),
                                    assistModeUpdates -> {
                                       assistModeUpdates.put(
                                          (String)it.getFirst(),
                                          new DownloadedFirmwareUpdate((IbdVersionInfoBes3)it.getSecond(), ((DownloadProgress)it.getThird()).getPath())
                                       );
                                       return assistModeUpdates;
                                    }
                                 );
                           }
                        }
                     }
                  )
            )
            .map(Triple::getThird);
      } else {
         return Stream.empty();
      }
   }

   @NotNull
   private List<DownloadProgress> getDriveUnitAssistModesDownloadsRaw(Collection<IbdVersionInfoBes3> assistModes) {
      LOGGER.info("Assist mode updates to download: {}", assistModes);
      return Optional.ofNullable(assistModes).stream().flatMap(Collection::stream).map(this::getDownloadProgressEntry).collect(Collectors.toList());
   }

   @NotNull
   private Stream<DownloadProgress> getBasicDownloads(Set<Component> forComponents) {
      DriveUnitDataPoints duDps = DriveUnit.INSTANCE.getDataPoints();
      Stream<Pair<WritableDataPoint<VersionInfo>, VersionInfo>> basicVersionInfos = forComponents.stream()
         .flatMap(c -> this.componentToBasicDataPoints(duDps, c))
         .map(dp -> new Pair<>((WritableDataPoint<VersionInfo>)dp, this.bus.read(dp)));
      return this.startDownloads(basicVersionInfos).peek(this::broadcastUpdateOnBusWhenCompleted).map(Triple::getThird);
   }

   private void broadcastUpdateOnBusWhenCompleted(Triple<WritableDataPoint<VersionInfo>, IbdVersionInfoBes3, DownloadProgress> it) {
      it.getThird().subscribeAndReadCompleted(completed -> {
         if (Boolean.TRUE.equals(completed)) {
            this.bus.write(it.getFirst(), new DownloadedFirmwareUpdate(it.getSecond(), it.getThird().getPath()));
         }
      });
   }

   private Stream<WritableDataPoint<VersionInfo>> componentToBasicDataPoints(DriveUnitDataPoints duDps, Component c) {
      Stream<WritableDataPoint<VersionInfo>> basicDps = Stream.of(
         c.getDataPoints().getSoftwareUpdateAvailable(), c.getDataPoints().getBootloaderUpdateAvailable()
      );
      return c == DriveUnit.INSTANCE
         ? Stream.concat(
            basicDps,
            Stream.of(
               duDps.getGearshiftApplicationAvailableUpdate(), duDps.getProductApplicationAvailableUpdate(), duDps.getRegioSpeedApplicationAvailableUpdate()
            )
         )
         : basicDps;
   }

   protected <T> Stream<Triple<T, IbdVersionInfoBes3, DownloadProgress>> startDownloads(Stream<Pair<T, VersionInfo>> keyedVersionInfos) {
      return keyedVersionInfos.filter(dpAndInfo -> dpAndInfo.getSecond() instanceof IbdVersionInfoBes3)
         .map(dpAndInfo -> new Pair<>(dpAndInfo.getFirst(), (IbdVersionInfoBes3)dpAndInfo.getSecond()))
         .map(
            dpAndInfo -> new Triple<>(
               dpAndInfo.getFirst(), (IbdVersionInfoBes3)dpAndInfo.getSecond(), this.getDownloadProgressEntry((IbdVersionInfoBes3)dpAndInfo.getSecond())
            )
         )
         .filter(it -> it.getSecond() != null);
   }

   @Nullable
   protected DownloadProgress getDownloadProgressEntry(IbdVersionInfoBes3 versionInfo) {
      try {
         URI url = new URI(versionInfo.getDownloadUrl());
         if ("https://fota.internetkurort.de/bdu/bdu-3600-hw1.0.0-bl1.0.0-sw1.0.0.img".equals(url.toString())) {
            Path file = Files.createTempFile("", "");
            Files.write(file, new byte[]{-85, -83, 29, -22});
            DownloadProgress result = new DownloadProgress(new SimpleDownloadArtifact(file), versionInfo.getVersion());
            result.setProgress(1.0);
            result.setCompleted(true);
            return result;
         } else {
            String[] segments = url.getPath().split("/");
            String fileName = segments[segments.length - 2] + "_" + segments[segments.length - 1];
            Path filePath = this.commonFileSystem.getTemp().resolve(fileName);
            DownloadProgress r1 = new DownloadProgress(new SimpleDownloadArtifact(filePath), versionInfo.getVersion());
            this.httpHelper
               .downloadFileAsync(
                  url, 0L, filePath, () -> r1.setCompleted(true), errorResult -> r1.setAbortedReason(new DownloadError(errorResult)), r1::setProgress, null
               );
            return r1;
         }
      } catch (URISyntaxException | IOException e1) {
         LOGGER.error("Error downloading file: {}", versionInfo, e1);
         return null;
      }
   }

   protected UpdateSetsResponse getUpdateSetsIbdSync(UUID bikeId, UpdateSetIbdRequest body) throws InterruptedIOException {
      this.createNewSession();
      String locale = this.settings.get(Setting.Language).getLanguageTag();
      bikeId = this.useBikeIdIfNotNullElseFallback(bikeId);

      try {
         String jsonBody = new ObjectMapper().writer().writeValueAsString(body);
         LOGGER.info("Post IBD update request for bike id '{}' with body '{}'", bikeId, jsonBody);
      } catch (JsonProcessingException e) {
         LOGGER.error("Write body as json failed. body is: {}", body);
      }

      UpdateSetsResponse releaseSetsResponse = this.api.bikesBikeIdUpdateSetsPost(bikeId, this.getUserAgent(), body, locale, this.getOrCreateRequestId());
      LOGGER.info("Received UpdateSetsResponse from OBC: {}", releaseSetsResponse.getData());
      return releaseSetsResponse;
   }

   private UUID useBikeIdIfNotNullElseFallback(UUID bikeId) {
      if (bikeId == null) {
         LOGGER.warn("BikeId was null, will use dummy one.");
         bikeId = FALLBACK_UUID;
      }

      return bikeId;
   }

   @NotNull
   protected synchronized UUID getLastUpdateSetId() {
      return Objects.requireNonNullElse(this.lastUpdateSetId, FALLBACK_UUID);
   }

   protected synchronized void setLastUpdateSetId(UUID updateSetId) {
      this.lastUpdateSetId = updateSetId;
   }

   @NotNull
   protected synchronized UUID getLastBikeId() {
      return Objects.requireNonNullElse(this.lastBikeId, FALLBACK_UUID);
   }

   protected synchronized void setLastBikeId(UUID bikeId) {
      this.lastBikeId = bikeId;
   }

   @Nullable
   protected synchronized String getLastValidBrandId() {
      return this.lastValidBrandId;
   }

   protected synchronized void setLastValidBrandIdIfNotNull(@Nullable String brandId) {
      if (brandId != null) {
         this.lastValidBrandId = brandId;
      }
   }

   protected synchronized void createNewSession() {
      this.updateSessionId = UUID.randomUUID();
   }

   protected UUID getOrCreateRequestId() {
      if (null == this.updateSessionId) {
         this.createNewSession();
      }

      return this.updateSessionId;
   }

   @Override
   public void setBasePath(String basePath) {
      this.api = this.config.getIndividualBikeUpdateApi(basePath);
   }

   @Override
   protected List<? extends ApiConfiguration> getConfigurations() {
      return List.of(this.config);
   }
}
