package com.bosch.ebike.diagnostic.adapter.bes2.bike.base;

import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.Bes2GatewayPriorityView;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2ComponentAddresses;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2Uds;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.Bes2UdsDataPoint;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.KeyResponse;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.SeedResponse;
import com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds.UdsSession;
import com.bosch.ebike.diagnostic.adapter.bes2.communication.uds.Bes2UdsAdapter;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.communication.uds.UdsRequest;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.obc.Bes2Device;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentContext;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2FlashData;
import com.bosch.ebike.diagnostic.service.bes2.security.api.AccessLevel;
import com.bosch.ebike.diagnostic.service.bes2.security.api.SecurityApi;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2ComponentUpdateState;
import com.bosch.ebike.diagnostic.service.bes2.update.Bes2FlashAdapter;
import com.google.inject.Inject;
import com.vdurmont.semver4j.Semver;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00b0\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0007\b&\u0018\u0000 w*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003:\u0002wxB\u0005\u00a2\u0006\u0002\u0010\u0004J'\u0010.\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\b\u00102\u001a\u0004\u0018\u000103H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00104J\u001d\u00105\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J\u001d\u00107\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J%\u00108\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u00109\u001a\u00020:H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010;J%\u0010<\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u00109\u001a\u00020:H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010;J-\u0010=\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010>\u001a\u0002032\u0006\u0010?\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010@J \u0010A\u001a\u0002032\u0006\u0010B\u001a\u0002032\u0006\u0010C\u001a\u00020\u00072\u0006\u0010?\u001a\u00020\u0007H\u0002J\u0010\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020GH\u0004J%\u0010H\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010I\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010JJ\u001d\u0010K\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J\u001d\u0010L\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J-\u0010M\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010F\u001a\u00020G2\u0006\u0010N\u001a\u00020OH\u00a6@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010PJ\u001d\u0010Q\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020G0/H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J\u001d\u0010R\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020S0/H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J8\u0010T\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020U0/2\u0006\u0010>\u001a\u0002032\u0006\u0010?\u001a\u00020\u00072\u0006\u0010V\u001a\u00020:H\u0086@\u00f8\u0001\u0000\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010WJ\b\u0010X\u001a\u000201H\u0016J\u001d\u0010Y\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J-\u0010Z\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020EH\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010^J-\u0010_\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020EH\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010^J\u001d\u0010`\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J\u001d\u0010a\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0096@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J-\u0010b\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010c\u001a\u00020d2\u0006\u0010I\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010eJ%\u0010f\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010c\u001a\u00020dH\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010gJM\u0010h\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010N\u001a\u0002032\u0006\u0010i\u001a\u00020\u00072\u0006\u0010j\u001a\u00020\u00072\u0006\u0010k\u001a\u00020l2\u0006\u0010m\u001a\u00020l2\u0006\u0010n\u001a\u00020:H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010oJ-\u0010p\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010q\u001a\u00020r2\u0006\u0010N\u001a\u000203H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010sJ\u001d\u0010t\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0084@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106J%\u0010u\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/2\u0006\u0010I\u001a\u00020\u0007H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010JJ\u001d\u0010v\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u0002010/H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u00106R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0084\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tR\u0012\u0010\r\u001a\u00028\u0000X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b'\u0010\u0019R\u001e\u0010(\u001a\u00020)8\u0006@\u0006X\u0087.\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006y",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2FlashAdapter;",
         "T",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2FlashAdapter;",
         "()V",
         "_progress",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "",
         "get_progress",
         "()Lkotlinx/coroutines/flow/MutableStateFlow;",
         "_state",
         "Lcom/bosch/ebike/diagnostic/service/bes2/update/Bes2ComponentUpdateState;",
         "get_state",
         "base",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "gateway",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewayPriorityView;",
         "getGateway",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewayPriorityView;",
         "setGateway",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/Bes2GatewayPriorityView;)V",
         "progress",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getProgress",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "securityApi",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/SecurityApi;",
         "getSecurityApi",
         "()Lcom/bosch/ebike/diagnostic/service/bes2/security/api/SecurityApi;",
         "setSecurityApi",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/security/api/SecurityApi;)V",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "getSettings",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "setSettings",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "state",
         "getState",
         "uds",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;",
         "getUds",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;",
         "setUds",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/communication/uds/Bes2UdsAdapter;)V",
         "checkMemory",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "",
         "checksum",
         "",
         "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "checkProgrammingDependencies",
         "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "checkProgrammingPreconditions",
         "enableDtcSettings",
         "enabled",
         "",
         "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "enableRxAndTx",
         "eraseMemory",
         "address",
         "size",
         "([BILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "extractBlockFromByteArray",
         "array",
         "position",
         "getObcDeviceType",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;",
         "type",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "hardResetWithReconnect",
         "timeout",
         "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "hardResetWithRetry",
         "prepareProgramming",
         "programComponent",
         "data",
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2FlashData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "readComponentType",
         "readSoftwareVersion",
         "Lcom/vdurmont/semver4j/Semver;",
         "requestDownload",
         "Lkotlin/UShort;",
         "encrypted",
         "([BIZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "resetProgress",
         "restartComponent",
         "securityAccess",
         "level",
         "Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;",
         "obcDeviceType",
         "(Lcom/bosch/ebike/diagnostic/service/bes2/security/api/AccessLevel;Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/obc/Bes2Device;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "securityAccessWithRetry",
         "startExtendedSessionAndActivateComponent",
         "startExtendedSessionAndSilenceComponent",
         "startSessionAndWaitForReconnect",
         "session",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/UdsSession;",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/UdsSession;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "startSessionWithRetry",
         "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/UdsSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "transferData",
         "blockLength",
         "counterReset",
         "stepStart",
         "",
         "stepSize",
         "sendTesterPresent",
         "([BIIDDZLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "transferDataBlock",
         "blockSequenceCounter",
         "",
         "(B[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
         "transferExit",
         "waitForReconnect",
         "writeFingerprint",
         "Companion",
         "Error",
         "eds-adapter-bes2"
   }
)
public abstract class AbstractBes2FlashAdapter<T extends Bes2ComponentAddresses> implements Bes2FlashAdapter {
   @NotNull
   public static final AbstractBes2FlashAdapter.Companion Companion = new AbstractBes2FlashAdapter.Companion(null);
   @Inject
   public Settings settings;
   @Inject
   public Bes2GatewayPriorityView gateway;
   @Inject
   public Bes2UdsAdapter uds;
   @Inject
   public SecurityApi securityApi;
   @NotNull
   private final MutableStateFlow<Integer> _progress = AbstractService.Companion.state(0);
   @NotNull
   private final MutableStateFlow<Bes2ComponentUpdateState> _state = AbstractService.Companion.state(Bes2ComponentUpdateState.IDLE);
   private static final Logger LOGGER = LoggerFactory.getLogger(AbstractBes2FlashAdapter.class);
   private static final int MAX_RETRY_TRANSFER_BLOCK = 3;
   public static final int PROTOCOL_STANDARD = 1;
   public static final int PROTOCOL_FLASH_HMI = 3;
   public static final int PROTOCOL_FLASH_CAN = 4;
   public static final int MAX_RETRY_ENTER_SESSION = 5;
   public static final int MAX_RETRY_HARD_RESET = 4;
   public static final int MAX_RETRY_SECURITY_ACCESS = 3;
   public static final long TIMEOUT_CHECK_PRECONDITIONS_MS = 10000L;
   public static final int FINGERPRINT_SIZE = 9;

