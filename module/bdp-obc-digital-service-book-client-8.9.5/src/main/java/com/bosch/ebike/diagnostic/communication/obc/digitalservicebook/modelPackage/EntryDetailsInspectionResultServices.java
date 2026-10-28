package com.bosch.ebike.diagnostic.communication.obc.digitalservicebook.modelPackage;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000'\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0003\b\u008a\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u00a1\u0004\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u00100J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010i\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010k\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010m\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010p\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010u\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010v\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010w\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010x\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010y\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010z\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010{\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010|\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010}\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010~\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u007f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0085\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008a\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\f\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00a6\u0004\u0010\u008c\u0001\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010.\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0016\u0010\u008d\u0001\u001a\u00030\u008e\u00012\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\u000b\u0010\u0090\u0001\u001a\u00030\u0091\u0001H\u00d6\u0001J\u000b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u00d6\u0001R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u00102R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00102R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00102R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00102R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u00102R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u00102R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u00102R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u00102R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u00102R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u00102R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u00102R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u00102R\u0013\u0010)\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u00102R\u0013\u0010(\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u00102R\u0013\u0010*\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u00102R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bD\u00102R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u00102R\u0013\u0010&\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u00102R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u00102R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u00102R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u00102R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bJ\u00102R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u00102R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bL\u00102R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u00102R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u00102R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u00102R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u00102R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u00102R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bR\u00102R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bS\u00102R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u00102R\u0013\u0010.\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u00102R\u0013\u0010-\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u00102R\u0013\u0010,\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u00102R\u0013\u0010/\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u00102R\u0013\u0010+\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bY\u00102R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u00102R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b[\u00102R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\\\u00102R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u00102R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b^\u00102\u00a8\u0006\u0094\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/EntryDetailsInspectionResultServices;",
         "",
         "HEAD_UNIT_CHECK_DESIGN_COVER",
         "Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;",
         "HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE",
         "HEAD_UNIT_CHECK_BUTTONS",
         "HEAD_UNIT_CHECK_CONTACTS",
         "HEAD_UNIT_CHECK_MOUNTING",
         "HEAD_UNIT_CHECK_CABLES",
         "REMOTE_CONTROL_TURN_ON_OFF",
         "REMOTE_CONTROL_CHECK_BUTTONS",
         "REMOTE_CONTROL_CHECK_MOUNTING",
         "REMOTE_CONTROL_CHECK_CABLES",
         "REMOTE_CONTROL_CHECK_DESIGN_COVER",
         "BATTERY_CHECK_MOUNTING_AND_LOCK",
         "BATTERY_CHECK_TURN_ON_OFF_BIKE",
         "BATTERY_CHECK_COVER_CAP",
         "BATTERY_CHECK_HOUSING",
         "BATTERY_CHECK_CABLES_AND_CONTACTS",
         "DRIVE_UNIT_CHECK_DESIGN_COVER",
         "DRIVE_UNIT_CHECK_MOUNTING",
         "DRIVE_UNIT_CHECK_CRANK_GUIDES",
         "DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS",
         "DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING",
         "DRIVE_UNIT_CHECK_CHAINRING_DAMAGED",
         "DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE",
         "DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION",
         "ABS_CHECK_INDICATOR_LAMP_WORKING",
         "ABS_CHECK_CONTROL_UNIT_MOUNTING",
         "ABS_CHECK_CONTROL_UNIT_DAMAGED",
         "ABS_CHECK_SPEED_SENSORS",
         "ABS_CHECK_CABLES",
         "ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE",
         "BCM_CHECK_HOUSING",
         "BCM_CHECK_MOUNTING",
         "BCM_CHECK_CABLES",
         "BCM_CHECK_CONNECTIONS",
         "BRC3300_CHECK_BUTTONS",
         "BRC3300_CHECK_MOUNTING",
         "BRC3300_CHECK_CABLES",
         "BHU3200_CHECK_HOUSING",
         "BHU3200_CHECK_CONTACTS",
         "BHU3200_CHECK_MOUNTING",
         "MISC_UPDATE_SOFTWARE",
         "MISC_PERFORM_TEST_DRIVE",
         "MISC_CHECK_WALK_ASSIST_AND_LIGHT",
         "MISC_CHECK_LIGHT",
         "MISC_UPDATE_SERVICE_INTERVAL",
         "(Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;)V",
         "getABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE",
         "()Lcom/bosch/ebike/diagnostic/communication/obc/digitalservicebook/modelPackage/InspectionResult;",
         "getABS_CHECK_CABLES",
         "getABS_CHECK_CONTROL_UNIT_DAMAGED",
         "getABS_CHECK_CONTROL_UNIT_MOUNTING",
         "getABS_CHECK_INDICATOR_LAMP_WORKING",
         "getABS_CHECK_SPEED_SENSORS",
         "getBATTERY_CHECK_CABLES_AND_CONTACTS",
         "getBATTERY_CHECK_COVER_CAP",
         "getBATTERY_CHECK_HOUSING",
         "getBATTERY_CHECK_MOUNTING_AND_LOCK",
         "getBATTERY_CHECK_TURN_ON_OFF_BIKE",
         "getBCM_CHECK_CABLES",
         "getBCM_CHECK_CONNECTIONS",
         "getBCM_CHECK_HOUSING",
         "getBCM_CHECK_MOUNTING",
         "getBHU3200_CHECK_CONTACTS",
         "getBHU3200_CHECK_HOUSING",
         "getBHU3200_CHECK_MOUNTING",
         "getBRC3300_CHECK_BUTTONS",
         "getBRC3300_CHECK_CABLES",
         "getBRC3300_CHECK_MOUNTING",
         "getDRIVE_UNIT_CHECK_BEARING_AND_UPGRADE",
         "getDRIVE_UNIT_CHECK_CABLES_AND_CONTACTS",
         "getDRIVE_UNIT_CHECK_CHAINRING_DAMAGED",
         "getDRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING",
         "getDRIVE_UNIT_CHECK_CRANK_GUIDES",
         "getDRIVE_UNIT_CHECK_DESIGN_COVER",
         "getDRIVE_UNIT_CHECK_MOUNTING",
         "getDRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION",
         "getHEAD_UNIT_CHECK_BUTTONS",
         "getHEAD_UNIT_CHECK_CABLES",
         "getHEAD_UNIT_CHECK_CONTACTS",
         "getHEAD_UNIT_CHECK_DESIGN_COVER",
         "getHEAD_UNIT_CHECK_MOUNTING",
         "getHEAD_UNIT_CHECK_TURN_ON_OFF_BIKE",
         "getMISC_CHECK_LIGHT",
         "getMISC_CHECK_WALK_ASSIST_AND_LIGHT",
         "getMISC_PERFORM_TEST_DRIVE",
         "getMISC_UPDATE_SERVICE_INTERVAL",
         "getMISC_UPDATE_SOFTWARE",
         "getREMOTE_CONTROL_CHECK_BUTTONS",
         "getREMOTE_CONTROL_CHECK_CABLES",
         "getREMOTE_CONTROL_CHECK_DESIGN_COVER",
         "getREMOTE_CONTROL_CHECK_MOUNTING",
         "getREMOTE_CONTROL_TURN_ON_OFF",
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
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "bdp-obc-digital-service-book-client"
   }
)
public final class EntryDetailsInspectionResultServices {
   @Nullable
   private final InspectionResult HEAD_UNIT_CHECK_DESIGN_COVER;
   @Nullable
   private final InspectionResult HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE;
   @Nullable
   private final InspectionResult HEAD_UNIT_CHECK_BUTTONS;
   @Nullable
   private final InspectionResult HEAD_UNIT_CHECK_CONTACTS;
   @Nullable
   private final InspectionResult HEAD_UNIT_CHECK_MOUNTING;
   @Nullable
   private final InspectionResult HEAD_UNIT_CHECK_CABLES;
   @Nullable
   private final InspectionResult REMOTE_CONTROL_TURN_ON_OFF;
   @Nullable
   private final InspectionResult REMOTE_CONTROL_CHECK_BUTTONS;
   @Nullable
   private final InspectionResult REMOTE_CONTROL_CHECK_MOUNTING;
   @Nullable
   private final InspectionResult REMOTE_CONTROL_CHECK_CABLES;
   @Nullable
   private final InspectionResult REMOTE_CONTROL_CHECK_DESIGN_COVER;
   @Nullable
   private final InspectionResult BATTERY_CHECK_MOUNTING_AND_LOCK;
   @Nullable
   private final InspectionResult BATTERY_CHECK_TURN_ON_OFF_BIKE;
   @Nullable
   private final InspectionResult BATTERY_CHECK_COVER_CAP;
   @Nullable
   private final InspectionResult BATTERY_CHECK_HOUSING;
   @Nullable
   private final InspectionResult BATTERY_CHECK_CABLES_AND_CONTACTS;
   @Nullable
   private final InspectionResult DRIVE_UNIT_CHECK_DESIGN_COVER;
   @Nullable
   private final InspectionResult DRIVE_UNIT_CHECK_MOUNTING;
   @Nullable
   private final InspectionResult DRIVE_UNIT_CHECK_CRANK_GUIDES;
   @Nullable
   private final InspectionResult DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS;
   @Nullable
   private final InspectionResult DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING;
   @Nullable
   private final InspectionResult DRIVE_UNIT_CHECK_CHAINRING_DAMAGED;
   @Nullable
   private final InspectionResult DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE;
   @Nullable
   private final InspectionResult DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION;
   @Nullable
   private final InspectionResult ABS_CHECK_INDICATOR_LAMP_WORKING;
   @Nullable
   private final InspectionResult ABS_CHECK_CONTROL_UNIT_MOUNTING;
   @Nullable
   private final InspectionResult ABS_CHECK_CONTROL_UNIT_DAMAGED;
   @Nullable
   private final InspectionResult ABS_CHECK_SPEED_SENSORS;
   @Nullable
   private final InspectionResult ABS_CHECK_CABLES;
   @Nullable
   private final InspectionResult ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE;
   @Nullable
   private final InspectionResult BCM_CHECK_HOUSING;
   @Nullable
   private final InspectionResult BCM_CHECK_MOUNTING;
   @Nullable
   private final InspectionResult BCM_CHECK_CABLES;
   @Nullable
   private final InspectionResult BCM_CHECK_CONNECTIONS;
   @Nullable
   private final InspectionResult BRC3300_CHECK_BUTTONS;
   @Nullable
   private final InspectionResult BRC3300_CHECK_MOUNTING;
   @Nullable
   private final InspectionResult BRC3300_CHECK_CABLES;
   @Nullable
   private final InspectionResult BHU3200_CHECK_HOUSING;
   @Nullable
   private final InspectionResult BHU3200_CHECK_CONTACTS;
   @Nullable
   private final InspectionResult BHU3200_CHECK_MOUNTING;
   @Nullable
   private final InspectionResult MISC_UPDATE_SOFTWARE;
   @Nullable
   private final InspectionResult MISC_PERFORM_TEST_DRIVE;
   @Nullable
   private final InspectionResult MISC_CHECK_WALK_ASSIST_AND_LIGHT;
   @Nullable
   private final InspectionResult MISC_CHECK_LIGHT;
   @Nullable
   private final InspectionResult MISC_UPDATE_SERVICE_INTERVAL;

