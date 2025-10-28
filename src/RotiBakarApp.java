import java.util.Scanner;

/**
 * Program Nota Pemesanan Roti Bakar
 * Tugas 1 - Pemrograman Lanjut
 * Fitur:
 * - Pilih rasa roti
 * - Input jumlah
 * - Hitung total harga
 * - Tampilkan nota
 */
public class RotiBakarApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== APLIKASI NOTA PEMESANAN ROTI BAKAR ===");
        System.out.println("Menu Rasa Roti Bakar:");
        System.out.println("1. Vanila  - Rp 10.000");
        System.out.println("2. Coklat  - Rp 12.000");
        System.out.println("3. Kacang  - Rp 11.000");
        System.out.println("4. Keju    - Rp 15.000");
        System.out.println("------------------------------------------");

        System.out.print("Pilih rasa (1/2/3): ");
        int pilihan = input.nextInt();

        System.out.print("Masukkan jumlah pesanan: ");
        int jumlah = input.nextInt();

        // Buat objek RotiBakar dan Nota Pemesanan
        RotiBakar roti = new RotiBakar(pilihan, jumlah);
        NotaPemesanan nota = new NotaPemesanan(roti);

        // Tampilin hasil nota
        nota.tampilkanNota();

        input.close();
    }
}

//Class Model untuk Roti Bakar
class RotiBakar {
    private String rasa;
    private int harga;
    private int jumlah;

    public RotiBakar(int pilihan, int jumlah) {
        switch (pilihan) {
            case 1 -> {
                rasa = "Vanila";
                harga = 10000;
            }
            case 2 -> {
                rasa = "Coklat";
                harga = 12000;
            }
            case 3 -> {
                rasa = "Kacang";
                harga = 11000;
            }
            case 4 -> {
                rasa = "Keju";
                harga = 15000;
            }
            default -> {
                System.out.println("Pilihan tidak valid! Roti default: Vanila");
                rasa = "Vanila";
                harga = 10000;
            }
        }
        this.jumlah = jumlah;
    }

    public String getRasa() {
        return rasa;
    }

    public int getHarga() {
        return harga;
    }

    public int getJumlah() {
        return jumlah;
    }

    /**
     * Custom Live Template dapat diterapkan di blok perhitungan ini:
     * Abbreviation: totalcalc
     * Template:
     * double total = harga * jumlah;
     * return total;
     */
    public double hitungTotal() {
        return harga * jumlah;
    }
}

/**
 * Class Model untuk Nota Pemesanan
 */
class NotaPemesanan {
    private RotiBakar roti;

    public NotaPemesanan(RotiBakar roti) {
        this.roti = roti;
    }

    public void tampilkanNota() {
        System.out.println("\n===== NOTA PEMESANAN =====");
        System.out.println("Rasa Roti Bakar : " + roti.getRasa());
        System.out.println("Harga Satuan    : Rp " + roti.getHarga());
        System.out.println("Jumlah Pesanan  : " + roti.getJumlah());
        System.out.println("---------------------------");
        System.out.println("Total Bayar     : Rp " + roti.hitungTotal());
        System.out.println("===========================");
        System.out.println("Terima kasih sudah memesan!");
    }
}
