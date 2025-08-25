public class Tarea1 {
    public static void main (String [] args){
        String saludar = "hola";
        // Esta parte mos ayuda a imprimir como si fuera un objeto
        System.out.println(saludar);
        // todo lo de abajo se pone en mayusculas eso es el .toUpperCase
        System.out.println("saludar = " + saludar.toUpperCase());
        // tipo de datos primitivos
        int numero = 10;
        System.out.println("numero = "+ numero);
        // clase que embuelben al primitivo ejemplos Interger
        Integer numero1 = 10 ;

        /* aqui estamos definienfdo con el numewro que estaba arriba
        para indicar el is que nombre va a salir si el de miguel o andrez
        */

        String nombre;
        nombre ="Andrez";
        if (numero > 10 ){
            nombre = "Miguel";
        }
        System.out.println("nombre que tiene que salir es = " + nombre);

        //

    }
}
