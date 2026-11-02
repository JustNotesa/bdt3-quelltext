package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.style.BdFormatter;
import com.bosch.ebike.diagnostic.base.ui.style.LanguageWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.concurrent.UIExecutor;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.KmhMphUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.MilliMeterInchUnitSystemWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.unitconversions.TemperatureUnitWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.common.view.diagnosticoverview.details.ComponentDetailsViewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter.DiagnosticDetailFormatter;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetails;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetailsGroup;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.DiagnosticOverviewComponent;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlinx.coroutines.flow.Flow;

public class ComponentDetailsViewModel implements BdViewModel {
   @Inject
   protected UiParticipantMixin mixin;
   @Inject
   protected UIExecutor uiExecutor;
   @Inject
   protected BdFormatter formatter;
   @Inject
   protected LanguageWrapper languageWrapper;
   @Inject
   protected TemperatureUnitWrapper temperatureUnitWrapper;
   @Inject
   protected MilliMeterInchUnitSystemWrapper unitSystemWrapper;
   @Inject
   protected KmhMphUnitSystemWrapper kmhMphUnitSystemWrapper;
   @Inject
   private DiagnosticDetailFormatter detailConverter;
   private final StringProperty headingTextProperty = new SimpleStringProperty();
   private final ObjectProperty<RoleType> currentRole = new SimpleObjectProperty<>();
   private final BooleanProperty isBoschSystemIdErroneous = new SimpleBooleanProperty(false);
   private final ListProperty<DetailBundle> detailBundles = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final ComponentDetailsViewTexts componentDetailsViewTexts;
   ComponentDetailsModel model;

   @Inject
   private ComponentDetailsViewModel(
      @Assisted Flow<DiagnosticDetails> diagnosableFlow, ComponentDetailsModel.Provider modelFactory, BdPropertiesFactory propertiesFactory
   ) {
      this.model = modelFactory.get(diagnosableFlow);
      this.componentDetailsViewTexts = propertiesFactory.createTextProperties(ComponentDetailsViewTexts.class);
   }

   @Override
   public void init() {
      BdViewModel.super.init();
      this.model.init();
      ListenerHandle.createReadableFor(this.model.getLatestDetails(), this::updateValues).subscribe();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.model.startSubscriptions();
      this.mixin.subscribeToDataPointFromUi(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), isConnected -> {
         if (isConnected) {
            this.updateValues();
         }
      });
      this.mixin.subscribeToDataPointAndReadFromUi(CurrentRole.INSTANCE, roleType -> {
         this.currentRole.set(roleType);
         this.updateValues();
      });
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.model.stopSubscriptions();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
   }

   private void updateValues() {
      this.getDetailBundles().clear();
      DiagnosticDetails diagnosticDetails = this.model.getLatestDetails().getValue();
      if (diagnosticDetails != null) {
         this.getDetailBundles().addAll(this.createDetailBundles(diagnosticDetails));
      }
   }

   private List<DetailBundle> createDetailBundles(DiagnosticDetails diagnosticDetails) {
      ArrayList<DetailBundle> bundles = new ArrayList<>();

      for (DiagnosticDetailsGroup group : diagnosticDetails.getGroups()) {
         if (!group.getDetails().isEmpty()) {
            DetailBundle bundle = switch (group.getType()) {
               case MANUFACTURE_INFORMATION -> new DetailBundle(this.componentDetailsViewTexts.manufacturerInformation());
               case COMPONENT_INFORMATION -> new DetailBundle(this.componentDetailsViewTexts.componentInformation());
               case COMPONENT_SETTINGS -> new DetailBundle(this.componentDetailsViewTexts.componentSettings());
               case ESHIFT_INFORMATION -> new DetailBundle(this.componentDetailsViewTexts.eShiftInformation());
               case FEATURE_PROPERTY -> null;
            };
            if (bundle != null) {
               List<? extends BdDetail<?>> details = group.getDetails()
                  .stream()
                  .map(diagnosticDetail -> this.toBdDetail(diagnosticDetails.getBase(), (DiagnosticDetail<?>)diagnosticDetail))
                  .toList();
               bundle.getDetailList().addAll(details);
               bundles.add(bundle);
            }
         }
      }

      return bundles;
   }

   private <T> BdDetail<T> toBdDetail(DiagnosticOverviewComponent base, DiagnosticDetail<T> diagnosticDetail) {
      return this.detailConverter.toBdDetail(base, diagnosticDetail);
   }

   public BooleanProperty isBoschSystemIdErroneousProperty() {
      return this.isBoschSystemIdErroneous;
   }

   public StringProperty headingTextProperty() {
      return this.headingTextProperty;
   }

   public ObservableList<DetailBundle> getDetailBundles() {
      return this.detailBundles.get();
   }

   public ListProperty<DetailBundle> detailBundlesProperty() {
      return this.detailBundles;
   }

   public interface Provider {
      ComponentDetailsViewModel get(Flow<DiagnosticDetails> infoFlow);
   }
}
