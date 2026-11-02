package com.bosch.ebike.diagnostic.common.common.settings;

import java.util.function.Consumer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u00a6\u0002\u00a2\u0006\u0002\u0010\u0006J+\u0010\u0007\u001a\u00020\b\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\b\u0010\t\u001a\u0004\u0018\u0001H\u0003H&\u00a2\u0006\u0002\u0010\nJ,\u0010\u000b\u001a\u00020\b\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u000e\u0010\f\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\u00030\rH&J,\u0010\u000e\u001a\u00020\b\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u000e\u0010\f\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\u00030\rH&J,\u0010\u000f\u001a\u00020\b\"\u0004\b\u0000\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00052\u000e\u0010\f\u001a\n\u0012\u0006\b\u0000\u0012\u0002H\u00030\rH&\u00a8\u0006\u0010",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/common/common/settings/Settings;",
         "",
         "get",
         "T",
         "key",
         "Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;)Ljava/lang/Object;",
         "put",
         "",
         "value",
         "(Lcom/bosch/ebike/diagnostic/common/common/settings/SettingBase;Ljava/lang/Object;)V",
         "readAndSubscribe",
         "listener",
         "Ljava/util/function/Consumer;",
         "subscribe",
         "unsubscribe",
         "eds-common"
   }
)
public interface Settings {
   <T> T get(@NotNull SettingBase<T> key);

   <T> void put(@NotNull SettingBase<T> key, @Nullable T value);

   <T> void subscribe(@NotNull SettingBase<T> key, @NotNull Consumer<? super T> listener);

   <T> void readAndSubscribe(@NotNull SettingBase<T> key, @NotNull Consumer<? super T> listener);

   <T> void unsubscribe(@NotNull SettingBase<T> key, @NotNull Consumer<? super T> listener);
}
