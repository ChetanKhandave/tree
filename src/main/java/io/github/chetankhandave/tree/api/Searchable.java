package io.github.chetankhandave.tree.api;
import java.util.Optional;
public interface Searchable<E> { boolean contains(E value); Optional<E> find(E value); }
