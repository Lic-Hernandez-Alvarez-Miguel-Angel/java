public class Caracteres {
    public static void main(String[] args){
        char caracteres ='\u0040';
        char decimal = 64;
         System.out.println("caracter =" + caracteres);
         System.out.println("decimal =" + decimal);
         // a qui es donde aparece verdadero o falso
         System.out.println("asi es como se realizan las comparaciones : "+ (caracteres==decimal));



         if (caracteres==decimal){
             System.out.println("es verdadero");
         }
         else {
             System.out.println(" es falso ");
         }
         char espacio ='\u0020';
         char retroceso ='\b';
         char tabulador ='\t';
         char nuevaLinea ='\n';
         char retornoCarro ='\r';
         System.out.println("char corresponde al valor: "+ nuevaLinea + decimal);


    }
}
