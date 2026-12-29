package io.github.chetankhandave.tree.api;

import java.util.Optional;

/**
 * Read-only view of a rooted tree.
 *
 * @param <E> type of values stored in the tree
 */
public interface Tree<E> extends Iterable<E> {
    /** @return number of stored values */
    int size();

    /** @return whether the tree contains no values */
    default boolean isEmpty() { return size() == 0; }

    /** @return the root value, or empty when the tree has no root */
    Optional<E> rootValue();

    /**
     * Returns the maximum number of edges from root to leaf.
     * An empty tree has height -1 and a single-node tree has height 0.
     *
     * @return tree height in edges
     */
    int height();
}
