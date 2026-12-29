package io.github.chetankhandave.tree.api;
import java.util.Optional;
public interface Tree<E> extends Iterable<E> {
 int size();
 default boolean isEmpty() { return size()==0; }
 Optional<E> rootValue();
 int height();
}
