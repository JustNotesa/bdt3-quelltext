package com.bosch.ebike.diagnostic.common.common.either;

import java.util.Objects;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

class Left<LEFT, RIGHT> extends Either<LEFT, RIGHT> {
   public final LEFT value;

   public Left(LEFT value) {
      this.value = value;
   }

   public LEFT get() {
      return this.value;
   }

   @Override
   public void handle(Consumer<LEFT> onLeft, Consumer<RIGHT> onRight) {
      onLeft.accept(this.value);
   }

   @Override
   public void handleLeft(Consumer<LEFT> onLeft) {
      onLeft.accept(this.value);
   }

   @Override
   public void handleRight(Consumer<RIGHT> onRight) {
   }

   @Override
   public <L, R> Either<L, R> map(Function<LEFT, L> fLeft, Function<RIGHT, R> fRight) {
      return (Either<L, R>)Either.left(fLeft.apply(this.value));
   }

   @Override
   public <L> Either<L, RIGHT> mapLeft(Function<LEFT, L> fLeft) {
      return Either.left(fLeft.apply(this.value));
   }

   @Override
   public <R> Either<LEFT, R> mapRight(Function<RIGHT, R> fRight) {
      return this.coerceLeft();
   }

   @Override
   public LEFT getLeft() {
      return this.value;
   }

   @Override
   public RIGHT getRight() {
      throw new UnsupportedOperationException("getRight on Left: " + this);
   }

   @Override
   public <R> Either<LEFT, R> coerceLeft() {
      return (Either<LEFT, R>)this;
   }

   @Override
   public <L> Either<L, RIGHT> coerceRight() {
      throw new UnsupportedOperationException("coerceRight on Left: " + this);
   }

   @Override
   public boolean isLeft() {
      return true;
   }

   @Override
   public boolean isRight() {
      return false;
   }

   @Override
   public <R> Either<LEFT, R> andThen(Function<RIGHT, Either<LEFT, R>> f) {
      return (Either<LEFT, R>)this;
   }

   @Override
   public <R> Either<LEFT, RIGHT> also(Function<RIGHT, Either<LEFT, R>> f) {
      return this;
   }

   @Override
   public RIGHT orElse(RIGHT defaultValue) {
      return defaultValue;
   }

   @Override
   public RIGHT orElseGet(Function<LEFT, RIGHT> defaultValue) {
      return defaultValue.apply(this.get());
   }

   @Override
   public Either<LEFT, RIGHT> orElseTry(Either<LEFT, RIGHT> nextTry) {
      return nextTry;
   }

   @Override
   public Either<LEFT, RIGHT> orElseTry(Supplier<Either<LEFT, RIGHT>> nextTry) {
      return nextTry.get();
   }

   @Override
   public CompletableFuture<Either<LEFT, RIGHT>> orElseTryAsync(Function<LEFT, CompletableFuture<Either<LEFT, RIGHT>>> nextTry) {
      return nextTry.apply(this.value);
   }

   @Override
   public Either<RIGHT, LEFT> swap() {
      return Either.right(this.value);
   }

   @Override
   public Optional<LEFT> leftToOptional() {
      return Optional.of(this.value);
   }

   @Override
   public Optional<RIGHT> rightToOptional() {
      return Optional.empty();
   }

   @Override
   public boolean equals(Object o) {
      if (this == o) {
         return true;
      } else if (o != null && this.getClass() == o.getClass()) {
         Left<?, ?> left = (Left<?, ?>)o;
         return Objects.equals(this.value, left.value);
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
      return new StringJoiner(", ", Left.class.getSimpleName() + "[", "]").add("value=" + this.value).toString();
   }
}
