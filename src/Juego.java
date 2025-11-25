import com.diogonunes.jcolor.Attribute;

import java.util.Scanner;

import static com.diogonunes.jcolor.Ansi.colorize;

public class Juego {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] tablero = Pantalla.crearTablero();
        String[][] tableroMinas = Pantalla.crearTablero();
        Pantalla.mostrarTableros(tablero,tableroMinas);
        System.out.println("Revela la primera casilla :");
        int[] coordenadas = Entrada.obtenerCoordenadas();
        Pantalla.colocarMinas(tableroMinas);
        Pantalla.revelarCasilla(tableroMinas, coordenadas, tablero);
        Pantalla.mostrarTableros(tablero,tableroMinas);
        int contador=15;
        int opcion;
        //Falta comprobar cuando gana
        for(int i=0;i<10;i++) {
            System.out.println("Minas restantes: "+contador);
            System.out.println("Quieres revelar una casilla o marcar una bomba?");
            System.out.println("1: Revelar casilla || 2: Marcar bomba");
            opcion=sc.nextInt();
            if(opcion==1) {
              coordenadas = Entrada.obtenerCoordenadas();
                if(Pantalla.haybomba(tableroMinas,coordenadas)){
                    System.out.println("\uD83D\uDCA5\uD83D\uDCA5\uD83D\uDCA5");
                    System.out.println(colorize("Has perdido!!", Attribute.TEXT_COLOR(255,0,0)));
                    break;
                }
                Pantalla.revelarCasilla(tableroMinas, coordenadas, tablero);
                Pantalla.mostrarTableros(tablero, tableroMinas);
            }else if(opcion==2){
                contador=contador-1;
                coordenadas = Entrada.obtenerCoordenadas();
                tablero[coordenadas[0]][coordenadas[1]]="\uD83D\uDCA3";
                Pantalla.mostrarTableros(tablero, tableroMinas);

            }
        }
    }
}
