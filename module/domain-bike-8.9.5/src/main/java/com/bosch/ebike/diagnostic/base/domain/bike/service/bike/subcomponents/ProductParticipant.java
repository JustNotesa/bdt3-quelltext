package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.SettableBikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike.Errors.ComponentDisconnected;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeMethod;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component.Errors.TransformerReturnedNull;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.ComponentMessageBusWrapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.SuccessSubscriberKt;
import com.bosch.ebike.diagnostic.common.bus.AddressBook;
import com.bosch.ebike.diagnostic.common.bus.Constraint;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.bus.Event;
import com.bosch.ebike.diagnostic.common.bus.Method;
import com.bosch.ebike.diagnostic.common.bus.AbstractParticipant.SilentUpdateMessage;
import com.bosch.ebike.diagnostic.common.bus.legacy.LegacyParticipant;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Forbidden;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.Request;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService.MessageBusError;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService.RetiredRequest;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.Request.ReadRequest;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.Request.RpcRequest;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.Request.WriteRequest;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.SubscribableDataPoint;
import com.bosch.ebike.messagebus.SubscribeCallback;
import com.bosch.ebike.messagebus.WritableDataPoint;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00f5\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014*\u00018\b'\u0018\u0000 \u009d\u0001*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0004\u009d\u0001\u009e\u0001B'\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0014\u0010B\u001a\u00020C2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0004J(\u0010E\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG0\u0012H\u0002J\u0014\u0010I\u001a\u00020J2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0004J\b\u0010K\u001a\u00020JH\u0014J\u0085\u0001\u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u0002HP0N0M\"\u0004\b\u0001\u0010Q\"\u0004\b\u0002\u0010R\"\u0004\b\u0003\u0010S\"\u0004\b\u0004\u0010P2\u0006\u0010T\u001a\u00020J2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u0002HR\u0012\u0004\u0012\u0002HS0V2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u0002HQ\u0012\u0004\u0012\u0002HR0X2\u0014\u0010Y\u001a\u0010\u0012\u0004\u0012\u0002HS\u0012\u0004\u0012\u0002HP\u0018\u00010X2\u0006\u0010Z\u001a\u0002HQH\u0004\u00a2\u0006\u0002\u0010[J\"\u0010\\\u001a\u00020C2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010\u00142\b\u0010_\u001a\u0004\u0018\u00010`H\u0004J\b\u0010a\u001a\u00020CH\u0014J#\u0010b\u001a\u0004\u0018\u0001Hc\"\u0004\b\u0001\u0010c2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hc0\u0007H\u0014\u00a2\u0006\u0002\u0010dJ(\u0010e\u001a\u000e\u0012\u0004\u0012\u0002Hf\u0012\u0002\b\u0003\u0018\u00010\u0012\"\u0004\b\u0001\u0010f2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hf0\u0007H\u0002J\u0012\u0010g\u001a\u00020(2\n\u0010U\u001a\u0006\u0012\u0002\b\u00030'J\u0012\u0010h\u001a\u00020C2\b\u0010_\u001a\u0004\u0018\u00010`H\u0002J0\u0010i\u001a\u00020C\"\u0004\b\u0001\u0010F2\u0018\u0010j\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u0002HF0N0M2\u0006\u0010k\u001a\u00020OH\u0002J\u0018\u0010l\u001a\u00020C2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010\u0014H\u0002J\b\u0010m\u001a\u00020CH$J\b\u0010n\u001a\u00020CH\u0014J\u0018\u0010o\u001a\u00020C2\u000e\u0010]\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010\u0014H\u0014J\u0016\u0010p\u001a\u00020C2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u0014H\u0014JB\u0010q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u0002HF0N0M\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0006\u0010T\u001a\u00020J2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG0\u0012H\u0002J6\u0010q\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u0002Hr0N0M\"\u0004\b\u0001\u0010r2\u0006\u0010T\u001a\u00020J2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hr0\u0007H\u0004JF\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HF0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002HG0u2\u0014\u0010v\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HF0&H\u0004J*\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010r2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hr0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002Hr0uH\u0004J0\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0006\u0010w\u001a\u00020J2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG0\u0012H\u0004J2\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010r2\u0006\u0010x\u001a\u00020J2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hr0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002Hr0uH\u0004JV\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0006\u0010w\u001a\u00020J2\u0006\u0010x\u001a\u00020J2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HF0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002HG0u2\u0014\u0010v\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HF0&H\u0004J:\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010r2\u0006\u0010w\u001a\u00020J2\u0006\u0010x\u001a\u00020J2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hr0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002Hr0uH\u0004JT\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020^0\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HF0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002HG0u2\u0014\u0010v\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HF0&H\u0004Jj\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020^0\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HF0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002HG0u2\u0014\u0010v\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HF0&2\u0014\u0010z\u001a\u0010\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG\u0018\u00010&H\u0004J8\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010r2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020^0\u00142\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hr0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002Hr0uH\u0004J@\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010r2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u00142\u0006\u0010x\u001a\u00020J2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hr0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002Hr0uH\u0004Jd\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020^0\u00142\u0006\u0010w\u001a\u00020J2\u0006\u0010x\u001a\u00020J2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HF0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002HG0u2\u0014\u0010v\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HF0&H\u0004Jz\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\f\u0010y\u001a\b\u0012\u0004\u0012\u00020^0\u00142\u0006\u0010w\u001a\u00020J2\u0006\u0010x\u001a\u00020J2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002HF0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002HG0u2\u0014\u0010v\u001a\u0010\u0012\u0004\u0012\u0002HG\u0012\u0006\u0012\u0004\u0018\u0001HF0&2\u0014\u0010z\u001a\u0010\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG\u0018\u00010&H\u0004JH\u0010s\u001a\u00020C\"\u0004\b\u0001\u0010r2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020^0\u00142\u0006\u0010w\u001a\u00020J2\u0006\u0010x\u001a\u00020J2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hr0\u00072\f\u0010t\u001a\b\u0012\u0004\u0012\u0002Hr0uH\u0004J*\u0010{\u001a\u00020C\"\u0004\b\u0001\u0010\u00012\f\u0010|\u001a\b\u0012\u0004\u0012\u0002H\u00010}2\f\u0010U\u001a\b\u0012\u0004\u0012\u0002H\u00010~H\u0004JE\u0010{\u001a\u00020C\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u007f2\f\u0010|\u001a\b\u0012\u0004\u0012\u0002H\u007f0}2\f\u0010U\u001a\b\u0012\u0004\u0012\u0002H\u00010~2\u0013\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u007f0&H\u0004J?\u0010\u0081\u0001\u001a\u00020C\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u007f2\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u007f0\u0083\u00012\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u007f0VH\u0004Ju\u0010\u0081\u0001\u001a\u00020C\"\u0004\b\u0001\u0010Q\"\u0004\b\u0002\u0010R\"\u0004\b\u0003\u0010S\"\u0004\b\u0004\u0010P2\u0014\u0010\u0082\u0001\u001a\u000f\u0012\u0004\u0012\u0002HQ\u0012\u0004\u0012\u0002HP0\u0083\u00012\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u0002HR\u0012\u0004\u0012\u0002HS0V2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u0002HQ\u0012\u0004\u0012\u0002HR0&2\u0014\u0010Y\u001a\u0010\u0012\u0004\u0012\u0002HS\u0012\u0004\u0012\u0002HP\u0018\u00010&H\u0004J)\u0010\u0084\u0001\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG0\u0012H\u0002JH\u0010\u0085\u0001\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG0\u00122\r\u0010U\u001a\t\u0012\u0004\u0012\u0002HF0\u0086\u00012\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u0002HG0\u0088\u0001H\u0002J\u0015\u0010\u0089\u0001\u001a\u00020C2\n\u0010D\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0004J$\u0010\u008a\u0001\u001a\t\u0012\u0004\u0012\u0002Hc0\u008b\u0001\"\u0004\b\u0001\u0010c2\f\u0010D\u001a\b\u0012\u0004\u0012\u0002Hc0\u0007H\u0004J\u0012\u0010\u008c\u0001\u001a\u00020C2\t\u0010\u008d\u0001\u001a\u0004\u0018\u00010`J$\u0010\u008e\u0001\u001a\u00020J2\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010^2\u000e\u0010D\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0012H\u0002J\t\u0010\u0090\u0001\u001a\u00020CH\u0016J\t\u0010\u0091\u0001\u001a\u00020CH$JV\u0010\u0092\u0001\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0007\u0010\u0093\u0001\u001a\u00020(2\f\u0010U\u001a\b\u0012\u0004\u0012\u0002HG0~2\u0013\u0010\u0094\u0001\u001a\u000e\u0012\u0004\u0012\u0002HG\u0012\u0004\u0012\u0002HF0&2\u0013\u0010\u0095\u0001\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u00020C0&H\u0004Jb\u0010\u0096\u0001\u001a\u00020C\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0007\u0010\u0097\u0001\u001a\u00020(2\u0019\u0010\u0098\u0001\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u0002HF0N0M2\u0013\u0010\u0099\u0001\u001a\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u0002HG0N2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG0\u0012H\u0002Jn\u0010\u009a\u0001\u001a \u0012\u0004\u0012\u00020O\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u0002HF0N0M0N\"\u0004\b\u0001\u0010F\"\u0004\b\u0002\u0010G2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u0002HG0\u00122\u000e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u0002HG0\u0088\u00012\u0007\u0010\u009b\u0001\u001a\u0002HF2\u0006\u0010T\u001a\u00020JH\u0002\u00a2\u0006\u0003\u0010\u009c\u0001R\u0013\u0010\u0004\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000RR\u0010\u0010\u001aF\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\u0002\b\u0003 \u0013*\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00120\u0012 \u0013*\"\u0012\u001c\u0012\u001a\u0012\u0002\b\u0003\u0012\u0002\b\u0003 \u0013*\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00120\u0012\u0018\u00010\u00140\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00068TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019RB\u0010\u001a\u001a6\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0013*\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0007 \u0013*\u001a\u0012\u0014\u0012\u0012\u0012\u0002\b\u0003 \u0013*\b\u0012\u0002\b\u0003\u0018\u00010\u00070\u0007\u0018\u00010\u00140\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\u00020\u001c8DX\u0084\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R!\u0010%\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030'\u0012\u0004\u0012\u00020(0&\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R(\u0010+\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00120,8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010-\u001a\u00020.8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u0012\u00103\u001a\u000204X\u00a4\u0004\u00a2\u0006\u0006\u001a\u0004\b5\u00106R\u0016\u00107\u001a\b\u0012\u0004\u0012\u00028\u000008X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u00109R\u001e\u0010:\u001a\u00020;8\u0004@\u0004X\u0085.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0018\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030A0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u009f\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant;",
         "A",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "Lcom/bosch/ebike/diagnostic/common/bus/legacy/LegacyParticipant;",
         "baseAddressBook",
         "additionalDataPointTypes",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "componentAddresses",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ComponentAddresses;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;Ljava/util/List;Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ComponentAddresses;)V",
         "getBaseAddressBook",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "bikeDataPointsToRefreshOnConnection",
         "",
         "bulkReadSinceLastConnect",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant$MessageBusMapping;",
         "kotlin.jvm.PlatformType",
         "",
         "getComponentAddresses",
         "()Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ComponentAddresses;",
         "dataPointsForClearOnConnectionLoss",
         "getDataPointsForClearOnConnectionLoss",
         "()Ljava/util/List;",
         "dataPointsInBulkReadQueue",
         "dataPointsInBulkReadQueueMutex",
         "",
         "getDataPointsInBulkReadQueueMutex",
         "()Ljava/lang/Object;",
         "executorService",
         "Ljava/util/concurrent/ExecutorService;",
         "getExecutorService",
         "()Ljava/util/concurrent/ExecutorService;",
         "setExecutorService",
         "(Ljava/util/concurrent/ExecutorService;)V",
         "fallbackDataPointName",
         "Lkotlin/Function1;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
         "",
         "getFallbackDataPointName",
         "()Lkotlin/jvm/functions/Function1;",
         "mappingToBikeDataPoints",
         "",
         "messageBusSchedulerService",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "getMessageBusSchedulerService",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "setMessageBusSchedulerService",
         "(Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;)V",
         "messageBusWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "getMessageBusWrapper",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "retryCount",
         "com/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant$retryCount$1",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant$retryCount$1;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "setSettings",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "subscriptions",
         "Lcom/bosch/ebike/messagebus/SubscribeCallback;",
         "addDataPointToBulkReadQueue",
         "",
         "dp",
         "autoReadOrSubscribeViaMessageBus",
         "P1",
         "P2",
         "mapping",
         "bulkReadQueueContains",
         "",
         "calculateComponentConnectedAndReadOut",
         "callBikeRpcFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "R2",
         "A1",
         "A2",
         "R1",
         "inBackground",
         "dataPoint",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "toBike",
         "Ljava/util/function/Function;",
         "fromBike",
         "arg",
         "(ZLcom/bosch/ebike/messagebus/CallableDataPoint;Ljava/util/function/Function;Ljava/util/function/Function;Ljava/lang/Object;)Ljava/util/concurrent/CompletableFuture;",
         "doBulkReadOrClear",
         "useCases",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "connected",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "doInit",
         "getDataPointDefaultValue",
         "T1",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)Ljava/lang/Object;",
         "getMapping",
         "T",
         "getMessageBusDataPointName",
         "handleConnectionChange",
         "handleError",
         "result",
         "e",
         "handleMainUseCaseChange",
         "logMainIdentificationData",
         "onConnectionLoss",
         "onMainUseCasesChanged",
         "onProductConnection",
         "readOwnBikeDataPoint",
         "P",
         "registerBikeDataPoint",
         "bikeDataPoint",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "readTransformer",
         "autoRead",
         "subscribeIfPossible",
         "roles",
         "writeTransformer",
         "registerBikeEvent",
         "event",
         "Lcom/bosch/ebike/diagnostic/common/bus/Event;",
         "Lcom/bosch/ebike/messagebus/SubscribableDataPoint;",
         "R",
         "transformer",
         "registerBikeRpc",
         "method",
         "Lcom/bosch/ebike/diagnostic/common/bus/Method;",
         "registerForceUpdate",
         "registerWriteToMessageBus",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/SettableBikeDataPoint;",
         "messageBusDataPoint",
         "Lcom/bosch/ebike/messagebus/WritableDataPoint;",
         "removeDataPointFromBulkReadQueue",
         "resetDataPoint",
         "Lcom/bosch/ebike/diagnostic/common/bus/AbstractParticipant$SilentUpdateMessage;",
         "setConnectedState",
         "newValue",
         "shouldBulkReadDataPoint",
         "role",
         "shutdown",
         "subscribeConnectedState",
         "subscribeViaMessagebus",
         "dpName",
         "readFunction",
         "callback",
         "updateCache",
         "actionName",
         "future",
         "dataFromBike",
         "writeToMessageBus",
         "value",
         "(Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant$MessageBusMapping;Lcom/bosch/ebike/messagebus/WritableDataPoint;Ljava/lang/Object;Z)Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Companion",
         "MessageBusMapping",
         "domain-bike"
   }
)
@ExperimentalUnsignedTypes
public abstract class ProductParticipant<A extends Product> extends LegacyParticipant {
   @NotNull
   public static final ProductParticipant.Companion Companion = new ProductParticipant.Companion(null);
   @NotNull
   private final A baseAddressBook;
   @NotNull
   private final ComponentAddresses componentAddresses;
   @NotNull
   private final ProductParticipant.retryCount$1 retryCount;
   private final Set<ProductParticipant.MessageBusMapping<?, ?>> bulkReadSinceLastConnect;
   private final Set<DataPoint<?>> dataPointsInBulkReadQueue;
   @NotNull
   private final List<SubscribeCallback<?>> subscriptions;
   @Inject
   @Named("singleThreadedExecutor")
   protected ExecutorService executorService;
   @Inject
   protected MessageBusSchedulerService messageBusSchedulerService;
   @Inject
   protected Settings settings;
   @JvmField
   @NotNull
   public final Map<DataPoint<?>, ProductParticipant.MessageBusMapping<?, ?>> mappingToBikeDataPoints;
   @NotNull
   private final List<DataPoint<?>> bikeDataPointsToRefreshOnConnection;
   @NotNull
   private final Function1<BikeDataPoint<?>, String> fallbackDataPointName;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductParticipant.class);

   public ProductParticipant(
      @NotNull A baseAddressBook, @NotNull List<? extends DataPoint<?>> additionalDataPointTypes, @NotNull ComponentAddresses componentAddresses
   ) {
      super(baseAddressBook, init$args$0(baseAddressBook, additionalDataPointTypes, componentAddresses));
      this.baseAddressBook = (A)baseAddressBook;
      this.componentAddresses = componentAddresses;
      this.retryCount = new ProductParticipant.retryCount$1(this);
      this.bulkReadSinceLastConnect = Collections.synchronizedSet(new HashSet<>());
      this.dataPointsInBulkReadQueue = Collections.synchronizedSet(new HashSet<>());
      this.subscriptions = new ArrayList<>();
      this.registerDataPoint(this.retryCount, 0);
      this.silentUpdate(this.baseAddressBook.getDataPoints().getComponentConnectedAndFullyReadOut(), false);
      this.mappingToBikeDataPoints = new HashMap<>();
      this.bikeDataPointsToRefreshOnConnection = new ArrayList<>();
      this.fallbackDataPointName = ProductParticipant.fallbackDataPointName$1.INSTANCE;
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <A extends Product, T> T init$args$0(A baseAddressBook, List<? extends DataPoint<?>> additionalDataPointTypes, ComponentAddresses componentAddresses) {
      Intrinsics.checkNotNullParameter(baseAddressBook, "baseAddressBook");
      Intrinsics.checkNotNullParameter(additionalDataPointTypes, "additionalDataPointTypes");
      Intrinsics.checkNotNullParameter(componentAddresses, "componentAddresses");
      AddressBook addressBook = baseAddressBook;
      DataPoint[] baseDataPoints = new DataPoint[]{
         baseAddressBook.getDataPoints().getConnectedState(),
         baseAddressBook.getDataPoints().getManufacturingDate(),
         baseAddressBook.getDataPoints().getComponentConnectedAndFullyReadOut()
      };
      Object allDataPoints = Stream.concat(Stream.of(baseDataPoints), additionalDataPointTypes.stream()).collect(Collectors.toList());
      Intrinsics.checkNotNullExpressionValue(allDataPoints, "concat(Stream.of(baseAdd\u2026lect(Collectors.toList())");
      return (T)((List<? extends DataPoint<?>>)allDataPoints);
   }

   @NotNull
   public final A getBaseAddressBook() {
      return this.baseAddressBook;
   }

   @NotNull
   public final ComponentAddresses getComponentAddresses() {
      return this.componentAddresses;
   }

   @NotNull
   protected final ExecutorService getExecutorService() {
      if (this.executorService != null) {
         return this.executorService;
      }

      Intrinsics.throwUninitializedPropertyAccessException("executorService");
      return null;
   }

   protected final void setExecutorService(@NotNull ExecutorService $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.executorService = $set$$$;
   }

   @NotNull
   protected final MessageBusSchedulerService getMessageBusSchedulerService() {
      if (this.messageBusSchedulerService != null) {
         return this.messageBusSchedulerService;
      }

      Intrinsics.throwUninitializedPropertyAccessException("messageBusSchedulerService");
      return null;
   }

   protected final void setMessageBusSchedulerService(@NotNull MessageBusSchedulerService $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.messageBusSchedulerService = $set$$$;
   }

   @NotNull
   protected final Settings getSettings() {
      if (this.settings != null) {
         return this.settings;
      }

      Intrinsics.throwUninitializedPropertyAccessException("settings");
      return null;
   }

   protected final void setSettings(@NotNull Settings $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.settings = $set$$$;
   }

   @NotNull
   protected abstract ComponentMessageBusWrapper getMessageBusWrapper();

   protected final <P> void registerBikeDataPoint(@NotNull DataPoint<P> dp, @NotNull ReadableDataPoint<P> bikeDataPoint) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      this.registerBikeDataPoint(true, new ProductParticipant.MessageBusMapping(null, dp, bikeDataPoint, identity(), null, identity(), false, 81, null));
   }

   protected final <P> void registerBikeDataPoint(
      @NotNull Set<? extends MainUseCase> roles, @NotNull DataPoint<P> dp, @NotNull ReadableDataPoint<P> bikeDataPoint
   ) {
      Intrinsics.checkNotNullParameter(roles, "roles");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      this.registerBikeDataPoint(true, new ProductParticipant.MessageBusMapping(roles, dp, bikeDataPoint, identity(), null, identity(), false, 80, null));
   }

   protected final <P> void registerBikeDataPoint(
      @NotNull Set<? extends MainUseCase> useCases, boolean subscribeIfPossible, @NotNull DataPoint<P> dp, @NotNull ReadableDataPoint<P> bikeDataPoint
   ) {
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      this.registerBikeDataPoint(
         true, new ProductParticipant.MessageBusMapping(useCases, dp, bikeDataPoint, identity(), null, identity(), subscribeIfPossible, 16, null)
      );
   }

   protected final <P> void registerBikeDataPoint(boolean subscribeIfPossible, @NotNull DataPoint<P> dp, @NotNull ReadableDataPoint<P> bikeDataPoint) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      this.registerBikeDataPoint(
         true, new ProductParticipant.MessageBusMapping(null, dp, bikeDataPoint, identity(), null, identity(), subscribeIfPossible, 17, null)
      );
   }

   protected final <P> void registerBikeDataPoint(
      boolean autoRead, boolean subscribeIfPossible, @NotNull DataPoint<P> dp, @NotNull ReadableDataPoint<P> bikeDataPoint
   ) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      this.registerBikeDataPoint(
         autoRead, new ProductParticipant.MessageBusMapping(null, dp, bikeDataPoint, identity(), null, identity(), subscribeIfPossible, 17, null)
      );
   }

   protected final <P> void registerBikeDataPoint(
      @NotNull Set<? extends MainUseCase> useCases,
      boolean autoRead,
      boolean subscribeIfPossible,
      @NotNull DataPoint<P> dp,
      @NotNull ReadableDataPoint<P> bikeDataPoint
   ) {
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      this.registerBikeDataPoint(
         autoRead, new ProductParticipant.MessageBusMapping(useCases, dp, bikeDataPoint, identity(), null, identity(), subscribeIfPossible, 16, null)
      );
   }

   protected final <P1, P2> void registerBikeDataPoint(
      @NotNull DataPoint<P1> dp, @NotNull ReadableDataPoint<P2> bikeDataPoint, @NotNull Function1<? super P2, ? extends P1> readTransformer
   ) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      this.registerBikeDataPoint(true, new ProductParticipant.MessageBusMapping<>(null, dp, bikeDataPoint, readTransformer, null, null, false, 113, null));
   }

   protected final <P1, P2> void registerBikeDataPoint(
      @NotNull Set<? extends MainUseCase> roles,
      @NotNull DataPoint<P1> dp,
      @NotNull ReadableDataPoint<P2> bikeDataPoint,
      @NotNull Function1<? super P2, ? extends P1> readTransformer
   ) {
      Intrinsics.checkNotNullParameter(roles, "roles");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      this.registerBikeDataPoint(true, new ProductParticipant.MessageBusMapping<>(roles, dp, bikeDataPoint, readTransformer, null, null, false, 112, null));
   }

   protected final <P1, P2> void registerBikeDataPoint(
      boolean autoRead,
      boolean subscribeIfPossible,
      @NotNull DataPoint<P1> dp,
      @NotNull ReadableDataPoint<P2> bikeDataPoint,
      @NotNull Function1<? super P2, ? extends P1> readTransformer
   ) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      this.registerBikeDataPoint(
         autoRead, new ProductParticipant.MessageBusMapping<>(null, dp, bikeDataPoint, readTransformer, null, null, subscribeIfPossible, 49, null)
      );
   }

   protected final <P1, P2> void registerBikeDataPoint(
      @NotNull Set<? extends MainUseCase> roles,
      boolean autoRead,
      boolean subscribeIfPossible,
      @NotNull DataPoint<P1> dp,
      @NotNull ReadableDataPoint<P2> bikeDataPoint,
      @NotNull Function1<? super P2, ? extends P1> readTransformer
   ) {
      Intrinsics.checkNotNullParameter(roles, "roles");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      this.registerBikeDataPoint(
         autoRead, new ProductParticipant.MessageBusMapping<>(roles, dp, bikeDataPoint, readTransformer, null, null, subscribeIfPossible, 48, null)
      );
   }

   protected final <P1, P2> void registerBikeDataPoint(
      @NotNull Set<? extends MainUseCase> roles,
      boolean autoRead,
      boolean subscribeIfPossible,
      @NotNull DataPoint<P1> dp,
      @NotNull ReadableDataPoint<P2> bikeDataPoint,
      @NotNull Function1<? super P2, ? extends P1> readTransformer,
      @Nullable Function1<? super P1, ? extends P2> writeTransformer
   ) {
      Intrinsics.checkNotNullParameter(roles, "roles");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      this.registerBikeDataPoint(
         autoRead, new ProductParticipant.MessageBusMapping<>(roles, dp, bikeDataPoint, readTransformer, null, writeTransformer, subscribeIfPossible, 16, null)
      );
   }

   protected final <P1, P2> void registerBikeDataPoint(
      @NotNull Set<? extends MainUseCase> roles,
      @NotNull DataPoint<P1> dp,
      @NotNull ReadableDataPoint<P2> bikeDataPoint,
      @NotNull Function1<? super P2, ? extends P1> readTransformer,
      @Nullable Function1<? super P1, ? extends P2> writeTransformer
   ) {
      Intrinsics.checkNotNullParameter(roles, "roles");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
      Intrinsics.checkNotNullParameter(readTransformer, "readTransformer");
      this.registerBikeDataPoint(
         true, new ProductParticipant.MessageBusMapping<>(roles, dp, bikeDataPoint, readTransformer, null, writeTransformer, false, 80, null)
      );
   }

   protected final <P1, P2> void registerBikeDataPoint(boolean autoRead, @NotNull ProductParticipant.MessageBusMapping<P1, P2> mapping) {
      Intrinsics.checkNotNullParameter(mapping, "mapping");
      this.registerDataPoint(mapping.getBdpDataPoint());
      if (mapping.getBdpDataPoint() instanceof BikeDataPoint) {
         DataPoint bdpDataPoint = mapping.getBdpDataPoint();
         Intrinsics.checkNotNull(
            bdpDataPoint,
            "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint<P1 of com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ProductParticipant.registerBikeDataPoint>"
         );
         this.registerDataPoint(((BikeDataPoint)bdpDataPoint).getRawValue());
      }

      this.mappingToBikeDataPoints.put(mapping.getBdpDataPoint(), mapping);
      if (autoRead) {
         this.autoReadOrSubscribeViaMessageBus(mapping);
      }

      if (mapping.getBdpDataPoint() instanceof SettableBikeDataPoint
         && mapping.getMessageBusDataPoint() instanceof WritableDataPoint
         && mapping.getWriteFunction() != null) {
         ReadableDataPoint messageBusDataPointRaw = mapping.getMessageBusDataPoint();
         Intrinsics.checkNotNull(
            messageBusDataPointRaw,
            "null cannot be cast to non-null type com.bosch.ebike.messagebus.WritableDataPoint<P2 of com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ProductParticipant.registerBikeDataPoint>"
         );
         WritableDataPoint messageBusDataPoint = (WritableDataPoint)messageBusDataPointRaw;
         DataPoint settableBdpDataPoint = mapping.getBdpDataPoint();
         Intrinsics.checkNotNull(
            settableBdpDataPoint,
            "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.SettableBikeDataPoint<P1 of com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ProductParticipant.registerBikeDataPoint>"
         );
         this.registerWriteToMessageBus(mapping, (SettableBikeDataPoint<P1>)settableBdpDataPoint, messageBusDataPoint);
      }

      this.registerForceUpdate(mapping);
   }

   private final <P1, P2> void registerWriteToMessageBus(
      ProductParticipant.MessageBusMapping<P1, P2> mapping, SettableBikeDataPoint<P1> dataPoint, WritableDataPoint<P2> messageBusDataPoint
   ) {
      this.registerMethod(
         dataPoint.getSet(),
         (Function1<? super P1, ? extends Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>>>)(Object)(
            new ProductParticipant.registerWriteToMessageBus$1<>(this, mapping, messageBusDataPoint)
         )
      );
      this.registerMethod(
         dataPoint.getSetInBackground(),
         (Function1<? super P1, ? extends Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>>>)(Object)(
            new ProductParticipant.registerWriteToMessageBus$2<>(this, mapping, messageBusDataPoint)
         )
      );
   }

   private final <P1, P2> Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>> writeToMessageBus(
      ProductParticipant.MessageBusMapping<P1, P2> mapping, WritableDataPoint<P2> messageBusDataPoint, P1 value, boolean inBackground
   ) {
      EConnectedState connectedState = this.readOwn(this.baseAddressBook.getDataPoints().getConnectedState());
      if (connectedState != EConnectedState.APPLICATION) {
         Either disconnected = Either.left(new ComponentDisconnected(this.baseAddressBook));
         Intrinsics.checkNotNullExpressionValue(disconnected, "left(ComponentDisconnected(baseAddressBook))");
         return disconnected;
      } else {
         Constraint constraint = this.getBus().getConstraints(mapping.getBdpDataPoint());
         if (!constraint.validate(value)) {
            String msg = constraint.getMessage(value);
            Either forbidden = Either.left(new Forbidden(msg));
            Intrinsics.checkNotNullExpressionValue(forbidden, "left(Forbidden(msg))");
            return forbidden;
         } else {
            CompletableFuture result = new CompletableFuture();
            MessageBusSchedulerService schedulerService = this.getMessageBusSchedulerService();
            boolean inForeground = !inBackground;
            Function1 writeFunction = mapping.getWriteFunction();
            Intrinsics.checkNotNull(writeFunction);
            schedulerService.receiveRequest(
                  new WriteRequest(
                     inForeground,
                     messageBusDataPoint,
                     writeFunction.invoke(value),
                     (Function1)(new ProductParticipant.writeToMessageBus$1<>(this, result, mapping))
                  )
               )
               .handleLeft(x$0 -> ProductParticipant.writeToMessageBus$lambda$0(this, result, (ErrorResult)x$0));
            Either success = Either.right(result);
            Intrinsics.checkNotNullExpressionValue(success, "right(result)");
            return success;
         }
      }
   }

   private final <P1, P2> void autoReadOrSubscribeViaMessageBus(ProductParticipant.MessageBusMapping<P1, P2> mapping) {
      if (mapping.getMessageBusDataPoint() instanceof SubscribableDataPoint && mapping.getSubscribeIfPossible()) {
         String dpName = mapping.getBdpDataPoint().getBaseAddress().toString();
         Intrinsics.checkNotNullExpressionValue(dpName, "mapping.bdpDataPoint.baseAddress.toString()");
         ReadableDataPoint subscribableDataPoint = mapping.getMessageBusDataPoint();
         Intrinsics.checkNotNull(
            subscribableDataPoint,
            "null cannot be cast to non-null type com.bosch.ebike.messagebus.SubscribableDataPoint<P2 of com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ProductParticipant.autoReadOrSubscribeViaMessageBus>"
         );
         this.subscribeViaMessagebus(
            dpName,
            (SubscribableDataPoint<P2>)subscribableDataPoint,
            mapping.getReadFunction(),
            (Function1<? super P1, Unit>)(new ProductParticipant.autoReadOrSubscribeViaMessageBus$1<>(this, mapping))
         );
      }

      this.bikeDataPointsToRefreshOnConnection.add(mapping.getBdpDataPoint());
   }

   // $VF: Extended synchronized range to monitorexit
   protected final <P1, P2> void subscribeViaMessagebus(
      @NotNull String dpName,
      @NotNull SubscribableDataPoint<P2> dataPoint,
      @NotNull Function1<? super P2, ? extends P1> readFunction,
      @NotNull Function1<? super P1, Unit> callback
   ) {
      Intrinsics.checkNotNullParameter(dpName, "dpName");
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      Intrinsics.checkNotNullParameter(readFunction, "readFunction");
      Intrinsics.checkNotNullParameter(callback, "callback");
      SubscribeCallback subscriber = SuccessSubscriberKt.toSubscriber(
         (Function1<? super P2, Unit>)(new ProductParticipant.subscribeViaMessagebus$subscriber$1<>(this, readFunction, dpName, callback))
      );
      dataPoint.subscribeWithCallback(subscriber);
      synchronized (this.subscriptions) {
         boolean added = this.subscriptions.add(subscriber);
      }
   }

   private final <P1, P2> void registerForceUpdate(ProductParticipant.MessageBusMapping<P1, P2> mapping) {
      if (mapping.getBdpDataPoint() instanceof BikeDataPoint) {
         DataPoint bdpDataPoint = mapping.getBdpDataPoint();
         Intrinsics.checkNotNull(
            bdpDataPoint,
            "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint<P1 of com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ProductParticipant.registerForceUpdate>"
         );
         this.registerMethod(
            ((BikeDataPoint)bdpDataPoint).getForceUpdate(),
            (Function1<? super A, ? extends Either<ErrorResult, P1>>)(new ProductParticipant.registerForceUpdate$1<>(this, mapping))
         );
         this.registerMethodWrapped(
            ((BikeDataPoint)mapping.getBdpDataPoint()).getForceUpdate().getNativeAsync(),
            (Function1<? super Boolean, ? extends CompletableFuture<Either<ErrorResult, P1>>>)(Object)(new ProductParticipant.registerForceUpdate$2<>(this, mapping))
         );
      }
   }

   @Override
   protected void doInit() {
      this.registerMethodWrapped(this.baseAddressBook.getMethods().getMessagBusDataPointName(), new ProductParticipant.doInit$1(this));
      this.update(this.baseAddressBook.getDataPoints().getConnectedState(), EConnectedState.DISCONNECTED);
      MainUseCase[] mainUseCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.PRODUCTION, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      Set everywhereButStartCenter = SetsKt.setOf(mainUseCases);
      this.registerBikeDataPoint(
         this.baseAddressBook.getDataPoints().getProductCode(), this.getMessageBusWrapper().getProductCode(), ProductParticipant.doInit$2.INSTANCE
      );
      this.registerBikeDataPoint(
         true,
         true,
         this.baseAddressBook.getDataPoints().getSerialNumber(),
         this.getMessageBusWrapper().getSerialNumber(),
         ProductParticipant.doInit$3.INSTANCE
      );
      this.registerBikeDataPoint(
         everywhereButStartCenter,
         this.baseAddressBook.getDataPoints().getManufacturingDate(),
         this.getMessageBusWrapper().getManufacturingDate(),
         ProductParticipant.doInit$4.INSTANCE,
         ProductParticipant.doInit$5.INSTANCE
      );
      this.registerBikeDataPoint(
         everywhereButStartCenter,
         this.baseAddressBook.getDataPoints().getProductName(),
         this.getMessageBusWrapper().getProductName(),
         ProductParticipant.doInit$6.INSTANCE
      );
      this.registerBikeDataPoint(
         this.baseAddressBook.getDataPoints().getPartNumber(), this.getMessageBusWrapper().getPartNumber(), ProductParticipant.doInit$7.INSTANCE
      );
      this.subscribeConnectedState();
      this.subscribeToDataPoint(Bike.INSTANCE.getDataPoints().getCurrentUseCases(), (java.util.function.Consumer)x$0 -> ProductParticipant.doInit$lambda$2(this, (Set)x$0));
   }

   @Override
   public void shutdown() {
      super.shutdown();
      Iterable $this$forEach$iv = this.subscriptions;

      for (Object element$iv : $this$forEach$iv) {
         SubscribeCallback it = (SubscribeCallback)element$iv;
         it.cancelSubscription();
      }

      this.getExecutorService().shutdownNow();

      try {
         this.getExecutorService().awaitTermination(10L, TimeUnit.SECONDS);
      } catch (InterruptedException e) {
         LOGGER.error("Couldn't shutdown all tasks!", e);
         Thread.currentThread().interrupt();
      }
   }

   public final void setConnectedState(@Nullable EConnectedState newValue) {
      EConnectedState oldValue = this.readOwn(this.baseAddressBook.getDataPoints().getConnectedState());
      if (oldValue != newValue) {
         this.update(this.baseAddressBook.getDataPoints().getConnectedState(), newValue);
      }

      this.handleConnectionChange(newValue);
   }

   private final void handleMainUseCaseChange(Set<? extends MainUseCase> useCases) {
      LOGGER.trace("handleMainUseCaseChange {} in {}", useCases, this.getClass().getSimpleName());
      this.doBulkReadOrClear(useCases, this.readOwn(this.baseAddressBook.getDataPoints().getConnectedState()));
      this.onMainUseCasesChanged(useCases);
   }

   protected void onMainUseCasesChanged(@Nullable Set<? extends MainUseCase> useCases) {
   }

   private final void handleConnectionChange(EConnectedState connected) {
      LOGGER.trace("handleConnectionChange {} in {}", connected, this.getClass().getSimpleName());
      this.doBulkReadOrClear(this.getBus().read(Bike.INSTANCE.getDataPoints().getCurrentUseCases()), connected);
   }

   protected final void doBulkReadOrClear(@Nullable Set<? extends MainUseCase> useCases, @Nullable EConnectedState connected) {
      Set effectiveUseCases = useCases;
      if (useCases == null) {
         effectiveUseCases = SetsKt.emptySet();
      }

      Set finalUseCases = effectiveUseCases;
      Logger logger = LOGGER;
      Object[] logValues = new Object[]{useCases, connected, this.getClass().getSimpleName()};
      logger.trace("doBulkReadOrClear with useCases {} connectedState {} in {}", logValues);
      if (connected == EConnectedState.APPLICATION) {
         this.onProductConnection(finalUseCases);
      } else if (connected != EConnectedState.BOOTLOADER) {
         this.getExecutorService().submit(() -> ProductParticipant.doBulkReadOrClear$lambda$4(this));
      }
   }

   protected abstract void subscribeConnectedState();

   @NotNull
   protected List<DataPoint<?>> getDataPointsForClearOnConnectionLoss() {
      DataPoint[] additionalDataPoints = new DataPoint[]{
         this.baseAddressBook.getDataPoints().getManufacturingDate(),
         this.retryCount,
         this.baseAddressBook.getDataPoints().getComponentConnectedAndFullyReadOut()
      };
      ArrayList result = new ArrayList<>(CollectionsKt.listOf(additionalDataPoints));
      result.addAll(this.mappingToBikeDataPoints.keySet());
      return result;
   }

   // $VF: Extended synchronized range to monitorexit
   protected void onProductConnection(@NotNull Set<? extends MainUseCase> useCases) {
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      LOGGER.debug("onProductConnection with useCases {} in {}", useCases, this.getClass().getSimpleName());
      List dpsToRead = this.bikeDataPointsToRefreshOnConnection
         .stream()
         .map(x$0 -> ProductParticipant.onProductConnection$lambda$5(this, (DataPoint)x$0))
         .filter(x$0 -> ProductParticipant.onProductConnection$lambda$7(useCases, this, (ProductParticipant.MessageBusMapping)x$0))
         .collect(Collectors.toList());
      synchronized (this.getDataPointsInBulkReadQueueMutex()) {
         Set readSinceLastConnect = this.bulkReadSinceLastConnect;
         Intrinsics.checkNotNullExpressionValue(this.bulkReadSinceLastConnect, "bulkReadSinceLastConnect");
         dpsToRead.removeAll(readSinceLastConnect);
         Set bulkReadQueue = this.bulkReadSinceLastConnect;
         Intrinsics.checkNotNullExpressionValue(dpsToRead, "dpsToRead");
         bulkReadQueue.addAll(dpsToRead);
         Iterable element$iv = dpsToRead;
         Set mapping = this.dataPointsInBulkReadQueue;
         Iterable $this$mapTo$iv$iv = element$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(element$iv, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            ProductParticipant.MessageBusMapping p0 = (ProductParticipant.MessageBusMapping)item$iv$iv;
            Collection destination = destination$iv$iv;
            destination.add(p0.getBdpDataPoint());
         }

         mapping.addAll((Collection & List)destination$iv$iv);
         if (!this.dataPointsInBulkReadQueue.isEmpty()) {
            this.update(this.baseAddressBook.getDataPoints().getComponentConnectedAndFullyReadOut(), false);
         }

         Unit unit = Unit.INSTANCE;
      }

      Iterable $this$forEach$iv = dpsToRead;

      for (Object element$iv : $this$forEach$iv) {
         ProductParticipant.MessageBusMapping mapping = (ProductParticipant.MessageBusMapping)element$iv;
         Intrinsics.checkNotNullExpressionValue(mapping, "mapping");
         this.readOwnBikeDataPoint(false, mapping);
      }
   }

   protected abstract void logMainIdentificationData();

   private final boolean shouldBulkReadDataPoint(MainUseCase role, ProductParticipant.MessageBusMapping<?, ?> dp) {
      return dp.shouldReadInBulkRead(role);
   }

   private final <T> ProductParticipant.MessageBusMapping<T, ?> getMapping(DataPoint<T> dp) {
      return (ProductParticipant.MessageBusMapping<T, ?>)this.mappingToBikeDataPoints.get(dp);
   }

   @NotNull
   protected final <P> CompletableFuture<Either<ErrorResult, P>> readOwnBikeDataPoint(boolean inBackground, @NotNull DataPoint<P> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      ProductParticipant.MessageBusMapping mapping = this.getMapping(dp);
      if (mapping == null) {
         LOGGER.error("Unknown data point: {}", dp);
         CompletableFuture invalidArgumentFuture = CompletableFuture.completedFuture(Either.left(InvalidArgument.INSTANCE));
         Intrinsics.checkNotNullExpressionValue(invalidArgumentFuture, "completedFuture(Either.l\u2026rResult.InvalidArgument))");
         return invalidArgumentFuture;
      } else {
         return this.readOwnBikeDataPoint(inBackground, mapping);
      }
   }

   private final <P1, P2> CompletableFuture<Either<ErrorResult, P1>> readOwnBikeDataPoint(
      boolean inBackground, ProductParticipant.MessageBusMapping<P1, P2> mapping
   ) {
      CompletableFuture result = new CompletableFuture();
      if (!inBackground) {
         this.addDataPointToBulkReadQueue(mapping.getBdpDataPoint());
      }

      this.getMessageBusSchedulerService()
         .receiveRequest(
            new ReadRequest<>(
               !inBackground,
               mapping.getMessageBusDataPoint(),
               (Function1<? super Either<ErrorResult, P2>, Unit>)(new ProductParticipant.readOwnBikeDataPoint$1<>(this, result, mapping))
            )
         )
         .handleLeft(x$0 -> ProductParticipant.readOwnBikeDataPoint$lambda$10(this, result, (ErrorResult)x$0));
      return result;
   }

   private final <P1, P2> void updateCache(
      String actionName,
      CompletableFuture<Either<ErrorResult, P1>> future,
      Either<ErrorResult, P2> dataFromBike,
      ProductParticipant.MessageBusMapping<P1, P2> mapping
   ) {
      future.completeAsync(() -> ProductParticipant.updateCache$lambda$15(this, dataFromBike, mapping, actionName), this.getExecutorService());
   }

   // $VF: Extended synchronized range to monitorexit
   protected final void addDataPointToBulkReadQueue(@NotNull DataPoint<?> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      synchronized (this.getDataPointsInBulkReadQueueMutex()) {
         this.dataPointsInBulkReadQueue.add(dp);
         if (Intrinsics.areEqual(this.readOwn(this.baseAddressBook.getDataPoints().getComponentConnectedAndFullyReadOut()), true)) {
            this.update(this.baseAddressBook.getDataPoints().getComponentConnectedAndFullyReadOut(), false);
         }

         Unit unit = Unit.INSTANCE;
      }
   }

   // $VF: Extended synchronized range to monitorexit
   protected final void removeDataPointFromBulkReadQueue(@NotNull DataPoint<?> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      synchronized (this.getDataPointsInBulkReadQueueMutex()) {
         boolean removed = this.dataPointsInBulkReadQueue.remove(dp);
         if (removed && this.dataPointsInBulkReadQueue.isEmpty()) {
            this.update(this.baseAddressBook.getDataPoints().getComponentConnectedAndFullyReadOut(), this.calculateComponentConnectedAndReadOut());
            this.logMainIdentificationData();
         }

         Unit unit = Unit.INSTANCE;
      }
   }

   @NotNull
   protected final Object getDataPointsInBulkReadQueueMutex() {
      Set bulkReadQueue = this.dataPointsInBulkReadQueue;
      Intrinsics.checkNotNullExpressionValue(this.dataPointsInBulkReadQueue, "dataPointsInBulkReadQueue");
      return bulkReadQueue;
   }

   protected boolean calculateComponentConnectedAndReadOut() {
      return this.dataPointsInBulkReadQueue.isEmpty()
         && EConnectedState.Companion.isConnected(this.readOwn(this.baseAddressBook.getDataPoints().getConnectedState()));
   }

   protected final boolean bulkReadQueueContains(@NotNull DataPoint<?> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      return this.dataPointsInBulkReadQueue.contains(dp);
   }

   private final <P1> void handleError(CompletableFuture<Either<ErrorResult, P1>> result, ErrorResult e) {
      EitherUtils.log(LOGGER, e);
      if (e instanceof ExceptionThrown) {
         result.completeExceptionally(new Exception(((ExceptionThrown)e).getE()));
      } else {
         result.completeExceptionally(new Exception(e.toString()));
      }
   }

   // $VF: Extended synchronized range to monitorexit
   protected void onConnectionLoss() {
      synchronized (this.getDataPointsInBulkReadQueueMutex()) {
         this.bulkReadSinceLastConnect.clear();
         Unit unit = Unit.INSTANCE;
      }

      Object clearOnConnectionLossMessages = this.getDataPointsForClearOnConnectionLoss()
         .stream()
         .flatMap(x$0 -> ProductParticipant.onConnectionLoss$lambda$19(this, (DataPoint)x$0))
         .collect(Collectors.toList());
      Intrinsics.checkNotNullExpressionValue(clearOnConnectionLossMessages, "dataPointsForClearOnConn\u2026lect(Collectors.toList())");
      Iterable $this$forEach$iv = (Iterable)clearOnConnectionLossMessages;

      for (Object element$iv : $this$forEach$iv) {
         SilentUpdateMessage it = (SilentUpdateMessage)element$iv;
         Intrinsics.checkNotNullExpressionValue(it, "it");
         this.publishSilencedUpdate(it);
      }
   }

   @NotNull
   protected final <T1> SilentUpdateMessage<T1> resetDataPoint(@NotNull DataPoint<T1> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      SilentUpdateMessage resetMessage = this.silentUpdate(dp, this.getDataPointDefaultValue(dp));
      Intrinsics.checkNotNull(resetMessage);
      return resetMessage;
   }

   @Nullable
   protected <T1> T1 getDataPointDefaultValue(@NotNull DataPoint<T1> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      if (dp == this.retryCount) {
         return (T1)(Object)0;
      }

      if (dp == this.baseAddressBook.getDataPoints().getComponentConnectedAndFullyReadOut()) {
         return (T1)Boolean.FALSE;
      }

      ProductParticipant.MessageBusMapping mapping = this.getMapping(dp);
      return (T1)(mapping != null ? mapping.getDisconnectedValue() : null);
   }

   protected final <A> void registerBikeEvent(@NotNull Event<A> event, @NotNull SubscribableDataPoint<A> dataPoint) {
      Intrinsics.checkNotNullParameter(event, "event");
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      this.registerBikeEvent(event, dataPoint, ProductParticipant.registerBikeEvent$1.INSTANCE);
   }

   protected final <A, R> void registerBikeEvent(
      @NotNull Event<R> event, @NotNull SubscribableDataPoint<A> dataPoint, @NotNull Function1<? super A, ? extends R> transformer
   ) {
      Intrinsics.checkNotNullParameter(event, "event");
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      Intrinsics.checkNotNullParameter(transformer, "transformer");
      this.subscribeViaMessagebus(event.toString(), dataPoint, transformer, new ProductParticipant.registerBikeEvent$2<>(this, event));
   }

   protected final <A, R> void registerBikeRpc(@NotNull Method<A, R> method, @NotNull CallableDataPoint<A, R> dataPoint) {
      Intrinsics.checkNotNullParameter(method, "method");
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      this.registerBikeRpc(method, dataPoint, identity(), identity());
   }

   protected final <A1, A2, R1, R2> void registerBikeRpc(
      @NotNull Method<A1, R2> method,
      @NotNull CallableDataPoint<A2, R1> dataPoint,
      @NotNull Function1<? super A1, ? extends A2> toBike,
      @Nullable Function1<? super R1, ? extends R2> fromBike
   ) {
      Intrinsics.checkNotNullParameter(method, "method");
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      Intrinsics.checkNotNullParameter(toBike, "toBike");
      this.registerMethod(
         method,
         (Function1<? super A1, ? extends Either<ErrorResult, R2>>)(new ProductParticipant.registerBikeRpc$1<>(this, dataPoint, toBike, fromBike, method))
      );
      if (method instanceof BikeMethod) {
         this.registerMethod(
            ((BikeMethod)method).getNativeAsync(),
            (Function1<? super A1, ? extends Either<ErrorResult, CompletableFuture<Either<ErrorResult, R2>>>>)(Object)(
               new ProductParticipant.registerBikeRpc$2<>(this, dataPoint, toBike, fromBike)
            )
         );
         this.registerMethod(
            ((BikeMethod)method).getInBackgroundNativeAsync(),
            (Function1<? super A1, ? extends Either<ErrorResult, CompletableFuture<Either<ErrorResult, R2>>>>)(Object)(
               new ProductParticipant.registerBikeRpc$3<>(this, dataPoint, toBike, fromBike)
            )
         );
      }
   }

   @NotNull
   protected final <A1, A2, R1, R2> CompletableFuture<Either<ErrorResult, R2>> callBikeRpcFuture(
      boolean inBackground, @NotNull CallableDataPoint<A2, R1> dataPoint, @NotNull Function<A1, A2> toBike, @Nullable Function<R1, R2> fromBike, A1 arg
   ) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      Intrinsics.checkNotNullParameter(toBike, "toBike");
      CompletableFuture result = new CompletableFuture();
      this.getMessageBusSchedulerService()
         .receiveRequest(
            (Request<?>)(
               new RpcRequest<>(
                  !inBackground,
                  dataPoint,
                  toBike.apply(arg),
                  (Function1<? super Either<ErrorResult, R1>, Unit>)(new ProductParticipant.callBikeRpcFuture$1<>(result, this, fromBike))
               )
            )
         )
         .handleLeft(x$0 -> ProductParticipant.callBikeRpcFuture$lambda$21(result, (ErrorResult)x$0));
      return result;
   }

   @NotNull
   public final String getMessageBusDataPointName(@NotNull BikeDataPoint<?> dataPoint) {
      Intrinsics.checkNotNullParameter(dataPoint, "dataPoint");
      ProductParticipant.MessageBusMapping mapping = this.mappingToBikeDataPoints.get(dataPoint);
      if (mapping == null) {
         Object fallbackName = this.fallbackDataPointName.invoke(dataPoint);
         Intrinsics.checkNotNullExpressionValue(fallbackName, "fallbackDataPointName(dataPoint)");
         return (String)fallbackName;
      }

      ProductParticipant.MessageBusMapping busMapping = mapping;
      String camelCaseName = this.componentAddresses.getCamelCaseName(this.baseAddressBook, busMapping.getMessageBusDataPoint().getAddress());
      String result;
      if (camelCaseName == null) {
         Object fallbackName = this.fallbackDataPointName.invoke(dataPoint);
         Intrinsics.checkNotNullExpressionValue(fallbackName, "fallbackDataPointName(dataPoint)");
         result = (String)fallbackName;
      } else {
         result = camelCaseName;
      }

      return result;
   }

   @NotNull
   public final Function1<BikeDataPoint<?>, String> getFallbackDataPointName() {
      return this.fallbackDataPointName;
   }

   private static final void writeToMessageBus$lambda$0(ProductParticipant this$0, CompletableFuture $result, ErrorResult e) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($result, "$result");
      Intrinsics.checkNotNullParameter(e, "e");
      this$0.handleError($result, e);
   }

   private static final void doInit$lambda$2(ProductParticipant this$0, Set useCases) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.handleMainUseCaseChange(useCases);
   }

   private static final void doBulkReadOrClear$lambda$4(ProductParticipant this$0) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.onConnectionLoss();
   }

   private static final ProductParticipant.MessageBusMapping onProductConnection$lambda$5(ProductParticipant this$0, DataPoint key) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Object mapping = this$0.mappingToBikeDataPoints.get(key);
      Intrinsics.checkNotNull(mapping);
      return (ProductParticipant.MessageBusMapping)mapping;
   }

   private static final boolean onProductConnection$lambda$7$lambda$6(ProductParticipant this$0, ProductParticipant.MessageBusMapping $it, MainUseCase c) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue($it, "it");
      return this$0.shouldBulkReadDataPoint(c, $it);
   }

   private static final boolean onProductConnection$lambda$7(Set $useCases, ProductParticipant this$0, ProductParticipant.MessageBusMapping it) {
      Intrinsics.checkNotNullParameter($useCases, "$useCases");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return $useCases.isEmpty() || $useCases.stream().anyMatch(x$0 -> ProductParticipant.onProductConnection$lambda$7$lambda$6(this$0, it, (MainUseCase)x$0));
   }

   private static final void readOwnBikeDataPoint$lambda$10(ProductParticipant this$0, CompletableFuture $result, ErrorResult e) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($result, "$result");
      Intrinsics.checkNotNullParameter(e, "e");
      this$0.handleError($result, e);
   }

   private static final Pair updateCache$lambda$15$lambda$11(ProductParticipant.MessageBusMapping $mapping, Object it) {
      Intrinsics.checkNotNullParameter($mapping, "$mapping");
      return TuplesKt.to(it, $mapping.getReadFunction().invoke(it));
   }

   private static final Either updateCache$lambda$15$lambda$12(ProductParticipant.MessageBusMapping $mapping, Pair pair) {
      Intrinsics.checkNotNullParameter($mapping, "$mapping");
      Object originalValue = pair.component1();
      Object it = pair.component2();
      return it == null ? Either.left(new TransformerReturnedNull($mapping.getMessageBusDataPoint(), originalValue)) : Either.right(it);
   }

   private static final void updateCache$lambda$15$lambda$13(
      ProductParticipant.MessageBusMapping $mapping, ProductParticipant this$0, String $actionName, ErrorResult error
   ) {
      Intrinsics.checkNotNullParameter($mapping, "$mapping");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($actionName, "$actionName");
      Intrinsics.checkNotNullParameter(error, "error");
      if (error instanceof MessageBusError) {
         LOGGER.warn("Issue when reading datapoint '{}' -> '{}'", $mapping.getBdpDataPoint().getBaseAddress(), ((MessageBusError)error).getStatusCode());
         this$0.publishSilencedUpdate(this$0.resetDataPoint($mapping.getBdpDataPoint()));
         if ($mapping.getBdpDataPoint() instanceof BikeDataPoint) {
            DataPoint bdpDataPoint = $mapping.getBdpDataPoint();
            Intrinsics.checkNotNull(
               bdpDataPoint,
               "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint<P1 of com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ProductParticipant.updateCache$lambda-15$lambda-13>"
            );
            this$0.update(((BikeDataPoint)bdpDataPoint).getRawValue(), null);
         }
      } else if (error == RetiredRequest.INSTANCE) {
         LOGGER.trace("Component was disconnected, so our request was retired. We ignore this, since later request might already have re-set the data point");
      } else {
         LOGGER.warn("Issue when " + $actionName + " datapoint '{}' -> '{}'", $mapping.getBdpDataPoint().getBaseAddress(), error);
      }
   }

   private static final void updateCache$lambda$15$lambda$14(
      String $actionName, ProductParticipant.MessageBusMapping $mapping, ProductParticipant this$0, Either $dataFromBike, Object convertedData
   ) {
      Intrinsics.checkNotNullParameter($actionName, "$actionName");
      Intrinsics.checkNotNullParameter($mapping, "$mapping");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dataFromBike, "$dataFromBike");
      LOGGER.trace($actionName + " datapoint '{}' -> '{}'", $mapping.getBdpDataPoint().getBaseAddress(), convertedData);
      this$0.update($mapping.getBdpDataPoint(), convertedData);
      if ($mapping.getBdpDataPoint() instanceof BikeDataPoint) {
         DataPoint bdpDataPoint = $mapping.getBdpDataPoint();
         Intrinsics.checkNotNull(
            bdpDataPoint,
            "null cannot be cast to non-null type com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint<P1 of com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ProductParticipant.updateCache$lambda-15$lambda-14>"
         );
         this$0.update(((BikeDataPoint)bdpDataPoint).getRawValue(), $dataFromBike.getRight());
      }
   }

   private static final Either updateCache$lambda$15(
      ProductParticipant this$0, Either $dataFromBike, ProductParticipant.MessageBusMapping $mapping, String $actionName
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($dataFromBike, "$dataFromBike");
      Intrinsics.checkNotNullParameter($mapping, "$mapping");
      Intrinsics.checkNotNullParameter($actionName, "$actionName");
      Either result;
      if (this$0.readOwn(this$0.baseAddressBook.getDataPoints().getConnectedState()) != EConnectedState.APPLICATION) {
         result = Either.left(RetiredRequest.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(result, "{\n        Either.left(Me\u2026e.RetiredRequest)\n      }");
      } else {
         result = $dataFromBike.mapRight(x$0 -> ProductParticipant.updateCache$lambda$15$lambda$11($mapping, x$0))
            .andThen(x$0 -> ProductParticipant.updateCache$lambda$15$lambda$12($mapping, (Pair)x$0))
            .observeLeft(x$0 -> ProductParticipant.updateCache$lambda$15$lambda$13($mapping, this$0, $actionName, (ErrorResult)x$0))
            .observeRight(x$0 -> ProductParticipant.updateCache$lambda$15$lambda$14($actionName, $mapping, this$0, $dataFromBike, x$0));
         Intrinsics.checkNotNullExpressionValue(result, "{\n        dataFromBike.m\u2026      }\n        }\n      }");
      }

      Either futureResult = result;
      this$0.removeDataPointFromBulkReadQueue($mapping.getBdpDataPoint());
      return futureResult;
   }

   private static final Stream onConnectionLoss$lambda$19(ProductParticipant this$0, DataPoint dp) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(dp, "dp");
      Stream messageStream;
      if (dp instanceof BikeDataPoint) {
         SilentUpdateMessage[] messages = new SilentUpdateMessage[]{this$0.resetDataPoint(dp), null};
         SilentUpdateMessage clearMessage = this$0.silentUpdate(((BikeDataPoint)dp).getRawValue(), null);
         Intrinsics.checkNotNull(clearMessage);
         messages[1] = clearMessage;
         messageStream = Stream.of(messages);
      } else {
         messageStream = Stream.of(this$0.resetDataPoint(dp));
      }

      return messageStream;
   }

   private static final void callBikeRpcFuture$lambda$21(CompletableFuture $result, ErrorResult e) {
      Intrinsics.checkNotNullParameter($result, "$result");
      Intrinsics.checkNotNullParameter(e, "e");
      EitherUtils.log(LOGGER, e);
      $result.complete(Either.left(e));
   }

   @JvmStatic
   @NotNull
   protected static final <P> Function1<P, P> identity() {
      return Companion.identity();
   }

   public static final Either access$writeToMessageBus(
      ProductParticipant $this, ProductParticipant.MessageBusMapping mapping, WritableDataPoint messageBusDataPoint, Object value, boolean inBackground
   ) {
      return $this.writeToMessageBus(mapping, messageBusDataPoint, value, inBackground);
   }

   public static final void access$updateCache(
      ProductParticipant $this, String actionName, CompletableFuture future, Either dataFromBike, ProductParticipant.MessageBusMapping mapping
   ) {
      $this.updateCache(actionName, future, dataFromBike, mapping);
   }

   public static final void access$update(ProductParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   // "final" entfernt: Java verbietet das Verdecken statischer final-Methoden (ComponentParticipant hat dieselbe Hilfsmethode)
   public static Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   public static final CompletableFuture access$readOwnBikeDataPoint(
      ProductParticipant $this, boolean inBackground, ProductParticipant.MessageBusMapping mapping
   ) {
      return $this.readOwnBikeDataPoint(inBackground, mapping);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\b\u0012\u0004\u0012\u0002H\b0\u0007\"\u0004\b\u0001\u0010\bH\u0005R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "identity",
            "Lkotlin/Function1;",
            "P",
            "domain-bike"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      protected final <P> Function1<P, P> identity() {
         return identity$1.INSTANCE;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0001H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
         d2 = {
               "<anonymous>",
               "P",
               "A",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
               "it",
               "invoke",
               "(Ljava/lang/Object;)Ljava/lang/Object;"
         }
      )
      static final class identity$1<P> extends Lambda<P> implements Function1<P, P> {
         public static final ProductParticipant.Companion.identity$1 INSTANCE = new ProductParticipant.Companion.identity$1();

         identity$1() {
            super(1);
         }

         @Override
         public final P invoke(P it) {
            return (P)it;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u0001*\u0004\b\u0002\u0010\u00022\u00020\u0003Bu\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00018\u0001\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00020\nH\u00c6\u0003J\u0017\u0010#\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00010\fH\u00c6\u0003J\u0010\u0010$\u001a\u0004\u0018\u00018\u0001H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u0017\u0010%\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\fH\u00c6\u0003J\t\u0010&\u001a\u00020\u0010H\u00c6\u0003J\u0090\u0001\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n2\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00018\u00012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001\u00a2\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\u0010\u0010-\u001a\u00020\u00102\b\u0010.\u001a\u0004\u0018\u00010\u0006J\t\u0010/\u001a\u000200H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\r\u001a\u0004\u0018\u00018\u0001\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0006\u0012\u0004\u0018\u00018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001a\u00a8\u00061",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant$MessageBusMapping;",
            "P1",
            "P2",
            "",
            "roleFilterForBulkRead",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
            "bdpDataPoint",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "messageBusDataPoint",
            "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
            "readFunction",
            "Lkotlin/Function1;",
            "disconnectedValue",
            "writeFunction",
            "subscribeIfPossible",
            "",
            "(Ljava/util/Set;Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;Lcom/bosch/ebike/messagebus/ReadableDataPoint;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)V",
            "getBdpDataPoint",
            "()Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "getDisconnectedValue",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "getMessageBusDataPoint",
            "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
            "getReadFunction",
            "()Lkotlin/jvm/functions/Function1;",
            "getRoleFilterForBulkRead",
            "()Ljava/util/Set;",
            "getSubscribeIfPossible",
            "()Z",
            "getWriteFunction",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "component6",
            "component7",
            "copy",
            "(Ljava/util/Set;Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;Lcom/bosch/ebike/messagebus/ReadableDataPoint;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Z)Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant$MessageBusMapping;",
            "equals",
            "other",
            "hashCode",
            "",
            "shouldReadInBulkRead",
            "role",
            "toString",
            "",
            "domain-bike"
      }
   )
   public static final class MessageBusMapping<P1, P2> {
      @NotNull
      private final Set<MainUseCase> roleFilterForBulkRead;
      @NotNull
      private final DataPoint<P1> bdpDataPoint;
      @NotNull
      private final ReadableDataPoint<P2> messageBusDataPoint;
      @NotNull
      private final Function1<P2, P1> readFunction;
      @Nullable
      private final P1 disconnectedValue;
      @Nullable
      private final Function1<P1, P2> writeFunction;
      private final boolean subscribeIfPossible;

      public MessageBusMapping(
         @NotNull Set<? extends MainUseCase> roleFilterForBulkRead,
         @NotNull DataPoint<P1> bdpDataPoint,
         @NotNull ReadableDataPoint<P2> messageBusDataPoint,
         @NotNull Function1<? super P2, ? extends P1> readFunction,
         @Nullable P1 disconnectedValue,
         @Nullable Function1<? super P1, ? extends P2> writeFunction,
         boolean subscribeIfPossible
      ) {
         super();
         Intrinsics.checkNotNullParameter(roleFilterForBulkRead, "roleFilterForBulkRead");
         Intrinsics.checkNotNullParameter(bdpDataPoint, "bdpDataPoint");
         Intrinsics.checkNotNullParameter(messageBusDataPoint, "messageBusDataPoint");
         Intrinsics.checkNotNullParameter(readFunction, "readFunction");
         this.roleFilterForBulkRead = (Set)roleFilterForBulkRead;
         this.bdpDataPoint = bdpDataPoint;
         this.messageBusDataPoint = messageBusDataPoint;
         this.readFunction = (Function1)readFunction;
         this.disconnectedValue = (P1)disconnectedValue;
         this.writeFunction = (Function1)writeFunction;
         this.subscribeIfPossible = subscribeIfPossible;
      }

      public MessageBusMapping(
         Set roleFilterForBulkRead, DataPoint bdpDataPoint, ReadableDataPoint messageBusDataPoint, Function1 readFunction, Object disconnectedValue, Function1 writeFunction, boolean subscribeIfPossible, int mask, DefaultConstructorMarker marker
      ) {
         this(((mask & 1) != 0 ? SetsKt.emptySet() : roleFilterForBulkRead), bdpDataPoint, messageBusDataPoint, readFunction, (P1)((mask & 16) != 0 ? null : disconnectedValue), ((mask & 32) != 0 ? null : writeFunction), ((mask & 64) != 0 ? false : subscribeIfPossible));
      }

      @NotNull
      public final Set<MainUseCase> getRoleFilterForBulkRead() {
         return this.roleFilterForBulkRead;
      }

      @NotNull
      public final DataPoint<P1> getBdpDataPoint() {
         return this.bdpDataPoint;
      }

      @NotNull
      public final ReadableDataPoint<P2> getMessageBusDataPoint() {
         return this.messageBusDataPoint;
      }

      @NotNull
      public final Function1<P2, P1> getReadFunction() {
         return this.readFunction;
      }

      @Nullable
      public final P1 getDisconnectedValue() {
         return this.disconnectedValue;
      }

      @Nullable
      public final Function1<P1, P2> getWriteFunction() {
         return this.writeFunction;
      }

      public final boolean getSubscribeIfPossible() {
         return this.subscribeIfPossible;
      }

      public final boolean shouldReadInBulkRead(@Nullable MainUseCase role) {
         return role == null || this.roleFilterForBulkRead.isEmpty() || this.roleFilterForBulkRead.contains(role);
      }

      @NotNull
      public final Set<MainUseCase> component1() {
         return this.roleFilterForBulkRead;
      }

      @NotNull
      public final DataPoint<P1> component2() {
         return this.bdpDataPoint;
      }

      @NotNull
      public final ReadableDataPoint<P2> component3() {
         return this.messageBusDataPoint;
      }

      @NotNull
      public final Function1<P2, P1> component4() {
         return this.readFunction;
      }

      @Nullable
      public final P1 component5() {
         return this.disconnectedValue;
      }

      @Nullable
      public final Function1<P1, P2> component6() {
         return this.writeFunction;
      }

      public final boolean component7() {
         return this.subscribeIfPossible;
      }

      @NotNull
      public final ProductParticipant.MessageBusMapping<P1, P2> copy(
         @NotNull Set<? extends MainUseCase> roleFilterForBulkRead,
         @NotNull DataPoint<P1> bdpDataPoint,
         @NotNull ReadableDataPoint<P2> messageBusDataPoint,
         @NotNull Function1<? super P2, ? extends P1> readFunction,
         @Nullable P1 disconnectedValue,
         @Nullable Function1<? super P1, ? extends P2> writeFunction,
         boolean subscribeIfPossible
      ) {
         Intrinsics.checkNotNullParameter(roleFilterForBulkRead, "roleFilterForBulkRead");
         Intrinsics.checkNotNullParameter(bdpDataPoint, "bdpDataPoint");
         Intrinsics.checkNotNullParameter(messageBusDataPoint, "messageBusDataPoint");
         Intrinsics.checkNotNullParameter(readFunction, "readFunction");
         return new ProductParticipant.MessageBusMapping<>(
            roleFilterForBulkRead, bdpDataPoint, messageBusDataPoint, readFunction, (P1)disconnectedValue, writeFunction, subscribeIfPossible
         );
      }

      public static ProductParticipant.MessageBusMapping copy$default(
         ProductParticipant.MessageBusMapping mapping,
         Set roleFilterForBulkRead,
         DataPoint bdpDataPoint,
         ReadableDataPoint messageBusDataPoint,
         Function1 readFunction,
         Object disconnectedValue,
         Function1 writeFunction,
         boolean subscribeIfPossible,
         int mask,
         Object marker
      ) {
         if ((mask & 1) != 0) {
            roleFilterForBulkRead = mapping.roleFilterForBulkRead;
         }

         if ((mask & 2) != 0) {
            bdpDataPoint = mapping.bdpDataPoint;
         }

         if ((mask & 4) != 0) {
            messageBusDataPoint = mapping.messageBusDataPoint;
         }

         if ((mask & 8) != 0) {
            readFunction = mapping.readFunction;
         }

         if ((mask & 16) != 0) {
            disconnectedValue = mapping.disconnectedValue;
         }

         if ((mask & 32) != 0) {
            writeFunction = mapping.writeFunction;
         }

         if ((mask & 64) != 0) {
            subscribeIfPossible = mapping.subscribeIfPossible;
         }

         return mapping.copy(roleFilterForBulkRead, bdpDataPoint, messageBusDataPoint, readFunction, disconnectedValue, writeFunction, subscribeIfPossible);
      }

      @NotNull
      @Override
      public String toString() {
         return "MessageBusMapping(roleFilterForBulkRead="
            + this.roleFilterForBulkRead
            + ", bdpDataPoint="
            + this.bdpDataPoint
            + ", messageBusDataPoint="
            + this.messageBusDataPoint
            + ", readFunction="
            + this.readFunction
            + ", disconnectedValue="
            + this.disconnectedValue
            + ", writeFunction="
            + this.writeFunction
            + ", subscribeIfPossible="
            + this.subscribeIfPossible
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.roleFilterForBulkRead.hashCode();
         result = result * 31 + this.bdpDataPoint.hashCode();
         result = result * 31 + this.messageBusDataPoint.hashCode();
         result = result * 31 + this.readFunction.hashCode();
         result = result * 31 + (this.disconnectedValue == null ? 0 : this.disconnectedValue.hashCode());
         result = result * 31 + (this.writeFunction == null ? 0 : this.writeFunction.hashCode());
         int hash = result * 31;
         byte subscribeIfPossibleByte = (byte)(this.subscribeIfPossible ? 1 : 0);
         if (this.subscribeIfPossible) {
            subscribeIfPossibleByte = 1;
         }

         return hash + subscribeIfPossibleByte;
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof ProductParticipant.MessageBusMapping otherMapping)) {
            return false;
         } else if (!Intrinsics.areEqual(this.roleFilterForBulkRead, otherMapping.roleFilterForBulkRead)) {
            return false;
         } else if (!Intrinsics.areEqual(this.bdpDataPoint, otherMapping.bdpDataPoint)) {
            return false;
         } else if (!Intrinsics.areEqual(this.messageBusDataPoint, otherMapping.messageBusDataPoint)) {
            return false;
         } else if (!Intrinsics.areEqual(this.readFunction, otherMapping.readFunction)) {
            return false;
         } else if (!Intrinsics.areEqual(this.disconnectedValue, otherMapping.disconnectedValue)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.writeFunction, otherMapping.writeFunction) ? false : this.subscribeIfPossible == otherMapping.subscribeIfPossible;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\b\b\u0002\u0010\u0004*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u0001H\u0002H\n\u00a2\u0006\u0004\b\u0007\u0010\b",
      d2 = {
            "<anonymous>",
            "",
            "P1",
            "P2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "it",
            "invoke",
            "(Ljava/lang/Object;)V"
      }
   )
   static final class autoReadOrSubscribeViaMessageBus$1<P1, A extends Product, P2> extends Lambda<Unit> implements Function1<P1, Unit> {
      final ProductParticipant<A> this$0;
      final ProductParticipant.MessageBusMapping<P1, P2> $mapping;

      autoReadOrSubscribeViaMessageBus$1(ProductParticipant $receiver, ProductParticipant.MessageBusMapping $mapping) {
         super(1);
         this.this$0 = $receiver;
         this.$mapping = $mapping;
      }

      public final Unit invoke(@Nullable P1 it) {
         ProductParticipant.access$update(this.this$0, this.$mapping.getBdpDataPoint(), it);

         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004\"\u0004\b\u0003\u0010\u0005\"\b\b\u0004\u0010\u0006*\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H\u00040\tH\n\u00a2\u0006\u0002\b\u000b",
      d2 = {
            "<anonymous>",
            "",
            "A1",
            "A2",
            "R1",
            "R2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "callResult",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "invoke"
      }
   )
   static final class callBikeRpcFuture$1<R1, R2, A extends Product> extends Lambda<Unit> implements Function1<Object, Unit> {
      final CompletableFuture<Either<ErrorResult, R2>> $result;
      final ProductParticipant<A> this$0;
      final Function<R1, R2> $fromBike;

      callBikeRpcFuture$1(CompletableFuture $result, ProductParticipant $receiver, Function $fromBike) {
         super(1);
         this.$result = $result;
         this.this$0 = $receiver;
         this.$fromBike = $fromBike;
      }

      public final void invoke(@NotNull Either<ErrorResult, R1> callResult) {
         Intrinsics.checkNotNullParameter(callResult, "callResult");
         this.$result.completeAsync(() -> ProductParticipant.callBikeRpcFuture$1.invoke$lambda$0(callResult, this.$fromBike), this.this$0.getExecutorService());
      }

      private static final Either invoke$lambda$0(Either $callResult, Function $fromBike) {
         Intrinsics.checkNotNullParameter($callResult, "$callResult");
         return $callResult.mapRight($fromBike);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((Either<ErrorResult, R1>)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "bikeDataPoint",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "invoke"
      }
   )
   static final class doInit$1<A extends Product> extends Lambda<String> implements Function1<BikeDataPoint<?>, String> {
      final ProductParticipant<A> this$0;

      doInit$1(ProductParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final String invoke(@NotNull BikeDataPoint<?> bikeDataPoint) {
         Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
         return this.this$0.getMessageBusDataPointName(bikeDataPoint);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "obj",
            "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
            "invoke"
      }
   )
   static final class doInit$2 extends Lambda<String> implements Function1<ProductCode, String> {
      public static final ProductParticipant.doInit$2 INSTANCE = new ProductParticipant.doInit$2();

      doInit$2() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull ProductCode obj) {
         Intrinsics.checkNotNullParameter(obj, "obj");
         return obj.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "obj",
            "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
            "invoke"
      }
   )
   static final class doInit$3 extends Lambda<String> implements Function1<SerialNumber, String> {
      public static final ProductParticipant.doInit$3 INSTANCE = new ProductParticipant.doInit$3();

      doInit$3() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull SerialNumber obj) {
         Intrinsics.checkNotNullParameter(obj, "obj");
         return obj.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "obj",
            "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
            "invoke"
      }
   )
   static final class doInit$4 extends Lambda<String> implements Function1<DateDDMMYYYY, String> {
      public static final ProductParticipant.doInit$4 INSTANCE = new ProductParticipant.doInit$4();

      doInit$4() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull DateDDMMYYYY obj) {
         Intrinsics.checkNotNullParameter(obj, "obj");
         return obj.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "s",
            "",
            "invoke"
      }
   )
   static final class doInit$5 extends Lambda<DateDDMMYYYY> implements Function1<String, DateDDMMYYYY> {
      public static final ProductParticipant.doInit$5 INSTANCE = new ProductParticipant.doInit$5();

      doInit$5() {
         super(1);
      }

      @NotNull
      public final DateDDMMYYYY invoke(@Nullable String s) {
         DateDDMMYYYY date = DateDDMMYYYY.newBuilder().setValue(s).build();
         Intrinsics.checkNotNullExpressionValue(date, "newBuilder().setValue(s).build()");
         return date;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "obj",
            "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
            "invoke"
      }
   )
   static final class doInit$6 extends Lambda<String> implements Function1<ProductName, String> {
      public static final ProductParticipant.doInit$6 INSTANCE = new ProductParticipant.doInit$6();

      doInit$6() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull ProductName obj) {
         Intrinsics.checkNotNullParameter(obj, "obj");
         return obj.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "obj",
            "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
            "invoke"
      }
   )
   static final class doInit$7 extends Lambda<String> implements Function1<PartNumber, String> {
      public static final ProductParticipant.doInit$7 INSTANCE = new ProductParticipant.doInit$7();

      doInit$7() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull PartNumber obj) {
         Intrinsics.checkNotNullParameter(obj, "obj");
         return obj.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "bikeDataPoint",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
            "invoke"
      }
   )
   static final class fallbackDataPointName$1 extends Lambda<String> implements Function1<BikeDataPoint<?>, String> {
      public static final ProductParticipant.fallbackDataPointName$1 INSTANCE = new ProductParticipant.fallbackDataPointName$1();

      fallbackDataPointName$1() {
         super(1);
      }

      @NotNull
      public final String invoke(@NotNull BikeDataPoint<?> bikeDataPoint) {
         Intrinsics.checkNotNullParameter(bikeDataPoint, "bikeDataPoint");
         return bikeDataPoint.getBaseAddress().toString();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\b\b\u0002\u0010\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00030\u0007H\n\u00a2\u0006\u0002\b\t",
      d2 = {
            "<anonymous>",
            "",
            "P1",
            "P2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "dataFromBike",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "invoke"
      }
   )
   static final class readOwnBikeDataPoint$1<P2, A extends Product, P1> extends Lambda<Unit> implements Function1<Object, Unit> {
      final ProductParticipant<A> this$0;
      final CompletableFuture<Either<ErrorResult, P1>> $result;
      final ProductParticipant.MessageBusMapping<P1, P2> $mapping;

      readOwnBikeDataPoint$1(ProductParticipant $receiver, CompletableFuture $result, ProductParticipant.MessageBusMapping $mapping) {
         super(1);
         this.this$0 = $receiver;
         this.$result = $result;
         this.$mapping = $mapping;
      }

      public final void invoke(@NotNull Either<ErrorResult, P2> dataFromBike) {
         Intrinsics.checkNotNullParameter(dataFromBike, "dataFromBike");
         ProductParticipant.access$updateCache(this.this$0, "reading", this.$result, dataFromBike, this.$mapping);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((Either<ErrorResult, P2>)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "it",
            "invoke",
            "(Ljava/lang/Object;)Ljava/lang/Object;"
      }
   )
   static final class registerBikeEvent$1<A> extends Lambda<A> implements Function1<A, A> {
      public static final ProductParticipant.registerBikeEvent$1 INSTANCE = new ProductParticipant.registerBikeEvent$1();

      registerBikeEvent$1() {
         super(1);
      }

      @Override
      public final A invoke(A it) {
         return (A)it;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\b\b\u0002\u0010\u0002*\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "it",
            "invoke",
            "(Ljava/lang/Object;)V"
      }
   )
   static final class registerBikeEvent$2<R, A extends Product> extends Lambda<Unit> implements Function1<R, Unit> {
      final ProductParticipant<A> this$0;
      final Event<R> $event;

      registerBikeEvent$2(ProductParticipant $receiver, Event $event) {
         super(1);
         this.this$0 = $receiver;
         this.$event = $event;
      }

      public final Unit invoke(R it) {
         this.this$0.getBus().publish(this.$event, (R)it);

         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\u0004\b\u0002\u0010\u0006\"\u0004\b\u0003\u0010\u0003\"\b\b\u0004\u0010\u0007*\u00020\b2\u0006\u0010\t\u001a\u0002H\u0004H\n\u00a2\u0006\u0004\b\n\u0010\u000b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "R2",
            "A1",
            "A2",
            "R1",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "a1",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class registerBikeRpc$1<A1, R2, A extends Product, A2, R1>
      extends Lambda<Either<ErrorResult, R2>>
      implements Function1<A1, Either<ErrorResult, R2>> {
      final ProductParticipant<A> this$0;
      final CallableDataPoint<A2, R1> $dataPoint;
      final Function1<A1, A2> $toBike;
      final Function1<R1, R2> $fromBike;
      final Method<A1, R2> $method;

      registerBikeRpc$1(ProductParticipant $receiver, CallableDataPoint $dataPoint, Function1 $toBike, Function1 $fromBike, Method $method) {
         super(1);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
         this.$toBike = $toBike;
         this.$fromBike = $fromBike;
         this.$method = $method;
      }

      @NotNull
      public final Either<ErrorResult, R2> invoke(A1 a1) {
         try {
            Object result = this.this$0
               .callBikeRpcFuture(
                  false,
                  this.$dataPoint,
                  (Function)x$0 -> ProductParticipant.registerBikeRpc$1.invoke$lambda$0(this.$toBike, x$0),
                  this.$fromBike != null ? (Function)x$0 -> ProductParticipant.registerBikeRpc$1.invoke$lambda$1(this.$fromBike, x$0) : null,
                  a1
               )
               .get();
            Intrinsics.checkNotNullExpressionValue(result, "callBikeRpcFuture(false,\u2026Bike, fromBike, a1).get()");
            return (Either<ErrorResult, R2>)result;
         } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ProductParticipant.access$getLOGGER$cp().warn("rpc ({}) was interrupted", this.$method, e);
            Either interrupted = Either.left(new Interrupted("rpc was interrupted!"));
            Intrinsics.checkNotNullExpressionValue(interrupted, "left<ErrorResult, R2>(In\u2026(\"rpc was interrupted!\"))");
            return interrupted;
         } catch (ExecutionException e) {
            ProductParticipant.access$getLOGGER$cp().error("error doing rpc ({})", this.$method, e);
            Either exceptionThrown = Either.left(new ExceptionThrown(e));
            Intrinsics.checkNotNullExpressionValue(exceptionThrown, "left<ErrorResult, R2>(ExceptionThrown(e))");
            return exceptionThrown;
         }
      }

      private static final Object invoke$lambda$0(Function1 $tmp0, Object p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return $tmp0.invoke(p0);
      }

      private static final Object invoke$lambda$1(Function1 $tmp0, Object p0) {
         return $tmp0.invoke(p0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00040\u00010\u00030\u0001\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006\"\u0004\b\u0002\u0010\u0007\"\u0004\b\u0003\u0010\u0004\"\b\b\u0004\u0010\b*\u00020\t2\u0006\u0010\n\u001a\u0002H\u0005H\n\u00a2\u0006\u0004\b\u000b\u0010\f",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/util/concurrent/CompletableFuture;",
            "R2",
            "A1",
            "A2",
            "R1",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "a1",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class registerBikeRpc$2<A1, R2, A extends Product, A2, R1>
      extends Lambda<Either<ErrorResult, CompletableFuture<Either<ErrorResult, R2>>>>
      implements Function1<A1, Either<ErrorResult, CompletableFuture<Either<ErrorResult, R2>>>> {
      final ProductParticipant<A> this$0;
      final CallableDataPoint<A2, R1> $dataPoint;
      final Function1<A1, A2> $toBike;
      final Function1<R1, R2> $fromBike;

      registerBikeRpc$2(ProductParticipant $receiver, CallableDataPoint $dataPoint, Function1 $toBike, Function1 $fromBike) {
         super(1);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
         this.$toBike = $toBike;
         this.$fromBike = $fromBike;
      }

      @NotNull
      public final Either<ErrorResult, CompletableFuture<Either<ErrorResult, R2>>> invoke(A1 a1) {
         Either result = Either.right(
            this.this$0
               .callBikeRpcFuture(
                  false,
                  this.$dataPoint,
                  (Function)x$0 -> ProductParticipant.registerBikeRpc$2.invoke$lambda$0(this.$toBike, x$0),
                  this.$fromBike != null ? (Function)x$0 -> ProductParticipant.registerBikeRpc$2.invoke$lambda$1(this.$fromBike, x$0) : null,
                  a1
               )
         );
         Intrinsics.checkNotNullExpressionValue(result, "right(callBikeRpcFuture(\u2026t, toBike, fromBike, a1))");
         return result;
      }

      private static final Object invoke$lambda$0(Function1 $tmp0, Object p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return $tmp0.invoke(p0);
      }

      private static final Object invoke$lambda$1(Function1 $tmp0, Object p0) {
         return $tmp0.invoke(p0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00040\u00010\u00030\u0001\"\u0004\b\u0000\u0010\u0005\"\u0004\b\u0001\u0010\u0006\"\u0004\b\u0002\u0010\u0007\"\u0004\b\u0003\u0010\u0004\"\b\b\u0004\u0010\b*\u00020\t2\u0006\u0010\n\u001a\u0002H\u0005H\n\u00a2\u0006\u0004\b\u000b\u0010\f",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/util/concurrent/CompletableFuture;",
            "R2",
            "A1",
            "A2",
            "R1",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "a1",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class registerBikeRpc$3<A1, R2, A extends Product, A2, R1>
      extends Lambda<Either<ErrorResult, CompletableFuture<Either<ErrorResult, R2>>>>
      implements Function1<A1, Either<ErrorResult, CompletableFuture<Either<ErrorResult, R2>>>> {
      final ProductParticipant<A> this$0;
      final CallableDataPoint<A2, R1> $dataPoint;
      final Function1<A1, A2> $toBike;
      final Function1<R1, R2> $fromBike;

      registerBikeRpc$3(ProductParticipant $receiver, CallableDataPoint $dataPoint, Function1 $toBike, Function1 $fromBike) {
         super(1);
         this.this$0 = $receiver;
         this.$dataPoint = $dataPoint;
         this.$toBike = $toBike;
         this.$fromBike = $fromBike;
      }

      @NotNull
      public final Either<ErrorResult, CompletableFuture<Either<ErrorResult, R2>>> invoke(A1 a1) {
         Either result = Either.right(
            this.this$0
               .callBikeRpcFuture(
                  true,
                  this.$dataPoint,
                  (Function)x$0 -> ProductParticipant.registerBikeRpc$3.invoke$lambda$0(this.$toBike, x$0),
                  this.$fromBike != null ? (Function)x$0 -> ProductParticipant.registerBikeRpc$3.invoke$lambda$1(this.$fromBike, x$0) : null,
                  a1
               )
         );
         Intrinsics.checkNotNullExpressionValue(result, "right(callBikeRpcFuture(\u2026t, toBike, fromBike, a1))");
         return result;
      }

      private static final Object invoke$lambda$0(Function1 $tmp0, Object p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return $tmp0.invoke(p0);
      }

      private static final Object invoke$lambda$1(Function1 $tmp0, Object p0) {
         return $tmp0.invoke(p0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0004\"\b\b\u0002\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n\u00a2\u0006\u0002\b\t",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "P1",
            "P2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "inBackground",
            "",
            "invoke"
      }
   )
   static final class registerForceUpdate$1<P1, A extends Product, P2>
      extends Lambda<Either<ErrorResult, P1>>
      implements Function1<Object, Either<ErrorResult, P1>> {
      final ProductParticipant<A> this$0;
      final ProductParticipant.MessageBusMapping<P1, P2> $mapping;

      registerForceUpdate$1(ProductParticipant $receiver, ProductParticipant.MessageBusMapping $mapping) {
         super(1);
         this.this$0 = $receiver;
         this.$mapping = $mapping;
      }

      @NotNull
      public final Either<ErrorResult, P1> invoke(boolean inBackground) {
         CompletableFuture result = ProductParticipant.access$readOwnBikeDataPoint(this.this$0, inBackground, this.$mapping);

         try {
            Object value = result.get();
            Intrinsics.checkNotNullExpressionValue(value, "result.get()");
            return (Either<ErrorResult, P1>)value;
         } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            ProductParticipant.access$getLOGGER$cp().warn("force update of {} was interrupted", this.$mapping.getBdpDataPoint());
            Either interrupted = Either.left(new Interrupted("force update was interrupted!"));
            Intrinsics.checkNotNullExpressionValue(interrupted, "left<ErrorResult, P1>(In\u2026pdate was interrupted!\"))");
            return interrupted;
         } catch (ExecutionException e) {
            ProductParticipant.access$getLOGGER$cp().error("error doing force update of {}", this.$mapping.getBdpDataPoint(), e);
            Either exceptionThrown = Either.left(new ExceptionThrown(e));
            Intrinsics.checkNotNullExpressionValue(exceptionThrown, "left<ErrorResult, P1>(ExceptionThrown(e))");
            return exceptionThrown;
         }
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      // Achtung: das Boolean muss explizit entboxt werden, sonst wählt javac in Phase 1
      // (nur Widening Reference Conversion) wieder diese Brücke selbst -> Rekursion.
      public Either<ErrorResult, P1> invoke(Object p1) {
         return this.invoke(((Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u0002H\u00040\u00020\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\b\b\u0002\u0010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0002\b\n",
      d2 = {
            "<anonymous>",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "P1",
            "P2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "inBackground",
            "",
            "invoke"
      }
   )
   static final class registerForceUpdate$2<P1, A extends Product, P2>
      extends Lambda<CompletableFuture<Either<ErrorResult, P1>>>
      implements Function1<Object, CompletableFuture<Either<ErrorResult, P1>>> {
      final ProductParticipant<A> this$0;
      final ProductParticipant.MessageBusMapping<P1, P2> $mapping;

      registerForceUpdate$2(ProductParticipant $receiver, ProductParticipant.MessageBusMapping $mapping) {
         super(1);
         this.this$0 = $receiver;
         this.$mapping = $mapping;
      }

      @NotNull
      public final CompletableFuture<Either<ErrorResult, P1>> invoke(boolean inBackground) {
         return ProductParticipant.access$readOwnBikeDataPoint(this.this$0, inBackground, this.$mapping);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      // Achtung: das Boolean muss explizit entboxt werden, sonst wählt javac in Phase 1
      // (nur Widening Reference Conversion) wieder diese Brücke selbst -> Rekursion.
      public CompletableFuture<Either<ErrorResult, P1>> invoke(Object p1) {
         return this.invoke(((Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00040\u00010\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\b\b\u0002\u0010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\n\u00a2\u0006\u0004\b\t\u0010\n",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/util/concurrent/CompletableFuture;",
            "P1",
            "P2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "v",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class registerWriteToMessageBus$1<P1, A extends Product, P2>
      extends Lambda<Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>>>
      implements Function1<P1, Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>>> {
      final ProductParticipant<A> this$0;
      final ProductParticipant.MessageBusMapping<P1, P2> $mapping;
      final WritableDataPoint<P2> $messageBusDataPoint;

      registerWriteToMessageBus$1(ProductParticipant $receiver, ProductParticipant.MessageBusMapping $mapping, WritableDataPoint $messageBusDataPoint) {
         super(1);
         this.this$0 = $receiver;
         this.$mapping = $mapping;
         this.$messageBusDataPoint = $messageBusDataPoint;
      }

      @NotNull
      public final Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>> invoke(P1 v) {
         return ProductParticipant.access$writeToMessageBus(this.this$0, this.$mapping, this.$messageBusDataPoint, v, false);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a \u0012\u0004\u0012\u00020\u0002\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H\u00040\u00010\u00030\u0001\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0005\"\b\b\u0002\u0010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u0002H\u0004H\n\u00a2\u0006\u0004\b\t\u0010\n",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Ljava/util/concurrent/CompletableFuture;",
            "P1",
            "P2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "v",
            "invoke",
            "(Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class registerWriteToMessageBus$2<P1, A extends Product, P2>
      extends Lambda<Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>>>
      implements Function1<P1, Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>>> {
      final ProductParticipant<A> this$0;
      final ProductParticipant.MessageBusMapping<P1, P2> $mapping;
      final WritableDataPoint<P2> $messageBusDataPoint;

      registerWriteToMessageBus$2(ProductParticipant $receiver, ProductParticipant.MessageBusMapping $mapping, WritableDataPoint $messageBusDataPoint) {
         super(1);
         this.this$0 = $receiver;
         this.$mapping = $mapping;
         this.$messageBusDataPoint = $messageBusDataPoint;
      }

      @NotNull
      public final Either<ErrorResult, CompletableFuture<Either<ErrorResult, P1>>> invoke(P1 v) {
         return ProductParticipant.access$writeToMessageBus(this.this$0, this.$mapping, this.$messageBusDataPoint, v, true);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "com/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant$retryCount$1",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "",
            "baseAddress",
            "Ljava/net/URI;",
            "getBaseAddress",
            "()Ljava/net/URI;",
            "domain-bike"
      }
   )
   public static final class retryCount$1<A extends Product> extends DataPoint<Integer> {
      final ProductParticipant<A> this$0;

      retryCount$1(ProductParticipant $receiver) {
         this.this$0 = $receiver;
      }

      @NotNull
      @Override
      public URI getBaseAddress() {
         URI address = this.this$0.getBaseAddressBook().getAddress().resolve("retryCount");
         Intrinsics.checkNotNullExpressionValue(address, "baseAddressBook.address.resolve(\"retryCount\")");
         return address;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\b\b\u0002\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u0002H\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b",
      d2 = {
            "<anonymous>",
            "",
            "P1",
            "P2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "rawValue",
            "invoke",
            "(Ljava/lang/Object;)V"
      }
   )
   static final class subscribeViaMessagebus$subscriber$1<P2, A extends Product, P1> extends Lambda<Unit> implements Function1<P2, Unit> {
      final ProductParticipant<A> this$0;
      final Function1<P2, P1> $readFunction;
      final String $dpName;
      final Function1<P1, Unit> $callback;

      subscribeViaMessagebus$subscriber$1(ProductParticipant $receiver, Function1 $readFunction, String $dpName, Function1 $callback) {
         super(1);
         this.this$0 = $receiver;
         this.$readFunction = $readFunction;
         this.$dpName = $dpName;
         this.$callback = $callback;
      }

      public final Unit invoke(P2 rawValue) {
         this.this$0.getExecutorService().submit(() -> ProductParticipant.subscribeViaMessagebus$subscriber$1.invoke$lambda$0(this.$readFunction, rawValue, this.$dpName, this.this$0, this.$callback));
         return Unit.INSTANCE;
      }

      private static final void invoke$lambda$0(Function1 $readFunction, Object $rawValue, String $dpName, ProductParticipant this$0, Function1 $callback) {
         Intrinsics.checkNotNullParameter($readFunction, "$readFunction");
         Intrinsics.checkNotNullParameter($dpName, "$dpName");
         Intrinsics.checkNotNullParameter(this$0, "this$0");
         Intrinsics.checkNotNullParameter($callback, "$callback");
         Object convertedValue = $readFunction.invoke($rawValue);
         ProductParticipant.access$getLOGGER$cp().trace("Read datapoint '{}' -> '{}'", $dpName, convertedValue);
         if (EConnectedState.APPLICATION == this$0.readOwn(this$0.getBaseAddressBook().getDataPoints().getConnectedState())) {
            $callback.invoke(convertedValue);
         } else {
            ProductParticipant.access$getLOGGER$cp().debug("Discarding update: {}", $dpName);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\b\b\u0002\u0010\u0004*\u00020\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002H\u00030\u0007H\n\u00a2\u0006\u0002\b\t",
      d2 = {
            "<anonymous>",
            "",
            "P1",
            "P2",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
            "r2",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "invoke"
      }
   )
   static final class writeToMessageBus$1<P2, A extends Product, P1> extends Lambda<Unit> implements Function1<Object, Unit> {
      final ProductParticipant<A> this$0;
      final CompletableFuture<Either<ErrorResult, P1>> $result;
      final ProductParticipant.MessageBusMapping<P1, P2> $mapping;

      writeToMessageBus$1(ProductParticipant $receiver, CompletableFuture $result, ProductParticipant.MessageBusMapping $mapping) {
         super(1);
         this.this$0 = $receiver;
         this.$result = $result;
         this.$mapping = $mapping;
      }

      public final void invoke(@NotNull Either<ErrorResult, P2> r2) {
         Intrinsics.checkNotNullParameter(r2, "r2");
         ProductParticipant.access$updateCache(this.this$0, "writing", this.$result, r2, this.$mapping);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((Either<ErrorResult, P2>)p1);
         return Unit.INSTANCE;
      }
   }
}
