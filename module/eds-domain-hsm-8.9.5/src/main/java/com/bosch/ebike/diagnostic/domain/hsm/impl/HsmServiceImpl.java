package com.bosch.ebike.diagnostic.domain.hsm.impl;

import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbControlService;
import com.bosch.ebike.diagnostic.base.domain.communication.usb.api.UsbEventData;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.Interrupted;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.ByteUtils;
import com.bosch.ebike.diagnostic.common.service.AbstractService;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier;
import com.bosch.ebike.diagnostic.domain.crypto.InvalidationIssue;
import com.bosch.ebike.diagnostic.domain.crypto.ValidationResult;
import com.bosch.ebike.diagnostic.domain.crypto.CertificateVerifier.KnownRoot;
import com.bosch.ebike.diagnostic.domain.hsm.Dongle;
import com.bosch.ebike.diagnostic.domain.hsm.Hsm;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriver;
import com.bosch.ebike.diagnostic.domain.hsm.HsmDriverProvider;
import com.bosch.ebike.diagnostic.domain.hsm.Session;
import com.bosch.ebike.diagnostic.domain.hsm.api.HsmService;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.SecurityModuleRegistry;
import com.bosch.ebike.diagnostic.domain.securitymodule.api.UpdateableSecurityModule;
import com.bosch.obc.bes.commons.cvc.CvcDecoder;
import com.bosch.obc.bes.commons.cvc.CvcEncoder;
import com.bosch.obc.bes.commons.cvc.model.Bes3Certificate;
import com.bosch.obc.bes.commons.cvc.model.CertificateRolesAndPermissions;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;
import kotlinbruecke.KotlinBruecke;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u00b4\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0001ZB/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\u0016\u00105\u001a\b\u0012\u0004\u0012\u000202012\u0006\u00106\u001a\u000207H\u0002J\b\u00108\u001a\u00020\u000eH\u0014J\"\u00109\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00100:2\f\u00106\u001a\b\u0012\u0004\u0012\u00020201H\u0002J\"\u0010<\u001a\u0014\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u000202010:2\u0006\u0010=\u001a\u00020\u0019H\u0002J\u0014\u0010>\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u0002070:H\u0016J\u0010\u0010>\u001a\u0002072\u0006\u0010?\u001a\u000202H\u0002J\u0010\u0010@\u001a\u00020\u00142\u0006\u0010?\u001a\u000202H\u0002J\u0014\u0010A\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u0002020:H\u0016J\u0014\u0010B\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00140:H\u0016J\u0014\u0010C\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00140:H\u0016J\u0014\u0010D\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00190:H\u0016J\u0014\u0010E\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u0002070:H\u0016J\u0014\u0010F\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020G0:H\u0016J\u0014\u0010H\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00100:H\u0016J\u001c\u0010H\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00100:2\u0006\u0010=\u001a\u00020\u0019H\u0002J\u001a\u0010I\u001a\u0014\u0012\u0004\u0012\u00020;\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0010010:H\u0016J\u0010\u0010(\u001a\u00020\u00142\u0006\u0010?\u001a\u000202H\u0002J\u0010\u0010J\u001a\u00020\u00192\u0006\u0010?\u001a\u000202H\u0002J\u0010\u0010K\u001a\u0004\u0018\u0001072\u0006\u0010?\u001a\u000202J\u0014\u0010L\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00190:H\u0016J\u0014\u0010M\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u00190:H\u0002J\u0014\u0010N\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020O0:H\u0016J\u0010\u0010P\u001a\u00020\u000e2\u0006\u0010Q\u001a\u00020RH\u0002J\b\u0010S\u001a\u00020\u000eH\u0002J/\u0010T\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020\u000e0:2\u0006\u0010=\u001a\u00020\u00192\f\u00106\u001a\b\u0012\u0004\u0012\u00020201H\u0000\u00a2\u0006\u0002\bUJ\b\u0010V\u001a\u00020\u000eH\u0002J\u0014\u0010W\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020X0:H\u0016J\b\u0010Y\u001a\u00020XH\u0002R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00100\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b!\u0010\u001dR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100\u001b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u001dR\u0016\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140'8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b(\u0010)R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00160'8F\u00a2\u0006\u0006\u001a\u0004\b*\u0010)R\u001c\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100'8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b,\u0010)R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190'8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b.\u0010)R#\u0010/\u001a\u0014\u0012\u0004\u0012\u00020\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002020100\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006[",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/domain/hsm/impl/HsmServiceImpl;",
         "Lcom/bosch/ebike/diagnostic/common/service/AbstractService;",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/api/HsmService;",
         "usb",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;",
         "driverProvider",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriverProvider;",
         "certificateVerifier",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier;",
         "securityModuleRegistry",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleRegistry;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbControlService;Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriverProvider;Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier;Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/SecurityModuleRegistry;)V",
         "_clearDongles",
         "Lkotlinx/coroutines/flow/MutableSharedFlow;",
         "",
         "_dongleAdded",
         "Lcom/bosch/ebike/diagnostic/domain/hsm/Dongle;",
         "_dongleRemoved",
         "_expirationDate",
         "Lkotlinx/coroutines/flow/MutableStateFlow;",
         "Ljava/time/ZonedDateTime;",
         "_isAvailable",
         "",
         "_role",
         "_serialNumber",
         "",
         "clearDongles",
         "Lkotlinx/coroutines/flow/SharedFlow;",
         "getClearDongles",
         "()Lkotlinx/coroutines/flow/SharedFlow;",
         "decoder",
         "Lcom/bosch/obc/bes/commons/cvc/CvcDecoder;",
         "dongleAdded",
         "getDongleAdded",
         "dongleRemoved",
         "getDongleRemoved",
         "encoder",
         "Lcom/bosch/obc/bes/commons/cvc/CvcEncoder;",
         "expirationDate",
         "Lkotlinx/coroutines/flow/StateFlow;",
         "getExpirationDate",
         "()Lkotlinx/coroutines/flow/StateFlow;",
         "isAvailable",
         "role",
         "getRole",
         "serialNumber",
         "getSerialNumber",
         "serialToDongleCache",
         "",
         "",
         "Lcom/bosch/obc/bes/commons/cvc/model/Bes3Certificate;",
         "getSerialToDongleCache",
         "()Ljava/util/Map;",
         "decodeChain",
         "certificateChain",
         "",
         "doInit",
         "dongleFromCertificateChain",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "getCertificateChain",
         "sn",
         "getCertificateSerialNumber",
         "certificate",
         "getCreationDate",
         "getCurrentDongleCertificate",
         "getDongleCreationDate",
         "getDongleExpirationDate",
         "getDongleOwnerId",
         "getDonglePermissionList",
         "getDongleRoot",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/CertificateVerifier$KnownRoot;",
         "getDongleType",
         "getDongles",
         "getOwnerId",
         "getPermissionList",
         "getSerialNumber1",
         "getSingularDongle",
         "getUpdateableSm",
         "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule;",
         "handleUsbEvent",
         "e",
         "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;",
         "initDongles",
         "replaceDongleCacheEntry",
         "replaceDongleCacheEntry$eds_domain_hsm",
         "updateDataPoints",
         "validateCertificate",
         "Lcom/bosch/ebike/diagnostic/domain/crypto/ValidationResult;",
         "validateCurrentCertificateChain",
         "Companion",
         "eds-domain-hsm"
   }
)
public final class HsmServiceImpl extends AbstractService implements HsmService {
   @NotNull
   public static final HsmServiceImpl.Companion Companion = new HsmServiceImpl.Companion(null);
   @NotNull
   private final UsbControlService usb;
   @NotNull
   private final HsmDriverProvider<?, ?> driverProvider;
   @NotNull
   private final CertificateVerifier certificateVerifier;
   @NotNull
   private final SecurityModuleRegistry securityModuleRegistry;
   @NotNull
   private final CvcDecoder decoder;
   @NotNull
   private final CvcEncoder encoder;
   @NotNull
   private final Map<String, List<Bes3Certificate>> serialToDongleCache;
   @NotNull
   private final MutableStateFlow<Boolean> _isAvailable;
   @NotNull
   private final MutableStateFlow<Dongle> _role;
   @NotNull
   private final MutableStateFlow<String> _serialNumber;
   @NotNull
   private final MutableStateFlow<ZonedDateTime> _expirationDate;
   @NotNull
   private final MutableSharedFlow<Dongle> _dongleAdded;
   @NotNull
   private final MutableSharedFlow<Dongle> _dongleRemoved;
   @NotNull
   private final MutableSharedFlow<Unit> _clearDongles;
   private static final Logger LOGGER = LoggerFactory.getLogger(HsmServiceImpl.class);

