package io.github.chetankhandave.tree.api;

import java.util.Optional;

/** Search tree with a total ordering of values. @param <E> value type */
public interface OrderedTree<E> extends SearchTree<E> {
    /** @return smallest stored value, if any */
    Optional<E> minimum();
    /** @return largest stored value, if any */
    Optional<E> maximum();
    /** @param value search boundary @return greatest stored value strictly below the boundary */
    Optional<E> predecessor(E value);
    /** @param value search boundary @return smallest stored value strictly above the boundary */
    Optional<E> successor(E value);
}
