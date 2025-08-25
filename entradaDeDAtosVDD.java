import javax.swing.*;

public class entradaDeDAtosVDD {
    public static void main(String[] args) {


/*  Esto es parte de una mala practica en el codigo de abajo estara bien checarlo

    String numeroStrig= JOptionPane.showInputDialog(null,"ingrese un numero entero");
        int numeroDecimal=Integer.parseInt(numeroStrig);
       //int numeroDecimal=JOptionPane.showConfirmDialog(null,"ingrese un numero entero");
        System.out.println("nimero decimal=" + numeroDecimal);
        System.out.println("numero binario de: "+ numeroDecimal+ "=" + Integer.toBinaryString(numeroDecimal) );

        int numeroBinario= 0b11110;
                System.out.println("numero binario =" + numeroBinario);
                System.out.println("numero octal de "+ numeroDecimal +"="+Integer.toOctalString(numeroDecimal));

         int numeroOctal = 036;
          System.out.println("numero octal = " + numeroOctal);
          System.out.println("numero exadecimal de :" + numeroDecimal+ "=" + Integer.toHexString(numeroDecimal));

String mensaje="numero binario de: "+ numeroDecimal+ "=" + Integer.toBinaryString(numeroDecimal);
mensaje +="\nnumero octal de "+ numeroDecimal +"="+Integer.toOctalString(numeroDecimal);
mensaje +="\nnumero exadecimal de :" + numeroDecimal+ "=" + Integer.toHexString(numeroDecimal);
JOptionPane.showMessageDialog(null,mensaje);*/
        String numeroString = JOptionPane.showInputDialog(null,"ingrese un numero entero");
        int numeroDecimal = 0;
try{
    numeroDecimal = Integer.parseInt(numeroString);
}catch(NumberFormatException e ){
    JOptionPane.showMessageDialog(null,"Error debe de ingresar un numero entero" );
    main(args);
    System.exit (0);
}


        //int numeroDecimal=JOptionPane.showConfirmDialog(null,"ingrese un numero entero");
        String mensajeBinario="\nnumero octal de "+ numeroDecimal +"="+Integer.toOctalString(numeroDecimal);
        System.out.println("nimero decimal=" + numeroDecimal);
        System.out.println("numero binario de: "+ numeroDecimal+ "=" + Integer.toBinaryString(numeroDecimal) );

        String mensajeOctal ="\nnumero exadecimal de :" + numeroDecimal+ "=" + Integer.toHexString(numeroDecimal);
        int numeroBinario= 0b11110;
        System.out.println("numero binario =" + numeroBinario);
        System.out.println(mensajeBinario);


        String mensajeHexa ="\nnumero exadecimal de :" + numeroDecimal+ "=" + Integer.toHexString(numeroDecimal);
        int numeroOctal = 036;
        System.out.println("numero octal = " + numeroOctal);
        System.out.println(mensajeOctal);

        String mensaje= mensajeBinario;
        mensaje +=mensajeOctal;
        mensaje +=mensajeHexa;
        JOptionPane.showMessageDialog(null,mensaje);
    }
}


