class DatabaseConnection {

    // Single instance of the class
    private static DatabaseConnection instance;

    // Private constructor prevents object creation from outside
    private DatabaseConnection() {
        System.out.println("Database Connection Created");
    }

    // Synchronized method to get the single instance
    public static synchronized DatabaseConnection getConnection() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    // Display connection message
    public void display() {
        System.out.println("Connected to Database");
    }
}

// Main class
public class PatternsASS2 {
    public static void main(String[] args) {

        // Creating multiple references to the same instance
        DatabaseConnection db1 = DatabaseConnection.getConnection();
        DatabaseConnection db2 = DatabaseConnection.getConnection();

        db1.display();
        db2.display();

        // Check whether both references point to the same object
        if (db1 == db2) {
            System.out.println("Both references point to the same instance.");
        } else {
            System.out.println("Different instances.");
        }
    }
}
