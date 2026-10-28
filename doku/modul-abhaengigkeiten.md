# Modul-Abhängigkeiten (aus dem Bytecode, jdeps)

Stufe 0 hängt von keinem anderen Bosch-Modul ab; jede Stufe nutzt nur tiefere Stufen. Keine Zyklen.

## Stufe 0
- **bdp-ga-client** → –
- **bdp-obc-bes2-client** → –
- **bdp-obc-bike-configuration-client** → –
- **bdp-obc-client** → –
- **bdp-obc-digital-service-book-client** → –
- **bdp-obc-field-data-client** → –
- **bdp-obc-kms-client** → –
- **bdp-obc-partner-client** → –
- **bdp-service-case-SP-client** → –
- **bdp-service-case-client** → –
- **bdp-ui-resources** → –
- **diagnostic-v2.6.9_102.1.1-573** → –
- **eds-bdp-ui-bct-resources** → –
- **eds-bdp-ui-lib-resources** → –
- **eds-bdp-ui-resources** → –
- **eds-common** → –
- **eds-domain-bes3-ccf** → –
- **eds-domain-bes3-mf** → –
- **eds-domain-crypto-blacklist** → –
- **eds-ui-resources** → –

## Stufe 1
- **eds-common-service** → eds-common
- **eds-domain-crypto** → eds-common, eds-domain-crypto-blacklist
- **eds-ui** → eds-common

## Stufe 2
- **eds-common-bus** → eds-common, eds-common-service

## Stufe 3
- **domain-framework** → bdp-obc-client, bdp-obc-kms-client, bdp-obc-partner-client, diagnostic-v2.6.9_102.1.1-573, eds-common, eds-common-bus
- **eds-communication** → eds-common, eds-common-bus, eds-common-service
- **eds-domain-securitymodule** → eds-common, eds-common-bus, eds-common-service, eds-domain-crypto

## Stufe 4
- **eds-communication-bct** → eds-common, eds-common-service, eds-communication
- **eds-communication-bike3** → diagnostic-v2.6.9_102.1.1-573, eds-common, eds-common-bus, eds-common-service, eds-communication
- **eds-domain-hsm** → eds-common, eds-common-bus, eds-common-service, eds-communication, eds-domain-crypto, eds-domain-securitymodule
- **eds-domain-securitymodule-obc** → bdp-obc-client, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-domain-crypto, eds-domain-securitymodule
- **eds-domain-swsm** → eds-common, eds-common-bus, eds-common-service, eds-domain-crypto, eds-domain-securitymodule
- **eds-domain-system-state** → domain-framework, eds-common, eds-common-bus, eds-common-service

## Stufe 5
- **eds-adapter-yubi** → eds-common, eds-domain-hsm
- **eds-domain-issues** → domain-framework, eds-common, eds-common-bus, eds-domain-system-state
- **eds-domain-permissions** → domain-framework, eds-common, eds-common-bus, eds-common-service, eds-domain-crypto, eds-domain-securitymodule, eds-domain-system-state

## Stufe 6
- **domain-bike** → bdp-obc-client, diagnostic-v2.6.9_102.1.1-573, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-communication-bike3, eds-domain-permissions, eds-domain-system-state

## Stufe 7
- **eds-domain** → domain-bike, eds-common, eds-common-bus, eds-common-service

## Stufe 8
- **eds-adapter-credentials-win** → eds-common, eds-domain
- **eds-adapter-lbtp** → eds-common, eds-common-service, eds-communication-bike3, eds-domain
- **eds-domain-bct** → domain-framework, eds-common, eds-common-bus, eds-common-service, eds-domain, eds-domain-system-state
- **eds-domain-bes2** → domain-bike, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-domain, eds-domain-crypto
- **eds-domain-bes3** → diagnostic-v2.6.9_102.1.1-573, domain-bike, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-communication, eds-communication-bike3, eds-domain, eds-domain-bes3-ccf, eds-domain-bes3-mf, eds-domain-crypto, eds-domain-securitymodule, eds-domain-system-state
- **eds-domain-persistence** → domain-framework, eds-common, eds-common-bus, eds-domain

