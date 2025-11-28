package FactoryMethod.Ejemplo;

public class Cliente {
    public static void main(String[] args) {
        DBManager manager = new MySQLDBManager();
        DB mysql = manager.factoryMethod();
        mysql.operation(); // Salida: Soy MySQL


        manager = new OracleDBManager();
        DB oracle = manager.factoryMethod();
        oracle.operation(); // Salida: Soy Oracle
    }

}