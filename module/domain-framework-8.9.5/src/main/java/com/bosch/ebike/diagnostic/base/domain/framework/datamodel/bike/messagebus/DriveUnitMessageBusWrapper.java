package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.messagebus;

import com.bosch.ebike.bes3.messagebus.ApplicationIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf4ActiveAssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.ArrayOf5Uint32;
import com.bosch.ebike.bes3.messagebus.ArrayOf8AssistModeIdentifier;
import com.bosch.ebike.bes3.messagebus.AssistModeInformationNullable;
import com.bosch.ebike.bes3.messagebus.AssistModeLongNames;
import com.bosch.ebike.bes3.messagebus.AssistModeShortNames;
import com.bosch.ebike.bes3.messagebus.AssistModeStatisticsNullable;
import com.bosch.ebike.bes3.messagebus.BikeCategoryConfiguration;
import com.bosch.ebike.bes3.messagebus.BikeCategoryEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.BikeLightConfigurationOem;
import com.bosch.ebike.bes3.messagebus.ComponentLockConfiguration;
import com.bosch.ebike.bes3.messagebus.ConfigId;
import com.bosch.ebike.bes3.messagebus.DateDDMMYYYY;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease1;
import com.bosch.ebike.bes3.messagebus.DriveUnitFeaturePropertiesRelease2;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.ExtendedBikeSpeed;
import com.bosch.ebike.bes3.messagebus.IdentifierAvailableApplication;
import com.bosch.ebike.bes3.messagebus.MaximumAvailableMotorTorque;
import com.bosch.ebike.bes3.messagebus.MotorPowerConfiguration;
import com.bosch.ebike.bes3.messagebus.MultiPurposePortConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.OemMultiPurposePortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemPortConfiguration;
import com.bosch.ebike.bes3.messagebus.OemSpeedSourceConfiguration;
import com.bosch.ebike.bes3.messagebus.PartNumber;
import com.bosch.ebike.bes3.messagebus.ProductCode;
import com.bosch.ebike.bes3.messagebus.ProductName;
import com.bosch.ebike.bes3.messagebus.ProductionPlantCode;
import com.bosch.ebike.bes3.messagebus.RearWheelCircumferenceUserLimits;
import com.bosch.ebike.bes3.messagebus.RideStatistics;
import com.bosch.ebike.bes3.messagebus.SafeUint16NormFactor10;
import com.bosch.ebike.bes3.messagebus.SerialNumber;
import com.bosch.ebike.bes3.messagebus.SetUdamValuesParameters;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.SpeedManipulationStatus;
import com.bosch.ebike.bes3.messagebus.SpeedSourceConfigurationEnumMessage;
import com.bosch.ebike.bes3.messagebus.StartAssistModeConfigurationOem;
import com.bosch.ebike.bes3.messagebus.StartAssistModePositionEnumMessage;
import com.bosch.ebike.bes3.messagebus.String200Message;
import com.bosch.ebike.bes3.messagebus.String30Message;
import com.bosch.ebike.bes3.messagebus.String40Message;
import com.bosch.ebike.bes3.messagebus.TuningDetectionInformation;
import com.bosch.ebike.bes3.messagebus.UdamLimits;
import com.bosch.ebike.bes3.messagebus.UdamParams;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor100Message;
import com.bosch.ebike.bes3.messagebus.Uint16NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.Uint8NormFactor10Message;
import com.bosch.ebike.bes3.messagebus.UuidNullable;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfiguration;
import com.bosch.ebike.bes3.messagebus.WalkAssistConfigurationOem;
import com.bosch.ebike.messagebus.ArgumentLessCallableDataPoint;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.ReadableDataPoint;
import com.bosch.ebike.messagebus.ReadableSubscribableDataPoint;
import com.bosch.ebike.messagebus.ReadableWritableSubscribableDataPoint;
import com.bosch.ebike.messagebus.MessageBus.DriveUnit;
import com.bosch.ebike.messagebus.gateway.AppGateway;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.util.List;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.UShort;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u009c\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000 \u00a6\u00022\u00020\u0001:\u0002\u00a6\u0002B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u0003X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\bX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0\u001eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR#\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020)0\u001eX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010!R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0010R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0010R\u001a\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001cR\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002040\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\u000bR\u001a\u00106\u001a\b\u0012\u0004\u0012\u0002070\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\u0010R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020:0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0010R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\u0010R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000e0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010\u000bR\u001a\u0010A\u001a\b\u0012\u0004\u0012\u00020\u000e0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010\u000bR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bE\u0010\u000bR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bH\u0010\u0010R\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bK\u0010\u000bR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020M0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bN\u0010\u001cR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020P0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0010R\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bT\u0010\u000bR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bV\u0010\u001cR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bX\u0010\u0010R\"\u0010Y\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\\0[0ZX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b]\u0010^R\u0014\u0010\u0004\u001a\u00020\u0005X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b_\u0010`R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020M0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bb\u0010\u001cR\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bd\u0010\u001cR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020f0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bg\u0010\u001cR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020i0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bj\u0010\u001cR \u0010k\u001a\u000e\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020m0\u001eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bn\u0010!R \u0010o\u001a\u000e\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020m0\u001eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bp\u0010!R \u0010q\u001a\u000e\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020m0\u001eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\br\u0010!R \u0010s\u001a\u000e\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020m0\u001eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bt\u0010!R\u001a\u0010u\u001a\b\u0012\u0004\u0012\u00020v0\u0019X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\bw\u0010\u001cR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\by\u0010\u0010R\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020{0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b|\u0010\u0010R\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020~0\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u0010R\u001d\u0010\u0080\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u0010R#\u0010\u0083\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030\u0084\u00010\u001eX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0085\u0001\u0010!R#\u0010\u0086\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030\u0087\u00010\u001eX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010!R\u001d\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008b\u0001\u0010\u0010R\u001d\u0010\u008c\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008d\u0001\u0010\u0010R\u001c\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\bX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008f\u0001\u0010\u000bR\u001c\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0091\u0001\u0010\u001cR\u001c\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0092\u0001\u0010\u0010R\u001c\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\bX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010\u000bR\u001d\u0010\u0095\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u0010R\u001c\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020M0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u0010R\u001c\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020M0\bX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010\u000bR\u001d\u0010\u009c\u0001\u001a\t\u0012\u0005\u0012\u00030\u009d\u00010\u0019X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009e\u0001\u0010\u001cR\u001c\u0010\u009f\u0001\u001a\b\u0012\u0004\u0012\u00020M0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a0\u0001\u0010\u0010R \u0010\u00a1\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a2\u00010\rX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a3\u0001\u0010\u0010R\u001d\u0010\u00a4\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a5\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a6\u0001\u0010\u0010R\u001d\u0010\u00a7\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a8\u00010\bX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a9\u0001\u0010\u000bR\u001f\u0010\u00aa\u0001\u001a\b\u0012\u0004\u0012\u00020)0\u0019X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ab\u0001\u0010\u001cR\u001c\u0010\u00ac\u0001\u001a\b\u0012\u0004\u0012\u0002040\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ad\u0001\u0010\u0010R\u001d\u0010\u00ae\u0001\u001a\t\u0012\u0005\u0012\u00030\u00af\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b0\u0001\u0010\u0010R\u001c\u0010\u00b1\u0001\u001a\b\u0012\u0004\u0012\u0002040\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b2\u0001\u0010\u0010R\u001c\u0010\u00b3\u0001\u001a\b\u0012\u0004\u0012\u0002040\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b4\u0001\u0010\u0010R\u001c\u0010\u00b5\u0001\u001a\b\u0012\u0004\u0012\u0002040\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b6\u0001\u0010\u0010R\u001d\u0010\u00b7\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00b8\u0001\u0010\u0010R\u001c\u0010\u00b9\u0001\u001a\b\u0012\u0004\u0012\u0002040\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ba\u0001\u0010\u0010R\u001c\u0010\u00bb\u0001\u001a\b\u0012\u0004\u0012\u0002040\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bc\u0001\u0010\u0010R\u001d\u0010\u00bd\u0001\u001a\t\u0012\u0005\u0012\u00030\u00be\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00bf\u0001\u0010\u0010R\u001d\u0010\u00c0\u0001\u001a\t\u0012\u0005\u0012\u00030\u00c1\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c2\u0001\u0010\u0010R\u001d\u0010\u00c3\u0001\u001a\t\u0012\u0005\u0012\u00030\u00c4\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c5\u0001\u0010\u0010R\u001d\u0010\u00c6\u0001\u001a\t\u0012\u0005\u0012\u00030\u00c7\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00c8\u0001\u0010\u0010R \u0010\u00c9\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a2\u00010\u0019X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ca\u0001\u0010\u001cR \u0010\u00cb\u0001\u001a\t\u0012\u0005\u0012\u00030\u00a2\u00010\u0019X\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00cc\u0001\u0010\u001cR\u001c\u0010\u00cd\u0001\u001a\b\u0012\u0004\u0012\u00020~0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ce\u0001\u0010\u0010R\u001d\u0010\u00cf\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d0\u0001\u0010\u0010R\u001d\u0010\u00d1\u0001\u001a\t\u0012\u0005\u0012\u00030\u00d2\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d3\u0001\u0010\u0010R\u001c\u0010\u00d4\u0001\u001a\b\u0012\u0004\u0012\u00020{0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d5\u0001\u0010\u0010R\u001d\u0010\u00d6\u0001\u001a\t\u0012\u0005\u0012\u00030\u00d7\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00d8\u0001\u0010\u0010R\u001d\u0010\u00d9\u0001\u001a\t\u0012\u0005\u0012\u00030\u00da\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00db\u0001\u0010\u0010R\u001c\u0010\u00dc\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00dd\u0001\u0010\u0010R#\u0010\u00de\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030\u00df\u00010\u001eX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e0\u0001\u0010!R#\u0010\u00e1\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030\u00e2\u00010\u001eX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e3\u0001\u0010!R#\u0010\u00e4\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001f\u0012\u0005\u0012\u00030\u00df\u00010\u001eX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e5\u0001\u0010!R\u001d\u0010\u00e6\u0001\u001a\t\u0012\u0005\u0012\u00030\u00e7\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00e8\u0001\u0010\u0010R\u001d\u0010\u00e9\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ea\u00010\bX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00eb\u0001\u0010\u000bR\u001d\u0010\u00ec\u0001\u001a\t\u0012\u0005\u0012\u00030\u00ed\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00ee\u0001\u0010\u0010R\u001c\u0010\u00ef\u0001\u001a\b\u0012\u0004\u0012\u00020~0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00f0\u0001\u0010\u0010R\u001d\u0010\u00f1\u0001\u001a\t\u0012\u0005\u0012\u00030\u0081\u00010\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00f2\u0001\u0010\u0010R\u001c\u0010\u00f3\u0001\u001a\b\u0012\u0004\u0012\u00020,0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00f4\u0001\u0010\u0010R\u001c\u0010\u00f5\u0001\u001a\b\u0012\u0004\u0012\u00020,0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00f6\u0001\u0010\u0010R\u001e\u0010\u00f7\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u00f8\u0001X\u0096\u0004\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00f9\u0001\u0010\u00fa\u0001R\u001e\u0010\u00fb\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0\u00f8\u0001X\u0096\u0004\u00a2\u0006\n\n\u0000\u001a\u0006\b\u00fc\u0001\u0010\u00fa\u0001R\"\u0010\u00fd\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0\u001eX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00fe\u0001\u0010!R\u001d\u0010\u00ff\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00020\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0081\u0002\u0010\u0010R\u001d\u0010\u0082\u0002\u001a\t\u0012\u0005\u0012\u00030\u0083\u00020\u0019X\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0084\u0002\u0010\u001cR\u001d\u0010\u0085\u0002\u001a\t\u0012\u0005\u0012\u00030\u0086\u00020\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0087\u0002\u0010\u0010R#\u0010\u0088\u0002\u001a\u000f\u0012\u0005\u0012\u00030\u0089\u0002\u0012\u0004\u0012\u00020\u000e0\u001eX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008a\u0002\u0010!R\u001c\u0010\u008b\u0002\u001a\b\u0012\u0004\u0012\u00020P0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008c\u0002\u0010\u0010R\u001c\u0010\u008d\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u008e\u0002\u0010\u0010R\u001f\u0010\u008f\u0002\u001a\b\u0012\u0004\u0012\u00020\u00160\rX\u0096\u0004\u00f8\u0001\u0000\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0090\u0002\u0010\u0010R\u001d\u0010\u0091\u0002\u001a\t\u0012\u0005\u0012\u00030\u0092\u00020\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0093\u0002\u0010\u0010R\u001d\u0010\u0094\u0002\u001a\t\u0012\u0005\u0012\u00030\u0095\u00020\bX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0096\u0002\u0010\u000bR\u001d\u0010\u0097\u0002\u001a\t\u0012\u0005\u0012\u00030\u0098\u00020\bX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u0099\u0002\u0010\u000bR\u001d\u0010\u009a\u0002\u001a\t\u0012\u0005\u0012\u00030\u009b\u00020\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009c\u0002\u0010\u0010R\u001d\u0010\u009d\u0002\u001a\t\u0012\u0005\u0012\u00030\u009e\u00020\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u009f\u0002\u0010\u0010R\u001d\u0010\u00a0\u0002\u001a\t\u0012\u0005\u0012\u00030\u00a1\u00020\bX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a2\u0002\u0010\u000bR\u001d\u0010\u00a3\u0002\u001a\t\u0012\u0005\u0012\u00030\u00a4\u00020\rX\u0096\u0004\u00a2\u0006\t\n\u0000\u001a\u0005\b\u00a5\u0002\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u00a7\u0002",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/DriveUnitMessageBusWrapper;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/ComponentMessageBusWrapper;",
         "appGateway",
         "Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "delegate",
         "Lcom/bosch/ebike/messagebus/MessageBus$DriveUnit;",
         "(Lcom/bosch/ebike/messagebus/gateway/AppGateway;Lcom/bosch/ebike/messagebus/MessageBus$DriveUnit;)V",
         "activeAssistModes",
         "Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf4ActiveAssistModeIdentifier;",
         "getActiveAssistModes",
         "()Lcom/bosch/ebike/messagebus/ReadableWritableSubscribableDataPoint;",
         "addingAssistModesLocked",
         "Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "",
         "getAddingAssistModesLocked",
         "()Lcom/bosch/ebike/messagebus/ReadableDataPoint;",
         "alwaysShowBikeSpeedInDisplay",
         "getAlwaysShowBikeSpeedInDisplay",
         "getAppGateway",
         "()Lcom/bosch/ebike/messagebus/gateway/AppGateway;",
         "assistMode",
         "Lkotlin/UByte;",
         "getAssistMode",
         "assistModeColors",
         "Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf5Uint32;",
         "getAssistModeColors",
         "()Lcom/bosch/ebike/messagebus/ReadableSubscribableDataPoint;",
         "assistModeIsOemAdjustable",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/ConfigId;",
         "getAssistModeIsOemAdjustable",
         "()Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "assistModeLongNames",
         "Lcom/bosch/ebike/bes3/messagebus/AssistModeLongNames;",
         "getAssistModeLongNames",
         "assistModeShortNames",
         "Lcom/bosch/ebike/bes3/messagebus/AssistModeShortNames;",
         "getAssistModeShortNames",
         "assistModeStrength",
         "Lkotlin/UInt;",
         "getAssistModeStrength",
         "availableAssistModesLower",
         "Lcom/bosch/ebike/bes3/messagebus/ArrayOf8AssistModeIdentifier;",
         "getAvailableAssistModesLower",
         "availableAssistModesUpper",
         "getAvailableAssistModesUpper",
         "averageRiderCadence",
         "",
         "getAverageRiderCadence",
         "batteryKeyLockNumber",
         "Lcom/bosch/ebike/bes3/messagebus/String30Message;",
         "getBatteryKeyLockNumber",
         "bikeCategory",
         "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryEnumMessage;",
         "getBikeCategory",
         "bikeCategoryConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/BikeCategoryConfiguration;",
         "getBikeCategoryConfiguration",
         "bikeId",
         "Lcom/bosch/ebike/bes3/messagebus/UuidNullable;",
         "getBikeId",
         "bikeLight",
         "getBikeLight",
         "bikeLightAvailable",
         "getBikeLightAvailable",
         "bikeLightConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationEnumMessage;",
         "getBikeLightConfiguration",
         "bikeLightConfigurationOem",
         "Lcom/bosch/ebike/bes3/messagebus/BikeLightConfigurationOem;",
         "getBikeLightConfigurationOem",
         "bikeLightPower",
         "Lcom/bosch/ebike/bes3/messagebus/Uint8NormFactor10Message;",
         "getBikeLightPower",
         "bikeSpeed",
         "Lcom/bosch/ebike/bes3/messagebus/Uint16NormFactor100Message;",
         "getBikeSpeed",
         "bootloaderSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
         "getBootloaderSoftwareVersion",
         "componentLockConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/ComponentLockConfiguration;",
         "getComponentLockConfiguration",
         "componentLocked",
         "getComponentLocked",
         "connectModuleReady",
         "getConnectModuleReady",
         "dataPoints",
         "",
         "Lcom/bosch/ebike/messagebus/DataPoint;",
         "",
         "getDataPoints",
         "()Ljava/util/List;",
         "getDelegate",
         "()Lcom/bosch/ebike/messagebus/MessageBus$DriveUnit;",
         "displayedBikeSpeed",
         "getDisplayedBikeSpeed",
         "distractedRidingAlert",
         "getDistractedRidingAlert",
         "driveUnitFeaturePropertiesRelease1",
         "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease1;",
         "getDriveUnitFeaturePropertiesRelease1",
         "driveUnitFeaturePropertiesRelease2",
         "Lcom/bosch/ebike/bes3/messagebus/DriveUnitFeaturePropertiesRelease2;",
         "getDriveUnitFeaturePropertiesRelease2",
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
         "extendedBikeSpeed",
         "Lcom/bosch/ebike/bes3/messagebus/ExtendedBikeSpeed;",
         "getExtendedBikeSpeed",
         "frontAntiLockBrakeSystemAssembled",
         "getFrontAntiLockBrakeSystemAssembled",
         "gearingSystem",
         "Lcom/bosch/ebike/bes3/messagebus/String40Message;",
         "getGearingSystem",
         "gearshiftApplicationAvailable",
         "Lcom/bosch/ebike/bes3/messagebus/IdentifierAvailableApplication;",
         "getGearshiftApplicationAvailable",
         "gearshiftApplicationRequired",
         "Lcom/bosch/ebike/bes3/messagebus/ApplicationIdentifier;",
         "getGearshiftApplicationRequired",
         "getAssistModeInformation",
         "Lcom/bosch/ebike/bes3/messagebus/AssistModeInformationNullable;",
         "getGetAssistModeInformation",
         "getAssistModeStatistics",
         "Lcom/bosch/ebike/bes3/messagebus/AssistModeStatisticsNullable;",
         "getGetAssistModeStatistics",
         "hardwareSoftwareVersion",
         "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
         "getHardwareSoftwareVersion",
         "hardwareVersion",
         "getHardwareVersion",
         "highPowerPortActive",
         "getHighPowerPortActive",
         "inSoftwareInstallationState",
         "getInSoftwareInstallationState",
         "isSampleSoftware",
         "lowPowerPortActive",
         "getLowPowerPortActive",
         "manufacturingDate",
         "Lcom/bosch/ebike/bes3/messagebus/DateDDMMYYYY;",
         "getManufacturingDate",
         "maximumAssistanceSpeed",
         "getMaximumAssistanceSpeed",
         "maximumAssistanceSpeedIbd",
         "getMaximumAssistanceSpeedIbd",
         "maximumAvailableMotorTorque",
         "Lcom/bosch/ebike/bes3/messagebus/MaximumAvailableMotorTorque;",
         "getMaximumAvailableMotorTorque",
         "maximumGearRatio",
         "getMaximumGearRatio",
         "motorCutOffDistance",
         "Lkotlin/UShort;",
         "getMotorCutOffDistance",
         "motorPowerConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/MotorPowerConfiguration;",
         "getMotorPowerConfiguration",
         "multiPurposePortStatus",
         "Lcom/bosch/ebike/bes3/messagebus/MultiPurposePortConfigurationEnumMessage;",
         "getMultiPurposePortStatus",
         "odometer",
         "getOdometer",
         "oemBikeId",
         "getOemBikeId",
         "oemBikeModelId",
         "Lcom/bosch/ebike/bes3/messagebus/String200Message;",
         "getOemBikeModelId",
         "oemBrandIdentifier",
         "getOemBrandIdentifier",
         "oemBrandName",
         "getOemBrandName",
         "oemFreeTextField",
         "getOemFreeTextField",
         "oemManufacturingDate",
         "getOemManufacturingDate",
         "oemManufacturingLine",
         "getOemManufacturingLine",
         "oemManufacturingLocation",
         "getOemManufacturingLocation",
         "oemMultiPurposePortConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/OemMultiPurposePortConfiguration;",
         "getOemMultiPurposePortConfiguration",
         "oemPortConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/OemPortConfiguration;",
         "getOemPortConfiguration",
         "oemSpeedSourceConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/OemSpeedSourceConfiguration;",
         "getOemSpeedSourceConfiguration",
         "partNumber",
         "Lcom/bosch/ebike/bes3/messagebus/PartNumber;",
         "getPartNumber",
         "powerOnTime",
         "getPowerOnTime",
         "powerOnTimeWithMotorSupport",
         "getPowerOnTimeWithMotorSupport",
         "productApplicationAvailable",
         "getProductApplicationAvailable",
         "productApplicationRequired",
         "getProductApplicationRequired",
         "productCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductCode;",
         "getProductCode",
         "productLine",
         "getProductLine",
         "productName",
         "Lcom/bosch/ebike/bes3/messagebus/ProductName;",
         "getProductName",
         "productionPlantCode",
         "Lcom/bosch/ebike/bes3/messagebus/ProductionPlantCode;",
         "getProductionPlantCode",
         "rangeExtenderReady",
         "getRangeExtenderReady",
         "readUdamDefaultValues",
         "Lcom/bosch/ebike/bes3/messagebus/UdamParams;",
         "getReadUdamDefaultValues",
         "readUdamLimits",
         "Lcom/bosch/ebike/bes3/messagebus/UdamLimits;",
         "getReadUdamLimits",
         "readUdamValues",
         "getReadUdamValues",
         "rearWheelCircumferenceOem",
         "Lcom/bosch/ebike/bes3/messagebus/SafeUint16NormFactor10;",
         "getRearWheelCircumferenceOem",
         "rearWheelCircumferenceUser",
         "Lcom/bosch/ebike/bes3/messagebus/Uint16NormFactor10Message;",
         "getRearWheelCircumferenceUser",
         "rearWheelCircumferenceUserLimits",
         "Lcom/bosch/ebike/bes3/messagebus/RearWheelCircumferenceUserLimits;",
         "getRearWheelCircumferenceUserLimits",
         "regioSpeedApplicationAvailable",
         "getRegioSpeedApplicationAvailable",
         "regioSpeedApplicationRequired",
         "getRegioSpeedApplicationRequired",
         "requiredAssistModesLower",
         "getRequiredAssistModesLower",
         "requiredAssistModesUpper",
         "getRequiredAssistModesUpper",
         "resetRangeCalculation",
         "Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "getResetRangeCalculation",
         "()Lcom/bosch/ebike/messagebus/ArgumentLessCallableDataPoint;",
         "resetRideStatistics",
         "getResetRideStatistics",
         "resetUdamValues",
         "getResetUdamValues",
         "rideStatistics",
         "Lcom/bosch/ebike/bes3/messagebus/RideStatistics;",
         "getRideStatistics",
         "roadSlope",
         "",
         "getRoadSlope",
         "serialNumber",
         "Lcom/bosch/ebike/bes3/messagebus/SerialNumber;",
         "getSerialNumber",
         "setUdamValuesParameters",
         "Lcom/bosch/ebike/bes3/messagebus/SetUdamValuesParameters;",
         "getSetUdamValuesParameters",
         "softwareVersion",
         "getSoftwareVersion",
         "speedBikeSignalLampRequired",
         "getSpeedBikeSignalLampRequired",
         "speedDisplayTolerance",
         "getSpeedDisplayTolerance",
         "speedManipulationStatus",
         "Lcom/bosch/ebike/bes3/messagebus/SpeedManipulationStatus;",
         "getSpeedManipulationStatus",
         "speedSource",
         "Lcom/bosch/ebike/bes3/messagebus/SpeedSourceConfigurationEnumMessage;",
         "getSpeedSource",
         "startAssistModeConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/StartAssistModePositionEnumMessage;",
         "getStartAssistModeConfiguration",
         "startAssistModeConfigurationOem",
         "Lcom/bosch/ebike/bes3/messagebus/StartAssistModeConfigurationOem;",
         "getStartAssistModeConfigurationOem",
         "tuningDetection",
         "Lcom/bosch/ebike/bes3/messagebus/TuningDetectionInformation;",
         "getTuningDetection",
         "walkAssistConfiguration",
         "Lcom/bosch/ebike/bes3/messagebus/WalkAssistConfiguration;",
         "getWalkAssistConfiguration",
         "walkAssistConfigurationOem",
         "Lcom/bosch/ebike/bes3/messagebus/WalkAssistConfigurationOem;",
         "getWalkAssistConfigurationOem",
         "Companion",
         "domain-framework"
   }
)
@ExperimentalUnsignedTypes
public class DriveUnitMessageBusWrapper extends ComponentMessageBusWrapper {
   @NotNull
   public static final DriveUnitMessageBusWrapper.Companion Companion = new DriveUnitMessageBusWrapper.Companion(null);
   @NotNull
   private final AppGateway appGateway;
   @NotNull
   private final DriveUnit delegate;
   @NotNull
   private final List<DataPoint<Object>> dataPoints;
   @NotNull
   private final ReadableDataPoint<ProductCode> productCode;
   @NotNull
   private final ReadableDataPoint<String40Message> productLine;
   @NotNull
   private final ReadableDataPoint<ProductName> productName;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> softwareVersion;
   @NotNull
   private final ReadableDataPoint<Boolean> isSampleSoftware;
   @NotNull
   private final ReadableDataPoint<SoftwareVersion> bootloaderSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareSoftwareVersion;
   @NotNull
   private final ReadableDataPoint<ShortVersion> hardwareVersion;
   @NotNull
   private final ReadableDataPoint<SerialNumber> serialNumber;
   @NotNull
   private final ReadableDataPoint<PartNumber> partNumber;
   @NotNull
   private final ReadableDataPoint<DateDDMMYYYY> manufacturingDate;
   @NotNull
   private final ReadableDataPoint<ProductionPlantCode> productionPlantCode;
   @NotNull
   private final ReadableDataPoint<String30Message> oemBrandIdentifier;
   @NotNull
   private final ReadableDataPoint<String30Message> oemBrandName;
   @NotNull
   private final ReadableDataPoint<String200Message> oemBikeModelId;
   @NotNull
   private final ReadableDataPoint<String30Message> oemBikeId;
   @NotNull
   private final ReadableDataPoint<String30Message> oemManufacturingLocation;
   @NotNull
   private final ReadableDataPoint<String30Message> oemManufacturingLine;
   @NotNull
   private final ReadableDataPoint<DateDDMMYYYY> oemManufacturingDate;
   @NotNull
   private final ReadableDataPoint<String30Message> oemFreeTextField;
   @NotNull
   private final ReadableDataPoint<UuidNullable> bikeId;
   @NotNull
   private final ReadableDataPoint<Uint16NormFactor100Message> maximumGearRatio;
   @NotNull
   private final ReadableDataPoint<String40Message> gearingSystem;
   @NotNull
   private final ReadableDataPoint<StartAssistModeConfigurationOem> startAssistModeConfigurationOem;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<StartAssistModePositionEnumMessage> startAssistModeConfiguration;
   @NotNull
   private final ReadableDataPoint<SafeUint16NormFactor10> rearWheelCircumferenceOem;
   @NotNull
   private final ReadableDataPoint<RearWheelCircumferenceUserLimits> rearWheelCircumferenceUserLimits;
   @NotNull
   private final ReadableDataPoint<Uint16NormFactor100Message> maximumAssistanceSpeed;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> bikeLightAvailable;
   @NotNull
   private final ReadableDataPoint<BikeLightConfigurationOem> bikeLightConfigurationOem;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Uint16NormFactor10Message> rearWheelCircumferenceUser;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<BikeLightConfigurationEnumMessage> bikeLightConfiguration;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Uint8NormFactor10Message> bikeLightPower;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> bikeLight;
   @NotNull
   private final ReadableDataPoint<OemPortConfiguration> oemPortConfiguration;
   @NotNull
   private final ReadableDataPoint<OemMultiPurposePortConfiguration> oemMultiPurposePortConfiguration;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> lowPowerPortActive;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Boolean> highPowerPortActive;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<MultiPurposePortConfigurationEnumMessage> multiPurposePortStatus;
   @NotNull
   private final ReadableDataPoint<ApplicationIdentifier> productApplicationRequired;
   @NotNull
   private final ReadableDataPoint<IdentifierAvailableApplication> productApplicationAvailable;
   @NotNull
   private final ReadableDataPoint<ApplicationIdentifier> gearshiftApplicationRequired;
   @NotNull
   private final ReadableDataPoint<IdentifierAvailableApplication> gearshiftApplicationAvailable;
   @NotNull
   private final ReadableDataPoint<ApplicationIdentifier> regioSpeedApplicationRequired;
   @NotNull
   private final ReadableDataPoint<IdentifierAvailableApplication> regioSpeedApplicationAvailable;
   @NotNull
   private final ReadableDataPoint<ArrayOf8AssistModeIdentifier> requiredAssistModesLower;
   @NotNull
   private final ReadableDataPoint<ArrayOf8AssistModeIdentifier> requiredAssistModesUpper;
   @NotNull
   private final ReadableDataPoint<Boolean> addingAssistModesLocked;
   @NotNull
   private final ReadableDataPoint<OemSpeedSourceConfiguration> oemSpeedSourceConfiguration;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<SpeedSourceConfigurationEnumMessage> speedSource;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<Uint16NormFactor100Message> maximumAssistanceSpeedIbd;
   @NotNull
   private final ReadableDataPoint<BikeCategoryEnumMessage> bikeCategory;
   @NotNull
   private final ReadableDataPoint<BikeCategoryConfiguration> bikeCategoryConfiguration;
   @NotNull
   private final ReadableDataPoint<WalkAssistConfigurationOem> walkAssistConfigurationOem;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<WalkAssistConfiguration> walkAssistConfiguration;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<String30Message> batteryKeyLockNumber;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<ArrayOf4ActiveAssistModeIdentifier> activeAssistModes;
   @NotNull
   private final ReadableDataPoint<ArrayOf8AssistModeIdentifier> availableAssistModesUpper;
   @NotNull
   private final ReadableDataPoint<ArrayOf8AssistModeIdentifier> availableAssistModesLower;
   @NotNull
   private final ReadableDataPoint<MotorPowerConfiguration> motorPowerConfiguration;
   @NotNull
   private final ReadableDataPoint<UShort> motorCutOffDistance;
   @NotNull
   private final CallableDataPoint<ConfigId, UdamParams> readUdamValues;
   @NotNull
   private final CallableDataPoint<ConfigId, UdamParams> readUdamDefaultValues;
   @NotNull
   private final CallableDataPoint<ConfigId, UdamLimits> readUdamLimits;
   @NotNull
   private final CallableDataPoint<SetUdamValuesParameters, Boolean> setUdamValuesParameters;
   @NotNull
   private final CallableDataPoint<ConfigId, Boolean> resetUdamValues;
   @NotNull
   private final ArgumentLessCallableDataPoint<Boolean> resetRangeCalculation;
   @NotNull
   private final ReadableDataPoint<Boolean> connectModuleReady;
   @NotNull
   private final ReadableDataPoint<Boolean> rangeExtenderReady;
   @NotNull
   private final ReadableSubscribableDataPoint<Uint16NormFactor100Message> bikeSpeed;
   @NotNull
   private final ReadableSubscribableDataPoint<MaximumAvailableMotorTorque> maximumAvailableMotorTorque;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<UByte> assistMode;
   @NotNull
   private final ReadableSubscribableDataPoint<AssistModeShortNames> assistModeShortNames;
   @NotNull
   private final ReadableSubscribableDataPoint<AssistModeLongNames> assistModeLongNames;
   @NotNull
   private final ReadableSubscribableDataPoint<ArrayOf5Uint32> assistModeColors;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> distractedRidingAlert;
   @NotNull
   private final ReadableSubscribableDataPoint<UInt> odometer;
   @NotNull
   private final ReadableSubscribableDataPoint<Byte> roadSlope;
   @NotNull
   private final ReadableSubscribableDataPoint<UShort> powerOnTime;
   @NotNull
   private final ReadableSubscribableDataPoint<UShort> powerOnTimeWithMotorSupport;
   @NotNull
   private final ReadableDataPoint<Boolean> alwaysShowBikeSpeedInDisplay;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> componentLocked;
   @NotNull
   private final ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> componentLockConfiguration;
   @NotNull
   private final ReadableDataPoint<RideStatistics> rideStatistics;
   @NotNull
   private final ReadableSubscribableDataPoint<Short> averageRiderCadence;
   @NotNull
   private final ArgumentLessCallableDataPoint<Boolean> resetRideStatistics;
   @NotNull
   private final ReadableDataPoint<TuningDetectionInformation> tuningDetection;
   @NotNull
   private final ReadableDataPoint<Boolean> frontAntiLockBrakeSystemAssembled;
   @NotNull
   private final ReadableSubscribableDataPoint<Boolean> inSoftwareInstallationState;
   @NotNull
   private final ReadableDataPoint<UByte> speedDisplayTolerance;
   @NotNull
   private final ReadableDataPoint<Boolean> speedBikeSignalLampRequired;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandBosch;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandIbd;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandOem;
   @NotNull
   private final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> executeInformationManagerCommandSp;
   @NotNull
   private final CallableDataPoint<ConfigId, AssistModeInformationNullable> getAssistModeInformation;
   @NotNull
   private final CallableDataPoint<ConfigId, AssistModeStatisticsNullable> getAssistModeStatistics;
   @NotNull
   private final CallableDataPoint<ConfigId, UInt> assistModeStrength;
   @NotNull
   private final CallableDataPoint<ConfigId, Boolean> assistModeIsOemAdjustable;
   @NotNull
   private final ReadableDataPoint<SpeedManipulationStatus> speedManipulationStatus;
   @NotNull
   private final ReadableSubscribableDataPoint<Uint16NormFactor100Message> displayedBikeSpeed;
   @NotNull
   private final ReadableSubscribableDataPoint<ExtendedBikeSpeed> extendedBikeSpeed;
   @NotNull
   private final ReadableSubscribableDataPoint<DriveUnitFeaturePropertiesRelease1> driveUnitFeaturePropertiesRelease1;
   @NotNull
   private final ReadableSubscribableDataPoint<DriveUnitFeaturePropertiesRelease2> driveUnitFeaturePropertiesRelease2;
   @NotNull
   private static final Logger LOGGER;

