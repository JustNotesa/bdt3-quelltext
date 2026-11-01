package com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.CompleteConfiguration;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.BikeProductionData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.InstallationMethod;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.either.KEitherUtilsKt;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.file.Resource.Direct;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgressWithTimeout;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.data.softwareupdate.UpdatePlan;
import com.bosch.ebike.diagnostic.domain.common.resource.api.EResourcePullStatus;
import com.bosch.ebike.diagnostic.domain.common.resource.api.LbtpAdapter;
import com.bosch.ebike.diagnostic.domain.common.resource.api.ResourceRegistryService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.service.bes3.Bes3BaseBikeInformationService;
import com.bosch.ebike.diagnostic.service.bes3.IbdUpdateComponentIdBes3;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BasAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BduAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BrcAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadRequestReturn;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadStatus;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.InstallSoftwareUpdateReturn;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Precondition;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.SoftwareUpdateFinalAction;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateComponentProgress;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3OverallUpdateState;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.UpdatePlanFactoryBes3;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.Bes3BikeUpdate;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashErrors;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashFlags;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashService;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.BikeFlashUploadArgs;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.FlashInProgressBikeUpdateTransferDetails;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.IbdBikeUpdateTransferDetails;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.OemBikeUpdateTransferDetails;
import com.bosch.ebike.diagnostic.service.bes3.bikeflash.api.TransferDetails;
import com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerService;
import com.bosch.ebike.diagnostic.service.bes3.manifest.api.ManifestUtils;
import com.bosch.ebike.diagnostic.service.bes3.production.api.ProductionContainerService;
import com.google.common.primitives.Bytes;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.log4j.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00ce\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u00bd\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u00bd\u0001Bq\b\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\u0002\u0010\u001eJ\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000205H\u0016J\u0010\u00107\u001a\u0002052\u0006\u00108\u001a\u000209H\u0002J\b\u0010:\u001a\u000205H\u0016J\u0014\u0010;\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u0002050<H\u0016J\u001e\u0010>\u001a\u00020?2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010A\u001a\u00020BH\u0002J\u001e\u0010C\u001a\u00020?2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010D\u001a\u00020BH\u0002J6\u0010E\u001a\u001a\u0012\u0004\u0012\u00020=\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020G0F0<2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020$0#2\u0006\u0010I\u001a\u00020BH\u0002J\u001c\u0010J\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u0002050<2\u0006\u0010K\u001a\u00020=H\u0016J\b\u0010L\u001a\u00020MH\u0002J\"\u0010N\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020G0<2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020G0#H\u0002J\u001c\u0010P\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020!0<2\u0006\u0010Q\u001a\u00020RH\u0002J,\u0010S\u001a\u00020M2\u0006\u0010T\u001a\u00020U2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J$\u0010W\u001a\u00020M2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\b\u0010X\u001a\u000205H\u0016J\u0010\u0010Y\u001a\u00020/2\u0006\u0010Q\u001a\u00020RH\u0002J\b\u0010Z\u001a\u000205H\u0002J\u0010\u0010[\u001a\u0002052\u0006\u0010\\\u001a\u00020]H\u0002J\b\u0010^\u001a\u000205H\u0014J\b\u0010_\u001a\u000205H\u0016J\b\u0010`\u001a\u000205H\u0016J\u000e\u0010a\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J\u000e\u0010b\u001a\b\u0012\u0004\u0012\u00020$0#H\u0002J#\u0010c\u001a\u0014\u0012\u0004\u0012\u00020=\u0012\n\u0012\b\u0012\u0004\u0012\u00020d0#0<H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010eJ\u000f\u0010f\u001a\u0004\u0018\u000109H\u0002\u00a2\u0006\u0002\u0010gJ,\u0010h\u001a\u000e\u0012\u0004\u0012\u00020j\u0012\u0004\u0012\u00020?0i2\u0006\u0010k\u001a\u00020?2\u0006\u0010l\u001a\u00020j2\u0006\u0010m\u001a\u00020jH\u0002J\u0010\u0010n\u001a\u0002052\u0006\u0010o\u001a\u00020pH\u0002J\b\u0010q\u001a\u000205H\u0016J$\u0010r\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020!0<2\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020GH\u0002J\b\u0010v\u001a\u00020pH\u0016J\b\u0010w\u001a\u00020pH\u0016J!\u0010x\u001a\u0002052\u0006\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020|H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010}J\b\u0010~\u001a\u000205H\u0016J\u0012\u0010\u007f\u001a\u00020]2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0002J\t\u0010\u0082\u0001\u001a\u000205H\u0016J\t\u0010\u0083\u0001\u001a\u000205H\u0016J\u001e\u0010\u0084\u0001\u001a\u0002052\u0006\u0010k\u001a\u00020?H\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001JA\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u0002050<2\u0007\u0010\u0087\u0001\u001a\u00020j2\u0006\u0010k\u001a\u00020?2\u0006\u0010l\u001a\u00020j2\u0007\u0010\u0088\u0001\u001a\u00020jH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J\t\u0010\u008a\u0001\u001a\u000205H\u0016J\t\u0010\u008b\u0001\u001a\u000205H\u0016J\t\u0010\u008c\u0001\u001a\u000205H\u0016J)\u0010\u008d\u0001\u001a\u000f\u0012\u0004\u0012\u00020=\u0012\u0005\u0012\u00030\u0081\u00010<2\u0007\u0010\u008e\u0001\u001a\u00020pH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u008f\u0001J\t\u0010\u0090\u0001\u001a\u000205H\u0016J\u0019\u0010\u0091\u0001\u001a\u0002052\b\u0010y\u001a\u0004\u0018\u000109H\u0002\u00a2\u0006\u0003\u0010\u0092\u0001JJ\u0010\u0093\u0001\u001a\u0002052\b\u0010\u0094\u0001\u001a\u00030\u0095\u00012#\u0010\u0096\u0001\u001a\u001e\u0012\u0019\u0012\u0017\u0012\u0005\u0012\u00030\u0098\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u009a\u00010\u0099\u00010i0\u0097\u00012\u0007\u0010\u009b\u0001\u001a\u0002092\u0007\u0010\u009c\u0001\u001a\u000209H\u0002J\u0018\u0010\u009d\u0001\u001a\u00020p2\r\u0010\u009e\u0001\u001a\b\u0012\u0004\u0012\u00020d0#H\u0002J\u0013\u0010\u009f\u0001\u001a\u0002052\b\u0010\u00a0\u0001\u001a\u00030\u0098\u0001H\u0016J-\u0010\u00a1\u0001\u001a\u0002052\u0007\u0010\u00a2\u0001\u001a\u00020z2\u0007\u0010\u009b\u0001\u001a\u0002092\u0007\u0010\u009c\u0001\u001a\u0002092\u0007\u0010\u00a3\u0001\u001a\u00020]H\u0002J\t\u0010\u00a4\u0001\u001a\u000205H\u0002J9\u0010\u00a5\u0001\u001a\u000205\"\u0005\b\u0000\u0010\u00a6\u00012\u0014\u0010\u00a7\u0001\u001a\u000f\u0012\u0004\u0012\u00020=\u0012\u0005\u0012\u0003H\u00a6\u00010<2\b\u0010\u00a8\u0001\u001a\u00030\u0098\u00012\u0007\u0010\u00a9\u0001\u001a\u00020]H\u0002J\t\u0010\u00aa\u0001\u001a\u000205H\u0016J\u001f\u0010\u00ab\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020!0<2\b\u0010\u00ac\u0001\u001a\u00030\u00ad\u0001H\u0016J*\u0010\u00ab\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020!0<2\b\u0010\u00ac\u0001\u001a\u00030\u00ad\u00012\t\u0010\u00ae\u0001\u001a\u0004\u0018\u00010RH\u0016J\u001e\u0010\u00af\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020!0<2\u0007\u0010\u00b0\u0001\u001a\u00020tH\u0016J\u001c\u0010\u00b1\u0001\u001a\u00020z2\u0007\u0010\u00b2\u0001\u001a\u00020GH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00b3\u0001J\u001f\u0010\u00b4\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020!0<2\b\u0010\u00b5\u0001\u001a\u00030\u00b6\u0001H\u0016J*\u0010\u00b7\u0001\u001a\u0002052\u0006\u0010u\u001a\u00020G2\r\u0010\u00b8\u0001\u001a\b\u0012\u0004\u0012\u00020G0#H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00b9\u0001J\t\u0010\u00ba\u0001\u001a\u000205H\u0016J'\u0010\u00bb\u0001\u001a\u000e\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u0002050<2\u0006\u0010u\u001a\u00020GH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00b3\u0001J\t\u0010\u00bc\u0001\u001a\u000205H\u0016R\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0 X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010!0&8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b'\u0010(R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020*@RX\u0096\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u00100\u001a\u000201\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u00be\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashStateMachineListener;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashService;",
         "stateMachineProvider",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashStateMachine$Provider;",
         "executor",
         "Ljava/util/concurrent/ExecutorService;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "updatePlanFactory",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/UpdatePlanFactoryBes3;",
         "lbtpAdapter",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/LbtpAdapter;",
         "brc",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;",
         "bdu",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;",
         "bas",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;",
         "bike",
         "Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BaseBikeInformationService;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "resourceRegistryService",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;",
         "productionContainerService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerService;",
         "configurationContainerService",
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerService;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashStateMachine$Provider;Ljava/util/concurrent/ExecutorService;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/UpdatePlanFactoryBes3;Lcom/bosch/ebike/diagnostic/domain/common/resource/api/LbtpAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BduAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BasAdapter;Lcom/bosch/ebike/diagnostic/service/bes3/Bes3BaseBikeInformationService;Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Lcom/bosch/ebike/diagnostic/domain/common/resource/api/ResourceRegistryService;Lcom/bosch/ebike/diagnostic/service/bes3/production/api/ProductionContainerService;Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerService;)V",
         "_currentUpdate",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/Bes3BikeUpdate;",
         "connectedComponentsAtStart",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
         "currentProgress",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getCurrentProgress",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "<set-?>",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashParticipantData;",
         "participantData",
         "getParticipantData",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashParticipantData;",
         "selectedInstallationMethod",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/InstallationMethod;",
         "stateMachine",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashStateMachine;",
         "getStateMachine",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashStateMachine;",
         "applyFirmwaresAction",
         "",
         "backupBduConfigAction",
         "bumpProgress",
         "partialProgress",
         "",
         "checkPreconditionsAction",
         "clearProgress",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "createBasBackup",
         "",
         "componentsToConfigure",
         "configurationConfiguration",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/CompleteConfiguration;",
         "createBduBackup",
         "completeConfiguration",
         "createConfigurationContainers",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "components",
         "config",
         "createErrorProgress",
         "e",
         "createIdentityUpdatePlan",
         "Lcom/bosch/ebike/diagnostic/data/softwareupdate/UpdatePlan;",
         "createManifest",
         "firmwares",
         "createProgress",
         "details",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/TransferDetails;",
         "createUpdatePlan",
         "bikeProductionData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
         "connectedComponentsAtStartInApplication",
         "defaultUpdatePlan",
         "delayedShutdownAfterSuccessfulUpdateAction",
         "determineInstallationMethod",
         "dispatchErrorEvent",
         "dispatchEvent",
         "event",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashStateMachineEvent;",
         "doInit",
         "doShutdown",
         "failProgressOnBikeErrorAction",
         "getConnectedComponentsAtStart",
         "getConnectedComponentsAtStartInApplication",
         "getMissingSoftwareInstallationPreconditions",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Precondition;",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "getProgress",
         "()Ljava/lang/Double;",
         "getSlice",
         "Lkotlin/Pair;",
         "",
         "ccf",
         "offset",
         "slot",
         "handleBikeConnectedState",
         "brcConnectedInApplication",
         "",
         "handleRunningBikeUpdateAction",
         "initializeStateMachineForConfiguringAndFlashing",
         "it",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$Configuration;",
         "manifest",
         "isBikeDisconnected",
         "isUpdateRunningOnBike",
         "onDownloadConfigurationContainerComplete",
         "progress",
         "Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;",
         "success",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadRequestReturn;",
         "(Lcom/bosch/ebike/diagnostic/common/common/util/SubscribableProgress;Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadRequestReturn;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "onErrorAction",
         "onUpdateFirmwareCommandComplete",
         "successState",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/InstallSoftwareUpdateReturn;",
         "onUpdateStatusChangedAction",
         "optionallyDeleteIssuesAction",
         "partitionAndBackupCcf",
         "partitionAndBackupCcf$eds_domain_bes3",
         "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "maxSlots",
         "slotCounter",
         "(I[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "refreshSoftwareInstallationComponentInformationAction",
         "resetDownloadsAction",
         "resetStateAction",
         "sendUpdateFirmwareCommand",
         "forceUpdate",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "setCompletedAction",
         "setProgress",
         "(Ljava/lang/Double;)V",
         "setupLbtpStatusSubscriptions",
         "job",
         "Lkotlinx/coroutines/Job;",
         "fileStatuses",
         "",
         "",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/EResourcePullStatus;",
         "lowProgress",
         "highProgress",
         "softwareInstallationPreconditionsMet",
         "preconditions",
         "statemachineTimeoutNoBrcReconnectAction",
         "expectedAction",
         "subscribeToProgress",
         "p",
         "onDone",
         "subscribeToUploadStates",
         "switchState",
         "T",
         "result",
         "errorMessage",
         "target",
         "triggerCreateCcfsAction",
         "uploadAndApplyResources",
         "directArgs",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$Direct;",
         "customDetails",
         "uploadConfiguration",
         "configArgs",
         "uploadConfigurationContainer",
         "configurationContainerResource",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/Resource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "uploadConfigurationContainers",
         "configContainers",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/api/BikeFlashUploadArgs$ConfigurationContainers;",
         "uploadFirmwares",
         "resourcesInManifestForProgressReporting",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/Resource;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "uploadFirmwaresAction",
         "uploadManifest",
         "uploadNextConfigurationContainerAction",
         "Companion",
         "eds-domain-bes3"
   }
)
public final class BikeFlashServiceImpl extends AbstractService implements BikeFlashStateMachineListener, BikeFlashService {
   @NotNull
   public static final BikeFlashServiceImpl.Companion Companion = new BikeFlashServiceImpl.Companion(null);
   @NotNull
   private final ExecutorService executor;
   @NotNull
   private final Settings settings;
   @NotNull
   private final UpdatePlanFactoryBes3 updatePlanFactory;
   @NotNull
   private final LbtpAdapter lbtpAdapter;
   @NotNull
   private final Bes3BrcAdapter brc;
   @NotNull
   private final Bes3BduAdapter bdu;
   @NotNull
   private final Bes3BasAdapter bas;
   @NotNull
   private final Bes3BaseBikeInformationService bike;
   @NotNull
   private final SystemStateService systemStateService;
   @NotNull
   private final ResourceRegistryService resourceRegistryService;
   @NotNull
   private final ProductionContainerService productionContainerService;
   @NotNull
   private final ConfigurationContainerService configurationContainerService;
   @NotNull
   private Set<? extends Bes3Component> connectedComponentsAtStart;
   @NotNull
   private final BikeFlashStateMachine stateMachine;
   @NotNull
   private BikeFlashParticipantData participantData;
   @NotNull
   private final MutableStateFlow<Bes3BikeUpdate> _currentUpdate;
   @NotNull
   private InstallationMethod selectedInstallationMethod;
   private static final Logger LOGGER = LoggerFactory.getLogger(BikeFlashServiceImpl.class);

