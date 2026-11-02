package com.bosch.ebike.diagnostic.service.bes2.data;

import com.google.common.base.Preconditions;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B(\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\tJ\u0019\u0010L\u001a\u00020\u0003H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bM\u0010\u0013J\u0019\u0010N\u001a\u00020\u0005H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bO\u0010\u0016J\u0019\u0010P\u001a\u00020\u0007H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bQ\u0010\u0019J\u0019\u0010R\u001a\u00020\u0007H\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bS\u0010\u0019J>\u0010T\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\bU\u0010VJ\u0013\u0010W\u001a\u00020X2\b\u0010Y\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010Z\u001a\u00020[H\u0016J\t\u0010\\\u001a\u00020]H\u00d6\u0001R\u001a\u0010\n\u001a\u00020\u000b8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000b8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u000b8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u001c\u0010\u0002\u001a\u00020\u0003\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u00020\u0005\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u00020\u0007\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b \u0010\u001eR\u001a\u0010!\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u001a\u0010#\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b$\u0010\u001eR\u001a\u0010%\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b&\u0010\u001eR\u001a\u0010'\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b(\u0010\u001eR\u001a\u0010)\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b*\u0010\u001eR\u001a\u0010+\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b,\u0010\u001eR\u001a\u0010-\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b.\u0010\u001eR\u001a\u0010/\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b0\u0010\u001eR\u001a\u00101\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b2\u0010\u001eR\u001a\u00103\u001a\u00020\u000b8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b4\u0010\rR\u001c\u0010\u0006\u001a\u00020\u0007\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b5\u0010\u0019R\u001a\u00106\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b7\u0010\u001eR\u001a\u00108\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b9\u0010\u001eR\u001a\u0010:\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b;\u0010\u001eR\u001a\u0010<\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b=\u0010\u001eR\u001a\u0010>\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b?\u0010\u001eR\u001a\u0010@\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\bA\u0010\u001eR\u001a\u0010B\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\bC\u0010\u001eR\u001a\u0010D\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\bE\u0010\u001eR\u001a\u0010F\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\bG\u0010\u001eR\u001a\u0010H\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\bI\u0010\u001eR\u001a\u0010J\u001a\u00020\u001c8F\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\bK\u0010\u001e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006^",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSpeedCounter;",
         "",
         "freezeTime",
         "Lkotlin/UInt;",
         "generals",
         "Lkotlin/UByteArray;",
         "wscEvents",
         "Lkotlin/UShortArray;",
         "rlcEvents",
         "(I[B[S[SLkotlin/jvm/internal/DefaultConstructorMarker;)V",
         "dummyByte",
         "Lkotlin/UByte;",
         "getDummyByte-w2LRezQ",
         "()B",
         "featureVersionMajor",
         "getFeatureVersionMajor-w2LRezQ",
         "featureVersionMinor",
         "getFeatureVersionMinor-w2LRezQ",
         "getFreezeTime-pVg5ArA",
         "()I",
         "I",
         "getGenerals-TcUX1vc",
         "()[B",
         "[B",
         "getRlcEvents-amswpOA",
         "()[S",
         "[S",
         "rlcSpeed",
         "Lkotlin/UShort;",
         "getRlcSpeed-Mh2AYeg",
         "()S",
         "rlcSpeedRange_0_6",
         "getRlcSpeedRange_0_6-Mh2AYeg",
         "rlcSpeedRange_11_16",
         "getRlcSpeedRange_11_16-Mh2AYeg",
         "rlcSpeedRange_16_21",
         "getRlcSpeedRange_16_21-Mh2AYeg",
         "rlcSpeedRange_21_26",
         "getRlcSpeedRange_21_26-Mh2AYeg",
         "rlcSpeedRange_26_31",
         "getRlcSpeedRange_26_31-Mh2AYeg",
         "rlcSpeedRange_31_36",
         "getRlcSpeedRange_31_36-Mh2AYeg",
         "rlcSpeedRange_36_41",
         "getRlcSpeedRange_36_41-Mh2AYeg",
         "rlcSpeedRange_41_46",
         "getRlcSpeedRange_41_46-Mh2AYeg",
         "rlcSpeedRange_46_60",
         "getRlcSpeedRange_46_60-Mh2AYeg",
         "rlcSpeedRange_6_11",
         "getRlcSpeedRange_6_11-Mh2AYeg",
         "vehicleVariant",
         "getVehicleVariant-w2LRezQ",
         "getWscEvents-amswpOA",
         "wscSpeed",
         "getWscSpeed-Mh2AYeg",
         "wscSpeedRange_0_6",
         "getWscSpeedRange_0_6-Mh2AYeg",
         "wscSpeedRange_11_16",
         "getWscSpeedRange_11_16-Mh2AYeg",
         "wscSpeedRange_16_21",
         "getWscSpeedRange_16_21-Mh2AYeg",
         "wscSpeedRange_21_26",
         "getWscSpeedRange_21_26-Mh2AYeg",
         "wscSpeedRange_26_31",
         "getWscSpeedRange_26_31-Mh2AYeg",
         "wscSpeedRange_31_36",
         "getWscSpeedRange_31_36-Mh2AYeg",
         "wscSpeedRange_36_41",
         "getWscSpeedRange_36_41-Mh2AYeg",
         "wscSpeedRange_41_46",
         "getWscSpeedRange_41_46-Mh2AYeg",
         "wscSpeedRange_46_60",
         "getWscSpeedRange_46_60-Mh2AYeg",
         "wscSpeedRange_6_11",
         "getWscSpeedRange_6_11-Mh2AYeg",
         "component1",
         "component1-pVg5ArA",
         "component2",
         "component2-TcUX1vc",
         "component3",
         "component3-amswpOA",
         "component4",
         "component4-amswpOA",
         "copy",
         "copy-iS9p6sc",
         "(I[B[S[S)Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2AbsSpeedCounter;",
         "equals",
         "",
         "other",
         "hashCode",
         "",
         "toString",
         "",
         "eds-domain-bes2"
   }
)
public final class Bes2AbsSpeedCounter {
   private final int freezeTime;
   @NotNull
   private final byte[] generals;
   @NotNull
   private final short[] wscEvents;
   @NotNull
   private final short[] rlcEvents;

