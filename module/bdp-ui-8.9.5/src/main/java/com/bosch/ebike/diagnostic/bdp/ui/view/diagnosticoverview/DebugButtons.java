package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview;

import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.ForceFlashController.ForceFlashMode;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.button.BdButton;
import com.bosch.ebike.diagnostic.base.ui.control.icon.BdIcon;
import com.bosch.ebike.diagnostic.base.ui.system.CustomFileChooser;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.Resource.PathBased;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistry.Methods.RegisterResource;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier;
import com.bosch.ebike.diagnostic.feature.bikeupdate.impl.BikeUpdateServiceBes2;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffContainer;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffParser;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashFlags;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs.Direct;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerFileRepresentation;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerParser;
import com.bosch.obc.bes.commons.cvc.CvcDecoder;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.google.common.primitives.Bytes;
import com.google.inject.Inject;
import com.google.protobuf.ByteString;
import java.io.File;
import java.io.FileInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import javafx.event.ActionEvent;
import javafx.stage.FileChooser.ExtensionFilter;
import kotlin.Unit;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DebugButtons {
   public static final String BTN_INSTALL_FIRMWARE_APPLICATION = "btnInstallFirmwareApplication";
   public static final String BTN_INSTALL_CCF = "btnInstallCcf";
   public static final String BTN_CANCEL_CONFIG_CONTAINER_DOWNLOADS = "btnCancelConfigurationContainerDownloads";
   public static final String BTN_CANCEL_SW_UPDATE_DOWNLOADS = "btnCancelSoftwareUpdateDownloads";
   public static final String BTN_SET_DATE_TIME_TO_FUTURE = "btnSetDateTimeToFuture";
   public static final String BTN_DOWNLOAD_BACKUP_CCF_TO_TEMP = "btnDownloadBackupCcfToTemp";
   public static final String BTN_BRC_ENTER_BOOTLOADER = "btnBrcEnterBootloader";
   public static final String BTN_CHECK_CCF_SIGNATURE = "checkCcfSignature";
   public static final String BTN_INSTALL_BES2_CONTAINER = "installBes2Container";
   private static final Logger LOGGER = LoggerFactory.getLogger(DebugButtons.class);
   private static final String BD_BUTTON_TERTIARY = "bd-button--tertiary";
   @Inject
   private Bus bus;
   @Inject
   private FileChooserFactory fileChooserFactory;
   @Inject
   private Settings settings;
   @Inject
   private CffParser cffParser;
   @Inject
   private BikeUpdateServiceBes2 bikeUpdateServiceBes2;
   @Inject
   private BikeFlashService bikeFlashService;
   private ForceFlashMode forceFlashMode = ForceFlashMode.NONE;

   public List<BdButton> initDebugButtons() {
      List<BdButton> debugButtonList = new ArrayList<>();
      BdButton brcDebugButton1 = new BdButton();
      brcDebugButton1.setId("btnInstallFirmwareApplication");
      brcDebugButton1.setIcon(BdIcon.QUESTION_FRAME);
      brcDebugButton1.getStyleClass().add("bd-button--tertiary");
      brcDebugButton1.setOnAction(event -> this.onDebugButton1Clicked());
      brcDebugButton1.setLabelText("install firmware/application");
      debugButtonList.add(brcDebugButton1);
      BdButton brcDebugButton2 = new BdButton();
      brcDebugButton2.setId("btnInstallCcf");
      brcDebugButton2.setIcon(BdIcon.QUESTION_FRAME);
      brcDebugButton2.getStyleClass().add("bd-button--tertiary");
      brcDebugButton2.setOnAction(event -> this.onDebugButton2Clicked());
      brcDebugButton2.setLabelText("install ccf");
      debugButtonList.add(brcDebugButton2);
      BdButton brcDebugButton3 = new BdButton();
      brcDebugButton3.setId("btnCancelConfigurationContainerDownloads");
      brcDebugButton3.setIcon(BdIcon.QUESTION_FRAME);
      brcDebugButton3.getStyleClass().add("bd-button--tertiary");
      brcDebugButton3.setOnAction(event -> this.onDebugButton3Clicked());
      brcDebugButton3.setLabelText("cancelConfigurationContainerDownloads");
      debugButtonList.add(brcDebugButton3);
      BdButton brcDebugButton4 = new BdButton();
      brcDebugButton4.setId("btnCancelSoftwareUpdateDownloads");
      brcDebugButton4.setIcon(BdIcon.QUESTION_FRAME);
      brcDebugButton4.getStyleClass().add("bd-button--tertiary");
      brcDebugButton4.setOnAction(event -> this.onDebugButton4Clicked());
      brcDebugButton4.setLabelText("cancelSoftwareUpdateDownloads");
      debugButtonList.add(brcDebugButton4);
      BdButton brcDebugButton6 = new BdButton();
      brcDebugButton6.setId("btnSetDateTimeToFuture");
      brcDebugButton6.setIcon(BdIcon.QUESTION_FRAME);
      brcDebugButton6.getStyleClass().add("bd-button--tertiary");
      brcDebugButton6.setOnAction(event -> this.onDebugButton6Clicked());
      brcDebugButton6.setLabelText("setDateTimeToFuture");
      debugButtonList.add(brcDebugButton6);
      BdButton brcDebugButton7 = new BdButton();
      brcDebugButton7.setId("btnDownloadBackupCcfToTemp");
      brcDebugButton7.setIcon(BdIcon.QUESTION_FRAME);
      brcDebugButton7.getStyleClass().add("bd-button--tertiary");
      brcDebugButton7.setOnAction(event -> this.onDebugButton7Clicked());
      brcDebugButton7.setLabelText("downloadBackupCcfToTemp");
      debugButtonList.add(brcDebugButton7);
      BdButton brcEnterBootloader = new BdButton();
      brcEnterBootloader.setId("btnBrcEnterBootloader");
      brcEnterBootloader.setIcon(BdIcon.QUESTION_FRAME);
      brcEnterBootloader.getStyleClass().add("bd-button--tertiary");
      brcEnterBootloader.setOnAction(event -> this.onEnterBootloaderClicked());
      brcEnterBootloader.setLabelText("brc: enter bootloader");
      debugButtonList.add(brcEnterBootloader);
      BdButton checkCcfSignature = new BdButton();
      checkCcfSignature.setId("checkCcfSignature");
      checkCcfSignature.setIcon(BdIcon.QUESTION_FRAME);
      checkCcfSignature.getStyleClass().add("bd-button--tertiary");
      checkCcfSignature.setOnAction(this::checkSignature);
      checkCcfSignature.setLabelText("check ccf signature");
      debugButtonList.add(checkCcfSignature);
      BdButton installBes2Container = new BdButton();
      installBes2Container.setId("installBes2Container");
      installBes2Container.setIcon(BdIcon.QUESTION_FRAME);
      installBes2Container.getStyleClass().add("bd-button--tertiary");
      installBes2Container.setOnAction(e -> this.installBes2Container());
      installBes2Container.setLabelText("Load BES2 container");
      debugButtonList.add(installBes2Container);
      return debugButtonList;
   }

   public void onDebugButton1Clicked() {
      CustomFileChooser fileChooser = this.fileChooserFactory.getFileChooserInstance();
      fileChooser.getExtensionFilters().setAll(new ExtensionFilter("Firmware/Application", "*.ccf", "*.ucf"), new ExtensionFilter("other", "*"));
      List<File> files = fileChooser.showOpenMultipleDialog(null);
      if (files != null) {
         files.stream()
            .map(file -> new PathBased(file.getName(), file.toPath()))
            .map(resource -> this.bus.rpcSync(RegisterResource.INSTANCE, resource))
            .collect(EitherUtils.setCollectDirect())
            .andThen(
               resources -> this.bikeFlashService
                  .uploadAndApplyResources(
                     new Direct(
                        Set.of(),
                        resources,
                        Set.of(),
                        null,
                        new BikeFlashFlags(false, this.forceFlashMode.getBrcForceFlashFlag(), this.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs))
                     ),
                     null
                  )
            )
            .handleLeft(EitherUtils.log(LOGGER, "Error flashing files"));
      }
   }

   public void onDebugButton2Clicked() {
      CustomFileChooser fileChooser = this.fileChooserFactory.getFileChooserInstance();
      fileChooser.getExtensionFilters().setAll(new ExtensionFilter("CCF", "*.ccf"), new ExtensionFilter("other", "*"));
      List<File> files = fileChooser.showOpenMultipleDialog(null);
      if (files != null) {
         files.stream()
            .map(file -> new PathBased(file.getName(), file.toPath()))
            .map(resource -> this.bus.rpcSync(RegisterResource.INSTANCE, resource))
            .collect(EitherUtils.setCollectDirect())
            .andThen(
               resources -> this.bikeFlashService
                  .uploadAndApplyResources(new Direct(Set.of(), Set.of(), resources, this.settings.get(Setting.IbdFlashSuccessBikeShutdownWaitMs)), null)
            )
            .handleLeft(EitherUtils.log(LOGGER, "Error flashing files"));
      }
   }

   public void onDebugButton3Clicked() {
      this.bus
         .rpcSync(RemoteControl.INSTANCE.getMethods().getCancelConfigurationContainerDownloads())
         .handle(EitherUtils.log(LOGGER), b -> LOGGER.info("cancelConfigurationContainerDownloads returned {}", b));
   }

   public void onDebugButton4Clicked() {
      this.bus
         .rpcSync(RemoteControl.INSTANCE.getMethods().getCancelSoftwareUpdateDownloads())
         .handle(EitherUtils.log(LOGGER), b -> LOGGER.info("cancelSoftwareUpdateDownloads returned {}", b));
   }

   private void onDebugButton6Clicked() {
      Timestamp bikeTime = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getTime());
      long epochSeconds = (bikeTime == null ? System.currentTimeMillis() : bikeTime.getValue() * 1000L) / 1000L + 4838400L;
      this.bus
         .rpcSync(RemoteControl.INSTANCE.getDataPoints().getTime().getSet(), Timestamp.newBuilder().setValue(epochSeconds).build())
         .handleLeft(EitherUtils.log(LOGGER));
   }

   private void onDebugButton7Clicked() {
      try {
         ByteString b1 = this.bus.rpcSync(RemoteControl.INSTANCE.getMethods().getLoadConfigurationBackupRecord(), (short)0).getRight().getValue().getValue();
         ByteString b2 = this.bus.rpcSync(RemoteControl.INSTANCE.getMethods().getLoadConfigurationBackupRecord(), (short)1).getRight().getValue().getValue();
         ByteString b3 = this.bus.rpcSync(RemoteControl.INSTANCE.getMethods().getLoadConfigurationBackupRecord(), (short)2).getRight().getValue().getValue();
         ByteString b4 = this.bus.rpcSync(RemoteControl.INSTANCE.getMethods().getLoadConfigurationBackupRecord(), (short)3).getRight().getValue().getValue();
         byte[] total = new byte[b1.size() + b2.size() + b3.size() + b4.size()];
         b1.copyTo(total, 0);
         b2.copyTo(total, b1.size());
         b3.copyTo(total, b1.size() + b2.size());
         b4.copyTo(total, b1.size() + b2.size() + b3.size());
         Path ccf = Files.createTempFile("", ".ccf");
         Files.write(ccf, total);
         LOGGER.info("extracted backup: {}", ccf);
      } catch (Exception e) {
         LOGGER.error(e.getMessage(), e);
      }
   }

   private void onEnterBootloaderClicked() {
      this.bus
         .rpcAsync(
            RemoteControl.INSTANCE.getMethods().getEnterBootloader(),
            Unit.INSTANCE,
            (Consumer<Either<ErrorResult, Unit>>) r -> r.handle(EitherUtils.log(LOGGER, "Entering bootloader failed"), done -> LOGGER.info("Entered bootloader."))
         );
   }

   private void checkSignature(ActionEvent event) {
      CustomFileChooser fileChooser = this.fileChooserFactory.getFileChooserInstance();
      fileChooser.getExtensionFilters().setAll(new ExtensionFilter("CCF", "*.ccf"), new ExtensionFilter("other", "*"));
      File file = fileChooser.showOpenDialog(null);
      if (file != null) {
         try {
            ConfigurationContainerFileRepresentation repr = ConfigurationContainerParser.parse(new FileInputStream(file.getPath()));
            byte[] payload = DigestUtils.sha512(Bytes.concat(repr.getHeader().getBytes(), repr.getPayload()));
            byte[] signature = repr.getSignature();
            List<Bes3Certificate> chain = new CvcDecoder().decodeList(repr.getCertificates());
            byte[] key = chain.get(chain.size() - 1).getBody().getPublicKey().getKey();
            CertificateVerifier.validateCertificateChainStatic(chain).handle(EitherUtils.log(LOGGER), right -> LOGGER.info("Certificate: {}", right));
            LOGGER.info("payload: length: {} data: 0x{}", payload.length, Hex.encodeHexString(payload));
            LOGGER.info("signature: length: {} data: 0x{}", signature.length, Hex.encodeHexString(signature));
            LOGGER.info("key: length: {} data: 0x{}", key.length, Hex.encodeHexString(key));
            boolean result = CertificateVerifier.verifySignature(payload, signature, key);
            LOGGER.info("Verified result: {}", result);
         } catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
         }
      }
   }

   private void installBes2Container() {
      CustomFileChooser fileChooser = this.fileChooserFactory.getFileChooserInstance();
      fileChooser.getExtensionFilters().setAll(new ExtensionFilter("CFF2/3", "*.cff2", "*.cff3"), new ExtensionFilter("other", "*"));
      File file = fileChooser.showOpenDialog(null);
      if (file != null) {
         Either<ErrorResult, CffContainer> container = this.cffParser.parseCff(file.toPath());
         container.andThen(cff -> {
            LOGGER.info("parse result: {}", cff);
            cff.openContainer(fs -> {
               String format = "{}: {} bytes";
               cff.getAllFirmwareData().forEach(d -> LOGGER.info(format, d.getFileName(), cff.getBinaryData(fs, d).length));
               cff.getAllFlashDriverData().forEach(d -> LOGGER.info(format, d.getFileName(), cff.getBinaryData(fs, d).length));
               cff.getAllApplicationData().forEach(d -> LOGGER.info(format, d.getFileName(), cff.getBinaryData(fs, d).length));
               return null;
            });
            this.bikeUpdateServiceBes2.setLastCffContainer(cff);
            return Either.right(Unit.INSTANCE);
         }).handleLeft(EitherUtils.log(LOGGER));
      }
   }

   public void setForceFlashMode(@NotNull ForceFlashMode forceFlashMode) {
      this.forceFlashMode = forceFlashMode;
   }
}