   public EntryDetailsInspectionResultServices(
      @Json(name = "HEAD_UNIT_CHECK_DESIGN_COVER") @Nullable InspectionResult HEAD_UNIT_CHECK_DESIGN_COVER,
      @Json(name = "HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE") @Nullable InspectionResult HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE,
      @Json(name = "HEAD_UNIT_CHECK_BUTTONS") @Nullable InspectionResult HEAD_UNIT_CHECK_BUTTONS,
      @Json(name = "HEAD_UNIT_CHECK_CONTACTS") @Nullable InspectionResult HEAD_UNIT_CHECK_CONTACTS,
      @Json(name = "HEAD_UNIT_CHECK_MOUNTING") @Nullable InspectionResult HEAD_UNIT_CHECK_MOUNTING,
      @Json(name = "HEAD_UNIT_CHECK_CABLES") @Nullable InspectionResult HEAD_UNIT_CHECK_CABLES,
      @Json(name = "REMOTE_CONTROL_TURN_ON_OFF") @Nullable InspectionResult REMOTE_CONTROL_TURN_ON_OFF,
      @Json(name = "REMOTE_CONTROL_CHECK_BUTTONS") @Nullable InspectionResult REMOTE_CONTROL_CHECK_BUTTONS,
      @Json(name = "REMOTE_CONTROL_CHECK_MOUNTING") @Nullable InspectionResult REMOTE_CONTROL_CHECK_MOUNTING,
      @Json(name = "REMOTE_CONTROL_CHECK_CABLES") @Nullable InspectionResult REMOTE_CONTROL_CHECK_CABLES,
      @Json(name = "REMOTE_CONTROL_CHECK_DESIGN_COVER") @Nullable InspectionResult REMOTE_CONTROL_CHECK_DESIGN_COVER,
      @Json(name = "BATTERY_CHECK_MOUNTING_AND_LOCK") @Nullable InspectionResult BATTERY_CHECK_MOUNTING_AND_LOCK,
      @Json(name = "BATTERY_CHECK_TURN_ON_OFF_BIKE") @Nullable InspectionResult BATTERY_CHECK_TURN_ON_OFF_BIKE,
      @Json(name = "BATTERY_CHECK_COVER_CAP") @Nullable InspectionResult BATTERY_CHECK_COVER_CAP,
      @Json(name = "BATTERY_CHECK_HOUSING") @Nullable InspectionResult BATTERY_CHECK_HOUSING,
      @Json(name = "BATTERY_CHECK_CABLES_AND_CONTACTS") @Nullable InspectionResult BATTERY_CHECK_CABLES_AND_CONTACTS,
      @Json(name = "DRIVE_UNIT_CHECK_DESIGN_COVER") @Nullable InspectionResult DRIVE_UNIT_CHECK_DESIGN_COVER,
      @Json(name = "DRIVE_UNIT_CHECK_MOUNTING") @Nullable InspectionResult DRIVE_UNIT_CHECK_MOUNTING,
      @Json(name = "DRIVE_UNIT_CHECK_CRANK_GUIDES") @Nullable InspectionResult DRIVE_UNIT_CHECK_CRANK_GUIDES,
      @Json(name = "DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS") @Nullable InspectionResult DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS,
      @Json(name = "DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING") @Nullable InspectionResult DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING,
      @Json(name = "DRIVE_UNIT_CHECK_CHAINRING_DAMAGED") @Nullable InspectionResult DRIVE_UNIT_CHECK_CHAINRING_DAMAGED,
      @Json(name = "DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE") @Nullable InspectionResult DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE,
      @Json(name = "DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION") @Nullable InspectionResult DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION,
      @Json(name = "ABS_CHECK_INDICATOR_LAMP_WORKING") @Nullable InspectionResult ABS_CHECK_INDICATOR_LAMP_WORKING,
      @Json(name = "ABS_CHECK_CONTROL_UNIT_MOUNTING") @Nullable InspectionResult ABS_CHECK_CONTROL_UNIT_MOUNTING,
      @Json(name = "ABS_CHECK_CONTROL_UNIT_DAMAGED") @Nullable InspectionResult ABS_CHECK_CONTROL_UNIT_DAMAGED,
      @Json(name = "ABS_CHECK_SPEED_SENSORS") @Nullable InspectionResult ABS_CHECK_SPEED_SENSORS,
      @Json(name = "ABS_CHECK_CABLES") @Nullable InspectionResult ABS_CHECK_CABLES,
      @Json(name = "ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE") @Nullable InspectionResult ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE,
      @Json(name = "BCM_CHECK_HOUSING") @Nullable InspectionResult BCM_CHECK_HOUSING,
      @Json(name = "BCM_CHECK_MOUNTING") @Nullable InspectionResult BCM_CHECK_MOUNTING,
      @Json(name = "BCM_CHECK_CABLES") @Nullable InspectionResult BCM_CHECK_CABLES,
      @Json(name = "BCM_CHECK_CONNECTIONS") @Nullable InspectionResult BCM_CHECK_CONNECTIONS,
      @Json(name = "BRC3300_CHECK_BUTTONS") @Nullable InspectionResult BRC3300_CHECK_BUTTONS,
      @Json(name = "BRC3300_CHECK_MOUNTING") @Nullable InspectionResult BRC3300_CHECK_MOUNTING,
      @Json(name = "BRC3300_CHECK_CABLES") @Nullable InspectionResult BRC3300_CHECK_CABLES,
      @Json(name = "BHU3200_CHECK_HOUSING") @Nullable InspectionResult BHU3200_CHECK_HOUSING,
      @Json(name = "BHU3200_CHECK_CONTACTS") @Nullable InspectionResult BHU3200_CHECK_CONTACTS,
      @Json(name = "BHU3200_CHECK_MOUNTING") @Nullable InspectionResult BHU3200_CHECK_MOUNTING,
      @Json(name = "MISC_UPDATE_SOFTWARE") @Nullable InspectionResult MISC_UPDATE_SOFTWARE,
      @Json(name = "MISC_PERFORM_TEST_DRIVE") @Nullable InspectionResult MISC_PERFORM_TEST_DRIVE,
      @Json(name = "MISC_CHECK_WALK_ASSIST_AND_LIGHT") @Nullable InspectionResult MISC_CHECK_WALK_ASSIST_AND_LIGHT,
      @Json(name = "MISC_CHECK_LIGHT") @Nullable InspectionResult MISC_CHECK_LIGHT,
      @Json(name = "MISC_UPDATE_SERVICE_INTERVAL") @Nullable InspectionResult MISC_UPDATE_SERVICE_INTERVAL
   ) {
      this.HEAD_UNIT_CHECK_DESIGN_COVER = HEAD_UNIT_CHECK_DESIGN_COVER;
      this.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE = HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE;
      this.HEAD_UNIT_CHECK_BUTTONS = HEAD_UNIT_CHECK_BUTTONS;
      this.HEAD_UNIT_CHECK_CONTACTS = HEAD_UNIT_CHECK_CONTACTS;
      this.HEAD_UNIT_CHECK_MOUNTING = HEAD_UNIT_CHECK_MOUNTING;
      this.HEAD_UNIT_CHECK_CABLES = HEAD_UNIT_CHECK_CABLES;
      this.REMOTE_CONTROL_TURN_ON_OFF = REMOTE_CONTROL_TURN_ON_OFF;
      this.REMOTE_CONTROL_CHECK_BUTTONS = REMOTE_CONTROL_CHECK_BUTTONS;
      this.REMOTE_CONTROL_CHECK_MOUNTING = REMOTE_CONTROL_CHECK_MOUNTING;
      this.REMOTE_CONTROL_CHECK_CABLES = REMOTE_CONTROL_CHECK_CABLES;
      this.REMOTE_CONTROL_CHECK_DESIGN_COVER = REMOTE_CONTROL_CHECK_DESIGN_COVER;
      this.BATTERY_CHECK_MOUNTING_AND_LOCK = BATTERY_CHECK_MOUNTING_AND_LOCK;
      this.BATTERY_CHECK_TURN_ON_OFF_BIKE = BATTERY_CHECK_TURN_ON_OFF_BIKE;
      this.BATTERY_CHECK_COVER_CAP = BATTERY_CHECK_COVER_CAP;
      this.BATTERY_CHECK_HOUSING = BATTERY_CHECK_HOUSING;
      this.BATTERY_CHECK_CABLES_AND_CONTACTS = BATTERY_CHECK_CABLES_AND_CONTACTS;
      this.DRIVE_UNIT_CHECK_DESIGN_COVER = DRIVE_UNIT_CHECK_DESIGN_COVER;
      this.DRIVE_UNIT_CHECK_MOUNTING = DRIVE_UNIT_CHECK_MOUNTING;
      this.DRIVE_UNIT_CHECK_CRANK_GUIDES = DRIVE_UNIT_CHECK_CRANK_GUIDES;
      this.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS = DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS;
      this.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING = DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING;
      this.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED = DRIVE_UNIT_CHECK_CHAINRING_DAMAGED;
      this.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE = DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE;
      this.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION = DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION;
      this.ABS_CHECK_INDICATOR_LAMP_WORKING = ABS_CHECK_INDICATOR_LAMP_WORKING;
      this.ABS_CHECK_CONTROL_UNIT_MOUNTING = ABS_CHECK_CONTROL_UNIT_MOUNTING;
      this.ABS_CHECK_CONTROL_UNIT_DAMAGED = ABS_CHECK_CONTROL_UNIT_DAMAGED;
      this.ABS_CHECK_SPEED_SENSORS = ABS_CHECK_SPEED_SENSORS;
      this.ABS_CHECK_CABLES = ABS_CHECK_CABLES;
      this.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE = ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE;
      this.BCM_CHECK_HOUSING = BCM_CHECK_HOUSING;
      this.BCM_CHECK_MOUNTING = BCM_CHECK_MOUNTING;
      this.BCM_CHECK_CABLES = BCM_CHECK_CABLES;
      this.BCM_CHECK_CONNECTIONS = BCM_CHECK_CONNECTIONS;
      this.BRC3300_CHECK_BUTTONS = BRC3300_CHECK_BUTTONS;
      this.BRC3300_CHECK_MOUNTING = BRC3300_CHECK_MOUNTING;
      this.BRC3300_CHECK_CABLES = BRC3300_CHECK_CABLES;
      this.BHU3200_CHECK_HOUSING = BHU3200_CHECK_HOUSING;
      this.BHU3200_CHECK_CONTACTS = BHU3200_CHECK_CONTACTS;
      this.BHU3200_CHECK_MOUNTING = BHU3200_CHECK_MOUNTING;
      this.MISC_UPDATE_SOFTWARE = MISC_UPDATE_SOFTWARE;
      this.MISC_PERFORM_TEST_DRIVE = MISC_PERFORM_TEST_DRIVE;
      this.MISC_CHECK_WALK_ASSIST_AND_LIGHT = MISC_CHECK_WALK_ASSIST_AND_LIGHT;
      this.MISC_CHECK_LIGHT = MISC_CHECK_LIGHT;
      this.MISC_UPDATE_SERVICE_INTERVAL = MISC_UPDATE_SERVICE_INTERVAL;
   }

