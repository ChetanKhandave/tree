package io.github.chetankhandave.tree.api;

import java.util.Comparator;

/** Exposes the ordering strategy used for comparisons. @param <E> value type */
public interface ComparatorAware<E> {
    /** @return comparator used to order values */
    Comparator<? super E> comparator();
}
