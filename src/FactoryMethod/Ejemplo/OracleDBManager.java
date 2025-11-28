package FactoryMethod.Ejemplo;
//public class OracleDBManager extends DBManager {
//    protected DB factoryMethod() {
//        return new OracleDB(); // Retorna un ProductoConcreto
//    } //
//}
public class OracleDBManager extends DBManager {
    @Override
    // CORREGIDO: Debe ser PUBLIC para sobrescribir un método público
    public DB factoryMethod() {
        return new OracleDB();
    }
}