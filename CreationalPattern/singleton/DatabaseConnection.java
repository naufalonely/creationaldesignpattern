// DatabaseConnection.java
public class DatabaseConnection {
    // static instance (satu-satunya objek)
    private static DatabaseConnection instance;
    // contoh atribut
    private String connectionString;
    // constructor PRIVATE
    private DatabaseConnection() {
        connectionString = "jdbc:mysql://localhost:3306/parkir_db";
    }
    // method global untuk mendapatkan instance
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }
    public void connect() {
        System.out.println("Terhubung ke database: " + connectionString);
    }
    public void disconnect() {
        System.out.println("Koneksi database ditutup");
    }
}