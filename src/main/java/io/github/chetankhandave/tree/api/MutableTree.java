package io.github.chetankhandave.tree.api;

/** A tree whose contents can be cleared. @param <E> value type */
public interface MutableTree<E> extends Tree<E> {
    /** Removes all values, leaving an empty tree. */
    void clear();
}
