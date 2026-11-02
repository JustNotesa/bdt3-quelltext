package com.bosch.ebike.diagnostic.service.bes2.container.cff.impl.data;

import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.service.bes2.cff.basvariant.BasVariantInfo;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff2.ComponentCompatibilityType;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff2.DataType;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff2.DuParameterReplyType;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff2.Ebike;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff2.ExecutableReplyType;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff2.ParameterReplyType;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff2.ReplyType;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffApplicationInfo;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffFirmwareInfo;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CryptoInfo;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2ComponentType;
import com.bosch.ebike.diagnostic.service.bes2.data.Bes2DuProductLine;
import com.vdurmont.semver4j.Semver;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinbruecke.KotlinBruecke;
import org.apache.commons.codec.binary.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0016J\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/Cff2Container;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbstractCffContainer;",
         "zipFileHelper",
         "Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;",
         "filePath",
         "Ljava/nio/file/Path;",
         "repr",
         "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/Ebike;",
         "absVariantInfo",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbsMetaInfo;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/cff/basvariant/BasVariantInfo;",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;Ljava/nio/file/Path;Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/Ebike;Ljava/util/Map;)V",
         "getAllApplicationData",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffApplicationInfo;",
         "getAllFirmwareData",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffFirmwareInfo;",
         "getAllFlashDriverData",
         "toBinaryInfo",
         "it",
         "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;",
         "toSemver",
         "Lcom/vdurmont/semver4j/Semver;",
         "value",
         "",
         "Companion",
         "eds-domain-bes2-cff"
   }
)
public final class Cff2Container extends AbstractCffContainer {
   @NotNull
   public static final Cff2Container.Companion Companion = new Cff2Container.Companion(null);
   @NotNull
   private final Ebike repr;
   @NotNull
   private final Map<AbsMetaInfo, BasVariantInfo> absVariantInfo;
   private static final Logger LOGGER = LoggerFactory.getLogger(Cff2Container.class);
   @NotNull
   private static final String swTypeFlashDriver = "flash-drv";
   @NotNull
   private static final String swTypeFirmware = "app";

   public Cff2Container(
      @NotNull ZipFileHelper zipFileHelper, @NotNull Path filePath, @NotNull Ebike repr, @NotNull Map<AbsMetaInfo, ? extends BasVariantInfo> absVariantInfo
   ) {
      super(zipFileHelper, filePath);
      Intrinsics.checkNotNullParameter(zipFileHelper, "zipFileHelper");
      Intrinsics.checkNotNullParameter(filePath, "filePath");
      Intrinsics.checkNotNullParameter(repr, "repr");
      Intrinsics.checkNotNullParameter(absVariantInfo, "absVariantInfo");
      this.repr = repr;
      this.absVariantInfo = (Map<AbsMetaInfo, BasVariantInfo>)(Map)absVariantInfo;
   }

