package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.DiagnosticCommandEnumType.DiagnosticCommandEnum;
import com.bosch.ebike.bes3.messagebus.DiagnosticReturnValueEnumType.DiagnosticReturnValueEnum;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImplSubscribable;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImplWritable;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImplWritableSubscribable;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateSubscriber;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.ComponentMessageBusWrapper;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.RequestSuspend;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.RequestSuspend.RpcRequest;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
import com.vdurmont.semver4j.Semver;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.jvm.internal.Reflection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u009e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u0087\u00012\u00020\u00012\u00020\u0002:\u0004\u0087\u0001\u0088\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\u0002\u0010\u000eJa\u0010F\u001a\u000e\u0012\u0004\u0012\u0002HG\u0012\u0004\u0012\u0002HH0\u0018\"\u0004\b\u0000\u0010G\"\u0004\b\u0001\u0010H2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002HG0J2\u0006\u0010K\u001a\u0002HH2\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020'0M2\u0014\u0010N\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HH0OH\u0004\u00a2\u0006\u0002\u0010PJa\u0010Q\u001a\u000e\u0012\u0004\u0012\u0002HG\u0012\u0004\u0012\u0002HH0R\"\u0004\b\u0000\u0010G\"\u0004\b\u0001\u0010H2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002HG0S2\u0006\u0010K\u001a\u0002HH2\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020'0M2\u0014\u0010N\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HH0OH\u0004\u00a2\u0006\u0002\u0010TJu\u0010U\u001a\u000e\u0012\u0004\u0012\u0002HG\u0012\u0004\u0012\u0002HH0V\"\u0004\b\u0000\u0010G\"\u0004\b\u0001\u0010H2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002HG0W2\u0006\u0010K\u001a\u0002HH2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u0002HH\u0012\u0004\u0012\u0002HG0O2\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020'0M2\u0014\u0010N\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HH0OH\u0004\u00a2\u0006\u0002\u0010YJu\u0010Z\u001a\u000e\u0012\u0004\u0012\u0002HG\u0012\u0004\u0012\u0002HH0[\"\u0004\b\u0000\u0010G\"\u0004\b\u0001\u0010H2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002HG0\\2\u0006\u0010K\u001a\u0002HH2\u0012\u0010X\u001a\u000e\u0012\u0004\u0012\u0002HH\u0012\u0004\u0012\u0002HG0O2\u000e\b\u0002\u0010L\u001a\b\u0012\u0004\u0012\u00020'0M2\u0014\u0010N\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HH0OH\u0004\u00a2\u0006\u0002\u0010]J%\u0010^\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0_2\u0006\u0010b\u001a\u00020cH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010dJ-\u0010e\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0_2\u0006\u0010f\u001a\u00020g2\u0006\u0010b\u001a\u00020cH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010hJM\u0010i\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u0002HH0_\"\u0004\b\u0000\u0010G\"\u0004\b\u0001\u0010H2\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u0002HG\u0012\u0004\u0012\u0002HH0j2\u0006\u0010k\u001a\u0002HG2\u0006\u0010l\u001a\u00020\u0011H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010mJ\u0018\u0010n\u001a\u00020o2\u000e\u0010I\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0018H\u0002J%\u0010p\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020o0_2\u0006\u0010b\u001a\u00020cH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010dJ%\u0010q\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0_2\u0006\u0010r\u001a\u00020cH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010dJ\u0014\u0010s\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020t0_H\u0016J\u001c\u0010u\u001a\u000e\u0012\u0004\u0012\u00020g\u0012\u0004\u0012\u00020a0j2\u0006\u0010v\u001a\u00020cH\u0002J!\u0010w\u001a\u00020o2\u0006\u0010x\u001a\u00020\u00152\u0006\u0010y\u001a\u00020'H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010zJ\u0011\u0010{\u001a\u00020oH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010|J\u001c\u0010}\u001a\u00020o2\u0006\u0010~\u001a\u00020\u0015H\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001e\u0010\u0081\u0001\u001a\u00020o2\u0006\u0010y\u001a\u00020'H\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J%\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0_*\u000e\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020a0_H\u0002J\u000e\u0010\u0085\u0001\u001a\u00020o*\u00030\u0086\u0001H\u0004R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00180\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u001a8F\u00a2\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0018X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00150\u001a8F\u00a2\u0006\u0006\u001a\u0004\b%\u0010\u001cR\u000e\u0010&\u001a\u00020'X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010*\u001a\u0010\u0012\u0004\u0012\u00020+\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0018X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010!R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0.X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020.X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00100R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0012\u00106\u001a\u000207X\u00a0\u0004\u00a2\u0006\u0006\u001a\u0004\b8\u00109R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020.X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u00100R\"\u0010<\u001a\u0010\u0012\u0004\u0012\u00020=\u0012\u0006\u0012\u0004\u0018\u0001020\u0018X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010!R\u001c\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020.X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u00100R\"\u0010A\u001a\u0010\u0012\u0004\u0012\u00020B\u0012\u0006\u0012\u0004\u0018\u0001020\u0018X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010!R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\"\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u0018X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010!\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0089\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3ComponentAdapter;",
         "messageBusWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "singleThreadedDispatcher",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "dataPointCacheManagerFactory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;",
         "additionalDependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;Ljava/util/List;)V",
         "_availableAtSomePoint",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "get_availableAtSomePoint",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "_connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "allDataPoints",
         "",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "availableAtSomePoint",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAvailableAtSomePoint",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "bootloaderVersion",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "Lcom/vdurmont/semver4j/Semver;",
         "getBootloaderVersion",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "cacheMutex",
         "Lkotlinx/coroutines/sync/Mutex;",
         "connectedState",
         "getConnectedState",
         "currentUseCase",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "dataPointCacheManager",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager;",
         "hardwareSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "getHardwareVersion",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "manufacturingDate",
         "",
         "getManufacturingDate",
         "getMessageBusScheduler",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "messageBusSchedulerComponent",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "getMessageBusSchedulerComponent$eds_adapter_bes3",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "partNumber",
         "getPartNumber",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productName",
         "getProductName",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "softwareVersion",
         "getSoftwareVersion",
         "bikeState",
         "K",
         "T",
         "dp",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "defaultValue",
         "useCases",
         "",
         "readTransformer",
         "Lkotlin/Function1;",
         "(Lcom/bosch/ebike/messagebus/ReadableDataPoint;Ljava/lang/Object;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "bikeStateSubscribable",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplSubscribable;",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "(Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;Ljava/lang/Object;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplSubscribable;",
         "bikeStateWritable",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplWritable;",
         "Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "writeTransformer",
         "(Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplWritable;",
         "bikeStateWritableSubscribable",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplWritableSubscribable;",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "(Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplWritableSubscribable;",
         "blockReporting",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
         "issueRole",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "callInfoManager",
         "params",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandParameters;",
         "(Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandParameters;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "callMessageBusRpc",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "arg",
         "inForeground",
         "(Lcom/bosch/ebike/messagebus/CallableDataPoint;Ljava/lang/Object;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "dataPointCreated",
         "",
         "deleteAllIssues",
         "deleteAllIssuesCommand",
         "withRole",
         "getIdentificationData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "getInfoMangerRpcForRole",
         "currentRole",
         "onUseCaseChanged",
         "connected",
         "newUseCase",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readBootloaderState",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "setConnected",
         "newConnected",
         "setConnected$eds_adapter_bes3",
         "(Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "useCaseChanged",
         "useCaseChanged$eds_adapter_bes3",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "guardIssueReturn",
         "subscribe",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateSubscriber;",
         "Companion",
         "InformationManagerError",
         "eds-adapter-bes3"
   }
)
public abstract class Bes3ComponentAdapterImpl extends AbstractService implements Bes3ComponentAdapter {
   @NotNull
   public static final Bes3ComponentAdapterImpl.Companion Companion = new Bes3ComponentAdapterImpl.Companion(null);
   @NotNull
   private final ComponentMessageBusWrapper messageBusWrapper;
   @NotNull
   private final MessageBusSchedulerService messageBusScheduler;
   @NotNull
   private final CoroutineDispatcher singleThreadedDispatcher;
   @NotNull
   private final List<BikeStateImpl<?, ?>> allDataPoints;
   @NotNull
   private final DataPointCacheManager dataPointCacheManager;
   @NotNull
   private final Mutex cacheMutex;
   @NotNull
   private final MutableStateFlow<EConnectedState> _connectedState;
   @NotNull
   private MainUseCase currentUseCase;
   @NotNull
   private final MutableStateFlow<Boolean> _availableAtSomePoint;
   @NotNull
   private final BikeStateImpl<ProductCode, String> productCode;
   @NotNull
   private final BikeStateImpl<SerialNumber, String> serialNumber;
   @NotNull
   private final BikeState<String> partNumber;
   @NotNull
   private final BikeStateImpl<SoftwareVersion, Semver> softwareVersion;
   @NotNull
   private final BikeStateImpl<SoftwareVersion, Semver> bootloaderVersion;
   @NotNull
   private final BikeStateImpl<ShortVersion, Semver> hardwareSoftwareVersion;
   @NotNull
   private final BikeState<Semver> hardwareVersion;
   @NotNull
   private final BikeState<String> manufacturingDate;
   @NotNull
   private final BikeState<String> productName;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes3ComponentAdapterImpl.class);

   public Bes3ComponentAdapterImpl(
      @NotNull ComponentMessageBusWrapper messageBusWrapper,
      @NotNull MessageBusSchedulerService messageBusScheduler,
      @NotNull CoroutineDispatcher singleThreadedDispatcher,
      @NotNull DataPointCacheManager.Factory dataPointCacheManagerFactory,
      @NotNull List<? extends IService> additionalDependencies
   ) {
      super(CollectionsKt.plus(CollectionsKt.listOf(messageBusScheduler), additionalDependencies));
      Intrinsics.checkNotNullParameter(messageBusWrapper, "messageBusWrapper");
      Intrinsics.checkNotNullParameter(messageBusScheduler, "messageBusScheduler");
      Intrinsics.checkNotNullParameter(singleThreadedDispatcher, "singleThreadedDispatcher");
      Intrinsics.checkNotNullParameter(dataPointCacheManagerFactory, "dataPointCacheManagerFactory");
      Intrinsics.checkNotNullParameter(additionalDependencies, "additionalDependencies");
      this.messageBusWrapper = messageBusWrapper;
      this.messageBusScheduler = messageBusScheduler;
      this.singleThreadedDispatcher = singleThreadedDispatcher;
      this.allDataPoints = new ArrayList<>();
      this.cacheMutex = KotlinBruecke.MutexKt_Mutex$default(false, 1, null);
      this.dataPointCacheManager = dataPointCacheManagerFactory.get(new Bes3ComponentAdapterImpl.$1(this));
      this._connectedState = AbstractService.Companion.state(EConnectedState.DISCONNECTED);
      this.currentUseCase = MainUseCase.START_CENTER;
      this._availableAtSomePoint = AbstractService.Companion.state(true);
      this.productCode = bikeState$default(this, this.messageBusWrapper.getProductCode(), null, null, Bes3ComponentAdapterImpl.productCode$1.INSTANCE, 4, null);
      this.serialNumber = bikeState$default(
         this, this.messageBusWrapper.getSerialNumber(), null, null, Bes3ComponentAdapterImpl.serialNumber$1.INSTANCE, 4, null
      );
      this.partNumber = bikeState$default(this, this.messageBusWrapper.getPartNumber(), null, null, Bes3ComponentAdapterImpl.partNumber$1.INSTANCE, 4, null);
      this.softwareVersion = bikeState$default(
         this, this.messageBusWrapper.getSoftwareVersion(), null, null, Bes3ComponentAdapterImpl.softwareVersion$1.INSTANCE, 4, null
      );
      this.bootloaderVersion = bikeState$default(
         this, this.messageBusWrapper.getBootloaderSoftwareVersion(), null, null, Bes3ComponentAdapterImpl.bootloaderVersion$1.INSTANCE, 4, null
      );
      this.hardwareSoftwareVersion = bikeState$default(
         this, this.messageBusWrapper.getHardwareSoftwareVersion(), null, null, Bes3ComponentAdapterImpl.hardwareSoftwareVersion$1.INSTANCE, 4, null
      );
      this.hardwareVersion = bikeState$default(
         this, this.messageBusWrapper.getHardwareVersion(), null, null, Bes3ComponentAdapterImpl.hardwareVersion$1.INSTANCE, 4, null
      );
      ReadableDataPoint dataPoint = this.messageBusWrapper.getManufacturingDate();
      MainUseCase[] useCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.PRODUCTION, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      this.manufacturingDate = (BikeState<String>)this.bikeState(dataPoint, null, SetsKt.setOf(useCases), Bes3ComponentAdapterImpl.manufacturingDate$1.INSTANCE);
      dataPoint = this.messageBusWrapper.getProductName();
      useCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.PRODUCTION, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      this.productName = (BikeState<String>)this.bikeState(dataPoint, null, SetsKt.setOf(useCases), Bes3ComponentAdapterImpl.productName$1.INSTANCE);
   }

   public Bes3ComponentAdapterImpl(
      ComponentMessageBusWrapper messageBusWrapper,
      MessageBusSchedulerService messageBusScheduler,
      CoroutineDispatcher singleThreadedDispatcher,
      DataPointCacheManager.Factory dataPointCacheManagerFactory,
      List additionalDependencies,
      int mask,
      DefaultConstructorMarker marker
   ) {
      this(messageBusWrapper, messageBusScheduler, singleThreadedDispatcher, dataPointCacheManagerFactory, (mask & 16) != 0 ? CollectionsKt.emptyList() : additionalDependencies);
   }

   @NotNull
   public final MessageBusSchedulerService getMessageBusScheduler() {
      return this.messageBusScheduler;
   }

   private final void dataPointCreated(BikeStateImpl<?, ?> dp) {
      this.allDataPoints.add(dp);
   }

   @NotNull
   public abstract MessageBusSchedulerComponent getMessageBusSchedulerComponent$eds_adapter_bes3();

   @Nullable
   public abstract Object readBootloaderState(@NotNull Continuation<? super Unit> $completion);

   @NotNull
   @Override
   public final StateFlow<EConnectedState> getConnectedState() {
      return FlowKt.asStateFlow(this._connectedState);
   }

   @NotNull
   protected final MutableStateFlow<Boolean> get_availableAtSomePoint() {
      return this._availableAtSomePoint;
   }

   @NotNull
   @Override
   public final StateFlow<Boolean> getAvailableAtSomePoint() {
      return FlowKt.asStateFlow(this._availableAtSomePoint);
   }

   @NotNull
   public BikeStateImpl<ProductCode, String> getProductCode() {
      return this.productCode;
   }

   @NotNull
   public BikeStateImpl<SerialNumber, String> getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   @Override
   public BikeState<String> getPartNumber() {
      return this.partNumber;
   }

   @NotNull
   public BikeStateImpl<SoftwareVersion, Semver> getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   public BikeStateImpl<SoftwareVersion, Semver> getBootloaderVersion() {
      return this.bootloaderVersion;
   }

   @NotNull
   public BikeStateImpl<ShortVersion, Semver> getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   @Override
   public BikeState<Semver> getHardwareVersion() {
      return this.hardwareVersion;
   }

   @NotNull
   @Override
   public BikeState<String> getManufacturingDate() {
      return this.manufacturingDate;
   }

   @NotNull
   @Override
   public BikeState<String> getProductName() {
      return this.productName;
   }

   @NotNull
   @Override
   public Either<ErrorResult, IdentificationData> getIdentificationData() {
      String serialNumber = this.getSerialNumber().getValue();
      String partNumber = this.getPartNumber().getValue();
      String productCode = this.getProductCode().getValue();
      Semver softwareVersion = this.getSoftwareVersion().getValue();
      Semver hardwareSoftwareVersion = this.getHardwareSoftwareVersion().getValue();
      Semver hardwareVersion = this.getHardwareVersion().getValue();
      Semver bootloaderVersion = this.getBootloaderVersion().getValue();
      if (serialNumber != null && productCode != null && softwareVersion != null && hardwareSoftwareVersion != null && bootloaderVersion != null) {
         Either identificationData = Either.right(
            new IdentificationData(
               serialNumber,
               partNumber,
               productCode,
               softwareVersion,
               hardwareSoftwareVersion,
               hardwareVersion,
               bootloaderVersion,
               this.getConnectedState().getValue() == EConnectedState.BOOTLOADER
            )
         );
         Intrinsics.checkNotNullExpressionValue(identificationData, "right(\n      Identificat\u2026nnectedState.BOOTLOADER))");
         return identificationData;
      } else {
         Logger logger = LOGGER;
         Object[] logArguments = new Object[]{this.getComponentId(), serialNumber, productCode, softwareVersion, hardwareSoftwareVersion, bootloaderVersion};
         logger.error("One of these is null for {}: {} | {} | {} | {} | {}", logArguments);
         Either errorResult = Either.left(new ErrorMessage("Base identification data could not be read for " + this.getComponentId()));
         Intrinsics.checkNotNullExpressionValue(errorResult, "left(ErrorResult.ErrorMe\u2026 read for $componentId\"))");
         return errorResult;
      }
   }

   @Nullable
   @Override
   public Object deleteAllIssues(@NotNull IssueRole issueRole, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return deleteAllIssues$suspendImpl(this, issueRole, $completion);
   }

   static Object deleteAllIssues$suspendImpl(Bes3ComponentAdapterImpl $this, IssueRole issueRole, Continuation $completion) {
      Bes3ComponentAdapterImpl.deleteAllIssues$1 $continuation;
      label37: {
         if ($completion instanceof Bes3ComponentAdapterImpl.deleteAllIssues$1) {
            $continuation = (Bes3ComponentAdapterImpl.deleteAllIssues$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new Bes3ComponentAdapterImpl.deleteAllIssues$1($this, $completion);
      }

      Bes3ComponentAdapterImpl finalReceiver;
      Either result;
      label31: {
         Bes3ComponentAdapterImpl receiver;
         Object deleteAllIssuesResultRaw;
         label40: {
            Object $result = $continuation.result;
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Bes3ComponentAdapterImpl andThenReceiver;
            Object blockReportingResultRaw;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  andThenReceiver = $this;
                  receiver = $this;
                  $continuation.L$0 = $this;
                  $continuation.L$1 = issueRole;
                  $continuation.L$2 = receiver;
                  $continuation.L$3 = andThenReceiver;
                  $continuation.label = 1;
                  blockReportingResultRaw = $this.blockReporting(issueRole, $continuation);
                  if (blockReportingResultRaw == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  andThenReceiver = (Bes3ComponentAdapterImpl)$continuation.L$3;
                  receiver = (Bes3ComponentAdapterImpl)$continuation.L$2;
                  issueRole = (IssueRole)$continuation.L$1;
                  $this = (Bes3ComponentAdapterImpl)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  blockReportingResultRaw = $result;
                  break;
               case 2:
                  receiver = (Bes3ComponentAdapterImpl)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  deleteAllIssuesResultRaw = $result;
                  break label40;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Object blockReportingResult = blockReportingResultRaw;
            finalReceiver = receiver;
            Either $this$andThenKt$iv = andThenReceiver.guardIssueReturn((Either<ErrorResult, ExecuteInformationManagerCommandReturn>)blockReportingResult);
            if ($this$andThenKt$iv.isLeft()) {
               result = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(result, "{\n    this.coerceLeft()\n  }");
               break label31;
            }

            ExecuteInformationManagerCommandReturn commandReturn = (ExecuteInformationManagerCommandReturn)$this$andThenKt$iv.getRight();
            receiver = receiver;
            $continuation.L$0 = receiver;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 2;
            deleteAllIssuesResultRaw = $this.deleteAllIssuesCommand(issueRole, $continuation);
            if (deleteAllIssuesResultRaw == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         result = (Either)deleteAllIssuesResultRaw;
         finalReceiver = receiver;
      }

      Either discardedResult = finalReceiver.guardIssueReturn(result).discard();
      Intrinsics.checkNotNullExpressionValue(discardedResult, "blockReporting(issueRole\u2026rdIssueReturn().discard()");
      return discardedResult;
   }

   private final Either<ErrorResult, ExecuteInformationManagerCommandReturn> guardIssueReturn(
      Either<ErrorResult, ExecuteInformationManagerCommandReturn> $this$guardIssueReturn
   ) {
      Either guardedResult = $this$guardIssueReturn.guard(Bes3ComponentAdapterImpl::guardIssueReturn$lambda$1, Bes3ComponentAdapterImpl::guardIssueReturn$lambda$2);
      Intrinsics.checkNotNullExpressionValue(guardedResult, "this.guard({ it.returnVa\u2026ror(it.returnValue)\n    }");
      return guardedResult;
   }

   private final Object blockReporting(IssueRole issueRole, Continuation<? super Either<ErrorResult, ExecuteInformationManagerCommandReturn>> $completion) {
      ExecuteInformationManagerCommandParameters blockReportingParam = ExecuteInformationManagerCommandParameters.newBuilder()
         .setCommand(DiagnosticCommandEnum.BLOCK_REPORTING)
         .build();
      Intrinsics.checkNotNullExpressionValue(blockReportingParam, "blockReportingParam");
      return this.callInfoManager(blockReportingParam, issueRole, $completion);
   }

   private final Object callInfoManager(
      ExecuteInformationManagerCommandParameters params,
      IssueRole issueRole,
      Continuation<? super Either<ErrorResult, ExecuteInformationManagerCommandReturn>> $completion
   ) {
      LOGGER.debug("Will make RPC getInformationManagerAccessRpc with params: {}", params);
      CallableDataPoint infoManagerRpc = this.getInfoMangerRpcForRole(issueRole);
      return this.callMessageBusRpc(infoManagerRpc, params, false, $completion);
   }

   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getInfoMangerRpcForRole(
      IssueRole currentRole
   ) {
      return switch (Bes3ComponentAdapterImpl.WhenMappings.$EnumSwitchMapping$0[currentRole.ordinal()]) {
         case 1 -> {
            LOGGER.debug("using executeInformationManagerCommandBosch");
            yield this.messageBusWrapper.getExecuteInformationManagerCommandBosch();
         }
         case 2 -> {
            LOGGER.debug("using executeInformationManagerCommandOem");
            yield this.messageBusWrapper.getExecuteInformationManagerCommandOem();
         }
         case 3 -> {
            LOGGER.debug("using executeInformationManagerCommandSp");
            yield this.messageBusWrapper.getExecuteInformationManagerCommandSp();
         }
         case 4 -> {
            LOGGER.debug("using executeInformationManagerCommandIbd");
            yield this.messageBusWrapper.getExecuteInformationManagerCommandIbd();
         }
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final Object deleteAllIssuesCommand(
      IssueRole withRole, Continuation<? super Either<ErrorResult, ExecuteInformationManagerCommandReturn>> $completion
   ) {
      DiagnosticCommandEnum diagCommand = DiagnosticCommandEnum.DELETE_ALL_ISSUES;
      ExecuteInformationManagerCommandParameters rpcParam = ExecuteInformationManagerCommandParameters.newBuilder().setCommand(diagCommand).build();
      Intrinsics.checkNotNullExpressionValue(rpcParam, "rpcParam");
      return this.callInfoManager(rpcParam, withRole, $completion);
   }

   // REKONSTRUIERT aus Bytecode.
   // Kotlin-Absicht:
   //   LOGGER.info("new connected state for ${this::class.simpleName}: $newConnected")
   //   val connectedInApplication = newConnected == APPLICATION
   //   _connectedState.value = newConnected
   //   cacheMutex.withLock {
   //      dataPointCacheManager.connectedEvent(connectedInApplication)
   //      if (newConnected == BOOTLOADER) readBootloaderState()
   //      onUseCaseChanged(newConnected, currentUseCase)
   //   }
   // Zustände/Felder (L$0..L$2, I$0, label 0..4) und try-Bereiche (unlock nur bei Ausnahme bzw. nach Ende,
   // nicht beim Suspendieren) wie im Bytecode.
   @Nullable
   public final Object setConnected$eds_adapter_bes3(@NotNull EConnectedState newConnected, @NotNull Continuation<? super Unit> $completion) {
      Bes3ComponentAdapterImpl.setConnected$1 $continuation;
      label20: {
         if ($completion instanceof Bes3ComponentAdapterImpl.setConnected$1) {
            $continuation = (Bes3ComponentAdapterImpl.setConnected$1)$completion;
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes3ComponentAdapterImpl.setConnected$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Bes3ComponentAdapterImpl $this = this;
      boolean connectedInApplication = false;
      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      int step;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.info("new connected state for " + Reflection.getOrCreateKotlinClass($this.getClass()).getSimpleName() + ": " + newConnected);
            connectedInApplication = newConnected == EConnectedState.APPLICATION;
            $this._connectedState.setValue(newConnected);
            $this$withLock_u24default$iv = $this.cacheMutex;
            owner$iv = null;
            $continuation.L$0 = $this;
            $continuation.L$1 = newConnected;
            $continuation.L$2 = $this$withLock_u24default$iv;
            $continuation.I$0 = connectedInApplication ? 1 : 0;
            $continuation.label = 1;
            if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            step = 1;
            break;
         case 1:
            connectedInApplication = $continuation.I$0 != 0;
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
            newConnected = (EConnectedState)$continuation.L$1;
            $this = (Bes3ComponentAdapterImpl)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            step = 1;
            break;
         case 2:
         case 3:
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
            newConnected = (EConnectedState)$continuation.L$1;
            $this = (Bes3ComponentAdapterImpl)$continuation.L$0;
            step = $continuation.label;
            break;
         case 4:
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$0;
            step = 4;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      try {
         if (step == 1 || step == 2) {
            if (step == 1) {
               DataPointCacheManager cacheManager = $this.dataPointCacheManager;
               $continuation.L$0 = $this;
               $continuation.L$1 = newConnected;
               $continuation.L$2 = $this$withLock_u24default$iv;
               $continuation.label = 2;
               if (cacheManager.connectedEvent(connectedInApplication, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            } else {
               ResultKt.throwOnFailure($result);
            }

            if (newConnected == EConnectedState.BOOTLOADER) {
               $continuation.L$0 = $this;
               $continuation.L$1 = newConnected;
               $continuation.L$2 = $this$withLock_u24default$iv;
               $continuation.label = 3;
               if ($this.readBootloaderState($continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }
         } else if (step == 3) {
            ResultKt.throwOnFailure($result);
         }

         if (step != 4) {
            MainUseCase useCase = $this.currentUseCase;
            $continuation.L$0 = $this$withLock_u24default$iv;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.label = 4;
            if ($this.onUseCaseChanged(newConnected, useCase, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         } else {
            ResultKt.throwOnFailure($result);
         }

         Unit unit = Unit.INSTANCE;
      } catch (Throwable throwable) {
         $this$withLock_u24default$iv.unlock(owner$iv);
         throw throwable;
      }

      $this$withLock_u24default$iv.unlock(owner$iv);
      return Unit.INSTANCE;
   }

   // REKONSTRUIERT aus Bytecode.
   // Kotlin-Absicht:
   //   LOGGER.info("new use case for ${this::class.simpleName}: $newUseCase")
   //   cacheMutex.withLock {
   //      currentUseCase = newUseCase
   //      dataPointCacheManager.mainUseCaseEvent(newUseCase)
   //      onUseCaseChanged(connectedState.value, newUseCase)
   //   }
   @Nullable
   public final Object useCaseChanged$eds_adapter_bes3(@NotNull MainUseCase newUseCase, @NotNull Continuation<? super Unit> $completion) {
      Bes3ComponentAdapterImpl.useCaseChanged$1 $continuation;
      label20: {
         if ($completion instanceof Bes3ComponentAdapterImpl.useCaseChanged$1) {
            $continuation = (Bes3ComponentAdapterImpl.useCaseChanged$1)$completion;
            if (($continuation.label & Integer.MIN_VALUE) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new Bes3ComponentAdapterImpl.useCaseChanged$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Bes3ComponentAdapterImpl $this = this;
      Mutex $this$withLock_u24default$iv;
      Object owner$iv;
      int step;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            LOGGER.info("new use case for " + Reflection.getOrCreateKotlinClass($this.getClass()).getSimpleName() + ": " + newUseCase);
            $this$withLock_u24default$iv = $this.cacheMutex;
            owner$iv = null;
            $continuation.L$0 = $this;
            $continuation.L$1 = newUseCase;
            $continuation.L$2 = $this$withLock_u24default$iv;
            $continuation.label = 1;
            if ($this$withLock_u24default$iv.lock(owner$iv, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }

            step = 1;
            break;
         case 1:
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
            newUseCase = (MainUseCase)$continuation.L$1;
            $this = (Bes3ComponentAdapterImpl)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            step = 1;
            break;
         case 2:
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$2;
            newUseCase = (MainUseCase)$continuation.L$1;
            $this = (Bes3ComponentAdapterImpl)$continuation.L$0;
            step = 2;
            break;
         case 3:
            owner$iv = null;
            $this$withLock_u24default$iv = (Mutex)$continuation.L$0;
            step = 3;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      try {
         if (step == 1) {
            $this.currentUseCase = newUseCase;
            DataPointCacheManager cacheManager = $this.dataPointCacheManager;
            $continuation.L$0 = $this;
            $continuation.L$1 = newUseCase;
            $continuation.L$2 = $this$withLock_u24default$iv;
            $continuation.label = 2;
            if (cacheManager.mainUseCaseEvent(newUseCase, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         } else if (step == 2) {
            ResultKt.throwOnFailure($result);
         }

         if (step != 3) {
            EConnectedState connectedState = (EConnectedState)$this.getConnectedState().getValue();
            $continuation.L$0 = $this$withLock_u24default$iv;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.label = 3;
            if ($this.onUseCaseChanged(connectedState, newUseCase, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         } else {
            ResultKt.throwOnFailure($result);
         }

         Unit unit = Unit.INSTANCE;
      } catch (Throwable throwable) {
         $this$withLock_u24default$iv.unlock(owner$iv);
         throw throwable;
      }

      $this$withLock_u24default$iv.unlock(owner$iv);
      return Unit.INSTANCE;
   }

   @Nullable
   protected Object onUseCaseChanged(@NotNull EConnectedState connected, @NotNull MainUseCase newUseCase, @NotNull Continuation<? super Unit> $completion) {
      return onUseCaseChanged$suspendImpl(this, connected, newUseCase, $completion);
   }

   static Object onUseCaseChanged$suspendImpl(Bes3ComponentAdapterImpl $this, EConnectedState connected, MainUseCase newUseCase, Continuation $completion) {
      return Unit.INSTANCE;
   }

   @NotNull
   protected final <K, T> BikeStateImpl<K, T> bikeState(
      @NotNull ReadableDataPoint<K> dp,
      T defaultValue,
      @NotNull Set<? extends MainUseCase> useCases,
      @NotNull Function1<? super K, ? extends T> readTransformer
   ) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      BikeStateImpl bikeStateImpl = new BikeStateImpl<>(
         this.getConnectedState(), this.singleThreadedDispatcher, this.messageBusScheduler, dp, defaultValue, useCases, readTransformer
      );
      BikeStateImpl p0 = bikeStateImpl;
      this.dataPointCreated(p0);
      return bikeStateImpl;
   }

   public static BikeStateImpl bikeState$default(
      Bes3ComponentAdapterImpl $this, ReadableDataPoint dp, Object defaultValue, Set useCases, Function1 readTransformer, int mask, Object marker
   ) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bikeState");
      }

      if ((mask & 4) != 0) {
         useCases = SetsKt.emptySet();
      }

      return $this.bikeState(dp, defaultValue, useCases, readTransformer);
   }

   @NotNull
   protected final <K, T> BikeStateImplWritable<K, T> bikeStateWritable(
      @NotNull ReadableWritableDataPoint<K> dp,
      T defaultValue,
      @NotNull Function1<? super T, ? extends K> writeTransformer,
      @NotNull Set<? extends MainUseCase> useCases,
      @NotNull Function1<? super K, ? extends T> readTransformer
   ) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(writeTransformer, "writeTransformer");
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      BikeStateImplWritable bikeStateWritableImpl = new BikeStateImplWritable<>(
         this.getConnectedState(), this.singleThreadedDispatcher, this.messageBusScheduler, dp, defaultValue, writeTransformer, useCases, readTransformer
      );
      BikeStateImpl p0 = bikeStateWritableImpl;
      this.dataPointCreated(p0);
      return bikeStateWritableImpl;
   }

   public static BikeStateImplWritable bikeStateWritable$default(
      Bes3ComponentAdapterImpl $this, ReadableWritableDataPoint dp, Object defaultValue, Function1 writeTransformer, Set useCases, Function1 readTransformer, int mask, Object marker
   ) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bikeStateWritable");
      }

      if ((mask & 8) != 0) {
         useCases = SetsKt.emptySet();
      }

      return $this.bikeStateWritable(dp, defaultValue, writeTransformer, useCases, readTransformer);
   }

   @NotNull
   protected final <K, T> BikeStateImplSubscribable<K, T> bikeStateSubscribable(
      @NotNull ReadableSubscribableDataPoint<K> dp,
      T defaultValue,
      @NotNull Set<? extends MainUseCase> useCases,
      @NotNull Function1<? super K, ? extends T> readTransformer
   ) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      BikeStateImplSubscribable bikeStateSubscribableImpl = new BikeStateImplSubscribable<>(
         this.getConnectedState(), this.singleThreadedDispatcher, this.messageBusScheduler, dp, defaultValue, useCases, readTransformer
      );
      BikeStateImpl p0 = bikeStateSubscribableImpl;
      this.dataPointCreated(p0);
      return bikeStateSubscribableImpl;
   }

   public static BikeStateImplSubscribable bikeStateSubscribable$default(
      Bes3ComponentAdapterImpl $this, ReadableSubscribableDataPoint dp, Object defaultValue, Set useCases, Function1 readTransformer, int mask, Object marker
   ) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bikeStateSubscribable");
      }

      if ((mask & 4) != 0) {
         useCases = SetsKt.emptySet();
      }

      return $this.bikeStateSubscribable(dp, defaultValue, useCases, readTransformer);
   }

   @NotNull
   protected final <K, T> BikeStateImplWritableSubscribable<K, T> bikeStateWritableSubscribable(
      @NotNull ReadableWritableSubscribableDataPoint<K> dp,
      T defaultValue,
      @NotNull Function1<? super T, ? extends K> writeTransformer,
      @NotNull Set<? extends MainUseCase> useCases,
      @NotNull Function1<? super K, ? extends T> readTransformer
   ) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(writeTransformer, "writeTransformer");
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      BikeStateImplWritableSubscribable bikeStateWritableSubscribableImpl = new BikeStateImplWritableSubscribable<>(
         this.getConnectedState(), this.singleThreadedDispatcher, this.messageBusScheduler, dp, defaultValue, writeTransformer, useCases, readTransformer
      );
      BikeStateImpl p0 = bikeStateWritableSubscribableImpl;
      this.dataPointCreated(p0);
      return bikeStateWritableSubscribableImpl;
   }

   public static BikeStateImplWritableSubscribable bikeStateWritableSubscribable$default(
      Bes3ComponentAdapterImpl $this, ReadableWritableSubscribableDataPoint dp, Object defaultValue, Function1 writeTransformer, Set useCases, Function1 readTransformer, int mask, Object marker
   ) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bikeStateWritableSubscribable");
      }

      if ((mask & 8) != 0) {
         useCases = SetsKt.emptySet();
      }

      return $this.bikeStateWritableSubscribable(dp, defaultValue, writeTransformer, useCases, readTransformer);
   }

   @Nullable
   protected final <K, T> Object callMessageBusRpc(
      @NotNull CallableDataPoint<K, T> dp, K arg, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, T>> $completion
   ) {
      Continuation completion = $completion;
      SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(completion));
      Continuation cont = safeContinuation;
      this.messageBusScheduler
         .receiveRequest(
            (RequestSuspend<?>)(
               new RpcRequest<>(
                  inForeground,
                  dp,
                  arg,
                  (Function2)(
                     new Bes3ComponentAdapterImpl.callMessageBusRpc$2$1<>(cont, null)
                  )
               )
            )
         );
      Object result = safeContinuation.getOrThrow();
      if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended($completion);
      }

      return result;
   }

   protected final void subscribe(@NotNull BikeStateSubscriber $this$subscribe) {
      Intrinsics.checkNotNullParameter($this$subscribe, "<this>");
      $this$subscribe.subscribe(this.getScope());
   }

   private static final boolean guardIssueReturn$lambda$1(ExecuteInformationManagerCommandReturn it) {
      return it.getReturnValue() == DiagnosticReturnValueEnum.SUCCESS;
   }

   private static final ErrorResult guardIssueReturn$lambda$2(ExecuteInformationManagerCommandReturn it) {
      DiagnosticReturnValueEnum returnValue = it.getReturnValue();
      Intrinsics.checkNotNullExpressionValue(returnValue, "it.returnValue");
      return new Bes3ComponentAdapterImpl.InformationManagerError(returnValue);
   }

   public static final Object access$blockReporting(Bes3ComponentAdapterImpl $this, IssueRole issueRole, Continuation $completion) {
      return $this.blockReporting(issueRole, $completion);
   }

   public static final Object access$callInfoManager(
      Bes3ComponentAdapterImpl $this, ExecuteInformationManagerCommandParameters params, IssueRole issueRole, Continuation $completion
   ) {
      return $this.callInfoManager(params, issueRole, $completion);
   }

   public static final Object access$deleteAllIssuesCommand(Bes3ComponentAdapterImpl $this, IssueRole withRole, Continuation $completion) {
      return $this.deleteAllIssuesCommand(withRole, $completion);
   }

   public static final List access$getAllDataPoints$p(Bes3ComponentAdapterImpl $this) {
      return $this.allDataPoints;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "", "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;", "invoke"}
   )
   static final class $1 extends Lambda<List<? extends BikeStateImpl<?, ?>>> implements Function0<List<? extends BikeStateImpl<?, ?>>> {
      final Bes3ComponentAdapterImpl this$0;

      $1(Bes3ComponentAdapterImpl $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final List<BikeStateImpl<?, ?>> invoke() {
         return Bes3ComponentAdapterImpl.access$getAllDataPoints$p(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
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
      k = 1,
      xi = 48,
      d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$InformationManagerError;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "e",
            "Lcom/bosch/ebike/bes3/messagebus/DiagnosticReturnValueEnumType$DiagnosticReturnValueEnum;",
            "(Lcom/bosch/ebike/bes3/messagebus/DiagnosticReturnValueEnumType$DiagnosticReturnValueEnum;)V",
            "getE",
            "()Lcom/bosch/ebike/bes3/messagebus/DiagnosticReturnValueEnumType$DiagnosticReturnValueEnum;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "eds-adapter-bes3"
      }
   )
   private static final class InformationManagerError extends ErrorResult {
      @NotNull
      private final DiagnosticReturnValueEnum e;

      public InformationManagerError(@NotNull DiagnosticReturnValueEnum e) {
         super();
         Intrinsics.checkNotNullParameter(e, "e");
         this.e = e;
      }

      @NotNull
      public final DiagnosticReturnValueEnum getE() {
         return this.e;
      }

      @NotNull
      public final DiagnosticReturnValueEnum component1() {
         return this.e;
      }

      @NotNull
      public final Bes3ComponentAdapterImpl.InformationManagerError copy(@NotNull DiagnosticReturnValueEnum e) {
         Intrinsics.checkNotNullParameter(e, "e");
         return new Bes3ComponentAdapterImpl.InformationManagerError(e);
      }

      public static Bes3ComponentAdapterImpl.InformationManagerError copy$default(
         Bes3ComponentAdapterImpl.InformationManagerError $this, DiagnosticReturnValueEnum e, int mask, Object marker
      ) {
         if ((mask & 1) != 0) {
            e = $this.e;
         }

         return $this.copy(e);
      }

      @NotNull
      @Override
      public String toString() {
         return "InformationManagerError(e=" + this.e + ")";
      }

      @Override
      public int hashCode() {
         return this.e.hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof Bes3ComponentAdapterImpl.InformationManagerError otherError) ? false : this.e == otherError.e;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/vdurmont/semver4j/Semver;", "it", "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;", "invoke"}
   )
   static final class bootloaderVersion$1 extends Lambda<Semver> implements Function1<SoftwareVersion, Semver> {
      public static final Bes3ComponentAdapterImpl.bootloaderVersion$1 INSTANCE = new Bes3ComponentAdapterImpl.bootloaderVersion$1();

      bootloaderVersion$1() {
         super(1);
      }

      @Nullable
      public final Semver invoke(@NotNull SoftwareVersion it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return SemverUtils.tryParseVersion(it.getValue());
      }
   }

   @DebugMetadata(
      f = "Bes3ComponentAdapterImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3ComponentAdapterImpl$callMessageBusRpc$2$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00030\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "K",
            "T",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;"
      }
   )
   static final class callMessageBusRpc$2$1<T> extends SuspendLambda implements Function2<Either<ErrorResult, T>, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Continuation<Either<ErrorResult, T>> $cont;

      callMessageBusRpc$2$1(Continuation $cont, Continuation $completion) {
         super(2, $completion);
         this.$cont = $cont;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Either it = (Either)this.L$0;
               this.$cont.resumeWith(KotlinBruecke.Result_constructor$impl(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes3ComponentAdapterImpl.callMessageBusRpc$2$1 continuation = new Bes3ComponentAdapterImpl.callMessageBusRpc$2$1(this.$cont, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Either<ErrorResult, T> p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3ComponentAdapterImpl.callMessageBusRpc$2$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes3ComponentAdapterImpl.kt",
      l = {137, 138},
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"$this", "issueRole"},
      m = "deleteAllIssues$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3ComponentAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class deleteAllIssues$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      Object result;
      final Bes3ComponentAdapterImpl this$0;
      int label;

      deleteAllIssues$1(Bes3ComponentAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes3ComponentAdapterImpl.deleteAllIssues$suspendImpl(this.this$0, null, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/vdurmont/semver4j/Semver;", "it", "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;", "invoke"}
   )
   static final class hardwareSoftwareVersion$1 extends Lambda<Semver> implements Function1<ShortVersion, Semver> {
      public static final Bes3ComponentAdapterImpl.hardwareSoftwareVersion$1 INSTANCE = new Bes3ComponentAdapterImpl.hardwareSoftwareVersion$1();

      hardwareSoftwareVersion$1() {
         super(1);
      }

      @Nullable
      public final Semver invoke(@NotNull ShortVersion it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return SemverUtils.tryParseVersion(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/vdurmont/semver4j/Semver;", "it", "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;", "invoke"}
   )
   static final class hardwareVersion$1 extends Lambda<Semver> implements Function1<ShortVersion, Semver> {
      public static final Bes3ComponentAdapterImpl.hardwareVersion$1 INSTANCE = new Bes3ComponentAdapterImpl.hardwareVersion$1();

      hardwareVersion$1() {
         super(1);
      }

      @Nullable
      public final Semver invoke(@NotNull ShortVersion it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return SemverUtils.tryParseVersion(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;", "invoke"}
   )
   static final class manufacturingDate$1 extends Lambda<String> implements Function1<DateDDMMYYYY, String> {
      public static final Bes3ComponentAdapterImpl.manufacturingDate$1 INSTANCE = new Bes3ComponentAdapterImpl.manufacturingDate$1();

      manufacturingDate$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull DateDDMMYYYY it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/PartNumber;", "invoke"}
   )
   static final class partNumber$1 extends Lambda<String> implements Function1<PartNumber, String> {
      public static final Bes3ComponentAdapterImpl.partNumber$1 INSTANCE = new Bes3ComponentAdapterImpl.partNumber$1();

      partNumber$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull PartNumber it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/ProductCode;", "invoke"}
   )
   static final class productCode$1 extends Lambda<String> implements Function1<ProductCode, String> {
      public static final Bes3ComponentAdapterImpl.productCode$1 INSTANCE = new Bes3ComponentAdapterImpl.productCode$1();

      productCode$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull ProductCode it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/ProductName;", "invoke"}
   )
   static final class productName$1 extends Lambda<String> implements Function1<ProductName, String> {
      public static final Bes3ComponentAdapterImpl.productName$1 INSTANCE = new Bes3ComponentAdapterImpl.productName$1();

      productName$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull ProductName it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;", "invoke"}
   )
   static final class serialNumber$1 extends Lambda<String> implements Function1<SerialNumber, String> {
      public static final Bes3ComponentAdapterImpl.serialNumber$1 INSTANCE = new Bes3ComponentAdapterImpl.serialNumber$1();

      serialNumber$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull SerialNumber it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @DebugMetadata(
      f = "Bes3ComponentAdapterImpl.kt",
      l = {270, 208, 210, 212},
      i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 3},
      s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"},
      n = {
            "this",
            "newConnected",
            "$this$withLock_u24default$iv",
            "connectedInApplication",
            "this",
            "newConnected",
            "$this$withLock_u24default$iv",
            "this",
            "newConnected",
            "$this$withLock_u24default$iv",
            "$this$withLock_u24default$iv"
      },
      m = "setConnected$eds_adapter_bes3",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3ComponentAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class setConnected$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      int I$0;
      Object result;
      final Bes3ComponentAdapterImpl this$0;
      int label;

      setConnected$1(Bes3ComponentAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.setConnected$eds_adapter_bes3(null, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lcom/vdurmont/semver4j/Semver;", "it", "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;", "invoke"}
   )
   static final class softwareVersion$1 extends Lambda<Semver> implements Function1<SoftwareVersion, Semver> {
      public static final Bes3ComponentAdapterImpl.softwareVersion$1 INSTANCE = new Bes3ComponentAdapterImpl.softwareVersion$1();

      softwareVersion$1() {
         super(1);
      }

      @Nullable
      public final Semver invoke(@NotNull SoftwareVersion it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return SemverUtils.tryParseVersion(it.getValue());
      }
   }

   @DebugMetadata(
      f = "Bes3ComponentAdapterImpl.kt",
      l = {270, 220, 221},
      i = {0, 0, 0, 1, 1, 1, 2},
      s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0"},
      n = {"this", "newUseCase", "$this$withLock_u24default$iv", "this", "newUseCase", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"},
      m = "useCaseChanged$eds_adapter_bes3",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3ComponentAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class useCaseChanged$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final Bes3ComponentAdapterImpl this$0;
      int label;

      useCaseChanged$1(Bes3ComponentAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.useCaseChanged$eds_adapter_bes3(null, this);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.values().length];
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.BOSCH.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.OEM.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.SP.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.IBD.ordinal()] = 4;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
