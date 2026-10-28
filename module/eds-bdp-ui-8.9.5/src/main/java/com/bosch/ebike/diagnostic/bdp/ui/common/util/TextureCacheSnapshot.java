package com.bosch.ebike.diagnostic.bdp.ui.common.util;

import com.sun.prism.Image;
import com.sun.prism.Texture;
import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public class TextureCacheSnapshot {
   Map<Image, Texture> clampTexCache = null;
   List<Image> keySnapshot = null;

   private TextureCacheSnapshot() throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
      this.clampTexCache = getClampTexCache();
      this.keySnapshot = this.clampTexCache.keySet().stream().collect(Collectors.toList());
   }

   static Map<Image, Texture> getClampTexCache() throws ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
      Class<?> clazz = TextureCacheSnapshot.class.getClassLoader().loadClass("com.sun.prism.j2d.J2DResourceFactory");
      Field field = clazz.getDeclaredField("clampTexCache");
      field.setAccessible(true);
      return (Map<Image, Texture>)field.get(null);
   }

   @NotNull
   @Contract(" -> new")
   public static TextureCacheSnapshot create() throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException {
      return new TextureCacheSnapshot();
   }

   public void restore() {
      List<Image> newKeys = this.clampTexCache.keySet().stream().collect(Collectors.partitioningBy(this.keySnapshot::contains)).get(false);
      newKeys.forEach(this.clampTexCache::remove);
   }
}
