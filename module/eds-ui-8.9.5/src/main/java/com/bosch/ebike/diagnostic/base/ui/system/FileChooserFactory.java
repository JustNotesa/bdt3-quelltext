package com.bosch.ebike.diagnostic.base.ui.system;

import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;

public class FileChooserFactory {
   private CustomFileChooser instance;
   private boolean testMode;
   private List<ExtensionFilter> extensionFilters = null;

   private FileChooserFactory() {
   }

   public static FileChooserFactory createFactory(boolean isTestMode) {
      FileChooserFactory toReturn = new FileChooserFactory();
      toReturn.testMode = isTestMode;
      toReturn.instance = null;
      return toReturn;
   }

   public List<ExtensionFilter> getExtensionFilters() {
      return this.extensionFilters;
   }

   public void setExtensionFilters(List<ExtensionFilter> extensionFilters) {
      this.extensionFilters = extensionFilters;
   }

   public CustomFileChooser getFileChooserInstance() {
      if (this.instance == null) {
         this.instance = (CustomFileChooser)Proxy.newProxyInstance(
            FileChooserFactory.FileChooserHandler.class.getClassLoader(),
            new Class[]{CustomFileChooser.class},
            new FileChooserFactory.FileChooserHandler(new FileChooser(), this.testMode)
         );
      }

      if (this.extensionFilters != null) {
         this.instance.getExtensionFilters().setAll(this.extensionFilters);
      }

      return this.instance;
   }

   private static class FileChooserHandler implements InvocationHandler {
      private final File returningFile = new File(System.getProperty("user.dir"));
      private final FileChooser realFileChooser;
      private final boolean testMode;

      FileChooserHandler(FileChooser realFileChooser, boolean testMode) {
         this.realFileChooser = realFileChooser;
         this.testMode = testMode;
      }

      @Override
      public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
         if (!this.testMode || !method.getName().startsWith("show")) {
            Method methodToInvoke = this.realFileChooser.getClass().getMethod(method.getName(), method.getParameterTypes());
            return methodToInvoke.invoke(this.realFileChooser, args);
         } else {
            return method.getName().startsWith("showOpenDialog") ? this.returningFile : Arrays.asList(Objects.requireNonNull(this.returningFile.listFiles()));
         }
      }
   }
}
