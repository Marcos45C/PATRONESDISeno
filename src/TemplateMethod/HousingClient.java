package TemplateMethod;

public class HousingClient {
    public static void main(String[] args) {

        // Construyendo una casa de madera
        HouseTemplate houseType1 = new WoodenHouse();
        System.out.println("--- Construyendo Casa de Madera ---");
        houseType1.buildHouse(); // Llama al método plantilla [6]

        System.out.println("\n----------------------------");

        // Construyendo una casa de vidrio
        HouseTemplate houseType2 = new GlassHouse();
        System.out.println("--- Construyendo Casa de Vidrio ---");
        houseType2.buildHouse(); // Llama al mismo método plantilla [6]
    }
}