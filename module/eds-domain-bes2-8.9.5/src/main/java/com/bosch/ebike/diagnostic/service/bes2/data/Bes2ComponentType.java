package com.bosch.ebike.diagnostic.service.bes2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b-\b\u0086\u0001\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00000\u0001:\u00014B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0007\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3\u00a8\u00065",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
         "",
         "id",
         "",
         "(Ljava/lang/String;IB)V",
         "getId",
         "()B",
         "isBdu",
         "",
         "COMP_UNSPECIFIED",
         "COMP_BDU100",
         "COMP_BDU190",
         "COMP_BUI100",
         "COMP_BBP100",
         "COMP_BBP200",
         "COMP_BUI250",
         "COMP_BUI270",
         "COMP_BDU250",
         "COMP_BDU255",
         "COMP_BDU290",
         "COMP_BUI255",
         "COMP_BUI251",
         "COMP_BBP210",
         "COMP_BDU280",
         "COMP_BUI210",
         "COMP_BUI275",
         "COMP_BBP250",
         "COMP_BBA100",
         "COMP_BCS250",
         "COMP_BUI215",
         "COMP_BCT100",
         "COMP_BDU310",
         "COMP_BDU330",
         "COMP_BDU350",
         "COMP_BDU380",
         "COMP_BSE100",
         "COMP_BBP280",
         "COMP_BBP281",
         "COMP_BBP290",
         "COMP_BBP291",
         "COMP_BUI330",
         "COMP_BCB100",
         "COMP_BUI350",
         "COMP_CUI100",
         "COMP_CUI150",
         "COMP_CUI050",
         "COMP_BDU450",
         "COMP_BDU480",
         "COMP_BDU490",
         "COMP_BDU365",
         "COMP_BDU385",
         "COMP_BDU386",
         "Companion",
         "eds-domain-bes2"
   }
)
public enum Bes2ComponentType {
   COMP_UNSPECIFIED((byte)0),
   COMP_BDU100((byte)1),
   COMP_BDU190((byte)2),
   COMP_BUI100((byte)3),
   COMP_BBP100((byte)4),
   COMP_BBP200((byte)5),
   COMP_BUI250((byte)6),
   COMP_BUI270((byte)7),
   COMP_BDU250((byte)8),
   COMP_BDU255((byte)9),
   COMP_BDU290((byte)10),
   COMP_BUI255((byte)11),
   COMP_BUI251((byte)12),
   COMP_BBP210((byte)13),
   COMP_BDU280((byte)14),
   COMP_BUI210((byte)15),
   COMP_BUI275((byte)16),
   COMP_BBP250((byte)17),
   COMP_BBA100((byte)18),
   COMP_BCS250((byte)19),
   COMP_BUI215((byte)20),
   COMP_BCT100((byte)21),
   COMP_BDU310((byte)22),
   COMP_BDU330((byte)23),
   COMP_BDU350((byte)24),
   COMP_BDU380((byte)25),
   COMP_BSE100((byte)26),
   COMP_BBP280((byte)27),
   COMP_BBP281((byte)28),
   COMP_BBP290((byte)31),
   COMP_BBP291((byte)32),
   COMP_BUI330((byte)35),
   COMP_BCB100((byte)36),
   COMP_BUI350((byte)37),
   COMP_CUI100((byte)38),
   COMP_CUI150((byte)39),
   COMP_CUI050((byte)40),
   COMP_BDU450((byte)42),
   COMP_BDU480((byte)43),
   COMP_BDU490((byte)44),
   COMP_BDU365((byte)45),
   COMP_BDU385((byte)46),
   COMP_BDU386((byte)47);

   @NotNull
   public static final Bes2ComponentType.Companion Companion = new Bes2ComponentType.Companion(null);
   private final byte id;
   private static final Bes2ComponentType[] $VALUES = $values();

   Bes2ComponentType(byte id) {
      this.id = id;
   }

   public final byte getId() {
      return this.id;
   }

   public final boolean isBdu() {
      return KotlinBruecke.StringsKt_startsWith$default(this.name(), "COMP_BDU", false, 2, null);
   }

   private static final Bes2ComponentType[] $values() {
      return new Bes2ComponentType[]{
         COMP_UNSPECIFIED,
         COMP_BDU100,
         COMP_BDU190,
         COMP_BUI100,
         COMP_BBP100,
         COMP_BBP200,
         COMP_BUI250,
         COMP_BUI270,
         COMP_BDU250,
         COMP_BDU255,
         COMP_BDU290,
         COMP_BUI255,
         COMP_BUI251,
         COMP_BBP210,
         COMP_BDU280,
         COMP_BUI210,
         COMP_BUI275,
         COMP_BBP250,
         COMP_BBA100,
         COMP_BCS250,
         COMP_BUI215,
         COMP_BCT100,
         COMP_BDU310,
         COMP_BDU330,
         COMP_BDU350,
         COMP_BDU380,
         COMP_BSE100,
         COMP_BBP280,
         COMP_BBP281,
         COMP_BBP290,
         COMP_BBP291,
         COMP_BUI330,
         COMP_BCB100,
         COMP_BUI350,
         COMP_CUI100,
         COMP_CUI150,
         COMP_CUI050,
         COMP_BDU450,
         COMP_BDU480,
         COMP_BDU490,
         COMP_BDU365,
         COMP_BDU385,
         COMP_BDU386
      };
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0005\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType$Companion;",
            "",
            "()V",
            "fromId",
            "Lcom/bosch/ebike/diagnostic/service/bes2/data/Bes2ComponentType;",
            "id",
            "",
            "eds-domain-bes2"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Bes2ComponentType fromId(byte id) {
         Bes2ComponentType[] enumValues = Bes2ComponentType.values();
         int index = 0;

         for (int valuesLength = enumValues.length; index < valuesLength; index++) {
            Bes2ComponentType value = enumValues[index];
            if (value.getId() == id) {
               return value;
            }
         }

         return Bes2ComponentType.COMP_UNSPECIFIED;
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
