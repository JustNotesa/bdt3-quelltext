package com.bosch.ebike.diagnostic.feature.permissions.api.data;

import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0011\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0004H\u0086\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016J\u0011\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000H\u0086\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0014",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
         "",
         "granted",
         "",
         "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permission;",
         "(Ljava/util/Set;)V",
         "getGranted",
         "()Ljava/util/Set;",
         "equals",
         "",
         "other",
         "get",
         "permission",
         "hashCode",
         "",
         "plus",
         "additionalPermissions",
         "toString",
         "",
         "Companion",
         "eds-domain-permissions"
   }
)
public final class Permissions {
   @NotNull
   public static final Permissions.Companion Companion = new Permissions.Companion(null);
   @NotNull
   private final Set<Permission> granted;
   @NotNull
   private static final Permissions NONE = new Permissions(SetsKt.emptySet());

   public Permissions(@NotNull Set<? extends Permission> granted) {
      super();
      Intrinsics.checkNotNullParameter(granted, "granted");
      this.granted = (Set)granted;
   }

   @NotNull
   public final Set<Permission> getGranted() {
      return this.granted;
   }

   public final boolean get(@NotNull Permission permission) {
      Intrinsics.checkNotNullParameter(permission, "permission");
      return this.granted.contains(permission);
   }

   @NotNull
   public final Permissions plus(@NotNull Permissions additionalPermissions) {
      Intrinsics.checkNotNullParameter(additionalPermissions, "additionalPermissions");
      return new Permissions(SetsKt.plus(this.granted, additionalPermissions.granted));
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else {
         return !(other instanceof Permissions) ? false : Intrinsics.areEqual(this.granted, ((Permissions)other).granted);
      }
   }

   @Override
   public int hashCode() {
      return this.granted.hashCode();
   }

   @NotNull
   @Override
   public String toString() {
      return "Permissions(granted=" + this.granted + ")";
   }

   public static final Permissions access$getNONE$cp() {
      return NONE;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions$Companion;",
            "",
            "()V",
            "NONE",
            "Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
            "getNONE",
            "()Lcom/bosch/ebike/diagnostic/feature/permissions/api/data/Permissions;",
            "eds-domain-permissions"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final Permissions getNONE() {
         return Permissions.access$getNONE$cp();
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
