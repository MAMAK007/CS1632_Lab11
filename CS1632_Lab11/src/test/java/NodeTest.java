import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NodeTest {

    // Testing with Integer, though arguably should check when using a T that is a class
    //   that implements comparable



    @Test
    void testNodeStuff() {
        Node<Integer> baseRoot = new Node<Integer>(100);
        Node<Integer> toAdd = new Node<Integer>(150);
        baseRoot.setRight(toAdd);
        toAdd = new Node<Integer>(50);
        baseRoot.setLeft(toAdd);
        toAdd = new Node<Integer>(175);
        baseRoot.getRight().setRight(toAdd);
        toAdd = new Node<Integer>(125);
        baseRoot.getRight().setLeft(toAdd);
        toAdd = new Node<Integer>(75);
        baseRoot.getLeft().setRight(toAdd);
        toAdd = new Node<Integer>(25);
        baseRoot.getLeft().setLeft(toAdd);
        assertEquals(baseRoot.getData(),100);
        assertEquals(baseRoot.getLeft().getData(),50);
        assertEquals(baseRoot.getLeft().getLeft().getData(),25);
        assertEquals(baseRoot.getLeft().getRight().getData(),75);
        assertEquals(baseRoot.getRight().getData(),150);
        assertEquals(baseRoot.getRight().getLeft().getData(),125);
        assertEquals(baseRoot.getRight().getRight().getData(),175);
        assertNull(baseRoot.getLeft().getLeft().getLeft());
        assertNull(baseRoot.getLeft().getLeft().getRight());
        assertNull(baseRoot.getLeft().getRight().getLeft());
        assertNull(baseRoot.getLeft().getRight().getRight());
        assertNull(baseRoot.getRight().getLeft().getLeft());
        assertNull(baseRoot.getRight().getLeft().getRight());
        assertNull(baseRoot.getRight().getRight().getLeft());
        assertNull(baseRoot.getRight().getRight().getRight());
    }

}