   @NotNull
   @Override
   public List<CffFirmwareInfo> getAllFirmwareData() {
      List ebikeDataOrReplyOrRequest = this.repr.getEbikeDataOrReplyOrRequest();
      Intrinsics.checkNotNullExpressionValue(ebikeDataOrReplyOrRequest, "repr.ebikeDataOrReplyOrRequest");
      Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(ebikeDataOrReplyOrRequest);
      Sequence replySequence = SequencesKt.filter($this$filterIsInstance$iv, Cff2Container$getAllFirmwareData$$inlined$filterIsInstance$1.INSTANCE);
      Intrinsics.checkNotNull(
         replySequence, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      return SequencesKt.toList(
         SequencesKt.map(
            SequencesKt.filter(SequencesKt.flatMapIterable(replySequence, Cff2Container.getAllFirmwareData$1.INSTANCE), Cff2Container.getAllFirmwareData$2.INSTANCE),
            new Cff2Container.getAllFirmwareData$3(this)
         )
      );
   }

   @NotNull
   @Override
   public List<CffFirmwareInfo> getAllFlashDriverData() {
      List ebikeDataOrReplyOrRequest = this.repr.getEbikeDataOrReplyOrRequest();
      Intrinsics.checkNotNullExpressionValue(ebikeDataOrReplyOrRequest, "repr.ebikeDataOrReplyOrRequest");
      Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(ebikeDataOrReplyOrRequest);
      Sequence replySequence = SequencesKt.filter($this$filterIsInstance$iv, Cff2Container$getAllFlashDriverData$$inlined$filterIsInstance$1.INSTANCE);
      Intrinsics.checkNotNull(
         replySequence, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      return SequencesKt.toList(
         SequencesKt.map(
            SequencesKt.filter(
               SequencesKt.flatMapIterable(replySequence, Cff2Container.getAllFlashDriverData$1.INSTANCE), Cff2Container.getAllFlashDriverData$2.INSTANCE
            ),
            new Cff2Container.getAllFlashDriverData$3(this)
         )
      );
   }

   @NotNull
   @Override
   public List<CffApplicationInfo> getAllApplicationData() {
      List ebikeDataOrReplyOrRequest = this.repr.getEbikeDataOrReplyOrRequest();
      Intrinsics.checkNotNullExpressionValue(ebikeDataOrReplyOrRequest, "repr.ebikeDataOrReplyOrRequest");
      Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(ebikeDataOrReplyOrRequest);
      Sequence replySequence = SequencesKt.filter($this$filterIsInstance$iv, Cff2Container$getAllApplicationData$$inlined$filterIsInstance$1.INSTANCE);
      Intrinsics.checkNotNull(
         replySequence, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      return SequencesKt.toList(
         SequencesKt.map(SequencesKt.flatMapIterable(replySequence, Cff2Container.getAllApplicationData$1.INSTANCE), new Cff2Container.getAllApplicationData$2(this))
      );
   }

   private final CffFirmwareInfo toBinaryInfo(ExecutableReplyType it) {
      String dataValue = it.getData().getValue();
      Intrinsics.checkNotNullExpressionValue(dataValue, "it.data.value");
      Semver minRequiredVersion = this.toSemver(it.getSwMinRequiredVersion());
      Semver swVersion = this.toSemver(it.getSwVersion());
      Cff2Container.Companion companion = Companion;
      String crc32 = it.getData().getCrc32();
      Intrinsics.checkNotNullExpressionValue(crc32, "it.data.crc32");
      int crc32Checksum = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(companion, crc32, 4)).getInt());
      Boolean fblEncryption = it.getData().isFblEncryption();
      Intrinsics.checkNotNullExpressionValue(fblEncryption, "it.data.isFblEncryption");
      boolean isFblEncryption = fblEncryption;
      CharSequence fblBlockSizes = it.getData().getFblBlockSizes();
      Intrinsics.checkNotNullExpressionValue(fblBlockSizes, "it.data.fblBlockSizes");
      fblBlockSizes = fblBlockSizes;
      String[] $this$filter$iv = new String[]{","};
      Iterable blockSizesParts = KotlinBruecke.StringsKt_split$default(fblBlockSizes, $this$filter$iv, false, 0, 6, null);
      boolean encryptedValue = isFblEncryption;
      int checksumValue = crc32Checksum;
      Semver swVersionValue = swVersion;
      Semver minRequiredVersionValue = minRequiredVersion;
      String fileNameValue = dataValue;
      Iterable $this$filterTo$iv$iv = blockSizesParts;
      var destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         String itx = (String)element$iv$iv;
         if (itx.length() > 0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List blockSizesValue = (List)destination$iv$iv;
      Iterable nonEmptyBlockSizes = blockSizesValue;
      encryptedValue = encryptedValue;
      checksumValue = checksumValue;
      swVersionValue = swVersionValue;
      minRequiredVersionValue = minRequiredVersionValue;
      fileNameValue = fileNameValue;
      $this$filterTo$iv$iv = nonEmptyBlockSizes;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(nonEmptyBlockSizes, 10));

      for (Object item$iv$iv : $this$filterTo$iv$iv) {
         String blockSizeHex = (String)item$iv$iv;
         blockSizesValue = destination$iv$iv;
         blockSizesValue.add(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(Companion, blockSizeHex, 4)).getInt());
      }

      int checksumFromBlock;
      boolean encryptedFromBlock;
      List blockSizesFromBlock;
      byte[] fblSignature;
      String keyId;
      byte[] keyIv;
      label73: {
         blockSizesValue = (List)destination$iv$iv;
         dataValue = fileNameValue;
         minRequiredVersion = minRequiredVersionValue;
         swVersion = swVersionValue;
         checksumFromBlock = checksumValue;
         encryptedFromBlock = encryptedValue;
         blockSizesFromBlock = blockSizesValue;
         keyId = it.getData().getKeyId();
         Intrinsics.checkNotNullExpressionValue(keyId, "it.data.keyId");
         keyIv = it.getData().getKeyIv();
         Intrinsics.checkNotNullExpressionValue(keyIv, "it.data.keyIv");
         String fblSignatureValue = it.getData().getFblSignatureValue();
         if (fblSignatureValue != null) {
            CharSequence fblSignatureText = fblSignatureValue;
            String[] signatureSeparators = new String[]{","};
            List fblSignatureParts = KotlinBruecke.StringsKt_split$default(fblSignatureText, signatureSeparators, false, 0, 6, null);
            if (fblSignatureParts != null) {
               Iterable signaturePartsIterable = fblSignatureParts;
               byte[] signatureKeyIv = keyIv;
               String signatureKeyId = keyId;
               blockSizesValue = blockSizesValue;
               encryptedValue = encryptedValue;
               checksumValue = checksumValue;
               swVersionValue = swVersionValue;
               minRequiredVersionValue = minRequiredVersionValue;
               fileNameValue = fileNameValue;
               Iterable signaturePartsToFilter = signaturePartsIterable;
               var destination$iv$ivx = new ArrayList();

               for (Object element$iv$iv : signaturePartsToFilter) {
                  String itx = (String)element$iv$iv;
                  if (itx.length() > 0) {
                     destination$iv$ivx.add(element$iv$iv);
                  }
               }

               Collection signatureBytes = (List)destination$iv$ivx;
               Iterable nonEmptySignatureParts = signatureBytes;
               signatureKeyIv = signatureKeyIv;
               signatureKeyId = signatureKeyId;
               blockSizesValue = blockSizesValue;
               encryptedValue = encryptedValue;
               checksumValue = checksumValue;
               swVersionValue = swVersionValue;
               minRequiredVersionValue = minRequiredVersionValue;
               fileNameValue = fileNameValue;
               Iterable signaturePartsToDecode = nonEmptySignatureParts;
               var destination$iv$ivxx = new ArrayList(CollectionsKt.collectionSizeOrDefault(nonEmptySignatureParts, 10));

               for (Object item$iv$iv : signaturePartsToDecode) {
                  String signatureHex = (String)item$iv$iv;
                  signatureBytes = destination$iv$ivxx;
                  signatureBytes.add(Cff2Container.Companion.access$decodeHex(Companion, signatureHex, 1)[0]);
               }

               signatureBytes = (List)destination$iv$ivxx;
               dataValue = fileNameValue;
               minRequiredVersion = minRequiredVersionValue;
               swVersion = swVersionValue;
               checksumFromBlock = checksumValue;
               encryptedFromBlock = encryptedValue;
               blockSizesFromBlock = blockSizesValue;
               keyId = signatureKeyId;
               keyIv = signatureKeyIv;
               fblSignature = CollectionsKt.toByteArray(signatureBytes);
               break label73;
            }
         }

         fblSignature = null;
      }

      byte[] cryptoFblSignature = fblSignature;
      byte[] cryptoKeyIv = keyIv;
      String cryptoKeyId = keyId;
      CryptoInfo cryptoInfo = new CryptoInfo(cryptoKeyId, cryptoKeyIv, cryptoFblSignature);
      List componentCompatibility = it.getComponentCompatibility();
      Intrinsics.checkNotNullExpressionValue(componentCompatibility, "it.componentCompatibility");
      Iterable componentCompatibilitySource = componentCompatibility;
      CryptoInfo cryptoInfoValue = cryptoInfo;
      blockSizesValue = blockSizesFromBlock;
      encryptedValue = encryptedFromBlock;
      checksumValue = checksumFromBlock;
      swVersionValue = swVersion;
      minRequiredVersionValue = minRequiredVersion;
      fileNameValue = dataValue;
      $this$filterTo$iv$iv = componentCompatibilitySource;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(componentCompatibilitySource, 10));

