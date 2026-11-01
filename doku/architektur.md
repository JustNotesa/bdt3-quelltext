# Architektur

Überblick über den Aufbau des DiagnosticTool 3 (8.9.5), wie er sich aus dem Quelltext ergibt.
Stand 2026-11-01. Die Modulbeschreibungen wurden mit MiniMax aus dem Code gelesen und stichprobenartig
gegengeprüft (Klassennamen per `find`/`grep`). Aussagen zum Verhalten stammen aus dem Quelltext, nicht aus
einem Test mit echtem Rad.

## Was ist ein Modul?
Ein Modul ist **ein Bosch-Jar** (`entpackt/app/lib/<modul>.jar`). Im Quelltext liegt jedes Modul in
`module/<modul>-8.9.5/` (die Version steht im Ordnernamen; die Liste steht in `werkzeuge/module.txt`).
- Java in `src/main/java`, Ressourcen in `src/main/resources` (Bilder, Texte, `.proto`, bei den UI-Modulen
  auch die **originalen Kotlin-Quellen** `.kt` von Bosch).
- Es gibt 59 Bosch-Module. Dazu kommt unser eigenes Modul `kotlin-bruecke` (siehe `abweichungen.md`).
- Abhängigkeiten zwischen den Modulen bilden keine Zyklen (siehe unten).
- Technik: Java 17 (mit Vorschaufunktionen), JavaFX, Guice (Dependency Injection), MvvmFX, Kotlin-Coroutinen,
  OkHttp/Moshi (REST), Hibernate/H2 (Datenbank), Protobuf, JNA (native Bibliotheken).

## Modulgruppen
| Gruppe | Module |
|---|---|
| Oberfläche (UI) | `bdp-ui`, `eds-ui`, `eds-bdp-ui`, `eds-bdp-ui-bct`, `eds-bdp-ui-browser` |
| Ressourcen (ohne Java) | `bdp-ui-resources`, `eds-ui-resources`, `eds-bdp-ui-resources`, `eds-bdp-ui-bct-resources`, `eds-bdp-ui-lib-resources` |
| Fach/Feature | `bdp-feature`, `bdp-domain`, `domain-bike`, `eds-domain`, `eds-domain-bct`, `-bes2`, `-bes2-cff`, `-bes3`, `-bes3-ccf`, `-bes3-mf`, `-obc`, `-persistence`, `-reports`, `-issues`, `-permissions`, `-system-state`, `-crypto`, `-crypto-blacklist`, `-hsm`, `-securitymodule`, `-securitymodule-obc`, `-swsm` |
| Adapter (Fachschicht ↔ Hardware/Cloud) | `eds-adapter-bct`, `-bes2`, `-bes3`, `-lbtp`, `-obc`, `-yubi`, `-credentials-win`, dazu `bdp-communication-adapter`, `eds-bdp-services` |
| Kommunikation / Nachrichtenbus / Diagnose | `eds-communication`, `eds-communication-bct`, `eds-communication-bike3`, `diagnostic-v2.6.9_102.1.1-573` (BES3-MessageBus und Protobuf-Datentypen) |
| Server-Clients (REST) | `bdp-ga-client`, `bdp-obc-client`, `-bes2-client`, `-bike-configuration-client`, `-digital-service-book-client`, `-field-data-client`, `-kms-client`, `-partner-client`, `bdp-service-case-client`, `bdp-service-case-SP-client` |
| Grundlagen / Framework | `eds-common`, `eds-common-bus`, `eds-common-service`, `domain-framework` |
| Unser Modul | `kotlin-bruecke` |

Zwei verschiedene „Busse“ nicht verwechseln:
- **`eds-common-bus`** (`com.bosch.ebike.diagnostic.common.bus.Bus`): interner Bus des Tools. Teilnehmer
  (`Participant`) haben URI-Adressen, bieten Datenpunkte und Methoden an. Alle Fachdienste hängen daran.
