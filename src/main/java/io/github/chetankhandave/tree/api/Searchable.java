package io.github.chetankhandave.tree.api;

import java.util.Optional;

/** Lookup capability independent of the tree's storage layout. @param <E> value type */
public interface Searchable<E> {
    /** @param value value to locate @return whether a matching value exists */
    boolean contains(E value);

    /** @param value value to locate @return matching stored value, if present */
    Optional<E> find(E value);
}
