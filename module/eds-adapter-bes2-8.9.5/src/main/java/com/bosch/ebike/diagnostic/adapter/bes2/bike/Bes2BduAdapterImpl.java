package com.bosch.ebike.diagnostic.adapter.bes2.bike;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2UdsComponentAdapter;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.base.UdsDataPointMapping;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewaySharedView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.service.bes2.Bes2BduAdapter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduAbsVariantData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightSwitching;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduRearWheelCircumferenceData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2LockStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HexFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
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
   d1 = "\u0000\u00ca\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00eb\u00012\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002\u00eb\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\n\u0010\u00d8\u0001\u001a\u00030\u00d9\u0001H\u0014J\u0014\u0010\u00da\u0001\u001a\u00030\u00d9\u0001H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00db\u0001J\u0014\u0010\u00dc\u0001\u001a\u00030\u00d9\u0001H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00db\u0001J\n\u0010\u00dd\u0001\u001a\u00030\u00d9\u0001H\u0002J\u0014\u0010\u00de\u0001\u001a\u00030\u00d9\u0001H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00db\u0001J\u0014\u0010\u00df\u0001\u001a\u00030\u00d9\u0001H\u0094@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00db\u0001J\n\u0010\u00e0\u0001\u001a\u00030\u00d9\u0001H\u0014J\n\u0010\u00e1\u0001\u001a\u00030\u00d9\u0001H\u0002J\n\u0010\u00e2\u0001\u001a\u00030\u00d9\u0001H\u0002J\u0015\u0010\u00e3\u0001\u001a\u00030\u00e4\u00012\t\u0010\u00e5\u0001\u001a\u0004\u0018\u00010\u000bH\u0014J\n\u0010\u00e6\u0001\u001a\u00030\u00d9\u0001H\u0016J\u0014\u0010\u00e7\u0001\u001a\u00030\u00d9\u0001H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00db\u0001J\n\u0010\u00e8\u0001\u001a\u00030\u00d9\u0001H\u0016J\n\u0010\u00e9\u0001\u001a\u00030\u00d9\u0001H\u0016J\n\u0010\u00ea\u0001\u001a\u00030\u00d9\u0001H\u0002R\u0016\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010<\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010F\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\bX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bY\u0010ZR\u001c\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\\\u0010ZR\u001c\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b^\u0010ZR\u001c\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b`\u0010ZR\u0014\u0010a\u001a\u00020\u0002X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\be\u0010ZR\u001c\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bg\u0010ZR\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bi\u0010ZR\u001c\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bk\u0010ZR\u001c\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160X8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bm\u0010ZR\u001f\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bo\u0010ZR\u001f\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bq\u0010ZR\u001f\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bs\u0010ZR\u001f\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bu\u0010ZR\u001f\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bw\u0010ZR\u001f\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\by\u0010ZR\u001f\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b{\u0010ZR\u001f\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b}\u0010ZR\u001f\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b\u007f\u0010ZR\u001e\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010ZR\u001e\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010ZR\u001e\u0010\u0084\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010ZR\u001e\u0010\u0086\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010ZR\u001e\u0010\u0088\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010ZR\u001e\u0010\u008a\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u008b\u0001\u0010ZR\u001e\u0010\u008c\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010ZR\u001e\u0010\u008e\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010ZR\u001e\u0010\u0090\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010ZR\u001e\u0010\u0092\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010ZR\u001b\u0010\u0094\u0001\u001a\u000e\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0096\u00010\u0095\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010\u0097\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010ZR\u001e\u0010\u0099\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010ZR\u001e\u0010\u009b\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010ZR\u001e\u0010\u009d\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010ZR\u001e\u0010\u009f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001030X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00a0\u0001\u0010ZR\u001e\u0010\u00a1\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00a2\u0001\u0010ZR\u001e\u0010\u00a3\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00a4\u0001\u0010ZR\u001e\u0010\u00a5\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00a6\u0001\u0010ZR\u001e\u0010\u00a7\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00a8\u0001\u0010ZR\u001e\u0010\u00a9\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00aa\u0001\u0010ZR\u001e\u0010\u00ab\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00ac\u0001\u0010ZR\u001e\u0010\u00ad\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00ae\u0001\u0010ZR\u001e\u0010\u00af\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010>0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00b0\u0001\u0010ZR\u001e\u0010\u00b1\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00b2\u0001\u0010ZR\u001e\u0010\u00b3\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00b4\u0001\u0010ZR\u001e\u0010\u00b5\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00b6\u0001\u0010ZR\u001e\u0010\u00b7\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00b8\u0001\u0010ZR\u001e\u0010\u00b9\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010D0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00ba\u0001\u0010ZR!\u0010\u00bb\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00bc\u0001\u0010ZR\u001e\u0010\u00bd\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00be\u0001\u0010ZR\u001e\u0010\u00bf\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010H0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00c0\u0001\u0010ZR\u001e\u0010\u00c1\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00c2\u0001\u0010ZR\u001e\u0010\u00c3\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00c4\u0001\u0010ZR\u001e\u0010\u00c5\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00c6\u0001\u0010ZR!\u0010\u00c7\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00c8\u0001\u0010ZR!\u0010\u00c9\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00ca\u0001\u0010ZR\u001e\u0010\u00cb\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010Q0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00cc\u0001\u0010ZR!\u0010\u00cd\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00ce\u0001\u0010ZR\u001e\u0010\u00cf\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00d0\u0001\u0010ZR\u001b\u0010\u00d1\u0001\u001a\u000e\u0012\t\u0012\u0007\u0012\u0002\b\u00030\u0096\u00010\u0095\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u00d2\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00d3\u0001\u0010ZR!\u0010\u00d4\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180X8VX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00d5\u0001\u0010ZR\u001e\u0010\u00d6\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0X8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u00d7\u0001\u0010Z\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u00ec\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BduAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2UdsComponentAdapter;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BDU;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "(Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;)V",
         "_absVariant",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;",
         "_applicationId",
         "",
         "_autoDownShiftActive",
         "",
         "_autoGearEnable",
         "_batteryLockNumber",
         "_bikeType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
         "_defaultStartGear",
         "",
         "_detectedManipulationsCounter",
         "_disablerFunction",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2LockStatus;",
         "_distanceInEcoMode",
         "Lkotlin/UInt;",
         "_distanceInSportOrEMtbMode",
         "_distanceInTourMode",
         "_distanceInTurboMode",
         "_distanceInUdam1",
         "_distanceInUdam2",
         "_distanceInUdam3",
         "_distanceInUdam4",
         "_distanceWithoutAssistance",
         "_driveOffEnabled",
         "_eMtbModeEnabled",
         "_energyInEcoMode",
         "",
         "_energyInSportOrEMtbMode",
         "_energyInTourMode",
         "_energyInTurboMode",
         "_energyInUdam1",
         "_energyInUdam2",
         "_energyInUdam3",
         "_energyInUdam4",
         "_gearBoxNumberOfGears",
         "_gearBoxProductId",
         "_gearBoxSerialNumber",
         "",
         "_gearBoxSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "_gearBoxType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2GearboxType;",
         "_gearBoxVendorId",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2VendorId;",
         "_gearboxHardwareVersion",
         "_hppEnabled",
         "_lightConfigurable",
         "_lightOutput",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
         "_lightPower",
         "_lightSupported",
         "_lightSwitching",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightSwitching;",
         "_manipulationDetected",
         "_maxGearRatio",
         "_maxSpeedForAssistance",
         "_minGearRatio",
         "_modelYear",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
         "_odometer",
         "_oemBikeId",
         "_oemManufactureDate",
         "Ljava/time/LocalDate;",
         "_oemManufactureLocation",
         "_partNumber12Digits",
         "_productLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "_rearWheelCircumference",
         "Lkotlin/UShort;",
         "_rearWheelCircumferenceCorrection",
         "_rearWheelCircumferenceWithChecksum",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;",
         "_recoveryIdentifier",
         "_serialNumberLabel",
         "_totalMotorOnTime",
         "_totalPowerOnTime",
         "_walkAssistEnabled",
         "absVariant",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAbsVariant",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "applicationId",
         "getApplicationId",
         "autoDownShiftActive",
         "getAutoDownShiftActive",
         "autoGearEnable",
         "getAutoGearEnable",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2Uds$BDU;",
         "batteryLockNumber",
         "getBatteryLockNumber",
         "bikeType",
         "getBikeType",
         "defaultStartGear",
         "getDefaultStartGear",
         "detectedManipulationsCounter",
         "getDetectedManipulationsCounter",
         "disablerFunction",
         "getDisablerFunction",
         "distanceInEcoMode",
         "getDistanceInEcoMode",
         "distanceInSportOrEMtbMode",
         "getDistanceInSportOrEMtbMode",
         "distanceInTourMode",
         "getDistanceInTourMode",
         "distanceInTurboMode",
         "getDistanceInTurboMode",
         "distanceInUdam1",
         "getDistanceInUdam1",
         "distanceInUdam2",
         "getDistanceInUdam2",
         "distanceInUdam3",
         "getDistanceInUdam3",
         "distanceInUdam4",
         "getDistanceInUdam4",
         "distanceWithoutAssistance",
         "getDistanceWithoutAssistance",
         "driveOffEnabled",
         "getDriveOffEnabled",
         "eMtbModeEnabled",
         "getEMtbModeEnabled",
         "energyInEcoMode",
         "getEnergyInEcoMode",
         "energyInSportOrEMtbMode",
         "getEnergyInSportOrEMtbMode",
         "energyInTourMode",
         "getEnergyInTourMode",
         "energyInTurboMode",
         "getEnergyInTurboMode",
         "energyInUdam1",
         "getEnergyInUdam1",
         "energyInUdam2",
         "getEnergyInUdam2",
         "energyInUdam3",
         "getEnergyInUdam3",
         "energyInUdam4",
         "getEnergyInUdam4",
         "gearBoxDataPointMappings",
         "",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
         "gearBoxNumberOfGears",
         "getGearBoxNumberOfGears",
         "gearBoxProductId",
         "getGearBoxProductId",
         "gearBoxSerialNumber",
         "getGearBoxSerialNumber",
         "gearBoxSoftwareVersion",
         "getGearBoxSoftwareVersion",
         "gearBoxType",
         "getGearBoxType",
         "gearBoxVendorId",
         "getGearBoxVendorId",
         "gearboxHardwareVersion",
         "getGearboxHardwareVersion",
         "hppEnabled",
         "getHppEnabled",
         "lightConfigurable",
         "getLightConfigurable",
         "lightOutput",
         "getLightOutput",
         "lightPower",
         "getLightPower",
         "lightSupported",
         "getLightSupported",
         "lightSwitching",
         "getLightSwitching",
         "manipulationDetected",
         "getManipulationDetected",
         "maxGearRatio",
         "getMaxGearRatio",
         "maxSpeedForAssistance",
         "getMaxSpeedForAssistance",
         "minGearRatio",
         "getMinGearRatio",
         "modelYear",
         "getModelYear",
         "odometer",
         "getOdometer",
         "oemBikeId",
         "getOemBikeId",
         "oemManufactureDate",
         "getOemManufactureDate",
         "oemManufactureLocation",
         "getOemManufactureLocation",
         "partNumber12Digits",
         "getPartNumber12Digits",
         "productLine",
         "getProductLine",
         "rearWheelCircumference",
         "getRearWheelCircumference",
         "rearWheelCircumferenceCorrection",
         "getRearWheelCircumferenceCorrection",
         "rearWheelCircumferenceWithChecksum",
         "getRearWheelCircumferenceWithChecksum",
         "recoveryIdentifier",
         "getRecoveryIdentifier",
         "serialNumberLabel",
         "getSerialNumberLabel",
         "statisticsDataPointMappings",
         "totalMotorOnTime",
         "getTotalMotorOnTime",
         "totalPowerOnTime",
         "getTotalPowerOnTime",
         "walkAssistEnabled",
         "getWalkAssistEnabled",
         "afterBaseDisconnected",
         "",
         "afterBaseReadout",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "awaitGearBoxPropertiesReceived",
         "clearGearBoxProperties",
         "doFblIdentificationReading",
         "doFblInitialization",
         "doInit",
         "fallbackForCorruptComponentType",
         "fallbackForCorruptProductLine",
         "getObcDeviceType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "productCode",
         "logComponentInformation",
         "readGearBoxProperties",
         "readRideStatistics",
         "resetRideStatistics",
         "startGearBoxPropertiesReceiver",
         "Companion",
         "eds-adapter-bes2"
   }
)
public final class Bes2BduAdapterImpl extends AbstractBes2UdsComponentAdapter<Bes2Uds.BDU> implements Bes2BduAdapter {
   @NotNull
   public static final Bes2BduAdapterImpl.Companion Companion = new Bes2BduAdapterImpl.Companion(null);
   @NotNull
   private final Bes2Uds.BDU base;
   @NotNull
   private final MutableStateFlow<String> _partNumber12Digits;
   @NotNull
   private final MutableStateFlow<String> _serialNumberLabel;
   @NotNull
   private final MutableStateFlow<Bes2LockStatus> _disablerFunction;
   @NotNull
   private final MutableStateFlow<UInt> _recoveryIdentifier;
   @NotNull
   private final MutableStateFlow<Boolean> _autoGearEnable;
   @NotNull
   private final MutableStateFlow<Boolean> _autoDownShiftActive;
   @NotNull
   private final MutableStateFlow<Byte> _defaultStartGear;
   @NotNull
   private final MutableStateFlow<Semver> _gearboxHardwareVersion;
   @NotNull
   private final MutableStateFlow<Byte> _gearBoxProductId;
   @NotNull
   private final MutableStateFlow<byte[]> _gearBoxSerialNumber;
   @NotNull
   private final MutableStateFlow<Semver> _gearBoxSoftwareVersion;
   @NotNull
   private final MutableStateFlow<Bes2VendorId> _gearBoxVendorId;
   @NotNull
   private final MutableStateFlow<Bes2GearboxType> _gearBoxType;
   @NotNull
   private final MutableStateFlow<Bes2DuProductLine> _productLine;
   @NotNull
   private final MutableStateFlow<Byte> _gearBoxNumberOfGears;
   @NotNull
   private final MutableStateFlow<String> _applicationId;
   @NotNull
   private final MutableStateFlow<LocalDate> _oemManufactureDate;
   @NotNull
   private final MutableStateFlow<String> _oemManufactureLocation;
   @NotNull
   private final MutableStateFlow<String> _oemBikeId;
   @NotNull
   private final MutableStateFlow<String> _batteryLockNumber;
   @NotNull
   private final MutableStateFlow<Double> _maxGearRatio;
   @NotNull
   private final MutableStateFlow<Double> _minGearRatio;
   @NotNull
   private final MutableStateFlow<UShort> _rearWheelCircumference;
   @NotNull
   private final MutableStateFlow<Bes2BduRearWheelCircumferenceData> _rearWheelCircumferenceWithChecksum;
   @NotNull
   private final MutableStateFlow<UShort> _rearWheelCircumferenceCorrection;
   @NotNull
   private final MutableStateFlow<Boolean> _lightSupported;
   @NotNull
   private final MutableStateFlow<Bes2BduLightOutput> _lightOutput;
   @NotNull
   private final MutableStateFlow<Double> _lightPower;
   @NotNull
   private final MutableStateFlow<Boolean> _lightConfigurable;
   @NotNull
   private final MutableStateFlow<Bes2BduLightSwitching> _lightSwitching;
   @NotNull
   private final MutableStateFlow<Bes2BduAbsVariantData> _absVariant;
   @NotNull
   private final MutableStateFlow<Boolean> _hppEnabled;
   @NotNull
   private final MutableStateFlow<Boolean> _walkAssistEnabled;
   @NotNull
   private final MutableStateFlow<Boolean> _driveOffEnabled;
   @NotNull
   private final MutableStateFlow<Bes2BikeCategory> _bikeType;
   @NotNull
   private final MutableStateFlow<Double> _maxSpeedForAssistance;
   @NotNull
   private final MutableStateFlow<Bes2ModelYear> _modelYear;
   @NotNull
   private final MutableStateFlow<UInt> _odometer;
   @NotNull
   private final MutableStateFlow<UInt> _totalMotorOnTime;
   @NotNull
   private final MutableStateFlow<UInt> _totalPowerOnTime;
   @NotNull
   private final MutableStateFlow<Boolean> _manipulationDetected;
   @NotNull
   private final MutableStateFlow<Byte> _detectedManipulationsCounter;
   @NotNull
   private final MutableStateFlow<Boolean> _eMtbModeEnabled;
   @NotNull
   private final MutableStateFlow<UInt> _distanceInTurboMode;
   @NotNull
   private final MutableStateFlow<UInt> _distanceInSportOrEMtbMode;
   @NotNull
   private final MutableStateFlow<UInt> _distanceInTourMode;
   @NotNull
   private final MutableStateFlow<UInt> _distanceInEcoMode;
   @NotNull
   private final MutableStateFlow<UInt> _distanceWithoutAssistance;
   @NotNull
   private final MutableStateFlow<UInt> _distanceInUdam1;
   @NotNull
   private final MutableStateFlow<UInt> _distanceInUdam2;
   @NotNull
   private final MutableStateFlow<UInt> _distanceInUdam3;
   @NotNull
   private final MutableStateFlow<UInt> _distanceInUdam4;
   @NotNull
   private final MutableStateFlow<Double> _energyInTurboMode;
   @NotNull
   private final MutableStateFlow<Double> _energyInSportOrEMtbMode;
   @NotNull
   private final MutableStateFlow<Double> _energyInTourMode;
   @NotNull
   private final MutableStateFlow<Double> _energyInEcoMode;
   @NotNull
   private final MutableStateFlow<Double> _energyInUdam1;
   @NotNull
   private final MutableStateFlow<Double> _energyInUdam2;
   @NotNull
   private final MutableStateFlow<Double> _energyInUdam3;
   @NotNull
   private final MutableStateFlow<Double> _energyInUdam4;
   @NotNull
   private final List<UdsDataPointMapping<?>> gearBoxDataPointMappings;
   @NotNull
   private final List<UdsDataPointMapping<?>> statisticsDataPointMappings;
   private static final Logger LOGGER = LoggerFactory.getLogger(Bes2BduAdapterImpl.class);

