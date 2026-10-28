package com.bosch.ebike.diagnostic.common.common.settings;

import com.bosch.ebike.diagnostic.common.common.settings.impl.SettingName;
import com.fasterxml.jackson.core.type.TypeReference;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \f*\u0004\b\u0000\u0010\u00012\u00020\u0002:\r\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\u0017\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u00028\u0000\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u0082\u0001\f\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$\u00a8\u0006%",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
         "T",
         "",
         "base",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
         "defaultValue",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Ljava/lang/Object;)V",
         "getBase",
         "()Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
         "getDefaultValue",
         "()Ljava/lang/Object;",
         "Ljava/lang/Object;",
         "Companion",
         "SettingBoolean",
         "SettingConst",
         "SettingDouble",
         "SettingEnum",
         "SettingEnumOrNull",
         "SettingInt",
         "SettingIntOrNull",
         "SettingLong",
         "SettingObj",
         "SettingPathOrNull",
         "SettingString",
         "SettingStringOrNull",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingBoolean;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingConst;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingDouble;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingEnum;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingEnumOrNull;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingInt;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingIntOrNull;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingLong;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingObj;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingPathOrNull;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingString;",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingStringOrNull;",
         "eds-common"
   }
)
public abstract sealed class SettingBase<T>
   permits SettingBase.SettingBoolean,
   SettingBase.SettingConst,
   SettingBase.SettingDouble,
   SettingBase.SettingEnum,
   SettingBase.SettingEnumOrNull,
   SettingBase.SettingInt,
   SettingBase.SettingIntOrNull,
   SettingBase.SettingLong,
   SettingBase.SettingObj,
   SettingBase.SettingPathOrNull,
   SettingBase.SettingString,
   SettingBase.SettingStringOrNull {
   @NotNull
   public static final SettingBase.Companion Companion = new SettingBase.Companion(null);
   @NotNull
   private final SettingName base;
   private final T defaultValue;

   private SettingBase(SettingName base, T defaultValue) {
      this.base = base;
      this.defaultValue = (T)defaultValue;
   }

   @NotNull
   public final SettingName getBase() {
      return this.base;
   }

   public final T getDefaultValue() {
      return this.defaultValue;
   }

   public SettingBase(SettingName base, Object defaultValue, DefaultConstructorMarker $constructor_marker) {
      this(base, (T)defaultValue);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J'\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\n0\u0004\"\u0004\b\u0001\u0010\n2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u0002H\n\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u000eJ6\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\n0\u0004\"\u0010\b\u0001\u0010\n\u0018\u0001*\b\u0012\u0004\u0012\u0002H\n0\u00102\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\nH\u0086\b\u00a2\u0006\u0002\u0010\u0011J?\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\n0\u0004\"\u000e\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\n0\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\n\u00a2\u0006\u0002\u0010\u0014J+\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\n0\u0004\"\u0010\b\u0001\u0010\n\u0018\u0001*\b\u0012\u0004\u0012\u0002H\n0\u00102\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\bJ4\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\n0\u0004\"\u000e\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\n0\u00132\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0017J\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00042\u0006\u0010\u0006\u001a\u00020\u0007J\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u001aJ,\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0004\"\u0006\b\u0001\u0010\n\u0018\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\nH\u0086\b\u00a2\u0006\u0002\u0010\fJ5\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002H\n0\u0004\"\u0004\b\u0001\u0010\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\n0\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u0002H\n\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0005J\u001c\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020#J\u001e\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0005\u00a8\u0006%",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$Companion;",
            "",
            "()V",
            "mkBool",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "defaultValue",
            "mkConst",
            "T",
            "constantValue",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "mkDouble",
            "",
            "mkEnum",
            "",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Ljava/lang/Enum;)Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "clazz",
            "Ljava/lang/Class;",
            "(Ljava/lang/Class;Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Ljava/lang/Enum;)Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "mkEnumOrNull",
            "mkInt",
            "",
            "mkIntOrNull",
            "mkLong",
            "",
            "mkObj",
            "typeReference",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "(Lcom/fasterxml/jackson/core/type/TypeReference;Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Ljava/lang/Object;)Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "mkPathOrNull",
            "Ljava/nio/file/Path;",
            "allowEmpty",
            "mkString",
            "",
            "mkStringOrNull",
            "eds-common"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final SettingBase<Integer> mkInt(@NotNull SettingName base, int defaultValue) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingInt(base, defaultValue);
      }

      @NotNull
      public final SettingBase<Integer> mkIntOrNull(@NotNull SettingName base) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingIntOrNull(base);
      }

      @NotNull
      public final SettingBase<Long> mkLong(@NotNull SettingName base, long defaultValue) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingLong(base, defaultValue);
      }

      @NotNull
      public final SettingBase<Double> mkDouble(@NotNull SettingName base, double defaultValue) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingDouble(base, defaultValue);
      }

      @NotNull
      public final SettingBase<Boolean> mkBool(@NotNull SettingName base, boolean defaultValue) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingBoolean(base, defaultValue);
      }

      @NotNull
      public final SettingBase<String> mkString(@NotNull SettingName base, @NotNull String defaultValue) {
         Intrinsics.checkNotNullParameter(base, "base");
         Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
         return new SettingBase.SettingString(base, defaultValue);
      }

      @NotNull
      public final SettingBase<String> mkStringOrNull(@NotNull SettingName base, boolean allowEmpty) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingStringOrNull(base, allowEmpty);
      }

      @NotNull
      public final SettingBase<Path> mkPathOrNull(@NotNull SettingName base, boolean allowEmpty) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingPathOrNull(base, allowEmpty);
      }

      public final <T> SettingBase<T> mkObj(SettingName base, T defaultValue) {
         Intrinsics.checkNotNullParameter(base, "base");
         int $i$f$mkObj = 0;
         int $i$f$jacksonTypeRef = 0;
         Intrinsics.needClassReification();
         return this.mkObj(new SettingBase$Companion$mkObj$$inlined$jacksonTypeRef$1<>(), base, (T)defaultValue);
      }

      @NotNull
      public final <T> SettingBase<T> mkObj(@NotNull TypeReference<T> typeReference, @NotNull SettingName base, T defaultValue) {
         Intrinsics.checkNotNullParameter(typeReference, "typeReference");
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingObj<>(typeReference, base, (T)defaultValue);
      }

      public final <T extends Enum<T>> SettingBase<T> mkEnum(SettingName base, T defaultValue) {
         Intrinsics.checkNotNullParameter(base, "base");
         Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
         int $i$f$mkEnum = 0;
         Intrinsics.reifiedOperationMarker(4, "T");
         return this.mkEnum((Class<T>)(Class)Enum.class, base, (T)defaultValue);
      }

      @NotNull
      public final <T extends Enum<T>> SettingBase<T> mkEnum(@NotNull Class<T> clazz, @NotNull SettingName base, @NotNull T defaultValue) {
         Intrinsics.checkNotNullParameter(clazz, "clazz");
         Intrinsics.checkNotNullParameter(base, "base");
         Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
         return new SettingBase.SettingEnum(clazz, base, (T)defaultValue);
      }

      public final <T extends Enum<T>> SettingBase<T> mkEnumOrNull(SettingName base) {
         Intrinsics.checkNotNullParameter(base, "base");
         int $i$f$mkEnumOrNull = 0;
         Intrinsics.reifiedOperationMarker(4, "T");
         return this.mkEnumOrNull((Class<T>)(Class)Enum.class, base);
      }

      @NotNull
      public final <T extends Enum<T>> SettingBase<T> mkEnumOrNull(@NotNull Class<T> clazz, @NotNull SettingName base) {
         Intrinsics.checkNotNullParameter(clazz, "clazz");
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingEnumOrNull(clazz, base);
      }

      @NotNull
      public final <T> SettingBase<T> mkConst(@NotNull SettingName base, T constantValue) {
         Intrinsics.checkNotNullParameter(base, "base");
         return new SettingBase.SettingConst<>((T)constantValue, base);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingBoolean;",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "defaultValue",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Z)V",
            "eds-common"
      }
   )
   public static final class SettingBoolean extends SettingBase<Boolean> {
      public SettingBoolean(@NotNull SettingName base, boolean defaultValue) {
         super(base, defaultValue, null);
         Intrinsics.checkNotNullParameter(base, "base");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0013\u0010\u0003\u001a\u00028\u0001\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingConst;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "constantValue",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "(Ljava/lang/Object;Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;)V",
            "getConstantValue",
            "()Ljava/lang/Object;",
            "Ljava/lang/Object;",
            "eds-common"
      }
   )
   public static final class SettingConst<T> extends SettingBase<T> {
      private final T constantValue;

      public SettingConst(T constantValue, @NotNull SettingName base) {
         super(base, constantValue, null);
         Intrinsics.checkNotNullParameter(base, "base");
         this.constantValue = (T)constantValue;
      }

      public final T getConstantValue() {
         return this.constantValue;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingDouble;",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "defaultValue",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;D)V",
            "eds-common"
      }
   )
   public static final class SettingDouble extends SettingBase<Double> {
      public SettingDouble(@NotNull SettingName base, double defaultValue) {
         super(base, defaultValue, null);
         Intrinsics.checkNotNullParameter(base, "base");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingEnum;",
            "T",
            "",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "type",
            "Ljava/lang/Class;",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "defaultValue",
            "(Ljava/lang/Class;Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Ljava/lang/Enum;)V",
            "getType",
            "()Ljava/lang/Class;",
            "eds-common"
      }
   )
   public static final class SettingEnum<T extends Enum<T>> extends SettingBase<T> {
      @NotNull
      private final Class<T> type;

      public SettingEnum(@NotNull Class<T> type, @NotNull SettingName base, @NotNull T defaultValue) {
         super(base, defaultValue, null);
         Intrinsics.checkNotNullParameter(type, "type");
         Intrinsics.checkNotNullParameter(base, "base");
         Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
         this.type = type;
      }

      @NotNull
      public final Class<T> getType() {
         return this.type;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u000e\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00010\u0003B\u001b\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingEnumOrNull;",
            "T",
            "",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "type",
            "Ljava/lang/Class;",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "(Ljava/lang/Class;Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;)V",
            "getType",
            "()Ljava/lang/Class;",
            "eds-common"
      }
   )
   public static final class SettingEnumOrNull<T extends Enum<T>> extends SettingBase<T> {
      @NotNull
      private final Class<T> type;

      public SettingEnumOrNull(@NotNull Class<T> type, @NotNull SettingName base) {
         super(base, null, null);
         Intrinsics.checkNotNullParameter(type, "type");
         Intrinsics.checkNotNullParameter(base, "base");
         this.type = type;
      }

      @NotNull
      public final Class<T> getType() {
         return this.type;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingInt;",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "defaultValue",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;I)V",
            "eds-common"
      }
   )
   public static final class SettingInt extends SettingBase<Integer> {
      public SettingInt(@NotNull SettingName base, int defaultValue) {
         super(base, defaultValue, null);
         Intrinsics.checkNotNullParameter(base, "base");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0006",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingIntOrNull;",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;)V",
            "eds-common"
      }
   )
   public static final class SettingIntOrNull extends SettingBase<Integer> {
      public SettingIntOrNull(@NotNull SettingName base) {
         super(base, null, null);
         Intrinsics.checkNotNullParameter(base, "base");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingLong;",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "defaultValue",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;J)V",
            "eds-common"
      }
   )
   public static final class SettingLong extends SettingBase<Long> {
      public SettingLong(@NotNull SettingName base, long defaultValue) {
         super(base, defaultValue, null);
         Intrinsics.checkNotNullParameter(base, "base");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B#\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00028\u0001\u00a2\u0006\u0002\u0010\bR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingObj;",
            "T",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "typeReference",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "defaultValue",
            "(Lcom/fasterxml/jackson/core/type/TypeReference;Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Ljava/lang/Object;)V",
            "getTypeReference",
            "()Lcom/fasterxml/jackson/core/type/TypeReference;",
            "eds-common"
      }
   )
   public static final class SettingObj<T> extends SettingBase<T> {
      @NotNull
      private final TypeReference<T> typeReference;

      public SettingObj(@NotNull TypeReference<T> typeReference, @NotNull SettingName base, T defaultValue) {
         super(base, defaultValue, null);
         Intrinsics.checkNotNullParameter(typeReference, "typeReference");
         Intrinsics.checkNotNullParameter(base, "base");
         this.typeReference = typeReference;
      }

      @NotNull
      public final TypeReference<T> getTypeReference() {
         return this.typeReference;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingPathOrNull;",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "Ljava/nio/file/Path;",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "allowEmpty",
            "",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Z)V",
            "getAllowEmpty",
            "()Z",
            "eds-common"
      }
   )
   public static final class SettingPathOrNull extends SettingBase<Path> {
      private final boolean allowEmpty;

      public SettingPathOrNull(@NotNull SettingName base, boolean allowEmpty) {
         super(base, null, null);
         Intrinsics.checkNotNullParameter(base, "base");
         this.allowEmpty = allowEmpty;
      }

      public final boolean getAllowEmpty() {
         return this.allowEmpty;
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingString;",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "defaultValue",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Ljava/lang/String;)V",
            "eds-common"
      }
   )
   public static final class SettingString extends SettingBase<String> {
      public SettingString(@NotNull SettingName base, @NotNull String defaultValue) {
         super(base, defaultValue, null);
         Intrinsics.checkNotNullParameter(base, "base");
         Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\n",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase$SettingStringOrNull;",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
            "",
            "base",
            "Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;",
            "allowEmpty",
            "",
            "(Lcom/bosch/ebike/diagnostic/common/common/settings/impl/SettingName;Z)V",
            "getAllowEmpty",
            "()Z",
            "eds-common"
      }
   )
   public static final class SettingStringOrNull extends SettingBase<String> {
      private final boolean allowEmpty;

      public SettingStringOrNull(@NotNull SettingName base, boolean allowEmpty) {
         super(base, null, null);
         Intrinsics.checkNotNullParameter(base, "base");
         this.allowEmpty = allowEmpty;
      }

      public final boolean getAllowEmpty() {
         return this.allowEmpty;
      }
   }
}
