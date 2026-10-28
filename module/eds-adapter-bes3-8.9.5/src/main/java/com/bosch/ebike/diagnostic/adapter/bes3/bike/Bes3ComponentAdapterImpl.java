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
      ReadableDataPoint var10002 = this.messageBusWrapper.getManufacturingDate();
      MainUseCase[] var6 = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.PRODUCTION, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      this.manufacturingDate = (BikeState<String>)this.bikeState(var10002, null, SetsKt.setOf(var6), Bes3ComponentAdapterImpl.manufacturingDate$1.INSTANCE);
      var10002 = this.messageBusWrapper.getProductName();
      var6 = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.PRODUCTION, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      this.productName = (BikeState<String>)this.bikeState(var10002, null, SetsKt.setOf(var6), Bes3ComponentAdapterImpl.productName$1.INSTANCE);
   }

   public Bes3ComponentAdapterImpl(
      ComponentMessageBusWrapper var1,
      MessageBusSchedulerService var2,
      CoroutineDispatcher var3,
      DataPointCacheManager.Factory var4,
      List var5,
      int var6,
      DefaultConstructorMarker var7
   ) {
      if ((var6 & 16) != 0) {
         var5 = CollectionsKt.emptyList();
      }

      this(var1, var2, var3, var4, var5);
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
   public abstract Object readBootloaderState(@NotNull Continuation<? super Unit> var1);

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
         Either var10 = Either.right(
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
         Intrinsics.checkNotNullExpressionValue(var10, "right(\n      Identificat\u2026nnectedState.BOOTLOADER))");
         return var10;
      } else {
         Logger var10000 = LOGGER;
         Object[] var8 = new Object[]{this.getComponentId(), serialNumber, productCode, softwareVersion, hardwareSoftwareVersion, bootloaderVersion};
         var10000.error("One of these is null for {}: {} | {} | {} | {} | {}", var8);
         Either var9 = Either.left(new ErrorMessage("Base identification data could not be read for " + this.getComponentId()));
         Intrinsics.checkNotNullExpressionValue(var9, "left(ErrorResult.ErrorMe\u2026 read for $componentId\"))");
         return var9;
      }
   }

   @Nullable
   @Override
   public Object deleteAllIssues(@NotNull IssueRole issueRole, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return deleteAllIssues$suspendImpl(this, issueRole, $completion);
   }

   static Object deleteAllIssues$suspendImpl(Bes3ComponentAdapterImpl $this, IssueRole issueRole, Continuation var2) {
      Bes3ComponentAdapterImpl.deleteAllIssues$1 $continuation;
      label37: {
         if (var2 instanceof Bes3ComponentAdapterImpl.deleteAllIssues$1) {
            $continuation = (Bes3ComponentAdapterImpl.deleteAllIssues$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new Bes3ComponentAdapterImpl.deleteAllIssues$1($this, var2);
      }

      Bes3ComponentAdapterImpl var16;
      Either var18;
      label31: {
         Bes3ComponentAdapterImpl var6;
         label40: {
            Object $result = $continuation.result;
            Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Bes3ComponentAdapterImpl var7;
            Object var15;
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var7 = $this;
                  var6 = $this;
                  $continuation.L$0 = $this;
                  $continuation.L$1 = issueRole;
                  $continuation.L$2 = var6;
                  $continuation.L$3 = var7;
                  $continuation.label = 1;
                  var15 = $this.blockReporting(issueRole, $continuation);
                  if (var15 == var11) {
                     return var11;
                  }
                  break;
               case 1:
                  var7 = (Bes3ComponentAdapterImpl)$continuation.L$3;
                  var6 = (Bes3ComponentAdapterImpl)$continuation.L$2;
                  issueRole = (IssueRole)$continuation.L$1;
                  $this = (Bes3ComponentAdapterImpl)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var15 = $result;
                  break;
               case 2:
                  int $i$f$andThenKt = 0;
                  int $i$a$$andThenKt$Bes3ComponentAdapterImpl$deleteAllIssues$2 = 0;
                  var6 = (Bes3ComponentAdapterImpl)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break label40;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Object var8 = var15;
            var16 = var6;
            Either $this$andThenKt$iv = var7.guardIssueReturn((Either<ErrorResult, ExecuteInformationManagerCommandReturn>)var8);
            int $i$f$andThenKt = 0;
            if ($this$andThenKt$iv.isLeft()) {
               var18 = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(var18, "{\n    this.coerceLeft()\n  }");
               break label31;
            }

            ExecuteInformationManagerCommandReturn var10001 = (ExecuteInformationManagerCommandReturn)$this$andThenKt$iv.getRight();
            var6 = var6;
            int $i$a$$andThenKt$Bes3ComponentAdapterImpl$deleteAllIssues$2 = 0;
            $continuation.L$0 = var6;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.label = 2;
            var10000 = $this.deleteAllIssuesCommand(issueRole, $continuation);
            if (var10000 == var11) {
               return var11;
            }
         }

         var18 = (Either)var10000;
         var16 = var6;
      }

      Either var17 = var16.guardIssueReturn(var18).discard();
      Intrinsics.checkNotNullExpressionValue(var17, "blockReporting(issueRole\u2026rdIssueReturn().discard()");
      return var17;
   }

   private final Either<ErrorResult, ExecuteInformationManagerCommandReturn> guardIssueReturn(
      Either<ErrorResult, ExecuteInformationManagerCommandReturn> $this$guardIssueReturn
   ) {
      Either var10000 = $this$guardIssueReturn.guard(Bes3ComponentAdapterImpl::guardIssueReturn$lambda$1, Bes3ComponentAdapterImpl::guardIssueReturn$lambda$2);
      Intrinsics.checkNotNullExpressionValue(var10000, "this.guard({ it.returnVa\u2026ror(it.returnValue)\n    }");
      return var10000;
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

   @Nullable
   public final Object setConnected$eds_adapter_bes3(@NotNull EConnectedState param1, @NotNull Continuation<? super Unit> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1
      // 004: ifeq 029
      // 007: aload 2
      // 008: checkcast com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1
      // 00b: astore 10
      // 00d: aload 10
      // 00f: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.label I
      // 012: ldc_w -2147483648
      // 015: iand
      // 016: ifeq 029
      // 019: aload 10
      // 01b: dup
      // 01c: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.label I
      // 01f: ldc_w -2147483648
      // 022: isub
      // 023: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.label I
      // 026: goto 034
      // 029: new com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1
      // 02c: dup
      // 02d: aload 0
      // 02e: aload 2
      // 02f: invokespecial com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.<init> (Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl;Lkotlin/coroutines/Continuation;)V
      // 032: astore 10
      // 034: aload 10
      // 036: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.result Ljava/lang/Object;
      // 039: astore 9
      // 03b: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03e: astore 11
      // 040: aload 10
      // 042: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.label I
      // 045: tableswitch 506 0 4 35 153 259 352 443
      // 068: aload 9
      // 06a: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 06d: getstatic com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.LOGGER Lorg/slf4j/Logger;
      // 070: aload 0
      // 071: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 074: invokestatic kotlin/jvm/internal/Reflection.getOrCreateKotlinClass (Ljava/lang/Class;)Lkotlin/reflect/KClass;
      // 077: invokeinterface kotlin/reflect/KClass.getSimpleName ()Ljava/lang/String; 1
      // 07c: aload 1
      // 07d: invokedynamic makeConcatWithConstants (Ljava/lang/String;Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "new connected state for \u0001: \u0001" ]
      // 082: invokeinterface org/slf4j/Logger.info (Ljava/lang/String;)V 2
      // 087: aload 1
      // 088: getstatic com/bosch/ebike/diagnostic/common/common/data/EConnectedState.APPLICATION Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;
      // 08b: if_acmpne 092
      // 08e: bipush 1
      // 08f: goto 093
      // 092: bipush 0
      // 093: istore 3
      // 094: aload 0
      // 095: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl._connectedState Lkotlinx/coroutines/flow/MutableStateFlow;
      // 098: aload 1
      // 099: invokeinterface kotlinx/coroutines/flow/MutableStateFlow.setValue (Ljava/lang/Object;)V 2
      // 09e: aload 0
      // 09f: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.cacheMutex Lkotlinx/coroutines/sync/Mutex;
      // 0a2: astore 4
      // 0a4: aconst_null
      // 0a5: astore 5
      // 0a7: bipush 0
      // 0a8: istore 6
      // 0aa: nop
      // 0ab: aload 4
      // 0ad: aload 5
      // 0af: aload 10
      // 0b1: aload 10
      // 0b3: aload 0
      // 0b4: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$0 Ljava/lang/Object;
      // 0b7: aload 10
      // 0b9: aload 1
      // 0ba: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$1 Ljava/lang/Object;
      // 0bd: aload 10
      // 0bf: aload 4
      // 0c1: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$2 Ljava/lang/Object;
      // 0c4: aload 10
      // 0c6: iload 3
      // 0c7: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.I$0 I
      // 0ca: aload 10
      // 0cc: bipush 1
      // 0cd: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.label I
      // 0d0: invokeinterface kotlinx/coroutines/sync/Mutex.lock (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 0d5: dup
      // 0d6: aload 11
      // 0d8: if_acmpne 10d
      // 0db: aload 11
      // 0dd: areturn
      // 0de: bipush 0
      // 0df: istore 6
      // 0e1: aload 10
      // 0e3: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.I$0 I
      // 0e6: istore 3
      // 0e7: aconst_null
      // 0e8: astore 5
      // 0ea: aload 10
      // 0ec: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$2 Ljava/lang/Object;
      // 0ef: checkcast kotlinx/coroutines/sync/Mutex
      // 0f2: astore 4
      // 0f4: aload 10
      // 0f6: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$1 Ljava/lang/Object;
      // 0f9: checkcast com/bosch/ebike/diagnostic/common/common/data/EConnectedState
      // 0fc: astore 1
      // 0fd: aload 10
      // 0ff: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$0 Ljava/lang/Object;
      // 102: checkcast com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl
      // 105: astore 0
      // 106: aload 9
      // 108: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 10b: aload 9
      // 10d: pop
      // 10e: nop
      // 10f: bipush 0
      // 110: istore 8
      // 112: aload 0
      // 113: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.dataPointCacheManager Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager;
      // 116: iload 3
      // 117: ifeq 11e
      // 11a: bipush 1
      // 11b: goto 11f
      // 11e: bipush 0
      // 11f: aload 10
      // 121: aload 10
      // 123: aload 0
      // 124: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$0 Ljava/lang/Object;
      // 127: aload 10
      // 129: aload 1
      // 12a: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$1 Ljava/lang/Object;
      // 12d: aload 10
      // 12f: aload 4
      // 131: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$2 Ljava/lang/Object;
      // 134: aload 10
      // 136: bipush 2
      // 137: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.label I
      // 13a: invokeinterface com/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager.connectedEvent (ZLkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 13f: dup
      // 140: aload 11
      // 142: if_acmpne 175
      // 145: aload 11
      // 147: areturn
      // 148: bipush 0
      // 149: istore 6
      // 14b: bipush 0
      // 14c: istore 8
      // 14e: aconst_null
      // 14f: astore 5
      // 151: aload 10
      // 153: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$2 Ljava/lang/Object;
      // 156: checkcast kotlinx/coroutines/sync/Mutex
      // 159: astore 4
      // 15b: aload 10
      // 15d: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$1 Ljava/lang/Object;
      // 160: checkcast com/bosch/ebike/diagnostic/common/common/data/EConnectedState
      // 163: astore 1
      // 164: aload 10
      // 166: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$0 Ljava/lang/Object;
      // 169: checkcast com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl
      // 16c: astore 0
      // 16d: nop
      // 16e: aload 9
      // 170: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 173: aload 9
      // 175: pop
      // 176: aload 1
      // 177: getstatic com/bosch/ebike/diagnostic/common/common/data/EConnectedState.BOOTLOADER Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;
      // 17a: if_acmpne 1d3
      // 17d: aload 0
      // 17e: aload 10
      // 180: aload 10
      // 182: aload 0
      // 183: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$0 Ljava/lang/Object;
      // 186: aload 10
      // 188: aload 1
      // 189: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$1 Ljava/lang/Object;
      // 18c: aload 10
      // 18e: aload 4
      // 190: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$2 Ljava/lang/Object;
      // 193: aload 10
      // 195: bipush 3
      // 196: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.label I
      // 199: invokevirtual com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.readBootloaderState (Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 19c: dup
      // 19d: aload 11
      // 19f: if_acmpne 1d2
      // 1a2: aload 11
      // 1a4: areturn
      // 1a5: bipush 0
      // 1a6: istore 6
      // 1a8: bipush 0
      // 1a9: istore 8
      // 1ab: aconst_null
      // 1ac: astore 5
      // 1ae: aload 10
      // 1b0: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$2 Ljava/lang/Object;
      // 1b3: checkcast kotlinx/coroutines/sync/Mutex
      // 1b6: astore 4
      // 1b8: aload 10
      // 1ba: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$1 Ljava/lang/Object;
      // 1bd: checkcast com/bosch/ebike/diagnostic/common/common/data/EConnectedState
      // 1c0: astore 1
      // 1c1: aload 10
      // 1c3: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$0 Ljava/lang/Object;
      // 1c6: checkcast com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl
      // 1c9: astore 0
      // 1ca: nop
      // 1cb: aload 9
      // 1cd: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 1d0: aload 9
      // 1d2: pop
      // 1d3: aload 0
      // 1d4: aload 1
      // 1d5: aload 0
      // 1d6: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.currentUseCase Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;
      // 1d9: aload 10
      // 1db: aload 10
      // 1dd: aload 4
      // 1df: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$0 Ljava/lang/Object;
      // 1e2: aload 10
      // 1e4: aconst_null
      // 1e5: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$1 Ljava/lang/Object;
      // 1e8: aload 10
      // 1ea: aconst_null
      // 1eb: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$2 Ljava/lang/Object;
      // 1ee: aload 10
      // 1f0: bipush 4
      // 1f1: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.label I
      // 1f4: invokevirtual com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.onUseCaseChanged (Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 1f7: dup
      // 1f8: aload 11
      // 1fa: if_acmpne 21b
      // 1fd: aload 11
      // 1ff: areturn
      // 200: bipush 0
      // 201: istore 6
      // 203: bipush 0
      // 204: istore 8
      // 206: aconst_null
      // 207: astore 5
      // 209: aload 10
      // 20b: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$setConnected$1.L$0 Ljava/lang/Object;
      // 20e: checkcast kotlinx/coroutines/sync/Mutex
      // 211: astore 4
      // 213: nop
      // 214: aload 9
      // 216: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 219: aload 9
      // 21b: pop
      // 21c: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 21f: astore 7
      // 221: aload 4
      // 223: aload 5
      // 225: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 22a: goto 23b
      // 22d: astore 7
      // 22f: aload 4
      // 231: aload 5
      // 233: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 238: aload 7
      // 23a: athrow
      // 23b: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 23e: areturn
      // 23f: new java/lang/IllegalStateException
      // 242: dup
      // 243: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 246: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 249: athrow
      // try (108 -> 132): 250 null
      // try (155 -> 178): 250 null
      // try (201 -> 224): 250 null
      // try (239 -> 246): 250 null
      // try (250 -> 251): 250 null
   }

   @Nullable
   public final Object useCaseChanged$eds_adapter_bes3(@NotNull MainUseCase param1, @NotNull Continuation<? super Unit> param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:365)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:552)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: aload 2
      // 001: instanceof com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1
      // 004: ifeq 029
      // 007: aload 2
      // 008: checkcast com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1
      // 00b: astore 9
      // 00d: aload 9
      // 00f: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.label I
      // 012: ldc_w -2147483648
      // 015: iand
      // 016: ifeq 029
      // 019: aload 9
      // 01b: dup
      // 01c: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.label I
      // 01f: ldc_w -2147483648
      // 022: isub
      // 023: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.label I
      // 026: goto 034
      // 029: new com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1
      // 02c: dup
      // 02d: aload 0
      // 02e: aload 2
      // 02f: invokespecial com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.<init> (Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl;Lkotlin/coroutines/Continuation;)V
      // 032: astore 9
      // 034: aload 9
      // 036: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.result Ljava/lang/Object;
      // 039: astore 8
      // 03b: invokestatic kotlin/coroutines/intrinsics/IntrinsicsKt.getCOROUTINE_SUSPENDED ()Ljava/lang/Object;
      // 03e: astore 10
      // 040: aload 9
      // 042: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.label I
      // 045: tableswitch 369 0 3 31 117 212 309
      // 064: aload 8
      // 066: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 069: getstatic com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.LOGGER Lorg/slf4j/Logger;
      // 06c: aload 0
      // 06d: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 070: invokestatic kotlin/jvm/internal/Reflection.getOrCreateKotlinClass (Ljava/lang/Class;)Lkotlin/reflect/KClass;
      // 073: invokeinterface kotlin/reflect/KClass.getSimpleName ()Ljava/lang/String; 1
      // 078: aload 1
      // 079: invokedynamic makeConcatWithConstants (Ljava/lang/String;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;)Ljava/lang/String; bsm=java/lang/invoke/StringConcatFactory.makeConcatWithConstants (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/invoke/CallSite; args=[ "new use case for \u0001: \u0001" ]
      // 07e: invokeinterface org/slf4j/Logger.info (Ljava/lang/String;)V 2
      // 083: aload 0
      // 084: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.cacheMutex Lkotlinx/coroutines/sync/Mutex;
      // 087: astore 3
      // 088: aconst_null
      // 089: astore 4
      // 08b: bipush 0
      // 08c: istore 5
      // 08e: nop
      // 08f: aload 3
      // 090: aload 4
      // 092: aload 9
      // 094: aload 9
      // 096: aload 0
      // 097: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$0 Ljava/lang/Object;
      // 09a: aload 9
      // 09c: aload 1
      // 09d: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$1 Ljava/lang/Object;
      // 0a0: aload 9
      // 0a2: aload 3
      // 0a3: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$2 Ljava/lang/Object;
      // 0a6: aload 9
      // 0a8: bipush 1
      // 0a9: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.label I
      // 0ac: invokeinterface kotlinx/coroutines/sync/Mutex.lock (Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 0b1: dup
      // 0b2: aload 10
      // 0b4: if_acmpne 0e2
      // 0b7: aload 10
      // 0b9: areturn
      // 0ba: bipush 0
      // 0bb: istore 5
      // 0bd: aconst_null
      // 0be: astore 4
      // 0c0: aload 9
      // 0c2: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$2 Ljava/lang/Object;
      // 0c5: checkcast kotlinx/coroutines/sync/Mutex
      // 0c8: astore 3
      // 0c9: aload 9
      // 0cb: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$1 Ljava/lang/Object;
      // 0ce: checkcast com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase
      // 0d1: astore 1
      // 0d2: aload 9
      // 0d4: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$0 Ljava/lang/Object;
      // 0d7: checkcast com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl
      // 0da: astore 0
      // 0db: aload 8
      // 0dd: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 0e0: aload 8
      // 0e2: pop
      // 0e3: nop
      // 0e4: bipush 0
      // 0e5: istore 7
      // 0e7: aload 0
      // 0e8: aload 1
      // 0e9: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.currentUseCase Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;
      // 0ec: aload 0
      // 0ed: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.dataPointCacheManager Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager;
      // 0f0: aload 1
      // 0f1: aload 9
      // 0f3: aload 9
      // 0f5: aload 0
      // 0f6: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$0 Ljava/lang/Object;
      // 0f9: aload 9
      // 0fb: aload 1
      // 0fc: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$1 Ljava/lang/Object;
      // 0ff: aload 9
      // 101: aload 3
      // 102: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$2 Ljava/lang/Object;
      // 105: aload 9
      // 107: bipush 2
      // 108: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.label I
      // 10b: invokeinterface com/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager.mainUseCaseEvent (Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object; 3
      // 110: dup
      // 111: aload 10
      // 113: if_acmpne 145
      // 116: aload 10
      // 118: areturn
      // 119: bipush 0
      // 11a: istore 5
      // 11c: bipush 0
      // 11d: istore 7
      // 11f: aconst_null
      // 120: astore 4
      // 122: aload 9
      // 124: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$2 Ljava/lang/Object;
      // 127: checkcast kotlinx/coroutines/sync/Mutex
      // 12a: astore 3
      // 12b: aload 9
      // 12d: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$1 Ljava/lang/Object;
      // 130: checkcast com/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase
      // 133: astore 1
      // 134: aload 9
      // 136: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$0 Ljava/lang/Object;
      // 139: checkcast com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl
      // 13c: astore 0
      // 13d: nop
      // 13e: aload 8
      // 140: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 143: aload 8
      // 145: pop
      // 146: aload 0
      // 147: aload 0
      // 148: invokevirtual com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.getConnectedState ()Lkotlinx/coroutines/flow/StateFlow;
      // 14b: invokeinterface kotlinx/coroutines/flow/StateFlow.getValue ()Ljava/lang/Object; 1
      // 150: checkcast com/bosch/ebike/diagnostic/common/common/data/EConnectedState
      // 153: aload 1
      // 154: aload 9
      // 156: aload 9
      // 158: aload 3
      // 159: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$0 Ljava/lang/Object;
      // 15c: aload 9
      // 15e: aconst_null
      // 15f: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$1 Ljava/lang/Object;
      // 162: aload 9
      // 164: aconst_null
      // 165: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$2 Ljava/lang/Object;
      // 168: aload 9
      // 16a: bipush 3
      // 16b: putfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.label I
      // 16e: invokevirtual com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl.onUseCaseChanged (Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
      // 171: dup
      // 172: aload 10
      // 174: if_acmpne 194
      // 177: aload 10
      // 179: areturn
      // 17a: bipush 0
      // 17b: istore 5
      // 17d: bipush 0
      // 17e: istore 7
      // 180: aconst_null
      // 181: astore 4
      // 183: aload 9
      // 185: getfield com/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl$useCaseChanged$1.L$0 Ljava/lang/Object;
      // 188: checkcast kotlinx/coroutines/sync/Mutex
      // 18b: astore 3
      // 18c: nop
      // 18d: aload 8
      // 18f: invokestatic kotlin/ResultKt.throwOnFailure (Ljava/lang/Object;)V
      // 192: aload 8
      // 194: pop
      // 195: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 198: astore 6
      // 19a: aload 3
      // 19b: aload 4
      // 19d: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 1a2: goto 1b2
      // 1a5: astore 6
      // 1a7: aload 3
      // 1a8: aload 4
      // 1aa: invokeinterface kotlinx/coroutines/sync/Mutex.unlock (Ljava/lang/Object;)V 2
      // 1af: aload 6
      // 1b1: athrow
      // 1b2: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 1b5: areturn
      // 1b6: new java/lang/IllegalStateException
      // 1b9: dup
      // 1ba: ldc_w "call to 'resume' before 'invoke' with coroutine"
      // 1bd: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 1c0: athrow
      // try (91 -> 114): 188 null
      // try (137 -> 162): 188 null
      // try (177 -> 184): 188 null
      // try (188 -> 189): 188 null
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
      BikeStateImpl var5 = new BikeStateImpl<>(
         this.getConnectedState(), this.singleThreadedDispatcher, this.messageBusScheduler, dp, defaultValue, useCases, readTransformer
      );
      BikeStateImpl p0 = var5;
      int $i$a$$also$Bes3ComponentAdapterImpl$bikeState$1 = 0;
      this.dataPointCreated(p0);
      return var5;
   }

   public static BikeStateImpl bikeState$default(
      Bes3ComponentAdapterImpl var0, ReadableDataPoint var1, Object var2, Set var3, Function1 var4, int var5, Object var6
   ) {
      if (var6 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bikeState");
      }

      if ((var5 & 4) != 0) {
         var3 = SetsKt.emptySet();
      }

      return var0.bikeState(var1, var2, var3, var4);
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
      BikeStateImplWritable var6 = new BikeStateImplWritable<>(
         this.getConnectedState(), this.singleThreadedDispatcher, this.messageBusScheduler, dp, defaultValue, writeTransformer, useCases, readTransformer
      );
      BikeStateImpl p0 = var6;
      int $i$a$$also$Bes3ComponentAdapterImpl$bikeStateWritable$1 = 0;
      this.dataPointCreated(p0);
      return var6;
   }

   public static BikeStateImplWritable bikeStateWritable$default(
      Bes3ComponentAdapterImpl var0, ReadableWritableDataPoint var1, Object var2, Function1 var3, Set var4, Function1 var5, int var6, Object var7
   ) {
      if (var7 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bikeStateWritable");
      }

      if ((var6 & 8) != 0) {
         var4 = SetsKt.emptySet();
      }

      return var0.bikeStateWritable(var1, var2, var3, var4, var5);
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
      BikeStateImplSubscribable var5 = new BikeStateImplSubscribable<>(
         this.getConnectedState(), this.singleThreadedDispatcher, this.messageBusScheduler, dp, defaultValue, useCases, readTransformer
      );
      BikeStateImpl p0 = var5;
      int $i$a$$also$Bes3ComponentAdapterImpl$bikeStateSubscribable$1 = 0;
      this.dataPointCreated(p0);
      return var5;
   }

   public static BikeStateImplSubscribable bikeStateSubscribable$default(
      Bes3ComponentAdapterImpl var0, ReadableSubscribableDataPoint var1, Object var2, Set var3, Function1 var4, int var5, Object var6
   ) {
      if (var6 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bikeStateSubscribable");
      }

      if ((var5 & 4) != 0) {
         var3 = SetsKt.emptySet();
      }

      return var0.bikeStateSubscribable(var1, var2, var3, var4);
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
      BikeStateImplWritableSubscribable var6 = new BikeStateImplWritableSubscribable<>(
         this.getConnectedState(), this.singleThreadedDispatcher, this.messageBusScheduler, dp, defaultValue, writeTransformer, useCases, readTransformer
      );
      BikeStateImpl p0 = var6;
      int $i$a$$also$Bes3ComponentAdapterImpl$bikeStateWritableSubscribable$1 = 0;
      this.dataPointCreated(p0);
      return var6;
   }

   public static BikeStateImplWritableSubscribable bikeStateWritableSubscribable$default(
      Bes3ComponentAdapterImpl var0, ReadableWritableSubscribableDataPoint var1, Object var2, Function1 var3, Set var4, Function1 var5, int var6, Object var7
   ) {
      if (var7 != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bikeStateWritableSubscribable");
      }

      if ((var6 & 8) != 0) {
         var4 = SetsKt.emptySet();
      }

      return var0.bikeStateWritableSubscribable(var1, var2, var3, var4, var5);
   }

   @Nullable
   protected final <K, T> Object callMessageBusRpc(
      @NotNull CallableDataPoint<K, T> dp, K arg, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, T>> $completion
   ) {
      Continuation var5 = $completion;
      SafeContinuation var6 = new SafeContinuation(IntrinsicsKt.intercepted(var5));
      Continuation cont = var6;
      int $i$a$$suspendCoroutine$Bes3ComponentAdapterImpl$callMessageBusRpc$2 = 0;
      this.messageBusScheduler
         .receiveRequest(
            (RequestSuspend<?>)(
               new RpcRequest<>(
                  inForeground,
                  dp,
                  arg,
                  (Function2<? super Either<ErrorResult, T>, ? super Continuation<? super Unit>, ? extends Object>)(
                     new Bes3ComponentAdapterImpl.callMessageBusRpc$2$1<>(cont, null)
                  )
               )
            )
         );
      Object var10000 = var6.getOrThrow();
      if (var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended($completion);
      }

      return var10000;
   }

   protected final void subscribe(@NotNull BikeStateSubscriber $this$subscribe) {
      Intrinsics.checkNotNullParameter($this$subscribe, "<this>");
      $this$subscribe.subscribe(this.getScope());
   }

   private static final boolean guardIssueReturn$lambda$1(ExecuteInformationManagerCommandReturn it) {
      return it.getReturnValue() == DiagnosticReturnValueEnum.SUCCESS;
   }

   private static final ErrorResult guardIssueReturn$lambda$2(ExecuteInformationManagerCommandReturn it) {
      DiagnosticReturnValueEnum var10002 = it.getReturnValue();
      Intrinsics.checkNotNullExpressionValue(var10002, "it.returnValue");
      return new Bes3ComponentAdapterImpl.InformationManagerError(var10002);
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
   static final class $1 extends Lambda implements Function0<List<? extends BikeStateImpl<?, ?>>> {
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
         Bes3ComponentAdapterImpl.InformationManagerError var0, DiagnosticReturnValueEnum var1, int var2, Object var3
      ) {
         if ((var2 & 1) != 0) {
            var1 = var0.e;
         }

         return var0.copy(var1);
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
            return !(other instanceof Bes3ComponentAdapterImpl.InformationManagerError var2) ? false : this.e == var2.e;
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
   static final class bootloaderVersion$1 extends Lambda implements Function1<SoftwareVersion, Semver> {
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

      callMessageBusRpc$2$1(
         Continuation<? super Either<ErrorResult, T>> $cont, Continuation<? super Bes3ComponentAdapterImpl.callMessageBusRpc$2$1> $completion
      ) {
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
         Bes3ComponentAdapterImpl.callMessageBusRpc$2$1 var3 = new Bes3ComponentAdapterImpl.callMessageBusRpc$2$1<>(this.$cont, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull Either<ErrorResult, T> p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes3ComponentAdapterImpl.callMessageBusRpc$2$1)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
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

      deleteAllIssues$1(Bes3ComponentAdapterImpl this$0, Continuation<? super Bes3ComponentAdapterImpl.deleteAllIssues$1> $completion) {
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
   static final class hardwareSoftwareVersion$1 extends Lambda implements Function1<ShortVersion, Semver> {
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
   static final class hardwareVersion$1 extends Lambda implements Function1<ShortVersion, Semver> {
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
   static final class manufacturingDate$1 extends Lambda implements Function1<DateDDMMYYYY, String> {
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
   static final class partNumber$1 extends Lambda implements Function1<PartNumber, String> {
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
   static final class productCode$1 extends Lambda implements Function1<ProductCode, String> {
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
   static final class productName$1 extends Lambda implements Function1<ProductName, String> {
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
   static final class serialNumber$1 extends Lambda implements Function1<SerialNumber, String> {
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

      setConnected$1(Bes3ComponentAdapterImpl this$0, Continuation<? super Bes3ComponentAdapterImpl.setConnected$1> $completion) {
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
   static final class softwareVersion$1 extends Lambda implements Function1<SoftwareVersion, Semver> {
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

      useCaseChanged$1(Bes3ComponentAdapterImpl this$0, Continuation<? super Bes3ComponentAdapterImpl.useCaseChanged$1> $completion) {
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
}