   @Inject
   public Bes2BduAdapterImpl(@NotNull SystemStateService systemStateService) {
      super(systemStateService, CollectionsKt.emptyList());
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      this.base = Bes2Uds.BDU.INSTANCE;
      this._partNumber12Digits = AbstractService.Companion.state();
      this._serialNumberLabel = AbstractService.Companion.state();
      this._disablerFunction = AbstractService.Companion.state();
      this._recoveryIdentifier = AbstractService.Companion.state();
      this._autoGearEnable = AbstractService.Companion.state();
      this._autoDownShiftActive = AbstractService.Companion.state();
      this._defaultStartGear = AbstractService.Companion.state();
      this._gearboxHardwareVersion = AbstractService.Companion.state();
      this._gearBoxProductId = AbstractService.Companion.state();
      this._gearBoxSerialNumber = AbstractService.Companion.state();
      this._gearBoxSoftwareVersion = AbstractService.Companion.state();
      this._gearBoxVendorId = AbstractService.Companion.state();
      this._gearBoxType = AbstractService.Companion.state();
      this._productLine = AbstractService.Companion.state();
      this._gearBoxNumberOfGears = AbstractService.Companion.state();
      this._applicationId = AbstractService.Companion.state();
      this._oemManufactureDate = AbstractService.Companion.state();
      this._oemManufactureLocation = AbstractService.Companion.state();
      this._oemBikeId = AbstractService.Companion.state();
      this._batteryLockNumber = AbstractService.Companion.state();
      this._maxGearRatio = AbstractService.Companion.state();
      this._minGearRatio = AbstractService.Companion.state();
      this._rearWheelCircumference = AbstractService.Companion.state();
      this._rearWheelCircumferenceWithChecksum = AbstractService.Companion.state();
      this._rearWheelCircumferenceCorrection = AbstractService.Companion.state();
      this._lightSupported = AbstractService.Companion.state();
      this._lightOutput = AbstractService.Companion.state();
      this._lightPower = AbstractService.Companion.state();
      this._lightConfigurable = AbstractService.Companion.state();
      this._lightSwitching = AbstractService.Companion.state();
      this._absVariant = AbstractService.Companion.state();
      this._hppEnabled = AbstractService.Companion.state();
      this._walkAssistEnabled = AbstractService.Companion.state();
      this._driveOffEnabled = AbstractService.Companion.state();
      this._bikeType = AbstractService.Companion.state();
      this._maxSpeedForAssistance = AbstractService.Companion.state();
      this._modelYear = AbstractService.Companion.state();
      this._odometer = AbstractService.Companion.state();
      this._totalMotorOnTime = AbstractService.Companion.state();
      this._totalPowerOnTime = AbstractService.Companion.state();
      this._manipulationDetected = AbstractService.Companion.state();
      this._detectedManipulationsCounter = AbstractService.Companion.state();
      this._eMtbModeEnabled = AbstractService.Companion.state();
      this._distanceInTurboMode = AbstractService.Companion.state();
      this._distanceInSportOrEMtbMode = AbstractService.Companion.state();
      this._distanceInTourMode = AbstractService.Companion.state();
      this._distanceInEcoMode = AbstractService.Companion.state();
      this._distanceWithoutAssistance = AbstractService.Companion.state();
      this._distanceInUdam1 = AbstractService.Companion.state();
      this._distanceInUdam2 = AbstractService.Companion.state();
      this._distanceInUdam3 = AbstractService.Companion.state();
      this._distanceInUdam4 = AbstractService.Companion.state();
      this._energyInTurboMode = AbstractService.Companion.state();
      this._energyInSportOrEMtbMode = AbstractService.Companion.state();
      this._energyInTourMode = AbstractService.Companion.state();
      this._energyInEcoMode = AbstractService.Companion.state();
      this._energyInUdam1 = AbstractService.Companion.state();
      this._energyInUdam2 = AbstractService.Companion.state();
      this._energyInUdam3 = AbstractService.Companion.state();
      this._energyInUdam4 = AbstractService.Companion.state();
      this.gearBoxDataPointMappings = new ArrayList<>();
      this.statisticsDataPointMappings = new ArrayList<>();
   }

