package com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration;

import com.google.common.base.Strings;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Metadata(
   mv = {1, 7, 1},
   k = 2,
   xi = 48,
   d1 = "\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005\u001a\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f",
   d2 = {
         "LOGGER",
         "Lorg/slf4j/Logger;",
         "kotlin.jvm.PlatformType",
         "configurationFolderAddresses",
         "",
         "",
         "Lcom/bosch/ebike/diagnostic/base/domain/framework/bus/addresses/application/configuration/ConfigurationFolder;",
         "GetConfigurationFolder",
         "id",
         "normalize",
         "",
         "path",
         "domain-framework"
   }
)
public final class ConfigurationFolderKt {
   @NotNull
   private static final Map<Long, ConfigurationFolder> configurationFolderAddresses;
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationFolder.class);

   @NotNull
   public static final ConfigurationFolder GetConfigurationFolder(long id) {
      Object var10000 = configurationFolderAddresses.computeIfAbsent(id, x$0 -> ConfigurationFolderKt.GetConfigurationFolder$lambda$0(id, (Long)x$0));
      Intrinsics.checkNotNullExpressionValue(var10000, "configurationFolderAddre\u2026ConfigurationFolder(id) }");
      return (ConfigurationFolder)var10000;
   }

   @NotNull
   public static final String normalize(@Nullable String path) {
      String var10000 = Strings.nullToEmpty(path);
      Intrinsics.checkNotNullExpressionValue(var10000, "nullToEmpty(path)");
      CharSequence var1 = var10000;
      Regex var2 = new Regex("//+");
      String var3 = "/";
      var1 = var2.replace(var1, var3);
      var2 = new Regex("^/");
      var3 = "";
      var1 = var2.replace(var1, var3);
      var2 = new Regex("/$");
      var3 = "";
      return var2.replace(var1, var3);
   }

   private static final ConfigurationFolder GetConfigurationFolder$lambda$0(long $id, Long it) {
      Intrinsics.checkNotNullParameter(it, "it");
      return new ConfigurationFolder($id);
   }

   static {
      Map var10000 = Collections.synchronizedMap(new LinkedHashMap());
      Intrinsics.checkNotNullExpressionValue(var10000, "synchronizedMap(\n  mutableMapOf())");
      configurationFolderAddresses = var10000;
   }
}
