package io.github.chetankhandave.tree.binary;

import io.github.chetankhandave.tree.api.OrderedSearchTree;
import io.github.chetankhandave.tree.base.AbstractTree;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;

/**
 * Unbalanced binary search tree with set-like semantics.
 * Values are ordered by the supplied comparator. Null values and
 * comparator-equal duplicates are rejected. Iteration is in ascending order.
 *
 * <p>Search, insertion and removal take O(h), where h is the tree height;
 * a skewed tree can have O(n) height. Iterators are not fail-fast and must
 * not be used concurrently with structural modification.</p>
 *
 * @param <E> non-null stored value type
 */
public final class BinarySearchTree<E> extends AbstractTree<E> implements OrderedSearchTree<E> {
    /** Internal mutable link structure; never exposed to callers. */
    private static final class Node<E> {
        E value;
        Node<E> left;
        Node<E> right;
        Node(E value) { this.value = value; }
    }

    private Node<E> root;
    private final Comparator<? super E> comparator;

    /** @param comparator ordering strategy; must not be null */
    public BinarySearchTree(Comparator<? super E> comparator) {
        this.comparator = Objects.requireNonNull(comparator, "comparator");
    }

    /** {@inheritDoc} */
    @Override public Comparator<? super E> comparator() { return comparator; }

    /** Walks one branch at each comparison; returns null when absent. */
    private Node<E> findNode(E value) {
        Node<E> node = root;
        while (node != null) {
            int comparison = comparator.compare(value, node.value);
            if (comparison == 0) return node;
            node = comparison < 0 ? node.left : node.right;
        }
        return null;
    }

    /** {@inheritDoc} @throws NullPointerException if value is null */
    @Override public boolean contains(E value) {
        return findNode(Objects.requireNonNull(value)) != null;
    }

    /** {@inheritDoc} @throws NullPointerException if value is null */
    @Override public Optional<E> find(E value) {
        Node<E> node = findNode(Objects.requireNonNull(value));
        return node == null ? Optional.empty() : Optional.of(node.value);
    }

    /**
     * Inserts a value at a leaf position without rebalancing.
     * @param value non-null value to insert
     * @return false when an equivalent value already exists
     * @throws NullPointerException if value is null
     */
    @Override public boolean add(E value) {
        Objects.requireNonNull(value);
        if (root == null) {
            root = new Node<>(value);
            size++;
            return true;
        }
        Node<E> node = root;
        while (true) {
            int comparison = comparator.compare(value, node.value);
            if (comparison == 0) return false;
            if (comparison < 0) {
                if (node.left == null) {
                    node.left = new Node<>(value);
                    size++;
                    return true;
                }
                node = node.left;
            } else {
                if (node.right == null) {
                    node.right = new Node<>(value);
                    size++;
                    return true;
                }
                node = node.right;
            }
        }
    }

    /** {@inheritDoc} @throws NullPointerException if value is null */
    @Override public boolean remove(E value) {
        Objects.requireNonNull(value);
        if (!contains(value)) return false;
        root = delete(root, value);
        size--;
        return true;
    }

    /**
     * Deletes a node recursively. A two-child node is replaced with its
     * inorder successor, preserving the binary search ordering invariant.
     */
    private Node<E> delete(Node<E> node, E value) {
        if (node == null) return null;
        int comparison = comparator.compare(value, node.value);
        if (comparison < 0) node.left = delete(node.left, value);
        else if (comparison > 0) node.right = delete(node.right, value);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node<E> successor = minNode(node.right);
            node.value = successor.value;
            node.right = delete(node.right, successor.value);
        }
        return node;
    }

    /** Finds the leftmost node in a non-empty subtree. */
    private Node<E> minNode(Node<E> node) {
        while (node.left != null) node = node.left;
        return node;
    }

    /** Finds the rightmost node in a non-empty subtree. */
    private Node<E> maxNode(Node<E> node) {
        while (node.right != null) node = node.right;
        return node;
    }

    /** {@inheritDoc} */
    @Override public Optional<E> minimum() {
        return root == null ? Optional.empty() : Optional.of(minNode(root).value);
    }

    /** {@inheritDoc} */
    @Override public Optional<E> maximum() {
        return root == null ? Optional.empty() : Optional.of(maxNode(root).value);
    }

    /** {@inheritDoc} @throws NullPointerException if value is null */
    @Override public Optional<E> predecessor(E value) {
        Objects.requireNonNull(value);
        Node<E> node = root;
        Node<E> candidate = null;
        while (node != null) {
            if (comparator.compare(value, node.value) <= 0) node = node.left;
            else { candidate = node; node = node.right; }
        }
        return candidate == null ? Optional.empty() : Optional.of(candidate.value);
    }

    /** {@inheritDoc} @throws NullPointerException if value is null */
    @Override public Optional<E> successor(E value) {
        Objects.requireNonNull(value);
        Node<E> node = root;
        Node<E> candidate = null;
        while (node != null) {
            if (comparator.compare(value, node.value) >= 0) node = node.right;
            else { candidate = node; node = node.left; }
        }
        return candidate == null ? Optional.empty() : Optional.of(candidate.value);
    }

    /** {@inheritDoc} */
    @Override public Optional<E> rootValue() {
        return root == null ? Optional.empty() : Optional.of(root.value);
    }

    /** {@inheritDoc} */
    @Override public int height() { return height(root); }

    /** Height in edges: an absent child has height -1. */
    private int height(Node<E> node) {
        return node == null ? -1 : 1 + Math.max(height(node.left), height(node.right));
    }

    /** {@inheritDoc} */
    @Override public void clear() { root = null; size = 0; }

    /**
     * Returns a lazy inorder iterator, using a stack rather than recursion.
     * @return iterator over values in ascending comparator order
     */
    @Override public Iterator<E> iterator() {
        ArrayDeque<Node<E>> stack = new ArrayDeque<>();
        return new Iterator<>() {
            Node<E> current = root;
            @Override public boolean hasNext() { return current != null || !stack.isEmpty(); }
            @Override public E next() {
                // Push the left spine so the smallest unvisited node is on top.
                while (current != null) {
                    stack.push(current);
                    current = current.left;
                }
                if (stack.isEmpty()) throw new NoSuchElementException();
                Node<E> node = stack.pop();
                current = node.right;
                return node.value;
            }
        };
    }
}