## Stufe 9
- **eds-adapter-bct** → domain-framework, eds-common, eds-communication, eds-communication-bct, eds-domain-bct
- **eds-adapter-bes2** → domain-bike, domain-framework, eds-common, eds-common-service, eds-communication, eds-domain-bes2, eds-domain-system-state
- **eds-adapter-bes3** → diagnostic-v2.6.9_102.1.1-573, domain-framework, eds-common, eds-common-service, eds-communication-bike3, eds-domain-bes3
- **eds-bdp-services** → eds-common-bus, eds-common-service, eds-domain, eds-domain-bct
- **eds-domain-bes2-cff** → eds-common, eds-domain-bes2
- **eds-domain-obc** → bdp-ga-client, bdp-obc-bes2-client, bdp-obc-bike-configuration-client, bdp-obc-client, bdp-obc-digital-service-book-client, bdp-obc-field-data-client, bdp-obc-kms-client, bdp-obc-partner-client, bdp-service-case-SP-client, bdp-service-case-client, diagnostic-v2.6.9_102.1.1-573, domain-bike, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-domain, eds-domain-bes2, eds-domain-bes3, eds-domain-crypto, eds-domain-permissions, eds-domain-system-state, jdk.httpserver

## Stufe 10
- **bdp-feature** → bdp-obc-client, diagnostic-v2.6.9_102.1.1-573, domain-bike, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-domain, eds-domain-bes2, eds-domain-bes3, eds-domain-obc
- **eds-adapter-obc** → bdp-obc-bike-configuration-client, bdp-obc-client, bdp-obc-partner-client, domain-framework, eds-common, eds-common-service, eds-domain-obc, eds-domain-permissions

## Stufe 11
- **eds-domain-reports** → bdp-feature, domain-framework, eds-common, eds-domain

## Stufe 12
- **bdp-domain** → bdp-feature, bdp-obc-client, bdp-obc-field-data-client, bdp-obc-partner-client, bdp-service-case-client, diagnostic-v2.6.9_102.1.1-573, domain-bike, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-communication, eds-domain, eds-domain-bes3, eds-domain-crypto, eds-domain-hsm, eds-domain-obc, eds-domain-permissions, eds-domain-reports, eds-domain-securitymodule, eds-domain-swsm
- **eds-bdp-ui** → bdp-feature, bdp-obc-partner-client, diagnostic-v2.6.9_102.1.1-573, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-domain, eds-domain-bes2, eds-domain-permissions, eds-domain-reports, eds-ui, jdk.jsobject, jdk.xml.dom

## Stufe 13
- **bdp-communication-adapter** → bdp-domain, bdp-feature, bdp-obc-bes2-client, bdp-obc-client, bdp-obc-digital-service-book-client, diagnostic-v2.6.9_102.1.1-573, domain-bike, domain-framework, eds-common, eds-common-bus, eds-common-service, eds-domain, eds-domain-bes2, eds-domain-bes3, eds-domain-obc, eds-domain-reports, eds-domain-system-state
- **eds-bdp-ui-browser** → eds-bdp-ui, eds-common, eds-ui, jdk.jsobject

## Stufe 14
- **eds-bdp-ui-bct** → domain-framework, eds-bdp-services, eds-bdp-ui, eds-bdp-ui-browser, eds-common, eds-common-bus, eds-common-service, eds-domain, eds-domain-bct, eds-domain-bes3, eds-domain-obc, eds-domain-permissions, eds-domain-system-state, eds-ui

## Stufe 15
- **bdp-ui** → bdp-communication-adapter, bdp-domain, bdp-feature, bdp-obc-client, bdp-obc-partner-client, diagnostic-v2.6.9_102.1.1-573, domain-bike, domain-framework, eds-adapter-bct, eds-adapter-bes2, eds-adapter-bes3, eds-adapter-credentials-win, eds-adapter-lbtp, eds-adapter-obc, eds-adapter-yubi, eds-bdp-services, eds-bdp-ui, eds-bdp-ui-bct, eds-bdp-ui-browser, eds-common, eds-common-bus, eds-common-service, eds-communication, eds-communication-bct, eds-communication-bike3, eds-domain, eds-domain-bct, eds-domain-bes2, eds-domain-bes2-cff, eds-domain-bes3, eds-domain-bes3-ccf, eds-domain-crypto, eds-domain-hsm, eds-domain-issues, eds-domain-obc, eds-domain-permissions, eds-domain-persistence, eds-domain-reports, eds-domain-securitymodule, eds-domain-securitymodule-obc, eds-domain-swsm, eds-domain-system-state, eds-ui
