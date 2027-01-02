package pn.mataram.structure;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DynamicArrayTest {

    private DynamicArray<String> buatData() {
        DynamicArray<String> data = new DynamicArray<>();
        data.add("A");
        data.add("B");
        data.add("C");
        return data;
    }

    @Test
    void tambahData() {
        DynamicArray<String> data = buatData();
        assertEquals(3, data.size());
        assertEquals("A", data.get(0));
        assertEquals("C", data.get(2));
    }

    @Test
    void hapusDataPertama() {
        DynamicArray<String> data = buatData();
        data.remove(0);
        assertEquals(2, data.size());
        assertEquals("B", data.get(0));
    }

    @Test
    void indeksDiLuarBatas() {
        DynamicArray<String> data = buatData();
        assertThrows(IndexOutOfBoundsException.class, () -> data.get(3));
    }

    @Test
    void hapusDataTengah() {
        DynamicArray<String> data = buatData();
        data.remove(1);
        assertEquals(2, data.size());
        assertEquals("C", data.get(1));
    }

    @Test
    void hapusDataTerakhir() {
        DynamicArray<String> data = buatData();
        data.remove(2);
        assertEquals(2, data.size());
        assertEquals("B", data.get(1));
    }

    @Test
    void sisipDiTengah() {
        DynamicArray<String> data = buatData();
        data.insert(1, "X");
        assertEquals(4, data.size());
        assertEquals("X", data.get(1));
        assertEquals("B", data.get(2));
    }

    @Test
    void resizeLebihDariSepuluh() {
        DynamicArray<String> data = new DynamicArray<>();
        for (int i = 1; i <= 11; i++) {
            data.add("Data" + i);
        }
        assertEquals(11, data.size());
        assertEquals("Data1", data.get(0));
        assertEquals("Data11", data.get(10));
    }
    
    @Test
    void setNullDitolak() {
        DynamicArray<String> data = buatData();
        assertThrows(IllegalArgumentException.class, () -> data.set(0, null));
        assertEquals("A", data.get(0));
    }
}
