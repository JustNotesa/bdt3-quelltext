package com.bosch.ebike.diagnostic.adapter.bes3.bike;

import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifierNullable;
import com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumMessage;
import com.bosch.ebike.bes3.messagebus.ConfigurationBackupRecord;
import com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.DownloadStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateParameters;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.Language;
import com.bosch.ebike.bes3.messagebus.ListOfButtons;
import com.bosch.ebike.bes3.messagebus.OverwriteSoftwareUpdateFinalizeBehaviourParameters;
import com.bosch.ebike.bes3.messagebus.RefreshSoftwareInstallationComponentInformationStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.StoreConfigurationBackupRecordParameters;
import com.bosch.ebike.bes3.messagebus.String35Message;
import com.bosch.ebike.bes3.messagebus.String36Message;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumMessage;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.UnitEnumMessage;
import com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumType.DownloadRequestReturnEnum;
import com.bosch.ebike.bes3.messagebus.DownloadStatusEnumType.DownloadStatusEnum;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateReturnEnumType.InstallSoftwareUpdateReturnEnum;
import com.bosch.ebike.bes3.messagebus.RefreshSoftwareInstallationComponentInformationStatusEnumType.RefreshSoftwareInstallationComponentInformationStatusEnum;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumType.TimeFormatEnum;
import com.bosch.ebike.bes3.messagebus.UnitEnumType.UnitEnum;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImpl;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImplSubscribable;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.bikestate.BikeStateImplWritableSubscribable;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.ButtonConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.DownloadRequestReturnConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.DownloadStatusConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.InstallSoftwareUpdateReturnConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.PreconditionsConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.SoftwareUpdateFinalActionConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.SoftwareUpdateStatusConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.TimeFormatConverter;
import com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.UnitSystemConverter;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus.RemoteControlMessageBusWrapper;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.Resource;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.bosch.ebike.diagnostic.common.preconditions.StringPreconditions;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerComponent;
import com.bosch.ebike.diagnostic.communication.bike3.messagebus.api.MessageBusSchedulerService;
import com.bosch.ebike.diagnostic.service.bes3.bike.Bes3BrcAdapter;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.BikeState;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Button;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.ButtonDevice;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadRequestReturn;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.DownloadStatus;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.InstallSoftwareUpdateReturn;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Precondition;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.SoftwareUpdateFinalAction;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.TimeFormat;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.Bes3Component.RemoteControl;
import com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import com.google.inject.name.Named;
import com.google.protobuf.ByteString;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UByte;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00fe\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0095\u00012\u00020\u00012\u00020\u0002:\u0002\u0095\u0001B)\b\u0003\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ%\u0010q\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u000e0r2\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010uJ%\u0010v\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u000e0r2\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010uJ\b\u0010w\u001a\u00020xH\u0014J-\u0010y\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020z0r2\u0006\u0010{\u001a\u00020|2\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010}J-\u0010~\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020z0r2\u0006\u0010\u007f\u001a\u00020|2\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010}J1\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u00120r2\b\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0083\u0001J1\u0010\u0084\u0001\u001a\u000f\u0012\u0004\u0012\u00020s\u0012\u0005\u0012\u00030\u0085\u00010r2\u0007\u0010\u0086\u0001\u001a\u00020\u000e2\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0087\u0001J:\u0010\u0088\u0001\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u000e0r2\u0007\u0010\u0089\u0001\u001a\u00020\u00122\b\u0010\u008a\u0001\u001a\u00030\u008b\u00012\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u008c\u0001J\u0013\u0010\u008d\u0001\u001a\u00020xH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u008e\u0001J&\u0010\u008f\u0001\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u000e0r2\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010uJ:\u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u000e0r2\u0007\u0010\u0091\u0001\u001a\u00020\u00122\b\u0010\u0092\u0001\u001a\u00030\u0093\u00012\u0006\u0010t\u001a\u00020\u000eH\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0003\u0010\u0094\u0001R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\rX\u0082\u0004\u00f8\u0001\u0000\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u001f\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00120\u001fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001d\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u001d\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0016R\u001f\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0016R\u001d\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0016R\u001f\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001dR\u0014\u0010.\u001a\u00020/X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u00101R\"\u00102\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u0001040\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0016R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f8F\u00a2\u0006\u0006\u001a\u0004\b7\u0010!R\u001d\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0016R\u001d\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0016R\u001f\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010\u001dR\u001d\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0016R\u001d\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010\u0016R\u001f\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010\u001dR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001f8F\u00a2\u0006\u0006\u001a\u0004\bE\u0010!R\u001d\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0016R\u001d\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0016R\u001f\u0010J\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010\u001dR \u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0016R\u001c\u0010N\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010O0\u001fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bP\u0010!R\u0017\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00120\u001f8F\u00a2\u0006\u0006\u001a\u0004\bR\u0010!R\u0014\u0010S\u001a\u00020TX\u0090\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bU\u0010VR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Y0X0\u001fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010!R \u0010[\u001a\u000e\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u000e0\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010\u0016R)\u0010^\u001a\u0014\u0012\u0004\u0012\u00020_\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0`0\u001aX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bb\u0010\u001dR \u0010c\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u0001040\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010\u0016R\"\u0010e\u001a\u0010\u0012\u0004\u0012\u00020f\u0012\u0006\u0012\u0004\u0018\u00010g0\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bh\u0010\u0016R\u001d\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\bj\u0010\u001dR\u001c\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010l0\u001fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bm\u0010!R\u001c\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010o0\u001fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bp\u0010!\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0096\u0001",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3ComponentAdapterImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/Bes3BrcAdapter;",
         "messageBusWrapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/RemoteControlMessageBusWrapper;",
         "messageBusScheduler",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;",
         "singleThreadedDispatcher",
         "Lkotlinx/coroutines/CoroutineDispatcher;",
         "dataPointCacheManagerFactory",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/RemoteControlMessageBusWrapper;Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerService;Lkotlinx/coroutines/CoroutineDispatcher;Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/DataPointCacheManager$Factory;)V",
         "_connectModuleAvailableAtSomePoint",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplWritableSubscribable;",
         "",
         "_headUnitAvailableAtSomePoint",
         "_maximumBatteriesAvailableAtSomePoint",
         "Lkotlin/UByte;",
         "",
         "antiLockBrakeSystemConnectedInApplication",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplSubscribable;",
         "getAntiLockBrakeSystemConnectedInApplication",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImplSubscribable;",
         "antiLockBrakeSystemConnectedInBootloader",
         "getAntiLockBrakeSystemConnectedInBootloader",
         "antiLockBrakeSystemUdsIdentificationData",
         "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
         "getAntiLockBrakeSystemUdsIdentificationData",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/bikestate/BikeStateImpl;",
         "availableConfigurationBackupSlots",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "getAvailableConfigurationBackupSlots",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/BikeState;",
         "battery1ConnectedInApplication",
         "getBattery1ConnectedInApplication",
         "battery1ConnectedInBootloader",
         "getBattery1ConnectedInBootloader",
         "battery1UdsIdentificationData",
         "getBattery1UdsIdentificationData",
         "battery2ConnectedInApplication",
         "getBattery2ConnectedInApplication",
         "battery2ConnectedInBootloader",
         "getBattery2ConnectedInBootloader",
         "battery2UdsIdentificationData",
         "getBattery2UdsIdentificationData",
         "componentId",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$RemoteControl;",
         "getComponentId",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Bes3Component$RemoteControl;",
         "configurationContainerDownloadsFinished",
         "Lcom/bosch/ebike/bes3/messagebus/DownloadStatusEnumMessage;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadStatus;",
         "getConfigurationContainerDownloadsFinished",
         "connectModuleAvailableAtSomePoint",
         "getConnectModuleAvailableAtSomePoint",
         "connectModuleConnectedInApplication",
         "getConnectModuleConnectedInApplication",
         "connectModuleConnectedInBootloader",
         "getConnectModuleConnectedInBootloader",
         "connectModuleUdsIdentificationData",
         "getConnectModuleUdsIdentificationData",
         "driveUnitConnectedInApplication",
         "getDriveUnitConnectedInApplication",
         "driveUnitConnectedInBootloader",
         "getDriveUnitConnectedInBootloader",
         "driveUnitUdsIdentificationData",
         "getDriveUnitUdsIdentificationData",
         "headUnitAvailableAtSomePoint",
         "getHeadUnitAvailableAtSomePoint",
         "headUnitConnectedInApplication",
         "getHeadUnitConnectedInApplication",
         "headUnitConnectedInBootloader",
         "getHeadUnitConnectedInBootloader",
         "headUnitUdsIdentificationData",
         "getHeadUnitUdsIdentificationData",
         "keyExchangePending",
         "getKeyExchangePending",
         "language",
         "",
         "getLanguage",
         "maximumBatteriesAvailableAtSomePoint",
         "getMaximumBatteriesAvailableAtSomePoint",
         "messageBusSchedulerComponent",
         "Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "getMessageBusSchedulerComponent$eds_adapter_bes3",
         "()Lcom/bosch/ebike/diagnostic/communication/bike3/messagebus/api/MessageBusSchedulerComponent;",
         "pressedButtons",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;",
         "getPressedButtons",
         "refreshSoftwareInstallationComponentInformationFinished",
         "Lcom/bosch/ebike/bes3/messagebus/RefreshSoftwareInstallationComponentInformationStatusEnumMessage;",
         "getRefreshSoftwareInstallationComponentInformationFinished",
         "softwareInstallationMissingPreconditions",
         "Lkotlin/UShort;",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Precondition;",
         "getSoftwareInstallationMissingPreconditions",
         "softwareUpdateDownloadsFinished",
         "getSoftwareUpdateDownloadsFinished",
         "softwareUpdateStatus",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateStatus;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;",
         "getSoftwareUpdateStatus",
         "systemLockFeatureEnabled",
         "getSystemLockFeatureEnabled",
         "timeFormat",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/TimeFormat;",
         "getTimeFormat",
         "units",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
         "getUnits",
         "cancelConfigurationContainerDownloads",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "inForeground",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "cancelSoftwareUpdateDownloads",
         "doInit",
         "",
         "downloadConfigurationContainer",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadRequestReturn;",
         "ccf",
         "Lcom/bosch/ebike/diagnostic/common/common/file/Resource;",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/Resource;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "downloadSoftwareUpdateManifest",
         "manifest",
         "getPeripheralForButtonDevice",
         "device",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;",
         "(Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/ButtonDevice;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "installSoftwareUpdate",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/InstallSoftwareUpdateReturn;",
         "forceInstall",
         "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "overwriteSoftwareUpdateFinalizeBehaviour",
         "delay",
         "finalAction",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/SoftwareUpdateFinalAction;",
         "(ILcom/bosch/ebike/diagnostic/service/bes3/bike/data/SoftwareUpdateFinalAction;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readBootloaderState",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "refreshSoftwareInstallationComponentInformation",
         "storeConfigurationBackupRecord",
         "slot",
         "content",
         "",
         "(I[BZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "Companion",
         "eds-adapter-bes3"
   }
)
public final class Bes3BrcAdapterImpl extends Bes3ComponentAdapterImpl implements Bes3BrcAdapter {
   @NotNull
   public static final Bes3BrcAdapterImpl.Companion Companion = new Bes3BrcAdapterImpl.Companion(null);
   @NotNull
   private final RemoteControlMessageBusWrapper messageBusWrapper;
   @NotNull
   private final RemoteControl componentId;
   @NotNull
   private final MessageBusSchedulerComponent messageBusSchedulerComponent;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> driveUnitConnectedInApplication;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> driveUnitConnectedInBootloader;
   @NotNull
   private final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> driveUnitUdsIdentificationData;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> battery1ConnectedInApplication;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> battery1ConnectedInBootloader;
   @NotNull
   private final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> battery1UdsIdentificationData;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> battery2ConnectedInApplication;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> battery2ConnectedInBootloader;
   @NotNull
   private final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> battery2UdsIdentificationData;
   @NotNull
   private final BikeStateImplWritableSubscribable<UByte, Integer> _maximumBatteriesAvailableAtSomePoint;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> headUnitConnectedInApplication;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> headUnitConnectedInBootloader;
   @NotNull
   private final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> headUnitUdsIdentificationData;
   @NotNull
   private final BikeStateImplWritableSubscribable<Boolean, Boolean> _headUnitAvailableAtSomePoint;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> antiLockBrakeSystemConnectedInApplication;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> antiLockBrakeSystemConnectedInBootloader;
   @NotNull
   private final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> antiLockBrakeSystemUdsIdentificationData;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> connectModuleConnectedInApplication;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> connectModuleConnectedInBootloader;
   @NotNull
   private final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> connectModuleUdsIdentificationData;
   @NotNull
   private final BikeStateImplWritableSubscribable<Boolean, Boolean> _connectModuleAvailableAtSomePoint;
   @NotNull
   private final BikeStateImpl<Boolean, Boolean> systemLockFeatureEnabled;
   @NotNull
   private final BikeState<List<Button>> pressedButtons;
   @NotNull
   private final BikeStateImpl<UShort, Set<Precondition>> softwareInstallationMissingPreconditions;
   @NotNull
   private final BikeStateImplSubscribable<DownloadStatusEnumMessage, DownloadStatus> configurationContainerDownloadsFinished;
   @NotNull
   private final BikeStateImplSubscribable<SoftwareUpdateStatus, Bes3BikeUpdateProgress> softwareUpdateStatus;
   @NotNull
   private final BikeStateImplSubscribable<RefreshSoftwareInstallationComponentInformationStatusEnumMessage, Boolean> refreshSoftwareInstallationComponentInformationFinished;
   @NotNull
   private final BikeState<Integer> availableConfigurationBackupSlots;
   @NotNull
   private final BikeStateImplSubscribable<?, DownloadStatus> softwareUpdateDownloadsFinished;
   @NotNull
   private final BikeState<String> language;
   @NotNull
   private final BikeState<TimeFormat> timeFormat;
   @NotNull
   private final BikeState<UnitSystem> units;
   @NotNull
   private final BikeStateImplSubscribable<Boolean, Boolean> keyExchangePending;
   @NotNull
   private static final Set<MainUseCase> forBikeFlashing;