   public EntryDetailsInspectionResultServices(
      InspectionResult var1,
      InspectionResult var2,
      InspectionResult var3,
      InspectionResult var4,
      InspectionResult var5,
      InspectionResult var6,
      InspectionResult var7,
      InspectionResult var8,
      InspectionResult var9,
      InspectionResult var10,
      InspectionResult var11,
      InspectionResult var12,
      InspectionResult var13,
      InspectionResult var14,
      InspectionResult var15,
      InspectionResult var16,
      InspectionResult var17,
      InspectionResult var18,
      InspectionResult var19,
      InspectionResult var20,
      InspectionResult var21,
      InspectionResult var22,
      InspectionResult var23,
      InspectionResult var24,
      InspectionResult var25,
      InspectionResult var26,
      InspectionResult var27,
      InspectionResult var28,
      InspectionResult var29,
      InspectionResult var30,
      InspectionResult var31,
      InspectionResult var32,
      InspectionResult var33,
      InspectionResult var34,
      InspectionResult var35,
      InspectionResult var36,
      InspectionResult var37,
      InspectionResult var38,
      InspectionResult var39,
      InspectionResult var40,
      InspectionResult var41,
      InspectionResult var42,
      InspectionResult var43,
      InspectionResult var44,
      InspectionResult var45,
      int var46,
      int var47,
      DefaultConstructorMarker var48
   ) {
      if ((var46 & 1) != 0) {
         var1 = null;
      }

      if ((var46 & 2) != 0) {
         var2 = null;
      }

      if ((var46 & 4) != 0) {
         var3 = null;
      }

      if ((var46 & 8) != 0) {
         var4 = null;
      }

      if ((var46 & 16) != 0) {
         var5 = null;
      }

      if ((var46 & 32) != 0) {
         var6 = null;
      }

      if ((var46 & 64) != 0) {
         var7 = null;
      }

      if ((var46 & 128) != 0) {
         var8 = null;
      }

      if ((var46 & 256) != 0) {
         var9 = null;
      }

      if ((var46 & 512) != 0) {
         var10 = null;
      }

      if ((var46 & 1024) != 0) {
         var11 = null;
      }

      if ((var46 & 2048) != 0) {
         var12 = null;
      }

      if ((var46 & 4096) != 0) {
         var13 = null;
      }

      if ((var46 & 8192) != 0) {
         var14 = null;
      }

      if ((var46 & 16384) != 0) {
         var15 = null;
      }

      if ((var46 & 32768) != 0) {
         var16 = null;
      }

      if ((var46 & 65536) != 0) {
         var17 = null;
      }

      if ((var46 & 131072) != 0) {
         var18 = null;
      }

      if ((var46 & 262144) != 0) {
         var19 = null;
      }

      if ((var46 & 524288) != 0) {
         var20 = null;
      }

      if ((var46 & 1048576) != 0) {
         var21 = null;
      }

      if ((var46 & 2097152) != 0) {
         var22 = null;
      }

      if ((var46 & 4194304) != 0) {
         var23 = null;
      }

      if ((var46 & 8388608) != 0) {
         var24 = null;
      }

      if ((var46 & 16777216) != 0) {
         var25 = null;
      }

      if ((var46 & 33554432) != 0) {
         var26 = null;
      }

      if ((var46 & 67108864) != 0) {
         var27 = null;
      }

      if ((var46 & 134217728) != 0) {
         var28 = null;
      }

      if ((var46 & 268435456) != 0) {
         var29 = null;
      }

      if ((var46 & 536870912) != 0) {
         var30 = null;
      }

      if ((var46 & 1073741824) != 0) {
         var31 = null;
      }

      if ((var46 & -2147483648) != 0) {
         var32 = null;
      }

      if ((var47 & 1) != 0) {
         var33 = null;
      }

      if ((var47 & 2) != 0) {
         var34 = null;
      }

      if ((var47 & 4) != 0) {
         var35 = null;
      }

      if ((var47 & 8) != 0) {
         var36 = null;
      }

      if ((var47 & 16) != 0) {
         var37 = null;
      }

      if ((var47 & 32) != 0) {
         var38 = null;
      }

      if ((var47 & 64) != 0) {
         var39 = null;
      }

      if ((var47 & 128) != 0) {
         var40 = null;
      }

      if ((var47 & 256) != 0) {
         var41 = null;
      }

      if ((var47 & 512) != 0) {
         var42 = null;
      }

      if ((var47 & 1024) != 0) {
         var43 = null;
      }

      if ((var47 & 2048) != 0) {
         var44 = null;
      }

      if ((var47 & 4096) != 0) {
         var45 = null;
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
         var45
      );
   }

   @Nullable
   public final InspectionResult getHEAD_UNIT_CHECK_DESIGN_COVER() {
      return this.HEAD_UNIT_CHECK_DESIGN_COVER;
   }

   @Nullable
   public final InspectionResult getHEAD_UNIT_CHECK_TURN_ON_OFF_BIKE() {
      return this.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE;
   }