   @NotNull
   public Bes2Uds.BDU getBase() {
      return this.base;
   }

   @NotNull
   @Override
   protected Bes2Device getObcDeviceType(@Nullable String productCode) {
      return Bes2Device.BDU;
   }

   @Override
   public void logComponentInformation() {
      Logger logger = LOGGER;
      String messageTemplate = "BDU information:\n... Component type:      {}\n... Product code:        {}\n... Hardware version:    {}\n... Software version:    {}\n... Part number:         {}\n... Serial number:       {}\n... Serial number label: {}\n... Product line: {}\n... Application id: {}";
      Object[] arguments = new Object[9];
      arguments[0] = this.getComponentType().getValue();
      arguments[1] = this.getProductCode().getValue();
      arguments[2] = this.getHardwareVersion().getValue();
      arguments[3] = this.getSoftwareVersion().getValue();
      arguments[4] = this.getPartNumber().getValue();
      Object[] argumentsTarget = arguments;
      byte serialNumberIndex = 5;
      byte[] serialNumberBytes = this.getSerialNumber().getValue();
      String serialNumberText;
      if (serialNumberBytes != null) {
         byte[] it = serialNumberBytes;
         byte serialNumberIndexCopy = 5;
         Object[] argumentsCopy = arguments;
         String messageTemplateCopy = "BDU information:\n... Component type:      {}\n... Product code:        {}\n... Hardware version:    {}\n... Software version:    {}\n... Part number:         {}\n... Serial number:       {}\n... Serial number label: {}\n... Product line: {}\n... Application id: {}";
         Logger loggerCopy = logger;
         String serialNumberHex = HexFormat.of().formatHex(it);
         Intrinsics.checkNotNullExpressionValue(serialNumberHex, "of().formatHex(it)");
         String serialNumberHexUpper = serialNumberHex.toUpperCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(serialNumberHexUpper, "this as java.lang.String).toUpperCase(Locale.ROOT)");
         String serialNumberHexPrefixed = "0x" + serialNumberHexUpper;
         logger = loggerCopy;
         messageTemplate = messageTemplateCopy;
         argumentsTarget = argumentsCopy;
         serialNumberIndex = serialNumberIndexCopy;
         serialNumberText = serialNumberHexPrefixed;
      } else {
         serialNumberText = null;
      }

      argumentsTarget[serialNumberIndex] = serialNumberText;
      arguments[6] = this.getSerialNumberLabel().getValue();
      arguments[7] = this.getProductLine().getValue();
      arguments[8] = this.getApplicationId().getValue();
      logger.info(messageTemplate, arguments);
   }

