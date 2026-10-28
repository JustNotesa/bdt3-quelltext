package com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.ProfileAddress.DataPoints.Profile;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.obc.UserProfileData;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.view.profile.details.oem.oemdetails.OemDetailsViewModel;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.OemUserProfileBrandDto;
import com.bosch.ebike.diagnostic.communication.obc.partner.modelPackage.OemUserProfileOemDto;
import com.google.inject.Inject;
import java.util.List;
import java.util.stream.Collectors;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ManufacturerDetailsViewModel implements BdViewModel {
   @Inject
   protected UiParticipantMixin participantMixin;
   private final ObservableList<OemDetailsViewModel> oemDetailsViewModelList = FXCollections.observableArrayList();
   private final List<OemUserProfileOemDto> oemDtoList = FXCollections.observableArrayList();
   private final ManufacturerDetailsViewTexts textProperties;

   @Inject
   public ManufacturerDetailsViewModel(BdPropertiesFactory propertiesFactory) {
      this.textProperties = propertiesFactory.createTextProperties(ManufacturerDetailsViewTexts.class);
   }

   @Override
   public void init() {
      this.participantMixin.subscribeToDataPointAndReadFromUi(Profile.INSTANCE, this::onProfileUpdate);
   }

   private void onProfileUpdate(UserProfileData profileDto) {
      this.oemDetailsViewModelList.clear();
      this.oemDtoList.clear();
      if (profileDto != null
         && profileDto.getOem() != null
         && profileDto.getOem().getAffiliateGroups() != null
         && !profileDto.getOem().getAffiliateGroups().isEmpty()) {
         profileDto.getOem().getAffiliateGroups().forEach(affiliatedGroupDto -> this.oemDtoList.addAll(affiliatedGroupDto.getOems()));

         for (OemUserProfileOemDto oem : this.oemDtoList) {
            OemDetailsViewModel oemDetailsViewModel = new OemDetailsViewModel();
            List<String> brandList = oem.getBrands().stream().map(OemUserProfileBrandDto::getName).collect(Collectors.toList());
            ObservableList<String> observableBrandsList = FXCollections.observableArrayList(brandList);
            oemDetailsViewModel.getManufacturerDetailsValueProperty().setValue(oem.getName());
            oemDetailsViewModel.getBrandsProperty().itemsProperty().get().setAll(observableBrandsList.sorted());
            this.oemDetailsViewModelList.add(oemDetailsViewModel);
         }
      }
   }

   public ObservableList<OemDetailsViewModel> displayedOemsList() {
      return this.oemDetailsViewModelList;
   }

   public ManufacturerDetailsViewTexts textProperties() {
      return this.textProperties;
   }
}
