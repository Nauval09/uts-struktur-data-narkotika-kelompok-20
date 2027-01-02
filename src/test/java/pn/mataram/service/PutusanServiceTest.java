package pn.mataram.service;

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
}
