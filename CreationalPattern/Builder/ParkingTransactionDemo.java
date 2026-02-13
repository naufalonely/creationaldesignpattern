package Builder;
// ParkingTransactionDemo.java
public class ParkingTransactionDemo {

    public static void main(String[] args) {

        ParkingTransaction transaksi =
                new ParkingTransaction.ParkingTransactionBuilder()
                        .setNomorPlat("D 1234 ABC")
                        .setJenisKendaraan("Motor")
                        .setWaktuMasuk("08:00")
                        .setWaktuKeluar("10:00")
                        .setTarif(2000)
                        .setTotalBayar(4000)
                        .build();

        transaksi.showTransaction();
    }
}
