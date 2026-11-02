package com.bosch.ebike.diagnostic.adapter.bes2.bike.gateway.uds;

import com.fasterxml.jackson.core.type.TypeReference;
import java.util.Arrays;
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
   d1 = "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u000b2\u00020\u0001:\b\n\u000b\f\r\u000e\u000f\u0010\u0011R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u00a8\u0006\u0019",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
         "",
         "bes2ComponentAddresses",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "getBes2ComponentAddresses",
         "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
         "name",
         "",
         "getName",
         "()Ljava/lang/String;",
         "CallableDp",
         "Companion",
         "ICallable",
         "IReadable",
         "IWritable",
         "ReadableDp",
         "ReadableWritableDp",
         "WritableDp",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
         "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$WritableDp;",
         "eds-adapter-bes2"
   }
)
public sealed interface Bes2UdsDataPoint
   permits Bes2UdsDataPoint.CallableDp,
   Bes2UdsDataPoint.ICallable,
   Bes2UdsDataPoint.IReadable,
   Bes2UdsDataPoint.IWritable,
   Bes2UdsDataPoint.ReadableDp,
   Bes2UdsDataPoint.ReadableWritableDp,
   Bes2UdsDataPoint.WritableDp {
   @NotNull
   Bes2UdsDataPoint.Companion Companion = Bes2UdsDataPoint.Companion.$$INSTANCE;

   @NotNull
   String getName();

   @NotNull
   Bes2ComponentAddresses getBes2ComponentAddresses();

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u0005B_\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\u0002\u0010\u0014J\t\u0010#\u001a\u00020\u0007H\u00c6\u0003J\t\u0010$\u001a\u00020\tH\u00c6\u0003J\t\u0010%\u001a\u00020\u000bH\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u00c6\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u00c6\u0003J\u000f\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010\rH\u00c6\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fH\u00c6\u0003J\t\u0010*\u001a\u00020\u0013H\u00c6\u0003J}\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0013H\u00c6\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010/\u001a\u00020\u0013H\u00d6\u0001J\t\u00100\u001a\u00020\u0007H\u00d6\u0001R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001a\u00a8\u00061",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "A",
            "",
            "R",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;",
            "name",
            "",
            "bes2ComponentAddresses",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "address",
            "",
            "argTypeEnum",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "argType",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "retTypeEnum",
            "retType",
            "responseHeaderSize",
            "",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;[BLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Lcom/fasterxml/jackson/core/type/TypeReference;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Lcom/fasterxml/jackson/core/type/TypeReference;I)V",
            "getAddress",
            "()[B",
            "getArgType",
            "()Lcom/fasterxml/jackson/core/type/TypeReference;",
            "getArgTypeEnum",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "getBes2ComponentAddresses",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "getName",
            "()Ljava/lang/String;",
            "getResponseHeaderSize",
            "()I",
            "getRetType",
            "getRetTypeEnum",
            "component1",
            "component2",
            "component3",
            "component4",
            "component5",
            "component6",
            "component7",
            "component8",
            "copy",
            "equals",
            "",
            "other",
            "hashCode",
            "toString",
            "eds-adapter-bes2"
      }
   )
   final class CallableDp<A, R> implements Bes2UdsDataPoint, Bes2UdsDataPoint.ICallable<A, R> {
      @NotNull
      private final String name;
      @NotNull
      private final Bes2ComponentAddresses bes2ComponentAddresses;
      @NotNull
      private final byte[] address;
      @NotNull
      private final Bes2UdsDataType<A> argTypeEnum;
      @NotNull
      private final TypeReference<A> argType;
      @NotNull
      private final Bes2UdsDataType<R> retTypeEnum;
      @NotNull
      private final TypeReference<R> retType;
      private final int responseHeaderSize;

      public CallableDp(
         @NotNull String name,
         @NotNull Bes2ComponentAddresses bes2ComponentAddresses,
         @NotNull byte[] address,
         @NotNull Bes2UdsDataType<A> argTypeEnum,
         @NotNull TypeReference<A> argType,
         @NotNull Bes2UdsDataType<R> retTypeEnum,
         @NotNull TypeReference<R> retType,
         int responseHeaderSize
      ) {
         super();
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(bes2ComponentAddresses, "bes2ComponentAddresses");
         Intrinsics.checkNotNullParameter(address, "address");
         Intrinsics.checkNotNullParameter(argTypeEnum, "argTypeEnum");
         Intrinsics.checkNotNullParameter(argType, "argType");
         Intrinsics.checkNotNullParameter(retTypeEnum, "retTypeEnum");
         Intrinsics.checkNotNullParameter(retType, "retType");
         this.name = name;
         this.bes2ComponentAddresses = bes2ComponentAddresses;
         this.address = address;
         this.argTypeEnum = argTypeEnum;
         this.argType = argType;
         this.retTypeEnum = retTypeEnum;
         this.retType = retType;
         this.responseHeaderSize = responseHeaderSize;
      }

      public CallableDp(
         String name,
         Bes2ComponentAddresses bes2ComponentAddresses,
         byte[] address,
         Bes2UdsDataType argTypeEnum,
         TypeReference argType,
         Bes2UdsDataType retTypeEnum,
         TypeReference retType,
         int responseHeaderSize,
         int mask,
         DefaultConstructorMarker marker
      ) {
         this(name, bes2ComponentAddresses, address, argTypeEnum, argType, retTypeEnum, retType, (mask & 128) != 0 ? 1 : responseHeaderSize);
      }

      @NotNull
      @Override
      public String getName() {
         return this.name;
      }

      @NotNull
      @Override
      public Bes2ComponentAddresses getBes2ComponentAddresses() {
         return this.bes2ComponentAddresses;
      }

      @NotNull
      @Override
      public byte[] getAddress() {
         return this.address;
      }

      @NotNull
      @Override
      public Bes2UdsDataType<A> getArgTypeEnum() {
         return this.argTypeEnum;
      }

      @NotNull
      @Override
      public TypeReference<A> getArgType() {
         return this.argType;
      }

      @NotNull
      @Override
      public Bes2UdsDataType<R> getRetTypeEnum() {
         return this.retTypeEnum;
      }

      @NotNull
      @Override
      public TypeReference<R> getRetType() {
         return this.retType;
      }

      @Override
      public int getResponseHeaderSize() {
         return this.responseHeaderSize;
      }

      @NotNull
      public final String component1() {
         return this.getName();
      }

      @NotNull
      public final Bes2ComponentAddresses component2() {
         return this.getBes2ComponentAddresses();
      }

      @NotNull
      public final byte[] component3() {
         return this.getAddress();
      }

      @NotNull
      public final Bes2UdsDataType<A> component4() {
         return this.getArgTypeEnum();
      }

      @NotNull
      public final TypeReference<A> component5() {
         return this.getArgType();
      }

      @NotNull
      public final Bes2UdsDataType<R> component6() {
         return this.getRetTypeEnum();
      }

      @NotNull
      public final TypeReference<R> component7() {
         return this.getRetType();
      }

      public final int component8() {
         return this.getResponseHeaderSize();
      }

      @NotNull
      public final Bes2UdsDataPoint.CallableDp<A, R> copy(
         @NotNull String name,
         @NotNull Bes2ComponentAddresses bes2ComponentAddresses,
         @NotNull byte[] address,
         @NotNull Bes2UdsDataType<A> argTypeEnum,
         @NotNull TypeReference<A> argType,
         @NotNull Bes2UdsDataType<R> retTypeEnum,
         @NotNull TypeReference<R> retType,
         int responseHeaderSize
      ) {
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(bes2ComponentAddresses, "bes2ComponentAddresses");
         Intrinsics.checkNotNullParameter(address, "address");
         Intrinsics.checkNotNullParameter(argTypeEnum, "argTypeEnum");
         Intrinsics.checkNotNullParameter(argType, "argType");
         Intrinsics.checkNotNullParameter(retTypeEnum, "retTypeEnum");
         Intrinsics.checkNotNullParameter(retType, "retType");
         return new Bes2UdsDataPoint.CallableDp<>(name, bes2ComponentAddresses, address, argTypeEnum, argType, retTypeEnum, retType, responseHeaderSize);
      }

      public static Bes2UdsDataPoint.CallableDp copy$default(
         Bes2UdsDataPoint.CallableDp this$0,
         String name,
         Bes2ComponentAddresses bes2ComponentAddresses,
         byte[] address,
         Bes2UdsDataType argTypeEnum,
         TypeReference argType,
         Bes2UdsDataType retTypeEnum,
         TypeReference retType,
         int responseHeaderSize,
         int mask,
         Object marker
      ) {
         if ((mask & 1) != 0) {
            name = this$0.getName();
         }

         if ((mask & 2) != 0) {
            bes2ComponentAddresses = this$0.getBes2ComponentAddresses();
         }

         if ((mask & 4) != 0) {
            address = this$0.getAddress();
         }

         if ((mask & 8) != 0) {
            argTypeEnum = this$0.getArgTypeEnum();
         }

         if ((mask & 16) != 0) {
            argType = this$0.getArgType();
         }

         if ((mask & 32) != 0) {
            retTypeEnum = this$0.getRetTypeEnum();
         }

         if ((mask & 64) != 0) {
            retType = this$0.getRetType();
         }

         if ((mask & 128) != 0) {
            responseHeaderSize = this$0.getResponseHeaderSize();
         }

         return this$0.copy(name, bes2ComponentAddresses, address, argTypeEnum, argType, retTypeEnum, retType, responseHeaderSize);
      }

      @NotNull
      @Override
      public String toString() {
         return "CallableDp(name="
            + this.getName()
            + ", bes2ComponentAddresses="
            + this.getBes2ComponentAddresses()
            + ", address="
            + Arrays.toString(this.getAddress())
            + ", argTypeEnum="
            + this.getArgTypeEnum()
            + ", argType="
            + this.getArgType()
            + ", retTypeEnum="
            + this.getRetTypeEnum()
            + ", retType="
            + this.getRetType()
            + ", responseHeaderSize="
            + this.getResponseHeaderSize()
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getName().hashCode();
         result = result * 31 + this.getBes2ComponentAddresses().hashCode();
         result = result * 31 + Arrays.hashCode(this.getAddress());
         result = result * 31 + this.getArgTypeEnum().hashCode();
         result = result * 31 + this.getArgType().hashCode();
         result = result * 31 + this.getRetTypeEnum().hashCode();
         result = result * 31 + this.getRetType().hashCode();
         return result * 31 + Integer.hashCode(this.getResponseHeaderSize());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Bes2UdsDataPoint.CallableDp otherCallableDp)) {
            return false;
         } else if (!Intrinsics.areEqual(this.getName(), otherCallableDp.getName())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getBes2ComponentAddresses(), otherCallableDp.getBes2ComponentAddresses())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getAddress(), otherCallableDp.getAddress())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getArgTypeEnum(), otherCallableDp.getArgTypeEnum())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getArgType(), otherCallableDp.getArgType())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getRetTypeEnum(), otherCallableDp.getRetTypeEnum())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getRetType(), otherCallableDp.getRetType()) ? false : this.getResponseHeaderSize() == otherCallableDp.getResponseHeaderSize();
         }
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J]\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0001\"\n\b\u0001\u0010\u0006\u0018\u0001*\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00050\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00060\rH\u0086\bJe\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u0002H\u00060\u0004\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0001\"\n\b\u0001\u0010\u0006\u0018\u0001*\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00050\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00060\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086\bJJ\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0012\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\rH\u0086\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0016\u0010\u0017JJ\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0012\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\rH\u0086\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0019\u0010\u0017JJ\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00130\u001b\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\rH\u0086\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001c\u0010\u001dJJ\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00130\u001f\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\u0001*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00130\rH\u0086\b\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\"",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$Companion;",
            "",
            "()V",
            "CallableDp",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$CallableDp;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "name",
            "",
            "address",
            "",
            "argType",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "retType",
            "responseHeaderSize",
            "",
            "ReadableDp",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "T",
            "Lkotlin/UShort;",
            "type",
            "ReadableDp-DZ5xr6s",
            "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;Ljava/lang/String;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;)Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "ReadableEepromManagerDp",
            "ReadableEepromManagerDp-DZ5xr6s",
            "ReadableWritableDp",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
            "ReadableWritableDp-DZ5xr6s",
            "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;Ljava/lang/String;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;)Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
            "WritableDp",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$WritableDp;",
            "WritableDp-DZ5xr6s",
            "(Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;Ljava/lang/String;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;)Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$WritableDp;",
            "eds-adapter-bes2"
      }
   )
   final class Companion {
      static final Bes2UdsDataPoint.Companion $$INSTANCE = new Bes2UdsDataPoint.Companion();

      private Companion() {
      }

      public final <T> Bes2UdsDataPoint.ReadableDp<T> ReadableDp$DZ5xr6s(
         Bes2ComponentAddresses $this$ReadableDp_u2dDZ5xr6s, String name, short address, Bes2UdsDataType<T> type
      ) {
         Intrinsics.checkNotNullParameter($this$ReadableDp_u2dDZ5xr6s, "$this$ReadableDp");
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(type, "type");
         Intrinsics.needClassReification();
         return new Bes2UdsDataPoint.ReadableDp<>(
            name, $this$ReadableDp_u2dDZ5xr6s, address, type, new Bes2UdsDataPoint$Companion$ReadableDp$DZ5xr6s$$inlined$jacksonTypeRef$1(), 0, 32, null
         );
      }

      public final <T> Bes2UdsDataPoint.ReadableDp<T> ReadableEepromManagerDp$DZ5xr6s(
         Bes2ComponentAddresses $this$ReadableEepromManagerDp_u2dDZ5xr6s, String name, short address, Bes2UdsDataType<T> type
      ) {
         Intrinsics.checkNotNullParameter($this$ReadableEepromManagerDp_u2dDZ5xr6s, "$this$ReadableEepromManagerDp");
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(type, "type");
         Intrinsics.needClassReification();
         return new Bes2UdsDataPoint.ReadableDp<>(
            name,
            $this$ReadableEepromManagerDp_u2dDZ5xr6s,
            address,
            type,
            new Bes2UdsDataPoint$Companion$ReadableEepromManagerDp$DZ5xr6s$$inlined$jacksonTypeRef$1(),
            4,
            null
         );
      }

      public final <T> Bes2UdsDataPoint.WritableDp<T> WritableDp$DZ5xr6s(
         Bes2ComponentAddresses $this$WritableDp_u2dDZ5xr6s, String name, short address, Bes2UdsDataType<T> type
      ) {
         Intrinsics.checkNotNullParameter($this$WritableDp_u2dDZ5xr6s, "$this$WritableDp");
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(type, "type");
         Intrinsics.needClassReification();
         return new Bes2UdsDataPoint.WritableDp<>(
            name, $this$WritableDp_u2dDZ5xr6s, address, type, new Bes2UdsDataPoint$Companion$WritableDp$DZ5xr6s$$inlined$jacksonTypeRef$1(), null
         );
      }

      public final <T> Bes2UdsDataPoint.ReadableWritableDp<T> ReadableWritableDp$DZ5xr6s(
         Bes2ComponentAddresses $this$ReadableWritableDp_u2dDZ5xr6s, String name, short address, Bes2UdsDataType<T> type
      ) {
         Intrinsics.checkNotNullParameter($this$ReadableWritableDp_u2dDZ5xr6s, "$this$ReadableWritableDp");
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(type, "type");
         Intrinsics.needClassReification();
         return new Bes2UdsDataPoint.ReadableWritableDp<>(
            name,
            $this$ReadableWritableDp_u2dDZ5xr6s,
            address,
            type,
            new Bes2UdsDataPoint$Companion$ReadableWritableDp$DZ5xr6s$$inlined$jacksonTypeRef$1(),
            0,
            32,
            null
         );
      }

      public final <A, R> Bes2UdsDataPoint.CallableDp<A, R> CallableDp(
         Bes2ComponentAddresses $this$CallableDp, String name, byte[] address, Bes2UdsDataType<A> argType, Bes2UdsDataType<R> retType
      ) {
         Intrinsics.checkNotNullParameter($this$CallableDp, "<this>");
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(address, "address");
         Intrinsics.checkNotNullParameter(argType, "argType");
         Intrinsics.checkNotNullParameter(retType, "retType");
         Intrinsics.needClassReification();
         TypeReference argTypeReference = new Bes2UdsDataPoint$Companion$CallableDp$$inlined$jacksonTypeRef$1();
         Intrinsics.needClassReification();
         return new Bes2UdsDataPoint.CallableDp<>(
            name, $this$CallableDp, address, argType, argTypeReference, retType, new Bes2UdsDataPoint$Companion$CallableDp$$inlined$jacksonTypeRef$2(), 0, 128, null
         );
      }

      public final <A, R> Bes2UdsDataPoint.CallableDp<A, R> CallableDp(
         Bes2ComponentAddresses $this$CallableDp, String name, byte[] address, Bes2UdsDataType<A> argType, Bes2UdsDataType<R> retType, int responseHeaderSize
      ) {
         Intrinsics.checkNotNullParameter($this$CallableDp, "<this>");
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(address, "address");
         Intrinsics.checkNotNullParameter(argType, "argType");
         Intrinsics.checkNotNullParameter(retType, "retType");
         Intrinsics.needClassReification();
         TypeReference argTypeReference = new Bes2UdsDataPoint$Companion$CallableDp$$inlined$jacksonTypeRef$3();
         Intrinsics.needClassReification();
         return new Bes2UdsDataPoint.CallableDp<>(
            name,
            $this$CallableDp,
            address,
            argType,
            argTypeReference,
            retType,
            new Bes2UdsDataPoint$Companion$CallableDp$$inlined$jacksonTypeRef$4<>(),
            responseHeaderSize
         );
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003R\u0012\u0010\u0004\u001a\u00020\u0005X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0012\u0010\u0010\u001a\u00020\u0011X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u000bR\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00010\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0017\u0010\u000f\u00a8\u0006\u0018",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ICallable;",
            "A",
            "R",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
            "address",
            "",
            "getAddress",
            "()[B",
            "argType",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "getArgType",
            "()Lcom/fasterxml/jackson/core/type/TypeReference;",
            "argTypeEnum",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "getArgTypeEnum",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "responseHeaderSize",
            "",
            "getResponseHeaderSize",
            "()I",
            "retType",
            "getRetType",
            "retTypeEnum",
            "getRetTypeEnum",
            "eds-adapter-bes2"
      }
   )
   non-sealed interface ICallable<A, R> extends Bes2UdsDataPoint {
      @NotNull
      byte[] getAddress();

      @NotNull
      Bes2UdsDataType<A> getArgTypeEnum();

      @NotNull
      TypeReference<A> getArgType();

      @NotNull
      Bes2UdsDataType<R> getRetTypeEnum();

      @NotNull
      TypeReference<R> getRetType();

      int getResponseHeaderSize();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003R\u001b\u0010\u0004\u001a\u00020\u0005X\u00a6\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0014",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
            "T",
            "",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
            "address",
            "Lkotlin/UShort;",
            "getAddress-Mh2AYeg",
            "()S",
            "responseHeaderSize",
            "",
            "getResponseHeaderSize",
            "()I",
            "type",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "getType",
            "()Lcom/fasterxml/jackson/core/type/TypeReference;",
            "typeEnum",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "getTypeEnum",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "eds-adapter-bes2"
      }
   )
   non-sealed interface IReadable<T> extends Bes2UdsDataPoint {
      short getAddress$Mh2AYeg();

      @NotNull
      Bes2UdsDataType<T> getTypeEnum();

      @NotNull
      TypeReference<T> getType();

      int getResponseHeaderSize();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003R\u001b\u0010\u0004\u001a\u00020\u0005X\u00a6\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0010",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;",
            "T",
            "",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
            "address",
            "Lkotlin/UShort;",
            "getAddress-Mh2AYeg",
            "()S",
            "type",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "getType",
            "()Lcom/fasterxml/jackson/core/type/TypeReference;",
            "typeEnum",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "getTypeEnum",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "eds-adapter-bes2"
      }
   )
   non-sealed interface IWritable<T> extends Bes2UdsDataPoint {
      short getAddress$Mh2AYeg();

      @NotNull
      Bes2UdsDataType<T> getTypeEnum();

      @NotNull
      TypeReference<T> getType();
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004BF\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0006H\u00c6\u0003J\t\u0010 \u001a\u00020\bH\u00c6\u0003J\u0019\u0010!\u001a\u00020\nH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\"\u0010\u0013J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u00c6\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u00c6\u0003J\t\u0010%\u001a\u00020\u0010H\u00c6\u0003Jd\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010,\u001a\u00020\u0010H\u00d6\u0001J\t\u0010-\u001a\u00020\u0006H\u00d6\u0001R\u001f\u0010\t\u001a\u00020\nX\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006.",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "T",
            "",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
            "name",
            "",
            "bes2ComponentAddresses",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "address",
            "Lkotlin/UShort;",
            "typeEnum",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "type",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "responseHeaderSize",
            "",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Lcom/fasterxml/jackson/core/type/TypeReference;ILkotlin/jvm/internal/DefaultConstructorMarker;)V",
            "getAddress-Mh2AYeg",
            "()S",
            "S",
            "getBes2ComponentAddresses",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "getName",
            "()Ljava/lang/String;",
            "getResponseHeaderSize",
            "()I",
            "getType",
            "()Lcom/fasterxml/jackson/core/type/TypeReference;",
            "getTypeEnum",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "component1",
            "component2",
            "component3",
            "component3-Mh2AYeg",
            "component4",
            "component5",
            "component6",
            "copy",
            "copy-i7TeM3c",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Lcom/fasterxml/jackson/core/type/TypeReference;I)Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableDp;",
            "equals",
            "",
            "other",
            "hashCode",
            "toString",
            "eds-adapter-bes2"
      }
   )
   final class ReadableDp<T> implements Bes2UdsDataPoint, Bes2UdsDataPoint.IReadable<T> {
      @NotNull
      private final String name;
      @NotNull
      private final Bes2ComponentAddresses bes2ComponentAddresses;
      private final short address;
      @NotNull
      private final Bes2UdsDataType<T> typeEnum;
      @NotNull
      private final TypeReference<T> type;
      private final int responseHeaderSize;

      private ReadableDp(
         String name, Bes2ComponentAddresses bes2ComponentAddresses, short address, Bes2UdsDataType<T> typeEnum, TypeReference<T> type, int responseHeaderSize
      ) {
         this.name = name;
         this.bes2ComponentAddresses = bes2ComponentAddresses;
         this.address = address;
         this.typeEnum = typeEnum;
         this.type = type;
         this.responseHeaderSize = responseHeaderSize;
      }

      public ReadableDp(
         String name, Bes2ComponentAddresses bes2ComponentAddresses, short address, Bes2UdsDataType typeEnum, TypeReference type, int responseHeaderSize, int mask, DefaultConstructorMarker marker
      ) {
         this(name, bes2ComponentAddresses, address, typeEnum, type, (mask & 32) != 0 ? 3 : responseHeaderSize, null);
      }

      @NotNull
      @Override
      public String getName() {
         return this.name;
      }

      @NotNull
      @Override
      public Bes2ComponentAddresses getBes2ComponentAddresses() {
         return this.bes2ComponentAddresses;
      }

      @Override
      public short getAddress$Mh2AYeg() {
         return this.address;
      }

      @NotNull
      @Override
      public Bes2UdsDataType<T> getTypeEnum() {
         return this.typeEnum;
      }

      @NotNull
      @Override
      public TypeReference<T> getType() {
         return this.type;
      }

      @Override
      public int getResponseHeaderSize() {
         return this.responseHeaderSize;
      }

      @NotNull
      public final String component1() {
         return this.getName();
      }

      @NotNull
      public final Bes2ComponentAddresses component2() {
         return this.getBes2ComponentAddresses();
      }

      public final short component3$Mh2AYeg() {
         return this.getAddress$Mh2AYeg();
      }

      @NotNull
      public final Bes2UdsDataType<T> component4() {
         return this.getTypeEnum();
      }

      @NotNull
      public final TypeReference<T> component5() {
         return this.getType();
      }

      public final int component6() {
         return this.getResponseHeaderSize();
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableDp<T> copy$i7TeM3c(
         @NotNull String name,
         @NotNull Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         @NotNull Bes2UdsDataType<T> typeEnum,
         @NotNull TypeReference<T> type,
         int responseHeaderSize
      ) {
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(bes2ComponentAddresses, "bes2ComponentAddresses");
         Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
         Intrinsics.checkNotNullParameter(type, "type");
         return new Bes2UdsDataPoint.ReadableDp<>(name, bes2ComponentAddresses, address, typeEnum, type, responseHeaderSize, null);
      }

      public static Bes2UdsDataPoint.ReadableDp copy$i7TeM3c$default(
         Bes2UdsDataPoint.ReadableDp this$0,
         String name,
         Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         Bes2UdsDataType typeEnum,
         TypeReference type,
         int responseHeaderSize,
         int mask,
         Object marker
      ) {
         if ((mask & 1) != 0) {
            name = this$0.getName();
         }

         if ((mask & 2) != 0) {
            bes2ComponentAddresses = this$0.getBes2ComponentAddresses();
         }

         if ((mask & 4) != 0) {
            address = this$0.getAddress$Mh2AYeg();
         }

         if ((mask & 8) != 0) {
            typeEnum = this$0.getTypeEnum();
         }

         if ((mask & 16) != 0) {
            type = this$0.getType();
         }

         if ((mask & 32) != 0) {
            responseHeaderSize = this$0.getResponseHeaderSize();
         }

         return this$0.copy$i7TeM3c(name, bes2ComponentAddresses, address, typeEnum, type, responseHeaderSize);
      }

      @NotNull
      @Override
      public String toString() {
         return "ReadableDp(name="
            + this.getName()
            + ", bes2ComponentAddresses="
            + this.getBes2ComponentAddresses()
            + ", address="
            + KotlinBruecke.UShort_toString$impl(this.getAddress$Mh2AYeg())
            + ", typeEnum="
            + this.getTypeEnum()
            + ", type="
            + this.getType()
            + ", responseHeaderSize="
            + this.getResponseHeaderSize()
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getName().hashCode();
         result = result * 31 + this.getBes2ComponentAddresses().hashCode();
         result = result * 31 + KotlinBruecke.UShort_hashCode$impl(this.getAddress$Mh2AYeg());
         result = result * 31 + this.getTypeEnum().hashCode();
         result = result * 31 + this.getType().hashCode();
         return result * 31 + Integer.hashCode(this.getResponseHeaderSize());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Bes2UdsDataPoint.ReadableDp otherReadableDp)) {
            return false;
         } else if (!Intrinsics.areEqual(this.getName(), otherReadableDp.getName())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getBes2ComponentAddresses(), otherReadableDp.getBes2ComponentAddresses())) {
            return false;
         } else if (this.getAddress$Mh2AYeg() != otherReadableDp.getAddress$Mh2AYeg()) {
            return false;
         } else if (!Intrinsics.areEqual(this.getTypeEnum(), otherReadableDp.getTypeEnum())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getType(), otherReadableDp.getType()) ? false : this.getResponseHeaderSize() == otherReadableDp.getResponseHeaderSize();
         }
      }

      public ReadableDp(
         String name,
         Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         Bes2UdsDataType typeEnum,
         TypeReference type,
         int responseHeaderSize,
         DefaultConstructorMarker $constructor_marker
      ) {
         this(name, bes2ComponentAddresses, address, typeEnum, type, responseHeaderSize);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00010\u0005BF\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012J\t\u0010 \u001a\u00020\u0007H\u00c6\u0003J\t\u0010!\u001a\u00020\tH\u00c6\u0003J\u0019\u0010\"\u001a\u00020\u000bH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b#\u0010\u0014J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u00c6\u0003J\t\u0010&\u001a\u00020\u0011H\u00c6\u0003Jd\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010-\u001a\u00020\u0011H\u00d6\u0001J\t\u0010.\u001a\u00020\u0007H\u00d6\u0001R\u001f\u0010\n\u001a\u00020\u000bX\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\rX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006/",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
            "T",
            "",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IReadable;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;",
            "name",
            "",
            "bes2ComponentAddresses",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "address",
            "Lkotlin/UShort;",
            "typeEnum",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "type",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "responseHeaderSize",
            "",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Lcom/fasterxml/jackson/core/type/TypeReference;ILkotlin/jvm/internal/DefaultConstructorMarker;)V",
            "getAddress-Mh2AYeg",
            "()S",
            "S",
            "getBes2ComponentAddresses",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "getName",
            "()Ljava/lang/String;",
            "getResponseHeaderSize",
            "()I",
            "getType",
            "()Lcom/fasterxml/jackson/core/type/TypeReference;",
            "getTypeEnum",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "component1",
            "component2",
            "component3",
            "component3-Mh2AYeg",
            "component4",
            "component5",
            "component6",
            "copy",
            "copy-i7TeM3c",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Lcom/fasterxml/jackson/core/type/TypeReference;I)Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$ReadableWritableDp;",
            "equals",
            "",
            "other",
            "hashCode",
            "toString",
            "eds-adapter-bes2"
      }
   )
   final class ReadableWritableDp<T> implements Bes2UdsDataPoint, Bes2UdsDataPoint.IReadable<T>, Bes2UdsDataPoint.IWritable<T> {
      @NotNull
      private final String name;
      @NotNull
      private final Bes2ComponentAddresses bes2ComponentAddresses;
      private final short address;
      @NotNull
      private final Bes2UdsDataType<T> typeEnum;
      @NotNull
      private final TypeReference<T> type;
      private final int responseHeaderSize;

      private ReadableWritableDp(
         String name, Bes2ComponentAddresses bes2ComponentAddresses, short address, Bes2UdsDataType<T> typeEnum, TypeReference<T> type, int responseHeaderSize
      ) {
         this.name = name;
         this.bes2ComponentAddresses = bes2ComponentAddresses;
         this.address = address;
         this.typeEnum = typeEnum;
         this.type = type;
         this.responseHeaderSize = responseHeaderSize;
      }

      public ReadableWritableDp(
         String name, Bes2ComponentAddresses bes2ComponentAddresses, short address, Bes2UdsDataType typeEnum, TypeReference type, int responseHeaderSize, int mask, DefaultConstructorMarker marker
      ) {
         this(name, bes2ComponentAddresses, address, typeEnum, type, (mask & 32) != 0 ? 3 : responseHeaderSize, null);
      }

      @NotNull
      @Override
      public String getName() {
         return this.name;
      }

      @NotNull
      @Override
      public Bes2ComponentAddresses getBes2ComponentAddresses() {
         return this.bes2ComponentAddresses;
      }

      @Override
      public short getAddress$Mh2AYeg() {
         return this.address;
      }

      @NotNull
      @Override
      public Bes2UdsDataType<T> getTypeEnum() {
         return this.typeEnum;
      }

      @NotNull
      @Override
      public TypeReference<T> getType() {
         return this.type;
      }

      @Override
      public int getResponseHeaderSize() {
         return this.responseHeaderSize;
      }

      @NotNull
      public final String component1() {
         return this.getName();
      }

      @NotNull
      public final Bes2ComponentAddresses component2() {
         return this.getBes2ComponentAddresses();
      }

      public final short component3$Mh2AYeg() {
         return this.getAddress$Mh2AYeg();
      }

      @NotNull
      public final Bes2UdsDataType<T> component4() {
         return this.getTypeEnum();
      }

      @NotNull
      public final TypeReference<T> component5() {
         return this.getType();
      }

      public final int component6() {
         return this.getResponseHeaderSize();
      }

      @NotNull
      public final Bes2UdsDataPoint.ReadableWritableDp<T> copy$i7TeM3c(
         @NotNull String name,
         @NotNull Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         @NotNull Bes2UdsDataType<T> typeEnum,
         @NotNull TypeReference<T> type,
         int responseHeaderSize
      ) {
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(bes2ComponentAddresses, "bes2ComponentAddresses");
         Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
         Intrinsics.checkNotNullParameter(type, "type");
         return new Bes2UdsDataPoint.ReadableWritableDp<>(name, bes2ComponentAddresses, address, typeEnum, type, responseHeaderSize, null);
      }

      public static Bes2UdsDataPoint.ReadableWritableDp copy$i7TeM3c$default(
         Bes2UdsDataPoint.ReadableWritableDp this$0,
         String name,
         Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         Bes2UdsDataType typeEnum,
         TypeReference type,
         int responseHeaderSize,
         int mask,
         Object marker
      ) {
         if ((mask & 1) != 0) {
            name = this$0.getName();
         }

         if ((mask & 2) != 0) {
            bes2ComponentAddresses = this$0.getBes2ComponentAddresses();
         }

         if ((mask & 4) != 0) {
            address = this$0.getAddress$Mh2AYeg();
         }

         if ((mask & 8) != 0) {
            typeEnum = this$0.getTypeEnum();
         }

         if ((mask & 16) != 0) {
            type = this$0.getType();
         }

         if ((mask & 32) != 0) {
            responseHeaderSize = this$0.getResponseHeaderSize();
         }

         return this$0.copy$i7TeM3c(name, bes2ComponentAddresses, address, typeEnum, type, responseHeaderSize);
      }

      @NotNull
      @Override
      public String toString() {
         return "ReadableWritableDp(name="
            + this.getName()
            + ", bes2ComponentAddresses="
            + this.getBes2ComponentAddresses()
            + ", address="
            + KotlinBruecke.UShort_toString$impl(this.getAddress$Mh2AYeg())
            + ", typeEnum="
            + this.getTypeEnum()
            + ", type="
            + this.getType()
            + ", responseHeaderSize="
            + this.getResponseHeaderSize()
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getName().hashCode();
         result = result * 31 + this.getBes2ComponentAddresses().hashCode();
         result = result * 31 + KotlinBruecke.UShort_hashCode$impl(this.getAddress$Mh2AYeg());
         result = result * 31 + this.getTypeEnum().hashCode();
         result = result * 31 + this.getType().hashCode();
         return result * 31 + Integer.hashCode(this.getResponseHeaderSize());
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Bes2UdsDataPoint.ReadableWritableDp otherReadableWritableDp)) {
            return false;
         } else if (!Intrinsics.areEqual(this.getName(), otherReadableWritableDp.getName())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getBes2ComponentAddresses(), otherReadableWritableDp.getBes2ComponentAddresses())) {
            return false;
         } else if (this.getAddress$Mh2AYeg() != otherReadableWritableDp.getAddress$Mh2AYeg()) {
            return false;
         } else if (!Intrinsics.areEqual(this.getTypeEnum(), otherReadableWritableDp.getTypeEnum())) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getType(), otherReadableWritableDp.getType()) ? false : this.getResponseHeaderSize() == otherReadableWritableDp.getResponseHeaderSize();
         }
      }

      public ReadableWritableDp(
         String name,
         Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         Bes2UdsDataType typeEnum,
         TypeReference type,
         int responseHeaderSize,
         DefaultConstructorMarker $constructor_marker
      ) {
         this(name, bes2ComponentAddresses, address, typeEnum, type, responseHeaderSize);
      }
   }

   @Metadata(
      mv = {1, 7, 1},
      k = 1,
      xi = 48,
      d1 = "\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B<\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\bH\u00c6\u0003J\u0019\u0010\u001d\u001a\u00020\nH\u00c6\u0003\u00f8\u0001\u0002\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001e\u0010\u0011J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u00c6\u0003JZ\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u00c6\u0001\u00f8\u0001\u0001\u00f8\u0001\u0000\u00a2\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0002H\u00d6\u0003J\t\u0010'\u001a\u00020(H\u00d6\u0001J\t\u0010)\u001a\u00020\u0006H\u00d6\u0001R\u001f\u0010\t\u001a\u00020\nX\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006*",
      d2 = {
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$WritableDp;",
            "T",
            "",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint;",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$IWritable;",
            "name",
            "",
            "bes2ComponentAddresses",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "address",
            "Lkotlin/UShort;",
            "typeEnum",
            "Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "type",
            "Lcom/fasterxml/jackson/core/type/TypeReference;",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Lcom/fasterxml/jackson/core/type/TypeReference;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
            "getAddress-Mh2AYeg",
            "()S",
            "S",
            "getBes2ComponentAddresses",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;",
            "getName",
            "()Ljava/lang/String;",
            "getType",
            "()Lcom/fasterxml/jackson/core/type/TypeReference;",
            "getTypeEnum",
            "()Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;",
            "component1",
            "component2",
            "component3",
            "component3-Mh2AYeg",
            "component4",
            "component5",
            "copy",
            "copy-o2CYthU",
            "(Ljava/lang/String;Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2ComponentAddresses;SLcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataType;Lcom/fasterxml/jackson/core/type/TypeReference;)Lcom/bosch/ebike/diagnostic/adapter/bes2/bike/gateway/uds/Bes2UdsDataPoint$WritableDp;",
            "equals",
            "",
            "other",
            "hashCode",
            "",
            "toString",
            "eds-adapter-bes2"
      }
   )
   final class WritableDp<T> implements Bes2UdsDataPoint, Bes2UdsDataPoint.IWritable<T> {
      @NotNull
      private final String name;
      @NotNull
      private final Bes2ComponentAddresses bes2ComponentAddresses;
      private final short address;
      @NotNull
      private final Bes2UdsDataType<T> typeEnum;
      @NotNull
      private final TypeReference<T> type;

      private WritableDp(String name, Bes2ComponentAddresses bes2ComponentAddresses, short address, Bes2UdsDataType<T> typeEnum, TypeReference<T> type) {
         this.name = name;
         this.bes2ComponentAddresses = bes2ComponentAddresses;
         this.address = address;
         this.typeEnum = typeEnum;
         this.type = type;
      }

      @NotNull
      @Override
      public String getName() {
         return this.name;
      }

      @NotNull
      @Override
      public Bes2ComponentAddresses getBes2ComponentAddresses() {
         return this.bes2ComponentAddresses;
      }

      @Override
      public short getAddress$Mh2AYeg() {
         return this.address;
      }

      @NotNull
      @Override
      public Bes2UdsDataType<T> getTypeEnum() {
         return this.typeEnum;
      }

      @NotNull
      @Override
      public TypeReference<T> getType() {
         return this.type;
      }

      @NotNull
      public final String component1() {
         return this.getName();
      }

      @NotNull
      public final Bes2ComponentAddresses component2() {
         return this.getBes2ComponentAddresses();
      }

      public final short component3$Mh2AYeg() {
         return this.getAddress$Mh2AYeg();
      }

      @NotNull
      public final Bes2UdsDataType<T> component4() {
         return this.getTypeEnum();
      }

      @NotNull
      public final TypeReference<T> component5() {
         return this.getType();
      }

      @NotNull
      public final Bes2UdsDataPoint.WritableDp<T> copy$o2CYthU(
         @NotNull String name,
         @NotNull Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         @NotNull Bes2UdsDataType<T> typeEnum,
         @NotNull TypeReference<T> type
      ) {
         Intrinsics.checkNotNullParameter(name, "name");
         Intrinsics.checkNotNullParameter(bes2ComponentAddresses, "bes2ComponentAddresses");
         Intrinsics.checkNotNullParameter(typeEnum, "typeEnum");
         Intrinsics.checkNotNullParameter(type, "type");
         return new Bes2UdsDataPoint.WritableDp<>(name, bes2ComponentAddresses, address, typeEnum, type, null);
      }

      public static Bes2UdsDataPoint.WritableDp copy$o2CYthU$default(
         Bes2UdsDataPoint.WritableDp this$0,
         String name,
         Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         Bes2UdsDataType typeEnum,
         TypeReference type,
         int mask,
         Object marker
      ) {
         if ((mask & 1) != 0) {
            name = this$0.getName();
         }

         if ((mask & 2) != 0) {
            bes2ComponentAddresses = this$0.getBes2ComponentAddresses();
         }

         if ((mask & 4) != 0) {
            address = this$0.getAddress$Mh2AYeg();
         }

         if ((mask & 8) != 0) {
            typeEnum = this$0.getTypeEnum();
         }

         if ((mask & 16) != 0) {
            type = this$0.getType();
         }

         return this$0.copy$o2CYthU(name, bes2ComponentAddresses, address, typeEnum, type);
      }

      @NotNull
      @Override
      public String toString() {
         return "WritableDp(name="
            + this.getName()
            + ", bes2ComponentAddresses="
            + this.getBes2ComponentAddresses()
            + ", address="
            + KotlinBruecke.UShort_toString$impl(this.getAddress$Mh2AYeg())
            + ", typeEnum="
            + this.getTypeEnum()
            + ", type="
            + this.getType()
            + ")";
      }

      @Override
      public int hashCode() {
         int result = this.getName().hashCode();
         result = result * 31 + this.getBes2ComponentAddresses().hashCode();
         result = result * 31 + KotlinBruecke.UShort_hashCode$impl(this.getAddress$Mh2AYeg());
         result = result * 31 + this.getTypeEnum().hashCode();
         return result * 31 + this.getType().hashCode();
      }

      @Override
      public boolean equals(@Nullable Object other) {
         if (this == other) {
            return true;
         } else if (!(other instanceof Bes2UdsDataPoint.WritableDp otherWritableDp)) {
            return false;
         } else if (!Intrinsics.areEqual(this.getName(), otherWritableDp.getName())) {
            return false;
         } else if (!Intrinsics.areEqual(this.getBes2ComponentAddresses(), otherWritableDp.getBes2ComponentAddresses())) {
            return false;
         } else if (this.getAddress$Mh2AYeg() != otherWritableDp.getAddress$Mh2AYeg()) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.getTypeEnum(), otherWritableDp.getTypeEnum()) ? false : Intrinsics.areEqual(this.getType(), otherWritableDp.getType());
         }
      }

      public WritableDp(
         String name,
         Bes2ComponentAddresses bes2ComponentAddresses,
         short address,
         Bes2UdsDataType typeEnum,
         TypeReference type,
         DefaultConstructorMarker $constructor_marker
      ) {
         this(name, bes2ComponentAddresses, address, typeEnum, type);
      }
   }
}