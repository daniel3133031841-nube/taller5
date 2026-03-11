package taller5;

import javax.swing.JOptionPane;

public class Taller5 {

    public static void main(String[] args) {
        ejercicio1();
    }
    
    

    public static void ejercicio1(){

        int variable = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de estudiantes que va a evaluar"));

        String[] nombres = new String[variable];
        double[] calificacion1 = new double[variable];
        double[] calificacion2 = new double[variable];
        double[] calificacion3 = new double[variable];
        double[] notas = new double[variable];

        int contadorapro = 0;

        for (int i = 0; i < variable; i++){

            nombres[i] = JOptionPane.showInputDialog("Ingrese el nombre del estudiante");

            calificacion1[i] = Double.parseDouble(JOptionPane.showInputDialog("INGRESE LA CALIFICACION OBTENIDA EN EL PROYECTO"));

            calificacion2[i] = Double.parseDouble(JOptionPane.showInputDialog("INGRESE LA CALIFICACION OBTENIDA EN EL EXAMEN PARCIAL"));

            calificacion3[i] = Double.parseDouble(JOptionPane.showInputDialog("INGRESE LA CALIFICACION OBTENIDA EN EL EXAMEN FINAL"));

            String opcion = """
                    ELIGA UNA OPCION
                    1-(OPCION 1)=PROYECTO 30%,EXAMEN PARCIAL 30%,EXAMEN FINAL 40%
                    2-(OPCION 2)=PROYECTO 40%,EXAMEN PARCIAL 40%,EXAMEN FINAL 20%
                    """;

            int variable1 = Integer.parseInt(JOptionPane.showInputDialog(opcion));

            if (variable1 == 1) {

                notas[i] = (calificacion1[i]*0.3) + (calificacion2[i]*0.3) + (calificacion3[i]*0.4);

            } else if (variable1 == 2){

                notas[i] = (calificacion1[i]*0.4) + (calificacion2[i]*0.4) + (calificacion3[i]*0.2);
            }
        }

        for (int i = 0; i < variable; i++){

            if (notas[i] >= 3){
                contadorapro++;
                System.out.println(nombres[i] + " obtuvo " + notas[i] + " y aprobó");
            }
            else{
                System.out.println(nombres[i] + " obtuvo " + notas[i] + " y reprobó");
            }
        }

        System.out.println("La cantidad de estudiantes que obtuvieron una calificacion mayor o igual a 3.0 fue: " + contadorapro);

    }
}
