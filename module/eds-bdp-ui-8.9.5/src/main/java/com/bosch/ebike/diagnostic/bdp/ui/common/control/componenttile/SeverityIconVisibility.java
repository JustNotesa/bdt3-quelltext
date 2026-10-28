package com.bosch.ebike.diagnostic.bdp.ui.common.control.componenttile;

import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.common.ComponentIssueDetails.Severity;
import java.util.EnumMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

public class SeverityIconVisibility {
   private final Map<Severity, BooleanProperty> iconVisibilities = new EnumMap<>(
      Stream.of(Severity.values()).collect(Collectors.toMap(Function.identity(), severity -> new SimpleBooleanProperty()))
   );

   public BooleanProperty getIconVisibility(Severity severity) {
      return this.iconVisibilities.get(severity);
   }

   public void setIconVisibilities(Severity severity) {
      this.iconVisibilities.entrySet().forEach(entry -> entry.getValue().set(severity == entry.getKey()));
   }

   public void setIconsInvisible() {
      this.setIconVisibilities(null);
   }
}
