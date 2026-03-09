import Util.PasswordUtils;

public class GenerarHash {
    public static void main(String[] args) {
        String passwordPlano = "##Mermelada1413"; // tu contraseña original
        String hash = PasswordUtils.cifrar(passwordPlano);
        System.out.println("Hash generado: " + hash);
    }
}