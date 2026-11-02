package com.bosch.ebike.diagnostic.communication.servicecaseSP.client.invokerPackage.infrastructure;

import com.squareup.moshi.Moshi;
import com.squareup.moshi.Moshi.Builder;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R!\u0010\u0003\u001a\u00020\u00048FX\u0087\u0084\u0002\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u000f",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/servicecaseSP/client/invokerPackage/infrastructure/Serializer;",
         "",
         "()V",
         "moshi",
         "Lcom/squareup/moshi/Moshi;",
         "getMoshi$annotations",
         "getMoshi",
         "()Lcom/squareup/moshi/Moshi;",
         "moshi$delegate",
         "Lkotlin/Lazy;",
         "moshiBuilder",
         "Lcom/squareup/moshi/Moshi$Builder;",
         "getMoshiBuilder$annotations",
         "getMoshiBuilder",
         "()Lcom/squareup/moshi/Moshi$Builder;",
         "bdp-service-case-SP-client"
   }
)
public final class Serializer {
   @NotNull
   public static final Serializer INSTANCE = new Serializer();
   @NotNull
   private static final Builder moshiBuilder;
   @NotNull
   private static final Lazy moshi$delegate = LazyKt.lazy(Serializer.moshi$2.INSTANCE);

   private Serializer() {
   }

   @NotNull
   public static final Builder getMoshiBuilder() {
      return moshiBuilder;
   }

   /** @deprecated */
   @JvmStatic
   public static void getMoshiBuilder$annotations() {
   }

   @NotNull
   public static final Moshi getMoshi() {
      Lazy moshiDelegate = moshi$delegate;
      Object moshiValue = moshiDelegate.getValue();
      Intrinsics.checkNotNullExpressionValue(moshiValue, "<get-moshi>(...)");
      return (Moshi)moshiValue;
   }

   /** @deprecated */
   @JvmStatic
   public static void getMoshi$annotations() {
   }

   static {
      Builder builder = new Builder()
         .add(new OffsetDateTimeAdapter())
         .add(new LocalDateTimeAdapter())
         .add(new LocalDateAdapter())
         .add(new UUIDAdapter())
         .add(new ByteArrayAdapter())
         .add(new URIAdapter())
         .add(new KotlinJsonAdapterFactory())
         .add(new BigDecimalAdapter())
         .add(new BigIntegerAdapter());
      Intrinsics.checkNotNullExpressionValue(builder, "Builder()\n        .add(O\u2026.add(BigIntegerAdapter())");
      moshiBuilder = builder;
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 3,
      xi = 48,
      d1 = "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0003",
      d2 = {"<anonymous>", "Lcom/squareup/moshi/Moshi;", "kotlin.jvm.PlatformType", "invoke"}
   )
   static final class moshi$2 extends Lambda<Moshi> implements Function0<Moshi> {
      public static final Serializer.moshi$2 INSTANCE = new Serializer.moshi$2();

      moshi$2() {
         super(0);
      }

      public final Moshi invoke() {
         return Serializer.getMoshiBuilder().build();
      }
   }
}
