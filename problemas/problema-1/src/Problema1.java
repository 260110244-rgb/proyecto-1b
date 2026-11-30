import java.util.Scanner;
public class Problema1 {

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
                  
            System.out.println("******************************");
            System.out.println("1. MODULO GEOMETRICO VECTORIAL");
            System.out.println("******************************");
            
            //Ingreso de cordenadas
              System.out.println("Ingresa la cordenada x para P1:");
              double x1=scanner.nextDouble();
              System.out.println("Ingresa la cordenada y para P1:");
              double y1=scanner.nextDouble();
              //ingreso de cordenadas 2
               System.out.println("Ingresa la cordenada x para P2:");
                double x2=scanner.nextDouble();
               System.out.println("Ingresa la cordenada y para P2:");
                double y2=scanner.nextDouble();
                //Calcular incrementos
                double increX=x2-x1;
                double increY=y2-y1;
                //Calcular distancias
                double distancia=Math.sqrt(Math.pow(increX,2)+Math.pow(increY,2));
                //Resultados
                System.out.println("***RESULTADOS***");
                System.out.printf("***Punto 1(%.2f,%.2f)\n",x1,y1);
                System.out.printf("***Punto 2(%.2f,%.2f)\n",x2,y2);
                System.out.printf("Incremento en X(%.2f)\n",increX);
                System.out.printf("Incremento en Y(%.2f)\n",increY);
                System.out.printf("La distancia entre los dos puntos/Magnitud del vector es(%.2f\n",distancia);
    
    }
    
}