   @Nullable
   public final InspectionResult getHEAD_UNIT_CHECK_BUTTONS() {
      return this.HEAD_UNIT_CHECK_BUTTONS;
   }

   @Nullable
   public final InspectionResult getHEAD_UNIT_CHECK_CONTACTS() {
      return this.HEAD_UNIT_CHECK_CONTACTS;
   }

   @Nullable
   public final InspectionResult getHEAD_UNIT_CHECK_MOUNTING() {
      return this.HEAD_UNIT_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult getHEAD_UNIT_CHECK_CABLES() {
      return this.HEAD_UNIT_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult getREMOTE_CONTROL_TURN_ON_OFF() {
      return this.REMOTE_CONTROL_TURN_ON_OFF;
   }

   @Nullable
   public final InspectionResult getREMOTE_CONTROL_CHECK_BUTTONS() {
      return this.REMOTE_CONTROL_CHECK_BUTTONS;
   }

   @Nullable
   public final InspectionResult getREMOTE_CONTROL_CHECK_MOUNTING() {
      return this.REMOTE_CONTROL_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult getREMOTE_CONTROL_CHECK_CABLES() {
      return this.REMOTE_CONTROL_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult getREMOTE_CONTROL_CHECK_DESIGN_COVER() {
      return this.REMOTE_CONTROL_CHECK_DESIGN_COVER;
   }

   @Nullable
   public final InspectionResult getBATTERY_CHECK_MOUNTING_AND_LOCK() {
      return this.BATTERY_CHECK_MOUNTING_AND_LOCK;
   }

   @Nullable
   public final InspectionResult getBATTERY_CHECK_TURN_ON_OFF_BIKE() {
      return this.BATTERY_CHECK_TURN_ON_OFF_BIKE;
   }

   @Nullable
   public final InspectionResult getBATTERY_CHECK_COVER_CAP() {
      return this.BATTERY_CHECK_COVER_CAP;
   }

   @Nullable
   public final InspectionResult getBATTERY_CHECK_HOUSING() {
      return this.BATTERY_CHECK_HOUSING;
   }

   @Nullable
   public final InspectionResult getBATTERY_CHECK_CABLES_AND_CONTACTS() {
      return this.BATTERY_CHECK_CABLES_AND_CONTACTS;
   }

   @Nullable
   public final InspectionResult getDRIVE_UNIT_CHECK_DESIGN_COVER() {
      return this.DRIVE_UNIT_CHECK_DESIGN_COVER;
   }

   @Nullable
   public final InspectionResult getDRIVE_UNIT_CHECK_MOUNTING() {
      return this.DRIVE_UNIT_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult getDRIVE_UNIT_CHECK_CRANK_GUIDES() {
      return this.DRIVE_UNIT_CHECK_CRANK_GUIDES;
   }

   @Nullable
   public final InspectionResult getDRIVE_UNIT_CHECK_CABLES_AND_CONTACTS() {
      return this.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS;
   }

   @Nullable
   public final InspectionResult getDRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING() {
      return this.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING;
   }

   @Nullable
   public final InspectionResult getDRIVE_UNIT_CHECK_CHAINRING_DAMAGED() {
      return this.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED;
   }

   @Nullable
   public final InspectionResult getDRIVE_UNIT_CHECK_BEARING_AND_UPGRADE() {
      return this.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE;
   }

   @Nullable
   public final InspectionResult getDRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION() {
      return this.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION;
   }

   @Nullable
   public final InspectionResult getABS_CHECK_INDICATOR_LAMP_WORKING() {
      return this.ABS_CHECK_INDICATOR_LAMP_WORKING;
   }

   @Nullable
   public final InspectionResult getABS_CHECK_CONTROL_UNIT_MOUNTING() {
      return this.ABS_CHECK_CONTROL_UNIT_MOUNTING;
   }

   @Nullable
   public final InspectionResult getABS_CHECK_CONTROL_UNIT_DAMAGED() {
      return this.ABS_CHECK_CONTROL_UNIT_DAMAGED;
   }

   @Nullable
   public final InspectionResult getABS_CHECK_SPEED_SENSORS() {
      return this.ABS_CHECK_SPEED_SENSORS;
   }

   @Nullable
   public final InspectionResult getABS_CHECK_CABLES() {
      return this.ABS_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult getABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE() {
      return this.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE;
   }

   @Nullable
   public final InspectionResult getBCM_CHECK_HOUSING() {
      return this.BCM_CHECK_HOUSING;
   }

   @Nullable
   public final InspectionResult getBCM_CHECK_MOUNTING() {
      return this.BCM_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult getBCM_CHECK_CABLES() {
      return this.BCM_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult getBCM_CHECK_CONNECTIONS() {
      return this.BCM_CHECK_CONNECTIONS;
   }

   @Nullable
   public final InspectionResult getBRC3300_CHECK_BUTTONS() {
      return this.BRC3300_CHECK_BUTTONS;
   }

   @Nullable
   public final InspectionResult getBRC3300_CHECK_MOUNTING() {
      return this.BRC3300_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult getBRC3300_CHECK_CABLES() {
      return this.BRC3300_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult getBHU3200_CHECK_HOUSING() {
      return this.BHU3200_CHECK_HOUSING;
   }

   @Nullable
   public final InspectionResult getBHU3200_CHECK_CONTACTS() {
      return this.BHU3200_CHECK_CONTACTS;
   }

   @Nullable
   public final InspectionResult getBHU3200_CHECK_MOUNTING() {
      return this.BHU3200_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult getMISC_UPDATE_SOFTWARE() {
      return this.MISC_UPDATE_SOFTWARE;
   }

   @Nullable
   public final InspectionResult getMISC_PERFORM_TEST_DRIVE() {
      return this.MISC_PERFORM_TEST_DRIVE;
   }

   @Nullable
   public final InspectionResult getMISC_CHECK_WALK_ASSIST_AND_LIGHT() {
      return this.MISC_CHECK_WALK_ASSIST_AND_LIGHT;
   }

   @Nullable
   public final InspectionResult getMISC_CHECK_LIGHT() {
      return this.MISC_CHECK_LIGHT;
   }

   @Nullable
   public final InspectionResult getMISC_UPDATE_SERVICE_INTERVAL() {
      return this.MISC_UPDATE_SERVICE_INTERVAL;
   }

   @Nullable
   public final InspectionResult component1() {
      return this.HEAD_UNIT_CHECK_DESIGN_COVER;
   }

   @Nullable
   public final InspectionResult component2() {
      return this.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE;
   }

   @Nullable
   public final InspectionResult component3() {
      return this.HEAD_UNIT_CHECK_BUTTONS;
   }

   @Nullable
   public final InspectionResult component4() {
      return this.HEAD_UNIT_CHECK_CONTACTS;
   }

   @Nullable
   public final InspectionResult component5() {
      return this.HEAD_UNIT_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult component6() {
      return this.HEAD_UNIT_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult component7() {
      return this.REMOTE_CONTROL_TURN_ON_OFF;
   }

   @Nullable
   public final InspectionResult component8() {
      return this.REMOTE_CONTROL_CHECK_BUTTONS;
   }

   @Nullable
   public final InspectionResult component9() {
      return this.REMOTE_CONTROL_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult component10() {
      return this.REMOTE_CONTROL_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult component11() {
      return this.REMOTE_CONTROL_CHECK_DESIGN_COVER;
   }

   @Nullable
   public final InspectionResult component12() {
      return this.BATTERY_CHECK_MOUNTING_AND_LOCK;
   }

   @Nullable
   public final InspectionResult component13() {
      return this.BATTERY_CHECK_TURN_ON_OFF_BIKE;
   }

   @Nullable
   public final InspectionResult component14() {
      return this.BATTERY_CHECK_COVER_CAP;
   }

   @Nullable
   public final InspectionResult component15() {
      return this.BATTERY_CHECK_HOUSING;
   }

   @Nullable
   public final InspectionResult component16() {
      return this.BATTERY_CHECK_CABLES_AND_CONTACTS;
   }

   @Nullable
   public final InspectionResult component17() {
      return this.DRIVE_UNIT_CHECK_DESIGN_COVER;
   }

   @Nullable
   public final InspectionResult component18() {
      return this.DRIVE_UNIT_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult component19() {
      return this.DRIVE_UNIT_CHECK_CRANK_GUIDES;
   }

   @Nullable
   public final InspectionResult component20() {
      return this.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS;
   }

   @Nullable
   public final InspectionResult component21() {
      return this.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING;
   }

   @Nullable
   public final InspectionResult component22() {
      return this.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED;
   }

   @Nullable
   public final InspectionResult component23() {
      return this.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE;
   }

   @Nullable
   public final InspectionResult component24() {
      return this.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION;
   }

   @Nullable
   public final InspectionResult component25() {
      return this.ABS_CHECK_INDICATOR_LAMP_WORKING;
   }

   @Nullable
   public final InspectionResult component26() {
      return this.ABS_CHECK_CONTROL_UNIT_MOUNTING;
   }

   @Nullable
   public final InspectionResult component27() {
      return this.ABS_CHECK_CONTROL_UNIT_DAMAGED;
   }

   @Nullable
   public final InspectionResult component28() {
      return this.ABS_CHECK_SPEED_SENSORS;
   }

   @Nullable
   public final InspectionResult component29() {
      return this.ABS_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult component30() {
      return this.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE;
   }

   @Nullable
   public final InspectionResult component31() {
      return this.BCM_CHECK_HOUSING;
   }

   @Nullable
   public final InspectionResult component32() {
      return this.BCM_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult component33() {
      return this.BCM_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult component34() {
      return this.BCM_CHECK_CONNECTIONS;
   }

   @Nullable
   public final InspectionResult component35() {
      return this.BRC3300_CHECK_BUTTONS;
   }

   @Nullable
   public final InspectionResult component36() {
      return this.BRC3300_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult component37() {
      return this.BRC3300_CHECK_CABLES;
   }

   @Nullable
   public final InspectionResult component38() {
      return this.BHU3200_CHECK_HOUSING;
   }

   @Nullable
   public final InspectionResult component39() {
      return this.BHU3200_CHECK_CONTACTS;
   }

   @Nullable
   public final InspectionResult component40() {
      return this.BHU3200_CHECK_MOUNTING;
   }

   @Nullable
   public final InspectionResult component41() {
      return this.MISC_UPDATE_SOFTWARE;
   }

   @Nullable
   public final InspectionResult component42() {
      return this.MISC_PERFORM_TEST_DRIVE;
   }

   @Nullable
   public final InspectionResult component43() {
      return this.MISC_CHECK_WALK_ASSIST_AND_LIGHT;
   }

   @Nullable
   public final InspectionResult component44() {
      return this.MISC_CHECK_LIGHT;
   }

   @Nullable
   public final InspectionResult component45() {
      return this.MISC_UPDATE_SERVICE_INTERVAL;
   }

   @NotNull
   public final EntryDetailsInspectionResultServices copy(
      @Json(name = "HEAD_UNIT_CHECK_DESIGN_COVER") @Nullable InspectionResult HEAD_UNIT_CHECK_DESIGN_COVER,
      @Json(name = "HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE") @Nullable InspectionResult HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE,
      @Json(name = "HEAD_UNIT_CHECK_BUTTONS") @Nullable InspectionResult HEAD_UNIT_CHECK_BUTTONS,
      @Json(name = "HEAD_UNIT_CHECK_CONTACTS") @Nullable InspectionResult HEAD_UNIT_CHECK_CONTACTS,
      @Json(name = "HEAD_UNIT_CHECK_MOUNTING") @Nullable InspectionResult HEAD_UNIT_CHECK_MOUNTING,
      @Json(name = "HEAD_UNIT_CHECK_CABLES") @Nullable InspectionResult HEAD_UNIT_CHECK_CABLES,
      @Json(name = "REMOTE_CONTROL_TURN_ON_OFF") @Nullable InspectionResult REMOTE_CONTROL_TURN_ON_OFF,
      @Json(name = "REMOTE_CONTROL_CHECK_BUTTONS") @Nullable InspectionResult REMOTE_CONTROL_CHECK_BUTTONS,
      @Json(name = "REMOTE_CONTROL_CHECK_MOUNTING") @Nullable InspectionResult REMOTE_CONTROL_CHECK_MOUNTING,
      @Json(name = "REMOTE_CONTROL_CHECK_CABLES") @Nullable InspectionResult REMOTE_CONTROL_CHECK_CABLES,
      @Json(name = "REMOTE_CONTROL_CHECK_DESIGN_COVER") @Nullable InspectionResult REMOTE_CONTROL_CHECK_DESIGN_COVER,
      @Json(name = "BATTERY_CHECK_MOUNTING_AND_LOCK") @Nullable InspectionResult BATTERY_CHECK_MOUNTING_AND_LOCK,
      @Json(name = "BATTERY_CHECK_TURN_ON_OFF_BIKE") @Nullable InspectionResult BATTERY_CHECK_TURN_ON_OFF_BIKE,
      @Json(name = "BATTERY_CHECK_COVER_CAP") @Nullable InspectionResult BATTERY_CHECK_COVER_CAP,
      @Json(name = "BATTERY_CHECK_HOUSING") @Nullable InspectionResult BATTERY_CHECK_HOUSING,
      @Json(name = "BATTERY_CHECK_CABLES_AND_CONTACTS") @Nullable InspectionResult BATTERY_CHECK_CABLES_AND_CONTACTS,
      @Json(name = "DRIVE_UNIT_CHECK_DESIGN_COVER") @Nullable InspectionResult DRIVE_UNIT_CHECK_DESIGN_COVER,
      @Json(name = "DRIVE_UNIT_CHECK_MOUNTING") @Nullable InspectionResult DRIVE_UNIT_CHECK_MOUNTING,
      @Json(name = "DRIVE_UNIT_CHECK_CRANK_GUIDES") @Nullable InspectionResult DRIVE_UNIT_CHECK_CRANK_GUIDES,
      @Json(name = "DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS") @Nullable InspectionResult DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS,
      @Json(name = "DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING") @Nullable InspectionResult DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING,
      @Json(name = "DRIVE_UNIT_CHECK_CHAINRING_DAMAGED") @Nullable InspectionResult DRIVE_UNIT_CHECK_CHAINRING_DAMAGED,
      @Json(name = "DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE") @Nullable InspectionResult DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE,
      @Json(name = "DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION") @Nullable InspectionResult DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION,
      @Json(name = "ABS_CHECK_INDICATOR_LAMP_WORKING") @Nullable InspectionResult ABS_CHECK_INDICATOR_LAMP_WORKING,
      @Json(name = "ABS_CHECK_CONTROL_UNIT_MOUNTING") @Nullable InspectionResult ABS_CHECK_CONTROL_UNIT_MOUNTING,
      @Json(name = "ABS_CHECK_CONTROL_UNIT_DAMAGED") @Nullable InspectionResult ABS_CHECK_CONTROL_UNIT_DAMAGED,
      @Json(name = "ABS_CHECK_SPEED_SENSORS") @Nullable InspectionResult ABS_CHECK_SPEED_SENSORS,
      @Json(name = "ABS_CHECK_CABLES") @Nullable InspectionResult ABS_CHECK_CABLES,
      @Json(name = "ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE") @Nullable InspectionResult ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE,
      @Json(name = "BCM_CHECK_HOUSING") @Nullable InspectionResult BCM_CHECK_HOUSING,
      @Json(name = "BCM_CHECK_MOUNTING") @Nullable InspectionResult BCM_CHECK_MOUNTING,
      @Json(name = "BCM_CHECK_CABLES") @Nullable InspectionResult BCM_CHECK_CABLES,
      @Json(name = "BCM_CHECK_CONNECTIONS") @Nullable InspectionResult BCM_CHECK_CONNECTIONS,
      @Json(name = "BRC3300_CHECK_BUTTONS") @Nullable InspectionResult BRC3300_CHECK_BUTTONS,
      @Json(name = "BRC3300_CHECK_MOUNTING") @Nullable InspectionResult BRC3300_CHECK_MOUNTING,
      @Json(name = "BRC3300_CHECK_CABLES") @Nullable InspectionResult BRC3300_CHECK_CABLES,
      @Json(name = "BHU3200_CHECK_HOUSING") @Nullable InspectionResult BHU3200_CHECK_HOUSING,
      @Json(name = "BHU3200_CHECK_CONTACTS") @Nullable InspectionResult BHU3200_CHECK_CONTACTS,
      @Json(name = "BHU3200_CHECK_MOUNTING") @Nullable InspectionResult BHU3200_CHECK_MOUNTING,
      @Json(name = "MISC_UPDATE_SOFTWARE") @Nullable InspectionResult MISC_UPDATE_SOFTWARE,
      @Json(name = "MISC_PERFORM_TEST_DRIVE") @Nullable InspectionResult MISC_PERFORM_TEST_DRIVE,
      @Json(name = "MISC_CHECK_WALK_ASSIST_AND_LIGHT") @Nullable InspectionResult MISC_CHECK_WALK_ASSIST_AND_LIGHT,
      @Json(name = "MISC_CHECK_LIGHT") @Nullable InspectionResult MISC_CHECK_LIGHT,
      @Json(name = "MISC_UPDATE_SERVICE_INTERVAL") @Nullable InspectionResult MISC_UPDATE_SERVICE_INTERVAL
   ) {
      return new EntryDetailsInspectionResultServices(
         HEAD_UNIT_CHECK_DESIGN_COVER,
         HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE,
         HEAD_UNIT_CHECK_BUTTONS,
         HEAD_UNIT_CHECK_CONTACTS,
         HEAD_UNIT_CHECK_MOUNTING,
         HEAD_UNIT_CHECK_CABLES,
         REMOTE_CONTROL_TURN_ON_OFF,
         REMOTE_CONTROL_CHECK_BUTTONS,
         REMOTE_CONTROL_CHECK_MOUNTING,
         REMOTE_CONTROL_CHECK_CABLES,
         REMOTE_CONTROL_CHECK_DESIGN_COVER,
         BATTERY_CHECK_MOUNTING_AND_LOCK,
         BATTERY_CHECK_TURN_ON_OFF_BIKE,
         BATTERY_CHECK_COVER_CAP,
         BATTERY_CHECK_HOUSING,
         BATTERY_CHECK_CABLES_AND_CONTACTS,
         DRIVE_UNIT_CHECK_DESIGN_COVER,
         DRIVE_UNIT_CHECK_MOUNTING,
         DRIVE_UNIT_CHECK_CRANK_GUIDES,
         DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS,
         DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING,
         DRIVE_UNIT_CHECK_CHAINRING_DAMAGED,
         DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE,
         DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION,
         ABS_CHECK_INDICATOR_LAMP_WORKING,
         ABS_CHECK_CONTROL_UNIT_MOUNTING,
         ABS_CHECK_CONTROL_UNIT_DAMAGED,
         ABS_CHECK_SPEED_SENSORS,
         ABS_CHECK_CABLES,
         ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE,
         BCM_CHECK_HOUSING,
         BCM_CHECK_MOUNTING,
         BCM_CHECK_CABLES,
         BCM_CHECK_CONNECTIONS,
         BRC3300_CHECK_BUTTONS,
         BRC3300_CHECK_MOUNTING,
         BRC3300_CHECK_CABLES,
         BHU3200_CHECK_HOUSING,
         BHU3200_CHECK_CONTACTS,
         BHU3200_CHECK_MOUNTING,
         MISC_UPDATE_SOFTWARE,
         MISC_PERFORM_TEST_DRIVE,
         MISC_CHECK_WALK_ASSIST_AND_LIGHT,
         MISC_CHECK_LIGHT,
         MISC_UPDATE_SERVICE_INTERVAL
      );
   }

   public static EntryDetailsInspectionResultServices copy$default(
      EntryDetailsInspectionResultServices var0,
      InspectionResult var1,
      InspectionResult var2,
      InspectionResult var3,
      InspectionResult var4,
      InspectionResult var5,
      InspectionResult var6,
      InspectionResult var7,
      InspectionResult var8,
      InspectionResult var9,
      InspectionResult var10,
      InspectionResult var11,
      InspectionResult var12,
      InspectionResult var13,
      InspectionResult var14,
      InspectionResult var15,
      InspectionResult var16,
      InspectionResult var17,
      InspectionResult var18,
      InspectionResult var19,
      InspectionResult var20,
      InspectionResult var21,
      InspectionResult var22,
      InspectionResult var23,
      InspectionResult var24,
      InspectionResult var25,
      InspectionResult var26,
      InspectionResult var27,
      InspectionResult var28,
      InspectionResult var29,
      InspectionResult var30,
      InspectionResult var31,
      InspectionResult var32,
      InspectionResult var33,
      InspectionResult var34,
      InspectionResult var35,
      InspectionResult var36,
      InspectionResult var37,
      InspectionResult var38,
      InspectionResult var39,
      InspectionResult var40,
      InspectionResult var41,
      InspectionResult var42,
      InspectionResult var43,
      InspectionResult var44,
      InspectionResult var45,
      int var46,
      int var47,
      Object var48
   ) {
      if ((var46 & 1) != 0) {
         var1 = var0.HEAD_UNIT_CHECK_DESIGN_COVER;
      }

      if ((var46 & 2) != 0) {
         var2 = var0.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE;
      }

      if ((var46 & 4) != 0) {
         var3 = var0.HEAD_UNIT_CHECK_BUTTONS;
      }

      if ((var46 & 8) != 0) {
         var4 = var0.HEAD_UNIT_CHECK_CONTACTS;
      }

      if ((var46 & 16) != 0) {
         var5 = var0.HEAD_UNIT_CHECK_MOUNTING;
      }

      if ((var46 & 32) != 0) {
         var6 = var0.HEAD_UNIT_CHECK_CABLES;
      }

      if ((var46 & 64) != 0) {
         var7 = var0.REMOTE_CONTROL_TURN_ON_OFF;
      }

      if ((var46 & 128) != 0) {
         var8 = var0.REMOTE_CONTROL_CHECK_BUTTONS;
      }

      if ((var46 & 256) != 0) {
         var9 = var0.REMOTE_CONTROL_CHECK_MOUNTING;
      }

      if ((var46 & 512) != 0) {
         var10 = var0.REMOTE_CONTROL_CHECK_CABLES;
      }

      if ((var46 & 1024) != 0) {
         var11 = var0.REMOTE_CONTROL_CHECK_DESIGN_COVER;
      }

      if ((var46 & 2048) != 0) {
         var12 = var0.BATTERY_CHECK_MOUNTING_AND_LOCK;
      }

      if ((var46 & 4096) != 0) {
         var13 = var0.BATTERY_CHECK_TURN_ON_OFF_BIKE;
      }

      if ((var46 & 8192) != 0) {
         var14 = var0.BATTERY_CHECK_COVER_CAP;
      }

      if ((var46 & 16384) != 0) {
         var15 = var0.BATTERY_CHECK_HOUSING;
      }

      if ((var46 & 32768) != 0) {
         var16 = var0.BATTERY_CHECK_CABLES_AND_CONTACTS;
      }

      if ((var46 & 65536) != 0) {
         var17 = var0.DRIVE_UNIT_CHECK_DESIGN_COVER;
      }

      if ((var46 & 131072) != 0) {
         var18 = var0.DRIVE_UNIT_CHECK_MOUNTING;
      }

      if ((var46 & 262144) != 0) {
         var19 = var0.DRIVE_UNIT_CHECK_CRANK_GUIDES;
      }

      if ((var46 & 524288) != 0) {
         var20 = var0.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS;
      }

      if ((var46 & 1048576) != 0) {
         var21 = var0.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING;
      }

      if ((var46 & 2097152) != 0) {
         var22 = var0.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED;
      }

      if ((var46 & 4194304) != 0) {
         var23 = var0.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE;
      }

      if ((var46 & 8388608) != 0) {
         var24 = var0.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION;
      }

      if ((var46 & 16777216) != 0) {
         var25 = var0.ABS_CHECK_INDICATOR_LAMP_WORKING;
      }

      if ((var46 & 33554432) != 0) {
         var26 = var0.ABS_CHECK_CONTROL_UNIT_MOUNTING;
      }

      if ((var46 & 67108864) != 0) {
         var27 = var0.ABS_CHECK_CONTROL_UNIT_DAMAGED;
      }

      if ((var46 & 134217728) != 0) {
         var28 = var0.ABS_CHECK_SPEED_SENSORS;
      }

      if ((var46 & 268435456) != 0) {
         var29 = var0.ABS_CHECK_CABLES;
      }

      if ((var46 & 536870912) != 0) {
         var30 = var0.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE;
      }

      if ((var46 & 1073741824) != 0) {
         var31 = var0.BCM_CHECK_HOUSING;
      }

      if ((var46 & -2147483648) != 0) {
         var32 = var0.BCM_CHECK_MOUNTING;
      }

      if ((var47 & 1) != 0) {
         var33 = var0.BCM_CHECK_CABLES;
      }

      if ((var47 & 2) != 0) {
         var34 = var0.BCM_CHECK_CONNECTIONS;
      }

      if ((var47 & 4) != 0) {
         var35 = var0.BRC3300_CHECK_BUTTONS;
      }

      if ((var47 & 8) != 0) {
         var36 = var0.BRC3300_CHECK_MOUNTING;
      }

      if ((var47 & 16) != 0) {
         var37 = var0.BRC3300_CHECK_CABLES;
      }

      if ((var47 & 32) != 0) {
         var38 = var0.BHU3200_CHECK_HOUSING;
      }

      if ((var47 & 64) != 0) {
         var39 = var0.BHU3200_CHECK_CONTACTS;
      }

      if ((var47 & 128) != 0) {
         var40 = var0.BHU3200_CHECK_MOUNTING;
      }

      if ((var47 & 256) != 0) {
         var41 = var0.MISC_UPDATE_SOFTWARE;
      }

      if ((var47 & 512) != 0) {
         var42 = var0.MISC_PERFORM_TEST_DRIVE;
      }

      if ((var47 & 1024) != 0) {
         var43 = var0.MISC_CHECK_WALK_ASSIST_AND_LIGHT;
      }

      if ((var47 & 2048) != 0) {
         var44 = var0.MISC_CHECK_LIGHT;
      }

      if ((var47 & 4096) != 0) {
         var45 = var0.MISC_UPDATE_SERVICE_INTERVAL;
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
         var45
      );
   }

   @NotNull
   @Override
   public String toString() {
      return "EntryDetailsInspectionResultServices(HEAD_UNIT_CHECK_DESIGN_COVER="
         + this.HEAD_UNIT_CHECK_DESIGN_COVER
         + ", HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE="
         + this.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE
         + ", HEAD_UNIT_CHECK_BUTTONS="
         + this.HEAD_UNIT_CHECK_BUTTONS
         + ", HEAD_UNIT_CHECK_CONTACTS="
         + this.HEAD_UNIT_CHECK_CONTACTS
         + ", HEAD_UNIT_CHECK_MOUNTING="
         + this.HEAD_UNIT_CHECK_MOUNTING
         + ", HEAD_UNIT_CHECK_CABLES="
         + this.HEAD_UNIT_CHECK_CABLES
         + ", REMOTE_CONTROL_TURN_ON_OFF="
         + this.REMOTE_CONTROL_TURN_ON_OFF
         + ", REMOTE_CONTROL_CHECK_BUTTONS="
         + this.REMOTE_CONTROL_CHECK_BUTTONS
         + ", REMOTE_CONTROL_CHECK_MOUNTING="
         + this.REMOTE_CONTROL_CHECK_MOUNTING
         + ", REMOTE_CONTROL_CHECK_CABLES="
         + this.REMOTE_CONTROL_CHECK_CABLES
         + ", REMOTE_CONTROL_CHECK_DESIGN_COVER="
         + this.REMOTE_CONTROL_CHECK_DESIGN_COVER
         + ", BATTERY_CHECK_MOUNTING_AND_LOCK="
         + this.BATTERY_CHECK_MOUNTING_AND_LOCK
         + ", BATTERY_CHECK_TURN_ON_OFF_BIKE="
         + this.BATTERY_CHECK_TURN_ON_OFF_BIKE
         + ", BATTERY_CHECK_COVER_CAP="
         + this.BATTERY_CHECK_COVER_CAP
         + ", BATTERY_CHECK_HOUSING="
         + this.BATTERY_CHECK_HOUSING
         + ", BATTERY_CHECK_CABLES_AND_CONTACTS="
         + this.BATTERY_CHECK_CABLES_AND_CONTACTS
         + ", DRIVE_UNIT_CHECK_DESIGN_COVER="
         + this.DRIVE_UNIT_CHECK_DESIGN_COVER
         + ", DRIVE_UNIT_CHECK_MOUNTING="
         + this.DRIVE_UNIT_CHECK_MOUNTING
         + ", DRIVE_UNIT_CHECK_CRANK_GUIDES="
         + this.DRIVE_UNIT_CHECK_CRANK_GUIDES
         + ", DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS="
         + this.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS
         + ", DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING="
         + this.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING
         + ", DRIVE_UNIT_CHECK_CHAINRING_DAMAGED="
         + this.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED
         + ", DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE="
         + this.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE
         + ", DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION="
         + this.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION
         + ", ABS_CHECK_INDICATOR_LAMP_WORKING="
         + this.ABS_CHECK_INDICATOR_LAMP_WORKING
         + ", ABS_CHECK_CONTROL_UNIT_MOUNTING="
         + this.ABS_CHECK_CONTROL_UNIT_MOUNTING
         + ", ABS_CHECK_CONTROL_UNIT_DAMAGED="
         + this.ABS_CHECK_CONTROL_UNIT_DAMAGED
         + ", ABS_CHECK_SPEED_SENSORS="
         + this.ABS_CHECK_SPEED_SENSORS
         + ", ABS_CHECK_CABLES="
         + this.ABS_CHECK_CABLES
         + ", ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE="
         + this.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE
         + ", BCM_CHECK_HOUSING="
         + this.BCM_CHECK_HOUSING
         + ", BCM_CHECK_MOUNTING="
         + this.BCM_CHECK_MOUNTING
         + ", BCM_CHECK_CABLES="
         + this.BCM_CHECK_CABLES
         + ", BCM_CHECK_CONNECTIONS="
         + this.BCM_CHECK_CONNECTIONS
         + ", BRC3300_CHECK_BUTTONS="
         + this.BRC3300_CHECK_BUTTONS
         + ", BRC3300_CHECK_MOUNTING="
         + this.BRC3300_CHECK_MOUNTING
         + ", BRC3300_CHECK_CABLES="
         + this.BRC3300_CHECK_CABLES
         + ", BHU3200_CHECK_HOUSING="
         + this.BHU3200_CHECK_HOUSING
         + ", BHU3200_CHECK_CONTACTS="
         + this.BHU3200_CHECK_CONTACTS
         + ", BHU3200_CHECK_MOUNTING="
         + this.BHU3200_CHECK_MOUNTING
         + ", MISC_UPDATE_SOFTWARE="
         + this.MISC_UPDATE_SOFTWARE
         + ", MISC_PERFORM_TEST_DRIVE="
         + this.MISC_PERFORM_TEST_DRIVE
         + ", MISC_CHECK_WALK_ASSIST_AND_LIGHT="
         + this.MISC_CHECK_WALK_ASSIST_AND_LIGHT
         + ", MISC_CHECK_LIGHT="
         + this.MISC_CHECK_LIGHT
         + ", MISC_UPDATE_SERVICE_INTERVAL="
         + this.MISC_UPDATE_SERVICE_INTERVAL
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.HEAD_UNIT_CHECK_DESIGN_COVER == null ? 0 : this.HEAD_UNIT_CHECK_DESIGN_COVER.hashCode();
      result = result * 31 + (this.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE == null ? 0 : this.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE.hashCode());
      result = result * 31 + (this.HEAD_UNIT_CHECK_BUTTONS == null ? 0 : this.HEAD_UNIT_CHECK_BUTTONS.hashCode());
      result = result * 31 + (this.HEAD_UNIT_CHECK_CONTACTS == null ? 0 : this.HEAD_UNIT_CHECK_CONTACTS.hashCode());
      result = result * 31 + (this.HEAD_UNIT_CHECK_MOUNTING == null ? 0 : this.HEAD_UNIT_CHECK_MOUNTING.hashCode());
      result = result * 31 + (this.HEAD_UNIT_CHECK_CABLES == null ? 0 : this.HEAD_UNIT_CHECK_CABLES.hashCode());
      result = result * 31 + (this.REMOTE_CONTROL_TURN_ON_OFF == null ? 0 : this.REMOTE_CONTROL_TURN_ON_OFF.hashCode());
      result = result * 31 + (this.REMOTE_CONTROL_CHECK_BUTTONS == null ? 0 : this.REMOTE_CONTROL_CHECK_BUTTONS.hashCode());
      result = result * 31 + (this.REMOTE_CONTROL_CHECK_MOUNTING == null ? 0 : this.REMOTE_CONTROL_CHECK_MOUNTING.hashCode());
      result = result * 31 + (this.REMOTE_CONTROL_CHECK_CABLES == null ? 0 : this.REMOTE_CONTROL_CHECK_CABLES.hashCode());
      result = result * 31 + (this.REMOTE_CONTROL_CHECK_DESIGN_COVER == null ? 0 : this.REMOTE_CONTROL_CHECK_DESIGN_COVER.hashCode());
      result = result * 31 + (this.BATTERY_CHECK_MOUNTING_AND_LOCK == null ? 0 : this.BATTERY_CHECK_MOUNTING_AND_LOCK.hashCode());
      result = result * 31 + (this.BATTERY_CHECK_TURN_ON_OFF_BIKE == null ? 0 : this.BATTERY_CHECK_TURN_ON_OFF_BIKE.hashCode());
      result = result * 31 + (this.BATTERY_CHECK_COVER_CAP == null ? 0 : this.BATTERY_CHECK_COVER_CAP.hashCode());
      result = result * 31 + (this.BATTERY_CHECK_HOUSING == null ? 0 : this.BATTERY_CHECK_HOUSING.hashCode());
      result = result * 31 + (this.BATTERY_CHECK_CABLES_AND_CONTACTS == null ? 0 : this.BATTERY_CHECK_CABLES_AND_CONTACTS.hashCode());
      result = result * 31 + (this.DRIVE_UNIT_CHECK_DESIGN_COVER == null ? 0 : this.DRIVE_UNIT_CHECK_DESIGN_COVER.hashCode());
      result = result * 31 + (this.DRIVE_UNIT_CHECK_MOUNTING == null ? 0 : this.DRIVE_UNIT_CHECK_MOUNTING.hashCode());
      result = result * 31 + (this.DRIVE_UNIT_CHECK_CRANK_GUIDES == null ? 0 : this.DRIVE_UNIT_CHECK_CRANK_GUIDES.hashCode());
      result = result * 31 + (this.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS == null ? 0 : this.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS.hashCode());
      result = result * 31 + (this.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING == null ? 0 : this.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING.hashCode());
      result = result * 31 + (this.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED == null ? 0 : this.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED.hashCode());
      result = result * 31 + (this.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE == null ? 0 : this.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE.hashCode());
      result = result * 31
         + (this.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION == null ? 0 : this.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION.hashCode());
      result = result * 31 + (this.ABS_CHECK_INDICATOR_LAMP_WORKING == null ? 0 : this.ABS_CHECK_INDICATOR_LAMP_WORKING.hashCode());
      result = result * 31 + (this.ABS_CHECK_CONTROL_UNIT_MOUNTING == null ? 0 : this.ABS_CHECK_CONTROL_UNIT_MOUNTING.hashCode());
      result = result * 31 + (this.ABS_CHECK_CONTROL_UNIT_DAMAGED == null ? 0 : this.ABS_CHECK_CONTROL_UNIT_DAMAGED.hashCode());
      result = result * 31 + (this.ABS_CHECK_SPEED_SENSORS == null ? 0 : this.ABS_CHECK_SPEED_SENSORS.hashCode());
      result = result * 31 + (this.ABS_CHECK_CABLES == null ? 0 : this.ABS_CHECK_CABLES.hashCode());
      result = result * 31
         + (this.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE == null ? 0 : this.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE.hashCode());
      result = result * 31 + (this.BCM_CHECK_HOUSING == null ? 0 : this.BCM_CHECK_HOUSING.hashCode());
      result = result * 31 + (this.BCM_CHECK_MOUNTING == null ? 0 : this.BCM_CHECK_MOUNTING.hashCode());
      result = result * 31 + (this.BCM_CHECK_CABLES == null ? 0 : this.BCM_CHECK_CABLES.hashCode());
      result = result * 31 + (this.BCM_CHECK_CONNECTIONS == null ? 0 : this.BCM_CHECK_CONNECTIONS.hashCode());
      result = result * 31 + (this.BRC3300_CHECK_BUTTONS == null ? 0 : this.BRC3300_CHECK_BUTTONS.hashCode());
      result = result * 31 + (this.BRC3300_CHECK_MOUNTING == null ? 0 : this.BRC3300_CHECK_MOUNTING.hashCode());
      result = result * 31 + (this.BRC3300_CHECK_CABLES == null ? 0 : this.BRC3300_CHECK_CABLES.hashCode());
      result = result * 31 + (this.BHU3200_CHECK_HOUSING == null ? 0 : this.BHU3200_CHECK_HOUSING.hashCode());
      result = result * 31 + (this.BHU3200_CHECK_CONTACTS == null ? 0 : this.BHU3200_CHECK_CONTACTS.hashCode());
      result = result * 31 + (this.BHU3200_CHECK_MOUNTING == null ? 0 : this.BHU3200_CHECK_MOUNTING.hashCode());
      result = result * 31 + (this.MISC_UPDATE_SOFTWARE == null ? 0 : this.MISC_UPDATE_SOFTWARE.hashCode());
      result = result * 31 + (this.MISC_PERFORM_TEST_DRIVE == null ? 0 : this.MISC_PERFORM_TEST_DRIVE.hashCode());
      result = result * 31 + (this.MISC_CHECK_WALK_ASSIST_AND_LIGHT == null ? 0 : this.MISC_CHECK_WALK_ASSIST_AND_LIGHT.hashCode());
      result = result * 31 + (this.MISC_CHECK_LIGHT == null ? 0 : this.MISC_CHECK_LIGHT.hashCode());
      return result * 31 + (this.MISC_UPDATE_SERVICE_INTERVAL == null ? 0 : this.MISC_UPDATE_SERVICE_INTERVAL.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntryDetailsInspectionResultServices var2)) {
         return false;
      } else if (this.HEAD_UNIT_CHECK_DESIGN_COVER != var2.HEAD_UNIT_CHECK_DESIGN_COVER) {
         return false;
      } else if (this.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE != var2.HEAD_UNIT_CHECK_TURN_ON_OFF_BIKE) {
         return false;
      } else if (this.HEAD_UNIT_CHECK_BUTTONS != var2.HEAD_UNIT_CHECK_BUTTONS) {
         return false;
      } else if (this.HEAD_UNIT_CHECK_CONTACTS != var2.HEAD_UNIT_CHECK_CONTACTS) {
         return false;
      } else if (this.HEAD_UNIT_CHECK_MOUNTING != var2.HEAD_UNIT_CHECK_MOUNTING) {
         return false;
      } else if (this.HEAD_UNIT_CHECK_CABLES != var2.HEAD_UNIT_CHECK_CABLES) {
         return false;
      } else if (this.REMOTE_CONTROL_TURN_ON_OFF != var2.REMOTE_CONTROL_TURN_ON_OFF) {
         return false;
      } else if (this.REMOTE_CONTROL_CHECK_BUTTONS != var2.REMOTE_CONTROL_CHECK_BUTTONS) {
         return false;
      } else if (this.REMOTE_CONTROL_CHECK_MOUNTING != var2.REMOTE_CONTROL_CHECK_MOUNTING) {
         return false;
      } else if (this.REMOTE_CONTROL_CHECK_CABLES != var2.REMOTE_CONTROL_CHECK_CABLES) {
         return false;
      } else if (this.REMOTE_CONTROL_CHECK_DESIGN_COVER != var2.REMOTE_CONTROL_CHECK_DESIGN_COVER) {
         return false;
      } else if (this.BATTERY_CHECK_MOUNTING_AND_LOCK != var2.BATTERY_CHECK_MOUNTING_AND_LOCK) {
         return false;
      } else if (this.BATTERY_CHECK_TURN_ON_OFF_BIKE != var2.BATTERY_CHECK_TURN_ON_OFF_BIKE) {
         return false;
      } else if (this.BATTERY_CHECK_COVER_CAP != var2.BATTERY_CHECK_COVER_CAP) {
         return false;
      } else if (this.BATTERY_CHECK_HOUSING != var2.BATTERY_CHECK_HOUSING) {
         return false;
      } else if (this.BATTERY_CHECK_CABLES_AND_CONTACTS != var2.BATTERY_CHECK_CABLES_AND_CONTACTS) {
         return false;
      } else if (this.DRIVE_UNIT_CHECK_DESIGN_COVER != var2.DRIVE_UNIT_CHECK_DESIGN_COVER) {
         return false;
      } else if (this.DRIVE_UNIT_CHECK_MOUNTING != var2.DRIVE_UNIT_CHECK_MOUNTING) {
         return false;
      } else if (this.DRIVE_UNIT_CHECK_CRANK_GUIDES != var2.DRIVE_UNIT_CHECK_CRANK_GUIDES) {
         return false;
      } else if (this.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS != var2.DRIVE_UNIT_CHECK_CABLES_AND_CONTACTS) {
         return false;
      } else if (this.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING != var2.DRIVE_UNIT_CHECK_CHAINRING_INTAKE_AND_LOCKRING) {
         return false;
      } else if (this.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED != var2.DRIVE_UNIT_CHECK_CHAINRING_DAMAGED) {
         return false;
      } else if (this.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE != var2.DRIVE_UNIT_CHECK_BEARING_AND_UPGRADE) {
         return false;
      } else if (this.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION != var2.DRIVE_UNIT_CHECK_SPEED_SENSOR_AND_MAGNET_POSITION) {
         return false;
      } else if (this.ABS_CHECK_INDICATOR_LAMP_WORKING != var2.ABS_CHECK_INDICATOR_LAMP_WORKING) {
         return false;
      } else if (this.ABS_CHECK_CONTROL_UNIT_MOUNTING != var2.ABS_CHECK_CONTROL_UNIT_MOUNTING) {
         return false;
      } else if (this.ABS_CHECK_CONTROL_UNIT_DAMAGED != var2.ABS_CHECK_CONTROL_UNIT_DAMAGED) {
         return false;
      } else if (this.ABS_CHECK_SPEED_SENSORS != var2.ABS_CHECK_SPEED_SENSORS) {
         return false;
      } else if (this.ABS_CHECK_CABLES != var2.ABS_CHECK_CABLES) {
         return false;
      } else if (this.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE != var2.ABS_CHECK_BRAKE_SYSTEM_WATERPROOF_EROSION_NOISE) {
         return false;
      } else if (this.BCM_CHECK_HOUSING != var2.BCM_CHECK_HOUSING) {
         return false;
      } else if (this.BCM_CHECK_MOUNTING != var2.BCM_CHECK_MOUNTING) {
         return false;
      } else if (this.BCM_CHECK_CABLES != var2.BCM_CHECK_CABLES) {
         return false;
      } else if (this.BCM_CHECK_CONNECTIONS != var2.BCM_CHECK_CONNECTIONS) {
         return false;
      } else if (this.BRC3300_CHECK_BUTTONS != var2.BRC3300_CHECK_BUTTONS) {
         return false;
      } else if (this.BRC3300_CHECK_MOUNTING != var2.BRC3300_CHECK_MOUNTING) {
         return false;
      } else if (this.BRC3300_CHECK_CABLES != var2.BRC3300_CHECK_CABLES) {
         return false;
      } else if (this.BHU3200_CHECK_HOUSING != var2.BHU3200_CHECK_HOUSING) {
         return false;
      } else if (this.BHU3200_CHECK_CONTACTS != var2.BHU3200_CHECK_CONTACTS) {
         return false;
      } else if (this.BHU3200_CHECK_MOUNTING != var2.BHU3200_CHECK_MOUNTING) {
         return false;
      } else if (this.MISC_UPDATE_SOFTWARE != var2.MISC_UPDATE_SOFTWARE) {
         return false;
      } else if (this.MISC_PERFORM_TEST_DRIVE != var2.MISC_PERFORM_TEST_DRIVE) {
         return false;
      } else if (this.MISC_CHECK_WALK_ASSIST_AND_LIGHT != var2.MISC_CHECK_WALK_ASSIST_AND_LIGHT) {
         return false;
      } else {
         return this.MISC_CHECK_LIGHT != var2.MISC_CHECK_LIGHT ? false : this.MISC_UPDATE_SERVICE_INTERVAL == var2.MISC_UPDATE_SERVICE_INTERVAL;
      }
   }

   public EntryDetailsInspectionResultServices() {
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
         -1,
         8191,
         null
      );
   }
}
