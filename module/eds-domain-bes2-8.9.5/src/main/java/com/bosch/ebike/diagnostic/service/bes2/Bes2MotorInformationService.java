package com.bosch.ebike.diagnostic.service.bes2;

import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduAbsVariantData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightOutput;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduLightSwitching;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BduRearWheelCircumferenceData;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeCategory;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2BikeLightConfiguration;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2GearboxType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2LockStatus;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ModelYear;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2VendorId;
import com.vdurmont.semver4j.Semver;
import java.time.LocalDate;
import java.util.HexFormat;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00be\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00b7\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u00b7\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0004J;\u0010\u00a9\u0001\u001a\u0012\u0012\u0005\u0012\u00030\u00ab\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00aa\u00012\n\u0010\u00ac\u0001\u001a\u0005\u0018\u00010\u00ad\u00012\n\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u00012\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\u0015\u0010\u00ae\u0001\u001a\u00020\n2\n\u0010\u00ac\u0001\u001a\u0005\u0018\u00010\u00ad\u0001H\u0014J\u0016\u0010\u00af\u0001\u001a\u00030\u00ab\u00012\n\u0010\u00ac\u0001\u001a\u0005\u0018\u00010\u00ad\u0001H\u0014J\n\u0010\u00b0\u0001\u001a\u00030\u00b1\u0001H\u0014J\n\u0010\u00b2\u0001\u001a\u00030\u00b1\u0001H\u0002J\n\u0010\u00b3\u0001\u001a\u00030\u00b1\u0001H\u0002J\n\u0010\u00b4\u0001\u001a\u00030\u00b1\u0001H\u0002J\n\u0010\u00b5\u0001\u001a\u00030\u00b1\u0001H\u0002J\n\u0010\u00b6\u0001\u001a\u00030\u00b1\u0001H\u0016R\u0019\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0006X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0006X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0006X\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b \u0010!R\u001c\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b#\u0010!R\u0019\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8F\u00a2\u0006\u0006\u001a\u0004\b%\u0010!R\u0019\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\b'\u0010!R\u0019\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\b)\u0010!R\u0019\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8F\u00a2\u0006\u0006\u001a\u0004\b+\u0010!R\u0019\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010-0\u001f8F\u00a2\u0006\u0006\u001a\u0004\b.\u0010!R\u0019\u0010/\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u001f8F\u00a2\u0006\u0006\u001a\u0004\b1\u0010!R\u0019\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u001f8F\u00a2\u0006\u0006\u001a\u0004\b3\u0010!R\u0019\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8F\u00a2\u0006\u0006\u001a\u0004\b5\u0010!R\u001c\u00106\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b8\u0010!R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b:\u0010!R\u001c\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b<\u0010!R\u001c\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\b>\u0010!R\u001c\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010!R\u001c\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010!R\u001c\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010!R\u001c\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u0010!R\u001c\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0006\u001a\u0004\bH\u0010!R\u0019\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\bJ\u0010!R\u0019\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\bL\u0010!R\u0019\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bN\u0010!R\u0019\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bP\u0010!R\u0019\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bR\u0010!R\u0019\u0010S\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bT\u0010!R\u0019\u0010U\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bV\u0010!R\u0019\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010!R\u0019\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010!R\u0019\u0010[\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010!R\u0019\u0010]\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010!R\u0019\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0\u001f8F\u00a2\u0006\u0006\u001a\u0004\ba\u0010!R\u0019\u0010b\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u001f8F\u00a2\u0006\u0006\u001a\u0004\bc\u0010!R\u0019\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8F\u00a2\u0006\u0006\u001a\u0004\be\u0010!R\u0019\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010`0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bg\u0010!R\u0019\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010i0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bj\u0010!R\u0019\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010l0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bm\u0010!R\u0019\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\bo\u0010!R\u0019\u0010p\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\bq\u0010!R\u0019\u0010r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bs\u0010!R\u0019\u0010t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u001f8F\u00a2\u0006\u0006\u001a\u0004\bu\u0010!R\u0019\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bw\u0010!R\u0019\u0010x\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\by\u0010!R\u0019\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\b{\u0010!R\u0019\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\b}\u0010!R\u0019\u0010~\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0006\u001a\u0004\b\u007f\u0010!R\u001b\u0010\u0080\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010!R\u001b\u0010\u0082\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010!R\u001b\u0010\u0084\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010!R\u001c\u0010\u0086\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0087\u00010\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u0088\u0001\u0010!R\u001b\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010!R\u001e\u0010\u008b\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001070\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010!R\u001b\u0010\u008d\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010!R\u001c\u0010\u008f\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0090\u00010\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u0091\u0001\u0010!R\u001b\u0010\u0092\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u0093\u0001\u0010!R\u001e\u0010\u0094\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8VX\u0096\u0004\u00a2\u0006\u0007\u001a\u0005\b\u0095\u0001\u0010!R\u001b\u0010\u0096\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010!R\u001c\u0010\u0098\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0099\u00010\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010!R\u001b\u0010\u009b\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010!R\u001e\u0010\u009d\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010!R\u001e\u0010\u009f\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00a0\u0001\u0010!R\u001b\u0010\u00a1\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u00a2\u0001\u0010!R\u001e\u0010\u00a3\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00a4\u0001\u0010!R\u001e\u0010\u00a5\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001f8F\u00f8\u0001\u0000\u00a2\u0006\u0007\u001a\u0005\b\u00a6\u0001\u0010!R\u001b\u0010\u00a7\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001f8F\u00a2\u0006\u0007\u001a\u0005\b\u00a8\u0001\u0010!\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u00b8\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2ComponentInformationService;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;",
         "bdu",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/Bes2BduAdapter;)V",
         "_absVariantChecksum",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Lkotlin/UByte;",
         "_absVariantId",
         "_disablerRecoveryIdentifier",
         "",
         "_energyConsumption",
         "",
         "_gearBoxSerialNumber",
         "_lightConfiguration",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeLightConfiguration;",
         "_lightOutput",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
         "_locked",
         "",
         "_lockingEnabled",
         "_partNumber",
         "_rearWheelCircumference",
         "",
         "_rearWheelCircumferenceChecksum",
         "Lkotlin/UShort;",
         "_serialNumberBase",
         "_totalMotorOnTime",
         "Lkotlin/time/Duration;",
         "_totalPowerOnTime",
         "absVariantChecksum",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getAbsVariantChecksum",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "absVariantId",
         "getAbsVariantId",
         "applicationId",
         "getApplicationId",
         "autoDownShift",
         "getAutoDownShift",
         "autoGearEnabled",
         "getAutoGearEnabled",
         "batteryLockNumber",
         "getBatteryLockNumber",
         "bikeType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;",
         "getBikeType",
         "defaultGear",
         "",
         "getDefaultGear",
         "detectedManipulationsCounter",
         "getDetectedManipulationsCounter",
         "disablerRecoveryIdentifier",
         "getDisablerRecoveryIdentifier",
         "distanceInEcoMode",
         "Lkotlin/UInt;",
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
         "energyConsumption",
         "getEnergyConsumption",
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
         "gearBoxHwVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "getGearBoxHwVersion",
         "gearBoxProductId",
         "getGearBoxProductId",
         "gearBoxSerialNumber",
         "getGearBoxSerialNumber",
         "gearBoxSwVersion",
         "getGearBoxSwVersion",
         "gearBoxType",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2GearboxType;",
         "getGearBoxType",
         "gearBoxVendorId",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2VendorId;",
         "getGearBoxVendorId",
         "hppEnabled",
         "getHppEnabled",
         "lightConfigurable",
         "getLightConfigurable",
         "lightConfiguration",
         "getLightConfiguration",
         "lightOutput",
         "getLightOutput",
         "lightPower",
         "getLightPower",
         "lightSupported",
         "getLightSupported",
         "locked",
         "getLocked",
         "lockingEnabled",
         "getLockingEnabled",
         "manipulationDetected",
         "getManipulationDetected",
         "maxGearRatio",
         "getMaxGearRatio",
         "maxSpeedForAssistance",
         "getMaxSpeedForAssistance",
         "minGearRatio",
         "getMinGearRatio",
         "modelYear",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ModelYear;",
         "getModelYear",
         "numberOfGears",
         "getNumberOfGears",
         "odometer",
         "getOdometer",
         "oemBikeId",
         "getOemBikeId",
         "oemManufactureDate",
         "Ljava/time/LocalDate;",
         "getOemManufactureDate",
         "oemManufactureLocation",
         "getOemManufactureLocation",
         "partNumber",
         "getPartNumber",
         "partNumberBase",
         "getPartNumberBase",
         "productLine",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
         "getProductLine",
         "rearWheelCircumference",
         "getRearWheelCircumference",
         "rearWheelCircumferenceChecksum",
         "getRearWheelCircumferenceChecksum",
         "rearWheelCircumferenceCorrection",
         "getRearWheelCircumferenceCorrection",
         "serialNumberBase",
         "getSerialNumberBase",
         "totalMotorOnTime",
         "getTotalMotorOnTime",
         "totalPowerOnTime",
         "getTotalPowerOnTime",
         "walkAssistEnabled",
         "getWalkAssistEnabled",
         "calculateTypeVariantAndProductName",
         "Lkotlin/Pair;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "typ",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "doCalculateProductName",
         "doCalculateTypeVariant",
         "doInit",
         "",
         "initEnergyConsumptionData",
         "initGearboxData",
         "initLightData",
         "initLockData",
         "initTypeVariantAndProductNameCalculation",
         "Companion",
         "eds-domain-bes2"
   }
)
public final class Bes2MotorInformationService extends Bes2ComponentInformationService<Bes2BduAdapter> {
   @NotNull
   public static final Bes2MotorInformationService.Companion Companion = new Bes2MotorInformationService.Companion(null);
   @NotNull
   private final MutableStateFlow<Duration> _totalMotorOnTime;
   @NotNull
   private final MutableStateFlow<Duration> _totalPowerOnTime;
   @NotNull
   private final MutableStateFlow<String> _gearBoxSerialNumber;
   @NotNull
   private final MutableStateFlow<Boolean> _lockingEnabled;
   @NotNull
   private final MutableStateFlow<Boolean> _locked;
   @NotNull
   private final MutableStateFlow<String> _disablerRecoveryIdentifier;
   @NotNull
   private final MutableStateFlow<String> _partNumber;
   @NotNull
   private final MutableStateFlow<String> _serialNumberBase;
   @NotNull
   private final MutableStateFlow<Integer> _rearWheelCircumference;
   @NotNull
   private final MutableStateFlow<UShort> _rearWheelCircumferenceChecksum;
   @NotNull
   private final MutableStateFlow<Bes2BduLightOutput> _lightOutput;
   @NotNull
   private final MutableStateFlow<Bes2BikeLightConfiguration> _lightConfiguration;
   @NotNull
   private final MutableStateFlow<UByte> _absVariantId;
   @NotNull
   private final MutableStateFlow<UByte> _absVariantChecksum;
   @NotNull
   private final MutableStateFlow<Double> _energyConsumption;
   @NotNull
   private final StateFlow<UInt> distanceInUdam1;
   @NotNull
   private final StateFlow<UInt> distanceInUdam2;
   @NotNull
   private final StateFlow<UInt> distanceInUdam3;
   @NotNull
   private final StateFlow<UInt> distanceInUdam4;
   @NotNull
   private final StateFlow<Double> energyInUdam1;
   @NotNull
   private final StateFlow<Double> energyInUdam2;
   @NotNull
   private final StateFlow<Double> energyInUdam3;
   @NotNull
   private final StateFlow<Double> energyInUdam4;
   @NotNull
   public static final String ACTIVE_LINE = "Active Line";
   @NotNull
   public static final String ACTIVE_LINE_PLUS = "Active Line Plus";
   @NotNull
   public static final String PERFORMANCE_LINE = "Performance Line";
   @NotNull
   public static final String PERFORMANCE_LINE_CX = "Performance Line CX";
   @NotNull
   private static final Semver BDU_GEN2_MY17_VERSION = new Semver("1.6.0+0");

