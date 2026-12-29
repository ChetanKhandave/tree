package io.github.chetankhandave.tree.binary;
import io.github.chetankhandave.tree.base.AbstractTree;
import io.github.chetankhandave.tree.api.OrderedSearchTree;
import java.util.*;
public final class BinarySearchTree<E> extends AbstractTree<E> implements OrderedSearchTree<E> {
 private static final class Node<E> { E value; Node<E> left,right; Node(E v){value=v;} }
 private Node<E> root;
 private final Comparator<? super E> comparator;
 public BinarySearchTree(Comparator<? super E> comparator){this.comparator=Objects.requireNonNull(comparator);}
 @Override public Comparator<? super E> comparator(){return comparator;}
 private Node<E> findNode(E v){Node<E> n=root;while(n!=null){int c=comparator.compare(v,n.value);if(c==0)return n;n=c<0?n.left:n.right;}return null;}
 @Override public boolean contains(E v){return findNode(Objects.requireNonNull(v))!=null;}
 @Override public Optional<E> find(E v){Node<E> n=findNode(Objects.requireNonNull(v));return n==null?Optional.empty():Optional.of(n.value);}
 @Override public boolean add(E v){Objects.requireNonNull(v);if(root==null){root=new Node<>(v);size++;return true;}Node<E> n=root;while(true){int c=comparator.compare(v,n.value);if(c==0)return false;if(c<0){if(n.left==null){n.left=new Node<>(v);size++;return true;}n=n.left;}else{if(n.right==null){n.right=new Node<>(v);size++;return true;}n=n.right;}}}
 @Override public boolean remove(E v){Objects.requireNonNull(v);if(!contains(v))return false;root=delete(root,v);size--;return true;}
 private Node<E> delete(Node<E> n,E v){if(n==null)return null;int c=comparator.compare(v,n.value);if(c<0)n.left=delete(n.left,v);else if(c>0)n.right=delete(n.right,v);else{if(n.left==null)return n.right;if(n.right==null)return n.left;Node<E> s=min(n.right);n.value=s.value;n.right=delete(n.right,s.value);}return n;}
 private Node<E> min(Node<E> n){while(n.left!=null)n=n.left;return n;}
 private Node<E> max(Node<E> n){while(n.right!=null)n=n.right;return n;}
 @Override public Optional<E> minimum(){return root==null?Optional.empty():Optional.of(min(root).value);}
 @Override public Optional<E> maximum(){return root==null?Optional.empty():Optional.of(max(root).value);}
 @Override public Optional<E> predecessor(E v){Objects.requireNonNull(v);Node<E> n=root,b=null;while(n!=null){if(comparator.compare(v,n.value)<=0)n=n.left;else{b=n;n=n.right;}}return b==null?Optional.empty():Optional.of(b.value);}
 @Override public Optional<E> successor(E v){Objects.requireNonNull(v);Node<E> n=root,b=null;while(n!=null){if(comparator.compare(v,n.value)>=0)n=n.right;else{b=n;n=n.left;}}return b==null?Optional.empty():Optional.of(b.value);}
 @Override public Optional<E> rootValue(){return root==null?Optional.empty():Optional.of(root.value);}
 @Override public int height(){return height(root);}
 private int height(Node<E> n){return n==null?-1:1+Math.max(height(n.left),height(n.right));}
 @Override public void clear(){root=null;size=0;}
 @Override public Iterator<E> iterator(){ArrayDeque<Node<E>> stack=new ArrayDeque<>();return new Iterator<>(){Node<E> current=root;public boolean hasNext(){return current!=null||!stack.isEmpty();}public E next(){while(current!=null){stack.push(current);current=current.left;}if(stack.isEmpty())throw new NoSuchElementException();Node<E> n=stack.pop();current=n.right;return n.value;}};}
}
