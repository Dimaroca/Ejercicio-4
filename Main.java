import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();
        Batalla batalla = new Batalla();

        System.out.println("CONSEJO: Todas las habilidades tienen 1 entre 3 de suceder pon atención");
        System.out.println("Selecciona tu clase:");
        System.out.println("1. Luchador");
        System.out.println("2. Explorador");
        int clase = sc.nextInt(); 

        Jugador jugador = new Jugador("", 0, 20, "Poción", 0);

        if(clase==1){
            jugador.setNombre("Luchador");
            jugador.setVida(100);
            jugador.setCantidad(3);
        }
        else{
            jugador.setNombre("Explorador");
            jugador.setVida(80);
            jugador.setCantidad(5);
        }


        Enemigo orco = new Enemigo("Orco", 68, 30, "Golpe Aplastante (Enemigo inflinge 1 puntos de daño)");
        Enemigo espectro = new Enemigo("Espectro", 90, 17, "Toque etéreo (Enemigo inflinge 2 puntos de daño)");
        Enemigo dragon = new Enemigo("Dragon", 85, 25, "Escama de Acero (Enemigo recupera 4 puntos de vida)");

        Enemigo orcoMejorado = new Enemigo("Orco Lider", 78, 35, "Maldicion Brutal (Enemigo recupera 3 puntos de vida) Golpe Aplastante (Enemigo inflinge 1 puntos de daño)");
        Enemigo espectroMejorado = new Enemigo("Espectro Milenario", 100, 20, "Grito Fantasmal(Enemigo recupera 2 puntos de vida) Toque etéreo (Enemigo inflinge 2 puntos de daño)");
        Enemigo dragonMejorado = new Enemigo("Drakaris", 95, 30, "Escama de Acero (Enemigo recupera 4 puntos de vida) Garra venenosa (Enemigo inflinge 2 puntos de daño)");

        for (int i = 0; i < 3; i++) {
            Enemigo[] enemigos = batalla.obtenerEnemigos(i, orco, espectro, dragon, orcoMejorado, espectroMejorado, dragonMejorado);

            
            Enemigo enemigo = enemigos[rnd.nextInt(0,3)];

            System.out.println("\n--- Enfrentando a " + enemigo.getNombre() + " ---");

            while (enemigo.getVida() > 0 && jugador.getVida() > 0) {
                System.out.println("Jugador: Vida = " + jugador.getVida() + ", Ataque = " + jugador.getAtaque());
                System.out.println("Enemigo: " + enemigo.getNombre() + ", Vida = " + enemigo.getVida() + ", Ataque = " + enemigo.getAtaque() + ", Habilidad = " + enemigo.getHabilidad());

                System.out.println("1. Atacar");
                System.out.println("2. Usar ítem");
                int accion = sc.nextInt();
                sc.nextLine();

                if (accion == 1) {
                    batalla.atacar(jugador, enemigo);
                } else if (accion == 2) {
                    System.out.println("Selecciona poción:");
                    System.out.println("1. Vida");
                    System.out.println("2. Ataque");
                    int pocion = sc.nextInt();
                    sc.nextLine();
                    if (pocion == 1) {
                        batalla.usarPocion(jugador, "vida");
                    } else if (pocion == 2) {
                        batalla.usarPocion(jugador, "ataque");
                    }
                }

                if (enemigo.getVida() > 0) {
                    int habilidad = rnd.nextInt(0,3);
                    if (habilidad == 1){
                        batalla.aplicarHabilidad(enemigo, jugador);
                    }
                    jugador.recibirDaño(enemigo.getAtaque());
                    System.out.println(enemigo.getNombre() + " atacó al jugador por " + enemigo.getAtaque() + " puntos de daño.");
                }
            }

            if (jugador.getVida() <= 0) {
                System.out.println("¡El jugador ha sido derrotado!");
                sc.close();
            }
            else{
                System.out.println("¡El jugador ha derrotado a "+ enemigo.getNombre()+"!");
            }

            if(clase==1){
            jugador.setVida(100);
            jugador.setAtaque(20);
            jugador.setCantidad(3);
            }
            else{
                jugador.setVida(80);
                jugador.setCantidad(5);
            }
            
        }

        System.out.println("\n¡Todos los enemigos han sido derrotados! Victoria del jugador.");
        sc.close();
    }
}