   @Inject
   public Bes2MotorInformationService(@NotNull Bes2BduAdapter bdu) {
      super(bdu);
      Intrinsics.checkNotNullParameter(bdu, "bdu");
      this._totalMotorOnTime = AbstractService.Companion.state();
      this._totalPowerOnTime = AbstractService.Companion.state();
      this._gearBoxSerialNumber = AbstractService.Companion.state();
      this._lockingEnabled = AbstractService.Companion.state();
      this._locked = AbstractService.Companion.state();
      this._disablerRecoveryIdentifier = AbstractService.Companion.state();
      this._partNumber = AbstractService.Companion.state();
      this._serialNumberBase = AbstractService.Companion.state();
      this._rearWheelCircumference = AbstractService.Companion.state();
      this._rearWheelCircumferenceChecksum = AbstractService.Companion.state();
      this._lightOutput = AbstractService.Companion.state();
      this._lightConfiguration = AbstractService.Companion.state();
      this._absVariantId = AbstractService.Companion.state();
      this._absVariantChecksum = AbstractService.Companion.state();
      this._energyConsumption = AbstractService.Companion.state();
      this.distanceInUdam1 = this.getAdapter().getDistanceInUdam1();
      this.distanceInUdam2 = this.getAdapter().getDistanceInUdam2();
      this.distanceInUdam3 = this.getAdapter().getDistanceInUdam3();
      this.distanceInUdam4 = this.getAdapter().getDistanceInUdam4();
      this.energyInUdam1 = this.getAdapter().getEnergyInUdam1();
      this.energyInUdam2 = this.getAdapter().getEnergyInUdam2();
      this.energyInUdam3 = this.getAdapter().getEnergyInUdam3();
      this.energyInUdam4 = this.getAdapter().getEnergyInUdam4();
   }

