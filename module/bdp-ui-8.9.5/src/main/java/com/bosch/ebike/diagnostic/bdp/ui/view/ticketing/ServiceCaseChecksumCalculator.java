package com.bosch.ebike.diagnostic.bdp.ui.view.ticketing;

import com.google.common.base.Strings;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J.\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u001c\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/ticketing/ServiceCaseChecksumCalculator;",
         "",
         "()V",
         "LOGGER",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "getLOGGER$bdp_ui",
         "()Lorg/slf4j/Logger;",
         "calculateChecksum",
         "",
         "boschUUID",
         "metaCreationDate",
         "",
         "serialNumber",
         "measuredData",
         "",
         "bdp-ui"
   }
)
public final class ServiceCaseChecksumCalculator {
   @NotNull
   public static final ServiceCaseChecksumCalculator INSTANCE = new ServiceCaseChecksumCalculator();
   private static final Logger LOGGER = LoggerFactory.getLogger(ServiceCaseChecksumCalculator.class);

   private ServiceCaseChecksumCalculator() {
   }

   public final Logger getLOGGER$bdp_ui() {
      return LOGGER;
   }

   @JvmStatic
   @Nullable
   public static final String calculateChecksum(@Nullable String boschUUID, long metaCreationDate, @Nullable String serialNumber, int measuredData) {
      if (!Strings.isNullOrEmpty(boschUUID) && !Strings.isNullOrEmpty(serialNumber) && measuredData >= 0) {
         StringBuilder sb = new StringBuilder();
         String textToHashRaw = sb.append(boschUUID).append(metaCreationDate).append(serialNumber).append(measuredData).toString();
         Intrinsics.checkNotNullExpressionValue(textToHashRaw, "sb.append(boschUUID).app\u2026(measuredData).toString()");
         String textToHash = textToHashRaw;

         String md;
         try {
            MessageDigest mdx = MessageDigest.getInstance("SHA-256");
            String noSuchAlgorithmException = textToHash;
            byte[] bytes = noSuchAlgorithmException.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            md = new BigInteger(1, mdx.digest(bytes)).toString(16);
         } catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            LOGGER.error("Exception occurred! ", noSuchAlgorithmException);
            md = (String)null;
         }

         return md;
      } else {
         LOGGER.error("Can't calculate service case checksum");
         return null;
      }
   }
}
