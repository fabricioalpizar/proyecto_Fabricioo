
abstract class Personaje {
    protected String nombre;
    private int edad;
    protected int vida;

    public Personaje(String nombre, int edad, int vida) {
        this.nombre = nombre;
        this.edad = edad;
        this.vida = vida;
    }

    public abstract void accion(Personaje enemigo);

    public void recibirDanio(int danio) {
        vida -= danio;
        if (vida < 0) {
            vida = 0;
        }
        System.out.println(nombre + " recibe " + danio + " de daño. Vida restante: " + vida);
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}

class Usuario extends Personaje {
    private int ataque;

    public Usuario(String nombre, int edad, int vida, int ataque) {
        super(nombre, edad, vida);
        this.ataque = ataque;
    }

    public void accion(Personaje enemigo) {
        System.out.println(nombre + " ataca a " + enemigo.nombre);
        enemigo.recibirDanio(ataque);
    }
}

public class Main {
    public static void main(String[] args) {

        Personaje usuario1 = new Usuario("Usuario1", 14, 100, 20);
        Personaje usuario2 = new Usuario("Usuario2", 14, 100, 20);

        System.out.println("Duelo por turnos automático");

        int turno = 1;

        while (usuario1.estaVivo() && usuario2.estaVivo()) {
            System.out.println("\nTurno " + turno);

            System.out.println("Turno Usuario1");
            usuario1.accion(usuario2);

            if (!usuario2.estaVivo()) break;

            System.out.println("Turno Usuario2");
            usuario2.accion(usuario1);

            turno++;
        }

        System.out.println("\nFin del duelo");

        if (usuario1.estaVivo()) {
            System.out.println("Gana Usuario1");
        } else {
            System.out.println("Gana Usuario2");
        }
    }
}