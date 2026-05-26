import java.io.*;
import java.util.*;

public class GestioneCondominio {

    static final String FILE_NAME = "inquilini.txt";
    static ArrayList<Inquilino> lista = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void caricaInquilini() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNext()) {
                int id = fileScanner.nextInt();
                String nome = fileScanner.next();
                String cognome = fileScanner.next();
                String appartamento = fileScanner.next();
                double acqua = fileScanner.nextDouble();
                double luce = fileScanner.nextDouble();
                double gas = fileScanner.nextDouble();

                lista.add(new Inquilino(id, nome, cognome, appartamento,
                        acqua, luce, gas));
            }

            fileScanner.close();
        } catch (Exception e) {
            System.out.println("Errore nel caricamento file.");
        }
    }

    public static void salvaInquilini() {
        try {
            PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME));

            for (int k = 0; k < lista.size(); k++) {
                Inquilino i = lista.get(k);
                writer.println(i.toString());
            }

            writer.close();
        } catch (IOException e) {
            System.out.println("Errore nel salvataggio file.");
        }
    }

    public static void inserisciInquilino() {
        System.out.println("\n--- NUOVO INQUILINO ---");

        System.out.print("ID: ");
        int id = sc.nextInt();

        System.out.print("Nome: ");
        String nome = sc.next();

        System.out.print("Cognome: ");
        String cognome = sc.next();

        System.out.print("Appartamento: ");
        String appartamento = sc.next();

        System.out.print("Contatore Acqua: ");
        double acqua = sc.nextDouble();

        System.out.print("Contatore Luce: ");
        double luce = sc.nextDouble();

        System.out.print("Contatore Gas: ");
        double gas = sc.nextDouble();

        lista.add(new Inquilino(id, nome, cognome, appartamento, acqua, luce, gas));
        salvaInquilini();

        System.out.println("Inquilino inserito con successo!");
    }

    public static void visualizzaSingolo() {
        System.out.print("\nInserisci ID da cercare: ");
        int id = sc.nextInt();

        boolean trovato = false;

        for (int k = 0; k < lista.size(); k++) {
            Inquilino i = lista.get(k);
            if (i.id == id) {
                System.out.println("\n--- DATI INQUILINO ---");
                System.out.println("ID: " + i.id);
                System.out.println("Nome: " + i.nome);
            }
        }
    }

    public static void visualizzaLista() {
        if (lista.isEmpty()) {
            System.out.println("\nNessun inquilino presente.");
            return;
        }

        System.out.println("\n--- LISTA INQUILINI ---");

        for (int k = 0; k < lista.size(); k++) {
            Inquilino i = lista.get(k);
            System.out.println("--------------------------");
            System.out.println("ID: " + i.id);
            System.out.println("Nome: " + i.nome + " " + i.cognome);
            System.out.println("Appartamento: " + i.appartamento);
            System.out.println("Acqua: " + i.contatoreAcqua);
            System.out.println("Luce: " + i.contatoreLuce);
            System.out.println("Gas: " + i.contatoreGas);
        }
    }

    public static void cancellaInquilino() {
        System.out.print("\nInserisci ID da cancellare: ");
        int id = sc.nextInt();

        boolean trovato = false;

        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).id == id) {
                lista.remove(i);
                salvaInquilini();
                System.out.println("Inquilino cancellato con successo!");
                trovato = true;
                break;
            }
        }

        if (!trovato) {
            System.out.println("Inquilino non trovato.");
        }
    }
}



