package com.bosch.ebike.diagnostic.bdp.ui.browser.embedded;

import java.net.URL;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0011\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u00c6\u0003J?\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0005H\u00d6\u0001R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010\u00a8\u0006\u001e",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/browser/embedded/EmbeddedBrowserParams;",
         "",
         "url",
         "Ljava/net/URL;",
         "userAgent",
         "",
         "jwt",
         "callback",
         "Ljava/util/function/Consumer;",
         "",
         "(Ljava/net/URL;Ljava/lang/String;Ljava/lang/String;Ljava/util/function/Consumer;)V",
         "getCallback",
         "()Ljava/util/function/Consumer;",
         "setCallback",
         "(Ljava/util/function/Consumer;)V",
         "getJwt",
         "()Ljava/lang/String;",
         "getUrl",
         "()Ljava/net/URL;",
         "getUserAgent",
         "component1",
         "component2",
         "component3",
         "component4",
         "copy",
         "equals",
         "other",
         "hashCode",
         "",
         "toString",
         "eds-bdp-ui-browser"
   }
)
public final class EmbeddedBrowserParams {
   @Nullable
   private final URL url;
   @Nullable
   private final String userAgent;
   @Nullable
   private final String jwt;
   @Nullable
   private Consumer<Boolean> callback;

   public EmbeddedBrowserParams(@Nullable URL url, @Nullable String userAgent, @Nullable String jwt, @Nullable Consumer<Boolean> callback) {
      this.url = url;
      this.userAgent = userAgent;
      this.jwt = jwt;
      this.callback = callback;
   }

   public EmbeddedBrowserParams(URL var1, String var2, String var3, Consumer var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   @Nullable
   public final URL getUrl() {
      return this.url;
   }

   @Nullable
   public final String getUserAgent() {
      return this.userAgent;
   }

   @Nullable
   public final String getJwt() {
      return this.jwt;
   }

   @Nullable
   public final Consumer<Boolean> getCallback() {
      return this.callback;
   }

   public final void setCallback(@Nullable Consumer<Boolean> $set$$$) {
      this.callback = $set$$$;
   }

   @Nullable
   public final URL component1() {
      return this.url;
   }

   @Nullable
   public final String component2() {
      return this.userAgent;
   }

   @Nullable
   public final String component3() {
      return this.jwt;
   }

   @Nullable
   public final Consumer<Boolean> component4() {
      return this.callback;
   }

   @NotNull
   public final EmbeddedBrowserParams copy(@Nullable URL url, @Nullable String userAgent, @Nullable String jwt, @Nullable Consumer<Boolean> callback) {
      return new EmbeddedBrowserParams(url, userAgent, jwt, callback);
   }

   public static EmbeddedBrowserParams copy$default(EmbeddedBrowserParams var0, URL var1, String var2, String var3, Consumer var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.url;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.userAgent;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.jwt;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.callback;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   @NotNull
   @Override
   public String toString() {
      return "EmbeddedBrowserParams(url=" + this.url + ", userAgent=" + this.userAgent + ", jwt=" + this.jwt + ", callback=" + this.callback + ")";
   }

   @Override
   public int hashCode() {
      int result = this.url == null ? 0 : this.url.hashCode();
      result = result * 31 + (this.userAgent == null ? 0 : this.userAgent.hashCode());
      result = result * 31 + (this.jwt == null ? 0 : this.jwt.hashCode());
      return result * 31 + (this.callback == null ? 0 : this.callback.hashCode());
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EmbeddedBrowserParams var2)) {
         return false;
      } else if (!Intrinsics.areEqual(this.url, var2.url)) {
         return false;
      } else if (!Intrinsics.areEqual(this.userAgent, var2.userAgent)) {
         return false;
      } else {
         return !Intrinsics.areEqual(this.jwt, var2.jwt) ? false : Intrinsics.areEqual(this.callback, var2.callback);
      }
   }

   public EmbeddedBrowserParams() {
      this(null, null, null, null, 15, null);
   }
}
