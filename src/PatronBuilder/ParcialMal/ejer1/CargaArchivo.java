package PatronBuilder.ParcialMal.ejer1;

public class CargaArchivo {
    public static void main(String[] args) {

        Cargar archivoCarga1=new Cargar.CalculadorDeEnvios()
                .drawio()
                .builder();
        System.out.println("Se creo tipo  " + archivoCarga1);

        Cargar archivoCarga2=new Cargar.CalculadorDeEnvios()
                .excel()
                .builder();
        System.out.println("Se creo tipo  " + archivoCarga2);

    }
}
//use tipo de patron constructor (el de la pizza), lo vi mas por el lado de los atributos