   private Bes2AbsSpeedCounter(int freezeTime, byte[] generals, short[] wscEvents, short[] rlcEvents) {
      this.freezeTime = freezeTime;
      this.generals = generals;
      this.wscEvents = wscEvents;
      this.rlcEvents = rlcEvents;
      Preconditions.checkArgument(
         KotlinBruecke.UByteArray_getSize$impl(this.generals) == 4,
         "generals must have size, 4. Actual: %s",
         KotlinBruecke.UByteArray_getSize$impl(this.generals)
      );
      Preconditions.checkArgument(
         KotlinBruecke.UShortArray_getSize$impl(this.wscEvents) == 11,
         "wscEvents must have size, 11. Actual: %s",
         KotlinBruecke.UShortArray_getSize$impl(this.wscEvents)
      );
      Preconditions.checkArgument(
         KotlinBruecke.UShortArray_getSize$impl(this.rlcEvents) == 11,
         "rlcEvents must have size, 11. Actual: %s",
         KotlinBruecke.UShortArray_getSize$impl(this.rlcEvents)
      );
   }

   public final int getFreezeTime$pVg5ArA() {
      return this.freezeTime;
   }

   @NotNull
   public final byte[] getGenerals$TcUX1vc() {
      return this.generals;
   }

   @NotNull
   public final short[] getWscEvents$amswpOA() {
      return this.wscEvents;
   }

   @NotNull
   public final short[] getRlcEvents$amswpOA() {
      return this.rlcEvents;
   }

   public final byte getFeatureVersionMajor$w2LRezQ() {
      return KotlinBruecke.UByteArray_get$w2LRezQ(this.generals, 0);
   }

   public final byte getFeatureVersionMinor$w2LRezQ() {
      return KotlinBruecke.UByteArray_get$w2LRezQ(this.generals, 1);
   }

   public final byte getVehicleVariant$w2LRezQ() {
      return KotlinBruecke.UByteArray_get$w2LRezQ(this.generals, 2);
   }

   public final byte getDummyByte$w2LRezQ() {
      return KotlinBruecke.UByteArray_get$w2LRezQ(this.generals, 3);
   }