   @Inject
   private BikeFlashServiceImpl(
      BikeFlashStateMachine.Provider stateMachineProvider,
      @Named("singleThreadedExecutor") ExecutorService executor,
      Settings settings,
      UpdatePlanFactoryBes3 updatePlanFactory,
      LbtpAdapter lbtpAdapter,
      Bes3BrcAdapter brc,
      Bes3BduAdapter bdu,
      Bes3BasAdapter bas,
      Bes3BaseBikeInformationService bike,
      SystemStateService systemStateService,
      ResourceRegistryService resourceRegistryService,
      ProductionContainerService productionContainerService,
      ConfigurationContainerService configurationContainerService
   ) {
      super(CollectionsKt.listOf(new IService[]{lbtpAdapter, brc, bdu, bas, bike, resourceRegistryService, productionContainerService, configurationContainerService}));
      this.executor = executor;
      this.settings = settings;
      this.updatePlanFactory = updatePlanFactory;
      this.lbtpAdapter = lbtpAdapter;
      this.brc = brc;
      this.bdu = bdu;
      this.bas = bas;
      this.bike = bike;
      this.systemStateService = systemStateService;
      this.resourceRegistryService = resourceRegistryService;
      this.productionContainerService = productionContainerService;
      this.configurationContainerService = configurationContainerService;
      this.connectedComponentsAtStart = SetsKt.emptySet();
      this.participantData = new BikeFlashParticipantData();
      this._currentUpdate = AbstractService.Companion.state();
      this.selectedInstallationMethod = InstallationMethod.NORMAL;
      BikeFlashStateMachine var10001 = stateMachineProvider.get(this);
      Intrinsics.checkNotNullExpressionValue(var10001, "stateMachineProvider[this]");
      this.stateMachine = var10001;
   }

   @NotNull
   public final BikeFlashStateMachine getStateMachine() {
      return this.stateMachine;
   }

   @NotNull
   @Override
   public BikeFlashParticipantData getParticipantData() {
      return this.participantData;
   }

   @NotNull
   @Override
   public StateFlow<Bes3BikeUpdate> getCurrentProgress() {
      return FlowKt.asStateFlow(this._currentUpdate);
   }

