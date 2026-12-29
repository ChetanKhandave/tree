package io.github.chetankhandave.tree.base;
import io.github.chetankhandave.tree.api.MutableTree;
public abstract class AbstractTree<E> implements MutableTree<E> {
 protected int size;
 @Override public final int size() { return size; }
}
