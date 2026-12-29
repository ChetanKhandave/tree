package io.github.chetankhandave.tree.base;

import io.github.chetankhandave.tree.api.MutableTree;

/**
 * Skeletal mutable tree holding the common element count.
 * Subclasses are responsible for updating {@link #size} after mutations.
 *
 * @param <E> stored value type
 */
public abstract class AbstractTree<E> implements MutableTree<E> {
    /** Number of values currently stored. */
    protected int size;

    /** @return current number of stored values */
    @Override
    public final int size() {
        return size;
    }
}
