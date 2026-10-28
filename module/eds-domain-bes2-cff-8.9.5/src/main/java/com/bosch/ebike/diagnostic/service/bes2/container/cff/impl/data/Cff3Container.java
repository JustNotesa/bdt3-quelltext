package com.bosch.ebike.diagnostic.service.bes2.container.cff.impl.data;

import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.service.bes2.cff.basvariant.BasVariantInfo;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff3.DataType;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff3.Ebike;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff3.ParameterReplyType;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffApplicationInfo;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffFirmwareInfo;
import java.nio.ByteBuffer;
import java.nio.file.Path;
import java.util.Base64;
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
import kotlin.sequences.SequencesKt;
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
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0016J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eH\u0016R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/Cff3Container;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbstractCffContainer;",
         "zipFileHelper",
         "Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;",
         "filePath",
         "Ljava/nio/file/Path;",
         "repr",
         "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff3/Ebike;",
         "absVariantInfo",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbsMetaInfo;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/cff/basvariant/BasVariantInfo;",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;Ljava/nio/file/Path;Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff3/Ebike;Ljava/util/Map;)V",
         "getAllApplicationData",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffApplicationInfo;",
         "getAllFirmwareData",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffFirmwareInfo;",
         "getAllFlashDriverData",
         "Companion",
         "eds-domain-bes2-cff"
   }
)
public final class Cff3Container extends AbstractCffContainer {
   @NotNull
   public static final Cff3Container.Companion Companion = new Cff3Container.Companion(null);
   @NotNull
   private final Ebike repr;
   @NotNull
   private final Map<AbsMetaInfo, BasVariantInfo> absVariantInfo;
   private static final Logger LOGGER = LoggerFactory.getLogger(Cff3Container.class);

   public Cff3Container(
      @NotNull ZipFileHelper zipFileHelper, @NotNull Path filePath, @NotNull Ebike repr, @NotNull Map<AbsMetaInfo, ? extends BasVariantInfo> absVariantInfo
   ) {
      super(zipFileHelper, filePath);
      Intrinsics.checkNotNullParameter(zipFileHelper, "zipFileHelper");
      Intrinsics.checkNotNullParameter(filePath, "filePath");
      Intrinsics.checkNotNullParameter(repr, "repr");
      Intrinsics.checkNotNullParameter(absVariantInfo, "absVariantInfo");
      this.repr = repr;
      this.absVariantInfo = absVariantInfo;
   }

   @NotNull
   @Override
   public List<CffFirmwareInfo> getAllFirmwareData() {
      return CollectionsKt.emptyList();
   }

   @NotNull
   @Override
   public List<CffFirmwareInfo> getAllFlashDriverData() {
      return CollectionsKt.emptyList();
   }

   @NotNull
   @Override
   public List<CffApplicationInfo> getAllApplicationData() {
      return CollectionsKt.emptyList();
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/Cff3Container$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "getAbsIds",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbsMetaInfo;",
            "repr",
            "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff3/Ebike;",
            "decodeBase64",
            "",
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
         List var10000 = repr.getReply().getParameterReply();
         Intrinsics.checkNotNullExpressionValue(var10000, "repr.reply.parameterReply");
         return SequencesKt.toList(
            SequencesKt.mapNotNull(
               SequencesKt.map(
                  SequencesKt.filter(CollectionsKt.asSequence(var10000), Cff3Container.Companion.getAbsIds$1.INSTANCE),
                  Cff3Container.Companion.getAbsIds$2.INSTANCE
               ),
               Cff3Container.Companion.getAbsIds$3.INSTANCE
            )
         );
      }

      private final byte[] decodeBase64(String $this$decodeBase64) {
         byte[] var10000 = Base64.getDecoder().decode($this$decodeBase64);
         Intrinsics.checkNotNullExpressionValue(var10000, "getDecoder().decode(this)");
         return var10000;
      }

      public static final byte[] access$decodeBase64(Cff3Container.Companion $this, String $receiver) {
         return $this.decodeBase64($receiver);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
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
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff3/ParameterReplyType;",
               "kotlin.jvm.PlatformType",
               "invoke",
               "(Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff3/ParameterReplyType;)Ljava/lang/Boolean;"
         }
      )
      static final class getAbsIds$1 extends Lambda<Boolean> implements Function1<ParameterReplyType, Boolean> {
         public static final Cff3Container.Companion.getAbsIds$1 INSTANCE = new Cff3Container.Companion.getAbsIds$1();

         getAbsIds$1() {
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
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff3/DataType;",
               "it",
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff3/ParameterReplyType;",
               "invoke"
         }
      )
      static final class getAbsIds$2
         extends Lambda<Pair<? extends String, ? extends DataType>>
         implements Function1<ParameterReplyType, Pair<? extends String, ? extends DataType>> {
         public static final Cff3Container.Companion.getAbsIds$2 INSTANCE = new Cff3Container.Companion.getAbsIds$2();

         getAbsIds$2() {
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
               "Lcom/bosch/ebike/diagnostic/service/bes2/cff/cff3/DataType;",
               "invoke"
         }
      )
      static final class getAbsIds$3 extends Lambda<AbsMetaInfo> implements Function1<Pair<? extends String, ? extends DataType>, AbsMetaInfo> {
         public static final Cff3Container.Companion.getAbsIds$3 INSTANCE = new Cff3Container.Companion.getAbsIds$3();

         getAbsIds$3() {
            super(1);
         }

         @Nullable
         public final AbsMetaInfo invoke(@NotNull Pair<String, ? extends DataType> var1) {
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
               String var10005 = it.getCrc32();
               Intrinsics.checkNotNullExpressionValue(var10005, "it.crc32");
               String var7 = var10005;
               byte e = 2;
               var10005 = var7.substring(e);
               Intrinsics.checkNotNullExpressionValue(var10005, "this as java.lang.String).substring(startIndex)");
               int var9 = KotlinBruecke.UInt_constructor$impl(ByteBuffer.wrap(Hex.decodeHex(var10005)).getInt());
               Cff3Container.Companion var10006 = Cff3Container.Companion;
               String var10007 = it.getSignatureSalt();
               Intrinsics.checkNotNullExpressionValue(var10007, "it.signatureSalt");
               byte[] var10 = Cff3Container.Companion.access$decodeBase64(var10006, var10007);
               Cff3Container.Companion var11 = Cff3Container.Companion;
               String var10008 = it.getSignatureValue();
               Intrinsics.checkNotNullExpressionValue(var10008, "it.signatureValue");
               var4 = new AbsMetaInfo(var10002, parId, var10004, var9, var10, Cff3Container.Companion.access$decodeBase64(var11, var10008), null);
            } catch (Exception e) {
               Cff3Container.access$getLOGGER$cp().warn("Error parsing {}, ignoring", it, e);
               var4 = (AbsMetaInfo)null;
            }

            return var4;
         }
      }
   }
}
