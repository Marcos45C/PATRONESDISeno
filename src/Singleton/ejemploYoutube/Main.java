package Singleton.ejemploYoutube;

public class Main {
    public static void main (String[] args){
//        UsuarioServicio usuarioServicio = new UsuarioServicio(new Versiob(2,0,0));
//        CarritoDeCompraServicio carritoDeCompraServicio= new CarritoDeCompraServicio(new Versiob(1,0,8));
        //que pasaria si cambia la version y no se actualiza en la otra ? ejemplo carrito version 1.0 pero usuario esta en 2.0
        //una soluccion seria hacer una variable y de ahi pasarle a los dos, asi =

//        Versiob versiob =  Versiob.getInstance();
        UsuarioServicio usuarioServicio = new UsuarioServicio(Versiob.getInstance());
        CarritoDeCompraServicio carritoDeCompraServicio= new CarritoDeCompraServicio(Versiob.getInstance());
        //pero acarrea mas cosas, para esto esta el patron de diseño singleton

    }
}
