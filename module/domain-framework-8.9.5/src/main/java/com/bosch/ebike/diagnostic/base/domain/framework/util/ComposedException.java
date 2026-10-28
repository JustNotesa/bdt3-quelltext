package com.bosch.ebike.diagnostic.base.domain.framework.util;

import com.google.common.collect.Iterables;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class ComposedException extends RuntimeException {
   private static final long serialVersionUID = 4577890853065640625L;
   protected final transient List<Exception> children = new ArrayList<>();

   public ComposedException(Iterable<Exception> children) {
      Iterables.addAll(this.children, children);
   }

   @Override
   public void printStackTrace(PrintStream s) {
      super.printStackTrace(s);
      s.append("Multiple Exceptions:");
      s.append(System.lineSeparator());
      this.children.forEach(it -> it.printStackTrace(s));
   }

   @Override
   public void printStackTrace(PrintWriter s) {
      super.printStackTrace(s);
      s.append("Multiple Exceptions:");
      s.append(System.lineSeparator());
      this.children.forEach(it -> it.printStackTrace(s));
   }

   public static RuntimeException getIfNotNull(List<Exception> errors) {
      if (errors != null && !errors.isEmpty()) {
         return errors.size() <= 1 && errors.get(0) instanceof RuntimeException ? (RuntimeException)errors.get(0) : new ComposedException(errors);
      } else {
         return null;
      }
   }
}
