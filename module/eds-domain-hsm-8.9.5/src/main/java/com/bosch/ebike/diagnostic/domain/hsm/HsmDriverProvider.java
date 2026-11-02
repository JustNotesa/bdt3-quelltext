package com.bosch.ebike.diagnostic.domain.hsm;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;

public interface HsmDriverProvider<T extends HsmDriver<S>, S extends Session> {
   Either<ErrorResult, T> get(String serial);
}