- **`diagnostic-v2.6.9…`** (`com.bosch.ebike.messagebus.MessageBus`): der BES3-Nachrichtenbus des Rads
  (Protobuf-Nachrichten, Gateways, Broker). Er spricht mit dem Rad.

## Abhängigkeitsstufen
Aus dem Bytecode ermittelt (`jdeps`), vollständig in `modul-abhaengigkeiten.md`. Stufe 0 hängt von keinem
anderen Bosch-Modul ab. Jede Stufe nutzt nur tiefere.

| Stufe | Module (Kurzform) |
|---|---|
| 0 | alle REST-Clients, alle `*-resources`, `diagnostic`, `eds-common`, `eds-domain-bes3-ccf`, `-bes3-mf`, `-crypto-blacklist` |
| 1 | `eds-common-service`, `eds-domain-crypto`, `eds-ui` |
| 2 | `eds-common-bus` |
| 3 | `domain-framework`, `eds-communication`, `eds-domain-securitymodule` |
| 4 | `eds-communication-bct`, `-bike3`, `eds-domain-hsm`, `-securitymodule-obc`, `-swsm`, `-system-state` |
| 5 | `eds-adapter-yubi`, `eds-domain-issues`, `-permissions` |
| 6 | `domain-bike` |
| 7 | `eds-domain` |
| 8 | `eds-adapter-credentials-win`, `-lbtp`, `eds-domain-bct`, `-bes2`, `-bes3`, `-persistence` |
| 9 | `eds-adapter-bct`, `-bes2`, `-bes3`, `eds-bdp-services`, `eds-domain-bes2-cff`, `-obc` |
| 10 | `bdp-feature`, `eds-adapter-obc` |
| 11 | `eds-domain-reports` |
| 12 | `bdp-domain`, `eds-bdp-ui` |
| 13 | `bdp-communication-adapter`, `eds-bdp-ui-browser` |
| 14 | `eds-bdp-ui-bct` |
| 15 | `bdp-ui` (hängt an fast allem; hier läuft der Start) |

## Programmstart
Beim Mac-Start ruft `macport.MacLauncher` (unser Starter, `../../mac-port/`) die Bosch-Klasse
`com.bosch.ebike.diagnostic.bdp.ui.MainLauncher` auf. Ab dort (alles in `bdp-ui`, Datei
`DiagnosticApp.java`):

1. `MainLauncher.main` → `DiagnosticApp.main`: setzt einen Handler für unbehandelte Ausnahmen und ruft
   JavaFX `launch(args)`.
2. `DiagnosticApp.start(Stage)`:
   - Fenster maximieren, `HttpsConfigurationProvider.initTLS()` (TLS-Einstellungen).
   - Alle Guice-Module anlegen (rund 40, z. B. `DiagnosticAppModule`, `MessageBusModule`, `WinUsbModule`,
     `Bes2AdapterModule`, `Bes3AdapterModule`, `FeatureModule`, `DatabaseModule`, `YubiHsmModule`,
     `CredentialManagerModule`) und `Guice.createInjector(…)`.
   - `injector.injectMembers(this)`.
   - `ServiceInitializer.initServices()`: startet die Dienste und Bus-Teilnehmer, zuerst die nötigen
     synchron, den Rest im Hintergrund (Thread-Pool). Danach werden Initialisierungsfehler geprüft
     (`onServiceInitializationDone`).
   - Protokolliert den Start (`Started BDP version is …`, hier zählt `CurrentBdpVersion`),
     meldet „Tool ist gestartet“ über den Bus (`OnApplicationStart`).
   - Baut die Haupt-Ansicht (`BdApplicationView` mit `BdApplicationViewModel`, MvvmFX) und setzt den Fenstertitel.
   - `ApplicationService.init()` → Startseite; ohne Anmeldung erscheint die Login-Ansicht.
3. Beim Beenden: `ServiceInitializer.shutdown()`.

