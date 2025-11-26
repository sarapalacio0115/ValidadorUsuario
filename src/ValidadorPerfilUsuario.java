import java.util.Scanner;

public class ValidadorPerfilUsuario {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String nombreUsuario;
        int edad;
        double saldoCuenta;
        boolean esPremium;

        System.out.print("Hol! Por favor ingresa tu nombre de usuario: ");
        nombreUsuario = entrada.nextLine();

        System.out.print("Hol! Por favor ingresa tu edad: ");
        edad = entrada.nextInt();

        System.out.print("Hol! Por favor ingresa tu saldo: ");
        saldoCuenta = entrada.nextDouble();

        System.out.print("¿Eres premium? (true/false): ");
        esPremium = entrada.nextBoolean();

        entrada.nextLine();

        boolean accesoExclusivo = edad >= 18 && esPremium;
        boolean calificaPromocion = saldoCuenta > 1000 || edad < 25;
        boolean perfilIncompleto = saldoCuenta == 0 || !nombreUsuario.equals("invitado");
        boolean perfilActivoTotal = !perfilIncompleto && (accesoExclusivo || calificaPromocion);

        System.out.println("\n===== RESULTADO =====");
        System.out.println("Acceso exclusivo: " + accesoExclusivo);
        System.out.println("Califica promoción: " + calificaPromocion);
        System.out.println("Perfil incompleto: " + perfilIncompleto);
        System.out.println("Perfil activo total: " + perfilActivoTotal);

        entrada.close();
    }
}
