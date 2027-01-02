package pn.mataram.structure;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomStackTest {

    private CustomStack<String> buatStack() {
        CustomStack<String> stack = new CustomStack<>(2);
        stack.push("A");
        stack.push("B");
        stack.push("C");
        return stack;
    }

    @Test
    void yangTerakhirMasukKeluarDuluan() {
        CustomStack<String> stack = buatStack();
        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void peekTidakMenghapusData() {
        CustomStack<String> stack = buatStack();
        assertEquals("C", stack.peek());
        assertEquals(3, stack.size());
    }

    @Test
    void popSaatKosongDitolak() {
        CustomStack<String> stack = new CustomStack<>(2);
        assertThrows(IllegalStateException.class, () -> stack.pop());
    }

    @Test
    void searchPreserveMenjagaIsiDanUrutan() {
        CustomStack<String> stack = buatStack();
        assertTrue(stack.searchPreserve("A"));
        assertFalse(stack.searchPreserve("Z"));
        assertEquals(3, stack.size());
        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
    }
    
    @Test
    void kapasitasNolTetapBisaPush() {
        CustomStack<String> stack = new CustomStack<>(0);
        stack.push("A");
        assertEquals("A", stack.pop());
    }
}
