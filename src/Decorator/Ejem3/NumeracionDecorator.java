package Decorator.Ejem3;

public class NumeracionDecorator extends DocumentoDecorator {

    public NumeracionDecorator(Documento componente) {
        super(componente);
    }

    @Override
    public void imprimir() {
        // 1. Llama al componente envuelto (imprime el documento o el decorador anterior)
        super.imprimir();

        // 2. Añade la responsabilidad después de la impresión base
        System.out.println(">>> Añadiendo Numeración de Páginas (Pág. 1 de 1) <<<");
    }
}