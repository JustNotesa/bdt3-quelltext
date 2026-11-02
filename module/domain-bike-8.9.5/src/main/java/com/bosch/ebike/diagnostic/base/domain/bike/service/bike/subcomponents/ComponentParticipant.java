package com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents;

import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandParameters;
import com.bosch.ebike.bes3.messagebus.ExecuteInformationManagerCommandReturn;
import com.bosch.ebike.bes3.messagebus.IssueDataFrame;
import com.bosch.ebike.bes3.messagebus.IssueId;
import com.bosch.ebike.bes3.messagebus.ShortVersion;
import com.bosch.ebike.bes3.messagebus.SoftwareVersion;
import com.bosch.ebike.bes3.messagebus.UdsIdentificationData;
import com.bosch.ebike.bes3.messagebus.DiagnosticCommandEnumType.DiagnosticCommandEnum;
import com.bosch.ebike.bes3.messagebus.DiagnosticReturnValueEnumType.DiagnosticReturnValueEnum;
import com.bosch.ebike.diagnostic.base.domain.bike.util.mapping.AbstractProductCodeTypeVariantMapper;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Bike;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.IdentificationData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.BikeDataPoint;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentDataPoints;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.ComponentRuntimeState;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.MainUseCase;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Product;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.Component.Errors.InformationManagerError;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.session.UserAddress.DataPoints.CurrentRole;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BikeComponentIssueMetaData;
import com.bosch.ebike.diagnostic.base.domain.service.common.issues.IssueDetailsProvider;
import com.bosch.ebike.diagnostic.common.bus.DataPoint;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Forbidden;
import com.bosch.ebike.diagnostic.common.common.data.BikeGeneration;
import com.bosch.ebike.diagnostic.common.common.data.EConnectedState;
import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import com.bosch.ebike.diagnostic.common.common.data.TypeVariant.TYPE_VARIANT;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.either.KEitherUtilsKt;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.util.SemverUtils;
import com.bosch.ebike.diagnostic.domain.systemstate.context.Context;
import com.bosch.ebike.diagnostic.feature.permissions.api.PermissionsService;
import com.bosch.ebike.diagnostic.feature.permissions.api.data.Permission;
import com.bosch.ebike.messagebus.CallableDataPoint;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.time.DateTimeException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt;
import kotlin.text.CharsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.apache.commons.codec.binary.Base64;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00de\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 o*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001oB/\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\u0016\u001a\u00020\u0017H\u0014J\b\u0010\u0018\u001a\u00020\u0017H\u0014J\b\u0010\u0019\u001a\u00020\u0017H\u0014J\b\u0010\u001a\u001a\u00020\u0017H\u0014J\b\u0010\u001b\u001a\u00020\u0017H&J\b\u0010\u001c\u001a\u00020\u0017H\u0016J\b\u0010\u001d\u001a\u00020\u0017H\u0002J\u0016\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J\u0016\u0010#\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002J \u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0%2\u0006\u0010)\u001a\u00020*J\u001a\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0%H\u0002J \u0010,\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0%2\u0006\u0010-\u001a\u00020.J(\u0010/\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0%2\u0006\u00100\u001a\u0002012\u0006\u0010)\u001a\u00020*J \u00102\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0%2\u0006\u0010)\u001a\u00020*J(\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0%2\u0006\u00104\u001a\u0002052\u0006\u0010)\u001a\u00020*J\u0018\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001f0&0%J0\u00107\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001f0&2\f\u00108\u001a\b\u0012\u0004\u0012\u00020.0\u00062\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:J\b\u0010<\u001a\u00020\u001fH\u0014J\b\u0010=\u001a\u00020\u001fH\u0014J$\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00060%2\u0006\u0010@\u001a\u00020*2\u0006\u0010A\u001a\u000205H\u0002J$\u0010B\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00060%2\u0006\u0010@\u001a\u00020*2\u0006\u0010A\u001a\u000205H\u0002J\u001e\u0010C\u001a\u0018\u0012\u0004\u0012\u00020'\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070D0&H\u0002J\u0010\u0010E\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010FH\u0014J.\u0010H\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&0%0\u00062\f\u00108\u001a\b\u0012\u0004\u0012\u00020.0\u0006H\u0002J#\u0010I\u001a\u0004\u0018\u0001HJ\"\u0004\b\u0001\u0010J2\f\u0010K\u001a\b\u0012\u0004\u0012\u0002HJ0\u0007H\u0014\u00a2\u0006\u0002\u0010LJ\u000e\u0010M\u001a\b\u0012\u0004\u0012\u00020O0NH$J\u0014\u0010P\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020Q0&H\u0002J\u001a\u0010R\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020(0S2\u0006\u0010)\u001a\u00020*J(\u0010T\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020'\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00060&0%2\u0006\u0010@\u001a\u00020*H\u0002Jd\u0010U\u001a\u00020\u001f2\f\u00108\u001a\b\u0012\u0004\u0012\u00020.0\u00062\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0016\u0010V\u001a\u0012\u0012\u0004\u0012\u00020.0Wj\b\u0012\u0004\u0012\u00020.`X2\u0016\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020.0Wj\b\u0012\u0004\u0012\u00020.`X2\f\u0010Z\u001a\b\u0012\u0004\u0012\u00020(0\u0006H\u0002J\b\u0010[\u001a\u00020\u0017H\u0002J\b\u0010\\\u001a\u00020\u001fH\u0014J\b\u0010]\u001a\u00020\u001fH\u0014J\u0016\u0010^\u001a\u00020\u001f2\f\u0010_\u001a\b\u0012\u0004\u0012\u00020`0DH\u0014J\u000e\u0010a\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016J\b\u0010b\u001a\u00020\u001fH\u0002J\b\u0010c\u001a\u00020\u001fH\u0002J\u0006\u0010d\u001a\u00020\u001fJ\b\u0010e\u001a\u00020\u001fH\u0014J\b\u0010f\u001a\u00020\u001fH\u0014J\u001a\u0010g\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020*2\u0006\u0010h\u001a\u00020iH\u0002J\u000e\u0010j\u001a\u00020i2\u0006\u0010k\u001a\u00020(J\b\u0010l\u001a\u00020\u001fH\u0004J\u0010\u0010m\u001a\u00020\u001f2\u0006\u0010n\u001a\u00020OH\u0002R\u001e\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00068TX\u0094\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u00138\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\u00158\u0002@\u0002X\u0083.\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006p",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ComponentParticipant;",
         "A",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ProductParticipant;",
         "baseAddress",
         "additionalDataPointTypes",
         "",
         "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
         "productCodeTypeVariantMapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AbstractProductCodeTypeVariantMapper;",
         "componentAddresses",
         "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ComponentAddresses;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;Ljava/util/List;Lcom/bosch/ebike/diagnostic/base/domain/bike/util/mapping/AbstractProductCodeTypeVariantMapper;Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ComponentAddresses;)V",
         "dataPointsForClearOnConnectionLoss",
         "getDataPointsForClearOnConnectionLoss",
         "()Ljava/util/List;",
         "defaultTypeVariant",
         "Lcom/bosch/ebike/diagnostic/common/common/data/TypeVariant$TYPE_VARIANT;",
         "issueDetailsProvider",
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueDetailsProvider;",
         "permissionsService",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/PermissionsService;",
         "componentIsInFlightMode",
         "",
         "componentIsInactive",
         "componentIsLocked",
         "componentIsManipulated",
         "componentIsMissing",
         "componentIsNotConfigured",
         "componentIsUnprogrammed",
         "computeConnectedRuntimeStates",
         "",
         "result",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentRuntimeState;",
         "computeNotConnectedRuntimeStates",
         "createBlockReportingFuture",
         "Ljava/util/concurrent/CompletableFuture;",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
         "currentRole",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
         "createDeleteAllIssuesFuture",
         "createDeleteIssueFuture",
         "issueIdHex",
         "",
         "createInfoManagerFuture",
         "params",
         "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandParameters;",
         "createIssueCountFuture",
         "createReadIssueByNumberFuture",
         "i",
         "",
         "deleteAllIssues",
         "deleteIssues",
         "issueIds",
         "onSuccess",
         "Ljava/lang/Runnable;",
         "onError",
         "determineTypeVariant",
         "doInit",
         "fetchIssuesByIndex",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
         "role",
         "noOfIssues",
         "fetchIssuesByIndexRaw",
         "getAllDatapoints",
         "",
         "getBootloaderStateDataPoint",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/BikeDataPoint;",
         "Lcom/bosch/ebike/bes3/messagebus/UdsIdentificationData;",
         "getCompletableFuturesForDeletingIssues",
         "getDataPointDefaultValue",
         "T1",
         "dp",
         "(Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;)Ljava/lang/Object;",
         "getDelegateConnectedDataPoint",
         "Lkotlinx/coroutines/flow/Flow;",
         "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
         "getIdentificationData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
         "getInfoMangerRpcForCurrentRole",
         "Lcom/bosch/ebike/messagebus/CallableDataPoint;",
         "getIssuesForRole",
         "handleDeleteIssuesReturnValues",
         "idsSuccessfullyRemoved",
         "Ljava/util/ArrayList;",
         "Lkotlin/collections/ArrayList;",
         "idsNotRemoved",
         "returnValues",
         "isSampleHardware",
         "logMainIdentificationData",
         "onConnectionLoss",
         "onProductConnection",
         "useCases",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/MainUseCase;",
         "recomputeComponentSpecialStates",
         "resetComponentIssues",
         "setupIssueSubscriptions",
         "startReadOutOfComponentIssues",
         "subscribeComponentRuntimeState",
         "subscribeConnectedState",
         "toComponentIssue",
         "issueData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssueMetaData;",
         "toComponentIssueMetaData",
         "returnValue",
         "updateComponentRuntimeState",
         "updateConnectedState",
         "newEConnectedState",
         "Companion",
         "domain-bike"
   }
)
public abstract class ComponentParticipant<A extends Component> extends ProductParticipant<A> {
   @NotNull
   public static final ComponentParticipant.Companion Companion = new ComponentParticipant.Companion(null);
   @NotNull
   private final AbstractProductCodeTypeVariantMapper productCodeTypeVariantMapper;
   @Inject
   private IssueDetailsProvider issueDetailsProvider;
   @Inject
   private PermissionsService permissionsService;
   @NotNull
   private final TYPE_VARIANT defaultTypeVariant;
   private static final Logger LOGGER = LoggerFactory.getLogger(ComponentParticipant.class);
   public static final int NUMBER_OF_CHARACTERS_PRODUCT_CODE_SAMPLE_HW = 13;
   @NotNull
   private static final String INFO_TEXT_READING_ISSUES = "Reading out issues anew...";

