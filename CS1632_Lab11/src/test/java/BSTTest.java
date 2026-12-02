import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.Vector;

import static org.junit.jupiter.api.Assertions.*;

class BSTTest {

    private Node<Integer> deepCopyNode(Node<Integer> curr) {
        if (curr == null) {
            return null;
        }
        Node<Integer> copyCurr = new Node<Integer>(curr.getData());
        copyCurr.setLeft(curr.getLeft());
        copyCurr.setRight(curr.getRight());
        return copyCurr;
    }

    private BST<Integer> deepCopyTree(BST<Integer> curr) {
        BST<Integer> copyTree = new BST<Integer>();
        copyTree.setRoot(deepCopyNode(curr.getRoot()));
        return copyTree;
    }

    private Boolean deepCompareNodes(Node<Integer> n1, Node<Integer> n2) {
        if (n1 == null) { return (n2 == null); }
        if (n2 == null) { return false; }
        if (n1.getData().compareTo(n2.getData()) != 0) { return false; }
        if (!deepCompareNodes(n1.getLeft(),n2.getLeft())) { return false; }
        return deepCompareNodes(n1.getRight(),n2.getRight());
    }

    private Boolean compareTreesEqual(Node<Integer> t1, Node<Integer> t2) {
        if (t1 == null) {
            if (t2 == null) return true;
            System.out.println("T1 has " + t1.getData() + " and T2 null");
            return false;
        }
        if (t2 == null) {
            System.out.println("T1 has " + t1.getData() + " and T2 null");
            return false;
        }
        if (t1.getData().compareTo(t2.getData()) != 0) {
            System.out.println("T1 has " + t1.getData() + " and T2 has " + t2.getData());
        }
        return ((t1.getData().compareTo(t2.getData()) == 0) &&
                compareTreesEqual(t1.getLeft(),t2.getLeft()) &&
                compareTreesEqual(t1.getRight(),t2.getRight()));
    }

    private static Boolean arraysEqual(ArrayList<Integer> a1, ArrayList<Integer> a2) {
        if (a1.size() != a2.size()) return false;
        for (int i = 0; i < a1.size(); i++) {
            if (a1.get(i).compareTo(a2.get(i)) != 0) return false;
        }
        return true;
    }

    @Test
    void testNonRecur() {
        BST<Integer> baseTree = new BST<Integer>();
        baseTree.insert(100);
        baseTree.insert(150);
        baseTree.insert(125);
        baseTree.insert(175);
        baseTree.insert(50);
        baseTree.insert(25);
        baseTree.insert(75);
        assertEquals(baseTree.getRoot().getData(),100);
        assertEquals(baseTree.getRoot().getLeft().getData(),50);
        assertEquals(baseTree.getRoot().getLeft().getLeft().getData(),25);
        assertEquals(baseTree.getRoot().getLeft().getRight().getData(),75);
        assertEquals(baseTree.getRoot().getRight().getData(),150);
        assertEquals(baseTree.getRoot().getRight().getLeft().getData(),125);
        assertEquals(baseTree.getRoot().getRight().getRight().getData(),175);
        assertNull(baseTree.getRoot().getLeft().getLeft().getLeft());
        assertNull(baseTree.getRoot().getLeft().getLeft().getRight());
        assertNull(baseTree.getRoot().getLeft().getRight().getLeft());
        assertNull(baseTree.getRoot().getLeft().getRight().getRight());
        assertNull(baseTree.getRoot().getRight().getLeft().getLeft());
        assertNull(baseTree.getRoot().getRight().getLeft().getRight());
        assertNull(baseTree.getRoot().getRight().getRight().getLeft());
        assertNull(baseTree.getRoot().getRight().getRight().getRight());

        Node<Integer> curr = baseTree.getRoot();
        Node<Integer> findR = baseTree.find(100);
        assertEquals(curr,findR);
        findR = baseTree.find(50);
        assertEquals(curr.getLeft(),findR);
        findR = baseTree.find(150);
        assertEquals(curr.getRight(),findR);
        findR = baseTree.find(25);
        assertEquals(curr.getLeft().getLeft(),findR);
        findR = baseTree.find(75);
        assertEquals(curr.getLeft().getRight(),findR);
        findR = baseTree.find(125);
        assertEquals(curr.getRight().getLeft(),findR);
        findR = baseTree.find(175);
        assertEquals(curr.getRight().getRight(),findR);
        findR = baseTree.find(30);
        assertNull(findR);
        findR = baseTree.find(200);
        assertNull(findR);

        curr = baseTree.getRoot();

        baseTree.recurRemove(75);
        assertNull(baseTree.recurFind(75));
        assertNull(curr.getLeft().getRight());
        baseTree.recurRemove(100);
        assertNull(baseTree.recurFind(100));
        assertEquals(curr.getData(),125);
        baseTree.recurRemove(125);
        assertNull(baseTree.recurFind(125));
        assertEquals(curr.getData(),150);
        assertEquals(curr.getRight().getData(),175);
        baseTree.recurRemove(25);
        assertNull(baseTree.recurFind(25));
        assertNull(curr.getLeft().getLeft());
        baseTree.recurRemove(150);
        assertNull(baseTree.recurFind(150));
        assertEquals(curr.getData(),175);
        baseTree.recurRemove(50);
        assertNull(baseTree.recurFind(50));
        assertNull(curr.getLeft());
        baseTree.recurRemove(175);
        assertNull(baseTree.recurFind(175));
        assertNull(baseTree.getRoot());
    }

