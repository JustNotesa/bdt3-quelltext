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
   d1 = "\u0000\u00a7\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0003\b\u00d8\u0001\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001: \u00d0\u0002\u00d1\u0002\u00d2\u0002\u00d3\u0002\u00d4\u0002\u00d5\u0002\u00d6\u0002\u00d7\u0002\u00d8\u0002\u00d9\u0002\u00da\u0002\u00db\u0002\u00dc\u0002\u00dd\u0002\u00de\u0002\u00df\u0002B\u0085\t\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010%\u0012\n\b\u0003\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0003\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00100\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00101\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00102\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00103\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00104\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00108\u001a\u0004\u0018\u000109\u0012\n\b\u0003\u0010:\u001a\u0004\u0018\u00010;\u0012\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010=\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010>\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010?\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010@\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010A\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010B\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010C\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010D\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010E\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010F\u001a\u0004\u0018\u00010;\u0012\n\b\u0003\u0010G\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010I\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010J\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010K\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010L\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010M\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010N\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010O\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010P\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010Q\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010R\u001a\u0004\u0018\u00010S\u0012\n\b\u0003\u0010T\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010U\u001a\u0004\u0018\u00010V\u0012\n\b\u0003\u0010W\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010Y\u001a\u0004\u0018\u00010Z\u0012\n\b\u0003\u0010[\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\\\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010]\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010^\u001a\u0004\u0018\u00010_\u0012\n\b\u0003\u0010`\u001a\u0004\u0018\u00010a\u0012\n\b\u0003\u0010b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010c\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010e\u001a\u0004\u0018\u00010f\u0012\n\b\u0003\u0010g\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010h\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010i\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010j\u001a\u0004\u0018\u00010;\u0012\n\b\u0003\u0010k\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010l\u001a\u0004\u0018\u00010m\u0012\n\b\u0003\u0010n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010o\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010p\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010q\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010s\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010t\u001a\u0004\u0018\u00010u\u00a2\u0006\u0002\u0010vJ\f\u0010\u00e9\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ea\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00eb\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ec\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ed\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ee\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ef\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f0\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f1\u0001\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003J\f\u0010\u00f2\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\u0012\u0010\u00f3\u0001\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003\u00a2\u0006\u0003\u0010\u00b8\u0001J\u0012\u0010\u00f4\u0001\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\u0012\u0010\u00f5\u0001\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003\u00a2\u0006\u0003\u0010\u00b8\u0001J\f\u0010\u00f6\u0001\u001a\u0004\u0018\u00010\u001dH\u00c6\u0003J\f\u0010\u00f7\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f8\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f9\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00fa\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00fb\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00fc\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00fd\u0001\u001a\u0004\u0018\u00010%H\u00c6\u0003J\f\u0010\u00fe\u0001\u001a\u0004\u0018\u00010'H\u00c6\u0003J\f\u0010\u00ff\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0012\u0010\u0080\u0002\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003\u00a2\u0006\u0003\u0010\u00b8\u0001J\u0012\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003\u00a2\u0006\u0003\u0010\u00b8\u0001J\f\u0010\u0082\u0002\u001a\u0004\u0018\u00010+H\u00c6\u0003J\f\u0010\u0083\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0084\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0089\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008c\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008d\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008e\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008f\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0090\u0002\u001a\u0004\u0018\u000109H\u00c6\u0003J\f\u0010\u0091\u0002\u001a\u0004\u0018\u00010;H\u00c6\u0003J\f\u0010\u0092\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0093\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0012\u0010\u0094\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\u0012\u0010\u0095\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\u0012\u0010\u0096\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\u0012\u0010\u0097\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\f\u0010\u0098\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0099\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009a\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009d\u0002\u001a\u0004\u0018\u00010;H\u00c6\u0003J\f\u0010\u009e\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009f\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a0\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a1\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a2\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a3\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a4\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0012\u0010\u00a5\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\f\u0010\u00a6\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a7\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a8\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a9\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00aa\u0002\u001a\u0004\u0018\u00010SH\u00c6\u0003J\f\u0010\u00ab\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ac\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ad\u0002\u001a\u0004\u0018\u00010VH\u00c6\u0003J\f\u0010\u00ae\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00af\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b0\u0002\u001a\u0004\u0018\u00010ZH\u00c6\u0003J\f\u0010\u00b1\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b2\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b3\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00b4\u0002\u001a\u0004\u0018\u00010_H\u00c6\u0003J\f\u0010\u00b5\u0002\u001a\u0004\u0018\u00010aH\u00c6\u0003J\f\u0010\u00b6\u0002\u001a\u0004\u0018\u00010\fH\u00c6\u0003J\u0012\u0010\u00b7\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\u0012\u0010\u00b8\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\u0012\u0010\u00b9\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\f\u0010\u00ba\u0002\u001a\u0004\u0018\u00010fH\u00c6\u0003J\f\u0010\u00bb\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00bc\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00bd\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00be\u0002\u001a\u0004\u0018\u00010;H\u00c6\u0003J\u0012\u0010\u00bf\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\f\u0010\u00c0\u0002\u001a\u0004\u0018\u00010mH\u00c6\u0003J\f\u0010\u00c1\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c2\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0012\u0010\u00c3\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0003\u0010\u0080\u0001J\f\u0010\u00c4\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c5\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c6\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c7\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00c8\u0002\u001a\u0004\u0018\u00010uH\u00c6\u0003J\u0090\t\u0010\u00c9\u0002\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0003\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00101\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00102\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00103\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00104\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00108\u001a\u0004\u0018\u0001092\n\b\u0003\u0010:\u001a\u0004\u0018\u00010;2\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010=\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010>\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010?\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010@\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010A\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010B\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010C\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010D\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010E\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010F\u001a\u0004\u0018\u00010;2\n\b\u0003\u0010G\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010I\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010J\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010K\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010L\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010M\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010N\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010O\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010P\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010Q\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010R\u001a\u0004\u0018\u00010S2\n\b\u0003\u0010T\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010U\u001a\u0004\u0018\u00010V2\n\b\u0003\u0010W\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010Y\u001a\u0004\u0018\u00010Z2\n\b\u0003\u0010[\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\\\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010]\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010^\u001a\u0004\u0018\u00010_2\n\b\u0003\u0010`\u001a\u0004\u0018\u00010a2\n\b\u0003\u0010b\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010c\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010d\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010e\u001a\u0004\u0018\u00010f2\n\b\u0003\u0010g\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010h\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010i\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010j\u001a\u0004\u0018\u00010;2\n\b\u0003\u0010k\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010l\u001a\u0004\u0018\u00010m2\n\b\u0003\u0010n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010o\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010p\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010q\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010s\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010t\u001a\u0004\u0018\u00010uH\u00c6\u0001\u00a2\u0006\u0003\u0010\u00ca\u0002J\u0015\u0010\u00cb\u0002\u001a\u00020\u00052\t\u0010\u00cc\u0002\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u000b\u0010\u00cd\u0002\u001a\u00030\u00ce\u0002H\u00d6\u0001J\n\u0010\u00cf\u0002\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bw\u0010xR\u0013\u0010\\\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\by\u0010xR\u0013\u0010j\u001a\u0004\u0018\u00010;\u00a2\u0006\b\n\u0000\u001a\u0004\bz\u0010{R\u0013\u00107\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b|\u0010xR\u0013\u00102\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b}\u0010xR\u0013\u0010:\u001a\u0004\u0018\u00010;\u00a2\u0006\b\n\u0000\u001a\u0004\b~\u0010{R\u0017\u0010k\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\f\n\u0003\u0010\u0081\u0001\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0014\u0010]\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010xR\u0015\u0010^\u001a\u0004\u0018\u00010_\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0015\u0010l\u001a\u0004\u0018\u00010m\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0015\u0010`\u001a\u0004\u0018\u00010a\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0014\u0010B\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0089\u0001\u0010xR\u0014\u0010A\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010xR\u0018\u0010b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\r\n\u0003\u0010\u0081\u0001\u001a\u0006\b\u008b\u0001\u0010\u0080\u0001R\u0014\u00106\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010xR\u0014\u0010<\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010xR\u0018\u0010@\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\r\n\u0003\u0010\u0081\u0001\u001a\u0006\b\u008e\u0001\u0010\u0080\u0001R\u0014\u0010n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010xR\u0014\u00104\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010xR\u0014\u0010L\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010xR\u0014\u0010K\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0092\u0001\u0010xR\u0018\u0010c\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\r\n\u0003\u0010\u0081\u0001\u001a\u0006\b\u0093\u0001\u0010\u0080\u0001R\u0014\u0010Q\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010xR\u0014\u0010.\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010xR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010xR\u0015\u0010R\u001a\u0004\u0018\u00010S\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0014\u0010T\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010xR\u0018\u0010>\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\r\n\u0003\u0010\u0081\u0001\u001a\u0006\b\u009a\u0001\u0010\u0080\u0001R\u0018\u0010?\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\r\n\u0003\u0010\u0081\u0001\u001a\u0006\b\u009b\u0001\u0010\u0080\u0001R\u0018\u0010d\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\r\n\u0003\u0010\u0081\u0001\u001a\u0006\b\u009c\u0001\u0010\u0080\u0001R\u0014\u00100\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010xR\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010xR\u0017\u0010o\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\f\n\u0003\u0010\u0081\u0001\u001a\u0005\bo\u0010\u0080\u0001R\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\f\n\u0003\u0010\u0081\u0001\u001a\u0005\b\u0004\u0010\u0080\u0001R\u0017\u0010M\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\f\n\u0003\u0010\u0081\u0001\u001a\u0005\bM\u0010\u0080\u0001R\u0017\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\f\n\u0003\u0010\u0081\u0001\u001a\u0005\b\b\u0010\u0080\u0001R\u0014\u0010O\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010xR\u0014\u0010P\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a0\u0001\u0010xR\u0015\u0010e\u001a\u0004\u0018\u00010f\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00a1\u0001\u0010\u00a2\u0001R\u0015\u0010U\u001a\u0004\u0018\u00010V\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00a3\u0001\u0010\u00a4\u0001R\u0014\u0010F\u001a\u0004\u0018\u00010;\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a5\u0001\u0010{R\u0014\u0010G\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a6\u0001\u0010xR\u0014\u0010H\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a7\u0001\u0010xR\u0014\u0010p\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a8\u0001\u0010xR\u0014\u0010D\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a9\u0001\u0010xR\u0014\u0010C\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00aa\u0001\u0010xR\u0014\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ab\u0001\u0010xR\u0014\u0010J\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ac\u0001\u0010xR\u0014\u0010I\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u0010xR\u0015\u00108\u001a\u0004\u0018\u000109\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00ae\u0001\u0010\u00af\u0001R\u0014\u0010,\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b0\u0001\u0010xR\u0014\u0010 \u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b1\u0001\u0010xR\u0014\u0010#\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b2\u0001\u0010xR\u0015\u0010&\u001a\u0004\u0018\u00010'\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00b3\u0001\u0010\u00b4\u0001R\u0015\u0010*\u001a\u0004\u0018\u00010+\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00b5\u0001\u0010\u00b6\u0001R\u0018\u0010(\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\r\n\u0003\u0010\u00b9\u0001\u001a\u0006\b\u00b7\u0001\u0010\u00b8\u0001R\u0018\u0010)\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\r\n\u0003\u0010\u00b9\u0001\u001a\u0006\b\u00ba\u0001\u0010\u00b8\u0001R\u0014\u0010\"\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bb\u0001\u0010xR\u0014\u0010!\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bc\u0001\u0010xR\u0015\u0010$\u001a\u0004\u0018\u00010%\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00bd\u0001\u0010\u00be\u0001R\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bf\u0001\u0010xR\u0014\u0010W\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c0\u0001\u0010xR\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c1\u0001\u0010xR\u0014\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c2\u0001\u0010xR\u0014\u0010/\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c3\u0001\u0010xR\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c4\u0001\u0010xR\u0014\u0010X\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c5\u0001\u0010xR\u0014\u0010g\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c6\u0001\u0010xR\u0014\u0010h\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c7\u0001\u0010xR\u0014\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c8\u0001\u0010xR\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c9\u0001\u0010xR\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ca\u0001\u0010xR\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00cb\u0001\u0010\u00cc\u0001R\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00cd\u0001\u0010\u00ce\u0001R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\r\n\u0003\u0010\u00b9\u0001\u001a\u0006\b\u00cf\u0001\u0010\u00b8\u0001R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\r\n\u0003\u0010\u00b9\u0001\u001a\u0006\b\u00d0\u0001\u0010\u00b8\u0001R\u0014\u00101\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d1\u0001\u0010xR\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d2\u0001\u0010xR\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d3\u0001\u0010xR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00d4\u0001\u0010\u00d5\u0001R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d6\u0001\u0010xR\u0014\u0010=\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d7\u0001\u0010xR\u0014\u0010-\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d8\u0001\u0010xR\u0014\u0010N\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d9\u0001\u0010xR\u0014\u0010q\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00da\u0001\u0010xR\u0015\u0010Y\u001a\u0004\u0018\u00010Z\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00db\u0001\u0010\u00dc\u0001R\u0014\u0010s\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00dd\u0001\u0010xR\u0014\u0010r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00de\u0001\u0010xR\u0015\u0010t\u001a\u0004\u0018\u00010u\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00df\u0001\u0010\u00e0\u0001R\u0014\u00103\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e1\u0001\u0010xR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00e2\u0001\u0010\u00e3\u0001R\u0014\u0010i\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e4\u0001\u0010xR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e5\u0001\u0010xR\u0014\u0010E\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e6\u0001\u0010xR\u0014\u0010[\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e7\u0001\u0010xR\u0014\u00105\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e8\u0001\u0010x\u00a8\u0006\u00e0\u0002",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact;",
         "",
         "id",
         "",
         "isDeleted",
         "",
         "masterRecordId",
         "accountId",
         "isPersonAccount",
         "lastName",
         "firstName",
         "salutation",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Salutation;",
         "middleName",
         "suffix",
         "name",
         "otherStreet",
         "otherCity",
         "otherState",
         "otherPostalCode",
         "otherCountry",
         "otherStateCode",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherStateCode;",
         "otherCountryCode",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherCountryCode;",
         "otherLatitude",
         "",
         "otherLongitude",
         "otherGeocodeAccuracy",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherGeocodeAccuracy;",
         "otherAddress",
         "mailingStreet",
         "mailingCity",
         "mailingState",
         "mailingPostalCode",
         "mailingCountry",
         "mailingStateCode",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingStateCode;",
         "mailingCountryCode",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingCountryCode;",
         "mailingLatitude",
         "mailingLongitude",
         "mailingGeocodeAccuracy",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingGeocodeAccuracy;",
         "mailingAddress",
         "phone",
         "fax",
         "mobilePhone",
         "homePhone",
         "otherPhone",
         "assistantPhone",
         "reportsToId",
         "email",
         "title",
         "department",
         "assistantName",
         "leadSource",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$LeadSource;",
         "birthdate",
         "Ljava/time/LocalDate;",
         "description",
         "ownerId",
         "hasOptedOutOfEmail",
         "hasOptedOutOfFax",
         "doNotCall",
         "createdDate",
         "createdById",
         "lastModifiedDate",
         "lastModifiedById",
         "systemModstamp",
         "lastActivityDate",
         "lastCURequestDate",
         "lastCUUpdateDate",
         "lastViewedDate",
         "lastReferencedDate",
         "emailBouncedReason",
         "emailBouncedDate",
         "isEmailBounced",
         "photoUrl",
         "jigsaw",
         "jigsawContactId",
         "extId",
         "gender",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Gender;",
         "globalBoschIdEmail",
         "language",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Language;",
         "mainBikeDealer",
         "nameDuplicateSelection",
         "portalRoles",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$PortalRoles;",
         "termsAndConditionsAcceptedOn",
         "accountShippingAddress",
         "ciamFederationId",
         "contactConsumerSource",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactConsumerSource;",
         "contactType",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactType;",
         "dealerPortalAdmin",
         "emailNewsletter",
         "hasWebBasedTraining",
         "jobTitle",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$JobTitle;",
         "newsletterChangedOn",
         "obcTransmissionDate",
         "servicePartnerAccountNumber",
         "anonymizeDate",
         "checkPortalUser",
         "contactStatus",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactStatus;",
         "dynamicsContactId",
         "isAnonymized",
         "lastLogin",
         "portalIdmRole",
         "portalUserError",
         "portalUser",
         "reasonForInactivity",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ReasonForInactivity;",
         "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Salutation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherStateCode;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherCountryCode;Ljava/lang/Double;Ljava/lang/Double;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherGeocodeAccuracy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingStateCode;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingCountryCode;Ljava/lang/Double;Ljava/lang/Double;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingGeocodeAccuracy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$LeadSource;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Gender;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Language;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$PortalRoles;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactConsumerSource;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactType;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$JobTitle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactStatus;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ReasonForInactivity;)V",
         "getAccountId",
         "()Ljava/lang/String;",
         "getAccountShippingAddress",
         "getAnonymizeDate",
         "()Ljava/time/LocalDate;",
         "getAssistantName",
         "getAssistantPhone",
         "getBirthdate",
         "getCheckPortalUser",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getCiamFederationId",
         "getContactConsumerSource",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactConsumerSource;",
         "getContactStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactStatus;",
         "getContactType",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactType;",
         "getCreatedById",
         "getCreatedDate",
         "getDealerPortalAdmin",
         "getDepartment",
         "getDescription",
         "getDoNotCall",
         "getDynamicsContactId",
         "getEmail",
         "getEmailBouncedDate",
         "getEmailBouncedReason",
         "getEmailNewsletter",
         "getExtId",
         "getFax",
         "getFirstName",
         "getGender",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Gender;",
         "getGlobalBoschIdEmail",
         "getHasOptedOutOfEmail",
         "getHasOptedOutOfFax",
         "getHasWebBasedTraining",
         "getHomePhone",
         "getId",
         "getJigsaw",
         "getJigsawContactId",
         "getJobTitle",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$JobTitle;",
         "getLanguage",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Language;",
         "getLastActivityDate",
         "getLastCURequestDate",
         "getLastCUUpdateDate",
         "getLastLogin",
         "getLastModifiedById",
         "getLastModifiedDate",
         "getLastName",
         "getLastReferencedDate",
         "getLastViewedDate",
         "getLeadSource",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$LeadSource;",
         "getMailingAddress",
         "getMailingCity",
         "getMailingCountry",
         "getMailingCountryCode",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingCountryCode;",
         "getMailingGeocodeAccuracy",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingGeocodeAccuracy;",
         "getMailingLatitude",
         "()Ljava/lang/Double;",
         "Ljava/lang/Double;",
         "getMailingLongitude",
         "getMailingPostalCode",
         "getMailingState",
         "getMailingStateCode",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingStateCode;",
         "getMailingStreet",
         "getMainBikeDealer",
         "getMasterRecordId",
         "getMiddleName",
         "getMobilePhone",
         "getName",
         "getNameDuplicateSelection",
         "getNewsletterChangedOn",
         "getObcTransmissionDate",
         "getOtherAddress",
         "getOtherCity",
         "getOtherCountry",
         "getOtherCountryCode",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherCountryCode;",
         "getOtherGeocodeAccuracy",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherGeocodeAccuracy;",
         "getOtherLatitude",
         "getOtherLongitude",
         "getOtherPhone",
         "getOtherPostalCode",
         "getOtherState",
         "getOtherStateCode",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherStateCode;",
         "getOtherStreet",
         "getOwnerId",
         "getPhone",
         "getPhotoUrl",
         "getPortalIdmRole",
         "getPortalRoles",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$PortalRoles;",
         "getPortalUser",
         "getPortalUserError",
         "getReasonForInactivity",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ReasonForInactivity;",
         "getReportsToId",
         "getSalutation",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Salutation;",
         "getServicePartnerAccountNumber",
         "getSuffix",
         "getSystemModstamp",
         "getTermsAndConditionsAcceptedOn",
         "getTitle",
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
         "component76",
         "component77",
         "component78",
         "component79",
         "component8",
         "component80",
         "component81",
         "component82",
         "component83",
         "component84",
         "component85",
         "component86",
         "component87",
         "component88",
         "component89",
         "component9",
         "component90",
         "component91",
         "component92",
         "component93",
         "component94",
         "component95",
         "component96",
         "copy",
         "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Salutation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherStateCode;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherCountryCode;Ljava/lang/Double;Ljava/lang/Double;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherGeocodeAccuracy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingStateCode;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingCountryCode;Ljava/lang/Double;Ljava/lang/Double;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingGeocodeAccuracy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$LeadSource;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Gender;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Language;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$PortalRoles;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactConsumerSource;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactType;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$JobTitle;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactStatus;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ReasonForInactivity;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "ContactConsumerSource",
         "ContactStatus",
         "ContactType",
         "Gender",
         "JobTitle",
         "Language",
         "LeadSource",
         "MailingCountryCode",
         "MailingGeocodeAccuracy",
         "MailingStateCode",
         "OtherCountryCode",
         "OtherGeocodeAccuracy",
         "OtherStateCode",
         "PortalRoles",
         "ReasonForInactivity",
         "Salutation",
         "bdp-service-case-SP-client"
   }
)
public final class Contact {
   @Nullable
   private final String id;
   @Nullable
   private final Boolean isDeleted;
   @Nullable
   private final String masterRecordId;
   @Nullable
   private final String accountId;
   @Nullable
   private final Boolean isPersonAccount;
   @Nullable
   private final String lastName;
   @Nullable
   private final String firstName;
   @Nullable
   private final Contact.Salutation salutation;
   @Nullable
   private final String middleName;
   @Nullable
   private final String suffix;
   @Nullable
   private final String name;
   @Nullable
   private final String otherStreet;
   @Nullable
   private final String otherCity;
   @Nullable
   private final String otherState;
   @Nullable
   private final String otherPostalCode;
   @Nullable
   private final String otherCountry;
   @Nullable
   private final Contact.OtherStateCode otherStateCode;
   @Nullable
   private final Contact.OtherCountryCode otherCountryCode;
   @Nullable
   private final Double otherLatitude;
   @Nullable
   private final Double otherLongitude;
   @Nullable
   private final Contact.OtherGeocodeAccuracy otherGeocodeAccuracy;
   @Nullable
   private final String otherAddress;
   @Nullable
   private final String mailingStreet;
   @Nullable
   private final String mailingCity;
   @Nullable
   private final String mailingState;
   @Nullable
   private final String mailingPostalCode;
   @Nullable
   private final String mailingCountry;
   @Nullable
   private final Contact.MailingStateCode mailingStateCode;
   @Nullable
   private final Contact.MailingCountryCode mailingCountryCode;
   @Nullable
   private final Double mailingLatitude;
   @Nullable
   private final Double mailingLongitude;
   @Nullable
   private final Contact.MailingGeocodeAccuracy mailingGeocodeAccuracy;
   @Nullable
   private final String mailingAddress;
   @Nullable
   private final String phone;
   @Nullable
   private final String fax;
   @Nullable
   private final String mobilePhone;
   @Nullable
   private final String homePhone;
   @Nullable
   private final String otherPhone;
   @Nullable
   private final String assistantPhone;
   @Nullable
   private final String reportsToId;
   @Nullable
   private final String email;
   @Nullable
   private final String title;
   @Nullable
   private final String department;
   @Nullable
   private final String assistantName;
   @Nullable
   private final Contact.LeadSource leadSource;
   @Nullable
   private final LocalDate birthdate;
   @Nullable
   private final String description;
   @Nullable
   private final String ownerId;
   @Nullable
   private final Boolean hasOptedOutOfEmail;
   @Nullable
   private final Boolean hasOptedOutOfFax;
   @Nullable
   private final Boolean doNotCall;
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
   private final LocalDate lastActivityDate;
   @Nullable
   private final String lastCURequestDate;
   @Nullable
   private final String lastCUUpdateDate;
   @Nullable
   private final String lastViewedDate;
   @Nullable
   private final String lastReferencedDate;
   @Nullable
   private final String emailBouncedReason;
   @Nullable
   private final String emailBouncedDate;
   @Nullable
   private final Boolean isEmailBounced;
   @Nullable
   private final String photoUrl;
   @Nullable
   private final String jigsaw;
   @Nullable
   private final String jigsawContactId;
   @Nullable
   private final String extId;
   @Nullable
   private final Contact.Gender gender;
   @Nullable
   private final String globalBoschIdEmail;
   @Nullable
   private final Contact.Language language;
   @Nullable
   private final String mainBikeDealer;
   @Nullable
   private final String nameDuplicateSelection;
   @Nullable
   private final Contact.PortalRoles portalRoles;
   @Nullable
   private final String termsAndConditionsAcceptedOn;
   @Nullable
   private final String accountShippingAddress;
   @Nullable
   private final String ciamFederationId;
   @Nullable
   private final Contact.ContactConsumerSource contactConsumerSource;
   @Nullable
   private final Contact.ContactType contactType;
   @Nullable
   private final Boolean dealerPortalAdmin;
   @Nullable
   private final Boolean emailNewsletter;
   @Nullable
   private final Boolean hasWebBasedTraining;
   @Nullable
   private final Contact.JobTitle jobTitle;
   @Nullable
   private final String newsletterChangedOn;
   @Nullable
   private final String obcTransmissionDate;
   @Nullable
   private final String servicePartnerAccountNumber;
   @Nullable
   private final LocalDate anonymizeDate;
   @Nullable
   private final Boolean checkPortalUser;
   @Nullable
   private final Contact.ContactStatus contactStatus;
   @Nullable
   private final String dynamicsContactId;
   @Nullable
   private final Boolean isAnonymized;
   @Nullable
   private final String lastLogin;
   @Nullable
   private final String portalIdmRole;
   @Nullable
   private final String portalUserError;
   @Nullable
   private final String portalUser;
   @Nullable
   private final Contact.ReasonForInactivity reasonForInactivity;