   @Inject
   public DriveUnitMessageBusWrapper(@NotNull AppGateway appGateway, @NotNull DriveUnit delegate) {
      super();
      Intrinsics.checkNotNullParameter(appGateway, "appGateway");
      Intrinsics.checkNotNullParameter(delegate, "delegate");
      this.appGateway = appGateway;
      this.delegate = delegate;
      this.dataPoints = this.delegate.getDataPoints();
      this.productCode = this.delegate.getProductCode();
      this.productLine = this.delegate.getProductLine();
      this.productName = this.delegate.getProductName();
      this.softwareVersion = this.delegate.getSoftwareVersion();
      this.isSampleSoftware = this.delegate.isSampleSoftware();
      this.bootloaderSoftwareVersion = this.delegate.getBootloaderSoftwareVersion();
      this.hardwareSoftwareVersion = this.delegate.getHardwareSoftwareVersion();
      this.hardwareVersion = this.delegate.getHardwareVersion();
      this.serialNumber = this.delegate.getSerialNumber();
      this.partNumber = this.delegate.getPartNumber();
      this.manufacturingDate = this.delegate.getManufacturingDate();
      this.productionPlantCode = this.delegate.getProductionPlantCode();
      this.oemBrandIdentifier = this.delegate.getOemBrandIdentifier();
      this.oemBrandName = this.delegate.getOemBrandName();
      this.oemBikeModelId = this.delegate.getOemBikeModelId();
      this.oemBikeId = this.delegate.getOemBikeId();
      this.oemManufacturingLocation = this.delegate.getOemManufacturingLocation();
      this.oemManufacturingLine = this.delegate.getOemManufacturingLine();
      this.oemManufacturingDate = this.delegate.getOemManufacturingDate();
      this.oemFreeTextField = this.delegate.getOemFreeTextField();
      this.bikeId = this.delegate.getBikeId();
      this.maximumGearRatio = this.delegate.getMaximumGearRatio();
      this.gearingSystem = this.delegate.getGearingSystem();
      this.startAssistModeConfigurationOem = this.delegate.getStartAssistModeConfigurationOem();
      this.startAssistModeConfiguration = this.delegate.getStartAssistModeConfiguration();
      this.rearWheelCircumferenceOem = this.delegate.getRearWheelCircumferenceOem();
      this.rearWheelCircumferenceUserLimits = this.delegate.getRearWheelCircumferenceUserLimits();
      this.maximumAssistanceSpeed = this.delegate.getMaximumAssistanceSpeed();
      this.bikeLightAvailable = this.delegate.getBikeLightAvailable();
      this.bikeLightConfigurationOem = this.delegate.getBikeLightConfigurationOem();
      this.rearWheelCircumferenceUser = this.delegate.getRearWheelCircumferenceUser();
      this.bikeLightConfiguration = this.delegate.getBikeLightConfiguration();
      this.bikeLightPower = this.delegate.getBikeLightPower();
      this.bikeLight = this.delegate.getBikeLight();
      this.oemPortConfiguration = this.delegate.getOemPortConfiguration();
      this.oemMultiPurposePortConfiguration = this.delegate.getOemMultiPurposePortConfiguration();
      this.lowPowerPortActive = this.delegate.getLowPowerPortActive();
      this.highPowerPortActive = this.delegate.getHighPowerPortActive();
      this.multiPurposePortStatus = this.delegate.getMultiPurposePortStatus();
      this.productApplicationRequired = this.delegate.getProductApplicationRequired();
      this.productApplicationAvailable = this.delegate.getProductApplicationAvailable();
      this.gearshiftApplicationRequired = this.delegate.getGearshiftApplicationRequired();
      this.gearshiftApplicationAvailable = this.delegate.getGearshiftApplicationAvailable();
      this.regioSpeedApplicationRequired = this.delegate.getRegioSpeedApplicationRequired();
      this.regioSpeedApplicationAvailable = this.delegate.getRegioSpeedApplicationAvailable();
      this.requiredAssistModesLower = this.delegate.getRequiredAssistModesLower();
      this.requiredAssistModesUpper = this.delegate.getRequiredAssistModesUpper();
      this.addingAssistModesLocked = this.delegate.getAddingAssistModesLocked();
      this.oemSpeedSourceConfiguration = this.delegate.getOemSpeedSourceConfiguration();
      this.speedSource = this.delegate.getSpeedSource();
      this.maximumAssistanceSpeedIbd = this.delegate.getMaximumAssistanceSpeedIbd();
      this.bikeCategory = this.delegate.getBikeCategory();
      this.bikeCategoryConfiguration = this.delegate.getBikeCategoryConfiguration();
      this.walkAssistConfigurationOem = this.delegate.getWalkAssistConfigurationOem();
      this.walkAssistConfiguration = this.delegate.getWalkAssistConfiguration();
      this.batteryKeyLockNumber = this.delegate.getBatteryKeyLockNumber();
      this.activeAssistModes = this.delegate.getActiveAssistModes();
      this.availableAssistModesUpper = this.delegate.getAvailableAssistModesUpper();
      this.availableAssistModesLower = this.delegate.getAvailableAssistModesLower();
      this.motorPowerConfiguration = this.delegate.getMotorPowerConfiguration();
      this.motorCutOffDistance = this.delegate.getMotorCutOffDistance();
      this.readUdamValues = this.delegate.getReadUdamValues();
      this.readUdamDefaultValues = this.delegate.getReadUdamDefaultValues();
      this.readUdamLimits = this.delegate.getReadUdamLimits();
      this.setUdamValuesParameters = this.delegate.getSetUdamValuesParameters();
      this.resetUdamValues = this.delegate.getResetUdamValues();
      this.resetRangeCalculation = this.delegate.getResetRangeCalculation();
      this.connectModuleReady = this.delegate.getConnectModuleReady();
      this.rangeExtenderReady = this.delegate.getRangeExtenderReady();
      this.bikeSpeed = this.delegate.getBikeSpeed();
      this.maximumAvailableMotorTorque = this.delegate.getMaximumAvailableMotorTorque();
      this.assistMode = this.delegate.getAssistMode();
      this.assistModeShortNames = this.delegate.getAssistModeShortNames();
      this.assistModeLongNames = this.delegate.getAssistModeLongNames();
      this.assistModeColors = this.delegate.getAssistModeColors();
      this.distractedRidingAlert = this.delegate.getDistractedRidingAlert();
      this.odometer = this.delegate.getOdometer();
      this.roadSlope = this.delegate.getRoadSlope();
      this.powerOnTime = this.delegate.getPowerOnTime();
      this.powerOnTimeWithMotorSupport = this.delegate.getPowerOnTimeWithMotorSupport();
      this.alwaysShowBikeSpeedInDisplay = this.delegate.getAlwaysShowBikeSpeedInDisplay();
      this.componentLocked = this.delegate.getComponentLocked();
      this.componentLockConfiguration = this.delegate.getComponentLockConfiguration();
      this.rideStatistics = this.delegate.getRideStatistics();
      this.averageRiderCadence = this.delegate.getAverageRiderCadence();
      this.resetRideStatistics = this.delegate.getResetRideStatistics();
      this.tuningDetection = this.delegate.getTuningDetection();
      this.frontAntiLockBrakeSystemAssembled = this.delegate.getFrontAntiLockBrakeSystemAssembled();
      this.inSoftwareInstallationState = this.delegate.getInSoftwareInstallationState();
      this.speedDisplayTolerance = this.delegate.getSpeedDisplayTolerance();
      this.speedBikeSignalLampRequired = this.delegate.getSpeedBikeSignalLampRequired();
      this.executeInformationManagerCommandBosch = this.delegate.getExecuteInformationManagerCommandBosch();
      this.executeInformationManagerCommandIbd = this.delegate.getExecuteInformationManagerCommandIbd();
      this.executeInformationManagerCommandOem = this.delegate.getExecuteInformationManagerCommandOem();
      this.executeInformationManagerCommandSp = this.delegate.getExecuteInformationManagerCommandSp();
      this.getAssistModeInformation = this.delegate.getGetAssistModeInformation();
      this.getAssistModeStatistics = this.delegate.getGetAssistModeStatistics();
      this.assistModeStrength = this.delegate.getAssistModeStrength();
      this.assistModeIsOemAdjustable = this.delegate.getAssistModeIsOemAdjustable();
      this.speedManipulationStatus = this.delegate.getSpeedManipulationStatus();
      this.displayedBikeSpeed = this.delegate.getDisplayedBikeSpeed();
      this.extendedBikeSpeed = this.delegate.getExtendedBikeSpeed();
      this.driveUnitFeaturePropertiesRelease1 = this.delegate.getDriveUnitFeaturePropertiesRelease1();
      this.driveUnitFeaturePropertiesRelease2 = this.delegate.getDriveUnitFeaturePropertiesRelease2();
   }

