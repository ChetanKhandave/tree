package io.github.chetankhandave.tree.api;

/** Combines ordered-search operations with access to their comparator. @param <E> value type */
public interface OrderedSearchTree<E> extends OrderedTree<E>, ComparatorAware<E> {
}
