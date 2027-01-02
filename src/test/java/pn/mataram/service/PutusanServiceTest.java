package pn.mataram.service;

import pn.mataram.model.Putusan;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class PutusanServiceTest {

    @TempDir
    Path folder;

    private String baris(String caseId, String berat, String vonis) {
        return caseId + ",1/Pid.Sus/2026/PN Mtr,PN Mataram,2026-09-01,TRD-001,Sabu,"
                + berat + ",Pasal A,Pasal B,60," + vonis + ",200000000,BB,Berat,Ringan,1\n";
    }

    private int jumlahSetelahImpor(String isi) throws IOException {
        Path file = folder.resolve("uji.csv");
        Files.writeString(file, "header\n" + isi);
        PutusanService service = new PutusanService();
        service.imporCsv(file.toString());
        return service.getDaftarPutusan().size();
    }

    @Test
    void impor50Putusan() {
        PutusanService service = new PutusanService();
        service.imporCsv("data/putusan-50.csv");
        assertEquals(50, service.getDaftarPutusan().size());
    }

    @Test
    void caseIdGandaDitolak() throws IOException {
        assertEquals(1, jumlahSetelahImpor(baris("PUT-001", "1.5", "48") + baris("PUT-001", "2.0", "60")));
    }

    @Test
    void angkaNegatifDitolak() throws IOException {
        assertEquals(1, jumlahSetelahImpor(baris("PUT-001", "1.5", "48")
                + baris("PUT-002", "-1", "48") + baris("PUT-003", "1.5", "-5")));
    }
    
    private PutusanService serviceBerisi50() {
        PutusanService service = new PutusanService();
        service.imporCsv("data/putusan-50.csv");
        return service;
    }

    @Test
    void cariDataAdaTidakAdaDanBatas() {
        PutusanService service = serviceBerisi50();
        assertEquals("PUT-025", service.cariPutusan("PUT-025").getCaseId());
        assertEquals("PUT-001", service.cariPutusan("PUT-001").getCaseId());
        assertEquals("PUT-050", service.cariPutusan("PUT-050").getCaseId());
        assertNull(service.cariPutusan("PUT-999"));
    }

    @Test
    void hapusAwalTengahAkhir() {
        PutusanService service = serviceBerisi50();
        assertEquals("PUT-001", service.hapusPutusan(0).getCaseId());
        assertEquals("PUT-026", service.hapusPutusan(24).getCaseId());
        assertEquals("PUT-050", service.hapusPutusan(47).getCaseId());
        assertEquals(47, service.getDaftarPutusan().size());
        assertNull(service.cariPutusan("PUT-026"));
    }

    @Test
    void tambahLagiTigaDataYangDihapus() {
        PutusanService service = serviceBerisi50();
        Putusan pertama = service.hapusPutusan(0);
        Putusan kedua = service.hapusPutusan(0);
        Putusan ketiga = service.hapusPutusan(0);
        service.tambahPutusan(pertama);
        service.tambahPutusan(kedua);
        service.tambahPutusan(ketiga);
        assertEquals(50, service.getDaftarPutusan().size());
        assertSame(ketiga, service.getDaftarPutusan().get(49));
        assertThrows(IllegalArgumentException.class, () -> service.tambahPutusan(pertama));
    }

    @Test
    void auditMencatatOperasiTerakhirDiAtas() {
        PutusanService service = serviceBerisi50();
        Putusan dihapus = service.hapusPutusan(0);
        service.tambahPutusan(dihapus);
        assertEquals("TAMBAH: Menambahkan PUT-001", service.getRiwayatAudit().pop());
        assertEquals("HAPUS: Menghapus PUT-001 di indeks 0", service.getRiwayatAudit().pop());
    }
}
