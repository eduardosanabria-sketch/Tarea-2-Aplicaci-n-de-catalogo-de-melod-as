import java.util.Scanner;
public class Comprobacion {
    public static String[]generos={"romantica","ranchera","infantil","pop","disco","clasica","rock","cumbia","regional","metal","reggaeton","reggae","rap","electronica"};
    Scanner leerCadenas = new Scanner(System.in);
    Scanner leerNumeros = new Scanner(System.in);
    Catalogo catalogo = new Catalogo();

    public void melodiasCapturadas(){
        catalogo.agregarMelodias();
    }
    public void capturarMelodias(){
        Melodia melodia;
        System.out.println("Ingrese el nombre de la melodia: ");
        String nombreMelodia = leerCadenas.nextLine();
        System.out.println("Ingrese el compositor: ");
        String compositor = leerCadenas.nextLine();
        System.out.println("Seleciona el genero de la melodia: ");
        for(int i=0;i<Comprobacion.generos.length;i++){
            System.out.println((i+1)+". "+Comprobacion.generos[i]);
        }
        int indice= leerNumeros.nextInt();
        System.out.println("Ingrese el cantante: ");
        String cantante = leerCadenas.nextLine();
        System.out.println("Ingrese el año de grabacion: ");
        int y_grabacion = leerNumeros.nextInt();
        System.out.println("Ingrese el precio");
        float precio = leerNumeros.nextFloat();
        System.out.println("Ingrese el formato de grabacion: mp3,oop,wav ");
        String formato = leerCadenas.nextLine();

        catalogo.agregarMelodia(new Melodia(nombreMelodia,Comprobacion.generos[--indice],compositor,y_grabacion,precio,formato,cantante));



    }
    public void mostrarMelodias(){
        System.out.println("Todo el catalogo de canciones");
        System.out.println(catalogo.getListaMelodias());
    }
    public void mostrarPrecioMelodias(){
        System.out.println("El costo total del catalogo es: "+catalogo.precioMelodias());
    }

    public void mostrarArtistas(){
        System.out.println("Los artistas del catalogo sons: ");
        catalogo.getArtistas();

    }
    public void mostrarGeneros(){
        System.out.println("Los generos son: ");
        catalogo.getGenerosCatalogo();

    }

    public void mostrarMelodiasPorGenero(){
        System.out.println("Las melodias por generos son: ");
        catalogo.getMelodiasPorGen();

    }

}
