package com.bosch.ebike.diagnostic.domain.hsm;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.domain.crypto.SecurityModuleDriver;
import kotlin.Unit;

public abstract class HsmDriver<S extends Session> implements AutoCloseable {
   public abstract Either<ErrorResult, String> getDeviceInfoSerial();

   public abstract Either<ErrorResult, S> createBaseSession();

   public Either<ErrorResult, HsmDriver<S>.WithSession> withBaseSession() {
      return this.createBaseSession().mapRight(x$0 -> new HsmDriver.WithSession(x$0));
   }

   public abstract Either<ErrorResult, S> createUpdateSession();

   public Either<ErrorResult, HsmDriver<S>.WithSession> withUpdateSession() {
      return this.createUpdateSession().mapRight(x$0 -> new HsmDriver.WithSession(x$0));
   }

   public abstract Either<ErrorResult, byte[]> signEddsa(S session, byte[] msg);

   public abstract Either<ErrorResult, byte[]> getPublicKey(S session);

   public abstract Either<ErrorResult, byte[]> getCertificateChain(S session);

   public abstract Either<ErrorResult, Unit> putOrUpdateCertificateChain(S session, byte[] chain);

   public abstract Either<ErrorResult, Unit> resetDevice(S session);

   public abstract boolean isClosed();

   @Override
   public abstract void close();

   public class WithSession implements SecurityModuleDriver {
      private final S session;

      public WithSession(S session) {
         this.session = session;
      }

      public S getSession() {
         return this.session;
      }

      public Either<ErrorResult, String> getDeviceInfoSerial() {
         return HsmDriver.this.getDeviceInfoSerial();
      }

      @Override
      public Either<ErrorResult, byte[]> signEddsa(byte[] msg) {
         return HsmDriver.this.signEddsa(this.session, msg);
      }

      @Override
      public Either<ErrorResult, byte[]> getPublicKey() {
         return HsmDriver.this.getPublicKey(this.session);
      }

      @Override
      public Either<ErrorResult, byte[]> getCertificateChain() {
         return HsmDriver.this.getCertificateChain(this.session);
      }

      public Either<ErrorResult, Unit> putOrUpdateCertificateChain(byte[] chain) {
         return HsmDriver.this.putOrUpdateCertificateChain(this.session, chain);
      }

      public Either<ErrorResult, Unit> resetDevice() {
         return HsmDriver.this.resetDevice(this.session);
      }

      public HsmDriver<S> closeSession() {
         this.session.close();
         return HsmDriver.this;
      }

      public boolean isClosed() {
         return HsmDriver.this.isClosed();
      }

      @Override
      public void close() {
         this.session.close();
         HsmDriver.this.close();
      }
   }
}
