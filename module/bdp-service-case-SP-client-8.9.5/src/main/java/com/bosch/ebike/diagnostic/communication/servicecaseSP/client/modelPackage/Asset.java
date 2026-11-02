package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage;

import com.squareup.moshi.Json;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000w\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b\u00ad\u0001\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001:\u0012\u0080\u0002\u0081\u0002\u0082\u0002\u0083\u0002\u0084\u0002\u0085\u0002\u0086\u0002\u0087\u0002\u0088\u0002B\u0089\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010!\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010#\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010&\u0012\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00100\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00101\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00102\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00103\u001a\u0004\u0018\u000104\u0012\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00108\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00109\u001a\u0004\u0018\u00010:\u0012\n\b\u0003\u0010;\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010=\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010>\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010?\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010@\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010A\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010B\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010C\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010D\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010E\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010F\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010G\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010I\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010J\u001a\u0004\u0018\u00010K\u0012\n\b\u0003\u0010L\u001a\u0004\u0018\u00010M\u0012\n\b\u0003\u0010N\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010O\u001a\u0004\u0018\u00010P\u0012\n\b\u0003\u0010Q\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010R\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010S\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010T\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0003\u0010U\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010V\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010W\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010Y\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010ZJ\f\u0010\u00ae\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00af\u0001\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010|J\f\u0010\u00b0\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b1\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b2\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b3\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00b5\u0001\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010|J\f\u0010\u00b6\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b7\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b8\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\f\u0010\u00b9\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ba\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\f\u0010\u00bb\u0001\u001a\u0004\u0018\u00010\u001bH\u00c6\u0003J\f\u0010\u00bc\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00bd\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00be\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\f\u0010\u00bf\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\f\u0010\u00c0\u0001\u001a\u0004\u0018\u00010!H\u00c6\u0003J\f\u0010\u00c1\u0001\u001a\u0004\u0018\u00010#H\u00c6\u0003J\f\u0010\u00c2\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0012\u0010\u00c3\u0001\u001a\u0004\u0018\u00010&H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0098\u0001J\f\u0010\u00c4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c5\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c6\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c7\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c8\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c9\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00ca\u0001\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010|J\f\u0010\u00cb\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00cc\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00cd\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ce\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00cf\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d0\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d1\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d2\u0001\u001a\u0004\u0018\u000104H\u00c6\u0003J\f\u0010\u00d3\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d5\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d6\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d7\u0001\u001a\u0004\u0018\u00010:H\u00c6\u0003J\f\u0010\u00d8\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d9\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00da\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00db\u0001\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010|J\u0011\u0010\u00dc\u0001\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010|J\f\u0010\u00dd\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00de\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00df\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e0\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e1\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e2\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e3\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e5\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e6\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e7\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e8\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\f\u0010\u00e9\u0001\u001a\u0004\u0018\u00010KH\u00c6\u0003J\f\u0010\u00ea\u0001\u001a\u0004\u0018\u00010MH\u00c6\u0003J\f\u0010\u00eb\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ec\u0001\u001a\u0004\u0018\u00010PH\u00c6\u0003J\f\u0010\u00ed\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ee\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00ef\u0001\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010|J\f\u0010\u00f0\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00f1\u0001\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010|J\f\u0010\u00f2\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\f\u0010\u00f3\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\f\u0010\u00f4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f5\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f6\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f7\u0001\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\f\u0010\u00f8\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0094\u0007\u0010\u00f9\u0001\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010 \u001a\u0004\u0018\u00010!2\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010#2\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010%\u001a\u0004\u0018\u00010&2\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00101\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00103\u001a\u0004\u0018\u0001042\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00108\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00109\u001a\u0004\u0018\u00010:2\n\b\u0003\u0010;\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010=\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010>\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010?\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010@\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010A\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010B\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010C\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010D\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010E\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010F\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010G\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010I\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010J\u001a\u0004\u0018\u00010K2\n\b\u0003\u0010L\u001a\u0004\u0018\u00010M2\n\b\u0003\u0010N\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010O\u001a\u0004\u0018\u00010P2\n\b\u0003\u0010Q\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010R\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010S\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010T\u001a\u0004\u0018\u00010\u000e2\n\b\u0003\u0010U\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010V\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010W\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010Y\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0003\u0010\u00fa\u0001J\u0015\u0010\u00fb\u0001\u001a\u00020\u000e2\t\u0010\u00fc\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u000b\u0010\u00fd\u0001\u001a\u00030\u00fe\u0001H\u00d6\u0001J\n\u0010\u00ff\u0001\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u0010\\R\u0013\u00102\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010\\R\u0013\u0010-\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u0010\\R\u0013\u0010*\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b_\u0010\\R\u0013\u0010+\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b`\u0010\\R\u0013\u00103\u001a\u0004\u0018\u000104\u00a2\u0006\b\n\u0000\u001a\u0004\ba\u0010bR\u0013\u00105\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bc\u0010\\R\u0013\u0010N\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010\\R\u0013\u0010/\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\be\u0010\\R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bf\u0010\\R\u0013\u00106\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bg\u0010\\R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bh\u0010\\R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bi\u0010\\R\u0013\u00107\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bj\u0010\\R\u0013\u00108\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bk\u0010\\R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bl\u0010\\R\u0013\u0010\"\u001a\u0004\u0018\u00010#\u00a2\u0006\b\n\u0000\u001a\u0004\bm\u0010nR\u0013\u00109\u001a\u0004\u0018\u00010:\u00a2\u0006\b\n\u0000\u001a\u0004\bo\u0010pR\u0013\u0010;\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bq\u0010\\R\u0013\u0010O\u001a\u0004\u0018\u00010P\u00a2\u0006\b\n\u0000\u001a\u0004\br\u0010sR\u0013\u0010Q\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bt\u0010\\R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bu\u0010\\R\u0013\u0010Y\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bv\u0010\\R\u0013\u0010R\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bw\u0010\\R\u0013\u0010<\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bx\u0010\\R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\by\u0010\\R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\b\n\u0000\u001a\u0004\bz\u0010{R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010}\u001a\u0004\b\r\u0010|R\u0015\u0010S\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010}\u001a\u0004\bS\u0010|R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010}\u001a\u0004\b\u0014\u0010|R\u0015\u0010=\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010}\u001a\u0004\b=\u0010|R\u0015\u0010,\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010}\u001a\u0004\b,\u0010|R\u0015\u0010>\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010}\u001a\u0004\b>\u0010|R\u0015\u0010T\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010}\u001a\u0004\bT\u0010|R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b~\u0010\\R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\\R\u0014\u00101\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0080\u0001\u0010\\R\u0014\u00100\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\\R\u0014\u0010)\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\\R\u0014\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0083\u0001\u0010{R\u0014\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010\\R\u0014\u0010?\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\\R\u0014\u0010U\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010{R\u0014\u0010V\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0087\u0001\u0010{R\u0014\u0010(\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010\\R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010\\R\u0014\u0010$\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010\\R\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010\\R\u0014\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010\\R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010\\R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0014\u0010@\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010\\R\u0014\u0010A\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010\\R\u0014\u0010B\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0092\u0001\u0010\\R\u0014\u0010W\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010\\R\u0014\u0010C\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010\\R\u0014\u0010X\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\\R\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010{R\u0018\u0010%\u001a\u0004\u0018\u00010&\u00a2\u0006\r\n\u0003\u0010\u0099\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009a\u0001\u0010\\R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010\\R\u0014\u0010D\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010\\R\u0014\u0010E\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010\\R\u0015\u0010 \u001a\u0004\u0018\u00010!\u00a2\u0006\n\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00a0\u0001\u0010\u00a1\u0001R\u0014\u0010.\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a2\u0001\u0010\\R\u0014\u0010F\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a3\u0001\u0010\\R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a4\u0001\u0010\\R\u0014\u0010G\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a5\u0001\u0010\\R\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a6\u0001\u0010{R\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a7\u0001\u0010\\R\u0014\u0010H\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a8\u0001\u0010\\R\u0014\u0010I\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a9\u0001\u0010{R\u0015\u0010J\u001a\u0004\u0018\u00010K\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00aa\u0001\u0010\u00ab\u0001R\u0015\u0010L\u001a\u0004\u0018\u00010M\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00ac\u0001\u0010\u00ad\u0001\u00a8\u0006\u0089\u0002",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset;",
         "",
         "id",
         "",
         "contactId",
         "accountId",
         "parentId",
         "rootAssetId",
         "product2Id",
         "productCode",
         "productFamily",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ProductFamily;",
         "productDescription",
         "isCompetitorProduct",
         "",
         "createdDate",
         "createdById",
         "lastModifiedDate",
         "lastModifiedById",
         "systemModstamp",
         "isDeleted",
         "name",
         "serialNumber",
         "installDate",
         "Ljava/time/LocalDate;",
         "manufactureDate",
         "statusReason",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$StatusReason;",
         "uuid",
         "externalIdentifier",
         "purchaseDate",
         "usageEndDate",
         "status",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$Status;",
         "digitalAssetStatus",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$DigitalAssetStatus;",
         "price",
         "quantity",
         "",
         "description",
         "ownerId",
         "locationId",
         "assetProvidedById",
         "assetServicedById",
         "isInternal",
         "assetLevel",
         "stockKeepingUnit",
         "consequenceOfFailure",
         "lastViewedDate",
         "lastReferencedDate",
         "accountName",
         "bicycleBrand",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$BicycleBrand;",
         "bikeId",
         "countryOfPurchase",
         "customerWarrantyReason",
         "customerWarrantyResult",
         "ebikeClass",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$EbikeClass;",
         "email",
         "hardwareVersion",
         "isDiscarded",
         "isManufactureDateDetermined",
         "name2",
         "productFamilyId",
         "productFamilyName",
         "productPartNumber",
         "productWarrantyId",
         "serialNumberNormalized",
         "softwareVersion",
         "systemId",
         "uniqueComposedId",
         "warrantyCountry",
         "warrantyStartDate",
         "warrantyStatus",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyStatus;",
         "warrantyTerms",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyTerms;",
         "certificateNumber",
         "extendedStatus",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ExtendedStatus;",
         "externalCaseNumber",
         "failureDescriptionHotline",
         "isCrossChecked",
         "isSerialNumberValid",
         "oeExtendedWarrantyEndDate",
         "oeExtendedWarrantyStartDate",
         "productSerialNumberComputationMethod",
         "productionLine",
         "failureDescriptionAppraisal",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ProductFamily;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$StatusReason;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$Status;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$DigitalAssetStatus;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$BicycleBrand;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$EbikeClass;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyStatus;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyTerms;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ExtendedStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V",
         "getAccountId",
         "()Ljava/lang/String;",
         "getAccountName",
         "getAssetLevel",
         "getAssetProvidedById",
         "getAssetServicedById",
         "getBicycleBrand",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$BicycleBrand;",
         "getBikeId",
         "getCertificateNumber",
         "getConsequenceOfFailure",
         "getContactId",
         "getCountryOfPurchase",
         "getCreatedById",
         "getCreatedDate",
         "getCustomerWarrantyReason",
         "getCustomerWarrantyResult",
         "getDescription",
         "getDigitalAssetStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$DigitalAssetStatus;",
         "getEbikeClass",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$EbikeClass;",
         "getEmail",
         "getExtendedStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ExtendedStatus;",
         "getExternalCaseNumber",
         "getExternalIdentifier",
         "getFailureDescriptionAppraisal",
         "getFailureDescriptionHotline",
         "getHardwareVersion",
         "getId",
         "getInstallDate",
         "()Ljava/time/LocalDate;",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getLastModifiedById",
         "getLastModifiedDate",
         "getLastReferencedDate",
         "getLastViewedDate",
         "getLocationId",
         "getManufactureDate",
         "getName",
         "getName2",
         "getOeExtendedWarrantyEndDate",
         "getOeExtendedWarrantyStartDate",
         "getOwnerId",
         "getParentId",
         "getPrice",
         "getProduct2Id",
         "getProductCode",
         "getProductDescription",
         "getProductFamily",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ProductFamily;",
         "getProductFamilyId",
         "getProductFamilyName",
         "getProductPartNumber",
         "getProductSerialNumberComputationMethod",
         "getProductWarrantyId",
         "getProductionLine",
         "getPurchaseDate",
         "getQuantity",
         "()Ljava/lang/Double;",
         "Ljava/lang/Double;",
         "getRootAssetId",
         "getSerialNumber",
         "getSerialNumberNormalized",
         "getSoftwareVersion",
         "getStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$Status;",
         "getStatusReason",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$StatusReason;",
         "getStockKeepingUnit",
         "getSystemId",
         "getSystemModstamp",
         "getUniqueComposedId",
         "getUsageEndDate",
         "getUuid",
         "getWarrantyCountry",
         "getWarrantyStartDate",
         "getWarrantyStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyStatus;",
         "getWarrantyTerms",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyTerms;",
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
         "component50",
         "component51",
         "component52",
         "component53",
         "component54",
         "component55",
         "component56",
         "component57",
         "component58",
         "component59",
         "component6",
         "component60",
         "component61",
         "component62",
         "component63",
         "component64",
         "component65",
         "component66",
         "component67",
         "component68",
         "component69",
         "component7",
         "component70",
         "component71",
         "component72",
         "component73",
         "component74",
         "component75",
         "component8",
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ProductFamily;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$StatusReason;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/time/LocalDate;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$Status;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$DigitalAssetStatus;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$BicycleBrand;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$EbikeClass;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyStatus;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyTerms;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ExtendedStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalDate;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "BicycleBrand",
         "DigitalAssetStatus",
         "EbikeClass",
         "ExtendedStatus",
         "ProductFamily",
         "Status",
         "StatusReason",
         "WarrantyStatus",
         "WarrantyTerms",
         "bdp-service-case-SP-client"
   }
)
public final class Asset {
   @Nullable
   private final String id;
   @Nullable
   private final String contactId;
   @Nullable
   private final String accountId;
   @Nullable
   private final String parentId;
   @Nullable
   private final String rootAssetId;
   @Nullable
   private final String product2Id;
   @Nullable
   private final String productCode;
   @Nullable
   private final Asset.ProductFamily productFamily;
   @Nullable
   private final String productDescription;
   @Nullable
   private final Boolean isCompetitorProduct;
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
   private final Boolean isDeleted;
   @Nullable
   private final String name;
   @Nullable
   private final String serialNumber;
   @Nullable
   private final LocalDate installDate;
   @Nullable
   private final LocalDate manufactureDate;
   @Nullable
   private final Asset.StatusReason statusReason;
   @Nullable
   private final String uuid;
   @Nullable
   private final String externalIdentifier;
   @Nullable
   private final LocalDate purchaseDate;
   @Nullable
   private final LocalDate usageEndDate;
   @Nullable
   private final Asset.Status status;
   @Nullable
   private final Asset.DigitalAssetStatus digitalAssetStatus;
   @Nullable
   private final String price;
   @Nullable
   private final Double quantity;
   @Nullable
   private final String description;
   @Nullable
   private final String ownerId;
   @Nullable
   private final String locationId;
   @Nullable
   private final String assetProvidedById;
   @Nullable
   private final String assetServicedById;
   @Nullable
   private final Boolean isInternal;
   @Nullable
   private final String assetLevel;
   @Nullable
   private final String stockKeepingUnit;
   @Nullable
   private final String consequenceOfFailure;
   @Nullable
   private final String lastViewedDate;
   @Nullable
   private final String lastReferencedDate;
   @Nullable
   private final String accountName;
   @Nullable
   private final Asset.BicycleBrand bicycleBrand;
   @Nullable
   private final String bikeId;
   @Nullable
   private final String countryOfPurchase;
   @Nullable
   private final String customerWarrantyReason;
   @Nullable
   private final String customerWarrantyResult;
   @Nullable
   private final Asset.EbikeClass ebikeClass;
   @Nullable
   private final String email;
   @Nullable
   private final String hardwareVersion;
   @Nullable
   private final Boolean isDiscarded;
   @Nullable
   private final Boolean isManufactureDateDetermined;
   @Nullable
   private final String name2;
   @Nullable
   private final String productFamilyId;
   @Nullable
   private final String productFamilyName;
   @Nullable
   private final String productPartNumber;
   @Nullable
   private final String productWarrantyId;
   @Nullable
   private final String serialNumberNormalized;
   @Nullable
   private final String softwareVersion;
   @Nullable
   private final String systemId;
   @Nullable
   private final String uniqueComposedId;
   @Nullable
   private final String warrantyCountry;
   @Nullable
   private final LocalDate warrantyStartDate;
   @Nullable
   private final Asset.WarrantyStatus warrantyStatus;
   @Nullable
   private final Asset.WarrantyTerms warrantyTerms;
   @Nullable
   private final String certificateNumber;
   @Nullable
   private final Asset.ExtendedStatus extendedStatus;
   @Nullable
   private final String externalCaseNumber;
   @Nullable
   private final String failureDescriptionHotline;
   @Nullable
   private final Boolean isCrossChecked;
   @Nullable
   private final Boolean isSerialNumberValid;
   @Nullable
   private final LocalDate oeExtendedWarrantyEndDate;
   @Nullable
   private final LocalDate oeExtendedWarrantyStartDate;
   @Nullable
   private final String productSerialNumberComputationMethod;
   @Nullable
   private final String productionLine;
   @Nullable
   private final String failureDescriptionAppraisal;

