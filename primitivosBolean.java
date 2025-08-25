public class primitivosBolean {
    public static void main(String [] args){

        boolean datoLogico = true;
        System.out.println("datos que son logicos = " + datoLogico);

        double d = 987234.23e-3;
        System.out.println("valor real de d =" + d);

        float f = 1.213e2f;
        System.out.println("valor real de f = "+ f);

        datoLogico = d<f ;
        System.out.println("el valor es :" + datoLogico);
        boolean numero = (3-2==1);
        System.out.println("el valor va a decir si es verdadero o falso :" + numero);
    }
}
