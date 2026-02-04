import java.io.FileWriter;

public class Main {
    public static void main(String[] args) {
        try{
            FileWriter nombres =new FileWriter("nombre.txt");

            nombres.write("Ana");
            nombres.write("Carlos\n");
            nombres.write("María\n");
            nombres.write("Juan\n");
            nombres.write("Lucía\n");
            System.out.println("Los nombres se han escrito correctamente en el archivo.");

        }catch(Exception e){
            System.out.println("Ocurrió un error al escribir el archivo.");
        }
    }
}