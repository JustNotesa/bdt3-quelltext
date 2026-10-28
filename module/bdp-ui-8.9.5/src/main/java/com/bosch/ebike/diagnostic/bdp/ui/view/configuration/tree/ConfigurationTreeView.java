package com.bosch.ebike.diagnostic.bdp.ui.view.configuration.tree;

import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationFolderKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSet;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.application.configuration.ConfigurationSetKt;
import com.bosch.ebike.diagnostic.base.domain.framework.bus.addresses.persistence.DatabaseObject;
import com.bosch.ebike.diagnostic.base.domain.framework.datamodel.db.configuration.ConfigurationData;
import com.bosch.ebike.diagnostic.base.ui.i18n.Bundle;
import com.bosch.ebike.diagnostic.base.ui.i18n.TextProperties;
import com.bosch.ebike.diagnostic.bdp.ui.common.contract.popup.BdPopupControl;
import com.bosch.ebike.diagnostic.bdp.ui.common.util.UiThreadDispatcher;
import com.bosch.ebike.diagnostic.bdp.ui.contract.progress.ProgressSpinnerTexts;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.BrandItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeCellActions;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ConfigurationTreeItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FilterItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.FolderItem;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ProductionConfiguration;
import com.bosch.ebike.diagnostic.bdp.ui.data.configuration.ReleaseSetItem;
import com.bosch.ebike.diagnostic.bdp.ui.popup.provider.ErrorDialogPopup;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationBrowserMode;
import com.bosch.ebike.diagnostic.bdp.ui.view.configuration.browser.ConfigurationClipboard;
import com.bosch.ebike.diagnostic.common.common.ErrorResult;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.ExceptionThrown;
import com.bosch.ebike.diagnostic.common.common.ErrorResult.InvalidArgument;
import com.bosch.ebike.diagnostic.common.common.concurrent.support.ThreadDispatcher;
import com.bosch.ebike.diagnostic.common.common.either.Either;
import com.bosch.ebike.diagnostic.common.common.either.EitherUtils;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress;
import com.bosch.ebike.diagnostic.common.common.util.SubscribableProgress.SubscribableProgressChain;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javafx.application.Platform;
import javafx.beans.binding.StringBinding;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ListProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyListProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleListProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConfigurationTreeView extends TreeView<ConfigurationTreeItem> {
   private static final Logger LOGGER = LoggerFactory.getLogger(ConfigurationTreeView.class);
   private final ListProperty<ProductionConfiguration> selectedConfigurations = new SimpleListProperty<>(FXCollections.observableList(new ArrayList<>()));
   private final ObjectProperty<ConfigurationTreeViewModel> modelProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<Consumer<ConfigurationTreeItem>> deleteAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> showProductionContainerDetailsAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Runnable> exportAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Consumer<ConfigurationTreeItem>> releaseForProductionAction = new SimpleObjectProperty<>();
   private final ObjectProperty<Consumer<ConfigurationTreeItem>> retractFromProductionAction = new SimpleObjectProperty<>();
   private final BooleanProperty adaptableProperty = new SimpleBooleanProperty(false);
   private final BooleanProperty newFolderFeatureVisible = new SimpleBooleanProperty(false);
   private TableSelectionModel tableSelectionModel;
   private ConfigurationTreeViewTexts translation;
   private ErrorDialogPopup.DeleteBrandErrorTexts deleteBrandErrorTexts;
   protected ConfigurationTreeViewInjections injections;
   private ThreadDispatcher<Void> modelUpdateDispatcher;
   private ConfigurationTreeView.MoveConfigurationTexts moveConfigurationTexts;
   private ConfigurationTreeView.CopyConfigurationTexts copyConfigurationTexts;
   private UiThreadDispatcher<Pair<TreeItem<ConfigurationTreeItem>, Deque<String>>> rootItemLastStepDispatcher;
   private final AtomicInteger pausingUpdates = new AtomicInteger(0);
   private volatile boolean updateModelDuringPause = false;
   private volatile boolean updateSelectedConfigurationsDuringPause = false;

   public BooleanProperty adaptableProperty() {
      return this.adaptableProperty;
   }

   public void setAdaptable(boolean adaptable) {
      this.adaptableProperty.set(adaptable);
   }

   public boolean isAdaptable() {
      return this.adaptableProperty.get();
   }

   public ConfigurationTreeView() {
      this.init();
   }

   public void setInjections(ConfigurationTreeViewInjections injections) {
      this.injections = injections;
      this.modelUpdateDispatcher = new ThreadDispatcher<>(it -> injections.getTaskFactory().create(it::run).execute(), nul -> this.updateModel());
      this.rootItemLastStepDispatcher = injections.getUiThreadDispatcherProvider().get();
      this.rootItemLastStepDispatcher.setCallback(this::doUpdateRootItemLastStep);
      injections.getConfigurationTreeManager().registerActionCallbacks(this::pauseUpdates, this::resumeUpdates);
      this.newFolderFeatureVisible.set(true);
   }

   public ReadOnlyListProperty<ProductionConfiguration> selectedConfigurations() {
      return this.selectedConfigurations;
   }

   public ConfigurationClipboard getClipboard() {
      return this.injections.getClipboard();
   }

   void copyToClipboard(TreeItem<ConfigurationTreeItem> item) {
      this.getClipboard().setItem(item, false);
      this.refresh();
   }

   void cutToClipboard(TreeItem<ConfigurationTreeItem> item) {
      this.getClipboard().setItem(item, true);
      this.refresh();
   }

   boolean isItemInClipboard(TreeItem<ConfigurationTreeItem> item) {
      return item != null && item.equals(this.getClipboard().getItem());
   }

   boolean isItemOrParentInClipboard(TreeItem<ConfigurationTreeItem> item) {
      if (item != null) {
         if (this.isItemInClipboard(item)) {
            return true;
         }

         for (TreeItem<ConfigurationTreeItem> parent = item.getParent(); parent != null; parent = parent.getParent()) {
            if (this.isItemInClipboard(parent)) {
               return true;
            }
         }
      }

      return false;
   }

   protected boolean isItemInClipboardClipped(TreeItem<ConfigurationTreeItem> item) {
      return this.isItemInClipboard(item) && this.getClipboard().isCut();
   }

   protected boolean isItemOrParentInClipboardClipped(TreeItem<ConfigurationTreeItem> item) {
      if (this.isItemInClipboardClipped(item)) {
         return true;
      }

      for (TreeItem<ConfigurationTreeItem> parent = item.getParent(); parent != null; parent = parent.getParent()) {
         if (this.isItemInClipboardClipped(parent)) {
            return true;
         }
      }

      return false;
   }

   protected boolean isClipboardEmpty() {
      return this.getClipboard().isEmpty();
   }

   public SubscribableProgress pasteClipboardContentAsyncAndShowPopup(TreeItem<ConfigurationTreeItem> target) {
      SubscribableProgress result = new SubscribableProgress();
      this.injections.getTaskFactory().createFromSupplier(() -> {
         this.tableSelectionModel.clearSelection();
         if (this.getClipboard().isCut()) {
            SubscribableProgress moveClipboardProgress = this.moveClipboardContentAsync(target);
            SubscribableProgressChain overallProgress = new SubscribableProgressChain(moveClipboardProgress, 0.5, () -> this.getModel().synchronizeDatabase());
            this.showPopup(this.injections.getPropertiesFactory().createTextProperties(ConfigurationTreeView.MoveConfigurationTexts.class), overallProgress);
            return overallProgress;
         } else {
            SubscribableProgress moveClipboardProgress = this.copyClipboardContentAsync(target);
            SubscribableProgressChain overallProgress = new SubscribableProgressChain(moveClipboardProgress, 0.5, () -> this.getModel().synchronizeDatabase());
            this.showPopup(this.injections.getPropertiesFactory().createTextProperties(ConfigurationTreeView.CopyConfigurationTexts.class), overallProgress);
            return overallProgress;
         }
      }).onDone((subscribableProgress, throwable) -> {
         if (subscribableProgress != null) {
            subscribableProgress.subscribeAndReadCompleted(result::setCompleted);
            subscribableProgress.subscribeAndReadAborted(result::setAbortedReason);
         } else if (throwable != null) {
            result.setAbortedReason(new ExceptionThrown(throwable));
         }
      }).execute();
      return result;
   }

   protected SubscribableProgress moveClipboardContentAsync(TreeItem<ConfigurationTreeItem> target) {
      TreeItem<ConfigurationTreeItem> folder = this.getClipboard().getItem();
      SubscribableProgress progress;
      if (folder != null && folder.getValue() instanceof FolderItem) {
         progress = SubscribableProgress.fromEitherFuture(
            this.moveFolderAsync(folder, target).whenComplete((it, unused) -> it.handleRight(f -> this.selectItemByPath(f.toPathString())))
         );
      } else {
         List<ProductionConfiguration> configurations = new ArrayList<>(this.getClipboard().getConfigurations());
         if (!configurations.isEmpty()) {
            progress = SubscribableProgress.fromFuture(
               this.moveConfigurationsAsync(configurations, target)
                  .whenComplete((ids, unused) -> this.tableSelectionModel.selectConfigurationsById((List<Long>)ids))
            );
         } else {
            progress = SubscribableProgress.completed();
         }
      }

      this.getClipboard().clear();
      return progress;
   }

   public void moveConfigurationsAsyncAndShowPopup(List<ProductionConfiguration> configurations, TreeItem<ConfigurationTreeItem> target) {
      CompletableFuture<List<Long>> moveConfigProgress = this.moveConfigurationsAsync(configurations, target);
      SubscribableProgressChain overallProgress = new SubscribableProgressChain(
         SubscribableProgress.fromFuture(moveConfigProgress), 0.5, () -> this.getModel().synchronizeDatabase()
      );
      this.showPopup(this.injections.getPropertiesFactory().createTextProperties(ConfigurationTreeView.MoveConfigurationTexts.class), overallProgress);
   }

   protected CompletableFuture<List<Long>> moveConfigurationsAsync(List<ProductionConfiguration> configurations, TreeItem<ConfigurationTreeItem> target) {
      if (target.getValue() instanceof FolderItem) {
         FolderItem folderItem = (FolderItem)target.getValue();
         ConfigurationTreeItem configSetFolder = folderItem.getRoot(2);
         if (configSetFolder instanceof ReleaseSetItem) {
            Long configSetId = ((ReleaseSetItem)configSetFolder).getDbId();
            CompletableFuture<List<Long>> resultFuture = new CompletableFuture<>();
            this.injections
               .getTaskFactory()
               .create(
                  () -> {
                     Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> results = this.injections
                        .getConfigurationTreeManager()
                        .moveConfigurations(configurations, folderItem, configSetId);
                     this.injections
                        .getBulkOperationUiInteraction()
                        .showRetryPopup(
                           results,
                           this.getMoveConfigurationTexts().failure(),
                           () -> {},
                           this.injections.getBulkOperationUiInteraction().getTranslation().databaseSynchronised()
                        );
                     this.injections
                        .getUiExecutor()
                        .execute(
                           () -> {
                              this.selectTreeItem(target);
                              this.updateSelectedConfigurations();
                              this.refresh();
                              resultFuture.complete(
                                 results.values()
                                    .stream()
                                    .filter(Either::isRight)
                                    .map(Either::getRight)
                                    .map(DatabaseObject::getDbId)
                                    .collect(Collectors.toList())
                              );
                           }
                        );
                  }
               )
               .execute();
            return resultFuture;
         }
      }

      return CompletableFuture.completedFuture(List.of());
   }

   protected CompletableFuture<Either<ErrorResult, FolderItem>> moveFolderAsync(
      TreeItem<ConfigurationTreeItem> folderItem, TreeItem<ConfigurationTreeItem> targetParentFolderItem
   ) {
      return this.moveFolderAsync(folderItem.getValue(), targetParentFolderItem);
   }

   protected CompletableFuture<Either<ErrorResult, FolderItem>> moveFolderAsync(
      ConfigurationTreeItem folder, TreeItem<ConfigurationTreeItem> targetParentFolderItem
   ) {
      ConfigurationTreeItem targetParentFolder = targetParentFolderItem.getValue();
      ConfigurationTreeItem configSetFolder = targetParentFolder.getRoot(2);
      if (folder instanceof FolderItem
         && configSetFolder instanceof ReleaseSetItem
         && targetParentFolder instanceof FolderItem
         && !folder.equals(targetParentFolder)
         && !folder.isParentOf(targetParentFolder)) {
         CompletableFuture<Either<ErrorResult, FolderItem>> resultFuture = new CompletableFuture<>();
         this.injections
            .getTaskFactory()
            .createFromSupplier(
               () -> {
                  Long configSetId = ((ReleaseSetItem)configSetFolder).getDbId();
                  return this.getModel()
                     .getOrCreateFolder((FolderItem)targetParentFolder, folder.getName())
                     .observeRight(
                        targetFolder -> {
                           Map<ProductionConfiguration, Either<ErrorResult, Unit>> results = this.injections
                              .getConfigurationTreeManager()
                              .moveFolder(folder, configSetId, targetFolder);
                           this.injections
                              .getBulkOperationUiInteraction()
                              .showRetryPopup(
                                 results,
                                 this.getMoveConfigurationTexts().failure(),
                                 () -> {},
                                 this.injections.getBulkOperationUiInteraction().getTranslation().databaseSynchronised(),
                                 it -> true
                              );
                        }
                     );
               }
            )
            .onDoneUI((result, e) -> {
               result.handle(EitherUtils.log(LOGGER, "Error creating folder"), targetFolder -> {
                  this.selectItemByPath(targetFolder.toPathString());
                  this.updateSelectedConfigurations();
               });
               resultFuture.complete(result);
               this.requestFocus();
            })
            .execute();
         return resultFuture;
      } else {
         return CompletableFuture.completedFuture(Either.left(InvalidArgument.INSTANCE));
      }
   }

   private void showPopup(ProgressSpinnerTexts texts, SubscribableProgress progress) {
      BdPopupControl<Void> popup = this.injections.getPopupProvider().getConfigurationProgressSpinner(texts, progress);
      popup.show();
   }

   private ConfigurationTreeView.MoveConfigurationTexts getMoveConfigurationTexts() {
      if (this.moveConfigurationTexts == null) {
         this.moveConfigurationTexts = this.injections.getPropertiesFactory().createTextProperties(ConfigurationTreeView.MoveConfigurationTexts.class);
      }

      return this.moveConfigurationTexts;
   }

   private ConfigurationTreeView.CopyConfigurationTexts getCopyConfigurationTexts() {
      if (this.copyConfigurationTexts == null) {
         this.copyConfigurationTexts = this.injections.getPropertiesFactory().createTextProperties(ConfigurationTreeView.CopyConfigurationTexts.class);
      }

      return this.copyConfigurationTexts;
   }

   private void updateSelectionAfterBulkOperation(TreeItem<ConfigurationTreeItem> target, SubscribableProgress progress) {
      this.injections.getUiExecutor().execute(() -> {
         this.refresh();
         target.getValue().setExpanded(true);
         this.selectTreeItem(target);
         if (progress != null) {
            progress.setCompleted(true);
         }
      });
   }

   protected SubscribableProgress copyClipboardContentAsync(TreeItem<ConfigurationTreeItem> target) {
      TreeItem<ConfigurationTreeItem> sourceTreeItem = this.getClipboard().getItem();
      ConfigurationTreeItem sourceFolder = sourceTreeItem != null ? sourceTreeItem.getValue() : null;
      if (sourceFolder instanceof FolderItem) {
         if (sourceFolder instanceof ReleaseSetItem) {
            List<ProductionConfiguration> configurations = ((ReleaseSetItem)sourceFolder).getConfigurationsCopy();
            ObservableList<TreeItem<ConfigurationTreeItem>> folders = sourceTreeItem.getChildren();
            Stream<SubscribableProgress> folderProgresses = folders.stream()
               .map(f -> SubscribableProgress.fromEitherFuture(this.copyFolderAsync(target, (TreeItem<ConfigurationTreeItem>)f)));
            SubscribableProgress configurationsProgress = SubscribableProgress.fromFuture(this.copyConfigurationsAsync(configurations, target));
            Stream<SubscribableProgress> allProgresses = Stream.concat(Stream.of(configurationsProgress), folderProgresses);
            return SubscribableProgress.chainDirect(allProgresses.collect(Collectors.toList()));
         } else {
            return SubscribableProgress.fromEitherFuture(
               this.copyFolderAsync(target, sourceTreeItem).whenComplete((it, unused) -> it.handleRight(f -> this.selectItemByPath(f.toPathString())))
            );
         }
      } else {
         ArrayList<ProductionConfiguration> configurations = new ArrayList<>(this.getClipboard().getConfigurations());
         return !configurations.isEmpty()
            ? SubscribableProgress.fromFuture(
               this.copyConfigurationsAsync(configurations, target)
                  .whenComplete((ids, unused) -> this.tableSelectionModel.selectConfigurationsById((List<Long>)ids))
            )
            : SubscribableProgress.completed();
      }
   }

   public void copyConfigurationsAsyncAndShowPopup(TreeItem<ConfigurationTreeItem> target, List<ProductionConfiguration> configurations) {
      this.tableSelectionModel.clearSelection();
      SubscribableProgress copyConfigProgress = SubscribableProgress.fromFuture(
         this.copyConfigurationsAsync(configurations, target).whenComplete((ids, unused) -> this.tableSelectionModel.selectConfigurationsById((List<Long>)ids))
      );
      SubscribableProgressChain overallProgress = new SubscribableProgressChain(copyConfigProgress, 0.5, () -> this.getModel().synchronizeDatabase());
      this.showPopup(this.injections.getPropertiesFactory().createTextProperties(ConfigurationTreeView.CopyConfigurationTexts.class), overallProgress);
   }

   protected CompletableFuture<List<Long>> copyConfigurationsAsync(List<ProductionConfiguration> configurations, TreeItem<ConfigurationTreeItem> target) {
      if (configurations.isEmpty()) {
         return CompletableFuture.completedFuture(List.of());
      }

      if (target.getValue() instanceof FolderItem) {
         FolderItem folderItem = (FolderItem)target.getValue();
         ConfigurationTreeItem releaseSetItem = folderItem.getRoot(2);
         if (releaseSetItem instanceof ReleaseSetItem) {
            ConfigurationSet configSet = ConfigurationSetKt.GetConfigurationSet(((ReleaseSetItem)releaseSetItem).getDbId());
            CompletableFuture<List<Long>> resultFuture = new CompletableFuture<>();
            this.injections
               .getTaskFactory()
               .createFromSupplier(
                  () -> {
                     Map<ProductionConfiguration, Either<ErrorResult, ConfigurationData>> results = this.injections
                        .getConfigurationTreeManager()
                        .copyConfigurations(configurations, folderItem, configSet);
                     this.injections
                        .getBulkOperationUiInteraction()
                        .showRetryPopup(
                           results,
                           this.getCopyConfigurationTexts().failure(),
                           () -> {},
                           this.injections.getBulkOperationUiInteraction().getTranslation().databaseSynchronised(),
                           it -> true
                        );
                     return results;
                  }
               )
               .onDoneUI(
                  (result, unused) -> {
                     this.refresh();
                     target.getValue().setExpanded(true);
                     this.selectTreeItem(target);
                     resultFuture.complete(
                        result.values().stream().filter(Either::isRight).map(Either::getRight).map(DatabaseObject::getDbId).collect(Collectors.toList())
                     );
                  }
               )
               .execute();
            return resultFuture;
         }
      }

      return CompletableFuture.completedFuture(List.of());
   }

   protected CompletableFuture<Either<ErrorResult, FolderItem>> copyFolderAsync(
      TreeItem<ConfigurationTreeItem> targetRootItem, TreeItem<ConfigurationTreeItem> folderItem
   ) {
      ConfigurationTreeItem folder = folderItem.getValue();
      ConfigurationTreeItem targetRoot = targetRootItem.getValue();
      return folder instanceof FolderItem && !folder.equals(targetRoot) && !folder.isParentOf(targetRoot)
         ? this.getModel().getOrCreateFolder((FolderItem)targetRoot, folderItem.getValue().getName()).mapRight(target -> {
            TreeItem<ConfigurationTreeItem> copyOrExisting = this.getOrCreateTreeItem(targetRootItem, target);
            CompletableFuture<List<Long>> ownProgress = this.copyConfigurationsAsync(((FolderItem)folder).getConfigurationsCopy(), copyOrExisting);
            List<CompletableFuture<?>> subProgresses = new ArrayList<>();
            subProgresses.add(ownProgress);
            folderItem.getChildren().forEach(treeItem -> subProgresses.add(this.copyFolderAsync(copyOrExisting, (TreeItem<ConfigurationTreeItem>)treeItem)));
            CompletableFuture<Either<ErrorResult, FolderItem>> resultFuture = new CompletableFuture<>();
            CompletableFuture<Void> subFuture = CompletableFuture.allOf(subProgresses.toArray(new CompletableFuture[0]));
            subFuture.whenComplete((unused, unused2) -> {
               this.updateSelectionAfterBulkOperation(targetRootItem, null);
               resultFuture.complete(Either.right(target));
            });
            return resultFuture;
         }).orElseGet(e -> CompletableFuture.completedFuture(Either.left(e)))
         : CompletableFuture.completedFuture(Either.left(InvalidArgument.INSTANCE));
   }

   @NotNull
   private TreeItem<ConfigurationTreeItem> getOrCreateTreeItem(TreeItem<ConfigurationTreeItem> targetRootItem, FolderItem target) {
      return targetRootItem.getChildren().stream().filter(it -> target.equals(it.getValue())).findAny().orElseGet(() -> {
         TreeItem<ConfigurationTreeItem> result = createTreeItem(target);
         this.addFolderToParent(result, targetRootItem);
         return result;
      });
   }

   private void addFolderToParent(TreeItem<ConfigurationTreeItem> folder, TreeItem<ConfigurationTreeItem> parent) {
      parent.getChildren().add(folder);
      if (parent.getValue() instanceof FolderItem) {
         ((FolderItem)parent.getValue()).addFolderItem((FolderItem)folder.getValue());
      }
   }

   public void addNewFolder(TreeItem<ConfigurationTreeItem> parentItem) {
      ConfigurationTreeItem parent = parentItem.getValue();
      if (parent instanceof FolderItem) {
         this.getModel()
            .getOrCreateFolder((FolderItem)parent, FolderItem.getCollisionFreeName(parentItem, this.getTranslation().newFolder().get()))
            .handle(this::showErrorCreatingFolderPopup, folderItem -> {
               TreeItem<ConfigurationTreeItem> folder = createTreeItem(folderItem);
               this.addFolderToParent(folder, parentItem);
               this.selectTreeItem(folder);
               folderItem.setRenameMode(true);
            });
      }
   }

   private void showErrorCreatingFolderPopup(ErrorResult e) {
      EitherUtils.log(LOGGER, e, "error creating folder");
      this.injections.getBulkOperationUiInteraction().showOtherErrorPopup(e, this.translation.errorCreatingFolder(), () -> {});
   }

   public void exportItem(TreeItem<ConfigurationTreeItem> item) {
      this.selectTreeItem(item);
      if (this.exportAction.get() != null) {
         this.exportAction.get().run();
      }
   }

   public void showProperties(TreeItem<ConfigurationTreeItem> item) {
      this.selectTreeItem(item);
      if (this.showProductionContainerDetailsAction.get() != null) {
         this.showProductionContainerDetailsAction.get().run();
      }
   }

   public void deleteItem(TreeItem<ConfigurationTreeItem> item) {
      this.selectTreeItem(item);
      if (this.deleteAction.get() != null) {
         this.deleteAction.get().accept(item.getValue());
      }
   }

   public void releaseForProduction(TreeItem<ConfigurationTreeItem> item) {
      this.selectTreeItem(item);
      if (this.releaseForProductionAction.get() != null) {
         this.releaseForProductionAction.get().accept(item.getValue());
      }
   }

   public void retractFromProduction(TreeItem<ConfigurationTreeItem> item) {
      this.selectTreeItem(item);
      if (this.retractFromProductionAction.get() != null) {
         this.retractFromProductionAction.get().accept(item.getValue());
      }
   }

   final List<TreeItem<ConfigurationTreeItem>> collectAllChildren(TreeItem<ConfigurationTreeItem> parent) {
      List<TreeItem<ConfigurationTreeItem>> children = new ArrayList<>(parent.getChildren());

      for (TreeItem<ConfigurationTreeItem> child : parent.getChildren()) {
         children.addAll(this.collectAllChildren(child));
      }

      return children;
   }

   private void init() {
      this.getStyleClass().add("configuration-tree-view");
      this.setEditable(false);
      this.editableProperty().addListener((obs, prev, curr) -> {
         throw new RuntimeException("Please do use adaptable property instead");
      });
      this.getSelectionModel().selectedItemProperty().addListener((obs, prev, curr) -> this.updateSelectedConfigurations());
      this.setCellFactory(item -> {
         ConfigurationTreeCell result = new ConfigurationTreeCell(this.getTranslation(), this.getDeleteBrandErrorTexts());
         result.newFolderFeatureVisibleProperty().bind(this.newFolderFeatureVisible);
         return result;
      });
      this.addModelPropertyListener();
      if (this.modelProperty.get() != null) {
         this.modelProperty.get().setOnModelChange(this::updateModel);
      }

      this.adaptableProperty().addListener((observable, oldValue, newValue) -> this.updateModel());
      this.addKeyPressedAndKeyReleasedEventFilters();
   }

   private void addKeyPressedAndKeyReleasedEventFilters() {
      this.addEventFilter(KeyEvent.KEY_PRESSED, keyEvent -> {
         TreeItem<ConfigurationTreeItem> selectedItem = this.getSelectionModel().selectedItemProperty().get();
         if (selectedItem != null) {
            ConfigurationTreeCellActions cellActions = selectedItem.getValue().getCellActions();
            if (cellActions != null && cellActions.renameModeProperty().get()) {
               return;
            }

            if (!this.getModel().isOemWorker()) {
               this.onDeleteKeyEvent(keyEvent, selectedItem);
               if (this.newFolderFeatureVisible.get()) {
                  this.onControlShiftAndNKeyEvent(keyEvent, selectedItem);
                  this.onF2KeyEvent(keyEvent, selectedItem, cellActions);
               }
            }

            this.onKeyCodeSpaceKeyEvent(keyEvent, selectedItem);
            this.onShiftAndF10KeyEvent(keyEvent, cellActions);
         }
      });
   }

   private void onDeleteKeyEvent(KeyEvent keyEvent, TreeItem<ConfigurationTreeItem> selectedItem) {
      if (KeyCode.DELETE == keyEvent.getCode()) {
         this.deleteItem(selectedItem);
      }
   }

   private void onF2KeyEvent(KeyEvent keyEvent, TreeItem<ConfigurationTreeItem> selectedItem, @Nullable ConfigurationTreeCellActions cellActions) {
      if (cellActions != null
         && KeyCode.F2 == keyEvent.getCode()
         && selectedItem.getValue() instanceof FolderItem
         && !(selectedItem.getValue() instanceof ReleaseSetItem)) {
         cellActions.setRenameMode(true);
      }
   }

   private void onControlShiftAndNKeyEvent(KeyEvent keyEvent, TreeItem<ConfigurationTreeItem> selectedItem) {
      if (keyEvent.isControlDown() && keyEvent.isShiftDown() && KeyCode.N == keyEvent.getCode()) {
         this.addNewFolder(selectedItem);
      }
   }

   private void onShiftAndF10KeyEvent(KeyEvent keyEvent, @Nullable ConfigurationTreeCellActions cellActions) {
      if (cellActions != null && keyEvent.isShiftDown() && KeyCode.F10 == keyEvent.getCode()) {
         cellActions.showContextMenu(true);
      }
   }

   private void onKeyCodeSpaceKeyEvent(KeyEvent keyEvent, TreeItem<ConfigurationTreeItem> selectedItem) {
      if (KeyCode.SPACE == keyEvent.getCode()) {
         selectedItem.getValue().setExpanded(!selectedItem.getValue().isExpanded());
         keyEvent.consume();
      }
   }

   private void addModelPropertyListener() {
      this.modelProperty.addListener((observable, oldValue, newValue) -> {
         if (oldValue != null) {
            oldValue.setOnModelChange(null);
         }

         if (newValue != null) {
            newValue.setOnModelChange(this::updateModel);
         }

         this.updateModel();
      });
   }

   private synchronized void updateRootItem() {
      if (this.getModel() != null && this.getModel().getRoot() != null) {
         TreeItem<ConfigurationTreeItem> oldSelected = this.getSelectionModel().getSelectedItem();
         ArrayDeque<String> oldPath = new ArrayDeque<>();

         while (oldSelected != null) {
            oldPath.push(oldSelected.getValue().getName());
            oldSelected = oldSelected.getParent();
         }

         if (!oldPath.isEmpty()) {
            oldPath.pop();
         }

         TreeItem<ConfigurationTreeItem> rootItem = createTreeItem(this.getModel().getRoot());
         this.setShowRoot(false);
         if (Platform.isFxApplicationThread()) {
            this.doUpdateRootItemLastStep(new Pair<>(rootItem, oldPath));
         } else {
            this.rootItemLastStepDispatcher.callOnThread(new Pair<>(rootItem, oldPath));
         }
      } else {
         this.setRoot(null);
      }
   }

   private synchronized void doUpdateRootItemLastStep(Pair<TreeItem<ConfigurationTreeItem>, Deque<String>> rootItemAndPath) {
      TreeItem<ConfigurationTreeItem> rootItem = rootItemAndPath.getFirst();
      Deque<String> path = rootItemAndPath.getSecond();
      boolean selected = false;
      TreeItem<ConfigurationTreeItem> firstFilterItem = null;

      for (FilterItem filter : this.getModel().getRoot().getFilters()) {
         TreeItem<ConfigurationTreeItem> filterItem = this.createFilterItem(filter);
         rootItem.getChildren().add(filterItem);
         if (!selected) {
            firstFilterItem = filterItem;
            selected = true;
         }
      }

      List<TreeItem<ConfigurationTreeItem>> sortedList = this.getModel()
         .getRoot()
         .getBrandsCopy()
         .stream()
         .map(this::createBrandItem)
         .sorted(Comparator.comparing(item -> item.getValue().getName(), String.CASE_INSENSITIVE_ORDER))
         .toList();
      rootItem.getChildren().addAll(sortedList);
      this.setRoot(rootItem);
      this.selectItemByPath(rootItem, path, firstFilterItem);
   }

   private void selectItemByPath(String path) {
      TreeItem<ConfigurationTreeItem> rootItem = this.getRoot();
      ArrayDeque<String> pathDeque = new ArrayDeque<>(List.of(ConfigurationFolderKt.normalize(path).split("/")));
      this.selectItemByPath(rootItem, pathDeque, null);
   }

   private void selectItemByPath(TreeItem<ConfigurationTreeItem> rootItem, Deque<String> path, TreeItem<ConfigurationTreeItem> firstFilterItem) {
      TreeItem<ConfigurationTreeItem> itemToSelect = rootItem;

      while (!path.isEmpty()) {
         String name = path.pop();
         TreeItem<ConfigurationTreeItem> newItemToSelect = itemToSelect.getChildren()
            .stream()
            .filter(it -> it.getValue().getName().equals(name))
            .findAny()
            .orElse(null);
         if (newItemToSelect == null) {
            break;
         }

         itemToSelect = newItemToSelect;
      }

      if (itemToSelect != rootItem) {
         this.selectTreeItem(itemToSelect);
      } else {
         this.selectTreeItem(firstFilterItem);
      }
   }

   private void selectTreeItem(TreeItem<ConfigurationTreeItem> itemToSelect) {
      this.injections.getUiExecutor().execute(() -> this.getSelectionModel().select(itemToSelect));
   }

   public ObjectProperty<ConfigurationTreeViewModel> modelProperty() {
      return this.modelProperty;
   }

   @NotNull
   static TreeItem<ConfigurationTreeItem> createTreeItem(ConfigurationTreeItem item) {
      TreeItem<ConfigurationTreeItem> result = new TreeItem<>(item);
      result.expandedProperty().bindBidirectional(item.expandedProperty());
      return result;
   }

   private TreeItem<ConfigurationTreeItem> createFilterItem(FilterItem filter) {
      return new TreeItem<>(filter);
   }

   private TreeItem<ConfigurationTreeItem> createBrandItem(BrandItem brand) {
      TreeItem<ConfigurationTreeItem> treeItem = createTreeItem(brand);
      treeItem.getChildren()
         .addAll(
            brand.getReleaseSetItemsCopy()
               .stream()
               .filter(item -> !item.isExcludedFromProduction() || this.getModel().getBrowserMode() != ConfigurationBrowserMode.PRODUCTION)
               .map(this::createReleaseSetItem)
               .sorted(Comparator.comparing(item -> item.getValue().getName(), String.CASE_INSENSITIVE_ORDER))
               .toList()
         );
      return treeItem;
   }

   private TreeItem<ConfigurationTreeItem> createReleaseSetItem(ReleaseSetItem releaseSetItem) {
      TreeItem<ConfigurationTreeItem> treeItem = createTreeItem(releaseSetItem);
      treeItem.getChildren()
         .addAll(
            releaseSetItem.getFolderItemsCopy()
               .stream()
               .filter(folder -> !folder.isExcludedFromProduction() || this.getModel().getBrowserMode() != ConfigurationBrowserMode.PRODUCTION)
               .map(this::createFolderItem)
               .sorted(Comparator.comparing(item -> item.getValue().getName(), String.CASE_INSENSITIVE_ORDER))
               .toList()
         );
      return treeItem;
   }

   private TreeItem<ConfigurationTreeItem> createFolderItem(FolderItem folder) {
      TreeItem<ConfigurationTreeItem> treeItem = createTreeItem(folder);
      treeItem.getChildren()
         .addAll(
            folder.getFolderItemsCopy()
               .stream()
               .filter(subFolder -> !subFolder.isExcludedFromProduction() || this.getModel().getBrowserMode() != ConfigurationBrowserMode.PRODUCTION)
               .map(this::createFolderItem)
               .sorted(Comparator.comparing(item -> item.getValue().getName(), String.CASE_INSENSITIVE_ORDER))
               .toList()
         );
      return treeItem;
   }

   public synchronized void pauseUpdates() {
      this.pausingUpdates.incrementAndGet();
   }

   public synchronized void resumeUpdates() {
      int x = this.pausingUpdates.decrementAndGet();
      if (x == 0 && this.updateModelDuringPause) {
         this.updateModelDuringPause = false;
         this.updateModel();
      }

      if (x == 0 && this.updateSelectedConfigurationsDuringPause) {
         this.updateSelectedConfigurationsDuringPause = false;
         this.updateSelectedConfigurations();
      }
   }

   protected synchronized void updateModel() {
      if (this.pausingUpdates.get() != 0) {
         this.updateModelDuringPause = true;
      } else {
         this.updateRootItem();
      }
   }

   private synchronized void updateSelectedConfigurations() {
      if (this.pausingUpdates.get() != 0) {
         this.updateSelectedConfigurationsDuringPause = true;
      } else {
         this.doUpdateSelectedConfigurations();
      }
   }

   private void doUpdateSelectedConfigurations() {
      List<ProductionConfiguration> configurations = new ArrayList<>();
      if (this.getSelectionModel().getSelectedItem() != null) {
         configurations = this.getModel().getConfigurationsFromItem(this.getSelectionModel().getSelectedItem().getValue());
      }

      if (this.getModel().getBrowserMode() == ConfigurationBrowserMode.PRODUCTION) {
         configurations.removeIf(config -> {
            Boolean excludedFromProduction = config.isExcludedFromProduction();
            return null != excludedFromProduction && excludedFromProduction;
         });
      }

      this.selectedConfigurations.set(FXCollections.observableArrayList(configurations));
   }

   public ConfigurationTreeViewModel getModel() {
      return this.modelProperty.get();
   }

   public void setModel(ConfigurationTreeViewModel model) {
      this.modelProperty.set(model);
   }

   public ObjectProperty<Consumer<ConfigurationTreeItem>> deleteActionProperty() {
      return this.deleteAction;
   }

   public ObjectProperty<Runnable> showProductionContainerDetailsAction() {
      return this.showProductionContainerDetailsAction;
   }

   public ObjectProperty<Runnable> exportActionProperty() {
      return this.exportAction;
   }

   public ObjectProperty<Consumer<ConfigurationTreeItem>> releaseForProductionActionProperty() {
      return this.releaseForProductionAction;
   }

   public ObjectProperty<Consumer<ConfigurationTreeItem>> retractFromProductionActionProperty() {
      return this.retractFromProductionAction;
   }

   public ConfigurationTreeViewTexts getTranslation() {
      if (this.translation == null) {
         this.translation = this.injections.getPropertiesFactory().create(ConfigurationTreeViewTexts.class);
      }

      return this.translation;
   }

   public ErrorDialogPopup.DeleteBrandErrorTexts getDeleteBrandErrorTexts() {
      if (this.deleteBrandErrorTexts == null) {
         this.deleteBrandErrorTexts = this.injections.getPropertiesFactory().create(ErrorDialogPopup.DeleteBrandErrorTexts.class);
      }

      return this.deleteBrandErrorTexts;
   }

   public void renameAsyncAndShowPopup(TreeItem<ConfigurationTreeItem> folderItem, String newName) {
      SubscribableProgress renameProgress = this.renameAsync(folderItem, newName);
      SubscribableProgressChain overallProgress = new SubscribableProgressChain(renameProgress, 0.5, () -> this.getModel().synchronizeDatabase());
      this.showPopup(this.injections.getPropertiesFactory().createTextProperties(ConfigurationTreeView.MoveConfigurationTexts.class), overallProgress);
   }

   private SubscribableProgress renameAsync(TreeItem<ConfigurationTreeItem> folderItem, String newName) {
      this.pauseUpdates();
      TreeItem<ConfigurationTreeItem> parent = folderItem.getParent();
      ConfigurationTreeItem parentItem = parent.getValue();
      ConfigurationTreeItem folder = folderItem.getValue();
      return folder instanceof FolderItem && parentItem instanceof FolderItem
         ? this.getModel()
            .getOrCreateFolder((FolderItem)parentItem, newName)
            // Typargument wie im Kotlin-Original: gemeinsamer Supertyp von SubscribableProgressChain und SubscribableProgress
            .<SubscribableProgress>mapRight(
               newFolder -> {
                  newFolder.setExpanded(folderItem.isExpanded());
                  TreeItem<ConfigurationTreeItem> treeItem = createTreeItem(newFolder);
                  SubscribableProgress moveConfigs = SubscribableProgress.fromFuture(
                     this.moveConfigurationsAsync(((FolderItem)folder).getConfigurationsCopy(), treeItem)
                  );
                  List<SubscribableProgress> moveFolders = ((FolderItem)folder)
                     .getFolderItemsCopy()
                     .stream()
                     .map(subfolder -> SubscribableProgress.fromEitherFuture(this.moveFolderAsync(subfolder, treeItem)))
                     .collect(Collectors.toList());
                  moveFolders.add(moveConfigs);
                  SubscribableProgress allTogether = SubscribableProgress.chainDirect(moveFolders);
                  SubscribableProgressChain thenDelete = new SubscribableProgressChain(allTogether, 0.9, () -> this.deleteFolderAsync(folderItem));
                  thenDelete.subscribeAndReadCompleted(done -> {
                     if (Boolean.TRUE.equals(done)) {
                        parentItem.removeChild(folderItem.getValue());
                        parent.getChildren().add(treeItem);
                        this.resumeUpdates();
                        this.updateModel();
                        this.injections.getUiExecutor().execute(() -> {
                           this.selectTreeItem(treeItem);
                           this.requestFocus();
                        });
                     }
                  });
                  thenDelete.subscribeAndReadAborted(e -> {
                     if (e != null) {
                        EitherUtils.log(LOGGER, e, "Error renaming folder");
                        parent.getChildren().add(treeItem);
                        this.resumeUpdates();
                     }
                  });
                  return thenDelete;
               }
            )
            .orElseGet(e -> {
               EitherUtils.log(LOGGER, e, "Error creating folder");
               this.resumeUpdates();
               return SubscribableProgress.failed(e);
            })
         : SubscribableProgress.completed();
   }

   private SubscribableProgress deleteFolderAsync(TreeItem<ConfigurationTreeItem> folderItem) {
      SubscribableProgress progress = new SubscribableProgress();
      this.injections
         .getTaskFactory()
         .create(
            () -> {
               Map<ProductionConfiguration, Either<ErrorResult, Unit>> results = this.injections
                  .getConfigurationTreeManager()
                  .deleteTreeItem(folderItem.getValue());
               this.injections
                  .getBulkOperationUiInteraction()
                  .showRetryPopup(
                     results,
                     this.getMoveConfigurationTexts().failure(),
                     () -> {},
                     this.injections.getBulkOperationUiInteraction().getTranslation().databaseSynchronised(),
                     it -> true
                  );
               progress.setCompleted(true);
            }
         )
         .execute();
      return progress;
   }

   public TableSelectionModel getTableSelectionModel() {
      return this.tableSelectionModel;
   }

   public void setTableSelectionModel(TableSelectionModel tableSelectionModel) {
      this.tableSelectionModel = tableSelectionModel;
   }

   @Bundle(tag = "diagnostic", prefix = "CopyConfigurations")
   public interface CopyConfigurationTexts extends TextProperties, ProgressSpinnerTexts {
      @Override
      StringBinding header();

      @Override
      StringBinding progress();

      StringBinding failure();
   }

   @Bundle(tag = "diagnostic", prefix = "MoveConfigurations")
   public interface MoveConfigurationTexts extends TextProperties, ProgressSpinnerTexts {
      @Override
      StringBinding header();

      @Override
      StringBinding progress();

      StringBinding failure();
   }
}
