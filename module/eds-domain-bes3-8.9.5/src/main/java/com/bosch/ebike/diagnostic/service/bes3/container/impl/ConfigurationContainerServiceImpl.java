package com.bosch.ebike.diagnostic.service.bes3.container.impl;

import com.bosch.ebike.bes3.ConfigurationContainer;
import com.bosch.ebike.bes3.ConfigurationContainer.Builder;
import com.bosch.ebike.bes3.ConfigurationContainer.ConfigurationContainerType;
import com.bosch.ebike.bes3.ConfigurationContainer.DataPoints;
import com.bosch.ebike.bes3.ConfigurationContainer.DeviceIdentification;
import com.bosch.ebike.bes3.ConfigurationContainer.MetaData;
import com.bosch.ebike.bes3.messagebus.ApplicationIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.BikeCategoryConfiguration;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.BleCentralBookmarkParameter;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifier;
import com.bosch.ebike.bes3.messagebus.BleDeviceId;
import com.bosch.ebike.bes3.messagebus.BooleanMessage;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.Int8Message;
import com.bosch.ebike.bes3.messagebus.Language;
import com.bosch.ebike.bes3.messagebus.MacAddress;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.SafeShortString;
import com.bosch.ebike.bes3.messagebus.SafeUint16;
import com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10;
import com.bosch.ebike.bes3.messagebus.String200Message;
import com.bosch.ebike.bes3.messagebus.String30Message;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumMessage;
import com.bosch.ebike.bes3.messagebus.Uint16Message;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor100Message;
import com.bosch.ebike.bes3.messagebus.Uint32Message;
import com.bosch.ebike.bes3.messagebus.Uint8Message;
import com.bosch.ebike.bes3.messagebus.Uint8NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.UnitEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.BleDeviceAddressTypeEnumType.BleDeviceAddressTypeEnum;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumType.MultiPurposePortConfigurationEnum;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumType.SpeedSourceConfigurationEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Errors.MissingBikeDetails;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ConfigurationContainer.Errors.PayloadLengthExceeded;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.Configuration.PowerPortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.AntiLockBrakeSystem;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.DriveUnit;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Components.RemoteControl;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.MessageBusConversionsKt;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Gear;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.SpeedRegion;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.CalibrationType;
import com.bosch.ebike.diagnostic.common.common.ConversionsKt;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.file.Resource.Direct;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistryService;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriverProvider;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BduAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduApplicationWithName;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerService;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService;
import com.bosch.ebike.messagebus.ArgumentLessCallableDataPoint;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.DataPointExtensionsKt;
import com.bosch.ebike.messagebus.MessageBus;
import com.bosch.ebike.messagebus.internal.Addressable;
import com.google.common.base.Strings;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.protobuf.ByteString;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.util.JsonFormat;
import com.google.protobuf.util.JsonFormat.Printer;
import com.vdurmont.semver4j.Semver;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.codec.digest.DigestUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00e8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 ^2\u00020\u00012\u00020\u0002:\u0001^B/\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u001e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0016H\u0002J?\u0010\u0014\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u0017\"\u0004\b\u0001\u0010\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u0002H\u0017\u0012\u0004\u0012\u0002H\u00180\u00192\b\u0010\u001a\u001a\u0004\u0018\u0001H\u0017H\u0002\u00a2\u0006\u0002\u0010\u001bJ3\u0010\u0014\u001a\u00020\u0011\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001c2\b\u0010\u001a\u001a\u0004\u0018\u0001H\u0018H\u0002\u00a2\u0006\u0002\u0010\u001dJC\u0010\u001e\u001a\u00020\u000f\"\u0004\b\u0000\u0010\u00182\u0006\u0010\u001f\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00180\u001c2\b\u0010\u001a\u001a\u0004\u0018\u0001H\u00182\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002\u00a2\u0006\u0002\u0010#J \u0010$\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010%\u001a\u00020&2\u0006\u0010\u001a\u001a\u00020'H\u0002J*\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u000200H\u0002J0\u00101\u001a\u00020\u000f2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00102\u001a\u0002032\u0006\u0010*\u001a\u00020+H\u0002J(\u00104\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00102\u001a\u0002032\u0006\u00105\u001a\u000206H\u0002J0\u00107\u001a\u0002062\u0006\u00108\u001a\u00020+2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00109\u001a\u00020:H\u0002J \u0010;\u001a\u0002062\u0006\u00108\u001a\u00020+2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J(\u0010<\u001a\u00020\u000f2\u0006\u0010/\u001a\u0002002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00102\u001a\u000203H\u0002J$\u0010=\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0>2\u0006\u0010A\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0016J$\u0010B\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020C0>2\u0006\u0010A\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0016J4\u0010D\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0>2\u0006\u0010E\u001a\u00020C2\u0006\u0010F\u001a\u00020C2\u0006\u0010G\u001a\u00020C2\u0006\u0010H\u001a\u00020CH\u0002J8\u0010I\u001a\u001a\u0012\u0004\u0012\u00020?\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020C\u0012\u0004\u0012\u00020C0J0>2\u0006\u0010E\u001a\u00020C2\u0006\u0010F\u001a\u00020C2\u0006\u0010K\u001a\u00020LH\u0002J\u000e\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020CJ\u0010\u0010P\u001a\u00020C2\u0006\u0010F\u001a\u00020CH\u0002J$\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020C0>2\u0006\u0010R\u001a\u00020+2\u0006\u0010/\u001a\u000200H\u0002J\u000e\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020VJ\b\u0010W\u001a\u00020\u000fH\u0014J\u001a\u0010X\u001a\u00020!2\u0006\u00108\u001a\u00020+2\b\u00109\u001a\u0004\u0018\u00010:H\u0002J\u001a\u0010Y\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020Z2\b\u0010[\u001a\u0004\u0018\u00010\\H\u0002J\u0014\u0010]\u001a\u00020\u000f*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006_",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/impl/ConfigurationContainerServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerService;",
         "securityModuleDriverProvider",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;",
         "messageBus",
         "Lcom/bosch/ebike/messagebus/MessageBus;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "resourceRegistryService",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;",
         "bdu",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;",
         "(Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriverProvider;Lcom/bosch/ebike/messagebus/MessageBus;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;)V",
         "addAbsDataPoints",
         "",
         "dataPoints",
         "Lcom/bosch/ebike/bes3/ConfigurationContainer$DataPoints$Builder;",
         "configData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "addDataPoint",
         "dataPoint",
         "Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "S",
         "T",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "data",
         "(Lcom/bosch/ebike/bes3/ConfigurationContainer$DataPoints$Builder;Lcom/bosch/ebike/messagebus/CallableDataPoint;Ljava/lang/Object;)Lcom/bosch/ebike/bes3/ConfigurationContainer$DataPoints$Builder;",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "(Lcom/bosch/ebike/bes3/ConfigurationContainer$DataPoints$Builder;Lcom/bosch/ebike/messagebus/DataPoint;Ljava/lang/Object;)Lcom/bosch/ebike/bes3/ConfigurationContainer$DataPoints$Builder;",
         "addDataPointIfVersionCompatible",
         "containerDataPoints",
         "currentVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "minimumVersion",
         "(Lcom/bosch/ebike/bes3/ConfigurationContainer$DataPoints$Builder;Lcom/bosch/ebike/messagebus/DataPoint;Ljava/lang/Object;Lcom/vdurmont/semver4j/Semver;Lcom/vdurmont/semver4j/Semver;)V",
         "addDataPointRaw",
         "address",
         "Lcom/bosch/ebike/messagebus/internal/Addressable;",
         "Lcom/google/protobuf/ByteString;",
         "addDataPoints",
         "Lcom/bosch/ebike/bes3/ConfigurationContainer$Builder;",
         "componentVersions",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "builder",
         "forComponent",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "config",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
         "addDuDataPoints",
         "container",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "addDuDataPointsLowPrio",
         "extraInfo",
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/impl/CcfLowPrioDataPointValues;",
         "addDuDataPointsWithProductionContainer",
         "duVersions",
         "productionContainer",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
         "addDuDataPointsWithoutProductionContainer",
         "addRemoteControlDataPoints",
         "buildConfigurationContainer",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "component",
         "buildConfigurationContainerForBackup",
         "",
         "buildOverallContainer",
         "headerBytes",
         "payloadBytes",
         "signatureBytes",
         "certificateChain",
         "calculateChecksum",
         "Lkotlin/Pair;",
         "driver",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/SecurityModuleDriver;",
         "createBookmark",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralBookmarkParameter;",
         "macString",
         "createHeader",
         "createPayload",
         "identificationData",
         "createUnBookmark",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
         "id",
         "",
         "doInit",
         "getTargetDuSwVersion",
         "logDataPointInfo",
         "",
         "messageData",
         "Lcom/google/protobuf/Message;",
         "configurePowerPorts",
         "Companion",
         "eds-domain-bes3"
   }
)
public final class ConfigurationContainerServiceImpl extends AbstractService implements ConfigurationContainerService {
   @NotNull
   public static final ConfigurationContainerServiceImpl.Companion Companion = new ConfigurationContainerServiceImpl.Companion(null);
   @NotNull
   private final SecurityModuleDriverProvider securityModuleDriverProvider;
   @NotNull
   private final MessageBus messageBus;
   @NotNull
   private final Settings settings;
   @NotNull
   private final ResourceRegistryService resourceRegistryService;
   @NotNull
   private final Bes3BduAdapter bdu;
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationContainerServiceImpl.class);
   public static final int HEADER_SIZE = 15;
   public static final int SIGNATURE_SIZE = 64;
   public static final byte CONTAINER_FORMAT_VERSION = 4;

   @Inject
   private ConfigurationContainerServiceImpl(
      SecurityModuleDriverProvider securityModuleDriverProvider,
      MessageBus messageBus,
      Settings settings,
      ResourceRegistryService resourceRegistryService,
      Bes3BduAdapter bdu
   ) {
      super(CollectionsKt.listOf(resourceRegistryService));
      this.securityModuleDriverProvider = securityModuleDriverProvider;
      this.messageBus = messageBus;
      this.settings = settings;
      this.resourceRegistryService = resourceRegistryService;
      this.bdu = bdu;
   }

   @Override
   protected void doInit() {
   }

   private final Either<ErrorResult, byte[]> createPayload(IdentificationData identificationData, CompleteConfiguration config) {
      UUID uuid = UUID.randomUUID();
      Builder payloadBuilder = ConfigurationContainer.newBuilder();
      com.bosch.ebike.bes3.ConfigurationContainer.MetaData.Builder metaDataBuilderRaw = MetaData.newBuilder();
      Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
      com.bosch.ebike.bes3.ConfigurationContainer.MetaData.Builder metaData = metaDataBuilderRaw.setContainerId(ByteString.copyFrom(ConversionsKt.toByteBuffer(uuid)))
         .setContainerType(ConfigurationContainerType.CONFIGURATION)
         .setProductCode(identificationData.getProductCode())
         .setMinimumReleaseId(0);
      String partNumber = identificationData.getPartNumber();
      String serialNumber = identificationData.getSerialNumber();
      boolean partNumberMayBeMissing = identificationData.getInBootloader();
      com.bosch.ebike.bes3.ConfigurationContainer.DeviceIdentification.Builder deviceIdentification = DeviceIdentification.newBuilder();
      deviceIdentification.setSerialNumber(serialNumber);
      if (partNumber != null) {
         deviceIdentification.setPartNumber(partNumber);
      } else if (!partNumberMayBeMissing) {
         Either missingBikeDetailsResult = Either.left(MissingBikeDetails.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(missingBikeDetailsResult, "left(ConfigurationContai\u2026rrors.MissingBikeDetails)");
         return missingBikeDetailsResult;
      }

      metaData.addDeviceIds(deviceIdentification.build());
      payloadBuilder.setMeta(metaData.build());
      Intrinsics.checkNotNullExpressionValue(payloadBuilder, "payloadBuilder");
      payloadBuilder = this.addDataPoints(identificationData, payloadBuilder, Bike.getComponent(identificationData.getProductCode()), config);
      byte[] payloadBytes = payloadBuilder.build().toByteArray();
      Either payloadResult;
      if (payloadBytes.length + 15 > 32767) {
         payloadResult = Either.left(PayloadLengthExceeded.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(payloadResult, "{\n      Either.left(Conf\u2026loadLengthExceeded)\n    }");
      } else {
         payloadResult = Either.right(payloadBytes);
         Intrinsics.checkNotNullExpressionValue(payloadResult, "right(payloadBytes)");
      }

      return payloadResult;
   }

   private final byte[] createHeader(byte[] payloadBytes) {
      byte[] headerBytes = new byte[15];
      ByteBuffer header = ByteBuffer.wrap(headerBytes);
      header.order(ByteOrder.LITTLE_ENDIAN);
      String headerMagic = "BES3CONFIG";
      Charset charset = StandardCharsets.UTF_8;
      Intrinsics.checkNotNullExpressionValue(StandardCharsets.UTF_8, "UTF_8");
      byte[] headerMagicBytes = headerMagic.getBytes(charset);
      Intrinsics.checkNotNullExpressionValue(headerMagicBytes, "this as java.lang.String).getBytes(charset)");
      header.put(headerMagicBytes);
      LOGGER.info("Use container format version: {}", (byte)4);
      header.put((byte)4);
      header.putShort((short)(payloadBytes.length + 15));
      header.putShort((short)(payloadBytes.length + 15 + 64));
      return headerBytes;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> buildConfigurationContainerForBackup(@NotNull IdentificationData component, @NotNull CompleteConfiguration config) {
      Intrinsics.checkNotNullParameter(component, "component");
      Intrinsics.checkNotNullParameter(config, "config");
      AbstractService this_$iv = this;

      Either containerResult;
      try {
         Either payloadResult = this.createPayload(component, config)
            .mapRight(lp$0 -> ConfigurationContainerServiceImpl.buildConfigurationContainerForBackup$lambda$1$lambda$0(this, lp$0));
         Intrinsics.checkNotNullExpressionValue(payloadResult, "createPayload(component,\u2026es\n      totalBytes\n    }");
         return payloadResult;
      } catch (Throwable e$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
            Either interruptedResult = Either.left(new Interrupted(msg$iv));
            Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            containerResult = interruptedResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
            Either exceptionThrownResult = Either.left(new ExceptionThrown(e$iv));
            Intrinsics.checkNotNullExpressionValue(exceptionThrownResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            containerResult = exceptionThrownResult;
         }
      }

      return containerResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Resource> buildConfigurationContainer(@NotNull IdentificationData component, @NotNull CompleteConfiguration config) {
      Intrinsics.checkNotNullParameter(component, "component");
      Intrinsics.checkNotNullParameter(config, "config");
      AbstractService this_$iv = this;

      Either containerResult;
      try {
         Either payloadResult = this.createPayload(component, config).andThen(lp$0 -> ConfigurationContainerServiceImpl.buildConfigurationContainer$lambda$7$lambda$6(this, lp$0));
         Intrinsics.checkNotNullExpressionValue(payloadResult, "createPayload(component,\u2026)\n        }\n      }\n    }");
         return payloadResult;
      } catch (Throwable e$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv, e$iv);
            Either interruptedResult = Either.left(new Interrupted(msg$iv));
            Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            containerResult = interruptedResult;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
            Either exceptionThrownResult = Either.left(new ExceptionThrown(e$iv));
            Intrinsics.checkNotNullExpressionValue(exceptionThrownResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            containerResult = exceptionThrownResult;
         }
      }

      return containerResult;
   }

   private final Either<ErrorResult, Resource> buildOverallContainer(byte[] headerBytes, byte[] payloadBytes, byte[] signatureBytes, byte[] certificateChain) {
      MessageDigest checksumBuilder = DigestUtils.getSha256Digest();
      checksumBuilder.update(headerBytes);
      checksumBuilder.update(payloadBytes);
      checksumBuilder.update(signatureBytes);
      String checksumString = Hex.encodeHexString(checksumBuilder.digest());
      if (checksumString.length() < 32) {
         Either checksumTooShortResult = Either.left(new ExceptionThrown(new Exception("Checksum too short! " + checksumString)));
         Intrinsics.checkNotNullExpressionValue(checksumTooShortResult, "left(ExceptionThrown(Exc\u2026hort! $checksumString\")))");
         return checksumTooShortResult;
      }

      Intrinsics.checkNotNullExpressionValue(checksumString, "checksumString");
      String checksumPrefix = checksumString.substring(0, 32);
      Intrinsics.checkNotNullExpressionValue(checksumPrefix, "this as java.lang.String\u2026ing(startIndex, endIndex)");
      String checksumFileName = checksumPrefix + ".ccf";
      byte[] allBytes = new byte[headerBytes.length + payloadBytes.length + signatureBytes.length + certificateChain.length];
      System.arraycopy(headerBytes, 0, allBytes, 0, headerBytes.length);
      System.arraycopy(payloadBytes, 0, allBytes, headerBytes.length, payloadBytes.length);
      System.arraycopy(signatureBytes, 0, allBytes, headerBytes.length + payloadBytes.length, signatureBytes.length);
      System.arraycopy(certificateChain, 0, allBytes, headerBytes.length + payloadBytes.length + signatureBytes.length, certificateChain.length);
      if (this.settings.get(Setting.DebugSaveCcfToDisk)) {
         try {
            Path file = Files.createTempFile("", ".ccf");
            Files.write(file, allBytes);
            LOGGER.info("Wrote {}", file);
         } catch (Exception e) {
            LOGGER.warn("Error saving ccf for debug", e);
         }
      }

      Direct resource = new Direct(checksumFileName, allBytes);
      Either resourceResult = Either.right(resource);
      Intrinsics.checkNotNullExpressionValue(resourceResult, "right(resource)");
      return resourceResult;
   }

   private final Either<ErrorResult, Pair<byte[], byte[]>> calculateChecksum(byte[] headerBytes, byte[] payloadBytes, SecurityModuleDriver driver) {
      MessageDigest checksumBuilder = DigestUtils.getSha512Digest();
      checksumBuilder.update(headerBytes);
      checksumBuilder.update(payloadBytes);
      byte[] checksum = checksumBuilder.digest();
      Either signatureResult = driver.signEddsa(checksum)
         .guard(ConfigurationContainerServiceImpl::calculateChecksum$lambda$8, ConfigurationContainerServiceImpl::calculateChecksum$lambda$9)
         .and(driver.getCertificateChain());
      Intrinsics.checkNotNullExpressionValue(signatureResult, "driver\n      .signEddsa(\u2026(driver.certificateChain)");
      return signatureResult;
   }

   private final Builder addDataPoints(IdentificationData componentVersions, Builder builder, Component forComponent, CompleteConfiguration config) {
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints = DataPoints.newBuilder();
      ConfigurationData configData = config.getConfiguration();
      BikeProductionData container = config.getBikeProductionData();
      if (forComponent == DriveUnit.INSTANCE) {
         Intrinsics.checkNotNullExpressionValue(dataPoints, "dataPoints");
         this.addDuDataPoints(config, dataPoints, configData, container, componentVersions);
         CcfLowPrioDataPointValues lowPrioValuesRaw;
         if (config.getBikeProductionData().isEditWithoutContainer()) {
            lowPrioValuesRaw = this.addDuDataPointsWithoutProductionContainer(componentVersions, config, dataPoints);
         } else {
            ProductionContainerData productionContainerData = config.getProductionContainer();
            Intrinsics.checkNotNull(productionContainerData);
            lowPrioValuesRaw = this.addDuDataPointsWithProductionContainer(componentVersions, config, dataPoints, configData, productionContainerData);
         }

         CcfLowPrioDataPointValues lowPrioValues = lowPrioValuesRaw;
         this.addDuDataPointsLowPrio(dataPoints, configData, container, lowPrioValues);
      } else if (forComponent == RemoteControl.INSTANCE) {
         Intrinsics.checkNotNullExpressionValue(dataPoints, "dataPoints");
         this.addRemoteControlDataPoints(config, dataPoints, configData, container);
      } else if (forComponent == AntiLockBrakeSystem.INSTANCE) {
         Intrinsics.checkNotNullExpressionValue(dataPoints, "dataPoints");
         this.addAbsDataPoints(dataPoints, configData);
      }

      builder.setUnencrypted(dataPoints);
      return builder;
   }

   private final void addAbsDataPoints(com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints, ConfigurationData configData) {
      com.bosch.ebike.messagebus.MessageBus.AntiLockBrakeSystem c = this.messageBus.getAntiLockBrakeSystem();
      DataPoint dataPoint = c.getFrontBrakeDiscSize();
      com.bosch.ebike.bes3.messagebus.SafeUint16.Builder safeUint16Builder = SafeUint16.newBuilder();
      Integer frontBrakeDiscDiameter = configData.getFrontBrakeDiscDiameter();
      Intrinsics.checkNotNull(frontBrakeDiscDiameter);
      safeUint16Builder = safeUint16Builder.setValue(frontBrakeDiscDiameter);
      Short checksum = configData.getFrontBrakeDiscDiameterChecksum();
      Intrinsics.checkNotNull(checksum);
      this.addDataPoint(dataPoints, dataPoint, safeUint16Builder.setChecksum(65535 & checksum).build());
      dataPoint = c.getFrontBrakeFoundation();
      com.bosch.ebike.bes3.messagebus.SafeShortString.Builder safeShortStringBuilder = SafeShortString.newBuilder().setType(configData.getFrontBrakeDiscCalliper());
      checksum = configData.getFrontBrakeDiscCalliperChecksum();
      Intrinsics.checkNotNull(checksum);
      this.addDataPoint(dataPoints, dataPoint, safeShortStringBuilder.setChecksum(65535 & checksum).build());
      this.addDataPoint(
         dataPoints,
         c.getAbsCalibrationType(),
         SafeShortString.newBuilder().setType(configData.getAbsCalibration()).setChecksum(65535 & configData.getAbsCalibrationChecksum()).build()
      );
      dataPoint = c.getFrontWheelCircumference();
      com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10.Builder safeUint16NormFactor10Builder = SafeUint16NormFactor10.newBuilder();
      Double frontWheelCircumference = configData.getFrontWheelCircumference();
      Intrinsics.checkNotNull(frontWheelCircumference);
      com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10.Builder safeUint16NormFactor10ValueBuilder = safeUint16NormFactor10Builder.setValue((int)(frontWheelCircumference * 10));
      checksum = configData.getFrontWheelCircumferenceChecksum();
      Intrinsics.checkNotNull(checksum);
      this.addDataPoint(dataPoints, dataPoint, safeUint16NormFactor10ValueBuilder.setChecksum(65535 & checksum).build());
      if (CalibrationType.hasBrakeHoses(configData.getAbsCalibration())) {
         if (Objects.nonNull(configData.getBrakeHoseLengthFromMasterCylinder()) && Objects.nonNull(configData.getBrakeHoseLengthFromMasterCylinderChecksum())) {
            this.addDataPoint(
               dataPoints,
               c.getBrakeHoseLengthFromMasterCylinderToFrontAntiLockBrakeSystem(),
               SafeUint16.newBuilder()
                  .setValue(configData.getBrakeHoseLengthFromMasterCylinder())
                  .setChecksum(65535 & configData.getBrakeHoseLengthFromMasterCylinderChecksum())
                  .build()
            );
         }

         if (Objects.nonNull(configData.getBrakeHoseLengthFromCaliper()) && Objects.nonNull(configData.getBrakeHoseLengthFromCaliperChecksum())) {
            this.addDataPoint(
               dataPoints,
               c.getBrakeHoseLengthFromFrontAntiLockBrakeSystemToWheelCaliper(),
               SafeUint16.newBuilder()
                  .setValue(configData.getBrakeHoseLengthFromCaliper())
                  .setChecksum(65535 & configData.getBrakeHoseLengthFromCaliperChecksum())
                  .build()
            );
         }
      }
   }

   private final void addRemoteControlDataPoints(
      CompleteConfiguration config,
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints,
      ConfigurationData configData,
      BikeProductionData container
   ) {
      com.bosch.ebike.messagebus.MessageBus.RemoteControl c = this.messageBus.getRemoteControl();
      this.addDataPoint(dataPoints, c.getTimeFormat(), TimeFormatEnumMessage.newBuilder().setValue(configData.getTimeFormat()).build());
      this.addDataPoint(dataPoints, c.getUnits(), UnitEnumMessage.newBuilder().setValue(configData.getLengthUnit()).build());
      if (Objects.nonNull(config.getBikeId())) {
         DataPoint bikeIdDataPoint = c.getBikeId();
         UUID bikeId = config.getBikeId();
         this.addDataPoint(dataPoints, bikeIdDataPoint, bikeId != null ? MessageBusConversionsKt.toUuid(bikeId) : null);
      }

      this.addDataPoint(dataPoints, c.getLanguage(), Language.newBuilder().setValue(configData.getDisplayLanguage()).build());

      for (Integer bleDeviceId : container.getSuperfluousBleDevices()) {
         CallableDataPoint<BleCentralPeripheralIdentifier, Unit> bleCentralUnbookmarkDataPoint = c.getBleCentralUnbookmark();
         Intrinsics.checkNotNullExpressionValue(bleDeviceId, "bleDeviceId");
         this.addDataPoint(dataPoints, bleCentralUnbookmarkDataPoint, this.createUnBookmark(bleDeviceId));
      }

      for (byte[] macBytes : container.getBleMacAddresses()) {
         CallableDataPoint<BleCentralBookmarkParameter, com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifierNullable> bleCentralBookmarkDataPoint = c.getBleCentralBookmark();
         Intrinsics.checkNotNullExpressionValue(macBytes, "macBytes");
         this.addDataPoint(dataPoints, bleCentralBookmarkDataPoint, this.createBookmark(macBytes));
      }
   }

   @NotNull
   public final BleCentralPeripheralIdentifier createUnBookmark(int id) {
      BleCentralPeripheralIdentifier bleCentralPeripheralIdentifier = BleCentralPeripheralIdentifier.newBuilder().setValue(id).build();
      Intrinsics.checkNotNullExpressionValue(bleCentralPeripheralIdentifier, "newBuilder().setValue(id).build()");
      return bleCentralPeripheralIdentifier;
   }

   @NotNull
   public final BleCentralBookmarkParameter createBookmark(@NotNull byte[] macString) {
      Intrinsics.checkNotNullParameter(macString, "macString");
      ByteString byteString = ByteString.copyFrom(macString, 0, 6);
      MacAddress macAddress = MacAddress.newBuilder().setValue(byteString).build();
      com.bosch.ebike.bes3.messagebus.BleCentralBookmarkParameter.Builder builder = BleCentralBookmarkParameter.newBuilder().setBleAddress(macAddress);
      if (macString.length == 9) {
         BleDeviceAddressTypeEnum addressType = BleDeviceAddressTypeEnum.forNumber(macString[6]);
         int vendorId = macString[7] & 255;
         int componentId = macString[8] & 255;
         BleDeviceId bleDeviceID = BleDeviceId.newBuilder().setVendorId(vendorId).setComponentId(componentId).build();
         builder.setBleAddress(macAddress).setBleAddressType(addressType).setDeviceId(bleDeviceID);
      }

      BleCentralBookmarkParameter bleCentralBookmarkParameter = builder.build();
      Intrinsics.checkNotNullExpressionValue(bleCentralBookmarkParameter, "builder.build()");
      return bleCentralBookmarkParameter;
   }

   private final void addDuDataPointsLowPrio(
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints,
      ConfigurationData configData,
      BikeProductionData container,
      CcfLowPrioDataPointValues extraInfo
   ) {
      com.bosch.ebike.messagebus.MessageBus.DriveUnit c = this.messageBus.getDriveUnit();
      DataPoint oemFreeTextFieldDataPoint = c.getOemFreeTextField();
      com.bosch.ebike.bes3.messagebus.String30Message.Builder string30MessageBuilder = String30Message.newBuilder();
      String note = container.getNote();
      if (note == null) {
         note = "";
      }

      this.addDataPoint(dataPoints, oemFreeTextFieldDataPoint, string30MessageBuilder.setValue(note).build());
      this.addDataPoint(dataPoints, c.getAddingAssistModesLocked(), !Intrinsics.areEqual(true, configData.getAssistModesConfigurableIbd()));
      this.addDataPoint(dataPoints, c.getOemManufacturingLocation(), String30Message.newBuilder().setValue(configData.getProductionSite()).build());
      String manufacturingLine = this.settings.get(Setting.ProductionLocation);
      if (manufacturingLine != null) {
         this.addDataPoint(dataPoints, c.getOemManufacturingLine(), String30Message.newBuilder().setValue(manufacturingLine).build());
      }

      this.addDataPoint(dataPoints, c.getRequiredAssistModesUpper(), extraInfo.getAssistModesHigher());
      this.addDataPoint(dataPoints, c.getFrontAntiLockBrakeSystemAssembled(), Intrinsics.areEqual(true, configData.getAbsBuiltIn()));
   }

   private final void addDuDataPoints(
      CompleteConfiguration config,
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints,
      ConfigurationData configData,
      BikeProductionData container,
      IdentificationData componentVersions
   ) {
      com.bosch.ebike.messagebus.MessageBus.DriveUnit c = this.messageBus.getDriveUnit();
      this.addDataPoint(
         dataPoints,
         c.getBikeLightConfigurationOem(),
         BikeLightConfigurationOem.newBuilder()
            .setBikeLightAvailableOem(Intrinsics.areEqual(true, configData.getLightAttached()))
            .setBikeLightConfigurable(Intrinsics.areEqual(true, configData.getLightConfigurableIbd()))
            .setBikeLightConfiguration(
               Intrinsics.areEqual(true, configData.getLightAttached()) ? configData.getLightStatus() : BikeLightConfigurationEnum.LIGHT_ALWAYS_OFF
            )
            .build()
      );
      if (Intrinsics.areEqual(true, configData.getLightAttached())) {
         DataPoint bikeLightPowerDataPoint = c.getBikeLightPower();
         com.bosch.ebike.bes3.messagebus.Uint8NormFactor10Message.Builder uint8NormFactor10MessageBuilder = Uint8NormFactor10Message.newBuilder();
         com.bosch.ebike.messagebus.MessageBus.DriveUnit.Companion bikeLightCompanion = com.bosch.ebike.messagebus.MessageBus.DriveUnit.Companion;
         Double lightPower = configData.getLightPower();
         Intrinsics.checkNotNull(lightPower);
         this.addDataPoint(dataPoints, bikeLightPowerDataPoint, uint8NormFactor10MessageBuilder.setValue(bikeLightCompanion.denormalizeBikeLightPower(lightPower)).build());
      }

      DataPoint dataPoint = c.getMaximumGearRatio();
      com.bosch.ebike.bes3.messagebus.Uint16NormFactor100Message.Builder uint16NormFactor100MessageBuilder = Uint16NormFactor100Message.newBuilder();
      com.bosch.ebike.messagebus.MessageBus.DriveUnit.Companion maxGearRatioCompanion = com.bosch.ebike.messagebus.MessageBus.DriveUnit.Companion;
      Double doubleValue = configData.getMaxGearTransmissionRatio();
      Intrinsics.checkNotNull(doubleValue);
      this.addDataPoint(dataPoints, dataPoint, uint16NormFactor100MessageBuilder.setValue(maxGearRatioCompanion.denormalizeMaximumGearRatio(doubleValue)).build());
      dataPoint = c.getRearWheelCircumferenceOem();
      com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10.Builder safeUint16NormFactor10Builder = SafeUint16NormFactor10.newBuilder();
      double normFactor = 10;
      doubleValue = configData.getRearWheelCircumferenceOem();
      Intrinsics.checkNotNull(doubleValue);
      com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10.Builder safeUint16NormFactor10ValueBuilder = safeUint16NormFactor10Builder.setValue((int)(normFactor * doubleValue));
      Short rearWheelCircumferenceChecksum = configData.getRearWheelCircumferenceChecksum();
      Intrinsics.checkNotNull(rearWheelCircumferenceChecksum);
      this.addDataPoint(dataPoints, dataPoint, safeUint16NormFactor10ValueBuilder.setChecksum(65535 & rearWheelCircumferenceChecksum).build());
      com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration.Builder oemSpeedSourceConfigurationBuilder = OemSpeedSourceConfiguration.newBuilder()
         .setOemSpeedSource(configData.getSpeedSource())
         .setSpeedSourceConfigurableByIbd(false);
      if (configData.getSecondSpeedSource() != null && configData.getSecondSpeedSource() != SpeedSourceConfigurationEnum.SPEED_SOURCE_NOT_CONFIGURED) {
         oemSpeedSourceConfigurationBuilder.setOemSecondSpeedSource(configData.getSecondSpeedSource()).setOemSecondSpeedSourceRequired(true);
      }

      this.addDataPoint(dataPoints, c.getOemSpeedSourceConfiguration(), oemSpeedSourceConfigurationBuilder.build());
      if (Objects.nonNull(config.getBikeId())) {
         dataPoint = c.getBikeId();
         UUID bikeId = config.getBikeId();
         this.addDataPoint(dataPoints, dataPoint, bikeId != null ? MessageBusConversionsKt.toUuid(bikeId) : null);
      }

      String batteryKeyLockNumber = container.getBatteryKeyLockNumber();
      if (Objects.nonNull(batteryKeyLockNumber)) {
         this.addDataPoint(dataPoints, c.getBatteryKeyLockNumber(), String30Message.newBuilder().setValue(batteryKeyLockNumber).build());
      }

      this.addDataPoint(dataPoints, c.getOemBikeId(), String30Message.newBuilder().setValue(container.getBikeId()).build());
      this.addDataPoint(dataPoints, c.getOemManufacturingDate(), container.getManufactureDate());
      this.addDataPoint(
         dataPoints,
         c.getBikeCategoryConfiguration(),
         BikeCategoryConfiguration.newBuilder().setCategory(configData.getBikeCategory()).setChecksum(65535 & configData.getBikeCategoryChecksum()).build()
      );
      Stream brcAssistModes = config.getConfiguration()
         .getAssistModes()
         .stream()
         .filter(ConfigurationContainerServiceImpl::addDuDataPoints$lambda$10)
         .limit(4L);
      dataPoint = c.getActiveAssistModes();
      Stream mappedAssistModes = brcAssistModes.map(lp$0 -> ConfigurationContainerServiceImpl.addDuDataPoints$lambda$11((com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.AssistModeData)lp$0));
      Intrinsics.checkNotNullExpressionValue(mappedAssistModes, "brcAssistModes.map { obj\u2026idInProductionContainer }");
      this.addDataPoint(dataPoints, dataPoint, DriveUnit.createPaddedAssistModeIdentifierArray(mappedAssistModes));
      Semver targetDuSwVersion = this.getTargetDuSwVersion(componentVersions, config.getProductionContainer());
      dataPoint = c.getOemBikeModelId();
      String200Message oemBikeModelIdMessage = String200Message.newBuilder().setValue(Strings.nullToEmpty(container.getOemBikeModelId())).build();
      Semver minOemBikeModelIdVersion = Firmware.BDU_FIRST_MY23_VERSION_WITH_OEM_BIKE_MODEL_ID;
      Intrinsics.checkNotNullExpressionValue(Firmware.BDU_FIRST_MY23_VERSION_WITH_OEM_BIKE_MODEL_ID, "BDU_FIRST_MY23_VERSION_WITH_OEM_BIKE_MODEL_ID");
      this.addDataPointIfVersionCompatible(dataPoints, dataPoint, oemBikeModelIdMessage, targetDuSwVersion, minOemBikeModelIdVersion);
   }

   private final void configurePowerPorts(
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder $this$configurePowerPorts, ConfigurationData configData
   ) {
      com.bosch.ebike.messagebus.MessageBus.DriveUnit c = this.messageBus.getDriveUnit();
      this.addDataPoint(
         $this$configurePowerPorts,
         c.getOemPortConfiguration(),
         OemPortConfiguration.newBuilder()
            .setOemHighPowerPortActive(configData.getHighPowerPortStatus() == PowerPortStatus.ACTIVE)
            .setOemLowPowerPortActive(configData.getLowPowerPortStatus() == PowerPortStatus.ACTIVE)
            .setHighPowerPortConfigurableByIbd(Intrinsics.areEqual(true, configData.getHighPowerPortConfigurableIbd()))
            .setLowPowerPortConfigurableByIbd(Intrinsics.areEqual(true, configData.getLowPowerPortConfigurableIbd()))
            .build()
      );
   }

   private final CcfLowPrioDataPointValues addDuDataPointsWithoutProductionContainer(
      IdentificationData duVersions, CompleteConfiguration config, com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints
   ) {
      com.bosch.ebike.messagebus.MessageBus.DriveUnit c = this.messageBus.getDriveUnit();
      BduApplicationWithName gear = this.bdu.getGearshiftApplicationAvailable().getValue();
      BduApplicationWithName product = this.bdu.getProductApplicationAvailable().getValue();
      BduApplicationWithName speedRegion = this.bdu.getRegioSpeedApplicationAvailable().getValue();
      String brandIdentifier = this.bdu.getOemBrandIdentifier().getValue();
      String brandName = this.bdu.getOemBrandName().getValue();
      if (gear == null || product == null || speedRegion == null || brandIdentifier == null || brandName == null) {
         String errorMessage = "DU could not be read!";
         throw new IllegalArgumentException(errorMessage.toString());
      }

      if (Bike.hasMultiPurposePort(duVersions.getProductCode())) {
         MultiPurposePortConfigurationEnum multiPurposePortConfiguration;
         DataPoint oemMultiPurposePortConfigurationDataPoint;
         com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration.Builder oemMultiPurposePortConfigurationBuilder;
         label39: {
            oemMultiPurposePortConfigurationDataPoint = c.getOemMultiPurposePortConfiguration();
            oemMultiPurposePortConfigurationBuilder = OemMultiPurposePortConfiguration.newBuilder();
            MultiPurposePortStatus multiPurposePortStatus = config.getConfiguration().getMultiPurposePortStatus();
            if (multiPurposePortStatus != null) {
               multiPurposePortConfiguration = multiPurposePortStatus.getMbValue();
               if (multiPurposePortConfiguration != null) {
                  break label39;
               }
            }

            multiPurposePortConfiguration = MultiPurposePortStatus.DEACTIVATED.getMbValue();
         }

         oemMultiPurposePortConfigurationBuilder = oemMultiPurposePortConfigurationBuilder.setMultiPurposePortConfiguration(multiPurposePortConfiguration);
         Boolean multiPurposePortConfigurable = config.getConfiguration().getMultiPurposePortConfigurableIbd();
         OemMultiPurposePortConfiguration oemMultiPurposePortConfiguration = oemMultiPurposePortConfigurationBuilder.setMultiPurposePortConfigurableByIbd(multiPurposePortConfigurable == null ? true : multiPurposePortConfigurable).build();
         Semver duSoftwareVersion = duVersions.getSoftwareVersion();
         Semver minMppCompatibilityVersion = Firmware.BDU_FIRST_MY23_VERSION_WITH_MPP_COMPATIBILITY;
         Intrinsics.checkNotNullExpressionValue(Firmware.BDU_FIRST_MY23_VERSION_WITH_MPP_COMPATIBILITY, "BDU_FIRST_MY23_VERSION_WITH_MPP_COMPATIBILITY");
         this.addDataPointIfVersionCompatible(dataPoints, oemMultiPurposePortConfigurationDataPoint, oemMultiPurposePortConfiguration, duSoftwareVersion, minMppCompatibilityVersion);
      } else {
         this.configurePowerPorts(dataPoints, config.getConfiguration());
      }

      this.addDataPoint(
         dataPoints,
         c.getGearshiftApplicationRequired(),
         ApplicationIdentifier.newBuilder()
            .setConfigId(ConfigId.newBuilder().setValue(gear.getConfigId()).build())
            .setConfigVersion(gear.getConfigVersion())
            .build()
      );
      this.addDataPoint(
         dataPoints,
         c.getProductApplicationRequired(),
         ApplicationIdentifier.newBuilder()
            .setConfigId(ConfigId.newBuilder().setValue(product.getConfigId()).build())
            .setConfigVersion(product.getConfigVersion())
            .build()
      );
      this.addDataPoint(
         dataPoints,
         c.getRegioSpeedApplicationRequired(),
         ApplicationIdentifier.newBuilder()
            .setConfigId(ConfigId.newBuilder().setValue(speedRegion.getConfigId()).build())
            .setConfigVersion(speedRegion.getConfigVersion())
            .build()
      );
      List bduAssistModes = config.getConfiguration()
         .getAssistModes()
         .stream()
         .filter(ConfigurationContainerServiceImpl::addDuDataPointsWithoutProductionContainer$lambda$13)
         .map(ConfigurationContainerServiceImpl::addDuDataPointsWithoutProductionContainer$lambda$14)
         .collect(Collectors.toList());
      com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier.Builder assistModesLowerBuilder = ArrayOf8AssistModeIdentifier.newBuilder();
      Stream assistModesLower = bduAssistModes.stream().limit(8L);
      assistModesLower.forEach(lp$0 -> ConfigurationContainerServiceImpl.addDuDataPointsWithoutProductionContainer$lambda$15(assistModesLowerBuilder, (com.bosch.ebike.bes3.messagebus.ApplicationIdentifier)lp$0));
      this.addDataPoint(dataPoints, c.getRequiredAssistModesLower(), assistModesLowerBuilder.build());
      com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier.Builder assistModesHigherBuilder = ArrayOf8AssistModeIdentifier.newBuilder();
      Stream assistModesHigher = bduAssistModes.stream().skip(8L);
      assistModesHigher.forEach(lp$0 -> ConfigurationContainerServiceImpl.addDuDataPointsWithoutProductionContainer$lambda$16(assistModesHigherBuilder, (com.bosch.ebike.bes3.messagebus.ApplicationIdentifier)lp$0));
      this.addDataPoint(dataPoints, c.getOemBrandIdentifier(), String30Message.newBuilder().setValue(brandIdentifier).build());
      this.addDataPoint(dataPoints, c.getOemBrandName(), String30Message.newBuilder().setValue(brandName).build());
      EConnectModuleReadiness connectModuleReadinessInfo = config.getConfiguration().getConnectModuleReadiness();
      boolean connectModuleReadiness = connectModuleReadinessInfo != null ? connectModuleReadinessInfo.getReady() : false;
      DataPoint readinessDataPoint = c.getConnectModuleReady();
      Boolean readinessValue = connectModuleReadiness;
      Semver duSoftwareVersionForReadiness = duVersions.getSoftwareVersion();
      Semver minimumVersion = Firmware.BDU_FIRST_MY23_VERSION_WITH_CONNECT_MODULE_READINESS;
      Intrinsics.checkNotNullExpressionValue(
         Firmware.BDU_FIRST_MY23_VERSION_WITH_CONNECT_MODULE_READINESS, "BDU_FIRST_MY23_VERSION_W\u2026_CONNECT_MODULE_READINESS"
      );
      this.addDataPointIfVersionCompatible(dataPoints, readinessDataPoint, readinessValue, duSoftwareVersionForReadiness, minimumVersion);
      Boolean rangeExtenderReadinessValue = config.getConfiguration().getRangeExtenderReadiness();
      boolean rangeExtenderReadiness = rangeExtenderReadinessValue == null ? false : rangeExtenderReadinessValue;
      readinessDataPoint = c.getRangeExtenderReady();
      readinessValue = rangeExtenderReadiness;
      duSoftwareVersionForReadiness = duVersions.getSoftwareVersion();
      minimumVersion = Firmware.BDU_FIRST_MY23_VERSION_WITH_RANGE_EXTENDER_COMPATIBILITY;
      Intrinsics.checkNotNullExpressionValue(
         Firmware.BDU_FIRST_MY23_VERSION_WITH_RANGE_EXTENDER_COMPATIBILITY, "BDU_FIRST_MY23_VERSION_W\u2026GE_EXTENDER_COMPATIBILITY"
      );
      this.addDataPointIfVersionCompatible(dataPoints, readinessDataPoint, readinessValue, duSoftwareVersionForReadiness, minimumVersion);
      ArrayOf8AssistModeIdentifier assistModesHigherIdentifiers = assistModesHigherBuilder.build();
      Intrinsics.checkNotNullExpressionValue(assistModesHigherIdentifiers, "assistModesHigherBuilder.build()");
      return new CcfLowPrioDataPointValues(assistModesHigherIdentifiers);
   }

   private final CcfLowPrioDataPointValues addDuDataPointsWithProductionContainer(
      IdentificationData duVersions,
      CompleteConfiguration config,
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints,
      ConfigurationData configData,
      ProductionContainerData productionContainer
   ) {
      com.bosch.ebike.messagebus.MessageBus.DriveUnit c = this.messageBus.getDriveUnit();
      Semver targetDuVersion = this.getTargetDuSwVersion(duVersions, productionContainer);
      if (Bike.hasMultiPurposePort(duVersions.getProductCode())) {
         MultiPurposePortConfigurationEnum multiPurposePortConfiguration;
         DataPoint oemMultiPurposePortConfigurationDataPoint;
         com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration.Builder oemMultiPurposePortConfigurationBuilder;
         label44: {
            oemMultiPurposePortConfigurationDataPoint = c.getOemMultiPurposePortConfiguration();
            oemMultiPurposePortConfigurationBuilder = OemMultiPurposePortConfiguration.newBuilder();
            MultiPurposePortStatus multiPurposePortStatus = config.getConfiguration().getMultiPurposePortStatus();
            if (multiPurposePortStatus != null) {
               multiPurposePortConfiguration = multiPurposePortStatus.getMbValue();
               if (multiPurposePortConfiguration != null) {
                  break label44;
               }
            }

            multiPurposePortConfiguration = MultiPurposePortStatus.DEACTIVATED.getMbValue();
         }

         oemMultiPurposePortConfigurationBuilder = oemMultiPurposePortConfigurationBuilder.setMultiPurposePortConfiguration(multiPurposePortConfiguration);
         Boolean multiPurposePortConfigurable = config.getConfiguration().getMultiPurposePortConfigurableIbd();
         OemMultiPurposePortConfiguration oemMultiPurposePortConfiguration = oemMultiPurposePortConfigurationBuilder.setMultiPurposePortConfigurableByIbd(multiPurposePortConfigurable == null ? true : multiPurposePortConfigurable).build();
         Semver minMppCompatibilityVersion = Firmware.BDU_FIRST_MY23_VERSION_WITH_MPP_COMPATIBILITY;
         Intrinsics.checkNotNullExpressionValue(Firmware.BDU_FIRST_MY23_VERSION_WITH_MPP_COMPATIBILITY, "BDU_FIRST_MY23_VERSION_WITH_MPP_COMPATIBILITY");
         this.addDataPointIfVersionCompatible(dataPoints, oemMultiPurposePortConfigurationDataPoint, oemMultiPurposePortConfiguration, targetDuVersion, minMppCompatibilityVersion);
      } else {
         this.configurePowerPorts(dataPoints, config.getConfiguration());
      }

      Gear gear = configData.getGearShift(productionContainer).orElse(null);
      Product product = configData.getProduct(productionContainer).orElse(null);
      SpeedRegion speedRegion = configData.getSpeedRegion(productionContainer).orElse(null);
      if (gear == null || product == null || speedRegion == null) {
         String errorMessage = "Invalid container!";
         throw new IllegalArgumentException(errorMessage.toString());
      } else {
         this.addDataPoint(
            dataPoints,
            c.getGearshiftApplicationRequired(),
            ApplicationIdentifier.newBuilder()
               .setConfigId(ConfigId.newBuilder().setValue(gear.getId()).build())
               .setConfigVersion((int)gear.getVersion())
               .build()
         );
         this.addDataPoint(
            dataPoints,
            c.getProductApplicationRequired(),
            ApplicationIdentifier.newBuilder()
               .setConfigId(ConfigId.newBuilder().setValue(product.getId()).build())
               .setConfigVersion((int)product.getVersion())
               .build()
         );
         this.addDataPoint(
            dataPoints,
            c.getRegioSpeedApplicationRequired(),
            ApplicationIdentifier.newBuilder()
               .setConfigId(ConfigId.newBuilder().setValue(speedRegion.getId()).build())
               .setConfigVersion((int)speedRegion.getVersion())
               .build()
         );
         List bduAssistModes = config.getConfiguration()
            .getAssistModes()
            .stream()
            .filter(ConfigurationContainerServiceImpl::addDuDataPointsWithProductionContainer$lambda$18)
            .flatMap(lp$0 -> (Stream<com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode>)ConfigurationContainerServiceImpl.addDuDataPointsWithProductionContainer$lambda$19(productionContainer, lp$0))
            .map(lp$0 -> ConfigurationContainerServiceImpl.addDuDataPointsWithProductionContainer$lambda$20((com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.AssistMode)lp$0))
            .collect(Collectors.toList());
         com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier.Builder assistModesLowerBuilder = ArrayOf8AssistModeIdentifier.newBuilder();
         Stream assistModesLower = bduAssistModes.stream().limit(8L);
         assistModesLower.forEach(lp$0 -> ConfigurationContainerServiceImpl.addDuDataPointsWithProductionContainer$lambda$21(assistModesLowerBuilder, (com.bosch.ebike.bes3.messagebus.ApplicationIdentifier)lp$0));
         this.addDataPoint(dataPoints, c.getRequiredAssistModesLower(), assistModesLowerBuilder.build());
         com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier.Builder assistModesHigherBuilder = ArrayOf8AssistModeIdentifier.newBuilder();
         Stream assistModesHigher = bduAssistModes.stream().skip(8L);
         assistModesHigher.forEach(lp$0 -> ConfigurationContainerServiceImpl.addDuDataPointsWithProductionContainer$lambda$22(assistModesHigherBuilder, (com.bosch.ebike.bes3.messagebus.ApplicationIdentifier)lp$0));
         this.addDataPoint(dataPoints, c.getOemBrandIdentifier(), String30Message.newBuilder().setValue(productionContainer.getContainerBrandId()).build());
         this.addDataPoint(dataPoints, c.getOemBrandName(), String30Message.newBuilder().setValue(productionContainer.getContainerBrandName()).build());
         EConnectModuleReadiness connectModuleReadinessInfo = config.getConfiguration().getConnectModuleReadiness();
         boolean connectModuleReadiness = connectModuleReadinessInfo != null ? connectModuleReadinessInfo.getReady() : false;
         DataPoint readinessDataPoint = c.getConnectModuleReady();
         Boolean readinessValue = connectModuleReadiness;
         Semver minimumVersion = Firmware.BDU_FIRST_MY23_VERSION_WITH_CONNECT_MODULE_READINESS;
         Intrinsics.checkNotNullExpressionValue(
            Firmware.BDU_FIRST_MY23_VERSION_WITH_CONNECT_MODULE_READINESS, "BDU_FIRST_MY23_VERSION_W\u2026_CONNECT_MODULE_READINESS"
         );
         this.addDataPointIfVersionCompatible(dataPoints, readinessDataPoint, readinessValue, targetDuVersion, minimumVersion);
         Boolean rangeExtenderReadinessValue = config.getConfiguration().getRangeExtenderReadiness();
         boolean rangeExtenderReadiness = rangeExtenderReadinessValue == null ? false : rangeExtenderReadinessValue;
         readinessDataPoint = c.getRangeExtenderReady();
         readinessValue = rangeExtenderReadiness;
         minimumVersion = Firmware.BDU_FIRST_MY23_VERSION_WITH_RANGE_EXTENDER_COMPATIBILITY;
         Intrinsics.checkNotNullExpressionValue(
            Firmware.BDU_FIRST_MY23_VERSION_WITH_RANGE_EXTENDER_COMPATIBILITY, "BDU_FIRST_MY23_VERSION_W\u2026GE_EXTENDER_COMPATIBILITY"
         );
         this.addDataPointIfVersionCompatible(dataPoints, readinessDataPoint, readinessValue, targetDuVersion, minimumVersion);
         ArrayOf8AssistModeIdentifier assistModesHigherIdentifiers = assistModesHigherBuilder.build();
         Intrinsics.checkNotNullExpressionValue(assistModesHigherIdentifiers, "assistModesHigherBuilder.build()");
         return new CcfLowPrioDataPointValues(assistModesHigherIdentifiers);
      }
   }

   private final Semver getTargetDuSwVersion(IdentificationData duVersions, ProductionContainerData productionContainer) {
      Either firmwareResult;
      label11: {
         if (productionContainer != null) {
            ProductionContainerService.Companion productionContainerService = ProductionContainerService.Companion;
            Stream firmwareStream = productionContainer.getSoftware().getFirmware().stream();
            Intrinsics.checkNotNullExpressionValue(firmwareStream, "productionContainer.software.firmware.stream()");
            firmwareResult = productionContainerService.getFirmwareForComponent(duVersions, firmwareStream);
            if (firmwareResult != null) {
               break label11;
            }
         }

         firmwareResult = Either.left(new ErrorResult());
         Intrinsics.checkNotNullExpressionValue(firmwareResult, "left(ErrorResult())");
      }

      Either<ErrorResult, com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware> targetDuFirmware = (Either<ErrorResult, com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware>)firmwareResult;
      Object targetDuVersion = targetDuFirmware
         .mapRight(lp$0 -> ConfigurationContainerServiceImpl.getTargetDuSwVersion$lambda$24((com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.Firmware)lp$0))
         .orElse(duVersions.getSoftwareVersion());
      Intrinsics.checkNotNullExpressionValue(targetDuVersion, "targetDuFirmware.mapRigh\u2026Versions.softwareVersion)");
      return (Semver)targetDuVersion;
   }

   private final <T> void addDataPointIfVersionCompatible(
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder containerDataPoints,
      DataPoint<T> dataPoint,
      T data,
      Semver currentVersion,
      Semver minimumVersion
   ) {
      if (currentVersion.isGreaterThanOrEqualTo(minimumVersion)) {
         this.addDataPoint(containerDataPoints, dataPoint, data);
      }
   }

   private final <T> com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder addDataPoint(
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints, DataPoint<T> dataPoint, T data
   ) {
      Object dataValue = data;
      Message message;
      if (dataValue instanceof Byte) {
         message = Int8Message.newBuilder().setValue(255 & ((Number)data).byteValue()).build();
      } else if (dataValue instanceof UInt) {
         message = Uint32Message.newBuilder().setValue(KotlinBruecke.UInt_unbox$impl((UInt)data)).build();
      } else if (dataValue instanceof UShort) {
         message = Uint16Message.newBuilder().setValue(65535 & KotlinBruecke.UShort_unbox$impl((UShort)data) & 65535).build();
      } else if (dataValue instanceof UByte) {
         message = Uint8Message.newBuilder().setValue(0xFF & KotlinBruecke.UByte_unbox$impl((UByte)data) & 255).build();
      } else if (dataValue instanceof Boolean) {
         message = BooleanMessage.newBuilder().setValue((Boolean)data).build();
      } else {
         if (!(dataValue instanceof Message)) {
            throw new IllegalArgumentException("Unhandled type for argument data: " + (data != null ? data.getClass().getSimpleName() : "null"));
         }

         message = (Message)data;
      }

      Message messageData = message;
      this.logDataPointInfo(DataPointExtensionsKt.getName(dataPoint), messageData);
      Addressable address = dataPoint;
      ByteString byteString = messageData.toByteString();
      Intrinsics.checkNotNullExpressionValue(byteString, "messageData.toByteString()");
      return this.addDataPointRaw(dataPoints, address, byteString);
   }

   private final <S, T> com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder addDataPoint(
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints, CallableDataPoint<S, T> dataPoint, S data
   ) {
      if (data instanceof Message) {
         Object messageData = data;
         this.logDataPointInfo(DataPointExtensionsKt.getName(dataPoint), (Message)data);
         Addressable address = dataPoint;
         ByteString byteString = ((Message)messageData).toByteString();
         Intrinsics.checkNotNullExpressionValue(byteString, "messageData.toByteString()");
         return this.addDataPointRaw(dataPoints, address, byteString);
      } else {
         throw new IllegalArgumentException("Unhandled type for argument data: " + (data != null ? data.getClass().getSimpleName() : "null"));
      }
   }

   private final com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder addDataPoint(
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints, ArgumentLessCallableDataPoint<Unit> dataPoint
   ) {
      this.logDataPointInfo(DataPointExtensionsKt.getName(dataPoint), null);
      Addressable address = dataPoint;
      ByteString byteString = ByteString.EMPTY;
      Intrinsics.checkNotNullExpressionValue(ByteString.EMPTY, "EMPTY");
      return this.addDataPointRaw(dataPoints, address, byteString);
   }

   private final void logDataPointInfo(String dataPoint, Message messageData) {
      if (messageData != null) {
         LOGGER.info(
            "{} = {}",
            ByteUtils.lazyString(() -> ConfigurationContainerServiceImpl.logDataPointInfo$lambda$25(dataPoint)),
            ByteUtils.lazyString(() -> ConfigurationContainerServiceImpl.logDataPointInfo$lambda$26(messageData))
         );
      } else {
         LOGGER.info("{}", ByteUtils.lazyString(() -> ConfigurationContainerServiceImpl.logDataPointInfo$lambda$27(dataPoint)));
      }
   }

   private final com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder addDataPointRaw(
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoints.Builder dataPoints, Addressable address, ByteString data
   ) {
      com.bosch.ebike.bes3.ConfigurationContainer.DataPoint.Builder dp = com.bosch.ebike.bes3.ConfigurationContainer.DataPoint.newBuilder();
      dp.setAddress(address.getAddress().build$Mh2AYeg() & 65535);
      dp.setData(data);
      dataPoints.addDataPoints(dp);
      return dataPoints;
   }

   private static final byte[] buildConfigurationContainerForBackup$lambda$1$lambda$0(ConfigurationContainerServiceImpl this$0, byte[] payloadBytes) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(payloadBytes, "payloadBytes");
      byte[] headerBytes = this$0.createHeader(payloadBytes);
      return ArraysKt.plus(headerBytes, payloadBytes);
   }

   private static final Either buildConfigurationContainer$lambda$7$lambda$6$lambda$3(
      ConfigurationContainerServiceImpl this$0, byte[] $headerBytes, byte[] $payloadBytes, SecurityModuleDriver driver
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($headerBytes, "$headerBytes");
      var closeable = driver;
      Throwable caughtThrowable = null;

      try {
         SecurityModuleDriver it = (SecurityModuleDriver)closeable;
         Intrinsics.checkNotNullExpressionValue($payloadBytes, "payloadBytes");
         Intrinsics.checkNotNullExpressionValue(driver, "driver");
         return this$0.calculateChecksum($headerBytes, $payloadBytes, driver);
      } catch (Throwable throwable) {
         caughtThrowable = throwable;
         throw throwable;
      } finally {
         AutoCloseableKt.closeFinally(closeable, caughtThrowable);
      }
   }

   private static final Either buildConfigurationContainer$lambda$7$lambda$6$lambda$5$lambda$4(ConfigurationContainerServiceImpl this$0, Resource resource) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(resource, "resource");
      return this$0.resourceRegistryService.registerResource(resource);
   }

   private static final Either buildConfigurationContainer$lambda$7$lambda$6$lambda$5(
      ConfigurationContainerServiceImpl this$0, byte[] $headerBytes, byte[] $payloadBytes, Pair signaturePair
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($headerBytes, "$headerBytes");
      byte[] signatureBytes = (byte[])signaturePair.component1();
      byte[] certificateChain = (byte[])signaturePair.component2();
      Intrinsics.checkNotNullExpressionValue($payloadBytes, "payloadBytes");
      return this$0.buildOverallContainer($headerBytes, $payloadBytes, signatureBytes, certificateChain)
         .andThen(lp$0 -> ConfigurationContainerServiceImpl.buildConfigurationContainer$lambda$7$lambda$6$lambda$5$lambda$4(this$0, lp$0));
   }

   private static final Either buildConfigurationContainer$lambda$7$lambda$6(ConfigurationContainerServiceImpl this$0, byte[] payloadBytes) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(payloadBytes, "payloadBytes");
      byte[] headerBytes = this$0.createHeader(payloadBytes);
      return this$0.securityModuleDriverProvider
         .get()
         .andThen(lp$0 -> ConfigurationContainerServiceImpl.buildConfigurationContainer$lambda$7$lambda$6$lambda$3(this$0, headerBytes, payloadBytes, lp$0))
         .andThen(lp$0 -> ConfigurationContainerServiceImpl.buildConfigurationContainer$lambda$7$lambda$6$lambda$5(this$0, headerBytes, payloadBytes, (kotlin.Pair)lp$0));
   }

   private static final boolean calculateChecksum$lambda$8(byte[] signature) {
      Intrinsics.checkNotNullParameter(signature, "signature");
      return signature.length == 64;
   }

   private static final ErrorResult calculateChecksum$lambda$9(byte[] signature) {
      Intrinsics.checkNotNullParameter(signature, "signature");
      return new ErrorMessage("Signature has wrong length: " + signature.length);
   }

   private static final boolean addDuDataPoints$lambda$10(AssistModeData obj) {
      Intrinsics.checkNotNullParameter(obj, "obj");
      Boolean isAvailableOnBrc = obj.isAvailableOnBrc();
      Intrinsics.checkNotNullExpressionValue(isAvailableOnBrc, "obj.isAvailableOnBrc");
      return isAvailableOnBrc;
   }

   private static final String addDuDataPoints$lambda$11(AssistModeData obj) {
      Intrinsics.checkNotNullParameter(obj, "obj");
      return obj.getIdInProductionContainer();
   }

   private static final boolean addDuDataPointsWithoutProductionContainer$lambda$13(AssistModeData obj) {
      Intrinsics.checkNotNullParameter(obj, "obj");
      Boolean isAvailableOnBike = obj.isAvailableOnBike();
      Intrinsics.checkNotNullExpressionValue(isAvailableOnBike, "obj.isAvailableOnBike");
      return isAvailableOnBike;
   }

   private static final ApplicationIdentifier addDuDataPointsWithoutProductionContainer$lambda$14(AssistModeData it) {
      Intrinsics.checkNotNullParameter(it, "it");
      com.bosch.ebike.bes3.messagebus.ApplicationIdentifier.Builder applicationIdentifierBuilder = ApplicationIdentifier.newBuilder()
         .setConfigId(ConfigId.newBuilder().setValue(it.getIdInProductionContainer()).build());
      Integer version = it.getVersion();
      Intrinsics.checkNotNullExpressionValue(version, "it.version");
      return applicationIdentifierBuilder.setConfigVersion(version.intValue()).build();
   }

   private static final void addDuDataPointsWithoutProductionContainer$lambda$15(
      com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier.Builder $assistModesLowerBuilder, ApplicationIdentifier value
   ) {
      $assistModesLowerBuilder.addValue(value);
   }

   private static final void addDuDataPointsWithoutProductionContainer$lambda$16(
      com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier.Builder $assistModesHigherBuilder, ApplicationIdentifier value
   ) {
      $assistModesHigherBuilder.addValue(value);
   }

   private static final boolean addDuDataPointsWithProductionContainer$lambda$18(AssistModeData obj) {
      Intrinsics.checkNotNullParameter(obj, "obj");
      Boolean isAvailableOnBike = obj.isAvailableOnBike();
      Intrinsics.checkNotNullExpressionValue(isAvailableOnBike, "obj.isAvailableOnBike");
      return isAvailableOnBike;
   }

   private static final Stream addDuDataPointsWithProductionContainer$lambda$19(ProductionContainerData $productionContainer, AssistModeData it) {
      Intrinsics.checkNotNullParameter($productionContainer, "$productionContainer");
      Intrinsics.checkNotNullParameter(it, "it");
      return it.getAssistMode($productionContainer).stream();
   }

   private static final ApplicationIdentifier addDuDataPointsWithProductionContainer$lambda$20(AssistMode it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return ApplicationIdentifier.newBuilder().setConfigId(ConfigId.newBuilder().setValue(it.getId()).build()).setConfigVersion((int)it.getVersion()).build();
   }

   private static final void addDuDataPointsWithProductionContainer$lambda$21(
      com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier.Builder $assistModesLowerBuilder, ApplicationIdentifier value
   ) {
      $assistModesLowerBuilder.addValue(value);
   }

   private static final void addDuDataPointsWithProductionContainer$lambda$22(
      com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier.Builder $assistModesHigherBuilder, ApplicationIdentifier value
   ) {
      $assistModesHigherBuilder.addValue(value);
   }

   private static final Semver getTargetDuSwVersion$lambda$24(Firmware it) {
      return new Semver(it.getSoftwareVersion());
   }

   private static final String logDataPointInfo$lambda$25(String $dataPoint) {
      Intrinsics.checkNotNullParameter($dataPoint, "$dataPoint");
      return $dataPoint;
   }

   private static final String logDataPointInfo$lambda$26(Message $messageData) {
      Printer printer = JsonFormat.printer().omittingInsignificantWhitespace().includingDefaultValueFields().sortingMapKeys();

      try {
         return printer.print($messageData);
      } catch (InvalidProtocolBufferException e) {
         return "ERROR: " + e.getMessage();
      }
   }

   private static final String logDataPointInfo$lambda$27(String $dataPoint) {
      Intrinsics.checkNotNullParameter($dataPoint, "$dataPoint");
      return $dataPoint;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \t*\u0004\u0018\u00010\b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/container/impl/ConfigurationContainerServiceImpl$Companion;",
            "",
            "()V",
            "CONTAINER_FORMAT_VERSION",
            "",
            "HEADER_SIZE",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "SIGNATURE_SIZE",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