      for (Object item$iv$iv : $this$filterTo$iv$iv) {
         ComponentCompatibilityType compatibility = (ComponentCompatibilityType)item$iv$iv;
         Collection mappedComponentTypes = destination$iv$iv;
         String hwType = compatibility.getHwType();
         Intrinsics.checkNotNullExpressionValue(hwType, "c.hwType");
         mappedComponentTypes.add(this.toComponentType(hwType));
      }

      List componentTypes = (List)destination$iv$iv;
      Iterable componentTypesSource = componentTypes;
      cryptoInfoValue = cryptoInfoValue;
      blockSizesValue = blockSizesValue;
      encryptedValue = encryptedValue;
      checksumValue = checksumValue;
      swVersionValue = swVersionValue;
      minRequiredVersionValue = minRequiredVersionValue;
      fileNameValue = fileNameValue;
      $this$filterTo$iv$iv = componentTypesSource;
      destination$iv$iv = new ArrayList();

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         Bes2ComponentType t = (Bes2ComponentType)element$iv$iv;
         if (t != Bes2ComponentType.COMP_UNSPECIFIED) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      componentTypes = (List)destination$iv$iv;
      Object defaultConstructorMarker = null;
      List compatibilities = componentTypes;
      CryptoInfo firmwareCryptoInfo = cryptoInfoValue;
      List blockSizes = blockSizesValue;
      boolean isEncrypted = encryptedValue;
      int checksum = checksumValue;
      Semver softwareVersion = swVersionValue;
      Semver minimumRequiredSoftwareVersion = minRequiredVersionValue;
      String fileName = fileNameValue;
      return new CffFirmwareInfo(fileName, minimumRequiredSoftwareVersion, softwareVersion, checksum, isEncrypted, blockSizes, firmwareCryptoInfo, compatibilities, (DefaultConstructorMarker)defaultConstructorMarker);
   }

   private final Semver toSemver(String value) {
      return (value == null ? true : Intrinsics.areEqual(value, "-")) ? new Semver("0.0.0.0") : new Semver(value);
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   public static final String access$getSwTypeFirmware$cp() {
      return swTypeFirmware;
   }

   public static final CffFirmwareInfo access$toBinaryInfo(Cff2Container $this, ExecutableReplyType it) {
      return $this.toBinaryInfo(it);
   }

   public static final String access$getSwTypeFlashDriver$cp() {
      return swTypeFlashDriver;
   }

   public static final Semver access$toSemver(Cff2Container $this, String value) {
      return $this.toSemver(value);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rJ\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0007H\u0002J\u0014\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/Cff2Container$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "swTypeFirmware",
            "",
            "swTypeFlashDriver",
            "getAbsIds",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbsMetaInfo;",
            "repr",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/Ebike;",
            "decodeBase64",
            "",
            "decodeHex",
            "len",
            "",
            "eds-domain-bes2-cff"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final List<AbsMetaInfo> getAbsIds(@NotNull Ebike repr) {
         Intrinsics.checkNotNullParameter(repr, "repr");
         List ebikeDataOrReplyOrRequest = repr.getEbikeDataOrReplyOrRequest();
         Intrinsics.checkNotNullExpressionValue(ebikeDataOrReplyOrRequest, "repr.ebikeDataOrReplyOrRequest");
         Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(ebikeDataOrReplyOrRequest);
         Sequence replySequence = SequencesKt.filter($this$filterIsInstance$iv, Cff2Container$Companion$getAbsIds$$inlined$filterIsInstance$1.INSTANCE);
         Intrinsics.checkNotNull(
            replySequence, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
         );
         return SequencesKt.toList(
            SequencesKt.mapNotNull(
               SequencesKt.map(
                  SequencesKt.filter(
                     SequencesKt.flatMapIterable(replySequence, getAbsIds$1.INSTANCE), getAbsIds$2.INSTANCE
                  ),
                  getAbsIds$3.INSTANCE
               ),
               getAbsIds$4.INSTANCE
            )
         );
      }

      private final byte[] decodeBase64(String $this$decodeBase64) {
         byte[] decodedBytes = Base64.getDecoder().decode($this$decodeBase64);
         Intrinsics.checkNotNullExpressionValue(decodedBytes, "getDecoder().decode(this)");
         return decodedBytes;
      }

      @SuppressWarnings("unchecked")
      private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
         throw (E)e;
      }

      private final byte[] decodeHex(String $this$decodeHex, int len) {
         String hexWithoutPrefix = $this$decodeHex.substring(2);
         Intrinsics.checkNotNullExpressionValue(hexWithoutPrefix, "this as java.lang.String).substring(startIndex)");
         byte[] decodedBytes;
         try {
            decodedBytes = Hex.decodeHex(StringsKt.padStart(hexWithoutPrefix, 2 * len, '0'));
         } catch (org.apache.commons.codec.DecoderException $e) {
            // Kotlin: geprüfte Ausnahme unverändert weiterwerfen
            throw Cff2Container.Companion.<RuntimeException>sneakyThrow($e);
         }
         Intrinsics.checkNotNullExpressionValue(decodedBytes, "decodeHex(substring(2).padStart(2 * len, '0'))");
         return decodedBytes;
      }

      public static final byte[] access$decodeHex(Cff2Container.Companion $this, String $receiver, int len) {
         return $this.decodeHex($receiver, len);
      }

      public static final byte[] access$decodeBase64(Cff2Container.Companion $this, String $receiver) {
         return $this.decodeBase64($receiver);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u001c\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u00012\u000b\u0010\u0005\u001a\u00070\u0006\u00a2\u0006\u0002\b\u0007H\n\u00a2\u0006\u0002\b\b",
         d2 = {
               "<anonymous>",
               "",
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ParameterReplyType;",
               "kotlin.jvm.PlatformType",
               "",
               "it",
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ReplyType;",
               "Lkotlin/internal/NoInfer;",
               "invoke"
         }
      )
      static final class getAbsIds$1 extends Lambda<List<ParameterReplyType>> implements Function1<ReplyType, List<ParameterReplyType>> {
         public static final Cff2Container.Companion.getAbsIds$1 INSTANCE = new Cff2Container.Companion.getAbsIds$1();

         getAbsIds$1() {
            super(1);
         }

         public final List<ParameterReplyType> invoke(@NotNull ReplyType it) {
            Intrinsics.checkNotNullParameter(it, "it");
            List parameterReplies = it.getParameterReply();
            Intrinsics.checkNotNullExpressionValue(parameterReplies, "it.parameterReply");
            return parameterReplies;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
         d2 = {
               "<anonymous>",
               "",
               "it",
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ParameterReplyType;",
               "kotlin.jvm.PlatformType",
               "invoke",
               "(Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ParameterReplyType;)Ljava/lang/Boolean;"
         }
      )
      static final class getAbsIds$2 extends Lambda<Boolean> implements Function1<ParameterReplyType, Boolean> {
         public static final Cff2Container.Companion.getAbsIds$2 INSTANCE = new Cff2Container.Companion.getAbsIds$2();

         getAbsIds$2() {
            super(1);
         }

         @NotNull
         public final Boolean invoke(ParameterReplyType it) {
            return Intrinsics.areEqual(it.getParVariant(), "BAS_STANDARD_VARIANT_INFO");
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u001e\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00040\u00040\u00012\u000e\u0010\u0005\u001a\n \u0003*\u0004\u0018\u00010\u00060\u0006H\n\u00a2\u0006\u0002\b\u0007",
         d2 = {
               "<anonymous>",
               "Lkotlin/Pair;",
               "",
               "kotlin.jvm.PlatformType",
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/DataType;",
               "it",
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ParameterReplyType;",
               "invoke"
         }
      )
      static final class getAbsIds$3
         extends Lambda<Pair<? extends String, ? extends DataType>>
         implements Function1<ParameterReplyType, Pair<? extends String, ? extends DataType>> {
         public static final Cff2Container.Companion.getAbsIds$3 INSTANCE = new Cff2Container.Companion.getAbsIds$3();

         getAbsIds$3() {
            super(1);
         }

         @NotNull
         public final Pair<String, DataType> invoke(ParameterReplyType it) {
            return TuplesKt.to(it.getParId(), it.getData());
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\"\u0010\u0002\u001a\u001e\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00060\u00060\u0003H\n\u00a2\u0006\u0002\b\u0007",
         d2 = {
               "<anonymous>",
               "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbsMetaInfo;",
               "<name for destructuring parameter 0>",
               "Lkotlin/Pair;",
               "",
               "kotlin.jvm.PlatformType",
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/DataType;",
               "invoke"
         }
      )
      static final class getAbsIds$4 extends Lambda<AbsMetaInfo> implements Function1<Pair<? extends String, ? extends DataType>, AbsMetaInfo> {
         public static final Cff2Container.Companion.getAbsIds$4 INSTANCE = new Cff2Container.Companion.getAbsIds$4();

         getAbsIds$4() {
            super(1);
         }

         @Nullable
         public final AbsMetaInfo invoke(@NotNull Pair<? extends String, ? extends DataType> parIdAndData) {
            Intrinsics.checkNotNullParameter(parIdAndData, "<name for destructuring parameter 0>");
            String parId = (String)parIdAndData.component1();
            DataType it = (DataType)parIdAndData.component2();

            AbsMetaInfo absMetaInfo;
            try {
               String value = it.getValue();
               Intrinsics.checkNotNullExpressionValue(value, "it.value");
               Intrinsics.checkNotNullExpressionValue(parId, "parId");
               byte[] keyIv = it.getKeyIv();
               Intrinsics.checkNotNullExpressionValue(keyIv, "it.keyIv");
               Cff2Container.Companion companion = Cff2Container.Companion;
               String crc32 = it.getCrc32();
               Intrinsics.checkNotNullExpressionValue(crc32, "it.crc32");
               int checksum = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(companion, crc32, 4)).getInt());
               Cff2Container.Companion saltCompanion = Cff2Container.Companion;
               String signatureSalt = it.getSignatureSalt();
               Intrinsics.checkNotNullExpressionValue(signatureSalt, "it.signatureSalt");
               byte[] signatureSaltBytes = Cff2Container.Companion.access$decodeBase64(saltCompanion, signatureSalt);
               Cff2Container.Companion signatureCompanion = Cff2Container.Companion;
               String signatureValue = it.getSignatureValue();
               Intrinsics.checkNotNullExpressionValue(signatureValue, "it.signatureValue");
               absMetaInfo = new AbsMetaInfo(value, parId, keyIv, checksum, signatureSaltBytes, Cff2Container.Companion.access$decodeBase64(signatureCompanion, signatureValue), null);
            } catch (Exception e) {
               Cff2Container.access$getLOGGER$cp().warn("Error parsing {}, ignoring", it, e);
               absMetaInfo = (AbsMetaInfo)null;
            }

            return absMetaInfo;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u00012\u000b\u0010\u0005\u001a\u00070\u0006\u00a2\u0006\u0002\b\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/DuParameterReplyType;",
            "kotlin.jvm.PlatformType",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ReplyType;",
            "Lkotlin/internal/NoInfer;",
            "invoke"
      }
   )
   static final class getAllApplicationData$1 extends Lambda<List<DuParameterReplyType>> implements Function1<ReplyType, List<DuParameterReplyType>> {
      public static final Cff2Container.getAllApplicationData$1 INSTANCE = new Cff2Container.getAllApplicationData$1();

      getAllApplicationData$1() {
         super(1);
      }

      public final List<DuParameterReplyType> invoke(@NotNull ReplyType it) {
         Intrinsics.checkNotNullParameter(it, "it");
         List duParameterReplies = it.getDuParameterReply();
         Intrinsics.checkNotNullExpressionValue(duParameterReplies, "it.duParameterReply");
         return duParameterReplies;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffApplicationInfo;",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/DuParameterReplyType;",
            "kotlin.jvm.PlatformType",
            "invoke"
      }
   )
   static final class getAllApplicationData$2 extends Lambda<CffApplicationInfo> implements Function1<DuParameterReplyType, CffApplicationInfo> {
      final Cff2Container this$0;

      getAllApplicationData$2(Cff2Container $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final CffApplicationInfo invoke(DuParameterReplyType it) {
         String dataValue = it.getData().getValue();
         Intrinsics.checkNotNullExpressionValue(dataValue, "it.data.value");
         Semver minRequiredVersion = Cff2Container.access$toSemver(this.this$0, it.getParMinRequiredVersion());
         Semver swVersion = Cff2Container.access$toSemver(this.this$0, it.getParVersion());
         Cff2Container.Companion companion = Cff2Container.Companion;
         String crc32 = it.getData().getCrc32();
         Intrinsics.checkNotNullExpressionValue(crc32, "it.data.crc32");
         int crc32Checksum = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(companion, crc32, 4)).getInt());
         Boolean fblEncryption = it.getData().isFblEncryption();
         Intrinsics.checkNotNullExpressionValue(fblEncryption, "it.data.isFblEncryption");
         boolean isFblEncryption = fblEncryption;
         CharSequence fblBlockSizes = it.getData().getFblBlockSizes();
         Intrinsics.checkNotNullExpressionValue(fblBlockSizes, "it.data.fblBlockSizes");
         fblBlockSizes = fblBlockSizes;
         String[] $this$map$iv = new String[]{","};
         Iterable blockSizesParts = KotlinBruecke.StringsKt_split$default(fblBlockSizes, $this$map$iv, false, 0, 6, null);
         boolean encryptedValue = isFblEncryption;
         int checksumValue = crc32Checksum;
         Semver swVersionValue = swVersion;
         Semver minRequiredVersionValue = minRequiredVersion;
         String fileNameValue = dataValue;
         Iterable $this$mapTo$iv$iv = blockSizesParts;
         var destination$iv$iv = new ArrayList();

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            String itx = (String)element$iv$iv;
            if (itx.length() > 0) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List blockSizesValue = (List)destination$iv$iv;
         Iterable nonEmptyBlockSizes = blockSizesValue;
         encryptedValue = encryptedValue;
         checksumValue = checksumValue;
         swVersionValue = swVersionValue;
         minRequiredVersionValue = minRequiredVersionValue;
         fileNameValue = fileNameValue;
         $this$mapTo$iv$iv = nonEmptyBlockSizes;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(nonEmptyBlockSizes, 10));

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            String blockSizeHex = (String)item$iv$iv;
            blockSizesValue = destination$iv$iv;
            blockSizesValue.add(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(Cff2Container.Companion, blockSizeHex, 4)).getInt());
         }

         int checksumFromBlock;
         boolean encryptedFromBlock;
         List blockSizesFromBlock;
         byte[] fblSignature;
         String keyId;
         byte[] keyIv;
         label50: {
            blockSizesValue = (List)destination$iv$iv;
            dataValue = fileNameValue;
            minRequiredVersion = minRequiredVersionValue;
            swVersion = swVersionValue;
            checksumFromBlock = checksumValue;
            encryptedFromBlock = encryptedValue;
            blockSizesFromBlock = blockSizesValue;
            keyId = it.getData().getKeyId();
            Intrinsics.checkNotNullExpressionValue(keyId, "it.data.keyId");
            keyIv = it.getData().getKeyIv();
            Intrinsics.checkNotNullExpressionValue(keyIv, "it.data.keyIv");
            String fblSignatureValue = it.getData().getFblSignatureValue();
            if (fblSignatureValue != null) {
               CharSequence fblSignatureText = fblSignatureValue;
               String[] signatureSeparators = new String[]{","};
               List fblSignatureParts = KotlinBruecke.StringsKt_split$default(fblSignatureText, signatureSeparators, false, 0, 6, null);
               if (fblSignatureParts != null) {
                  Iterable signaturePartsIterable = fblSignatureParts;
                  byte[] signatureKeyIv = keyIv;
                  String signatureKeyId = keyId;
                  blockSizesValue = blockSizesValue;
                  encryptedValue = encryptedValue;
                  checksumValue = checksumValue;
                  swVersionValue = swVersionValue;
                  minRequiredVersionValue = minRequiredVersionValue;
                  fileNameValue = fileNameValue;
                  Iterable signaturePartsToFilter = signaturePartsIterable;
                  var destination$iv$ivx = new ArrayList();

                  for (Object element$iv$iv : signaturePartsToFilter) {
                     String itx = (String)element$iv$iv;
                     if (itx.length() > 0) {
                        destination$iv$ivx.add(element$iv$iv);
                     }
                  }

                  Collection signatureBytes = (List)destination$iv$ivx;
                  Iterable nonEmptySignatureParts = signatureBytes;
                  signatureKeyIv = signatureKeyIv;
                  signatureKeyId = signatureKeyId;
                  blockSizesValue = blockSizesValue;
                  encryptedValue = encryptedValue;
                  checksumValue = checksumValue;
                  swVersionValue = swVersionValue;
                  minRequiredVersionValue = minRequiredVersionValue;
                  fileNameValue = fileNameValue;
                  Iterable signaturePartsToDecode = nonEmptySignatureParts;
                  var destination$iv$ivxx = new ArrayList(CollectionsKt.collectionSizeOrDefault(nonEmptySignatureParts, 10));

                  for (Object item$iv$iv : signaturePartsToDecode) {
                     String signatureHex = (String)item$iv$iv;
                     signatureBytes = destination$iv$ivxx;
                     signatureBytes.add(Cff2Container.Companion.access$decodeHex(Cff2Container.Companion, signatureHex, 1)[0]);
                  }

                  signatureBytes = (List)destination$iv$ivxx;
                  dataValue = fileNameValue;
                  minRequiredVersion = minRequiredVersionValue;
                  swVersion = swVersionValue;
                  checksumFromBlock = checksumValue;
                  encryptedFromBlock = encryptedValue;
                  blockSizesFromBlock = blockSizesValue;
                  keyId = signatureKeyId;
                  keyIv = signatureKeyIv;
                  fblSignature = CollectionsKt.toByteArray(signatureBytes);
                  break label50;
               }
            }

            fblSignature = null;
         }

         byte[] cryptoFblSignature = fblSignature;
         byte[] cryptoKeyIv = keyIv;
         String cryptoKeyId = keyId;
         CryptoInfo cryptoInfo = new CryptoInfo(cryptoKeyId, cryptoKeyIv, cryptoFblSignature);
         String productLineName = it.getParProductLine();
         Intrinsics.checkNotNullExpressionValue(productLineName, "it.parProductLine");
         Bes2DuProductLine duProductLine = Bes2DuProductLine.valueOf(productLineName);
         String parId = it.getParId();
         Intrinsics.checkNotNullExpressionValue(parId, "it.parId");
         Object defaultConstructorMarker = null;
         String parameterId = parId;
         Bes2DuProductLine productLine = duProductLine;
         CryptoInfo firmwareCryptoInfo = cryptoInfo;
         List blockSizes = blockSizesFromBlock;
         boolean isEncrypted = encryptedFromBlock;
         int checksum = checksumFromBlock;
         Semver softwareVersion = swVersion;
         Semver minimumRequiredSoftwareVersion = minRequiredVersion;
         String fileName = dataValue;
         return new CffApplicationInfo(fileName, minimumRequiredSoftwareVersion, softwareVersion, checksum, isEncrypted, blockSizes, firmwareCryptoInfo, productLine, parameterId, (DefaultConstructorMarker)defaultConstructorMarker);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u00012\u000b\u0010\u0005\u001a\u00070\u0006\u00a2\u0006\u0002\b\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;",
            "kotlin.jvm.PlatformType",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ReplyType;",
            "Lkotlin/internal/NoInfer;",
            "invoke"
      }
   )
   static final class getAllFirmwareData$1 extends Lambda<List<ExecutableReplyType>> implements Function1<ReplyType, List<ExecutableReplyType>> {
      public static final Cff2Container.getAllFirmwareData$1 INSTANCE = new Cff2Container.getAllFirmwareData$1();

      getAllFirmwareData$1() {
         super(1);
      }

      public final List<ExecutableReplyType> invoke(@NotNull ReplyType it) {
         Intrinsics.checkNotNullParameter(it, "it");
         List executableReplies = it.getExecutableReply();
         Intrinsics.checkNotNullExpressionValue(executableReplies, "it.executableReply");
         return executableReplies;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;",
            "kotlin.jvm.PlatformType",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;)Ljava/lang/Boolean;"
      }
   )
   static final class getAllFirmwareData$2 extends Lambda<Boolean> implements Function1<ExecutableReplyType, Boolean> {
      public static final Cff2Container.getAllFirmwareData$2 INSTANCE = new Cff2Container.getAllFirmwareData$2();

      getAllFirmwareData$2() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(ExecutableReplyType it) {
         return Intrinsics.areEqual(it.getSwType(), Cff2Container.access$getSwTypeFirmware$cp());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffFirmwareInfo;",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;",
            "kotlin.jvm.PlatformType",
            "invoke"
      }
   )
   static final class getAllFirmwareData$3 extends Lambda<CffFirmwareInfo> implements Function1<ExecutableReplyType, CffFirmwareInfo> {
      final Cff2Container this$0;

      getAllFirmwareData$3(Cff2Container $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final CffFirmwareInfo invoke(ExecutableReplyType it) {
         Cff2Container container = this.this$0;
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return Cff2Container.access$toBinaryInfo(container, it);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u001c\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a&\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002 \u0003*\u0012\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0018\u00010\u00040\u00012\u000b\u0010\u0005\u001a\u00070\u0006\u00a2\u0006\u0002\b\u0007H\n\u00a2\u0006\u0002\b\b",
      d2 = {
            "<anonymous>",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;",
            "kotlin.jvm.PlatformType",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ReplyType;",
            "Lkotlin/internal/NoInfer;",
            "invoke"
      }
   )
   static final class getAllFlashDriverData$1 extends Lambda<List<ExecutableReplyType>> implements Function1<ReplyType, List<ExecutableReplyType>> {
      public static final Cff2Container.getAllFlashDriverData$1 INSTANCE = new Cff2Container.getAllFlashDriverData$1();

      getAllFlashDriverData$1() {
         super(1);
      }

      public final List<ExecutableReplyType> invoke(@NotNull ReplyType it) {
         Intrinsics.checkNotNullParameter(it, "it");
         List executableReplies = it.getExecutableReply();
         Intrinsics.checkNotNullExpressionValue(executableReplies, "it.executableReply");
         return executableReplies;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006",
      d2 = {
            "<anonymous>",
            "",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;",
            "kotlin.jvm.PlatformType",
            "invoke",
            "(Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;)Ljava/lang/Boolean;"
      }
   )
   static final class getAllFlashDriverData$2 extends Lambda<Boolean> implements Function1<ExecutableReplyType, Boolean> {
      public static final Cff2Container.getAllFlashDriverData$2 INSTANCE = new Cff2Container.getAllFlashDriverData$2();

      getAllFlashDriverData$2() {
         super(1);
      }

      @NotNull
      public final Boolean invoke(ExecutableReplyType it) {
         return Intrinsics.areEqual(it.getSwType(), Cff2Container.access$getSwTypeFlashDriver$cp());
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005",
      d2 = {
            "<anonymous>",
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffFirmwareInfo;",
            "it",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff2/ExecutableReplyType;",
            "kotlin.jvm.PlatformType",
            "invoke"
      }
   )
   static final class getAllFlashDriverData$3 extends Lambda<CffFirmwareInfo> implements Function1<ExecutableReplyType, CffFirmwareInfo> {
      final Cff2Container this$0;

      getAllFlashDriverData$3(Cff2Container $receiver) {
         super(1);
         this.this$0 = $receiver;
      }

      @NotNull
      public final CffFirmwareInfo invoke(ExecutableReplyType it) {
         Cff2Container container = this.this$0;
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return Cff2Container.access$toBinaryInfo(container, it);
      }
   }
}
