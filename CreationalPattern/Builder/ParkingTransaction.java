package Builder;
// ParkingTransaction.java
public class ParkingTransaction {

    private String nomorPlat;
    private String jenisKendaraan;
    private String waktuMasuk;
    private String waktuKeluar;
    private double tarif;
    private double totalBayar;

    // constructor PRIVATE (dipanggil oleh Builder)
    private ParkingTransaction(ParkingTransactionBuilder builder) {
        this.nomorPlat = builder.nomorPlat;
        this.jenisKendaraan = builder.jenisKendaraan;
        this.waktuMasuk = builder.waktuMasuk;
        this.waktuKeluar = builder.waktuKeluar;
        this.tarif = builder.tarif;
        this.totalBayar = builder.totalBayar;
    }

    public void showTransaction() {
        System.out.println("=== Transaksi Parkir ===");
        System.out.println("Plat Nomor     : " + nomorPlat);
        System.out.println("Jenis Kendaraan: " + jenisKendaraan);
        System.out.println("Waktu Masuk    : " + waktuMasuk);
        System.out.println("Waktu Keluar   : " + waktuKeluar);
        System.out.println("Tarif / Jam    : " + tarif);
        System.out.println("Total Bayar    : " + totalBayar);
    }

    // Builder (Static Inner Class)
    public static class ParkingTransactionBuilder {

        private String nomorPlat;
        private String jenisKendaraan;
        private String waktuMasuk;
        private String waktuKeluar;
        private double tarif;
        private double totalBayar;

        public ParkingTransactionBuilder setNomorPlat(String nomorPlat) {
            this.nomorPlat = nomorPlat;
            return this;
        }
        public ParkingTransactionBuilder setJenisKendaraan(String jenisKendaraan) {
            this.jenisKendaraan = jenisKendaraan;
            return this;
        }
        public ParkingTransactionBuilder setWaktuMasuk(String waktuMasuk) {
            this.waktuMasuk = waktuMasuk;
            return this;
        }
        public ParkingTransactionBuilder setWaktuKeluar(String waktuKeluar) {
            this.waktuKeluar = waktuKeluar;
            return this;
        }
        public ParkingTransactionBuilder setTarif(double tarif) {
            this.tarif = tarif;
            return this;
        }
        public ParkingTransactionBuilder setTotalBayar(double totalBayar) {
            this.totalBayar = totalBayar;
            return this;
        }
        public ParkingTransaction build() {
            return new ParkingTransaction(this);
        }
    }
}

