# Tree Data Structures in Java

Java 17 Maven library for tree data structures designed around SOLID principles.

**Status:** Initial scaffold includes an unbalanced `BinarySearchTree<E>`. The other types below are a design roadmap, not implemented code.

## Build

```bash
mvn compile
mvn package
```

## Usage

```java
import io.github.chetankhandave.tree.binary.BinarySearchTree;
var tree = new BinarySearchTree<Integer>(Integer::compareTo);
tree.add(10);
tree.add(5);
tree.add(15);
for (var value : tree) System.out.println(value);
```

## Legend

`[I]` interface; `[A]` abstract class; `[C]` concrete class; `[E]` enum; `[R]` record.

## Implemented interface hierarchy

```text
Tree<E> [I] extends Iterable<E>
  MutableTree<E> [I] extends Tree<E>
    SearchTree<E> [I] extends MutableTree<E>, Searchable<E>
      OrderedTree<E> [I] extends SearchTree<E>
        OrderedSearchTree<E> [I] extends OrderedTree<E>, ComparatorAware<E>
Searchable<E> [I]
ComparatorAware<E> [I]
AbstractTree<E> [A] implements MutableTree<E>
BinarySearchTree<E> [C] extends AbstractTree<E>, implements OrderedSearchTree<E>
```

## Planned interface hierarchy

- `Traversable<E> [I]` and `TraversableTree<E> [I] extends Tree<E>, Traversable<E>`.
- `PositionalTree<E> [I] extends MutableTree<E>`.
- `Heap<E> [I] extends Iterable<E>`.
- `MultiwaySearchTree<K,V> [I] extends Iterable<Map.Entry<K,V>>`.
- `PrefixTree<V> [I]`, `TextIndex [I]`, `RangeQueryTree<T> [I]`, `PrefixAccumulator<T> [I]`, `SpatialTree<P,V> [I]`, `RegionIndex<R,V> [I]` are separate capabilities.

## Planned abstract and concrete classes

```text
AbstractTree<E> [A] implements MutableTree<E>
  AbstractBinaryTree<E,N> [A] extends AbstractTree<E>, implements TraversableTree<E>
    AbstractOrderedBinaryTree<E,N> [A] extends AbstractBinaryTree<E,N>, implements OrderedSearchTree<E>
      AbstractBinarySearchTree<E,N> [A] extends AbstractOrderedBinaryTree<E,N>
        BinarySearchTree<E> [C] (future refactor)
        AvlTree<E> [C]
        RedBlackTree<E> [C]
        SplayTree<E> [C]
        Treap<E> [C]
        ThreadedBinarySearchTree<E> [C]
  LinkedNaryTree<E> [C] extends AbstractTree<E>, implements PositionalTree<E>
  ArrayNaryTree<E> [C] extends AbstractTree<E>, implements PositionalTree<E>
AbstractHeap<E> [A] implements Heap<E>
  BinaryHeap<E> [C]
  DaryHeap<E> [C]
  BinomialHeap<E> [C]
  FibonacciHeap<E> [C]
AbstractMultiwaySearchTree<K,V,N> [A] implements MultiwaySearchTree<K,V>
  BTree<K,V> [C]
  BPlusTree<K,V> [C]
  BStarTree<K,V> [C]
  TwoThreeTree<K,V> [C]
  TwoThreeFourTree<K,V> [C]
AbstractPrefixTree<V> [A] implements PrefixTree<V>
  Trie<V> [C]
  RadixTree<V> [C]
TernarySearchTree<V> [C] implements PrefixTree<V>
SuffixTree [C] implements TextIndex
SegmentTree<T> [C] implements RangeQueryTree<T>
LazySegmentTree<T,U> [C] implements RangeQueryTree<T>
FenwickTree<T> [C] implements PrefixAccumulator<T>
KdTree<P,V> [C] implements SpatialTree<P,V>
QuadTree<V> [C] implements SpatialTree<Point2D,V>
Octree<V> [C] implements SpatialTree<Point3D,V>
RTree<R,V> [C] implements RegionIndex<R,V>
```

## Package plan

- `api`: public capability interfaces `[I]`.
- `base`: skeletal abstract implementations `[A]`.
- `node`: `TreeNode [I]`, `BinaryNode [I] extends TreeNode`, `NodeHandle [I]`, optional `AbstractNode [A]`, specialised internal node classes `[C]`.
- `binary`: BST, AVL, Red-Black, Splay, Treap, Threaded BST `[C]`.
- `general`: LinkedNaryTree and ArrayNaryTree `[C]`.
- `heap`: BinaryHeap, DaryHeap, BinomialHeap, FibonacciHeap `[C]`.
- `multiway`: BTree, BPlusTree, BStarTree, TwoThreeTree, TwoThreeFourTree `[C]`.
- `string`: Trie, RadixTree, TernarySearchTree, SuffixTree `[C]`.
- `range`: Monoid `[I]`, Group `[I] extends Monoid`, LazyAction `[I]`, SegmentTree, LazySegmentTree, FenwickTree `[C]`.
- `spatial`: Point `[I]`, Region `[I]`, Point2D and Point3D `[R]`, KdTree, QuadTree, Octree, RTree `[C]`.
- `traversal`: TraversalStrategy and TreeVisitor `[I]`, TraversalOrder and VisitDecision `[E]`, preorder/inorder/postorder/level-order strategies `[C]`.
- `policy`: DuplicatePolicy and NullPolicy `[E]`.
- `validation`: TreeValidator `[I]`, ValidationResult `[R]`, BstValidator, AvlValidator, RedBlackValidator, HeapValidator, BTreeValidator `[C]`.
- `factory`: Trees `[C]`.
- `utility`: TreeAlgorithms and TreePrinter `[C]`.

## SOLID and design patterns

- **SRP:** separate structural operations, traversal, validation, and printing.
- **OCP:** extend through interfaces and algorithm-specific abstract hooks.
- **LSP:** do not force heaps or tries to implement ordered-search contracts.
- **ISP:** narrow capability interfaces instead of a universal Tree API.
- **DIP:** inject comparators, aggregation operations and strategies.
- Patterns: Strategy (comparison/traversal), Template Method (balancing), Iterator, Visitor, Factory and optional Decorator.

## Null and duplicate rules

- Current BST rejects null with `NullPointerException`, rejects comparator-equal duplicates and returns `false` from `add` for duplicates.
- Set-style ordered trees reject comparator-equal duplicates; multiset variants may count occurrences.
- Map-style trees reject null keys and replace values for existing keys.
- Positional trees and heaps permit equal values; reject null by default.
- Trie keys are non-null; duplicate-key behaviour depends on set or map semantics.
- Range trees permit repeated values at different indices; spatial trees require a coincident-point policy.
- Height is measured in edges: empty tree `-1`, single-node tree `0`.

## Validation and roadmap

Validate BST ordering, AVL balance, Red-Black black height, heap order, B-tree occupancy, size and parent consistency. Keep mutable nodes private.

1. Complete interface contracts and traversal/iterator semantics.
2. Refactor BST to shared binary/ordered abstract bases.
3. Add traversal strategies and validators.
4. Implement AVL and Red-Black trees.
5. Implement heaps, N-ary trees and tries.
6. Implement range, multiway, spatial and advanced structures.
7. Add automated tests, CI, benchmarks and API documentation.

## Licence

No licence selected yet.
