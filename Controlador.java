package pokemon;

public class Controlador {
    private Entrenador entrenador1;
    private Entrenador entrenador2;
    private Combate batalla;

    public Controlador() {
        this.entrenador1 = new Entrenador("Ash");
        this.entrenador2 = new Entrenador("Misty");
        this.batalla = new Combate();
        inicializarPokemones();
    }

    private void inicializarPokemones() {
        entrenador1.agregarPokemon(new Pokemon("Charizard", "Fuego", 78, 50, new Habilidad("Lanzallamas", "ataque", 15, 35)));
        entrenador1.agregarPokemon(new Pokemon("Venusaur", "Planta", 80, 60, new Habilidad("Rayo Solar", "ataque", 20, 40)));
        entrenador1.agregarPokemon(new Pokemon("Jolteon", "Eléctrico", 65, 45, new Habilidad("Trueno", "ataque", 10, 55)));
        entrenador1.agregarPokemon(new Pokemon("Arcanine", "Fuego", 90, 50, new Habilidad("Colmillo Ígneo", "ataque", 15, 30)));

        entrenador2.agregarPokemon(new Pokemon("Blastoise", "Agua", 79, 55, new Habilidad("Hidrobomba", "ataque", 10, 40)));
        entrenador2.agregarPokemon(new Pokemon("Vileplume", "Planta", 75, 55, new Habilidad("Drenadoras", "defensa", 20, 35)));
        entrenador2.agregarPokemon(new Pokemon("Electrode", "Eléctrico", 60, 50, new Habilidad("Chispa", "ataque", 15, 45)));
        entrenador2.agregarPokemon(new Pokemon("Gyarados", "Agua", 95, 60, new Habilidad("Aqua Cola", "ataque", 15, 50)));
        }

    public String iniciarTorneo() {
        return batalla.jugarTorneo(entrenador1, entrenador2);
    }
}
