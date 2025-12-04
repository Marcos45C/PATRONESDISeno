package FactoryMethod.ejPatronEjer3;

public class FacturaElectronica extends MetodoFabricacionPDF {
    @Override
    protected GenerarPDF factoryMethod(){
        return new AplicarFacturaElectronica();
    }
}
