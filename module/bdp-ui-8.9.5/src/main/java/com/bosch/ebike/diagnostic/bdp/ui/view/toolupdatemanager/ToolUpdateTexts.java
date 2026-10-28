package com.bosch.ebike.diagnostic.bdp.ui.view.toolupdatemanager;

import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import javafx.beans.binding.StringBinding;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Bundle(tag = "diagnostic", prefix = "LoginStateView")
@Metadata(
   mv = {1, 7, 1},
   k = 1,
   xi = 48,
   d1 = "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0004",
   d2 = {
         "Lcom/bosch/ebike/diagnostic/bdp/ui/view/toolupdatemanager/ToolUpdateTexts;",
         "Lcom/bosch/ebike/diagnostic/base/ui/i18n/TextProperties;",
         "youAreNotLoggedIn",
         "Ljavafx/beans/binding/StringBinding;",
         "bdp-ui"
   }
)
public interface ToolUpdateTexts extends TextProperties {
   @NotNull
   StringBinding youAreNotLoggedIn();
}
