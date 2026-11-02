package com.bosch.ebike.diagnostic.service.bes3.container.api;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.ProductionContainerRepr;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.InvalidContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.ProductionContainer.Errors.NoContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.EConnectModuleReadiness;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasPath;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.HasVersions;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.ProductionContainerData;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production.abs.AbsConfigData;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.file.ZipFileHelper;
import com.bosch.ebike.diagnostic.common.common.settings.Setting;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.bosch.ebike.diagnostic.service.bes3.container.util.ConfigurationDataExportContainer;
import com.bosch.ebike.diagnostic.service.bes3.container.util.ConfigurationUtils;
import com.vdurmont.semver4j.Semver;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.io.path.PathsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B\u0017\b\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00142\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u001c\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001b0\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0010\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u000bH\u0002J$\u0010 \u001a\u00020\r2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000f0\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000f0$H\u0002J\u0012\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00190$*\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006'",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ProductionContainerParser;",
         "",
         "settings",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "zipFileHelper",
         "Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;",
         "(Lcom/bosch/ebike/diagnostic/common/common/file/ZipFileHelper;Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;)V",
         "correctPkiValuesInProductionContainer",
         "",
         "productionContainerData",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/ProductionContainerData;",
         "fileNameIsValid",
         "",
         "path",
         "Ljava/nio/file/Path;",
         "hasVersionsIsValid",
         "it",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasVersions;",
         "parseContainer",
         "Lcom/bosch/ebike/diagnostic/common/common/either/Either;",
         "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/ProductionContainer$ProductionContainerRepr;",
         "setDefaultPkiIfEmpty",
         "hasPath",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/production/HasPath;",
         "validateAndMigrateConfiguration",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/db/configuration/ConfigurationData;",
         "container",
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/util/ConfigurationDataExportContainer;",
         "validateProductionContainerData",
         "mainData",
         "validateProductionContainerFiles",
         "filesInZip",
         "",
         "filesInInfoJson",
         "",
         "getAllArtifacts",
         "Companion",
         "eds-domain-bes3"
   }
)
public final class ProductionContainerParser {
   @NotNull
   public static final ProductionContainerParser.Companion Companion = new ProductionContainerParser.Companion(null);
   @NotNull
   private final ZipFileHelper zipFileHelper;
   @NotNull
   private final Settings settings;
   private static final Logger LOGGER = LoggerFactory.getLogger(ProductionContainerParser.class);
   @NotNull
   private static final Path CFF4_META_INFO_FILE;
   @NotNull
   private static final Path CFF4_ABS_INFO_FILE;
   @JvmField
   @NotNull
   public static final Path CONFIGS_DIRECTORY;
   @NotNull
   private static final Pattern FILE_NAME_PATTERN;

   @Inject
   private ProductionContainerParser(ZipFileHelper zipFileHelper, Settings settings) {
      this.zipFileHelper = zipFileHelper;
      this.settings = settings;
   }

   public ProductionContainerParser(@NotNull Settings settings) {
      this(new ZipFileHelper(settings), settings);
      Intrinsics.checkNotNullParameter(settings, "settings");
   }

