package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.components;

import com.bosch.ebike.bes3.messagebus.DiagnosticReturnValueEnumType.DiagnosticReturnValueEnum;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.bike.Diagnosable;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.messagebus.internal.Addressable;
import java.net.URI;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0016B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\b\u0010\u0015\u001a\u00020\rH\u0016R\u001b\u0010\u0006\u001a\u00020\u00078VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\rX\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0010\u001a\u00020\u00118VX\u0096\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0017",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Product;",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/Diagnosable;",
         "base",
         "Ljava/net/URI;",
         "(Ljava/net/URI;)V",
         "DataPoints",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
         "getDataPoints",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;",
         "DataPoints$delegate",
         "Lkotlin/Lazy;",
         "Identifier",
         "",
         "getIdentifier",
         "()Ljava/lang/String;",
         "Methods",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods;",
         "getMethods",
         "()Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods;",
         "Methods$delegate",
         "toString",
         "Errors",
         "domain-framework"
   }
)
public class Component extends Product implements Diagnosable {
   @NotNull
   private final String Identifier;
   @NotNull
   private final Lazy DataPoints$delegate;
   @NotNull
   private final Lazy Methods$delegate;

   public Component(@NotNull URI base) {
      super(base);
      Intrinsics.checkNotNullParameter(base, "base");
      this.Identifier = "";
      this.DataPoints$delegate = LazyKt.lazy(new Component.DataPoints$2(this));
      this.Methods$delegate = LazyKt.lazy(new Component.Methods$2(this));
   }

   @NotNull
   public String getIdentifier() {
      return this.Identifier;
   }

   @NotNull
   public ComponentDataPoints getDataPoints() {
      Lazy dataPointsDelegate = this.DataPoints$delegate;
      return (ComponentDataPoints)dataPointsDelegate.getValue();
   }

   @NotNull
   public ComponentMethods getMethods() {
      Lazy methodsDelegate = this.Methods$delegate;
      return (ComponentMethods)methodsDelegate.getValue();
   }

   @NotNull
   @Override
   public String toString() {
      CharSequence identifier = this.getIdentifier();
      CharSequence displayName;
      if (StringsKt.isBlank(identifier)) {
         displayName = this.getClass().getSimpleName().toString();
      } else {
         displayName = identifier;
      }

      return (String)displayName;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentDataPoints;", "invoke"}
   )
   static final class DataPoints$2 extends Lambda<ComponentDataPoints> implements Function0<ComponentDataPoints> {
      final Component this$0;

      DataPoints$2(Component $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ComponentDataPoints invoke() {
         return new ComponentDataPoints(this.this$0);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component$Errors;",
            "",
            "()V",
            "InformationManagerError",
            "TransformerReturnedNull",
            "domain-framework"
      }
   )
   public static final class Errors {
      @NotNull
      public static final Component.Errors INSTANCE = new Component.Errors();

      private Errors() {
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component$Errors$InformationManagerError;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "e",
               "Lcom/bosch/ebike/bes3/messagebus/DiagnosticReturnValueEnumType$DiagnosticReturnValueEnum;",
               "(Lcom/bosch/ebike/bes3/messagebus/DiagnosticReturnValueEnumType$DiagnosticReturnValueEnum;)V",
               "getE",
               "()Lcom/bosch/ebike/bes3/messagebus/DiagnosticReturnValueEnumType$DiagnosticReturnValueEnum;",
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
               "domain-framework"
         }
      )
      public static final class InformationManagerError extends ErrorResult {
         @NotNull
         private final DiagnosticReturnValueEnum e;

         public InformationManagerError(@NotNull DiagnosticReturnValueEnum e) {
            super();
            Intrinsics.checkNotNullParameter(e, "e");
            this.e = e;
         }

         @NotNull
         public final DiagnosticReturnValueEnum getE() {
            return this.e;
         }

         @NotNull
         public final DiagnosticReturnValueEnum component1() {
            return this.e;
         }

