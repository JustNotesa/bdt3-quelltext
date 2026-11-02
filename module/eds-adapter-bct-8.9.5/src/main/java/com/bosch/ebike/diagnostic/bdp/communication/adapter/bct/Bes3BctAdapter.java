package com.bosch.ebike.diagnostic.bdp.communication.adapter.bct;

import com.bosch.ebike.diagnostic.bdp.communication.adapter.bct.Bes3BctAdapter.Companion.BctProtocolErrorToBctActionIssueIdMapper;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.BctIssue;
import com.bosch.ebike.diagnostic.base.domain.framework.util.threading.Sleeper;
import com.bosch.ebike.diagnostic.base.domain.service.common.issues.IssueIdToComponentIssueMapper;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.communication.bct.bes3.Bes3BctProtocol;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctIssue;
import com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctStatus;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.BctCommand;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.BctQuery;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.BctRuntime;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.BctTrigger;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.Bes3BctDatamining;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.EmptyQueryPayload;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.QueryPayload;
import com.bosch.ebike.diagnostic.communication.bct.bes3.query.QueryPayloadsKt;
import com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctDatamining;
import com.bosch.ebike.diagnostic.domain.bct.api.adapter.BctProtocolError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctInterface;
import com.bosch.ebike.diagnostic.domain.bct.api.communication.BctStatusInfo;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctDomainElement;
import com.bosch.ebike.diagnostic.domain.bct.api.data.BctDomain.BctProductCode;
import com.bosch.ebike.diagnostic.domain.bct.api.mapper.BctErrorToComponentIssueMapper;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctGeneralStatus;
import com.bosch.ebike.diagnostic.domain.bct.api.status.BctOperationStatus;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.UUID;
import kotlin.ExperimentalStdlibApi;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.RetryContext;
import org.springframework.retry.RetryException;
import org.springframework.retry.support.RetryTemplate;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00bc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001^B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0014\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016JA\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0016J\"\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0\r2\u0006\u0010\u001e\u001a\u00020\u000fH\u0016J \u0010\u001f\u001a\u001a\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00160 0\rH\u0016J\u0014\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\rH\u0016J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020&0\rH\u0016J\u0014\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u001a\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001d0\rH\u0016J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020+0\rH\u0016J\u0014\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\rH\u0016J\u0014\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\rH\u0016J\u0014\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\b\u00101\u001a\u000202H\u0016J\u0014\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\b\u00104\u001a\u000205H\u0016J\u0014\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\rH\u0016J\u0014\u00108\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\rH\u0016J\u0014\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\rH\u0016J\b\u0010<\u001a\u00020\u000fH\u0016J\r\u0010=\u001a\u00020\u000fH\u0000\u00a2\u0006\u0002\b>J\u0010\u0010?\u001a\u00020\u000e2\u0006\u0010@\u001a\u00020#H\u0002J!\u0010A\u001a\u00020\u000f2\u0012\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020D0CH\u0000\u00a2\u0006\u0002\bEJ\r\u0010F\u001a\u00020\u000fH\u0000\u00a2\u0006\u0002\bGJ\u0014\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\rH\u0016J\u0014\u0010J\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\rH\u0016J\u0014\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00160\rH\u0016J\u0014\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\rH\u0016J@\u0010M\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002HN0\r\"\u0004\b\u0000\u0010N2\u0006\u0010O\u001a\u00020P2\b\b\u0002\u0010Q\u001a\u00020R2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020T\u0012\u0004\u0012\u0002HN0CH\u0002J\u001c\u0010U\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020#0\r2\u0006\u0010O\u001a\u00020PH\u0002J\u001c\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010W\u001a\u00020XH\u0016J\u001c\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010W\u001a\u00020XH\u0016J\u001c\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010Z\u001a\u00020[H\u0002J\u001a\u0010\\\u001a\u0004\u0018\u00010#2\u0006\u0010O\u001a\u00020P2\u0006\u0010]\u001a\u00020TH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006_",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/Bes3BctAdapter;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctInterface;",
         "bes3BctProtocol",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/Bes3BctProtocol;",
         "issueIdToComponentIssueMapper",
         "Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueIdToComponentIssueMapper;",
         "sleeper",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/util/threading/Sleeper;",
         "(Lcom/bosch/ebike/diagnostic/communication/bct/bes3/Bes3BctProtocol;Lcom/bosch/ebike/diagnostic/base/domain/service/common/issues/IssueIdToComponentIssueMapper;Lcom/bosch/ebike/diagnostic/base/domain/framework/util/threading/Sleeper;)V",
         "retryTemplate",
         "Lorg/springframework/retry/support/RetryTemplate;",
         "kotlin.jvm.PlatformType",
         "connectBattery",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctError;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
         "createSpecificBctActionIssue",
         "",
         "issues",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/common/BctIssue;",
         "value",
         "",
         "fixIssueId",
         "Lkotlin/UInt;",
         "createSpecificBctActionIssue-jXDDuk8",
         "(Ljava/util/List;Lcom/bosch/ebike/diagnostic/common/common/either/Either;I)V",
         "deleteAllIssues",
         "getBctActionIssues",
         "",
         "status",
         "getBctMiningData",
         "Ljava/util/EnumMap;",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctDatamining;",
         "getBootloaderVersionBbp",
         "",
         "getDisconnectTimeout",
         "getFullChargeCycles",
         "",
         "getHwVersionBbp",
         "getHwVersionBct",
         "getIssues",
         "getLastBikeId",
         "Ljava/util/UUID;",
         "getManufacturingDateBbp",
         "getMeasuredCapacity",
         "getNomCapacity",
         "getPartNumberBbp",
         "getPartNumberBct",
         "getProductCode",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctProductCode;",
         "getProductCodeBbp",
         "getProductName",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctDomain$BctDomainElement;",
         "getProductNameBbp",
         "getRemainingRuntimeDischarge",
         "getRemainingRuntimeMeasurement",
         "getSerialNumberBbp",
         "getSerialNumberBct",
         "getSoc",
         "getStatus",
         "getStatusRetried",
         "getStatusRetried$eds_adapter_bct",
         "getStatusWithAdditionalErrorString",
         "errorMessage",
         "getStatusWithout",
         "without",
         "Lkotlin/Function1;",
         "",
         "getStatusWithout$eds_adapter_bct",
         "getStatusWithoutLastCommandInProgress",
         "getStatusWithoutLastCommandInProgress$eds_adapter_bct",
         "getSwVersionBbp",
         "getSwVersionBct",
         "getTotalRuntimeDischarge",
         "getTotalRuntimeMeasurement",
         "reinitBattery",
         "sendCommand",
         "R",
         "command",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctCommand;",
         "queryPayload",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/QueryPayload;",
         "responsePayloadMapper",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;",
         "sendCommandWithEmptyQueryPayload",
         "startBctAction",
         "bctAction",
         "Lcom/bosch/ebike/diagnostic/domain/bct/api/data/BctAction;",
         "stopBctAction",
         "trigger",
         "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/query/BctTrigger;",
         "validateResponse",
         "response",
         "Companion",
         "eds-adapter-bct"
   }
)
@ExperimentalUnsignedTypes
@ExperimentalStdlibApi
public final class Bes3BctAdapter implements BctInterface {
   @NotNull
   public static final Bes3BctAdapter.Companion Companion = new Bes3BctAdapter.Companion(null);
   @NotNull
   private final Bes3BctProtocol bes3BctProtocol;
   @NotNull
   private final IssueIdToComponentIssueMapper issueIdToComponentIssueMapper;
   @NotNull
   private final Sleeper sleeper;
   private final RetryTemplate retryTemplate;
   @JvmField
   @NotNull
   public static final Logger LOGGER;
   public static final long TRIGGER_COMMAND_DELAY_MS = 200L;
   public static final long GET_STATUS_BACK_OFF_MS = 150L;
   public static final int GET_STATUS_MAX_ATTEMPTS = 7;
   public static final int BCT_ACTION_ISSUE_PREFIX = 11259904;
   public static final int CAPACITY_MEASUREMENT_ISSUE_ID = 11262976;
   public static final int WINTER_STORAGE_ISSUE_ID = 11263232;
   @NotNull
   public static final String GET_STATUS_RETRY_MSG = "Retry BCT.getStatus";

