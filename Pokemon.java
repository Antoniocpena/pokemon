package pokemon;

public class Pokemon {
    private String nombre;
    private String tipo;
    private int ataque;
    private int defensa;
    private Habilidad habilidad;
    private boolean habilidadActiva = false;

    public Pokemon(String nombre, String tipo, int ataque, int defensa, Habilidad habilidad) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.ataque = ataque;
        this.defensa = defensa;
        this.habilidad = habilidad;
    }

    public boolean activarHabilidad() {
        habilidadActiva = habilidad.seActiva();
        return habilidadActiva;
    }

    public int calcularAtaqueTotal(Pokemon enemigo) {
        int tipoBonus = obtenerBonusPorTipo(this.tipo, enemigo.tipo);
        int totalAtaque = ataque + (habilidadActiva && habilidad.getEfecto().equals("ataque") ? habilidad.getValor() : 0);
        int defensaEnemigo = enemigo.defensa + (enemigo.habilidadActiva && enemigo.habilidad.getEfecto().equals("defensa") ? enemigo.habilidad.getValor() : 0);
        return totalAtaque + tipoBonus - defensaEnemigo;
    }

    private int obtenerBonusPorTipo(String atacante, String defensor) {
        if ((atacante.equals("Fuego") && defensor.equals("Planta")) ||
            (atacante.equals("Planta") && defensor.equals("Agua")) ||
            (atacante.equals("Agua") && defensor.equals("Fuego")) ||
            (atacante.equals("Eléctrico") && defensor.equals("Agua"))) {
            return 20;
        } else if ((atacante.equals("Fuego") && defensor.equals("Agua")) ||
                   (atacante.equals("Agua") && defensor.equals("Planta")) ||
                   (atacante.equals("Planta") && defensor.equals("Fuego"))) {
            return -10;
        }
        return 0;
    }

    public void resetHabilidad() {
        habilidadActiva = false;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public boolean isHabilidadActiva() {
        return habilidadActiva;
    }

    public Habilidad getHabilidad() {
        return habilidad;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getDefensa() {
        return defensa;
    }
}
