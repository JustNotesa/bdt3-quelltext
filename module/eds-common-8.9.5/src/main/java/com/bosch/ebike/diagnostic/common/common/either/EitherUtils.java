package com.bosch.ebike.diagnostic.common.common.either;

import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.Tracker;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.stream.Collector.Characteristics;
import kotlin.Pair;
import org.apache.log4j.Level;
import org.slf4j.Logger;

public class EitherUtils {
   private EitherUtils() {
   }

   public static <LEFT, RIGHT> Collector<Supplier<Either<LEFT, RIGHT>>, Tracker<Either<LEFT, RIGHT>>, Either<LEFT, RIGHT>> chainCollect(RIGHT defaultValue) {
      return chainCollect(defaultValue, Function.identity(), (o, o2) -> o2);
   }

   public static <LEFT, RIGHT> Collector<Supplier<Either<LEFT, RIGHT>>, Tracker<Either<LEFT, List<RIGHT>>>, Either<LEFT, List<RIGHT>>> listCollect() {
      return chainCollect(new ArrayList<>(), List::of, (e1, e2) -> {
         ArrayList<RIGHT> result = new ArrayList<>(e1);
         result.addAll(e2);
         return result;
      });
   }

   public static <LEFT, RIGHT> Collector<Supplier<Either<LEFT, RIGHT>>, Tracker<Either<LEFT, Set<RIGHT>>>, Either<LEFT, Set<RIGHT>>> setCollect() {
      return chainCollect(new HashSet<>(), Set::of, (e1, e2) -> {
         HashSet<RIGHT> result = new HashSet<>(e1);
         result.addAll(e2);
         return result;
      });
   }

   public static <LEFT, RIGHT> Collector<Supplier<Either<LEFT, RIGHT>>, Tracker<Either<LEFT, Stream<RIGHT>>>, Either<LEFT, Stream<RIGHT>>> streamCollect() {
      return chainCollect(Stream.empty(), Stream::of, Stream::concat);
   }

   public static <LEFT, RIGHT, R2> Collector<Supplier<Either<LEFT, RIGHT>>, Tracker<Either<LEFT, R2>>, Either<LEFT, R2>> chainCollect(
      final R2 empty, final Function<RIGHT, R2> lift, final BinaryOperator<R2> join
   ) {
      return new Collector<Supplier<Either<LEFT, RIGHT>>, Tracker<Either<LEFT, R2>>, Either<LEFT, R2>>() {
         @Override
         public Supplier<Tracker<Either<LEFT, R2>>> supplier() {
            return () -> new Tracker<>(Either.right(empty));
         }

         @Override
         public BiConsumer<Tracker<Either<LEFT, R2>>, Supplier<Either<LEFT, RIGHT>>> accumulator() {
            return (eitherTracker, eitherSupplier) -> eitherTracker.setValue(
               eitherTracker.getValue().andThen(r1 -> ((Either)eitherSupplier.get()).mapRight(lift).mapRight(r2 -> join.apply((R2)r1, (R2)r2)))
            );
         }

         @Override
         public BinaryOperator<Tracker<Either<LEFT, R2>>> combiner() {
            return (e1, e2) -> new Tracker<>(
               ((Either)e1.getValue()).andThen(r1 -> ((Either)e2.getValue()).andThen(r2 -> Either.right(join.apply((R2)r1, (R2)r2))))
            );
         }

         @Override
         public Function<Tracker<Either<LEFT, R2>>, Either<LEFT, R2>> finisher() {
            return Tracker::getValue;
         }

         @Override
         public Set<Characteristics> characteristics() {
            return Set.of();
         }
      };
   }

   public static <LEFT, RIGHT> Collector<Either<LEFT, RIGHT>, Tracker<Either<LEFT, RIGHT>>, Either<LEFT, RIGHT>> chainCollectDirect(RIGHT defaultValue) {
      return chainCollectDirect(defaultValue, Function.identity(), (o, o2) -> o2);
   }

   public static <LEFT, RIGHT> Collector<Either<LEFT, RIGHT>, ?, Pair<Stream<LEFT>, Stream<RIGHT>>> streamCollectDirectAll() {
      return Collectors.reducing(
         new Pair<>(Stream.of((LEFT[])(new Object[0])), Stream.of((RIGHT[])(new Object[0]))),
         e -> e.isLeft()
            ? new Pair<>(Stream.of(e.getLeft()), Stream.of((RIGHT[])(new Object[0])))
            : new Pair<>(Stream.of((LEFT[])(new Object[0])), Stream.of(e.getRight())),
         (l1r1, l2r2) -> new Pair<>(
            Stream.concat((Stream)l1r1.component1(), (Stream)l2r2.component1()), Stream.concat((Stream)l1r1.component2(), (Stream)l2r2.component2())
         )
      );
   }

   public static <LEFT, RIGHT> Collector<Either<LEFT, RIGHT>, Tracker<Either<LEFT, List<RIGHT>>>, Either<LEFT, List<RIGHT>>> listCollectDirect() {
      return chainCollectDirect(new ArrayList<>(), e -> {
         ArrayList<RIGHT> result = new ArrayList<>();
         result.add(e);
         return result;
      }, (e1, e2) -> {
         e1.addAll(e2);
         return e1;
      });
   }

