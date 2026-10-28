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
      List var10000 = this.repr.getEbikeDataOrReplyOrRequest();
      Intrinsics.checkNotNullExpressionValue(var10000, "repr.ebikeDataOrReplyOrRequest");
      Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(var10000);
      int $i$f$filterIsInstance = 0;
      Sequence var3 = SequencesKt.filter($this$filterIsInstance$iv, Cff2Container$getAllFirmwareData$$inlined$filterIsInstance$1.INSTANCE);
      Intrinsics.checkNotNull(
         var3, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      return SequencesKt.toList(
         SequencesKt.map(
            SequencesKt.filter(SequencesKt.flatMapIterable(var3, Cff2Container.getAllFirmwareData$1.INSTANCE), Cff2Container.getAllFirmwareData$2.INSTANCE),
            new Cff2Container.getAllFirmwareData$3(this)
         )
      );
   }

   @NotNull
   @Override
   public List<CffFirmwareInfo> getAllFlashDriverData() {
      List var10000 = this.repr.getEbikeDataOrReplyOrRequest();
      Intrinsics.checkNotNullExpressionValue(var10000, "repr.ebikeDataOrReplyOrRequest");
      Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(var10000);
      int $i$f$filterIsInstance = 0;
      Sequence var3 = SequencesKt.filter($this$filterIsInstance$iv, Cff2Container$getAllFlashDriverData$$inlined$filterIsInstance$1.INSTANCE);
      Intrinsics.checkNotNull(
         var3, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      return SequencesKt.toList(
         SequencesKt.map(
            SequencesKt.filter(
               SequencesKt.flatMapIterable(var3, Cff2Container.getAllFlashDriverData$1.INSTANCE), Cff2Container.getAllFlashDriverData$2.INSTANCE
            ),
            new Cff2Container.getAllFlashDriverData$3(this)
         )
      );
   }

   @NotNull
   @Override
   public List<CffApplicationInfo> getAllApplicationData() {
      List var10000 = this.repr.getEbikeDataOrReplyOrRequest();
      Intrinsics.checkNotNullExpressionValue(var10000, "repr.ebikeDataOrReplyOrRequest");
      Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(var10000);
      int $i$f$filterIsInstance = 0;
      Sequence var3 = SequencesKt.filter($this$filterIsInstance$iv, Cff2Container$getAllApplicationData$$inlined$filterIsInstance$1.INSTANCE);
      Intrinsics.checkNotNull(
         var3, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
      );
      return SequencesKt.toList(
         SequencesKt.map(SequencesKt.flatMapIterable(var3, Cff2Container.getAllApplicationData$1.INSTANCE), new Cff2Container.getAllApplicationData$2(this))
      );
   }

   private final CffFirmwareInfo toBinaryInfo(ExecutableReplyType it) {
      String var10000 = it.getData().getValue();
      Intrinsics.checkNotNullExpressionValue(var10000, "it.data.value");
      Semver var10001 = this.toSemver(it.getSwMinRequiredVersion());
      Semver var10002 = this.toSemver(it.getSwVersion());
      Cff2Container.Companion var10003 = Companion;
      String var10004 = it.getData().getCrc32();
      Intrinsics.checkNotNullExpressionValue(var10004, "it.data.crc32");
      int var123 = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(var10003, var10004, 4)).getInt());
      Boolean var125 = it.getData().isFblEncryption();
      Intrinsics.checkNotNullExpressionValue(var125, "it.data.isFblEncryption");
      boolean var126 = var125;
      CharSequence var10005 = it.getData().getFblBlockSizes();
      Intrinsics.checkNotNullExpressionValue(var10005, "it.data.fblBlockSizes");
      var10005 = var10005;
      String[] $this$filter$iv = new String[]{","};
      Iterable var38 = KotlinBruecke.StringsKt_split$default(var10005, $this$filter$iv, false, 0, 6, null);
      boolean var19 = var126;
      int var18 = var123;
      Semver var17 = var10002;
      Semver var16 = var10001;
      String var15 = var10000;
      int $i$f$filter = 0;
      Iterable $this$filterTo$iv$iv = var38;
      var destination$iv$iv = new ArrayList();
      int $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         String itx = (String)element$iv$iv;
         int $i$a$$filter$Cff2Container$toBinaryInfo$1 = 0;
         if (itx.length() > 0) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      List var20 = (List)destination$iv$iv;
      Iterable var39 = var20;
      var19 = var19;
      var18 = var18;
      var17 = var17;
      var16 = var16;
      var15 = var15;
      $i$f$filter = 0;
      $this$filterTo$iv$iv = var39;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var39, 10));
      $i$f$filterTo = 0;

      for (Object item$iv$iv : $this$filterTo$iv$iv) {
         String var68 = (String)item$iv$iv;
         var20 = destination$iv$iv;
         int $i$a$$map$Cff2Container$toBinaryInfo$2 = 0;
         var20.add(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(Companion, var68, 4)).getInt());
      }

      int var124;
      boolean var127;
      List var129;
      byte[] var134;
      String var10006;
      byte[] var10007;
      label73: {
         var20 = (List)destination$iv$iv;
         var10000 = var15;
         var10001 = var16;
         var10002 = var17;
         var124 = var18;
         var127 = var19;
         var129 = var20;
         var10006 = it.getData().getKeyId();
         Intrinsics.checkNotNullExpressionValue(var10006, "it.data.keyId");
         var10007 = it.getData().getKeyIv();
         Intrinsics.checkNotNullExpressionValue(var10007, "it.data.keyIv");
         String var10008 = it.getData().getFblSignatureValue();
         if (var10008 != null) {
            CharSequence var132 = var10008;
            String[] var46 = new String[]{","};
            List var133 = KotlinBruecke.StringsKt_split$default(var132, var46, false, 0, 6, null);
            if (var133 != null) {
               Iterable var50 = var133;
               byte[] var24 = var10007;
               String var23 = var10006;
               var20 = var20;
               var19 = var19;
               var18 = var18;
               var17 = var17;
               var16 = var16;
               var15 = var15;
               $i$f$filterTo = 0;
               Iterable var59 = var50;
               var destination$iv$ivx = new ArrayList();
               int $i$f$filterTox = 0;

               for (Object element$iv$iv : var59) {
                  String itx = (String)element$iv$iv;
                  int $i$a$$filter$Cff2Container$toBinaryInfo$3 = 0;
                  if (itx.length() > 0) {
                     destination$iv$ivx.add(element$iv$iv);
                  }
               }

               Collection var25 = (List)destination$iv$ivx;
               Iterable var55 = var25;
               var24 = var24;
               var23 = var23;
               var20 = var20;
               var19 = var19;
               var18 = var18;
               var17 = var17;
               var16 = var16;
               var15 = var15;
               int $i$f$map = 0;
               Iterable var65 = var55;
               var destination$iv$ivxx = new ArrayList(CollectionsKt.collectionSizeOrDefault(var55, 10));
               int $i$f$mapTo = 0;

               for (Object item$iv$iv : var65) {
                  String var80 = (String)item$iv$iv;
                  var25 = destination$iv$ivxx;
                  int $i$a$$map$Cff2Container$toBinaryInfo$4 = 0;
                  var25.add(Cff2Container.Companion.access$decodeHex(Companion, var80, 1)[0]);
               }

               var25 = (List)destination$iv$ivxx;
               var10000 = var15;
               var10001 = var16;
               var10002 = var17;
               var124 = var18;
               var127 = var19;
               var129 = var20;
               var10006 = var23;
               var10007 = var24;
               var134 = CollectionsKt.toByteArray(var25);
               break label73;
            }
         }

         var134 = null;
      }

      byte[] var26 = var134;
      byte[] var27 = var10007;
      String var28 = var10006;
      CryptoInfo var130 = new CryptoInfo(var28, var27, var26);
      List var131 = it.getComponentCompatibility();
      Intrinsics.checkNotNullExpressionValue(var131, "it.componentCompatibility");
      Iterable var40 = var131;
      CryptoInfo var21 = var130;
      var20 = var129;
      var19 = var127;
      var18 = var124;
      var17 = var10002;
      var16 = var10001;
      var15 = var10000;
      $i$f$filter = 0;
      $this$filterTo$iv$iv = var40;
      destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var40, 10));
      $i$f$filterTo = 0;

      for (Object item$iv$iv : $this$filterTo$iv$iv) {
         ComponentCompatibilityType var71 = (ComponentCompatibilityType)item$iv$iv;
         Collection var22 = destination$iv$iv;
         int $i$a$$map$Cff2Container$toBinaryInfo$5 = 0;
         String var121 = var71.getHwType();
         Intrinsics.checkNotNullExpressionValue(var121, "c.hwType");
         var22.add(this.toComponentType(var121));
      }

      List var113 = (List)destination$iv$iv;
      Iterable var41 = var113;
      var21 = var21;
      var20 = var20;
      var19 = var19;
      var18 = var18;
      var17 = var17;
      var16 = var16;
      var15 = var15;
      $i$f$filter = 0;
      $this$filterTo$iv$iv = var41;
      destination$iv$iv = new ArrayList();
      $i$f$filterTo = 0;

      for (Object element$iv$iv : $this$filterTo$iv$iv) {
         Bes2ComponentType t = (Bes2ComponentType)element$iv$iv;
         int $i$a$$filter$Cff2Container$toBinaryInfo$6 = 0;
         if (t != Bes2ComponentType.COMP_UNSPECIFIED) {
            destination$iv$iv.add(element$iv$iv);
         }
      }

      var113 = (List)destination$iv$iv;
      Object var29 = null;
      List var30 = var113;
      CryptoInfo var31 = var21;
      List var32 = var20;
      boolean var33 = var19;
      int var34 = var18;
      Semver var35 = var17;
      Semver var36 = var16;
      String var37 = var15;
      return new CffFirmwareInfo(var37, var36, var35, var34, var33, var32, var31, var30, (DefaultConstructorMarker)var29);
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
         List var10000 = repr.getEbikeDataOrReplyOrRequest();
         Intrinsics.checkNotNullExpressionValue(var10000, "repr.ebikeDataOrReplyOrRequest");
         Sequence $this$filterIsInstance$iv = CollectionsKt.asSequence(var10000);
         int $i$f$filterIsInstance = 0;
         Sequence var4 = SequencesKt.filter($this$filterIsInstance$iv, Cff2Container$Companion$getAbsIds$$inlined$filterIsInstance$1.INSTANCE);
         Intrinsics.checkNotNull(
            var4, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>"
         );
         return SequencesKt.toList(
            SequencesKt.mapNotNull(
               SequencesKt.map(
                  SequencesKt.filter(
                     SequencesKt.flatMapIterable(var4, getAbsIds$1.INSTANCE), getAbsIds$2.INSTANCE
                  ),
                  getAbsIds$3.INSTANCE
               ),
               getAbsIds$4.INSTANCE
            )
         );
      }

      private final byte[] decodeBase64(String $this$decodeBase64) {
         byte[] var10000 = Base64.getDecoder().decode($this$decodeBase64);
         Intrinsics.checkNotNullExpressionValue(var10000, "getDecoder().decode(this)");
         return var10000;
      }

      @SuppressWarnings("unchecked")
      private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
         throw (E)e;
      }

      private final byte[] decodeHex(String $this$decodeHex, int len) {
         String var10000 = $this$decodeHex.substring(2);
         Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).substring(startIndex)");
         byte[] var3;
         try {
            var3 = Hex.decodeHex(StringsKt.padStart(var10000, 2 * len, '0'));
         } catch (org.apache.commons.codec.DecoderException $e) {
            // Kotlin: geprüfte Ausnahme unverändert weiterwerfen
            throw Cff2Container.Companion.<RuntimeException>sneakyThrow($e);
         }
         Intrinsics.checkNotNullExpressionValue(var3, "decodeHex(substring(2).padStart(2 * len, '0'))");
         return var3;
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
            List var10000 = it.getParameterReply();
            Intrinsics.checkNotNullExpressionValue(var10000, "it.parameterReply");
            return var10000;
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
         public final AbsMetaInfo invoke(@NotNull Pair<? extends String, ? extends DataType> var1) {
            Intrinsics.checkNotNullParameter(var1, "<name for destructuring parameter 0>");
            String parId = (String)var1.component1();
            DataType it = (DataType)var1.component2();

            AbsMetaInfo var4;
            try {
               String var10002 = it.getValue();
               Intrinsics.checkNotNullExpressionValue(var10002, "it.value");
               Intrinsics.checkNotNullExpressionValue(parId, "parId");
               byte[] var10004 = it.getKeyIv();
               Intrinsics.checkNotNullExpressionValue(var10004, "it.keyIv");
               Cff2Container.Companion var10005 = Cff2Container.Companion;
               String var10006 = it.getCrc32();
               Intrinsics.checkNotNullExpressionValue(var10006, "it.crc32");
               int var7 = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(var10005, var10006, 4)).getInt());
               Cff2Container.Companion var8 = Cff2Container.Companion;
               String var10007 = it.getSignatureSalt();
               Intrinsics.checkNotNullExpressionValue(var10007, "it.signatureSalt");
               byte[] var9 = Cff2Container.Companion.access$decodeBase64(var8, var10007);
               Cff2Container.Companion var10 = Cff2Container.Companion;
               String var10008 = it.getSignatureValue();
               Intrinsics.checkNotNullExpressionValue(var10008, "it.signatureValue");
               var4 = new AbsMetaInfo(var10002, parId, var10004, var7, var9, Cff2Container.Companion.access$decodeBase64(var10, var10008), null);
            } catch (Exception e) {
               Cff2Container.access$getLOGGER$cp().warn("Error parsing {}, ignoring", it, e);
               var4 = (AbsMetaInfo)null;
            }

            return var4;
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
         List var10000 = it.getDuParameterReply();
         Intrinsics.checkNotNullExpressionValue(var10000, "it.duParameterReply");
         return var10000;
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
         String var10000 = it.getData().getValue();
         Intrinsics.checkNotNullExpressionValue(var10000, "it.data.value");
         Semver var10001 = Cff2Container.access$toSemver(this.this$0, it.getParMinRequiredVersion());
         Semver var10002 = Cff2Container.access$toSemver(this.this$0, it.getParVersion());
         Cff2Container.Companion var10003 = Cff2Container.Companion;
         String var10004 = it.getData().getCrc32();
         Intrinsics.checkNotNullExpressionValue(var10004, "it.data.crc32");
         int var90 = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(var10003, var10004, 4)).getInt());
         Boolean var92 = it.getData().isFblEncryption();
         Intrinsics.checkNotNullExpressionValue(var92, "it.data.isFblEncryption");
         boolean var93 = var92;
         CharSequence var10005 = it.getData().getFblBlockSizes();
         Intrinsics.checkNotNullExpressionValue(var10005, "it.data.fblBlockSizes");
         var10005 = var10005;
         String[] $this$map$iv = new String[]{","};
         Iterable var37 = KotlinBruecke.StringsKt_split$default(var10005, $this$map$iv, false, 0, 6, null);
         boolean var19 = var93;
         int var18 = var90;
         Semver var17 = var10002;
         Semver var16 = var10001;
         String var15 = var10000;
         int $i$f$filter = 0;
         Iterable $this$mapTo$iv$iv = var37;
         var destination$iv$iv = new ArrayList();
         int $i$f$filterTo = 0;

         for (Object element$iv$iv : $this$mapTo$iv$iv) {
            String itx = (String)element$iv$iv;
            int $i$a$$filter$Cff2Container$getAllApplicationData$2$1 = 0;
            if (itx.length() > 0) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         List var20 = (List)destination$iv$iv;
         Iterable var38 = var20;
         var19 = var19;
         var18 = var18;
         var17 = var17;
         var16 = var16;
         var15 = var15;
         $i$f$filter = 0;
         $this$mapTo$iv$iv = var38;
         destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault(var38, 10));
         $i$f$filterTo = 0;

         for (Object item$iv$iv : $this$mapTo$iv$iv) {
            String var55 = (String)item$iv$iv;
            var20 = destination$iv$iv;
            int $i$a$$map$Cff2Container$getAllApplicationData$2$2 = 0;
            var20.add(ByteBuffer.wrap(Cff2Container.Companion.access$decodeHex(Cff2Container.Companion, var55, 4)).getInt());
         }

         int var91;
         boolean var94;
         List var96;
         byte[] var100;
         String var10006;
         byte[] var10007;
         label50: {
            var20 = (List)destination$iv$iv;
            var10000 = var15;
            var10001 = var16;
            var10002 = var17;
            var91 = var18;
            var94 = var19;
            var96 = var20;
            var10006 = it.getData().getKeyId();
            Intrinsics.checkNotNullExpressionValue(var10006, "it.data.keyId");
            var10007 = it.getData().getKeyIv();
            Intrinsics.checkNotNullExpressionValue(var10007, "it.data.keyIv");
            String var39 = it.getData().getFblSignatureValue();
            if (var39 != null) {
               CharSequence var10008 = var39;
               String[] var43 = new String[]{","};
               List var41 = KotlinBruecke.StringsKt_split$default(var10008, var43, false, 0, 6, null);
               if (var41 != null) {
                  Iterable var45 = var41;
                  byte[] var22 = var10007;
                  String var21 = var10006;
                  var20 = var20;
                  var19 = var19;
                  var18 = var18;
                  var17 = var17;
                  var16 = var16;
                  var15 = var15;
                  $i$f$filterTo = 0;
                  Iterable var50 = var45;
                  var destination$iv$ivx = new ArrayList();
                  int $i$f$filterTox = 0;

                  for (Object element$iv$iv : var50) {
                     String itx = (String)element$iv$iv;
                     int $i$a$$filter$Cff2Container$getAllApplicationData$2$3 = 0;
                     if (itx.length() > 0) {
                        destination$iv$ivx.add(element$iv$iv);
                     }
                  }

                  Collection var23 = (List)destination$iv$ivx;
                  Iterable var48 = var23;
                  var22 = var22;
                  var21 = var21;
                  var20 = var20;
                  var19 = var19;
                  var18 = var18;
                  var17 = var17;
                  var16 = var16;
                  var15 = var15;
                  int $i$f$map = 0;
                  Iterable var54 = var48;
                  var destination$iv$ivxx = new ArrayList(CollectionsKt.collectionSizeOrDefault(var48, 10));
                  int $i$f$mapTo = 0;

                  for (Object item$iv$iv : var54) {
                     String var63 = (String)item$iv$iv;
                     var23 = destination$iv$ivxx;
                     int $i$a$$map$Cff2Container$getAllApplicationData$2$4 = 0;
                     var23.add(Cff2Container.Companion.access$decodeHex(Cff2Container.Companion, var63, 1)[0]);
                  }

                  var23 = (List)destination$iv$ivxx;
                  var10000 = var15;
                  var10001 = var16;
                  var10002 = var17;
                  var91 = var18;
                  var94 = var19;
                  var96 = var20;
                  var10006 = var21;
                  var10007 = var22;
                  var100 = CollectionsKt.toByteArray(var23);
                  break label50;
               }
            }

            var100 = null;
         }

         byte[] var24 = var100;
         byte[] var25 = var10007;
         String var26 = var10006;
         CryptoInfo var97 = new CryptoInfo(var26, var25, var24);
         String var98 = it.getParProductLine();
         Intrinsics.checkNotNullExpressionValue(var98, "it.parProductLine");
         Bes2DuProductLine var99 = Bes2DuProductLine.valueOf(var98);
         String var101 = it.getParId();
         Intrinsics.checkNotNullExpressionValue(var101, "it.parId");
         Object var27 = null;
         String var28 = var101;
         Bes2DuProductLine var29 = var99;
         CryptoInfo var30 = var97;
         List var31 = var96;
         boolean var32 = var94;
         int var33 = var91;
         Semver var34 = var10002;
         Semver var35 = var10001;
         String var36 = var10000;
         return new CffApplicationInfo(var36, var35, var34, var33, var32, var31, var30, var29, var28, (DefaultConstructorMarker)var27);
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
         List var10000 = it.getExecutableReply();
         Intrinsics.checkNotNullExpressionValue(var10000, "it.executableReply");
         return var10000;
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
         Cff2Container var10000 = this.this$0;
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return Cff2Container.access$toBinaryInfo(var10000, it);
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
         List var10000 = it.getExecutableReply();
         Intrinsics.checkNotNullExpressionValue(var10000, "it.executableReply");
         return var10000;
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
         Cff2Container var10000 = this.this$0;
         Intrinsics.checkNotNullExpressionValue(it, "it");
         return Cff2Container.access$toBinaryInfo(var10000, it);
      }
   }
}