   public ComponentParticipant(
      @NotNull A baseAddress,
      @NotNull List<? extends DataPoint<?>> additionalDataPointTypes,
      @NotNull AbstractProductCodeTypeVariantMapper productCodeTypeVariantMapper,
      @NotNull ComponentAddresses componentAddresses
   ) {
      super(baseAddress, init$args$0(baseAddress, additionalDataPointTypes, productCodeTypeVariantMapper, componentAddresses), componentAddresses);
      this.productCodeTypeVariantMapper = productCodeTypeVariantMapper;
      this.defaultTypeVariant = this.productCodeTypeVariantMapper.getDefaultTypeVariant();
   }

   // Anweisungen vor super(...) aus dem Konstruktor ausgelagert (Java erlaubt sie dort nicht)
   private static <A extends Component, T> T init$args$0(
      A baseAddress, List<? extends DataPoint<?>> additionalDataPointTypes, AbstractProductCodeTypeVariantMapper productCodeTypeVariantMapper, ComponentAddresses componentAddresses
   ) {
      Intrinsics.checkNotNullParameter(baseAddress, "baseAddress");
      Intrinsics.checkNotNullParameter(additionalDataPointTypes, "additionalDataPointTypes");
      Intrinsics.checkNotNullParameter(productCodeTypeVariantMapper, "productCodeTypeVariantMapper");
      Intrinsics.checkNotNullParameter(componentAddresses, "componentAddresses");
      Product product = baseAddress;
      DataPoint[] baseDataPoints = new DataPoint[]{
         baseAddress.getDataPoints().getSoftwareUpdateAvailable(),
         baseAddress.getDataPoints().getBootloaderUpdateAvailable(),
         baseAddress.getDataPoints().getTypeVariant(),
         baseAddress.getDataPoints().getIssues(),
         baseAddress.getDataPoints().getIssuesReadOut()
      };
      Object allDataPoints = Stream.concat(Stream.of(baseDataPoints), additionalDataPointTypes.stream()).collect(Collectors.toList());
      Intrinsics.checkNotNullExpressionValue(allDataPoints, "concat(Stream.of(\n    ba\u2026lect(Collectors.toList())");
      return (T)((List<? extends DataPoint<?>>)allDataPoints);
   }

   @Override
   protected void doInit() {
      super.doInit();
      Set diagnosisOnly = SetsKt.setOf(MainUseCase.DIAGNOSIS);
      ComponentDataPoints dps = this.getBaseAddressBook().getDataPoints();
      this.registerBikeDataPoint(
         dps.getHardwareSoftwareVersion(), this.getMessageBusWrapper().getHardwareSoftwareVersion(), ComponentParticipant.doInit$1.INSTANCE
      );
      this.registerBikeDataPoint(dps.getSoftwareVersion(), this.getMessageBusWrapper().getSoftwareVersion(), ComponentParticipant.doInit$2.INSTANCE);
      this.registerBikeDataPoint(
         dps.getBootloaderSoftwareVersion(), this.getMessageBusWrapper().getBootloaderSoftwareVersion(), ComponentParticipant.doInit$3.INSTANCE
      );
      this.registerBikeDataPoint(dps.getHardwareVersion(), this.getMessageBusWrapper().getHardwareVersion(), ComponentParticipant.doInit$4.INSTANCE);
      this.registerBikeDataPoint(diagnosisOnly, dps.getIsSampleSoftware(), this.getMessageBusWrapper().isSampleSoftware());
      this.update(dps.getIssues(), new ArrayList<>());
      this.subscribeToDataPoint(dps.getSoftwareVersion(), new ComponentParticipant.doInit$5(this, dps));
      this.setupIssueSubscriptions();
      this.registerMethod(this.getBaseAddressBook().getMethods().getDeleteIssues(), new ComponentParticipant.doInit$6(this));
      this.registerMethodWrapped(this.getBaseAddressBook().getMethods().getDeleteAllIssues(), new ComponentParticipant.doInit$7(this));
      this.registerMethod(this.getBaseAddressBook().getMethods().getGetIdentificationData(), new ComponentParticipant.doInit$8(this));
      this.registerMethod(this.getBaseAddressBook().getMethods().getGetAllDatapoints(), new ComponentParticipant.doInit$9(this));
      this.registerMethodWrapped(this.getBaseAddressBook().getMethods().getGetIssuesForRole(), new ComponentParticipant.doInit$10(this));
      this.subscribeComponentRuntimeState();
      this.updateComponentRuntimeState();
      this.determineTypeVariant();
   }

   private final Either<ErrorResult, Set<DataPoint<?>>> getAllDatapoints() {
      Either result = Either.right(this.mappingToBikeDataPoints.keySet());
      Intrinsics.checkNotNullExpressionValue(result, "right(mappingToBikeDataPoints.keys)");
      return result;
   }

   private final Either<ErrorResult, IdentificationData> getIdentificationData() {
      ComponentDataPoints dps = this.getBaseAddressBook().getDataPoints();
      String serialNumber = this.readOwn(dps.getSerialNumber());
      String partNumber = this.readOwn(dps.getPartNumber());
      String productCode = this.readOwn(dps.getProductCode());
      Semver softwareVersion = this.readOwn(dps.getSoftwareVersion());
      Semver hardwareSoftwareVersion = this.readOwn(dps.getHardwareSoftwareVersion());
      Semver hardwareVersion = this.readOwn(dps.getHardwareVersion());
      Semver bootloaderVersion = this.readOwn(dps.getBootloaderSoftwareVersion());
      if (serialNumber != null && productCode != null && softwareVersion != null && hardwareSoftwareVersion != null && bootloaderVersion != null) {
         Either identificationData = Either.right(
            new IdentificationData(
               serialNumber,
               partNumber,
               productCode,
               softwareVersion,
               hardwareSoftwareVersion,
               hardwareVersion,
               bootloaderVersion,
               this.readOwn(dps.getConnectedState()) == EConnectedState.BOOTLOADER
            )
         );
         Intrinsics.checkNotNullExpressionValue(identificationData, "right(\n      Identificat\u2026nnectedState.BOOTLOADER))");
         return identificationData;
      } else {
         Logger logger = LOGGER;
         Object[] nullValues = new Object[]{serialNumber, productCode, softwareVersion, hardwareSoftwareVersion, bootloaderVersion};
         logger.error("One of these is null: {} | {} | {} | {} | {}", nullValues);
         Either errorResult = Either.left(new ErrorMessage("Base identification data could not be read"));
         Intrinsics.checkNotNullExpressionValue(errorResult, "left(ErrorResult.ErrorMe\u2026data could not be read\"))");
         return errorResult;
      }
   }

   private final void setupIssueSubscriptions() {
      this.subscribeToDataPoint(CurrentRole.INSTANCE, new ComponentParticipant.setupIssueSubscriptions$1(this));
      this.getSettings().subscribe(Setting.Language, x$0 -> ComponentParticipant.setupIssueSubscriptions$lambda$0(this, (BdLanguage)x$0));
   }

   protected void determineTypeVariant() {
      this.update(this.getBaseAddressBook().getDataPoints().getTypeVariant(), this.defaultTypeVariant);
      this.subscribeToDataPointAndRead(this.getBaseAddressBook().getDataPoints().getProductCode(), new ComponentParticipant.determineTypeVariant$1(this));
   }

   @Override
   protected void onProductConnection(@NotNull Set<? extends MainUseCase> useCases) {
      Intrinsics.checkNotNullParameter(useCases, "useCases");
      this.startReadOutOfComponentIssues();
      super.onProductConnection(useCases);
   }

   @Override
   protected void onConnectionLoss() {
      super.onConnectionLoss();
      this.resetComponentIssues();
   }

   @NotNull
   protected abstract Flow<EConnectedState> getDelegateConnectedDataPoint();

   @Nullable
   protected BikeDataPoint<UdsIdentificationData> getBootloaderStateDataPoint() {
      return null;
   }

   @Override
   protected void subscribeConnectedState() {
      Flow connectedDataPoint = this.getDelegateConnectedDataPoint();
      FlowKt.launchIn(FlowKt.onEach(connectedDataPoint, new ComponentParticipant.subscribeConnectedState$1(this, null)), this.getScope());
   }

   private final void updateConnectedState(EConnectedState newEConnectedState) {
      this.setConnectedState(newEConnectedState);
      if (newEConnectedState == EConnectedState.BOOTLOADER) {
         BikeDataPoint udsIdentificationDataDataPoint = this.getBootloaderStateDataPoint();
         if (udsIdentificationDataDataPoint != null) {
            try {
               Thread.sleep(100L);
            } catch (InterruptedException e) {
               LOGGER.info("Interrupted :", e);
               Thread.currentThread().interrupt();
               return;
            }

            this.getBus()
               .rpcAsyncNative(udsIdentificationDataDataPoint.getForceUpdate().getNativeAsync(), false)
               .whenComplete((x$0, x$1) -> ComponentParticipant.updateConnectedState$lambda$2(this, (Either)x$0, (Throwable)x$1));
         } else {
            this.update(this.getBaseAddressBook().getDataPoints().getComponentConnectedAndFullyReadOut(), true);
         }
      }
   }