Hinweis: `@ImplementedBy` für `UsbControlService` kommt über unseren Nachtrag in den Bytecode (siehe `abweichungen.md`).
Die Reihenfolge der Dienste legt `eds-common-service` fest (`AbstractService` mit Abhängigkeiten, `ServicesInitializer`).

## Weg einer Rad-Verbindung (USB, BES3/Smart System)
Details und Verdachtsstellen: `usb-analyse.md`.
```
Rad / Bedieneinheit (BRC)  --USB-->  Windows: BdWinUsb.dll (hier fehlt der Mac-Ersatz)
   │
   ▼  eds-communication
UsbControlServiceImpl (Default-Paket) – erkennt Geräte, meldet Verbinden/Trennen (WinUsb, WinUsbJna)
   │  UsbEventData
   ▼  eds-communication-bike3
UsbCommunicatorImpl – wählt BRC, setzt zurück, MTU/Kanäle, Zustandsmaschine
   ▼
McspServiceImpl – MCSP-Kanäle, Segmentierung, Protokollversion prüfen
   ▼
UsbGateway – übersetzt MCSP-Frames ⇄ BES3-MessageBus-Nachrichten (registriert sich beim Broker)
   ▼  diagnostic (MessageBus, AppGateway, Broker)
Bes3-Adapter (eds-adapter-bes3) + eds-domain-bes3 (Bes3BusBikeInformationService, BikeSession, Flash)
   ▼  eds-common-bus
Fachdienste (domain-bike, eds-domain, bdp-domain, bdp-feature) als Participants
   ▼
Oberfläche (eds-bdp-ui, bdp-ui, MvvmFX-ViewModels abonnieren Datenpunkte als Flow)
```
Parallel gibt es:
- **BES2** (ältere Räder): `eds-adapter-bes2` mit HID/USB und UDS statt MessageBus.
- **BCT** (Batterie-Kapazitätstest-Gerät): `eds-communication-bct` → `eds-adapter-bct` → `eds-domain-bct` → `eds-bdp-ui-bct`.
- **Cloud**: `eds-domain-obc` (Login/OAuth, Lizenz, URLs) und die REST-Clients `bdp-obc-*`.
- **Sicherheitsmodul**: `eds-domain-securitymodule` wählt zwischen YubiHSM-Dongle (`eds-domain-hsm`,
  `eds-adapter-yubi`) und Software-Modul (`eds-domain-swsm`); Zertifikate prüft `eds-domain-crypto`.

## Alle 59 Module (plus `kotlin-bruecke`)
Spalte „Dateien“: Java-Dateien / Ressourcen-Dateien. Beschreibung und Schlüsselklassen stammen aus einer
maschinellen Auswertung des Quelltexts (MiniMax). Die Klassennamen wurden gegen den Quelltext geprüft, die Zwecke
nur stichprobenartig. Der Modulordner heißt `<name>-8.9.5` (außer `bdp-ga-client`, `diagnostic-…`, `kotlin-bruecke`).

