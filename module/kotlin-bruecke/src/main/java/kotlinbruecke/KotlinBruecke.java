package kotlinbruecke;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

/**
 * Brücke zu Bibliotheksmethoden, die Java-Quelltext nicht direkt aufrufen kann:
 * - JVM-Namen, die in Java ungültig sind, z.B. {@code kotlin.UByte.constructor-impl}
 *   (Kotlin-Inline-Klassen) oder {@code kotlinx.coroutines.YieldKt.yield}
 * - synthetische Methoden, die javac ausblendet, z.B. {@code StringsKt.startsWith$default}
 *   (Kotlin-Standardargumente: Bitmaske gibt an, welche Parameter ihren Standardwert nehmen)
 * Jeder Aufruf geht über ein MethodHandle auf genau die Originalmethode.
 *
 * Diese Datei wird von werkzeuge/BytecodeVorbereiten.java erzeugt – nicht von Hand ändern.
 */
public final class KotlinBruecke {
   private KotlinBruecke() {
   }

   private static MethodHandle finde(Class<?> klasse, String name, boolean statisch, MethodType typ) {
      try {
         MethodHandles.Lookup l = MethodHandles.publicLookup();
         return statisch ? l.findStatic(klasse, name, typ) : l.findVirtual(klasse, name, typ);
      } catch (ReflectiveOperationException e) {
         throw new IllegalStateException("Kotlin-Methode nicht gefunden: " + klasse.getName() + "." + name, e);
      }
   }

   private static RuntimeException weiter(Throwable t) {
      if (t instanceof RuntimeException) return (RuntimeException) t;
      if (t instanceof Error) throw (Error) t;
      return new RuntimeException(t);
   }

   private static final MethodHandle MH_UByte_unbox$impl = finde(kotlin.UByte.class, "unbox-impl", false, MethodType.methodType(byte.class));