   @NotNull
   @Override
   public StateFlow<String> getPartNumber12Digits() {
      return FlowKt.asStateFlow(this._partNumber12Digits);
   }

   @NotNull
   @Override
   public StateFlow<String> getSerialNumberLabel() {
      return FlowKt.asStateFlow(this._serialNumberLabel);
   }

   @NotNull
   @Override
   public StateFlow<Bes2LockStatus> getDisablerFunction() {
      return FlowKt.asStateFlow(this._disablerFunction);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getRecoveryIdentifier() {
      return FlowKt.asStateFlow(this._recoveryIdentifier);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getAutoGearEnable() {
      return FlowKt.asStateFlow(this._autoGearEnable);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getAutoDownShiftActive() {
      return FlowKt.asStateFlow(this._autoDownShiftActive);
   }

   @NotNull
   @Override
   public StateFlow<Byte> getDefaultStartGear() {
      return FlowKt.asStateFlow(this._defaultStartGear);
   }

   @NotNull
   @Override
   public StateFlow<Semver> getGearboxHardwareVersion() {
      return FlowKt.asStateFlow(this._gearboxHardwareVersion);
   }

   @NotNull
   @Override
   public StateFlow<Byte> getGearBoxProductId() {
      return FlowKt.asStateFlow(this._gearBoxProductId);
   }

   @NotNull
   @Override
   public StateFlow<byte[]> getGearBoxSerialNumber() {
      return FlowKt.asStateFlow(this._gearBoxSerialNumber);
   }

   @NotNull
   @Override
   public StateFlow<Semver> getGearBoxSoftwareVersion() {
      return FlowKt.asStateFlow(this._gearBoxSoftwareVersion);
   }

   @NotNull
   @Override
   public StateFlow<Bes2VendorId> getGearBoxVendorId() {
      return FlowKt.asStateFlow(this._gearBoxVendorId);
   }

   @NotNull
   @Override
   public StateFlow<Bes2GearboxType> getGearBoxType() {
      return FlowKt.asStateFlow(this._gearBoxType);
   }

   @NotNull
   @Override
   public StateFlow<Bes2DuProductLine> getProductLine() {
      return FlowKt.asStateFlow(this._productLine);
   }

   @NotNull
   @Override
   public StateFlow<Byte> getGearBoxNumberOfGears() {
      return FlowKt.asStateFlow(this._gearBoxNumberOfGears);
   }

   @NotNull
   @Override
   public StateFlow<String> getApplicationId() {
      return FlowKt.asStateFlow(this._applicationId);
   }

   @NotNull
   @Override
   public StateFlow<LocalDate> getOemManufactureDate() {
      return FlowKt.asStateFlow(this._oemManufactureDate);
   }

   @NotNull
   @Override
   public StateFlow<String> getOemManufactureLocation() {
      return FlowKt.asStateFlow(this._oemManufactureLocation);
   }

   @NotNull
   @Override
   public StateFlow<String> getOemBikeId() {
      return FlowKt.asStateFlow(this._oemBikeId);
   }

   @NotNull
   @Override
   public StateFlow<String> getBatteryLockNumber() {
      return FlowKt.asStateFlow(this._batteryLockNumber);
   }

   @NotNull
   @Override
   public StateFlow<Double> getMaxGearRatio() {
      return FlowKt.asStateFlow(this._maxGearRatio);
   }

   @NotNull
   @Override
   public StateFlow<Double> getMinGearRatio() {
      return FlowKt.asStateFlow(this._minGearRatio);
   }

   @NotNull
   @Override
   public StateFlow<UShort> getRearWheelCircumference() {
      return FlowKt.asStateFlow(this._rearWheelCircumference);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BduRearWheelCircumferenceData> getRearWheelCircumferenceWithChecksum() {
      return FlowKt.asStateFlow(this._rearWheelCircumferenceWithChecksum);
   }

   @NotNull
   @Override
   public StateFlow<UShort> getRearWheelCircumferenceCorrection() {
      return FlowKt.asStateFlow(this._rearWheelCircumferenceCorrection);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getLightSupported() {
      return FlowKt.asStateFlow(this._lightSupported);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BduLightOutput> getLightOutput() {
      return FlowKt.asStateFlow(this._lightOutput);
   }

   @NotNull
   @Override
   public StateFlow<Double> getLightPower() {
      return FlowKt.asStateFlow(this._lightPower);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getLightConfigurable() {
      return FlowKt.asStateFlow(this._lightConfigurable);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BduLightSwitching> getLightSwitching() {
      return FlowKt.asStateFlow(this._lightSwitching);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BduAbsVariantData> getAbsVariant() {
      return FlowKt.asStateFlow(this._absVariant);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getHppEnabled() {
      return FlowKt.asStateFlow(this._hppEnabled);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getWalkAssistEnabled() {
      return FlowKt.asStateFlow(this._walkAssistEnabled);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getDriveOffEnabled() {
      return FlowKt.asStateFlow(this._driveOffEnabled);
   }

   @NotNull
   @Override
   public StateFlow<Bes2BikeCategory> getBikeType() {
      return FlowKt.asStateFlow(this._bikeType);
   }

   @NotNull
   @Override
   public StateFlow<Double> getMaxSpeedForAssistance() {
      return FlowKt.asStateFlow(this._maxSpeedForAssistance);
   }

   @NotNull
   @Override
   public StateFlow<Bes2ModelYear> getModelYear() {
      return FlowKt.asStateFlow(this._modelYear);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getOdometer() {
      return FlowKt.asStateFlow(this._odometer);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getTotalMotorOnTime() {
      return FlowKt.asStateFlow(this._totalMotorOnTime);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getTotalPowerOnTime() {
      return FlowKt.asStateFlow(this._totalPowerOnTime);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getManipulationDetected() {
      return FlowKt.asStateFlow(this._manipulationDetected);
   }

   @NotNull
   @Override
   public StateFlow<Byte> getDetectedManipulationsCounter() {
      return FlowKt.asStateFlow(this._detectedManipulationsCounter);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getEMtbModeEnabled() {
      return FlowKt.asStateFlow(this._eMtbModeEnabled);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceInTurboMode() {
      return FlowKt.asStateFlow(this._distanceInTurboMode);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceInSportOrEMtbMode() {
      return FlowKt.asStateFlow(this._distanceInSportOrEMtbMode);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceInTourMode() {
      return FlowKt.asStateFlow(this._distanceInTourMode);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceInEcoMode() {
      return FlowKt.asStateFlow(this._distanceInEcoMode);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceWithoutAssistance() {
      return FlowKt.asStateFlow(this._distanceWithoutAssistance);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceInUdam1() {
      return FlowKt.asStateFlow(this._distanceInUdam1);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceInUdam2() {
      return FlowKt.asStateFlow(this._distanceInUdam2);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceInUdam3() {
      return FlowKt.asStateFlow(this._distanceInUdam3);
   }

   @NotNull
   @Override
   public StateFlow<UInt> getDistanceInUdam4() {
      return FlowKt.asStateFlow(this._distanceInUdam4);
   }

   @NotNull
   @Override
   public StateFlow<Double> getEnergyInTurboMode() {
      return FlowKt.asStateFlow(this._energyInTurboMode);
   }

   @NotNull
   @Override
   public StateFlow<Double> getEnergyInSportOrEMtbMode() {
      return FlowKt.asStateFlow(this._energyInSportOrEMtbMode);
   }

   @NotNull
   @Override
   public StateFlow<Double> getEnergyInTourMode() {
      return FlowKt.asStateFlow(this._energyInTourMode);
   }

   @NotNull
   @Override
   public StateFlow<Double> getEnergyInEcoMode() {
      return FlowKt.asStateFlow(this._energyInEcoMode);
   }

   @NotNull
   @Override
   public StateFlow<Double> getEnergyInUdam1() {
      return FlowKt.asStateFlow(this._energyInUdam1);
   }

   @NotNull
   @Override
   public StateFlow<Double> getEnergyInUdam2() {
      return FlowKt.asStateFlow(this._energyInUdam2);
   }

   @NotNull
   @Override
   public StateFlow<Double> getEnergyInUdam3() {
      return FlowKt.asStateFlow(this._energyInUdam3);
   }

   @NotNull
   @Override
   public StateFlow<Double> getEnergyInUdam4() {
      return FlowKt.asStateFlow(this._energyInUdam4);
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.registerDataPoint(this._partNumber12Digits, this.getBase().getPartNumber_12Digits());
      this.registerDataPoint(this._serialNumberLabel, this.getBase().getSerialNumberLabel());
      this.registerDataPoint(this._disablerFunction, this.getBase().getDisablerFunction());
      this.registerDataPoint(this._recoveryIdentifier, this.getBase().getRecoveryIdentifier());
      this.registerDataPoint(this._autoGearEnable, this.getBase().getAutoGearEnable());
      this.registerDataPoint(this._autoDownShiftActive, this.getBase().getAutoDownShiftActive());
      this.registerDataPoint(this._defaultStartGear, this.getBase().getDefaultStartGear());
      this.registerDataPoint(this._productLine, this.getBase().getProductLine());
      this.registerDataPoint(this._applicationId, this.getBase().getApplicationIdOem());
      this.registerDataPoint(this._oemManufactureDate, this.getBase().getOemManufactureDate());
      this.registerDataPoint(this._oemManufactureLocation, this.getBase().getOemManufactureLocation());
      this.registerDataPoint(this._oemBikeId, this.getBase().getOemBikeId());
      this.registerDataPoint(this._batteryLockNumber, this.getBase().getBatteryLockNumber());
      this.registerDataPoint(this._maxGearRatio, this.getBase().getMaxGearRatio());
      this.registerDataPoint(this._minGearRatio, this.getBase().getMinGearRatio());
      this.registerDataPoint(this._rearWheelCircumference, this.getBase().getRearWheelCircumference());
      this.registerDataPoint(this._rearWheelCircumferenceWithChecksum, this.getBase().getRearWheelCircumferenceWithChecksum());
      this.registerDataPoint(this._rearWheelCircumferenceCorrection, this.getBase().getRearWheelCircumferenceCorrection());
      this.registerDataPoint(this._lightSupported, this.getBase().getLightSupported());
      this.registerDataPoint(this._lightOutput, this.getBase().getLightOutput());
      this.registerDataPoint(this._lightPower, this.getBase().getLightPower());
      this.registerDataPoint(this._lightConfigurable, this.getBase().getLightConfigurable());
      this.registerDataPoint(this._lightSwitching, this.getBase().getLightSwitching());
      this.registerDataPoint(this._absVariant, this.getBase().getAbsVariant());
      this.registerDataPoint(this._hppEnabled, this.getBase().getHppEnabled());
      this.registerDataPoint(this._walkAssistEnabled, this.getBase().getWalkAssistEnabled());
      this.registerDataPoint(this._driveOffEnabled, this.getBase().getDriveOffEnabled());
      this.registerDataPoint(this._bikeType, this.getBase().getBikeType());
      this.registerDataPoint(this._maxSpeedForAssistance, this.getBase().getMaxSpeedForAssistance());
      this.registerDataPoint(this._modelYear, this.getBase().getModelYear());
      this.registerDataPoint(this._odometer, this.getBase().getOdometer());
      this.registerDataPoint(this._totalMotorOnTime, this.getBase().getTotalMotorOnTime());
      this.registerDataPoint(this._totalPowerOnTime, this.getBase().getTotalPowerOnTime());
      this.registerDataPoint(this._manipulationDetected, this.getBase().getManipulationDetected());
      this.registerDataPoint(this._detectedManipulationsCounter, this.getBase().getDetectedManipulationsCounter());
      this.registerDataPoint(this._eMtbModeEnabled, this.getBase().getEMtbModeEnabled());
      Collection mappingsList = this.statisticsDataPointMappings;
      UdsDataPointMapping[] mappingsArray = new UdsDataPointMapping[]{
         new UdsDataPointMapping(this._distanceInTurboMode, this.getBase().getDistanceInTurboMode(), null, 4, null),
         new UdsDataPointMapping(this._distanceInSportOrEMtbMode, this.getBase().getDistanceInSportOrEMtbMode(), null, 4, null),
         new UdsDataPointMapping(this._distanceInTourMode, this.getBase().getDistanceInTourMode(), null, 4, null),
         new UdsDataPointMapping(this._distanceInEcoMode, this.getBase().getDistanceInEcoMode(), null, 4, null),
         new UdsDataPointMapping(this._distanceWithoutAssistance, this.getBase().getDistanceWithoutAssistance(), null, 4, null),
         new UdsDataPointMapping(this._distanceInUdam1, this.getBase().getDistanceInUdam1(), null, 4, null),
         new UdsDataPointMapping(this._distanceInUdam2, this.getBase().getDistanceInUdam2(), null, 4, null),
         new UdsDataPointMapping(this._distanceInUdam3, this.getBase().getDistanceInUdam3(), null, 4, null),
         new UdsDataPointMapping(this._distanceInUdam4, this.getBase().getDistanceInUdam4(), null, 4, null),
         new UdsDataPointMapping(this._energyInTurboMode, this.getBase().getEnergyInTurboMode(), null, 4, null),
         new UdsDataPointMapping(this._energyInSportOrEMtbMode, this.getBase().getEnergyInSportOrEMtbMode(), null, 4, null),
         new UdsDataPointMapping(this._energyInTourMode, this.getBase().getEnergyInTourMode(), null, 4, null),
         new UdsDataPointMapping(this._energyInEcoMode, this.getBase().getEnergyInEcoMode(), null, 4, null),
         new UdsDataPointMapping(this._energyInUdam1, this.getBase().getEnergyInUdam1(), null, 4, null),
         new UdsDataPointMapping(this._energyInUdam2, this.getBase().getEnergyInUdam2(), null, 4, null),
         new UdsDataPointMapping(this._energyInUdam3, this.getBase().getEnergyInUdam3(), null, 4, null),
         new UdsDataPointMapping(this._energyInUdam4, this.getBase().getEnergyInUdam4(), null, 4, null)
      };
      CollectionsKt.addAll(mappingsList, SequencesKt.sequenceOf(mappingsArray));
      this.registerDataPoints(this.statisticsDataPointMappings);
      mappingsList = this.gearBoxDataPointMappings;
      mappingsArray = new UdsDataPointMapping[]{
         new UdsDataPointMapping(this._gearboxHardwareVersion, this.getBase().getGearBoxHardwareVersion(), null, 4, null),
         new UdsDataPointMapping(this._gearBoxProductId, this.getBase().getGearBoxProductId(), null, 4, null),
         new UdsDataPointMapping(this._gearBoxSerialNumber, this.getBase().getGearBoxSerialNumber(), null, 4, null),
         new UdsDataPointMapping(this._gearBoxSoftwareVersion, this.getBase().getGearBoxSoftwareVersion(), null, 4, null),
         new UdsDataPointMapping(this._gearBoxVendorId, this.getBase().getGearBoxVendorId(), null, 4, null),
         new UdsDataPointMapping(this._gearBoxType, this.getBase().getGearBoxType(), null, 4, null),
         new UdsDataPointMapping(this._gearBoxNumberOfGears, this.getBase().getGearBoxNumberOfGears(), null, 4, null)
      };
      CollectionsKt.addAll(mappingsList, SequencesKt.sequenceOf(mappingsArray));
   }

   @Nullable
   @Override
   protected Object doFblInitialization(@NotNull Continuation<? super Unit> $completion) {
      Bes2BduAdapterImpl.doFblInitialization$1 $continuation;
      label64: {
         if ($completion instanceof Bes2BduAdapterImpl.doFblInitialization$1) {
            $continuation = (Bes2BduAdapterImpl.doFblInitialization$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label64;
            }
         }

         $continuation = new Bes2BduAdapterImpl.doFblInitialization$1(this, $completion);
      }

      Object coroutineSuspended;
      label75: {
         label52: {
            label51: {
               Object $result = $continuation.result;
               coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch ($continuation.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     UdsSession extendedSession = UdsSession.EXTENDED_SESSION;
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     if (this.startSession(extendedSession, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     break;
                  case 1:

                     ResultKt.throwOnFailure($result);
                     break;
                  case 2:

                     ResultKt.throwOnFailure($result);
                     break label51;
                  case 3:

                     ResultKt.throwOnFailure($result);
                     break label52;
                  case 4:

                     ResultKt.throwOnFailure($result);
                     break label75;
                  case 5:
                     ResultKt.throwOnFailure($result);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Bes2GatewaySharedView gateway = this.getGateway();
               Bes2UdsDataPoint.ICallable dtcSettingOff = this.getBase().getDtcSettingOff();
               Unit dtcSettingOffArgs = Unit.INSTANCE;
               $continuation.L$0 = this;
               $continuation.label = 2;
               if (gateway.call(dtcSettingOff, dtcSettingOffArgs, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            Bes2GatewaySharedView gateway = this.getGateway();
            Bes2UdsDataPoint.ICallable checkProgrammingPreconditions = this.getBase().getCheckProgrammingPreconditions();
            Unit checkProgrammingPreconditionsArgs = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.label = 3;
            if (gateway.call(checkProgrammingPreconditions, checkProgrammingPreconditionsArgs, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         UdsSession programmingSession = UdsSession.PROGRAMMING_SESSION;
         $continuation.L$0 = this;
         $continuation.label = 4;
         if (this.startSession(programmingSession, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      if (this.getAccessLevelForUserState() != null) {
         AccessLevel accessLevel = AccessLevel.LEVEL0;
         Bes2Device deviceType = this.getObcDeviceType(null);
         $continuation.L$0 = null;
         $continuation.label = 5;
         if (this.authenticate(accessLevel, deviceType, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      return Unit.INSTANCE;
   }

   @Nullable
   @Override
   protected Object doFblIdentificationReading(@NotNull Continuation<? super Unit> $completion) {
      Bes2BduAdapterImpl.doFblIdentificationReading$1 $continuation;
      label73: {
         if ($completion instanceof Bes2BduAdapterImpl.doFblIdentificationReading$1) {
            $continuation = (Bes2BduAdapterImpl.doFblIdentificationReading$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label73;
            }
         }

         $continuation = new Bes2BduAdapterImpl.doFblIdentificationReading$1(this, $completion);
      }

      Object coroutineSuspended;
      label85: {
         label86: {
            label60: {
               label59: {
                  Object $result = $continuation.result;
                  coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch ($continuation.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        MutableStateFlow $this$update$iv = this.get_openRequestCount();

                        Object prevValue$iv;
                        Object nextValue$iv;
                        do {
                           prevValue$iv = $this$update$iv.getValue();
                           int it$iv = ((Number)prevValue$iv).intValue();
                           nextValue$iv = Boxing.boxInt(it$iv + 6);
                        } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

                        UdsDataPointMapping componentTypeMapping = this.getFblComponentTypeMapping();
                        $continuation.L$0 = this;
                        $continuation.label = 1;
                        if (this.readFromEeprom$_TFR7lA((short)46, componentTypeMapping, $continuation) == coroutineSuspended) {
                           return coroutineSuspended;
                        }
                        break;
                     case 1:

                        ResultKt.throwOnFailure($result);
                        break;
                     case 2:

                        ResultKt.throwOnFailure($result);
                        break label59;
                     case 3:

                        ResultKt.throwOnFailure($result);
                        break label60;
                     case 4:

                        ResultKt.throwOnFailure($result);
                        break label86;
                     case 5:

                        ResultKt.throwOnFailure($result);
                        break label85;
                     case 6:
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  UdsDataPointMapping softwareVersionMapping = this.getFblSoftwareVersionMapping();
                  $continuation.L$0 = this;
                  $continuation.label = 2;
                  if (this.readFromEeprom$_TFR7lA((short)51, softwareVersionMapping, $continuation) == coroutineSuspended) {
                     return coroutineSuspended;
                  }
               }

               UdsDataPointMapping hardwareVersionMapping = this.getFblHardwareVersionMapping();
               $continuation.L$0 = this;
               $continuation.label = 3;
               if (this.readFromEeprom$_TFR7lA((short)54, hardwareVersionMapping, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }

            UdsDataPointMapping bikeTypeMapping = new UdsDataPointMapping(this._bikeType, this.getBase().getEepromBikeType(), null, 4, null);
            $continuation.L$0 = this;
            $continuation.label = 4;
            if (this.readFromEeprom$_TFR7lA((short)76, bikeTypeMapping, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         UdsDataPointMapping productLineMapping = new UdsDataPointMapping(this._productLine, this.getBase().getEepromProductLine(), null, 4, null);
         $continuation.L$0 = this;
         $continuation.label = 5;
         if (this.readFromEeprom$_TFR7lA((short)141, productLineMapping, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      UdsDataPointMapping applicationIdMapping = new UdsDataPointMapping(this._applicationId, this.getBase().getEepromApplicationId(), null, 4, null);
      $continuation.L$0 = null;
      $continuation.label = 6;
      return this.readFromEeprom$_TFR7lA((short)56, applicationIdMapping, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   @Nullable
   @Override
   public Object afterBaseReadout(@NotNull Continuation<? super Unit> $completion) {
      this.fallbackForCorruptProductLine();
      this.fallbackForCorruptComponentType();
      if (Intrinsics.areEqual(this._autoGearEnable.getValue(), Boxing.boxBoolean(true))) {
         this.startGearBoxPropertiesReceiver();
      }

      return Unit.INSTANCE;
   }

   @Override
   protected void afterBaseDisconnected() {
      this.clearGearBoxProperties();
   }

   private final void startGearBoxPropertiesReceiver() {
      KotlinBruecke.BuildersKt_launch$default(
         this.getScope(), this.getCurrentReadContext().plus(this.getIo()), null, new Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1(this, null), 2, null
      );
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object awaitGearBoxPropertiesReceived(Continuation<? super Unit> $completion) {
      Bes2BduAdapterImpl.awaitGearBoxPropertiesReceived$1 $continuation;
      label52: {
         if ($completion instanceof Bes2BduAdapterImpl.awaitGearBoxPropertiesReceived$1) {
            $continuation = (Bes2BduAdapterImpl.awaitGearBoxPropertiesReceived$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label52;
            }
         }

         $continuation = new Bes2BduAdapterImpl.awaitGearBoxPropertiesReceived$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            Either response = (Either)$result;
            if (response.isRight() && Intrinsics.areEqual(Boxing.boxBoolean(true), response.getRight())) {
               return Unit.INSTANCE;
            }

            $continuation.L$0 = this;
            $continuation.label = 2;
            if (DelayKt.delay(1000L, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 2:

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      do {
         Bes2GatewaySharedView gateway = this.getGateway();
         Bes2UdsDataPoint.IReadable gearBoxPropertiesReceivedDataPoint = this.getBase().getGearBoxPropertiesReceived();
         $continuation.L$0 = this;
         $continuation.label = 1;
         Object readResult = gateway.read(gearBoxPropertiesReceivedDataPoint, $continuation);
         if (readResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         Either response = (Either)readResult;
         if (response.isRight() && Intrinsics.areEqual(Boxing.boxBoolean(true), response.getRight())) {
            return Unit.INSTANCE;
         }

         $continuation.L$0 = this;
         $continuation.label = 2;
      } while (DelayKt.delay(1000L, $continuation) != coroutineSuspended);

      return coroutineSuspended;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object readGearBoxProperties(Continuation<? super Unit> $completion) {
      Bes2BduAdapterImpl.readGearBoxProperties$1 $continuation;
      label33: {
         if ($completion instanceof Bes2BduAdapterImpl.readGearBoxProperties$1) {
            $continuation = (Bes2BduAdapterImpl.readGearBoxProperties$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new Bes2BduAdapterImpl.readGearBoxProperties$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Iterator iterator;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Iterable $this$forEach$iv = this.gearBoxDataPointMappings;
            iterator = $this$forEach$iv.iterator();
            break;
         }
         case 1: {
            iterator = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (iterator.hasNext()) {
         Object element$iv = iterator.next();
         UdsDataPointMapping it = (UdsDataPointMapping)element$iv;
         $continuation.L$0 = this;
         $continuation.L$1 = iterator;
         $continuation.label = 1;
         if (this.readUdsDataPoint(it, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      return Unit.INSTANCE;
   }

   private final void clearGearBoxProperties() {
      Iterable $this$forEach$iv = this.gearBoxDataPointMappings;

      for (Object element$iv : $this$forEach$iv) {
         UdsDataPointMapping it = (UdsDataPointMapping)element$iv;
         it.getServiceDp().setValue(null);
      }
   }

   @Override
   public void resetRideStatistics() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getIo(), null, new Bes2BduAdapterImpl.resetRideStatistics$1(this, null), 2, null);
   }

   @Override
   public void readRideStatistics() {
      KotlinBruecke.BuildersKt_launch$default(this.getScope(), this.getIo(), null, new Bes2BduAdapterImpl.readRideStatistics$1(this, null), 2, null);
   }

   private final void fallbackForCorruptProductLine() {
      if (this.getProductLine().getValue() == null && this.getComponentType().getValue() != null) {
         Object componentType = this.getComponentType().getValue();
         Intrinsics.checkNotNull(componentType);
         if (KotlinBruecke.StringsKt_startsWith$default(((Bes2ComponentType)componentType).toString(), "COMP_BDU2", false, 2, null)) {
            this._productLine.setValue(Bes2DuProductLine.PRDL_PERFORMANCE_LINE);
         } else {
            componentType = this.getComponentType().getValue();
            Intrinsics.checkNotNull(componentType);
            if (KotlinBruecke.StringsKt_startsWith$default(((Bes2ComponentType)componentType).toString(), "COMP_BDU3", false, 2, null)) {
               this._productLine.setValue(Bes2DuProductLine.PRDL_PERFORMANCE_GEN3_LINE);
            } else {
               componentType = this.getComponentType().getValue();
               Intrinsics.checkNotNull(componentType);
               if (KotlinBruecke.StringsKt_startsWith$default(((Bes2ComponentType)componentType).toString(), "COMP_BDU4", false, 2, null)) {
                  this._productLine.setValue(Bes2DuProductLine.PRDL_PERFORMANCE_GEN4_LINE);
               }
            }
         }
      }
   }

   private final void fallbackForCorruptComponentType() {
      if (this.getComponentType().getValue() == null || this.getComponentType().getValue() == Bes2ComponentType.COMP_UNSPECIFIED) {
         LOGGER.warn("Drive unit component type could not be read, try mapping via product line");
         Bes2DuProductLine productLine = (Bes2DuProductLine)this.getProductLine().getValue();
         Bes2ComponentType type = switch (productLine == null ? -1 : Bes2BduAdapterImpl.WhenMappings.$EnumSwitchMapping$0[productLine.ordinal()]) {
            case 1 -> Bes2ComponentType.COMP_BDU250;
            case 2 -> Bes2ComponentType.COMP_BDU250;
            case 3 -> Bes2ComponentType.COMP_BDU250;
            case 4 -> Bes2ComponentType.COMP_BDU310;
            case 5 -> Bes2ComponentType.COMP_BDU350;
            case 6 -> Bes2ComponentType.COMP_BDU365;
            case 7 -> Bes2ComponentType.COMP_BDU450;
            case 8 -> Bes2ComponentType.COMP_BDU490;
            default -> null;
         };
         if (type != null) {
            LOGGER.info("Component type mapped to {} by product line {}.", type, this.getProductLine().getValue());
         } else {
            LOGGER.error("Component type could not be mapped to product line {}.", this.getProductLine().getValue());
         }

         this.get_componentType().setValue(type);
      }
   }

   public static final CompletableJob access$getCurrentReadContext(Bes2BduAdapterImpl $this) {
      return $this.getCurrentReadContext();
   }

   public static final CoroutineDispatcher access$getIo(Bes2BduAdapterImpl $this) {
      return $this.getIo();
   }

   public static final Object access$awaitGearBoxPropertiesReceived(Bes2BduAdapterImpl $this, Continuation $completion) {
      return $this.awaitGearBoxPropertiesReceived($completion);
   }

   public static final Object access$readGearBoxProperties(Bes2BduAdapterImpl $this, Continuation $completion) {
      return $this.readGearBoxProperties($completion);
   }

   // Kotlin-Accessor access$getLOGGER$cp() entfernt: in Java nicht übersetzbar, weil AbstractService.access$getLOGGER$cp()
   // static final ist (Verbergen verboten). Aufrufer in dieser Klasse greifen direkt auf LOGGER zu (gleiches Objekt).

   public static final Bes2GatewaySharedView access$getGateway(Bes2BduAdapterImpl $this) {
      return $this.getGateway();
   }

   public static final List access$getStatisticsDataPointMappings$p(Bes2BduAdapterImpl $this) {
      return $this.statisticsDataPointMappings;
   }

   public static final Object access$readUdsDataPoint(Bes2BduAdapterImpl $this, UdsDataPointMapping mapping, Continuation $completion) {
      return $this.readUdsDataPoint(mapping, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/Bes2BduAdapterImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-adapter-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "Bes2BduAdapterImpl.kt",
      l = {378, 382},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "awaitGearBoxPropertiesReceived",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class awaitGearBoxPropertiesReceived$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BduAdapterImpl this$0;
      int label;

      awaitGearBoxPropertiesReceived$1(Bes2BduAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BduAdapterImpl.access$awaitGearBoxPropertiesReceived(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BduAdapterImpl.kt",
      l = {342, 343, 344, 345, 346, 347},
      i = {0, 1, 2, 3, 4},
      s = {"L$0", "L$0", "L$0", "L$0", "L$0"},
      n = {"this", "this", "this", "this", "this"},
      m = "doFblIdentificationReading",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doFblIdentificationReading$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BduAdapterImpl this$0;
      int label;

      doFblIdentificationReading$1(Bes2BduAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.doFblIdentificationReading(this);
      }
   }

   @DebugMetadata(
      f = "Bes2BduAdapterImpl.kt",
      l = {332, 333, 334, 335, 336},
      i = {0, 1, 2, 3},
      s = {"L$0", "L$0", "L$0", "L$0"},
      n = {"this", "this", "this", "this"},
      m = "doFblInitialization",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doFblInitialization$1 extends ContinuationImpl {
      Object L$0;
      Object result;
      final Bes2BduAdapterImpl this$0;
      int label;

      doFblInitialization$1(Bes2BduAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.doFblInitialization(this);
      }
   }

   @DebugMetadata(
      f = "Bes2BduAdapterImpl.kt",
      l = 388,
      i = 0,
      s = "L$0",
      n = "this",
      m = "readGearBoxProperties",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readGearBoxProperties$1 extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final Bes2BduAdapterImpl this$0;
      int label;

      readGearBoxProperties$1(Bes2BduAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return Bes2BduAdapterImpl.access$readGearBoxProperties(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "Bes2BduAdapterImpl.kt",
      l = 407,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl$readRideStatistics$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class readRideStatistics$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      Object L$0;
      Object L$1;
      int label;
      final Bes2BduAdapterImpl this$0;

      readRideStatistics$1(Bes2BduAdapterImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Bes2BduAdapterImpl adapter;
         Iterator iterator;
         switch (this.label) {
            case 0: {
               ResultKt.throwOnFailure($result);
               Iterable $this$forEach$iv = Bes2BduAdapterImpl.access$getStatisticsDataPointMappings$p(this.this$0);
               adapter = this.this$0;
               iterator = $this$forEach$iv.iterator();
               break;
            }
            case 1: {
               iterator = (Iterator)this.L$1;
               adapter = (Bes2BduAdapterImpl)this.L$0;
               ResultKt.throwOnFailure($result);
               break;
            }
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         while (iterator.hasNext()) {
            Object element$iv = iterator.next();
            UdsDataPointMapping it = (UdsDataPointMapping)element$iv;
            this.L$0 = adapter;
            this.L$1 = iterator;
            this.label = 1;
            if (Bes2BduAdapterImpl.access$readUdsDataPoint(adapter, it, this) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new Bes2BduAdapterImpl.readRideStatistics$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BduAdapterImpl.readRideStatistics$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BduAdapterImpl.kt",
      l = 400,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl$resetRideStatistics$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class resetRideStatistics$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final Bes2BduAdapterImpl this$0;

      resetRideStatistics$1(Bes2BduAdapterImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2GatewaySharedView gateway = Bes2BduAdapterImpl.access$getGateway(this.this$0);
               Bes2UdsDataPoint.ICallable resetAllStatistics = this.this$0.getBase().getResetAllStatistics();
               Unit resetAllStatisticsArgs = Unit.INSTANCE;
               Continuation continuation = this;
               this.label = 1;
               if (gateway.call(resetAllStatistics, resetAllStatisticsArgs, continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new Bes2BduAdapterImpl.resetRideStatistics$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BduAdapterImpl.resetRideStatistics$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2BduAdapterImpl.kt",
      l = {366, 369},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl$startGearBoxPropertiesReceiver$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class startGearBoxPropertiesReceiver$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      private Object L$0;
      final Bes2BduAdapterImpl this$0;

      startGearBoxPropertiesReceiver$1(Bes2BduAdapterImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         // REKONSTRUIERT aus Bytecode: Zustandsmaschine neu geordnet (Vineflower hatte long/Object-Variable vermischt);
         // try-Bereiche wie im Exception-Table (93-139, 148-171, 180-187 -> TimeoutCancellationException).
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0: {
               ResultKt.throwOnFailure($result);
               CoroutineScope $this$launch = (CoroutineScope)this.L$0;
               Deferred deferredGearBoxPropertiesReceived = KotlinBruecke.BuildersKt_async$default(
                  $this$launch,
                  Bes2BduAdapterImpl.access$getCurrentReadContext(this.this$0).plus(Bes2BduAdapterImpl.access$getIo(this.this$0)),
                  null,
                  new Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1.deferredGearBoxPropertiesReceived$1(this.this$0, null),
                  2,
                  null
               );

               Object timeoutResult;
               try {
                  long timeoutMillis = this.this$0.getSettings().get(Setting.Bes2GearBoxPropertiesTimeoutMs).longValue();
                  Function2 timeoutBlock = new Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1.$1(deferredGearBoxPropertiesReceived, null);
                  Continuation continuation = this;
                  this.label = 1;
                  timeoutResult = TimeoutKt.withTimeout(timeoutMillis, timeoutBlock, continuation);
               } catch (TimeoutCancellationException timeoutException) {
                  Bes2BduAdapterImpl.LOGGER.warn("Timeout waiting for gear box information.");
                  return Unit.INSTANCE;
               }

               if (timeoutResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            }
            case 1:
               try {
                  ResultKt.throwOnFailure($result);
                  break;
               } catch (TimeoutCancellationException timeoutException) {
                  Bes2BduAdapterImpl.LOGGER.warn("Timeout waiting for gear box information.");
                  return Unit.INSTANCE;
               }
            case 2:
               try {
                  ResultKt.throwOnFailure($result);
               } catch (TimeoutCancellationException timeoutException) {
                  Bes2BduAdapterImpl.LOGGER.warn("Timeout waiting for gear box information.");
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Object readResult;
         try {
            Bes2BduAdapterImpl adapter = this.this$0;
            Continuation continuation = this;
            this.label = 2;
            readResult = Bes2BduAdapterImpl.access$readGearBoxProperties(adapter, continuation);
         } catch (TimeoutCancellationException timeoutException) {
            Bes2BduAdapterImpl.LOGGER.warn("Timeout waiting for gear box information.");
            return Unit.INSTANCE;
         }

         if (readResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1 receiverContinuation = new Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1(this.this$0, $completion);
         receiverContinuation.L$0 = value;
         return (Continuation)receiverContinuation;
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }

      @DebugMetadata(
         f = "Bes2BduAdapterImpl.kt",
         l = 367,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl$startGearBoxPropertiesReceiver$1$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class $1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final Deferred<Unit> $deferredGearBoxPropertiesReceived;

         $1(Deferred $deferredGearBoxPropertiesReceived, Continuation $completion) {
            super(2, $completion);
            this.$deferredGearBoxPropertiesReceived = $deferredGearBoxPropertiesReceived;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Deferred deferred = this.$deferredGearBoxPropertiesReceived;
                  Continuation continuation = this;
                  this.label = 1;
                  if (deferred.await(continuation) == coroutineSuspended) {
                     return coroutineSuspended;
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
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation)new Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1.$1(this.$deferredGearBoxPropertiesReceived, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1.$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }

      @DebugMetadata(
         f = "Bes2BduAdapterImpl.kt",
         l = 364,
         i = {},
         s = {},
         n = {},
         m = "invokeSuspend",
         c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.Bes2BduAdapterImpl$startGearBoxPropertiesReceiver$1$deferredGearBoxPropertiesReceived$1"
      )
      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
         d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
      )
      static final class deferredGearBoxPropertiesReceived$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
         int label;
         final Bes2BduAdapterImpl this$0;

         deferredGearBoxPropertiesReceived$1(Bes2BduAdapterImpl $receiver, Continuation $completion) {
            super(2, $completion);
            this.this$0 = $receiver;
         }

         @Nullable
         @Override
         public final Object invokeSuspend(@NotNull Object $result) {
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Bes2BduAdapterImpl adapter = this.this$0;
                  Continuation continuation = this;
                  this.label = 1;
                  if (Bes2BduAdapterImpl.access$awaitGearBoxPropertiesReceived(adapter, continuation) == coroutineSuspended) {
                     return coroutineSuspended;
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
         public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
            return (Continuation)new Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1.deferredGearBoxPropertiesReceived$1(this.this$0, $completion);
         }

         @Nullable
         public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
            return ((Bes2BduAdapterImpl.startGearBoxPropertiesReceiver$1.deferredGearBoxPropertiesReceived$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      private WhenMappings() {
      }

      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.values().length];
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_COMFORT_LINE.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_PERFORMANCE_LINE.ordinal()] = 2;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_X_LINE.ordinal()] = 3;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_ACTIVE40_GEN3.ordinal()] = 4;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_ACTIVE50_GEN3.ordinal()] = 5;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_PERFORMANCE_GEN3_LINE.ordinal()] = 6;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_X_GEN4_LINE.ordinal()] = 7;
         mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine.PRDL_PERFORMANCE_GEN4_LINE.ordinal()] = 8;
         $EnumSwitchMapping$0 = mapping;
      }
   }
}
