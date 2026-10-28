package com.bosch.ebike.diagnostic.bdp.ui.data.configuration;

import com.bosch.ebike.diagnostic.base.ui.control.BdText;
import com.bosch.ebike.diagnostic.bdp.ui.common.control.details.BdDetail;
import com.bosch.ebike.diagnostic.bdp.ui.data.BikeDataI18n;
import com.bosch.ebike.diagnostic.bdp.ui.data.detail.Detail;
import com.google.inject.Provider;
import java.util.Comparator;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.beans.binding.StringBinding;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class DataComparer<T, DI18N extends BikeDataI18n<T>> {
   private static final Logger LOGGER = LoggerFactory.getLogger(DataComparer.class);
   private static final double WRAPPING_WIDTH = 100.0;
   public static final String CHANGES_SUB_CONTENT_STYLE_CLASS = "bd-bike-transfer-view--config-changes-sub-content";
   public static final String CHANGES_DIFFERENCE_STYLE_CLASS = "bd-bike-transfer-view--config-changes-difference";
   private static final double ARROW_COLUMN_WIDTH = 50.0;
   private static final double VALUE_COLUMN_WIDTH = 100.0;
   private static final String ARROW_STRING = "->";
   protected final Provider<DI18N> delegateProvider;

   public static void compareValuesAndAddToChangesIfDifferent(
      ObservableList<DataComparer.BdDetailChanged<?>> changes, StringBinding label, String oldValue, String newValue
   ) {
      if (!Objects.equals(oldValue, newValue)) {
         BdDetail<String> oldDetail = new BdDetail<>(label, oldValue, oldValue);
         BdDetail<String> newDetail = new BdDetail<>(label, newValue, newValue);
         changes.add(new DataComparer.BdDetailChanged<>(oldDetail, newDetail));
      }
   }

   public static void addChangeEntriesToParentBox(ObservableList<DataComparer.BdDetailChanged<?>> changeList, VBox parentBox, Pos alignment) {
      for (DataComparer.BdDetailChanged<?> bdDetailChanged : changeList) {
         VBox transferChangesArea = new VBox();
         transferChangesArea.setAlignment(alignment);
         transferChangesArea.getStyleClass().add("bd-bike-transfer-view--config-changes-sub-content");
         transferChangesArea.getChildren().add(new BdText(bdDetailChanged.getOldBdDetail().keyProperty().getValue()));
         GridPane transferChangedGrid = new GridPane();
         transferChangedGrid.setAlignment(alignment);
         transferChangedGrid.getStyleClass().add("bd-bike-transfer-view--config-changes-difference");
         BdText oldValue = new BdText(bdDetailChanged.getOldBdDetail().getDisplayValue());
         oldValue.setId("txtOldValue" + changeList.indexOf(bdDetailChanged));
         BdText newValue = new BdText(bdDetailChanged.getNewBdDetail().getDisplayValue());
         newValue.setId("txtNewValue" + changeList.indexOf(bdDetailChanged));
         BdText arrow = new BdText("->");
         ColumnConstraints valueColumnConstraintWidth1 = new ColumnConstraints(100.0);
         ColumnConstraints valueColumnConstraintWidth2 = new ColumnConstraints(100.0);
         valueColumnConstraintWidth1.setHalignment(alignment.getHpos());
         valueColumnConstraintWidth2.setHalignment(alignment.getHpos());
         TextAlignment textAlignment = alignmentToTextAlignment(alignment);
         oldValue.setTextAlignment(textAlignment);
         newValue.setTextAlignment(textAlignment);
         oldValue.setWrappingWidth(100.0);
         newValue.setWrappingWidth(100.0);
         ColumnConstraints arrowColumnConstraintWidth = new ColumnConstraints(50.0);
         arrowColumnConstraintWidth.setHalignment(HPos.CENTER);
         transferChangedGrid.getColumnConstraints().add(0, valueColumnConstraintWidth1);
         transferChangedGrid.getColumnConstraints().add(1, arrowColumnConstraintWidth);
         transferChangedGrid.getColumnConstraints().add(2, valueColumnConstraintWidth2);
         transferChangedGrid.addColumn(0, oldValue);
         transferChangedGrid.addColumn(1, arrow);
         transferChangedGrid.addColumn(2, newValue);
         transferChangedGrid.getRowConstraints().add(0, new RowConstraints());
         transferChangesArea.getChildren().add(transferChangedGrid);
         parentBox.getChildren().add(transferChangesArea);
      }
   }

   private static TextAlignment alignmentToTextAlignment(Pos alignment) {
      if (alignment != null && alignment.getHpos() != null) {
         switch (alignment.getHpos()) {
            case LEFT:
               return TextAlignment.LEFT;
            case RIGHT:
               return TextAlignment.RIGHT;
            case CENTER:
               return TextAlignment.CENTER;
            default:
               LOGGER.error("Unexpected value: {}", alignment.getHpos());
               return TextAlignment.LEFT;
         }
      } else {
         return TextAlignment.LEFT;
      }
   }

   protected DataComparer(Provider<DI18N> delegateProvider) {
      this.delegateProvider = delegateProvider;
   }

   public ObservableList<DataComparer.BdDetailChanged<?>> compare(T cOld, T cNew) {
      return this.compare(it -> true, cOld, cNew);
   }

   public ObservableList<DataComparer.BdDetailChanged<?>> compare(Predicate<Detail<?>> detailFilter, T cOld, T cNew) {
      return this.doCompare(detailFilter, cOld, cNew)
         .sorted(Comparator.comparing(change -> change.getOldBdDetail().keyProperty().get(), String.CASE_INSENSITIVE_ORDER))
         .collect(Collectors.toCollection(FXCollections::observableArrayList));
   }

   protected Stream<? extends DataComparer.BdDetailChanged<?>> doCompare(Predicate<Detail<?>> detailFilter, T cOld, T cNew) {
      DI18N dOld = this.get18nInstance(cOld);
      DI18N dNew = this.get18nInstance(cNew);
      return dOld.getDetailsMap()
         .keySet()
         .stream()
         .filter(detailFilter)
         .map(key -> this.getBdDetailChanged(dOld, dNew, (Detail<T>)key))
         .filter(Objects::nonNull);
   }

   @Nullable
   private <T> DataComparer.BdDetailChanged<T> getBdDetailChanged(DI18N dOld, DI18N dNew, Detail<T> key) {
      BdDetail<T> oldDetail = dOld.getDetail(key);
      BdDetail<T> newDetail = dNew.getDetail(key);
      T oldValue = oldDetail.getValue();
      T newValue = newDetail.getValue();
      return !Objects.equals(oldValue, newValue) ? new DataComparer.BdDetailChanged<>(oldDetail, newDetail) : null;
   }

   protected DI18N get18nInstance(T c) {
      DI18N data = this.delegateProvider.get();
      data.setData(c);
      return data;
   }

   public static class BdDetailChanged<T> {
      private final BdDetail<T> oldBdDetail;
      private final BdDetail<T> newBdDetail;

      public BdDetailChanged(BdDetail<T> oldBdDetail, BdDetail<T> newBdDetail) {
         this.oldBdDetail = oldBdDetail;
         this.newBdDetail = newBdDetail;
      }

      public BdDetail<T> getOldBdDetail() {
         return this.oldBdDetail;
      }

      public BdDetail<T> getNewBdDetail() {
         return this.newBdDetail;
      }

      @Override
      public boolean equals(Object o) {
         if (this == o) {
            return true;
         } else if (!(o instanceof DataComparer.BdDetailChanged<?> that)) {
            return false;
         } else if (this.getOldBdDetail() != null ? this.getOldBdDetail().equals(that.getOldBdDetail()) : that.getOldBdDetail() == null) {
            return this.getNewBdDetail() != null ? this.getNewBdDetail().equals(that.getNewBdDetail()) : that.getNewBdDetail() == null;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         int result = this.getOldBdDetail() != null ? this.getOldBdDetail().hashCode() : 0;
         return 31 * result + (this.getNewBdDetail() != null ? this.getNewBdDetail().hashCode() : 0);
      }

      @Override
      public String toString() {
         return new StringJoiner(", ", DataComparer.BdDetailChanged.class.getSimpleName() + "[", "]")
            .add("oldBdDetail=" + this.oldBdDetail)
            .add("newBdDetail=" + this.newBdDetail)
            .toString();
      }
   }
}
