package pokemon;

public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        String resultado = controlador.iniciarTorneo();
        System.out.println(resultado);
    }
}
