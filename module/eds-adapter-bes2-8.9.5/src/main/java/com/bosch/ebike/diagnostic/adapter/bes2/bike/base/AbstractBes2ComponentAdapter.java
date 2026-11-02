package com.bosch.ebike.diagnostic.adapter.bes2.bike.base;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2Gateway;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewaySharedView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2ComponentAddresses;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.DtcResponse;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.KeyResponse;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.SeedResponse;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssueMetaData;
import com.bosch.ebike.diagnostic.base.domain.service.common.issues.IssueDetailsProvider;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.either.KEitherUtilsKt;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.common.service.CoroutineUtils;
import com.bosch.ebike.diagnostic.common.service.IService;
import com.bosch.ebike.diagnostic.domain.systemstate.SystemStateService;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.service.bes2.Bes2ComponentAdapter;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.bosch.ebike.diagnostic.service.bes2.security.api.SecurityApi;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.sequences.SequencesKt;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.apache.log4j.Level;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000 \u00be\u0001*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u00be\u0001B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0002\u0010\nJ\b\u0010~\u001a\u00020\u007fH\u0014J'\u0010\u0080\u0001\u001a\u00020\u007f2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\b\u0010\u0083\u0001\u001a\u00030\u0084\u0001H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0085\u0001J!\u0010\u0086\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020\u007f0\u0087\u0001H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J!\u0010\u008a\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u0088\u0001\u0012\u0004\u0012\u00020\u007f0\u0087\u0001H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J\u0013\u0010\u008b\u0001\u001a\u00020\u007fH\u00a4@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J\u0013\u0010\u008c\u0001\u001a\u00020\u007fH\u00a4@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J\t\u0010\u008d\u0001\u001a\u00020\u007fH\u0014J\u0013\u0010\u008e\u0001\u001a\u00020\u007fH\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J\u0013\u0010\u008f\u0001\u001a\u00020\u007fH\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J\u0013\u0010\u0090\u0001\u001a\u00020\u007fH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J\t\u0010\u0091\u0001\u001a\u00020\u007fH\u0016J\f\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0004J\u001e\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00190\b2\u000e\u0010\u0093\u0001\u001a\t\u0012\u0005\u0012\u00030\u0094\u00010\bH\u0002J\u0014\u0010\u0095\u0001\u001a\u00030\u0084\u00012\b\u0010j\u001a\u0004\u0018\u00010 H$J\t\u0010\u0096\u0001\u001a\u00020\u007fH&J\t\u0010\u0097\u0001\u001a\u00020\u007fH&J\t\u0010\u0098\u0001\u001a\u00020\u007fH\u0016J5\u0010\u0099\u0001\u001a\u00020\u007f2!\b\u0002\u0010\u009a\u0001\u001a\u001a\b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u007f0\u009c\u0001\u0012\u0006\u0012\u0004\u0018\u00010<0\u009b\u0001H\u0004\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u009d\u0001J\t\u0010\u009e\u0001\u001a\u00020\u007fH\u0014J\u001d\u0010\u009f\u0001\u001a\u00020\u007f2\b\u0010\u00a0\u0001\u001a\u00030\u00a1\u0001H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00a2\u0001J\u0013\u0010\u00a3\u0001\u001a\u00020\u007fH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J\u0013\u0010\u00a4\u0001\u001a\u00020\u007fH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0089\u0001J?\u0010\u00a5\u0001\u001a\u00020\u007f\"\b\b\u0001\u0010\u0001*\u00020<2\b\u0010\u00a6\u0001\u001a\u00030\u00a7\u00012\r\u0010\u00a8\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00010/H\u0084@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u00a9\u0001\u0010\u00aa\u0001JH\u0010\u00ab\u0001\u001a\u00020\u007f\"\b\b\u0001\u0010\u0001*\u00020<2\b\u0010\u00a6\u0001\u001a\u00030\u00a7\u00012\r\u0010\u00a8\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00010/2\u0007\u0010\u00ac\u0001\u001a\u0002H\u0001H\u0084@\u00f8\u0001\u0001\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0006\b\u00ad\u0001\u0010\u00ae\u0001J.\u0010\u00af\u0001\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0001\u0010\u0001*\u00020<2\r\u0010\u00a8\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00010/H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00b0\u0001J\u0014\u0010\u00b1\u0001\u001a\u00020\u007f2\u000b\u0010\u00a8\u0001\u001a\u0006\u0012\u0002\b\u00030/J2\u0010\u00b1\u0001\u001a\u00020\u007f\"\b\b\u0001\u0010\u0001*\u00020<2\u000f\u0010\u00b2\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\f2\u000e\u0010\u00b3\u0001\u001a\t\u0012\u0004\u0012\u0002H\u00010\u00b4\u0001J\u001a\u0010\u00b5\u0001\u001a\u00020\u007f2\u0011\u0010\u00b6\u0001\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030/0@J*\u0010\u00b7\u0001\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0001\u0010\u0001*\u00020<2\r\u0010\u00a8\u0001\u001a\b\u0012\u0004\u0012\u0002H\u00010/H\u0002\u00a2\u0006\u0003\u0010\u00b8\u0001J\u0013\u0010\u00b9\u0001\u001a\u00020\r2\b\u0010j\u001a\u0004\u0018\u00010 H\u0014J\u001d\u0010\u00ba\u0001\u001a\u00020\r2\b\u0010\u00bb\u0001\u001a\u00030\u00bc\u0001H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u00bd\u0001R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\fX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\b0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\fX\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u000fR\u0016\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00028\u0000X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b*\u0010+R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b-\u0010+R!\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110/8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b2\u00103\u001a\u0004\b0\u00101R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00140)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b5\u0010+R\u001e\u00108\u001a\u0002072\u0006\u00106\u001a\u000207@BX\u0084\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0014\u0010;\u001a\u00020<X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010>R\u0018\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030/0@X\u0082\u0004\u00a2\u0006\u0002\n\u0000R!\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00110/8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bC\u00103\u001a\u0004\bB\u00101R!\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00160/8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bF\u00103\u001a\u0004\bE\u00101R!\u0010G\u001a\b\u0012\u0004\u0012\u00020 0/8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bI\u00103\u001a\u0004\bH\u00101R!\u0010J\u001a\b\u0012\u0004\u0012\u00020#0/8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bL\u00103\u001a\u0004\bK\u00101R!\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00160/8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bO\u00103\u001a\u0004\bN\u00101R\u001e\u0010P\u001a\u00020Q8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bW\u0010+R!\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00160/8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\bZ\u00103\u001a\u0004\bY\u00101R\u001c\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b[\u0010+R\u001e\u0010\\\u001a\u00020]8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\b0)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bc\u0010+R\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\be\u0010+R\u001a\u0010f\u001a\b\u0012\u0004\u0012\u00020\u001d0)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bg\u0010+R\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bi\u0010+R\u001c\u0010j\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bk\u0010+R!\u0010l\u001a\b\u0012\u0004\u0012\u00020 0/8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\bn\u00103\u001a\u0004\bm\u00101R\u0012\u0010o\u001a\u00020p8\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u001c\u0010q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\br\u0010+R\u001e\u0010s\u001a\u00020t8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR\u001c\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160)8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\bz\u0010+R!\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00160/8DX\u0084\u0084\u0002\u00a2\u0006\f\n\u0004\b}\u00103\u001a\u0004\b|\u00101R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\u00bf\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2ComponentAdapter;",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentAdapter;",
         "systemStateService",
         "Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;",
         "dependencies",
         "",
         "Lcom/bosch/ebike/diagnostic/common/service/IService;",
         "(Lcom/bosch/ebike/diagnostic/domain/systemstate/SystemStateService;Ljava/util/List;)V",
         "_componentConnectedAndReadOut",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "get_componentConnectedAndReadOut",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "_componentType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "get_componentType",
         "_connectedState",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "_hardwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "_isSampleSoftware",
         "_issues",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "_manufacturingDate",
         "Ljava/time/LocalDate;",
         "_openRequestCount",
         "",
         "get_openRequestCount",
         "_partNumber",
         "",
         "_productCode",
         "_serialNumber",
         "",
         "_softwareVersion",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "componentConnectedAndReadOut",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getComponentConnectedAndReadOut",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "componentType",
         "getComponentType",
         "componentTypeMapping",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
         "getComponentTypeMapping",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
         "componentTypeMapping$delegate",
         "Lkotlin/Lazy;",
         "connectedState",
         "getConnectedState",
         "<set-?>",
         "Lkotlinx/coroutines/CompletableJob;",
         "currentReadContext",
         "getCurrentReadContext",
         "()Lkotlinx/coroutines/CompletableJob;",
         "currentReadContextMutex",
         "",
         "getCurrentReadContextMutex",
         "()Ljava/lang/Object;",
         "dataPointMappings",
         "",
         "fblComponentTypeMapping",
         "getFblComponentTypeMapping",
         "fblComponentTypeMapping$delegate",
         "fblHardwareVersionMapping",
         "getFblHardwareVersionMapping",
         "fblHardwareVersionMapping$delegate",
         "fblPartNumberMapping",
         "getFblPartNumberMapping",
         "fblPartNumberMapping$delegate",
         "fblSerialNumberMapping",
         "getFblSerialNumberMapping",
         "fblSerialNumberMapping$delegate",
         "fblSoftwareVersionMapping",
         "getFblSoftwareVersionMapping",
         "fblSoftwareVersionMapping$delegate",
         "gateway",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewaySharedView;",
         "getGateway",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewaySharedView;",
         "setGateway",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewaySharedView;)V",
         "hardwareVersion",
         "getHardwareVersion",
         "hardwareVersionMapping",
         "getHardwareVersionMapping",
         "hardwareVersionMapping$delegate",
         "isSampleSoftware",
         "issueDetailsProvider",
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueDetailsProvider;",
         "getIssueDetailsProvider",
         "()Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueDetailsProvider;",
         "setIssueDetailsProvider",
         "(Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueDetailsProvider;)V",
         "issues",
         "getIssues",
         "manufacturingDate",
         "getManufacturingDate",
         "openRequestCount",
         "getOpenRequestCount",
         "partNumber",
         "getPartNumber",
         "productCode",
         "getProductCode",
         "productCodeMapping",
         "getProductCodeMapping",
         "productCodeMapping$delegate",
         "securityApi",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/SecurityApi;",
         "serialNumber",
         "getSerialNumber",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "setSettings",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "softwareVersion",
         "getSoftwareVersion",
         "softwareVersionMapping",
         "getSoftwareVersionMapping",
         "softwareVersionMapping$delegate",
         "afterBaseDisconnected",
         "",
         "authenticate",
         "level",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
         "obcDeviceType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "clearAndReadErrorMemory",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "clearErrorMemory",
         "doFblIdentificationReading",
         "doFblInitialization",
         "doInit",
         "doOnApplicationConnected",
         "doOnBootloaderConnected",
         "doOnComponentConnected",
         "doShutdown",
         "getAccessLevelForUserState",
         "dtcResponses",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/DtcResponse;",
         "getObcDeviceType",
         "logComponentInformation",
         "onBes2BikeConnected",
         "onBes2BikeDisconnected",
         "onComponentConnected",
         "continuation",
         "Lkotlin/Function1;",
         "Lkotlin/coroutines/Continuation;",
         "(Lkotlin/jvm/functions/Function1;)V",
         "onComponentDisconnected",
         "onConnectedInContext",
         "context",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentContext;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readDatapointMappings",
         "readErrorMemory",
         "readFromEeprom",
         "eepromId",
         "Lkotlin/UShort;",
         "mapping",
         "readFromEeprom-_TFR7lA",
         "(SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readFromEepromWithFallback",
         "fallback",
         "readFromEepromWithFallback-k_pLkZQ",
         "(SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readUdsDataPoint",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "registerDataPoint",
         "serviceDp",
         "udsDefinition",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
         "registerDataPoints",
         "mappings",
         "resetDataPoint",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;)Ljava/lang/Object;",
         "skipAuthenticate",
         "startSession",
         "session",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/UdsSession;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/UdsSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-adapter-bes2"
   }
)
public abstract class AbstractBes2ComponentAdapter<T extends Bes2ComponentAddresses> extends AbstractService implements Bes2ComponentAdapter {
   @NotNull
   public static final AbstractBes2ComponentAdapter.Companion Companion = new AbstractBes2ComponentAdapter.Companion(null);
   @NotNull
   private final SystemStateService systemStateService;
   @Inject
   protected Bes2GatewaySharedView gateway;
   @Inject
   private SecurityApi securityApi;
   @Inject
   public Settings settings;
   @Inject
   public IssueDetailsProvider issueDetailsProvider;
   @NotNull
   private final MutableStateFlow<EConnectedState> _connectedState;
   @NotNull
   private final MutableStateFlow<Boolean> _componentConnectedAndReadOut;
   @NotNull
   private final MutableStateFlow<Integer> _openRequestCount;
   @NotNull
   private final MutableStateFlow<Bes2ComponentType> _componentType;
   @NotNull
   private final MutableStateFlow<byte[]> _serialNumber;
   @NotNull
   private final MutableStateFlow<String> _productCode;
   @NotNull
   private final MutableStateFlow<String> _partNumber;
   @NotNull
   private final MutableStateFlow<LocalDate> _manufacturingDate;
   @NotNull
   private final MutableStateFlow<Semver> _hardwareVersion;
   @NotNull
   private final MutableStateFlow<Semver> _softwareVersion;
   @NotNull
   private final MutableStateFlow<Boolean> _isSampleSoftware;
   @NotNull
   private final MutableStateFlow<List<BikeComponentIssue>> _issues;
   @NotNull
   private final List<UdsDataPointMapping<?>> dataPointMappings;
   @NotNull
   private final Lazy productCodeMapping$delegate;
   @NotNull
   private final Lazy componentTypeMapping$delegate;
   @NotNull
   private final Lazy hardwareVersionMapping$delegate;
   @NotNull
   private final Lazy softwareVersionMapping$delegate;
   @NotNull
   private final Lazy fblComponentTypeMapping$delegate;
   @NotNull
   private final Lazy fblSoftwareVersionMapping$delegate;
   @NotNull
   private final Lazy fblHardwareVersionMapping$delegate;
   @NotNull
   private final Lazy fblSerialNumberMapping$delegate;
   @NotNull
   private final Lazy fblPartNumberMapping$delegate;
   @NotNull
   private final Object currentReadContextMutex;
   @NotNull
   private CompletableJob currentReadContext;
   private static final Logger LOGGER = LoggerFactory.getLogger(AbstractBes2ComponentAdapter.class);