   protected void subscribeComponentRuntimeState() {
      this.updateComponentRuntimeState();
      this.subscribeToDataPoint(Bike.INSTANCE.getDataPoints().getBikeConnectedAndReadOut(), new ComponentParticipant.subscribeComponentRuntimeState$1(this));
      this.subscribeToDataPoint(this.getBaseAddressBook().getDataPoints().getConnectedState(), new ComponentParticipant.subscribeComponentRuntimeState$2(this));
   }

   protected final void updateComponentRuntimeState() {
      this.update(this.getBaseAddressBook().getDataPoints().getRuntimeStates(), this.recomputeComponentSpecialStates());
   }

   @NotNull
   public Set<ComponentRuntimeState> recomputeComponentSpecialStates() {
      Set result = new LinkedHashSet();
      EConnectedState connectedState = this.readOwn(this.getBaseAddressBook().getDataPoints().getConnectedState());
      switch (connectedState == null ? -1 : ComponentParticipant.WhenMappings.$EnumSwitchMapping$0[connectedState.ordinal()]) {
         case 1:
            ComponentRuntimeState[] unprogrammedStates = new ComponentRuntimeState[]{ComponentRuntimeState.UNPROGRAMMED};
            return SetsKt.mutableSetOf(unprogrammedStates);
         case 2:
            this.computeConnectedRuntimeStates(result);
            break;
         default:
            this.computeNotConnectedRuntimeStates(result);
      }

      if (result.isEmpty()) {
         result.add(ComponentRuntimeState.NONE);
      }

      return result;
   }

   private final void computeNotConnectedRuntimeStates(Set<ComponentRuntimeState> result) {
      if (this.componentIsMissing()) {
         result.add(ComponentRuntimeState.MISSING);
      }

      if (this.componentIsUnprogrammed()) {
         result.add(ComponentRuntimeState.UNPROGRAMMED);
      }
   }

   private final void computeConnectedRuntimeStates(Set<ComponentRuntimeState> result) {
      if (this.componentIsLocked()) {
         result.add(ComponentRuntimeState.LOCKED);
      }

      if (this.componentIsManipulated()) {
         result.add(ComponentRuntimeState.MANIPULATED);
      }

      if (this.componentIsNotConfigured()) {
         result.add(ComponentRuntimeState.NOT_CONFIGURED);
      }

      if (Intrinsics.areEqual(true, this.readOwn(this.getBaseAddressBook().getDataPoints().getIsSampleSoftware()))) {
         result.add(ComponentRuntimeState.SAMPLE_SW);
      }

      if (this.isSampleHardware()) {
         result.add(ComponentRuntimeState.SAMPLE_HW);
      }

      if (this.componentIsInactive()) {
         result.add(ComponentRuntimeState.NOT_ACTIVATED);
      }

      if (this.componentIsInFlightMode()) {
         result.add(ComponentRuntimeState.FLIGHT_MODE);
      }
   }

   protected boolean componentIsManipulated() {
      return false;
   }

   private final boolean isSampleHardware() {
      String partNumber = this.readOwn(this.getBaseAddressBook().getDataPoints().getPartNumber());
      return partNumber != null ? partNumber.length() == 13 : false;
   }

   protected boolean componentIsLocked() {
      return false;
   }

   protected boolean componentIsInactive() {
      return false;
   }

   protected boolean componentIsInFlightMode() {
      return false;
   }

   public abstract boolean componentIsMissing();

   public boolean componentIsNotConfigured() {
      return false;
   }

   private final boolean componentIsUnprogrammed() {
      return this.readOwn(this.getBaseAddressBook().getDataPoints().getConnectedState()) == EConnectedState.BOOTLOADER;
   }

   private final CompletableFuture<Either<ErrorResult, List<BikeComponentIssue>>> getIssuesForRole(IssueRole role) {
      LOGGER.debug("Reading out issues...");
      this.addDataPointToBulkReadQueue(this.getBaseAddressBook().getDataPoints().getIssues());
      CompletableFuture blockingFuture = this.createBlockReportingFuture(role);
      Function0 issueCountFuture = new ComponentParticipant.getIssuesForRole$issueCountFuture$1(this, role);
      LOGGER.debug("Performing requests: block reporting, then get number of issues...");
      CompletableFuture issuesFuture = blockingFuture.thenCompose(x$0 -> ComponentParticipant.getIssuesForRole$lambda$3(issueCountFuture, (Either)x$0))
         .thenCompose(x$0 -> ComponentParticipant.getIssuesForRole$lambda$6(this, role, (Either)x$0))
         .whenComplete((x$0, x$1) -> ComponentParticipant.getIssuesForRole$lambda$7(this, (Either)x$0, (Throwable)x$1));
      Intrinsics.checkNotNullExpressionValue(issuesFuture, "blockingFuture.thenCompo\u2026.DataPoints.Issues)\n    }");
      return issuesFuture;
   }