    @Test
    void testRecur() {
        BST<Integer> baseTree = new BST<Integer>();
        baseTree.recurInsert(100);
        baseTree.recurInsert(150);
        baseTree.recurInsert(125);
        baseTree.recurInsert(175);
        baseTree.recurInsert(50);
        baseTree.recurInsert(25);
        baseTree.recurInsert(75);
        assertEquals(baseTree.getRoot().getData(),100);
        assertEquals(baseTree.getRoot().getLeft().getData(),50);
        assertEquals(baseTree.getRoot().getLeft().getLeft().getData(),25);
        assertEquals(baseTree.getRoot().getLeft().getRight().getData(),75);
        assertEquals(baseTree.getRoot().getRight().getData(),150);
        assertEquals(baseTree.getRoot().getRight().getLeft().getData(),125);
        assertEquals(baseTree.getRoot().getRight().getRight().getData(),175);
        assertNull(baseTree.getRoot().getLeft().getLeft().getLeft());
        assertNull(baseTree.getRoot().getLeft().getLeft().getRight());
        assertNull(baseTree.getRoot().getLeft().getRight().getLeft());
        assertNull(baseTree.getRoot().getLeft().getRight().getRight());
        assertNull(baseTree.getRoot().getRight().getLeft().getLeft());
        assertNull(baseTree.getRoot().getRight().getLeft().getRight());
        assertNull(baseTree.getRoot().getRight().getRight().getLeft());
        assertNull(baseTree.getRoot().getRight().getRight().getRight());

        Node<Integer> curr = baseTree.getRoot();
        Node<Integer> findR = baseTree.recurFind(100);
        assertEquals(curr,findR);
        findR = baseTree.recurFind(50);
        assertEquals(curr.getLeft(),findR);
        findR = baseTree.recurFind(150);
        assertEquals(curr.getRight(),findR);
        findR = baseTree.recurFind(25);
        assertEquals(curr.getLeft().getLeft(),findR);
        findR = baseTree.recurFind(75);
        assertEquals(curr.getLeft().getRight(),findR);
        findR = baseTree.recurFind(125);
        assertEquals(curr.getRight().getLeft(),findR);
        findR = baseTree.recurFind(175);
        assertEquals(curr.getRight().getRight(),findR);
        findR = baseTree.recurFind(30);
        assertNull(findR);
        findR = baseTree.recurFind(200);
        assertNull(findR);

        curr = baseTree.getRoot();
        assertFalse(baseTree.remove(60));
        assertTrue(baseTree.remove(75));
        assertNull(curr.getLeft().getRight());
        assertTrue(baseTree.remove(100));
        assertEquals(curr.getData(),125);
        assertTrue(baseTree.remove(125));
        assertEquals(curr.getData(),150);
        assertEquals(curr.getRight().getData(),175);
        assertTrue(baseTree.remove(25));
        assertNull(curr.getLeft().getLeft());
        assertTrue(baseTree.remove(150));
        assertEquals(curr.getData(),175);
        assertTrue(baseTree.remove(50));
        assertNull(curr.getLeft());
        assertTrue(baseTree.remove(175));
        assertNull(baseTree.getRoot());
        assertFalse(baseTree.remove(50));
    }

