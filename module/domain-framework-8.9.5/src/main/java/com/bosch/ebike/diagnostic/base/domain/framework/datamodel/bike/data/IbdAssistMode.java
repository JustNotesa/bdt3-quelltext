package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.Identifiable;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KProperty1;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004BM\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\bH\u00c6\u0003J\t\u0010 \u001a\u00020\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\"\u001a\u00020\bH\u00c6\u0003J\t\u0010#\u001a\u00020\rH\u00c6\u0003J\t\u0010$\u001a\u00020\rH\u00c6\u0003J\t\u0010%\u001a\u00020\bH\u00c6\u0003J\t\u0010&\u001a\u00020\bH\u00c6\u0003Jc\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\bH\u00c6\u0001J\u0013\u0010(\u001a\u00020\r2\b\u0010)\u001a\u0004\u0018\u00010*H\u00d6\u0003J\t\u0010+\u001a\u00020\bH\u00d6\u0001J\t\u0010,\u001a\u00020\u0006H\u00d6\u0001R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015\u00a8\u0006.",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/Identifiable;",
         "it",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistModeMut;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistModeMut;)V",
         "id",
         "",
         "version",
         "",
         "longName",
         "shortName",
         "strength",
         "active",
         "",
         "userAdjusted",
         "distanceDriven",
         "energyConsumed",
         "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IZZII)V",
         "getActive",
         "()Z",
         "getDistanceDriven",
         "()I",
         "getEnergyConsumed",
         "getId",
         "()Ljava/lang/String;",
         "getLongName",
         "getShortName",
         "getStrength",
         "getUserAdjusted",
         "getVersion",
         "component1",
         "component2",
         "component3",
         "component4",
         "component5",
         "component6",
         "component7",
         "component8",
         "component9",
         "copy",
         "equals",
         "other",
         "",
         "hashCode",
         "toString",
         "Companion",
         "domain-framework"
   }
)
public final class IbdAssistMode implements Identifiable {
   @NotNull
   public static final IbdAssistMode.Companion Companion = new IbdAssistMode.Companion(null);
   @NotNull
   private final String id;
   private final int version;
   @NotNull
   private final String longName;
   @NotNull
   private final String shortName;
   private final int strength;
   private final boolean active;
   private final boolean userAdjusted;
   private final int distanceDriven;
   private final int energyConsumed;

   public IbdAssistMode(
      @NotNull String id,
      int version,
      @NotNull String longName,
      @NotNull String shortName,
      int strength,
      boolean active,
      boolean userAdjusted,
      int distanceDriven,
      int energyConsumed
   ) {
      super();
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(longName, "longName");
      Intrinsics.checkNotNullParameter(shortName, "shortName");
      this.id = id;
      this.version = version;
      this.longName = longName;
      this.shortName = shortName;
      this.strength = strength;
      this.active = active;
      this.userAdjusted = userAdjusted;
      this.distanceDriven = distanceDriven;
      this.energyConsumed = energyConsumed;
   }

   @NotNull
   @Override
   public String getId() {
      return this.id;
   }

   public final int getVersion() {
      return this.version;
   }

   @NotNull
   public final String getLongName() {
      return this.longName;
   }

   @NotNull
   public final String getShortName() {
      return this.shortName;
   }

   public final int getStrength() {
      return this.strength;
   }

   public final boolean getActive() {
      return this.active;
   }

   public final boolean getUserAdjusted() {
      return this.userAdjusted;
   }

   public final int getDistanceDriven() {
      return this.distanceDriven;
   }

   public final int getEnergyConsumed() {
      return this.energyConsumed;
   }

   public IbdAssistMode(@NotNull IbdAssistModeMut it) {
      this(
         it.getId(),
         it.getVersion(),
         it.getLongName(),
         it.getShortName(),
         it.getStrength(),
         it.getActive(),
         it.getUserAdjusted(),
         it.getDistanceDriven(),
         it.getEnergyConsumed()
      );
      Intrinsics.checkNotNullParameter(it, "it");
   }

   @NotNull
   public final String component1() {
      return this.getId();
   }

   public final int component2() {
      return this.version;
   }

   @NotNull
   public final String component3() {
      return this.longName;
   }

   @NotNull
   public final String component4() {
      return this.shortName;
   }

   public final int component5() {
      return this.strength;
   }

   public final boolean component6() {
      return this.active;
   }

   public final boolean component7() {
      return this.userAdjusted;
   }

   public final int component8() {
      return this.distanceDriven;
   }

   public final int component9() {
      return this.energyConsumed;
   }

