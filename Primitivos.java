public class Primitivos {
    public static void main (String [] argls) {
        byte numeroByte = 7;
        System.out.println("numero = " + numeroByte);
        System.out.println("Tipo de byte a = " + Byte.BYTES);
        System.out.println("Tipo de byte aq = " + Byte.SIZE);
        System.out.println("valor maximo de un byte: " + Byte.MAX_VALUE);
        System.out.println("Valor minimo de un byte: "+ Byte.MIN_VALUE);

        short numeroShort = 30000;
        System.out.println("numeroShort = " + numeroShort);
        System.out.println("tipo swhort corresponde en byte a =" + Short.BYTES);
        System.out.println("tipo de short corresponde en bites a =" + Short.SIZE);
        System.out.println("valor maximo de short :" + Short.MAX_VALUE);
        System.out.println("valor minimo de short :" + Short.MIN_VALUE);

        int numeroInt = 32768;
        System.out.println("tipo int corresponde en byte a =" + Integer.BYTES);
        System.out.println("tipo int corresponde a bites a ="+ Integer.SIZE);
        System.out.println("valor maximo de un int: " + Integer.MAX_VALUE);
         System.out.println("valoer minimo de int :" + Integer.MIN_VALUE);

         long numeroLong = 2123234357456L;
         System.out.println("tipo long corresponde a byte a =" + Long.BYTES);
         System.out.println("tipo long corresponde a bites a = " + Long.SIZE);
         System.out.println("valor maximo de long es :"+ Long.MAX_VALUE);
         System.out.println("valor minimo de long es :" + Long.MIN_VALUE);

         // var es para usar distintos tipo de variables esta
        // va ir cambiando dependiendo si le ponemos la "l" o la "f"  o la "d" al final
     // ejemplo
        var numeroVar = 12454357635454D;

        // pontos flotantes

        float numeroFloat = 12.2e3f;
        // recuerda poner la "f al final"
        System.out.println("numero flotatnte recorrido 3 veces =" + numeroFloat);


    }
}
