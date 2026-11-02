package com.bosch.ebike.diagnostic.service.bes3.container.api;

import com.bosch.ebike.bes3.ConfigurationContainer;
import com.bosch.ebike.bes3.ConfigurationContainer.DataPoints;
import com.bosch.ebike.diagnostic.common.common.container.Container;
import com.bosch.ebike.diagnostic.common.common.container.ContainerParser;
import com.bosch.ebike.diagnostic.common.common.container.Header;
import com.bosch.ebike.messagebus.DataPoint;
import com.bosch.ebike.messagebus.internal.Address;
import com.bosch.ebike.messagebus.message.PayloadKt;
import com.google.protobuf.MessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00032\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerParser;",
         "Lcom/bosch/ebike/diagnostic/common/common/container/ContainerParser;",
         "()V",
         "Companion",
         "DataPointAndValue",
         "eds-domain-bes3"
   }
)
public final class ConfigurationContainerParser extends ContainerParser {
   @NotNull
   public static final ConfigurationContainerParser.Companion Companion = new ConfigurationContainerParser.Companion(null);
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationContainerParser.class);
   public static final int HEADER_SIZE = 15;
   @NotNull
   public static final String MAGIC_STRING = "BES3CONFIG";
   @NotNull
   // Bytecode: getstatic Companion$unwrap$2.INSTANCE -> checkcast Function0 -> LazyKt.lazy
   private static final Lazy<Function1<MessageLite, Object>> unwrap$delegate = (Lazy<Function1<MessageLite, Object>>) (Lazy<?>) LazyKt.lazy(ConfigurationContainerParser.Companion$unwrap$2.INSTANCE);

   private ConfigurationContainerParser() {
   }

   @JvmStatic
   @Nullable
   public static final <T> T getValue(@NotNull List<? extends ConfigurationContainerParser.DataPointAndValue<?>> values, @NotNull DataPoint<T> key) {
      return Companion.getValue(values, key);
   }

   @JvmStatic
   @NotNull
   public static final ConfigurationContainerFileRepresentation parse(@NotNull InputStream s) {
      return Companion.parse(s);
   }

   @JvmStatic
   @NotNull
   public static final ConfigurationContainerFileRepresentation parse(@NotNull List<? extends DataPoint<Object>> allDataPoints, @NotNull InputStream s) {
      return Companion.parse(allDataPoints, s);
   }

   public static final Lazy access$getUnwrap$delegate$cp() {
      return unwrap$delegate;
   }

   public static final Logger access$getLOGGER$cp() {
      return LOGGER;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J0\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00150\u00122\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J5\u0010\u0018\u001a\u0004\u0018\u0001H\u0019\"\u0004\b\u0000\u0010\u00192\u0010\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00122\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0015H\u0007\u00a2\u0006\u0002\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0007J&\u0010\u001d\u001a\u00020\u001e2\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00150\u00122\u0006\u0010\u001f\u001a\u00020 H\u0007J2\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0013\"\u0004\b\u0000\u0010\u00192\u0014\u0010\u0014\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00150\u00122\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R+\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000b8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e\u00a8\u0006$",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerParser$Companion;",
            "",
            "()V",
            "HEADER_SIZE",
            "",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "MAGIC_STRING",
            "",
            "unwrap",
            "Lkotlin/Function1;",
            "Lcom/google/protobuf/MessageLite;",
            "getUnwrap",
            "()Lkotlin/jvm/functions/Function1;",
            "unwrap$delegate",
            "Lkotlin/Lazy;",
            "getDataPoints",
            "",
            "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerParser$DataPointAndValue;",
            "allDataPoints",
            "Lcom/bosch/ebike/messagebus/DataPoint;",
            "unencrypted",
            "Lcom/bosch/ebike/bes3/ConfigurationContainer$DataPoints;",
            "getValue",
            "T",
            "values",
            "key",
            "(Ljava/util/List;Lcom/bosch/ebike/messagebus/DataPoint;)Ljava/lang/Object;",
            "parse",
            "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerFileRepresentation;",
            "s",
            "Ljava/io/InputStream;",
            "parseDataPoint",
            "protoDp",
            "Lcom/bosch/ebike/bes3/ConfigurationContainer$DataPoint;",
            "eds-domain-bes3"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      private final Function1<MessageLite, Object> getUnwrap() {
         Lazy unwrapDelegate = ConfigurationContainerParser.access$getUnwrap$delegate$cp();
         return (Function1<MessageLite, Object>)unwrapDelegate.getValue();
      }

      private final <T> ConfigurationContainerParser.DataPointAndValue<T> parseDataPoint(
         List<? extends DataPoint<Object>> allDataPoints, com.bosch.ebike.bes3.ConfigurationContainer.DataPoint protoDp
      ) {
         Optional dataPoint = allDataPoints.stream().filter(lp$0 -> ConfigurationContainerParser.Companion.parseDataPoint$lambda$0(protoDp, lp$0)).findAny();

         Object decodedValue;
         try {
            Function1 unwrapFunction = this.getUnwrap();
            Object unwrapResult;
            if (unwrapFunction != null) {
               Address address = Address.Companion.fromRawAddress$xj2QHRw(KotlinBruecke.UShort_constructor$impl((short)protoDp.getAddress()));
               byte[] dataBytes = protoDp.getData().toByteArray();
               Intrinsics.checkNotNullExpressionValue(dataBytes, "protoDp.data.toByteArray()");
               unwrapResult = unwrapFunction.invoke(PayloadKt.decodePayload(address, false, dataBytes));
            } else {
               unwrapResult = null;
            }

            decodedValue = unwrapResult;
         } catch (UnsupportedOperationException e) {
            ConfigurationContainerParser.access$getLOGGER$cp().error("Error decoding data point:", e);
            decodedValue = Unit.INSTANCE;
         }

         Object value = decodedValue;
         return new ConfigurationContainerParser.DataPointAndValue<>((DataPoint<T>)dataPoint.orElse(null), (T)value);
      }

      @JvmStatic
      @Nullable
      public final <T> T getValue(@NotNull List<? extends ConfigurationContainerParser.DataPointAndValue<?>> values, @NotNull DataPoint<T> key) {
         Intrinsics.checkNotNullParameter(values, "values");
         Intrinsics.checkNotNullParameter(key, "key");
         return (T) values.stream()
            .filter(lp$0 -> ConfigurationContainerParser.Companion.getValue$lambda$1(key, lp$0))
            .map(lp$0 -> ConfigurationContainerParser.Companion.getValue$lambda$2((com.bosch.ebike.diagnostic.service.bes3.container.api.ConfigurationContainerParser.DataPointAndValue)lp$0))
            .findAny()
            .orElse(null);
      }

      @JvmStatic
      @NotNull
      public final ConfigurationContainerFileRepresentation parse(@NotNull InputStream s) {
         Intrinsics.checkNotNullParameter(s, "s");
         return this.parse(new ArrayList<>(), s);
      }

      @JvmStatic
      @NotNull
      public final ConfigurationContainerFileRepresentation parse(@NotNull List<? extends DataPoint<Object>> allDataPoints, @NotNull InputStream s) {
         Intrinsics.checkNotNullParameter(allDataPoints, "allDataPoints");
         Intrinsics.checkNotNullParameter(s, "s");
         ContainerParser containerParser = new ContainerParser();

         Optional optionalContainer;
         try {
            optionalContainer = containerParser.parseContainer(s, "BES3CONFIG");
         } catch (IOException e) {
            // Kotlin kennt keine gepruefften Ausnahmen: im Original-Bytecode beginnt die
            // Exception-Tabelle erst beim parseFrom, die IOException aus parseContainer
            // fliegt daher unveraendert weiter -> sneakyThrow (gleiche Exception-Instanz).
            throw ConfigurationContainerParser.Companion.<RuntimeException>sneakyThrow(e);
         }
         if (optionalContainer.isEmpty()) {
            return new ConfigurationContainerFileRepresentation(null, new byte[0], new byte[0], new byte[0], null, CollectionsKt.emptyList());
         }

         Header header = ((Container)optionalContainer.get()).getHeader();

         ConfigurationContainerFileRepresentation configurationContainer;
         try {
            ConfigurationContainer configurationContainerx = ConfigurationContainer.parseFrom(((Container)optionalContainer.get()).getPayload());
            if (allDataPoints.isEmpty() || !configurationContainerx.hasUnencrypted()) {
               return new ConfigurationContainerFileRepresentation(
                  header,
                  ((Container)optionalContainer.get()).getPayload(),
                  ((Container)optionalContainer.get()).getSignature(),
                  ((Container)optionalContainer.get()).getCertificates(),
                  configurationContainerx,
                  CollectionsKt.emptyList()
               );
            }

            DataPoints unencrypted = configurationContainerx.getUnencrypted();
            Intrinsics.checkNotNullExpressionValue(unencrypted, "configurationContainer.unencrypted");
            List dataPoints = this.getDataPoints(allDataPoints, unencrypted);
            configurationContainer = new ConfigurationContainerFileRepresentation(
               header,
               ((Container)optionalContainer.get()).getPayload(),
               ((Container)optionalContainer.get()).getSignature(),
               ((Container)optionalContainer.get()).getCertificates(),
               configurationContainerx,
               dataPoints
            );
         } catch (IOException e) {
            ConfigurationContainerParser.access$getLOGGER$cp().error("Error reading container", e);
            configurationContainer = new ConfigurationContainerFileRepresentation(null, new byte[0], new byte[0], new byte[0], null, CollectionsKt.emptyList());
         }

         return configurationContainer;
      }

      private final List<ConfigurationContainerParser.DataPointAndValue<?>> getDataPoints(
         List<? extends DataPoint<Object>> allDataPoints, DataPoints unencrypted
      ) {
         Object dataPointsList = unencrypted.getDataPointsList()
            .stream()
            .map(lp$0 -> ConfigurationContainerParser.Companion.getDataPoints$lambda$3(allDataPoints, lp$0))
            .collect(Collectors.toList());
         Intrinsics.checkNotNullExpressionValue(dataPointsList, "unencrypted.dataPointsLi\u2026lect(Collectors.toList())");
         return (List<ConfigurationContainerParser.DataPointAndValue<?>>)dataPointsList;
      }

      private static final boolean parseDataPoint$lambda$0(com.bosch.ebike.bes3.ConfigurationContainer.DataPoint $protoDp, DataPoint it) {
         Intrinsics.checkNotNullParameter($protoDp, "$protoDp");
         Intrinsics.checkNotNull(it);
         return (it.getAddress().build$Mh2AYeg() & '\uffff') == $protoDp.getAddress();
      }

      private static final boolean getValue$lambda$1(DataPoint $key, ConfigurationContainerParser.DataPointAndValue it) {
         Intrinsics.checkNotNullParameter($key, "$key");
         return it.getDp() == $key;
      }

      private static final Object getValue$lambda$2(ConfigurationContainerParser.DataPointAndValue obj) {
         Intrinsics.checkNotNullParameter(obj, "obj");
         return obj.getValue();
      }

      private static final ConfigurationContainerParser.DataPointAndValue getDataPoints$lambda$3(
         List $allDataPoints, com.bosch.ebike.bes3.ConfigurationContainer.DataPoint protoDp
      ) {
         Intrinsics.checkNotNullParameter($allDataPoints, "$allDataPoints");
         ConfigurationContainerParser.Companion companion = ConfigurationContainerParser.Companion;
         Intrinsics.checkNotNullExpressionValue(protoDp, "protoDp");
         return companion.parseDataPoint($allDataPoints, protoDp);
      }

      // Kotlin kennt keine gepruefften Ausnahmen: damit eine IOException unveraendert
      // (gleiche Instanz) aus parseContainer heraus weitergereicht werden kann.
      private static <E extends Throwable> E sneakyThrow(Throwable e) throws E {
         throw (E)e;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0001H\n\u00a2\u0006\u0002\b\u0004",
      d2 = {"<anonymous>", "Lkotlin/Function1;", "Lcom/google/protobuf/MessageLite;", "", "invoke"}
   )
   static final class Companion$unwrap$2
      extends Lambda<Function1<? super MessageLite, ? extends Object>>
      implements Function0<Function1<? super MessageLite, ? extends Object>> {
      public static final ConfigurationContainerParser.Companion$unwrap$2 INSTANCE = new ConfigurationContainerParser.Companion$unwrap$2();

      Companion$unwrap$2() {
         super(0);
      }

      @Nullable
      public final Function1<MessageLite, Object> invoke() {
         try {
            Class typeUtilsClass = ConfigurationContainerParser.Companion
               .getClass()
               .getClassLoader()
               .loadClass("com.bosch.ebike.messagebus.message.TypeUtilsKt");
            Class[] parameterTypes = new Class[]{MessageLite.class};
            Method methodRaw = typeUtilsClass.getMethod("unwrap", parameterTypes);
            Intrinsics.checkNotNullExpressionValue(methodRaw, "typeUtilsClass.getMethod\u2026 MessageLite::class.java)");
            Method method = methodRaw;
            return new ConfigurationContainerParser.Companion$unwrap$2.$1(method);
         } catch (Exception e) {
            ConfigurationContainerParser.access$getLOGGER$cp().error(e.getMessage(), e);
            // Bytecode: aconst_null -> checkcast Function1 -> areturn (Original liefert hier null)
            return null;
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 3,
         xi = 48,
         d1 = "\u0000\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n\u00a2\u0006\u0002\b\u0004",
         d2 = {"<anonymous>", "", "m", "Lcom/google/protobuf/MessageLite;", "invoke"}
      )
      static final class $1 extends Lambda<Object> implements Function1<MessageLite, Object> {
         final Method $method;

         $1(Method $method) {
            super(1);
            this.$method = $method;
         }

         @Nullable
         public final Object invoke(@NotNull MessageLite m) {
            Intrinsics.checkNotNullParameter(m, "m");

            Object[] invokeArgs;
            try {
               Method method = this.$method;
               invokeArgs = new Object[]{m};
               invokeArgs = (Object[])method.invoke(null, invokeArgs);
            } catch (Exception e) {
               ConfigurationContainerParser.access$getLOGGER$cp().error(e.getMessage(), e);
               invokeArgs = null;
            }

            return invokeArgs;
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0002\u0010\u0006R\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0005\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/container/api/ConfigurationContainerParser$DataPointAndValue;",
            "T",
            "",
            "dp",
            "Lcom/bosch/ebike/messagebus/DataPoint;",
            "value",
            "(Lcom/bosch/ebike/messagebus/DataPoint;Ljava/lang/Object;)V",
            "getDp",
            "()Lcom/bosch/ebike/messagebus/DataPoint;",
            "getValue",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "eds-domain-bes3"
      }
   )
   public static final class DataPointAndValue<T> {
      @Nullable
      private final DataPoint<T> dp;
      @Nullable
      private final T value;

      public DataPointAndValue(@Nullable DataPoint<T> dp, @Nullable T value) {
         this.dp = dp;
         this.value = (T)value;
      }

      @Nullable
      public final DataPoint<T> getDp() {
         return this.dp;
      }

      @Nullable
      public final T getValue() {
         return this.value;
      }
   }
}
