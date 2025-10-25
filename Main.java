import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Comprobacion comp = new Comprobacion();
        comp.melodiasCapturadas();
        int op=0;
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("1. Capturar melodia ");
            System.out.println("2. Mostrar todas las melodias ");
            System.out.println("3. Obtener precio del catalogo ");
            System.out.println("4. Obtener artistas del catalogo ");
            System.out.println("5. Obtener Generos dento del catalogo ");
            System.out.println("6. Obtener Melodais por Genero dento del catalogo");
            System.out.println("7. Salir");
            op=sc.nextInt();
            switch(op){
                case 1:comp.capturarMelodias();break;
                case 2:comp.mostrarMelodias();break;
                case 3:comp.mostrarPrecioMelodias();break;
                case 4:comp.mostrarArtistas();break;
                case 5:comp.mostrarGeneros();break;
                case 6:comp.mostrarMelodiasPorGenero();break;
            }
        }while(op!=7);
    }

}