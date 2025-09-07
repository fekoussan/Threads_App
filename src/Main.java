import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.Callable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

class Sommeur implements Callable<Integer> {
    private int[] array;
    private int debut;
    private int fin;

    public Sommeur(int[] array, int debut, int fin) {
        this.array = array;
        this.debut = debut;
        this.fin = fin;
    }

    @Override
    public Integer call() {
        int somme = 0;
        for (int i = debut; i < fin; i++) {
            somme += array[i];
        }
        return somme;
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        int taille = 1000;
        int[] tableau = new int[taille];
        Random rand = new Random();

        for (int i = 0; i < taille; i++) {
            tableau[i] = rand.nextInt(10); // valeurs de 0 à 9
        }

        int nbThreads = 10;
        ExecutorService executor = Executors.newFixedThreadPool(nbThreads);

        List<Future<Integer>> futures = new ArrayList<>();
        int plage = taille / nbThreads;

        for (int i = 0; i < nbThreads; i++) {
            int debut = i * plage;
            int fin = (i == nbThreads - 1) ? taille : debut + plage;
            futures.add(executor.submit(new Sommeur(tableau, debut, fin)));
        }

        int sommeTotale = 0;
        for (Future<Integer> f : futures) {
            sommeTotale += f.get();
        }

        executor.shutdown();
        System.out.println("Somme totale : " + sommeTotale);
    }
}

