import com.diogonunes.jcolor.Attribute;

import static com.diogonunes.jcolor.Ansi.colorize;

public class Pantalla {
    public static String[][] crearTablero(){
        //Tablero nivel intermedio (10 minas)
        String[][] tablero= new String[10][10];
        tablero[9][0]=colorize("  ",Attribute.BACK_COLOR(0,0,255));
        for(int fil=0;fil< tablero.length-1;fil++){
            tablero[fil][0]=colorize(fil+" ",Attribute.BACK_COLOR(0,0,255),Attribute.TEXT_COLOR(0,0,0));
            for(int col=1;col< tablero.length;col++){
                tablero[fil][col]=colorize("  ", Attribute.BACK_COLOR(0,255,0));
            }
        }
        for(int col=0;col< tablero.length-1;col++){
            tablero[9][col+1]=colorize(col+" ",Attribute.BACK_COLOR(0,0,255),Attribute.TEXT_COLOR(0,0,0));
        }
        return tablero;
    }
    public static void mostrarTableros(String[][] tablero,String[][] tableroMinas) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j]);
            }
            System.out.print("      ");
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tableroMinas[i][j]);
            }
            System.out.println();
        }
    }
    public static void colocarMinas (String[][] tablero){
        int[] coordenadas=new int[2];
        for(int i =0;i<15;i++){
            do {
                coordenadas[0] = ((int) (Math.random() * 9));
                coordenadas[1] = ((int) (Math.random() * 9))+1;
            }while(coordenadas[0]>9||coordenadas[0]<0||coordenadas[1]>9||coordenadas[1]<0);
            tablero[coordenadas[0]][coordenadas[1]]=colorize("X ",
                    Attribute.BACK_COLOR(255,0,0),Attribute.TEXT_COLOR(0,0,0));
        }
    }
    public static void revelarCasilla(String[][] tablero, int[] coordenadas, String[][] tableroJ) {
        int x = coordenadas[0];
        int y = coordenadas[1];

        // Evitar salir del tablero
        if (x < 0 || x >= 10 || y < 1 || y >= 10) return;

        // Evitar procesar la misma casilla varias veces
        if (tableroJ[x][y] != null && !tableroJ[x][y].equals(colorize("  ", Attribute.BACK_COLOR(0,255,0)))) {
            return;
        }

        int contador = 0;
        String mina = colorize("X ", Attribute.BACK_COLOR(255,0,0), Attribute.TEXT_COLOR(0,0,0));

        // Contar minas alrededor
        for(int dx = -1; dx <= 1; dx++){
            for(int dy = -1; dy <= 1; dy++){
                if(dx == 0 && dy == 0) continue;
                int nx = x + dx;
                int ny = y + dy;
                if(nx >= 0 && nx < 10 && ny >= 1 && ny < 10){
                    if(tablero[nx][ny].equals(mina)){
                        contador++;
                    }
                }
            }
        }

        // Revelar la casilla actual
        if(contador == 0){
            tableroJ[x][y] = colorize("  ", Attribute.BACK_COLOR(255, 255, 255), Attribute.TEXT_COLOR(0, 0, 0));
            tablero[x][y] = colorize("  ", Attribute.BACK_COLOR(255, 255, 255), Attribute.TEXT_COLOR(0, 0, 0));

            // Llamada recursiva a todas las vecinas
            for(int dx = -1; dx <= 1; dx++){
                for(int dy = -1; dy <= 1; dy++){
                    if(dx == 0 && dy == 0) continue;
                    revelarCasilla(tablero, new int[]{x + dx, y + dy}, tableroJ);
                }
            }
        } else {
            tableroJ[x][y] = colorize(contador + " ", Attribute.BACK_COLOR(255, 255, 255), Attribute.TEXT_COLOR(0, 0, 0));
            tablero[x][y] = colorize(contador + " ", Attribute.BACK_COLOR(255, 255, 255), Attribute.TEXT_COLOR(0, 0, 0));
        }
    }
    public static boolean haybomba(String[][] tablero,int[]coordenadas){
        if(tablero[coordenadas[0]][coordenadas[1]].equals(colorize("X ",
                Attribute.BACK_COLOR(255,0,0),Attribute.TEXT_COLOR(0,0,0)))){
            return true;
        }
        return false;
    }
}