| Modul | Dateien | Zweck | Schlüsselklassen |
|---|---|---|---|
| bdp-communication-adapter | 16 / 2 | Adapter-Schicht des BDP, die die internen Domänen-Schnittstellen (Service Book, IBD-/Firmware-Update) auf die Bosch-OBC-Cloud-APIs (generierte OpenAPI-Clients) … | CommunicationAdapterModule, Bes3IbdUpdateFacadeImpl, Bes2IbdUpdateFacadeImpl, ServiceBookCloudFacadeImpl |
| bdp-domain | 102 / 41 | Domänen-/Service-Schicht des DiagnosticTool 3 (102 Top-Level-Klassen in 30 Paketen unter …bdp.domain.service.*): Bus-Participants (Adapter mit Datenpunkten, … | DongleRoleService, SpringStateMachine, StateMachineParticipant, ComponentTestsService |
| bdp-feature | 198 / 2 | Feature-/Anwendungsschicht des DiagnosticTool 3 – bündelt die Fachfunktionen (Diagnose-Übersicht, Service-Inspektion, Software-/Bike-Update, Release-Set-Prüfung, … | FeatureModule, FeatureServices, BikeCommunicationStateService |
| bdp-ga-client | 28 / 2 | Generierter HTTP-Client für Google Analytics (Measurement Protocol) zum Senden von Nutzungs-/Eventdaten aus dem DiagnosticTool | GoogleAnalyticsApi, MeasurementDTO, MeasurementDTOEvents, MeasurementDTOParams |
| bdp-obc-bes2-client | 69 / 2 | HTTP-Client für den BES2-Server (https://bes2.connected-biking.cloud) – Anlegen von Software-Komponenten, Applications, Release-Sets und Update-Sets sowie … | SoftwareComponentControllerApi, ApplicationControllerApi, ReleaseSetControllerApi, UpdateSetControllerApi |
| bdp-obc-bike-configuration-client | 42 / 2 | Client für die Rad-Konfigurations-Backend (https://api.connected-biking.cloud/bike-configuration) – Bike-ID ändern, Komponenten deaktivieren, Tuning-Erkennung … | BikeServiceApi, LockingApi, SelfServiceApi, UpdateBikeIdContainerRequestBody |
| bdp-obc-client | 103 / 2 | Zentraler OBC-Client gegen https://api.connected-biking.cloud/bdp – Benutzerprofil, Systemstatus, Update-Sets fürs einzelne Rad, Software-Release-Sets, … | UserProfileApi, IndividualBikeUpdateApi, RemoteConfigurationChangeApi, KmsFacadeApi |
| bdp-obc-digital-service-book-client | 80 / 2 | Client für das digitale Serviceheft (https://service-book.prod.connected-biking.cloud) – Service-Records anlegen/lesen/löschen, Datei eines Service-Records laden, … | DigitalServiceBookApi, ExtendedServiceRecordResponse, SingleServiceRecordResponse, ServiceRecordCreateBody |
| bdp-obc-field-data-client | 29 / 2 | Telemetrie-/Field-Data-Client (https://field-data.prod.connected-biking.cloud) – Plattform-Reports und Session-Daten der AUI-Telemetrie übertragen | FieldDataApi, InlineObject, TelemetryPlatformsAuiPlatformReportsPlatformData, TelemetryPlatformsAuiSessionsSessionIdSessionData |
| bdp-obc-kms-client | 40 / 2 | Client für die KMS-Fassade (https://api.connected-biking.cloud/kms-facade) – Zertifikate ausstellen/erneuern, Zertifikatskette laden sowie … | PublicApi, InternalApi, IssueCertificateResponse, Bes2Challenge |
| bdp-obc-partner-client | 107 / 2 | Client für die Partner-/Marken-Verwaltung (https://api.stage.connected-biking.cloud/partner – Default zeigt auf Stage) – BDP-/SP-/OEM-/IBD-Benutzerprofile, Marken, … | BdpUserProfileControllerApi, BrandControllerApi, InstallationCertificateControllerApi, IbdAccountLicenseControllerApi |
| bdp-service-case-SP-client | 70 / 2 | Client für die Service-Case-/CRM-Schnittstelle des Servicepartners (https://crm-sf-api.prod.connected-biking.cloud) – Servicefälle (Case), Kontakte, Leads, Assets, … | CaseApi, CasesApi, IdentityApi, DiagnosticReportApi |
| bdp-service-case-client | 29 / 2 | Minimaler Client nur für Anhang-/Attachment-Downloads im Service-Case-Bereich | AttachmentApi, Attachment, AttachmentDTO, AttachmentResponse |
| bdp-ui | 1036 / 332 | JavaFX/MVVM-Oberfläche des DiagnosticTool 3 (MvvmFX + Guice) | MainLauncher, DiagnosticApp, DiagnosticAppModule, BdApplicationFrame |
| bdp-ui-resources | 0 / 169 | Reine Ressourcen ohne Java-Code: Logging-Konfiguration und das Open-Source-Disclosure-Dokument samt Lizenztexten Drittanbieter | – |
| diagnostic-v2.6.9_102.1.1-573 | 866 / 4 | Grundlage des BES3-Nachrichtenbus (MessageBus) mit DataPoint-/Event-/Method-Modell, Adressen und den daraus generierten Protobuf-Datentypen | MessageBus, Broker, AppGateway, Gateway |
| domain-bike | 54 / 183 | Generische, generationenübergreifende Fahrrad-Domäne: Komponenten-/Issue-Teilnehmer (Bus-Participants), Produktcode→Typvariante-Mapping, … | BikeInformationService, ComponentParticipant, ProductParticipant, IbdConfigurationApplier |
| domain-framework | 289 / 3 | Fachliches Domänenmodell und Adressverzeichnis (AddressBooks) für Rad/Komponenten/OBC – also „was gibt es am eBike und welche Datenpunkte/Methoden bietet es“ | Bike, Component, ComponentDataPoints, Tools |
| eds-adapter-bct | 4 / 2 | Adapter für die Bosch-Batterie (BCT/BBP) am BDP: übersetzt BES3-BCT-Protokollkommandos in die Domänen-API (BctInterface) und meldet Verbindungswechsel nach außen | BctImpl, Bes3BctAdapter, Bes3StatusMapper, Bes3BctDataminingMapper |
| eds-adapter-bes2 | 267 / 2 | Vollständiger Adapter für BES2-eBikes (ältere Generation): HID/USB-Transport, UDS-Diagnose, Komponenten-/Blitz-Adapter je Bauteil (BUI, BBP1/2, BDU, BAS) | Bes2Gateway, Bes2Uds, Bes2UdsAdapterImpl, HidAdapterImpl |
| eds-adapter-bes3 | 36 / 2 | Adapter für BES3-eBikes (neueste Generation): Komponenten-Kommunikation über den Message-Bus statt UDS | Bes3BikeAdapterImpl, Bes3ComponentAdapterImpl, BikeStateImpl, DataPointCacheManagerImpl |
| eds-adapter-credentials-win | 4 / 2 | Anbindung des Windows-Anmeldespeichers (Credential Manager) für Benutzer/Passwörter; auf dem Mac durch unseren Schlüsselbund-Ersatz überdeckt | CredentialManagerImpl, WindowsCredentialsAdvapi32, RawCredentials, CredentialManagerModule |
| eds-adapter-lbtp | 6 / 2 | Adapter für das LBTP-Protokoll (Datei-/Ressourcentransfer zum Rad) | LbtpAdapterImpl, LbtpAdapterModule, LbtpAdapterServiceInitializer |
| eds-adapter-obc | 3 / 2 | Adapter für die Bosch-OBC-Cloud – liefert Berechtigungen (Permissions) und den Reset-Tuning-Detection-Container per HTTP | ObcAdapterModule, ObcPermissionsFacadeImpl, ObcResetTuningDetectionFacadeImpl |
| eds-adapter-yubi | 11 / 2 | Anbindung des YubiHSM-Dongles (HSM) über JNA – Schlüsselerzeugung, Signaturen, Zertifikatsketten und Sessions | YubiHsmDriver, YubiSession, YubiHsmBinding, YubiHsmModule |
| eds-bdp-services | 4 / 2 | Fachdienst für die Garantieprüfung der Batterie (BBP): bewertet Kaufdatum, Fertigungsdatum, Ladezyklen und Kapazitätstest | BctBbpGuaranteeService, BctBbpGuaranteeServiceImpl, TestResultAssessment, BctBbpGuaranteeServiceModule |
| eds-bdp-ui | 236 / 48 | Gemeinsame UI-Basisbibliothek: Basis-ViewModel/Model für alle Module, Popup-Infrastruktur mit Prioritäts-Queue, Kommunikations-Fortschrittsanzeige, Statusleiste, … | BdModuleViewModel, BdModuleModel, BdPopupManager, PopupPriority |
| eds-bdp-ui-bct | 112 / 75 | Fach-UI des BCT-Teilmoduls (Batterie-Diagnose: BBP-Batterie, Kapazitätstest, Winterlagerung, BBP-Garantie) | BctOverviewViewModel, BctOperationStateHandler, BctPopupProviderImpl, BctBbpModel |
| eds-bdp-ui-bct-resources | 0 / 23 | Reine Ressourcen ohne Java: Übersetzungstexte und Bilder der BCT-Batteriediagnose | – |
| eds-bdp-ui-browser | 13 / 36 | Bausteine für den eingebetteten Browser: kapselt JavaFX WebView/WebEngine mit Host-Whitelist, stellt ihn als JavaFX-Popup bereit und öffnet URLs im Systembrowser | EmbeddedBrowser, EmbeddedBrowserWebkit, EmbeddedBrowserParams, BrowserModule |
| eds-bdp-ui-lib-resources | 0 / 133 | Web-Frontend-Assets des Tools: die HTML/Vue-Oberfläche für Bericht-Vorschau und PDF-Erzeugung (jsPDF) sowie JSON-Schemata | – |
| eds-bdp-ui-resources | 0 / 171 | Reine Ressourcen ohne Java: Komponenten- und Aktuator-Test-Bilder, Login-Grafiken und die UI-Übersetzungstexte | – |
| eds-common | 96 / 2 | Modulübergreifende Grundbausteine – Einstellungen, Fehlerresultate, Either-Monade, Task-/Concurrency-Helfer, Datei-/Zip-Zugriff, Coroutine-Bindings | Settings, Setting, SettingBase, Either |
| eds-common-bus | 24 / 2 | Interne Event-Bus-Schicht (nicht der BES3-MessageBus): adressbasierter Publish/Subscribe- und RPC-Verkehr zwischen Modulen über java.net.URI-Adressen | Bus, Participant, AbstractParticipant, LegacyParticipant |
| eds-common-service | 14 / 2 | Lebenszyklus- und Initialisierungsrahmen für alle „Services“: geordnete Initialisierung mit Abhängigkeiten, Fehlersammlung, Coroutine-Scope/Dispatcher | IService, AbstractService, ServicesInitializer, CoroutineUtils |
| eds-communication | 22 / 2 | Generische USB-Schicht: Geräteerkennung, Hotplug-Events, WinUSB- und HID-Anbindung sowie das „SimpleProtocol“-Framing für schmale Protokolle | UsbControlService, WinUsb, Hid, AbstractSimpleProtocol |
| eds-communication-bct | 24 / 2 | BCT-Protokoll (Batterie-Kapazitätstest-Gerät) über USB: Abfragen für Bike-ID, Datamining, Trigger/Laufzeit per SimpleProtocol | BctUsbHandler, Bes3BctProtocol, BctQuery, BctResponse |
| eds-communication-bike3 | 42 / 2 | Kommunikation mit der BRC (Bedieneinheit) des Rads über MCSP (Multi-Channel-Communication-Protocol) – USB-Zustandsmaschine, Segmentierung, Nachrichtenbus-Gateway und … | UsbCommunicatorImpl, McspServiceImpl, UsbGateway, BrcParticipant |
| eds-domain | 34 / 2 | Modulübergreifende Domänenbasis: Credential-Manager- und Proxy-Verträge, Ressourcen-Registry (LBTP), BBP-Garantieprüfung, Produktnamen, PKI-Status, DB-Schemaversion … | CredentialManager, ProxyService, ResourceRegistryService, BbpGuaranteeService |
| eds-domain-bct | 42 / 2 | Domäne des BCT (Battery Capacity Test, Gerät BCT3990): Verbindungs-/Aktionszustand, Akku-(BBP-)Daten, Kapazitätstest/Winterlagerung, Issue-Abbildung und … | BctInterface, BctServiceImpl, BctParticipant, BbpDetails |
| eds-domain-bes2 | 100 / 2 | Protokoll-/Fachschicht der älteren BES2-Generation (BUI, BDU, BBP1/BBP2, BAS): Komponenten-Informationsdienste, Firmware-Update-Orchestrierung, CFF-Metadatenmodelle, … | Bes2ServicesModule, Bes2CombiningBikeService, Bes2BikeInformationService, Bes2BikeUpdateServiceImpl |
| eds-domain-bes2-cff | 67 / 5 | Implementierung des CFF-Container-Dateiformats (Bosch Container File Format v2/v3) für BES2: ZIP-basiertes Firmware-/Konfigurationspaket mit Metadaten-XML und … | CffParserImpl, CffCrypto, AbstractCffContainer, Cff2Container |
| eds-domain-bes3 | 120 / 2 | Domäne der neuen BES3-Generation: Message-Bus-Teilnehmer, Adapter je Komponente (BRC, BDU, BBP1-3, BAS, BHU, BCM), Bike-Session-Zustandsmaschine, … | Bes3ServicesModule, Bes3BusBikeInformationService, BikeSession, BikeFlashServiceImpl |
| eds-domain-bes3-ccf | 5 / 2 | Reines Protobuf-Schema-Modul für das BES3 Configuration Container File (CCF) – hier liegen nur generierte Nachrichtenklassen und die .proto-Quelle, keine Logik | ConfigurationContainer, ConfigurationContainerMeta, ConfigurationContainerOrBuilder, ConfigurationContainerVersion |
| eds-domain-bes3-mf | 3 / 2 | Reines Protobuf-Schema-Modul für das Installation Manifest (MF) – Liste der Installationsdateien eines BES3-Produktionscontainers | InstallationManifest, InstallationManifestMeta, InstallationManifestOrBuilder |
| eds-domain-crypto | 10 / 2 | Kryptografische Grundlagen: Zertifikatsketten-Validierung (Ed25519), Signaturprüfung gegen das Gerät, Sperrlisten-Prüfung, einheitliches Treiber-Interface für … | CertificateVerifier, BdpBlacklistParser, SecurityModuleDriver, SecurityModuleModule |
| eds-domain-crypto-blacklist | 5 / 2 | Protobuf-Definition und generierte Klassen für die BDP-Sperrliste (gesperrte Zertifikatsseriennummern) | BdpBlacklist, CertificateIdentifier |
| eds-domain-hsm | 14 / 2 | Anbindung des YubiHSM-Dongles (Hardware-Sicherheitsmodul): Erkennung, Zertifikatskette, Rolle, Ablaufdatum, Signieren | HsmService, HsmServiceImpl, HsmDriver, HsmSecurityModuleModule |
| eds-domain-issues | 2 / 2 | Liefert die lokalisierten Texte zu gemeldeten Fehlern (Issues) aus JSON-Ressourcen | IssueDetailsProviderImpl, IssueTextsKey |
| eds-domain-obc | 76 / 11 | Domänen-Schicht für alle Cloud-/Backend-Zugriffe (Bosch Online Configuration, OBC): Login/OAuth, Lizenzierung, Nutzerprofil, URLs, BDP-Selbstupdate, … | AuthenticationService, AuthenticationCallbackServer, LicenseService, LicenseStore |
| eds-domain-permissions | 22 / 3 | Führt die vergebenen Rechte des aktuellen Benutzers/Dongles zusammen und liefert Permissions-Mengen | Permission, Permissions, PermissionsService, PermissionSource |
| eds-domain-persistence | 15 / 2 | Datenbank- und Dateisystem-Persistenz (Hibernate/JPA), Schema-Migrationen, lokale Backups | DatabaseParticipant, FilesystemParticipant, HibernateConnector, MigrationScripts |
| eds-domain-reports | 18 / 2 | Erzeugt die drei Berichtsflüsse (Kunde/Händler/Hersteller) aus Diagnosedetails, Statistiken und Komponentenstatus | ReportService, ReportContentDefinition, ReportData |
| eds-domain-securitymodule | 19 / 2 | Abstraktion über mehrere Sicherheitsmodule (HSM-Dongle, Software-SM) – Registry, Priorisierung und einheitlicher Zustand | SecurityModuleRegistry, SecurityModuleRegistryImpl, SecurityModuleService, UpdateableSecurityModule |
| eds-domain-securitymodule-obc | 2 / 2 | Erneuerung des Zertifikats eines Sicherheitsmoduls über die Bosch-Cloud (OBC) | SmUpdateService, SmUpdateServiceImpl |
| eds-domain-swsm | 19 / 3 | Software-Sicherheitsmodul (SWSM) – eine Datei auf der Platte, die denselben Zweck wie der HSM-Dongle erfüllt (Software-Ersatz für das Hardwaremodul) | SwsmDriver, SwsmContainerParser, SwsmSecurityModuleModule, SwsmServiceImpl |
| eds-domain-system-state | 5 / 2 | Hält den globalen Zustand der Anwendung fest (Kontext, Login-Status, gültiges Zertifikat, OEM-Worker-Modus) | SystemStateService, SystemStateServiceImpl, Context, ContextService |
| eds-ui | 261 / 18 | JavaFX-Design-System („Bd" = Bosch Design) des Tools: wiederverwendbare Controls, Styles, i18n-Bindings, Listener/Handle-Infrastruktur | BdLabel, ControlBehavior, ListenerHandle, BdPropertiesFactory |
| eds-ui-resources | 0 / 60 | Reine Ressourcen ohne Java: Stylesheet-Sammlung und Bosch-Schriftarten für das Design-System | – |
| kotlin-bruecke | 1 / 0 | Von unserem Werkzeug erzeugte Hilfsklasse (nicht von Bosch): ruft Kotlin-Bibliotheksmethoden auf, die Java nicht direkt erreicht | KotlinBruecke |

## Sicherheits- und USB-Auffälligkeiten (aus der Durchsicht)
- Die USB-Schicht (`eds-communication`: `WinUsbJna`, `BdWinUsb.dll`) ist Windows-spezifisch. Auf dem Mac gibt es noch keinen Ersatz.
- `eds-domain-bes2-cff` entschlüsselt BES2-Container mit AES-128-CBC; der Schlüssel liegt fest im Code (`CffCrypto`).
- `domain-framework` enthält die binäre Sperrliste `BDPExclude` (Produktcodes). Der Inhalt wurde nicht entschlüsselt.
- `bdp-obc-partner-client` hat als Standard-Adresse die **Stage**-Umgebung (`api.stage.connected-biking.cloud`) und
  `bdp-service-case-client` eine AWS-Gateway-Adresse mit `dev` (`AttachmentApi.java:347`). Das ist Originalverhalten
  (die Partner-Clients lesen Systemeigenschaften; `eds-domain-obc` hat `urls/externalSystems*.json` für DEV/STAGE/QA/PRODUCTION; welche Adresse zur Laufzeit gilt, wurde nicht geprüft).
- `eds-bdp-ui-browser`: eingebetteter Browser mit Host-Whitelist (bosch.com, connected-biking.cloud, bosch-ebike.*).
- `eds-domain-bes2`: `BoschDevNodeCleanWatchdogService` ruft Windows-Programme auf (`sc`, `schtasks`, PowerShell) – auf dem Mac ohne Wirkung/Fehler.
- Lizenz und Login: `eds-domain-obc` (`AuthenticationService`, `LicenseService`), `eds-domain-permissions`,
  `eds-domain-system-state`. Sie werden von uns **nicht** verändert oder umgangen.
