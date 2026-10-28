package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.bikelockreset;

import com.bosch.ebike.bes3.ConfigurationContainer.DeviceIdentification;
import com.bosch.ebike.bes3.ConfigurationContainer.MetaData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.ConnectModule;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.HeadUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.Documents;
import com.bosch.ebike.diagnostic.base.domain.framework.util.FileTools;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutBase.CalloutType;
import com.bosch.ebike.diagnostic.base.ui.control.labeltext.BdLabelTextProperty;
import com.bosch.ebike.diagnostic.base.ui.control.progresscircle.BdProgressCircle.State;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.PkiWarningProvider;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.functionreset.base.FunctionResetViewModelBase;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.bus.ParticipantMixin;
import com.bosch.ebike.diagnostic.common.common.container.Container;
import com.bosch.ebike.diagnostic.common.common.container.ContainerParser;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.ZipBasedResource;
import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.Methods.CertificateToPkiString;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.Methods.IsContainerPkiInconsistent;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs.Direct;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerFileRepresentation;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerParser;
import com.google.inject.Inject;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BikeLockResetPopupViewModel extends FunctionResetViewModelBase {
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeLockResetPopupViewModel.class);
   private final BdLabelTextProperty unlockContainerPathProperty = new BdLabelTextProperty();
   private final BooleanProperty bikeConnected = new SimpleBooleanProperty(false);
   private final BdCalloutProperty pkiWarningCalloutProperty = new BdCalloutProperty(CalloutType.WARNING);
   private final ZipFileHelper zipFileHelper;
   @Inject
   private ParticipantMixin participantMixin;
   @Inject
   private Settings settings;
   @Inject
   private PkiWarningProvider pkiWarningProvider;
   @Inject
   private PermissionsService permissionsService;

   @Inject
   public BikeLockResetPopupViewModel(
      Bus bus, BdPropertiesFactory factory, UIExecutor uiExecutor, ZipFileHelper zipFileHelper, BikeFlashService bikeFlashService
   ) {
      super(bus, factory, uiExecutor, bikeFlashService);
      this.zipFileHelper = zipFileHelper;
   }

   @Override
   public void init() {
      super.init();
      this.confirmationCheckboxProperty.labelTextProperty().bind(this.functionResetTexts.txtResetLockServiceConfirmation());
      this.initStartButton();
      this.initPkiWarningCallout();
      this.unlockContainerPathProperty.labelTextProperty().bind(this.functionResetTexts.txtLockServiceFile());
      this.participantMixin.subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getConnectedState(), this::handleBrcConnectedState);
      this.subscribeToContainerPathPropertyChange();
   }

   private void initPkiWarningCallout() {
      this.pkiWarningCalloutProperty().visibleProperty().set(false);
      this.pkiWarningCalloutProperty().managedProperty().set(false);
   }

   @Override
   public void unload() {
      this.participantMixin.getAllOpenSubscriptions().forEach(this.participantMixin::unsubscribeAll);
   }

   private void initStartButton() {
      this.startButtonProperty.labelTextProperty().bind(this.functionResetTexts.btnTransferToBike());
      this.startButtonProperty.setOnAction(event -> this.flashContainers());
      this.startButtonProperty
         .disableProperty()
         .bind(
            this.confirmationCheckboxProperty
               .selectedProperty()
               .and(this.unlockContainerPathProperty.textProperty().isNotEmpty())
               .and(this.bikeConnectedProperty())
               .not()
         );
   }

   private void subscribeToContainerPathPropertyChange() {
      this.unlockContainerPathProperty.textProperty().addListener((observable, oldValue, newValue) -> this.checkContainerForPkiMismatch(newValue));
   }

   private void checkContainerForPkiMismatch(String pathToZip) {
      boolean isInconsistent = false;
      Set<String> pkiStrings = Set.of();
      if (StringUtils.isNotBlank(pathToZip)) {
         Path zip = Paths.get(pathToZip);

         try {
            Path outputDir = Files.createTempDirectory("lock");
            outputDir.toFile().deleteOnExit();
            this.zipFileHelper.extractFlatZip(zip, outputDir);
            File[] files = Objects.requireNonNullElse(outputDir.toFile().listFiles(), new File[0]);
            pkiStrings = Arrays.stream(files)
               .filter(f -> f.getName().endsWith(".ccf") || f.getName().endsWith(".CCF"))
               .map(this::getCertificateFromCcfFile)
               .map(certificateAsBytes -> this.bus.rpcSync(CertificateToPkiString.INSTANCE, certificateAsBytes).orElse("NOT_AVAILABLE"))
               .collect(Collectors.toSet());
            isInconsistent = this.bus.rpcSync(IsContainerPkiInconsistent.INSTANCE, pkiStrings).orElse(false);
         } catch (IOException e) {
            LOGGER.error("Error reading PKIs of unlock container(s): {}", e.getMessage());
         }
      }

      this.pkiWarningProvider.showOrHideContainerPkiWarning(this.pkiWarningCalloutProperty, isInconsistent, pkiStrings);
   }

   private void flashContainers() {
      boolean mayResetLock = this.permissionsService.hasPermissionNow(Permission.SERVICE_RESET_OWNERSHIP);
      if (!mayResetLock) {
         LOGGER.error("Missing permission to reset lock");
         this.setState(State.ERRONEOUS);
      } else {
         this.setState(State.ACTIVE);
         String pathToZip = this.unlockContainerPathProperty.textProperty().get();
         if (StringUtils.isNotBlank(pathToZip)) {
            Path zip = Paths.get(pathToZip);
            List<Path> containers = this.zipFileHelper
               .filesInZip(zip)
               .stream()
               .filter(p -> FileSystems.getDefault().getPathMatcher("glob:*.ccf").matches(p))
               .toList();
            containers = this.removeIncompatibleContainers(zip, containers);
            SubscribableProgress progress;
            if (containers.isEmpty()) {
               LOGGER.warn("Zip file containing no compatible ccf.");
               progress = SubscribableProgress.failed();
            } else {
               progress = containers.stream()
                  .map(p -> {
                     String fileHash = this.zipFileHelper.getFileHash(zip, p);
                     fileHash = fileHash.substring(0, 32);
                     return new ZipBasedResource(fileHash + ".ccf", zip, p);
                  })
                  .map(resource -> this.bus.rpcSync(RegisterResource.INSTANCE, resource))
                  .collect(EitherUtils.setCollectDirect())
                  .<Bes3BikeUpdate>andThen(
                     resources -> this.bikeFlashService
                        .uploadAndApplyResources(new Direct(Set.of(), Set.of(), resources, this.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs)), null)
                  )
                  .mapRight(bikeUpdate -> bikeUpdate.getProgress())
                  .orElseGet(SubscribableProgress::failed);
            }

            progress.subscribeAndReadProgress(p -> this.setProgress((int)(100.0 * p)));
            this.initOnSuccessListener(progress);
            this.initOnErrorListener(progress, "error resetting eBike lock flag");
         }
      }
   }

   private byte[] getCertificateFromCcfFile(File ccf) {
      byte[] certificateAsBytes = new byte[0];

      try {
         Optional<Container> parsed = new ContainerParser().parseContainer(new FileInputStream(ccf.getAbsolutePath()), "BES3CONFIG");
         if (parsed.isPresent()) {
            certificateAsBytes = parsed.get().getCertificates();
         }
      } catch (IOException e) {
         LOGGER.error("Could not parse unlock container: {}", e.getMessage());
      }

      return certificateAsBytes;
   }

   private List<Path> removeIncompatibleContainers(Path pathToZip, List<Path> containers) {
      List<Pair<String, String>> bikeComponentIds = this.getBikeComponentIds();
      return containers.stream()
         .filter(
            p -> {
               try (ZipFile zip = new ZipFile(pathToZip.toFile())) {
                  ZipEntry zipEntry = zip.getEntry(p.toString());
                  BufferedInputStream containerInputStream = new BufferedInputStream(zip.getInputStream(zipEntry));
                  ConfigurationContainerFileRepresentation configurationContainerFileRepresentation = ConfigurationContainerParser.parse(containerInputStream);
                  if (configurationContainerFileRepresentation == null
                     || configurationContainerFileRepresentation.getRawData() == null
                     || configurationContainerFileRepresentation.getRawData().getMeta() == null) {
                     return false;
                  }

                  MetaData metaData = configurationContainerFileRepresentation.getRawData().getMeta();
                  List<DeviceIdentification> deviceIds = metaData.getDeviceIdsList();
                  String productCode = metaData.getProductCode();
                  return deviceIds.stream().anyMatch(id -> bikeComponentIds.contains(Pair.of(productCode, id.getSerialNumber())));
               } catch (IOException e) {
                  LOGGER.error("An error occured reading the serial number or product code from a configuration container.");
                  return false;
               }
            }
         )
         .toList();
   }

   @NotNull
   private List<Pair<String, String>> getBikeComponentIds() {
      ArrayList<Pair<String, String>> components = new ArrayList<>();
      this.addBikeComponent(
         components, this.bus.read(DriveUnit.INSTANCE.getDataPoints().getProductCode()), this.bus.read(DriveUnit.INSTANCE.getDataPoints().getSerialNumber())
      );
      this.addBikeComponent(
         components,
         this.bus.read(RemoteControl.INSTANCE.getDataPoints().getProductCode()),
         this.bus.read(RemoteControl.INSTANCE.getDataPoints().getSerialNumber())
      );
      this.addBikeComponent(
         components, this.bus.read(HeadUnit.INSTANCE.getDataPoints().getProductCode()), this.bus.read(HeadUnit.INSTANCE.getDataPoints().getSerialNumber())
      );
      if (Boolean.TRUE.equals(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectModuleAvailable()))) {
         this.addBikeComponent(
            components,
            this.bus.read(ConnectModule.INSTANCE.getDataPoints().getProductCode()),
            this.bus.read(ConnectModule.INSTANCE.getDataPoints().getSerialNumber())
         );
      }

      if (Boolean.TRUE.equals(this.bus.read(RemoteControl.INSTANCE.getDataPoints().getAntiLockBrakeSystemAvailable()))) {
         this.addBikeComponent(
            components,
            this.bus.read(AntiLockBrakeSystem.INSTANCE.getDataPoints().getProductCode()),
            this.bus.read(AntiLockBrakeSystem.INSTANCE.getDataPoints().getSerialNumber())
         );
      }

      if (Boolean.TRUE.equals(this.bus.read(Components.INSTANCE.Battery(0).getDataPoints().getComponentConnectedAndFullyReadOut()))) {
         this.addBikeComponent(
            components,
            this.bus.read(Components.INSTANCE.Battery(0).getDataPoints().getProductCode()),
            this.bus.read(Components.INSTANCE.Battery(0).getDataPoints().getSerialNumber())
         );
      }

      if (Boolean.TRUE.equals(this.bus.read(Components.INSTANCE.Battery(1).getDataPoints().getComponentConnectedAndFullyReadOut()))) {
         this.addBikeComponent(
            components,
            this.bus.read(Components.INSTANCE.Battery(1).getDataPoints().getProductCode()),
            this.bus.read(Components.INSTANCE.Battery(1).getDataPoints().getSerialNumber())
         );
      }

      return components;
   }

   private void addBikeComponent(List<Pair<String, String>> components, String productCode, String serialNumber) {
      if (StringUtils.isNotBlank(productCode) && StringUtils.isNotBlank(serialNumber)) {
         components.add(Pair.of(productCode, serialNumber));
      }
   }

   public BdLabelTextProperty getUnlockContainerPathProperty() {
      return this.unlockContainerPathProperty;
   }

   protected File getInitialFileChooserDirectory() {
      String lastPath = this.settings.get(Setting.LastPathUnlockContainer);
      return FileTools.validateDirectoryPath(lastPath)
         ? new File(lastPath)
         : this.bus.rpcSync(Documents.INSTANCE).observeLeft(EitherUtils.log(LOGGER)).getRight().toFile();
   }

   protected void saveFileChooserDirectory(File containerPath) {
      this.settings.put(Setting.LastPathUnlockContainer, containerPath.getParent());
   }

   private void handleBrcConnectedState(EConnectedState connectedState) {
      this.bikeConnected.set(EConnectedState.isConnected(connectedState));
      boolean closeCondition1 = !Boolean.TRUE.equals(this.bikeConnected.get()) && State.PASSIVE.equals(this.stateProperty().get());
      boolean closeCondition2 = Boolean.TRUE.equals(this.bikeConnected.get())
         && (
            State.COMPLETE.equals(this.stateProperty().get())
               || State.ERRONEOUS.equals(this.stateProperty().get())
               || State.LOW_BBP_CHARGE.equals(this.stateProperty().get())
               || State.LOW_BRC_CHARGE.equals(this.stateProperty().get())
         );
      if (closeCondition1 || closeCondition2) {
         this.onCloseHandlerProperty().get().run();
      }
   }

   @Override
   protected void bindErrorText() {
      this.statusTextProperty().bind(this.functionResetTexts.txtTransferFailedBikeLock());
   }

   public boolean isBikeConnected() {
      return this.bikeConnected.get();
   }

   public BooleanProperty bikeConnectedProperty() {
      return this.bikeConnected;
   }

   public ParticipantMixin getParticipantMixin() {
      return this.participantMixin;
   }

   public BdCalloutProperty pkiWarningCalloutProperty() {
      return this.pkiWarningCalloutProperty;
   }
}
