package Utils;

public class Utils {
    public static void limpiaPantalla(){
        for (int i = 0; i < 100; i++) {
            IO.println();
        }
    }


    public static void pulsaParaContinuar(){
        IO.readln("Pulsa enter para continuar");
    }

}
