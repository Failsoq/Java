package failsoq;

import utilidades.Alumno;
import utilidades.Util;

public class Registro {
    public static void main(String[] args) {
        Alumno alumno = new Alumno(
            "32.096.462", 
            "cesar", 
            "alvarez", 
            20, 
            1.73, 
            1000, 
            true, 
            1
        );

        verDatosAlumno(alumno);
    }

    private static void verDatosAlumno(Alumno alumno) {
        Util.encabezado("datos del alumno", 50);
        System.out.println("Cédula: " + alumno.getCedula());
        var nombreCompleto = alumno.getNombre() + " " + alumno.getApellido();
        System.out.println("Nombre y Apellido: " + nombreCompleto);
        System.out.printf("Edad: %d años %n", alumno.getEdad());
        System.out.printf("Altura: %.2f Mts %n", alumno.getAltura());
        System.out.printf("Matricula: %.2f USDT %n", alumno.getMatricula());
        System.out.println("Sexo: " + obtenerSexo(alumno.isSexo()));
        System.out.println("Turno: " + obtenerTurno(alumno.getTurno()));
        Util.linea(50);
    }

    private static String obtenerTurno(int turno) {
        String resultado = switch (turno) {
        case 1 -> "Mañana";
        case 2 -> "Tarde";
        case 3 -> "Noche";
        default -> "No tiene turno";
        };
        return resultado;
    }

    private static String obtenerSexo(boolean sexo) {
        if (sexo) {
            return "Femenino";
        } else {
            return "Masculino";
        }
    }
}