         @NotNull
         public final Component.Errors.InformationManagerError copy(@NotNull DiagnosticReturnValueEnum e) {
            Intrinsics.checkNotNullParameter(e, "e");
            return new Component.Errors.InformationManagerError(e);
         }

         public static Component.Errors.InformationManagerError copy$default(
            Component.Errors.InformationManagerError this$0, DiagnosticReturnValueEnum e, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               e = this$0.e;
            }

            return this$0.copy(e);
         }

         @NotNull
         @Override
         public String toString() {
            return "InformationManagerError(e=" + this.e + ")";
         }

         @Override
         public int hashCode() {
            return this.e.hashCode();
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else {
               return !(other instanceof Component.Errors.InformationManagerError otherInformationManagerError) ? false : this.e == otherInformationManagerError.e;
            }
         }
      }

      @Metadata(
         mv = {1, 7, 1},
         k = 1,
         xi = 48,
         d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015",
         d2 = {
               "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/Component$Errors$TransformerReturnedNull;",
               "Lcom/bosch/ebike/diagnostic/common/common/ErrorResult;",
               "dp",
               "Lcom/bosch/ebike/messagebus/internal/Addressable;",
               "value",
               "",
               "(Lcom/bosch/ebike/messagebus/internal/Addressable;Ljava/lang/Object;)V",
               "getDp",
               "()Lcom/bosch/ebike/messagebus/internal/Addressable;",
               "getValue",
               "()Ljava/lang/Object;",
               "component1",
               "component2",
               "copy",
               "equals",
               "",
               "other",
               "hashCode",
               "",
               "toString",
               "",
               "domain-framework"
         }
      )
      public static final class TransformerReturnedNull extends ErrorResult {
         @NotNull
         private final Addressable dp;
         @Nullable
         private final Object value;

         public TransformerReturnedNull(@NotNull Addressable dp, @Nullable Object value) {
            super();
            Intrinsics.checkNotNullParameter(dp, "dp");
            this.dp = dp;
            this.value = value;
         }

         @NotNull
         public final Addressable getDp() {
            return this.dp;
         }

         @Nullable
         public final Object getValue() {
            return this.value;
         }

         @NotNull
         public final Addressable component1() {
            return this.dp;
         }

         @Nullable
         public final Object component2() {
            return this.value;
         }

         @NotNull
         public final Component.Errors.TransformerReturnedNull copy(@NotNull Addressable dp, @Nullable Object value) {
            Intrinsics.checkNotNullParameter(dp, "dp");
            return new Component.Errors.TransformerReturnedNull(dp, value);
         }

         public static Component.Errors.TransformerReturnedNull copy$default(
            Component.Errors.TransformerReturnedNull this$0, Addressable dp, Object value, int mask, Object marker
         ) {
            if ((mask & 1) != 0) {
               dp = this$0.dp;
            }

            if ((mask & 2) != 0) {
               value = this$0.value;
            }

            return this$0.copy(dp, value);
         }

         @NotNull
         @Override
         public String toString() {
            return "TransformerReturnedNull(dp=" + this.dp + ", value=" + this.value + ")";
         }

         @Override
         public int hashCode() {
            int result = this.dp.hashCode();
            return result * 31 + (this.value == null ? 0 : this.value.hashCode());
         }

         @Override
         public boolean equals(@Nullable Object other) {
            if (this == other) {
               return true;
            } else if (!(other instanceof Component.Errors.TransformerReturnedNull otherTransformerReturnedNull)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.dp, otherTransformerReturnedNull.dp) ? false : Intrinsics.areEqual(this.value, otherTransformerReturnedNull.value);
            }
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\b\u0002",
      d2 = {"<anonymous>", "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/bike/components/ComponentMethods;", "invoke"}
   )
   static final class Methods$2 extends Lambda<ComponentMethods> implements Function0<ComponentMethods> {
      final Component this$0;

      Methods$2(Component $receiver) {
         super(0);
         this.this$0 = $receiver;
      }

      @NotNull
      public final ComponentMethods invoke() {
         return new ComponentMethods(this.this$0);
      }
   }
}
