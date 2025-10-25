import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Catalogo {
    private ArrayList<Melodia> misMelodias;

    public Catalogo(){

        misMelodias = new ArrayList<>();
    }

    public void agregarMelodia(Melodia melodia){

        misMelodias.add(melodia);
    }

    public String getListaMelodias(){
        String melodias = "";
        for (Melodia melodia : misMelodias){
            melodias+=melodia+"\n";
        }
        return melodias;
    }

    public double precioMelodias(){
        double precio = misMelodias.stream().mapToDouble(Melodia :: getPrecio).sum();
        return precio;
    }

    public void getArtistas(){

        List<String> artistas = misMelodias.stream().map(Melodia :: getCantante).distinct().collect(Collectors.toList());
        System.out.println("Lista de artistas:");
        for(String artista : artistas){
            System.out.println("- " + artista +":");
            misMelodias.forEach(
                    melodia -> {
                        if (melodia.getCantante().equals(artista)) {
                            System.out.println(melodia);
                        }
                    }
            );
        }
    }
    public void agregarMelodias(){
        misMelodias.add(new Melodia("Touch","electronica","Daft Punk", 2013, 15.0f,"mp3","paul williams"));
        misMelodias.add(new Melodia("Your song","romantica"," Elton john", 1970, 12.5f,"mp3"," Elton john"));
        misMelodias.add(new Melodia("El Triste","romantica","Roberto Cantoral", 1970, 10.0f,"wav","José José"));
        misMelodias.add(new Melodia("Why are sundays so depresing","rock","Julian Casablancas", 2020, 5.0f,"mp3","Julian Casablancas"));
        misMelodias.add(new Melodia("11th dimension","rock","Julian Casablancas", 2009, 14.0f,"mp3","Julian Casablancas"));
    }

    public void getGenerosCatalogo() {
        List<String> generos = misMelodias.stream().map(Melodia::getGenero).distinct().collect(Collectors.toList());

        for(String genero : generos){
            System.out.println("- " + genero );
        }


    }
    public  void getMelodiasPorGen(){
        List<String> melPorGen = misMelodias.stream().map(Melodia::getGenero).distinct().collect(Collectors.toList());
        for (String gen : melPorGen) {
            System.out.println("- " + gen + ":");
            misMelodias.forEach(
                    melodia -> {
                        if (melodia.getGenero().equals(gen)) {
                            System.out.println(melodia);
                        }
                    }
            );
        }
    }

}





