package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

public interface FirmwareLike extends HasPath, HasVersions, HasProductCode {
   Boolean getIsSample();
}
