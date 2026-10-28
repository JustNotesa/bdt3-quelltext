package com.bosch.ebike.diagnostic.common.common.settings.impl;

import com.bosch.ebike.diagnostic.common.common.settings.SettingBase;
import com.bosch.ebike.diagnostic.common.common.settings.Settings;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.module.kotlin.KotlinModule.Builder;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 '2\u00020\u0001:\u0001'B\u0005\u00a2\u0006\u0002\u0010\u0002J!\u0010\b\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u000bH\u0002\u00a2\u0006\u0002\u0010\fJ\"\u0010\r\u001a\u0002H\t\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005H\u0096\u0002\u00a2\u0006\u0002\u0010\u000eJ\u0014\u0010\u000f\u001a\u00020\u00102\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0011H\u0002J\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00102\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u0013H\u0002J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\n\u001a\u00020\u0016H\u0002\u00a2\u0006\u0002\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\n\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\n\u001a\u00020\u001dH\u0002J*\u0010\u001e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0000\u0012\u0002H\t0\u00070\u0006\"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u0005H\u0002J+\u0010\u001f\u001a\u00020 \"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\b\u0010!\u001a\u0004\u0018\u0001H\tH\u0016\u00a2\u0006\u0002\u0010\"J,\u0010#\u001a\u00020 \"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\u000e\u0010$\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\t0\u0007H\u0016J,\u0010%\u001a\u00020 \"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\u000e\u0010$\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\t0\u0007H\u0016J,\u0010&\u001a\u00020 \"\u0004\b\u0000\u0010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\t0\u00052\u000e\u0010$\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\t0\u0007H\u0016R(\u0010\u0003\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006(",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingsImpl;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "()V",
         "subscribers",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
         "",
         "Ljava/util/function/Consumer;",
         "deserialize",
         "T",
         "key",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingObj;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingObj;)Ljava/lang/Object;",
         "get",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;)Ljava/lang/Object;",
         "getEnum",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingEnum;",
         "getEnumOrNull",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingEnumOrNull;",
         "getIntOrNull",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingIntOrNull;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingIntOrNull;)Ljava/lang/Integer;",
         "getPathOrNull",
         "Ljava/nio/file/Path;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingPathOrNull;",
         "getStringOrNull",
         "",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingStringOrNull;",
         "getSubscribers",
         "put",
         "",
         "value",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;Ljava/lang/Object;)V",
         "readAndSubscribe",
         "listener",
         "subscribe",
         "unsubscribe",
         "Companion",
         "eds-common"
   }
)
public final class SettingsImpl implements Settings {
   @NotNull
   public static final SettingsImpl.Companion Companion = new SettingsImpl.Companion(null);
   @NotNull
   private final Map<SettingBase<?>, List<Consumer<?>>> subscribers = new LinkedHashMap<>();
   private static final Logger LOGGER = LoggerFactory.getLogger(SettingsImpl.class);
   @NotNull
   private static final ObjectMapper deSerializer = new ObjectMapper();

   private final <T> List<Consumer<? super T>> getSubscribers(SettingBase<T> key) {
      Map $this$getOrPut$iv = this.subscribers;
      int $i$f$getOrPut = 0;
      Object value$iv = $this$getOrPut$iv.get(key);
      Object var10000;
      if (value$iv == null) {
         int $i$a$$getOrPut$SettingsImpl$getSubscribers$1 = 0;
         Object answer$iv = new ArrayList();
         $this$getOrPut$iv.put(key, answer$iv);
         var10000 = answer$iv;
      } else {
         var10000 = value$iv;
      }

      return TypeIntrinsics.asMutableList(var10000);
   }