   /** Ruft {@code kotlin.UByte.unbox-impl} auf. */
   public static byte UByte_unbox$impl(kotlin.UByte a0) {
      try {
         return (byte) MH_UByte_unbox$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UInt_unbox$impl = finde(kotlin.UInt.class, "unbox-impl", false, MethodType.methodType(int.class));

   /** Ruft {@code kotlin.UInt.unbox-impl} auf. */
   public static int UInt_unbox$impl(kotlin.UInt a0) {
      try {
         return (int) MH_UInt_unbox$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShort_unbox$impl = finde(kotlin.UShort.class, "unbox-impl", false, MethodType.methodType(short.class));

   /** Ruft {@code kotlin.UShort.unbox-impl} auf. */
   public static short UShort_unbox$impl(kotlin.UShort a0) {
      try {
         return (short) MH_UShort_unbox$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Duration_unbox$impl = finde(kotlin.time.Duration.class, "unbox-impl", false, MethodType.methodType(long.class));

   /** Ruft {@code kotlin.time.Duration.unbox-impl} auf. */
   public static long Duration_unbox$impl(kotlin.time.Duration a0) {
      try {
         return (long) MH_Duration_unbox$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_TimeSource_Monotonic_markNow$z9LOYto = finde(kotlin.time.TimeSource.Monotonic.class, "markNow-z9LOYto", false, MethodType.methodType(long.class));

   /** Ruft {@code kotlin.time.TimeSource$Monotonic.markNow-z9LOYto} auf. */
   public static long TimeSource_Monotonic_markNow$z9LOYto(kotlin.time.TimeSource.Monotonic a0) {
      try {
         return (long) MH_TimeSource_Monotonic_markNow$z9LOYto.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Bes3CertificateBody_copy$default = finde(com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody.class, "copy$default", true, MethodType.methodType(com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody.class, com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody.class, byte[].class, byte[].class, com.bosch.obc.bes.commons.cvc.model.PublicKeyContainer.class, byte[].class, java.util.EnumSet.class, byte[].class, com.bosch.obc.bes.commons.cvc.model.CertificateRolesAndPermissions.class, java.time.LocalDate.class, java.time.LocalDate.class, byte[].class, int.class, java.lang.Object.class));

   /** Ruft {@code com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody.copy$default} auf. */
   public static com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody Bes3CertificateBody_copy$default(com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody a0, byte[] a1, byte[] a2, com.bosch.obc.bes.commons.cvc.model.PublicKeyContainer a3, byte[] a4, java.util.EnumSet a5, byte[] a6, com.bosch.obc.bes.commons.cvc.model.CertificateRolesAndPermissions a7, java.time.LocalDate a8, java.time.LocalDate a9, byte[] a10, int a11, java.lang.Object a12) {
      try {
         return (com.bosch.obc.bes.commons.cvc.model.Bes3CertificateBody) MH_Bes3CertificateBody_copy$default.invokeExact(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Result_constructor$impl = finde(kotlin.Result.class, "constructor-impl", true, MethodType.methodType(java.lang.Object.class, java.lang.Object.class));

   /** Ruft {@code kotlin.Result.constructor-impl} auf. */
   public static java.lang.Object Result_constructor$impl(java.lang.Object a0) {
      try {
         return (java.lang.Object) MH_Result_constructor$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Result_exceptionOrNull$impl = finde(kotlin.Result.class, "exceptionOrNull-impl", true, MethodType.methodType(java.lang.Throwable.class, java.lang.Object.class));

   /** Ruft {@code kotlin.Result.exceptionOrNull-impl} auf. */
   public static java.lang.Throwable Result_exceptionOrNull$impl(java.lang.Object a0) {
      try {
         return (java.lang.Throwable) MH_Result_exceptionOrNull$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Result_isSuccess$impl = finde(kotlin.Result.class, "isSuccess-impl", true, MethodType.methodType(boolean.class, java.lang.Object.class));

   /** Ruft {@code kotlin.Result.isSuccess-impl} auf. */
   public static boolean Result_isSuccess$impl(java.lang.Object a0) {
      try {
         return (boolean) MH_Result_isSuccess$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByte_box$impl = finde(kotlin.UByte.class, "box-impl", true, MethodType.methodType(kotlin.UByte.class, byte.class));

   /** Ruft {@code kotlin.UByte.box-impl} auf. */
   public static kotlin.UByte UByte_box$impl(byte a0) {
      try {
         return (kotlin.UByte) MH_UByte_box$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByte_constructor$impl = finde(kotlin.UByte.class, "constructor-impl", true, MethodType.methodType(byte.class, byte.class));

   /** Ruft {@code kotlin.UByte.constructor-impl} auf. */
   public static byte UByte_constructor$impl(byte a0) {
      try {
         return (byte) MH_UByte_constructor$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByte_hashCode$impl = finde(kotlin.UByte.class, "hashCode-impl", true, MethodType.methodType(int.class, byte.class));

   /** Ruft {@code kotlin.UByte.hashCode-impl} auf. */
   public static int UByte_hashCode$impl(byte a0) {
      try {
         return (int) MH_UByte_hashCode$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByte_toString$impl = finde(kotlin.UByte.class, "toString-impl", true, MethodType.methodType(java.lang.String.class, byte.class));

   /** Ruft {@code kotlin.UByte.toString-impl} auf. */
   public static java.lang.String UByte_toString$impl(byte a0) {
      try {
         return (java.lang.String) MH_UByte_toString$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByteArray_box$impl = finde(kotlin.UByteArray.class, "box-impl", true, MethodType.methodType(kotlin.UByteArray.class, byte[].class));

   /** Ruft {@code kotlin.UByteArray.box-impl} auf. */
   public static kotlin.UByteArray UByteArray_box$impl(byte[] a0) {
      try {
         return (kotlin.UByteArray) MH_UByteArray_box$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByteArray_constructor$impl = finde(kotlin.UByteArray.class, "constructor-impl", true, MethodType.methodType(byte[].class, byte[].class));

   /** Ruft {@code kotlin.UByteArray.constructor-impl} auf. */
   public static byte[] UByteArray_constructor$impl(byte[] a0) {
      try {
         return (byte[]) MH_UByteArray_constructor$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByteArray_get$w2LRezQ = finde(kotlin.UByteArray.class, "get-w2LRezQ", true, MethodType.methodType(byte.class, byte[].class, int.class));

   /** Ruft {@code kotlin.UByteArray.get-w2LRezQ} auf. */
   public static byte UByteArray_get$w2LRezQ(byte[] a0, int a1) {
      try {
         return (byte) MH_UByteArray_get$w2LRezQ.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByteArray_getSize$impl = finde(kotlin.UByteArray.class, "getSize-impl", true, MethodType.methodType(int.class, byte[].class));

   /** Ruft {@code kotlin.UByteArray.getSize-impl} auf. */
   public static int UByteArray_getSize$impl(byte[] a0) {
      try {
         return (int) MH_UByteArray_getSize$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByteArray_hashCode$impl = finde(kotlin.UByteArray.class, "hashCode-impl", true, MethodType.methodType(int.class, byte[].class));

   /** Ruft {@code kotlin.UByteArray.hashCode-impl} auf. */
   public static int UByteArray_hashCode$impl(byte[] a0) {
      try {
         return (int) MH_UByteArray_hashCode$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UByteArray_toString$impl = finde(kotlin.UByteArray.class, "toString-impl", true, MethodType.methodType(java.lang.String.class, byte[].class));

   /** Ruft {@code kotlin.UByteArray.toString-impl} auf. */
   public static java.lang.String UByteArray_toString$impl(byte[] a0) {
      try {
         return (java.lang.String) MH_UByteArray_toString$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UInt_box$impl = finde(kotlin.UInt.class, "box-impl", true, MethodType.methodType(kotlin.UInt.class, int.class));

   /** Ruft {@code kotlin.UInt.box-impl} auf. */
   public static kotlin.UInt UInt_box$impl(int a0) {
      try {
         return (kotlin.UInt) MH_UInt_box$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UInt_constructor$impl = finde(kotlin.UInt.class, "constructor-impl", true, MethodType.methodType(int.class, int.class));

   /** Ruft {@code kotlin.UInt.constructor-impl} auf. */
   public static int UInt_constructor$impl(int a0) {
      try {
         return (int) MH_UInt_constructor$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UInt_hashCode$impl = finde(kotlin.UInt.class, "hashCode-impl", true, MethodType.methodType(int.class, int.class));

   /** Ruft {@code kotlin.UInt.hashCode-impl} auf. */
   public static int UInt_hashCode$impl(int a0) {
      try {
         return (int) MH_UInt_hashCode$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UInt_toString$impl = finde(kotlin.UInt.class, "toString-impl", true, MethodType.methodType(java.lang.String.class, int.class));

   /** Ruft {@code kotlin.UInt.toString-impl} auf. */
   public static java.lang.String UInt_toString$impl(int a0) {
      try {
         return (java.lang.String) MH_UInt_toString$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShort_box$impl = finde(kotlin.UShort.class, "box-impl", true, MethodType.methodType(kotlin.UShort.class, short.class));

   /** Ruft {@code kotlin.UShort.box-impl} auf. */
   public static kotlin.UShort UShort_box$impl(short a0) {
      try {
         return (kotlin.UShort) MH_UShort_box$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShort_constructor$impl = finde(kotlin.UShort.class, "constructor-impl", true, MethodType.methodType(short.class, short.class));

   /** Ruft {@code kotlin.UShort.constructor-impl} auf. */
   public static short UShort_constructor$impl(short a0) {
      try {
         return (short) MH_UShort_constructor$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShort_hashCode$impl = finde(kotlin.UShort.class, "hashCode-impl", true, MethodType.methodType(int.class, short.class));

   /** Ruft {@code kotlin.UShort.hashCode-impl} auf. */
   public static int UShort_hashCode$impl(short a0) {
      try {
         return (int) MH_UShort_hashCode$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShort_toString$impl = finde(kotlin.UShort.class, "toString-impl", true, MethodType.methodType(java.lang.String.class, short.class));

   /** Ruft {@code kotlin.UShort.toString-impl} auf. */
   public static java.lang.String UShort_toString$impl(short a0) {
      try {
         return (java.lang.String) MH_UShort_toString$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShortArray_box$impl = finde(kotlin.UShortArray.class, "box-impl", true, MethodType.methodType(kotlin.UShortArray.class, short[].class));

   /** Ruft {@code kotlin.UShortArray.box-impl} auf. */
   public static kotlin.UShortArray UShortArray_box$impl(short[] a0) {
      try {
         return (kotlin.UShortArray) MH_UShortArray_box$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShortArray_constructor$impl = finde(kotlin.UShortArray.class, "constructor-impl", true, MethodType.methodType(short[].class, short[].class));

   /** Ruft {@code kotlin.UShortArray.constructor-impl} auf. */
   public static short[] UShortArray_constructor$impl(short[] a0) {
      try {
         return (short[]) MH_UShortArray_constructor$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShortArray_get$Mh2AYeg = finde(kotlin.UShortArray.class, "get-Mh2AYeg", true, MethodType.methodType(short.class, short[].class, int.class));

   /** Ruft {@code kotlin.UShortArray.get-Mh2AYeg} auf. */
   public static short UShortArray_get$Mh2AYeg(short[] a0, int a1) {
      try {
         return (short) MH_UShortArray_get$Mh2AYeg.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShortArray_getSize$impl = finde(kotlin.UShortArray.class, "getSize-impl", true, MethodType.methodType(int.class, short[].class));

   /** Ruft {@code kotlin.UShortArray.getSize-impl} auf. */
   public static int UShortArray_getSize$impl(short[] a0) {
      try {
         return (int) MH_UShortArray_getSize$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShortArray_hashCode$impl = finde(kotlin.UShortArray.class, "hashCode-impl", true, MethodType.methodType(int.class, short[].class));

   /** Ruft {@code kotlin.UShortArray.hashCode-impl} auf. */
   public static int UShortArray_hashCode$impl(short[] a0) {
      try {
         return (int) MH_UShortArray_hashCode$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UShortArray_toString$impl = finde(kotlin.UShortArray.class, "toString-impl", true, MethodType.methodType(java.lang.String.class, short[].class));

   /** Ruft {@code kotlin.UShortArray.toString-impl} auf. */
   public static java.lang.String UShortArray_toString$impl(short[] a0) {
      try {
         return (java.lang.String) MH_UShortArray_toString$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UnsignedKt_uintRemainder$J1ME1BU = finde(kotlin.UnsignedKt.class, "uintRemainder-J1ME1BU", true, MethodType.methodType(int.class, int.class, int.class));

   /** Ruft {@code kotlin.UnsignedKt.uintRemainder-J1ME1BU} auf. */
   public static int UnsignedKt_uintRemainder$J1ME1BU(int a0, int a1) {
      try {
         return (int) MH_UnsignedKt_uintRemainder$J1ME1BU.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_ArraysKt_joinToString$default = finde(kotlin.collections.ArraysKt.class, "joinToString$default", true, MethodType.methodType(java.lang.String.class, byte[].class, java.lang.CharSequence.class, java.lang.CharSequence.class, java.lang.CharSequence.class, int.class, java.lang.CharSequence.class, kotlin.jvm.functions.Function1.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.collections.ArraysKt.joinToString$default} auf. */
   public static java.lang.String ArraysKt_joinToString$default(byte[] a0, java.lang.CharSequence a1, java.lang.CharSequence a2, java.lang.CharSequence a3, int a4, java.lang.CharSequence a5, kotlin.jvm.functions.Function1 a6, int a7, java.lang.Object a8) {
      try {
         return (java.lang.String) MH_ArraysKt_joinToString$default.invokeExact(a0, a1, a2, a3, a4, a5, a6, a7, a8);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_CollectionsKt_joinToString$default = finde(kotlin.collections.CollectionsKt.class, "joinToString$default", true, MethodType.methodType(java.lang.String.class, java.lang.Iterable.class, java.lang.CharSequence.class, java.lang.CharSequence.class, java.lang.CharSequence.class, int.class, java.lang.CharSequence.class, kotlin.jvm.functions.Function1.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.collections.CollectionsKt.joinToString$default} auf. */
   public static java.lang.String CollectionsKt_joinToString$default(java.lang.Iterable a0, java.lang.CharSequence a1, java.lang.CharSequence a2, java.lang.CharSequence a3, int a4, java.lang.CharSequence a5, kotlin.jvm.functions.Function1 a6, int a7, java.lang.Object a8) {
      try {
         return (java.lang.String) MH_CollectionsKt_joinToString$default.invokeExact(a0, a1, a2, a3, a4, a5, a6, a7, a8);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UArraysKt_contentEquals$FGO6Aew = finde(kotlin.collections.unsigned.UArraysKt.class, "contentEquals-FGO6Aew", true, MethodType.methodType(boolean.class, short[].class, short[].class));

   /** Ruft {@code kotlin.collections.unsigned.UArraysKt.contentEquals-FGO6Aew} auf. */
   public static boolean UArraysKt_contentEquals$FGO6Aew(short[] a0, short[] a1) {
      try {
         return (boolean) MH_UArraysKt_contentEquals$FGO6Aew.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UArraysKt_contentEquals$kV0jMPg = finde(kotlin.collections.unsigned.UArraysKt.class, "contentEquals-kV0jMPg", true, MethodType.methodType(boolean.class, byte[].class, byte[].class));

   /** Ruft {@code kotlin.collections.unsigned.UArraysKt.contentEquals-kV0jMPg} auf. */
   public static boolean UArraysKt_contentEquals$kV0jMPg(byte[] a0, byte[] a1) {
      try {
         return (boolean) MH_UArraysKt_contentEquals$kV0jMPg.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_FilesKt_appendText$default = finde(kotlin.io.FilesKt.class, "appendText$default", true, MethodType.methodType(void.class, java.io.File.class, java.lang.String.class, java.nio.charset.Charset.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.io.FilesKt.appendText$default} auf. */
   public static void FilesKt_appendText$default(java.io.File a0, java.lang.String a1, java.nio.charset.Charset a2, int a3, java.lang.Object a4) {
      try {
         MH_FilesKt_appendText$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_FilesKt_writeText$default = finde(kotlin.io.FilesKt.class, "writeText$default", true, MethodType.methodType(void.class, java.io.File.class, java.lang.String.class, java.nio.charset.Charset.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.io.FilesKt.writeText$default} auf. */
   public static void FilesKt_writeText$default(java.io.File a0, java.lang.String a1, java.nio.charset.Charset a2, int a3, java.lang.Object a4) {
      try {
         MH_FilesKt_writeText$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_StringsKt_endsWith$default = finde(kotlin.text.StringsKt.class, "endsWith$default", true, MethodType.methodType(boolean.class, java.lang.String.class, java.lang.String.class, boolean.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.text.StringsKt.endsWith$default} auf. */
   public static boolean StringsKt_endsWith$default(java.lang.String a0, java.lang.String a1, boolean a2, int a3, java.lang.Object a4) {
      try {
         return (boolean) MH_StringsKt_endsWith$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_StringsKt_lastIndexOf$default = finde(kotlin.text.StringsKt.class, "lastIndexOf$default", true, MethodType.methodType(int.class, java.lang.CharSequence.class, char.class, int.class, boolean.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.text.StringsKt.lastIndexOf$default} auf. */
   public static int StringsKt_lastIndexOf$default(java.lang.CharSequence a0, char a1, int a2, boolean a3, int a4, java.lang.Object a5) {
      try {
         return (int) MH_StringsKt_lastIndexOf$default.invokeExact(a0, a1, a2, a3, a4, a5);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_StringsKt_replace$default = finde(kotlin.text.StringsKt.class, "replace$default", true, MethodType.methodType(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, boolean.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.text.StringsKt.replace$default} auf. */
   public static java.lang.String StringsKt_replace$default(java.lang.String a0, java.lang.String a1, java.lang.String a2, boolean a3, int a4, java.lang.Object a5) {
      try {
         return (java.lang.String) MH_StringsKt_replace$default.invokeExact(a0, a1, a2, a3, a4, a5);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_StringsKt_split$default = finde(kotlin.text.StringsKt.class, "split$default", true, MethodType.methodType(java.util.List.class, java.lang.CharSequence.class, java.lang.String[].class, boolean.class, int.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.text.StringsKt.split$default} auf. */
   public static java.util.List StringsKt_split$default(java.lang.CharSequence a0, java.lang.String[] a1, boolean a2, int a3, int a4, java.lang.Object a5) {
      try {
         return (java.util.List) MH_StringsKt_split$default.invokeExact(a0, a1, a2, a3, a4, a5);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_StringsKt_startsWith$default = finde(kotlin.text.StringsKt.class, "startsWith$default", true, MethodType.methodType(boolean.class, java.lang.String.class, java.lang.String.class, boolean.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.text.StringsKt.startsWith$default} auf. */
   public static boolean StringsKt_startsWith$default(java.lang.String a0, java.lang.String a1, boolean a2, int a3, java.lang.Object a4) {
      try {
         return (boolean) MH_StringsKt_startsWith$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_StringsKt_substringAfter$default = finde(kotlin.text.StringsKt.class, "substringAfter$default", true, MethodType.methodType(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.text.StringsKt.substringAfter$default} auf. */
   public static java.lang.String StringsKt_substringAfter$default(java.lang.String a0, java.lang.String a1, java.lang.String a2, int a3, java.lang.Object a4) {
      try {
         return (java.lang.String) MH_StringsKt_substringAfter$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_StringsKt_substringAfterLast$default = finde(kotlin.text.StringsKt.class, "substringAfterLast$default", true, MethodType.methodType(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.text.StringsKt.substringAfterLast$default} auf. */
   public static java.lang.String StringsKt_substringAfterLast$default(java.lang.String a0, java.lang.String a1, java.lang.String a2, int a3, java.lang.Object a4) {
      try {
         return (java.lang.String) MH_StringsKt_substringAfterLast$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_StringsKt_substringBefore$default = finde(kotlin.text.StringsKt.class, "substringBefore$default", true, MethodType.methodType(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlin.text.StringsKt.substringBefore$default} auf. */
   public static java.lang.String StringsKt_substringBefore$default(java.lang.String a0, java.lang.String a1, java.lang.String a2, int a3, java.lang.Object a4) {
      try {
         return (java.lang.String) MH_StringsKt_substringBefore$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UStringsKt_toString$V7xB4Y4 = finde(kotlin.text.UStringsKt.class, "toString-V7xB4Y4", true, MethodType.methodType(java.lang.String.class, int.class, int.class));

   /** Ruft {@code kotlin.text.UStringsKt.toString-V7xB4Y4} auf. */
   public static java.lang.String UStringsKt_toString$V7xB4Y4(int a0, int a1) {
      try {
         return (java.lang.String) MH_UStringsKt_toString$V7xB4Y4.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_UStringsKt_toString$olVBNx4 = finde(kotlin.text.UStringsKt.class, "toString-olVBNx4", true, MethodType.methodType(java.lang.String.class, short.class, int.class));

   /** Ruft {@code kotlin.text.UStringsKt.toString-olVBNx4} auf. */
   public static java.lang.String UStringsKt_toString$olVBNx4(short a0, int a1) {
      try {
         return (java.lang.String) MH_UStringsKt_toString$olVBNx4.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Duration_box$impl = finde(kotlin.time.Duration.class, "box-impl", true, MethodType.methodType(kotlin.time.Duration.class, long.class));

   /** Ruft {@code kotlin.time.Duration.box-impl} auf. */
   public static kotlin.time.Duration Duration_box$impl(long a0) {
      try {
         return (kotlin.time.Duration) MH_Duration_box$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Duration_getInWholeHours$impl = finde(kotlin.time.Duration.class, "getInWholeHours-impl", true, MethodType.methodType(long.class, long.class));

   /** Ruft {@code kotlin.time.Duration.getInWholeHours-impl} auf. */
   public static long Duration_getInWholeHours$impl(long a0) {
      try {
         return (long) MH_Duration_getInWholeHours$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Duration_getInWholeMinutes$impl = finde(kotlin.time.Duration.class, "getInWholeMinutes-impl", true, MethodType.methodType(long.class, long.class));

   /** Ruft {@code kotlin.time.Duration.getInWholeMinutes-impl} auf. */
   public static long Duration_getInWholeMinutes$impl(long a0) {
      try {
         return (long) MH_Duration_getInWholeMinutes$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Duration_getInWholeSeconds$impl = finde(kotlin.time.Duration.class, "getInWholeSeconds-impl", true, MethodType.methodType(long.class, long.class));

   /** Ruft {@code kotlin.time.Duration.getInWholeSeconds-impl} auf. */
   public static long Duration_getInWholeSeconds$impl(long a0) {
      try {
         return (long) MH_Duration_getInWholeSeconds$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Duration_getNanosecondsComponent$impl = finde(kotlin.time.Duration.class, "getNanosecondsComponent-impl", true, MethodType.methodType(int.class, long.class));

   /** Ruft {@code kotlin.time.Duration.getNanosecondsComponent-impl} auf. */
   public static int Duration_getNanosecondsComponent$impl(long a0) {
      try {
         return (int) MH_Duration_getNanosecondsComponent$impl.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Duration_times$UwyO8pc = finde(kotlin.time.Duration.class, "times-UwyO8pc", true, MethodType.methodType(long.class, long.class, double.class));

   /** Ruft {@code kotlin.time.Duration.times-UwyO8pc} auf. */
   public static long Duration_times$UwyO8pc(long a0, double a1) {
      try {
         return (long) MH_Duration_times$UwyO8pc.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_TimeSource_Monotonic_ValueTimeMark_elapsedNow$UwyO8pc = finde(kotlin.time.TimeSource.Monotonic.ValueTimeMark.class, "elapsedNow-UwyO8pc", true, MethodType.methodType(long.class, long.class));

   /** Ruft {@code kotlin.time.TimeSource$Monotonic$ValueTimeMark.elapsedNow-UwyO8pc} auf. */
   public static long TimeSource_Monotonic_ValueTimeMark_elapsedNow$UwyO8pc(long a0) {
      try {
         return (long) MH_TimeSource_Monotonic_ValueTimeMark_elapsedNow$UwyO8pc.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_BuildersKt_async$default = finde(kotlinx.coroutines.BuildersKt.class, "async$default", true, MethodType.methodType(kotlinx.coroutines.Deferred.class, kotlinx.coroutines.CoroutineScope.class, kotlin.coroutines.CoroutineContext.class, kotlinx.coroutines.CoroutineStart.class, kotlin.jvm.functions.Function2.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.BuildersKt.async$default} auf. */
   public static kotlinx.coroutines.Deferred BuildersKt_async$default(kotlinx.coroutines.CoroutineScope a0, kotlin.coroutines.CoroutineContext a1, kotlinx.coroutines.CoroutineStart a2, kotlin.jvm.functions.Function2 a3, int a4, java.lang.Object a5) {
      try {
         return (kotlinx.coroutines.Deferred) MH_BuildersKt_async$default.invokeExact(a0, a1, a2, a3, a4, a5);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_BuildersKt_launch$default = finde(kotlinx.coroutines.BuildersKt.class, "launch$default", true, MethodType.methodType(kotlinx.coroutines.Job.class, kotlinx.coroutines.CoroutineScope.class, kotlin.coroutines.CoroutineContext.class, kotlinx.coroutines.CoroutineStart.class, kotlin.jvm.functions.Function2.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.BuildersKt.launch$default} auf. */
   public static kotlinx.coroutines.Job BuildersKt_launch$default(kotlinx.coroutines.CoroutineScope a0, kotlin.coroutines.CoroutineContext a1, kotlinx.coroutines.CoroutineStart a2, kotlin.jvm.functions.Function2 a3, int a4, java.lang.Object a5) {
      try {
         return (kotlinx.coroutines.Job) MH_BuildersKt_launch$default.invokeExact(a0, a1, a2, a3, a4, a5);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_BuildersKt_runBlocking$default = finde(kotlinx.coroutines.BuildersKt.class, "runBlocking$default", true, MethodType.methodType(java.lang.Object.class, kotlin.coroutines.CoroutineContext.class, kotlin.jvm.functions.Function2.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.BuildersKt.runBlocking$default} auf. */
   public static java.lang.Object BuildersKt_runBlocking$default(kotlin.coroutines.CoroutineContext a0, kotlin.jvm.functions.Function2 a1, int a2, java.lang.Object a3) {
      try {
         return (java.lang.Object) MH_BuildersKt_runBlocking$default.invokeExact(a0, a1, a2, a3);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_CoroutineScopeKt_cancel$default = finde(kotlinx.coroutines.CoroutineScopeKt.class, "cancel$default", true, MethodType.methodType(void.class, kotlinx.coroutines.CoroutineScope.class, java.util.concurrent.CancellationException.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.CoroutineScopeKt.cancel$default} auf. */
   public static void CoroutineScopeKt_cancel$default(kotlinx.coroutines.CoroutineScope a0, java.util.concurrent.CancellationException a1, int a2, java.lang.Object a3) {
      try {
         MH_CoroutineScopeKt_cancel$default.invokeExact(a0, a1, a2, a3);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_DelayKt_delay$VtjQ1oo = finde(kotlinx.coroutines.DelayKt.class, "delay-VtjQ1oo", true, MethodType.methodType(java.lang.Object.class, long.class, kotlin.coroutines.Continuation.class));

   /** Ruft {@code kotlinx.coroutines.DelayKt.delay-VtjQ1oo} auf. */
   public static java.lang.Object DelayKt_delay$VtjQ1oo(long a0, kotlin.coroutines.Continuation a1) {
      try {
         return (java.lang.Object) MH_DelayKt_delay$VtjQ1oo.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Job_DefaultImpls_cancel$default = finde(kotlinx.coroutines.Job.DefaultImpls.class, "cancel$default", true, MethodType.methodType(void.class, kotlinx.coroutines.Job.class, java.util.concurrent.CancellationException.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.Job$DefaultImpls.cancel$default} auf. */
   public static void Job_DefaultImpls_cancel$default(kotlinx.coroutines.Job a0, java.util.concurrent.CancellationException a1, int a2, java.lang.Object a3) {
      try {
         MH_Job_DefaultImpls_cancel$default.invokeExact(a0, a1, a2, a3);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_JobKt_Job$default = finde(kotlinx.coroutines.JobKt.class, "Job$default", true, MethodType.methodType(kotlinx.coroutines.CompletableJob.class, kotlinx.coroutines.Job.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.JobKt.Job$default} auf. */
   public static kotlinx.coroutines.CompletableJob JobKt_Job$default(kotlinx.coroutines.Job a0, int a1, java.lang.Object a2) {
      try {
         return (kotlinx.coroutines.CompletableJob) MH_JobKt_Job$default.invokeExact(a0, a1, a2);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_JobKt_cancelChildren$default = finde(kotlinx.coroutines.JobKt.class, "cancelChildren$default", true, MethodType.methodType(void.class, kotlin.coroutines.CoroutineContext.class, java.util.concurrent.CancellationException.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.JobKt.cancelChildren$default} auf. */
   public static void JobKt_cancelChildren$default(kotlin.coroutines.CoroutineContext a0, java.util.concurrent.CancellationException a1, int a2, java.lang.Object a3) {
      try {
         MH_JobKt_cancelChildren$default.invokeExact(a0, a1, a2, a3);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_JobKt_cancelChildren$default_2 = finde(kotlinx.coroutines.JobKt.class, "cancelChildren$default", true, MethodType.methodType(void.class, kotlinx.coroutines.Job.class, java.util.concurrent.CancellationException.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.JobKt.cancelChildren$default} auf. */
   public static void JobKt_cancelChildren$default(kotlinx.coroutines.Job a0, java.util.concurrent.CancellationException a1, int a2, java.lang.Object a3) {
      try {
         MH_JobKt_cancelChildren$default_2.invokeExact(a0, a1, a2, a3);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_SupervisorKt_SupervisorJob$default = finde(kotlinx.coroutines.SupervisorKt.class, "SupervisorJob$default", true, MethodType.methodType(kotlinx.coroutines.CompletableJob.class, kotlinx.coroutines.Job.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.SupervisorKt.SupervisorJob$default} auf. */
   public static kotlinx.coroutines.CompletableJob SupervisorKt_SupervisorJob$default(kotlinx.coroutines.Job a0, int a1, java.lang.Object a2) {
      try {
         return (kotlinx.coroutines.CompletableJob) MH_SupervisorKt_SupervisorJob$default.invokeExact(a0, a1, a2);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_TimeoutKt_withTimeout$KLykuaI = finde(kotlinx.coroutines.TimeoutKt.class, "withTimeout-KLykuaI", true, MethodType.methodType(java.lang.Object.class, long.class, kotlin.jvm.functions.Function2.class, kotlin.coroutines.Continuation.class));

   /** Ruft {@code kotlinx.coroutines.TimeoutKt.withTimeout-KLykuaI} auf. */
   public static java.lang.Object TimeoutKt_withTimeout$KLykuaI(long a0, kotlin.jvm.functions.Function2 a1, kotlin.coroutines.Continuation a2) {
      try {
         return (java.lang.Object) MH_TimeoutKt_withTimeout$KLykuaI.invokeExact(a0, a1, a2);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_YieldKt_yield_ = finde(kotlinx.coroutines.YieldKt.class, "yield", true, MethodType.methodType(java.lang.Object.class, kotlin.coroutines.Continuation.class));

   /** Ruft {@code kotlinx.coroutines.YieldKt.yield} auf. */
   public static java.lang.Object YieldKt_yield_(kotlin.coroutines.Continuation a0) {
      try {
         return (java.lang.Object) MH_YieldKt_yield_.invokeExact(a0);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_ChannelKt_Channel$default = finde(kotlinx.coroutines.channels.ChannelKt.class, "Channel$default", true, MethodType.methodType(kotlinx.coroutines.channels.Channel.class, int.class, kotlinx.coroutines.channels.BufferOverflow.class, kotlin.jvm.functions.Function1.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.channels.ChannelKt.Channel$default} auf. */
   public static kotlinx.coroutines.channels.Channel ChannelKt_Channel$default(int a0, kotlinx.coroutines.channels.BufferOverflow a1, kotlin.jvm.functions.Function1 a2, int a3, java.lang.Object a4) {
      try {
         return (kotlinx.coroutines.channels.Channel) MH_ChannelKt_Channel$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_ProduceKt_awaitClose$default = finde(kotlinx.coroutines.channels.ProduceKt.class, "awaitClose$default", true, MethodType.methodType(java.lang.Object.class, kotlinx.coroutines.channels.ProducerScope.class, kotlin.jvm.functions.Function0.class, kotlin.coroutines.Continuation.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.channels.ProduceKt.awaitClose$default} auf. */
   public static java.lang.Object ProduceKt_awaitClose$default(kotlinx.coroutines.channels.ProducerScope a0, kotlin.jvm.functions.Function0 a1, kotlin.coroutines.Continuation a2, int a3, java.lang.Object a4) {
      try {
         return (java.lang.Object) MH_ProduceKt_awaitClose$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_SendChannel_DefaultImpls_close$default = finde(kotlinx.coroutines.channels.SendChannel.DefaultImpls.class, "close$default", true, MethodType.methodType(boolean.class, kotlinx.coroutines.channels.SendChannel.class, java.lang.Throwable.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.channels.SendChannel$DefaultImpls.close$default} auf. */
   public static boolean SendChannel_DefaultImpls_close$default(kotlinx.coroutines.channels.SendChannel a0, java.lang.Throwable a1, int a2, java.lang.Object a3) {
      try {
         return (boolean) MH_SendChannel_DefaultImpls_close$default.invokeExact(a0, a1, a2, a3);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_FlowKt_buffer$default = finde(kotlinx.coroutines.flow.FlowKt.class, "buffer$default", true, MethodType.methodType(kotlinx.coroutines.flow.Flow.class, kotlinx.coroutines.flow.Flow.class, int.class, kotlinx.coroutines.channels.BufferOverflow.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.flow.FlowKt.buffer$default} auf. */
   public static kotlinx.coroutines.flow.Flow FlowKt_buffer$default(kotlinx.coroutines.flow.Flow a0, int a1, kotlinx.coroutines.channels.BufferOverflow a2, int a3, java.lang.Object a4) {
      try {
         return (kotlinx.coroutines.flow.Flow) MH_FlowKt_buffer$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_SharedFlowKt_MutableSharedFlow$default = finde(kotlinx.coroutines.flow.SharedFlowKt.class, "MutableSharedFlow$default", true, MethodType.methodType(kotlinx.coroutines.flow.MutableSharedFlow.class, int.class, int.class, kotlinx.coroutines.channels.BufferOverflow.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.flow.SharedFlowKt.MutableSharedFlow$default} auf. */
   public static kotlinx.coroutines.flow.MutableSharedFlow SharedFlowKt_MutableSharedFlow$default(int a0, int a1, kotlinx.coroutines.channels.BufferOverflow a2, int a3, java.lang.Object a4) {
      try {
         return (kotlinx.coroutines.flow.MutableSharedFlow) MH_SharedFlowKt_MutableSharedFlow$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_FutureKt_future$default = finde(kotlinx.coroutines.future.FutureKt.class, "future$default", true, MethodType.methodType(java.util.concurrent.CompletableFuture.class, kotlinx.coroutines.CoroutineScope.class, kotlin.coroutines.CoroutineContext.class, kotlinx.coroutines.CoroutineStart.class, kotlin.jvm.functions.Function2.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.future.FutureKt.future$default} auf. */
   public static java.util.concurrent.CompletableFuture FutureKt_future$default(kotlinx.coroutines.CoroutineScope a0, kotlin.coroutines.CoroutineContext a1, kotlinx.coroutines.CoroutineStart a2, kotlin.jvm.functions.Function2 a3, int a4, java.lang.Object a5) {
      try {
         return (java.util.concurrent.CompletableFuture) MH_FutureKt_future$default.invokeExact(a0, a1, a2, a3, a4, a5);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_MutexKt_Mutex$default = finde(kotlinx.coroutines.sync.MutexKt.class, "Mutex$default", true, MethodType.methodType(kotlinx.coroutines.sync.Mutex.class, boolean.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.sync.MutexKt.Mutex$default} auf. */
   public static kotlinx.coroutines.sync.Mutex MutexKt_Mutex$default(boolean a0, int a1, java.lang.Object a2) {
      try {
         return (kotlinx.coroutines.sync.Mutex) MH_MutexKt_Mutex$default.invokeExact(a0, a1, a2);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_SemaphoreKt_Semaphore$default = finde(kotlinx.coroutines.sync.SemaphoreKt.class, "Semaphore$default", true, MethodType.methodType(kotlinx.coroutines.sync.Semaphore.class, int.class, int.class, int.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.sync.SemaphoreKt.Semaphore$default} auf. */
   public static kotlinx.coroutines.sync.Semaphore SemaphoreKt_Semaphore$default(int a0, int a1, int a2, java.lang.Object a3) {
      try {
         return (kotlinx.coroutines.sync.Semaphore) MH_SemaphoreKt_Semaphore$default.invokeExact(a0, a1, a2, a3);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Credentials_basic$default = finde(okhttp3.Credentials.class, "basic$default", true, MethodType.methodType(java.lang.String.class, java.lang.String.class, java.lang.String.class, java.nio.charset.Charset.class, int.class, java.lang.Object.class));

   /** Ruft {@code okhttp3.Credentials.basic$default} auf. */
   public static java.lang.String Credentials_basic$default(java.lang.String a0, java.lang.String a1, java.nio.charset.Charset a2, int a3, java.lang.Object a4) {
      try {
         return (java.lang.String) MH_Credentials_basic$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Response_header$default = finde(okhttp3.Response.class, "header$default", true, MethodType.methodType(java.lang.String.class, okhttp3.Response.class, java.lang.String.class, java.lang.String.class, int.class, java.lang.Object.class));

   /** Ruft {@code okhttp3.Response.header$default} auf. */
   public static java.lang.String Response_header$default(okhttp3.Response a0, java.lang.String a1, java.lang.String a2, int a3, java.lang.Object a4) {
      try {
         return (java.lang.String) MH_Response_header$default.invokeExact(a0, a1, a2, a3, a4);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_Channel_trySend$JP2dKIU = finde(kotlinx.coroutines.channels.Channel.class, "trySend-JP2dKIU", false, MethodType.methodType(java.lang.Object.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.channels.Channel.trySend-JP2dKIU} auf. */
   public static java.lang.Object Channel_trySend$JP2dKIU(kotlinx.coroutines.channels.Channel a0, java.lang.Object a1) {
      try {
         return (java.lang.Object) MH_Channel_trySend$JP2dKIU.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }

   private static final MethodHandle MH_ProducerScope_trySend$JP2dKIU = finde(kotlinx.coroutines.channels.ProducerScope.class, "trySend-JP2dKIU", false, MethodType.methodType(java.lang.Object.class, java.lang.Object.class));

   /** Ruft {@code kotlinx.coroutines.channels.ProducerScope.trySend-JP2dKIU} auf. */
   public static java.lang.Object ProducerScope_trySend$JP2dKIU(kotlinx.coroutines.channels.ProducerScope a0, java.lang.Object a1) {
      try {
         return (java.lang.Object) MH_ProducerScope_trySend$JP2dKIU.invokeExact(a0, a1);
      } catch (Throwable t) {
         throw weiter(t);
      }
   }
}
