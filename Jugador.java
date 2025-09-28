public class Jugador extends Persona{
    public String item;
    public int cantidad;

    public Jugador(String nombre, int vida, int ataque, String item, int cantidad){
        super(nombre, vida, ataque);
        this.item = item;
        this.cantidad = cantidad;
    }

        public void setCantidad(int pts){
        cantidad = pts;
    }

    public String getItem(){
        return item;
    }

    public int getcantidad(){
        return cantidad;
    }
}
