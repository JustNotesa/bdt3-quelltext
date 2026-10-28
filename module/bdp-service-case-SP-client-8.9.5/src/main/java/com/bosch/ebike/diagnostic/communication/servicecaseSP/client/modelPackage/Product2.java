package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\br\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0010\u00ac\u0001\u00ad\u0001\u00ae\u0001\u00af\u0001\u00b0\u0001\u00b1\u0001\u00b2\u0001\u00b3\u0001B\u00d1\u0004\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010,\u001a\u0004\u0018\u00010-\u0012\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00100\u001a\u0004\u0018\u000101\u0012\n\b\u0003\u00102\u001a\u0004\u0018\u000103\u0012\n\b\u0003\u00104\u001a\u0004\u0018\u000105\u0012\n\b\u0003\u00106\u001a\u0004\u0018\u000107\u0012\n\b\u0003\u00108\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u00109\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010:\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010;\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010=J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0015H\u00c6\u0003J\u0010\u0010|\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\u0010\u0010}\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\u000b\u0010~\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u001cH\u00c6\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0084\u0001\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010-H\u00c6\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u000101H\u00c6\u0003J\f\u0010\u0098\u0001\u001a\u0004\u0018\u000103H\u00c6\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u000105H\u00c6\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u000107H\u00c6\u0003J\u0011\u0010\u009b\u0001\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\u0011\u0010\u009c\u0001\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009e\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00a0\u0001\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010LJ\f\u0010\u00a1\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a2\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a3\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00dc\u0004\u0010\u00a5\u0001\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00100\u001a\u0004\u0018\u0001012\n\b\u0003\u00102\u001a\u0004\u0018\u0001032\n\b\u0003\u00104\u001a\u0004\u0018\u0001052\n\b\u0003\u00106\u001a\u0004\u0018\u0001072\n\b\u0003\u00108\u001a\u0004\u0018\u00010\b2\n\b\u0003\u00109\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010:\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010;\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0003\u0010\u00a6\u0001J\u0015\u0010\u00a7\u0001\u001a\u00020\b2\t\u0010\u00a8\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u000b\u0010\u00a9\u0001\u001a\u00030\u00aa\u0001H\u00d6\u0001J\n\u0010\u00ab\u0001\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010AR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010AR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010AR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u0010AR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010AR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u0010AR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010AR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0013\u0010<\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u0010AR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010AR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010M\u001a\u0004\b\u0007\u0010LR\u0015\u0010\u0017\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010M\u001a\u0004\b\u0017\u0010LR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010M\u001a\u0004\b\u0016\u0010LR\u0015\u00108\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010M\u001a\u0004\b8\u0010LR\u0015\u00109\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010M\u001a\u0004\b9\u0010LR\u0015\u0010\u001e\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010M\u001a\u0004\b\u001e\u0010LR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010AR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u0010AR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010AR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010AR\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u0010AR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u0010AR\u0013\u0010 \u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u0010AR\u0013\u0010!\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010AR\u0013\u0010:\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010AR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u0010AR\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010AR\u0013\u0010#\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bY\u0010AR\u0013\u0010$\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010AR\u0013\u0010%\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u0010AR\u0013\u0010&\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u0010AR\u0013\u0010;\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010AR\u0013\u0010'\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010AR\u0013\u0010(\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b_\u0010AR\u0013\u0010)\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b`\u0010AR\u0013\u0010*\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\ba\u0010AR\u0013\u0010+\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bb\u0010AR\u0013\u0010,\u001a\u0004\u0018\u00010-\u00a2\u0006\b\n\u0000\u001a\u0004\bc\u0010dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\be\u0010fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bg\u0010AR\u0013\u0010.\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bh\u0010AR\u0013\u0010/\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bi\u0010AR\u0013\u00100\u001a\u0004\u0018\u000101\u00a2\u0006\b\n\u0000\u001a\u0004\bj\u0010kR\u0013\u00102\u001a\u0004\u0018\u000103\u00a2\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0013\u00104\u001a\u0004\u0018\u000105\u00a2\u0006\b\n\u0000\u001a\u0004\bn\u0010oR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bp\u0010AR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bq\u0010AR\u0013\u00106\u001a\u0004\u0018\u000107\u00a2\u0006\b\n\u0000\u001a\u0004\br\u0010s\u00a8\u0006\u00b4\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2;",
         "",
         "id",
         "",
         "name",
         "productCode",
         "description",
         "isActive",
         "",
         "createdDate",
         "createdById",
         "lastModifiedDate",
         "lastModifiedById",
         "systemModstamp",
         "family",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Family;",
         "recordTypeId",
         "externalDataSourceId",
         "externalId",
         "displayUrl",
         "quantityUnitOfMeasure",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$QuantityUnitOfMeasure;",
         "isDeleted",
         "isArchived",
         "lastViewedDate",
         "lastReferencedDate",
         "stockKeepingUnit",
         "bikeType",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$BikeType;",
         "extId",
         "isValuableProduct",
         "modelYear",
         "parentHierarchy",
         "partNumber",
         "productDescriptionDe",
         "productDescriptionEn",
         "productDescriptionJa",
         "productDescriptionKo",
         "productDescriptionTranslated",
         "productNameDe",
         "productNameEn",
         "productNameJa",
         "productNameKo",
         "productNameTranslated",
         "productType",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ProductType;",
         "recordTypeName",
         "replacementProduct",
         "replacementType",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ReplacementType;",
         "serialNumberComputationMethod",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$SerialNumberComputationMethod;",
         "status",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Status;",
         "transportationRequirements",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$TransportationRequirements;",
         "isDigitalProduct",
         "isPhysicalProduct",
         "productCategory",
         "productFamily",
         "generation",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Family;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$QuantityUnitOfMeasure;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$BikeType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ProductType;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ReplacementType;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$SerialNumberComputationMethod;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Status;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$TransportationRequirements;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getBikeType",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$BikeType;",
         "getCreatedById",
         "()Ljava/lang/String;",
         "getCreatedDate",
         "getDescription",
         "getDisplayUrl",
         "getExtId",
         "getExternalDataSourceId",
         "getExternalId",
         "getFamily",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Family;",
         "getGeneration",
         "getId",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getLastModifiedById",
         "getLastModifiedDate",
         "getLastReferencedDate",
         "getLastViewedDate",
         "getModelYear",
         "getName",
         "getParentHierarchy",
         "getPartNumber",
         "getProductCategory",
         "getProductCode",
         "getProductDescriptionDe",
         "getProductDescriptionEn",
         "getProductDescriptionJa",
         "getProductDescriptionKo",
         "getProductDescriptionTranslated",
         "getProductFamily",
         "getProductNameDe",
         "getProductNameEn",
         "getProductNameJa",
         "getProductNameKo",
         "getProductNameTranslated",
         "getProductType",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ProductType;",
         "getQuantityUnitOfMeasure",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$QuantityUnitOfMeasure;",
         "getRecordTypeId",
         "getRecordTypeName",
         "getReplacementProduct",
         "getReplacementType",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ReplacementType;",
         "getSerialNumberComputationMethod",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$SerialNumberComputationMethod;",
         "getStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Status;",
         "getStockKeepingUnit",
         "getSystemModstamp",
         "getTransportationRequirements",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$TransportationRequirements;",
         "component1",
         "component10",
         "component11",
         "component12",
         "component13",
         "component14",
         "component15",
         "component16",
         "component17",
         "component18",
         "component19",
         "component2",
         "component20",
         "component21",
         "component22",
         "component23",
         "component24",
         "component25",
         "component26",
         "component27",
         "component28",
         "component29",
         "component3",
         "component30",
         "component31",
         "component32",
         "component33",
         "component34",
         "component35",
         "component36",
         "component37",
         "component38",
         "component39",
         "component4",
         "component40",
         "component41",
         "component42",
         "component43",
         "component44",
         "component45",
         "component46",
         "component47",
         "component48",
         "component49",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Family;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$QuantityUnitOfMeasure;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$BikeType;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ProductType;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ReplacementType;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$SerialNumberComputationMethod;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Status;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$TransportationRequirements;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "BikeType",
         "Family",
         "ProductType",
         "QuantityUnitOfMeasure",
         "ReplacementType",
         "SerialNumberComputationMethod",
         "Status",
         "TransportationRequirements",
         "bdp-service-case-SP-client"
   }
)
public final class Product2 {
   @Nullable
   private final String id;
   @Nullable
   private final String name;
   @Nullable
   private final String productCode;
   @Nullable
   private final String description;
   @Nullable
   private final Boolean isActive;
   @Nullable
   private final String createdDate;
   @Nullable
   private final String createdById;
   @Nullable
   private final String lastModifiedDate;
   @Nullable
   private final String lastModifiedById;
   @Nullable
   private final String systemModstamp;
   @Nullable
   private final Product2.Family family;
   @Nullable
   private final String recordTypeId;
   @Nullable
   private final String externalDataSourceId;
   @Nullable
   private final String externalId;
   @Nullable
   private final String displayUrl;
   @Nullable
   private final Product2.QuantityUnitOfMeasure quantityUnitOfMeasure;
   @Nullable
   private final Boolean isDeleted;
   @Nullable
   private final Boolean isArchived;
   @Nullable
   private final String lastViewedDate;
   @Nullable
   private final String lastReferencedDate;
   @Nullable
   private final String stockKeepingUnit;
   @Nullable
   private final Product2.BikeType bikeType;
   @Nullable
   private final String extId;
   @Nullable
   private final Boolean isValuableProduct;
   @Nullable
   private final String modelYear;
   @Nullable
   private final String parentHierarchy;
   @Nullable
   private final String partNumber;
   @Nullable
   private final String productDescriptionDe;
   @Nullable
   private final String productDescriptionEn;
   @Nullable
   private final String productDescriptionJa;
   @Nullable
   private final String productDescriptionKo;
   @Nullable
   private final String productDescriptionTranslated;
   @Nullable
   private final String productNameDe;
   @Nullable
   private final String productNameEn;
   @Nullable
   private final String productNameJa;
   @Nullable
   private final String productNameKo;
   @Nullable
   private final String productNameTranslated;
   @Nullable
   private final Product2.ProductType productType;
   @Nullable
   private final String recordTypeName;
   @Nullable
   private final String replacementProduct;
   @Nullable
   private final Product2.ReplacementType replacementType;
   @Nullable
   private final Product2.SerialNumberComputationMethod serialNumberComputationMethod;
   @Nullable
   private final Product2.Status status;
   @Nullable
   private final Product2.TransportationRequirements transportationRequirements;
   @Nullable
   private final Boolean isDigitalProduct;
   @Nullable
   private final Boolean isPhysicalProduct;
   @Nullable
   private final String productCategory;
   @Nullable
   private final String productFamily;
   @Nullable
   private final String generation;

