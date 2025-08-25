import javax.swing.*;

public class SistemasNumericos {
    public static void main(String [] args){
        String numeroString = JOptionPane.showInputDialog(null,"Ingrese un numero");
        int numeroDecimal1 =Integer.parseInt(numeroString);
        System.out.println("numero decimal es :" + numeroDecimal1);
    System.out.println("numero Decimal =" + numeroDecimal1);
    System.out.println("numero binario de :" + numeroDecimal1+ " = " + Integer.toBinaryString(numeroDecimal1));

    int numeroBinario = 0b111110100;
    System.out.println("numero binario a decimal :" + numeroBinario);
 // clase 21 tode este tema se encuentra  en esta clase

    }
}
