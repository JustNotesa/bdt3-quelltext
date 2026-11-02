package com.bosch.ebike.diagnostic.service.bes3.bikesession;

import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fB\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0006\u0010\u0014\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0012J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0012\u0010\t\u001a\u00020\nX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\u000eX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0002 !\u00a8\u0006\"",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession;",
         "",
         "()V",
         "bikeId",
         "Ljava/util/UUID;",
         "getBikeId",
         "()Ljava/util/UUID;",
         "sessionId",
         "getSessionId",
         "state",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
         "getState",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
         "subState",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$SubState;",
         "getSubState",
         "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$SubState;",
         "equals",
         "",
         "other",
         "hasIdConflict",
         "isRelevantBikeConnected",
         "toString",
         "",
         "Active",
         "BikeIdChanged",
         "Closed",
         "Closing",
         "OpenBikeSession",
         "Passive",
         "State",
         "SubState",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed;",
         "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$OpenBikeSession;",
         "eds-domain-bes3"
   }
)
public abstract sealed class BikeSession permits BikeSession.Closed, BikeSession.OpenBikeSession {
   private BikeSession() {
   }

   @Nullable
   public abstract UUID getSessionId();

   @Nullable
   public abstract UUID getBikeId();

   @NotNull
   public abstract BikeSession.State getState();

   @NotNull
   public abstract BikeSession.SubState getSubState();

   public final boolean isRelevantBikeConnected() {
      return this.getState() == BikeSession.State.ACTIVE || Intrinsics.areEqual(this.getSubState(), BikeSession.Closed.SubState.InitialIdConflict.INSTANCE);
   }

   public final boolean hasIdConflict() {
      return Intrinsics.areEqual(this.getSubState(), BikeSession.Closed.SubState.InitialIdConflict.INSTANCE)
         || Intrinsics.areEqual(this.getSubState(), BikeSession.Active.SubState.ConflictingBrc.INSTANCE)
         || Intrinsics.areEqual(this.getSubState(), BikeSession.Active.SubState.ConflictingBdu.INSTANCE);
   }