   @NotNull
   public final Settings getSettings() {
      if (this.settings != null) {
         return this.settings;
      }

      Intrinsics.throwUninitializedPropertyAccessException("settings");
      return null;
   }

   public final void setSettings(@NotNull Settings $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.settings = $set$$$;
   }

   @NotNull
   public final Bes2GatewayPriorityView getGateway() {
      if (this.gateway != null) {
         return this.gateway;
      }

      Intrinsics.throwUninitializedPropertyAccessException("gateway");
      return null;
   }

   public final void setGateway(@NotNull Bes2GatewayPriorityView $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.gateway = $set$$$;
   }

   @NotNull
   public final Bes2UdsAdapter getUds() {
      if (this.uds != null) {
         return this.uds;
      }

      Intrinsics.throwUninitializedPropertyAccessException("uds");
      return null;
   }

   public final void setUds(@NotNull Bes2UdsAdapter $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.uds = $set$$$;
   }

   @NotNull
   public final SecurityApi getSecurityApi() {
      if (this.securityApi != null) {
         return this.securityApi;
      }

      Intrinsics.throwUninitializedPropertyAccessException("securityApi");
      return null;
   }

   public final void setSecurityApi(@NotNull SecurityApi $set$$$) {
      Intrinsics.checkNotNullParameter($set$$$, "<set-?>");
      this.securityApi = $set$$$;
   }

   @NotNull
   public abstract T getBase();

   @NotNull
   protected final MutableStateFlow<Integer> get_progress() {
      return this._progress;
   }

   @NotNull
   @Override
   public StateFlow<Integer> getProgress() {
      return FlowKt.asStateFlow(this._progress);
   }

   @NotNull
   protected final MutableStateFlow<Bes2ComponentUpdateState> get_state() {
      return this._state;
   }

   @NotNull
   @Override
   public StateFlow<Bes2ComponentUpdateState> getState() {
      return FlowKt.asStateFlow(this._state);
   }

   @Override
   public void resetProgress() {
      this._progress.setValue(0);
   }

   @Nullable
   @Override
   public abstract Object programComponent(
      @NotNull Bes2ComponentType var1, @NotNull Bes2FlashData var2, @NotNull Continuation<? super Either<ErrorResult, Unit>> var3
   );