   @Inject
   public HsmServiceImpl(
      @NotNull UsbControlService usb,
      @NotNull HsmDriverProvider<?, ?> driverProvider,
      @NotNull CertificateVerifier certificateVerifier,
      @NotNull SecurityModuleRegistry securityModuleRegistry
   ) {
      super(CollectionsKt.listOf(usb));
      Intrinsics.checkNotNullParameter(usb, "usb");
      Intrinsics.checkNotNullParameter(driverProvider, "driverProvider");
      Intrinsics.checkNotNullParameter(certificateVerifier, "certificateVerifier");
      Intrinsics.checkNotNullParameter(securityModuleRegistry, "securityModuleRegistry");
      this.usb = usb;
      this.driverProvider = driverProvider;
      this.certificateVerifier = certificateVerifier;
      this.securityModuleRegistry = securityModuleRegistry;
      this.decoder = new CvcDecoder();
      this.encoder = new CvcEncoder();
      this.serialToDongleCache = new LinkedHashMap<>();
      this._isAvailable = AbstractService.Companion.state(false);
      this._role = AbstractService.Companion.state();
      this._serialNumber = AbstractService.Companion.state();
      this._expirationDate = AbstractService.Companion.state();
      this._dongleAdded = AbstractService.Companion.event();
      this._dongleRemoved = AbstractService.Companion.event();
      this._clearDongles = AbstractService.Companion.event();
   }

   @NotNull
   public final Map<String, List<Bes3Certificate>> getSerialToDongleCache() {
      return this.serialToDongleCache;
   }

   @NotNull
   public final StateFlow<Boolean> isAvailable() {
      return FlowKt.asStateFlow(this._isAvailable);
   }

   @NotNull
   @Override
   public StateFlow<Dongle> getRole() {
      return FlowKt.asStateFlow(this._role);
   }

   @NotNull
   @Override
   public StateFlow<String> getSerialNumber() {
      return FlowKt.asStateFlow(this._serialNumber);
   }

   @NotNull
   @Override
   public StateFlow<ZonedDateTime> getExpirationDate() {
      return FlowKt.asStateFlow(this._expirationDate);
   }

   @NotNull
   @Override
   public SharedFlow<Dongle> getDongleAdded() {
      return FlowKt.asSharedFlow(this._dongleAdded);
   }

   @NotNull
   @Override
   public SharedFlow<Dongle> getDongleRemoved() {
      return FlowKt.asSharedFlow(this._dongleRemoved);
   }

   @NotNull
   @Override
   public SharedFlow<Unit> getClearDongles() {
      return FlowKt.asSharedFlow(this._clearDongles);
   }

   @Override
   protected void doInit() {
      this.securityModuleRegistry.addSecurityModuleModule(new HsmSecurityModuleModule(this, this.driverProvider, this.isAvailable(), 0, 8, null));
      FlowKt.launchIn(FlowKt.onEach(this.usb.getUsbEvent(), new HsmServiceImpl.doInit$1(this, null)), this.getScope());
      this.updateDataPoints();
      this.initDongles();
   }

