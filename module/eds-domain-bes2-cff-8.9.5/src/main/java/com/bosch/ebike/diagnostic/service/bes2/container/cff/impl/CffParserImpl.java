package com.bosch.ebike.diagnostic.service.bes2.container.cff.impl;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.service.bes2.cff.basvariant.BasVariantInfo;
import com.bosch.ebike.diagnostic.service.bes2.cff.cff2.Ebike;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffContainer;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.CffParser;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.impl.data.AbsMetaInfo;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.impl.data.Cff2Container;
import com.bosch.ebike.diagnostic.service.bes2.container.cff.impl.data.Cff3Container;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import java.io.ByteArrayInputStream;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.zip.CRC32;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.path.PathsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J*\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001c\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0015\u001a\u00020\b*\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/CffParserImpl;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffParser;",
         "zipFileHelper",
         "Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;)V",
         "getAllAbsVariantInfo",
         "",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/data/AbsMetaInfo;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/cff/basvariant/BasVariantInfo;",
         "metaInfos",
         "",
         "fs",
         "Ljava/nio/file/FileSystem;",
         "parseCff",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/CffContainer;",
         "filePath",
         "Ljava/nio/file/Path;",
         "parseCff2",
         "parseCff3",
         "parseAbsData",
         "metaInfo",
         "Companion",
         "eds-domain-bes2-cff"
   }
)
public final class CffParserImpl implements CffParser {
   @NotNull
   public static final CffParserImpl.Companion Companion = new CffParserImpl.Companion(null);
   @NotNull
   private final ZipFileHelper zipFileHelper;
   private static final Logger LOGGER = LoggerFactory.getLogger(CffParserImpl.class);
   @NotNull
   private static final String META_XML = "meta.xml";
   @NotNull
   private static final String cff2Extension = "cff2";
   @NotNull
   private static final String cff3Extension = "cff3";
   private static final Unmarshaller cff2Unmarshaller;
   private static final Unmarshaller cff3Unmarshaller;
   private static final Unmarshaller basVariantUnmarshaller;

   @Inject
   public CffParserImpl(@NotNull ZipFileHelper zipFileHelper) {
      super();
      Intrinsics.checkNotNullParameter(zipFileHelper, "zipFileHelper");
      this.zipFileHelper = zipFileHelper;
   }