   public AbstractBes2ComponentAdapter(@NotNull SystemStateService systemStateService, @NotNull List<? extends IService> dependencies) {
      super(CollectionsKt.plus(dependencies, systemStateService));
      Intrinsics.checkNotNullParameter(systemStateService, "systemStateService");
      Intrinsics.checkNotNullParameter(dependencies, "dependencies");
      this.systemStateService = systemStateService;
      this._connectedState = AbstractService.Companion.state(EConnectedState.DISCONNECTED);
      this._componentConnectedAndReadOut = AbstractService.Companion.state(false);
      this._openRequestCount = AbstractService.Companion.state(0);
      this._componentType = AbstractService.Companion.state();
      this._serialNumber = AbstractService.Companion.state();
      this._productCode = AbstractService.Companion.state();
      this._partNumber = AbstractService.Companion.state();
      this._manufacturingDate = AbstractService.Companion.state();
      this._hardwareVersion = AbstractService.Companion.state();
      this._softwareVersion = AbstractService.Companion.state();
      this._isSampleSoftware = AbstractService.Companion.state();
      this._issues = AbstractService.Companion.state();
      this.dataPointMappings = new ArrayList<>();
      this.productCodeMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.productCodeMapping$2(this));
      this.componentTypeMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.componentTypeMapping$2(this));
      this.hardwareVersionMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.hardwareVersionMapping$2(this));
      this.softwareVersionMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.softwareVersionMapping$2(this));
      this.fblComponentTypeMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.fblComponentTypeMapping$2(this));
      this.fblSoftwareVersionMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.fblSoftwareVersionMapping$2(this));
      this.fblHardwareVersionMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.fblHardwareVersionMapping$2(this));
      this.fblSerialNumberMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.fblSerialNumberMapping$2(this));
      this.fblPartNumberMapping$delegate = LazyKt.lazy(new AbstractBes2ComponentAdapter.fblPartNumberMapping$2(this));
      this.currentReadContextMutex = new Object();
      this.currentReadContext = KotlinBruecke.JobKt_Job$default(null, 1, null);
   }

   @NotNull
   protected final Bes2GatewaySharedView getGateway() {
      if (this.gateway != null) {
         return this.gateway;
      }

      Intrinsics.throwUninitializedPropertyAccessException("gateway");
      return null;
   }

   protected final void setGateway(@NotNull Bes2GatewaySharedView $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.gateway = $set$$$;
   }

   @NotNull
   public final Settings getSettings() {
      if (this.settings != null) {
         return this.settings;
      }

      Intrinsics.throwUninitializedPropertyAccessException("settings");
      return null;
   }

   public final void setSettings(@NotNull Settings $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.settings = $set$$$;
   }

   @NotNull
   public final IssueDetailsProvider getIssueDetailsProvider() {
      if (this.issueDetailsProvider != null) {
         return this.issueDetailsProvider;
      }

      Intrinsics.throwUninitializedPropertyAccessException("issueDetailsProvider");
      return null;
   }

   public final void setIssueDetailsProvider(@NotNull IssueDetailsProvider $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.issueDetailsProvider = $set$$$;
   }

   @NotNull
   public abstract T getBase();

   @NotNull
   @Override
   public StateFlow<EConnectedState> getConnectedState() {
      return FlowKt.asStateFlow(this._connectedState);
   }

   @NotNull
   protected final MutableStateFlow<Boolean> get_componentConnectedAndReadOut() {
      return this._componentConnectedAndReadOut;
   }

   @NotNull
   @Override
   public StateFlow<Boolean> getComponentConnectedAndReadOut() {
      return FlowKt.asStateFlow(this._componentConnectedAndReadOut);
   }

   @NotNull
   protected final MutableStateFlow<Integer> get_openRequestCount() {
      return this._openRequestCount;
   }

   @NotNull
   @Override
   public StateFlow<Integer> getOpenRequestCount() {
      return FlowKt.asStateFlow(this._openRequestCount);
   }

   @NotNull
   protected final MutableStateFlow<Bes2ComponentType> get_componentType() {
      return this._componentType;
   }

   @NotNull
   @Override
   public StateFlow<Bes2ComponentType> getComponentType() {
      return FlowKt.asStateFlow(this._componentType);
   }

   @NotNull
   @Override
   public StateFlow<byte[]> getSerialNumber() {
      return FlowKt.asStateFlow(this._serialNumber);
   }

   @NotNull
   @Override
   public StateFlow<String> getProductCode() {
      return FlowKt.asStateFlow(this._productCode);
   }

   @NotNull
   @Override
   public StateFlow<String> getPartNumber() {
      return FlowKt.asStateFlow(this._partNumber);
   }

   @NotNull
   @Override
   public StateFlow<LocalDate> getManufacturingDate() {
      return FlowKt.asStateFlow(this._manufacturingDate);
   }

   @NotNull
   @Override
   public StateFlow<Semver> getHardwareVersion() {
      return FlowKt.asStateFlow(this._hardwareVersion);
   }

   @NotNull
   @Override
   public StateFlow<Semver> getSoftwareVersion() {
      return FlowKt.asStateFlow(this._softwareVersion);
   }

   @NotNull
   @Override
   public StateFlow<Boolean> isSampleSoftware() {
      return FlowKt.asStateFlow(this._isSampleSoftware);
   }

   @NotNull
   @Override
   public StateFlow<List<BikeComponentIssue>> getIssues() {
      return FlowKt.asStateFlow(this._issues);
   }

   private final UdsDataPointMapping<String> getProductCodeMapping() {
      Lazy productCodeMappingDelegate = this.productCodeMapping$delegate;
      return (UdsDataPointMapping<String>)productCodeMappingDelegate.getValue();
   }

   @NotNull
   protected final UdsDataPointMapping<Bes2ComponentType> getComponentTypeMapping() {
      Lazy componentTypeMappingDelegate = this.componentTypeMapping$delegate;
      return (UdsDataPointMapping<Bes2ComponentType>)componentTypeMappingDelegate.getValue();
   }

   @NotNull
   protected final UdsDataPointMapping<Semver> getHardwareVersionMapping() {
      Lazy hardwareVersionMappingDelegate = this.hardwareVersionMapping$delegate;
      return (UdsDataPointMapping<Semver>)hardwareVersionMappingDelegate.getValue();
   }

   @NotNull
   protected final UdsDataPointMapping<Semver> getSoftwareVersionMapping() {
      Lazy softwareVersionMappingDelegate = this.softwareVersionMapping$delegate;
      return (UdsDataPointMapping<Semver>)softwareVersionMappingDelegate.getValue();
   }

   @NotNull
   protected final UdsDataPointMapping<Bes2ComponentType> getFblComponentTypeMapping() {
      Lazy fblComponentTypeMappingDelegate = this.fblComponentTypeMapping$delegate;
      return (UdsDataPointMapping<Bes2ComponentType>)fblComponentTypeMappingDelegate.getValue();
   }

   @NotNull
   protected final UdsDataPointMapping<Semver> getFblSoftwareVersionMapping() {
      Lazy fblSoftwareVersionMappingDelegate = this.fblSoftwareVersionMapping$delegate;
      return (UdsDataPointMapping<Semver>)fblSoftwareVersionMappingDelegate.getValue();
   }

   @NotNull
   protected final UdsDataPointMapping<Semver> getFblHardwareVersionMapping() {
      Lazy fblHardwareVersionMappingDelegate = this.fblHardwareVersionMapping$delegate;
      return (UdsDataPointMapping<Semver>)fblHardwareVersionMappingDelegate.getValue();
   }

   @NotNull
   protected final UdsDataPointMapping<byte[]> getFblSerialNumberMapping() {
      Lazy fblSerialNumberMappingDelegate = this.fblSerialNumberMapping$delegate;
      return (UdsDataPointMapping<byte[]>)fblSerialNumberMappingDelegate.getValue();
   }

   @NotNull
   protected final UdsDataPointMapping<String> getFblPartNumberMapping() {
      Lazy fblPartNumberMappingDelegate = this.fblPartNumberMapping$delegate;
      return (UdsDataPointMapping<String>)fblPartNumberMappingDelegate.getValue();
   }

   @NotNull
   protected final Object getCurrentReadContextMutex() {
      return this.currentReadContextMutex;
   }

   @NotNull
   protected final CompletableJob getCurrentReadContext() {
      return this.currentReadContext;
   }

   public abstract void logComponentInformation();

   @Override
   protected void doInit() {
      Collection destination = this.dataPointMappings;
      UdsDataPointMapping[] sequence = new UdsDataPointMapping[]{
         new UdsDataPointMapping(this._componentType, this.getBase().getComponentType(), null, 4, null),
         this.getSoftwareVersionMapping(),
         this.getHardwareVersionMapping(),
         new UdsDataPointMapping(this._serialNumber, this.getBase().getSerialNumber(), null, 4, null),
         new UdsDataPointMapping(this._partNumber, this.getBase().getPartNumber(), null, 4, null),
         new UdsDataPointMapping(this._manufacturingDate, this.getBase().getManufacturingDate(), null, 4, null),
         new UdsDataPointMapping(this._isSampleSoftware, this.getBase().isSampleSoftware(), null, 4, null)
      };
      CollectionsKt.addAll(destination, SequencesKt.sequenceOf(sequence));
   }

   @Override
   public void doShutdown() {
      super.doShutdown();
      KotlinBruecke.Job_DefaultImpls_cancel$default(this.currentReadContext, null, 1, null);
   }

   public final void registerDataPoint(@NotNull UdsDataPointMapping<?> mapping) {
      Intrinsics.checkNotNullParameter(mapping, "mapping");
      this.dataPointMappings.add(mapping);
   }

   public final void registerDataPoints(@NotNull List<UdsDataPointMapping<?>> mappings) {
      Intrinsics.checkNotNullParameter(mappings, "mappings");
      CollectionsKt.addAll(this.dataPointMappings, mappings);
   }

   public final <T> void registerDataPoint(@NotNull MutableStateFlow<T> serviceDp, @NotNull Bes2UdsDataPoint.IReadable<T> udsDefinition) {
      Intrinsics.checkNotNullParameter(serviceDp, "serviceDp");
      Intrinsics.checkNotNullParameter(udsDefinition, "udsDefinition");
      this.registerDataPoint(new UdsDataPointMapping(serviceDp, udsDefinition, null, 4, null));
   }

   public abstract void onBes2BikeConnected();

   public void onBes2BikeDisconnected() {
      this.onComponentDisconnected();
   }

   @NotNull
   protected abstract Bes2Device getObcDeviceType(@Nullable String productCode);

   // $VF: Extended synchronized range to monitorexit
   protected final void onComponentConnected(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> continuation) {
      Intrinsics.checkNotNullParameter(continuation, "continuation");
      synchronized (this.currentReadContextMutex) {
         Job launchedJob = KotlinBruecke.BuildersKt_launch$default(
            this.getScope(),
            this.currentReadContext.plus(this.getIo()),
            null,
            new AbstractBes2ComponentAdapter.onComponentConnected$2$1(this, continuation, null),
            2,
            null
         );
      }
   }

   public static void onComponentConnected$default(AbstractBes2ComponentAdapter $this, Function1 continuation, int mask, Object marker) {
      if (marker != null) {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onComponentConnected");
      }

      if ((mask & 1) != 0) {
         continuation = new AbstractBes2ComponentAdapter.onComponentConnected$1(null);
      }

      $this.onComponentConnected(continuation);
   }

   private final Object doOnComponentConnected(Continuation<? super Unit> $completion) {
      AbstractBes2ComponentAdapter.doOnComponentConnected$1 $continuation;
      label27: {
         if ($completion instanceof AbstractBes2ComponentAdapter.doOnComponentConnected$1) {
            $continuation = (AbstractBes2ComponentAdapter.doOnComponentConnected$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.doOnComponentConnected$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object readResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2GatewaySharedView gateway = this.getGateway();
            Bes2UdsDataPoint.IReadable contextDataPoint = this.getBase().getContext();
            $continuation.L$0 = this;
            $continuation.label = 1;
            readResult = gateway.read(contextDataPoint, $continuation);
            if (readResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            readResult = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return Unit.INSTANCE;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either context = (Either)readResult;
      context.handleLeft(EitherUtils.log(LOGGER, "Error reading component context, assuming application mode"));
      Object defaultContext = context.orElse(Bes2ComponentContext.APPLICATION);
      Intrinsics.checkNotNullExpressionValue(defaultContext, "context.orElse(Bes2ComponentContext.APPLICATION)");
      Bes2ComponentContext componentContext = (Bes2ComponentContext)defaultContext;
      $continuation.L$0 = null;
      $continuation.label = 2;
      return this.onConnectedInContext(componentContext, $continuation) == coroutineSuspended ? coroutineSuspended : Unit.INSTANCE;
   }

   @Nullable
   protected final Object onConnectedInContext(@NotNull Bes2ComponentContext context, @NotNull Continuation<? super Unit> $completion) {
      if (context == Bes2ComponentContext.BOOTLOADER) {
         Object bootloaderResult = this.doOnBootloaderConnected($completion);
         return bootloaderResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? bootloaderResult : Unit.INSTANCE;
      } else {
         Object applicationResult = this.doOnApplicationConnected($completion);
         return applicationResult == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? applicationResult : Unit.INSTANCE;
      }
   }

   @Nullable
   protected final Object doOnBootloaderConnected(@NotNull Continuation<? super Unit> $completion) {
      AbstractBes2ComponentAdapter.doOnBootloaderConnected$1 $continuation;
      label27: {
         if ($completion instanceof AbstractBes2ComponentAdapter.doOnBootloaderConnected$1) {
            $continuation = (AbstractBes2ComponentAdapter.doOnBootloaderConnected$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.doOnBootloaderConnected$1(this, $completion);
      }

      label22: {
         Object $result = $continuation.result;
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               this._connectedState.setValue(EConnectedState.BOOTLOADER);
               $continuation.L$0 = this;
               $continuation.label = 1;
               if (this.doFblInitialization($continuation) == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:

               ResultKt.throwOnFailure($result);
               break;
            case 2:

               ResultKt.throwOnFailure($result);
               break label22;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         $continuation.L$0 = this;
         $continuation.label = 2;
         if (this.doFblIdentificationReading($continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      this._componentConnectedAndReadOut.setValue(Boxing.boxBoolean(true));
      return Unit.INSTANCE;
   }

   @Nullable
   protected abstract Object doFblInitialization(@NotNull Continuation<? super Unit> $completion);

   @Nullable
   protected abstract Object doFblIdentificationReading(@NotNull Continuation<? super Unit> $completion);

   @Nullable
   protected final <T> Object readFromEeprom$_TFR7lA(short eepromId, @NotNull UdsDataPointMapping<T> mapping, @NotNull Continuation<? super Unit> $completion) {
      AbstractBes2ComponentAdapter.readFromEeprom$1 $continuation;
      label43: {
         if ($completion instanceof AbstractBes2ComponentAdapter.readFromEeprom$1) {
            $continuation = (AbstractBes2ComponentAdapter.readFromEeprom$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label43;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.readFromEeprom$1(this, $completion);
      }

      label47: {
         Object $result = $continuation.result;
         Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         Object writeCallResult;
         switch ($continuation.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2GatewaySharedView gateway = this.getGateway();
               Bes2UdsDataPoint.IWritable eepromManagerIdDataPoint = this.getBase().getEepromManagerId();
               UShort eepromIdValue = KotlinBruecke.UShort_box$impl((short)eepromId);
               $continuation.L$0 = this;
               $continuation.L$1 = mapping;
               $continuation.label = 1;
               writeCallResult = gateway.write(eepromManagerIdDataPoint, eepromIdValue, $continuation);
               if (writeCallResult == coroutineSuspended) {
                  return coroutineSuspended;
               }
               break;
            case 1:
               mapping = (UdsDataPointMapping)$continuation.L$1;

               ResultKt.throwOnFailure($result);
               writeCallResult = $result;
               break;
            case 2:

               ResultKt.throwOnFailure($result);
               break label47;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Either writeResult = (Either)writeCallResult;
         if (writeResult.isRight()) {
            $continuation.L$0 = this;
            $continuation.L$1 = null;
            $continuation.label = 2;
            if (this.readUdsDataPoint(mapping, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }
      }

      MutableStateFlow $this$update$iv = this._openRequestCount;
      int $i$f$update = 0;

      Object prevValue$iv;
      Object nextValue$iv;
      do {
         prevValue$iv = $this$update$iv.getValue();
         int it$iv = ((Number)prevValue$iv).intValue();
         nextValue$iv = Boxing.boxInt(it$iv - 1);
      } while (!$this$update$iv.compareAndSet(prevValue$iv, nextValue$iv));

      return Unit.INSTANCE;
   }

   @Nullable
   protected final <T> Object readFromEepromWithFallback$k_pLkZQ(
      short eepromId, @NotNull UdsDataPointMapping<T> mapping, @NotNull T fallback, @NotNull Continuation<? super Unit> $completion
   ) {
      AbstractBes2ComponentAdapter.readFromEepromWithFallback$1 $continuation;
      label24: {
         if ($completion instanceof AbstractBes2ComponentAdapter.readFromEepromWithFallback$1) {
            $continuation = (AbstractBes2ComponentAdapter.readFromEepromWithFallback$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label24;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.readFromEepromWithFallback$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            short eepromIdValue = (short)eepromId;
            $continuation.L$0 = mapping;
            $continuation.L$1 = fallback;
            $continuation.label = 1;
            if (this.readFromEeprom$_TFR7lA(eepromIdValue, mapping, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            fallback = (T)$continuation.L$1;
            mapping = (UdsDataPointMapping)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      if (mapping.getServiceDp().getValue() == null) {
         mapping.getServiceDp().setValue(fallback);
      }

      return Unit.INSTANCE;
   }

   @Nullable
   protected final Object doOnApplicationConnected(@NotNull Continuation<? super Unit> $completion) {
      AbstractBes2ComponentAdapter.doOnApplicationConnected$1 $continuation;
      label73: {
         if ($completion instanceof AbstractBes2ComponentAdapter.doOnApplicationConnected$1) {
            $continuation = (AbstractBes2ComponentAdapter.doOnApplicationConnected$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label73;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.doOnApplicationConnected$1(this, $completion);
      }

      label85: {
         Object coroutineSuspended;
         label86: {
            label76: {
               Object suspendResult;
               label77: {
                  Object $result = $continuation.result;
                  coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  switch ($continuation.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        this._connectedState.setValue(EConnectedState.APPLICATION);
                        UdsSession extendedSession = UdsSession.EXTENDED_SESSION;
                        $continuation.L$0 = this;
                        $continuation.label = 1;
                        suspendResult = this.startSession(extendedSession, $continuation);
                        if (suspendResult == coroutineSuspended) {
                           return coroutineSuspended;
                        }
                        break;
                     case 1:

                        ResultKt.throwOnFailure($result);
                        suspendResult = $result;
                        break;
                     case 2:

                        ResultKt.throwOnFailure($result);
                        suspendResult = $result;
                        break label77;
                     case 3:

                        ResultKt.throwOnFailure($result);
                        break label76;
                     case 4:

                        ResultKt.throwOnFailure($result);
                        break label86;
                     case 5:

                        ResultKt.throwOnFailure($result);
                        break label85;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  if (!(Boolean)suspendResult) {
                     return Unit.INSTANCE;
                  }

                  UdsDataPointMapping productCodeMapping = this.getProductCodeMapping();
                  $continuation.L$0 = this;
                  $continuation.label = 2;
                  suspendResult = this.readUdsDataPoint(productCodeMapping, $continuation);
                  if (suspendResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
               }

               String productCode = (String)suspendResult;
               if (!this.skipAuthenticate(productCode)) {
                  AccessLevel accessLevel = this.getAccessLevelForUserState();
                  if (accessLevel != null) {
                     AccessLevel level = accessLevel;
                     Bes2Device obcDeviceType = this.getObcDeviceType(productCode);
                     $continuation.L$0 = this;
                     $continuation.label = 3;
                     if (this.authenticate(level, obcDeviceType, $continuation) == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                  }
               }
            }

            $continuation.L$0 = this;
            $continuation.label = 4;
            if (this.readDatapointMappings($continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         $continuation.L$0 = this;
         $continuation.label = 5;
         if (this.readErrorMemory($continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }
      }

      this.logComponentInformation();
      return Unit.INSTANCE;
   }

   protected boolean skipAuthenticate(@Nullable String productCode) {
      return false;
   }

   @Nullable
   protected final Object startSession(@NotNull UdsSession session, @NotNull Continuation<? super Boolean> $completion) {
      AbstractBes2ComponentAdapter.startSession$1 $continuation;
      label20: {
         if ($completion instanceof AbstractBes2ComponentAdapter.startSession$1) {
            $continuation = (AbstractBes2ComponentAdapter.startSession$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.startSession$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object sessionCallResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2GatewaySharedView gateway = this.getGateway();
            Bes2UdsDataPoint.ICallable enterSessionDataPoint = this.getBase().getEnterSession();
            $continuation.L$0 = session;
            $continuation.label = 1;
            sessionCallResult = gateway.call(enterSessionDataPoint, session, $continuation);
            if (sessionCallResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            session = (UdsSession)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            sessionCallResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either sessionResult = (Either)sessionCallResult;
      sessionResult.handleLeft(EitherUtils.log(LOGGER, "Error entering " + session));
      return Boxing.boxBoolean(sessionResult.isRight());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object readDatapointMappings(Continuation<? super Unit> $completion) {
      AbstractBes2ComponentAdapter.readDatapointMappings$1 $continuation;
      label54: {
         if ($completion instanceof AbstractBes2ComponentAdapter.readDatapointMappings$1) {
            $continuation = (AbstractBes2ComponentAdapter.readDatapointMappings$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label54;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.readDatapointMappings$1(this, $completion);
      }

      Iterator prevValue$iv;
      Object coroutineSuspended;
      Object $result = $continuation.result;
      coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      label47:
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            MutableStateFlow $this$update$iv = this._openRequestCount;
            int $i$f$update = 0;

            Object prevValue$iv0;
            Object nextValue$iv;
            do {
               prevValue$iv0 = $this$update$iv.getValue();
               int it$iv = ((Number)prevValue$iv0).intValue();
               nextValue$iv = Boxing.boxInt(it$iv + this.dataPointMappings.size());
            } while (!$this$update$iv.compareAndSet(prevValue$iv0, nextValue$iv));

            Iterable $this$forEach$iv = this.dataPointMappings;
            $i$f$update = 0;
            prevValue$iv = $this$forEach$iv.iterator();
            break;
         }
         case 1: {
            prevValue$iv = (Iterator)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            MutableStateFlow $this$update$iv = this._openRequestCount;
            boolean $i$f$update = false;

            while (true) {
               Object prevValue$ivx = $this$update$iv.getValue();
               int nextValue$iv = ((Number)prevValue$ivx).intValue();
               boolean $i$a$$update$AbstractBes2ComponentAdapter$readDatapointMappings$3$1 = false;
               Integer decrementedCount = Boxing.boxInt(nextValue$iv - 1);
               if ($this$update$iv.compareAndSet(prevValue$ivx, decrementedCount)) {
                  break label47;
               }
            }
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (prevValue$iv.hasNext()) {
         Object element$iv = prevValue$iv.next();
         UdsDataPointMapping it = (UdsDataPointMapping)element$iv;
         $continuation.L$0 = this;
         $continuation.L$1 = prevValue$iv;
         $continuation.label = 1;
         if (this.readUdsDataPoint(it, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }

         MutableStateFlow $this$update$iv = this._openRequestCount;
         int $i$f$update = 0;

         Object prevValue$ivx;
         Object nextValue$iv;
         do {
            prevValue$ivx = $this$update$iv.getValue();
            int it$iv = ((Number)prevValue$ivx).intValue();
            int $i$a$$update$AbstractBes2ComponentAdapter$readDatapointMappings$3$1 = 0;
            nextValue$iv = Boxing.boxInt(it$iv - 1);
         } while (!$this$update$iv.compareAndSet(prevValue$ivx, nextValue$iv));
      }

      return Unit.INSTANCE;
   }

   @Nullable
   protected final AccessLevel getAccessLevelForUserState() {
      boolean isLoggedIn = this.systemStateService.isLoggedInNow();
      if (!isLoggedIn) {
         return null;
      }

      Context userRole = this.systemStateService.getCurrentContextNow();
      Context[] adminContexts = new Context[]{Context.OEM, Context.SP};
      return SetsKt.setOf(adminContexts).contains(userRole) ? AccessLevel.LEVEL2 : AccessLevel.LEVEL1;
   }

   @Nullable
   protected final Object authenticate(@NotNull AccessLevel level, @NotNull Bes2Device obcDeviceType, @NotNull Continuation<? super Unit> $completion) {
      AbstractBes2ComponentAdapter.authenticate$1 $continuation;
      label37: {
         if ($completion instanceof AbstractBes2ComponentAdapter.authenticate$1) {
            $continuation = (AbstractBes2ComponentAdapter.authenticate$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.authenticate$1(this, $completion);
      }

      Either authResult;
      label31: {
         label40: {
            Object $result = $continuation.result;
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Bes2GatewaySharedView seedGateway = this.getGateway();
                  Bes2UdsDataPoint.ICallable requestSeedDataPoint = this.getBase().getRequestSeed();
                  $continuation.L$0 = this;
                  $continuation.L$1 = level;
                  $continuation.L$2 = obcDeviceType;
                  $continuation.label = 1;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 142: invokeinterface call; 147: dup; 148: aload 10;
                  // 150: if_acmpne 190; 190: checkcast Either) - erst nach dem Vergleich mit
                  // COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object seedCallResult = seedGateway.call(requestSeedDataPoint, level, $continuation);
                  if (seedCallResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  authResult = (Either)seedCallResult;
                  break;
               case 1:
                  obcDeviceType = (Bes2Device)$continuation.L$2;
                  level = (AccessLevel)$continuation.L$1;

                  ResultKt.throwOnFailure($result);
                  authResult = (Either)$result;
                  break;
               case 2:

                  ResultKt.throwOnFailure($result);
                  authResult = (Either)$result;
                  break label40;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            final Bes2Device obcDeviceType$final = obcDeviceType;
            authResult = authResult.observeRight(lp$0 -> AbstractBes2ComponentAdapter.authenticate$lambda$6(this, (com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.SeedResponse)lp$0))
               .andThen(lp$0 -> AbstractBes2ComponentAdapter.authenticate$lambda$7(this, obcDeviceType$final, (com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.SeedResponse)lp$0))
               .observeRight(lp$0 -> AbstractBes2ComponentAdapter.authenticate$lambda$8(this, (byte[])lp$0));
            Intrinsics.checkNotNullExpressionValue(authResult, "gateway\n      .call(base\u2026e, Hex.toHexString(it)) }");
            Either $this$andThenKt$iv = authResult;
            if ($this$andThenKt$iv.isLeft()) {
               authResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(authResult, "{\n    this.coerceLeft()\n  }");
               break label31;
            }

            byte[] it = (byte[])$this$andThenKt$iv.getRight();
            Bes2GatewaySharedView keyGateway = this.getGateway();
            Bes2UdsDataPoint.ICallable sendKeyDataPoint = this.getBase().getSendKey();
            Intrinsics.checkNotNullExpressionValue(it, "it");
            KeyResponse keyResponse = new KeyResponse(level, it);
            $continuation.L$0 = this;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.label = 2;
            // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
            // gecastet (Original-Bytecode 1836: invokeinterface call; 1837: dup; 1838: aload 10;
            // 1839: if_acmpne 363; 363: checkcast Either) - erst nach dem Vergleich mit
            // COROUTINE_SUSPENDED wird auf Either gecastet.
            Object keyCallResult = keyGateway.call(sendKeyDataPoint, keyResponse, $continuation);
            if (keyCallResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            authResult = (Either)keyCallResult;
         }

         authResult = authResult;
      }

      authResult.handle(
         EitherUtils.log(LOGGER, "Error in Seed&Key " + Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName()),
         lp$0 -> AbstractBes2ComponentAdapter.authenticate$lambda$10(this, (kotlin.Unit)lp$0)
      );
      return Unit.INSTANCE;
   }

   protected void onComponentDisconnected() {
      CoroutineUtils.INSTANCE
         .reinitializeJob(
            this.currentReadContextMutex,
            this.getSettings().get(Setting.Bes2ReadCancelTimeoutMs).longValue(),
            new AbstractBes2ComponentAdapter.onComponentDisconnected$1(this),
            new AbstractBes2ComponentAdapter.onComponentDisconnected$2(this)
         );
   }

   protected void afterBaseDisconnected() {
   }

   @Nullable
   protected final <T> Object readUdsDataPoint(@NotNull UdsDataPointMapping<T> mapping, @NotNull Continuation<? super T> $completion) {
      AbstractBes2ComponentAdapter.readUdsDataPoint$1 $continuation;
      label24: {
         if ($completion instanceof AbstractBes2ComponentAdapter.readUdsDataPoint$1) {
            $continuation = (AbstractBes2ComponentAdapter.readUdsDataPoint$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label24;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.readUdsDataPoint$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object readCallResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (!mapping.isSupportedByComponent(this._componentType.getValue())) {
               return null;
            }

            Bes2GatewaySharedView gateway = this.getGateway();
            Bes2UdsDataPoint.IReadable udsDefinition = mapping.getUdsDefinition();
            $continuation.L$0 = this;
            $continuation.L$1 = mapping;
            $continuation.label = 1;
            readCallResult = gateway.read(udsDefinition, $continuation);
            if (readCallResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            mapping = (UdsDataPointMapping)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            readCallResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      final UdsDataPointMapping mapping$final = mapping;
      Either result = ((Either)readCallResult)
         .mapLeft(lp$0 -> AbstractBes2ComponentAdapter.readUdsDataPoint$lambda$11(mapping$final, this, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0))
         .mapRight(lp$0 -> AbstractBes2ComponentAdapter.readUdsDataPoint$lambda$12(mapping$final, lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "result");
      return KEitherUtilsKt.fromEither(result);
   }

   private final <T> T resetDataPoint(UdsDataPointMapping<T> mapping) {
      T defaultValue = null;
      mapping.getServiceDp().setValue(defaultValue);
      return (T)defaultValue;
   }

   @Nullable
   @Override
   public Object clearAndReadErrorMemory(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return clearAndReadErrorMemory$suspendImpl(this, $completion);
   }

   static Object clearAndReadErrorMemory$suspendImpl(AbstractBes2ComponentAdapter $this, Continuation $completion) {
      AbstractBes2ComponentAdapter.clearAndReadErrorMemory$1 $continuation;
      label27: {
         if ($completion instanceof AbstractBes2ComponentAdapter.clearAndReadErrorMemory$1) {
            $continuation = (AbstractBes2ComponentAdapter.clearAndReadErrorMemory$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label27;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.clearAndReadErrorMemory$1($this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object clearCallResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = $this;
            $continuation.label = 1;
            clearCallResult = $this.clearErrorMemory($continuation);
            if (clearCallResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            $this = (AbstractBes2ComponentAdapter)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            clearCallResult = $result;
            break;
         case 2:
            Either clearResponse = (Either)$continuation.L$0;
            ResultKt.throwOnFailure($result);
            return clearResponse;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either clearResponse = (Either)clearCallResult;
      $continuation.L$0 = clearResponse;
      $continuation.label = 2;
      return $this.readErrorMemory($continuation) == coroutineSuspended ? coroutineSuspended : clearResponse;
   }

   private final Object readErrorMemory(Continuation<? super Unit> $completion) {
      AbstractBes2ComponentAdapter.readErrorMemory$1 $continuation;
      label20: {
         if ($completion instanceof AbstractBes2ComponentAdapter.readErrorMemory$1) {
            $continuation = (AbstractBes2ComponentAdapter.readErrorMemory$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.readErrorMemory$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object readErrorCallResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2GatewaySharedView gateway = this.getGateway();
            Bes2UdsDataPoint.ICallable readErrorMemoryDataPoint = this.getBase().getReadErrorMemory();
            Unit unitArgument = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.label = 1;
            readErrorCallResult = gateway.call(readErrorMemoryDataPoint, unitArgument, $continuation);
            if (readErrorCallResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            readErrorCallResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      ((Either)readErrorCallResult).handle(lp$0 -> AbstractBes2ComponentAdapter.readErrorMemory$lambda$13(this, (com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0), lp$0 -> AbstractBes2ComponentAdapter.readErrorMemory$lambda$14(this, (java.util.List)lp$0));
      return Unit.INSTANCE;
   }

   private final Object clearErrorMemory(Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2ComponentAdapter.clearErrorMemory$1 $continuation;
      label20: {
         if ($completion instanceof AbstractBes2ComponentAdapter.clearErrorMemory$1) {
            $continuation = (AbstractBes2ComponentAdapter.clearErrorMemory$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label20;
            }
         }

         $continuation = new AbstractBes2ComponentAdapter.clearErrorMemory$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object clearCallResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2GatewaySharedView gateway = this.getGateway();
            Bes2UdsDataPoint.ICallable clearErrorMemoryDataPoint = this.getBase().getClearErrorMemory();
            Unit unitArgument = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.label = 1;
            clearCallResult = gateway.call(clearErrorMemoryDataPoint, unitArgument, $continuation);
            if (clearCallResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:

            ResultKt.throwOnFailure($result);
            clearCallResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either clearResponse = ((Either)clearCallResult)
         .observeLeft(EitherUtils.log(LOGGER, "Error clearing error memory " + Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName()));
      Intrinsics.checkNotNullExpressionValue(clearResponse, "gateway\n      .call(base\u2026ase::class.simpleName}\"))");
      return clearResponse;
   }

   private final List<BikeComponentIssue> getIssues(List<DtcResponse> dtcResponses) {
      List issueList = dtcResponses.stream()
         .map(AbstractBes2ComponentAdapter::getIssues$lambda$15)
         .map(AbstractBes2ComponentAdapter::getIssues$lambda$16)
         .map(lp$0 -> AbstractBes2ComponentAdapter.getIssues$lambda$17(this, (String)lp$0))
         .toList();
      Intrinsics.checkNotNullExpressionValue(issueList, "dtcResponses.stream().ma\u2026ion.BES2))\n    }.toList()");
      return issueList;
   }

   private static final void authenticate$lambda$6(AbstractBes2ComponentAdapter this$0, SeedResponse it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      LOGGER.info("Seed&Key {} | Seed: 0x{}", Reflection.getOrCreateKotlinClass(this$0.getBase().getClass()).getSimpleName(), Hex.toHexString(it.getSeed()));
   }

   private static final Either authenticate$lambda$7(AbstractBes2ComponentAdapter this$0, Bes2Device $obcDeviceType, SeedResponse it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($obcDeviceType, "$obcDeviceType");
      SecurityApi securityApiValue = this$0.securityApi;
      if (this$0.securityApi == null) {
         Intrinsics.throwUninitializedPropertyAccessException("securityApi");
         securityApiValue = null;
      }

      return securityApiValue.getKeyForSeed(it.getLevel(), it.getSeed(), $obcDeviceType);
   }

   private static final void authenticate$lambda$8(AbstractBes2ComponentAdapter this$0, byte[] it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      LOGGER.info("Seed&Key {} | Key: 0x{}", Reflection.getOrCreateKotlinClass(this$0.getBase().getClass()).getSimpleName(), Hex.toHexString(it));
   }

   private static final void authenticate$lambda$10(AbstractBes2ComponentAdapter this$0, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      LOGGER.info("Seed&Key {} success", Reflection.getOrCreateKotlinClass(this$0.getBase().getClass()).getSimpleName());
   }

   private static final Object readUdsDataPoint$lambda$11(UdsDataPointMapping $mapping, AbstractBes2ComponentAdapter this$0, ErrorResult e) {
      Intrinsics.checkNotNullParameter($mapping, "$mapping");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Level level = Intrinsics.areEqual(e, Bes2Gateway.ExclusivelyLocked.INSTANCE) ? Level.DEBUG : Level.ERROR;
      EitherUtils.log(LOGGER, e, "Error reading data point 0x" + Integer.toHexString($mapping.getUdsDefinition().getAddress$Mh2AYeg() & 65535), level);
      return this$0.resetDataPoint($mapping);
   }

   private static final Object readUdsDataPoint$lambda$12(UdsDataPointMapping $mapping, Object it) {
      Intrinsics.checkNotNullParameter($mapping, "$mapping");
      LOGGER.debug("read out {}: {}", $mapping.getUdsDefinition(), it);
      $mapping.getServiceDp().setValue(it);
      return it;
   }

   private static final void readErrorMemory$lambda$13(AbstractBes2ComponentAdapter this$0, ErrorResult it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      EitherUtils.log(LOGGER, "Error reading error memory " + Reflection.getOrCreateKotlinClass(this$0.getBase().getClass()).getSimpleName());
      this$0._issues.setValue(CollectionsKt.emptyList());
   }

   private static final void readErrorMemory$lambda$14(AbstractBes2ComponentAdapter this$0, List it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      MutableStateFlow issuesFlow = this$0._issues;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      issuesFlow.setValue(this$0.getIssues(it));
   }

   private static final byte[] getIssues$lambda$15(DtcResponse it) {
      return it.getCode();
   }

   private static final String getIssues$lambda$16(byte[] it) {
      String hexCode = Hex.toHexString(it);
      Intrinsics.checkNotNullExpressionValue(hexCode, "toHexString(it)");
      hexCode = hexCode.toUpperCase(Locale.ROOT);
      Intrinsics.checkNotNullExpressionValue(hexCode, "this as java.lang.String).toUpperCase(Locale.ROOT)");
      return hexCode;
   }

   private static final BikeComponentIssue getIssues$lambda$17(AbstractBes2ComponentAdapter this$0, String it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      IssueDetailsProvider issueProvider = this$0.getIssueDetailsProvider();
      Context unknownContext = Context.UNKNOWN;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return issueProvider.createBikeComponentIssue(unknownContext, new BikeComponentIssueMetaData(it, null, 0, BikeGeneration.BES2, null, 22, null));
   }

   public static final Object access$doOnComponentConnected(AbstractBes2ComponentAdapter $this, Continuation $completion) {
      return $this.doOnComponentConnected($completion);
   }

   public static final Object access$readDatapointMappings(AbstractBes2ComponentAdapter $this, Continuation $completion) {
      return $this.readDatapointMappings($completion);
   }

   public static final void access$setCurrentReadContext$p(AbstractBes2ComponentAdapter $this, CompletableJob $set$$$) {
      $this.currentReadContext = $set$$$;
   }

   public static final MutableStateFlow access$get_connectedState$p(AbstractBes2ComponentAdapter $this) {
      return $this._connectedState;
   }

   public static final MutableStateFlow access$get_issues$p(AbstractBes2ComponentAdapter $this) {
      return $this._issues;
   }

   public static final List access$getDataPointMappings$p(AbstractBes2ComponentAdapter $this) {
      return $this.dataPointMappings;
   }

   public static final Object access$resetDataPoint(AbstractBes2ComponentAdapter $this, UdsDataPointMapping mapping) {
      return $this.resetDataPoint(mapping);
   }

   public static final UdsDataPointMapping access$getProductCodeMapping(AbstractBes2ComponentAdapter $this) {
      return $this.getProductCodeMapping();
   }

   public static final Object access$readErrorMemory(AbstractBes2ComponentAdapter $this, Continuation $completion) {
      return $this.readErrorMemory($completion);
   }

   public static final Object access$clearErrorMemory(AbstractBes2ComponentAdapter $this, Continuation $completion) {
      return $this.clearErrorMemory($completion);
   }

   public static final MutableStateFlow access$get_productCode$p(AbstractBes2ComponentAdapter $this) {
      return $this._productCode;
   }

   public static final MutableStateFlow access$get_hardwareVersion$p(AbstractBes2ComponentAdapter $this) {
      return $this._hardwareVersion;
   }

   public static final MutableStateFlow access$get_softwareVersion$p(AbstractBes2ComponentAdapter $this) {
      return $this._softwareVersion;
   }

   public static final MutableStateFlow access$get_serialNumber$p(AbstractBes2ComponentAdapter $this) {
      return $this._serialNumber;
   }

   public static final MutableStateFlow access$get_partNumber$p(AbstractBes2ComponentAdapter $this) {
      return $this._partNumber;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2ComponentAdapter$Companion;",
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
      f = "AbstractBes2ComponentAdapter.kt",
      l = {287, 294},
      i = {0, 0, 0, 1},
      s = {"L$0", "L$1", "L$2", "L$0"},
      n = {"this", "level", "obcDeviceType", "this"},
      m = "authenticate",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class authenticate$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      authenticate$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.authenticate(null, null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = {350, 351},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"$this", "clearResponse"},
      m = "clearAndReadErrorMemory$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class clearAndReadErrorMemory$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      clearAndReadErrorMemory$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2ComponentAdapter.clearAndReadErrorMemory$suspendImpl(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = 366,
      i = 0,
      s = "L$0",
      n = "this",
      m = "clearErrorMemory",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class clearErrorMemory$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      clearErrorMemory$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2ComponentAdapter.access$clearErrorMemory(this.this$0, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class componentTypeMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<Bes2ComponentType>>
      implements Function0<UdsDataPointMapping<Bes2ComponentType>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      componentTypeMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<Bes2ComponentType> invoke() {
         return new UdsDataPointMapping<>(this.this$0.get_componentType(), this.this$0.getBase().getComponentType(), null, 4, null);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = {241, 242, 245, 247, 248},
      i = {0, 1, 2, 3, 4},
      s = {"L$0", "L$0", "L$0", "L$0", "L$0"},
      n = {"this", "this", "this", "this", "this"},
      m = "doOnApplicationConnected",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doOnApplicationConnected$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      doOnApplicationConnected$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.doOnApplicationConnected(this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = {215, 216},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "doOnBootloaderConnected",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doOnBootloaderConnected$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      doOnBootloaderConnected$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.doOnBootloaderConnected(this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = {200, 202},
      i = 0,
      s = "L$0",
      n = "this",
      m = "doOnComponentConnected",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class doOnComponentConnected$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      doOnComponentConnected$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2ComponentAdapter.access$doOnComponentConnected(this.this$0, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class fblComponentTypeMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<Bes2ComponentType>>
      implements Function0<UdsDataPointMapping<Bes2ComponentType>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      fblComponentTypeMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<Bes2ComponentType> invoke() {
         return new UdsDataPointMapping<>(this.this$0.get_componentType(), this.this$0.getBase().getEepromComponentType(), null, 4, null);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "Lcom/vdurmont/semver4j/Semver;",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class fblHardwareVersionMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<Semver>>
      implements Function0<UdsDataPointMapping<Semver>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      fblHardwareVersionMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<Semver> invoke() {
         return new UdsDataPointMapping<>(
            AbstractBes2ComponentAdapter.access$get_hardwareVersion$p(this.this$0), this.this$0.getBase().getEepromVersion(), null, 4, null
         );
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class fblPartNumberMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<String>>
      implements Function0<UdsDataPointMapping<String>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      fblPartNumberMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<String> invoke() {
         return new UdsDataPointMapping<>(
            AbstractBes2ComponentAdapter.access$get_partNumber$p(this.this$0), this.this$0.getBase().getEepromPartNumber(), null, 4, null
         );
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class fblSerialNumberMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<byte[]>>
      implements Function0<UdsDataPointMapping<byte[]>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      fblSerialNumberMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<byte[]> invoke() {
         return new UdsDataPointMapping<>(
            AbstractBes2ComponentAdapter.access$get_serialNumber$p(this.this$0), this.this$0.getBase().getEepromSerialNumber(), null, 4, null
         );
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "Lcom/vdurmont/semver4j/Semver;",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class fblSoftwareVersionMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<Semver>>
      implements Function0<UdsDataPointMapping<Semver>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      fblSoftwareVersionMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<Semver> invoke() {
         return new UdsDataPointMapping<>(
            AbstractBes2ComponentAdapter.access$get_softwareVersion$p(this.this$0), this.this$0.getBase().getEepromVersion(), null, 4, null
         );
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "Lcom/vdurmont/semver4j/Semver;",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class hardwareVersionMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<Semver>>
      implements Function0<UdsDataPointMapping<Semver>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      hardwareVersionMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<Semver> invoke() {
         return new UdsDataPointMapping<>(
            AbstractBes2ComponentAdapter.access$get_hardwareVersion$p(this.this$0), this.this$0.getBase().getHardwareVersion(), null, 4, null
         );
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter$onComponentConnected$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;"}
   )
   static final class onComponentConnected$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
      int label;

      onComponentConnected$1(Continuation $completion) {
         super(1, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@NotNull Continuation<?> $completion) {
         return (Continuation)new AbstractBes2ComponentAdapter.onComponentConnected$1($completion);
      }

      @Nullable
      public final Object invoke(@Nullable Continuation<? super Unit> p1) {
         return ((AbstractBes2ComponentAdapter.onComponentConnected$1)(Object)this.create(p1)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = {190, 192},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter$onComponentConnected$2$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@",
      d2 = {"<anonymous>", "", "T", "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class onComponentConnected$2$1<T extends Bes2ComponentAddresses>
      extends SuspendLambda
      implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final AbstractBes2ComponentAdapter<T> this$0;
      final Function1<Continuation<? super Unit>, Object> $continuation;

      onComponentConnected$2$1(AbstractBes2ComponentAdapter $receiver, Function1 $continuation, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$continuation = $continuation;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         label29: {
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  AbstractBes2ComponentAdapter adapter = this.this$0;
                  Continuation completion = this;
                  this.label = 1;
                  if (AbstractBes2ComponentAdapter.access$doOnComponentConnected(adapter, completion) == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  ResultKt.throwOnFailure($result);
                  break label29;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            if (((EConnectedState)AbstractBes2ComponentAdapter.access$get_connectedState$p(this.this$0).getValue()).getConnected()) {
               Function1 continuation = this.$continuation;
               this.label = 2;
               if (continuation.invoke(this) == coroutineSuspended) {
                  return coroutineSuspended;
               }
            }
         }

         this.this$0.get_componentConnectedAndReadOut().setValue(Boxing.boxBoolean(true));
         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return new AbstractBes2ComponentAdapter.onComponentConnected$2$1(this.this$0, this.$continuation, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((AbstractBes2ComponentAdapter.onComponentConnected$2$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "T", "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;", "invoke"}
   )
   static final class onComponentDisconnected$2<T extends Bes2ComponentAddresses> extends Lambda<Unit> implements Function0<Unit> {
      final AbstractBes2ComponentAdapter<T> this$0;

      onComponentDisconnected$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      public final Unit invoke() {
         this.this$0.get_openRequestCount().setValue(0);
         AbstractBes2ComponentAdapter.access$get_connectedState$p(this.this$0).setValue(EConnectedState.DISCONNECTED);
         this.this$0.get_componentConnectedAndReadOut().setValue(false);
         AbstractBes2ComponentAdapter.access$get_issues$p(this.this$0).setValue(CollectionsKt.emptyList());
         Iterable $this$forEach$iv = AbstractBes2ComponentAdapter.access$getDataPointMappings$p(this.this$0);
         AbstractBes2ComponentAdapter adapter = this.this$0;

         for (Object element$iv : $this$forEach$iv) {
            UdsDataPointMapping it = (UdsDataPointMapping)element$iv;
            AbstractBes2ComponentAdapter.access$resetDataPoint(adapter, it);
         }

         AbstractBes2ComponentAdapter.access$resetDataPoint(this.this$0, AbstractBes2ComponentAdapter.access$getProductCodeMapping(this.this$0));
         this.this$0.afterBaseDisconnected();
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class productCodeMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<String>>
      implements Function0<UdsDataPointMapping<String>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      productCodeMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<String> invoke() {
         return new UdsDataPointMapping<>(
            AbstractBes2ComponentAdapter.access$get_productCode$p(this.this$0), this.this$0.getBase().getProductCode(), null, 4, null
         );
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = 266,
      i = 0,
      s = "L$0",
      n = "this",
      m = "readDatapointMappings",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readDatapointMappings$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      readDatapointMappings$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2ComponentAdapter.access$readDatapointMappings(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = 356,
      i = 0,
      s = "L$0",
      n = "this",
      m = "readErrorMemory",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readErrorMemory$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      readErrorMemory$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2ComponentAdapter.access$readErrorMemory(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = {224, 226},
      i = {0, 0, 1},
      s = {"L$0", "L$1", "L$0"},
      n = {"this", "mapping", "this"},
      m = "readFromEeprom-_TFR7lA",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readFromEeprom$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final AbstractBes2ComponentAdapter this$0;
      int label;

      readFromEeprom$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.readFromEeprom$_TFR7lA((short)0, null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = 233,
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"mapping", "fallback"},
      m = "readFromEepromWithFallback-k_pLkZQ",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readFromEepromWithFallback$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final AbstractBes2ComponentAdapter this$0;
      int label;

      readFromEepromWithFallback$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.readFromEepromWithFallback$k_pLkZQ((short)0, null, null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = 323,
      i = {0, 0},
      s = {"L$0", "L$1"},
      n = {"this", "mapping"},
      m = "readUdsDataPoint",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class readUdsDataPoint$1<T> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object result;
      final AbstractBes2ComponentAdapter this$0;
      int label;

      readUdsDataPoint$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.readUdsDataPoint(null, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/UdsDataPointMapping;",
            "Lcom/vdurmont/semver4j/Semver;",
            "T",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "invoke"
      }
   )
   static final class softwareVersionMapping$2<T extends Bes2ComponentAddresses>
      extends Lambda<UdsDataPointMapping<Semver>>
      implements Function0<UdsDataPointMapping<Semver>> {
      final AbstractBes2ComponentAdapter<T> this$0;

      softwareVersionMapping$2(AbstractBes2ComponentAdapter $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final UdsDataPointMapping<Semver> invoke() {
         return new UdsDataPointMapping<>(
            AbstractBes2ComponentAdapter.access$get_softwareVersion$p(this.this$0), this.this$0.getBase().getSoftwareVersion(), null, 4, null
         );
      }
   }

   @DebugMetadata(
      f = "AbstractBes2ComponentAdapter.kt",
      l = 256,
      i = 0,
      s = "L$0",
      n = "session",
      m = "startSession",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2ComponentAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startSession$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2ComponentAdapter<T> this$0;
      int label;

      startSession$1(AbstractBes2ComponentAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.startSession(null, this);
      }
   }

   // REKONSTRUIERT aus Bytecode: fehlende Kotlin-Property-Referenz AbstractBes2ComponentAdapter::currentReadContext (MutablePropertyReference0Impl)
   static final class onComponentDisconnected$1 extends kotlin.jvm.internal.MutablePropertyReference0Impl {
      onComponentDisconnected$1(Object receiver) {
         super(receiver, AbstractBes2ComponentAdapter.class, "currentReadContext", "getCurrentReadContext()Lkotlinx/coroutines/CompletableJob;", 0);
      }

      @org.jetbrains.annotations.Nullable
      @Override
      public Object get() {
         return ((AbstractBes2ComponentAdapter)this.receiver).getCurrentReadContext();
      }

      @Override
      public void set(@org.jetbrains.annotations.Nullable Object value) {
         AbstractBes2ComponentAdapter.access$setCurrentReadContext$p((AbstractBes2ComponentAdapter)this.receiver, (kotlinx.coroutines.CompletableJob)value);
      }
   }
}
