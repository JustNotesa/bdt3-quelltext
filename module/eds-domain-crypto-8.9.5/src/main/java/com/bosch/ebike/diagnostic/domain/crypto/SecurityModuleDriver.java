package com.bosch.ebike.diagnostic.domain.crypto;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;

public interface SecurityModuleDriver extends AutoCloseable {
   Either<ErrorResult, byte[]> signEddsa(byte[] var1);

   Either<ErrorResult, byte[]> getPublicKey();

   Either<ErrorResult, byte[]> getCertificateChain();

   @Override
   void close();
}