   @NotNull
   public final IbdAssistMode copy(
      @NotNull String id,
      int version,
      @NotNull String longName,
      @NotNull String shortName,
      int strength,
      boolean active,
      boolean userAdjusted,
      int distanceDriven,
      int energyConsumed
   ) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(longName, "longName");
      Intrinsics.checkNotNullParameter(shortName, "shortName");
      return new IbdAssistMode(id, version, longName, shortName, strength, active, userAdjusted, distanceDriven, energyConsumed);
   }

   public static IbdAssistMode copy$default(
      IbdAssistMode var0, String var1, int var2, String var3, String var4, int var5, boolean var6, boolean var7, int var8, int var9, int var10, Object var11
   ) {
      if ((var10 & 1) != 0) {
         var1 = var0.getId();
      }

      if ((var10 & 2) != 0) {
         var2 = var0.version;
      }

      if ((var10 & 4) != 0) {
         var3 = var0.longName;
      }

      if ((var10 & 8) != 0) {
         var4 = var0.shortName;
      }

      if ((var10 & 16) != 0) {
         var5 = var0.strength;
      }

      if ((var10 & 32) != 0) {
         var6 = var0.active;
      }

      if ((var10 & 64) != 0) {
         var7 = var0.userAdjusted;
      }

      if ((var10 & 128) != 0) {
         var8 = var0.distanceDriven;
      }

      if ((var10 & 256) != 0) {
         var9 = var0.energyConsumed;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdAssistMode(id="
         + this.getId()
         + ", version="
         + this.version
         + ", longName="
         + this.longName
         + ", shortName="
         + this.shortName
         + ", strength="
         + this.strength
         + ", active="
         + this.active
         + ", userAdjusted="
         + this.userAdjusted
         + ", distanceDriven="
         + this.distanceDriven
         + ", energyConsumed="
         + this.energyConsumed
         + ")";
   }

   @Override
   public int hashCode() {
      int result = this.getId().hashCode();
      result = result * 31 + Integer.hashCode(this.version);
      result = result * 31 + this.longName.hashCode();
      result = result * 31 + this.shortName.hashCode();
      result = result * 31 + Integer.hashCode(this.strength);
      int var10000 = result * 31;
      byte var10001 = (byte)(this.active ? 1 : 0);
      if (this.active) {
         var10001 = 1;
      }

      result = var10000 + var10001;
      var10000 = result * 31;
      var10001 = (byte)(this.userAdjusted ? 1 : 0);
      if (this.userAdjusted) {
         var10001 = 1;
      }

      result = var10000 + var10001;
      result = result * 31 + Integer.hashCode(this.distanceDriven);
      return result * 31 + Integer.hashCode(this.energyConsumed);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdAssistMode var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.getId(), var2.getId())) {
         return false;
      } else if (this.version != var2.version) {
         return false;
      } else if (!Intrinsics.areEqual(this.longName, var2.longName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.shortName, var2.shortName)) {
         return false;
      } else if (this.strength != var2.strength) {
         return false;
      } else if (this.active != var2.active) {
         return false;
      } else if (this.userAdjusted != var2.userAdjusted) {
         return false;
      } else {
         return this.distanceDriven != var2.distanceDriven ? false : this.energyConsumed == var2.energyConsumed;
      }
   }

   @JvmStatic
   @NotNull
   public static final Comparator<IbdAssistMode> getMinToMaxStrengthThenNameComparer() {
      return Companion.getMinToMaxStrengthThenNameComparer();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0007\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode$Companion;",
            "",
            "()V",
            "getMinToMaxStrengthThenNameComparer",
            "Ljava/util/Comparator;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
            "Lkotlin/Comparator;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final Comparator<IbdAssistMode> getMinToMaxStrengthThenNameComparer() {
         KProperty1 var1 = (KProperty1)getMinToMaxStrengthThenNameComparer$1.INSTANCE;
         Comparator var2 = Comparator.comparingInt((IbdAssistMode p0) -> getMinToMaxStrengthThenNameComparer$lambda$0(var1, p0));
         KProperty1 var3 = (KProperty1)getMinToMaxStrengthThenNameComparer$2.INSTANCE;
         Comparator var10000 = var2.thenComparing(
            Comparator.comparing(
               (IbdAssistMode p0) -> getMinToMaxStrengthThenNameComparer$lambda$1(var3, p0),
               StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE)
            )
         );
         Intrinsics.checkNotNullExpressionValue(var10000, "comparingInt(IbdAssistMo\u2026.CASE_INSENSITIVE_ORDER))");
         return var10000;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz IbdAssistMode::strength (fehlte im Decompilat)
      static final class getMinToMaxStrengthThenNameComparer$1 extends PropertyReference1Impl {
         public static final getMinToMaxStrengthThenNameComparer$1 INSTANCE = new getMinToMaxStrengthThenNameComparer$1();

         getMinToMaxStrengthThenNameComparer$1() {
            super(IbdAssistMode.class, "strength", "getStrength()I", 0);
         }

         @Nullable
         @Override
         public Object get(@Nullable Object receiver) {
            return Integer.valueOf(((IbdAssistMode)receiver).getStrength());
         }
      }

      // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz IbdAssistMode::shortName (fehlte im Decompilat)
      static final class getMinToMaxStrengthThenNameComparer$2 extends PropertyReference1Impl {
         public static final getMinToMaxStrengthThenNameComparer$2 INSTANCE = new getMinToMaxStrengthThenNameComparer$2();

         getMinToMaxStrengthThenNameComparer$2() {
            super(IbdAssistMode.class, "shortName", "getShortName()Ljava/lang/String;", 0);
         }

         @Nullable
         @Override
         public Object get(@Nullable Object receiver) {
            return ((IbdAssistMode)receiver).getShortName();
         }
      }

      private static final int getMinToMaxStrengthThenNameComparer$lambda$0(KProperty1 $tmp0, IbdAssistMode p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return ((Number)$tmp0.invoke(p0)).intValue();
      }

      private static final String getMinToMaxStrengthThenNameComparer$lambda$1(KProperty1 $tmp0, IbdAssistMode p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return (String)$tmp0.invoke(p0);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