   @NotNull
   @Override
   public Either<ErrorResult, Dongle> getDongleType() {
      Either dongleTypeResult = this.getSingularDongle().andThen(x$0 -> HsmServiceImpl.getDongleType$lambda$0(this, (String)x$0));
      Intrinsics.checkNotNullExpressionValue(dongleTypeResult, "getSingularDongle().andT\u2026ng -> getDongleType(sn) }");
      return dongleTypeResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, KnownRoot> getDongleRoot() {
      Either dongleRootResult = this.getSingularDongle().andThen(x$0 -> HsmServiceImpl.getDongleRoot$lambda$1(this, (String)x$0)).andThen(x$0 -> HsmServiceImpl.getDongleRoot$lambda$2(this, (List)x$0));
      Intrinsics.checkNotNullExpressionValue(dongleRootResult, "getSingularDongle()\n    \u2026certificateChain)\n      }");
      return dongleRootResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, ZonedDateTime> getDongleExpirationDate() {
      Either expirationDateResult = this.getCurrentDongleCertificate().mapRight(x$0 -> HsmServiceImpl.getDongleExpirationDate$lambda$3(this, (Bes3Certificate)x$0));
      Intrinsics.checkNotNullExpressionValue(expirationDateResult, "getCurrentDongleCertific\u2026onDate(certificate)\n    }");
      return expirationDateResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> getCertificateSerialNumber() {
      Either certificateSerialNumberResult = this.getCurrentDongleCertificate().mapRight(x$0 -> HsmServiceImpl.getCertificateSerialNumber$lambda$4(this, (Bes3Certificate)x$0));
      Intrinsics.checkNotNullExpressionValue(certificateSerialNumberResult, "getCurrentDongleCertific\u2026Number(certificate)\n    }");
      return certificateSerialNumberResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, ZonedDateTime> getDongleCreationDate() {
      Either creationDateResult = this.getCurrentDongleCertificate().mapRight(x$0 -> HsmServiceImpl.getDongleCreationDate$lambda$5(this, (Bes3Certificate)x$0));
      Intrinsics.checkNotNullExpressionValue(creationDateResult, "getCurrentDongleCertific\u2026onDate(certificate)\n    }");
      return creationDateResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, byte[]> getDonglePermissionList() {
      Either permissionListResult = this.getCurrentDongleCertificate().mapRight(x$0 -> HsmServiceImpl.getDonglePermissionList$lambda$6(this, (Bes3Certificate)x$0));
      Intrinsics.checkNotNullExpressionValue(permissionListResult, "getCurrentDongleCertific\u2026e) ?: byteArrayOf()\n    }");
      return permissionListResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, String> getDongleOwnerId() {
      Either ownerIdResult = this.getCurrentDongleCertificate().mapRight(x$0 -> HsmServiceImpl.getDongleOwnerId$lambda$7(this, (Bes3Certificate)x$0));
      Intrinsics.checkNotNullExpressionValue(ownerIdResult, "getCurrentDongleCertific\u2026wnerId(certificate)\n    }");
      return ownerIdResult;
   }

   private final String getOwnerId(Bes3Certificate certificate) {
      byte[] ownerId = certificate.getBody().getOwnerId();
      return new String(ownerId, Charsets.UTF_8);
   }

   @NotNull
   @Override
   public Either<ErrorResult, ValidationResult> validateCertificate() {
      AbstractService this_$iv = this;

      Either result;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         Either actualResult = Either.right(this.validateCurrentCertificateChain());
         Intrinsics.checkNotNullExpressionValue(actualResult, "right(actual())");
         result = actualResult;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         result = interruptedResult;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         result = exceptionResult;
      }

      return result;
   }

   @NotNull
   @Override
   public Either<ErrorResult, List<Dongle>> getDongles() {
      Either donglesResult = this.usb.getUsbSerialNumbers((short)4176, (short)48).andThen(x$0 -> HsmServiceImpl.getDongles$lambda$10(this, (Stream)x$0));
      Intrinsics.checkNotNullExpressionValue(donglesResult, "usb.getUsbSerialNumbers(\u2026istCollectDirect())\n    }");
      return donglesResult;
   }

   @NotNull
   @Override
   public Either<ErrorResult, UpdateableSecurityModule> getUpdateableSm() {
      Either updateableSmResult = this.getSingularDongle().andThen(x$0 -> HsmServiceImpl.getUpdateableSm$lambda$12(this, (String)x$0));
      Intrinsics.checkNotNullExpressionValue(updateableSmResult, "getSingularDongle().andT\u2026teSession))\n      }\n    }");
      return updateableSmResult;
   }

   @NotNull
   public final Either<ErrorResult, Unit> replaceDongleCacheEntry$eds_domain_hsm(@NotNull String sn, @NotNull List<Bes3Certificate> certificateChain) {
      Intrinsics.checkNotNullParameter(sn, "sn");
      Intrinsics.checkNotNullParameter(certificateChain, "certificateChain");
      AbstractService this_$iv = this;

      Either result;
      try {
         if (false) throw (InterruptedException)null; // Kotlin: ungeprüfte Ausnahme, kein Bytecode
         this.serialToDongleCache.replace(sn, certificateChain);
         this.updateDataPoints();
         Either rightResult = Either.right(Unit.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(actual())");
         result = rightResult;
      } catch (InterruptedException e$iv$iv) {
         Thread.currentThread().interrupt();
         String msg$iv$iv = "call was interrupted";
         AbstractService.Companion.getLOGGER().warn(msg$iv$iv, e$iv$iv);
         Either interruptedResult = Either.left(new Interrupted(msg$iv$iv));
         Intrinsics.checkNotNullExpressionValue(interruptedResult, "{\n    Thread.currentThre\u2026ult.Interrupted(msg))\n  }");
         result = interruptedResult;
      } catch (Throwable e$iv$iv) {
         AbstractService.Companion.getLOGGER().error("call threw {}", e$iv$iv.getClass().getSimpleName(), e$iv$iv);
         Either exceptionResult = Either.left(new ExceptionThrown(e$iv$iv));
         Intrinsics.checkNotNullExpressionValue(exceptionResult, "{\n    LOGGER.error(\"call\u2026t.ExceptionThrown(e))\n  }");
         result = exceptionResult;
      }

      return result;
   }

   @NotNull
   @Override
   public synchronized Either<ErrorResult, String> getSerialNumber1() {
      Either serialNumberResult = this.driverProvider.get(null).andThen(new HsmServiceImpl.sam$java_util_function_Function$0(HsmServiceImpl.getSerialNumber1$1.INSTANCE));
      Intrinsics.checkNotNullExpressionValue(serialNumberResult, "driverProvider.get(null)\u2026en d.deviceInfoSerial } }");
      return serialNumberResult;
   }

   private final synchronized ValidationResult validateCurrentCertificateChain() {
      Either chain = this.getSingularDongle().andThen(x$0 -> HsmServiceImpl.validateCurrentCertificateChain$lambda$15(this, (String)x$0));
      Either deviceCert = chain.mapRight(x$0 -> HsmServiceImpl.validateCurrentCertificateChain$lambda$16((List)x$0));
      Either validationResult = chain.andThen(x$0 -> HsmServiceImpl.validateCurrentCertificateChain$lambda$17(this, (List)x$0))
         .and(
            deviceCert.and(this.driverProvider.get(null).andThen(new HsmServiceImpl.sam$java_util_function_Function$0(HsmServiceImpl.validateCurrentCertificateChain$validationResult$2.INSTANCE)))
               .andThen(x$0 -> HsmServiceImpl.validateCurrentCertificateChain$lambda$20(this, (Pair)x$0))
         );
      ValidationResult result;
      if (validationResult.isRight()) {
         result = ValidationResult.VALID;
      } else {
         ErrorResult cause = (ErrorResult)validationResult.getLeft();
         if (cause instanceof InvalidationIssue) {
            result = ((InvalidationIssue)cause).getCause();
         } else {
            EitherUtils.log(LOGGER, cause);
            result = ValidationResult.INVALID;
         }
      }

      return result;
   }

   @Nullable
   public final byte[] getPermissionList(@NotNull Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      CertificateRolesAndPermissions rolesAndPermissions = certificate.getBody().getRolesAndPermissions();
      return rolesAndPermissions != null ? rolesAndPermissions.getPermissionList() : null;
   }

   private final ZonedDateTime getCreationDate(Bes3Certificate certificate) {
      LocalDate localDate = certificate.getBody().getCreationDay();
      ZonedDateTime creationDate = localDate.atStartOfDay(ZoneOffset.UTC);
      Intrinsics.checkNotNullExpressionValue(creationDate, "localDate.atStartOfDay(ZoneOffset.UTC)");
      return creationDate;
   }

   private final List<Bes3Certificate> decodeChain(byte[] certificateChain) {
      return this.decoder.decodeList(certificateChain);
   }

   private final byte[] getCertificateSerialNumber(Bes3Certificate certificate) {
      return certificate.getBody().getSerialNumber();
   }

   private final void handleUsbEvent(UsbEventData e) {
      if (e.getUsbDevice().getPid() == 48 && e.getUsbDevice().getVid() == 4176) {
         LOGGER.info("HSM connection state change: '{}'", e);
         Dongle dongleType = null;
         if (e.getEventType().getValue()) {
            String addedSerialNumber = e.getUsbDevice().getSerialNumber();
            Intrinsics.checkNotNullExpressionValue(addedSerialNumber, "e.usbDevice.serialNumber");
            dongleType = this.getDongleType(addedSerialNumber).orElse(null);
         } else {
            if (e.getUsbDevice().getSerialNumber() == null) {
               KotlinBruecke.BuildersKt_runBlocking$default(null, new HsmServiceImpl.handleUsbEvent$2(this, null), 1, null);
               return;
            }

            String removedSerialNumber = e.getUsbDevice().getSerialNumber();
            Intrinsics.checkNotNullExpressionValue(removedSerialNumber, "e.usbDevice.serialNumber");
            dongleType = this.getDongleType(removedSerialNumber).orElse(null);
            if (dongleType == null) {
               KotlinBruecke.BuildersKt_runBlocking$default(null, new HsmServiceImpl.handleUsbEvent$1(this, null), 1, null);
               return;
            }

            this.serialToDongleCache.remove(e.getUsbDevice().getSerialNumber());
         }

         if (dongleType != null) {
            if (e.getEventType().getValue()) {
               KotlinBruecke.BuildersKt_runBlocking$default(null, new HsmServiceImpl.handleUsbEvent$3(this, dongleType, null), 1, null);
            } else {
               KotlinBruecke.BuildersKt_runBlocking$default(null, new HsmServiceImpl.handleUsbEvent$4(this, dongleType, null), 1, null);
            }
         }

         this.updateDataPoints();
      }
   }

   private final Either<ErrorResult, String> getSingularDongle() {
      List dongles = this.usb
         .getUsbSerialNumbers((short)4176, (short)48)
         .observeLeft(EitherUtils.log(LOGGER, "Error getting serial numbers from USB"))
         .orElse(Stream.of())
         .toList();
      Either result;
      if (dongles.size() < 1) {
         result = Either.left(Hsm.Errors.NoDongle.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.left(Hsm.Errors.NoDongle)\n    }");
      } else if (dongles.size() > 1) {
         result = Either.left(Hsm.Errors.MultipleDongles.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(result, "{\n      Either.left(Hsm.\u2026rs.MultipleDongles)\n    }");
      } else {
         Either rightResult = Either.right(dongles.get(0));
         Intrinsics.checkNotNullExpressionValue(rightResult, "{\n      Either.right(dongles[0])\n    }");
         result = rightResult;
      }

      return result;
   }

   private final void updateDataPoints() {
      Either dongle = this.getSingularDongle();
      Dongle role = (Dongle)dongle.andThen(x$0 -> HsmServiceImpl.updateDataPoints$lambda$21(this, (String)x$0)).orElse(null);
      this._role.setValue(role);
      this._isAvailable.setValue(role != null);
      String serialNumber = this.getSerialNumber1().orElse(null);
      this._serialNumber.setValue(serialNumber);
      ZonedDateTime expirationDate = this.getCurrentDongleCertificate().mapRight(x$0 -> HsmServiceImpl.updateDataPoints$lambda$22(this, (Bes3Certificate)x$0)).orElse(null);
      this._expirationDate.setValue(expirationDate);
   }

   @NotNull
   @Override
   public Either<ErrorResult, Bes3Certificate> getCurrentDongleCertificate() {
      Either certificateResult = this.getSingularDongle()
         .andThen(x$0 -> HsmServiceImpl.getCurrentDongleCertificate$lambda$23(this, (String)x$0))
         .mapRight(x$0 -> HsmServiceImpl.getCurrentDongleCertificate$lambda$24((List)x$0));
      Intrinsics.checkNotNullExpressionValue(certificateResult, "getSingularDongle()\n    \u2026e> -> cvc[cvc.size - 1] }");
      return certificateResult;
   }

   private final void initDongles() {
      KotlinBruecke.BuildersKt_runBlocking$default(null, new HsmServiceImpl.initDongles$1(this, null), 1, null);
   }

   private final Either<ErrorResult, Dongle> getDongleType(String sn) {
      Either dongleTypeResult = this.getCertificateChain(sn).andThen(x$0 -> HsmServiceImpl.getDongleType$lambda$25(this, (List)x$0));
      Intrinsics.checkNotNullExpressionValue(dongleTypeResult, "getCertificateChain(sn).\u2026n(certificateChain)\n    }");
      return dongleTypeResult;
   }

   private final synchronized Either<ErrorResult, List<Bes3Certificate>> getCertificateChain(String sn) {
      List cachedResult = this.serialToDongleCache.get(sn);
      if (cachedResult != null) {
         Either rightResult = Either.right(cachedResult);
         Intrinsics.checkNotNullExpressionValue(rightResult, "right(cachedResult)");
         return rightResult;
      } else {
         Either liveResult = this.driverProvider
            .get(sn)
            .andThen(new HsmServiceImpl.sam$java_util_function_Function$0(HsmServiceImpl.getCertificateChain$liveResult$1.INSTANCE))
            .mapRight(x$0 -> HsmServiceImpl.getCertificateChain$lambda$27(this, (byte[])x$0));
         liveResult.handle(EitherUtils.log(LOGGER, "Error fetching certificate chain from HSM"), x$0 -> HsmServiceImpl.getCertificateChain$lambda$28(this, sn, (List)x$0));
         Intrinsics.checkNotNullExpressionValue(liveResult, "liveResult");
         return liveResult;
      }
   }

   private final Either<ErrorResult, Dongle> dongleFromCertificateChain(List<Bes3Certificate> certificateChain) {
      Bes3Certificate oemCertificate = (Bes3Certificate)certificateChain.get(certificateChain.size() - 1);
      byte[] ownerId = oemCertificate.getBody().getOwnerId();
      if (ownerId.length == 0) {
         Either noOwnerIdResult = Either.left(Hsm.Errors.InvalidCertificate.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(noOwnerIdResult, "left(Hsm.Errors.InvalidCertificate)");
         return noOwnerIdResult;
      } else {
         LOGGER.info("Certificate expires at: {}", ByteUtils.lazyString(() -> HsmServiceImpl.dongleFromCertificateChain$lambda$29(this, oemCertificate)));
         if (ownerId[0] == (byte)79) {
            Either oemResult = Either.right(Dongle.OEM);
            Intrinsics.checkNotNullExpressionValue(oemResult, "right(Dongle.OEM)");
            return oemResult;
         } else if (ownerId[0] == (byte)83) {
            Either spResult = Either.right(Dongle.SP);
            Intrinsics.checkNotNullExpressionValue(spResult, "right(Dongle.SP)");
            return spResult;
         } else {
            Either unknownRoleResult = Either.left(Hsm.Errors.InvalidCertificate.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(unknownRoleResult, "left(Hsm.Errors.InvalidCertificate)");
            return unknownRoleResult;
         }
      }
   }

   private final ZonedDateTime getExpirationDate(Bes3Certificate certificate) {
      LocalDate localDate = certificate.getBody().getExpirationDay();
      ZonedDateTime expirationDate = localDate.atStartOfDay(ZoneOffset.UTC);
      Intrinsics.checkNotNullExpressionValue(expirationDate, "localDate.atStartOfDay(ZoneOffset.UTC)");
      return expirationDate;
   }

   private static final Either getDongleType$lambda$0(HsmServiceImpl this$0, String sn) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(sn, "sn");
      return this$0.getDongleType(sn);
   }

   private static final Either getDongleRoot$lambda$1(HsmServiceImpl this$0, String sn) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(sn, "sn");
      return this$0.getCertificateChain(sn);
   }

   private static final Either getDongleRoot$lambda$2(HsmServiceImpl this$0, List certificateChain) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificateChain, "certificateChain");
      return this$0.certificateVerifier.validateCertificateChain(certificateChain);
   }

   private static final ZonedDateTime getDongleExpirationDate$lambda$3(HsmServiceImpl this$0, Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      return this$0.getExpirationDate(certificate);
   }

   private static final byte[] getCertificateSerialNumber$lambda$4(HsmServiceImpl this$0, Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      return this$0.getCertificateSerialNumber(certificate);
   }

   private static final ZonedDateTime getDongleCreationDate$lambda$5(HsmServiceImpl this$0, Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      return this$0.getCreationDate(certificate);
   }

   private static final byte[] getDonglePermissionList$lambda$6(HsmServiceImpl this$0, Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      byte[] permissionList = this$0.getPermissionList(certificate);
      if (permissionList == null) {
         permissionList = new byte[0];
      }

      return permissionList;
   }

   private static final String getDongleOwnerId$lambda$7(HsmServiceImpl this$0, Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      return this$0.getOwnerId(certificate);
   }

   private static final Either getDongles$lambda$10$lambda$9(HsmServiceImpl this$0, String sn) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(sn, "sn");
      return this$0.getDongleType(sn);
   }

   private static final Either getDongles$lambda$10(HsmServiceImpl this$0, Stream result) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(result, "result");
      return (Either)result.map(x$0 -> HsmServiceImpl.getDongles$lambda$10$lambda$9(this$0, (String)x$0)).collect(EitherUtils.listCollectDirect());
   }

   private static final UpdateableSecurityModule getUpdateableSm$lambda$12$lambda$11(Function1 $tmp0, Object p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (UpdateableSecurityModule)$tmp0.invoke(p0);
   }

   private static final Either getUpdateableSm$lambda$12(HsmServiceImpl this$0, String sn) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Either driverResult = this$0.driverProvider.get(sn);
      Function1 withUpdateSession = HsmServiceImpl.getUpdateableSm$1$1.INSTANCE;
      return driverResult.<Object>andThen(new HsmServiceImpl.sam$java_util_function_Function$0(withUpdateSession)).mapRight(new HsmServiceImpl.sam$java_util_function_Function$0(new HsmServiceImpl.getUpdateableSm$1$2(this$0, sn)));
   }

   private static final Either getSerialNumber1$lambda$14(Function1 $tmp0, Object p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (Either)$tmp0.invoke(p0);
   }

   private static final Either validateCurrentCertificateChain$lambda$15(HsmServiceImpl this$0, String sn) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(sn, "sn");
      return this$0.getCertificateChain(sn);
   }

   private static final Bes3Certificate validateCurrentCertificateChain$lambda$16(List c) {
      Intrinsics.checkNotNullExpressionValue(c, "c");
      return (Bes3Certificate)CollectionsKt.last(c);
   }

   private static final Either validateCurrentCertificateChain$lambda$17(HsmServiceImpl this$0, List certificateChain) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return this$0.certificateVerifier.validateCertificateChain(certificateChain);
   }