   @NotNull
   @Override
   public Either<ErrorResult, CffContainer> parseCff(@NotNull Path filePath) {
      Intrinsics.checkNotNullParameter(filePath, "filePath");
      Path var2 = filePath;
      LinkOption[] var3 = new LinkOption[]{LinkOption.NOFOLLOW_LINKS};
      var3 = var3;
      Either var9;
      if (Files.isRegularFile(var2, Arrays.copyOf(var3, var3.length))) {
         Either var7;
         try {
            String var10000 = PathsKt.getExtension(filePath).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var10000, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            String var8 = var10000;
            var7 = Intrinsics.areEqual(var8, cff2Extension)
               ? Either.right(this.parseCff2(filePath))
               : (Intrinsics.areEqual(var8, cff3Extension) ? Either.right(this.parseCff3(filePath)) : Either.left(InvalidArgument.INSTANCE));
         } catch (Exception e) {
            LOGGER.error("Error parsing CFF", e);
            var7 = Either.left(new ExceptionThrown(e));
         }

         var9 = var7;
         Intrinsics.checkNotNullExpressionValue(var7, "{\n      try {\n        wh\u2026nThrown(e))\n      }\n    }");
      } else {
         var9 = Either.left(InvalidArgument.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(var9, "{\n      Either.left(Erro\u2026lt.InvalidArgument)\n    }");
      }

      return var9;
   }

   private final CffContainer parseCff2(Path filePath) throws Exception {
      Pair var2 = this.zipFileHelper.withZipFileSystem(filePath, lp$0 -> CffParserImpl.parseCff2$lambda$0(this, (java.nio.file.FileSystem)lp$0));
      Ebike metaData = (Ebike)var2.component1();
      Map absInfoData = (Map)var2.component2();
      return new Cff2Container(this.zipFileHelper, filePath, metaData, absInfoData);
   }

   private final CffContainer parseCff3(Path filePath) throws Exception {
      Pair var2 = this.zipFileHelper.withZipFileSystem(filePath, lp$0 -> CffParserImpl.parseCff3$lambda$1(this, (java.nio.file.FileSystem)lp$0));
      com.bosch.ebike.diagnostic.service.bes2.cff.cff3.Ebike metaData = (com.bosch.ebike.diagnostic.service.bes2.cff.cff3.Ebike)var2.component1();
      Map absInfoData = (Map)var2.component2();
      return new Cff3Container(this.zipFileHelper, filePath, metaData, absInfoData);
   }

   private final BasVariantInfo parseAbsData(FileSystem $this$parseAbsData, AbsMetaInfo metaInfo) throws Exception {
      byte[] encryptedBytes = Files.readAllBytes($this$parseAbsData.getPath(metaInfo.getFileName()));
      CffCrypto var10000 = CffCrypto.INSTANCE;
      Intrinsics.checkNotNullExpressionValue(encryptedBytes, "encryptedBytes");
      byte[] decryptedBytes = var10000.decryptBasVariantData(encryptedBytes, metaInfo.getKeyIv());
      CRC32 crc32 = new CRC32();
      crc32.update(decryptedBytes);
      int crc32Checksum = KotlinBruecke.UInt_constructor$impl((int)crc32.getValue());
      Preconditions.checkState(crc32Checksum == metaInfo.getCrc32$pVg5ArA(), "CRC32 missmatch!");
      Object var7 = basVariantUnmarshaller.unmarshal(new ByteArrayInputStream(decryptedBytes));
      Intrinsics.checkNotNull(var7, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.service.bes2.cff.basvariant.BasVariantInfo");
      return (BasVariantInfo)var7;
   }

   private final Map<AbsMetaInfo, BasVariantInfo> getAllAbsVariantInfo(List<AbsMetaInfo> metaInfos, FileSystem fs) throws Exception {
      Iterable $this$groupBy$iv = metaInfos;
      int $i$f$groupBy = 0;
      Iterable $this$flatMapTo$iv$iv = $this$groupBy$iv;
      Map destination$iv$iv = new LinkedHashMap();
      int $i$f$groupByTo = 0;

      for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
         AbsMetaInfo it = (AbsMetaInfo)element$iv$iv;
         int $i$a$$groupBy$CffParserImpl$getAllAbsVariantInfo$1 = 0;
         Object key$iv$iv = it.getFileName();
         Map $this$getOrPut$iv$iv$iv = destination$iv$iv;
         int $i$f$getOrPut = 0;
         Object value$iv$iv$iv = $this$getOrPut$iv$iv$iv.get(key$iv$iv);
         Object var10000;
         if (value$iv$iv$iv == null) {
            int $i$a$$getOrPut$CollectionsKt___CollectionsKt$groupByTo$list$1$iv$iv = 0;
            Object answer$iv$iv$iv = new ArrayList();
            $this$getOrPut$iv$iv$iv.put(key$iv$iv, answer$iv$iv$iv);
            var10000 = answer$iv$iv$iv;
         } else {
            var10000 = value$iv$iv$iv;
         }

         List list$iv$iv = (List)var10000;
         list$iv$iv.add(element$iv$iv);
      }

      Map var23 = destination$iv$iv;
      $i$f$groupBy = 0;
      Map var27 = var23;
      destination$iv$iv = new LinkedHashMap(MapsKt.mapCapacity(var23.size()));
      $i$f$groupByTo = 0;
      Iterable $this$associateByTo$iv$iv$iv = var27.entrySet();
      int $i$f$associateByTo = 0;

      for (Object element$iv$iv$iv : $this$associateByTo$iv$iv$iv) {
         Entry var43 = (Entry)element$iv$iv$iv;
         Map var22 = destination$iv$iv;
         int $i$a$$mapKeys$CffParserImpl$getAllAbsVariantInfo$2 = 0;
         BasVariantInfo var10001 = this.parseAbsData(fs, (AbsMetaInfo)((List)var43.getValue()).get(0));
         Entry var47 = (Entry)element$iv$iv$iv;
         BasVariantInfo var49 = var10001;
         Map var52 = var22;
         int $i$a$$associateByTo$MapsKt__MapsKt$mapKeysTo$1$iv$iv = 0;
         Object item$iv$iv = var47.getValue();
         var52.put(var49, item$iv$iv);
      }

      $this$groupBy$iv = destination$iv$iv.entrySet();
      $i$f$groupBy = 0;
      $this$flatMapTo$iv$iv = $this$groupBy$iv;
      var destination$iv$ivx = new ArrayList();
      $i$f$groupByTo = 0;

      for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
         Entry entry = (Entry)element$iv$iv;
         int $i$a$$flatMap$CffParserImpl$getAllAbsVariantInfo$3 = 0;
         Iterable $this$map$iv = (Iterable)entry.getValue();
         int $i$f$map = 0;
         Iterable var48 = $this$map$iv;
         var destination$iv$ivxx = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
         int $i$f$mapTo = 0;

         for (Object item$iv$iv : var48) {
            AbsMetaInfo it = (AbsMetaInfo)item$iv$iv;
            Collection var20 = destination$iv$ivxx;
            int $i$a$$map$CffParserImpl$getAllAbsVariantInfo$3$1 = 0;
            var20.add(TuplesKt.to(it, entry.getKey()));
         }

         var list$iv$iv = (Iterable & List)destination$iv$ivxx;
         CollectionsKt.addAll(destination$iv$ivx, list$iv$iv);
      }

      return MapsKt.toMap(destination$iv$ivx);
   }