   @NotNull
   @Override
   public String toString() {
      String bikeIdStr = this instanceof BikeSession.BikeIdChanged
         ? ((BikeSession.BikeIdChanged)this).getOldBikeId() + " -> " + ((BikeSession.BikeIdChanged)this).getBikeId()
         : String.valueOf(this.getBikeId());
      return this.getClass().getSimpleName()
         + "."
         + this.getSubState().getClass().getSimpleName()
         + " (session ID: "
         + this.getSessionId()
         + ", bike ID: "
         + bikeIdStr
         + ")";
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof BikeSession)
            ? false
            : Objects.equals(this.getSessionId(), ((BikeSession)other).getSessionId())
               && Objects.equals(this.getBikeId(), ((BikeSession)other).getBikeId())
               && Objects.equals(this.getState(), ((BikeSession)other).getState())
               && Objects.equals(this.getSubState(), ((BikeSession)other).getSubState());
      }
   }

   public BikeSession(DefaultConstructorMarker $constructor_marker) {
      this();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$OpenBikeSession;",
            "sessionId",
            "Ljava/util/UUID;",
            "bikeId",
            "subState",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState;",
            "(Ljava/util/UUID;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState;)V",
            "state",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getSubState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState;",
            "SubState",
            "eds-domain-bes3"
      }
   )
   public static final class Active extends BikeSession.OpenBikeSession {
      @NotNull
      private final BikeSession.Active.SubState subState;

      public Active(@NotNull UUID sessionId, @NotNull UUID bikeId, @NotNull BikeSession.Active.SubState subState) {
         super(sessionId, bikeId, null);
         Intrinsics.checkNotNullParameter(sessionId, "sessionId");
         Intrinsics.checkNotNullParameter(bikeId, "bikeId");
         Intrinsics.checkNotNullParameter(subState, "subState");
         this.subState = subState;
      }

      @NotNull
      public BikeSession.Active.SubState getSubState() {
         return this.subState;
      }

      @NotNull
      @Override
      public BikeSession.State getState() {
         return BikeSession.State.ACTIVE;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$SubState;",
               "()V",
               "ConflictingBdu",
               "ConflictingBrc",
               "NoIdConflict",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState$ConflictingBdu;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState$ConflictingBrc;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState$NoIdConflict;",
               "eds-domain-bes3"
         }
      )
      public abstract static sealed class SubState
         implements BikeSession.SubState
         permits BikeSession.Active.SubState.ConflictingBdu,
         BikeSession.Active.SubState.ConflictingBrc,
         BikeSession.Active.SubState.NoIdConflict {
         private SubState() {
         }

         public SubState(DefaultConstructorMarker $constructor_marker) {
            this();
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState$ConflictingBdu;",
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState;",
                  "()V",
                  "eds-domain-bes3"
            }
         )
         public static final class ConflictingBdu extends BikeSession.Active.SubState {
            @NotNull
            public static final BikeSession.Active.SubState.ConflictingBdu INSTANCE = new BikeSession.Active.SubState.ConflictingBdu();

            private ConflictingBdu() {
               super(null);
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState$ConflictingBrc;",
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState;",
                  "()V",
                  "eds-domain-bes3"
            }
         )
         public static final class ConflictingBrc extends BikeSession.Active.SubState {
            @NotNull
            public static final BikeSession.Active.SubState.ConflictingBrc INSTANCE = new BikeSession.Active.SubState.ConflictingBrc();

            private ConflictingBrc() {
               super(null);
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState$NoIdConflict;",
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active$SubState;",
                  "()V",
                  "eds-domain-bes3"
            }
         )
         public static final class NoIdConflict extends BikeSession.Active.SubState {
            @NotNull
            public static final BikeSession.Active.SubState.NoIdConflict INSTANCE = new BikeSession.Active.SubState.NoIdConflict();

            private NoIdConflict() {
               super(null);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0011B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0012",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$OpenBikeSession;",
            "sessionId",
            "Ljava/util/UUID;",
            "oldBikeId",
            "newBikeId",
            "subState",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged$SubState;",
            "(Ljava/util/UUID;Ljava/util/UUID;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged$SubState;)V",
            "getOldBikeId",
            "()Ljava/util/UUID;",
            "state",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getSubState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged$SubState;",
            "SubState",
            "eds-domain-bes3"
      }
   )
   public static final class BikeIdChanged extends BikeSession.OpenBikeSession {
      @NotNull
      private final UUID oldBikeId;
      @NotNull
      private final BikeSession.BikeIdChanged.SubState subState;

      public BikeIdChanged(@NotNull UUID sessionId, @NotNull UUID oldBikeId, @NotNull UUID newBikeId, @NotNull BikeSession.BikeIdChanged.SubState subState) {
         super(sessionId, newBikeId, null);
         Intrinsics.checkNotNullParameter(sessionId, "sessionId");
         Intrinsics.checkNotNullParameter(oldBikeId, "oldBikeId");
         Intrinsics.checkNotNullParameter(newBikeId, "newBikeId");
         Intrinsics.checkNotNullParameter(subState, "subState");
         this.oldBikeId = oldBikeId;
         this.subState = subState;
      }

      @NotNull
      public final UUID getOldBikeId() {
         return this.oldBikeId;
      }

      @NotNull
      public BikeSession.BikeIdChanged.SubState getSubState() {
         return this.subState;
      }

      @NotNull
      @Override
      public BikeSession.State getState() {
         return BikeSession.State.BIKE_ID_CHANGED;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged$SubState;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$SubState;",
               "()V",
               "BikeIdChanged",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged$SubState$BikeIdChanged;",
               "eds-domain-bes3"
         }
      )
      public abstract static sealed class SubState implements BikeSession.SubState permits BikeSession$BikeIdChanged$SubState$BikeIdChanged {
         private SubState() {
         }

         public SubState(DefaultConstructorMarker $constructor_marker) {
            this();
         }

         /* Die @Metadata-Annotation des Kotlin-Objekts "object BikeIdChanged" steht jetzt in
            BikeSession$BikeIdChanged$SubState$BikeIdChanged.java.
         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged$SubState$BikeIdChanged;",
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged$SubState;",
                  "()V",
                  "eds-domain-bes3"
            }
         )
         */
         // Das Kotlin-Objekt "object BikeIdChanged" steht im Original als
         // "BikeSession$BikeIdChanged$SubState$BikeIdChanged" in SubState. Java verbietet eine
         // verschachtelte Klasse mit demselben einfachen Namen wie eine umgebende Klasse
         // ("class BikeIdChanged is already defined in class BikeSession"); die Klasse liegt
         // deshalb als eigene Datei BikeSession$BikeIdChanged$SubState$BikeIdChanged.java.
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001c",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession;",
            "subState",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState;",
            "(Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState;)V",
            "bikeId",
            "Ljava/util/UUID;",
            "getBikeId",
            "()Ljava/util/UUID;",
            "sessionId",
            "getSessionId",
            "state",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getSubState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState;",
            "component1",
            "copy",
            "equals",
            "",
            "other",
            "",
            "hashCode",
            "",
            "toString",
            "",
            "SubState",
            "eds-domain-bes3"
      }
   )
   public static final class Closed extends BikeSession {
      @NotNull
      private final BikeSession.Closed.SubState subState;

      public Closed(@NotNull BikeSession.Closed.SubState subState) {
         super(null);
         Intrinsics.checkNotNullParameter(subState, "subState");
         this.subState = subState;
      }

      @NotNull
      public BikeSession.Closed.SubState getSubState() {
         return this.subState;
      }

      @Nullable
      @Override
      public UUID getSessionId() {
         return null;
      }

      @Nullable
      @Override
      public UUID getBikeId() {
         return null;
      }

      @NotNull
      @Override
      public BikeSession.State getState() {
         return BikeSession.State.CLOSED;
      }

      @NotNull
      public final BikeSession.Closed.SubState component1() {
         return this.getSubState();
      }

      @NotNull
      public final BikeSession.Closed copy(@NotNull BikeSession.Closed.SubState subState) {
         Intrinsics.checkNotNullParameter(subState, "subState");
         return new BikeSession.Closed(subState);
      }

      public static BikeSession.Closed copy$default(BikeSession.Closed this$0, BikeSession.Closed.SubState subState, int mask, Object marker) {
         if ((mask & 1) != 0) {
            subState = this$0.getSubState();
         }

         return this$0.copy(subState);
      }

      @NotNull
      @Override
      public String toString() {
         return "Closed(subState=" + this.getSubState() + ")";
      }

      @Override
      public int hashCode() {
         return this.getSubState().hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else {
            return !(other instanceof BikeSession.Closed otherClosed) ? false : Intrinsics.areEqual(this.getSubState(), otherClosed.getSubState());
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b\u00a8\u0006\t",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$SubState;",
               "()V",
               "Closed",
               "InitialIdConflict",
               "WaitingForBike",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState$Closed;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState$InitialIdConflict;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState$WaitingForBike;",
               "eds-domain-bes3"
         }
      )
      public abstract static sealed class SubState
         implements BikeSession.SubState
         permits BikeSession$Closed$SubState$Closed,
         BikeSession.Closed.SubState.InitialIdConflict,
         BikeSession.Closed.SubState.WaitingForBike {
         private SubState() {
         }

         public SubState(DefaultConstructorMarker $constructor_marker) {
            this();
         }

         /* Die @Metadata-Annotation des Kotlin-Objekts "object Closed" steht jetzt in
            BikeSession$Closed$SubState$Closed.java.
         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
            }
         )
         */
         // Das Kotlin-Objekt "object Closed" steht im Original als
         // "BikeSession$Closed$SubState$Closed" in SubState. Java verbietet eine verschachtelte
         // Klasse mit demselben einfachen Namen wie eine umgebende Klasse ("class Closed is
         // already defined in class BikeSession"); die Klasse liegt deshalb als eigene Datei
         // BikeSession$Closed$SubState$Closed.java.

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState$InitialIdConflict;",
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState;",
                  "()V",
                  "eds-domain-bes3"
            }
         )
         public static final class InitialIdConflict extends BikeSession.Closed.SubState {
            @NotNull
            public static final BikeSession.Closed.SubState.InitialIdConflict INSTANCE = new BikeSession.Closed.SubState.InitialIdConflict();

            private InitialIdConflict() {
               super(null);
            }
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState$WaitingForBike;",
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closed$SubState;",
                  "()V",
                  "eds-domain-bes3"
            }
         )
         public static final class WaitingForBike extends BikeSession.Closed.SubState {
            @NotNull
            public static final BikeSession.Closed.SubState.WaitingForBike INSTANCE = new BikeSession.Closed.SubState.WaitingForBike();

            private WaitingForBike() {
               super(null);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$OpenBikeSession;",
            "sessionId",
            "Ljava/util/UUID;",
            "bikeId",
            "subState",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing$SubState;",
            "(Ljava/util/UUID;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing$SubState;)V",
            "state",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getSubState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing$SubState;",
            "SubState",
            "eds-domain-bes3"
      }
   )
   public static final class Closing extends BikeSession.OpenBikeSession {
      @NotNull
      private final BikeSession.Closing.SubState subState;

      public Closing(@NotNull UUID sessionId, @NotNull UUID bikeId, @NotNull BikeSession.Closing.SubState subState) {
         super(sessionId, bikeId, null);
         Intrinsics.checkNotNullParameter(sessionId, "sessionId");
         Intrinsics.checkNotNullParameter(bikeId, "bikeId");
         Intrinsics.checkNotNullParameter(subState, "subState");
         this.subState = subState;
      }

      @NotNull
      public BikeSession.Closing.SubState getSubState() {
         return this.subState;
      }

      @NotNull
      @Override
      public BikeSession.State getState() {
         return BikeSession.State.CLOSING;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing$SubState;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$SubState;",
               "()V",
               "Closing",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing$SubState$Closing;",
               "eds-domain-bes3"
         }
      )
      public abstract static sealed class SubState implements BikeSession.SubState permits BikeSession$Closing$SubState$Closing {
         private SubState() {
         }

         public SubState(DefaultConstructorMarker $constructor_marker) {
            this();
         }

         /* Die @Metadata-Annotation des Kotlin-Objekts "object Closing" steht jetzt in
            BikeSession$Closing$SubState$Closing.java.
         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing$SubState$Closing;",
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing$SubState;",
                  "()V",
                  "eds-domain-bes3"
            }
         )
         */
         // Das Kotlin-Objekt "object Closing" steht im Original als
         // "BikeSession$Closing$SubState$Closing" in SubState. Java verbietet eine verschachtelte
         // Klasse mit demselben einfachen Namen wie eine umgebende Klasse ("class Closing is
         // already defined in class BikeSession"); die Klasse liegt deshalb als eigene Datei
         // BikeSession$Closing$SubState$Closing.java (Top-Level-Klasse mit Originalnamen).
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001B\u0017\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u0082\u0001\u0004\t\n\u000b\f\u00a8\u0006\r",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$OpenBikeSession;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession;",
            "sessionId",
            "Ljava/util/UUID;",
            "bikeId",
            "(Ljava/util/UUID;Ljava/util/UUID;)V",
            "getBikeId",
            "()Ljava/util/UUID;",
            "getSessionId",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Active;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$BikeIdChanged;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Closing;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive;",
            "eds-domain-bes3"
      }
   )
   public abstract static sealed class OpenBikeSession
      extends BikeSession
      permits BikeSession.Active,
      BikeSession.BikeIdChanged,
      BikeSession.Closing,
      BikeSession.Passive {
      @NotNull
      private final UUID sessionId;
      @NotNull
      private final UUID bikeId;

      private OpenBikeSession(UUID sessionId, UUID bikeId) {
         super(null);
         this.sessionId = sessionId;
         this.bikeId = bikeId;
      }

      @NotNull
      @Override
      public UUID getSessionId() {
         return this.sessionId;
      }

      @NotNull
      @Override
      public UUID getBikeId() {
         return this.bikeId;
      }

      public OpenBikeSession(UUID sessionId, UUID bikeId, DefaultConstructorMarker $constructor_marker) {
         this(sessionId, bikeId);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000eB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000f",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive;",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$OpenBikeSession;",
            "sessionId",
            "Ljava/util/UUID;",
            "bikeId",
            "subState",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive$SubState;",
            "(Ljava/util/UUID;Ljava/util/UUID;Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive$SubState;)V",
            "state",
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "getSubState",
            "()Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive$SubState;",
            "SubState",
            "eds-domain-bes3"
      }
   )
   public static final class Passive extends BikeSession.OpenBikeSession {
      @NotNull
      private final BikeSession.Passive.SubState subState;

      public Passive(@NotNull UUID sessionId, @NotNull UUID bikeId, @NotNull BikeSession.Passive.SubState subState) {
         super(sessionId, bikeId, null);
         Intrinsics.checkNotNullParameter(sessionId, "sessionId");
         Intrinsics.checkNotNullParameter(bikeId, "bikeId");
         Intrinsics.checkNotNullParameter(subState, "subState");
         this.subState = subState;
      }

      @NotNull
      public BikeSession.Passive.SubState getSubState() {
         return this.subState;
      }

      @NotNull
      @Override
      public BikeSession.State getState() {
         return BikeSession.State.PASSIVE;
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive$SubState;",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$SubState;",
               "()V",
               "Disconnected",
               "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive$SubState$Disconnected;",
               "eds-domain-bes3"
         }
      )
      public abstract static sealed class SubState implements BikeSession.SubState permits BikeSession.Passive.SubState.Disconnected {
         private SubState() {
         }

         public SubState(DefaultConstructorMarker $constructor_marker) {
            this();
         }

         @Metadata(
            mv = {1, 7, 1},
            k = 1,
            xi = 48,
            d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003",
            d2 = {
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive$SubState$Disconnected;",
                  "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$Passive$SubState;",
                  "()V",
                  "eds-domain-bes3"
            }
         )
         public static final class Disconnected extends BikeSession.Passive.SubState {
            @NotNull
            public static final BikeSession.Passive.SubState.Disconnected INSTANCE = new BikeSession.Passive.SubState.Disconnected();

            private Disconnected() {
               super(null);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007\u00a8\u0006\b",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$State;",
            "",
            "(Ljava/lang/String;I)V",
            "CLOSED",
            "ACTIVE",
            "PASSIVE",
            "BIKE_ID_CHANGED",
            "CLOSING",
            "eds-domain-bes3"
      }
   )
   public enum State {
      CLOSED,
      ACTIVE,
      PASSIVE,
      BIKE_ID_CHANGED,
      CLOSING;

      private static final BikeSession.State[] $VALUES = $values();

      private static final BikeSession.State[] $values() {
         return new BikeSession.State[]{CLOSED, ACTIVE, PASSIVE, BIKE_ID_CHANGED, CLOSING};
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001\u00a8\u0006\u0002",
      d2 = {"Lcom/bosch/ebike/diagnostic/service/bes3/bikesession/BikeSession$SubState;", "", "eds-domain-bes3"}
   )
   public interface SubState {
   }
}
