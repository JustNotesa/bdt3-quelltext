package com.bosch.ebike.messagebus.logging;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/messagebus/logging/PrintLogger;",
         "Lcom/bosch/ebike/messagebus/logging/Logger;",
         "()V",
         "logSensitiveInformation",
         "",
         "getLogSensitiveInformation",
         "()Z",
         "d",
         "",
         "tag",
         "",
         "message",
         "e",
         "i",
         "v",
         "w",
         "MessageBus"
   }
)
public final class PrintLogger implements Logger {
   private final boolean logSensitiveInformation = true;

   @Override
   public boolean getLogSensitiveInformation() {
      return this.logSensitiveInformation;
   }

   @Override
   public void v(@NotNull String tag, @NotNull String message) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(message, "message");
      System.out.println((Object)("V: " + tag + ": " + message));
   }

   @Override
   public void d(@NotNull String tag, @NotNull String message) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(message, "message");
      System.out.println((Object)("D: " + tag + ": " + message));
   }

   @Override
   public void i(@NotNull String tag, @NotNull String message) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(message, "message");
      System.out.println((Object)("I: " + tag + ": " + message));
   }

   @Override
   public void w(@NotNull String tag, @NotNull String message) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(message, "message");
      System.out.println((Object)("W: " + tag + ": " + message));
   }

   @Override
   public void e(@NotNull String tag, @NotNull String message) {
      Intrinsics.checkNotNullParameter(tag, "tag");
      Intrinsics.checkNotNullParameter(message, "message");
      System.out.println((Object)("E: " + tag + ": " + message));
   }
}
