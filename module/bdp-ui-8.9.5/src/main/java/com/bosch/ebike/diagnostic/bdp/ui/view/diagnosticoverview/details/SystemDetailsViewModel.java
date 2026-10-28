package com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.ui.control.bdview.BdViewModel;
import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetailsView.DetailBundle;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiParticipantMixin;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcherArgumentless;
import com.bosch.ebike.diagnostic.bdp.ui.data.details.BdDetailDataWrapper;
import com.bosch.ebike.diagnostic.bdp.ui.view.diagnosticoverview.details.formatter.DiagnosticDetailFormatter;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.domain.common.productname.ProductName.NotAvailable;
import com.bosch.ebike.diagnostic.feature.diagnostic.detail.DiagnosticDetail;
import com.bosch.ebike.diagnostic.feature.diagnostic.overview.Bes3DiagnosticOverviewComponent;
import com.google.inject.Inject;
import com.google.inject.Provider;
import java.util.List;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SystemDetailsViewModel implements BdViewModel {
   private static final Bes3DiagnosticOverviewComponent DUMMY_COMPONENT = new Bes3DiagnosticOverviewComponent(
      RemoteControl.INSTANCE, TYPE_VARIANT.REMOTE_CONTROL_UNKNOWN, true, null, null, NotAvailable.INSTANCE, List.of(), List.of(), false, ""
   );
   @Inject
   protected UiParticipantMixin mixin;
   @Inject
   protected Provider<BdDetailDataWrapper> dataWrapperProvider;
   @Inject
   protected UiThreadDispatcherArgumentless updateDispatcher;
   @Inject
   protected SystemDetailsModel model;
   @Inject
   private DiagnosticDetailFormatter detailConverter;
   private final BooleanProperty isBoschSystemIdErroneous = new SimpleBooleanProperty(false);
   private final ListProperty<DetailBundle> detailBundles = new SimpleListProperty<>(FXCollections.observableArrayList());

   @Override
   public void init() {
      BdViewModel.super.init();
      ListenerHandle.createReadableFor(this.model.getLatestSystemDetails(), this::update).readAndSubscribe();
   }

   @Override
   public void load() {
      BdViewModel.super.load();
      this.model.startSubscriptions();
   }

   @Override
   public void unload() {
      BdViewModel.super.unload();
      this.model.stopSubscriptions();
      this.mixin.getAllOpenSubscriptions().forEach(this.mixin::unsubscribeAll);
   }

   private void update(List<DiagnosticDetail<?>> details) {
      List<? extends BdDetail<?>> bdDetails = details.stream().map(this::toBdDetail).toList();
      DetailBundle bundle = new DetailBundle();
      bundle.getDetailList().addAll(bdDetails);
      this.detailBundles.clear();
      this.detailBundles.setAll(bundle);
   }

   private <T> BdDetail<T> toBdDetail(DiagnosticDetail<T> diagnosticDetail) {
      return this.detailConverter.toBdDetail(DUMMY_COMPONENT, diagnosticDetail);
   }

   public boolean isIsBoschSystemIdErroneous() {
      return this.isBoschSystemIdErroneous.get();
   }

   public BooleanProperty isBoschSystemIdErroneousProperty() {
      return this.isBoschSystemIdErroneous;
   }

   public ObservableList<DetailBundle> getDetailBundles() {
      return this.detailBundles.get();
   }

   public ListProperty<DetailBundle> detailBundlesProperty() {
      return this.detailBundles;
   }
}
