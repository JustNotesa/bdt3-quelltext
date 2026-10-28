package com.bosch.ebike.diagnostic.service.bes3.bikesession;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/**
 * Kotlin-Objekt "object Closed" aus BikeSession.Closed.SubState.
 *
 * Im Original (BikeSession.kt) ist das eine verschachtelte Klasse
 * "BikeSession$Closed$SubState$Closed" (InnerClasses-Attribut: outer=BikeSession$Closed$SubState,
 * inner=Closed). Java verbietet eine verschachtelte Klasse mit demselben einfachen Namen wie
 * eine umgebende Klasse ("class Closed is already defined in class BikeSession"), deshalb steht
 * die Klasse hier als Top-Level-Klasse mit dem Originalnamen - der erzeugte Bytecode-Name bleibt
 * exakt "BikeSession$Closed$SubState$Closed".
 */
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0018\u0002\u0000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002\u0008\u0002\u0008\u0006\u0003",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState$Closed;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState;",
         "()V",
         "eds-domain-bes3"
   }
)
public final class BikeSession$Closed$SubState$Closed extends BikeSession.Closed.SubState {
   @NotNull
   public static final BikeSession$Closed$SubState$Closed INSTANCE = new BikeSession$Closed$SubState$Closed();

   private BikeSession$Closed$SubState$Closed() {
      super((DefaultConstructorMarker)null);
   }
}
