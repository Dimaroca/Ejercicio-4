public class Persona {
    protected String nombre;
    protected int vida;
    protected int ataque;

    public Persona(String nombre, int vida, int ataque){
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    public void setNombre(String pts){
        nombre = pts;
    }

    public void setVida(int pts){
        vida = pts;
    }

    public void setAtaque(int pts){
        ataque = pts;
    }

    public String getNombre(){
        return nombre;
    }

    public int getVida(){
        return vida;
    }

    public int getAtaque(){
        return ataque;
    }

    public void recibirDaño(int danio){
        vida -= danio;
        if(vida < 0) vida = 0;
    }

    public void curar(int cantidad){
        vida += cantidad;
    }

    public void aumentarAtaque(int cantidad){
        ataque += cantidad;
    }
}
