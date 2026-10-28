package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.ArrayOf8Uint32;
import com.bosch.ebike.bes3.messagebus.BleBatteryServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleBoschDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralBookmarkParameter;
import com.bosch.ebike.bes3.messagebus.BleCentralDatabase;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralBatteryServiceChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConfigurationDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralConnectionDataNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifier;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralIdentifierNullable;
import com.bosch.ebike.bes3.messagebus.BleCentralPeripheralRssiChanged;
import com.bosch.ebike.bes3.messagebus.BleCentralScanFilters;
import com.bosch.ebike.bes3.messagebus.BleCentralScanResult;
import com.bosch.ebike.bes3.messagebus.BleDeviceInformationServiceNullable;
import com.bosch.ebike.bes3.messagebus.BootloaderErrorStates;
import com.bosch.ebike.bes3.messagebus.BrightnessConfiguration;
import com.bosch.ebike.bes3.messagebus.ButtonDeviceEnumMessage;
import com.bosch.ebike.bes3.messagebus.ButtonEvent;
import com.bosch.ebike.bes3.messagebus.CertificateNullable;
import com.bosch.ebike.bes3.messagebus.ConfigurationBackupRecordNullable;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.DeviceInformationNullable;
import com.bosch.ebike.bes3.messagebus.DownloadRequestReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.DownloadStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.EShiftAvailable;
import com.bosch.ebike.bes3.messagebus.EShiftAvailableAtSomePoint;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.InstallConfigurationContainersReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateParameters;
import com.bosch.ebike.bes3.messagebus.InstallSoftwareUpdateReturnEnumMessage;
import com.bosch.ebike.bes3.messagebus.Language;
import com.bosch.ebike.bes3.messagebus.LcdTestModeEnumMessage;
import com.bosch.ebike.bes3.messagebus.ListOfButtons;
import com.bosch.ebike.bes3.messagebus.MacAddress;
import com.bosch.ebike.bes3.messagebus.OverwriteSoftwareUpdateFinalizeBehaviourParameters;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.ProductionLine;
import com.bosch.ebike.bes3.messagebus.ProductionPlantCode;
import com.bosch.ebike.bes3.messagebus.RefreshSoftwareInstallationComponentInformationStatusEnumMessage;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.RemoteControlFeaturePropertiesRelease4;
import com.bosch.ebike.bes3.messagebus.RemoteControlStaticFeatureProperties;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.ServiceDue;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateAvailableForInstallationEnumMessage;
import com.bosch.ebike.bes3.messagebus.SoftwareUpdateStatus;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.StoreConfigurationBackupRecordParameters;
import com.bosch.ebike.bes3.messagebus.String35Message;
import com.bosch.ebike.bes3.messagebus.String35NullableMessage;
import com.bosch.ebike.bes3.messagebus.String36Message;
import com.bosch.ebike.bes3.messagebus.TimeFormatEnumMessage;
import com.bosch.ebike.bes3.messagebus.TimeZone;
import com.bosch.ebike.bes3.messagebus.Timestamp;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor1000Message;
import com.bosch.ebike.bes3.messagebus.Uint32NormFactor1000Message;
import com.bosch.ebike.bes3.messagebus.UnitEnumMessage;
import com.bosch.ebike.bes3.messagebus.UuidNullable;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.messagebus.ArgumentLessCallableDataPoint;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
import com.bosch.ebike.messagebus.SubscribableDataPoint;
import com.bosch.ebike.messagebus.MessageBus.RemoteControl;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import kotlinx.coroutines.FlowPreview;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00fe\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00d6\u00022\u00020\u0001:\u0002\u00d6\u0002B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\rR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\rR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\rR\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0017R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020+0*X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u0002000/X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u00102R \u00103\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020;0:X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020?0/X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u00102R \u0010A\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020;04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u00108R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020E0/X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bF\u00102R\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bI\u0010\rR \u0010J\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020;04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u00108R \u0010L\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020;04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bM\u00108R \u0010N\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020;04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bO\u00108R\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0017R \u0010R\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020S04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u00108R \u0010U\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020V04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bW\u00108R \u0010X\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020Y04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u00108R \u0010[\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\\04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u00108R \u0010^\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020_04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b`\u00108R \u0010a\u001a\u000e\u0012\u0004\u0012\u00020b\u0012\u0004\u0012\u00020604X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bc\u00108R\u001a\u0010d\u001a\b\u0012\u0004\u0012\u00020e0/X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bf\u00102R\u001a\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000f0hX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bi\u0010jR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u00020l0hX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bm\u0010jR\u001a\u0010n\u001a\b\u0012\u0004\u0012\u00020o0/X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bp\u00102R\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020\u000f0hX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\br\u0010jR \u0010s\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020;04X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bt\u00108R\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020v0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bw\u0010\rR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u000f0hX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\by\u0010jR\u001d\u0010z\u001a\b\u0012\u0004\u0012\u00020\u001b0/X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b{\u00102R\u001d\u0010|\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b}\u0010\u0017R\u001a\u0010~\u001a\b\u0012\u0004\u0012\u00020\u000f0hX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010jR\u001d\u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\rR\u001d\u0010\u0083\u0001\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0017R\u001d\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0087\u00010/X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u00102R\u001c\u0010\u0089\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0*X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010-R\u001d\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010*X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010-R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0:X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010=R\u001c\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0:X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010=R\u001c\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0093\u0001\u0010\rR\u001d\u0010\u0094\u0001\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0096\u0001\u0010\rR\u001c\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0098\u0001\u0010\rR\u001c\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009a\u0001\u0010jR\u001c\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009c\u0001\u0010\rR\u001c\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010\u0017R\u001d\u0010\u009f\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a0\u00010\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a1\u0001\u0010\u0017R(\u0010\u00a2\u0001\u001a\u0013\u0012\u000e\u0012\f\u0012\u0007\u0012\u0005\u0018\u00010\u00a5\u00010\u00a4\u00010\u00a3\u0001X\u0096\u0004\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00a6\u0001\u0010\u00a7\u0001R\u0016\u0010\u0006\u001a\u00020\u0007X\u0084\u0004\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00a8\u0001\u0010\u00a9\u0001R$\u0010\u00aa\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00ab\u0001\u0012\u0005\u0012\u00030\u00ac\u000104X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u00108R$\u0010\u00ae\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00af\u0001\u0012\u0005\u0012\u00030\u00ac\u000104X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b0\u0001\u00108R\u001c\u0010\u00b1\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b2\u0001\u0010\rR\u001c\u0010\u00b3\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b4\u0001\u0010\rR\u001c\u0010\u00b5\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b6\u0001\u0010\u0017R\u001d\u0010\u00b7\u0001\u001a\t\u0012\u0005\u0012\u00030\u00b8\u00010\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b9\u0001\u0010\rR\u001d\u0010\u00ba\u0001\u001a\t\u0012\u0005\u0012\u00030\u00bb\u00010hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bc\u0001\u0010jR\u001c\u0010\u00bd\u0001\u001a\b\u0012\u0004\u0012\u00020;0:X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00be\u0001\u0010=R$\u0010\u00bf\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00c0\u0001\u0012\u0005\u0012\u00030\u00c1\u000104X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c2\u0001\u00108R$\u0010\u00c3\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00c0\u0001\u0012\u0005\u0012\u00030\u00c1\u000104X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c4\u0001\u00108R$\u0010\u00c5\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00c0\u0001\u0012\u0005\u0012\u00030\u00c1\u000104X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c6\u0001\u00108R$\u0010\u00c7\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00c0\u0001\u0012\u0005\u0012\u00030\u00c1\u000104X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c8\u0001\u00108R\u001d\u0010\u00c9\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ca\u00010\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cb\u0001\u0010\u0017R\u001d\u0010\u00cc\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ca\u00010\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cd\u0001\u0010\u0017R\u001c\u0010\u00ce\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cf\u0001\u0010\rR\u001c\u0010\u00d0\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d1\u0001\u0010jR\u001c\u0010\u00d2\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d3\u0001\u0010\rR\u001c\u0010\u00d4\u0001\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d5\u0001\u0010\u0017R\u001d\u0010\u00d6\u0001\u001a\t\u0012\u0005\u0012\u00030\u00d7\u00010:X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d8\u0001\u0010=R$\u0010\u00d9\u0001\u001a\u0010\u0012\u0005\u0012\u00030\u00da\u0001\u0012\u0005\u0012\u00030\u00db\u000104X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00dc\u0001\u00108R\u001d\u0010\u00dd\u0001\u001a\t\u0012\u0005\u0012\u00030\u00de\u00010\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00df\u0001\u0010\u0017R\u001c\u0010\u00e0\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e0\u0001\u0010\u0017R\u001c\u0010\u00e1\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e2\u0001\u0010\rR\u001d\u0010\u00e3\u0001\u001a\t\u0012\u0005\u0012\u00030\u00e4\u00010hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e5\u0001\u0010jR \u0010\u00e6\u0001\u001a\t\u0012\u0005\u0012\u00030\u00e7\u00010\u0014X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e8\u0001\u0010\u0017R\u001d\u0010\u00e9\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ea\u00010*X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00eb\u0001\u0010-R\u001d\u0010\u00ec\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ed\u00010hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ee\u0001\u0010jR\u001d\u0010\u00ef\u0001\u001a\t\u0012\u0005\u0012\u00030\u00f0\u00010*X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00f1\u0001\u0010-R\u001c\u0010\u00f2\u0001\u001a\b\u0012\u0004\u0012\u00020\u000f0*X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00f3\u0001\u0010-R&\u0010\u00f4\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001b\u0012\u0005\u0012\u00030\u00f5\u000104X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00f6\u0001\u00108R\u001d\u0010\u00f7\u0001\u001a\t\u0012\u0005\u0012\u00030\u00f8\u00010\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00f9\u0001\u0010\rR\u001d\u0010\u00fa\u0001\u001a\t\u0012\u0005\u0012\u00030\u00fb\u00010\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00fc\u0001\u0010\u0017R\u001f\u0010\u00fd\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0hX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00fe\u0001\u0010jR#\u0010\u00ff\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0080\u0002\u0012\u0004\u0012\u00020\u000f04X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0081\u0002\u00108R\u001d\u0010\u0082\u0002\u001a\t\u0012\u0005\u0012\u00030\u0083\u00020\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0084\u0002\u0010\u0017R\u001d\u0010\u0085\u0002\u001a\t\u0012\u0005\u0012\u00030\u0086\u00020\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0087\u0002\u0010\u0017R\u001d\u0010\u0088\u0002\u001a\t\u0012\u0005\u0012\u00030\u0089\u00020\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008a\u0002\u0010\u0017R\u001d\u0010\u008b\u0002\u001a\t\u0012\u0005\u0012\u00030\u008c\u00020\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008d\u0002\u0010\u0017R\u001d\u0010\u008e\u0002\u001a\t\u0012\u0005\u0012\u00030\u008f\u00020\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0090\u0002\u0010\u0017R\u001d\u0010\u0091\u0002\u001a\t\u0012\u0005\u0012\u00030\u0092\u00020\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0093\u0002\u0010\u0017R\u001c\u0010\u0094\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0:X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0095\u0002\u0010=R\u001d\u0010\u0096\u0002\u001a\t\u0012\u0005\u0012\u00030\u0097\u00020\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0098\u0002\u0010\rR\u001d\u0010\u0099\u0002\u001a\t\u0012\u0005\u0012\u00030\u009a\u00020\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009b\u0002\u0010\rR\u001d\u0010\u009c\u0002\u001a\t\u0012\u0005\u0012\u00030\u009d\u00020\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009e\u0002\u0010\rR\u001d\u0010\u009f\u0002\u001a\t\u0012\u0005\u0012\u00030\u00a0\u00020\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a1\u0002\u0010\rR\u001d\u0010\u00a2\u0002\u001a\t\u0012\u0005\u0012\u00030\u00a3\u00020\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a4\u0002\u0010\rR\u001d\u0010\u00a5\u0002\u001a\t\u0012\u0005\u0012\u00030\u00a6\u00020\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a7\u0002\u0010\u0017R\u001d\u0010\u00a8\u0002\u001a\t\u0012\u0005\u0012\u00030\u00a9\u00020\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00aa\u0002\u0010\u0017R\u001d\u0010\u00ab\u0002\u001a\t\u0012\u0005\u0012\u00030\u00ac\u00020hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0002\u0010jR\u0013\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00ae\u0002\u0010\u00af\u0002R\u001c\u0010\u00b0\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b1\u0002\u0010\rR#\u0010\u00b2\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u0087\u0001\u0012\u0004\u0012\u00020;04X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b3\u0002\u00108R \u0010\u00b4\u0002\u001a\t\u0012\u0005\u0012\u00030\u00b5\u00020\nX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b6\u0002\u0010\rR\u001c\u0010\u00b7\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b8\u0002\u0010\rR\u001d\u0010\u00b9\u0002\u001a\t\u0012\u0005\u0012\u00030\u00ba\u00020\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bb\u0002\u0010\rR\u001d\u0010\u00bc\u0002\u001a\t\u0012\u0005\u0012\u00030\u0095\u00010\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bd\u0002\u0010\rR\u001d\u0010\u00be\u0002\u001a\t\u0012\u0005\u0012\u00030\u00bf\u00020\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c0\u0002\u0010\rR\u001d\u0010\u00c1\u0002\u001a\t\u0012\u0005\u0012\u00030\u0084\u00010\u0014X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c2\u0002\u0010\u0017R#\u0010\u00c3\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u00c4\u0002\u0012\u0004\u0012\u00020\u000f04X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c5\u0002\u00108R\u001c\u0010\u00c6\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c7\u0002\u0010\rR\u001c\u0010\u00c8\u0002\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c9\u0002\u0010\rR\u001d\u0010\u00ca\u0002\u001a\t\u0012\u0005\u0012\u00030\u00cb\u00020*X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cc\u0002\u0010-R\u001d\u0010\u00cd\u0002\u001a\t\u0012\u0005\u0012\u00030\u00ce\u00020hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cf\u0002\u0010jR\u001d\u0010\u00d0\u0002\u001a\t\u0012\u0005\u0012\u00030\u00d1\u00020hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d2\u0002\u0010jR\u001d\u0010\u00d3\u0002\u001a\t\u0012\u0005\u0012\u00030\u00d4\u00020hX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d5\u0002\u0010j\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u00d7\u0002",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/RemoteControlMessageBusWrapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "delegate",
         "Lcom/bosch/ebike/messagebus/MessageBus$RemoteControl;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/MessageBus$RemoteControl;)V",
         "ambientBrightness",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/Uint32NormFactor1000Message;",
         "getAmbientBrightness",
         "()Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "antiLockBrakeSystemAvailable",
         "",
         "getAntiLockBrakeSystemAvailable",
         "antiLockBrakeSystemInBootloaderAvailable",
         "getAntiLockBrakeSystemInBootloaderAvailable",
         "antiLockBrakeSystemUdsIdentificationData",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
         "getAntiLockBrakeSystemUdsIdentificationData",
         "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "availableConfigurationBackupSlots",
         "Lkotlin/UByte;",
         "getAvailableConfigurationBackupSlots",
         "battery1Available",
         "getBattery1Available",
         "battery1InBootloaderAvailable",
         "getBattery1InBootloaderAvailable",
         "battery1UdsIdentificationData",
         "getBattery1UdsIdentificationData",
         "battery2Available",
         "getBattery2Available",
         "battery2InBootloaderAvailable",
         "getBattery2InBootloaderAvailable",
         "battery2UdsIdentificationData",
         "getBattery2UdsIdentificationData",
         "bikeId",
         "Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/UuidNullable;",
         "getBikeId",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableDataPoint;",
         "bleCentralBatteryServiceChanged",
         "Lcom/bosch/ebike/messagebus/SubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralBatteryServiceChanged;",
         "getBleCentralBatteryServiceChanged",
         "()Lcom/bosch/ebike/messagebus/SubscribableDataPoint;",
         "bleCentralBookmark",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralBookmarkParameter;",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifierNullable;",
         "getBleCentralBookmark",
         "()Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "bleCentralClearDatabase",
         "Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "",
         "getBleCentralClearDatabase",
         "()Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "bleCentralConfigurationDataChanged",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationDataChanged;",
         "getBleCentralConfigurationDataChanged",
         "bleCentralConnect",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralIdentifier;",
         "getBleCentralConnect",
         "bleCentralConnectionDataChanged",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionDataChanged;",
         "getBleCentralConnectionDataChanged",
         "bleCentralDatabase",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralDatabase;",
         "getBleCentralDatabase",
         "bleCentralDisableAutoReconnect",
         "getBleCentralDisableAutoReconnect",
         "bleCentralDisconnect",
         "getBleCentralDisconnect",
         "bleCentralEnableAutoReconnect",
         "getBleCentralEnableAutoReconnect",
         "bleCentralGetAvailableDatabaseSlots",
         "getBleCentralGetAvailableDatabaseSlots",
         "bleCentralGetBatteryService",
         "Lcom/bosch/ebike/bes3/messagebus/BleBatteryServiceNullable;",
         "getBleCentralGetBatteryService",
         "bleCentralGetBoschDeviceInformationService",
         "Lcom/bosch/ebike/bes3/messagebus/BleBoschDeviceInformationServiceNullable;",
         "getBleCentralGetBoschDeviceInformationService",
         "bleCentralGetConfigurationData",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConfigurationDataNullable;",
         "getBleCentralGetConfigurationData",
         "bleCentralGetConnectionData",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralConnectionDataNullable;",
         "getBleCentralGetConnectionData",
         "bleCentralGetDeviceInformationService",
         "Lcom/bosch/ebike/bes3/messagebus/BleDeviceInformationServiceNullable;",
         "getBleCentralGetDeviceInformationService",
         "bleCentralGetPeripheralForButtonDevice",
         "Lcom/bosch/ebike/bes3/messagebus/ButtonDeviceEnumMessage;",
         "getBleCentralGetPeripheralForButtonDevice",
         "bleCentralRssiChanged",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralPeripheralRssiChanged;",
         "getBleCentralRssiChanged",
         "bleCentralRssiPollingEnabled",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "getBleCentralRssiPollingEnabled",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "bleCentralScanFilter",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralScanFilters;",
         "getBleCentralScanFilter",
         "bleCentralScanResults",
         "Lcom/bosch/ebike/bes3/messagebus/BleCentralScanResult;",
         "getBleCentralScanResults",
         "bleCentralScanningEnabled",
         "getBleCentralScanningEnabled",
         "bleCentralUnbookmark",
         "getBleCentralUnbookmark",
         "bleDeviceAddress",
         "Lcom/bosch/ebike/bes3/messagebus/MacAddress;",
         "getBleDeviceAddress",
         "bleEnabled",
         "getBleEnabled",
         "blePeripheralDatabaseEntryUpdated",
         "getBlePeripheralDatabaseEntryUpdated",
         "blePeripheralGetAvailableDatabaseSlots",
         "getBlePeripheralGetAvailableDatabaseSlots",
         "blePeripheralPairingEnabled",
         "getBlePeripheralPairingEnabled",
         "bootloaderErrorStates",
         "Lcom/bosch/ebike/bes3/messagebus/BootloaderErrorStates;",
         "getBootloaderErrorStates",
         "bootloaderSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "getBootloaderSoftwareVersion",
         "buttonEvent",
         "Lcom/bosch/ebike/bes3/messagebus/ButtonEvent;",
         "getButtonEvent",
         "buttonEventsEnabled",
         "getButtonEventsEnabled",
         "canEShiftDeviceInformation",
         "Lcom/bosch/ebike/bes3/messagebus/DeviceInformationNullable;",
         "getCanEShiftDeviceInformation",
         "cancelConfigurationContainerDownloads",
         "getCancelConfigurationContainerDownloads",
         "cancelSoftwareUpdateDownloads",
         "getCancelSoftwareUpdateDownloads",
         "componentLocked",
         "getComponentLocked",
         "configurationContainerDownloadsFinished",
         "Lcom/bosch/ebike/bes3/messagebus/DownloadStatusEnumMessage;",
         "getConfigurationContainerDownloadsFinished",
         "connectModuleAvailable",
         "getConnectModuleAvailable",
         "connectModuleAvailableAtSomePoint",
         "getConnectModuleAvailableAtSomePoint",
         "connectModuleInBootloaderAvailable",
         "getConnectModuleInBootloaderAvailable",
         "connectModuleUdsIdentificationData",
         "getConnectModuleUdsIdentificationData",
         "currentManifest",
         "Lcom/bosch/ebike/bes3/messagebus/String35NullableMessage;",
         "getCurrentManifest",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "",
         "getDataPoints",
         "()Ljava/util/List;",
         "getDelegate",
         "()Lcom/bosch/ebike/messagebus/MessageBus$RemoteControl;",
         "downloadConfigurationContainer",
         "Lcom/bosch/ebike/bes3/messagebus/String36Message;",
         "Lcom/bosch/ebike/bes3/messagebus/DownloadRequestReturnEnumMessage;",
         "getDownloadConfigurationContainer",
         "downloadSoftwareUpdateManifest",
         "Lcom/bosch/ebike/bes3/messagebus/String35Message;",
         "getDownloadSoftwareUpdateManifest",
         "driveUnitAvailable",
         "getDriveUnitAvailable",
         "driveUnitInBootloaderAvailable",
         "getDriveUnitInBootloaderAvailable",
         "driveUnitUdsIdentificationData",
         "getDriveUnitUdsIdentificationData",
         "eShiftAvailable",
         "Lcom/bosch/ebike/bes3/messagebus/EShiftAvailable;",
         "getEShiftAvailable",
         "eShiftAvailableAtSomePoint",
         "Lcom/bosch/ebike/bes3/messagebus/EShiftAvailableAtSomePoint;",
         "getEShiftAvailableAtSomePoint",
         "enterBootloader",
         "getEnterBootloader",
         "executeInformationManagerCommandBosch",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandParameters;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
         "getExecuteInformationManagerCommandBosch",
         "executeInformationManagerCommandIbd",
         "getExecuteInformationManagerCommandIbd",
         "executeInformationManagerCommandOem",
         "getExecuteInformationManagerCommandOem",
         "executeInformationManagerCommandSp",
         "getExecuteInformationManagerCommandSp",
         "hardwareSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "getHardwareVersion",
         "headUnitAvailable",
         "getHeadUnitAvailable",
         "headUnitAvailableAtSomePoint",
         "getHeadUnitAvailableAtSomePoint",
         "headUnitInBootloaderAvailable",
         "getHeadUnitInBootloaderAvailable",
         "headUnitUdsIdentificationData",
         "getHeadUnitUdsIdentificationData",
         "installConfigurationContainers",
         "Lcom/bosch/ebike/bes3/messagebus/InstallConfigurationContainersReturnEnumMessage;",
         "getInstallConfigurationContainers",
         "installSoftwareUpdate",
         "Lcom/bosch/ebike/bes3/messagebus/InstallSoftwareUpdateParameters;",
         "Lcom/bosch/ebike/bes3/messagebus/InstallSoftwareUpdateReturnEnumMessage;",
         "getInstallSoftwareUpdate",
         "internalBatteryVoltage",
         "Lcom/bosch/ebike/bes3/messagebus/Uint16NormFactor1000Message;",
         "getInternalBatteryVoltage",
         "isSampleSoftware",
         "keyExchangePending",
         "getKeyExchangePending",
         "language",
         "Lcom/bosch/ebike/bes3/messagebus/Language;",
         "getLanguage",
         "lastStoredTimeResetNonce",
         "Lkotlin/UInt;",
         "getLastStoredTimeResetNonce",
         "lcdTestMode",
         "Lcom/bosch/ebike/bes3/messagebus/LcdTestModeEnumMessage;",
         "getLcdTestMode",
         "ledBrightnessConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/BrightnessConfiguration;",
         "getLedBrightnessConfiguration",
         "ledColors",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8Uint32;",
         "getLedColors",
         "ledTestModeEnabled",
         "getLedTestModeEnabled",
         "loadConfigurationBackupRecord",
         "Lcom/bosch/ebike/bes3/messagebus/ConfigurationBackupRecordNullable;",
         "getLoadConfigurationBackupRecord",
         "localTimeOffset",
         "",
         "getLocalTimeOffset",
         "manufacturingDate",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "getManufacturingDate",
         "maximumBatteriesAvailableAtSomePoint",
         "getMaximumBatteriesAvailableAtSomePoint",
         "overwriteSoftwareUpdateFinalizeBehaviour",
         "Lcom/bosch/ebike/bes3/messagebus/OverwriteSoftwareUpdateFinalizeBehaviourParameters;",
         "getOverwriteSoftwareUpdateFinalizeBehaviour",
         "partNumber",
         "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
         "getPartNumber",
         "pressedButtons",
         "Lcom/bosch/ebike/bes3/messagebus/ListOfButtons;",
         "getPressedButtons",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productName",
         "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
         "getProductName",
         "productionLine",
         "Lcom/bosch/ebike/bes3/messagebus/ProductionLine;",
         "getProductionLine",
         "productionPlantCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductionPlantCode;",
         "getProductionPlantCode",
         "refreshSoftwareInstallationComponentInformation",
         "getRefreshSoftwareInstallationComponentInformation",
         "refreshSoftwareInstallationComponentInformationStatus",
         "Lcom/bosch/ebike/bes3/messagebus/RefreshSoftwareInstallationComponentInformationStatusEnumMessage;",
         "getRefreshSoftwareInstallationComponentInformationStatus",
         "remoteControlFeaturePropertiesRelease1",
         "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease1;",
         "getRemoteControlFeaturePropertiesRelease1",
         "remoteControlFeaturePropertiesRelease2",
         "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease2;",
         "getRemoteControlFeaturePropertiesRelease2",
         "remoteControlFeaturePropertiesRelease4",
         "Lcom/bosch/ebike/bes3/messagebus/RemoteControlFeaturePropertiesRelease4;",
         "getRemoteControlFeaturePropertiesRelease4",
         "remoteControlStaticFeatureProperties",
         "Lcom/bosch/ebike/bes3/messagebus/RemoteControlStaticFeatureProperties;",
         "getRemoteControlStaticFeatureProperties",
         "rootCertificate",
         "Lcom/bosch/ebike/bes3/messagebus/CertificateNullable;",
         "getRootCertificate",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "serviceDue",
         "Lcom/bosch/ebike/bes3/messagebus/ServiceDue;",
         "getServiceDue",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "siLaLedEnabled",
         "getSiLaLedEnabled",
         "simulateButtonEvent",
         "getSimulateButtonEvent",
         "softwareInstallationStatePreconditionsState",
         "Lkotlin/UShort;",
         "getSoftwareInstallationStatePreconditionsState",
         "softwareInstallationStateRequested",
         "getSoftwareInstallationStateRequested",
         "softwareUpdateAvailableForInstallation",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateAvailableForInstallationEnumMessage;",
         "getSoftwareUpdateAvailableForInstallation",
         "softwareUpdateDownloadsFinished",
         "getSoftwareUpdateDownloadsFinished",
         "softwareUpdateStatus",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareUpdateStatus;",
         "getSoftwareUpdateStatus",
         "softwareVersion",
         "getSoftwareVersion",
         "storeConfigurationBackupRecord",
         "Lcom/bosch/ebike/bes3/messagebus/StoreConfigurationBackupRecordParameters;",
         "getStoreConfigurationBackupRecord",
         "systemLockFeatureEnabled",
         "getSystemLockFeatureEnabled",
         "systemLocked",
         "getSystemLocked",
         "time",
         "Lcom/bosch/ebike/bes3/messagebus/Timestamp;",
         "getTime",
         "timeFormat",
         "Lcom/bosch/ebike/bes3/messagebus/TimeFormatEnumMessage;",
         "getTimeFormat",
         "timeZone",
         "Lcom/bosch/ebike/bes3/messagebus/TimeZone;",
         "getTimeZone",
         "units",
         "Lcom/bosch/ebike/bes3/messagebus/UnitEnumMessage;",
         "getUnits",
         "Companion",
         "domain-framework"
   }
)
@FlowPreview
@ExperimentalCoroutinesApi
@ExperimentalUnsignedTypes
public class RemoteControlMessageBusWrapper extends ComponentMessageBusWrapper {
   @NotNull
   public static final RemoteControlMessageBusWrapper.Companion Companion = new RemoteControlMessageBusWrapper.Companion(null);
   @NotNull
   private final Settings settings;
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final RemoteControl delegate;
   @NotNull
   private final List<DataPoint<Object>> dataPoints;
   @NotNull
   private final ReadableWritableDataPoint<UuidNullable> bikeId;
   @NotNull
   private final ReadableDataPoint<ProductCode> productCode;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> softwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareVersion;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> bootloaderSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<SerialNumber> serialNumber;
   @NotNull
   private final ReadableDataPoint<PartNumber> partNumber;
   @NotNull
   private final ReadableDataPoint<ProductName> productName;
   @NotNull
   private final ReadableDataPoint<DateDDMMYYYY> manufacturingDate;
   @NotNull
   private final ReadableDataPoint<Boolean> isSampleSoftware;
   @NotNull
   private final ReadableDataPoint<ProductionPlantCode> productionPlantCode;
   @NotNull
   private final ReadableDataPoint<ProductionLine> productionLine;
   @NotNull
   private final ReadableSubscribableDataPoint<DownloadStatusEnumMessage> configurationContainerDownloadsFinished;
   @NotNull
   private final ReadableSubscribableDataPoint<DownloadStatusEnumMessage> softwareUpdateDownloadsFinished;
   @NotNull
   private final ReadableSubscribableDataPoint<SoftwareUpdateAvailableForInstallationEnumMessage> softwareUpdateAvailableForInstallation;
   @NotNull
   private final ReadableSubscribableDataPoint<SoftwareUpdateStatus> softwareUpdateStatus;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> driveUnitAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> driveUnitInBootloaderAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> battery1Available;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> battery1InBootloaderAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> battery2Available;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> battery2InBootloaderAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> headUnitAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> headUnitInBootloaderAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> keyExchangePending;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> connectModuleAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> connectModuleInBootloaderAvailable;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> connectModuleAvailableAtSomePoint;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> antiLockBrakeSystemAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> antiLockBrakeSystemInBootloaderAvailable;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> softwareInstallationStateRequested;
   @NotNull
   private final ReadableDataPoint<UdsIdentificationData> driveUnitUdsIdentificationData;
   @NotNull
   private final ReadableDataPoint<UdsIdentificationData> battery1UdsIdentificationData;
   @NotNull
   private final ReadableDataPoint<UdsIdentificationData> battery2UdsIdentificationData;
   @NotNull
   private final ReadableDataPoint<UdsIdentificationData> headUnitUdsIdentificationData;
   @NotNull
   private final ReadableDataPoint<UdsIdentificationData> connectModuleUdsIdentificationData;
   @NotNull
   private final ReadableDataPoint<UdsIdentificationData> antiLockBrakeSystemUdsIdentificationData;
   @NotNull
   private final ReadableSubscribableDataPoint<UShort> softwareInstallationStatePreconditionsState;
   @NotNull
   private final ReadableSubscribableDataPoint<BootloaderErrorStates> bootloaderErrorStates;
   @NotNull
   private final ReadableDataPoint<String35NullableMessage> currentManifest;
   @NotNull
   private final ArgumentLessCallableDataPoint<Boolean> refreshSoftwareInstallationComponentInformation;
   @NotNull
   private final ReadableDataPoint<CertificateNullable> rootCertificate;
   @NotNull
   private final CallableDataPoint<String36Message, DownloadRequestReturnEnumMessage> downloadConfigurationContainer;
   @NotNull
   private final ArgumentLessCallableDataPoint<Boolean> cancelConfigurationContainerDownloads;
   @NotNull
   private final ArgumentLessCallableDataPoint<InstallConfigurationContainersReturnEnumMessage> installConfigurationContainers;
   @NotNull
   private final CallableDataPoint<String35Message, DownloadRequestReturnEnumMessage> downloadSoftwareUpdateManifest;
   @NotNull
   private final ArgumentLessCallableDataPoint<Boolean> cancelSoftwareUpdateDownloads;
   @NotNull
   private final CallableDataPoint<InstallSoftwareUpdateParameters, InstallSoftwareUpdateReturnEnumMessage> installSoftwareUpdate;
   @NotNull
   private final CallableDataPoint<OverwriteSoftwareUpdateFinalizeBehaviourParameters, Boolean> overwriteSoftwareUpdateFinalizeBehaviour;
   @NotNull
   private final ArgumentLessCallableDataPoint<Unit> enterBootloader;
   @NotNull
   private final ReadableSubscribableDataPoint<RefreshSoftwareInstallationComponentInformationStatusEnumMessage> refreshSoftwareInstallationComponentInformationStatus;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Language> language;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<UnitEnumMessage> units;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<BrightnessConfiguration> ledBrightnessConfiguration;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<TimeFormatEnumMessage> timeFormat;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<TimeZone> timeZone;
   @NotNull
   private final ReadableWritableDataPoint<Timestamp> time;
   @NotNull
   private final ReadableSubscribableDataPoint<Integer> localTimeOffset;
   @NotNull
   private final ReadableDataPoint<UInt> lastStoredTimeResetNonce;
   @NotNull
   private final CallableDataPoint<BleCentralBookmarkParameter, BleCentralPeripheralIdentifierNullable> bleCentralBookmark;
   @NotNull
   private final ArgumentLessCallableDataPoint<Unit> bleCentralClearDatabase;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, Unit> bleCentralConnect;
   @NotNull
   private final ReadableSubscribableDataPoint<BleCentralDatabase> bleCentralDatabase;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, Unit> bleCentralDisableAutoReconnect;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, Unit> bleCentralDisconnect;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, Unit> bleCentralEnableAutoReconnect;
   @NotNull
   private final ReadableDataPoint<UByte> bleCentralGetAvailableDatabaseSlots;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, BleBatteryServiceNullable> bleCentralGetBatteryService;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, BleBoschDeviceInformationServiceNullable> bleCentralGetBoschDeviceInformationService;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, BleCentralPeripheralConfigurationDataNullable> bleCentralGetConfigurationData;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, BleCentralPeripheralConnectionDataNullable> bleCentralGetConnectionData;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, BleDeviceInformationServiceNullable> bleCentralGetDeviceInformationService;
   @NotNull
   private final SubscribableDataPoint<BleCentralPeripheralBatteryServiceChanged> bleCentralBatteryServiceChanged;
   @NotNull
   private final SubscribableDataPoint<BleCentralPeripheralConfigurationDataChanged> bleCentralConfigurationDataChanged;
   @NotNull
   private final SubscribableDataPoint<BleCentralPeripheralConnectionDataChanged> bleCentralConnectionDataChanged;
   @NotNull
   private final SubscribableDataPoint<BleCentralPeripheralRssiChanged> bleCentralRssiChanged;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<BleCentralScanFilters> bleCentralScanFilter;
   @NotNull
   private final SubscribableDataPoint<BleCentralScanResult> bleCentralScanResults;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> bleCentralScanningEnabled;
   @NotNull
   private final CallableDataPoint<BleCentralPeripheralIdentifier, Unit> bleCentralUnbookmark;
   @NotNull
   private final ReadableSubscribableDataPoint<MacAddress> bleDeviceAddress;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> bleEnabled;
   @NotNull
   private final SubscribableDataPoint<UByte> blePeripheralDatabaseEntryUpdated;
   @NotNull
   private final ReadableDataPoint<UByte> blePeripheralGetAvailableDatabaseSlots;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> blePeripheralPairingEnabled;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> bleCentralRssiPollingEnabled;
   @NotNull
   private final CallableDataPoint<ButtonDeviceEnumMessage, BleCentralPeripheralIdentifierNullable> bleCentralGetPeripheralForButtonDevice;
   @NotNull
   private final ReadableSubscribableDataPoint<RemoteControlFeaturePropertiesRelease4> remoteControlFeaturePropertiesRelease4;
   @NotNull
   private final ReadableDataPoint<Uint16NormFactor1000Message> internalBatteryVoltage;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> headUnitAvailableAtSomePoint;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<UByte> maximumBatteriesAvailableAtSomePoint;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> componentLocked;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> systemLocked;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> systemLockFeatureEnabled;
   @NotNull
   private final CallableDataPoint<ButtonEvent, Unit> simulateButtonEvent;
   @NotNull
   private final SubscribableDataPoint<ButtonEvent> buttonEvent;
   @NotNull
   private final ReadableWritableDataPoint<Boolean> buttonEventsEnabled;
   @NotNull
   private final ReadableWritableDataPoint<ArrayOf8Uint32> ledColors;
   @NotNull
   private final ReadableWritableDataPoint<Boolean> ledTestModeEnabled;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandBosch;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandIbd;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandOem;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandSp;
   @NotNull
   private final ReadableSubscribableDataPoint<Uint32NormFactor1000Message> ambientBrightness;
   @NotNull
   private final ReadableDataPoint<ListOfButtons> pressedButtons;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> siLaLedEnabled;
   @NotNull
   private final ReadableWritableDataPoint<LcdTestModeEnumMessage> lcdTestMode;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<ServiceDue> serviceDue;
   @NotNull
   private final ReadableDataPoint<UByte> availableConfigurationBackupSlots;
   @NotNull
   private final CallableDataPoint<StoreConfigurationBackupRecordParameters, Boolean> storeConfigurationBackupRecord;
   @NotNull
   private final CallableDataPoint<UByte, ConfigurationBackupRecordNullable> loadConfigurationBackupRecord;
   @NotNull
   private final ReadableSubscribableDataPoint<RemoteControlFeaturePropertiesRelease1> remoteControlFeaturePropertiesRelease1;
   @NotNull
   private final ReadableSubscribableDataPoint<RemoteControlFeaturePropertiesRelease2> remoteControlFeaturePropertiesRelease2;
   @NotNull
   private final ReadableSubscribableDataPoint<RemoteControlStaticFeatureProperties> remoteControlStaticFeatureProperties;
   @NotNull
   private final ReadableSubscribableDataPoint<EShiftAvailable> eShiftAvailable;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<EShiftAvailableAtSomePoint> eShiftAvailableAtSomePoint;
   @NotNull
   private final ReadableWritableDataPoint<DeviceInformationNullable> canEShiftDeviceInformation;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public RemoteControlMessageBusWrapper(@NotNull Settings settings, @NotNull AppGateway appGateway, @NotNull RemoteControl delegate) {
      super();
      Intrinsics.checkNotNullParameter(settings, "settings");
      Intrinsics.checkNotNullParameter(appGateway, "appGateway");
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      this.settings = settings;
      this.appGateway = appGateway;
      this.delegate = delegate;
      this.dataPoints = this.delegate.getDataPoints();
      this.bikeId = this.delegate.getBikeId();
      this.productCode = this.delegate.getProductCode();
      this.softwareVersion = this.delegate.getSoftwareVersion();
      this.hardwareSoftwareVersion = this.delegate.getHardwareSoftwareVersion();
      this.hardwareVersion = this.delegate.getHardwareVersion();
      this.bootloaderSoftwareVersion = this.delegate.getBootloaderSoftwareVersion();
      this.serialNumber = this.delegate.getSerialNumber();
      this.partNumber = this.delegate.getPartNumber();
      this.productName = this.delegate.getProductName();
      this.manufacturingDate = this.delegate.getManufacturingDate();
      this.isSampleSoftware = this.delegate.isSampleSoftware();
      this.productionPlantCode = this.delegate.getProductionPlantCode();
      this.productionLine = this.delegate.getProductionLine();
      this.configurationContainerDownloadsFinished = this.delegate.getConfigurationContainerDownloadsFinished();
      this.softwareUpdateDownloadsFinished = this.delegate.getSoftwareUpdateDownloadsFinished();
      this.softwareUpdateAvailableForInstallation = this.delegate.getSoftwareUpdateAvailableForInstallation();
      this.softwareUpdateStatus = this.delegate.getSoftwareUpdateStatus();
      this.driveUnitAvailable = this.delegate.getDriveUnitAvailable();
      this.driveUnitInBootloaderAvailable = this.delegate.getDriveUnitInBootloaderAvailable();
      this.battery1Available = this.delegate.getBattery1Available();
      this.battery1InBootloaderAvailable = this.delegate.getBattery1InBootloaderAvailable();
      this.battery2Available = this.delegate.getBattery2Available();
      this.battery2InBootloaderAvailable = this.delegate.getBattery2InBootloaderAvailable();
      this.headUnitAvailable = this.delegate.getHeadUnitAvailable();
      this.headUnitInBootloaderAvailable = this.delegate.getHeadUnitInBootloaderAvailable();
      this.keyExchangePending = this.delegate.getKeyExchangePending();
      this.connectModuleAvailable = this.delegate.getConnectModuleAvailable();
      this.connectModuleInBootloaderAvailable = this.delegate.getConnectModuleInBootloaderAvailable();
      this.connectModuleAvailableAtSomePoint = this.delegate.getConnectModuleAvailableAtSomePoint();
      this.antiLockBrakeSystemAvailable = this.delegate.getAntiLockBrakeSystemAvailable();
      this.antiLockBrakeSystemInBootloaderAvailable = this.delegate.getAntiLockBrakeSystemInBootloaderAvailable();
      this.softwareInstallationStateRequested = this.delegate.getSoftwareInstallationStateRequested();
      this.driveUnitUdsIdentificationData = this.delegate.getDriveUnitUdsIdentificationData();
      this.battery1UdsIdentificationData = this.delegate.getBattery1UdsIdentificationData();
      this.battery2UdsIdentificationData = this.delegate.getBattery2UdsIdentificationData();
      this.headUnitUdsIdentificationData = this.delegate.getHeadUnitUdsIdentificationData();
      this.connectModuleUdsIdentificationData = this.delegate.getConnectModuleUdsIdentificationData();
      this.antiLockBrakeSystemUdsIdentificationData = this.delegate.getAntiLockBrakeSystemUdsIdentificationData();
      this.softwareInstallationStatePreconditionsState = this.delegate.getSoftwareInstallationStatePreconditionsState();
      this.bootloaderErrorStates = this.delegate.getBootloaderErrorStates();
      this.currentManifest = this.delegate.getCurrentManifest();
      this.refreshSoftwareInstallationComponentInformation = this.delegate.getRefreshSoftwareInstallationComponentInformation();
      this.rootCertificate = this.delegate.getRootCertificate();
      this.downloadConfigurationContainer = this.delegate.getDownloadConfigurationContainer();
      this.cancelConfigurationContainerDownloads = this.delegate.getCancelConfigurationContainerDownloads();
      this.installConfigurationContainers = this.delegate.getInstallConfigurationContainers();
      this.downloadSoftwareUpdateManifest = this.delegate.getDownloadSoftwareUpdateManifest();
      this.cancelSoftwareUpdateDownloads = this.delegate.getCancelSoftwareUpdateDownloads();
      this.installSoftwareUpdate = this.delegate.getInstallSoftwareUpdate();
      this.overwriteSoftwareUpdateFinalizeBehaviour = this.delegate.getOverwriteSoftwareUpdateFinalizeBehaviour();
      this.enterBootloader = this.delegate.getEnterBootloader();
      this.refreshSoftwareInstallationComponentInformationStatus = this.delegate.getRefreshSoftwareInstallationComponentInformationStatus();
      this.language = this.delegate.getLanguage();
      this.units = this.delegate.getUnits();
      this.ledBrightnessConfiguration = this.delegate.getLedBrightnessConfiguration();
      this.timeFormat = this.delegate.getTimeFormat();
      this.timeZone = this.delegate.getTimeZone();
      this.time = this.delegate.getTime();
      this.localTimeOffset = this.delegate.getLocalTimeOffset();
      this.lastStoredTimeResetNonce = this.delegate.getLastStoredTimeResetNonce();
      this.bleCentralBookmark = this.delegate.getBleCentralBookmark();
      this.bleCentralClearDatabase = this.delegate.getBleCentralClearDatabase();
      this.bleCentralConnect = this.delegate.getBleCentralConnect();
      this.bleCentralDatabase = this.delegate.getBleCentralDatabase();
      this.bleCentralDisableAutoReconnect = this.delegate.getBleCentralDisableAutoReconnect();
      this.bleCentralDisconnect = this.delegate.getBleCentralDisconnect();
      this.bleCentralEnableAutoReconnect = this.delegate.getBleCentralEnableAutoReconnect();
      this.bleCentralGetAvailableDatabaseSlots = this.delegate.getBleCentralGetAvailableDatabaseSlots();
      this.bleCentralGetBatteryService = this.delegate.getBleCentralGetBatteryService();
      this.bleCentralGetBoschDeviceInformationService = this.delegate.getBleCentralGetBoschDeviceInformationService();
      this.bleCentralGetConfigurationData = this.delegate.getBleCentralGetConfigurationData();
      this.bleCentralGetConnectionData = this.delegate.getBleCentralGetConnectionData();
      this.bleCentralGetDeviceInformationService = this.delegate.getBleCentralGetDeviceInformationService();
      this.bleCentralBatteryServiceChanged = this.delegate.getBleCentralBatteryServiceChanged();
      this.bleCentralConfigurationDataChanged = this.delegate.getBleCentralConfigurationDataChanged();
      this.bleCentralConnectionDataChanged = this.delegate.getBleCentralConnectionDataChanged();
      this.bleCentralRssiChanged = this.delegate.getBleCentralRssiChanged();
      this.bleCentralScanFilter = this.delegate.getBleCentralScanFilter();
      this.bleCentralScanResults = this.delegate.getBleCentralScanResults();
      this.bleCentralScanningEnabled = this.delegate.getBleCentralScanningEnabled();
      this.bleCentralUnbookmark = this.delegate.getBleCentralUnbookmark();
      this.bleDeviceAddress = this.delegate.getBleDeviceAddress();
      this.bleEnabled = this.delegate.getBleEnabled();
      this.blePeripheralDatabaseEntryUpdated = this.delegate.getBlePeripheralDatabaseEntryUpdated();
      this.blePeripheralGetAvailableDatabaseSlots = this.delegate.getBlePeripheralGetAvailableDatabaseSlots();
      this.blePeripheralPairingEnabled = this.delegate.getBlePeripheralPairingEnabled();
      this.bleCentralRssiPollingEnabled = this.delegate.getBleCentralRssiPollingEnabled();
      this.bleCentralGetPeripheralForButtonDevice = this.delegate.getBleCentralGetPeripheralForButtonDevice();
      this.remoteControlFeaturePropertiesRelease4 = this.delegate.getRemoteControlFeaturePropertiesRelease4();
      this.internalBatteryVoltage = this.delegate.getInternalBatteryVoltage();
      this.headUnitAvailableAtSomePoint = this.delegate.getHeadUnitAvailableAtSomePoint();
      this.maximumBatteriesAvailableAtSomePoint = this.delegate.getMaximumBatteriesAvailableAtSomePoint();
      this.componentLocked = this.delegate.getComponentLocked();
      this.systemLocked = this.delegate.getSystemLocked();
      this.systemLockFeatureEnabled = this.delegate.getSystemLockFeatureEnabled();
      this.simulateButtonEvent = this.delegate.getSimulateButtonEvent();
      this.buttonEvent = this.delegate.getButtonEvent();
      this.buttonEventsEnabled = this.delegate.getButtonEventsEnabled();
      this.ledColors = this.delegate.getLedColors();
      this.ledTestModeEnabled = this.delegate.getLedTestModeEnabled();
      this.executeInformationManagerCommandBosch = this.delegate.getExecuteInformationManagerCommandBosch();
      this.executeInformationManagerCommandIbd = this.delegate.getExecuteInformationManagerCommandIbd();
      this.executeInformationManagerCommandOem = this.delegate.getExecuteInformationManagerCommandOem();
      this.executeInformationManagerCommandSp = this.delegate.getExecuteInformationManagerCommandSp();
      this.ambientBrightness = this.delegate.getAmbientBrightness();
      this.pressedButtons = this.delegate.getPressedButtons();
      this.siLaLedEnabled = this.delegate.getSiLaLedEnabled();
      this.lcdTestMode = this.delegate.getLcdTestMode();
      this.serviceDue = this.delegate.getServiceDue();
      this.availableConfigurationBackupSlots = this.delegate.getAvailableConfigurationBackupSlots();
      this.storeConfigurationBackupRecord = this.delegate.getStoreConfigurationBackupRecord();
      this.loadConfigurationBackupRecord = this.delegate.getLoadConfigurationBackupRecord();
      this.remoteControlFeaturePropertiesRelease1 = this.delegate.getRemoteControlFeaturePropertiesRelease1();
      this.remoteControlFeaturePropertiesRelease2 = this.delegate.getRemoteControlFeaturePropertiesRelease2();
      this.remoteControlStaticFeatureProperties = this.delegate.getRemoteControlStaticFeatureProperties();
      this.eShiftAvailable = this.delegate.getEShiftAvailable();
      this.eShiftAvailableAtSomePoint = this.delegate.getEShiftAvailableAtSomePoint();
      this.canEShiftDeviceInformation = this.delegate.getGearCanDeviceInformation();
   }

   @NotNull
   public final Settings getSettings() {
      return this.settings;
   }

   @NotNull
   protected final AppGateway getAppGateway() {
      return this.appGateway;
   }

   @NotNull
   protected final RemoteControl getDelegate() {
      return this.delegate;
   }

   @NotNull
   @Override
   public List<DataPoint<Object>> getDataPoints() {
      return this.dataPoints;
   }

   @NotNull
   public ReadableWritableDataPoint<UuidNullable> getBikeId() {
      return this.bikeId;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ProductCode> getProductCode() {
      return this.productCode;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SoftwareVersion> getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ShortVersion> getHardwareSoftwareVersion() {
      return this.hardwareSoftwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ShortVersion> getHardwareVersion() {
      return this.hardwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SoftwareVersion> getBootloaderSoftwareVersion() {
      return this.bootloaderSoftwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SerialNumber> getSerialNumber() {
      return this.serialNumber;
   }

   @NotNull
   @Override
   public ReadableDataPoint<PartNumber> getPartNumber() {
      return this.partNumber;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ProductName> getProductName() {
      return this.productName;
   }

   @NotNull
   @Override
   public ReadableDataPoint<DateDDMMYYYY> getManufacturingDate() {
      return this.manufacturingDate;
   }

   @NotNull
   @Override
   public ReadableDataPoint<Boolean> isSampleSoftware() {
      return this.isSampleSoftware;
   }

   @NotNull
   public ReadableDataPoint<ProductionPlantCode> getProductionPlantCode() {
      return this.productionPlantCode;
   }

   @NotNull
   public ReadableDataPoint<ProductionLine> getProductionLine() {
      return this.productionLine;
   }

   @NotNull
   public ReadableSubscribableDataPoint<DownloadStatusEnumMessage> getConfigurationContainerDownloadsFinished() {
      return this.configurationContainerDownloadsFinished;
   }

   @NotNull
   public ReadableSubscribableDataPoint<DownloadStatusEnumMessage> getSoftwareUpdateDownloadsFinished() {
      return this.softwareUpdateDownloadsFinished;
   }

   @NotNull
   public ReadableSubscribableDataPoint<SoftwareUpdateAvailableForInstallationEnumMessage> getSoftwareUpdateAvailableForInstallation() {
      return this.softwareUpdateAvailableForInstallation;
   }

   @NotNull
   public ReadableSubscribableDataPoint<SoftwareUpdateStatus> getSoftwareUpdateStatus() {
      return this.softwareUpdateStatus;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getDriveUnitAvailable() {
      return this.driveUnitAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getDriveUnitInBootloaderAvailable() {
      return this.driveUnitInBootloaderAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getBattery1Available() {
      return this.battery1Available;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getBattery1InBootloaderAvailable() {
      return this.battery1InBootloaderAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getBattery2Available() {
      return this.battery2Available;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getBattery2InBootloaderAvailable() {
      return this.battery2InBootloaderAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getHeadUnitAvailable() {
      return this.headUnitAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getHeadUnitInBootloaderAvailable() {
      return this.headUnitInBootloaderAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getKeyExchangePending() {
      return this.keyExchangePending;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getConnectModuleAvailable() {
      return this.connectModuleAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getConnectModuleInBootloaderAvailable() {
      return this.connectModuleInBootloaderAvailable;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getConnectModuleAvailableAtSomePoint() {
      return this.connectModuleAvailableAtSomePoint;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getAntiLockBrakeSystemAvailable() {
      return this.antiLockBrakeSystemAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getAntiLockBrakeSystemInBootloaderAvailable() {
      return this.antiLockBrakeSystemInBootloaderAvailable;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getSoftwareInstallationStateRequested() {
      return this.softwareInstallationStateRequested;
   }

   @NotNull
   public ReadableDataPoint<UdsIdentificationData> getDriveUnitUdsIdentificationData() {
      return this.driveUnitUdsIdentificationData;
   }

   @NotNull
   public ReadableDataPoint<UdsIdentificationData> getBattery1UdsIdentificationData() {
      return this.battery1UdsIdentificationData;
   }

   @NotNull
   public ReadableDataPoint<UdsIdentificationData> getBattery2UdsIdentificationData() {
      return this.battery2UdsIdentificationData;
   }

   @NotNull
   public ReadableDataPoint<UdsIdentificationData> getHeadUnitUdsIdentificationData() {
      return this.headUnitUdsIdentificationData;
   }

   @NotNull
   public ReadableDataPoint<UdsIdentificationData> getConnectModuleUdsIdentificationData() {
      return this.connectModuleUdsIdentificationData;
   }

   @NotNull
   public ReadableDataPoint<UdsIdentificationData> getAntiLockBrakeSystemUdsIdentificationData() {
      return this.antiLockBrakeSystemUdsIdentificationData;
   }

   @NotNull
   public ReadableSubscribableDataPoint<UShort> getSoftwareInstallationStatePreconditionsState() {
      return this.softwareInstallationStatePreconditionsState;
   }

   @NotNull
   public ReadableSubscribableDataPoint<BootloaderErrorStates> getBootloaderErrorStates() {
      return this.bootloaderErrorStates;
   }

   @NotNull
   public ReadableDataPoint<String35NullableMessage> getCurrentManifest() {
      return this.currentManifest;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Boolean> getRefreshSoftwareInstallationComponentInformation() {
      return this.refreshSoftwareInstallationComponentInformation;
   }

   @NotNull
   public ReadableDataPoint<CertificateNullable> getRootCertificate() {
      return this.rootCertificate;
   }

   @NotNull
   public CallableDataPoint<String36Message, DownloadRequestReturnEnumMessage> getDownloadConfigurationContainer() {
      return this.downloadConfigurationContainer;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Boolean> getCancelConfigurationContainerDownloads() {
      return this.cancelConfigurationContainerDownloads;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<InstallConfigurationContainersReturnEnumMessage> getInstallConfigurationContainers() {
      return this.installConfigurationContainers;
   }

   @NotNull
   public CallableDataPoint<String35Message, DownloadRequestReturnEnumMessage> getDownloadSoftwareUpdateManifest() {
      return this.downloadSoftwareUpdateManifest;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Boolean> getCancelSoftwareUpdateDownloads() {
      return this.cancelSoftwareUpdateDownloads;
   }

   @NotNull
   public CallableDataPoint<InstallSoftwareUpdateParameters, InstallSoftwareUpdateReturnEnumMessage> getInstallSoftwareUpdate() {
      return this.installSoftwareUpdate;
   }

   @NotNull
   public CallableDataPoint<OverwriteSoftwareUpdateFinalizeBehaviourParameters, Boolean> getOverwriteSoftwareUpdateFinalizeBehaviour() {
      return this.overwriteSoftwareUpdateFinalizeBehaviour;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Unit> getEnterBootloader() {
      return this.enterBootloader;
   }

   @NotNull
   public ReadableSubscribableDataPoint<RefreshSoftwareInstallationComponentInformationStatusEnumMessage> getRefreshSoftwareInstallationComponentInformationStatus() {
      return this.refreshSoftwareInstallationComponentInformationStatus;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Language> getLanguage() {
      return this.language;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<UnitEnumMessage> getUnits() {
      return this.units;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<BrightnessConfiguration> getLedBrightnessConfiguration() {
      return this.ledBrightnessConfiguration;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<TimeFormatEnumMessage> getTimeFormat() {
      return this.timeFormat;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<TimeZone> getTimeZone() {
      return this.timeZone;
   }

   @NotNull
   public ReadableWritableDataPoint<Timestamp> getTime() {
      return this.time;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Integer> getLocalTimeOffset() {
      return this.localTimeOffset;
   }

   @NotNull
   public ReadableDataPoint<UInt> getLastStoredTimeResetNonce() {
      return this.lastStoredTimeResetNonce;
   }

   @NotNull
   public CallableDataPoint<BleCentralBookmarkParameter, BleCentralPeripheralIdentifierNullable> getBleCentralBookmark() {
      return this.bleCentralBookmark;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Unit> getBleCentralClearDatabase() {
      return this.bleCentralClearDatabase;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, Unit> getBleCentralConnect() {
      return this.bleCentralConnect;
   }

   @NotNull
   public ReadableSubscribableDataPoint<BleCentralDatabase> getBleCentralDatabase() {
      return this.bleCentralDatabase;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, Unit> getBleCentralDisableAutoReconnect() {
      return this.bleCentralDisableAutoReconnect;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, Unit> getBleCentralDisconnect() {
      return this.bleCentralDisconnect;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, Unit> getBleCentralEnableAutoReconnect() {
      return this.bleCentralEnableAutoReconnect;
   }

   @NotNull
   public ReadableDataPoint<UByte> getBleCentralGetAvailableDatabaseSlots() {
      return this.bleCentralGetAvailableDatabaseSlots;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, BleBatteryServiceNullable> getBleCentralGetBatteryService() {
      return this.bleCentralGetBatteryService;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, BleBoschDeviceInformationServiceNullable> getBleCentralGetBoschDeviceInformationService() {
      return this.bleCentralGetBoschDeviceInformationService;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, BleCentralPeripheralConfigurationDataNullable> getBleCentralGetConfigurationData() {
      return this.bleCentralGetConfigurationData;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, BleCentralPeripheralConnectionDataNullable> getBleCentralGetConnectionData() {
      return this.bleCentralGetConnectionData;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, BleDeviceInformationServiceNullable> getBleCentralGetDeviceInformationService() {
      return this.bleCentralGetDeviceInformationService;
   }

   @NotNull
   public SubscribableDataPoint<BleCentralPeripheralBatteryServiceChanged> getBleCentralBatteryServiceChanged() {
      return this.bleCentralBatteryServiceChanged;
   }

   @NotNull
   public SubscribableDataPoint<BleCentralPeripheralConfigurationDataChanged> getBleCentralConfigurationDataChanged() {
      return this.bleCentralConfigurationDataChanged;
   }

   @NotNull
   public SubscribableDataPoint<BleCentralPeripheralConnectionDataChanged> getBleCentralConnectionDataChanged() {
      return this.bleCentralConnectionDataChanged;
   }

   @NotNull
   public SubscribableDataPoint<BleCentralPeripheralRssiChanged> getBleCentralRssiChanged() {
      return this.bleCentralRssiChanged;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<BleCentralScanFilters> getBleCentralScanFilter() {
      return this.bleCentralScanFilter;
   }

   @NotNull
   public SubscribableDataPoint<BleCentralScanResult> getBleCentralScanResults() {
      return this.bleCentralScanResults;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getBleCentralScanningEnabled() {
      return this.bleCentralScanningEnabled;
   }

   @NotNull
   public CallableDataPoint<BleCentralPeripheralIdentifier, Unit> getBleCentralUnbookmark() {
      return this.bleCentralUnbookmark;
   }

   @NotNull
   public ReadableSubscribableDataPoint<MacAddress> getBleDeviceAddress() {
      return this.bleDeviceAddress;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getBleEnabled() {
      return this.bleEnabled;
   }

   @NotNull
   public SubscribableDataPoint<UByte> getBlePeripheralDatabaseEntryUpdated() {
      return this.blePeripheralDatabaseEntryUpdated;
   }

   @NotNull
   public ReadableDataPoint<UByte> getBlePeripheralGetAvailableDatabaseSlots() {
      return this.blePeripheralGetAvailableDatabaseSlots;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getBlePeripheralPairingEnabled() {
      return this.blePeripheralPairingEnabled;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getBleCentralRssiPollingEnabled() {
      return this.bleCentralRssiPollingEnabled;
   }

   @NotNull
   public CallableDataPoint<ButtonDeviceEnumMessage, BleCentralPeripheralIdentifierNullable> getBleCentralGetPeripheralForButtonDevice() {
      return this.bleCentralGetPeripheralForButtonDevice;
   }

   @NotNull
   public ReadableSubscribableDataPoint<RemoteControlFeaturePropertiesRelease4> getRemoteControlFeaturePropertiesRelease4() {
      return this.remoteControlFeaturePropertiesRelease4;
   }

   @NotNull
   public ReadableDataPoint<Uint16NormFactor1000Message> getInternalBatteryVoltage() {
      return this.internalBatteryVoltage;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getHeadUnitAvailableAtSomePoint() {
      return this.headUnitAvailableAtSomePoint;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<UByte> getMaximumBatteriesAvailableAtSomePoint() {
      return this.maximumBatteriesAvailableAtSomePoint;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getComponentLocked() {
      return this.componentLocked;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getSystemLocked() {
      return this.systemLocked;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getSystemLockFeatureEnabled() {
      return this.systemLockFeatureEnabled;
   }

   @NotNull
   public CallableDataPoint<ButtonEvent, Unit> getSimulateButtonEvent() {
      return this.simulateButtonEvent;
   }

   @NotNull
   public SubscribableDataPoint<ButtonEvent> getButtonEvent() {
      return this.buttonEvent;
   }

   @NotNull
   public ReadableWritableDataPoint<Boolean> getButtonEventsEnabled() {
      return this.buttonEventsEnabled;
   }

   @NotNull
   public ReadableWritableDataPoint<ArrayOf8Uint32> getLedColors() {
      return this.ledColors;
   }

   @NotNull
   public ReadableWritableDataPoint<Boolean> getLedTestModeEnabled() {
      return this.ledTestModeEnabled;
   }

   @NotNull
   @Override
   public CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandBosch() {
      return this.executeInformationManagerCommandBosch;
   }

   @NotNull
   @Override
   public CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandIbd() {
      return this.executeInformationManagerCommandIbd;
   }

   @NotNull
   @Override
   public CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandOem() {
      return this.executeInformationManagerCommandOem;
   }

   @NotNull
   @Override
   public CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getExecuteInformationManagerCommandSp() {
      return this.executeInformationManagerCommandSp;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Uint32NormFactor1000Message> getAmbientBrightness() {
      return this.ambientBrightness;
   }

   @NotNull
   public ReadableDataPoint<ListOfButtons> getPressedButtons() {
      return this.pressedButtons;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getSiLaLedEnabled() {
      return this.siLaLedEnabled;
   }

   @NotNull
   public ReadableWritableDataPoint<LcdTestModeEnumMessage> getLcdTestMode() {
      return this.lcdTestMode;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<ServiceDue> getServiceDue() {
      return this.serviceDue;
   }

   @NotNull
   public ReadableDataPoint<UByte> getAvailableConfigurationBackupSlots() {
      return this.availableConfigurationBackupSlots;
   }

   @NotNull
   public CallableDataPoint<StoreConfigurationBackupRecordParameters, Boolean> getStoreConfigurationBackupRecord() {
      return this.storeConfigurationBackupRecord;
   }

   @NotNull
   public CallableDataPoint<UByte, ConfigurationBackupRecordNullable> getLoadConfigurationBackupRecord() {
      return this.loadConfigurationBackupRecord;
   }

   @NotNull
   public ReadableSubscribableDataPoint<RemoteControlFeaturePropertiesRelease1> getRemoteControlFeaturePropertiesRelease1() {
      return this.remoteControlFeaturePropertiesRelease1;
   }

   @NotNull
   public ReadableSubscribableDataPoint<RemoteControlFeaturePropertiesRelease2> getRemoteControlFeaturePropertiesRelease2() {
      return this.remoteControlFeaturePropertiesRelease2;
   }

   @NotNull
   public ReadableSubscribableDataPoint<RemoteControlStaticFeatureProperties> getRemoteControlStaticFeatureProperties() {
      return this.remoteControlStaticFeatureProperties;
   }

   @NotNull
   public ReadableSubscribableDataPoint<EShiftAvailable> getEShiftAvailable() {
      return this.eShiftAvailable;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<EShiftAvailableAtSomePoint> getEShiftAvailableAtSomePoint() {
      return this.eShiftAvailableAtSomePoint;
   }

   @NotNull
   public ReadableWritableDataPoint<DeviceInformationNullable> getCanEShiftDeviceInformation() {
      return this.canEShiftDeviceInformation;
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   static {
      Logger var10000 = LoggerFactory.getLogger(Companion.getClass());
      Intrinsics.checkNotNullExpressionValue(var10000, "getLogger(this::class.java)");
      LOGGER = var10000;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/RemoteControlMessageBusWrapper$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "getLOGGER",
            "()Lorg/slf4j/Logger;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Logger getLOGGER() {
         return RemoteControlMessageBusWrapper.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
