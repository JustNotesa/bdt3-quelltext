package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.production;

import java.nio.file.Path;
import java.util.Set;

public interface HasFiles {
   Set<Path> getFilePaths();
}
