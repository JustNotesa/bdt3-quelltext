package com.bosch.ebike.diagnostic.base.ui.util;

import com.bosch.ebike.diagnostic.base.ui.control.base.ControlLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SceneGraphUtils {
   private static final Logger LOGGER = LoggerFactory.getLogger(SceneGraphUtils.class);
   private static final String SEPARATOR = StringUtils.repeat('-', 50);
   private static final AtomicReference<Runnable> unregisterFromScene = new AtomicReference<>(() -> {});
   private Scene scene = null;
   private ControlLayout.Frequency dirtyNodesMonitoring = null;
   private ControlLayout.Frequency nodesOfInterestCollection = null;
   private List<Node> dirtyLeavesInCurrentPulse = new ArrayList<>();
   private Function<Node, Boolean> blackListFilter = null;
   private Function<Node, Boolean> whiteListFilter = null;

   public SceneGraphUtils(Scene scene) {
      this.scene = scene;
      synchronized (unregisterFromScene) {
         unregisterFromScene.get().run();
         Runnable postLayoutPulseListener = this::onPostLayoutPulse;
         scene.addPostLayoutPulseListener(postLayoutPulseListener);
         unregisterFromScene.set(() -> {
            scene.removePostLayoutPulseListener(postLayoutPulseListener);
            unregisterFromScene.set(() -> {});
         });
      }
   }

   protected List<List<Node>> onPostLayoutPulse() {
      List<Node> dirtyLeavesInMoreThanOnePulse = List.of();
      if (this.dirtyNodesMonitoring != null) {
         dirtyLeavesInMoreThanOnePulse = this.monitorDirtyNodes();
      }

      if (!ControlLayout.Frequency.ALWAYS.equals(this.dirtyNodesMonitoring)) {
         this.dirtyNodesMonitoring = null;
      }

      List<Node> nodesOfInterest = List.of();
      if (this.nodesOfInterestCollection != null) {
         nodesOfInterest = this.collectNodesOfInterest();
      }

      if (!ControlLayout.Frequency.ALWAYS.equals(this.nodesOfInterestCollection)) {
         this.nodesOfInterestCollection = null;
      }

      return List.of(dirtyLeavesInMoreThanOnePulse, nodesOfInterest);
   }

   protected List<Node> monitorDirtyNodes() {
      List<Node> dirtyLeavesInPreviousPulse = this.dirtyLeavesInCurrentPulse;
      this.dirtyLeavesInCurrentPulse = this.collectDirtyLeaves(this.scene.getRoot());
      List<Node> dirtyLeavesInMoreThanOnePulse = this.dirtyLeavesInCurrentPulse.stream().filter(dirtyLeavesInPreviousPulse::contains).toList();
      if (!dirtyLeavesInMoreThanOnePulse.isEmpty()) {
         LOGGER.info("\n{} dirty nodes:\n", SEPARATOR);
         dirtyLeavesInMoreThanOnePulse.forEach(dirtyLeaf -> this.printChainUntilClean(dirtyLeaf, 10));
      }

      return dirtyLeavesInMoreThanOnePulse;
   }

   protected List<Node> collectNodesOfInterest() {
      return this.collectNodesOfInterest(this.scene.getRoot());
   }

   protected boolean isBlacklisted(Node node) {
      return this.blackListFilter != null && this.blackListFilter.apply(node);
   }

   protected boolean isBlacklistedChain(Node node) {
      if (this.blackListFilter != null) {
         for (Node chainNode = node; chainNode != null; chainNode = chainNode.getParent()) {
            if (Boolean.TRUE.equals(this.blackListFilter.apply(chainNode))) {
               return true;
            }
         }
      }

      return false;
   }

   protected boolean isWhiteListed(Node node) {
      return this.whiteListFilter == null || this.whiteListFilter.apply(node);
   }

   protected boolean isWhitelistedChain(Node node) {
      if (this.whiteListFilter == null) {
         return true;
      }

      for (Node chainNode = node; chainNode != null; chainNode = chainNode.getParent()) {
         if (Boolean.TRUE.equals(this.whiteListFilter.apply(chainNode))) {
            return true;
         }
      }

      return false;
   }

   protected boolean isNodeOfInterest(Node node) {
      return !this.isBlacklisted(node) && this.isWhiteListed(node);
   }

   protected boolean isChainOfInterest(Node node) {
      return !this.isBlacklistedChain(node) && this.isWhitelistedChain(node);
   }

   protected List<Node> collectDirtyLeaves(Parent nodeAsParent) {
      List<Node> dirtyLeaves = new ArrayList<>();

      for (Node child : nodeAsParent.getChildrenUnmodifiable()) {
         if (child instanceof Parent childAsParent) {
            dirtyLeaves.addAll(this.collectDirtyLeaves(childAsParent));
         }
      }

      if (nodeAsParent.isNeedsLayout() && dirtyLeaves.isEmpty() && this.isChainOfInterest(nodeAsParent)) {
         dirtyLeaves.add(nodeAsParent);
      }

      return dirtyLeaves;
   }

   protected void printChainUntilClean(Node node, int level) {
      boolean isDirty = node instanceof Parent parent && parent.isNeedsLayout();
      String levelSeparator = StringUtils.repeat('-', level);
      LOGGER.error("{} {} {} {}", levelSeparator, isDirty ? "dirty" : "clean", this.getClassInfo(node), this.getNodeInfo(node));
      if (isDirty && node.getParent() != null) {
         this.printChainUntilClean(node.getParent(), ++level);
      }
   }

   protected String getClassInfo(Object object) {
      String classInfo = object.getClass().getSimpleName();
      if (classInfo == null || classInfo.isEmpty()) {
         classInfo = object.getClass().getName();
         if (classInfo != null) {
            classInfo = classInfo.substring(classInfo.lastIndexOf(".") + 1);
         }
      }

      return classInfo;
   }

   protected String getNodeInfo(Node node) {
      String nodeInfo = node.getId();
      if (nodeInfo != null && !nodeInfo.isEmpty()) {
         nodeInfo = "[#" + nodeInfo + "]";
      } else {
         nodeInfo = node.getStyleClass().stream().map(str -> "." + str).collect(Collectors.joining(", "));
         if (nodeInfo != null && !nodeInfo.isEmpty()) {
            nodeInfo = "[" + nodeInfo + "]";
         }
      }

      return nodeInfo;
   }

   protected List<Node> collectNodesOfInterest(Node node) {
      ArrayList<Node> nodesOfInterest = new ArrayList<>();
      if (this.isNodeOfInterest(node)) {
         nodesOfInterest.add(node);
      }

      if (node instanceof Parent nodeAsParent) {
         for (Node child : nodeAsParent.getChildrenUnmodifiable()) {
            nodesOfInterest.addAll(this.collectNodesOfInterest(child));
         }
      }

      return nodesOfInterest;
   }
}
