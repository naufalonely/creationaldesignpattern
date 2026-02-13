package Factory_Method;

// Mobil.java
public class Mobil implements Vehicle {

    private String nomorPlat;

    public Mobil(String nomorPlat) {
        this.nomorPlat = nomorPlat;
    }

    @Override
    public void infoKendaraan() {
        System.out.println("Jenis Kendaraan : Mobil");
        System.out.println("Nomor Plat      : " + nomorPlat);
    }
}