   public Bes3BctAdapter(
      @NotNull Bes3BctProtocol bes3BctProtocol, @NotNull IssueIdToComponentIssueMapper issueIdToComponentIssueMapper, @NotNull Sleeper sleeper
   ) {
      super();
      Intrinsics.checkNotNullParameter(bes3BctProtocol, "bes3BctProtocol");
      Intrinsics.checkNotNullParameter(issueIdToComponentIssueMapper, "issueIdToComponentIssueMapper");
      Intrinsics.checkNotNullParameter(sleeper, "sleeper");
      this.bes3BctProtocol = bes3BctProtocol;
      this.issueIdToComponentIssueMapper = issueIdToComponentIssueMapper;
      this.sleeper = sleeper;
      this.retryTemplate = RetryTemplate.builder().maxAttempts(7).fixedBackoff(150L).retryOn(RetryException.class).build();
   }

   @NotNull
   @Override
   public Either<BctError, String> getSerialNumberBct() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_SERIAL_NUMBER_BCT);
   }

   @NotNull
   @Override
   public Either<BctError, String> getHwVersionBct() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_HARDWARE_VERSION_BCT);
   }

   @NotNull
   @Override
   public Either<BctError, String> getSwVersionBct() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_SOFTWARE_VERSION_BCT);
   }

   @NotNull
   @Override
   public Either<BctError, String> getPartNumberBct() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_PART_NUMBER_BCT);
   }

   @NotNull
   @Override
   public Either<BctError, String> getSerialNumberBbp() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_SERIAL_NUMBER_BBP);
   }

   @NotNull
   @Override
   public Either<BctError, String> getManufacturingDateBbp() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_MANUFACTURING_DATE_BBP);
   }

   @NotNull
   @Override
   public Either<BctError, Integer> getNomCapacity() {
      return sendCommand$default(this, BctCommand.GET_NOM_CAPACITY, null, Bes3BctAdapter.getNomCapacity$1.INSTANCE, 2, null);
   }

   @NotNull
   @Override
   public Either<BctError, String> getPartNumberBbp() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_PART_NUMBER_BBP);
   }

   @NotNull
   @Override
   public Either<BctError, String> getProductCodeBbp() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_PRODUCT_CODE_BBP);
   }

   @NotNull
   @Override
   public Either<BctError, String> getProductNameBbp() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_PRODUCT_NAME_BBP);
   }

   @NotNull
   @Override
   public Either<BctError, String> getSwVersionBbp() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_APPLICATION_VERSION_BBP);
   }

   @NotNull
   @Override
   public Either<BctError, String> getBootloaderVersionBbp() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_BOOTLOADER_VERSION_BBP);
   }

   @NotNull
   @Override
   public Either<BctError, String> getHwVersionBbp() {
      return this.sendCommandWithEmptyQueryPayload(BctCommand.GET_HARDWARE_VERSION_BBP);
   }

   @NotNull
   @Override
   public Either<BctError, UUID> getLastBikeId() {
      return sendCommand$default(this, BctCommand.GET_LAST_BIKE_ID, null, Bes3BctAdapter.getLastBikeId$1.INSTANCE, 2, null);
   }

   @NotNull
   @Override
   public Either<BctError, Double> getFullChargeCycles() {
      return sendCommand$default(this, BctCommand.GET_FULL_CHARGE_CYCLES, null, Bes3BctAdapter.getFullChargeCycles$1.INSTANCE, 2, null);
   }

   @NotNull
   @Override
   public BctStatusInfo getStatus() {
      Either response = sendCommand$default(this, BctCommand.GET_STATUS, null, Bes3BctAdapter.getStatus$response$1.INSTANCE, 2, null);
      BctStatusInfo status;
      if (response.isRight()) {
         Bes3StatusMapper.Companion statusMapper = Bes3StatusMapper.Companion;
         Object rightValue = response.getRight();
         Intrinsics.checkNotNullExpressionValue(rightValue, "response.right");
         status = statusMapper.getCompleteStatus((Bes3BctStatus)rightValue);
      } else {
         status = ((BctError)response.getLeft()).getStatus();
      }

      return status;
   }

   @NotNull
   public final BctStatusInfo getStatusWithout$eds_adapter_bct(@NotNull Function1<? super BctStatusInfo, Boolean> without) {
      Intrinsics.checkNotNullParameter(without, "without");
      BctStatusInfo status = this.getStatus();
      BctStatusInfo acceptedStatus = !without.invoke(status) ? status : null;
      if (acceptedStatus == null) {
         LOGGER.info("Retry BCT.getStatus");
         Unit it = Unit.INSTANCE;
         throw new RetryException("Retry BCT.getStatus");
      } else {
         return acceptedStatus;
      }
   }

   @NotNull
   public final BctStatusInfo getStatusWithoutLastCommandInProgress$eds_adapter_bct() {
      return this.getStatusWithout$eds_adapter_bct(Bes3BctAdapter.getStatusWithoutLastCommandInProgress$1.INSTANCE);
   }

   @NotNull
   public final BctStatusInfo getStatusRetried$eds_adapter_bct() {
      Object statusRaw = this.retryTemplate.execute(lp$0 -> Bes3BctAdapter.getStatusRetried$lambda$1(this, (org.springframework.retry.RetryContext)lp$0), lp$0 -> Bes3BctAdapter.getStatusRetried$lambda$2((org.springframework.retry.RetryContext)lp$0));
      Intrinsics.checkNotNullExpressionValue(statusRaw, "retryTemplate.execute(Re\u2026NEXPECTED_RESPONSE)\n    }");
      return (BctStatusInfo)statusRaw;
   }

   @NotNull
   @Override
   public Either<BctError, BctStatusInfo> connectBattery() {
      Either response = this.trigger(BctTrigger.CONNECT_BATTERY);
      BctStatusInfo status = this.getStatus();
      if (response.isRight()) {
         Either rightResult = Either.right(status);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(status)");
         return rightResult;
      } else {
         Either leftResult = Either.left(new BctError(status));
         Intrinsics.checkNotNullExpressionValue(leftResult, "left(BctError(status))");
         return leftResult;
      }
   }

   private final Either<BctError, Unit> trigger(BctTrigger trigger) {
      Either response = this.sendCommand(BctCommand.TRIGGER, trigger, Bes3BctAdapter.trigger$response$1.INSTANCE);
      this.sleeper.threadSleep(200L);
      return response;
   }

   @NotNull
   @Override
   public Either<BctError, Unit> reinitBattery() {
      return this.trigger(BctTrigger.REINITIALISATION);
   }

   @NotNull
   @Override
   public Either<BctError, Unit> startBctAction(@NotNull BctAction bctAction) {
      Intrinsics.checkNotNullParameter(bctAction, "bctAction");

      BctTrigger trigger = switch (Bes3BctAdapter.WhenMappings.$EnumSwitchMapping$0[bctAction.ordinal()]) {
         case 1 -> BctTrigger.START_MEASUREMENT;
         case 2 -> BctTrigger.START_DISCHARGE;
         default -> throw new NoWhenBranchMatchedException();
      };
      return this.trigger(trigger);
   }

   @NotNull
   @Override
   public Either<BctError, Unit> stopBctAction(@NotNull BctAction bctAction) {
      Intrinsics.checkNotNullParameter(bctAction, "bctAction");

      BctTrigger trigger = switch (Bes3BctAdapter.WhenMappings.$EnumSwitchMapping$0[bctAction.ordinal()]) {
         case 1 -> BctTrigger.STOP_MEASUREMENT;
         case 2 -> BctTrigger.STOP_DISCHARGE;
         default -> throw new NoWhenBranchMatchedException();
      };
      return this.trigger(trigger);
   }

   @NotNull
   @Override
   public Either<BctError, List<BctIssue>> getIssues() {
      Either issuesResult = sendCommand$default(this, BctCommand.GET_NUMBER_OF_ISSUES, null, Bes3BctAdapter.getIssues$1.INSTANCE, 2, null)
         .mapRight(lp$0 -> Bes3BctAdapter.getIssues$lambda$6(this, (Integer)lp$0));
      Intrinsics.checkNotNullExpressionValue(issuesResult, "sendCommand(BctCommand.G\u2026}.filterNotNull()\n      }");
      return issuesResult;
   }

   @NotNull
   @Override
   public Either<BctError, EnumMap<BctDatamining, Integer>> getBctMiningData() {
      EnumMap retValue = new EnumMap<>(BctDatamining.class);
      ObjectRef error = new ObjectRef();
      error.element = (new BctError(
         new BctStatusInfo(
            BctGeneralStatus.UNKNOWN_HW_STATUS,
            BctOperationStatus.UNKNOWN_HW_STATUS,
            BctProtocolError.UNKNOWN_HW_ERROR,
            "Initial Error - should never be thrown"
         )
      ));
      BooleanRef isError = new BooleanRef();
      Object[] $this$forEach$iv = Bes3BctDatamining.values();
      int dataminingIndex = 0;

      for (int dataminingCount = $this$forEach$iv.length; dataminingIndex < dataminingCount; dataminingIndex++) {
         Object element$iv = $this$forEach$iv[dataminingIndex];
         Bes3BctDatamining bes3BctDatamining = (Bes3BctDatamining)element$iv;
         if (bes3BctDatamining != Bes3BctDatamining.UNKNOWN) {
            this.sendCommand(
                  BctCommand.READ_BCT_MINING_DATA, QueryPayloadsKt.createQueryPayload(bes3BctDatamining.asInt()), Bes3BctAdapter.getBctMiningData$1$1.INSTANCE
               )
               .mapRight(lp$0 -> Bes3BctAdapter.getBctMiningData$lambda$9$lambda$7(bes3BctDatamining, retValue, isError, (kotlin.Pair)lp$0))
               .mapLeft(lp$0 -> Bes3BctAdapter.getBctMiningData$lambda$9$lambda$8(error, isError, (com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError)lp$0));
         }
      }

      Either miningResult;
      if (isError.element) {
         miningResult = Either.left(error.element);
         Intrinsics.checkNotNullExpressionValue(miningResult, "{\n      left(error)\n    }");
      } else {
         miningResult = Either.right(retValue);
         Intrinsics.checkNotNullExpressionValue(miningResult, "{\n      right(retValue)\n    }");
      }

      return miningResult;
   }

   @NotNull
   @Override
   public Either<BctError, List<BctIssue>> getBctActionIssues(@NotNull BctStatusInfo status) {
      Intrinsics.checkNotNullParameter(status, "status");
      if (status.getGeneralStatus() != BctGeneralStatus.OK) {
         LOGGER.error("getBctActionIssues not possible in this state: {}", status.getGeneralStatus());
         Either errorResult = Either.left(new BctError(status));
         Intrinsics.checkNotNullExpressionValue(errorResult, "left(BctError(status))");
         return errorResult;
      }

      if (status.getOperationStatus() != BctOperationStatus.MEASUREMENT_ERROR && status.getOperationStatus() != BctOperationStatus.DISCHARGE_ERROR) {
         Either emptyListResult = Either.right(CollectionsKt.emptyList());
         Intrinsics.checkNotNullExpressionValue(emptyListResult, "right(emptyList())");
         return emptyListResult;
      }

      BctIssue[] issueArray = new BctIssue[1];
      Object issueIdBox = status.getBctProtocolError();
      issueIdBox = ((Function1)BctProtocolErrorToBctActionIssueIdMapper.INSTANCE).invoke(issueIdBox);
      IssueIdToComponentIssueMapper issueMapper = this.issueIdToComponentIssueMapper;
      int p0 = KotlinBruecke.UInt_unbox$impl((UInt)issueIdBox);
      byte arrayIndex = 0;
      BctIssue[] issueArrayTarget = issueArray;
      BctIssue issue = IssueIdToComponentIssueMapper.map$VpqY9s0$default(issueMapper, p0, (short)0, new Object[0], 2, null);
      issueArrayTarget[arrayIndex] = issue;
      List issues = CollectionsKt.mutableListOf(issueArray);
      if (status.getOperationStatus() == BctOperationStatus.MEASUREMENT_ERROR) {
         this.createSpecificBctActionIssue$jXDDuk8(issues, this.getMeasuredCapacity(), 11262976);
      }

      if (status.getOperationStatus() == BctOperationStatus.DISCHARGE_ERROR) {
         this.createSpecificBctActionIssue$jXDDuk8(issues, this.getSoc(), 11263232);
      }

      Either issuesResult = Either.right(CollectionsKt.filterNotNull(issues));
      Intrinsics.checkNotNullExpressionValue(issuesResult, "right(issues.filterNotNull())");
      return issuesResult;
   }

   private final void createSpecificBctActionIssue$jXDDuk8(List<BctIssue> issues, Either<BctError, Integer> value, int fixIssueId) {
      value.handleRight(lp$0 -> Bes3BctAdapter.createSpecificBctActionIssue_jXDDuk8$lambda$10(issues, this, fixIssueId, (Integer)lp$0));
   }

   @NotNull
   @Override
   public Either<BctError, Integer> getTotalRuntimeMeasurement() {
      return this.sendCommand(BctCommand.GET_RUNTIME, BctRuntime.TOTAL_RUNTIME_MEASUREMENT, Bes3BctAdapter.getTotalRuntimeMeasurement$1.INSTANCE);
   }

   @NotNull
   @Override
   public Either<BctError, Integer> getRemainingRuntimeMeasurement() {
      return this.sendCommand(BctCommand.GET_RUNTIME, BctRuntime.REMAINING_RUNTIME_MEASUREMENT, Bes3BctAdapter.getRemainingRuntimeMeasurement$1.INSTANCE);
   }

   @NotNull
   @Override
   public Either<BctError, Integer> getTotalRuntimeDischarge() {
      return this.sendCommand(BctCommand.GET_RUNTIME, BctRuntime.TOTAL_RUNTIME_DISCHARGE, Bes3BctAdapter.getTotalRuntimeDischarge$1.INSTANCE);
   }

   @NotNull
   @Override
   public Either<BctError, Integer> getRemainingRuntimeDischarge() {
      return this.sendCommand(BctCommand.GET_RUNTIME, BctRuntime.REMAINING_RUNTIME_DISCHARGE, Bes3BctAdapter.getRemainingRuntimeDischarge$1.INSTANCE);
   }

   @NotNull
   @Override
   public Either<BctError, Integer> getDisconnectTimeout() {
      return this.sendCommand(BctCommand.GET_RUNTIME, BctRuntime.DISCONNECT_TIMEOUT, Bes3BctAdapter.getDisconnectTimeout$1.INSTANCE);
   }

   @NotNull
   @Override
   public Either<BctError, Integer> getMeasuredCapacity() {
      return sendCommand$default(this, BctCommand.GET_MEAS_CAPACITY, null, Bes3BctAdapter.getMeasuredCapacity$1.INSTANCE, 2, null);
   }

   @NotNull
   @Override
   public Either<BctError, Integer> getSoc() {
      Either soc = sendCommand$default(this, BctCommand.GET_DISPLAY_SOC, null, Bes3BctAdapter.getSoc$soc$1.INSTANCE, 2, null);
      return soc.isLeft() && ((BctError)soc.getLeft()).getStatus().getGeneralStatus() == BctGeneralStatus.COMMAND_REFUSED
         ? sendCommand$default(this, BctCommand.GET_SOC, null, Bes3BctAdapter.getSoc$1.INSTANCE, 2, null)
         : soc;
   }

   @NotNull
   @Override
   public BctDomainElement getProductName() {
      return BctDomainElement.BCT;
   }

   @NotNull
   @Override
   public BctProductCode getProductCode() {
      return BctProductCode.BCT3990;
   }

   private final Either<BctError, String> sendCommandWithEmptyQueryPayload(BctCommand command) {
      return sendCommand$default(this, command, null, Bes3BctAdapter.sendCommandWithEmptyQueryPayload$1.INSTANCE, 2, null);
   }

   private final synchronized <R> Either<BctError, R> sendCommand(
      BctCommand command, QueryPayload queryPayload, Function1<? super BctResponse, ? extends R> responsePayloadMapper
   ) {
      BctQuery query = new BctQuery(command, queryPayload);
      BctResponse response = this.bes3BctProtocol.send(query);
      Logger logger = LOGGER;
      Object[] logArguments = new Object[]{command, queryPayload, response};
      logger.debug("BDP ---> BCT: send command {} with Payload: {}. Response: {}", logArguments);
      Either result;
      if (response.isError()) {
         LOGGER.error("BDP <--- BCT: ERROR while trying to " + command);
         result = Either.left(
            command == BctCommand.GET_STATUS
               ? new BctError(Bes3StatusMapper.Companion.getCompleteStatus(response.payloadAsStatus()))
               : this.getStatusWithAdditionalErrorString(response.payloadAsString())
         );
         Intrinsics.checkNotNullExpressionValue(result, "{\n      LOGGER.error(\"BD\u2026payloadAsString()))\n    }");
      } else {
         String validationMessage = this.validateResponse(command, response);
         if (validationMessage != null) {
            LOGGER.error(validationMessage);
            Either validationErrorResult = Either.left(
               new BctError(
                  new BctStatusInfo(
                     BctGeneralStatus.UNKNOWN_HW_STATUS, BctOperationStatus.UNKNOWN_HW_STATUS, BctProtocolError.UNEXPECTED_RESPONSE, validationMessage
                  )
               )
            );
            Intrinsics.checkNotNullExpressionValue(validationErrorResult, "left(BctError(\n         \u2026     validationMessage)))");
            return validationErrorResult;
         }

         Either responsePayload;
         try {
            Object responsePayloadx = responsePayloadMapper.invoke(response);
            LOGGER.debug("BDP <--- BCT: (no error) reply: {}", responsePayloadx);
            responsePayload = Either.right(responsePayloadx);
         } catch (IllegalArgumentException e) {
            LOGGER.error("Something went wrong while mapping BCT response.", e);
            responsePayload = Either.left(this.getStatusWithAdditionalErrorString(String.valueOf(e.getMessage())));
         }

         Either payloadResult = responsePayload;
         Intrinsics.checkNotNullExpressionValue(payloadResult, "{\n      val validationMe\u2026)\n        }\n      }\n    }");
         result = payloadResult;
      }

      return result;
   }

   static Either sendCommand$default(Bes3BctAdapter adapter, BctCommand command, QueryPayload queryPayload, Function1 responsePayloadMapper, int mask, Object marker) {
      if ((mask & 2) != 0) {
         queryPayload = EmptyQueryPayload.INSTANCE;
      }

      return adapter.sendCommand(command, queryPayload, responsePayloadMapper);
   }

   private final String validateResponse(BctCommand command, BctResponse response) {
      if (command.asInt() != response.commandId()) {
         return "Response commandId " + response.commandId() + " is different from query commandId " + command.asInt();
      }

      if (command.getResponsePayloadSize() != null) {
         Integer expectedPayloadSize = command.getResponsePayloadSize();
         int actualPayloadSize = response.getPayload().length;
         if (expectedPayloadSize == null) {
            return "Expected payload size is "
               + command.getResponsePayloadSize()
               + " but Response payload size is "
               + response.getPayload().length
               + " for BctCommand "
               + command;
         }

         if (expectedPayloadSize != actualPayloadSize) {
            return "Expected payload size is "
               + command.getResponsePayloadSize()
               + " but Response payload size is "
               + response.getPayload().length
               + " for BctCommand "
               + command;
         }
      }

      return null;
   }

   private final BctError getStatusWithAdditionalErrorString(String errorMessage) {
      BctStatusInfo status = this.getStatus();
      return new BctError(new BctStatusInfo(status.getGeneralStatus(), status.getOperationStatus(), status.getBctProtocolError(), errorMessage));
   }

   @NotNull
   @Override
   public Either<BctError, BctStatusInfo> deleteAllIssues() {
      Either deleteResult = sendCommand$default(this, BctCommand.GET_NUMBER_OF_ISSUES, null, Bes3BctAdapter.deleteAllIssues$1.INSTANCE, 2, null)
         .observeLeft(lp$0 -> Bes3BctAdapter.deleteAllIssues$lambda$11((com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError)lp$0))
         .mapRight(lp$0 -> Bes3BctAdapter.deleteAllIssues$lambda$18(this, (Integer)lp$0));
      Intrinsics.checkNotNullExpressionValue(deleteResult, "sendCommand(BctCommand.G\u2026     latestStatus\n      }");
      return deleteResult;
   }

   private static final BctStatusInfo getStatusRetried$lambda$1(Bes3BctAdapter this$0, RetryContext it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return this$0.getStatusWithoutLastCommandInProgress$eds_adapter_bct();
   }

   private static final BctStatusInfo getStatusRetried$lambda$2(RetryContext it) {
      return new BctStatusInfo(
         BctGeneralStatus.STUCK_IN_LAST_COMMAND, BctOperationStatus.BCT_NOT_RESPONSIVE, BctProtocolError.UNEXPECTED_RESPONSE, null, 8, null
      );
   }

   private static final BctIssue getIssues$lambda$6$lambda$5$lambda$3(BctErrorToComponentIssueMapper $tmp0, BctError p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (BctIssue)$tmp0.invoke(p0);
   }

   private static final BctIssue getIssues$lambda$6$lambda$5$lambda$4(Bes3BctAdapter this$0, Bes3BctIssue right) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return this$0.issueIdToComponentIssueMapper.map$VpqY9s0(right.getIssueId$pVg5ArA(), right.getNumberOfOccurrences$Mh2AYeg());
   }

   private static final List getIssues$lambda$6(Bes3BctAdapter this$0, Integer num) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullExpressionValue(num, "num");
      int issueCount = num;
      ArrayList issueList = new ArrayList(issueCount);

      for (int loopIndex = 0; loopIndex < issueCount; loopIndex++) {
         int issueIndex = loopIndex;
         int it = issueIndex;
         ArrayList issueListTarget = issueList;
         issueListTarget.add(
            Either.fromEither(
               this$0.sendCommand(BctCommand.READ_ISSUE, QueryPayloadsKt.createQueryPayload(it), Bes3BctAdapter.getIssues$2$1$1.INSTANCE)
                  .map(lp$0 -> Bes3BctAdapter.getIssues$lambda$6$lambda$5$lambda$3(com.bosch.ebike.diagnostic.domain.bct.api.mapper.BctErrorToComponentIssueMapper.INSTANCE, (com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError)lp$0), lp$0 -> Bes3BctAdapter.getIssues$lambda$6$lambda$5$lambda$4(this$0, (com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctIssue)lp$0))
            )
         );
      }

      return CollectionsKt.filterNotNull(issueList);
   }

   private static final Unit getBctMiningData$lambda$9$lambda$7(Bes3BctDatamining $bes3BctDatamining, EnumMap $retValue, BooleanRef $isError, Pair it) {
      Intrinsics.checkNotNullParameter($bes3BctDatamining, "$bes3BctDatamining");
      Intrinsics.checkNotNullParameter($retValue, "$retValue");
      Intrinsics.checkNotNullParameter($isError, "$isError");
      if ($bes3BctDatamining == it.getFirst()) {
         $retValue.put(Bes3BctDataminingMapper.Companion.getDatamining((Bes3BctDatamining)it.getFirst()), it.getSecond());
      } else {
         LOGGER.error("Datamining Request error, asked for {} but got {}", $bes3BctDatamining, it.getFirst());
         $isError.element = true;
      }

      return Unit.INSTANCE;
   }

   private static final Unit getBctMiningData$lambda$9$lambda$8(ObjectRef $error, BooleanRef $isError, BctError it) {
      Intrinsics.checkNotNullParameter($error, "$error");
      Intrinsics.checkNotNullParameter($isError, "$isError");
      LOGGER.error("Error when requesting datamining: {}", it);
      Intrinsics.checkNotNullExpressionValue(it, "it");
      $error.element = it;
      $isError.element = true;
      return Unit.INSTANCE;
   }

   private static final void createSpecificBctActionIssue_jXDDuk8$lambda$10(List $issues, Bes3BctAdapter this$0, int $fixIssueId, Integer it) {
      Intrinsics.checkNotNullParameter($issues, "$issues");
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      IssueIdToComponentIssueMapper issueMapper = this$0.issueIdToComponentIssueMapper;
      Object[] issueArgs = new Object[1];
      Intrinsics.checkNotNullExpressionValue(it, "it");
      issueArgs[0] = it;
      $issues.add(issueMapper.map$VpqY9s0($fixIssueId, (short)1, issueArgs));
   }

   private static final void deleteAllIssues$lambda$11(BctError it) {
      LOGGER.error("Can't deleteAllIssues. Command GET_NUMBER_OF_ISSUES failed : " + it.getStatus());
   }

   private static final void deleteAllIssues$lambda$18$lambda$17$lambda$12(int $index, BctError bctError) {
      LOGGER.error("Command DELETE_ISSUE failed at index: " + $index + ". " + bctError.getStatus());
   }

   private static final void deleteAllIssues$lambda$18$lambda$17$lambda$16(Bes3BctAdapter this$0, ObjectRef $latestStatus, int $index, Unit it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($latestStatus, "$latestStatus");
      BctStatusInfo retriedStatus = this$0.getStatusRetried$eds_adapter_bct();
      BctStatusInfo status = retriedStatus;
      $latestStatus.element = status;
      retriedStatus = retriedStatus;
      status = retriedStatus;
      BctStatusInfo stuckStatus = status.getGeneralStatus() == BctGeneralStatus.STUCK_IN_LAST_COMMAND ? retriedStatus : null;
      if (stuckStatus != null) {
         status = stuckStatus;
         LOGGER.error("DELETE_ISSUE is STUCK_IN_LAST_COMMAND at index: " + $index + ". " + status);
      }
   }

   private static final BctStatusInfo deleteAllIssues$lambda$18(Bes3BctAdapter this$0, Integer numberOfIssues) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      ObjectRef latestStatus = new ObjectRef();
      Intrinsics.checkNotNullExpressionValue(numberOfIssues, "numberOfIssues");
      int issueCount = numberOfIssues;

      for (int loopIndex = 0; loopIndex < issueCount; loopIndex++) {
         int it = loopIndex;
         int index = numberOfIssues - it - 1;
         this$0.sendCommand(BctCommand.DELETE_ISSUE, QueryPayloadsKt.createQueryPayload(index), Bes3BctAdapter.deleteAllIssues$3$1$1.INSTANCE)
            .observeLeft(lp$0 -> Bes3BctAdapter.deleteAllIssues$lambda$18$lambda$17$lambda$12(index, (com.bosch.ebike.diagnostic.domain.bct.api.communication.BctError)lp$0))
            .handleRight(lp$0 -> Bes3BctAdapter.deleteAllIssues$lambda$18$lambda$17$lambda$16(this$0, latestStatus, index, (kotlin.Unit)lp$0));
      }

      return (BctStatusInfo)latestStatus.element;
   }

   static {
      Logger logger = LoggerFactory.getLogger(Bes3BctAdapter.class);
      Intrinsics.checkNotNullExpressionValue(logger, "getLogger(Bes3BctAdapter::class.java)");
      LOGGER = logger;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004X\u0086T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u0019\u0010\u0006\u001a\u00020\u0004X\u0086T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0010\u001a\u00020\u0004X\u0086T\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\n\u0002\u0010\u0005\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/Bes3BctAdapter$Companion;",
            "",
            "()V",
            "BCT_ACTION_ISSUE_PREFIX",
            "Lkotlin/UInt;",
            "I",
            "CAPACITY_MEASUREMENT_ISSUE_ID",
            "GET_STATUS_BACK_OFF_MS",
            "",
            "GET_STATUS_MAX_ATTEMPTS",
            "",
            "GET_STATUS_RETRY_MSG",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "TRIGGER_COMMAND_DELAY_MS",
            "WINTER_STORAGE_ISSUE_ID",
            "BctProtocolErrorToBctActionIssueIdMapper",
            "eds-adapter-bct"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u00c6\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0004J!\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\b\u0007\u0010\b\u00f8\u0001\u0002\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/bdp/communication/adapter/bct/Bes3BctAdapter$Companion$BctProtocolErrorToBctActionIssueIdMapper;",
               "Lkotlin/Function1;",
               "Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctProtocolError;",
               "Lkotlin/UInt;",
               "()V",
               "invoke",
               "bctProtocolError",
               "invoke-OGnWXxg",
               "(Lcom/bosch/ebike/diagnostic/domain/bct/api/adapter/BctProtocolError;)I",
               "eds-adapter-bct"
         }
      )
      public static final class BctProtocolErrorToBctActionIssueIdMapper implements Function1 {
         @NotNull
         public static final Bes3BctAdapter.Companion.BctProtocolErrorToBctActionIssueIdMapper INSTANCE = new Bes3BctAdapter.Companion.BctProtocolErrorToBctActionIssueIdMapper();

         private BctProtocolErrorToBctActionIssueIdMapper() {
         }

         // kotlin.UInt.box-impl ist aus Java nicht aufrufbar (KotlinBruecke hat es nicht) -> MethodHandle wie in KotlinBruecke
         private static final java.lang.invoke.MethodHandle MH_UInt_box$impl;
         static {
            try {
               MH_UInt_box$impl = java.lang.invoke.MethodHandles.publicLookup()
                  .findStatic(UInt.class, "box-impl", java.lang.invoke.MethodType.methodType(UInt.class, int.class));
            } catch (ReflectiveOperationException e) {
               throw new IllegalStateException("Kotlin-Methode nicht gefunden: kotlin.UInt.box-impl", e);
            }
         }

         private static UInt uIntBox(int v) {
            try {
               return (UInt)MH_UInt_box$impl.invokeExact(v);
            } catch (RuntimeException | Error e) {
               throw e;
            } catch (Throwable e) {
               throw new RuntimeException(e);
            }
         }

         public int invoke$OGnWXxg(@NotNull BctProtocolError bctProtocolError) {
            Intrinsics.checkNotNullParameter(bctProtocolError, "bctProtocolError");
            return KotlinBruecke.UInt_constructor$impl(11259904 + KotlinBruecke.UInt_constructor$impl(bctProtocolError.ordinal()));
         }

         // REKONSTRUIERT aus Bytecode: Bridge (Kotlin-Inline-Klasse UInt)
         public Object invoke(Object p1) {
            return uIntBox(this.invoke$OGnWXxg((BctProtocolError)p1));
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;", "invoke"}
   )
   static final class deleteAllIssues$3$1$1 extends Lambda implements Function1 {
      public static final Bes3BctAdapter.deleteAllIssues$3$1$1 INSTANCE = new Bes3BctAdapter.deleteAllIssues$3$1$1();

      deleteAllIssues$3$1$1() {
         super(1);
      }

      public final void invoke(@NotNull BctResponse it) {
         Intrinsics.checkNotNullParameter(it, "it");
      }

      // REKONSTRUIERT aus Bytecode: Bridge
      public Object invoke(Object p1) {
         this.invoke((BctResponse)p1);
         return Unit.INSTANCE;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;)Ljava/lang/Double;"
      }
   )
   static final class getFullChargeCycles$1 extends Lambda<Double> implements Function1<BctResponse, Double> {
      public static final Bes3BctAdapter.getFullChargeCycles$1 INSTANCE = new Bes3BctAdapter.getFullChargeCycles$1();

      getFullChargeCycles$1() {
         super(1);
      }

      @NotNull
      public final Double invoke(@NotNull BctResponse it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.payloadAsInt() / 10.0;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0004\b\u0004\u0010\u0005",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/domain/bct/api/communication/BctStatusInfo;)Ljava/lang/Boolean;"
      }
   )
   static final class getStatusWithoutLastCommandInProgress$1 extends Lambda<Boolean> implements Function1<BctStatusInfo, Boolean> {
      public static final Bes3BctAdapter.getStatusWithoutLastCommandInProgress$1 INSTANCE = new Bes3BctAdapter.getStatusWithoutLastCommandInProgress$1();

      getStatusWithoutLastCommandInProgress$1() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(@NotNull BctStatusInfo it) {
         Intrinsics.checkNotNullParameter(it, "it");
         return it.getGeneralStatus() == BctGeneralStatus.LAST_COMMAND_STILL_IN_PROGRESS;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/communication/bct/bes3/response/BctResponse;", "invoke"}
   )
   static final class trigger$response$1 extends Lambda implements Function1 {
      public static final Bes3BctAdapter.trigger$response$1 INSTANCE = new Bes3BctAdapter.trigger$response$1();

      trigger$response$1() {
         super(1);
      }

      public final void invoke(@NotNull BctResponse it) {
         Intrinsics.checkNotNullParameter(it, "it");
      }

      // REKONSTRUIERT aus Bytecode: Bridge
      public Object invoke(Object p1) {
         this.invoke((BctResponse)p1);
         return Unit.INSTANCE;
      }
   }

   // $FF: synthetic class
   // REKONSTRUIERT aus Bytecode: Kotlin-WhenMappings
   public static final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] mapping = new int[com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction.values().length];
         mapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction.CAPACITY_TEST.ordinal()] = 1;
         mapping[com.bosch.ebike.diagnostic.domain.bct.api.data.BctAction.WINTER_STORAGE.ordinal()] = 2;
         $EnumSwitchMapping$0 = mapping;
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class deleteAllIssues$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final deleteAllIssues$1 INSTANCE = new deleteAllIssues$1();
      deleteAllIssues$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getBctMiningData$1$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getBctMiningData$1$1 INSTANCE = new getBctMiningData$1$1();
      getBctMiningData$1$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsBes3BctDataminig", "payloadAsBes3BctDataminig()Lkotlin/Pair;", 0);
      }
      public final kotlin.Pair invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return p0.payloadAsBes3BctDataminig();
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getDisconnectTimeout$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getDisconnectTimeout$1 INSTANCE = new getDisconnectTimeout$1();
      getDisconnectTimeout$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getIssues$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getIssues$1 INSTANCE = new getIssues$1();
      getIssues$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getIssues$2$1$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getIssues$2$1$1 INSTANCE = new getIssues$2$1$1();
      getIssues$2$1$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsIssue", "payloadAsIssue()Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctIssue;", 0);
      }
      public final com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctIssue invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return p0.payloadAsIssue();
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getLastBikeId$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getLastBikeId$1 INSTANCE = new getLastBikeId$1();
      getLastBikeId$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsUuid", "payloadAsUuid()Ljava/util/UUID;", 0);
      }
      public final java.util.UUID invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return p0.payloadAsUuid();
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getMeasuredCapacity$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getMeasuredCapacity$1 INSTANCE = new getMeasuredCapacity$1();
      getMeasuredCapacity$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getNomCapacity$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getNomCapacity$1 INSTANCE = new getNomCapacity$1();
      getNomCapacity$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getRemainingRuntimeDischarge$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getRemainingRuntimeDischarge$1 INSTANCE = new getRemainingRuntimeDischarge$1();
      getRemainingRuntimeDischarge$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getRemainingRuntimeMeasurement$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getRemainingRuntimeMeasurement$1 INSTANCE = new getRemainingRuntimeMeasurement$1();
      getRemainingRuntimeMeasurement$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getSoc$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getSoc$1 INSTANCE = new getSoc$1();
      getSoc$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getSoc$soc$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getSoc$soc$1 INSTANCE = new getSoc$soc$1();
      getSoc$soc$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getStatus$response$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getStatus$response$1 INSTANCE = new getStatus$response$1();
      getStatus$response$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsStatus", "payloadAsStatus()Lcom/bosch/ebike/diagnostic/communication/bct/bes3/error/Bes3BctStatus;", 0);
      }
      public final com.bosch.ebike.diagnostic.communication.bct.bes3.error.Bes3BctStatus invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return p0.payloadAsStatus();
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getTotalRuntimeDischarge$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getTotalRuntimeDischarge$1 INSTANCE = new getTotalRuntimeDischarge$1();
      getTotalRuntimeDischarge$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class getTotalRuntimeMeasurement$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final getTotalRuntimeMeasurement$1 INSTANCE = new getTotalRuntimeMeasurement$1();
      getTotalRuntimeMeasurement$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsInt", "payloadAsInt()I", 0);
      }
      public final java.lang.Integer invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return java.lang.Integer.valueOf(p0.payloadAsInt());
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }

   // REKONSTRUIERT aus Bytecode: Kotlin-Referenzklasse (von Vineflower ausgelassen)
   static final class sendCommandWithEmptyQueryPayload$1 extends kotlin.jvm.internal.FunctionReferenceImpl implements kotlin.jvm.functions.Function1 {
      public static final sendCommandWithEmptyQueryPayload$1 INSTANCE = new sendCommandWithEmptyQueryPayload$1();
      sendCommandWithEmptyQueryPayload$1() {
         super(1, com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse.class, "payloadAsString", "payloadAsString()Ljava/lang/String;", 0);
      }
      public final java.lang.String invoke(com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse p0) {
         kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "p0");
         return p0.payloadAsString();
      }
      public java.lang.Object invoke(java.lang.Object p0) {
         return this.invoke(((com.bosch.ebike.diagnostic.communication.bct.bes3.response.BctResponse)p0));
      }
   }
}