   @Inject
   private Bes3BrcAdapterImpl(
      RemoteControlMessageBusWrapper messageBusWrapper,
      MessageBusSchedulerService messageBusScheduler,
      @Named("Dispatcher_SingleThreaded") CoroutineDispatcher singleThreadedDispatcher,
      DataPointCacheManager.Factory dataPointCacheManagerFactory
   ) {
      super(messageBusWrapper, messageBusScheduler, singleThreadedDispatcher, dataPointCacheManagerFactory, null, 16, null);
      this.messageBusWrapper = messageBusWrapper;
      this.componentId = RemoteControl.INSTANCE;
      this.messageBusSchedulerComponent = MessageBusSchedulerComponent.RemoteControl;
      this.driveUnitConnectedInApplication = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getDriveUnitAvailable(), false, null, Bes3BrcAdapterImpl.driveUnitConnectedInApplication$1.INSTANCE, 4, null
      );
      this.driveUnitConnectedInBootloader = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getDriveUnitInBootloaderAvailable(), false, null, Bes3BrcAdapterImpl.driveUnitConnectedInBootloader$1.INSTANCE, 4, null
      );
      this.driveUnitUdsIdentificationData = this.bikeState(
         this.messageBusWrapper.getDriveUnitUdsIdentificationData(),
         null,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.driveUnitUdsIdentificationData$1.INSTANCE
      );
      this.battery1ConnectedInApplication = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getBattery1Available(), false, null, Bes3BrcAdapterImpl.battery1ConnectedInApplication$1.INSTANCE, 4, null
      );
      this.battery1ConnectedInBootloader = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getBattery1InBootloaderAvailable(), false, null, Bes3BrcAdapterImpl.battery1ConnectedInBootloader$1.INSTANCE, 4, null
      );
      this.battery1UdsIdentificationData = this.bikeState(
         this.messageBusWrapper.getBattery1UdsIdentificationData(),
         null,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.battery1UdsIdentificationData$1.INSTANCE
      );
      this.battery2ConnectedInApplication = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getBattery2Available(), false, null, Bes3BrcAdapterImpl.battery2ConnectedInApplication$1.INSTANCE, 4, null
      );
      this.battery2ConnectedInBootloader = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getBattery2InBootloaderAvailable(), false, null, Bes3BrcAdapterImpl.battery2ConnectedInBootloader$1.INSTANCE, 4, null
      );
      this.battery2UdsIdentificationData = this.bikeState(
         this.messageBusWrapper.getBattery2UdsIdentificationData(),
         null,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.battery2UdsIdentificationData$1.INSTANCE
      );
      this._maximumBatteriesAvailableAtSomePoint = this.bikeStateWritableSubscribable(
         this.messageBusWrapper.getMaximumBatteriesAvailableAtSomePoint(),
         1,
         Bes3BrcAdapterImpl._maximumBatteriesAvailableAtSomePoint$1.INSTANCE,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl._maximumBatteriesAvailableAtSomePoint$2.INSTANCE
      );
      this.headUnitConnectedInApplication = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getHeadUnitAvailable(), false, null, Bes3BrcAdapterImpl.headUnitConnectedInApplication$1.INSTANCE, 4, null
      );
      this.headUnitConnectedInBootloader = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getHeadUnitInBootloaderAvailable(), false, null, Bes3BrcAdapterImpl.headUnitConnectedInBootloader$1.INSTANCE, 4, null
      );
      this.headUnitUdsIdentificationData = this.bikeState(
         this.messageBusWrapper.getHeadUnitUdsIdentificationData(),
         null,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.headUnitUdsIdentificationData$1.INSTANCE
      );
      this._headUnitAvailableAtSomePoint = this.bikeStateWritableSubscribable(
         this.messageBusWrapper.getHeadUnitAvailableAtSomePoint(),
         false,
         Bes3BrcAdapterImpl._headUnitAvailableAtSomePoint$1.INSTANCE,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl._headUnitAvailableAtSomePoint$2.INSTANCE
      );
      this.antiLockBrakeSystemConnectedInApplication = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this,
         this.messageBusWrapper.getAntiLockBrakeSystemAvailable(),
         false,
         null,
         Bes3BrcAdapterImpl.antiLockBrakeSystemConnectedInApplication$1.INSTANCE,
         4,
         null
      );
      this.antiLockBrakeSystemConnectedInBootloader = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this,
         this.messageBusWrapper.getAntiLockBrakeSystemInBootloaderAvailable(),
         false,
         null,
         Bes3BrcAdapterImpl.antiLockBrakeSystemConnectedInBootloader$1.INSTANCE,
         4,
         null
      );
      this.antiLockBrakeSystemUdsIdentificationData = this.bikeState(
         this.messageBusWrapper.getAntiLockBrakeSystemUdsIdentificationData(),
         null,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.antiLockBrakeSystemUdsIdentificationData$1.INSTANCE
      );
      this.connectModuleConnectedInApplication = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getConnectModuleAvailable(), false, null, Bes3BrcAdapterImpl.connectModuleConnectedInApplication$1.INSTANCE, 4, null
      );
      this.connectModuleConnectedInBootloader = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this,
         this.messageBusWrapper.getConnectModuleInBootloaderAvailable(),
         false,
         null,
         Bes3BrcAdapterImpl.connectModuleConnectedInBootloader$1.INSTANCE,
         4,
         null
      );
      this.connectModuleUdsIdentificationData = this.bikeState(
         this.messageBusWrapper.getConnectModuleUdsIdentificationData(),
         null,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.connectModuleUdsIdentificationData$1.INSTANCE
      );
      this._connectModuleAvailableAtSomePoint = this.bikeStateWritableSubscribable(
         this.messageBusWrapper.getConnectModuleAvailableAtSomePoint(),
         false,
         Bes3BrcAdapterImpl._connectModuleAvailableAtSomePoint$1.INSTANCE,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl._connectModuleAvailableAtSomePoint$2.INSTANCE
      );
      this.systemLockFeatureEnabled = this.bikeState(
         this.messageBusWrapper.getSystemLockFeatureEnabled(),
         false,
         SetsKt.setOf(MainUseCase.DIAGNOSIS),
         Bes3BrcAdapterImpl.systemLockFeatureEnabled$1.INSTANCE
      );
      this.pressedButtons = (BikeState)this.bikeState(
         this.messageBusWrapper.getPressedButtons(),
         CollectionsKt.emptyList(),
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.pressedButtons$1.INSTANCE
      );
      this.softwareInstallationMissingPreconditions = this.bikeState(
         this.messageBusWrapper.getSoftwareInstallationStatePreconditionsState(),
         SetsKt.emptySet(),
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.softwareInstallationMissingPreconditions$1.INSTANCE
      );
      this.configurationContainerDownloadsFinished = this.bikeStateSubscribable(
         this.messageBusWrapper.getConfigurationContainerDownloadsFinished(),
         null,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.configurationContainerDownloadsFinished$1.INSTANCE
      );
      this.softwareUpdateStatus = this.bikeStateSubscribable(
         this.messageBusWrapper.getSoftwareUpdateStatus(),
         null,
         SetsKt.setOf(MainUseCase.DISABLED),
         new Bes3BrcAdapterImpl.softwareUpdateStatus$1(SoftwareUpdateStatusConverter.INSTANCE)
      );
      this.refreshSoftwareInstallationComponentInformationFinished = this.bikeStateSubscribable(
         this.messageBusWrapper.getRefreshSoftwareInstallationComponentInformationStatus(),
         false,
         SetsKt.setOf(MainUseCase.DISABLED),
         Bes3BrcAdapterImpl.refreshSoftwareInstallationComponentInformationFinished$1.INSTANCE
      );
      this.availableConfigurationBackupSlots = (BikeState<Integer>)this.bikeState(
         this.messageBusWrapper.getAvailableConfigurationBackupSlots(), 4, forBikeFlashing, Bes3BrcAdapterImpl.availableConfigurationBackupSlots$1.INSTANCE
      );
      this.softwareUpdateDownloadsFinished = Bes3ComponentAdapterImpl.bikeStateSubscribable$default(
         this, this.messageBusWrapper.getSoftwareUpdateDownloadsFinished(), null, null, Bes3BrcAdapterImpl.softwareUpdateDownloadsFinished$1.INSTANCE, 4, null
      );
      ReadableDataPoint dataPoint = this.messageBusWrapper.getLanguage();
      MainUseCase[] mainUseCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      this.language = (BikeState<String>)this.bikeState(dataPoint, null, SetsKt.setOf(mainUseCases), Bes3BrcAdapterImpl.language$1.INSTANCE);
      dataPoint = this.messageBusWrapper.getTimeFormat();
      mainUseCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      this.timeFormat = (BikeState<TimeFormat>)this.bikeState(dataPoint, null, SetsKt.setOf(mainUseCases), Bes3BrcAdapterImpl.timeFormat$1.INSTANCE);
      dataPoint = this.messageBusWrapper.getUnits();
      mainUseCases = new MainUseCase[]{MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      this.units = (BikeState<UnitSystem>)this.bikeState(dataPoint, null, SetsKt.setOf(mainUseCases), Bes3BrcAdapterImpl.units$1.INSTANCE);
      this.keyExchangePending = this.bikeStateSubscribable(
         this.messageBusWrapper.getKeyExchangePending(), false, SetsKt.emptySet(), Bes3BrcAdapterImpl.keyExchangePending$1.INSTANCE
      );
   }

   @NotNull
   public RemoteControl getComponentId() {
      return this.componentId;
   }

   @NotNull
   @Override
   public MessageBusSchedulerComponent getMessageBusSchedulerComponent$eds_adapter_bes3() {
      return this.messageBusSchedulerComponent;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getDriveUnitConnectedInApplication() {
      return this.driveUnitConnectedInApplication;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getDriveUnitConnectedInBootloader() {
      return this.driveUnitConnectedInBootloader;
   }

   @NotNull
   public final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> getDriveUnitUdsIdentificationData() {
      return this.driveUnitUdsIdentificationData;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getBattery1ConnectedInApplication() {
      return this.battery1ConnectedInApplication;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getBattery1ConnectedInBootloader() {
      return this.battery1ConnectedInBootloader;
   }

   @NotNull
   public final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> getBattery1UdsIdentificationData() {
      return this.battery1UdsIdentificationData;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getBattery2ConnectedInApplication() {
      return this.battery2ConnectedInApplication;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getBattery2ConnectedInBootloader() {
      return this.battery2ConnectedInBootloader;
   }

   @NotNull
   public final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> getBattery2UdsIdentificationData() {
      return this.battery2UdsIdentificationData;
   }

   @NotNull
   public final BikeState<Integer> getMaximumBatteriesAvailableAtSomePoint() {
      return (BikeState<Integer>)this._maximumBatteriesAvailableAtSomePoint;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getHeadUnitConnectedInApplication() {
      return this.headUnitConnectedInApplication;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getHeadUnitConnectedInBootloader() {
      return this.headUnitConnectedInBootloader;
   }

   @NotNull
   public final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> getHeadUnitUdsIdentificationData() {
      return this.headUnitUdsIdentificationData;
   }

   @NotNull
   public final BikeState<Boolean> getHeadUnitAvailableAtSomePoint() {
      return (BikeState<Boolean>)this._headUnitAvailableAtSomePoint;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getAntiLockBrakeSystemConnectedInApplication() {
      return this.antiLockBrakeSystemConnectedInApplication;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getAntiLockBrakeSystemConnectedInBootloader() {
      return this.antiLockBrakeSystemConnectedInBootloader;
   }

   @NotNull
   public final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> getAntiLockBrakeSystemUdsIdentificationData() {
      return this.antiLockBrakeSystemUdsIdentificationData;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getConnectModuleConnectedInApplication() {
      return this.connectModuleConnectedInApplication;
   }

   @NotNull
   public final BikeStateImplSubscribable<Boolean, Boolean> getConnectModuleConnectedInBootloader() {
      return this.connectModuleConnectedInBootloader;
   }

   @NotNull
   public final BikeStateImpl<UdsIdentificationData, UdsIdentificationData> getConnectModuleUdsIdentificationData() {
      return this.connectModuleUdsIdentificationData;
   }

   @NotNull
   public final BikeState<Boolean> getConnectModuleAvailableAtSomePoint() {
      return (BikeState<Boolean>)this._connectModuleAvailableAtSomePoint;
   }

   @NotNull
   public final BikeStateImpl<Boolean, Boolean> getSystemLockFeatureEnabled() {
      return this.systemLockFeatureEnabled;
   }

   @NotNull
   @Override
   public BikeState<List<Button>> getPressedButtons() {
      return this.pressedButtons;
   }

   @Override
   protected void doInit() {
      this.subscribe(this.driveUnitConnectedInApplication);
      this.subscribe(this.driveUnitConnectedInBootloader);
      this.subscribe(this.battery1ConnectedInApplication);
      this.subscribe(this.battery1ConnectedInBootloader);
      this.subscribe(this.battery2ConnectedInApplication);
      this.subscribe(this.battery2ConnectedInBootloader);
      this.subscribe(this._maximumBatteriesAvailableAtSomePoint);
      this.subscribe(this.headUnitConnectedInApplication);
      this.subscribe(this.headUnitConnectedInBootloader);
      this.subscribe(this._headUnitAvailableAtSomePoint);
      this.subscribe(this.antiLockBrakeSystemConnectedInApplication);
      this.subscribe(this.antiLockBrakeSystemConnectedInBootloader);
      this.subscribe(this.connectModuleConnectedInApplication);
      this.subscribe(this.connectModuleConnectedInBootloader);
      this.subscribe(this._connectModuleAvailableAtSomePoint);
      this.subscribe(this.getConfigurationContainerDownloadsFinished());
      this.subscribe(this.getSoftwareUpdateStatus());
      this.subscribe(this.getRefreshSoftwareInstallationComponentInformationFinished());
      this.subscribe(this.getSoftwareUpdateDownloadsFinished());
      this.subscribe(this.getKeyExchangePending());
   }

   @Nullable
   @Override
   public Object readBootloaderState(@NotNull Continuation<? super Unit> $completion) {
      return Unit.INSTANCE;
   }

   @Nullable
   @Override
   public Object getPeripheralForButtonDevice(
      @NotNull ButtonDevice device, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Integer>> completion
   ) {
      Bes3BrcAdapterImpl.getPeripheralForButtonDevice$1 $continuation;
      label25: {
         if (completion instanceof Bes3BrcAdapterImpl.getPeripheralForButtonDevice$1) {
            $continuation = (Bes3BrcAdapterImpl.getPeripheralForButtonDevice$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label25;
            }
         }

         $continuation = new Bes3BrcAdapterImpl.getPeripheralForButtonDevice$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object rpcResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            CallableDataPoint peripheralForButtonDeviceDataPoint = this.messageBusWrapper.getBleCentralGetPeripheralForButtonDevice();
            ButtonDeviceEnumMessage buttonDeviceMessage = ButtonDeviceEnumMessage.newBuilder().setValue(ButtonConverter.INSTANCE.toMessageBus(device)).build();
            Intrinsics.checkNotNullExpressionValue(buttonDeviceMessage, "newBuilder().setValue(Bu\u2026ssageBus(device)).build()");
            $continuation.label = 1;
            rpcResult = this.callMessageBusRpc(peripheralForButtonDeviceDataPoint, buttonDeviceMessage, inForeground, $continuation);
            if (rpcResult == suspended) {
               return suspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            rpcResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)rpcResult).mapRight(lp$0 -> Bes3BrcAdapterImpl.getPeripheralForButtonDevice$lambda$0((com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifierNullable)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "callMessageBusRpc(messag\u2026pRight { it.value.value }");
      return result;
   }

   @NotNull
   public BikeStateImpl<UShort, Set<Precondition>> getSoftwareInstallationMissingPreconditions() {
      return this.softwareInstallationMissingPreconditions;
   }

   @NotNull
   public BikeStateImplSubscribable<DownloadStatusEnumMessage, DownloadStatus> getConfigurationContainerDownloadsFinished() {
      return this.configurationContainerDownloadsFinished;
   }

   @NotNull
   public BikeStateImplSubscribable<SoftwareUpdateStatus, Bes3BikeUpdateProgress> getSoftwareUpdateStatus() {
      return this.softwareUpdateStatus;
   }

   @NotNull
   public BikeStateImplSubscribable<RefreshSoftwareInstallationComponentInformationStatusEnumMessage, Boolean> getRefreshSoftwareInstallationComponentInformationFinished() {
      return this.refreshSoftwareInstallationComponentInformationFinished;
   }

   @NotNull
   @Override
   public BikeState<Integer> getAvailableConfigurationBackupSlots() {
      return this.availableConfigurationBackupSlots;
   }

   @NotNull
   public BikeStateImplSubscribable<?, DownloadStatus> getSoftwareUpdateDownloadsFinished() {
      return this.softwareUpdateDownloadsFinished;
   }

   @Nullable
   @Override
   public Object cancelSoftwareUpdateDownloads(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> $completion) {
      return this.callMessageBusRpc(
         (CallableDataPoint<Unit, Boolean>)this.messageBusWrapper.getCancelSoftwareUpdateDownloads(), Unit.INSTANCE, inForeground, $completion
      );
   }

   @Nullable
   @Override
   public Object cancelConfigurationContainerDownloads(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> $completion) {
      return this.callMessageBusRpc(
         (CallableDataPoint<Unit, Boolean>)this.messageBusWrapper.getCancelConfigurationContainerDownloads(), Unit.INSTANCE, inForeground, $completion
      );
   }

   @Nullable
   @Override
   public Object refreshSoftwareInstallationComponentInformation(boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> $completion) {
      return this.callMessageBusRpc(
         (CallableDataPoint<Unit, Boolean>)this.messageBusWrapper.getRefreshSoftwareInstallationComponentInformation(),
         Unit.INSTANCE,
         inForeground,
         $completion
      );
   }

   @Nullable
   @Override
   public Object downloadSoftwareUpdateManifest(
      @NotNull Resource manifest, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, DownloadRequestReturn>> completion
   ) {
      Bes3BrcAdapterImpl.downloadSoftwareUpdateManifest$1 $continuation;
      label33: {
         if (completion instanceof Bes3BrcAdapterImpl.downloadSoftwareUpdateManifest$1) {
            $continuation = (Bes3BrcAdapterImpl.downloadSoftwareUpdateManifest$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new Bes3BrcAdapterImpl.downloadSoftwareUpdateManifest$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object rpcResult;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Either $this$andThenKt$iv = StringPreconditions.INSTANCE.checkResourceName("mf").invoke(manifest.getId());
            if ($this$andThenKt$iv.isLeft()) {
               Either errorResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(errorResult, "{\n    this.coerceLeft()\n  }");
               return errorResult;
            }

            String id = (String)$this$andThenKt$iv.getRight();
            CallableDataPoint downloadSoftwareUpdateManifestDataPoint = this.messageBusWrapper.getDownloadSoftwareUpdateManifest();
            String35Message resourceIdMessage = String35Message.newBuilder().setValue(id).build();
            Intrinsics.checkNotNullExpressionValue(resourceIdMessage, "newBuilder().setValue(id).build()");
            $continuation.label = 1;
            rpcResult = this.callMessageBusRpc(downloadSoftwareUpdateManifestDataPoint, resourceIdMessage, inForeground, $continuation);
            if (rpcResult == suspended) {
               return suspended;
            }
            break;
         }
         case 1: {
            ResultKt.throwOnFailure($result);
            rpcResult = $result;
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)rpcResult).mapRight(lp$0 -> Bes3BrcAdapterImpl.downloadSoftwareUpdateManifest$lambda$2$lambda$1((com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumMessage)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "callMessageBusRpc(messag\u2026romMessageBus(it.value) }");
      return result;
   }

   @Nullable
   @Override
   public Object downloadConfigurationContainer(
      @NotNull Resource ccf, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, DownloadRequestReturn>> completion
   ) {
      Bes3BrcAdapterImpl.downloadConfigurationContainer$1 $continuation;
      label33: {
         if (completion instanceof Bes3BrcAdapterImpl.downloadConfigurationContainer$1) {
            $continuation = (Bes3BrcAdapterImpl.downloadConfigurationContainer$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label33;
            }
         }

         $continuation = new Bes3BrcAdapterImpl.downloadConfigurationContainer$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object rpcResult;
      switch ($continuation.label) {
         case 0: {
            ResultKt.throwOnFailure($result);
            Either $this$andThenKt$iv = StringPreconditions.INSTANCE.checkResourceName("ccf").invoke(ccf.getId());
            if ($this$andThenKt$iv.isLeft()) {
               Either errorResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(errorResult, "{\n    this.coerceLeft()\n  }");
               return errorResult;
            }

            String id = (String)$this$andThenKt$iv.getRight();
            CallableDataPoint downloadConfigurationContainerDataPoint = this.messageBusWrapper.getDownloadConfigurationContainer();
            String36Message resourceIdMessage = String36Message.newBuilder().setValue(id).build();
            Intrinsics.checkNotNullExpressionValue(resourceIdMessage, "newBuilder().setValue(id).build()");
            $continuation.label = 1;
            rpcResult = this.callMessageBusRpc(downloadConfigurationContainerDataPoint, resourceIdMessage, inForeground, $continuation);
            if (rpcResult == suspended) {
               return suspended;
            }
            break;
         }
         case 1: {
            ResultKt.throwOnFailure($result);
            rpcResult = $result;
            break;
         }
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)rpcResult).mapRight(lp$0 -> Bes3BrcAdapterImpl.downloadConfigurationContainer$lambda$4$lambda$3((com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumMessage)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "callMessageBusRpc(messag\u2026romMessageBus(it.value) }");
      return result;
   }

   @Nullable
   @Override
   public Object installSoftwareUpdate(
      boolean forceInstall, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, InstallSoftwareUpdateReturn>> completion
   ) {
      Bes3BrcAdapterImpl.installSoftwareUpdate$1 $continuation;
      label30: {
         if (completion instanceof Bes3BrcAdapterImpl.installSoftwareUpdate$1) {
            $continuation = (Bes3BrcAdapterImpl.installSoftwareUpdate$1)completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label30;
            }
         }

         $continuation = new Bes3BrcAdapterImpl.installSoftwareUpdate$1(this, completion);
      }

      Object $result = $continuation.result;
      Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object rpcResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            CallableDataPoint installSoftwareUpdateDataPoint = this.messageBusWrapper.getInstallSoftwareUpdate();
            InstallSoftwareUpdateParameters installParameters = InstallSoftwareUpdateParameters.newBuilder().setForceInstallation(forceInstall).build();
            Intrinsics.checkNotNullExpressionValue(installParameters, "newBuilder().setForceIns\u2026ion(forceInstall).build()");
            $continuation.label = 1;
            rpcResult = this.callMessageBusRpc(installSoftwareUpdateDataPoint, installParameters, inForeground, $continuation);
            if (rpcResult == suspended) {
               return suspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            rpcResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either result = ((Either)rpcResult).mapRight(lp$0 -> Bes3BrcAdapterImpl.installSoftwareUpdate$lambda$5((com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateReturnEnumMessage)lp$0));
      Intrinsics.checkNotNullExpressionValue(result, "callMessageBusRpc(messag\u2026romMessageBus(it.value) }");
      return result;
   }

   @Nullable
   @Override
   public Object overwriteSoftwareUpdateFinalizeBehaviour(
      int delay, @NotNull SoftwareUpdateFinalAction finalAction, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> $completion
   ) {
      CallableDataPoint overwriteFinalizeBehaviourDataPoint = this.messageBusWrapper.getOverwriteSoftwareUpdateFinalizeBehaviour();
      OverwriteSoftwareUpdateFinalizeBehaviourParameters finalizeBehaviourParameters = OverwriteSoftwareUpdateFinalizeBehaviourParameters.newBuilder()
         .setDelay(delay)
         .setFinalAction(SoftwareUpdateFinalActionConverter.INSTANCE.toMessageBus(finalAction))
         .build();
      Intrinsics.checkNotNullExpressionValue(finalizeBehaviourParameters, "newBuilder()\n        .se\u2026Action))\n        .build()");
      return this.callMessageBusRpc(overwriteFinalizeBehaviourDataPoint, finalizeBehaviourParameters, inForeground, $completion);
   }

   @Nullable
   @Override
   public Object storeConfigurationBackupRecord(
      int slot, @NotNull byte[] content, boolean inForeground, @NotNull Continuation<? super Either<ErrorResult, Boolean>> $completion
   ) {
      CallableDataPoint storeBackupRecordDataPoint = this.messageBusWrapper.getStoreConfigurationBackupRecord();
      StoreConfigurationBackupRecordParameters backupRecordParameters = StoreConfigurationBackupRecordParameters.newBuilder()
         .setSlot(slot)
         .setRecord(ConfigurationBackupRecord.newBuilder().setValue(ByteString.copyFrom(content)))
         .build();
      Intrinsics.checkNotNullExpressionValue(backupRecordParameters, "newBuilder()\n      .setS\u2026content)))\n      .build()");
      return this.callMessageBusRpc(storeBackupRecordDataPoint, backupRecordParameters, inForeground, $completion);
   }

   @NotNull
   @Override
   public BikeState<String> getLanguage() {
      return this.language;
   }

   @NotNull
   @Override
   public BikeState<TimeFormat> getTimeFormat() {
      return this.timeFormat;
   }

   @NotNull
   @Override
   public BikeState<UnitSystem> getUnits() {
      return this.units;
   }

   @NotNull
   public BikeStateImplSubscribable<Boolean, Boolean> getKeyExchangePending() {
      return this.keyExchangePending;
   }

   private static final Integer getPeripheralForButtonDevice$lambda$0(BleCentralPeripheralIdentifierNullable it) {
      return it.getValue().getValue();
   }

   private static final DownloadRequestReturn downloadSoftwareUpdateManifest$lambda$2$lambda$1(DownloadRequestReturnEnumMessage it) {
      DownloadRequestReturnConverter converter = DownloadRequestReturnConverter.INSTANCE;
      DownloadRequestReturnEnum downloadRequestReturnValue = it.getValue();
      Intrinsics.checkNotNullExpressionValue(downloadRequestReturnValue, "it.value");
      return converter.fromMessageBus(downloadRequestReturnValue);
   }

   private static final DownloadRequestReturn downloadConfigurationContainer$lambda$4$lambda$3(DownloadRequestReturnEnumMessage it) {
      DownloadRequestReturnConverter converter = DownloadRequestReturnConverter.INSTANCE;
      DownloadRequestReturnEnum downloadRequestReturnValue = it.getValue();
      Intrinsics.checkNotNullExpressionValue(downloadRequestReturnValue, "it.value");
      return converter.fromMessageBus(downloadRequestReturnValue);
   }

   private static final InstallSoftwareUpdateReturn installSoftwareUpdate$lambda$5(InstallSoftwareUpdateReturnEnumMessage it) {
      InstallSoftwareUpdateReturnConverter converter = InstallSoftwareUpdateReturnConverter.INSTANCE;
      InstallSoftwareUpdateReturnEnum installSoftwareUpdateReturnValue = it.getValue();
      Intrinsics.checkNotNullExpressionValue(installSoftwareUpdateReturnValue, "it.value");
      return converter.fromMessageBus(installSoftwareUpdateReturnValue);
   }

   static {
      MainUseCase[] mainUseCases = new MainUseCase[]{MainUseCase.PRODUCTION, MainUseCase.DIAGNOSIS, MainUseCase.LOAD_CONFIGURATION_FROM_BIKE};
      forBikeFlashing = SetsKt.setOf(mainUseCases);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes3/bike/Bes3BrcAdapterImpl$Companion;",
            "",
            "()V",
            "forBikeFlashing",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
            "eds-adapter-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class _connectModuleAvailableAtSomePoint$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl._connectModuleAvailableAtSomePoint$1 INSTANCE = new Bes3BrcAdapterImpl._connectModuleAvailableAtSomePoint$1();

      _connectModuleAvailableAtSomePoint$1() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class _connectModuleAvailableAtSomePoint$2 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl._connectModuleAvailableAtSomePoint$2 INSTANCE = new Bes3BrcAdapterImpl._connectModuleAvailableAtSomePoint$2();

      _connectModuleAvailableAtSomePoint$2() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class _headUnitAvailableAtSomePoint$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl._headUnitAvailableAtSomePoint$1 INSTANCE = new Bes3BrcAdapterImpl._headUnitAvailableAtSomePoint$1();

      _headUnitAvailableAtSomePoint$1() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class _headUnitAvailableAtSomePoint$2 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl._headUnitAvailableAtSomePoint$2 INSTANCE = new Bes3BrcAdapterImpl._headUnitAvailableAtSomePoint$2();

      _headUnitAvailableAtSomePoint$2() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "Lkotlin/UByte;", "it", "", "invoke-Wa3L5BU", "(I)B"}
   )
   static final class _maximumBatteriesAvailableAtSomePoint$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl._maximumBatteriesAvailableAtSomePoint$1 INSTANCE = new Bes3BrcAdapterImpl._maximumBatteriesAvailableAtSomePoint$1();

      _maximumBatteriesAvailableAtSomePoint$1() {
         super(1);
      }

      public final byte invoke$Wa3L5BU(int it) {
         return KotlinBruecke.UByte_constructor$impl((byte)it);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return kotlinbruecke.KotlinBruecke.UByte_box$impl(this.invoke$Wa3L5BU(((java.lang.Number)p1).intValue()));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UByte;", "invoke-7apg3OU", "(B)Ljava/lang/Integer;"}
   )
   static final class _maximumBatteriesAvailableAtSomePoint$2 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl._maximumBatteriesAvailableAtSomePoint$2 INSTANCE = new Bes3BrcAdapterImpl._maximumBatteriesAvailableAtSomePoint$2();

      _maximumBatteriesAvailableAtSomePoint$2() {
         super(1);
      }

      @Nullable
      public final Integer invoke$7apg3OU(byte it) {
         return it & 0xFF;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke$7apg3OU(kotlinbruecke.KotlinBruecke.UByte_unbox$impl(((kotlin.UByte)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class antiLockBrakeSystemConnectedInApplication$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.antiLockBrakeSystemConnectedInApplication$1 INSTANCE = new Bes3BrcAdapterImpl.antiLockBrakeSystemConnectedInApplication$1();

      antiLockBrakeSystemConnectedInApplication$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class antiLockBrakeSystemConnectedInBootloader$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.antiLockBrakeSystemConnectedInBootloader$1 INSTANCE = new Bes3BrcAdapterImpl.antiLockBrakeSystemConnectedInBootloader$1();

      antiLockBrakeSystemConnectedInBootloader$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;", "it", "invoke"}
   )
   static final class antiLockBrakeSystemUdsIdentificationData$1
      extends Lambda<UdsIdentificationData>
      implements Function1<UdsIdentificationData, UdsIdentificationData> {
      public static final Bes3BrcAdapterImpl.antiLockBrakeSystemUdsIdentificationData$1 INSTANCE = new Bes3BrcAdapterImpl.antiLockBrakeSystemUdsIdentificationData$1();

      antiLockBrakeSystemUdsIdentificationData$1() {
         super(1);
      }

      @Nullable
      public final UdsIdentificationData invoke(@NotNull UdsIdentificationData it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {"<anonymous>", "", "it", "Lkotlin/UByte;", "invoke-7apg3OU", "(B)Ljava/lang/Integer;"}
   )
   static final class availableConfigurationBackupSlots$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.availableConfigurationBackupSlots$1 INSTANCE = new Bes3BrcAdapterImpl.availableConfigurationBackupSlots$1();

      availableConfigurationBackupSlots$1() {
         super(1);
      }

      @Nullable
      public final Integer invoke$7apg3OU(byte it) {
         return it & 0xFF;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke$7apg3OU(kotlinbruecke.KotlinBruecke.UByte_unbox$impl(((kotlin.UByte)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class battery1ConnectedInApplication$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.battery1ConnectedInApplication$1 INSTANCE = new Bes3BrcAdapterImpl.battery1ConnectedInApplication$1();

      battery1ConnectedInApplication$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class battery1ConnectedInBootloader$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.battery1ConnectedInBootloader$1 INSTANCE = new Bes3BrcAdapterImpl.battery1ConnectedInBootloader$1();

      battery1ConnectedInBootloader$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;", "it", "invoke"}
   )
   static final class battery1UdsIdentificationData$1 extends Lambda<UdsIdentificationData> implements Function1<UdsIdentificationData, UdsIdentificationData> {
      public static final Bes3BrcAdapterImpl.battery1UdsIdentificationData$1 INSTANCE = new Bes3BrcAdapterImpl.battery1UdsIdentificationData$1();

      battery1UdsIdentificationData$1() {
         super(1);
      }

      @Nullable
      public final UdsIdentificationData invoke(@NotNull UdsIdentificationData it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class battery2ConnectedInApplication$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.battery2ConnectedInApplication$1 INSTANCE = new Bes3BrcAdapterImpl.battery2ConnectedInApplication$1();

      battery2ConnectedInApplication$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class battery2ConnectedInBootloader$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.battery2ConnectedInBootloader$1 INSTANCE = new Bes3BrcAdapterImpl.battery2ConnectedInBootloader$1();

      battery2ConnectedInBootloader$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;", "it", "invoke"}
   )
   static final class battery2UdsIdentificationData$1 extends Lambda<UdsIdentificationData> implements Function1<UdsIdentificationData, UdsIdentificationData> {
      public static final Bes3BrcAdapterImpl.battery2UdsIdentificationData$1 INSTANCE = new Bes3BrcAdapterImpl.battery2UdsIdentificationData$1();

      battery2UdsIdentificationData$1() {
         super(1);
      }

      @Nullable
      public final UdsIdentificationData invoke(@NotNull UdsIdentificationData it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadStatus;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/DownloadStatusEnumMessage;",
            "invoke"
      }
   )
   static final class configurationContainerDownloadsFinished$1 extends Lambda<DownloadStatus> implements Function1<DownloadStatusEnumMessage, DownloadStatus> {
      public static final Bes3BrcAdapterImpl.configurationContainerDownloadsFinished$1 INSTANCE = new Bes3BrcAdapterImpl.configurationContainerDownloadsFinished$1();

      configurationContainerDownloadsFinished$1() {
         super(1);
      }

      @Nullable
      public final DownloadStatus invoke(@NotNull DownloadStatusEnumMessage it) {
         Intrinsics.checkNotNullParameter(it, "it");
         DownloadStatusConverter converter = DownloadStatusConverter.INSTANCE;
         DownloadStatusEnum downloadStatusValue = it.getValue();
         Intrinsics.checkNotNullExpressionValue(downloadStatusValue, "it.value");
         return converter.fromMessageBus(downloadStatusValue);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class connectModuleConnectedInApplication$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.connectModuleConnectedInApplication$1 INSTANCE = new Bes3BrcAdapterImpl.connectModuleConnectedInApplication$1();

      connectModuleConnectedInApplication$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class connectModuleConnectedInBootloader$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.connectModuleConnectedInBootloader$1 INSTANCE = new Bes3BrcAdapterImpl.connectModuleConnectedInBootloader$1();

      connectModuleConnectedInBootloader$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;", "it", "invoke"}
   )
   static final class connectModuleUdsIdentificationData$1
      extends Lambda<UdsIdentificationData>
      implements Function1<UdsIdentificationData, UdsIdentificationData> {
      public static final Bes3BrcAdapterImpl.connectModuleUdsIdentificationData$1 INSTANCE = new Bes3BrcAdapterImpl.connectModuleUdsIdentificationData$1();

      connectModuleUdsIdentificationData$1() {
         super(1);
      }

      @Nullable
      public final UdsIdentificationData invoke(@NotNull UdsIdentificationData it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it;
      }
   }

   @DebugMetadata(
      f = "Bes3BrcAdapterImpl.kt",
      l = 232,
      i = {},
      s = {},
      n = {},
      m = "downloadConfigurationContainer",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BrcAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class downloadConfigurationContainer$1 extends ContinuationImpl {
      Object result;
      final Bes3BrcAdapterImpl this$0;
      int label;

      downloadConfigurationContainer$1(Bes3BrcAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.downloadConfigurationContainer(null, false, this);
      }
   }

   @DebugMetadata(
      f = "Bes3BrcAdapterImpl.kt",
      l = 223,
      i = {},
      s = {},
      n = {},
      m = "downloadSoftwareUpdateManifest",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BrcAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class downloadSoftwareUpdateManifest$1 extends ContinuationImpl {
      Object result;
      final Bes3BrcAdapterImpl this$0;
      int label;

      downloadSoftwareUpdateManifest$1(Bes3BrcAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.downloadSoftwareUpdateManifest(null, false, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class driveUnitConnectedInApplication$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.driveUnitConnectedInApplication$1 INSTANCE = new Bes3BrcAdapterImpl.driveUnitConnectedInApplication$1();

      driveUnitConnectedInApplication$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class driveUnitConnectedInBootloader$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.driveUnitConnectedInBootloader$1 INSTANCE = new Bes3BrcAdapterImpl.driveUnitConnectedInBootloader$1();

      driveUnitConnectedInBootloader$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;", "it", "invoke"}
   )
   static final class driveUnitUdsIdentificationData$1 extends Lambda<UdsIdentificationData> implements Function1<UdsIdentificationData, UdsIdentificationData> {
      public static final Bes3BrcAdapterImpl.driveUnitUdsIdentificationData$1 INSTANCE = new Bes3BrcAdapterImpl.driveUnitUdsIdentificationData$1();

      driveUnitUdsIdentificationData$1() {
         super(1);
      }

      @Nullable
      public final UdsIdentificationData invoke(@NotNull UdsIdentificationData it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it;
      }
   }

   @DebugMetadata(
      f = "Bes3BrcAdapterImpl.kt",
      l = 173,
      i = {},
      s = {},
      n = {},
      m = "getPeripheralForButtonDevice",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BrcAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class getPeripheralForButtonDevice$1 extends ContinuationImpl {
      Object result;
      final Bes3BrcAdapterImpl this$0;
      int label;

      getPeripheralForButtonDevice$1(Bes3BrcAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.getPeripheralForButtonDevice(null, false, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class headUnitConnectedInApplication$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.headUnitConnectedInApplication$1 INSTANCE = new Bes3BrcAdapterImpl.headUnitConnectedInApplication$1();

      headUnitConnectedInApplication$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class headUnitConnectedInBootloader$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.headUnitConnectedInBootloader$1 INSTANCE = new Bes3BrcAdapterImpl.headUnitConnectedInBootloader$1();

      headUnitConnectedInBootloader$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;", "it", "invoke"}
   )
   static final class headUnitUdsIdentificationData$1 extends Lambda<UdsIdentificationData> implements Function1<UdsIdentificationData, UdsIdentificationData> {
      public static final Bes3BrcAdapterImpl.headUnitUdsIdentificationData$1 INSTANCE = new Bes3BrcAdapterImpl.headUnitUdsIdentificationData$1();

      headUnitUdsIdentificationData$1() {
         super(1);
      }

      @Nullable
      public final UdsIdentificationData invoke(@NotNull UdsIdentificationData it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it;
      }
   }

   @DebugMetadata(
      f = "Bes3BrcAdapterImpl.kt",
      l = 240,
      i = {},
      s = {},
      n = {},
      m = "installSoftwareUpdate",
      c = "com.bosch.ebike.diagnostic.adapter.bes3.bike.Bes3BrcAdapterImpl"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class installSoftwareUpdate$1 extends ContinuationImpl {
      Object result;
      final Bes3BrcAdapterImpl this$0;
      int label;

      installSoftwareUpdate$1(Bes3BrcAdapterImpl this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.installSoftwareUpdate(false, false, this);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class keyExchangePending$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.keyExchangePending$1 INSTANCE = new Bes3BrcAdapterImpl.keyExchangePending$1();

      keyExchangePending$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/bes3/messagebus/Language;", "invoke"}
   )
   static final class language$1 extends Lambda<String> implements Function1<Language, String> {
      public static final Bes3BrcAdapterImpl.language$1 INSTANCE = new Bes3BrcAdapterImpl.language$1();

      language$1() {
         super(1);
      }

      @Nullable
      public final String invoke(@NotNull Language it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Button;",
            "buttons",
            "Lcom/bosch/ebike/bes3/messagebus/ListOfButtons;",
            "invoke"
      }
   )
   static final class pressedButtons$1 extends Lambda<List<? extends Button>> implements Function1<ListOfButtons, List<? extends Button>> {
      public static final Bes3BrcAdapterImpl.pressedButtons$1 INSTANCE = new Bes3BrcAdapterImpl.pressedButtons$1();

      pressedButtons$1() {
         super(1);
      }

      @Nullable
      public final List<Button> invoke(@NotNull ListOfButtons buttons) {
         Intrinsics.checkNotNullParameter(buttons, "buttons");
         ButtonConverter converter = ButtonConverter.INSTANCE;
         List buttonValues = buttons.getValueList();
         Intrinsics.checkNotNullExpressionValue(buttonValues, "buttons.valueList");
         return converter.fromMessageBus(buttonValues);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/RefreshSoftwareInstallationComponentInformationStatusEnumMessage;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/RefreshSoftwareInstallationComponentInformationStatusEnumMessage;)Ljava/lang/Boolean;"
      }
   )
   static final class refreshSoftwareInstallationComponentInformationFinished$1
      extends Lambda<Boolean>
      implements Function1<RefreshSoftwareInstallationComponentInformationStatusEnumMessage, Boolean> {
      public static final Bes3BrcAdapterImpl.refreshSoftwareInstallationComponentInformationFinished$1 INSTANCE = new Bes3BrcAdapterImpl.refreshSoftwareInstallationComponentInformationFinished$1();

      refreshSoftwareInstallationComponentInformationFinished$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(@NotNull RefreshSoftwareInstallationComponentInformationStatusEnumMessage it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getValue() == RefreshSoftwareInstallationComponentInformationStatusEnum.REFRESH_COMPONENT_INFO_FINISHED;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/Precondition;",
            "register",
            "Lkotlin/UShort;",
            "invoke-xj2QHRw",
            "(S)Ljava/util/Set;"
      }
   )
   static final class softwareInstallationMissingPreconditions$1
      extends Lambda
      implements Function1 {
      public static final Bes3BrcAdapterImpl.softwareInstallationMissingPreconditions$1 INSTANCE = new Bes3BrcAdapterImpl.softwareInstallationMissingPreconditions$1();

      softwareInstallationMissingPreconditions$1() {
         super(1);
      }

      @Nullable
      public final Set<Precondition> invoke$xj2QHRw(short register) {
         return PreconditionsConverter.INSTANCE.fromMessageBusToMissingPreconditions$xj2QHRw(register);
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke$xj2QHRw(kotlinbruecke.KotlinBruecke.UShort_unbox$impl(((kotlin.UShort)p1)));
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/DownloadStatus;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/DownloadStatusEnumMessage;",
            "invoke"
      }
   )
   static final class softwareUpdateDownloadsFinished$1 extends Lambda<DownloadStatus> implements Function1<DownloadStatusEnumMessage, DownloadStatus> {
      public static final Bes3BrcAdapterImpl.softwareUpdateDownloadsFinished$1 INSTANCE = new Bes3BrcAdapterImpl.softwareUpdateDownloadsFinished$1();

      softwareUpdateDownloadsFinished$1() {
         super(1);
      }

      @Nullable
      public final DownloadStatus invoke(@NotNull DownloadStatusEnumMessage it) {
         Intrinsics.checkNotNullParameter(it, "it");
         DownloadStatusConverter converter = DownloadStatusConverter.INSTANCE;
         DownloadStatusEnum downloadStatusValue = it.getValue();
         Intrinsics.checkNotNullExpressionValue(downloadStatusValue, "it.value");
         return converter.fromMessageBus(downloadStatusValue);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n\u00a2\u0006\u0004\b\u0003\u0010\u0004",
      d2 = {"<anonymous>", "", "it", "invoke", "(Z)Ljava/lang/Boolean;"}
   )
   static final class systemLockFeatureEnabled$1 extends Lambda implements Function1 {
      public static final Bes3BrcAdapterImpl.systemLockFeatureEnabled$1 INSTANCE = new Bes3BrcAdapterImpl.systemLockFeatureEnabled$1();

      systemLockFeatureEnabled$1() {
         super(1);
      }

      @Nullable
      public final Boolean invoke(boolean it) {
         return it;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Bridge-Methode
      public java.lang.Object invoke(java.lang.Object p1) {
         return this.invoke(((java.lang.Boolean)p1).booleanValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/TimeFormat;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumMessage;",
            "invoke"
      }
   )
   static final class timeFormat$1 extends Lambda<TimeFormat> implements Function1<TimeFormatEnumMessage, TimeFormat> {
      public static final Bes3BrcAdapterImpl.timeFormat$1 INSTANCE = new Bes3BrcAdapterImpl.timeFormat$1();

      timeFormat$1() {
         super(1);
      }

      @Nullable
      public final TimeFormat invoke(@NotNull TimeFormatEnumMessage it) {
         Intrinsics.checkNotNullParameter(it, "it");
         TimeFormatConverter converter = TimeFormatConverter.INSTANCE;
         TimeFormatEnum timeFormatValue = it.getValue();
         Intrinsics.checkNotNullExpressionValue(timeFormatValue, "it.value");
         return converter.fromMessageBus(timeFormatValue);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/UnitEnumMessage;",
            "invoke"
      }
   )
   static final class units$1 extends Lambda<UnitSystem> implements Function1<UnitEnumMessage, UnitSystem> {
      public static final Bes3BrcAdapterImpl.units$1 INSTANCE = new Bes3BrcAdapterImpl.units$1();

      units$1() {
         super(1);
      }

      @Nullable
      public final UnitSystem invoke(@NotNull UnitEnumMessage it) {
         Intrinsics.checkNotNullParameter(it, "it");
         UnitSystemConverter converter = UnitSystemConverter.INSTANCE;
         UnitEnum unitValue = it.getValue();
         Intrinsics.checkNotNullExpressionValue(unitValue, "it.value");
         return converter.fromMessageBus(unitValue);
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class softwareUpdateStatus$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      softwareUpdateStatus$1(java.lang.Object receiver$0) {
         super(1, receiver$0, com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.SoftwareUpdateStatusConverter.class, "fromMessageBus", "fromMessageBus(Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateStatus;)Lcom/bosch/ebike/diagnostic/service/bes3/bike/data/bikeupdate/Bes3BikeUpdateProgress;", 0);
      }
      public final com.bosch.ebike.diagnostic.service.bes3.bike.data.bikeupdate.Bes3BikeUpdateProgress invoke(com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return ((com.bosch.ebike.diagnostic.adapter.bes3.bike.converter.SoftwareUpdateStatusConverter)this.receiver).fromMessageBus(p0);
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus)p0));
      }
   }
}
