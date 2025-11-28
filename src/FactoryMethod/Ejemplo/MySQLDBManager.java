package FactoryMethod.Ejemplo;

// CreadorConcreto: Redefine el método de fabricación para devolver una instancia concreta.
//public class MySQLDBManager extends DBManager {
//    protected DB factoryMethod() {
//        return new MySQLDB(); // Retorna un ProductoConcreto
//    } //
//}
public class MySQLDBManager extends DBManager {
    // Debe ser PUBLIC porque sobrescribe un método público de DBManager
    @Override
    public DB factoryMethod() {
        return new MySQLDB();
    }
}