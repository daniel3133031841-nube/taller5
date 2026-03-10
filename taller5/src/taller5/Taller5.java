
package taller5;

import javax.swing.JDesktopPane;
import javax.swing.JOptionPane;


public class Taller5 {


    public static void main(String[] args) {
        ejercicio1();
    
    }
    public static void ejercicio1(){
        
        
        
        int variable=Integer.parseInt(JOptionPane.showInputDialog("ingrese la cantidad de estudiantes que va a evaluar"));
        
        String[] nombres= new String[variable];
        double[] calificacion1=new double [variable];
        double[] calificacion2=new double [variable];
        double[] calificacion3=new double [variable];
        double[]notas=new double[variable];
        int contadorn=0;
        int contador1=0;
        int contador2=0;
        int contador3=0;
        int contadorapro=0;
        
        
        for (int i=0;i<variable;i++){
            contadorn++;
            String name=JOptionPane.showInputDialog("igrese el nombre del estudiante");
            
            
            nombres[i]=name;
            
            double calificacion01=Double.parseDouble(JOptionPane.showInputDialog("INGRESE LA CALIFICACION OBTENIDA EN EL PROYECTO"));
            
            calificacion1[i]=calificacion01;
            
            double calificacion02=Double.parseDouble(JOptionPane.showInputDialog("INGRESE LA CALIFICACION OBTENIDA EN EL EXAMEN PARCIAL"));
            
            calificacion2[i]=calificacion02;
            
            double calificacion03=Double.parseDouble(JOptionPane.showInputDialog("INGRESE LA CALIFICACION OBTENIDA EN EL EXAMEN FINAL"));
            
            calificacion3[i]=calificacion03;
            
            String opcion= """
                           ELIGA UNA OPCION
                           1-(OPCION 1)=PROYECTO 30%,EXAMEN PARCIAL 30%,EXAMEN FINAL 40%
                           2-(OPCION 2)=PROYECTO 40%,EXAMEN PARCIAL 40%,EXAMEN FINAL 20%

                           """;
            int variable1=Integer.parseInt(JOptionPane.showInputDialog(opcion));
            
            if (variable1==1) {
            
            double notat=((calificacion01*0.3)+(calificacion02*0.3)+(calificacion03*0.4));
            notas[i]=notat;   
        }
            if (variable==2){
                double notat=((calificacion01*0.4)+(calificacion02*0.4)+(calificacion03*0.2));
            notas[i]=notat;
                
            }

            }
        for (int v=0;v<variable;v++){
            
            if (notas[v]>=3.0){
                contadorapro++;
                
                
            }
            
        }
        
        
        
        for (int i = 0; i < nombres.length; i++) {

    if (notas[i] >= 3) {
        System.out.println(nombres[i] + " obtuvo " + notas[i] + " y aprobó");
    } 
    else {
        System.out.println(nombres[i] + " obtuvo " + notas[i] + " y reprobó");
        
        
        System.out.println("la cantidad de estudiantes que obtuvieron una calificacion mayor 3.0 fueron: "+contadorapro);
    }

}

        
  

}

        }
    

        


        
        
        
        
    
    