   public Asset(
      @Json(name = "id") @Nullable String id,
      @Json(name = "contactId") @Nullable String contactId,
      @Json(name = "accountId") @Nullable String accountId,
      @Json(name = "parentId") @Nullable String parentId,
      @Json(name = "rootAssetId") @Nullable String rootAssetId,
      @Json(name = "product2Id") @Nullable String product2Id,
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "productFamily") @Nullable Asset.ProductFamily productFamily,
      @Json(name = "productDescription") @Nullable String productDescription,
      @Json(name = "isCompetitorProduct") @Nullable Boolean isCompetitorProduct,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "name") @Nullable String name,
      @Json(name = "serialNumber") @Nullable String serialNumber,
      @Json(name = "installDate") @Nullable LocalDate installDate,
      @Json(name = "manufactureDate") @Nullable LocalDate manufactureDate,
      @Json(name = "statusReason") @Nullable Asset.StatusReason statusReason,
      @Json(name = "uuid") @Nullable String uuid,
      @Json(name = "externalIdentifier") @Nullable String externalIdentifier,
      @Json(name = "purchaseDate") @Nullable LocalDate purchaseDate,
      @Json(name = "usageEndDate") @Nullable LocalDate usageEndDate,
      @Json(name = "status") @Nullable Asset.Status status,
      @Json(name = "digitalAssetStatus") @Nullable Asset.DigitalAssetStatus digitalAssetStatus,
      @Json(name = "price") @Nullable String price,
      @Json(name = "quantity") @Nullable Double quantity,
      @Json(name = "description") @Nullable String description,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "locationId") @Nullable String locationId,
      @Json(name = "assetProvidedById") @Nullable String assetProvidedById,
      @Json(name = "assetServicedById") @Nullable String assetServicedById,
      @Json(name = "isInternal") @Nullable Boolean isInternal,
      @Json(name = "assetLevel") @Nullable String assetLevel,
      @Json(name = "stockKeepingUnit") @Nullable String stockKeepingUnit,
      @Json(name = "consequenceOfFailure") @Nullable String consequenceOfFailure,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "accountName") @Nullable String accountName,
      @Json(name = "bicycleBrand") @Nullable Asset.BicycleBrand bicycleBrand,
      @Json(name = "bikeId") @Nullable String bikeId,
      @Json(name = "countryOfPurchase") @Nullable String countryOfPurchase,
      @Json(name = "customerWarrantyReason") @Nullable String customerWarrantyReason,
      @Json(name = "customerWarrantyResult") @Nullable String customerWarrantyResult,
      @Json(name = "ebikeClass") @Nullable Asset.EbikeClass ebikeClass,
      @Json(name = "email") @Nullable String email,
      @Json(name = "hardwareVersion") @Nullable String hardwareVersion,
      @Json(name = "isDiscarded") @Nullable Boolean isDiscarded,
      @Json(name = "isManufactureDateDetermined") @Nullable Boolean isManufactureDateDetermined,
      @Json(name = "name2") @Nullable String name2,
      @Json(name = "productFamilyId") @Nullable String productFamilyId,
      @Json(name = "productFamilyName") @Nullable String productFamilyName,
      @Json(name = "productPartNumber") @Nullable String productPartNumber,
      @Json(name = "productWarrantyId") @Nullable String productWarrantyId,
      @Json(name = "serialNumberNormalized") @Nullable String serialNumberNormalized,
      @Json(name = "softwareVersion") @Nullable String softwareVersion,
      @Json(name = "systemId") @Nullable String systemId,
      @Json(name = "uniqueComposedId") @Nullable String uniqueComposedId,
      @Json(name = "warrantyCountry") @Nullable String warrantyCountry,
      @Json(name = "warrantyStartDate") @Nullable LocalDate warrantyStartDate,
      @Json(name = "warrantyStatus") @Nullable Asset.WarrantyStatus warrantyStatus,
      @Json(name = "warrantyTerms") @Nullable Asset.WarrantyTerms warrantyTerms,
      @Json(name = "certificateNumber") @Nullable String certificateNumber,
      @Json(name = "extendedStatus") @Nullable Asset.ExtendedStatus extendedStatus,
      @Json(name = "externalCaseNumber") @Nullable String externalCaseNumber,
      @Json(name = "failureDescriptionHotline") @Nullable String failureDescriptionHotline,
      @Json(name = "isCrossChecked") @Nullable Boolean isCrossChecked,
      @Json(name = "isSerialNumberValid") @Nullable Boolean isSerialNumberValid,
      @Json(name = "oeExtendedWarrantyEndDate") @Nullable LocalDate oeExtendedWarrantyEndDate,
      @Json(name = "oeExtendedWarrantyStartDate") @Nullable LocalDate oeExtendedWarrantyStartDate,
      @Json(name = "productSerialNumberComputationMethod") @Nullable String productSerialNumberComputationMethod,
      @Json(name = "productionLine") @Nullable String productionLine,
      @Json(name = "failureDescriptionAppraisal") @Nullable String failureDescriptionAppraisal
   ) {
      this.id = id;
      this.contactId = contactId;
      this.accountId = accountId;
      this.parentId = parentId;
      this.rootAssetId = rootAssetId;
      this.product2Id = product2Id;
      this.productCode = productCode;
      this.productFamily = productFamily;
      this.productDescription = productDescription;
      this.isCompetitorProduct = isCompetitorProduct;
      this.createdDate = createdDate;
      this.createdById = createdById;
      this.lastModifiedDate = lastModifiedDate;
      this.lastModifiedById = lastModifiedById;
      this.systemModstamp = systemModstamp;
      this.isDeleted = isDeleted;
      this.name = name;
      this.serialNumber = serialNumber;
      this.installDate = installDate;
      this.manufactureDate = manufactureDate;
      this.statusReason = statusReason;
      this.uuid = uuid;
      this.externalIdentifier = externalIdentifier;
      this.purchaseDate = purchaseDate;
      this.usageEndDate = usageEndDate;
      this.status = status;
      this.digitalAssetStatus = digitalAssetStatus;
      this.price = price;
      this.quantity = quantity;
      this.description = description;
      this.ownerId = ownerId;
      this.locationId = locationId;
      this.assetProvidedById = assetProvidedById;
      this.assetServicedById = assetServicedById;
      this.isInternal = isInternal;
      this.assetLevel = assetLevel;
      this.stockKeepingUnit = stockKeepingUnit;
      this.consequenceOfFailure = consequenceOfFailure;
      this.lastViewedDate = lastViewedDate;
      this.lastReferencedDate = lastReferencedDate;
      this.accountName = accountName;
      this.bicycleBrand = bicycleBrand;
      this.bikeId = bikeId;
      this.countryOfPurchase = countryOfPurchase;
      this.customerWarrantyReason = customerWarrantyReason;
      this.customerWarrantyResult = customerWarrantyResult;
      this.ebikeClass = ebikeClass;
      this.email = email;
      this.hardwareVersion = hardwareVersion;
      this.isDiscarded = isDiscarded;
      this.isManufactureDateDetermined = isManufactureDateDetermined;
      this.name2 = name2;
      this.productFamilyId = productFamilyId;
      this.productFamilyName = productFamilyName;
      this.productPartNumber = productPartNumber;
      this.productWarrantyId = productWarrantyId;
      this.serialNumberNormalized = serialNumberNormalized;
      this.softwareVersion = softwareVersion;
      this.systemId = systemId;
      this.uniqueComposedId = uniqueComposedId;
      this.warrantyCountry = warrantyCountry;
      this.warrantyStartDate = warrantyStartDate;
      this.warrantyStatus = warrantyStatus;
      this.warrantyTerms = warrantyTerms;
      this.certificateNumber = certificateNumber;
      this.extendedStatus = extendedStatus;
      this.externalCaseNumber = externalCaseNumber;
      this.failureDescriptionHotline = failureDescriptionHotline;
      this.isCrossChecked = isCrossChecked;
      this.isSerialNumberValid = isSerialNumberValid;
      this.oeExtendedWarrantyEndDate = oeExtendedWarrantyEndDate;
      this.oeExtendedWarrantyStartDate = oeExtendedWarrantyStartDate;
      this.productSerialNumberComputationMethod = productSerialNumberComputationMethod;
      this.productionLine = productionLine;
      this.failureDescriptionAppraisal = failureDescriptionAppraisal;
   }

   public Asset(
      String id,
      String contactId,
      String accountId,
      String parentId,
      String rootAssetId,
      String product2Id,
      String productCode,
      Asset.ProductFamily productFamily,
      String productDescription,
      Boolean isCompetitorProduct,
      String createdDate,
      String createdById,
      String lastModifiedDate,
      String lastModifiedById,
      String systemModstamp,
      Boolean isDeleted,
      String name,
      String serialNumber,
      LocalDate installDate,
      LocalDate manufactureDate,
      Asset.StatusReason statusReason,
      String uuid,
      String externalIdentifier,
      LocalDate purchaseDate,
      LocalDate usageEndDate,
      Asset.Status status,
      Asset.DigitalAssetStatus digitalAssetStatus,
      String price,
      Double quantity,
      String description,
      String ownerId,
      String locationId,
      String assetProvidedById,
      String assetServicedById,
      Boolean isInternal,
      String assetLevel,
      String stockKeepingUnit,
      String consequenceOfFailure,
      String lastViewedDate,
      String lastReferencedDate,
      String accountName,
      Asset.BicycleBrand bicycleBrand,
      String bikeId,
      String countryOfPurchase,
      String customerWarrantyReason,
      String customerWarrantyResult,
      Asset.EbikeClass ebikeClass,
      String email,
      String hardwareVersion,
      Boolean isDiscarded,
      Boolean isManufactureDateDetermined,
      String name2,
      String productFamilyId,
      String productFamilyName,
      String productPartNumber,
      String productWarrantyId,
      String serialNumberNormalized,
      String softwareVersion,
      String systemId,
      String uniqueComposedId,
      String warrantyCountry,
      LocalDate warrantyStartDate,
      Asset.WarrantyStatus warrantyStatus,
      Asset.WarrantyTerms warrantyTerms,
      String certificateNumber,
      Asset.ExtendedStatus extendedStatus,
      String externalCaseNumber,
      String failureDescriptionHotline,
      Boolean isCrossChecked,
      Boolean isSerialNumberValid,
      LocalDate oeExtendedWarrantyEndDate,
      LocalDate oeExtendedWarrantyStartDate,
      String productSerialNumberComputationMethod,
      String productionLine,
      String failureDescriptionAppraisal,
      int mask1,
      int mask2,
      int mask3,
      DefaultConstructorMarker marker
   ) {
      this(
         (String)((mask1 & 1) != 0 ? null : id),
         (String)((mask1 & 2) != 0 ? null : contactId),
         (String)((mask1 & 4) != 0 ? null : accountId),
         (String)((mask1 & 8) != 0 ? null : parentId),
         (String)((mask1 & 16) != 0 ? null : rootAssetId),
         (String)((mask1 & 32) != 0 ? null : product2Id),
         (String)((mask1 & 64) != 0 ? null : productCode),
         (Asset.ProductFamily)((mask1 & 128) != 0 ? null : productFamily),
         (String)((mask1 & 256) != 0 ? null : productDescription),
         (Boolean)((mask1 & 512) != 0 ? null : isCompetitorProduct),
         (String)((mask1 & 1024) != 0 ? null : createdDate),
         (String)((mask1 & 2048) != 0 ? null : createdById),
         (String)((mask1 & 4096) != 0 ? null : lastModifiedDate),
         (String)((mask1 & 8192) != 0 ? null : lastModifiedById),
         (String)((mask1 & 16384) != 0 ? null : systemModstamp),
         (Boolean)((mask1 & 32768) != 0 ? null : isDeleted),
         (String)((mask1 & 65536) != 0 ? null : name),
         (String)((mask1 & 131072) != 0 ? null : serialNumber),
         (LocalDate)((mask1 & 262144) != 0 ? null : installDate),
         (LocalDate)((mask1 & 524288) != 0 ? null : manufactureDate),
         (Asset.StatusReason)((mask1 & 1048576) != 0 ? null : statusReason),
         (String)((mask1 & 2097152) != 0 ? null : uuid),
         (String)((mask1 & 4194304) != 0 ? null : externalIdentifier),
         (LocalDate)((mask1 & 8388608) != 0 ? null : purchaseDate),
         (LocalDate)((mask1 & 16777216) != 0 ? null : usageEndDate),
         (Asset.Status)((mask1 & 33554432) != 0 ? null : status),
         (Asset.DigitalAssetStatus)((mask1 & 67108864) != 0 ? null : digitalAssetStatus),
         (String)((mask1 & 134217728) != 0 ? null : price),
         (Double)((mask1 & 268435456) != 0 ? null : quantity),
         (String)((mask1 & 536870912) != 0 ? null : description),
         (String)((mask1 & 1073741824) != 0 ? null : ownerId),
         (String)((mask1 & -2147483648) != 0 ? null : locationId),
         (String)((mask2 & 1) != 0 ? null : assetProvidedById),
         (String)((mask2 & 2) != 0 ? null : assetServicedById),
         (Boolean)((mask2 & 4) != 0 ? null : isInternal),
         (String)((mask2 & 8) != 0 ? null : assetLevel),
         (String)((mask2 & 16) != 0 ? null : stockKeepingUnit),
         (String)((mask2 & 32) != 0 ? null : consequenceOfFailure),
         (String)((mask2 & 64) != 0 ? null : lastViewedDate),
         (String)((mask2 & 128) != 0 ? null : lastReferencedDate),
         (String)((mask2 & 256) != 0 ? null : accountName),
         (Asset.BicycleBrand)((mask2 & 512) != 0 ? null : bicycleBrand),
         (String)((mask2 & 1024) != 0 ? null : bikeId),
         (String)((mask2 & 2048) != 0 ? null : countryOfPurchase),
         (String)((mask2 & 4096) != 0 ? null : customerWarrantyReason),
         (String)((mask2 & 8192) != 0 ? null : customerWarrantyResult),
         (Asset.EbikeClass)((mask2 & 16384) != 0 ? null : ebikeClass),
         (String)((mask2 & 32768) != 0 ? null : email),
         (String)((mask2 & 65536) != 0 ? null : hardwareVersion),
         (Boolean)((mask2 & 131072) != 0 ? null : isDiscarded),
         (Boolean)((mask2 & 262144) != 0 ? null : isManufactureDateDetermined),
         (String)((mask2 & 524288) != 0 ? null : name2),
         (String)((mask2 & 1048576) != 0 ? null : productFamilyId),
         (String)((mask2 & 2097152) != 0 ? null : productFamilyName),
         (String)((mask2 & 4194304) != 0 ? null : productPartNumber),
         (String)((mask2 & 8388608) != 0 ? null : productWarrantyId),
         (String)((mask2 & 16777216) != 0 ? null : serialNumberNormalized),
         (String)((mask2 & 33554432) != 0 ? null : softwareVersion),
         (String)((mask2 & 67108864) != 0 ? null : systemId),
         (String)((mask2 & 134217728) != 0 ? null : uniqueComposedId),
         (String)((mask2 & 268435456) != 0 ? null : warrantyCountry),
         (LocalDate)((mask2 & 536870912) != 0 ? null : warrantyStartDate),
         (Asset.WarrantyStatus)((mask2 & 1073741824) != 0 ? null : warrantyStatus),
         (Asset.WarrantyTerms)((mask2 & -2147483648) != 0 ? null : warrantyTerms),
         (String)((mask3 & 1) != 0 ? null : certificateNumber),
         (Asset.ExtendedStatus)((mask3 & 2) != 0 ? null : extendedStatus),
         (String)((mask3 & 4) != 0 ? null : externalCaseNumber),
         (String)((mask3 & 8) != 0 ? null : failureDescriptionHotline),
         (Boolean)((mask3 & 16) != 0 ? null : isCrossChecked),
         (Boolean)((mask3 & 32) != 0 ? null : isSerialNumberValid),
         (LocalDate)((mask3 & 64) != 0 ? null : oeExtendedWarrantyEndDate),
         (LocalDate)((mask3 & 128) != 0 ? null : oeExtendedWarrantyStartDate),
         (String)((mask3 & 256) != 0 ? null : productSerialNumberComputationMethod),
         (String)((mask3 & 512) != 0 ? null : productionLine),
         (String)((mask3 & 1024) != 0 ? null : failureDescriptionAppraisal)
      );
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final String getContactId() {
      return this.contactId;
   }

   @Nullable
   public final String getAccountId() {
      return this.accountId;
   }

   @Nullable
   public final String getParentId() {
      return this.parentId;
   }

   @Nullable
   public final String getRootAssetId() {
      return this.rootAssetId;
   }

   @Nullable
   public final String getProduct2Id() {
      return this.product2Id;
   }

   @Nullable
   public final String getProductCode() {
      return this.productCode;
   }

   @Nullable
   public final Asset.ProductFamily getProductFamily() {
      return this.productFamily;
   }

   @Nullable
   public final String getProductDescription() {
      return this.productDescription;
   }

   @Nullable
   public final Boolean isCompetitorProduct() {
      return this.isCompetitorProduct;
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
   public final Boolean isDeleted() {
      return this.isDeleted;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getSerialNumber() {
      return this.serialNumber;
   }

   @Nullable
   public final LocalDate getInstallDate() {
      return this.installDate;
   }

   @Nullable
   public final LocalDate getManufactureDate() {
      return this.manufactureDate;
   }

   @Nullable
   public final Asset.StatusReason getStatusReason() {
      return this.statusReason;
   }

   @Nullable
   public final String getUuid() {
      return this.uuid;
   }

   @Nullable
   public final String getExternalIdentifier() {
      return this.externalIdentifier;
   }

   @Nullable
   public final LocalDate getPurchaseDate() {
      return this.purchaseDate;
   }

   @Nullable
   public final LocalDate getUsageEndDate() {
      return this.usageEndDate;
   }

   @Nullable
   public final Asset.Status getStatus() {
      return this.status;
   }

   @Nullable
   public final Asset.DigitalAssetStatus getDigitalAssetStatus() {
      return this.digitalAssetStatus;
   }

   @Nullable
   public final String getPrice() {
      return this.price;
   }

   @Nullable
   public final Double getQuantity() {
      return this.quantity;
   }

   @Nullable
   public final String getDescription() {
      return this.description;
   }

   @Nullable
   public final String getOwnerId() {
      return this.ownerId;
   }

   @Nullable
   public final String getLocationId() {
      return this.locationId;
   }

   @Nullable
   public final String getAssetProvidedById() {
      return this.assetProvidedById;
   }

   @Nullable
   public final String getAssetServicedById() {
      return this.assetServicedById;
   }

   @Nullable
   public final Boolean isInternal() {
      return this.isInternal;
   }

   @Nullable
   public final String getAssetLevel() {
      return this.assetLevel;
   }

   @Nullable
   public final String getStockKeepingUnit() {
      return this.stockKeepingUnit;
   }

   @Nullable
   public final String getConsequenceOfFailure() {
      return this.consequenceOfFailure;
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
   public final String getAccountName() {
      return this.accountName;
   }

   @Nullable
   public final Asset.BicycleBrand getBicycleBrand() {
      return this.bicycleBrand;
   }

   @Nullable
   public final String getBikeId() {
      return this.bikeId;
   }

   @Nullable
   public final String getCountryOfPurchase() {
      return this.countryOfPurchase;
   }

   @Nullable
   public final String getCustomerWarrantyReason() {
      return this.customerWarrantyReason;
   }

   @Nullable
   public final String getCustomerWarrantyResult() {
      return this.customerWarrantyResult;
   }

   @Nullable
   public final Asset.EbikeClass getEbikeClass() {
      return this.ebikeClass;
   }

   @Nullable
   public final String getEmail() {
      return this.email;
   }

   @Nullable
   public final String getHardwareVersion() {
      return this.hardwareVersion;
   }

   @Nullable
   public final Boolean isDiscarded() {
      return this.isDiscarded;
   }

   @Nullable
   public final Boolean isManufactureDateDetermined() {
      return this.isManufactureDateDetermined;
   }

   @Nullable
   public final String getName2() {
      return this.name2;
   }

   @Nullable
   public final String getProductFamilyId() {
      return this.productFamilyId;
   }

   @Nullable
   public final String getProductFamilyName() {
      return this.productFamilyName;
   }

   @Nullable
   public final String getProductPartNumber() {
      return this.productPartNumber;
   }

   @Nullable
   public final String getProductWarrantyId() {
      return this.productWarrantyId;
   }

   @Nullable
   public final String getSerialNumberNormalized() {
      return this.serialNumberNormalized;
   }

   @Nullable
   public final String getSoftwareVersion() {
      return this.softwareVersion;
   }

   @Nullable
   public final String getSystemId() {
      return this.systemId;
   }

   @Nullable
   public final String getUniqueComposedId() {
      return this.uniqueComposedId;
   }

   @Nullable
   public final String getWarrantyCountry() {
      return this.warrantyCountry;
   }

   @Nullable
   public final LocalDate getWarrantyStartDate() {
      return this.warrantyStartDate;
   }

   @Nullable
   public final Asset.WarrantyStatus getWarrantyStatus() {
      return this.warrantyStatus;
   }

   @Nullable
   public final Asset.WarrantyTerms getWarrantyTerms() {
      return this.warrantyTerms;
   }

   @Nullable
   public final String getCertificateNumber() {
      return this.certificateNumber;
   }

   @Nullable
   public final Asset.ExtendedStatus getExtendedStatus() {
      return this.extendedStatus;
   }

   @Nullable
   public final String getExternalCaseNumber() {
      return this.externalCaseNumber;
   }

   @Nullable
   public final String getFailureDescriptionHotline() {
      return this.failureDescriptionHotline;
   }

   @Nullable
   public final Boolean isCrossChecked() {
      return this.isCrossChecked;
   }

   @Nullable
   public final Boolean isSerialNumberValid() {
      return this.isSerialNumberValid;
   }

   @Nullable
   public final LocalDate getOeExtendedWarrantyEndDate() {
      return this.oeExtendedWarrantyEndDate;
   }

   @Nullable
   public final LocalDate getOeExtendedWarrantyStartDate() {
      return this.oeExtendedWarrantyStartDate;
   }

   @Nullable
   public final String getProductSerialNumberComputationMethod() {
      return this.productSerialNumberComputationMethod;
   }

   @Nullable
   public final String getProductionLine() {
      return this.productionLine;
   }

   @Nullable
   public final String getFailureDescriptionAppraisal() {
      return this.failureDescriptionAppraisal;
   }

   @Nullable
   public final String component1() {
      return this.id;
   }

   @Nullable
   public final String component2() {
      return this.contactId;
   }

   @Nullable
   public final String component3() {
      return this.accountId;
   }

   @Nullable
   public final String component4() {
      return this.parentId;
   }

   @Nullable
   public final String component5() {
      return this.rootAssetId;
   }

   @Nullable
   public final String component6() {
      return this.product2Id;
   }

   @Nullable
   public final String component7() {
      return this.productCode;
   }

   @Nullable
   public final Asset.ProductFamily component8() {
      return this.productFamily;
   }

   @Nullable
   public final String component9() {
      return this.productDescription;
   }

   @Nullable
   public final Boolean component10() {
      return this.isCompetitorProduct;
   }

   @Nullable
   public final String component11() {
      return this.createdDate;
   }

   @Nullable
   public final String component12() {
      return this.createdById;
   }

   @Nullable
   public final String component13() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String component14() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String component15() {
      return this.systemModstamp;
   }

   @Nullable
   public final Boolean component16() {
      return this.isDeleted;
   }

   @Nullable
   public final String component17() {
      return this.name;
   }

   @Nullable
   public final String component18() {
      return this.serialNumber;
   }

   @Nullable
   public final LocalDate component19() {
      return this.installDate;
   }

   @Nullable
   public final LocalDate component20() {
      return this.manufactureDate;
   }

   @Nullable
   public final Asset.StatusReason component21() {
      return this.statusReason;
   }

   @Nullable
   public final String component22() {
      return this.uuid;
   }

   @Nullable
   public final String component23() {
      return this.externalIdentifier;
   }

   @Nullable
   public final LocalDate component24() {
      return this.purchaseDate;
   }

   @Nullable
   public final LocalDate component25() {
      return this.usageEndDate;
   }

   @Nullable
   public final Asset.Status component26() {
      return this.status;
   }

   @Nullable
   public final Asset.DigitalAssetStatus component27() {
      return this.digitalAssetStatus;
   }

   @Nullable
   public final String component28() {
      return this.price;
   }

   @Nullable
   public final Double component29() {
      return this.quantity;
   }

   @Nullable
   public final String component30() {
      return this.description;
   }

   @Nullable
   public final String component31() {
      return this.ownerId;
   }

   @Nullable
   public final String component32() {
      return this.locationId;
   }

   @Nullable
   public final String component33() {
      return this.assetProvidedById;
   }

   @Nullable
   public final String component34() {
      return this.assetServicedById;
   }

   @Nullable
   public final Boolean component35() {
      return this.isInternal;
   }

   @Nullable
   public final String component36() {
      return this.assetLevel;
   }

   @Nullable
   public final String component37() {
      return this.stockKeepingUnit;
   }

   @Nullable
   public final String component38() {
      return this.consequenceOfFailure;
   }

   @Nullable
   public final String component39() {
      return this.lastViewedDate;
   }

   @Nullable
   public final String component40() {
      return this.lastReferencedDate;
   }

   @Nullable
   public final String component41() {
      return this.accountName;
   }

   @Nullable
   public final Asset.BicycleBrand component42() {
      return this.bicycleBrand;
   }

   @Nullable
   public final String component43() {
      return this.bikeId;
   }

   @Nullable
   public final String component44() {
      return this.countryOfPurchase;
   }

   @Nullable
   public final String component45() {
      return this.customerWarrantyReason;
   }

   @Nullable
   public final String component46() {
      return this.customerWarrantyResult;
   }

   @Nullable
   public final Asset.EbikeClass component47() {
      return this.ebikeClass;
   }

   @Nullable
   public final String component48() {
      return this.email;
   }

   @Nullable
   public final String component49() {
      return this.hardwareVersion;
   }

   @Nullable
   public final Boolean component50() {
      return this.isDiscarded;
   }

   @Nullable
   public final Boolean component51() {
      return this.isManufactureDateDetermined;
   }

   @Nullable
   public final String component52() {
      return this.name2;
   }

   @Nullable
   public final String component53() {
      return this.productFamilyId;
   }

   @Nullable
   public final String component54() {
      return this.productFamilyName;
   }

   @Nullable
   public final String component55() {
      return this.productPartNumber;
   }

   @Nullable
   public final String component56() {
      return this.productWarrantyId;
   }

   @Nullable
   public final String component57() {
      return this.serialNumberNormalized;
   }

   @Nullable
   public final String component58() {
      return this.softwareVersion;
   }

   @Nullable
   public final String component59() {
      return this.systemId;
   }

   @Nullable
   public final String component60() {
      return this.uniqueComposedId;
   }

   @Nullable
   public final String component61() {
      return this.warrantyCountry;
   }

   @Nullable
   public final LocalDate component62() {
      return this.warrantyStartDate;
   }

   @Nullable
   public final Asset.WarrantyStatus component63() {
      return this.warrantyStatus;
   }

   @Nullable
   public final Asset.WarrantyTerms component64() {
      return this.warrantyTerms;
   }

   @Nullable
   public final String component65() {
      return this.certificateNumber;
   }

   @Nullable
   public final Asset.ExtendedStatus component66() {
      return this.extendedStatus;
   }

   @Nullable
   public final String component67() {
      return this.externalCaseNumber;
   }

   @Nullable
   public final String component68() {
      return this.failureDescriptionHotline;
   }

   @Nullable
   public final Boolean component69() {
      return this.isCrossChecked;
   }

   @Nullable
   public final Boolean component70() {
      return this.isSerialNumberValid;
   }

   @Nullable
   public final LocalDate component71() {
      return this.oeExtendedWarrantyEndDate;
   }

   @Nullable
   public final LocalDate component72() {
      return this.oeExtendedWarrantyStartDate;
   }

   @Nullable
   public final String component73() {
      return this.productSerialNumberComputationMethod;
   }

   @Nullable
   public final String component74() {
      return this.productionLine;
   }

   @Nullable
   public final String component75() {
      return this.failureDescriptionAppraisal;
   }

   @NotNull
   public final Asset copy(
      @Json(name = "id") @Nullable String id,
      @Json(name = "contactId") @Nullable String contactId,
      @Json(name = "accountId") @Nullable String accountId,
      @Json(name = "parentId") @Nullable String parentId,
      @Json(name = "rootAssetId") @Nullable String rootAssetId,
      @Json(name = "product2Id") @Nullable String product2Id,
      @Json(name = "productCode") @Nullable String productCode,
      @Json(name = "productFamily") @Nullable Asset.ProductFamily productFamily,
      @Json(name = "productDescription") @Nullable String productDescription,
      @Json(name = "isCompetitorProduct") @Nullable Boolean isCompetitorProduct,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "name") @Nullable String name,
      @Json(name = "serialNumber") @Nullable String serialNumber,
      @Json(name = "installDate") @Nullable LocalDate installDate,
      @Json(name = "manufactureDate") @Nullable LocalDate manufactureDate,
      @Json(name = "statusReason") @Nullable Asset.StatusReason statusReason,
      @Json(name = "uuid") @Nullable String uuid,
      @Json(name = "externalIdentifier") @Nullable String externalIdentifier,
      @Json(name = "purchaseDate") @Nullable LocalDate purchaseDate,
      @Json(name = "usageEndDate") @Nullable LocalDate usageEndDate,
      @Json(name = "status") @Nullable Asset.Status status,
      @Json(name = "digitalAssetStatus") @Nullable Asset.DigitalAssetStatus digitalAssetStatus,
      @Json(name = "price") @Nullable String price,
      @Json(name = "quantity") @Nullable Double quantity,
      @Json(name = "description") @Nullable String description,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "locationId") @Nullable String locationId,
      @Json(name = "assetProvidedById") @Nullable String assetProvidedById,
      @Json(name = "assetServicedById") @Nullable String assetServicedById,
      @Json(name = "isInternal") @Nullable Boolean isInternal,
      @Json(name = "assetLevel") @Nullable String assetLevel,
      @Json(name = "stockKeepingUnit") @Nullable String stockKeepingUnit,
      @Json(name = "consequenceOfFailure") @Nullable String consequenceOfFailure,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "accountName") @Nullable String accountName,
      @Json(name = "bicycleBrand") @Nullable Asset.BicycleBrand bicycleBrand,
      @Json(name = "bikeId") @Nullable String bikeId,
      @Json(name = "countryOfPurchase") @Nullable String countryOfPurchase,
      @Json(name = "customerWarrantyReason") @Nullable String customerWarrantyReason,
      @Json(name = "customerWarrantyResult") @Nullable String customerWarrantyResult,
      @Json(name = "ebikeClass") @Nullable Asset.EbikeClass ebikeClass,
      @Json(name = "email") @Nullable String email,
      @Json(name = "hardwareVersion") @Nullable String hardwareVersion,
      @Json(name = "isDiscarded") @Nullable Boolean isDiscarded,
      @Json(name = "isManufactureDateDetermined") @Nullable Boolean isManufactureDateDetermined,
      @Json(name = "name2") @Nullable String name2,
      @Json(name = "productFamilyId") @Nullable String productFamilyId,
      @Json(name = "productFamilyName") @Nullable String productFamilyName,
      @Json(name = "productPartNumber") @Nullable String productPartNumber,
      @Json(name = "productWarrantyId") @Nullable String productWarrantyId,
      @Json(name = "serialNumberNormalized") @Nullable String serialNumberNormalized,
      @Json(name = "softwareVersion") @Nullable String softwareVersion,
      @Json(name = "systemId") @Nullable String systemId,
      @Json(name = "uniqueComposedId") @Nullable String uniqueComposedId,
      @Json(name = "warrantyCountry") @Nullable String warrantyCountry,
      @Json(name = "warrantyStartDate") @Nullable LocalDate warrantyStartDate,
      @Json(name = "warrantyStatus") @Nullable Asset.WarrantyStatus warrantyStatus,
      @Json(name = "warrantyTerms") @Nullable Asset.WarrantyTerms warrantyTerms,
      @Json(name = "certificateNumber") @Nullable String certificateNumber,
      @Json(name = "extendedStatus") @Nullable Asset.ExtendedStatus extendedStatus,
      @Json(name = "externalCaseNumber") @Nullable String externalCaseNumber,
      @Json(name = "failureDescriptionHotline") @Nullable String failureDescriptionHotline,
      @Json(name = "isCrossChecked") @Nullable Boolean isCrossChecked,
      @Json(name = "isSerialNumberValid") @Nullable Boolean isSerialNumberValid,
      @Json(name = "oeExtendedWarrantyEndDate") @Nullable LocalDate oeExtendedWarrantyEndDate,
      @Json(name = "oeExtendedWarrantyStartDate") @Nullable LocalDate oeExtendedWarrantyStartDate,
      @Json(name = "productSerialNumberComputationMethod") @Nullable String productSerialNumberComputationMethod,
      @Json(name = "productionLine") @Nullable String productionLine,
      @Json(name = "failureDescriptionAppraisal") @Nullable String failureDescriptionAppraisal
   ) {
      return new Asset(
         id,
         contactId,
         accountId,
         parentId,
         rootAssetId,
         product2Id,
         productCode,
         productFamily,
         productDescription,
         isCompetitorProduct,
         createdDate,
         createdById,
         lastModifiedDate,
         lastModifiedById,
         systemModstamp,
         isDeleted,
         name,
         serialNumber,
         installDate,
         manufactureDate,
         statusReason,
         uuid,
         externalIdentifier,
         purchaseDate,
         usageEndDate,
         status,
         digitalAssetStatus,
         price,
         quantity,
         description,
         ownerId,
         locationId,
         assetProvidedById,
         assetServicedById,
         isInternal,
         assetLevel,
         stockKeepingUnit,
         consequenceOfFailure,
         lastViewedDate,
         lastReferencedDate,
         accountName,
         bicycleBrand,
         bikeId,
         countryOfPurchase,
         customerWarrantyReason,
         customerWarrantyResult,
         ebikeClass,
         email,
         hardwareVersion,
         isDiscarded,
         isManufactureDateDetermined,
         name2,
         productFamilyId,
         productFamilyName,
         productPartNumber,
         productWarrantyId,
         serialNumberNormalized,
         softwareVersion,
         systemId,
         uniqueComposedId,
         warrantyCountry,
         warrantyStartDate,
         warrantyStatus,
         warrantyTerms,
         certificateNumber,
         extendedStatus,
         externalCaseNumber,
         failureDescriptionHotline,
         isCrossChecked,
         isSerialNumberValid,
         oeExtendedWarrantyEndDate,
         oeExtendedWarrantyStartDate,
         productSerialNumberComputationMethod,
         productionLine,
         failureDescriptionAppraisal
      );
   }

   public static Asset copy$default(
      Asset source,
      String id,
      String contactId,
      String accountId,
      String parentId,
      String rootAssetId,
      String product2Id,
      String productCode,
      Asset.ProductFamily productFamily,
      String productDescription,
      Boolean isCompetitorProduct,
      String createdDate,
      String createdById,
      String lastModifiedDate,
      String lastModifiedById,
      String systemModstamp,
      Boolean isDeleted,
      String name,
      String serialNumber,
      LocalDate installDate,
      LocalDate manufactureDate,
      Asset.StatusReason statusReason,
      String uuid,
      String externalIdentifier,
      LocalDate purchaseDate,
      LocalDate usageEndDate,
      Asset.Status status,
      Asset.DigitalAssetStatus digitalAssetStatus,
      String price,
      Double quantity,
      String description,
      String ownerId,
      String locationId,
      String assetProvidedById,
      String assetServicedById,
      Boolean isInternal,
      String assetLevel,
      String stockKeepingUnit,
      String consequenceOfFailure,
      String lastViewedDate,
      String lastReferencedDate,
      String accountName,
      Asset.BicycleBrand bicycleBrand,
      String bikeId,
      String countryOfPurchase,
      String customerWarrantyReason,
      String customerWarrantyResult,
      Asset.EbikeClass ebikeClass,
      String email,
      String hardwareVersion,
      Boolean isDiscarded,
      Boolean isManufactureDateDetermined,
      String name2,
      String productFamilyId,
      String productFamilyName,
      String productPartNumber,
      String productWarrantyId,
      String serialNumberNormalized,
      String softwareVersion,
      String systemId,
      String uniqueComposedId,
      String warrantyCountry,
      LocalDate warrantyStartDate,
      Asset.WarrantyStatus warrantyStatus,
      Asset.WarrantyTerms warrantyTerms,
      String certificateNumber,
      Asset.ExtendedStatus extendedStatus,
      String externalCaseNumber,
      String failureDescriptionHotline,
      Boolean isCrossChecked,
      Boolean isSerialNumberValid,
      LocalDate oeExtendedWarrantyEndDate,
      LocalDate oeExtendedWarrantyStartDate,
      String productSerialNumberComputationMethod,
      String productionLine,
      String failureDescriptionAppraisal,
      int mask1,
      int mask2,
      int mask3,
      Object marker
   ) {
      if ((mask1 & 1) != 0) {
         id = source.id;
      }

      if ((mask1 & 2) != 0) {
         contactId = source.contactId;
      }

      if ((mask1 & 4) != 0) {
         accountId = source.accountId;
      }

      if ((mask1 & 8) != 0) {
         parentId = source.parentId;
      }

      if ((mask1 & 16) != 0) {
         rootAssetId = source.rootAssetId;
      }

      if ((mask1 & 32) != 0) {
         product2Id = source.product2Id;
      }

      if ((mask1 & 64) != 0) {
         productCode = source.productCode;
      }

      if ((mask1 & 128) != 0) {
         productFamily = source.productFamily;
      }

      if ((mask1 & 256) != 0) {
         productDescription = source.productDescription;
      }

      if ((mask1 & 512) != 0) {
         isCompetitorProduct = source.isCompetitorProduct;
      }

      if ((mask1 & 1024) != 0) {
         createdDate = source.createdDate;
      }

      if ((mask1 & 2048) != 0) {
         createdById = source.createdById;
      }

      if ((mask1 & 4096) != 0) {
         lastModifiedDate = source.lastModifiedDate;
      }

      if ((mask1 & 8192) != 0) {
         lastModifiedById = source.lastModifiedById;
      }

      if ((mask1 & 16384) != 0) {
         systemModstamp = source.systemModstamp;
      }

      if ((mask1 & 32768) != 0) {
         isDeleted = source.isDeleted;
      }

      if ((mask1 & 65536) != 0) {
         name = source.name;
      }

      if ((mask1 & 131072) != 0) {
         serialNumber = source.serialNumber;
      }

      if ((mask1 & 262144) != 0) {
         installDate = source.installDate;
      }

      if ((mask1 & 524288) != 0) {
         manufactureDate = source.manufactureDate;
      }

      if ((mask1 & 1048576) != 0) {
         statusReason = source.statusReason;
      }

      if ((mask1 & 2097152) != 0) {
         uuid = source.uuid;
      }

      if ((mask1 & 4194304) != 0) {
         externalIdentifier = source.externalIdentifier;
      }

      if ((mask1 & 8388608) != 0) {
         purchaseDate = source.purchaseDate;
      }

      if ((mask1 & 16777216) != 0) {
         usageEndDate = source.usageEndDate;
      }

      if ((mask1 & 33554432) != 0) {
         status = source.status;
      }

      if ((mask1 & 67108864) != 0) {
         digitalAssetStatus = source.digitalAssetStatus;
      }

      if ((mask1 & 134217728) != 0) {
         price = source.price;
      }

      if ((mask1 & 268435456) != 0) {
         quantity = source.quantity;
      }

      if ((mask1 & 536870912) != 0) {
         description = source.description;
      }

      if ((mask1 & 1073741824) != 0) {
         ownerId = source.ownerId;
      }

      if ((mask1 & -2147483648) != 0) {
         locationId = source.locationId;
      }

      if ((mask2 & 1) != 0) {
         assetProvidedById = source.assetProvidedById;
      }

      if ((mask2 & 2) != 0) {
         assetServicedById = source.assetServicedById;
      }

      if ((mask2 & 4) != 0) {
         isInternal = source.isInternal;
      }

      if ((mask2 & 8) != 0) {
         assetLevel = source.assetLevel;
      }

      if ((mask2 & 16) != 0) {
         stockKeepingUnit = source.stockKeepingUnit;
      }

      if ((mask2 & 32) != 0) {
         consequenceOfFailure = source.consequenceOfFailure;
      }

      if ((mask2 & 64) != 0) {
         lastViewedDate = source.lastViewedDate;
      }

      if ((mask2 & 128) != 0) {
         lastReferencedDate = source.lastReferencedDate;
      }

      if ((mask2 & 256) != 0) {
         accountName = source.accountName;
      }

      if ((mask2 & 512) != 0) {
         bicycleBrand = source.bicycleBrand;
      }

      if ((mask2 & 1024) != 0) {
         bikeId = source.bikeId;
      }

      if ((mask2 & 2048) != 0) {
         countryOfPurchase = source.countryOfPurchase;
      }

      if ((mask2 & 4096) != 0) {
         customerWarrantyReason = source.customerWarrantyReason;
      }

      if ((mask2 & 8192) != 0) {
         customerWarrantyResult = source.customerWarrantyResult;
      }

      if ((mask2 & 16384) != 0) {
         ebikeClass = source.ebikeClass;
      }

      if ((mask2 & 32768) != 0) {
         email = source.email;
      }

      if ((mask2 & 65536) != 0) {
         hardwareVersion = source.hardwareVersion;
      }

      if ((mask2 & 131072) != 0) {
         isDiscarded = source.isDiscarded;
      }

      if ((mask2 & 262144) != 0) {
         isManufactureDateDetermined = source.isManufactureDateDetermined;
      }

      if ((mask2 & 524288) != 0) {
         name2 = source.name2;
      }

      if ((mask2 & 1048576) != 0) {
         productFamilyId = source.productFamilyId;
      }

      if ((mask2 & 2097152) != 0) {
         productFamilyName = source.productFamilyName;
      }

      if ((mask2 & 4194304) != 0) {
         productPartNumber = source.productPartNumber;
      }

      if ((mask2 & 8388608) != 0) {
         productWarrantyId = source.productWarrantyId;
      }

      if ((mask2 & 16777216) != 0) {
         serialNumberNormalized = source.serialNumberNormalized;
      }

      if ((mask2 & 33554432) != 0) {
         softwareVersion = source.softwareVersion;
      }

      if ((mask2 & 67108864) != 0) {
         systemId = source.systemId;
      }

      if ((mask2 & 134217728) != 0) {
         uniqueComposedId = source.uniqueComposedId;
      }

      if ((mask2 & 268435456) != 0) {
         warrantyCountry = source.warrantyCountry;
      }

      if ((mask2 & 536870912) != 0) {
         warrantyStartDate = source.warrantyStartDate;
      }

      if ((mask2 & 1073741824) != 0) {
         warrantyStatus = source.warrantyStatus;
      }

      if ((mask2 & -2147483648) != 0) {
         warrantyTerms = source.warrantyTerms;
      }

      if ((mask3 & 1) != 0) {
         certificateNumber = source.certificateNumber;
      }

      if ((mask3 & 2) != 0) {
         extendedStatus = source.extendedStatus;
      }

      if ((mask3 & 4) != 0) {
         externalCaseNumber = source.externalCaseNumber;
      }

      if ((mask3 & 8) != 0) {
         failureDescriptionHotline = source.failureDescriptionHotline;
      }

      if ((mask3 & 16) != 0) {
         isCrossChecked = source.isCrossChecked;
      }

      if ((mask3 & 32) != 0) {
         isSerialNumberValid = source.isSerialNumberValid;
      }

      if ((mask3 & 64) != 0) {
         oeExtendedWarrantyEndDate = source.oeExtendedWarrantyEndDate;
      }

      if ((mask3 & 128) != 0) {
         oeExtendedWarrantyStartDate = source.oeExtendedWarrantyStartDate;
      }

      if ((mask3 & 256) != 0) {
         productSerialNumberComputationMethod = source.productSerialNumberComputationMethod;
      }

      if ((mask3 & 512) != 0) {
         productionLine = source.productionLine;
      }

      if ((mask3 & 1024) != 0) {
         failureDescriptionAppraisal = source.failureDescriptionAppraisal;
      }

      return source.copy(
         id,
         contactId,
         accountId,
         parentId,
         rootAssetId,
         product2Id,
         productCode,
         productFamily,
         productDescription,
         isCompetitorProduct,
         createdDate,
         createdById,
         lastModifiedDate,
         lastModifiedById,
         systemModstamp,
         isDeleted,
         name,
         serialNumber,
         installDate,
         manufactureDate,
         statusReason,
         uuid,
         externalIdentifier,
         purchaseDate,
         usageEndDate,
         status,
         digitalAssetStatus,
         price,
         quantity,
         description,
         ownerId,
         locationId,
         assetProvidedById,
         assetServicedById,
         isInternal,
         assetLevel,
         stockKeepingUnit,
         consequenceOfFailure,
         lastViewedDate,
         lastReferencedDate,
         accountName,
         bicycleBrand,
         bikeId,
         countryOfPurchase,
         customerWarrantyReason,
         customerWarrantyResult,
         ebikeClass,
         email,
         hardwareVersion,
         isDiscarded,
         isManufactureDateDetermined,
         name2,
         productFamilyId,
         productFamilyName,
         productPartNumber,
         productWarrantyId,
         serialNumberNormalized,
         softwareVersion,
         systemId,
         uniqueComposedId,
         warrantyCountry,
         warrantyStartDate,
         warrantyStatus,
         warrantyTerms,
         certificateNumber,
         extendedStatus,
         externalCaseNumber,
         failureDescriptionHotline,
         isCrossChecked,
         isSerialNumberValid,
         oeExtendedWarrantyEndDate,
         oeExtendedWarrantyStartDate,
         productSerialNumberComputationMethod,
         productionLine,
         failureDescriptionAppraisal
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "Asset(id="
         + this.id
         + ", contactId="
         + this.contactId
         + ", accountId="
         + this.accountId
         + ", parentId="
         + this.parentId
         + ", rootAssetId="
         + this.rootAssetId
         + ", product2Id="
         + this.product2Id
         + ", productCode="
         + this.productCode
         + ", productFamily="
         + this.productFamily
         + ", productDescription="
         + this.productDescription
         + ", isCompetitorProduct="
         + this.isCompetitorProduct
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
         + ", isDeleted="
         + this.isDeleted
         + ", name="
         + this.name
         + ", serialNumber="
         + this.serialNumber
         + ", installDate="
         + this.installDate
         + ", manufactureDate="
         + this.manufactureDate
         + ", statusReason="
         + this.statusReason
         + ", uuid="
         + this.uuid
         + ", externalIdentifier="
         + this.externalIdentifier
         + ", purchaseDate="
         + this.purchaseDate
         + ", usageEndDate="
         + this.usageEndDate
         + ", status="
         + this.status
         + ", digitalAssetStatus="
         + this.digitalAssetStatus
         + ", price="
         + this.price
         + ", quantity="
         + this.quantity
         + ", description="
         + this.description
         + ", ownerId="
         + this.ownerId
         + ", locationId="
         + this.locationId
         + ", assetProvidedById="
         + this.assetProvidedById
         + ", assetServicedById="
         + this.assetServicedById
         + ", isInternal="
         + this.isInternal
         + ", assetLevel="
         + this.assetLevel
         + ", stockKeepingUnit="
         + this.stockKeepingUnit
         + ", consequenceOfFailure="
         + this.consequenceOfFailure
         + ", lastViewedDate="
         + this.lastViewedDate
         + ", lastReferencedDate="
         + this.lastReferencedDate
         + ", accountName="
         + this.accountName
         + ", bicycleBrand="
         + this.bicycleBrand
         + ", bikeId="
         + this.bikeId
         + ", countryOfPurchase="
         + this.countryOfPurchase
         + ", customerWarrantyReason="
         + this.customerWarrantyReason
         + ", customerWarrantyResult="
         + this.customerWarrantyResult
         + ", ebikeClass="
         + this.ebikeClass
         + ", email="
         + this.email
         + ", hardwareVersion="
         + this.hardwareVersion
         + ", isDiscarded="
         + this.isDiscarded
         + ", isManufactureDateDetermined="
         + this.isManufactureDateDetermined
         + ", name2="
         + this.name2
         + ", productFamilyId="
         + this.productFamilyId
         + ", productFamilyName="
         + this.productFamilyName
         + ", productPartNumber="
         + this.productPartNumber
         + ", productWarrantyId="
         + this.productWarrantyId
         + ", serialNumberNormalized="
         + this.serialNumberNormalized
         + ", softwareVersion="
         + this.softwareVersion
         + ", systemId="
         + this.systemId
         + ", uniqueComposedId="
         + this.uniqueComposedId
         + ", warrantyCountry="
         + this.warrantyCountry
         + ", warrantyStartDate="
         + this.warrantyStartDate
         + ", warrantyStatus="
         + this.warrantyStatus
         + ", warrantyTerms="
         + this.warrantyTerms
         + ", certificateNumber="
         + this.certificateNumber
         + ", extendedStatus="
         + this.extendedStatus
         + ", externalCaseNumber="
         + this.externalCaseNumber
         + ", failureDescriptionHotline="
         + this.failureDescriptionHotline
         + ", isCrossChecked="
         + this.isCrossChecked
         + ", isSerialNumberValid="
         + this.isSerialNumberValid
         + ", oeExtendedWarrantyEndDate="
         + this.oeExtendedWarrantyEndDate
         + ", oeExtendedWarrantyStartDate="
         + this.oeExtendedWarrantyStartDate
         + ", productSerialNumberComputationMethod="
         + this.productSerialNumberComputationMethod
         + ", productionLine="
         + this.productionLine
         + ", failureDescriptionAppraisal="
         + this.failureDescriptionAppraisal
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.contactId == null ? 0 : this.contactId.hashCode());
      result = result * 31 + (this.accountId == null ? 0 : this.accountId.hashCode());
      result = result * 31 + (this.parentId == null ? 0 : this.parentId.hashCode());
      result = result * 31 + (this.rootAssetId == null ? 0 : this.rootAssetId.hashCode());
      result = result * 31 + (this.product2Id == null ? 0 : this.product2Id.hashCode());
      result = result * 31 + (this.productCode == null ? 0 : this.productCode.hashCode());
      result = result * 31 + (this.productFamily == null ? 0 : this.productFamily.hashCode());
      result = result * 31 + (this.productDescription == null ? 0 : this.productDescription.hashCode());
      result = result * 31 + (this.isCompetitorProduct == null ? 0 : this.isCompetitorProduct.hashCode());
      result = result * 31 + (this.createdDate == null ? 0 : this.createdDate.hashCode());
      result = result * 31 + (this.createdById == null ? 0 : this.createdById.hashCode());
      result = result * 31 + (this.lastModifiedDate == null ? 0 : this.lastModifiedDate.hashCode());
      result = result * 31 + (this.lastModifiedById == null ? 0 : this.lastModifiedById.hashCode());
      result = result * 31 + (this.systemModstamp == null ? 0 : this.systemModstamp.hashCode());
      result = result * 31 + (this.isDeleted == null ? 0 : this.isDeleted.hashCode());
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.serialNumber == null ? 0 : this.serialNumber.hashCode());
      result = result * 31 + (this.installDate == null ? 0 : this.installDate.hashCode());
      result = result * 31 + (this.manufactureDate == null ? 0 : this.manufactureDate.hashCode());
      result = result * 31 + (this.statusReason == null ? 0 : this.statusReason.hashCode());
      result = result * 31 + (this.uuid == null ? 0 : this.uuid.hashCode());
      result = result * 31 + (this.externalIdentifier == null ? 0 : this.externalIdentifier.hashCode());
      result = result * 31 + (this.purchaseDate == null ? 0 : this.purchaseDate.hashCode());
      result = result * 31 + (this.usageEndDate == null ? 0 : this.usageEndDate.hashCode());
      result = result * 31 + (this.status == null ? 0 : this.status.hashCode());
      result = result * 31 + (this.digitalAssetStatus == null ? 0 : this.digitalAssetStatus.hashCode());
      result = result * 31 + (this.price == null ? 0 : this.price.hashCode());
      result = result * 31 + (this.quantity == null ? 0 : this.quantity.hashCode());
      result = result * 31 + (this.description == null ? 0 : this.description.hashCode());
      result = result * 31 + (this.ownerId == null ? 0 : this.ownerId.hashCode());
      result = result * 31 + (this.locationId == null ? 0 : this.locationId.hashCode());
      result = result * 31 + (this.assetProvidedById == null ? 0 : this.assetProvidedById.hashCode());
      result = result * 31 + (this.assetServicedById == null ? 0 : this.assetServicedById.hashCode());
      result = result * 31 + (this.isInternal == null ? 0 : this.isInternal.hashCode());
      result = result * 31 + (this.assetLevel == null ? 0 : this.assetLevel.hashCode());
      result = result * 31 + (this.stockKeepingUnit == null ? 0 : this.stockKeepingUnit.hashCode());
      result = result * 31 + (this.consequenceOfFailure == null ? 0 : this.consequenceOfFailure.hashCode());
      result = result * 31 + (this.lastViewedDate == null ? 0 : this.lastViewedDate.hashCode());
      result = result * 31 + (this.lastReferencedDate == null ? 0 : this.lastReferencedDate.hashCode());
      result = result * 31 + (this.accountName == null ? 0 : this.accountName.hashCode());
      result = result * 31 + (this.bicycleBrand == null ? 0 : this.bicycleBrand.hashCode());
      result = result * 31 + (this.bikeId == null ? 0 : this.bikeId.hashCode());
      result = result * 31 + (this.countryOfPurchase == null ? 0 : this.countryOfPurchase.hashCode());
      result = result * 31 + (this.customerWarrantyReason == null ? 0 : this.customerWarrantyReason.hashCode());
      result = result * 31 + (this.customerWarrantyResult == null ? 0 : this.customerWarrantyResult.hashCode());
      result = result * 31 + (this.ebikeClass == null ? 0 : this.ebikeClass.hashCode());
      result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
      result = result * 31 + (this.hardwareVersion == null ? 0 : this.hardwareVersion.hashCode());
      result = result * 31 + (this.isDiscarded == null ? 0 : this.isDiscarded.hashCode());
      result = result * 31 + (this.isManufactureDateDetermined == null ? 0 : this.isManufactureDateDetermined.hashCode());
      result = result * 31 + (this.name2 == null ? 0 : this.name2.hashCode());
      result = result * 31 + (this.productFamilyId == null ? 0 : this.productFamilyId.hashCode());
      result = result * 31 + (this.productFamilyName == null ? 0 : this.productFamilyName.hashCode());
      result = result * 31 + (this.productPartNumber == null ? 0 : this.productPartNumber.hashCode());
      result = result * 31 + (this.productWarrantyId == null ? 0 : this.productWarrantyId.hashCode());
      result = result * 31 + (this.serialNumberNormalized == null ? 0 : this.serialNumberNormalized.hashCode());
      result = result * 31 + (this.softwareVersion == null ? 0 : this.softwareVersion.hashCode());
      result = result * 31 + (this.systemId == null ? 0 : this.systemId.hashCode());
      result = result * 31 + (this.uniqueComposedId == null ? 0 : this.uniqueComposedId.hashCode());
      result = result * 31 + (this.warrantyCountry == null ? 0 : this.warrantyCountry.hashCode());
      result = result * 31 + (this.warrantyStartDate == null ? 0 : this.warrantyStartDate.hashCode());
      result = result * 31 + (this.warrantyStatus == null ? 0 : this.warrantyStatus.hashCode());
      result = result * 31 + (this.warrantyTerms == null ? 0 : this.warrantyTerms.hashCode());
      result = result * 31 + (this.certificateNumber == null ? 0 : this.certificateNumber.hashCode());
      result = result * 31 + (this.extendedStatus == null ? 0 : this.extendedStatus.hashCode());
      result = result * 31 + (this.externalCaseNumber == null ? 0 : this.externalCaseNumber.hashCode());
      result = result * 31 + (this.failureDescriptionHotline == null ? 0 : this.failureDescriptionHotline.hashCode());
      result = result * 31 + (this.isCrossChecked == null ? 0 : this.isCrossChecked.hashCode());
      result = result * 31 + (this.isSerialNumberValid == null ? 0 : this.isSerialNumberValid.hashCode());
      result = result * 31 + (this.oeExtendedWarrantyEndDate == null ? 0 : this.oeExtendedWarrantyEndDate.hashCode());
      result = result * 31 + (this.oeExtendedWarrantyStartDate == null ? 0 : this.oeExtendedWarrantyStartDate.hashCode());
      result = result * 31 + (this.productSerialNumberComputationMethod == null ? 0 : this.productSerialNumberComputationMethod.hashCode());
      result = result * 31 + (this.productionLine == null ? 0 : this.productionLine.hashCode());
      return result * 31 + (this.failureDescriptionAppraisal == null ? 0 : this.failureDescriptionAppraisal.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Asset otherAsset)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherAsset.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.contactId, otherAsset.contactId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.accountId, otherAsset.accountId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.parentId, otherAsset.parentId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.rootAssetId, otherAsset.rootAssetId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.product2Id, otherAsset.product2Id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productCode, otherAsset.productCode)) {
         return false;
      } else if (this.productFamily != otherAsset.productFamily) {
         return false;
      } else if (!Intrinsics.areEqual(this.productDescription, otherAsset.productDescription)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isCompetitorProduct, otherAsset.isCompetitorProduct)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdDate, otherAsset.createdDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdById, otherAsset.createdById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedDate, otherAsset.lastModifiedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastModifiedById, otherAsset.lastModifiedById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemModstamp, otherAsset.systemModstamp)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDeleted, otherAsset.isDeleted)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, otherAsset.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumber, otherAsset.serialNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.installDate, otherAsset.installDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.manufactureDate, otherAsset.manufactureDate)) {
         return false;
      } else if (this.statusReason != otherAsset.statusReason) {
         return false;
      } else if (!Intrinsics.areEqual(this.uuid, otherAsset.uuid)) {
         return false;
      } else if (!Intrinsics.areEqual(this.externalIdentifier, otherAsset.externalIdentifier)) {
         return false;
      } else if (!Intrinsics.areEqual(this.purchaseDate, otherAsset.purchaseDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.usageEndDate, otherAsset.usageEndDate)) {
         return false;
      } else if (this.status != otherAsset.status) {
         return false;
      } else if (this.digitalAssetStatus != otherAsset.digitalAssetStatus) {
         return false;
      } else if (!Intrinsics.areEqual(this.price, otherAsset.price)) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.quantity, (Object)otherAsset.quantity)) {
         return false;
      } else if (!Intrinsics.areEqual(this.description, otherAsset.description)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ownerId, otherAsset.ownerId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.locationId, otherAsset.locationId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assetProvidedById, otherAsset.assetProvidedById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assetServicedById, otherAsset.assetServicedById)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isInternal, otherAsset.isInternal)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assetLevel, otherAsset.assetLevel)) {
         return false;
      } else if (!Intrinsics.areEqual(this.stockKeepingUnit, otherAsset.stockKeepingUnit)) {
         return false;
      } else if (!Intrinsics.areEqual(this.consequenceOfFailure, otherAsset.consequenceOfFailure)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastViewedDate, otherAsset.lastViewedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastReferencedDate, otherAsset.lastReferencedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.accountName, otherAsset.accountName)) {
         return false;
      } else if (this.bicycleBrand != otherAsset.bicycleBrand) {
         return false;
      } else if (!Intrinsics.areEqual(this.bikeId, otherAsset.bikeId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.countryOfPurchase, otherAsset.countryOfPurchase)) {
         return false;
      } else if (!Intrinsics.areEqual(this.customerWarrantyReason, otherAsset.customerWarrantyReason)) {
         return false;
      } else if (!Intrinsics.areEqual(this.customerWarrantyResult, otherAsset.customerWarrantyResult)) {
         return false;
      } else if (this.ebikeClass != otherAsset.ebikeClass) {
         return false;
      } else if (!Intrinsics.areEqual(this.email, otherAsset.email)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hardwareVersion, otherAsset.hardwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDiscarded, otherAsset.isDiscarded)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isManufactureDateDetermined, otherAsset.isManufactureDateDetermined)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name2, otherAsset.name2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productFamilyId, otherAsset.productFamilyId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productFamilyName, otherAsset.productFamilyName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productPartNumber, otherAsset.productPartNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productWarrantyId, otherAsset.productWarrantyId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.serialNumberNormalized, otherAsset.serialNumberNormalized)) {
         return false;
      } else if (!Intrinsics.areEqual(this.softwareVersion, otherAsset.softwareVersion)) {
         return false;
      } else if (!Intrinsics.areEqual(this.systemId, otherAsset.systemId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.uniqueComposedId, otherAsset.uniqueComposedId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.warrantyCountry, otherAsset.warrantyCountry)) {
         return false;
      } else if (!Intrinsics.areEqual(this.warrantyStartDate, otherAsset.warrantyStartDate)) {
         return false;
      } else if (this.warrantyStatus != otherAsset.warrantyStatus) {
         return false;
      } else if (this.warrantyTerms != otherAsset.warrantyTerms) {
         return false;
      } else if (!Intrinsics.areEqual(this.certificateNumber, otherAsset.certificateNumber)) {
         return false;
      } else if (this.extendedStatus != otherAsset.extendedStatus) {
         return false;
      } else if (!Intrinsics.areEqual(this.externalCaseNumber, otherAsset.externalCaseNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.failureDescriptionHotline, otherAsset.failureDescriptionHotline)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isCrossChecked, otherAsset.isCrossChecked)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isSerialNumberValid, otherAsset.isSerialNumberValid)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oeExtendedWarrantyEndDate, otherAsset.oeExtendedWarrantyEndDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.oeExtendedWarrantyStartDate, otherAsset.oeExtendedWarrantyStartDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.productSerialNumberComputationMethod, otherAsset.productSerialNumberComputationMethod)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.productionLine, otherAsset.productionLine)
            ? false
            : Intrinsics.areEqual(this.failureDescriptionAppraisal, otherAsset.failureDescriptionAppraisal);
      }
   }

   public Asset() {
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
         -1,
         2047,
         null
      );
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bi\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bk\u00a8\u0006l",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$BicycleBrand;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "apache",
            "atala",
            "avanti",
            "batavus",
            "benno",
            "bergamont",
            "bergstrom",
            "bianchi",
            "bionicon",
            "breezer",
            "brennabor",
            "bulls",
            "butchersBicycles",
            "cannondale",
            "canyon",
            "carqon",
            "carver",
            "centurion",
            "civia",
            "conway",
            "corratec",
            "crescent",
            "cresta",
            "cube",
            "diamant",
            "dutchId",
            "eBike",
            "ebikeManufaktur",
            "electra",
            "excelsior",
            "falter",
            "felt",
            "flyer",
            "focus",
            "fuji",
            "gazelle",
            "gepida",
            "ghost",
            "gitane",
            "granville",
            "greens",
            "gudereit",
            "haibike",
            "hercules",
            "hnfNicolai",
            "isy",
            "ibex",
            "izip",
            "kalkhoff",
            "kayza",
            "kettler",
            "koga",
            "kona",
            "kreidler",
            "ktm",
            "lapierre",
            "lehmkuhl",
            "lombardo",
            "maxcycles",
            "mondraker",
            "morrison",
            "moustache",
            "nicolai",
            "norta",
            "orbea",
            "oxford",
            "pegasus",
            "peugeot",
            "pfauTec",
            "price",
            "priorityBicycles",
            "raleigh",
            "raleighUk",
            "rieseMLler",
            "rixe",
            "rose",
            "ruffCycles",
            "schindelhauer",
            "schwinn",
            "scott",
            "simplon",
            "sparta",
            "stevens",
            "surly",
            "swype",
            "tern",
            "thompson",
            "tourDeSuisse",
            "trek",
            "trengaDe",
            "trenoli",
            "univega",
            "urbanArrow",
            "veloDeVille",
            "victoria",
            "whistle",
            "whyte",
            "winora",
            "xtracycle",
            "yuba",
            "zemo",
            "bdp-service-case-SP-client"
      }
   )
   public enum BicycleBrand {
      @Json(name = "Apache")
      apache("Apache"),
      @Json(name = "Atala")
      atala("Atala"),
      @Json(name = "Avanti")
      avanti("Avanti"),
      @Json(name = "Batavus")
      batavus("Batavus"),
      @Json(name = "Benno")
      benno("Benno"),
      @Json(name = "Bergamont")
      bergamont("Bergamont"),
      @Json(name = "Bergstrom")
      bergstrom("Bergstrom"),
      @Json(name = "Bianchi")
      bianchi("Bianchi"),
      @Json(name = "Bionicon")
      bionicon("Bionicon"),
      @Json(name = "Breezer")
      breezer("Breezer"),
      @Json(name = "Brennabor")
      brennabor("Brennabor"),
      @Json(name = "Bulls")
      bulls("Bulls"),
      @Json(name = "ButchersBicycles")
      butchersBicycles("ButchersBicycles"),
      @Json(name = "Cannondale")
      cannondale("Cannondale"),
      @Json(name = "Canyon")
      canyon("Canyon"),
      @Json(name = "Carqon")
      carqon("Carqon"),
      @Json(name = "Carver")
      carver("Carver"),
      @Json(name = "Centurion")
      centurion("Centurion"),
      @Json(name = "Civia")
      civia("Civia"),
      @Json(name = "Conway")
      conway("Conway"),
      @Json(name = "Corratec")
      corratec("Corratec"),
      @Json(name = "Crescent")
      crescent("Crescent"),
      @Json(name = "Cresta")
      cresta("Cresta"),
      @Json(name = "Cube")
      cube("Cube"),
      @Json(name = "Diamant")
      diamant("Diamant"),
      @Json(name = "DutchId")
      dutchId("DutchId"),
      @Json(name = "eBike")
      eBike("eBike"),
      @Json(name = "EbikeManufaktur")
      ebikeManufaktur("EbikeManufaktur"),
      @Json(name = "Electra")
      electra("Electra"),
      @Json(name = "Excelsior")
      excelsior("Excelsior"),
      @Json(name = "Falter")
      falter("Falter"),
      @Json(name = "Felt")
      felt("Felt"),
      @Json(name = "Flyer")
      flyer("Flyer"),
      @Json(name = "Focus")
      focus("Focus"),
      @Json(name = "Fuji")
      fuji("Fuji"),
      @Json(name = "Gazelle")
      gazelle("Gazelle"),
      @Json(name = "Gepida")
      gepida("Gepida"),
      @Json(name = "Ghost")
      ghost("Ghost"),
      @Json(name = "Gitane")
      gitane("Gitane"),
      @Json(name = "Granville")
      granville("Granville"),
      @Json(name = "Greens")
      greens("Greens"),
      @Json(name = "Gudereit")
      gudereit("Gudereit"),
      @Json(name = "Haibike")
      haibike("Haibike"),
      @Json(name = "Hercules")
      hercules("Hercules"),
      @Json(name = "HnfNicolai")
      hnfNicolai("HnfNicolai"),
      @Json(name = "Isy")
      isy("Isy"),
      @Json(name = "Ibex")
      ibex("Ibex"),
      @Json(name = "Izip")
      izip("Izip"),
      @Json(name = "Kalkhoff")
      kalkhoff("Kalkhoff"),
      @Json(name = "Kayza")
      kayza("Kayza"),
      @Json(name = "Kettler")
      kettler("Kettler"),
      @Json(name = "Koga")
      koga("Koga"),
      @Json(name = "Kona")
      kona("Kona"),
      @Json(name = "Kreidler")
      kreidler("Kreidler"),
      @Json(name = "Ktm")
      ktm("Ktm"),
      @Json(name = "Lapierre")
      lapierre("Lapierre"),
      @Json(name = "Lehmkuhl")
      lehmkuhl("Lehmkuhl"),
      @Json(name = "Lombardo")
      lombardo("Lombardo"),
      @Json(name = "Maxcycles")
      maxcycles("Maxcycles"),
      @Json(name = "Mondraker")
      mondraker("Mondraker"),
      @Json(name = "Morrison")
      morrison("Morrison"),
      @Json(name = "Moustache")
      moustache("Moustache"),
      @Json(name = "Nicolai")
      nicolai("Nicolai"),
      @Json(name = "Norta")
      norta("Norta"),
      @Json(name = "Orbea")
      orbea("Orbea"),
      @Json(name = "Oxford")
      oxford("Oxford"),
      @Json(name = "Pegasus")
      pegasus("Pegasus"),
      @Json(name = "Peugeot")
      peugeot("Peugeot"),
      @Json(name = "PfauTec")
      pfauTec("PfauTec"),
      @Json(name = "Price")
      price("Price"),
      @Json(name = "PriorityBicycles")
      priorityBicycles("PriorityBicycles"),
      @Json(name = "Raleigh")
      raleigh("Raleigh"),
      @Json(name = "RaleighUk")
      raleighUk("RaleighUk"),
      @Json(name = "RieseM\u00fcller")
      rieseMLler("RieseM\u00fcller"),
      @Json(name = "Rixe")
      rixe("Rixe"),
      @Json(name = "Rose")
      rose("Rose"),
      @Json(name = "RuffCycles")
      ruffCycles("RuffCycles"),
      @Json(name = "Schindelhauer")
      schindelhauer("Schindelhauer"),
      @Json(name = "Schwinn")
      schwinn("Schwinn"),
      @Json(name = "Scott")
      scott("Scott"),
      @Json(name = "Simplon")
      simplon("Simplon"),
      @Json(name = "Sparta")
      sparta("Sparta"),
      @Json(name = "Stevens")
      stevens("Stevens"),
      @Json(name = "Surly")
      surly("Surly"),
      @Json(name = "Swype")
      swype("Swype"),
      @Json(name = "Tern")
      tern("Tern"),
      @Json(name = "Thompson")
      thompson("Thompson"),
      @Json(name = "TourDeSuisse")
      tourDeSuisse("TourDeSuisse"),
      @Json(name = "Trek")
      trek("Trek"),
      @Json(name = "TrengaDe")
      trengaDe("TrengaDe"),
      @Json(name = "Trenoli")
      trenoli("Trenoli"),
      @Json(name = "Univega")
      univega("Univega"),
      @Json(name = "UrbanArrow")
      urbanArrow("UrbanArrow"),
      @Json(name = "VeloDeVille")
      veloDeVille("VeloDeVille"),
      @Json(name = "Victoria")
      victoria("Victoria"),
      @Json(name = "Whistle")
      whistle("Whistle"),
      @Json(name = "Whyte")
      whyte("Whyte"),
      @Json(name = "Winora")
      winora("Winora"),
      @Json(name = "Xtracycle")
      xtracycle("Xtracycle"),
      @Json(name = "Yuba")
      yuba("Yuba"),
      @Json(name = "Zemo")
      zemo("Zemo");

      @NotNull
      private final String value;
      private static final Asset.BicycleBrand[] $VALUES = $values();

      BicycleBrand(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.BicycleBrand[] $values() {
         return new Asset.BicycleBrand[]{
            apache,
            atala,
            avanti,
            batavus,
            benno,
            bergamont,
            bergstrom,
            bianchi,
            bionicon,
            breezer,
            brennabor,
            bulls,
            butchersBicycles,
            cannondale,
            canyon,
            carqon,
            carver,
            centurion,
            civia,
            conway,
            corratec,
            crescent,
            cresta,
            cube,
            diamant,
            dutchId,
            eBike,
            ebikeManufaktur,
            electra,
            excelsior,
            falter,
            felt,
            flyer,
            focus,
            fuji,
            gazelle,
            gepida,
            ghost,
            gitane,
            granville,
            greens,
            gudereit,
            haibike,
            hercules,
            hnfNicolai,
            isy,
            ibex,
            izip,
            kalkhoff,
            kayza,
            kettler,
            koga,
            kona,
            kreidler,
            ktm,
            lapierre,
            lehmkuhl,
            lombardo,
            maxcycles,
            mondraker,
            morrison,
            moustache,
            nicolai,
            norta,
            orbea,
            oxford,
            pegasus,
            peugeot,
            pfauTec,
            price,
            priorityBicycles,
            raleigh,
            raleighUk,
            rieseMLler,
            rixe,
            rose,
            ruffCycles,
            schindelhauer,
            schwinn,
            scott,
            simplon,
            sparta,
            stevens,
            surly,
            swype,
            tern,
            thompson,
            tourDeSuisse,
            trek,
            trengaDe,
            trenoli,
            univega,
            urbanArrow,
            veloDeVille,
            victoria,
            whistle,
            whyte,
            winora,
            xtracycle,
            yuba,
            zemo
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$DigitalAssetStatus;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "on",
            "off",
            "warning",
            "error",
            "bdp-service-case-SP-client"
      }
   )
   public enum DigitalAssetStatus {
      @Json(name = "On")
      on("On"),
      @Json(name = "Off")
      off("Off"),
      @Json(name = "Warning")
      warning("Warning"),
      @Json(name = "Error")
      error("Error");

      @NotNull
      private final String value;
      private static final Asset.DigitalAssetStatus[] $VALUES = $values();

      DigitalAssetStatus(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.DigitalAssetStatus[] $values() {
         return new Asset.DigitalAssetStatus[]{on, off, warning, error};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$EbikeClass;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "cargo",
            "city",
            "cross",
            "mtb",
            "sPedelec",
            "trekking",
            "bdp-service-case-SP-client"
      }
   )
   public enum EbikeClass {
      @Json(name = "Cargo")
      cargo("Cargo"),
      @Json(name = "City")
      city("City"),
      @Json(name = "Cross")
      cross("Cross"),
      @Json(name = "Mtb")
      mtb("Mtb"),
      @Json(name = "SPedelec")
      sPedelec("SPedelec"),
      @Json(name = "Trekking")
      trekking("Trekking");

      @NotNull
      private final String value;
      private static final Asset.EbikeClass[] $VALUES = $values();

      EbikeClass(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.EbikeClass[] $values() {
         return new Asset.EbikeClass[]{cargo, city, cross, mtb, sPedelec, trekking};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ExtendedStatus;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "replaced",
            "scraped",
            "leaveOnExternalSide",
            "rejected",
            "bdp-service-case-SP-client"
      }
   )
   public enum ExtendedStatus {
      @Json(name = "Replaced")
      replaced("Replaced"),
      @Json(name = "Scraped")
      scraped("Scraped"),
      @Json(name = "LeaveOnExternalSide")
      leaveOnExternalSide("LeaveOnExternalSide"),
      @Json(name = "Rejected")
      rejected("Rejected");

      @NotNull
      private final String value;
      private static final Asset.ExtendedStatus[] $VALUES = $values();

      ExtendedStatus(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.ExtendedStatus[] $values() {
         return new Asset.ExtendedStatus[]{replaced, scraped, leaveOnExternalSide, rejected};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$ProductFamily;",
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
   public enum ProductFamily {
      @Json(name = "None")
      none("None");

      @NotNull
      private final String value;
      private static final Asset.ProductFamily[] $VALUES = $values();

      ProductFamily(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.ProductFamily[] $values() {
         return new Asset.ProductFamily[]{none};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$Status;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "registered",
            "appraised",
            "bdp-service-case-SP-client"
      }
   )
   public enum Status {
      @Json(name = "Registered")
      registered("Registered"),
      @Json(name = "Appraised")
      appraised("Appraised");

      @NotNull
      private final String value;
      private static final Asset.Status[] $VALUES = $values();

      Status(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.Status[] $values() {
         return new Asset.Status[]{registered, appraised};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$StatusReason;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "online",
            "paused",
            "standby",
            "offline",
            "notReady",
            "off",
            "bdp-service-case-SP-client"
      }
   )
   public enum StatusReason {
      @Json(name = "Online")
      online("Online"),
      @Json(name = "Paused")
      paused("Paused"),
      @Json(name = "Standby")
      standby("Standby"),
      @Json(name = "Offline")
      offline("Offline"),
      @Json(name = "Not Ready")
      notReady("Not Ready"),
      @Json(name = "Off")
      off("Off");

      @NotNull
      private final String value;
      private static final Asset.StatusReason[] $VALUES = $values();

      StatusReason(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.StatusReason[] $values() {
         return new Asset.StatusReason[]{online, paused, standby, offline, notReady, off};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyStatus;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "inWarranty",
            "goodwill100",
            "discountedSale50",
            "discountedSale25",
            "productReject",
            "bdp-service-case-SP-client"
      }
   )
   public enum WarrantyStatus {
      @Json(name = "InWarranty")
      inWarranty("InWarranty"),
      @Json(name = "Goodwill100")
      goodwill100("Goodwill100"),
      @Json(name = "DiscountedSale50")
      discountedSale50("DiscountedSale50"),
      @Json(name = "DiscountedSale25")
      discountedSale25("DiscountedSale25"),
      @Json(name = "ProductReject")
      productReject("ProductReject");

      @NotNull
      private final String value;
      private static final Asset.WarrantyStatus[] $VALUES = $values();

      WarrantyStatus(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.WarrantyStatus[] $values() {
         return new Asset.WarrantyStatus[]{inWarranty, goodwill100, discountedSale50, discountedSale25, productReject};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Asset$WarrantyTerms;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "standardTerms",
            "oeExtendedWarranty",
            "bdp-service-case-SP-client"
      }
   )
   public enum WarrantyTerms {
      @Json(name = "StandardTerms")
      standardTerms("StandardTerms"),
      @Json(name = "OeExtendedWarranty")
      oeExtendedWarranty("OeExtendedWarranty");

      @NotNull
      private final String value;
      private static final Asset.WarrantyTerms[] $VALUES = $values();

      WarrantyTerms(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Asset.WarrantyTerms[] $values() {
         return new Asset.WarrantyTerms[]{standardTerms, oeExtendedWarranty};
      }
   }
}