   @Override
   public <T> T get(@NotNull SettingBase<T> key) {
      Intrinsics.checkNotNullParameter(key, "key");
      SettingBase var2 = key;
      Object var10000;
      if (var2 instanceof SettingBase.SettingBoolean) {
         var10000 = SettingsPropertiesWrapper.getBooleanOrElse(key.getBase(), (Boolean)((SettingBase.SettingBoolean)key).getDefaultValue());
      } else if (var2 instanceof SettingBase.SettingEnum) {
         var10000 = this.getEnum((SettingBase.SettingEnum<?>)key);
      } else if (var2 instanceof SettingBase.SettingEnumOrNull) {
         var10000 = this.getEnumOrNull((SettingBase.SettingEnumOrNull<?>)key);
      } else if (var2 instanceof SettingBase.SettingInt) {
         var10000 = SettingsPropertiesWrapper.getInt(key.getBase(), ((Number)((SettingBase.SettingInt)key).getDefaultValue()).intValue());
      } else if (var2 instanceof SettingBase.SettingIntOrNull) {
         var10000 = this.getIntOrNull((SettingBase.SettingIntOrNull)key);
      } else if (var2 instanceof SettingBase.SettingLong) {
         var10000 = SettingsPropertiesWrapper.getLong(key.getBase(), ((Number)((SettingBase.SettingLong)key).getDefaultValue()).longValue());
      } else if (var2 instanceof SettingBase.SettingObj) {
         var10000 = this.deserialize((SettingBase.SettingObj<T>)key);
      } else if (var2 instanceof SettingBase.SettingDouble) {
         var10000 = SettingsPropertiesWrapper.getDouble(key.getBase(), ((Number)((SettingBase.SettingDouble)key).getDefaultValue()).doubleValue());
      } else if (var2 instanceof SettingBase.SettingString) {
         var10000 = SettingsPropertiesWrapper.get(key.getBase());
         if (var10000 == null) {
            var10000 = (String)((SettingBase.SettingString)key).getDefaultValue();
         }

         var10000 = var10000;
      } else if (var2 instanceof SettingBase.SettingStringOrNull) {
         var10000 = this.getStringOrNull((SettingBase.SettingStringOrNull)key);
      } else if (var2 instanceof SettingBase.SettingPathOrNull) {
         var10000 = this.getPathOrNull((SettingBase.SettingPathOrNull)key);
      } else {
         if (!(var2 instanceof SettingBase.SettingConst)) {
            throw new NoWhenBranchMatchedException();
         }

         var10000 = ((SettingBase.SettingConst)key).getConstantValue();
      }

      return (T)var10000;
   }

   private final Integer getIntOrNull(SettingBase.SettingIntOrNull key) {
      String var10000 = SettingsPropertiesWrapper.get(key.getBase());
      return var10000 != null ? StringsKt.toIntOrNull(var10000) : null;
   }

   private final String getStringOrNull(SettingBase.SettingStringOrNull key) {
      String var10000 = SettingsPropertiesWrapper.get(key.getBase());
      if (var10000 == null) {
         return null;
      }

      String baseStr = var10000;
      return !key.getAllowEmpty() && baseStr.length() == 0 ? null : baseStr;
   }

   private final Path getPathOrNull(SettingBase.SettingPathOrNull key) {
      String var10000 = SettingsPropertiesWrapper.get(key.getBase());
      if (var10000 == null) {
         return null;
      }

      String pathStr = var10000;
      if (!key.getAllowEmpty() && pathStr.length() == 0) {
         return null;
      }

      Path var3;
      try {
         var3 = Path.of(pathStr);
      } catch (InvalidPathException e) {
         LOGGER.error("Error getting path for {}", key.getBase(), e);
         var3 = (Path)null;
      }

      return var3;
   }

   private final Object getEnum(SettingBase.SettingEnum<?> key) {
      return getEnum$helper(key);
   }

   private final Object getEnumOrNull(SettingBase.SettingEnumOrNull<?> key) {
      return getEnumOrNull$helper$1(key);
   }

