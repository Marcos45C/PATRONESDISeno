package FactoryMethod.ejPatronEjer3;

public class AplicarFacturaElectronica implements  GenerarPDF{
    @Override
    public void operation(){
        System.out.println("aplicando factura electronica");
    }
}