   @NotNull
   protected final AppGateway getAppGateway() {
      return this.appGateway;
   }

   @NotNull
   protected final DriveUnit getDelegate() {
      return this.delegate;
   }

   @NotNull
   @Override
   public List<DataPoint<Object>> getDataPoints() {
      return this.dataPoints;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ProductCode> getProductCode() {
      return this.productCode;
   }

   @NotNull
   public ReadableDataPoint<String40Message> getProductLine() {
      return this.productLine;
   }

   @NotNull
   @Override
   public ReadableDataPoint<ProductName> getProductName() {
      return this.productName;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SoftwareVersion> getSoftwareVersion() {
      return this.softwareVersion;
   }

   @NotNull
   @Override
   public ReadableDataPoint<Boolean> isSampleSoftware() {
      return this.isSampleSoftware;
   }

   @NotNull
   @Override
   public ReadableDataPoint<SoftwareVersion> getBootloaderSoftwareVersion() {
      return this.bootloaderSoftwareVersion;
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
   public ReadableDataPoint<DateDDMMYYYY> getManufacturingDate() {
      return this.manufacturingDate;
   }

   @NotNull
   public ReadableDataPoint<ProductionPlantCode> getProductionPlantCode() {
      return this.productionPlantCode;
   }

   @NotNull
   public ReadableDataPoint<String30Message> getOemBrandIdentifier() {
      return this.oemBrandIdentifier;
   }

   @NotNull
   public ReadableDataPoint<String30Message> getOemBrandName() {
      return this.oemBrandName;
   }

   @NotNull
   public ReadableDataPoint<String200Message> getOemBikeModelId() {
      return this.oemBikeModelId;
   }

   @NotNull
   public ReadableDataPoint<String30Message> getOemBikeId() {
      return this.oemBikeId;
   }

   @NotNull
   public ReadableDataPoint<String30Message> getOemManufacturingLocation() {
      return this.oemManufacturingLocation;
   }

   @NotNull
   public ReadableDataPoint<String30Message> getOemManufacturingLine() {
      return this.oemManufacturingLine;
   }

   @NotNull
   public ReadableDataPoint<DateDDMMYYYY> getOemManufacturingDate() {
      return this.oemManufacturingDate;
   }

   @NotNull
   public ReadableDataPoint<String30Message> getOemFreeTextField() {
      return this.oemFreeTextField;
   }

   @NotNull
   public ReadableDataPoint<UuidNullable> getBikeId() {
      return this.bikeId;
   }

   @NotNull
   public ReadableDataPoint<Uint16NormFactor100Message> getMaximumGearRatio() {
      return this.maximumGearRatio;
   }

   @NotNull
   public ReadableDataPoint<String40Message> getGearingSystem() {
      return this.gearingSystem;
   }

   @NotNull
   public ReadableDataPoint<StartAssistModeConfigurationOem> getStartAssistModeConfigurationOem() {
      return this.startAssistModeConfigurationOem;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<StartAssistModePositionEnumMessage> getStartAssistModeConfiguration() {
      return this.startAssistModeConfiguration;
   }

   @NotNull
   public ReadableDataPoint<SafeUint16NormFactor10> getRearWheelCircumferenceOem() {
      return this.rearWheelCircumferenceOem;
   }

   @NotNull
   public ReadableDataPoint<RearWheelCircumferenceUserLimits> getRearWheelCircumferenceUserLimits() {
      return this.rearWheelCircumferenceUserLimits;
   }

   @NotNull
   public ReadableDataPoint<Uint16NormFactor100Message> getMaximumAssistanceSpeed() {
      return this.maximumAssistanceSpeed;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getBikeLightAvailable() {
      return this.bikeLightAvailable;
   }

   @NotNull
   public ReadableDataPoint<BikeLightConfigurationOem> getBikeLightConfigurationOem() {
      return this.bikeLightConfigurationOem;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Uint16NormFactor10Message> getRearWheelCircumferenceUser() {
      return this.rearWheelCircumferenceUser;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<BikeLightConfigurationEnumMessage> getBikeLightConfiguration() {
      return this.bikeLightConfiguration;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Uint8NormFactor10Message> getBikeLightPower() {
      return this.bikeLightPower;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getBikeLight() {
      return this.bikeLight;
   }

   @NotNull
   public ReadableDataPoint<OemPortConfiguration> getOemPortConfiguration() {
      return this.oemPortConfiguration;
   }

   @NotNull
   public ReadableDataPoint<OemMultiPurposePortConfiguration> getOemMultiPurposePortConfiguration() {
      return this.oemMultiPurposePortConfiguration;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getLowPowerPortActive() {
      return this.lowPowerPortActive;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Boolean> getHighPowerPortActive() {
      return this.highPowerPortActive;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<MultiPurposePortConfigurationEnumMessage> getMultiPurposePortStatus() {
      return this.multiPurposePortStatus;
   }

   @NotNull
   public ReadableDataPoint<ApplicationIdentifier> getProductApplicationRequired() {
      return this.productApplicationRequired;
   }

   @NotNull
   public ReadableDataPoint<IdentifierAvailableApplication> getProductApplicationAvailable() {
      return this.productApplicationAvailable;
   }

   @NotNull
   public ReadableDataPoint<ApplicationIdentifier> getGearshiftApplicationRequired() {
      return this.gearshiftApplicationRequired;
   }

   @NotNull
   public ReadableDataPoint<IdentifierAvailableApplication> getGearshiftApplicationAvailable() {
      return this.gearshiftApplicationAvailable;
   }

   @NotNull
   public ReadableDataPoint<ApplicationIdentifier> getRegioSpeedApplicationRequired() {
      return this.regioSpeedApplicationRequired;
   }

   @NotNull
   public ReadableDataPoint<IdentifierAvailableApplication> getRegioSpeedApplicationAvailable() {
      return this.regioSpeedApplicationAvailable;
   }

   @NotNull
   public ReadableDataPoint<ArrayOf8AssistModeIdentifier> getRequiredAssistModesLower() {
      return this.requiredAssistModesLower;
   }

   @NotNull
   public ReadableDataPoint<ArrayOf8AssistModeIdentifier> getRequiredAssistModesUpper() {
      return this.requiredAssistModesUpper;
   }

   @NotNull
   public ReadableDataPoint<Boolean> getAddingAssistModesLocked() {
      return this.addingAssistModesLocked;
   }

   @NotNull
   public ReadableDataPoint<OemSpeedSourceConfiguration> getOemSpeedSourceConfiguration() {
      return this.oemSpeedSourceConfiguration;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<SpeedSourceConfigurationEnumMessage> getSpeedSource() {
      return this.speedSource;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<Uint16NormFactor100Message> getMaximumAssistanceSpeedIbd() {
      return this.maximumAssistanceSpeedIbd;
   }

   @NotNull
   public ReadableDataPoint<BikeCategoryEnumMessage> getBikeCategory() {
      return this.bikeCategory;
   }

   @NotNull
   public ReadableDataPoint<BikeCategoryConfiguration> getBikeCategoryConfiguration() {
      return this.bikeCategoryConfiguration;
   }

   @NotNull
   public ReadableDataPoint<WalkAssistConfigurationOem> getWalkAssistConfigurationOem() {
      return this.walkAssistConfigurationOem;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<WalkAssistConfiguration> getWalkAssistConfiguration() {
      return this.walkAssistConfiguration;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<String30Message> getBatteryKeyLockNumber() {
      return this.batteryKeyLockNumber;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<ArrayOf4ActiveAssistModeIdentifier> getActiveAssistModes() {
      return this.activeAssistModes;
   }

   @NotNull
   public ReadableDataPoint<ArrayOf8AssistModeIdentifier> getAvailableAssistModesUpper() {
      return this.availableAssistModesUpper;
   }

   @NotNull
   public ReadableDataPoint<ArrayOf8AssistModeIdentifier> getAvailableAssistModesLower() {
      return this.availableAssistModesLower;
   }

   @NotNull
   public ReadableDataPoint<MotorPowerConfiguration> getMotorPowerConfiguration() {
      return this.motorPowerConfiguration;
   }

   @NotNull
   public ReadableDataPoint<UShort> getMotorCutOffDistance() {
      return this.motorCutOffDistance;
   }

   @NotNull
   public CallableDataPoint<ConfigId, UdamParams> getReadUdamValues() {
      return this.readUdamValues;
   }

   @NotNull
   public CallableDataPoint<ConfigId, UdamParams> getReadUdamDefaultValues() {
      return this.readUdamDefaultValues;
   }

   @NotNull
   public CallableDataPoint<ConfigId, UdamLimits> getReadUdamLimits() {
      return this.readUdamLimits;
   }

   @NotNull
   public CallableDataPoint<SetUdamValuesParameters, Boolean> getSetUdamValuesParameters() {
      return this.setUdamValuesParameters;
   }

   @NotNull
   public CallableDataPoint<ConfigId, Boolean> getResetUdamValues() {
      return this.resetUdamValues;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Boolean> getResetRangeCalculation() {
      return this.resetRangeCalculation;
   }

   @NotNull
   public ReadableDataPoint<Boolean> getConnectModuleReady() {
      return this.connectModuleReady;
   }

   @NotNull
   public ReadableDataPoint<Boolean> getRangeExtenderReady() {
      return this.rangeExtenderReady;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Uint16NormFactor100Message> getBikeSpeed() {
      return this.bikeSpeed;
   }

   @NotNull
   public ReadableSubscribableDataPoint<MaximumAvailableMotorTorque> getMaximumAvailableMotorTorque() {
      return this.maximumAvailableMotorTorque;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<UByte> getAssistMode() {
      return this.assistMode;
   }

   @NotNull
   public ReadableSubscribableDataPoint<AssistModeShortNames> getAssistModeShortNames() {
      return this.assistModeShortNames;
   }

   @NotNull
   public ReadableSubscribableDataPoint<AssistModeLongNames> getAssistModeLongNames() {
      return this.assistModeLongNames;
   }

   @NotNull
   public ReadableSubscribableDataPoint<ArrayOf5Uint32> getAssistModeColors() {
      return this.assistModeColors;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getDistractedRidingAlert() {
      return this.distractedRidingAlert;
   }

   @NotNull
   public ReadableSubscribableDataPoint<UInt> getOdometer() {
      return this.odometer;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Byte> getRoadSlope() {
      return this.roadSlope;
   }

   @NotNull
   public ReadableSubscribableDataPoint<UShort> getPowerOnTime() {
      return this.powerOnTime;
   }

   @NotNull
   public ReadableSubscribableDataPoint<UShort> getPowerOnTimeWithMotorSupport() {
      return this.powerOnTimeWithMotorSupport;
   }

   @NotNull
   public ReadableDataPoint<Boolean> getAlwaysShowBikeSpeedInDisplay() {
      return this.alwaysShowBikeSpeedInDisplay;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getComponentLocked() {
      return this.componentLocked;
   }

   @NotNull
   public ReadableWritableSubscribableDataPoint<ComponentLockConfiguration> getComponentLockConfiguration() {
      return this.componentLockConfiguration;
   }

   @NotNull
   public ReadableDataPoint<RideStatistics> getRideStatistics() {
      return this.rideStatistics;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Short> getAverageRiderCadence() {
      return this.averageRiderCadence;
   }

   @NotNull
   public ArgumentLessCallableDataPoint<Boolean> getResetRideStatistics() {
      return this.resetRideStatistics;
   }

   @NotNull
   public ReadableDataPoint<TuningDetectionInformation> getTuningDetection() {
      return this.tuningDetection;
   }

   @NotNull
   public ReadableDataPoint<Boolean> getFrontAntiLockBrakeSystemAssembled() {
      return this.frontAntiLockBrakeSystemAssembled;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Boolean> getInSoftwareInstallationState() {
      return this.inSoftwareInstallationState;
   }

   @NotNull
   public ReadableDataPoint<UByte> getSpeedDisplayTolerance() {
      return this.speedDisplayTolerance;
   }

   @NotNull
   public ReadableDataPoint<Boolean> getSpeedBikeSignalLampRequired() {
      return this.speedBikeSignalLampRequired;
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
   public CallableDataPoint<ConfigId, AssistModeInformationNullable> getGetAssistModeInformation() {
      return this.getAssistModeInformation;
   }

   @NotNull
   public CallableDataPoint<ConfigId, AssistModeStatisticsNullable> getGetAssistModeStatistics() {
      return this.getAssistModeStatistics;
   }

   @NotNull
   public CallableDataPoint<ConfigId, UInt> getAssistModeStrength() {
      return this.assistModeStrength;
   }

   @NotNull
   public CallableDataPoint<ConfigId, Boolean> getAssistModeIsOemAdjustable() {
      return this.assistModeIsOemAdjustable;
   }

   @NotNull
   public ReadableDataPoint<SpeedManipulationStatus> getSpeedManipulationStatus() {
      return this.speedManipulationStatus;
   }

   @NotNull
   public ReadableSubscribableDataPoint<Uint16NormFactor100Message> getDisplayedBikeSpeed() {
      return this.displayedBikeSpeed;
   }

   @NotNull
   public ReadableSubscribableDataPoint<ExtendedBikeSpeed> getExtendedBikeSpeed() {
      return this.extendedBikeSpeed;
   }

   @NotNull
   public ReadableSubscribableDataPoint<DriveUnitFeaturePropertiesRelease1> getDriveUnitFeaturePropertiesRelease1() {
      return this.driveUnitFeaturePropertiesRelease1;
   }

   @NotNull
   public ReadableSubscribableDataPoint<DriveUnitFeaturePropertiesRelease2> getDriveUnitFeaturePropertiesRelease2() {
      return this.driveUnitFeaturePropertiesRelease2;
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
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/messagebus/DriveUnitMessageBusWrapper$Companion;",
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
         return DriveUnitMessageBusWrapper.access$getLOGGER$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
