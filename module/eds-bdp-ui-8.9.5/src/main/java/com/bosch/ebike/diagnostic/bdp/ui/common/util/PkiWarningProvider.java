package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.ui.control.callout.BdCalloutProperty;
import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.callout.BdApplicationCalloutTexts;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiComponent;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.DataPoints.CurrentPkis;
import com.google.inject.Inject;
import java.text.MessageFormat;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.StringBinding;
import org.jetbrains.annotations.NotNull;

public class PkiWarningProvider {
   private final Bus bus;
   private final BdApplicationCalloutTexts textProperties;

   @Inject
   public PkiWarningProvider(Bus bus, BdPropertiesFactory propertiesFactory) {
      this.bus = bus;
      this.textProperties = propertiesFactory.createTextProperties(BdApplicationCalloutTexts.class);
   }

   public void showOrHideGeneralPkiWarning(@NotNull BdCalloutProperty bdCalloutPkiWarning, Boolean isInconsistent) {
      this.showOrHideWarningHelper(bdCalloutPkiWarning, isInconsistent, this.getPkiWarningText(null));
   }

   public void showOrHideContainerPkiWarning(@NotNull BdCalloutProperty bdCalloutPkiWarning, Boolean isInconsistent, Set<String> containerPkis) {
      this.showOrHideWarningHelper(bdCalloutPkiWarning, isInconsistent, this.getPkiWarningTextForContainer(containerPkis));
   }

   public StringBinding getPkiWarningTextForContainer(@NotNull Set<String> containerPkis) {
      Set<String> containerPkisUpperCase = containerPkis.stream().map(String::toUpperCase).collect(Collectors.toSet());
      return this.getPkiWarningText(String.join(", ", containerPkisUpperCase));
   }

   private void showOrHideWarningHelper(BdCalloutProperty bdCalloutPkiWarning, Boolean isInconsistent, StringBinding warningStringBinding) {
      bdCalloutPkiWarning.labelTextProperty().unbind();
      bdCalloutPkiWarning.labelTextProperty().set("");
      if (!Boolean.TRUE.equals(isInconsistent)) {
         bdCalloutPkiWarning.visibleProperty().set(false);
         bdCalloutPkiWarning.managedProperty().set(false);
      } else {
         bdCalloutPkiWarning.visibleProperty().set(true);
         bdCalloutPkiWarning.managedProperty().set(true);
         bdCalloutPkiWarning.labelTextProperty().bind(warningStringBinding);
      }
   }

   protected StringBinding getPkiWarningText(String containerPkiNullIfNotWanted) {
      RoleType currentRole = Objects.requireNonNullElse(this.bus.read(CurrentRole.INSTANCE), RoleType.UNKNOWN);
      Map<?, ?> componentMap = Objects.requireNonNullElse(this.bus.read(CurrentPkis.INSTANCE), Map.of());
      Object hsmOrDealerCertificate = currentRole.isIbd() ? componentMap.get(PkiComponent.IBD_LICENSE) : componentMap.get(PkiComponent.HSM);
      EConnectedState bikeConnectionState = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getConnectedState());
      if (bikeConnectionState != null && bikeConnectionState.getConnected()) {
         return containerPkiNullIfNotWanted != null
            ? this.getPkiWarningForConnectedBikeContainer(componentMap, hsmOrDealerCertificate, containerPkiNullIfNotWanted)
            : this.getPkiWarningForConnectedBike(componentMap, hsmOrDealerCertificate);
      } else {
         return containerPkiNullIfNotWanted != null
            ? this.getPkiWarningForDisconnectedBikeContainer(hsmOrDealerCertificate, containerPkiNullIfNotWanted)
            : this.getPkiWarningForDisconnectedBike(componentMap, hsmOrDealerCertificate);
      }
   }

   private StringBinding getPkiWarningForDisconnectedBikeContainer(Object hsmOrDealerCertificate, String containerPkis) {
      StringBinding incompatibleCertificatesNoBike = this.textProperties.incompatibleCertificatesContainer();
      return Bindings.createStringBinding(
         () -> MessageFormat.format(incompatibleCertificatesNoBike.get(), containerPkis, hsmOrDealerCertificate, incompatibleCertificatesNoBike)
      );
   }

   private StringBinding getPkiWarningForConnectedBikeContainer(Map<?, ?> componentMap, Object hsmOrDealerCertificate, String containerPkis) {
      StringBinding incompatibleCertificatesWithBike = this.textProperties.incompatibleCertificatesContainerBikeConnected();
      return Bindings.createStringBinding(
         () -> MessageFormat.format(
            incompatibleCertificatesWithBike.get(),
            componentMap.get(PkiComponent.BIKE),
            containerPkis,
            hsmOrDealerCertificate,
            incompatibleCertificatesWithBike
         )
      );
   }

   private StringBinding getPkiWarningForDisconnectedBike(Map<?, ?> componentMap, Object hsmOrDealerCertificate) {
      StringBinding incompatibleCertificatesNoBike = this.textProperties.incompatibleCertificates();
      return Bindings.createStringBinding(
         () -> MessageFormat.format(
            incompatibleCertificatesNoBike.get(), hsmOrDealerCertificate, componentMap.get(PkiComponent.URL_FILE), incompatibleCertificatesNoBike
         )
      );
   }

   private StringBinding getPkiWarningForConnectedBike(Map<?, ?> componentMap, Object hsmOrDealerCertificate) {
      StringBinding incompatibleCertificatesWithBike = this.textProperties.incompatibleCertificatesBikeConnected();
      return Bindings.createStringBinding(
         () -> MessageFormat.format(
            incompatibleCertificatesWithBike.get(), componentMap.get(PkiComponent.BIKE), hsmOrDealerCertificate, componentMap.get(PkiComponent.URL_FILE)
         ),
         incompatibleCertificatesWithBike
      );
   }
}