   private static final Pair parseCff2$lambda$0(CffParserImpl this$0, FileSystem fs) throws Exception {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Path metaFilePath = fs.getPath(META_XML);
      Object var10000 = cff2Unmarshaller.unmarshal(new StreamSource(Files.newInputStream(metaFilePath)));
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.service.bes2.cff.cff2.Ebike");
      Ebike data = (Ebike)var10000;
      List var10001 = Cff2Container.Companion.getAbsIds(data);
      Intrinsics.checkNotNullExpressionValue(fs, "fs");
      Map absInfo = this$0.getAllAbsVariantInfo(var10001, fs);
      return TuplesKt.to(data, absInfo);
   }

   private static final Pair parseCff3$lambda$1(CffParserImpl this$0, FileSystem fs) throws Exception {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      Path metaFilePath = fs.getPath(META_XML);
      Object var10000 = cff3Unmarshaller.unmarshal(new StreamSource(Files.newInputStream(metaFilePath)));
      Intrinsics.checkNotNull(var10000, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.service.bes2.cff.cff3.Ebike");
      com.bosch.ebike.diagnostic.service.bes2.cff.cff3.Ebike data = (com.bosch.ebike.diagnostic.service.bes2.cff.cff3.Ebike)var10000;
      List var10001 = Cff3Container.Companion.getAbsIds(data);
      Intrinsics.checkNotNullExpressionValue(fs, "fs");
      Map absInfo = this$0.getAllAbsVariantInfo(var10001, fs);
      return TuplesKt.to(data, absInfo);
   }

   @SuppressWarnings("unchecked")
   private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
      throw (E)e;
   }

   static {
      // Kotlin: geprüfte Ausnahmen unverändert weiterwerfen (wie im Bytecode, ohne Umhüllung)
      try {
      Class[] schemaFactory = new Class[]{Ebike.class};
      cff2Unmarshaller = JAXBContext.newInstance(schemaFactory).createUnmarshaller();
      schemaFactory = new Class[]{com.bosch.ebike.diagnostic.service.bes2.cff.cff3.Ebike.class};
      cff3Unmarshaller = JAXBContext.newInstance(schemaFactory).createUnmarshaller();
      schemaFactory = new Class[]{BasVariantInfo.class};
      basVariantUnmarshaller = JAXBContext.newInstance(schemaFactory).createUnmarshaller();
      SchemaFactory schemaFactoryx = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
      Schema cff2Schema = schemaFactoryx.newSchema(new StreamSource(Companion.getClass().getResourceAsStream("/schemas/Container_File_Format_v2_Schema.xsd")));
      Schema cff3Schema = schemaFactoryx.newSchema(new StreamSource(Companion.getClass().getResourceAsStream("/schemas/Container_File_Format_v3_Schema.xsd")));
      Schema basVariantSchema = schemaFactoryx.newSchema(new StreamSource(Companion.getClass().getResourceAsStream("/schemas/Bas_Variant_Info.xsd")));
      cff2Unmarshaller.setSchema(cff2Schema);
      cff3Unmarshaller.setSchema(cff3Schema);
      basVariantUnmarshaller.setSchema(basVariantSchema);
      } catch (Throwable $t) {
         throw CffParserImpl.<RuntimeException>sneakyThrow($t);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0005*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082D\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0005*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/container/cff/impl/CffParserImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "META_XML",
            "",
            "basVariantUnmarshaller",
            "Ljakarta/xml/bind/Unmarshaller;",
            "cff2Extension",
            "cff2Unmarshaller",
            "cff3Extension",
            "cff3Unmarshaller",
            "eds-domain-bes2-cff"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
