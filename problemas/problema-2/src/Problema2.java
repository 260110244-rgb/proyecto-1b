import java.util.Scanner;
public class Problema2 {
    public static void main(String[] args) {
         Scanner scanner=new Scanner(System.in);
           System.out.println("**************************");
           System.out.println("2 MODULO FINANCIERO LOGICO");
           System.out.println("**************************");
           
           System.out.println("ingrese el precio base del equipo deseado:$");
           double precioB=scanner.nextDouble();
            if (precioB<0){
                System.out.println("No puede ser precio menor a 0");
                return;
            }
            
            System.out.println("PROPOSICIONES LOGICAS ATOMICAS");
            System.out.println("p:¿El comprador es estudiante acreditado?(1=verdadero/0=falso");
            int inputP=scanner.nextInt();
            boolean p= (inputP==1);
            
            System.out.println("q: ¿El equipo es de catologo educativo?");
             int inputQ=scanner.nextInt();
            boolean q= (inputQ==1);
            
            double porcentajeImp;
            String politicaFiscal;
           
           if(p&&q){
               porcentajeImp=0.00;
               politicaFiscal="Total de impuesto (Tasa0%";
               
           }else if (p||q){
               
               porcentajeImp=0.08;
               politicaFiscal="Impuesto Subvencionado/Reducido(Tasa 8%)";
               
           }else{
               porcentajeImp=0.16;
               politicaFiscal="Impuesto General Standart(Tasa 16%)";
           }
               
               //Calculos
               
               double montoimp=precioB*porcentajeImp;
               double totalPagar=precioB+montoimp;
               
               //Resultados
               System.out.println("****DICTAMEN FISCAL Y FINANCIERO****");
               System.out.printf("Precio Base del equipo:$%.2f\n",precioB);
               System.out.println("Preposición p (estudiante):"+(p?"1(verdadero)":"0 (Falso"));
               System.out.println("Preposición q (educativo):"+(q?"1(verdadero)":"0 (Falso"));
               System.out.println("Politica aplicada:"+politicaFiscal);
               System.out.printf("Monto de impuesto:$%.2f\n",montoimp);
               System.out.printf("TOTAL A PAGAR: $%.2f\n",totalPagar);
               
               
           }
           
               
       }
    