   @Override
   protected void doInit() {
      try {
         this.stateMachine.init();
      } catch (Exception e) {
         // Kotlin kennt keine gepruefften Ausnahmen: die Exception aus init() fliegt im
         // Original-Bytecode unveraendert weiter (doInit hat keine Exception-Tabelle).
         throw BikeFlashServiceImpl.<RuntimeException>sneakyThrow(e);
      }

      FlowKt.launchIn(FlowKt.onEach(this.brc.getConnectedState(), new BikeFlashServiceImpl.doInit$1(this, null)), this.getScope());
      FlowKt.launchIn(FlowKt.onEach(this.brc.getSoftwareUpdateStatus(), new BikeFlashServiceImpl.doInit$2(this, null)), this.getScope());
      this.subscribeToUploadStates();
      FlowKt.launchIn(
         FlowKt.onEach(this.brc.getRefreshSoftwareInstallationComponentInformationFinished(), new BikeFlashServiceImpl.doInit$3(this, null)), this.getScope()
      );
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3BikeUpdate> uploadConfiguration(@NotNull BikeFlashUploadArgs.Configuration configArgs) {
      Intrinsics.checkNotNullParameter(configArgs, "configArgs");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either var5;
      try {
         int $i$a$$safe$BikeFlashServiceImpl$uploadConfiguration$1 = 0;
         Either var11 = this.createManifest(configArgs.getFilesInManifest())
            .observeLeft(BikeFlashServiceImpl::uploadConfiguration$lambda$2$lambda$0)
            .andThen(lp$0 -> BikeFlashServiceImpl.uploadConfiguration$lambda$2$lambda$1(this, configArgs, lp$0));
         Intrinsics.checkNotNullExpressionValue(var11, "createManifest(configArg\u2026g(configArgs, manifest) }");
         return var11;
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
            Either var10 = Either.left(new Interrupted(msg$iv));
            Intrinsics.checkNotNullExpressionValue(var10, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var5 = var10;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var5 = var10000;
         }
      }

      return var5;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3BikeUpdate> uploadAndApplyResources(@NotNull BikeFlashUploadArgs.Direct directArgs) {
      Intrinsics.checkNotNullParameter(directArgs, "directArgs");
      return this.uploadAndApplyResources(directArgs, null);
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3BikeUpdate> uploadAndApplyResources(@NotNull BikeFlashUploadArgs.Direct directArgs, @Nullable TransferDetails customDetails) {
      Intrinsics.checkNotNullParameter(directArgs, "directArgs");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either var7;
      try {
         int $i$a$$safe$BikeFlashServiceImpl$uploadAndApplyResources$1 = 0;
         this.connectedComponentsAtStart = directArgs.getExpectedComponents();
         TransferDetails var13 = customDetails;
         if (customDetails == null) {
            var13 = new IbdBikeUpdateTransferDetails(this.defaultUpdatePlan(this.connectedComponentsAtStart, this.getConnectedComponentsAtStartInApplication()));
         }

         TransferDetails details = var13;
         Either var14 = this.createManifest(directArgs.getFilesInManifest())
            .observeLeft(BikeFlashServiceImpl::uploadAndApplyResources$lambda$6$lambda$3)
            .andThen(lp$0 -> BikeFlashServiceImpl.uploadAndApplyResources$lambda$6$lambda$5(this, details, directArgs, lp$0));
         Intrinsics.checkNotNullExpressionValue(var14, "createManifest(directArg\u2026      }\n        }\n      }");
         return var14;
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
            Either var12 = Either.left(new Interrupted(msg$iv));
            Intrinsics.checkNotNullExpressionValue(var12, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var7 = var12;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var7 = var10000;
         }
      }

      return var7;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3BikeUpdate> uploadConfigurationContainers(@NotNull BikeFlashUploadArgs.ConfigurationContainers configContainers) {
      Intrinsics.checkNotNullParameter(configContainers, "configContainers");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either var6;
      try {
         int $i$a$$safe$BikeFlashServiceImpl$uploadConfigurationContainers$1 = 0;
         this.connectedComponentsAtStart = configContainers.getExpectedComponents();
         IbdBikeUpdateTransferDetails details = new IbdBikeUpdateTransferDetails(
            this.defaultUpdatePlan(this.connectedComponentsAtStart, this.getConnectedComponentsAtStartInApplication())
         );
         Either var12 = this.createManifest(SetsKt.emptySet()).andThen(lp$0 -> BikeFlashServiceImpl.uploadConfigurationContainers$lambda$10$lambda$9(configContainers, this, details, lp$0));
         Intrinsics.checkNotNullExpressionValue(var12, "createManifest(setOf()).\u2026)\n        }\n      }\n    }");
         return var12;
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
            Either var11 = Either.left(new Interrupted(msg$iv));
            Intrinsics.checkNotNullExpressionValue(var11, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var6 = var11;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var6 = var10000;
         }
      }

      return var6;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> createErrorProgress(@NotNull ErrorResult e) {
      Intrinsics.checkNotNullParameter(e, "e");
      AbstractService this_$iv = this;
      int $i$f$safe = 0;

      Either var5;
      try {
         int $i$a$$safe$BikeFlashServiceImpl$createErrorProgress$1 = 0;
         Either var11 = this.createProgress(new IbdBikeUpdateTransferDetails(this.createIdentityUpdatePlan()))
            .mapRight(lp$0 -> BikeFlashServiceImpl.createErrorProgress$lambda$12$lambda$11(this, e, lp$0));
         Intrinsics.checkNotNullExpressionValue(var11, "createProgress(IbdBikeUp\u2026ER_SYNTHETIC_ERROR)\n    }");
         var5 = var11;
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
            Either var10 = Either.left(new Interrupted(msg$iv));
            Intrinsics.checkNotNullExpressionValue(var10, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var5 = var10;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv.getClass().getSimpleName(), e$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var5 = var10000;
         }
      }

      return var5;
   }

   @NotNull
   @Override
   public Either<ErrorResult, Unit> clearProgress() {
      AbstractService this_$iv = this;
      int $i$f$safeWrap = 0;
      int $i$f$safe = 0;

      Either var7;
      try {
         int $i$a$$safe$AbstractService$safeWrap$1$iv = 0;
         int $i$a$$safeWrap$BikeFlashServiceImpl$clearProgress$1 = 0;
         this.dispatchEvent(BikeFlashStateMachineEvent.CLEAR_PROGRESS_ISSUED);
         Either var12 = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var12, "right(actual())");
         var7 = var12;
      } catch (Throwable e$iv$iv) {
         // Der Original-Bytecode hat hier je einen Exception-Tabellen-Eintrag fuer
         // InterruptedException und fuer Throwable; im Rumpf wird aber nichts
         // InterruptedException werfen (Kotlin kennt keine gepruefften Ausnahmen).
         // Daher wird der InterruptedException-Zweig ueber eine instanceof-Pruefung
         // gebildet - gleiche Reihenfolge, gleiche Log-Texte, gleiches Ergebnis.
         if (e$iv$iv instanceof InterruptedException) {
            Thread.currentThread().interrupt();
            String msg$iv$iv = "call was interrupted";
            AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
            Either var11 = Either.left(new Interrupted(msg$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var11, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
            var7 = var11;
         } else {
            AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
            Either var10000 = Either.left(new ExceptionThrown(e$iv$iv));
            Intrinsics.checkNotNullExpressionValue(var10000, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
            var7 = var10000;
         }
      }

      return var7;
   }

   @Override
   public void doShutdown() {
      this.stateMachine.stop();
      this.executor.shutdownNow();

      try {
         boolean terminationResult = this.executor.awaitTermination(5000L, TimeUnit.MILLISECONDS);
         if (!terminationResult) {
            LOGGER.info("Executor did not shutdown within 5000 millis");
         }
      } catch (InterruptedException e) {
         LOGGER.error("Error shutting down executor", e);
         Thread.currentThread().interrupt();
      }
   }

   private final Either<ErrorResult, Bes3BikeUpdate> initializeStateMachineForConfiguringAndFlashing(BikeFlashUploadArgs.Configuration it, Resource manifest) {
      this.connectedComponentsAtStart = this.getConnectedComponentsAtStart();
      OemBikeUpdateTransferDetails details = new OemBikeUpdateTransferDetails(
         it.getConfiguration().getBikeProductionData(),
         this.createUpdatePlan(it.getConfiguration().getBikeProductionData(), it.getExpectedComponents(), this.getConnectedComponentsAtStartInApplication())
      );
      Either var4 = this.createProgress(details);
      Either $this$initializeStateMachineForConfiguringAndFlashing_u24lambda_u2d14 = var4;
      int $i$a$$apply$BikeFlashServiceImpl$initializeStateMachineForConfiguringAndFlashing$1 = 0;
      if ($this$initializeStateMachineForConfiguringAndFlashing_u24lambda_u2d14.isRight()) {
         byte[] bduCcf = this.createBduBackup(it.getComponentsToConfigure(), it.getConfiguration());
         byte[] basCcf = this.createBasBackup(it.getComponentsToConfigure(), it.getConfiguration());
         byte[][] var9 = new byte[][]{bduCcf, basCcf};
         byte[] backup = Bytes.concat(var9);
         this.getParticipantData().setBikeFlashData(new BikeFlashData(manifest, it.getFilesInManifest(), backup, it.getFlags(), it));
         this.dispatchEvent(BikeFlashStateMachineEvent.START_FLASH_PROCESS);
      }

      return var4;
   }

   private final UpdatePlan createUpdatePlan(
      BikeProductionData bikeProductionData,
      Set<? extends Bes3Component> connectedComponentsAtStart,
      Set<? extends Bes3Component> connectedComponentsAtStartInApplication
   ) {
      ProductionContainerService var10000 = this.productionContainerService;
      ConfigurationData var10001 = bikeProductionData.getConfigurationData();
      Intrinsics.checkNotNullExpressionValue(var10001, "bikeProductionData.configurationData");
      Object var4 = var10000.getProductionContainerData(var10001)
         .mapRight(BikeFlashServiceImpl::createUpdatePlan$lambda$15)
         .mapRight(lp$0 -> BikeFlashServiceImpl.createUpdatePlan$lambda$16(this, connectedComponentsAtStart, connectedComponentsAtStartInApplication, bikeProductionData, lp$0))
         .orElseGet(lp$0 -> BikeFlashServiceImpl.createUpdatePlan$lambda$17(this, connectedComponentsAtStart, connectedComponentsAtStartInApplication, lp$0));
      Intrinsics.checkNotNullExpressionValue(var4, "productionContainerServi\u2026    defaultPlan()\n      }");
      return (UpdatePlan)var4;
   }

   private final UpdatePlan defaultUpdatePlan(
      Set<? extends Bes3Component> connectedComponentsAtStart, Set<? extends Bes3Component> connectedComponentsAtStartInApplication
   ) {
      return this.updatePlanFactory
         .constructIbdBes3(
            CollectionsKt.toSet(connectedComponentsAtStart),
            CollectionsKt.toSet(connectedComponentsAtStartInApplication),
            BikeFlashServiceImpl.Companion.access$getCoreComponentsToConfigure(Companion),
            SetsKt.emptySet()
         );
   }

   private final UpdatePlan createIdentityUpdatePlan() {
      return this.updatePlanFactory
         .constructIbdBes3(
            CollectionsKt.toSet(this.getConnectedComponentsAtStart()),
            CollectionsKt.toSet(this.getConnectedComponentsAtStartInApplication()),
            SetsKt.emptySet(),
            SetsKt.emptySet()
         );
   }

   private final Set<Bes3Component> getConnectedComponentsAtStart() {
      Object var10000 = this.bike
         .getMessageBusComponentsConnected()
         .mapRight(BikeFlashServiceImpl::getConnectedComponentsAtStart$lambda$18)
         .observeLeft(EitherUtils.log(LOGGER, "Error getting connected components/1"))
         .orElse(SetsKt.emptySet());
      Intrinsics.checkNotNullExpressionValue(var10000, "bike\n      .getMessageBu\u2026))\n      .orElse(setOf())");
      return (Set<Bes3Component>)var10000;
   }

   private final Set<Bes3Component> getConnectedComponentsAtStartInApplication() {
      Object var10000 = this.bike
         .getMessageBusComponentsConnectedInApplication()
         .mapRight(BikeFlashServiceImpl::getConnectedComponentsAtStartInApplication$lambda$19)
         .observeLeft(EitherUtils.log(LOGGER, "Error getting connected components/2"))
         .orElse(SetsKt.emptySet());
      Intrinsics.checkNotNullExpressionValue(var10000, "bike\n      .getMessageBu\u2026))\n      .orElse(setOf())");
      return (Set<Bes3Component>)var10000;
   }

   private final byte[] createBduBackup(Set<? extends Bes3Component> componentsToConfigure, CompleteConfiguration completeConfiguration) {
      Object var3;
      if (componentsToConfigure.contains(Bes3Component.Motor.INSTANCE)) {
         var3 = this.bdu
            .getIdentificationData()
            .andThen(lp$0 -> BikeFlashServiceImpl.createBduBackup$lambda$20(this, completeConfiguration, lp$0))
            .observeLeft(EitherUtils.log(LOGGER, "error creating BDU backup configuration"))
            .orElse(new byte[0]);
         Intrinsics.checkNotNullExpressionValue(var3, "{\n      bdu.getIdentific\u2026rElse(ByteArray(0))\n    }");
         var3 = var3;
      } else {
         var3 = new byte[0];
      }

      return (byte[])var3;
   }

   private final byte[] createBasBackup(Set<? extends Bes3Component> componentsToConfigure, CompleteConfiguration configurationConfiguration) {
      Object var3;
      if (componentsToConfigure.contains(Bes3Component.AntiLockBrakeSystem.INSTANCE)) {
         var3 = this.bas
            .getIdentificationData()
            .andThen(lp$0 -> BikeFlashServiceImpl.createBasBackup$lambda$21(this, configurationConfiguration, lp$0))
            .observeLeft(EitherUtils.log(LOGGER, "error creating BAS backup configuration"))
            .orElse(new byte[0]);
         Intrinsics.checkNotNullExpressionValue(var3, "{\n      bas.getIdentific\u2026rElse(ByteArray(0))\n    }");
         var3 = var3;
      } else {
         var3 = new byte[0];
      }

      return (byte[])var3;
   }

   private final Either<ErrorResult, Bes3BikeUpdate> createProgress(TransferDetails details) {
      AbstractService oldUpdate = this;
      MutableStateFlow $this$getUpdateAndGet$iv = this._currentUpdate;
      int $i$f$getUpdateAndGet = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$getUpdateAndGet$iv.getValue();
         Bes3BikeUpdate oldUpdatex = (Bes3BikeUpdate)prevValue$iv;
         int $i$a$$getUpdateAndGet$BikeFlashServiceImpl$createProgress$1 = 0;
         Bes3BikeUpdate var10000;
         if (oldUpdatex != null) {
            LOGGER.error("Creating progress even though one exists!", new Exception());
            var10000 = oldUpdatex;
         } else {
            long timeoutMilliseconds = this.settings.get(Setting.TimeoutUploadConfigurationSeconds).longValue() * 1000;
            SubscribableProgressWithTimeout var11 = new SubscribableProgressWithTimeout(this.getScope(), new SubscribableProgress(), timeoutMilliseconds);
            SubscribableProgressWithTimeout p = var11;
            int $i$a$$also$BikeFlashServiceImpl$createProgress$1$newProgress$1 = 0;
            p.init();
            p.subscribeAndReadAborted(lp$0 -> BikeFlashServiceImpl.createProgress$lambda$24$lambda$23$lambda$22(this, lp$0));
            SubscribableProgressWithTimeout newProgress = var11;
            var10000 = new Bes3BikeUpdate(newProgress, details, this.determineInstallationMethod(details));
         }

         nextValue$iv = var10000;
      } while (!$this$getUpdateAndGet$iv.compareAndSet(prevValue$iv, nextValue$iv));

      Pair var2 = TuplesKt.to(prevValue$iv, nextValue$iv);
      Bes3BikeUpdate oldUpdatex = (Bes3BikeUpdate)var2.component1();
      Bes3BikeUpdate newUpdate = (Bes3BikeUpdate)var2.component2();
      Either var18;
      if (oldUpdatex != null) {
         var18 = Either.left(BikeFlashErrors.FlashInProgress.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var18, "{\n      Either.left(FlashInProgress)\n    }");
      } else {
         var18 = Either.right(newUpdate);
         Intrinsics.checkNotNullExpressionValue(var18, "{\n      Either.right(newUpdate)\n    }");
      }

      return var18;
   }

   private final void dispatchEvent(BikeFlashStateMachineEvent event) {
      LOGGER.info("Event publish: {}", event);
      this.executor.submit(() -> BikeFlashServiceImpl.dispatchEvent$lambda$25(this, event));
   }

   private final void handleBikeConnectedState(boolean brcConnectedInApplication) {
      if (brcConnectedInApplication) {
         this.dispatchEvent(BikeFlashStateMachineEvent.BRC_CONNECTED);
      } else {
         this.dispatchEvent(BikeFlashStateMachineEvent.BRC_DISCONNECTED);
         this.dispatchEvent(BikeFlashStateMachineEvent.BRC_DISCONNECTED_SUB1);
         this.dispatchEvent(BikeFlashStateMachineEvent.BRC_DISCONNECTED_SUB2);
      }
   }

   @Override
   public boolean isUpdateRunningOnBike() {
      Bes3BikeUpdateProgress status = this.getParticipantData().getUpdateStatus();
      return (status != null ? status.getOverallState() : null) == Bes3OverallUpdateState.SYSTEM_UPDATE_RUNNING;
   }

   @Override
   public boolean isBikeDisconnected() {
      return this.brc.getConnectedState().getValue() != EConnectedState.APPLICATION;
   }

   @Override
   public void handleRunningBikeUpdateAction() {
      this.connectedComponentsAtStart = this.getConnectedComponentsAtStart();
      FlashInProgressBikeUpdateTransferDetails details = new FlashInProgressBikeUpdateTransferDetails(this.createIdentityUpdatePlan());
      this.createProgress(details);
      this.onUpdateStatusChangedAction();
   }

   @Override
   public void onUpdateStatusChangedAction() {
      Bes3BikeUpdateProgress var10000 = this.getParticipantData().getUpdateStatus();
      if (var10000 != null) {
         Bes3BikeUpdateProgress status = var10000;
         if (this.selectedInstallationMethod == InstallationMethod.SHORTEN) {
            this.dispatchEvent(BikeFlashStateMachineEvent.SHORTENED_FLASHING_ACTIVE);
         } else {
            double var6;
            switch (BikeFlashServiceImpl.WhenMappings.$EnumSwitchMapping$0[status.getOverallState().ordinal()]) {
               case 1:
                  var6 = 1.0;
                  break;
               case 2:
                  var6 = 0.95 * status.getOverallProgress();
                  break;
               default:
                  LOGGER.error("Running update interrupted by BRC telling us no update is running: {}", status);
                  this.dispatchErrorEvent();
                  return;
            }

            double percentProgress = var6;
            double var7 = BikeFlashStateMachineState.UPDATE_COMPLETE_SYSTEM_WILL_SHUTDOWN.getAbsoluteProgress();
            Double var10001 = BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE.getAbsoluteProgress();
            Intrinsics.checkNotNullExpressionValue(var10001, "COMPONENT_UPDATE_ONLINE.absoluteProgress");
            double var8 = (var7 - var10001.doubleValue()) * percentProgress;
            var10001 = BikeFlashStateMachineState.COMPONENT_UPDATE_ONLINE.getAbsoluteProgress();
            Intrinsics.checkNotNullExpressionValue(var10001, "COMPONENT_UPDATE_ONLINE.absoluteProgress");
            double partialProgress = var8 + var10001.doubleValue();
            this.setProgress(partialProgress);
            BikeFlashServiceImpl.Companion.access$logUpdateStatus(Companion, status);
            if (status.getOverallState() == Bes3OverallUpdateState.SYSTEM_UPDATE_FINISHED_SUCCESSFULLY) {
               this.dispatchEvent(BikeFlashStateMachineEvent.BIKE_UPDATE_DONE);
            }
         }
      }
   }

   @Override
   public void statemachineTimeoutNoBrcReconnectAction(@NotNull String expectedAction) {
      Intrinsics.checkNotNullParameter(expectedAction, "expectedAction");
      LOGGER.error("BRC {} timeout!", expectedAction);
      this.dispatchErrorEvent();
   }

   private final void dispatchErrorEvent() {
      this.dispatchEvent(BikeFlashStateMachineEvent.ERROR);
      this.dispatchEvent(BikeFlashStateMachineEvent.ERROR_SUB1);
      this.dispatchEvent(BikeFlashStateMachineEvent.ERROR_SUB2);
   }

   @Override
   public void setCompletedAction() {
      Bes3BikeUpdate var10000 = this._currentUpdate.getValue();
      SubscribableProgress var1 = var10000 != null ? var10000.getProgress() : null;
      if (var1 != null) {
         var1.setCompleted(true);
      }
   }

   private final Either<ErrorResult, Resource> createManifest(Set<? extends Resource> firmwares) {
      Iterable $this$map$iv = firmwares;
      int $i$f$map = 0;
      Iterable $this$mapTo$iv$iv = $this$map$iv;
      var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
      int $i$f$mapTo = 0;

      for (Object item$iv$iv : $this$mapTo$iv$iv) {
         Resource p0 = (Resource)item$iv$iv;
         Collection var12 = destination$iv$iv;
         int $i$a$$map$BikeFlashServiceImpl$createManifest$manifestContent$1 = 0;
         var12.add(p0.getId());
      }

      List manifestContent = (List)destination$iv$iv;
      LOGGER.info("Create manifest with content: '{}'", ManifestUtils.createManifest(manifestContent).getInstallationFilesList());
      Either var10000 = ManifestUtils.writeInstallationManifestToBytes(manifestContent).andThen(lp$0 -> BikeFlashServiceImpl.createManifest$lambda$26(this, (com.bosch.ebike.diagnostic.common.common.file.Resource.Direct)lp$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "writeInstallationManifes\u2026rResource(manifest)\n    }");
      return var10000;
   }

   @Override
   public void triggerCreateCcfsAction() {
      BikeFlashData var10000 = this.getParticipantData().getBikeFlashData();
      Intrinsics.checkNotNull(var10000);
      BikeFlashUploadArgs tempData = var10000.getOriginalArgs();
      if (tempData instanceof BikeFlashUploadArgs.Configuration) {
         Set componentsToConfigure = ((BikeFlashUploadArgs.Configuration)tempData).component2();
         CompleteConfiguration configuration = ((BikeFlashUploadArgs.Configuration)tempData).component3();
         Either var10001 = this.createConfigurationContainers(new HashSet<>(componentsToConfigure), configuration)
            .observeRight(lp$0 -> BikeFlashServiceImpl.triggerCreateCcfsAction$lambda$27(this, (java.util.Map)lp$0));
         Intrinsics.checkNotNullExpressionValue(var10001, "createConfigurationConta\u2026List(ccfs.values)\n      }");
         this.switchState(var10001, "Couldn't create CCFs", BikeFlashStateMachineEvent.CCFS_CREATED);
      } else {
         LOGGER.debug("{} is not a Configuration, skipping", tempData.getClass().getSimpleName());
         this.dispatchEvent(BikeFlashStateMachineEvent.CCFS_CREATED);
      }
   }

   @Override
   public void resetDownloadsAction() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new BikeFlashServiceImpl.resetDownloadsAction$1(this, null), 3, null);
   }

   private final Object getMissingSoftwareInstallationPreconditions(Continuation<? super Either<ErrorResult, Set<Precondition>>> $completion) {
      return BikeState.DefaultImpls.forceUpdate$default(this.brc.getSoftwareInstallationMissingPreconditions(), false, $completion, 1, null);
   }

   private final boolean softwareInstallationPreconditionsMet(Set<? extends Precondition> preconditions) {
      return preconditions.isEmpty();
   }

   @Override
   public void backupBduConfigAction() {
      BikeFlashData var10000 = this.getParticipantData().getBikeFlashData();
      Intrinsics.checkNotNull(var10000);
      byte[] ccf = var10000.getBackupConfiguration();
      if (ccf != null && ccf.length != 0) {
         KotlinBruecke.BuildersKt_runBlocking$default(null, new BikeFlashServiceImpl.backupBduConfigAction$1(this, ccf, null), 1, null);
      }

      this.dispatchEvent(BikeFlashStateMachineEvent.CONFIG_BACKUP_DONE);
   }

   @Nullable
   public final Object partitionAndBackupCcf$eds_domain_bes3(@NotNull byte[] ccf, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = this.partitionAndBackupCcf(this.brc.getAvailableConfigurationBackupSlots().getValue().intValue(), ccf, 0, 0, (Continuation) $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object partitionAndBackupCcf(int maxSlots, byte[] ccf, int offset, int slotCounter, Continuation<? super Either<ErrorResult, Unit>> var5) {
      BikeFlashServiceImpl.partitionAndBackupCcf$2 $continuation;
      label68: {
         if (var5 instanceof BikeFlashServiceImpl.partitionAndBackupCcf$2) {
            $continuation = (BikeFlashServiceImpl.partitionAndBackupCcf$2)var5;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label68;
            }
         }

         $continuation = new BikeFlashServiceImpl.partitionAndBackupCcf$2(this, var5);
      }

      Either var41;
      // REKONSTRUIERT aus Bytecode: das Ergebnis eines Suspend-Aufrufs wird erst NACH dem Vergleich
      // mit COROUTINE_SUSPENDED auf Either gecastet. Original:
      // invokestatic/invokespecial ...; dup; aload 25; if_acmpne <offset>; aload 25; areturn;
      // <offset>: checkcast Either (248/387/613). Ein Cast vor dem Vergleich wuerde beim echten
      // Suspend eine ClassCastException (CoroutineSingletons) ausloesen.
      Object var10005;
      Object var10006;
      Object var10007;
      label85: {
         label75: {
            Collection destination$iv$iv;
            Iterator var18;
            Object var25;
            label72: {
               Object $result = $continuation.result;
               var25 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     Pair var6 = this.getSlice(ccf, offset, slotCounter);
                     int slot = ((Number)var6.component1()).intValue();
                     byte[] bytes = (byte[])var6.component2();
                     Bes3BrcAdapter var36 = this.brc;
                     $continuation.L$0 = this;
                     $continuation.L$1 = ccf;
                     $continuation.I$0 = maxSlots;
                     $continuation.I$1 = offset;
                     $continuation.I$2 = slotCounter;
                     $continuation.label = 1;
                     var10005 = Bes3BrcAdapter.DefaultImpls.storeConfigurationBackupRecord$default(var36, slot, bytes, false, $continuation, 4, null);
                     if (var10005 == var25) {
                        return var25;
                     }

                     var41 = (Either)var10005;
                     break;
                  case 1:
                     slotCounter = $continuation.I$2;
                     offset = $continuation.I$1;
                     maxSlots = $continuation.I$0;
                     ccf = (byte[])$continuation.L$1;

                     ResultKt.throwOnFailure($result);
                     var41 = (Either)$result;
                     break;
                  case 2: {
                     int $i$f$andThenKt = 0;
                     int $i$a$$andThenKt$BikeFlashServiceImpl$partitionAndBackupCcf$5 = 0;
                     ResultKt.throwOnFailure($result);
                     var41 = (Either)$result;
                     break label75;
                  }
                  case 3: {
                     int $i$f$andThenKt = 0;
                     int $i$a$$andThenKt$BikeFlashServiceImpl$partitionAndBackupCcf$5 = 0;
                     int $i$f$map = 0;
                     int $i$f$mapTo = 0;
                     int $i$a$$map$BikeFlashServiceImpl$partitionAndBackupCcf$5$1 = 0;
                     int slotx = $continuation.I$0;
                     Collection var21 = (Collection)$continuation.L$3;
                     var18 = (Iterator)$continuation.L$2;
                     destination$iv$iv = (Collection)$continuation.L$1;

                     ResultKt.throwOnFailure($result);
                     var21.add(((Either)$result).observeRight(lp$0 -> BikeFlashServiceImpl.partitionAndBackupCcf$lambda$32$lambda$31$lambda$30(slotx, (Boolean)lp$0)).discard());
                     break label72;
                  }
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               // slotCounter wird im Resume-Zweig (case 1) neu belegt und ist damit nicht
               // effectively final. Der Bytecode faengt genau den Wert des Local-Slots 4
               // ein (iload 4) - die finale Kopie traegt denselben Wert.
               final int slotCounterFinal = slotCounter;
               var41 = var41.guard(lp$0 -> BikeFlashServiceImpl.partitionAndBackupCcf$lambda$28((Boolean)lp$0), lp$0 -> BikeFlashServiceImpl.partitionAndBackupCcf$lambda$29(slotCounterFinal, (Boolean)lp$0)).discard();
               Intrinsics.checkNotNullExpressionValue(var41, "brc\n      .storeConfigur\u2026ted!\") }\n      .discard()");
               Either $this$andThenKt$iv = var41;
               int $i$f$andThenKt = 0;
               if ($this$andThenKt$iv.isLeft()) {
                  var41 = $this$andThenKt$iv.coerceLeft();
                  Intrinsics.checkNotNullExpressionValue(var41, "{\n    this.coerceLeft()\n  }");
                  return var41;
               }

               Unit var38 = (Unit)$this$andThenKt$iv.getRight();
               int $i$a$$andThenKt$BikeFlashServiceImpl$partitionAndBackupCcf$5 = 0;
               int nextSlot = slotCounter + 1;
               if (ccf.length - offset > 238) {
                  int var10003 = offset + 238;
                  $continuation.L$0 = null;
                  $continuation.L$1 = null;
                  $continuation.label = 2;
                  var10006 = this.partitionAndBackupCcf(maxSlots, ccf, var10003, nextSlot, $continuation);
                  if (var10006 == var25) {
                     return var25;
                  }

                  var41 = (Either)var10006;
                  break label75;
               }

               if (nextSlot >= maxSlots) {
                  var41 = Either.right(Unit.INSTANCE);
                  break label85;
               }

               Iterable $this$map$iv = RangesKt.until((int)nextSlot, (int)maxSlots);
               int $i$f$map = 0;
               Iterable $this$mapTo$iv$iv = $this$map$iv;
               destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
               int $i$f$mapTo = 0;
               var18 = $this$mapTo$iv$iv.iterator();
            }

            while (var18.hasNext()) {
               Object item$iv$iv = ((IntIterator)var18).nextInt();
               Object var32 = item$iv$iv;
               Collection var33 = destination$iv$iv;
               int $i$a$$map$BikeFlashServiceImpl$partitionAndBackupCcf$5$1 = 0;
               Bes3BrcAdapter var39 = this.brc;
               byte[] var10002 = new byte[0];
               $continuation.L$0 = this;
               $continuation.L$1 = destination$iv$iv;
               $continuation.L$2 = var18;
               $continuation.L$3 = var33;
               $continuation.I$0 = (int)var32;
               $continuation.label = 3;
               var10007 = Bes3BrcAdapter.DefaultImpls.storeConfigurationBackupRecord$default(var39, (int)var32, var10002, false, $continuation, 4, null);
               if (var10007 == var25) {
                  return var25;
               }

               var41 = (Either)var10007;
               var33.add(var41.observeRight(lp$0 -> BikeFlashServiceImpl.partitionAndBackupCcf$lambda$32$lambda$31$lambda$30((int) var32, (Boolean)lp$0)).discard());
            }

            var41 = KEitherUtilsKt.flattenAsList((Iterable & List)destination$iv$iv).discard();
            break label85;
         }

         Either var42 = var41;
         Intrinsics.checkNotNullExpressionValue(var41, "if (ccf.size - offset > \u2026her.right(Unit)\n        }");
         return var42;
      }

      Intrinsics.checkNotNullExpressionValue(var41, "if (ccf.size - offset > \u2026her.right(Unit)\n        }");
      return var41;
   }

   private final Pair<Integer, byte[]> getSlice(byte[] ccf, int offset, int slot) {
      int remaining = ccf.length - offset;
      int bufSize = RangesKt.coerceAtMost(remaining, 238);
      byte[] var7 = ccf;
      int var8 = offset + bufSize;
      byte[] bytes = ArraysKt.copyOfRange((byte[])var7, offset, var8);
      return TuplesKt.to(slot, bytes);
   }

   @Override
   public void optionallyDeleteIssuesAction() {
      BikeFlashData var10000 = this.getParticipantData().getBikeFlashData();
      Intrinsics.checkNotNull(var10000);
      if (var10000.getFlags().getDeleteIssuesBeforeFlash()) {
         Either $this$handleKt$iv = this.bike.getMessageBusComponentsConnectedInApplication();
         int $i$f$handleKt = 0;
         if ($this$handleKt$iv.isLeft()) {
            ErrorResult e = (ErrorResult)$this$handleKt$iv.getLeft();
            int $i$a$$handleKt$BikeFlashServiceImpl$optionallyDeleteIssuesAction$1 = 0;
            EitherUtils.log(LOGGER, e, "Error getting connected components/3");
            this.dispatchEvent(BikeFlashStateMachineEvent.ISSUES_DELETED_OR_SKIPPED);
         } else {
            List components = (List)$this$handleKt$iv.getRight();
            int $i$a$$handleKt$BikeFlashServiceImpl$optionallyDeleteIssuesAction$2 = 0;
            List futures = components;
            Bes3BaseBikeInformationService $this$map$iv = this.bike;
            int $i$f$map = 0;
            Iterable $this$mapTo$iv$iv = futures;
            var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(futures, 10));
            int $i$f$mapTo = 0;

            for (Object item$iv$iv : $this$mapTo$iv$iv) {
               Bes3Component it = (Bes3Component)item$iv$iv;
               Collection var14 = destination$iv$iv;
               int $i$a$$map$BikeFlashServiceImpl$optionallyDeleteIssuesAction$2$adapters$1 = 0;
               var14.add($this$map$iv.getAdapter(it));
            }

            List adapters = (List)destination$iv$iv;
            Iterable $this$map$ivx = adapters;
            $i$f$map = 0;
            $this$mapTo$iv$iv = $this$map$ivx;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$ivx, 10));
            $i$f$mapTo = 0;

            for (Object item$iv$iv : $this$mapTo$iv$iv) {
               Bes3ComponentAdapter var27 = (Bes3ComponentAdapter)item$iv$iv;
               Collection var28 = destination$iv$iv;
               int $i$a$$map$BikeFlashServiceImpl$optionallyDeleteIssuesAction$2$futures$1 = 0;
               var28.add(
                  KotlinBruecke.BuildersKt_async$default(
                     this.getScope(), null, null, new BikeFlashServiceImpl.optionallyDeleteIssuesAction$2$futures$1$1(var27, this, null), 3, null
                  )
               );
            }

            futures = (List)destination$iv$iv;
            KotlinBruecke.BuildersKt_launch$default(
               this.getScope(), null, null, new BikeFlashServiceImpl.optionallyDeleteIssuesAction$2$1(futures, this, null), 3, null
            );
         }
      } else {
         this.dispatchEvent(BikeFlashStateMachineEvent.ISSUES_DELETED_OR_SKIPPED);
      }
   }

   @Override
   public void refreshSoftwareInstallationComponentInformationAction() {
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), null, null, new BikeFlashServiceImpl.refreshSoftwareInstallationComponentInformationAction$1(this, null), 3, null
      );
   }

   @Override
   public void checkPreconditionsAction() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new BikeFlashServiceImpl.checkPreconditionsAction$1(this, null), 3, null);
   }

   private final void subscribeToProgress(SubscribableProgress p, double lowProgress, double highProgress, BikeFlashStateMachineEvent onDone) {
      p.subscribeAndReadAborted(lp$0 -> BikeFlashServiceImpl.subscribeToProgress$lambda$37(this, lp$0));
      p.subscribeAndReadCompleted(lp$0 -> BikeFlashServiceImpl.subscribeToProgress$lambda$38(this, onDone, lp$0));
      p.subscribeAndReadProgress(lp$0 -> BikeFlashServiceImpl.subscribeToProgress$lambda$39(this, lowProgress, highProgress, lp$0));
   }

   private final Object uploadManifest(Resource manifest, Continuation<? super Either<ErrorResult, Unit>> var2) {
      BikeFlashServiceImpl.uploadManifest$1 $continuation;
      label20: {
         if (var2 instanceof BikeFlashServiceImpl.uploadManifest$1) {
            $continuation = (BikeFlashServiceImpl.uploadManifest$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new BikeFlashServiceImpl.uploadManifest$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes3BrcAdapter var6 = this.brc;
            $continuation.label = 1;
            var10000 = Bes3BrcAdapter.DefaultImpls.downloadSoftwareUpdateManifest$default(var6, manifest, false, $continuation, 2, null);
            if (var10000 == var5) {
               return var5;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either var7 = ((Either)var10000)
         .observeLeft(EitherUtils.log(LOGGER, "error sending manifest upload command"))
         .guard(lp$0 -> BikeFlashServiceImpl.uploadManifest$lambda$40((com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadRequestReturn)lp$0), lp$0 -> BikeFlashServiceImpl.uploadManifest$lambda$41((com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadRequestReturn)lp$0))
         .discard();
      Intrinsics.checkNotNullExpressionValue(var7, "brc\n      .downloadSoftw\u2026\n      }\n      .discard()");
      return var7;
   }

   private final void subscribeToUploadStates() {
      DownloadStatus[] var2 = new DownloadStatus[]{DownloadStatus.DOWNLOADS_PENDING, DownloadStatus.NEVER_DOWNLOADED_OR_CALLED_CANCEL};
      Set neutralStates = SetsKt.setOf(var2);
      FlowKt.launchIn(
         FlowKt.onEach(this.brc.getSoftwareUpdateDownloadsFinished(), new BikeFlashServiceImpl.subscribeToUploadStates$1(this, neutralStates, null)),
         this.getScope()
      );
   }

   private final void setupLbtpStatusSubscriptions(
      Job job, List<? extends Pair<String, ? extends Flow<? extends EResourcePullStatus>>> fileStatuses, double lowProgress, double highProgress
   ) {
      double progressPerFile = (highProgress - lowProgress) / fileStatuses.size();
      Iterable $this$forEach$iv = fileStatuses;
      int $i$f$forEach = 0;

      for (Object element$iv : $this$forEach$iv) {
         Pair var13 = (Pair)element$iv;
         int $i$a$$forEach$BikeFlashServiceImpl$setupLbtpStatusSubscriptions$1 = 0;
         String resourceId = (String)var13.component1();
         Flow it = (Flow)var13.component2();
         KotlinBruecke.BuildersKt_launch$default(
            this.getScope(), job, null, new BikeFlashServiceImpl.setupLbtpStatusSubscriptions$1$1(it, resourceId, this, progressPerFile, null), 2, null
         );
      }
   }

   private final Object uploadFirmwares(Resource manifest, Set<? extends Resource> resourcesInManifestForProgressReporting, Continuation<? super Unit> var3) {
      BikeFlashServiceImpl.uploadFirmwares$1 $continuation;
      label24: {
         if (var3 instanceof BikeFlashServiceImpl.uploadFirmwares$1) {
            $continuation = (BikeFlashServiceImpl.uploadFirmwares$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label24;
            }
         }

         $continuation = new BikeFlashServiceImpl.uploadFirmwares$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      double progressUploadStarted;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either mbFileStates = resourcesInManifestForProgressReporting.stream()
               .map(lp$0 -> (Supplier<Either<Object, Object>>) BikeFlashServiceImpl.uploadFirmwares$lambda$45(this, lp$0))
               .collect(EitherUtils.listCollect());
            Job var15 = this.getParticipantData().getUploadListener();
            if (var15 == null) {
               CompletableJob highProgress = KotlinBruecke.JobKt_Job$default(null, 1, null);
               CompletableJob it = highProgress;
               int $i$a$$also$BikeFlashServiceImpl$uploadFirmwares$uploadListener$1 = 0;
               this.getParticipantData().setUploadListener(it);
               var15 = highProgress;
            }

            Job uploadListener = var15;
            Double lowProgress = BikeFlashStateMachineState.FIRMWARE_UPLOAD_STARTED.getAbsoluteProgress();
            Double highProgress = BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_JOIN_STATE.getAbsoluteProgress();
            BikeFlashServiceImpl.Companion var16 = Companion;
            Intrinsics.checkNotNullExpressionValue(lowProgress, "lowProgress");
            double var10001 = lowProgress;
            Intrinsics.checkNotNullExpressionValue(highProgress, "highProgress");
            progressUploadStarted = var16.interpolate(var10001, highProgress, 0.1);
            mbFileStates.handle(EitherUtils.log(LOGGER, "Couldn't get lbtp statuses!", Level.WARN), lp$0 -> BikeFlashServiceImpl.uploadFirmwares$lambda$47(this, uploadListener, progressUploadStarted, highProgress, (java.util.List)lp$0));
            $continuation.L$0 = this;
            $continuation.D$0 = progressUploadStarted;
            $continuation.label = 1;
            var10000 = this.uploadManifest(manifest, $continuation);
            if (var10000 == var12) {
               return var12;
            }
            break;
         case 1:
            progressUploadStarted = $continuation.D$0;

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      ((Either)var10000).handle(lp$0 -> BikeFlashServiceImpl.uploadFirmwares$lambda$48(this, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> BikeFlashServiceImpl.uploadFirmwares$lambda$49(this, progressUploadStarted, (kotlin.Unit)lp$0));
      return Unit.INSTANCE;
   }

   @Override
   public void uploadFirmwaresAction() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new BikeFlashServiceImpl.uploadFirmwaresAction$1(this, null), 3, null);
   }

   private final Either<ErrorResult, Map<Bes3Component, Resource>> createConfigurationContainers(
      Set<? extends Bes3Component> components, CompleteConfiguration config
   ) {
      LOGGER.info("Creating CCFs...");
      Bes3Component[] componentsFiltered = new Bes3Component[]{
         Bes3Component.Motor.INSTANCE, Bes3Component.RemoteControl.INSTANCE, Bes3Component.AntiLockBrakeSystem.INSTANCE
      };
      Set componentsWithCcfs = SetsKt.setOf(componentsFiltered);
      Set componentsFilteredx = !this.settings.get(Setting.AbsSkipCcfTransfer) && Intrinsics.areEqual(config.getConfiguration().getAbsBuiltIn(), true)
         ? components
         : SetsKt.minus(components, Bes3Component.AntiLockBrakeSystem.INSTANCE);
      Either result = (Either) componentsFilteredx.stream()
         .filter(lp$0 -> BikeFlashServiceImpl.createConfigurationContainers$lambda$50(componentsWithCcfs, (com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component)lp$0))
         .map(lp$0 -> BikeFlashServiceImpl.createConfigurationContainers$lambda$52(this, config, (com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component)lp$0))
         .collect(EitherUtils.streamCollectDirect());
      Either var10000 = result.mapRight(lp$0 -> BikeFlashServiceImpl.createConfigurationContainers$lambda$53((java.util.stream.Stream)lp$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "result.mapRight {\n      it.toList().toMap()\n    }");
      return var10000;
   }

   @Override
   public void uploadNextConfigurationContainerAction() {
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), null, null, new BikeFlashServiceImpl.uploadNextConfigurationContainerAction$1(this, null), 3, null
      );
   }

   private final Object uploadConfigurationContainer(Resource configurationContainerResource, Continuation<? super SubscribableProgress> var2) {
      BikeFlashServiceImpl.uploadConfigurationContainer$1 $continuation;
      label37: {
         if (var2 instanceof BikeFlashServiceImpl.uploadConfigurationContainer$1) {
            $continuation = (BikeFlashServiceImpl.uploadConfigurationContainer$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new BikeFlashServiceImpl.uploadConfigurationContainer$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      SubscribableProgress progress;
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            progress = new SubscribableProgress();
            Bes3BrcAdapter var16 = this.brc;
            $continuation.L$0 = this;
            $continuation.L$1 = progress;
            $continuation.label = 1;
            var10000 = Bes3BrcAdapter.DefaultImpls.downloadConfigurationContainer$default(var16, configurationContainerResource, false, $continuation, 2, null);
            if (var10000 == var11) {
               return var11;
            }
            break;
         case 1:
            progress = (SubscribableProgress)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         case 2:
            int $i$f$handleKt = 0;
            int $i$a$$handleKt$BikeFlashServiceImpl$uploadConfigurationContainer$3 = 0;
            progress = (SubscribableProgress)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return progress;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = (Either)var10000;
      Either $this$handleKt$iv = result;
      int $i$f$handleKt = 0;
      if ($this$handleKt$iv.isLeft()) {
         ErrorResult e = (ErrorResult)$this$handleKt$iv.getLeft();
         int $i$a$$handleKt$BikeFlashServiceImpl$uploadConfigurationContainer$2 = 0;
         EitherUtils.log(LOGGER, e, "error when uploading bikeProduction");
         progress.setAbortedReason(e);
      } else {
         DownloadRequestReturn it = (DownloadRequestReturn)$this$handleKt$iv.getRight();
         int $i$a$$handleKt$BikeFlashServiceImpl$uploadConfigurationContainer$3 = 0;
         $continuation.L$0 = progress;
         $continuation.L$1 = null;
         $continuation.label = 2;
         if (this.onDownloadConfigurationContainerComplete(progress, it, $continuation) == var11) {
            return var11;
         }
      }

      return progress;
   }

   private final Object onDownloadConfigurationContainerComplete(SubscribableProgress progress, DownloadRequestReturn success, Continuation<? super Unit> var3) {
      BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$1 $continuation;
      label24: {
         if (var3 instanceof BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$1) {
            $continuation = (BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label24;
            }
         }

         $continuation = new BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (success == DownloadRequestReturn.NOT_ACCEPTED) {
               LOGGER.error("ConfigurationContainer upload was rejected");
               progress.abort();
               return Unit.INSTANCE;
            }

            LOGGER.info("in transfer of bikeProduction");
            progress.setProgress(0.5);
            BikeState var7 = this.brc.getConfigurationContainerDownloadsFinished();
            $continuation.L$0 = this;
            $continuation.L$1 = progress;
            $continuation.label = 1;
            var10000 = BikeState.DefaultImpls.forceUpdate$default(var7, false, $continuation, 1, null);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            progress = (SubscribableProgress)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      // progress wird im Resume-Zweig (case 1) neu belegt und ist damit nicht effectively
      // final. Der Bytecode faengt genau den Wert des Local-Slots 1 ein (aload_1) - die
      // finale Kopie traegt denselben Wert.
      final SubscribableProgress progressFinal = progress;
      ((Either)var10000)
         .handle(
            lp$0 -> BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$lambda$56(progressFinal, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$lambda$57(this, progressFinal, (com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadStatus)lp$0)
         );
      return Unit.INSTANCE;
   }

   private final Object sendUpdateFirmwareCommand(boolean forceUpdate, Continuation<? super Either<ErrorResult, InstallSoftwareUpdateReturn>> $completion) {
      return Bes3BrcAdapter.DefaultImpls.installSoftwareUpdate$default(this.brc, forceUpdate, false, $completion, 2, null);
   }

   private final BikeFlashStateMachineEvent onUpdateFirmwareCommandComplete(InstallSoftwareUpdateReturn successState) {
      BikeFlashStateMachineEvent var10000;
      if (successState == InstallSoftwareUpdateReturn.NO_CONTAINER_AVAILABLE) {
         LOGGER.info("Installing firmware skipped: firmware already up to date: {}", successState);
         var10000 = BikeFlashStateMachineEvent.ALL_FIRMWARE_UP_TO_DATE;
      } else if (successState != InstallSoftwareUpdateReturn.INSTALLATION_STARTED) {
         LOGGER.error("UpdateFirmwareCommand failed with: {}", successState);
         var10000 = BikeFlashStateMachineEvent.ERROR;
      } else {
         LOGGER.info("Installing firmware command complete: {}", successState);
         if (this.selectedInstallationMethod == InstallationMethod.SHORTEN) {
            LOGGER.info("Shorted flashing is active");
            var10000 = BikeFlashStateMachineEvent.SHORTENED_FLASHING_ACTIVE;
         } else {
            var10000 = BikeFlashStateMachineEvent.STARTED_APPLYING_FIRMWARES;
         }
      }

      return var10000;
   }

   @Override
   public void applyFirmwaresAction() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), null, null, new BikeFlashServiceImpl.applyFirmwaresAction$1(this, null), 3, null);
   }

   @Override
   public void delayedShutdownAfterSuccessfulUpdateAction() {
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), null, null, new BikeFlashServiceImpl.delayedShutdownAfterSuccessfulUpdateAction$1(this, null), 3, null
      );
   }

   @Override
   public void onErrorAction() {
      Bes3BikeUpdate var10000 = this._currentUpdate.getValue();
      SubscribableProgress p = var10000 != null ? var10000.getProgress() : null;
      if (p != null) {
         if (this.getParticipantData().getLastError() != null) {
            p.setAbortedReason(this.getParticipantData().getLastError());
         } else {
            p.setAbortedReason(new BikeFlashErrors.BikeFlashError("unknown error"));
         }
      }

      Job var2 = this.getParticipantData().getUploadListener();
      if (var2 != null) {
         KotlinBruecke.Job_DefaultImpls_cancel$default(var2, null, 1, null);
      }
   }

   @Override
   public void resetStateAction() {
      Resource var10000 = this.getParticipantData().getManifest();
      if (var10000 != null) {
         Resource it = var10000;
         int $i$a$$let$BikeFlashServiceImpl$resetStateAction$1 = 0;
         this.resourceRegistryService.unregisterResource(it);
      }

      this.participantData = new BikeFlashParticipantData();
      MutableStateFlow $this$update$iv = this._currentUpdate;
      int $i$f$update = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$update$iv.getValue();
         nextValue$iv = (Bes3BikeUpdate)prevValue$iv;
         int $i$a$$update$BikeFlashServiceImpl$resetStateAction$2 = 0;
         if (nextValue$iv != null) {
            SubscribableProgress var9 = ((Bes3BikeUpdate)nextValue$iv).getProgress();
            if (var9 != null) {
               var9.cancel();
            }
         }

         nextValue$iv = null;
      } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));
   }

   @Override
   public void failProgressOnBikeErrorAction() {
      this.dispatchErrorEvent();
   }

   private final <T> void switchState(Either<ErrorResult, T> result, String errorMessage, BikeFlashStateMachineEvent target) {
      result.handle(lp$0 -> BikeFlashServiceImpl.switchState$lambda$60(errorMessage, this, lp$0), lp$0 -> BikeFlashServiceImpl.switchState$lambda$61(this, target, lp$0));
   }

   private final void bumpProgress(double partialProgress) {
      Bes3BikeUpdate var10000 = this._currentUpdate.getValue();
      if (var10000 != null) {
         SubscribableProgress var3 = var10000.getProgress();
         if (var3 != null) {
            var3.bumpProgress(partialProgress);
         }
      }
   }

   private final Double getProgress() {
      Bes3BikeUpdate var10000 = this._currentUpdate.getValue();
      if (var10000 != null) {
         SubscribableProgress var1 = var10000.getProgress();
         if (var1 != null) {
            return var1.getProgress();
         }
      }

      return null;
   }

   private final void setProgress(Double progress) {
      Bes3BikeUpdate var10000 = this._currentUpdate.getValue();
      SubscribableProgress p = var10000 != null ? var10000.getProgress() : null;
      if (progress != null && p != null) {
         p.setProgress(progress);
         LOGGER.info("Bike flash progress: {}", progress);
      }
   }

   // Kotlin kennt keine gepruefften Ausnahmen: damit eine Exception unveraendert
   // (gleiche Instanz) weitergereicht werden kann.
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   private final InstallationMethod determineInstallationMethod(TransferDetails details) {
      if (details instanceof OemBikeUpdateTransferDetails) {
         InstallationMethod var10001 = ((OemBikeUpdateTransferDetails)details).getProductionData().getInstallationMethod();
         Intrinsics.checkNotNullExpressionValue(var10001, "details.productionData.installationMethod");
         this.selectedInstallationMethod = var10001;
      }

      return this.selectedInstallationMethod;
   }

   private static final void uploadConfiguration$lambda$2$lambda$0(ErrorResult e) {
      EitherUtils.log(LOGGER, e, "Couldn't create manifest");
   }

   private static final Either uploadConfiguration$lambda$2$lambda$1(
      BikeFlashServiceImpl this$0, BikeFlashUploadArgs.Configuration $configArgs, Resource manifest
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($configArgs, "$configArgs");
      Intrinsics.checkNotNullExpressionValue(manifest, "manifest");
      return this$0.initializeStateMachineForConfiguringAndFlashing($configArgs, manifest);
   }

   private static final void uploadAndApplyResources$lambda$6$lambda$3(ErrorResult e) {
      EitherUtils.log(LOGGER, e, "Couldn't create manifest");
   }

   private static final Either uploadAndApplyResources$lambda$6$lambda$5(
      BikeFlashServiceImpl this$0, TransferDetails $details, BikeFlashUploadArgs.Direct $directArgs, Resource manifest
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($details, "$details");
      Intrinsics.checkNotNullParameter($directArgs, "$directArgs");
      Either var4 = this$0.createProgress($details);
      Either $this$uploadAndApplyResources_u24lambda_u2d6_u24lambda_u2d5_u24lambda_u2d4 = var4;
      int $i$a$$apply$BikeFlashServiceImpl$uploadAndApplyResources$1$2$1 = 0;
      if ($this$uploadAndApplyResources_u24lambda_u2d6_u24lambda_u2d5_u24lambda_u2d4.isRight()) {
         BikeFlashParticipantData var10000 = this$0.getParticipantData();
         Intrinsics.checkNotNullExpressionValue(manifest, "manifest");
         var10000.setBikeFlashData(
            new BikeFlashData(manifest, $directArgs.getFilesInManifest(), $directArgs.getBrcBackup(), $directArgs.getFlags(), $directArgs)
         );
         this$0.getParticipantData().setConfigurationContainersBeingUploaded(new ArrayList<>($directArgs.getConfigCcfs()));
         this$0.dispatchEvent(BikeFlashStateMachineEvent.START_FLASH_PROCESS);
      }

      return var4;
   }

   private static final Either uploadConfigurationContainers$lambda$10$lambda$9(
      BikeFlashUploadArgs.ConfigurationContainers $configContainers, BikeFlashServiceImpl this$0, IbdBikeUpdateTransferDetails $details, Resource emptyManifest
   ) {
      Intrinsics.checkNotNullParameter($configContainers, "$configContainers");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($details, "$details");
      CompleteConfiguration var10000 = $configContainers.getCompleteConfig();
      byte[] var13;
      if (var10000 != null) {
         CompleteConfiguration it = var10000;
         int $i$a$$let$BikeFlashServiceImpl$uploadConfigurationContainers$1$1$backup$1 = 0;
         byte[] bduCcf = this$0.createBduBackup($configContainers.getExpectedComponents(), it);
         byte[] basCcf = this$0.createBasBackup($configContainers.getExpectedComponents(), it);
         byte[][] var11 = new byte[][]{bduCcf, basCcf};
         var13 = Bytes.concat(var11);
      } else {
         var13 = null;
      }

      byte[] backup = var13;
      Either var5 = this$0.createProgress($details);
      Either $this$uploadConfigurationContainers_u24lambda_u2d10_u24lambda_u2d9_u24lambda_u2d8 = var5;
      int $i$a$$apply$BikeFlashServiceImpl$uploadConfigurationContainers$1$1$1 = 0;
      if ($this$uploadConfigurationContainers_u24lambda_u2d10_u24lambda_u2d9_u24lambda_u2d8.isRight()) {
         BikeFlashParticipantData var14 = this$0.getParticipantData();
         Intrinsics.checkNotNullExpressionValue(emptyManifest, "emptyManifest");
         var14.setBikeFlashData(new BikeFlashData(emptyManifest, SetsKt.emptySet(), backup, $configContainers.getFlags(), $configContainers));
         this$0.getParticipantData().setConfigurationContainersBeingUploaded(new ArrayList<>($configContainers.getConfigurationContainers()));
         this$0.dispatchEvent(BikeFlashStateMachineEvent.START_FLASH_PROCESS);
      }

      return var5;
   }

   private static final Unit createErrorProgress$lambda$12$lambda$11(BikeFlashServiceImpl this$0, ErrorResult $e, Bes3BikeUpdate it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($e, "$e");
      this$0.getParticipantData().setLastError($e);
      this$0.dispatchEvent(BikeFlashStateMachineEvent.ENTER_SYNTHETIC_ERROR);
      return Unit.INSTANCE;
   }

   private static final UpdatePlan createUpdatePlan$defaultPlan(
      BikeFlashServiceImpl this$0,
      Set<? extends Bes3Component> $connectedComponentsAtStart,
      Set<? extends Bes3Component> $connectedComponentsAtStartInApplication
   ) {
      return this$0.defaultUpdatePlan($connectedComponentsAtStart, $connectedComponentsAtStartInApplication);
   }

   private static final Set createUpdatePlan$lambda$15(ProductionContainerData metaInfo) {
      Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
      return metaInfo.getSoftware().getFirmware();
   }

   private static final UpdatePlan createUpdatePlan$lambda$16(
      BikeFlashServiceImpl this$0,
      Set $connectedComponentsAtStart,
      Set $connectedComponentsAtStartInApplication,
      BikeProductionData $bikeProductionData,
      Set firmware
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($connectedComponentsAtStart, "$connectedComponentsAtStart");
      Intrinsics.checkNotNullParameter($connectedComponentsAtStartInApplication, "$connectedComponentsAtStartInApplication");
      Intrinsics.checkNotNullParameter($bikeProductionData, "$bikeProductionData");
      return this$0.updatePlanFactory
         .constructOemBes3(
            CollectionsKt.toSet($connectedComponentsAtStart),
            CollectionsKt.toSet($connectedComponentsAtStartInApplication),
            BikeFlashServiceImpl.Companion.access$getCoreComponentsToConfigure(Companion, $bikeProductionData),
            BikeFlashServiceImpl.Companion.access$getBlacklistedComponents(Companion, $bikeProductionData),
            new ArrayList<>(firmware)
         );
   }

   private static final UpdatePlan createUpdatePlan$lambda$17(
      BikeFlashServiceImpl this$0, Set $connectedComponentsAtStart, Set $connectedComponentsAtStartInApplication, ErrorResult e
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($connectedComponentsAtStart, "$connectedComponentsAtStart");
      Intrinsics.checkNotNullParameter($connectedComponentsAtStartInApplication, "$connectedComponentsAtStartInApplication");
      EitherUtils.log(LOGGER, e, "Error creating update plan");
      return createUpdatePlan$defaultPlan(this$0, $connectedComponentsAtStart, $connectedComponentsAtStartInApplication);
   }

   private static final Set getConnectedComponentsAtStart$lambda$18(List c) {
      return new HashSet(c);
   }

   private static final Set getConnectedComponentsAtStartInApplication$lambda$19(List c) {
      return new HashSet(c);
   }

   private static final Either createBduBackup$lambda$20(
      BikeFlashServiceImpl this$0, CompleteConfiguration $completeConfiguration, IdentificationData identificationData
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($completeConfiguration, "$completeConfiguration");
      ConfigurationContainerService var10000 = this$0.configurationContainerService;
      Intrinsics.checkNotNullExpressionValue(identificationData, "identificationData");
      return var10000.buildConfigurationContainerForBackup(identificationData, $completeConfiguration);
   }

   private static final Either createBasBackup$lambda$21(
      BikeFlashServiceImpl this$0, CompleteConfiguration $configurationConfiguration, IdentificationData identificationData
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($configurationConfiguration, "$configurationConfiguration");
      Intrinsics.checkNotNullParameter(identificationData, "identificationData");
      return this$0.configurationContainerService.buildConfigurationContainerForBackup(identificationData, $configurationConfiguration);
   }

   private static final void createProgress$lambda$24$lambda$23$lambda$22(BikeFlashServiceImpl this$0, ErrorResult aborted) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (aborted != null) {
         this$0.dispatchErrorEvent();
      }
   }

   private static final void dispatchEvent$lambda$25(BikeFlashServiceImpl this$0, BikeFlashStateMachineEvent $event) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($event, "$event");
      this$0.stateMachine.sendEvent($event);
   }

   private static final Either createManifest$lambda$26(BikeFlashServiceImpl this$0, Direct manifest) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.getParticipantData().setManifest(manifest);
      ResourceRegistryService var10000 = this$0.resourceRegistryService;
      Intrinsics.checkNotNullExpressionValue(manifest, "manifest");
      return var10000.registerResource(manifest);
   }

   private static final void triggerCreateCcfsAction$lambda$27(BikeFlashServiceImpl this$0, Map ccfs) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.getParticipantData().setConfigurationContainersBeingUploaded(new ArrayList<>(ccfs.values()));
   }

   private static final boolean partitionAndBackupCcf$lambda$28(Boolean it) {
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return it;
   }

   private static final ErrorResult partitionAndBackupCcf$lambda$29(int $slotCounter, Boolean it) {
      return new BikeFlashErrors.BikeFlashError("Storing backup slot " + $slotCounter + " was rejected!");
   }

   private static final void partitionAndBackupCcf$lambda$32$lambda$31$lambda$30(int $slot, Boolean it) {
      if (!it) {
         LOGGER.warn("Clearing backup slot {} was rejected!", $slot);
      }
   }

   private static final void subscribeToProgress$lambda$37(BikeFlashServiceImpl this$0, ErrorResult error) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (error != null) {
         LOGGER.error("Error uploading firmware!");
         this$0.dispatchErrorEvent();
      }
   }

   private static final void subscribeToProgress$lambda$38(BikeFlashServiceImpl this$0, BikeFlashStateMachineEvent $onDone, Boolean completed) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($onDone, "$onDone");
      Intrinsics.checkNotNullExpressionValue(completed, "completed");
      if (completed) {
         this$0.dispatchEvent($onDone);
      }
   }

   private static final void subscribeToProgress$lambda$39(BikeFlashServiceImpl this$0, double $lowProgress, double $highProgress, double d) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.setProgress(Companion.interpolate($lowProgress, $highProgress, d));
   }

   private static final boolean uploadManifest$lambda$40(DownloadRequestReturn status) {
      boolean var10000;
      if (status == DownloadRequestReturn.NOT_ACCEPTED) {
         var10000 = false;
      } else {
         LOGGER.info("Manifest uploaded: {}", status);
         var10000 = true;
      }

      return var10000;
   }

   private static final ErrorResult uploadManifest$lambda$41(DownloadRequestReturn status) {
      LOGGER.error("Uploading manifest failed: {}", status);
      return new ErrorMessage("Uploading manifest failed: " + status);
   }

   private static final Pair uploadFirmwares$lambda$45$lambda$44$lambda$43(Resource $resource, Flow it) {
      return TuplesKt.to($resource.getId(), it);
   }

   private static final Either uploadFirmwares$lambda$45$lambda$44(BikeFlashServiceImpl this$0, Resource $resource) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      LbtpAdapter var10000 = this$0.lbtpAdapter;
      Intrinsics.checkNotNullExpressionValue($resource, "resource");
      return var10000.resourceShouldBePulled($resource).mapRight(lp$0 -> BikeFlashServiceImpl.uploadFirmwares$lambda$45$lambda$44$lambda$43($resource, lp$0));
   }

   private static final Supplier uploadFirmwares$lambda$45(BikeFlashServiceImpl this$0, Resource resource) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return () -> BikeFlashServiceImpl.uploadFirmwares$lambda$45$lambda$44(this$0, resource);
   }

   private static final void uploadFirmwares$lambda$47(
      BikeFlashServiceImpl this$0, Job $uploadListener, double $progressUploadStarted, Double $highProgress, List fileStates
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($uploadListener, "$uploadListener");
      Intrinsics.checkNotNullExpressionValue(fileStates, "fileStates");
      Intrinsics.checkNotNullExpressionValue($highProgress, "highProgress");
      this$0.setupLbtpStatusSubscriptions($uploadListener, fileStates, $progressUploadStarted, $highProgress);
   }

   private static final void uploadFirmwares$lambda$48(BikeFlashServiceImpl this$0, ErrorResult it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.dispatchErrorEvent();
   }

   private static final void uploadFirmwares$lambda$49(BikeFlashServiceImpl this$0, double $progressUploadStarted, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.setProgress($progressUploadStarted);
      this$0.dispatchEvent(BikeFlashStateMachineEvent.FIRMWARE_UPLOAD_WAS_STARTED);
   }

   private static final boolean createConfigurationContainers$lambda$50(Set $componentsWithCcfs, Bes3Component o) {
      Intrinsics.checkNotNullParameter($componentsWithCcfs, "$componentsWithCcfs");
      return $componentsWithCcfs.contains(o);
   }

   private static final Either createConfigurationContainers$lambda$52$lambda$51(
      BikeFlashServiceImpl this$0, CompleteConfiguration $config, IdentificationData identificationData
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($config, "$config");
      ConfigurationContainerService var10000 = this$0.configurationContainerService;
      Intrinsics.checkNotNullExpressionValue(identificationData, "identificationData");
      return var10000.buildConfigurationContainer(identificationData, $config);
   }

   private static final Either createConfigurationContainers$lambda$52(BikeFlashServiceImpl this$0, CompleteConfiguration $config, Bes3Component component) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($config, "$config");
      Bes3BaseBikeInformationService var10000 = this$0.bike;
      Intrinsics.checkNotNullExpressionValue(component, "component");
      Bes3ComponentAdapter adapter = var10000.getAdapter(component);
      return ((Either) Either.right(component)).and(adapter.getIdentificationData().andThen(lp$0 -> BikeFlashServiceImpl.createConfigurationContainers$lambda$52$lambda$51(this$0, $config, (com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData)lp$0)));
   }

   private static final Map createConfigurationContainers$lambda$53(Stream it) {
      List var10000 = it.toList();
      Intrinsics.checkNotNullExpressionValue(var10000, "it.toList()");
      return MapsKt.toMap(var10000);
   }

   private static final void onDownloadConfigurationContainerComplete$lambda$56(SubscribableProgress $progress, ErrorResult e) {
      Intrinsics.checkNotNullParameter($progress, "$progress");
      EitherUtils.log(LOGGER, e, "Error updating data point ConfigurationContainerDownloadsFinished");
      $progress.setAbortedReason(e);
   }

   private static final void onDownloadConfigurationContainerComplete$lambda$57(BikeFlashServiceImpl this$0, SubscribableProgress $progress, DownloadStatus it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($progress, "$progress");
      FlowKt.launchIn(
         FlowKt.takeWhile(
            this$0.brc.getConfigurationContainerDownloadsFinished(), new BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$3$1($progress, null)
         ),
         this$0.getScope()
      );
   }

   private static final void switchState$lambda$60(String $errorMessage, BikeFlashServiceImpl this$0, ErrorResult e) {
      Intrinsics.checkNotNullParameter($errorMessage, "$errorMessage");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(e, "e");
      EitherUtils.log(LOGGER, e, $errorMessage);
      this$0.dispatchErrorEvent();
   }

   private static final void switchState$lambda$61(BikeFlashServiceImpl this$0, BikeFlashStateMachineEvent $target, Object it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($target, "$target");
      this$0.dispatchEvent($target);
   }

   // Original: public static final access$getLOGGER$cp() – in Java nicht möglich (verdeckt static final aus AbstractService)
   public static final Logger access$getLOGGER$cp$BikeFlashServiceImpl() {
      return LOGGER;
   }

   public static final void access$handleBikeConnectedState(BikeFlashServiceImpl $this, boolean brcConnectedInApplication) {
      $this.handleBikeConnectedState(brcConnectedInApplication);
   }

   public static final void access$dispatchErrorEvent(BikeFlashServiceImpl $this) {
      $this.dispatchErrorEvent();
   }

   public static final void access$dispatchEvent(BikeFlashServiceImpl $this, BikeFlashStateMachineEvent event) {
      $this.dispatchEvent(event);
   }

   public static final void access$switchState(BikeFlashServiceImpl $this, Either result, String errorMessage, BikeFlashStateMachineEvent target) {
      $this.switchState(result, errorMessage, target);
   }

   public static final Bes3BrcAdapter access$getBrc$p(BikeFlashServiceImpl $this) {
      return $this.brc;
   }

   public static final Object access$getMissingSoftwareInstallationPreconditions(BikeFlashServiceImpl $this, Continuation $completion) {
      return $this.getMissingSoftwareInstallationPreconditions($completion);
   }

   public static final Object access$partitionAndBackupCcf(
      BikeFlashServiceImpl $this, int maxSlots, byte[] ccf, int offset, int slotCounter, Continuation $completion
   ) {
      return $this.partitionAndBackupCcf(maxSlots, ccf, offset, slotCounter, $completion);
   }

   public static final Set access$getConnectedComponentsAtStart$p(BikeFlashServiceImpl $this) {
      return $this.connectedComponentsAtStart;
   }

   public static final Set access$getConnectedComponentsAtStart(BikeFlashServiceImpl $this) {
      return $this.getConnectedComponentsAtStart();
   }

   public static final boolean access$softwareInstallationPreconditionsMet(BikeFlashServiceImpl $this, Set preconditions) {
      return $this.softwareInstallationPreconditionsMet(preconditions);
   }

   public static final Object access$uploadManifest(BikeFlashServiceImpl $this, Resource manifest, Continuation $completion) {
      return $this.uploadManifest(manifest, $completion);
   }

   public static final Object access$uploadFirmwares(
      BikeFlashServiceImpl $this, Resource manifest, Set resourcesInManifestForProgressReporting, Continuation $completion
   ) {
      return $this.uploadFirmwares(manifest, resourcesInManifestForProgressReporting, $completion);
   }

   public static final Object access$uploadConfigurationContainer(BikeFlashServiceImpl $this, Resource configurationContainerResource, Continuation $completion) {
      return $this.uploadConfigurationContainer(configurationContainerResource, $completion);
   }

   public static final Double access$getProgress(BikeFlashServiceImpl $this) {
      return $this.getProgress();
   }

   public static final void access$subscribeToProgress(
      BikeFlashServiceImpl $this, SubscribableProgress p, double lowProgress, double highProgress, BikeFlashStateMachineEvent onDone
   ) {
      $this.subscribeToProgress(p, lowProgress, highProgress, onDone);
   }

   public static final Object access$onDownloadConfigurationContainerComplete(
      BikeFlashServiceImpl $this, SubscribableProgress progress, DownloadRequestReturn success, Continuation $completion
   ) {
      return $this.onDownloadConfigurationContainerComplete(progress, success, $completion);
   }

   public static final Object access$sendUpdateFirmwareCommand(BikeFlashServiceImpl $this, boolean forceUpdate, Continuation $completion) {
      return $this.sendUpdateFirmwareCommand(forceUpdate, $completion);
   }

   public static final BikeFlashStateMachineEvent access$onUpdateFirmwareCommandComplete(BikeFlashServiceImpl $this, InstallSoftwareUpdateReturn successState) {
      return $this.onUpdateFirmwareCommandComplete(successState);
   }

   public static final SystemStateService access$getSystemStateService$p(BikeFlashServiceImpl $this) {
      return $this.systemStateService;
   }

   public static final void access$bumpProgress(BikeFlashServiceImpl $this, double partialProgress) {
      $this.bumpProgress(partialProgress);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\rJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\f\u0010\u0015\u001a\u00020\u0016*\u00020\u0017H\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikeflash/impl/BikeFlashServiceImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "getBlacklistedComponents",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component;",
            "bikeProductionData",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/BikeProductionData;",
            "getCoreComponentsToConfigure",
            "interpolate",
            "",
            "low",
            "high",
            "fraction",
            "logUpdateStatus",
            "",
            "status",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
            "toIssueRole",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
            "Lcom/bosch/ebike/diagnostic/domain/systemstate/context/Context;",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final IssueRole toIssueRole(Context $this$toIssueRole) {
         return switch (WhenMappings.$EnumSwitchMapping$0[$this$toIssueRole.ordinal()]) {
            case 1 -> IssueRole.IBD;
            case 2 -> IssueRole.OEM;
            case 3 -> IssueRole.SP;
            case 4 -> IssueRole.IBD;
            default -> throw new NoWhenBranchMatchedException();
         };
      }

      private final void logUpdateStatus(Bes3BikeUpdateProgress status) {
         BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Update status: {} / {}", status.getOverallState(), status.getOverallProgress());
         Bes3BikeUpdateComponentProgress brcState = status.get(Bes3Component.RemoteControl.INSTANCE);
         Bes3BikeUpdateComponentProgress bhuState = status.get(Bes3Component.Display.INSTANCE);
         Bes3BikeUpdateComponentProgress bduState = status.get(Bes3Component.Motor.INSTANCE);
         Bes3BikeUpdateComponentProgress bbpState = status.get(Bes3Component.BatteryOne.INSTANCE);
         Bes3BikeUpdateComponentProgress bbp2State = status.get(Bes3Component.BatteryTwo.INSTANCE);
         Bes3BikeUpdateComponentProgress basState = status.get(Bes3Component.AntiLockBrakeSystem.INSTANCE);
         Bes3BikeUpdateComponentProgress bcmState = status.get(Bes3Component.ConnectModule.INSTANCE);
         Logger var10000 = BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl();
         Object[] var9 = new Object[]{
            brcState != null ? brcState.getState() : null,
            brcState != null ? brcState.getStep() : null,
            brcState,
            bhuState != null ? bhuState.getState() : null,
            bhuState != null ? bhuState.getStep() : null,
            bhuState != null ? bhuState.getErrorMessage() : null,
            bduState != null ? bduState.getState() : null,
            bduState != null ? bduState.getStep() : null,
            bduState != null ? bduState.getErrorMessage() : null,
            bbpState != null ? bbpState.getState() : null,
            bbpState != null ? bbpState.getStep() : null,
            bbpState != null ? bbpState.getErrorMessage() : null,
            bbp2State != null ? bbp2State.getState() : null,
            bbp2State != null ? bbp2State.getStep() : null,
            bbp2State != null ? bbp2State.getErrorMessage() : null,
            basState != null ? basState.getState() : null,
            basState != null ? basState.getStep() : null,
            basState != null ? basState.getErrorMessage() : null,
            bcmState != null ? bcmState.getState() : null,
            bcmState != null ? bcmState.getStep() : null,
            bcmState != null ? bcmState.getErrorMessage() : null
         };
         var10000.info("BRC: {}: {}, {} | BHU: {}: {}, {} | BDU: {}: {}, {} | BBP: {}: {}, {} | BBP2: {}: {}, {} | BAS: {}: {}, {} | BCM: {}: {}, {}", var9);
      }

      public final double interpolate(double low, double high, double fraction) {
         return low + fraction * (high - low);
      }

      private final Set<Bes3Component> getCoreComponentsToConfigure() {
         return SetsKt.setOf(Bes3Component.Motor.INSTANCE);
      }

      private final Set<Bes3Component> getCoreComponentsToConfigure(BikeProductionData bikeProductionData) {
         Set result = this.getCoreComponentsToConfigure();
         return Intrinsics.areEqual(true, bikeProductionData.getConfigurationData().getAbsBuiltIn())
            ? SetsKt.plus(result, Bes3Component.AntiLockBrakeSystem.INSTANCE)
            : result;
      }

      private final Set<Bes3Component> getBlacklistedComponents(BikeProductionData bikeProductionData) {
         return Intrinsics.areEqual(false, bikeProductionData.getConfigurationData().getAbsBuiltIn())
            ? SetsKt.setOf(Bes3Component.AntiLockBrakeSystem.INSTANCE)
            : SetsKt.emptySet();
      }

      public static final Set access$getCoreComponentsToConfigure(BikeFlashServiceImpl.Companion $this) {
         return $this.getCoreComponentsToConfigure();
      }

      public static final void access$logUpdateStatus(BikeFlashServiceImpl.Companion $this, Bes3BikeUpdateProgress status) {
         $this.logUpdateStatus(status);
      }

      public static final Set access$getCoreComponentsToConfigure(BikeFlashServiceImpl.Companion $this, BikeProductionData bikeProductionData) {
         return $this.getCoreComponentsToConfigure(bikeProductionData);
      }

      public static final Set access$getBlacklistedComponents(BikeFlashServiceImpl.Companion $this, BikeProductionData bikeProductionData) {
         return $this.getBlacklistedComponents(bikeProductionData);
      }

      public static final IssueRole access$toIssueRole(BikeFlashServiceImpl.Companion $this, Context $receiver) {
         return $this.toIssueRole($receiver);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] var0 = new int[com.bosch.ebike.diagnostic.domain.systemstate.context.Context.values().length];
            var0[com.bosch.ebike.diagnostic.domain.systemstate.context.Context.IBD.ordinal()] = 1;
            var0[com.bosch.ebike.diagnostic.domain.systemstate.context.Context.OEM.ordinal()] = 2;
            var0[com.bosch.ebike.diagnostic.domain.systemstate.context.Context.SP.ordinal()] = 3;
            var0[com.bosch.ebike.diagnostic.domain.systemstate.context.Context.UNKNOWN.ordinal()] = 4;
            $EnumSwitchMapping$0 = var0;
         }
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 880,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$applyFirmwaresAction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class applyFirmwaresAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      Object L$0;
      int label;
      final BikeFlashServiceImpl this$0;

      applyFirmwaresAction$1(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         BikeFlashServiceImpl var2;
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var2 = this.this$0;
               BikeFlashServiceImpl var4 = this.this$0;
               BikeFlashData var10001 = this.this$0.getParticipantData().getBikeFlashData();
               Intrinsics.checkNotNull(var10001);
               boolean var5 = var10001.getFlags().getForceFlash();
               Continuation var10002 = this;
               this.L$0 = var2;
               this.label = 1;
               var10000 = BikeFlashServiceImpl.access$sendUpdateFirmwareCommand(var4, var5, var10002);
               if (var10000 == var3) {
                  return var3;
               }
               break;
            case 1:
               var2 = (BikeFlashServiceImpl)this.L$0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Object var6 = ((Either)var10000)
            .mapRight(lp$0 -> BikeFlashServiceImpl.applyFirmwaresAction$1.invokeSuspend$lambda$0(this.this$0, (com.bosch.ebike.diagnostic.service.bes3.bike.data.InstallSoftwareUpdateReturn)lp$0))
            .observeLeft(EitherUtils.log(BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl()))
            .orElse(BikeFlashStateMachineEvent.ERROR_SUB1);
         Intrinsics.checkNotNullExpressionValue(var6, "sendUpdateFirmwareComman\u2026eMachineEvent.ERROR_SUB1)");
         BikeFlashServiceImpl.access$dispatchEvent(var2, (BikeFlashStateMachineEvent)var6);
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.applyFirmwaresAction$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.applyFirmwaresAction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final BikeFlashStateMachineEvent invokeSuspend$lambda$0(BikeFlashServiceImpl this$0, InstallSoftwareUpdateReturn successState) {
         Intrinsics.checkNotNullExpressionValue(successState, "successState");
         return BikeFlashServiceImpl.access$onUpdateFirmwareCommandComplete(this$0, successState);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 535,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$backupBduConfigAction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class backupBduConfigAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BikeFlashServiceImpl this$0;
      final byte[] $ccf;

      backupBduConfigAction$1(BikeFlashServiceImpl $receiver, byte[] $ccf, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$ccf = $ccf;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeFlashServiceImpl var10000 = this.this$0;
               byte[] var10001 = this.$ccf;
               Continuation var10002 = this;
               this.label = 1;
               if (var10000.partitionAndBackupCcf$eds_domain_bes3(var10001, var10002) == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.backupBduConfigAction$1(this.this$0, this.$ccf, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.backupBduConfigAction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 625,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$checkPreconditionsAction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class checkPreconditionsAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BikeFlashServiceImpl this$0;

      checkPreconditionsAction$1(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var17 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Checking preconditions...");
               BikeFlashData eventData = this.this$0.getParticipantData().getBikeFlashData();
               Intrinsics.checkNotNull(eventData);
               if (!eventData.getFlags().getCheckPreconditions()) {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Checking preconditions skipped due to flags.");
                  BikeFlashServiceImpl.access$dispatchEvent(this.this$0, BikeFlashStateMachineEvent.INSTALLATION_PRECONDITIONS_OK);
                  return Unit.INSTANCE;
               }

               BikeFlashServiceImpl var19 = this.this$0;
               Continuation var10001 = this;
               this.label = 1;
               var10000 = BikeFlashServiceImpl.access$getMissingSoftwareInstallationPreconditions(var19, var10001);
               if (var10000 == var17) {
                  return var17;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either preconditionsOrError = (Either)var10000;
         var10000 = preconditionsOrError.mapRight(lp$0 -> BikeFlashServiceImpl.checkPreconditionsAction$1.invokeSuspend$lambda$0(this.this$0, (java.util.Set)lp$0)).orElse(Boxing.boxBoolean(false));
         Intrinsics.checkNotNullExpressionValue(var10000, "preconditionsOrError\n   \u2026\n          .orElse(false)");
         if ((Boolean)var10000) {
            Set disconnectedComponents = SetsKt.minus(
               BikeFlashServiceImpl.access$getConnectedComponentsAtStart$p(this.this$0), BikeFlashServiceImpl.access$getConnectedComponentsAtStart(this.this$0)
            );
            if (!disconnectedComponents.isEmpty()) {
               BikeFlashParticipantData var21 = this.this$0.getParticipantData();
               Iterable $this$map$iv = disconnectedComponents;
               BikeFlashParticipantData var14 = var21;
               int $i$f$map = 0;
               Iterable $this$mapTo$iv$iv = $this$map$iv;
               var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
               int $i$f$mapTo = 0;

               for (Object item$iv$iv : $this$mapTo$iv$iv) {
                  Bes3Component p0 = (Bes3Component)item$iv$iv;
                  Collection var15 = destination$iv$iv;
                  int $i$a$$map$BikeFlashServiceImpl$checkPreconditionsAction$1$2 = 0;
                  var15.add(new IbdUpdateComponentIdBes3(p0));
               }

               Set var16 = CollectionsKt.toSet((Iterable & List)destination$iv$iv);
               var14.setLastError(new BikeFlashErrors.ComponentDisconnected(var16));
               BikeFlashServiceImpl.access$dispatchErrorEvent(this.this$0);
            } else {
               BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Precondition check: fulfilled");
               BikeFlashServiceImpl.access$dispatchEvent(this.this$0, BikeFlashStateMachineEvent.INSTALLATION_PRECONDITIONS_OK);
            }
         } else {
            Set preconditions = (Set)preconditionsOrError.orElse(SetsKt.emptySet());
            BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().error("Software installation preconditions not fulfilled: {}", preconditions);
            if (preconditions.contains(Precondition.BBP1_SOC)) {
               this.this$0.getParticipantData().setLastError(BikeFlashErrors.LowBbp1Charge.INSTANCE);
            } else if (preconditions.contains(Precondition.BBP2_SOC)) {
               this.this$0.getParticipantData().setLastError(BikeFlashErrors.LowBbp2Charge.INSTANCE);
            } else if (preconditions.contains(Precondition.BRC_SOC)) {
               this.this$0.getParticipantData().setLastError(BikeFlashErrors.LowBrcCharge.INSTANCE);
            }

            BikeFlashServiceImpl.access$dispatchErrorEvent(this.this$0);
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.checkPreconditionsAction$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.checkPreconditionsAction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final Boolean invokeSuspend$lambda$0(BikeFlashServiceImpl this$0, Set preconditions) {
         Intrinsics.checkNotNullExpressionValue(preconditions, "preconditions");
         return BikeFlashServiceImpl.access$softwareInstallationPreconditionsMet(this$0, preconditions);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {892, 894},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$delayedShutdownAfterSuccessfulUpdateAction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class delayedShutdownAfterSuccessfulUpdateAction$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BikeFlashServiceImpl this$0;

      delayedShutdownAfterSuccessfulUpdateAction$1(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var10000;
         label28: {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  long var7;
                  label24: {
                     ResultKt.throwOnFailure($result);
                     BikeFlashData bikeFlashData = this.this$0.getParticipantData().getBikeFlashData();
                     if (bikeFlashData != null) {
                        BikeFlashFlags var6 = bikeFlashData.getFlags();
                        if (var6 != null) {
                           var7 = var6.getShutdownWaitTimeMs();
                           break label24;
                        }
                     }

                     var7 = Setting.OemFlashSuccessBikeShutdownWaitMs.getDefaultValue().longValue();
                  }

                  long shutdownWaitTimeMs = var7;
                  Continuation var10001 = this;
                  this.label = 1;
                  if (DelayKt.delay(shutdownWaitTimeMs, var10001) == var5) {
                     return var5;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  ResultKt.throwOnFailure($result);
                  var10000 = $result;
                  break label28;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Bes3BrcAdapter var8 = BikeFlashServiceImpl.access$getBrc$p(this.this$0);
            SoftwareUpdateFinalAction var10002 = SoftwareUpdateFinalAction.SHUTDOWN_SYSTEM;
            Continuation var10004 = this;
            this.label = 2;
            var10000 = Bes3BrcAdapter.DefaultImpls.overwriteSoftwareUpdateFinalizeBehaviour$default(var8, 1, var10002, false, var10004, 4, null);
            if (var10000 == var5) {
               return var5;
            }
         }

         ((Either)var10000)
            .guard(
               lp$0 -> BikeFlashServiceImpl.delayedShutdownAfterSuccessfulUpdateAction$1.invokeSuspend$lambda$0((Boolean)lp$0),
               lp$0 -> BikeFlashServiceImpl.delayedShutdownAfterSuccessfulUpdateAction$1.invokeSuspend$lambda$1((Boolean)lp$0)
            )
            .discard()
            .handle(
               EitherUtils.log(BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl(), "Error shutting down bike"),
               lp$0 -> BikeFlashServiceImpl.delayedShutdownAfterSuccessfulUpdateAction$1.invokeSuspend$lambda$2((kotlin.Unit)lp$0)
            );
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.delayedShutdownAfterSuccessfulUpdateAction$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.delayedShutdownAfterSuccessfulUpdateAction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final boolean invokeSuspend$lambda$0(Boolean it) {
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return it;
      }

      private static final ErrorResult invokeSuspend$lambda$1(Boolean it) {
         return new ErrorMessage("shutting down bike command was rejected");
      }

      private static final void invokeSuspend$lambda$2(Unit it) {
         BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Bike is shutting down.");
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<EConnectedState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BikeFlashServiceImpl this$0;

      doInit$1(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               EConnectedState it = (EConnectedState)this.L$0;
               BikeFlashServiceImpl.access$handleBikeConnectedState(this.this$0, it == EConnectedState.APPLICATION);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeFlashServiceImpl.doInit$1 var3 = new BikeFlashServiceImpl.doInit$1(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "updateStatus", "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;"}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<Bes3BikeUpdateProgress, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BikeFlashServiceImpl this$0;

      doInit$2(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes3BikeUpdateProgress updateStatus = (Bes3BikeUpdateProgress)this.L$0;
               if (updateStatus != null && updateStatus.getOverallState() == Bes3OverallUpdateState.SYSTEM_UPDATE_FINISHED_ERROR) {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().error("Error in update: {}", updateStatus);
                  BikeFlashServiceImpl.access$dispatchErrorEvent(this.this$0);
               } else {
                  this.this$0.getParticipantData().setUpdateStatus(updateStatus);
                  BikeFlashServiceImpl.access$dispatchEvent(this.this$0, BikeFlashStateMachineEvent.COMPONENT_UPDATE_PROGRESS);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeFlashServiceImpl.doInit$2 var3 = new BikeFlashServiceImpl.doInit$2(this.this$0, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable Bes3BikeUpdateProgress p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "refreshFinished", ""}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<Object, Object, Object> {
      int label;
      boolean Z$0;
      final BikeFlashServiceImpl this$0;

      doInit$3(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               boolean refreshFinished = this.Z$0;
               if (refreshFinished) {
                  BikeFlashServiceImpl.access$dispatchEvent(this.this$0, BikeFlashStateMachineEvent.BRC_PRECONDITIONS_UPDATE_DONE);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeFlashServiceImpl.doInit$3 var3 = new BikeFlashServiceImpl.doInit$3(this.this$0, $completion);
         var3.Z$0 = (Boolean)value;
         return var3;
      }

      @Nullable
      public final Object invoke(boolean p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1, java.lang.Object p2) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue(), ((kotlin.coroutines.Continuation)p2));
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 834,
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "progress"},
      m = "onDownloadConfigurationContainerComplete",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class onDownloadConfigurationContainerComplete$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final BikeFlashServiceImpl this$0;
      int label;

      onDownloadConfigurationContainerComplete$1(BikeFlashServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BikeFlashServiceImpl.access$onDownloadConfigurationContainerComplete(this.this$0, null, null, this);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$onDownloadConfigurationContainerComplete$3$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "finished", "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadStatus;"}
   )
   static final class onDownloadConfigurationContainerComplete$3$1
      extends SuspendLambda
      implements Function2<DownloadStatus, Continuation<? super Boolean>, Object> {
      int label;
      Object L$0;
      final SubscribableProgress $progress;

      onDownloadConfigurationContainerComplete$3$1(SubscribableProgress $progress, Continuation $completion) {
         super(2, $completion);
         this.$progress = $progress;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DownloadStatus finished = (DownloadStatus)this.L$0;
               boolean var10000;
               if (finished == DownloadStatus.LAST_DOWNLOAD_SUCCESSFUL) {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("bikeProduction download finished");
                  this.$progress.setCompleted(true);
                  var10000 = false;
               } else if (finished != null && finished != DownloadStatus.DOWNLOADS_PENDING) {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("bikeProduction download failed: {}", finished);
                  this.$progress.abort();
                  var10000 = false;
               } else {
                  var10000 = true;
               }

               return Boxing.boxBoolean(var10000);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$3$1 var3 = new BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$3$1(
            this.$progress, $completion
         );
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable DownloadStatus p1, @Nullable Continuation<? super Boolean> p2) {
         return ((BikeFlashServiceImpl.onDownloadConfigurationContainerComplete$3$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 591,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$optionallyDeleteIssuesAction$2$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class optionallyDeleteIssuesAction$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final List<Deferred<Either<ErrorResult, Unit>>> $futures;
      final BikeFlashServiceImpl this$0;

      optionallyDeleteIssuesAction$2$1(List $futures, BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.$futures = $futures;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = this.$futures;
               Continuation var10001 = this;
               this.label = 1;
               // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird erst NACH dem
               // Vergleich mit COROUTINE_SUSPENDED gecastet. Original:
               // 52: invokestatic AwaitKt.awaitAll; 55: dup; 56: aload 8; 58: if_acmpne 69;
               // 61: aload 8; 63: areturn; 64: (Resume) aload 1; 68: aload 1;
               // 69: checkcast Iterable - der Cast liegt also NACH dem Vergleich. Ein Cast vor dem
               // Vergleich wuerde beim echten Suspend eine ClassCastException (CoroutineSingletons) ausloesen.
               var10000 = AwaitKt.awaitAll((Collection)var10000, var10001);
               if (var10000 == var8) {
                  return var8;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Iterable $this$forEach$iv = (Iterable)var10000;
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            Either it = (Either)element$iv;
            int $i$a$$forEach$BikeFlashServiceImpl$optionallyDeleteIssuesAction$2$1$1 = 0;
            it.handleLeft(EitherUtils.log(BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl(), "Error deleting issues for a component"));
         }

         BikeFlashServiceImpl.access$dispatchEvent(this.this$0, BikeFlashStateMachineEvent.ISSUES_DELETED_OR_SKIPPED);
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.optionallyDeleteIssuesAction$2$1(this.$futures, this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.optionallyDeleteIssuesAction$2$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 587,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$optionallyDeleteIssuesAction$2$futures$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lkotlinx/coroutines/CoroutineScope;"
      }
   )
   static final class optionallyDeleteIssuesAction$2$futures$1$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Either<ErrorResult, Unit>>, Object> {
      int label;
      final Bes3ComponentAdapter $it;
      final BikeFlashServiceImpl this$0;

      optionallyDeleteIssuesAction$2$futures$1$1(Bes3ComponentAdapter $it, BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.$it = $it;
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               var10000 = this.$it;
               IssueRole var10001 = BikeFlashServiceImpl.Companion.access$toIssueRole(
                  BikeFlashServiceImpl.Companion, BikeFlashServiceImpl.access$getSystemStateService$p(this.this$0).getCurrentContext().getValue()
               );
               Continuation var10002 = this;
               this.label = 1;
               var10000 = this.$it.deleteAllIssues(var10001, var10002);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return var10000;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.optionallyDeleteIssuesAction$2$futures$1$1(this.$it, this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Either<ErrorResult, Unit>> p2) {
         return ((BikeFlashServiceImpl.optionallyDeleteIssuesAction$2$futures$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {549, 555, 558},
      i = {0, 0, 0, 0, 0, 2, 2, 2},
      s = {"L$0", "L$1", "I$0", "I$1", "I$2", "L$0", "L$1", "I$0"},
      n = {"this", "ccf", "maxSlots", "offset", "slotCounter", "this", "destination$iv$iv", "slot"},
      m = "partitionAndBackupCcf",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class partitionAndBackupCcf$2 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      int I$0;
      int I$1;
      int I$2;
      Object result;
      final BikeFlashServiceImpl this$0;
      int label;

      partitionAndBackupCcf$2(BikeFlashServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BikeFlashServiceImpl.access$partitionAndBackupCcf(this.this$0, 0, null, 0, 0, this);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 606,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$refreshSoftwareInstallationComponentInformationAction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class refreshSoftwareInstallationComponentInformationAction$1
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BikeFlashServiceImpl this$0;

      refreshSoftwareInstallationComponentInformationAction$1(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("refreshSoftwareInstallationComponentInformation");
               Bes3BrcAdapter var3 = BikeFlashServiceImpl.access$getBrc$p(this.this$0);
               Continuation var10002 = this;
               this.label = 1;
               var10000 = Bes3BrcAdapter.DefaultImpls.refreshSoftwareInstallationComponentInformation$default(var3, false, var10002, 1, null);
               if (var10000 == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         ((Either)var10000)
            .guard(
               lp$0 -> BikeFlashServiceImpl.refreshSoftwareInstallationComponentInformationAction$1.invokeSuspend$lambda$0((Boolean)lp$0),
               lp$0 -> BikeFlashServiceImpl.refreshSoftwareInstallationComponentInformationAction$1.invokeSuspend$lambda$1((Boolean)lp$0)
            )
            .handle(
               lp$0 -> BikeFlashServiceImpl.refreshSoftwareInstallationComponentInformationAction$1.invokeSuspend$lambda$2(this.this$0, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0),
               lp$0 -> BikeFlashServiceImpl.refreshSoftwareInstallationComponentInformationAction$1.invokeSuspend$lambda$3((Boolean)lp$0)
            );
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.refreshSoftwareInstallationComponentInformationAction$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.refreshSoftwareInstallationComponentInformationAction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final boolean invokeSuspend$lambda$0(Boolean it) {
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return it;
      }

      private static final ErrorResult invokeSuspend$lambda$1(Boolean it) {
         String msg = "RefreshSoftwareInstallationComponentInformation was not accepted (returned false)";
         return new ErrorMessage(msg);
      }

      private static final void invokeSuspend$lambda$2(BikeFlashServiceImpl this$0, ErrorResult e) {
         EitherUtils.log(BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl(), e);
         BikeFlashServiceImpl.access$dispatchErrorEvent(this$0);
      }

      private static final void invokeSuspend$lambda$3(Boolean it) {
         BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("refreshSoftwareInstallationComponentInformation triggered");
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {518, 519},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"msg", "msg"},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$resetDownloadsAction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class resetDownloadsAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      Object L$0;
      Object L$1;
      int label;
      final BikeFlashServiceImpl this$0;

      resetDownloadsAction$1(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         String msg;
         BikeFlashServiceImpl var16;
         Either var20;
         Object var10000;
         label30: {
            BikeFlashServiceImpl var9;
            label33: {
               Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               Object var14;
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     msg = "Couldn't reset downloads on BRC";
                     BikeFlashData eventData = this.this$0.getParticipantData().getBikeFlashData();
                     Intrinsics.checkNotNull(eventData);
                     if (!eventData.getFlags().getDeleteFilesBeforeUpload()) {
                        BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Deleting existing files on BRC skipped due to flags.");
                        BikeFlashServiceImpl.access$dispatchEvent(this.this$0, BikeFlashStateMachineEvent.DOWNLOADS_RESET);
                        return Unit.INSTANCE;
                     }

                     var9 = this.this$0;
                     Bes3BrcAdapter var15 = BikeFlashServiceImpl.access$getBrc$p(this.this$0);
                     Continuation var10002 = this;
                     this.L$0 = msg;
                     this.L$1 = var9;
                     this.label = 1;
                     var14 = Bes3BrcAdapter.DefaultImpls.cancelSoftwareUpdateDownloads$default(var15, false, var10002, 1, null);
                     if (var14 == var10) {
                        return var10;
                     }
                     break;
                  case 1:
                     var9 = (BikeFlashServiceImpl)this.L$1;
                     msg = (String)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var14 = $result;
                     break;
                  case 2:
                     int $i$f$andThenKt = 0;
                     int $i$a$$andThenKt$BikeFlashServiceImpl$resetDownloadsAction$1$3 = 0;
                     var9 = (BikeFlashServiceImpl)this.L$1;
                     msg = (String)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break label33;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var16 = var9;
               var20 = ((Either)var14)
                  .guard(
                     lp$0 -> BikeFlashServiceImpl.resetDownloadsAction$1.invokeSuspend$lambda$0((Boolean)lp$0), lp$0 -> BikeFlashServiceImpl.resetDownloadsAction$1.invokeSuspend$lambda$1(msg, (Boolean)lp$0)
                  );
               Intrinsics.checkNotNullExpressionValue(var20, "brc.cancelSoftwareUpdate\u2026) { BikeFlashError(msg) }");
               Either $this$andThenKt$iv = var20;
               BikeFlashServiceImpl var6 = this.this$0;
               int $i$f$andThenKt = 0;
               if ($this$andThenKt$iv.isLeft()) {
                  var20 = $this$andThenKt$iv.coerceLeft();
                  Intrinsics.checkNotNullExpressionValue(var20, "{\n    this.coerceLeft()\n  }");
                  break label30;
               }

               Boolean var19 = (Boolean)$this$andThenKt$iv.getRight();
               var9 = var9;
               int $i$a$$andThenKt$BikeFlashServiceImpl$resetDownloadsAction$1$3 = 0;
               Bes3BrcAdapter var17 = BikeFlashServiceImpl.access$getBrc$p(var6);
               this.L$0 = msg;
               this.L$1 = var9;
               this.label = 2;
               var10000 = Bes3BrcAdapter.DefaultImpls.cancelConfigurationContainerDownloads$default(var17, false, this, 1, null);
               if (var10000 == var10) {
                  return var10;
               }
            }

            var20 = (Either)var10000;
            var16 = var9;
         }

         Either var4 = var20.guard(
            lp$0 -> BikeFlashServiceImpl.resetDownloadsAction$1.invokeSuspend$lambda$3((Boolean)lp$0), lp$0 -> BikeFlashServiceImpl.resetDownloadsAction$1.invokeSuspend$lambda$4(msg, (Boolean)lp$0)
         );
         Intrinsics.checkNotNullExpressionValue(var4, "brc.cancelSoftwareUpdate\u2026) { BikeFlashError(msg) }");
         BikeFlashServiceImpl.access$switchState(var16, var4, msg, BikeFlashStateMachineEvent.DOWNLOADS_RESET);
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.resetDownloadsAction$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.resetDownloadsAction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      private static final boolean invokeSuspend$lambda$0(Boolean it) {
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return it;
      }

      private static final ErrorResult invokeSuspend$lambda$1(String $msg, Boolean it) {
         return new BikeFlashErrors.BikeFlashError($msg);
      }

      private static final boolean invokeSuspend$lambda$3(Boolean it) {
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return it;
      }

      private static final ErrorResult invokeSuspend$lambda$4(String $msg, Boolean it) {
         return new BikeFlashErrors.BikeFlashError($msg);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 729,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$setupLbtpStatusSubscriptions$1$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class setupLbtpStatusSubscriptions$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final Flow<EResourcePullStatus> $it;
      final String $resourceId;
      final BikeFlashServiceImpl this$0;
      final double $progressPerFile;

      setupLbtpStatusSubscriptions$1$1(Flow $it, String $resourceId, BikeFlashServiceImpl $receiver, double $progressPerFile, Continuation $completion) {
         super(2, $completion);
         this.$it = $it;
         this.$resourceId = $resourceId;
         this.this$0 = $receiver;
         this.$progressPerFile = $progressPerFile;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Flow var10000 = FlowKt.takeWhile(
                  this.$it, new BikeFlashServiceImpl.setupLbtpStatusSubscriptions$1$1.$1(this.$resourceId, this.this$0, this.$progressPerFile, null)
               );
               Continuation var10001 = this;
               this.label = 1;
               if (FlowKt.collect(var10000, var10001) == var2) {
                  return var2;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.setupLbtpStatusSubscriptions$1$1(this.$it, this.$resourceId, this.this$0, this.$progressPerFile, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.setupLbtpStatusSubscriptions$1$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "BikeFlashServiceImpl.kt",
         l = {},
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$setupLbtpStatusSubscriptions$1$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
         d2 = {"<anonymous>", "", "status", "Lcom/bosch/ebike/diagnostic/domain/common/resource/api/EResourcePullStatus;"}
      )
      static final class $1 extends SuspendLambda implements Function2<EResourcePullStatus, Continuation<? super Boolean>, Object> {
         int label;
         Object L$0;
         final String $resourceId;
         final BikeFlashServiceImpl this$0;
         final double $progressPerFile;

         $1(String $resourceId, BikeFlashServiceImpl $receiver, double $progressPerFile, Continuation $completion) {
            super(2, $completion);
            this.$resourceId = $resourceId;
            this.this$0 = $receiver;
            this.$progressPerFile = $progressPerFile;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  EResourcePullStatus status = (EResourcePullStatus)this.L$0;
                  boolean var10000;
                  if (status.getErrorneous()) {
                     BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().error("Error uploading file {}: {}", this.$resourceId, status);
                     BikeFlashServiceImpl.access$dispatchErrorEvent(this.this$0);
                     var10000 = false;
                  } else if (status == EResourcePullStatus.SendComplete) {
                     BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Finished sending file {}", this.$resourceId);
                     BikeFlashServiceImpl.access$bumpProgress(this.this$0, this.$progressPerFile);
                     var10000 = false;
                  } else {
                     var10000 = true;
                  }

                  return Boxing.boxBoolean(var10000);
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         @NotNull
         @Override
         public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            BikeFlashServiceImpl.setupLbtpStatusSubscriptions$1$1.$1 var3 = new BikeFlashServiceImpl.setupLbtpStatusSubscriptions$1$1.$1(
               this.$resourceId, this.this$0, this.$progressPerFile, $completion
            );
            var3.L$0 = value;
            return var3;
         }

         @Nullable
         public final Object invoke(@NotNull EResourcePullStatus p1, @Nullable Continuation<? super Boolean> p2) {
            return ((BikeFlashServiceImpl.setupLbtpStatusSubscriptions$1$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$subscribeToUploadStates$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "downloadsFinishedStatus", "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadStatus;"}
   )
   static final class subscribeToUploadStates$1 extends SuspendLambda implements Function2<DownloadStatus, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final BikeFlashServiceImpl this$0;
      final Set<DownloadStatus> $neutralStates;

      subscribeToUploadStates$1(BikeFlashServiceImpl $receiver, Set $neutralStates, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$neutralStates = $neutralStates;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               DownloadStatus downloadsFinishedStatus = (DownloadStatus)this.L$0;
               if (DownloadStatus.LAST_DOWNLOAD_SUCCESSFUL == downloadsFinishedStatus) {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("finished uploading files");
                  BikeFlashServiceImpl.access$dispatchEvent(this.this$0, BikeFlashStateMachineEvent.FIRMWARE_UPLOAD_FINISHED);
               } else if (downloadsFinishedStatus != null && !this.$neutralStates.contains(downloadsFinishedStatus)) {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("error uploading files: {}", downloadsFinishedStatus);
                  if (DownloadStatus.RESOURCE_INVALID == downloadsFinishedStatus) {
                     this.this$0.getParticipantData().setLastError(BikeFlashErrors.ResourceInvalid.INSTANCE);
                  } else if (DownloadStatus.FILESYSTEM_ERROR == downloadsFinishedStatus) {
                     this.this$0.getParticipantData().setLastError(BikeFlashErrors.FilesystemError.INSTANCE);
                  } else if (DownloadStatus.FILESYSTEM_CORRUPTED == downloadsFinishedStatus) {
                     this.this$0.getParticipantData().setLastError(BikeFlashErrors.FilesystemCorrupted.INSTANCE);
                  } else if (DownloadStatus.LAST_DOWNLOAD_FAILED == downloadsFinishedStatus) {
                     this.this$0.getParticipantData().setLastError(BikeFlashErrors.LastDownloadFailed.INSTANCE);
                  }

                  BikeFlashServiceImpl.access$dispatchErrorEvent(this.this$0);
               } else {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Download status: {}", downloadsFinishedStatus);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         BikeFlashServiceImpl.subscribeToUploadStates$1 var3 = new BikeFlashServiceImpl.subscribeToUploadStates$1(this.this$0, this.$neutralStates, $completion);
         var3.L$0 = value;
         return var3;
      }

      @Nullable
      public final Object invoke(@Nullable DownloadStatus p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.subscribeToUploadStates$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = {815, 820},
      i = {0, 0, 1},
      s = {"L$0", "L$1", "L$0"},
      n = {"this", "progress", "progress"},
      m = "uploadConfigurationContainer",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class uploadConfigurationContainer$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final BikeFlashServiceImpl this$0;
      int label;

      uploadConfigurationContainer$1(BikeFlashServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BikeFlashServiceImpl.access$uploadConfigurationContainer(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 745,
      i = {0, 0},
      s = {"L$0", "D$0"},
      n = {"this", "progressUploadStarted"},
      m = "uploadFirmwares",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class uploadFirmwares$1 extends ContinuationImpl {
      Object L$0;
      double D$0;
      Object result;
      final BikeFlashServiceImpl this$0;
      int label;

      uploadFirmwares$1(BikeFlashServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BikeFlashServiceImpl.access$uploadFirmwares(this.this$0, null, null, this);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 756,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$uploadFirmwaresAction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class uploadFirmwaresAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final BikeFlashServiceImpl this$0;

      uploadFirmwaresAction$1(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               BikeFlashData data = this.this$0.getParticipantData().getBikeFlashData();
               Intrinsics.checkNotNull(data);
               Set firmwares = data.getResources();
               Resource manifest = data.getManifest();
               BikeFlashServiceImpl var10000 = this.this$0;
               Continuation var10003 = this;
               this.label = 1;
               if (BikeFlashServiceImpl.access$uploadFirmwares(var10000, manifest, firmwares, var10003) == var5) {
                  return var5;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.uploadFirmwaresAction$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.uploadFirmwaresAction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 672,
      i = {},
      s = {},
      n = {},
      m = "uploadManifest",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class uploadManifest$1 extends ContinuationImpl {
      Object result;
      final BikeFlashServiceImpl this$0;
      int label;

      uploadManifest$1(BikeFlashServiceImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return BikeFlashServiceImpl.access$uploadManifest(this.this$0, null, this);
      }
   }

   @DebugMetadata(
      f = "BikeFlashServiceImpl.kt",
      l = 799,
      i = 0,
      s = "D$0",
      n = "progressPerUpload",
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes3.bikeflash.impl.BikeFlashServiceImpl$uploadNextConfigurationContainerAction$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class uploadNextConfigurationContainerAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      double D$0;
      int label;
      final BikeFlashServiceImpl this$0;

      uploadNextConfigurationContainerAction$1(BikeFlashServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         double progressPerUpload;
         Object var10000;
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               List ccfs = this.this$0.getParticipantData().getConfigurationContainersBeingUploaded();
               if (ccfs == null) {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().error("Internal state machine error: ccfs null");
                  BikeFlashServiceImpl.access$dispatchErrorEvent(this.this$0);
                  return Unit.INSTANCE;
               }

               if (ccfs.isEmpty()) {
                  BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Done uploading CCFs");
                  BikeFlashServiceImpl.access$dispatchEvent(this.this$0, BikeFlashStateMachineEvent.CONFIGURATION_CONTAINERS_UPLOADED);
                  return Unit.INSTANCE;
               }

               Resource nextCcf = (Resource)ccfs.remove(0);
               Double offlineProgress = BikeFlashStateMachineState.COMPONENT_UPDATE_OFFLINE.getAbsoluteProgress();
               Double uploadAndSignProgress = BikeFlashStateMachineState.AFTER_PARALLEL_UPLOAD_AND_SIGNING_JOIN_STATE.getAbsoluteProgress();
               double var11 = offlineProgress;
               Intrinsics.checkNotNullExpressionValue(uploadAndSignProgress, "uploadAndSignProgress");
               progressPerUpload = (var11 - uploadAndSignProgress) / this.this$0.getParticipantData().getTotalNumberOfConfigurationContainers();
               BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().info("Uploading CCF: {}", nextCcf);
               BikeFlashServiceImpl var12 = this.this$0;
               Continuation var10002 = this;
               this.D$0 = progressPerUpload;
               this.label = 1;
               var10000 = BikeFlashServiceImpl.access$uploadConfigurationContainer(var12, nextCcf, var10002);
               if (var10000 == var10) {
                  return var10;
               }
               break;
            case 1:
               progressPerUpload = this.D$0;
               ResultKt.throwOnFailure($result);
               var10000 = $result;
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         SubscribableProgress containerProgress = (SubscribableProgress)var10000;
         Double currentProgress = BikeFlashServiceImpl.access$getProgress(this.this$0);
         if (currentProgress == null) {
            BikeFlashServiceImpl.access$getLOGGER$cp$BikeFlashServiceImpl().error("Fatal error in state machine logic: currentProgress was null!");
            BikeFlashServiceImpl.access$dispatchErrorEvent(this.this$0);
         } else {
            BikeFlashServiceImpl.access$subscribeToProgress(
               this.this$0,
               containerProgress,
               currentProgress,
               currentProgress + progressPerUpload,
               BikeFlashStateMachineEvent.CONFIGURATION_CONTAINER_UPLOAD_PROGRESS
            );
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new BikeFlashServiceImpl.uploadNextConfigurationContainerAction$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((BikeFlashServiceImpl.uploadNextConfigurationContainerAction$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[Bes3OverallUpdateState.values().length];
         var0[Bes3OverallUpdateState.SYSTEM_UPDATE_FINISHED_SUCCESSFULLY.ordinal()] = 1;
         var0[Bes3OverallUpdateState.SYSTEM_UPDATE_RUNNING.ordinal()] = 2;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