   public static <LEFT, RIGHT> Collector<Either<LEFT, RIGHT>, Tracker<Either<LEFT, Set<RIGHT>>>, Either<LEFT, Set<RIGHT>>> setCollectDirect() {
      return chainCollectDirect(new HashSet<>(), e -> {
         HashSet<RIGHT> result = new HashSet<>();
         result.add(e);
         return result;
      }, (e1, e2) -> {
         e1.addAll(e2);
         return e1;
      });
   }

   public static <LEFT, RIGHT> Collector<Either<LEFT, RIGHT>, Tracker<Either<LEFT, Stream<RIGHT>>>, Either<LEFT, Stream<RIGHT>>> streamCollectDirect() {
      return chainCollectDirect(Stream.empty(), Stream::of, Stream::concat);
   }

   public static <LEFT, RIGHT, R2> Collector<Either<LEFT, RIGHT>, Tracker<Either<LEFT, R2>>, Either<LEFT, R2>> chainCollectDirect(
      final R2 empty, final Function<RIGHT, R2> lift, final BinaryOperator<R2> join
   ) {
      return new Collector<Either<LEFT, RIGHT>, Tracker<Either<LEFT, R2>>, Either<LEFT, R2>>() {
         @Override
         public Supplier<Tracker<Either<LEFT, R2>>> supplier() {
            return () -> new Tracker<>(Either.right(empty));
         }

         @Override
         public BiConsumer<Tracker<Either<LEFT, R2>>, Either<LEFT, RIGHT>> accumulator() {
            return (eitherTracker, eitherSupplier) -> eitherTracker.setValue(
               eitherTracker.getValue().andThen(r1 -> eitherSupplier.mapRight(lift).mapRight(r2 -> join.apply((R2)r1, r2)))
            );
         }

         @Override
         public BinaryOperator<Tracker<Either<LEFT, R2>>> combiner() {
            return (e1, e2) -> new Tracker<>(
               ((Either)e1.getValue()).andThen(r1 -> ((Either)e2.getValue()).andThen(r2 -> Either.right(join.apply((R2)r1, (R2)r2))))
            );
         }

         @Override
         public Function<Tracker<Either<LEFT, R2>>, Either<LEFT, R2>> finisher() {
            return Tracker::getValue;
         }

         @Override
         public Set<Characteristics> characteristics() {
            return Set.of();
         }
      };
   }

   public static Consumer<ErrorResult> log(Logger l) {
      return log(l, (String)null);
   }

   public static Consumer<ErrorResult> log(Logger l, String customMessage) {
      return log(l, customMessage, Level.ERROR);
   }

   public static Consumer<ErrorResult> log(Logger l, String customMessage, Level level) {
      return e -> log(l, e, customMessage, level);
   }

   public static void log(Logger l, ErrorResult e) {
      log(l, e, null);
   }

   public static void log(Logger l, ErrorResult e, String customMessage) {
      log(l, e, customMessage, Level.ERROR);
   }

   public static void log(Logger l, ErrorResult e, String customMessage, Level level) {
      if (e instanceof ErrorResult.ExceptionThrown) {
         StringBuilder msg = new StringBuilder();
         Throwable exception = ((ErrorResult.ExceptionThrown)e).getE();

         do {
            msg.append(exception.getMessage());
            msg.append("\n");
            exception = exception.getCause();
         } while (exception != null && exception != exception.getCause());

         if (customMessage == null) {
            customMessage = msg.toString();
         } else {
            customMessage = customMessage + ": " + msg;
         }

         logBasedOnLevel(l, (ErrorResult.ExceptionThrown)e, customMessage, level);
      } else {
         if (customMessage == null) {
            customMessage = e.toString();
         } else {
            customMessage = customMessage + ": " + e.toString();
         }

         logBasedOnLevelNoException(l, customMessage, level);
      }
   }

   private static void logBasedOnLevelNoException(Logger l, String customMessage, Level level) {
      if (level == Level.ERROR) {
         l.error(customMessage);
      } else if (level == Level.WARN) {
         l.warn(customMessage);
      } else if (level == Level.INFO) {
         l.info(customMessage);
      } else if (level == Level.DEBUG) {
         l.debug(customMessage);
      } else if (level == Level.TRACE) {
         l.trace(customMessage);
      }
   }

   private static void logBasedOnLevel(Logger l, ErrorResult.ExceptionThrown e, String customMessage, Level level) {
      if (level == Level.ERROR) {
         l.error(customMessage, e.getE());
      } else if (level == Level.WARN) {
         l.warn(customMessage, e.getE());
      } else if (level == Level.INFO) {
         l.info(customMessage, e.getE());
      } else if (level == Level.DEBUG) {
         l.debug(customMessage, e.getE());
      } else if (level == Level.TRACE) {
         l.trace(customMessage, e.getE());
      }
   }
}
