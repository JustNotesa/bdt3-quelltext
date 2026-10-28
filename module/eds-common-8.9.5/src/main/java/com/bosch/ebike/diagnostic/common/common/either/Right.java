package com.bosch.ebike.diagnostic.common.common.either;

import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

class Right<LEFT, RIGHT> extends Either<LEFT, RIGHT> {
   public final RIGHT value;

   public Right(RIGHT value) {
      this.value = value;
   }

   public RIGHT get() {
      return this.value;
   }

   @Override
   public void handle(Consumer<LEFT> onLeft, Consumer<RIGHT> onRight) {
      onRight.accept(this.value);
   }

   @Override
   public void handleLeft(Consumer<LEFT> onLeft) {
   }

   @Override
   public void handleRight(Consumer<RIGHT> onRight) {
      onRight.accept(this.value);
   }

   @Override
   public <L, R> Either<L, R> map(Function<LEFT, L> fLeft, Function<RIGHT, R> fRight) {
      return (Either<L, R>)Either.right(fRight.apply(this.value));
   }

   @Override
   public <L> Either<L, RIGHT> mapLeft(Function<LEFT, L> fLeft) {
      return this.coerceRight();
   }

   @Override
   public <R> Either<LEFT, R> mapRight(Function<RIGHT, R> fRight) {
      return Either.right(fRight.apply(this.value));
   }

   @Override
   public LEFT getLeft() {
      throw new UnsupportedOperationException("getLeft on Right: " + this);
   }

   @Override
   public RIGHT getRight() {
      return this.value;
   }

   @Override
   public <R> Either<LEFT, R> coerceLeft() {
      throw new UnsupportedOperationException("coerceLeft on Right: " + this);
   }

   @Override
   public <L> Either<L, RIGHT> coerceRight() {
      return (Either<L, RIGHT>)this;
   }

   @Override
   public boolean isLeft() {
      return false;
   }

   @Override
   public boolean isRight() {
      return true;
   }

   @Override
   public <R> Either<LEFT, R> andThen(Function<RIGHT, Either<LEFT, R>> f) {
      return f.apply(this.value);
   }

   @Override
   public <R> Either<LEFT, RIGHT> also(Function<RIGHT, Either<LEFT, R>> f) {
      return f.apply(this.value).mapRight(ignore -> this.value);
   }

   @Override
   public RIGHT orElse(RIGHT defaultValue) {
      return this.value;
   }

   @Override
   public RIGHT orElseGet(Function<LEFT, RIGHT> defaultValue) {
      return this.value;
   }

   @Override
   public Either<LEFT, RIGHT> orElseTry(Either<LEFT, RIGHT> nextTry) {
      return this;
   }

   @Override
   public Either<LEFT, RIGHT> orElseTry(Supplier<Either<LEFT, RIGHT>> nextTry) {
      return this;
   }

   @Override
   public CompletableFuture<Either<LEFT, RIGHT>> orElseTryAsync(Function<LEFT, CompletableFuture<Either<LEFT, RIGHT>>> nextTry) {
      return CompletableFuture.completedFuture(this);
   }

   @Override
   public Either<RIGHT, LEFT> swap() {
      return Either.left(this.value);
   }

   @Override
   public Optional<LEFT> leftToOptional() {
      return Optional.empty();
   }

   @Override
   public Optional<RIGHT> rightToOptional() {
      return Optional.of(this.value);
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && this.getClass() == o.getClass()) {
         Right<?, ?> right = (Right<?, ?>)o;
         return Objects.equals(this.value, right.value);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.value);
   }

   @Override
   public String toString() {
      return new StringJoiner(", ", Right.class.getSimpleName() + "[", "]").add("value=" + this.value).toString();
   }
}