   public final short getWscSpeedRange_0_6$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 0);
   }

   public final short getWscSpeedRange_6_11$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 1);
   }

   public final short getWscSpeedRange_11_16$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 2);
   }

   public final short getWscSpeedRange_16_21$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 3);
   }

   public final short getWscSpeedRange_21_26$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 4);
   }

   public final short getWscSpeedRange_26_31$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 5);
   }

   public final short getWscSpeedRange_31_36$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 6);
   }

   public final short getWscSpeedRange_36_41$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 7);
   }

   public final short getWscSpeedRange_41_46$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 8);
   }

   public final short getWscSpeedRange_46_60$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 9);
   }

   public final short getWscSpeed$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 10);
   }

   public final short getRlcSpeedRange_0_6$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 0);
   }

   public final short getRlcSpeedRange_6_11$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 1);
   }

   public final short getRlcSpeedRange_11_16$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 2);
   }

   public final short getRlcSpeedRange_16_21$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 3);
   }

   public final short getRlcSpeedRange_21_26$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 4);
   }

   public final short getRlcSpeedRange_26_31$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 5);
   }

   public final short getRlcSpeedRange_31_36$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 6);
   }

   public final short getRlcSpeedRange_36_41$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 7);
   }

   public final short getRlcSpeedRange_41_46$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 8);
   }

   public final short getRlcSpeedRange_46_60$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 9);
   }

   public final short getRlcSpeed$Mh2AYeg() {
      return KotlinBruecke.UShortArray_get$Mh2AYeg(this.wscEvents, 10);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof Bes2AbsSpeedCounter)) {
         return false;
      } else if (this.freezeTime != ((Bes2AbsSpeedCounter)other).freezeTime) {
         return false;
      } else if (!KotlinBruecke.UArraysKt_contentEquals$kV0jMPg(this.generals, ((Bes2AbsSpeedCounter)other).generals)) {
         return false;
      } else {
         return !KotlinBruecke.UArraysKt_contentEquals$FGO6Aew(this.wscEvents, ((Bes2AbsSpeedCounter)other).wscEvents)
            ? false
            : KotlinBruecke.UArraysKt_contentEquals$FGO6Aew(this.rlcEvents, ((Bes2AbsSpeedCounter)other).rlcEvents);
      }
   }

   @Override
   public int hashCode() {
      int result = KotlinBruecke.UInt_hashCode$impl(this.freezeTime);
      result = 31 * result + KotlinBruecke.UByteArray_hashCode$impl(this.generals);
      result = 31 * result + KotlinBruecke.UShortArray_hashCode$impl(this.wscEvents);
      return 31 * result + KotlinBruecke.UShortArray_hashCode$impl(this.rlcEvents);
   }

   public final int component1$pVg5ArA() {
      return this.freezeTime;
   }

   @NotNull
   public final byte[] component2$TcUX1vc() {
      return this.generals;
   }

   @NotNull
   public final short[] component3$amswpOA() {
      return this.wscEvents;
   }

   @NotNull
   public final short[] component4$amswpOA() {
      return this.rlcEvents;
   }

   @NotNull
   public final Bes2AbsSpeedCounter copy$iS9p6sc(int freezeTime, @NotNull byte[] generals, @NotNull short[] wscEvents, @NotNull short[] rlcEvents) {
      Intrinsics.checkNotNullParameter(generals, "generals");
      Intrinsics.checkNotNullParameter(wscEvents, "wscEvents");
      Intrinsics.checkNotNullParameter(rlcEvents, "rlcEvents");
      return new Bes2AbsSpeedCounter(freezeTime, generals, wscEvents, rlcEvents, null);
   }

   public static Bes2AbsSpeedCounter copy$iS9p6sc$default(Bes2AbsSpeedCounter this$0, int freezeTime, byte[] generals, short[] wscEvents, short[] rlcEvents, int mask, Object marker) {
      if ((mask & 1) != 0) {
         freezeTime = this$0.freezeTime;
      }

      if ((mask & 2) != 0) {
         generals = this$0.generals;
      }

      if ((mask & 4) != 0) {
         wscEvents = this$0.wscEvents;
      }

      if ((mask & 8) != 0) {
         rlcEvents = this$0.rlcEvents;
      }

      return this$0.copy$iS9p6sc(freezeTime, generals, wscEvents, rlcEvents);
   }

   @NotNull
   @Override
   public String toString() {
      return "Bes2AbsSpeedCounter(freezeTime="
         + KotlinBruecke.UInt_toString$impl(this.freezeTime)
         + ", generals="
         + KotlinBruecke.UByteArray_toString$impl(this.generals)
         + ", wscEvents="
         + KotlinBruecke.UShortArray_toString$impl(this.wscEvents)
         + ", rlcEvents="
         + KotlinBruecke.UShortArray_toString$impl(this.rlcEvents)
         + ")";
   }

   public Bes2AbsSpeedCounter(int freezeTime, byte[] generals, short[] wscEvents, short[] rlcEvents, DefaultConstructorMarker $constructor_marker) {
      this(freezeTime, generals, wscEvents, rlcEvents);
   }
}
