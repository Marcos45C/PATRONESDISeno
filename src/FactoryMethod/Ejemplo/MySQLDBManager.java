package FactoryMethod.Ejemplo;


public class MySQLDBManager extends DBManager {
    // Debe ser PUBLIC porque sobrescribe un método público de DBManager
    @Override
    public DB factoryMethod() {
        return new MySQLDB();
    }
}