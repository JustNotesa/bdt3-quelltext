package com.bosch.ebike.diagnostic.bdp.ui.bct.view.details;

import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.bct.common.bct.BctBbpModel;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.BctOverviewTexts;
import com.bosch.ebike.diagnostic.bdp.ui.bct.view.details.formatter.BctDetailFormatter;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties.TxtProperties;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetail;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctHardwareDetails;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDetailId.Soc;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import com.bosch.ebike.diagnostic.feature.common.detail.DetailGroup;
import com.google.inject.Inject;
import com.google.inject.assistedinject.Assisted;
import java.util.Collection;
import java.util.function.Function;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import kotlin.Pair;
import kotlinx.coroutines.flow.Flow;

public class BctComponentDetailsViewModel implements BdViewModel {
   private final Function<DetailGroup, StringBinding> detailGroupToHeadingMapper;
   @Inject
   protected UiParticipantMixin mixin;
   @Inject
   private BctDetailFormatter detailConverter;
   @Inject
   private BctBbpModel bctBbpModel;
   private final StringProperty headingTextProperty = new SimpleStringProperty();
   private final ListProperty<DetailBundle> detailBundles = new SimpleListProperty<>(FXCollections.observableArrayList());
   private final BctDomainElement bctDomainElement;
   BctComponentDetailsModel model;
   private final BctOverviewTexts bctOverviewTexts;

   @Inject
   private BctComponentDetailsViewModel(
      @Assisted BctDomainElement bctDomainElement,
      @Assisted Flow<BctHardwareDetails> bctFlow,
      BctComponentDetailsModel.Provider modelFactory,
      BdPropertiesFactory propertiesFactory
   ) {
      this.bctDomainElement = bctDomainElement;
      this.model = modelFactory.get(bctFlow);
      TxtProperties txtProperties = propertiesFactory.createTextProperties(TxtProperties.class);
      this.detailGroupToHeadingMapper = detailGroup -> {
         return switch (detailGroup) {
            case MANUFACTURE_INFO -> txtProperties.manufacturerInformation();
            case COMPONENT_INFO -> txtProperties.componentInformation();
            case GUARANTEE_INFO -> Bindings.createStringBinding(() -> "");
         };
      };
      this.bctOverviewTexts = propertiesFactory.createTextProperties(BctOverviewTexts.class);
   }

   @Override
   public void init() {
      BdViewModel.super.init();
      this.model.init();
      ListenerHandle.createReadableFor(this.model.getLatestDetails(), this::updateValues).subscribe();
      ListenerHandle.createReadableFor(this.bctBbpModel.getSpecialState(), this::updateValues).readAndSubscribe();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.model.startSubscriptions();
      this.bctBbpModel.startSubscriptions();
      if (this.bctDomainElement == BctDomainElement.BATTERY) {
         this.bctBbpModel.connectBattery(error -> {}, this::updateValuesFromUi);
      }
   }

   private void updateValuesFromUi() {
      this.mixin.getUiExecutor().execute(this::updateValues);
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.model.stopSubscriptions();
      this.bctBbpModel.stopSubscriptions();
   }

   private synchronized void updateValues() {
      this.getDetailBundles().clear();
      BctHardwareDetails bctHwDetails = this.model.getLatestDetails().getValue();
      if (bctHwDetails != null) {
         bctHwDetails.getGroups().asMap().forEach((detailGroup, hwDetails) -> {
            DetailBundle detailBundle = this.createDetailBundle(detailGroup, (Collection<BctDetail<?>>)hwDetails);
            if (!detailBundle.getDetailList().isEmpty()) {
               this.getDetailBundles().add(detailBundle);
            }
         });
      }
   }

   private DetailBundle createDetailBundle(DetailGroup detailGroup, Collection<BctDetail<?>> hwDetails) {
      DetailBundle bundle = new DetailBundle(this.detailGroupToHeadingMapper.apply(detailGroup));
      ObservableList<BdDetail<?>> details = bundle.getDetailList();
      hwDetails.stream().map(hwDetail -> this.detailConverter.toBdDetail((BctDetail<?>)hwDetail)).forEach(details::add);
      ObjectProperty<Pair<BctOperationStatus, Boolean>> opState = this.bctBbpModel.getOperationState();
      if (opState != null && opState.get().getFirst().equals(BctOperationStatus.MEASUREMENT_FINISHED)) {
         bundle.getDetailList()
            .stream()
            .filter(bdDetail -> bdDetail.getNodeId().equals(Soc.INSTANCE.getName()))
            .forEach(bdDetail -> bdDetail.tooltipProperty().bind(this.bctOverviewTexts.socAfterDischargeTootTip()));
      }

      return bundle;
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
      BctComponentDetailsViewModel get(BctDomainElement bctDomainElement, Flow<BctHardwareDetails> bctFlow);
   }
}