   private final Pair<TYPE_VARIANT, String> calculateTypeVariantAndProductName(Bes2ComponentType typ, Bes2DuProductLine productLine, Bes2BikeCategory bikeType) {
      CharSequence typeDescriptor = bikeType != null ? bikeType.getTypeDescriptor() : null;
      String bikeTypeDescriptor = typeDescriptor != null && typeDescriptor.length() != 0 ? " " + (bikeType != null ? bikeType.getTypeDescriptor() : null) : "";
      Pair productLineAndType = TuplesKt.to(productLine, typ);
      return Intrinsics.areEqual(productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_COMFORT_LINE, Bes2ComponentType.COMP_BDU250))
         ? TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU250, "Active Line" + bikeTypeDescriptor + " BDU250")
         : (
            Intrinsics.areEqual(productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_COMFORT_LINE, Bes2ComponentType.COMP_BDU255))
               ? TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU255, "Active Line" + bikeTypeDescriptor + " BDU255")
               : (
                  Intrinsics.areEqual(productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_COMFORT_LINE, Bes2ComponentType.COMP_BDU280))
                     ? TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU280, "Active Line" + bikeTypeDescriptor + " BDU280")
                     : (
                        Intrinsics.areEqual(productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_PERFORMANCE_LINE, Bes2ComponentType.COMP_BDU250))
                           ? TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU250, "Performance Line" + bikeTypeDescriptor + " BDU250")
                           : (
                              Intrinsics.areEqual(productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_PERFORMANCE_LINE, Bes2ComponentType.COMP_BDU280))
                                 ? TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU280, "Performance Line" + bikeTypeDescriptor + " BDU280")
                                 : (
                                    Intrinsics.areEqual(productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_PERFORMANCE_LINE, Bes2ComponentType.COMP_BDU290))
                                       ? TuplesKt.to(TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU290, "Performance Line" + bikeTypeDescriptor + " BDU290")
                                       : (
                                          Intrinsics.areEqual(productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_X_LINE, Bes2ComponentType.COMP_BDU250))
                                             ? TuplesKt.to(
                                                TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_CX_BDU250, "Performance Line CX" + bikeTypeDescriptor + " BDU250"
                                             )
                                             : (
                                                Intrinsics.areEqual(productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_X_LINE, Bes2ComponentType.COMP_BDU280))
                                                   ? TuplesKt.to(
                                                      TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_CX_BDU280,
                                                      "Performance Line CX" + bikeTypeDescriptor + " BDU280"
                                                   )
                                                   : (
                                                      Intrinsics.areEqual(
                                                            productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_ACTIVE40_GEN3, Bes2ComponentType.COMP_BDU310)
                                                         )
                                                         ? TuplesKt.to(
                                                            TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU310, "Active Line" + bikeTypeDescriptor + " BDU310"
                                                         )
                                                         : (
                                                            Intrinsics.areEqual(
                                                                  productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_ACTIVE40_GEN3, Bes2ComponentType.COMP_BDU330)
                                                               )
                                                               ? TuplesKt.to(
                                                                  TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_BDU330, "Active Line" + bikeTypeDescriptor + " BDU330"
                                                               )
                                                               : (
                                                                  Intrinsics.areEqual(
                                                                        productLineAndType, TuplesKt.to(Bes2DuProductLine.PRDL_ACTIVE50_GEN3, Bes2ComponentType.COMP_BDU350)
                                                                     )
                                                                     ? TuplesKt.to(
                                                                        TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_PLUS_BDU350,
                                                                        "Active Line Plus" + bikeTypeDescriptor + " BDU350"
                                                                     )
                                                                     : (
                                                                        Intrinsics.areEqual(
                                                                              productLineAndType,
                                                                              TuplesKt.to(Bes2DuProductLine.PRDL_ACTIVE50_GEN3, Bes2ComponentType.COMP_BDU380)
                                                                           )
                                                                           ? TuplesKt.to(
                                                                              TYPE_VARIANT.BES2_MOTOR_ACTIVE_LINE_PLUS_BDU380,
                                                                              "Active Line Plus" + bikeTypeDescriptor + " BDU380"
                                                                           )
                                                                           : (
                                                                              Intrinsics.areEqual(
                                                                                    productLineAndType,
                                                                                    TuplesKt.to(
                                                                                       Bes2DuProductLine.PRDL_PERFORMANCE_GEN4_LINE,
                                                                                       Bes2ComponentType.COMP_BDU490
                                                                                    )
                                                                                 )
                                                                                 ? TuplesKt.to(
                                                                                    TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_SPEED_BDU490,
                                                                                    "Performance Line" + bikeTypeDescriptor + " BDU490"
                                                                                 )
                                                                                 : (
                                                                                    Intrinsics.areEqual(
                                                                                          productLineAndType,
                                                                                          TuplesKt.to(
                                                                                             Bes2DuProductLine.PRDL_X_GEN4_LINE, Bes2ComponentType.COMP_BDU450
                                                                                          )
                                                                                       )
                                                                                       ? TuplesKt.to(
                                                                                          TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_CX_BDU450,
                                                                                          "Performance Line CX" + bikeTypeDescriptor + " BDU450"
                                                                                       )
                                                                                       : (
                                                                                          Intrinsics.areEqual(
                                                                                                productLineAndType,
                                                                                                TuplesKt.to(
                                                                                                   Bes2DuProductLine.PRDL_X_GEN4_LINE,
                                                                                                   Bes2ComponentType.COMP_BDU480
                                                                                                )
                                                                                             )
                                                                                             ? TuplesKt.to(
                                                                                                TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_CX_BDU480,
                                                                                                "Performance Line CX" + bikeTypeDescriptor + " BDU480"
                                                                                             )
                                                                                             : (
                                                                                                Intrinsics.areEqual(
                                                                                                      productLineAndType,
                                                                                                      TuplesKt.to(
                                                                                                         Bes2DuProductLine.PRDL_PERFORMANCE_GEN3_LINE,
                                                                                                         Bes2ComponentType.COMP_BDU365
                                                                                                      )
                                                                                                   )
                                                                                                   ? TuplesKt.to(
                                                                                                      TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU365,
                                                                                                      "Performance Line" + bikeTypeDescriptor + " BDU365"
                                                                                                   )
                                                                                                   : (
                                                                                                      Intrinsics.areEqual(
                                                                                                            productLineAndType,
                                                                                                            TuplesKt.to(
                                                                                                               Bes2DuProductLine.PRDL_PERFORMANCE_GEN3_LINE,
                                                                                                               Bes2ComponentType.COMP_BDU385
                                                                                                            )
                                                                                                         )
                                                                                                         ? TuplesKt.to(
                                                                                                            TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU385,
                                                                                                            "Performance Line" + bikeTypeDescriptor + " BDU385"
                                                                                                         )
                                                                                                         : (
                                                                                                            Intrinsics.areEqual(
                                                                                                                  productLineAndType,
                                                                                                                  TuplesKt.to(
                                                                                                                     Bes2DuProductLine.PRDL_PERFORMANCE_GEN3_LINE,
                                                                                                                     Bes2ComponentType.COMP_BDU386
                                                                                                                  )
                                                                                                               )
                                                                                                               ? TuplesKt.to(
                                                                                                                  TYPE_VARIANT.BES2_MOTOR_PERFORMANCE_LINE_BDU386,
                                                                                                                  "Performance Line"
                                                                                                                     + bikeTypeDescriptor
                                                                                                                     + " BDU386"
                                                                                                               )
                                                                                                               : TuplesKt.to(
                                                                                                                  TYPE_VARIANT.BES2_MOTOR_UNKNOWN, null
                                                                                                               )
                                                                                                         )
                                                                                                   )
                                                                                             )
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     )
               )
         );
   }

   @NotNull
   public final StateFlow<Boolean> getAutoGearEnabled() {
      return this.getAdapter().getAutoGearEnable();
   }

   @NotNull
   public final StateFlow<Boolean> getAutoDownShift() {
      return this.getAdapter().getAutoDownShiftActive();
   }

   @NotNull
   public final StateFlow<Byte> getDefaultGear() {
      return this.getAdapter().getDefaultStartGear();
   }

   @NotNull
   public final StateFlow<Semver> getGearBoxHwVersion() {
      return this.getAdapter().getGearboxHardwareVersion();
   }

   @NotNull
   public final StateFlow<Byte> getGearBoxProductId() {
      return this.getAdapter().getGearBoxProductId();
   }

   @NotNull
   public final StateFlow<Semver> getGearBoxSwVersion() {
      return this.getAdapter().getGearBoxSoftwareVersion();
   }

   @NotNull
   public final StateFlow<Bes2VendorId> getGearBoxVendorId() {
      return this.getAdapter().getGearBoxVendorId();
   }

   @NotNull
   public final StateFlow<Bes2GearboxType> getGearBoxType() {
      return this.getAdapter().getGearBoxType();
   }

   @NotNull
   public final StateFlow<Byte> getNumberOfGears() {
      return this.getAdapter().getGearBoxNumberOfGears();
   }

   @NotNull
   public final StateFlow<Bes2DuProductLine> getProductLine() {
      return this.getAdapter().getProductLine();
   }

   @NotNull
   public final StateFlow<UInt> getOdometer() {
      return this.getAdapter().getOdometer();
   }

   @NotNull
   public final StateFlow<Duration> getTotalMotorOnTime() {
      return FlowKt.asStateFlow(this._totalMotorOnTime);
   }

   @NotNull
   public final StateFlow<Duration> getTotalPowerOnTime() {
      return FlowKt.asStateFlow(this._totalPowerOnTime);
   }

   @NotNull
   public final StateFlow<Boolean> getManipulationDetected() {
      return this.getAdapter().getManipulationDetected();
   }

   @NotNull
   public final StateFlow<Byte> getDetectedManipulationsCounter() {
      return this.getAdapter().getDetectedManipulationsCounter();
   }

   @NotNull
   public final StateFlow<String> getGearBoxSerialNumber() {
      return FlowKt.asStateFlow(this._gearBoxSerialNumber);
   }

   @NotNull
   public final StateFlow<Boolean> getLockingEnabled() {
      return FlowKt.asStateFlow(this._lockingEnabled);
   }

   @NotNull
   public final StateFlow<Boolean> getLocked() {
      return FlowKt.asStateFlow(this._locked);
   }

   @NotNull
   public final StateFlow<String> getDisablerRecoveryIdentifier() {
      return FlowKt.asStateFlow(this._disablerRecoveryIdentifier);
   }

   @NotNull
   @Override
   public StateFlow<String> getPartNumber() {
      return FlowKt.asStateFlow(this._partNumber);
   }

   @NotNull
   public final StateFlow<String> getSerialNumberBase() {
      return FlowKt.asStateFlow(this._serialNumberBase);
   }

   @NotNull
   public final StateFlow<String> getPartNumberBase() {
      return this.getAdapter().getPartNumber();
   }

   @NotNull
   public final StateFlow<String> getApplicationId() {
      return this.getAdapter().getApplicationId();
   }

   @NotNull
   public final StateFlow<LocalDate> getOemManufactureDate() {
      return this.getAdapter().getOemManufactureDate();
   }

   @NotNull
   public final StateFlow<String> getOemManufactureLocation() {
      return this.getAdapter().getOemManufactureLocation();
   }

   @NotNull
   public final StateFlow<String> getOemBikeId() {
      return this.getAdapter().getOemBikeId();
   }

   @NotNull
   public final StateFlow<String> getBatteryLockNumber() {
      return this.getAdapter().getBatteryLockNumber();
   }

   @NotNull
   public final StateFlow<Double> getMaxGearRatio() {
      return this.getAdapter().getMaxGearRatio();
   }

   @NotNull
   public final StateFlow<Double> getMinGearRatio() {
      return this.getAdapter().getMinGearRatio();
   }

   @NotNull
   public final StateFlow<Integer> getRearWheelCircumference() {
      return FlowKt.asStateFlow(this._rearWheelCircumference);
   }

   @NotNull
   public final StateFlow<UShort> getRearWheelCircumferenceChecksum() {
      return FlowKt.asStateFlow(this._rearWheelCircumferenceChecksum);
   }

   @NotNull
   public final StateFlow<UShort> getRearWheelCircumferenceCorrection() {
      return this.getAdapter().getRearWheelCircumferenceCorrection();
   }

   @NotNull
   public final StateFlow<Boolean> getLightSupported() {
      return this.getAdapter().getLightSupported();
   }

   @NotNull
   public final StateFlow<Bes2BduLightOutput> getLightOutput() {
      return FlowKt.asStateFlow(this._lightOutput);
   }

   @NotNull
   public final StateFlow<Double> getLightPower() {
      return this.getAdapter().getLightPower();
   }

   @NotNull
   public final StateFlow<Boolean> getLightConfigurable() {
      return this.getAdapter().getLightConfigurable();
   }

   @NotNull
   public final StateFlow<Bes2BikeLightConfiguration> getLightConfiguration() {
      return FlowKt.asStateFlow(this._lightConfiguration);
   }

   @NotNull
   public final StateFlow<UByte> getAbsVariantId() {
      return FlowKt.asStateFlow(this._absVariantId);
   }

   @NotNull
   public final StateFlow<UByte> getAbsVariantChecksum() {
      return FlowKt.asStateFlow(this._absVariantChecksum);
   }

   @NotNull
   public final StateFlow<Boolean> getHppEnabled() {
      return this.getAdapter().getHppEnabled();
   }

   @NotNull
   public final StateFlow<Boolean> getWalkAssistEnabled() {
      return this.getAdapter().getWalkAssistEnabled();
   }

   @NotNull
   public final StateFlow<Boolean> getDriveOffEnabled() {
      return this.getAdapter().getDriveOffEnabled();
   }

   @NotNull
   public final StateFlow<Bes2BikeCategory> getBikeType() {
      return this.getAdapter().getBikeType();
   }

   @NotNull
   public final StateFlow<Double> getMaxSpeedForAssistance() {
      return this.getAdapter().getMaxSpeedForAssistance();
   }

   @NotNull
   public final StateFlow<Bes2ModelYear> getModelYear() {
      return this.getAdapter().getModelYear();
   }

   @NotNull
   public final StateFlow<Double> getEnergyConsumption() {
      return FlowKt.asStateFlow(this._energyConsumption);
   }

   @NotNull
   public final StateFlow<Boolean> getEMtbModeEnabled() {
      return this.getAdapter().getEMtbModeEnabled();
   }

   @NotNull
   public final StateFlow<UInt> getDistanceInTurboMode() {
      return this.getAdapter().getDistanceInTurboMode();
   }

   @NotNull
   public final StateFlow<UInt> getDistanceInSportOrEMtbMode() {
      return this.getAdapter().getDistanceInSportOrEMtbMode();
   }

   @NotNull
   public final StateFlow<UInt> getDistanceInTourMode() {
      return this.getAdapter().getDistanceInTourMode();
   }

   @NotNull
   public final StateFlow<UInt> getDistanceInEcoMode() {
      return this.getAdapter().getDistanceInEcoMode();
   }

   @NotNull
   public final StateFlow<UInt> getDistanceWithoutAssistance() {
      return this.getAdapter().getDistanceWithoutAssistance();
   }

   @NotNull
   public final StateFlow<Double> getEnergyInTurboMode() {
      return this.getAdapter().getEnergyInTurboMode();
   }

   @NotNull
   public final StateFlow<Double> getEnergyInSportOrEMtbMode() {
      return this.getAdapter().getEnergyInSportOrEMtbMode();
   }

   @NotNull
   public final StateFlow<Double> getEnergyInTourMode() {
      return this.getAdapter().getEnergyInTourMode();
   }

   @NotNull
   public final StateFlow<Double> getEnergyInEcoMode() {
      return this.getAdapter().getEnergyInEcoMode();
   }

   @NotNull
   public final StateFlow<UInt> getDistanceInUdam1() {
      return this.distanceInUdam1;
   }

   @NotNull
   public final StateFlow<UInt> getDistanceInUdam2() {
      return this.distanceInUdam2;
   }

   @NotNull
   public final StateFlow<UInt> getDistanceInUdam3() {
      return this.distanceInUdam3;
   }

   @NotNull
   public final StateFlow<UInt> getDistanceInUdam4() {
      return this.distanceInUdam4;
   }

   @NotNull
   public final StateFlow<Double> getEnergyInUdam1() {
      return this.energyInUdam1;
   }

   @NotNull
   public final StateFlow<Double> getEnergyInUdam2() {
      return this.energyInUdam2;
   }

   @NotNull
   public final StateFlow<Double> getEnergyInUdam3() {
      return this.energyInUdam3;
   }

   @NotNull
   public final StateFlow<Double> getEnergyInUdam4() {
      return this.energyInUdam4;
   }

   @Override
   protected void doInit() {
      super.doInit();
      this.initLightData();
      this.initLockData();
      this.initGearboxData();
      this.initEnergyConsumptionData();
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(this.getAdapter().getPartNumber12Digits(), this.getAdapter().getPartNumber(), new Bes2MotorInformationService.doInit$1(null)),
            new Bes2MotorInformationService.doInit$2(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.getAdapter().getSerialNumber(), new Bes2MotorInformationService.doInit$3(this, null)), this.getScope());
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(this.getAdapter().getSerialNumberLabel(), this._serialNumberBase, new Bes2MotorInformationService.doInit$4(null)),
            new Bes2MotorInformationService.doInit$5(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(
               this.getAdapter().getRearWheelCircumferenceWithChecksum(),
               this.getAdapter().getRearWheelCircumference(),
               new Bes2MotorInformationService.doInit$6(null)
            ),
            new Bes2MotorInformationService.doInit$7(this, null)
         ),
         this.getScope()
      );
      FlowKt.launchIn(FlowKt.onEach(this.getAdapter().getAbsVariant(), new Bes2MotorInformationService.doInit$8(this, null)), this.getScope());
      Flow $this$map$iv = this.getAdapter().getTotalMotorOnTime();
      Flow $this$unsafeTransform$iv$iv = $this$map$iv;
      FlowKt.launchIn(
         FlowKt.onEach(
            new Bes2MotorInformationService$doInit$$inlined$map$1($this$unsafeTransform$iv$iv, this), new Bes2MotorInformationService.doInit$10(this, null)
         ),
         this.getScope()
      );
      $this$map$iv = this.getAdapter().getTotalPowerOnTime();
      $this$unsafeTransform$iv$iv = $this$map$iv;
      FlowKt.launchIn(
         FlowKt.onEach(
            new Bes2MotorInformationService$doInit$$inlined$map$2($this$unsafeTransform$iv$iv, this), new Bes2MotorInformationService.doInit$12(this, null)
         ),
         this.getScope()
      );
   }

   private final void initGearboxData() {
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(
               this.getAdapter().getGearBoxSerialNumber(), this.getAdapter().getGearBoxVendorId(), new Bes2MotorInformationService.initGearboxData$1(null)
            ),
            new Bes2MotorInformationService.initGearboxData$2(this, null)
         ),
         this.getScope()
      );
   }

   private final void initLockData() {
      FlowKt.launchIn(FlowKt.onEach(this.getAdapter().getDisablerFunction(), new Bes2MotorInformationService.initLockData$1(this, null)), this.getScope());
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.flowCombine(this.getAdapter().getRecoveryIdentifier(), this.getLocked(), new Bes2MotorInformationService.initLockData$2(null)),
            new Bes2MotorInformationService.initLockData$3(this, null)
         ),
         this.getScope()
      );
   }

   private final void initLightData() {
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(
               this.getAdapter().getComponentType(),
               this.getAdapter().getSoftwareVersion(),
               this.getAdapter().getLightOutput(),
               new Bes2MotorInformationService.initLightData$1(null)
            ),
            new Bes2MotorInformationService.initLightData$2(this, null)
         ),
         this.getScope()
      );
      this.ifConnectedMapNotNull(
         this.getAdapter().getLightSupported(),
         this.getAdapter().getLightSwitching(),
         this._lightConfiguration,
         Bes2MotorInformationService.initLightData$3.INSTANCE
      );
   }

   private final void initEnergyConsumptionData() {
      Flow[] flows$iv = new Flow[]{
         this.getAdapter().getEnergyInTurboMode(),
         this.getAdapter().getEnergyInSportOrEMtbMode(),
         this.getAdapter().getEnergyInTourMode(),
         this.getAdapter().getEnergyInEcoMode(),
         this.getAdapter().getEnergyInUdam1(),
         this.getAdapter().getEnergyInUdam2(),
         this.getAdapter().getEnergyInUdam3(),
         this.getAdapter().getEnergyInUdam4()
      };
      flows$iv = flows$iv;
      Flow combinedEnergyConsumption = FlowKt.distinctUntilChanged(
         FlowKt.debounce(new Bes2MotorInformationService$initEnergyConsumptionData$$inlined$combine$1(flows$iv), 50L)
      );
      FlowKt.launchIn(FlowKt.onEach(combinedEnergyConsumption, new Bes2MotorInformationService.initEnergyConsumptionData$1(this, null)), this.getScope());
   }

   @Override
   public void initTypeVariantAndProductNameCalculation() {
      FlowKt.launchIn(
         FlowKt.onEach(
            FlowKt.combine(
               this.getAdapter().getComponentType(),
               this.getAdapter().getProductLine(),
               this.getAdapter().getBikeType(),
               new Bes2MotorInformationService.initTypeVariantAndProductNameCalculation$1(this, null)
            ),
            new Bes2MotorInformationService.initTypeVariantAndProductNameCalculation$2(this, null)
         ),
         this.getScope()
      );
   }

   @NotNull
   @Override
   protected TYPE_VARIANT doCalculateTypeVariant(@Nullable Bes2ComponentType typ) {
      throw new NotImplementedError("Method used but not implemented");
   }

   @NotNull
   @Override
   protected String doCalculateProductName(@Nullable Bes2ComponentType typ) {
      throw new NotImplementedError("Method used but not implemented");
   }

   public static final Semver access$getBDU_GEN2_MY17_VERSION$cp() {
      return BDU_GEN2_MY17_VERSION;
   }

   public static final MutableStateFlow access$get_partNumber$p(Bes2MotorInformationService $this) {
      return $this._partNumber;
   }

   public static final MutableStateFlow access$get_serialNumberBase$p(Bes2MotorInformationService $this) {
      return $this._serialNumberBase;
   }

   public static final MutableStateFlow access$get_rearWheelCircumference$p(Bes2MotorInformationService $this) {
      return $this._rearWheelCircumference;
   }

   public static final MutableStateFlow access$get_rearWheelCircumferenceChecksum$p(Bes2MotorInformationService $this) {
      return $this._rearWheelCircumferenceChecksum;
   }

   public static final MutableStateFlow access$get_absVariantId$p(Bes2MotorInformationService $this) {
      return $this._absVariantId;
   }

   public static final MutableStateFlow access$get_absVariantChecksum$p(Bes2MotorInformationService $this) {
      return $this._absVariantChecksum;
   }

   public static final MutableStateFlow access$get_totalMotorOnTime$p(Bes2MotorInformationService $this) {
      return $this._totalMotorOnTime;
   }

   public static final MutableStateFlow access$get_totalPowerOnTime$p(Bes2MotorInformationService $this) {
      return $this._totalPowerOnTime;
   }

   public static final MutableStateFlow access$get_gearBoxSerialNumber$p(Bes2MotorInformationService $this) {
      return $this._gearBoxSerialNumber;
   }

   public static final MutableStateFlow access$get_lockingEnabled$p(Bes2MotorInformationService $this) {
      return $this._lockingEnabled;
   }

   public static final MutableStateFlow access$get_locked$p(Bes2MotorInformationService $this) {
      return $this._locked;
   }

   public static final MutableStateFlow access$get_disablerRecoveryIdentifier$p(Bes2MotorInformationService $this) {
      return $this._disablerRecoveryIdentifier;
   }

   public static final MutableStateFlow access$get_lightOutput$p(Bes2MotorInformationService $this) {
      return $this._lightOutput;
   }

   public static final MutableStateFlow access$get_energyConsumption$p(Bes2MotorInformationService $this) {
      return $this._energyConsumption;
   }

   public static final Pair access$calculateTypeVariantAndProductName(
      Bes2MotorInformationService $this, Bes2ComponentType typ, Bes2DuProductLine productLine, Bes2BikeCategory bikeType
   ) {
      return $this.calculateTypeVariantAndProductName(typ, productLine, bikeType);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/Bes2MotorInformationService$Companion;",
            "",
            "()V",
            "ACTIVE_LINE",
            "",
            "ACTIVE_LINE_PLUS",
            "BDU_GEN2_MY17_VERSION",
            "Lcom/vdurmont/semver4j/Semver;",
            "getBDU_GEN2_MY17_VERSION",
            "()Lcom/vdurmont/semver4j/Semver;",
            "PERFORMANCE_LINE",
            "PERFORMANCE_LINE_CX",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Semver getBDU_GEN2_MY17_VERSION() {
         return Bes2MotorInformationService.access$getBDU_GEN2_MY17_VERSION$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "", "partNumber12", "partNumber"}
   )
   static final class doInit$1 extends SuspendLambda implements Function3<String, String, Continuation<? super String>, Object> {
      int label;
      Object L$0;
      Object L$1;

      doInit$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               String partNumber12 = (String)this.L$0;
               String partNumber = (String)this.L$1;
               String partNumber12OrPartNumber = partNumber12;
               if (partNumber12 == null) {
                  partNumber12OrPartNumber = partNumber;
               }

               return partNumber12OrPartNumber;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable String p2, @Nullable Continuation<? super String> p3) {
         Bes2MotorInformationService.doInit$1 lambda = new Bes2MotorInformationService.doInit$1(p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$10"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lkotlin/time/Duration;"}
   )
   static final class doInit$10 extends SuspendLambda implements Function2<Duration, Continuation<? super Unit>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke$dnQKTGw
      @Override
      public Object invoke(Duration p1, Continuation<? super Unit> p2) {
         return this.invoke$dnQKTGw(p1, p2);
      }

      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      doInit$10(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               Duration it = (Duration)this.L$0;
               Bes2MotorInformationService.access$get_totalMotorOnTime$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.doInit$10 continuation = new Bes2MotorInformationService.doInit$10(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke$dnQKTGw(@Nullable Duration p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.doInit$10)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$12"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lkotlin/time/Duration;"}
   )
   static final class doInit$12 extends SuspendLambda implements Function2<Duration, Continuation<? super Unit>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke$dnQKTGw
      @Override
      public Object invoke(Duration p1, Continuation<? super Unit> p2) {
         return this.invoke$dnQKTGw(p1, p2);
      }

      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      doInit$12(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               Duration it = (Duration)this.L$0;
               Bes2MotorInformationService.access$get_totalPowerOnTime$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.doInit$12 continuation = new Bes2MotorInformationService.doInit$12(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke$dnQKTGw(@Nullable Duration p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.doInit$12)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      doInit$2(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               String it = (String)this.L$0;
               Bes2MotorInformationService.access$get_partNumber$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.doInit$2 continuation = new Bes2MotorInformationService.doInit$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.doInit$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$3 extends SuspendLambda implements Function2<byte[], Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      doInit$3(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               byte[] it = (byte[])this.L$0;
               MutableStateFlow serialNumberBaseFlow = Bes2MotorInformationService.access$get_serialNumberBase$p(this.this$0);
               String serialNumberBaseValue;
               if (it != null) {
                  Bes2SerialNumberParser serialNumberParser = Bes2SerialNumberParser.INSTANCE;
                  String hexString = HexFormat.of().formatHex(it);
                  Intrinsics.checkNotNullExpressionValue(hexString, "of().formatHex(it)");
                  serialNumberBaseValue = serialNumberParser.getSerialnumberDuVictor(hexString);
               } else {
                  serialNumberBaseValue = (String)null;
               }

               serialNumberBaseFlow.setValue(serialNumberBaseValue);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.doInit$3 continuation = new Bes2MotorInformationService.doInit$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable byte[] p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.doInit$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {"<anonymous>", "", "sn1", "sn2"}
   )
   static final class doInit$4 extends SuspendLambda implements Function3<String, String, Continuation<? super String>, Object> {
      int label;
      Object L$0;
      Object L$1;

      doInit$4(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               String sn1 = (String)this.L$0;
               String sn2 = (String)this.L$1;
               String sn1OrSn2 = sn1;
               if (sn1 == null) {
                  sn1OrSn2 = sn2;
               }

               return sn1OrSn2;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable String p2, @Nullable Continuation<? super String> p3) {
         Bes2MotorInformationService.doInit$4 lambda = new Bes2MotorInformationService.doInit$4(p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$5"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class doInit$5 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      doInit$5(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               String it = (String)this.L$0;
               this.this$0.get_serialNumber().setValue(it != null ? StringsKt.trim(it).toString() : null);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.doInit$5 continuation = new Bes2MotorInformationService.doInit$5(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.doInit$5)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$6"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;",
            "circumferenceWithCs",
            "circumference",
            "Lkotlin/UShort;"
      }
   )
   static final class doInit$6
      extends SuspendLambda
      implements Function3<Bes2BduRearWheelCircumferenceData, UShort, Continuation<? super Bes2BduRearWheelCircumferenceData>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke$ZZp$Xcw
      @Override
      public Object invoke(Bes2BduRearWheelCircumferenceData p1, UShort p2, Continuation<? super Bes2BduRearWheelCircumferenceData> p3) {
         return this.invoke$ZZp$Xcw(p1, p2, p3);
      }

      int label;
      Object L$0;
      Object L$1;

      doInit$6(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2BduRearWheelCircumferenceData circumferenceWithCs = (Bes2BduRearWheelCircumferenceData)this.L$0;
               UShort circumference = (UShort)this.L$1;
               Bes2BduRearWheelCircumferenceData circumferenceData = circumferenceWithCs;
               if (circumferenceWithCs == null) {
                  if (circumference != null) {
                     KotlinBruecke.UShort_unbox$impl(circumference);
                     circumferenceData = new Bes2BduRearWheelCircumferenceData(KotlinBruecke.UShort_unbox$impl(circumference), null, null);
                  } else {
                     circumferenceData = null;
                  }
               }

               return circumferenceData;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke$ZZp$Xcw(
         @Nullable Bes2BduRearWheelCircumferenceData p1, @Nullable UShort p2, @Nullable Continuation<? super Bes2BduRearWheelCircumferenceData> p3
      ) {
         Bes2MotorInformationService.doInit$6 lambda = new Bes2MotorInformationService.doInit$6(p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$7"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduRearWheelCircumferenceData;"}
   )
   static final class doInit$7 extends SuspendLambda implements Function2<Bes2BduRearWheelCircumferenceData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      doInit$7(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               Bes2BduRearWheelCircumferenceData it = (Bes2BduRearWheelCircumferenceData)this.L$0;
               Bes2MotorInformationService.access$get_rearWheelCircumference$p(this.this$0)
                  .setValue(it != null ? Boxing.boxInt(it.getValue$Mh2AYeg() & 65535) : null);
               Bes2MotorInformationService.access$get_rearWheelCircumferenceChecksum$p(this.this$0).setValue(it != null ? it.getChecksum$XRpZGF0() : null);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.doInit$7 continuation = new Bes2MotorInformationService.doInit$7(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BduRearWheelCircumferenceData p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.doInit$7)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$doInit$8"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduAbsVariantData;"}
   )
   static final class doInit$8 extends SuspendLambda implements Function2<Bes2BduAbsVariantData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      doInit$8(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               Bes2BduAbsVariantData it = (Bes2BduAbsVariantData)this.L$0;
               Bes2MotorInformationService.access$get_absVariantId$p(this.this$0)
                  .setValue(it != null ? KotlinBruecke.UByte_box$impl(it.getCode$w2LRezQ()) : null);
               Bes2MotorInformationService.access$get_absVariantChecksum$p(this.this$0)
                  .setValue(it != null ? KotlinBruecke.UByte_box$impl(it.getChecksum$w2LRezQ()) : null);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.doInit$8 continuation = new Bes2MotorInformationService.doInit$8(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BduAbsVariantData p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.doInit$8)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initEnergyConsumptionData$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class initEnergyConsumptionData$1 extends SuspendLambda implements Function2<Double, Continuation<? super Unit>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Object invoke(Double p1, Continuation<? super Unit> p2) {
         return this.invoke(p1.doubleValue(), p2);
      }

      int label;
      double D$0;
      final Bes2MotorInformationService this$0;

      initEnergyConsumptionData$1(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               double it = this.D$0;
               Bes2MotorInformationService.access$get_energyConsumption$p(this.this$0).setValue(Boxing.boxDouble(it));
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.initEnergyConsumptionData$1 continuation = new Bes2MotorInformationService.initEnergyConsumptionData$1(this.this$0, $completion);
         continuation.D$0 = ((Number)value).doubleValue();
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(double p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.initEnergyConsumptionData$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initGearboxData$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {"<anonymous>", "", "serialNumber", "", "vendorId", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2VendorId;"}
   )
   static final class initGearboxData$1 extends SuspendLambda implements Function3<byte[], Bes2VendorId, Continuation<? super String>, Object> {
      int label;
      Object L$0;
      Object L$1;

      initGearboxData$1(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               byte[] serialNumber = (byte[])this.L$0;
               Bes2VendorId vendorId = (Bes2VendorId)this.L$1;
               String gearBoxSerialNumber;
               if (serialNumber != null) {
                  byte[] it = serialNumber;
                  if (vendorId == Bes2VendorId.SHIMANO) {
                     Bes2SerialNumberParser shimanoParser = Bes2SerialNumberParser.INSTANCE;
                     String shimanoHexString = HexFormat.of().formatHex(it);
                     Intrinsics.checkNotNullExpressionValue(shimanoHexString, "of().formatHex(it)");
                     gearBoxSerialNumber = shimanoParser.getSerialnumberEShiftShimano(shimanoHexString);
                  } else {
                     Bes2SerialNumberParser generalParser = Bes2SerialNumberParser.INSTANCE;
                     String generalHexString = HexFormat.of().formatHex(it);
                     Intrinsics.checkNotNullExpressionValue(generalHexString, "of().formatHex(it)");
                     gearBoxSerialNumber = generalParser.getSerialnumberEShiftGeneral(generalHexString);
                  }
               } else {
                  gearBoxSerialNumber = null;
               }

               return gearBoxSerialNumber;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(@Nullable byte[] p1, @Nullable Bes2VendorId p2, @Nullable Continuation<? super String> p3) {
         Bes2MotorInformationService.initGearboxData$1 lambda = new Bes2MotorInformationService.initGearboxData$1(p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initGearboxData$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class initGearboxData$2 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      initGearboxData$2(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               String it = (String)this.L$0;
               Bes2MotorInformationService.access$get_gearBoxSerialNumber$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.initGearboxData$2 continuation = new Bes2MotorInformationService.initGearboxData$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable String p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.initGearboxData$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initLightData$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u008a@",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;",
            "typ",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "softwareVersion",
            "Lcom/vdurmont/semver4j/Semver;",
            "actualValue"
      }
   )
   static final class initLightData$1
      extends SuspendLambda
      implements Function4<Bes2ComponentType, Semver, Bes2BduLightOutput, Continuation<? super Bes2BduLightOutput>, Object> {
      int label;
      Object L$0;
      Object L$1;
      Object L$2;

      initLightData$1(Continuation $completion) {
         super(4, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2ComponentType typ = (Bes2ComponentType)this.L$0;
               Semver softwareVersion = (Semver)this.L$1;
               Bes2BduLightOutput actualValue = (Bes2BduLightOutput)this.L$2;

               return switch (typ == null ? -1 : Bes2MotorInformationService.initLightData$1.WhenMappings.$EnumSwitchMapping$0[typ.ordinal()]) {
                  case 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 -> Bes2BduLightOutput._12V;
                  default -> softwareVersion != null && softwareVersion.compareTo(Bes2MotorInformationService.Companion.getBDU_GEN2_MY17_VERSION()) < 0
                     ? Bes2BduLightOutput._6V
                     : actualValue;
               };
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable Bes2ComponentType p1, @Nullable Semver p2, @Nullable Bes2BduLightOutput p3, @Nullable Continuation<? super Bes2BduLightOutput> p4
      ) {
         Bes2MotorInformationService.initLightData$1 lambda = new Bes2MotorInformationService.initLightData$1(p4);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         lambda.L$2 = p3;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }

      // $FF: synthetic class
      // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
      public static final class WhenMappings {
         public static final int[] $EnumSwitchMapping$0;

         static {
            int[] mapping = new int[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.values().length];
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU310.ordinal()] = 1;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU330.ordinal()] = 2;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU350.ordinal()] = 3;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU365.ordinal()] = 4;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU380.ordinal()] = 5;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU385.ordinal()] = 6;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU386.ordinal()] = 7;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU450.ordinal()] = 8;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU480.ordinal()] = 9;
            mapping[com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType.COMP_BDU490.ordinal()] = 10;
            $EnumSwitchMapping$0 = mapping;
         }
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initLightData$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightOutput;"}
   )
   static final class initLightData$2 extends SuspendLambda implements Function2<Bes2BduLightOutput, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      initLightData$2(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               Bes2BduLightOutput it = (Bes2BduLightOutput)this.L$0;
               Bes2MotorInformationService.access$get_lightOutput$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.initLightData$2 continuation = new Bes2MotorInformationService.initLightData$2(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2BduLightOutput p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.initLightData$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeLightConfiguration;",
            "supported",
            "",
            "switching",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BduLightSwitching;",
            "invoke"
      }
   )
   static final class initLightData$3
      extends Lambda<Bes2BikeLightConfiguration>
      implements Function2<Boolean, Bes2BduLightSwitching, Bes2BikeLightConfiguration> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke
      @Override
      public Bes2BikeLightConfiguration invoke(Boolean p1, Bes2BduLightSwitching p2) {
         return this.invoke(p1.booleanValue(), p2);
      }

      public static final Bes2MotorInformationService.initLightData$3 INSTANCE = new Bes2MotorInformationService.initLightData$3();

      initLightData$3() {
         super(2);
      }

      @NotNull
      public final Bes2BikeLightConfiguration invoke(boolean supported, @NotNull Bes2BduLightSwitching switching) {
         Intrinsics.checkNotNullParameter(switching, "switching");
         return !supported
            ? Bes2BikeLightConfiguration.ALWAYS_OFF
            : (!switching.getDriverSwitchingAllowed() ? Bes2BikeLightConfiguration.ALWAYS_ON : Bes2BikeLightConfiguration.USE_LIGHT_STATUS_AT_SHUTDOWN);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initLockData$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2LockStatus;"}
   )
   static final class initLockData$1 extends SuspendLambda implements Function2<Bes2LockStatus, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      initLockData$1(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               Bes2LockStatus it = (Bes2LockStatus)this.L$0;
               if (it != null) {
                  Bes2MotorInformationService.access$get_lockingEnabled$p(this.this$0).setValue(Boxing.boxBoolean(it.getLockingEnabled()));
                  Bes2MotorInformationService.access$get_locked$p(this.this$0).setValue(Boxing.boxBoolean(it.getLocked()));
               } else {
                  Bes2MotorInformationService.access$get_lockingEnabled$p(this.this$0).setValue(null);
                  Bes2MotorInformationService.access$get_locked$p(this.this$0).setValue(null);
               }

               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.initLockData$1 continuation = new Bes2MotorInformationService.initLockData$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@Nullable Bes2LockStatus p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.initLockData$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initLockData$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@",
      d2 = {"<anonymous>", "", "identifier", "Lkotlin/UInt;", "status", ""}
   )
   static final class initLockData$2 extends SuspendLambda implements Function3<UInt, Boolean, Continuation<? super String>, Object> {
      // REKONSTRUIERT aus Bytecode: synthetische Brücke invoke(Object…) -> invoke$K5VMiEY
      @Override
      public Object invoke(UInt p1, Boolean p2, Continuation<? super String> p3) {
         return this.invoke$K5VMiEY(p1, p2, p3);
      }

      int label;
      Object L$0;
      Object L$1;

      initLockData$2(Continuation $completion) {
         super(3, $completion);
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               UInt identifier = (UInt)this.L$0;
               Boolean status = (Boolean)this.L$1;
               return identifier != null && Intrinsics.areEqual(status, Boxing.boxBoolean(true))
                  ? KotlinBruecke.UInt_toString$impl(KotlinBruecke.UInt_unbox$impl(identifier))
                  : "";
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke$K5VMiEY(@Nullable UInt p1, @Nullable Boolean p2, @Nullable Continuation<? super String> p3) {
         Bes2MotorInformationService.initLockData$2 lambda = new Bes2MotorInformationService.initLockData$2(p3);
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initLockData$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", ""}
   )
   static final class initLockData$3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      initLockData$3(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               String it = (String)this.L$0;
               Bes2MotorInformationService.access$get_disablerRecoveryIdentifier$p(this.this$0).setValue(it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.initLockData$3 continuation = new Bes2MotorInformationService.initLockData$3(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull String p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.initLockData$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initTypeVariantAndProductNameCalculation$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u008a@",
      d2 = {
            "<anonymous>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
            "",
            "ct",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "pl",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2DuProductLine;",
            "bt",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2BikeCategory;"
      }
   )
   static final class initTypeVariantAndProductNameCalculation$1
      extends SuspendLambda
      implements Function4<Bes2ComponentType, Bes2DuProductLine, Bes2BikeCategory, Continuation<? super Pair<? extends TYPE_VARIANT, ? extends String>>, Object> {

      int label;
      Object L$0;
      Object L$1;
      Object L$2;
      final Bes2MotorInformationService this$0;

      initTypeVariantAndProductNameCalculation$1(Bes2MotorInformationService $receiver, Continuation $completion) {
         super(4, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               Bes2ComponentType ct = (Bes2ComponentType)this.L$0;
               Bes2DuProductLine pl = (Bes2DuProductLine)this.L$1;
               Bes2BikeCategory bt = (Bes2BikeCategory)this.L$2;
               return Bes2MotorInformationService.access$calculateTypeVariantAndProductName(this.this$0, ct, pl, bt);
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @Nullable
      public final Object invoke(
         @Nullable Bes2ComponentType p1,
         @Nullable Bes2DuProductLine p2,
         @Nullable Bes2BikeCategory p3,
         @Nullable Continuation<? super Pair<? extends TYPE_VARIANT, ? extends String>> p4
      ) {
         Bes2MotorInformationService.initTypeVariantAndProductNameCalculation$1 lambda = new Bes2MotorInformationService.initTypeVariantAndProductNameCalculation$1(
            this.this$0, p4
         );
         lambda.L$0 = p1;
         lambda.L$1 = p2;
         lambda.L$2 = p3;
         return lambda.invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "Bes2MotorInformationService.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.service.bes2.Bes2MotorInformationService$initTypeVariantAndProductNameCalculation$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "<name for destructuring parameter 0>",
            "Lkotlin/Pair;",
            "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
            ""
      }
   )
   static final class initTypeVariantAndProductNameCalculation$2
      extends SuspendLambda
      implements Function2<Pair<? extends TYPE_VARIANT, ? extends String>, Continuation<? super Unit>, Object> {

      int label;
      Object L$0;
      final Bes2MotorInformationService this$0;

      initTypeVariantAndProductNameCalculation$2(Bes2MotorInformationService $receiver, Continuation $completion) {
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
               Pair pair = (Pair)this.L$0;
               TYPE_VARIANT typeVariant = (TYPE_VARIANT)pair.component1();
               String productName = (String)pair.component2();
               this.this$0.get_typeVariant().setValue(typeVariant);
               this.this$0.get_productName().setValue(productName);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         Bes2MotorInformationService.initTypeVariantAndProductNameCalculation$2 continuation = new Bes2MotorInformationService.initTypeVariantAndProductNameCalculation$2(
            this.this$0, $completion
         );
         continuation.L$0 = value;
         return (Continuation<Unit>)(Object)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull Pair<? extends TYPE_VARIANT, ? extends String> p1, @Nullable Continuation<? super Unit> p2) {
         return ((Bes2MotorInformationService.initTypeVariantAndProductNameCalculation$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }
}
