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
      @NotNull Bes2ComponentType type, @NotNull Bes2FlashData data, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion
   );

   @Nullable
   @Override
   public Object startExtendedSessionAndSilenceComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return startExtendedSessionAndSilenceComponent$suspendImpl(this, $completion);
   }

   static Object startExtendedSessionAndSilenceComponent$suspendImpl(AbstractBes2FlashAdapter $this, Continuation $completion) {
      AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$1 $continuation;
      label53: {
         if ($completion instanceof AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$1) {
            $continuation = (AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.startExtendedSessionAndSilenceComponent$1($this, $completion);
      }

      Object coroutineSuspended;
      Either eitherResult;
      label44: {
         label57: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  UdsSession session = UdsSession.EXTENDED_SESSION;
                  $continuation.L$0 = $this;
                  $continuation.label = 1;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 123: invokevirtual startSessionWithRetry; 126: dup;
                  // 127: aload 7; 129: if_acmpne 151; 151: checkcast Either) - erst nach dem Vergleich
                  // mit COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object sessionResult = $this.startSessionWithRetry(session, $continuation);
                  if (sessionResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  eitherResult = (Either)sessionResult;
                  break;
               case 1:
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break;
               case 2: {
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break label57;
               }
               case 3: {
                  ResultKt.throwOnFailure($result);
                  return (Either)$result;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Either $this$andThenKt$iv = eitherResult;
            if ($this$andThenKt$iv.isLeft()) {
               eitherResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
               break label44;
            }

            Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
            $continuation.L$0 = $this;
            $continuation.label = 2;
            // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
            // gecastet (Original-Bytecode 205: invokespecial enableDtcSettings; 208: dup;
            // 209: aload 7; 211: if_acmpne 238; 238: checkcast Either) - erst nach dem Vergleich
            // mit COROUTINE_SUSPENDED wird auf Either gecastet.
            Object dtcResult = $this.enableDtcSettings(false, $continuation);
            if (dtcResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            eitherResult = (Either)dtcResult;
         }

         eitherResult = eitherResult;
      }

      Either $this$andThenKt$iv = eitherResult;
      if ($this$andThenKt$iv.isLeft()) {
         eitherResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
         return eitherResult;
      } else {
         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         $continuation.L$0 = null;
         $continuation.label = 3;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
         // gecastet (Original-Bytecode 293: invokespecial enableRxAndTx; 296: dup; 297: aload 7;
         // 299: if_acmpne 317; 317: checkcast Either; 321: areturn) - erst nach dem Vergleich mit
         // COROUTINE_SUSPENDED wird auf Either gecastet.
         Object rxTxResult = $this.enableRxAndTx(false, $continuation);
         if (rxTxResult == coroutineSuspended) {
            return coroutineSuspended;
         }
         eitherResult = (Either)rxTxResult;
         return eitherResult;
      }
   }

   @Nullable
   @Override
   public Object startExtendedSessionAndActivateComponent(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return startExtendedSessionAndActivateComponent$suspendImpl(this, $completion);
   }

   static Object startExtendedSessionAndActivateComponent$suspendImpl(AbstractBes2FlashAdapter $this, Continuation $completion) {
      AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$1 $continuation;
      label53: {
         if ($completion instanceof AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$1) {
            $continuation = (AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.startExtendedSessionAndActivateComponent$1($this, $completion);
      }

      Object coroutineSuspended;
      Either eitherResult;
      label44: {
         label57: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  UdsSession session = UdsSession.EXTENDED_SESSION;
                  $continuation.L$0 = $this;
                  $continuation.label = 1;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 123: invokevirtual startSessionWithRetry; 126: dup;
                  // 127: aload 7; 129: if_acmpne 151; 151: checkcast Either) - erst nach dem Vergleich
                  // mit COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object sessionResult = $this.startSessionWithRetry(session, $continuation);
                  if (sessionResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  eitherResult = (Either)sessionResult;
                  break;
               case 1:
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break;
               case 2: {
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break label57;
               }
               case 3: {
                  ResultKt.throwOnFailure($result);
                  return (Either)$result;
               }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Either $this$andThenKt$iv = eitherResult;
            if ($this$andThenKt$iv.isLeft()) {
               eitherResult = $this$andThenKt$iv.coerceLeft();
               Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
               break label44;
            }

            Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
            $continuation.L$0 = $this;
            $continuation.label = 2;
            // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
            // gecastet (Original-Bytecode 205: invokespecial enableDtcSettings; 208: dup;
            // 209: aload 7; 211: if_acmpne 238; 238: checkcast Either) - erst nach dem Vergleich
            // mit COROUTINE_SUSPENDED wird auf Either gecastet.
            Object dtcResult = $this.enableDtcSettings(true, $continuation);
            if (dtcResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            eitherResult = (Either)dtcResult;
         }

         eitherResult = eitherResult;
      }

      Either $this$andThenKt$iv = eitherResult;
      if ($this$andThenKt$iv.isLeft()) {
         eitherResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
         return eitherResult;
      } else {
         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         $continuation.L$0 = null;
         $continuation.label = 3;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
         // gecastet (Original-Bytecode 293: invokespecial enableRxAndTx; 296: dup; 297: aload 7;
         // 299: if_acmpne 317; 317: checkcast Either; 321: areturn) - erst nach dem Vergleich mit
         // COROUTINE_SUSPENDED wird auf Either gecastet.
         Object rxTxResult = $this.enableRxAndTx(true, $continuation);
         if (rxTxResult == coroutineSuspended) {
            return coroutineSuspended;
         }
         eitherResult = (Either)rxTxResult;
         return eitherResult;
      }
   }

   @Nullable
   public final Object writeFingerprint(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      String fingerprintValue = this.getSettings().get(Setting.Bes2Fingerprint);
      byte[] fingerprintBytes = fingerprintValue.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(fingerprintBytes, "this as java.lang.String).getBytes(charset)");
      byte[] sourceBytes = fingerprintBytes;
      byte fingerprintSize = 9;
      fingerprintBytes = Arrays.copyOf(sourceBytes, fingerprintSize);
      Intrinsics.checkNotNullExpressionValue(fingerprintBytes, "copyOf(this, newSize)");
      byte[] fpData = fingerprintBytes;
      return this.getGateway().writePriority(this.getBase().getFingerprint(), fpData, $completion);
   }

   @Nullable
   public final Object eraseMemory(@NotNull byte[] address, int size, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      byte[] memorySize = ByteBuffer.allocate(4).putInt(size).array();
      Bes2GatewayPriorityView gatewayView = this.getGateway();
      Bes2UdsDataPoint.ICallable eraseMemoryPoint = this.getBase().getEraseMemory();
      Intrinsics.checkNotNullExpressionValue(memorySize, "memorySize");
      return gatewayView.callPriority(eraseMemoryPoint, ArraysKt.plus(address, memorySize), $completion);
   }

   @Nullable
   public final Object requestDownload(@NotNull byte[] address, int size, boolean encrypted, @NotNull Continuation<? super Either<ErrorResult, UShort>> $completion) {
      AbstractBes2FlashAdapter.requestDownload$1 $continuation;
      label47: {
         if ($completion instanceof AbstractBes2FlashAdapter.requestDownload$1) {
            $continuation = (AbstractBes2FlashAdapter.requestDownload$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label47;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.requestDownload$1(this, $completion);
      }

      Either eitherResult;
      label41: {
         label40: {
            Object $result = $continuation.result;
            Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  byte[] memorySize = ByteBuffer.allocate(4).putInt(size).array();
                  if (encrypted) {
                     Bes2GatewayPriorityView encryptedGateway = this.getGateway();
                     Bes2UdsDataPoint.ICallable requestDownloadEncryptedPoint = this.getBase().getRequestDownloadEncrypted();
                     Intrinsics.checkNotNullExpressionValue(memorySize, "memorySize");
                     byte[] encryptedRequestData = ArraysKt.plus(address, memorySize);
                     $continuation.L$0 = this;
                     $continuation.label = 1;
                     // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                     // gecastet (Original-Bytecode 164: invokeinterface callPriority; 169: dup;
                     // 170: aload 16; 172: if_acmpne 194; 194: checkcast Either) - erst nach dem
                     // Vergleich mit COROUTINE_SUSPENDED wird auf Either gecastet.
                     Object encryptedResult = encryptedGateway.callPriority(requestDownloadEncryptedPoint, encryptedRequestData, $continuation);
                     if (encryptedResult == coroutineSuspended) {
                        return coroutineSuspended;
                     }
                     eitherResult = (Either)encryptedResult;
                     break label40;
                  }

                  Bes2GatewayPriorityView gatewayView = this.getGateway();
                  Bes2UdsDataPoint.ICallable requestDownloadPoint = this.getBase().getRequestDownload();
                  Intrinsics.checkNotNullExpressionValue(memorySize, "memorySize");
                  byte[] requestData = ArraysKt.plus(address, memorySize);
                  $continuation.L$0 = this;
                  $continuation.label = 2;
                  // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
                  // gecastet (Original-Bytecode 242: invokeinterface callPriority; 247: dup;
                  // 248: aload 16; 250: if_acmpne 272; 272: checkcast Either) - erst nach dem
                  // Vergleich mit COROUTINE_SUSPENDED wird auf Either gecastet.
                  Object downloadResult = gatewayView.callPriority(requestDownloadPoint, requestData, $continuation);
                  if (downloadResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  eitherResult = (Either)downloadResult;
                  break;
               case 1:

                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break label40;
               case 2:

                  ResultKt.throwOnFailure($result);
                  eitherResult = (Either)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            eitherResult = eitherResult;
            break label41;
         }

         eitherResult = eitherResult;
      }

      Either $this$andThenKt$iv = eitherResult;
      if ($this$andThenKt$iv.isLeft()) {
         eitherResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
      } else {
         byte[] data = (byte[])$this$andThenKt$iv.getRight();
         byte[] dataBytes = data;
         byte offset = 1;
         int dataLength = data.length;
         short blockLength = KotlinBruecke.UShort_constructor$impl(ByteBuffer.wrap(ArraysKt.copyOfRange(dataBytes, offset, dataLength)).getShort());
         if (this.getBase() instanceof Bes2Uds.BUI) {
            eitherResult = Either.right(KotlinBruecke.UShort_box$impl((short)blockLength));
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n        Either.right(blockLength)\n      }");
         } else {
            offset = 2;
            eitherResult = Either.right(
               KotlinBruecke.UShort_box$impl(
                  KotlinBruecke.UShort_constructor$impl(
                     (short)KotlinBruecke.UInt_constructor$impl(KotlinBruecke.UInt_constructor$impl(blockLength & 65535) - offset)
                  )
               )
            );
            Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n        Either.right((\u2026- 2u).toUShort())\n      }");
         }
      }

      return eitherResult;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object transferDataBlock(byte blockSequenceCounter, byte[] data, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2FlashAdapter.transferDataBlock$1 $continuation;
      label38: {
         if ($completion instanceof AbstractBes2FlashAdapter.transferDataBlock$1) {
            $continuation = (AbstractBes2FlashAdapter.transferDataBlock$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label38;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.transferDataBlock$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      byte[] dataSegment;
      Either response;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            byte[] counterBytes = new byte[]{(byte)blockSequenceCounter};
            dataSegment = ArraysKt.plus(counterBytes, data);
            Either leftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(ErrorResult())");
            response = leftResult;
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
         Bes2GatewayPriorityView gatewayView = this.getGateway();
         Bes2UdsDataPoint.ICallable transferDataPoint = this.getBase().getTransferData();
         $continuation.L$0 = this;
         $continuation.L$1 = dataSegment;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object transferResult = gatewayView.callPriority(transferDataPoint, dataSegment, $continuation);
         if (transferResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         response = (Either)transferResult;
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
      @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      AbstractBes2FlashAdapter.transferData$1 $continuation;
      label55: {
         if ($completion instanceof AbstractBes2FlashAdapter.transferData$1) {
            $continuation = (AbstractBes2FlashAdapter.transferData$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label55;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.transferData$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either response;
      int numberOfIterations;
      int counter;
      double stepWidth;
      int i;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either leftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(ErrorResult())");
            response = leftResult;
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
            Bes2UdsAdapter udsAdapter = this.getUds();
            byte[] datablock = new byte[]{62, -128};
            udsAdapter.sendRequestNoResponse(new UdsRequest((short)93, (short)0, datablock));
         }

         this._progress.setValue(Boxing.boxInt((int)(stepStart + stepWidth * i)));
         if (++counter > 255) {
            counter = counterReset;
         }

         byte[] datablock = this.extractBlockFromByteArray(data, i * blockLength, blockLength);
         byte counterByte = (byte)counter;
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
         Object transferResult = this.transferDataBlock(counterByte, datablock, $continuation);
         if (transferResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         response = (Either)transferResult;
         if (response.isLeft()) {
            break;
         }

         i++;
      }

      return response;
   }

   private final byte[] extractBlockFromByteArray(byte[] array, int position, int size) {
      int blockSize = size;
      byte[] block;
      if (position >= array.length) {
         block = new byte[0];
      } else {
         if (position + size > array.length) {
            blockSize = array.length - position;
         }

         byte[] sourceArray = array;
         int endIndex = position + blockSize;
         block = ArraysKt.copyOfRange((byte[])sourceArray, position, endIndex);
      }

      return block;
   }

   @Nullable
   protected final Object transferExit(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      return this.getGateway().callPriority(this.getBase().getTransferExit(), Unit.INSTANCE, $completion);
   }

   @Nullable
   public final Object checkMemory(@Nullable byte[] checksum, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2FlashAdapter.checkMemory$1 $continuation;
      label38: {
         if ($completion instanceof AbstractBes2FlashAdapter.checkMemory$1) {
            $continuation = (AbstractBes2FlashAdapter.checkMemory$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label38;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.checkMemory$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object memoryResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            if (checksum == null) {
               Either rightResult = Either.right(Unit.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(rightResult, "right(Unit)");
               return rightResult;
            }

            Bes2GatewayPriorityView gatewayView = this.getGateway();
            Bes2UdsDataPoint.ICallable checkMemoryPoint = this.getBase().getCheckMemory();
            $continuation.label = 1;
            memoryResult = gatewayView.callPriority(checkMemoryPoint, checksum, $continuation);
            if (memoryResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            ResultKt.throwOnFailure($result);
            memoryResult = $result;
            break;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either response = (Either)memoryResult;
      Either checkResult;
      if (response.isRight()) {
         checkResult = ((byte[])response.getRight()).length == 4 && ((byte[])response.getRight())[3] == 0
            ? Either.right(Unit.INSTANCE)
            : Either.left(AbstractBes2FlashAdapter.Error.ChecksumFailure.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(checkResult, "{\n      if (response.rig\u2026sumFailure)\n      }\n    }");
      } else {
         checkResult = Either.left(response.getLeft());
         Intrinsics.checkNotNullExpressionValue(checkResult, "{\n      Either.left(response.left)\n    }");
      }

      return checkResult;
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

   static Object prepareProgramming$suspendImpl(AbstractBes2FlashAdapter $this, Continuation $completion) {
      AbstractBes2FlashAdapter.prepareProgramming$1 $continuation;
      label48: {
         if ($completion instanceof AbstractBes2FlashAdapter.prepareProgramming$1) {
            $continuation = (AbstractBes2FlashAdapter.prepareProgramming$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label48;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.prepareProgramming$1($this, $completion);
      }

      Object coroutineSuspended;
      label40: {
         Object suspendResult;
         label51: {
            Object $result = $continuation.result;
            coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  Bes2GatewayPriorityView gatewayView = $this.getGateway();
                  Bes2UdsDataPoint.IReadable contextPoint = $this.getBase().getContext();
                  $continuation.L$0 = $this;
                  $continuation.label = 1;
                  suspendResult = gatewayView.readPriority(contextPoint, $continuation);
                  if (suspendResult == coroutineSuspended) {
                     return coroutineSuspended;
                  }
                  break;
               case 1:
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  suspendResult = $result;
                  break;
               case 2:
                  $this = (AbstractBes2FlashAdapter)$continuation.L$0;
                  ResultKt.throwOnFailure($result);
                  suspendResult = $result;
                  break label51;
               case 3:
                  ResultKt.throwOnFailure($result);
                  return $result;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            Either contextResult = (Either)suspendResult;
            if (!contextResult.isRight() || contextResult.getRight() != Bes2ComponentContext.APPLICATION) {
               break label40;
            }

            Bes2GatewayPriorityView programmingGateway = $this.getGateway();
            Bes2UdsDataPoint.ICallable prepareProgrammingPoint = $this.getBase().getPrepareProgramming();
            Unit unitArg = Unit.INSTANCE;
            $continuation.L$0 = $this;
            $continuation.label = 2;
            suspendResult = programmingGateway.callPriority(prepareProgrammingPoint, unitArg, $continuation);
            if (suspendResult == coroutineSuspended) {
               return coroutineSuspended;
            }
         }

         ((Either)suspendResult).handleLeft(lp$0 -> AbstractBes2FlashAdapter.prepareProgramming$lambda$5((com.bosch.ebike.diagnostic.common.common.ErrorResult)lp$0));
      }

      $continuation.L$0 = null;
      $continuation.label = 3;
      Object preconditionResult = $this.checkProgrammingPreconditions($continuation);
      return preconditionResult == coroutineSuspended ? coroutineSuspended : preconditionResult;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object checkProgrammingPreconditions(Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2FlashAdapter.checkProgrammingPreconditions$1 $continuation;
      label53: {
         if ($completion instanceof AbstractBes2FlashAdapter.checkProgrammingPreconditions$1) {
            $continuation = (AbstractBes2FlashAdapter.checkProgrammingPreconditions$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.checkProgrammingPreconditions$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      int retry;
      long delayMs;
      long maxRetry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either leftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(ErrorResult())");
            result = leftResult;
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
               if (DelayKt.delay(delayMs, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
         Bes2GatewayPriorityView gatewayView = this.getGateway();
         Bes2UdsDataPoint.ICallable checkPreconditionsPoint = this.getBase().getCheckProgrammingPreconditions();
         Unit unitArg = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = null;
         $continuation.I$0 = retry;
         $continuation.J$0 = delayMs;
         $continuation.J$1 = maxRetry;
         $continuation.label = 1;
         Object checkResult = gatewayView.callPriority(checkPreconditionsPoint, unitArg, $continuation);
         if (checkResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         result = (Either)checkResult;
         if (result.isLeft()) {
            $continuation.L$0 = this;
            $continuation.L$1 = result;
            $continuation.I$0 = retry;
            $continuation.J$0 = delayMs;
            $continuation.J$1 = maxRetry;
            $continuation.label = 2;
            if (DelayKt.delay(delayMs, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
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
   public final Object hardResetWithReconnect(int timeout, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2FlashAdapter.hardResetWithReconnect$1 $continuation;
      label37: {
         if ($completion instanceof AbstractBes2FlashAdapter.hardResetWithReconnect$1) {
            $continuation = (AbstractBes2FlashAdapter.hardResetWithReconnect$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.hardResetWithReconnect$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object resetResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.I$0 = timeout;
            $continuation.label = 1;
            resetResult = this.hardResetWithRetry($continuation);
            if (resetResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            timeout = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            resetResult = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)resetResult;
      if ($this$andThenKt$iv.isLeft()) {
         Either leftResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n    this.coerceLeft()\n  }");
         return leftResult;
      } else {
         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         $continuation.L$0 = null;
         $continuation.label = 2;
         Object reconnectResult = this.waitForReconnect(timeout, $continuation);
         return reconnectResult == coroutineSuspended ? coroutineSuspended : (Either)reconnectResult;
      }
   }

   @Nullable
   public final Object startSessionAndWaitForReconnect(@NotNull UdsSession session, int timeout, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2FlashAdapter.startSessionAndWaitForReconnect$1 $continuation;
      label37: {
         if ($completion instanceof AbstractBes2FlashAdapter.startSessionAndWaitForReconnect$1) {
            $continuation = (AbstractBes2FlashAdapter.startSessionAndWaitForReconnect$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label37;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.startSessionAndWaitForReconnect$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object sessionResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            $continuation.L$0 = this;
            $continuation.I$0 = timeout;
            $continuation.label = 1;
            sessionResult = this.startSessionWithRetry(session, $continuation);
            if (sessionResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            timeout = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            sessionResult = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)sessionResult;
      if ($this$andThenKt$iv.isLeft()) {
         Either leftResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(leftResult, "{\n    this.coerceLeft()\n  }");
         return leftResult;
      } else {
         Unit unitResult = (Unit)$this$andThenKt$iv.getRight();
         $continuation.L$0 = null;
         $continuation.label = 2;
         Object reconnectResult = this.waitForReconnect(timeout, $continuation);
         return reconnectResult == coroutineSuspended ? coroutineSuspended : (Either)reconnectResult;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   protected final Object hardResetWithRetry(@NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2FlashAdapter.hardResetWithRetry$1 $continuation;
      label49: {
         if ($completion instanceof AbstractBes2FlashAdapter.hardResetWithRetry$1) {
            $continuation = (AbstractBes2FlashAdapter.hardResetWithRetry$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label49;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.hardResetWithRetry$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either leftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(ErrorResult())");
            result = leftResult;
            retry = 0;
            break;
         case 1:
            retry = $continuation.I$0;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            long delayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = result;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            if (DelayKt.delay(delayMs, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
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

      long retryDelayMs;
      do {
         if (!result.isLeft() || ++retry > 4) {
            return result;
         }

         Bes2GatewayPriorityView gatewayView = this.getGateway();
         Bes2UdsDataPoint.ICallable hardResetPoint = this.getBase().getHardReset();
         Unit unitArg = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.L$1 = null;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object resetResult = gatewayView.callPriority(hardResetPoint, unitArg, $continuation);
         if (resetResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         result = (Either)resetResult;
         retryDelayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
         $continuation.L$0 = this;
         $continuation.L$1 = result;
         $continuation.I$0 = retry;
         $continuation.label = 2;
      } while (DelayKt.delay(retryDelayMs, $continuation) != coroutineSuspended);

      return coroutineSuspended;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   protected final Object startSessionWithRetry(@NotNull UdsSession session, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2FlashAdapter.startSessionWithRetry$1 $continuation;
      label53: {
         if ($completion instanceof AbstractBes2FlashAdapter.startSessionWithRetry$1) {
            $continuation = (AbstractBes2FlashAdapter.startSessionWithRetry$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.startSessionWithRetry$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either leftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(ErrorResult())");
            result = leftResult;
            retry = 0;
            break;
         case 1:
            retry = $continuation.I$0;
            session = (UdsSession)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               long delayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
               $continuation.L$0 = this;
               $continuation.L$1 = session;
               $continuation.L$2 = result;
               $continuation.I$0 = retry;
               $continuation.label = 2;
               if (DelayKt.delay(delayMs, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
         Bes2GatewayPriorityView gatewayView = this.getGateway();
         Bes2UdsDataPoint.ICallable enterSessionPoint = this.getBase().getEnterSession();
         $continuation.L$0 = this;
         $continuation.L$1 = session;
         $continuation.L$2 = null;
         $continuation.I$0 = retry;
         $continuation.label = 1;
         Object sessionResult = gatewayView.callPriority(enterSessionPoint, session, $continuation);
         if (sessionResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         result = (Either)sessionResult;
         if (result.isLeft()) {
            long retryDelayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = session;
            $continuation.L$2 = result;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            if (DelayKt.delay(retryDelayMs, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }
      }

      return result;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   @Nullable
   protected final Object securityAccessWithRetry(
      @NotNull AccessLevel level, @NotNull Bes2Device obcDeviceType, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      AbstractBes2FlashAdapter.securityAccessWithRetry$1 $continuation;
      label53: {
         if ($completion instanceof AbstractBes2FlashAdapter.securityAccessWithRetry$1) {
            $continuation = (AbstractBes2FlashAdapter.securityAccessWithRetry$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label53;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.securityAccessWithRetry$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either leftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(ErrorResult())");
            result = leftResult;
            retry = 0;
            Logger infoLogger = LOGGER;
            Object[] infoArgs = new Object[]{Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName(), level, obcDeviceType};
            infoLogger.info("{} - Security access level {} for {}", infoArgs);
            break;
         case 1:
            retry = $continuation.I$0;
            obcDeviceType = (Bes2Device)$continuation.L$2;
            level = (AccessLevel)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            result = (Either)$result;
            if (result.isLeft()) {
               Logger errorLogger = LOGGER;
               Object[] errorArgs = new Object[]{Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName(), level, result.getLeft()};
               errorLogger.error("{} - Security access level {} failed with error '{}'", errorArgs);
               long delayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
               $continuation.L$0 = this;
               $continuation.L$1 = level;
               $continuation.L$2 = obcDeviceType;
               $continuation.L$3 = result;
               $continuation.I$0 = retry;
               $continuation.label = 2;
               if (DelayKt.delay(delayMs, $continuation) == coroutineSuspended) {
                  return coroutineSuspended;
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
         Object securityAccessResult = this.securityAccess(level, obcDeviceType, $continuation);
         if (securityAccessResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         result = (Either)securityAccessResult;
         if (result.isLeft()) {
            Logger retryErrorLogger = LOGGER;
            Object[] retryErrorArgs = new Object[]{Reflection.getOrCreateKotlinClass(this.getBase().getClass()).getSimpleName(), level, result.getLeft()};
            retryErrorLogger.error("{} - Security access level {} failed with error '{}'", retryErrorArgs);
            long retryDelayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            $continuation.L$0 = this;
            $continuation.L$1 = level;
            $continuation.L$2 = obcDeviceType;
            $continuation.L$3 = result;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            if (DelayKt.delay(retryDelayMs, $continuation) == coroutineSuspended) {
               return coroutineSuspended;
            }
         }
      }

      return result;
   }

   @Nullable
   protected final Object securityAccess(
      @NotNull AccessLevel level, @NotNull Bes2Device obcDeviceType, @NotNull Continuation<? super Either<ErrorResult, Unit>> $completion
   ) {
      AbstractBes2FlashAdapter.securityAccess$1 $continuation;
      label42: {
         if ($completion instanceof AbstractBes2FlashAdapter.securityAccess$1) {
            $continuation = (AbstractBes2FlashAdapter.securityAccess$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label42;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.securityAccess$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Object seedResult;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Bes2GatewayPriorityView gatewayView = this.getGateway();
            Bes2UdsDataPoint.ICallable requestSeedPoint = this.getBase().getRequestSeed();
            $continuation.L$0 = this;
            $continuation.L$1 = level;
            $continuation.L$2 = obcDeviceType;
            $continuation.label = 1;
            seedResult = gatewayView.callPriority(requestSeedPoint, level, $continuation);
            if (seedResult == coroutineSuspended) {
               return coroutineSuspended;
            }
            break;
         case 1:
            obcDeviceType = (Bes2Device)$continuation.L$2;
            level = (AccessLevel)$continuation.L$1;

            ResultKt.throwOnFailure($result);
            seedResult = $result;
            break;
         case 2:
            ResultKt.throwOnFailure($result);
            return (Either)$result;
         default:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      Either $this$andThenKt$iv = (Either)seedResult;
      Either eitherResult;
      if ($this$andThenKt$iv.isLeft()) {
         eitherResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
      } else {
         SeedResponse it = (SeedResponse)$this$andThenKt$iv.getRight();
         eitherResult = this.getSecurityApi().getKeyForSeed(level, it.getSeed(), obcDeviceType);
      }

      $this$andThenKt$iv = eitherResult;
      if ($this$andThenKt$iv.isLeft()) {
         eitherResult = $this$andThenKt$iv.coerceLeft();
         Intrinsics.checkNotNullExpressionValue(eitherResult, "{\n    this.coerceLeft()\n  }");
         return eitherResult;
      } else {
         byte[] it = (byte[])$this$andThenKt$iv.getRight();
         Bes2GatewayPriorityView keyGateway = this.getGateway();
         Bes2UdsDataPoint.ICallable sendKeyPoint = this.getBase().getSendKey();
         KeyResponse keyResponse = new KeyResponse(level, it);
         $continuation.L$0 = null;
         $continuation.L$1 = null;
         $continuation.L$2 = null;
         $continuation.label = 2;
         // REKONSTRUIERT aus Bytecode: das Ergebnis des Suspend-Aufrufs wird NICHT vorher
         // gecastet (Original-Bytecode 342: invokeinterface callPriority; 347: dup; 348: aload 10;
         // 350: if_acmpne 369; 369: checkcast Either) - erst nach dem Vergleich mit
         // COROUTINE_SUSPENDED wird auf Either gecastet.
         Object keyResult = keyGateway.callPriority(sendKeyPoint, keyResponse, $continuation);
         if (keyResult == coroutineSuspended) {
            return coroutineSuspended;
         }
         eitherResult = (Either)keyResult;
         return eitherResult;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private final Object waitForReconnect(int timeout, Continuation<? super Either<ErrorResult, Unit>> $completion) {
      AbstractBes2FlashAdapter.waitForReconnect$1 $continuation;
      label49: {
         if ($completion instanceof AbstractBes2FlashAdapter.waitForReconnect$1) {
            $continuation = (AbstractBes2FlashAdapter.waitForReconnect$1)$completion;
            if (($continuation.label & -2147483648) != 0) {
               $continuation.label -= Integer.MIN_VALUE;
               break label49;
            }
         }

         $continuation = new AbstractBes2FlashAdapter.waitForReconnect$1(this, $completion);
      }

      Object $result = $continuation.result;
      Object coroutineSuspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      Either result;
      long delayMs;
      long retries;
      int retry;
      switch ($continuation.label) {
         case 0:
            ResultKt.throwOnFailure($result);
            Either leftResult = Either.left(new ErrorResult());
            Intrinsics.checkNotNullExpressionValue(leftResult, "left(ErrorResult())");
            result = leftResult;
            delayMs = this.getSettings().get(Setting.Bes2FlashRequestRepetitionDelay).longValue();
            retries = timeout / delayMs;
            retry = 0;
            break;
         case 1:
            retry = $continuation.I$0;
            retries = $continuation.J$1;
            delayMs = $continuation.J$0;

            ResultKt.throwOnFailure($result);
            Bes2GatewayPriorityView gatewayView = this.getGateway();
            Bes2UdsDataPoint.ICallable testerPresentPoint = this.getBase().getTesterPresent();
            Unit unitArg = Unit.INSTANCE;
            $continuation.L$0 = this;
            $continuation.J$0 = delayMs;
            $continuation.J$1 = retries;
            $continuation.I$0 = retry;
            $continuation.label = 2;
            Object testerPresentResult = gatewayView.callPriority(testerPresentPoint, unitArg, $continuation);
            if (testerPresentResult == coroutineSuspended) {
               return coroutineSuspended;
            }

            result = (Either)testerPresentResult;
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
         if (DelayKt.delay(delayMs, $continuation) == coroutineSuspended) {
            return coroutineSuspended;
         }

         Bes2GatewayPriorityView retryGateway = this.getGateway();
         Bes2UdsDataPoint.ICallable retryTesterPresentPoint = this.getBase().getTesterPresent();
         Unit retryUnitArg = Unit.INSTANCE;
         $continuation.L$0 = this;
         $continuation.J$0 = delayMs;
         $continuation.J$1 = retries;
         $continuation.I$0 = retry;
         $continuation.label = 2;
         Object retryTesterPresentResult = retryGateway.callPriority(retryTesterPresentPoint, retryUnitArg, $continuation);
         if (retryTesterPresentResult == coroutineSuspended) {
            return coroutineSuspended;
         }

         result = (Either)retryTesterPresentResult;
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
