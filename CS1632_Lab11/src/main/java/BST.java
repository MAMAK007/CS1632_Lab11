import java.util.ArrayList;
import java.util.Vector;

public class BST<T extends Comparable> {
    private Node<T> root;
    public BST() { root = null; }
    public Node<T> getRoot() { return root; }
    public Node<T> setRoot(Node<T> r) { root = r; return root; }
    public Boolean isEmpty() { return (root == null); }
    public Node<T> find(T tval) {
        Node<T> curr = root;
        while (curr != null) {
            if (curr.getData().compareTo(tval) > 0) {
                curr = curr.getLeft();
            }
            else {
                if (curr.getData().compareTo(tval) < 0) {
                    curr = curr.getRight();
                }
                else {
                    return curr;
                }
            }
        }
        return null;
    }

    private Node<T> doRecurFind(T tval, Node<T> curr) {
        if (curr == null) return null;
        int cval = curr.getData().compareTo(tval);
        if (cval == 0) return curr;
        if (cval > 0) return doRecurFind(tval,curr.getLeft());
        return doRecurFind(tval,curr.getRight());
    }
    public Node<T> recurFind(T tval) {
        return doRecurFind(tval,root);
    }

    public void insert(T tval) {
        if (root == null) {
            root = new Node<T>(tval);
        }
        else {
            Node<T> curr = root;
            Node<T> prev = null;
            while (curr != null) {
                prev = curr;
                if (curr.getData().compareTo(tval) > 0) {
                    curr = curr.getLeft();
                }
                else {
                    curr = curr.getRight();
                }
            }
            if (prev.getData().compareTo(tval) > 0) {
                prev.setLeft(new Node(tval));
            }
            else {
                prev.setRight(new Node(tval));
            }
        }
    }

    private Node<T> doRecurInsert(T tval, Node<T> curr) {
        if (curr == null) return new Node<T>(tval);
        if (curr.getData().compareTo(tval) > 0) curr.setLeft(doRecurInsert(tval,curr.getLeft()));
        else curr.setRight(doRecurInsert(tval,curr.getRight()));
        return curr;
    }
    public void recurInsert(T tval) {
        root = doRecurInsert(tval,root);
    }

    public Boolean remove(T tval) {
        if (root == null) { return false; }
        Node<T> prev = null;
        Node<T> curr = root;
        while ((curr != null) && (curr.getData().compareTo(tval) != 0)) {
            prev = curr;
            if (curr.getData().compareTo(tval) > 0) {
                curr = curr.getLeft();
            }
            else {
                curr = curr.getRight();
            }
        }
        if (curr == null) { return false; }
        if ((curr.getLeft() == null) || (curr.getRight() == null)) {
            if (curr.getLeft() == null) {
                if (prev == null) {
                    root = curr.getRight();
                }
                else {
                    if (prev.getData().compareTo(tval) > 0) {
                        prev.setLeft(curr.getRight());
                    }
                    else {
                        prev.setRight(curr.getRight());
                    }
                }
            }
            else {
                if (prev == null) {
                    root = curr.getLeft();
                }
                else {
                    if (prev.getData().compareTo(tval) > 0) {
                        prev.setLeft(curr.getLeft());
                    }
                    else {
                        prev.setRight(curr.getLeft());
                    }
                }
            }
        }
        else {
            Node<T> toDelete = curr;
            prev = curr;
            curr = curr.getRight();
            while (curr.getLeft() != null) {
                prev = curr;
                curr = curr.getLeft();
            }

            if (prev.getData().compareTo(tval) > 0) {
                prev.setLeft(curr.getRight());
            }
            else {
                prev.setRight(curr.getRight());
            }
            toDelete.setData(curr.getData());
        }
        return true;
    }

    private Node<T> doFindNextBiggestPrev(Node<T> curr) {
        while (curr.getLeft().getLeft() != null) curr = curr.getLeft();
        return curr;
    }
    private Node<T> doRecurRemove(T tval, Node<T> curr) {
        if (curr == null) return null;

        int cval = curr.getData().compareTo(tval);
        if (cval == 0) {
            if (curr.getLeft() == null) return curr.getRight();
            if (curr.getRight() == null) return curr.getLeft();
            if (curr.getRight().getLeft() == null) {
                curr.setData(curr.getRight().getData());
                curr.setRight(curr.getRight().getRight());
                return curr;
            }
            Node<T> nextBiggestPrev = doFindNextBiggestPrev(curr.getRight());
            curr.setData(nextBiggestPrev.getLeft().getData());
            nextBiggestPrev.setLeft(nextBiggestPrev.getLeft().getRight());
            return curr;
        }
        else {
            if (cval > 0) return curr.setLeft(doRecurRemove(tval,curr.getLeft()));
            else return curr.setRight(doRecurRemove(tval,curr.getRight()));
        }
    }
    public void recurRemove(T tval) {
        root = doRecurRemove(tval,root);
    }

    private void doPrintTree(Node<T> curr, int lvl) {
        if (curr != null) {
            doPrintTree(curr.getLeft(),lvl+1);
            for (int i = 0; i < lvl; i++) {
                System.out.print("   ");
            }
            System.out.println(curr.getData());
            doPrintTree(curr.getRight(),lvl+1);
        }
    }
    public void printTree() {
        doPrintTree(root,0);
    }

    private Integer calcTreeHeight(Node<T> curr) {
        if (curr == null) {
            return 0;
        }
        else {
            return 1 + Math.max(calcTreeHeight(curr.getLeft()),calcTreeHeight(curr.getRight()));
        }

    }

    private ArrayList<T> doGetValuesInOrder(Node<T> curr, ArrayList<T> currA) {
        if (curr == null) return currA;
        currA = doGetValuesInOrder(curr.getLeft(),currA);
        currA.add(curr.getData());
        return doGetValuesInOrder(curr.getRight(),currA);
    }

    public ArrayList<T> getValuesInOrder() {
        return doGetValuesInOrder(root,new ArrayList<T>());
    }
    public Integer getHeight() { return calcTreeHeight(root); }
    // Range query:  Visits only subtrees that could contain
    // values strictly between low and high, collecting matches into vals.
    private Vector<T> doGetValuesInRange(Node<T> curr, T low, T high, Vector<T> vals) {
        if (curr == null) return vals;
        int cLo = curr.getData().compareTo(low);
        int cHi = curr.getData().compareTo(high);
        if (cLo <= 0) {
            // curr <= low: curr and its whole left subtree are too small,
            // so skip the left side and look only to the right.
            return doGetValuesInRange(curr.getRight(),low,high,vals);
        }
        else {
            if (cHi >= 0) {
                // curr >= high: curr and its whole right subtree are too big,
                // so skip the right side and look only to the left.
                return doGetValuesInRange(curr.getLeft(),low,high,vals);
            }
            else {
                // low < curr < high: keep it, then both sides may hold more
                // matches. Recursing left, then adding, then going right keeps
                // the result sorted (in-order order).
                doGetValuesInRange(curr.getLeft(),low,high,vals);
                vals.add(curr.getData());
                return doGetValuesInRange(curr.getRight(),low,high,vals);
            }
        }
    }
    public Vector<T> getValuesInRange(T low, T high) {
        return doGetValuesInRange(root,low,high,new Vector<T>());
    }

}
