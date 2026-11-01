package com.bosch.ebike.messagebus.logging;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0018\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0018\u0010\r\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&J\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH&R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001\u00a8\u0006\u000f\u00c0\u0006\u0001",
   d2 = {
         "Lcom/bosch/ebike/messagebus/logging/Logger;",
         "",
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
public interface Logger {
   boolean getLogSensitiveInformation();

   void v(@NotNull String tag, @NotNull String message);

   void d(@NotNull String tag, @NotNull String message);

   void i(@NotNull String tag, @NotNull String message);

   void w(@NotNull String tag, @NotNull String message);

   void e(@NotNull String tag, @NotNull String message);
}
