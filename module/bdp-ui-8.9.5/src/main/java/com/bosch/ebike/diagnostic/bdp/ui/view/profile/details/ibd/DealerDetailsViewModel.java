package com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.ibd;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.Filesystem.Methods.IbdLogo;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.domain.framework.util.BdFiles;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.property.BdLabelTextReadOnlyProperty;
import com.bosch.ebike.diagnostic.base.ui.property.BdLinkProperty;
import com.bosch.ebike.diagnostic.base.ui.system.FileChooserFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.ImageFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.util.FileChooserFactoryFactory;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.IbdUserProfileShopDto;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Action;
import de.saxsys.mvvmfx.utils.commands.Command;
import de.saxsys.mvvmfx.utils.commands.DelegateCommand;
import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;
import javafx.stage.FileChooser.ExtensionFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DealerDetailsViewModel implements BdViewModel {
   private static final Logger LOGGER = LoggerFactory.getLogger(DealerDetailsViewModel.class);
   private static final double LOGO_MAX_WIDTH = 200.0;
   private static final double LOGO_MAX_HEIGHT = 110.0;
   private final BdLabelTextReadOnlyProperty customerNumber = new BdLabelTextReadOnlyProperty();
   private final BdLabelTextReadOnlyProperty dealerName = new BdLabelTextReadOnlyProperty();
   private final BooleanProperty isCompanyLogoPlaceholderVisibleManaged = new SimpleBooleanProperty();
   private final BooleanProperty isCompanyLogoVisibleManaged = new SimpleBooleanProperty();
   private final ObjectProperty<Image> companyLogo = new SimpleObjectProperty<>();
   private final BdLinkProperty addCompanyLogo = new BdLinkProperty();
   private final BdLinkProperty removeCompanyLogo = new BdLinkProperty();
   private final Command addCompanyLogoAction;
   private final Command removeCompanyLogoAction;
   private final DealerDetailsViewTexts textProperties;
   private final UiParticipantMixin uiParticipantMixin;
   private final BdFiles files;
   private final ImageFactory imageFactory;
   private final FileChooserFactory fileChooserFactory;

   @Inject
   public DealerDetailsViewModel(
      BdPropertiesFactory propertiesFactory,
      BdFiles bdFiles,
      ImageFactory imageFactory,
      FileChooserFactoryFactory fileChooserFactoryFactory,
      UiParticipantMixin uiParticipantMixin
   ) {
      this.textProperties = propertiesFactory.createTextProperties(DealerDetailsViewTexts.class);
      this.uiParticipantMixin = uiParticipantMixin;
      this.files = bdFiles;
      this.imageFactory = imageFactory;
      this.fileChooserFactory = this.createFileChooserFactory(fileChooserFactoryFactory);
      this.addCompanyLogoAction = this.createAddCompanyLogoAction();
      this.removeCompanyLogoAction = this.createRemoveCompanyLogoAction();
   }

   @Override
   public void init() {
      this.bindStaticTexts();
      this.initVisibilities();
      this.loadLogoSync();
      this.uiParticipantMixin.subscribeToDataPointAndReadFromUi(Profile.INSTANCE, this::updateDataFields);
   }

   private void bindStaticTexts() {
      this.customerNumber.titleTextProperty().bind(this.textProperties.customerNumberHeading());
      this.dealerName.titleTextProperty().bind(this.textProperties.dealerNameHeading());
      this.addCompanyLogo.textProperty().bind(this.textProperties.addLogo());
      this.removeCompanyLogo.textProperty().bind(this.textProperties.removeLogo());
   }

   private void initVisibilities() {
      this.isCompanyLogoPlaceholderVisibleManaged.bind(this.companyLogo.isNull());
      this.isCompanyLogoVisibleManaged.bind(this.companyLogo.isNotNull());
      this.addCompanyLogo.managedProperty().bind(this.addCompanyLogo.visibleProperty());
      this.removeCompanyLogo.managedProperty().bind(this.removeCompanyLogo.visibleProperty());
      this.addCompanyLogo.visibleProperty().bind(this.isCompanyLogoPlaceholderVisibleManaged);
      this.removeCompanyLogo.visibleProperty().bind(this.isCompanyLogoVisibleManaged);
   }

   private void callConsumerWithLogoPath(Consumer<Path> consumer) {
      this.uiParticipantMixin
         .getBus()
         .rpcSync(IbdLogo.INSTANCE, null)
         .handle(errorResult -> LOGGER.warn("Failed to receive location of company logo: '{}'", errorResult), consumer);
   }

   private void copyLogoToProfileSync(File imageFile) {
      this.callConsumerWithLogoPath(path -> this.saveLogo(imageFile, path));
   }

   private void deleteLogoFileSync() {
      this.callConsumerWithLogoPath(this::deleteLogo);
   }

   private void loadLogoSync() {
      this.callConsumerWithLogoPath(this::loadLogo);
   }

   private void updateDataFields(UserProfileData userProfile) {
      String customerNumberStr = null;
      String dealerNameStr = null;
      if (userProfile != null) {
         IbdUserProfileDto ibd = userProfile.getIbd();
         if (ibd != null) {
            IbdUserProfileShopDto shopDto = ibd.getShop();
            if (shopDto != null) {
               customerNumberStr = shopDto.getCustomerNumber();
               dealerNameStr = shopDto.getName();
            } else {
               LOGGER.warn("No shop attribute assigned to the profile");
            }
         } else {
            LOGGER.warn("No IBD attribute assigned to the profile");
         }
      } else {
         LOGGER.error("Failed to access profile data");
      }

      this.customerNumber.valueTextProperty().set(customerNumberStr);
      this.dealerName.valueTextProperty().set(dealerNameStr);
   }

   private FileChooserFactory createFileChooserFactory(FileChooserFactoryFactory fileChooserFactoryFactory) {
      FileChooserFactory factory = fileChooserFactoryFactory.createFactory(false);
      ExtensionFilter filter = new ExtensionFilter("Images", "*.png", "*.jpeg", "*.jpg", "*.bmp");
      factory.setExtensionFilters(List.of(filter));
      return factory;
   }

   private Command createAddCompanyLogoAction() {
      return new DelegateCommand(() -> new Action() {
         @Override
         protected void action() throws Exception {
            DealerDetailsViewModel.LOGGER.info("Execute 'add logo' action");
            File imageFile = DealerDetailsViewModel.this.fileChooserFactory.getFileChooserInstance().showOpenDialog(null);
            if (Objects.nonNull(imageFile)) {
               DealerDetailsViewModel.LOGGER.debug("Load '{}' as logo", imageFile);
               Image image = DealerDetailsViewModel.this.imageFactory.create(imageFile.toURI().toURL().toString(), 200.0, 110.0, true, false);
               DealerDetailsViewModel.this.copyLogoToProfileSync(imageFile);
               DealerDetailsViewModel.this.companyLogo.set(image);
            }
         }
      });
   }

   private Command createRemoveCompanyLogoAction() {
      return new DelegateCommand(() -> new Action() {
         @Override
         protected void action() {
            DealerDetailsViewModel.LOGGER.info("Execute 'remove logo' action");
            DealerDetailsViewModel.this.deleteLogoFileSync();
            DealerDetailsViewModel.this.companyLogo.set(null);
         }
      });
   }

   private void loadLogo(Path path) {
      if (this.files.exists(path, LinkOption.NOFOLLOW_LINKS)) {
         try {
            LOGGER.debug("Load company logo from '{}'", path);
            Image image = this.imageFactory.create(path.toUri().toURL().toString(), 200.0, 110.0, true, false);
            this.companyLogo.set(image);
         } catch (MalformedURLException ex) {
            LOGGER.warn("Loading Logo failed.", ex);
         }
      }
   }

   private void saveLogo(File imageFile, Path target) {
      try {
         LOGGER.debug("Save '{}' to '{}'", imageFile, target);
         this.files.copy(imageFile.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
      } catch (IOException ex) {
         LOGGER.warn("Saving logo failed.", ex);
      }
   }

   private void deleteLogo(Path path) {
      if (this.files.exists(path, LinkOption.NOFOLLOW_LINKS)) {
         try {
            LOGGER.debug("Delete logo '{}'", path);
            this.files.delete(path);
         } catch (IOException ex) {
            LOGGER.warn("Deleting logo failed.", ex);
         }
      }
   }

   public BdLabelTextReadOnlyProperty customerNumberProperty() {
      return this.customerNumber;
   }

   public BdLabelTextReadOnlyProperty dealerNameProperty() {
      return this.dealerName;
   }

   public BooleanProperty isCompanyLogoPlaceholderVisibleManagedProperty() {
      return this.isCompanyLogoPlaceholderVisibleManaged;
   }

   public BooleanProperty isCompanyLogoVisibleManagedProperty() {
      return this.isCompanyLogoVisibleManaged;
   }

   public ObjectProperty<Image> companyLogoProperty() {
      return this.companyLogo;
   }

   public BdLinkProperty addCompanyLogoProperty() {
      return this.addCompanyLogo;
   }

   public BdLinkProperty removeCompanyLogoProperty() {
      return this.removeCompanyLogo;
   }

   public Command addCompanyLogoAction() {
      return this.addCompanyLogoAction;
   }

   public Command removeCompanyLogoAction() {
      return this.removeCompanyLogoAction;
   }

   public DealerDetailsViewTexts textProperties() {
      return this.textProperties;
   }
}
