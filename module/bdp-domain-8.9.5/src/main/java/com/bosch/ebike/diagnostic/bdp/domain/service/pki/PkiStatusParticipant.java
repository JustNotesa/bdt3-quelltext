package com.bosch.ebike.diagnostic.bdp.domain.service.pki;

import com.bosch.ebike.bes3.messagebus.CertificateNullable;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbDevice.DeviceType;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData.UsbEventType;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.usb.UsbControl.Events.UsbEvent;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.LicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.DataPoints.CurrentLicenseState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.urls.Urls.Methods.GetUrlsPki;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModule.Methods.GetCurrentCertificate;
import com.bosch.ebike.diagnostic.domain.service.pki.Pki;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiComponent;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.DataPoints.CurrentPkis;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.DataPoints.InconsistentPkiDetected;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.Methods.CertificateToPkiString;
import com.bosch.ebike.diagnostic.domain.service.pki.PkiAddress.Methods.IsContainerPkiInconsistent;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PkiStatusParticipant extends AbstractParticipant {
   private static final Logger LOGGER = LoggerFactory.getLogger(PkiStatusParticipant.class);
   private final PkiParser pkiParser;
   private final Settings settings;
   private final Map<PkiComponent, Pki> componentToPki = new EnumMap<>(
      Map.of(
         PkiComponent.BIKE,
         Pki.NOT_AVAILABLE,
         PkiComponent.HSM,
         Pki.NOT_AVAILABLE,
         PkiComponent.IBD_LICENSE,
         Pki.NOT_AVAILABLE,
         PkiComponent.URL_FILE,
         Pki.NOT_AVAILABLE
      )
   );

   @Inject
   public PkiStatusParticipant(PkiParser pkiParser, Settings settings) {
      super(PkiAddress.INSTANCE, List.of());
      this.pkiParser = pkiParser;
      this.settings = settings;
   }

   @Override
   protected void doInit() {
      this.registerDataPoints();
      this.registerMethods();
      this.updateBikePkiOnConnectionStateChange();
      this.updateHsmPkiOnConnection();
      this.updateIbdLicensePkiOnceValid();
      this.updateUrlFilePki();
      this.updateDataPoints();
      this.updateDataPointsOnRoleChange();
   }

   private void registerDataPoints() {
      this.registerDataPoint(InconsistentPkiDetected.INSTANCE, false);
      this.registerDataPoint(CurrentPkis.INSTANCE, this.componentToPki);
   }

   private void updateDataPointsOnRoleChange() {
      this.subscribeToDataPoint(CurrentRole.INSTANCE, (java.util.function.Consumer) role -> this.updateDataPoints());
   }

   private void registerMethods() {
      this.registerMethod(IsContainerPkiInconsistent.INSTANCE, this::isContainerPkiInconsistent);
      this.registerMethodWrapped(CertificateToPkiString.INSTANCE, this::certificateToPkiString);
   }

   private void updateDataPoints() {
      boolean isInconsistent = this.isInconsistent(this.getPkisInUseForCurrentRole(List.of()));
      this.logInfoOrWarning(isInconsistent);
      this.update(CurrentPkis.INSTANCE, this.componentToPki);
      this.update(InconsistentPkiDetected.INSTANCE, isInconsistent);
   }

   private boolean isInconsistent(@NotNull Set<Pki> pkis) {
      Set<Pki> filteredPkis = pkis.stream().filter(pki -> Pki.NOT_AVAILABLE != pki).collect(Collectors.toSet());
      return filteredPkis.size() > 1;
   }

   @NotNull
   private Set<Pki> getPkisInUseForCurrentRole(List<Predicate<Entry<PkiComponent, Pki>>> additionalFilters) {
      additionalFilters = new ArrayList<>(additionalFilters);
      additionalFilters.add(this.createRoleBasedFilter());
      return this.getFilteredPkis(additionalFilters);
   }

   private Predicate<Entry<PkiComponent, Pki>> createRoleBasedFilter() {
      RoleType currentRole = Objects.requireNonNullElse(this.getBus().read(CurrentRole.INSTANCE), RoleType.UNKNOWN);
      return currentRole.isIbd() ? e -> e.getKey() != PkiComponent.HSM : e -> e.getKey() != PkiComponent.IBD_LICENSE;
   }

   private Set<Pki> getFilteredPkis(List<Predicate<Entry<PkiComponent, Pki>>> additionalFilters) {
      Predicate<Entry<PkiComponent, Pki>> filter = additionalFilters.stream().reduce(Predicate::and).orElse(x -> true);
      return this.componentToPki.entrySet().stream().filter(filter).map(Entry::getValue).collect(Collectors.toSet());
   }

   private void logInfoOrWarning(boolean isInconsistent) {
      if (isInconsistent) {
         LOGGER.error("Used PKIs are inconsistent. In use: {}", this.componentToPki);
      } else {
         LOGGER.info("PKIs are consistent.");
      }
   }

   private void updateBikePkiOnConnectionStateChange() {
      this.subscribeToDataPointAndRead(RemoteControl.INSTANCE.getDataPoints().getComponentConnectedAndFullyReadOut(), this::updateBikePkiOnceAvailable);
   }

   private void updateBikePkiOnceAvailable(Boolean isConnected) {
      if (Boolean.TRUE.equals(isConnected)) {
         CertificateNullable certificate = this.bus.read(RemoteControl.INSTANCE.getDataPoints().getRootCertificate());
         if (certificate != null) {
            Pki pki = this.pkiParser.parsePki(certificate.getValue());
            this.updatePkiEntry(PkiComponent.BIKE, pki);
         } else {
            LOGGER.warn("Could not get bike license, will skip PKI check.");
            this.updatePkiEntry(PkiComponent.BIKE, Pki.NOT_AVAILABLE);
         }
      } else {
         this.updatePkiEntry(PkiComponent.BIKE, Pki.NOT_AVAILABLE);
      }
   }

   private void updateHsmPkiOnConnection() {
      this.extractPkiOfCurrentHsm();
      this.subscribe(UsbEvent.INSTANCE, this::handleUsbEvent);
   }

   private void handleUsbEvent(UsbEventData usbEventData) {
      if (usbEventData != null && usbEventData.getUsbDevice().getDeviceType() == DeviceType.YUBI) {
         if (usbEventData.getEventType() == UsbEventType.CONNECTED) {
            this.extractPkiOfCurrentHsm();
         } else {
            this.updatePkiEntry(PkiComponent.HSM, Pki.NOT_AVAILABLE);
         }
      }
   }

   private void extractPkiOfCurrentHsm() {
      this.bus.rpcSync(GetCurrentCertificate.INSTANCE).handle(ignore -> {
         LOGGER.warn("Could not get HSM dongle license, will skip PKI check.");
         this.updatePkiEntry(PkiComponent.HSM, Pki.NOT_AVAILABLE);
      }, cert -> {
         Pki pki = this.pkiParser.parsePki(cert);
         this.updatePkiEntry(PkiComponent.HSM, pki);
      });
   }

   private void updateIbdLicensePkiOnceValid() {
      this.subscribeToDataPointAndRead(CurrentLicenseState.INSTANCE, state -> {
         if (state == LicenseState.LICENSE_VALID) {
            this.updatePkiForIbdLicense();
         } else {
            this.updatePkiEntry(PkiComponent.IBD_LICENSE, Pki.NOT_AVAILABLE);
         }
      });
   }

   private void updatePkiForIbdLicense() {
      this.bus.rpcSync(com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.IbdLicense.Methods.GetCurrentCertificate.INSTANCE).handle(error -> {
         LOGGER.warn("Could not get IBD license, will skip PKI check.");
         this.updatePkiEntry(PkiComponent.IBD_LICENSE, Pki.NOT_AVAILABLE);
      }, bes3Certificate -> {
         Pki pki = this.pkiParser.parsePki(bes3Certificate);
         this.updatePkiEntry(PkiComponent.IBD_LICENSE, pki);
      });
   }

   protected void updatePkiEntry(PkiComponent component, Pki newValue) {
      this.componentToPki.put(component, newValue);
      this.updateDataPoints();
   }

   private void updateUrlFilePki() {
      this.bus.rpcSync(GetUrlsPki.INSTANCE).handle(e -> {
         LOGGER.warn("Could not get IBD license, will skip PKI check.");
         this.updatePkiEntry(PkiComponent.URL_FILE, Pki.NOT_AVAILABLE);
      }, pkiAsString -> {
         Pki pki = pkiAsString == null ? Pki.NOT_AVAILABLE : Pki.valueOf(pkiAsString);
         this.updatePkiEntry(PkiComponent.URL_FILE, pki);
      });
   }

   private Either<ErrorResult, Boolean> isContainerPkiInconsistent(Set<? extends String> containerPkis) {
      if (this.settings.get(Setting.SkipContainerPkiChecks)) {
         LOGGER.trace("Skipping container pki check due to setting");
         return Either.right(false);
      }

      if (containerPkis == null) {
         return Either.left(InvalidArgument.INSTANCE);
      }

      Set<Pki> pkis = containerPkis.stream().map(this.pkiParser::parsePki).collect(Collectors.toSet());
      Set<Pki> pkisWithoutUrlFile = this.getPkisInUseForCurrentRole(List.of(e -> e.getKey() != PkiComponent.URL_FILE));
      pkis.addAll(pkisWithoutUrlFile);
      return Either.right(this.isInconsistent(pkis));
   }

   private String certificateToPkiString(byte[] certificateAsBytes) {
      return this.pkiParser.parsePki(certificateAsBytes).toString();
   }
}
