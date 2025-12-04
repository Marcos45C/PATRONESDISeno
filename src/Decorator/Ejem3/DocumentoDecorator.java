package Decorator.Ejem3;

public abstract class DocumentoDecorator implements Documento {
    // Referencia al componente envuelto, que puede ser DocumentoBase
    // o cualquier otro Decorador
    protected Documento componente;

    // Constructor que recibe el Documento a envolver
    public DocumentoDecorator(Documento componente) {
        this.componente = componente;
    }

    // El método 'imprimir' por defecto delega la llamada
    // a la implementación original (o al siguiente decorador)
    @Override
    public void imprimir() {
        this.componente.imprimir();
    }
}