   public final void startReadOutOfComponentIssues() {
      Set useCases = this.getBus().read(Bike.INSTANCE.getDataPoints().getCurrentUseCases());
      if (useCases == null || useCases.contains(MainUseCase.DIAGNOSIS)) {
         LOGGER.debug("Reading out issues...");
         this.update(this.getBaseAddressBook().getDataPoints().getIssuesReadOut(), false);
         RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
         CompletableFuture issuesFuture = this.getIssuesForRole(IssueRole.Companion.fromRoleType(currentRole));
         issuesFuture.whenComplete((x$0, x$1) -> ComponentParticipant.startReadOutOfComponentIssues$lambda$9(this, (Either)x$0, (Throwable)x$1));
      }
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> createIssueCountFuture(@NotNull IssueRole currentRole) {
      Intrinsics.checkNotNullParameter(currentRole, "currentRole");
      ExecuteInformationManagerCommandParameters getIssueCountParam = ExecuteInformationManagerCommandParameters.newBuilder()
         .setCommand(DiagnosticCommandEnum.GET_ISSUE_COUNT)
         .build();
      Intrinsics.checkNotNullExpressionValue(getIssueCountParam, "getIssueCountParam");
      return this.createInfoManagerFuture(getIssueCountParam, currentRole);
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> createBlockReportingFuture(@NotNull IssueRole currentRole) {
      Intrinsics.checkNotNullParameter(currentRole, "currentRole");
      ExecuteInformationManagerCommandParameters blockReportingParam = ExecuteInformationManagerCommandParameters.newBuilder()
         .setCommand(DiagnosticCommandEnum.BLOCK_REPORTING)
         .build();
      Intrinsics.checkNotNullExpressionValue(blockReportingParam, "blockReportingParam");
      return this.createInfoManagerFuture(blockReportingParam, currentRole);
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> createReadIssueByNumberFuture(
      int i, @NotNull IssueRole currentRole
   ) {
      Intrinsics.checkNotNullParameter(currentRole, "currentRole");
      ExecuteInformationManagerCommandParameters rpcParam = ExecuteInformationManagerCommandParameters.newBuilder()
         .setCommand(DiagnosticCommandEnum.READ_ISSUE_BY_NUMBER)
         .setEntryNumber(i)
         .build();
      Intrinsics.checkNotNullExpressionValue(rpcParam, "rpcParam");
      return this.createInfoManagerFuture(rpcParam, currentRole);
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> createInfoManagerFuture(
      @NotNull ExecuteInformationManagerCommandParameters params, @NotNull IssueRole currentRole
   ) {
      Intrinsics.checkNotNullParameter(params, "params");
      Intrinsics.checkNotNullParameter(currentRole, "currentRole");
      LOGGER.debug("Will make RPC getInformationManagerAccessRpc with params: {}", params);
      CallableDataPoint infoManagerRpc = this.getInfoMangerRpcForCurrentRole(currentRole);
      Function identityFunction = Function.identity();
      Intrinsics.checkNotNullExpressionValue(identityFunction, "identity()");
      return this.callBikeRpcFuture(false, infoManagerRpc, identityFunction, Function.identity(), params);
   }

   @NotNull
   public final CallableDataPoint<ExecuteInformationManagerCommandParameters, ExecuteInformationManagerCommandReturn> getInfoMangerRpcForCurrentRole(
      @NotNull IssueRole currentRole
   ) {
      Intrinsics.checkNotNullParameter(currentRole, "currentRole");

      return switch (ComponentParticipant.WhenMappings.$EnumSwitchMapping$1[currentRole.ordinal()]) {
         case 1 -> {
            LOGGER.debug("using executeInformationManagerCommandBosch");
            yield this.getMessageBusWrapper().getExecuteInformationManagerCommandBosch();
         }
         case 2 -> {
            LOGGER.debug("using executeInformationManagerCommandOem");
            yield this.getMessageBusWrapper().getExecuteInformationManagerCommandOem();
         }
         case 3 -> {
            LOGGER.debug("using executeInformationManagerCommandSp");
            yield this.getMessageBusWrapper().getExecuteInformationManagerCommandSp();
         }
         case 4 -> {
            LOGGER.debug("using executeInformationManagerCommandIbd");
            yield this.getMessageBusWrapper().getExecuteInformationManagerCommandIbd();
         }
         default -> throw new NoWhenBranchMatchedException();
      };
   }

   private final void resetComponentIssues() {
      this.update(this.getBaseAddressBook().getDataPoints().getIssues(), new ArrayList<>());
   }

   private final CompletableFuture<List<BikeComponentIssue>> fetchIssuesByIndex(IssueRole role, int noOfIssues) {
      LOGGER.debug("Will process the {} found issues.", noOfIssues);
      if (noOfIssues <= 0) {
         CompletableFuture emptyIssuesFuture = CompletableFuture.completedFuture(CollectionsKt.emptyList());
         Intrinsics.checkNotNullExpressionValue(emptyIssuesFuture, "completedFuture(listOf())");
         return emptyIssuesFuture;
      } else {
         CompletableFuture resultFuture = this.fetchIssuesByIndexRaw(role, noOfIssues);
         CompletableFuture componentIssuesFuture = resultFuture.thenApply(x$0 -> ComponentParticipant.fetchIssuesByIndex$lambda$10(this, role, (List)x$0));
         Intrinsics.checkNotNullExpressionValue(componentIssuesFuture, "resultFuture.thenApply {\u2026rNotNull().toList()\n    }");
         return componentIssuesFuture;
      }
   }

   private final CompletableFuture<List<ExecuteInformationManagerCommandReturn>> fetchIssuesByIndexRaw(IssueRole role, int noOfIssues) {
      CompletableFuture result = CompletableFuture.completedFuture(CollectionsKt.emptyList());

      for (int issueIdx = 0; issueIdx < noOfIssues; issueIdx++) {
         CompletableFuture currentResult = result;
         int issueIdx$captured = issueIdx; // Wert wird beim Erzeugen des Lambdas eingefangen (wie im Bytecode)
         result = currentResult.thenCompose(x$0 -> ComponentParticipant.fetchIssuesByIndexRaw$lambda$15(this, role, issueIdx$captured, (List)x$0));
      }

      Intrinsics.checkNotNullExpressionValue(result, "result");
      return result;
   }

   @NotNull
   public final BikeComponentIssueMetaData toComponentIssueMetaData(@NotNull ExecuteInformationManagerCommandReturn returnValue) {
      Intrinsics.checkNotNullParameter(returnValue, "returnValue");
      int issueIdDecimal = returnValue.getExecuteInformationManagerCommandParameters().getIssueId().getValue();
      LOGGER.debug("InformationManagerReturn reported issueId (decimal): {}", issueIdDecimal);
      String issueIdHexRaw = Integer.toHexString(issueIdDecimal);
      Intrinsics.checkNotNullExpressionValue(issueIdHexRaw, "toHexString(issueIdDecimal)");
      String dataFrame = issueIdHexRaw;
      Locale locale = Locale.getDefault();
      Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
      issueIdHexRaw = dataFrame.toUpperCase(locale);
      Intrinsics.checkNotNullExpressionValue(issueIdHexRaw, "this as java.lang.String).toUpperCase(locale)");
      String issueIdHex = issueIdHexRaw;
      LOGGER.debug("Found issue id (hex) {}.", issueIdHex);
      IssueDataFrame dataFramex = returnValue.getDataFrame();
      LOGGER.debug("Issue dataFrame {}.", dataFramex);
      LOGGER.debug("Issue timestamp {}.", dataFramex.getTimestamp());
      LOGGER.debug("Issue getActivationCount {}.", dataFramex.getActivationCount());
      int numberOfOccurrences = dataFramex.getActivationCount();

      Instant snapshot;
      try {
         Instant lastOccurrence2 = Instant.ofEpochSecond(dataFramex.getTimestamp().getValue());
         LOGGER.debug("Found issue timestamp {}.", lastOccurrence2);
         LOGGER.debug("Found issue no of occurrences {}.", numberOfOccurrences);
         Intrinsics.checkNotNullExpressionValue(lastOccurrence2, "{\n      val lastOccurren\u2026    lastOccurrence2\n    }");
         snapshot = lastOccurrence2;
      } catch (DateTimeException e) {
         LOGGER.error("Error in getTimestamp: InformationManagerReturn was {}.", returnValue, e);
         Instant epochInstant = Instant.EPOCH;
         Intrinsics.checkNotNullExpressionValue(Instant.EPOCH, "{\n      LOGGER.error(\"Er\u2026      Instant.EPOCH\n    }");
         snapshot = epochInstant;
      }

      Instant lastOccurrence = snapshot;
      String snapshotx = Base64.encodeBase64String(dataFramex.getSnapshot().getValue().toByteArray());
      BikeGeneration generation = BikeGeneration.BES3;
      Intrinsics.checkNotNullExpressionValue(snapshotx, "snapshot");
      return new BikeComponentIssueMetaData(issueIdHex, lastOccurrence, numberOfOccurrences, generation, snapshotx);
   }

   private final BikeComponentIssue toComponentIssue(IssueRole role, BikeComponentIssueMetaData issueData) {
      BikeComponentIssue context;
      try {
         LOGGER.debug("Creating issue for {}.", issueData);

         Context contextx = switch (ComponentParticipant.WhenMappings.$EnumSwitchMapping$1[role.ordinal()]) {
            case 1, 2 -> Context.OEM;
            case 3 -> Context.SP;
            default -> Context.IBD;
         };
         IssueDetailsProvider provider = this.issueDetailsProvider;
         if (this.issueDetailsProvider == null) {
            Intrinsics.throwUninitializedPropertyAccessException("issueDetailsProvider");
            provider = null;
         }

         context = provider.createBikeComponentIssue(contextx, issueData);
      } catch (UnsupportedOperationException e) {
         LOGGER.warn("Missing rights to access issue, will skip it.");
         context = (BikeComponentIssue)null;
      }

      return context;
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, Unit>> deleteAllIssues() {
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      CompletableFuture blockingFuture = this.createBlockReportingFuture(IssueRole.Companion.fromRoleType(currentRole));
      Function0 deleteFuture = new ComponentParticipant.deleteAllIssues$deleteFuture$1(this);
      CompletableFuture overallFuture = blockingFuture.thenCompose(x$0 -> ComponentParticipant.deleteAllIssues$lambda$16(deleteFuture, (Either)x$0));
      CompletableFuture deleteAllFuture = overallFuture.thenApply(x$0 -> ComponentParticipant.deleteAllIssues$lambda$18((Either)x$0));
      Intrinsics.checkNotNullExpressionValue(deleteAllFuture, "overallFuture.thenApply \u2026turnValue))\n      }\n    }");
      return deleteAllFuture;
   }

   @NotNull
   public final Either<ErrorResult, Unit> deleteIssues(@NotNull List<String> issueIds, @NotNull Runnable onSuccess, @NotNull Runnable onError) {
      Intrinsics.checkNotNullParameter(issueIds, "issueIds");
      Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
      Intrinsics.checkNotNullParameter(onError, "onError");
      PermissionsService permissions = this.permissionsService;
      if (this.permissionsService == null) {
         Intrinsics.throwUninitializedPropertyAccessException("permissionsService");
         permissions = null;
      }

      boolean mayDeleteIssues = permissions.hasPermissionNow(Permission.SERVICE_DELETE_ISSUES);
      if (!mayDeleteIssues) {
         Either forbidden = Either.left(new Forbidden("Missing permission to delete issues"));
         Intrinsics.checkNotNullExpressionValue(forbidden, "left(ErrorResult.Forbidd\u2026ssion to delete issues\"))");
         return forbidden;
      } else {
         List futures = this.getCompletableFuturesForDeletingIssues(issueIds);
         Collection $this$toTypedArray$iv = futures;
         Collection thisCollection$iv = $this$toTypedArray$iv;
         CompletableFuture[] futureArray = (CompletableFuture[])thisCollection$iv.toArray(new CompletableFuture[0]);
         CompletableFuture.allOf(Arrays.copyOf(futureArray, futureArray.length))
            .thenApply(x$0 -> ComponentParticipant.deleteIssues$lambda$20(futures, (Void)x$0))
            .whenComplete((x$0, x$1) -> ComponentParticipant.deleteIssues$lambda$23(this, onError, issueIds, onSuccess, (List)x$0, (Throwable)x$1));
         Either success = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(success, "right(Unit)");
         return success;
      }
   }

   private final void handleDeleteIssuesReturnValues(
      List<String> issueIds,
      Runnable onSuccess,
      Runnable onError,
      ArrayList<String> idsSuccessfullyRemoved,
      ArrayList<String> idsNotRemoved,
      List<ExecuteInformationManagerCommandReturn> returnValues
   ) {
      LOGGER.debug("Delete issues: received values {}", returnValues);
      int i = 0;

      for (int size = returnValues.size(); i < size; i++) {
         if (((ExecuteInformationManagerCommandReturn)returnValues.get(i)).getReturnValue() == DiagnosticReturnValueEnum.SUCCESS) {
            LOGGER.debug("Delete issues: removed issue with id {}", issueIds.get(i));
            idsSuccessfullyRemoved.add(issueIds.get(i));
         } else {
            LOGGER.error(
               "Delete issues: could not delete issue with id {}: {}",
               issueIds.get(i),
               ((ExecuteInformationManagerCommandReturn)returnValues.get(i)).getReturnValueValue()
            );
            idsNotRemoved.add(issueIds.get(i));
         }
      }

      List updatedIssues = this.getBus().read(this.getBaseAddressBook().getDataPoints().getIssues());
      if (updatedIssues != null) {
         updatedIssues = new ArrayList(updatedIssues);
         ((ArrayList)updatedIssues).removeIf(x$0 -> ComponentParticipant.handleDeleteIssuesReturnValues$lambda$24(idsSuccessfullyRemoved, (BikeComponentIssue)x$0));
      }

      this.update(this.getBaseAddressBook().getDataPoints().getIssues(), updatedIssues);
      if (!idsNotRemoved.isEmpty()) {
         LOGGER.error("Issues with ids {} could not get deleted (return value was not success)", idsNotRemoved);
         LOGGER.info("Reading out issues anew...");
         this.startReadOutOfComponentIssues();
         onError.run();
      } else {
         LOGGER.info("Successfully deleted issues with ids {}", issueIds);
         LOGGER.info("Reading out issues anew...");
         this.startReadOutOfComponentIssues();
         onSuccess.run();
      }
   }

   private final List<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>> getCompletableFuturesForDeletingIssues(
      List<String> issueIds
   ) {
      List futures = new ArrayList();

      for (String issueId : issueIds) {
         RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
         CompletableFuture blockingFuture = this.createBlockReportingFuture(IssueRole.Companion.fromRoleType(currentRole));
         Function0 deleteFuture = new ComponentParticipant.getCompletableFuturesForDeletingIssues$deleteFuture$1(this, issueId);
         CompletableFuture blockAndDeleteFuture = blockingFuture.thenCompose(x$0 -> ComponentParticipant.getCompletableFuturesForDeletingIssues$lambda$25(deleteFuture, (Either)x$0));
         Intrinsics.checkNotNullExpressionValue(blockAndDeleteFuture, "blockAndDeleteFuture");
         futures.add(blockAndDeleteFuture);
      }

      return futures;
   }

   private final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> createDeleteAllIssuesFuture() {
      DiagnosticCommandEnum diagCommand = DiagnosticCommandEnum.DELETE_ALL_ISSUES;
      ExecuteInformationManagerCommandParameters rpcParam = ExecuteInformationManagerCommandParameters.newBuilder().setCommand(diagCommand).build();
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(rpcParam, "rpcParam");
      return this.createInfoManagerFuture(rpcParam, IssueRole.Companion.fromRoleType(currentRole));
   }

   @NotNull
   public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> createDeleteIssueFuture(@NotNull String issueIdHex) {
      Intrinsics.checkNotNullParameter(issueIdHex, "issueIdHex");
      int issueIdAsInt = Integer.parseInt(issueIdHex, CharsKt.checkRadix(16));
      DiagnosticCommandEnum diagCommand = DiagnosticCommandEnum.DELETE_ISSUE;
      ExecuteInformationManagerCommandParameters rpcParam = ExecuteInformationManagerCommandParameters.newBuilder()
         .setCommand(diagCommand)
         .setIssueId(IssueId.newBuilder().setValue(issueIdAsInt).build())
         .build();
      RoleType currentRole = this.getBus().read(CurrentRole.INSTANCE);
      Intrinsics.checkNotNullExpressionValue(rpcParam, "rpcParam");
      return this.createInfoManagerFuture(rpcParam, IssueRole.Companion.fromRoleType(currentRole));
   }

   @NotNull
   @Override
   protected List<DataPoint<?>> getDataPointsForClearOnConnectionLoss() {
      List superDataPoints = CollectionsKt.toMutableList(super.getDataPointsForClearOnConnectionLoss());
      DataPoint[] additionalDataPoints = new DataPoint[]{
         this.getBaseAddressBook().getDataPoints().getSoftwareUpdateAvailable(),
         this.getBaseAddressBook().getDataPoints().getBootloaderUpdateAvailable(),
         this.getBaseAddressBook().getDataPoints().getIssues()
      };
      superDataPoints.addAll(CollectionsKt.listOf(additionalDataPoints));
      return superDataPoints;
   }

   @Nullable
   @Override
   protected <T1> T1 getDataPointDefaultValue(@NotNull DataPoint<T1> dp) {
      Intrinsics.checkNotNullParameter(dp, "dp");
      return (T1)(dp == this.getBaseAddressBook().getDataPoints().getIssues() ? CollectionsKt.emptyList() : super.getDataPointDefaultValue(dp));
   }

   @Override
   protected void logMainIdentificationData() {
      ComponentDataPoints dps = this.getBaseAddressBook().getDataPoints();
      Logger logger = LOGGER;
      Object[] identificationValues = new Object[]{
         this.readOwn(dps.getProductCode()),
         this.readOwn(dps.getSoftwareVersion()),
         this.readOwn(dps.getHardwareSoftwareVersion()),
         this.readOwn(dps.getBootloaderSoftwareVersion()),
         this.readOwn(dps.getSerialNumber()),
         this.readOwn(dps.getPartNumber()),
         this.readOwn(dps.getConnectedState())
      };
      logger.info("Component connected: {} | {} | {} | {} | {} | {} | {}", identificationValues);
   }

   private static final void setupIssueSubscriptions$lambda$0(ComponentParticipant this$0, BdLanguage it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (this$0.readOwn(((Component)this$0.getBaseAddressBook()).getDataPoints().getConnectedState()) == EConnectedState.APPLICATION) {
         this$0.startReadOutOfComponentIssues();
      }
   }

   private static final void updateConnectedState$lambda$2$lambda$1(ComponentParticipant this$0, UdsIdentificationData udsData) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.update(((Component)this$0.getBaseAddressBook()).getDataPoints().getProductCode(), udsData.getProductCode().getValue());
      this$0.update(
         ((Component)this$0.getBaseAddressBook()).getDataPoints().getSoftwareVersion(), SemverUtils.tryParseVersion(udsData.getSoftwareVersion().getValue())
      );
      this$0.update(
         ((Component)this$0.getBaseAddressBook()).getDataPoints().getHardwareSoftwareVersion(),
         SemverUtils.tryParseVersion(udsData.getHardwareSoftwareVersion().getValue())
      );
      this$0.update(
         ((Component)this$0.getBaseAddressBook()).getDataPoints().getBootloaderSoftwareVersion(),
         SemverUtils.tryParseVersion(udsData.getBootloaderSoftwareVersion().getValue())
      );
      this$0.update(((Component)this$0.getBaseAddressBook()).getDataPoints().getSerialNumber(), udsData.getSerialNumber().getValue());
      this$0.update(((Component)this$0.getBaseAddressBook()).getDataPoints().getComponentConnectedAndFullyReadOut(), true);
   }

   private static final void updateConnectedState$lambda$2(ComponentParticipant this$0, Either result, Throwable throwable) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      result.handle(EitherUtils.log(LOGGER), x$0 -> ComponentParticipant.updateConnectedState$lambda$2$lambda$1(this$0, (UdsIdentificationData)x$0));
   }

   private static final CompletionStage getIssuesForRole$lambda$3(Function0 $issueCountFuture, Either it) {
      Intrinsics.checkNotNullParameter($issueCountFuture, "$issueCountFuture");
      Intrinsics.checkNotNullExpressionValue(it, "it");
      return compose(it, $issueCountFuture);
   }

   private static final Either getIssuesForRole$lambda$6$lambda$5$lambda$4(List r) {
      return Either.right(r);
   }

   private static final CompletableFuture getIssuesForRole$lambda$6$lambda$5(
      ComponentParticipant this$0, IssueRole $role, ExecuteInformationManagerCommandReturn issueCountRpcResult
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($role, "$role");
      if (issueCountRpcResult.getReturnValue() != DiagnosticReturnValueEnum.SUCCESS) {
         LOGGER.error("Reading issues unsuccessful: return value was {}", issueCountRpcResult.getReturnValue());
         return CompletableFuture.completedFuture(Either.left(new ErrorMessage("Could not read issues at all!")));
      } else {
         int numberOfIssues = issueCountRpcResult.getEntryCount();
         LOGGER.info("Found {} issues for component.", numberOfIssues);
         return this$0.fetchIssuesByIndex($role, numberOfIssues).thenApply(x$0 -> ComponentParticipant.getIssuesForRole$lambda$6$lambda$5$lambda$4((List)x$0));
      }
   }

   private static final CompletionStage getIssuesForRole$lambda$6(ComponentParticipant this$0, IssueRole $role, Either issueCountResult) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($role, "$role");
      return issueCountResult.andThenAsync(x$0 -> ComponentParticipant.getIssuesForRole$lambda$6$lambda$5(this$0, $role, (ExecuteInformationManagerCommandReturn)x$0));
   }

   private static final void getIssuesForRole$lambda$7(ComponentParticipant this$0, Either result, Throwable throwable) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.removeDataPointFromBulkReadQueue(((Component)this$0.getBaseAddressBook()).getDataPoints().getIssues());
   }

   private static final void startReadOutOfComponentIssues$lambda$9$lambda$8(ComponentParticipant this$0, List issues) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      this$0.update(((Component)this$0.getBaseAddressBook()).getDataPoints().getIssues(), issues);
   }