   public Contact(
      @Json(name = "id") @Nullable String id,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "masterRecordId") @Nullable String masterRecordId,
      @Json(name = "accountId") @Nullable String accountId,
      @Json(name = "isPersonAccount") @Nullable Boolean isPersonAccount,
      @Json(name = "lastName") @Nullable String lastName,
      @Json(name = "firstName") @Nullable String firstName,
      @Json(name = "salutation") @Nullable Contact.Salutation salutation,
      @Json(name = "middleName") @Nullable String middleName,
      @Json(name = "suffix") @Nullable String suffix,
      @Json(name = "name") @Nullable String name,
      @Json(name = "otherStreet") @Nullable String otherStreet,
      @Json(name = "otherCity") @Nullable String otherCity,
      @Json(name = "otherState") @Nullable String otherState,
      @Json(name = "otherPostalCode") @Nullable String otherPostalCode,
      @Json(name = "otherCountry") @Nullable String otherCountry,
      @Json(name = "otherStateCode") @Nullable Contact.OtherStateCode otherStateCode,
      @Json(name = "otherCountryCode") @Nullable Contact.OtherCountryCode otherCountryCode,
      @Json(name = "otherLatitude") @Nullable Double otherLatitude,
      @Json(name = "otherLongitude") @Nullable Double otherLongitude,
      @Json(name = "otherGeocodeAccuracy") @Nullable Contact.OtherGeocodeAccuracy otherGeocodeAccuracy,
      @Json(name = "otherAddress") @Nullable String otherAddress,
      @Json(name = "mailingStreet") @Nullable String mailingStreet,
      @Json(name = "mailingCity") @Nullable String mailingCity,
      @Json(name = "mailingState") @Nullable String mailingState,
      @Json(name = "mailingPostalCode") @Nullable String mailingPostalCode,
      @Json(name = "mailingCountry") @Nullable String mailingCountry,
      @Json(name = "mailingStateCode") @Nullable Contact.MailingStateCode mailingStateCode,
      @Json(name = "mailingCountryCode") @Nullable Contact.MailingCountryCode mailingCountryCode,
      @Json(name = "mailingLatitude") @Nullable Double mailingLatitude,
      @Json(name = "mailingLongitude") @Nullable Double mailingLongitude,
      @Json(name = "mailingGeocodeAccuracy") @Nullable Contact.MailingGeocodeAccuracy mailingGeocodeAccuracy,
      @Json(name = "mailingAddress") @Nullable String mailingAddress,
      @Json(name = "phone") @Nullable String phone,
      @Json(name = "fax") @Nullable String fax,
      @Json(name = "mobilePhone") @Nullable String mobilePhone,
      @Json(name = "homePhone") @Nullable String homePhone,
      @Json(name = "otherPhone") @Nullable String otherPhone,
      @Json(name = "assistantPhone") @Nullable String assistantPhone,
      @Json(name = "reportsToId") @Nullable String reportsToId,
      @Json(name = "email") @Nullable String email,
      @Json(name = "title") @Nullable String title,
      @Json(name = "department") @Nullable String department,
      @Json(name = "assistantName") @Nullable String assistantName,
      @Json(name = "leadSource") @Nullable Contact.LeadSource leadSource,
      @Json(name = "birthdate") @Nullable LocalDate birthdate,
      @Json(name = "description") @Nullable String description,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "hasOptedOutOfEmail") @Nullable Boolean hasOptedOutOfEmail,
      @Json(name = "hasOptedOutOfFax") @Nullable Boolean hasOptedOutOfFax,
      @Json(name = "doNotCall") @Nullable Boolean doNotCall,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "lastActivityDate") @Nullable LocalDate lastActivityDate,
      @Json(name = "lastCURequestDate") @Nullable String lastCURequestDate,
      @Json(name = "lastCUUpdateDate") @Nullable String lastCUUpdateDate,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "emailBouncedReason") @Nullable String emailBouncedReason,
      @Json(name = "emailBouncedDate") @Nullable String emailBouncedDate,
      @Json(name = "isEmailBounced") @Nullable Boolean isEmailBounced,
      @Json(name = "photoUrl") @Nullable String photoUrl,
      @Json(name = "jigsaw") @Nullable String jigsaw,
      @Json(name = "jigsawContactId") @Nullable String jigsawContactId,
      @Json(name = "extId") @Nullable String extId,
      @Json(name = "gender") @Nullable Contact.Gender gender,
      @Json(name = "globalBoschIdEmail") @Nullable String globalBoschIdEmail,
      @Json(name = "language") @Nullable Contact.Language language,
      @Json(name = "mainBikeDealer") @Nullable String mainBikeDealer,
      @Json(name = "nameDuplicateSelection") @Nullable String nameDuplicateSelection,
      @Json(name = "portalRoles") @Nullable Contact.PortalRoles portalRoles,
      @Json(name = "termsAndConditionsAcceptedOn") @Nullable String termsAndConditionsAcceptedOn,
      @Json(name = "accountShippingAddress") @Nullable String accountShippingAddress,
      @Json(name = "ciamFederationId") @Nullable String ciamFederationId,
      @Json(name = "contactConsumerSource") @Nullable Contact.ContactConsumerSource contactConsumerSource,
      @Json(name = "contactType") @Nullable Contact.ContactType contactType,
      @Json(name = "dealerPortalAdmin") @Nullable Boolean dealerPortalAdmin,
      @Json(name = "emailNewsletter") @Nullable Boolean emailNewsletter,
      @Json(name = "hasWebBasedTraining") @Nullable Boolean hasWebBasedTraining,
      @Json(name = "jobTitle") @Nullable Contact.JobTitle jobTitle,
      @Json(name = "newsletterChangedOn") @Nullable String newsletterChangedOn,
      @Json(name = "obcTransmissionDate") @Nullable String obcTransmissionDate,
      @Json(name = "servicePartnerAccountNumber") @Nullable String servicePartnerAccountNumber,
      @Json(name = "anonymizeDate") @Nullable LocalDate anonymizeDate,
      @Json(name = "checkPortalUser") @Nullable Boolean checkPortalUser,
      @Json(name = "contactStatus") @Nullable Contact.ContactStatus contactStatus,
      @Json(name = "dynamicsContactId") @Nullable String dynamicsContactId,
      @Json(name = "isAnonymized") @Nullable Boolean isAnonymized,
      @Json(name = "lastLogin") @Nullable String lastLogin,
      @Json(name = "portalIdmRole") @Nullable String portalIdmRole,
      @Json(name = "portalUserError") @Nullable String portalUserError,
      @Json(name = "portalUser") @Nullable String portalUser,
      @Json(name = "reasonForInactivity") @Nullable Contact.ReasonForInactivity reasonForInactivity
   ) {
      this.id = id;
      this.isDeleted = isDeleted;
      this.masterRecordId = masterRecordId;
      this.accountId = accountId;
      this.isPersonAccount = isPersonAccount;
      this.lastName = lastName;
      this.firstName = firstName;
      this.salutation = salutation;
      this.middleName = middleName;
      this.suffix = suffix;
      this.name = name;
      this.otherStreet = otherStreet;
      this.otherCity = otherCity;
      this.otherState = otherState;
      this.otherPostalCode = otherPostalCode;
      this.otherCountry = otherCountry;
      this.otherStateCode = otherStateCode;
      this.otherCountryCode = otherCountryCode;
      this.otherLatitude = otherLatitude;
      this.otherLongitude = otherLongitude;
      this.otherGeocodeAccuracy = otherGeocodeAccuracy;
      this.otherAddress = otherAddress;
      this.mailingStreet = mailingStreet;
      this.mailingCity = mailingCity;
      this.mailingState = mailingState;
      this.mailingPostalCode = mailingPostalCode;
      this.mailingCountry = mailingCountry;
      this.mailingStateCode = mailingStateCode;
      this.mailingCountryCode = mailingCountryCode;
      this.mailingLatitude = mailingLatitude;
      this.mailingLongitude = mailingLongitude;
      this.mailingGeocodeAccuracy = mailingGeocodeAccuracy;
      this.mailingAddress = mailingAddress;
      this.phone = phone;
      this.fax = fax;
      this.mobilePhone = mobilePhone;
      this.homePhone = homePhone;
      this.otherPhone = otherPhone;
      this.assistantPhone = assistantPhone;
      this.reportsToId = reportsToId;
      this.email = email;
      this.title = title;
      this.department = department;
      this.assistantName = assistantName;
      this.leadSource = leadSource;
      this.birthdate = birthdate;
      this.description = description;
      this.ownerId = ownerId;
      this.hasOptedOutOfEmail = hasOptedOutOfEmail;
      this.hasOptedOutOfFax = hasOptedOutOfFax;
      this.doNotCall = doNotCall;
      this.createdDate = createdDate;
      this.createdById = createdById;
      this.lastModifiedDate = lastModifiedDate;
      this.lastModifiedById = lastModifiedById;
      this.systemModstamp = systemModstamp;
      this.lastActivityDate = lastActivityDate;
      this.lastCURequestDate = lastCURequestDate;
      this.lastCUUpdateDate = lastCUUpdateDate;
      this.lastViewedDate = lastViewedDate;
      this.lastReferencedDate = lastReferencedDate;
      this.emailBouncedReason = emailBouncedReason;
      this.emailBouncedDate = emailBouncedDate;
      this.isEmailBounced = isEmailBounced;
      this.photoUrl = photoUrl;
      this.jigsaw = jigsaw;
      this.jigsawContactId = jigsawContactId;
      this.extId = extId;
      this.gender = gender;
      this.globalBoschIdEmail = globalBoschIdEmail;
      this.language = language;
      this.mainBikeDealer = mainBikeDealer;
      this.nameDuplicateSelection = nameDuplicateSelection;
      this.portalRoles = portalRoles;
      this.termsAndConditionsAcceptedOn = termsAndConditionsAcceptedOn;
      this.accountShippingAddress = accountShippingAddress;
      this.ciamFederationId = ciamFederationId;
      this.contactConsumerSource = contactConsumerSource;
      this.contactType = contactType;
      this.dealerPortalAdmin = dealerPortalAdmin;
      this.emailNewsletter = emailNewsletter;
      this.hasWebBasedTraining = hasWebBasedTraining;
      this.jobTitle = jobTitle;
      this.newsletterChangedOn = newsletterChangedOn;
      this.obcTransmissionDate = obcTransmissionDate;
      this.servicePartnerAccountNumber = servicePartnerAccountNumber;
      this.anonymizeDate = anonymizeDate;
      this.checkPortalUser = checkPortalUser;
      this.contactStatus = contactStatus;
      this.dynamicsContactId = dynamicsContactId;
      this.isAnonymized = isAnonymized;
      this.lastLogin = lastLogin;
      this.portalIdmRole = portalIdmRole;
      this.portalUserError = portalUserError;
      this.portalUser = portalUser;
      this.reasonForInactivity = reasonForInactivity;
   }

   public Contact(
      String var1,
      Boolean var2,
      String var3,
      String var4,
      Boolean var5,
      String var6,
      String var7,
      Contact.Salutation var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      String var14,
      String var15,
      String var16,
      Contact.OtherStateCode var17,
      Contact.OtherCountryCode var18,
      Double var19,
      Double var20,
      Contact.OtherGeocodeAccuracy var21,
      String var22,
      String var23,
      String var24,
      String var25,
      String var26,
      String var27,
      Contact.MailingStateCode var28,
      Contact.MailingCountryCode var29,
      Double var30,
      Double var31,
      Contact.MailingGeocodeAccuracy var32,
      String var33,
      String var34,
      String var35,
      String var36,
      String var37,
      String var38,
      String var39,
      String var40,
      String var41,
      String var42,
      String var43,
      String var44,
      Contact.LeadSource var45,
      LocalDate var46,
      String var47,
      String var48,
      Boolean var49,
      Boolean var50,
      Boolean var51,
      String var52,
      String var53,
      String var54,
      String var55,
      String var56,
      LocalDate var57,
      String var58,
      String var59,
      String var60,
      String var61,
      String var62,
      String var63,
      Boolean var64,
      String var65,
      String var66,
      String var67,
      String var68,
      Contact.Gender var69,
      String var70,
      Contact.Language var71,
      String var72,
      String var73,
      Contact.PortalRoles var74,
      String var75,
      String var76,
      String var77,
      Contact.ContactConsumerSource var78,
      Contact.ContactType var79,
      Boolean var80,
      Boolean var81,
      Boolean var82,
      Contact.JobTitle var83,
      String var84,
      String var85,
      String var86,
      LocalDate var87,
      Boolean var88,
      Contact.ContactStatus var89,
      String var90,
      Boolean var91,
      String var92,
      String var93,
      String var94,
      String var95,
      Contact.ReasonForInactivity var96,
      int var97,
      int var98,
      int var99,
      DefaultConstructorMarker var100
   ) {
      if ((var97 & 1) != 0) {
         var1 = null;
      }

      if ((var97 & 2) != 0) {
         var2 = null;
      }

      if ((var97 & 4) != 0) {
         var3 = null;
      }

      if ((var97 & 8) != 0) {
         var4 = null;
      }

      if ((var97 & 16) != 0) {
         var5 = null;
      }

      if ((var97 & 32) != 0) {
         var6 = null;
      }

      if ((var97 & 64) != 0) {
         var7 = null;
      }

      if ((var97 & 128) != 0) {
         var8 = null;
      }

      if ((var97 & 256) != 0) {
         var9 = null;
      }

      if ((var97 & 512) != 0) {
         var10 = null;
      }

      if ((var97 & 1024) != 0) {
         var11 = null;
      }

      if ((var97 & 2048) != 0) {
         var12 = null;
      }

      if ((var97 & 4096) != 0) {
         var13 = null;
      }

      if ((var97 & 8192) != 0) {
         var14 = null;
      }

      if ((var97 & 16384) != 0) {
         var15 = null;
      }

      if ((var97 & 32768) != 0) {
         var16 = null;
      }

      if ((var97 & 65536) != 0) {
         var17 = null;
      }

      if ((var97 & 131072) != 0) {
         var18 = null;
      }

      if ((var97 & 262144) != 0) {
         var19 = null;
      }

      if ((var97 & 524288) != 0) {
         var20 = null;
      }

      if ((var97 & 1048576) != 0) {
         var21 = null;
      }

      if ((var97 & 2097152) != 0) {
         var22 = null;
      }

      if ((var97 & 4194304) != 0) {
         var23 = null;
      }

      if ((var97 & 8388608) != 0) {
         var24 = null;
      }

      if ((var97 & 16777216) != 0) {
         var25 = null;
      }

      if ((var97 & 33554432) != 0) {
         var26 = null;
      }

      if ((var97 & 67108864) != 0) {
         var27 = null;
      }

      if ((var97 & 134217728) != 0) {
         var28 = null;
      }

      if ((var97 & 268435456) != 0) {
         var29 = null;
      }

      if ((var97 & 536870912) != 0) {
         var30 = null;
      }

      if ((var97 & 1073741824) != 0) {
         var31 = null;
      }

      if ((var97 & -2147483648) != 0) {
         var32 = null;
      }

      if ((var98 & 1) != 0) {
         var33 = null;
      }

      if ((var98 & 2) != 0) {
         var34 = null;
      }

      if ((var98 & 4) != 0) {
         var35 = null;
      }

      if ((var98 & 8) != 0) {
         var36 = null;
      }

      if ((var98 & 16) != 0) {
         var37 = null;
      }

      if ((var98 & 32) != 0) {
         var38 = null;
      }

      if ((var98 & 64) != 0) {
         var39 = null;
      }

      if ((var98 & 128) != 0) {
         var40 = null;
      }

      if ((var98 & 256) != 0) {
         var41 = null;
      }

      if ((var98 & 512) != 0) {
         var42 = null;
      }

      if ((var98 & 1024) != 0) {
         var43 = null;
      }

      if ((var98 & 2048) != 0) {
         var44 = null;
      }

      if ((var98 & 4096) != 0) {
         var45 = null;
      }

      if ((var98 & 8192) != 0) {
         var46 = null;
      }

      if ((var98 & 16384) != 0) {
         var47 = null;
      }

      if ((var98 & 32768) != 0) {
         var48 = null;
      }

      if ((var98 & 65536) != 0) {
         var49 = null;
      }

      if ((var98 & 131072) != 0) {
         var50 = null;
      }

      if ((var98 & 262144) != 0) {
         var51 = null;
      }

      if ((var98 & 524288) != 0) {
         var52 = null;
      }

      if ((var98 & 1048576) != 0) {
         var53 = null;
      }

      if ((var98 & 2097152) != 0) {
         var54 = null;
      }

      if ((var98 & 4194304) != 0) {
         var55 = null;
      }

      if ((var98 & 8388608) != 0) {
         var56 = null;
      }

      if ((var98 & 16777216) != 0) {
         var57 = null;
      }

      if ((var98 & 33554432) != 0) {
         var58 = null;
      }

      if ((var98 & 67108864) != 0) {
         var59 = null;
      }

      if ((var98 & 134217728) != 0) {
         var60 = null;
      }

      if ((var98 & 268435456) != 0) {
         var61 = null;
      }

      if ((var98 & 536870912) != 0) {
         var62 = null;
      }

      if ((var98 & 1073741824) != 0) {
         var63 = null;
      }

      if ((var98 & -2147483648) != 0) {
         var64 = null;
      }

      if ((var99 & 1) != 0) {
         var65 = null;
      }

      if ((var99 & 2) != 0) {
         var66 = null;
      }

      if ((var99 & 4) != 0) {
         var67 = null;
      }

      if ((var99 & 8) != 0) {
         var68 = null;
      }

      if ((var99 & 16) != 0) {
         var69 = null;
      }

      if ((var99 & 32) != 0) {
         var70 = null;
      }

      if ((var99 & 64) != 0) {
         var71 = null;
      }

      if ((var99 & 128) != 0) {
         var72 = null;
      }

      if ((var99 & 256) != 0) {
         var73 = null;
      }

      if ((var99 & 512) != 0) {
         var74 = null;
      }

      if ((var99 & 1024) != 0) {
         var75 = null;
      }

      if ((var99 & 2048) != 0) {
         var76 = null;
      }

      if ((var99 & 4096) != 0) {
         var77 = null;
      }

      if ((var99 & 8192) != 0) {
         var78 = null;
      }

      if ((var99 & 16384) != 0) {
         var79 = null;
      }

      if ((var99 & 32768) != 0) {
         var80 = null;
      }

      if ((var99 & 65536) != 0) {
         var81 = null;
      }

      if ((var99 & 131072) != 0) {
         var82 = null;
      }

      if ((var99 & 262144) != 0) {
         var83 = null;
      }

      if ((var99 & 524288) != 0) {
         var84 = null;
      }

      if ((var99 & 1048576) != 0) {
         var85 = null;
      }

      if ((var99 & 2097152) != 0) {
         var86 = null;
      }

      if ((var99 & 4194304) != 0) {
         var87 = null;
      }

      if ((var99 & 8388608) != 0) {
         var88 = null;
      }

      if ((var99 & 16777216) != 0) {
         var89 = null;
      }

      if ((var99 & 33554432) != 0) {
         var90 = null;
      }

      if ((var99 & 67108864) != 0) {
         var91 = null;
      }

      if ((var99 & 134217728) != 0) {
         var92 = null;
      }

      if ((var99 & 268435456) != 0) {
         var93 = null;
      }

      if ((var99 & 536870912) != 0) {
         var94 = null;
      }

      if ((var99 & 1073741824) != 0) {
         var95 = null;
      }

      if ((var99 & -2147483648) != 0) {
         var96 = null;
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
         var49,
         var50,
         var51,
         var52,
         var53,
         var54,
         var55,
         var56,
         var57,
         var58,
         var59,
         var60,
         var61,
         var62,
         var63,
         var64,
         var65,
         var66,
         var67,
         var68,
         var69,
         var70,
         var71,
         var72,
         var73,
         var74,
         var75,
         var76,
         var77,
         var78,
         var79,
         var80,
         var81,
         var82,
         var83,
         var84,
         var85,
         var86,
         var87,
         var88,
         var89,
         var90,
         var91,
         var92,
         var93,
         var94,
         var95,
         var96
      );
   }

   @Nullable
   public final String getId() {
      return this.id;
   }

   @Nullable
   public final Boolean isDeleted() {
      return this.isDeleted;
   }

   @Nullable
   public final String getMasterRecordId() {
      return this.masterRecordId;
   }

   @Nullable
   public final String getAccountId() {
      return this.accountId;
   }

   @Nullable
   public final Boolean isPersonAccount() {
      return this.isPersonAccount;
   }

   @Nullable
   public final String getLastName() {
      return this.lastName;
   }

   @Nullable
   public final String getFirstName() {
      return this.firstName;
   }

   @Nullable
   public final Contact.Salutation getSalutation() {
      return this.salutation;
   }

   @Nullable
   public final String getMiddleName() {
      return this.middleName;
   }

   @Nullable
   public final String getSuffix() {
      return this.suffix;
   }

   @Nullable
   public final String getName() {
      return this.name;
   }

   @Nullable
   public final String getOtherStreet() {
      return this.otherStreet;
   }

   @Nullable
   public final String getOtherCity() {
      return this.otherCity;
   }

   @Nullable
   public final String getOtherState() {
      return this.otherState;
   }

   @Nullable
   public final String getOtherPostalCode() {
      return this.otherPostalCode;
   }

   @Nullable
   public final String getOtherCountry() {
      return this.otherCountry;
   }

   @Nullable
   public final Contact.OtherStateCode getOtherStateCode() {
      return this.otherStateCode;
   }

   @Nullable
   public final Contact.OtherCountryCode getOtherCountryCode() {
      return this.otherCountryCode;
   }

   @Nullable
   public final Double getOtherLatitude() {
      return this.otherLatitude;
   }

   @Nullable
   public final Double getOtherLongitude() {
      return this.otherLongitude;
   }

   @Nullable
   public final Contact.OtherGeocodeAccuracy getOtherGeocodeAccuracy() {
      return this.otherGeocodeAccuracy;
   }

   @Nullable
   public final String getOtherAddress() {
      return this.otherAddress;
   }

   @Nullable
   public final String getMailingStreet() {
      return this.mailingStreet;
   }

   @Nullable
   public final String getMailingCity() {
      return this.mailingCity;
   }

   @Nullable
   public final String getMailingState() {
      return this.mailingState;
   }

   @Nullable
   public final String getMailingPostalCode() {
      return this.mailingPostalCode;
   }

   @Nullable
   public final String getMailingCountry() {
      return this.mailingCountry;
   }

   @Nullable
   public final Contact.MailingStateCode getMailingStateCode() {
      return this.mailingStateCode;
   }

   @Nullable
   public final Contact.MailingCountryCode getMailingCountryCode() {
      return this.mailingCountryCode;
   }

   @Nullable
   public final Double getMailingLatitude() {
      return this.mailingLatitude;
   }

   @Nullable
   public final Double getMailingLongitude() {
      return this.mailingLongitude;
   }

   @Nullable
   public final Contact.MailingGeocodeAccuracy getMailingGeocodeAccuracy() {
      return this.mailingGeocodeAccuracy;
   }

   @Nullable
   public final String getMailingAddress() {
      return this.mailingAddress;
   }

   @Nullable
   public final String getPhone() {
      return this.phone;
   }

   @Nullable
   public final String getFax() {
      return this.fax;
   }

   @Nullable
   public final String getMobilePhone() {
      return this.mobilePhone;
   }

   @Nullable
   public final String getHomePhone() {
      return this.homePhone;
   }

   @Nullable
   public final String getOtherPhone() {
      return this.otherPhone;
   }

   @Nullable
   public final String getAssistantPhone() {
      return this.assistantPhone;
   }

   @Nullable
   public final String getReportsToId() {
      return this.reportsToId;
   }

   @Nullable
   public final String getEmail() {
      return this.email;
   }

   @Nullable
   public final String getTitle() {
      return this.title;
   }

   @Nullable
   public final String getDepartment() {
      return this.department;
   }

   @Nullable
   public final String getAssistantName() {
      return this.assistantName;
   }

   @Nullable
   public final Contact.LeadSource getLeadSource() {
      return this.leadSource;
   }

   @Nullable
   public final LocalDate getBirthdate() {
      return this.birthdate;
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
   public final Boolean getHasOptedOutOfEmail() {
      return this.hasOptedOutOfEmail;
   }

   @Nullable
   public final Boolean getHasOptedOutOfFax() {
      return this.hasOptedOutOfFax;
   }

   @Nullable
   public final Boolean getDoNotCall() {
      return this.doNotCall;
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
   public final LocalDate getLastActivityDate() {
      return this.lastActivityDate;
   }

   @Nullable
   public final String getLastCURequestDate() {
      return this.lastCURequestDate;
   }

   @Nullable
   public final String getLastCUUpdateDate() {
      return this.lastCUUpdateDate;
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
   public final String getEmailBouncedReason() {
      return this.emailBouncedReason;
   }

   @Nullable
   public final String getEmailBouncedDate() {
      return this.emailBouncedDate;
   }

   @Nullable
   public final Boolean isEmailBounced() {
      return this.isEmailBounced;
   }

   @Nullable
   public final String getPhotoUrl() {
      return this.photoUrl;
   }

   @Nullable
   public final String getJigsaw() {
      return this.jigsaw;
   }

   @Nullable
   public final String getJigsawContactId() {
      return this.jigsawContactId;
   }

   @Nullable
   public final String getExtId() {
      return this.extId;
   }

   @Nullable
   public final Contact.Gender getGender() {
      return this.gender;
   }

   @Nullable
   public final String getGlobalBoschIdEmail() {
      return this.globalBoschIdEmail;
   }

   @Nullable
   public final Contact.Language getLanguage() {
      return this.language;
   }

   @Nullable
   public final String getMainBikeDealer() {
      return this.mainBikeDealer;
   }

   @Nullable
   public final String getNameDuplicateSelection() {
      return this.nameDuplicateSelection;
   }

   @Nullable
   public final Contact.PortalRoles getPortalRoles() {
      return this.portalRoles;
   }

   @Nullable
   public final String getTermsAndConditionsAcceptedOn() {
      return this.termsAndConditionsAcceptedOn;
   }

   @Nullable
   public final String getAccountShippingAddress() {
      return this.accountShippingAddress;
   }

   @Nullable
   public final String getCiamFederationId() {
      return this.ciamFederationId;
   }

   @Nullable
   public final Contact.ContactConsumerSource getContactConsumerSource() {
      return this.contactConsumerSource;
   }

   @Nullable
   public final Contact.ContactType getContactType() {
      return this.contactType;
   }

   @Nullable
   public final Boolean getDealerPortalAdmin() {
      return this.dealerPortalAdmin;
   }

   @Nullable
   public final Boolean getEmailNewsletter() {
      return this.emailNewsletter;
   }

   @Nullable
   public final Boolean getHasWebBasedTraining() {
      return this.hasWebBasedTraining;
   }

   @Nullable
   public final Contact.JobTitle getJobTitle() {
      return this.jobTitle;
   }

   @Nullable
   public final String getNewsletterChangedOn() {
      return this.newsletterChangedOn;
   }

   @Nullable
   public final String getObcTransmissionDate() {
      return this.obcTransmissionDate;
   }

   @Nullable
   public final String getServicePartnerAccountNumber() {
      return this.servicePartnerAccountNumber;
   }

   @Nullable
   public final LocalDate getAnonymizeDate() {
      return this.anonymizeDate;
   }

   @Nullable
   public final Boolean getCheckPortalUser() {
      return this.checkPortalUser;
   }

   @Nullable
   public final Contact.ContactStatus getContactStatus() {
      return this.contactStatus;
   }

   @Nullable
   public final String getDynamicsContactId() {
      return this.dynamicsContactId;
   }

   @Nullable
   public final Boolean isAnonymized() {
      return this.isAnonymized;
   }

   @Nullable
   public final String getLastLogin() {
      return this.lastLogin;
   }

   @Nullable
   public final String getPortalIdmRole() {
      return this.portalIdmRole;
   }

   @Nullable
   public final String getPortalUserError() {
      return this.portalUserError;
   }

   @Nullable
   public final String getPortalUser() {
      return this.portalUser;
   }

   @Nullable
   public final Contact.ReasonForInactivity getReasonForInactivity() {
      return this.reasonForInactivity;
   }

   @Nullable
   public final String component1() {
      return this.id;
   }

   @Nullable
   public final Boolean component2() {
      return this.isDeleted;
   }

   @Nullable
   public final String component3() {
      return this.masterRecordId;
   }

   @Nullable
   public final String component4() {
      return this.accountId;
   }

   @Nullable
   public final Boolean component5() {
      return this.isPersonAccount;
   }

   @Nullable
   public final String component6() {
      return this.lastName;
   }

   @Nullable
   public final String component7() {
      return this.firstName;
   }

   @Nullable
   public final Contact.Salutation component8() {
      return this.salutation;
   }

   @Nullable
   public final String component9() {
      return this.middleName;
   }

   @Nullable
   public final String component10() {
      return this.suffix;
   }

   @Nullable
   public final String component11() {
      return this.name;
   }

   @Nullable
   public final String component12() {
      return this.otherStreet;
   }

   @Nullable
   public final String component13() {
      return this.otherCity;
   }

   @Nullable
   public final String component14() {
      return this.otherState;
   }

   @Nullable
   public final String component15() {
      return this.otherPostalCode;
   }

   @Nullable
   public final String component16() {
      return this.otherCountry;
   }

   @Nullable
   public final Contact.OtherStateCode component17() {
      return this.otherStateCode;
   }

   @Nullable
   public final Contact.OtherCountryCode component18() {
      return this.otherCountryCode;
   }

   @Nullable
   public final Double component19() {
      return this.otherLatitude;
   }

   @Nullable
   public final Double component20() {
      return this.otherLongitude;
   }

   @Nullable
   public final Contact.OtherGeocodeAccuracy component21() {
      return this.otherGeocodeAccuracy;
   }

   @Nullable
   public final String component22() {
      return this.otherAddress;
   }

   @Nullable
   public final String component23() {
      return this.mailingStreet;
   }

   @Nullable
   public final String component24() {
      return this.mailingCity;
   }

   @Nullable
   public final String component25() {
      return this.mailingState;
   }

   @Nullable
   public final String component26() {
      return this.mailingPostalCode;
   }

   @Nullable
   public final String component27() {
      return this.mailingCountry;
   }

   @Nullable
   public final Contact.MailingStateCode component28() {
      return this.mailingStateCode;
   }

   @Nullable
   public final Contact.MailingCountryCode component29() {
      return this.mailingCountryCode;
   }

   @Nullable
   public final Double component30() {
      return this.mailingLatitude;
   }

   @Nullable
   public final Double component31() {
      return this.mailingLongitude;
   }

   @Nullable
   public final Contact.MailingGeocodeAccuracy component32() {
      return this.mailingGeocodeAccuracy;
   }

   @Nullable
   public final String component33() {
      return this.mailingAddress;
   }

   @Nullable
   public final String component34() {
      return this.phone;
   }

   @Nullable
   public final String component35() {
      return this.fax;
   }

   @Nullable
   public final String component36() {
      return this.mobilePhone;
   }

   @Nullable
   public final String component37() {
      return this.homePhone;
   }

   @Nullable
   public final String component38() {
      return this.otherPhone;
   }

   @Nullable
   public final String component39() {
      return this.assistantPhone;
   }

   @Nullable
   public final String component40() {
      return this.reportsToId;
   }

   @Nullable
   public final String component41() {
      return this.email;
   }

   @Nullable
   public final String component42() {
      return this.title;
   }

   @Nullable
   public final String component43() {
      return this.department;
   }

   @Nullable
   public final String component44() {
      return this.assistantName;
   }

   @Nullable
   public final Contact.LeadSource component45() {
      return this.leadSource;
   }

   @Nullable
   public final LocalDate component46() {
      return this.birthdate;
   }

   @Nullable
   public final String component47() {
      return this.description;
   }

   @Nullable
   public final String component48() {
      return this.ownerId;
   }

   @Nullable
   public final Boolean component49() {
      return this.hasOptedOutOfEmail;
   }

   @Nullable
   public final Boolean component50() {
      return this.hasOptedOutOfFax;
   }

   @Nullable
   public final Boolean component51() {
      return this.doNotCall;
   }

   @Nullable
   public final String component52() {
      return this.createdDate;
   }

   @Nullable
   public final String component53() {
      return this.createdById;
   }

   @Nullable
   public final String component54() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String component55() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String component56() {
      return this.systemModstamp;
   }

   @Nullable
   public final LocalDate component57() {
      return this.lastActivityDate;
   }

   @Nullable
   public final String component58() {
      return this.lastCURequestDate;
   }

   @Nullable
   public final String component59() {
      return this.lastCUUpdateDate;
   }

   @Nullable
   public final String component60() {
      return this.lastViewedDate;
   }

   @Nullable
   public final String component61() {
      return this.lastReferencedDate;
   }

   @Nullable
   public final String component62() {
      return this.emailBouncedReason;
   }

   @Nullable
   public final String component63() {
      return this.emailBouncedDate;
   }

   @Nullable
   public final Boolean component64() {
      return this.isEmailBounced;
   }

   @Nullable
   public final String component65() {
      return this.photoUrl;
   }

   @Nullable
   public final String component66() {
      return this.jigsaw;
   }

   @Nullable
   public final String component67() {
      return this.jigsawContactId;
   }

   @Nullable
   public final String component68() {
      return this.extId;
   }

   @Nullable
   public final Contact.Gender component69() {
      return this.gender;
   }

   @Nullable
   public final String component70() {
      return this.globalBoschIdEmail;
   }

   @Nullable
   public final Contact.Language component71() {
      return this.language;
   }

   @Nullable
   public final String component72() {
      return this.mainBikeDealer;
   }

   @Nullable
   public final String component73() {
      return this.nameDuplicateSelection;
   }

   @Nullable
   public final Contact.PortalRoles component74() {
      return this.portalRoles;
   }

   @Nullable
   public final String component75() {
      return this.termsAndConditionsAcceptedOn;
   }

   @Nullable
   public final String component76() {
      return this.accountShippingAddress;
   }

   @Nullable
   public final String component77() {
      return this.ciamFederationId;
   }

   @Nullable
   public final Contact.ContactConsumerSource component78() {
      return this.contactConsumerSource;
   }

   @Nullable
   public final Contact.ContactType component79() {
      return this.contactType;
   }

   @Nullable
   public final Boolean component80() {
      return this.dealerPortalAdmin;
   }

   @Nullable
   public final Boolean component81() {
      return this.emailNewsletter;
   }

   @Nullable
   public final Boolean component82() {
      return this.hasWebBasedTraining;
   }

   @Nullable
   public final Contact.JobTitle component83() {
      return this.jobTitle;
   }

   @Nullable
   public final String component84() {
      return this.newsletterChangedOn;
   }

   @Nullable
   public final String component85() {
      return this.obcTransmissionDate;
   }

   @Nullable
   public final String component86() {
      return this.servicePartnerAccountNumber;
   }

   @Nullable
   public final LocalDate component87() {
      return this.anonymizeDate;
   }

   @Nullable
   public final Boolean component88() {
      return this.checkPortalUser;
   }

   @Nullable
   public final Contact.ContactStatus component89() {
      return this.contactStatus;
   }

   @Nullable
   public final String component90() {
      return this.dynamicsContactId;
   }

   @Nullable
   public final Boolean component91() {
      return this.isAnonymized;
   }

   @Nullable
   public final String component92() {
      return this.lastLogin;
   }

   @Nullable
   public final String component93() {
      return this.portalIdmRole;
   }

   @Nullable
   public final String component94() {
      return this.portalUserError;
   }

   @Nullable
   public final String component95() {
      return this.portalUser;
   }

   @Nullable
   public final Contact.ReasonForInactivity component96() {
      return this.reasonForInactivity;
   }

   @NotNull
   public final Contact copy(
      @Json(name = "id") @Nullable String id,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "masterRecordId") @Nullable String masterRecordId,
      @Json(name = "accountId") @Nullable String accountId,
      @Json(name = "isPersonAccount") @Nullable Boolean isPersonAccount,
      @Json(name = "lastName") @Nullable String lastName,
      @Json(name = "firstName") @Nullable String firstName,
      @Json(name = "salutation") @Nullable Contact.Salutation salutation,
      @Json(name = "middleName") @Nullable String middleName,
      @Json(name = "suffix") @Nullable String suffix,
      @Json(name = "name") @Nullable String name,
      @Json(name = "otherStreet") @Nullable String otherStreet,
      @Json(name = "otherCity") @Nullable String otherCity,
      @Json(name = "otherState") @Nullable String otherState,
      @Json(name = "otherPostalCode") @Nullable String otherPostalCode,
      @Json(name = "otherCountry") @Nullable String otherCountry,
      @Json(name = "otherStateCode") @Nullable Contact.OtherStateCode otherStateCode,
      @Json(name = "otherCountryCode") @Nullable Contact.OtherCountryCode otherCountryCode,
      @Json(name = "otherLatitude") @Nullable Double otherLatitude,
      @Json(name = "otherLongitude") @Nullable Double otherLongitude,
      @Json(name = "otherGeocodeAccuracy") @Nullable Contact.OtherGeocodeAccuracy otherGeocodeAccuracy,
      @Json(name = "otherAddress") @Nullable String otherAddress,
      @Json(name = "mailingStreet") @Nullable String mailingStreet,
      @Json(name = "mailingCity") @Nullable String mailingCity,
      @Json(name = "mailingState") @Nullable String mailingState,
      @Json(name = "mailingPostalCode") @Nullable String mailingPostalCode,
      @Json(name = "mailingCountry") @Nullable String mailingCountry,
      @Json(name = "mailingStateCode") @Nullable Contact.MailingStateCode mailingStateCode,
      @Json(name = "mailingCountryCode") @Nullable Contact.MailingCountryCode mailingCountryCode,
      @Json(name = "mailingLatitude") @Nullable Double mailingLatitude,
      @Json(name = "mailingLongitude") @Nullable Double mailingLongitude,
      @Json(name = "mailingGeocodeAccuracy") @Nullable Contact.MailingGeocodeAccuracy mailingGeocodeAccuracy,
      @Json(name = "mailingAddress") @Nullable String mailingAddress,
      @Json(name = "phone") @Nullable String phone,
      @Json(name = "fax") @Nullable String fax,
      @Json(name = "mobilePhone") @Nullable String mobilePhone,
      @Json(name = "homePhone") @Nullable String homePhone,
      @Json(name = "otherPhone") @Nullable String otherPhone,
      @Json(name = "assistantPhone") @Nullable String assistantPhone,
      @Json(name = "reportsToId") @Nullable String reportsToId,
      @Json(name = "email") @Nullable String email,
      @Json(name = "title") @Nullable String title,
      @Json(name = "department") @Nullable String department,
      @Json(name = "assistantName") @Nullable String assistantName,
      @Json(name = "leadSource") @Nullable Contact.LeadSource leadSource,
      @Json(name = "birthdate") @Nullable LocalDate birthdate,
      @Json(name = "description") @Nullable String description,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "hasOptedOutOfEmail") @Nullable Boolean hasOptedOutOfEmail,
      @Json(name = "hasOptedOutOfFax") @Nullable Boolean hasOptedOutOfFax,
      @Json(name = "doNotCall") @Nullable Boolean doNotCall,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "lastActivityDate") @Nullable LocalDate lastActivityDate,
      @Json(name = "lastCURequestDate") @Nullable String lastCURequestDate,
      @Json(name = "lastCUUpdateDate") @Nullable String lastCUUpdateDate,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "emailBouncedReason") @Nullable String emailBouncedReason,
      @Json(name = "emailBouncedDate") @Nullable String emailBouncedDate,
      @Json(name = "isEmailBounced") @Nullable Boolean isEmailBounced,
      @Json(name = "photoUrl") @Nullable String photoUrl,
      @Json(name = "jigsaw") @Nullable String jigsaw,
      @Json(name = "jigsawContactId") @Nullable String jigsawContactId,
      @Json(name = "extId") @Nullable String extId,
      @Json(name = "gender") @Nullable Contact.Gender gender,
      @Json(name = "globalBoschIdEmail") @Nullable String globalBoschIdEmail,
      @Json(name = "language") @Nullable Contact.Language language,
      @Json(name = "mainBikeDealer") @Nullable String mainBikeDealer,
      @Json(name = "nameDuplicateSelection") @Nullable String nameDuplicateSelection,
      @Json(name = "portalRoles") @Nullable Contact.PortalRoles portalRoles,
      @Json(name = "termsAndConditionsAcceptedOn") @Nullable String termsAndConditionsAcceptedOn,
      @Json(name = "accountShippingAddress") @Nullable String accountShippingAddress,
      @Json(name = "ciamFederationId") @Nullable String ciamFederationId,
      @Json(name = "contactConsumerSource") @Nullable Contact.ContactConsumerSource contactConsumerSource,
      @Json(name = "contactType") @Nullable Contact.ContactType contactType,
      @Json(name = "dealerPortalAdmin") @Nullable Boolean dealerPortalAdmin,
      @Json(name = "emailNewsletter") @Nullable Boolean emailNewsletter,
      @Json(name = "hasWebBasedTraining") @Nullable Boolean hasWebBasedTraining,
      @Json(name = "jobTitle") @Nullable Contact.JobTitle jobTitle,
      @Json(name = "newsletterChangedOn") @Nullable String newsletterChangedOn,
      @Json(name = "obcTransmissionDate") @Nullable String obcTransmissionDate,
      @Json(name = "servicePartnerAccountNumber") @Nullable String servicePartnerAccountNumber,
      @Json(name = "anonymizeDate") @Nullable LocalDate anonymizeDate,
      @Json(name = "checkPortalUser") @Nullable Boolean checkPortalUser,
      @Json(name = "contactStatus") @Nullable Contact.ContactStatus contactStatus,
      @Json(name = "dynamicsContactId") @Nullable String dynamicsContactId,
      @Json(name = "isAnonymized") @Nullable Boolean isAnonymized,
      @Json(name = "lastLogin") @Nullable String lastLogin,
      @Json(name = "portalIdmRole") @Nullable String portalIdmRole,
      @Json(name = "portalUserError") @Nullable String portalUserError,
      @Json(name = "portalUser") @Nullable String portalUser,
      @Json(name = "reasonForInactivity") @Nullable Contact.ReasonForInactivity reasonForInactivity
   ) {
      return new Contact(
         id,
         isDeleted,
         masterRecordId,
         accountId,
         isPersonAccount,
         lastName,
         firstName,
         salutation,
         middleName,
         suffix,
         name,
         otherStreet,
         otherCity,
         otherState,
         otherPostalCode,
         otherCountry,
         otherStateCode,
         otherCountryCode,
         otherLatitude,
         otherLongitude,
         otherGeocodeAccuracy,
         otherAddress,
         mailingStreet,
         mailingCity,
         mailingState,
         mailingPostalCode,
         mailingCountry,
         mailingStateCode,
         mailingCountryCode,
         mailingLatitude,
         mailingLongitude,
         mailingGeocodeAccuracy,
         mailingAddress,
         phone,
         fax,
         mobilePhone,
         homePhone,
         otherPhone,
         assistantPhone,
         reportsToId,
         email,
         title,
         department,
         assistantName,
         leadSource,
         birthdate,
         description,
         ownerId,
         hasOptedOutOfEmail,
         hasOptedOutOfFax,
         doNotCall,
         createdDate,
         createdById,
         lastModifiedDate,
         lastModifiedById,
         systemModstamp,
         lastActivityDate,
         lastCURequestDate,
         lastCUUpdateDate,
         lastViewedDate,
         lastReferencedDate,
         emailBouncedReason,
         emailBouncedDate,
         isEmailBounced,
         photoUrl,
         jigsaw,
         jigsawContactId,
         extId,
         gender,
         globalBoschIdEmail,
         language,
         mainBikeDealer,
         nameDuplicateSelection,
         portalRoles,
         termsAndConditionsAcceptedOn,
         accountShippingAddress,
         ciamFederationId,
         contactConsumerSource,
         contactType,
         dealerPortalAdmin,
         emailNewsletter,
         hasWebBasedTraining,
         jobTitle,
         newsletterChangedOn,
         obcTransmissionDate,
         servicePartnerAccountNumber,
         anonymizeDate,
         checkPortalUser,
         contactStatus,
         dynamicsContactId,
         isAnonymized,
         lastLogin,
         portalIdmRole,
         portalUserError,
         portalUser,
         reasonForInactivity
      );
   }

   public static Contact copy$default(
      Contact var0,
      String var1,
      Boolean var2,
      String var3,
      String var4,
      Boolean var5,
      String var6,
      String var7,
      Contact.Salutation var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      String var14,
      String var15,
      String var16,
      Contact.OtherStateCode var17,
      Contact.OtherCountryCode var18,
      Double var19,
      Double var20,
      Contact.OtherGeocodeAccuracy var21,
      String var22,
      String var23,
      String var24,
      String var25,
      String var26,
      String var27,
      Contact.MailingStateCode var28,
      Contact.MailingCountryCode var29,
      Double var30,
      Double var31,
      Contact.MailingGeocodeAccuracy var32,
      String var33,
      String var34,
      String var35,
      String var36,
      String var37,
      String var38,
      String var39,
      String var40,
      String var41,
      String var42,
      String var43,
      String var44,
      Contact.LeadSource var45,
      LocalDate var46,
      String var47,
      String var48,
      Boolean var49,
      Boolean var50,
      Boolean var51,
      String var52,
      String var53,
      String var54,
      String var55,
      String var56,
      LocalDate var57,
      String var58,
      String var59,
      String var60,
      String var61,
      String var62,
      String var63,
      Boolean var64,
      String var65,
      String var66,
      String var67,
      String var68,
      Contact.Gender var69,
      String var70,
      Contact.Language var71,
      String var72,
      String var73,
      Contact.PortalRoles var74,
      String var75,
      String var76,
      String var77,
      Contact.ContactConsumerSource var78,
      Contact.ContactType var79,
      Boolean var80,
      Boolean var81,
      Boolean var82,
      Contact.JobTitle var83,
      String var84,
      String var85,
      String var86,
      LocalDate var87,
      Boolean var88,
      Contact.ContactStatus var89,
      String var90,
      Boolean var91,
      String var92,
      String var93,
      String var94,
      String var95,
      Contact.ReasonForInactivity var96,
      int var97,
      int var98,
      int var99,
      Object var100
   ) {
      if ((var97 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var97 & 2) != 0) {
         var2 = var0.isDeleted;
      }

      if ((var97 & 4) != 0) {
         var3 = var0.masterRecordId;
      }

      if ((var97 & 8) != 0) {
         var4 = var0.accountId;
      }

      if ((var97 & 16) != 0) {
         var5 = var0.isPersonAccount;
      }

      if ((var97 & 32) != 0) {
         var6 = var0.lastName;
      }

      if ((var97 & 64) != 0) {
         var7 = var0.firstName;
      }

      if ((var97 & 128) != 0) {
         var8 = var0.salutation;
      }

      if ((var97 & 256) != 0) {
         var9 = var0.middleName;
      }

      if ((var97 & 512) != 0) {
         var10 = var0.suffix;
      }

      if ((var97 & 1024) != 0) {
         var11 = var0.name;
      }

      if ((var97 & 2048) != 0) {
         var12 = var0.otherStreet;
      }

      if ((var97 & 4096) != 0) {
         var13 = var0.otherCity;
      }

      if ((var97 & 8192) != 0) {
         var14 = var0.otherState;
      }

      if ((var97 & 16384) != 0) {
         var15 = var0.otherPostalCode;
      }

      if ((var97 & 32768) != 0) {
         var16 = var0.otherCountry;
      }

      if ((var97 & 65536) != 0) {
         var17 = var0.otherStateCode;
      }

      if ((var97 & 131072) != 0) {
         var18 = var0.otherCountryCode;
      }

      if ((var97 & 262144) != 0) {
         var19 = var0.otherLatitude;
      }

      if ((var97 & 524288) != 0) {
         var20 = var0.otherLongitude;
      }

      if ((var97 & 1048576) != 0) {
         var21 = var0.otherGeocodeAccuracy;
      }

      if ((var97 & 2097152) != 0) {
         var22 = var0.otherAddress;
      }

      if ((var97 & 4194304) != 0) {
         var23 = var0.mailingStreet;
      }

      if ((var97 & 8388608) != 0) {
         var24 = var0.mailingCity;
      }

      if ((var97 & 16777216) != 0) {
         var25 = var0.mailingState;
      }

      if ((var97 & 33554432) != 0) {
         var26 = var0.mailingPostalCode;
      }

      if ((var97 & 67108864) != 0) {
         var27 = var0.mailingCountry;
      }

      if ((var97 & 134217728) != 0) {
         var28 = var0.mailingStateCode;
      }

      if ((var97 & 268435456) != 0) {
         var29 = var0.mailingCountryCode;
      }

      if ((var97 & 536870912) != 0) {
         var30 = var0.mailingLatitude;
      }

      if ((var97 & 1073741824) != 0) {
         var31 = var0.mailingLongitude;
      }

      if ((var97 & -2147483648) != 0) {
         var32 = var0.mailingGeocodeAccuracy;
      }

      if ((var98 & 1) != 0) {
         var33 = var0.mailingAddress;
      }

      if ((var98 & 2) != 0) {
         var34 = var0.phone;
      }

      if ((var98 & 4) != 0) {
         var35 = var0.fax;
      }

      if ((var98 & 8) != 0) {
         var36 = var0.mobilePhone;
      }

      if ((var98 & 16) != 0) {
         var37 = var0.homePhone;
      }

      if ((var98 & 32) != 0) {
         var38 = var0.otherPhone;
      }

      if ((var98 & 64) != 0) {
         var39 = var0.assistantPhone;
      }

      if ((var98 & 128) != 0) {
         var40 = var0.reportsToId;
      }

      if ((var98 & 256) != 0) {
         var41 = var0.email;
      }

      if ((var98 & 512) != 0) {
         var42 = var0.title;
      }

      if ((var98 & 1024) != 0) {
         var43 = var0.department;
      }

      if ((var98 & 2048) != 0) {
         var44 = var0.assistantName;
      }

      if ((var98 & 4096) != 0) {
         var45 = var0.leadSource;
      }

      if ((var98 & 8192) != 0) {
         var46 = var0.birthdate;
      }

      if ((var98 & 16384) != 0) {
         var47 = var0.description;
      }

      if ((var98 & 32768) != 0) {
         var48 = var0.ownerId;
      }

      if ((var98 & 65536) != 0) {
         var49 = var0.hasOptedOutOfEmail;
      }

      if ((var98 & 131072) != 0) {
         var50 = var0.hasOptedOutOfFax;
      }

      if ((var98 & 262144) != 0) {
         var51 = var0.doNotCall;
      }

      if ((var98 & 524288) != 0) {
         var52 = var0.createdDate;
      }

      if ((var98 & 1048576) != 0) {
         var53 = var0.createdById;
      }

      if ((var98 & 2097152) != 0) {
         var54 = var0.lastModifiedDate;
      }

      if ((var98 & 4194304) != 0) {
         var55 = var0.lastModifiedById;
      }

      if ((var98 & 8388608) != 0) {
         var56 = var0.systemModstamp;
      }

      if ((var98 & 16777216) != 0) {
         var57 = var0.lastActivityDate;
      }

      if ((var98 & 33554432) != 0) {
         var58 = var0.lastCURequestDate;
      }

      if ((var98 & 67108864) != 0) {
         var59 = var0.lastCUUpdateDate;
      }

      if ((var98 & 134217728) != 0) {
         var60 = var0.lastViewedDate;
      }

      if ((var98 & 268435456) != 0) {
         var61 = var0.lastReferencedDate;
      }

      if ((var98 & 536870912) != 0) {
         var62 = var0.emailBouncedReason;
      }

      if ((var98 & 1073741824) != 0) {
         var63 = var0.emailBouncedDate;
      }

      if ((var98 & -2147483648) != 0) {
         var64 = var0.isEmailBounced;
      }

      if ((var99 & 1) != 0) {
         var65 = var0.photoUrl;
      }

      if ((var99 & 2) != 0) {
         var66 = var0.jigsaw;
      }

      if ((var99 & 4) != 0) {
         var67 = var0.jigsawContactId;
      }

      if ((var99 & 8) != 0) {
         var68 = var0.extId;
      }

      if ((var99 & 16) != 0) {
         var69 = var0.gender;
      }

      if ((var99 & 32) != 0) {
         var70 = var0.globalBoschIdEmail;
      }

      if ((var99 & 64) != 0) {
         var71 = var0.language;
      }

      if ((var99 & 128) != 0) {
         var72 = var0.mainBikeDealer;
      }

      if ((var99 & 256) != 0) {
         var73 = var0.nameDuplicateSelection;
      }

      if ((var99 & 512) != 0) {
         var74 = var0.portalRoles;
      }

      if ((var99 & 1024) != 0) {
         var75 = var0.termsAndConditionsAcceptedOn;
      }

      if ((var99 & 2048) != 0) {
         var76 = var0.accountShippingAddress;
      }

      if ((var99 & 4096) != 0) {
         var77 = var0.ciamFederationId;
      }

      if ((var99 & 8192) != 0) {
         var78 = var0.contactConsumerSource;
      }

      if ((var99 & 16384) != 0) {
         var79 = var0.contactType;
      }

      if ((var99 & 32768) != 0) {
         var80 = var0.dealerPortalAdmin;
      }

      if ((var99 & 65536) != 0) {
         var81 = var0.emailNewsletter;
      }

      if ((var99 & 131072) != 0) {
         var82 = var0.hasWebBasedTraining;
      }

      if ((var99 & 262144) != 0) {
         var83 = var0.jobTitle;
      }

      if ((var99 & 524288) != 0) {
         var84 = var0.newsletterChangedOn;
      }

      if ((var99 & 1048576) != 0) {
         var85 = var0.obcTransmissionDate;
      }

      if ((var99 & 2097152) != 0) {
         var86 = var0.servicePartnerAccountNumber;
      }

      if ((var99 & 4194304) != 0) {
         var87 = var0.anonymizeDate;
      }

      if ((var99 & 8388608) != 0) {
         var88 = var0.checkPortalUser;
      }

      if ((var99 & 16777216) != 0) {
         var89 = var0.contactStatus;
      }

      if ((var99 & 33554432) != 0) {
         var90 = var0.dynamicsContactId;
      }

      if ((var99 & 67108864) != 0) {
         var91 = var0.isAnonymized;
      }

      if ((var99 & 134217728) != 0) {
         var92 = var0.lastLogin;
      }

      if ((var99 & 268435456) != 0) {
         var93 = var0.portalIdmRole;
      }

      if ((var99 & 536870912) != 0) {
         var94 = var0.portalUserError;
      }

      if ((var99 & 1073741824) != 0) {
         var95 = var0.portalUser;
      }

      if ((var99 & -2147483648) != 0) {
         var96 = var0.reasonForInactivity;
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
         var49,
         var50,
         var51,
         var52,
         var53,
         var54,
         var55,
         var56,
         var57,
         var58,
         var59,
         var60,
         var61,
         var62,
         var63,
         var64,
         var65,
         var66,
         var67,
         var68,
         var69,
         var70,
         var71,
         var72,
         var73,
         var74,
         var75,
         var76,
         var77,
         var78,
         var79,
         var80,
         var81,
         var82,
         var83,
         var84,
         var85,
         var86,
         var87,
         var88,
         var89,
         var90,
         var91,
         var92,
         var93,
         var94,
         var95,
         var96
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "Contact(id="
         + this.id
         + ", isDeleted="
         + this.isDeleted
         + ", masterRecordId="
         + this.masterRecordId
         + ", accountId="
         + this.accountId
         + ", isPersonAccount="
         + this.isPersonAccount
         + ", lastName="
         + this.lastName
         + ", firstName="
         + this.firstName
         + ", salutation="
         + this.salutation
         + ", middleName="
         + this.middleName
         + ", suffix="
         + this.suffix
         + ", name="
         + this.name
         + ", otherStreet="
         + this.otherStreet
         + ", otherCity="
         + this.otherCity
         + ", otherState="
         + this.otherState
         + ", otherPostalCode="
         + this.otherPostalCode
         + ", otherCountry="
         + this.otherCountry
         + ", otherStateCode="
         + this.otherStateCode
         + ", otherCountryCode="
         + this.otherCountryCode
         + ", otherLatitude="
         + this.otherLatitude
         + ", otherLongitude="
         + this.otherLongitude
         + ", otherGeocodeAccuracy="
         + this.otherGeocodeAccuracy
         + ", otherAddress="
         + this.otherAddress
         + ", mailingStreet="
         + this.mailingStreet
         + ", mailingCity="
         + this.mailingCity
         + ", mailingState="
         + this.mailingState
         + ", mailingPostalCode="
         + this.mailingPostalCode
         + ", mailingCountry="
         + this.mailingCountry
         + ", mailingStateCode="
         + this.mailingStateCode
         + ", mailingCountryCode="
         + this.mailingCountryCode
         + ", mailingLatitude="
         + this.mailingLatitude
         + ", mailingLongitude="
         + this.mailingLongitude
         + ", mailingGeocodeAccuracy="
         + this.mailingGeocodeAccuracy
         + ", mailingAddress="
         + this.mailingAddress
         + ", phone="
         + this.phone
         + ", fax="
         + this.fax
         + ", mobilePhone="
         + this.mobilePhone
         + ", homePhone="
         + this.homePhone
         + ", otherPhone="
         + this.otherPhone
         + ", assistantPhone="
         + this.assistantPhone
         + ", reportsToId="
         + this.reportsToId
         + ", email="
         + this.email
         + ", title="
         + this.title
         + ", department="
         + this.department
         + ", assistantName="
         + this.assistantName
         + ", leadSource="
         + this.leadSource
         + ", birthdate="
         + this.birthdate
         + ", description="
         + this.description
         + ", ownerId="
         + this.ownerId
         + ", hasOptedOutOfEmail="
         + this.hasOptedOutOfEmail
         + ", hasOptedOutOfFax="
         + this.hasOptedOutOfFax
         + ", doNotCall="
         + this.doNotCall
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
         + ", lastActivityDate="
         + this.lastActivityDate
         + ", lastCURequestDate="
         + this.lastCURequestDate
         + ", lastCUUpdateDate="
         + this.lastCUUpdateDate
         + ", lastViewedDate="
         + this.lastViewedDate
         + ", lastReferencedDate="
         + this.lastReferencedDate
         + ", emailBouncedReason="
         + this.emailBouncedReason
         + ", emailBouncedDate="
         + this.emailBouncedDate
         + ", isEmailBounced="
         + this.isEmailBounced
         + ", photoUrl="
         + this.photoUrl
         + ", jigsaw="
         + this.jigsaw
         + ", jigsawContactId="
         + this.jigsawContactId
         + ", extId="
         + this.extId
         + ", gender="
         + this.gender
         + ", globalBoschIdEmail="
         + this.globalBoschIdEmail
         + ", language="
         + this.language
         + ", mainBikeDealer="
         + this.mainBikeDealer
         + ", nameDuplicateSelection="
         + this.nameDuplicateSelection
         + ", portalRoles="
         + this.portalRoles
         + ", termsAndConditionsAcceptedOn="
         + this.termsAndConditionsAcceptedOn
         + ", accountShippingAddress="
         + this.accountShippingAddress
         + ", ciamFederationId="
         + this.ciamFederationId
         + ", contactConsumerSource="
         + this.contactConsumerSource
         + ", contactType="
         + this.contactType
         + ", dealerPortalAdmin="
         + this.dealerPortalAdmin
         + ", emailNewsletter="
         + this.emailNewsletter
         + ", hasWebBasedTraining="
         + this.hasWebBasedTraining
         + ", jobTitle="
         + this.jobTitle
         + ", newsletterChangedOn="
         + this.newsletterChangedOn
         + ", obcTransmissionDate="
         + this.obcTransmissionDate
         + ", servicePartnerAccountNumber="
         + this.servicePartnerAccountNumber
         + ", anonymizeDate="
         + this.anonymizeDate
         + ", checkPortalUser="
         + this.checkPortalUser
         + ", contactStatus="
         + this.contactStatus
         + ", dynamicsContactId="
         + this.dynamicsContactId
         + ", isAnonymized="
         + this.isAnonymized
         + ", lastLogin="
         + this.lastLogin
         + ", portalIdmRole="
         + this.portalIdmRole
         + ", portalUserError="
         + this.portalUserError
         + ", portalUser="
         + this.portalUser
         + ", reasonForInactivity="
         + this.reasonForInactivity
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.isDeleted == null ? 0 : this.isDeleted.hashCode());
      result = result * 31 + (this.masterRecordId == null ? 0 : this.masterRecordId.hashCode());
      result = result * 31 + (this.accountId == null ? 0 : this.accountId.hashCode());
      result = result * 31 + (this.isPersonAccount == null ? 0 : this.isPersonAccount.hashCode());
      result = result * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
      result = result * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
      result = result * 31 + (this.salutation == null ? 0 : this.salutation.hashCode());
      result = result * 31 + (this.middleName == null ? 0 : this.middleName.hashCode());
      result = result * 31 + (this.suffix == null ? 0 : this.suffix.hashCode());
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.otherStreet == null ? 0 : this.otherStreet.hashCode());
      result = result * 31 + (this.otherCity == null ? 0 : this.otherCity.hashCode());
      result = result * 31 + (this.otherState == null ? 0 : this.otherState.hashCode());
      result = result * 31 + (this.otherPostalCode == null ? 0 : this.otherPostalCode.hashCode());
      result = result * 31 + (this.otherCountry == null ? 0 : this.otherCountry.hashCode());
      result = result * 31 + (this.otherStateCode == null ? 0 : this.otherStateCode.hashCode());
      result = result * 31 + (this.otherCountryCode == null ? 0 : this.otherCountryCode.hashCode());
      result = result * 31 + (this.otherLatitude == null ? 0 : this.otherLatitude.hashCode());
      result = result * 31 + (this.otherLongitude == null ? 0 : this.otherLongitude.hashCode());
      result = result * 31 + (this.otherGeocodeAccuracy == null ? 0 : this.otherGeocodeAccuracy.hashCode());
      result = result * 31 + (this.otherAddress == null ? 0 : this.otherAddress.hashCode());
      result = result * 31 + (this.mailingStreet == null ? 0 : this.mailingStreet.hashCode());
      result = result * 31 + (this.mailingCity == null ? 0 : this.mailingCity.hashCode());
      result = result * 31 + (this.mailingState == null ? 0 : this.mailingState.hashCode());
      result = result * 31 + (this.mailingPostalCode == null ? 0 : this.mailingPostalCode.hashCode());
      result = result * 31 + (this.mailingCountry == null ? 0 : this.mailingCountry.hashCode());
      result = result * 31 + (this.mailingStateCode == null ? 0 : this.mailingStateCode.hashCode());
      result = result * 31 + (this.mailingCountryCode == null ? 0 : this.mailingCountryCode.hashCode());
      result = result * 31 + (this.mailingLatitude == null ? 0 : this.mailingLatitude.hashCode());
      result = result * 31 + (this.mailingLongitude == null ? 0 : this.mailingLongitude.hashCode());
      result = result * 31 + (this.mailingGeocodeAccuracy == null ? 0 : this.mailingGeocodeAccuracy.hashCode());
      result = result * 31 + (this.mailingAddress == null ? 0 : this.mailingAddress.hashCode());
      result = result * 31 + (this.phone == null ? 0 : this.phone.hashCode());
      result = result * 31 + (this.fax == null ? 0 : this.fax.hashCode());
      result = result * 31 + (this.mobilePhone == null ? 0 : this.mobilePhone.hashCode());
      result = result * 31 + (this.homePhone == null ? 0 : this.homePhone.hashCode());
      result = result * 31 + (this.otherPhone == null ? 0 : this.otherPhone.hashCode());
      result = result * 31 + (this.assistantPhone == null ? 0 : this.assistantPhone.hashCode());
      result = result * 31 + (this.reportsToId == null ? 0 : this.reportsToId.hashCode());
      result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
      result = result * 31 + (this.title == null ? 0 : this.title.hashCode());
      result = result * 31 + (this.department == null ? 0 : this.department.hashCode());
      result = result * 31 + (this.assistantName == null ? 0 : this.assistantName.hashCode());
      result = result * 31 + (this.leadSource == null ? 0 : this.leadSource.hashCode());
      result = result * 31 + (this.birthdate == null ? 0 : this.birthdate.hashCode());
      result = result * 31 + (this.description == null ? 0 : this.description.hashCode());
      result = result * 31 + (this.ownerId == null ? 0 : this.ownerId.hashCode());
      result = result * 31 + (this.hasOptedOutOfEmail == null ? 0 : this.hasOptedOutOfEmail.hashCode());
      result = result * 31 + (this.hasOptedOutOfFax == null ? 0 : this.hasOptedOutOfFax.hashCode());
      result = result * 31 + (this.doNotCall == null ? 0 : this.doNotCall.hashCode());
      result = result * 31 + (this.createdDate == null ? 0 : this.createdDate.hashCode());
      result = result * 31 + (this.createdById == null ? 0 : this.createdById.hashCode());
      result = result * 31 + (this.lastModifiedDate == null ? 0 : this.lastModifiedDate.hashCode());
      result = result * 31 + (this.lastModifiedById == null ? 0 : this.lastModifiedById.hashCode());
      result = result * 31 + (this.systemModstamp == null ? 0 : this.systemModstamp.hashCode());
      result = result * 31 + (this.lastActivityDate == null ? 0 : this.lastActivityDate.hashCode());
      result = result * 31 + (this.lastCURequestDate == null ? 0 : this.lastCURequestDate.hashCode());
      result = result * 31 + (this.lastCUUpdateDate == null ? 0 : this.lastCUUpdateDate.hashCode());
      result = result * 31 + (this.lastViewedDate == null ? 0 : this.lastViewedDate.hashCode());
      result = result * 31 + (this.lastReferencedDate == null ? 0 : this.lastReferencedDate.hashCode());
      result = result * 31 + (this.emailBouncedReason == null ? 0 : this.emailBouncedReason.hashCode());
      result = result * 31 + (this.emailBouncedDate == null ? 0 : this.emailBouncedDate.hashCode());
      result = result * 31 + (this.isEmailBounced == null ? 0 : this.isEmailBounced.hashCode());
      result = result * 31 + (this.photoUrl == null ? 0 : this.photoUrl.hashCode());
      result = result * 31 + (this.jigsaw == null ? 0 : this.jigsaw.hashCode());
      result = result * 31 + (this.jigsawContactId == null ? 0 : this.jigsawContactId.hashCode());
      result = result * 31 + (this.extId == null ? 0 : this.extId.hashCode());
      result = result * 31 + (this.gender == null ? 0 : this.gender.hashCode());
      result = result * 31 + (this.globalBoschIdEmail == null ? 0 : this.globalBoschIdEmail.hashCode());
      result = result * 31 + (this.language == null ? 0 : this.language.hashCode());
      result = result * 31 + (this.mainBikeDealer == null ? 0 : this.mainBikeDealer.hashCode());
      result = result * 31 + (this.nameDuplicateSelection == null ? 0 : this.nameDuplicateSelection.hashCode());
      result = result * 31 + (this.portalRoles == null ? 0 : this.portalRoles.hashCode());
      result = result * 31 + (this.termsAndConditionsAcceptedOn == null ? 0 : this.termsAndConditionsAcceptedOn.hashCode());
      result = result * 31 + (this.accountShippingAddress == null ? 0 : this.accountShippingAddress.hashCode());
      result = result * 31 + (this.ciamFederationId == null ? 0 : this.ciamFederationId.hashCode());
      result = result * 31 + (this.contactConsumerSource == null ? 0 : this.contactConsumerSource.hashCode());
      result = result * 31 + (this.contactType == null ? 0 : this.contactType.hashCode());
      result = result * 31 + (this.dealerPortalAdmin == null ? 0 : this.dealerPortalAdmin.hashCode());
      result = result * 31 + (this.emailNewsletter == null ? 0 : this.emailNewsletter.hashCode());
      result = result * 31 + (this.hasWebBasedTraining == null ? 0 : this.hasWebBasedTraining.hashCode());
      result = result * 31 + (this.jobTitle == null ? 0 : this.jobTitle.hashCode());
      result = result * 31 + (this.newsletterChangedOn == null ? 0 : this.newsletterChangedOn.hashCode());
      result = result * 31 + (this.obcTransmissionDate == null ? 0 : this.obcTransmissionDate.hashCode());
      result = result * 31 + (this.servicePartnerAccountNumber == null ? 0 : this.servicePartnerAccountNumber.hashCode());
      result = result * 31 + (this.anonymizeDate == null ? 0 : this.anonymizeDate.hashCode());
      result = result * 31 + (this.checkPortalUser == null ? 0 : this.checkPortalUser.hashCode());
      result = result * 31 + (this.contactStatus == null ? 0 : this.contactStatus.hashCode());
      result = result * 31 + (this.dynamicsContactId == null ? 0 : this.dynamicsContactId.hashCode());
      result = result * 31 + (this.isAnonymized == null ? 0 : this.isAnonymized.hashCode());
      result = result * 31 + (this.lastLogin == null ? 0 : this.lastLogin.hashCode());
      result = result * 31 + (this.portalIdmRole == null ? 0 : this.portalIdmRole.hashCode());
      result = result * 31 + (this.portalUserError == null ? 0 : this.portalUserError.hashCode());
      result = result * 31 + (this.portalUser == null ? 0 : this.portalUser.hashCode());
      return result * 31 + (this.reasonForInactivity == null ? 0 : this.reasonForInactivity.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Contact var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDeleted, var2.isDeleted)) {
         return false;
      } else if (!Intrinsics.areEqual(this.masterRecordId, var2.masterRecordId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.accountId, var2.accountId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isPersonAccount, var2.isPersonAccount)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastName, var2.lastName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.firstName, var2.firstName)) {
         return false;
      } else if (this.salutation != var2.salutation) {
         return false;
      } else if (!Intrinsics.areEqual(this.middleName, var2.middleName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.suffix, var2.suffix)) {
         return false;
      } else if (!Intrinsics.areEqual(this.name, var2.name)) {
         return false;
      } else if (!Intrinsics.areEqual(this.otherStreet, var2.otherStreet)) {
         return false;
      } else if (!Intrinsics.areEqual(this.otherCity, var2.otherCity)) {
         return false;
      } else if (!Intrinsics.areEqual(this.otherState, var2.otherState)) {
         return false;
      } else if (!Intrinsics.areEqual(this.otherPostalCode, var2.otherPostalCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.otherCountry, var2.otherCountry)) {
         return false;
      } else if (this.otherStateCode != var2.otherStateCode) {
         return false;
      } else if (this.otherCountryCode != var2.otherCountryCode) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.otherLatitude, (Object)var2.otherLatitude)) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.otherLongitude, (Object)var2.otherLongitude)) {
         return false;
      } else if (this.otherGeocodeAccuracy != var2.otherGeocodeAccuracy) {
         return false;
      } else if (!Intrinsics.areEqual(this.otherAddress, var2.otherAddress)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mailingStreet, var2.mailingStreet)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mailingCity, var2.mailingCity)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mailingState, var2.mailingState)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mailingPostalCode, var2.mailingPostalCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mailingCountry, var2.mailingCountry)) {
         return false;
      } else if (this.mailingStateCode != var2.mailingStateCode) {
         return false;
      } else if (this.mailingCountryCode != var2.mailingCountryCode) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.mailingLatitude, (Object)var2.mailingLatitude)) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.mailingLongitude, (Object)var2.mailingLongitude)) {
         return false;
      } else if (this.mailingGeocodeAccuracy != var2.mailingGeocodeAccuracy) {
         return false;
      } else if (!Intrinsics.areEqual(this.mailingAddress, var2.mailingAddress)) {
         return false;
      } else if (!Intrinsics.areEqual(this.phone, var2.phone)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fax, var2.fax)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mobilePhone, var2.mobilePhone)) {
         return false;
      } else if (!Intrinsics.areEqual(this.homePhone, var2.homePhone)) {
         return false;
      } else if (!Intrinsics.areEqual(this.otherPhone, var2.otherPhone)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assistantPhone, var2.assistantPhone)) {
         return false;
      } else if (!Intrinsics.areEqual(this.reportsToId, var2.reportsToId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.email, var2.email)) {
         return false;
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.department, var2.department)) {
         return false;
      } else if (!Intrinsics.areEqual(this.assistantName, var2.assistantName)) {
         return false;
      } else if (this.leadSource != var2.leadSource) {
         return false;
      } else if (!Intrinsics.areEqual(this.birthdate, var2.birthdate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.description, var2.description)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ownerId, var2.ownerId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hasOptedOutOfEmail, var2.hasOptedOutOfEmail)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hasOptedOutOfFax, var2.hasOptedOutOfFax)) {
         return false;
      } else if (!Intrinsics.areEqual(this.doNotCall, var2.doNotCall)) {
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
      } else if (!Intrinsics.areEqual(this.lastActivityDate, var2.lastActivityDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastCURequestDate, var2.lastCURequestDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastCUUpdateDate, var2.lastCUUpdateDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastViewedDate, var2.lastViewedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastReferencedDate, var2.lastReferencedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.emailBouncedReason, var2.emailBouncedReason)) {
         return false;
      } else if (!Intrinsics.areEqual(this.emailBouncedDate, var2.emailBouncedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isEmailBounced, var2.isEmailBounced)) {
         return false;
      } else if (!Intrinsics.areEqual(this.photoUrl, var2.photoUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.jigsaw, var2.jigsaw)) {
         return false;
      } else if (!Intrinsics.areEqual(this.jigsawContactId, var2.jigsawContactId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.extId, var2.extId)) {
         return false;
      } else if (this.gender != var2.gender) {
         return false;
      } else if (!Intrinsics.areEqual(this.globalBoschIdEmail, var2.globalBoschIdEmail)) {
         return false;
      } else if (this.language != var2.language) {
         return false;
      } else if (!Intrinsics.areEqual(this.mainBikeDealer, var2.mainBikeDealer)) {
         return false;
      } else if (!Intrinsics.areEqual(this.nameDuplicateSelection, var2.nameDuplicateSelection)) {
         return false;
      } else if (this.portalRoles != var2.portalRoles) {
         return false;
      } else if (!Intrinsics.areEqual(this.termsAndConditionsAcceptedOn, var2.termsAndConditionsAcceptedOn)) {
         return false;
      } else if (!Intrinsics.areEqual(this.accountShippingAddress, var2.accountShippingAddress)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ciamFederationId, var2.ciamFederationId)) {
         return false;
      } else if (this.contactConsumerSource != var2.contactConsumerSource) {
         return false;
      } else if (this.contactType != var2.contactType) {
         return false;
      } else if (!Intrinsics.areEqual(this.dealerPortalAdmin, var2.dealerPortalAdmin)) {
         return false;
      } else if (!Intrinsics.areEqual(this.emailNewsletter, var2.emailNewsletter)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hasWebBasedTraining, var2.hasWebBasedTraining)) {
         return false;
      } else if (this.jobTitle != var2.jobTitle) {
         return false;
      } else if (!Intrinsics.areEqual(this.newsletterChangedOn, var2.newsletterChangedOn)) {
         return false;
      } else if (!Intrinsics.areEqual(this.obcTransmissionDate, var2.obcTransmissionDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.servicePartnerAccountNumber, var2.servicePartnerAccountNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.anonymizeDate, var2.anonymizeDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.checkPortalUser, var2.checkPortalUser)) {
         return false;
      } else if (this.contactStatus != var2.contactStatus) {
         return false;
      } else if (!Intrinsics.areEqual(this.dynamicsContactId, var2.dynamicsContactId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isAnonymized, var2.isAnonymized)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastLogin, var2.lastLogin)) {
         return false;
      } else if (!Intrinsics.areEqual(this.portalIdmRole, var2.portalIdmRole)) {
         return false;
      } else if (!Intrinsics.areEqual(this.portalUserError, var2.portalUserError)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.portalUser, var2.portalUser) ? false : this.reasonForInactivity == var2.reasonForInactivity;
      }
   }

   public Contact() {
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
         -1,
         null
      );
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactConsumerSource;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "appReview",
            "bdp",
            "cobiApp",
            "contactForm",
            "email",
            "flowApp",
            "ibdPortal",
            "import",
            "manual",
            "migrationDynamics2021",
            "pcTool",
            "phone",
            "post",
            "socialMedia",
            "bdp-service-case-SP-client"
      }
   )
   public enum ContactConsumerSource {
      @Json(name = "AppReview")
      appReview("AppReview"),
      @Json(name = "Bdp")
      bdp("Bdp"),
      @Json(name = "CobiApp")
      cobiApp("CobiApp"),
      @Json(name = "ContactForm")
      contactForm("ContactForm"),
      @Json(name = "Email")
      email("Email"),
      @Json(name = "FlowApp")
      flowApp("FlowApp"),
      @Json(name = "IbdPortal")
      ibdPortal("IbdPortal"),
      @Json(name = "Import")
      import_("Import"),
      @Json(name = "Manual")
      manual("Manual"),
      @Json(name = "MigrationDynamics2021")
      migrationDynamics2021("MigrationDynamics2021"),
      @Json(name = "PcTool")
      pcTool("PcTool"),
      @Json(name = "Phone")
      phone("Phone"),
      @Json(name = "Post")
      post("Post"),
      @Json(name = "SocialMedia")
      socialMedia("SocialMedia");

      @NotNull
      private final String value;
      private static final Contact.ContactConsumerSource[] $VALUES = $values();

      ContactConsumerSource(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.ContactConsumerSource[] $values() {
         return new Contact.ContactConsumerSource[]{
            appReview, bdp, cobiApp, contactForm, email, flowApp, ibdPortal, import_, manual, migrationDynamics2021, pcTool, phone, post, socialMedia
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactStatus;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "active",
            "inactive",
            "bdp-service-case-SP-client"
      }
   )
   public enum ContactStatus {
      @Json(name = "Active")
      active("Active"),
      @Json(name = "Inactive")
      inactive("Inactive");

      @NotNull
      private final String value;
      private static final Contact.ContactStatus[] $VALUES = $values();

      ContactStatus(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.ContactStatus[] $values() {
         return new Contact.ContactStatus[]{active, inactive};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ContactType;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "ibdAdmin",
            "ibdUser",
            "ibdOnlineAdmin",
            "ibdOnlineUser",
            "organizationAdmin",
            "organizationUser",
            "educationalAdmin",
            "educationalUser",
            "privateLabelAdmin",
            "privateLabelUser",
            "distributorAdmin",
            "distributorUser",
            "bdp-service-case-SP-client"
      }
   )
   public enum ContactType {
      @Json(name = "IbdAdmin")
      ibdAdmin("IbdAdmin"),
      @Json(name = "IbdUser")
      ibdUser("IbdUser"),
      @Json(name = "IbdOnlineAdmin")
      ibdOnlineAdmin("IbdOnlineAdmin"),
      @Json(name = "IbdOnlineUser")
      ibdOnlineUser("IbdOnlineUser"),
      @Json(name = "OrganizationAdmin")
      organizationAdmin("OrganizationAdmin"),
      @Json(name = "OrganizationUser")
      organizationUser("OrganizationUser"),
      @Json(name = "EducationalAdmin")
      educationalAdmin("EducationalAdmin"),
      @Json(name = "EducationalUser")
      educationalUser("EducationalUser"),
      @Json(name = "PrivateLabelAdmin")
      privateLabelAdmin("PrivateLabelAdmin"),
      @Json(name = "PrivateLabelUser")
      privateLabelUser("PrivateLabelUser"),
      @Json(name = "DistributorAdmin")
      distributorAdmin("DistributorAdmin"),
      @Json(name = "DistributorUser")
      distributorUser("DistributorUser");

      @NotNull
      private final String value;
      private static final Contact.ContactType[] $VALUES = $values();

      ContactType(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.ContactType[] $values() {
         return new Contact.ContactType[]{
            ibdAdmin,
            ibdUser,
            ibdOnlineAdmin,
            ibdOnlineUser,
            organizationAdmin,
            organizationUser,
            educationalAdmin,
            educationalUser,
            privateLabelAdmin,
            privateLabelUser,
            distributorAdmin,
            distributorUser
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Gender;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "male",
            "female",
            "neuter",
            "bdp-service-case-SP-client"
      }
   )
   public enum Gender {
      @Json(name = "Male")
      male("Male"),
      @Json(name = "Female")
      female("Female"),
      @Json(name = "Neuter")
      neuter("Neuter");

      @NotNull
      private final String value;
      private static final Contact.Gender[] $VALUES = $values();

      Gender(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.Gender[] $values() {
         return new Contact.Gender[]{male, female, neuter};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015\u00a8\u0006\u0016",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$JobTitle;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "accountReceivables",
            "administrationBackoffice",
            "engineer",
            "it",
            "legal",
            "marketing",
            "ownerManagingDirector",
            "productDevelopment",
            "purchaser",
            "representativeOe",
            "salesEmployee",
            "salesLeader",
            "workshopEmployee",
            "workshopLeader",
            "other",
            "bdp-service-case-SP-client"
      }
   )
   public enum JobTitle {
      @Json(name = "AccountReceivables")
      accountReceivables("AccountReceivables"),
      @Json(name = "AdministrationBackoffice")
      administrationBackoffice("AdministrationBackoffice"),
      @Json(name = "Engineer")
      engineer("Engineer"),
      @Json(name = "It")
      it("It"),
      @Json(name = "Legal")
      legal("Legal"),
      @Json(name = "Marketing")
      marketing("Marketing"),
      @Json(name = "OwnerManagingDirector")
      ownerManagingDirector("OwnerManagingDirector"),
      @Json(name = "ProductDevelopment")
      productDevelopment("ProductDevelopment"),
      @Json(name = "Purchaser")
      purchaser("Purchaser"),
      @Json(name = "RepresentativeOe")
      representativeOe("RepresentativeOe"),
      @Json(name = "SalesEmployee")
      salesEmployee("SalesEmployee"),
      @Json(name = "SalesLeader")
      salesLeader("SalesLeader"),
      @Json(name = "WorkshopEmployee")
      workshopEmployee("WorkshopEmployee"),
      @Json(name = "WorkshopLeader")
      workshopLeader("WorkshopLeader"),
      @Json(name = "Other")
      other("Other");

      @NotNull
      private final String value;
      private static final Contact.JobTitle[] $VALUES = $values();

      JobTitle(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.JobTitle[] $values() {
         return new Contact.JobTitle[]{
            accountReceivables,
            administrationBackoffice,
            engineer,
            it,
            legal,
            marketing,
            ownerManagingDirector,
            productDevelopment,
            purchaser,
            representativeOe,
            salesEmployee,
            salesLeader,
            workshopEmployee,
            workshopLeader,
            other
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Language;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "cz",
            "dk",
            "nl",
            "en",
            "fi",
            "fr",
            "de",
            "it",
            "ja",
            "ko",
            "no",
            "other",
            "pl",
            "pt",
            "es",
            "se",
            "bdp-service-case-SP-client"
      }
   )
   public enum Language {
      @Json(name = "cz")
      cz("cz"),
      @Json(name = "dk")
      dk("dk"),
      @Json(name = "nl")
      nl("nl"),
      @Json(name = "en")
      en("en"),
      @Json(name = "fi")
      fi("fi"),
      @Json(name = "fr")
      fr("fr"),
      @Json(name = "de")
      de("de"),
      @Json(name = "it")
      it("it"),
      @Json(name = "ja")
      ja("ja"),
      @Json(name = "ko")
      ko("ko"),
      @Json(name = "no")
      no("no"),
      @Json(name = "Other")
      other("Other"),
      @Json(name = "pl")
      pl("pl"),
      @Json(name = "pt")
      pt("pt"),
      @Json(name = "es")
      es("es"),
      @Json(name = "se")
      se("se");

      @NotNull
      private final String value;
      private static final Contact.Language[] $VALUES = $values();

      Language(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.Language[] $values() {
         return new Contact.Language[]{cz, dk, nl, en, fi, fr, de, it, ja, ko, no, other, pl, pt, es, se};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$LeadSource;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "ibdPortal",
            "import",
            "manual",
            "migrationDynamics2021",
            "bdp-service-case-SP-client"
      }
   )
   public enum LeadSource {
      @Json(name = "IbdPortal")
      ibdPortal("IbdPortal"),
      @Json(name = "Import")
      import_("Import"),
      @Json(name = "Manual")
      manual("Manual"),
      @Json(name = "MigrationDynamics2021")
      migrationDynamics2021("MigrationDynamics2021");

      @NotNull
      private final String value;
      private static final Contact.LeadSource[] $VALUES = $values();

      LeadSource(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.LeadSource[] $values() {
         return new Contact.LeadSource[]{ibdPortal, import_, manual, migrationDynamics2021};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingCountryCode;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aF",
            "aX",
            "zW",
            "bdp-service-case-SP-client"
      }
   )
   public enum MailingCountryCode {
      @Json(name = "AF")
      aF("AF"),
      @Json(name = "AX")
      aX("AX"),
      @Json(name = "ZW")
      zW("ZW");

      @NotNull
      private final String value;
      private static final Contact.MailingCountryCode[] $VALUES = $values();

      MailingCountryCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.MailingCountryCode[] $values() {
         return new Contact.MailingCountryCode[]{aF, aX, zW};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingGeocodeAccuracy;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "address",
            "nearAddress",
            "block",
            "street",
            "extendedZip",
            "zip",
            "neighborhood",
            "city",
            "county",
            "state",
            "unknown",
            "bdp-service-case-SP-client"
      }
   )
   public enum MailingGeocodeAccuracy {
      @Json(name = "Address")
      address("Address"),
      @Json(name = "NearAddress")
      nearAddress("NearAddress"),
      @Json(name = "Block")
      block("Block"),
      @Json(name = "Street")
      street("Street"),
      @Json(name = "ExtendedZip")
      extendedZip("ExtendedZip"),
      @Json(name = "Zip")
      zip("Zip"),
      @Json(name = "Neighborhood")
      neighborhood("Neighborhood"),
      @Json(name = "City")
      city("City"),
      @Json(name = "County")
      county("County"),
      @Json(name = "State")
      state("State"),
      @Json(name = "Unknown")
      unknown("Unknown");

      @NotNull
      private final String value;
      private static final Contact.MailingGeocodeAccuracy[] $VALUES = $values();

      MailingGeocodeAccuracy(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.MailingGeocodeAccuracy[] $values() {
         return new Contact.MailingGeocodeAccuracy[]{address, nearAddress, block, street, extendedZip, zip, neighborhood, city, county, state, unknown};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$MailingStateCode;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aC",
            "aG",
            "_33",
            "bdp-service-case-SP-client"
      }
   )
   public enum MailingStateCode {
      @Json(name = "AC")
      aC("AC"),
      @Json(name = "AG")
      aG("AG"),
      @Json(name = "33")
      _33("33");

      @NotNull
      private final String value;
      private static final Contact.MailingStateCode[] $VALUES = $values();

      MailingStateCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.MailingStateCode[] $values() {
         return new Contact.MailingStateCode[]{aC, aG, _33};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherCountryCode;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aF",
            "aX",
            "aL",
            "zW",
            "bdp-service-case-SP-client"
      }
   )
   public enum OtherCountryCode {
      @Json(name = "AF")
      aF("AF"),
      @Json(name = "AX")
      aX("AX"),
      @Json(name = "AL")
      aL("AL"),
      @Json(name = "ZW")
      zW("ZW");

      @NotNull
      private final String value;
      private static final Contact.OtherCountryCode[] $VALUES = $values();

      OtherCountryCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.OtherCountryCode[] $values() {
         return new Contact.OtherCountryCode[]{aF, aX, aL, zW};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherGeocodeAccuracy;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "address",
            "nearAddress",
            "block",
            "street",
            "extendedZip",
            "zip",
            "neighborhood",
            "city",
            "county",
            "state",
            "unknown",
            "bdp-service-case-SP-client"
      }
   )
   public enum OtherGeocodeAccuracy {
      @Json(name = "Address")
      address("Address"),
      @Json(name = "NearAddress")
      nearAddress("NearAddress"),
      @Json(name = "Block")
      block("Block"),
      @Json(name = "Street")
      street("Street"),
      @Json(name = "ExtendedZip")
      extendedZip("ExtendedZip"),
      @Json(name = "Zip")
      zip("Zip"),
      @Json(name = "Neighborhood")
      neighborhood("Neighborhood"),
      @Json(name = "City")
      city("City"),
      @Json(name = "County")
      county("County"),
      @Json(name = "State")
      state("State"),
      @Json(name = "Unknown")
      unknown("Unknown");

      @NotNull
      private final String value;
      private static final Contact.OtherGeocodeAccuracy[] $VALUES = $values();

      OtherGeocodeAccuracy(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.OtherGeocodeAccuracy[] $values() {
         return new Contact.OtherGeocodeAccuracy[]{address, nearAddress, block, street, extendedZip, zip, neighborhood, city, county, state, unknown};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$OtherStateCode;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aC",
            "aG",
            "_33",
            "bdp-service-case-SP-client"
      }
   )
   public enum OtherStateCode {
      @Json(name = "AC")
      aC("AC"),
      @Json(name = "AG")
      aG("AG"),
      @Json(name = "33")
      _33("33");

      @NotNull
      private final String value;
      private static final Contact.OtherStateCode[] $VALUES = $values();

      OtherStateCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.OtherStateCode[] $values() {
         return new Contact.OtherStateCode[]{aC, aG, _33};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$PortalRoles;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "administrator",
            "shopUser",
            "notDefined",
            "bdp-service-case-SP-client"
      }
   )
   public enum PortalRoles {
      @Json(name = "Administrator")
      administrator("Administrator"),
      @Json(name = "ShopUser")
      shopUser("ShopUser"),
      @Json(name = "NotDefined")
      notDefined("NotDefined");

      @NotNull
      private final String value;
      private static final Contact.PortalRoles[] $VALUES = $values();

      PortalRoles(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.PortalRoles[] $values() {
         return new Contact.PortalRoles[]{administrator, shopUser, notDefined};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$ReasonForInactivity;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "duplikatDuplicate",
            "geschlossenClosed",
            "andereOther",
            "bdp-service-case-SP-client"
      }
   )
   public enum ReasonForInactivity {
      @Json(name = "DuplikatDuplicate")
      duplikatDuplicate("DuplikatDuplicate"),
      @Json(name = "GeschlossenClosed")
      geschlossenClosed("GeschlossenClosed"),
      @Json(name = "AndereOther")
      andereOther("AndereOther");

      @NotNull
      private final String value;
      private static final Contact.ReasonForInactivity[] $VALUES = $values();

      ReasonForInactivity(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.ReasonForInactivity[] $values() {
         return new Contact.ReasonForInactivity[]{duplikatDuplicate, geschlossenClosed, andereOther};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Contact$Salutation;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "mrPeriod",
            "msPeriod",
            "mrsPeriod",
            "drPeriod",
            "profPeriod",
            "bdp-service-case-SP-client"
      }
   )
   public enum Salutation {
      @Json(name = "Mr.")
      mrPeriod("Mr."),
      @Json(name = "Ms.")
      msPeriod("Ms."),
      @Json(name = "Mrs.")
      mrsPeriod("Mrs."),
      @Json(name = "Dr.")
      drPeriod("Dr."),
      @Json(name = "Prof.")
      profPeriod("Prof.");

      @NotNull
      private final String value;
      private static final Contact.Salutation[] $VALUES = $values();

      Salutation(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Contact.Salutation[] $values() {
         return new Contact.Salutation[]{mrPeriod, msPeriod, mrsPeriod, drPeriod, profPeriod};
      }
   }
}
