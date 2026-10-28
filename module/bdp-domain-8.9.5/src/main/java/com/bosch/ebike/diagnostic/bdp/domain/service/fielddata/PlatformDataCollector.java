package com.bosch.ebike.diagnostic.bdp.domain.service.fielddata;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.BdpVersion.Methods.GetCurrentBdpVersion;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformation;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.SystemInformationCollector;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.utils.Display;
import com.bosch.ebike.diagnostic.base.domain.service.systeminformation.utils.DisplayTiming;
import com.bosch.ebike.diagnostic.bdp.domain.service.fielddata.jsondata.FieldDataState;
import com.bosch.ebike.diagnostic.common.bus.Bus;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.TelemetryPlatformsAuiPlatformReportsPlatformData;
import com.bosch.ebike.diagnostic.communication.obc.fielddata.modelPackage.TelemetryPlatformsAuiPlatformReportsPlatformData.PlatformRole;
import com.google.common.collect.Iterables;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import jakarta.xml.bind.DatatypeConverter;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.EnumUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PlatformDataCollector {
   private static final Logger LOGGER = LoggerFactory.getLogger(PlatformDataCollector.class);
   protected static final String BDP_DEFAULT_VERSION_STRING = "0.0.0";
   protected static final String DEFAULT_VALUE = "-";
   protected static final String EDID_SEPARATOR = ";";
   private final Bus bus;
   private final SystemInformationCollector systemInformationCollector;
   private FieldDataState fieldDataState;
   private boolean stateChanged = false;
   private static final BiPredicate<PlatformDataCollector, FieldDataState> MAIN_DATA_HAS_CHANGED = (collector, aFieldDataState) -> aFieldDataState == null
      || !collector.generateMainDataHash().equals(aFieldDataState.getMainDataHash());
   private static final BiPredicate<PlatformDataCollector, FieldDataState> EXTENDED_DATA_HAS_CHANGED = (collector, aFieldDataState) -> aFieldDataState == null
      || !collector.generateExtendedDataHash().equals(aFieldDataState.getExtendedDataHash());

   @Inject
   public PlatformDataCollector(Bus bus, SystemInformationCollector systemInformationCollector) {
      this.bus = bus;
      this.systemInformationCollector = systemInformationCollector;
   }

   public TelemetryPlatformsAuiPlatformReportsPlatformData getData(@Nullable FieldDataState state) {
      this.fieldDataState = state;
      this.stateChanged = false;
      if (MAIN_DATA_HAS_CHANGED.test(this, this.fieldDataState)) {
         String newRandomAui = UUID.randomUUID().toString();
         this.fieldDataState = new FieldDataState(newRandomAui, this.generateMainDataHash(), this.generateExtendedDataHash());
         this.stateChanged = true;
      } else if (EXTENDED_DATA_HAS_CHANGED.test(this, this.fieldDataState)) {
         this.fieldDataState = new FieldDataState(this.fieldDataState.getAui(), this.generateMainDataHash(), this.generateExtendedDataHash());
         this.stateChanged = true;
      }

      return new TelemetryPlatformsAuiPlatformReportsPlatformData(
         this.fieldDataState.getAui(),
         this.osName(),
         this.systemInformationCollector.get(SystemInformation.OPERATION_SYSTEM_VERSION),
         this.systemInformationCollector.get(SystemInformation.OPERATION_SYSTEM_BITNESS),
         this.systemInformationCollector.get(SystemInformation.PROCESSOR_IDENTIFIER),
         this.platformRole(),
         this.systemInformationCollector.get(SystemInformation.GLOBAL_MEMORY_TOTAL),
         this.screenResolutions(),
         this.systemInformationCollector.get(SystemInformation.DISPLAY_SCALING),
         this.systemInformationCollector.get(SystemInformation.DISPLAY_COUNT),
         this.bdpVersion(),
         this.displayEdids()
      );
   }

   public FieldDataState getFieldDataState() {
      return this.fieldDataState;
   }

   public boolean hasStateChanged() {
      return this.stateChanged;
   }

   private String bdpVersion() {
      return this.bus.rpcSync(GetCurrentBdpVersion.INSTANCE).orElse(new Semver("0.0.0")).toString();
   }

   private String osName() {
      return this.systemInformationCollector.get(SystemInformation.OPERATION_SYSTEM_MANUFACTURER)
         + " "
         + this.systemInformationCollector.get(SystemInformation.OPERATION_SYSTEM_FAMILY);
   }

   private List<String> displayEdids() {
      return Arrays.asList(StringUtils.split(this.systemInformationCollector.get(SystemInformation.DISPLAY_EDIDS), ";"));
   }

   private PlatformRole platformRole() {
      return EnumUtils.getEnum(PlatformRole.class, this.systemInformationCollector.get(SystemInformation.PLATFORM_ROLE), PlatformRole.desktop);
   }

   @Nonnull
   private String screenResolutions() {
      String screenResolutions = this.displayEdids()
         .stream()
         .map(this::mapEdidToDisplayTiming)
         .filter(Objects::nonNull)
         .map(displayTiming -> String.format("%dx%d", displayTiming.getPixelsHorizontal(), displayTiming.getPixelsVertical()))
         .collect(Collectors.joining(";"));
      return StringUtils.defaultIfEmpty(screenResolutions, "-");
   }

   private DisplayTiming mapEdidToDisplayTiming(String edid) {
      try {
         return Iterables.getFirst(new Display(DatatypeConverter.parseHexBinary(edid)).getPreferedTiming(), null);
      } catch (IllegalArgumentException e) {
         LOGGER.error("Edid conversion failed", e);
         return null;
      }
   }

   @Nonnull
   private String generateMainDataHash() {
      String infoString = this.osName()
         + this.systemInformationCollector.get(SystemInformation.OPERATION_SYSTEM_VERSION)
         + this.systemInformationCollector.get(SystemInformation.OPERATION_SYSTEM_BITNESS)
         + this.systemInformationCollector.get(SystemInformation.PROCESSOR_IDENTIFIER)
         + this.platformRole().toString()
         + this.systemInformationCollector.get(SystemInformation.GLOBAL_MEMORY_TOTAL);
      return DigestUtils.md5Hex(infoString).toUpperCase();
   }

   @Nonnull
   private String generateExtendedDataHash() {
      String infoString = this.screenResolutions()
         + this.systemInformationCollector.get(SystemInformation.DISPLAY_SCALING)
         + this.systemInformationCollector.get(SystemInformation.DISPLAY_COUNT)
         + this.systemInformationCollector.get(SystemInformation.DISPLAY_EDIDS)
         + this.bdpVersion();
      return DigestUtils.md5Hex(infoString).toUpperCase();
   }
}
