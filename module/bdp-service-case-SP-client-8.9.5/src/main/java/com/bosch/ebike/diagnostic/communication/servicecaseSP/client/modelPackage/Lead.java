package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.modelPackage;

import com.squareup.moshi.Json;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00ad\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b\u00bf\u0001\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u001e\u00ac\u0002\u00ad\u0002\u00ae\u0002\u00af\u0002\u00b0\u0002\u00b1\u0002\u00b2\u0002\u00b3\u0002\u00b4\u0002\u00b5\u0002\u00b6\u0002\u00b7\u0002\u00b8\u0002\u00b9\u0002\u00ba\u0002B\u00fb\u0007\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010&\u001a\u0004\u0018\u00010'\u0012\n\b\u0003\u0010(\u001a\u0004\u0018\u00010)\u0012\n\b\u0003\u0010*\u001a\u0004\u0018\u00010+\u0012\n\b\u0003\u0010,\u001a\u0004\u0018\u00010-\u0012\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00100\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00101\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u00102\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u00103\u001a\u0004\u0018\u000104\u0012\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u00108\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u00109\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010:\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010;\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010=\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010>\u001a\u0004\u0018\u000104\u0012\n\b\u0003\u0010?\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010@\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010A\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010B\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010C\u001a\u0004\u0018\u000104\u0012\n\b\u0003\u0010D\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010E\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010F\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010G\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010I\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010J\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010K\u001a\u0004\u0018\u00010L\u0012\n\b\u0003\u0010M\u001a\u0004\u0018\u00010N\u0012\n\b\u0003\u0010O\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010P\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010Q\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010R\u001a\u0004\u0018\u00010S\u0012\n\b\u0003\u0010T\u001a\u0004\u0018\u00010U\u0012\n\b\u0003\u0010V\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0003\u0010W\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010Y\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010Z\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010[\u001a\u0004\u0018\u00010\\\u0012\n\b\u0003\u0010]\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010^\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010_\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010`\u001a\u0004\u0018\u00010a\u0012\n\b\u0003\u0010b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010c\u001a\u0004\u0018\u00010d\u0012\u0010\b\u0003\u0010e\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010f\u0012\u0010\b\u0003\u0010h\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010f\u0012\u0010\b\u0003\u0010i\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010f\u00a2\u0006\u0002\u0010kJ\f\u0010\u00d2\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d3\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d5\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d6\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d7\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d8\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00d9\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00da\u0001\u001a\u0004\u0018\u00010\u0016H\u00c6\u0003J\f\u0010\u00db\u0001\u001a\u0004\u0018\u00010\u0018H\u00c6\u0003J\u0012\u0010\u00dc\u0001\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003\u00a2\u0006\u0003\u0010\u00a6\u0001J\u0011\u0010\u00dd\u0001\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\u0012\u0010\u00de\u0001\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003\u00a2\u0006\u0003\u0010\u00a6\u0001J\f\u0010\u00df\u0001\u001a\u0004\u0018\u00010\u001dH\u00c6\u0003J\f\u0010\u00e0\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e1\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e2\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e3\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e5\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e6\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e7\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e8\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00e9\u0001\u001a\u0004\u0018\u00010'H\u00c6\u0003J\f\u0010\u00ea\u0001\u001a\u0004\u0018\u00010)H\u00c6\u0003J\f\u0010\u00eb\u0001\u001a\u0004\u0018\u00010+H\u00c6\u0003J\f\u0010\u00ec\u0001\u001a\u0004\u0018\u00010-H\u00c6\u0003J\f\u0010\u00ed\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ee\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00ef\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00f0\u0001\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\u0011\u0010\u00f1\u0001\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\f\u0010\u00f2\u0001\u001a\u0004\u0018\u000104H\u00c6\u0003J\f\u0010\u00f3\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f4\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f5\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f6\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00f7\u0001\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\f\u0010\u00f8\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00f9\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00fa\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00fb\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00fc\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00fd\u0001\u001a\u0004\u0018\u000104H\u00c6\u0003J\f\u0010\u00fe\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u00ff\u0001\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\u0011\u0010\u0080\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\f\u0010\u0081\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0082\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0083\u0002\u001a\u0004\u0018\u000104H\u00c6\u0003J\f\u0010\u0084\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0085\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0086\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0087\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0089\u0002\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u0011\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\f\u0010\u008b\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008c\u0002\u001a\u0004\u0018\u00010LH\u00c6\u0003J\f\u0010\u008d\u0002\u001a\u0004\u0018\u00010NH\u00c6\u0003J\u0011\u0010\u008e\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\f\u0010\u008f\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0011\u0010\u0090\u0002\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010rJ\f\u0010\u0091\u0002\u001a\u0004\u0018\u00010SH\u00c6\u0003J\f\u0010\u0092\u0002\u001a\u0004\u0018\u00010UH\u00c6\u0003J\u0012\u0010\u0093\u0002\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003\u00a2\u0006\u0003\u0010\u00a6\u0001J\f\u0010\u0094\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0095\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0096\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0097\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0098\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0099\u0002\u001a\u0004\u0018\u00010\\H\u00c6\u0003J\f\u0010\u009a\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009d\u0002\u001a\u0004\u0018\u00010aH\u00c6\u0003J\f\u0010\u009e\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u009f\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u00a0\u0002\u001a\u0004\u0018\u00010dH\u00c6\u0003J\u0012\u0010\u00a1\u0002\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010fH\u00c6\u0003J\u0012\u0010\u00a2\u0002\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010fH\u00c6\u0003J\u0012\u0010\u00a3\u0002\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010fH\u00c6\u0003J\f\u0010\u00a4\u0002\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0086\b\u0010\u00a5\u0002\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00162\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00182\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010&\u001a\u0004\u0018\u00010'2\n\b\u0003\u0010(\u001a\u0004\u0018\u00010)2\n\b\u0003\u0010*\u001a\u0004\u0018\u00010+2\n\b\u0003\u0010,\u001a\u0004\u0018\u00010-2\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00100\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u00102\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u00103\u001a\u0004\u0018\u0001042\n\b\u0003\u00105\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00107\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u00108\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u00109\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010:\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010;\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010=\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010>\u001a\u0004\u0018\u0001042\n\b\u0003\u0010?\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010@\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010A\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010B\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010C\u001a\u0004\u0018\u0001042\n\b\u0003\u0010D\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010E\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010F\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010G\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010I\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010J\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010K\u001a\u0004\u0018\u00010L2\n\b\u0003\u0010M\u001a\u0004\u0018\u00010N2\n\b\u0003\u0010O\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010P\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010Q\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010R\u001a\u0004\u0018\u00010S2\n\b\u0003\u0010T\u001a\u0004\u0018\u00010U2\n\b\u0003\u0010V\u001a\u0004\u0018\u00010\u001a2\n\b\u0003\u0010W\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010X\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010Y\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010Z\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010[\u001a\u0004\u0018\u00010\\2\n\b\u0003\u0010]\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010^\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010_\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010`\u001a\u0004\u0018\u00010a2\n\b\u0003\u0010b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010c\u001a\u0004\u0018\u00010d2\u0010\b\u0003\u0010e\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010f2\u0010\b\u0003\u0010h\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010f2\u0010\b\u0003\u0010i\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010fH\u00c6\u0001\u00a2\u0006\u0003\u0010\u00a6\u0002J\u0015\u0010\u00a7\u0002\u001a\u00020\u00052\t\u0010\u00a8\u0002\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u000b\u0010\u00a9\u0002\u001a\u00030\u00aa\u0002H\u00d6\u0001J\n\u0010\u00ab\u0002\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010`\u001a\u0004\u0018\u00010a\u00a2\u0006\b\n\u0000\u001a\u0004\bl\u0010mR\u0013\u0010_\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bn\u0010oR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bp\u0010oR\u0015\u0010I\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010s\u001a\u0004\bq\u0010rR\u0013\u0010.\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bt\u0010oR\u0019\u0010h\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010f\u00a2\u0006\b\n\u0000\u001a\u0004\bu\u0010vR\u0013\u0010b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bw\u0010oR\u0013\u0010J\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bx\u0010oR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\by\u0010oR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bz\u0010oR\u0013\u0010K\u001a\u0004\u0018\u00010L\u00a2\u0006\b\n\u0000\u001a\u0004\b{\u0010|R\u0013\u00105\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b}\u0010oR\u0013\u00106\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b~\u0010oR\u0014\u00103\u001a\u0004\u0018\u000104\u00a2\u0006\t\n\u0000\u001a\u0005\b\u007f\u0010\u0080\u0001R\u0014\u00107\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010oR\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010oR\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0014\u0010:\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010oR\u0014\u00109\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010oR\u0016\u0010O\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u000b\n\u0002\u0010s\u001a\u0005\b\u0087\u0001\u0010rR\u0015\u0010M\u001a\u0004\u0018\u00010N\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0014\u0010%\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010oR\u0016\u0010?\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u000b\n\u0002\u0010s\u001a\u0005\b\u008b\u0001\u0010rR\u0014\u0010\"\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010oR\u0014\u0010H\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010oR\u0014\u0010G\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010oR\u001a\u0010i\u001a\n\u0012\u0004\u0012\u00020j\u0018\u00010f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010vR\u0014\u0010!\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010oR\u0014\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010oR\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0014\u0010P\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010oR\u0016\u00101\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u000b\n\u0002\u0010s\u001a\u0005\b\u0095\u0001\u0010rR\u0016\u0010@\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u000b\n\u0002\u0010s\u001a\u0005\b\u0096\u0001\u0010rR\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010oR\u0015\u0010*\u001a\u0004\u0018\u00010+\u00a2\u0006\n\n\u0000\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0015\u00102\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010s\u001a\u0004\b2\u0010rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010s\u001a\u0004\b\u0004\u0010rR\u0015\u00108\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010s\u001a\u0004\b8\u0010rR\u0014\u0010E\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009a\u0001\u0010oR\u0014\u0010F\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010oR\u0015\u0010c\u001a\u0004\u0018\u00010d\u00a2\u0006\n\n\u0000\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0015\u0010>\u001a\u0004\u0018\u000104\u00a2\u0006\n\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u0080\u0001R\u0014\u0010<\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010oR\u0014\u0010;\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a0\u0001\u0010oR\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a1\u0001\u0010oR\u0014\u0010B\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a2\u0001\u0010oR\u0015\u0010C\u001a\u0004\u0018\u000104\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00a3\u0001\u0010\u0080\u0001R\u0014\u0010A\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a4\u0001\u0010oR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\r\n\u0003\u0010\u00a7\u0001\u001a\u0006\b\u00a5\u0001\u0010\u00a6\u0001R\u0015\u0010&\u001a\u0004\u0018\u00010'\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00a8\u0001\u0010\u00a9\u0001R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\r\n\u0003\u0010\u00a7\u0001\u001a\u0006\b\u00aa\u0001\u0010\u00a6\u0001R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ab\u0001\u0010oR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ac\u0001\u0010oR\u0014\u0010 \u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u0010oR\u0014\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ae\u0001\u0010oR\u0016\u0010Q\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u000b\n\u0002\u0010s\u001a\u0005\b\u00af\u0001\u0010rR\u0014\u0010/\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b0\u0001\u0010oR\u0014\u00100\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b1\u0001\u0010oR\u0014\u0010D\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b2\u0001\u0010oR\u0014\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b3\u0001\u0010oR\u0014\u0010$\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b4\u0001\u0010oR\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b5\u0001\u0010oR\u0015\u0010R\u001a\u0004\u0018\u00010S\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00b6\u0001\u0010\u00b7\u0001R\u0015\u0010,\u001a\u0004\u0018\u00010-\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00b8\u0001\u0010\u00b9\u0001R\u0015\u0010T\u001a\u0004\u0018\u00010U\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00ba\u0001\u0010\u00bb\u0001R\u0018\u0010V\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\r\n\u0003\u0010\u00a7\u0001\u001a\u0006\b\u00bc\u0001\u0010\u00a6\u0001R\u0014\u0010W\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bd\u0001\u0010oR\u0015\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00be\u0001\u0010\u00bf\u0001R\u0014\u0010X\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c0\u0001\u0010oR\u0014\u0010Y\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c1\u0001\u0010oR\u0014\u0010Z\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c2\u0001\u0010oR\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c3\u0001\u0010oR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00c4\u0001\u0010\u00c5\u0001R\u0015\u0010(\u001a\u0004\u0018\u00010)\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00c6\u0001\u0010\u00c7\u0001R\u0015\u0010[\u001a\u0004\u0018\u00010\\\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00c8\u0001\u0010\u00c9\u0001R\u0014\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ca\u0001\u0010oR\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cb\u0001\u0010oR\u0014\u0010=\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cc\u0001\u0010oR\u0014\u0010]\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cd\u0001\u0010oR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ce\u0001\u0010oR\u001a\u0010e\u001a\n\u0012\u0004\u0012\u00020g\u0018\u00010f\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cf\u0001\u0010vR\u0014\u0010^\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d0\u0001\u0010oR\u0014\u0010#\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d1\u0001\u0010o\u00a8\u0006\u00bb\u0002",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead;",
         "",
         "id",
         "",
         "isDeleted",
         "",
         "masterRecordId",
         "lastName",
         "firstName",
         "salutation",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Salutation;",
         "middleName",
         "suffix",
         "name",
         "title",
         "company",
         "street",
         "city",
         "state",
         "postalCode",
         "country",
         "stateCode",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StateCode;",
         "countryCode",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CountryCode;",
         "latitude",
         "",
         "longitude",
         "geocodeAccuracy",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$GeocodeAccuracy;",
         "address",
         "phone",
         "mobilePhone",
         "fax",
         "email",
         "website",
         "photoUrl",
         "description",
         "leadSource",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$LeadSource;",
         "status",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Status;",
         "industry",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Industry;",
         "rating",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Rating;",
         "annualRevenue",
         "numberOfEmployees",
         "ownerId",
         "hasOptedOutOfEmail",
         "isConverted",
         "convertedDate",
         "Ljava/time/LocalDate;",
         "convertedAccountId",
         "convertedContactId",
         "convertedOpportunityId",
         "isUnreadByOwner",
         "createdDate",
         "createdById",
         "lastModifiedDate",
         "lastModifiedById",
         "systemModstamp",
         "lastActivityDate",
         "doNotCall",
         "hasOptedOutOfFax",
         "lastViewedDate",
         "lastReferencedDate",
         "lastTransferDate",
         "partnerAccountId",
         "jigsaw",
         "jigsawContactId",
         "emailBouncedReason",
         "emailBouncedDate",
         "admin",
         "businessPhone",
         "contactType",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$ContactType;",
         "customCountry",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CustomCountry;",
         "createdFromLead",
         "globalBoschId",
         "newsletter",
         "preferredLanguage",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$PreferredLanguage;",
         "region",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Region;",
         "reopenedCounter",
         "reopenedDateTime",
         "servicePartnerAccountNumber",
         "shopEmail",
         "shopName",
         "statusReason",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StatusReason;",
         "termsConditionsAcceptedOn",
         "vatIdentificationNumber",
         "accountTypeDescription",
         "accountType",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$AccountType;",
         "brands",
         "jobTitle",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$JobTitle;",
         "transactionId",
         "",
         "Ljava/util/UUID;",
         "attachments",
         "externalFileJunctions",
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/ExternalFileJunction;",
         "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Salutation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StateCode;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CountryCode;Ljava/lang/Double;Ljava/lang/Double;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$GeocodeAccuracy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$LeadSource;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Status;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Industry;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Rating;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$ContactType;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CustomCountry;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$PreferredLanguage;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Region;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StatusReason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$AccountType;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$JobTitle;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V",
         "getAccountType",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$AccountType;",
         "getAccountTypeDescription",
         "()Ljava/lang/String;",
         "getAddress",
         "getAdmin",
         "()Ljava/lang/Boolean;",
         "Ljava/lang/Boolean;",
         "getAnnualRevenue",
         "getAttachments",
         "()Ljava/util/List;",
         "getBrands",
         "getBusinessPhone",
         "getCity",
         "getCompany",
         "getContactType",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$ContactType;",
         "getConvertedAccountId",
         "getConvertedContactId",
         "getConvertedDate",
         "()Ljava/time/LocalDate;",
         "getConvertedOpportunityId",
         "getCountry",
         "getCountryCode",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CountryCode;",
         "getCreatedById",
         "getCreatedDate",
         "getCreatedFromLead",
         "getCustomCountry",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CustomCountry;",
         "getDescription",
         "getDoNotCall",
         "getEmail",
         "getEmailBouncedDate",
         "getEmailBouncedReason",
         "getExternalFileJunctions",
         "getFax",
         "getFirstName",
         "getGeocodeAccuracy",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$GeocodeAccuracy;",
         "getGlobalBoschId",
         "getHasOptedOutOfEmail",
         "getHasOptedOutOfFax",
         "getId",
         "getIndustry",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Industry;",
         "getJigsaw",
         "getJigsawContactId",
         "getJobTitle",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$JobTitle;",
         "getLastActivityDate",
         "getLastModifiedById",
         "getLastModifiedDate",
         "getLastName",
         "getLastReferencedDate",
         "getLastTransferDate",
         "getLastViewedDate",
         "getLatitude",
         "()Ljava/lang/Double;",
         "Ljava/lang/Double;",
         "getLeadSource",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$LeadSource;",
         "getLongitude",
         "getMasterRecordId",
         "getMiddleName",
         "getMobilePhone",
         "getName",
         "getNewsletter",
         "getNumberOfEmployees",
         "getOwnerId",
         "getPartnerAccountId",
         "getPhone",
         "getPhotoUrl",
         "getPostalCode",
         "getPreferredLanguage",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$PreferredLanguage;",
         "getRating",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Rating;",
         "getRegion",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Region;",
         "getReopenedCounter",
         "getReopenedDateTime",
         "getSalutation",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Salutation;",
         "getServicePartnerAccountNumber",
         "getShopEmail",
         "getShopName",
         "getState",
         "getStateCode",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StateCode;",
         "getStatus",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Status;",
         "getStatusReason",
         "()Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StatusReason;",
         "getStreet",
         "getSuffix",
         "getSystemModstamp",
         "getTermsConditionsAcceptedOn",
         "getTitle",
         "getTransactionId",
         "getVatIdentificationNumber",
         "getWebsite",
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
         "component9",
         "copy",
         "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Salutation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StateCode;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CountryCode;Ljava/lang/Double;Ljava/lang/Double;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$GeocodeAccuracy;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$LeadSource;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Status;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Industry;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Rating;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/time/LocalDate;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$ContactType;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CustomCountry;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$PreferredLanguage;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Region;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StatusReason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$AccountType;Ljava/lang/String;Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$JobTitle;Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead;",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "AccountType",
         "ContactType",
         "CountryCode",
         "CustomCountry",
         "GeocodeAccuracy",
         "Industry",
         "JobTitle",
         "LeadSource",
         "PreferredLanguage",
         "Rating",
         "Region",
         "Salutation",
         "StateCode",
         "Status",
         "StatusReason",
         "bdp-service-case-SP-client"
   }
)
public final class Lead {
   @Nullable
   private final String id;
   @Nullable
   private final Boolean isDeleted;
   @Nullable
   private final String masterRecordId;
   @Nullable
   private final String lastName;
   @Nullable
   private final String firstName;
   @Nullable
   private final Lead.Salutation salutation;
   @Nullable
   private final String middleName;
   @Nullable
   private final String suffix;
   @Nullable
   private final String name;
   @Nullable
   private final String title;
   @Nullable
   private final String company;
   @Nullable
   private final String street;
   @Nullable
   private final String city;
   @Nullable
   private final String state;
   @Nullable
   private final String postalCode;
   @Nullable
   private final String country;
   @Nullable
   private final Lead.StateCode stateCode;
   @Nullable
   private final Lead.CountryCode countryCode;
   @Nullable
   private final Double latitude;
   @Nullable
   private final Double longitude;
   @Nullable
   private final Lead.GeocodeAccuracy geocodeAccuracy;
   @Nullable
   private final String address;
   @Nullable
   private final String phone;
   @Nullable
   private final String mobilePhone;
   @Nullable
   private final String fax;
   @Nullable
   private final String email;
   @Nullable
   private final String website;
   @Nullable
   private final String photoUrl;
   @Nullable
   private final String description;
   @Nullable
   private final Lead.LeadSource leadSource;
   @Nullable
   private final Lead.Status status;
   @Nullable
   private final Lead.Industry industry;
   @Nullable
   private final Lead.Rating rating;
   @Nullable
   private final String annualRevenue;
   @Nullable
   private final String numberOfEmployees;
   @Nullable
   private final String ownerId;
   @Nullable
   private final Boolean hasOptedOutOfEmail;
   @Nullable
   private final Boolean isConverted;
   @Nullable
   private final LocalDate convertedDate;
   @Nullable
   private final String convertedAccountId;
   @Nullable
   private final String convertedContactId;
   @Nullable
   private final String convertedOpportunityId;
   @Nullable
   private final Boolean isUnreadByOwner;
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
   private final Boolean doNotCall;
   @Nullable
   private final Boolean hasOptedOutOfFax;
   @Nullable
   private final String lastViewedDate;
   @Nullable
   private final String lastReferencedDate;
   @Nullable
   private final LocalDate lastTransferDate;
   @Nullable
   private final String partnerAccountId;
   @Nullable
   private final String jigsaw;
   @Nullable
   private final String jigsawContactId;
   @Nullable
   private final String emailBouncedReason;
   @Nullable
   private final String emailBouncedDate;
   @Nullable
   private final Boolean admin;
   @Nullable
   private final String businessPhone;
   @Nullable
   private final Lead.ContactType contactType;
   @Nullable
   private final Lead.CustomCountry customCountry;
   @Nullable
   private final Boolean createdFromLead;
   @Nullable
   private final String globalBoschId;
   @Nullable
   private final Boolean newsletter;
   @Nullable
   private final Lead.PreferredLanguage preferredLanguage;
   @Nullable
   private final Lead.Region region;
   @Nullable
   private final Double reopenedCounter;
   @Nullable
   private final String reopenedDateTime;
   @Nullable
   private final String servicePartnerAccountNumber;
   @Nullable
   private final String shopEmail;
   @Nullable
   private final String shopName;
   @Nullable
   private final Lead.StatusReason statusReason;
   @Nullable
   private final String termsConditionsAcceptedOn;
   @Nullable
   private final String vatIdentificationNumber;
   @Nullable
   private final String accountTypeDescription;
   @Nullable
   private final Lead.AccountType accountType;
   @Nullable
   private final String brands;
   @Nullable
   private final Lead.JobTitle jobTitle;
   @Nullable
   private final List<UUID> transactionId;
   @Nullable
   private final List<UUID> attachments;
   @Nullable
   private final List<ExternalFileJunction> externalFileJunctions;

