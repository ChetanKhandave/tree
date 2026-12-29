package io.github.chetankhandave.tree.api;

/** Mutable tree supporting value-based lookup and updates. @param <E> value type */
public interface SearchTree<E> extends MutableTree<E>, Searchable<E> {
    /** @param value value to add @return true if a new value was inserted */
    boolean add(E value);

    /** @param value value to remove @return true if a value was removed */
    boolean remove(E value);
}
