import java.util.Random;

public class Batalla {
    Random rnd = new Random();

    public void atacar(Jugador jugador, Enemigo enemigo){
        enemigo.recibirDaño(jugador.getAtaque());
        System.out.println("Jugador ataca a " + enemigo.getNombre() + " por " + jugador.getAtaque() + " puntos de daño");
    }

    public void usarPocion(Jugador jugador, String tipoPocion){
        if (jugador.cantidad>0){
            if(tipoPocion.equals("vida")){
                jugador.curar(50);
                System.out.println("Jugador usa poción de vida y recupera 50 puntos de vida");
            }
            else if(tipoPocion.equals("ataque")){
                jugador.aumentarAtaque(10);
                System.out.println("Jugador usa poción de ataque y aumenta 10 puntos de ataque");
            }
            jugador.cantidad--;
        }
        else{
            System.out.println("Jugador se ha quedado sin pociones, pierde un turno");
        }
    }

    public void aplicarHabilidad(Enemigo enemigo, Jugador jugador){
        String hab = enemigo.getHabilidad();
        if(hab.contains("Maldicion")){
            enemigo.curar(7);
            System.out.println(enemigo.getNombre() + " usa habilidad Maldicion Brutal y recupera 7 puntos de vida");
        }
        if(hab.contains("Golpe")){
            jugador.recibirDaño(6);
            System.out.println(enemigo.getNombre() + " usa habilidad Golpe Aplastante Jugador recibe 6 puntos de daño");
        }
        if(hab.contains("Grito")){
            enemigo.curar(10);
            System.out.println(enemigo.getNombre() + " usa habilidad Grito Fantasmal y recupera 10 puntos de vida");
        }
        if(hab.contains("Toque")){
            jugador.recibirDaño(4);
            System.out.println(enemigo.getNombre() + " usa habilidad Toque Etéreo Jugador recibe 4 puntos de daño");
        }
        if(hab.contains("Garra")){
            jugador.recibirDaño(9);
            System.out.println(enemigo.getNombre() + " usa habilidad Garra Venenosa Jugador recibe 9 puntos de daño");
        }
        if(hab.contains("Escama")){
            enemigo.curar(8);
            System.out.println(enemigo.getNombre() + " usa habilidad Escama de Acero y recupera 8 puntos de vida");
        }
    }

    public Enemigo[] obtenerEnemigos(int turno, Enemigo orco, Enemigo espectro, Enemigo dragon, Enemigo orcoMejorado, Enemigo espectroMejorado, Enemigo dragonMejorado){
        if(turno < 2){
            return new Enemigo[]{orco, espectro, dragon};
        } else {
            return new Enemigo[]{orcoMejorado, espectroMejorado, dragonMejorado};
        }
    }
}