   private static final Either validateCurrentCertificateChain$lambda$18(Function1 $tmp0, Object p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (Either)$tmp0.invoke(p0);
   }

   private static final Either validateCurrentCertificateChain$lambda$20(HsmServiceImpl this$0, Pair certificateAndSession) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Bes3Certificate certificate = (Bes3Certificate)certificateAndSession.component1();
      HsmDriver.WithSession session = (HsmDriver.WithSession)certificateAndSession.component2();
      var resource = session;
      Throwable resourceThrowable = null;

      try {
         HsmDriver.WithSession it = resource;
         return this$0.certificateVerifier.validateCertificateAgainstDevice(certificate, session);
      } catch (Throwable caughtThrowable) {
         resourceThrowable = caughtThrowable;
         throw caughtThrowable;
      } finally {
         AutoCloseableKt.closeFinally(resource, resourceThrowable);
      }
   }

   private static final Either updateDataPoints$lambda$21(HsmServiceImpl this$0, String sn) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(sn, "sn");
      return this$0.getDongleType(sn);
   }

   private static final ZonedDateTime updateDataPoints$lambda$22(HsmServiceImpl this$0, Bes3Certificate certificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificate, "certificate");
      return this$0.getExpirationDate(certificate);
   }

   private static final Either getCurrentDongleCertificate$lambda$23(HsmServiceImpl this$0, String sn) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(sn, "sn");
      return this$0.getCertificateChain(sn);
   }

   private static final Bes3Certificate getCurrentDongleCertificate$lambda$24(List cvc) {
      Intrinsics.checkNotNullParameter(cvc, "cvc");
      return (Bes3Certificate)cvc.get(cvc.size() - 1);
   }

   private static final Either getDongleType$lambda$25(HsmServiceImpl this$0, List certificateChain) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificateChain, "certificateChain");
      return this$0.dongleFromCertificateChain(certificateChain);
   }

   private static final Either getCertificateChain$lambda$26(Function1 $tmp0, Object p0) {
      Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
      return (Either)$tmp0.invoke(p0);
   }

   private static final List getCertificateChain$lambda$27(HsmServiceImpl this$0, byte[] certificateChain) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter(certificateChain, "certificateChain");
      return this$0.decodeChain(certificateChain);
   }

   private static final void getCertificateChain$lambda$28(HsmServiceImpl this$0, String $sn, List it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($sn, "$sn");
      Map cache = this$0.serialToDongleCache;
      Intrinsics.checkNotNullExpressionValue(it, "it");
      cache.put($sn, it);
   }

   private static final String dongleFromCertificateChain$lambda$29(HsmServiceImpl this$0, Bes3Certificate $oemCertificate) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Intrinsics.checkNotNullParameter($oemCertificate, "$oemCertificate");
      return this$0.getExpirationDate($oemCertificate).toString();
   }

   public static final void access$handleUsbEvent(HsmServiceImpl $this, UsbEventData e) {
      $this.handleUsbEvent(e);
   }

   public static final MutableSharedFlow access$get_clearDongles$p(HsmServiceImpl $this) {
      return $this._clearDongles;
   }

   public static final MutableSharedFlow access$get_dongleAdded$p(HsmServiceImpl $this) {
      return $this._dongleAdded;
   }

   public static final MutableSharedFlow access$get_dongleRemoved$p(HsmServiceImpl $this) {
      return $this._dongleRemoved;
   }

   public static final CvcDecoder access$getDecoder$p(HsmServiceImpl $this) {
      return $this.decoder;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/domain/hsm/impl/HsmServiceImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-hsm"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @DebugMetadata(
      f = "HsmServiceImpl.kt",
      l = {},
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.impl.HsmServiceImpl$doInit$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@",
      d2 = {"<anonymous>", "", "it", "Lcom/bosch/ebike/diagnostic/base/domain/communication/usb/api/UsbEventData;"}
   )
   static final class doInit$1 extends SuspendLambda implements Function2<UsbEventData, Continuation<? super Unit>, Object> {
      int label;
      Object L$0;
      final HsmServiceImpl this$0;

      doInit$1(HsmServiceImpl $receiver, Continuation $completion) {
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
               UsbEventData it = (UsbEventData)this.L$0;
               HsmServiceImpl.access$handleUsbEvent(this.this$0, it);
               return Unit.INSTANCE;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         HsmServiceImpl.doInit$1 continuation = new HsmServiceImpl.doInit$1(this.this$0, $completion);
         continuation.L$0 = value;
         return (Continuation)continuation;
      }

      @Nullable
      public final Object invoke(@NotNull UsbEventData p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmServiceImpl.doInit$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u00012\u0016\u0010\u0005\u001a\u0012\u0012\u0002\b\u0003 \u0003*\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "",
            "driver",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
            "invoke"
      }
   )
   static final class getCertificateChain$liveResult$1
      extends Lambda<Either<ErrorResult, byte[]>>
      implements Function1<HsmDriver<?>, Either<ErrorResult, byte[]>> {
      public static final HsmServiceImpl.getCertificateChain$liveResult$1 INSTANCE = new HsmServiceImpl.getCertificateChain$liveResult$1();

      getCertificateChain$liveResult$1() {
         super(1);
      }

      public final Either<ErrorResult, byte[]> invoke(HsmDriver<?> driver) {
         var resource = driver;
         Throwable resourceThrowable = null;

         try {
            HsmDriver it = resource;
            return driver.withBaseSession().<byte[]>andThen(new HsmServiceImpl.sam$java_util_function_Function$0(HsmServiceImpl.getCertificateChain$liveResult$1.$1$1.INSTANCE));
         } catch (Throwable caughtThrowable) {
            resourceThrowable = caughtThrowable;
            throw caughtThrowable;
         } finally {
            AutoCloseableKt.closeFinally(resource, resourceThrowable);
         }
      }

      private static final Either invoke$lambda$1$lambda$0(Function1 $tmp0, Object p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return (Either<ErrorResult, byte[]>)$tmp0.invoke(p0);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u000126\u0010\u0005\u001a2 \u0003*\u0018\u0018\u00010\u0006R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\b0\b0\u00070\u0006R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\b0\b0\u0007H\n\u00a2\u0006\u0002\b\t",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "kotlin.jvm.PlatformType",
               "",
               "it",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Session;",
               "invoke"
         }
      )
      static final class $1$1
         extends Lambda<Either<ErrorResult, byte[]>>
         implements Function1<HsmDriver<? extends Session>.WithSession, Either<ErrorResult, byte[]>> {
         public static final HsmServiceImpl.getCertificateChain$liveResult$1.$1$1 INSTANCE = new HsmServiceImpl.getCertificateChain$liveResult$1.$1$1();

         $1$1() {
            super(1);
         }

         public final Either<ErrorResult, byte[]> invoke(HsmDriver<? extends Session>.WithSession it) {
            return it.getCertificateChain();
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001aB\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004 \u0003* \u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00010\u00012\u0016\u0010\u0005\u001a\u0012\u0012\u0002\b\u0003 \u0003*\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0006H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "",
            "d",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
            "invoke"
      }
   )
   static final class getSerialNumber1$1 extends Lambda<Either<ErrorResult, String>> implements Function1<HsmDriver<?>, Either<ErrorResult, String>> {
      public static final HsmServiceImpl.getSerialNumber1$1 INSTANCE = new HsmServiceImpl.getSerialNumber1$1();

      getSerialNumber1$1() {
         super(1);
      }

      public final Either<ErrorResult, String> invoke(HsmDriver<?> d) {
         var resource = d;
         Throwable resourceThrowable = null;

         try {
            HsmDriver it = resource;
            return d.getDeviceInfoSerial();
         } catch (Throwable caughtThrowable) {
            resourceThrowable = caughtThrowable;
            throw caughtThrowable;
         } finally {
            AutoCloseableKt.closeFinally(resource, resourceThrowable);
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0096\u0001\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u00126\b\u0001\u00122 \u0003*\u0018\u0018\u00010\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u00050\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u0005 \u0003*J\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u00126\b\u0001\u00122 \u0003*\u0018\u0018\u00010\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u00050\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u0005\u0018\u00010\u00010\u00012\u0016\u0010\u0007\u001a\u0012\u0012\u0002\b\u0003 \u0003*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Session;",
            "it",
            "invoke"
      }
   )
   static final class getUpdateableSm$1$1
      extends Lambda<Either<ErrorResult, ? extends HsmDriver<? extends Session>.WithSession>>
      implements Function1<HsmDriver<?>, Either<ErrorResult, ? extends HsmDriver<? extends Session>.WithSession>> {
      public static final HsmServiceImpl.getUpdateableSm$1$1 INSTANCE = new HsmServiceImpl.getUpdateableSm$1$1();

      getUpdateableSm$1$1() {
         super(1);
      }

      public final Either<ErrorResult, ? extends HsmDriver<? extends Session>.WithSession> invoke(HsmDriver<?> it) {
         return it.withUpdateSession();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u000126\u0010\u0003\u001a2 \u0002*\u0018\u0018\u00010\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00060\u00060\u00050\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0002*\u0004\u0018\u00010\u00060\u00060\u0005H\n\u00a2\u0006\u0002\b\u0007",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/domain/securitymodule/api/UpdateableSecurityModule;",
            "kotlin.jvm.PlatformType",
            "updateSession",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Session;",
            "invoke"
      }
   )
   static final class getUpdateableSm$1$2
      extends Lambda<UpdateableSecurityModule>
      implements Function1<HsmDriver<? extends Session>.WithSession, UpdateableSecurityModule> {
      final HsmServiceImpl this$0;
      final String $sn;

      getUpdateableSm$1$2(HsmServiceImpl $receiver, String $sn) {
         super(1);
         this.this$0 = $receiver;
         this.$sn = $sn;
      }

      public final UpdateableSecurityModule invoke(HsmDriver<? extends Session>.WithSession updateSession) {
         HsmServiceImpl creator = this.this$0;
         CvcDecoder decoder = HsmServiceImpl.access$getDecoder$p(this.this$0);
         String serialNumber = this.$sn;
         Intrinsics.checkNotNullExpressionValue(this.$sn, "sn");
         Intrinsics.checkNotNullExpressionValue(updateSession, "updateSession");
         return new HsmUpdateableSecurityModule(creator, decoder, serialNumber, updateSession);
      }
   }

   @DebugMetadata(
      f = "HsmServiceImpl.kt",
      l = 231,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.impl.HsmServiceImpl$handleUsbEvent$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleUsbEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final HsmServiceImpl this$0;

      handleUsbEvent$1(HsmServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow clearDongles = HsmServiceImpl.access$get_clearDongles$p(this.this$0);
               Unit event = Unit.INSTANCE;
               Continuation continuation = this;
               this.label = 1;
               if (clearDongles.emit(event, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new HsmServiceImpl.handleUsbEvent$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmServiceImpl.handleUsbEvent$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "HsmServiceImpl.kt",
      l = 236,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.impl.HsmServiceImpl$handleUsbEvent$2"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleUsbEvent$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final HsmServiceImpl this$0;

      handleUsbEvent$2(HsmServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow clearDongles = HsmServiceImpl.access$get_clearDongles$p(this.this$0);
               Unit event = Unit.INSTANCE;
               Continuation continuation = this;
               this.label = 1;
               if (clearDongles.emit(event, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new HsmServiceImpl.handleUsbEvent$2(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmServiceImpl.handleUsbEvent$2)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "HsmServiceImpl.kt",
      l = 241,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.impl.HsmServiceImpl$handleUsbEvent$3"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleUsbEvent$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final HsmServiceImpl this$0;
      final Dongle $dongleType;

      handleUsbEvent$3(HsmServiceImpl $receiver, Dongle $dongleType, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$dongleType = $dongleType;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow dongleAdded = HsmServiceImpl.access$get_dongleAdded$p(this.this$0);
               Dongle dongle = this.$dongleType;
               Continuation continuation = this;
               this.label = 1;
               if (dongleAdded.emit(dongle, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new HsmServiceImpl.handleUsbEvent$3(this.this$0, this.$dongleType, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmServiceImpl.handleUsbEvent$3)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "HsmServiceImpl.kt",
      l = 243,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.impl.HsmServiceImpl$handleUsbEvent$4"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class handleUsbEvent$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final HsmServiceImpl this$0;
      final Dongle $dongleType;

      handleUsbEvent$4(HsmServiceImpl $receiver, Dongle $dongleType, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
         this.$dongleType = $dongleType;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow dongleRemoved = HsmServiceImpl.access$get_dongleRemoved$p(this.this$0);
               Dongle dongle = this.$dongleType;
               Continuation continuation = this;
               this.label = 1;
               if (dongleRemoved.emit(dongle, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new HsmServiceImpl.handleUsbEvent$4(this.this$0, this.$dongleType, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmServiceImpl.handleUsbEvent$4)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @DebugMetadata(
      f = "HsmServiceImpl.kt",
      l = 283,
      i = {},
      s = {},
      n = {},
      m = "invokeSuspend",
      c = "com.bosch.ebike.diagnostic.domain.hsm.impl.HsmServiceImpl$initDongles$1"
   )
   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@",
      d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}
   )
   static final class initDongles$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
      int label;
      final HsmServiceImpl this$0;

      initDongles$1(HsmServiceImpl $receiver, Continuation $completion) {
         super(2, $completion);
         this.this$0 = $receiver;
      }

      @Nullable
      @Override
      public final Object invokeSuspend(@NotNull Object $result) {
         Object suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         switch (this.label) {
            case 0:
               ResultKt.throwOnFailure($result);
               MutableSharedFlow clearDongles = HsmServiceImpl.access$get_clearDongles$p(this.this$0);
               Unit event = Unit.INSTANCE;
               Continuation continuation = this;
               this.label = 1;
               if (clearDongles.emit(event, continuation) == suspended) {
                  return suspended;
               }
               break;
            case 1:
               ResultKt.throwOnFailure($result);
               break;
            default:
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         return Unit.INSTANCE;
      }

      @NotNull
      @Override
      public final Continuation<Unit> create(@Nullable Object value, @NotNull Continuation<?> $completion) {
         return (Continuation)new HsmServiceImpl.initDongles$1(this.this$0, $completion);
      }

      @Nullable
      public final Object invoke(@NotNull CoroutineScope p1, @Nullable Continuation<? super Unit> p2) {
         return ((HsmServiceImpl.initDongles$1)(Object)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0092\u0001\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u00124\u00122 \u0003*\u0018\u0018\u00010\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u00050\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u0005 \u0003*H\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u00124\u00122 \u0003*\u0018\u0018\u00010\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u00050\u0004R\u0012\u0012\u000e\b\u0001\u0012\n \u0003*\u0004\u0018\u00010\u00060\u00060\u0005\u0018\u00010\u00010\u00012\u0016\u0010\u0007\u001a\u0012\u0012\u0002\b\u0003 \u0003*\b\u0012\u0002\b\u0003\u0018\u00010\u00050\u0005H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
            "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
            "kotlin.jvm.PlatformType",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
            "Lcom/bosch/ebike/diagnostic/domain/hsm/Session;",
            "it",
            "invoke"
      }
   )
   static final class validateCurrentCertificateChain$validationResult$2
      extends Lambda<Either<ErrorResult, HsmDriver<? extends Session>.WithSession>>
      implements Function1<HsmDriver<?>, Either<ErrorResult, HsmDriver<? extends Session>.WithSession>> {
      public static final HsmServiceImpl.validateCurrentCertificateChain$validationResult$2 INSTANCE = new HsmServiceImpl.validateCurrentCertificateChain$validationResult$2();

      validateCurrentCertificateChain$validationResult$2() {
         super(1);
      }

      public final Either<ErrorResult, HsmDriver<? extends Session>.WithSession> invoke(HsmDriver<?> it) {
         return it.withBaseSession().<HsmDriver<? extends Session>.WithSession>mapRight(new HsmServiceImpl.sam$java_util_function_Function$0(HsmServiceImpl.validateCurrentCertificateChain$validationResult$2.$1.INSTANCE));
      }

      private static final HsmDriver.WithSession invoke$lambda$0(Function1 $tmp0, Object p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return (HsmDriver.WithSession)$tmp0.invoke(p0);
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a2 \u0004*\u0018\u0018\u00010\u0001R\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00020\u0001R\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u000226\u0010\u0005\u001a2 \u0004*\u0018\u0018\u00010\u0001R\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u00020\u0001R\u0012\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u00030\u0002H\n\u00a2\u0006\u0002\b\u0006",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver$WithSession;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/HsmDriver;",
               "Lcom/bosch/ebike/diagnostic/domain/hsm/Session;",
               "kotlin.jvm.PlatformType",
               "it",
               "invoke"
         }
      )
      static final class $1
         extends Lambda<HsmDriver<? extends Session>.WithSession>
         implements Function1<HsmDriver<? extends Session>.WithSession, HsmDriver<? extends Session>.WithSession> {
         public static final HsmServiceImpl.validateCurrentCertificateChain$validationResult$2.$1 INSTANCE = new HsmServiceImpl.validateCurrentCertificateChain$validationResult$2.$1();

         $1() {
            super(1);
         }

         public final HsmDriver<? extends Session>.WithSession invoke(HsmDriver<? extends Session>.WithSession it) {
            return it;
         }
      }
   }

   // REKONSTRUIERT aus Bytecode (Kotlin-SAM-Adapter, von Vineflower ausgelassen)
   static final class sam$java_util_function_Function$0 implements java.util.function.Function {
      private final kotlin.jvm.functions.Function1 function;

      sam$java_util_function_Function$0(kotlin.jvm.functions.Function1 function) {
         this.function = function;
      }

      @Override
      public final Object apply(Object p0) {
         return this.function.invoke(p0);
      }
   }
}
