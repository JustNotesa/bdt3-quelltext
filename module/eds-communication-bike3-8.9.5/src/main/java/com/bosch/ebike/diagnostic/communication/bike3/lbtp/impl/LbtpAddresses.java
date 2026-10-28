package com.bosch.ebike.diagnostic.communication.bike3.lbtp.impl;

import com.bosch.ebike.messagebus.constants.AddressesKt;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlinbruecke.KotlinBruecke;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\n\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u001c\u0010\f\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u001c\u0010\u000e\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/communication/bike3/lbtp/impl/LbtpAddresses;",
         "",
         "()V",
         "baseAddress",
         "Lkotlin/UShort;",
         "getBaseAddress-Mh2AYeg",
         "()S",
         "S",
         "bdpBaseAddress",
         "getBdpBaseAddress-Mh2AYeg",
         "configurationContainersAddress",
         "getConfigurationContainersAddress-Mh2AYeg",
         "manifestAddress",
         "getManifestAddress-Mh2AYeg",
         "updateFilesAddress",
         "getUpdateFilesAddress-Mh2AYeg",
         "eds-communication-bike3"
   }
)
@ExperimentalUnsignedTypes
public final class LbtpAddresses {
   @NotNull
   public static final LbtpAddresses INSTANCE = new LbtpAddresses();
   private static final short bdpBaseAddress = AddressesKt.getBoschDiagnoseAppBrokerAddress().build$Mh2AYeg();
   private static final short baseAddress = KotlinBruecke.UShort_constructor$impl((short)(bdpBaseAddress | 64));
   private static final short manifestAddress = KotlinBruecke.UShort_constructor$impl((short)(baseAddress | 1));
   private static final short updateFilesAddress = KotlinBruecke.UShort_constructor$impl((short)(baseAddress | 2));
   private static final short configurationContainersAddress = KotlinBruecke.UShort_constructor$impl((short)(baseAddress | 3));

   private LbtpAddresses() {
   }

   public final short getBdpBaseAddress$Mh2AYeg() {
      return bdpBaseAddress;
   }

   public final short getBaseAddress$Mh2AYeg() {
      return baseAddress;
   }

   public final short getManifestAddress$Mh2AYeg() {
      return manifestAddress;
   }

   public final short getUpdateFilesAddress$Mh2AYeg() {
      return updateFilesAddress;
   }

   public final short getConfigurationContainersAddress$Mh2AYeg() {
      return configurationContainersAddress;
   }
}