   @Override
   public <T> void put(@NotNull SettingBase<T> key, @Nullable T value) {
      Intrinsics.checkNotNullParameter(key, "key");
      if (value == null) {
         SettingsPropertiesWrapper.remove(key.getBase());
         Iterable $this$forEach$iv = this.getSubscribers(key);
         int $i$f$forEach = 0;

         for (Object element$iv : $this$forEach$iv) {
            Consumer it = (Consumer)element$iv;
            int $i$a$$forEach$SettingsImpl$put$1 = 0;
            it.accept(key.getDefaultValue());
         }
      } else {
         try {
            SettingBase var10 = key;
            if (var10 instanceof SettingBase.SettingBoolean) {
               SettingsPropertiesWrapper.put(key.getBase(), value.toString());
            } else if (var10 instanceof SettingBase.SettingEnum) {
               SettingsPropertiesWrapper.put(key.getBase(), ((Enum)value).name());
            } else if (var10 instanceof SettingBase.SettingEnumOrNull) {
               SettingsPropertiesWrapper.put(key.getBase(), ((Enum)value).name());
            } else if (var10 instanceof SettingBase.SettingInt) {
               SettingsPropertiesWrapper.put(key.getBase(), value.toString());
            } else if (var10 instanceof SettingBase.SettingIntOrNull) {
               SettingsPropertiesWrapper.put(key.getBase(), value.toString());
            } else if (var10 instanceof SettingBase.SettingLong) {
               SettingsPropertiesWrapper.put(key.getBase(), value.toString());
            } else if (var10 instanceof SettingBase.SettingObj) {
               SettingsPropertiesWrapper.put(key.getBase(), deSerializer.writeValueAsString(value));
            } else if (var10 instanceof SettingBase.SettingDouble) {
               SettingsPropertiesWrapper.put(key.getBase(), value.toString());
            } else if (var10 instanceof SettingBase.SettingString) {
               SettingsPropertiesWrapper.put(key.getBase(), (String)value);
            } else if (var10 instanceof SettingBase.SettingStringOrNull) {
               SettingsPropertiesWrapper.put(key.getBase(), (String)value);
            } else if (var10 instanceof SettingBase.SettingPathOrNull) {
               SettingsPropertiesWrapper.put(key.getBase(), value.toString());
            } else if (var10 instanceof SettingBase.SettingConst) {
               LOGGER.debug("Ignoring set of constant setting " + key.getBase());
            }

            Iterable $this$forEach$iv = this.getSubscribers(key);
            int $i$f$forEach = 0;

            for (Object element$iv : $this$forEach$iv) {
               Consumer it = (Consumer)element$iv;
               int $i$a$$forEach$SettingsImpl$put$2 = 0;
               it.accept(value);
            }
         } catch (JacksonException e) {
            LOGGER.error("Error serializing setting {}. Setting is unchanged.", key.getBase(), e);
         }
      }
   }

   @Override
   public <T> void subscribe(@NotNull SettingBase<T> key, @NotNull Consumer<? super T> listener) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(listener, "listener");
      this.getSubscribers(key).add(listener);
   }

   @Override
   public <T> void readAndSubscribe(@NotNull SettingBase<T> key, @NotNull Consumer<? super T> listener) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(listener, "listener");
      this.subscribe(key, listener);
      listener.accept(this.get(key));
   }

   @Override
   public <T> void unsubscribe(@NotNull SettingBase<T> key, @NotNull Consumer<? super T> listener) {
      Intrinsics.checkNotNullParameter(key, "key");
      Intrinsics.checkNotNullParameter(listener, "listener");
      this.getSubscribers(key).removeAll(CollectionsKt.listOf(listener));
   }

   private final <T> T deserialize(SettingBase.SettingObj<T> key) {
      String var10000 = SettingsPropertiesWrapper.get(key.getBase());
      if (var10000 == null) {
         return (T)key.getDefaultValue();
      }

      String rawValue = var10000;

      Object var3;
      try {
         var3 = deSerializer.readValue(rawValue, key.getTypeReference());
      } catch (JacksonException e) {
         LOGGER.error("Error deserializing setting {}", key.getBase(), e);
         var3 = key.getDefaultValue();
      }

      return (T)var3;
   }

   private static final <T extends Enum<T>> T getEnum$helper(SettingBase.SettingEnum<T> key) {
      Enum var10000 = SettingsPropertiesWrapper.getEnum(key.getBase(), (Class)key.getType(), (Enum)key.getDefaultValue());
      Intrinsics.checkNotNullExpressionValue(var10000, "getEnum(key.base, key.type, key.defaultValue)");
      return (T)var10000;
   }

   private static final <T extends Enum<T>> T getEnumOrNull$helper$1(SettingBase.SettingEnumOrNull<T> key) {
      return SettingsPropertiesWrapper.getEnum(key.getBase(), key.getType(), null);
   }

   static {
      deSerializer.registerModule(new Builder().build());
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingsImpl$Companion;",
            "",
            "()V",
            "LOGGER",
            "Lorg/slf4j/Logger;",
            "kotlin.jvm.PlatformType",
            "deSerializer",
            "Lcom/fasterxml/jackson/databind/ObjectMapper;",
            "eds-common"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
