import java.util.ArrayList;

class KeuanganManager {
    private ArrayList<CatatanKeuangan> daftarCatatan = new ArrayList<>();

    public void tambahCatatan(CatatanKeuangan catatan) {
        daftarCatatan.add(catatan);
        System.out.println("Catatan berhasil ditambahkan!");
    }

    public void tampilkanCatatan() {
        if (daftarCatatan.isEmpty()) {
            System.out.println("Belum ada catatan keuangan.");
            return;
        }
        daftarCatatanKeuangan();
    }

    private void daftarCatatanKeuangan() {
        System.out.println("\n--- Daftar Catatan Keuangan ---");
        for (int i = 0; i < daftarCatatan.size(); i++) {
            System.out.println((i + 1) + ". " + daftarCatatan.get(i));
        }
    }

    public void hapusCatatan(int index) {
        if (index >= 0 && index < daftarCatatan.size()) {
            daftarCatatan.remove(index);
            System.out.println("Catatan berhasil dihapus.");
        } else {
            System.out.println("Nomor catatan tidak valid.");
        }
    }

    public double hitungSaldo() {
        double total = 0;
        for (CatatanKeuangan c : daftarCatatan) {
            total += c.getJumlah();
        }
        return total;
    }
}