   @Nullable
   @Override
   public Object startExtendedSessionAndSilenceComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return startExtendedSessionAndSilenceComponent$suspendImpl(this, $completion);
   }

   static Object startExtendedSessionAndSilenceComponent$suspendImpl(AbstractBes2FlashAdapter $this, Continuation var1) {
      AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$1 $continuation;
      label53: {
         if (var1 instanceof AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$1) {
            $continuation = (AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$1($this, var1);
      }

      Object var7;
      Either var18;
      label44: {
         label57: {
            Object $result = $continuation.result;
            var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  UdsSession var10001 = UdsSession.EXTENDED_SESSION;
                  $continuation.L$0 = $this;
                  $continuation.label = 1;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 123: invokevirtual startSessionWithRetry; 126: dup;
                  // 127: aload 7; 129: if_acmpne 151; 151: checkcast Either) - erst nach dem Vergleich
                  // mit COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object var10002 = $this.startSessionWithRetry(var10001, $continuation);
                  if (var10002 == var7) {
                     return var7;
                  }
                  var18 = (Either)var10002;
                  break;
               case 1:
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var18 = (Either)$result;
                  break;
               case 2: {
                  int $i$f$andThenKt = 0;
                  int $i$a$$andThenKt$AbstractBes2FlashAdapter$startExtendedSessionAndSilenceComponent$2 = 0;
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var18 = (Either)$result;
                  break label57;
               }
               case 3: {
                  int $i$f$andThenKt = 0;
                  int $i$a$$andThenKt$AbstractBes2FlashAdapter$startExtendedSessionAndSilenceComponent$3 = 0;
                  ResultKt.throwOnFailure($result);
                  return (Either)$result;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Either $this$andThenKt$iv = var18;
            int $i$f$andThenKt = 0;
            if ($this$andThenKt$iv.isLeft()) {
               var18 = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(var18, "{\n    this.coerceLeft()\n  }");
               break label44;
            }

            Unit var17 = (Unit)$this$andThenKt$iv.getRight();
            int $i$a$$andThenKt$AbstractBes2FlashAdapter$startExtendedSessionAndSilenceComponent$2 = 0;
            $continuation.L$0 = $this;
            $continuation.label = 2;
            // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
            // gecastet (Original-Bytecode 205: invokespecial enableDtcSettings; 208: dup;
            // 209: aload 7; 211: if_acmpne 238; 238: checkcast Either) - erst nach dem Vergleich
            // mit COROUTINE_SUSPENDED wird auf Either gecastet.
            Object var10003 = $this.enableDtcSettings(false, $continuation);
            if (var10003 == var7) {
               return var7;
            }
            var18 = (Either)var10003;
         }

         var18 = var18;
      }

      Either $this$andThenKt$iv = var18;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         var18 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var18, "{\n    this.coerceLeft()\n  }");
         return var18;
      } else {
         Unit var19 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$AbstractBes2FlashAdapter$startExtendedSessionAndSilenceComponent$3 = 0;
         $continuation.L$0 = null;
         $continuation.label = 3;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
         // gecastet (Original-Bytecode 293: invokespecial enableRxAndTx; 296: dup; 297: aload 7;
         // 299: if_acmpne 317; 317: checkcast Either; 321: areturn) - erst nach dem Vergleich mit
         // COROUTINE_SUSPENDED wird auf Either gecastet.
         Object var10004 = $this.enableRxAndTx(false, $continuation);
         if (var10004 == var7) {
            return var7;
         }
         var18 = (Either)var10004;
         return var18;
      }
   }

   @Nullable
   @Override
   public Object startExtendedSessionAndActivateComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return startExtendedSessionAndActivateComponent$suspendImpl(this, $completion);
   }

   static Object startExtendedSessionAndActivateComponent$suspendImpl(AbstractBes2FlashAdapter $this, Continuation var1) {
      AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$1 $continuation;
      label53: {
         if (var1 instanceof AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$1) {
            $continuation = (AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$1($this, var1);
      }

      Object var7;
      Either var18;
      label44: {
         label57: {
            Object $result = $continuation.result;
            var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  UdsSession var10001 = UdsSession.EXTENDED_SESSION;
                  $continuation.L$0 = $this;
                  $continuation.label = 1;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 123: invokevirtual startSessionWithRetry; 126: dup;
                  // 127: aload 7; 129: if_acmpne 151; 151: checkcast Either) - erst nach dem Vergleich
                  // mit COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object var10002 = $this.startSessionWithRetry(var10001, $continuation);
                  if (var10002 == var7) {
                     return var7;
                  }
                  var18 = (Either)var10002;
                  break;
               case 1:
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var18 = (Either)$result;
                  break;
               case 2: {
                  int $i$f$andThenKt = 0;
                  int $i$a$$andThenKt$AbstractBes2FlashAdapter$startExtendedSessionAndActivateComponent$2 = 0;
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var18 = (Either)$result;
                  break label57;
               }
               case 3: {
                  int $i$f$andThenKt = 0;
                  int $i$a$$andThenKt$AbstractBes2FlashAdapter$startExtendedSessionAndActivateComponent$3 = 0;
                  ResultKt.throwOnFailure($result);
                  return (Either)$result;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Either $this$andThenKt$iv = var18;
            int $i$f$andThenKt = 0;
            if ($this$andThenKt$iv.isLeft()) {
               var18 = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(var18, "{\n    this.coerceLeft()\n  }");
               break label44;
            }

            Unit var17 = (Unit)$this$andThenKt$iv.getRight();
            int $i$a$$andThenKt$AbstractBes2FlashAdapter$startExtendedSessionAndActivateComponent$2 = 0;
            $continuation.L$0 = $this;
            $continuation.label = 2;
            // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
            // gecastet (Original-Bytecode 205: invokespecial enableDtcSettings; 208: dup;
            // 209: aload 7; 211: if_acmpne 238; 238: checkcast Either) - erst nach dem Vergleich
            // mit COROUTINE_SUSPENDED wird auf Either gecastet.
            Object var10003 = $this.enableDtcSettings(true, $continuation);
            if (var10003 == var7) {
               return var7;
            }
            var18 = (Either)var10003;
         }

         var18 = var18;
      }

      Either $this$andThenKt$iv = var18;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         var18 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var18, "{\n    this.coerceLeft()\n  }");
         return var18;
      } else {
         Unit var19 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$AbstractBes2FlashAdapter$startExtendedSessionAndActivateComponent$3 = 0;
         $continuation.L$0 = null;
         $continuation.label = 3;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
         // gecastet (Original-Bytecode 293: invokespecial enableRxAndTx; 296: dup; 297: aload 7;
         // 299: if_acmpne 317; 317: checkcast Either; 321: areturn) - erst nach dem Vergleich mit
         // COROUTINE_SUSPENDED wird auf Either gecastet.
         Object var10004 = $this.enableRxAndTx(true, $continuation);
         if (var10004 == var7) {
            return var7;
         }
         var18 = (Either)var10004;
         return var18;
      }
   }

   @Nullable
   public final Object writeFingerprint(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      String var3 = this.getSettings().get(Setting.Bes2Fingerprint);
      byte[] var10000 = var3.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).getBytes(charset)");
      byte[] var5 = var10000;
      byte var4 = 9;
      var10000 = Arrays.copyOf(var5, var4);
      Intrinsics.checkNotNullExpressionValue(var10000, "copyOf(this, newSize)");
      byte[] fpData = var10000;
      return this.getGateway().writePriority(this.getBase().getFingerprint(), fpData, $completion);
   }

   @Nullable
   public final Object eraseMemory(@NotNull byte[] address, int size, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      byte[] memorySize = ByteBuffer.allocate(4).putInt(size).array();
      Bes2GatewayPriorityView var10000 = this.getGateway();
      Bes2UdsDataPoint.ICallable var10001 = this.getBase().getEraseMemory();
      Intrinsics.checkNotNullExpressionValue(memorySize, "memorySize");
      return var10000.callPriority(var10001, ArraysKt.plus(address, memorySize), $completion);
   }

   @Nullable
   public final Object requestDownload(@NotNull byte[] address, int size, boolean encrypted, @NotNull Continuation<? super Either<ErrorResult, UShort>> var4) {
      AbstractBes2FlashAdapter.requestDownload$1 $continuation;
      label47: {
         if (var4 instanceof AbstractBes2FlashAdapter.requestDownload$1) {
            $continuation = (AbstractBes2FlashAdapter.requestDownload$1)var4;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label47;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.requestDownload$1(this, var4);
      }

      Either var20;
      label41: {
         label40: {
            Object $result = $continuation.result;
            Object var16 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  byte[] memorySize = ByteBuffer.allocate(4).putInt(size).array();
                  if (encrypted) {
                     Bes2GatewayPriorityView var21 = this.getGateway();
                     Bes2UdsDataPoint.ICallable var23 = this.getBase().getRequestDownloadEncrypted();
                     Intrinsics.checkNotNullExpressionValue(memorySize, "memorySize");
                     byte[] var24 = ArraysKt.plus(address, memorySize);
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                     // gecastet (Original-Bytecode 164: invokeinterface callPriority; 169: dup;
                     // 170: aload 16; 172: if_acmpne 194; 194: checkcast Either) - erst nach dem
                     // Vergleich mit COROUTINE_SUSPENDED wird auf Either gecastet.
                     Object var10003 = var21.callPriority(var23, var24, $continuation);
                     if (var10003 == var16) {
                        return var16;
                     }
                     var20 = (Either)var10003;
                     break label40;
                  }

                  Bes2GatewayPriorityView var19 = this.getGateway();
                  Bes2UdsDataPoint.ICallable var10001 = this.getBase().getRequestDownload();
                  Intrinsics.checkNotNullExpressionValue(memorySize, "memorySize");
                  byte[] var10002 = ArraysKt.plus(address, memorySize);
                  $continuation.L$0 = this;
                  $continuation.label = 2;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 242: invokeinterface callPriority; 247: dup;
                  // 248: aload 16; 250: if_acmpne 272; 272: checkcast Either) - erst nach dem
                  // Vergleich mit COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object var10004 = var19.callPriority(var10001, var10002, $continuation);
                  if (var10004 == var16) {
                     return var16;
                  }
                  var20 = (Either)var10004;
                  break;
               case 1:

                  ResultKt.throwOnFailure($result);
                  var20 = (Either)$result;
                  break label40;
               case 2:

                  ResultKt.throwOnFailure($result);
                  var20 = (Either)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var20 = var20;
            break label41;
         }

         var20 = var20;
      }

      Either $this$andThenKt$iv = var20;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         var20 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var20, "{\n    this.coerceLeft()\n  }");
      } else {
         byte[] data = (byte[])$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$AbstractBes2FlashAdapter$requestDownload$2 = 0;
         byte[] var10 = data;
         byte var11 = 1;
         int var12 = data.length;
         short blockLength = KotlinBruecke.UShort_constructor$impl(ByteBuffer.wrap(ArraysKt.copyOfRange(var10, var11, var12)).getShort());
         if (this.getBase() instanceof Bes2Uds.BUI) {
            var20 = Either.right(KotlinBruecke.UShort_box$impl((short)blockLength));
            Intrinsics.checkNotNullExpressionValue(var20, "{\n        Either.right(blockLength)\n      }");
         } else {
            var11 = 2;
            var20 = Either.right(
               KotlinBruecke.UShort_box$impl(
                  KotlinBruecke.UShort_constructor$impl(
                     (short)KotlinBruecke.UInt_constructor$impl(KotlinBruecke.UInt_constructor$impl(blockLength & 65535) - var11)
                  )
               )
            );
            Intrinsics.checkNotNullExpressionValue(var20, "{\n        Either.right((\u2026- 2u).toUShort())\n      }");
         }
      }

      return var20;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object transferDataBlock(byte blockSequenceCounter, byte[] data, Continuation<? super Either<ErrorResult, Unit>> var3) {
      AbstractBes2FlashAdapter.transferDataBlock$1 $continuation;
      label38: {
         if (var3 instanceof AbstractBes2FlashAdapter.transferDataBlock$1) {
            $continuation = (AbstractBes2FlashAdapter.transferDataBlock$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label38;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.transferDataBlock$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      byte[] dataSegment;
      Either response;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            byte[] var10 = new byte[]{(byte)blockSequenceCounter};
            dataSegment = ArraysKt.plus(var10, data);
            Either var10000 = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(var10000, "left(ErrorResult())");
            response = var10000;
            retry = 0;
            break;
         case 1:
            retry = $continuation.I$0;
            dataSegment = (byte[])$continuation.L$1;

            ResultKt.throwOnFailure($result);
            response = (Either)$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (++retry <= 3 && response.isLeft()) {
         Bes2GatewayPriorityView var11 = this.getGateway();
         Bes2UdsDataPoint.ICallable var10001 = this.getBase().getTransferData();
         $continuation.L$0 = this;
         $continuation.L$1 = dataSegment;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object var12 = var11.callPriority(var10001, dataSegment, $continuation);
         if (var12 == var9) {
            return var9;
         }

         response = (Either)var12;
      }

      return response;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   protected final Object transferData(
      @NotNull byte[] data,
      int blockLength,
      int counterReset,
      double stepStart,
      double stepSize,
      boolean sendTesterPresent,
      @NotNull Continuation<? super Either<ErrorResult, Unit>> var9
   ) {
      AbstractBes2FlashAdapter.transferData$1 $continuation;
      label55: {
         if (var9 instanceof AbstractBes2FlashAdapter.transferData$1) {
            $continuation = (AbstractBes2FlashAdapter.transferData$1)var9;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label55;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.transferData$1(this, var9);
      }

      Object $result = $continuation.result;
      Object var19 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either response;
      int numberOfIterations;
      int counter;
      double stepWidth;
      int i;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either var10000 = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(var10000, "left(ErrorResult())");
            response = var10000;
            numberOfIterations = data.length % blockLength == 0 ? data.length / blockLength : data.length / blockLength + 1;
            counter = 0;
            stepWidth = stepSize / numberOfIterations;
            i = 0;
            break;
         case 1:
            i = $continuation.I$4;
            stepWidth = $continuation.D$1;
            counter = $continuation.I$3;
            numberOfIterations = $continuation.I$2;
            sendTesterPresent = $continuation.Z$0;
            stepStart = $continuation.D$0;
            counterReset = $continuation.I$1;
            blockLength = $continuation.I$0;
            data = (byte[])$continuation.L$1;

            ResultKt.throwOnFailure($result);
            response = (Either)$result;
            if (response.isLeft()) {
               return response;
            }

            i++;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (i < numberOfIterations) {
         if (sendTesterPresent) {
            Bes2UdsAdapter var22 = this.getUds();
            byte[] datablock = new byte[]{62, -128};
            var22.sendRequestNoResponse(new UdsRequest((short)93, (short)0, datablock));
         }

         this._progress.setValue(Boxing.boxInt((int)(stepStart + stepWidth * i)));
         if (++counter > 255) {
            counter = counterReset;
         }

         byte[] datablock = this.extractBlockFromByteArray(data, i * blockLength, blockLength);
         byte var10001 = (byte)counter;
         $continuation.L$0 = this;
         $continuation.L$1 = data;
         $continuation.I$0 = blockLength;
         $continuation.I$1 = counterReset;
         $continuation.D$0 = stepStart;
         $continuation.Z$0 = sendTesterPresent;
         $continuation.I$2 = numberOfIterations;
         $continuation.I$3 = counter;
         $continuation.D$1 = stepWidth;
         $continuation.I$4 = i;
         $continuation.label = 1;
         Object var23 = this.transferDataBlock(var10001, datablock, $continuation);
         if (var23 == var19) {
            return var19;
         }

         response = (Either)var23;
         if (response.isLeft()) {
            break;
         }

         i++;
      }

      return response;
   }

   private final byte[] extractBlockFromByteArray(byte[] array, int position, int size) {
      int blockSize = size;
      byte[] var10000;
      if (position >= array.length) {
         var10000 = new byte[0];
      } else {
         if (position + size > array.length) {
            blockSize = array.length - position;
         }

         byte[] var5 = array;
         int var6 = position + blockSize;
         var10000 = ArraysKt.copyOfRange((byte[])var5, position, var6);
      }

      return var10000;
   }

   @Nullable
   protected final Object transferExit(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.getGateway().callPriority(this.getBase().getTransferExit(), Unit.INSTANCE, $completion);
   }

   @Nullable
   public final Object checkMemory(@Nullable byte[] checksum, @NotNull Continuation<? super Either<ErrorResult, Unit>> var2) {
      AbstractBes2FlashAdapter.checkMemory$1 $continuation;
      label38: {
         if (var2 instanceof AbstractBes2FlashAdapter.checkMemory$1) {
            $continuation = (AbstractBes2FlashAdapter.checkMemory$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label38;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.checkMemory$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var10000;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (checksum == null) {
               Either var9 = Either.right(Unit.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(var9, "right(Unit)");
               return var9;
            }

            Bes2GatewayPriorityView var7 = this.getGateway();
            Bes2UdsDataPoint.ICallable var10001 = this.getBase().getCheckMemory();
            $continuation.label = 1;
            var10000 = var7.callPriority(var10001, checksum, $continuation);
            if (var10000 == var6) {
               return var6;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            var10000 = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either response = (Either)var10000;
      Either var8;
      if (response.isRight()) {
         var8 = ((byte[])response.getRight()).length == 4 && ((byte[])response.getRight())[3] == 0
            ? Either.right(Unit.INSTANCE)
            : Either.left(AbstractBes2FlashAdapter.Error.ChecksumFailure.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var8, "{\n      if (response.rig\u2026sumFailure)\n      }\n    }");
      } else {
         var8 = Either.left(response.getLeft());
         Intrinsics.checkNotNullExpressionValue(var8, "{\n      Either.left(response.left)\n    }");
      }

      return var8;
   }

   private final Object enableDtcSettings(boolean enabled, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return enabled
         ? this.getGateway().callPriority(this.getBase().getDtcSettingOn(), Unit.INSTANCE, $completion)
         : this.getGateway().callPriority(this.getBase().getDtcSettingOff(), Unit.INSTANCE, $completion);
   }

   private final Object enableRxAndTx(boolean enabled, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return enabled
         ? this.getGateway().callPriority(this.getBase().getEnableRxAndTx(), Unit.INSTANCE, $completion)
         : this.getGateway().callPriority(this.getBase().getDisableRxAndTx(), Unit.INSTANCE, $completion);
   }

   @Nullable
   public Object prepareProgramming(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return prepareProgramming$suspendImpl(this, $completion);
   }

   static Object prepareProgramming$suspendImpl(AbstractBes2FlashAdapter $this, Continuation var1) {
      AbstractBes2FlashAdapter.prepareProgramming$1 $continuation;
      label48: {
         if (var1 instanceof AbstractBes2FlashAdapter.prepareProgramming$1) {
            $continuation = (AbstractBes2FlashAdapter.prepareProgramming$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label48;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.prepareProgramming$1($this, var1);
      }

      Object var5;
      label40: {
         Object var6;
         label51: {
            Object $result = $continuation.result;
            var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Bes2GatewayPriorityView var8 = $this.getGateway();
                  Bes2UdsDataPoint.IReadable var10001 = $this.getBase().getContext();
                  $continuation.L$0 = $this;
                  $continuation.label = 1;
                  var6 = var8.readPriority(var10001, $continuation);
                  if (var6 == var5) {
                     return var5;
                  }
                  break;
               case 1:
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var6 = $result;
                  break;
               case 2:
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  var6 = $result;
                  break label51;
               case 3:
                  ResultKt.throwOnFailure($result);
                  return $result;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Either contextResult = (Either)var6;
            if (!contextResult.isRight() || contextResult.getRight() != Bes2ComponentContext.APPLICATION) {
               break label40;
            }

            Bes2GatewayPriorityView var9 = $this.getGateway();
            Bes2UdsDataPoint.ICallable var10 = $this.getBase().getPrepareProgramming();
            Unit var10002 = Unit.INSTANCE;
            $continuation.L$0 = $this;
            $continuation.label = 2;
            var6 = var9.callPriority(var10, var10002, $continuation);
            if (var6 == var5) {
               return var5;
            }
         }

         ((Either)var6).handleLeft(lp$0 -> AbstractBes2FlashAdapter.prepareProgramming$lambda$5((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0));
      }

      $continuation.L$0 = null;
      $continuation.label = 3;
      Object var10000 = $this.checkProgrammingPreconditions($continuation);
      return var10000 == var5 ? var5 : var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object checkProgrammingPreconditions(Continuation<? super Either<ErrorResult, Unit>> var1) {
      AbstractBes2FlashAdapter.checkProgrammingPreconditions$1 $continuation;
      label53: {
         if (var1 instanceof AbstractBes2FlashAdapter.checkProgrammingPreconditions$1) {
            $continuation = (AbstractBes2FlashAdapter.checkProgrammingPreconditions$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.checkProgrammingPreconditions$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      int retry;
      long delayMs;
      long maxRetry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either var10000 = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(var10000, "left(ErrorResult())");
            result = var10000;
            retry = 0;
            delayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            maxRetry = 10000L / delayMs;
            break;
         case 1:
            maxRetry = $continuation.J$1;
            delayMs = $continuation.J$0;
            retry = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               $continuation.L$0 = this;
               $continuation.L$1 = result;
               $continuation.I$0 = retry;
               $continuation.J$0 = delayMs;
               $continuation.J$1 = maxRetry;
               $continuation.label = 2;
               if (DelayKt.delay(delayMs, $continuation) == var10) {
                  return var10;
               }
            }
            break;
         case 2:
            maxRetry = $continuation.J$1;
            delayMs = $continuation.J$0;
            retry = $continuation.I$0;
            result = (Either)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (result.isLeft() && ++retry <= maxRetry) {
         Bes2GatewayPriorityView var11 = this.getGateway();
         Bes2UdsDataPoint.ICallable var10001 = this.getBase().getCheckProgrammingPreconditions();
         Unit var10002 = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = null;
         $continuation.I$0 = retry;
         $continuation.J$0 = delayMs;
         $continuation.J$1 = maxRetry;
         $continuation.label = 1;
         Object var12 = var11.callPriority(var10001, var10002, $continuation);
         if (var12 == var10) {
            return var10;
         }

         result = (Either)var12;
         if (result.isLeft()) {
            $continuation.L$0 = this;
            $continuation.L$1 = result;
            $continuation.I$0 = retry;
            $continuation.J$0 = delayMs;
            $continuation.J$1 = maxRetry;
            $continuation.label = 2;
            if (DelayKt.delay(delayMs, $continuation) == var10) {
               return var10;
            }
         }
      }

      return result;
   }

   @Nullable
   public final Object checkProgrammingDependencies(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.getGateway().callPriority(this.getBase().getCheckProgrammingDependencies(), Unit.INSTANCE, $completion);
   }

   @Nullable
   public final Object hardResetWithReconnect(int timeout, @NotNull Continuation<? super Either<ErrorResult, Unit>> var2) {
      AbstractBes2FlashAdapter.hardResetWithReconnect$1 $continuation;
      label37: {
         if (var2 instanceof AbstractBes2FlashAdapter.hardResetWithReconnect$1) {
            $continuation = (AbstractBes2FlashAdapter.hardResetWithReconnect$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.hardResetWithReconnect$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var11;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.I$0 = timeout;
            $continuation.label = 1;
            var11 = this.hardResetWithRetry($continuation);
            if (var11 == var8) {
               return var8;
            }
            break;
         case 1:
            timeout = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            var11 = $result;
            break;
         case 2:
            int $i$f$andThenKt = 0;
            int $i$a$$andThenKt$AbstractBes2FlashAdapter$hardResetWithReconnect$2 = 0;
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)var11;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         Either var13 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var13, "{\n    this.coerceLeft()\n  }");
         return var13;
      } else {
         Unit var12 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$AbstractBes2FlashAdapter$hardResetWithReconnect$2 = 0;
         $continuation.L$0 = null;
         $continuation.label = 2;
         Object var10000 = this.waitForReconnect(timeout, $continuation);
         return var10000 == var8 ? var8 : (Either)var10000;
      }
   }

   @Nullable
   public final Object startSessionAndWaitForReconnect(@NotNull UdsSession session, int timeout, @NotNull Continuation<? super Either<ErrorResult, Unit>> var3) {
      AbstractBes2FlashAdapter.startSessionAndWaitForReconnect$1 $continuation;
      label37: {
         if (var3 instanceof AbstractBes2FlashAdapter.startSessionAndWaitForReconnect$1) {
            $continuation = (AbstractBes2FlashAdapter.startSessionAndWaitForReconnect$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.startSessionAndWaitForReconnect$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var12;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.I$0 = timeout;
            $continuation.label = 1;
            var12 = this.startSessionWithRetry(session, $continuation);
            if (var12 == var9) {
               return var9;
            }
            break;
         case 1:
            timeout = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            var12 = $result;
            break;
         case 2:
            int $i$f$andThenKt = 0;
            int $i$a$$andThenKt$AbstractBes2FlashAdapter$startSessionAndWaitForReconnect$2 = 0;
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)var12;
      int $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         Either var14 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var14, "{\n    this.coerceLeft()\n  }");
         return var14;
      } else {
         Unit var13 = (Unit)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$AbstractBes2FlashAdapter$startSessionAndWaitForReconnect$2 = 0;
         $continuation.L$0 = null;
         $continuation.label = 2;
         Object var10000 = this.waitForReconnect(timeout, $continuation);
         return var10000 == var9 ? var9 : (Either)var10000;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   protected final Object hardResetWithRetry(@NotNull Continuation<? super Either<ErrorResult, Unit>> var1) {
      AbstractBes2FlashAdapter.hardResetWithRetry$1 $continuation;
      label49: {
         if (var1 instanceof AbstractBes2FlashAdapter.hardResetWithRetry$1) {
            $continuation = (AbstractBes2FlashAdapter.hardResetWithRetry$1)var1;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label49;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.hardResetWithRetry$1(this, var1);
      }

      Object $result = $continuation.result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either var7 = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(var7, "left(ErrorResult())");
            result = var7;
            retry = 0;
            break;
         case 1:
            retry = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            long var10000 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = result;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            if (DelayKt.delay(var10000, $continuation) == var6) {
               return var6;
            }
            break;
         case 2:
            retry = $continuation.I$0;
            result = (Either)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      long var10;
      do {
         if (!result.isLeft() || ++retry > 4) {
            return result;
         }

         Bes2GatewayPriorityView var8 = this.getGateway();
         Bes2UdsDataPoint.ICallable var10001 = this.getBase().getHardReset();
         Unit var10002 = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = null;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object var9 = var8.callPriority(var10001, var10002, $continuation);
         if (var9 == var6) {
            return var6;
         }

         result = (Either)var9;
         var10 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
         $continuation.L$0 = this;
         $continuation.L$1 = result;
         $continuation.I$0 = retry;
         $continuation.label = 2;
      } while (DelayKt.delay(var10, $continuation) != var6);

      return var6;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   protected final Object startSessionWithRetry(@NotNull UdsSession session, @NotNull Continuation<? super Either<ErrorResult, Unit>> var2) {
      AbstractBes2FlashAdapter.startSessionWithRetry$1 $continuation;
      label53: {
         if (var2 instanceof AbstractBes2FlashAdapter.startSessionWithRetry$1) {
            $continuation = (AbstractBes2FlashAdapter.startSessionWithRetry$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.startSessionWithRetry$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either var8 = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(var8, "left(ErrorResult())");
            result = var8;
            retry = 0;
            break;
         case 1:
            retry = $continuation.I$0;
            session = (UdsSession)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               long var10000 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
               $continuation.L$0 = this;
               $continuation.L$1 = session;
               $continuation.L$2 = result;
               $continuation.I$0 = retry;
               $continuation.label = 2;
               if (DelayKt.delay(var10000, $continuation) == var7) {
                  return var7;
               }
            }
            break;
         case 2:
            retry = $continuation.I$0;
            result = (Either)$continuation.L$2;
            session = (UdsSession)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (result.isLeft() && ++retry <= 5) {
         Bes2GatewayPriorityView var9 = this.getGateway();
         Bes2UdsDataPoint.ICallable var10001 = this.getBase().getEnterSession();
         $continuation.L$0 = this;
         $continuation.L$1 = session;
         $continuation.L$2 = null;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object var10 = var9.callPriority(var10001, session, $continuation);
         if (var10 == var7) {
            return var7;
         }

         result = (Either)var10;
         if (result.isLeft()) {
            long var11 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = session;
            $continuation.L$2 = result;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            if (DelayKt.delay(var11, $continuation) == var7) {
               return var7;
            }
         }
      }

      return result;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   protected final Object securityAccessWithRetry(
      @NotNull AccessLevel level, @NotNull Bes2Device obcDeviceType, @NotNull Continuation<? super Either<ErrorResult, Unit>> var3
   ) {
      AbstractBes2FlashAdapter.securityAccessWithRetry$1 $continuation;
      label53: {
         if (var3 instanceof AbstractBes2FlashAdapter.securityAccessWithRetry$1) {
            $continuation = (AbstractBes2FlashAdapter.securityAccessWithRetry$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.securityAccessWithRetry$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either var13 = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(var13, "left(ErrorResult())");
            result = var13;
            retry = 0;
            Logger var14 = LOGGER;
            Object[] var10 = new Object[]{Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName(), level, obcDeviceType};
            var14.info("{} - Security access level {} for {}", var10);
            break;
         case 1:
            retry = $continuation.I$0;
            obcDeviceType = (Bes2Device)$continuation.L$2;
            level = (AccessLevel)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               Logger var10000 = LOGGER;
               Object[] var6 = new Object[]{Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName(), level, result.getLeft()};
               var10000.error("{} - Security access level {} failed with error '{}'", var6);
               long var12 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
               $continuation.L$0 = this;
               $continuation.L$1 = level;
               $continuation.L$2 = obcDeviceType;
               $continuation.L$3 = result;
               $continuation.I$0 = retry;
               $continuation.label = 2;
               if (DelayKt.delay(var12, $continuation) == var9) {
                  return var9;
               }
            }
            break;
         case 2:
            retry = $continuation.I$0;
            result = (Either)$continuation.L$3;
            obcDeviceType = (Bes2Device)$continuation.L$2;
            level = (AccessLevel)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (result.isLeft() && ++retry <= 3) {
         $continuation.L$0 = this;
         $continuation.L$1 = level;
         $continuation.L$2 = obcDeviceType;
         $continuation.L$3 = null;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object var15 = this.securityAccess(level, obcDeviceType, $continuation);
         if (var15 == var9) {
            return var9;
         }

         result = (Either)var15;
         if (result.isLeft()) {
            Logger var16 = LOGGER;
            Object[] var11 = new Object[]{Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName(), level, result.getLeft()};
            var16.error("{} - Security access level {} failed with error '{}'", var11);
            long var17 = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = level;
            $continuation.L$2 = obcDeviceType;
            $continuation.L$3 = result;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            if (DelayKt.delay(var17, $continuation) == var9) {
               return var9;
            }
         }
      }

      return result;
   }

   @Nullable
   protected final Object securityAccess(
      @NotNull AccessLevel level, @NotNull Bes2Device obcDeviceType, @NotNull Continuation<? super Either<ErrorResult, Unit>> var3
   ) {
      AbstractBes2FlashAdapter.securityAccess$1 $continuation;
      label42: {
         if (var3 instanceof AbstractBes2FlashAdapter.securityAccess$1) {
            $continuation = (AbstractBes2FlashAdapter.securityAccess$1)var3;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label42;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.securityAccess$1(this, var3);
      }

      Object $result = $continuation.result;
      Object var10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object var17;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2GatewayPriorityView var18 = this.getGateway();
            Bes2UdsDataPoint.ICallable var10001 = this.getBase().getRequestSeed();
            $continuation.L$0 = this;
            $continuation.L$1 = level;
            $continuation.L$2 = obcDeviceType;
            $continuation.label = 1;
            var17 = var18.callPriority(var10001, level, $continuation);
            if (var17 == var10) {
               return var10;
            }
            break;
         case 1:
            obcDeviceType = (Bes2Device)$continuation.L$2;
            level = (AccessLevel)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            var17 = $result;
            break;
         case 2:
            int $i$f$andThenKt = 0;
            int $i$a$$andThenKt$AbstractBes2FlashAdapter$securityAccess$3 = 0;
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)var17;
      int $i$f$andThenKt = 0;
      Either var19;
      if ($this$andThenKt$iv.isLeft()) {
         var19 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var19, "{\n    this.coerceLeft()\n  }");
      } else {
         SeedResponse it = (SeedResponse)$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$AbstractBes2FlashAdapter$securityAccess$2 = 0;
         var19 = this.getSecurityApi().getKeyForSeed(level, it.getSeed(), obcDeviceType);
      }

      $this$andThenKt$iv = var19;
      $i$f$andThenKt = 0;
      if ($this$andThenKt$iv.isLeft()) {
         var19 = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(var19, "{\n    this.coerceLeft()\n  }");
         return var19;
      } else {
         byte[] it = (byte[])$this$andThenKt$iv.getRight();
         int $i$a$$andThenKt$AbstractBes2FlashAdapter$securityAccess$3 = 0;
         Bes2GatewayPriorityView var20 = this.getGateway();
         Bes2UdsDataPoint.ICallable var22 = this.getBase().getSendKey();
         KeyResponse var10002 = new KeyResponse(level, it);
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.L$2 = null;
         $continuation.label = 2;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
         // gecastet (Original-Bytecode 342: invokeinterface callPriority; 347: dup; 348: aload 10;
         // 350: if_acmpne 369; 369: checkcast Either) - erst nach dem Vergleich mit
         // COROUTINE_SUSPENDED wird auf Either gecastet.
         Object var10003 = var20.callPriority(var22, var10002, $continuation);
         if (var10003 == var10) {
            return var10;
         }
         var19 = (Either)var10003;
         return var19;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object waitForReconnect(int timeout, Continuation<? super Either<ErrorResult, Unit>> var2) {
      AbstractBes2FlashAdapter.waitForReconnect$1 $continuation;
      label49: {
         if (var2 instanceof AbstractBes2FlashAdapter.waitForReconnect$1) {
            $continuation = (AbstractBes2FlashAdapter.waitForReconnect$1)var2;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label49;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.waitForReconnect$1(this, var2);
      }

      Object $result = $continuation.result;
      Object var11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      long delayMs;
      long retries;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either var13 = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(var13, "left(ErrorResult())");
            result = var13;
            delayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            retries = timeout / delayMs;
            retry = 0;
            break;
         case 1:
            retry = $continuation.I$0;
            retries = $continuation.J$1;
            delayMs = $continuation.J$0;

            ResultKt.throwOnFailure($result);
            Bes2GatewayPriorityView var10000 = this.getGateway();
            Bes2UdsDataPoint.ICallable var10001 = this.getBase().getTesterPresent();
            Unit var10002 = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.J$0 = delayMs;
            $continuation.J$1 = retries;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            Object var12 = var10000.callPriority(var10001, var10002, $continuation);
            if (var12 == var11) {
               return var11;
            }

            result = (Either)var12;
            break;
         case 2:
            retry = $continuation.I$0;
            retries = $continuation.J$1;
            delayMs = $continuation.J$0;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      while (result.isLeft() && ++retry <= retries) {
         $continuation.L$0 = this;
         $continuation.J$0 = delayMs;
         $continuation.J$1 = retries;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         if (DelayKt.delay(delayMs, $continuation) == var11) {
            return var11;
         }

         Bes2GatewayPriorityView var14 = this.getGateway();
         Bes2UdsDataPoint.ICallable var16 = this.getBase().getTesterPresent();
         Unit var17 = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.J$0 = delayMs;
         $continuation.J$1 = retries;
         $continuation.I$0 = retry;
         $continuation.label = 2;
         Object var15 = var14.callPriority(var16, var17, $continuation);
         if (var15 == var11) {
            return var11;
         }

         result = (Either)var15;
      }

      return result;
   }

   @NotNull
   protected final Bes2Device getObcDeviceType(@NotNull Bes2ComponentType type) {
      Intrinsics.checkNotNullParameter(type, "type");
      return KotlinBruecke.StringsKt_startsWith$default(type.name(), "COMP_BBP", false, 2, null)
         ? Bes2Device.BBP
         : (
            KotlinBruecke.StringsKt_startsWith$default(type.name(), "COMP_BDU", false, 2, null)
               ? Bes2Device.BDU
               : (type == Bes2ComponentType.COMP_BBA100 ? Bes2Device.BAS : (type == Bes2ComponentType.COMP_BUI330 ? Bes2Device.BUI330 : Bes2Device.BUI350))
         );
   }

   @Nullable
   @Override
   public Object restartComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return restartComponent$suspendImpl(this, $completion);
   }

   static Object restartComponent$suspendImpl(AbstractBes2FlashAdapter $this, Continuation $completion) {
      return $this.getGateway().callPriority($this.getBase().getHardReset(), Unit.INSTANCE, $completion);
   }

   @Nullable
   @Override
   public Object readComponentType(@NotNull Continuation<? super Either<ErrorResult, Bes2ComponentType>> $completion) {
      return readComponentType$suspendImpl(this, $completion);
   }

   static Object readComponentType$suspendImpl(AbstractBes2FlashAdapter $this, Continuation $completion) {
      return $this.getGateway().readPriority($this.getBase().getComponentType(), $completion);
   }

   @Nullable
   @Override
   public Object readSoftwareVersion(@NotNull Continuation<? super Either<ErrorResult, Semver>> $completion) {
      return readSoftwareVersion$suspendImpl(this, $completion);
   }

   static Object readSoftwareVersion$suspendImpl(AbstractBes2FlashAdapter $this, Continuation $completion) {
      return $this.getGateway().readPriority($this.getBase().getSoftwareVersion(), $completion);
   }

   private static final void prepareProgramming$lambda$5(ErrorResult it) {
      LOGGER.warn("Prepare programming failed, but will be ignored ...");
   }

   public static final Object access$transferDataBlock(AbstractBes2FlashAdapter $this, byte blockSequenceCounter, byte[] data, Continuation $completion) {
      return $this.transferDataBlock(blockSequenceCounter, data, $completion);
   }

   public static final Object access$enableDtcSettings(AbstractBes2FlashAdapter $this, boolean enabled, Continuation $completion) {
      return $this.enableDtcSettings(enabled, $completion);
   }

   public static final Object access$enableRxAndTx(AbstractBes2FlashAdapter $this, boolean enabled, Continuation $completion) {
      return $this.enableRxAndTx(enabled, $completion);
   }

   public static final Object access$checkProgrammingPreconditions(AbstractBes2FlashAdapter $this, Continuation $completion) {
      return $this.checkProgrammingPreconditions($completion);
   }

   public static final Object access$waitForReconnect(AbstractBes2FlashAdapter $this, int timeout, Continuation $completion) {
      return $this.waitForReconnect(timeout, $completion);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2FlashAdapter$Companion;",
            "",
            "()V",
            "FINGERPRINT_SIZE",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "MAX_RETRY_ENTER_SESSION",
            "MAX_RETRY_HARD_RESET",
            "MAX_RETRY_SECURITY_ACCESS",
            "MAX_RETRY_TRANSFER_BLOCK",
            "PROTOCOL_FLASH_CAN",
            "PROTOCOL_FLASH_HMI",
            "PROTOCOL_STANDARD",
            "TIMEOUT_CHECK_PRECONDITIONS_MS",
            "",
            "eds-adapter-bes2"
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
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2FlashAdapter$Error;",
            "",
            "()V",
            "ChecksumFailure",
            "DataConsistencyFailure",
            "eds-adapter-bes2"
      }
   )
   public abstract static class Error {
      private Error() {
      }

      public Error(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2FlashAdapter$Error$ChecksumFailure;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "eds-adapter-bes2"
         }
      )
      public static final class ChecksumFailure extends ErrorResult {
         @NotNull
         public static final AbstractBes2FlashAdapter.Error.ChecksumFailure INSTANCE = new AbstractBes2FlashAdapter.Error.ChecksumFailure();

         private ChecksumFailure() {
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/base/AbstractBes2FlashAdapter$Error$DataConsistencyFailure;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "()V",
               "eds-adapter-bes2"
         }
      )
      public static final class DataConsistencyFailure extends ErrorResult {
         @NotNull
         public static final AbstractBes2FlashAdapter.Error.DataConsistencyFailure INSTANCE = new AbstractBes2FlashAdapter.Error.DataConsistencyFailure();

         private DataConsistencyFailure() {
         }
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = 258,
      i = {},
      s = {},
      n = {},
      m = "checkMemory",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class checkMemory$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      checkMemory$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.checkMemory(null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {302, 304},
      i = {0, 0, 0, 0, 1, 1, 1, 1, 1},
      s = {"L$0", "I$0", "J$0", "J$1", "L$0", "L$1", "I$0", "J$0", "J$1"},
      n = {"this", "retry", "delayMs", "maxRetry", "this", "result", "retry", "delayMs", "maxRetry"},
      m = "checkProgrammingPreconditions",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class checkProgrammingPreconditions$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      int I$0;
      long J$0;
      long J$1;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      checkProgrammingPreconditions$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2FlashAdapter.access$checkProgrammingPreconditions(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {320, 320},
      i = {0, 0},
      s = {"L$0", "I$0"},
      n = {"this", "timeout"},
      m = "hardResetWithReconnect",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class hardResetWithReconnect$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      int I$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      hardResetWithReconnect$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.hardResetWithReconnect(0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {331, 333},
      i = {0, 0, 1, 1, 1},
      s = {"L$0", "I$0", "L$0", "L$1", "I$0"},
      n = {"this", "retry", "this", "result", "retry"},
      m = "hardResetWithRetry",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class hardResetWithRetry$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      int I$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      hardResetWithRetry$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.hardResetWithRetry(this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {287, 289, 293},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"$this", "$this"},
      m = "prepareProgramming$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class prepareProgramming$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      prepareProgramming$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2FlashAdapter.prepareProgramming$suspendImpl(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {155, 157},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"this", "this"},
      m = "requestDownload",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class requestDownload$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      requestDownload$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.requestDownload(null, 0, false, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {366, 369},
      i = {0, 0, 0},
      s = {"L$0", "L$1", "L$2"},
      n = {"this", "level", "obcDeviceType"},
      m = "securityAccess",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class securityAccess$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      securityAccess$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.securityAccess(null, null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {356, 359},
      i = {0, 0, 0, 0, 1, 1, 1, 1, 1},
      s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0"},
      n = {"this", "level", "obcDeviceType", "retry", "this", "level", "obcDeviceType", "result", "retry"},
      m = "securityAccessWithRetry",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class securityAccessWithRetry$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      Object L$3;
      int I$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      securityAccessWithRetry$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.securityAccessWithRetry(null, null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {112, 113, 114},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"$this", "$this"},
      m = "startExtendedSessionAndActivateComponent$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startExtendedSessionAndActivateComponent$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      startExtendedSessionAndActivateComponent$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$suspendImpl(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {106, 107, 108},
      i = {0, 1},
      s = {"L$0", "L$0"},
      n = {"$this", "$this"},
      m = "startExtendedSessionAndSilenceComponent$suspendImpl",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startExtendedSessionAndSilenceComponent$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      startExtendedSessionAndSilenceComponent$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$suspendImpl(this.this$0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {324, 324},
      i = {0, 0},
      s = {"L$0", "I$0"},
      n = {"this", "timeout"},
      m = "startSessionAndWaitForReconnect",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startSessionAndWaitForReconnect$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      int I$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      startSessionAndWaitForReconnect$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.startSessionAndWaitForReconnect(null, 0, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {342, 344},
      i = {0, 0, 0, 1, 1, 1, 1},
      s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "I$0"},
      n = {"this", "session", "retry", "this", "session", "result", "retry"},
      m = "startSessionWithRetry",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class startSessionWithRetry$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      Object L$2;
      int I$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      startSessionWithRetry$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.startSessionWithRetry(null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = 220,
      i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
      s = {"L$0", "L$1", "I$0", "I$1", "D$0", "Z$0", "I$2", "I$3", "D$1", "I$4"},
      n = {"this", "data", "blockLength", "counterReset", "stepStart", "sendTesterPresent", "numberOfIterations", "counter", "stepWidth", "i"},
      m = "transferData",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class transferData$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      int I$0;
      int I$1;
      int I$2;
      int I$3;
      int I$4;
      double D$0;
      double D$1;
      boolean Z$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      transferData$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return this.this$0.transferData(null, 0, 0, 0.0, 0.0, false, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = 180,
      i = {0, 0, 0},
      s = {"L$0", "L$1", "I$0"},
      n = {"this", "dataSegment", "retry"},
      m = "transferDataBlock",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class transferDataBlock$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      Object L$1;
      int I$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      transferDataBlock$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2FlashAdapter.access$transferDataBlock(this.this$0, (byte)0, null, this);
      }
   }

   @DebugMetadata(
      f = "AbstractBes2FlashAdapter.kt",
      l = {380, 381},
      i = {0, 0, 0, 0, 1, 1, 1, 1},
      s = {"L$0", "J$0", "J$1", "I$0", "L$0", "J$0", "J$1", "I$0"},
      n = {"this", "delayMs", "retries", "retry", "this", "delayMs", "retries", "retry"},
      m = "waitForReconnect",
      c = "com.bosch.ebike.diagnostic.adapter.bes2.bike.base.AbstractBes2FlashAdapter"
   )
   @Metadata(mv = {1, 7, 1}, k = 3, xi = 48)
   static final class waitForReconnect$1<T extends Bes2ComponentAddresses> extends ContinuationImpl {
      Object L$0;
      long J$0;
      long J$1;
      int I$0;
      Object result;
      final AbstractBes2FlashAdapter<T> this$0;
      int label;

      waitForReconnect$1(AbstractBes2FlashAdapter this$0, Continuation $completion) {
         super($completion);
         this.this$0 = this$0;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         this.result = $result;
         this.label |= Integer.MIN_VALUE;
         return AbstractBes2FlashAdapter.access$waitForReconnect(this.this$0, 0, this);
      }
   }
}