   private static final void startReadOutOfComponentIssues$lambda$9(ComponentParticipant this$0, Either r, Throwable e) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      if (e != null) {
         LOGGER.error("Exception during read of issues!", e);
      } else {
         r.handle(EitherUtils.log(LOGGER, "Error reading issues"), x$0 -> ComponentParticipant.startReadOutOfComponentIssues$lambda$9$lambda$8(this$0, (List)x$0));
      }

      this$0.update(((Component)this$0.getBaseAddressBook()).getDataPoints().getIssuesReadOut(), true);
   }

   private static final List fetchIssuesByIndex$lambda$10(ComponentParticipant this$0, IssueRole $role, List issueReturns) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($role, "$role");
      Intrinsics.checkNotNullExpressionValue(issueReturns, "issueReturns");
      return SequencesKt.toList(
         SequencesKt.filterNotNull(
            SequencesKt.map(
               SequencesKt.filter(CollectionsKt.asSequence(issueReturns), ComponentParticipant.fetchIssuesByIndex$1$1.INSTANCE),
               new ComponentParticipant.fetchIssuesByIndex$1$2(this$0, $role)
            )
         )
      );
   }

   private static final CompletionStage fetchIssuesByIndexRaw$lambda$15$lambda$11(Function0 $readIssueFuture, Either s) {
      Intrinsics.checkNotNullParameter($readIssueFuture, "$readIssueFuture");
      Intrinsics.checkNotNullParameter(s, "s");
      return compose(s, $readIssueFuture);
   }

   private static final List fetchIssuesByIndexRaw$lambda$15$lambda$14$lambda$12(List $l1, ExecuteInformationManagerCommandReturn issue) {
      Intrinsics.checkNotNullParameter(issue, "issue");
      return Stream.concat($l1.stream(), Stream.of(issue)).toList();
   }

   private static final List fetchIssuesByIndexRaw$lambda$15$lambda$14$lambda$13(int $issueIdx, List $l1, ErrorResult e) {
      Intrinsics.checkNotNullParameter(e, "e");
      EitherUtils.log(LOGGER, e, "Error reading issue no. " + $issueIdx);
      return $l1;
   }

   private static final List fetchIssuesByIndexRaw$lambda$15$lambda$14(List $l1, int $issueIdx, Either issueResult) {
      Intrinsics.checkNotNullParameter(issueResult, "issueResult");
      Either eitherOfLists = issueResult.mapRight(x$0 -> ComponentParticipant.fetchIssuesByIndexRaw$lambda$15$lambda$14$lambda$12($l1, (ExecuteInformationManagerCommandReturn)x$0))
         .mapLeft(x$0 -> ComponentParticipant.fetchIssuesByIndexRaw$lambda$15$lambda$14$lambda$13($issueIdx, $l1, (ErrorResult)x$0));
      return (List)Either.fromEither(eitherOfLists);
   }

   private static final CompletionStage fetchIssuesByIndexRaw$lambda$15(ComponentParticipant this$0, IssueRole $role, int $issueIdx, List l1) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($role, "$role");
      CompletableFuture blockingFuture = this$0.createBlockReportingFuture($role);
      Function0 readIssueFuture = new ComponentParticipant.fetchIssuesByIndexRaw$1$readIssueFuture$1(this$0, $issueIdx, $role);
      CompletableFuture blockAndReadFuture = blockingFuture.thenCompose(x$0 -> ComponentParticipant.fetchIssuesByIndexRaw$lambda$15$lambda$11(readIssueFuture, (Either)x$0));
      return blockAndReadFuture.thenApply(x$0 -> ComponentParticipant.fetchIssuesByIndexRaw$lambda$15$lambda$14(l1, $issueIdx, (Either)x$0));
   }

   private static final CompletionStage deleteAllIssues$lambda$16(Function0 $deleteFuture, Either s) {
      Intrinsics.checkNotNullParameter($deleteFuture, "$deleteFuture");
      Intrinsics.checkNotNullParameter(s, "s");
      return compose(s, $deleteFuture);
   }

   private static final Either deleteAllIssues$lambda$18$lambda$17(ExecuteInformationManagerCommandReturn r) {
      Intrinsics.checkNotNullParameter(r, "r");
      if (r.getReturnValue() == DiagnosticReturnValueEnum.SUCCESS) {
         return Either.right(Unit.INSTANCE);
      }

      DiagnosticReturnValueEnum returnValue = r.getReturnValue();
      Intrinsics.checkNotNullExpressionValue(returnValue, "r.returnValue");
      return Either.left(new InformationManagerError(returnValue));
   }

   private static final Either deleteAllIssues$lambda$18(Either it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return it.andThen(x$0 -> ComponentParticipant.deleteAllIssues$lambda$18$lambda$17((ExecuteInformationManagerCommandReturn)x$0));
   }

   private static final Either deleteIssues$lambda$20$lambda$19(CompletableFuture obj) {
      Intrinsics.checkNotNullParameter(obj, "obj");
      return (Either)obj.join();
   }

   private static final List deleteIssues$lambda$20(List $futures, Void it) {
      Intrinsics.checkNotNullParameter($futures, "$futures");
      return (List)$futures.stream().map(x$0 -> ComponentParticipant.deleteIssues$lambda$20$lambda$19((CompletableFuture)x$0)).collect(Collectors.toList());
   }

   private static final void deleteIssues$lambda$23$lambda$21(ComponentParticipant this$0, Runnable $onError, ErrorResult e) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($onError, "$onError");
      Intrinsics.checkNotNullParameter(e, "e");
      EitherUtils.log(LOGGER, e);
      LOGGER.info("Reading out issues anew...");
      this$0.startReadOutOfComponentIssues();
      $onError.run();
   }

   private static final void deleteIssues$lambda$23$lambda$22(
      ComponentParticipant this$0,
      List $issueIds,
      Runnable $onSuccess,
      Runnable $onError,
      ArrayList $idsSuccessfullyRemoved,
      ArrayList $idsNotRemoved,
      List returnValues
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($issueIds, "$issueIds");
      Intrinsics.checkNotNullParameter($onSuccess, "$onSuccess");
      Intrinsics.checkNotNullParameter($onError, "$onError");
      Intrinsics.checkNotNullParameter($idsSuccessfullyRemoved, "$idsSuccessfullyRemoved");
      Intrinsics.checkNotNullParameter($idsNotRemoved, "$idsNotRemoved");
      Intrinsics.checkNotNullExpressionValue(returnValues, "returnValues");
      this$0.handleDeleteIssuesReturnValues($issueIds, $onSuccess, $onError, $idsSuccessfullyRemoved, $idsNotRemoved, returnValues);
   }

   private static final void deleteIssues$lambda$23(
      ComponentParticipant this$0, Runnable $onError, List $issueIds, Runnable $onSuccess, List ret, Throwable throwable
   ) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($onError, "$onError");
      Intrinsics.checkNotNullParameter($issueIds, "$issueIds");
      Intrinsics.checkNotNullParameter($onSuccess, "$onSuccess");
      Intrinsics.checkNotNullParameter(ret, "ret");
      ArrayList idsSuccessfullyRemoved = new ArrayList();
      ArrayList idsNotRemoved = new ArrayList();
      KEitherUtilsKt.flattenAsList(ret).handle(x$0 -> ComponentParticipant.deleteIssues$lambda$23$lambda$21(this$0, $onError, (ErrorResult)x$0), x$0 -> ComponentParticipant.deleteIssues$lambda$23$lambda$22(this$0, $issueIds, $onSuccess, $onError, idsSuccessfullyRemoved, idsNotRemoved, (List)x$0));
   }

   private static final boolean handleDeleteIssuesReturnValues$lambda$24(ArrayList $idsSuccessfullyRemoved, BikeComponentIssue i) {
      Intrinsics.checkNotNullParameter($idsSuccessfullyRemoved, "$idsSuccessfullyRemoved");
      Intrinsics.checkNotNullParameter(i, "i");
      return $idsSuccessfullyRemoved.contains(i.getIssueId());
   }

   private static final CompletionStage getCompletableFuturesForDeletingIssues$lambda$25(Function0 $deleteFuture, Either s) {
      Intrinsics.checkNotNullParameter($deleteFuture, "$deleteFuture");
      Intrinsics.checkNotNullParameter(s, "s");
      return compose(s, $deleteFuture);
   }

   @JvmStatic
   @NotNull
   protected static final <T1, T2, T3> CompletableFuture<Either<ErrorResult, T3>> compose(
      @NotNull Either<ErrorResult, T1> first,
      @NotNull Function0<? extends CompletableFuture<Either<ErrorResult, T2>>> then,
      @NotNull Function2<? super T1, ? super T2, ? extends T3> combiner
   ) {
      return Companion.compose(first, then, combiner);
   }

   @JvmStatic
   @NotNull
   protected static final <T> CompletableFuture<Either<ErrorResult, T>> compose(
      @NotNull Either<ErrorResult, ?> first, @NotNull Function0<? extends CompletableFuture<Either<ErrorResult, T>>> then
   ) {
      return Companion.compose(first, then);
   }

   public static final void access$update(ComponentParticipant $this, DataPoint d, Object data) {
      $this.update(d, data);
   }

   public static final Either access$getIdentificationData(ComponentParticipant $this) {
      return $this.getIdentificationData();
   }

   public static final Either access$getAllDatapoints(ComponentParticipant $this) {
      return $this.getAllDatapoints();
   }

   public static final CompletableFuture access$getIssuesForRole(ComponentParticipant $this, IssueRole role) {
      return $this.getIssuesForRole(role);
   }

   public static final AbstractProductCodeTypeVariantMapper access$getProductCodeTypeVariantMapper$p(ComponentParticipant $this) {
      return $this.productCodeTypeVariantMapper;
   }

   public static final TYPE_VARIANT access$getDefaultTypeVariant$p(ComponentParticipant $this) {
      return $this.defaultTypeVariant;
   }

   public static final void access$updateConnectedState(ComponentParticipant $this, EConnectedState newEConnectedState) {
      $this.updateConnectedState(newEConnectedState);
   }

   public static final CompletableFuture access$createDeleteAllIssuesFuture(ComponentParticipant $this) {
      return $this.createDeleteAllIssuesFuture();
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   public static final BikeComponentIssue access$toComponentIssue(ComponentParticipant $this, IssueRole role, BikeComponentIssueMetaData issueData) {
      return $this.toComponentIssue(role, issueData);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002JR\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u000e0\f0\u000b\"\u0004\b\u0001\u0010\u000e2\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r\u0012\u0002\b\u00030\f2\u001e\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u000e0\f0\u000b0\u0011H\u0005Jz\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u00120\f0\u000b\"\u0004\b\u0001\u0010\u0013\"\u0004\b\u0002\u0010\u0014\"\u0004\b\u0003\u0010\u00122\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u00130\f2\u001e\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u0002H\u00140\f0\u000b0\u00112\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u0002H\u0014\u0012\u0004\u0012\u0002H\u00120\u0016H\u0005R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/bike/service/bike/subcomponents/ComponentParticipant$Companion;",
            "",
            "()V",
            "INFO_TEXT_READING_ISSUES",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "NUMBER_OF_CHARACTERS_PRODUCT_CODE_SAMPLE_HW",
            "",
            "compose",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "T",
            "first",
            "then",
            "Lkotlin/Function0;",
            "T3",
            "T1",
            "T2",
            "combiner",
            "Lkotlin/Function2;",
            "domain-bike"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      protected final <T1, T2, T3> CompletableFuture<Either<ErrorResult, T3>> compose(
         @NotNull Either<ErrorResult, T1> first,
         @NotNull Function0<? extends CompletableFuture<Either<ErrorResult, T2>>> then,
         @NotNull Function2<? super T1, ? super T2, ? extends T3> combiner
      ) {
         Intrinsics.checkNotNullParameter(first, "first");
         Intrinsics.checkNotNullParameter(then, "then");
         Intrinsics.checkNotNullParameter(combiner, "combiner");
         CompletableFuture composed = first.andThenAsync(x$0 -> ComponentParticipant.Companion.compose$lambda$2(then, combiner, first, x$0));
         Intrinsics.checkNotNullExpressionValue(composed, "first.andThenAsync {\n   \u2026      }\n        }\n      }");
         return composed;
      }

      @JvmStatic
      @NotNull
      protected final <T> CompletableFuture<Either<ErrorResult, T>> compose(
         @NotNull Either<ErrorResult, ?> first, @NotNull Function0<? extends CompletableFuture<Either<ErrorResult, T>>> then
      ) {
         Intrinsics.checkNotNullParameter(first, "first");
         Intrinsics.checkNotNullParameter(then, "then");
         return ComponentParticipant.compose(first, then, compose$2.INSTANCE);
      }

      private static final Object compose$lambda$2$lambda$1$lambda$0(Function2 $combiner, Either $first, Object t2) {
         Intrinsics.checkNotNullParameter($combiner, "$combiner");
         Intrinsics.checkNotNullParameter($first, "$first");
         return $combiner.invoke($first.getRight(), t2);
      }

      private static final Either compose$lambda$2$lambda$1(Function2 $combiner, Either $first, Either errorOrT2) {
         Intrinsics.checkNotNullParameter($combiner, "$combiner");
         Intrinsics.checkNotNullParameter($first, "$first");
         Intrinsics.checkNotNullParameter(errorOrT2, "errorOrT2");
         return errorOrT2.mapRight(x$0 -> ComponentParticipant.Companion.compose$lambda$2$lambda$1$lambda$0($combiner, $first, x$0));
      }

      private static final CompletableFuture compose$lambda$2(Function0 $then, Function2 $combiner, Either $first, Object it) {
         Intrinsics.checkNotNullParameter($then, "$then");
         Intrinsics.checkNotNullParameter($combiner, "$combiner");
         Intrinsics.checkNotNullParameter($first, "$first");
         return ((CompletableFuture)$then.invoke()).thenApply(x$0 -> ComponentParticipant.Companion.compose$lambda$2$lambda$1($combiner, $first, (Either)x$0));
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\b\b\u0001\u0010\u0002*\u00020\u00032\u000e\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00052\u0006\u0010\u0007\u001a\u0002H\u0001H\n\u00a2\u0006\u0004\b\b\u0010\t",
         d2 = {
               "<anonymous>",
               "T",
               "A",
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
               "<anonymous parameter 0>",
               "",
               "kotlin.jvm.PlatformType",
               "y",
               "invoke",
               "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"
         }
      )
      static final class compose$2<T> extends Lambda<T> implements Function2<Object, T, T> {
         public static final ComponentParticipant.Companion.compose$2 INSTANCE = new ComponentParticipant.Companion.compose$2();

         compose$2() {
            super(2);
         }

         @Override
         public final T invoke(Object x, T y) {
            return (T)y;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001\"\b\b\u0000\u0010\u0005*\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "invoke"
      }
   )
   static final class deleteAllIssues$deleteFuture$1<A extends Component>
      extends Lambda<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>>
      implements Function0<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>> {
      final ComponentParticipant<A> this$0;

      deleteAllIssues$deleteFuture$1(ComponentParticipant $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> invoke() {
         return ComponentParticipant.access$createDeleteAllIssuesFuture(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {"<anonymous>", "", "A", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;", "productCode", "", "invoke"}
   )
   static final class determineTypeVariant$1<A extends Component> extends Lambda<Unit> implements Function1<Object, Unit> {
      final ComponentParticipant<A> this$0;

      determineTypeVariant$1(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@Nullable String productCode) {
         if (productCode != null) {
            TYPE_VARIANT typeVariant = ComponentParticipant.access$getProductCodeTypeVariantMapper$p(this.this$0).map(productCode);
            ComponentParticipant.access$update(this.this$0, this.this$0.getBaseAddressBook().getDataPoints().getTypeVariant(), typeVariant);
         } else {
            ComponentParticipant.access$update(
               this.this$0, this.this$0.getBaseAddressBook().getDataPoints().getTypeVariant(), ComponentParticipant.access$getDefaultTypeVariant$p(this.this$0)
            );
         }
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((String)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/vdurmont/semver4j/Semver;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
            "invoke"
      }
   )
   static final class doInit$1 extends Lambda<Semver> implements Function1<ShortVersion, Semver> {
      public static final ComponentParticipant.doInit$1 INSTANCE = new ComponentParticipant.doInit$1();

      doInit$1() {
         super(1);
      }

      @Nullable
      public final Semver invoke(@NotNull ShortVersion it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return SemverUtils.tryParseVersion(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001\"\b\b\u0000\u0010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\n\u00a2\u0006\u0002\b\n",
      d2 = {
            "<anonymous>",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "role",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
            "invoke"
      }
   )
   static final class doInit$10<A extends Component>
      extends Lambda<CompletableFuture<Either<ErrorResult, List<? extends BikeComponentIssue>>>>
      implements Function1<Object, CompletableFuture<Either<ErrorResult, List<? extends BikeComponentIssue>>>> {
      final ComponentParticipant<A> this$0;

      doInit$10(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final CompletableFuture<Either<ErrorResult, List<BikeComponentIssue>>> invoke(@NotNull IssueRole role) {
         Intrinsics.checkNotNullParameter(role, "role");
         return ComponentParticipant.access$getIssuesForRole(this.this$0, role);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public CompletableFuture<Either<ErrorResult, List<? extends BikeComponentIssue>>> invoke(Object p1) {
         return (CompletableFuture<Either<ErrorResult, List<? extends BikeComponentIssue>>>)(Object)this.invoke((IssueRole)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/vdurmont/semver4j/Semver;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
            "invoke"
      }
   )
   static final class doInit$2 extends Lambda<Semver> implements Function1<SoftwareVersion, Semver> {
      public static final ComponentParticipant.doInit$2 INSTANCE = new ComponentParticipant.doInit$2();

      doInit$2() {
         super(1);
      }

      @Nullable
      public final Semver invoke(@NotNull SoftwareVersion it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return SemverUtils.tryParseVersion(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/vdurmont/semver4j/Semver;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/SoftwareVersion;",
            "invoke"
      }
   )
   static final class doInit$3 extends Lambda<Semver> implements Function1<SoftwareVersion, Semver> {
      public static final ComponentParticipant.doInit$3 INSTANCE = new ComponentParticipant.doInit$3();

      doInit$3() {
         super(1);
      }

      @Nullable
      public final Semver invoke(@NotNull SoftwareVersion it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return SemverUtils.tryParseVersion(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/vdurmont/semver4j/Semver;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/ShortVersion;",
            "invoke"
      }
   )
   static final class doInit$4 extends Lambda<Semver> implements Function1<ShortVersion, Semver> {
      public static final ComponentParticipant.doInit$4 INSTANCE = new ComponentParticipant.doInit$4();

      doInit$4() {
         super(1);
      }

      @Nullable
      public final Semver invoke(@NotNull ShortVersion it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return SemverUtils.tryParseVersion(it.getValue());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "Lcom/vdurmont/semver4j/Semver;",
            "invoke"
      }
   )
   static final class doInit$5<A extends Component> extends Lambda<Unit> implements Function1<Object, Unit> {
      final ComponentParticipant<A> this$0;
      final ComponentDataPoints $dps;

      doInit$5(ComponentParticipant $receiver, ComponentDataPoints $dps) {
         super(1);
         this.this$0 = $receiver;
         this.$dps = $dps;
      }

      public final void invoke(@Nullable Semver it) {
         ComponentParticipant.access$update(this.this$0, this.$dps.getSoftwareUpdateAvailable(), null);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((Semver)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\b\b\u0000\u0010\u0004*\u00020\u00052\u001e\u0010\u0006\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0007H\n\u00a2\u0006\u0002\b\u000b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "<name for destructuring parameter 0>",
            "Lkotlin/Triple;",
            "",
            "",
            "Ljava/lang/Runnable;",
            "invoke"
      }
   )
   static final class doInit$6<A extends Component>
      extends Lambda<Either<ErrorResult, Unit>>
      implements Function1<Object, Either<ErrorResult, Unit>> {
      final ComponentParticipant<A> this$0;

      doInit$6(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Unit> invoke(@NotNull Triple<? extends List<String>, ? extends Runnable, ? extends Runnable> triple) {
         Intrinsics.checkNotNullParameter(triple, "<name for destructuring parameter 0>");
         List issueIds = (List)triple.component1();
         Runnable onSuccess = (Runnable)triple.component2();
         Runnable onError = (Runnable)triple.component3();
         return this.this$0.deleteIssues(issueIds, onSuccess, onError);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Either<ErrorResult, Unit> invoke(Object p1) {
         return (Either<ErrorResult, Unit>)(Object)this.invoke((Triple<? extends List<String>, ? extends Runnable, ? extends Runnable>)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001\"\b\b\u0000\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\n\u00a2\u0006\u0004\b\b\u0010\t",
      d2 = {
            "<anonymous>",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "invoke",
            "(Lkotlin/Unit;)Ljava/util/concurrent/CompletableFuture;"
      }
   )
   static final class doInit$7<A extends Component>
      extends Lambda<CompletableFuture<Either<ErrorResult, Unit>>>
      implements Function1<Unit, CompletableFuture<Either<ErrorResult, Unit>>> {
      final ComponentParticipant<A> this$0;

      doInit$7(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final CompletableFuture<Either<ErrorResult, Unit>> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return this.this$0.deleteAllIssues();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\b\b\u0000\u0010\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n\u00a2\u0006\u0004\b\b\u0010\t",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/IdentificationData;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$8<A extends Component>
      extends Lambda<Either<ErrorResult, IdentificationData>>
      implements Function1<Unit, Either<ErrorResult, IdentificationData>> {
      final ComponentParticipant<A> this$0;

      doInit$8(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, IdentificationData> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ComponentParticipant.access$getIdentificationData(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00030\u0001\"\b\b\u0000\u0010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n\u00a2\u0006\u0004\b\t\u0010\n",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "",
            "Lcom/bosch/ebike/diagnostic/common/bus/DataPoint;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "",
            "invoke",
            "(Lkotlin/Unit;)Lcom/bosch/ebike/diagnostic/common/common/either/Either;"
      }
   )
   static final class doInit$9<A extends Component>
      extends Lambda<Either<ErrorResult, Set<? extends DataPoint<?>>>>
      implements Function1<Object, Either<ErrorResult, Set<? extends DataPoint<?>>>> {
      final ComponentParticipant<A> this$0;

      doInit$9(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final Either<ErrorResult, Set<DataPoint<?>>> invoke(@NotNull Unit it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return ComponentParticipant.access$getAllDatapoints(this.this$0);
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Either<ErrorResult, Set<? extends DataPoint<?>>> invoke(Object p1) {
         return (Either<ErrorResult, Set<? extends DataPoint<?>>>)(Object)this.invoke((Unit)p1);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
            "invoke",
            "(Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;)Ljava/lang/Boolean;"
      }
   )
   static final class fetchIssuesByIndex$1$1 extends Lambda<Boolean> implements Function1<ExecuteInformationManagerCommandReturn, Boolean> {
      public static final ComponentParticipant.fetchIssuesByIndex$1$1 INSTANCE = new ComponentParticipant.fetchIssuesByIndex$1$1();

      fetchIssuesByIndex$1$1() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(@NotNull ExecuteInformationManagerCommandReturn it) {
         Intrinsics.checkNotNullParameter(it, "it");
         if (it.getReturnValue() == DiagnosticReturnValueEnum.SUCCESS) {
            return true;
         }

         ComponentParticipant.access$getLOGGER$cp().warn("Issue return value was non-successful, will skip it: {}", it.getReturnValue());
         return false;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BikeComponentIssue;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "returnValue",
            "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
            "invoke"
      }
   )
   static final class fetchIssuesByIndex$1$2<A extends Component>
      extends Lambda<BikeComponentIssue>
      implements Function1<ExecuteInformationManagerCommandReturn, BikeComponentIssue> {
      final ComponentParticipant<A> this$0;
      final IssueRole $role;

      fetchIssuesByIndex$1$2(ComponentParticipant $receiver, IssueRole $role) {
         super(1);
         this.this$0 = $receiver;
         this.$role = $role;
      }

      @Nullable
      public final BikeComponentIssue invoke(@NotNull ExecuteInformationManagerCommandReturn returnValue) {
         Intrinsics.checkNotNullParameter(returnValue, "returnValue");
         ComponentParticipant.access$getLOGGER$cp().debug("Issue return value by component: {}.", returnValue);
         BikeComponentIssueMetaData issueMetaData = this.this$0.toComponentIssueMetaData(returnValue);
         return ComponentParticipant.access$toComponentIssue(this.this$0, this.$role, issueMetaData);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001\"\b\b\u0000\u0010\u0005*\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "invoke"
      }
   )
   static final class fetchIssuesByIndexRaw$1$readIssueFuture$1<A extends Component>
      extends Lambda<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>>
      implements Function0<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>> {
      final ComponentParticipant<A> this$0;
      final int $issueIdx;
      final IssueRole $role;

      fetchIssuesByIndexRaw$1$readIssueFuture$1(ComponentParticipant $receiver, int $issueIdx, IssueRole $role) {
         super(0);
         this.this$0 = $receiver;
         this.$issueIdx = $issueIdx;
         this.$role = $role;
      }

      @NotNull
      public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> invoke() {
         return this.this$0.createReadIssueByNumberFuture(this.$issueIdx, this.$role);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001\"\b\b\u0000\u0010\u0005*\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "invoke"
      }
   )
   static final class getCompletableFuturesForDeletingIssues$deleteFuture$1<A extends Component>
      extends Lambda<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>>
      implements Function0<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>> {
      final ComponentParticipant<A> this$0;
      final String $issueId;

      getCompletableFuturesForDeletingIssues$deleteFuture$1(ComponentParticipant $receiver, String $issueId) {
         super(0);
         this.this$0 = $receiver;
         this.$issueId = $issueId;
      }

      @NotNull
      public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> invoke() {
         return this.this$0.createDeleteIssueFuture(this.$issueId);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001\"\b\b\u0000\u0010\u0005*\u00020\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Ljava/util/concurrent/CompletableFuture;",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "Lcom/bosch/ebike/bes3/messagebus/ExecuteInformationManagerCommandReturn;",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "invoke"
      }
   )
   static final class getIssuesForRole$issueCountFuture$1<A extends Component>
      extends Lambda<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>>
      implements Function0<CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>>> {
      final ComponentParticipant<A> this$0;
      final IssueRole $role;

      getIssuesForRole$issueCountFuture$1(ComponentParticipant $receiver, IssueRole $role) {
         super(0);
         this.this$0 = $receiver;
         this.$role = $role;
      }

      @NotNull
      public final CompletableFuture<Either<ErrorResult, ExecuteInformationManagerCommandReturn>> invoke() {
         return this.this$0.createIssueCountFuture(this.$role);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
            "invoke"
      }
   )
   static final class setupIssueSubscriptions$1<A extends Component> extends Lambda<Unit> implements Function1<Object, Unit> {
      final ComponentParticipant<A> this$0;

      setupIssueSubscriptions$1(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@Nullable RoleType it) {
         if (this.this$0.readOwn(this.this$0.getBaseAddressBook().getDataPoints().getConnectedState()) == EConnectedState.APPLICATION) {
            this.this$0.startReadOutOfComponentIssues();
         }
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((RoleType)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "allReadOut",
            "",
            "invoke",
            "(Ljava/lang/Boolean;)V"
      }
   )
   static final class subscribeComponentRuntimeState$1<A extends Component> extends Lambda<Unit> implements Function1<Object, Unit> {
      final ComponentParticipant<A> this$0;

      subscribeComponentRuntimeState$1(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@Nullable Boolean allReadOut) {
         if (Intrinsics.areEqual(true, allReadOut)) {
            this.this$0.updateComponentRuntimeState();
         }
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((Boolean)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n\u00a2\u0006\u0002\b\u0006",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "connectedInBootloader",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;",
            "invoke"
      }
   )
   static final class subscribeComponentRuntimeState$2<A extends Component> extends Lambda<Unit> implements Function1<Object, Unit> {
      final ComponentParticipant<A> this$0;

      subscribeComponentRuntimeState$2(ComponentParticipant $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      public final void invoke(@Nullable EConnectedState connectedInBootloader) {
         if (connectedInBootloader == EConnectedState.BOOTLOADER) {
            this.this$0.updateComponentRuntimeState();
         }
      }

      // Brückenmethode (im Bytecode vorhanden, von Vineflower weggelassen)
      public Unit invoke(Object p1) {
         this.invoke((EConnectedState)p1);
         return Unit.INSTANCE;
      }
   }

   @DebugMetadata(
      f = "ComponentParticipant.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.base.domain.bike.service.bike.subcomponents.ComponentParticipant$subscribeConnectedState$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@",
      d2 = {
            "<anonymous>",
            "",
            "A",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
            "it",
            "Lcom/bosch/ebike/diagnostic/common/common/data/EConnectedState;"
      }
   )
   static final class subscribeConnectedState$1<A extends Component>
      extends SuspendLambda
      implements Function2<EConnectedState, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final ComponentParticipant<A> this$0;

      subscribeConnectedState$1(ComponentParticipant $receiver, Continuation $completion) {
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
               EConnectedState it = (EConnectedState)this.L$0;
               ComponentParticipant.access$updateConnectedState(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         ComponentParticipant.subscribeConnectedState$1 continuation = new ComponentParticipant.subscribeConnectedState$1(this.this$0, $completion);
         continuation.L$0 = value;
         return continuation;
      }

      @Nullable
      public final Object invoke(@NotNull EConnectedState p1, @Nullable Continuation<? super Unit> p2) {
         return ((ComponentParticipant.subscribeConnectedState$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;
      public static final int[] $EnumSwitchMapping$1;

      static {
         int[] switchMapping = new int[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.values().length];
         switchMapping[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.BOOTLOADER.ordinal()] = 1;
         switchMapping[com.bosch.ebike.diagnostic.common.common.data.EConnectedState.APPLICATION.ordinal()] = 2;
         $EnumSwitchMapping$0 = switchMapping;
         switchMapping = new int[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.values().length];
         switchMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.BOSCH.ordinal()] = 1;
         switchMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.OEM.ordinal()] = 2;
         switchMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.SP.ordinal()] = 3;
         switchMapping[com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components.IssueRole.IBD.ordinal()] = 4;
         $EnumSwitchMapping$1 = switchMapping;
      }
   }
}
