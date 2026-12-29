package io.github.chetankhandave.tree.api;
public interface SearchTree<E> extends MutableTree<E>, Searchable<E> { boolean add(E value); boolean remove(E value); }
