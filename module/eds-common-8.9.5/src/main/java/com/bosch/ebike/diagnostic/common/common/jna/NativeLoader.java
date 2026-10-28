package com.bosch.ebike.diagnostic.common.common.jna;

import com.sun.jna.Library;
import java.util.Optional;

public interface NativeLoader<T extends Library> {
   Optional<T> getLibrary();
}