   public Lead(
      @Json(name = "id") @Nullable String id,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "masterRecordId") @Nullable String masterRecordId,
      @Json(name = "lastName") @Nullable String lastName,
      @Json(name = "firstName") @Nullable String firstName,
      @Json(name = "salutation") @Nullable Lead.Salutation salutation,
      @Json(name = "middleName") @Nullable String middleName,
      @Json(name = "suffix") @Nullable String suffix,
      @Json(name = "name") @Nullable String name,
      @Json(name = "title") @Nullable String title,
      @Json(name = "company") @Nullable String company,
      @Json(name = "street") @Nullable String street,
      @Json(name = "city") @Nullable String city,
      @Json(name = "state") @Nullable String state,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "country") @Nullable String country,
      @Json(name = "stateCode") @Nullable Lead.StateCode stateCode,
      @Json(name = "countryCode") @Nullable Lead.CountryCode countryCode,
      @Json(name = "latitude") @Nullable Double latitude,
      @Json(name = "longitude") @Nullable Double longitude,
      @Json(name = "geocodeAccuracy") @Nullable Lead.GeocodeAccuracy geocodeAccuracy,
      @Json(name = "address") @Nullable String address,
      @Json(name = "phone") @Nullable String phone,
      @Json(name = "mobilePhone") @Nullable String mobilePhone,
      @Json(name = "fax") @Nullable String fax,
      @Json(name = "email") @Nullable String email,
      @Json(name = "website") @Nullable String website,
      @Json(name = "photoUrl") @Nullable String photoUrl,
      @Json(name = "description") @Nullable String description,
      @Json(name = "leadSource") @Nullable Lead.LeadSource leadSource,
      @Json(name = "status") @Nullable Lead.Status status,
      @Json(name = "industry") @Nullable Lead.Industry industry,
      @Json(name = "rating") @Nullable Lead.Rating rating,
      @Json(name = "annualRevenue") @Nullable String annualRevenue,
      @Json(name = "numberOfEmployees") @Nullable String numberOfEmployees,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "hasOptedOutOfEmail") @Nullable Boolean hasOptedOutOfEmail,
      @Json(name = "isConverted") @Nullable Boolean isConverted,
      @Json(name = "convertedDate") @Nullable LocalDate convertedDate,
      @Json(name = "convertedAccountId") @Nullable String convertedAccountId,
      @Json(name = "convertedContactId") @Nullable String convertedContactId,
      @Json(name = "convertedOpportunityId") @Nullable String convertedOpportunityId,
      @Json(name = "isUnreadByOwner") @Nullable Boolean isUnreadByOwner,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "lastActivityDate") @Nullable LocalDate lastActivityDate,
      @Json(name = "doNotCall") @Nullable Boolean doNotCall,
      @Json(name = "hasOptedOutOfFax") @Nullable Boolean hasOptedOutOfFax,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "lastTransferDate") @Nullable LocalDate lastTransferDate,
      @Json(name = "partnerAccountId") @Nullable String partnerAccountId,
      @Json(name = "jigsaw") @Nullable String jigsaw,
      @Json(name = "jigsawContactId") @Nullable String jigsawContactId,
      @Json(name = "emailBouncedReason") @Nullable String emailBouncedReason,
      @Json(name = "emailBouncedDate") @Nullable String emailBouncedDate,
      @Json(name = "admin") @Nullable Boolean admin,
      @Json(name = "businessPhone") @Nullable String businessPhone,
      @Json(name = "contactType") @Nullable Lead.ContactType contactType,
      @Json(name = "customCountry") @Nullable Lead.CustomCountry customCountry,
      @Json(name = "createdFromLead") @Nullable Boolean createdFromLead,
      @Json(name = "globalBoschId") @Nullable String globalBoschId,
      @Json(name = "newsletter") @Nullable Boolean newsletter,
      @Json(name = "preferredLanguage") @Nullable Lead.PreferredLanguage preferredLanguage,
      @Json(name = "region") @Nullable Lead.Region region,
      @Json(name = "reopenedCounter") @Nullable Double reopenedCounter,
      @Json(name = "reopenedDateTime") @Nullable String reopenedDateTime,
      @Json(name = "servicePartnerAccountNumber") @Nullable String servicePartnerAccountNumber,
      @Json(name = "shopEmail") @Nullable String shopEmail,
      @Json(name = "shopName") @Nullable String shopName,
      @Json(name = "statusReason") @Nullable Lead.StatusReason statusReason,
      @Json(name = "termsConditionsAcceptedOn") @Nullable String termsConditionsAcceptedOn,
      @Json(name = "vatIdentificationNumber") @Nullable String vatIdentificationNumber,
      @Json(name = "accountTypeDescription") @Nullable String accountTypeDescription,
      @Json(name = "accountType") @Nullable Lead.AccountType accountType,
      @Json(name = "brands") @Nullable String brands,
      @Json(name = "jobTitle") @Nullable Lead.JobTitle jobTitle,
      @Json(name = "transactionId") @Nullable List<UUID> transactionId,
      @Json(name = "attachments") @Nullable List<UUID> attachments,
      @Json(name = "externalFileJunctions") @Nullable List<ExternalFileJunction> externalFileJunctions
   ) {
      this.id = id;
      this.isDeleted = isDeleted;
      this.masterRecordId = masterRecordId;
      this.lastName = lastName;
      this.firstName = firstName;
      this.salutation = salutation;
      this.middleName = middleName;
      this.suffix = suffix;
      this.name = name;
      this.title = title;
      this.company = company;
      this.street = street;
      this.city = city;
      this.state = state;
      this.postalCode = postalCode;
      this.country = country;
      this.stateCode = stateCode;
      this.countryCode = countryCode;
      this.latitude = latitude;
      this.longitude = longitude;
      this.geocodeAccuracy = geocodeAccuracy;
      this.address = address;
      this.phone = phone;
      this.mobilePhone = mobilePhone;
      this.fax = fax;
      this.email = email;
      this.website = website;
      this.photoUrl = photoUrl;
      this.description = description;
      this.leadSource = leadSource;
      this.status = status;
      this.industry = industry;
      this.rating = rating;
      this.annualRevenue = annualRevenue;
      this.numberOfEmployees = numberOfEmployees;
      this.ownerId = ownerId;
      this.hasOptedOutOfEmail = hasOptedOutOfEmail;
      this.isConverted = isConverted;
      this.convertedDate = convertedDate;
      this.convertedAccountId = convertedAccountId;
      this.convertedContactId = convertedContactId;
      this.convertedOpportunityId = convertedOpportunityId;
      this.isUnreadByOwner = isUnreadByOwner;
      this.createdDate = createdDate;
      this.createdById = createdById;
      this.lastModifiedDate = lastModifiedDate;
      this.lastModifiedById = lastModifiedById;
      this.systemModstamp = systemModstamp;
      this.lastActivityDate = lastActivityDate;
      this.doNotCall = doNotCall;
      this.hasOptedOutOfFax = hasOptedOutOfFax;
      this.lastViewedDate = lastViewedDate;
      this.lastReferencedDate = lastReferencedDate;
      this.lastTransferDate = lastTransferDate;
      this.partnerAccountId = partnerAccountId;
      this.jigsaw = jigsaw;
      this.jigsawContactId = jigsawContactId;
      this.emailBouncedReason = emailBouncedReason;
      this.emailBouncedDate = emailBouncedDate;
      this.admin = admin;
      this.businessPhone = businessPhone;
      this.contactType = contactType;
      this.customCountry = customCountry;
      this.createdFromLead = createdFromLead;
      this.globalBoschId = globalBoschId;
      this.newsletter = newsletter;
      this.preferredLanguage = preferredLanguage;
      this.region = region;
      this.reopenedCounter = reopenedCounter;
      this.reopenedDateTime = reopenedDateTime;
      this.servicePartnerAccountNumber = servicePartnerAccountNumber;
      this.shopEmail = shopEmail;
      this.shopName = shopName;
      this.statusReason = statusReason;
      this.termsConditionsAcceptedOn = termsConditionsAcceptedOn;
      this.vatIdentificationNumber = vatIdentificationNumber;
      this.accountTypeDescription = accountTypeDescription;
      this.accountType = accountType;
      this.brands = brands;
      this.jobTitle = jobTitle;
      this.transactionId = transactionId;
      this.attachments = attachments;
      this.externalFileJunctions = externalFileJunctions;
   }

   public Lead(
      String var1,
      Boolean var2,
      String var3,
      String var4,
      String var5,
      Lead.Salutation var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      String var14,
      String var15,
      String var16,
      Lead.StateCode var17,
      Lead.CountryCode var18,
      Double var19,
      Double var20,
      Lead.GeocodeAccuracy var21,
      String var22,
      String var23,
      String var24,
      String var25,
      String var26,
      String var27,
      String var28,
      String var29,
      Lead.LeadSource var30,
      Lead.Status var31,
      Lead.Industry var32,
      Lead.Rating var33,
      String var34,
      String var35,
      String var36,
      Boolean var37,
      Boolean var38,
      LocalDate var39,
      String var40,
      String var41,
      String var42,
      Boolean var43,
      String var44,
      String var45,
      String var46,
      String var47,
      String var48,
      LocalDate var49,
      Boolean var50,
      Boolean var51,
      String var52,
      String var53,
      LocalDate var54,
      String var55,
      String var56,
      String var57,
      String var58,
      String var59,
      Boolean var60,
      String var61,
      Lead.ContactType var62,
      Lead.CustomCountry var63,
      Boolean var64,
      String var65,
      Boolean var66,
      Lead.PreferredLanguage var67,
      Lead.Region var68,
      Double var69,
      String var70,
      String var71,
      String var72,
      String var73,
      Lead.StatusReason var74,
      String var75,
      String var76,
      String var77,
      Lead.AccountType var78,
      String var79,
      Lead.JobTitle var80,
      List var81,
      List var82,
      List var83,
      int var84,
      int var85,
      int var86,
      DefaultConstructorMarker var87
   ) {
      if ((var84 & 1) != 0) {
         var1 = null;
      }

      if ((var84 & 2) != 0) {
         var2 = null;
      }

      if ((var84 & 4) != 0) {
         var3 = null;
      }

      if ((var84 & 8) != 0) {
         var4 = null;
      }

      if ((var84 & 16) != 0) {
         var5 = null;
      }

      if ((var84 & 32) != 0) {
         var6 = null;
      }

      if ((var84 & 64) != 0) {
         var7 = null;
      }

      if ((var84 & 128) != 0) {
         var8 = null;
      }

      if ((var84 & 256) != 0) {
         var9 = null;
      }

      if ((var84 & 512) != 0) {
         var10 = null;
      }

      if ((var84 & 1024) != 0) {
         var11 = null;
      }

      if ((var84 & 2048) != 0) {
         var12 = null;
      }

      if ((var84 & 4096) != 0) {
         var13 = null;
      }

      if ((var84 & 8192) != 0) {
         var14 = null;
      }

      if ((var84 & 16384) != 0) {
         var15 = null;
      }

      if ((var84 & 32768) != 0) {
         var16 = null;
      }

      if ((var84 & 65536) != 0) {
         var17 = null;
      }

      if ((var84 & 131072) != 0) {
         var18 = null;
      }

      if ((var84 & 262144) != 0) {
         var19 = null;
      }

      if ((var84 & 524288) != 0) {
         var20 = null;
      }

      if ((var84 & 1048576) != 0) {
         var21 = null;
      }

      if ((var84 & 2097152) != 0) {
         var22 = null;
      }

      if ((var84 & 4194304) != 0) {
         var23 = null;
      }

      if ((var84 & 8388608) != 0) {
         var24 = null;
      }

      if ((var84 & 16777216) != 0) {
         var25 = null;
      }

      if ((var84 & 33554432) != 0) {
         var26 = null;
      }

      if ((var84 & 67108864) != 0) {
         var27 = null;
      }

      if ((var84 & 134217728) != 0) {
         var28 = null;
      }

      if ((var84 & 268435456) != 0) {
         var29 = null;
      }

      if ((var84 & 536870912) != 0) {
         var30 = null;
      }

      if ((var84 & 1073741824) != 0) {
         var31 = null;
      }

      if ((var84 & -2147483648) != 0) {
         var32 = null;
      }

      if ((var85 & 1) != 0) {
         var33 = null;
      }

      if ((var85 & 2) != 0) {
         var34 = null;
      }

      if ((var85 & 4) != 0) {
         var35 = null;
      }

      if ((var85 & 8) != 0) {
         var36 = null;
      }

      if ((var85 & 16) != 0) {
         var37 = null;
      }

      if ((var85 & 32) != 0) {
         var38 = null;
      }

      if ((var85 & 64) != 0) {
         var39 = null;
      }

      if ((var85 & 128) != 0) {
         var40 = null;
      }

      if ((var85 & 256) != 0) {
         var41 = null;
      }

      if ((var85 & 512) != 0) {
         var42 = null;
      }

      if ((var85 & 1024) != 0) {
         var43 = null;
      }

      if ((var85 & 2048) != 0) {
         var44 = null;
      }

      if ((var85 & 4096) != 0) {
         var45 = null;
      }

      if ((var85 & 8192) != 0) {
         var46 = null;
      }

      if ((var85 & 16384) != 0) {
         var47 = null;
      }

      if ((var85 & 32768) != 0) {
         var48 = null;
      }

      if ((var85 & 65536) != 0) {
         var49 = null;
      }

      if ((var85 & 131072) != 0) {
         var50 = null;
      }

      if ((var85 & 262144) != 0) {
         var51 = null;
      }

      if ((var85 & 524288) != 0) {
         var52 = null;
      }

      if ((var85 & 1048576) != 0) {
         var53 = null;
      }

      if ((var85 & 2097152) != 0) {
         var54 = null;
      }

      if ((var85 & 4194304) != 0) {
         var55 = null;
      }

      if ((var85 & 8388608) != 0) {
         var56 = null;
      }

      if ((var85 & 16777216) != 0) {
         var57 = null;
      }

      if ((var85 & 33554432) != 0) {
         var58 = null;
      }

      if ((var85 & 67108864) != 0) {
         var59 = null;
      }

      if ((var85 & 134217728) != 0) {
         var60 = null;
      }

      if ((var85 & 268435456) != 0) {
         var61 = null;
      }

      if ((var85 & 536870912) != 0) {
         var62 = null;
      }

      if ((var85 & 1073741824) != 0) {
         var63 = null;
      }

      if ((var85 & -2147483648) != 0) {
         var64 = null;
      }

      if ((var86 & 1) != 0) {
         var65 = null;
      }

      if ((var86 & 2) != 0) {
         var66 = null;
      }

      if ((var86 & 4) != 0) {
         var67 = null;
      }

      if ((var86 & 8) != 0) {
         var68 = null;
      }

      if ((var86 & 16) != 0) {
         var69 = null;
      }

      if ((var86 & 32) != 0) {
         var70 = null;
      }

      if ((var86 & 64) != 0) {
         var71 = null;
      }

      if ((var86 & 128) != 0) {
         var72 = null;
      }

      if ((var86 & 256) != 0) {
         var73 = null;
      }

      if ((var86 & 512) != 0) {
         var74 = null;
      }

      if ((var86 & 1024) != 0) {
         var75 = null;
      }

      if ((var86 & 2048) != 0) {
         var76 = null;
      }

      if ((var86 & 4096) != 0) {
         var77 = null;
      }

      if ((var86 & 8192) != 0) {
         var78 = null;
      }

      if ((var86 & 16384) != 0) {
         var79 = null;
      }

      if ((var86 & 32768) != 0) {
         var80 = null;
      }

      if ((var86 & 65536) != 0) {
         var81 = null;
      }

      if ((var86 & 131072) != 0) {
         var82 = null;
      }

      if ((var86 & 262144) != 0) {
         var83 = null;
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
         var83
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
   public final String getLastName() {
      return this.lastName;
   }

   @Nullable
   public final String getFirstName() {
      return this.firstName;
   }

   @Nullable
   public final Lead.Salutation getSalutation() {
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
   public final String getTitle() {
      return this.title;
   }

   @Nullable
   public final String getCompany() {
      return this.company;
   }

   @Nullable
   public final String getStreet() {
      return this.street;
   }

   @Nullable
   public final String getCity() {
      return this.city;
   }

   @Nullable
   public final String getState() {
      return this.state;
   }

   @Nullable
   public final String getPostalCode() {
      return this.postalCode;
   }

   @Nullable
   public final String getCountry() {
      return this.country;
   }

   @Nullable
   public final Lead.StateCode getStateCode() {
      return this.stateCode;
   }

   @Nullable
   public final Lead.CountryCode getCountryCode() {
      return this.countryCode;
   }

   @Nullable
   public final Double getLatitude() {
      return this.latitude;
   }

   @Nullable
   public final Double getLongitude() {
      return this.longitude;
   }

   @Nullable
   public final Lead.GeocodeAccuracy getGeocodeAccuracy() {
      return this.geocodeAccuracy;
   }

   @Nullable
   public final String getAddress() {
      return this.address;
   }

   @Nullable
   public final String getPhone() {
      return this.phone;
   }

   @Nullable
   public final String getMobilePhone() {
      return this.mobilePhone;
   }

   @Nullable
   public final String getFax() {
      return this.fax;
   }

   @Nullable
   public final String getEmail() {
      return this.email;
   }

   @Nullable
   public final String getWebsite() {
      return this.website;
   }

   @Nullable
   public final String getPhotoUrl() {
      return this.photoUrl;
   }

   @Nullable
   public final String getDescription() {
      return this.description;
   }

   @Nullable
   public final Lead.LeadSource getLeadSource() {
      return this.leadSource;
   }

   @Nullable
   public final Lead.Status getStatus() {
      return this.status;
   }

   @Nullable
   public final Lead.Industry getIndustry() {
      return this.industry;
   }

   @Nullable
   public final Lead.Rating getRating() {
      return this.rating;
   }

   @Nullable
   public final String getAnnualRevenue() {
      return this.annualRevenue;
   }

   @Nullable
   public final String getNumberOfEmployees() {
      return this.numberOfEmployees;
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
   public final Boolean isConverted() {
      return this.isConverted;
   }

   @Nullable
   public final LocalDate getConvertedDate() {
      return this.convertedDate;
   }

   @Nullable
   public final String getConvertedAccountId() {
      return this.convertedAccountId;
   }

   @Nullable
   public final String getConvertedContactId() {
      return this.convertedContactId;
   }

   @Nullable
   public final String getConvertedOpportunityId() {
      return this.convertedOpportunityId;
   }

   @Nullable
   public final Boolean isUnreadByOwner() {
      return this.isUnreadByOwner;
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
   public final Boolean getDoNotCall() {
      return this.doNotCall;
   }

   @Nullable
   public final Boolean getHasOptedOutOfFax() {
      return this.hasOptedOutOfFax;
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
   public final LocalDate getLastTransferDate() {
      return this.lastTransferDate;
   }

   @Nullable
   public final String getPartnerAccountId() {
      return this.partnerAccountId;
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
   public final String getEmailBouncedReason() {
      return this.emailBouncedReason;
   }

   @Nullable
   public final String getEmailBouncedDate() {
      return this.emailBouncedDate;
   }

   @Nullable
   public final Boolean getAdmin() {
      return this.admin;
   }

   @Nullable
   public final String getBusinessPhone() {
      return this.businessPhone;
   }

   @Nullable
   public final Lead.ContactType getContactType() {
      return this.contactType;
   }

   @Nullable
   public final Lead.CustomCountry getCustomCountry() {
      return this.customCountry;
   }

   @Nullable
   public final Boolean getCreatedFromLead() {
      return this.createdFromLead;
   }

   @Nullable
   public final String getGlobalBoschId() {
      return this.globalBoschId;
   }

   @Nullable
   public final Boolean getNewsletter() {
      return this.newsletter;
   }

   @Nullable
   public final Lead.PreferredLanguage getPreferredLanguage() {
      return this.preferredLanguage;
   }

   @Nullable
   public final Lead.Region getRegion() {
      return this.region;
   }

   @Nullable
   public final Double getReopenedCounter() {
      return this.reopenedCounter;
   }

   @Nullable
   public final String getReopenedDateTime() {
      return this.reopenedDateTime;
   }

   @Nullable
   public final String getServicePartnerAccountNumber() {
      return this.servicePartnerAccountNumber;
   }

   @Nullable
   public final String getShopEmail() {
      return this.shopEmail;
   }

   @Nullable
   public final String getShopName() {
      return this.shopName;
   }

   @Nullable
   public final Lead.StatusReason getStatusReason() {
      return this.statusReason;
   }

   @Nullable
   public final String getTermsConditionsAcceptedOn() {
      return this.termsConditionsAcceptedOn;
   }

   @Nullable
   public final String getVatIdentificationNumber() {
      return this.vatIdentificationNumber;
   }

   @Nullable
   public final String getAccountTypeDescription() {
      return this.accountTypeDescription;
   }

   @Nullable
   public final Lead.AccountType getAccountType() {
      return this.accountType;
   }

   @Nullable
   public final String getBrands() {
      return this.brands;
   }

   @Nullable
   public final Lead.JobTitle getJobTitle() {
      return this.jobTitle;
   }

   @Nullable
   public final List<UUID> getTransactionId() {
      return this.transactionId;
   }

   @Nullable
   public final List<UUID> getAttachments() {
      return this.attachments;
   }

   @Nullable
   public final List<ExternalFileJunction> getExternalFileJunctions() {
      return this.externalFileJunctions;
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
      return this.lastName;
   }

   @Nullable
   public final String component5() {
      return this.firstName;
   }

   @Nullable
   public final Lead.Salutation component6() {
      return this.salutation;
   }

   @Nullable
   public final String component7() {
      return this.middleName;
   }

   @Nullable
   public final String component8() {
      return this.suffix;
   }

   @Nullable
   public final String component9() {
      return this.name;
   }

   @Nullable
   public final String component10() {
      return this.title;
   }

   @Nullable
   public final String component11() {
      return this.company;
   }

   @Nullable
   public final String component12() {
      return this.street;
   }

   @Nullable
   public final String component13() {
      return this.city;
   }

   @Nullable
   public final String component14() {
      return this.state;
   }

   @Nullable
   public final String component15() {
      return this.postalCode;
   }

   @Nullable
   public final String component16() {
      return this.country;
   }

   @Nullable
   public final Lead.StateCode component17() {
      return this.stateCode;
   }

   @Nullable
   public final Lead.CountryCode component18() {
      return this.countryCode;
   }

   @Nullable
   public final Double component19() {
      return this.latitude;
   }

   @Nullable
   public final Double component20() {
      return this.longitude;
   }

   @Nullable
   public final Lead.GeocodeAccuracy component21() {
      return this.geocodeAccuracy;
   }

   @Nullable
   public final String component22() {
      return this.address;
   }

   @Nullable
   public final String component23() {
      return this.phone;
   }

   @Nullable
   public final String component24() {
      return this.mobilePhone;
   }

   @Nullable
   public final String component25() {
      return this.fax;
   }

   @Nullable
   public final String component26() {
      return this.email;
   }

   @Nullable
   public final String component27() {
      return this.website;
   }

   @Nullable
   public final String component28() {
      return this.photoUrl;
   }

   @Nullable
   public final String component29() {
      return this.description;
   }

   @Nullable
   public final Lead.LeadSource component30() {
      return this.leadSource;
   }

   @Nullable
   public final Lead.Status component31() {
      return this.status;
   }

   @Nullable
   public final Lead.Industry component32() {
      return this.industry;
   }

   @Nullable
   public final Lead.Rating component33() {
      return this.rating;
   }

   @Nullable
   public final String component34() {
      return this.annualRevenue;
   }

   @Nullable
   public final String component35() {
      return this.numberOfEmployees;
   }

   @Nullable
   public final String component36() {
      return this.ownerId;
   }

   @Nullable
   public final Boolean component37() {
      return this.hasOptedOutOfEmail;
   }

   @Nullable
   public final Boolean component38() {
      return this.isConverted;
   }

   @Nullable
   public final LocalDate component39() {
      return this.convertedDate;
   }

   @Nullable
   public final String component40() {
      return this.convertedAccountId;
   }

   @Nullable
   public final String component41() {
      return this.convertedContactId;
   }

   @Nullable
   public final String component42() {
      return this.convertedOpportunityId;
   }

   @Nullable
   public final Boolean component43() {
      return this.isUnreadByOwner;
   }

   @Nullable
   public final String component44() {
      return this.createdDate;
   }

   @Nullable
   public final String component45() {
      return this.createdById;
   }

   @Nullable
   public final String component46() {
      return this.lastModifiedDate;
   }

   @Nullable
   public final String component47() {
      return this.lastModifiedById;
   }

   @Nullable
   public final String component48() {
      return this.systemModstamp;
   }

   @Nullable
   public final LocalDate component49() {
      return this.lastActivityDate;
   }

   @Nullable
   public final Boolean component50() {
      return this.doNotCall;
   }

   @Nullable
   public final Boolean component51() {
      return this.hasOptedOutOfFax;
   }

   @Nullable
   public final String component52() {
      return this.lastViewedDate;
   }

   @Nullable
   public final String component53() {
      return this.lastReferencedDate;
   }

   @Nullable
   public final LocalDate component54() {
      return this.lastTransferDate;
   }

   @Nullable
   public final String component55() {
      return this.partnerAccountId;
   }

   @Nullable
   public final String component56() {
      return this.jigsaw;
   }

   @Nullable
   public final String component57() {
      return this.jigsawContactId;
   }

   @Nullable
   public final String component58() {
      return this.emailBouncedReason;
   }

   @Nullable
   public final String component59() {
      return this.emailBouncedDate;
   }

   @Nullable
   public final Boolean component60() {
      return this.admin;
   }

   @Nullable
   public final String component61() {
      return this.businessPhone;
   }

   @Nullable
   public final Lead.ContactType component62() {
      return this.contactType;
   }

   @Nullable
   public final Lead.CustomCountry component63() {
      return this.customCountry;
   }

   @Nullable
   public final Boolean component64() {
      return this.createdFromLead;
   }

   @Nullable
   public final String component65() {
      return this.globalBoschId;
   }

   @Nullable
   public final Boolean component66() {
      return this.newsletter;
   }

   @Nullable
   public final Lead.PreferredLanguage component67() {
      return this.preferredLanguage;
   }

   @Nullable
   public final Lead.Region component68() {
      return this.region;
   }

   @Nullable
   public final Double component69() {
      return this.reopenedCounter;
   }

   @Nullable
   public final String component70() {
      return this.reopenedDateTime;
   }

   @Nullable
   public final String component71() {
      return this.servicePartnerAccountNumber;
   }

   @Nullable
   public final String component72() {
      return this.shopEmail;
   }

   @Nullable
   public final String component73() {
      return this.shopName;
   }

   @Nullable
   public final Lead.StatusReason component74() {
      return this.statusReason;
   }

   @Nullable
   public final String component75() {
      return this.termsConditionsAcceptedOn;
   }

   @Nullable
   public final String component76() {
      return this.vatIdentificationNumber;
   }

   @Nullable
   public final String component77() {
      return this.accountTypeDescription;
   }

   @Nullable
   public final Lead.AccountType component78() {
      return this.accountType;
   }

   @Nullable
   public final String component79() {
      return this.brands;
   }

   @Nullable
   public final Lead.JobTitle component80() {
      return this.jobTitle;
   }

   @Nullable
   public final List<UUID> component81() {
      return this.transactionId;
   }

   @Nullable
   public final List<UUID> component82() {
      return this.attachments;
   }

   @Nullable
   public final List<ExternalFileJunction> component83() {
      return this.externalFileJunctions;
   }

   @NotNull
   public final Lead copy(
      @Json(name = "id") @Nullable String id,
      @Json(name = "isDeleted") @Nullable Boolean isDeleted,
      @Json(name = "masterRecordId") @Nullable String masterRecordId,
      @Json(name = "lastName") @Nullable String lastName,
      @Json(name = "firstName") @Nullable String firstName,
      @Json(name = "salutation") @Nullable Lead.Salutation salutation,
      @Json(name = "middleName") @Nullable String middleName,
      @Json(name = "suffix") @Nullable String suffix,
      @Json(name = "name") @Nullable String name,
      @Json(name = "title") @Nullable String title,
      @Json(name = "company") @Nullable String company,
      @Json(name = "street") @Nullable String street,
      @Json(name = "city") @Nullable String city,
      @Json(name = "state") @Nullable String state,
      @Json(name = "postalCode") @Nullable String postalCode,
      @Json(name = "country") @Nullable String country,
      @Json(name = "stateCode") @Nullable Lead.StateCode stateCode,
      @Json(name = "countryCode") @Nullable Lead.CountryCode countryCode,
      @Json(name = "latitude") @Nullable Double latitude,
      @Json(name = "longitude") @Nullable Double longitude,
      @Json(name = "geocodeAccuracy") @Nullable Lead.GeocodeAccuracy geocodeAccuracy,
      @Json(name = "address") @Nullable String address,
      @Json(name = "phone") @Nullable String phone,
      @Json(name = "mobilePhone") @Nullable String mobilePhone,
      @Json(name = "fax") @Nullable String fax,
      @Json(name = "email") @Nullable String email,
      @Json(name = "website") @Nullable String website,
      @Json(name = "photoUrl") @Nullable String photoUrl,
      @Json(name = "description") @Nullable String description,
      @Json(name = "leadSource") @Nullable Lead.LeadSource leadSource,
      @Json(name = "status") @Nullable Lead.Status status,
      @Json(name = "industry") @Nullable Lead.Industry industry,
      @Json(name = "rating") @Nullable Lead.Rating rating,
      @Json(name = "annualRevenue") @Nullable String annualRevenue,
      @Json(name = "numberOfEmployees") @Nullable String numberOfEmployees,
      @Json(name = "ownerId") @Nullable String ownerId,
      @Json(name = "hasOptedOutOfEmail") @Nullable Boolean hasOptedOutOfEmail,
      @Json(name = "isConverted") @Nullable Boolean isConverted,
      @Json(name = "convertedDate") @Nullable LocalDate convertedDate,
      @Json(name = "convertedAccountId") @Nullable String convertedAccountId,
      @Json(name = "convertedContactId") @Nullable String convertedContactId,
      @Json(name = "convertedOpportunityId") @Nullable String convertedOpportunityId,
      @Json(name = "isUnreadByOwner") @Nullable Boolean isUnreadByOwner,
      @Json(name = "createdDate") @Nullable String createdDate,
      @Json(name = "createdById") @Nullable String createdById,
      @Json(name = "lastModifiedDate") @Nullable String lastModifiedDate,
      @Json(name = "lastModifiedById") @Nullable String lastModifiedById,
      @Json(name = "systemModstamp") @Nullable String systemModstamp,
      @Json(name = "lastActivityDate") @Nullable LocalDate lastActivityDate,
      @Json(name = "doNotCall") @Nullable Boolean doNotCall,
      @Json(name = "hasOptedOutOfFax") @Nullable Boolean hasOptedOutOfFax,
      @Json(name = "lastViewedDate") @Nullable String lastViewedDate,
      @Json(name = "lastReferencedDate") @Nullable String lastReferencedDate,
      @Json(name = "lastTransferDate") @Nullable LocalDate lastTransferDate,
      @Json(name = "partnerAccountId") @Nullable String partnerAccountId,
      @Json(name = "jigsaw") @Nullable String jigsaw,
      @Json(name = "jigsawContactId") @Nullable String jigsawContactId,
      @Json(name = "emailBouncedReason") @Nullable String emailBouncedReason,
      @Json(name = "emailBouncedDate") @Nullable String emailBouncedDate,
      @Json(name = "admin") @Nullable Boolean admin,
      @Json(name = "businessPhone") @Nullable String businessPhone,
      @Json(name = "contactType") @Nullable Lead.ContactType contactType,
      @Json(name = "customCountry") @Nullable Lead.CustomCountry customCountry,
      @Json(name = "createdFromLead") @Nullable Boolean createdFromLead,
      @Json(name = "globalBoschId") @Nullable String globalBoschId,
      @Json(name = "newsletter") @Nullable Boolean newsletter,
      @Json(name = "preferredLanguage") @Nullable Lead.PreferredLanguage preferredLanguage,
      @Json(name = "region") @Nullable Lead.Region region,
      @Json(name = "reopenedCounter") @Nullable Double reopenedCounter,
      @Json(name = "reopenedDateTime") @Nullable String reopenedDateTime,
      @Json(name = "servicePartnerAccountNumber") @Nullable String servicePartnerAccountNumber,
      @Json(name = "shopEmail") @Nullable String shopEmail,
      @Json(name = "shopName") @Nullable String shopName,
      @Json(name = "statusReason") @Nullable Lead.StatusReason statusReason,
      @Json(name = "termsConditionsAcceptedOn") @Nullable String termsConditionsAcceptedOn,
      @Json(name = "vatIdentificationNumber") @Nullable String vatIdentificationNumber,
      @Json(name = "accountTypeDescription") @Nullable String accountTypeDescription,
      @Json(name = "accountType") @Nullable Lead.AccountType accountType,
      @Json(name = "brands") @Nullable String brands,
      @Json(name = "jobTitle") @Nullable Lead.JobTitle jobTitle,
      @Json(name = "transactionId") @Nullable List<UUID> transactionId,
      @Json(name = "attachments") @Nullable List<UUID> attachments,
      @Json(name = "externalFileJunctions") @Nullable List<ExternalFileJunction> externalFileJunctions
   ) {
      return new Lead(
         id,
         isDeleted,
         masterRecordId,
         lastName,
         firstName,
         salutation,
         middleName,
         suffix,
         name,
         title,
         company,
         street,
         city,
         state,
         postalCode,
         country,
         stateCode,
         countryCode,
         latitude,
         longitude,
         geocodeAccuracy,
         address,
         phone,
         mobilePhone,
         fax,
         email,
         website,
         photoUrl,
         description,
         leadSource,
         status,
         industry,
         rating,
         annualRevenue,
         numberOfEmployees,
         ownerId,
         hasOptedOutOfEmail,
         isConverted,
         convertedDate,
         convertedAccountId,
         convertedContactId,
         convertedOpportunityId,
         isUnreadByOwner,
         createdDate,
         createdById,
         lastModifiedDate,
         lastModifiedById,
         systemModstamp,
         lastActivityDate,
         doNotCall,
         hasOptedOutOfFax,
         lastViewedDate,
         lastReferencedDate,
         lastTransferDate,
         partnerAccountId,
         jigsaw,
         jigsawContactId,
         emailBouncedReason,
         emailBouncedDate,
         admin,
         businessPhone,
         contactType,
         customCountry,
         createdFromLead,
         globalBoschId,
         newsletter,
         preferredLanguage,
         region,
         reopenedCounter,
         reopenedDateTime,
         servicePartnerAccountNumber,
         shopEmail,
         shopName,
         statusReason,
         termsConditionsAcceptedOn,
         vatIdentificationNumber,
         accountTypeDescription,
         accountType,
         brands,
         jobTitle,
         transactionId,
         attachments,
         externalFileJunctions
      );
   }

   public static Lead copy$default(
      Lead var0,
      String var1,
      Boolean var2,
      String var3,
      String var4,
      String var5,
      Lead.Salutation var6,
      String var7,
      String var8,
      String var9,
      String var10,
      String var11,
      String var12,
      String var13,
      String var14,
      String var15,
      String var16,
      Lead.StateCode var17,
      Lead.CountryCode var18,
      Double var19,
      Double var20,
      Lead.GeocodeAccuracy var21,
      String var22,
      String var23,
      String var24,
      String var25,
      String var26,
      String var27,
      String var28,
      String var29,
      Lead.LeadSource var30,
      Lead.Status var31,
      Lead.Industry var32,
      Lead.Rating var33,
      String var34,
      String var35,
      String var36,
      Boolean var37,
      Boolean var38,
      LocalDate var39,
      String var40,
      String var41,
      String var42,
      Boolean var43,
      String var44,
      String var45,
      String var46,
      String var47,
      String var48,
      LocalDate var49,
      Boolean var50,
      Boolean var51,
      String var52,
      String var53,
      LocalDate var54,
      String var55,
      String var56,
      String var57,
      String var58,
      String var59,
      Boolean var60,
      String var61,
      Lead.ContactType var62,
      Lead.CustomCountry var63,
      Boolean var64,
      String var65,
      Boolean var66,
      Lead.PreferredLanguage var67,
      Lead.Region var68,
      Double var69,
      String var70,
      String var71,
      String var72,
      String var73,
      Lead.StatusReason var74,
      String var75,
      String var76,
      String var77,
      Lead.AccountType var78,
      String var79,
      Lead.JobTitle var80,
      List var81,
      List var82,
      List var83,
      int var84,
      int var85,
      int var86,
      Object var87
   ) {
      if ((var84 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var84 & 2) != 0) {
         var2 = var0.isDeleted;
      }

      if ((var84 & 4) != 0) {
         var3 = var0.masterRecordId;
      }

      if ((var84 & 8) != 0) {
         var4 = var0.lastName;
      }

      if ((var84 & 16) != 0) {
         var5 = var0.firstName;
      }

      if ((var84 & 32) != 0) {
         var6 = var0.salutation;
      }

      if ((var84 & 64) != 0) {
         var7 = var0.middleName;
      }

      if ((var84 & 128) != 0) {
         var8 = var0.suffix;
      }

      if ((var84 & 256) != 0) {
         var9 = var0.name;
      }

      if ((var84 & 512) != 0) {
         var10 = var0.title;
      }

      if ((var84 & 1024) != 0) {
         var11 = var0.company;
      }

      if ((var84 & 2048) != 0) {
         var12 = var0.street;
      }

      if ((var84 & 4096) != 0) {
         var13 = var0.city;
      }

      if ((var84 & 8192) != 0) {
         var14 = var0.state;
      }

      if ((var84 & 16384) != 0) {
         var15 = var0.postalCode;
      }

      if ((var84 & 32768) != 0) {
         var16 = var0.country;
      }

      if ((var84 & 65536) != 0) {
         var17 = var0.stateCode;
      }

      if ((var84 & 131072) != 0) {
         var18 = var0.countryCode;
      }

      if ((var84 & 262144) != 0) {
         var19 = var0.latitude;
      }

      if ((var84 & 524288) != 0) {
         var20 = var0.longitude;
      }

      if ((var84 & 1048576) != 0) {
         var21 = var0.geocodeAccuracy;
      }

      if ((var84 & 2097152) != 0) {
         var22 = var0.address;
      }

      if ((var84 & 4194304) != 0) {
         var23 = var0.phone;
      }

      if ((var84 & 8388608) != 0) {
         var24 = var0.mobilePhone;
      }

      if ((var84 & 16777216) != 0) {
         var25 = var0.fax;
      }

      if ((var84 & 33554432) != 0) {
         var26 = var0.email;
      }

      if ((var84 & 67108864) != 0) {
         var27 = var0.website;
      }

      if ((var84 & 134217728) != 0) {
         var28 = var0.photoUrl;
      }

      if ((var84 & 268435456) != 0) {
         var29 = var0.description;
      }

      if ((var84 & 536870912) != 0) {
         var30 = var0.leadSource;
      }

      if ((var84 & 1073741824) != 0) {
         var31 = var0.status;
      }

      if ((var84 & -2147483648) != 0) {
         var32 = var0.industry;
      }

      if ((var85 & 1) != 0) {
         var33 = var0.rating;
      }

      if ((var85 & 2) != 0) {
         var34 = var0.annualRevenue;
      }

      if ((var85 & 4) != 0) {
         var35 = var0.numberOfEmployees;
      }

      if ((var85 & 8) != 0) {
         var36 = var0.ownerId;
      }

      if ((var85 & 16) != 0) {
         var37 = var0.hasOptedOutOfEmail;
      }

      if ((var85 & 32) != 0) {
         var38 = var0.isConverted;
      }

      if ((var85 & 64) != 0) {
         var39 = var0.convertedDate;
      }

      if ((var85 & 128) != 0) {
         var40 = var0.convertedAccountId;
      }

      if ((var85 & 256) != 0) {
         var41 = var0.convertedContactId;
      }

      if ((var85 & 512) != 0) {
         var42 = var0.convertedOpportunityId;
      }

      if ((var85 & 1024) != 0) {
         var43 = var0.isUnreadByOwner;
      }

      if ((var85 & 2048) != 0) {
         var44 = var0.createdDate;
      }

      if ((var85 & 4096) != 0) {
         var45 = var0.createdById;
      }

      if ((var85 & 8192) != 0) {
         var46 = var0.lastModifiedDate;
      }

      if ((var85 & 16384) != 0) {
         var47 = var0.lastModifiedById;
      }

      if ((var85 & 32768) != 0) {
         var48 = var0.systemModstamp;
      }

      if ((var85 & 65536) != 0) {
         var49 = var0.lastActivityDate;
      }

      if ((var85 & 131072) != 0) {
         var50 = var0.doNotCall;
      }

      if ((var85 & 262144) != 0) {
         var51 = var0.hasOptedOutOfFax;
      }

      if ((var85 & 524288) != 0) {
         var52 = var0.lastViewedDate;
      }

      if ((var85 & 1048576) != 0) {
         var53 = var0.lastReferencedDate;
      }

      if ((var85 & 2097152) != 0) {
         var54 = var0.lastTransferDate;
      }

      if ((var85 & 4194304) != 0) {
         var55 = var0.partnerAccountId;
      }

      if ((var85 & 8388608) != 0) {
         var56 = var0.jigsaw;
      }

      if ((var85 & 16777216) != 0) {
         var57 = var0.jigsawContactId;
      }

      if ((var85 & 33554432) != 0) {
         var58 = var0.emailBouncedReason;
      }

      if ((var85 & 67108864) != 0) {
         var59 = var0.emailBouncedDate;
      }

      if ((var85 & 134217728) != 0) {
         var60 = var0.admin;
      }

      if ((var85 & 268435456) != 0) {
         var61 = var0.businessPhone;
      }

      if ((var85 & 536870912) != 0) {
         var62 = var0.contactType;
      }

      if ((var85 & 1073741824) != 0) {
         var63 = var0.customCountry;
      }

      if ((var85 & -2147483648) != 0) {
         var64 = var0.createdFromLead;
      }

      if ((var86 & 1) != 0) {
         var65 = var0.globalBoschId;
      }

      if ((var86 & 2) != 0) {
         var66 = var0.newsletter;
      }

      if ((var86 & 4) != 0) {
         var67 = var0.preferredLanguage;
      }

      if ((var86 & 8) != 0) {
         var68 = var0.region;
      }

      if ((var86 & 16) != 0) {
         var69 = var0.reopenedCounter;
      }

      if ((var86 & 32) != 0) {
         var70 = var0.reopenedDateTime;
      }

      if ((var86 & 64) != 0) {
         var71 = var0.servicePartnerAccountNumber;
      }

      if ((var86 & 128) != 0) {
         var72 = var0.shopEmail;
      }

      if ((var86 & 256) != 0) {
         var73 = var0.shopName;
      }

      if ((var86 & 512) != 0) {
         var74 = var0.statusReason;
      }

      if ((var86 & 1024) != 0) {
         var75 = var0.termsConditionsAcceptedOn;
      }

      if ((var86 & 2048) != 0) {
         var76 = var0.vatIdentificationNumber;
      }

      if ((var86 & 4096) != 0) {
         var77 = var0.accountTypeDescription;
      }

      if ((var86 & 8192) != 0) {
         var78 = var0.accountType;
      }

      if ((var86 & 16384) != 0) {
         var79 = var0.brands;
      }

      if ((var86 & 32768) != 0) {
         var80 = var0.jobTitle;
      }

      if ((var86 & 65536) != 0) {
         var81 = var0.transactionId;
      }

      if ((var86 & 131072) != 0) {
         var82 = var0.attachments;
      }

      if ((var86 & 262144) != 0) {
         var83 = var0.externalFileJunctions;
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
         var83
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "Lead(id="
         + this.id
         + ", isDeleted="
         + this.isDeleted
         + ", masterRecordId="
         + this.masterRecordId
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
         + ", title="
         + this.title
         + ", company="
         + this.company
         + ", street="
         + this.street
         + ", city="
         + this.city
         + ", state="
         + this.state
         + ", postalCode="
         + this.postalCode
         + ", country="
         + this.country
         + ", stateCode="
         + this.stateCode
         + ", countryCode="
         + this.countryCode
         + ", latitude="
         + this.latitude
         + ", longitude="
         + this.longitude
         + ", geocodeAccuracy="
         + this.geocodeAccuracy
         + ", address="
         + this.address
         + ", phone="
         + this.phone
         + ", mobilePhone="
         + this.mobilePhone
         + ", fax="
         + this.fax
         + ", email="
         + this.email
         + ", website="
         + this.website
         + ", photoUrl="
         + this.photoUrl
         + ", description="
         + this.description
         + ", leadSource="
         + this.leadSource
         + ", status="
         + this.status
         + ", industry="
         + this.industry
         + ", rating="
         + this.rating
         + ", annualRevenue="
         + this.annualRevenue
         + ", numberOfEmployees="
         + this.numberOfEmployees
         + ", ownerId="
         + this.ownerId
         + ", hasOptedOutOfEmail="
         + this.hasOptedOutOfEmail
         + ", isConverted="
         + this.isConverted
         + ", convertedDate="
         + this.convertedDate
         + ", convertedAccountId="
         + this.convertedAccountId
         + ", convertedContactId="
         + this.convertedContactId
         + ", convertedOpportunityId="
         + this.convertedOpportunityId
         + ", isUnreadByOwner="
         + this.isUnreadByOwner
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
         + ", doNotCall="
         + this.doNotCall
         + ", hasOptedOutOfFax="
         + this.hasOptedOutOfFax
         + ", lastViewedDate="
         + this.lastViewedDate
         + ", lastReferencedDate="
         + this.lastReferencedDate
         + ", lastTransferDate="
         + this.lastTransferDate
         + ", partnerAccountId="
         + this.partnerAccountId
         + ", jigsaw="
         + this.jigsaw
         + ", jigsawContactId="
         + this.jigsawContactId
         + ", emailBouncedReason="
         + this.emailBouncedReason
         + ", emailBouncedDate="
         + this.emailBouncedDate
         + ", admin="
         + this.admin
         + ", businessPhone="
         + this.businessPhone
         + ", contactType="
         + this.contactType
         + ", customCountry="
         + this.customCountry
         + ", createdFromLead="
         + this.createdFromLead
         + ", globalBoschId="
         + this.globalBoschId
         + ", newsletter="
         + this.newsletter
         + ", preferredLanguage="
         + this.preferredLanguage
         + ", region="
         + this.region
         + ", reopenedCounter="
         + this.reopenedCounter
         + ", reopenedDateTime="
         + this.reopenedDateTime
         + ", servicePartnerAccountNumber="
         + this.servicePartnerAccountNumber
         + ", shopEmail="
         + this.shopEmail
         + ", shopName="
         + this.shopName
         + ", statusReason="
         + this.statusReason
         + ", termsConditionsAcceptedOn="
         + this.termsConditionsAcceptedOn
         + ", vatIdentificationNumber="
         + this.vatIdentificationNumber
         + ", accountTypeDescription="
         + this.accountTypeDescription
         + ", accountType="
         + this.accountType
         + ", brands="
         + this.brands
         + ", jobTitle="
         + this.jobTitle
         + ", transactionId="
         + this.transactionId
         + ", attachments="
         + this.attachments
         + ", externalFileJunctions="
         + this.externalFileJunctions
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.id == null ? 0 : this.id.hashCode();
      result = result * 31 + (this.isDeleted == null ? 0 : this.isDeleted.hashCode());
      result = result * 31 + (this.masterRecordId == null ? 0 : this.masterRecordId.hashCode());
      result = result * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
      result = result * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
      result = result * 31 + (this.salutation == null ? 0 : this.salutation.hashCode());
      result = result * 31 + (this.middleName == null ? 0 : this.middleName.hashCode());
      result = result * 31 + (this.suffix == null ? 0 : this.suffix.hashCode());
      result = result * 31 + (this.name == null ? 0 : this.name.hashCode());
      result = result * 31 + (this.title == null ? 0 : this.title.hashCode());
      result = result * 31 + (this.company == null ? 0 : this.company.hashCode());
      result = result * 31 + (this.street == null ? 0 : this.street.hashCode());
      result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
      result = result * 31 + (this.state == null ? 0 : this.state.hashCode());
      result = result * 31 + (this.postalCode == null ? 0 : this.postalCode.hashCode());
      result = result * 31 + (this.country == null ? 0 : this.country.hashCode());
      result = result * 31 + (this.stateCode == null ? 0 : this.stateCode.hashCode());
      result = result * 31 + (this.countryCode == null ? 0 : this.countryCode.hashCode());
      result = result * 31 + (this.latitude == null ? 0 : this.latitude.hashCode());
      result = result * 31 + (this.longitude == null ? 0 : this.longitude.hashCode());
      result = result * 31 + (this.geocodeAccuracy == null ? 0 : this.geocodeAccuracy.hashCode());
      result = result * 31 + (this.address == null ? 0 : this.address.hashCode());
      result = result * 31 + (this.phone == null ? 0 : this.phone.hashCode());
      result = result * 31 + (this.mobilePhone == null ? 0 : this.mobilePhone.hashCode());
      result = result * 31 + (this.fax == null ? 0 : this.fax.hashCode());
      result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
      result = result * 31 + (this.website == null ? 0 : this.website.hashCode());
      result = result * 31 + (this.photoUrl == null ? 0 : this.photoUrl.hashCode());
      result = result * 31 + (this.description == null ? 0 : this.description.hashCode());
      result = result * 31 + (this.leadSource == null ? 0 : this.leadSource.hashCode());
      result = result * 31 + (this.status == null ? 0 : this.status.hashCode());
      result = result * 31 + (this.industry == null ? 0 : this.industry.hashCode());
      result = result * 31 + (this.rating == null ? 0 : this.rating.hashCode());
      result = result * 31 + (this.annualRevenue == null ? 0 : this.annualRevenue.hashCode());
      result = result * 31 + (this.numberOfEmployees == null ? 0 : this.numberOfEmployees.hashCode());
      result = result * 31 + (this.ownerId == null ? 0 : this.ownerId.hashCode());
      result = result * 31 + (this.hasOptedOutOfEmail == null ? 0 : this.hasOptedOutOfEmail.hashCode());
      result = result * 31 + (this.isConverted == null ? 0 : this.isConverted.hashCode());
      result = result * 31 + (this.convertedDate == null ? 0 : this.convertedDate.hashCode());
      result = result * 31 + (this.convertedAccountId == null ? 0 : this.convertedAccountId.hashCode());
      result = result * 31 + (this.convertedContactId == null ? 0 : this.convertedContactId.hashCode());
      result = result * 31 + (this.convertedOpportunityId == null ? 0 : this.convertedOpportunityId.hashCode());
      result = result * 31 + (this.isUnreadByOwner == null ? 0 : this.isUnreadByOwner.hashCode());
      result = result * 31 + (this.createdDate == null ? 0 : this.createdDate.hashCode());
      result = result * 31 + (this.createdById == null ? 0 : this.createdById.hashCode());
      result = result * 31 + (this.lastModifiedDate == null ? 0 : this.lastModifiedDate.hashCode());
      result = result * 31 + (this.lastModifiedById == null ? 0 : this.lastModifiedById.hashCode());
      result = result * 31 + (this.systemModstamp == null ? 0 : this.systemModstamp.hashCode());
      result = result * 31 + (this.lastActivityDate == null ? 0 : this.lastActivityDate.hashCode());
      result = result * 31 + (this.doNotCall == null ? 0 : this.doNotCall.hashCode());
      result = result * 31 + (this.hasOptedOutOfFax == null ? 0 : this.hasOptedOutOfFax.hashCode());
      result = result * 31 + (this.lastViewedDate == null ? 0 : this.lastViewedDate.hashCode());
      result = result * 31 + (this.lastReferencedDate == null ? 0 : this.lastReferencedDate.hashCode());
      result = result * 31 + (this.lastTransferDate == null ? 0 : this.lastTransferDate.hashCode());
      result = result * 31 + (this.partnerAccountId == null ? 0 : this.partnerAccountId.hashCode());
      result = result * 31 + (this.jigsaw == null ? 0 : this.jigsaw.hashCode());
      result = result * 31 + (this.jigsawContactId == null ? 0 : this.jigsawContactId.hashCode());
      result = result * 31 + (this.emailBouncedReason == null ? 0 : this.emailBouncedReason.hashCode());
      result = result * 31 + (this.emailBouncedDate == null ? 0 : this.emailBouncedDate.hashCode());
      result = result * 31 + (this.admin == null ? 0 : this.admin.hashCode());
      result = result * 31 + (this.businessPhone == null ? 0 : this.businessPhone.hashCode());
      result = result * 31 + (this.contactType == null ? 0 : this.contactType.hashCode());
      result = result * 31 + (this.customCountry == null ? 0 : this.customCountry.hashCode());
      result = result * 31 + (this.createdFromLead == null ? 0 : this.createdFromLead.hashCode());
      result = result * 31 + (this.globalBoschId == null ? 0 : this.globalBoschId.hashCode());
      result = result * 31 + (this.newsletter == null ? 0 : this.newsletter.hashCode());
      result = result * 31 + (this.preferredLanguage == null ? 0 : this.preferredLanguage.hashCode());
      result = result * 31 + (this.region == null ? 0 : this.region.hashCode());
      result = result * 31 + (this.reopenedCounter == null ? 0 : this.reopenedCounter.hashCode());
      result = result * 31 + (this.reopenedDateTime == null ? 0 : this.reopenedDateTime.hashCode());
      result = result * 31 + (this.servicePartnerAccountNumber == null ? 0 : this.servicePartnerAccountNumber.hashCode());
      result = result * 31 + (this.shopEmail == null ? 0 : this.shopEmail.hashCode());
      result = result * 31 + (this.shopName == null ? 0 : this.shopName.hashCode());
      result = result * 31 + (this.statusReason == null ? 0 : this.statusReason.hashCode());
      result = result * 31 + (this.termsConditionsAcceptedOn == null ? 0 : this.termsConditionsAcceptedOn.hashCode());
      result = result * 31 + (this.vatIdentificationNumber == null ? 0 : this.vatIdentificationNumber.hashCode());
      result = result * 31 + (this.accountTypeDescription == null ? 0 : this.accountTypeDescription.hashCode());
      result = result * 31 + (this.accountType == null ? 0 : this.accountType.hashCode());
      result = result * 31 + (this.brands == null ? 0 : this.brands.hashCode());
      result = result * 31 + (this.jobTitle == null ? 0 : this.jobTitle.hashCode());
      result = result * 31 + (this.transactionId == null ? 0 : this.transactionId.hashCode());
      result = result * 31 + (this.attachments == null ? 0 : this.attachments.hashCode());
      return result * 31 + (this.externalFileJunctions == null ? 0 : this.externalFileJunctions.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Lead var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, var2.id)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isDeleted, var2.isDeleted)) {
         return false;
      } else if (!Intrinsics.areEqual(this.masterRecordId, var2.masterRecordId)) {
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
      } else if (!Intrinsics.areEqual(this.title, var2.title)) {
         return false;
      } else if (!Intrinsics.areEqual(this.company, var2.company)) {
         return false;
      } else if (!Intrinsics.areEqual(this.street, var2.street)) {
         return false;
      } else if (!Intrinsics.areEqual(this.city, var2.city)) {
         return false;
      } else if (!Intrinsics.areEqual(this.state, var2.state)) {
         return false;
      } else if (!Intrinsics.areEqual(this.postalCode, var2.postalCode)) {
         return false;
      } else if (!Intrinsics.areEqual(this.country, var2.country)) {
         return false;
      } else if (this.stateCode != var2.stateCode) {
         return false;
      } else if (this.countryCode != var2.countryCode) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.latitude, (Object)var2.latitude)) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.longitude, (Object)var2.longitude)) {
         return false;
      } else if (this.geocodeAccuracy != var2.geocodeAccuracy) {
         return false;
      } else if (!Intrinsics.areEqual(this.address, var2.address)) {
         return false;
      } else if (!Intrinsics.areEqual(this.phone, var2.phone)) {
         return false;
      } else if (!Intrinsics.areEqual(this.mobilePhone, var2.mobilePhone)) {
         return false;
      } else if (!Intrinsics.areEqual(this.fax, var2.fax)) {
         return false;
      } else if (!Intrinsics.areEqual(this.email, var2.email)) {
         return false;
      } else if (!Intrinsics.areEqual(this.website, var2.website)) {
         return false;
      } else if (!Intrinsics.areEqual(this.photoUrl, var2.photoUrl)) {
         return false;
      } else if (!Intrinsics.areEqual(this.description, var2.description)) {
         return false;
      } else if (this.leadSource != var2.leadSource) {
         return false;
      } else if (this.status != var2.status) {
         return false;
      } else if (this.industry != var2.industry) {
         return false;
      } else if (this.rating != var2.rating) {
         return false;
      } else if (!Intrinsics.areEqual(this.annualRevenue, var2.annualRevenue)) {
         return false;
      } else if (!Intrinsics.areEqual(this.numberOfEmployees, var2.numberOfEmployees)) {
         return false;
      } else if (!Intrinsics.areEqual(this.ownerId, var2.ownerId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hasOptedOutOfEmail, var2.hasOptedOutOfEmail)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isConverted, var2.isConverted)) {
         return false;
      } else if (!Intrinsics.areEqual(this.convertedDate, var2.convertedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.convertedAccountId, var2.convertedAccountId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.convertedContactId, var2.convertedContactId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.convertedOpportunityId, var2.convertedOpportunityId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.isUnreadByOwner, var2.isUnreadByOwner)) {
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
      } else if (!Intrinsics.areEqual(this.doNotCall, var2.doNotCall)) {
         return false;
      } else if (!Intrinsics.areEqual(this.hasOptedOutOfFax, var2.hasOptedOutOfFax)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastViewedDate, var2.lastViewedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastReferencedDate, var2.lastReferencedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.lastTransferDate, var2.lastTransferDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.partnerAccountId, var2.partnerAccountId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.jigsaw, var2.jigsaw)) {
         return false;
      } else if (!Intrinsics.areEqual(this.jigsawContactId, var2.jigsawContactId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.emailBouncedReason, var2.emailBouncedReason)) {
         return false;
      } else if (!Intrinsics.areEqual(this.emailBouncedDate, var2.emailBouncedDate)) {
         return false;
      } else if (!Intrinsics.areEqual(this.admin, var2.admin)) {
         return false;
      } else if (!Intrinsics.areEqual(this.businessPhone, var2.businessPhone)) {
         return false;
      } else if (this.contactType != var2.contactType) {
         return false;
      } else if (this.customCountry != var2.customCountry) {
         return false;
      } else if (!Intrinsics.areEqual(this.createdFromLead, var2.createdFromLead)) {
         return false;
      } else if (!Intrinsics.areEqual(this.globalBoschId, var2.globalBoschId)) {
         return false;
      } else if (!Intrinsics.areEqual(this.newsletter, var2.newsletter)) {
         return false;
      } else if (this.preferredLanguage != var2.preferredLanguage) {
         return false;
      } else if (this.region != var2.region) {
         return false;
      } else if (!Intrinsics.areEqual((Object)this.reopenedCounter, (Object)var2.reopenedCounter)) {
         return false;
      } else if (!Intrinsics.areEqual(this.reopenedDateTime, var2.reopenedDateTime)) {
         return false;
      } else if (!Intrinsics.areEqual(this.servicePartnerAccountNumber, var2.servicePartnerAccountNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.shopEmail, var2.shopEmail)) {
         return false;
      } else if (!Intrinsics.areEqual(this.shopName, var2.shopName)) {
         return false;
      } else if (this.statusReason != var2.statusReason) {
         return false;
      } else if (!Intrinsics.areEqual(this.termsConditionsAcceptedOn, var2.termsConditionsAcceptedOn)) {
         return false;
      } else if (!Intrinsics.areEqual(this.vatIdentificationNumber, var2.vatIdentificationNumber)) {
         return false;
      } else if (!Intrinsics.areEqual(this.accountTypeDescription, var2.accountTypeDescription)) {
         return false;
      } else if (this.accountType != var2.accountType) {
         return false;
      } else if (!Intrinsics.areEqual(this.brands, var2.brands)) {
         return false;
      } else if (this.jobTitle != var2.jobTitle) {
         return false;
      } else if (!Intrinsics.areEqual(this.transactionId, var2.transactionId)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.attachments, var2.attachments) ? false : Intrinsics.areEqual(this.externalFileJunctions, var2.externalFileJunctions);
      }
   }

   public Lead() {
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
         -1,
         -1,
         524287,
         null
      );
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019\u00a8\u0006\u001a",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$AccountType;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "assembler",
            "bikeDealer",
            "bikeDealerOnlineOnly",
            "competitor",
            "customer",
            "distributer",
            "fleets",
            "initiative",
            "institution",
            "internal",
            "mobileService",
            "organization",
            "other",
            "otherTrades",
            "privateLabels",
            "rentalStation",
            "servicePartner",
            "oemProducer",
            "professionalSpecialists",
            "bdp-service-case-SP-client"
      }
   )
   public enum AccountType {
      @Json(name = "Assembler")
      assembler("Assembler"),
      @Json(name = "BikeDealer")
      bikeDealer("BikeDealer"),
      @Json(name = "BikeDealerOnlineOnly")
      bikeDealerOnlineOnly("BikeDealerOnlineOnly"),
      @Json(name = "Competitor")
      competitor("Competitor"),
      @Json(name = "Customer")
      customer("Customer"),
      @Json(name = "Distributer")
      distributer("Distributer"),
      @Json(name = "Fleets")
      fleets("Fleets"),
      @Json(name = "Initiative")
      initiative("Initiative"),
      @Json(name = "Institution")
      institution("Institution"),
      @Json(name = "Internal")
      internal("Internal"),
      @Json(name = "MobileService")
      mobileService("MobileService"),
      @Json(name = "Organization")
      organization("Organization"),
      @Json(name = "Other")
      other("Other"),
      @Json(name = "OtherTrades")
      otherTrades("OtherTrades"),
      @Json(name = "PrivateLabels")
      privateLabels("PrivateLabels"),
      @Json(name = "RentalStation")
      rentalStation("RentalStation"),
      @Json(name = "ServicePartner")
      servicePartner("ServicePartner"),
      @Json(name = "OemProducer")
      oemProducer("OemProducer"),
      @Json(name = "ProfessionalSpecialists")
      professionalSpecialists("ProfessionalSpecialists");

      @NotNull
      private final String value;
      private static final Lead.AccountType[] $VALUES = $values();

      AccountType(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.AccountType[] $values() {
         return new Lead.AccountType[]{
            assembler,
            bikeDealer,
            bikeDealerOnlineOnly,
            competitor,
            customer,
            distributer,
            fleets,
            initiative,
            institution,
            internal,
            mobileService,
            organization,
            other,
            otherTrades,
            privateLabels,
            rentalStation,
            servicePartner,
            oemProducer,
            professionalSpecialists
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014\u00a8\u0006\u0015",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$ContactType;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "b2b",
            "consumer",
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
      @Json(name = "B2b")
      b2b("B2b"),
      @Json(name = "Consumer")
      consumer("Consumer"),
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
      private static final Lead.ContactType[] $VALUES = $values();

      ContactType(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.ContactType[] $values() {
         return new Lead.ContactType[]{
            b2b,
            consumer,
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
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CountryCode;",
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
   public enum CountryCode {
      @Json(name = "AF")
      aF("AF"),
      @Json(name = "AX")
      aX("AX"),
      @Json(name = "ZW")
      zW("ZW");

      @NotNull
      private final String value;
      private static final Lead.CountryCode[] $VALUES = $values();

      CountryCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.CountryCode[] $values() {
         return new Lead.CountryCode[]{aF, aX, zW};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e\u00a8\u0006\u001f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$CustomCountry;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aU",
            "aT",
            "bE",
            "cA",
            "cZ",
            "dK",
            "fI",
            "fR",
            "dE",
            "iT",
            "jP",
            "lU",
            "nL",
            "nZ",
            "nO",
            "other",
            "pL",
            "pT",
            "kR",
            "eS",
            "sE",
            "cH",
            "gB",
            "uS",
            "bdp-service-case-SP-client"
      }
   )
   public enum CustomCountry {
      @Json(name = "AU")
      aU("AU"),
      @Json(name = "AT")
      aT("AT"),
      @Json(name = "BE")
      bE("BE"),
      @Json(name = "CA")
      cA("CA"),
      @Json(name = "CZ")
      cZ("CZ"),
      @Json(name = "DK")
      dK("DK"),
      @Json(name = "FI")
      fI("FI"),
      @Json(name = "FR")
      fR("FR"),
      @Json(name = "DE")
      dE("DE"),
      @Json(name = "IT")
      iT("IT"),
      @Json(name = "JP")
      jP("JP"),
      @Json(name = "LU")
      lU("LU"),
      @Json(name = "NL")
      nL("NL"),
      @Json(name = "NZ")
      nZ("NZ"),
      @Json(name = "NO")
      nO("NO"),
      @Json(name = "Other")
      other("Other"),
      @Json(name = "PL")
      pL("PL"),
      @Json(name = "PT")
      pT("PT"),
      @Json(name = "KR")
      kR("KR"),
      @Json(name = "ES")
      eS("ES"),
      @Json(name = "SE")
      sE("SE"),
      @Json(name = "CH")
      cH("CH"),
      @Json(name = "GB")
      gB("GB"),
      @Json(name = "US")
      uS("US");

      @NotNull
      private final String value;
      private static final Lead.CustomCountry[] $VALUES = $values();

      CustomCountry(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.CustomCountry[] $values() {
         return new Lead.CustomCountry[]{aU, aT, bE, cA, cZ, dK, fI, fR, dE, iT, jP, lU, nL, nZ, nO, other, pL, pT, kR, eS, sE, cH, gB, uS};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$GeocodeAccuracy;",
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
   public enum GeocodeAccuracy {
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
      private static final Lead.GeocodeAccuracy[] $VALUES = $values();

      GeocodeAccuracy(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.GeocodeAccuracy[] $values() {
         return new Lead.GeocodeAccuracy[]{address, nearAddress, block, street, extendedZip, zip, neighborhood, city, county, state, unknown};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b$\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&\u00a8\u0006'",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Industry;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "agriculture",
            "apparel",
            "banking",
            "biotechnology",
            "chemicals",
            "communications",
            "construction",
            "consulting",
            "education",
            "electronics",
            "energy",
            "engineering",
            "entertainment",
            "environmental",
            "finance",
            "foodAmpersandBeverage",
            "government",
            "healthcare",
            "hospitality",
            "insurance",
            "machinery",
            "manufacturing",
            "media",
            "notForProfit",
            "other",
            "recreation",
            "retail",
            "shipping",
            "technology",
            "telecommunications",
            "transportation",
            "utilities",
            "bdp-service-case-SP-client"
      }
   )
   public enum Industry {
      @Json(name = "Agriculture")
      agriculture("Agriculture"),
      @Json(name = "Apparel")
      apparel("Apparel"),
      @Json(name = "Banking")
      banking("Banking"),
      @Json(name = "Biotechnology")
      biotechnology("Biotechnology"),
      @Json(name = "Chemicals")
      chemicals("Chemicals"),
      @Json(name = "Communications")
      communications("Communications"),
      @Json(name = "Construction")
      construction("Construction"),
      @Json(name = "Consulting")
      consulting("Consulting"),
      @Json(name = "Education")
      education("Education"),
      @Json(name = "Electronics")
      electronics("Electronics"),
      @Json(name = "Energy")
      energy("Energy"),
      @Json(name = "Engineering")
      engineering("Engineering"),
      @Json(name = "Entertainment")
      entertainment("Entertainment"),
      @Json(name = "Environmental")
      environmental("Environmental"),
      @Json(name = "Finance")
      finance("Finance"),
      @Json(name = "Food & Beverage")
      foodAmpersandBeverage("Food & Beverage"),
      @Json(name = "Government")
      government("Government"),
      @Json(name = "Healthcare")
      healthcare("Healthcare"),
      @Json(name = "Hospitality")
      hospitality("Hospitality"),
      @Json(name = "Insurance")
      insurance("Insurance"),
      @Json(name = "Machinery")
      machinery("Machinery"),
      @Json(name = "Manufacturing")
      manufacturing("Manufacturing"),
      @Json(name = "Media")
      media("Media"),
      @Json(name = "Not For Profit")
      notForProfit("Not For Profit"),
      @Json(name = "Other")
      other("Other"),
      @Json(name = "Recreation")
      recreation("Recreation"),
      @Json(name = "Retail")
      retail("Retail"),
      @Json(name = "Shipping")
      shipping("Shipping"),
      @Json(name = "Technology")
      technology("Technology"),
      @Json(name = "Telecommunications")
      telecommunications("Telecommunications"),
      @Json(name = "Transportation")
      transportation("Transportation"),
      @Json(name = "Utilities")
      utilities("Utilities");

      @NotNull
      private final String value;
      private static final Lead.Industry[] $VALUES = $values();

      Industry(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.Industry[] $values() {
         return new Lead.Industry[]{
            agriculture,
            apparel,
            banking,
            biotechnology,
            chemicals,
            communications,
            construction,
            consulting,
            education,
            electronics,
            energy,
            engineering,
            entertainment,
            environmental,
            finance,
            foodAmpersandBeverage,
            government,
            healthcare,
            hospitality,
            insurance,
            machinery,
            manufacturing,
            media,
            notForProfit,
            other,
            recreation,
            retail,
            shipping,
            technology,
            telecommunications,
            transportation,
            utilities
         };
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015\u00a8\u0006\u0016",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$JobTitle;",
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
      private static final Lead.JobTitle[] $VALUES = $values();

      JobTitle(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.JobTitle[] $values() {
         return new Lead.JobTitle[]{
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
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$LeadSource;",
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
      private static final Lead.LeadSource[] $VALUES = $values();

      LeadSource(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.LeadSource[] $values() {
         return new Lead.LeadSource[]{ibdPortal, import_, manual, migrationDynamics2021};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$PreferredLanguage;",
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
   public enum PreferredLanguage {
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
      private static final Lead.PreferredLanguage[] $VALUES = $values();

      PreferredLanguage(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.PreferredLanguage[] $values() {
         return new Lead.PreferredLanguage[]{cz, dk, nl, en, fi, fr, de, it, ja, ko, no, other, pl, pt, es, se};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Rating;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "hot",
            "warm",
            "cold",
            "bdp-service-case-SP-client"
      }
   )
   public enum Rating {
      @Json(name = "Hot")
      hot("Hot"),
      @Json(name = "Warm")
      warm("Warm"),
      @Json(name = "Cold")
      cold("Cold");

      @NotNull
      private final String value;
      private static final Lead.Rating[] $VALUES = $values();

      Rating(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.Rating[] $values() {
         return new Lead.Rating[]{hot, warm, cold};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Region;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "eU",
            "aPAC",
            "nA",
            "eMEA",
            "switzerland",
            "bdp-service-case-SP-client"
      }
   )
   public enum Region {
      @Json(name = "EU")
      eU("EU"),
      @Json(name = "APAC")
      aPAC("APAC"),
      @Json(name = "NA")
      nA("NA"),
      @Json(name = "EMEA")
      eMEA("EMEA"),
      @Json(name = "Switzerland")
      switzerland("Switzerland");

      @NotNull
      private final String value;
      private static final Lead.Region[] $VALUES = $values();

      Region(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.Region[] $values() {
         return new Lead.Region[]{eU, aPAC, nA, eMEA, switzerland};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Salutation;",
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
      private static final Lead.Salutation[] $VALUES = $values();

      Salutation(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.Salutation[] $values() {
         return new Lead.Salutation[]{mrPeriod, msPeriod, mrsPeriod, drPeriod, profPeriod};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StateCode;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "aC",
            "aG",
            "zA",
            "_33",
            "bdp-service-case-SP-client"
      }
   )
   public enum StateCode {
      @Json(name = "AC")
      aC("AC"),
      @Json(name = "AG")
      aG("AG"),
      @Json(name = "ZA")
      zA("ZA"),
      @Json(name = "33")
      _33("33");

      @NotNull
      private final String value;
      private static final Lead.StateCode[] $VALUES = $values();

      StateCode(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.StateCode[] $values() {
         return new Lead.StateCode[]{aC, aG, zA, _33};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$Status;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "new",
            "working",
            "reopened",
            "disqualified",
            "qualified",
            "bdp-service-case-SP-client"
      }
   )
   public enum Status {
      @Json(name = "New")
      new_("New"),
      @Json(name = "Working")
      working("Working"),
      @Json(name = "Reopened")
      reopened("Reopened"),
      @Json(name = "Disqualified")
      disqualified("Disqualified"),
      @Json(name = "Qualified")
      qualified("Qualified");

      @NotNull
      private final String value;
      private static final Lead.Status[] $VALUES = $values();

      Status(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.Status[] $values() {
         return new Lead.Status[]{new_, working, reopened, disqualified, qualified};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/modelPackage/Lead$StatusReason;",
            "",
            "value",
            "",
            "(Ljava/lang/String;ILjava/lang/String;)V",
            "getValue",
            "()Ljava/lang/String;",
            "furtherInvestigation",
            "rejected",
            "qualified",
            "cannotContact",
            "noLongerInterested",
            "personalEmail",
            "disqualified",
            "newInformationReceived",
            "disqualifiedByMistake",
            "bdp-service-case-SP-client"
      }
   )
   public enum StatusReason {
      @Json(name = "FurtherInvestigation")
      furtherInvestigation("FurtherInvestigation"),
      @Json(name = "Rejected")
      rejected("Rejected"),
      @Json(name = "Qualified")
      qualified("Qualified"),
      @Json(name = "CannotContact")
      cannotContact("CannotContact"),
      @Json(name = "NoLongerInterested")
      noLongerInterested("NoLongerInterested"),
      @Json(name = "PersonalEmail")
      personalEmail("PersonalEmail"),
      @Json(name = "Disqualified")
      disqualified("Disqualified"),
      @Json(name = "NewInformationReceived")
      newInformationReceived("NewInformationReceived"),
      @Json(name = "DisqualifiedByMistake")
      disqualifiedByMistake("DisqualifiedByMistake");

      @NotNull
      private final String value;
      private static final Lead.StatusReason[] $VALUES = $values();

      StatusReason(String value) {
         this.value = value;
      }

      @NotNull
      public final String getValue() {
         return this.value;
      }

      private static final Lead.StatusReason[] $values() {
         return new Lead.StatusReason[]{
            furtherInvestigation,
            rejected,
            qualified,
            cannotContact,
            noLongerInterested,
            personalEmail,
            disqualified,
            newInformationReceived,
            disqualifiedByMistake
         };
      }
   }
}
