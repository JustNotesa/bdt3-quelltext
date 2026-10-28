package com.bosch.ebike.diagnostic.bdp.ui.view.servicechecklist;

import com.bosch.ebike.diagnostic.base.ui.i18n.BdPropertiesFactory;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.translation.SharedProperties;
import com.bosch.ebike.diagnostic.bdp.ui.service.productname.DiagnosableProductNameProvider;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategory;
import com.bosch.ebike.diagnostic.data.serviceinspection.InspectionCategoryType;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceAction;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceActionResult;
import com.bosch.ebike.diagnostic.data.serviceinspection.ServiceInspectionResult;
import com.google.inject.Inject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

public class InspectionListModelHelper {
   @Inject
   DiagnosableProductNameProvider diagnosableProductNameProvider;
   @Inject
   private InspectionActions inspectionActions;
   @Inject
   private BdPropertiesFactory propertiesFactory;
   @Inject
   private SharedProperties sharedProperties;
   private InspectionCategoryModelFactory categoryModelFactory;

   public Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> createEmptyList(List<InspectionCategory> categories) {
      ArrayList<InspectionCategoryModel> categoryArrayList = new ArrayList<>();
      InspectionCategoryModel category = this.getCategoryModelFactory().createInstanceFor(InspectionCategoryType.MISC, null, null);
      categoryArrayList.add(category);
      categoryArrayList.addAll(this.handleBikeCategories(categories));
      categoryArrayList.sort(Comparator.comparing(InspectionCategoryModel::getType));
      return this.inspectionActions.getChecklistForCategories(categoryArrayList);
   }

   public Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> updateInspectionList(
      List<InspectionCategory> categories, Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> existingList
   ) {
      ArrayList<InspectionCategoryModel> connectedCategories = new ArrayList<>(this.handleBikeCategories(categories));
      List<InspectionCategory> previouslyConnectedCategories = new ArrayList<>(existingList.keySet())
         .stream()
         .map(InspectionCategoryModel::getCategory)
         .toList();
      List<InspectionCategoryModel> addedCategories = new ArrayList<>();

      for (InspectionCategoryModel categoryModel : connectedCategories) {
         Optional<InspectionCategory> existingCategory = previouslyConnectedCategories.stream()
            .filter(previous -> this.inspectionCategoriesAreEqualIgnoringName(previous, categoryModel.getCategory()))
            .findAny();
         if (existingCategory.isEmpty()) {
            addedCategories.add(categoryModel);
         } else {
            if (!Objects.equals(existingCategory.get().getCategoryName(), categoryModel.getCategory().getCategoryName())) {
               existingCategory.get().setCategoryName(categoryModel.getCategory().getCategoryName());
            }

            if (!Objects.equals(existingCategory.get().getTypeVariant(), categoryModel.getCategory().getTypeVariant())) {
               existingCategory.get().setTypeVariant(categoryModel.getCategory().getTypeVariant());
            }
         }
      }

      Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> checklistForAddedCategories = this.inspectionActions
         .getChecklistForCategories(addedCategories);
      checklistForAddedCategories.putAll(existingList);
      categories.forEach(
         category -> existingList.keySet()
            .stream()
            .filter(it -> Objects.equals(category, it.getCategory()))
            .findAny()
            .ifPresent(model -> model.rebindDisplayText(this.categoryModelFactory.getTextForInspectionCategory(category)))
      );
      return checklistForAddedCategories;
   }

   private boolean inspectionCategoriesAreEqualIgnoringName(InspectionCategory left, InspectionCategory right) {
      return Objects.equals(left.getType(), right.getType()) && Objects.equals(left.getSerialNumber(), right.getSerialNumber());
   }

   public Map<InspectionCategoryModel, Map<ServiceAction, InspectionAction>> createListFromResult(ServiceInspectionResult inspectionResult) {
      Map<InspectionCategory, Map<ServiceAction, ServiceActionResult>> categoryMap = inspectionResult.getInspections();
      InspectionCategoryModelFactory categoryFactory = new InspectionCategoryModelFactory(this.propertiesFactory, this.sharedProperties);
      return categoryMap.entrySet().stream().map(entry -> {
         InspectionCategoryModel categoryModel = categoryFactory.createInstanceFor(entry.getKey());
         return new Pair<>(categoryModel, new TreeMap<>(this.mapActionResults(entry.getValue())));
      }).collect(Collectors.toMap(Pair::getFirst, Pair::getSecond, (a1, a2) -> a2, LinkedHashMap::new));
   }

   @NotNull
   private Map<ServiceAction, InspectionAction> mapActionResults(Map<ServiceAction, ServiceActionResult> actionResultMap) {
      return actionResultMap.entrySet().stream().map(resultsEntry -> {
         ServiceAction serviceAction = resultsEntry.getKey();
         ServiceActionResult actionResult = resultsEntry.getValue();
         InspectionAction inspectionAction = this.inspectionActions.getInspectionAction(serviceAction);
         inspectionAction.setResult(actionResult);
         return new Pair<>(serviceAction, inspectionAction);
      }).collect(Collectors.toMap(Pair::getFirst, Pair::getSecond, (a1, a2) -> a2, LinkedHashMap::new));
   }

   private List<InspectionCategoryModel> handleBikeCategories(List<InspectionCategory> components) {
      return components.stream().map(this::toInspectionCategory).filter(it -> it.getCategory().getSerialNumber() != null).collect(Collectors.toList());
   }

   @NotNull
   private InspectionCategoryModel toInspectionCategory(InspectionCategory inspectionCategory) {
      return this.getCategoryModelFactory().createInstanceFor(inspectionCategory);
   }

   private InspectionCategoryModelFactory getCategoryModelFactory() {
      if (this.categoryModelFactory == null) {
         this.categoryModelFactory = new InspectionCategoryModelFactory(this.propertiesFactory, this.sharedProperties);
      }

      return this.categoryModelFactory;
   }
}