   @NotNull
   public final Either<ErrorResult, ProductionContainerRepr> parseContainer(@NotNull Path path) {
      Intrinsics.checkNotNullParameter(path, "path");
      ProductionContainerData filesInZip = this.zipFileHelper.getJsonFromFileInZip(path, CFF4_META_INFO_FILE, ProductionContainerData.class);
      if (filesInZip == null) {
         Either noMetaInfoResult = Either.left(NoContainerData.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(noMetaInfoResult, "left(ProductionContainer.Errors.NoContainerData)");
         return noMetaInfoResult;
      } else {
         ProductionContainerData mainData = filesInZip;
         this.correctPkiValuesInProductionContainer(mainData);
         if (!this.validateProductionContainerData(mainData)) {
            Either invalidContainerDataResult = Either.left(InvalidContainerData.INSTANCE);
            Intrinsics.checkNotNullExpressionValue(invalidContainerDataResult, "left(ProductionContainer\u2026ors.InvalidContainerData)");
            return invalidContainerDataResult;
         } else {
            List filesInZipx = this.zipFileHelper.allFilesInZip(path);
            if (filesInZipx.isEmpty()) {
               Either noContainerDataResult = Either.left(NoContainerData.INSTANCE);
               Intrinsics.checkNotNullExpressionValue(noContainerDataResult, "left(ProductionContainer.Errors.NoContainerData)");
               return noContainerDataResult;
            } else {
               Intrinsics.checkNotNullExpressionValue(filesInZipx, "filesInZip");
               Set filePaths = mainData.getFilePaths();
               Intrinsics.checkNotNullExpressionValue(filePaths, "mainData.filePaths");
               if (!this.validateProductionContainerFiles(filesInZipx, filePaths)) {
                  Either invalidFilesResult = Either.left(InvalidContainerData.INSTANCE);
                  Intrinsics.checkNotNullExpressionValue(invalidFilesResult, "left(ProductionContainer\u2026ors.InvalidContainerData)");
                  return invalidFilesResult;
               } else {
                  AbsConfigData containers = this.zipFileHelper.getJsonFromFileInZip(path, CFF4_ABS_INFO_FILE, AbsConfigData.class);
                  if (containers == null) {
                     Either noAbsInfoResult = Either.left(NoContainerData.INSTANCE);
                     Intrinsics.checkNotNullExpressionValue(noAbsInfoResult, "left(ProductionContainer.Errors.NoContainerData)");
                     return noAbsInfoResult;
                  } else {
                     AbsConfigData absData = containers;
                     Either containersx = this.zipFileHelper.getEntriesFromZip(path, CONFIGS_DIRECTORY, ConfigurationDataExportContainer.class);
                     Either parseResult = containersx.andThen(lp$0 -> ProductionContainerParser.parseContainer$lambda$0(this, (java.util.List)lp$0))
                        .mapRight(lp$0 -> ProductionContainerParser.parseContainer$lambda$1(mainData, absData, (java.util.List)lp$0));
                     Intrinsics.checkNotNullExpressionValue(parseResult, "containers\n      .andThe\u2026Data, absData, configs) }");
                     return parseResult;
                  }
               }
            }
         }
      }
   }

   private final Either<ErrorResult, ConfigurationData> validateAndMigrateConfiguration(ConfigurationDataExportContainer container) {
      boolean skipImportChecksumCheck = this.settings.get(Setting.DisableConfigImportChecksumCheck);
      if (!skipImportChecksumCheck && container.isManipulated()) {
         LOGGER.error("Manipulation detected during configuration data import.");
         Either manipulatedContainerResult = Either.left(InvalidContainerData.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(manipulatedContainerResult, "left(ProductionContainer\u2026ors.InvalidContainerData)");
         return manipulatedContainerResult;
      }

      Either result = ConfigurationUtils.validateAbsChecksums(container.getUpdatedConfigurationData());
      if (result.isLeft()) {
         Logger logger = LOGGER;
         Object errorMessage = result.getLeft();
         Intrinsics.checkNotNull(errorMessage, "null cannot be cast to non-null type com.bosch.ebike.diagnostic.common.common.ErrorResult.ErrorMessage");
         logger.error("Manipulation detected during configuration data import: {}", ((ErrorMessage)errorMessage).getMsg());
         Either invalidContainerDataResult = Either.left(InvalidContainerData.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(invalidContainerDataResult, "left(ProductionContainer\u2026ors.InvalidContainerData)");
         return invalidContainerDataResult;
      }

      if (container.getSchemaVersion() > 30) {
         LOGGER.error("Container is from the future, will not import version {}", container.getSchemaVersion());
         Either futureVersionResult = Either.left(InvalidContainerData.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(futureVersionResult, "left(ProductionContainer\u2026ors.InvalidContainerData)");
         return futureVersionResult;
      }

      if (container.getSchemaVersion() < 30) {
         LOGGER.info("Importing container from an old version {}", container.getSchemaVersion());
      }

      ConfigurationData configurationData = container.getUpdatedConfigurationData();
      if (configurationData == null) {
         LOGGER.error("Error importing configuration data.");
         Either missingConfigurationDataResult = Either.left(InvalidContainerData.INSTANCE);
         Intrinsics.checkNotNullExpressionValue(missingConfigurationDataResult, "left(ProductionContainer\u2026ors.InvalidContainerData)");
         return missingConfigurationDataResult;
      }

      if (container.getSchemaVersion() < 10) {
         configurationData.setConnectModuleReadiness(EConnectModuleReadiness.NOT_READY_NOT_ASSEMBLED);
      }

      if (configurationData.getRangeExtenderReadiness() == null) {
         configurationData.setRangeExtenderReadiness(false);
      }

      if (container.getSchemaVersion() < 18) {
         configurationData.setConnectBleDevices(false);
      }

      if (container.getSchemaVersion() < 21 && Intrinsics.areEqual(configurationData.getDisplayLanguage(), "en_GB")) {
         configurationData.setDisplayLanguage("en-GB");
      }

      Either rightResult = Either.right(configurationData);
      Intrinsics.checkNotNullExpressionValue(rightResult, "right(configurationData)");
      return rightResult;
   }

   private final void correctPkiValuesInProductionContainer(ProductionContainerData productionContainerData) {
      Iterable $this$forEach$iv = this.getAllArtifacts(productionContainerData);

      for (Object element$iv : $this$forEach$iv) {
         HasPath p0 = (HasPath)element$iv;
         this.setDefaultPkiIfEmpty(p0);
      }
   }

   private final Set<HasPath> getAllArtifacts(ProductionContainerData $this$getAllArtifacts) {
      Set artifacts = $this$getAllArtifacts.getApplications().getAssistModes();
      Intrinsics.checkNotNullExpressionValue(artifacts, "applications.assistModes");
      Set artifact = $this$getAllArtifacts.getApplications().getProduct();
      Intrinsics.checkNotNullExpressionValue(artifact, "applications.product");
      artifacts = SetsKt.plus(artifacts, artifact);
      artifact = $this$getAllArtifacts.getApplications().getGear();
      Intrinsics.checkNotNullExpressionValue(artifact, "applications.gear");
      artifacts = SetsKt.plus(artifacts, artifact);
      artifact = $this$getAllArtifacts.getApplications().getSpeedRegion();
      Intrinsics.checkNotNullExpressionValue(artifact, "applications.speedRegion");
      artifacts = SetsKt.plus(artifacts, artifact);
      artifact = $this$getAllArtifacts.getSoftware().getBootloader();
      Intrinsics.checkNotNullExpressionValue(artifact, "software.bootloader");
      artifacts = SetsKt.plus(artifacts, artifact);
      artifact = $this$getAllArtifacts.getSoftware().getFirmware();
      Intrinsics.checkNotNullExpressionValue(artifact, "software.firmware");
      return SetsKt.plus(artifacts, artifact);
   }

   private final boolean validateProductionContainerData(ProductionContainerData mainData) {
      Set paths = mainData.getFilePaths();
      Intrinsics.checkNotNullExpressionValue(paths, "mainData.filePaths");
      var $this$all$iv = paths;
      boolean filenamesValidRaw;
      if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
         filenamesValidRaw = true;
      } else {
         Iterator $i$f$allx = $this$all$iv.iterator();

         while (true) {
            if (!$i$f$allx.hasNext()) {
               filenamesValidRaw = true;
               break;
            }

            Object element$iv = $i$f$allx.next();
            Path p0 = (Path)element$iv;
            if (!this.fileNameIsValid(p0)) {
               filenamesValidRaw = false;
               break;
            }
         }
      }

      boolean filenamesValid = filenamesValidRaw;
      paths = mainData.getSoftware().getFirmware();
      Intrinsics.checkNotNullExpressionValue(paths, "mainData.software.firmware");
      Set bootloaderPaths = mainData.getSoftware().getBootloader();
      Intrinsics.checkNotNullExpressionValue(bootloaderPaths, "mainData.software.bootloader");
      var $this$all$ivx = SetsKt.plus(paths, bootloaderPaths);
      int $i$f$allx = 0;
      boolean firmwaresValidRaw;
      if ($this$all$ivx instanceof Collection && ((Collection)$this$all$ivx).isEmpty()) {
         firmwaresValidRaw = true;
      } else {
         Iterator versionsIterator = $this$all$ivx.iterator();

         while (true) {
            if (!versionsIterator.hasNext()) {
               firmwaresValidRaw = true;
               break;
            }

            Object element$iv = versionsIterator.next();
            HasVersions p0 = (HasVersions)element$iv;
            if (!this.hasVersionsIsValid(p0)) {
               firmwaresValidRaw = false;
               break;
            }
         }
      }

      boolean firmwaresValid = firmwaresValidRaw;
      return filenamesValid && firmwaresValid;
   }

   private final boolean validateProductionContainerFiles(List<? extends Path> filesInZip, Set<? extends Path> filesInInfoJson) {
      if (!filesInZip.isEmpty() && !filesInInfoJson.isEmpty()) {
         Iterable $this$map$iv = filesInZip;
         Iterable $i$f$filter = $this$map$iv;
         var destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));

         for (Object item$iv$iv : $i$f$filter) {
            Path element$iv$iv = (Path)item$iv$iv;
            Collection fileNames = destination$iv$iv;
            fileNames.add(PathsKt.getName(element$iv$iv));
         }

         List fileNamesInZip = CollectionsKt.toList((Iterable & List)destination$iv$iv);
         Iterable infoJsonFiles = filesInInfoJson;
         var destination$iv$ivx = new ArrayList();

         for (Object element$iv$iv : infoJsonFiles) {
            Path it = (Path)element$iv$iv;
            if (!it.endsWith(".json") && !fileNamesInZip.contains(PathsKt.getName(it))) {
               destination$iv$ivx.add(element$iv$iv);
            }
         }

         List $this$map$ivx = CollectionsKt.toList((Iterable & List)destination$iv$ivx);
         return $this$map$ivx.isEmpty();
      } else {
         return false;
      }
   }

   private final void setDefaultPkiIfEmpty(HasPath hasPath) {
      String pki = hasPath.getPki();
      if (pki != null ? pki.length() == 0 : false) {
         hasPath.setPki("UNKNOWN");
      }
   }

   private final boolean fileNameIsValid(Path path) {
      String fileName = path.getFileName().toString();
      boolean result = FILE_NAME_PATTERN.matcher(fileName).matches();
      if (!result) {
         LOGGER.error("Error importing container: file {} does not match pattern! (<32hex>.<ccf|ucf>)", path);
      }

      return result;
   }

   private final boolean hasVersionsIsValid(HasVersions it) {
      boolean versionsValid;
      try {
         new Semver(it.getSoftwareVersion());
         new Semver(it.getHardwareSoftwareVersion());
         new Semver(it.getMinimumRequiredBootloaderVersion());
         new Semver(it.getMinimumRequiredOemSoftwareVersion());
         versionsValid = true;
      } catch (Exception e) {
         versionsValid = false;
      }

      return versionsValid;
   }

   private static final Either parseContainer$lambda$0(ProductionContainerParser this$0, List<ConfigurationDataExportContainer> it) {
      Intrinsics.checkNotNullParameter(this$0, "this$0");
      return it.stream().map(this$0::validateAndMigrateConfiguration).collect(EitherUtils.listCollectDirect());
   }

   private static final ProductionContainerRepr parseContainer$lambda$1(ProductionContainerData $mainData, AbsConfigData $absData, List configs) {
      Intrinsics.checkNotNullParameter($mainData, "$mainData");
      Intrinsics.checkNotNullParameter($absData, "$absData");
      Intrinsics.checkNotNullExpressionValue(configs, "configs");
      return new ProductionContainerRepr($mainData, $absData, configs);
   }

   public static final Path access$getCFF4_META_INFO_FILE$cp() {
      return CFF4_META_INFO_FILE;
   }

   public static final Path access$getCFF4_ABS_INFO_FILE$cp() {
      return CFF4_ABS_INFO_FILE;
   }

   public static final Pattern access$getFILE_NAME_PATTERN$cp() {
      return FILE_NAME_PATTERN;
   }

   static {
      Path path = Path.of("info.json");
      Intrinsics.checkNotNullExpressionValue(path, "of(\"info.json\")");
      CFF4_META_INFO_FILE = path;
      path = Path.of("absconfig.json");
      Intrinsics.checkNotNullExpressionValue(path, "of(\"absconfig.json\")");
      CFF4_ABS_INFO_FILE = path;
      path = Path.of("CONFIG");
      Intrinsics.checkNotNullExpressionValue(path, "of(\"CONFIG\")");
      CONFIGS_DIRECTORY = path;
      Pattern fileNamePattern = Pattern.compile("^[0-9a-fA-F]{32}\\.((ucf)|(ccf))$");
      Intrinsics.checkNotNullExpressionValue(fileNamePattern, "compile(\"^[0-9a-fA-F]{32}\\\\.((ucf)|(ccf))$\")");
      FILE_NAME_PATTERN = fileNamePattern;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0010\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\n \u0010*\u0004\u0018\u00010\u000f0\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ProductionContainerParser$Companion;",
            "",
            "()V",
            "CFF4_ABS_INFO_FILE",
            "Ljava/nio/file/Path;",
            "getCFF4_ABS_INFO_FILE",
            "()Ljava/nio/file/Path;",
            "CFF4_META_INFO_FILE",
            "getCFF4_META_INFO_FILE",
            "CONFIGS_DIRECTORY",
            "FILE_NAME_PATTERN",
            "Ljava/util/regex/Pattern;",
            "getFILE_NAME_PATTERN",
            "()Ljava/util/regex/Pattern;",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Path getCFF4_META_INFO_FILE() {
         return ProductionContainerParser.access$getCFF4_META_INFO_FILE$cp();
      }

      @NotNull
      public final Path getCFF4_ABS_INFO_FILE() {
         return ProductionContainerParser.access$getCFF4_ABS_INFO_FILE$cp();
      }

      @NotNull
      public final Pattern getFILE_NAME_PATTERN() {
         return ProductionContainerParser.access$getFILE_NAME_PATTERN$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
