import java.util.Scanner;

public class Entrada {
    public static int[] obtenerCoordenadas (){
        System.out.println("Vas a revelar una casilla :");
        System.out.println("Introduce las coordendas :");
        Scanner sc = new Scanner(System.in);
        int[] coordenadas=new int[2];
        System.out.println("Introduce la fila :");
        do {
            coordenadas[0] = sc.nextInt();
            if(coordenadas[0]>9||coordenadas[0]<0){
                System.out.println("Error!! Debe estar entre el 0 y el 8!!");
            }
        }while(coordenadas[0]>9||coordenadas[0]<0);
        System.out.println("Introduce la columna :");
        do {
            coordenadas[1] = sc.nextInt()+1;
            if(coordenadas[1]>9||coordenadas[1]<0){
                System.out.println("Error!! Debe estar entre el 0 y el 8!!");
            }
        }while(coordenadas[1]>9||coordenadas[1]<0);
        return coordenadas;
    }
}
