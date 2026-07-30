import java.util.Scanner;

public class Cramer{

    public static int eleccion;
        public static void main (String [] args)throws Exception{

        try(Scanner s=new Scanner(System.in)){
        
            System.out.println("Bienvenido, un placer saludarle");
            System.out.println("Le explico el programa");
            System.out.println("Este programa esta hecho para realizar ecuaciones lineales utilizando el metodo de Cramer");
            System.out.println("El programa esa creado para soportar sistemas 2x2 y sistemas 3x3");
            System.out.println("Ya que realizar sistemas de 4x4 o de mayor rango seria ineficiente usando el metodo de Cramer");

            System.out.println("===Sistemas a seleccionar===");
            System.out.println("1-2x2     2-3x3");
            do{
                System.out.println("Seleccione el tipo de sistema que va a ocupar");
                eleccion=s.nextInt();
            }while(eleccion<1 || eleccion>2);

            switch (eleccion) {
                case 1:
                    System.out.println("Ha escogido el sistema 2x2");
                    sistema2x2(s);
                    break;

                case 2:
                    System.out.println("Ha escogido el sistema 3x3");
                    sistema3x3(s);
                    break;
            
                default:
                    System.out.println("Ha escogido una opcion que no existe, no podemos ayudarle");
                    break;
            }
        }

    }

    public static void sistema2x2(Scanner s){
        double A[][]= new double[2][2];
        int i, j;
        String [] variables=new String[2];

        System.out.println("La unica regla al usar este programa es que al momento de digitar la ecuacion");
        System.out.println("Digite los terminos en el orden que se les pida");

        System.out.println("Primero digite las variables que estan presentes en sus ecuaciones");

        for(i=0;i<=1;i++){
            System.out.println("Digite la variable No: "+(i+1));
            variables[i]=s.next();
        }

        for(i=0;i<=1;i++){
            for(j=0;j<=1;j++){
                System.out.println("Digite el termino que acompaña a la variable " + variables[j] + " de la ecuacion No: " +(i+1));
                A[i][j]=s.nextDouble();
            }
        }

        double B[]=new double [2];
         for(i=0;i<=1;i++){
            System.out.println("Digite el termino independiente de la ecuacion No: "+(i+1));
            B[i]=s.nextDouble();
         }

         double determinante, DX, DY, X, Y;

         determinante= (A[0][0]*A[1][1])-(A[0][1]*A[1][0]);
         if(determinante==0){
            System.out.println("ERROR");
            System.out.println("El determinante es 0 por lo que no se puede resolver la ecuacion");
            System.out.println("Es indeterminado");
         } else{

         
         DX=B[0]*A[1][1]-B[1]*A[0][1];
 
         X=DX/determinante;

         DY=A[0][0]*B[1]-B[0]*A[1][0];
         Y=DY/determinante;

        for(i=0;i<=1;i++){
            for(j=0;j<=1;j++){

                System.out.print("\t"+ A[i][j]);

            }
            System.out.print("\t"+B[i]);
            System.out.println(" ");
        }

        System.out.println("El determinante de la ecuacion es: "+determinante);
        System.out.println("El determinante de la variable " +variables[0] + " es: "+DX);
        System.out.println("El determinante de la variable " +variables[1] + " es: "+DY);
        System.out.println("El valor de la variable " +variables[0] + " es: "+X);
        System.out.println("El valor de la variable " +variables[1] + " es: "+Y);

        }

    }

    public static void sistema3x3(Scanner s){

        double A[][]=new double[3][3];
        int i, j;
        double D[]=new double[3];
        String [] variables= new String[3];

        System.out.println("Hola, bienvenido, ha escogido el sistema 3x3");
        System.out.println("La unica regla para usar esta seccion es digitar los terminos segun el orden que se le pida");
        System.out.println("Porfavor ingrese las variables que estan en sus ecuaciones");

        for(i=0;i<=2;i++){
            System.out.println("Digite la variable No: "+(i+1));
            variables[i]=s.next();
        }

        for(i=0;i<=2;i++){
            for(j=0;j<=2;j++){
                System.out.println("Digite el termino que acompaña a la variable " +variables[j] + " de la ecuacion No: "+(i+1));
                A[i][j]=s.nextDouble();
            }
        }

        for(i=0;i<=2;i++){
            System.out.println("Digite el termino independiente de la ecuacion No: "+(i+1));
            D[i]=s.nextDouble();
        }

        double detprincipal=Mauxiliar(A);
        System.out.println("El determinante de la ecuacion es de: "+detprincipal);

        if(detprincipal==0){
            System.out.println("ERROR, EL DETERMINANTE ES CERO POR LO CUAL NO SE PUEDE RESOLVER EL SISTEMA DE ECUACIONES");
            System.out.println("INDETERMINACION");
        } else{
            for (i = 0; i <= 2; i++) {
                double[][] matrizModificada = cambiarmatriz(A, D, i);
                double detVariable = Mauxiliar(matrizModificada);
                System.out.println("El de determinante de la variable "+variables[i]+ " es: "+detVariable);
                double resultado = detVariable / detprincipal;

                System.out.println(">>>Valor de Variable: " + variables[i] + " = " + resultado);
            }
        }

    }

    public static double Mauxiliar(double[][] A){

        double determinante;
        determinante=(A[0][0]*A[1][1]*A[2][2]+A[1][0]*A[2][1]*A[0][2]+A[2][0]*A[0][1]*A[1][2])-(A[0][2]*A[1][1]*A[2][0]+A[1][2]*A[2][1]*A[0][0]+A[2][2]*A[0][1]*A[1][0]);

        return determinante;
    }

    public static double[][] cambiarmatriz(double [][] A, double [] D, int col){

        int i,j;
        double auxiliar[][]=new double[3][3];

        for(i=0;i<=2;i++){
            for(j=0;j<=2;j++){
                if(j==col){
                    auxiliar[i][j]=D[i];
                } else{
                    auxiliar[i][j]=A[i][j];
                }
            }
            
        }

        return auxiliar;


    }
}
