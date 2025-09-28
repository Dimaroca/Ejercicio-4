public class Enemigo extends Persona{
    public String habilidad;

    public Enemigo(String nombre, int vida, int ataque, String habilidad){
        super(nombre, vida, ataque);
        this.habilidad = habilidad;
    }

    public String getHabilidad(){
        return habilidad;
    }
}
