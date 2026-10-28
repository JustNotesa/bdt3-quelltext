package com.bosch.ebike.diagnostic.common.common.settings;

import com.bosch.ebike.diagnostic.common.common.datamodel.db.DatabaseDialect;
import com.bosch.ebike.diagnostic.common.common.language.BdLanguage;
import com.bosch.ebike.diagnostic.common.common.settings.data.BikeFlashAutomatism;
import com.bosch.ebike.diagnostic.common.common.settings.data.ConfigureSource;
import com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls;
import com.bosch.ebike.diagnostic.common.common.settings.data.KeyToProceed;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProductionStepNecessity;
import com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode;
import com.bosch.ebike.diagnostic.common.common.settings.data.TemperatureUnit;
import com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem;
import com.bosch.ebike.diagnostic.common.common.settings.impl.SettingName;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004",
   d2 = {"Lcom/bosch/ebike/diagnostic/common/common/settings/Setting;", "", "()V", "Companion", "eds-common"}
)
public final class Setting {
   @NotNull
   public static final Setting.Companion Companion = new Setting.Companion(null);
   @JvmField
   @NotNull
   public static final SettingBase<BdLanguage> Language;
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> WorkerDesk = SettingBase.Companion.mkBool(SettingName.WORKER_DESK, false);
   @JvmField
   @NotNull
   public static final SettingBase<UnitSystem> UnitSystem;
   @JvmField
   @NotNull
   public static final SettingBase<TemperatureUnit> TemperatureUnit;
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DiagnosticTileEnabledForWorker = SettingBase.Companion
      .mkBool(SettingName.DIAGNOSTIC_TILE_ENABLED_FOR_WORKER, false);
   @JvmField
   @NotNull
   public static final SettingBase<Path> DatabasePath = SettingBase.Companion.mkPathOrNull(SettingName.DATABASE_PATH, false);
   @JvmField
   @NotNull
   public static final SettingBase<String> DatabaseUrl = SettingBase.Companion.mkStringOrNull(SettingName.DATABASE_URL, false);
   @JvmField
   @NotNull
   public static final SettingBase<DatabaseDialect> DatabaseDialect;
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DatabaseUseOwnServer = SettingBase.Companion.mkBool(SettingName.DATABASE_USE_OWN_SERVER, false);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> DatabaseC3p0Timeout = SettingBase.Companion.mkInt(SettingName.DATABASE_C3P0_TIMEOUT, 1800);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> AbsWssTestInProductionFront = SettingBase.Companion.mkBool(SettingName.ABS_WSS_TEST_IN_PRODUCTION_FRONT, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> AbsWssTestInProductionRear = SettingBase.Companion.mkBool(SettingName.ABS_WSS_TEST_IN_PRODUCTION_REAR, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> AbsWssTestInProductionAllowIfNegative = SettingBase.Companion
      .mkBool(SettingName.ABS_WSS_TEST_IN_PRODUCTION_ALLOW_IF_NEGATIVE, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> AbsWssTestInProductionAutoClosePopupOnSuccessAfterMs = SettingBase.Companion
      .mkLong(SettingName.ABS_WSS_TEST_IN_PRODUCTION_AUTO_CLOSE_POPUP_ON_SUCCESS_AFTER_MS, 2000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> AbsWssTestInProductionAutoClosePopupOnFailedAfterMs = SettingBase.Companion
      .mkLong(SettingName.ABS_WSS_TEST_IN_PRODUCTION_AUTO_CLOSE_POPUP_ON_FAILED_AFTER_MS, 5000L);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DatabaseBackupDisable = SettingBase.Companion.mkBool(SettingName.DATABASE_BACKUP_DISABLE, false);
   @JvmField
   @NotNull
   public static final SettingBase<Path> DatabaseBackupPath = SettingBase.Companion.mkPathOrNull(SettingName.DATABASE_BACKUP_PATH, false);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> DatabaseBackupMaxcount = SettingBase.Companion.mkInt(SettingName.DATABASE_BACKUP_MAXCOUNT, 5);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ShortenedFlashingEnabled = SettingBase.Companion.mkBool(SettingName.SHORTENED_FLASHING_ENABLED, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> LatestLogStorageTimestamp = SettingBase.Companion.mkLong(SettingName.LATEST_LOG_STORAGE_TIMESTAMP, 0L);
   @JvmField
   @NotNull
   public static final SettingBase<ProductionStepNecessity> ProductionBatteryLockNumberElement;
   @JvmField
   @NotNull
   public static final SettingBase<Long> HsmUpdatePopupShownLast = SettingBase.Companion.mkLong(SettingName.HSM_UPDATE_POPUP_SHOWN_LAST, 100L);
   @JvmField
   @NotNull
   public static final SettingBase<String> AppLogsExportLocation = SettingBase.Companion.mkString(SettingName.APP_LOGS_EXPORT_LOCATION, "");
   @JvmField
   @NotNull
   public static final SettingBase<String> LastPathReportDocument = SettingBase.Companion.mkString(SettingName.LAST_PATH_REPORT_DOCUMENT, "");
   @JvmField
   @NotNull
   public static final SettingBase<String> RemoteConfigChangeIbdLastSelectedDirectory = SettingBase.Companion
      .mkString(SettingName.REMOTE_CONFIG_CHANGE_IBD_LAST_SELECTED_DIRECTORY, "");
   @JvmField
   @NotNull
   public static final SettingBase<String> RemoteConfigChangeOemLastSelectedDirectory = SettingBase.Companion
      .mkString(SettingName.REMOTE_CONFIG_CHANGE_OEM_LAST_SELECTED_DIRECTORY, "");
   @JvmField
   @NotNull
   public static final SettingBase<String> LastConfigurationImportExportPath = SettingBase.Companion
      .mkString(SettingName.LAST_CONFIGURATION_IMPORT_EXPORT_PATH, "");
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ActionBarCollapsed = SettingBase.Companion.mkBool(SettingName.ACTION_BAR_COLLAPSED, false);
   @JvmField
   @NotNull
   public static final SettingBase<String> LastPathUnlockContainer = SettingBase.Companion.mkString(SettingName.LAST_PATH_UNLOCK_CONTAINER, "");
   @JvmField
   @NotNull
   public static final SettingBase<String> GoogleAnalyticsClientId = SettingBase.Companion.mkString(SettingName.GOOGLE_ANALYTICS_CLIENT_ID, "");
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> EnableGoogleAnalyticsFeature = SettingBase.Companion.mkConst(SettingName.ENABLE_GOOGLE_ANALYTICS_FEATURE, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DatabaseSettingsUiEnabled = SettingBase.Companion.mkBool(SettingName.DATABASE_SETTINGS_UI_ENABLED, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ShowDebugButtons = SettingBase.Companion.mkConst(SettingName.SHOW_DEBUG_BUTTONS, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DebugSaveCcfToDisk = SettingBase.Companion.mkBool(SettingName.DEBUG_SAVE_CCF_TO_DISK, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DatabaseDisableChecksumCheck = SettingBase.Companion.mkBool(SettingName.DATABASE_DISABLE_CHECKSUM_CHECK, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> IbdSwLicenseCheckPeriodMs = SettingBase.Companion.mkConst(SettingName.IBD_SW_LICENSE_CHECK_PERIOD_MS, 86400000L);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DisableConfigImportChecksumCheck = SettingBase.Companion
      .mkBool(SettingName.DISABLE_CONFIG_IMPORT_CHECKSUM_CHECK, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> ProductionContainerFileCacheSize = SettingBase.Companion.mkLong(SettingName.PRODUCTION_CONTAINER_FILE_CACHE_SIZE, 5L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> ProductionContainerCacheSize = SettingBase.Companion.mkLong(SettingName.PRODUCTION_CONTAINER_CACHE_SIZE, 20L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> ProductionContainerCacheExpiryTime = SettingBase.Companion
      .mkLong(SettingName.PRODUCTION_CONTAINER_CACHE_EXPIRY_TIME, 120L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutRenderServiceInspectionMs = SettingBase.Companion
      .mkLong(SettingName.TIMEOUT_RENDER_SERVICE_INSPECTION_MS, 30000L);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DebugSaveJsonToDisk = SettingBase.Companion.mkBool(SettingName.DEBUG_SAVE_JSON_TO_DISK, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> PrintPdfTimeoutImageCreation = SettingBase.Companion.mkLong(SettingName.PRINT_PDF_TIMEOUT_IMAGE_CREATION, 30000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> PrintPdfMaxImageDpi = SettingBase.Companion.mkLong(SettingName.PRINT_PDF_MAX_IMAGE_DPI, 600L);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> PrintPdfEnableDebugLogging = SettingBase.Companion.mkBool(SettingName.PRINT_PDF_ENABLE_DEBUG_LOGGING, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutHttpConnectionSeconds = SettingBase.Companion.mkLong(SettingName.TIMEOUT_HTTP_CONNECTION_SECONDS, 5L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutHttpDownloadSmallSeconds = SettingBase.Companion.mkLong(SettingName.TIMEOUT_HTTP_DOWNLOAD_SMALL_SECONDS, 5L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutHttpDownloadMediumSeconds = SettingBase.Companion.mkLong(SettingName.TIMEOUT_HTTP_DOWNLOAD_MEDIUM_SECONDS, 15L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutHttpDownloadLargeSeconds = SettingBase.Companion.mkLong(SettingName.TIMEOUT_HTTP_DOWNLOAD_LARGE_SECONDS, 60L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutHttpUploadSmallSeconds = SettingBase.Companion.mkLong(SettingName.TIMEOUT_HTTP_UPLOAD_SMALL_SECONDS, 5L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutHttpUploadMediumSeconds = SettingBase.Companion.mkLong(SettingName.TIMEOUT_HTTP_UPLOAD_MEDIUM_SECONDS, 15L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutHttpUploadLargeSeconds = SettingBase.Companion.mkLong(SettingName.TIMEOUT_HTTP_UPLOAD_LARGE_SECONDS, 60L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutHttpHelperSeconds = SettingBase.Companion.mkLong(SettingName.TIMEOUT_HTTP_HELPER_SECONDS, 20L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutUploadConfigurationSeconds = SettingBase.Companion
      .mkLong(SettingName.TIMEOUT_UPLOAD_CONFIGURATION_SECONDS, 600L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutApplyUpdates = SettingBase.Companion.mkLong(SettingName.TIMEOUT_APPLY_UPDATES, 600000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutReadMockMs = SettingBase.Companion.mkLong(SettingName.TIMEOUT_READ_MOCK_MS, 10000L);
   @JvmField
   @NotNull
   public static final SettingBase<String> IbdProfileCache = SettingBase.Companion.mkString(SettingName.IBD_PROFILE_CACHE, "");
   @JvmField
   @NotNull
   public static final SettingBase<String> OemProfileCache = SettingBase.Companion.mkString(SettingName.OEM_PROFILE_CACHE, "");
   @JvmField
   @NotNull
   public static final SettingBase<String> SpProfileCache = SettingBase.Companion.mkString(SettingName.SP_PROFILE_CACHE, "");
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> StartupToDiagnostic = SettingBase.Companion.mkBool(SettingName.STARTUP_TO_DIAGNOSTIC, false);
   @JvmField
   @NotNull
   public static final SettingBase<ProxyMode> ProxyMode;
   @JvmField
   @NotNull
   public static final SettingBase<String> ProxyAddress = SettingBase.Companion.mkString(SettingName.PROXY_ADDRESS, "");
   @JvmField
   @NotNull
   public static final SettingBase<Integer> ProxyPort = SettingBase.Companion.mkIntOrNull(SettingName.PROXY_PORT);
   @JvmField
   @NotNull
   public static final SettingBase<String> ProductionLocation = SettingBase.Companion.mkStringOrNull(SettingName.PRODUCTION_LOCATION, false);
   @JvmField
   @NotNull
   public static final SettingBase<ProductionStepNecessity> ProductionNotesElement;
   @JvmField
   @NotNull
   public static final SettingBase<String> ProductionStepOrder = SettingBase.Companion.mkString(SettingName.PRODUCTION_STEP_ORDER, "");
   @JvmField
   @NotNull
   public static final SettingBase<BikeFlashAutomatism> ProductionTransferToBike;
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ExpandConfigurationSearchByArticleNumber = SettingBase.Companion
      .mkBool(SettingName.EXPAND_CONFIGURATION_SEARCH_BY_ARTICLE_NUMBER, false);
   @JvmField
   @NotNull
   public static final SettingBase<ConfigureSource> ConfigureSource;
   @JvmField
   @NotNull
   public static final SettingBase<String> ConfigurationDbExcelFile = SettingBase.Companion.mkString(SettingName.CONFIGURATION_DB_EXCEL_FILE, "");
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> KeepConfigurationSelectionAfterTransfer = SettingBase.Companion
      .mkBool(SettingName.KEEP_CONFIGURATION_SELECTION_AFTER_TRANSFER, true);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ManufactureLogKeepFullyExportedEntriesInDb = SettingBase.Companion
      .mkBool(SettingName.MANUFACTURE_LOG_KEEP_FULLY_EXPORTED_ENTRIES_IN_DB, true);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ManufactureLogNoFileExport = SettingBase.Companion.mkBool(SettingName.MANUFACTURE_LOG_NO_FILE_EXPORT, false);
   @JvmField
   @NotNull
   public static final SettingBase<Path> LogSaveLocation = SettingBase.Companion.mkPathOrNull(SettingName.LOG_SAVE_LOCATION, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> AutoSaveProtocolsInCloud = SettingBase.Companion.mkBool(SettingName.AUTO_SAVE_PROTOCOLS_IN_CLOUD, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ServiceCaseKeepTemporaryFiles = SettingBase.Companion.mkBool(SettingName.SERVICE_CASE_KEEP_TEMPORARY_FILES, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BrcSelfUpdateTimeout = SettingBase.Companion.mkLong(SettingName.BRC_SELF_UPDATE_TIMEOUT, 120000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BrcUpdateStatusTimeout = SettingBase.Companion.mkLong(SettingName.BRC_UPDATE_STATUS_TIMEOUT, 20000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> TimeoutIbdConfiguration = SettingBase.Companion.mkLong(SettingName.TIMEOUT_IBD_CONFIGURATION, 60000L);
   @JvmField
   @NotNull
   public static final SettingBase<KeyToProceed> ProductionNextStepKey;
   @JvmField
   @NotNull
   public static final SettingBase<Long> HsmUpdateCheckFrequencyMs = SettingBase.Companion.mkLong(SettingName.HSM_UPDATE_CHECK_FREQUENCY_MS, 86400000L);
   @JvmField
   @NotNull
   public static final SettingBase<String> BdpUpdateDownloadOverride = SettingBase.Companion.mkStringOrNull(SettingName.BDP_UPDATE_DOWNLOAD_OVERRIDE, true);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ExitWithoutConfirmation = SettingBase.Companion.mkBool(SettingName.EXIT_WITHOUT_CONFIRMATION, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> RideStatisticsResetDelay = SettingBase.Companion.mkLong(SettingName.RIDE_STATISTICS_RESET_DELAY, 1000L);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> ActuatortestAlsIlluminateThreshold = SettingBase.Companion
      .mkInt(SettingName.ACTUATORTEST_ALS_ILLUMINATE_THRESHOLD, 5000000);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> ActuatortestAlsDarkenThreshold = SettingBase.Companion.mkInt(SettingName.ACTUATORTEST_ALS_DARKEN_THRESHOLD, 10000);
   @JvmField
   @NotNull
   public static final SettingBase<Double> ActuatortestSpeedSensorSuccessThresholdInKmh = SettingBase.Companion
      .mkDouble(SettingName.ACTUATORTEST_SPEED_SENSOR_SUCCESS_THRESHOLD_IN_KMH, 6.0);
   @JvmField
   @NotNull
   public static final SettingBase<Double> ActuatortestSpeedSensorShowPopupThresholdInKmh = SettingBase.Companion
      .mkDouble(SettingName.ACTUATORTEST_SPEED_SENSOR_SHOW_POPUP_THRESHOLD_IN_KMH, 3.0);
   @JvmField
   @NotNull
   public static final SettingBase<Double> ActuatortestSpeedSensorHidePopupThresholdInKmh = SettingBase.Companion
      .mkDouble(SettingName.ACTUATORTEST_SPEED_SENSOR_HIDE_POPUP_THRESHOLD_IN_KMH, 0.0);
   @JvmField
   @NotNull
   public static final SettingBase<Long> ActuatortestSpeedSensorAutoClosePopupOnSuccessAfterMs = SettingBase.Companion
      .mkLong(SettingName.ACTUATORTEST_SPEED_SENSOR_AUTO_CLOSE_POPUP_ON_SUCCESS_AFTER_MS, 3000000L);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ShowComponentTestDebugPreview = SettingBase.Companion.mkBool(SettingName.SHOW_COMPONENT_TEST_DEBUG_PREVIEW, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> AbsSkipCcfTransfer = SettingBase.Companion.mkBool(SettingName.ABS_SKIP_CCF_TRANSFER, false);
   @JvmField
   @NotNull
   public static final SettingBase<String> DatabaseCleartextUsername = SettingBase.Companion.mkStringOrNull(SettingName.DATABASE_CLEARTEXT_USERNAME, false);
   @JvmField
   @NotNull
   public static final SettingBase<String> DatabaseCleartextPassword = SettingBase.Companion.mkStringOrNull(SettingName.DATABASE_CLEARTEXT_PASSWORD, false);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> RemoteBikeConfigurationSchemaVersion = SettingBase.Companion
      .mkInt(SettingName.REMOTE_BIKE_CONFIGURATION_SCHEMA_VERSION, 5);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> SkipContainerPkiChecks = SettingBase.Companion.mkBool(SettingName.SKIP_CONTAINER_PKI_CHECKS, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> DebugFocusHandling = SettingBase.Companion.mkBool(SettingName.DEBUG_FOCUS_HANDLING, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BleRadioScanRefreshPeriod = SettingBase.Companion.mkLong(SettingName.BLE_RADIO_SCAN_REFRESH_PERIOD, 5000L);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ShowProductionDataUploadFeature = SettingBase.Companion
      .mkConst(SettingName.SHOW_PRODUCTION_DATA_UPLOAD_FEATURE, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ShowActuatortestAlsBrightnesFeature = SettingBase.Companion
      .mkBool(SettingName.SHOW_ACTUATORTEST_ALS_BRIGHTNES_FEATURE, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ShowBlePairingDynamic = SettingBase.Companion.mkConst(SettingName.SHOW_BLE_PAIRING_DYNAMIC, true);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> ArticleNumberLength = SettingBase.Companion.mkInt(SettingName.ARTICLE_NUMBER_LENGTH, 30);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> enableBct = SettingBase.Companion.mkConst(SettingName.ENABLE_BCT, true);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> bctEnableBikeIdRetrieval = SettingBase.Companion.mkConst(SettingName.BCT_ENABLE_BIKE_ID_RETRIEVAL, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> NativeBes2Diagnosis = SettingBase.Companion.mkConst(SettingName.NATIVE_BES2_DIAGNOSIS, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2ReadCancelTimeoutMs = SettingBase.Companion.mkLong(SettingName.BES2_READ_CANCEL_TIMEOUT_MS, 10000L);
   @JvmField
   @NotNull
   public static final SettingBase<Double> Bes2HidMessageInterval = SettingBase.Companion.mkDouble(SettingName.BES2_HID_MESSAGE_INTERVAL, 0.0);
   @JvmField
   @NotNull
   public static final SettingBase<Double> Bes2Bui27xHidMessageInterval = SettingBase.Companion.mkDouble(SettingName.BES2_BUI27X_HID_MESSAGE_INTERVAL, 10.0);
   @JvmField
   @NotNull
   public static final SettingBase<Double> Bes2Bui350HidMessageInterval = SettingBase.Companion.mkDouble(SettingName.BES2_BUI350_HID_MESSAGE_INTERVAL, 0.0);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> Bes2Bui350HidTimeout = SettingBase.Companion.mkInt(SettingName.BES2_BUI350_HID_TIMEOUT, 600);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> Bes2Bui350CanTimeout = SettingBase.Companion.mkInt(SettingName.BES2_BUI350_CAN_TIMEOUT, 200);
   @JvmField
   @NotNull
   public static final SettingBase<String> Bes2Fingerprint = SettingBase.Companion.mkString(SettingName.BES2_FINGERPRINT, "");
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2BuiOnboardConditionPollingMs = SettingBase.Companion
      .mkLong(SettingName.BES2_BUI_ONBOARD_CONDITION_POLLING_MS, 1000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2BuiBatteryFblPingCounterDelay = SettingBase.Companion
      .mkLong(SettingName.BES2_BUI_BATTERY_FBL_PING_COUNTER_DELAY_MS, 1400L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2UdsComponentTesterPresentPollingMs = SettingBase.Companion
      .mkLong(SettingName.BES2_UDS_COMPONENT_TESTER_PRESENT_POLLING_MS, 2000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2ConnectDebounceMs = SettingBase.Companion.mkLong(SettingName.BES2_CONNECT_DEBOUNCE_MS, 500L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2UserRoleStatemachineDebounceMs = SettingBase.Companion
      .mkLong(SettingName.BES2_USER_ROLE_STATEMACHINE_DEBOUNCE_MS, 100L);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> Bes2ConnectRetryLimit = SettingBase.Companion.mkInt(SettingName.BES2_CONNECT_RETRY_LIMIT, 10);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2ConnectRetryDelayMs = SettingBase.Companion.mkLong(SettingName.BES2_CONNECT_RETRY_DELAY_MS, 200L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2FunctionalTesterPresentIntervalMs = SettingBase.Companion
      .mkLong(SettingName.BES2_FUNCTIONAL_TESTER_PRESENT_INTERVAL_MS, 3000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2GearBoxPropertiesTimeoutMs = SettingBase.Companion.mkLong(SettingName.BES2_GEAR_BOX_PROPERTIES_TIMEOUT_MS, 15000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> OemFlashSuccessBikeShutdownWaitMs = SettingBase.Companion
      .mkLong(SettingName.OEM_FLASH_SUCCESS_BIKE_SHUTDOWN_WAIT_MS, 3000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> IbdFlashSuccessBikeShutdownWaitMs = SettingBase.Companion
      .mkLong(SettingName.IBD_FLASH_SUCCESS_BIKE_SHUTDOWN_WAIT_MS, 6000L);
   @JvmField
   @NotNull
   public static final SettingBase<Integer> ConfigurationImportAndExportLimit = SettingBase.Companion
      .mkInt(SettingName.CONFIGURATION_IMPORT_AND_EXPORT_LIMIT, 5000);
   @JvmField
   @NotNull
   public static final SettingBase<Long> BikeInitializationPopupHideDelay = SettingBase.Companion
      .mkLong(SettingName.BIKE_INITIALIZATION_POPUP_HIDE_DELAY, 300L);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> ProductionViewSmallResolution = SettingBase.Companion.mkBool(SettingName.PRODUCTION_VIEW_SMALL_RESOLUTION, false);
   @JvmField
   @NotNull
   public static final SettingBase<ExternalUrls> ExternalUrls;
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> EnableBes2UdsLogging = SettingBase.Companion.mkConst(SettingName.ENABLE_BES2_UDS_LOGGING, false);
   @JvmField
   @NotNull
   public static final SettingBase<Boolean> EnableEmbeddedBrowser = SettingBase.Companion.mkConst(SettingName.ENABLE_EMBEDDED_BROWSER, false);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2FlashRequestRepetitionDelay = SettingBase.Companion
      .mkLong(SettingName.BES2_FLASH_REQUEST_REPETITION_DELAY_MS, 1000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2Bui330FlashFinishProcessTimeout = SettingBase.Companion
      .mkLong(SettingName.BES2_BUI330_FLASH_FINISH_PROCESS_TIMEOUT_MS, 150000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2Bui330FlashPreconditionCheckTimeout = SettingBase.Companion
      .mkLong(SettingName.BES2_BUI330_FLASH_PRECONDITION_CHECK_TIMEOUT_MS, 30000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2Bui330FlashMassStorageTimeout = SettingBase.Companion
      .mkLong(SettingName.BES2_BUI330_FLASH_MASS_STORAGE_TIMEOUT_MS, 60000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2Bui330FlashMassStorageExitTimeout = SettingBase.Companion
      .mkLong(SettingName.BES2_BUI330_FLASH_MASS_STORAGE_EXIT_TIMEOUT_MS, 30000L);
   @JvmField
   @NotNull
   public static final SettingBase<Long> Bes2Bui330FlashStartProcessTimeout = SettingBase.Companion
      .mkLong(SettingName.BES2_BUI330_FLASH_START_PROCESS_TIMEOUT_MS, 10000L);

   static {
      SettingBase.Companion this_$iv = SettingBase.Companion;
      SettingName base$iv = SettingName.LANGUAGE;
      Enum defaultValue$iv = BdLanguage.ENGLISH;
      int $i$f$mkEnum = 0;
      Language = this_$iv.mkEnum(BdLanguage.class, base$iv, (BdLanguage)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.UNIT_SYSTEM;
      defaultValue$iv = com.bosch.ebike.diagnostic.common.common.settings.data.UnitSystem.METRIC;
      $i$f$mkEnum = 0;
      UnitSystem = this_$iv.mkEnum(UnitSystem.class, base$iv, (UnitSystem)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.TEMPERATURE_UNIT;
      defaultValue$iv = com.bosch.ebike.diagnostic.common.common.settings.data.TemperatureUnit.CELSIUS;
      $i$f$mkEnum = 0;
      TemperatureUnit = this_$iv.mkEnum(TemperatureUnit.class, base$iv, (TemperatureUnit)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.DATABASE_DIALECT;
      int $i$f$mkEnumOrNull = 0;
      DatabaseDialect = this_$iv.mkEnumOrNull(DatabaseDialect.class, base$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.PRODUCTION_BATTERY_LOCK_NUMBER_ELEMENT;
      defaultValue$iv = ProductionStepNecessity.OPTIONAL;
      $i$f$mkEnum = 0;
      ProductionBatteryLockNumberElement = this_$iv.mkEnum(ProductionStepNecessity.class, base$iv, (ProductionStepNecessity)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.PROXY_MODE;
      defaultValue$iv = com.bosch.ebike.diagnostic.common.common.settings.data.ProxyMode.DISABLE;
      $i$f$mkEnum = 0;
      ProxyMode = this_$iv.mkEnum(ProxyMode.class, base$iv, (ProxyMode)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.PRODUCTION_NOTES_ELEMENT;
      defaultValue$iv = ProductionStepNecessity.OPTIONAL;
      $i$f$mkEnum = 0;
      ProductionNotesElement = this_$iv.mkEnum(ProductionStepNecessity.class, base$iv, (ProductionStepNecessity)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.PRODUCTION_TRANSFER_TO_BIKE;
      defaultValue$iv = BikeFlashAutomatism.MANUALLY;
      $i$f$mkEnum = 0;
      ProductionTransferToBike = this_$iv.mkEnum(BikeFlashAutomatism.class, base$iv, (BikeFlashAutomatism)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.CONFIGURE_SOURCE;
      defaultValue$iv = com.bosch.ebike.diagnostic.common.common.settings.data.ConfigureSource.DATABASE;
      $i$f$mkEnum = 0;
      ConfigureSource = this_$iv.mkEnum(ConfigureSource.class, base$iv, (ConfigureSource)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.PRODUCTION_NEXT_STEP_KEY;
      defaultValue$iv = KeyToProceed.TAB_OR_ENTER;
      $i$f$mkEnum = 0;
      ProductionNextStepKey = this_$iv.mkEnum(KeyToProceed.class, base$iv, (KeyToProceed)defaultValue$iv);
      this_$iv = SettingBase.Companion;
      base$iv = SettingName.EXTERNAL_URLS;
      defaultValue$iv = com.bosch.ebike.diagnostic.common.common.settings.data.ExternalUrls.PROD;
      $i$f$mkEnum = 0;
      ExternalUrls = this_$iv.mkEnum(ExternalUrls.class, base$iv, (ExternalUrls)defaultValue$iv);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010+\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00120\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00100\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00102\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u00106\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u000107070\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010?\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010A0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010O\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010Q\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00010R0R0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010S\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010T\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010U\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010V\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010X\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010Z\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00010[0[0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010_\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010d\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010g\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010h\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010i\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00010j0j0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010k\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010l\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010m\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010o\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00010p0p0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010q\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00010j0j0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u001e\u0010s\u001a\u0010\u0012\f\u0012\n 8*\u0004\u0018\u00010t0t0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010u\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010w\u001a\b\u0012\u0004\u0012\u00020x0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010z\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010|\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010}\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0083\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\u00160\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0087\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0088\u0001\u001a\u0012\u0012\u000e\u0012\f 8*\u0005\u0018\u00010\u0089\u00010\u0089\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u008d\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u008e\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0091\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0092\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0093\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0094\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0096\u0001\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R!\u0010\u0097\u0001\u001a\u0012\u0012\u000e\u0012\f 8*\u0005\u0018\u00010\u0098\u00010\u0098\u00010\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0099\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u009b\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u009c\u0001",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/Setting$Companion;",
            "",
            "()V",
            "AbsSkipCcfTransfer",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "AbsWssTestInProductionAllowIfNegative",
            "AbsWssTestInProductionAutoClosePopupOnFailedAfterMs",
            "",
            "AbsWssTestInProductionAutoClosePopupOnSuccessAfterMs",
            "AbsWssTestInProductionFront",
            "AbsWssTestInProductionRear",
            "ActionBarCollapsed",
            "ActuatortestAlsDarkenThreshold",
            "",
            "ActuatortestAlsIlluminateThreshold",
            "ActuatortestSpeedSensorAutoClosePopupOnSuccessAfterMs",
            "ActuatortestSpeedSensorHidePopupThresholdInKmh",
            "",
            "ActuatortestSpeedSensorShowPopupThresholdInKmh",
            "ActuatortestSpeedSensorSuccessThresholdInKmh",
            "AppLogsExportLocation",
            "",
            "ArticleNumberLength",
            "AutoSaveProtocolsInCloud",
            "BdpUpdateDownloadOverride",
            "Bes2Bui27xHidMessageInterval",
            "Bes2Bui330FlashFinishProcessTimeout",
            "Bes2Bui330FlashMassStorageExitTimeout",
            "Bes2Bui330FlashMassStorageTimeout",
            "Bes2Bui330FlashPreconditionCheckTimeout",
            "Bes2Bui330FlashStartProcessTimeout",
            "Bes2Bui350CanTimeout",
            "Bes2Bui350HidMessageInterval",
            "Bes2Bui350HidTimeout",
            "Bes2BuiBatteryFblPingCounterDelay",
            "Bes2BuiOnboardConditionPollingMs",
            "Bes2ConnectDebounceMs",
            "Bes2ConnectRetryDelayMs",
            "Bes2ConnectRetryLimit",
            "Bes2Fingerprint",
            "Bes2FlashRequestRepetitionDelay",
            "Bes2FunctionalTesterPresentIntervalMs",
            "Bes2GearBoxPropertiesTimeoutMs",
            "Bes2HidMessageInterval",
            "Bes2ReadCancelTimeoutMs",
            "Bes2UdsComponentTesterPresentPollingMs",
            "Bes2UserRoleStatemachineDebounceMs",
            "BikeInitializationPopupHideDelay",
            "BleRadioScanRefreshPeriod",
            "BrcSelfUpdateTimeout",
            "BrcUpdateStatusTimeout",
            "ConfigurationDbExcelFile",
            "ConfigurationImportAndExportLimit",
            "ConfigureSource",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/ConfigureSource;",
            "kotlin.jvm.PlatformType",
            "DatabaseBackupDisable",
            "DatabaseBackupMaxcount",
            "DatabaseBackupPath",
            "Ljava/nio/file/Path;",
            "DatabaseC3p0Timeout",
            "DatabaseCleartextPassword",
            "DatabaseCleartextUsername",
            "DatabaseDialect",
            "Lcom/bosch/ebike/diagnostic/common/common/datamodel/db/DatabaseDialect;",
            "DatabaseDisableChecksumCheck",
            "DatabasePath",
            "DatabaseSettingsUiEnabled",
            "DatabaseUrl",
            "DatabaseUseOwnServer",
            "DebugFocusHandling",
            "DebugSaveCcfToDisk",
            "DebugSaveJsonToDisk",
            "DiagnosticTileEnabledForWorker",
            "DisableConfigImportChecksumCheck",
            "EnableBes2UdsLogging",
            "EnableEmbeddedBrowser",
            "EnableGoogleAnalyticsFeature",
            "ExitWithoutConfirmation",
            "ExpandConfigurationSearchByArticleNumber",
            "ExternalUrls",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/ExternalUrls;",
            "GoogleAnalyticsClientId",
            "HsmUpdateCheckFrequencyMs",
            "HsmUpdatePopupShownLast",
            "IbdFlashSuccessBikeShutdownWaitMs",
            "IbdProfileCache",
            "IbdSwLicenseCheckPeriodMs",
            "KeepConfigurationSelectionAfterTransfer",
            "Language",
            "Lcom/bosch/ebike/diagnostic/common/common/language/BdLanguage;",
            "LastConfigurationImportExportPath",
            "LastPathReportDocument",
            "LastPathUnlockContainer",
            "LatestLogStorageTimestamp",
            "LogSaveLocation",
            "ManufactureLogKeepFullyExportedEntriesInDb",
            "ManufactureLogNoFileExport",
            "NativeBes2Diagnosis",
            "OemFlashSuccessBikeShutdownWaitMs",
            "OemProfileCache",
            "PrintPdfEnableDebugLogging",
            "PrintPdfMaxImageDpi",
            "PrintPdfTimeoutImageCreation",
            "ProductionBatteryLockNumberElement",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/ProductionStepNecessity;",
            "ProductionContainerCacheExpiryTime",
            "ProductionContainerCacheSize",
            "ProductionContainerFileCacheSize",
            "ProductionLocation",
            "ProductionNextStepKey",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/KeyToProceed;",
            "ProductionNotesElement",
            "ProductionStepOrder",
            "ProductionTransferToBike",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/BikeFlashAutomatism;",
            "ProductionViewSmallResolution",
            "ProxyAddress",
            "ProxyMode",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/ProxyMode;",
            "ProxyPort",
            "RemoteBikeConfigurationSchemaVersion",
            "RemoteConfigChangeIbdLastSelectedDirectory",
            "RemoteConfigChangeOemLastSelectedDirectory",
            "RideStatisticsResetDelay",
            "ServiceCaseKeepTemporaryFiles",
            "ShortenedFlashingEnabled",
            "ShowActuatortestAlsBrightnesFeature",
            "ShowBlePairingDynamic",
            "ShowComponentTestDebugPreview",
            "ShowDebugButtons",
            "ShowProductionDataUploadFeature",
            "SkipContainerPkiChecks",
            "SpProfileCache",
            "StartupToDiagnostic",
            "TemperatureUnit",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/TemperatureUnit;",
            "TimeoutApplyUpdates",
            "TimeoutHttpConnectionSeconds",
            "TimeoutHttpDownloadLargeSeconds",
            "TimeoutHttpDownloadMediumSeconds",
            "TimeoutHttpDownloadSmallSeconds",
            "TimeoutHttpHelperSeconds",
            "TimeoutHttpUploadLargeSeconds",
            "TimeoutHttpUploadMediumSeconds",
            "TimeoutHttpUploadSmallSeconds",
            "TimeoutIbdConfiguration",
            "TimeoutReadMockMs",
            "TimeoutRenderServiceInspectionMs",
            "TimeoutUploadConfigurationSeconds",
            "UnitSystem",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/data/UnitSystem;",
            "WorkerDesk",
            "bctEnableBikeIdRetrieval",
            "enableBct",
            "eds-common"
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
