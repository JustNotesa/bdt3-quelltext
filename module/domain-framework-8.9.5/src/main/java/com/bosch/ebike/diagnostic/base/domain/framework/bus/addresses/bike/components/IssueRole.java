package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.diagnostic.common.common.data.RoleType;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\n",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
         "",
         "(Ljava/lang/String;I)V",
         "toRoleType",
         "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
         "BOSCH",
         "OEM",
         "SP",
         "IBD",
         "Companion",
         "domain-framework"
   }
)
public enum IssueRole {
   BOSCH,
   OEM,
   SP,
   IBD;

   @NotNull
   public static final IssueRole.Companion Companion = new IssueRole.Companion(null);
   private static final IssueRole[] $VALUES = $values();

   @NotNull
   public final RoleType toRoleType() {
      if (this == SP) {
         return RoleType.SP;
      } else {
         return this != OEM && this != BOSCH ? RoleType.IBD : RoleType.OEM;
      }
   }

   private static final IssueRole[] $values() {
      return new IssueRole[]{BOSCH, OEM, SP, IBD};
   }

   @JvmStatic
   @NotNull
   public static final IssueRole fromRoleType(@Nullable RoleType roleType) {
      return Companion.fromRoleType(roleType);
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007\u00a8\u0006\u0007",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole$Companion;",
            "",
            "()V",
            "fromRoleType",
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/IssueRole;",
            "roleType",
            "Lcom/bosch/ebike/diagnostic/common/common/data/RoleType;",
            "domain-framework"
      }
   )
   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      @NotNull
      public final IssueRole fromRoleType(@Nullable RoleType roleType) {
         if (roleType == RoleType.SP) {
            return IssueRole.SP;
         } else {
            return (roleType != null ? roleType.isOem() : false) ? IssueRole.OEM : IssueRole.IBD;
         }
      }

      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}
