package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.bes3.messagebus.ApplicationIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf4ActiveAssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.AssistModeInformation;
import com.bosch.ebike.bes3.messagebus.AssistModeInformationNullable;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10;
import com.bosch.ebike.bes3.messagebus.String30Message;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor100Message;
import com.bosch.ebike.bes3.messagebus.Uint8NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumType.BikeCategoryEnum;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumType.BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bdu.BduAssistModeReader;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.ApplicationConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.OemSpeedSourceConverter;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.MultiPurposePortStatus;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.DriveUnitMessageBusWrapper;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BduAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduApplicationWithName;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BduAssistMode;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.OemSpeedSourceConfiguration;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.Motor;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.PowerPortsConfigurable;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeCategory;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3BikeLightConfigurationEnum;
import com.bosch.ebike.diagnostic.service.bes3.data.Bes3OemBikeLightConfiguration;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.MessageBus.DriveUnit;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00f6\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u0083\u00012\u00020\u00012\u00020\u0002:\u0002\u0083\u0001B1\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\b\u0010l\u001a\u00020mH\u0014J/\u0010n\u001a\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020q0o2\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020\u001bH\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\bu\u0010vJ/\u0010w\u001a\u000e\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020x0o2\u0006\u0010r\u001a\u00020s2\u0006\u0010t\u001a\u00020\u001bH\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\by\u0010vJ!\u0010z\u001a\u00020m2\u0006\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020~H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u007fJ\u001e\u0010\u0080\u0001\u001a\u00020m2\u0006\u0010t\u001a\u00020\u001bH\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001a\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R.\u0010\u0012\u001a\u001c\u0012\u0004\u0012\u00020\u0014\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00150\u00150\u00100\u0013X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u001f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R.\u0010#\u001a\u001c\u0012\u0004\u0012\u00020$\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010%0%0\u00100\u0013X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0018R.\u0010'\u001a\u001c\u0012\u0004\u0012\u00020$\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010%0%0\u00100\u0013X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u001c\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010*0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u001c\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u001c\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\u001dR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u00107\u001a\u000208X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\u001dR\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u001dR\u001c\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\u001dR\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010\u001dR\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\u001dR\u001c\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010\u001dR\u0014\u0010H\u001a\u00020IX\u0090\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010KR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\u001dR\u001c\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010\u001dR\u001c\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u0010\u001dR\u001c\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u0010\u001dR\u001c\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010\u001dR\u001c\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bY\u0010\u001dR\u001c\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010[0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u001dR\u001c\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010\u001dR\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b`\u0010\u001dR\u001c\u0010a\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bb\u0010\u001dR\u001c\u0010c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@0\u001aX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010\u001dR.\u0010e\u001a\u001c\u0012\u0004\u0012\u00020$\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010%0%0\u00100\u0013X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bf\u0010\u0018R.\u0010g\u001a\u001c\u0012\u0004\u0012\u00020$\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010%0%0\u00100\u0013X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bh\u0010\u0018R\u001c\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0\u001a8TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\bk\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0084\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3SubAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;",
         "messageBusWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/DriveUnitMessageBusWrapper;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "singleThreadedDispatcher",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "dataPointCacheManagerFactory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;",
         "brcAdapter",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/DriveUnitMessageBusWrapper;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;)V",
         "_assistModes",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduAssistMode;",
         "activeAssistModes",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf4ActiveAssistModeIdentifier;",
         "",
         "kotlin.jvm.PlatformType",
         "getActiveAssistModes$eds_adapter_bes3",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "addingAssistModesLocked",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "",
         "getAddingAssistModesLocked",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "assistModes",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAssistModes",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "assistModesCacheValid",
         "availableAssistModesLower",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
         "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
         "getAvailableAssistModesLower$eds_adapter_bes3",
         "availableAssistModesUpper",
         "getAvailableAssistModesUpper$eds_adapter_bes3",
         "bikeCategory",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory;",
         "getBikeCategory",
         "bikeLightAvailable",
         "getBikeLightAvailable",
         "bikeLightConfiguration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
         "getBikeLightConfiguration",
         "bikeLightConfigurationOem",
         "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3OemBikeLightConfiguration;",
         "getBikeLightConfigurationOem",
         "bikeLightPower",
         "",
         "getBikeLightPower",
         "componentId",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$Motor;",
         "getComponentId",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$Motor;",
         "connectModuleReady",
         "getConnectModuleReady",
         "frontAntiLockBrakeSystemConfigured",
         "getFrontAntiLockBrakeSystemConfigured",
         "gearshiftApplicationAvailable",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduApplicationWithName;",
         "getGearshiftApplicationAvailable",
         "highPowerPortActive",
         "getHighPowerPortActive",
         "lowPowerPortActive",
         "getLowPowerPortActive",
         "maximumGearRatio",
         "getMaximumGearRatio",
         "messageBusSchedulerComponent",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "getMessageBusSchedulerComponent$eds_adapter_bes3",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "multiPurposePortConfigurableIbd",
         "getMultiPurposePortConfigurableIbd",
         "multiPurposePortStatus",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
         "getMultiPurposePortStatus",
         "oemBrandIdentifier",
         "getOemBrandIdentifier",
         "oemBrandName",
         "getOemBrandName",
         "oemManufacturingLocation",
         "getOemManufacturingLocation",
         "oemSpeedSourceConfiguration",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/OemSpeedSourceConfiguration;",
         "getOemSpeedSourceConfiguration",
         "powerPortsConfigurable",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/PowerPortsConfigurable;",
         "getPowerPortsConfigurable",
         "productApplicationAvailable",
         "getProductApplicationAvailable",
         "rangeExtenderReady",
         "getRangeExtenderReady",
         "rearWheelCircumferenceOem",
         "getRearWheelCircumferenceOem",
         "regioSpeedApplicationAvailable",
         "getRegioSpeedApplicationAvailable",
         "requiredAssistModesLower",
         "getRequiredAssistModesLower$eds_adapter_bes3",
         "requiredAssistModesUpper",
         "getRequiredAssistModesUpper$eds_adapter_bes3",
         "udsIdentificationData",
         "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
         "getUdsIdentificationData",
         "doInit",
         "",
         "getAssistModeInformation",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/bes3/messagebus/AssistModeInformation;",
         "id",
         "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
         "inForeground",
         "getAssistModeInformation$eds_adapter_bes3",
         "(Lcom/bosch/ebike/bes3/messagebus/ConfigId;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getAssistModeStrength",
         "",
         "getAssistModeStrength$eds_adapter_bes3",
         "onUseCaseChanged",
         "connected",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "newUseCase",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "updateAssistModes",
         "updateAssistModes$eds_adapter_bes3",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-adapter-bes3"
   }
)
public final class Bes3BduAdapterImpl extends Bes3SubAdapterImpl implements Bes3BduAdapter {
   @NotNull
   public static final Bes3BduAdapterImpl.Companion Companion = new Bes3BduAdapterImpl.Companion(null);
   @NotNull
   private final DriveUnitMessageBusWrapper messageBusWrapper;
   @NotNull
   private final Bes3BrcAdapterImpl brcAdapter;
   @NotNull
   private final Motor componentId;
   @NotNull
   private final MessageBusSchedulerComponent messageBusSchedulerComponent;
   @NotNull
   private final BikeState<Boolean> frontAntiLockBrakeSystemConfigured;
   @NotNull
   private final BikeState<Boolean> connectModuleReady;
   @NotNull
   private final BikeState<Boolean> rangeExtenderReady;
   @NotNull
   private final BikeState<Double> maximumGearRatio;
   @NotNull
   private final BikeState<OemSpeedSourceConfiguration> oemSpeedSourceConfiguration;
   @NotNull
   private final BikeState<Bes3BikeCategory> bikeCategory;
   @NotNull
   private final BikeState<BduApplicationWithName> productApplicationAvailable;
   @NotNull
   private final BikeState<BduApplicationWithName> regioSpeedApplicationAvailable;
   @NotNull
   private final BikeState<BduApplicationWithName> gearshiftApplicationAvailable;
   @NotNull
   private final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> availableAssistModesLower;
   @NotNull
   private final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> availableAssistModesUpper;
   @NotNull
   private final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> requiredAssistModesLower;
   @NotNull
   private final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> requiredAssistModesUpper;
   @NotNull
   private final BikeStateImpl<ArrayOf4ActiveAssistModeIdentifier, List<String>> activeAssistModes;
   private boolean assistModesCacheValid;
   @NotNull
   private final MutableStateFlow<List<BduAssistMode>> _assistModes;
   @NotNull
   private final BikeState<Boolean> addingAssistModesLocked;
   @NotNull
   private final BikeState<Bes3OemBikeLightConfiguration> bikeLightConfigurationOem;
   @NotNull
   private final BikeState<Bes3BikeLightConfigurationEnum> bikeLightConfiguration;
   @NotNull
   private final BikeState<Boolean> bikeLightAvailable;
   @NotNull
   private final BikeState<Double> bikeLightPower;
   @NotNull
   private final BikeState<String> oemManufacturingLocation;
   @NotNull
   private final BikeState<String> oemBrandIdentifier;
   @NotNull
   private final BikeState<String> oemBrandName;
   @NotNull
   private final BikeState<Double> rearWheelCircumferenceOem;
   @NotNull
   private final BikeState<Boolean> multiPurposePortConfigurableIbd;
   @NotNull
   private final BikeState<MultiPurposePortStatus> multiPurposePortStatus;
   @NotNull
   private final BikeState<Boolean> lowPowerPortActive;
   @NotNull
   private final BikeState<Boolean> highPowerPortActive;
   @NotNull
   private final BikeState<PowerPortsConfigurable> powerPortsConfigurable;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes3BduAdapterImpl.class);
   @NotNull
   private static final Set<MainUseCase> diagnosisAndConfig;

   @Inject
   private Bes3BduAdapterImpl(
      DriveUnitMessageBusWrapper messageBusWrapper,
      MessageBusSchedulerService messageBusScheduler,
      @Named("Dispatcher_SingleThreaded") CoroutineDispatcher singleThreadedDispatcher,
      DataPointCacheManager.Factory dataPointCacheManagerFactory,
      Bes3BrcAdapterImpl brcAdapter
   ) {
      super(messageBusWrapper, messageBusScheduler, singleThreadedDispatcher, dataPointCacheManagerFactory, brcAdapter, null, 32, null);
      this.messageBusWrapper = messageBusWrapper;
      this.brcAdapter = brcAdapter;
      this.componentId = Motor.INSTANCE;
      this.messageBusSchedulerComponent = MessageBusSchedulerComponent.DriveUnit;
      this.frontAntiLockBrakeSystemConfigured = Bes3ComponentAdapterImpl.bikeState$default(
         this,
         this.messageBusWrapper.getFrontAntiLockBrakeSystemAssembled(),
         false,
         null,
         Bes3BduAdapterImpl.frontAntiLockBrakeSystemConfigured$1.INSTANCE,
         4,
         null
      );
      this.connectModuleReady = (BikeState<Boolean>)this.bikeState(
         this.messageBusWrapper.getConnectModuleReady(), false, diagnosisAndConfig, Bes3BduAdapterImpl.connectModuleReady$1.INSTANCE
      );
      this.rangeExtenderReady = (BikeState<Boolean>)this.bikeState(
         this.messageBusWrapper.getRangeExtenderReady(), false, diagnosisAndConfig, Bes3BduAdapterImpl.rangeExtenderReady$1.INSTANCE
      );
      this.maximumGearRatio = (BikeState<Double>)this.bikeState(
         this.messageBusWrapper.getMaximumGearRatio(), null, diagnosisAndConfig, Bes3BduAdapterImpl.maximumGearRatio$1.INSTANCE
      );
      ReadableDataPoint oemSpeedSourceDataPoint = this.messageBusWrapper.getOemSpeedSourceConfiguration();
      MainUseCase[] mainUseCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.START_CENTER, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      this.oemSpeedSourceConfiguration = (BikeState<OemSpeedSourceConfiguration>)this.bikeState(
         oemSpeedSourceDataPoint, null, SetsKt.setOf(mainUseCases), Bes3BduAdapterImpl.oemSpeedSourceConfiguration$1.INSTANCE
      );
      this.bikeCategory = (BikeState<Bes3BikeCategory>)this.bikeState(
         this.messageBusWrapper.getBikeCategory(), null, diagnosisAndConfig, Bes3BduAdapterImpl.bikeCategory$1.INSTANCE
      );
      this.productApplicationAvailable = (BikeState<BduApplicationWithName>)this.bikeState(
         this.messageBusWrapper.getProductApplicationAvailable(), null, SetsKt.emptySet(), Bes3BduAdapterImpl.productApplicationAvailable$1.INSTANCE
      );
      this.regioSpeedApplicationAvailable = (BikeState<BduApplicationWithName>)this.bikeState(
         this.messageBusWrapper.getRegioSpeedApplicationAvailable(), null, diagnosisAndConfig, Bes3BduAdapterImpl.regioSpeedApplicationAvailable$1.INSTANCE
      );
      this.gearshiftApplicationAvailable = (BikeState<BduApplicationWithName>)this.bikeState(
         this.messageBusWrapper.getGearshiftApplicationAvailable(), null, diagnosisAndConfig, Bes3BduAdapterImpl.gearshiftApplicationAvailable$1.INSTANCE
      );
      this.availableAssistModesLower = (BikeStateImpl)this.bikeState(
         this.messageBusWrapper.getAvailableAssistModesLower(),
         CollectionsKt.emptyList(),
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BduAdapterImpl.availableAssistModesLower$1.INSTANCE
      );
      this.availableAssistModesUpper = (BikeStateImpl)this.bikeState(
         this.messageBusWrapper.getAvailableAssistModesUpper(),
         CollectionsKt.emptyList(),
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BduAdapterImpl.availableAssistModesUpper$1.INSTANCE
      );
      this.requiredAssistModesLower = (BikeStateImpl)this.bikeState(
         this.messageBusWrapper.getRequiredAssistModesLower(),
         CollectionsKt.emptyList(),
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BduAdapterImpl.requiredAssistModesLower$1.INSTANCE
      );
      this.requiredAssistModesUpper = (BikeStateImpl)this.bikeState(
         this.messageBusWrapper.getRequiredAssistModesUpper(),
         CollectionsKt.emptyList(),
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BduAdapterImpl.requiredAssistModesUpper$1.INSTANCE
      );
      this.activeAssistModes = (BikeStateImpl)this.bikeState(
         this.messageBusWrapper.getActiveAssistModes(),
         CollectionsKt.emptyList(),
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BduAdapterImpl.activeAssistModes$1.INSTANCE
      );
      this._assistModes = AbstractService.Companion.state(CollectionsKt.emptyList());
      this.addingAssistModesLocked = (BikeState<Boolean>)this.bikeState(
         this.messageBusWrapper.getAddingAssistModesLocked(), false, diagnosisAndConfig, Bes3BduAdapterImpl.addingAssistModesLocked$1.INSTANCE
      );
      this.bikeLightConfigurationOem = (BikeState<Bes3OemBikeLightConfiguration>)this.bikeState(
         this.messageBusWrapper.getBikeLightConfigurationOem(), null, diagnosisAndConfig, Bes3BduAdapterImpl.bikeLightConfigurationOem$1.INSTANCE
      );
      this.bikeLightConfiguration = (BikeState<Bes3BikeLightConfigurationEnum>)this.bikeState(
         this.messageBusWrapper.getBikeLightConfiguration(), null, diagnosisAndConfig, Bes3BduAdapterImpl.bikeLightConfiguration$1.INSTANCE
      );
      this.bikeLightAvailable = (BikeState<Boolean>)this.bikeState(
         this.messageBusWrapper.getBikeLightAvailable(), false, diagnosisAndConfig, Bes3BduAdapterImpl.bikeLightAvailable$1.INSTANCE
      );
      this.bikeLightPower = (BikeState<Double>)this.bikeState(
         this.messageBusWrapper.getBikeLightPower(), null, diagnosisAndConfig, Bes3BduAdapterImpl.bikeLightPower$1.INSTANCE
      );
      this.oemManufacturingLocation = (BikeState<String>)this.bikeState(
         this.messageBusWrapper.getOemManufacturingLocation(), null, diagnosisAndConfig, Bes3BduAdapterImpl.oemManufacturingLocation$1.INSTANCE
      );
      this.oemBrandIdentifier = (BikeState<String>)this.bikeState(
         this.messageBusWrapper.getOemBrandIdentifier(), null, diagnosisAndConfig, Bes3BduAdapterImpl.oemBrandIdentifier$1.INSTANCE
      );
      this.oemBrandName = (BikeState<String>)this.bikeState(
         this.messageBusWrapper.getOemBrandName(), null, diagnosisAndConfig, Bes3BduAdapterImpl.oemBrandName$1.INSTANCE
      );
      this.rearWheelCircumferenceOem = (BikeState<Double>)this.bikeState(
         this.messageBusWrapper.getRearWheelCircumferenceOem(), null, diagnosisAndConfig, Bes3BduAdapterImpl.rearWheelCircumferenceOem$1.INSTANCE
      );
      this.multiPurposePortConfigurableIbd = (BikeState<Boolean>)this.bikeState(
         this.messageBusWrapper.getOemMultiPurposePortConfiguration(), true, diagnosisAndConfig, Bes3BduAdapterImpl.multiPurposePortConfigurableIbd$1.INSTANCE
      );
      this.multiPurposePortStatus = (BikeState<MultiPurposePortStatus>)this.bikeState(
         this.messageBusWrapper.getMultiPurposePortStatus(), null, diagnosisAndConfig, Bes3BduAdapterImpl.multiPurposePortStatus$1.INSTANCE
      );
      this.lowPowerPortActive = (BikeState<Boolean>)this.bikeState(
         this.messageBusWrapper.getLowPowerPortActive(), false, diagnosisAndConfig, Bes3BduAdapterImpl.lowPowerPortActive$1.INSTANCE
      );
      this.highPowerPortActive = (BikeState<Boolean>)this.bikeState(
         this.messageBusWrapper.getHighPowerPortActive(), false, diagnosisAndConfig, Bes3BduAdapterImpl.highPowerPortActive$1.INSTANCE
      );
      this.powerPortsConfigurable = (BikeState<PowerPortsConfigurable>)this.bikeState(
         this.messageBusWrapper.getOemPortConfiguration(), null, diagnosisAndConfig, Bes3BduAdapterImpl.powerPortsConfigurable$1.INSTANCE
      );
   }

   @Override
   protected void doInit() {
   }

   @Nullable
   @Override
   protected Object onUseCaseChanged(@NotNull EConnectedState connected, @NotNull MainUseCase newUseCase, @NotNull Continuation<? super Unit> $completion) {
      if (!connected.getConnected()) {
         this.assistModesCacheValid = false;
         this._assistModes.setValue(CollectionsKt.emptyList());
      } else if (diagnosisAndConfig.contains(newUseCase) && !this.assistModesCacheValid) {
         Object result = this.updateAssistModes$eds_adapter_bes3(true, $completion);
         if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return result;
         }

         return Unit.INSTANCE;
      }

      return Unit.INSTANCE;
   }

   @NotNull
   public Motor getComponentId() {
      return this.componentId;
   }

   @NotNull
   @Override
   public MessageBusSchedulerComponent getMessageBusSchedulerComponent$eds_adapter_bes3() {
      return this.messageBusSchedulerComponent;
   }

   @NotNull
   @Override
   protected BikeState<UdsIdentificationData> getUdsIdentificationData() {
      return (BikeState<UdsIdentificationData>)this.brcAdapter.getDriveUnitUdsIdentificationData();
   }

   @NotNull
   @Override
   public BikeState<Boolean> getFrontAntiLockBrakeSystemConfigured() {
      return this.frontAntiLockBrakeSystemConfigured;
   }

   @NotNull
   @Override
   public BikeState<Boolean> getConnectModuleReady() {
      return this.connectModuleReady;
   }

   @NotNull
   @Override
   public BikeState<Boolean> getRangeExtenderReady() {
      return this.rangeExtenderReady;
   }

   @NotNull
   @Override
   public BikeState<Double> getMaximumGearRatio() {
      return this.maximumGearRatio;
   }

   @NotNull
   @Override
   public BikeState<OemSpeedSourceConfiguration> getOemSpeedSourceConfiguration() {
      return this.oemSpeedSourceConfiguration;
   }

   @NotNull
   @Override
   public BikeState<Bes3BikeCategory> getBikeCategory() {
      return this.bikeCategory;
   }

   @NotNull
   @Override
   public BikeState<BduApplicationWithName> getProductApplicationAvailable() {
      return this.productApplicationAvailable;
   }

   @NotNull
   @Override
   public BikeState<BduApplicationWithName> getRegioSpeedApplicationAvailable() {
      return this.regioSpeedApplicationAvailable;
   }

   @NotNull
   @Override
   public BikeState<BduApplicationWithName> getGearshiftApplicationAvailable() {
      return this.gearshiftApplicationAvailable;
   }

   @NotNull
   public final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> getAvailableAssistModesLower$eds_adapter_bes3() {
      return this.availableAssistModesLower;
   }

   @NotNull
   public final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> getAvailableAssistModesUpper$eds_adapter_bes3() {
      return this.availableAssistModesUpper;
   }

   @NotNull
   public final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> getRequiredAssistModesLower$eds_adapter_bes3() {
      return this.requiredAssistModesLower;
   }

   @NotNull
   public final BikeStateImpl<ArrayOf8AssistModeIdentifier, List<ApplicationIdentifier>> getRequiredAssistModesUpper$eds_adapter_bes3() {
      return this.requiredAssistModesUpper;
   }

   @NotNull
   public final BikeStateImpl<ArrayOf4ActiveAssistModeIdentifier, List<String>> getActiveAssistModes$eds_adapter_bes3() {
      return this.activeAssistModes;
   }

   @Nullable
   public final Object getAssistModeInformation$eds_adapter_bes3(
      @NotNull ConfigId id, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, AssistModeInformation>> completion
   ) {
      Bes3BduAdapterImpl.getAssistModeInformation$1 $continuation;
      label25: {
         if (completion instanceof Bes3BduAdapterImpl.getAssistModeInformation$1) {
            $continuation = (Bes3BduAdapterImpl.getAssistModeInformation$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new Bes3BduAdapterImpl.getAssistModeInformation$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object rpcResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            CallableDataPoint assistModeInformationDataPoint = this.messageBusWrapper.getGetAssistModeInformation();
            $continuation.label = 1;
            rpcResult = this.callMessageBusRpc(assistModeInformationDataPoint, id, inForeground, $continuation);
            if (rpcResult == suspended) {
               return suspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            rpcResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)rpcResult).mapRight(lp$0 -> Bes3BduAdapterImpl.getAssistModeInformation$lambda$0((com.bosch.ebike.bes3.messagebus.AssistModeInformationNullable)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "callMessageBusRpc(messag\u2026nd).mapRight { it.value }");
      return result;
   }

   @Nullable
   public final Object getAssistModeStrength$eds_adapter_bes3(
      @NotNull ConfigId id, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Integer>> completion
   ) {
      Bes3BduAdapterImpl.getAssistModeStrength$1 $continuation;
      label25: {
         if (completion instanceof Bes3BduAdapterImpl.getAssistModeStrength$1) {
            $continuation = (Bes3BduAdapterImpl.getAssistModeStrength$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new Bes3BduAdapterImpl.getAssistModeStrength$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object rpcResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            CallableDataPoint assistModeStrengthDataPoint = this.messageBusWrapper.getAssistModeStrength();
            $continuation.label = 1;
            rpcResult = this.callMessageBusRpc(assistModeStrengthDataPoint, id, inForeground, $continuation);
            if (rpcResult == suspended) {
               return suspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            rpcResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)rpcResult).mapRight(lp$0 -> Bes3BduAdapterImpl.getAssistModeStrength$lambda$1((kotlin.UInt)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "callMessageBusRpc(messag\u2026).mapRight { it.toInt() }");
      return result;
   }

   @Nullable
   public final Object updateAssistModes$eds_adapter_bes3(boolean inForeground, @NotNull Continuation<? super Unit> completion) {
      Bes3BduAdapterImpl.updateAssistModes$1 $continuation;
      label25: {
         if (completion instanceof Bes3BduAdapterImpl.updateAssistModes$1) {
            $continuation = (Bes3BduAdapterImpl.updateAssistModes$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new Bes3BduAdapterImpl.updateAssistModes$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object assistModesResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            BduAssistModeReader assistModeReader = new BduAssistModeReader(this, this.getScope(), this.getIo());
            $continuation.L$0 = this;
            $continuation.label = 1;
            assistModesResult = assistModeReader.getAssistModes$eds_adapter_bes3(inForeground, $continuation);
            if (assistModesResult == suspended) {
               return suspended;
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            assistModesResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      ((Either)assistModesResult).observeLeft(EitherUtils.log(LOGGER, "Error reading assist modes")).handleRight(lp$0 -> Bes3BduAdapterImpl.updateAssistModes$lambda$2(this, (java.util.List)lp$0));
      return Unit.INSTANCE;
   }

   @NotNull
   @Override
   public StateFlow<List<BduAssistMode>> getAssistModes() {
      return FlowKt.asStateFlow(this._assistModes);
   }

   @NotNull
   @Override
   public BikeState<Boolean> getAddingAssistModesLocked() {
      return this.addingAssistModesLocked;
   }

   @NotNull
   @Override
   public BikeState<Bes3OemBikeLightConfiguration> getBikeLightConfigurationOem() {
      return this.bikeLightConfigurationOem;
   }

   @NotNull
   @Override
   public BikeState<Bes3BikeLightConfigurationEnum> getBikeLightConfiguration() {
      return this.bikeLightConfiguration;
   }

   @NotNull
   @Override
   public BikeState<Boolean> getBikeLightAvailable() {
      return this.bikeLightAvailable;
   }

   @NotNull
   @Override
   public BikeState<Double> getBikeLightPower() {
      return this.bikeLightPower;
   }

   @NotNull
   @Override
   public BikeState<String> getOemManufacturingLocation() {
      return this.oemManufacturingLocation;
   }

   @NotNull
   @Override
   public BikeState<String> getOemBrandIdentifier() {
      return this.oemBrandIdentifier;
   }

   @NotNull
   @Override
   public BikeState<String> getOemBrandName() {
      return this.oemBrandName;
   }

   @NotNull
   @Override
   public BikeState<Double> getRearWheelCircumferenceOem() {
      return this.rearWheelCircumferenceOem;
   }

   @NotNull
   @Override
   public BikeState<Boolean> getMultiPurposePortConfigurableIbd() {
      return this.multiPurposePortConfigurableIbd;
   }

   @NotNull
   @Override
   public BikeState<MultiPurposePortStatus> getMultiPurposePortStatus() {
      return this.multiPurposePortStatus;
   }

   @NotNull
   @Override
   public BikeState<Boolean> getLowPowerPortActive() {
      return this.lowPowerPortActive;
   }

   @NotNull
   @Override
   public BikeState<Boolean> getHighPowerPortActive() {
      return this.highPowerPortActive;
   }

   @NotNull
   @Override
   public BikeState<PowerPortsConfigurable> getPowerPortsConfigurable() {
      return this.powerPortsConfigurable;
   }

   private static final AssistModeInformation getAssistModeInformation$lambda$0(AssistModeInformationNullable it) {
      return it.getValue();
   }

   private static final Integer getAssistModeStrength$lambda$1(UInt it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return KotlinBruecke.UInt_unbox$impl(it);
   }

   private static final void updateAssistModes$lambda$2(Bes3BduAdapterImpl this$0, List it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      MutableStateFlow assistModesValue = this$0._assistModes;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      assistModesValue.setValue(it);
      this$0.assistModesCacheValid = true;
   }

   static {
      MainUseCase[] mainUseCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      diagnosisAndConfig = SetsKt.setOf(mainUseCases);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BduAdapterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "diagnosisAndConfig",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
            "eds-adapter-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {"<anonymous>", "", "", "kotlin.jvm.PlatformType", "it", "Lcom/bosch/ebike/bes3/messagebus/ArrayOf4ActiveAssistModeIdentifier;", "invoke"}
   )
   static final class activeAssistModes$1
      extends Lambda<List<? extends String>>
      implements Function1<ArrayOf4ActiveAssistModeIdentifier, List<? extends String>> {
      public static final Bes3BduAdapterImpl.activeAssistModes$1 INSTANCE = new Bes3BduAdapterImpl.activeAssistModes$1();

      activeAssistModes$1() {
         super(1);
      }

      @Nullable
      public final List<String> invoke(@NotNull ArrayOf4ActiveAssistModeIdentifier it) {
         Intrinsics.checkNotNullParameter(it, "it");
         List valueList = it.getValueList();
         Intrinsics.checkNotNullExpressionValue(valueList, "it.valueList");
         Iterable $this$map$iv = valueList;
         Iterable $this$mapTo$iv$iv = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ConfigId configId = (ConfigId)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(configId.getValue());
         }

         return (List<String>)destination$iv$iv;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class addingAssistModesLocked$1 extends Lambda implements Function1 {
      public static final Bes3BduAdapterImpl.addingAssistModesLocked$1 INSTANCE = new Bes3BduAdapterImpl.addingAssistModesLocked$1();

      addingAssistModesLocked$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
            "invoke"
      }
   )
   static final class availableAssistModesLower$1
      extends Lambda<List<? extends ApplicationIdentifier>>
      implements Function1<ArrayOf8AssistModeIdentifier, List<? extends ApplicationIdentifier>> {
      public static final Bes3BduAdapterImpl.availableAssistModesLower$1 INSTANCE = new Bes3BduAdapterImpl.availableAssistModesLower$1();

      availableAssistModesLower$1() {
         super(1);
      }

      @Nullable
      public final List<ApplicationIdentifier> invoke(@NotNull ArrayOf8AssistModeIdentifier it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValueList();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
            "invoke"
      }
   )
   static final class availableAssistModesUpper$1
      extends Lambda<List<? extends ApplicationIdentifier>>
      implements Function1<ArrayOf8AssistModeIdentifier, List<? extends ApplicationIdentifier>> {
      public static final Bes3BduAdapterImpl.availableAssistModesUpper$1 INSTANCE = new Bes3BduAdapterImpl.availableAssistModesUpper$1();

      availableAssistModesUpper$1() {
         super(1);
      }

      @Nullable
      public final List<ApplicationIdentifier> invoke(@NotNull ArrayOf8AssistModeIdentifier it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValueList();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeCategory;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumMessage;",
            "invoke"
      }
   )
   static final class bikeCategory$1 extends Lambda<Bes3BikeCategory> implements Function1<BikeCategoryEnumMessage, Bes3BikeCategory> {
      public static final Bes3BduAdapterImpl.bikeCategory$1 INSTANCE = new Bes3BduAdapterImpl.bikeCategory$1();

      bikeCategory$1() {
         super(1);
      }

      @Nullable
      public final Bes3BikeCategory invoke(@NotNull BikeCategoryEnumMessage it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Bes3BikeCategory.Companion companion = Bes3BikeCategory.Companion;
         BikeCategoryEnum bikeCategoryValue = it.getValue();
         Intrinsics.checkNotNullExpressionValue(bikeCategoryValue, "it.value");
         return companion.ofMessageBus(bikeCategoryValue);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class bikeLightAvailable$1 extends Lambda implements Function1 {
      public static final Bes3BduAdapterImpl.bikeLightAvailable$1 INSTANCE = new Bes3BduAdapterImpl.bikeLightAvailable$1();

      bikeLightAvailable$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3BikeLightConfigurationEnum;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumMessage;",
            "invoke"
      }
   )
   static final class bikeLightConfiguration$1
      extends Lambda<Bes3BikeLightConfigurationEnum>
      implements Function1<BikeLightConfigurationEnumMessage, Bes3BikeLightConfigurationEnum> {
      public static final Bes3BduAdapterImpl.bikeLightConfiguration$1 INSTANCE = new Bes3BduAdapterImpl.bikeLightConfiguration$1();

      bikeLightConfiguration$1() {
         super(1);
      }

      @Nullable
      public final Bes3BikeLightConfigurationEnum invoke(@NotNull BikeLightConfigurationEnumMessage it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Bes3BikeLightConfigurationEnum.Companion companion = Bes3BikeLightConfigurationEnum.Companion;
         BikeLightConfigurationEnum lightConfigurationValue = it.getValue();
         Intrinsics.checkNotNullExpressionValue(lightConfigurationValue, "it.value");
         return companion.ofMessageBus(lightConfigurationValue);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/data/Bes3OemBikeLightConfiguration;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationOem;",
            "invoke"
      }
   )
   static final class bikeLightConfigurationOem$1
      extends Lambda<Bes3OemBikeLightConfiguration>
      implements Function1<BikeLightConfigurationOem, Bes3OemBikeLightConfiguration> {
      public static final Bes3BduAdapterImpl.bikeLightConfigurationOem$1 INSTANCE = new Bes3BduAdapterImpl.bikeLightConfigurationOem$1();

      bikeLightConfigurationOem$1() {
         super(1);
      }

      @Nullable
      public final Bes3OemBikeLightConfiguration invoke(@NotNull BikeLightConfigurationOem it) {
         Intrinsics.checkNotNullParameter(it, "it");
         Bes3BikeLightConfigurationEnum.Companion companion = Bes3BikeLightConfigurationEnum.Companion;
         BikeLightConfigurationEnum bikeLightConfigurationValue = it.getBikeLightConfiguration();
         Intrinsics.checkNotNullExpressionValue(bikeLightConfigurationValue, "it.bikeLightConfiguration");
         return new Bes3OemBikeLightConfiguration(companion.ofMessageBus(bikeLightConfigurationValue), it.getBikeLightAvailableOem(), it.getBikeLightConfigurable());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/Uint8NormFactor10Message;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/Uint8NormFactor10Message;)Ljava/lang/Double;"
      }
   )
   static final class bikeLightPower$1 extends Lambda<Double> implements Function1<Uint8NormFactor10Message, Double> {
      public static final Bes3BduAdapterImpl.bikeLightPower$1 INSTANCE = new Bes3BduAdapterImpl.bikeLightPower$1();

      bikeLightPower$1() {
         super(1);
      }

      @Nullable
      public final Double invoke(@NotNull Uint8NormFactor10Message it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return DriveUnit.Companion.normalizeBikeLightPower(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class connectModuleReady$1 extends Lambda implements Function1 {
      public static final Bes3BduAdapterImpl.connectModuleReady$1 INSTANCE = new Bes3BduAdapterImpl.connectModuleReady$1();

      connectModuleReady$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class frontAntiLockBrakeSystemConfigured$1 extends Lambda implements Function1 {
      public static final Bes3BduAdapterImpl.frontAntiLockBrakeSystemConfigured$1 INSTANCE = new Bes3BduAdapterImpl.frontAntiLockBrakeSystemConfigured$1();

      frontAntiLockBrakeSystemConfigured$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduApplicationWithName;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
            "invoke"
      }
   )
   static final class gearshiftApplicationAvailable$1
      extends Lambda<BduApplicationWithName>
      implements Function1<IdentifierAvailableApplication, BduApplicationWithName> {
      public static final Bes3BduAdapterImpl.gearshiftApplicationAvailable$1 INSTANCE = new Bes3BduAdapterImpl.gearshiftApplicationAvailable$1();

      gearshiftApplicationAvailable$1() {
         super(1);
      }

      @Nullable
      public final BduApplicationWithName invoke(@NotNull IdentifierAvailableApplication it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ApplicationConverter.INSTANCE.fromMessageBus(it);
      }
   }

   @DebugMetadata(
      f = "Bes3BduAdapterImpl.kt",
      l = 132,
      i = {},
      s = {},
      n = {},
      m = "getAssistModeInformation$eds_adapter_bes3",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BduAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getAssistModeInformation$1 extends ContinuationImpl {
      Object result;
      final Bes3BduAdapterImpl this$0;
      int label;

      getAssistModeInformation$1(Bes3BduAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.getAssistModeInformation$eds_adapter_bes3(null, false, this);
      }
   }

   @DebugMetadata(
      f = "Bes3BduAdapterImpl.kt",
      l = 135,
      i = {},
      s = {},
      n = {},
      m = "getAssistModeStrength$eds_adapter_bes3",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BduAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getAssistModeStrength$1 extends ContinuationImpl {
      Object result;
      final Bes3BduAdapterImpl this$0;
      int label;

      getAssistModeStrength$1(Bes3BduAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.getAssistModeStrength$eds_adapter_bes3(null, false, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class highPowerPortActive$1 extends Lambda implements Function1 {
      public static final Bes3BduAdapterImpl.highPowerPortActive$1 INSTANCE = new Bes3BduAdapterImpl.highPowerPortActive$1();

      highPowerPortActive$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class lowPowerPortActive$1 extends Lambda implements Function1 {
      public static final Bes3BduAdapterImpl.lowPowerPortActive$1 INSTANCE = new Bes3BduAdapterImpl.lowPowerPortActive$1();

      lowPowerPortActive$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/Uint16NormFactor100Message;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/Uint16NormFactor100Message;)Ljava/lang/Double;"
      }
   )
   static final class maximumGearRatio$1 extends Lambda<Double> implements Function1<Uint16NormFactor100Message, Double> {
      public static final Bes3BduAdapterImpl.maximumGearRatio$1 INSTANCE = new Bes3BduAdapterImpl.maximumGearRatio$1();

      maximumGearRatio$1() {
         super(1);
      }

      @Nullable
      public final Double invoke(@NotNull Uint16NormFactor100Message it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return DriveUnit.Companion.normalizeMaximumGearRatio(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/OemMultiPurposePortConfiguration;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/OemMultiPurposePortConfiguration;)Ljava/lang/Boolean;"
      }
   )
   static final class multiPurposePortConfigurableIbd$1 extends Lambda<Boolean> implements Function1<OemMultiPurposePortConfiguration, Boolean> {
      public static final Bes3BduAdapterImpl.multiPurposePortConfigurableIbd$1 INSTANCE = new Bes3BduAdapterImpl.multiPurposePortConfigurableIbd$1();

      multiPurposePortConfigurableIbd$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(@NotNull OemMultiPurposePortConfiguration it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getMultiPurposePortConfigurableByIbd();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/MultiPurposePortStatus;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumMessage;",
            "invoke"
      }
   )
   static final class multiPurposePortStatus$1
      extends Lambda<MultiPurposePortStatus>
      implements Function1<MultiPurposePortConfigurationEnumMessage, MultiPurposePortStatus> {
      public static final Bes3BduAdapterImpl.multiPurposePortStatus$1 INSTANCE = new Bes3BduAdapterImpl.multiPurposePortStatus$1();

      multiPurposePortStatus$1() {
         super(1);
      }

      @Nullable
      public final MultiPurposePortStatus invoke(@NotNull MultiPurposePortConfigurationEnumMessage it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return MultiPurposePortStatus.Companion.of(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/String30Message;", "invoke"}
   )
   static final class oemBrandIdentifier$1 extends Lambda<String> implements Function1<String30Message, String> {
      public static final Bes3BduAdapterImpl.oemBrandIdentifier$1 INSTANCE = new Bes3BduAdapterImpl.oemBrandIdentifier$1();

      oemBrandIdentifier$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull String30Message it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/String30Message;", "invoke"}
   )
   static final class oemBrandName$1 extends Lambda<String> implements Function1<String30Message, String> {
      public static final Bes3BduAdapterImpl.oemBrandName$1 INSTANCE = new Bes3BduAdapterImpl.oemBrandName$1();

      oemBrandName$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull String30Message it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/String30Message;", "invoke"}
   )
   static final class oemManufacturingLocation$1 extends Lambda<String> implements Function1<String30Message, String> {
      public static final Bes3BduAdapterImpl.oemManufacturingLocation$1 INSTANCE = new Bes3BduAdapterImpl.oemManufacturingLocation$1();

      oemManufacturingLocation$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull String30Message it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/OemSpeedSourceConfiguration;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/OemSpeedSourceConfiguration;",
            "invoke"
      }
   )
   static final class oemSpeedSourceConfiguration$1
      extends Lambda<OemSpeedSourceConfiguration>
      implements Function1<com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration, OemSpeedSourceConfiguration> {
      public static final Bes3BduAdapterImpl.oemSpeedSourceConfiguration$1 INSTANCE = new Bes3BduAdapterImpl.oemSpeedSourceConfiguration$1();

      oemSpeedSourceConfiguration$1() {
         super(1);
      }

      @Nullable
      public final OemSpeedSourceConfiguration invoke(@NotNull com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return OemSpeedSourceConverter.INSTANCE.fromMessageBus(it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/PowerPortsConfigurable;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/OemPortConfiguration;",
            "invoke"
      }
   )
   static final class powerPortsConfigurable$1 extends Lambda<PowerPortsConfigurable> implements Function1<OemPortConfiguration, PowerPortsConfigurable> {
      public static final Bes3BduAdapterImpl.powerPortsConfigurable$1 INSTANCE = new Bes3BduAdapterImpl.powerPortsConfigurable$1();

      powerPortsConfigurable$1() {
         super(1);
      }

      @Nullable
      public final PowerPortsConfigurable invoke(@NotNull OemPortConfiguration it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return new PowerPortsConfigurable(it.getLowPowerPortConfigurableByIbd(), it.getHighPowerPortConfigurableByIbd());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduApplicationWithName;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
            "invoke"
      }
   )
   static final class productApplicationAvailable$1
      extends Lambda<BduApplicationWithName>
      implements Function1<IdentifierAvailableApplication, BduApplicationWithName> {
      public static final Bes3BduAdapterImpl.productApplicationAvailable$1 INSTANCE = new Bes3BduAdapterImpl.productApplicationAvailable$1();

      productApplicationAvailable$1() {
         super(1);
      }

      @Nullable
      public final BduApplicationWithName invoke(@NotNull IdentifierAvailableApplication it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ApplicationConverter.INSTANCE.fromMessageBus(it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class rangeExtenderReady$1 extends Lambda implements Function1 {
      public static final Bes3BduAdapterImpl.rangeExtenderReady$1 INSTANCE = new Bes3BduAdapterImpl.rangeExtenderReady$1();

      rangeExtenderReady$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/SafeUint16NormFactor10;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/SafeUint16NormFactor10;)Ljava/lang/Double;"
      }
   )
   static final class rearWheelCircumferenceOem$1 extends Lambda<Double> implements Function1<SafeUint16NormFactor10, Double> {
      public static final Bes3BduAdapterImpl.rearWheelCircumferenceOem$1 INSTANCE = new Bes3BduAdapterImpl.rearWheelCircumferenceOem$1();

      rearWheelCircumferenceOem$1() {
         super(1);
      }

      @Nullable
      public final Double invoke(@NotNull SafeUint16NormFactor10 it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return DriveUnit.Companion.normalizeSafeUint16NormFactor10Value(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BduApplicationWithName;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
            "invoke"
      }
   )
   static final class regioSpeedApplicationAvailable$1
      extends Lambda<BduApplicationWithName>
      implements Function1<IdentifierAvailableApplication, BduApplicationWithName> {
      public static final Bes3BduAdapterImpl.regioSpeedApplicationAvailable$1 INSTANCE = new Bes3BduAdapterImpl.regioSpeedApplicationAvailable$1();

      regioSpeedApplicationAvailable$1() {
         super(1);
      }

      @Nullable
      public final BduApplicationWithName invoke(@NotNull IdentifierAvailableApplication it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ApplicationConverter.INSTANCE.fromMessageBus(it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
            "invoke"
      }
   )
   static final class requiredAssistModesLower$1
      extends Lambda<List<? extends ApplicationIdentifier>>
      implements Function1<ArrayOf8AssistModeIdentifier, List<? extends ApplicationIdentifier>> {
      public static final Bes3BduAdapterImpl.requiredAssistModesLower$1 INSTANCE = new Bes3BduAdapterImpl.requiredAssistModesLower$1();

      requiredAssistModesLower$1() {
         super(1);
      }

      @Nullable
      public final List<ApplicationIdentifier> invoke(@NotNull ArrayOf8AssistModeIdentifier it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValueList();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
            "kotlin.jvm.PlatformType",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
            "invoke"
      }
   )
   static final class requiredAssistModesUpper$1
      extends Lambda<List<? extends ApplicationIdentifier>>
      implements Function1<ArrayOf8AssistModeIdentifier, List<? extends ApplicationIdentifier>> {
      public static final Bes3BduAdapterImpl.requiredAssistModesUpper$1 INSTANCE = new Bes3BduAdapterImpl.requiredAssistModesUpper$1();

      requiredAssistModesUpper$1() {
         super(1);
      }

      @Nullable
      public final List<ApplicationIdentifier> invoke(@NotNull ArrayOf8AssistModeIdentifier it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValueList();
      }
   }

   @DebugMetadata(
      f = "Bes3BduAdapterImpl.kt",
      l = 139,
      i = 0,
      s = "L$0",
      n = "this",
      m = "updateAssistModes$eds_adapter_bes3",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BduAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class updateAssistModes$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes3BduAdapterImpl this$0;
      int label;

      updateAssistModes$1(Bes3BduAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.updateAssistModes$eds_adapter_bes3(false, this);
      }
   }
}