    @Test
    void compareTest() {
        int N = 1000;
        Random random = new Random();
        BST<Integer> myTree = new BST<>();
        BST<Integer> myRTree = new BST<>();
        ArrayList<Integer> currValues = new ArrayList<Integer>();
        for (int i = 1; i <= N; i++) {
            Integer x = random.nextInt(100000);
            myTree.insert(x);
            myRTree.recurInsert(x);
            assertTrue(compareTreesEqual(myTree.getRoot(),myRTree.getRoot()));
            currValues.add(x);
        }
        Collections.sort(currValues);
        ArrayList<Integer> vInTree = myTree.getValuesInOrder();
        assertTrue(arraysEqual(currValues,vInTree));
        for (int i = N; i > 0; i--) {
            int indx = random.nextInt(i);
            myTree.remove(currValues.get(indx));
            myRTree.recurRemove(currValues.get(indx));
            assertTrue(compareTreesEqual(myTree.getRoot(),myRTree.getRoot()));
            currValues.remove(currValues.get(indx));
            vInTree = myTree.getValuesInOrder();
            assertTrue(arraysEqual(currValues,vInTree));
        }
    }
// ---------- Lab 11: range query tests ----------

// Helper: element-by-element comparison of two Vectors, mirroring arraysEqual.
    private static Boolean vectorsEqual(Vector<Integer> v1, Vector<Integer> v2) {
        if (v1.size() != v2.size()) return false;
        for (int i = 0; i < v1.size(); i++) {
            if (v1.get(i).compareTo(v2.get(i)) != 0) return false;
        }
        return true;
    }

    // Helper: builds the tree from the lab handout (pre-order insertion of
    // 50 25 10 15 30 80 60 70 90 95 reproduces exactly that BST).
    private BST<Integer> buildLabTree() {
        BST<Integer> tree = new BST<Integer>();
        int[] vals = {50,25,10,15,30,80,60,70,90,95};
        for (int v : vals) {
            tree.insert(v);
        }
        return tree;
    }

    // Builds a Vector literal from varargs, so expected results read naturally.
    private Vector<Integer> vec(Integer... vals) {
        Vector<Integer> v = new Vector<Integer>();
        for (Integer x : vals) {
            v.add(x);
        }
        return v;
    }

    @Test
    void testRangeExampleFromLab() {
        // The exact example from the handout: low 35, high 75 -> 50, 60, 70.
        BST<Integer> tree = buildLabTree();
        Vector<Integer> inRange = tree.getValuesInRange(35,75);
        assertTrue(vectorsEqual(inRange,vec(50,60,70)));
    }

    @Test
    void testRangeBoundariesExclusive() {
        // Values equal to low or high must NOT be included (strictly between).
        // 50 and 80 exist in the tree, so choosing them as the bounds tests
        // that the boundary values themselves are excluded.
        BST<Integer> tree = buildLabTree();
        Vector<Integer> inRange = tree.getValuesInRange(50,80);
        assertTrue(vectorsEqual(inRange,vec(60,70)));

        // Just one value (25) lies strictly inside that gap.
        inRange = tree.getValuesInRange(15,30);
        assertTrue(vectorsEqual(inRange,vec(25)));

        // But a half-open pick of the same gap does catch both: (10,95) holds 15..90.
        inRange = tree.getValuesInRange(10,95);
        assertTrue(vectorsEqual(inRange,vec(15,25,30,50,60,70,80,90)));
    }

    @Test
    void testRangeDegenerate() {
        BST<Integer> tree = buildLabTree();

        // Range entirely below or above every value: nothing in it.
        assertTrue(vectorsEqual(tree.getValuesInRange(-100,0),vec()));
        assertTrue(vectorsEqual(tree.getValuesInRange(100,200),vec()));

        // Empty tree: no traversal possible, must return an empty Vector
        // rather than crash (the null-root base case).
        BST<Integer> empty = new BST<Integer>();
        assertTrue(vectorsEqual(empty.getValuesInRange(0,100),vec()));

        // Whole tree captured by a generous range.
        Vector<Integer> inRange = tree.getValuesInRange(-1,101);
        assertTrue(vectorsEqual(inRange,vec(10,15,25,30,50,60,70,80,90,95)));
    }

    @Test
    void testRangeAgainstOracle() {
        // Randomized cross-check: the oracle is a sorted ArrayList filtered by
        // the range predicate, computed independently of the tree. Any value
        // the tree returns that the oracle lacks (or ordering mismatch) fails.
        int N = 1000;
        Random random = new Random();
        BST<Integer> myTree = new BST<>();
        ArrayList<Integer> currValues = new ArrayList<Integer>();
        for (int i = 0; i < N; i++) {
            Integer x = random.nextInt(100000);
            myTree.insert(x);
            currValues.add(x);
        }
        Collections.sort(currValues);
        for (int trial = 0; trial < 100; trial++) {
            int a = random.nextInt(100000);
            int b = random.nextInt(100000);
            int low = Math.min(a,b);
            int high = Math.max(a,b);
            Vector<Integer> expected = new Vector<Integer>();
            for (Integer x : currValues) {
                if ((x.compareTo(low) > 0) && (x.compareTo(high) < 0)) {
                    expected.add(x);
                }
            }
            Vector<Integer> inRange = myTree.getValuesInRange(low,high);
            assertTrue(vectorsEqual(inRange,expected));
        }
    }

}