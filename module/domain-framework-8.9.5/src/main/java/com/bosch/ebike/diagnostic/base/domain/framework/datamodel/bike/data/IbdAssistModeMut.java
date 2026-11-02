package com.bosch.ebike.diagnostic.base.domain.framework.datamodel.bike.data;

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
   d1 = "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004BM\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\b\u00a2\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\bH\u00c6\u0003J\t\u0010\"\u001a\u00020\u0006H\u00c6\u0003J\t\u0010#\u001a\u00020\u0006H\u00c6\u0003J\t\u0010$\u001a\u00020\bH\u00c6\u0003J\t\u0010%\u001a\u00020\rH\u00c6\u0003J\t\u0010&\u001a\u00020\rH\u00c6\u0003J\t\u0010'\u001a\u00020\bH\u00c6\u0003J\t\u0010(\u001a\u00020\bH\u00c6\u0003Jc\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\bH\u00c6\u0001J\u0013\u0010*\u001a\u00020\r2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010,\u001a\u00020\bH\u00d6\u0001J\t\u0010-\u001a\u00020\u0006H\u00d6\u0001R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0010\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0011\u0010\n\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017\u00a8\u0006/",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistModeMut;",
         "",
         "it",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;",
         "(Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistMode;)V",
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
         "setActive",
         "(Z)V",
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
         "hashCode",
         "toString",
         "Companion",
         "domain-framework"
   }
)
public final class IbdAssistModeMut {
   @NotNull
   public static final IbdAssistModeMut.Companion Companion = new IbdAssistModeMut.Companion(null);
   @NotNull
   private final String id;
   private final int version;
   @NotNull
   private final String longName;
   @NotNull
   private final String shortName;
   private final int strength;
   private boolean active;
   private final boolean userAdjusted;
   private final int distanceDriven;
   private final int energyConsumed;

