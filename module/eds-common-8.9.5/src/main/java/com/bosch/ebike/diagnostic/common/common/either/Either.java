package com.bosch.ebike.diagnostic.common.common.either;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class Either<LEFT, RIGHT> {
   @NotNull
   public static <LEFT, RIGHT> Either<LEFT, RIGHT> left(LEFT l) {
      return new Left<>(l);
   }

   @NotNull
   public static <LEFT, RIGHT> Either<LEFT, RIGHT> right(RIGHT r) {
      return new Right<>(r);
   }

   public static <T> T fromEither(Either<T, T> e) {
      return e instanceof Left ? e.getLeft() : e.getRight();
   }

   public static <LEFT, RIGHT> Either<LEFT, RIGHT> fromOptional(Optional<RIGHT> o, Supplier<LEFT> onEmpty) {
      return o.isPresent() ? new Right<>(o.get()) : new Left<>(onEmpty.get());
   }

   public static <LEFT, RIGHT> Either<LEFT, RIGHT> fromNullable(@Nullable RIGHT r, Supplier<LEFT> onNull) {
      return r == null ? left(onNull.get()) : right(r);
   }

   public abstract LEFT getLeft();

   public abstract RIGHT getRight();

   public abstract boolean isLeft();

   public abstract boolean isRight();

   public abstract void handle(Consumer<LEFT> onLeft, Consumer<RIGHT> onRight);

   public abstract <L, R> Either<L, R> map(Function<LEFT, L> fLeft, Function<RIGHT, R> fRight);

   public abstract void handleLeft(Consumer<LEFT> onLeft);

   public abstract void handleRight(Consumer<RIGHT> onRight);

   public abstract <L> Either<L, RIGHT> mapLeft(Function<LEFT, L> fLeft);

   public abstract <R> Either<LEFT, R> mapRight(Function<RIGHT, R> fRight);

   public abstract <R> Either<LEFT, R> andThen(Function<RIGHT, Either<LEFT, R>> f);

   public <R> CompletableFuture<Either<LEFT, R>> andThenAsync(Function<RIGHT, CompletableFuture<Either<LEFT, R>>> f) {
      return (CompletableFuture<Either<LEFT, R>>)(CompletableFuture)KEitherUtils.flatten((Either)this.mapRight((Function)f));
   }

   public abstract <R> Either<LEFT, RIGHT> also(Function<RIGHT, Either<LEFT, R>> f);

   public abstract RIGHT orElse(RIGHT defaultValue);

   public abstract RIGHT orElseGet(Function<LEFT, RIGHT> defaultValue);

   public abstract Either<LEFT, RIGHT> orElseTry(Either<LEFT, RIGHT> nextTry);

   public abstract Either<LEFT, RIGHT> orElseTry(Supplier<Either<LEFT, RIGHT>> nextTry);

   public abstract CompletableFuture<Either<LEFT, RIGHT>> orElseTryAsync(Function<LEFT, CompletableFuture<Either<LEFT, RIGHT>>> nextTry);

   public abstract Either<RIGHT, LEFT> swap();

   public abstract Optional<LEFT> leftToOptional();

   public abstract Optional<RIGHT> rightToOptional();

   public <R> Either<LEFT, R> sequence(Supplier<Either<LEFT, R>> action) {
      return this.andThen(unused -> action.get());
   }

   public <R> Either<LEFT, Pair<? extends RIGHT, ? extends R>> and(Either<LEFT, R> other) {
      return this.andThen(r1 -> other.mapRight(r2 -> new Pair<>((RIGHT)r1, r2)));
   }

   public <R> Either<LEFT, Pair<? extends RIGHT, ? extends R>> andLazy(Supplier<Either<LEFT, R>> other) {
      return this.andThen(r1 -> other.get().mapRight(r2 -> new Pair<>((RIGHT)r1, r2)));
   }

   public <R1, R2> Either<LEFT, Triple<? extends RIGHT, ? extends R1, ? extends R2>> and(Either<LEFT, R1> e2, Either<LEFT, R2> e3) {
      return this.andMap(e2, e3, Triple::new);
   }

   public <R1, R2, R3> Either<LEFT, R3> andMap(Either<LEFT, R1> e2, Either<LEFT, R2> e3, Function3<RIGHT, R1, R2, R3> f) {
      return this.andThen(r1 -> e2.andThen(r2 -> e3.mapRight(r3 -> f.invoke((RIGHT)r1, (R1)r2, r3))));
   }

   public Either<LEFT, Unit> discard() {
      return this.mapRight(discard -> Unit.INSTANCE);
   }

   public Either<LEFT, RIGHT> observeLeft(Consumer<LEFT> onLeft) {
      this.handleLeft(onLeft);
      return this;
   }

   public Either<LEFT, RIGHT> observeRight(Consumer<RIGHT> onRight) {
      this.handleRight(onRight);
      return this;
   }

   public Either<LEFT, RIGHT> guard(Predicate<RIGHT> shouldBeTrue, Function<RIGHT, LEFT> ifFalse) {
      return this.andThen(r -> shouldBeTrue.test(r) ? right(r) : left(ifFalse.apply(r)));
   }

   public RIGHT guardOrElse(Predicate<RIGHT> pass, RIGHT defaultValue) {
      return this.<RIGHT>mapRight(r -> pass.test(r) ? r : defaultValue).orElse(defaultValue);
   }

   public abstract <L> Either<L, RIGHT> coerceRight();

   public abstract <R> Either<LEFT, R> coerceLeft();
}
