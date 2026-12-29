package io.github.chetankhandave.tree.api;
import java.util.Optional;
public interface OrderedTree<E> extends SearchTree<E> { Optional<E> minimum(); Optional<E> maximum(); Optional<E> predecessor(E value); Optional<E> successor(E value); }