   public IbdAssistModeMut(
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
   public final String getId() {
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

   public final void setActive(boolean $set$$$) {
      this.active = $set$$$;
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

   public IbdAssistModeMut(@NotNull IbdAssistMode it) {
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
      return this.id;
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
   public final IbdAssistModeMut copy(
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
      return new IbdAssistModeMut(id, version, longName, shortName, strength, active, userAdjusted, distanceDriven, energyConsumed);
   }

   public static IbdAssistModeMut copy$default(
      IbdAssistModeMut this$0, String id, int version, String longName, String shortName, int strength, boolean active, boolean userAdjusted, int distanceDriven, int energyConsumed, int mask, Object marker
   ) {
      if ((mask & 1) != 0) {
         id = this$0.id;
      }

      if ((mask & 2) != 0) {
         version = this$0.version;
      }

      if ((mask & 4) != 0) {
         longName = this$0.longName;
      }

      if ((mask & 8) != 0) {
         shortName = this$0.shortName;
      }

      if ((mask & 16) != 0) {
         strength = this$0.strength;
      }

      if ((mask & 32) != 0) {
         active = this$0.active;
      }

      if ((mask & 64) != 0) {
         userAdjusted = this$0.userAdjusted;
      }

      if ((mask & 128) != 0) {
         distanceDriven = this$0.distanceDriven;
      }

      if ((mask & 256) != 0) {
         energyConsumed = this$0.energyConsumed;
      }

      return this$0.copy(id, version, longName, shortName, strength, active, userAdjusted, distanceDriven, energyConsumed);
   }

   @NotNull
   @Override
   public String toString() {
      return "IbdAssistModeMut(id="
         + this.id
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
      int result = this.id.hashCode();
      result = result * 31 + Integer.hashCode(this.version);
      result = result * 31 + this.longName.hashCode();
      result = result * 31 + this.shortName.hashCode();
      result = result * 31 + Integer.hashCode(this.strength);
      int resultTimes31 = result * 31;
      byte booleanFlag = (byte)(this.active ? 1 : 0);
      if (this.active) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      resultTimes31 = result * 31;
      booleanFlag = (byte)(this.userAdjusted ? 1 : 0);
      if (this.userAdjusted) {
         booleanFlag = 1;
      }

      result = resultTimes31 + booleanFlag;
      result = result * 31 + Integer.hashCode(this.distanceDriven);
      return result * 31 + Integer.hashCode(this.energyConsumed);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof IbdAssistModeMut otherIbdAssistModeMut)) {
         return false;
      } else if (!Intrinsics.areEqual(this.id, otherIbdAssistModeMut.id)) {
         return false;
      } else if (this.version != otherIbdAssistModeMut.version) {
         return false;
      } else if (!Intrinsics.areEqual(this.longName, otherIbdAssistModeMut.longName)) {
         return false;
      } else if (!Intrinsics.areEqual(this.shortName, otherIbdAssistModeMut.shortName)) {
         return false;
      } else if (this.strength != otherIbdAssistModeMut.strength) {
         return false;
      } else if (this.active != otherIbdAssistModeMut.active) {
         return false;
      } else if (this.userAdjusted != otherIbdAssistModeMut.userAdjusted) {
         return false;
      } else {
         return this.distanceDriven != otherIbdAssistModeMut.distanceDriven ? false : this.energyConsumed == otherIbdAssistModeMut.energyConsumed;
      }
   }

   @JvmStatic
   @NotNull
   public static final Comparator<IbdAssistModeMut> getComparer() {
      return Companion.getComparer();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006H\u0007\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistModeMut$Companion;",
            "",
            "()V",
            "getComparer",
            "Ljava/util/Comparator;",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/datamodel/bike/data/IbdAssistModeMut;",
            "Lkotlin/Comparator;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final Comparator<IbdAssistModeMut> getComparer() {
         KProperty1 strengthProperty = (KProperty1)getComparer$1.INSTANCE;
         Comparator strengthComparator = Comparator.comparingInt((IbdAssistModeMut p0) -> getComparer$lambda$0(strengthProperty, p0)).reversed();
         KProperty1 shortNameProperty = (KProperty1)getComparer$2.INSTANCE;
         Comparator comparator = strengthComparator.thenComparing(
            Comparator.comparing(
               (IbdAssistModeMut p0) -> getComparer$lambda$1(shortNameProperty, p0), StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE)
            )
         );
         Intrinsics.checkNotNullExpressionValue(comparator, "comparingInt(IbdAssistMo\u2026.CASE_INSENSITIVE_ORDER))");
         return comparator;
      }

      // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz IbdAssistModeMut::strength (fehlte im Decompilat)
      static final class getComparer$1 extends PropertyReference1Impl {
         public static final getComparer$1 INSTANCE = new getComparer$1();

         getComparer$1() {
            super(IbdAssistModeMut.class, "strength", "getStrength()I", 0);
         }

         @Nullable
         @Override
         public Object get(@Nullable Object receiver) {
            return Integer.valueOf(((IbdAssistModeMut)receiver).getStrength());
         }
      }

      // REKONSTRUIERT aus Bytecode: synthetische Kotlin-Property-Referenz IbdAssistModeMut::longName (fehlte im Decompilat)
      static final class getComparer$2 extends PropertyReference1Impl {
         public static final getComparer$2 INSTANCE = new getComparer$2();

         getComparer$2() {
            super(IbdAssistModeMut.class, "longName", "getLongName()Ljava/lang/String;", 0);
         }

         @Nullable
         @Override
         public Object get(@Nullable Object receiver) {
            return ((IbdAssistModeMut)receiver).getLongName();
         }
      }

      private static final int getComparer$lambda$0(KProperty1 $tmp0, IbdAssistModeMut p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return ((Number)$tmp0.invoke(p0)).intValue();
      }

      private static final String getComparer$lambda$1(KProperty1 $tmp0, IbdAssistModeMut p0) {
         Intrinsics.checkNotNullParameter($tmp0, "$tmp0");
         return (String)$tmp0.invoke(p0);
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