   public Product2(
      @Json(name = "id") @Nullable String id,
      @Json(name = "name") @Nullable String name,
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "description") @Nullable String description,
      @Json(name = "isActive") @Nullable Boolean isActive,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "family") @Nullable Product2.Family family,
      @Json(name = "recordTypeId") @Nullable String recordTypeId,
      @Json(name = "externalDataSourceId") @Nullable String externalDataSourceId,
      @Json(name = "externalId") @Nullable String externalId,
      @Json(name = "displayUrl") @Nullable String displayUrl,
      @Json(name = "quantityUnitOfMeasure") @Nullable Product2.QuantityUnitOfMeasure quantityUnitOfMeasure,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "isArchived") @Nullable Boolean isArchived,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "stockKeepingUnit") @Nullable String stockKeepingUnit,
      @Json(name = "bikeType") @Nullable Product2.BikeType bikeType,
      @Json(name = "extId") @Nullable String extId,
      @Json(name = "isValuableProduct") @Nullable Boolean isValuableProduct,
      @Json(name = "modelYear") @Nullable String modelYear,
      @Json(name = "parentHierarchy") @Nullable String parentHierarchy,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "productDescriptionDe") @Nullable String productDescriptionDe,
      @Json(name = "productDescriptionEn") @Nullable String productDescriptionEn,
      @Json(name = "productDescriptionJa") @Nullable String productDescriptionJa,
      @Json(name = "productDescriptionKo") @Nullable String productDescriptionKo,
      @Json(name = "productDescriptionTranslated") @Nullable String productDescriptionTranslated,
      @Json(name = "productNameDe") @Nullable String productNameDe,
      @Json(name = "productNameEn") @Nullable String productNameEn,
      @Json(name = "productNameJa") @Nullable String productNameJa,
      @Json(name = "productNameKo") @Nullable String productNameKo,
      @Json(name = "productNameTranslated") @Nullable String productNameTranslated,
      @Json(name = "productType") @Nullable Product2.ProductType productType,
      @Json(name = "recordTypeName") @Nullable String recordTypeName,
      @Json(name = "replacementProduct") @Nullable String replacementProduct,
      @Json(name = "replacementType") @Nullable Product2.ReplacementType replacementType,
      @Json(name = "serialNumberComputationMethod") @Nullable Product2.SerialNumberComputationMethod serialNumberComputationMethod,
      @Json(name = "status") @Nullable Product2.Status status,
      @Json(name = "transportationRequirements") @Nullable Product2.TransportationRequirements transportationRequirements,
      @Json(name = "isDigitalProduct") @Nullable Boolean isDigitalProduct,
      @Json(name = "isPhysicalProduct") @Nullable Boolean isPhysicalProduct,
      @Json(name = "productCategory") @Nullable String productCategory,
      @Json(name = "productFamily") @Nullable String productFamily,
      @Json(name = "generation") @Nullable String generation
   ) {
      this.id = id;
      this.name = name;
      this.productCode = productCode;
      this.description = description;
      this.isActive = isActive;
      this.createdDate = createdDate;
      this.createdById = createdById;
      this.lastModifiedDate = lastModifiedDate;
      this.lastModifiedById = lastModifiedById;
      this.systemModstamp = systemModstamp;
      this.family = family;
      this.recordTypeId = recordTypeId;
      this.externalDataSourceId = externalDataSourceId;
      this.externalId = externalId;
      this.displayUrl = displayUrl;
      this.quantityUnitOfMeasure = quantityUnitOfMeasure;
      this.isDeleted = isDeleted;
      this.isArchived = isArchived;
      this.lastViewedDate = lastViewedDate;
      this.lastReferencedDate = lastReferencedDate;
      this.stockKeepingUnit = stockKeepingUnit;
      this.bikeType = bikeType;
      this.extId = extId;
      this.isValuableProduct = isValuableProduct;
      this.modelYear = modelYear;
      this.parentHierarchy = parentHierarchy;
      this.partNumber = partNumber;
      this.productDescriptionDe = productDescriptionDe;
      this.productDescriptionEn = productDescriptionEn;
      this.productDescriptionJa = productDescriptionJa;
      this.productDescriptionKo = productDescriptionKo;
      this.productDescriptionTranslated = productDescriptionTranslated;
      this.productNameDe = productNameDe;
      this.productNameEn = productNameEn;
      this.productNameJa = productNameJa;
      this.productNameKo = productNameKo;
      this.productNameTranslated = productNameTranslated;
      this.productType = productType;
      this.recordTypeName = recordTypeName;
      this.replacementProduct = replacementProduct;
      this.replacementType = replacementType;
      this.serialNumberComputationMethod = serialNumberComputationMethod;
      this.status = status;
      this.transportationRequirements = transportationRequirements;
      this.isDigitalProduct = isDigitalProduct;
      this.isPhysicalProduct = isPhysicalProduct;
      this.productCategory = productCategory;
      this.productFamily = productFamily;
      this.generation = generation;
   }

   public Product2(
      String var1,
      String var2,
      String var3,
      String var4,
      Boolean var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      Product2.Family var11,
      String var12,
      String var13,
      String var14,
      String var15,
      Product2.QuantityUnitOfMeasure var16,
      Boolean var17,
      Boolean var18,
      String var19,
      String var20,
      String var21,
      Product2.BikeType var22,
      String var23,
      Boolean var24,
      String var25,
      String var26,
      String var27,
      String var28,
      String var29,
      String var30,
      String var31,
      String var32,
      String var33,
      String var34,
      String var35,
      String var36,
      String var37,
      Product2.ProductType var38,
      String var39,
      String var40,
      Product2.ReplacementType var41,
      Product2.SerialNumberComputationMethod var42,
      Product2.Status var43,
      Product2.TransportationRequirements var44,
      Boolean var45,
      Boolean var46,
      String var47,
      String var48,
      String var49,
      int var50,
      int var51,
      DefaultConstructorMarker var52
   ) {
      if ((var50 & 1) != 0) {
         var1 = null;
      }

      if ((var50 & 2) != 0) {
         var2 = null;
      }

      if ((var50 & 4) != 0) {
         var3 = null;
      }

      if ((var50 & 8) != 0) {
         var4 = null;
      }

      if ((var50 & 16) != 0) {
         var5 = null;
      }

      if ((var50 & 32) != 0) {
         var6 = null;
      }

      if ((var50 & 64) != 0) {
         var7 = null;
      }

      if ((var50 & 128) != 0) {
         var8 = null;
      }

      if ((var50 & 256) != 0) {
         var9 = null;
      }

      if ((var50 & 512) != 0) {
         var10 = null;
      }

      if ((var50 & 1024) != 0) {
         var11 = null;
      }

      if ((var50 & 2048) != 0) {
         var12 = null;
      }

      if ((var50 & 4096) != 0) {
         var13 = null;
      }

      if ((var50 & 8192) != 0) {
         var14 = null;
      }

      if ((var50 & 16384) != 0) {
         var15 = null;
      }

      if ((var50 & 32768) != 0) {
         var16 = null;
      }

      if ((var50 & 65536) != 0) {
         var17 = null;
      }

      if ((var50 & 131072) != 0) {
         var18 = null;
      }

      if ((var50 & 262144) != 0) {
         var19 = null;
      }

      if ((var50 & 524288) != 0) {
         var20 = null;
      }

      if ((var50 & 1048576) != 0) {
         var21 = null;
      }

      if ((var50 & 2097152) != 0) {
         var22 = null;
      }

      if ((var50 & 4194304) != 0) {
         var23 = null;
      }

      if ((var50 & 8388608) != 0) {
         var24 = null;
      }

      if ((var50 & 16777216) != 0) {
         var25 = null;
      }

      if ((var50 & 33554432) != 0) {
         var26 = null;
      }

      if ((var50 & 67108864) != 0) {
         var27 = null;
      }

      if ((var50 & 134217728) != 0) {
         var28 = null;
      }

      if ((var50 & 268435456) != 0) {
         var29 = null;
      }

      if ((var50 & 536870912) != 0) {
         var30 = null;
      }

      if ((var50 & 1073741824) != 0) {
         var31 = null;
      }

      if ((var50 & -2147483648) != 0) {
         var32 = null;
      }

      if ((var51 & 1) != 0) {
         var33 = null;
      }

      if ((var51 & 2) != 0) {
         var34 = null;
      }

      if ((var51 & 4) != 0) {
         var35 = null;
      }

      if ((var51 & 8) != 0) {
         var36 = null;
      }

      if ((var51 & 16) != 0) {
         var37 = null;
      }

      if ((var51 & 32) != 0) {
         var38 = null;
      }

      if ((var51 & 64) != 0) {
         var39 = null;
      }

      if ((var51 & 128) != 0) {
         var40 = null;
      }

      if ((var51 & 256) != 0) {
         var41 = null;
      }

      if ((var51 & 512) != 0) {
         var42 = null;
      }

      if ((var51 & 1024) != 0) {
         var43 = null;
      }

      if ((var51 & 2048) != 0) {
         var44 = null;
      }

      if ((var51 & 4096) != 0) {
         var45 = null;
      }

      if ((var51 & 8192) != 0) {
         var46 = null;
      }

      if ((var51 & 16384) != 0) {
         var47 = null;
      }

      if ((var51 & 32768) != 0) {
         var48 = null;
      }

      if ((var51 & 65536) != 0) {
         var49 = null;
      }

      this(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25,
         var26,
         var27,
         var28,
         var29,
         var30,
         var31,
         var32,
         var33,
         var34,
         var35,
         var36,
         var37,
         var38,
         var39,
         var40,
         var41,
         var42,
         var43,
         var44,
         var45,
         var46,
         var47,
         var48,
         var49
      );
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getProductCode() {
      return this.productCode;
   }

   @Nullable
   public final String getDescription() {
      return this.description;
   }

   @Nullable
   public final Boolean isActive() {
      return this.isActive;
   }

   @Nullable
   public final String getCreatedDate() {
      return this.createdDate;
   }

   @Nullable
   public final String getCreatedById() {
      return this.createdById;
   }

   @Nullable
   public final String getLastModifiedDate() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String getLastModifiedById() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String getSystemModstamp() {
      return this.systemModstamp;
   }

   @Nullable
   public final Product2.Family getFamily() {
      return this.family;
   }

   @Nullable
   public final String getRecordTypeId() {
      return this.recordTypeId;
   }

   @Nullable
   public final String getExternalDataSourceId() {
      return this.externalDataSourceId;
   }

   @Nullable
   public final String getExternalId() {
      return this.externalId;
   }

   @Nullable
   public final String getDisplayUrl() {
      return this.displayUrl;
   }

   @Nullable
   public final Product2.QuantityUnitOfMeasure getQuantityUnitOfMeasure() {
      return this.quantityUnitOfMeasure;
   }

   @Nullable
   public final Boolean isDeleted() {
      return this.isDeleted;
   }

   @Nullable
   public final Boolean isArchived() {
      return this.isArchived;
   }

   @Nullable
   public final String getLastViewedDate() {
      return this.lastViewedDate;
   }

   @Nullable
   public final String getLastReferencedDate() {
      return this.lastReferencedDate;
   }

   @Nullable
   public final String getStockKeepingUnit() {
      return this.stockKeepingUnit;
   }

   @Nullable
   public final Product2.BikeType getBikeType() {
      return this.bikeType;
   }

   @Nullable
   public final String getExtId() {
      return this.extId;
   }

   @Nullable
   public final Boolean isValuableProduct() {
      return this.isValuableProduct;
   }

   @Nullable
   public final String getModelYear() {
      return this.modelYear;
   }

   @Nullable
   public final String getParentHierarchy() {
      return this.parentHierarchy;
   }

   @Nullable
   public final String getPartNumber() {
      return this.partNumber;
   }

   @Nullable
   public final String getProductDescriptionDe() {
      return this.productDescriptionDe;
   }

   @Nullable
   public final String getProductDescriptionEn() {
      return this.productDescriptionEn;
   }

   @Nullable
   public final String getProductDescriptionJa() {
      return this.productDescriptionJa;
   }

   @Nullable
   public final String getProductDescriptionKo() {
      return this.productDescriptionKo;
   }

   @Nullable
   public final String getProductDescriptionTranslated() {
      return this.productDescriptionTranslated;
   }

   @Nullable
   public final String getProductNameDe() {
      return this.productNameDe;
   }

   @Nullable
   public final String getProductNameEn() {
      return this.productNameEn;
   }

   @Nullable
   public final String getProductNameJa() {
      return this.productNameJa;
   }

   @Nullable
   public final String getProductNameKo() {
      return this.productNameKo;
   }

   @Nullable
   public final String getProductNameTranslated() {
      return this.productNameTranslated;
   }

   @Nullable
   public final Product2.ProductType getProductType() {
      return this.productType;
   }

   @Nullable
   public final String getRecordTypeName() {
      return this.recordTypeName;
   }

   @Nullable
   public final String getReplacementProduct() {
      return this.replacementProduct;
   }

   @Nullable
   public final Product2.ReplacementType getReplacementType() {
      return this.replacementType;
   }

   @Nullable
   public final Product2.SerialNumberComputationMethod getSerialNumberComputationMethod() {
      return this.serialNumberComputationMethod;
   }

   @Nullable
   public final Product2.Status getStatus() {
      return this.status;
   }

   @Nullable
   public final Product2.TransportationRequirements getTransportationRequirements() {
      return this.transportationRequirements;
   }

   @Nullable
   public final Boolean isDigitalProduct() {
      return this.isDigitalProduct;
   }

   @Nullable
   public final Boolean isPhysicalProduct() {
      return this.isPhysicalProduct;
   }

   @Nullable
   public final String getProductCategory() {
      return this.productCategory;
   }

   @Nullable
   public final String getProductFamily() {
      return this.productFamily;
   }

   @Nullable
   public final String getGeneration() {
      return this.generation;
   }

   @Nullable
   public final String component1() {
      return this.id;
   }

   @Nullable
   public final String component2() {
      return this.name;
   }

   @Nullable
   public final String component3() {
      return this.productCode;
   }

   @Nullable
   public final String component4() {
      return this.description;
   }

   @Nullable
   public final Boolean component5() {
      return this.isActive;
   }

   @Nullable
   public final String component6() {
      return this.createdDate;
   }

   @Nullable
   public final String component7() {
      return this.createdById;
   }

   @Nullable
   public final String component8() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String component9() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String component10() {
      return this.systemModstamp;
   }

   @Nullable
   public final Product2.Family component11() {
      return this.family;
   }

   @Nullable
   public final String component12() {
      return this.recordTypeId;
   }

   @Nullable
   public final String component13() {
      return this.externalDataSourceId;
   }

   @Nullable
   public final String component14() {
      return this.externalId;
   }

   @Nullable
   public final String component15() {
      return this.displayUrl;
   }

   @Nullable
   public final Product2.QuantityUnitOfMeasure component16() {
      return this.quantityUnitOfMeasure;
   }

   @Nullable
   public final Boolean component17() {
      return this.isDeleted;
   }

   @Nullable
   public final Boolean component18() {
      return this.isArchived;
   }

   @Nullable
   public final String component19() {
      return this.lastViewedDate;
   }

   @Nullable
   public final String component20() {
      return this.lastReferencedDate;
   }

   @Nullable
   public final String component21() {
      return this.stockKeepingUnit;
   }

   @Nullable
   public final Product2.BikeType component22() {
      return this.bikeType;
   }

   @Nullable
   public final String component23() {
      return this.extId;
   }

   @Nullable
   public final Boolean component24() {
      return this.isValuableProduct;
   }

   @Nullable
   public final String component25() {
      return this.modelYear;
   }

   @Nullable
   public final String component26() {
      return this.parentHierarchy;
   }

   @Nullable
   public final String component27() {
      return this.partNumber;
   }

   @Nullable
   public final String component28() {
      return this.productDescriptionDe;
   }

   @Nullable
   public final String component29() {
      return this.productDescriptionEn;
   }

   @Nullable
   public final String component30() {
      return this.productDescriptionJa;
   }

   @Nullable
   public final String component31() {
      return this.productDescriptionKo;
   }

   @Nullable
   public final String component32() {
      return this.productDescriptionTranslated;
   }

   @Nullable
   public final String component33() {
      return this.productNameDe;
   }

   @Nullable
   public final String component34() {
      return this.productNameEn;
   }

   @Nullable
   public final String component35() {
      return this.productNameJa;
   }

   @Nullable
   public final String component36() {
      return this.productNameKo;
   }

   @Nullable
   public final String component37() {
      return this.productNameTranslated;
   }

   @Nullable
   public final Product2.ProductType component38() {
      return this.productType;
   }

   @Nullable
   public final String component39() {
      return this.recordTypeName;
   }

   @Nullable
   public final String component40() {
      return this.replacementProduct;
   }

   @Nullable
   public final Product2.ReplacementType component41() {
      return this.replacementType;
   }

   @Nullable
   public final Product2.SerialNumberComputationMethod component42() {
      return this.serialNumberComputationMethod;
   }

   @Nullable
   public final Product2.Status component43() {
      return this.status;
   }

   @Nullable
   public final Product2.TransportationRequirements component44() {
      return this.transportationRequirements;
   }

   @Nullable
   public final Boolean component45() {
      return this.isDigitalProduct;
   }

   @Nullable
   public final Boolean component46() {
      return this.isPhysicalProduct;
   }

   @Nullable
   public final String component47() {
      return this.productCategory;
   }

   @Nullable
   public final String component48() {
      return this.productFamily;
   }

   @Nullable
   public final String component49() {
      return this.generation;
   }

   @NotNull
   public final Product2 copy(
      @Json(name = "id") @Nullable String id,
      @Json(name = "name") @Nullable String name,
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "description") @Nullable String description,
      @Json(name = "isActive") @Nullable Boolean isActive,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "family") @Nullable Product2.Family family,
      @Json(name = "recordTypeId") @Nullable String recordTypeId,
      @Json(name = "externalDataSourceId") @Nullable String externalDataSourceId,
      @Json(name = "externalId") @Nullable String externalId,
      @Json(name = "displayUrl") @Nullable String displayUrl,
      @Json(name = "quantityUnitOfMeasure") @Nullable Product2.QuantityUnitOfMeasure quantityUnitOfMeasure,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "isArchived") @Nullable Boolean isArchived,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "stockKeepingUnit") @Nullable String stockKeepingUnit,
      @Json(name = "bikeType") @Nullable Product2.BikeType bikeType,
      @Json(name = "extId") @Nullable String extId,
      @Json(name = "isValuableProduct") @Nullable Boolean isValuableProduct,
      @Json(name = "modelYear") @Nullable String modelYear,
      @Json(name = "parentHierarchy") @Nullable String parentHierarchy,
      @Json(name = "partNumber") @Nullable String partNumber,
      @Json(name = "productDescriptionDe") @Nullable String productDescriptionDe,
      @Json(name = "productDescriptionEn") @Nullable String productDescriptionEn,
      @Json(name = "productDescriptionJa") @Nullable String productDescriptionJa,
      @Json(name = "productDescriptionKo") @Nullable String productDescriptionKo,
      @Json(name = "productDescriptionTranslated") @Nullable String productDescriptionTranslated,
      @Json(name = "productNameDe") @Nullable String productNameDe,
      @Json(name = "productNameEn") @Nullable String productNameEn,
      @Json(name = "productNameJa") @Nullable String productNameJa,
      @Json(name = "productNameKo") @Nullable String productNameKo,
      @Json(name = "productNameTranslated") @Nullable String productNameTranslated,
      @Json(name = "productType") @Nullable Product2.ProductType productType,
      @Json(name = "recordTypeName") @Nullable String recordTypeName,
      @Json(name = "replacementProduct") @Nullable String replacementProduct,
      @Json(name = "replacementType") @Nullable Product2.ReplacementType replacementType,
      @Json(name = "serialNumberComputationMethod") @Nullable Product2.SerialNumberComputationMethod serialNumberComputationMethod,
      @Json(name = "status") @Nullable Product2.Status status,
      @Json(name = "transportationRequirements") @Nullable Product2.TransportationRequirements transportationRequirements,
      @Json(name = "isDigitalProduct") @Nullable Boolean isDigitalProduct,
      @Json(name = "isPhysicalProduct") @Nullable Boolean isPhysicalProduct,
      @Json(name = "productCategory") @Nullable String productCategory,
      @Json(name = "productFamily") @Nullable String productFamily,
      @Json(name = "generation") @Nullable String generation
   ) {
      return new Product2(
         id,
         name,
         productCode,
         description,
         isActive,
         createdDate,
         createdById,
         lastModifiedDate,
         lastModifiedById,
         systemModstamp,
         family,
         recordTypeId,
         externalDataSourceId,
         externalId,
         displayUrl,
         quantityUnitOfMeasure,
         isDeleted,
         isArchived,
         lastViewedDate,
         lastReferencedDate,
         stockKeepingUnit,
         bikeType,
         extId,
         isValuableProduct,
         modelYear,
         parentHierarchy,
         partNumber,
         productDescriptionDe,
         productDescriptionEn,
         productDescriptionJa,
         productDescriptionKo,
         productDescriptionTranslated,
         productNameDe,
         productNameEn,
         productNameJa,
         productNameKo,
         productNameTranslated,
         productType,
         recordTypeName,
         replacementProduct,
         replacementType,
         serialNumberComputationMethod,
         status,
         transportationRequirements,
         isDigitalProduct,
         isPhysicalProduct,
         productCategory,
         productFamily,
         generation
      );
   }

   public static Product2 copy$default(
      Product2 var0,
      String var1,
      String var2,
      String var3,
      String var4,
      Boolean var5,
      String var6,
      String var7,
      String var8,
      String var9,
      String var10,
      Product2.Family var11,
      String var12,
      String var13,
      String var14,
      String var15,
      Product2.QuantityUnitOfMeasure var16,
      Boolean var17,
      Boolean var18,
      String var19,
      String var20,
      String var21,
      Product2.BikeType var22,
      String var23,
      Boolean var24,
      String var25,
      String var26,
      String var27,
      String var28,
      String var29,
      String var30,
      String var31,
      String var32,
      String var33,
      String var34,
      String var35,
      String var36,
      String var37,
      Product2.ProductType var38,
      String var39,
      String var40,
      Product2.ReplacementType var41,
      Product2.SerialNumberComputationMethod var42,
      Product2.Status var43,
      Product2.TransportationRequirements var44,
      Boolean var45,
      Boolean var46,
      String var47,
      String var48,
      String var49,
      int var50,
      int var51,
      Object var52
   ) {
      if ((var50 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var50 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var50 & 4) != 0) {
         var3 = var0.productCode;
      }

      if ((var50 & 8) != 0) {
         var4 = var0.description;
      }

      if ((var50 & 16) != 0) {
         var5 = var0.isActive;
      }

      if ((var50 & 32) != 0) {
         var6 = var0.createdDate;
      }

      if ((var50 & 64) != 0) {
         var7 = var0.createdById;
      }

      if ((var50 & 128) != 0) {
         var8 = var0.lastModifiedDate;
      }

      if ((var50 & 256) != 0) {
         var9 = var0.lastModifiedById;
      }

      if ((var50 & 512) != 0) {
         var10 = var0.systemModstamp;
      }

      if ((var50 & 1024) != 0) {
         var11 = var0.family;
      }

      if ((var50 & 2048) != 0) {
         var12 = var0.recordTypeId;
      }

      if ((var50 & 4096) != 0) {
         var13 = var0.externalDataSourceId;
      }

      if ((var50 & 8192) != 0) {
         var14 = var0.externalId;
      }

      if ((var50 & 16384) != 0) {
         var15 = var0.displayUrl;
      }

      if ((var50 & 32768) != 0) {
         var16 = var0.quantityUnitOfMeasure;
      }

      if ((var50 & 65536) != 0) {
         var17 = var0.isDeleted;
      }

      if ((var50 & 131072) != 0) {
         var18 = var0.isArchived;
      }

      if ((var50 & 262144) != 0) {
         var19 = var0.lastViewedDate;
      }

      if ((var50 & 524288) != 0) {
         var20 = var0.lastReferencedDate;
      }

      if ((var50 & 1048576) != 0) {
         var21 = var0.stockKeepingUnit;
      }

      if ((var50 & 2097152) != 0) {
         var22 = var0.bikeType;
      }

      if ((var50 & 4194304) != 0) {
         var23 = var0.extId;
      }

      if ((var50 & 8388608) != 0) {
         var24 = var0.isValuableProduct;
      }

      if ((var50 & 16777216) != 0) {
         var25 = var0.modelYear;
      }

      if ((var50 & 33554432) != 0) {
         var26 = var0.parentHierarchy;
      }

      if ((var50 & 67108864) != 0) {
         var27 = var0.partNumber;
      }

      if ((var50 & 134217728) != 0) {
         var28 = var0.productDescriptionDe;
      }

      if ((var50 & 268435456) != 0) {
         var29 = var0.productDescriptionEn;
      }

      if ((var50 & 536870912) != 0) {
         var30 = var0.productDescriptionJa;
      }

      if ((var50 & 1073741824) != 0) {
         var31 = var0.productDescriptionKo;
      }

      if ((var50 & -2147483648) != 0) {
         var32 = var0.productDescriptionTranslated;
      }

      if ((var51 & 1) != 0) {
         var33 = var0.productNameDe;
      }

      if ((var51 & 2) != 0) {
         var34 = var0.productNameEn;
      }

      if ((var51 & 4) != 0) {
         var35 = var0.productNameJa;
      }

      if ((var51 & 8) != 0) {
         var36 = var0.productNameKo;
      }

      if ((var51 & 16) != 0) {
         var37 = var0.productNameTranslated;
      }

      if ((var51 & 32) != 0) {
         var38 = var0.productType;
      }

      if ((var51 & 64) != 0) {
         var39 = var0.recordTypeName;
      }

      if ((var51 & 128) != 0) {
         var40 = var0.replacementProduct;
      }

      if ((var51 & 256) != 0) {
         var41 = var0.replacementType;
      }

      if ((var51 & 512) != 0) {
         var42 = var0.serialNumberComputationMethod;
      }

      if ((var51 & 1024) != 0) {
         var43 = var0.status;
      }

      if ((var51 & 2048) != 0) {
         var44 = var0.transportationRequirements;
      }

      if ((var51 & 4096) != 0) {
         var45 = var0.isDigitalProduct;
      }

      if ((var51 & 8192) != 0) {
         var46 = var0.isPhysicalProduct;
      }

      if ((var51 & 16384) != 0) {
         var47 = var0.productCategory;
      }

      if ((var51 & 32768) != 0) {
         var48 = var0.productFamily;
      }

      if ((var51 & 65536) != 0) {
         var49 = var0.generation;
      }

      return var0.copy(
         var1,
         var2,
         var3,
         var4,
         var5,
         var6,
         var7,
         var8,
         var9,
         var10,
         var11,
         var12,
         var13,
         var14,
         var15,
         var16,
         var17,
         var18,
         var19,
         var20,
         var21,
         var22,
         var23,
         var24,
         var25,
         var26,
         var27,
         var28,
         var29,
         var30,
         var31,
         var32,
         var33,
         var34,
         var35,
         var36,
         var37,
         var38,
         var39,
         var40,
         var41,
         var42,
         var43,
         var44,
         var45,
         var46,
         var47,
         var48,
         var49
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "Product2(id="
         + this.id
         + ", name="
         + this.name
         + ", productCode="
         + this.productCode
         + ", description="
         + this.description
         + ", isActive="
         + this.isActive
         + ", createdDate="
         + this.createdDate
         + ", createdById="
         + this.createdById
         + ", lastModifiedDate="
         + this.lastModifiedDate
         + ", lastModifiedById="
         + this.lastModifiedById
         + ", systemModstamp="
         + this.systemModstamp
         + ", family="
         + this.family
         + ", recordTypeId="
         + this.recordTypeId
         + ", externalDataSourceId="
         + this.externalDataSourceId
         + ", externalId="
         + this.externalId
         + ", displayUrl="
         + this.displayUrl
         + ", quantityUnitOfMeasure="
         + this.quantityUnitOfMeasure
         + ", isDeleted="
         + this.isDeleted
         + ", isArchived="
         + this.isArchived
         + ", lastViewedDate="
         + this.lastViewedDate
         + ", lastReferencedDate="
         + this.lastReferencedDate
         + ", stockKeepingUnit="
         + this.stockKeepingUnit
         + ", bikeType="
         + this.bikeType
         + ", extId="
         + this.extId
         + ", isValuableProduct="
         + this.isValuableProduct
         + ", modelYear="
         + this.modelYear
         + ", parentHierarchy="
         + this.parentHierarchy
         + ", partNumber="
         + this.partNumber
         + ", productDescriptionDe="
         + this.productDescriptionDe
         + ", productDescriptionEn="
         + this.productDescriptionEn
         + ", productDescriptionJa="
         + this.productDescriptionJa
         + ", productDescriptionKo="
         + this.productDescriptionKo
         + ", productDescriptionTranslated="
         + this.productDescriptionTranslated
         + ", productNameDe="
         + this.productNameDe
         + ", productNameEn="
         + this.productNameEn
         + ", productNameJa="
         + this.productNameJa
         + ", productNameKo="
         + this.productNameKo
         + ", productNameTranslated="
         + this.productNameTranslated
         + ", productType="
         + this.productType
         + ", recordTypeName="
         + this.recordTypeName
         + ", replacementProduct="
         + this.replacementProduct
         + ", replacementType="
         + this.replacementType
         + ", serialNumberComputationMethod="
         + this.serialNumberComputationMethod
         + ", status="
         + this.status
         + ", transportationRequirements="
         + this.transportationRequirements
         + ", isDigitalProduct="
         + this.isDigitalProduct
         + ", isPhysicalProduct="
         + this.isPhysicalProduct
         + ", productCategory="
         + this.productCategory
         + ", productFamily="
         + this.productFamily
         + ", generation="
         + this.generation
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.productCode == null ? 0 : this.productCode.hashCode());
      result = result * 31 + (this.description == null ? 0 : this.description.hashCode());
      result = result * 31 + (this.isActive == null ? 0 : this.isActive.hashCode());
      result = result * 31 + (this.createdDate == null ? 0 : this.createdDate.hashCode());
      result = result * 31 + (this.createdById == null ? 0 : this.createdById.hashCode());
      result = result * 31 + (this.lastModifiedDate == null ? 0 : this.lastModifiedDate.hashCode());
      result = result * 31 + (this.lastModifiedById == null ? 0 : this.lastModifiedById.hashCode());
      result = result * 31 + (this.systemModstamp == null ? 0 : this.systemModstamp.hashCode());
      result = result * 31 + (this.family == null ? 0 : this.family.hashCode());
      result = result * 31 + (this.recordTypeId == null ? 0 : this.recordTypeId.hashCode());
      result = result * 31 + (this.externalDataSourceId == null ? 0 : this.externalDataSourceId.hashCode());
      result = result * 31 + (this.externalId == null ? 0 : this.externalId.hashCode());
      result = result * 31 + (this.displayUrl == null ? 0 : this.displayUrl.hashCode());
      result = result * 31 + (this.quantityUnitOfMeasure == null ? 0 : this.quantityUnitOfMeasure.hashCode());
      result = result * 31 + (this.isDeleted == null ? 0 : this.isDeleted.hashCode());
      result = result * 31 + (this.isArchived == null ? 0 : this.isArchived.hashCode());
      result = result * 31 + (this.lastViewedDate == null ? 0 : this.lastViewedDate.hashCode());
      result = result * 31 + (this.lastReferencedDate == null ? 0 : this.lastReferencedDate.hashCode());
      result = result * 31 + (this.stockKeepingUnit == null ? 0 : this.stockKeepingUnit.hashCode());
      result = result * 31 + (this.bikeType == null ? 0 : this.bikeType.hashCode());
      result = result * 31 + (this.extId == null ? 0 : this.extId.hashCode());
      result = result * 31 + (this.isValuableProduct == null ? 0 : this.isValuableProduct.hashCode());
      result = result * 31 + (this.modelYear == null ? 0 : this.modelYear.hashCode());
      result = result * 31 + (this.parentHierarchy == null ? 0 : this.parentHierarchy.hashCode());
      result = result * 31 + (this.partNumber == null ? 0 : this.partNumber.hashCode());
      result = result * 31 + (this.productDescriptionDe == null ? 0 : this.productDescriptionDe.hashCode());
      result = result * 31 + (this.productDescriptionEn == null ? 0 : this.productDescriptionEn.hashCode());
      result = result * 31 + (this.productDescriptionJa == null ? 0 : this.productDescriptionJa.hashCode());
      result = result * 31 + (this.productDescriptionKo == null ? 0 : this.productDescriptionKo.hashCode());
      result = result * 31 + (this.productDescriptionTranslated == null ? 0 : this.productDescriptionTranslated.hashCode());
      result = result * 31 + (this.productNameDe == null ? 0 : this.productNameDe.hashCode());
      result = result * 31 + (this.productNameEn == null ? 0 : this.productNameEn.hashCode());
      result = result * 31 + (this.productNameJa == null ? 0 : this.productNameJa.hashCode());
      result = result * 31 + (this.productNameKo == null ? 0 : this.productNameKo.hashCode());
      result = result * 31 + (this.productNameTranslated == null ? 0 : this.productNameTranslated.hashCode());
      result = result * 31 + (this.productType == null ? 0 : this.productType.hashCode());
      result = result * 31 + (this.recordTypeName == null ? 0 : this.recordTypeName.hashCode());
      result = result * 31 + (this.replacementProduct == null ? 0 : this.replacementProduct.hashCode());
      result = result * 31 + (this.replacementType == null ? 0 : this.replacementType.hashCode());
      result = result * 31 + (this.serialNumberComputationMethod == null ? 0 : this.serialNumberComputationMethod.hashCode());
      result = result * 31 + (this.status == null ? 0 : this.status.hashCode());
      result = result * 31 + (this.transportationRequirements == null ? 0 : this.transportationRequirements.hashCode());
      result = result * 31 + (this.isDigitalProduct == null ? 0 : this.isDigitalProduct.hashCode());
      result = result * 31 + (this.isPhysicalProduct == null ? 0 : this.isPhysicalProduct.hashCode());
      result = result * 31 + (this.productCategory == null ? 0 : this.productCategory.hashCode());
      result = result * 31 + (this.productFamily == null ? 0 : this.productFamily.hashCode());
      return result * 31 + (this.generation == null ? 0 : this.generation.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Product2 var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, var2.productCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.description, var2.description)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isActive, var2.isActive)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdDate, var2.createdDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdById, var2.createdById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedDate, var2.lastModifiedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedById, var2.lastModifiedById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemModstamp, var2.systemModstamp)) {
         return false;
      } else if (this.family != var2.family) {
         return false;
      } else if (!Intrinsics.areEqual(this.recordTypeId, var2.recordTypeId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.externalDataSourceId, var2.externalDataSourceId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.externalId, var2.externalId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.displayUrl, var2.displayUrl)) {
         return false;
      } else if (this.quantityUnitOfMeasure != var2.quantityUnitOfMeasure) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDeleted, var2.isDeleted)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isArchived, var2.isArchived)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastViewedDate, var2.lastViewedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastReferencedDate, var2.lastReferencedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.stockKeepingUnit, var2.stockKeepingUnit)) {
         return false;
      } else if (this.bikeType != var2.bikeType) {
         return false;
      } else if (!Intrinsics.areEqual(this.extId, var2.extId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isValuableProduct, var2.isValuableProduct)) {
         return false;
      } else if (!Intrinsics.areEqual(this.modelYear, var2.modelYear)) {
         return false;
      } else if (!Intrinsics.areEqual(this.parentHierarchy, var2.parentHierarchy)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partNumber, var2.partNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productDescriptionDe, var2.productDescriptionDe)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productDescriptionEn, var2.productDescriptionEn)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productDescriptionJa, var2.productDescriptionJa)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productDescriptionKo, var2.productDescriptionKo)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productDescriptionTranslated, var2.productDescriptionTranslated)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productNameDe, var2.productNameDe)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productNameEn, var2.productNameEn)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productNameJa, var2.productNameJa)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productNameKo, var2.productNameKo)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productNameTranslated, var2.productNameTranslated)) {
         return false;
      } else if (this.productType != var2.productType) {
         return false;
      } else if (!Intrinsics.areEqual(this.recordTypeName, var2.recordTypeName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.replacementProduct, var2.replacementProduct)) {
         return false;
      } else if (this.replacementType != var2.replacementType) {
         return false;
      } else if (this.serialNumberComputationMethod != var2.serialNumberComputationMethod) {
         return false;
      } else if (this.status != var2.status) {
         return false;
      } else if (this.transportationRequirements != var2.transportationRequirements) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDigitalProduct, var2.isDigitalProduct)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isPhysicalProduct, var2.isPhysicalProduct)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCategory, var2.productCategory)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.productFamily, var2.productFamily) ? false : Intrinsics.areEqual(this.generation, var2.generation);
      }
   }

   public Product2() {
      this(
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         null,
         -1,
         131071,
         null
      );
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$BikeType;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "bESv2",
            "bESv3",
            "emtb",
            "eFitness",
            "eCity",
            "eCargo",
            "eSpeed",
            "bdp-service-case-SP-client"
      }
   )
   public enum BikeType {
      @Json(name = "BESv2")
      bESv2("BESv2"),
      @Json(name = "BESv3")
      bESv3("BESv3"),
      @Json(name = "Emtb")
      emtb("Emtb"),
      @Json(name = "EFitness")
      eFitness("EFitness"),
      @Json(name = "ECity")
      eCity("ECity"),
      @Json(name = "ECargo")
      eCargo("ECargo"),
      @Json(name = "ESpeed")
      eSpeed("ESpeed");

      @NotNull
      private final String value;
      private static final Product2.BikeType[] $VALUES = $values();

      BikeType(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Product2.BikeType[] $values() {
         return new Product2.BikeType[]{bESv2, bESv3, emtb, eFitness, eCity, eCargo, eSpeed};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Family;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "none",
            "bdp-service-case-SP-client"
      }
   )
   public enum Family {
      @Json(name = "None")
      none("None");

      @NotNull
      private final String value;
      private static final Product2.Family[] $VALUES = $values();

      Family(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Product2.Family[] $values() {
         return new Product2.Family[]{none};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ProductType;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "serviceComponent",
            "sparePart",
            "family",
            "category",
            "bike",
            "laborCost",
            "bdp-service-case-SP-client"
      }
   )
   public enum ProductType {
      @Json(name = "ServiceComponent")
      serviceComponent("ServiceComponent"),
      @Json(name = "SparePart")
      sparePart("SparePart"),
      @Json(name = "Family")
      family("Family"),
      @Json(name = "Category")
      category("Category"),
      @Json(name = "Bike")
      bike("Bike"),
      @Json(name = "LaborCost")
      laborCost("LaborCost");

      @NotNull
      private final String value;
      private static final Product2.ProductType[] $VALUES = $values();

      ProductType(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Product2.ProductType[] $values() {
         return new Product2.ProductType[]{serviceComponent, sparePart, family, category, bike, laborCost};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$QuantityUnitOfMeasure;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "each",
            "bdp-service-case-SP-client"
      }
   )
   public enum QuantityUnitOfMeasure {
      @Json(name = "Each")
      each("Each");

      @NotNull
      private final String value;
      private static final Product2.QuantityUnitOfMeasure[] $VALUES = $values();

      QuantityUnitOfMeasure(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Product2.QuantityUnitOfMeasure[] $values() {
         return new Product2.QuantityUnitOfMeasure[]{each};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$ReplacementType;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "replacementProposal",
            "successor",
            "additionalSpareparts",
            "bdp-service-case-SP-client"
      }
   )
   public enum ReplacementType {
      @Json(name = "ReplacementProposal")
      replacementProposal("ReplacementProposal"),
      @Json(name = "Successor")
      successor("Successor"),
      @Json(name = "AdditionalSpareparts")
      additionalSpareparts("AdditionalSpareparts");

      @NotNull
      private final String value;
      private static final Product2.ReplacementType[] $VALUES = $values();

      ReplacementType(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Product2.ReplacementType[] $values() {
         return new Product2.ReplacementType[]{replacementProposal, successor, additionalSpareparts};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$SerialNumberComputationMethod;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "noComputationRequired",
            "bES2Minus11Digits",
            "bES3Minus25Digits",
            "cobiV1Minus14Digits",
            "bdp-service-case-SP-client"
      }
   )
   public enum SerialNumberComputationMethod {
      @Json(name = "NoComputationRequired")
      noComputationRequired("NoComputationRequired"),
      @Json(name = "BES2-11Digits")
      bES2Minus11Digits("BES2-11Digits"),
      @Json(name = "BES3-25Digits")
      bES3Minus25Digits("BES3-25Digits"),
      @Json(name = "CobiV1-14Digits")
      cobiV1Minus14Digits("CobiV1-14Digits");

      @NotNull
      private final String value;
      private static final Product2.SerialNumberComputationMethod[] $VALUES = $values();

      SerialNumberComputationMethod(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Product2.SerialNumberComputationMethod[] $values() {
         return new Product2.SerialNumberComputationMethod[]{noComputationRequired, bES2Minus11Digits, bES3Minus25Digits, cobiV1Minus14Digits};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$Status;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "active",
            "discontinuedProduct",
            "outOfStock",
            "bdp-service-case-SP-client"
      }
   )
   public enum Status {
      @Json(name = "Active")
      active("Active"),
      @Json(name = "DiscontinuedProduct")
      discontinuedProduct("DiscontinuedProduct"),
      @Json(name = "OutOfStock")
      outOfStock("OutOfStock");

      @NotNull
      private final String value;
      private static final Product2.Status[] $VALUES = $values();

      Status(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Product2.Status[] $values() {
         return new Product2.Status[]{active, discontinuedProduct, outOfStock};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Product2$TransportationRequirements;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "sV230",
            "sV188",
            "sV376",
            "noRequirements",
            "notApplicable",
            "bdp-service-case-SP-client"
      }
   )
   public enum TransportationRequirements {
      @Json(name = "SV230")
      sV230("SV230"),
      @Json(name = "SV188")
      sV188("SV188"),
      @Json(name = "SV376")
      sV376("SV376"),
      @Json(name = "NoRequirements")
      noRequirements("NoRequirements"),
      @Json(name = "NotApplicable")
      notApplicable("NotApplicable");

      @NotNull
      private final String value;
      private static final Product2.TransportationRequirements[] $VALUES = $values();

      TransportationRequirements(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Product2.TransportationRequirements[] $values() {
         return new Product2.TransportationRequirements[]{sV230, sV188, sV376, noRequirements, notApplicable};
      }
   }
}
