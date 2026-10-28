package com.bosch.ebike.diagnostic.bdp.ui.view.profile;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.google.inject.Inject;
import de.saxsys.mvvmfx.utils.commands.Command;
import java.util.Optional;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ProfileViewModel implements BdViewModel {
   private final ObservableList<ProfileViewModel.EmbeddedViews> displayedViews = FXCollections.observableArrayList();
   private final ProfileViewTexts textProperties;
   private final ProfileModel profileModel;
   private Optional<Command> closeAction = Optional.empty();

   @Inject
   public ProfileViewModel(BdPropertiesFactory propertiesFactory, ProfileModel profileModel) {
      this.textProperties = propertiesFactory.createTextProperties(ProfileViewTexts.class);
      this.profileModel = profileModel;
   }

   @Override
   public void init() {
      this.profileModel.startSubscriptions();
      ListenerHandle.<Context>createReadableFor(
            this.profileModel.getContextProperty(), curr -> this.onUserRoleChange(curr, this.profileModel.getMayUseGeneralProfile().get())
         )
         .readAndSubscribe();
      ListenerHandle.<Boolean>createReadableFor(
            this.profileModel.getMayUseGeneralProfile(), curr -> this.onUserRoleChange(this.profileModel.getContextProperty().get(), curr)
         )
         .readAndSubscribe();
   }

   void onUserRoleChange(Context context, boolean mayUseGeneralProfile) {
      if (context != null) {
         if (context.equals(Context.IBD) && mayUseGeneralProfile) {
            this.displayedViews.setAll(ProfileViewModel.EmbeddedViews.LOGIN, ProfileViewModel.EmbeddedViews.IBD_DETAILS, ProfileViewModel.EmbeddedViews.SITE);
         } else if (context.equals(Context.OEM) && mayUseGeneralProfile) {
            this.displayedViews
               .setAll(ProfileViewModel.EmbeddedViews.LOGIN, ProfileViewModel.EmbeddedViews.DONGLE_ID, ProfileViewModel.EmbeddedViews.OEM_DETAILS);
         } else if (context.equals(Context.SP) && mayUseGeneralProfile) {
            this.displayedViews
               .setAll(ProfileViewModel.EmbeddedViews.LOGIN, ProfileViewModel.EmbeddedViews.DONGLE_ID, ProfileViewModel.EmbeddedViews.SP_DETAILS);
         } else {
            this.displayedViews.setAll(ProfileViewModel.EmbeddedViews.LOGIN);
         }
      }
   }

   public ObservableList<ProfileViewModel.EmbeddedViews> displayedViews() {
      return this.displayedViews;
   }

   public ProfileViewTexts textProperties() {
      return this.textProperties;
   }

   public void setCloseAction(Command action) {
      this.closeAction = Optional.of(action);
   }

   public Optional<Command> closeAction() {
      return this.closeAction;
   }

   enum EmbeddedViews {
      LOGIN,
      IBD_DETAILS,
      SITE,
      DONGLE_ID,
      OEM_DETAILS,
      SP_DETAILS;
   }
}
