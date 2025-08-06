package pokemon;

public class Entrenador {
    private String nombre;
    private Pokemon[] pokemones;
    private int rondasGanadas;
    private int contador;

    public Entrenador(String nombre) {
        this.nombre = nombre;
        this.pokemones = new Pokemon[4];
        this.rondasGanadas = 0;
        this.contador = 0;
    }

    public String agregarPokemon(Pokemon p) {
        if (contador < 4) {
            pokemones[contador] = p;
            contador++;
            return "Pokémon agregado: " + p.getNombre();
        } else {
            return "El entrenador ya tiene 4 Pokémon.";
        }
    }

    public Pokemon elegirPokemon(int ronda) {
        if (ronda >= 0 && ronda < 4) {
            return pokemones[ronda];
        } else {
            return null; 
        }
    }

    public void aumentarRondasGanadas() {
        rondasGanadas++;
    }

    public int getRondasGanadas() {
        return rondasGanadas;
    }

    public String getNombre() {
        return nombre;
    }

    public Pokemon[] getPokemones() {
        return pokemones;
    }
}

