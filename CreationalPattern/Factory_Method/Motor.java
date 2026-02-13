package Factory_Method;

// Motor.java
public class Motor implements Vehicle {

    private String nomorPlat;

    public Motor(String nomorPlat) {
        this.nomorPlat = nomorPlat;
    }

    @Override
    public void infoKendaraan() {
        System.out.println("Jenis Kendaraan : Motor");
        System.out.println("Nomor Plat      : " + nomorPlat);
    }
}

