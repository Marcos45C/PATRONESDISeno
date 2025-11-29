package PatronBuilder.ParcialMal.ejer2;


public class GlobalLogic {
    public static void main(String[] args) {

        //simulo un viaje normal con peso y distancia
        Transporte viaje= new Transporte.CalculadorDeEnvios(10,100).builder();
        System.out.println("Viaje sin nada " + viaje);

        Transporte viaje2=new Transporte.CalculadorDeEnvios(23,23)
                .CargaPesada()
                .builder();
        System.out.println("Viaje Expres " + viaje2);

    }
}
//lo mismo use  tipo de patron constructor (el de la pizza), lo vi mas por el lado de los atributos