package failsoq;
import utilidades.Util;

public class Sumar {
    public static void main(String[] arg) throws Exception {
        //definir variables
        int numero1 = 9;
        int numero2 = 8;
        int numero3 = 4;
        int numero4 = 4;
        int suma = 0;
        String respuesta = "si";

        while (respuesta.equalsIgnoreCase("si")) {
        Util.encabezado("sumar numeros", 50);
        
        numero1 = Util.leerNumeroEntero("Ingresa primer numero");
        numero2 = Util.leerNumeroEntero("Ingresa segundo numero");
        numero3 = Util.leerNumeroEntero("Ingresa tercer numero");
        numero4 = Util.leerNumeroEntero("Ingresa cuarto numero");
        
        suma = calcularSuma(numero1, numero2, numero3, numero4);
        
        Util.linea(50);
        System.out.println("La suma es " + suma);
        Util.linea(50);
        respuesta = Util.leerTexto("Desea continuar, Si o No?");
        if (respuesta.equalsIgnoreCase("no")) {
            break;
        } else {
            System.out.println("Debe escribir Si o No");
            continue;
        }  
    }
}

    public static int calcularSuma(int... numeros) {
        int sumatoria = 0;
        for (int i : numeros) {
            sumatoria += i;
        }
        return sumatoria;
        }
}
