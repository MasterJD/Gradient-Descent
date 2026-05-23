import java.lang.Math;
import java.util.*;
import java.io.BufferedWriter;
import java.io.*;

public class SDA{

    static double epsilon;
    static int max_itr;
    static double step_const;
    static double step_var;
    static double var1;
    static double var2;
    static double tempvar1;
    static double tempvar2;    
    static double norma;
    static int cont;
    static double in_valx;
    static double in_valy;
    static ArrayList<Integer> lista1 = new ArrayList<Integer>();
    static ArrayList<String> lista2 = new ArrayList<String>();

    public SDA(){

        cont = 0;
        epsilon = 0.00000001;
        max_itr = 1000;
        in_valx = 1.2;
        in_valy = 1.2;
    }

    public static double vector_norm(double x , double y){
        norma = Math.sqrt(Math.pow(x,2) + Math.pow(y,2));
        //System.out.println("aqui"+norma);
        return norma;
    }

    public static double steep_decent(double step, double var1, double var2){

        System.out.println("aqui2 "+ norma);

        while(norma > epsilon || cont <= max_itr){

            var1 = (var1 - step*var1);
            var2 = (var2 - step*var2);
            System.out.println("|" + cont + "|"  + "(" + var1 + ")" + ", " + "(" + var2 + ")" + "|" + "direccion pk, y" + "|" + norma + "|");
            vector_norm(var1,var2);
            lista1.add(cont);

            try (PrintWriter pw = new PrintWriter(new FileOutputStream("iteraciones.txt"))){
                for(Integer it : lista1) {
                    pw.println(it);
                }
                pw.close ();
            } 
            catch (IOException e) {
                e.printStackTrace ();
            }
            try (PrintWriter pw2 = new PrintWriter(new FileOutputStream("norma.txt"))){

                String nor_to_S = Double.toString(norma);
                lista2.add(nor_to_S);

                for(String no : lista2) {
                    pw2.println(no);
                }
                pw2.close ();
            } 
            catch (IOException e) {
                e.printStackTrace ();
            }
            cont++;
        }
        System.out.println("(" + var1 + ", " + var2 + ")");
        return norma;
    }

    public static void main(String []args){

        SDA instance = new SDA();

        int op;
        double step;

        boolean salir = false;
        Scanner sc = new Scanner(System.in);

        System.out.println("--CALCULADORA DE MINIMO ALGORITMO STEEPEST DESCENT---");
        System.out.println("\nSeleccione la opcion que desea calcular: \n(1)Step-size constante\n(2)Step-size variable\n(3)Salir");
        op = sc.nextInt();

        while(salir != true){

            if(op == 1){
                
                System.out.println("\nSeleccione la funcion a calcular(1|2):");
                op = sc.nextInt();
                System.out.println("\nIngrese el Step-size:");
                step = sc.nextDouble();
                
                if(op == 1){

                    var1= 50*in_valx;
                    var2= 2*in_valy;
                    vector_norm(var1,var2);
                    instance.steep_decent(step,var1,var2);
                    System.out.println("Resultado: " + norma);
                    break;
                }

                else if(op == 2){

                    var1 = 2*(200*Math.pow(in_valx,3)-200*in_valx*in_valy + in_valx-1);
                    var2 = 200*(in_valy-Math.pow(in_valx,2));
                    vector_norm(var1,var2);
                    instance.steep_decent(step,var1,var2);
                    System.out.println("Resultado: " + norma);
                    break;
                }
            }

            else if(op == 2){

                System.out.println("\nSeleccione la funcion a calcular(1|2):");
                op = sc.nextInt();

                if(op == 1){

                    var1= 50*in_valx;
                    var2= 2*in_valy;
                    vector_norm(var1,var2);
                    steep_decent(1/(cont+1),var1,var2);
                    System.out.println("Resultado: " + norma);
                    break;
                }

                else if(op == 2){

                    var1 = 2*(200*Math.pow(in_valx,3)-200*in_valx*in_valy + in_valx-1);
                    var2 = 200*(in_valy-Math.pow(in_valx,2));
                    vector_norm(var1,var2);
                    steep_decent(1/(cont+1),var1,var2);
                    System.out.println("Resultado: " + norma);
                    break;
                }
            }

            else if(op == 3){

                salir = true;
                System.out.println("Saliendo...");
            }
        }
    }
}