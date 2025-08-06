package pokemon;

public class Combate {
    public String jugarRonda(Entrenador e1, Entrenador e2, int ronda) {
        StringBuilder resultado = new StringBuilder();
        Pokemon p1 = e1.elegirPokemon(ronda);
        Pokemon p2 = e2.elegirPokemon(ronda);

        resultado.append("Ronda ").append(ronda + 1).append(":\n");
        resultado.append(e1.getNombre()).append(" elige a ").append(p1.getNombre()).append("\n");
        resultado.append(e2.getNombre()).append(" elige a ").append(p2.getNombre()).append("\n");

        boolean hab1 = p1.activarHabilidad();
        boolean hab2 = p2.activarHabilidad();

        if (hab1)
            resultado.append(p1.getNombre()).append(" activó habilidad: ").append(p1.getHabilidad().getNombre()).append("\n");
        if (hab2)
            resultado.append(p2.getNombre()).append(" activó habilidad: ").append(p2.getHabilidad().getNombre()).append("\n");

        int atk1 = p1.calcularAtaqueTotal(p2);
        int atk2 = p2.calcularAtaqueTotal(p1);

        resultado.append(p1.getNombre()).append(" tiene ataque total: ").append(atk1).append("\n");
        resultado.append(p2.getNombre()).append(" tiene ataque total: ").append(atk2).append("\n");

        if (atk1 > atk2) {
            resultado.append(e1.getNombre()).append(" gana la ronda\n");
            e1.aumentarRondasGanadas();
        } else if (atk2 > atk1) {
            resultado.append(e2.getNombre()).append(" gana la ronda\n");
            e2.aumentarRondasGanadas();
        } else {
            resultado.append("Empate\n");
        }

        p1.resetHabilidad();
        p2.resetHabilidad();

        return resultado.toString();
    }

    public String jugarTorneo(Entrenador e1, Entrenador e2) {
        StringBuilder reporte = new StringBuilder();
        for (int i = 0; i < 4; i++) {
            reporte.append(jugarRonda(e1, e2, i)).append("\n");
        }

        reporte.append("Resultado Final:\n");
        if (e1.getRondasGanadas() > e2.getRondasGanadas()) {
            reporte.append("Ganador del torneo: ").append(e1.getNombre());
        } else if (e2.getRondasGanadas() > e1.getRondasGanadas()) {
            reporte.append("Ganador del torneo: ").append(e2.getNombre());
        } else {
            reporte.append("El torneo terminó en empate");
        }

        return reporte.toString();
    }
}
