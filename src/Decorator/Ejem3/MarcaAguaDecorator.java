package Decorator.Ejem3;

public class MarcaAguaDecorator extends DocumentoDecorator {

    public MarcaAguaDecorator(Documento componente) {
        super(componente);
    }

    @Override
    public void imprimir() {
        // 1. Añade la responsabilidad antes de la operación base
        System.out.println(">>> Aplicando MARCA DE AGUA: 'CONFIDENCIAL' <<<");

        // 2. Llama al componente envuelto (imprime el documento base o el siguiente decorador)
        super.imprimir();
    }
}