package com.bosch.ebike.diagnostic.base.ui.control.container;

import com.bosch.ebike.diagnostic.base.ui.listener.ListenerHandle;
import com.bosch.ebike.diagnostic.base.ui.listener.WeakReadableListenerRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.collections.ObservableList;
import javafx.scene.Node;

public class BdBundleGrid extends SimpleObjectProperty<List<List<Node>>> {
   private ObservableList<Node> nodes;
   private final ObjectProperty<List<List<Node>>> bundlesProperty = new SimpleObjectProperty<>();
   private final ObjectProperty<List<Integer>> lastBundleIdxInCols = new SimpleObjectProperty<>();
   public static final String BUNDLE_ID_PROPERTY = "bd-bundle-grid--bundle-id";
   private final Runnable extractBundlesListener = () -> this.bundlesProperty.set(extractBundles(this.nodes));
   private final IntegerProperty maxColsProperty = new SimpleIntegerProperty();

   public static void setBundleId(Node childNode, int bundleId) {
      childNode.getProperties().put("bd-bundle-grid--bundle-id", bundleId);
   }

   public static int getBundleId(Node childNode) {
      Integer bundleId = null;
      if (childNode != null) {
         bundleId = (Integer)childNode.getProperties().get("bd-bundle-grid--bundle-id");
      }

      return null != bundleId ? bundleId : -1;
   }

   public static boolean inSameBundle(Node node1, Node node2) {
      return getBundleId(node1) == getBundleId(node2);
   }

   public IntegerProperty maxColsProperty() {
      return this.maxColsProperty;
   }

   public BdBundleGrid(ObservableList<Node> nodes, int maxCols) {
      this.nodes = nodes;
      this.maxColsProperty.set(maxCols);
      nodes.addListener(new WeakReadableListenerRunnable<>(this.extractBundlesListener));
      this.extractBundlesListener.run();
      ListenerHandle.createReadableFor(this.bundlesProperty, this::update).subscribe();
      ListenerHandle.createReadableFor(this.maxColsProperty, this::update).subscribe();
      this.update();
   }

   static List<List<Node>> extractBundles(List<Node> nodes) {
      List<List<Node>> bundles = new ArrayList<>();
      List<Node> bundle = new ArrayList<>();
      int idx = 0;
      int prevBundleId = -1;

      while (idx < nodes.size()) {
         Node node = nodes.get(idx);
         if (node.isManaged()) {
            bundle.add(node);
            prevBundleId = getBundleId(node);
            idx++;
            break;
         }

         idx++;
      }

      for (; idx < nodes.size(); idx++) {
         Node node = nodes.get(idx);
         if (node.isManaged()) {
            int bundleId = getBundleId(node);
            if (prevBundleId != bundleId) {
               bundles.add(bundle);
               prevBundleId = bundleId;
               bundle = new ArrayList<>();
            }

            bundle.add(node);
         }
      }

      if (!bundle.isEmpty()) {
         bundles.add(bundle);
      }

      return bundles;
   }

   static List<List<Node>> createGrid(List<List<Node>> bundles, int maxCols) {
      List<List<Node>> grid = new ArrayList<>();
      List<Node> nodes = bundles.stream().flatMap(Collection::stream).collect(Collectors.toList());
      if (!nodes.isEmpty() && 1 == maxCols) {
         grid.add(nodes);
      } else if (!nodes.isEmpty() && 1 < maxCols) {
         if (1 == bundles.size()) {
            int minNodesPerCol = (int)Math.ceil((double)nodes.size() / maxCols);
            List<Node> colNodes = new ArrayList<>();

            for (Node node : nodes) {
               colNodes.add(node);
               if (0 == colNodes.size() % minNodesPerCol) {
                  grid.add(colNodes);
                  colNodes = new ArrayList<>();
               }
            }

            if (!colNodes.isEmpty()) {
               grid.add(colNodes);
            }
         } else if (1 < bundles.size()) {
            Map<Integer, List<List<Node>>> gridCandidates = new HashMap<>();
            BdBundleGrid.BundleGridCandidateIterator gridIterator = new BdBundleGrid.BundleGridCandidateIterator(bundles, maxCols);

            while (gridIterator.hasNext()) {
               List<List<Node>> gridCandidate = gridIterator.next();
               int maxColumnChildCount = gridCandidate.stream().mapToInt(List::size).max().orElse(0);
               gridCandidates.put(maxColumnChildCount, gridCandidate);
            }

            Optional<Entry<Integer, List<List<Node>>>> min = gridCandidates.entrySet().stream().min(Entry.comparingByKey());
            if (min.isPresent()) {
               grid = min.get().getValue();
            }
         }
      }

      return grid;
   }

   void update() {
      this.set(createGrid(this.bundlesProperty.get(), this.maxColsProperty.get()));
   }

   public static class BundleGridCandidateIterator {
      int maxCols;
      List<List<Node>> bundles;
      List<Integer> lastBundleIdxInCols = null;

      public BundleGridCandidateIterator(List<List<Node>> bundles, int maxCols) {
         this.maxCols = maxCols;
         this.bundles = bundles;
      }

      boolean isValid() {
         return 0 < this.maxCols && !this.bundles.isEmpty();
      }

      public boolean hasNext() {
         if (this.lastBundleIdxInCols == null) {
            return this.isValid();
         }

         for (int col = 0; col < this.lastBundleIdxInCols.size() - 1; col++) {
            if (1 < this.lastBundleIdxInCols.get(col + 1) - this.lastBundleIdxInCols.get(col)) {
               return true;
            }
         }

         return false;
      }

      public List<List<Node>> next() {
         int cols = Math.min(this.bundles.size(), this.maxCols);
         if (this.lastBundleIdxInCols == null) {
            if (!this.isValid()) {
               return null;
            }

            this.lastBundleIdxInCols = new ArrayList<>();

            for (int bundleIdx = 0; bundleIdx < cols - 1; bundleIdx++) {
               this.lastBundleIdxInCols.add(bundleIdx);
            }

            this.lastBundleIdxInCols.add(this.bundles.size() - 1);
            return composeGrid(this.bundles, this.lastBundleIdxInCols);
         } else {
            for (int colIdx = cols - 2; 0 <= colIdx; colIdx--) {
               if (1 < this.lastBundleIdxInCols.get(colIdx + 1) - this.lastBundleIdxInCols.get(colIdx)) {
                  int newLastBundleIdx = this.lastBundleIdxInCols.get(colIdx) + 1;
                  this.lastBundleIdxInCols.set(colIdx, newLastBundleIdx);
                  colIdx++;

                  while (colIdx < cols - 1) {
                     this.lastBundleIdxInCols.set(colIdx, ++newLastBundleIdx);
                     colIdx++;
                  }
                  break;
               }
            }

            return composeGrid(this.bundles, this.lastBundleIdxInCols);
         }
      }

      static List<List<Node>> composeGrid(List<List<Node>> bundles, List<Integer> lastBundleIdxInCols) {
         List<List<Node>> grid = new ArrayList<>();
         if (!bundles.isEmpty() && 0 < lastBundleIdxInCols.size()) {
            int bundleIdx = 0;

            for (Integer lastBundleIdxInCol : lastBundleIdxInCols) {
               List<Node> column = new ArrayList<>();

               while (bundleIdx < bundles.size()) {
                  column.addAll(bundles.get(bundleIdx));
                  if (lastBundleIdxInCol == bundleIdx) {
                     grid.add(column);
                     bundleIdx++;
                     break;
                  }

                  bundleIdx++;
               }
            }
         }

         return grid;
      }
   }
}
